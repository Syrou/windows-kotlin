@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.devices.fax

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(59)

const val prv_DEFAULT_PREFETCH_SIZE: UInt = 0x64u

const val FS_INITIALIZING: UInt = 0x20000000u

const val FS_DIALING: UInt = 0x20000001u

const val FS_TRANSMITTING: UInt = 0x20000002u

const val FS_RECEIVING: UInt = 0x20000004u

const val FS_COMPLETED: UInt = 0x20000008u

const val FS_HANDLED: UInt = 0x20000010u

const val FS_LINE_UNAVAILABLE: UInt = 0x20000020u

const val FS_BUSY: UInt = 0x20000040u

const val FS_NO_ANSWER: UInt = 0x20000080u

const val FS_BAD_ADDRESS: UInt = 0x20000100u

const val FS_NO_DIAL_TONE: UInt = 0x20000200u

const val FS_DISCONNECTED: UInt = 0x20000400u

const val FS_FATAL_ERROR: UInt = 0x20000800u

const val FS_NOT_FAX_CALL: UInt = 0x20001000u

const val FS_CALL_DELAYED: UInt = 0x20002000u

const val FS_CALL_BLACKLISTED: UInt = 0x20004000u

const val FS_USER_ABORT: UInt = 0x20200000u

const val FS_ANSWERED: UInt = 0x20800000u

const val FAXDEVRECEIVE_SIZE: UInt = 0x1000u

const val FAXDEVREPORTSTATUS_SIZE: UInt = 0x1000u

const val MS_FAXROUTE_PRINTING_GUID: String = "{aec1b37c-9af2-11d0-abf7-00c04fd91a4e}"

const val MS_FAXROUTE_FOLDER_GUID: String = "{92041a90-9af2-11d0-abf7-00c04fd91a4e}"

const val MS_FAXROUTE_EMAIL_GUID: String = "{6bbf7bfe-9af2-11d0-abf7-00c04fd91a4e}"

const val FAX_ERR_START: Int = 7001

const val FAX_ERR_SRV_OUTOFMEMORY: Int = 7001

const val FAX_ERR_GROUP_NOT_FOUND: Int = 7002

const val FAX_ERR_BAD_GROUP_CONFIGURATION: Int = 7003

const val FAX_ERR_GROUP_IN_USE: Int = 7004

const val FAX_ERR_RULE_NOT_FOUND: Int = 7005

const val FAX_ERR_NOT_NTFS: Int = 7006

const val FAX_ERR_DIRECTORY_IN_USE: Int = 7007

const val FAX_ERR_FILE_ACCESS_DENIED: Int = 7008

const val FAX_ERR_MESSAGE_NOT_FOUND: Int = 7009

const val FAX_ERR_DEVICE_NUM_LIMIT_EXCEEDED: Int = 7010

const val FAX_ERR_NOT_SUPPORTED_ON_THIS_SKU: Int = 7011

const val FAX_ERR_VERSION_MISMATCH: Int = 7012

const val FAX_ERR_RECIPIENTS_LIMIT: Int = 7013

const val FAX_ERR_END: Int = 7013

const val FAX_E_SRV_OUTOFMEMORY: Int = -2147214503

const val FAX_E_GROUP_NOT_FOUND: Int = -2147214502

const val FAX_E_BAD_GROUP_CONFIGURATION: Int = -2147214501

const val FAX_E_GROUP_IN_USE: Int = -2147214500

const val FAX_E_RULE_NOT_FOUND: Int = -2147214499

const val FAX_E_NOT_NTFS: Int = -2147214498

const val FAX_E_DIRECTORY_IN_USE: Int = -2147214497

const val FAX_E_FILE_ACCESS_DENIED: Int = -2147214496

const val FAX_E_MESSAGE_NOT_FOUND: Int = -2147214495

const val FAX_E_DEVICE_NUM_LIMIT_EXCEEDED: Int = -2147214494

const val FAX_E_NOT_SUPPORTED_ON_THIS_SKU: Int = -2147214493

const val FAX_E_VERSION_MISMATCH: Int = -2147214492

const val FAX_E_RECIPIENTS_LIMIT: Int = -2147214491

const val JT_UNKNOWN: UInt = 0x0u

const val JT_SEND: UInt = 0x1u

const val JT_RECEIVE: UInt = 0x2u

const val JT_ROUTING: UInt = 0x3u

const val JT_FAIL_RECEIVE: UInt = 0x4u

const val JS_PENDING: UInt = 0x0u

const val JS_INPROGRESS: UInt = 0x1u

const val JS_DELETING: UInt = 0x2u

const val JS_FAILED: UInt = 0x4u

const val JS_PAUSED: UInt = 0x8u

const val JS_NOLINE: UInt = 0x10u

const val JS_RETRYING: UInt = 0x20u

const val JS_RETRIES_EXCEEDED: UInt = 0x40u

const val FPS_DIALING: UInt = 0x20000001u

const val FPS_SENDING: UInt = 0x20000002u

const val FPS_RECEIVING: UInt = 0x20000004u

const val FPS_COMPLETED: UInt = 0x20000008u

const val FPS_HANDLED: UInt = 0x20000010u

const val FPS_UNAVAILABLE: UInt = 0x20000020u

const val FPS_BUSY: UInt = 0x20000040u

const val FPS_NO_ANSWER: UInt = 0x20000080u

const val FPS_BAD_ADDRESS: UInt = 0x20000100u

const val FPS_NO_DIAL_TONE: UInt = 0x20000200u

const val FPS_DISCONNECTED: UInt = 0x20000400u

const val FPS_FATAL_ERROR: UInt = 0x20000800u

const val FPS_NOT_FAX_CALL: UInt = 0x20001000u

const val FPS_CALL_DELAYED: UInt = 0x20002000u

const val FPS_CALL_BLACKLISTED: UInt = 0x20004000u

const val FPS_INITIALIZING: UInt = 0x20008000u

const val FPS_OFFLINE: UInt = 0x20010000u

const val FPS_RINGING: UInt = 0x20020000u

const val FPS_AVAILABLE: UInt = 0x20100000u

const val FPS_ABORTING: UInt = 0x20200000u

const val FPS_ROUTING: UInt = 0x20400000u

const val FPS_ANSWERED: UInt = 0x20800000u

const val FPF_RECEIVE: UInt = 0x1u

const val FPF_SEND: UInt = 0x2u

const val FPF_VIRTUAL: UInt = 0x4u

const val FEI_DIALING: UInt = 0x1u

const val FEI_SENDING: UInt = 0x2u

const val FEI_RECEIVING: UInt = 0x3u

const val FEI_COMPLETED: UInt = 0x4u

const val FEI_BUSY: UInt = 0x5u

const val FEI_NO_ANSWER: UInt = 0x6u

const val FEI_BAD_ADDRESS: UInt = 0x7u

const val FEI_NO_DIAL_TONE: UInt = 0x8u

const val FEI_DISCONNECTED: UInt = 0x9u

const val FEI_FATAL_ERROR: UInt = 0xau

const val FEI_NOT_FAX_CALL: UInt = 0xbu

const val FEI_CALL_DELAYED: UInt = 0xcu

const val FEI_CALL_BLACKLISTED: UInt = 0xdu

const val FEI_RINGING: UInt = 0xeu

const val FEI_ABORTING: UInt = 0xfu

const val FEI_ROUTING: UInt = 0x10u

const val FEI_MODEM_POWERED_ON: UInt = 0x11u

const val FEI_MODEM_POWERED_OFF: UInt = 0x12u

const val FEI_IDLE: UInt = 0x13u

const val FEI_FAXSVC_ENDED: UInt = 0x14u

const val FEI_ANSWERED: UInt = 0x15u

const val FEI_JOB_QUEUED: UInt = 0x16u

const val FEI_DELETED: UInt = 0x17u

const val FEI_INITIALIZING: UInt = 0x18u

const val FEI_LINE_UNAVAILABLE: UInt = 0x19u

const val FEI_HANDLED: UInt = 0x1au

const val FEI_FAXSVC_STARTED: UInt = 0x1bu

const val FEI_NEVENTS: UInt = 0x1bu

const val FAX_JOB_SUBMIT: UInt = 0x1u

const val FAX_JOB_QUERY: UInt = 0x2u

const val FAX_CONFIG_QUERY: UInt = 0x4u

const val FAX_CONFIG_SET: UInt = 0x8u

const val FAX_PORT_QUERY: UInt = 0x10u

const val FAX_PORT_SET: UInt = 0x20u

const val FAX_JOB_MANAGE: UInt = 0x40u

val FAXSRV_DEVICE_NODETYPE_GUID: CValue<GUID> get() = guidOf(0x3115a19au, 0x6251u, 0x46acu, 0x942514782858b8c9uL)

val FAXSRV_DEVICE_PROVIDER_NODETYPE_GUID: CValue<GUID> get() = guidOf(0xbd38e2acu, 0xb926u, 0x4161u, 0x86400f6956ee2ba3uL)

val FAXSRV_ROUTING_METHOD_NODETYPE_GUID: CValue<GUID> get() = guidOf(0x220d2cb0u, 0x85a9u, 0x4a43u, 0xb6e89d66b44f1af5uL)

const val CF_MSFAXSRV_DEVICE_ID: String = "FAXSRV_DeviceID"

const val CF_MSFAXSRV_FSP_GUID: String = "FAXSRV_FSPGuid"

const val CF_MSFAXSRV_SERVER_NAME: String = "FAXSRV_ServerName"

const val CF_MSFAXSRV_ROUTEEXT_NAME: String = "FAXSRV_RoutingExtName"

const val CF_MSFAXSRV_ROUTING_METHOD_GUID: String = "FAXSRV_RoutingMethodGuid"

const val STI_UNICODE: UInt = 0x1u

val CLSID_Sti: CValue<GUID> get() = guidOf(0xb323f8e0u, 0x2e68u, 0x11d0u, 0x90ea00aa0060f86cuL)

val GUID_DeviceArrivedLaunch: CValue<GUID> get() = guidOf(0x740d9ee6u, 0x70f1u, 0x11d1u, 0xad1000a02438ad48uL)

val GUID_ScanImage: CValue<GUID> get() = guidOf(0xa6c5a715u, 0x8c6eu, 0x11d2u, 0x977a0000f87a926fuL)

val GUID_ScanPrintImage: CValue<GUID> get() = guidOf(0xb441f425u, 0x8c6eu, 0x11d2u, 0x977a0000f87a926fuL)

val GUID_ScanFaxImage: CValue<GUID> get() = guidOf(0xc00eb793u, 0x8c6eu, 0x11d2u, 0x977a0000f87a926fuL)

val GUID_STIUserDefined1: CValue<GUID> get() = guidOf(0xc00eb795u, 0x8c6eu, 0x11d2u, 0x977a0000f87a926fuL)

val GUID_STIUserDefined2: CValue<GUID> get() = guidOf(0xc77ae9c5u, 0x8c6eu, 0x11d2u, 0x977a0000f87a926fuL)

val GUID_STIUserDefined3: CValue<GUID> get() = guidOf(0xc77ae9c6u, 0x8c6eu, 0x11d2u, 0x977a0000f87a926fuL)

const val STI_VERSION_FLAG_MASK: UInt = 0xff000000u

const val STI_VERSION_FLAG_UNICODE: UInt = 0x1000000u

const val STI_VERSION_REAL: UInt = 0x2u

const val STI_VERSION_MIN_ALLOWED: UInt = 0x2u

const val STI_VERSION: UInt = 0x2u

const val STI_MAX_INTERNAL_NAME_LENGTH: UInt = 0x80u

const val STI_GENCAP_COMMON_MASK: UInt = 0xffu

const val STI_GENCAP_NOTIFICATIONS: UInt = 0x1u

const val STI_GENCAP_POLLING_NEEDED: UInt = 0x2u

const val STI_GENCAP_GENERATE_ARRIVALEVENT: UInt = 0x4u

const val STI_GENCAP_AUTO_PORTSELECT: UInt = 0x8u

const val STI_GENCAP_WIA: UInt = 0x10u

const val STI_GENCAP_SUBSET: UInt = 0x20u

const val WIA_INCOMPAT_XP: UInt = 0x1u

const val STI_HW_CONFIG_UNKNOWN: UInt = 0x1u

const val STI_HW_CONFIG_SCSI: UInt = 0x2u

const val STI_HW_CONFIG_USB: UInt = 0x4u

const val STI_HW_CONFIG_SERIAL: UInt = 0x8u

const val STI_HW_CONFIG_PARALLEL: UInt = 0x10u

const val STI_DEVSTATUS_ONLINE_STATE: UInt = 0x1u

const val STI_DEVSTATUS_EVENTS_STATE: UInt = 0x2u

const val STI_ONLINESTATE_OPERATIONAL: UInt = 0x1u

const val STI_ONLINESTATE_PENDING: UInt = 0x2u

const val STI_ONLINESTATE_ERROR: UInt = 0x4u

const val STI_ONLINESTATE_PAUSED: UInt = 0x8u

const val STI_ONLINESTATE_PAPER_JAM: UInt = 0x10u

const val STI_ONLINESTATE_PAPER_PROBLEM: UInt = 0x20u

const val STI_ONLINESTATE_OFFLINE: UInt = 0x40u

const val STI_ONLINESTATE_IO_ACTIVE: UInt = 0x80u

const val STI_ONLINESTATE_BUSY: UInt = 0x100u

const val STI_ONLINESTATE_TRANSFERRING: UInt = 0x200u

const val STI_ONLINESTATE_INITIALIZING: UInt = 0x400u

const val STI_ONLINESTATE_WARMING_UP: UInt = 0x800u

const val STI_ONLINESTATE_USER_INTERVENTION: UInt = 0x1000u

const val STI_ONLINESTATE_POWER_SAVE: UInt = 0x2000u

const val STI_EVENTHANDLING_ENABLED: UInt = 0x1u

const val STI_EVENTHANDLING_POLLING: UInt = 0x2u

const val STI_EVENTHANDLING_PENDING: UInt = 0x4u

const val STI_DIAGCODE_HWPRESENCE: UInt = 0x1u

const val STI_TRACE_INFORMATION: UInt = 0x1u

const val STI_TRACE_WARNING: UInt = 0x2u

const val STI_TRACE_ERROR: UInt = 0x4u

const val STI_SUBSCRIBE_FLAG_WINDOW: UInt = 0x1u

const val STI_SUBSCRIBE_FLAG_EVENT: UInt = 0x2u

const val MAX_NOTIFICATION_DATA: UInt = 0x40u

const val STI_ADD_DEVICE_BROADCAST_ACTION: String = "Arrival"

const val STI_REMOVE_DEVICE_BROADCAST_ACTION: String = "Removal"

const val STI_ADD_DEVICE_BROADCAST_STRING: String = "STI\\"

const val STI_REMOVE_DEVICE_BROADCAST_STRING: String = "STI\\"

const val STI_DEVICE_CREATE_STATUS: UInt = 0x1u

const val STI_DEVICE_CREATE_DATA: UInt = 0x2u

const val STI_DEVICE_CREATE_BOTH: UInt = 0x3u

const val STI_DEVICE_CREATE_MASK: UInt = 0xffffu

const val STIEDFL_ALLDEVICES: UInt = 0x0u

const val STIEDFL_ATTACHEDONLY: UInt = 0x1u

const val STI_RAW_RESERVED: UInt = 0x1000u

const val STI_OK: Int = 0

const val STI_ERROR_NO_ERROR: Int = 0

const val STI_NOTCONNECTED: Int = 1

const val STI_CHANGENOEFFECT: Int = 1

const val STIERR_OLD_VERSION: Int = -2147023746

const val STIERR_BETA_VERSION: Int = -2147023743

const val STIERR_BADDRIVER: Int = -2147024777

const val STIERR_DEVICENOTREG: Int = -2147221164

const val STIERR_OBJECTNOTFOUND: Int = -2147024894

const val STIERR_INVALID_PARAM: Int = -2147024809

const val STIERR_NOINTERFACE: Int = -2147467262

const val STIERR_GENERIC: Int = -2147467259

const val STIERR_OUTOFMEMORY: Int = -2147024882

const val STIERR_UNSUPPORTED: Int = -2147467263

const val STIERR_NOT_INITIALIZED: Int = -2147024875

const val STIERR_ALREADY_INITIALIZED: Int = -2147023649

const val STIERR_DEVICE_LOCKED: Int = -2147024863

const val STIERR_READONLY: Int = -2147024891

const val STIERR_NOTINITIALIZED: Int = -2147024891

const val STIERR_NEEDS_LOCK: Int = -2147024738

const val STIERR_SHARING_VIOLATION: Int = -2147024864

const val STIERR_HANDLEEXISTS: Int = -2147024713

const val STIERR_INVALID_DEVICE_NAME: Int = -2147024773

const val STIERR_INVALID_HW_TYPE: Int = -2147024883

const val STIERR_NOEVENTS: Int = -2147024637

const val STIERR_DEVICE_NOTREADY: Int = -2147024875

const val REGSTR_VAL_TYPE_W: String = "Type"

const val REGSTR_VAL_VENDOR_NAME_W: String = "Vendor"

const val REGSTR_VAL_DEVICETYPE_W: String = "DeviceType"

const val REGSTR_VAL_DEVICESUBTYPE_W: String = "DeviceSubType"

const val REGSTR_VAL_DEV_NAME_W: String = "DeviceName"

const val REGSTR_VAL_DRIVER_DESC_W: String = "DriverDesc"

const val REGSTR_VAL_FRIENDLY_NAME_W: String = "FriendlyName"

const val REGSTR_VAL_GENERIC_CAPS_W: String = "Capabilities"

const val REGSTR_VAL_HARDWARE_W: String = "HardwareConfig"

const val REGSTR_VAL_HARDWARE: String = "HardwareConfig"

const val REGSTR_VAL_DEVICE_NAME_W: String = "DriverDesc"

const val REGSTR_VAL_DATA_W: String = "DeviceData"

const val REGSTR_VAL_GUID_W: String = "GUID"

const val REGSTR_VAL_GUID: String = "GUID"

const val REGSTR_VAL_LAUNCH_APPS_W: String = "LaunchApplications"

const val REGSTR_VAL_LAUNCH_APPS: String = "LaunchApplications"

const val REGSTR_VAL_LAUNCHABLE_W: String = "Launchable"

const val REGSTR_VAL_LAUNCHABLE: String = "Launchable"

const val REGSTR_VAL_SHUTDOWNDELAY_W: String = "ShutdownIfUnusedDelay"

const val REGSTR_VAL_SHUTDOWNDELAY: String = "ShutdownIfUnusedDelay"

const val IS_DIGITAL_CAMERA_STR: String = "IsDigitalCamera"

const val IS_DIGITAL_CAMERA_VAL: UInt = 0x1u

const val SUPPORTS_MSCPLUS_STR: String = "SupportsMSCPlus"

const val SUPPORTS_MSCPLUS_VAL: UInt = 0x1u

const val STI_DEVICE_VALUE_TWAIN_NAME: String = "TwainDS"

const val STI_DEVICE_VALUE_ISIS_NAME: String = "ISISDriverName"

const val STI_DEVICE_VALUE_ICM_PROFILE: String = "ICMProfile"

const val STI_DEVICE_VALUE_DEFAULT_LAUNCHAPP: String = "DefaultLaunchApp"

const val STI_DEVICE_VALUE_TIMEOUT: String = "PollTimeout"

const val STI_DEVICE_VALUE_DISABLE_NOTIFICATIONS: String = "DisableNotifications"

const val REGSTR_VAL_BAUDRATE: String = "BaudRate"

const val STI_DEVICE_VALUE_TWAIN_NAME_A: String = "TwainDS"

const val STI_DEVICE_VALUE_ISIS_NAME_A: String = "ISISDriverName"

const val STI_DEVICE_VALUE_ICM_PROFILE_A: String = "ICMProfile"

const val STI_DEVICE_VALUE_DEFAULT_LAUNCHAPP_A: String = "DefaultLaunchApp"

const val STI_DEVICE_VALUE_TIMEOUT_A: String = "PollTimeout"

const val STI_DEVICE_VALUE_DISABLE_NOTIFICATIONS_A: String = "DisableNotifications"

const val REGSTR_VAL_BAUDRATE_A: String = "BaudRate"

val DEVPKEY_WIA_DeviceType: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x6bdd1fc6u, 0x810fu, 0x11d0u, 0xbec708002be2092fuL).place(fmtid.ptr)
    pid = 0x2u
}

val DEVPKEY_WIA_USDClassId: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x6bdd1fc6u, 0x810fu, 0x11d0u, 0xbec708002be2092fuL).place(fmtid.ptr)
    pid = 0x3u
}

const val STI_USD_GENCAP_NATIVE_PUSHSUPPORT: UInt = 0x1u

const val STI_DEVICE_CREATE_FOR_MONITOR: UInt = 0x1000000u

const val lDEFAULT_PREFETCH_SIZE: Int = 100

const val wcharREASSIGN_RECIPIENTS_DELIMITER: UShort = 59u

fun FaxConnectFaxServerA(MachineName: CPointer<*>?, FaxHandle: CPointer<*>?): Int = proc(procs, 0, "WINFAX.dll", "FaxConnectFaxServerA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(MachineName), address(FaxHandle))

fun FaxConnectFaxServerA(MachineName: CValuesRef<*>?, FaxHandle: CValuesRef<*>?): Int = memScoped { FaxConnectFaxServerA(MachineName?.getPointer(this), FaxHandle?.getPointer(this)) }

fun FaxConnectFaxServerW(MachineName: CPointer<*>?, FaxHandle: CPointer<*>?): Int = proc(procs, 1, "WINFAX.dll", "FaxConnectFaxServerW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(MachineName), address(FaxHandle))

fun FaxConnectFaxServerW(MachineName: CValuesRef<*>?, FaxHandle: CValuesRef<*>?): Int = memScoped { FaxConnectFaxServerW(MachineName?.getPointer(this), FaxHandle?.getPointer(this)) }

fun FaxClose(FaxHandle: CPointer<*>?): Int = proc(procs, 2, "WINFAX.dll", "FaxClose").toCPointer<CFunction<(Long) -> Int>>()!!(address(FaxHandle))

fun FaxClose(FaxHandle: CValuesRef<*>?): Int = memScoped { FaxClose(FaxHandle?.getPointer(this)) }

fun FaxOpenPort(FaxHandle: CPointer<*>?, DeviceId: UInt, Flags: UInt, FaxPortHandle: CPointer<*>?): Int = proc(procs, 3, "WINFAX.dll", "FaxOpenPort").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(FaxHandle), DeviceId.toInt(), Flags.toInt(), address(FaxPortHandle))

fun FaxOpenPort(FaxHandle: CValuesRef<*>?, DeviceId: UInt, Flags: UInt, FaxPortHandle: CValuesRef<*>?): Int = memScoped { FaxOpenPort(FaxHandle?.getPointer(this), DeviceId, Flags, FaxPortHandle?.getPointer(this)) }

fun FaxCompleteJobParamsA(JobParams: CPointer<*>?, CoverpageInfo: CPointer<*>?): Int = proc(procs, 4, "WINFAX.dll", "FaxCompleteJobParamsA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(JobParams), address(CoverpageInfo))

fun FaxCompleteJobParamsA(JobParams: CValuesRef<*>?, CoverpageInfo: CValuesRef<*>?): Int = memScoped { FaxCompleteJobParamsA(JobParams?.getPointer(this), CoverpageInfo?.getPointer(this)) }

fun FaxCompleteJobParamsW(JobParams: CPointer<*>?, CoverpageInfo: CPointer<*>?): Int = proc(procs, 5, "WINFAX.dll", "FaxCompleteJobParamsW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(JobParams), address(CoverpageInfo))

fun FaxCompleteJobParamsW(JobParams: CValuesRef<*>?, CoverpageInfo: CValuesRef<*>?): Int = memScoped { FaxCompleteJobParamsW(JobParams?.getPointer(this), CoverpageInfo?.getPointer(this)) }

fun FaxSendDocumentA(FaxHandle: CPointer<*>?, FileName: CPointer<*>?, JobParams: CPointer<*>?, CoverpageInfo: CPointer<*>?, FaxJobId: CPointer<*>?): Int = proc(procs, 6, "WINFAX.dll", "FaxSendDocumentA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(FaxHandle), address(FileName), address(JobParams), address(CoverpageInfo), address(FaxJobId))

fun FaxSendDocumentA(FaxHandle: CValuesRef<*>?, FileName: CValuesRef<*>?, JobParams: CValuesRef<*>?, CoverpageInfo: CValuesRef<*>?, FaxJobId: CValuesRef<*>?): Int = memScoped { FaxSendDocumentA(FaxHandle?.getPointer(this), FileName?.getPointer(this), JobParams?.getPointer(this), CoverpageInfo?.getPointer(this), FaxJobId?.getPointer(this)) }

fun FaxSendDocumentW(FaxHandle: CPointer<*>?, FileName: CPointer<*>?, JobParams: CPointer<*>?, CoverpageInfo: CPointer<*>?, FaxJobId: CPointer<*>?): Int = proc(procs, 7, "WINFAX.dll", "FaxSendDocumentW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(FaxHandle), address(FileName), address(JobParams), address(CoverpageInfo), address(FaxJobId))

fun FaxSendDocumentW(FaxHandle: CValuesRef<*>?, FileName: CValuesRef<*>?, JobParams: CValuesRef<*>?, CoverpageInfo: CValuesRef<*>?, FaxJobId: CValuesRef<*>?): Int = memScoped { FaxSendDocumentW(FaxHandle?.getPointer(this), FileName?.getPointer(this), JobParams?.getPointer(this), CoverpageInfo?.getPointer(this), FaxJobId?.getPointer(this)) }

fun FaxSendDocumentForBroadcastA(FaxHandle: CPointer<*>?, FileName: CPointer<*>?, FaxJobId: CPointer<*>?, FaxRecipientCallback: CPointer<*>?, Context: CPointer<*>?): Int = proc(procs, 8, "WINFAX.dll", "FaxSendDocumentForBroadcastA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(FaxHandle), address(FileName), address(FaxJobId), address(FaxRecipientCallback), address(Context))

fun FaxSendDocumentForBroadcastA(FaxHandle: CValuesRef<*>?, FileName: CValuesRef<*>?, FaxJobId: CValuesRef<*>?, FaxRecipientCallback: CValuesRef<*>?, Context: CValuesRef<*>?): Int = memScoped { FaxSendDocumentForBroadcastA(FaxHandle?.getPointer(this), FileName?.getPointer(this), FaxJobId?.getPointer(this), FaxRecipientCallback?.getPointer(this), Context?.getPointer(this)) }

fun FaxSendDocumentForBroadcastW(FaxHandle: CPointer<*>?, FileName: CPointer<*>?, FaxJobId: CPointer<*>?, FaxRecipientCallback: CPointer<*>?, Context: CPointer<*>?): Int = proc(procs, 9, "WINFAX.dll", "FaxSendDocumentForBroadcastW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(FaxHandle), address(FileName), address(FaxJobId), address(FaxRecipientCallback), address(Context))

fun FaxSendDocumentForBroadcastW(FaxHandle: CValuesRef<*>?, FileName: CValuesRef<*>?, FaxJobId: CValuesRef<*>?, FaxRecipientCallback: CValuesRef<*>?, Context: CValuesRef<*>?): Int = memScoped { FaxSendDocumentForBroadcastW(FaxHandle?.getPointer(this), FileName?.getPointer(this), FaxJobId?.getPointer(this), FaxRecipientCallback?.getPointer(this), Context?.getPointer(this)) }

fun FaxEnumJobsA(FaxHandle: CPointer<*>?, JobEntry: CPointer<*>?, JobsReturned: CPointer<*>?): Int = proc(procs, 10, "WINFAX.dll", "FaxEnumJobsA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(FaxHandle), address(JobEntry), address(JobsReturned))

fun FaxEnumJobsA(FaxHandle: CValuesRef<*>?, JobEntry: CValuesRef<*>?, JobsReturned: CValuesRef<*>?): Int = memScoped { FaxEnumJobsA(FaxHandle?.getPointer(this), JobEntry?.getPointer(this), JobsReturned?.getPointer(this)) }

fun FaxEnumJobsW(FaxHandle: CPointer<*>?, JobEntry: CPointer<*>?, JobsReturned: CPointer<*>?): Int = proc(procs, 11, "WINFAX.dll", "FaxEnumJobsW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(FaxHandle), address(JobEntry), address(JobsReturned))

fun FaxEnumJobsW(FaxHandle: CValuesRef<*>?, JobEntry: CValuesRef<*>?, JobsReturned: CValuesRef<*>?): Int = memScoped { FaxEnumJobsW(FaxHandle?.getPointer(this), JobEntry?.getPointer(this), JobsReturned?.getPointer(this)) }

fun FaxGetJobA(FaxHandle: CPointer<*>?, JobId: UInt, JobEntry: CPointer<*>?): Int = proc(procs, 12, "WINFAX.dll", "FaxGetJobA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(FaxHandle), JobId.toInt(), address(JobEntry))

fun FaxGetJobA(FaxHandle: CValuesRef<*>?, JobId: UInt, JobEntry: CValuesRef<*>?): Int = memScoped { FaxGetJobA(FaxHandle?.getPointer(this), JobId, JobEntry?.getPointer(this)) }

fun FaxGetJobW(FaxHandle: CPointer<*>?, JobId: UInt, JobEntry: CPointer<*>?): Int = proc(procs, 13, "WINFAX.dll", "FaxGetJobW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(FaxHandle), JobId.toInt(), address(JobEntry))

fun FaxGetJobW(FaxHandle: CValuesRef<*>?, JobId: UInt, JobEntry: CValuesRef<*>?): Int = memScoped { FaxGetJobW(FaxHandle?.getPointer(this), JobId, JobEntry?.getPointer(this)) }

fun FaxSetJobA(FaxHandle: CPointer<*>?, JobId: UInt, Command: UInt, JobEntry: CPointer<*>?): Int = proc(procs, 14, "WINFAX.dll", "FaxSetJobA").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(FaxHandle), JobId.toInt(), Command.toInt(), address(JobEntry))

fun FaxSetJobA(FaxHandle: CValuesRef<*>?, JobId: UInt, Command: UInt, JobEntry: CValuesRef<*>?): Int = memScoped { FaxSetJobA(FaxHandle?.getPointer(this), JobId, Command, JobEntry?.getPointer(this)) }

fun FaxSetJobW(FaxHandle: CPointer<*>?, JobId: UInt, Command: UInt, JobEntry: CPointer<*>?): Int = proc(procs, 15, "WINFAX.dll", "FaxSetJobW").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(FaxHandle), JobId.toInt(), Command.toInt(), address(JobEntry))

fun FaxSetJobW(FaxHandle: CValuesRef<*>?, JobId: UInt, Command: UInt, JobEntry: CValuesRef<*>?): Int = memScoped { FaxSetJobW(FaxHandle?.getPointer(this), JobId, Command, JobEntry?.getPointer(this)) }

fun FaxGetPageData(FaxHandle: CPointer<*>?, JobId: UInt, Buffer: CPointer<*>?, BufferSize: CPointer<*>?, ImageWidth: CPointer<*>?, ImageHeight: CPointer<*>?): Int = proc(procs, 16, "WINFAX.dll", "FaxGetPageData").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(FaxHandle), JobId.toInt(), address(Buffer), address(BufferSize), address(ImageWidth), address(ImageHeight))

fun FaxGetPageData(FaxHandle: CValuesRef<*>?, JobId: UInt, Buffer: CValuesRef<*>?, BufferSize: CValuesRef<*>?, ImageWidth: CValuesRef<*>?, ImageHeight: CValuesRef<*>?): Int = memScoped { FaxGetPageData(FaxHandle?.getPointer(this), JobId, Buffer?.getPointer(this), BufferSize?.getPointer(this), ImageWidth?.getPointer(this), ImageHeight?.getPointer(this)) }

fun FaxGetDeviceStatusA(FaxPortHandle: CPointer<*>?, DeviceStatus: CPointer<*>?): Int = proc(procs, 17, "WINFAX.dll", "FaxGetDeviceStatusA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(FaxPortHandle), address(DeviceStatus))

fun FaxGetDeviceStatusA(FaxPortHandle: CValuesRef<*>?, DeviceStatus: CValuesRef<*>?): Int = memScoped { FaxGetDeviceStatusA(FaxPortHandle?.getPointer(this), DeviceStatus?.getPointer(this)) }

fun FaxGetDeviceStatusW(FaxPortHandle: CPointer<*>?, DeviceStatus: CPointer<*>?): Int = proc(procs, 18, "WINFAX.dll", "FaxGetDeviceStatusW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(FaxPortHandle), address(DeviceStatus))

fun FaxGetDeviceStatusW(FaxPortHandle: CValuesRef<*>?, DeviceStatus: CValuesRef<*>?): Int = memScoped { FaxGetDeviceStatusW(FaxPortHandle?.getPointer(this), DeviceStatus?.getPointer(this)) }

fun FaxAbort(FaxHandle: CPointer<*>?, JobId: UInt): Int = proc(procs, 19, "WINFAX.dll", "FaxAbort").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(FaxHandle), JobId.toInt())

fun FaxAbort(FaxHandle: CValuesRef<*>?, JobId: UInt): Int = memScoped { FaxAbort(FaxHandle?.getPointer(this), JobId) }

fun FaxGetConfigurationA(FaxHandle: CPointer<*>?, FaxConfig: CPointer<*>?): Int = proc(procs, 20, "WINFAX.dll", "FaxGetConfigurationA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(FaxHandle), address(FaxConfig))

fun FaxGetConfigurationA(FaxHandle: CValuesRef<*>?, FaxConfig: CValuesRef<*>?): Int = memScoped { FaxGetConfigurationA(FaxHandle?.getPointer(this), FaxConfig?.getPointer(this)) }

fun FaxGetConfigurationW(FaxHandle: CPointer<*>?, FaxConfig: CPointer<*>?): Int = proc(procs, 21, "WINFAX.dll", "FaxGetConfigurationW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(FaxHandle), address(FaxConfig))

fun FaxGetConfigurationW(FaxHandle: CValuesRef<*>?, FaxConfig: CValuesRef<*>?): Int = memScoped { FaxGetConfigurationW(FaxHandle?.getPointer(this), FaxConfig?.getPointer(this)) }

fun FaxSetConfigurationA(FaxHandle: CPointer<*>?, FaxConfig: CPointer<*>?): Int = proc(procs, 22, "WINFAX.dll", "FaxSetConfigurationA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(FaxHandle), address(FaxConfig))

fun FaxSetConfigurationA(FaxHandle: CValuesRef<*>?, FaxConfig: CValuesRef<*>?): Int = memScoped { FaxSetConfigurationA(FaxHandle?.getPointer(this), FaxConfig?.getPointer(this)) }

fun FaxSetConfigurationW(FaxHandle: CPointer<*>?, FaxConfig: CPointer<*>?): Int = proc(procs, 23, "WINFAX.dll", "FaxSetConfigurationW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(FaxHandle), address(FaxConfig))

fun FaxSetConfigurationW(FaxHandle: CValuesRef<*>?, FaxConfig: CValuesRef<*>?): Int = memScoped { FaxSetConfigurationW(FaxHandle?.getPointer(this), FaxConfig?.getPointer(this)) }

fun FaxGetLoggingCategoriesA(FaxHandle: CPointer<*>?, Categories: CPointer<*>?, NumberCategories: CPointer<*>?): Int = proc(procs, 24, "WINFAX.dll", "FaxGetLoggingCategoriesA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(FaxHandle), address(Categories), address(NumberCategories))

fun FaxGetLoggingCategoriesA(FaxHandle: CValuesRef<*>?, Categories: CValuesRef<*>?, NumberCategories: CValuesRef<*>?): Int = memScoped { FaxGetLoggingCategoriesA(FaxHandle?.getPointer(this), Categories?.getPointer(this), NumberCategories?.getPointer(this)) }

fun FaxGetLoggingCategoriesW(FaxHandle: CPointer<*>?, Categories: CPointer<*>?, NumberCategories: CPointer<*>?): Int = proc(procs, 25, "WINFAX.dll", "FaxGetLoggingCategoriesW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(FaxHandle), address(Categories), address(NumberCategories))

fun FaxGetLoggingCategoriesW(FaxHandle: CValuesRef<*>?, Categories: CValuesRef<*>?, NumberCategories: CValuesRef<*>?): Int = memScoped { FaxGetLoggingCategoriesW(FaxHandle?.getPointer(this), Categories?.getPointer(this), NumberCategories?.getPointer(this)) }

fun FaxSetLoggingCategoriesA(FaxHandle: CPointer<*>?, Categories: CPointer<*>?, NumberCategories: UInt): Int = proc(procs, 26, "WINFAX.dll", "FaxSetLoggingCategoriesA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(FaxHandle), address(Categories), NumberCategories.toInt())

fun FaxSetLoggingCategoriesA(FaxHandle: CValuesRef<*>?, Categories: CValuesRef<*>?, NumberCategories: UInt): Int = memScoped { FaxSetLoggingCategoriesA(FaxHandle?.getPointer(this), Categories?.getPointer(this), NumberCategories) }

fun FaxSetLoggingCategoriesW(FaxHandle: CPointer<*>?, Categories: CPointer<*>?, NumberCategories: UInt): Int = proc(procs, 27, "WINFAX.dll", "FaxSetLoggingCategoriesW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(FaxHandle), address(Categories), NumberCategories.toInt())

fun FaxSetLoggingCategoriesW(FaxHandle: CValuesRef<*>?, Categories: CValuesRef<*>?, NumberCategories: UInt): Int = memScoped { FaxSetLoggingCategoriesW(FaxHandle?.getPointer(this), Categories?.getPointer(this), NumberCategories) }

fun FaxEnumPortsA(FaxHandle: CPointer<*>?, PortInfo: CPointer<*>?, PortsReturned: CPointer<*>?): Int = proc(procs, 28, "WINFAX.dll", "FaxEnumPortsA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(FaxHandle), address(PortInfo), address(PortsReturned))

fun FaxEnumPortsA(FaxHandle: CValuesRef<*>?, PortInfo: CValuesRef<*>?, PortsReturned: CValuesRef<*>?): Int = memScoped { FaxEnumPortsA(FaxHandle?.getPointer(this), PortInfo?.getPointer(this), PortsReturned?.getPointer(this)) }

fun FaxEnumPortsW(FaxHandle: CPointer<*>?, PortInfo: CPointer<*>?, PortsReturned: CPointer<*>?): Int = proc(procs, 29, "WINFAX.dll", "FaxEnumPortsW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(FaxHandle), address(PortInfo), address(PortsReturned))

fun FaxEnumPortsW(FaxHandle: CValuesRef<*>?, PortInfo: CValuesRef<*>?, PortsReturned: CValuesRef<*>?): Int = memScoped { FaxEnumPortsW(FaxHandle?.getPointer(this), PortInfo?.getPointer(this), PortsReturned?.getPointer(this)) }

fun FaxGetPortA(FaxPortHandle: CPointer<*>?, PortInfo: CPointer<*>?): Int = proc(procs, 30, "WINFAX.dll", "FaxGetPortA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(FaxPortHandle), address(PortInfo))

fun FaxGetPortA(FaxPortHandle: CValuesRef<*>?, PortInfo: CValuesRef<*>?): Int = memScoped { FaxGetPortA(FaxPortHandle?.getPointer(this), PortInfo?.getPointer(this)) }

fun FaxGetPortW(FaxPortHandle: CPointer<*>?, PortInfo: CPointer<*>?): Int = proc(procs, 31, "WINFAX.dll", "FaxGetPortW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(FaxPortHandle), address(PortInfo))

fun FaxGetPortW(FaxPortHandle: CValuesRef<*>?, PortInfo: CValuesRef<*>?): Int = memScoped { FaxGetPortW(FaxPortHandle?.getPointer(this), PortInfo?.getPointer(this)) }

fun FaxSetPortA(FaxPortHandle: CPointer<*>?, PortInfo: CPointer<*>?): Int = proc(procs, 32, "WINFAX.dll", "FaxSetPortA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(FaxPortHandle), address(PortInfo))

fun FaxSetPortA(FaxPortHandle: CValuesRef<*>?, PortInfo: CValuesRef<*>?): Int = memScoped { FaxSetPortA(FaxPortHandle?.getPointer(this), PortInfo?.getPointer(this)) }

fun FaxSetPortW(FaxPortHandle: CPointer<*>?, PortInfo: CPointer<*>?): Int = proc(procs, 33, "WINFAX.dll", "FaxSetPortW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(FaxPortHandle), address(PortInfo))

fun FaxSetPortW(FaxPortHandle: CValuesRef<*>?, PortInfo: CValuesRef<*>?): Int = memScoped { FaxSetPortW(FaxPortHandle?.getPointer(this), PortInfo?.getPointer(this)) }

fun FaxEnumRoutingMethodsA(FaxPortHandle: CPointer<*>?, RoutingMethod: CPointer<*>?, MethodsReturned: CPointer<*>?): Int = proc(procs, 34, "WINFAX.dll", "FaxEnumRoutingMethodsA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(FaxPortHandle), address(RoutingMethod), address(MethodsReturned))

fun FaxEnumRoutingMethodsA(FaxPortHandle: CValuesRef<*>?, RoutingMethod: CValuesRef<*>?, MethodsReturned: CValuesRef<*>?): Int = memScoped { FaxEnumRoutingMethodsA(FaxPortHandle?.getPointer(this), RoutingMethod?.getPointer(this), MethodsReturned?.getPointer(this)) }

fun FaxEnumRoutingMethodsW(FaxPortHandle: CPointer<*>?, RoutingMethod: CPointer<*>?, MethodsReturned: CPointer<*>?): Int = proc(procs, 35, "WINFAX.dll", "FaxEnumRoutingMethodsW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(FaxPortHandle), address(RoutingMethod), address(MethodsReturned))

fun FaxEnumRoutingMethodsW(FaxPortHandle: CValuesRef<*>?, RoutingMethod: CValuesRef<*>?, MethodsReturned: CValuesRef<*>?): Int = memScoped { FaxEnumRoutingMethodsW(FaxPortHandle?.getPointer(this), RoutingMethod?.getPointer(this), MethodsReturned?.getPointer(this)) }

fun FaxEnableRoutingMethodA(FaxPortHandle: CPointer<*>?, RoutingGuid: CPointer<*>?, Enabled: Int): Int = proc(procs, 36, "WINFAX.dll", "FaxEnableRoutingMethodA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(FaxPortHandle), address(RoutingGuid), Enabled)

fun FaxEnableRoutingMethodA(FaxPortHandle: CValuesRef<*>?, RoutingGuid: CValuesRef<*>?, Enabled: Int): Int = memScoped { FaxEnableRoutingMethodA(FaxPortHandle?.getPointer(this), RoutingGuid?.getPointer(this), Enabled) }

fun FaxEnableRoutingMethodW(FaxPortHandle: CPointer<*>?, RoutingGuid: CPointer<*>?, Enabled: Int): Int = proc(procs, 37, "WINFAX.dll", "FaxEnableRoutingMethodW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(FaxPortHandle), address(RoutingGuid), Enabled)

fun FaxEnableRoutingMethodW(FaxPortHandle: CValuesRef<*>?, RoutingGuid: CValuesRef<*>?, Enabled: Int): Int = memScoped { FaxEnableRoutingMethodW(FaxPortHandle?.getPointer(this), RoutingGuid?.getPointer(this), Enabled) }

fun FaxEnumGlobalRoutingInfoA(FaxHandle: CPointer<*>?, RoutingInfo: CPointer<*>?, MethodsReturned: CPointer<*>?): Int = proc(procs, 38, "WINFAX.dll", "FaxEnumGlobalRoutingInfoA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(FaxHandle), address(RoutingInfo), address(MethodsReturned))

fun FaxEnumGlobalRoutingInfoA(FaxHandle: CValuesRef<*>?, RoutingInfo: CValuesRef<*>?, MethodsReturned: CValuesRef<*>?): Int = memScoped { FaxEnumGlobalRoutingInfoA(FaxHandle?.getPointer(this), RoutingInfo?.getPointer(this), MethodsReturned?.getPointer(this)) }

fun FaxEnumGlobalRoutingInfoW(FaxHandle: CPointer<*>?, RoutingInfo: CPointer<*>?, MethodsReturned: CPointer<*>?): Int = proc(procs, 39, "WINFAX.dll", "FaxEnumGlobalRoutingInfoW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(FaxHandle), address(RoutingInfo), address(MethodsReturned))

fun FaxEnumGlobalRoutingInfoW(FaxHandle: CValuesRef<*>?, RoutingInfo: CValuesRef<*>?, MethodsReturned: CValuesRef<*>?): Int = memScoped { FaxEnumGlobalRoutingInfoW(FaxHandle?.getPointer(this), RoutingInfo?.getPointer(this), MethodsReturned?.getPointer(this)) }

fun FaxSetGlobalRoutingInfoA(FaxHandle: CPointer<*>?, RoutingInfo: CPointer<*>?): Int = proc(procs, 40, "WINFAX.dll", "FaxSetGlobalRoutingInfoA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(FaxHandle), address(RoutingInfo))

fun FaxSetGlobalRoutingInfoA(FaxHandle: CValuesRef<*>?, RoutingInfo: CValuesRef<*>?): Int = memScoped { FaxSetGlobalRoutingInfoA(FaxHandle?.getPointer(this), RoutingInfo?.getPointer(this)) }

fun FaxSetGlobalRoutingInfoW(FaxHandle: CPointer<*>?, RoutingInfo: CPointer<*>?): Int = proc(procs, 41, "WINFAX.dll", "FaxSetGlobalRoutingInfoW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(FaxHandle), address(RoutingInfo))

fun FaxSetGlobalRoutingInfoW(FaxHandle: CValuesRef<*>?, RoutingInfo: CValuesRef<*>?): Int = memScoped { FaxSetGlobalRoutingInfoW(FaxHandle?.getPointer(this), RoutingInfo?.getPointer(this)) }

fun FaxGetRoutingInfoA(FaxPortHandle: CPointer<*>?, RoutingGuid: CPointer<*>?, RoutingInfoBuffer: CPointer<*>?, RoutingInfoBufferSize: CPointer<*>?): Int = proc(procs, 42, "WINFAX.dll", "FaxGetRoutingInfoA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(FaxPortHandle), address(RoutingGuid), address(RoutingInfoBuffer), address(RoutingInfoBufferSize))

fun FaxGetRoutingInfoA(FaxPortHandle: CValuesRef<*>?, RoutingGuid: CValuesRef<*>?, RoutingInfoBuffer: CValuesRef<*>?, RoutingInfoBufferSize: CValuesRef<*>?): Int = memScoped { FaxGetRoutingInfoA(FaxPortHandle?.getPointer(this), RoutingGuid?.getPointer(this), RoutingInfoBuffer?.getPointer(this), RoutingInfoBufferSize?.getPointer(this)) }

fun FaxGetRoutingInfoW(FaxPortHandle: CPointer<*>?, RoutingGuid: CPointer<*>?, RoutingInfoBuffer: CPointer<*>?, RoutingInfoBufferSize: CPointer<*>?): Int = proc(procs, 43, "WINFAX.dll", "FaxGetRoutingInfoW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(FaxPortHandle), address(RoutingGuid), address(RoutingInfoBuffer), address(RoutingInfoBufferSize))

fun FaxGetRoutingInfoW(FaxPortHandle: CValuesRef<*>?, RoutingGuid: CValuesRef<*>?, RoutingInfoBuffer: CValuesRef<*>?, RoutingInfoBufferSize: CValuesRef<*>?): Int = memScoped { FaxGetRoutingInfoW(FaxPortHandle?.getPointer(this), RoutingGuid?.getPointer(this), RoutingInfoBuffer?.getPointer(this), RoutingInfoBufferSize?.getPointer(this)) }

fun FaxSetRoutingInfoA(FaxPortHandle: CPointer<*>?, RoutingGuid: CPointer<*>?, RoutingInfoBuffer: CPointer<*>?, RoutingInfoBufferSize: UInt): Int = proc(procs, 44, "WINFAX.dll", "FaxSetRoutingInfoA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(FaxPortHandle), address(RoutingGuid), address(RoutingInfoBuffer), RoutingInfoBufferSize.toInt())

fun FaxSetRoutingInfoA(FaxPortHandle: CValuesRef<*>?, RoutingGuid: CValuesRef<*>?, RoutingInfoBuffer: CValuesRef<*>?, RoutingInfoBufferSize: UInt): Int = memScoped { FaxSetRoutingInfoA(FaxPortHandle?.getPointer(this), RoutingGuid?.getPointer(this), RoutingInfoBuffer?.getPointer(this), RoutingInfoBufferSize) }

fun FaxSetRoutingInfoW(FaxPortHandle: CPointer<*>?, RoutingGuid: CPointer<*>?, RoutingInfoBuffer: CPointer<*>?, RoutingInfoBufferSize: UInt): Int = proc(procs, 45, "WINFAX.dll", "FaxSetRoutingInfoW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(FaxPortHandle), address(RoutingGuid), address(RoutingInfoBuffer), RoutingInfoBufferSize.toInt())

fun FaxSetRoutingInfoW(FaxPortHandle: CValuesRef<*>?, RoutingGuid: CValuesRef<*>?, RoutingInfoBuffer: CValuesRef<*>?, RoutingInfoBufferSize: UInt): Int = memScoped { FaxSetRoutingInfoW(FaxPortHandle?.getPointer(this), RoutingGuid?.getPointer(this), RoutingInfoBuffer?.getPointer(this), RoutingInfoBufferSize) }

fun FaxInitializeEventQueue(FaxHandle: CPointer<*>?, CompletionPort: CPointer<*>?, CompletionKey: ULong, hWnd: CPointer<*>?, MessageStart: UInt): Int = proc(procs, 46, "WINFAX.dll", "FaxInitializeEventQueue").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(FaxHandle), address(CompletionPort), CompletionKey.toLong(), address(hWnd), MessageStart.toInt())

fun FaxInitializeEventQueue(FaxHandle: CValuesRef<*>?, CompletionPort: CValuesRef<*>?, CompletionKey: ULong, hWnd: CValuesRef<*>?, MessageStart: UInt): Int = memScoped { FaxInitializeEventQueue(FaxHandle?.getPointer(this), CompletionPort?.getPointer(this), CompletionKey, hWnd?.getPointer(this), MessageStart) }

fun FaxFreeBuffer(Buffer: CPointer<*>?): Unit = proc(procs, 47, "WINFAX.dll", "FaxFreeBuffer").toCPointer<CFunction<(Long) -> Unit>>()!!(address(Buffer))

fun FaxFreeBuffer(Buffer: CValuesRef<*>?): Unit = memScoped { FaxFreeBuffer(Buffer?.getPointer(this)) }

fun FaxStartPrintJobA(PrinterName: CPointer<*>?, PrintInfo: CPointer<*>?, FaxJobId: CPointer<*>?, FaxContextInfo: CPointer<*>?): Int = proc(procs, 48, "WINFAX.dll", "FaxStartPrintJobA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(PrinterName), address(PrintInfo), address(FaxJobId), address(FaxContextInfo))

fun FaxStartPrintJobA(PrinterName: CValuesRef<*>?, PrintInfo: CValuesRef<*>?, FaxJobId: CValuesRef<*>?, FaxContextInfo: CValuesRef<*>?): Int = memScoped { FaxStartPrintJobA(PrinterName?.getPointer(this), PrintInfo?.getPointer(this), FaxJobId?.getPointer(this), FaxContextInfo?.getPointer(this)) }

fun FaxStartPrintJobW(PrinterName: CPointer<*>?, PrintInfo: CPointer<*>?, FaxJobId: CPointer<*>?, FaxContextInfo: CPointer<*>?): Int = proc(procs, 49, "WINFAX.dll", "FaxStartPrintJobW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(PrinterName), address(PrintInfo), address(FaxJobId), address(FaxContextInfo))

fun FaxStartPrintJobW(PrinterName: CValuesRef<*>?, PrintInfo: CValuesRef<*>?, FaxJobId: CValuesRef<*>?, FaxContextInfo: CValuesRef<*>?): Int = memScoped { FaxStartPrintJobW(PrinterName?.getPointer(this), PrintInfo?.getPointer(this), FaxJobId?.getPointer(this), FaxContextInfo?.getPointer(this)) }

fun FaxPrintCoverPageA(FaxContextInfo: CPointer<*>?, CoverPageInfo: CPointer<*>?): Int = proc(procs, 50, "WINFAX.dll", "FaxPrintCoverPageA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(FaxContextInfo), address(CoverPageInfo))

fun FaxPrintCoverPageA(FaxContextInfo: CValuesRef<*>?, CoverPageInfo: CValuesRef<*>?): Int = memScoped { FaxPrintCoverPageA(FaxContextInfo?.getPointer(this), CoverPageInfo?.getPointer(this)) }

fun FaxPrintCoverPageW(FaxContextInfo: CPointer<*>?, CoverPageInfo: CPointer<*>?): Int = proc(procs, 51, "WINFAX.dll", "FaxPrintCoverPageW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(FaxContextInfo), address(CoverPageInfo))

fun FaxPrintCoverPageW(FaxContextInfo: CValuesRef<*>?, CoverPageInfo: CValuesRef<*>?): Int = memScoped { FaxPrintCoverPageW(FaxContextInfo?.getPointer(this), CoverPageInfo?.getPointer(this)) }

fun FaxRegisterServiceProviderW(DeviceProvider: CPointer<*>?, FriendlyName: CPointer<*>?, ImageName: CPointer<*>?, TspName: CPointer<*>?): Int = proc(procs, 52, "WINFAX.dll", "FaxRegisterServiceProviderW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(DeviceProvider), address(FriendlyName), address(ImageName), address(TspName))

fun FaxRegisterServiceProviderW(DeviceProvider: CValuesRef<*>?, FriendlyName: CValuesRef<*>?, ImageName: CValuesRef<*>?, TspName: CValuesRef<*>?): Int = memScoped { FaxRegisterServiceProviderW(DeviceProvider?.getPointer(this), FriendlyName?.getPointer(this), ImageName?.getPointer(this), TspName?.getPointer(this)) }

fun FaxUnregisterServiceProviderW(DeviceProvider: CPointer<*>?): Int = proc(procs, 53, "WINFAX.dll", "FaxUnregisterServiceProviderW").toCPointer<CFunction<(Long) -> Int>>()!!(address(DeviceProvider))

fun FaxUnregisterServiceProviderW(DeviceProvider: CValuesRef<*>?): Int = memScoped { FaxUnregisterServiceProviderW(DeviceProvider?.getPointer(this)) }

fun FaxRegisterRoutingExtensionW(FaxHandle: CPointer<*>?, ExtensionName: CPointer<*>?, FriendlyName: CPointer<*>?, ImageName: CPointer<*>?, CallBack: CPointer<*>?, Context: CPointer<*>?): Int = proc(procs, 54, "WINFAX.dll", "FaxRegisterRoutingExtensionW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(FaxHandle), address(ExtensionName), address(FriendlyName), address(ImageName), address(CallBack), address(Context))

fun FaxRegisterRoutingExtensionW(FaxHandle: CValuesRef<*>?, ExtensionName: CValuesRef<*>?, FriendlyName: CValuesRef<*>?, ImageName: CValuesRef<*>?, CallBack: CValuesRef<*>?, Context: CValuesRef<*>?): Int = memScoped { FaxRegisterRoutingExtensionW(FaxHandle?.getPointer(this), ExtensionName?.getPointer(this), FriendlyName?.getPointer(this), ImageName?.getPointer(this), CallBack?.getPointer(this), Context?.getPointer(this)) }

fun FaxAccessCheck(FaxHandle: CPointer<*>?, AccessMask: UInt): Int = proc(procs, 55, "WINFAX.dll", "FaxAccessCheck").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(FaxHandle), AccessMask.toInt())

fun FaxAccessCheck(FaxHandle: CValuesRef<*>?, AccessMask: UInt): Int = memScoped { FaxAccessCheck(FaxHandle?.getPointer(this), AccessMask) }

fun CanSendToFaxRecipient(): Int = proc(procs, 56, "fxsutility.dll", "CanSendToFaxRecipient").toCPointer<CFunction<() -> Int>>()!!()

fun SendToFaxRecipient(sndMode: Int, lpFileName: CPointer<*>?): UInt = proc(procs, 57, "fxsutility.dll", "SendToFaxRecipient").toCPointer<CFunction<(Int, Long) -> Int>>()!!(sndMode, address(lpFileName)).toUInt()

fun SendToFaxRecipient(sndMode: Int, lpFileName: CValuesRef<*>?): UInt = memScoped { SendToFaxRecipient(sndMode, lpFileName?.getPointer(this)) }

fun StiCreateInstanceW(hinst: CPointer<*>?, dwVer: UInt, ppSti: CPointer<*>?, punkOuter: CPointer<*>?): Int = proc(procs, 58, "STI.dll", "StiCreateInstanceW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hinst), dwVer.toInt(), address(ppSti), address(punkOuter))

fun StiCreateInstanceW(hinst: CValuesRef<*>?, dwVer: UInt, ppSti: CValuesRef<*>?, punkOuter: CValuesRef<*>?): Int = memScoped { StiCreateInstanceW(hinst?.getPointer(this), dwVer, ppSti?.getPointer(this), punkOuter?.getPointer(this)) }

typealias FAXROUTE_ENABLE = Int

const val QUERY_STATUS: Int = -1

const val STATUS_DISABLE: Int = 0

const val STATUS_ENABLE: Int = 1

typealias FAX_ACCESS_RIGHTS_ENUM = Int

const val farSUBMIT_LOW: Int = 1

const val farSUBMIT_NORMAL: Int = 2

const val farSUBMIT_HIGH: Int = 4

const val farQUERY_JOBS: Int = 8

const val farMANAGE_JOBS: Int = 16

const val farQUERY_CONFIG: Int = 32

const val farMANAGE_CONFIG: Int = 64

const val farQUERY_IN_ARCHIVE: Int = 128

const val farMANAGE_IN_ARCHIVE: Int = 256

const val farQUERY_OUT_ARCHIVE: Int = 512

const val farMANAGE_OUT_ARCHIVE: Int = 1024

typealias FAX_ACCESS_RIGHTS_ENUM_2 = Int

const val far2SUBMIT_LOW: Int = 1

const val far2SUBMIT_NORMAL: Int = 2

const val far2SUBMIT_HIGH: Int = 4

const val far2QUERY_OUT_JOBS: Int = 8

const val far2MANAGE_OUT_JOBS: Int = 16

const val far2QUERY_CONFIG: Int = 32

const val far2MANAGE_CONFIG: Int = 64

const val far2QUERY_ARCHIVES: Int = 128

const val far2MANAGE_ARCHIVES: Int = 256

const val far2MANAGE_RECEIVE_FOLDER: Int = 512

typealias FAX_ACCOUNT_EVENTS_TYPE_ENUM = Int

const val faetNONE: Int = 0

const val faetIN_QUEUE: Int = 1

const val faetOUT_QUEUE: Int = 2

const val faetIN_ARCHIVE: Int = 4

const val faetOUT_ARCHIVE: Int = 8

const val faetFXSSVC_ENDED: Int = 16

class FAX_CONFIGURATIONA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Retries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var RetryDelay: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var DirtyDays: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Branding: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var UseDeviceTsid: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var ServerCp: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var PauseServerQueue: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    val StartCheapTime: FAX_TIME get() = memberAt(32L)
    val StopCheapTime: FAX_TIME get() = memberAt(36L)
    var ArchiveOutgoingFaxes: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var ArchiveDirectory: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var Reserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class FAX_CONFIGURATIONW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Retries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var RetryDelay: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var DirtyDays: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Branding: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var UseDeviceTsid: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var ServerCp: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var PauseServerQueue: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    val StartCheapTime: FAX_TIME get() = memberAt(32L)
    val StopCheapTime: FAX_TIME get() = memberAt(36L)
    var ArchiveOutgoingFaxes: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var ArchiveDirectory: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var Reserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class FAX_CONTEXT_INFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hDC: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val ServerName: CPointer<ByteVar> get() = arrayMemberAt(16L)
}

class FAX_CONTEXT_INFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hDC: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val ServerName: CPointer<UShortVar> get() = arrayMemberAt(16L)
}

class FAX_COVERPAGE_INFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(240, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CoverPageName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var UseServerCoverPage: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var RecName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var RecFaxNumber: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var RecCompany: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var RecStreetAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var RecCity: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var RecState: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var RecZip: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var RecCountry: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var RecTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var RecDepartment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var RecOfficeLocation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var RecHomePhone: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var RecOfficePhone: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var SdrName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var SdrFaxNumber: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var SdrCompany: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var SdrAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var SdrTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
    var SdrDepartment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
    var SdrOfficeLocation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(176L).value
        set(value) {
            memberAt<COpaquePointerVar>(176L).value = value
        }
    var SdrHomePhone: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(184L).value
        set(value) {
            memberAt<COpaquePointerVar>(184L).value = value
        }
    var SdrOfficePhone: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(192L).value
        set(value) {
            memberAt<COpaquePointerVar>(192L).value = value
        }
    var Note: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(200L).value
        set(value) {
            memberAt<COpaquePointerVar>(200L).value = value
        }
    var Subject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(208L).value
        set(value) {
            memberAt<COpaquePointerVar>(208L).value = value
        }
    val TimeSent: platform.windows.SYSTEMTIME get() = memberAt(216L)
    var PageCount: UInt
        get() = memberAt<UIntVar>(232L).value
        set(value) {
            memberAt<UIntVar>(232L).value = value
        }
}

class FAX_COVERPAGE_INFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(240, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CoverPageName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var UseServerCoverPage: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var RecName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var RecFaxNumber: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var RecCompany: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var RecStreetAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var RecCity: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var RecState: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var RecZip: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var RecCountry: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var RecTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var RecDepartment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var RecOfficeLocation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var RecHomePhone: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var RecOfficePhone: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var SdrName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var SdrFaxNumber: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var SdrCompany: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var SdrAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var SdrTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
    var SdrDepartment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
    var SdrOfficeLocation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(176L).value
        set(value) {
            memberAt<COpaquePointerVar>(176L).value = value
        }
    var SdrHomePhone: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(184L).value
        set(value) {
            memberAt<COpaquePointerVar>(184L).value = value
        }
    var SdrOfficePhone: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(192L).value
        set(value) {
            memberAt<COpaquePointerVar>(192L).value = value
        }
    var Note: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(200L).value
        set(value) {
            memberAt<COpaquePointerVar>(200L).value = value
        }
    var Subject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(208L).value
        set(value) {
            memberAt<COpaquePointerVar>(208L).value = value
        }
    val TimeSent: platform.windows.SYSTEMTIME get() = memberAt(216L)
    var PageCount: UInt
        get() = memberAt<UIntVar>(232L).value
        set(value) {
            memberAt<UIntVar>(232L).value = value
        }
}

typealias FAX_COVERPAGE_TYPE_ENUM = Int

const val fcptNONE: Int = 0

const val fcptLOCAL: Int = 1

const val fcptSERVER: Int = 2

typealias FAX_DEVICE_RECEIVE_MODE_ENUM = Int

const val fdrmNO_ANSWER: Int = 0

const val fdrmAUTO_ANSWER: Int = 1

const val fdrmMANUAL_ANSWER: Int = 2

class FAX_DEVICE_STATUSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CallerId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Csid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var CurrentPage: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var DeviceId: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var DeviceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var DocumentName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var JobType: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var PhoneNumber: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var RoutingString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var SenderName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var RecipientName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    val StartTime: platform.windows.FILETIME get() = memberAt(92L)
    var Status: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var StatusString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    val SubmittedTime: platform.windows.FILETIME get() = memberAt(112L)
    var TotalPages: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var Tsid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var UserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
}

class FAX_DEVICE_STATUSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CallerId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Csid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var CurrentPage: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var DeviceId: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var DeviceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var DocumentName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var JobType: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var PhoneNumber: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var RoutingString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var SenderName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var RecipientName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    val StartTime: platform.windows.FILETIME get() = memberAt(92L)
    var Status: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var StatusString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    val SubmittedTime: platform.windows.FILETIME get() = memberAt(112L)
    var TotalPages: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var Tsid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var UserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
}

class FAX_DEV_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var StatusId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var StringId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var PageCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var CSI: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var CallerId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var RoutingInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ErrorCode: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val Reserved: CPointer<UIntVar> get() = arrayMemberAt(44L)
}

typealias FAX_ENUM_DELIVERY_REPORT_TYPES = Int

const val DRT_NONE: Int = 0

const val DRT_EMAIL: Int = 1

const val DRT_INBOX: Int = 2

typealias FAX_ENUM_DEVICE_ID_SOURCE = Int

const val DEV_ID_SRC_FAX: Int = 0

const val DEV_ID_SRC_TAPI: Int = 1

typealias FAX_ENUM_JOB_COMMANDS = Int

const val JC_UNKNOWN: Int = 0

const val JC_DELETE: Int = 1

const val JC_PAUSE: Int = 2

const val JC_RESUME: Int = 3

typealias FAX_ENUM_JOB_SEND_ATTRIBUTES = Int

const val JSA_NOW: Int = 0

const val JSA_SPECIFIC_TIME: Int = 1

const val JSA_DISCOUNT_PERIOD: Int = 2

typealias FAX_ENUM_LOG_CATEGORIES = Int

const val FAXLOG_CATEGORY_INIT: Int = 1

const val FAXLOG_CATEGORY_OUTBOUND: Int = 2

const val FAXLOG_CATEGORY_INBOUND: Int = 3

const val FAXLOG_CATEGORY_UNKNOWN: Int = 4

typealias FAX_ENUM_LOG_LEVELS = Int

const val FAXLOG_LEVEL_NONE: Int = 0

const val FAXLOG_LEVEL_MIN: Int = 1

const val FAXLOG_LEVEL_MED: Int = 2

const val FAXLOG_LEVEL_MAX: Int = 3

typealias FAX_ENUM_PORT_OPEN_TYPE = Int

const val PORT_OPEN_QUERY: Int = 1

const val PORT_OPEN_MODIFY: Int = 2

class FAX_EVENTA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val TimeStamp: platform.windows.FILETIME get() = memberAt(4L)
    var DeviceId: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var EventId: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var JobId: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class FAX_EVENTW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val TimeStamp: platform.windows.FILETIME get() = memberAt(4L)
    var DeviceId: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var EventId: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var JobId: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class FAX_GLOBAL_ROUTING_INFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Priority: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Guid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var FriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var FunctionName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ExtensionImageName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ExtensionFriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class FAX_GLOBAL_ROUTING_INFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Priority: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Guid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var FriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var FunctionName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ExtensionImageName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ExtensionFriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

typealias FAX_GROUP_STATUS_ENUM = Int

const val fgsALL_DEV_VALID: Int = 0

const val fgsEMPTY: Int = 1

const val fgsALL_DEV_NOT_VALID: Int = 2

const val fgsSOME_DEV_NOT_VALID: Int = 3

class FAX_JOB_ENTRYA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var JobId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var UserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var JobType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var QueueStatus: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Status: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var PageCount: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var RecipientNumber: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var RecipientName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var Tsid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var SenderName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var SenderCompany: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var SenderDept: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var BillingCode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var ScheduleAction: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    val ScheduleTime: platform.windows.SYSTEMTIME get() = memberAt(100L)
    var DeliveryReportType: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var DeliveryReportAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var DocumentName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
}

class FAX_JOB_ENTRYW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var JobId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var UserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var JobType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var QueueStatus: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Status: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var PageCount: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var RecipientNumber: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var RecipientName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var Tsid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var SenderName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var SenderCompany: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var SenderDept: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var BillingCode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var ScheduleAction: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    val ScheduleTime: platform.windows.SYSTEMTIME get() = memberAt(100L)
    var DeliveryReportType: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var DeliveryReportAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var DocumentName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
}

typealias FAX_JOB_EXTENDED_STATUS_ENUM = Int

const val fjesNONE: Int = 0

const val fjesDISCONNECTED: Int = 1

const val fjesINITIALIZING: Int = 2

const val fjesDIALING: Int = 3

const val fjesTRANSMITTING: Int = 4

const val fjesANSWERED: Int = 5

const val fjesRECEIVING: Int = 6

const val fjesLINE_UNAVAILABLE: Int = 7

const val fjesBUSY: Int = 8

const val fjesNO_ANSWER: Int = 9

const val fjesBAD_ADDRESS: Int = 10

const val fjesNO_DIAL_TONE: Int = 11

const val fjesFATAL_ERROR: Int = 12

const val fjesCALL_DELAYED: Int = 13

const val fjesCALL_BLACKLISTED: Int = 14

const val fjesNOT_FAX_CALL: Int = 15

const val fjesPARTIALLY_RECEIVED: Int = 16

const val fjesHANDLED: Int = 17

const val fjesCALL_COMPLETED: Int = 18

const val fjesCALL_ABORTED: Int = 19

const val fjesPROPRIETARY: Int = 16777216

typealias FAX_JOB_OPERATIONS_ENUM = Int

const val fjoVIEW: Int = 1

const val fjoPAUSE: Int = 2

const val fjoRESUME: Int = 4

const val fjoRESTART: Int = 8

const val fjoDELETE: Int = 16

const val fjoRECIPIENT_INFO: Int = 32

const val fjoSENDER_INFO: Int = 64

class FAX_JOB_PARAMA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var RecipientNumber: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var RecipientName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Tsid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var SenderName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var SenderCompany: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var SenderDept: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var BillingCode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var ScheduleAction: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    val ScheduleTime: platform.windows.SYSTEMTIME get() = memberAt(68L)
    var DeliveryReportType: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var DeliveryReportAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var DocumentName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var CallHandle: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    val Reserved: CPointer<ULongVar> get() = arrayMemberAt(112L)
}

class FAX_JOB_PARAMW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var RecipientNumber: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var RecipientName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Tsid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var SenderName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var SenderCompany: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var SenderDept: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var BillingCode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var ScheduleAction: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    val ScheduleTime: platform.windows.SYSTEMTIME get() = memberAt(68L)
    var DeliveryReportType: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var DeliveryReportAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var DocumentName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var CallHandle: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    val Reserved: CPointer<ULongVar> get() = arrayMemberAt(112L)
}

typealias FAX_JOB_STATUS_ENUM = Int

const val fjsPENDING: Int = 1

const val fjsINPROGRESS: Int = 2

const val fjsFAILED: Int = 8

const val fjsPAUSED: Int = 16

const val fjsNOLINE: Int = 32

const val fjsRETRYING: Int = 64

const val fjsRETRIES_EXCEEDED: Int = 128

const val fjsCOMPLETED: Int = 256

const val fjsCANCELED: Int = 512

const val fjsCANCELING: Int = 1024

const val fjsROUTING: Int = 2048

typealias FAX_JOB_TYPE_ENUM = Int

const val fjtSEND: Int = 0

const val fjtRECEIVE: Int = 1

const val fjtROUTING: Int = 2

class FAX_LOG_CATEGORYA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Category: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Level: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class FAX_LOG_CATEGORYW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Category: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Level: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

typealias FAX_LOG_LEVEL_ENUM = Int

const val fllNONE: Int = 0

const val fllMIN: Int = 1

const val fllMED: Int = 2

const val fllMAX: Int = 3

class FAX_PORT_INFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DeviceId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var State: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Rings: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Priority: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var DeviceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Tsid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Csid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class FAX_PORT_INFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DeviceId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var State: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Rings: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Priority: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var DeviceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Tsid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Csid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class FAX_PRINT_INFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DocName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var RecipientName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var RecipientNumber: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var SenderName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var SenderCompany: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var SenderDept: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var SenderBillingCode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var Reserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var DrEmailAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var OutputFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class FAX_PRINT_INFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DocName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var RecipientName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var RecipientNumber: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var SenderName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var SenderCompany: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var SenderDept: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var SenderBillingCode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var Reserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var DrEmailAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var OutputFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

typealias FAX_PRIORITY_TYPE_ENUM = Int

const val fptLOW: Int = 0

const val fptNORMAL: Int = 1

const val fptHIGH: Int = 2

typealias FAX_PROVIDER_STATUS_ENUM = Int

const val fpsSUCCESS: Int = 0

const val fpsSERVER_ERROR: Int = 1

const val fpsBAD_GUID: Int = 2

const val fpsBAD_VERSION: Int = 3

const val fpsCANT_LOAD: Int = 4

const val fpsCANT_LINK: Int = 5

const val fpsCANT_INIT: Int = 6

typealias FAX_RECEIPT_TYPE_ENUM = Int

const val frtNONE: Int = 0

const val frtMAIL: Int = 1

const val frtMSGBOX: Int = 4

class FAX_RECEIVE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var FileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ReceiverName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ReceiverNumber: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val Reserved: CPointer<UIntVar> get() = arrayMemberAt(32L)
}

class FAX_ROUTE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var JobId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ElapsedTime: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var ReceiveTime: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var PageCount: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Csid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Tsid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var CallerId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var RoutingInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var ReceiverName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var ReceiverNumber: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var DeviceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var DeviceId: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var RoutingInfoData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var RoutingInfoDataSize: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
}

class FAX_ROUTE_CALLBACKROUTINES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var FaxRouteAddFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var FaxRouteDeleteFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var FaxRouteGetFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var FaxRouteEnumFiles: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var FaxRouteModifyRoutingData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class FAX_ROUTING_METHODA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DeviceId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Enabled: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var DeviceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Guid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var FriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var FunctionName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var ExtensionImageName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var ExtensionFriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class FAX_ROUTING_METHODW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DeviceId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Enabled: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var DeviceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Guid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var FriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var FunctionName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var ExtensionImageName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var ExtensionFriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

typealias FAX_ROUTING_RULE_CODE_ENUM = Int

const val frrcANY_CODE: Int = 0

typealias FAX_RULE_STATUS_ENUM = Int

const val frsVALID: Int = 0

const val frsEMPTY_GROUP: Int = 1

const val frsALL_GROUP_DEV_NOT_VALID: Int = 2

const val frsSOME_GROUP_DEV_NOT_VALID: Int = 3

const val frsBAD_DEVICE: Int = 4

typealias FAX_SCHEDULE_TYPE_ENUM = Int

const val fstNOW: Int = 0

const val fstSPECIFIC_TIME: Int = 1

const val fstDISCOUNT_PERIOD: Int = 2

class FAX_SEND(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var FileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var CallerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var CallerNumber: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ReceiverName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ReceiverNumber: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var Branding: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var CallHandle: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    val Reserved: CPointer<UIntVar> get() = arrayMemberAt(56L)
}

typealias FAX_SERVER_APIVERSION_ENUM = Int

const val fsAPI_VERSION_0: Int = 0

const val fsAPI_VERSION_1: Int = 65536

const val fsAPI_VERSION_2: Int = 131072

const val fsAPI_VERSION_3: Int = 196608

typealias FAX_SERVER_EVENTS_TYPE_ENUM = Int

const val fsetNONE: Int = 0

const val fsetIN_QUEUE: Int = 1

const val fsetOUT_QUEUE: Int = 2

const val fsetCONFIG: Int = 4

const val fsetACTIVITY: Int = 8

const val fsetQUEUE_STATE: Int = 16

const val fsetIN_ARCHIVE: Int = 32

const val fsetOUT_ARCHIVE: Int = 64

const val fsetFXSSVC_ENDED: Int = 128

const val fsetDEVICE_STATUS: Int = 256

const val fsetINCOMING_CALL: Int = 512

typealias FAX_SMTP_AUTHENTICATION_TYPE_ENUM = Int

const val fsatANONYMOUS: Int = 0

const val fsatBASIC: Int = 1

const val fsatNTLM: Int = 2

class FAX_TIME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var Hour: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Minute: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

val FaxAccount: CValue<GUID> get() = guidOf(0xa7e0647fu, 0x4524u, 0x4464u, 0xa56db9fe666f715euL)

val FaxAccountFolders: CValue<GUID> get() = guidOf(0x85398f49u, 0xc034u, 0x4a3fu, 0x821cdb7d685e8129uL)

val FaxAccountIncomingArchive: CValue<GUID> get() = guidOf(0x14b33db5u, 0x4c40u, 0x4ecfu, 0x9ef8a360cbe809eduL)

val FaxAccountIncomingQueue: CValue<GUID> get() = guidOf(0x9bcf6094u, 0xb4dau, 0x45f4u, 0xb8d6ddeb2186652cuL)

val FaxAccountOutgoingArchive: CValue<GUID> get() = guidOf(0x851e7af5u, 0x433au, 0x4739u, 0xa2dfad245c2cb98euL)

val FaxAccountOutgoingQueue: CValue<GUID> get() = guidOf(0xfeeceefbu, 0xc149u, 0x48bau, 0xbab8b791e101f62fuL)

val FaxAccountSet: CValue<GUID> get() = guidOf(0xfbc23c4bu, 0x79e0u, 0x4291u, 0xbc56c12e253bbf3auL)

val FaxAccounts: CValue<GUID> get() = guidOf(0xda1f94aau, 0xee2cu, 0x47c0u, 0x8f4f2a217075b76euL)

val FaxActivity: CValue<GUID> get() = guidOf(0xcfef5d0eu, 0xe84du, 0x462eu, 0xaabb87d31eb04fefuL)

val FaxActivityLogging: CValue<GUID> get() = guidOf(0xf0a0294eu, 0x3bbdu, 0x48b8u, 0x8f138c591a55bdbcuL)

val FaxConfiguration: CValue<GUID> get() = guidOf(0x5857326fu, 0xe7b3u, 0x41a7u, 0x9c19a91b463e2d56uL)

val FaxDevice: CValue<GUID> get() = guidOf(0x59e3a5b2u, 0xd676u, 0x484bu, 0xa6de720bfa89b5afuL)

val FaxDeviceIds: CValue<GUID> get() = guidOf(0xcdc539eau, 0x7277u, 0x460eu, 0x8de048a0a5760d1fuL)

val FaxDeviceProvider: CValue<GUID> get() = guidOf(0x17cf1aa3u, 0xf5ebu, 0x484au, 0x9c9a4440a5baabfcuL)

val FaxDeviceProviders: CValue<GUID> get() = guidOf(0xeb8fe768u, 0x875au, 0x4f5fu, 0x82c503f23aac1bd7uL)

val FaxDevices: CValue<GUID> get() = guidOf(0x5589e28eu, 0x23cbu, 0x4919u, 0x8808e6101846e80duL)

val FaxDocument: CValue<GUID> get() = guidOf(0xf3f9f91u, 0xc838u, 0x415eu, 0xa4f33e828ca445e0uL)

val FaxEventLogging: CValue<GUID> get() = guidOf(0xa6850930u, 0xa0f6u, 0x4a6fu, 0x95b7db2ebf3d02e3uL)

val FaxFolders: CValue<GUID> get() = guidOf(0xc35211d7u, 0x5776u, 0x48cbu, 0xaf44c31be3b2cfe5uL)

val FaxInboundRouting: CValue<GUID> get() = guidOf(0xe80248edu, 0xad65u, 0x4218u, 0x8108991924d4e7eduL)

val FaxInboundRoutingExtension: CValue<GUID> get() = guidOf(0x1d7dfb51u, 0x7207u, 0x4436u, 0xa0d924e32ee56988uL)

val FaxInboundRoutingExtensions: CValue<GUID> get() = guidOf(0x189a48edu, 0x623cu, 0x4c0du, 0x80f2d66c7b9efec2uL)

val FaxInboundRoutingMethod: CValue<GUID> get() = guidOf(0x4b9fd75cu, 0x194u, 0x4b72u, 0x9ce502a8205ac7d4uL)

val FaxInboundRoutingMethods: CValue<GUID> get() = guidOf(0x25fcb76au, 0xb750u, 0x4b82u, 0x9266fbbbae8922bauL)

val FaxIncomingArchive: CValue<GUID> get() = guidOf(0x8426c56au, 0x35a1u, 0x4c6fu, 0xaf93fc952422e2c2uL)

val FaxIncomingJob: CValue<GUID> get() = guidOf(0xc47311ecu, 0xae32u, 0x41b8u, 0xae4b3eae0629d0c9uL)

val FaxIncomingJobs: CValue<GUID> get() = guidOf(0xa1bb8a43u, 0x8866u, 0x4fb7u, 0xa15d6266c875a5ccuL)

val FaxIncomingMessage: CValue<GUID> get() = guidOf(0x1932fcf7u, 0x9d43u, 0x4d5au, 0x89ff03861b321736uL)

val FaxIncomingMessageIterator: CValue<GUID> get() = guidOf(0x6088e1d8u, 0x3fc8u, 0x45c2u, 0x87b1909a29607ea9uL)

val FaxIncomingQueue: CValue<GUID> get() = guidOf(0x69131717u, 0xf3f1u, 0x40e3u, 0x809da6cbf7bd85e5uL)

val FaxJobStatus: CValue<GUID> get() = guidOf(0x7bf222f4u, 0xbe8du, 0x442fu, 0x841d6132742423bbuL)

val FaxLoggingOptions: CValue<GUID> get() = guidOf(0x1bf9eea6u, 0xece0u, 0x4785u, 0xa18bde56e9eef96auL)

val FaxOutboundRouting: CValue<GUID> get() = guidOf(0xc81b385eu, 0xb869u, 0x4afdu, 0x86c0616498ed9be2uL)

val FaxOutboundRoutingGroup: CValue<GUID> get() = guidOf(0x213f3e0u, 0x6791u, 0x4d77u, 0xa27104d2357c50d6uL)

val FaxOutboundRoutingGroups: CValue<GUID> get() = guidOf(0xccbea1a5u, 0xe2b4u, 0x4b57u, 0x9421b04b6289464buL)

val FaxOutboundRoutingRule: CValue<GUID> get() = guidOf(0x6549eebfu, 0x8d1u, 0x475au, 0x828b3bf105952fa0uL)

val FaxOutboundRoutingRules: CValue<GUID> get() = guidOf(0xd385becau, 0xe624u, 0x4473u, 0xbfaa9f4000831f54uL)

val FaxOutgoingArchive: CValue<GUID> get() = guidOf(0x43c28403u, 0xe04fu, 0x474du, 0x990cb94669148f59uL)

val FaxOutgoingJob: CValue<GUID> get() = guidOf(0x71bb429cu, 0xef9u, 0x4915u, 0xbec5a5d897a3e924uL)

val FaxOutgoingJobs: CValue<GUID> get() = guidOf(0x92bf2a6cu, 0x37beu, 0x43fau, 0xa37dcb0e5f753b35uL)

val FaxOutgoingMessage: CValue<GUID> get() = guidOf(0x91b4a378u, 0x4ad8u, 0x4aefu, 0xa4dc97d96e939a3auL)

val FaxOutgoingMessageIterator: CValue<GUID> get() = guidOf(0x8a3224d0u, 0xd30bu, 0x49deu, 0x9813cb385790fbbbuL)

val FaxOutgoingQueue: CValue<GUID> get() = guidOf(0x7421169eu, 0x8c43u, 0x4b0du, 0xbb16645c8fa40357uL)

val FaxReceiptOptions: CValue<GUID> get() = guidOf(0x6982487bu, 0x227bu, 0x4c96u, 0xa61c248348b05ab6uL)

val FaxRecipient: CValue<GUID> get() = guidOf(0x60bf3301u, 0x7df8u, 0x4bd8u, 0x91487b5801f9efdfuL)

val FaxRecipients: CValue<GUID> get() = guidOf(0xea9bdf53u, 0x10a9u, 0x4d4fu, 0xa06763c8f84f01b0uL)

val FaxSecurity: CValue<GUID> get() = guidOf(0x10c4dddeu, 0xabf0u, 0x43dfu, 0x964f7f3ac21a4c7buL)

val FaxSecurity2: CValue<GUID> get() = guidOf(0x735c1248u, 0xec89u, 0x4c30u, 0xa127656e92e3c4eauL)

val FaxSender: CValue<GUID> get() = guidOf(0x265d84d0u, 0x1850u, 0x4360u, 0xb7c8758bbb5f0b96uL)

val FaxServer: CValue<GUID> get() = guidOf(0xcda8acb0u, 0x8cf5u, 0x4f6cu, 0x9ba25931d40c8caeuL)

private fun abiIFaxAccount_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxAccount_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxAccount_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxAccount_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFaxAccount(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_AccountName(pbstrAccountName: CPointer<*>?): Int = checkHresult(abiIFaxAccount_7(ptr, pbstrAccountName))
    fun get_AccountName(pbstrAccountName: CValuesRef<*>?): Int = memScoped { get_AccountName(pbstrAccountName?.getPointer(this)) }
    fun get_Folders(ppFolders: CPointer<*>?): Int = checkHresult(abiIFaxAccount_8(ptr, ppFolders))
    fun get_Folders(ppFolders: CValuesRef<*>?): Int = memScoped { get_Folders(ppFolders?.getPointer(this)) }
    fun ListenToAccountEvents(EventTypes: Int): Int = checkHresult(abiIFaxAccount_9(ptr, EventTypes))
    fun get_RegisteredEvents(pRegisteredEvents: CPointer<*>?): Int = checkHresult(abiIFaxAccount_10(ptr, pRegisteredEvents))
    fun get_RegisteredEvents(pRegisteredEvents: CValuesRef<*>?): Int = memScoped { get_RegisteredEvents(pRegisteredEvents?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x68535b33u, 0x5dc4u, 0x4086u, 0xbe26b76f9b711006uL)
    }
}

interface IFaxAccountImpl : windows.win32.system.com.IDispatchImpl {
    fun get_AccountName(pbstrAccountName: COpaquePointer?): Int
    fun get_Folders(ppFolders: COpaquePointer?): Int
    fun ListenToAccountEvents(EventTypes: Int): Int
    fun get_RegisteredEvents(pRegisteredEvents: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x68535b33u, 0x5dc4u, 0x4086u, 0xbe26b76f9b711006uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x68535b33u, 0x5dc4u, 0x4086u, 0xbe26b76f9b711006uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxAccountImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxAccountImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxAccountImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxAccountImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxAccountImpl).get_AccountName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxAccountImpl).get_Folders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxAccountImpl).ListenToAccountEvents(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxAccountImpl).get_RegisteredEvents(a0) } },
            ))
        }
    }
}

private fun abiIFaxAccountFolders_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxAccountFolders_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxAccountFolders_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxAccountFolders_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFaxAccountFolders(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_OutgoingQueue(pFaxOutgoingQueue: CPointer<*>?): Int = checkHresult(abiIFaxAccountFolders_7(ptr, pFaxOutgoingQueue))
    fun get_OutgoingQueue(pFaxOutgoingQueue: CValuesRef<*>?): Int = memScoped { get_OutgoingQueue(pFaxOutgoingQueue?.getPointer(this)) }
    fun get_IncomingQueue(pFaxIncomingQueue: CPointer<*>?): Int = checkHresult(abiIFaxAccountFolders_8(ptr, pFaxIncomingQueue))
    fun get_IncomingQueue(pFaxIncomingQueue: CValuesRef<*>?): Int = memScoped { get_IncomingQueue(pFaxIncomingQueue?.getPointer(this)) }
    fun get_IncomingArchive(pFaxIncomingArchive: CPointer<*>?): Int = checkHresult(abiIFaxAccountFolders_9(ptr, pFaxIncomingArchive))
    fun get_IncomingArchive(pFaxIncomingArchive: CValuesRef<*>?): Int = memScoped { get_IncomingArchive(pFaxIncomingArchive?.getPointer(this)) }
    fun get_OutgoingArchive(pFaxOutgoingArchive: CPointer<*>?): Int = checkHresult(abiIFaxAccountFolders_10(ptr, pFaxOutgoingArchive))
    fun get_OutgoingArchive(pFaxOutgoingArchive: CValuesRef<*>?): Int = memScoped { get_OutgoingArchive(pFaxOutgoingArchive?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6463f89du, 0x23d8u, 0x46a9u, 0x8f86c47b77ca7926uL)
    }
}

interface IFaxAccountFoldersImpl : windows.win32.system.com.IDispatchImpl {
    fun get_OutgoingQueue(pFaxOutgoingQueue: COpaquePointer?): Int
    fun get_IncomingQueue(pFaxIncomingQueue: COpaquePointer?): Int
    fun get_IncomingArchive(pFaxIncomingArchive: COpaquePointer?): Int
    fun get_OutgoingArchive(pFaxOutgoingArchive: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6463f89du, 0x23d8u, 0x46a9u, 0x8f86c47b77ca7926uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6463f89du, 0x23d8u, 0x46a9u, 0x8f86c47b77ca7926uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxAccountFoldersImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxAccountFoldersImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxAccountFoldersImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxAccountFoldersImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxAccountFoldersImpl).get_OutgoingQueue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxAccountFoldersImpl).get_IncomingQueue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxAccountFoldersImpl).get_IncomingArchive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxAccountFoldersImpl).get_OutgoingArchive(a0) } },
            ))
        }
    }
}

private fun abiIFaxAccountIncomingArchive_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxAccountIncomingArchive_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxAccountIncomingArchive_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxAccountIncomingArchive_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFaxAccountIncomingArchive_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IFaxAccountIncomingArchive(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_SizeLow(plSizeLow: CPointer<*>?): Int = checkHresult(abiIFaxAccountIncomingArchive_7(ptr, plSizeLow))
    fun get_SizeLow(plSizeLow: CValuesRef<*>?): Int = memScoped { get_SizeLow(plSizeLow?.getPointer(this)) }
    fun get_SizeHigh(plSizeHigh: CPointer<*>?): Int = checkHresult(abiIFaxAccountIncomingArchive_8(ptr, plSizeHigh))
    fun get_SizeHigh(plSizeHigh: CValuesRef<*>?): Int = memScoped { get_SizeHigh(plSizeHigh?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiIFaxAccountIncomingArchive_9(ptr))
    fun GetMessages(lPrefetchSize: Int, pFaxIncomingMessageIterator: CPointer<*>?): Int = checkHresult(abiIFaxAccountIncomingArchive_10(ptr, lPrefetchSize, pFaxIncomingMessageIterator))
    fun GetMessages(lPrefetchSize: Int, pFaxIncomingMessageIterator: CValuesRef<*>?): Int = memScoped { GetMessages(lPrefetchSize, pFaxIncomingMessageIterator?.getPointer(this)) }
    fun GetMessage(bstrMessageId: CPointer<*>?, pFaxIncomingMessage: CPointer<*>?): Int = checkHresult(abiIFaxAccountIncomingArchive_11(ptr, bstrMessageId, pFaxIncomingMessage))
    fun GetMessage(bstrMessageId: CValuesRef<*>?, pFaxIncomingMessage: CValuesRef<*>?): Int = memScoped { GetMessage(bstrMessageId?.getPointer(this), pFaxIncomingMessage?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8a5b6efu, 0xe0d6u, 0x4aeeu, 0x955c91625bec9db4uL)
    }
}

interface IFaxAccountIncomingArchiveImpl : windows.win32.system.com.IDispatchImpl {
    fun get_SizeLow(plSizeLow: COpaquePointer?): Int
    fun get_SizeHigh(plSizeHigh: COpaquePointer?): Int
    fun Refresh(): Int
    fun GetMessages(lPrefetchSize: Int, pFaxIncomingMessageIterator: COpaquePointer?): Int
    fun GetMessage(bstrMessageId: COpaquePointer?, pFaxIncomingMessage: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8a5b6efu, 0xe0d6u, 0x4aeeu, 0x955c91625bec9db4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa8a5b6efu, 0xe0d6u, 0x4aeeu, 0x955c91625bec9db4uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxAccountIncomingArchiveImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxAccountIncomingArchiveImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxAccountIncomingArchiveImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxAccountIncomingArchiveImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxAccountIncomingArchiveImpl).get_SizeLow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxAccountIncomingArchiveImpl).get_SizeHigh(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxAccountIncomingArchiveImpl).Refresh() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFaxAccountIncomingArchiveImpl).GetMessages(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFaxAccountIncomingArchiveImpl).GetMessage(a0, a1) } },
            ))
        }
    }
}

private fun abiIFaxAccountIncomingQueue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxAccountIncomingQueue_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IFaxAccountIncomingQueue(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetJobs(pFaxIncomingJobs: CPointer<*>?): Int = checkHresult(abiIFaxAccountIncomingQueue_7(ptr, pFaxIncomingJobs))
    fun GetJobs(pFaxIncomingJobs: CValuesRef<*>?): Int = memScoped { GetJobs(pFaxIncomingJobs?.getPointer(this)) }
    fun GetJob(bstrJobId: CPointer<*>?, pFaxIncomingJob: CPointer<*>?): Int = checkHresult(abiIFaxAccountIncomingQueue_8(ptr, bstrJobId, pFaxIncomingJob))
    fun GetJob(bstrJobId: CValuesRef<*>?, pFaxIncomingJob: CValuesRef<*>?): Int = memScoped { GetJob(bstrJobId?.getPointer(this), pFaxIncomingJob?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdd142d92u, 0x186u, 0x4a95u, 0xa090cbc3eadba6b4uL)
    }
}

interface IFaxAccountIncomingQueueImpl : windows.win32.system.com.IDispatchImpl {
    fun GetJobs(pFaxIncomingJobs: COpaquePointer?): Int
    fun GetJob(bstrJobId: COpaquePointer?, pFaxIncomingJob: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdd142d92u, 0x186u, 0x4a95u, 0xa090cbc3eadba6b4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdd142d92u, 0x186u, 0x4a95u, 0xa090cbc3eadba6b4uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxAccountIncomingQueueImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxAccountIncomingQueueImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxAccountIncomingQueueImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxAccountIncomingQueueImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxAccountIncomingQueueImpl).GetJobs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFaxAccountIncomingQueueImpl).GetJob(a0, a1) } },
            ))
        }
    }
}

private fun abiIFaxAccountNotify_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFaxAccountNotify_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFaxAccountNotify_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIFaxAccountNotify_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFaxAccountNotify_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFaxAccountNotify_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIFaxAccountNotify_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Short): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIFaxAccountNotify_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Short): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIFaxAccountNotify_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFaxAccountNotify_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFaxAccountNotify_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFaxAccountNotify(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun OnIncomingJobAdded(pFaxAccount: CPointer<*>?, bstrJobId: CPointer<*>?): Int = checkHresult(abiIFaxAccountNotify_7(ptr, pFaxAccount, bstrJobId))
    fun OnIncomingJobAdded(pFaxAccount: CValuesRef<*>?, bstrJobId: CValuesRef<*>?): Int = memScoped { OnIncomingJobAdded(pFaxAccount?.getPointer(this), bstrJobId?.getPointer(this)) }
    fun OnIncomingJobRemoved(pFaxAccount: CPointer<*>?, bstrJobId: CPointer<*>?): Int = checkHresult(abiIFaxAccountNotify_8(ptr, pFaxAccount, bstrJobId))
    fun OnIncomingJobRemoved(pFaxAccount: CValuesRef<*>?, bstrJobId: CValuesRef<*>?): Int = memScoped { OnIncomingJobRemoved(pFaxAccount?.getPointer(this), bstrJobId?.getPointer(this)) }
    fun OnIncomingJobChanged(pFaxAccount: CPointer<*>?, bstrJobId: CPointer<*>?, pJobStatus: CPointer<*>?): Int = checkHresult(abiIFaxAccountNotify_9(ptr, pFaxAccount, bstrJobId, pJobStatus))
    fun OnIncomingJobChanged(pFaxAccount: CValuesRef<*>?, bstrJobId: CValuesRef<*>?, pJobStatus: CValuesRef<*>?): Int = memScoped { OnIncomingJobChanged(pFaxAccount?.getPointer(this), bstrJobId?.getPointer(this), pJobStatus?.getPointer(this)) }
    fun OnOutgoingJobAdded(pFaxAccount: CPointer<*>?, bstrJobId: CPointer<*>?): Int = checkHresult(abiIFaxAccountNotify_10(ptr, pFaxAccount, bstrJobId))
    fun OnOutgoingJobAdded(pFaxAccount: CValuesRef<*>?, bstrJobId: CValuesRef<*>?): Int = memScoped { OnOutgoingJobAdded(pFaxAccount?.getPointer(this), bstrJobId?.getPointer(this)) }
    fun OnOutgoingJobRemoved(pFaxAccount: CPointer<*>?, bstrJobId: CPointer<*>?): Int = checkHresult(abiIFaxAccountNotify_11(ptr, pFaxAccount, bstrJobId))
    fun OnOutgoingJobRemoved(pFaxAccount: CValuesRef<*>?, bstrJobId: CValuesRef<*>?): Int = memScoped { OnOutgoingJobRemoved(pFaxAccount?.getPointer(this), bstrJobId?.getPointer(this)) }
    fun OnOutgoingJobChanged(pFaxAccount: CPointer<*>?, bstrJobId: CPointer<*>?, pJobStatus: CPointer<*>?): Int = checkHresult(abiIFaxAccountNotify_12(ptr, pFaxAccount, bstrJobId, pJobStatus))
    fun OnOutgoingJobChanged(pFaxAccount: CValuesRef<*>?, bstrJobId: CValuesRef<*>?, pJobStatus: CValuesRef<*>?): Int = memScoped { OnOutgoingJobChanged(pFaxAccount?.getPointer(this), bstrJobId?.getPointer(this), pJobStatus?.getPointer(this)) }
    fun OnIncomingMessageAdded(pFaxAccount: CPointer<*>?, bstrMessageId: CPointer<*>?, fAddedToReceiveFolder: Short): Int = checkHresult(abiIFaxAccountNotify_13(ptr, pFaxAccount, bstrMessageId, fAddedToReceiveFolder))
    fun OnIncomingMessageAdded(pFaxAccount: CValuesRef<*>?, bstrMessageId: CValuesRef<*>?, fAddedToReceiveFolder: Short): Int = memScoped { OnIncomingMessageAdded(pFaxAccount?.getPointer(this), bstrMessageId?.getPointer(this), fAddedToReceiveFolder) }
    fun OnIncomingMessageRemoved(pFaxAccount: CPointer<*>?, bstrMessageId: CPointer<*>?, fRemovedFromReceiveFolder: Short): Int = checkHresult(abiIFaxAccountNotify_14(ptr, pFaxAccount, bstrMessageId, fRemovedFromReceiveFolder))
    fun OnIncomingMessageRemoved(pFaxAccount: CValuesRef<*>?, bstrMessageId: CValuesRef<*>?, fRemovedFromReceiveFolder: Short): Int = memScoped { OnIncomingMessageRemoved(pFaxAccount?.getPointer(this), bstrMessageId?.getPointer(this), fRemovedFromReceiveFolder) }
    fun OnOutgoingMessageAdded(pFaxAccount: CPointer<*>?, bstrMessageId: CPointer<*>?): Int = checkHresult(abiIFaxAccountNotify_15(ptr, pFaxAccount, bstrMessageId))
    fun OnOutgoingMessageAdded(pFaxAccount: CValuesRef<*>?, bstrMessageId: CValuesRef<*>?): Int = memScoped { OnOutgoingMessageAdded(pFaxAccount?.getPointer(this), bstrMessageId?.getPointer(this)) }
    fun OnOutgoingMessageRemoved(pFaxAccount: CPointer<*>?, bstrMessageId: CPointer<*>?): Int = checkHresult(abiIFaxAccountNotify_16(ptr, pFaxAccount, bstrMessageId))
    fun OnOutgoingMessageRemoved(pFaxAccount: CValuesRef<*>?, bstrMessageId: CValuesRef<*>?): Int = memScoped { OnOutgoingMessageRemoved(pFaxAccount?.getPointer(this), bstrMessageId?.getPointer(this)) }
    fun OnServerShutDown(pFaxServer: CPointer<*>?): Int = checkHresult(abiIFaxAccountNotify_17(ptr, pFaxServer))
    fun OnServerShutDown(pFaxServer: CValuesRef<*>?): Int = memScoped { OnServerShutDown(pFaxServer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9b3bc81u, 0xac1bu, 0x46f3u, 0xb39d0adc30e1b788uL)
    }
}

interface IFaxAccountNotifyImpl : windows.win32.system.com.IDispatchImpl {
    fun OnIncomingJobAdded(pFaxAccount: COpaquePointer?, bstrJobId: COpaquePointer?): Int
    fun OnIncomingJobRemoved(pFaxAccount: COpaquePointer?, bstrJobId: COpaquePointer?): Int
    fun OnIncomingJobChanged(pFaxAccount: COpaquePointer?, bstrJobId: COpaquePointer?, pJobStatus: COpaquePointer?): Int
    fun OnOutgoingJobAdded(pFaxAccount: COpaquePointer?, bstrJobId: COpaquePointer?): Int
    fun OnOutgoingJobRemoved(pFaxAccount: COpaquePointer?, bstrJobId: COpaquePointer?): Int
    fun OnOutgoingJobChanged(pFaxAccount: COpaquePointer?, bstrJobId: COpaquePointer?, pJobStatus: COpaquePointer?): Int
    fun OnIncomingMessageAdded(pFaxAccount: COpaquePointer?, bstrMessageId: COpaquePointer?, fAddedToReceiveFolder: Short): Int
    fun OnIncomingMessageRemoved(pFaxAccount: COpaquePointer?, bstrMessageId: COpaquePointer?, fRemovedFromReceiveFolder: Short): Int
    fun OnOutgoingMessageAdded(pFaxAccount: COpaquePointer?, bstrMessageId: COpaquePointer?): Int
    fun OnOutgoingMessageRemoved(pFaxAccount: COpaquePointer?, bstrMessageId: COpaquePointer?): Int
    fun OnServerShutDown(pFaxServer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9b3bc81u, 0xac1bu, 0x46f3u, 0xb39d0adc30e1b788uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb9b3bc81u, 0xac1bu, 0x46f3u, 0xb39d0adc30e1b788uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxAccountNotifyImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxAccountNotifyImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxAccountNotifyImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxAccountNotifyImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFaxAccountNotifyImpl).OnIncomingJobAdded(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFaxAccountNotifyImpl).OnIncomingJobRemoved(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IFaxAccountNotifyImpl).OnIncomingJobChanged(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFaxAccountNotifyImpl).OnOutgoingJobAdded(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFaxAccountNotifyImpl).OnOutgoingJobRemoved(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IFaxAccountNotifyImpl).OnOutgoingJobChanged(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Short -> implemented(self) { (it as IFaxAccountNotifyImpl).OnIncomingMessageAdded(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Short -> implemented(self) { (it as IFaxAccountNotifyImpl).OnIncomingMessageRemoved(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFaxAccountNotifyImpl).OnOutgoingMessageAdded(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFaxAccountNotifyImpl).OnOutgoingMessageRemoved(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxAccountNotifyImpl).OnServerShutDown(a0) } },
            ))
        }
    }
}

private fun abiIFaxAccountOutgoingArchive_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxAccountOutgoingArchive_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxAccountOutgoingArchive_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxAccountOutgoingArchive_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFaxAccountOutgoingArchive_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IFaxAccountOutgoingArchive(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_SizeLow(plSizeLow: CPointer<*>?): Int = checkHresult(abiIFaxAccountOutgoingArchive_7(ptr, plSizeLow))
    fun get_SizeLow(plSizeLow: CValuesRef<*>?): Int = memScoped { get_SizeLow(plSizeLow?.getPointer(this)) }
    fun get_SizeHigh(plSizeHigh: CPointer<*>?): Int = checkHresult(abiIFaxAccountOutgoingArchive_8(ptr, plSizeHigh))
    fun get_SizeHigh(plSizeHigh: CValuesRef<*>?): Int = memScoped { get_SizeHigh(plSizeHigh?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiIFaxAccountOutgoingArchive_9(ptr))
    fun GetMessages(lPrefetchSize: Int, pFaxOutgoingMessageIterator: CPointer<*>?): Int = checkHresult(abiIFaxAccountOutgoingArchive_10(ptr, lPrefetchSize, pFaxOutgoingMessageIterator))
    fun GetMessages(lPrefetchSize: Int, pFaxOutgoingMessageIterator: CValuesRef<*>?): Int = memScoped { GetMessages(lPrefetchSize, pFaxOutgoingMessageIterator?.getPointer(this)) }
    fun GetMessage(bstrMessageId: CPointer<*>?, pFaxOutgoingMessage: CPointer<*>?): Int = checkHresult(abiIFaxAccountOutgoingArchive_11(ptr, bstrMessageId, pFaxOutgoingMessage))
    fun GetMessage(bstrMessageId: CValuesRef<*>?, pFaxOutgoingMessage: CValuesRef<*>?): Int = memScoped { GetMessage(bstrMessageId?.getPointer(this), pFaxOutgoingMessage?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5463076du, 0xec14u, 0x491fu, 0x926eb3ceda5e5662uL)
    }
}

interface IFaxAccountOutgoingArchiveImpl : windows.win32.system.com.IDispatchImpl {
    fun get_SizeLow(plSizeLow: COpaquePointer?): Int
    fun get_SizeHigh(plSizeHigh: COpaquePointer?): Int
    fun Refresh(): Int
    fun GetMessages(lPrefetchSize: Int, pFaxOutgoingMessageIterator: COpaquePointer?): Int
    fun GetMessage(bstrMessageId: COpaquePointer?, pFaxOutgoingMessage: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5463076du, 0xec14u, 0x491fu, 0x926eb3ceda5e5662uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5463076du, 0xec14u, 0x491fu, 0x926eb3ceda5e5662uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxAccountOutgoingArchiveImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxAccountOutgoingArchiveImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxAccountOutgoingArchiveImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxAccountOutgoingArchiveImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxAccountOutgoingArchiveImpl).get_SizeLow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxAccountOutgoingArchiveImpl).get_SizeHigh(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxAccountOutgoingArchiveImpl).Refresh() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFaxAccountOutgoingArchiveImpl).GetMessages(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFaxAccountOutgoingArchiveImpl).GetMessage(a0, a1) } },
            ))
        }
    }
}

private fun abiIFaxAccountOutgoingQueue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxAccountOutgoingQueue_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IFaxAccountOutgoingQueue(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetJobs(pFaxOutgoingJobs: CPointer<*>?): Int = checkHresult(abiIFaxAccountOutgoingQueue_7(ptr, pFaxOutgoingJobs))
    fun GetJobs(pFaxOutgoingJobs: CValuesRef<*>?): Int = memScoped { GetJobs(pFaxOutgoingJobs?.getPointer(this)) }
    fun GetJob(bstrJobId: CPointer<*>?, pFaxOutgoingJob: CPointer<*>?): Int = checkHresult(abiIFaxAccountOutgoingQueue_8(ptr, bstrJobId, pFaxOutgoingJob))
    fun GetJob(bstrJobId: CValuesRef<*>?, pFaxOutgoingJob: CValuesRef<*>?): Int = memScoped { GetJob(bstrJobId?.getPointer(this), pFaxOutgoingJob?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1424e9u, 0xf22du, 0x4553u, 0xb7a50d24bd0d7e46uL)
    }
}

interface IFaxAccountOutgoingQueueImpl : windows.win32.system.com.IDispatchImpl {
    fun GetJobs(pFaxOutgoingJobs: COpaquePointer?): Int
    fun GetJob(bstrJobId: COpaquePointer?, pFaxOutgoingJob: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1424e9u, 0xf22du, 0x4553u, 0xb7a50d24bd0d7e46uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf1424e9u, 0xf22du, 0x4553u, 0xb7a50d24bd0d7e46uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxAccountOutgoingQueueImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxAccountOutgoingQueueImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxAccountOutgoingQueueImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxAccountOutgoingQueueImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxAccountOutgoingQueueImpl).GetJobs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFaxAccountOutgoingQueueImpl).GetJob(a0, a1) } },
            ))
        }
    }
}

private fun abiIFaxAccountSet_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxAccountSet_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFaxAccountSet_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFaxAccountSet_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFaxAccountSet(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetAccounts(ppFaxAccounts: CPointer<*>?): Int = checkHresult(abiIFaxAccountSet_7(ptr, ppFaxAccounts))
    fun GetAccounts(ppFaxAccounts: CValuesRef<*>?): Int = memScoped { GetAccounts(ppFaxAccounts?.getPointer(this)) }
    fun GetAccount(bstrAccountName: CPointer<*>?, pFaxAccount: CPointer<*>?): Int = checkHresult(abiIFaxAccountSet_8(ptr, bstrAccountName, pFaxAccount))
    fun GetAccount(bstrAccountName: CValuesRef<*>?, pFaxAccount: CValuesRef<*>?): Int = memScoped { GetAccount(bstrAccountName?.getPointer(this), pFaxAccount?.getPointer(this)) }
    fun AddAccount(bstrAccountName: CPointer<*>?, pFaxAccount: CPointer<*>?): Int = checkHresult(abiIFaxAccountSet_9(ptr, bstrAccountName, pFaxAccount))
    fun AddAccount(bstrAccountName: CValuesRef<*>?, pFaxAccount: CValuesRef<*>?): Int = memScoped { AddAccount(bstrAccountName?.getPointer(this), pFaxAccount?.getPointer(this)) }
    fun RemoveAccount(bstrAccountName: CPointer<*>?): Int = checkHresult(abiIFaxAccountSet_10(ptr, bstrAccountName))
    fun RemoveAccount(bstrAccountName: CValuesRef<*>?): Int = memScoped { RemoveAccount(bstrAccountName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7428fbaeu, 0x841eu, 0x47b8u, 0x86f42288946dca1buL)
    }
}

interface IFaxAccountSetImpl : windows.win32.system.com.IDispatchImpl {
    fun GetAccounts(ppFaxAccounts: COpaquePointer?): Int
    fun GetAccount(bstrAccountName: COpaquePointer?, pFaxAccount: COpaquePointer?): Int
    fun AddAccount(bstrAccountName: COpaquePointer?, pFaxAccount: COpaquePointer?): Int
    fun RemoveAccount(bstrAccountName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7428fbaeu, 0x841eu, 0x47b8u, 0x86f42288946dca1buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7428fbaeu, 0x841eu, 0x47b8u, 0x86f42288946dca1buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxAccountSetImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxAccountSetImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxAccountSetImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxAccountSetImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxAccountSetImpl).GetAccounts(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFaxAccountSetImpl).GetAccount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFaxAccountSetImpl).AddAccount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxAccountSetImpl).RemoveAccount(a0) } },
            ))
        }
    }
}

private fun abiIFaxAccounts_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxAccounts_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIFaxAccounts_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFaxAccounts(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(ppUnk: CPointer<*>?): Int = checkHresult(abiIFaxAccounts_7(ptr, ppUnk))
    fun get__NewEnum(ppUnk: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppUnk?.getPointer(this)) }
    fun get_Item(vIndex: CValue<windows.win32.system.variant.VARIANT>, pFaxAccount: CPointer<*>?): Int = checkHresult(abiIFaxAccounts_8(ptr, vIndex, pFaxAccount))
    fun get_Item(vIndex: CValue<windows.win32.system.variant.VARIANT>, pFaxAccount: CValuesRef<*>?): Int = memScoped { get_Item(vIndex, pFaxAccount?.getPointer(this)) }
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiIFaxAccounts_9(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x93ea8162u, 0x8be7u, 0x42d1u, 0xae7bec74e2d989dauL)
    }
}

interface IFaxAccountsImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(ppUnk: COpaquePointer?): Int
    fun get_Count(plCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x93ea8162u, 0x8be7u, 0x42d1u, 0xae7bec74e2d989dauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x93ea8162u, 0x8be7u, 0x42d1u, 0xae7bec74e2d989dauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxAccountsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxAccountsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxAccountsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxAccountsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxAccountsImpl).get__NewEnum(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxAccountsImpl).get_Count(a0) } },
            ))
        }
    }
}

private fun abiIFaxActivity_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxActivity_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxActivity_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxActivity_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxActivity_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IFaxActivity(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_IncomingMessages(plIncomingMessages: CPointer<*>?): Int = checkHresult(abiIFaxActivity_7(ptr, plIncomingMessages))
    fun get_IncomingMessages(plIncomingMessages: CValuesRef<*>?): Int = memScoped { get_IncomingMessages(plIncomingMessages?.getPointer(this)) }
    fun get_RoutingMessages(plRoutingMessages: CPointer<*>?): Int = checkHresult(abiIFaxActivity_8(ptr, plRoutingMessages))
    fun get_RoutingMessages(plRoutingMessages: CValuesRef<*>?): Int = memScoped { get_RoutingMessages(plRoutingMessages?.getPointer(this)) }
    fun get_OutgoingMessages(plOutgoingMessages: CPointer<*>?): Int = checkHresult(abiIFaxActivity_9(ptr, plOutgoingMessages))
    fun get_OutgoingMessages(plOutgoingMessages: CValuesRef<*>?): Int = memScoped { get_OutgoingMessages(plOutgoingMessages?.getPointer(this)) }
    fun get_QueuedMessages(plQueuedMessages: CPointer<*>?): Int = checkHresult(abiIFaxActivity_10(ptr, plQueuedMessages))
    fun get_QueuedMessages(plQueuedMessages: CValuesRef<*>?): Int = memScoped { get_QueuedMessages(plQueuedMessages?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiIFaxActivity_11(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b106f97u, 0x3df5u, 0x40f2u, 0xbc3c44cb8115ebdfuL)
    }
}

interface IFaxActivityImpl : windows.win32.system.com.IDispatchImpl {
    fun get_IncomingMessages(plIncomingMessages: COpaquePointer?): Int
    fun get_RoutingMessages(plRoutingMessages: COpaquePointer?): Int
    fun get_OutgoingMessages(plOutgoingMessages: COpaquePointer?): Int
    fun get_QueuedMessages(plQueuedMessages: COpaquePointer?): Int
    fun Refresh(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b106f97u, 0x3df5u, 0x40f2u, 0xbc3c44cb8115ebdfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4b106f97u, 0x3df5u, 0x40f2u, 0xbc3c44cb8115ebdfuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxActivityImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxActivityImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxActivityImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxActivityImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxActivityImpl).get_IncomingMessages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxActivityImpl).get_RoutingMessages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxActivityImpl).get_OutgoingMessages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxActivityImpl).get_QueuedMessages(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxActivityImpl).Refresh() } },
            ))
        }
    }
}

private fun abiIFaxActivityLogging_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxActivityLogging_8(self: COpaquePointer?, a0: Short): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFaxActivityLogging_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxActivityLogging_10(self: COpaquePointer?, a0: Short): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFaxActivityLogging_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxActivityLogging_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxActivityLogging_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxActivityLogging_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IFaxActivityLogging(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_LogIncoming(pbLogIncoming: CPointer<*>?): Int = checkHresult(abiIFaxActivityLogging_7(ptr, pbLogIncoming))
    fun get_LogIncoming(pbLogIncoming: CValuesRef<*>?): Int = memScoped { get_LogIncoming(pbLogIncoming?.getPointer(this)) }
    fun put_LogIncoming(bLogIncoming: Short): Int = checkHresult(abiIFaxActivityLogging_8(ptr, bLogIncoming))
    fun get_LogOutgoing(pbLogOutgoing: CPointer<*>?): Int = checkHresult(abiIFaxActivityLogging_9(ptr, pbLogOutgoing))
    fun get_LogOutgoing(pbLogOutgoing: CValuesRef<*>?): Int = memScoped { get_LogOutgoing(pbLogOutgoing?.getPointer(this)) }
    fun put_LogOutgoing(bLogOutgoing: Short): Int = checkHresult(abiIFaxActivityLogging_10(ptr, bLogOutgoing))
    fun get_DatabasePath(pbstrDatabasePath: CPointer<*>?): Int = checkHresult(abiIFaxActivityLogging_11(ptr, pbstrDatabasePath))
    fun get_DatabasePath(pbstrDatabasePath: CValuesRef<*>?): Int = memScoped { get_DatabasePath(pbstrDatabasePath?.getPointer(this)) }
    fun put_DatabasePath(bstrDatabasePath: CPointer<*>?): Int = checkHresult(abiIFaxActivityLogging_12(ptr, bstrDatabasePath))
    fun put_DatabasePath(bstrDatabasePath: CValuesRef<*>?): Int = memScoped { put_DatabasePath(bstrDatabasePath?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiIFaxActivityLogging_13(ptr))
    fun Save(): Int = checkHresult(abiIFaxActivityLogging_14(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e29078bu, 0x5a69u, 0x497bu, 0x959249b7e7faddb5uL)
    }
}

interface IFaxActivityLoggingImpl : windows.win32.system.com.IDispatchImpl {
    fun get_LogIncoming(pbLogIncoming: COpaquePointer?): Int
    fun put_LogIncoming(bLogIncoming: Short): Int
    fun get_LogOutgoing(pbLogOutgoing: COpaquePointer?): Int
    fun put_LogOutgoing(bLogOutgoing: Short): Int
    fun get_DatabasePath(pbstrDatabasePath: COpaquePointer?): Int
    fun put_DatabasePath(bstrDatabasePath: COpaquePointer?): Int
    fun Refresh(): Int
    fun Save(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e29078bu, 0x5a69u, 0x497bu, 0x959249b7e7faddb5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1e29078bu, 0x5a69u, 0x497bu, 0x959249b7e7faddb5uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxActivityLoggingImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxActivityLoggingImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxActivityLoggingImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxActivityLoggingImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxActivityLoggingImpl).get_LogIncoming(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFaxActivityLoggingImpl).put_LogIncoming(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxActivityLoggingImpl).get_LogOutgoing(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFaxActivityLoggingImpl).put_LogOutgoing(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxActivityLoggingImpl).get_DatabasePath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxActivityLoggingImpl).put_DatabasePath(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxActivityLoggingImpl).Refresh() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxActivityLoggingImpl).Save() } },
            ))
        }
    }
}

private fun abiIFaxConfiguration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxConfiguration_8(self: COpaquePointer?, a0: Short): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFaxConfiguration_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxConfiguration_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxConfiguration_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxConfiguration_12(self: COpaquePointer?, a0: Short): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFaxConfiguration_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxConfiguration_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxConfiguration_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxConfiguration_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxConfiguration_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxConfiguration_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxConfiguration_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxConfiguration_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxConfiguration_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxConfiguration_22(self: COpaquePointer?, a0: Short): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFaxConfiguration_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxConfiguration_24(self: COpaquePointer?, a0: Short): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFaxConfiguration_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxConfiguration_26(self: COpaquePointer?, a0: Short): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFaxConfiguration_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxConfiguration_28(self: COpaquePointer?, a0: Short): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFaxConfiguration_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxConfiguration_30(self: COpaquePointer?, a0: Int): Int = method(self, 30).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxConfiguration_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxConfiguration_32(self: COpaquePointer?, a0: Int): Int = method(self, 32).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxConfiguration_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxConfiguration_34(self: COpaquePointer?, a0: Double): Int = method(self, 34).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIFaxConfiguration_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxConfiguration_36(self: COpaquePointer?, a0: Double): Int = method(self, 36).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIFaxConfiguration_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxConfiguration_38(self: COpaquePointer?, a0: Int): Int = method(self, 38).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxConfiguration_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxConfiguration_40(self: COpaquePointer?, a0: Short): Int = method(self, 40).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFaxConfiguration_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxConfiguration_42(self: COpaquePointer?, a0: Short): Int = method(self, 42).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFaxConfiguration_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxConfiguration_44(self: COpaquePointer?, a0: Short): Int = method(self, 44).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFaxConfiguration_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxConfiguration_46(self: COpaquePointer?, a0: Short): Int = method(self, 46).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFaxConfiguration_47(self: COpaquePointer?): Int = method(self, 47).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxConfiguration_48(self: COpaquePointer?): Int = method(self, 48).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IFaxConfiguration(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_UseArchive(pbUseArchive: CPointer<*>?): Int = checkHresult(abiIFaxConfiguration_7(ptr, pbUseArchive))
    fun get_UseArchive(pbUseArchive: CValuesRef<*>?): Int = memScoped { get_UseArchive(pbUseArchive?.getPointer(this)) }
    fun put_UseArchive(bUseArchive: Short): Int = checkHresult(abiIFaxConfiguration_8(ptr, bUseArchive))
    fun get_ArchiveLocation(pbstrArchiveLocation: CPointer<*>?): Int = checkHresult(abiIFaxConfiguration_9(ptr, pbstrArchiveLocation))
    fun get_ArchiveLocation(pbstrArchiveLocation: CValuesRef<*>?): Int = memScoped { get_ArchiveLocation(pbstrArchiveLocation?.getPointer(this)) }
    fun put_ArchiveLocation(bstrArchiveLocation: CPointer<*>?): Int = checkHresult(abiIFaxConfiguration_10(ptr, bstrArchiveLocation))
    fun put_ArchiveLocation(bstrArchiveLocation: CValuesRef<*>?): Int = memScoped { put_ArchiveLocation(bstrArchiveLocation?.getPointer(this)) }
    fun get_SizeQuotaWarning(pbSizeQuotaWarning: CPointer<*>?): Int = checkHresult(abiIFaxConfiguration_11(ptr, pbSizeQuotaWarning))
    fun get_SizeQuotaWarning(pbSizeQuotaWarning: CValuesRef<*>?): Int = memScoped { get_SizeQuotaWarning(pbSizeQuotaWarning?.getPointer(this)) }
    fun put_SizeQuotaWarning(bSizeQuotaWarning: Short): Int = checkHresult(abiIFaxConfiguration_12(ptr, bSizeQuotaWarning))
    fun get_HighQuotaWaterMark(plHighQuotaWaterMark: CPointer<*>?): Int = checkHresult(abiIFaxConfiguration_13(ptr, plHighQuotaWaterMark))
    fun get_HighQuotaWaterMark(plHighQuotaWaterMark: CValuesRef<*>?): Int = memScoped { get_HighQuotaWaterMark(plHighQuotaWaterMark?.getPointer(this)) }
    fun put_HighQuotaWaterMark(lHighQuotaWaterMark: Int): Int = checkHresult(abiIFaxConfiguration_14(ptr, lHighQuotaWaterMark))
    fun get_LowQuotaWaterMark(plLowQuotaWaterMark: CPointer<*>?): Int = checkHresult(abiIFaxConfiguration_15(ptr, plLowQuotaWaterMark))
    fun get_LowQuotaWaterMark(plLowQuotaWaterMark: CValuesRef<*>?): Int = memScoped { get_LowQuotaWaterMark(plLowQuotaWaterMark?.getPointer(this)) }
    fun put_LowQuotaWaterMark(lLowQuotaWaterMark: Int): Int = checkHresult(abiIFaxConfiguration_16(ptr, lLowQuotaWaterMark))
    fun get_ArchiveAgeLimit(plArchiveAgeLimit: CPointer<*>?): Int = checkHresult(abiIFaxConfiguration_17(ptr, plArchiveAgeLimit))
    fun get_ArchiveAgeLimit(plArchiveAgeLimit: CValuesRef<*>?): Int = memScoped { get_ArchiveAgeLimit(plArchiveAgeLimit?.getPointer(this)) }
    fun put_ArchiveAgeLimit(lArchiveAgeLimit: Int): Int = checkHresult(abiIFaxConfiguration_18(ptr, lArchiveAgeLimit))
    fun get_ArchiveSizeLow(plSizeLow: CPointer<*>?): Int = checkHresult(abiIFaxConfiguration_19(ptr, plSizeLow))
    fun get_ArchiveSizeLow(plSizeLow: CValuesRef<*>?): Int = memScoped { get_ArchiveSizeLow(plSizeLow?.getPointer(this)) }
    fun get_ArchiveSizeHigh(plSizeHigh: CPointer<*>?): Int = checkHresult(abiIFaxConfiguration_20(ptr, plSizeHigh))
    fun get_ArchiveSizeHigh(plSizeHigh: CValuesRef<*>?): Int = memScoped { get_ArchiveSizeHigh(plSizeHigh?.getPointer(this)) }
    fun get_OutgoingQueueBlocked(pbOutgoingBlocked: CPointer<*>?): Int = checkHresult(abiIFaxConfiguration_21(ptr, pbOutgoingBlocked))
    fun get_OutgoingQueueBlocked(pbOutgoingBlocked: CValuesRef<*>?): Int = memScoped { get_OutgoingQueueBlocked(pbOutgoingBlocked?.getPointer(this)) }
    fun put_OutgoingQueueBlocked(bOutgoingBlocked: Short): Int = checkHresult(abiIFaxConfiguration_22(ptr, bOutgoingBlocked))
    fun get_OutgoingQueuePaused(pbOutgoingPaused: CPointer<*>?): Int = checkHresult(abiIFaxConfiguration_23(ptr, pbOutgoingPaused))
    fun get_OutgoingQueuePaused(pbOutgoingPaused: CValuesRef<*>?): Int = memScoped { get_OutgoingQueuePaused(pbOutgoingPaused?.getPointer(this)) }
    fun put_OutgoingQueuePaused(bOutgoingPaused: Short): Int = checkHresult(abiIFaxConfiguration_24(ptr, bOutgoingPaused))
    fun get_AllowPersonalCoverPages(pbAllowPersonalCoverPages: CPointer<*>?): Int = checkHresult(abiIFaxConfiguration_25(ptr, pbAllowPersonalCoverPages))
    fun get_AllowPersonalCoverPages(pbAllowPersonalCoverPages: CValuesRef<*>?): Int = memScoped { get_AllowPersonalCoverPages(pbAllowPersonalCoverPages?.getPointer(this)) }
    fun put_AllowPersonalCoverPages(bAllowPersonalCoverPages: Short): Int = checkHresult(abiIFaxConfiguration_26(ptr, bAllowPersonalCoverPages))
    fun get_UseDeviceTSID(pbUseDeviceTSID: CPointer<*>?): Int = checkHresult(abiIFaxConfiguration_27(ptr, pbUseDeviceTSID))
    fun get_UseDeviceTSID(pbUseDeviceTSID: CValuesRef<*>?): Int = memScoped { get_UseDeviceTSID(pbUseDeviceTSID?.getPointer(this)) }
    fun put_UseDeviceTSID(bUseDeviceTSID: Short): Int = checkHresult(abiIFaxConfiguration_28(ptr, bUseDeviceTSID))
    fun get_Retries(plRetries: CPointer<*>?): Int = checkHresult(abiIFaxConfiguration_29(ptr, plRetries))
    fun get_Retries(plRetries: CValuesRef<*>?): Int = memScoped { get_Retries(plRetries?.getPointer(this)) }
    fun put_Retries(lRetries: Int): Int = checkHresult(abiIFaxConfiguration_30(ptr, lRetries))
    fun get_RetryDelay(plRetryDelay: CPointer<*>?): Int = checkHresult(abiIFaxConfiguration_31(ptr, plRetryDelay))
    fun get_RetryDelay(plRetryDelay: CValuesRef<*>?): Int = memScoped { get_RetryDelay(plRetryDelay?.getPointer(this)) }
    fun put_RetryDelay(lRetryDelay: Int): Int = checkHresult(abiIFaxConfiguration_32(ptr, lRetryDelay))
    fun get_DiscountRateStart(pdateDiscountRateStart: CPointer<*>?): Int = checkHresult(abiIFaxConfiguration_33(ptr, pdateDiscountRateStart))
    fun get_DiscountRateStart(pdateDiscountRateStart: CValuesRef<*>?): Int = memScoped { get_DiscountRateStart(pdateDiscountRateStart?.getPointer(this)) }
    fun put_DiscountRateStart(dateDiscountRateStart: Double): Int = checkHresult(abiIFaxConfiguration_34(ptr, dateDiscountRateStart))
    fun get_DiscountRateEnd(pdateDiscountRateEnd: CPointer<*>?): Int = checkHresult(abiIFaxConfiguration_35(ptr, pdateDiscountRateEnd))
    fun get_DiscountRateEnd(pdateDiscountRateEnd: CValuesRef<*>?): Int = memScoped { get_DiscountRateEnd(pdateDiscountRateEnd?.getPointer(this)) }
    fun put_DiscountRateEnd(dateDiscountRateEnd: Double): Int = checkHresult(abiIFaxConfiguration_36(ptr, dateDiscountRateEnd))
    fun get_OutgoingQueueAgeLimit(plOutgoingQueueAgeLimit: CPointer<*>?): Int = checkHresult(abiIFaxConfiguration_37(ptr, plOutgoingQueueAgeLimit))
    fun get_OutgoingQueueAgeLimit(plOutgoingQueueAgeLimit: CValuesRef<*>?): Int = memScoped { get_OutgoingQueueAgeLimit(plOutgoingQueueAgeLimit?.getPointer(this)) }
    fun put_OutgoingQueueAgeLimit(lOutgoingQueueAgeLimit: Int): Int = checkHresult(abiIFaxConfiguration_38(ptr, lOutgoingQueueAgeLimit))
    fun get_Branding(pbBranding: CPointer<*>?): Int = checkHresult(abiIFaxConfiguration_39(ptr, pbBranding))
    fun get_Branding(pbBranding: CValuesRef<*>?): Int = memScoped { get_Branding(pbBranding?.getPointer(this)) }
    fun put_Branding(bBranding: Short): Int = checkHresult(abiIFaxConfiguration_40(ptr, bBranding))
    fun get_IncomingQueueBlocked(pbIncomingBlocked: CPointer<*>?): Int = checkHresult(abiIFaxConfiguration_41(ptr, pbIncomingBlocked))
    fun get_IncomingQueueBlocked(pbIncomingBlocked: CValuesRef<*>?): Int = memScoped { get_IncomingQueueBlocked(pbIncomingBlocked?.getPointer(this)) }
    fun put_IncomingQueueBlocked(bIncomingBlocked: Short): Int = checkHresult(abiIFaxConfiguration_42(ptr, bIncomingBlocked))
    fun get_AutoCreateAccountOnConnect(pbAutoCreateAccountOnConnect: CPointer<*>?): Int = checkHresult(abiIFaxConfiguration_43(ptr, pbAutoCreateAccountOnConnect))
    fun get_AutoCreateAccountOnConnect(pbAutoCreateAccountOnConnect: CValuesRef<*>?): Int = memScoped { get_AutoCreateAccountOnConnect(pbAutoCreateAccountOnConnect?.getPointer(this)) }
    fun put_AutoCreateAccountOnConnect(bAutoCreateAccountOnConnect: Short): Int = checkHresult(abiIFaxConfiguration_44(ptr, bAutoCreateAccountOnConnect))
    fun get_IncomingFaxesArePublic(pbIncomingFaxesArePublic: CPointer<*>?): Int = checkHresult(abiIFaxConfiguration_45(ptr, pbIncomingFaxesArePublic))
    fun get_IncomingFaxesArePublic(pbIncomingFaxesArePublic: CValuesRef<*>?): Int = memScoped { get_IncomingFaxesArePublic(pbIncomingFaxesArePublic?.getPointer(this)) }
    fun put_IncomingFaxesArePublic(bIncomingFaxesArePublic: Short): Int = checkHresult(abiIFaxConfiguration_46(ptr, bIncomingFaxesArePublic))
    fun Refresh(): Int = checkHresult(abiIFaxConfiguration_47(ptr))
    fun Save(): Int = checkHresult(abiIFaxConfiguration_48(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10f4d0f7u, 0x994u, 0x4543u, 0xab6e506949128c40uL)
    }
}

interface IFaxConfigurationImpl : windows.win32.system.com.IDispatchImpl {
    fun get_UseArchive(pbUseArchive: COpaquePointer?): Int
    fun put_UseArchive(bUseArchive: Short): Int
    fun get_ArchiveLocation(pbstrArchiveLocation: COpaquePointer?): Int
    fun put_ArchiveLocation(bstrArchiveLocation: COpaquePointer?): Int
    fun get_SizeQuotaWarning(pbSizeQuotaWarning: COpaquePointer?): Int
    fun put_SizeQuotaWarning(bSizeQuotaWarning: Short): Int
    fun get_HighQuotaWaterMark(plHighQuotaWaterMark: COpaquePointer?): Int
    fun put_HighQuotaWaterMark(lHighQuotaWaterMark: Int): Int
    fun get_LowQuotaWaterMark(plLowQuotaWaterMark: COpaquePointer?): Int
    fun put_LowQuotaWaterMark(lLowQuotaWaterMark: Int): Int
    fun get_ArchiveAgeLimit(plArchiveAgeLimit: COpaquePointer?): Int
    fun put_ArchiveAgeLimit(lArchiveAgeLimit: Int): Int
    fun get_ArchiveSizeLow(plSizeLow: COpaquePointer?): Int
    fun get_ArchiveSizeHigh(plSizeHigh: COpaquePointer?): Int
    fun get_OutgoingQueueBlocked(pbOutgoingBlocked: COpaquePointer?): Int
    fun put_OutgoingQueueBlocked(bOutgoingBlocked: Short): Int
    fun get_OutgoingQueuePaused(pbOutgoingPaused: COpaquePointer?): Int
    fun put_OutgoingQueuePaused(bOutgoingPaused: Short): Int
    fun get_AllowPersonalCoverPages(pbAllowPersonalCoverPages: COpaquePointer?): Int
    fun put_AllowPersonalCoverPages(bAllowPersonalCoverPages: Short): Int
    fun get_UseDeviceTSID(pbUseDeviceTSID: COpaquePointer?): Int
    fun put_UseDeviceTSID(bUseDeviceTSID: Short): Int
    fun get_Retries(plRetries: COpaquePointer?): Int
    fun put_Retries(lRetries: Int): Int
    fun get_RetryDelay(plRetryDelay: COpaquePointer?): Int
    fun put_RetryDelay(lRetryDelay: Int): Int
    fun get_DiscountRateStart(pdateDiscountRateStart: COpaquePointer?): Int
    fun put_DiscountRateStart(dateDiscountRateStart: Double): Int
    fun get_DiscountRateEnd(pdateDiscountRateEnd: COpaquePointer?): Int
    fun put_DiscountRateEnd(dateDiscountRateEnd: Double): Int
    fun get_OutgoingQueueAgeLimit(plOutgoingQueueAgeLimit: COpaquePointer?): Int
    fun put_OutgoingQueueAgeLimit(lOutgoingQueueAgeLimit: Int): Int
    fun get_Branding(pbBranding: COpaquePointer?): Int
    fun put_Branding(bBranding: Short): Int
    fun get_IncomingQueueBlocked(pbIncomingBlocked: COpaquePointer?): Int
    fun put_IncomingQueueBlocked(bIncomingBlocked: Short): Int
    fun get_AutoCreateAccountOnConnect(pbAutoCreateAccountOnConnect: COpaquePointer?): Int
    fun put_AutoCreateAccountOnConnect(bAutoCreateAccountOnConnect: Short): Int
    fun get_IncomingFaxesArePublic(pbIncomingFaxesArePublic: COpaquePointer?): Int
    fun put_IncomingFaxesArePublic(bIncomingFaxesArePublic: Short): Int
    fun Refresh(): Int
    fun Save(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10f4d0f7u, 0x994u, 0x4543u, 0xab6e506949128c40uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x10f4d0f7u, 0x994u, 0x4543u, 0xab6e506949128c40uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxConfigurationImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxConfigurationImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxConfigurationImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxConfigurationImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxConfigurationImpl).get_UseArchive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFaxConfigurationImpl).put_UseArchive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxConfigurationImpl).get_ArchiveLocation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxConfigurationImpl).put_ArchiveLocation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxConfigurationImpl).get_SizeQuotaWarning(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFaxConfigurationImpl).put_SizeQuotaWarning(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxConfigurationImpl).get_HighQuotaWaterMark(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxConfigurationImpl).put_HighQuotaWaterMark(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxConfigurationImpl).get_LowQuotaWaterMark(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxConfigurationImpl).put_LowQuotaWaterMark(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxConfigurationImpl).get_ArchiveAgeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxConfigurationImpl).put_ArchiveAgeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxConfigurationImpl).get_ArchiveSizeLow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxConfigurationImpl).get_ArchiveSizeHigh(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxConfigurationImpl).get_OutgoingQueueBlocked(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFaxConfigurationImpl).put_OutgoingQueueBlocked(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxConfigurationImpl).get_OutgoingQueuePaused(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFaxConfigurationImpl).put_OutgoingQueuePaused(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxConfigurationImpl).get_AllowPersonalCoverPages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFaxConfigurationImpl).put_AllowPersonalCoverPages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxConfigurationImpl).get_UseDeviceTSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFaxConfigurationImpl).put_UseDeviceTSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxConfigurationImpl).get_Retries(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxConfigurationImpl).put_Retries(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxConfigurationImpl).get_RetryDelay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxConfigurationImpl).put_RetryDelay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxConfigurationImpl).get_DiscountRateStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IFaxConfigurationImpl).put_DiscountRateStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxConfigurationImpl).get_DiscountRateEnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IFaxConfigurationImpl).put_DiscountRateEnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxConfigurationImpl).get_OutgoingQueueAgeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxConfigurationImpl).put_OutgoingQueueAgeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxConfigurationImpl).get_Branding(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFaxConfigurationImpl).put_Branding(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxConfigurationImpl).get_IncomingQueueBlocked(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFaxConfigurationImpl).put_IncomingQueueBlocked(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxConfigurationImpl).get_AutoCreateAccountOnConnect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFaxConfigurationImpl).put_AutoCreateAccountOnConnect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxConfigurationImpl).get_IncomingFaxesArePublic(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFaxConfigurationImpl).put_IncomingFaxesArePublic(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxConfigurationImpl).Refresh() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxConfigurationImpl).Save() } },
            ))
        }
    }
}

private fun abiIFaxDevice_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDevice_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDevice_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDevice_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDevice_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDevice_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDevice_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDevice_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDevice_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDevice_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDevice_17(self: COpaquePointer?, a0: Short): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFaxDevice_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDevice_19(self: COpaquePointer?, a0: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxDevice_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDevice_21(self: COpaquePointer?, a0: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxDevice_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDevice_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDevice_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDevice_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDevice_26(self: COpaquePointer?): Int = method(self, 26).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxDevice_27(self: COpaquePointer?): Int = method(self, 27).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxDevice_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFaxDevice_29(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 29).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIFaxDevice_30(self: COpaquePointer?, a0: CPointer<*>?, a1: Short): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIFaxDevice_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDevice_32(self: COpaquePointer?): Int = method(self, 32).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IFaxDevice(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Id(plId: CPointer<*>?): Int = checkHresult(abiIFaxDevice_7(ptr, plId))
    fun get_Id(plId: CValuesRef<*>?): Int = memScoped { get_Id(plId?.getPointer(this)) }
    fun get_DeviceName(pbstrDeviceName: CPointer<*>?): Int = checkHresult(abiIFaxDevice_8(ptr, pbstrDeviceName))
    fun get_DeviceName(pbstrDeviceName: CValuesRef<*>?): Int = memScoped { get_DeviceName(pbstrDeviceName?.getPointer(this)) }
    fun get_ProviderUniqueName(pbstrProviderUniqueName: CPointer<*>?): Int = checkHresult(abiIFaxDevice_9(ptr, pbstrProviderUniqueName))
    fun get_ProviderUniqueName(pbstrProviderUniqueName: CValuesRef<*>?): Int = memScoped { get_ProviderUniqueName(pbstrProviderUniqueName?.getPointer(this)) }
    fun get_PoweredOff(pbPoweredOff: CPointer<*>?): Int = checkHresult(abiIFaxDevice_10(ptr, pbPoweredOff))
    fun get_PoweredOff(pbPoweredOff: CValuesRef<*>?): Int = memScoped { get_PoweredOff(pbPoweredOff?.getPointer(this)) }
    fun get_ReceivingNow(pbReceivingNow: CPointer<*>?): Int = checkHresult(abiIFaxDevice_11(ptr, pbReceivingNow))
    fun get_ReceivingNow(pbReceivingNow: CValuesRef<*>?): Int = memScoped { get_ReceivingNow(pbReceivingNow?.getPointer(this)) }
    fun get_SendingNow(pbSendingNow: CPointer<*>?): Int = checkHresult(abiIFaxDevice_12(ptr, pbSendingNow))
    fun get_SendingNow(pbSendingNow: CValuesRef<*>?): Int = memScoped { get_SendingNow(pbSendingNow?.getPointer(this)) }
    fun get_UsedRoutingMethods(pvUsedRoutingMethods: CPointer<*>?): Int = checkHresult(abiIFaxDevice_13(ptr, pvUsedRoutingMethods))
    fun get_UsedRoutingMethods(pvUsedRoutingMethods: CValuesRef<*>?): Int = memScoped { get_UsedRoutingMethods(pvUsedRoutingMethods?.getPointer(this)) }
    fun get_Description(pbstrDescription: CPointer<*>?): Int = checkHresult(abiIFaxDevice_14(ptr, pbstrDescription))
    fun get_Description(pbstrDescription: CValuesRef<*>?): Int = memScoped { get_Description(pbstrDescription?.getPointer(this)) }
    fun put_Description(bstrDescription: CPointer<*>?): Int = checkHresult(abiIFaxDevice_15(ptr, bstrDescription))
    fun put_Description(bstrDescription: CValuesRef<*>?): Int = memScoped { put_Description(bstrDescription?.getPointer(this)) }
    fun get_SendEnabled(pbSendEnabled: CPointer<*>?): Int = checkHresult(abiIFaxDevice_16(ptr, pbSendEnabled))
    fun get_SendEnabled(pbSendEnabled: CValuesRef<*>?): Int = memScoped { get_SendEnabled(pbSendEnabled?.getPointer(this)) }
    fun put_SendEnabled(bSendEnabled: Short): Int = checkHresult(abiIFaxDevice_17(ptr, bSendEnabled))
    fun get_ReceiveMode(pReceiveMode: CPointer<*>?): Int = checkHresult(abiIFaxDevice_18(ptr, pReceiveMode))
    fun get_ReceiveMode(pReceiveMode: CValuesRef<*>?): Int = memScoped { get_ReceiveMode(pReceiveMode?.getPointer(this)) }
    fun put_ReceiveMode(ReceiveMode: Int): Int = checkHresult(abiIFaxDevice_19(ptr, ReceiveMode))
    fun get_RingsBeforeAnswer(plRingsBeforeAnswer: CPointer<*>?): Int = checkHresult(abiIFaxDevice_20(ptr, plRingsBeforeAnswer))
    fun get_RingsBeforeAnswer(plRingsBeforeAnswer: CValuesRef<*>?): Int = memScoped { get_RingsBeforeAnswer(plRingsBeforeAnswer?.getPointer(this)) }
    fun put_RingsBeforeAnswer(lRingsBeforeAnswer: Int): Int = checkHresult(abiIFaxDevice_21(ptr, lRingsBeforeAnswer))
    fun get_CSID(pbstrCSID: CPointer<*>?): Int = checkHresult(abiIFaxDevice_22(ptr, pbstrCSID))
    fun get_CSID(pbstrCSID: CValuesRef<*>?): Int = memScoped { get_CSID(pbstrCSID?.getPointer(this)) }
    fun put_CSID(bstrCSID: CPointer<*>?): Int = checkHresult(abiIFaxDevice_23(ptr, bstrCSID))
    fun put_CSID(bstrCSID: CValuesRef<*>?): Int = memScoped { put_CSID(bstrCSID?.getPointer(this)) }
    fun get_TSID(pbstrTSID: CPointer<*>?): Int = checkHresult(abiIFaxDevice_24(ptr, pbstrTSID))
    fun get_TSID(pbstrTSID: CValuesRef<*>?): Int = memScoped { get_TSID(pbstrTSID?.getPointer(this)) }
    fun put_TSID(bstrTSID: CPointer<*>?): Int = checkHresult(abiIFaxDevice_25(ptr, bstrTSID))
    fun put_TSID(bstrTSID: CValuesRef<*>?): Int = memScoped { put_TSID(bstrTSID?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiIFaxDevice_26(ptr))
    fun Save(): Int = checkHresult(abiIFaxDevice_27(ptr))
    fun GetExtensionProperty(bstrGUID: CPointer<*>?, pvProperty: CPointer<*>?): Int = checkHresult(abiIFaxDevice_28(ptr, bstrGUID, pvProperty))
    fun GetExtensionProperty(bstrGUID: CValuesRef<*>?, pvProperty: CValuesRef<*>?): Int = memScoped { GetExtensionProperty(bstrGUID?.getPointer(this), pvProperty?.getPointer(this)) }
    fun SetExtensionProperty(bstrGUID: CPointer<*>?, vProperty: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIFaxDevice_29(ptr, bstrGUID, vProperty))
    fun SetExtensionProperty(bstrGUID: CValuesRef<*>?, vProperty: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { SetExtensionProperty(bstrGUID?.getPointer(this), vProperty) }
    fun UseRoutingMethod(bstrMethodGUID: CPointer<*>?, bUse: Short): Int = checkHresult(abiIFaxDevice_30(ptr, bstrMethodGUID, bUse))
    fun UseRoutingMethod(bstrMethodGUID: CValuesRef<*>?, bUse: Short): Int = memScoped { UseRoutingMethod(bstrMethodGUID?.getPointer(this), bUse) }
    fun get_RingingNow(pbRingingNow: CPointer<*>?): Int = checkHresult(abiIFaxDevice_31(ptr, pbRingingNow))
    fun get_RingingNow(pbRingingNow: CValuesRef<*>?): Int = memScoped { get_RingingNow(pbRingingNow?.getPointer(this)) }
    fun AnswerCall(): Int = checkHresult(abiIFaxDevice_32(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x49306c59u, 0xb52eu, 0x4867u, 0x9df4ca5841c956d0uL)
    }
}

interface IFaxDeviceImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Id(plId: COpaquePointer?): Int
    fun get_DeviceName(pbstrDeviceName: COpaquePointer?): Int
    fun get_ProviderUniqueName(pbstrProviderUniqueName: COpaquePointer?): Int
    fun get_PoweredOff(pbPoweredOff: COpaquePointer?): Int
    fun get_ReceivingNow(pbReceivingNow: COpaquePointer?): Int
    fun get_SendingNow(pbSendingNow: COpaquePointer?): Int
    fun get_UsedRoutingMethods(pvUsedRoutingMethods: COpaquePointer?): Int
    fun get_Description(pbstrDescription: COpaquePointer?): Int
    fun put_Description(bstrDescription: COpaquePointer?): Int
    fun get_SendEnabled(pbSendEnabled: COpaquePointer?): Int
    fun put_SendEnabled(bSendEnabled: Short): Int
    fun get_ReceiveMode(pReceiveMode: COpaquePointer?): Int
    fun put_ReceiveMode(ReceiveMode: Int): Int
    fun get_RingsBeforeAnswer(plRingsBeforeAnswer: COpaquePointer?): Int
    fun put_RingsBeforeAnswer(lRingsBeforeAnswer: Int): Int
    fun get_CSID(pbstrCSID: COpaquePointer?): Int
    fun put_CSID(bstrCSID: COpaquePointer?): Int
    fun get_TSID(pbstrTSID: COpaquePointer?): Int
    fun put_TSID(bstrTSID: COpaquePointer?): Int
    fun Refresh(): Int
    fun Save(): Int
    fun GetExtensionProperty(bstrGUID: COpaquePointer?, pvProperty: COpaquePointer?): Int
    fun UseRoutingMethod(bstrMethodGUID: COpaquePointer?, bUse: Short): Int
    fun get_RingingNow(pbRingingNow: COpaquePointer?): Int
    fun AnswerCall(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x49306c59u, 0xb52eu, 0x4867u, 0x9df4ca5841c956d0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x49306c59u, 0xb52eu, 0x4867u, 0x9df4ca5841c956d0uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxDeviceImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxDeviceImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxDeviceImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceImpl).get_DeviceName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceImpl).get_ProviderUniqueName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceImpl).get_PoweredOff(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceImpl).get_ReceivingNow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceImpl).get_SendingNow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceImpl).get_UsedRoutingMethods(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceImpl).get_SendEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFaxDeviceImpl).put_SendEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceImpl).get_ReceiveMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxDeviceImpl).put_ReceiveMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceImpl).get_RingsBeforeAnswer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxDeviceImpl).put_RingsBeforeAnswer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceImpl).get_CSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceImpl).put_CSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceImpl).get_TSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceImpl).put_TSID(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxDeviceImpl).Refresh() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxDeviceImpl).Save() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFaxDeviceImpl).GetExtensionProperty(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as IFaxDeviceImpl).UseRoutingMethod(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceImpl).get_RingingNow(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxDeviceImpl).AnswerCall() } },
            ))
        }
    }
}

private fun abiIFaxDeviceIds_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDeviceIds_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFaxDeviceIds_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDeviceIds_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxDeviceIds_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxDeviceIds_12(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

open class IFaxDeviceIds(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(ppUnk: CPointer<*>?): Int = checkHresult(abiIFaxDeviceIds_7(ptr, ppUnk))
    fun get__NewEnum(ppUnk: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppUnk?.getPointer(this)) }
    fun get_Item(lIndex: Int, plDeviceId: CPointer<*>?): Int = checkHresult(abiIFaxDeviceIds_8(ptr, lIndex, plDeviceId))
    fun get_Item(lIndex: Int, plDeviceId: CValuesRef<*>?): Int = memScoped { get_Item(lIndex, plDeviceId?.getPointer(this)) }
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiIFaxDeviceIds_9(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun Add(lDeviceId: Int): Int = checkHresult(abiIFaxDeviceIds_10(ptr, lDeviceId))
    fun Remove(lIndex: Int): Int = checkHresult(abiIFaxDeviceIds_11(ptr, lIndex))
    fun SetOrder(lDeviceId: Int, lNewOrder: Int): Int = checkHresult(abiIFaxDeviceIds_12(ptr, lDeviceId, lNewOrder))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f0f813fu, 0x4ce9u, 0x443eu, 0x8ca1738cfaeee149uL)
    }
}

interface IFaxDeviceIdsImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(ppUnk: COpaquePointer?): Int
    fun get_Item(lIndex: Int, plDeviceId: COpaquePointer?): Int
    fun get_Count(plCount: COpaquePointer?): Int
    fun Add(lDeviceId: Int): Int
    fun Remove(lIndex: Int): Int
    fun SetOrder(lDeviceId: Int, lNewOrder: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f0f813fu, 0x4ce9u, 0x443eu, 0x8ca1738cfaeee149uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2f0f813fu, 0x4ce9u, 0x443eu, 0x8ca1738cfaeee149uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceIdsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxDeviceIdsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxDeviceIdsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxDeviceIdsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceIdsImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFaxDeviceIdsImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceIdsImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxDeviceIdsImpl).Add(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxDeviceIdsImpl).Remove(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IFaxDeviceIdsImpl).SetOrder(a0, a1) } },
            ))
        }
    }
}

private fun abiIFaxDeviceProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDeviceProvider_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDeviceProvider_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDeviceProvider_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDeviceProvider_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDeviceProvider_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDeviceProvider_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDeviceProvider_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDeviceProvider_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDeviceProvider_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDeviceProvider_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDeviceProvider_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFaxDeviceProvider(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_FriendlyName(pbstrFriendlyName: CPointer<*>?): Int = checkHresult(abiIFaxDeviceProvider_7(ptr, pbstrFriendlyName))
    fun get_FriendlyName(pbstrFriendlyName: CValuesRef<*>?): Int = memScoped { get_FriendlyName(pbstrFriendlyName?.getPointer(this)) }
    fun get_ImageName(pbstrImageName: CPointer<*>?): Int = checkHresult(abiIFaxDeviceProvider_8(ptr, pbstrImageName))
    fun get_ImageName(pbstrImageName: CValuesRef<*>?): Int = memScoped { get_ImageName(pbstrImageName?.getPointer(this)) }
    fun get_UniqueName(pbstrUniqueName: CPointer<*>?): Int = checkHresult(abiIFaxDeviceProvider_9(ptr, pbstrUniqueName))
    fun get_UniqueName(pbstrUniqueName: CValuesRef<*>?): Int = memScoped { get_UniqueName(pbstrUniqueName?.getPointer(this)) }
    fun get_TapiProviderName(pbstrTapiProviderName: CPointer<*>?): Int = checkHresult(abiIFaxDeviceProvider_10(ptr, pbstrTapiProviderName))
    fun get_TapiProviderName(pbstrTapiProviderName: CValuesRef<*>?): Int = memScoped { get_TapiProviderName(pbstrTapiProviderName?.getPointer(this)) }
    fun get_MajorVersion(plMajorVersion: CPointer<*>?): Int = checkHresult(abiIFaxDeviceProvider_11(ptr, plMajorVersion))
    fun get_MajorVersion(plMajorVersion: CValuesRef<*>?): Int = memScoped { get_MajorVersion(plMajorVersion?.getPointer(this)) }
    fun get_MinorVersion(plMinorVersion: CPointer<*>?): Int = checkHresult(abiIFaxDeviceProvider_12(ptr, plMinorVersion))
    fun get_MinorVersion(plMinorVersion: CValuesRef<*>?): Int = memScoped { get_MinorVersion(plMinorVersion?.getPointer(this)) }
    fun get_MajorBuild(plMajorBuild: CPointer<*>?): Int = checkHresult(abiIFaxDeviceProvider_13(ptr, plMajorBuild))
    fun get_MajorBuild(plMajorBuild: CValuesRef<*>?): Int = memScoped { get_MajorBuild(plMajorBuild?.getPointer(this)) }
    fun get_MinorBuild(plMinorBuild: CPointer<*>?): Int = checkHresult(abiIFaxDeviceProvider_14(ptr, plMinorBuild))
    fun get_MinorBuild(plMinorBuild: CValuesRef<*>?): Int = memScoped { get_MinorBuild(plMinorBuild?.getPointer(this)) }
    fun get_Debug(pbDebug: CPointer<*>?): Int = checkHresult(abiIFaxDeviceProvider_15(ptr, pbDebug))
    fun get_Debug(pbDebug: CValuesRef<*>?): Int = memScoped { get_Debug(pbDebug?.getPointer(this)) }
    fun get_Status(pStatus: CPointer<*>?): Int = checkHresult(abiIFaxDeviceProvider_16(ptr, pStatus))
    fun get_Status(pStatus: CValuesRef<*>?): Int = memScoped { get_Status(pStatus?.getPointer(this)) }
    fun get_InitErrorCode(plInitErrorCode: CPointer<*>?): Int = checkHresult(abiIFaxDeviceProvider_17(ptr, plInitErrorCode))
    fun get_InitErrorCode(plInitErrorCode: CValuesRef<*>?): Int = memScoped { get_InitErrorCode(plInitErrorCode?.getPointer(this)) }
    fun get_DeviceIds(pvDeviceIds: CPointer<*>?): Int = checkHresult(abiIFaxDeviceProvider_18(ptr, pvDeviceIds))
    fun get_DeviceIds(pvDeviceIds: CValuesRef<*>?): Int = memScoped { get_DeviceIds(pvDeviceIds?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x290eac63u, 0x83ecu, 0x449cu, 0x8417f148df8c682auL)
    }
}

interface IFaxDeviceProviderImpl : windows.win32.system.com.IDispatchImpl {
    fun get_FriendlyName(pbstrFriendlyName: COpaquePointer?): Int
    fun get_ImageName(pbstrImageName: COpaquePointer?): Int
    fun get_UniqueName(pbstrUniqueName: COpaquePointer?): Int
    fun get_TapiProviderName(pbstrTapiProviderName: COpaquePointer?): Int
    fun get_MajorVersion(plMajorVersion: COpaquePointer?): Int
    fun get_MinorVersion(plMinorVersion: COpaquePointer?): Int
    fun get_MajorBuild(plMajorBuild: COpaquePointer?): Int
    fun get_MinorBuild(plMinorBuild: COpaquePointer?): Int
    fun get_Debug(pbDebug: COpaquePointer?): Int
    fun get_Status(pStatus: COpaquePointer?): Int
    fun get_InitErrorCode(plInitErrorCode: COpaquePointer?): Int
    fun get_DeviceIds(pvDeviceIds: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x290eac63u, 0x83ecu, 0x449cu, 0x8417f148df8c682auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x290eac63u, 0x83ecu, 0x449cu, 0x8417f148df8c682auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceProviderImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxDeviceProviderImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxDeviceProviderImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxDeviceProviderImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceProviderImpl).get_FriendlyName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceProviderImpl).get_ImageName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceProviderImpl).get_UniqueName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceProviderImpl).get_TapiProviderName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceProviderImpl).get_MajorVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceProviderImpl).get_MinorVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceProviderImpl).get_MajorBuild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceProviderImpl).get_MinorBuild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceProviderImpl).get_Debug(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceProviderImpl).get_Status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceProviderImpl).get_InitErrorCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceProviderImpl).get_DeviceIds(a0) } },
            ))
        }
    }
}

private fun abiIFaxDeviceProviders_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDeviceProviders_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIFaxDeviceProviders_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFaxDeviceProviders(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(ppUnk: CPointer<*>?): Int = checkHresult(abiIFaxDeviceProviders_7(ptr, ppUnk))
    fun get__NewEnum(ppUnk: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppUnk?.getPointer(this)) }
    fun get_Item(vIndex: CValue<windows.win32.system.variant.VARIANT>, pFaxDeviceProvider: CPointer<*>?): Int = checkHresult(abiIFaxDeviceProviders_8(ptr, vIndex, pFaxDeviceProvider))
    fun get_Item(vIndex: CValue<windows.win32.system.variant.VARIANT>, pFaxDeviceProvider: CValuesRef<*>?): Int = memScoped { get_Item(vIndex, pFaxDeviceProvider?.getPointer(this)) }
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiIFaxDeviceProviders_9(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9fb76f62u, 0x4c7eu, 0x43a5u, 0xb6fd502893f7e13euL)
    }
}

interface IFaxDeviceProvidersImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(ppUnk: COpaquePointer?): Int
    fun get_Count(plCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9fb76f62u, 0x4c7eu, 0x43a5u, 0xb6fd502893f7e13euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9fb76f62u, 0x4c7eu, 0x43a5u, 0xb6fd502893f7e13euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceProvidersImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxDeviceProvidersImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxDeviceProvidersImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxDeviceProvidersImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceProvidersImpl).get__NewEnum(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDeviceProvidersImpl).get_Count(a0) } },
            ))
        }
    }
}

private fun abiIFaxDevices_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDevices_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIFaxDevices_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDevices_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IFaxDevices(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(ppUnk: CPointer<*>?): Int = checkHresult(abiIFaxDevices_7(ptr, ppUnk))
    fun get__NewEnum(ppUnk: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppUnk?.getPointer(this)) }
    fun get_Item(vIndex: CValue<windows.win32.system.variant.VARIANT>, pFaxDevice: CPointer<*>?): Int = checkHresult(abiIFaxDevices_8(ptr, vIndex, pFaxDevice))
    fun get_Item(vIndex: CValue<windows.win32.system.variant.VARIANT>, pFaxDevice: CValuesRef<*>?): Int = memScoped { get_Item(vIndex, pFaxDevice?.getPointer(this)) }
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiIFaxDevices_9(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get_ItemById(lId: Int, ppFaxDevice: CPointer<*>?): Int = checkHresult(abiIFaxDevices_10(ptr, lId, ppFaxDevice))
    fun get_ItemById(lId: Int, ppFaxDevice: CValuesRef<*>?): Int = memScoped { get_ItemById(lId, ppFaxDevice?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e46783eu, 0xf34fu, 0x482eu, 0xa3600416becbbd96uL)
    }
}

interface IFaxDevicesImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(ppUnk: COpaquePointer?): Int
    fun get_Count(plCount: COpaquePointer?): Int
    fun get_ItemById(lId: Int, ppFaxDevice: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e46783eu, 0xf34fu, 0x482eu, 0xa3600416becbbd96uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9e46783eu, 0xf34fu, 0x482eu, 0xa3600416becbbd96uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDevicesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxDevicesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxDevicesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxDevicesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDevicesImpl).get__NewEnum(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDevicesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFaxDevicesImpl).get_ItemById(a0, a1) } },
            ))
        }
    }
}

private fun abiIFaxDocument_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDocument_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDocument_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDocument_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDocument_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDocument_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDocument_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDocument_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDocument_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDocument_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDocument_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDocument_18(self: COpaquePointer?, a0: Double): Int = method(self, 18).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIFaxDocument_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDocument_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDocument_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDocument_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDocument_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDocument_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxDocument_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDocument_26(self: COpaquePointer?, a0: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxDocument_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDocument_28(self: COpaquePointer?, a0: Int): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxDocument_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDocument_30(self: COpaquePointer?, a0: Int): Int = method(self, 30).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxDocument_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDocument_32(self: COpaquePointer?, a0: Short): Int = method(self, 32).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFaxDocument_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDocument_34(self: COpaquePointer?, a0: Int): Int = method(self, 34).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxDocument_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDocument_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDocument_37(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFaxDocument_38(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFaxDocument_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDocument_40(self: COpaquePointer?, a0: Short): Int = method(self, 40).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IFaxDocument(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Body(pbstrBody: CPointer<*>?): Int = checkHresult(abiIFaxDocument_7(ptr, pbstrBody))
    fun get_Body(pbstrBody: CValuesRef<*>?): Int = memScoped { get_Body(pbstrBody?.getPointer(this)) }
    fun put_Body(bstrBody: CPointer<*>?): Int = checkHresult(abiIFaxDocument_8(ptr, bstrBody))
    fun put_Body(bstrBody: CValuesRef<*>?): Int = memScoped { put_Body(bstrBody?.getPointer(this)) }
    fun get_Sender(ppFaxSender: CPointer<*>?): Int = checkHresult(abiIFaxDocument_9(ptr, ppFaxSender))
    fun get_Sender(ppFaxSender: CValuesRef<*>?): Int = memScoped { get_Sender(ppFaxSender?.getPointer(this)) }
    fun get_Recipients(ppFaxRecipients: CPointer<*>?): Int = checkHresult(abiIFaxDocument_10(ptr, ppFaxRecipients))
    fun get_Recipients(ppFaxRecipients: CValuesRef<*>?): Int = memScoped { get_Recipients(ppFaxRecipients?.getPointer(this)) }
    fun get_CoverPage(pbstrCoverPage: CPointer<*>?): Int = checkHresult(abiIFaxDocument_11(ptr, pbstrCoverPage))
    fun get_CoverPage(pbstrCoverPage: CValuesRef<*>?): Int = memScoped { get_CoverPage(pbstrCoverPage?.getPointer(this)) }
    fun put_CoverPage(bstrCoverPage: CPointer<*>?): Int = checkHresult(abiIFaxDocument_12(ptr, bstrCoverPage))
    fun put_CoverPage(bstrCoverPage: CValuesRef<*>?): Int = memScoped { put_CoverPage(bstrCoverPage?.getPointer(this)) }
    fun get_Subject(pbstrSubject: CPointer<*>?): Int = checkHresult(abiIFaxDocument_13(ptr, pbstrSubject))
    fun get_Subject(pbstrSubject: CValuesRef<*>?): Int = memScoped { get_Subject(pbstrSubject?.getPointer(this)) }
    fun put_Subject(bstrSubject: CPointer<*>?): Int = checkHresult(abiIFaxDocument_14(ptr, bstrSubject))
    fun put_Subject(bstrSubject: CValuesRef<*>?): Int = memScoped { put_Subject(bstrSubject?.getPointer(this)) }
    fun get_Note(pbstrNote: CPointer<*>?): Int = checkHresult(abiIFaxDocument_15(ptr, pbstrNote))
    fun get_Note(pbstrNote: CValuesRef<*>?): Int = memScoped { get_Note(pbstrNote?.getPointer(this)) }
    fun put_Note(bstrNote: CPointer<*>?): Int = checkHresult(abiIFaxDocument_16(ptr, bstrNote))
    fun put_Note(bstrNote: CValuesRef<*>?): Int = memScoped { put_Note(bstrNote?.getPointer(this)) }
    fun get_ScheduleTime(pdateScheduleTime: CPointer<*>?): Int = checkHresult(abiIFaxDocument_17(ptr, pdateScheduleTime))
    fun get_ScheduleTime(pdateScheduleTime: CValuesRef<*>?): Int = memScoped { get_ScheduleTime(pdateScheduleTime?.getPointer(this)) }
    fun put_ScheduleTime(dateScheduleTime: Double): Int = checkHresult(abiIFaxDocument_18(ptr, dateScheduleTime))
    fun get_ReceiptAddress(pbstrReceiptAddress: CPointer<*>?): Int = checkHresult(abiIFaxDocument_19(ptr, pbstrReceiptAddress))
    fun get_ReceiptAddress(pbstrReceiptAddress: CValuesRef<*>?): Int = memScoped { get_ReceiptAddress(pbstrReceiptAddress?.getPointer(this)) }
    fun put_ReceiptAddress(bstrReceiptAddress: CPointer<*>?): Int = checkHresult(abiIFaxDocument_20(ptr, bstrReceiptAddress))
    fun put_ReceiptAddress(bstrReceiptAddress: CValuesRef<*>?): Int = memScoped { put_ReceiptAddress(bstrReceiptAddress?.getPointer(this)) }
    fun get_DocumentName(pbstrDocumentName: CPointer<*>?): Int = checkHresult(abiIFaxDocument_21(ptr, pbstrDocumentName))
    fun get_DocumentName(pbstrDocumentName: CValuesRef<*>?): Int = memScoped { get_DocumentName(pbstrDocumentName?.getPointer(this)) }
    fun put_DocumentName(bstrDocumentName: CPointer<*>?): Int = checkHresult(abiIFaxDocument_22(ptr, bstrDocumentName))
    fun put_DocumentName(bstrDocumentName: CValuesRef<*>?): Int = memScoped { put_DocumentName(bstrDocumentName?.getPointer(this)) }
    fun get_CallHandle(plCallHandle: CPointer<*>?): Int = checkHresult(abiIFaxDocument_23(ptr, plCallHandle))
    fun get_CallHandle(plCallHandle: CValuesRef<*>?): Int = memScoped { get_CallHandle(plCallHandle?.getPointer(this)) }
    fun put_CallHandle(lCallHandle: Int): Int = checkHresult(abiIFaxDocument_24(ptr, lCallHandle))
    fun get_CoverPageType(pCoverPageType: CPointer<*>?): Int = checkHresult(abiIFaxDocument_25(ptr, pCoverPageType))
    fun get_CoverPageType(pCoverPageType: CValuesRef<*>?): Int = memScoped { get_CoverPageType(pCoverPageType?.getPointer(this)) }
    fun put_CoverPageType(CoverPageType: Int): Int = checkHresult(abiIFaxDocument_26(ptr, CoverPageType))
    fun get_ScheduleType(pScheduleType: CPointer<*>?): Int = checkHresult(abiIFaxDocument_27(ptr, pScheduleType))
    fun get_ScheduleType(pScheduleType: CValuesRef<*>?): Int = memScoped { get_ScheduleType(pScheduleType?.getPointer(this)) }
    fun put_ScheduleType(ScheduleType: Int): Int = checkHresult(abiIFaxDocument_28(ptr, ScheduleType))
    fun get_ReceiptType(pReceiptType: CPointer<*>?): Int = checkHresult(abiIFaxDocument_29(ptr, pReceiptType))
    fun get_ReceiptType(pReceiptType: CValuesRef<*>?): Int = memScoped { get_ReceiptType(pReceiptType?.getPointer(this)) }
    fun put_ReceiptType(ReceiptType: Int): Int = checkHresult(abiIFaxDocument_30(ptr, ReceiptType))
    fun get_GroupBroadcastReceipts(pbUseGrouping: CPointer<*>?): Int = checkHresult(abiIFaxDocument_31(ptr, pbUseGrouping))
    fun get_GroupBroadcastReceipts(pbUseGrouping: CValuesRef<*>?): Int = memScoped { get_GroupBroadcastReceipts(pbUseGrouping?.getPointer(this)) }
    fun put_GroupBroadcastReceipts(bUseGrouping: Short): Int = checkHresult(abiIFaxDocument_32(ptr, bUseGrouping))
    fun get_Priority(pPriority: CPointer<*>?): Int = checkHresult(abiIFaxDocument_33(ptr, pPriority))
    fun get_Priority(pPriority: CValuesRef<*>?): Int = memScoped { get_Priority(pPriority?.getPointer(this)) }
    fun put_Priority(Priority: Int): Int = checkHresult(abiIFaxDocument_34(ptr, Priority))
    fun get_TapiConnection(ppTapiConnection: CPointer<*>?): Int = checkHresult(abiIFaxDocument_35(ptr, ppTapiConnection))
    fun get_TapiConnection(ppTapiConnection: CValuesRef<*>?): Int = memScoped { get_TapiConnection(ppTapiConnection?.getPointer(this)) }
    fun putref_TapiConnection(pTapiConnection: CPointer<*>?): Int = checkHresult(abiIFaxDocument_36(ptr, pTapiConnection))
    fun putref_TapiConnection(pTapiConnection: CValuesRef<*>?): Int = memScoped { putref_TapiConnection(pTapiConnection?.getPointer(this)) }
    fun Submit(bstrFaxServerName: CPointer<*>?, pvFaxOutgoingJobIDs: CPointer<*>?): Int = checkHresult(abiIFaxDocument_37(ptr, bstrFaxServerName, pvFaxOutgoingJobIDs))
    fun Submit(bstrFaxServerName: CValuesRef<*>?, pvFaxOutgoingJobIDs: CValuesRef<*>?): Int = memScoped { Submit(bstrFaxServerName?.getPointer(this), pvFaxOutgoingJobIDs?.getPointer(this)) }
    fun ConnectedSubmit(pFaxServer: CPointer<*>?, pvFaxOutgoingJobIDs: CPointer<*>?): Int = checkHresult(abiIFaxDocument_38(ptr, pFaxServer, pvFaxOutgoingJobIDs))
    fun ConnectedSubmit(pFaxServer: CValuesRef<*>?, pvFaxOutgoingJobIDs: CValuesRef<*>?): Int = memScoped { ConnectedSubmit(pFaxServer?.getPointer(this), pvFaxOutgoingJobIDs?.getPointer(this)) }
    fun get_AttachFaxToReceipt(pbAttachFax: CPointer<*>?): Int = checkHresult(abiIFaxDocument_39(ptr, pbAttachFax))
    fun get_AttachFaxToReceipt(pbAttachFax: CValuesRef<*>?): Int = memScoped { get_AttachFaxToReceipt(pbAttachFax?.getPointer(this)) }
    fun put_AttachFaxToReceipt(bAttachFax: Short): Int = checkHresult(abiIFaxDocument_40(ptr, bAttachFax))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb207a246u, 0x9e3u, 0x4a4eu, 0xa7dcfea31d29458fuL)
    }
}

interface IFaxDocumentImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Body(pbstrBody: COpaquePointer?): Int
    fun put_Body(bstrBody: COpaquePointer?): Int
    fun get_Sender(ppFaxSender: COpaquePointer?): Int
    fun get_Recipients(ppFaxRecipients: COpaquePointer?): Int
    fun get_CoverPage(pbstrCoverPage: COpaquePointer?): Int
    fun put_CoverPage(bstrCoverPage: COpaquePointer?): Int
    fun get_Subject(pbstrSubject: COpaquePointer?): Int
    fun put_Subject(bstrSubject: COpaquePointer?): Int
    fun get_Note(pbstrNote: COpaquePointer?): Int
    fun put_Note(bstrNote: COpaquePointer?): Int
    fun get_ScheduleTime(pdateScheduleTime: COpaquePointer?): Int
    fun put_ScheduleTime(dateScheduleTime: Double): Int
    fun get_ReceiptAddress(pbstrReceiptAddress: COpaquePointer?): Int
    fun put_ReceiptAddress(bstrReceiptAddress: COpaquePointer?): Int
    fun get_DocumentName(pbstrDocumentName: COpaquePointer?): Int
    fun put_DocumentName(bstrDocumentName: COpaquePointer?): Int
    fun get_CallHandle(plCallHandle: COpaquePointer?): Int
    fun put_CallHandle(lCallHandle: Int): Int
    fun get_CoverPageType(pCoverPageType: COpaquePointer?): Int
    fun put_CoverPageType(CoverPageType: Int): Int
    fun get_ScheduleType(pScheduleType: COpaquePointer?): Int
    fun put_ScheduleType(ScheduleType: Int): Int
    fun get_ReceiptType(pReceiptType: COpaquePointer?): Int
    fun put_ReceiptType(ReceiptType: Int): Int
    fun get_GroupBroadcastReceipts(pbUseGrouping: COpaquePointer?): Int
    fun put_GroupBroadcastReceipts(bUseGrouping: Short): Int
    fun get_Priority(pPriority: COpaquePointer?): Int
    fun put_Priority(Priority: Int): Int
    fun get_TapiConnection(ppTapiConnection: COpaquePointer?): Int
    fun putref_TapiConnection(pTapiConnection: COpaquePointer?): Int
    fun Submit(bstrFaxServerName: COpaquePointer?, pvFaxOutgoingJobIDs: COpaquePointer?): Int
    fun ConnectedSubmit(pFaxServer: COpaquePointer?, pvFaxOutgoingJobIDs: COpaquePointer?): Int
    fun get_AttachFaxToReceipt(pbAttachFax: COpaquePointer?): Int
    fun put_AttachFaxToReceipt(bAttachFax: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb207a246u, 0x9e3u, 0x4a4eu, 0xa7dcfea31d29458fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb207a246u, 0x9e3u, 0x4a4eu, 0xa7dcfea31d29458fuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocumentImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxDocumentImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxDocumentImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxDocumentImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocumentImpl).get_Body(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocumentImpl).put_Body(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocumentImpl).get_Sender(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocumentImpl).get_Recipients(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocumentImpl).get_CoverPage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocumentImpl).put_CoverPage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocumentImpl).get_Subject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocumentImpl).put_Subject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocumentImpl).get_Note(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocumentImpl).put_Note(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocumentImpl).get_ScheduleTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IFaxDocumentImpl).put_ScheduleTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocumentImpl).get_ReceiptAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocumentImpl).put_ReceiptAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocumentImpl).get_DocumentName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocumentImpl).put_DocumentName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocumentImpl).get_CallHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxDocumentImpl).put_CallHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocumentImpl).get_CoverPageType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxDocumentImpl).put_CoverPageType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocumentImpl).get_ScheduleType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxDocumentImpl).put_ScheduleType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocumentImpl).get_ReceiptType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxDocumentImpl).put_ReceiptType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocumentImpl).get_GroupBroadcastReceipts(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFaxDocumentImpl).put_GroupBroadcastReceipts(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocumentImpl).get_Priority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxDocumentImpl).put_Priority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocumentImpl).get_TapiConnection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocumentImpl).putref_TapiConnection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFaxDocumentImpl).Submit(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFaxDocumentImpl).ConnectedSubmit(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocumentImpl).get_AttachFaxToReceipt(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFaxDocumentImpl).put_AttachFaxToReceipt(a0) } },
            ))
        }
    }
}

private fun abiIFaxDocument2_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDocument2_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxDocument2_43(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIFaxDocument2_44(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIFaxDocument2_45(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IFaxDocument2(ptr: COpaquePointer) : IFaxDocument(ptr) {
    fun get_SubmissionId(pbstrSubmissionId: CPointer<*>?): Int = checkHresult(abiIFaxDocument2_41(ptr, pbstrSubmissionId))
    fun get_SubmissionId(pbstrSubmissionId: CValuesRef<*>?): Int = memScoped { get_SubmissionId(pbstrSubmissionId?.getPointer(this)) }
    fun get_Bodies(pvBodies: CPointer<*>?): Int = checkHresult(abiIFaxDocument2_42(ptr, pvBodies))
    fun get_Bodies(pvBodies: CValuesRef<*>?): Int = memScoped { get_Bodies(pvBodies?.getPointer(this)) }
    fun put_Bodies(vBodies: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIFaxDocument2_43(ptr, vBodies))
    fun Submit2(bstrFaxServerName: CPointer<*>?, pvFaxOutgoingJobIDs: CPointer<*>?, plErrorBodyFile: CPointer<*>?): Int = checkHresult(abiIFaxDocument2_44(ptr, bstrFaxServerName, pvFaxOutgoingJobIDs, plErrorBodyFile))
    fun Submit2(bstrFaxServerName: CValuesRef<*>?, pvFaxOutgoingJobIDs: CValuesRef<*>?, plErrorBodyFile: CValuesRef<*>?): Int = memScoped { Submit2(bstrFaxServerName?.getPointer(this), pvFaxOutgoingJobIDs?.getPointer(this), plErrorBodyFile?.getPointer(this)) }
    fun ConnectedSubmit2(pFaxServer: CPointer<*>?, pvFaxOutgoingJobIDs: CPointer<*>?, plErrorBodyFile: CPointer<*>?): Int = checkHresult(abiIFaxDocument2_45(ptr, pFaxServer, pvFaxOutgoingJobIDs, plErrorBodyFile))
    fun ConnectedSubmit2(pFaxServer: CValuesRef<*>?, pvFaxOutgoingJobIDs: CValuesRef<*>?, plErrorBodyFile: CValuesRef<*>?): Int = memScoped { ConnectedSubmit2(pFaxServer?.getPointer(this), pvFaxOutgoingJobIDs?.getPointer(this), plErrorBodyFile?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe1347661u, 0xf9efu, 0x4d6du, 0xb4a5c0a068b65cffuL)
    }
}

interface IFaxDocument2Impl : IFaxDocumentImpl {
    fun get_SubmissionId(pbstrSubmissionId: COpaquePointer?): Int
    fun get_Bodies(pvBodies: COpaquePointer?): Int
    fun Submit2(bstrFaxServerName: COpaquePointer?, pvFaxOutgoingJobIDs: COpaquePointer?, plErrorBodyFile: COpaquePointer?): Int
    fun ConnectedSubmit2(pFaxServer: COpaquePointer?, pvFaxOutgoingJobIDs: COpaquePointer?, plErrorBodyFile: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe1347661u, 0xf9efu, 0x4d6du, 0xb4a5c0a068b65cffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe1347661u, 0xf9efu, 0x4d6du, 0xb4a5c0a068b65cffuL), guidOf(0xb207a246u, 0x9e3u, 0x4a4eu, 0xa7dcfea31d29458fuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).get_Body(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).put_Body(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).get_Sender(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).get_Recipients(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).get_CoverPage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).put_CoverPage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).get_Subject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).put_Subject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).get_Note(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).put_Note(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).get_ScheduleTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IFaxDocument2Impl).put_ScheduleTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).get_ReceiptAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).put_ReceiptAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).get_DocumentName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).put_DocumentName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).get_CallHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxDocument2Impl).put_CallHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).get_CoverPageType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxDocument2Impl).put_CoverPageType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).get_ScheduleType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxDocument2Impl).put_ScheduleType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).get_ReceiptType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxDocument2Impl).put_ReceiptType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).get_GroupBroadcastReceipts(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFaxDocument2Impl).put_GroupBroadcastReceipts(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).get_Priority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxDocument2Impl).put_Priority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).get_TapiConnection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).putref_TapiConnection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).Submit(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).ConnectedSubmit(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).get_AttachFaxToReceipt(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFaxDocument2Impl).put_AttachFaxToReceipt(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).get_SubmissionId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).get_Bodies(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).Submit2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IFaxDocument2Impl).ConnectedSubmit2(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIFaxEventLogging_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxEventLogging_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxEventLogging_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxEventLogging_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxEventLogging_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxEventLogging_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxEventLogging_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxEventLogging_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxEventLogging_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxEventLogging_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IFaxEventLogging(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_InitEventsLevel(pInitEventLevel: CPointer<*>?): Int = checkHresult(abiIFaxEventLogging_7(ptr, pInitEventLevel))
    fun get_InitEventsLevel(pInitEventLevel: CValuesRef<*>?): Int = memScoped { get_InitEventsLevel(pInitEventLevel?.getPointer(this)) }
    fun put_InitEventsLevel(InitEventLevel: Int): Int = checkHresult(abiIFaxEventLogging_8(ptr, InitEventLevel))
    fun get_InboundEventsLevel(pInboundEventLevel: CPointer<*>?): Int = checkHresult(abiIFaxEventLogging_9(ptr, pInboundEventLevel))
    fun get_InboundEventsLevel(pInboundEventLevel: CValuesRef<*>?): Int = memScoped { get_InboundEventsLevel(pInboundEventLevel?.getPointer(this)) }
    fun put_InboundEventsLevel(InboundEventLevel: Int): Int = checkHresult(abiIFaxEventLogging_10(ptr, InboundEventLevel))
    fun get_OutboundEventsLevel(pOutboundEventLevel: CPointer<*>?): Int = checkHresult(abiIFaxEventLogging_11(ptr, pOutboundEventLevel))
    fun get_OutboundEventsLevel(pOutboundEventLevel: CValuesRef<*>?): Int = memScoped { get_OutboundEventsLevel(pOutboundEventLevel?.getPointer(this)) }
    fun put_OutboundEventsLevel(OutboundEventLevel: Int): Int = checkHresult(abiIFaxEventLogging_12(ptr, OutboundEventLevel))
    fun get_GeneralEventsLevel(pGeneralEventLevel: CPointer<*>?): Int = checkHresult(abiIFaxEventLogging_13(ptr, pGeneralEventLevel))
    fun get_GeneralEventsLevel(pGeneralEventLevel: CValuesRef<*>?): Int = memScoped { get_GeneralEventsLevel(pGeneralEventLevel?.getPointer(this)) }
    fun put_GeneralEventsLevel(GeneralEventLevel: Int): Int = checkHresult(abiIFaxEventLogging_14(ptr, GeneralEventLevel))
    fun Refresh(): Int = checkHresult(abiIFaxEventLogging_15(ptr))
    fun Save(): Int = checkHresult(abiIFaxEventLogging_16(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x880d965u, 0x20e8u, 0x42e4u, 0x8e17944f192caad4uL)
    }
}

interface IFaxEventLoggingImpl : windows.win32.system.com.IDispatchImpl {
    fun get_InitEventsLevel(pInitEventLevel: COpaquePointer?): Int
    fun put_InitEventsLevel(InitEventLevel: Int): Int
    fun get_InboundEventsLevel(pInboundEventLevel: COpaquePointer?): Int
    fun put_InboundEventsLevel(InboundEventLevel: Int): Int
    fun get_OutboundEventsLevel(pOutboundEventLevel: COpaquePointer?): Int
    fun put_OutboundEventsLevel(OutboundEventLevel: Int): Int
    fun get_GeneralEventsLevel(pGeneralEventLevel: COpaquePointer?): Int
    fun put_GeneralEventsLevel(GeneralEventLevel: Int): Int
    fun Refresh(): Int
    fun Save(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x880d965u, 0x20e8u, 0x42e4u, 0x8e17944f192caad4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x880d965u, 0x20e8u, 0x42e4u, 0x8e17944f192caad4uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxEventLoggingImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxEventLoggingImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxEventLoggingImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxEventLoggingImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxEventLoggingImpl).get_InitEventsLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxEventLoggingImpl).put_InitEventsLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxEventLoggingImpl).get_InboundEventsLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxEventLoggingImpl).put_InboundEventsLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxEventLoggingImpl).get_OutboundEventsLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxEventLoggingImpl).put_OutboundEventsLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxEventLoggingImpl).get_GeneralEventsLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxEventLoggingImpl).put_GeneralEventsLevel(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxEventLoggingImpl).Refresh() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxEventLoggingImpl).Save() } },
            ))
        }
    }
}

private fun abiIFaxFolders_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxFolders_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxFolders_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxFolders_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFaxFolders(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_OutgoingQueue(pFaxOutgoingQueue: CPointer<*>?): Int = checkHresult(abiIFaxFolders_7(ptr, pFaxOutgoingQueue))
    fun get_OutgoingQueue(pFaxOutgoingQueue: CValuesRef<*>?): Int = memScoped { get_OutgoingQueue(pFaxOutgoingQueue?.getPointer(this)) }
    fun get_IncomingQueue(pFaxIncomingQueue: CPointer<*>?): Int = checkHresult(abiIFaxFolders_8(ptr, pFaxIncomingQueue))
    fun get_IncomingQueue(pFaxIncomingQueue: CValuesRef<*>?): Int = memScoped { get_IncomingQueue(pFaxIncomingQueue?.getPointer(this)) }
    fun get_IncomingArchive(pFaxIncomingArchive: CPointer<*>?): Int = checkHresult(abiIFaxFolders_9(ptr, pFaxIncomingArchive))
    fun get_IncomingArchive(pFaxIncomingArchive: CValuesRef<*>?): Int = memScoped { get_IncomingArchive(pFaxIncomingArchive?.getPointer(this)) }
    fun get_OutgoingArchive(pFaxOutgoingArchive: CPointer<*>?): Int = checkHresult(abiIFaxFolders_10(ptr, pFaxOutgoingArchive))
    fun get_OutgoingArchive(pFaxOutgoingArchive: CValuesRef<*>?): Int = memScoped { get_OutgoingArchive(pFaxOutgoingArchive?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdce3b2a8u, 0xa7abu, 0x42bcu, 0x9d0a3149457261a0uL)
    }
}

interface IFaxFoldersImpl : windows.win32.system.com.IDispatchImpl {
    fun get_OutgoingQueue(pFaxOutgoingQueue: COpaquePointer?): Int
    fun get_IncomingQueue(pFaxIncomingQueue: COpaquePointer?): Int
    fun get_IncomingArchive(pFaxIncomingArchive: COpaquePointer?): Int
    fun get_OutgoingArchive(pFaxOutgoingArchive: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdce3b2a8u, 0xa7abu, 0x42bcu, 0x9d0a3149457261a0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdce3b2a8u, 0xa7abu, 0x42bcu, 0x9d0a3149457261a0uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxFoldersImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxFoldersImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxFoldersImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxFoldersImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxFoldersImpl).get_OutgoingQueue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxFoldersImpl).get_IncomingQueue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxFoldersImpl).get_IncomingArchive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxFoldersImpl).get_OutgoingArchive(a0) } },
            ))
        }
    }
}

private fun abiIFaxInboundRouting_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxInboundRouting_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFaxInboundRouting(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetExtensions(pFaxInboundRoutingExtensions: CPointer<*>?): Int = checkHresult(abiIFaxInboundRouting_7(ptr, pFaxInboundRoutingExtensions))
    fun GetExtensions(pFaxInboundRoutingExtensions: CValuesRef<*>?): Int = memScoped { GetExtensions(pFaxInboundRoutingExtensions?.getPointer(this)) }
    fun GetMethods(pFaxInboundRoutingMethods: CPointer<*>?): Int = checkHresult(abiIFaxInboundRouting_8(ptr, pFaxInboundRoutingMethods))
    fun GetMethods(pFaxInboundRoutingMethods: CValuesRef<*>?): Int = memScoped { GetMethods(pFaxInboundRoutingMethods?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8148c20fu, 0x9d52u, 0x45b1u, 0xbf9638fc12713527uL)
    }
}

interface IFaxInboundRoutingImpl : windows.win32.system.com.IDispatchImpl {
    fun GetExtensions(pFaxInboundRoutingExtensions: COpaquePointer?): Int
    fun GetMethods(pFaxInboundRoutingMethods: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8148c20fu, 0x9d52u, 0x45b1u, 0xbf9638fc12713527uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8148c20fu, 0x9d52u, 0x45b1u, 0xbf9638fc12713527uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingImpl).GetExtensions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingImpl).GetMethods(a0) } },
            ))
        }
    }
}

private fun abiIFaxInboundRoutingExtension_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxInboundRoutingExtension_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxInboundRoutingExtension_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxInboundRoutingExtension_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxInboundRoutingExtension_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxInboundRoutingExtension_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxInboundRoutingExtension_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxInboundRoutingExtension_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxInboundRoutingExtension_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxInboundRoutingExtension_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxInboundRoutingExtension_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFaxInboundRoutingExtension(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_FriendlyName(pbstrFriendlyName: CPointer<*>?): Int = checkHresult(abiIFaxInboundRoutingExtension_7(ptr, pbstrFriendlyName))
    fun get_FriendlyName(pbstrFriendlyName: CValuesRef<*>?): Int = memScoped { get_FriendlyName(pbstrFriendlyName?.getPointer(this)) }
    fun get_ImageName(pbstrImageName: CPointer<*>?): Int = checkHresult(abiIFaxInboundRoutingExtension_8(ptr, pbstrImageName))
    fun get_ImageName(pbstrImageName: CValuesRef<*>?): Int = memScoped { get_ImageName(pbstrImageName?.getPointer(this)) }
    fun get_UniqueName(pbstrUniqueName: CPointer<*>?): Int = checkHresult(abiIFaxInboundRoutingExtension_9(ptr, pbstrUniqueName))
    fun get_UniqueName(pbstrUniqueName: CValuesRef<*>?): Int = memScoped { get_UniqueName(pbstrUniqueName?.getPointer(this)) }
    fun get_MajorVersion(plMajorVersion: CPointer<*>?): Int = checkHresult(abiIFaxInboundRoutingExtension_10(ptr, plMajorVersion))
    fun get_MajorVersion(plMajorVersion: CValuesRef<*>?): Int = memScoped { get_MajorVersion(plMajorVersion?.getPointer(this)) }
    fun get_MinorVersion(plMinorVersion: CPointer<*>?): Int = checkHresult(abiIFaxInboundRoutingExtension_11(ptr, plMinorVersion))
    fun get_MinorVersion(plMinorVersion: CValuesRef<*>?): Int = memScoped { get_MinorVersion(plMinorVersion?.getPointer(this)) }
    fun get_MajorBuild(plMajorBuild: CPointer<*>?): Int = checkHresult(abiIFaxInboundRoutingExtension_12(ptr, plMajorBuild))
    fun get_MajorBuild(plMajorBuild: CValuesRef<*>?): Int = memScoped { get_MajorBuild(plMajorBuild?.getPointer(this)) }
    fun get_MinorBuild(plMinorBuild: CPointer<*>?): Int = checkHresult(abiIFaxInboundRoutingExtension_13(ptr, plMinorBuild))
    fun get_MinorBuild(plMinorBuild: CValuesRef<*>?): Int = memScoped { get_MinorBuild(plMinorBuild?.getPointer(this)) }
    fun get_Debug(pbDebug: CPointer<*>?): Int = checkHresult(abiIFaxInboundRoutingExtension_14(ptr, pbDebug))
    fun get_Debug(pbDebug: CValuesRef<*>?): Int = memScoped { get_Debug(pbDebug?.getPointer(this)) }
    fun get_Status(pStatus: CPointer<*>?): Int = checkHresult(abiIFaxInboundRoutingExtension_15(ptr, pStatus))
    fun get_Status(pStatus: CValuesRef<*>?): Int = memScoped { get_Status(pStatus?.getPointer(this)) }
    fun get_InitErrorCode(plInitErrorCode: CPointer<*>?): Int = checkHresult(abiIFaxInboundRoutingExtension_16(ptr, plInitErrorCode))
    fun get_InitErrorCode(plInitErrorCode: CValuesRef<*>?): Int = memScoped { get_InitErrorCode(plInitErrorCode?.getPointer(this)) }
    fun get_Methods(pvMethods: CPointer<*>?): Int = checkHresult(abiIFaxInboundRoutingExtension_17(ptr, pvMethods))
    fun get_Methods(pvMethods: CValuesRef<*>?): Int = memScoped { get_Methods(pvMethods?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x885b5e08u, 0xc26cu, 0x4ef9u, 0xaf8351580a750be1uL)
    }
}

interface IFaxInboundRoutingExtensionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_FriendlyName(pbstrFriendlyName: COpaquePointer?): Int
    fun get_ImageName(pbstrImageName: COpaquePointer?): Int
    fun get_UniqueName(pbstrUniqueName: COpaquePointer?): Int
    fun get_MajorVersion(plMajorVersion: COpaquePointer?): Int
    fun get_MinorVersion(plMinorVersion: COpaquePointer?): Int
    fun get_MajorBuild(plMajorBuild: COpaquePointer?): Int
    fun get_MinorBuild(plMinorBuild: COpaquePointer?): Int
    fun get_Debug(pbDebug: COpaquePointer?): Int
    fun get_Status(pStatus: COpaquePointer?): Int
    fun get_InitErrorCode(plInitErrorCode: COpaquePointer?): Int
    fun get_Methods(pvMethods: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x885b5e08u, 0xc26cu, 0x4ef9u, 0xaf8351580a750be1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x885b5e08u, 0xc26cu, 0x4ef9u, 0xaf8351580a750be1uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingExtensionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingExtensionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingExtensionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingExtensionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingExtensionImpl).get_FriendlyName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingExtensionImpl).get_ImageName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingExtensionImpl).get_UniqueName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingExtensionImpl).get_MajorVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingExtensionImpl).get_MinorVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingExtensionImpl).get_MajorBuild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingExtensionImpl).get_MinorBuild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingExtensionImpl).get_Debug(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingExtensionImpl).get_Status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingExtensionImpl).get_InitErrorCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingExtensionImpl).get_Methods(a0) } },
            ))
        }
    }
}

private fun abiIFaxInboundRoutingExtensions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxInboundRoutingExtensions_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIFaxInboundRoutingExtensions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFaxInboundRoutingExtensions(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(ppUnk: CPointer<*>?): Int = checkHresult(abiIFaxInboundRoutingExtensions_7(ptr, ppUnk))
    fun get__NewEnum(ppUnk: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppUnk?.getPointer(this)) }
    fun get_Item(vIndex: CValue<windows.win32.system.variant.VARIANT>, pFaxInboundRoutingExtension: CPointer<*>?): Int = checkHresult(abiIFaxInboundRoutingExtensions_8(ptr, vIndex, pFaxInboundRoutingExtension))
    fun get_Item(vIndex: CValue<windows.win32.system.variant.VARIANT>, pFaxInboundRoutingExtension: CValuesRef<*>?): Int = memScoped { get_Item(vIndex, pFaxInboundRoutingExtension?.getPointer(this)) }
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiIFaxInboundRoutingExtensions_9(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f6c9673u, 0x7b26u, 0x42deu, 0x8eb0915dcd2a4f4cuL)
    }
}

interface IFaxInboundRoutingExtensionsImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(ppUnk: COpaquePointer?): Int
    fun get_Count(plCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f6c9673u, 0x7b26u, 0x42deu, 0x8eb0915dcd2a4f4cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2f6c9673u, 0x7b26u, 0x42deu, 0x8eb0915dcd2a4f4cuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingExtensionsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingExtensionsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingExtensionsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingExtensionsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingExtensionsImpl).get__NewEnum(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingExtensionsImpl).get_Count(a0) } },
            ))
        }
    }
}

private fun abiIFaxInboundRoutingMethod_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxInboundRoutingMethod_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxInboundRoutingMethod_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxInboundRoutingMethod_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxInboundRoutingMethod_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxInboundRoutingMethod_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxInboundRoutingMethod_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxInboundRoutingMethod_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxInboundRoutingMethod_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IFaxInboundRoutingMethod(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(pbstrName: CPointer<*>?): Int = checkHresult(abiIFaxInboundRoutingMethod_7(ptr, pbstrName))
    fun get_Name(pbstrName: CValuesRef<*>?): Int = memScoped { get_Name(pbstrName?.getPointer(this)) }
    fun get_GUID(pbstrGUID: CPointer<*>?): Int = checkHresult(abiIFaxInboundRoutingMethod_8(ptr, pbstrGUID))
    fun get_GUID(pbstrGUID: CValuesRef<*>?): Int = memScoped { get_GUID(pbstrGUID?.getPointer(this)) }
    fun get_FunctionName(pbstrFunctionName: CPointer<*>?): Int = checkHresult(abiIFaxInboundRoutingMethod_9(ptr, pbstrFunctionName))
    fun get_FunctionName(pbstrFunctionName: CValuesRef<*>?): Int = memScoped { get_FunctionName(pbstrFunctionName?.getPointer(this)) }
    fun get_ExtensionFriendlyName(pbstrExtensionFriendlyName: CPointer<*>?): Int = checkHresult(abiIFaxInboundRoutingMethod_10(ptr, pbstrExtensionFriendlyName))
    fun get_ExtensionFriendlyName(pbstrExtensionFriendlyName: CValuesRef<*>?): Int = memScoped { get_ExtensionFriendlyName(pbstrExtensionFriendlyName?.getPointer(this)) }
    fun get_ExtensionImageName(pbstrExtensionImageName: CPointer<*>?): Int = checkHresult(abiIFaxInboundRoutingMethod_11(ptr, pbstrExtensionImageName))
    fun get_ExtensionImageName(pbstrExtensionImageName: CValuesRef<*>?): Int = memScoped { get_ExtensionImageName(pbstrExtensionImageName?.getPointer(this)) }
    fun get_Priority(plPriority: CPointer<*>?): Int = checkHresult(abiIFaxInboundRoutingMethod_12(ptr, plPriority))
    fun get_Priority(plPriority: CValuesRef<*>?): Int = memScoped { get_Priority(plPriority?.getPointer(this)) }
    fun put_Priority(lPriority: Int): Int = checkHresult(abiIFaxInboundRoutingMethod_13(ptr, lPriority))
    fun Refresh(): Int = checkHresult(abiIFaxInboundRoutingMethod_14(ptr))
    fun Save(): Int = checkHresult(abiIFaxInboundRoutingMethod_15(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x45700061u, 0xad9du, 0x4776u, 0xa8c464065492cf4buL)
    }
}

interface IFaxInboundRoutingMethodImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(pbstrName: COpaquePointer?): Int
    fun get_GUID(pbstrGUID: COpaquePointer?): Int
    fun get_FunctionName(pbstrFunctionName: COpaquePointer?): Int
    fun get_ExtensionFriendlyName(pbstrExtensionFriendlyName: COpaquePointer?): Int
    fun get_ExtensionImageName(pbstrExtensionImageName: COpaquePointer?): Int
    fun get_Priority(plPriority: COpaquePointer?): Int
    fun put_Priority(lPriority: Int): Int
    fun Refresh(): Int
    fun Save(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x45700061u, 0xad9du, 0x4776u, 0xa8c464065492cf4buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x45700061u, 0xad9du, 0x4776u, 0xa8c464065492cf4buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingMethodImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingMethodImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingMethodImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingMethodImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingMethodImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingMethodImpl).get_GUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingMethodImpl).get_FunctionName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingMethodImpl).get_ExtensionFriendlyName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingMethodImpl).get_ExtensionImageName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingMethodImpl).get_Priority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxInboundRoutingMethodImpl).put_Priority(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingMethodImpl).Refresh() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingMethodImpl).Save() } },
            ))
        }
    }
}

private fun abiIFaxInboundRoutingMethods_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxInboundRoutingMethods_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIFaxInboundRoutingMethods_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFaxInboundRoutingMethods(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(ppUnk: CPointer<*>?): Int = checkHresult(abiIFaxInboundRoutingMethods_7(ptr, ppUnk))
    fun get__NewEnum(ppUnk: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppUnk?.getPointer(this)) }
    fun get_Item(vIndex: CValue<windows.win32.system.variant.VARIANT>, pFaxInboundRoutingMethod: CPointer<*>?): Int = checkHresult(abiIFaxInboundRoutingMethods_8(ptr, vIndex, pFaxInboundRoutingMethod))
    fun get_Item(vIndex: CValue<windows.win32.system.variant.VARIANT>, pFaxInboundRoutingMethod: CValuesRef<*>?): Int = memScoped { get_Item(vIndex, pFaxInboundRoutingMethod?.getPointer(this)) }
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiIFaxInboundRoutingMethods_9(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x783fca10u, 0x8908u, 0x4473u, 0x9d69f67fbea0c6b9uL)
    }
}

interface IFaxInboundRoutingMethodsImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(ppUnk: COpaquePointer?): Int
    fun get_Count(plCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x783fca10u, 0x8908u, 0x4473u, 0x9d69f67fbea0c6b9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x783fca10u, 0x8908u, 0x4473u, 0x9d69f67fbea0c6b9uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingMethodsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingMethodsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingMethodsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingMethodsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingMethodsImpl).get__NewEnum(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxInboundRoutingMethodsImpl).get_Count(a0) } },
            ))
        }
    }
}

private fun abiIFaxIncomingArchive_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingArchive_8(self: COpaquePointer?, a0: Short): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFaxIncomingArchive_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingArchive_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingArchive_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingArchive_12(self: COpaquePointer?, a0: Short): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFaxIncomingArchive_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingArchive_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxIncomingArchive_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingArchive_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxIncomingArchive_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingArchive_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxIncomingArchive_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingArchive_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingArchive_21(self: COpaquePointer?): Int = method(self, 21).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxIncomingArchive_22(self: COpaquePointer?): Int = method(self, 22).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxIncomingArchive_23(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFaxIncomingArchive_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IFaxIncomingArchive(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_UseArchive(pbUseArchive: CPointer<*>?): Int = checkHresult(abiIFaxIncomingArchive_7(ptr, pbUseArchive))
    fun get_UseArchive(pbUseArchive: CValuesRef<*>?): Int = memScoped { get_UseArchive(pbUseArchive?.getPointer(this)) }
    fun put_UseArchive(bUseArchive: Short): Int = checkHresult(abiIFaxIncomingArchive_8(ptr, bUseArchive))
    fun get_ArchiveFolder(pbstrArchiveFolder: CPointer<*>?): Int = checkHresult(abiIFaxIncomingArchive_9(ptr, pbstrArchiveFolder))
    fun get_ArchiveFolder(pbstrArchiveFolder: CValuesRef<*>?): Int = memScoped { get_ArchiveFolder(pbstrArchiveFolder?.getPointer(this)) }
    fun put_ArchiveFolder(bstrArchiveFolder: CPointer<*>?): Int = checkHresult(abiIFaxIncomingArchive_10(ptr, bstrArchiveFolder))
    fun put_ArchiveFolder(bstrArchiveFolder: CValuesRef<*>?): Int = memScoped { put_ArchiveFolder(bstrArchiveFolder?.getPointer(this)) }
    fun get_SizeQuotaWarning(pbSizeQuotaWarning: CPointer<*>?): Int = checkHresult(abiIFaxIncomingArchive_11(ptr, pbSizeQuotaWarning))
    fun get_SizeQuotaWarning(pbSizeQuotaWarning: CValuesRef<*>?): Int = memScoped { get_SizeQuotaWarning(pbSizeQuotaWarning?.getPointer(this)) }
    fun put_SizeQuotaWarning(bSizeQuotaWarning: Short): Int = checkHresult(abiIFaxIncomingArchive_12(ptr, bSizeQuotaWarning))
    fun get_HighQuotaWaterMark(plHighQuotaWaterMark: CPointer<*>?): Int = checkHresult(abiIFaxIncomingArchive_13(ptr, plHighQuotaWaterMark))
    fun get_HighQuotaWaterMark(plHighQuotaWaterMark: CValuesRef<*>?): Int = memScoped { get_HighQuotaWaterMark(plHighQuotaWaterMark?.getPointer(this)) }
    fun put_HighQuotaWaterMark(lHighQuotaWaterMark: Int): Int = checkHresult(abiIFaxIncomingArchive_14(ptr, lHighQuotaWaterMark))
    fun get_LowQuotaWaterMark(plLowQuotaWaterMark: CPointer<*>?): Int = checkHresult(abiIFaxIncomingArchive_15(ptr, plLowQuotaWaterMark))
    fun get_LowQuotaWaterMark(plLowQuotaWaterMark: CValuesRef<*>?): Int = memScoped { get_LowQuotaWaterMark(plLowQuotaWaterMark?.getPointer(this)) }
    fun put_LowQuotaWaterMark(lLowQuotaWaterMark: Int): Int = checkHresult(abiIFaxIncomingArchive_16(ptr, lLowQuotaWaterMark))
    fun get_AgeLimit(plAgeLimit: CPointer<*>?): Int = checkHresult(abiIFaxIncomingArchive_17(ptr, plAgeLimit))
    fun get_AgeLimit(plAgeLimit: CValuesRef<*>?): Int = memScoped { get_AgeLimit(plAgeLimit?.getPointer(this)) }
    fun put_AgeLimit(lAgeLimit: Int): Int = checkHresult(abiIFaxIncomingArchive_18(ptr, lAgeLimit))
    fun get_SizeLow(plSizeLow: CPointer<*>?): Int = checkHresult(abiIFaxIncomingArchive_19(ptr, plSizeLow))
    fun get_SizeLow(plSizeLow: CValuesRef<*>?): Int = memScoped { get_SizeLow(plSizeLow?.getPointer(this)) }
    fun get_SizeHigh(plSizeHigh: CPointer<*>?): Int = checkHresult(abiIFaxIncomingArchive_20(ptr, plSizeHigh))
    fun get_SizeHigh(plSizeHigh: CValuesRef<*>?): Int = memScoped { get_SizeHigh(plSizeHigh?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiIFaxIncomingArchive_21(ptr))
    fun Save(): Int = checkHresult(abiIFaxIncomingArchive_22(ptr))
    fun GetMessages(lPrefetchSize: Int, pFaxIncomingMessageIterator: CPointer<*>?): Int = checkHresult(abiIFaxIncomingArchive_23(ptr, lPrefetchSize, pFaxIncomingMessageIterator))
    fun GetMessages(lPrefetchSize: Int, pFaxIncomingMessageIterator: CValuesRef<*>?): Int = memScoped { GetMessages(lPrefetchSize, pFaxIncomingMessageIterator?.getPointer(this)) }
    fun GetMessage(bstrMessageId: CPointer<*>?, pFaxIncomingMessage: CPointer<*>?): Int = checkHresult(abiIFaxIncomingArchive_24(ptr, bstrMessageId, pFaxIncomingMessage))
    fun GetMessage(bstrMessageId: CValuesRef<*>?, pFaxIncomingMessage: CValuesRef<*>?): Int = memScoped { GetMessage(bstrMessageId?.getPointer(this), pFaxIncomingMessage?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76062cc7u, 0xf714u, 0x4fbdu, 0xaa06ed6e4a4b70f3uL)
    }
}

interface IFaxIncomingArchiveImpl : windows.win32.system.com.IDispatchImpl {
    fun get_UseArchive(pbUseArchive: COpaquePointer?): Int
    fun put_UseArchive(bUseArchive: Short): Int
    fun get_ArchiveFolder(pbstrArchiveFolder: COpaquePointer?): Int
    fun put_ArchiveFolder(bstrArchiveFolder: COpaquePointer?): Int
    fun get_SizeQuotaWarning(pbSizeQuotaWarning: COpaquePointer?): Int
    fun put_SizeQuotaWarning(bSizeQuotaWarning: Short): Int
    fun get_HighQuotaWaterMark(plHighQuotaWaterMark: COpaquePointer?): Int
    fun put_HighQuotaWaterMark(lHighQuotaWaterMark: Int): Int
    fun get_LowQuotaWaterMark(plLowQuotaWaterMark: COpaquePointer?): Int
    fun put_LowQuotaWaterMark(lLowQuotaWaterMark: Int): Int
    fun get_AgeLimit(plAgeLimit: COpaquePointer?): Int
    fun put_AgeLimit(lAgeLimit: Int): Int
    fun get_SizeLow(plSizeLow: COpaquePointer?): Int
    fun get_SizeHigh(plSizeHigh: COpaquePointer?): Int
    fun Refresh(): Int
    fun Save(): Int
    fun GetMessages(lPrefetchSize: Int, pFaxIncomingMessageIterator: COpaquePointer?): Int
    fun GetMessage(bstrMessageId: COpaquePointer?, pFaxIncomingMessage: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76062cc7u, 0xf714u, 0x4fbdu, 0xaa06ed6e4a4b70f3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x76062cc7u, 0xf714u, 0x4fbdu, 0xaa06ed6e4a4b70f3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingArchiveImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxIncomingArchiveImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxIncomingArchiveImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxIncomingArchiveImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingArchiveImpl).get_UseArchive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFaxIncomingArchiveImpl).put_UseArchive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingArchiveImpl).get_ArchiveFolder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingArchiveImpl).put_ArchiveFolder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingArchiveImpl).get_SizeQuotaWarning(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFaxIncomingArchiveImpl).put_SizeQuotaWarning(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingArchiveImpl).get_HighQuotaWaterMark(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxIncomingArchiveImpl).put_HighQuotaWaterMark(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingArchiveImpl).get_LowQuotaWaterMark(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxIncomingArchiveImpl).put_LowQuotaWaterMark(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingArchiveImpl).get_AgeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxIncomingArchiveImpl).put_AgeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingArchiveImpl).get_SizeLow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingArchiveImpl).get_SizeHigh(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxIncomingArchiveImpl).Refresh() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxIncomingArchiveImpl).Save() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFaxIncomingArchiveImpl).GetMessages(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFaxIncomingArchiveImpl).GetMessage(a0, a1) } },
            ))
        }
    }
}

private fun abiIFaxIncomingJob_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingJob_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingJob_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingJob_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingJob_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingJob_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingJob_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingJob_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingJob_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingJob_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingJob_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingJob_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingJob_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingJob_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingJob_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingJob_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingJob_23(self: COpaquePointer?): Int = method(self, 23).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxIncomingJob_24(self: COpaquePointer?): Int = method(self, 24).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxIncomingJob_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFaxIncomingJob(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Size(plSize: CPointer<*>?): Int = checkHresult(abiIFaxIncomingJob_7(ptr, plSize))
    fun get_Size(plSize: CValuesRef<*>?): Int = memScoped { get_Size(plSize?.getPointer(this)) }
    fun get_Id(pbstrId: CPointer<*>?): Int = checkHresult(abiIFaxIncomingJob_8(ptr, pbstrId))
    fun get_Id(pbstrId: CValuesRef<*>?): Int = memScoped { get_Id(pbstrId?.getPointer(this)) }
    fun get_CurrentPage(plCurrentPage: CPointer<*>?): Int = checkHresult(abiIFaxIncomingJob_9(ptr, plCurrentPage))
    fun get_CurrentPage(plCurrentPage: CValuesRef<*>?): Int = memScoped { get_CurrentPage(plCurrentPage?.getPointer(this)) }
    fun get_DeviceId(plDeviceId: CPointer<*>?): Int = checkHresult(abiIFaxIncomingJob_10(ptr, plDeviceId))
    fun get_DeviceId(plDeviceId: CValuesRef<*>?): Int = memScoped { get_DeviceId(plDeviceId?.getPointer(this)) }
    fun get_Status(pStatus: CPointer<*>?): Int = checkHresult(abiIFaxIncomingJob_11(ptr, pStatus))
    fun get_Status(pStatus: CValuesRef<*>?): Int = memScoped { get_Status(pStatus?.getPointer(this)) }
    fun get_ExtendedStatusCode(pExtendedStatusCode: CPointer<*>?): Int = checkHresult(abiIFaxIncomingJob_12(ptr, pExtendedStatusCode))
    fun get_ExtendedStatusCode(pExtendedStatusCode: CValuesRef<*>?): Int = memScoped { get_ExtendedStatusCode(pExtendedStatusCode?.getPointer(this)) }
    fun get_ExtendedStatus(pbstrExtendedStatus: CPointer<*>?): Int = checkHresult(abiIFaxIncomingJob_13(ptr, pbstrExtendedStatus))
    fun get_ExtendedStatus(pbstrExtendedStatus: CValuesRef<*>?): Int = memScoped { get_ExtendedStatus(pbstrExtendedStatus?.getPointer(this)) }
    fun get_AvailableOperations(pAvailableOperations: CPointer<*>?): Int = checkHresult(abiIFaxIncomingJob_14(ptr, pAvailableOperations))
    fun get_AvailableOperations(pAvailableOperations: CValuesRef<*>?): Int = memScoped { get_AvailableOperations(pAvailableOperations?.getPointer(this)) }
    fun get_Retries(plRetries: CPointer<*>?): Int = checkHresult(abiIFaxIncomingJob_15(ptr, plRetries))
    fun get_Retries(plRetries: CValuesRef<*>?): Int = memScoped { get_Retries(plRetries?.getPointer(this)) }
    fun get_TransmissionStart(pdateTransmissionStart: CPointer<*>?): Int = checkHresult(abiIFaxIncomingJob_16(ptr, pdateTransmissionStart))
    fun get_TransmissionStart(pdateTransmissionStart: CValuesRef<*>?): Int = memScoped { get_TransmissionStart(pdateTransmissionStart?.getPointer(this)) }
    fun get_TransmissionEnd(pdateTransmissionEnd: CPointer<*>?): Int = checkHresult(abiIFaxIncomingJob_17(ptr, pdateTransmissionEnd))
    fun get_TransmissionEnd(pdateTransmissionEnd: CValuesRef<*>?): Int = memScoped { get_TransmissionEnd(pdateTransmissionEnd?.getPointer(this)) }
    fun get_CSID(pbstrCSID: CPointer<*>?): Int = checkHresult(abiIFaxIncomingJob_18(ptr, pbstrCSID))
    fun get_CSID(pbstrCSID: CValuesRef<*>?): Int = memScoped { get_CSID(pbstrCSID?.getPointer(this)) }
    fun get_TSID(pbstrTSID: CPointer<*>?): Int = checkHresult(abiIFaxIncomingJob_19(ptr, pbstrTSID))
    fun get_TSID(pbstrTSID: CValuesRef<*>?): Int = memScoped { get_TSID(pbstrTSID?.getPointer(this)) }
    fun get_CallerId(pbstrCallerId: CPointer<*>?): Int = checkHresult(abiIFaxIncomingJob_20(ptr, pbstrCallerId))
    fun get_CallerId(pbstrCallerId: CValuesRef<*>?): Int = memScoped { get_CallerId(pbstrCallerId?.getPointer(this)) }
    fun get_RoutingInformation(pbstrRoutingInformation: CPointer<*>?): Int = checkHresult(abiIFaxIncomingJob_21(ptr, pbstrRoutingInformation))
    fun get_RoutingInformation(pbstrRoutingInformation: CValuesRef<*>?): Int = memScoped { get_RoutingInformation(pbstrRoutingInformation?.getPointer(this)) }
    fun get_JobType(pJobType: CPointer<*>?): Int = checkHresult(abiIFaxIncomingJob_22(ptr, pJobType))
    fun get_JobType(pJobType: CValuesRef<*>?): Int = memScoped { get_JobType(pJobType?.getPointer(this)) }
    fun Cancel(): Int = checkHresult(abiIFaxIncomingJob_23(ptr))
    fun Refresh(): Int = checkHresult(abiIFaxIncomingJob_24(ptr))
    fun CopyTiff(bstrTiffPath: CPointer<*>?): Int = checkHresult(abiIFaxIncomingJob_25(ptr, bstrTiffPath))
    fun CopyTiff(bstrTiffPath: CValuesRef<*>?): Int = memScoped { CopyTiff(bstrTiffPath?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x207529e6u, 0x654au, 0x4916u, 0x9f884d232ee8a107uL)
    }
}

interface IFaxIncomingJobImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Size(plSize: COpaquePointer?): Int
    fun get_Id(pbstrId: COpaquePointer?): Int
    fun get_CurrentPage(plCurrentPage: COpaquePointer?): Int
    fun get_DeviceId(plDeviceId: COpaquePointer?): Int
    fun get_Status(pStatus: COpaquePointer?): Int
    fun get_ExtendedStatusCode(pExtendedStatusCode: COpaquePointer?): Int
    fun get_ExtendedStatus(pbstrExtendedStatus: COpaquePointer?): Int
    fun get_AvailableOperations(pAvailableOperations: COpaquePointer?): Int
    fun get_Retries(plRetries: COpaquePointer?): Int
    fun get_TransmissionStart(pdateTransmissionStart: COpaquePointer?): Int
    fun get_TransmissionEnd(pdateTransmissionEnd: COpaquePointer?): Int
    fun get_CSID(pbstrCSID: COpaquePointer?): Int
    fun get_TSID(pbstrTSID: COpaquePointer?): Int
    fun get_CallerId(pbstrCallerId: COpaquePointer?): Int
    fun get_RoutingInformation(pbstrRoutingInformation: COpaquePointer?): Int
    fun get_JobType(pJobType: COpaquePointer?): Int
    fun Cancel(): Int
    fun Refresh(): Int
    fun CopyTiff(bstrTiffPath: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x207529e6u, 0x654au, 0x4916u, 0x9f884d232ee8a107uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x207529e6u, 0x654au, 0x4916u, 0x9f884d232ee8a107uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingJobImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxIncomingJobImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxIncomingJobImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxIncomingJobImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingJobImpl).get_Size(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingJobImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingJobImpl).get_CurrentPage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingJobImpl).get_DeviceId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingJobImpl).get_Status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingJobImpl).get_ExtendedStatusCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingJobImpl).get_ExtendedStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingJobImpl).get_AvailableOperations(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingJobImpl).get_Retries(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingJobImpl).get_TransmissionStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingJobImpl).get_TransmissionEnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingJobImpl).get_CSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingJobImpl).get_TSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingJobImpl).get_CallerId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingJobImpl).get_RoutingInformation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingJobImpl).get_JobType(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxIncomingJobImpl).Cancel() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxIncomingJobImpl).Refresh() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingJobImpl).CopyTiff(a0) } },
            ))
        }
    }
}

private fun abiIFaxIncomingJobs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingJobs_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIFaxIncomingJobs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFaxIncomingJobs(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(ppUnk: CPointer<*>?): Int = checkHresult(abiIFaxIncomingJobs_7(ptr, ppUnk))
    fun get__NewEnum(ppUnk: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppUnk?.getPointer(this)) }
    fun get_Item(vIndex: CValue<windows.win32.system.variant.VARIANT>, pFaxIncomingJob: CPointer<*>?): Int = checkHresult(abiIFaxIncomingJobs_8(ptr, vIndex, pFaxIncomingJob))
    fun get_Item(vIndex: CValue<windows.win32.system.variant.VARIANT>, pFaxIncomingJob: CValuesRef<*>?): Int = memScoped { get_Item(vIndex, pFaxIncomingJob?.getPointer(this)) }
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiIFaxIncomingJobs_9(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11f04e9u, 0x4fd6u, 0x4c23u, 0x9513b6b66bb26be9uL)
    }
}

interface IFaxIncomingJobsImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(ppUnk: COpaquePointer?): Int
    fun get_Count(plCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11f04e9u, 0x4fd6u, 0x4c23u, 0x9513b6b66bb26be9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x11f04e9u, 0x4fd6u, 0x4c23u, 0x9513b6b66bb26be9uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingJobsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxIncomingJobsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxIncomingJobsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxIncomingJobsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingJobsImpl).get__NewEnum(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingJobsImpl).get_Count(a0) } },
            ))
        }
    }
}

private fun abiIFaxIncomingMessage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingMessage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingMessage_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingMessage_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingMessage_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingMessage_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingMessage_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingMessage_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingMessage_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingMessage_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingMessage_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingMessage_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingMessage_19(self: COpaquePointer?): Int = method(self, 19).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IFaxIncomingMessage(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Id(pbstrId: CPointer<*>?): Int = checkHresult(abiIFaxIncomingMessage_7(ptr, pbstrId))
    fun get_Id(pbstrId: CValuesRef<*>?): Int = memScoped { get_Id(pbstrId?.getPointer(this)) }
    fun get_Pages(plPages: CPointer<*>?): Int = checkHresult(abiIFaxIncomingMessage_8(ptr, plPages))
    fun get_Pages(plPages: CValuesRef<*>?): Int = memScoped { get_Pages(plPages?.getPointer(this)) }
    fun get_Size(plSize: CPointer<*>?): Int = checkHresult(abiIFaxIncomingMessage_9(ptr, plSize))
    fun get_Size(plSize: CValuesRef<*>?): Int = memScoped { get_Size(plSize?.getPointer(this)) }
    fun get_DeviceName(pbstrDeviceName: CPointer<*>?): Int = checkHresult(abiIFaxIncomingMessage_10(ptr, pbstrDeviceName))
    fun get_DeviceName(pbstrDeviceName: CValuesRef<*>?): Int = memScoped { get_DeviceName(pbstrDeviceName?.getPointer(this)) }
    fun get_Retries(plRetries: CPointer<*>?): Int = checkHresult(abiIFaxIncomingMessage_11(ptr, plRetries))
    fun get_Retries(plRetries: CValuesRef<*>?): Int = memScoped { get_Retries(plRetries?.getPointer(this)) }
    fun get_TransmissionStart(pdateTransmissionStart: CPointer<*>?): Int = checkHresult(abiIFaxIncomingMessage_12(ptr, pdateTransmissionStart))
    fun get_TransmissionStart(pdateTransmissionStart: CValuesRef<*>?): Int = memScoped { get_TransmissionStart(pdateTransmissionStart?.getPointer(this)) }
    fun get_TransmissionEnd(pdateTransmissionEnd: CPointer<*>?): Int = checkHresult(abiIFaxIncomingMessage_13(ptr, pdateTransmissionEnd))
    fun get_TransmissionEnd(pdateTransmissionEnd: CValuesRef<*>?): Int = memScoped { get_TransmissionEnd(pdateTransmissionEnd?.getPointer(this)) }
    fun get_CSID(pbstrCSID: CPointer<*>?): Int = checkHresult(abiIFaxIncomingMessage_14(ptr, pbstrCSID))
    fun get_CSID(pbstrCSID: CValuesRef<*>?): Int = memScoped { get_CSID(pbstrCSID?.getPointer(this)) }
    fun get_TSID(pbstrTSID: CPointer<*>?): Int = checkHresult(abiIFaxIncomingMessage_15(ptr, pbstrTSID))
    fun get_TSID(pbstrTSID: CValuesRef<*>?): Int = memScoped { get_TSID(pbstrTSID?.getPointer(this)) }
    fun get_CallerId(pbstrCallerId: CPointer<*>?): Int = checkHresult(abiIFaxIncomingMessage_16(ptr, pbstrCallerId))
    fun get_CallerId(pbstrCallerId: CValuesRef<*>?): Int = memScoped { get_CallerId(pbstrCallerId?.getPointer(this)) }
    fun get_RoutingInformation(pbstrRoutingInformation: CPointer<*>?): Int = checkHresult(abiIFaxIncomingMessage_17(ptr, pbstrRoutingInformation))
    fun get_RoutingInformation(pbstrRoutingInformation: CValuesRef<*>?): Int = memScoped { get_RoutingInformation(pbstrRoutingInformation?.getPointer(this)) }
    fun CopyTiff(bstrTiffPath: CPointer<*>?): Int = checkHresult(abiIFaxIncomingMessage_18(ptr, bstrTiffPath))
    fun CopyTiff(bstrTiffPath: CValuesRef<*>?): Int = memScoped { CopyTiff(bstrTiffPath?.getPointer(this)) }
    fun Delete(): Int = checkHresult(abiIFaxIncomingMessage_19(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7cab88fau, 0x2ef9u, 0x4851u, 0xb2f31d148fed8447uL)
    }
}

interface IFaxIncomingMessageImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Id(pbstrId: COpaquePointer?): Int
    fun get_Pages(plPages: COpaquePointer?): Int
    fun get_Size(plSize: COpaquePointer?): Int
    fun get_DeviceName(pbstrDeviceName: COpaquePointer?): Int
    fun get_Retries(plRetries: COpaquePointer?): Int
    fun get_TransmissionStart(pdateTransmissionStart: COpaquePointer?): Int
    fun get_TransmissionEnd(pdateTransmissionEnd: COpaquePointer?): Int
    fun get_CSID(pbstrCSID: COpaquePointer?): Int
    fun get_TSID(pbstrTSID: COpaquePointer?): Int
    fun get_CallerId(pbstrCallerId: COpaquePointer?): Int
    fun get_RoutingInformation(pbstrRoutingInformation: COpaquePointer?): Int
    fun CopyTiff(bstrTiffPath: COpaquePointer?): Int
    fun Delete(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7cab88fau, 0x2ef9u, 0x4851u, 0xb2f31d148fed8447uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7cab88fau, 0x2ef9u, 0x4851u, 0xb2f31d148fed8447uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessageImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessageImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessageImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessageImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessageImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessageImpl).get_Pages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessageImpl).get_Size(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessageImpl).get_DeviceName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessageImpl).get_Retries(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessageImpl).get_TransmissionStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessageImpl).get_TransmissionEnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessageImpl).get_CSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessageImpl).get_TSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessageImpl).get_CallerId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessageImpl).get_RoutingInformation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessageImpl).CopyTiff(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessageImpl).Delete() } },
            ))
        }
    }
}

private fun abiIFaxIncomingMessage2_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingMessage2_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingMessage2_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingMessage2_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingMessage2_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingMessage2_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingMessage2_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingMessage2_27(self: COpaquePointer?, a0: Short): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFaxIncomingMessage2_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingMessage2_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingMessage2_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingMessage2_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingMessage2_32(self: COpaquePointer?, a0: Short): Int = method(self, 32).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFaxIncomingMessage2_33(self: COpaquePointer?): Int = method(self, 33).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxIncomingMessage2_34(self: COpaquePointer?): Int = method(self, 34).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxIncomingMessage2_35(self: COpaquePointer?): Int = method(self, 35).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IFaxIncomingMessage2(ptr: COpaquePointer) : IFaxIncomingMessage(ptr) {
    fun get_Subject(pbstrSubject: CPointer<*>?): Int = checkHresult(abiIFaxIncomingMessage2_20(ptr, pbstrSubject))
    fun get_Subject(pbstrSubject: CValuesRef<*>?): Int = memScoped { get_Subject(pbstrSubject?.getPointer(this)) }
    fun put_Subject(bstrSubject: CPointer<*>?): Int = checkHresult(abiIFaxIncomingMessage2_21(ptr, bstrSubject))
    fun put_Subject(bstrSubject: CValuesRef<*>?): Int = memScoped { put_Subject(bstrSubject?.getPointer(this)) }
    fun get_SenderName(pbstrSenderName: CPointer<*>?): Int = checkHresult(abiIFaxIncomingMessage2_22(ptr, pbstrSenderName))
    fun get_SenderName(pbstrSenderName: CValuesRef<*>?): Int = memScoped { get_SenderName(pbstrSenderName?.getPointer(this)) }
    fun put_SenderName(bstrSenderName: CPointer<*>?): Int = checkHresult(abiIFaxIncomingMessage2_23(ptr, bstrSenderName))
    fun put_SenderName(bstrSenderName: CValuesRef<*>?): Int = memScoped { put_SenderName(bstrSenderName?.getPointer(this)) }
    fun get_SenderFaxNumber(pbstrSenderFaxNumber: CPointer<*>?): Int = checkHresult(abiIFaxIncomingMessage2_24(ptr, pbstrSenderFaxNumber))
    fun get_SenderFaxNumber(pbstrSenderFaxNumber: CValuesRef<*>?): Int = memScoped { get_SenderFaxNumber(pbstrSenderFaxNumber?.getPointer(this)) }
    fun put_SenderFaxNumber(bstrSenderFaxNumber: CPointer<*>?): Int = checkHresult(abiIFaxIncomingMessage2_25(ptr, bstrSenderFaxNumber))
    fun put_SenderFaxNumber(bstrSenderFaxNumber: CValuesRef<*>?): Int = memScoped { put_SenderFaxNumber(bstrSenderFaxNumber?.getPointer(this)) }
    fun get_HasCoverPage(pbHasCoverPage: CPointer<*>?): Int = checkHresult(abiIFaxIncomingMessage2_26(ptr, pbHasCoverPage))
    fun get_HasCoverPage(pbHasCoverPage: CValuesRef<*>?): Int = memScoped { get_HasCoverPage(pbHasCoverPage?.getPointer(this)) }
    fun put_HasCoverPage(bHasCoverPage: Short): Int = checkHresult(abiIFaxIncomingMessage2_27(ptr, bHasCoverPage))
    fun get_Recipients(pbstrRecipients: CPointer<*>?): Int = checkHresult(abiIFaxIncomingMessage2_28(ptr, pbstrRecipients))
    fun get_Recipients(pbstrRecipients: CValuesRef<*>?): Int = memScoped { get_Recipients(pbstrRecipients?.getPointer(this)) }
    fun put_Recipients(bstrRecipients: CPointer<*>?): Int = checkHresult(abiIFaxIncomingMessage2_29(ptr, bstrRecipients))
    fun put_Recipients(bstrRecipients: CValuesRef<*>?): Int = memScoped { put_Recipients(bstrRecipients?.getPointer(this)) }
    fun get_WasReAssigned(pbWasReAssigned: CPointer<*>?): Int = checkHresult(abiIFaxIncomingMessage2_30(ptr, pbWasReAssigned))
    fun get_WasReAssigned(pbWasReAssigned: CValuesRef<*>?): Int = memScoped { get_WasReAssigned(pbWasReAssigned?.getPointer(this)) }
    fun get_Read(pbRead: CPointer<*>?): Int = checkHresult(abiIFaxIncomingMessage2_31(ptr, pbRead))
    fun get_Read(pbRead: CValuesRef<*>?): Int = memScoped { get_Read(pbRead?.getPointer(this)) }
    fun put_Read(bRead: Short): Int = checkHresult(abiIFaxIncomingMessage2_32(ptr, bRead))
    fun ReAssign(): Int = checkHresult(abiIFaxIncomingMessage2_33(ptr))
    fun Save(): Int = checkHresult(abiIFaxIncomingMessage2_34(ptr))
    fun Refresh(): Int = checkHresult(abiIFaxIncomingMessage2_35(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf9208503u, 0xe2bcu, 0x48f3u, 0x9ec0e6236f9b509auL)
    }
}

interface IFaxIncomingMessage2Impl : IFaxIncomingMessageImpl {
    fun get_Subject(pbstrSubject: COpaquePointer?): Int
    fun put_Subject(bstrSubject: COpaquePointer?): Int
    fun get_SenderName(pbstrSenderName: COpaquePointer?): Int
    fun put_SenderName(bstrSenderName: COpaquePointer?): Int
    fun get_SenderFaxNumber(pbstrSenderFaxNumber: COpaquePointer?): Int
    fun put_SenderFaxNumber(bstrSenderFaxNumber: COpaquePointer?): Int
    fun get_HasCoverPage(pbHasCoverPage: COpaquePointer?): Int
    fun put_HasCoverPage(bHasCoverPage: Short): Int
    fun get_Recipients(pbstrRecipients: COpaquePointer?): Int
    fun put_Recipients(bstrRecipients: COpaquePointer?): Int
    fun get_WasReAssigned(pbWasReAssigned: COpaquePointer?): Int
    fun get_Read(pbRead: COpaquePointer?): Int
    fun put_Read(bRead: Short): Int
    fun ReAssign(): Int
    fun Save(): Int
    fun Refresh(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf9208503u, 0xe2bcu, 0x48f3u, 0x9ec0e6236f9b509auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf9208503u, 0xe2bcu, 0x48f3u, 0x9ec0e6236f9b509auL), guidOf(0x7cab88fau, 0x2ef9u, 0x4851u, 0xb2f31d148fed8447uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessage2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessage2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessage2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessage2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessage2Impl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessage2Impl).get_Pages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessage2Impl).get_Size(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessage2Impl).get_DeviceName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessage2Impl).get_Retries(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessage2Impl).get_TransmissionStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessage2Impl).get_TransmissionEnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessage2Impl).get_CSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessage2Impl).get_TSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessage2Impl).get_CallerId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessage2Impl).get_RoutingInformation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessage2Impl).CopyTiff(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessage2Impl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessage2Impl).get_Subject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessage2Impl).put_Subject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessage2Impl).get_SenderName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessage2Impl).put_SenderName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessage2Impl).get_SenderFaxNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessage2Impl).put_SenderFaxNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessage2Impl).get_HasCoverPage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFaxIncomingMessage2Impl).put_HasCoverPage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessage2Impl).get_Recipients(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessage2Impl).put_Recipients(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessage2Impl).get_WasReAssigned(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessage2Impl).get_Read(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFaxIncomingMessage2Impl).put_Read(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessage2Impl).ReAssign() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessage2Impl).Save() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessage2Impl).Refresh() } },
            ))
        }
    }
}

private fun abiIFaxIncomingMessageIterator_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingMessageIterator_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingMessageIterator_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxIncomingMessageIterator_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingMessageIterator_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxIncomingMessageIterator_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IFaxIncomingMessageIterator(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Message(pFaxIncomingMessage: CPointer<*>?): Int = checkHresult(abiIFaxIncomingMessageIterator_7(ptr, pFaxIncomingMessage))
    fun get_Message(pFaxIncomingMessage: CValuesRef<*>?): Int = memScoped { get_Message(pFaxIncomingMessage?.getPointer(this)) }
    fun get_PrefetchSize(plPrefetchSize: CPointer<*>?): Int = checkHresult(abiIFaxIncomingMessageIterator_8(ptr, plPrefetchSize))
    fun get_PrefetchSize(plPrefetchSize: CValuesRef<*>?): Int = memScoped { get_PrefetchSize(plPrefetchSize?.getPointer(this)) }
    fun put_PrefetchSize(lPrefetchSize: Int): Int = checkHresult(abiIFaxIncomingMessageIterator_9(ptr, lPrefetchSize))
    fun get_AtEOF(pbEOF: CPointer<*>?): Int = checkHresult(abiIFaxIncomingMessageIterator_10(ptr, pbEOF))
    fun get_AtEOF(pbEOF: CValuesRef<*>?): Int = memScoped { get_AtEOF(pbEOF?.getPointer(this)) }
    fun MoveFirst(): Int = checkHresult(abiIFaxIncomingMessageIterator_11(ptr))
    fun MoveNext(): Int = checkHresult(abiIFaxIncomingMessageIterator_12(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd73ecc4u, 0x6f06u, 0x4f52u, 0x82a8f7ba06ae3108uL)
    }
}

interface IFaxIncomingMessageIteratorImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Message(pFaxIncomingMessage: COpaquePointer?): Int
    fun get_PrefetchSize(plPrefetchSize: COpaquePointer?): Int
    fun put_PrefetchSize(lPrefetchSize: Int): Int
    fun get_AtEOF(pbEOF: COpaquePointer?): Int
    fun MoveFirst(): Int
    fun MoveNext(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd73ecc4u, 0x6f06u, 0x4f52u, 0x82a8f7ba06ae3108uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfd73ecc4u, 0x6f06u, 0x4f52u, 0x82a8f7ba06ae3108uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessageIteratorImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessageIteratorImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessageIteratorImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessageIteratorImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessageIteratorImpl).get_Message(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessageIteratorImpl).get_PrefetchSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxIncomingMessageIteratorImpl).put_PrefetchSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessageIteratorImpl).get_AtEOF(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessageIteratorImpl).MoveFirst() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxIncomingMessageIteratorImpl).MoveNext() } },
            ))
        }
    }
}

private fun abiIFaxIncomingQueue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingQueue_8(self: COpaquePointer?, a0: Short): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFaxIncomingQueue_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxIncomingQueue_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxIncomingQueue_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxIncomingQueue_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IFaxIncomingQueue(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Blocked(pbBlocked: CPointer<*>?): Int = checkHresult(abiIFaxIncomingQueue_7(ptr, pbBlocked))
    fun get_Blocked(pbBlocked: CValuesRef<*>?): Int = memScoped { get_Blocked(pbBlocked?.getPointer(this)) }
    fun put_Blocked(bBlocked: Short): Int = checkHresult(abiIFaxIncomingQueue_8(ptr, bBlocked))
    fun Refresh(): Int = checkHresult(abiIFaxIncomingQueue_9(ptr))
    fun Save(): Int = checkHresult(abiIFaxIncomingQueue_10(ptr))
    fun GetJobs(pFaxIncomingJobs: CPointer<*>?): Int = checkHresult(abiIFaxIncomingQueue_11(ptr, pFaxIncomingJobs))
    fun GetJobs(pFaxIncomingJobs: CValuesRef<*>?): Int = memScoped { GetJobs(pFaxIncomingJobs?.getPointer(this)) }
    fun GetJob(bstrJobId: CPointer<*>?, pFaxIncomingJob: CPointer<*>?): Int = checkHresult(abiIFaxIncomingQueue_12(ptr, bstrJobId, pFaxIncomingJob))
    fun GetJob(bstrJobId: CValuesRef<*>?, pFaxIncomingJob: CValuesRef<*>?): Int = memScoped { GetJob(bstrJobId?.getPointer(this), pFaxIncomingJob?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x902e64efu, 0x8fd8u, 0x4b75u, 0x97256014df161545uL)
    }
}

interface IFaxIncomingQueueImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Blocked(pbBlocked: COpaquePointer?): Int
    fun put_Blocked(bBlocked: Short): Int
    fun Refresh(): Int
    fun Save(): Int
    fun GetJobs(pFaxIncomingJobs: COpaquePointer?): Int
    fun GetJob(bstrJobId: COpaquePointer?, pFaxIncomingJob: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x902e64efu, 0x8fd8u, 0x4b75u, 0x97256014df161545uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x902e64efu, 0x8fd8u, 0x4b75u, 0x97256014df161545uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingQueueImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxIncomingQueueImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxIncomingQueueImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxIncomingQueueImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingQueueImpl).get_Blocked(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFaxIncomingQueueImpl).put_Blocked(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxIncomingQueueImpl).Refresh() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxIncomingQueueImpl).Save() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxIncomingQueueImpl).GetJobs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFaxIncomingQueueImpl).GetJob(a0, a1) } },
            ))
        }
    }
}

private fun abiIFaxJobStatus_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxJobStatus_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxJobStatus_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxJobStatus_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxJobStatus_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxJobStatus_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxJobStatus_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxJobStatus_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxJobStatus_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxJobStatus_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxJobStatus_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxJobStatus_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxJobStatus_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxJobStatus_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxJobStatus_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxJobStatus_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxJobStatus_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFaxJobStatus(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Status(pStatus: CPointer<*>?): Int = checkHresult(abiIFaxJobStatus_7(ptr, pStatus))
    fun get_Status(pStatus: CValuesRef<*>?): Int = memScoped { get_Status(pStatus?.getPointer(this)) }
    fun get_Pages(plPages: CPointer<*>?): Int = checkHresult(abiIFaxJobStatus_8(ptr, plPages))
    fun get_Pages(plPages: CValuesRef<*>?): Int = memScoped { get_Pages(plPages?.getPointer(this)) }
    fun get_Size(plSize: CPointer<*>?): Int = checkHresult(abiIFaxJobStatus_9(ptr, plSize))
    fun get_Size(plSize: CValuesRef<*>?): Int = memScoped { get_Size(plSize?.getPointer(this)) }
    fun get_CurrentPage(plCurrentPage: CPointer<*>?): Int = checkHresult(abiIFaxJobStatus_10(ptr, plCurrentPage))
    fun get_CurrentPage(plCurrentPage: CValuesRef<*>?): Int = memScoped { get_CurrentPage(plCurrentPage?.getPointer(this)) }
    fun get_DeviceId(plDeviceId: CPointer<*>?): Int = checkHresult(abiIFaxJobStatus_11(ptr, plDeviceId))
    fun get_DeviceId(plDeviceId: CValuesRef<*>?): Int = memScoped { get_DeviceId(plDeviceId?.getPointer(this)) }
    fun get_CSID(pbstrCSID: CPointer<*>?): Int = checkHresult(abiIFaxJobStatus_12(ptr, pbstrCSID))
    fun get_CSID(pbstrCSID: CValuesRef<*>?): Int = memScoped { get_CSID(pbstrCSID?.getPointer(this)) }
    fun get_TSID(pbstrTSID: CPointer<*>?): Int = checkHresult(abiIFaxJobStatus_13(ptr, pbstrTSID))
    fun get_TSID(pbstrTSID: CValuesRef<*>?): Int = memScoped { get_TSID(pbstrTSID?.getPointer(this)) }
    fun get_ExtendedStatusCode(pExtendedStatusCode: CPointer<*>?): Int = checkHresult(abiIFaxJobStatus_14(ptr, pExtendedStatusCode))
    fun get_ExtendedStatusCode(pExtendedStatusCode: CValuesRef<*>?): Int = memScoped { get_ExtendedStatusCode(pExtendedStatusCode?.getPointer(this)) }
    fun get_ExtendedStatus(pbstrExtendedStatus: CPointer<*>?): Int = checkHresult(abiIFaxJobStatus_15(ptr, pbstrExtendedStatus))
    fun get_ExtendedStatus(pbstrExtendedStatus: CValuesRef<*>?): Int = memScoped { get_ExtendedStatus(pbstrExtendedStatus?.getPointer(this)) }
    fun get_AvailableOperations(pAvailableOperations: CPointer<*>?): Int = checkHresult(abiIFaxJobStatus_16(ptr, pAvailableOperations))
    fun get_AvailableOperations(pAvailableOperations: CValuesRef<*>?): Int = memScoped { get_AvailableOperations(pAvailableOperations?.getPointer(this)) }
    fun get_Retries(plRetries: CPointer<*>?): Int = checkHresult(abiIFaxJobStatus_17(ptr, plRetries))
    fun get_Retries(plRetries: CValuesRef<*>?): Int = memScoped { get_Retries(plRetries?.getPointer(this)) }
    fun get_JobType(pJobType: CPointer<*>?): Int = checkHresult(abiIFaxJobStatus_18(ptr, pJobType))
    fun get_JobType(pJobType: CValuesRef<*>?): Int = memScoped { get_JobType(pJobType?.getPointer(this)) }
    fun get_ScheduledTime(pdateScheduledTime: CPointer<*>?): Int = checkHresult(abiIFaxJobStatus_19(ptr, pdateScheduledTime))
    fun get_ScheduledTime(pdateScheduledTime: CValuesRef<*>?): Int = memScoped { get_ScheduledTime(pdateScheduledTime?.getPointer(this)) }
    fun get_TransmissionStart(pdateTransmissionStart: CPointer<*>?): Int = checkHresult(abiIFaxJobStatus_20(ptr, pdateTransmissionStart))
    fun get_TransmissionStart(pdateTransmissionStart: CValuesRef<*>?): Int = memScoped { get_TransmissionStart(pdateTransmissionStart?.getPointer(this)) }
    fun get_TransmissionEnd(pdateTransmissionEnd: CPointer<*>?): Int = checkHresult(abiIFaxJobStatus_21(ptr, pdateTransmissionEnd))
    fun get_TransmissionEnd(pdateTransmissionEnd: CValuesRef<*>?): Int = memScoped { get_TransmissionEnd(pdateTransmissionEnd?.getPointer(this)) }
    fun get_CallerId(pbstrCallerId: CPointer<*>?): Int = checkHresult(abiIFaxJobStatus_22(ptr, pbstrCallerId))
    fun get_CallerId(pbstrCallerId: CValuesRef<*>?): Int = memScoped { get_CallerId(pbstrCallerId?.getPointer(this)) }
    fun get_RoutingInformation(pbstrRoutingInformation: CPointer<*>?): Int = checkHresult(abiIFaxJobStatus_23(ptr, pbstrRoutingInformation))
    fun get_RoutingInformation(pbstrRoutingInformation: CValuesRef<*>?): Int = memScoped { get_RoutingInformation(pbstrRoutingInformation?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8b86f485u, 0xfd7fu, 0x4824u, 0x886b40c5caa617ccuL)
    }
}

interface IFaxJobStatusImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Status(pStatus: COpaquePointer?): Int
    fun get_Pages(plPages: COpaquePointer?): Int
    fun get_Size(plSize: COpaquePointer?): Int
    fun get_CurrentPage(plCurrentPage: COpaquePointer?): Int
    fun get_DeviceId(plDeviceId: COpaquePointer?): Int
    fun get_CSID(pbstrCSID: COpaquePointer?): Int
    fun get_TSID(pbstrTSID: COpaquePointer?): Int
    fun get_ExtendedStatusCode(pExtendedStatusCode: COpaquePointer?): Int
    fun get_ExtendedStatus(pbstrExtendedStatus: COpaquePointer?): Int
    fun get_AvailableOperations(pAvailableOperations: COpaquePointer?): Int
    fun get_Retries(plRetries: COpaquePointer?): Int
    fun get_JobType(pJobType: COpaquePointer?): Int
    fun get_ScheduledTime(pdateScheduledTime: COpaquePointer?): Int
    fun get_TransmissionStart(pdateTransmissionStart: COpaquePointer?): Int
    fun get_TransmissionEnd(pdateTransmissionEnd: COpaquePointer?): Int
    fun get_CallerId(pbstrCallerId: COpaquePointer?): Int
    fun get_RoutingInformation(pbstrRoutingInformation: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8b86f485u, 0xfd7fu, 0x4824u, 0x886b40c5caa617ccuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8b86f485u, 0xfd7fu, 0x4824u, 0x886b40c5caa617ccuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxJobStatusImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxJobStatusImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxJobStatusImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxJobStatusImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxJobStatusImpl).get_Status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxJobStatusImpl).get_Pages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxJobStatusImpl).get_Size(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxJobStatusImpl).get_CurrentPage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxJobStatusImpl).get_DeviceId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxJobStatusImpl).get_CSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxJobStatusImpl).get_TSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxJobStatusImpl).get_ExtendedStatusCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxJobStatusImpl).get_ExtendedStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxJobStatusImpl).get_AvailableOperations(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxJobStatusImpl).get_Retries(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxJobStatusImpl).get_JobType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxJobStatusImpl).get_ScheduledTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxJobStatusImpl).get_TransmissionStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxJobStatusImpl).get_TransmissionEnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxJobStatusImpl).get_CallerId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxJobStatusImpl).get_RoutingInformation(a0) } },
            ))
        }
    }
}

private fun abiIFaxLoggingOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxLoggingOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFaxLoggingOptions(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_EventLogging(pFaxEventLogging: CPointer<*>?): Int = checkHresult(abiIFaxLoggingOptions_7(ptr, pFaxEventLogging))
    fun get_EventLogging(pFaxEventLogging: CValuesRef<*>?): Int = memScoped { get_EventLogging(pFaxEventLogging?.getPointer(this)) }
    fun get_ActivityLogging(pFaxActivityLogging: CPointer<*>?): Int = checkHresult(abiIFaxLoggingOptions_8(ptr, pFaxActivityLogging))
    fun get_ActivityLogging(pFaxActivityLogging: CValuesRef<*>?): Int = memScoped { get_ActivityLogging(pFaxActivityLogging?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x34e64fb9u, 0x6b31u, 0x4d32u, 0x8b27d286c0c33606uL)
    }
}

interface IFaxLoggingOptionsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_EventLogging(pFaxEventLogging: COpaquePointer?): Int
    fun get_ActivityLogging(pFaxActivityLogging: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x34e64fb9u, 0x6b31u, 0x4d32u, 0x8b27d286c0c33606uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x34e64fb9u, 0x6b31u, 0x4d32u, 0x8b27d286c0c33606uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxLoggingOptionsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxLoggingOptionsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxLoggingOptionsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxLoggingOptionsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxLoggingOptionsImpl).get_EventLogging(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxLoggingOptionsImpl).get_ActivityLogging(a0) } },
            ))
        }
    }
}

private fun abiIFaxOutboundRouting_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutboundRouting_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFaxOutboundRouting(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetGroups(pFaxOutboundRoutingGroups: CPointer<*>?): Int = checkHresult(abiIFaxOutboundRouting_7(ptr, pFaxOutboundRoutingGroups))
    fun GetGroups(pFaxOutboundRoutingGroups: CValuesRef<*>?): Int = memScoped { GetGroups(pFaxOutboundRoutingGroups?.getPointer(this)) }
    fun GetRules(pFaxOutboundRoutingRules: CPointer<*>?): Int = checkHresult(abiIFaxOutboundRouting_8(ptr, pFaxOutboundRoutingRules))
    fun GetRules(pFaxOutboundRoutingRules: CValuesRef<*>?): Int = memScoped { GetRules(pFaxOutboundRoutingRules?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x25dc05a4u, 0x9909u, 0x41bdu, 0xa95b7e5d1dec1d43uL)
    }
}

interface IFaxOutboundRoutingImpl : windows.win32.system.com.IDispatchImpl {
    fun GetGroups(pFaxOutboundRoutingGroups: COpaquePointer?): Int
    fun GetRules(pFaxOutboundRoutingRules: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x25dc05a4u, 0x9909u, 0x41bdu, 0xa95b7e5d1dec1d43uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x25dc05a4u, 0x9909u, 0x41bdu, 0xa95b7e5d1dec1d43uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingImpl).GetGroups(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingImpl).GetRules(a0) } },
            ))
        }
    }
}

private fun abiIFaxOutboundRoutingGroup_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutboundRoutingGroup_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutboundRoutingGroup_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFaxOutboundRoutingGroup(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(pbstrName: CPointer<*>?): Int = checkHresult(abiIFaxOutboundRoutingGroup_7(ptr, pbstrName))
    fun get_Name(pbstrName: CValuesRef<*>?): Int = memScoped { get_Name(pbstrName?.getPointer(this)) }
    fun get_Status(pStatus: CPointer<*>?): Int = checkHresult(abiIFaxOutboundRoutingGroup_8(ptr, pStatus))
    fun get_Status(pStatus: CValuesRef<*>?): Int = memScoped { get_Status(pStatus?.getPointer(this)) }
    fun get_DeviceIds(pFaxDeviceIds: CPointer<*>?): Int = checkHresult(abiIFaxOutboundRoutingGroup_9(ptr, pFaxDeviceIds))
    fun get_DeviceIds(pFaxDeviceIds: CValuesRef<*>?): Int = memScoped { get_DeviceIds(pFaxDeviceIds?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca6289a1u, 0x7e25u, 0x4f87u, 0x9a0b93365734962cuL)
    }
}

interface IFaxOutboundRoutingGroupImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(pbstrName: COpaquePointer?): Int
    fun get_Status(pStatus: COpaquePointer?): Int
    fun get_DeviceIds(pFaxDeviceIds: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca6289a1u, 0x7e25u, 0x4f87u, 0x9a0b93365734962cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xca6289a1u, 0x7e25u, 0x4f87u, 0x9a0b93365734962cuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingGroupImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingGroupImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingGroupImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingGroupImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingGroupImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingGroupImpl).get_Status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingGroupImpl).get_DeviceIds(a0) } },
            ))
        }
    }
}

private fun abiIFaxOutboundRoutingGroups_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutboundRoutingGroups_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIFaxOutboundRoutingGroups_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutboundRoutingGroups_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFaxOutboundRoutingGroups_11(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IFaxOutboundRoutingGroups(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(ppUnk: CPointer<*>?): Int = checkHresult(abiIFaxOutboundRoutingGroups_7(ptr, ppUnk))
    fun get__NewEnum(ppUnk: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppUnk?.getPointer(this)) }
    fun get_Item(vIndex: CValue<windows.win32.system.variant.VARIANT>, pFaxOutboundRoutingGroup: CPointer<*>?): Int = checkHresult(abiIFaxOutboundRoutingGroups_8(ptr, vIndex, pFaxOutboundRoutingGroup))
    fun get_Item(vIndex: CValue<windows.win32.system.variant.VARIANT>, pFaxOutboundRoutingGroup: CValuesRef<*>?): Int = memScoped { get_Item(vIndex, pFaxOutboundRoutingGroup?.getPointer(this)) }
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiIFaxOutboundRoutingGroups_9(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun Add(bstrName: CPointer<*>?, pFaxOutboundRoutingGroup: CPointer<*>?): Int = checkHresult(abiIFaxOutboundRoutingGroups_10(ptr, bstrName, pFaxOutboundRoutingGroup))
    fun Add(bstrName: CValuesRef<*>?, pFaxOutboundRoutingGroup: CValuesRef<*>?): Int = memScoped { Add(bstrName?.getPointer(this), pFaxOutboundRoutingGroup?.getPointer(this)) }
    fun Remove(vIndex: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIFaxOutboundRoutingGroups_11(ptr, vIndex))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x235cbef7u, 0xc2deu, 0x4bfdu, 0xb8da75097c82c87fuL)
    }
}

interface IFaxOutboundRoutingGroupsImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(ppUnk: COpaquePointer?): Int
    fun get_Count(plCount: COpaquePointer?): Int
    fun Add(bstrName: COpaquePointer?, pFaxOutboundRoutingGroup: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x235cbef7u, 0xc2deu, 0x4bfdu, 0xb8da75097c82c87fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x235cbef7u, 0xc2deu, 0x4bfdu, 0xb8da75097c82c87fuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingGroupsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingGroupsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingGroupsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingGroupsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingGroupsImpl).get__NewEnum(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingGroupsImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingGroupsImpl).Add(a0, a1) } },
                null,
            ))
        }
    }
}

private fun abiIFaxOutboundRoutingRule_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutboundRoutingRule_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutboundRoutingRule_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutboundRoutingRule_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutboundRoutingRule_11(self: COpaquePointer?, a0: Short): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFaxOutboundRoutingRule_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutboundRoutingRule_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxOutboundRoutingRule_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutboundRoutingRule_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutboundRoutingRule_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxOutboundRoutingRule_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IFaxOutboundRoutingRule(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_CountryCode(plCountryCode: CPointer<*>?): Int = checkHresult(abiIFaxOutboundRoutingRule_7(ptr, plCountryCode))
    fun get_CountryCode(plCountryCode: CValuesRef<*>?): Int = memScoped { get_CountryCode(plCountryCode?.getPointer(this)) }
    fun get_AreaCode(plAreaCode: CPointer<*>?): Int = checkHresult(abiIFaxOutboundRoutingRule_8(ptr, plAreaCode))
    fun get_AreaCode(plAreaCode: CValuesRef<*>?): Int = memScoped { get_AreaCode(plAreaCode?.getPointer(this)) }
    fun get_Status(pStatus: CPointer<*>?): Int = checkHresult(abiIFaxOutboundRoutingRule_9(ptr, pStatus))
    fun get_Status(pStatus: CValuesRef<*>?): Int = memScoped { get_Status(pStatus?.getPointer(this)) }
    fun get_UseDevice(pbUseDevice: CPointer<*>?): Int = checkHresult(abiIFaxOutboundRoutingRule_10(ptr, pbUseDevice))
    fun get_UseDevice(pbUseDevice: CValuesRef<*>?): Int = memScoped { get_UseDevice(pbUseDevice?.getPointer(this)) }
    fun put_UseDevice(bUseDevice: Short): Int = checkHresult(abiIFaxOutboundRoutingRule_11(ptr, bUseDevice))
    fun get_DeviceId(plDeviceId: CPointer<*>?): Int = checkHresult(abiIFaxOutboundRoutingRule_12(ptr, plDeviceId))
    fun get_DeviceId(plDeviceId: CValuesRef<*>?): Int = memScoped { get_DeviceId(plDeviceId?.getPointer(this)) }
    fun put_DeviceId(DeviceId: Int): Int = checkHresult(abiIFaxOutboundRoutingRule_13(ptr, DeviceId))
    fun get_GroupName(pbstrGroupName: CPointer<*>?): Int = checkHresult(abiIFaxOutboundRoutingRule_14(ptr, pbstrGroupName))
    fun get_GroupName(pbstrGroupName: CValuesRef<*>?): Int = memScoped { get_GroupName(pbstrGroupName?.getPointer(this)) }
    fun put_GroupName(bstrGroupName: CPointer<*>?): Int = checkHresult(abiIFaxOutboundRoutingRule_15(ptr, bstrGroupName))
    fun put_GroupName(bstrGroupName: CValuesRef<*>?): Int = memScoped { put_GroupName(bstrGroupName?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiIFaxOutboundRoutingRule_16(ptr))
    fun Save(): Int = checkHresult(abiIFaxOutboundRoutingRule_17(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe1f795d5u, 0x7c2u, 0x469fu, 0xb027acacc23219dauL)
    }
}

interface IFaxOutboundRoutingRuleImpl : windows.win32.system.com.IDispatchImpl {
    fun get_CountryCode(plCountryCode: COpaquePointer?): Int
    fun get_AreaCode(plAreaCode: COpaquePointer?): Int
    fun get_Status(pStatus: COpaquePointer?): Int
    fun get_UseDevice(pbUseDevice: COpaquePointer?): Int
    fun put_UseDevice(bUseDevice: Short): Int
    fun get_DeviceId(plDeviceId: COpaquePointer?): Int
    fun put_DeviceId(DeviceId: Int): Int
    fun get_GroupName(pbstrGroupName: COpaquePointer?): Int
    fun put_GroupName(bstrGroupName: COpaquePointer?): Int
    fun Refresh(): Int
    fun Save(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe1f795d5u, 0x7c2u, 0x469fu, 0xb027acacc23219dauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe1f795d5u, 0x7c2u, 0x469fu, 0xb027acacc23219dauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingRuleImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingRuleImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingRuleImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingRuleImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingRuleImpl).get_CountryCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingRuleImpl).get_AreaCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingRuleImpl).get_Status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingRuleImpl).get_UseDevice(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFaxOutboundRoutingRuleImpl).put_UseDevice(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingRuleImpl).get_DeviceId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxOutboundRoutingRuleImpl).put_DeviceId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingRuleImpl).get_GroupName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingRuleImpl).put_GroupName(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingRuleImpl).Refresh() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingRuleImpl).Save() } },
            ))
        }
    }
}

private fun abiIFaxOutboundRoutingRules_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutboundRoutingRules_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFaxOutboundRoutingRules_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutboundRoutingRules_10(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIFaxOutboundRoutingRules_11(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIFaxOutboundRoutingRules_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxOutboundRoutingRules_13(self: COpaquePointer?, a0: Int, a1: Int, a2: Short, a3: CPointer<*>?, a4: Int, a5: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), a0, a1, a2.toInt(), address(a3), a4, address(a5))

open class IFaxOutboundRoutingRules(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(ppUnk: CPointer<*>?): Int = checkHresult(abiIFaxOutboundRoutingRules_7(ptr, ppUnk))
    fun get__NewEnum(ppUnk: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppUnk?.getPointer(this)) }
    fun get_Item(lIndex: Int, pFaxOutboundRoutingRule: CPointer<*>?): Int = checkHresult(abiIFaxOutboundRoutingRules_8(ptr, lIndex, pFaxOutboundRoutingRule))
    fun get_Item(lIndex: Int, pFaxOutboundRoutingRule: CValuesRef<*>?): Int = memScoped { get_Item(lIndex, pFaxOutboundRoutingRule?.getPointer(this)) }
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiIFaxOutboundRoutingRules_9(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun ItemByCountryAndArea(lCountryCode: Int, lAreaCode: Int, pFaxOutboundRoutingRule: CPointer<*>?): Int = checkHresult(abiIFaxOutboundRoutingRules_10(ptr, lCountryCode, lAreaCode, pFaxOutboundRoutingRule))
    fun ItemByCountryAndArea(lCountryCode: Int, lAreaCode: Int, pFaxOutboundRoutingRule: CValuesRef<*>?): Int = memScoped { ItemByCountryAndArea(lCountryCode, lAreaCode, pFaxOutboundRoutingRule?.getPointer(this)) }
    fun RemoveByCountryAndArea(lCountryCode: Int, lAreaCode: Int): Int = checkHresult(abiIFaxOutboundRoutingRules_11(ptr, lCountryCode, lAreaCode))
    fun Remove(lIndex: Int): Int = checkHresult(abiIFaxOutboundRoutingRules_12(ptr, lIndex))
    fun Add(lCountryCode: Int, lAreaCode: Int, bUseDevice: Short, bstrGroupName: CPointer<*>?, lDeviceId: Int, pFaxOutboundRoutingRule: CPointer<*>?): Int = checkHresult(abiIFaxOutboundRoutingRules_13(ptr, lCountryCode, lAreaCode, bUseDevice, bstrGroupName, lDeviceId, pFaxOutboundRoutingRule))
    fun Add(lCountryCode: Int, lAreaCode: Int, bUseDevice: Short, bstrGroupName: CValuesRef<*>?, lDeviceId: Int, pFaxOutboundRoutingRule: CValuesRef<*>?): Int = memScoped { Add(lCountryCode, lAreaCode, bUseDevice, bstrGroupName?.getPointer(this), lDeviceId, pFaxOutboundRoutingRule?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcefa1e7u, 0xae7du, 0x4ed6u, 0x8521369edcca5120uL)
    }
}

interface IFaxOutboundRoutingRulesImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(ppUnk: COpaquePointer?): Int
    fun get_Item(lIndex: Int, pFaxOutboundRoutingRule: COpaquePointer?): Int
    fun get_Count(plCount: COpaquePointer?): Int
    fun ItemByCountryAndArea(lCountryCode: Int, lAreaCode: Int, pFaxOutboundRoutingRule: COpaquePointer?): Int
    fun RemoveByCountryAndArea(lCountryCode: Int, lAreaCode: Int): Int
    fun Remove(lIndex: Int): Int
    fun Add(lCountryCode: Int, lAreaCode: Int, bUseDevice: Short, bstrGroupName: COpaquePointer?, lDeviceId: Int, pFaxOutboundRoutingRule: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcefa1e7u, 0xae7du, 0x4ed6u, 0x8521369edcca5120uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcefa1e7u, 0xae7du, 0x4ed6u, 0x8521369edcca5120uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingRulesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingRulesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingRulesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingRulesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingRulesImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingRulesImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingRulesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingRulesImpl).ItemByCountryAndArea(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IFaxOutboundRoutingRulesImpl).RemoveByCountryAndArea(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxOutboundRoutingRulesImpl).Remove(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Short, a3: COpaquePointer?, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IFaxOutboundRoutingRulesImpl).Add(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIFaxOutgoingArchive_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingArchive_8(self: COpaquePointer?, a0: Short): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFaxOutgoingArchive_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingArchive_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingArchive_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingArchive_12(self: COpaquePointer?, a0: Short): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFaxOutgoingArchive_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingArchive_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxOutgoingArchive_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingArchive_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxOutgoingArchive_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingArchive_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxOutgoingArchive_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingArchive_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingArchive_21(self: COpaquePointer?): Int = method(self, 21).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxOutgoingArchive_22(self: COpaquePointer?): Int = method(self, 22).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxOutgoingArchive_23(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFaxOutgoingArchive_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IFaxOutgoingArchive(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_UseArchive(pbUseArchive: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingArchive_7(ptr, pbUseArchive))
    fun get_UseArchive(pbUseArchive: CValuesRef<*>?): Int = memScoped { get_UseArchive(pbUseArchive?.getPointer(this)) }
    fun put_UseArchive(bUseArchive: Short): Int = checkHresult(abiIFaxOutgoingArchive_8(ptr, bUseArchive))
    fun get_ArchiveFolder(pbstrArchiveFolder: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingArchive_9(ptr, pbstrArchiveFolder))
    fun get_ArchiveFolder(pbstrArchiveFolder: CValuesRef<*>?): Int = memScoped { get_ArchiveFolder(pbstrArchiveFolder?.getPointer(this)) }
    fun put_ArchiveFolder(bstrArchiveFolder: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingArchive_10(ptr, bstrArchiveFolder))
    fun put_ArchiveFolder(bstrArchiveFolder: CValuesRef<*>?): Int = memScoped { put_ArchiveFolder(bstrArchiveFolder?.getPointer(this)) }
    fun get_SizeQuotaWarning(pbSizeQuotaWarning: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingArchive_11(ptr, pbSizeQuotaWarning))
    fun get_SizeQuotaWarning(pbSizeQuotaWarning: CValuesRef<*>?): Int = memScoped { get_SizeQuotaWarning(pbSizeQuotaWarning?.getPointer(this)) }
    fun put_SizeQuotaWarning(bSizeQuotaWarning: Short): Int = checkHresult(abiIFaxOutgoingArchive_12(ptr, bSizeQuotaWarning))
    fun get_HighQuotaWaterMark(plHighQuotaWaterMark: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingArchive_13(ptr, plHighQuotaWaterMark))
    fun get_HighQuotaWaterMark(plHighQuotaWaterMark: CValuesRef<*>?): Int = memScoped { get_HighQuotaWaterMark(plHighQuotaWaterMark?.getPointer(this)) }
    fun put_HighQuotaWaterMark(lHighQuotaWaterMark: Int): Int = checkHresult(abiIFaxOutgoingArchive_14(ptr, lHighQuotaWaterMark))
    fun get_LowQuotaWaterMark(plLowQuotaWaterMark: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingArchive_15(ptr, plLowQuotaWaterMark))
    fun get_LowQuotaWaterMark(plLowQuotaWaterMark: CValuesRef<*>?): Int = memScoped { get_LowQuotaWaterMark(plLowQuotaWaterMark?.getPointer(this)) }
    fun put_LowQuotaWaterMark(lLowQuotaWaterMark: Int): Int = checkHresult(abiIFaxOutgoingArchive_16(ptr, lLowQuotaWaterMark))
    fun get_AgeLimit(plAgeLimit: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingArchive_17(ptr, plAgeLimit))
    fun get_AgeLimit(plAgeLimit: CValuesRef<*>?): Int = memScoped { get_AgeLimit(plAgeLimit?.getPointer(this)) }
    fun put_AgeLimit(lAgeLimit: Int): Int = checkHresult(abiIFaxOutgoingArchive_18(ptr, lAgeLimit))
    fun get_SizeLow(plSizeLow: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingArchive_19(ptr, plSizeLow))
    fun get_SizeLow(plSizeLow: CValuesRef<*>?): Int = memScoped { get_SizeLow(plSizeLow?.getPointer(this)) }
    fun get_SizeHigh(plSizeHigh: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingArchive_20(ptr, plSizeHigh))
    fun get_SizeHigh(plSizeHigh: CValuesRef<*>?): Int = memScoped { get_SizeHigh(plSizeHigh?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiIFaxOutgoingArchive_21(ptr))
    fun Save(): Int = checkHresult(abiIFaxOutgoingArchive_22(ptr))
    fun GetMessages(lPrefetchSize: Int, pFaxOutgoingMessageIterator: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingArchive_23(ptr, lPrefetchSize, pFaxOutgoingMessageIterator))
    fun GetMessages(lPrefetchSize: Int, pFaxOutgoingMessageIterator: CValuesRef<*>?): Int = memScoped { GetMessages(lPrefetchSize, pFaxOutgoingMessageIterator?.getPointer(this)) }
    fun GetMessage(bstrMessageId: CPointer<*>?, pFaxOutgoingMessage: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingArchive_24(ptr, bstrMessageId, pFaxOutgoingMessage))
    fun GetMessage(bstrMessageId: CValuesRef<*>?, pFaxOutgoingMessage: CValuesRef<*>?): Int = memScoped { GetMessage(bstrMessageId?.getPointer(this), pFaxOutgoingMessage?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc9c28f40u, 0x8d80u, 0x4e53u, 0x810f9a79919b49fduL)
    }
}

interface IFaxOutgoingArchiveImpl : windows.win32.system.com.IDispatchImpl {
    fun get_UseArchive(pbUseArchive: COpaquePointer?): Int
    fun put_UseArchive(bUseArchive: Short): Int
    fun get_ArchiveFolder(pbstrArchiveFolder: COpaquePointer?): Int
    fun put_ArchiveFolder(bstrArchiveFolder: COpaquePointer?): Int
    fun get_SizeQuotaWarning(pbSizeQuotaWarning: COpaquePointer?): Int
    fun put_SizeQuotaWarning(bSizeQuotaWarning: Short): Int
    fun get_HighQuotaWaterMark(plHighQuotaWaterMark: COpaquePointer?): Int
    fun put_HighQuotaWaterMark(lHighQuotaWaterMark: Int): Int
    fun get_LowQuotaWaterMark(plLowQuotaWaterMark: COpaquePointer?): Int
    fun put_LowQuotaWaterMark(lLowQuotaWaterMark: Int): Int
    fun get_AgeLimit(plAgeLimit: COpaquePointer?): Int
    fun put_AgeLimit(lAgeLimit: Int): Int
    fun get_SizeLow(plSizeLow: COpaquePointer?): Int
    fun get_SizeHigh(plSizeHigh: COpaquePointer?): Int
    fun Refresh(): Int
    fun Save(): Int
    fun GetMessages(lPrefetchSize: Int, pFaxOutgoingMessageIterator: COpaquePointer?): Int
    fun GetMessage(bstrMessageId: COpaquePointer?, pFaxOutgoingMessage: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc9c28f40u, 0x8d80u, 0x4e53u, 0x810f9a79919b49fduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc9c28f40u, 0x8d80u, 0x4e53u, 0x810f9a79919b49fduL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingArchiveImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingArchiveImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingArchiveImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingArchiveImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingArchiveImpl).get_UseArchive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFaxOutgoingArchiveImpl).put_UseArchive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingArchiveImpl).get_ArchiveFolder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingArchiveImpl).put_ArchiveFolder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingArchiveImpl).get_SizeQuotaWarning(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFaxOutgoingArchiveImpl).put_SizeQuotaWarning(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingArchiveImpl).get_HighQuotaWaterMark(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxOutgoingArchiveImpl).put_HighQuotaWaterMark(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingArchiveImpl).get_LowQuotaWaterMark(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxOutgoingArchiveImpl).put_LowQuotaWaterMark(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingArchiveImpl).get_AgeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxOutgoingArchiveImpl).put_AgeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingArchiveImpl).get_SizeLow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingArchiveImpl).get_SizeHigh(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingArchiveImpl).Refresh() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingArchiveImpl).Save() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingArchiveImpl).GetMessages(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingArchiveImpl).GetMessage(a0, a1) } },
            ))
        }
    }
}

private fun abiIFaxOutgoingJob_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingJob_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingJob_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingJob_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingJob_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingJob_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingJob_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingJob_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingJob_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingJob_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingJob_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingJob_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingJob_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingJob_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingJob_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingJob_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingJob_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingJob_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingJob_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingJob_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingJob_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingJob_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingJob_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingJob_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingJob_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingJob_32(self: COpaquePointer?): Int = method(self, 32).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxOutgoingJob_33(self: COpaquePointer?): Int = method(self, 33).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxOutgoingJob_34(self: COpaquePointer?): Int = method(self, 34).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxOutgoingJob_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingJob_36(self: COpaquePointer?): Int = method(self, 36).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxOutgoingJob_37(self: COpaquePointer?): Int = method(self, 37).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IFaxOutgoingJob(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Subject(pbstrSubject: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingJob_7(ptr, pbstrSubject))
    fun get_Subject(pbstrSubject: CValuesRef<*>?): Int = memScoped { get_Subject(pbstrSubject?.getPointer(this)) }
    fun get_DocumentName(pbstrDocumentName: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingJob_8(ptr, pbstrDocumentName))
    fun get_DocumentName(pbstrDocumentName: CValuesRef<*>?): Int = memScoped { get_DocumentName(pbstrDocumentName?.getPointer(this)) }
    fun get_Pages(plPages: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingJob_9(ptr, plPages))
    fun get_Pages(plPages: CValuesRef<*>?): Int = memScoped { get_Pages(plPages?.getPointer(this)) }
    fun get_Size(plSize: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingJob_10(ptr, plSize))
    fun get_Size(plSize: CValuesRef<*>?): Int = memScoped { get_Size(plSize?.getPointer(this)) }
    fun get_SubmissionId(pbstrSubmissionId: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingJob_11(ptr, pbstrSubmissionId))
    fun get_SubmissionId(pbstrSubmissionId: CValuesRef<*>?): Int = memScoped { get_SubmissionId(pbstrSubmissionId?.getPointer(this)) }
    fun get_Id(pbstrId: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingJob_12(ptr, pbstrId))
    fun get_Id(pbstrId: CValuesRef<*>?): Int = memScoped { get_Id(pbstrId?.getPointer(this)) }
    fun get_OriginalScheduledTime(pdateOriginalScheduledTime: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingJob_13(ptr, pdateOriginalScheduledTime))
    fun get_OriginalScheduledTime(pdateOriginalScheduledTime: CValuesRef<*>?): Int = memScoped { get_OriginalScheduledTime(pdateOriginalScheduledTime?.getPointer(this)) }
    fun get_SubmissionTime(pdateSubmissionTime: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingJob_14(ptr, pdateSubmissionTime))
    fun get_SubmissionTime(pdateSubmissionTime: CValuesRef<*>?): Int = memScoped { get_SubmissionTime(pdateSubmissionTime?.getPointer(this)) }
    fun get_ReceiptType(pReceiptType: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingJob_15(ptr, pReceiptType))
    fun get_ReceiptType(pReceiptType: CValuesRef<*>?): Int = memScoped { get_ReceiptType(pReceiptType?.getPointer(this)) }
    fun get_Priority(pPriority: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingJob_16(ptr, pPriority))
    fun get_Priority(pPriority: CValuesRef<*>?): Int = memScoped { get_Priority(pPriority?.getPointer(this)) }
    fun get_Sender(ppFaxSender: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingJob_17(ptr, ppFaxSender))
    fun get_Sender(ppFaxSender: CValuesRef<*>?): Int = memScoped { get_Sender(ppFaxSender?.getPointer(this)) }
    fun get_Recipient(ppFaxRecipient: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingJob_18(ptr, ppFaxRecipient))
    fun get_Recipient(ppFaxRecipient: CValuesRef<*>?): Int = memScoped { get_Recipient(ppFaxRecipient?.getPointer(this)) }
    fun get_CurrentPage(plCurrentPage: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingJob_19(ptr, plCurrentPage))
    fun get_CurrentPage(plCurrentPage: CValuesRef<*>?): Int = memScoped { get_CurrentPage(plCurrentPage?.getPointer(this)) }
    fun get_DeviceId(plDeviceId: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingJob_20(ptr, plDeviceId))
    fun get_DeviceId(plDeviceId: CValuesRef<*>?): Int = memScoped { get_DeviceId(plDeviceId?.getPointer(this)) }
    fun get_Status(pStatus: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingJob_21(ptr, pStatus))
    fun get_Status(pStatus: CValuesRef<*>?): Int = memScoped { get_Status(pStatus?.getPointer(this)) }
    fun get_ExtendedStatusCode(pExtendedStatusCode: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingJob_22(ptr, pExtendedStatusCode))
    fun get_ExtendedStatusCode(pExtendedStatusCode: CValuesRef<*>?): Int = memScoped { get_ExtendedStatusCode(pExtendedStatusCode?.getPointer(this)) }
    fun get_ExtendedStatus(pbstrExtendedStatus: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingJob_23(ptr, pbstrExtendedStatus))
    fun get_ExtendedStatus(pbstrExtendedStatus: CValuesRef<*>?): Int = memScoped { get_ExtendedStatus(pbstrExtendedStatus?.getPointer(this)) }
    fun get_AvailableOperations(pAvailableOperations: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingJob_24(ptr, pAvailableOperations))
    fun get_AvailableOperations(pAvailableOperations: CValuesRef<*>?): Int = memScoped { get_AvailableOperations(pAvailableOperations?.getPointer(this)) }
    fun get_Retries(plRetries: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingJob_25(ptr, plRetries))
    fun get_Retries(plRetries: CValuesRef<*>?): Int = memScoped { get_Retries(plRetries?.getPointer(this)) }
    fun get_ScheduledTime(pdateScheduledTime: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingJob_26(ptr, pdateScheduledTime))
    fun get_ScheduledTime(pdateScheduledTime: CValuesRef<*>?): Int = memScoped { get_ScheduledTime(pdateScheduledTime?.getPointer(this)) }
    fun get_TransmissionStart(pdateTransmissionStart: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingJob_27(ptr, pdateTransmissionStart))
    fun get_TransmissionStart(pdateTransmissionStart: CValuesRef<*>?): Int = memScoped { get_TransmissionStart(pdateTransmissionStart?.getPointer(this)) }
    fun get_TransmissionEnd(pdateTransmissionEnd: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingJob_28(ptr, pdateTransmissionEnd))
    fun get_TransmissionEnd(pdateTransmissionEnd: CValuesRef<*>?): Int = memScoped { get_TransmissionEnd(pdateTransmissionEnd?.getPointer(this)) }
    fun get_CSID(pbstrCSID: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingJob_29(ptr, pbstrCSID))
    fun get_CSID(pbstrCSID: CValuesRef<*>?): Int = memScoped { get_CSID(pbstrCSID?.getPointer(this)) }
    fun get_TSID(pbstrTSID: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingJob_30(ptr, pbstrTSID))
    fun get_TSID(pbstrTSID: CValuesRef<*>?): Int = memScoped { get_TSID(pbstrTSID?.getPointer(this)) }
    fun get_GroupBroadcastReceipts(pbGroupBroadcastReceipts: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingJob_31(ptr, pbGroupBroadcastReceipts))
    fun get_GroupBroadcastReceipts(pbGroupBroadcastReceipts: CValuesRef<*>?): Int = memScoped { get_GroupBroadcastReceipts(pbGroupBroadcastReceipts?.getPointer(this)) }
    fun Pause(): Int = checkHresult(abiIFaxOutgoingJob_32(ptr))
    fun Resume(): Int = checkHresult(abiIFaxOutgoingJob_33(ptr))
    fun Restart(): Int = checkHresult(abiIFaxOutgoingJob_34(ptr))
    fun CopyTiff(bstrTiffPath: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingJob_35(ptr, bstrTiffPath))
    fun CopyTiff(bstrTiffPath: CValuesRef<*>?): Int = memScoped { CopyTiff(bstrTiffPath?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiIFaxOutgoingJob_36(ptr))
    fun Cancel(): Int = checkHresult(abiIFaxOutgoingJob_37(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6356daadu, 0x6614u, 0x4583u, 0xbf7a3ad67bbfc71cuL)
    }
}

interface IFaxOutgoingJobImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Subject(pbstrSubject: COpaquePointer?): Int
    fun get_DocumentName(pbstrDocumentName: COpaquePointer?): Int
    fun get_Pages(plPages: COpaquePointer?): Int
    fun get_Size(plSize: COpaquePointer?): Int
    fun get_SubmissionId(pbstrSubmissionId: COpaquePointer?): Int
    fun get_Id(pbstrId: COpaquePointer?): Int
    fun get_OriginalScheduledTime(pdateOriginalScheduledTime: COpaquePointer?): Int
    fun get_SubmissionTime(pdateSubmissionTime: COpaquePointer?): Int
    fun get_ReceiptType(pReceiptType: COpaquePointer?): Int
    fun get_Priority(pPriority: COpaquePointer?): Int
    fun get_Sender(ppFaxSender: COpaquePointer?): Int
    fun get_Recipient(ppFaxRecipient: COpaquePointer?): Int
    fun get_CurrentPage(plCurrentPage: COpaquePointer?): Int
    fun get_DeviceId(plDeviceId: COpaquePointer?): Int
    fun get_Status(pStatus: COpaquePointer?): Int
    fun get_ExtendedStatusCode(pExtendedStatusCode: COpaquePointer?): Int
    fun get_ExtendedStatus(pbstrExtendedStatus: COpaquePointer?): Int
    fun get_AvailableOperations(pAvailableOperations: COpaquePointer?): Int
    fun get_Retries(plRetries: COpaquePointer?): Int
    fun get_ScheduledTime(pdateScheduledTime: COpaquePointer?): Int
    fun get_TransmissionStart(pdateTransmissionStart: COpaquePointer?): Int
    fun get_TransmissionEnd(pdateTransmissionEnd: COpaquePointer?): Int
    fun get_CSID(pbstrCSID: COpaquePointer?): Int
    fun get_TSID(pbstrTSID: COpaquePointer?): Int
    fun get_GroupBroadcastReceipts(pbGroupBroadcastReceipts: COpaquePointer?): Int
    fun Pause(): Int
    fun Resume(): Int
    fun Restart(): Int
    fun CopyTiff(bstrTiffPath: COpaquePointer?): Int
    fun Refresh(): Int
    fun Cancel(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6356daadu, 0x6614u, 0x4583u, 0xbf7a3ad67bbfc71cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6356daadu, 0x6614u, 0x4583u, 0xbf7a3ad67bbfc71cuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).get_Subject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).get_DocumentName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).get_Pages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).get_Size(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).get_SubmissionId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).get_OriginalScheduledTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).get_SubmissionTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).get_ReceiptType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).get_Priority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).get_Sender(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).get_Recipient(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).get_CurrentPage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).get_DeviceId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).get_Status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).get_ExtendedStatusCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).get_ExtendedStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).get_AvailableOperations(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).get_Retries(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).get_ScheduledTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).get_TransmissionStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).get_TransmissionEnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).get_CSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).get_TSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).get_GroupBroadcastReceipts(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).Pause() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).Resume() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).Restart() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).CopyTiff(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).Refresh() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobImpl).Cancel() } },
            ))
        }
    }
}

private fun abiIFaxOutgoingJob2_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingJob2_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingJob2_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFaxOutgoingJob2(ptr: COpaquePointer) : IFaxOutgoingJob(ptr) {
    fun get_HasCoverPage(pbHasCoverPage: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingJob2_38(ptr, pbHasCoverPage))
    fun get_HasCoverPage(pbHasCoverPage: CValuesRef<*>?): Int = memScoped { get_HasCoverPage(pbHasCoverPage?.getPointer(this)) }
    fun get_ReceiptAddress(pbstrReceiptAddress: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingJob2_39(ptr, pbstrReceiptAddress))
    fun get_ReceiptAddress(pbstrReceiptAddress: CValuesRef<*>?): Int = memScoped { get_ReceiptAddress(pbstrReceiptAddress?.getPointer(this)) }
    fun get_ScheduleType(pScheduleType: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingJob2_40(ptr, pScheduleType))
    fun get_ScheduleType(pScheduleType: CValuesRef<*>?): Int = memScoped { get_ScheduleType(pScheduleType?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x418a8d96u, 0x59a0u, 0x4789u, 0xb176edf3dc8fa8f7uL)
    }
}

interface IFaxOutgoingJob2Impl : IFaxOutgoingJobImpl {
    fun get_HasCoverPage(pbHasCoverPage: COpaquePointer?): Int
    fun get_ReceiptAddress(pbstrReceiptAddress: COpaquePointer?): Int
    fun get_ScheduleType(pScheduleType: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x418a8d96u, 0x59a0u, 0x4789u, 0xb176edf3dc8fa8f7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x418a8d96u, 0x59a0u, 0x4789u, 0xb176edf3dc8fa8f7uL), guidOf(0x6356daadu, 0x6614u, 0x4583u, 0xbf7a3ad67bbfc71cuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).get_Subject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).get_DocumentName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).get_Pages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).get_Size(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).get_SubmissionId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).get_OriginalScheduledTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).get_SubmissionTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).get_ReceiptType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).get_Priority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).get_Sender(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).get_Recipient(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).get_CurrentPage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).get_DeviceId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).get_Status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).get_ExtendedStatusCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).get_ExtendedStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).get_AvailableOperations(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).get_Retries(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).get_ScheduledTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).get_TransmissionStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).get_TransmissionEnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).get_CSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).get_TSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).get_GroupBroadcastReceipts(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).Pause() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).Resume() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).Restart() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).CopyTiff(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).Refresh() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).Cancel() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).get_HasCoverPage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).get_ReceiptAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJob2Impl).get_ScheduleType(a0) } },
            ))
        }
    }
}

private fun abiIFaxOutgoingJobs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingJobs_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIFaxOutgoingJobs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFaxOutgoingJobs(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(ppUnk: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingJobs_7(ptr, ppUnk))
    fun get__NewEnum(ppUnk: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppUnk?.getPointer(this)) }
    fun get_Item(vIndex: CValue<windows.win32.system.variant.VARIANT>, pFaxOutgoingJob: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingJobs_8(ptr, vIndex, pFaxOutgoingJob))
    fun get_Item(vIndex: CValue<windows.win32.system.variant.VARIANT>, pFaxOutgoingJob: CValuesRef<*>?): Int = memScoped { get_Item(vIndex, pFaxOutgoingJob?.getPointer(this)) }
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingJobs_9(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c56d8e6u, 0x8c2fu, 0x4573u, 0x944ce505f8f5aeeduL)
    }
}

interface IFaxOutgoingJobsImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(ppUnk: COpaquePointer?): Int
    fun get_Count(plCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c56d8e6u, 0x8c2fu, 0x4573u, 0x944ce505f8f5aeeduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2c56d8e6u, 0x8c2fu, 0x4573u, 0x944ce505f8f5aeeduL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobsImpl).get__NewEnum(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingJobsImpl).get_Count(a0) } },
            ))
        }
    }
}

private fun abiIFaxOutgoingMessage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingMessage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingMessage_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingMessage_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingMessage_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingMessage_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingMessage_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingMessage_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingMessage_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingMessage_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingMessage_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingMessage_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingMessage_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingMessage_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingMessage_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingMessage_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingMessage_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingMessage_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingMessage_25(self: COpaquePointer?): Int = method(self, 25).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IFaxOutgoingMessage(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_SubmissionId(pbstrSubmissionId: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingMessage_7(ptr, pbstrSubmissionId))
    fun get_SubmissionId(pbstrSubmissionId: CValuesRef<*>?): Int = memScoped { get_SubmissionId(pbstrSubmissionId?.getPointer(this)) }
    fun get_Id(pbstrId: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingMessage_8(ptr, pbstrId))
    fun get_Id(pbstrId: CValuesRef<*>?): Int = memScoped { get_Id(pbstrId?.getPointer(this)) }
    fun get_Subject(pbstrSubject: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingMessage_9(ptr, pbstrSubject))
    fun get_Subject(pbstrSubject: CValuesRef<*>?): Int = memScoped { get_Subject(pbstrSubject?.getPointer(this)) }
    fun get_DocumentName(pbstrDocumentName: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingMessage_10(ptr, pbstrDocumentName))
    fun get_DocumentName(pbstrDocumentName: CValuesRef<*>?): Int = memScoped { get_DocumentName(pbstrDocumentName?.getPointer(this)) }
    fun get_Retries(plRetries: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingMessage_11(ptr, plRetries))
    fun get_Retries(plRetries: CValuesRef<*>?): Int = memScoped { get_Retries(plRetries?.getPointer(this)) }
    fun get_Pages(plPages: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingMessage_12(ptr, plPages))
    fun get_Pages(plPages: CValuesRef<*>?): Int = memScoped { get_Pages(plPages?.getPointer(this)) }
    fun get_Size(plSize: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingMessage_13(ptr, plSize))
    fun get_Size(plSize: CValuesRef<*>?): Int = memScoped { get_Size(plSize?.getPointer(this)) }
    fun get_OriginalScheduledTime(pdateOriginalScheduledTime: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingMessage_14(ptr, pdateOriginalScheduledTime))
    fun get_OriginalScheduledTime(pdateOriginalScheduledTime: CValuesRef<*>?): Int = memScoped { get_OriginalScheduledTime(pdateOriginalScheduledTime?.getPointer(this)) }
    fun get_SubmissionTime(pdateSubmissionTime: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingMessage_15(ptr, pdateSubmissionTime))
    fun get_SubmissionTime(pdateSubmissionTime: CValuesRef<*>?): Int = memScoped { get_SubmissionTime(pdateSubmissionTime?.getPointer(this)) }
    fun get_Priority(pPriority: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingMessage_16(ptr, pPriority))
    fun get_Priority(pPriority: CValuesRef<*>?): Int = memScoped { get_Priority(pPriority?.getPointer(this)) }
    fun get_Sender(ppFaxSender: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingMessage_17(ptr, ppFaxSender))
    fun get_Sender(ppFaxSender: CValuesRef<*>?): Int = memScoped { get_Sender(ppFaxSender?.getPointer(this)) }
    fun get_Recipient(ppFaxRecipient: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingMessage_18(ptr, ppFaxRecipient))
    fun get_Recipient(ppFaxRecipient: CValuesRef<*>?): Int = memScoped { get_Recipient(ppFaxRecipient?.getPointer(this)) }
    fun get_DeviceName(pbstrDeviceName: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingMessage_19(ptr, pbstrDeviceName))
    fun get_DeviceName(pbstrDeviceName: CValuesRef<*>?): Int = memScoped { get_DeviceName(pbstrDeviceName?.getPointer(this)) }
    fun get_TransmissionStart(pdateTransmissionStart: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingMessage_20(ptr, pdateTransmissionStart))
    fun get_TransmissionStart(pdateTransmissionStart: CValuesRef<*>?): Int = memScoped { get_TransmissionStart(pdateTransmissionStart?.getPointer(this)) }
    fun get_TransmissionEnd(pdateTransmissionEnd: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingMessage_21(ptr, pdateTransmissionEnd))
    fun get_TransmissionEnd(pdateTransmissionEnd: CValuesRef<*>?): Int = memScoped { get_TransmissionEnd(pdateTransmissionEnd?.getPointer(this)) }
    fun get_CSID(pbstrCSID: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingMessage_22(ptr, pbstrCSID))
    fun get_CSID(pbstrCSID: CValuesRef<*>?): Int = memScoped { get_CSID(pbstrCSID?.getPointer(this)) }
    fun get_TSID(pbstrTSID: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingMessage_23(ptr, pbstrTSID))
    fun get_TSID(pbstrTSID: CValuesRef<*>?): Int = memScoped { get_TSID(pbstrTSID?.getPointer(this)) }
    fun CopyTiff(bstrTiffPath: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingMessage_24(ptr, bstrTiffPath))
    fun CopyTiff(bstrTiffPath: CValuesRef<*>?): Int = memScoped { CopyTiff(bstrTiffPath?.getPointer(this)) }
    fun Delete(): Int = checkHresult(abiIFaxOutgoingMessage_25(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0ea35deu, 0xcaa5u, 0x4a7cu, 0x82c72b60ba5f2be2uL)
    }
}

interface IFaxOutgoingMessageImpl : windows.win32.system.com.IDispatchImpl {
    fun get_SubmissionId(pbstrSubmissionId: COpaquePointer?): Int
    fun get_Id(pbstrId: COpaquePointer?): Int
    fun get_Subject(pbstrSubject: COpaquePointer?): Int
    fun get_DocumentName(pbstrDocumentName: COpaquePointer?): Int
    fun get_Retries(plRetries: COpaquePointer?): Int
    fun get_Pages(plPages: COpaquePointer?): Int
    fun get_Size(plSize: COpaquePointer?): Int
    fun get_OriginalScheduledTime(pdateOriginalScheduledTime: COpaquePointer?): Int
    fun get_SubmissionTime(pdateSubmissionTime: COpaquePointer?): Int
    fun get_Priority(pPriority: COpaquePointer?): Int
    fun get_Sender(ppFaxSender: COpaquePointer?): Int
    fun get_Recipient(ppFaxRecipient: COpaquePointer?): Int
    fun get_DeviceName(pbstrDeviceName: COpaquePointer?): Int
    fun get_TransmissionStart(pdateTransmissionStart: COpaquePointer?): Int
    fun get_TransmissionEnd(pdateTransmissionEnd: COpaquePointer?): Int
    fun get_CSID(pbstrCSID: COpaquePointer?): Int
    fun get_TSID(pbstrTSID: COpaquePointer?): Int
    fun CopyTiff(bstrTiffPath: COpaquePointer?): Int
    fun Delete(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0ea35deu, 0xcaa5u, 0x4a7cu, 0x82c72b60ba5f2be2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf0ea35deu, 0xcaa5u, 0x4a7cu, 0x82c72b60ba5f2be2uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessageImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessageImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessageImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessageImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessageImpl).get_SubmissionId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessageImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessageImpl).get_Subject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessageImpl).get_DocumentName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessageImpl).get_Retries(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessageImpl).get_Pages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessageImpl).get_Size(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessageImpl).get_OriginalScheduledTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessageImpl).get_SubmissionTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessageImpl).get_Priority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessageImpl).get_Sender(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessageImpl).get_Recipient(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessageImpl).get_DeviceName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessageImpl).get_TransmissionStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessageImpl).get_TransmissionEnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessageImpl).get_CSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessageImpl).get_TSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessageImpl).CopyTiff(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessageImpl).Delete() } },
            ))
        }
    }
}

private fun abiIFaxOutgoingMessage2_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingMessage2_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingMessage2_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingMessage2_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingMessage2_30(self: COpaquePointer?, a0: Short): Int = method(self, 30).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFaxOutgoingMessage2_31(self: COpaquePointer?): Int = method(self, 31).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxOutgoingMessage2_32(self: COpaquePointer?): Int = method(self, 32).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IFaxOutgoingMessage2(ptr: COpaquePointer) : IFaxOutgoingMessage(ptr) {
    fun get_HasCoverPage(pbHasCoverPage: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingMessage2_26(ptr, pbHasCoverPage))
    fun get_HasCoverPage(pbHasCoverPage: CValuesRef<*>?): Int = memScoped { get_HasCoverPage(pbHasCoverPage?.getPointer(this)) }
    fun get_ReceiptType(pReceiptType: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingMessage2_27(ptr, pReceiptType))
    fun get_ReceiptType(pReceiptType: CValuesRef<*>?): Int = memScoped { get_ReceiptType(pReceiptType?.getPointer(this)) }
    fun get_ReceiptAddress(pbstrReceiptAddress: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingMessage2_28(ptr, pbstrReceiptAddress))
    fun get_ReceiptAddress(pbstrReceiptAddress: CValuesRef<*>?): Int = memScoped { get_ReceiptAddress(pbstrReceiptAddress?.getPointer(this)) }
    fun get_Read(pbRead: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingMessage2_29(ptr, pbRead))
    fun get_Read(pbRead: CValuesRef<*>?): Int = memScoped { get_Read(pbRead?.getPointer(this)) }
    fun put_Read(bRead: Short): Int = checkHresult(abiIFaxOutgoingMessage2_30(ptr, bRead))
    fun Save(): Int = checkHresult(abiIFaxOutgoingMessage2_31(ptr))
    fun Refresh(): Int = checkHresult(abiIFaxOutgoingMessage2_32(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb37df687u, 0xbc88u, 0x4b46u, 0xb3beb458b3ea9e7fuL)
    }
}

interface IFaxOutgoingMessage2Impl : IFaxOutgoingMessageImpl {
    fun get_HasCoverPage(pbHasCoverPage: COpaquePointer?): Int
    fun get_ReceiptType(pReceiptType: COpaquePointer?): Int
    fun get_ReceiptAddress(pbstrReceiptAddress: COpaquePointer?): Int
    fun get_Read(pbRead: COpaquePointer?): Int
    fun put_Read(bRead: Short): Int
    fun Save(): Int
    fun Refresh(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb37df687u, 0xbc88u, 0x4b46u, 0xb3beb458b3ea9e7fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb37df687u, 0xbc88u, 0x4b46u, 0xb3beb458b3ea9e7fuL), guidOf(0xf0ea35deu, 0xcaa5u, 0x4a7cu, 0x82c72b60ba5f2be2uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessage2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessage2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessage2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessage2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessage2Impl).get_SubmissionId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessage2Impl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessage2Impl).get_Subject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessage2Impl).get_DocumentName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessage2Impl).get_Retries(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessage2Impl).get_Pages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessage2Impl).get_Size(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessage2Impl).get_OriginalScheduledTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessage2Impl).get_SubmissionTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessage2Impl).get_Priority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessage2Impl).get_Sender(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessage2Impl).get_Recipient(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessage2Impl).get_DeviceName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessage2Impl).get_TransmissionStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessage2Impl).get_TransmissionEnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessage2Impl).get_CSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessage2Impl).get_TSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessage2Impl).CopyTiff(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessage2Impl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessage2Impl).get_HasCoverPage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessage2Impl).get_ReceiptType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessage2Impl).get_ReceiptAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessage2Impl).get_Read(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFaxOutgoingMessage2Impl).put_Read(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessage2Impl).Save() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessage2Impl).Refresh() } },
            ))
        }
    }
}

private fun abiIFaxOutgoingMessageIterator_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingMessageIterator_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingMessageIterator_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingMessageIterator_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxOutgoingMessageIterator_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxOutgoingMessageIterator_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IFaxOutgoingMessageIterator(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Message(pFaxOutgoingMessage: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingMessageIterator_7(ptr, pFaxOutgoingMessage))
    fun get_Message(pFaxOutgoingMessage: CValuesRef<*>?): Int = memScoped { get_Message(pFaxOutgoingMessage?.getPointer(this)) }
    fun get_AtEOF(pbEOF: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingMessageIterator_8(ptr, pbEOF))
    fun get_AtEOF(pbEOF: CValuesRef<*>?): Int = memScoped { get_AtEOF(pbEOF?.getPointer(this)) }
    fun get_PrefetchSize(plPrefetchSize: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingMessageIterator_9(ptr, plPrefetchSize))
    fun get_PrefetchSize(plPrefetchSize: CValuesRef<*>?): Int = memScoped { get_PrefetchSize(plPrefetchSize?.getPointer(this)) }
    fun put_PrefetchSize(lPrefetchSize: Int): Int = checkHresult(abiIFaxOutgoingMessageIterator_10(ptr, lPrefetchSize))
    fun MoveFirst(): Int = checkHresult(abiIFaxOutgoingMessageIterator_11(ptr))
    fun MoveNext(): Int = checkHresult(abiIFaxOutgoingMessageIterator_12(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf5ec5d4fu, 0xb840u, 0x432fu, 0x9980112fe42a9b7auL)
    }
}

interface IFaxOutgoingMessageIteratorImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Message(pFaxOutgoingMessage: COpaquePointer?): Int
    fun get_AtEOF(pbEOF: COpaquePointer?): Int
    fun get_PrefetchSize(plPrefetchSize: COpaquePointer?): Int
    fun put_PrefetchSize(lPrefetchSize: Int): Int
    fun MoveFirst(): Int
    fun MoveNext(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf5ec5d4fu, 0xb840u, 0x432fu, 0x9980112fe42a9b7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf5ec5d4fu, 0xb840u, 0x432fu, 0x9980112fe42a9b7auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessageIteratorImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessageIteratorImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessageIteratorImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessageIteratorImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessageIteratorImpl).get_Message(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessageIteratorImpl).get_AtEOF(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessageIteratorImpl).get_PrefetchSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxOutgoingMessageIteratorImpl).put_PrefetchSize(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessageIteratorImpl).MoveFirst() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingMessageIteratorImpl).MoveNext() } },
            ))
        }
    }
}

private fun abiIFaxOutgoingQueue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingQueue_8(self: COpaquePointer?, a0: Short): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFaxOutgoingQueue_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingQueue_10(self: COpaquePointer?, a0: Short): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFaxOutgoingQueue_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingQueue_12(self: COpaquePointer?, a0: Short): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFaxOutgoingQueue_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingQueue_14(self: COpaquePointer?, a0: Short): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFaxOutgoingQueue_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingQueue_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxOutgoingQueue_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingQueue_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxOutgoingQueue_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingQueue_20(self: COpaquePointer?, a0: Double): Int = method(self, 20).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIFaxOutgoingQueue_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingQueue_22(self: COpaquePointer?, a0: Double): Int = method(self, 22).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIFaxOutgoingQueue_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingQueue_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxOutgoingQueue_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingQueue_26(self: COpaquePointer?, a0: Short): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFaxOutgoingQueue_27(self: COpaquePointer?): Int = method(self, 27).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxOutgoingQueue_28(self: COpaquePointer?): Int = method(self, 28).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxOutgoingQueue_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxOutgoingQueue_30(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IFaxOutgoingQueue(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Blocked(pbBlocked: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingQueue_7(ptr, pbBlocked))
    fun get_Blocked(pbBlocked: CValuesRef<*>?): Int = memScoped { get_Blocked(pbBlocked?.getPointer(this)) }
    fun put_Blocked(bBlocked: Short): Int = checkHresult(abiIFaxOutgoingQueue_8(ptr, bBlocked))
    fun get_Paused(pbPaused: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingQueue_9(ptr, pbPaused))
    fun get_Paused(pbPaused: CValuesRef<*>?): Int = memScoped { get_Paused(pbPaused?.getPointer(this)) }
    fun put_Paused(bPaused: Short): Int = checkHresult(abiIFaxOutgoingQueue_10(ptr, bPaused))
    fun get_AllowPersonalCoverPages(pbAllowPersonalCoverPages: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingQueue_11(ptr, pbAllowPersonalCoverPages))
    fun get_AllowPersonalCoverPages(pbAllowPersonalCoverPages: CValuesRef<*>?): Int = memScoped { get_AllowPersonalCoverPages(pbAllowPersonalCoverPages?.getPointer(this)) }
    fun put_AllowPersonalCoverPages(bAllowPersonalCoverPages: Short): Int = checkHresult(abiIFaxOutgoingQueue_12(ptr, bAllowPersonalCoverPages))
    fun get_UseDeviceTSID(pbUseDeviceTSID: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingQueue_13(ptr, pbUseDeviceTSID))
    fun get_UseDeviceTSID(pbUseDeviceTSID: CValuesRef<*>?): Int = memScoped { get_UseDeviceTSID(pbUseDeviceTSID?.getPointer(this)) }
    fun put_UseDeviceTSID(bUseDeviceTSID: Short): Int = checkHresult(abiIFaxOutgoingQueue_14(ptr, bUseDeviceTSID))
    fun get_Retries(plRetries: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingQueue_15(ptr, plRetries))
    fun get_Retries(plRetries: CValuesRef<*>?): Int = memScoped { get_Retries(plRetries?.getPointer(this)) }
    fun put_Retries(lRetries: Int): Int = checkHresult(abiIFaxOutgoingQueue_16(ptr, lRetries))
    fun get_RetryDelay(plRetryDelay: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingQueue_17(ptr, plRetryDelay))
    fun get_RetryDelay(plRetryDelay: CValuesRef<*>?): Int = memScoped { get_RetryDelay(plRetryDelay?.getPointer(this)) }
    fun put_RetryDelay(lRetryDelay: Int): Int = checkHresult(abiIFaxOutgoingQueue_18(ptr, lRetryDelay))
    fun get_DiscountRateStart(pdateDiscountRateStart: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingQueue_19(ptr, pdateDiscountRateStart))
    fun get_DiscountRateStart(pdateDiscountRateStart: CValuesRef<*>?): Int = memScoped { get_DiscountRateStart(pdateDiscountRateStart?.getPointer(this)) }
    fun put_DiscountRateStart(dateDiscountRateStart: Double): Int = checkHresult(abiIFaxOutgoingQueue_20(ptr, dateDiscountRateStart))
    fun get_DiscountRateEnd(pdateDiscountRateEnd: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingQueue_21(ptr, pdateDiscountRateEnd))
    fun get_DiscountRateEnd(pdateDiscountRateEnd: CValuesRef<*>?): Int = memScoped { get_DiscountRateEnd(pdateDiscountRateEnd?.getPointer(this)) }
    fun put_DiscountRateEnd(dateDiscountRateEnd: Double): Int = checkHresult(abiIFaxOutgoingQueue_22(ptr, dateDiscountRateEnd))
    fun get_AgeLimit(plAgeLimit: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingQueue_23(ptr, plAgeLimit))
    fun get_AgeLimit(plAgeLimit: CValuesRef<*>?): Int = memScoped { get_AgeLimit(plAgeLimit?.getPointer(this)) }
    fun put_AgeLimit(lAgeLimit: Int): Int = checkHresult(abiIFaxOutgoingQueue_24(ptr, lAgeLimit))
    fun get_Branding(pbBranding: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingQueue_25(ptr, pbBranding))
    fun get_Branding(pbBranding: CValuesRef<*>?): Int = memScoped { get_Branding(pbBranding?.getPointer(this)) }
    fun put_Branding(bBranding: Short): Int = checkHresult(abiIFaxOutgoingQueue_26(ptr, bBranding))
    fun Refresh(): Int = checkHresult(abiIFaxOutgoingQueue_27(ptr))
    fun Save(): Int = checkHresult(abiIFaxOutgoingQueue_28(ptr))
    fun GetJobs(pFaxOutgoingJobs: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingQueue_29(ptr, pFaxOutgoingJobs))
    fun GetJobs(pFaxOutgoingJobs: CValuesRef<*>?): Int = memScoped { GetJobs(pFaxOutgoingJobs?.getPointer(this)) }
    fun GetJob(bstrJobId: CPointer<*>?, pFaxOutgoingJob: CPointer<*>?): Int = checkHresult(abiIFaxOutgoingQueue_30(ptr, bstrJobId, pFaxOutgoingJob))
    fun GetJob(bstrJobId: CValuesRef<*>?, pFaxOutgoingJob: CValuesRef<*>?): Int = memScoped { GetJob(bstrJobId?.getPointer(this), pFaxOutgoingJob?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80b1df24u, 0xd9acu, 0x4333u, 0xb373487cedc80ce5uL)
    }
}

interface IFaxOutgoingQueueImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Blocked(pbBlocked: COpaquePointer?): Int
    fun put_Blocked(bBlocked: Short): Int
    fun get_Paused(pbPaused: COpaquePointer?): Int
    fun put_Paused(bPaused: Short): Int
    fun get_AllowPersonalCoverPages(pbAllowPersonalCoverPages: COpaquePointer?): Int
    fun put_AllowPersonalCoverPages(bAllowPersonalCoverPages: Short): Int
    fun get_UseDeviceTSID(pbUseDeviceTSID: COpaquePointer?): Int
    fun put_UseDeviceTSID(bUseDeviceTSID: Short): Int
    fun get_Retries(plRetries: COpaquePointer?): Int
    fun put_Retries(lRetries: Int): Int
    fun get_RetryDelay(plRetryDelay: COpaquePointer?): Int
    fun put_RetryDelay(lRetryDelay: Int): Int
    fun get_DiscountRateStart(pdateDiscountRateStart: COpaquePointer?): Int
    fun put_DiscountRateStart(dateDiscountRateStart: Double): Int
    fun get_DiscountRateEnd(pdateDiscountRateEnd: COpaquePointer?): Int
    fun put_DiscountRateEnd(dateDiscountRateEnd: Double): Int
    fun get_AgeLimit(plAgeLimit: COpaquePointer?): Int
    fun put_AgeLimit(lAgeLimit: Int): Int
    fun get_Branding(pbBranding: COpaquePointer?): Int
    fun put_Branding(bBranding: Short): Int
    fun Refresh(): Int
    fun Save(): Int
    fun GetJobs(pFaxOutgoingJobs: COpaquePointer?): Int
    fun GetJob(bstrJobId: COpaquePointer?, pFaxOutgoingJob: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80b1df24u, 0xd9acu, 0x4333u, 0xb373487cedc80ce5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x80b1df24u, 0xd9acu, 0x4333u, 0xb373487cedc80ce5uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingQueueImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingQueueImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingQueueImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingQueueImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingQueueImpl).get_Blocked(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFaxOutgoingQueueImpl).put_Blocked(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingQueueImpl).get_Paused(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFaxOutgoingQueueImpl).put_Paused(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingQueueImpl).get_AllowPersonalCoverPages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFaxOutgoingQueueImpl).put_AllowPersonalCoverPages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingQueueImpl).get_UseDeviceTSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFaxOutgoingQueueImpl).put_UseDeviceTSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingQueueImpl).get_Retries(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxOutgoingQueueImpl).put_Retries(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingQueueImpl).get_RetryDelay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxOutgoingQueueImpl).put_RetryDelay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingQueueImpl).get_DiscountRateStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IFaxOutgoingQueueImpl).put_DiscountRateStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingQueueImpl).get_DiscountRateEnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IFaxOutgoingQueueImpl).put_DiscountRateEnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingQueueImpl).get_AgeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxOutgoingQueueImpl).put_AgeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingQueueImpl).get_Branding(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFaxOutgoingQueueImpl).put_Branding(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingQueueImpl).Refresh() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingQueueImpl).Save() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingQueueImpl).GetJobs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFaxOutgoingQueueImpl).GetJob(a0, a1) } },
            ))
        }
    }
}

private fun abiIFaxReceiptOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxReceiptOptions_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxReceiptOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxReceiptOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxReceiptOptions_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxReceiptOptions_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxReceiptOptions_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxReceiptOptions_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxReceiptOptions_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxReceiptOptions_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxReceiptOptions_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxReceiptOptions_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxReceiptOptions_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxReceiptOptions_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxReceiptOptions_21(self: COpaquePointer?): Int = method(self, 21).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxReceiptOptions_22(self: COpaquePointer?): Int = method(self, 22).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxReceiptOptions_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxReceiptOptions_24(self: COpaquePointer?, a0: Short): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IFaxReceiptOptions(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_AuthenticationType(pType: CPointer<*>?): Int = checkHresult(abiIFaxReceiptOptions_7(ptr, pType))
    fun get_AuthenticationType(pType: CValuesRef<*>?): Int = memScoped { get_AuthenticationType(pType?.getPointer(this)) }
    fun put_AuthenticationType(Type: Int): Int = checkHresult(abiIFaxReceiptOptions_8(ptr, Type))
    fun get_SMTPServer(pbstrSMTPServer: CPointer<*>?): Int = checkHresult(abiIFaxReceiptOptions_9(ptr, pbstrSMTPServer))
    fun get_SMTPServer(pbstrSMTPServer: CValuesRef<*>?): Int = memScoped { get_SMTPServer(pbstrSMTPServer?.getPointer(this)) }
    fun put_SMTPServer(bstrSMTPServer: CPointer<*>?): Int = checkHresult(abiIFaxReceiptOptions_10(ptr, bstrSMTPServer))
    fun put_SMTPServer(bstrSMTPServer: CValuesRef<*>?): Int = memScoped { put_SMTPServer(bstrSMTPServer?.getPointer(this)) }
    fun get_SMTPPort(plSMTPPort: CPointer<*>?): Int = checkHresult(abiIFaxReceiptOptions_11(ptr, plSMTPPort))
    fun get_SMTPPort(plSMTPPort: CValuesRef<*>?): Int = memScoped { get_SMTPPort(plSMTPPort?.getPointer(this)) }
    fun put_SMTPPort(lSMTPPort: Int): Int = checkHresult(abiIFaxReceiptOptions_12(ptr, lSMTPPort))
    fun get_SMTPSender(pbstrSMTPSender: CPointer<*>?): Int = checkHresult(abiIFaxReceiptOptions_13(ptr, pbstrSMTPSender))
    fun get_SMTPSender(pbstrSMTPSender: CValuesRef<*>?): Int = memScoped { get_SMTPSender(pbstrSMTPSender?.getPointer(this)) }
    fun put_SMTPSender(bstrSMTPSender: CPointer<*>?): Int = checkHresult(abiIFaxReceiptOptions_14(ptr, bstrSMTPSender))
    fun put_SMTPSender(bstrSMTPSender: CValuesRef<*>?): Int = memScoped { put_SMTPSender(bstrSMTPSender?.getPointer(this)) }
    fun get_SMTPUser(pbstrSMTPUser: CPointer<*>?): Int = checkHresult(abiIFaxReceiptOptions_15(ptr, pbstrSMTPUser))
    fun get_SMTPUser(pbstrSMTPUser: CValuesRef<*>?): Int = memScoped { get_SMTPUser(pbstrSMTPUser?.getPointer(this)) }
    fun put_SMTPUser(bstrSMTPUser: CPointer<*>?): Int = checkHresult(abiIFaxReceiptOptions_16(ptr, bstrSMTPUser))
    fun put_SMTPUser(bstrSMTPUser: CValuesRef<*>?): Int = memScoped { put_SMTPUser(bstrSMTPUser?.getPointer(this)) }
    fun get_AllowedReceipts(pAllowedReceipts: CPointer<*>?): Int = checkHresult(abiIFaxReceiptOptions_17(ptr, pAllowedReceipts))
    fun get_AllowedReceipts(pAllowedReceipts: CValuesRef<*>?): Int = memScoped { get_AllowedReceipts(pAllowedReceipts?.getPointer(this)) }
    fun put_AllowedReceipts(AllowedReceipts: Int): Int = checkHresult(abiIFaxReceiptOptions_18(ptr, AllowedReceipts))
    fun get_SMTPPassword(pbstrSMTPPassword: CPointer<*>?): Int = checkHresult(abiIFaxReceiptOptions_19(ptr, pbstrSMTPPassword))
    fun get_SMTPPassword(pbstrSMTPPassword: CValuesRef<*>?): Int = memScoped { get_SMTPPassword(pbstrSMTPPassword?.getPointer(this)) }
    fun put_SMTPPassword(bstrSMTPPassword: CPointer<*>?): Int = checkHresult(abiIFaxReceiptOptions_20(ptr, bstrSMTPPassword))
    fun put_SMTPPassword(bstrSMTPPassword: CValuesRef<*>?): Int = memScoped { put_SMTPPassword(bstrSMTPPassword?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiIFaxReceiptOptions_21(ptr))
    fun Save(): Int = checkHresult(abiIFaxReceiptOptions_22(ptr))
    fun get_UseForInboundRouting(pbUseForInboundRouting: CPointer<*>?): Int = checkHresult(abiIFaxReceiptOptions_23(ptr, pbUseForInboundRouting))
    fun get_UseForInboundRouting(pbUseForInboundRouting: CValuesRef<*>?): Int = memScoped { get_UseForInboundRouting(pbUseForInboundRouting?.getPointer(this)) }
    fun put_UseForInboundRouting(bUseForInboundRouting: Short): Int = checkHresult(abiIFaxReceiptOptions_24(ptr, bUseForInboundRouting))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x378efaebu, 0x5fcbu, 0x4afbu, 0xb2eee16e80614487uL)
    }
}

interface IFaxReceiptOptionsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_AuthenticationType(pType: COpaquePointer?): Int
    fun put_AuthenticationType(Type: Int): Int
    fun get_SMTPServer(pbstrSMTPServer: COpaquePointer?): Int
    fun put_SMTPServer(bstrSMTPServer: COpaquePointer?): Int
    fun get_SMTPPort(plSMTPPort: COpaquePointer?): Int
    fun put_SMTPPort(lSMTPPort: Int): Int
    fun get_SMTPSender(pbstrSMTPSender: COpaquePointer?): Int
    fun put_SMTPSender(bstrSMTPSender: COpaquePointer?): Int
    fun get_SMTPUser(pbstrSMTPUser: COpaquePointer?): Int
    fun put_SMTPUser(bstrSMTPUser: COpaquePointer?): Int
    fun get_AllowedReceipts(pAllowedReceipts: COpaquePointer?): Int
    fun put_AllowedReceipts(AllowedReceipts: Int): Int
    fun get_SMTPPassword(pbstrSMTPPassword: COpaquePointer?): Int
    fun put_SMTPPassword(bstrSMTPPassword: COpaquePointer?): Int
    fun Refresh(): Int
    fun Save(): Int
    fun get_UseForInboundRouting(pbUseForInboundRouting: COpaquePointer?): Int
    fun put_UseForInboundRouting(bUseForInboundRouting: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x378efaebu, 0x5fcbu, 0x4afbu, 0xb2eee16e80614487uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x378efaebu, 0x5fcbu, 0x4afbu, 0xb2eee16e80614487uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxReceiptOptionsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxReceiptOptionsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxReceiptOptionsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxReceiptOptionsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxReceiptOptionsImpl).get_AuthenticationType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxReceiptOptionsImpl).put_AuthenticationType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxReceiptOptionsImpl).get_SMTPServer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxReceiptOptionsImpl).put_SMTPServer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxReceiptOptionsImpl).get_SMTPPort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxReceiptOptionsImpl).put_SMTPPort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxReceiptOptionsImpl).get_SMTPSender(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxReceiptOptionsImpl).put_SMTPSender(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxReceiptOptionsImpl).get_SMTPUser(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxReceiptOptionsImpl).put_SMTPUser(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxReceiptOptionsImpl).get_AllowedReceipts(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxReceiptOptionsImpl).put_AllowedReceipts(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxReceiptOptionsImpl).get_SMTPPassword(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxReceiptOptionsImpl).put_SMTPPassword(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxReceiptOptionsImpl).Refresh() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxReceiptOptionsImpl).Save() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxReceiptOptionsImpl).get_UseForInboundRouting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFaxReceiptOptionsImpl).put_UseForInboundRouting(a0) } },
            ))
        }
    }
}

private fun abiIFaxRecipient_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxRecipient_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxRecipient_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxRecipient_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFaxRecipient(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_FaxNumber(pbstrFaxNumber: CPointer<*>?): Int = checkHresult(abiIFaxRecipient_7(ptr, pbstrFaxNumber))
    fun get_FaxNumber(pbstrFaxNumber: CValuesRef<*>?): Int = memScoped { get_FaxNumber(pbstrFaxNumber?.getPointer(this)) }
    fun put_FaxNumber(bstrFaxNumber: CPointer<*>?): Int = checkHresult(abiIFaxRecipient_8(ptr, bstrFaxNumber))
    fun put_FaxNumber(bstrFaxNumber: CValuesRef<*>?): Int = memScoped { put_FaxNumber(bstrFaxNumber?.getPointer(this)) }
    fun get_Name(pbstrName: CPointer<*>?): Int = checkHresult(abiIFaxRecipient_9(ptr, pbstrName))
    fun get_Name(pbstrName: CValuesRef<*>?): Int = memScoped { get_Name(pbstrName?.getPointer(this)) }
    fun put_Name(bstrName: CPointer<*>?): Int = checkHresult(abiIFaxRecipient_10(ptr, bstrName))
    fun put_Name(bstrName: CValuesRef<*>?): Int = memScoped { put_Name(bstrName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a3da3a0u, 0x538du, 0x42b6u, 0x9444aaa57d0ce2bcuL)
    }
}

interface IFaxRecipientImpl : windows.win32.system.com.IDispatchImpl {
    fun get_FaxNumber(pbstrFaxNumber: COpaquePointer?): Int
    fun put_FaxNumber(bstrFaxNumber: COpaquePointer?): Int
    fun get_Name(pbstrName: COpaquePointer?): Int
    fun put_Name(bstrName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a3da3a0u, 0x538du, 0x42b6u, 0x9444aaa57d0ce2bcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9a3da3a0u, 0x538du, 0x42b6u, 0x9444aaa57d0ce2bcuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxRecipientImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxRecipientImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxRecipientImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxRecipientImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxRecipientImpl).get_FaxNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxRecipientImpl).put_FaxNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxRecipientImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxRecipientImpl).put_Name(a0) } },
            ))
        }
    }
}

private fun abiIFaxRecipients_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxRecipients_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFaxRecipients_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxRecipients_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIFaxRecipients_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IFaxRecipients(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(ppUnk: CPointer<*>?): Int = checkHresult(abiIFaxRecipients_7(ptr, ppUnk))
    fun get__NewEnum(ppUnk: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppUnk?.getPointer(this)) }
    fun get_Item(lIndex: Int, ppFaxRecipient: CPointer<*>?): Int = checkHresult(abiIFaxRecipients_8(ptr, lIndex, ppFaxRecipient))
    fun get_Item(lIndex: Int, ppFaxRecipient: CValuesRef<*>?): Int = memScoped { get_Item(lIndex, ppFaxRecipient?.getPointer(this)) }
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiIFaxRecipients_9(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun Add(bstrFaxNumber: CPointer<*>?, bstrRecipientName: CPointer<*>?, ppFaxRecipient: CPointer<*>?): Int = checkHresult(abiIFaxRecipients_10(ptr, bstrFaxNumber, bstrRecipientName, ppFaxRecipient))
    fun Add(bstrFaxNumber: CValuesRef<*>?, bstrRecipientName: CValuesRef<*>?, ppFaxRecipient: CValuesRef<*>?): Int = memScoped { Add(bstrFaxNumber?.getPointer(this), bstrRecipientName?.getPointer(this), ppFaxRecipient?.getPointer(this)) }
    fun Remove(lIndex: Int): Int = checkHresult(abiIFaxRecipients_11(ptr, lIndex))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9c9de5au, 0x894eu, 0x4492u, 0x9fa308c627c11d5duL)
    }
}

interface IFaxRecipientsImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(ppUnk: COpaquePointer?): Int
    fun get_Item(lIndex: Int, ppFaxRecipient: COpaquePointer?): Int
    fun get_Count(plCount: COpaquePointer?): Int
    fun Add(bstrFaxNumber: COpaquePointer?, bstrRecipientName: COpaquePointer?, ppFaxRecipient: COpaquePointer?): Int
    fun Remove(lIndex: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9c9de5au, 0x894eu, 0x4492u, 0x9fa308c627c11d5duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb9c9de5au, 0x894eu, 0x4492u, 0x9fa308c627c11d5duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxRecipientsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxRecipientsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxRecipientsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxRecipientsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxRecipientsImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFaxRecipientsImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxRecipientsImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IFaxRecipientsImpl).Add(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxRecipientsImpl).Remove(a0) } },
            ))
        }
    }
}

private fun abiIFaxSecurity_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSecurity_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIFaxSecurity_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSecurity_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxSecurity_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxSecurity_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSecurity_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IFaxSecurity(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Descriptor(pvDescriptor: CPointer<*>?): Int = checkHresult(abiIFaxSecurity_7(ptr, pvDescriptor))
    fun get_Descriptor(pvDescriptor: CValuesRef<*>?): Int = memScoped { get_Descriptor(pvDescriptor?.getPointer(this)) }
    fun put_Descriptor(vDescriptor: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIFaxSecurity_8(ptr, vDescriptor))
    fun get_GrantedRights(pGrantedRights: CPointer<*>?): Int = checkHresult(abiIFaxSecurity_9(ptr, pGrantedRights))
    fun get_GrantedRights(pGrantedRights: CValuesRef<*>?): Int = memScoped { get_GrantedRights(pGrantedRights?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiIFaxSecurity_10(ptr))
    fun Save(): Int = checkHresult(abiIFaxSecurity_11(ptr))
    fun get_InformationType(plInformationType: CPointer<*>?): Int = checkHresult(abiIFaxSecurity_12(ptr, plInformationType))
    fun get_InformationType(plInformationType: CValuesRef<*>?): Int = memScoped { get_InformationType(plInformationType?.getPointer(this)) }
    fun put_InformationType(lInformationType: Int): Int = checkHresult(abiIFaxSecurity_13(ptr, lInformationType))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x77b508c1u, 0x9c0u, 0x47a2u, 0x91ebfce7fdf2690euL)
    }
}

interface IFaxSecurityImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Descriptor(pvDescriptor: COpaquePointer?): Int
    fun get_GrantedRights(pGrantedRights: COpaquePointer?): Int
    fun Refresh(): Int
    fun Save(): Int
    fun get_InformationType(plInformationType: COpaquePointer?): Int
    fun put_InformationType(lInformationType: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x77b508c1u, 0x9c0u, 0x47a2u, 0x91ebfce7fdf2690euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x77b508c1u, 0x9c0u, 0x47a2u, 0x91ebfce7fdf2690euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSecurityImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxSecurityImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxSecurityImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxSecurityImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSecurityImpl).get_Descriptor(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSecurityImpl).get_GrantedRights(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxSecurityImpl).Refresh() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxSecurityImpl).Save() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSecurityImpl).get_InformationType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxSecurityImpl).put_InformationType(a0) } },
            ))
        }
    }
}

private fun abiIFaxSecurity2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSecurity2_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIFaxSecurity2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSecurity2_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxSecurity2_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxSecurity2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSecurity2_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IFaxSecurity2(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Descriptor(pvDescriptor: CPointer<*>?): Int = checkHresult(abiIFaxSecurity2_7(ptr, pvDescriptor))
    fun get_Descriptor(pvDescriptor: CValuesRef<*>?): Int = memScoped { get_Descriptor(pvDescriptor?.getPointer(this)) }
    fun put_Descriptor(vDescriptor: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIFaxSecurity2_8(ptr, vDescriptor))
    fun get_GrantedRights(pGrantedRights: CPointer<*>?): Int = checkHresult(abiIFaxSecurity2_9(ptr, pGrantedRights))
    fun get_GrantedRights(pGrantedRights: CValuesRef<*>?): Int = memScoped { get_GrantedRights(pGrantedRights?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiIFaxSecurity2_10(ptr))
    fun Save(): Int = checkHresult(abiIFaxSecurity2_11(ptr))
    fun get_InformationType(plInformationType: CPointer<*>?): Int = checkHresult(abiIFaxSecurity2_12(ptr, plInformationType))
    fun get_InformationType(plInformationType: CValuesRef<*>?): Int = memScoped { get_InformationType(plInformationType?.getPointer(this)) }
    fun put_InformationType(lInformationType: Int): Int = checkHresult(abiIFaxSecurity2_13(ptr, lInformationType))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x17d851f4u, 0xd09bu, 0x48fcu, 0x99c98f24c4db9ab1uL)
    }
}

interface IFaxSecurity2Impl : windows.win32.system.com.IDispatchImpl {
    fun get_Descriptor(pvDescriptor: COpaquePointer?): Int
    fun get_GrantedRights(pGrantedRights: COpaquePointer?): Int
    fun Refresh(): Int
    fun Save(): Int
    fun get_InformationType(plInformationType: COpaquePointer?): Int
    fun put_InformationType(lInformationType: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x17d851f4u, 0xd09bu, 0x48fcu, 0x99c98f24c4db9ab1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x17d851f4u, 0xd09bu, 0x48fcu, 0x99c98f24c4db9ab1uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSecurity2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxSecurity2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxSecurity2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxSecurity2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSecurity2Impl).get_Descriptor(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSecurity2Impl).get_GrantedRights(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxSecurity2Impl).Refresh() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxSecurity2Impl).Save() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSecurity2Impl).get_InformationType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxSecurity2Impl).put_InformationType(a0) } },
            ))
        }
    }
}

private fun abiIFaxSender_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSender_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSender_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSender_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSender_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSender_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSender_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSender_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSender_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSender_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSender_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSender_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSender_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSender_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSender_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSender_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSender_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSender_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSender_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSender_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSender_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSender_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSender_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSender_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSender_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSender_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSender_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSender_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSender_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSender_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSender_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSender_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxSender_39(self: COpaquePointer?): Int = method(self, 39).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxSender_40(self: COpaquePointer?): Int = method(self, 40).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IFaxSender(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_BillingCode(pbstrBillingCode: CPointer<*>?): Int = checkHresult(abiIFaxSender_7(ptr, pbstrBillingCode))
    fun get_BillingCode(pbstrBillingCode: CValuesRef<*>?): Int = memScoped { get_BillingCode(pbstrBillingCode?.getPointer(this)) }
    fun put_BillingCode(bstrBillingCode: CPointer<*>?): Int = checkHresult(abiIFaxSender_8(ptr, bstrBillingCode))
    fun put_BillingCode(bstrBillingCode: CValuesRef<*>?): Int = memScoped { put_BillingCode(bstrBillingCode?.getPointer(this)) }
    fun get_City(pbstrCity: CPointer<*>?): Int = checkHresult(abiIFaxSender_9(ptr, pbstrCity))
    fun get_City(pbstrCity: CValuesRef<*>?): Int = memScoped { get_City(pbstrCity?.getPointer(this)) }
    fun put_City(bstrCity: CPointer<*>?): Int = checkHresult(abiIFaxSender_10(ptr, bstrCity))
    fun put_City(bstrCity: CValuesRef<*>?): Int = memScoped { put_City(bstrCity?.getPointer(this)) }
    fun get_Company(pbstrCompany: CPointer<*>?): Int = checkHresult(abiIFaxSender_11(ptr, pbstrCompany))
    fun get_Company(pbstrCompany: CValuesRef<*>?): Int = memScoped { get_Company(pbstrCompany?.getPointer(this)) }
    fun put_Company(bstrCompany: CPointer<*>?): Int = checkHresult(abiIFaxSender_12(ptr, bstrCompany))
    fun put_Company(bstrCompany: CValuesRef<*>?): Int = memScoped { put_Company(bstrCompany?.getPointer(this)) }
    fun get_Country(pbstrCountry: CPointer<*>?): Int = checkHresult(abiIFaxSender_13(ptr, pbstrCountry))
    fun get_Country(pbstrCountry: CValuesRef<*>?): Int = memScoped { get_Country(pbstrCountry?.getPointer(this)) }
    fun put_Country(bstrCountry: CPointer<*>?): Int = checkHresult(abiIFaxSender_14(ptr, bstrCountry))
    fun put_Country(bstrCountry: CValuesRef<*>?): Int = memScoped { put_Country(bstrCountry?.getPointer(this)) }
    fun get_Department(pbstrDepartment: CPointer<*>?): Int = checkHresult(abiIFaxSender_15(ptr, pbstrDepartment))
    fun get_Department(pbstrDepartment: CValuesRef<*>?): Int = memScoped { get_Department(pbstrDepartment?.getPointer(this)) }
    fun put_Department(bstrDepartment: CPointer<*>?): Int = checkHresult(abiIFaxSender_16(ptr, bstrDepartment))
    fun put_Department(bstrDepartment: CValuesRef<*>?): Int = memScoped { put_Department(bstrDepartment?.getPointer(this)) }
    fun get_Email(pbstrEmail: CPointer<*>?): Int = checkHresult(abiIFaxSender_17(ptr, pbstrEmail))
    fun get_Email(pbstrEmail: CValuesRef<*>?): Int = memScoped { get_Email(pbstrEmail?.getPointer(this)) }
    fun put_Email(bstrEmail: CPointer<*>?): Int = checkHresult(abiIFaxSender_18(ptr, bstrEmail))
    fun put_Email(bstrEmail: CValuesRef<*>?): Int = memScoped { put_Email(bstrEmail?.getPointer(this)) }
    fun get_FaxNumber(pbstrFaxNumber: CPointer<*>?): Int = checkHresult(abiIFaxSender_19(ptr, pbstrFaxNumber))
    fun get_FaxNumber(pbstrFaxNumber: CValuesRef<*>?): Int = memScoped { get_FaxNumber(pbstrFaxNumber?.getPointer(this)) }
    fun put_FaxNumber(bstrFaxNumber: CPointer<*>?): Int = checkHresult(abiIFaxSender_20(ptr, bstrFaxNumber))
    fun put_FaxNumber(bstrFaxNumber: CValuesRef<*>?): Int = memScoped { put_FaxNumber(bstrFaxNumber?.getPointer(this)) }
    fun get_HomePhone(pbstrHomePhone: CPointer<*>?): Int = checkHresult(abiIFaxSender_21(ptr, pbstrHomePhone))
    fun get_HomePhone(pbstrHomePhone: CValuesRef<*>?): Int = memScoped { get_HomePhone(pbstrHomePhone?.getPointer(this)) }
    fun put_HomePhone(bstrHomePhone: CPointer<*>?): Int = checkHresult(abiIFaxSender_22(ptr, bstrHomePhone))
    fun put_HomePhone(bstrHomePhone: CValuesRef<*>?): Int = memScoped { put_HomePhone(bstrHomePhone?.getPointer(this)) }
    fun get_Name(pbstrName: CPointer<*>?): Int = checkHresult(abiIFaxSender_23(ptr, pbstrName))
    fun get_Name(pbstrName: CValuesRef<*>?): Int = memScoped { get_Name(pbstrName?.getPointer(this)) }
    fun put_Name(bstrName: CPointer<*>?): Int = checkHresult(abiIFaxSender_24(ptr, bstrName))
    fun put_Name(bstrName: CValuesRef<*>?): Int = memScoped { put_Name(bstrName?.getPointer(this)) }
    fun get_TSID(pbstrTSID: CPointer<*>?): Int = checkHresult(abiIFaxSender_25(ptr, pbstrTSID))
    fun get_TSID(pbstrTSID: CValuesRef<*>?): Int = memScoped { get_TSID(pbstrTSID?.getPointer(this)) }
    fun put_TSID(bstrTSID: CPointer<*>?): Int = checkHresult(abiIFaxSender_26(ptr, bstrTSID))
    fun put_TSID(bstrTSID: CValuesRef<*>?): Int = memScoped { put_TSID(bstrTSID?.getPointer(this)) }
    fun get_OfficePhone(pbstrOfficePhone: CPointer<*>?): Int = checkHresult(abiIFaxSender_27(ptr, pbstrOfficePhone))
    fun get_OfficePhone(pbstrOfficePhone: CValuesRef<*>?): Int = memScoped { get_OfficePhone(pbstrOfficePhone?.getPointer(this)) }
    fun put_OfficePhone(bstrOfficePhone: CPointer<*>?): Int = checkHresult(abiIFaxSender_28(ptr, bstrOfficePhone))
    fun put_OfficePhone(bstrOfficePhone: CValuesRef<*>?): Int = memScoped { put_OfficePhone(bstrOfficePhone?.getPointer(this)) }
    fun get_OfficeLocation(pbstrOfficeLocation: CPointer<*>?): Int = checkHresult(abiIFaxSender_29(ptr, pbstrOfficeLocation))
    fun get_OfficeLocation(pbstrOfficeLocation: CValuesRef<*>?): Int = memScoped { get_OfficeLocation(pbstrOfficeLocation?.getPointer(this)) }
    fun put_OfficeLocation(bstrOfficeLocation: CPointer<*>?): Int = checkHresult(abiIFaxSender_30(ptr, bstrOfficeLocation))
    fun put_OfficeLocation(bstrOfficeLocation: CValuesRef<*>?): Int = memScoped { put_OfficeLocation(bstrOfficeLocation?.getPointer(this)) }
    fun get_State(pbstrState: CPointer<*>?): Int = checkHresult(abiIFaxSender_31(ptr, pbstrState))
    fun get_State(pbstrState: CValuesRef<*>?): Int = memScoped { get_State(pbstrState?.getPointer(this)) }
    fun put_State(bstrState: CPointer<*>?): Int = checkHresult(abiIFaxSender_32(ptr, bstrState))
    fun put_State(bstrState: CValuesRef<*>?): Int = memScoped { put_State(bstrState?.getPointer(this)) }
    fun get_StreetAddress(pbstrStreetAddress: CPointer<*>?): Int = checkHresult(abiIFaxSender_33(ptr, pbstrStreetAddress))
    fun get_StreetAddress(pbstrStreetAddress: CValuesRef<*>?): Int = memScoped { get_StreetAddress(pbstrStreetAddress?.getPointer(this)) }
    fun put_StreetAddress(bstrStreetAddress: CPointer<*>?): Int = checkHresult(abiIFaxSender_34(ptr, bstrStreetAddress))
    fun put_StreetAddress(bstrStreetAddress: CValuesRef<*>?): Int = memScoped { put_StreetAddress(bstrStreetAddress?.getPointer(this)) }
    fun get_Title(pbstrTitle: CPointer<*>?): Int = checkHresult(abiIFaxSender_35(ptr, pbstrTitle))
    fun get_Title(pbstrTitle: CValuesRef<*>?): Int = memScoped { get_Title(pbstrTitle?.getPointer(this)) }
    fun put_Title(bstrTitle: CPointer<*>?): Int = checkHresult(abiIFaxSender_36(ptr, bstrTitle))
    fun put_Title(bstrTitle: CValuesRef<*>?): Int = memScoped { put_Title(bstrTitle?.getPointer(this)) }
    fun get_ZipCode(pbstrZipCode: CPointer<*>?): Int = checkHresult(abiIFaxSender_37(ptr, pbstrZipCode))
    fun get_ZipCode(pbstrZipCode: CValuesRef<*>?): Int = memScoped { get_ZipCode(pbstrZipCode?.getPointer(this)) }
    fun put_ZipCode(bstrZipCode: CPointer<*>?): Int = checkHresult(abiIFaxSender_38(ptr, bstrZipCode))
    fun put_ZipCode(bstrZipCode: CValuesRef<*>?): Int = memScoped { put_ZipCode(bstrZipCode?.getPointer(this)) }
    fun LoadDefaultSender(): Int = checkHresult(abiIFaxSender_39(ptr))
    fun SaveDefaultSender(): Int = checkHresult(abiIFaxSender_40(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd879d7du, 0xf57au, 0x4cc6u, 0xa6f93ee5d527b46auL)
    }
}

interface IFaxSenderImpl : windows.win32.system.com.IDispatchImpl {
    fun get_BillingCode(pbstrBillingCode: COpaquePointer?): Int
    fun put_BillingCode(bstrBillingCode: COpaquePointer?): Int
    fun get_City(pbstrCity: COpaquePointer?): Int
    fun put_City(bstrCity: COpaquePointer?): Int
    fun get_Company(pbstrCompany: COpaquePointer?): Int
    fun put_Company(bstrCompany: COpaquePointer?): Int
    fun get_Country(pbstrCountry: COpaquePointer?): Int
    fun put_Country(bstrCountry: COpaquePointer?): Int
    fun get_Department(pbstrDepartment: COpaquePointer?): Int
    fun put_Department(bstrDepartment: COpaquePointer?): Int
    fun get_Email(pbstrEmail: COpaquePointer?): Int
    fun put_Email(bstrEmail: COpaquePointer?): Int
    fun get_FaxNumber(pbstrFaxNumber: COpaquePointer?): Int
    fun put_FaxNumber(bstrFaxNumber: COpaquePointer?): Int
    fun get_HomePhone(pbstrHomePhone: COpaquePointer?): Int
    fun put_HomePhone(bstrHomePhone: COpaquePointer?): Int
    fun get_Name(pbstrName: COpaquePointer?): Int
    fun put_Name(bstrName: COpaquePointer?): Int
    fun get_TSID(pbstrTSID: COpaquePointer?): Int
    fun put_TSID(bstrTSID: COpaquePointer?): Int
    fun get_OfficePhone(pbstrOfficePhone: COpaquePointer?): Int
    fun put_OfficePhone(bstrOfficePhone: COpaquePointer?): Int
    fun get_OfficeLocation(pbstrOfficeLocation: COpaquePointer?): Int
    fun put_OfficeLocation(bstrOfficeLocation: COpaquePointer?): Int
    fun get_State(pbstrState: COpaquePointer?): Int
    fun put_State(bstrState: COpaquePointer?): Int
    fun get_StreetAddress(pbstrStreetAddress: COpaquePointer?): Int
    fun put_StreetAddress(bstrStreetAddress: COpaquePointer?): Int
    fun get_Title(pbstrTitle: COpaquePointer?): Int
    fun put_Title(bstrTitle: COpaquePointer?): Int
    fun get_ZipCode(pbstrZipCode: COpaquePointer?): Int
    fun put_ZipCode(bstrZipCode: COpaquePointer?): Int
    fun LoadDefaultSender(): Int
    fun SaveDefaultSender(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd879d7du, 0xf57au, 0x4cc6u, 0xa6f93ee5d527b46auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd879d7du, 0xf57au, 0x4cc6u, 0xa6f93ee5d527b46auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).get_BillingCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).put_BillingCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).get_City(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).put_City(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).get_Company(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).put_Company(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).get_Country(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).put_Country(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).get_Department(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).put_Department(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).get_Email(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).put_Email(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).get_FaxNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).put_FaxNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).get_HomePhone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).put_HomePhone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).get_TSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).put_TSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).get_OfficePhone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).put_OfficePhone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).get_OfficeLocation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).put_OfficeLocation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).get_State(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).put_State(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).get_StreetAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).put_StreetAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).get_Title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).put_Title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).get_ZipCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).put_ZipCode(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).LoadDefaultSender() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxSenderImpl).SaveDefaultSender() } },
            ))
        }
    }
}

private fun abiIFaxServer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxServer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxServer_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxServer_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxServer_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxServer_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxServer_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxServer_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxServer_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxServer_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxServer_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxServer_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxServer_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxServer_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxServer_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxServer_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxServer_23(self: COpaquePointer?): Int = method(self, 23).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFaxServer_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFaxServer_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIFaxServer_26(self: COpaquePointer?, a0: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaxServer_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: Int): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4)

private fun abiIFaxServer_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxServer_29(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 29).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), byValue(a3.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIFaxServer_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxServer_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxServer_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFaxServer(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Connect(bstrServerName: CPointer<*>?): Int = checkHresult(abiIFaxServer_7(ptr, bstrServerName))
    fun Connect(bstrServerName: CValuesRef<*>?): Int = memScoped { Connect(bstrServerName?.getPointer(this)) }
    fun get_ServerName(pbstrServerName: CPointer<*>?): Int = checkHresult(abiIFaxServer_8(ptr, pbstrServerName))
    fun get_ServerName(pbstrServerName: CValuesRef<*>?): Int = memScoped { get_ServerName(pbstrServerName?.getPointer(this)) }
    fun GetDeviceProviders(ppFaxDeviceProviders: CPointer<*>?): Int = checkHresult(abiIFaxServer_9(ptr, ppFaxDeviceProviders))
    fun GetDeviceProviders(ppFaxDeviceProviders: CValuesRef<*>?): Int = memScoped { GetDeviceProviders(ppFaxDeviceProviders?.getPointer(this)) }
    fun GetDevices(ppFaxDevices: CPointer<*>?): Int = checkHresult(abiIFaxServer_10(ptr, ppFaxDevices))
    fun GetDevices(ppFaxDevices: CValuesRef<*>?): Int = memScoped { GetDevices(ppFaxDevices?.getPointer(this)) }
    fun get_InboundRouting(ppFaxInboundRouting: CPointer<*>?): Int = checkHresult(abiIFaxServer_11(ptr, ppFaxInboundRouting))
    fun get_InboundRouting(ppFaxInboundRouting: CValuesRef<*>?): Int = memScoped { get_InboundRouting(ppFaxInboundRouting?.getPointer(this)) }
    fun get_Folders(pFaxFolders: CPointer<*>?): Int = checkHresult(abiIFaxServer_12(ptr, pFaxFolders))
    fun get_Folders(pFaxFolders: CValuesRef<*>?): Int = memScoped { get_Folders(pFaxFolders?.getPointer(this)) }
    fun get_LoggingOptions(ppFaxLoggingOptions: CPointer<*>?): Int = checkHresult(abiIFaxServer_13(ptr, ppFaxLoggingOptions))
    fun get_LoggingOptions(ppFaxLoggingOptions: CValuesRef<*>?): Int = memScoped { get_LoggingOptions(ppFaxLoggingOptions?.getPointer(this)) }
    fun get_MajorVersion(plMajorVersion: CPointer<*>?): Int = checkHresult(abiIFaxServer_14(ptr, plMajorVersion))
    fun get_MajorVersion(plMajorVersion: CValuesRef<*>?): Int = memScoped { get_MajorVersion(plMajorVersion?.getPointer(this)) }
    fun get_MinorVersion(plMinorVersion: CPointer<*>?): Int = checkHresult(abiIFaxServer_15(ptr, plMinorVersion))
    fun get_MinorVersion(plMinorVersion: CValuesRef<*>?): Int = memScoped { get_MinorVersion(plMinorVersion?.getPointer(this)) }
    fun get_MajorBuild(plMajorBuild: CPointer<*>?): Int = checkHresult(abiIFaxServer_16(ptr, plMajorBuild))
    fun get_MajorBuild(plMajorBuild: CValuesRef<*>?): Int = memScoped { get_MajorBuild(plMajorBuild?.getPointer(this)) }
    fun get_MinorBuild(plMinorBuild: CPointer<*>?): Int = checkHresult(abiIFaxServer_17(ptr, plMinorBuild))
    fun get_MinorBuild(plMinorBuild: CValuesRef<*>?): Int = memScoped { get_MinorBuild(plMinorBuild?.getPointer(this)) }
    fun get_Debug(pbDebug: CPointer<*>?): Int = checkHresult(abiIFaxServer_18(ptr, pbDebug))
    fun get_Debug(pbDebug: CValuesRef<*>?): Int = memScoped { get_Debug(pbDebug?.getPointer(this)) }
    fun get_Activity(ppFaxActivity: CPointer<*>?): Int = checkHresult(abiIFaxServer_19(ptr, ppFaxActivity))
    fun get_Activity(ppFaxActivity: CValuesRef<*>?): Int = memScoped { get_Activity(ppFaxActivity?.getPointer(this)) }
    fun get_OutboundRouting(ppFaxOutboundRouting: CPointer<*>?): Int = checkHresult(abiIFaxServer_20(ptr, ppFaxOutboundRouting))
    fun get_OutboundRouting(ppFaxOutboundRouting: CValuesRef<*>?): Int = memScoped { get_OutboundRouting(ppFaxOutboundRouting?.getPointer(this)) }
    fun get_ReceiptOptions(ppFaxReceiptOptions: CPointer<*>?): Int = checkHresult(abiIFaxServer_21(ptr, ppFaxReceiptOptions))
    fun get_ReceiptOptions(ppFaxReceiptOptions: CValuesRef<*>?): Int = memScoped { get_ReceiptOptions(ppFaxReceiptOptions?.getPointer(this)) }
    fun get_Security(ppFaxSecurity: CPointer<*>?): Int = checkHresult(abiIFaxServer_22(ptr, ppFaxSecurity))
    fun get_Security(ppFaxSecurity: CValuesRef<*>?): Int = memScoped { get_Security(ppFaxSecurity?.getPointer(this)) }
    fun Disconnect(): Int = checkHresult(abiIFaxServer_23(ptr))
    fun GetExtensionProperty(bstrGUID: CPointer<*>?, pvProperty: CPointer<*>?): Int = checkHresult(abiIFaxServer_24(ptr, bstrGUID, pvProperty))
    fun GetExtensionProperty(bstrGUID: CValuesRef<*>?, pvProperty: CValuesRef<*>?): Int = memScoped { GetExtensionProperty(bstrGUID?.getPointer(this), pvProperty?.getPointer(this)) }
    fun SetExtensionProperty(bstrGUID: CPointer<*>?, vProperty: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIFaxServer_25(ptr, bstrGUID, vProperty))
    fun SetExtensionProperty(bstrGUID: CValuesRef<*>?, vProperty: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { SetExtensionProperty(bstrGUID?.getPointer(this), vProperty) }
    fun ListenToServerEvents(EventTypes: Int): Int = checkHresult(abiIFaxServer_26(ptr, EventTypes))
    fun RegisterDeviceProvider(bstrGUID: CPointer<*>?, bstrFriendlyName: CPointer<*>?, bstrImageName: CPointer<*>?, TspName: CPointer<*>?, lFSPIVersion: Int): Int = checkHresult(abiIFaxServer_27(ptr, bstrGUID, bstrFriendlyName, bstrImageName, TspName, lFSPIVersion))
    fun RegisterDeviceProvider(bstrGUID: CValuesRef<*>?, bstrFriendlyName: CValuesRef<*>?, bstrImageName: CValuesRef<*>?, TspName: CValuesRef<*>?, lFSPIVersion: Int): Int = memScoped { RegisterDeviceProvider(bstrGUID?.getPointer(this), bstrFriendlyName?.getPointer(this), bstrImageName?.getPointer(this), TspName?.getPointer(this), lFSPIVersion) }
    fun UnregisterDeviceProvider(bstrUniqueName: CPointer<*>?): Int = checkHresult(abiIFaxServer_28(ptr, bstrUniqueName))
    fun UnregisterDeviceProvider(bstrUniqueName: CValuesRef<*>?): Int = memScoped { UnregisterDeviceProvider(bstrUniqueName?.getPointer(this)) }
    fun RegisterInboundRoutingExtension(bstrExtensionName: CPointer<*>?, bstrFriendlyName: CPointer<*>?, bstrImageName: CPointer<*>?, vMethods: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIFaxServer_29(ptr, bstrExtensionName, bstrFriendlyName, bstrImageName, vMethods))
    fun RegisterInboundRoutingExtension(bstrExtensionName: CValuesRef<*>?, bstrFriendlyName: CValuesRef<*>?, bstrImageName: CValuesRef<*>?, vMethods: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { RegisterInboundRoutingExtension(bstrExtensionName?.getPointer(this), bstrFriendlyName?.getPointer(this), bstrImageName?.getPointer(this), vMethods) }
    fun UnregisterInboundRoutingExtension(bstrExtensionUniqueName: CPointer<*>?): Int = checkHresult(abiIFaxServer_30(ptr, bstrExtensionUniqueName))
    fun UnregisterInboundRoutingExtension(bstrExtensionUniqueName: CValuesRef<*>?): Int = memScoped { UnregisterInboundRoutingExtension(bstrExtensionUniqueName?.getPointer(this)) }
    fun get_RegisteredEvents(pEventTypes: CPointer<*>?): Int = checkHresult(abiIFaxServer_31(ptr, pEventTypes))
    fun get_RegisteredEvents(pEventTypes: CValuesRef<*>?): Int = memScoped { get_RegisteredEvents(pEventTypes?.getPointer(this)) }
    fun get_APIVersion(pAPIVersion: CPointer<*>?): Int = checkHresult(abiIFaxServer_32(ptr, pAPIVersion))
    fun get_APIVersion(pAPIVersion: CValuesRef<*>?): Int = memScoped { get_APIVersion(pAPIVersion?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x475b6469u, 0x90a5u, 0x4878u, 0xa57717a86e8e3462uL)
    }
}

interface IFaxServerImpl : windows.win32.system.com.IDispatchImpl {
    fun Connect(bstrServerName: COpaquePointer?): Int
    fun get_ServerName(pbstrServerName: COpaquePointer?): Int
    fun GetDeviceProviders(ppFaxDeviceProviders: COpaquePointer?): Int
    fun GetDevices(ppFaxDevices: COpaquePointer?): Int
    fun get_InboundRouting(ppFaxInboundRouting: COpaquePointer?): Int
    fun get_Folders(pFaxFolders: COpaquePointer?): Int
    fun get_LoggingOptions(ppFaxLoggingOptions: COpaquePointer?): Int
    fun get_MajorVersion(plMajorVersion: COpaquePointer?): Int
    fun get_MinorVersion(plMinorVersion: COpaquePointer?): Int
    fun get_MajorBuild(plMajorBuild: COpaquePointer?): Int
    fun get_MinorBuild(plMinorBuild: COpaquePointer?): Int
    fun get_Debug(pbDebug: COpaquePointer?): Int
    fun get_Activity(ppFaxActivity: COpaquePointer?): Int
    fun get_OutboundRouting(ppFaxOutboundRouting: COpaquePointer?): Int
    fun get_ReceiptOptions(ppFaxReceiptOptions: COpaquePointer?): Int
    fun get_Security(ppFaxSecurity: COpaquePointer?): Int
    fun Disconnect(): Int
    fun GetExtensionProperty(bstrGUID: COpaquePointer?, pvProperty: COpaquePointer?): Int
    fun ListenToServerEvents(EventTypes: Int): Int
    fun RegisterDeviceProvider(bstrGUID: COpaquePointer?, bstrFriendlyName: COpaquePointer?, bstrImageName: COpaquePointer?, TspName: COpaquePointer?, lFSPIVersion: Int): Int
    fun UnregisterDeviceProvider(bstrUniqueName: COpaquePointer?): Int
    fun UnregisterInboundRoutingExtension(bstrExtensionUniqueName: COpaquePointer?): Int
    fun get_RegisteredEvents(pEventTypes: COpaquePointer?): Int
    fun get_APIVersion(pAPIVersion: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x475b6469u, 0x90a5u, 0x4878u, 0xa57717a86e8e3462uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x475b6469u, 0x90a5u, 0x4878u, 0xa57717a86e8e3462uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxServerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxServerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxServerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerImpl).Connect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerImpl).get_ServerName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerImpl).GetDeviceProviders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerImpl).GetDevices(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerImpl).get_InboundRouting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerImpl).get_Folders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerImpl).get_LoggingOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerImpl).get_MajorVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerImpl).get_MinorVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerImpl).get_MajorBuild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerImpl).get_MinorBuild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerImpl).get_Debug(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerImpl).get_Activity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerImpl).get_OutboundRouting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerImpl).get_ReceiptOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerImpl).get_Security(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxServerImpl).Disconnect() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFaxServerImpl).GetExtensionProperty(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxServerImpl).ListenToServerEvents(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: Int -> implemented(self) { (it as IFaxServerImpl).RegisterDeviceProvider(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerImpl).UnregisterDeviceProvider(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerImpl).UnregisterInboundRoutingExtension(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerImpl).get_RegisteredEvents(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerImpl).get_APIVersion(a0) } },
            ))
        }
    }
}

private fun abiIFaxServer2_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxServer2_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxServer2_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxServer2_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFaxServer2(ptr: COpaquePointer) : IFaxServer(ptr) {
    fun get_Configuration(ppFaxConfiguration: CPointer<*>?): Int = checkHresult(abiIFaxServer2_33(ptr, ppFaxConfiguration))
    fun get_Configuration(ppFaxConfiguration: CValuesRef<*>?): Int = memScoped { get_Configuration(ppFaxConfiguration?.getPointer(this)) }
    fun get_CurrentAccount(ppCurrentAccount: CPointer<*>?): Int = checkHresult(abiIFaxServer2_34(ptr, ppCurrentAccount))
    fun get_CurrentAccount(ppCurrentAccount: CValuesRef<*>?): Int = memScoped { get_CurrentAccount(ppCurrentAccount?.getPointer(this)) }
    fun get_FaxAccountSet(ppFaxAccountSet: CPointer<*>?): Int = checkHresult(abiIFaxServer2_35(ptr, ppFaxAccountSet))
    fun get_FaxAccountSet(ppFaxAccountSet: CValuesRef<*>?): Int = memScoped { get_FaxAccountSet(ppFaxAccountSet?.getPointer(this)) }
    fun get_Security2(ppFaxSecurity2: CPointer<*>?): Int = checkHresult(abiIFaxServer2_36(ptr, ppFaxSecurity2))
    fun get_Security2(ppFaxSecurity2: CValuesRef<*>?): Int = memScoped { get_Security2(ppFaxSecurity2?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x571ced0fu, 0x5609u, 0x4f40u, 0x9176547e3a72ca7cuL)
    }
}

interface IFaxServer2Impl : IFaxServerImpl {
    fun get_Configuration(ppFaxConfiguration: COpaquePointer?): Int
    fun get_CurrentAccount(ppCurrentAccount: COpaquePointer?): Int
    fun get_FaxAccountSet(ppFaxAccountSet: COpaquePointer?): Int
    fun get_Security2(ppFaxSecurity2: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x571ced0fu, 0x5609u, 0x4f40u, 0x9176547e3a72ca7cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x571ced0fu, 0x5609u, 0x4f40u, 0x9176547e3a72ca7cuL), guidOf(0x475b6469u, 0x90a5u, 0x4878u, 0xa57717a86e8e3462uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServer2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxServer2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxServer2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxServer2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServer2Impl).Connect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServer2Impl).get_ServerName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServer2Impl).GetDeviceProviders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServer2Impl).GetDevices(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServer2Impl).get_InboundRouting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServer2Impl).get_Folders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServer2Impl).get_LoggingOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServer2Impl).get_MajorVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServer2Impl).get_MinorVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServer2Impl).get_MajorBuild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServer2Impl).get_MinorBuild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServer2Impl).get_Debug(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServer2Impl).get_Activity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServer2Impl).get_OutboundRouting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServer2Impl).get_ReceiptOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServer2Impl).get_Security(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFaxServer2Impl).Disconnect() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFaxServer2Impl).GetExtensionProperty(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFaxServer2Impl).ListenToServerEvents(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: Int -> implemented(self) { (it as IFaxServer2Impl).RegisterDeviceProvider(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServer2Impl).UnregisterDeviceProvider(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServer2Impl).UnregisterInboundRoutingExtension(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServer2Impl).get_RegisteredEvents(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServer2Impl).get_APIVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServer2Impl).get_Configuration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServer2Impl).get_CurrentAccount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServer2Impl).get_FaxAccountSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServer2Impl).get_Security2(a0) } },
            ))
        }
    }
}

open class IFaxServerNotify(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e037b27u, 0xcf8au, 0x4abdu, 0xb1e05704943bea6fuL)
    }
}

interface IFaxServerNotifyImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e037b27u, 0xcf8au, 0x4abdu, 0xb1e05704943bea6fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2e037b27u, 0xcf8au, 0x4abdu, 0xb1e05704943bea6fuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerNotifyImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxServerNotifyImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxServerNotifyImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxServerNotifyImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIFaxServerNotify2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFaxServerNotify2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFaxServerNotify2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIFaxServerNotify2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFaxServerNotify2_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFaxServerNotify2_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIFaxServerNotify2_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFaxServerNotify2_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFaxServerNotify2_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFaxServerNotify2_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFaxServerNotify2_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxServerNotify2_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxServerNotify2_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxServerNotify2_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxServerNotify2_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxServerNotify2_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxServerNotify2_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxServerNotify2_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxServerNotify2_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxServerNotify2_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxServerNotify2_27(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: Int, a4: Int): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Int, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2, a3, a4)

private fun abiIFaxServerNotify2_28(self: COpaquePointer?, a0: CPointer<*>?, a1: Short, a2: Short, a3: Short): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toInt())

private fun abiIFaxServerNotify2_29(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiIFaxServerNotify2_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaxServerNotify2_31(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Short, a3: Short, a4: Short, a5: Short): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), a3.toInt(), a4.toInt(), a5.toInt())

private fun abiIFaxServerNotify2_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFaxServerNotify2(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun OnIncomingJobAdded(pFaxServer: CPointer<*>?, bstrJobId: CPointer<*>?): Int = checkHresult(abiIFaxServerNotify2_7(ptr, pFaxServer, bstrJobId))
    fun OnIncomingJobAdded(pFaxServer: CValuesRef<*>?, bstrJobId: CValuesRef<*>?): Int = memScoped { OnIncomingJobAdded(pFaxServer?.getPointer(this), bstrJobId?.getPointer(this)) }
    fun OnIncomingJobRemoved(pFaxServer: CPointer<*>?, bstrJobId: CPointer<*>?): Int = checkHresult(abiIFaxServerNotify2_8(ptr, pFaxServer, bstrJobId))
    fun OnIncomingJobRemoved(pFaxServer: CValuesRef<*>?, bstrJobId: CValuesRef<*>?): Int = memScoped { OnIncomingJobRemoved(pFaxServer?.getPointer(this), bstrJobId?.getPointer(this)) }
    fun OnIncomingJobChanged(pFaxServer: CPointer<*>?, bstrJobId: CPointer<*>?, pJobStatus: CPointer<*>?): Int = checkHresult(abiIFaxServerNotify2_9(ptr, pFaxServer, bstrJobId, pJobStatus))
    fun OnIncomingJobChanged(pFaxServer: CValuesRef<*>?, bstrJobId: CValuesRef<*>?, pJobStatus: CValuesRef<*>?): Int = memScoped { OnIncomingJobChanged(pFaxServer?.getPointer(this), bstrJobId?.getPointer(this), pJobStatus?.getPointer(this)) }
    fun OnOutgoingJobAdded(pFaxServer: CPointer<*>?, bstrJobId: CPointer<*>?): Int = checkHresult(abiIFaxServerNotify2_10(ptr, pFaxServer, bstrJobId))
    fun OnOutgoingJobAdded(pFaxServer: CValuesRef<*>?, bstrJobId: CValuesRef<*>?): Int = memScoped { OnOutgoingJobAdded(pFaxServer?.getPointer(this), bstrJobId?.getPointer(this)) }
    fun OnOutgoingJobRemoved(pFaxServer: CPointer<*>?, bstrJobId: CPointer<*>?): Int = checkHresult(abiIFaxServerNotify2_11(ptr, pFaxServer, bstrJobId))
    fun OnOutgoingJobRemoved(pFaxServer: CValuesRef<*>?, bstrJobId: CValuesRef<*>?): Int = memScoped { OnOutgoingJobRemoved(pFaxServer?.getPointer(this), bstrJobId?.getPointer(this)) }
    fun OnOutgoingJobChanged(pFaxServer: CPointer<*>?, bstrJobId: CPointer<*>?, pJobStatus: CPointer<*>?): Int = checkHresult(abiIFaxServerNotify2_12(ptr, pFaxServer, bstrJobId, pJobStatus))
    fun OnOutgoingJobChanged(pFaxServer: CValuesRef<*>?, bstrJobId: CValuesRef<*>?, pJobStatus: CValuesRef<*>?): Int = memScoped { OnOutgoingJobChanged(pFaxServer?.getPointer(this), bstrJobId?.getPointer(this), pJobStatus?.getPointer(this)) }
    fun OnIncomingMessageAdded(pFaxServer: CPointer<*>?, bstrMessageId: CPointer<*>?): Int = checkHresult(abiIFaxServerNotify2_13(ptr, pFaxServer, bstrMessageId))
    fun OnIncomingMessageAdded(pFaxServer: CValuesRef<*>?, bstrMessageId: CValuesRef<*>?): Int = memScoped { OnIncomingMessageAdded(pFaxServer?.getPointer(this), bstrMessageId?.getPointer(this)) }
    fun OnIncomingMessageRemoved(pFaxServer: CPointer<*>?, bstrMessageId: CPointer<*>?): Int = checkHresult(abiIFaxServerNotify2_14(ptr, pFaxServer, bstrMessageId))
    fun OnIncomingMessageRemoved(pFaxServer: CValuesRef<*>?, bstrMessageId: CValuesRef<*>?): Int = memScoped { OnIncomingMessageRemoved(pFaxServer?.getPointer(this), bstrMessageId?.getPointer(this)) }
    fun OnOutgoingMessageAdded(pFaxServer: CPointer<*>?, bstrMessageId: CPointer<*>?): Int = checkHresult(abiIFaxServerNotify2_15(ptr, pFaxServer, bstrMessageId))
    fun OnOutgoingMessageAdded(pFaxServer: CValuesRef<*>?, bstrMessageId: CValuesRef<*>?): Int = memScoped { OnOutgoingMessageAdded(pFaxServer?.getPointer(this), bstrMessageId?.getPointer(this)) }
    fun OnOutgoingMessageRemoved(pFaxServer: CPointer<*>?, bstrMessageId: CPointer<*>?): Int = checkHresult(abiIFaxServerNotify2_16(ptr, pFaxServer, bstrMessageId))
    fun OnOutgoingMessageRemoved(pFaxServer: CValuesRef<*>?, bstrMessageId: CValuesRef<*>?): Int = memScoped { OnOutgoingMessageRemoved(pFaxServer?.getPointer(this), bstrMessageId?.getPointer(this)) }
    fun OnReceiptOptionsChange(pFaxServer: CPointer<*>?): Int = checkHresult(abiIFaxServerNotify2_17(ptr, pFaxServer))
    fun OnReceiptOptionsChange(pFaxServer: CValuesRef<*>?): Int = memScoped { OnReceiptOptionsChange(pFaxServer?.getPointer(this)) }
    fun OnActivityLoggingConfigChange(pFaxServer: CPointer<*>?): Int = checkHresult(abiIFaxServerNotify2_18(ptr, pFaxServer))
    fun OnActivityLoggingConfigChange(pFaxServer: CValuesRef<*>?): Int = memScoped { OnActivityLoggingConfigChange(pFaxServer?.getPointer(this)) }
    fun OnSecurityConfigChange(pFaxServer: CPointer<*>?): Int = checkHresult(abiIFaxServerNotify2_19(ptr, pFaxServer))
    fun OnSecurityConfigChange(pFaxServer: CValuesRef<*>?): Int = memScoped { OnSecurityConfigChange(pFaxServer?.getPointer(this)) }
    fun OnEventLoggingConfigChange(pFaxServer: CPointer<*>?): Int = checkHresult(abiIFaxServerNotify2_20(ptr, pFaxServer))
    fun OnEventLoggingConfigChange(pFaxServer: CValuesRef<*>?): Int = memScoped { OnEventLoggingConfigChange(pFaxServer?.getPointer(this)) }
    fun OnOutgoingQueueConfigChange(pFaxServer: CPointer<*>?): Int = checkHresult(abiIFaxServerNotify2_21(ptr, pFaxServer))
    fun OnOutgoingQueueConfigChange(pFaxServer: CValuesRef<*>?): Int = memScoped { OnOutgoingQueueConfigChange(pFaxServer?.getPointer(this)) }
    fun OnOutgoingArchiveConfigChange(pFaxServer: CPointer<*>?): Int = checkHresult(abiIFaxServerNotify2_22(ptr, pFaxServer))
    fun OnOutgoingArchiveConfigChange(pFaxServer: CValuesRef<*>?): Int = memScoped { OnOutgoingArchiveConfigChange(pFaxServer?.getPointer(this)) }
    fun OnIncomingArchiveConfigChange(pFaxServer: CPointer<*>?): Int = checkHresult(abiIFaxServerNotify2_23(ptr, pFaxServer))
    fun OnIncomingArchiveConfigChange(pFaxServer: CValuesRef<*>?): Int = memScoped { OnIncomingArchiveConfigChange(pFaxServer?.getPointer(this)) }
    fun OnDevicesConfigChange(pFaxServer: CPointer<*>?): Int = checkHresult(abiIFaxServerNotify2_24(ptr, pFaxServer))
    fun OnDevicesConfigChange(pFaxServer: CValuesRef<*>?): Int = memScoped { OnDevicesConfigChange(pFaxServer?.getPointer(this)) }
    fun OnOutboundRoutingGroupsConfigChange(pFaxServer: CPointer<*>?): Int = checkHresult(abiIFaxServerNotify2_25(ptr, pFaxServer))
    fun OnOutboundRoutingGroupsConfigChange(pFaxServer: CValuesRef<*>?): Int = memScoped { OnOutboundRoutingGroupsConfigChange(pFaxServer?.getPointer(this)) }
    fun OnOutboundRoutingRulesConfigChange(pFaxServer: CPointer<*>?): Int = checkHresult(abiIFaxServerNotify2_26(ptr, pFaxServer))
    fun OnOutboundRoutingRulesConfigChange(pFaxServer: CValuesRef<*>?): Int = memScoped { OnOutboundRoutingRulesConfigChange(pFaxServer?.getPointer(this)) }
    fun OnServerActivityChange(pFaxServer: CPointer<*>?, lIncomingMessages: Int, lRoutingMessages: Int, lOutgoingMessages: Int, lQueuedMessages: Int): Int = checkHresult(abiIFaxServerNotify2_27(ptr, pFaxServer, lIncomingMessages, lRoutingMessages, lOutgoingMessages, lQueuedMessages))
    fun OnServerActivityChange(pFaxServer: CValuesRef<*>?, lIncomingMessages: Int, lRoutingMessages: Int, lOutgoingMessages: Int, lQueuedMessages: Int): Int = memScoped { OnServerActivityChange(pFaxServer?.getPointer(this), lIncomingMessages, lRoutingMessages, lOutgoingMessages, lQueuedMessages) }
    fun OnQueuesStatusChange(pFaxServer: CPointer<*>?, bOutgoingQueueBlocked: Short, bOutgoingQueuePaused: Short, bIncomingQueueBlocked: Short): Int = checkHresult(abiIFaxServerNotify2_28(ptr, pFaxServer, bOutgoingQueueBlocked, bOutgoingQueuePaused, bIncomingQueueBlocked))
    fun OnQueuesStatusChange(pFaxServer: CValuesRef<*>?, bOutgoingQueueBlocked: Short, bOutgoingQueuePaused: Short, bIncomingQueueBlocked: Short): Int = memScoped { OnQueuesStatusChange(pFaxServer?.getPointer(this), bOutgoingQueueBlocked, bOutgoingQueuePaused, bIncomingQueueBlocked) }
    fun OnNewCall(pFaxServer: CPointer<*>?, lCallId: Int, lDeviceId: Int, bstrCallerId: CPointer<*>?): Int = checkHresult(abiIFaxServerNotify2_29(ptr, pFaxServer, lCallId, lDeviceId, bstrCallerId))
    fun OnNewCall(pFaxServer: CValuesRef<*>?, lCallId: Int, lDeviceId: Int, bstrCallerId: CValuesRef<*>?): Int = memScoped { OnNewCall(pFaxServer?.getPointer(this), lCallId, lDeviceId, bstrCallerId?.getPointer(this)) }
    fun OnServerShutDown(pFaxServer: CPointer<*>?): Int = checkHresult(abiIFaxServerNotify2_30(ptr, pFaxServer))
    fun OnServerShutDown(pFaxServer: CValuesRef<*>?): Int = memScoped { OnServerShutDown(pFaxServer?.getPointer(this)) }
    fun OnDeviceStatusChange(pFaxServer: CPointer<*>?, lDeviceId: Int, bPoweredOff: Short, bSending: Short, bReceiving: Short, bRinging: Short): Int = checkHresult(abiIFaxServerNotify2_31(ptr, pFaxServer, lDeviceId, bPoweredOff, bSending, bReceiving, bRinging))
    fun OnDeviceStatusChange(pFaxServer: CValuesRef<*>?, lDeviceId: Int, bPoweredOff: Short, bSending: Short, bReceiving: Short, bRinging: Short): Int = memScoped { OnDeviceStatusChange(pFaxServer?.getPointer(this), lDeviceId, bPoweredOff, bSending, bReceiving, bRinging) }
    fun OnGeneralServerConfigChanged(pFaxServer: CPointer<*>?): Int = checkHresult(abiIFaxServerNotify2_32(ptr, pFaxServer))
    fun OnGeneralServerConfigChanged(pFaxServer: CValuesRef<*>?): Int = memScoped { OnGeneralServerConfigChanged(pFaxServer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec9c69b9u, 0x5fe7u, 0x4805u, 0x946782fcd96af903uL)
    }
}

interface IFaxServerNotify2Impl : windows.win32.system.com.IDispatchImpl {
    fun OnIncomingJobAdded(pFaxServer: COpaquePointer?, bstrJobId: COpaquePointer?): Int
    fun OnIncomingJobRemoved(pFaxServer: COpaquePointer?, bstrJobId: COpaquePointer?): Int
    fun OnIncomingJobChanged(pFaxServer: COpaquePointer?, bstrJobId: COpaquePointer?, pJobStatus: COpaquePointer?): Int
    fun OnOutgoingJobAdded(pFaxServer: COpaquePointer?, bstrJobId: COpaquePointer?): Int
    fun OnOutgoingJobRemoved(pFaxServer: COpaquePointer?, bstrJobId: COpaquePointer?): Int
    fun OnOutgoingJobChanged(pFaxServer: COpaquePointer?, bstrJobId: COpaquePointer?, pJobStatus: COpaquePointer?): Int
    fun OnIncomingMessageAdded(pFaxServer: COpaquePointer?, bstrMessageId: COpaquePointer?): Int
    fun OnIncomingMessageRemoved(pFaxServer: COpaquePointer?, bstrMessageId: COpaquePointer?): Int
    fun OnOutgoingMessageAdded(pFaxServer: COpaquePointer?, bstrMessageId: COpaquePointer?): Int
    fun OnOutgoingMessageRemoved(pFaxServer: COpaquePointer?, bstrMessageId: COpaquePointer?): Int
    fun OnReceiptOptionsChange(pFaxServer: COpaquePointer?): Int
    fun OnActivityLoggingConfigChange(pFaxServer: COpaquePointer?): Int
    fun OnSecurityConfigChange(pFaxServer: COpaquePointer?): Int
    fun OnEventLoggingConfigChange(pFaxServer: COpaquePointer?): Int
    fun OnOutgoingQueueConfigChange(pFaxServer: COpaquePointer?): Int
    fun OnOutgoingArchiveConfigChange(pFaxServer: COpaquePointer?): Int
    fun OnIncomingArchiveConfigChange(pFaxServer: COpaquePointer?): Int
    fun OnDevicesConfigChange(pFaxServer: COpaquePointer?): Int
    fun OnOutboundRoutingGroupsConfigChange(pFaxServer: COpaquePointer?): Int
    fun OnOutboundRoutingRulesConfigChange(pFaxServer: COpaquePointer?): Int
    fun OnServerActivityChange(pFaxServer: COpaquePointer?, lIncomingMessages: Int, lRoutingMessages: Int, lOutgoingMessages: Int, lQueuedMessages: Int): Int
    fun OnQueuesStatusChange(pFaxServer: COpaquePointer?, bOutgoingQueueBlocked: Short, bOutgoingQueuePaused: Short, bIncomingQueueBlocked: Short): Int
    fun OnNewCall(pFaxServer: COpaquePointer?, lCallId: Int, lDeviceId: Int, bstrCallerId: COpaquePointer?): Int
    fun OnServerShutDown(pFaxServer: COpaquePointer?): Int
    fun OnDeviceStatusChange(pFaxServer: COpaquePointer?, lDeviceId: Int, bPoweredOff: Short, bSending: Short, bReceiving: Short, bRinging: Short): Int
    fun OnGeneralServerConfigChanged(pFaxServer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec9c69b9u, 0x5fe7u, 0x4805u, 0x946782fcd96af903uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xec9c69b9u, 0x5fe7u, 0x4805u, 0x946782fcd96af903uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerNotify2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFaxServerNotify2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFaxServerNotify2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFaxServerNotify2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFaxServerNotify2Impl).OnIncomingJobAdded(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFaxServerNotify2Impl).OnIncomingJobRemoved(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IFaxServerNotify2Impl).OnIncomingJobChanged(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFaxServerNotify2Impl).OnOutgoingJobAdded(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFaxServerNotify2Impl).OnOutgoingJobRemoved(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IFaxServerNotify2Impl).OnOutgoingJobChanged(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFaxServerNotify2Impl).OnIncomingMessageAdded(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFaxServerNotify2Impl).OnIncomingMessageRemoved(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFaxServerNotify2Impl).OnOutgoingMessageAdded(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFaxServerNotify2Impl).OnOutgoingMessageRemoved(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerNotify2Impl).OnReceiptOptionsChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerNotify2Impl).OnActivityLoggingConfigChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerNotify2Impl).OnSecurityConfigChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerNotify2Impl).OnEventLoggingConfigChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerNotify2Impl).OnOutgoingQueueConfigChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerNotify2Impl).OnOutgoingArchiveConfigChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerNotify2Impl).OnIncomingArchiveConfigChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerNotify2Impl).OnDevicesConfigChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerNotify2Impl).OnOutboundRoutingGroupsConfigChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerNotify2Impl).OnOutboundRoutingRulesConfigChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: Int, a4: Int -> implemented(self) { (it as IFaxServerNotify2Impl).OnServerActivityChange(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short, a2: Short, a3: Short -> implemented(self) { (it as IFaxServerNotify2Impl).OnQueuesStatusChange(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IFaxServerNotify2Impl).OnNewCall(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerNotify2Impl).OnServerShutDown(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Short, a3: Short, a4: Short, a5: Short -> implemented(self) { (it as IFaxServerNotify2Impl).OnDeviceStatusChange(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFaxServerNotify2Impl).OnGeneralServerConfigChanged(a0) } },
            ))
        }
    }
}

private fun abiIStiDevice_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt())

private fun abiIStiDevice_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStiDevice_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStiDevice_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIStiDevice_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStiDevice_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), a4.toInt(), address(a5))

private fun abiIStiDevice_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStiDevice_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStiDevice_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIStiDevice_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIStiDevice_13(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIStiDevice_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIStiDevice_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIStiDevice_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStiDevice_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStiDevice_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIStiDevice_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IStiDevice(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(hinst: CPointer<*>?, pwszDeviceName: CPointer<*>?, dwVersion: UInt, dwMode: UInt): Int = checkHresult(abiIStiDevice_3(ptr, hinst, pwszDeviceName, dwVersion, dwMode))
    fun Initialize(hinst: CValuesRef<*>?, pwszDeviceName: CValuesRef<*>?, dwVersion: UInt, dwMode: UInt): Int = memScoped { Initialize(hinst?.getPointer(this), pwszDeviceName?.getPointer(this), dwVersion, dwMode) }
    fun GetCapabilities(pDevCaps: CPointer<*>?): Int = checkHresult(abiIStiDevice_4(ptr, pDevCaps))
    fun GetCapabilities(pDevCaps: CValuesRef<*>?): Int = memScoped { GetCapabilities(pDevCaps?.getPointer(this)) }
    fun GetStatus(pDevStatus: CPointer<*>?): Int = checkHresult(abiIStiDevice_5(ptr, pDevStatus))
    fun GetStatus(pDevStatus: CValuesRef<*>?): Int = memScoped { GetStatus(pDevStatus?.getPointer(this)) }
    fun DeviceReset(): Int = checkHresult(abiIStiDevice_6(ptr))
    fun Diagnostic(pBuffer: CPointer<*>?): Int = checkHresult(abiIStiDevice_7(ptr, pBuffer))
    fun Diagnostic(pBuffer: CValuesRef<*>?): Int = memScoped { Diagnostic(pBuffer?.getPointer(this)) }
    fun Escape(EscapeFunction: UInt, lpInData: CPointer<*>?, cbInDataSize: UInt, pOutData: CPointer<*>?, dwOutDataSize: UInt, pdwActualData: CPointer<*>?): Int = checkHresult(abiIStiDevice_8(ptr, EscapeFunction, lpInData, cbInDataSize, pOutData, dwOutDataSize, pdwActualData))
    fun Escape(EscapeFunction: UInt, lpInData: CValuesRef<*>?, cbInDataSize: UInt, pOutData: CValuesRef<*>?, dwOutDataSize: UInt, pdwActualData: CValuesRef<*>?): Int = memScoped { Escape(EscapeFunction, lpInData?.getPointer(this), cbInDataSize, pOutData?.getPointer(this), dwOutDataSize, pdwActualData?.getPointer(this)) }
    fun GetLastError(pdwLastDeviceError: CPointer<*>?): Int = checkHresult(abiIStiDevice_9(ptr, pdwLastDeviceError))
    fun GetLastError(pdwLastDeviceError: CValuesRef<*>?): Int = memScoped { GetLastError(pdwLastDeviceError?.getPointer(this)) }
    fun LockDevice(dwTimeOut: UInt): Int = checkHresult(abiIStiDevice_10(ptr, dwTimeOut))
    fun UnLockDevice(): Int = checkHresult(abiIStiDevice_11(ptr))
    fun RawReadData(lpBuffer: CPointer<*>?, lpdwNumberOfBytes: CPointer<*>?, lpOverlapped: CPointer<*>?): Int = checkHresult(abiIStiDevice_12(ptr, lpBuffer, lpdwNumberOfBytes, lpOverlapped))
    fun RawReadData(lpBuffer: CValuesRef<*>?, lpdwNumberOfBytes: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?): Int = memScoped { RawReadData(lpBuffer?.getPointer(this), lpdwNumberOfBytes?.getPointer(this), lpOverlapped?.getPointer(this)) }
    fun RawWriteData(lpBuffer: CPointer<*>?, nNumberOfBytes: UInt, lpOverlapped: CPointer<*>?): Int = checkHresult(abiIStiDevice_13(ptr, lpBuffer, nNumberOfBytes, lpOverlapped))
    fun RawWriteData(lpBuffer: CValuesRef<*>?, nNumberOfBytes: UInt, lpOverlapped: CValuesRef<*>?): Int = memScoped { RawWriteData(lpBuffer?.getPointer(this), nNumberOfBytes, lpOverlapped?.getPointer(this)) }
    fun RawReadCommand(lpBuffer: CPointer<*>?, lpdwNumberOfBytes: CPointer<*>?, lpOverlapped: CPointer<*>?): Int = checkHresult(abiIStiDevice_14(ptr, lpBuffer, lpdwNumberOfBytes, lpOverlapped))
    fun RawReadCommand(lpBuffer: CValuesRef<*>?, lpdwNumberOfBytes: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?): Int = memScoped { RawReadCommand(lpBuffer?.getPointer(this), lpdwNumberOfBytes?.getPointer(this), lpOverlapped?.getPointer(this)) }
    fun RawWriteCommand(lpBuffer: CPointer<*>?, nNumberOfBytes: UInt, lpOverlapped: CPointer<*>?): Int = checkHresult(abiIStiDevice_15(ptr, lpBuffer, nNumberOfBytes, lpOverlapped))
    fun RawWriteCommand(lpBuffer: CValuesRef<*>?, nNumberOfBytes: UInt, lpOverlapped: CValuesRef<*>?): Int = memScoped { RawWriteCommand(lpBuffer?.getPointer(this), nNumberOfBytes, lpOverlapped?.getPointer(this)) }
    fun Subscribe(lpSubsribe: CPointer<*>?): Int = checkHresult(abiIStiDevice_16(ptr, lpSubsribe))
    fun Subscribe(lpSubsribe: CValuesRef<*>?): Int = memScoped { Subscribe(lpSubsribe?.getPointer(this)) }
    fun GetLastNotificationData(lpNotify: CPointer<*>?): Int = checkHresult(abiIStiDevice_17(ptr, lpNotify))
    fun GetLastNotificationData(lpNotify: CValuesRef<*>?): Int = memScoped { GetLastNotificationData(lpNotify?.getPointer(this)) }
    fun UnSubscribe(): Int = checkHresult(abiIStiDevice_18(ptr))
    fun GetLastErrorInfo(pLastErrorInfo: CPointer<*>?): Int = checkHresult(abiIStiDevice_19(ptr, pLastErrorInfo))
    fun GetLastErrorInfo(pLastErrorInfo: CValuesRef<*>?): Int = memScoped { GetLastErrorInfo(pLastErrorInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6cfa5a80u, 0x2dc8u, 0x11d0u, 0x90ea00aa0060f86cuL)
    }
}

interface IStiDeviceImpl {
    fun Initialize(hinst: COpaquePointer?, pwszDeviceName: COpaquePointer?, dwVersion: UInt, dwMode: UInt): Int
    fun GetCapabilities(pDevCaps: COpaquePointer?): Int
    fun GetStatus(pDevStatus: COpaquePointer?): Int
    fun DeviceReset(): Int
    fun Diagnostic(pBuffer: COpaquePointer?): Int
    fun Escape(EscapeFunction: UInt, lpInData: COpaquePointer?, cbInDataSize: UInt, pOutData: COpaquePointer?, dwOutDataSize: UInt, pdwActualData: COpaquePointer?): Int
    fun GetLastError(pdwLastDeviceError: COpaquePointer?): Int
    fun LockDevice(dwTimeOut: UInt): Int
    fun UnLockDevice(): Int
    fun RawReadData(lpBuffer: COpaquePointer?, lpdwNumberOfBytes: COpaquePointer?, lpOverlapped: COpaquePointer?): Int
    fun RawWriteData(lpBuffer: COpaquePointer?, nNumberOfBytes: UInt, lpOverlapped: COpaquePointer?): Int
    fun RawReadCommand(lpBuffer: COpaquePointer?, lpdwNumberOfBytes: COpaquePointer?, lpOverlapped: COpaquePointer?): Int
    fun RawWriteCommand(lpBuffer: COpaquePointer?, nNumberOfBytes: UInt, lpOverlapped: COpaquePointer?): Int
    fun Subscribe(lpSubsribe: COpaquePointer?): Int
    fun GetLastNotificationData(lpNotify: COpaquePointer?): Int
    fun UnSubscribe(): Int
    fun GetLastErrorInfo(pLastErrorInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6cfa5a80u, 0x2dc8u, 0x11d0u, 0x90ea00aa0060f86cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6cfa5a80u, 0x2dc8u, 0x11d0u, 0x90ea00aa0060f86cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt -> implemented(self) { (it as IStiDeviceImpl).Initialize(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStiDeviceImpl).GetCapabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStiDeviceImpl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IStiDeviceImpl).DeviceReset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStiDeviceImpl).Diagnostic(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IStiDeviceImpl).Escape(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStiDeviceImpl).GetLastError(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IStiDeviceImpl).LockDevice(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IStiDeviceImpl).UnLockDevice() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IStiDeviceImpl).RawReadData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IStiDeviceImpl).RawWriteData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IStiDeviceImpl).RawReadCommand(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IStiDeviceImpl).RawWriteCommand(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStiDeviceImpl).Subscribe(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStiDeviceImpl).GetLastNotificationData(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IStiDeviceImpl).UnSubscribe() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStiDeviceImpl).GetLastErrorInfo(a0) } },
            ))
        }
    }
}

private fun abiIStiDeviceControl_3(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), a3.toInt())

private fun abiIStiDeviceControl_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIStiDeviceControl_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIStiDeviceControl_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIStiDeviceControl_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIStiDeviceControl_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), a4.toInt(), address(a5))

private fun abiIStiDeviceControl_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStiDeviceControl_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIStiDeviceControl_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStiDeviceControl_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStiDeviceControl_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

open class IStiDeviceControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(dwDeviceType: UInt, dwMode: UInt, pwszPortName: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIStiDeviceControl_3(ptr, dwDeviceType, dwMode, pwszPortName, dwFlags))
    fun Initialize(dwDeviceType: UInt, dwMode: UInt, pwszPortName: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { Initialize(dwDeviceType, dwMode, pwszPortName?.getPointer(this), dwFlags) }
    fun RawReadData(lpBuffer: CPointer<*>?, lpdwNumberOfBytes: CPointer<*>?, lpOverlapped: CPointer<*>?): Int = checkHresult(abiIStiDeviceControl_4(ptr, lpBuffer, lpdwNumberOfBytes, lpOverlapped))
    fun RawReadData(lpBuffer: CValuesRef<*>?, lpdwNumberOfBytes: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?): Int = memScoped { RawReadData(lpBuffer?.getPointer(this), lpdwNumberOfBytes?.getPointer(this), lpOverlapped?.getPointer(this)) }
    fun RawWriteData(lpBuffer: CPointer<*>?, nNumberOfBytes: UInt, lpOverlapped: CPointer<*>?): Int = checkHresult(abiIStiDeviceControl_5(ptr, lpBuffer, nNumberOfBytes, lpOverlapped))
    fun RawWriteData(lpBuffer: CValuesRef<*>?, nNumberOfBytes: UInt, lpOverlapped: CValuesRef<*>?): Int = memScoped { RawWriteData(lpBuffer?.getPointer(this), nNumberOfBytes, lpOverlapped?.getPointer(this)) }
    fun RawReadCommand(lpBuffer: CPointer<*>?, lpdwNumberOfBytes: CPointer<*>?, lpOverlapped: CPointer<*>?): Int = checkHresult(abiIStiDeviceControl_6(ptr, lpBuffer, lpdwNumberOfBytes, lpOverlapped))
    fun RawReadCommand(lpBuffer: CValuesRef<*>?, lpdwNumberOfBytes: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?): Int = memScoped { RawReadCommand(lpBuffer?.getPointer(this), lpdwNumberOfBytes?.getPointer(this), lpOverlapped?.getPointer(this)) }
    fun RawWriteCommand(lpBuffer: CPointer<*>?, nNumberOfBytes: UInt, lpOverlapped: CPointer<*>?): Int = checkHresult(abiIStiDeviceControl_7(ptr, lpBuffer, nNumberOfBytes, lpOverlapped))
    fun RawWriteCommand(lpBuffer: CValuesRef<*>?, nNumberOfBytes: UInt, lpOverlapped: CValuesRef<*>?): Int = memScoped { RawWriteCommand(lpBuffer?.getPointer(this), nNumberOfBytes, lpOverlapped?.getPointer(this)) }
    fun RawDeviceControl(EscapeFunction: UInt, lpInData: CPointer<*>?, cbInDataSize: UInt, pOutData: CPointer<*>?, dwOutDataSize: UInt, pdwActualData: CPointer<*>?): Int = checkHresult(abiIStiDeviceControl_8(ptr, EscapeFunction, lpInData, cbInDataSize, pOutData, dwOutDataSize, pdwActualData))
    fun RawDeviceControl(EscapeFunction: UInt, lpInData: CValuesRef<*>?, cbInDataSize: UInt, pOutData: CValuesRef<*>?, dwOutDataSize: UInt, pdwActualData: CValuesRef<*>?): Int = memScoped { RawDeviceControl(EscapeFunction, lpInData?.getPointer(this), cbInDataSize, pOutData?.getPointer(this), dwOutDataSize, pdwActualData?.getPointer(this)) }
    fun GetLastError(lpdwLastError: CPointer<*>?): Int = checkHresult(abiIStiDeviceControl_9(ptr, lpdwLastError))
    fun GetLastError(lpdwLastError: CValuesRef<*>?): Int = memScoped { GetLastError(lpdwLastError?.getPointer(this)) }
    fun GetMyDevicePortName(lpszDevicePath: CPointer<*>?, cwDevicePathSize: UInt): Int = checkHresult(abiIStiDeviceControl_10(ptr, lpszDevicePath, cwDevicePathSize))
    fun GetMyDevicePortName(lpszDevicePath: CValuesRef<*>?, cwDevicePathSize: UInt): Int = memScoped { GetMyDevicePortName(lpszDevicePath?.getPointer(this), cwDevicePathSize) }
    fun GetMyDeviceHandle(lph: CPointer<*>?): Int = checkHresult(abiIStiDeviceControl_11(ptr, lph))
    fun GetMyDeviceHandle(lph: CValuesRef<*>?): Int = memScoped { GetMyDeviceHandle(lph?.getPointer(this)) }
    fun GetMyDeviceOpenMode(pdwOpenMode: CPointer<*>?): Int = checkHresult(abiIStiDeviceControl_12(ptr, pdwOpenMode))
    fun GetMyDeviceOpenMode(pdwOpenMode: CValuesRef<*>?): Int = memScoped { GetMyDeviceOpenMode(pdwOpenMode?.getPointer(this)) }
    fun WriteToErrorLog(dwMessageType: UInt, pszMessage: CPointer<*>?, dwErrorCode: UInt): Int = checkHresult(abiIStiDeviceControl_13(ptr, dwMessageType, pszMessage, dwErrorCode))
    fun WriteToErrorLog(dwMessageType: UInt, pszMessage: CValuesRef<*>?, dwErrorCode: UInt): Int = memScoped { WriteToErrorLog(dwMessageType, pszMessage?.getPointer(this), dwErrorCode) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x128a9860u, 0x52dcu, 0x11d0u, 0x9edf444553540000uL)
    }
}

interface IStiDeviceControlImpl {
    fun Initialize(dwDeviceType: UInt, dwMode: UInt, pwszPortName: COpaquePointer?, dwFlags: UInt): Int
    fun RawReadData(lpBuffer: COpaquePointer?, lpdwNumberOfBytes: COpaquePointer?, lpOverlapped: COpaquePointer?): Int
    fun RawWriteData(lpBuffer: COpaquePointer?, nNumberOfBytes: UInt, lpOverlapped: COpaquePointer?): Int
    fun RawReadCommand(lpBuffer: COpaquePointer?, lpdwNumberOfBytes: COpaquePointer?, lpOverlapped: COpaquePointer?): Int
    fun RawWriteCommand(lpBuffer: COpaquePointer?, nNumberOfBytes: UInt, lpOverlapped: COpaquePointer?): Int
    fun RawDeviceControl(EscapeFunction: UInt, lpInData: COpaquePointer?, cbInDataSize: UInt, pOutData: COpaquePointer?, dwOutDataSize: UInt, pdwActualData: COpaquePointer?): Int
    fun GetLastError(lpdwLastError: COpaquePointer?): Int
    fun GetMyDevicePortName(lpszDevicePath: COpaquePointer?, cwDevicePathSize: UInt): Int
    fun GetMyDeviceHandle(lph: COpaquePointer?): Int
    fun GetMyDeviceOpenMode(pdwOpenMode: COpaquePointer?): Int
    fun WriteToErrorLog(dwMessageType: UInt, pszMessage: COpaquePointer?, dwErrorCode: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x128a9860u, 0x52dcu, 0x11d0u, 0x9edf444553540000uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x128a9860u, 0x52dcu, 0x11d0u, 0x9edf444553540000uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IStiDeviceControlImpl).Initialize(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IStiDeviceControlImpl).RawReadData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IStiDeviceControlImpl).RawWriteData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IStiDeviceControlImpl).RawReadCommand(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IStiDeviceControlImpl).RawWriteCommand(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IStiDeviceControlImpl).RawDeviceControl(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStiDeviceControlImpl).GetLastError(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IStiDeviceControlImpl).GetMyDevicePortName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStiDeviceControlImpl).GetMyDeviceHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStiDeviceControlImpl).GetMyDeviceOpenMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IStiDeviceControlImpl).WriteToErrorLog(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIStiUSD_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIStiUSD_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStiUSD_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStiUSD_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIStiUSD_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStiUSD_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), a4.toInt(), address(a5))

private fun abiIStiUSD_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStiUSD_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIStiUSD_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIStiUSD_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIStiUSD_13(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIStiUSD_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIStiUSD_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIStiUSD_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStiUSD_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStiUSD_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IStiUSD(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pHelDcb: CPointer<*>?, dwStiVersion: UInt, hParametersKey: CPointer<*>?): Int = checkHresult(abiIStiUSD_3(ptr, pHelDcb, dwStiVersion, hParametersKey))
    fun Initialize(pHelDcb: CValuesRef<*>?, dwStiVersion: UInt, hParametersKey: CValuesRef<*>?): Int = memScoped { Initialize(pHelDcb?.getPointer(this), dwStiVersion, hParametersKey?.getPointer(this)) }
    fun GetCapabilities(pDevCaps: CPointer<*>?): Int = checkHresult(abiIStiUSD_4(ptr, pDevCaps))
    fun GetCapabilities(pDevCaps: CValuesRef<*>?): Int = memScoped { GetCapabilities(pDevCaps?.getPointer(this)) }
    fun GetStatus(pDevStatus: CPointer<*>?): Int = checkHresult(abiIStiUSD_5(ptr, pDevStatus))
    fun GetStatus(pDevStatus: CValuesRef<*>?): Int = memScoped { GetStatus(pDevStatus?.getPointer(this)) }
    fun DeviceReset(): Int = checkHresult(abiIStiUSD_6(ptr))
    fun Diagnostic(pBuffer: CPointer<*>?): Int = checkHresult(abiIStiUSD_7(ptr, pBuffer))
    fun Diagnostic(pBuffer: CValuesRef<*>?): Int = memScoped { Diagnostic(pBuffer?.getPointer(this)) }
    fun Escape(EscapeFunction: UInt, lpInData: CPointer<*>?, cbInDataSize: UInt, pOutData: CPointer<*>?, cbOutDataSize: UInt, pdwActualData: CPointer<*>?): Int = checkHresult(abiIStiUSD_8(ptr, EscapeFunction, lpInData, cbInDataSize, pOutData, cbOutDataSize, pdwActualData))
    fun Escape(EscapeFunction: UInt, lpInData: CValuesRef<*>?, cbInDataSize: UInt, pOutData: CValuesRef<*>?, cbOutDataSize: UInt, pdwActualData: CValuesRef<*>?): Int = memScoped { Escape(EscapeFunction, lpInData?.getPointer(this), cbInDataSize, pOutData?.getPointer(this), cbOutDataSize, pdwActualData?.getPointer(this)) }
    fun GetLastError(pdwLastDeviceError: CPointer<*>?): Int = checkHresult(abiIStiUSD_9(ptr, pdwLastDeviceError))
    fun GetLastError(pdwLastDeviceError: CValuesRef<*>?): Int = memScoped { GetLastError(pdwLastDeviceError?.getPointer(this)) }
    fun LockDevice(): Int = checkHresult(abiIStiUSD_10(ptr))
    fun UnLockDevice(): Int = checkHresult(abiIStiUSD_11(ptr))
    fun RawReadData(lpBuffer: CPointer<*>?, lpdwNumberOfBytes: CPointer<*>?, lpOverlapped: CPointer<*>?): Int = checkHresult(abiIStiUSD_12(ptr, lpBuffer, lpdwNumberOfBytes, lpOverlapped))
    fun RawReadData(lpBuffer: CValuesRef<*>?, lpdwNumberOfBytes: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?): Int = memScoped { RawReadData(lpBuffer?.getPointer(this), lpdwNumberOfBytes?.getPointer(this), lpOverlapped?.getPointer(this)) }
    fun RawWriteData(lpBuffer: CPointer<*>?, nNumberOfBytes: UInt, lpOverlapped: CPointer<*>?): Int = checkHresult(abiIStiUSD_13(ptr, lpBuffer, nNumberOfBytes, lpOverlapped))
    fun RawWriteData(lpBuffer: CValuesRef<*>?, nNumberOfBytes: UInt, lpOverlapped: CValuesRef<*>?): Int = memScoped { RawWriteData(lpBuffer?.getPointer(this), nNumberOfBytes, lpOverlapped?.getPointer(this)) }
    fun RawReadCommand(lpBuffer: CPointer<*>?, lpdwNumberOfBytes: CPointer<*>?, lpOverlapped: CPointer<*>?): Int = checkHresult(abiIStiUSD_14(ptr, lpBuffer, lpdwNumberOfBytes, lpOverlapped))
    fun RawReadCommand(lpBuffer: CValuesRef<*>?, lpdwNumberOfBytes: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?): Int = memScoped { RawReadCommand(lpBuffer?.getPointer(this), lpdwNumberOfBytes?.getPointer(this), lpOverlapped?.getPointer(this)) }
    fun RawWriteCommand(lpBuffer: CPointer<*>?, nNumberOfBytes: UInt, lpOverlapped: CPointer<*>?): Int = checkHresult(abiIStiUSD_15(ptr, lpBuffer, nNumberOfBytes, lpOverlapped))
    fun RawWriteCommand(lpBuffer: CValuesRef<*>?, nNumberOfBytes: UInt, lpOverlapped: CValuesRef<*>?): Int = memScoped { RawWriteCommand(lpBuffer?.getPointer(this), nNumberOfBytes, lpOverlapped?.getPointer(this)) }
    fun SetNotificationHandle(hEvent: CPointer<*>?): Int = checkHresult(abiIStiUSD_16(ptr, hEvent))
    fun SetNotificationHandle(hEvent: CValuesRef<*>?): Int = memScoped { SetNotificationHandle(hEvent?.getPointer(this)) }
    fun GetNotificationData(lpNotify: CPointer<*>?): Int = checkHresult(abiIStiUSD_17(ptr, lpNotify))
    fun GetNotificationData(lpNotify: CValuesRef<*>?): Int = memScoped { GetNotificationData(lpNotify?.getPointer(this)) }
    fun GetLastErrorInfo(pLastErrorInfo: CPointer<*>?): Int = checkHresult(abiIStiUSD_18(ptr, pLastErrorInfo))
    fun GetLastErrorInfo(pLastErrorInfo: CValuesRef<*>?): Int = memScoped { GetLastErrorInfo(pLastErrorInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc9bb460u, 0x51acu, 0x11d0u, 0x90ea00aa0060f86cuL)
    }
}

interface IStiUSDImpl {
    fun Initialize(pHelDcb: COpaquePointer?, dwStiVersion: UInt, hParametersKey: COpaquePointer?): Int
    fun GetCapabilities(pDevCaps: COpaquePointer?): Int
    fun GetStatus(pDevStatus: COpaquePointer?): Int
    fun DeviceReset(): Int
    fun Diagnostic(pBuffer: COpaquePointer?): Int
    fun Escape(EscapeFunction: UInt, lpInData: COpaquePointer?, cbInDataSize: UInt, pOutData: COpaquePointer?, cbOutDataSize: UInt, pdwActualData: COpaquePointer?): Int
    fun GetLastError(pdwLastDeviceError: COpaquePointer?): Int
    fun LockDevice(): Int
    fun UnLockDevice(): Int
    fun RawReadData(lpBuffer: COpaquePointer?, lpdwNumberOfBytes: COpaquePointer?, lpOverlapped: COpaquePointer?): Int
    fun RawWriteData(lpBuffer: COpaquePointer?, nNumberOfBytes: UInt, lpOverlapped: COpaquePointer?): Int
    fun RawReadCommand(lpBuffer: COpaquePointer?, lpdwNumberOfBytes: COpaquePointer?, lpOverlapped: COpaquePointer?): Int
    fun RawWriteCommand(lpBuffer: COpaquePointer?, nNumberOfBytes: UInt, lpOverlapped: COpaquePointer?): Int
    fun SetNotificationHandle(hEvent: COpaquePointer?): Int
    fun GetNotificationData(lpNotify: COpaquePointer?): Int
    fun GetLastErrorInfo(pLastErrorInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc9bb460u, 0x51acu, 0x11d0u, 0x90ea00aa0060f86cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc9bb460u, 0x51acu, 0x11d0u, 0x90ea00aa0060f86cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IStiUSDImpl).Initialize(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStiUSDImpl).GetCapabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStiUSDImpl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IStiUSDImpl).DeviceReset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStiUSDImpl).Diagnostic(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IStiUSDImpl).Escape(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStiUSDImpl).GetLastError(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IStiUSDImpl).LockDevice() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IStiUSDImpl).UnLockDevice() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IStiUSDImpl).RawReadData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IStiUSDImpl).RawWriteData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IStiUSDImpl).RawReadCommand(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IStiUSDImpl).RawWriteCommand(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStiUSDImpl).SetNotificationHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStiUSDImpl).GetNotificationData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStiUSDImpl).GetLastErrorInfo(a0) } },
            ))
        }
    }
}

private fun abiIStillImageW_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIStillImageW_4(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiIStillImageW_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStillImageW_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIStillImageW_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIStillImageW_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), a4.toInt())

private fun abiIStillImageW_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIStillImageW_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStillImageW_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStillImageW_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIStillImageW_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStillImageW_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStillImageW_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIStillImageW_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStillImageW_17(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IStillImageW(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(hinst: CPointer<*>?, dwVersion: UInt): Int = checkHresult(abiIStillImageW_3(ptr, hinst, dwVersion))
    fun Initialize(hinst: CValuesRef<*>?, dwVersion: UInt): Int = memScoped { Initialize(hinst?.getPointer(this), dwVersion) }
    fun GetDeviceList(dwType: UInt, dwFlags: UInt, pdwItemsReturned: CPointer<*>?, ppBuffer: CPointer<*>?): Int = checkHresult(abiIStillImageW_4(ptr, dwType, dwFlags, pdwItemsReturned, ppBuffer))
    fun GetDeviceList(dwType: UInt, dwFlags: UInt, pdwItemsReturned: CValuesRef<*>?, ppBuffer: CValuesRef<*>?): Int = memScoped { GetDeviceList(dwType, dwFlags, pdwItemsReturned?.getPointer(this), ppBuffer?.getPointer(this)) }
    fun GetDeviceInfo(pwszDeviceName: CPointer<*>?, ppBuffer: CPointer<*>?): Int = checkHresult(abiIStillImageW_5(ptr, pwszDeviceName, ppBuffer))
    fun GetDeviceInfo(pwszDeviceName: CValuesRef<*>?, ppBuffer: CValuesRef<*>?): Int = memScoped { GetDeviceInfo(pwszDeviceName?.getPointer(this), ppBuffer?.getPointer(this)) }
    fun CreateDevice(pwszDeviceName: CPointer<*>?, dwMode: UInt, pDevice: CPointer<*>?, punkOuter: CPointer<*>?): Int = checkHresult(abiIStillImageW_6(ptr, pwszDeviceName, dwMode, pDevice, punkOuter))
    fun CreateDevice(pwszDeviceName: CValuesRef<*>?, dwMode: UInt, pDevice: CValuesRef<*>?, punkOuter: CValuesRef<*>?): Int = memScoped { CreateDevice(pwszDeviceName?.getPointer(this), dwMode, pDevice?.getPointer(this), punkOuter?.getPointer(this)) }
    fun GetDeviceValue(pwszDeviceName: CPointer<*>?, pValueName: CPointer<*>?, pType: CPointer<*>?, pData: CPointer<*>?, cbData: CPointer<*>?): Int = checkHresult(abiIStillImageW_7(ptr, pwszDeviceName, pValueName, pType, pData, cbData))
    fun GetDeviceValue(pwszDeviceName: CValuesRef<*>?, pValueName: CValuesRef<*>?, pType: CValuesRef<*>?, pData: CValuesRef<*>?, cbData: CValuesRef<*>?): Int = memScoped { GetDeviceValue(pwszDeviceName?.getPointer(this), pValueName?.getPointer(this), pType?.getPointer(this), pData?.getPointer(this), cbData?.getPointer(this)) }
    fun SetDeviceValue(pwszDeviceName: CPointer<*>?, pValueName: CPointer<*>?, Type: UInt, pData: CPointer<*>?, cbData: UInt): Int = checkHresult(abiIStillImageW_8(ptr, pwszDeviceName, pValueName, Type, pData, cbData))
    fun SetDeviceValue(pwszDeviceName: CValuesRef<*>?, pValueName: CValuesRef<*>?, Type: UInt, pData: CValuesRef<*>?, cbData: UInt): Int = memScoped { SetDeviceValue(pwszDeviceName?.getPointer(this), pValueName?.getPointer(this), Type, pData?.getPointer(this), cbData) }
    fun GetSTILaunchInformation(pwszDeviceName: CPointer<*>?, pdwEventCode: CPointer<*>?, pwszEventName: CPointer<*>?): Int = checkHresult(abiIStillImageW_9(ptr, pwszDeviceName, pdwEventCode, pwszEventName))
    fun GetSTILaunchInformation(pwszDeviceName: CValuesRef<*>?, pdwEventCode: CValuesRef<*>?, pwszEventName: CValuesRef<*>?): Int = memScoped { GetSTILaunchInformation(pwszDeviceName?.getPointer(this), pdwEventCode?.getPointer(this), pwszEventName?.getPointer(this)) }
    fun RegisterLaunchApplication(pwszAppName: CPointer<*>?, pwszCommandLine: CPointer<*>?): Int = checkHresult(abiIStillImageW_10(ptr, pwszAppName, pwszCommandLine))
    fun RegisterLaunchApplication(pwszAppName: CValuesRef<*>?, pwszCommandLine: CValuesRef<*>?): Int = memScoped { RegisterLaunchApplication(pwszAppName?.getPointer(this), pwszCommandLine?.getPointer(this)) }
    fun UnregisterLaunchApplication(pwszAppName: CPointer<*>?): Int = checkHresult(abiIStillImageW_11(ptr, pwszAppName))
    fun UnregisterLaunchApplication(pwszAppName: CValuesRef<*>?): Int = memScoped { UnregisterLaunchApplication(pwszAppName?.getPointer(this)) }
    fun EnableHwNotifications(pwszDeviceName: CPointer<*>?, bNewState: Int): Int = checkHresult(abiIStillImageW_12(ptr, pwszDeviceName, bNewState))
    fun EnableHwNotifications(pwszDeviceName: CValuesRef<*>?, bNewState: Int): Int = memScoped { EnableHwNotifications(pwszDeviceName?.getPointer(this), bNewState) }
    fun GetHwNotificationState(pwszDeviceName: CPointer<*>?, pbCurrentState: CPointer<*>?): Int = checkHresult(abiIStillImageW_13(ptr, pwszDeviceName, pbCurrentState))
    fun GetHwNotificationState(pwszDeviceName: CValuesRef<*>?, pbCurrentState: CValuesRef<*>?): Int = memScoped { GetHwNotificationState(pwszDeviceName?.getPointer(this), pbCurrentState?.getPointer(this)) }
    fun RefreshDeviceBus(pwszDeviceName: CPointer<*>?): Int = checkHresult(abiIStillImageW_14(ptr, pwszDeviceName))
    fun RefreshDeviceBus(pwszDeviceName: CValuesRef<*>?): Int = memScoped { RefreshDeviceBus(pwszDeviceName?.getPointer(this)) }
    fun LaunchApplicationForDevice(pwszDeviceName: CPointer<*>?, pwszAppName: CPointer<*>?, pStiNotify: CPointer<*>?): Int = checkHresult(abiIStillImageW_15(ptr, pwszDeviceName, pwszAppName, pStiNotify))
    fun LaunchApplicationForDevice(pwszDeviceName: CValuesRef<*>?, pwszAppName: CValuesRef<*>?, pStiNotify: CValuesRef<*>?): Int = memScoped { LaunchApplicationForDevice(pwszDeviceName?.getPointer(this), pwszAppName?.getPointer(this), pStiNotify?.getPointer(this)) }
    fun SetupDeviceParameters(param0: CPointer<*>?): Int = checkHresult(abiIStillImageW_16(ptr, param0))
    fun SetupDeviceParameters(param0: CValuesRef<*>?): Int = memScoped { SetupDeviceParameters(param0?.getPointer(this)) }
    fun WriteToErrorLog(dwMessageType: UInt, pszMessage: CPointer<*>?): Int = checkHresult(abiIStillImageW_17(ptr, dwMessageType, pszMessage))
    fun WriteToErrorLog(dwMessageType: UInt, pszMessage: CValuesRef<*>?): Int = memScoped { WriteToErrorLog(dwMessageType, pszMessage?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x641bd880u, 0x2dc8u, 0x11d0u, 0x90ea00aa0060f86cuL)
    }
}

interface IStillImageWImpl {
    fun Initialize(hinst: COpaquePointer?, dwVersion: UInt): Int
    fun GetDeviceList(dwType: UInt, dwFlags: UInt, pdwItemsReturned: COpaquePointer?, ppBuffer: COpaquePointer?): Int
    fun GetDeviceInfo(pwszDeviceName: COpaquePointer?, ppBuffer: COpaquePointer?): Int
    fun CreateDevice(pwszDeviceName: COpaquePointer?, dwMode: UInt, pDevice: COpaquePointer?, punkOuter: COpaquePointer?): Int
    fun GetDeviceValue(pwszDeviceName: COpaquePointer?, pValueName: COpaquePointer?, pType: COpaquePointer?, pData: COpaquePointer?, cbData: COpaquePointer?): Int
    fun SetDeviceValue(pwszDeviceName: COpaquePointer?, pValueName: COpaquePointer?, Type: UInt, pData: COpaquePointer?, cbData: UInt): Int
    fun GetSTILaunchInformation(pwszDeviceName: COpaquePointer?, pdwEventCode: COpaquePointer?, pwszEventName: COpaquePointer?): Int
    fun RegisterLaunchApplication(pwszAppName: COpaquePointer?, pwszCommandLine: COpaquePointer?): Int
    fun UnregisterLaunchApplication(pwszAppName: COpaquePointer?): Int
    fun EnableHwNotifications(pwszDeviceName: COpaquePointer?, bNewState: Int): Int
    fun GetHwNotificationState(pwszDeviceName: COpaquePointer?, pbCurrentState: COpaquePointer?): Int
    fun RefreshDeviceBus(pwszDeviceName: COpaquePointer?): Int
    fun LaunchApplicationForDevice(pwszDeviceName: COpaquePointer?, pwszAppName: COpaquePointer?, pStiNotify: COpaquePointer?): Int
    fun SetupDeviceParameters(param0: COpaquePointer?): Int
    fun WriteToErrorLog(dwMessageType: UInt, pszMessage: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x641bd880u, 0x2dc8u, 0x11d0u, 0x90ea00aa0060f86cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x641bd880u, 0x2dc8u, 0x11d0u, 0x90ea00aa0060f86cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IStillImageWImpl).Initialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IStillImageWImpl).GetDeviceList(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IStillImageWImpl).GetDeviceInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IStillImageWImpl).CreateDevice(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IStillImageWImpl).GetDeviceValue(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as IStillImageWImpl).SetDeviceValue(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IStillImageWImpl).GetSTILaunchInformation(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IStillImageWImpl).RegisterLaunchApplication(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStillImageWImpl).UnregisterLaunchApplication(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IStillImageWImpl).EnableHwNotifications(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IStillImageWImpl).GetHwNotificationState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStillImageWImpl).RefreshDeviceBus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IStillImageWImpl).LaunchApplicationForDevice(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStillImageWImpl).SetupDeviceParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IStillImageWImpl).WriteToErrorLog(a0, a1) } },
            ))
        }
    }
}

class STINOTIFY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(84, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val guidNotificationCode: GUID get() = memberAt(4L)
    val abNotificationData: CPointer<UByteVar> get() = arrayMemberAt(20L)
}

class STISUBSCRIBE(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var dwFilter: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var hWndNotify: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hEvent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var uiNotificationMessage: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class STI_DEVICE_INFORMATIONW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(312, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DeviceType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szDeviceInternalName: CPointer<UShortVar> get() = arrayMemberAt(8L)
    val DeviceCapabilitiesA: STI_DEV_CAPS get() = memberAt(264L)
    var dwHardwareConfiguration: UInt
        get() = memberAt<UIntVar>(268L).value
        set(value) {
            memberAt<UIntVar>(268L).value = value
        }
    var pszVendorDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(272L).value
        set(value) {
            memberAt<COpaquePointerVar>(272L).value = value
        }
    var pszDeviceDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(280L).value
        set(value) {
            memberAt<COpaquePointerVar>(280L).value = value
        }
    var pszPortName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(288L).value
        set(value) {
            memberAt<COpaquePointerVar>(288L).value = value
        }
    var pszPropProvider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(296L).value
        set(value) {
            memberAt<COpaquePointerVar>(296L).value = value
        }
    var pszLocalName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(304L).value
        set(value) {
            memberAt<COpaquePointerVar>(304L).value = value
        }
}

typealias STI_DEVICE_MJ_TYPE = Int

const val StiDeviceTypeDefault: Int = 0

const val StiDeviceTypeScanner: Int = 1

const val StiDeviceTypeDigitalCamera: Int = 2

const val StiDeviceTypeStreamingVideo: Int = 3

class STI_DEVICE_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var StatusMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwOnlineState: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwHardwareStatusCode: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwEventHandlingState: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwPollingInterval: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class STI_DEV_CAPS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var dwGeneric: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class STI_DIAG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(540, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwBasicDiagCode: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwVendorDiagCode: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwStatusMask: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val sErrorInfo: _ERROR_INFOW get() = memberAt(16L)
}

class STI_USD_CAPS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwGenericCaps: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class STI_WIA_DEVICE_INFORMATIONW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(328, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DeviceType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szDeviceInternalName: CPointer<UShortVar> get() = arrayMemberAt(8L)
    val DeviceCapabilitiesA: STI_DEV_CAPS get() = memberAt(264L)
    var dwHardwareConfiguration: UInt
        get() = memberAt<UIntVar>(268L).value
        set(value) {
            memberAt<UIntVar>(268L).value = value
        }
    var pszVendorDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(272L).value
        set(value) {
            memberAt<COpaquePointerVar>(272L).value = value
        }
    var pszDeviceDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(280L).value
        set(value) {
            memberAt<COpaquePointerVar>(280L).value = value
        }
    var pszPortName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(288L).value
        set(value) {
            memberAt<COpaquePointerVar>(288L).value = value
        }
    var pszPropProvider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(296L).value
        set(value) {
            memberAt<COpaquePointerVar>(296L).value = value
        }
    var pszLocalName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(304L).value
        set(value) {
            memberAt<COpaquePointerVar>(304L).value = value
        }
    var pszUiDll: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(312L).value
        set(value) {
            memberAt<COpaquePointerVar>(312L).value = value
        }
    var pszServer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(320L).value
        set(value) {
            memberAt<COpaquePointerVar>(320L).value = value
        }
}

typealias SendToMode = Int

const val SEND_TO_FAX_RECIPIENT_ATTACHMENT: Int = 0

class _ERROR_INFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(524, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwGenericError: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwVendorError: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val szExtendedErrorText: CPointer<UShortVar> get() = arrayMemberAt(12L)
}

