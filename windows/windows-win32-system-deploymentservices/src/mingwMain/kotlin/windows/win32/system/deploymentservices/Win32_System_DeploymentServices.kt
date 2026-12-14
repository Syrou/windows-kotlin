@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.deploymentservices

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(94)

const val WDS_CLI_TRANSFER_ASYNCHRONOUS: UInt = 0x1u

const val WDS_CLI_NO_SPARSE_FILE: UInt = 0x2u

const val PXE_DHCP_SERVER_PORT: UInt = 0x43u

const val PXE_DHCP_CLIENT_PORT: UInt = 0x44u

const val PXE_SERVER_PORT: UInt = 0xfabu

const val PXE_DHCPV6_SERVER_PORT: UInt = 0x223u

const val PXE_DHCPV6_CLIENT_PORT: UInt = 0x222u

const val PXE_DHCP_FILE_SIZE: UInt = 0x80u

const val PXE_DHCP_SERVER_SIZE: UInt = 0x40u

const val PXE_DHCP_HWAADR_SIZE: UInt = 0x10u

const val PXE_DHCP_MAGIC_COOKIE_SIZE: UInt = 0x4u

const val PXE_REG_INDEX_TOP: UInt = 0x0u

const val PXE_REG_INDEX_BOTTOM: UInt = 0xffffffffu

const val PXE_CALLBACK_RECV_REQUEST: UInt = 0x0u

const val PXE_CALLBACK_SHUTDOWN: UInt = 0x1u

const val PXE_CALLBACK_SERVICE_CONTROL: UInt = 0x2u

const val PXE_CALLBACK_MAX: UInt = 0x3u

const val PXE_GSI_TRACE_ENABLED: UInt = 0x1u

const val PXE_GSI_SERVER_DUID: UInt = 0x2u

const val PXE_MAX_ADDRESS: UInt = 0x10u

const val PXE_ADDR_BROADCAST: UInt = 0x1u

const val PXE_ADDR_USE_PORT: UInt = 0x2u

const val PXE_ADDR_USE_ADDR: UInt = 0x4u

const val PXE_ADDR_USE_DHCP_RULES: UInt = 0x8u

const val PXE_DHCPV6_RELAY_HOP_COUNT_LIMIT: UInt = 0x20u

const val PXE_BA_NBP: UInt = 0x1u

const val PXE_BA_CUSTOM: UInt = 0x2u

const val PXE_BA_IGNORE: UInt = 0x3u

const val PXE_BA_REJECTED: UInt = 0x4u

const val PXE_TRACE_VERBOSE: UInt = 0x10000u

const val PXE_TRACE_INFO: UInt = 0x20000u

const val PXE_TRACE_WARNING: UInt = 0x40000u

const val PXE_TRACE_ERROR: UInt = 0x80000u

const val PXE_TRACE_FATAL: UInt = 0x100000u

const val PXE_PROV_ATTR_FILTER: UInt = 0x0u

const val PXE_PROV_ATTR_FILTER_IPV6: UInt = 0x1u

const val PXE_PROV_ATTR_IPV6_CAPABLE: UInt = 0x2u

const val PXE_PROV_FILTER_ALL: UInt = 0x0u

const val PXE_PROV_FILTER_DHCP_ONLY: UInt = 0x1u

const val PXE_PROV_FILTER_PXE_ONLY: UInt = 0x2u

const val MC_SERVER_CURRENT_VERSION: UInt = 0x1u

const val TRANSPORTPROVIDER_CURRENT_VERSION: UInt = 0x1u

const val WDS_MC_TRACE_VERBOSE: UInt = 0x10000u

const val WDS_MC_TRACE_INFO: UInt = 0x20000u

const val WDS_MC_TRACE_WARNING: UInt = 0x40000u

const val WDS_MC_TRACE_ERROR: UInt = 0x80000u

const val WDS_MC_TRACE_FATAL: UInt = 0x100000u

const val WDS_TRANSPORTCLIENT_CURRENT_API_VERSION: UInt = 0x1u

const val WDS_TRANSPORTCLIENT_PROTOCOL_MULTICAST: UInt = 0x1u

const val WDS_TRANSPORTCLIENT_NO_CACHE: UInt = 0x0u

const val WDS_TRANSPORTCLIENT_STATUS_IN_PROGRESS: UInt = 0x1u

const val WDS_TRANSPORTCLIENT_STATUS_SUCCESS: UInt = 0x2u

const val WDS_TRANSPORTCLIENT_STATUS_FAILURE: UInt = 0x3u

const val WDSTRANSPORT_RESOURCE_UTILIZATION_UNKNOWN: UInt = 0xffu

const val WDSBP_PK_TYPE_DHCP: UInt = 0x1u

const val WDSBP_PK_TYPE_WDSNBP: UInt = 0x2u

const val WDSBP_PK_TYPE_BCD: UInt = 0x4u

const val WDSBP_PK_TYPE_DHCPV6: UInt = 0x8u

const val WDSBP_OPT_TYPE_NONE: UInt = 0x0u

const val WDSBP_OPT_TYPE_BYTE: UInt = 0x1u

const val WDSBP_OPT_TYPE_USHORT: UInt = 0x2u

const val WDSBP_OPT_TYPE_ULONG: UInt = 0x3u

const val WDSBP_OPT_TYPE_WSTR: UInt = 0x4u

const val WDSBP_OPT_TYPE_STR: UInt = 0x5u

const val WDSBP_OPT_TYPE_IP4: UInt = 0x6u

const val WDSBP_OPT_TYPE_IP6: UInt = 0x7u

const val WDSBP_OPTVAL_ACTION_APPROVAL: UInt = 0x1u

const val WDSBP_OPTVAL_ACTION_REFERRAL: UInt = 0x3u

const val WDSBP_OPTVAL_ACTION_ABORT: UInt = 0x5u

const val WDSBP_OPTVAL_PXE_PROMPT_OPTIN: UInt = 0x1u

const val WDSBP_OPTVAL_PXE_PROMPT_NOPROMPT: UInt = 0x2u

const val WDSBP_OPTVAL_PXE_PROMPT_OPTOUT: UInt = 0x3u

const val WDSBP_OPTVAL_NBP_VER_7: UInt = 0x700u

const val WDSBP_OPTVAL_NBP_VER_8: UInt = 0x800u

const val FACILITY_WDSMCSERVER: UInt = 0x121u

const val FACILITY_WDSMCCLIENT: UInt = 0x122u

const val WDSMCSERVER_CATEGORY: Int = 1

const val WDSMCCLIENT_CATEGORY: Int = 2

const val WDSMCS_E_SESSION_SHUTDOWN_IN_PROGRESS: Int = -1054801664

const val WDSMCS_E_REQCALLBACKS_NOT_REG: Int = -1054801663

const val WDSMCS_E_INCOMPATIBLE_VERSION: Int = -1054801662

const val WDSMCS_E_CONTENT_NOT_FOUND: Int = -1054801661

const val WDSMCS_E_CLIENT_NOT_FOUND: Int = -1054801660

const val WDSMCS_E_NAMESPACE_NOT_FOUND: Int = -1054801659

const val WDSMCS_E_CONTENT_PROVIDER_NOT_FOUND: Int = -1054801658

const val WDSMCS_E_NAMESPACE_ALREADY_EXISTS: Int = -1054801657

const val WDSMCS_E_NAMESPACE_SHUTDOWN_IN_PROGRESS: Int = -1054801656

const val WDSMCS_E_NAMESPACE_ALREADY_STARTED: Int = -1054801655

const val WDSMCS_E_NS_START_FAILED_NO_CLIENTS: Int = -1054801654

const val WDSMCS_E_START_TIME_IN_PAST: Int = -1054801653

const val WDSMCS_E_PACKET_NOT_HASHED: Int = -1054801652

const val WDSMCS_E_PACKET_NOT_SIGNED: Int = -1054801651

const val WDSMCS_E_PACKET_HAS_SECURITY: Int = -1054801650

const val WDSMCS_E_PACKET_NOT_CHECKSUMED: Int = -1054801649

const val WDSMCS_E_CLIENT_DOESNOT_SUPPORT_SECURITY_MODE: Int = -1054801648

const val EVT_WDSMCS_S_PARAMETERS_READ: Int = 1092682240

const val EVT_WDSMCS_E_PARAMETERS_READ_FAILED: Int = -1054801407

const val EVT_WDSMCS_E_DUPLICATE_MULTICAST_ADDR: Int = -1054801406

const val EVT_WDSMCS_E_NON_WDS_DUPLICATE_MULTICAST_ADDR: Int = -1054801405

const val EVT_WDSMCS_E_CP_DLL_LOAD_FAILED: Int = -1054801328

const val EVT_WDSMCS_E_CP_INIT_FUNC_MISSING: Int = -1054801327

const val EVT_WDSMCS_E_CP_INIT_FUNC_FAILED: Int = -1054801326

const val EVT_WDSMCS_E_CP_INCOMPATIBLE_SERVER_VERSION: Int = -1054801325

const val EVT_WDSMCS_E_CP_CALLBACKS_NOT_REG: Int = -1054801324

const val EVT_WDSMCS_E_CP_SHUTDOWN_FUNC_FAILED: Int = -1054801323

const val EVT_WDSMCS_E_CP_MEMORY_LEAK: Int = -1054801322

const val EVT_WDSMCS_E_CP_OPEN_INSTANCE_FAILED: Int = -1054801321

const val EVT_WDSMCS_E_CP_CLOSE_INSTANCE_FAILED: Int = -1054801320

const val EVT_WDSMCS_E_CP_OPEN_CONTENT_FAILED: Int = -1054801319

const val EVT_WDSMCS_W_CP_DLL_LOAD_FAILED_NOT_CRITICAL: Int = -2128543142

const val EVT_WDSMCS_E_CP_DLL_LOAD_FAILED_CRITICAL: Int = -1054801317

const val EVT_WDSMCS_E_NSREG_START_TIME_IN_PAST: Int = -1054801152

const val EVT_WDSMCS_E_NSREG_CONTENT_PROVIDER_NOT_REG: Int = -1054801151

const val EVT_WDSMCS_E_NSREG_NAMESPACE_EXISTS: Int = -1054801150

const val EVT_WDSMCS_E_NSREG_FAILURE: Int = -1054801149

const val WDSTPC_E_CALLBACKS_NOT_REG: Int = -1054735616

const val WDSTPC_E_ALREADY_COMPLETED: Int = -1054735615

const val WDSTPC_E_ALREADY_IN_PROGRESS: Int = -1054735614

const val WDSTPC_E_UNKNOWN_ERROR: Int = -1054735613

const val WDSTPC_E_NOT_INITIALIZED: Int = -1054735612

const val WDSTPC_E_KICKED_POLICY_NOT_MET: Int = -1054735611

const val WDSTPC_E_KICKED_FALLBACK: Int = -1054735610

const val WDSTPC_E_KICKED_FAIL: Int = -1054735609

const val WDSTPC_E_KICKED_UNKNOWN: Int = -1054735608

const val WDSTPC_E_MULTISTREAM_NOT_ENABLED: Int = -1054735607

const val WDSTPC_E_ALREADY_IN_LOWEST_SESSION: Int = -1054735606

const val WDSTPC_E_CLIENT_DEMOTE_NOT_SUPPORTED: Int = -1054735605

const val WDSTPC_E_NO_IP4_INTERFACE: Int = -1054735604

const val WDSTPTC_E_WIM_APPLY_REQUIRES_REFERENCE_IMAGE: Int = -1054735603

const val FACILITY_WDSTPTMGMT: UInt = 0x110u

const val WDSTPTMGMT_CATEGORY: Int = 1

const val WDSTPTMGMT_E_INVALID_PROPERTY: Int = -1055915776

const val WDSTPTMGMT_E_INVALID_OPERATION: Int = -1055915775

const val WDSTPTMGMT_E_INVALID_CLASS: Int = -1055915774

const val WDSTPTMGMT_E_CONTENT_PROVIDER_ALREADY_REGISTERED: Int = -1055915773

const val WDSTPTMGMT_E_CONTENT_PROVIDER_NOT_REGISTERED: Int = -1055915772

const val WDSTPTMGMT_E_INVALID_CONTENT_PROVIDER_NAME: Int = -1055915771

const val WDSTPTMGMT_E_TRANSPORT_SERVER_ROLE_NOT_CONFIGURED: Int = -1055915770

const val WDSTPTMGMT_E_NAMESPACE_ALREADY_REGISTERED: Int = -1055915769

const val WDSTPTMGMT_E_NAMESPACE_NOT_REGISTERED: Int = -1055915768

const val WDSTPTMGMT_E_CANNOT_REINITIALIZE_OBJECT: Int = -1055915767

const val WDSTPTMGMT_E_INVALID_NAMESPACE_NAME: Int = -1055915766

const val WDSTPTMGMT_E_INVALID_NAMESPACE_DATA: Int = -1055915765

const val WDSTPTMGMT_E_NAMESPACE_READ_ONLY: Int = -1055915764

const val WDSTPTMGMT_E_INVALID_NAMESPACE_START_TIME: Int = -1055915763

const val WDSTPTMGMT_E_INVALID_DIAGNOSTICS_COMPONENTS: Int = -1055915762

const val WDSTPTMGMT_E_CANNOT_REFRESH_DIRTY_OBJECT: Int = -1055915761

const val WDSTPTMGMT_E_INVALID_SERVICE_IP_ADDRESS_RANGE: Int = -1055915760

const val WDSTPTMGMT_E_INVALID_SERVICE_PORT_RANGE: Int = -1055915759

const val WDSTPTMGMT_E_INVALID_NAMESPACE_START_PARAMETERS: Int = -1055915758

const val WDSTPTMGMT_E_TRANSPORT_SERVER_UNAVAILABLE: Int = -1055915757

const val WDSTPTMGMT_E_NAMESPACE_NOT_ON_SERVER: Int = -1055915756

const val WDSTPTMGMT_E_NAMESPACE_REMOVED_FROM_SERVER: Int = -1055915755

const val WDSTPTMGMT_E_INVALID_IP_ADDRESS: Int = -1055915754

const val WDSTPTMGMT_E_INVALID_IPV4_MULTICAST_ADDRESS: Int = -1055915753

const val WDSTPTMGMT_E_INVALID_IPV6_MULTICAST_ADDRESS: Int = -1055915752

const val WDSTPTMGMT_E_IPV6_NOT_SUPPORTED: Int = -1055915751

const val WDSTPTMGMT_E_INVALID_IPV6_MULTICAST_ADDRESS_SOURCE: Int = -1055915750

const val WDSTPTMGMT_E_INVALID_MULTISTREAM_STREAM_COUNT: Int = -1055915749

const val WDSTPTMGMT_E_INVALID_AUTO_DISCONNECT_THRESHOLD: Int = -1055915748

const val WDSTPTMGMT_E_MULTICAST_SESSION_POLICY_NOT_SUPPORTED: Int = -1055915747

const val WDSTPTMGMT_E_INVALID_SLOW_CLIENT_HANDLING_TYPE: Int = -1055915746

const val WDSTPTMGMT_E_NETWORK_PROFILES_NOT_SUPPORTED: Int = -1055915745

const val WDSTPTMGMT_E_UDP_PORT_POLICY_NOT_SUPPORTED: Int = -1055915744

const val WDSTPTMGMT_E_TFTP_MAX_BLOCKSIZE_NOT_SUPPORTED: Int = -1055915743

const val WDSTPTMGMT_E_TFTP_VAR_WINDOW_NOT_SUPPORTED: Int = -1055915742

const val WDSTPTMGMT_E_INVALID_TFTP_MAX_BLOCKSIZE: Int = -1055915741

const val WdsCliFlagEnumFilterVersion: Int = 1

const val WdsCliFlagEnumFilterFirmware: Int = 2

const val WDS_LOG_TYPE_CLIENT_ERROR: Int = 1

const val WDS_LOG_TYPE_CLIENT_STARTED: Int = 2

const val WDS_LOG_TYPE_CLIENT_FINISHED: Int = 3

const val WDS_LOG_TYPE_CLIENT_IMAGE_SELECTED: Int = 4

const val WDS_LOG_TYPE_CLIENT_APPLY_STARTED: Int = 5

const val WDS_LOG_TYPE_CLIENT_APPLY_FINISHED: Int = 6

const val WDS_LOG_TYPE_CLIENT_GENERIC_MESSAGE: Int = 7

const val WDS_LOG_TYPE_CLIENT_UNATTEND_MODE: Int = 8

const val WDS_LOG_TYPE_CLIENT_TRANSFER_START: Int = 9

const val WDS_LOG_TYPE_CLIENT_TRANSFER_END: Int = 10

const val WDS_LOG_TYPE_CLIENT_TRANSFER_DOWNGRADE: Int = 11

const val WDS_LOG_TYPE_CLIENT_DOMAINJOINERROR: Int = 12

const val WDS_LOG_TYPE_CLIENT_POST_ACTIONS_START: Int = 13

const val WDS_LOG_TYPE_CLIENT_POST_ACTIONS_END: Int = 14

const val WDS_LOG_TYPE_CLIENT_APPLY_STARTED_2: Int = 15

const val WDS_LOG_TYPE_CLIENT_APPLY_FINISHED_2: Int = 16

const val WDS_LOG_TYPE_CLIENT_DOMAINJOINERROR_2: Int = 17

const val WDS_LOG_TYPE_CLIENT_DRIVER_PACKAGE_NOT_ACCESSIBLE: Int = 18

const val WDS_LOG_TYPE_CLIENT_OFFLINE_DRIVER_INJECTION_START: Int = 19

const val WDS_LOG_TYPE_CLIENT_OFFLINE_DRIVER_INJECTION_END: Int = 20

const val WDS_LOG_TYPE_CLIENT_OFFLINE_DRIVER_INJECTION_FAILURE: Int = 21

const val WDS_LOG_TYPE_CLIENT_IMAGE_SELECTED2: Int = 22

const val WDS_LOG_TYPE_CLIENT_IMAGE_SELECTED3: Int = 23

const val WDS_LOG_TYPE_CLIENT_MAX_CODE: Int = 24

const val WDS_LOG_LEVEL_DISABLED: Int = 0

const val WDS_LOG_LEVEL_ERROR: Int = 1

const val WDS_LOG_LEVEL_WARNING: Int = 2

const val WDS_LOG_LEVEL_INFO: Int = 3

fun WdsCliClose(Handle: CPointer<*>?): Int = proc(procs, 0, "WDSCLIENTAPI.dll", "WdsCliClose").toCPointer<CFunction<(Long) -> Int>>()!!(address(Handle))

fun WdsCliClose(Handle: CValuesRef<*>?): Int = memScoped { WdsCliClose(Handle?.getPointer(this)) }

fun WdsCliRegisterTrace(pfn: CPointer<*>?): Int = proc(procs, 1, "WDSCLIENTAPI.dll", "WdsCliRegisterTrace").toCPointer<CFunction<(Long) -> Int>>()!!(address(pfn))

fun WdsCliRegisterTrace(pfn: CValuesRef<*>?): Int = memScoped { WdsCliRegisterTrace(pfn?.getPointer(this)) }

fun WdsCliFreeStringArray(ppwszArray: CPointer<*>?, ulCount: UInt): Int = proc(procs, 2, "WDSCLIENTAPI.dll", "WdsCliFreeStringArray").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(ppwszArray), ulCount.toInt())

fun WdsCliFreeStringArray(ppwszArray: CValuesRef<*>?, ulCount: UInt): Int = memScoped { WdsCliFreeStringArray(ppwszArray?.getPointer(this), ulCount) }

fun WdsCliFindFirstImage(hSession: CPointer<*>?, phFindHandle: CPointer<*>?): Int = proc(procs, 3, "WDSCLIENTAPI.dll", "WdsCliFindFirstImage").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hSession), address(phFindHandle))

fun WdsCliFindFirstImage(hSession: CValuesRef<*>?, phFindHandle: CValuesRef<*>?): Int = memScoped { WdsCliFindFirstImage(hSession?.getPointer(this), phFindHandle?.getPointer(this)) }

fun WdsCliFindNextImage(Handle: CPointer<*>?): Int = proc(procs, 4, "WDSCLIENTAPI.dll", "WdsCliFindNextImage").toCPointer<CFunction<(Long) -> Int>>()!!(address(Handle))

fun WdsCliFindNextImage(Handle: CValuesRef<*>?): Int = memScoped { WdsCliFindNextImage(Handle?.getPointer(this)) }

fun WdsCliGetEnumerationFlags(Handle: CPointer<*>?, pdwFlags: CPointer<*>?): Int = proc(procs, 5, "WDSCLIENTAPI.dll", "WdsCliGetEnumerationFlags").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Handle), address(pdwFlags))

fun WdsCliGetEnumerationFlags(Handle: CValuesRef<*>?, pdwFlags: CValuesRef<*>?): Int = memScoped { WdsCliGetEnumerationFlags(Handle?.getPointer(this), pdwFlags?.getPointer(this)) }

fun WdsCliGetImageHandleFromFindHandle(FindHandle: CPointer<*>?, phImageHandle: CPointer<*>?): Int = proc(procs, 6, "WDSCLIENTAPI.dll", "WdsCliGetImageHandleFromFindHandle").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(FindHandle), address(phImageHandle))

fun WdsCliGetImageHandleFromFindHandle(FindHandle: CValuesRef<*>?, phImageHandle: CValuesRef<*>?): Int = memScoped { WdsCliGetImageHandleFromFindHandle(FindHandle?.getPointer(this), phImageHandle?.getPointer(this)) }

fun WdsCliGetImageHandleFromTransferHandle(hTransfer: CPointer<*>?, phImageHandle: CPointer<*>?): Int = proc(procs, 7, "WDSCLIENTAPI.dll", "WdsCliGetImageHandleFromTransferHandle").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hTransfer), address(phImageHandle))

fun WdsCliGetImageHandleFromTransferHandle(hTransfer: CValuesRef<*>?, phImageHandle: CValuesRef<*>?): Int = memScoped { WdsCliGetImageHandleFromTransferHandle(hTransfer?.getPointer(this), phImageHandle?.getPointer(this)) }

fun WdsCliCreateSession(pwszServer: CPointer<*>?, pCred: CPointer<*>?, phSession: CPointer<*>?): Int = proc(procs, 8, "WDSCLIENTAPI.dll", "WdsCliCreateSession").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pwszServer), address(pCred), address(phSession))

fun WdsCliCreateSession(pwszServer: CValuesRef<*>?, pCred: CValuesRef<*>?, phSession: CValuesRef<*>?): Int = memScoped { WdsCliCreateSession(pwszServer?.getPointer(this), pCred?.getPointer(this), phSession?.getPointer(this)) }

fun WdsCliAuthorizeSession(hSession: CPointer<*>?, pCred: CPointer<*>?): Int = proc(procs, 9, "WDSCLIENTAPI.dll", "WdsCliAuthorizeSession").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hSession), address(pCred))

fun WdsCliAuthorizeSession(hSession: CValuesRef<*>?, pCred: CValuesRef<*>?): Int = memScoped { WdsCliAuthorizeSession(hSession?.getPointer(this), pCred?.getPointer(this)) }

fun WdsCliInitializeLog(hSession: CPointer<*>?, ulClientArchitecture: UInt, pwszClientId: CPointer<*>?, pwszClientAddress: CPointer<*>?): Int = proc(procs, 10, "WDSCLIENTAPI.dll", "WdsCliInitializeLog").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hSession), ulClientArchitecture.toInt(), address(pwszClientId), address(pwszClientAddress))

fun WdsCliInitializeLog(hSession: CValuesRef<*>?, ulClientArchitecture: UInt, pwszClientId: CValuesRef<*>?, pwszClientAddress: CValuesRef<*>?): Int = memScoped { WdsCliInitializeLog(hSession?.getPointer(this), ulClientArchitecture, pwszClientId?.getPointer(this), pwszClientAddress?.getPointer(this)) }

fun WdsCliLog(hSession: CPointer<*>?, ulLogLevel: UInt, ulMessageCode: UInt): Int = proc(procs, 11, "WDSCLIENTAPI.dll", "WdsCliLog").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hSession), ulLogLevel.toInt(), ulMessageCode.toInt())

fun WdsCliLog(hSession: CValuesRef<*>?, ulLogLevel: UInt, ulMessageCode: UInt): Int = memScoped { WdsCliLog(hSession?.getPointer(this), ulLogLevel, ulMessageCode) }

fun WdsCliGetImageName(hIfh: CPointer<*>?, ppwszValue: CPointer<*>?): Int = proc(procs, 12, "WDSCLIENTAPI.dll", "WdsCliGetImageName").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hIfh), address(ppwszValue))

fun WdsCliGetImageName(hIfh: CValuesRef<*>?, ppwszValue: CValuesRef<*>?): Int = memScoped { WdsCliGetImageName(hIfh?.getPointer(this), ppwszValue?.getPointer(this)) }

fun WdsCliGetImageDescription(hIfh: CPointer<*>?, ppwszValue: CPointer<*>?): Int = proc(procs, 13, "WDSCLIENTAPI.dll", "WdsCliGetImageDescription").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hIfh), address(ppwszValue))

fun WdsCliGetImageDescription(hIfh: CValuesRef<*>?, ppwszValue: CValuesRef<*>?): Int = memScoped { WdsCliGetImageDescription(hIfh?.getPointer(this), ppwszValue?.getPointer(this)) }

fun WdsCliGetImageType(hIfh: CPointer<*>?, pImageType: CPointer<*>?): Int = proc(procs, 14, "WDSCLIENTAPI.dll", "WdsCliGetImageType").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hIfh), address(pImageType))

fun WdsCliGetImageType(hIfh: CValuesRef<*>?, pImageType: CValuesRef<*>?): Int = memScoped { WdsCliGetImageType(hIfh?.getPointer(this), pImageType?.getPointer(this)) }

fun WdsCliGetImageFiles(hIfh: CPointer<*>?, pppwszFiles: CPointer<*>?, pdwCount: CPointer<*>?): Int = proc(procs, 15, "WDSCLIENTAPI.dll", "WdsCliGetImageFiles").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hIfh), address(pppwszFiles), address(pdwCount))

fun WdsCliGetImageFiles(hIfh: CValuesRef<*>?, pppwszFiles: CValuesRef<*>?, pdwCount: CValuesRef<*>?): Int = memScoped { WdsCliGetImageFiles(hIfh?.getPointer(this), pppwszFiles?.getPointer(this), pdwCount?.getPointer(this)) }

fun WdsCliGetImageLanguage(hIfh: CPointer<*>?, ppwszValue: CPointer<*>?): Int = proc(procs, 16, "WDSCLIENTAPI.dll", "WdsCliGetImageLanguage").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hIfh), address(ppwszValue))

fun WdsCliGetImageLanguage(hIfh: CValuesRef<*>?, ppwszValue: CValuesRef<*>?): Int = memScoped { WdsCliGetImageLanguage(hIfh?.getPointer(this), ppwszValue?.getPointer(this)) }

fun WdsCliGetImageLanguages(hIfh: CPointer<*>?, pppszValues: CPointer<*>?, pdwNumValues: CPointer<*>?): Int = proc(procs, 17, "WDSCLIENTAPI.dll", "WdsCliGetImageLanguages").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hIfh), address(pppszValues), address(pdwNumValues))

fun WdsCliGetImageLanguages(hIfh: CValuesRef<*>?, pppszValues: CValuesRef<*>?, pdwNumValues: CValuesRef<*>?): Int = memScoped { WdsCliGetImageLanguages(hIfh?.getPointer(this), pppszValues?.getPointer(this), pdwNumValues?.getPointer(this)) }

fun WdsCliGetImageVersion(hIfh: CPointer<*>?, ppwszValue: CPointer<*>?): Int = proc(procs, 18, "WDSCLIENTAPI.dll", "WdsCliGetImageVersion").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hIfh), address(ppwszValue))

fun WdsCliGetImageVersion(hIfh: CValuesRef<*>?, ppwszValue: CValuesRef<*>?): Int = memScoped { WdsCliGetImageVersion(hIfh?.getPointer(this), ppwszValue?.getPointer(this)) }

fun WdsCliGetImagePath(hIfh: CPointer<*>?, ppwszValue: CPointer<*>?): Int = proc(procs, 19, "WDSCLIENTAPI.dll", "WdsCliGetImagePath").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hIfh), address(ppwszValue))

fun WdsCliGetImagePath(hIfh: CValuesRef<*>?, ppwszValue: CValuesRef<*>?): Int = memScoped { WdsCliGetImagePath(hIfh?.getPointer(this), ppwszValue?.getPointer(this)) }

fun WdsCliGetImageIndex(hIfh: CPointer<*>?, pdwValue: CPointer<*>?): Int = proc(procs, 20, "WDSCLIENTAPI.dll", "WdsCliGetImageIndex").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hIfh), address(pdwValue))

fun WdsCliGetImageIndex(hIfh: CValuesRef<*>?, pdwValue: CValuesRef<*>?): Int = memScoped { WdsCliGetImageIndex(hIfh?.getPointer(this), pdwValue?.getPointer(this)) }

fun WdsCliGetImageArchitecture(hIfh: CPointer<*>?, pdwValue: CPointer<*>?): Int = proc(procs, 21, "WDSCLIENTAPI.dll", "WdsCliGetImageArchitecture").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hIfh), address(pdwValue))

fun WdsCliGetImageArchitecture(hIfh: CValuesRef<*>?, pdwValue: CValuesRef<*>?): Int = memScoped { WdsCliGetImageArchitecture(hIfh?.getPointer(this), pdwValue?.getPointer(this)) }

fun WdsCliGetImageLastModifiedTime(hIfh: CPointer<*>?, ppSysTimeValue: CPointer<*>?): Int = proc(procs, 22, "WDSCLIENTAPI.dll", "WdsCliGetImageLastModifiedTime").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hIfh), address(ppSysTimeValue))

fun WdsCliGetImageLastModifiedTime(hIfh: CValuesRef<*>?, ppSysTimeValue: CValuesRef<*>?): Int = memScoped { WdsCliGetImageLastModifiedTime(hIfh?.getPointer(this), ppSysTimeValue?.getPointer(this)) }

fun WdsCliGetImageSize(hIfh: CPointer<*>?, pullValue: CPointer<*>?): Int = proc(procs, 23, "WDSCLIENTAPI.dll", "WdsCliGetImageSize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hIfh), address(pullValue))

fun WdsCliGetImageSize(hIfh: CValuesRef<*>?, pullValue: CValuesRef<*>?): Int = memScoped { WdsCliGetImageSize(hIfh?.getPointer(this), pullValue?.getPointer(this)) }

fun WdsCliGetImageHalName(hIfh: CPointer<*>?, ppwszValue: CPointer<*>?): Int = proc(procs, 24, "WDSCLIENTAPI.dll", "WdsCliGetImageHalName").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hIfh), address(ppwszValue))

fun WdsCliGetImageHalName(hIfh: CValuesRef<*>?, ppwszValue: CValuesRef<*>?): Int = memScoped { WdsCliGetImageHalName(hIfh?.getPointer(this), ppwszValue?.getPointer(this)) }

fun WdsCliGetImageGroup(hIfh: CPointer<*>?, ppwszValue: CPointer<*>?): Int = proc(procs, 25, "WDSCLIENTAPI.dll", "WdsCliGetImageGroup").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hIfh), address(ppwszValue))

fun WdsCliGetImageGroup(hIfh: CValuesRef<*>?, ppwszValue: CValuesRef<*>?): Int = memScoped { WdsCliGetImageGroup(hIfh?.getPointer(this), ppwszValue?.getPointer(this)) }

fun WdsCliGetImageNamespace(hIfh: CPointer<*>?, ppwszValue: CPointer<*>?): Int = proc(procs, 26, "WDSCLIENTAPI.dll", "WdsCliGetImageNamespace").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hIfh), address(ppwszValue))

fun WdsCliGetImageNamespace(hIfh: CValuesRef<*>?, ppwszValue: CValuesRef<*>?): Int = memScoped { WdsCliGetImageNamespace(hIfh?.getPointer(this), ppwszValue?.getPointer(this)) }

fun WdsCliGetImageParameter(hIfh: CPointer<*>?, ParamType: Int, pResponse: CPointer<*>?, uResponseLen: UInt): Int = proc(procs, 27, "WDSCLIENTAPI.dll", "WdsCliGetImageParameter").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(hIfh), ParamType, address(pResponse), uResponseLen.toInt())

fun WdsCliGetImageParameter(hIfh: CValuesRef<*>?, ParamType: Int, pResponse: CValuesRef<*>?, uResponseLen: UInt): Int = memScoped { WdsCliGetImageParameter(hIfh?.getPointer(this), ParamType, pResponse?.getPointer(this), uResponseLen) }

fun WdsCliGetTransferSize(hIfh: CPointer<*>?, pullValue: CPointer<*>?): Int = proc(procs, 28, "WDSCLIENTAPI.dll", "WdsCliGetTransferSize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hIfh), address(pullValue))

fun WdsCliGetTransferSize(hIfh: CValuesRef<*>?, pullValue: CValuesRef<*>?): Int = memScoped { WdsCliGetTransferSize(hIfh?.getPointer(this), pullValue?.getPointer(this)) }

fun WdsCliSetTransferBufferSize(ulSizeInBytes: UInt): Unit = proc(procs, 29, "WDSCLIENTAPI.dll", "WdsCliSetTransferBufferSize").toCPointer<CFunction<(Int) -> Unit>>()!!(ulSizeInBytes.toInt())

fun WdsCliTransferImage(hImage: CPointer<*>?, pwszLocalPath: CPointer<*>?, dwFlags: UInt, dwReserved: UInt, pfnWdsCliCallback: CPointer<*>?, pvUserData: CPointer<*>?, phTransfer: CPointer<*>?): Int = proc(procs, 30, "WDSCLIENTAPI.dll", "WdsCliTransferImage").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(hImage), address(pwszLocalPath), dwFlags.toInt(), dwReserved.toInt(), address(pfnWdsCliCallback), address(pvUserData), address(phTransfer))

fun WdsCliTransferImage(hImage: CValuesRef<*>?, pwszLocalPath: CValuesRef<*>?, dwFlags: UInt, dwReserved: UInt, pfnWdsCliCallback: CValuesRef<*>?, pvUserData: CValuesRef<*>?, phTransfer: CValuesRef<*>?): Int = memScoped { WdsCliTransferImage(hImage?.getPointer(this), pwszLocalPath?.getPointer(this), dwFlags, dwReserved, pfnWdsCliCallback?.getPointer(this), pvUserData?.getPointer(this), phTransfer?.getPointer(this)) }

fun WdsCliTransferFile(pwszServer: CPointer<*>?, pwszNamespace: CPointer<*>?, pwszRemoteFilePath: CPointer<*>?, pwszLocalFilePath: CPointer<*>?, dwFlags: UInt, dwReserved: UInt, pfnWdsCliCallback: CPointer<*>?, pvUserData: CPointer<*>?, phTransfer: CPointer<*>?): Int = proc(procs, 31, "WDSCLIENTAPI.dll", "WdsCliTransferFile").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(pwszServer), address(pwszNamespace), address(pwszRemoteFilePath), address(pwszLocalFilePath), dwFlags.toInt(), dwReserved.toInt(), address(pfnWdsCliCallback), address(pvUserData), address(phTransfer))

fun WdsCliTransferFile(pwszServer: CValuesRef<*>?, pwszNamespace: CValuesRef<*>?, pwszRemoteFilePath: CValuesRef<*>?, pwszLocalFilePath: CValuesRef<*>?, dwFlags: UInt, dwReserved: UInt, pfnWdsCliCallback: CValuesRef<*>?, pvUserData: CValuesRef<*>?, phTransfer: CValuesRef<*>?): Int = memScoped { WdsCliTransferFile(pwszServer?.getPointer(this), pwszNamespace?.getPointer(this), pwszRemoteFilePath?.getPointer(this), pwszLocalFilePath?.getPointer(this), dwFlags, dwReserved, pfnWdsCliCallback?.getPointer(this), pvUserData?.getPointer(this), phTransfer?.getPointer(this)) }

fun WdsCliCancelTransfer(hTransfer: CPointer<*>?): Int = proc(procs, 32, "WDSCLIENTAPI.dll", "WdsCliCancelTransfer").toCPointer<CFunction<(Long) -> Int>>()!!(address(hTransfer))

fun WdsCliCancelTransfer(hTransfer: CValuesRef<*>?): Int = memScoped { WdsCliCancelTransfer(hTransfer?.getPointer(this)) }

fun WdsCliWaitForTransfer(hTransfer: CPointer<*>?): Int = proc(procs, 33, "WDSCLIENTAPI.dll", "WdsCliWaitForTransfer").toCPointer<CFunction<(Long) -> Int>>()!!(address(hTransfer))

fun WdsCliWaitForTransfer(hTransfer: CValuesRef<*>?): Int = memScoped { WdsCliWaitForTransfer(hTransfer?.getPointer(this)) }

fun WdsCliObtainDriverPackages(hImage: CPointer<*>?, ppwszServerName: CPointer<*>?, pppwszDriverPackages: CPointer<*>?, pulCount: CPointer<*>?): Int = proc(procs, 34, "WDSCLIENTAPI.dll", "WdsCliObtainDriverPackages").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hImage), address(ppwszServerName), address(pppwszDriverPackages), address(pulCount))

fun WdsCliObtainDriverPackages(hImage: CValuesRef<*>?, ppwszServerName: CValuesRef<*>?, pppwszDriverPackages: CValuesRef<*>?, pulCount: CValuesRef<*>?): Int = memScoped { WdsCliObtainDriverPackages(hImage?.getPointer(this), ppwszServerName?.getPointer(this), pppwszDriverPackages?.getPointer(this), pulCount?.getPointer(this)) }

fun WdsCliObtainDriverPackagesEx(hSession: CPointer<*>?, pwszMachineInfo: CPointer<*>?, ppwszServerName: CPointer<*>?, pppwszDriverPackages: CPointer<*>?, pulCount: CPointer<*>?): Int = proc(procs, 35, "WDSCLIENTAPI.dll", "WdsCliObtainDriverPackagesEx").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hSession), address(pwszMachineInfo), address(ppwszServerName), address(pppwszDriverPackages), address(pulCount))

fun WdsCliObtainDriverPackagesEx(hSession: CValuesRef<*>?, pwszMachineInfo: CValuesRef<*>?, ppwszServerName: CValuesRef<*>?, pppwszDriverPackages: CValuesRef<*>?, pulCount: CValuesRef<*>?): Int = memScoped { WdsCliObtainDriverPackagesEx(hSession?.getPointer(this), pwszMachineInfo?.getPointer(this), ppwszServerName?.getPointer(this), pppwszDriverPackages?.getPointer(this), pulCount?.getPointer(this)) }

fun WdsCliGetDriverQueryXml(pwszWinDirPath: CPointer<*>?, ppwszDriverQuery: CPointer<*>?): Int = proc(procs, 36, "WDSCLIENTAPI.dll", "WdsCliGetDriverQueryXml").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pwszWinDirPath), address(ppwszDriverQuery))

fun WdsCliGetDriverQueryXml(pwszWinDirPath: CValuesRef<*>?, ppwszDriverQuery: CValuesRef<*>?): Int = memScoped { WdsCliGetDriverQueryXml(pwszWinDirPath?.getPointer(this), ppwszDriverQuery?.getPointer(this)) }

fun PxeProviderRegister(pszProviderName: CPointer<*>?, pszModulePath: CPointer<*>?, Index: UInt, bIsCritical: Int, phProviderKey: CPointer<*>?): UInt = proc(procs, 37, "WDSPXE.dll", "PxeProviderRegister").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(pszProviderName), address(pszModulePath), Index.toInt(), bIsCritical, address(phProviderKey)).toUInt()

fun PxeProviderRegister(pszProviderName: CValuesRef<*>?, pszModulePath: CValuesRef<*>?, Index: UInt, bIsCritical: Int, phProviderKey: CValuesRef<*>?): UInt = memScoped { PxeProviderRegister(pszProviderName?.getPointer(this), pszModulePath?.getPointer(this), Index, bIsCritical, phProviderKey?.getPointer(this)) }

fun PxeProviderUnRegister(pszProviderName: CPointer<*>?): UInt = proc(procs, 38, "WDSPXE.dll", "PxeProviderUnRegister").toCPointer<CFunction<(Long) -> Int>>()!!(address(pszProviderName)).toUInt()

fun PxeProviderUnRegister(pszProviderName: CValuesRef<*>?): UInt = memScoped { PxeProviderUnRegister(pszProviderName?.getPointer(this)) }

fun PxeProviderQueryIndex(pszProviderName: CPointer<*>?, puIndex: CPointer<*>?): UInt = proc(procs, 39, "WDSPXE.dll", "PxeProviderQueryIndex").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pszProviderName), address(puIndex)).toUInt()

fun PxeProviderQueryIndex(pszProviderName: CValuesRef<*>?, puIndex: CValuesRef<*>?): UInt = memScoped { PxeProviderQueryIndex(pszProviderName?.getPointer(this), puIndex?.getPointer(this)) }

fun PxeProviderEnumFirst(phEnum: CPointer<*>?): UInt = proc(procs, 40, "WDSPXE.dll", "PxeProviderEnumFirst").toCPointer<CFunction<(Long) -> Int>>()!!(address(phEnum)).toUInt()

fun PxeProviderEnumFirst(phEnum: CValuesRef<*>?): UInt = memScoped { PxeProviderEnumFirst(phEnum?.getPointer(this)) }

fun PxeProviderEnumNext(hEnum: CPointer<*>?, ppProvider: CPointer<*>?): UInt = proc(procs, 41, "WDSPXE.dll", "PxeProviderEnumNext").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hEnum), address(ppProvider)).toUInt()

fun PxeProviderEnumNext(hEnum: CValuesRef<*>?, ppProvider: CValuesRef<*>?): UInt = memScoped { PxeProviderEnumNext(hEnum?.getPointer(this), ppProvider?.getPointer(this)) }

fun PxeProviderEnumClose(hEnum: CPointer<*>?): UInt = proc(procs, 42, "WDSPXE.dll", "PxeProviderEnumClose").toCPointer<CFunction<(Long) -> Int>>()!!(address(hEnum)).toUInt()

fun PxeProviderEnumClose(hEnum: CValuesRef<*>?): UInt = memScoped { PxeProviderEnumClose(hEnum?.getPointer(this)) }

fun PxeProviderFreeInfo(pProvider: CPointer<*>?): UInt = proc(procs, 43, "WDSPXE.dll", "PxeProviderFreeInfo").toCPointer<CFunction<(Long) -> Int>>()!!(address(pProvider)).toUInt()

fun PxeProviderFreeInfo(pProvider: CValuesRef<*>?): UInt = memScoped { PxeProviderFreeInfo(pProvider?.getPointer(this)) }

fun PxeRegisterCallback(hProvider: CPointer<*>?, CallbackType: UInt, pCallbackFunction: CPointer<*>?, pContext: CPointer<*>?): UInt = proc(procs, 44, "WDSPXE.dll", "PxeRegisterCallback").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hProvider), CallbackType.toInt(), address(pCallbackFunction), address(pContext)).toUInt()

fun PxeRegisterCallback(hProvider: CValuesRef<*>?, CallbackType: UInt, pCallbackFunction: CValuesRef<*>?, pContext: CValuesRef<*>?): UInt = memScoped { PxeRegisterCallback(hProvider?.getPointer(this), CallbackType, pCallbackFunction?.getPointer(this), pContext?.getPointer(this)) }

fun PxeSendReply(hClientRequest: CPointer<*>?, pPacket: CPointer<*>?, uPacketLen: UInt, pAddress: CPointer<*>?): UInt = proc(procs, 45, "WDSPXE.dll", "PxeSendReply").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hClientRequest), address(pPacket), uPacketLen.toInt(), address(pAddress)).toUInt()

fun PxeSendReply(hClientRequest: CValuesRef<*>?, pPacket: CValuesRef<*>?, uPacketLen: UInt, pAddress: CValuesRef<*>?): UInt = memScoped { PxeSendReply(hClientRequest?.getPointer(this), pPacket?.getPointer(this), uPacketLen, pAddress?.getPointer(this)) }

fun PxeAsyncRecvDone(hClientRequest: CPointer<*>?, Action: UInt): UInt = proc(procs, 46, "WDSPXE.dll", "PxeAsyncRecvDone").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hClientRequest), Action.toInt()).toUInt()

fun PxeAsyncRecvDone(hClientRequest: CValuesRef<*>?, Action: UInt): UInt = memScoped { PxeAsyncRecvDone(hClientRequest?.getPointer(this), Action) }

fun PxeTrace(hProvider: CPointer<*>?, Severity: UInt, pszFormat: CPointer<*>?): UInt = proc(procs, 47, "WDSPXE.dll", "PxeTrace").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hProvider), Severity.toInt(), address(pszFormat)).toUInt()

fun PxeTrace(hProvider: CValuesRef<*>?, Severity: UInt, pszFormat: CValuesRef<*>?): UInt = memScoped { PxeTrace(hProvider?.getPointer(this), Severity, pszFormat?.getPointer(this)) }

fun PxeTraceV(hProvider: CPointer<*>?, Severity: UInt, pszFormat: CPointer<*>?, Params: CPointer<*>?): UInt = proc(procs, 48, "WDSPXE.dll", "PxeTraceV").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hProvider), Severity.toInt(), address(pszFormat), address(Params)).toUInt()

fun PxeTraceV(hProvider: CValuesRef<*>?, Severity: UInt, pszFormat: CValuesRef<*>?, Params: CValuesRef<*>?): UInt = memScoped { PxeTraceV(hProvider?.getPointer(this), Severity, pszFormat?.getPointer(this), Params?.getPointer(this)) }

fun PxePacketAllocate(hProvider: CPointer<*>?, hClientRequest: CPointer<*>?, uSize: UInt): COpaquePointer? = proc(procs, 49, "WDSPXE.dll", "PxePacketAllocate").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(hProvider), address(hClientRequest), uSize.toInt()).toCPointer<COpaque>()

fun PxePacketAllocate(hProvider: CValuesRef<*>?, hClientRequest: CValuesRef<*>?, uSize: UInt): COpaquePointer? = memScoped { PxePacketAllocate(hProvider?.getPointer(this), hClientRequest?.getPointer(this), uSize) }

fun PxePacketFree(hProvider: CPointer<*>?, hClientRequest: CPointer<*>?, pPacket: CPointer<*>?): UInt = proc(procs, 50, "WDSPXE.dll", "PxePacketFree").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProvider), address(hClientRequest), address(pPacket)).toUInt()

fun PxePacketFree(hProvider: CValuesRef<*>?, hClientRequest: CValuesRef<*>?, pPacket: CValuesRef<*>?): UInt = memScoped { PxePacketFree(hProvider?.getPointer(this), hClientRequest?.getPointer(this), pPacket?.getPointer(this)) }

fun PxeProviderSetAttribute(hProvider: CPointer<*>?, Attribute: UInt, pParameterBuffer: CPointer<*>?, uParamLen: UInt): UInt = proc(procs, 51, "WDSPXE.dll", "PxeProviderSetAttribute").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(hProvider), Attribute.toInt(), address(pParameterBuffer), uParamLen.toInt()).toUInt()

fun PxeProviderSetAttribute(hProvider: CValuesRef<*>?, Attribute: UInt, pParameterBuffer: CValuesRef<*>?, uParamLen: UInt): UInt = memScoped { PxeProviderSetAttribute(hProvider?.getPointer(this), Attribute, pParameterBuffer?.getPointer(this), uParamLen) }

fun PxeDhcpInitialize(pRecvPacket: CPointer<*>?, uRecvPacketLen: UInt, pReplyPacket: CPointer<*>?, uMaxReplyPacketLen: UInt, puReplyPacketLen: CPointer<*>?): UInt = proc(procs, 52, "WDSPXE.dll", "PxeDhcpInitialize").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(pRecvPacket), uRecvPacketLen.toInt(), address(pReplyPacket), uMaxReplyPacketLen.toInt(), address(puReplyPacketLen)).toUInt()

fun PxeDhcpInitialize(pRecvPacket: CValuesRef<*>?, uRecvPacketLen: UInt, pReplyPacket: CValuesRef<*>?, uMaxReplyPacketLen: UInt, puReplyPacketLen: CValuesRef<*>?): UInt = memScoped { PxeDhcpInitialize(pRecvPacket?.getPointer(this), uRecvPacketLen, pReplyPacket?.getPointer(this), uMaxReplyPacketLen, puReplyPacketLen?.getPointer(this)) }

fun PxeDhcpv6Initialize(pRequest: CPointer<*>?, cbRequest: UInt, pReply: CPointer<*>?, cbReply: UInt, pcbReplyUsed: CPointer<*>?): UInt = proc(procs, 53, "WDSPXE.dll", "PxeDhcpv6Initialize").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(pRequest), cbRequest.toInt(), address(pReply), cbReply.toInt(), address(pcbReplyUsed)).toUInt()

fun PxeDhcpv6Initialize(pRequest: CValuesRef<*>?, cbRequest: UInt, pReply: CValuesRef<*>?, cbReply: UInt, pcbReplyUsed: CValuesRef<*>?): UInt = memScoped { PxeDhcpv6Initialize(pRequest?.getPointer(this), cbRequest, pReply?.getPointer(this), cbReply, pcbReplyUsed?.getPointer(this)) }

fun PxeDhcpAppendOption(pReplyPacket: CPointer<*>?, uMaxReplyPacketLen: UInt, puReplyPacketLen: CPointer<*>?, bOption: UByte, bOptionLen: UByte, pValue: CPointer<*>?): UInt = proc(procs, 54, "WDSPXE.dll", "PxeDhcpAppendOption").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(pReplyPacket), uMaxReplyPacketLen.toInt(), address(puReplyPacketLen), bOption.toInt(), bOptionLen.toInt(), address(pValue)).toUInt()

fun PxeDhcpAppendOption(pReplyPacket: CValuesRef<*>?, uMaxReplyPacketLen: UInt, puReplyPacketLen: CValuesRef<*>?, bOption: UByte, bOptionLen: UByte, pValue: CValuesRef<*>?): UInt = memScoped { PxeDhcpAppendOption(pReplyPacket?.getPointer(this), uMaxReplyPacketLen, puReplyPacketLen?.getPointer(this), bOption, bOptionLen, pValue?.getPointer(this)) }

fun PxeDhcpv6AppendOption(pReply: CPointer<*>?, cbReply: UInt, pcbReplyUsed: CPointer<*>?, wOptionType: UShort, cbOption: UShort, pOption: CPointer<*>?): UInt = proc(procs, 55, "WDSPXE.dll", "PxeDhcpv6AppendOption").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(pReply), cbReply.toInt(), address(pcbReplyUsed), wOptionType.toInt(), cbOption.toInt(), address(pOption)).toUInt()

fun PxeDhcpv6AppendOption(pReply: CValuesRef<*>?, cbReply: UInt, pcbReplyUsed: CValuesRef<*>?, wOptionType: UShort, cbOption: UShort, pOption: CValuesRef<*>?): UInt = memScoped { PxeDhcpv6AppendOption(pReply?.getPointer(this), cbReply, pcbReplyUsed?.getPointer(this), wOptionType, cbOption, pOption?.getPointer(this)) }

fun PxeDhcpAppendOptionRaw(pReplyPacket: CPointer<*>?, uMaxReplyPacketLen: UInt, puReplyPacketLen: CPointer<*>?, uBufferLen: UShort, pBuffer: CPointer<*>?): UInt = proc(procs, 56, "WDSPXE.dll", "PxeDhcpAppendOptionRaw").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(pReplyPacket), uMaxReplyPacketLen.toInt(), address(puReplyPacketLen), uBufferLen.toInt(), address(pBuffer)).toUInt()

fun PxeDhcpAppendOptionRaw(pReplyPacket: CValuesRef<*>?, uMaxReplyPacketLen: UInt, puReplyPacketLen: CValuesRef<*>?, uBufferLen: UShort, pBuffer: CValuesRef<*>?): UInt = memScoped { PxeDhcpAppendOptionRaw(pReplyPacket?.getPointer(this), uMaxReplyPacketLen, puReplyPacketLen?.getPointer(this), uBufferLen, pBuffer?.getPointer(this)) }

fun PxeDhcpv6AppendOptionRaw(pReply: CPointer<*>?, cbReply: UInt, pcbReplyUsed: CPointer<*>?, cbBuffer: UShort, pBuffer: CPointer<*>?): UInt = proc(procs, 57, "WDSPXE.dll", "PxeDhcpv6AppendOptionRaw").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(pReply), cbReply.toInt(), address(pcbReplyUsed), cbBuffer.toInt(), address(pBuffer)).toUInt()

fun PxeDhcpv6AppendOptionRaw(pReply: CValuesRef<*>?, cbReply: UInt, pcbReplyUsed: CValuesRef<*>?, cbBuffer: UShort, pBuffer: CValuesRef<*>?): UInt = memScoped { PxeDhcpv6AppendOptionRaw(pReply?.getPointer(this), cbReply, pcbReplyUsed?.getPointer(this), cbBuffer, pBuffer?.getPointer(this)) }

fun PxeDhcpIsValid(pPacket: CPointer<*>?, uPacketLen: UInt, bRequestPacket: Int, pbPxeOptionPresent: CPointer<*>?): UInt = proc(procs, 58, "WDSPXE.dll", "PxeDhcpIsValid").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(pPacket), uPacketLen.toInt(), bRequestPacket, address(pbPxeOptionPresent)).toUInt()

fun PxeDhcpIsValid(pPacket: CValuesRef<*>?, uPacketLen: UInt, bRequestPacket: Int, pbPxeOptionPresent: CValuesRef<*>?): UInt = memScoped { PxeDhcpIsValid(pPacket?.getPointer(this), uPacketLen, bRequestPacket, pbPxeOptionPresent?.getPointer(this)) }

fun PxeDhcpv6IsValid(pPacket: CPointer<*>?, uPacketLen: UInt, bRequestPacket: Int, pbPxeOptionPresent: CPointer<*>?): UInt = proc(procs, 59, "WDSPXE.dll", "PxeDhcpv6IsValid").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(pPacket), uPacketLen.toInt(), bRequestPacket, address(pbPxeOptionPresent)).toUInt()

fun PxeDhcpv6IsValid(pPacket: CValuesRef<*>?, uPacketLen: UInt, bRequestPacket: Int, pbPxeOptionPresent: CValuesRef<*>?): UInt = memScoped { PxeDhcpv6IsValid(pPacket?.getPointer(this), uPacketLen, bRequestPacket, pbPxeOptionPresent?.getPointer(this)) }

fun PxeDhcpGetOptionValue(pPacket: CPointer<*>?, uPacketLen: UInt, uInstance: UInt, bOption: UByte, pbOptionLen: CPointer<*>?, ppOptionValue: CPointer<*>?): UInt = proc(procs, 60, "WDSPXE.dll", "PxeDhcpGetOptionValue").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(pPacket), uPacketLen.toInt(), uInstance.toInt(), bOption.toInt(), address(pbOptionLen), address(ppOptionValue)).toUInt()

fun PxeDhcpGetOptionValue(pPacket: CValuesRef<*>?, uPacketLen: UInt, uInstance: UInt, bOption: UByte, pbOptionLen: CValuesRef<*>?, ppOptionValue: CValuesRef<*>?): UInt = memScoped { PxeDhcpGetOptionValue(pPacket?.getPointer(this), uPacketLen, uInstance, bOption, pbOptionLen?.getPointer(this), ppOptionValue?.getPointer(this)) }

fun PxeDhcpv6GetOptionValue(pPacket: CPointer<*>?, uPacketLen: UInt, uInstance: UInt, wOption: UShort, pwOptionLen: CPointer<*>?, ppOptionValue: CPointer<*>?): UInt = proc(procs, 61, "WDSPXE.dll", "PxeDhcpv6GetOptionValue").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(pPacket), uPacketLen.toInt(), uInstance.toInt(), wOption.toInt(), address(pwOptionLen), address(ppOptionValue)).toUInt()

fun PxeDhcpv6GetOptionValue(pPacket: CValuesRef<*>?, uPacketLen: UInt, uInstance: UInt, wOption: UShort, pwOptionLen: CValuesRef<*>?, ppOptionValue: CValuesRef<*>?): UInt = memScoped { PxeDhcpv6GetOptionValue(pPacket?.getPointer(this), uPacketLen, uInstance, wOption, pwOptionLen?.getPointer(this), ppOptionValue?.getPointer(this)) }

fun PxeDhcpGetVendorOptionValue(pPacket: CPointer<*>?, uPacketLen: UInt, bOption: UByte, uInstance: UInt, pbOptionLen: CPointer<*>?, ppOptionValue: CPointer<*>?): UInt = proc(procs, 62, "WDSPXE.dll", "PxeDhcpGetVendorOptionValue").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(pPacket), uPacketLen.toInt(), bOption.toInt(), uInstance.toInt(), address(pbOptionLen), address(ppOptionValue)).toUInt()

fun PxeDhcpGetVendorOptionValue(pPacket: CValuesRef<*>?, uPacketLen: UInt, bOption: UByte, uInstance: UInt, pbOptionLen: CValuesRef<*>?, ppOptionValue: CValuesRef<*>?): UInt = memScoped { PxeDhcpGetVendorOptionValue(pPacket?.getPointer(this), uPacketLen, bOption, uInstance, pbOptionLen?.getPointer(this), ppOptionValue?.getPointer(this)) }

fun PxeDhcpv6GetVendorOptionValue(pPacket: CPointer<*>?, uPacketLen: UInt, dwEnterpriseNumber: UInt, wOption: UShort, uInstance: UInt, pwOptionLen: CPointer<*>?, ppOptionValue: CPointer<*>?): UInt = proc(procs, 63, "WDSPXE.dll", "PxeDhcpv6GetVendorOptionValue").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long, Long) -> Int>>()!!(address(pPacket), uPacketLen.toInt(), dwEnterpriseNumber.toInt(), wOption.toInt(), uInstance.toInt(), address(pwOptionLen), address(ppOptionValue)).toUInt()

fun PxeDhcpv6GetVendorOptionValue(pPacket: CValuesRef<*>?, uPacketLen: UInt, dwEnterpriseNumber: UInt, wOption: UShort, uInstance: UInt, pwOptionLen: CValuesRef<*>?, ppOptionValue: CValuesRef<*>?): UInt = memScoped { PxeDhcpv6GetVendorOptionValue(pPacket?.getPointer(this), uPacketLen, dwEnterpriseNumber, wOption, uInstance, pwOptionLen?.getPointer(this), ppOptionValue?.getPointer(this)) }

fun PxeDhcpv6ParseRelayForw(pRelayForwPacket: CPointer<*>?, uRelayForwPacketLen: UInt, pRelayMessages: CPointer<*>?, nRelayMessages: UInt, pnRelayMessages: CPointer<*>?, ppInnerPacket: CPointer<*>?, pcbInnerPacket: CPointer<*>?): UInt = proc(procs, 64, "WDSPXE.dll", "PxeDhcpv6ParseRelayForw").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(pRelayForwPacket), uRelayForwPacketLen.toInt(), address(pRelayMessages), nRelayMessages.toInt(), address(pnRelayMessages), address(ppInnerPacket), address(pcbInnerPacket)).toUInt()

fun PxeDhcpv6ParseRelayForw(pRelayForwPacket: CValuesRef<*>?, uRelayForwPacketLen: UInt, pRelayMessages: CValuesRef<*>?, nRelayMessages: UInt, pnRelayMessages: CValuesRef<*>?, ppInnerPacket: CValuesRef<*>?, pcbInnerPacket: CValuesRef<*>?): UInt = memScoped { PxeDhcpv6ParseRelayForw(pRelayForwPacket?.getPointer(this), uRelayForwPacketLen, pRelayMessages?.getPointer(this), nRelayMessages, pnRelayMessages?.getPointer(this), ppInnerPacket?.getPointer(this), pcbInnerPacket?.getPointer(this)) }

fun PxeDhcpv6CreateRelayRepl(pRelayMessages: CPointer<*>?, nRelayMessages: UInt, pInnerPacket: CPointer<*>?, cbInnerPacket: UInt, pReplyBuffer: CPointer<*>?, cbReplyBuffer: UInt, pcbReplyBuffer: CPointer<*>?): UInt = proc(procs, 65, "WDSPXE.dll", "PxeDhcpv6CreateRelayRepl").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(pRelayMessages), nRelayMessages.toInt(), address(pInnerPacket), cbInnerPacket.toInt(), address(pReplyBuffer), cbReplyBuffer.toInt(), address(pcbReplyBuffer)).toUInt()

fun PxeDhcpv6CreateRelayRepl(pRelayMessages: CValuesRef<*>?, nRelayMessages: UInt, pInnerPacket: CValuesRef<*>?, cbInnerPacket: UInt, pReplyBuffer: CValuesRef<*>?, cbReplyBuffer: UInt, pcbReplyBuffer: CValuesRef<*>?): UInt = memScoped { PxeDhcpv6CreateRelayRepl(pRelayMessages?.getPointer(this), nRelayMessages, pInnerPacket?.getPointer(this), cbInnerPacket, pReplyBuffer?.getPointer(this), cbReplyBuffer, pcbReplyBuffer?.getPointer(this)) }

fun PxeGetServerInfo(uInfoType: UInt, pBuffer: CPointer<*>?, uBufferLen: UInt): UInt = proc(procs, 66, "WDSPXE.dll", "PxeGetServerInfo").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(uInfoType.toInt(), address(pBuffer), uBufferLen.toInt()).toUInt()

fun PxeGetServerInfo(uInfoType: UInt, pBuffer: CValuesRef<*>?, uBufferLen: UInt): UInt = memScoped { PxeGetServerInfo(uInfoType, pBuffer?.getPointer(this), uBufferLen) }

fun PxeGetServerInfoEx(uInfoType: UInt, pBuffer: CPointer<*>?, uBufferLen: UInt, puBufferUsed: CPointer<*>?): UInt = proc(procs, 67, "WDSPXE.dll", "PxeGetServerInfoEx").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(uInfoType.toInt(), address(pBuffer), uBufferLen.toInt(), address(puBufferUsed)).toUInt()

fun PxeGetServerInfoEx(uInfoType: UInt, pBuffer: CValuesRef<*>?, uBufferLen: UInt, puBufferUsed: CValuesRef<*>?): UInt = memScoped { PxeGetServerInfoEx(uInfoType, pBuffer?.getPointer(this), uBufferLen, puBufferUsed?.getPointer(this)) }

fun WdsTransportServerRegisterCallback(hProvider: CPointer<*>?, CallbackId: Int, pfnCallback: CPointer<*>?): Int = proc(procs, 68, "WDSMC.dll", "WdsTransportServerRegisterCallback").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hProvider), CallbackId, address(pfnCallback))

fun WdsTransportServerRegisterCallback(hProvider: CValuesRef<*>?, CallbackId: Int, pfnCallback: CValuesRef<*>?): Int = memScoped { WdsTransportServerRegisterCallback(hProvider?.getPointer(this), CallbackId, pfnCallback?.getPointer(this)) }

fun WdsTransportServerCompleteRead(hProvider: CPointer<*>?, ulBytesRead: UInt, pvUserData: CPointer<*>?, hReadResult: Int): Int = proc(procs, 69, "WDSMC.dll", "WdsTransportServerCompleteRead").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(hProvider), ulBytesRead.toInt(), address(pvUserData), hReadResult)

fun WdsTransportServerCompleteRead(hProvider: CValuesRef<*>?, ulBytesRead: UInt, pvUserData: CValuesRef<*>?, hReadResult: Int): Int = memScoped { WdsTransportServerCompleteRead(hProvider?.getPointer(this), ulBytesRead, pvUserData?.getPointer(this), hReadResult) }

fun WdsTransportServerTrace(hProvider: CPointer<*>?, Severity: UInt, pwszFormat: CPointer<*>?): Int = proc(procs, 70, "WDSMC.dll", "WdsTransportServerTrace").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hProvider), Severity.toInt(), address(pwszFormat))

fun WdsTransportServerTrace(hProvider: CValuesRef<*>?, Severity: UInt, pwszFormat: CValuesRef<*>?): Int = memScoped { WdsTransportServerTrace(hProvider?.getPointer(this), Severity, pwszFormat?.getPointer(this)) }

fun WdsTransportServerTraceV(hProvider: CPointer<*>?, Severity: UInt, pwszFormat: CPointer<*>?, Params: CPointer<*>?): Int = proc(procs, 71, "WDSMC.dll", "WdsTransportServerTraceV").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hProvider), Severity.toInt(), address(pwszFormat), address(Params))

fun WdsTransportServerTraceV(hProvider: CValuesRef<*>?, Severity: UInt, pwszFormat: CValuesRef<*>?, Params: CValuesRef<*>?): Int = memScoped { WdsTransportServerTraceV(hProvider?.getPointer(this), Severity, pwszFormat?.getPointer(this), Params?.getPointer(this)) }

fun WdsTransportServerAllocateBuffer(hProvider: CPointer<*>?, ulBufferSize: UInt): COpaquePointer? = proc(procs, 72, "WDSMC.dll", "WdsTransportServerAllocateBuffer").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(hProvider), ulBufferSize.toInt()).toCPointer<COpaque>()

fun WdsTransportServerAllocateBuffer(hProvider: CValuesRef<*>?, ulBufferSize: UInt): COpaquePointer? = memScoped { WdsTransportServerAllocateBuffer(hProvider?.getPointer(this), ulBufferSize) }

fun WdsTransportServerFreeBuffer(hProvider: CPointer<*>?, pvBuffer: CPointer<*>?): Int = proc(procs, 73, "WDSMC.dll", "WdsTransportServerFreeBuffer").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hProvider), address(pvBuffer))

fun WdsTransportServerFreeBuffer(hProvider: CValuesRef<*>?, pvBuffer: CValuesRef<*>?): Int = memScoped { WdsTransportServerFreeBuffer(hProvider?.getPointer(this), pvBuffer?.getPointer(this)) }

fun WdsTransportClientInitialize(): UInt = proc(procs, 74, "WDSTPTC.dll", "WdsTransportClientInitialize").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun WdsTransportClientInitializeSession(pSessionRequest: CPointer<*>?, pCallerData: CPointer<*>?, hSessionKey: CPointer<*>?): UInt = proc(procs, 75, "WDSTPTC.dll", "WdsTransportClientInitializeSession").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pSessionRequest), address(pCallerData), address(hSessionKey)).toUInt()

fun WdsTransportClientInitializeSession(pSessionRequest: CValuesRef<*>?, pCallerData: CValuesRef<*>?, hSessionKey: CValuesRef<*>?): UInt = memScoped { WdsTransportClientInitializeSession(pSessionRequest?.getPointer(this), pCallerData?.getPointer(this), hSessionKey?.getPointer(this)) }

fun WdsTransportClientRegisterCallback(hSessionKey: CPointer<*>?, CallbackId: Int, pfnCallback: CPointer<*>?): UInt = proc(procs, 76, "WDSTPTC.dll", "WdsTransportClientRegisterCallback").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hSessionKey), CallbackId, address(pfnCallback)).toUInt()

fun WdsTransportClientRegisterCallback(hSessionKey: CValuesRef<*>?, CallbackId: Int, pfnCallback: CValuesRef<*>?): UInt = memScoped { WdsTransportClientRegisterCallback(hSessionKey?.getPointer(this), CallbackId, pfnCallback?.getPointer(this)) }

fun WdsTransportClientStartSession(hSessionKey: CPointer<*>?): UInt = proc(procs, 77, "WDSTPTC.dll", "WdsTransportClientStartSession").toCPointer<CFunction<(Long) -> Int>>()!!(address(hSessionKey)).toUInt()

fun WdsTransportClientStartSession(hSessionKey: CValuesRef<*>?): UInt = memScoped { WdsTransportClientStartSession(hSessionKey?.getPointer(this)) }

fun WdsTransportClientCompleteReceive(hSessionKey: CPointer<*>?, ulSize: UInt, pullOffset: CPointer<*>?): UInt = proc(procs, 78, "WDSTPTC.dll", "WdsTransportClientCompleteReceive").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hSessionKey), ulSize.toInt(), address(pullOffset)).toUInt()

fun WdsTransportClientCompleteReceive(hSessionKey: CValuesRef<*>?, ulSize: UInt, pullOffset: CValuesRef<*>?): UInt = memScoped { WdsTransportClientCompleteReceive(hSessionKey?.getPointer(this), ulSize, pullOffset?.getPointer(this)) }

fun WdsTransportClientCancelSession(hSessionKey: CPointer<*>?): UInt = proc(procs, 79, "WDSTPTC.dll", "WdsTransportClientCancelSession").toCPointer<CFunction<(Long) -> Int>>()!!(address(hSessionKey)).toUInt()

fun WdsTransportClientCancelSession(hSessionKey: CValuesRef<*>?): UInt = memScoped { WdsTransportClientCancelSession(hSessionKey?.getPointer(this)) }

fun WdsTransportClientCancelSessionEx(hSessionKey: CPointer<*>?, dwErrorCode: UInt): UInt = proc(procs, 80, "WDSTPTC.dll", "WdsTransportClientCancelSessionEx").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hSessionKey), dwErrorCode.toInt()).toUInt()

fun WdsTransportClientCancelSessionEx(hSessionKey: CValuesRef<*>?, dwErrorCode: UInt): UInt = memScoped { WdsTransportClientCancelSessionEx(hSessionKey?.getPointer(this), dwErrorCode) }

fun WdsTransportClientWaitForCompletion(hSessionKey: CPointer<*>?, uTimeout: UInt): UInt = proc(procs, 81, "WDSTPTC.dll", "WdsTransportClientWaitForCompletion").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hSessionKey), uTimeout.toInt()).toUInt()

fun WdsTransportClientWaitForCompletion(hSessionKey: CValuesRef<*>?, uTimeout: UInt): UInt = memScoped { WdsTransportClientWaitForCompletion(hSessionKey?.getPointer(this), uTimeout) }

fun WdsTransportClientQueryStatus(hSessionKey: CPointer<*>?, puStatus: CPointer<*>?, puErrorCode: CPointer<*>?): UInt = proc(procs, 82, "WDSTPTC.dll", "WdsTransportClientQueryStatus").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hSessionKey), address(puStatus), address(puErrorCode)).toUInt()

fun WdsTransportClientQueryStatus(hSessionKey: CValuesRef<*>?, puStatus: CValuesRef<*>?, puErrorCode: CValuesRef<*>?): UInt = memScoped { WdsTransportClientQueryStatus(hSessionKey?.getPointer(this), puStatus?.getPointer(this), puErrorCode?.getPointer(this)) }

fun WdsTransportClientCloseSession(hSessionKey: CPointer<*>?): UInt = proc(procs, 83, "WDSTPTC.dll", "WdsTransportClientCloseSession").toCPointer<CFunction<(Long) -> Int>>()!!(address(hSessionKey)).toUInt()

fun WdsTransportClientCloseSession(hSessionKey: CValuesRef<*>?): UInt = memScoped { WdsTransportClientCloseSession(hSessionKey?.getPointer(this)) }

fun WdsTransportClientAddRefBuffer(pvBuffer: CPointer<*>?): UInt = proc(procs, 84, "WDSTPTC.dll", "WdsTransportClientAddRefBuffer").toCPointer<CFunction<(Long) -> Int>>()!!(address(pvBuffer)).toUInt()

fun WdsTransportClientAddRefBuffer(pvBuffer: CValuesRef<*>?): UInt = memScoped { WdsTransportClientAddRefBuffer(pvBuffer?.getPointer(this)) }

fun WdsTransportClientReleaseBuffer(pvBuffer: CPointer<*>?): UInt = proc(procs, 85, "WDSTPTC.dll", "WdsTransportClientReleaseBuffer").toCPointer<CFunction<(Long) -> Int>>()!!(address(pvBuffer)).toUInt()

fun WdsTransportClientReleaseBuffer(pvBuffer: CValuesRef<*>?): UInt = memScoped { WdsTransportClientReleaseBuffer(pvBuffer?.getPointer(this)) }

fun WdsTransportClientShutdown(): UInt = proc(procs, 86, "WDSTPTC.dll", "WdsTransportClientShutdown").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun WdsBpParseInitialize(pPacket: CPointer<*>?, uPacketLen: UInt, pbPacketType: CPointer<*>?, phHandle: CPointer<*>?): UInt = proc(procs, 87, "WDSBP.dll", "WdsBpParseInitialize").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pPacket), uPacketLen.toInt(), address(pbPacketType), address(phHandle)).toUInt()

fun WdsBpParseInitialize(pPacket: CValuesRef<*>?, uPacketLen: UInt, pbPacketType: CValuesRef<*>?, phHandle: CValuesRef<*>?): UInt = memScoped { WdsBpParseInitialize(pPacket?.getPointer(this), uPacketLen, pbPacketType?.getPointer(this), phHandle?.getPointer(this)) }

fun WdsBpParseInitializev6(pPacket: CPointer<*>?, uPacketLen: UInt, pbPacketType: CPointer<*>?, phHandle: CPointer<*>?): UInt = proc(procs, 88, "WDSBP.dll", "WdsBpParseInitializev6").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pPacket), uPacketLen.toInt(), address(pbPacketType), address(phHandle)).toUInt()

fun WdsBpParseInitializev6(pPacket: CValuesRef<*>?, uPacketLen: UInt, pbPacketType: CValuesRef<*>?, phHandle: CValuesRef<*>?): UInt = memScoped { WdsBpParseInitializev6(pPacket?.getPointer(this), uPacketLen, pbPacketType?.getPointer(this), phHandle?.getPointer(this)) }

fun WdsBpInitialize(bPacketType: UByte, phHandle: CPointer<*>?): UInt = proc(procs, 89, "WDSBP.dll", "WdsBpInitialize").toCPointer<CFunction<(Int, Long) -> Int>>()!!(bPacketType.toInt(), address(phHandle)).toUInt()

fun WdsBpInitialize(bPacketType: UByte, phHandle: CValuesRef<*>?): UInt = memScoped { WdsBpInitialize(bPacketType, phHandle?.getPointer(this)) }

fun WdsBpCloseHandle(hHandle: CPointer<*>?): UInt = proc(procs, 90, "WDSBP.dll", "WdsBpCloseHandle").toCPointer<CFunction<(Long) -> Int>>()!!(address(hHandle)).toUInt()

fun WdsBpCloseHandle(hHandle: CValuesRef<*>?): UInt = memScoped { WdsBpCloseHandle(hHandle?.getPointer(this)) }

fun WdsBpQueryOption(hHandle: CPointer<*>?, uOption: UInt, uValueLen: UInt, pValue: CPointer<*>?, puBytes: CPointer<*>?): UInt = proc(procs, 91, "WDSBP.dll", "WdsBpQueryOption").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(hHandle), uOption.toInt(), uValueLen.toInt(), address(pValue), address(puBytes)).toUInt()

fun WdsBpQueryOption(hHandle: CValuesRef<*>?, uOption: UInt, uValueLen: UInt, pValue: CValuesRef<*>?, puBytes: CValuesRef<*>?): UInt = memScoped { WdsBpQueryOption(hHandle?.getPointer(this), uOption, uValueLen, pValue?.getPointer(this), puBytes?.getPointer(this)) }

fun WdsBpAddOption(hHandle: CPointer<*>?, uOption: UInt, uValueLen: UInt, pValue: CPointer<*>?): UInt = proc(procs, 92, "WDSBP.dll", "WdsBpAddOption").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hHandle), uOption.toInt(), uValueLen.toInt(), address(pValue)).toUInt()

fun WdsBpAddOption(hHandle: CValuesRef<*>?, uOption: UInt, uValueLen: UInt, pValue: CValuesRef<*>?): UInt = memScoped { WdsBpAddOption(hHandle?.getPointer(this), uOption, uValueLen, pValue?.getPointer(this)) }

fun WdsBpGetOptionBuffer(hHandle: CPointer<*>?, uBufferLen: UInt, pBuffer: CPointer<*>?, puBytes: CPointer<*>?): UInt = proc(procs, 93, "WDSBP.dll", "WdsBpGetOptionBuffer").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hHandle), uBufferLen.toInt(), address(pBuffer), address(puBytes)).toUInt()

fun WdsBpGetOptionBuffer(hHandle: CValuesRef<*>?, uBufferLen: UInt, pBuffer: CValuesRef<*>?, puBytes: CValuesRef<*>?): UInt = memScoped { WdsBpGetOptionBuffer(hHandle?.getPointer(this), uBufferLen, pBuffer?.getPointer(this), puBytes?.getPointer(this)) }

typealias CPU_ARCHITECTURE = UInt

const val CPU_ARCHITECTURE_AMD64: UInt = 0x9u

const val CPU_ARCHITECTURE_IA64: UInt = 0x6u

const val CPU_ARCHITECTURE_INTEL: UInt = 0x0u

private fun abiIWdsTransportCacheable_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportCacheable_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWdsTransportCacheable_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWdsTransportCacheable_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWdsTransportCacheable(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Dirty(pbDirty: CPointer<*>?): Int = checkHresult(abiIWdsTransportCacheable_7(ptr, pbDirty))
    fun get_Dirty(pbDirty: CValuesRef<*>?): Int = memScoped { get_Dirty(pbDirty?.getPointer(this)) }
    fun Discard(): Int = checkHresult(abiIWdsTransportCacheable_8(ptr))
    fun Refresh(): Int = checkHresult(abiIWdsTransportCacheable_9(ptr))
    fun Commit(): Int = checkHresult(abiIWdsTransportCacheable_10(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x46ad894bu, 0xbabu, 0x47dcu, 0x84b27b553f1d8f80uL)
    }
}

interface IWdsTransportCacheableImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Dirty(pbDirty: COpaquePointer?): Int
    fun Discard(): Int
    fun Refresh(): Int
    fun Commit(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x46ad894bu, 0xbabu, 0x47dcu, 0x84b27b553f1d8f80uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x46ad894bu, 0xbabu, 0x47dcu, 0x84b27b553f1d8f80uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportCacheableImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWdsTransportCacheableImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWdsTransportCacheableImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWdsTransportCacheableImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportCacheableImpl).get_Dirty(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportCacheableImpl).Discard() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportCacheableImpl).Refresh() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportCacheableImpl).Commit() } },
            ))
        }
    }
}

private fun abiIWdsTransportClient_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportClient_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportClient_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportClient_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportClient_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportClient_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportClient_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportClient_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportClient_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportClient_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportClient_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportClient_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IWdsTransportClient(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Session(ppWdsTransportSession: CPointer<*>?): Int = checkHresult(abiIWdsTransportClient_7(ptr, ppWdsTransportSession))
    fun get_Session(ppWdsTransportSession: CValuesRef<*>?): Int = memScoped { get_Session(ppWdsTransportSession?.getPointer(this)) }
    fun get_Id(pulId: CPointer<*>?): Int = checkHresult(abiIWdsTransportClient_8(ptr, pulId))
    fun get_Id(pulId: CValuesRef<*>?): Int = memScoped { get_Id(pulId?.getPointer(this)) }
    fun get_Name(pbszName: CPointer<*>?): Int = checkHresult(abiIWdsTransportClient_9(ptr, pbszName))
    fun get_Name(pbszName: CValuesRef<*>?): Int = memScoped { get_Name(pbszName?.getPointer(this)) }
    fun get_MacAddress(pbszMacAddress: CPointer<*>?): Int = checkHresult(abiIWdsTransportClient_10(ptr, pbszMacAddress))
    fun get_MacAddress(pbszMacAddress: CValuesRef<*>?): Int = memScoped { get_MacAddress(pbszMacAddress?.getPointer(this)) }
    fun get_IpAddress(pbszIpAddress: CPointer<*>?): Int = checkHresult(abiIWdsTransportClient_11(ptr, pbszIpAddress))
    fun get_IpAddress(pbszIpAddress: CValuesRef<*>?): Int = memScoped { get_IpAddress(pbszIpAddress?.getPointer(this)) }
    fun get_PercentCompletion(pulPercentCompletion: CPointer<*>?): Int = checkHresult(abiIWdsTransportClient_12(ptr, pulPercentCompletion))
    fun get_PercentCompletion(pulPercentCompletion: CValuesRef<*>?): Int = memScoped { get_PercentCompletion(pulPercentCompletion?.getPointer(this)) }
    fun get_JoinDuration(pulJoinDuration: CPointer<*>?): Int = checkHresult(abiIWdsTransportClient_13(ptr, pulJoinDuration))
    fun get_JoinDuration(pulJoinDuration: CValuesRef<*>?): Int = memScoped { get_JoinDuration(pulJoinDuration?.getPointer(this)) }
    fun get_CpuUtilization(pulCpuUtilization: CPointer<*>?): Int = checkHresult(abiIWdsTransportClient_14(ptr, pulCpuUtilization))
    fun get_CpuUtilization(pulCpuUtilization: CValuesRef<*>?): Int = memScoped { get_CpuUtilization(pulCpuUtilization?.getPointer(this)) }
    fun get_MemoryUtilization(pulMemoryUtilization: CPointer<*>?): Int = checkHresult(abiIWdsTransportClient_15(ptr, pulMemoryUtilization))
    fun get_MemoryUtilization(pulMemoryUtilization: CValuesRef<*>?): Int = memScoped { get_MemoryUtilization(pulMemoryUtilization?.getPointer(this)) }
    fun get_NetworkUtilization(pulNetworkUtilization: CPointer<*>?): Int = checkHresult(abiIWdsTransportClient_16(ptr, pulNetworkUtilization))
    fun get_NetworkUtilization(pulNetworkUtilization: CValuesRef<*>?): Int = memScoped { get_NetworkUtilization(pulNetworkUtilization?.getPointer(this)) }
    fun get_UserIdentity(pbszUserIdentity: CPointer<*>?): Int = checkHresult(abiIWdsTransportClient_17(ptr, pbszUserIdentity))
    fun get_UserIdentity(pbszUserIdentity: CValuesRef<*>?): Int = memScoped { get_UserIdentity(pbszUserIdentity?.getPointer(this)) }
    fun Disconnect(DisconnectionType: Int): Int = checkHresult(abiIWdsTransportClient_18(ptr, DisconnectionType))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5dbc93au, 0xcabeu, 0x46cau, 0x837f3e44e93c6545uL)
    }
}

interface IWdsTransportClientImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Session(ppWdsTransportSession: COpaquePointer?): Int
    fun get_Id(pulId: COpaquePointer?): Int
    fun get_Name(pbszName: COpaquePointer?): Int
    fun get_MacAddress(pbszMacAddress: COpaquePointer?): Int
    fun get_IpAddress(pbszIpAddress: COpaquePointer?): Int
    fun get_PercentCompletion(pulPercentCompletion: COpaquePointer?): Int
    fun get_JoinDuration(pulJoinDuration: COpaquePointer?): Int
    fun get_CpuUtilization(pulCpuUtilization: COpaquePointer?): Int
    fun get_MemoryUtilization(pulMemoryUtilization: COpaquePointer?): Int
    fun get_NetworkUtilization(pulNetworkUtilization: COpaquePointer?): Int
    fun get_UserIdentity(pbszUserIdentity: COpaquePointer?): Int
    fun Disconnect(DisconnectionType: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5dbc93au, 0xcabeu, 0x46cau, 0x837f3e44e93c6545uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb5dbc93au, 0xcabeu, 0x46cau, 0x837f3e44e93c6545uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportClientImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWdsTransportClientImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWdsTransportClientImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWdsTransportClientImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportClientImpl).get_Session(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportClientImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportClientImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportClientImpl).get_MacAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportClientImpl).get_IpAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportClientImpl).get_PercentCompletion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportClientImpl).get_JoinDuration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportClientImpl).get_CpuUtilization(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportClientImpl).get_MemoryUtilization(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportClientImpl).get_NetworkUtilization(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportClientImpl).get_UserIdentity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWdsTransportClientImpl).Disconnect(a0) } },
            ))
        }
    }
}

private fun abiIWdsTransportCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportCollection_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWdsTransportCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWdsTransportCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(pulCount: CPointer<*>?): Int = checkHresult(abiIWdsTransportCollection_7(ptr, pulCount))
    fun get_Count(pulCount: CValuesRef<*>?): Int = memScoped { get_Count(pulCount?.getPointer(this)) }
    fun get_Item(ulIndex: UInt, ppVal: CPointer<*>?): Int = checkHresult(abiIWdsTransportCollection_8(ptr, ulIndex, ppVal))
    fun get_Item(ulIndex: UInt, ppVal: CValuesRef<*>?): Int = memScoped { get_Item(ulIndex, ppVal?.getPointer(this)) }
    fun get__NewEnum(ppVal: CPointer<*>?): Int = checkHresult(abiIWdsTransportCollection_9(ptr, ppVal))
    fun get__NewEnum(ppVal: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb8ba4b1au, 0x2ff4u, 0x43abu, 0x996cb2b10a91a6ebuL)
    }
}

interface IWdsTransportCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(pulCount: COpaquePointer?): Int
    fun get_Item(ulIndex: UInt, ppVal: COpaquePointer?): Int
    fun get__NewEnum(ppVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb8ba4b1au, 0x2ff4u, 0x43abu, 0x996cb2b10a91a6ebuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb8ba4b1au, 0x2ff4u, 0x43abu, 0x996cb2b10a91a6ebuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWdsTransportCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWdsTransportCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWdsTransportCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportCollectionImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWdsTransportCollectionImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportCollectionImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiIWdsTransportConfigurationManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportConfigurationManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportConfigurationManager_9(self: COpaquePointer?, a0: Short, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWdsTransportConfigurationManager_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWdsTransportConfigurationManager_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWdsTransportConfigurationManager_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWdsTransportConfigurationManager_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWdsTransportConfigurationManager_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWdsTransportConfigurationManager_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IWdsTransportConfigurationManager(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_ServicePolicy(ppWdsTransportServicePolicy: CPointer<*>?): Int = checkHresult(abiIWdsTransportConfigurationManager_7(ptr, ppWdsTransportServicePolicy))
    fun get_ServicePolicy(ppWdsTransportServicePolicy: CValuesRef<*>?): Int = memScoped { get_ServicePolicy(ppWdsTransportServicePolicy?.getPointer(this)) }
    fun get_DiagnosticsPolicy(ppWdsTransportDiagnosticsPolicy: CPointer<*>?): Int = checkHresult(abiIWdsTransportConfigurationManager_8(ptr, ppWdsTransportDiagnosticsPolicy))
    fun get_DiagnosticsPolicy(ppWdsTransportDiagnosticsPolicy: CValuesRef<*>?): Int = memScoped { get_DiagnosticsPolicy(ppWdsTransportDiagnosticsPolicy?.getPointer(this)) }
    fun get_WdsTransportServicesRunning(bRealtimeStatus: Short, pbServicesRunning: CPointer<*>?): Int = checkHresult(abiIWdsTransportConfigurationManager_9(ptr, bRealtimeStatus, pbServicesRunning))
    fun get_WdsTransportServicesRunning(bRealtimeStatus: Short, pbServicesRunning: CValuesRef<*>?): Int = memScoped { get_WdsTransportServicesRunning(bRealtimeStatus, pbServicesRunning?.getPointer(this)) }
    fun EnableWdsTransportServices(): Int = checkHresult(abiIWdsTransportConfigurationManager_10(ptr))
    fun DisableWdsTransportServices(): Int = checkHresult(abiIWdsTransportConfigurationManager_11(ptr))
    fun StartWdsTransportServices(): Int = checkHresult(abiIWdsTransportConfigurationManager_12(ptr))
    fun StopWdsTransportServices(): Int = checkHresult(abiIWdsTransportConfigurationManager_13(ptr))
    fun RestartWdsTransportServices(): Int = checkHresult(abiIWdsTransportConfigurationManager_14(ptr))
    fun NotifyWdsTransportServices(ServiceNotification: Int): Int = checkHresult(abiIWdsTransportConfigurationManager_15(ptr, ServiceNotification))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84cc4779u, 0x42ddu, 0x4792u, 0x891e1321d6d74b44uL)
    }
}

interface IWdsTransportConfigurationManagerImpl : windows.win32.system.com.IDispatchImpl {
    fun get_ServicePolicy(ppWdsTransportServicePolicy: COpaquePointer?): Int
    fun get_DiagnosticsPolicy(ppWdsTransportDiagnosticsPolicy: COpaquePointer?): Int
    fun get_WdsTransportServicesRunning(bRealtimeStatus: Short, pbServicesRunning: COpaquePointer?): Int
    fun EnableWdsTransportServices(): Int
    fun DisableWdsTransportServices(): Int
    fun StartWdsTransportServices(): Int
    fun StopWdsTransportServices(): Int
    fun RestartWdsTransportServices(): Int
    fun NotifyWdsTransportServices(ServiceNotification: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84cc4779u, 0x42ddu, 0x4792u, 0x891e1321d6d74b44uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x84cc4779u, 0x42ddu, 0x4792u, 0x891e1321d6d74b44uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportConfigurationManagerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWdsTransportConfigurationManagerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWdsTransportConfigurationManagerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWdsTransportConfigurationManagerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportConfigurationManagerImpl).get_ServicePolicy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportConfigurationManagerImpl).get_DiagnosticsPolicy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as IWdsTransportConfigurationManagerImpl).get_WdsTransportServicesRunning(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportConfigurationManagerImpl).EnableWdsTransportServices() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportConfigurationManagerImpl).DisableWdsTransportServices() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportConfigurationManagerImpl).StartWdsTransportServices() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportConfigurationManagerImpl).StopWdsTransportServices() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportConfigurationManagerImpl).RestartWdsTransportServices() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWdsTransportConfigurationManagerImpl).NotifyWdsTransportServices(a0) } },
            ))
        }
    }
}

private fun abiIWdsTransportConfigurationManager2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWdsTransportConfigurationManager2(ptr: COpaquePointer) : IWdsTransportConfigurationManager(ptr) {
    fun get_MulticastSessionPolicy(ppWdsTransportMulticastSessionPolicy: CPointer<*>?): Int = checkHresult(abiIWdsTransportConfigurationManager2_16(ptr, ppWdsTransportMulticastSessionPolicy))
    fun get_MulticastSessionPolicy(ppWdsTransportMulticastSessionPolicy: CValuesRef<*>?): Int = memScoped { get_MulticastSessionPolicy(ppWdsTransportMulticastSessionPolicy?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd0d85cafu, 0xa153u, 0x4f1du, 0xa9dd96f431c50717uL)
    }
}

interface IWdsTransportConfigurationManager2Impl : IWdsTransportConfigurationManagerImpl {
    fun get_MulticastSessionPolicy(ppWdsTransportMulticastSessionPolicy: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd0d85cafu, 0xa153u, 0x4f1du, 0xa9dd96f431c50717uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd0d85cafu, 0xa153u, 0x4f1du, 0xa9dd96f431c50717uL), guidOf(0x84cc4779u, 0x42ddu, 0x4792u, 0x891e1321d6d74b44uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportConfigurationManager2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWdsTransportConfigurationManager2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWdsTransportConfigurationManager2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWdsTransportConfigurationManager2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportConfigurationManager2Impl).get_ServicePolicy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportConfigurationManager2Impl).get_DiagnosticsPolicy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as IWdsTransportConfigurationManager2Impl).get_WdsTransportServicesRunning(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportConfigurationManager2Impl).EnableWdsTransportServices() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportConfigurationManager2Impl).DisableWdsTransportServices() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportConfigurationManager2Impl).StartWdsTransportServices() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportConfigurationManager2Impl).StopWdsTransportServices() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportConfigurationManager2Impl).RestartWdsTransportServices() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWdsTransportConfigurationManager2Impl).NotifyWdsTransportServices(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportConfigurationManager2Impl).get_MulticastSessionPolicy(a0) } },
            ))
        }
    }
}

private fun abiIWdsTransportContent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportContent_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportContent_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportContent_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportContent_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWdsTransportContent(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Namespace(ppWdsTransportNamespace: CPointer<*>?): Int = checkHresult(abiIWdsTransportContent_7(ptr, ppWdsTransportNamespace))
    fun get_Namespace(ppWdsTransportNamespace: CValuesRef<*>?): Int = memScoped { get_Namespace(ppWdsTransportNamespace?.getPointer(this)) }
    fun get_Id(pulId: CPointer<*>?): Int = checkHresult(abiIWdsTransportContent_8(ptr, pulId))
    fun get_Id(pulId: CValuesRef<*>?): Int = memScoped { get_Id(pulId?.getPointer(this)) }
    fun get_Name(pbszName: CPointer<*>?): Int = checkHresult(abiIWdsTransportContent_9(ptr, pbszName))
    fun get_Name(pbszName: CValuesRef<*>?): Int = memScoped { get_Name(pbszName?.getPointer(this)) }
    fun RetrieveSessions(ppWdsTransportSessions: CPointer<*>?): Int = checkHresult(abiIWdsTransportContent_10(ptr, ppWdsTransportSessions))
    fun RetrieveSessions(ppWdsTransportSessions: CValuesRef<*>?): Int = memScoped { RetrieveSessions(ppWdsTransportSessions?.getPointer(this)) }
    fun Terminate(): Int = checkHresult(abiIWdsTransportContent_11(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd405d711u, 0x296u, 0x4ab4u, 0xa860ac7d32e65798uL)
    }
}

interface IWdsTransportContentImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Namespace(ppWdsTransportNamespace: COpaquePointer?): Int
    fun get_Id(pulId: COpaquePointer?): Int
    fun get_Name(pbszName: COpaquePointer?): Int
    fun RetrieveSessions(ppWdsTransportSessions: COpaquePointer?): Int
    fun Terminate(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd405d711u, 0x296u, 0x4ab4u, 0xa860ac7d32e65798uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd405d711u, 0x296u, 0x4ab4u, 0xa860ac7d32e65798uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportContentImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWdsTransportContentImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWdsTransportContentImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWdsTransportContentImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportContentImpl).get_Namespace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportContentImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportContentImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportContentImpl).RetrieveSessions(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportContentImpl).Terminate() } },
            ))
        }
    }
}

private fun abiIWdsTransportContentProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportContentProvider_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportContentProvider_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportContentProvider_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWdsTransportContentProvider(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(pbszName: CPointer<*>?): Int = checkHresult(abiIWdsTransportContentProvider_7(ptr, pbszName))
    fun get_Name(pbszName: CValuesRef<*>?): Int = memScoped { get_Name(pbszName?.getPointer(this)) }
    fun get_Description(pbszDescription: CPointer<*>?): Int = checkHresult(abiIWdsTransportContentProvider_8(ptr, pbszDescription))
    fun get_Description(pbszDescription: CValuesRef<*>?): Int = memScoped { get_Description(pbszDescription?.getPointer(this)) }
    fun get_FilePath(pbszFilePath: CPointer<*>?): Int = checkHresult(abiIWdsTransportContentProvider_9(ptr, pbszFilePath))
    fun get_FilePath(pbszFilePath: CValuesRef<*>?): Int = memScoped { get_FilePath(pbszFilePath?.getPointer(this)) }
    fun get_InitializationRoutine(pbszInitializationRoutine: CPointer<*>?): Int = checkHresult(abiIWdsTransportContentProvider_10(ptr, pbszInitializationRoutine))
    fun get_InitializationRoutine(pbszInitializationRoutine: CValuesRef<*>?): Int = memScoped { get_InitializationRoutine(pbszInitializationRoutine?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9489f24u, 0xf219u, 0x4acfu, 0xaad7265c7c08a6aeuL)
    }
}

interface IWdsTransportContentProviderImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(pbszName: COpaquePointer?): Int
    fun get_Description(pbszDescription: COpaquePointer?): Int
    fun get_FilePath(pbszFilePath: COpaquePointer?): Int
    fun get_InitializationRoutine(pbszInitializationRoutine: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9489f24u, 0xf219u, 0x4acfu, 0xaad7265c7c08a6aeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb9489f24u, 0xf219u, 0x4acfu, 0xaad7265c7c08a6aeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportContentProviderImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWdsTransportContentProviderImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWdsTransportContentProviderImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWdsTransportContentProviderImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportContentProviderImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportContentProviderImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportContentProviderImpl).get_FilePath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportContentProviderImpl).get_InitializationRoutine(a0) } },
            ))
        }
    }
}

private fun abiIWdsTransportDiagnosticsPolicy_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportDiagnosticsPolicy_12(self: COpaquePointer?, a0: Short): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWdsTransportDiagnosticsPolicy_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportDiagnosticsPolicy_14(self: COpaquePointer?, a0: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IWdsTransportDiagnosticsPolicy(ptr: COpaquePointer) : IWdsTransportCacheable(ptr) {
    fun get_Enabled(pbEnabled: CPointer<*>?): Int = checkHresult(abiIWdsTransportDiagnosticsPolicy_11(ptr, pbEnabled))
    fun get_Enabled(pbEnabled: CValuesRef<*>?): Int = memScoped { get_Enabled(pbEnabled?.getPointer(this)) }
    fun put_Enabled(bEnabled: Short): Int = checkHresult(abiIWdsTransportDiagnosticsPolicy_12(ptr, bEnabled))
    fun get_Components(pulComponents: CPointer<*>?): Int = checkHresult(abiIWdsTransportDiagnosticsPolicy_13(ptr, pulComponents))
    fun get_Components(pulComponents: CValuesRef<*>?): Int = memScoped { get_Components(pulComponents?.getPointer(this)) }
    fun put_Components(ulComponents: UInt): Int = checkHresult(abiIWdsTransportDiagnosticsPolicy_14(ptr, ulComponents))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13b33efcu, 0x7856u, 0x4f61u, 0x9a598de67b6b87b6uL)
    }
}

interface IWdsTransportDiagnosticsPolicyImpl : IWdsTransportCacheableImpl {
    fun get_Enabled(pbEnabled: COpaquePointer?): Int
    fun put_Enabled(bEnabled: Short): Int
    fun get_Components(pulComponents: COpaquePointer?): Int
    fun put_Components(ulComponents: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13b33efcu, 0x7856u, 0x4f61u, 0x9a598de67b6b87b6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x13b33efcu, 0x7856u, 0x4f61u, 0x9a598de67b6b87b6uL), guidOf(0x46ad894bu, 0xbabu, 0x47dcu, 0x84b27b553f1d8f80uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportDiagnosticsPolicyImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWdsTransportDiagnosticsPolicyImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWdsTransportDiagnosticsPolicyImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWdsTransportDiagnosticsPolicyImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportDiagnosticsPolicyImpl).get_Dirty(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportDiagnosticsPolicyImpl).Discard() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportDiagnosticsPolicyImpl).Refresh() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportDiagnosticsPolicyImpl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportDiagnosticsPolicyImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWdsTransportDiagnosticsPolicyImpl).put_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportDiagnosticsPolicyImpl).get_Components(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWdsTransportDiagnosticsPolicyImpl).put_Components(a0) } },
            ))
        }
    }
}

private fun abiIWdsTransportManager_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWdsTransportManager(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetWdsTransportServer(bszServerName: CPointer<*>?, ppWdsTransportServer: CPointer<*>?): Int = checkHresult(abiIWdsTransportManager_7(ptr, bszServerName, ppWdsTransportServer))
    fun GetWdsTransportServer(bszServerName: CValuesRef<*>?, ppWdsTransportServer: CValuesRef<*>?): Int = memScoped { GetWdsTransportServer(bszServerName?.getPointer(this), ppWdsTransportServer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b0d35f5u, 0x1b13u, 0x4afdu, 0xb8786526dc340b5duL)
    }
}

interface IWdsTransportManagerImpl : windows.win32.system.com.IDispatchImpl {
    fun GetWdsTransportServer(bszServerName: COpaquePointer?, ppWdsTransportServer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b0d35f5u, 0x1b13u, 0x4afdu, 0xb8786526dc340b5duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5b0d35f5u, 0x1b13u, 0x4afdu, 0xb8786526dc340b5duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportManagerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWdsTransportManagerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWdsTransportManagerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWdsTransportManagerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWdsTransportManagerImpl).GetWdsTransportServer(a0, a1) } },
            ))
        }
    }
}

private fun abiIWdsTransportMulticastSessionPolicy_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportMulticastSessionPolicy_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWdsTransportMulticastSessionPolicy_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportMulticastSessionPolicy_14(self: COpaquePointer?, a0: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWdsTransportMulticastSessionPolicy_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportMulticastSessionPolicy_16(self: COpaquePointer?, a0: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWdsTransportMulticastSessionPolicy_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportMulticastSessionPolicy_18(self: COpaquePointer?, a0: Short): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IWdsTransportMulticastSessionPolicy(ptr: COpaquePointer) : IWdsTransportCacheable(ptr) {
    fun get_SlowClientHandling(pSlowClientHandling: CPointer<*>?): Int = checkHresult(abiIWdsTransportMulticastSessionPolicy_11(ptr, pSlowClientHandling))
    fun get_SlowClientHandling(pSlowClientHandling: CValuesRef<*>?): Int = memScoped { get_SlowClientHandling(pSlowClientHandling?.getPointer(this)) }
    fun put_SlowClientHandling(SlowClientHandling: Int): Int = checkHresult(abiIWdsTransportMulticastSessionPolicy_12(ptr, SlowClientHandling))
    fun get_AutoDisconnectThreshold(pulThreshold: CPointer<*>?): Int = checkHresult(abiIWdsTransportMulticastSessionPolicy_13(ptr, pulThreshold))
    fun get_AutoDisconnectThreshold(pulThreshold: CValuesRef<*>?): Int = memScoped { get_AutoDisconnectThreshold(pulThreshold?.getPointer(this)) }
    fun put_AutoDisconnectThreshold(ulThreshold: UInt): Int = checkHresult(abiIWdsTransportMulticastSessionPolicy_14(ptr, ulThreshold))
    fun get_MultistreamStreamCount(pulStreamCount: CPointer<*>?): Int = checkHresult(abiIWdsTransportMulticastSessionPolicy_15(ptr, pulStreamCount))
    fun get_MultistreamStreamCount(pulStreamCount: CValuesRef<*>?): Int = memScoped { get_MultistreamStreamCount(pulStreamCount?.getPointer(this)) }
    fun put_MultistreamStreamCount(ulStreamCount: UInt): Int = checkHresult(abiIWdsTransportMulticastSessionPolicy_16(ptr, ulStreamCount))
    fun get_SlowClientFallback(pbClientFallback: CPointer<*>?): Int = checkHresult(abiIWdsTransportMulticastSessionPolicy_17(ptr, pbClientFallback))
    fun get_SlowClientFallback(pbClientFallback: CValuesRef<*>?): Int = memScoped { get_SlowClientFallback(pbClientFallback?.getPointer(this)) }
    fun put_SlowClientFallback(bClientFallback: Short): Int = checkHresult(abiIWdsTransportMulticastSessionPolicy_18(ptr, bClientFallback))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e5753cfu, 0x68ecu, 0x4504u, 0xa9514a003266606buL)
    }
}

interface IWdsTransportMulticastSessionPolicyImpl : IWdsTransportCacheableImpl {
    fun get_SlowClientHandling(pSlowClientHandling: COpaquePointer?): Int
    fun put_SlowClientHandling(SlowClientHandling: Int): Int
    fun get_AutoDisconnectThreshold(pulThreshold: COpaquePointer?): Int
    fun put_AutoDisconnectThreshold(ulThreshold: UInt): Int
    fun get_MultistreamStreamCount(pulStreamCount: COpaquePointer?): Int
    fun put_MultistreamStreamCount(ulStreamCount: UInt): Int
    fun get_SlowClientFallback(pbClientFallback: COpaquePointer?): Int
    fun put_SlowClientFallback(bClientFallback: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e5753cfu, 0x68ecu, 0x4504u, 0xa9514a003266606buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4e5753cfu, 0x68ecu, 0x4504u, 0xa9514a003266606buL), guidOf(0x46ad894bu, 0xbabu, 0x47dcu, 0x84b27b553f1d8f80uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportMulticastSessionPolicyImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWdsTransportMulticastSessionPolicyImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWdsTransportMulticastSessionPolicyImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWdsTransportMulticastSessionPolicyImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportMulticastSessionPolicyImpl).get_Dirty(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportMulticastSessionPolicyImpl).Discard() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportMulticastSessionPolicyImpl).Refresh() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportMulticastSessionPolicyImpl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportMulticastSessionPolicyImpl).get_SlowClientHandling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWdsTransportMulticastSessionPolicyImpl).put_SlowClientHandling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportMulticastSessionPolicyImpl).get_AutoDisconnectThreshold(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWdsTransportMulticastSessionPolicyImpl).put_AutoDisconnectThreshold(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportMulticastSessionPolicyImpl).get_MultistreamStreamCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWdsTransportMulticastSessionPolicyImpl).put_MultistreamStreamCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportMulticastSessionPolicyImpl).get_SlowClientFallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWdsTransportMulticastSessionPolicyImpl).put_SlowClientFallback(a0) } },
            ))
        }
    }
}

private fun abiIWdsTransportNamespace_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportNamespace_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportNamespace_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportNamespace_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportNamespace_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportNamespace_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportNamespace_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportNamespace_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportNamespace_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportNamespace_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportNamespace_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportNamespace_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportNamespace_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportNamespace_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportNamespace_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportNamespace_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportNamespace_23(self: COpaquePointer?): Int = method(self, 23).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWdsTransportNamespace_24(self: COpaquePointer?, a0: Short): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWdsTransportNamespace_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportNamespace_26(self: COpaquePointer?): Int = method(self, 26).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWdsTransportNamespace_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWdsTransportNamespace(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Type(pType: CPointer<*>?): Int = checkHresult(abiIWdsTransportNamespace_7(ptr, pType))
    fun get_Type(pType: CValuesRef<*>?): Int = memScoped { get_Type(pType?.getPointer(this)) }
    fun get_Id(pulId: CPointer<*>?): Int = checkHresult(abiIWdsTransportNamespace_8(ptr, pulId))
    fun get_Id(pulId: CValuesRef<*>?): Int = memScoped { get_Id(pulId?.getPointer(this)) }
    fun get_Name(pbszName: CPointer<*>?): Int = checkHresult(abiIWdsTransportNamespace_9(ptr, pbszName))
    fun get_Name(pbszName: CValuesRef<*>?): Int = memScoped { get_Name(pbszName?.getPointer(this)) }
    fun put_Name(bszName: CPointer<*>?): Int = checkHresult(abiIWdsTransportNamespace_10(ptr, bszName))
    fun put_Name(bszName: CValuesRef<*>?): Int = memScoped { put_Name(bszName?.getPointer(this)) }
    fun get_FriendlyName(pbszFriendlyName: CPointer<*>?): Int = checkHresult(abiIWdsTransportNamespace_11(ptr, pbszFriendlyName))
    fun get_FriendlyName(pbszFriendlyName: CValuesRef<*>?): Int = memScoped { get_FriendlyName(pbszFriendlyName?.getPointer(this)) }
    fun put_FriendlyName(bszFriendlyName: CPointer<*>?): Int = checkHresult(abiIWdsTransportNamespace_12(ptr, bszFriendlyName))
    fun put_FriendlyName(bszFriendlyName: CValuesRef<*>?): Int = memScoped { put_FriendlyName(bszFriendlyName?.getPointer(this)) }
    fun get_Description(pbszDescription: CPointer<*>?): Int = checkHresult(abiIWdsTransportNamespace_13(ptr, pbszDescription))
    fun get_Description(pbszDescription: CValuesRef<*>?): Int = memScoped { get_Description(pbszDescription?.getPointer(this)) }
    fun put_Description(bszDescription: CPointer<*>?): Int = checkHresult(abiIWdsTransportNamespace_14(ptr, bszDescription))
    fun put_Description(bszDescription: CValuesRef<*>?): Int = memScoped { put_Description(bszDescription?.getPointer(this)) }
    fun get_ContentProvider(pbszContentProvider: CPointer<*>?): Int = checkHresult(abiIWdsTransportNamespace_15(ptr, pbszContentProvider))
    fun get_ContentProvider(pbszContentProvider: CValuesRef<*>?): Int = memScoped { get_ContentProvider(pbszContentProvider?.getPointer(this)) }
    fun put_ContentProvider(bszContentProvider: CPointer<*>?): Int = checkHresult(abiIWdsTransportNamespace_16(ptr, bszContentProvider))
    fun put_ContentProvider(bszContentProvider: CValuesRef<*>?): Int = memScoped { put_ContentProvider(bszContentProvider?.getPointer(this)) }
    fun get_Configuration(pbszConfiguration: CPointer<*>?): Int = checkHresult(abiIWdsTransportNamespace_17(ptr, pbszConfiguration))
    fun get_Configuration(pbszConfiguration: CValuesRef<*>?): Int = memScoped { get_Configuration(pbszConfiguration?.getPointer(this)) }
    fun put_Configuration(bszConfiguration: CPointer<*>?): Int = checkHresult(abiIWdsTransportNamespace_18(ptr, bszConfiguration))
    fun put_Configuration(bszConfiguration: CValuesRef<*>?): Int = memScoped { put_Configuration(bszConfiguration?.getPointer(this)) }
    fun get_Registered(pbRegistered: CPointer<*>?): Int = checkHresult(abiIWdsTransportNamespace_19(ptr, pbRegistered))
    fun get_Registered(pbRegistered: CValuesRef<*>?): Int = memScoped { get_Registered(pbRegistered?.getPointer(this)) }
    fun get_Tombstoned(pbTombstoned: CPointer<*>?): Int = checkHresult(abiIWdsTransportNamespace_20(ptr, pbTombstoned))
    fun get_Tombstoned(pbTombstoned: CValuesRef<*>?): Int = memScoped { get_Tombstoned(pbTombstoned?.getPointer(this)) }
    fun get_TombstoneTime(pTombstoneTime: CPointer<*>?): Int = checkHresult(abiIWdsTransportNamespace_21(ptr, pTombstoneTime))
    fun get_TombstoneTime(pTombstoneTime: CValuesRef<*>?): Int = memScoped { get_TombstoneTime(pTombstoneTime?.getPointer(this)) }
    fun get_TransmissionStarted(pbTransmissionStarted: CPointer<*>?): Int = checkHresult(abiIWdsTransportNamespace_22(ptr, pbTransmissionStarted))
    fun get_TransmissionStarted(pbTransmissionStarted: CValuesRef<*>?): Int = memScoped { get_TransmissionStarted(pbTransmissionStarted?.getPointer(this)) }
    fun Register(): Int = checkHresult(abiIWdsTransportNamespace_23(ptr))
    fun Deregister(bTerminateSessions: Short): Int = checkHresult(abiIWdsTransportNamespace_24(ptr, bTerminateSessions))
    fun Clone(ppWdsTransportNamespaceClone: CPointer<*>?): Int = checkHresult(abiIWdsTransportNamespace_25(ptr, ppWdsTransportNamespaceClone))
    fun Clone(ppWdsTransportNamespaceClone: CValuesRef<*>?): Int = memScoped { Clone(ppWdsTransportNamespaceClone?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiIWdsTransportNamespace_26(ptr))
    fun RetrieveContents(ppWdsTransportContents: CPointer<*>?): Int = checkHresult(abiIWdsTransportNamespace_27(ptr, ppWdsTransportContents))
    fun RetrieveContents(ppWdsTransportContents: CValuesRef<*>?): Int = memScoped { RetrieveContents(ppWdsTransportContents?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfa561f57u, 0xfbefu, 0x4ed3u, 0xb056127cb1b33b84uL)
    }
}

interface IWdsTransportNamespaceImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Type(pType: COpaquePointer?): Int
    fun get_Id(pulId: COpaquePointer?): Int
    fun get_Name(pbszName: COpaquePointer?): Int
    fun put_Name(bszName: COpaquePointer?): Int
    fun get_FriendlyName(pbszFriendlyName: COpaquePointer?): Int
    fun put_FriendlyName(bszFriendlyName: COpaquePointer?): Int
    fun get_Description(pbszDescription: COpaquePointer?): Int
    fun put_Description(bszDescription: COpaquePointer?): Int
    fun get_ContentProvider(pbszContentProvider: COpaquePointer?): Int
    fun put_ContentProvider(bszContentProvider: COpaquePointer?): Int
    fun get_Configuration(pbszConfiguration: COpaquePointer?): Int
    fun put_Configuration(bszConfiguration: COpaquePointer?): Int
    fun get_Registered(pbRegistered: COpaquePointer?): Int
    fun get_Tombstoned(pbTombstoned: COpaquePointer?): Int
    fun get_TombstoneTime(pTombstoneTime: COpaquePointer?): Int
    fun get_TransmissionStarted(pbTransmissionStarted: COpaquePointer?): Int
    fun Register(): Int
    fun Deregister(bTerminateSessions: Short): Int
    fun Clone(ppWdsTransportNamespaceClone: COpaquePointer?): Int
    fun Refresh(): Int
    fun RetrieveContents(ppWdsTransportContents: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfa561f57u, 0xfbefu, 0x4ed3u, 0xb056127cb1b33b84uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfa561f57u, 0xfbefu, 0x4ed3u, 0xb056127cb1b33b84uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceImpl).get_FriendlyName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceImpl).put_FriendlyName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceImpl).get_ContentProvider(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceImpl).put_ContentProvider(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceImpl).get_Configuration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceImpl).put_Configuration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceImpl).get_Registered(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceImpl).get_Tombstoned(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceImpl).get_TombstoneTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceImpl).get_TransmissionStarted(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceImpl).Register() } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWdsTransportNamespaceImpl).Deregister(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceImpl).Refresh() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceImpl).RetrieveContents(a0) } },
            ))
        }
    }
}

open class IWdsTransportNamespaceAutoCast(ptr: COpaquePointer) : IWdsTransportNamespace(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad931a72u, 0xc4bdu, 0x4c41u, 0x8fbc59c9c748df9euL)
    }
}

interface IWdsTransportNamespaceAutoCastImpl : IWdsTransportNamespaceImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad931a72u, 0xc4bdu, 0x4c41u, 0x8fbc59c9c748df9euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xad931a72u, 0xc4bdu, 0x4c41u, 0x8fbc59c9c748df9euL), guidOf(0xfa561f57u, 0xfbefu, 0x4ed3u, 0xb056127cb1b33b84uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceAutoCastImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceAutoCastImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceAutoCastImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceAutoCastImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceAutoCastImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceAutoCastImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceAutoCastImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceAutoCastImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceAutoCastImpl).get_FriendlyName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceAutoCastImpl).put_FriendlyName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceAutoCastImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceAutoCastImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceAutoCastImpl).get_ContentProvider(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceAutoCastImpl).put_ContentProvider(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceAutoCastImpl).get_Configuration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceAutoCastImpl).put_Configuration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceAutoCastImpl).get_Registered(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceAutoCastImpl).get_Tombstoned(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceAutoCastImpl).get_TombstoneTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceAutoCastImpl).get_TransmissionStarted(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceAutoCastImpl).Register() } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWdsTransportNamespaceAutoCastImpl).Deregister(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceAutoCastImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceAutoCastImpl).Refresh() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceAutoCastImpl).RetrieveContents(a0) } },
            ))
        }
    }
}

private fun abiIWdsTransportNamespaceManager_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4))

private fun abiIWdsTransportNamespaceManager_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWdsTransportNamespaceManager_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Short, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

open class IWdsTransportNamespaceManager(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun CreateNamespace(NamespaceType: Int, bszNamespaceName: CPointer<*>?, bszContentProvider: CPointer<*>?, bszConfiguration: CPointer<*>?, ppWdsTransportNamespace: CPointer<*>?): Int = checkHresult(abiIWdsTransportNamespaceManager_7(ptr, NamespaceType, bszNamespaceName, bszContentProvider, bszConfiguration, ppWdsTransportNamespace))
    fun CreateNamespace(NamespaceType: Int, bszNamespaceName: CValuesRef<*>?, bszContentProvider: CValuesRef<*>?, bszConfiguration: CValuesRef<*>?, ppWdsTransportNamespace: CValuesRef<*>?): Int = memScoped { CreateNamespace(NamespaceType, bszNamespaceName?.getPointer(this), bszContentProvider?.getPointer(this), bszConfiguration?.getPointer(this), ppWdsTransportNamespace?.getPointer(this)) }
    fun RetrieveNamespace(bszNamespaceName: CPointer<*>?, ppWdsTransportNamespace: CPointer<*>?): Int = checkHresult(abiIWdsTransportNamespaceManager_8(ptr, bszNamespaceName, ppWdsTransportNamespace))
    fun RetrieveNamespace(bszNamespaceName: CValuesRef<*>?, ppWdsTransportNamespace: CValuesRef<*>?): Int = memScoped { RetrieveNamespace(bszNamespaceName?.getPointer(this), ppWdsTransportNamespace?.getPointer(this)) }
    fun RetrieveNamespaces(bszContentProvider: CPointer<*>?, bszNamespaceName: CPointer<*>?, bIncludeTombstones: Short, ppWdsTransportNamespaces: CPointer<*>?): Int = checkHresult(abiIWdsTransportNamespaceManager_9(ptr, bszContentProvider, bszNamespaceName, bIncludeTombstones, ppWdsTransportNamespaces))
    fun RetrieveNamespaces(bszContentProvider: CValuesRef<*>?, bszNamespaceName: CValuesRef<*>?, bIncludeTombstones: Short, ppWdsTransportNamespaces: CValuesRef<*>?): Int = memScoped { RetrieveNamespaces(bszContentProvider?.getPointer(this), bszNamespaceName?.getPointer(this), bIncludeTombstones, ppWdsTransportNamespaces?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3e22d9f6u, 0x3777u, 0x4d98u, 0x83e1f98696717ba3uL)
    }
}

interface IWdsTransportNamespaceManagerImpl : windows.win32.system.com.IDispatchImpl {
    fun CreateNamespace(NamespaceType: Int, bszNamespaceName: COpaquePointer?, bszContentProvider: COpaquePointer?, bszConfiguration: COpaquePointer?, ppWdsTransportNamespace: COpaquePointer?): Int
    fun RetrieveNamespace(bszNamespaceName: COpaquePointer?, ppWdsTransportNamespace: COpaquePointer?): Int
    fun RetrieveNamespaces(bszContentProvider: COpaquePointer?, bszNamespaceName: COpaquePointer?, bIncludeTombstones: Short, ppWdsTransportNamespaces: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3e22d9f6u, 0x3777u, 0x4d98u, 0x83e1f98696717ba3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3e22d9f6u, 0x3777u, 0x4d98u, 0x83e1f98696717ba3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceManagerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceManagerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceManagerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceManagerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceManagerImpl).CreateNamespace(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceManagerImpl).RetrieveNamespace(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Short, a3: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceManagerImpl).RetrieveNamespaces(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWdsTransportNamespaceScheduledCast_28(self: COpaquePointer?): Int = method(self, 28).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWdsTransportNamespaceScheduledCast(ptr: COpaquePointer) : IWdsTransportNamespace(ptr) {
    fun StartTransmission(): Int = checkHresult(abiIWdsTransportNamespaceScheduledCast_28(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3840cecfu, 0xd76cu, 0x416eu, 0xa4cc31c741d2874buL)
    }
}

interface IWdsTransportNamespaceScheduledCastImpl : IWdsTransportNamespaceImpl {
    fun StartTransmission(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3840cecfu, 0xd76cu, 0x416eu, 0xa4cc31c741d2874buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3840cecfu, 0xd76cu, 0x416eu, 0xa4cc31c741d2874buL), guidOf(0xfa561f57u, 0xfbefu, 0x4ed3u, 0xb056127cb1b33b84uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastImpl).get_FriendlyName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastImpl).put_FriendlyName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastImpl).get_ContentProvider(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastImpl).put_ContentProvider(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastImpl).get_Configuration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastImpl).put_Configuration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastImpl).get_Registered(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastImpl).get_Tombstoned(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastImpl).get_TombstoneTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastImpl).get_TransmissionStarted(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastImpl).Register() } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastImpl).Deregister(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastImpl).Refresh() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastImpl).RetrieveContents(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastImpl).StartTransmission() } },
            ))
        }
    }
}

private fun abiIWdsTransportNamespaceScheduledCastAutoStart_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportNamespaceScheduledCastAutoStart_30(self: COpaquePointer?, a0: UInt): Int = method(self, 30).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWdsTransportNamespaceScheduledCastAutoStart_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportNamespaceScheduledCastAutoStart_32(self: COpaquePointer?, a0: Double): Int = method(self, 32).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

open class IWdsTransportNamespaceScheduledCastAutoStart(ptr: COpaquePointer) : IWdsTransportNamespaceScheduledCast(ptr) {
    fun get_MinimumClients(pulMinimumClients: CPointer<*>?): Int = checkHresult(abiIWdsTransportNamespaceScheduledCastAutoStart_29(ptr, pulMinimumClients))
    fun get_MinimumClients(pulMinimumClients: CValuesRef<*>?): Int = memScoped { get_MinimumClients(pulMinimumClients?.getPointer(this)) }
    fun put_MinimumClients(ulMinimumClients: UInt): Int = checkHresult(abiIWdsTransportNamespaceScheduledCastAutoStart_30(ptr, ulMinimumClients))
    fun get_StartTime(pStartTime: CPointer<*>?): Int = checkHresult(abiIWdsTransportNamespaceScheduledCastAutoStart_31(ptr, pStartTime))
    fun get_StartTime(pStartTime: CValuesRef<*>?): Int = memScoped { get_StartTime(pStartTime?.getPointer(this)) }
    fun put_StartTime(StartTime: Double): Int = checkHresult(abiIWdsTransportNamespaceScheduledCastAutoStart_32(ptr, StartTime))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd606af3du, 0xea9cu, 0x4219u, 0x961e7491d618d9b9uL)
    }
}

interface IWdsTransportNamespaceScheduledCastAutoStartImpl : IWdsTransportNamespaceScheduledCastImpl {
    fun get_MinimumClients(pulMinimumClients: COpaquePointer?): Int
    fun put_MinimumClients(ulMinimumClients: UInt): Int
    fun get_StartTime(pStartTime: COpaquePointer?): Int
    fun put_StartTime(StartTime: Double): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd606af3du, 0xea9cu, 0x4219u, 0x961e7491d618d9b9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd606af3du, 0xea9cu, 0x4219u, 0x961e7491d618d9b9uL), guidOf(0x3840cecfu, 0xd76cu, 0x416eu, 0xa4cc31c741d2874buL), guidOf(0xfa561f57u, 0xfbefu, 0x4ed3u, 0xb056127cb1b33b84uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastAutoStartImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastAutoStartImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastAutoStartImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastAutoStartImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastAutoStartImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastAutoStartImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastAutoStartImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastAutoStartImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastAutoStartImpl).get_FriendlyName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastAutoStartImpl).put_FriendlyName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastAutoStartImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastAutoStartImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastAutoStartImpl).get_ContentProvider(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastAutoStartImpl).put_ContentProvider(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastAutoStartImpl).get_Configuration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastAutoStartImpl).put_Configuration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastAutoStartImpl).get_Registered(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastAutoStartImpl).get_Tombstoned(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastAutoStartImpl).get_TombstoneTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastAutoStartImpl).get_TransmissionStarted(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastAutoStartImpl).Register() } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastAutoStartImpl).Deregister(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastAutoStartImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastAutoStartImpl).Refresh() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastAutoStartImpl).RetrieveContents(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastAutoStartImpl).StartTransmission() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastAutoStartImpl).get_MinimumClients(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastAutoStartImpl).put_MinimumClients(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastAutoStartImpl).get_StartTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastAutoStartImpl).put_StartTime(a0) } },
            ))
        }
    }
}

open class IWdsTransportNamespaceScheduledCastManualStart(ptr: COpaquePointer) : IWdsTransportNamespaceScheduledCast(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13e6e4cu, 0xe6a7u, 0x4fb5u, 0xb7ffd9f5da805c31uL)
    }
}

interface IWdsTransportNamespaceScheduledCastManualStartImpl : IWdsTransportNamespaceScheduledCastImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13e6e4cu, 0xe6a7u, 0x4fb5u, 0xb7ffd9f5da805c31uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x13e6e4cu, 0xe6a7u, 0x4fb5u, 0xb7ffd9f5da805c31uL), guidOf(0x3840cecfu, 0xd76cu, 0x416eu, 0xa4cc31c741d2874buL), guidOf(0xfa561f57u, 0xfbefu, 0x4ed3u, 0xb056127cb1b33b84uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastManualStartImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastManualStartImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastManualStartImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastManualStartImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastManualStartImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastManualStartImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastManualStartImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastManualStartImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastManualStartImpl).get_FriendlyName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastManualStartImpl).put_FriendlyName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastManualStartImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastManualStartImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastManualStartImpl).get_ContentProvider(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastManualStartImpl).put_ContentProvider(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastManualStartImpl).get_Configuration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastManualStartImpl).put_Configuration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastManualStartImpl).get_Registered(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastManualStartImpl).get_Tombstoned(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastManualStartImpl).get_TombstoneTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastManualStartImpl).get_TransmissionStarted(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastManualStartImpl).Register() } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastManualStartImpl).Deregister(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastManualStartImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastManualStartImpl).Refresh() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastManualStartImpl).RetrieveContents(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportNamespaceScheduledCastManualStartImpl).StartTransmission() } },
            ))
        }
    }
}

private fun abiIWdsTransportServer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportServer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportServer_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportServer_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportServer_11(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

open class IWdsTransportServer(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(pbszName: CPointer<*>?): Int = checkHresult(abiIWdsTransportServer_7(ptr, pbszName))
    fun get_Name(pbszName: CValuesRef<*>?): Int = memScoped { get_Name(pbszName?.getPointer(this)) }
    fun get_SetupManager(ppWdsTransportSetupManager: CPointer<*>?): Int = checkHresult(abiIWdsTransportServer_8(ptr, ppWdsTransportSetupManager))
    fun get_SetupManager(ppWdsTransportSetupManager: CValuesRef<*>?): Int = memScoped { get_SetupManager(ppWdsTransportSetupManager?.getPointer(this)) }
    fun get_ConfigurationManager(ppWdsTransportConfigurationManager: CPointer<*>?): Int = checkHresult(abiIWdsTransportServer_9(ptr, ppWdsTransportConfigurationManager))
    fun get_ConfigurationManager(ppWdsTransportConfigurationManager: CValuesRef<*>?): Int = memScoped { get_ConfigurationManager(ppWdsTransportConfigurationManager?.getPointer(this)) }
    fun get_NamespaceManager(ppWdsTransportNamespaceManager: CPointer<*>?): Int = checkHresult(abiIWdsTransportServer_10(ptr, ppWdsTransportNamespaceManager))
    fun get_NamespaceManager(ppWdsTransportNamespaceManager: CValuesRef<*>?): Int = memScoped { get_NamespaceManager(ppWdsTransportNamespaceManager?.getPointer(this)) }
    fun DisconnectClient(ulClientId: UInt, DisconnectionType: Int): Int = checkHresult(abiIWdsTransportServer_11(ptr, ulClientId, DisconnectionType))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ccd093u, 0x830du, 0x4344u, 0xa30a73ae8e8fca90uL)
    }
}

interface IWdsTransportServerImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(pbszName: COpaquePointer?): Int
    fun get_SetupManager(ppWdsTransportSetupManager: COpaquePointer?): Int
    fun get_ConfigurationManager(ppWdsTransportConfigurationManager: COpaquePointer?): Int
    fun get_NamespaceManager(ppWdsTransportNamespaceManager: COpaquePointer?): Int
    fun DisconnectClient(ulClientId: UInt, DisconnectionType: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ccd093u, 0x830du, 0x4344u, 0xa30a73ae8e8fca90uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9ccd093u, 0x830du, 0x4344u, 0xa30a73ae8e8fca90uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportServerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWdsTransportServerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWdsTransportServerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWdsTransportServerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportServerImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportServerImpl).get_SetupManager(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportServerImpl).get_ConfigurationManager(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportServerImpl).get_NamespaceManager(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int -> implemented(self) { (it as IWdsTransportServerImpl).DisconnectClient(a0, a1) } },
            ))
        }
    }
}

private fun abiIWdsTransportServer2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWdsTransportServer2(ptr: COpaquePointer) : IWdsTransportServer(ptr) {
    fun get_TftpManager(ppWdsTransportTftpManager: CPointer<*>?): Int = checkHresult(abiIWdsTransportServer2_12(ptr, ppWdsTransportTftpManager))
    fun get_TftpManager(ppWdsTransportTftpManager: CValuesRef<*>?): Int = memScoped { get_TftpManager(ppWdsTransportTftpManager?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x256e999fu, 0x6df4u, 0x4538u, 0x81b9857b9ab8fb47uL)
    }
}

interface IWdsTransportServer2Impl : IWdsTransportServerImpl {
    fun get_TftpManager(ppWdsTransportTftpManager: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x256e999fu, 0x6df4u, 0x4538u, 0x81b9857b9ab8fb47uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x256e999fu, 0x6df4u, 0x4538u, 0x81b9857b9ab8fb47uL), guidOf(0x9ccd093u, 0x830du, 0x4344u, 0xa30a73ae8e8fca90uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportServer2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWdsTransportServer2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWdsTransportServer2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWdsTransportServer2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportServer2Impl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportServer2Impl).get_SetupManager(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportServer2Impl).get_ConfigurationManager(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportServer2Impl).get_NamespaceManager(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int -> implemented(self) { (it as IWdsTransportServer2Impl).DisconnectClient(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportServer2Impl).get_TftpManager(a0) } },
            ))
        }
    }
}

private fun abiIWdsTransportServicePolicy_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWdsTransportServicePolicy_12(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIWdsTransportServicePolicy_13(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWdsTransportServicePolicy_14(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWdsTransportServicePolicy_15(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWdsTransportServicePolicy_16(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWdsTransportServicePolicy_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportServicePolicy_18(self: COpaquePointer?, a0: UInt): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWdsTransportServicePolicy_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportServicePolicy_20(self: COpaquePointer?, a0: UInt): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWdsTransportServicePolicy_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportServicePolicy_22(self: COpaquePointer?, a0: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IWdsTransportServicePolicy(ptr: COpaquePointer) : IWdsTransportCacheable(ptr) {
    fun get_IpAddressSource(AddressType: Int, pSourceType: CPointer<*>?): Int = checkHresult(abiIWdsTransportServicePolicy_11(ptr, AddressType, pSourceType))
    fun get_IpAddressSource(AddressType: Int, pSourceType: CValuesRef<*>?): Int = memScoped { get_IpAddressSource(AddressType, pSourceType?.getPointer(this)) }
    fun put_IpAddressSource(AddressType: Int, SourceType: Int): Int = checkHresult(abiIWdsTransportServicePolicy_12(ptr, AddressType, SourceType))
    fun get_StartIpAddress(AddressType: Int, pbszStartIpAddress: CPointer<*>?): Int = checkHresult(abiIWdsTransportServicePolicy_13(ptr, AddressType, pbszStartIpAddress))
    fun get_StartIpAddress(AddressType: Int, pbszStartIpAddress: CValuesRef<*>?): Int = memScoped { get_StartIpAddress(AddressType, pbszStartIpAddress?.getPointer(this)) }
    fun put_StartIpAddress(AddressType: Int, bszStartIpAddress: CPointer<*>?): Int = checkHresult(abiIWdsTransportServicePolicy_14(ptr, AddressType, bszStartIpAddress))
    fun put_StartIpAddress(AddressType: Int, bszStartIpAddress: CValuesRef<*>?): Int = memScoped { put_StartIpAddress(AddressType, bszStartIpAddress?.getPointer(this)) }
    fun get_EndIpAddress(AddressType: Int, pbszEndIpAddress: CPointer<*>?): Int = checkHresult(abiIWdsTransportServicePolicy_15(ptr, AddressType, pbszEndIpAddress))
    fun get_EndIpAddress(AddressType: Int, pbszEndIpAddress: CValuesRef<*>?): Int = memScoped { get_EndIpAddress(AddressType, pbszEndIpAddress?.getPointer(this)) }
    fun put_EndIpAddress(AddressType: Int, bszEndIpAddress: CPointer<*>?): Int = checkHresult(abiIWdsTransportServicePolicy_16(ptr, AddressType, bszEndIpAddress))
    fun put_EndIpAddress(AddressType: Int, bszEndIpAddress: CValuesRef<*>?): Int = memScoped { put_EndIpAddress(AddressType, bszEndIpAddress?.getPointer(this)) }
    fun get_StartPort(pulStartPort: CPointer<*>?): Int = checkHresult(abiIWdsTransportServicePolicy_17(ptr, pulStartPort))
    fun get_StartPort(pulStartPort: CValuesRef<*>?): Int = memScoped { get_StartPort(pulStartPort?.getPointer(this)) }
    fun put_StartPort(ulStartPort: UInt): Int = checkHresult(abiIWdsTransportServicePolicy_18(ptr, ulStartPort))
    fun get_EndPort(pulEndPort: CPointer<*>?): Int = checkHresult(abiIWdsTransportServicePolicy_19(ptr, pulEndPort))
    fun get_EndPort(pulEndPort: CValuesRef<*>?): Int = memScoped { get_EndPort(pulEndPort?.getPointer(this)) }
    fun put_EndPort(ulEndPort: UInt): Int = checkHresult(abiIWdsTransportServicePolicy_20(ptr, ulEndPort))
    fun get_NetworkProfile(pProfileType: CPointer<*>?): Int = checkHresult(abiIWdsTransportServicePolicy_21(ptr, pProfileType))
    fun get_NetworkProfile(pProfileType: CValuesRef<*>?): Int = memScoped { get_NetworkProfile(pProfileType?.getPointer(this)) }
    fun put_NetworkProfile(ProfileType: Int): Int = checkHresult(abiIWdsTransportServicePolicy_22(ptr, ProfileType))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9468578u, 0x9f2bu, 0x48ccu, 0xb27aa60799c2750cuL)
    }
}

interface IWdsTransportServicePolicyImpl : IWdsTransportCacheableImpl {
    fun get_IpAddressSource(AddressType: Int, pSourceType: COpaquePointer?): Int
    fun put_IpAddressSource(AddressType: Int, SourceType: Int): Int
    fun get_StartIpAddress(AddressType: Int, pbszStartIpAddress: COpaquePointer?): Int
    fun put_StartIpAddress(AddressType: Int, bszStartIpAddress: COpaquePointer?): Int
    fun get_EndIpAddress(AddressType: Int, pbszEndIpAddress: COpaquePointer?): Int
    fun put_EndIpAddress(AddressType: Int, bszEndIpAddress: COpaquePointer?): Int
    fun get_StartPort(pulStartPort: COpaquePointer?): Int
    fun put_StartPort(ulStartPort: UInt): Int
    fun get_EndPort(pulEndPort: COpaquePointer?): Int
    fun put_EndPort(ulEndPort: UInt): Int
    fun get_NetworkProfile(pProfileType: COpaquePointer?): Int
    fun put_NetworkProfile(ProfileType: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9468578u, 0x9f2bu, 0x48ccu, 0xb27aa60799c2750cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb9468578u, 0x9f2bu, 0x48ccu, 0xb27aa60799c2750cuL), guidOf(0x46ad894bu, 0xbabu, 0x47dcu, 0x84b27b553f1d8f80uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicyImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicyImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicyImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicyImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicyImpl).get_Dirty(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicyImpl).Discard() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicyImpl).Refresh() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicyImpl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicyImpl).get_IpAddressSource(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IWdsTransportServicePolicyImpl).put_IpAddressSource(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicyImpl).get_StartIpAddress(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicyImpl).put_StartIpAddress(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicyImpl).get_EndIpAddress(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicyImpl).put_EndIpAddress(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicyImpl).get_StartPort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWdsTransportServicePolicyImpl).put_StartPort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicyImpl).get_EndPort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWdsTransportServicePolicyImpl).put_EndPort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicyImpl).get_NetworkProfile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWdsTransportServicePolicyImpl).put_NetworkProfile(a0) } },
            ))
        }
    }
}

private fun abiIWdsTransportServicePolicy2_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportServicePolicy2_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWdsTransportServicePolicy2_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportServicePolicy2_26(self: COpaquePointer?, a0: UInt): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWdsTransportServicePolicy2_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportServicePolicy2_28(self: COpaquePointer?, a0: Short): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IWdsTransportServicePolicy2(ptr: COpaquePointer) : IWdsTransportServicePolicy(ptr) {
    fun get_UdpPortPolicy(pUdpPortPolicy: CPointer<*>?): Int = checkHresult(abiIWdsTransportServicePolicy2_23(ptr, pUdpPortPolicy))
    fun get_UdpPortPolicy(pUdpPortPolicy: CValuesRef<*>?): Int = memScoped { get_UdpPortPolicy(pUdpPortPolicy?.getPointer(this)) }
    fun put_UdpPortPolicy(UdpPortPolicy: Int): Int = checkHresult(abiIWdsTransportServicePolicy2_24(ptr, UdpPortPolicy))
    fun get_TftpMaximumBlockSize(pulTftpMaximumBlockSize: CPointer<*>?): Int = checkHresult(abiIWdsTransportServicePolicy2_25(ptr, pulTftpMaximumBlockSize))
    fun get_TftpMaximumBlockSize(pulTftpMaximumBlockSize: CValuesRef<*>?): Int = memScoped { get_TftpMaximumBlockSize(pulTftpMaximumBlockSize?.getPointer(this)) }
    fun put_TftpMaximumBlockSize(ulTftpMaximumBlockSize: UInt): Int = checkHresult(abiIWdsTransportServicePolicy2_26(ptr, ulTftpMaximumBlockSize))
    fun get_EnableTftpVariableWindowExtension(pbEnableTftpVariableWindowExtension: CPointer<*>?): Int = checkHresult(abiIWdsTransportServicePolicy2_27(ptr, pbEnableTftpVariableWindowExtension))
    fun get_EnableTftpVariableWindowExtension(pbEnableTftpVariableWindowExtension: CValuesRef<*>?): Int = memScoped { get_EnableTftpVariableWindowExtension(pbEnableTftpVariableWindowExtension?.getPointer(this)) }
    fun put_EnableTftpVariableWindowExtension(bEnableTftpVariableWindowExtension: Short): Int = checkHresult(abiIWdsTransportServicePolicy2_28(ptr, bEnableTftpVariableWindowExtension))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x65c19e5cu, 0xaa7eu, 0x4b91u, 0x894491e0e5572797uL)
    }
}

interface IWdsTransportServicePolicy2Impl : IWdsTransportServicePolicyImpl {
    fun get_UdpPortPolicy(pUdpPortPolicy: COpaquePointer?): Int
    fun put_UdpPortPolicy(UdpPortPolicy: Int): Int
    fun get_TftpMaximumBlockSize(pulTftpMaximumBlockSize: COpaquePointer?): Int
    fun put_TftpMaximumBlockSize(ulTftpMaximumBlockSize: UInt): Int
    fun get_EnableTftpVariableWindowExtension(pbEnableTftpVariableWindowExtension: COpaquePointer?): Int
    fun put_EnableTftpVariableWindowExtension(bEnableTftpVariableWindowExtension: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x65c19e5cu, 0xaa7eu, 0x4b91u, 0x894491e0e5572797uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x65c19e5cu, 0xaa7eu, 0x4b91u, 0x894491e0e5572797uL), guidOf(0xb9468578u, 0x9f2bu, 0x48ccu, 0xb27aa60799c2750cuL), guidOf(0x46ad894bu, 0xbabu, 0x47dcu, 0x84b27b553f1d8f80uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicy2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicy2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicy2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicy2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicy2Impl).get_Dirty(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicy2Impl).Discard() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicy2Impl).Refresh() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicy2Impl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicy2Impl).get_IpAddressSource(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IWdsTransportServicePolicy2Impl).put_IpAddressSource(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicy2Impl).get_StartIpAddress(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicy2Impl).put_StartIpAddress(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicy2Impl).get_EndIpAddress(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicy2Impl).put_EndIpAddress(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicy2Impl).get_StartPort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWdsTransportServicePolicy2Impl).put_StartPort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicy2Impl).get_EndPort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWdsTransportServicePolicy2Impl).put_EndPort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicy2Impl).get_NetworkProfile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWdsTransportServicePolicy2Impl).put_NetworkProfile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicy2Impl).get_UdpPortPolicy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWdsTransportServicePolicy2Impl).put_UdpPortPolicy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicy2Impl).get_TftpMaximumBlockSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWdsTransportServicePolicy2Impl).put_TftpMaximumBlockSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportServicePolicy2Impl).get_EnableTftpVariableWindowExtension(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWdsTransportServicePolicy2Impl).put_EnableTftpVariableWindowExtension(a0) } },
            ))
        }
    }
}

private fun abiIWdsTransportSession_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportSession_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportSession_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportSession_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportSession_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportSession_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportSession_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportSession_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWdsTransportSession(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Content(ppWdsTransportContent: CPointer<*>?): Int = checkHresult(abiIWdsTransportSession_7(ptr, ppWdsTransportContent))
    fun get_Content(ppWdsTransportContent: CValuesRef<*>?): Int = memScoped { get_Content(ppWdsTransportContent?.getPointer(this)) }
    fun get_Id(pulId: CPointer<*>?): Int = checkHresult(abiIWdsTransportSession_8(ptr, pulId))
    fun get_Id(pulId: CValuesRef<*>?): Int = memScoped { get_Id(pulId?.getPointer(this)) }
    fun get_NetworkInterfaceName(pbszNetworkInterfaceName: CPointer<*>?): Int = checkHresult(abiIWdsTransportSession_9(ptr, pbszNetworkInterfaceName))
    fun get_NetworkInterfaceName(pbszNetworkInterfaceName: CValuesRef<*>?): Int = memScoped { get_NetworkInterfaceName(pbszNetworkInterfaceName?.getPointer(this)) }
    fun get_NetworkInterfaceAddress(pbszNetworkInterfaceAddress: CPointer<*>?): Int = checkHresult(abiIWdsTransportSession_10(ptr, pbszNetworkInterfaceAddress))
    fun get_NetworkInterfaceAddress(pbszNetworkInterfaceAddress: CValuesRef<*>?): Int = memScoped { get_NetworkInterfaceAddress(pbszNetworkInterfaceAddress?.getPointer(this)) }
    fun get_TransferRate(pulTransferRate: CPointer<*>?): Int = checkHresult(abiIWdsTransportSession_11(ptr, pulTransferRate))
    fun get_TransferRate(pulTransferRate: CValuesRef<*>?): Int = memScoped { get_TransferRate(pulTransferRate?.getPointer(this)) }
    fun get_MasterClientId(pulMasterClientId: CPointer<*>?): Int = checkHresult(abiIWdsTransportSession_12(ptr, pulMasterClientId))
    fun get_MasterClientId(pulMasterClientId: CValuesRef<*>?): Int = memScoped { get_MasterClientId(pulMasterClientId?.getPointer(this)) }
    fun RetrieveClients(ppWdsTransportClients: CPointer<*>?): Int = checkHresult(abiIWdsTransportSession_13(ptr, ppWdsTransportClients))
    fun RetrieveClients(ppWdsTransportClients: CValuesRef<*>?): Int = memScoped { RetrieveClients(ppWdsTransportClients?.getPointer(this)) }
    fun Terminate(): Int = checkHresult(abiIWdsTransportSession_14(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4efea88u, 0x65b1u, 0x4f30u, 0xa4b92793987796fbuL)
    }
}

interface IWdsTransportSessionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Content(ppWdsTransportContent: COpaquePointer?): Int
    fun get_Id(pulId: COpaquePointer?): Int
    fun get_NetworkInterfaceName(pbszNetworkInterfaceName: COpaquePointer?): Int
    fun get_NetworkInterfaceAddress(pbszNetworkInterfaceAddress: COpaquePointer?): Int
    fun get_TransferRate(pulTransferRate: COpaquePointer?): Int
    fun get_MasterClientId(pulMasterClientId: COpaquePointer?): Int
    fun RetrieveClients(ppWdsTransportClients: COpaquePointer?): Int
    fun Terminate(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4efea88u, 0x65b1u, 0x4f30u, 0xa4b92793987796fbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf4efea88u, 0x65b1u, 0x4f30u, 0xa4b92793987796fbuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportSessionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWdsTransportSessionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWdsTransportSessionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWdsTransportSessionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportSessionImpl).get_Content(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportSessionImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportSessionImpl).get_NetworkInterfaceName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportSessionImpl).get_NetworkInterfaceAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportSessionImpl).get_TransferRate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportSessionImpl).get_MasterClientId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportSessionImpl).RetrieveClients(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWdsTransportSessionImpl).Terminate() } },
            ))
        }
    }
}

private fun abiIWdsTransportSetupManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportSetupManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportSetupManager_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportSetupManager_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIWdsTransportSetupManager_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWdsTransportSetupManager(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Version(pullVersion: CPointer<*>?): Int = checkHresult(abiIWdsTransportSetupManager_7(ptr, pullVersion))
    fun get_Version(pullVersion: CValuesRef<*>?): Int = memScoped { get_Version(pullVersion?.getPointer(this)) }
    fun get_InstalledFeatures(pulInstalledFeatures: CPointer<*>?): Int = checkHresult(abiIWdsTransportSetupManager_8(ptr, pulInstalledFeatures))
    fun get_InstalledFeatures(pulInstalledFeatures: CValuesRef<*>?): Int = memScoped { get_InstalledFeatures(pulInstalledFeatures?.getPointer(this)) }
    fun get_Protocols(pulProtocols: CPointer<*>?): Int = checkHresult(abiIWdsTransportSetupManager_9(ptr, pulProtocols))
    fun get_Protocols(pulProtocols: CValuesRef<*>?): Int = memScoped { get_Protocols(pulProtocols?.getPointer(this)) }
    fun RegisterContentProvider(bszName: CPointer<*>?, bszDescription: CPointer<*>?, bszFilePath: CPointer<*>?, bszInitializationRoutine: CPointer<*>?): Int = checkHresult(abiIWdsTransportSetupManager_10(ptr, bszName, bszDescription, bszFilePath, bszInitializationRoutine))
    fun RegisterContentProvider(bszName: CValuesRef<*>?, bszDescription: CValuesRef<*>?, bszFilePath: CValuesRef<*>?, bszInitializationRoutine: CValuesRef<*>?): Int = memScoped { RegisterContentProvider(bszName?.getPointer(this), bszDescription?.getPointer(this), bszFilePath?.getPointer(this), bszInitializationRoutine?.getPointer(this)) }
    fun DeregisterContentProvider(bszName: CPointer<*>?): Int = checkHresult(abiIWdsTransportSetupManager_11(ptr, bszName))
    fun DeregisterContentProvider(bszName: CValuesRef<*>?): Int = memScoped { DeregisterContentProvider(bszName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf7238425u, 0xefa8u, 0x40a4u, 0xaef9c98d969c0b75uL)
    }
}

interface IWdsTransportSetupManagerImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Version(pullVersion: COpaquePointer?): Int
    fun get_InstalledFeatures(pulInstalledFeatures: COpaquePointer?): Int
    fun get_Protocols(pulProtocols: COpaquePointer?): Int
    fun RegisterContentProvider(bszName: COpaquePointer?, bszDescription: COpaquePointer?, bszFilePath: COpaquePointer?, bszInitializationRoutine: COpaquePointer?): Int
    fun DeregisterContentProvider(bszName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf7238425u, 0xefa8u, 0x40a4u, 0xaef9c98d969c0b75uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf7238425u, 0xefa8u, 0x40a4u, 0xaef9c98d969c0b75uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportSetupManagerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWdsTransportSetupManagerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWdsTransportSetupManagerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWdsTransportSetupManagerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportSetupManagerImpl).get_Version(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportSetupManagerImpl).get_InstalledFeatures(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportSetupManagerImpl).get_Protocols(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWdsTransportSetupManagerImpl).RegisterContentProvider(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportSetupManagerImpl).DeregisterContentProvider(a0) } },
            ))
        }
    }
}

private fun abiIWdsTransportSetupManager2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportSetupManager2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWdsTransportSetupManager2(ptr: COpaquePointer) : IWdsTransportSetupManager(ptr) {
    fun get_TftpCapabilities(pulTftpCapabilities: CPointer<*>?): Int = checkHresult(abiIWdsTransportSetupManager2_12(ptr, pulTftpCapabilities))
    fun get_TftpCapabilities(pulTftpCapabilities: CValuesRef<*>?): Int = memScoped { get_TftpCapabilities(pulTftpCapabilities?.getPointer(this)) }
    fun get_ContentProviders(ppProviderCollection: CPointer<*>?): Int = checkHresult(abiIWdsTransportSetupManager2_13(ptr, ppProviderCollection))
    fun get_ContentProviders(ppProviderCollection: CValuesRef<*>?): Int = memScoped { get_ContentProviders(ppProviderCollection?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2be79dau, 0x7e9eu, 0x4366u, 0x8b6e2aa9a91be47fuL)
    }
}

interface IWdsTransportSetupManager2Impl : IWdsTransportSetupManagerImpl {
    fun get_TftpCapabilities(pulTftpCapabilities: COpaquePointer?): Int
    fun get_ContentProviders(ppProviderCollection: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2be79dau, 0x7e9eu, 0x4366u, 0x8b6e2aa9a91be47fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2be79dau, 0x7e9eu, 0x4366u, 0x8b6e2aa9a91be47fuL), guidOf(0xf7238425u, 0xefa8u, 0x40a4u, 0xaef9c98d969c0b75uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportSetupManager2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWdsTransportSetupManager2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWdsTransportSetupManager2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWdsTransportSetupManager2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportSetupManager2Impl).get_Version(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportSetupManager2Impl).get_InstalledFeatures(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportSetupManager2Impl).get_Protocols(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWdsTransportSetupManager2Impl).RegisterContentProvider(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportSetupManager2Impl).DeregisterContentProvider(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportSetupManager2Impl).get_TftpCapabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportSetupManager2Impl).get_ContentProviders(a0) } },
            ))
        }
    }
}

private fun abiIWdsTransportTftpClient_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportTftpClient_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportTftpClient_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportTftpClient_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportTftpClient_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportTftpClient_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWdsTransportTftpClient_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWdsTransportTftpClient(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_FileName(pbszFileName: CPointer<*>?): Int = checkHresult(abiIWdsTransportTftpClient_7(ptr, pbszFileName))
    fun get_FileName(pbszFileName: CValuesRef<*>?): Int = memScoped { get_FileName(pbszFileName?.getPointer(this)) }
    fun get_IpAddress(pbszIpAddress: CPointer<*>?): Int = checkHresult(abiIWdsTransportTftpClient_8(ptr, pbszIpAddress))
    fun get_IpAddress(pbszIpAddress: CValuesRef<*>?): Int = memScoped { get_IpAddress(pbszIpAddress?.getPointer(this)) }
    fun get_Timeout(pulTimeout: CPointer<*>?): Int = checkHresult(abiIWdsTransportTftpClient_9(ptr, pulTimeout))
    fun get_Timeout(pulTimeout: CValuesRef<*>?): Int = memScoped { get_Timeout(pulTimeout?.getPointer(this)) }
    fun get_CurrentFileOffset(pul64CurrentOffset: CPointer<*>?): Int = checkHresult(abiIWdsTransportTftpClient_10(ptr, pul64CurrentOffset))
    fun get_CurrentFileOffset(pul64CurrentOffset: CValuesRef<*>?): Int = memScoped { get_CurrentFileOffset(pul64CurrentOffset?.getPointer(this)) }
    fun get_FileSize(pul64FileSize: CPointer<*>?): Int = checkHresult(abiIWdsTransportTftpClient_11(ptr, pul64FileSize))
    fun get_FileSize(pul64FileSize: CValuesRef<*>?): Int = memScoped { get_FileSize(pul64FileSize?.getPointer(this)) }
    fun get_BlockSize(pulBlockSize: CPointer<*>?): Int = checkHresult(abiIWdsTransportTftpClient_12(ptr, pulBlockSize))
    fun get_BlockSize(pulBlockSize: CValuesRef<*>?): Int = memScoped { get_BlockSize(pulBlockSize?.getPointer(this)) }
    fun get_WindowSize(pulWindowSize: CPointer<*>?): Int = checkHresult(abiIWdsTransportTftpClient_13(ptr, pulWindowSize))
    fun get_WindowSize(pulWindowSize: CValuesRef<*>?): Int = memScoped { get_WindowSize(pulWindowSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb022d3aeu, 0x884du, 0x4d85u, 0xb14653320e76ef62uL)
    }
}

interface IWdsTransportTftpClientImpl : windows.win32.system.com.IDispatchImpl {
    fun get_FileName(pbszFileName: COpaquePointer?): Int
    fun get_IpAddress(pbszIpAddress: COpaquePointer?): Int
    fun get_Timeout(pulTimeout: COpaquePointer?): Int
    fun get_CurrentFileOffset(pul64CurrentOffset: COpaquePointer?): Int
    fun get_FileSize(pul64FileSize: COpaquePointer?): Int
    fun get_BlockSize(pulBlockSize: COpaquePointer?): Int
    fun get_WindowSize(pulWindowSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb022d3aeu, 0x884du, 0x4d85u, 0xb14653320e76ef62uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb022d3aeu, 0x884du, 0x4d85u, 0xb14653320e76ef62uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportTftpClientImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWdsTransportTftpClientImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWdsTransportTftpClientImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWdsTransportTftpClientImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportTftpClientImpl).get_FileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportTftpClientImpl).get_IpAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportTftpClientImpl).get_Timeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportTftpClientImpl).get_CurrentFileOffset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportTftpClientImpl).get_FileSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportTftpClientImpl).get_BlockSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportTftpClientImpl).get_WindowSize(a0) } },
            ))
        }
    }
}

private fun abiIWdsTransportTftpManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWdsTransportTftpManager(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun RetrieveTftpClients(ppWdsTransportTftpClients: CPointer<*>?): Int = checkHresult(abiIWdsTransportTftpManager_7(ptr, ppWdsTransportTftpClients))
    fun RetrieveTftpClients(ppWdsTransportTftpClients: CValuesRef<*>?): Int = memScoped { RetrieveTftpClients(ppWdsTransportTftpClients?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1327a7c8u, 0xae8au, 0x4fb3u, 0x8150136227c37e9auL)
    }
}

interface IWdsTransportTftpManagerImpl : windows.win32.system.com.IDispatchImpl {
    fun RetrieveTftpClients(ppWdsTransportTftpClients: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1327a7c8u, 0xae8au, 0x4fb3u, 0x8150136227c37e9auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1327a7c8u, 0xae8au, 0x4fb3u, 0x8150136227c37e9auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportTftpManagerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWdsTransportTftpManagerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWdsTransportTftpManagerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWdsTransportTftpManagerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWdsTransportTftpManagerImpl).RetrieveTftpClients(a0) } },
            ))
        }
    }
}

typealias PFN_WDS_CLI_CALLBACK_MESSAGE_ID = UInt

const val WDS_CLI_MSG_START: UInt = 0x0u

const val WDS_CLI_MSG_COMPLETE: UInt = 0x1u

const val WDS_CLI_MSG_PROGRESS: UInt = 0x2u

const val WDS_CLI_MSG_TEXT: UInt = 0x3u

class PXE_ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 4)

        val bAddress: CPointer<UByteVar> get() = arrayMemberAt(0L)
        var uIpAddress: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var uFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(4L)
    var uAddrLen: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var uPort: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
}

class PXE_DHCPV6_MESSAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(9, 1)

    var MessageType: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var TransactionIDByte1: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var TransactionIDByte2: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var TransactionIDByte3: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    val Options: CPointer<PXE_DHCPV6_OPTION> get() = arrayMemberAt(4L)
}

class PXE_DHCPV6_MESSAGE_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    var MessageType: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Message: CPointer<UByteVar> get() = arrayMemberAt(1L)
}

class PXE_DHCPV6_NESTED_RELAY_MESSAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pRelayMessage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var cbRelayMessage: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pInterfaceIdOption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cbInterfaceIdOption: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
}

class PXE_DHCPV6_OPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(5, 1)

    var OptionCode: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var DataLength: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val Data: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class PXE_DHCPV6_RELAY_MESSAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(39, 1)

    var MessageType: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var HopCount: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val LinkAddress: CPointer<UByteVar> get() = arrayMemberAt(2L)
    val PeerAddress: CPointer<UByteVar> get() = arrayMemberAt(18L)
    val Options: CPointer<PXE_DHCPV6_OPTION> get() = arrayMemberAt(34L)
}

class PXE_DHCP_MESSAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(243, 1)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 1)

        val bMagicCookie: CPointer<UByteVar> get() = arrayMemberAt(0L)
        var uMagicCookie: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var Operation: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var HardwareAddressType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var HardwareAddressLength: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var HopCount: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var TransactionID: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SecondsSinceBoot: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var ClientIpAddress: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var YourIpAddress: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var BootstrapServerAddress: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var RelayAgentIpAddress: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val HardwareAddress: CPointer<UByteVar> get() = arrayMemberAt(28L)
    val HostName: CPointer<UByteVar> get() = arrayMemberAt(44L)
    val BootFileName: CPointer<UByteVar> get() = arrayMemberAt(108L)
    val Anonymous: _Anonymous_e__Union get() = memberAt(236L)
    val Option: PXE_DHCP_OPTION get() = memberAt(240L)
}

class PXE_DHCP_OPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(3, 1)

    var OptionType: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var OptionLength: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val OptionValue: CPointer<UByteVar> get() = arrayMemberAt(2L)
}

class PXE_PROVIDER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var uSizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pwszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwszFilePath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var bIsCritical: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var uIndex: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

typealias TRANSPORTCLIENT_CALLBACK_ID = Int

const val WDS_TRANSPORTCLIENT_SESSION_START: Int = 0

const val WDS_TRANSPORTCLIENT_RECEIVE_CONTENTS: Int = 1

const val WDS_TRANSPORTCLIENT_SESSION_COMPLETE: Int = 2

const val WDS_TRANSPORTCLIENT_RECEIVE_METADATA: Int = 3

const val WDS_TRANSPORTCLIENT_SESSION_STARTEX: Int = 4

const val WDS_TRANSPORTCLIENT_SESSION_NEGOTIATE: Int = 5

const val WDS_TRANSPORTCLIENT_MAX_CALLBACKS: Int = 6

class TRANSPORTCLIENT_SESSION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ulStructureLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ullFileSize: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var ulBlockSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias TRANSPORTPROVIDER_CALLBACK_ID = Int

const val WDS_TRANSPORTPROVIDER_CREATE_INSTANCE: Int = 0

const val WDS_TRANSPORTPROVIDER_COMPARE_CONTENT: Int = 1

const val WDS_TRANSPORTPROVIDER_OPEN_CONTENT: Int = 2

const val WDS_TRANSPORTPROVIDER_USER_ACCESS_CHECK: Int = 3

const val WDS_TRANSPORTPROVIDER_GET_CONTENT_SIZE: Int = 4

const val WDS_TRANSPORTPROVIDER_READ_CONTENT: Int = 5

const val WDS_TRANSPORTPROVIDER_CLOSE_CONTENT: Int = 6

const val WDS_TRANSPORTPROVIDER_CLOSE_INSTANCE: Int = 7

const val WDS_TRANSPORTPROVIDER_SHUTDOWN: Int = 8

const val WDS_TRANSPORTPROVIDER_DUMP_STATE: Int = 9

const val WDS_TRANSPORTPROVIDER_REFRESH_SETTINGS: Int = 10

const val WDS_TRANSPORTPROVIDER_GET_CONTENT_METADATA: Int = 11

const val WDS_TRANSPORTPROVIDER_MAX_CALLBACKS: Int = 12

typealias WDSTRANSPORT_DIAGNOSTICS_COMPONENT_FLAGS = Int

const val WdsTptDiagnosticsComponentPxe: Int = 1

const val WdsTptDiagnosticsComponentTftp: Int = 2

const val WdsTptDiagnosticsComponentImageServer: Int = 4

const val WdsTptDiagnosticsComponentMulticast: Int = 8

typealias WDSTRANSPORT_DISCONNECT_TYPE = Int

const val WdsTptDisconnectUnknown: Int = 0

const val WdsTptDisconnectFallback: Int = 1

const val WdsTptDisconnectAbort: Int = 2

typealias WDSTRANSPORT_FEATURE_FLAGS = Int

const val WdsTptFeatureAdminPack: Int = 1

const val WdsTptFeatureTransportServer: Int = 2

const val WdsTptFeatureDeploymentServer: Int = 4

typealias WDSTRANSPORT_IP_ADDRESS_SOURCE_TYPE = Int

const val WdsTptIpAddressSourceUnknown: Int = 0

const val WdsTptIpAddressSourceDhcp: Int = 1

const val WdsTptIpAddressSourceRange: Int = 2

typealias WDSTRANSPORT_IP_ADDRESS_TYPE = Int

const val WdsTptIpAddressUnknown: Int = 0

const val WdsTptIpAddressIpv4: Int = 1

const val WdsTptIpAddressIpv6: Int = 2

typealias WDSTRANSPORT_NAMESPACE_TYPE = Int

const val WdsTptNamespaceTypeUnknown: Int = 0

const val WdsTptNamespaceTypeAutoCast: Int = 1

const val WdsTptNamespaceTypeScheduledCastManualStart: Int = 2

const val WdsTptNamespaceTypeScheduledCastAutoStart: Int = 3

typealias WDSTRANSPORT_NETWORK_PROFILE_TYPE = Int

const val WdsTptNetworkProfileUnknown: Int = 0

const val WdsTptNetworkProfileCustom: Int = 1

const val WdsTptNetworkProfile10Mbps: Int = 2

const val WdsTptNetworkProfile100Mbps: Int = 3

const val WdsTptNetworkProfile1Gbps: Int = 4

typealias WDSTRANSPORT_PROTOCOL_FLAGS = Int

const val WdsTptProtocolUnicast: Int = 1

const val WdsTptProtocolMulticast: Int = 2

typealias WDSTRANSPORT_SERVICE_NOTIFICATION = Int

const val WdsTptServiceNotifyUnknown: Int = 0

const val WdsTptServiceNotifyReadSettings: Int = 1

typealias WDSTRANSPORT_SLOW_CLIENT_HANDLING_TYPE = Int

const val WdsTptSlowClientHandlingUnknown: Int = 0

const val WdsTptSlowClientHandlingNone: Int = 1

const val WdsTptSlowClientHandlingAutoDisconnect: Int = 2

const val WdsTptSlowClientHandlingMultistream: Int = 3

typealias WDSTRANSPORT_TFTP_CAPABILITY = Int

const val WdsTptTftpCapMaximumBlockSize: Int = 1

const val WdsTptTftpCapVariableWindow: Int = 2

typealias WDSTRANSPORT_UDP_PORT_POLICY = Int

const val WdsTptUdpPortPolicyDynamic: Int = 0

const val WdsTptUdpPortPolicyFixed: Int = 1

class WDS_CLI_CRED(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pwszUserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pwszDomain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwszPassword: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias WDS_CLI_FIRMWARE_TYPE = Int

const val WDS_CLI_FIRMWARE_UNKNOWN: Int = 0

const val WDS_CLI_FIRMWARE_BIOS: Int = 1

const val WDS_CLI_FIRMWARE_EFI: Int = 2

typealias WDS_CLI_IMAGE_PARAM_TYPE = Int

const val WDS_CLI_IMAGE_PARAM_UNKNOWN: Int = 0

const val WDS_CLI_IMAGE_PARAM_SPARSE_FILE: Int = 1

const val WDS_CLI_IMAGE_PARAM_SUPPORTED_FIRMWARES: Int = 2

typealias WDS_CLI_IMAGE_TYPE = Int

const val WDS_CLI_IMAGE_TYPE_UNKNOWN: Int = 0

const val WDS_CLI_IMAGE_TYPE_WIM: Int = 1

const val WDS_CLI_IMAGE_TYPE_VHD: Int = 2

const val WDS_CLI_IMAGE_TYPE_VHDX: Int = 3

class WDS_TRANSPORTCLIENT_CALLBACKS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var SessionStart: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var SessionStartEx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ReceiveContents: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ReceiveMetadata: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var SessionComplete: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var SessionNegotiate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class WDS_TRANSPORTCLIENT_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var ulLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulApiVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulAuthLevel: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pwszServer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwszNamespace: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pwszObjectName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ulCacheSize: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var ulProtocol: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var pvProtocolData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var ulProtocolDataLength: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
}

typealias WDS_TRANSPORTCLIENT_REQUEST_AUTH_LEVEL = UInt

const val WDS_TRANSPORTCLIENT_AUTH: UInt = 0x1u

const val WDS_TRANSPORTCLIENT_NO_AUTH: UInt = 0x2u

class WDS_TRANSPORTPROVIDER_INIT_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ulLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulMcServerVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hRegistryKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hProvider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class WDS_TRANSPORTPROVIDER_SETTINGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var ulLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulProviderVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

val WdsTransportCacheable: CValue<GUID> get() = guidOf(0x70590b16u, 0xf146u, 0x46bdu, 0xbd9d4aaa90084bf5uL)

val WdsTransportClient: CValue<GUID> get() = guidOf(0x66d2c5e9u, 0xff6u, 0x49ecu, 0x9733dafb1e01df1cuL)

val WdsTransportCollection: CValue<GUID> get() = guidOf(0xc7f18b09u, 0x391eu, 0x436eu, 0xb10bc3ef46f2c34fuL)

val WdsTransportConfigurationManager: CValue<GUID> get() = guidOf(0x8743f674u, 0x904cu, 0x47cau, 0x851235fe98f6b0acuL)

val WdsTransportContent: CValue<GUID> get() = guidOf(0xa891fe7u, 0x4a3fu, 0x4c65u, 0xb6f21467619679eauL)

val WdsTransportContentProvider: CValue<GUID> get() = guidOf(0xe0be741fu, 0x5a75u, 0x4eb9u, 0x8a2d5e189b45f327uL)

val WdsTransportDiagnosticsPolicy: CValue<GUID> get() = guidOf(0xeb3333e1u, 0xa7adu, 0x46f5u, 0x80d66b740204e509uL)

val WdsTransportManager: CValue<GUID> get() = guidOf(0xf21523f6u, 0x837cu, 0x4a58u, 0xaf998a7e27f8ff59uL)

val WdsTransportMulticastSessionPolicy: CValue<GUID> get() = guidOf(0x3c6bc3f4u, 0x6418u, 0x472au, 0xb6f152d457195437uL)

val WdsTransportNamespace: CValue<GUID> get() = guidOf(0xd8385768u, 0x732u, 0x4ec1u, 0x95ea16da581908a1uL)

val WdsTransportNamespaceAutoCast: CValue<GUID> get() = guidOf(0xb091f5a8u, 0x6a99u, 0x478du, 0xb23b09e8fee04574uL)

val WdsTransportNamespaceManager: CValue<GUID> get() = guidOf(0xf08cdb63u, 0x85deu, 0x4a28u, 0xa1a95ca3e7efda73uL)

val WdsTransportNamespaceScheduledCast: CValue<GUID> get() = guidOf(0xbadc1897u, 0x7025u, 0x44ebu, 0x9108fb61c4055792uL)

val WdsTransportNamespaceScheduledCastAutoStart: CValue<GUID> get() = guidOf(0xa1107052u, 0x122cu, 0x4b81u, 0x9b7c386e6855383fuL)

val WdsTransportNamespaceScheduledCastManualStart: CValue<GUID> get() = guidOf(0xd3e1a2aau, 0xcaacu, 0x460eu, 0xb98a47f9f318a1fauL)

val WdsTransportServer: CValue<GUID> get() = guidOf(0xea19b643u, 0x4adfu, 0x4413u, 0x942c14f379118760uL)

val WdsTransportServicePolicy: CValue<GUID> get() = guidOf(0x65aceadcu, 0x2f0bu, 0x4f43u, 0x9f4d811865d8ceaduL)

val WdsTransportSession: CValue<GUID> get() = guidOf(0x749ac4e0u, 0x67bcu, 0x4743u, 0xbfe5cacb1f26f57fuL)

val WdsTransportSetupManager: CValue<GUID> get() = guidOf(0xc7beeaadu, 0x9f04u, 0x4923u, 0x9f0cfbf52bc7590fuL)

val WdsTransportTftpClient: CValue<GUID> get() = guidOf(0x50343925u, 0x7c5cu, 0x4c8cu, 0x96c4ad9fa5005fbauL)

val WdsTransportTftpManager: CValue<GUID> get() = guidOf(0xc8e9dca2u, 0x3241u, 0x4e4du, 0xb806bc74019dfedauL)

