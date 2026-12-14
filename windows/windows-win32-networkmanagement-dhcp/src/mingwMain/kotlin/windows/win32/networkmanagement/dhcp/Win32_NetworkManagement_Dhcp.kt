@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.networkmanagement.dhcp

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(210)

const val OPTION_PAD: UInt = 0x0u

const val OPTION_SUBNET_MASK: UInt = 0x1u

const val OPTION_TIME_OFFSET: UInt = 0x2u

const val OPTION_ROUTER_ADDRESS: UInt = 0x3u

const val OPTION_TIME_SERVERS: UInt = 0x4u

const val OPTION_IEN116_NAME_SERVERS: UInt = 0x5u

const val OPTION_DOMAIN_NAME_SERVERS: UInt = 0x6u

const val OPTION_LOG_SERVERS: UInt = 0x7u

const val OPTION_COOKIE_SERVERS: UInt = 0x8u

const val OPTION_LPR_SERVERS: UInt = 0x9u

const val OPTION_IMPRESS_SERVERS: UInt = 0xau

const val OPTION_RLP_SERVERS: UInt = 0xbu

const val OPTION_HOST_NAME: UInt = 0xcu

const val OPTION_BOOT_FILE_SIZE: UInt = 0xdu

const val OPTION_MERIT_DUMP_FILE: UInt = 0xeu

const val OPTION_DOMAIN_NAME: UInt = 0xfu

const val OPTION_SWAP_SERVER: UInt = 0x10u

const val OPTION_ROOT_DISK: UInt = 0x11u

const val OPTION_EXTENSIONS_PATH: UInt = 0x12u

const val OPTION_BE_A_ROUTER: UInt = 0x13u

const val OPTION_NON_LOCAL_SOURCE_ROUTING: UInt = 0x14u

const val OPTION_POLICY_FILTER_FOR_NLSR: UInt = 0x15u

const val OPTION_MAX_REASSEMBLY_SIZE: UInt = 0x16u

const val OPTION_DEFAULT_TTL: UInt = 0x17u

const val OPTION_PMTU_AGING_TIMEOUT: UInt = 0x18u

const val OPTION_PMTU_PLATEAU_TABLE: UInt = 0x19u

const val OPTION_MTU: UInt = 0x1au

const val OPTION_ALL_SUBNETS_MTU: UInt = 0x1bu

const val OPTION_BROADCAST_ADDRESS: UInt = 0x1cu

const val OPTION_PERFORM_MASK_DISCOVERY: UInt = 0x1du

const val OPTION_BE_A_MASK_SUPPLIER: UInt = 0x1eu

const val OPTION_PERFORM_ROUTER_DISCOVERY: UInt = 0x1fu

const val OPTION_ROUTER_SOLICITATION_ADDR: UInt = 0x20u

const val OPTION_STATIC_ROUTES: UInt = 0x21u

const val OPTION_TRAILERS: UInt = 0x22u

const val OPTION_ARP_CACHE_TIMEOUT: UInt = 0x23u

const val OPTION_ETHERNET_ENCAPSULATION: UInt = 0x24u

const val OPTION_TTL: UInt = 0x25u

const val OPTION_KEEP_ALIVE_INTERVAL: UInt = 0x26u

const val OPTION_KEEP_ALIVE_DATA_SIZE: UInt = 0x27u

const val OPTION_NETWORK_INFO_SERVICE_DOM: UInt = 0x28u

const val OPTION_NETWORK_INFO_SERVERS: UInt = 0x29u

const val OPTION_NETWORK_TIME_SERVERS: UInt = 0x2au

const val OPTION_VENDOR_SPEC_INFO: UInt = 0x2bu

const val OPTION_NETBIOS_NAME_SERVER: UInt = 0x2cu

const val OPTION_NETBIOS_DATAGRAM_SERVER: UInt = 0x2du

const val OPTION_NETBIOS_NODE_TYPE: UInt = 0x2eu

const val OPTION_NETBIOS_SCOPE_OPTION: UInt = 0x2fu

const val OPTION_XWINDOW_FONT_SERVER: UInt = 0x30u

const val OPTION_XWINDOW_DISPLAY_MANAGER: UInt = 0x31u

const val OPTION_REQUESTED_ADDRESS: UInt = 0x32u

const val OPTION_LEASE_TIME: UInt = 0x33u

const val OPTION_OK_TO_OVERLAY: UInt = 0x34u

const val OPTION_MESSAGE_TYPE: UInt = 0x35u

const val OPTION_SERVER_IDENTIFIER: UInt = 0x36u

const val OPTION_PARAMETER_REQUEST_LIST: UInt = 0x37u

const val OPTION_MESSAGE: UInt = 0x38u

const val OPTION_MESSAGE_LENGTH: UInt = 0x39u

const val OPTION_RENEWAL_TIME: UInt = 0x3au

const val OPTION_REBIND_TIME: UInt = 0x3bu

const val OPTION_CLIENT_CLASS_INFO: UInt = 0x3cu

const val OPTION_CLIENT_ID: UInt = 0x3du

const val OPTION_TFTP_SERVER_NAME: UInt = 0x42u

const val OPTION_BOOTFILE_NAME: UInt = 0x43u

const val OPTION_IPV6_ONLY_PREFERRED: UInt = 0x6cu

const val OPTION_CAPTIVE_PORTAL: UInt = 0x72u

const val OPTION_DNR: UInt = 0xa2u

const val OPTION_MSFT_IE_PROXY: UInt = 0xfcu

const val OPTION_END: UInt = 0xffu

const val DHCPCAPI_REQUEST_PERSISTENT: UInt = 0x1u

const val DHCPCAPI_REQUEST_SYNCHRONOUS: UInt = 0x2u

const val DHCPCAPI_REQUEST_ASYNCHRONOUS: UInt = 0x4u

const val DHCPCAPI_REQUEST_CANCEL: UInt = 0x8u

const val DHCPCAPI_REQUEST_MASK: UInt = 0xfu

const val DHCPCAPI_REGISTER_HANDLE_EVENT: UInt = 0x1u

const val DHCPCAPI_DEREGISTER_HANDLE_EVENT: UInt = 0x1u

const val ERROR_DHCP_REGISTRY_INIT_FAILED: UInt = 0x4e20u

const val ERROR_DHCP_DATABASE_INIT_FAILED: UInt = 0x4e21u

const val ERROR_DHCP_RPC_INIT_FAILED: UInt = 0x4e22u

const val ERROR_DHCP_NETWORK_INIT_FAILED: UInt = 0x4e23u

const val ERROR_DHCP_SUBNET_EXITS: UInt = 0x4e24u

const val ERROR_DHCP_SUBNET_NOT_PRESENT: UInt = 0x4e25u

const val ERROR_DHCP_PRIMARY_NOT_FOUND: UInt = 0x4e26u

const val ERROR_DHCP_ELEMENT_CANT_REMOVE: UInt = 0x4e27u

const val ERROR_DHCP_OPTION_EXITS: UInt = 0x4e29u

const val ERROR_DHCP_OPTION_NOT_PRESENT: UInt = 0x4e2au

const val ERROR_DHCP_ADDRESS_NOT_AVAILABLE: UInt = 0x4e2bu

const val ERROR_DHCP_RANGE_FULL: UInt = 0x4e2cu

const val ERROR_DHCP_JET_ERROR: UInt = 0x4e2du

const val ERROR_DHCP_CLIENT_EXISTS: UInt = 0x4e2eu

const val ERROR_DHCP_INVALID_DHCP_MESSAGE: UInt = 0x4e2fu

const val ERROR_DHCP_INVALID_DHCP_CLIENT: UInt = 0x4e30u

const val ERROR_DHCP_SERVICE_PAUSED: UInt = 0x4e31u

const val ERROR_DHCP_NOT_RESERVED_CLIENT: UInt = 0x4e32u

const val ERROR_DHCP_RESERVED_CLIENT: UInt = 0x4e33u

const val ERROR_DHCP_RANGE_TOO_SMALL: UInt = 0x4e34u

const val ERROR_DHCP_IPRANGE_EXITS: UInt = 0x4e35u

const val ERROR_DHCP_RESERVEDIP_EXITS: UInt = 0x4e36u

const val ERROR_DHCP_INVALID_RANGE: UInt = 0x4e37u

const val ERROR_DHCP_RANGE_EXTENDED: UInt = 0x4e38u

const val ERROR_EXTEND_TOO_SMALL: UInt = 0x4e39u

const val WARNING_EXTENDED_LESS: Int = 20026

const val ERROR_DHCP_JET_CONV_REQUIRED: UInt = 0x4e3bu

const val ERROR_SERVER_INVALID_BOOT_FILE_TABLE: UInt = 0x4e3cu

const val ERROR_SERVER_UNKNOWN_BOOT_FILE_NAME: UInt = 0x4e3du

const val ERROR_DHCP_SUPER_SCOPE_NAME_TOO_LONG: UInt = 0x4e3eu

const val ERROR_DHCP_IP_ADDRESS_IN_USE: UInt = 0x4e40u

const val ERROR_DHCP_LOG_FILE_PATH_TOO_LONG: UInt = 0x4e41u

const val ERROR_DHCP_UNSUPPORTED_CLIENT: UInt = 0x4e42u

const val ERROR_DHCP_JET97_CONV_REQUIRED: UInt = 0x4e44u

const val ERROR_DHCP_ROGUE_INIT_FAILED: UInt = 0x4e45u

const val ERROR_DHCP_ROGUE_SAMSHUTDOWN: UInt = 0x4e46u

const val ERROR_DHCP_ROGUE_NOT_AUTHORIZED: UInt = 0x4e47u

const val ERROR_DHCP_ROGUE_DS_UNREACHABLE: UInt = 0x4e48u

const val ERROR_DHCP_ROGUE_DS_CONFLICT: UInt = 0x4e49u

const val ERROR_DHCP_ROGUE_NOT_OUR_ENTERPRISE: UInt = 0x4e4au

const val ERROR_DHCP_ROGUE_STANDALONE_IN_DS: UInt = 0x4e4bu

const val ERROR_DHCP_CLASS_NOT_FOUND: UInt = 0x4e4cu

const val ERROR_DHCP_CLASS_ALREADY_EXISTS: UInt = 0x4e4du

const val ERROR_DHCP_SCOPE_NAME_TOO_LONG: UInt = 0x4e4eu

const val ERROR_DHCP_DEFAULT_SCOPE_EXITS: UInt = 0x4e4fu

const val ERROR_DHCP_CANT_CHANGE_ATTRIBUTE: UInt = 0x4e50u

const val ERROR_DHCP_IPRANGE_CONV_ILLEGAL: UInt = 0x4e51u

const val ERROR_DHCP_NETWORK_CHANGED: UInt = 0x4e52u

const val ERROR_DHCP_CANNOT_MODIFY_BINDINGS: UInt = 0x4e53u

const val ERROR_DHCP_SUBNET_EXISTS: UInt = 0x4e54u

const val ERROR_DHCP_MSCOPE_EXISTS: UInt = 0x4e55u

const val ERROR_MSCOPE_RANGE_TOO_SMALL: UInt = 0x4e56u

const val ERROR_DHCP_EXEMPTION_EXISTS: UInt = 0x4e57u

const val ERROR_DHCP_EXEMPTION_NOT_PRESENT: UInt = 0x4e58u

const val ERROR_DHCP_INVALID_PARAMETER_OPTION32: UInt = 0x4e59u

const val ERROR_DDS_NO_DS_AVAILABLE: UInt = 0x4e66u

const val ERROR_DDS_NO_DHCP_ROOT: UInt = 0x4e67u

const val ERROR_DDS_UNEXPECTED_ERROR: UInt = 0x4e68u

const val ERROR_DDS_TOO_MANY_ERRORS: UInt = 0x4e69u

const val ERROR_DDS_DHCP_SERVER_NOT_FOUND: UInt = 0x4e6au

const val ERROR_DDS_OPTION_ALREADY_EXISTS: UInt = 0x4e6bu

const val ERROR_DDS_OPTION_DOES_NOT_EXIST: UInt = 0x4e6cu

const val ERROR_DDS_CLASS_EXISTS: UInt = 0x4e6du

const val ERROR_DDS_CLASS_DOES_NOT_EXIST: UInt = 0x4e6eu

const val ERROR_DDS_SERVER_ALREADY_EXISTS: UInt = 0x4e6fu

const val ERROR_DDS_SERVER_DOES_NOT_EXIST: UInt = 0x4e70u

const val ERROR_DDS_SERVER_ADDRESS_MISMATCH: UInt = 0x4e71u

const val ERROR_DDS_SUBNET_EXISTS: UInt = 0x4e72u

const val ERROR_DDS_SUBNET_HAS_DIFF_SSCOPE: UInt = 0x4e73u

const val ERROR_DDS_SUBNET_NOT_PRESENT: UInt = 0x4e74u

const val ERROR_DDS_RESERVATION_NOT_PRESENT: UInt = 0x4e75u

const val ERROR_DDS_RESERVATION_CONFLICT: UInt = 0x4e76u

const val ERROR_DDS_POSSIBLE_RANGE_CONFLICT: UInt = 0x4e77u

const val ERROR_DDS_RANGE_DOES_NOT_EXIST: UInt = 0x4e78u

const val ERROR_DHCP_DELETE_BUILTIN_CLASS: UInt = 0x4e79u

const val ERROR_DHCP_INVALID_SUBNET_PREFIX: UInt = 0x4e7bu

const val ERROR_DHCP_INVALID_DELAY: UInt = 0x4e7cu

const val ERROR_DHCP_LINKLAYER_ADDRESS_EXISTS: UInt = 0x4e7du

const val ERROR_DHCP_LINKLAYER_ADDRESS_RESERVATION_EXISTS: UInt = 0x4e7eu

const val ERROR_DHCP_LINKLAYER_ADDRESS_DOES_NOT_EXIST: UInt = 0x4e7fu

const val ERROR_DHCP_HARDWARE_ADDRESS_TYPE_ALREADY_EXEMPT: UInt = 0x4e85u

const val ERROR_DHCP_UNDEFINED_HARDWARE_ADDRESS_TYPE: UInt = 0x4e86u

const val ERROR_DHCP_OPTION_TYPE_MISMATCH: UInt = 0x4e87u

const val ERROR_DHCP_POLICY_BAD_PARENT_EXPR: UInt = 0x4e88u

const val ERROR_DHCP_POLICY_EXISTS: UInt = 0x4e89u

const val ERROR_DHCP_POLICY_RANGE_EXISTS: UInt = 0x4e8au

const val ERROR_DHCP_POLICY_RANGE_BAD: UInt = 0x4e8bu

const val ERROR_DHCP_RANGE_INVALID_IN_SERVER_POLICY: UInt = 0x4e8cu

const val ERROR_DHCP_INVALID_POLICY_EXPRESSION: UInt = 0x4e8du

const val ERROR_DHCP_INVALID_PROCESSING_ORDER: UInt = 0x4e8eu

const val ERROR_DHCP_POLICY_NOT_FOUND: UInt = 0x4e8fu

const val ERROR_SCOPE_RANGE_POLICY_RANGE_CONFLICT: UInt = 0x4e90u

const val ERROR_DHCP_FO_SCOPE_ALREADY_IN_RELATIONSHIP: UInt = 0x4e91u

const val ERROR_DHCP_FO_RELATIONSHIP_EXISTS: UInt = 0x4e92u

const val ERROR_DHCP_FO_RELATIONSHIP_DOES_NOT_EXIST: UInt = 0x4e93u

const val ERROR_DHCP_FO_SCOPE_NOT_IN_RELATIONSHIP: UInt = 0x4e94u

const val ERROR_DHCP_FO_RELATION_IS_SECONDARY: UInt = 0x4e95u

const val ERROR_DHCP_FO_NOT_SUPPORTED: UInt = 0x4e96u

const val ERROR_DHCP_FO_TIME_OUT_OF_SYNC: UInt = 0x4e97u

const val ERROR_DHCP_FO_STATE_NOT_NORMAL: UInt = 0x4e98u

const val ERROR_DHCP_NO_ADMIN_PERMISSION: UInt = 0x4e99u

const val ERROR_DHCP_SERVER_NOT_REACHABLE: UInt = 0x4e9au

const val ERROR_DHCP_SERVER_NOT_RUNNING: UInt = 0x4e9bu

const val ERROR_DHCP_SERVER_NAME_NOT_RESOLVED: UInt = 0x4e9cu

const val ERROR_DHCP_FO_RELATIONSHIP_NAME_TOO_LONG: UInt = 0x4e9du

const val ERROR_DHCP_REACHED_END_OF_SELECTION: UInt = 0x4e9eu

const val ERROR_DHCP_FO_ADDSCOPE_LEASES_NOT_SYNCED: UInt = 0x4e9fu

const val ERROR_DHCP_FO_MAX_RELATIONSHIPS: UInt = 0x4ea0u

const val ERROR_DHCP_FO_IPRANGE_TYPE_CONV_ILLEGAL: UInt = 0x4ea1u

const val ERROR_DHCP_FO_MAX_ADD_SCOPES: UInt = 0x4ea2u

const val ERROR_DHCP_FO_BOOT_NOT_SUPPORTED: UInt = 0x4ea3u

const val ERROR_DHCP_FO_RANGE_PART_OF_REL: UInt = 0x4ea4u

const val ERROR_DHCP_FO_SCOPE_SYNC_IN_PROGRESS: UInt = 0x4ea5u

const val ERROR_DHCP_FO_FEATURE_NOT_SUPPORTED: UInt = 0x4ea6u

const val ERROR_DHCP_POLICY_FQDN_RANGE_UNSUPPORTED: UInt = 0x4ea7u

const val ERROR_DHCP_POLICY_FQDN_OPTION_UNSUPPORTED: UInt = 0x4ea8u

const val ERROR_DHCP_POLICY_EDIT_FQDN_UNSUPPORTED: UInt = 0x4ea9u

const val ERROR_DHCP_NAP_NOT_SUPPORTED: UInt = 0x4eaau

const val ERROR_LAST_DHCP_SERVER_ERROR: UInt = 0x4eabu

const val DHCP_SUBNET_INFO_VQ_FLAG_QUARANTINE: UInt = 0x1u

const val MAX_PATTERN_LENGTH: UInt = 0xffu

const val MAC_ADDRESS_LENGTH: UInt = 0x6u

const val HWTYPE_ETHERNET_10MB: UInt = 0x1u

const val FILTER_STATUS_NONE: UInt = 0x1u

const val FILTER_STATUS_FULL_MATCH_IN_ALLOW_LIST: UInt = 0x2u

const val FILTER_STATUS_FULL_MATCH_IN_DENY_LIST: UInt = 0x4u

const val FILTER_STATUS_WILDCARD_MATCH_IN_ALLOW_LIST: UInt = 0x8u

const val FILTER_STATUS_WILDCARD_MATCH_IN_DENY_LIST: UInt = 0x10u

const val Set_APIProtocolSupport: UInt = 0x1u

const val Set_DatabaseName: UInt = 0x2u

const val Set_DatabasePath: UInt = 0x4u

const val Set_BackupPath: UInt = 0x8u

const val Set_BackupInterval: UInt = 0x10u

const val Set_DatabaseLoggingFlag: UInt = 0x20u

const val Set_RestoreFlag: UInt = 0x40u

const val Set_DatabaseCleanupInterval: UInt = 0x80u

const val Set_DebugFlag: UInt = 0x100u

const val Set_PingRetries: UInt = 0x200u

const val Set_BootFileTable: UInt = 0x400u

const val Set_AuditLogState: UInt = 0x800u

const val Set_QuarantineON: UInt = 0x1000u

const val Set_QuarantineDefFail: UInt = 0x2000u

const val CLIENT_TYPE_UNSPECIFIED: UInt = 0x0u

const val CLIENT_TYPE_DHCP: UInt = 0x1u

const val CLIENT_TYPE_BOOTP: UInt = 0x2u

const val CLIENT_TYPE_RESERVATION_FLAG: UInt = 0x4u

const val CLIENT_TYPE_NONE: UInt = 0x64u

const val Set_UnicastFlag: UInt = 0x1u

const val Set_RapidCommitFlag: UInt = 0x2u

const val Set_PreferredLifetime: UInt = 0x4u

const val Set_ValidLifetime: UInt = 0x8u

const val Set_T1: UInt = 0x10u

const val Set_T2: UInt = 0x20u

const val Set_PreferredLifetimeIATA: UInt = 0x40u

const val Set_ValidLifetimeIATA: UInt = 0x80u

const val V5_ADDRESS_STATE_OFFERED: UInt = 0x0u

const val V5_ADDRESS_STATE_ACTIVE: UInt = 0x1u

const val V5_ADDRESS_STATE_DECLINED: UInt = 0x2u

const val V5_ADDRESS_STATE_DOOM: UInt = 0x3u

const val V5_ADDRESS_BIT_DELETED: UInt = 0x80u

const val V5_ADDRESS_BIT_UNREGISTERED: UInt = 0x40u

const val V5_ADDRESS_BIT_BOTH_REC: UInt = 0x20u

const val V5_ADDRESS_EX_BIT_DISABLE_PTR_RR: UInt = 0x1u

const val DNS_FLAG_ENABLED: UInt = 0x1u

const val DNS_FLAG_UPDATE_DOWNLEVEL: UInt = 0x2u

const val DNS_FLAG_CLEANUP_EXPIRED: UInt = 0x4u

const val DNS_FLAG_UPDATE_BOTH_ALWAYS: UInt = 0x10u

const val DNS_FLAG_UPDATE_DHCID: UInt = 0x20u

const val DNS_FLAG_DISABLE_PTR_UPDATE: UInt = 0x40u

const val DNS_FLAG_HAS_DNS_SUFFIX: UInt = 0x80u

const val DHCP_OPT_ENUM_IGNORE_VENDOR: UInt = 0x1u

const val DHCP_OPT_ENUM_USE_CLASSNAME: UInt = 0x2u

const val DHCP_FLAGS_DONT_ACCESS_DS: UInt = 0x1u

const val DHCP_FLAGS_DONT_DO_RPC: UInt = 0x2u

const val DHCP_FLAGS_OPTION_IS_VENDOR: UInt = 0x3u

const val DHCP_ATTRIB_BOOL_IS_ROGUE: UInt = 0x1u

const val DHCP_ATTRIB_BOOL_IS_DYNBOOTP: UInt = 0x2u

const val DHCP_ATTRIB_BOOL_IS_PART_OF_DSDC: UInt = 0x3u

const val DHCP_ATTRIB_BOOL_IS_BINDING_AWARE: UInt = 0x4u

const val DHCP_ATTRIB_BOOL_IS_ADMIN: UInt = 0x5u

const val DHCP_ATTRIB_ULONG_RESTORE_STATUS: UInt = 0x6u

const val DHCP_ATTRIB_TYPE_BOOL: UInt = 0x1u

const val DHCP_ATTRIB_TYPE_ULONG: UInt = 0x2u

const val DHCP_ENDPOINT_FLAG_CANT_MODIFY: UInt = 0x1u

const val QUARANTIN_OPTION_BASE: UInt = 0xa8d4u

const val QUARANTINE_SCOPE_QUARPROFILE_OPTION: UInt = 0xa8d5u

const val QUARANTINE_CONFIG_OPTION: UInt = 0xa8d6u

const val ADDRESS_TYPE_IANA: UInt = 0x0u

const val ADDRESS_TYPE_IATA: UInt = 0x1u

const val DHCP_MIN_DELAY: UInt = 0x0u

const val DHCP_MAX_DELAY: UInt = 0x3e8u

const val DHCP_FAILOVER_DELETE_SCOPES: UInt = 0x1u

const val DHCP_FAILOVER_MAX_NUM_ADD_SCOPES: UInt = 0x190u

const val DHCP_FAILOVER_MAX_NUM_REL: UInt = 0x1fu

const val MCLT: UInt = 0x1u

const val SAFEPERIOD: UInt = 0x2u

const val CHANGESTATE: UInt = 0x4u

const val PERCENTAGE: UInt = 0x8u

const val MODE: UInt = 0x10u

const val PREVSTATE: UInt = 0x20u

const val SHAREDSECRET: UInt = 0x40u

const val DHCP_CALLOUT_LIST_KEY: String = "System\\CurrentControlSet\\Services\\DHCPServer\\Parameters"

const val DHCP_CALLOUT_LIST_VALUE: String = "CalloutDlls"

const val DHCP_CALLOUT_ENTRY_POINT: String = "DhcpServerCalloutEntry"

const val DHCP_CONTROL_START: UInt = 0x1u

const val DHCP_CONTROL_STOP: UInt = 0x2u

const val DHCP_CONTROL_PAUSE: UInt = 0x3u

const val DHCP_CONTROL_CONTINUE: UInt = 0x4u

const val DHCP_DROP_DUPLICATE: UInt = 0x1u

const val DHCP_DROP_NOMEM: UInt = 0x2u

const val DHCP_DROP_INTERNAL_ERROR: UInt = 0x3u

const val DHCP_DROP_TIMEOUT: UInt = 0x4u

const val DHCP_DROP_UNAUTH: UInt = 0x5u

const val DHCP_DROP_PAUSED: UInt = 0x6u

const val DHCP_DROP_NO_SUBNETS: UInt = 0x7u

const val DHCP_DROP_INVALID: UInt = 0x8u

const val DHCP_DROP_WRONG_SERVER: UInt = 0x9u

const val DHCP_DROP_NOADDRESS: UInt = 0xau

const val DHCP_DROP_PROCESSED: UInt = 0xbu

const val DHCP_DROP_GEN_FAILURE: UInt = 0x100u

const val DHCP_SEND_PACKET: UInt = 0x10000000u

const val DHCP_PROB_CONFLICT: UInt = 0x20000001u

const val DHCP_PROB_DECLINE: UInt = 0x20000002u

const val DHCP_PROB_RELEASE: UInt = 0x20000003u

const val DHCP_PROB_NACKED: UInt = 0x20000004u

const val DHCP_GIVE_ADDRESS_NEW: UInt = 0x30000001u

const val DHCP_GIVE_ADDRESS_OLD: UInt = 0x30000002u

const val DHCP_CLIENT_BOOTP: UInt = 0x30000003u

const val DHCP_CLIENT_DHCP: UInt = 0x30000004u

const val DHCPV6_OPTION_CLIENTID: UInt = 0x1u

const val DHCPV6_OPTION_SERVERID: UInt = 0x2u

const val DHCPV6_OPTION_IA_NA: UInt = 0x3u

const val DHCPV6_OPTION_IA_TA: UInt = 0x4u

const val DHCPV6_OPTION_ORO: UInt = 0x6u

const val DHCPV6_OPTION_PREFERENCE: UInt = 0x7u

const val DHCPV6_OPTION_UNICAST: UInt = 0xcu

const val DHCPV6_OPTION_RAPID_COMMIT: UInt = 0xeu

const val DHCPV6_OPTION_USER_CLASS: UInt = 0xfu

const val DHCPV6_OPTION_VENDOR_CLASS: UInt = 0x10u

const val DHCPV6_OPTION_VENDOR_OPTS: UInt = 0x11u

const val DHCPV6_OPTION_RECONF_MSG: UInt = 0x13u

const val DHCPV6_OPTION_SIP_SERVERS_NAMES: UInt = 0x15u

const val DHCPV6_OPTION_SIP_SERVERS_ADDRS: UInt = 0x16u

const val DHCPV6_OPTION_DNS_SERVERS: UInt = 0x17u

const val DHCPV6_OPTION_DOMAIN_LIST: UInt = 0x18u

const val DHCPV6_OPTION_IA_PD: UInt = 0x19u

const val DHCPV6_OPTION_NIS_SERVERS: UInt = 0x1bu

const val DHCPV6_OPTION_NISP_SERVERS: UInt = 0x1cu

const val DHCPV6_OPTION_NIS_DOMAIN_NAME: UInt = 0x1du

const val DHCPV6_OPTION_NISP_DOMAIN_NAME: UInt = 0x1eu

const val DHCPV6_OPTION_CAPTIVE_PORTAL: UInt = 0x67u

const val DHCPV6_OPTION_DNR: UInt = 0x90u

fun Dhcpv6CApiInitialize(Version: CPointer<*>?): Unit = proc(procs, 0, "dhcpcsvc6.dll", "Dhcpv6CApiInitialize").toCPointer<CFunction<(Long) -> Unit>>()!!(address(Version))

fun Dhcpv6CApiInitialize(Version: CValuesRef<*>?): Unit = memScoped { Dhcpv6CApiInitialize(Version?.getPointer(this)) }

fun Dhcpv6CApiCleanup(): Unit = proc(procs, 1, "dhcpcsvc6.dll", "Dhcpv6CApiCleanup").toCPointer<CFunction<() -> Unit>>()!!()

fun Dhcpv6RequestParams(forceNewInform: Int, reserved: CPointer<*>?, adapterName: CPointer<*>?, classId: CPointer<*>?, recdParams: CValue<DHCPV6CAPI_PARAMS_ARRAY>, buffer: CPointer<*>?, pSize: CPointer<*>?): UInt = memScoped { proc(procs, 2, "dhcpcsvc6.dll", "Dhcpv6RequestParams").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(forceNewInform, address(reserved), address(adapterName), address(classId), byValue(recdParams.getPointer(this), sizeOf<DHCPV6CAPI_PARAMS_ARRAY>()), address(buffer), address(pSize)).toUInt() }

fun Dhcpv6RequestParams(forceNewInform: Int, reserved: CValuesRef<*>?, adapterName: CValuesRef<*>?, classId: CValuesRef<*>?, recdParams: CValue<DHCPV6CAPI_PARAMS_ARRAY>, buffer: CValuesRef<*>?, pSize: CValuesRef<*>?): UInt = memScoped { Dhcpv6RequestParams(forceNewInform, reserved?.getPointer(this), adapterName?.getPointer(this), classId?.getPointer(this), recdParams, buffer?.getPointer(this), pSize?.getPointer(this)) }

fun Dhcpv6RequestPrefix(adapterName: CPointer<*>?, pclassId: CPointer<*>?, prefixleaseInfo: CPointer<*>?, pdwTimeToWait: CPointer<*>?): UInt = proc(procs, 3, "dhcpcsvc6.dll", "Dhcpv6RequestPrefix").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(adapterName), address(pclassId), address(prefixleaseInfo), address(pdwTimeToWait)).toUInt()

fun Dhcpv6RequestPrefix(adapterName: CValuesRef<*>?, pclassId: CValuesRef<*>?, prefixleaseInfo: CValuesRef<*>?, pdwTimeToWait: CValuesRef<*>?): UInt = memScoped { Dhcpv6RequestPrefix(adapterName?.getPointer(this), pclassId?.getPointer(this), prefixleaseInfo?.getPointer(this), pdwTimeToWait?.getPointer(this)) }

fun Dhcpv6RenewPrefix(adapterName: CPointer<*>?, pclassId: CPointer<*>?, prefixleaseInfo: CPointer<*>?, pdwTimeToWait: CPointer<*>?, bValidatePrefix: UInt): UInt = proc(procs, 4, "dhcpcsvc6.dll", "Dhcpv6RenewPrefix").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(adapterName), address(pclassId), address(prefixleaseInfo), address(pdwTimeToWait), bValidatePrefix.toInt()).toUInt()

fun Dhcpv6RenewPrefix(adapterName: CValuesRef<*>?, pclassId: CValuesRef<*>?, prefixleaseInfo: CValuesRef<*>?, pdwTimeToWait: CValuesRef<*>?, bValidatePrefix: UInt): UInt = memScoped { Dhcpv6RenewPrefix(adapterName?.getPointer(this), pclassId?.getPointer(this), prefixleaseInfo?.getPointer(this), pdwTimeToWait?.getPointer(this), bValidatePrefix) }

fun Dhcpv6ReleasePrefix(adapterName: CPointer<*>?, classId: CPointer<*>?, leaseInfo: CPointer<*>?): UInt = proc(procs, 5, "dhcpcsvc6.dll", "Dhcpv6ReleasePrefix").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(adapterName), address(classId), address(leaseInfo)).toUInt()

fun Dhcpv6ReleasePrefix(adapterName: CValuesRef<*>?, classId: CValuesRef<*>?, leaseInfo: CValuesRef<*>?): UInt = memScoped { Dhcpv6ReleasePrefix(adapterName?.getPointer(this), classId?.getPointer(this), leaseInfo?.getPointer(this)) }

fun DhcpCApiInitialize(Version: CPointer<*>?): UInt = proc(procs, 6, "dhcpcsvc.dll", "DhcpCApiInitialize").toCPointer<CFunction<(Long) -> Int>>()!!(address(Version)).toUInt()

fun DhcpCApiInitialize(Version: CValuesRef<*>?): UInt = memScoped { DhcpCApiInitialize(Version?.getPointer(this)) }

fun DhcpCApiCleanup(): Unit = proc(procs, 7, "dhcpcsvc.dll", "DhcpCApiCleanup").toCPointer<CFunction<() -> Unit>>()!!()

fun DhcpRequestParams(Flags: UInt, Reserved: CPointer<*>?, AdapterName: CPointer<*>?, ClassId: CPointer<*>?, SendParams: CValue<DHCPCAPI_PARAMS_ARRAY>, RecdParams: CValue<DHCPCAPI_PARAMS_ARRAY>, Buffer: CPointer<*>?, pSize: CPointer<*>?, RequestIdStr: CPointer<*>?): UInt = memScoped { proc(procs, 8, "dhcpcsvc.dll", "DhcpRequestParams").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(Flags.toInt(), address(Reserved), address(AdapterName), address(ClassId), byValue(SendParams.getPointer(this), sizeOf<DHCPCAPI_PARAMS_ARRAY>()), byValue(RecdParams.getPointer(this), sizeOf<DHCPCAPI_PARAMS_ARRAY>()), address(Buffer), address(pSize), address(RequestIdStr)).toUInt() }

fun DhcpRequestParams(Flags: UInt, Reserved: CValuesRef<*>?, AdapterName: CValuesRef<*>?, ClassId: CValuesRef<*>?, SendParams: CValue<DHCPCAPI_PARAMS_ARRAY>, RecdParams: CValue<DHCPCAPI_PARAMS_ARRAY>, Buffer: CValuesRef<*>?, pSize: CValuesRef<*>?, RequestIdStr: CValuesRef<*>?): UInt = memScoped { DhcpRequestParams(Flags, Reserved?.getPointer(this), AdapterName?.getPointer(this), ClassId?.getPointer(this), SendParams, RecdParams, Buffer?.getPointer(this), pSize?.getPointer(this), RequestIdStr?.getPointer(this)) }

fun DhcpUndoRequestParams(Flags: UInt, Reserved: CPointer<*>?, AdapterName: CPointer<*>?, RequestIdStr: CPointer<*>?): UInt = proc(procs, 9, "dhcpcsvc.dll", "DhcpUndoRequestParams").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(Flags.toInt(), address(Reserved), address(AdapterName), address(RequestIdStr)).toUInt()

fun DhcpUndoRequestParams(Flags: UInt, Reserved: CValuesRef<*>?, AdapterName: CValuesRef<*>?, RequestIdStr: CValuesRef<*>?): UInt = memScoped { DhcpUndoRequestParams(Flags, Reserved?.getPointer(this), AdapterName?.getPointer(this), RequestIdStr?.getPointer(this)) }

fun DhcpRegisterParamChange(Flags: UInt, Reserved: CPointer<*>?, AdapterName: CPointer<*>?, ClassId: CPointer<*>?, Params: CValue<DHCPCAPI_PARAMS_ARRAY>, Handle: CPointer<*>?): UInt = memScoped { proc(procs, 10, "dhcpcsvc.dll", "DhcpRegisterParamChange").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long) -> Int>>()!!(Flags.toInt(), address(Reserved), address(AdapterName), address(ClassId), byValue(Params.getPointer(this), sizeOf<DHCPCAPI_PARAMS_ARRAY>()), address(Handle)).toUInt() }

fun DhcpRegisterParamChange(Flags: UInt, Reserved: CValuesRef<*>?, AdapterName: CValuesRef<*>?, ClassId: CValuesRef<*>?, Params: CValue<DHCPCAPI_PARAMS_ARRAY>, Handle: CValuesRef<*>?): UInt = memScoped { DhcpRegisterParamChange(Flags, Reserved?.getPointer(this), AdapterName?.getPointer(this), ClassId?.getPointer(this), Params, Handle?.getPointer(this)) }

fun DhcpDeRegisterParamChange(Flags: UInt, Reserved: CPointer<*>?, Event: CPointer<*>?): UInt = proc(procs, 11, "dhcpcsvc.dll", "DhcpDeRegisterParamChange").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(Flags.toInt(), address(Reserved), address(Event)).toUInt()

fun DhcpDeRegisterParamChange(Flags: UInt, Reserved: CValuesRef<*>?, Event: CValuesRef<*>?): UInt = memScoped { DhcpDeRegisterParamChange(Flags, Reserved?.getPointer(this), Event?.getPointer(this)) }

fun DhcpRemoveDNSRegistrations(): UInt = proc(procs, 12, "dhcpcsvc.dll", "DhcpRemoveDNSRegistrations").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun DhcpGetOriginalSubnetMask(sAdapterName: CPointer<*>?, dwSubnetMask: CPointer<*>?): UInt = proc(procs, 13, "dhcpcsvc.dll", "DhcpGetOriginalSubnetMask").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(sAdapterName), address(dwSubnetMask)).toUInt()

fun DhcpGetOriginalSubnetMask(sAdapterName: CValuesRef<*>?, dwSubnetMask: CValuesRef<*>?): UInt = memScoped { DhcpGetOriginalSubnetMask(sAdapterName?.getPointer(this), dwSubnetMask?.getPointer(this)) }

fun DhcpAddFilterV4(ServerIpAddress: CPointer<*>?, AddFilterInfo: CPointer<*>?, ForceFlag: Int): UInt = proc(procs, 14, "DHCPSAPI.dll", "DhcpAddFilterV4").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(ServerIpAddress), address(AddFilterInfo), ForceFlag).toUInt()

fun DhcpAddFilterV4(ServerIpAddress: CValuesRef<*>?, AddFilterInfo: CValuesRef<*>?, ForceFlag: Int): UInt = memScoped { DhcpAddFilterV4(ServerIpAddress?.getPointer(this), AddFilterInfo?.getPointer(this), ForceFlag) }

fun DhcpDeleteFilterV4(ServerIpAddress: CPointer<*>?, DeleteFilterInfo: CPointer<*>?): UInt = proc(procs, 15, "DHCPSAPI.dll", "DhcpDeleteFilterV4").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(DeleteFilterInfo)).toUInt()

fun DhcpDeleteFilterV4(ServerIpAddress: CValuesRef<*>?, DeleteFilterInfo: CValuesRef<*>?): UInt = memScoped { DhcpDeleteFilterV4(ServerIpAddress?.getPointer(this), DeleteFilterInfo?.getPointer(this)) }

fun DhcpSetFilterV4(ServerIpAddress: CPointer<*>?, GlobalFilterInfo: CPointer<*>?): UInt = proc(procs, 16, "DHCPSAPI.dll", "DhcpSetFilterV4").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(GlobalFilterInfo)).toUInt()

fun DhcpSetFilterV4(ServerIpAddress: CValuesRef<*>?, GlobalFilterInfo: CValuesRef<*>?): UInt = memScoped { DhcpSetFilterV4(ServerIpAddress?.getPointer(this), GlobalFilterInfo?.getPointer(this)) }

fun DhcpGetFilterV4(ServerIpAddress: CPointer<*>?, GlobalFilterInfo: CPointer<*>?): UInt = proc(procs, 17, "DHCPSAPI.dll", "DhcpGetFilterV4").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(GlobalFilterInfo)).toUInt()

fun DhcpGetFilterV4(ServerIpAddress: CValuesRef<*>?, GlobalFilterInfo: CValuesRef<*>?): UInt = memScoped { DhcpGetFilterV4(ServerIpAddress?.getPointer(this), GlobalFilterInfo?.getPointer(this)) }

fun DhcpEnumFilterV4(ServerIpAddress: CPointer<*>?, ResumeHandle: CPointer<*>?, PreferredMaximum: UInt, ListType: Int, EnumFilterInfo: CPointer<*>?, ElementsRead: CPointer<*>?, ElementsTotal: CPointer<*>?): UInt = proc(procs, 18, "DHCPSAPI.dll", "DhcpEnumFilterV4").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), address(ResumeHandle), PreferredMaximum.toInt(), ListType, address(EnumFilterInfo), address(ElementsRead), address(ElementsTotal)).toUInt()

fun DhcpEnumFilterV4(ServerIpAddress: CValuesRef<*>?, ResumeHandle: CValuesRef<*>?, PreferredMaximum: UInt, ListType: Int, EnumFilterInfo: CValuesRef<*>?, ElementsRead: CValuesRef<*>?, ElementsTotal: CValuesRef<*>?): UInt = memScoped { DhcpEnumFilterV4(ServerIpAddress?.getPointer(this), ResumeHandle?.getPointer(this), PreferredMaximum, ListType, EnumFilterInfo?.getPointer(this), ElementsRead?.getPointer(this), ElementsTotal?.getPointer(this)) }

fun DhcpCreateSubnet(ServerIpAddress: CPointer<*>?, SubnetAddress: UInt, SubnetInfo: CPointer<*>?): UInt = proc(procs, 19, "DHCPSAPI.dll", "DhcpCreateSubnet").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), SubnetAddress.toInt(), address(SubnetInfo)).toUInt()

fun DhcpCreateSubnet(ServerIpAddress: CValuesRef<*>?, SubnetAddress: UInt, SubnetInfo: CValuesRef<*>?): UInt = memScoped { DhcpCreateSubnet(ServerIpAddress?.getPointer(this), SubnetAddress, SubnetInfo?.getPointer(this)) }

fun DhcpSetSubnetInfo(ServerIpAddress: CPointer<*>?, SubnetAddress: UInt, SubnetInfo: CPointer<*>?): UInt = proc(procs, 20, "DHCPSAPI.dll", "DhcpSetSubnetInfo").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), SubnetAddress.toInt(), address(SubnetInfo)).toUInt()

fun DhcpSetSubnetInfo(ServerIpAddress: CValuesRef<*>?, SubnetAddress: UInt, SubnetInfo: CValuesRef<*>?): UInt = memScoped { DhcpSetSubnetInfo(ServerIpAddress?.getPointer(this), SubnetAddress, SubnetInfo?.getPointer(this)) }

fun DhcpGetSubnetInfo(ServerIpAddress: CPointer<*>?, SubnetAddress: UInt, SubnetInfo: CPointer<*>?): UInt = proc(procs, 21, "DHCPSAPI.dll", "DhcpGetSubnetInfo").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), SubnetAddress.toInt(), address(SubnetInfo)).toUInt()

fun DhcpGetSubnetInfo(ServerIpAddress: CValuesRef<*>?, SubnetAddress: UInt, SubnetInfo: CValuesRef<*>?): UInt = memScoped { DhcpGetSubnetInfo(ServerIpAddress?.getPointer(this), SubnetAddress, SubnetInfo?.getPointer(this)) }

fun DhcpEnumSubnets(ServerIpAddress: CPointer<*>?, ResumeHandle: CPointer<*>?, PreferredMaximum: UInt, EnumInfo: CPointer<*>?, ElementsRead: CPointer<*>?, ElementsTotal: CPointer<*>?): UInt = proc(procs, 22, "DHCPSAPI.dll", "DhcpEnumSubnets").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), address(ResumeHandle), PreferredMaximum.toInt(), address(EnumInfo), address(ElementsRead), address(ElementsTotal)).toUInt()

fun DhcpEnumSubnets(ServerIpAddress: CValuesRef<*>?, ResumeHandle: CValuesRef<*>?, PreferredMaximum: UInt, EnumInfo: CValuesRef<*>?, ElementsRead: CValuesRef<*>?, ElementsTotal: CValuesRef<*>?): UInt = memScoped { DhcpEnumSubnets(ServerIpAddress?.getPointer(this), ResumeHandle?.getPointer(this), PreferredMaximum, EnumInfo?.getPointer(this), ElementsRead?.getPointer(this), ElementsTotal?.getPointer(this)) }

fun DhcpAddSubnetElement(ServerIpAddress: CPointer<*>?, SubnetAddress: UInt, AddElementInfo: CPointer<*>?): UInt = proc(procs, 23, "DHCPSAPI.dll", "DhcpAddSubnetElement").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), SubnetAddress.toInt(), address(AddElementInfo)).toUInt()

fun DhcpAddSubnetElement(ServerIpAddress: CValuesRef<*>?, SubnetAddress: UInt, AddElementInfo: CValuesRef<*>?): UInt = memScoped { DhcpAddSubnetElement(ServerIpAddress?.getPointer(this), SubnetAddress, AddElementInfo?.getPointer(this)) }

fun DhcpEnumSubnetElements(ServerIpAddress: CPointer<*>?, SubnetAddress: UInt, EnumElementType: Int, ResumeHandle: CPointer<*>?, PreferredMaximum: UInt, EnumElementInfo: CPointer<*>?, ElementsRead: CPointer<*>?, ElementsTotal: CPointer<*>?): UInt = proc(procs, 24, "DHCPSAPI.dll", "DhcpEnumSubnetElements").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), SubnetAddress.toInt(), EnumElementType, address(ResumeHandle), PreferredMaximum.toInt(), address(EnumElementInfo), address(ElementsRead), address(ElementsTotal)).toUInt()

fun DhcpEnumSubnetElements(ServerIpAddress: CValuesRef<*>?, SubnetAddress: UInt, EnumElementType: Int, ResumeHandle: CValuesRef<*>?, PreferredMaximum: UInt, EnumElementInfo: CValuesRef<*>?, ElementsRead: CValuesRef<*>?, ElementsTotal: CValuesRef<*>?): UInt = memScoped { DhcpEnumSubnetElements(ServerIpAddress?.getPointer(this), SubnetAddress, EnumElementType, ResumeHandle?.getPointer(this), PreferredMaximum, EnumElementInfo?.getPointer(this), ElementsRead?.getPointer(this), ElementsTotal?.getPointer(this)) }

fun DhcpRemoveSubnetElement(ServerIpAddress: CPointer<*>?, SubnetAddress: UInt, RemoveElementInfo: CPointer<*>?, ForceFlag: Int): UInt = proc(procs, 25, "DHCPSAPI.dll", "DhcpRemoveSubnetElement").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(ServerIpAddress), SubnetAddress.toInt(), address(RemoveElementInfo), ForceFlag).toUInt()

fun DhcpRemoveSubnetElement(ServerIpAddress: CValuesRef<*>?, SubnetAddress: UInt, RemoveElementInfo: CValuesRef<*>?, ForceFlag: Int): UInt = memScoped { DhcpRemoveSubnetElement(ServerIpAddress?.getPointer(this), SubnetAddress, RemoveElementInfo?.getPointer(this), ForceFlag) }

fun DhcpDeleteSubnet(ServerIpAddress: CPointer<*>?, SubnetAddress: UInt, ForceFlag: Int): UInt = proc(procs, 26, "DHCPSAPI.dll", "DhcpDeleteSubnet").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(ServerIpAddress), SubnetAddress.toInt(), ForceFlag).toUInt()

fun DhcpDeleteSubnet(ServerIpAddress: CValuesRef<*>?, SubnetAddress: UInt, ForceFlag: Int): UInt = memScoped { DhcpDeleteSubnet(ServerIpAddress?.getPointer(this), SubnetAddress, ForceFlag) }

fun DhcpCreateOption(ServerIpAddress: CPointer<*>?, OptionID: UInt, OptionInfo: CPointer<*>?): UInt = proc(procs, 27, "DHCPSAPI.dll", "DhcpCreateOption").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), OptionID.toInt(), address(OptionInfo)).toUInt()

fun DhcpCreateOption(ServerIpAddress: CValuesRef<*>?, OptionID: UInt, OptionInfo: CValuesRef<*>?): UInt = memScoped { DhcpCreateOption(ServerIpAddress?.getPointer(this), OptionID, OptionInfo?.getPointer(this)) }

fun DhcpSetOptionInfo(ServerIpAddress: CPointer<*>?, OptionID: UInt, OptionInfo: CPointer<*>?): UInt = proc(procs, 28, "DHCPSAPI.dll", "DhcpSetOptionInfo").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), OptionID.toInt(), address(OptionInfo)).toUInt()

fun DhcpSetOptionInfo(ServerIpAddress: CValuesRef<*>?, OptionID: UInt, OptionInfo: CValuesRef<*>?): UInt = memScoped { DhcpSetOptionInfo(ServerIpAddress?.getPointer(this), OptionID, OptionInfo?.getPointer(this)) }

fun DhcpGetOptionInfo(ServerIpAddress: CPointer<*>?, OptionID: UInt, OptionInfo: CPointer<*>?): UInt = proc(procs, 29, "DHCPSAPI.dll", "DhcpGetOptionInfo").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), OptionID.toInt(), address(OptionInfo)).toUInt()

fun DhcpGetOptionInfo(ServerIpAddress: CValuesRef<*>?, OptionID: UInt, OptionInfo: CValuesRef<*>?): UInt = memScoped { DhcpGetOptionInfo(ServerIpAddress?.getPointer(this), OptionID, OptionInfo?.getPointer(this)) }

fun DhcpEnumOptions(ServerIpAddress: CPointer<*>?, ResumeHandle: CPointer<*>?, PreferredMaximum: UInt, Options: CPointer<*>?, OptionsRead: CPointer<*>?, OptionsTotal: CPointer<*>?): UInt = proc(procs, 30, "DHCPSAPI.dll", "DhcpEnumOptions").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), address(ResumeHandle), PreferredMaximum.toInt(), address(Options), address(OptionsRead), address(OptionsTotal)).toUInt()

fun DhcpEnumOptions(ServerIpAddress: CValuesRef<*>?, ResumeHandle: CValuesRef<*>?, PreferredMaximum: UInt, Options: CValuesRef<*>?, OptionsRead: CValuesRef<*>?, OptionsTotal: CValuesRef<*>?): UInt = memScoped { DhcpEnumOptions(ServerIpAddress?.getPointer(this), ResumeHandle?.getPointer(this), PreferredMaximum, Options?.getPointer(this), OptionsRead?.getPointer(this), OptionsTotal?.getPointer(this)) }

fun DhcpRemoveOption(ServerIpAddress: CPointer<*>?, OptionID: UInt): UInt = proc(procs, 31, "DHCPSAPI.dll", "DhcpRemoveOption").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(ServerIpAddress), OptionID.toInt()).toUInt()

fun DhcpRemoveOption(ServerIpAddress: CValuesRef<*>?, OptionID: UInt): UInt = memScoped { DhcpRemoveOption(ServerIpAddress?.getPointer(this), OptionID) }

fun DhcpSetOptionValue(ServerIpAddress: CPointer<*>?, OptionID: UInt, ScopeInfo: CPointer<*>?, OptionValue: CPointer<*>?): UInt = proc(procs, 32, "DHCPSAPI.dll", "DhcpSetOptionValue").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(ServerIpAddress), OptionID.toInt(), address(ScopeInfo), address(OptionValue)).toUInt()

fun DhcpSetOptionValue(ServerIpAddress: CValuesRef<*>?, OptionID: UInt, ScopeInfo: CValuesRef<*>?, OptionValue: CValuesRef<*>?): UInt = memScoped { DhcpSetOptionValue(ServerIpAddress?.getPointer(this), OptionID, ScopeInfo?.getPointer(this), OptionValue?.getPointer(this)) }

fun DhcpSetOptionValues(ServerIpAddress: CPointer<*>?, ScopeInfo: CPointer<*>?, OptionValues: CPointer<*>?): UInt = proc(procs, 33, "DHCPSAPI.dll", "DhcpSetOptionValues").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), address(ScopeInfo), address(OptionValues)).toUInt()

fun DhcpSetOptionValues(ServerIpAddress: CValuesRef<*>?, ScopeInfo: CValuesRef<*>?, OptionValues: CValuesRef<*>?): UInt = memScoped { DhcpSetOptionValues(ServerIpAddress?.getPointer(this), ScopeInfo?.getPointer(this), OptionValues?.getPointer(this)) }

fun DhcpGetOptionValue(ServerIpAddress: CPointer<*>?, OptionID: UInt, ScopeInfo: CPointer<*>?, OptionValue: CPointer<*>?): UInt = proc(procs, 34, "DHCPSAPI.dll", "DhcpGetOptionValue").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(ServerIpAddress), OptionID.toInt(), address(ScopeInfo), address(OptionValue)).toUInt()

fun DhcpGetOptionValue(ServerIpAddress: CValuesRef<*>?, OptionID: UInt, ScopeInfo: CValuesRef<*>?, OptionValue: CValuesRef<*>?): UInt = memScoped { DhcpGetOptionValue(ServerIpAddress?.getPointer(this), OptionID, ScopeInfo?.getPointer(this), OptionValue?.getPointer(this)) }

fun DhcpEnumOptionValues(ServerIpAddress: CPointer<*>?, ScopeInfo: CPointer<*>?, ResumeHandle: CPointer<*>?, PreferredMaximum: UInt, OptionValues: CPointer<*>?, OptionsRead: CPointer<*>?, OptionsTotal: CPointer<*>?): UInt = proc(procs, 35, "DHCPSAPI.dll", "DhcpEnumOptionValues").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), address(ScopeInfo), address(ResumeHandle), PreferredMaximum.toInt(), address(OptionValues), address(OptionsRead), address(OptionsTotal)).toUInt()

fun DhcpEnumOptionValues(ServerIpAddress: CValuesRef<*>?, ScopeInfo: CValuesRef<*>?, ResumeHandle: CValuesRef<*>?, PreferredMaximum: UInt, OptionValues: CValuesRef<*>?, OptionsRead: CValuesRef<*>?, OptionsTotal: CValuesRef<*>?): UInt = memScoped { DhcpEnumOptionValues(ServerIpAddress?.getPointer(this), ScopeInfo?.getPointer(this), ResumeHandle?.getPointer(this), PreferredMaximum, OptionValues?.getPointer(this), OptionsRead?.getPointer(this), OptionsTotal?.getPointer(this)) }

fun DhcpRemoveOptionValue(ServerIpAddress: CPointer<*>?, OptionID: UInt, ScopeInfo: CPointer<*>?): UInt = proc(procs, 36, "DHCPSAPI.dll", "DhcpRemoveOptionValue").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), OptionID.toInt(), address(ScopeInfo)).toUInt()

fun DhcpRemoveOptionValue(ServerIpAddress: CValuesRef<*>?, OptionID: UInt, ScopeInfo: CValuesRef<*>?): UInt = memScoped { DhcpRemoveOptionValue(ServerIpAddress?.getPointer(this), OptionID, ScopeInfo?.getPointer(this)) }

fun DhcpCreateClientInfoVQ(ServerIpAddress: CPointer<*>?, ClientInfo: CPointer<*>?): UInt = proc(procs, 37, "DHCPSAPI.dll", "DhcpCreateClientInfoVQ").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(ClientInfo)).toUInt()

fun DhcpCreateClientInfoVQ(ServerIpAddress: CValuesRef<*>?, ClientInfo: CValuesRef<*>?): UInt = memScoped { DhcpCreateClientInfoVQ(ServerIpAddress?.getPointer(this), ClientInfo?.getPointer(this)) }

fun DhcpSetClientInfoVQ(ServerIpAddress: CPointer<*>?, ClientInfo: CPointer<*>?): UInt = proc(procs, 38, "DHCPSAPI.dll", "DhcpSetClientInfoVQ").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(ClientInfo)).toUInt()

fun DhcpSetClientInfoVQ(ServerIpAddress: CValuesRef<*>?, ClientInfo: CValuesRef<*>?): UInt = memScoped { DhcpSetClientInfoVQ(ServerIpAddress?.getPointer(this), ClientInfo?.getPointer(this)) }

fun DhcpGetClientInfoVQ(ServerIpAddress: CPointer<*>?, SearchInfo: CPointer<*>?, ClientInfo: CPointer<*>?): UInt = proc(procs, 39, "DHCPSAPI.dll", "DhcpGetClientInfoVQ").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), address(SearchInfo), address(ClientInfo)).toUInt()

fun DhcpGetClientInfoVQ(ServerIpAddress: CValuesRef<*>?, SearchInfo: CValuesRef<*>?, ClientInfo: CValuesRef<*>?): UInt = memScoped { DhcpGetClientInfoVQ(ServerIpAddress?.getPointer(this), SearchInfo?.getPointer(this), ClientInfo?.getPointer(this)) }

fun DhcpEnumSubnetClientsVQ(ServerIpAddress: CPointer<*>?, SubnetAddress: UInt, ResumeHandle: CPointer<*>?, PreferredMaximum: UInt, ClientInfo: CPointer<*>?, ClientsRead: CPointer<*>?, ClientsTotal: CPointer<*>?): UInt = proc(procs, 40, "DHCPSAPI.dll", "DhcpEnumSubnetClientsVQ").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), SubnetAddress.toInt(), address(ResumeHandle), PreferredMaximum.toInt(), address(ClientInfo), address(ClientsRead), address(ClientsTotal)).toUInt()

fun DhcpEnumSubnetClientsVQ(ServerIpAddress: CValuesRef<*>?, SubnetAddress: UInt, ResumeHandle: CValuesRef<*>?, PreferredMaximum: UInt, ClientInfo: CValuesRef<*>?, ClientsRead: CValuesRef<*>?, ClientsTotal: CValuesRef<*>?): UInt = memScoped { DhcpEnumSubnetClientsVQ(ServerIpAddress?.getPointer(this), SubnetAddress, ResumeHandle?.getPointer(this), PreferredMaximum, ClientInfo?.getPointer(this), ClientsRead?.getPointer(this), ClientsTotal?.getPointer(this)) }

fun DhcpEnumSubnetClientsFilterStatusInfo(ServerIpAddress: CPointer<*>?, SubnetAddress: UInt, ResumeHandle: CPointer<*>?, PreferredMaximum: UInt, ClientInfo: CPointer<*>?, ClientsRead: CPointer<*>?, ClientsTotal: CPointer<*>?): UInt = proc(procs, 41, "DHCPSAPI.dll", "DhcpEnumSubnetClientsFilterStatusInfo").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), SubnetAddress.toInt(), address(ResumeHandle), PreferredMaximum.toInt(), address(ClientInfo), address(ClientsRead), address(ClientsTotal)).toUInt()

fun DhcpEnumSubnetClientsFilterStatusInfo(ServerIpAddress: CValuesRef<*>?, SubnetAddress: UInt, ResumeHandle: CValuesRef<*>?, PreferredMaximum: UInt, ClientInfo: CValuesRef<*>?, ClientsRead: CValuesRef<*>?, ClientsTotal: CValuesRef<*>?): UInt = memScoped { DhcpEnumSubnetClientsFilterStatusInfo(ServerIpAddress?.getPointer(this), SubnetAddress, ResumeHandle?.getPointer(this), PreferredMaximum, ClientInfo?.getPointer(this), ClientsRead?.getPointer(this), ClientsTotal?.getPointer(this)) }

fun DhcpCreateClientInfo(ServerIpAddress: CPointer<*>?, ClientInfo: CPointer<*>?): UInt = proc(procs, 42, "DHCPSAPI.dll", "DhcpCreateClientInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(ClientInfo)).toUInt()

fun DhcpCreateClientInfo(ServerIpAddress: CValuesRef<*>?, ClientInfo: CValuesRef<*>?): UInt = memScoped { DhcpCreateClientInfo(ServerIpAddress?.getPointer(this), ClientInfo?.getPointer(this)) }

fun DhcpSetClientInfo(ServerIpAddress: CPointer<*>?, ClientInfo: CPointer<*>?): UInt = proc(procs, 43, "DHCPSAPI.dll", "DhcpSetClientInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(ClientInfo)).toUInt()

fun DhcpSetClientInfo(ServerIpAddress: CValuesRef<*>?, ClientInfo: CValuesRef<*>?): UInt = memScoped { DhcpSetClientInfo(ServerIpAddress?.getPointer(this), ClientInfo?.getPointer(this)) }

fun DhcpGetClientInfo(ServerIpAddress: CPointer<*>?, SearchInfo: CPointer<*>?, ClientInfo: CPointer<*>?): UInt = proc(procs, 44, "DHCPSAPI.dll", "DhcpGetClientInfo").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), address(SearchInfo), address(ClientInfo)).toUInt()

fun DhcpGetClientInfo(ServerIpAddress: CValuesRef<*>?, SearchInfo: CValuesRef<*>?, ClientInfo: CValuesRef<*>?): UInt = memScoped { DhcpGetClientInfo(ServerIpAddress?.getPointer(this), SearchInfo?.getPointer(this), ClientInfo?.getPointer(this)) }

fun DhcpDeleteClientInfo(ServerIpAddress: CPointer<*>?, ClientInfo: CPointer<*>?): UInt = proc(procs, 45, "DHCPSAPI.dll", "DhcpDeleteClientInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(ClientInfo)).toUInt()

fun DhcpDeleteClientInfo(ServerIpAddress: CValuesRef<*>?, ClientInfo: CValuesRef<*>?): UInt = memScoped { DhcpDeleteClientInfo(ServerIpAddress?.getPointer(this), ClientInfo?.getPointer(this)) }

fun DhcpEnumSubnetClients(ServerIpAddress: CPointer<*>?, SubnetAddress: UInt, ResumeHandle: CPointer<*>?, PreferredMaximum: UInt, ClientInfo: CPointer<*>?, ClientsRead: CPointer<*>?, ClientsTotal: CPointer<*>?): UInt = proc(procs, 46, "DHCPSAPI.dll", "DhcpEnumSubnetClients").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), SubnetAddress.toInt(), address(ResumeHandle), PreferredMaximum.toInt(), address(ClientInfo), address(ClientsRead), address(ClientsTotal)).toUInt()

fun DhcpEnumSubnetClients(ServerIpAddress: CValuesRef<*>?, SubnetAddress: UInt, ResumeHandle: CValuesRef<*>?, PreferredMaximum: UInt, ClientInfo: CValuesRef<*>?, ClientsRead: CValuesRef<*>?, ClientsTotal: CValuesRef<*>?): UInt = memScoped { DhcpEnumSubnetClients(ServerIpAddress?.getPointer(this), SubnetAddress, ResumeHandle?.getPointer(this), PreferredMaximum, ClientInfo?.getPointer(this), ClientsRead?.getPointer(this), ClientsTotal?.getPointer(this)) }

fun DhcpGetClientOptions(ServerIpAddress: CPointer<*>?, ClientIpAddress: UInt, ClientSubnetMask: UInt, ClientOptions: CPointer<*>?): UInt = proc(procs, 47, "DHCPSAPI.dll", "DhcpGetClientOptions").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(ServerIpAddress), ClientIpAddress.toInt(), ClientSubnetMask.toInt(), address(ClientOptions)).toUInt()

fun DhcpGetClientOptions(ServerIpAddress: CValuesRef<*>?, ClientIpAddress: UInt, ClientSubnetMask: UInt, ClientOptions: CValuesRef<*>?): UInt = memScoped { DhcpGetClientOptions(ServerIpAddress?.getPointer(this), ClientIpAddress, ClientSubnetMask, ClientOptions?.getPointer(this)) }

fun DhcpGetMibInfo(ServerIpAddress: CPointer<*>?, MibInfo: CPointer<*>?): UInt = proc(procs, 48, "DHCPSAPI.dll", "DhcpGetMibInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(MibInfo)).toUInt()

fun DhcpGetMibInfo(ServerIpAddress: CValuesRef<*>?, MibInfo: CValuesRef<*>?): UInt = memScoped { DhcpGetMibInfo(ServerIpAddress?.getPointer(this), MibInfo?.getPointer(this)) }

fun DhcpServerSetConfig(ServerIpAddress: CPointer<*>?, FieldsToSet: UInt, ConfigInfo: CPointer<*>?): UInt = proc(procs, 49, "DHCPSAPI.dll", "DhcpServerSetConfig").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), FieldsToSet.toInt(), address(ConfigInfo)).toUInt()

fun DhcpServerSetConfig(ServerIpAddress: CValuesRef<*>?, FieldsToSet: UInt, ConfigInfo: CValuesRef<*>?): UInt = memScoped { DhcpServerSetConfig(ServerIpAddress?.getPointer(this), FieldsToSet, ConfigInfo?.getPointer(this)) }

fun DhcpServerGetConfig(ServerIpAddress: CPointer<*>?, ConfigInfo: CPointer<*>?): UInt = proc(procs, 50, "DHCPSAPI.dll", "DhcpServerGetConfig").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(ConfigInfo)).toUInt()

fun DhcpServerGetConfig(ServerIpAddress: CValuesRef<*>?, ConfigInfo: CValuesRef<*>?): UInt = memScoped { DhcpServerGetConfig(ServerIpAddress?.getPointer(this), ConfigInfo?.getPointer(this)) }

fun DhcpScanDatabase(ServerIpAddress: CPointer<*>?, SubnetAddress: UInt, FixFlag: UInt, ScanList: CPointer<*>?): UInt = proc(procs, 51, "DHCPSAPI.dll", "DhcpScanDatabase").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(ServerIpAddress), SubnetAddress.toInt(), FixFlag.toInt(), address(ScanList)).toUInt()

fun DhcpScanDatabase(ServerIpAddress: CValuesRef<*>?, SubnetAddress: UInt, FixFlag: UInt, ScanList: CValuesRef<*>?): UInt = memScoped { DhcpScanDatabase(ServerIpAddress?.getPointer(this), SubnetAddress, FixFlag, ScanList?.getPointer(this)) }

fun DhcpRpcFreeMemory(BufferPointer: CPointer<*>?): Unit = proc(procs, 52, "DHCPSAPI.dll", "DhcpRpcFreeMemory").toCPointer<CFunction<(Long) -> Unit>>()!!(address(BufferPointer))

fun DhcpRpcFreeMemory(BufferPointer: CValuesRef<*>?): Unit = memScoped { DhcpRpcFreeMemory(BufferPointer?.getPointer(this)) }

fun DhcpGetVersion(ServerIpAddress: CPointer<*>?, MajorVersion: CPointer<*>?, MinorVersion: CPointer<*>?): UInt = proc(procs, 53, "DHCPSAPI.dll", "DhcpGetVersion").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), address(MajorVersion), address(MinorVersion)).toUInt()

fun DhcpGetVersion(ServerIpAddress: CValuesRef<*>?, MajorVersion: CValuesRef<*>?, MinorVersion: CValuesRef<*>?): UInt = memScoped { DhcpGetVersion(ServerIpAddress?.getPointer(this), MajorVersion?.getPointer(this), MinorVersion?.getPointer(this)) }

fun DhcpAddSubnetElementV4(ServerIpAddress: CPointer<*>?, SubnetAddress: UInt, AddElementInfo: CPointer<*>?): UInt = proc(procs, 54, "DHCPSAPI.dll", "DhcpAddSubnetElementV4").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), SubnetAddress.toInt(), address(AddElementInfo)).toUInt()

fun DhcpAddSubnetElementV4(ServerIpAddress: CValuesRef<*>?, SubnetAddress: UInt, AddElementInfo: CValuesRef<*>?): UInt = memScoped { DhcpAddSubnetElementV4(ServerIpAddress?.getPointer(this), SubnetAddress, AddElementInfo?.getPointer(this)) }

fun DhcpEnumSubnetElementsV4(ServerIpAddress: CPointer<*>?, SubnetAddress: UInt, EnumElementType: Int, ResumeHandle: CPointer<*>?, PreferredMaximum: UInt, EnumElementInfo: CPointer<*>?, ElementsRead: CPointer<*>?, ElementsTotal: CPointer<*>?): UInt = proc(procs, 55, "DHCPSAPI.dll", "DhcpEnumSubnetElementsV4").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), SubnetAddress.toInt(), EnumElementType, address(ResumeHandle), PreferredMaximum.toInt(), address(EnumElementInfo), address(ElementsRead), address(ElementsTotal)).toUInt()

fun DhcpEnumSubnetElementsV4(ServerIpAddress: CValuesRef<*>?, SubnetAddress: UInt, EnumElementType: Int, ResumeHandle: CValuesRef<*>?, PreferredMaximum: UInt, EnumElementInfo: CValuesRef<*>?, ElementsRead: CValuesRef<*>?, ElementsTotal: CValuesRef<*>?): UInt = memScoped { DhcpEnumSubnetElementsV4(ServerIpAddress?.getPointer(this), SubnetAddress, EnumElementType, ResumeHandle?.getPointer(this), PreferredMaximum, EnumElementInfo?.getPointer(this), ElementsRead?.getPointer(this), ElementsTotal?.getPointer(this)) }

fun DhcpRemoveSubnetElementV4(ServerIpAddress: CPointer<*>?, SubnetAddress: UInt, RemoveElementInfo: CPointer<*>?, ForceFlag: Int): UInt = proc(procs, 56, "DHCPSAPI.dll", "DhcpRemoveSubnetElementV4").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(ServerIpAddress), SubnetAddress.toInt(), address(RemoveElementInfo), ForceFlag).toUInt()

fun DhcpRemoveSubnetElementV4(ServerIpAddress: CValuesRef<*>?, SubnetAddress: UInt, RemoveElementInfo: CValuesRef<*>?, ForceFlag: Int): UInt = memScoped { DhcpRemoveSubnetElementV4(ServerIpAddress?.getPointer(this), SubnetAddress, RemoveElementInfo?.getPointer(this), ForceFlag) }

fun DhcpCreateClientInfoV4(ServerIpAddress: CPointer<*>?, ClientInfo: CPointer<*>?): UInt = proc(procs, 57, "DHCPSAPI.dll", "DhcpCreateClientInfoV4").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(ClientInfo)).toUInt()

fun DhcpCreateClientInfoV4(ServerIpAddress: CValuesRef<*>?, ClientInfo: CValuesRef<*>?): UInt = memScoped { DhcpCreateClientInfoV4(ServerIpAddress?.getPointer(this), ClientInfo?.getPointer(this)) }

fun DhcpSetClientInfoV4(ServerIpAddress: CPointer<*>?, ClientInfo: CPointer<*>?): UInt = proc(procs, 58, "DHCPSAPI.dll", "DhcpSetClientInfoV4").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(ClientInfo)).toUInt()

fun DhcpSetClientInfoV4(ServerIpAddress: CValuesRef<*>?, ClientInfo: CValuesRef<*>?): UInt = memScoped { DhcpSetClientInfoV4(ServerIpAddress?.getPointer(this), ClientInfo?.getPointer(this)) }

fun DhcpGetClientInfoV4(ServerIpAddress: CPointer<*>?, SearchInfo: CPointer<*>?, ClientInfo: CPointer<*>?): UInt = proc(procs, 59, "DHCPSAPI.dll", "DhcpGetClientInfoV4").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), address(SearchInfo), address(ClientInfo)).toUInt()

fun DhcpGetClientInfoV4(ServerIpAddress: CValuesRef<*>?, SearchInfo: CValuesRef<*>?, ClientInfo: CValuesRef<*>?): UInt = memScoped { DhcpGetClientInfoV4(ServerIpAddress?.getPointer(this), SearchInfo?.getPointer(this), ClientInfo?.getPointer(this)) }

fun DhcpEnumSubnetClientsV4(ServerIpAddress: CPointer<*>?, SubnetAddress: UInt, ResumeHandle: CPointer<*>?, PreferredMaximum: UInt, ClientInfo: CPointer<*>?, ClientsRead: CPointer<*>?, ClientsTotal: CPointer<*>?): UInt = proc(procs, 60, "DHCPSAPI.dll", "DhcpEnumSubnetClientsV4").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), SubnetAddress.toInt(), address(ResumeHandle), PreferredMaximum.toInt(), address(ClientInfo), address(ClientsRead), address(ClientsTotal)).toUInt()

fun DhcpEnumSubnetClientsV4(ServerIpAddress: CValuesRef<*>?, SubnetAddress: UInt, ResumeHandle: CValuesRef<*>?, PreferredMaximum: UInt, ClientInfo: CValuesRef<*>?, ClientsRead: CValuesRef<*>?, ClientsTotal: CValuesRef<*>?): UInt = memScoped { DhcpEnumSubnetClientsV4(ServerIpAddress?.getPointer(this), SubnetAddress, ResumeHandle?.getPointer(this), PreferredMaximum, ClientInfo?.getPointer(this), ClientsRead?.getPointer(this), ClientsTotal?.getPointer(this)) }

fun DhcpServerSetConfigV4(ServerIpAddress: CPointer<*>?, FieldsToSet: UInt, ConfigInfo: CPointer<*>?): UInt = proc(procs, 61, "DHCPSAPI.dll", "DhcpServerSetConfigV4").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), FieldsToSet.toInt(), address(ConfigInfo)).toUInt()

fun DhcpServerSetConfigV4(ServerIpAddress: CValuesRef<*>?, FieldsToSet: UInt, ConfigInfo: CValuesRef<*>?): UInt = memScoped { DhcpServerSetConfigV4(ServerIpAddress?.getPointer(this), FieldsToSet, ConfigInfo?.getPointer(this)) }

fun DhcpServerGetConfigV4(ServerIpAddress: CPointer<*>?, ConfigInfo: CPointer<*>?): UInt = proc(procs, 62, "DHCPSAPI.dll", "DhcpServerGetConfigV4").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(ConfigInfo)).toUInt()

fun DhcpServerGetConfigV4(ServerIpAddress: CValuesRef<*>?, ConfigInfo: CValuesRef<*>?): UInt = memScoped { DhcpServerGetConfigV4(ServerIpAddress?.getPointer(this), ConfigInfo?.getPointer(this)) }

fun DhcpSetSuperScopeV4(ServerIpAddress: CPointer<*>?, SubnetAddress: UInt, SuperScopeName: CPointer<*>?, ChangeExisting: Int): UInt = proc(procs, 63, "DHCPSAPI.dll", "DhcpSetSuperScopeV4").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(ServerIpAddress), SubnetAddress.toInt(), address(SuperScopeName), ChangeExisting).toUInt()

fun DhcpSetSuperScopeV4(ServerIpAddress: CValuesRef<*>?, SubnetAddress: UInt, SuperScopeName: CValuesRef<*>?, ChangeExisting: Int): UInt = memScoped { DhcpSetSuperScopeV4(ServerIpAddress?.getPointer(this), SubnetAddress, SuperScopeName?.getPointer(this), ChangeExisting) }

fun DhcpDeleteSuperScopeV4(ServerIpAddress: CPointer<*>?, SuperScopeName: CPointer<*>?): UInt = proc(procs, 64, "DHCPSAPI.dll", "DhcpDeleteSuperScopeV4").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(SuperScopeName)).toUInt()

fun DhcpDeleteSuperScopeV4(ServerIpAddress: CValuesRef<*>?, SuperScopeName: CValuesRef<*>?): UInt = memScoped { DhcpDeleteSuperScopeV4(ServerIpAddress?.getPointer(this), SuperScopeName?.getPointer(this)) }

fun DhcpGetSuperScopeInfoV4(ServerIpAddress: CPointer<*>?, SuperScopeTable: CPointer<*>?): UInt = proc(procs, 65, "DHCPSAPI.dll", "DhcpGetSuperScopeInfoV4").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(SuperScopeTable)).toUInt()

fun DhcpGetSuperScopeInfoV4(ServerIpAddress: CValuesRef<*>?, SuperScopeTable: CValuesRef<*>?): UInt = memScoped { DhcpGetSuperScopeInfoV4(ServerIpAddress?.getPointer(this), SuperScopeTable?.getPointer(this)) }

fun DhcpEnumSubnetClientsV5(ServerIpAddress: CPointer<*>?, SubnetAddress: UInt, ResumeHandle: CPointer<*>?, PreferredMaximum: UInt, ClientInfo: CPointer<*>?, ClientsRead: CPointer<*>?, ClientsTotal: CPointer<*>?): UInt = proc(procs, 66, "DHCPSAPI.dll", "DhcpEnumSubnetClientsV5").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), SubnetAddress.toInt(), address(ResumeHandle), PreferredMaximum.toInt(), address(ClientInfo), address(ClientsRead), address(ClientsTotal)).toUInt()

fun DhcpEnumSubnetClientsV5(ServerIpAddress: CValuesRef<*>?, SubnetAddress: UInt, ResumeHandle: CValuesRef<*>?, PreferredMaximum: UInt, ClientInfo: CValuesRef<*>?, ClientsRead: CValuesRef<*>?, ClientsTotal: CValuesRef<*>?): UInt = memScoped { DhcpEnumSubnetClientsV5(ServerIpAddress?.getPointer(this), SubnetAddress, ResumeHandle?.getPointer(this), PreferredMaximum, ClientInfo?.getPointer(this), ClientsRead?.getPointer(this), ClientsTotal?.getPointer(this)) }

fun DhcpCreateOptionV5(ServerIpAddress: CPointer<*>?, Flags: UInt, OptionId: UInt, ClassName: CPointer<*>?, VendorName: CPointer<*>?, OptionInfo: CPointer<*>?): UInt = proc(procs, 67, "DHCPSAPI.dll", "DhcpCreateOptionV5").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), OptionId.toInt(), address(ClassName), address(VendorName), address(OptionInfo)).toUInt()

fun DhcpCreateOptionV5(ServerIpAddress: CValuesRef<*>?, Flags: UInt, OptionId: UInt, ClassName: CValuesRef<*>?, VendorName: CValuesRef<*>?, OptionInfo: CValuesRef<*>?): UInt = memScoped { DhcpCreateOptionV5(ServerIpAddress?.getPointer(this), Flags, OptionId, ClassName?.getPointer(this), VendorName?.getPointer(this), OptionInfo?.getPointer(this)) }

fun DhcpSetOptionInfoV5(ServerIpAddress: CPointer<*>?, Flags: UInt, OptionID: UInt, ClassName: CPointer<*>?, VendorName: CPointer<*>?, OptionInfo: CPointer<*>?): UInt = proc(procs, 68, "DHCPSAPI.dll", "DhcpSetOptionInfoV5").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), OptionID.toInt(), address(ClassName), address(VendorName), address(OptionInfo)).toUInt()

fun DhcpSetOptionInfoV5(ServerIpAddress: CValuesRef<*>?, Flags: UInt, OptionID: UInt, ClassName: CValuesRef<*>?, VendorName: CValuesRef<*>?, OptionInfo: CValuesRef<*>?): UInt = memScoped { DhcpSetOptionInfoV5(ServerIpAddress?.getPointer(this), Flags, OptionID, ClassName?.getPointer(this), VendorName?.getPointer(this), OptionInfo?.getPointer(this)) }

fun DhcpGetOptionInfoV5(ServerIpAddress: CPointer<*>?, Flags: UInt, OptionID: UInt, ClassName: CPointer<*>?, VendorName: CPointer<*>?, OptionInfo: CPointer<*>?): UInt = proc(procs, 69, "DHCPSAPI.dll", "DhcpGetOptionInfoV5").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), OptionID.toInt(), address(ClassName), address(VendorName), address(OptionInfo)).toUInt()

fun DhcpGetOptionInfoV5(ServerIpAddress: CValuesRef<*>?, Flags: UInt, OptionID: UInt, ClassName: CValuesRef<*>?, VendorName: CValuesRef<*>?, OptionInfo: CValuesRef<*>?): UInt = memScoped { DhcpGetOptionInfoV5(ServerIpAddress?.getPointer(this), Flags, OptionID, ClassName?.getPointer(this), VendorName?.getPointer(this), OptionInfo?.getPointer(this)) }

fun DhcpEnumOptionsV5(ServerIpAddress: CPointer<*>?, Flags: UInt, ClassName: CPointer<*>?, VendorName: CPointer<*>?, ResumeHandle: CPointer<*>?, PreferredMaximum: UInt, Options: CPointer<*>?, OptionsRead: CPointer<*>?, OptionsTotal: CPointer<*>?): UInt = proc(procs, 70, "DHCPSAPI.dll", "DhcpEnumOptionsV5").toCPointer<CFunction<(Long, Int, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), address(ClassName), address(VendorName), address(ResumeHandle), PreferredMaximum.toInt(), address(Options), address(OptionsRead), address(OptionsTotal)).toUInt()

fun DhcpEnumOptionsV5(ServerIpAddress: CValuesRef<*>?, Flags: UInt, ClassName: CValuesRef<*>?, VendorName: CValuesRef<*>?, ResumeHandle: CValuesRef<*>?, PreferredMaximum: UInt, Options: CValuesRef<*>?, OptionsRead: CValuesRef<*>?, OptionsTotal: CValuesRef<*>?): UInt = memScoped { DhcpEnumOptionsV5(ServerIpAddress?.getPointer(this), Flags, ClassName?.getPointer(this), VendorName?.getPointer(this), ResumeHandle?.getPointer(this), PreferredMaximum, Options?.getPointer(this), OptionsRead?.getPointer(this), OptionsTotal?.getPointer(this)) }

fun DhcpRemoveOptionV5(ServerIpAddress: CPointer<*>?, Flags: UInt, OptionID: UInt, ClassName: CPointer<*>?, VendorName: CPointer<*>?): UInt = proc(procs, 71, "DHCPSAPI.dll", "DhcpRemoveOptionV5").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), OptionID.toInt(), address(ClassName), address(VendorName)).toUInt()

fun DhcpRemoveOptionV5(ServerIpAddress: CValuesRef<*>?, Flags: UInt, OptionID: UInt, ClassName: CValuesRef<*>?, VendorName: CValuesRef<*>?): UInt = memScoped { DhcpRemoveOptionV5(ServerIpAddress?.getPointer(this), Flags, OptionID, ClassName?.getPointer(this), VendorName?.getPointer(this)) }

fun DhcpSetOptionValueV5(ServerIpAddress: CPointer<*>?, Flags: UInt, OptionId: UInt, ClassName: CPointer<*>?, VendorName: CPointer<*>?, ScopeInfo: CPointer<*>?, OptionValue: CPointer<*>?): UInt = proc(procs, 72, "DHCPSAPI.dll", "DhcpSetOptionValueV5").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), OptionId.toInt(), address(ClassName), address(VendorName), address(ScopeInfo), address(OptionValue)).toUInt()

fun DhcpSetOptionValueV5(ServerIpAddress: CValuesRef<*>?, Flags: UInt, OptionId: UInt, ClassName: CValuesRef<*>?, VendorName: CValuesRef<*>?, ScopeInfo: CValuesRef<*>?, OptionValue: CValuesRef<*>?): UInt = memScoped { DhcpSetOptionValueV5(ServerIpAddress?.getPointer(this), Flags, OptionId, ClassName?.getPointer(this), VendorName?.getPointer(this), ScopeInfo?.getPointer(this), OptionValue?.getPointer(this)) }

fun DhcpSetOptionValuesV5(ServerIpAddress: CPointer<*>?, Flags: UInt, ClassName: CPointer<*>?, VendorName: CPointer<*>?, ScopeInfo: CPointer<*>?, OptionValues: CPointer<*>?): UInt = proc(procs, 73, "DHCPSAPI.dll", "DhcpSetOptionValuesV5").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), address(ClassName), address(VendorName), address(ScopeInfo), address(OptionValues)).toUInt()

fun DhcpSetOptionValuesV5(ServerIpAddress: CValuesRef<*>?, Flags: UInt, ClassName: CValuesRef<*>?, VendorName: CValuesRef<*>?, ScopeInfo: CValuesRef<*>?, OptionValues: CValuesRef<*>?): UInt = memScoped { DhcpSetOptionValuesV5(ServerIpAddress?.getPointer(this), Flags, ClassName?.getPointer(this), VendorName?.getPointer(this), ScopeInfo?.getPointer(this), OptionValues?.getPointer(this)) }

fun DhcpGetOptionValueV5(ServerIpAddress: CPointer<*>?, Flags: UInt, OptionID: UInt, ClassName: CPointer<*>?, VendorName: CPointer<*>?, ScopeInfo: CPointer<*>?, OptionValue: CPointer<*>?): UInt = proc(procs, 74, "DHCPSAPI.dll", "DhcpGetOptionValueV5").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), OptionID.toInt(), address(ClassName), address(VendorName), address(ScopeInfo), address(OptionValue)).toUInt()

fun DhcpGetOptionValueV5(ServerIpAddress: CValuesRef<*>?, Flags: UInt, OptionID: UInt, ClassName: CValuesRef<*>?, VendorName: CValuesRef<*>?, ScopeInfo: CValuesRef<*>?, OptionValue: CValuesRef<*>?): UInt = memScoped { DhcpGetOptionValueV5(ServerIpAddress?.getPointer(this), Flags, OptionID, ClassName?.getPointer(this), VendorName?.getPointer(this), ScopeInfo?.getPointer(this), OptionValue?.getPointer(this)) }

fun DhcpGetOptionValueV6(ServerIpAddress: CPointer<*>?, Flags: UInt, OptionID: UInt, ClassName: CPointer<*>?, VendorName: CPointer<*>?, ScopeInfo: CPointer<*>?, OptionValue: CPointer<*>?): UInt = proc(procs, 75, "DHCPSAPI.dll", "DhcpGetOptionValueV6").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), OptionID.toInt(), address(ClassName), address(VendorName), address(ScopeInfo), address(OptionValue)).toUInt()

fun DhcpGetOptionValueV6(ServerIpAddress: CValuesRef<*>?, Flags: UInt, OptionID: UInt, ClassName: CValuesRef<*>?, VendorName: CValuesRef<*>?, ScopeInfo: CValuesRef<*>?, OptionValue: CValuesRef<*>?): UInt = memScoped { DhcpGetOptionValueV6(ServerIpAddress?.getPointer(this), Flags, OptionID, ClassName?.getPointer(this), VendorName?.getPointer(this), ScopeInfo?.getPointer(this), OptionValue?.getPointer(this)) }

fun DhcpEnumOptionValuesV5(ServerIpAddress: CPointer<*>?, Flags: UInt, ClassName: CPointer<*>?, VendorName: CPointer<*>?, ScopeInfo: CPointer<*>?, ResumeHandle: CPointer<*>?, PreferredMaximum: UInt, OptionValues: CPointer<*>?, OptionsRead: CPointer<*>?, OptionsTotal: CPointer<*>?): UInt = proc(procs, 76, "DHCPSAPI.dll", "DhcpEnumOptionValuesV5").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), address(ClassName), address(VendorName), address(ScopeInfo), address(ResumeHandle), PreferredMaximum.toInt(), address(OptionValues), address(OptionsRead), address(OptionsTotal)).toUInt()

fun DhcpEnumOptionValuesV5(ServerIpAddress: CValuesRef<*>?, Flags: UInt, ClassName: CValuesRef<*>?, VendorName: CValuesRef<*>?, ScopeInfo: CValuesRef<*>?, ResumeHandle: CValuesRef<*>?, PreferredMaximum: UInt, OptionValues: CValuesRef<*>?, OptionsRead: CValuesRef<*>?, OptionsTotal: CValuesRef<*>?): UInt = memScoped { DhcpEnumOptionValuesV5(ServerIpAddress?.getPointer(this), Flags, ClassName?.getPointer(this), VendorName?.getPointer(this), ScopeInfo?.getPointer(this), ResumeHandle?.getPointer(this), PreferredMaximum, OptionValues?.getPointer(this), OptionsRead?.getPointer(this), OptionsTotal?.getPointer(this)) }

fun DhcpRemoveOptionValueV5(ServerIpAddress: CPointer<*>?, Flags: UInt, OptionID: UInt, ClassName: CPointer<*>?, VendorName: CPointer<*>?, ScopeInfo: CPointer<*>?): UInt = proc(procs, 77, "DHCPSAPI.dll", "DhcpRemoveOptionValueV5").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), OptionID.toInt(), address(ClassName), address(VendorName), address(ScopeInfo)).toUInt()

fun DhcpRemoveOptionValueV5(ServerIpAddress: CValuesRef<*>?, Flags: UInt, OptionID: UInt, ClassName: CValuesRef<*>?, VendorName: CValuesRef<*>?, ScopeInfo: CValuesRef<*>?): UInt = memScoped { DhcpRemoveOptionValueV5(ServerIpAddress?.getPointer(this), Flags, OptionID, ClassName?.getPointer(this), VendorName?.getPointer(this), ScopeInfo?.getPointer(this)) }

fun DhcpCreateClass(ServerIpAddress: CPointer<*>?, ReservedMustBeZero: UInt, ClassInfo: CPointer<*>?): UInt = proc(procs, 78, "DHCPSAPI.dll", "DhcpCreateClass").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), ReservedMustBeZero.toInt(), address(ClassInfo)).toUInt()

fun DhcpCreateClass(ServerIpAddress: CValuesRef<*>?, ReservedMustBeZero: UInt, ClassInfo: CValuesRef<*>?): UInt = memScoped { DhcpCreateClass(ServerIpAddress?.getPointer(this), ReservedMustBeZero, ClassInfo?.getPointer(this)) }

fun DhcpModifyClass(ServerIpAddress: CPointer<*>?, ReservedMustBeZero: UInt, ClassInfo: CPointer<*>?): UInt = proc(procs, 79, "DHCPSAPI.dll", "DhcpModifyClass").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), ReservedMustBeZero.toInt(), address(ClassInfo)).toUInt()

fun DhcpModifyClass(ServerIpAddress: CValuesRef<*>?, ReservedMustBeZero: UInt, ClassInfo: CValuesRef<*>?): UInt = memScoped { DhcpModifyClass(ServerIpAddress?.getPointer(this), ReservedMustBeZero, ClassInfo?.getPointer(this)) }

fun DhcpDeleteClass(ServerIpAddress: CPointer<*>?, ReservedMustBeZero: UInt, ClassName: CPointer<*>?): UInt = proc(procs, 80, "DHCPSAPI.dll", "DhcpDeleteClass").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), ReservedMustBeZero.toInt(), address(ClassName)).toUInt()

fun DhcpDeleteClass(ServerIpAddress: CValuesRef<*>?, ReservedMustBeZero: UInt, ClassName: CValuesRef<*>?): UInt = memScoped { DhcpDeleteClass(ServerIpAddress?.getPointer(this), ReservedMustBeZero, ClassName?.getPointer(this)) }

fun DhcpGetClassInfo(ServerIpAddress: CPointer<*>?, ReservedMustBeZero: UInt, PartialClassInfo: CPointer<*>?, FilledClassInfo: CPointer<*>?): UInt = proc(procs, 81, "DHCPSAPI.dll", "DhcpGetClassInfo").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(ServerIpAddress), ReservedMustBeZero.toInt(), address(PartialClassInfo), address(FilledClassInfo)).toUInt()

fun DhcpGetClassInfo(ServerIpAddress: CValuesRef<*>?, ReservedMustBeZero: UInt, PartialClassInfo: CValuesRef<*>?, FilledClassInfo: CValuesRef<*>?): UInt = memScoped { DhcpGetClassInfo(ServerIpAddress?.getPointer(this), ReservedMustBeZero, PartialClassInfo?.getPointer(this), FilledClassInfo?.getPointer(this)) }

fun DhcpEnumClasses(ServerIpAddress: CPointer<*>?, ReservedMustBeZero: UInt, ResumeHandle: CPointer<*>?, PreferredMaximum: UInt, ClassInfoArray: CPointer<*>?, nRead: CPointer<*>?, nTotal: CPointer<*>?): UInt = proc(procs, 82, "DHCPSAPI.dll", "DhcpEnumClasses").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), ReservedMustBeZero.toInt(), address(ResumeHandle), PreferredMaximum.toInt(), address(ClassInfoArray), address(nRead), address(nTotal)).toUInt()

fun DhcpEnumClasses(ServerIpAddress: CValuesRef<*>?, ReservedMustBeZero: UInt, ResumeHandle: CValuesRef<*>?, PreferredMaximum: UInt, ClassInfoArray: CValuesRef<*>?, nRead: CValuesRef<*>?, nTotal: CValuesRef<*>?): UInt = memScoped { DhcpEnumClasses(ServerIpAddress?.getPointer(this), ReservedMustBeZero, ResumeHandle?.getPointer(this), PreferredMaximum, ClassInfoArray?.getPointer(this), nRead?.getPointer(this), nTotal?.getPointer(this)) }

fun DhcpGetAllOptions(ServerIpAddress: CPointer<*>?, Flags: UInt, OptionStruct: CPointer<*>?): UInt = proc(procs, 83, "DHCPSAPI.dll", "DhcpGetAllOptions").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), address(OptionStruct)).toUInt()

fun DhcpGetAllOptions(ServerIpAddress: CValuesRef<*>?, Flags: UInt, OptionStruct: CValuesRef<*>?): UInt = memScoped { DhcpGetAllOptions(ServerIpAddress?.getPointer(this), Flags, OptionStruct?.getPointer(this)) }

fun DhcpGetAllOptionsV6(ServerIpAddress: CPointer<*>?, Flags: UInt, OptionStruct: CPointer<*>?): UInt = proc(procs, 84, "DHCPSAPI.dll", "DhcpGetAllOptionsV6").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), address(OptionStruct)).toUInt()

fun DhcpGetAllOptionsV6(ServerIpAddress: CValuesRef<*>?, Flags: UInt, OptionStruct: CValuesRef<*>?): UInt = memScoped { DhcpGetAllOptionsV6(ServerIpAddress?.getPointer(this), Flags, OptionStruct?.getPointer(this)) }

fun DhcpGetAllOptionValues(ServerIpAddress: CPointer<*>?, Flags: UInt, ScopeInfo: CPointer<*>?, Values: CPointer<*>?): UInt = proc(procs, 85, "DHCPSAPI.dll", "DhcpGetAllOptionValues").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), address(ScopeInfo), address(Values)).toUInt()

fun DhcpGetAllOptionValues(ServerIpAddress: CValuesRef<*>?, Flags: UInt, ScopeInfo: CValuesRef<*>?, Values: CValuesRef<*>?): UInt = memScoped { DhcpGetAllOptionValues(ServerIpAddress?.getPointer(this), Flags, ScopeInfo?.getPointer(this), Values?.getPointer(this)) }

fun DhcpGetAllOptionValuesV6(ServerIpAddress: CPointer<*>?, Flags: UInt, ScopeInfo: CPointer<*>?, Values: CPointer<*>?): UInt = proc(procs, 86, "DHCPSAPI.dll", "DhcpGetAllOptionValuesV6").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), address(ScopeInfo), address(Values)).toUInt()

fun DhcpGetAllOptionValuesV6(ServerIpAddress: CValuesRef<*>?, Flags: UInt, ScopeInfo: CValuesRef<*>?, Values: CValuesRef<*>?): UInt = memScoped { DhcpGetAllOptionValuesV6(ServerIpAddress?.getPointer(this), Flags, ScopeInfo?.getPointer(this), Values?.getPointer(this)) }

fun DhcpEnumServers(Flags: UInt, IdInfo: CPointer<*>?, Servers: CPointer<*>?, CallbackFn: CPointer<*>?, CallbackData: CPointer<*>?): UInt = proc(procs, 87, "DHCPSAPI.dll", "DhcpEnumServers").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(Flags.toInt(), address(IdInfo), address(Servers), address(CallbackFn), address(CallbackData)).toUInt()

fun DhcpEnumServers(Flags: UInt, IdInfo: CValuesRef<*>?, Servers: CValuesRef<*>?, CallbackFn: CValuesRef<*>?, CallbackData: CValuesRef<*>?): UInt = memScoped { DhcpEnumServers(Flags, IdInfo?.getPointer(this), Servers?.getPointer(this), CallbackFn?.getPointer(this), CallbackData?.getPointer(this)) }

fun DhcpAddServer(Flags: UInt, IdInfo: CPointer<*>?, NewServer: CPointer<*>?, CallbackFn: CPointer<*>?, CallbackData: CPointer<*>?): UInt = proc(procs, 88, "DHCPSAPI.dll", "DhcpAddServer").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(Flags.toInt(), address(IdInfo), address(NewServer), address(CallbackFn), address(CallbackData)).toUInt()

fun DhcpAddServer(Flags: UInt, IdInfo: CValuesRef<*>?, NewServer: CValuesRef<*>?, CallbackFn: CValuesRef<*>?, CallbackData: CValuesRef<*>?): UInt = memScoped { DhcpAddServer(Flags, IdInfo?.getPointer(this), NewServer?.getPointer(this), CallbackFn?.getPointer(this), CallbackData?.getPointer(this)) }

fun DhcpDeleteServer(Flags: UInt, IdInfo: CPointer<*>?, NewServer: CPointer<*>?, CallbackFn: CPointer<*>?, CallbackData: CPointer<*>?): UInt = proc(procs, 89, "DHCPSAPI.dll", "DhcpDeleteServer").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(Flags.toInt(), address(IdInfo), address(NewServer), address(CallbackFn), address(CallbackData)).toUInt()

fun DhcpDeleteServer(Flags: UInt, IdInfo: CValuesRef<*>?, NewServer: CValuesRef<*>?, CallbackFn: CValuesRef<*>?, CallbackData: CValuesRef<*>?): UInt = memScoped { DhcpDeleteServer(Flags, IdInfo?.getPointer(this), NewServer?.getPointer(this), CallbackFn?.getPointer(this), CallbackData?.getPointer(this)) }

fun DhcpGetServerBindingInfo(ServerIpAddress: CPointer<*>?, Flags: UInt, BindElementsInfo: CPointer<*>?): UInt = proc(procs, 90, "DHCPSAPI.dll", "DhcpGetServerBindingInfo").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), address(BindElementsInfo)).toUInt()

fun DhcpGetServerBindingInfo(ServerIpAddress: CValuesRef<*>?, Flags: UInt, BindElementsInfo: CValuesRef<*>?): UInt = memScoped { DhcpGetServerBindingInfo(ServerIpAddress?.getPointer(this), Flags, BindElementsInfo?.getPointer(this)) }

fun DhcpSetServerBindingInfo(ServerIpAddress: CPointer<*>?, Flags: UInt, BindElementInfo: CPointer<*>?): UInt = proc(procs, 91, "DHCPSAPI.dll", "DhcpSetServerBindingInfo").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), address(BindElementInfo)).toUInt()

fun DhcpSetServerBindingInfo(ServerIpAddress: CValuesRef<*>?, Flags: UInt, BindElementInfo: CValuesRef<*>?): UInt = memScoped { DhcpSetServerBindingInfo(ServerIpAddress?.getPointer(this), Flags, BindElementInfo?.getPointer(this)) }

fun DhcpAddSubnetElementV5(ServerIpAddress: CPointer<*>?, SubnetAddress: UInt, AddElementInfo: CPointer<*>?): UInt = proc(procs, 92, "DHCPSAPI.dll", "DhcpAddSubnetElementV5").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), SubnetAddress.toInt(), address(AddElementInfo)).toUInt()

fun DhcpAddSubnetElementV5(ServerIpAddress: CValuesRef<*>?, SubnetAddress: UInt, AddElementInfo: CValuesRef<*>?): UInt = memScoped { DhcpAddSubnetElementV5(ServerIpAddress?.getPointer(this), SubnetAddress, AddElementInfo?.getPointer(this)) }

fun DhcpEnumSubnetElementsV5(ServerIpAddress: CPointer<*>?, SubnetAddress: UInt, EnumElementType: Int, ResumeHandle: CPointer<*>?, PreferredMaximum: UInt, EnumElementInfo: CPointer<*>?, ElementsRead: CPointer<*>?, ElementsTotal: CPointer<*>?): UInt = proc(procs, 93, "DHCPSAPI.dll", "DhcpEnumSubnetElementsV5").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), SubnetAddress.toInt(), EnumElementType, address(ResumeHandle), PreferredMaximum.toInt(), address(EnumElementInfo), address(ElementsRead), address(ElementsTotal)).toUInt()

fun DhcpEnumSubnetElementsV5(ServerIpAddress: CValuesRef<*>?, SubnetAddress: UInt, EnumElementType: Int, ResumeHandle: CValuesRef<*>?, PreferredMaximum: UInt, EnumElementInfo: CValuesRef<*>?, ElementsRead: CValuesRef<*>?, ElementsTotal: CValuesRef<*>?): UInt = memScoped { DhcpEnumSubnetElementsV5(ServerIpAddress?.getPointer(this), SubnetAddress, EnumElementType, ResumeHandle?.getPointer(this), PreferredMaximum, EnumElementInfo?.getPointer(this), ElementsRead?.getPointer(this), ElementsTotal?.getPointer(this)) }

fun DhcpRemoveSubnetElementV5(ServerIpAddress: CPointer<*>?, SubnetAddress: UInt, RemoveElementInfo: CPointer<*>?, ForceFlag: Int): UInt = proc(procs, 94, "DHCPSAPI.dll", "DhcpRemoveSubnetElementV5").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(ServerIpAddress), SubnetAddress.toInt(), address(RemoveElementInfo), ForceFlag).toUInt()

fun DhcpRemoveSubnetElementV5(ServerIpAddress: CValuesRef<*>?, SubnetAddress: UInt, RemoveElementInfo: CValuesRef<*>?, ForceFlag: Int): UInt = memScoped { DhcpRemoveSubnetElementV5(ServerIpAddress?.getPointer(this), SubnetAddress, RemoveElementInfo?.getPointer(this), ForceFlag) }

fun DhcpV4EnumSubnetReservations(ServerIpAddress: CPointer<*>?, SubnetAddress: UInt, ResumeHandle: CPointer<*>?, PreferredMaximum: UInt, EnumElementInfo: CPointer<*>?, ElementsRead: CPointer<*>?, ElementsTotal: CPointer<*>?): UInt = proc(procs, 95, "DHCPSAPI.dll", "DhcpV4EnumSubnetReservations").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), SubnetAddress.toInt(), address(ResumeHandle), PreferredMaximum.toInt(), address(EnumElementInfo), address(ElementsRead), address(ElementsTotal)).toUInt()

fun DhcpV4EnumSubnetReservations(ServerIpAddress: CValuesRef<*>?, SubnetAddress: UInt, ResumeHandle: CValuesRef<*>?, PreferredMaximum: UInt, EnumElementInfo: CValuesRef<*>?, ElementsRead: CValuesRef<*>?, ElementsTotal: CValuesRef<*>?): UInt = memScoped { DhcpV4EnumSubnetReservations(ServerIpAddress?.getPointer(this), SubnetAddress, ResumeHandle?.getPointer(this), PreferredMaximum, EnumElementInfo?.getPointer(this), ElementsRead?.getPointer(this), ElementsTotal?.getPointer(this)) }

fun DhcpCreateOptionV6(ServerIpAddress: CPointer<*>?, Flags: UInt, OptionId: UInt, ClassName: CPointer<*>?, VendorName: CPointer<*>?, OptionInfo: CPointer<*>?): UInt = proc(procs, 96, "DHCPSAPI.dll", "DhcpCreateOptionV6").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), OptionId.toInt(), address(ClassName), address(VendorName), address(OptionInfo)).toUInt()

fun DhcpCreateOptionV6(ServerIpAddress: CValuesRef<*>?, Flags: UInt, OptionId: UInt, ClassName: CValuesRef<*>?, VendorName: CValuesRef<*>?, OptionInfo: CValuesRef<*>?): UInt = memScoped { DhcpCreateOptionV6(ServerIpAddress?.getPointer(this), Flags, OptionId, ClassName?.getPointer(this), VendorName?.getPointer(this), OptionInfo?.getPointer(this)) }

fun DhcpRemoveOptionV6(ServerIpAddress: CPointer<*>?, Flags: UInt, OptionID: UInt, ClassName: CPointer<*>?, VendorName: CPointer<*>?): UInt = proc(procs, 97, "DHCPSAPI.dll", "DhcpRemoveOptionV6").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), OptionID.toInt(), address(ClassName), address(VendorName)).toUInt()

fun DhcpRemoveOptionV6(ServerIpAddress: CValuesRef<*>?, Flags: UInt, OptionID: UInt, ClassName: CValuesRef<*>?, VendorName: CValuesRef<*>?): UInt = memScoped { DhcpRemoveOptionV6(ServerIpAddress?.getPointer(this), Flags, OptionID, ClassName?.getPointer(this), VendorName?.getPointer(this)) }

fun DhcpEnumOptionsV6(ServerIpAddress: CPointer<*>?, Flags: UInt, ClassName: CPointer<*>?, VendorName: CPointer<*>?, ResumeHandle: CPointer<*>?, PreferredMaximum: UInt, Options: CPointer<*>?, OptionsRead: CPointer<*>?, OptionsTotal: CPointer<*>?): UInt = proc(procs, 98, "DHCPSAPI.dll", "DhcpEnumOptionsV6").toCPointer<CFunction<(Long, Int, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), address(ClassName), address(VendorName), address(ResumeHandle), PreferredMaximum.toInt(), address(Options), address(OptionsRead), address(OptionsTotal)).toUInt()

fun DhcpEnumOptionsV6(ServerIpAddress: CValuesRef<*>?, Flags: UInt, ClassName: CValuesRef<*>?, VendorName: CValuesRef<*>?, ResumeHandle: CValuesRef<*>?, PreferredMaximum: UInt, Options: CValuesRef<*>?, OptionsRead: CValuesRef<*>?, OptionsTotal: CValuesRef<*>?): UInt = memScoped { DhcpEnumOptionsV6(ServerIpAddress?.getPointer(this), Flags, ClassName?.getPointer(this), VendorName?.getPointer(this), ResumeHandle?.getPointer(this), PreferredMaximum, Options?.getPointer(this), OptionsRead?.getPointer(this), OptionsTotal?.getPointer(this)) }

fun DhcpRemoveOptionValueV6(ServerIpAddress: CPointer<*>?, Flags: UInt, OptionID: UInt, ClassName: CPointer<*>?, VendorName: CPointer<*>?, ScopeInfo: CPointer<*>?): UInt = proc(procs, 99, "DHCPSAPI.dll", "DhcpRemoveOptionValueV6").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), OptionID.toInt(), address(ClassName), address(VendorName), address(ScopeInfo)).toUInt()

fun DhcpRemoveOptionValueV6(ServerIpAddress: CValuesRef<*>?, Flags: UInt, OptionID: UInt, ClassName: CValuesRef<*>?, VendorName: CValuesRef<*>?, ScopeInfo: CValuesRef<*>?): UInt = memScoped { DhcpRemoveOptionValueV6(ServerIpAddress?.getPointer(this), Flags, OptionID, ClassName?.getPointer(this), VendorName?.getPointer(this), ScopeInfo?.getPointer(this)) }

fun DhcpGetOptionInfoV6(ServerIpAddress: CPointer<*>?, Flags: UInt, OptionID: UInt, ClassName: CPointer<*>?, VendorName: CPointer<*>?, OptionInfo: CPointer<*>?): UInt = proc(procs, 100, "DHCPSAPI.dll", "DhcpGetOptionInfoV6").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), OptionID.toInt(), address(ClassName), address(VendorName), address(OptionInfo)).toUInt()

fun DhcpGetOptionInfoV6(ServerIpAddress: CValuesRef<*>?, Flags: UInt, OptionID: UInt, ClassName: CValuesRef<*>?, VendorName: CValuesRef<*>?, OptionInfo: CValuesRef<*>?): UInt = memScoped { DhcpGetOptionInfoV6(ServerIpAddress?.getPointer(this), Flags, OptionID, ClassName?.getPointer(this), VendorName?.getPointer(this), OptionInfo?.getPointer(this)) }

fun DhcpSetOptionInfoV6(ServerIpAddress: CPointer<*>?, Flags: UInt, OptionID: UInt, ClassName: CPointer<*>?, VendorName: CPointer<*>?, OptionInfo: CPointer<*>?): UInt = proc(procs, 101, "DHCPSAPI.dll", "DhcpSetOptionInfoV6").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), OptionID.toInt(), address(ClassName), address(VendorName), address(OptionInfo)).toUInt()

fun DhcpSetOptionInfoV6(ServerIpAddress: CValuesRef<*>?, Flags: UInt, OptionID: UInt, ClassName: CValuesRef<*>?, VendorName: CValuesRef<*>?, OptionInfo: CValuesRef<*>?): UInt = memScoped { DhcpSetOptionInfoV6(ServerIpAddress?.getPointer(this), Flags, OptionID, ClassName?.getPointer(this), VendorName?.getPointer(this), OptionInfo?.getPointer(this)) }

fun DhcpSetOptionValueV6(ServerIpAddress: CPointer<*>?, Flags: UInt, OptionId: UInt, ClassName: CPointer<*>?, VendorName: CPointer<*>?, ScopeInfo: CPointer<*>?, OptionValue: CPointer<*>?): UInt = proc(procs, 102, "DHCPSAPI.dll", "DhcpSetOptionValueV6").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), OptionId.toInt(), address(ClassName), address(VendorName), address(ScopeInfo), address(OptionValue)).toUInt()

fun DhcpSetOptionValueV6(ServerIpAddress: CValuesRef<*>?, Flags: UInt, OptionId: UInt, ClassName: CValuesRef<*>?, VendorName: CValuesRef<*>?, ScopeInfo: CValuesRef<*>?, OptionValue: CValuesRef<*>?): UInt = memScoped { DhcpSetOptionValueV6(ServerIpAddress?.getPointer(this), Flags, OptionId, ClassName?.getPointer(this), VendorName?.getPointer(this), ScopeInfo?.getPointer(this), OptionValue?.getPointer(this)) }

fun DhcpGetSubnetInfoVQ(ServerIpAddress: CPointer<*>?, SubnetAddress: UInt, SubnetInfo: CPointer<*>?): UInt = proc(procs, 103, "DHCPSAPI.dll", "DhcpGetSubnetInfoVQ").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), SubnetAddress.toInt(), address(SubnetInfo)).toUInt()

fun DhcpGetSubnetInfoVQ(ServerIpAddress: CValuesRef<*>?, SubnetAddress: UInt, SubnetInfo: CValuesRef<*>?): UInt = memScoped { DhcpGetSubnetInfoVQ(ServerIpAddress?.getPointer(this), SubnetAddress, SubnetInfo?.getPointer(this)) }

fun DhcpCreateSubnetVQ(ServerIpAddress: CPointer<*>?, SubnetAddress: UInt, SubnetInfo: CPointer<*>?): UInt = proc(procs, 104, "DHCPSAPI.dll", "DhcpCreateSubnetVQ").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), SubnetAddress.toInt(), address(SubnetInfo)).toUInt()

fun DhcpCreateSubnetVQ(ServerIpAddress: CValuesRef<*>?, SubnetAddress: UInt, SubnetInfo: CValuesRef<*>?): UInt = memScoped { DhcpCreateSubnetVQ(ServerIpAddress?.getPointer(this), SubnetAddress, SubnetInfo?.getPointer(this)) }

fun DhcpSetSubnetInfoVQ(ServerIpAddress: CPointer<*>?, SubnetAddress: UInt, SubnetInfo: CPointer<*>?): UInt = proc(procs, 105, "DHCPSAPI.dll", "DhcpSetSubnetInfoVQ").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), SubnetAddress.toInt(), address(SubnetInfo)).toUInt()

fun DhcpSetSubnetInfoVQ(ServerIpAddress: CValuesRef<*>?, SubnetAddress: UInt, SubnetInfo: CValuesRef<*>?): UInt = memScoped { DhcpSetSubnetInfoVQ(ServerIpAddress?.getPointer(this), SubnetAddress, SubnetInfo?.getPointer(this)) }

fun DhcpEnumOptionValuesV6(ServerIpAddress: CPointer<*>?, Flags: UInt, ClassName: CPointer<*>?, VendorName: CPointer<*>?, ScopeInfo: CPointer<*>?, ResumeHandle: CPointer<*>?, PreferredMaximum: UInt, OptionValues: CPointer<*>?, OptionsRead: CPointer<*>?, OptionsTotal: CPointer<*>?): UInt = proc(procs, 106, "DHCPSAPI.dll", "DhcpEnumOptionValuesV6").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), address(ClassName), address(VendorName), address(ScopeInfo), address(ResumeHandle), PreferredMaximum.toInt(), address(OptionValues), address(OptionsRead), address(OptionsTotal)).toUInt()

fun DhcpEnumOptionValuesV6(ServerIpAddress: CValuesRef<*>?, Flags: UInt, ClassName: CValuesRef<*>?, VendorName: CValuesRef<*>?, ScopeInfo: CValuesRef<*>?, ResumeHandle: CValuesRef<*>?, PreferredMaximum: UInt, OptionValues: CValuesRef<*>?, OptionsRead: CValuesRef<*>?, OptionsTotal: CValuesRef<*>?): UInt = memScoped { DhcpEnumOptionValuesV6(ServerIpAddress?.getPointer(this), Flags, ClassName?.getPointer(this), VendorName?.getPointer(this), ScopeInfo?.getPointer(this), ResumeHandle?.getPointer(this), PreferredMaximum, OptionValues?.getPointer(this), OptionsRead?.getPointer(this), OptionsTotal?.getPointer(this)) }

fun DhcpDsInit(): UInt = proc(procs, 107, "DHCPSAPI.dll", "DhcpDsInit").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun DhcpDsCleanup(): Unit = proc(procs, 108, "DHCPSAPI.dll", "DhcpDsCleanup").toCPointer<CFunction<() -> Unit>>()!!()

fun DhcpSetThreadOptions(Flags: UInt, Reserved: CPointer<*>?): UInt = proc(procs, 109, "DHCPSAPI.dll", "DhcpSetThreadOptions").toCPointer<CFunction<(Int, Long) -> Int>>()!!(Flags.toInt(), address(Reserved)).toUInt()

fun DhcpSetThreadOptions(Flags: UInt, Reserved: CValuesRef<*>?): UInt = memScoped { DhcpSetThreadOptions(Flags, Reserved?.getPointer(this)) }

fun DhcpGetThreadOptions(pFlags: CPointer<*>?, Reserved: CPointer<*>?): UInt = proc(procs, 110, "DHCPSAPI.dll", "DhcpGetThreadOptions").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pFlags), address(Reserved)).toUInt()

fun DhcpGetThreadOptions(pFlags: CValuesRef<*>?, Reserved: CValuesRef<*>?): UInt = memScoped { DhcpGetThreadOptions(pFlags?.getPointer(this), Reserved?.getPointer(this)) }

fun DhcpServerQueryAttribute(ServerIpAddr: CPointer<*>?, dwReserved: UInt, DhcpAttribId: UInt, pDhcpAttrib: CPointer<*>?): UInt = proc(procs, 111, "DHCPSAPI.dll", "DhcpServerQueryAttribute").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(ServerIpAddr), dwReserved.toInt(), DhcpAttribId.toInt(), address(pDhcpAttrib)).toUInt()

fun DhcpServerQueryAttribute(ServerIpAddr: CValuesRef<*>?, dwReserved: UInt, DhcpAttribId: UInt, pDhcpAttrib: CValuesRef<*>?): UInt = memScoped { DhcpServerQueryAttribute(ServerIpAddr?.getPointer(this), dwReserved, DhcpAttribId, pDhcpAttrib?.getPointer(this)) }

fun DhcpServerQueryAttributes(ServerIpAddr: CPointer<*>?, dwReserved: UInt, dwAttribCount: UInt, pDhcpAttribs: CPointer<*>?, pDhcpAttribArr: CPointer<*>?): UInt = proc(procs, 112, "DHCPSAPI.dll", "DhcpServerQueryAttributes").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(ServerIpAddr), dwReserved.toInt(), dwAttribCount.toInt(), address(pDhcpAttribs), address(pDhcpAttribArr)).toUInt()

fun DhcpServerQueryAttributes(ServerIpAddr: CValuesRef<*>?, dwReserved: UInt, dwAttribCount: UInt, pDhcpAttribs: CValuesRef<*>?, pDhcpAttribArr: CValuesRef<*>?): UInt = memScoped { DhcpServerQueryAttributes(ServerIpAddr?.getPointer(this), dwReserved, dwAttribCount, pDhcpAttribs?.getPointer(this), pDhcpAttribArr?.getPointer(this)) }

fun DhcpServerRedoAuthorization(ServerIpAddr: CPointer<*>?, dwReserved: UInt): UInt = proc(procs, 113, "DHCPSAPI.dll", "DhcpServerRedoAuthorization").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(ServerIpAddr), dwReserved.toInt()).toUInt()

fun DhcpServerRedoAuthorization(ServerIpAddr: CValuesRef<*>?, dwReserved: UInt): UInt = memScoped { DhcpServerRedoAuthorization(ServerIpAddr?.getPointer(this), dwReserved) }

fun DhcpAuditLogSetParams(ServerIpAddress: CPointer<*>?, Flags: UInt, AuditLogDir: CPointer<*>?, DiskCheckInterval: UInt, MaxLogFilesSize: UInt, MinSpaceOnDisk: UInt): UInt = proc(procs, 114, "DHCPSAPI.dll", "DhcpAuditLogSetParams").toCPointer<CFunction<(Long, Int, Long, Int, Int, Int) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), address(AuditLogDir), DiskCheckInterval.toInt(), MaxLogFilesSize.toInt(), MinSpaceOnDisk.toInt()).toUInt()

fun DhcpAuditLogSetParams(ServerIpAddress: CValuesRef<*>?, Flags: UInt, AuditLogDir: CValuesRef<*>?, DiskCheckInterval: UInt, MaxLogFilesSize: UInt, MinSpaceOnDisk: UInt): UInt = memScoped { DhcpAuditLogSetParams(ServerIpAddress?.getPointer(this), Flags, AuditLogDir?.getPointer(this), DiskCheckInterval, MaxLogFilesSize, MinSpaceOnDisk) }

fun DhcpAuditLogGetParams(ServerIpAddress: CPointer<*>?, Flags: UInt, AuditLogDir: CPointer<*>?, DiskCheckInterval: CPointer<*>?, MaxLogFilesSize: CPointer<*>?, MinSpaceOnDisk: CPointer<*>?): UInt = proc(procs, 115, "DHCPSAPI.dll", "DhcpAuditLogGetParams").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), address(AuditLogDir), address(DiskCheckInterval), address(MaxLogFilesSize), address(MinSpaceOnDisk)).toUInt()

fun DhcpAuditLogGetParams(ServerIpAddress: CValuesRef<*>?, Flags: UInt, AuditLogDir: CValuesRef<*>?, DiskCheckInterval: CValuesRef<*>?, MaxLogFilesSize: CValuesRef<*>?, MinSpaceOnDisk: CValuesRef<*>?): UInt = memScoped { DhcpAuditLogGetParams(ServerIpAddress?.getPointer(this), Flags, AuditLogDir?.getPointer(this), DiskCheckInterval?.getPointer(this), MaxLogFilesSize?.getPointer(this), MinSpaceOnDisk?.getPointer(this)) }

fun DhcpServerQueryDnsRegCredentials(ServerIpAddress: CPointer<*>?, UnameSize: UInt, Uname: CPointer<*>?, DomainSize: UInt, Domain: CPointer<*>?): UInt = proc(procs, 116, "DHCPSAPI.dll", "DhcpServerQueryDnsRegCredentials").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), UnameSize.toInt(), address(Uname), DomainSize.toInt(), address(Domain)).toUInt()

fun DhcpServerQueryDnsRegCredentials(ServerIpAddress: CValuesRef<*>?, UnameSize: UInt, Uname: CValuesRef<*>?, DomainSize: UInt, Domain: CValuesRef<*>?): UInt = memScoped { DhcpServerQueryDnsRegCredentials(ServerIpAddress?.getPointer(this), UnameSize, Uname?.getPointer(this), DomainSize, Domain?.getPointer(this)) }

fun DhcpServerSetDnsRegCredentials(ServerIpAddress: CPointer<*>?, Uname: CPointer<*>?, Domain: CPointer<*>?, Passwd: CPointer<*>?): UInt = proc(procs, 117, "DHCPSAPI.dll", "DhcpServerSetDnsRegCredentials").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), address(Uname), address(Domain), address(Passwd)).toUInt()

fun DhcpServerSetDnsRegCredentials(ServerIpAddress: CValuesRef<*>?, Uname: CValuesRef<*>?, Domain: CValuesRef<*>?, Passwd: CValuesRef<*>?): UInt = memScoped { DhcpServerSetDnsRegCredentials(ServerIpAddress?.getPointer(this), Uname?.getPointer(this), Domain?.getPointer(this), Passwd?.getPointer(this)) }

fun DhcpServerSetDnsRegCredentialsV5(ServerIpAddress: CPointer<*>?, Uname: CPointer<*>?, Domain: CPointer<*>?, Passwd: CPointer<*>?): UInt = proc(procs, 118, "DHCPSAPI.dll", "DhcpServerSetDnsRegCredentialsV5").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), address(Uname), address(Domain), address(Passwd)).toUInt()

fun DhcpServerSetDnsRegCredentialsV5(ServerIpAddress: CValuesRef<*>?, Uname: CValuesRef<*>?, Domain: CValuesRef<*>?, Passwd: CValuesRef<*>?): UInt = memScoped { DhcpServerSetDnsRegCredentialsV5(ServerIpAddress?.getPointer(this), Uname?.getPointer(this), Domain?.getPointer(this), Passwd?.getPointer(this)) }

fun DhcpServerBackupDatabase(ServerIpAddress: CPointer<*>?, Path: CPointer<*>?): UInt = proc(procs, 119, "DHCPSAPI.dll", "DhcpServerBackupDatabase").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(Path)).toUInt()

fun DhcpServerBackupDatabase(ServerIpAddress: CValuesRef<*>?, Path: CValuesRef<*>?): UInt = memScoped { DhcpServerBackupDatabase(ServerIpAddress?.getPointer(this), Path?.getPointer(this)) }

fun DhcpServerRestoreDatabase(ServerIpAddress: CPointer<*>?, Path: CPointer<*>?): UInt = proc(procs, 120, "DHCPSAPI.dll", "DhcpServerRestoreDatabase").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(Path)).toUInt()

fun DhcpServerRestoreDatabase(ServerIpAddress: CValuesRef<*>?, Path: CValuesRef<*>?): UInt = memScoped { DhcpServerRestoreDatabase(ServerIpAddress?.getPointer(this), Path?.getPointer(this)) }

fun DhcpServerSetConfigVQ(ServerIpAddress: CPointer<*>?, FieldsToSet: UInt, ConfigInfo: CPointer<*>?): UInt = proc(procs, 121, "DHCPSAPI.dll", "DhcpServerSetConfigVQ").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), FieldsToSet.toInt(), address(ConfigInfo)).toUInt()

fun DhcpServerSetConfigVQ(ServerIpAddress: CValuesRef<*>?, FieldsToSet: UInt, ConfigInfo: CValuesRef<*>?): UInt = memScoped { DhcpServerSetConfigVQ(ServerIpAddress?.getPointer(this), FieldsToSet, ConfigInfo?.getPointer(this)) }

fun DhcpServerGetConfigVQ(ServerIpAddress: CPointer<*>?, ConfigInfo: CPointer<*>?): UInt = proc(procs, 122, "DHCPSAPI.dll", "DhcpServerGetConfigVQ").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(ConfigInfo)).toUInt()

fun DhcpServerGetConfigVQ(ServerIpAddress: CValuesRef<*>?, ConfigInfo: CValuesRef<*>?): UInt = memScoped { DhcpServerGetConfigVQ(ServerIpAddress?.getPointer(this), ConfigInfo?.getPointer(this)) }

fun DhcpGetServerSpecificStrings(ServerIpAddress: CPointer<*>?, ServerSpecificStrings: CPointer<*>?): UInt = proc(procs, 123, "DHCPSAPI.dll", "DhcpGetServerSpecificStrings").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(ServerSpecificStrings)).toUInt()

fun DhcpGetServerSpecificStrings(ServerIpAddress: CValuesRef<*>?, ServerSpecificStrings: CValuesRef<*>?): UInt = memScoped { DhcpGetServerSpecificStrings(ServerIpAddress?.getPointer(this), ServerSpecificStrings?.getPointer(this)) }

fun DhcpServerAuditlogParamsFree(ConfigInfo: CPointer<*>?): Unit = proc(procs, 124, "DHCPSAPI.dll", "DhcpServerAuditlogParamsFree").toCPointer<CFunction<(Long) -> Unit>>()!!(address(ConfigInfo))

fun DhcpServerAuditlogParamsFree(ConfigInfo: CValuesRef<*>?): Unit = memScoped { DhcpServerAuditlogParamsFree(ConfigInfo?.getPointer(this)) }

fun DhcpCreateSubnetV6(ServerIpAddress: CPointer<*>?, SubnetAddress: CValue<DHCP_IPV6_ADDRESS>, SubnetInfo: CPointer<*>?): UInt = memScoped { proc(procs, 125, "DHCPSAPI.dll", "DhcpCreateSubnetV6").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), byValue(SubnetAddress.getPointer(this), sizeOf<DHCP_IPV6_ADDRESS>()), address(SubnetInfo)).toUInt() }

fun DhcpCreateSubnetV6(ServerIpAddress: CValuesRef<*>?, SubnetAddress: CValue<DHCP_IPV6_ADDRESS>, SubnetInfo: CValuesRef<*>?): UInt = memScoped { DhcpCreateSubnetV6(ServerIpAddress?.getPointer(this), SubnetAddress, SubnetInfo?.getPointer(this)) }

fun DhcpDeleteSubnetV6(ServerIpAddress: CPointer<*>?, SubnetAddress: CValue<DHCP_IPV6_ADDRESS>, ForceFlag: Int): UInt = memScoped { proc(procs, 126, "DHCPSAPI.dll", "DhcpDeleteSubnetV6").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(ServerIpAddress), byValue(SubnetAddress.getPointer(this), sizeOf<DHCP_IPV6_ADDRESS>()), ForceFlag).toUInt() }

fun DhcpDeleteSubnetV6(ServerIpAddress: CValuesRef<*>?, SubnetAddress: CValue<DHCP_IPV6_ADDRESS>, ForceFlag: Int): UInt = memScoped { DhcpDeleteSubnetV6(ServerIpAddress?.getPointer(this), SubnetAddress, ForceFlag) }

fun DhcpEnumSubnetsV6(ServerIpAddress: CPointer<*>?, ResumeHandle: CPointer<*>?, PreferredMaximum: UInt, EnumInfo: CPointer<*>?, ElementsRead: CPointer<*>?, ElementsTotal: CPointer<*>?): UInt = proc(procs, 127, "DHCPSAPI.dll", "DhcpEnumSubnetsV6").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), address(ResumeHandle), PreferredMaximum.toInt(), address(EnumInfo), address(ElementsRead), address(ElementsTotal)).toUInt()

fun DhcpEnumSubnetsV6(ServerIpAddress: CValuesRef<*>?, ResumeHandle: CValuesRef<*>?, PreferredMaximum: UInt, EnumInfo: CValuesRef<*>?, ElementsRead: CValuesRef<*>?, ElementsTotal: CValuesRef<*>?): UInt = memScoped { DhcpEnumSubnetsV6(ServerIpAddress?.getPointer(this), ResumeHandle?.getPointer(this), PreferredMaximum, EnumInfo?.getPointer(this), ElementsRead?.getPointer(this), ElementsTotal?.getPointer(this)) }

fun DhcpAddSubnetElementV6(ServerIpAddress: CPointer<*>?, SubnetAddress: CValue<DHCP_IPV6_ADDRESS>, AddElementInfo: CPointer<*>?): UInt = memScoped { proc(procs, 128, "DHCPSAPI.dll", "DhcpAddSubnetElementV6").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), byValue(SubnetAddress.getPointer(this), sizeOf<DHCP_IPV6_ADDRESS>()), address(AddElementInfo)).toUInt() }

fun DhcpAddSubnetElementV6(ServerIpAddress: CValuesRef<*>?, SubnetAddress: CValue<DHCP_IPV6_ADDRESS>, AddElementInfo: CValuesRef<*>?): UInt = memScoped { DhcpAddSubnetElementV6(ServerIpAddress?.getPointer(this), SubnetAddress, AddElementInfo?.getPointer(this)) }

fun DhcpRemoveSubnetElementV6(ServerIpAddress: CPointer<*>?, SubnetAddress: CValue<DHCP_IPV6_ADDRESS>, RemoveElementInfo: CPointer<*>?, ForceFlag: Int): UInt = memScoped { proc(procs, 129, "DHCPSAPI.dll", "DhcpRemoveSubnetElementV6").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(ServerIpAddress), byValue(SubnetAddress.getPointer(this), sizeOf<DHCP_IPV6_ADDRESS>()), address(RemoveElementInfo), ForceFlag).toUInt() }

fun DhcpRemoveSubnetElementV6(ServerIpAddress: CValuesRef<*>?, SubnetAddress: CValue<DHCP_IPV6_ADDRESS>, RemoveElementInfo: CValuesRef<*>?, ForceFlag: Int): UInt = memScoped { DhcpRemoveSubnetElementV6(ServerIpAddress?.getPointer(this), SubnetAddress, RemoveElementInfo?.getPointer(this), ForceFlag) }

fun DhcpEnumSubnetElementsV6(ServerIpAddress: CPointer<*>?, SubnetAddress: CValue<DHCP_IPV6_ADDRESS>, EnumElementType: Int, ResumeHandle: CPointer<*>?, PreferredMaximum: UInt, EnumElementInfo: CPointer<*>?, ElementsRead: CPointer<*>?, ElementsTotal: CPointer<*>?): UInt = memScoped { proc(procs, 130, "DHCPSAPI.dll", "DhcpEnumSubnetElementsV6").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), byValue(SubnetAddress.getPointer(this), sizeOf<DHCP_IPV6_ADDRESS>()), EnumElementType, address(ResumeHandle), PreferredMaximum.toInt(), address(EnumElementInfo), address(ElementsRead), address(ElementsTotal)).toUInt() }

fun DhcpEnumSubnetElementsV6(ServerIpAddress: CValuesRef<*>?, SubnetAddress: CValue<DHCP_IPV6_ADDRESS>, EnumElementType: Int, ResumeHandle: CValuesRef<*>?, PreferredMaximum: UInt, EnumElementInfo: CValuesRef<*>?, ElementsRead: CValuesRef<*>?, ElementsTotal: CValuesRef<*>?): UInt = memScoped { DhcpEnumSubnetElementsV6(ServerIpAddress?.getPointer(this), SubnetAddress, EnumElementType, ResumeHandle?.getPointer(this), PreferredMaximum, EnumElementInfo?.getPointer(this), ElementsRead?.getPointer(this), ElementsTotal?.getPointer(this)) }

fun DhcpGetSubnetInfoV6(ServerIpAddress: CPointer<*>?, SubnetAddress: CValue<DHCP_IPV6_ADDRESS>, SubnetInfo: CPointer<*>?): UInt = memScoped { proc(procs, 131, "DHCPSAPI.dll", "DhcpGetSubnetInfoV6").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), byValue(SubnetAddress.getPointer(this), sizeOf<DHCP_IPV6_ADDRESS>()), address(SubnetInfo)).toUInt() }

fun DhcpGetSubnetInfoV6(ServerIpAddress: CValuesRef<*>?, SubnetAddress: CValue<DHCP_IPV6_ADDRESS>, SubnetInfo: CValuesRef<*>?): UInt = memScoped { DhcpGetSubnetInfoV6(ServerIpAddress?.getPointer(this), SubnetAddress, SubnetInfo?.getPointer(this)) }

fun DhcpEnumSubnetClientsV6(ServerIpAddress: CPointer<*>?, SubnetAddress: CValue<DHCP_IPV6_ADDRESS>, ResumeHandle: CPointer<*>?, PreferredMaximum: UInt, ClientInfo: CPointer<*>?, ClientsRead: CPointer<*>?, ClientsTotal: CPointer<*>?): UInt = memScoped { proc(procs, 132, "DHCPSAPI.dll", "DhcpEnumSubnetClientsV6").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), byValue(SubnetAddress.getPointer(this), sizeOf<DHCP_IPV6_ADDRESS>()), address(ResumeHandle), PreferredMaximum.toInt(), address(ClientInfo), address(ClientsRead), address(ClientsTotal)).toUInt() }

fun DhcpEnumSubnetClientsV6(ServerIpAddress: CValuesRef<*>?, SubnetAddress: CValue<DHCP_IPV6_ADDRESS>, ResumeHandle: CValuesRef<*>?, PreferredMaximum: UInt, ClientInfo: CValuesRef<*>?, ClientsRead: CValuesRef<*>?, ClientsTotal: CValuesRef<*>?): UInt = memScoped { DhcpEnumSubnetClientsV6(ServerIpAddress?.getPointer(this), SubnetAddress, ResumeHandle?.getPointer(this), PreferredMaximum, ClientInfo?.getPointer(this), ClientsRead?.getPointer(this), ClientsTotal?.getPointer(this)) }

fun DhcpServerGetConfigV6(ServerIpAddress: CPointer<*>?, ScopeInfo: CPointer<*>?, ConfigInfo: CPointer<*>?): UInt = proc(procs, 133, "DHCPSAPI.dll", "DhcpServerGetConfigV6").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), address(ScopeInfo), address(ConfigInfo)).toUInt()

fun DhcpServerGetConfigV6(ServerIpAddress: CValuesRef<*>?, ScopeInfo: CValuesRef<*>?, ConfigInfo: CValuesRef<*>?): UInt = memScoped { DhcpServerGetConfigV6(ServerIpAddress?.getPointer(this), ScopeInfo?.getPointer(this), ConfigInfo?.getPointer(this)) }

fun DhcpServerSetConfigV6(ServerIpAddress: CPointer<*>?, ScopeInfo: CPointer<*>?, FieldsToSet: UInt, ConfigInfo: CPointer<*>?): UInt = proc(procs, 134, "DHCPSAPI.dll", "DhcpServerSetConfigV6").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), address(ScopeInfo), FieldsToSet.toInt(), address(ConfigInfo)).toUInt()

fun DhcpServerSetConfigV6(ServerIpAddress: CValuesRef<*>?, ScopeInfo: CValuesRef<*>?, FieldsToSet: UInt, ConfigInfo: CValuesRef<*>?): UInt = memScoped { DhcpServerSetConfigV6(ServerIpAddress?.getPointer(this), ScopeInfo?.getPointer(this), FieldsToSet, ConfigInfo?.getPointer(this)) }

fun DhcpSetSubnetInfoV6(ServerIpAddress: CPointer<*>?, SubnetAddress: CValue<DHCP_IPV6_ADDRESS>, SubnetInfo: CPointer<*>?): UInt = memScoped { proc(procs, 135, "DHCPSAPI.dll", "DhcpSetSubnetInfoV6").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), byValue(SubnetAddress.getPointer(this), sizeOf<DHCP_IPV6_ADDRESS>()), address(SubnetInfo)).toUInt() }

fun DhcpSetSubnetInfoV6(ServerIpAddress: CValuesRef<*>?, SubnetAddress: CValue<DHCP_IPV6_ADDRESS>, SubnetInfo: CValuesRef<*>?): UInt = memScoped { DhcpSetSubnetInfoV6(ServerIpAddress?.getPointer(this), SubnetAddress, SubnetInfo?.getPointer(this)) }

fun DhcpGetMibInfoV6(ServerIpAddress: CPointer<*>?, MibInfo: CPointer<*>?): UInt = proc(procs, 136, "DHCPSAPI.dll", "DhcpGetMibInfoV6").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(MibInfo)).toUInt()

fun DhcpGetMibInfoV6(ServerIpAddress: CValuesRef<*>?, MibInfo: CValuesRef<*>?): UInt = memScoped { DhcpGetMibInfoV6(ServerIpAddress?.getPointer(this), MibInfo?.getPointer(this)) }

fun DhcpGetServerBindingInfoV6(ServerIpAddress: CPointer<*>?, Flags: UInt, BindElementsInfo: CPointer<*>?): UInt = proc(procs, 137, "DHCPSAPI.dll", "DhcpGetServerBindingInfoV6").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), address(BindElementsInfo)).toUInt()

fun DhcpGetServerBindingInfoV6(ServerIpAddress: CValuesRef<*>?, Flags: UInt, BindElementsInfo: CValuesRef<*>?): UInt = memScoped { DhcpGetServerBindingInfoV6(ServerIpAddress?.getPointer(this), Flags, BindElementsInfo?.getPointer(this)) }

fun DhcpSetServerBindingInfoV6(ServerIpAddress: CPointer<*>?, Flags: UInt, BindElementInfo: CPointer<*>?): UInt = proc(procs, 138, "DHCPSAPI.dll", "DhcpSetServerBindingInfoV6").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), address(BindElementInfo)).toUInt()

fun DhcpSetServerBindingInfoV6(ServerIpAddress: CValuesRef<*>?, Flags: UInt, BindElementInfo: CValuesRef<*>?): UInt = memScoped { DhcpSetServerBindingInfoV6(ServerIpAddress?.getPointer(this), Flags, BindElementInfo?.getPointer(this)) }

fun DhcpSetClientInfoV6(ServerIpAddress: CPointer<*>?, ClientInfo: CPointer<*>?): UInt = proc(procs, 139, "DHCPSAPI.dll", "DhcpSetClientInfoV6").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(ClientInfo)).toUInt()

fun DhcpSetClientInfoV6(ServerIpAddress: CValuesRef<*>?, ClientInfo: CValuesRef<*>?): UInt = memScoped { DhcpSetClientInfoV6(ServerIpAddress?.getPointer(this), ClientInfo?.getPointer(this)) }

fun DhcpGetClientInfoV6(ServerIpAddress: CPointer<*>?, SearchInfo: CPointer<*>?, ClientInfo: CPointer<*>?): UInt = proc(procs, 140, "DHCPSAPI.dll", "DhcpGetClientInfoV6").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), address(SearchInfo), address(ClientInfo)).toUInt()

fun DhcpGetClientInfoV6(ServerIpAddress: CValuesRef<*>?, SearchInfo: CValuesRef<*>?, ClientInfo: CValuesRef<*>?): UInt = memScoped { DhcpGetClientInfoV6(ServerIpAddress?.getPointer(this), SearchInfo?.getPointer(this), ClientInfo?.getPointer(this)) }

fun DhcpDeleteClientInfoV6(ServerIpAddress: CPointer<*>?, ClientInfo: CPointer<*>?): UInt = proc(procs, 141, "DHCPSAPI.dll", "DhcpDeleteClientInfoV6").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(ClientInfo)).toUInt()

fun DhcpDeleteClientInfoV6(ServerIpAddress: CValuesRef<*>?, ClientInfo: CValuesRef<*>?): UInt = memScoped { DhcpDeleteClientInfoV6(ServerIpAddress?.getPointer(this), ClientInfo?.getPointer(this)) }

fun DhcpCreateClassV6(ServerIpAddress: CPointer<*>?, ReservedMustBeZero: UInt, ClassInfo: CPointer<*>?): UInt = proc(procs, 142, "DHCPSAPI.dll", "DhcpCreateClassV6").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), ReservedMustBeZero.toInt(), address(ClassInfo)).toUInt()

fun DhcpCreateClassV6(ServerIpAddress: CValuesRef<*>?, ReservedMustBeZero: UInt, ClassInfo: CValuesRef<*>?): UInt = memScoped { DhcpCreateClassV6(ServerIpAddress?.getPointer(this), ReservedMustBeZero, ClassInfo?.getPointer(this)) }

fun DhcpModifyClassV6(ServerIpAddress: CPointer<*>?, ReservedMustBeZero: UInt, ClassInfo: CPointer<*>?): UInt = proc(procs, 143, "DHCPSAPI.dll", "DhcpModifyClassV6").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), ReservedMustBeZero.toInt(), address(ClassInfo)).toUInt()

fun DhcpModifyClassV6(ServerIpAddress: CValuesRef<*>?, ReservedMustBeZero: UInt, ClassInfo: CValuesRef<*>?): UInt = memScoped { DhcpModifyClassV6(ServerIpAddress?.getPointer(this), ReservedMustBeZero, ClassInfo?.getPointer(this)) }

fun DhcpDeleteClassV6(ServerIpAddress: CPointer<*>?, ReservedMustBeZero: UInt, ClassName: CPointer<*>?): UInt = proc(procs, 144, "DHCPSAPI.dll", "DhcpDeleteClassV6").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), ReservedMustBeZero.toInt(), address(ClassName)).toUInt()

fun DhcpDeleteClassV6(ServerIpAddress: CValuesRef<*>?, ReservedMustBeZero: UInt, ClassName: CValuesRef<*>?): UInt = memScoped { DhcpDeleteClassV6(ServerIpAddress?.getPointer(this), ReservedMustBeZero, ClassName?.getPointer(this)) }

fun DhcpEnumClassesV6(ServerIpAddress: CPointer<*>?, ReservedMustBeZero: UInt, ResumeHandle: CPointer<*>?, PreferredMaximum: UInt, ClassInfoArray: CPointer<*>?, nRead: CPointer<*>?, nTotal: CPointer<*>?): UInt = proc(procs, 145, "DHCPSAPI.dll", "DhcpEnumClassesV6").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), ReservedMustBeZero.toInt(), address(ResumeHandle), PreferredMaximum.toInt(), address(ClassInfoArray), address(nRead), address(nTotal)).toUInt()

fun DhcpEnumClassesV6(ServerIpAddress: CValuesRef<*>?, ReservedMustBeZero: UInt, ResumeHandle: CValuesRef<*>?, PreferredMaximum: UInt, ClassInfoArray: CValuesRef<*>?, nRead: CValuesRef<*>?, nTotal: CValuesRef<*>?): UInt = memScoped { DhcpEnumClassesV6(ServerIpAddress?.getPointer(this), ReservedMustBeZero, ResumeHandle?.getPointer(this), PreferredMaximum, ClassInfoArray?.getPointer(this), nRead?.getPointer(this), nTotal?.getPointer(this)) }

fun DhcpSetSubnetDelayOffer(ServerIpAddress: CPointer<*>?, SubnetAddress: UInt, TimeDelayInMilliseconds: UShort): UInt = proc(procs, 146, "DHCPSAPI.dll", "DhcpSetSubnetDelayOffer").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(ServerIpAddress), SubnetAddress.toInt(), TimeDelayInMilliseconds.toInt()).toUInt()

fun DhcpSetSubnetDelayOffer(ServerIpAddress: CValuesRef<*>?, SubnetAddress: UInt, TimeDelayInMilliseconds: UShort): UInt = memScoped { DhcpSetSubnetDelayOffer(ServerIpAddress?.getPointer(this), SubnetAddress, TimeDelayInMilliseconds) }

fun DhcpGetSubnetDelayOffer(ServerIpAddress: CPointer<*>?, SubnetAddress: UInt, TimeDelayInMilliseconds: CPointer<*>?): UInt = proc(procs, 147, "DHCPSAPI.dll", "DhcpGetSubnetDelayOffer").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), SubnetAddress.toInt(), address(TimeDelayInMilliseconds)).toUInt()

fun DhcpGetSubnetDelayOffer(ServerIpAddress: CValuesRef<*>?, SubnetAddress: UInt, TimeDelayInMilliseconds: CValuesRef<*>?): UInt = memScoped { DhcpGetSubnetDelayOffer(ServerIpAddress?.getPointer(this), SubnetAddress, TimeDelayInMilliseconds?.getPointer(this)) }

fun DhcpGetMibInfoV5(ServerIpAddress: CPointer<*>?, MibInfo: CPointer<*>?): UInt = proc(procs, 148, "DHCPSAPI.dll", "DhcpGetMibInfoV5").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(MibInfo)).toUInt()

fun DhcpGetMibInfoV5(ServerIpAddress: CValuesRef<*>?, MibInfo: CValuesRef<*>?): UInt = memScoped { DhcpGetMibInfoV5(ServerIpAddress?.getPointer(this), MibInfo?.getPointer(this)) }

fun DhcpAddSecurityGroup(pServer: CPointer<*>?): UInt = proc(procs, 149, "DHCPSAPI.dll", "DhcpAddSecurityGroup").toCPointer<CFunction<(Long) -> Int>>()!!(address(pServer)).toUInt()

fun DhcpAddSecurityGroup(pServer: CValuesRef<*>?): UInt = memScoped { DhcpAddSecurityGroup(pServer?.getPointer(this)) }

fun DhcpV4GetOptionValue(ServerIpAddress: CPointer<*>?, Flags: UInt, OptionID: UInt, PolicyName: CPointer<*>?, VendorName: CPointer<*>?, ScopeInfo: CPointer<*>?, OptionValue: CPointer<*>?): UInt = proc(procs, 150, "DHCPSAPI.dll", "DhcpV4GetOptionValue").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), OptionID.toInt(), address(PolicyName), address(VendorName), address(ScopeInfo), address(OptionValue)).toUInt()

fun DhcpV4GetOptionValue(ServerIpAddress: CValuesRef<*>?, Flags: UInt, OptionID: UInt, PolicyName: CValuesRef<*>?, VendorName: CValuesRef<*>?, ScopeInfo: CValuesRef<*>?, OptionValue: CValuesRef<*>?): UInt = memScoped { DhcpV4GetOptionValue(ServerIpAddress?.getPointer(this), Flags, OptionID, PolicyName?.getPointer(this), VendorName?.getPointer(this), ScopeInfo?.getPointer(this), OptionValue?.getPointer(this)) }

fun DhcpV4SetOptionValue(ServerIpAddress: CPointer<*>?, Flags: UInt, OptionId: UInt, PolicyName: CPointer<*>?, VendorName: CPointer<*>?, ScopeInfo: CPointer<*>?, OptionValue: CPointer<*>?): UInt = proc(procs, 151, "DHCPSAPI.dll", "DhcpV4SetOptionValue").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), OptionId.toInt(), address(PolicyName), address(VendorName), address(ScopeInfo), address(OptionValue)).toUInt()

fun DhcpV4SetOptionValue(ServerIpAddress: CValuesRef<*>?, Flags: UInt, OptionId: UInt, PolicyName: CValuesRef<*>?, VendorName: CValuesRef<*>?, ScopeInfo: CValuesRef<*>?, OptionValue: CValuesRef<*>?): UInt = memScoped { DhcpV4SetOptionValue(ServerIpAddress?.getPointer(this), Flags, OptionId, PolicyName?.getPointer(this), VendorName?.getPointer(this), ScopeInfo?.getPointer(this), OptionValue?.getPointer(this)) }

fun DhcpV4SetOptionValues(ServerIpAddress: CPointer<*>?, Flags: UInt, PolicyName: CPointer<*>?, VendorName: CPointer<*>?, ScopeInfo: CPointer<*>?, OptionValues: CPointer<*>?): UInt = proc(procs, 152, "DHCPSAPI.dll", "DhcpV4SetOptionValues").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), address(PolicyName), address(VendorName), address(ScopeInfo), address(OptionValues)).toUInt()

fun DhcpV4SetOptionValues(ServerIpAddress: CValuesRef<*>?, Flags: UInt, PolicyName: CValuesRef<*>?, VendorName: CValuesRef<*>?, ScopeInfo: CValuesRef<*>?, OptionValues: CValuesRef<*>?): UInt = memScoped { DhcpV4SetOptionValues(ServerIpAddress?.getPointer(this), Flags, PolicyName?.getPointer(this), VendorName?.getPointer(this), ScopeInfo?.getPointer(this), OptionValues?.getPointer(this)) }

fun DhcpV4RemoveOptionValue(ServerIpAddress: CPointer<*>?, Flags: UInt, OptionID: UInt, PolicyName: CPointer<*>?, VendorName: CPointer<*>?, ScopeInfo: CPointer<*>?): UInt = proc(procs, 153, "DHCPSAPI.dll", "DhcpV4RemoveOptionValue").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), OptionID.toInt(), address(PolicyName), address(VendorName), address(ScopeInfo)).toUInt()

fun DhcpV4RemoveOptionValue(ServerIpAddress: CValuesRef<*>?, Flags: UInt, OptionID: UInt, PolicyName: CValuesRef<*>?, VendorName: CValuesRef<*>?, ScopeInfo: CValuesRef<*>?): UInt = memScoped { DhcpV4RemoveOptionValue(ServerIpAddress?.getPointer(this), Flags, OptionID, PolicyName?.getPointer(this), VendorName?.getPointer(this), ScopeInfo?.getPointer(this)) }

fun DhcpV4GetAllOptionValues(ServerIpAddress: CPointer<*>?, Flags: UInt, ScopeInfo: CPointer<*>?, Values: CPointer<*>?): UInt = proc(procs, 154, "DHCPSAPI.dll", "DhcpV4GetAllOptionValues").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), address(ScopeInfo), address(Values)).toUInt()

fun DhcpV4GetAllOptionValues(ServerIpAddress: CValuesRef<*>?, Flags: UInt, ScopeInfo: CValuesRef<*>?, Values: CValuesRef<*>?): UInt = memScoped { DhcpV4GetAllOptionValues(ServerIpAddress?.getPointer(this), Flags, ScopeInfo?.getPointer(this), Values?.getPointer(this)) }

fun DhcpV4FailoverCreateRelationship(ServerIpAddress: CPointer<*>?, pRelationship: CPointer<*>?): UInt = proc(procs, 155, "DHCPSAPI.dll", "DhcpV4FailoverCreateRelationship").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(pRelationship)).toUInt()

fun DhcpV4FailoverCreateRelationship(ServerIpAddress: CValuesRef<*>?, pRelationship: CValuesRef<*>?): UInt = memScoped { DhcpV4FailoverCreateRelationship(ServerIpAddress?.getPointer(this), pRelationship?.getPointer(this)) }

fun DhcpV4FailoverSetRelationship(ServerIpAddress: CPointer<*>?, Flags: UInt, pRelationship: CPointer<*>?): UInt = proc(procs, 156, "DHCPSAPI.dll", "DhcpV4FailoverSetRelationship").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), Flags.toInt(), address(pRelationship)).toUInt()

fun DhcpV4FailoverSetRelationship(ServerIpAddress: CValuesRef<*>?, Flags: UInt, pRelationship: CValuesRef<*>?): UInt = memScoped { DhcpV4FailoverSetRelationship(ServerIpAddress?.getPointer(this), Flags, pRelationship?.getPointer(this)) }

fun DhcpV4FailoverDeleteRelationship(ServerIpAddress: CPointer<*>?, pRelationshipName: CPointer<*>?): UInt = proc(procs, 157, "DHCPSAPI.dll", "DhcpV4FailoverDeleteRelationship").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(pRelationshipName)).toUInt()

fun DhcpV4FailoverDeleteRelationship(ServerIpAddress: CValuesRef<*>?, pRelationshipName: CValuesRef<*>?): UInt = memScoped { DhcpV4FailoverDeleteRelationship(ServerIpAddress?.getPointer(this), pRelationshipName?.getPointer(this)) }

fun DhcpV4FailoverGetRelationship(ServerIpAddress: CPointer<*>?, pRelationshipName: CPointer<*>?, pRelationship: CPointer<*>?): UInt = proc(procs, 158, "DHCPSAPI.dll", "DhcpV4FailoverGetRelationship").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), address(pRelationshipName), address(pRelationship)).toUInt()

fun DhcpV4FailoverGetRelationship(ServerIpAddress: CValuesRef<*>?, pRelationshipName: CValuesRef<*>?, pRelationship: CValuesRef<*>?): UInt = memScoped { DhcpV4FailoverGetRelationship(ServerIpAddress?.getPointer(this), pRelationshipName?.getPointer(this), pRelationship?.getPointer(this)) }

fun DhcpV4FailoverEnumRelationship(ServerIpAddress: CPointer<*>?, ResumeHandle: CPointer<*>?, PreferredMaximum: UInt, pRelationship: CPointer<*>?, RelationshipRead: CPointer<*>?, RelationshipTotal: CPointer<*>?): UInt = proc(procs, 159, "DHCPSAPI.dll", "DhcpV4FailoverEnumRelationship").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), address(ResumeHandle), PreferredMaximum.toInt(), address(pRelationship), address(RelationshipRead), address(RelationshipTotal)).toUInt()

fun DhcpV4FailoverEnumRelationship(ServerIpAddress: CValuesRef<*>?, ResumeHandle: CValuesRef<*>?, PreferredMaximum: UInt, pRelationship: CValuesRef<*>?, RelationshipRead: CValuesRef<*>?, RelationshipTotal: CValuesRef<*>?): UInt = memScoped { DhcpV4FailoverEnumRelationship(ServerIpAddress?.getPointer(this), ResumeHandle?.getPointer(this), PreferredMaximum, pRelationship?.getPointer(this), RelationshipRead?.getPointer(this), RelationshipTotal?.getPointer(this)) }

fun DhcpV4FailoverAddScopeToRelationship(ServerIpAddress: CPointer<*>?, pRelationship: CPointer<*>?): UInt = proc(procs, 160, "DHCPSAPI.dll", "DhcpV4FailoverAddScopeToRelationship").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(pRelationship)).toUInt()

fun DhcpV4FailoverAddScopeToRelationship(ServerIpAddress: CValuesRef<*>?, pRelationship: CValuesRef<*>?): UInt = memScoped { DhcpV4FailoverAddScopeToRelationship(ServerIpAddress?.getPointer(this), pRelationship?.getPointer(this)) }

fun DhcpV4FailoverDeleteScopeFromRelationship(ServerIpAddress: CPointer<*>?, pRelationship: CPointer<*>?): UInt = proc(procs, 161, "DHCPSAPI.dll", "DhcpV4FailoverDeleteScopeFromRelationship").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(pRelationship)).toUInt()

fun DhcpV4FailoverDeleteScopeFromRelationship(ServerIpAddress: CValuesRef<*>?, pRelationship: CValuesRef<*>?): UInt = memScoped { DhcpV4FailoverDeleteScopeFromRelationship(ServerIpAddress?.getPointer(this), pRelationship?.getPointer(this)) }

fun DhcpV4FailoverGetScopeRelationship(ServerIpAddress: CPointer<*>?, ScopeId: UInt, pRelationship: CPointer<*>?): UInt = proc(procs, 162, "DHCPSAPI.dll", "DhcpV4FailoverGetScopeRelationship").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), ScopeId.toInt(), address(pRelationship)).toUInt()

fun DhcpV4FailoverGetScopeRelationship(ServerIpAddress: CValuesRef<*>?, ScopeId: UInt, pRelationship: CValuesRef<*>?): UInt = memScoped { DhcpV4FailoverGetScopeRelationship(ServerIpAddress?.getPointer(this), ScopeId, pRelationship?.getPointer(this)) }

fun DhcpV4FailoverGetScopeStatistics(ServerIpAddress: CPointer<*>?, ScopeId: UInt, pStats: CPointer<*>?): UInt = proc(procs, 163, "DHCPSAPI.dll", "DhcpV4FailoverGetScopeStatistics").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), ScopeId.toInt(), address(pStats)).toUInt()

fun DhcpV4FailoverGetScopeStatistics(ServerIpAddress: CValuesRef<*>?, ScopeId: UInt, pStats: CValuesRef<*>?): UInt = memScoped { DhcpV4FailoverGetScopeStatistics(ServerIpAddress?.getPointer(this), ScopeId, pStats?.getPointer(this)) }

fun DhcpV4FailoverGetClientInfo(ServerIpAddress: CPointer<*>?, SearchInfo: CPointer<*>?, ClientInfo: CPointer<*>?): UInt = proc(procs, 164, "DHCPSAPI.dll", "DhcpV4FailoverGetClientInfo").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), address(SearchInfo), address(ClientInfo)).toUInt()

fun DhcpV4FailoverGetClientInfo(ServerIpAddress: CValuesRef<*>?, SearchInfo: CValuesRef<*>?, ClientInfo: CValuesRef<*>?): UInt = memScoped { DhcpV4FailoverGetClientInfo(ServerIpAddress?.getPointer(this), SearchInfo?.getPointer(this), ClientInfo?.getPointer(this)) }

fun DhcpV4FailoverGetSystemTime(ServerIpAddress: CPointer<*>?, pTime: CPointer<*>?, pMaxAllowedDeltaTime: CPointer<*>?): UInt = proc(procs, 165, "DHCPSAPI.dll", "DhcpV4FailoverGetSystemTime").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), address(pTime), address(pMaxAllowedDeltaTime)).toUInt()

fun DhcpV4FailoverGetSystemTime(ServerIpAddress: CValuesRef<*>?, pTime: CValuesRef<*>?, pMaxAllowedDeltaTime: CValuesRef<*>?): UInt = memScoped { DhcpV4FailoverGetSystemTime(ServerIpAddress?.getPointer(this), pTime?.getPointer(this), pMaxAllowedDeltaTime?.getPointer(this)) }

fun DhcpV4FailoverGetAddressStatus(ServerIpAddress: CPointer<*>?, SubnetAddress: UInt, pStatus: CPointer<*>?): UInt = proc(procs, 166, "DHCPSAPI.dll", "DhcpV4FailoverGetAddressStatus").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), SubnetAddress.toInt(), address(pStatus)).toUInt()

fun DhcpV4FailoverGetAddressStatus(ServerIpAddress: CValuesRef<*>?, SubnetAddress: UInt, pStatus: CValuesRef<*>?): UInt = memScoped { DhcpV4FailoverGetAddressStatus(ServerIpAddress?.getPointer(this), SubnetAddress, pStatus?.getPointer(this)) }

fun DhcpV4FailoverTriggerAddrAllocation(ServerIpAddress: CPointer<*>?, pFailRelName: CPointer<*>?): UInt = proc(procs, 167, "DHCPSAPI.dll", "DhcpV4FailoverTriggerAddrAllocation").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(pFailRelName)).toUInt()

fun DhcpV4FailoverTriggerAddrAllocation(ServerIpAddress: CValuesRef<*>?, pFailRelName: CValuesRef<*>?): UInt = memScoped { DhcpV4FailoverTriggerAddrAllocation(ServerIpAddress?.getPointer(this), pFailRelName?.getPointer(this)) }

fun DhcpHlprCreateV4Policy(PolicyName: CPointer<*>?, fGlobalPolicy: Int, Subnet: UInt, ProcessingOrder: UInt, RootOperator: Int, Description: CPointer<*>?, Enabled: Int, Policy: CPointer<*>?): UInt = proc(procs, 168, "DHCPSAPI.dll", "DhcpHlprCreateV4Policy").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long, Int, Long) -> Int>>()!!(address(PolicyName), fGlobalPolicy, Subnet.toInt(), ProcessingOrder.toInt(), RootOperator, address(Description), Enabled, address(Policy)).toUInt()

fun DhcpHlprCreateV4Policy(PolicyName: CValuesRef<*>?, fGlobalPolicy: Int, Subnet: UInt, ProcessingOrder: UInt, RootOperator: Int, Description: CValuesRef<*>?, Enabled: Int, Policy: CValuesRef<*>?): UInt = memScoped { DhcpHlprCreateV4Policy(PolicyName?.getPointer(this), fGlobalPolicy, Subnet, ProcessingOrder, RootOperator, Description?.getPointer(this), Enabled, Policy?.getPointer(this)) }

fun DhcpHlprCreateV4PolicyEx(PolicyName: CPointer<*>?, fGlobalPolicy: Int, Subnet: UInt, ProcessingOrder: UInt, RootOperator: Int, Description: CPointer<*>?, Enabled: Int, Policy: CPointer<*>?): UInt = proc(procs, 169, "DHCPSAPI.dll", "DhcpHlprCreateV4PolicyEx").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long, Int, Long) -> Int>>()!!(address(PolicyName), fGlobalPolicy, Subnet.toInt(), ProcessingOrder.toInt(), RootOperator, address(Description), Enabled, address(Policy)).toUInt()

fun DhcpHlprCreateV4PolicyEx(PolicyName: CValuesRef<*>?, fGlobalPolicy: Int, Subnet: UInt, ProcessingOrder: UInt, RootOperator: Int, Description: CValuesRef<*>?, Enabled: Int, Policy: CValuesRef<*>?): UInt = memScoped { DhcpHlprCreateV4PolicyEx(PolicyName?.getPointer(this), fGlobalPolicy, Subnet, ProcessingOrder, RootOperator, Description?.getPointer(this), Enabled, Policy?.getPointer(this)) }

fun DhcpHlprAddV4PolicyExpr(Policy: CPointer<*>?, ParentExpr: UInt, Operator: Int, ExprIndex: CPointer<*>?): UInt = proc(procs, 170, "DHCPSAPI.dll", "DhcpHlprAddV4PolicyExpr").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(Policy), ParentExpr.toInt(), Operator, address(ExprIndex)).toUInt()

fun DhcpHlprAddV4PolicyExpr(Policy: CValuesRef<*>?, ParentExpr: UInt, Operator: Int, ExprIndex: CValuesRef<*>?): UInt = memScoped { DhcpHlprAddV4PolicyExpr(Policy?.getPointer(this), ParentExpr, Operator, ExprIndex?.getPointer(this)) }

fun DhcpHlprAddV4PolicyCondition(Policy: CPointer<*>?, ParentExpr: UInt, Type: Int, OptionID: UInt, SubOptionID: UInt, VendorName: CPointer<*>?, Operator: Int, Value: CPointer<*>?, ValueLength: UInt, ConditionIndex: CPointer<*>?): UInt = proc(procs, 171, "DHCPSAPI.dll", "DhcpHlprAddV4PolicyCondition").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(Policy), ParentExpr.toInt(), Type, OptionID.toInt(), SubOptionID.toInt(), address(VendorName), Operator, address(Value), ValueLength.toInt(), address(ConditionIndex)).toUInt()

fun DhcpHlprAddV4PolicyCondition(Policy: CValuesRef<*>?, ParentExpr: UInt, Type: Int, OptionID: UInt, SubOptionID: UInt, VendorName: CValuesRef<*>?, Operator: Int, Value: CValuesRef<*>?, ValueLength: UInt, ConditionIndex: CValuesRef<*>?): UInt = memScoped { DhcpHlprAddV4PolicyCondition(Policy?.getPointer(this), ParentExpr, Type, OptionID, SubOptionID, VendorName?.getPointer(this), Operator, Value?.getPointer(this), ValueLength, ConditionIndex?.getPointer(this)) }

fun DhcpHlprAddV4PolicyRange(Policy: CPointer<*>?, Range: CPointer<*>?): UInt = proc(procs, 172, "DHCPSAPI.dll", "DhcpHlprAddV4PolicyRange").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Policy), address(Range)).toUInt()

fun DhcpHlprAddV4PolicyRange(Policy: CValuesRef<*>?, Range: CValuesRef<*>?): UInt = memScoped { DhcpHlprAddV4PolicyRange(Policy?.getPointer(this), Range?.getPointer(this)) }

fun DhcpHlprResetV4PolicyExpr(Policy: CPointer<*>?): UInt = proc(procs, 173, "DHCPSAPI.dll", "DhcpHlprResetV4PolicyExpr").toCPointer<CFunction<(Long) -> Int>>()!!(address(Policy)).toUInt()

fun DhcpHlprResetV4PolicyExpr(Policy: CValuesRef<*>?): UInt = memScoped { DhcpHlprResetV4PolicyExpr(Policy?.getPointer(this)) }

fun DhcpHlprModifyV4PolicyExpr(Policy: CPointer<*>?, Operator: Int): UInt = proc(procs, 174, "DHCPSAPI.dll", "DhcpHlprModifyV4PolicyExpr").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(Policy), Operator).toUInt()

fun DhcpHlprModifyV4PolicyExpr(Policy: CValuesRef<*>?, Operator: Int): UInt = memScoped { DhcpHlprModifyV4PolicyExpr(Policy?.getPointer(this), Operator) }

fun DhcpHlprFreeV4Policy(Policy: CPointer<*>?): Unit = proc(procs, 175, "DHCPSAPI.dll", "DhcpHlprFreeV4Policy").toCPointer<CFunction<(Long) -> Unit>>()!!(address(Policy))

fun DhcpHlprFreeV4Policy(Policy: CValuesRef<*>?): Unit = memScoped { DhcpHlprFreeV4Policy(Policy?.getPointer(this)) }

fun DhcpHlprFreeV4PolicyArray(PolicyArray: CPointer<*>?): Unit = proc(procs, 176, "DHCPSAPI.dll", "DhcpHlprFreeV4PolicyArray").toCPointer<CFunction<(Long) -> Unit>>()!!(address(PolicyArray))

fun DhcpHlprFreeV4PolicyArray(PolicyArray: CValuesRef<*>?): Unit = memScoped { DhcpHlprFreeV4PolicyArray(PolicyArray?.getPointer(this)) }

fun DhcpHlprFreeV4PolicyEx(PolicyEx: CPointer<*>?): Unit = proc(procs, 177, "DHCPSAPI.dll", "DhcpHlprFreeV4PolicyEx").toCPointer<CFunction<(Long) -> Unit>>()!!(address(PolicyEx))

fun DhcpHlprFreeV4PolicyEx(PolicyEx: CValuesRef<*>?): Unit = memScoped { DhcpHlprFreeV4PolicyEx(PolicyEx?.getPointer(this)) }

fun DhcpHlprFreeV4PolicyExArray(PolicyExArray: CPointer<*>?): Unit = proc(procs, 178, "DHCPSAPI.dll", "DhcpHlprFreeV4PolicyExArray").toCPointer<CFunction<(Long) -> Unit>>()!!(address(PolicyExArray))

fun DhcpHlprFreeV4PolicyExArray(PolicyExArray: CValuesRef<*>?): Unit = memScoped { DhcpHlprFreeV4PolicyExArray(PolicyExArray?.getPointer(this)) }

fun DhcpHlprFreeV4DhcpProperty(Property: CPointer<*>?): Unit = proc(procs, 179, "DHCPSAPI.dll", "DhcpHlprFreeV4DhcpProperty").toCPointer<CFunction<(Long) -> Unit>>()!!(address(Property))

fun DhcpHlprFreeV4DhcpProperty(Property: CValuesRef<*>?): Unit = memScoped { DhcpHlprFreeV4DhcpProperty(Property?.getPointer(this)) }

fun DhcpHlprFreeV4DhcpPropertyArray(PropertyArray: CPointer<*>?): Unit = proc(procs, 180, "DHCPSAPI.dll", "DhcpHlprFreeV4DhcpPropertyArray").toCPointer<CFunction<(Long) -> Unit>>()!!(address(PropertyArray))

fun DhcpHlprFreeV4DhcpPropertyArray(PropertyArray: CValuesRef<*>?): Unit = memScoped { DhcpHlprFreeV4DhcpPropertyArray(PropertyArray?.getPointer(this)) }

fun DhcpHlprFindV4DhcpProperty(PropertyArray: CPointer<*>?, ID: Int, Type: Int): COpaquePointer? = proc(procs, 181, "DHCPSAPI.dll", "DhcpHlprFindV4DhcpProperty").toCPointer<CFunction<(Long, Int, Int) -> Long>>()!!(address(PropertyArray), ID, Type).toCPointer<COpaque>()

fun DhcpHlprFindV4DhcpProperty(PropertyArray: CValuesRef<*>?, ID: Int, Type: Int): COpaquePointer? = memScoped { DhcpHlprFindV4DhcpProperty(PropertyArray?.getPointer(this), ID, Type) }

fun DhcpHlprIsV4PolicySingleUC(Policy: CPointer<*>?): Int = proc(procs, 182, "DHCPSAPI.dll", "DhcpHlprIsV4PolicySingleUC").toCPointer<CFunction<(Long) -> Int>>()!!(address(Policy))

fun DhcpHlprIsV4PolicySingleUC(Policy: CValuesRef<*>?): Int = memScoped { DhcpHlprIsV4PolicySingleUC(Policy?.getPointer(this)) }

fun DhcpV4QueryPolicyEnforcement(ServerIpAddress: CPointer<*>?, fGlobalPolicy: Int, SubnetAddress: UInt, Enabled: CPointer<*>?): UInt = proc(procs, 183, "DHCPSAPI.dll", "DhcpV4QueryPolicyEnforcement").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(ServerIpAddress), fGlobalPolicy, SubnetAddress.toInt(), address(Enabled)).toUInt()

fun DhcpV4QueryPolicyEnforcement(ServerIpAddress: CValuesRef<*>?, fGlobalPolicy: Int, SubnetAddress: UInt, Enabled: CValuesRef<*>?): UInt = memScoped { DhcpV4QueryPolicyEnforcement(ServerIpAddress?.getPointer(this), fGlobalPolicy, SubnetAddress, Enabled?.getPointer(this)) }

fun DhcpV4SetPolicyEnforcement(ServerIpAddress: CPointer<*>?, fGlobalPolicy: Int, SubnetAddress: UInt, Enable: Int): UInt = proc(procs, 184, "DHCPSAPI.dll", "DhcpV4SetPolicyEnforcement").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(ServerIpAddress), fGlobalPolicy, SubnetAddress.toInt(), Enable).toUInt()

fun DhcpV4SetPolicyEnforcement(ServerIpAddress: CValuesRef<*>?, fGlobalPolicy: Int, SubnetAddress: UInt, Enable: Int): UInt = memScoped { DhcpV4SetPolicyEnforcement(ServerIpAddress?.getPointer(this), fGlobalPolicy, SubnetAddress, Enable) }

fun DhcpHlprIsV4PolicyWellFormed(pPolicy: CPointer<*>?): Int = proc(procs, 185, "DHCPSAPI.dll", "DhcpHlprIsV4PolicyWellFormed").toCPointer<CFunction<(Long) -> Int>>()!!(address(pPolicy))

fun DhcpHlprIsV4PolicyWellFormed(pPolicy: CValuesRef<*>?): Int = memScoped { DhcpHlprIsV4PolicyWellFormed(pPolicy?.getPointer(this)) }

fun DhcpHlprIsV4PolicyValid(pPolicy: CPointer<*>?): UInt = proc(procs, 186, "DHCPSAPI.dll", "DhcpHlprIsV4PolicyValid").toCPointer<CFunction<(Long) -> Int>>()!!(address(pPolicy)).toUInt()

fun DhcpHlprIsV4PolicyValid(pPolicy: CValuesRef<*>?): UInt = memScoped { DhcpHlprIsV4PolicyValid(pPolicy?.getPointer(this)) }

fun DhcpV4CreatePolicy(ServerIpAddress: CPointer<*>?, pPolicy: CPointer<*>?): UInt = proc(procs, 187, "DHCPSAPI.dll", "DhcpV4CreatePolicy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(pPolicy)).toUInt()

fun DhcpV4CreatePolicy(ServerIpAddress: CValuesRef<*>?, pPolicy: CValuesRef<*>?): UInt = memScoped { DhcpV4CreatePolicy(ServerIpAddress?.getPointer(this), pPolicy?.getPointer(this)) }

fun DhcpV4GetPolicy(ServerIpAddress: CPointer<*>?, fGlobalPolicy: Int, SubnetAddress: UInt, PolicyName: CPointer<*>?, Policy: CPointer<*>?): UInt = proc(procs, 188, "DHCPSAPI.dll", "DhcpV4GetPolicy").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(ServerIpAddress), fGlobalPolicy, SubnetAddress.toInt(), address(PolicyName), address(Policy)).toUInt()

fun DhcpV4GetPolicy(ServerIpAddress: CValuesRef<*>?, fGlobalPolicy: Int, SubnetAddress: UInt, PolicyName: CValuesRef<*>?, Policy: CValuesRef<*>?): UInt = memScoped { DhcpV4GetPolicy(ServerIpAddress?.getPointer(this), fGlobalPolicy, SubnetAddress, PolicyName?.getPointer(this), Policy?.getPointer(this)) }

fun DhcpV4SetPolicy(ServerIpAddress: CPointer<*>?, FieldsModified: UInt, fGlobalPolicy: Int, SubnetAddress: UInt, PolicyName: CPointer<*>?, Policy: CPointer<*>?): UInt = proc(procs, 189, "DHCPSAPI.dll", "DhcpV4SetPolicy").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(ServerIpAddress), FieldsModified.toInt(), fGlobalPolicy, SubnetAddress.toInt(), address(PolicyName), address(Policy)).toUInt()

fun DhcpV4SetPolicy(ServerIpAddress: CValuesRef<*>?, FieldsModified: UInt, fGlobalPolicy: Int, SubnetAddress: UInt, PolicyName: CValuesRef<*>?, Policy: CValuesRef<*>?): UInt = memScoped { DhcpV4SetPolicy(ServerIpAddress?.getPointer(this), FieldsModified, fGlobalPolicy, SubnetAddress, PolicyName?.getPointer(this), Policy?.getPointer(this)) }

fun DhcpV4DeletePolicy(ServerIpAddress: CPointer<*>?, fGlobalPolicy: Int, SubnetAddress: UInt, PolicyName: CPointer<*>?): UInt = proc(procs, 190, "DHCPSAPI.dll", "DhcpV4DeletePolicy").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(ServerIpAddress), fGlobalPolicy, SubnetAddress.toInt(), address(PolicyName)).toUInt()

fun DhcpV4DeletePolicy(ServerIpAddress: CValuesRef<*>?, fGlobalPolicy: Int, SubnetAddress: UInt, PolicyName: CValuesRef<*>?): UInt = memScoped { DhcpV4DeletePolicy(ServerIpAddress?.getPointer(this), fGlobalPolicy, SubnetAddress, PolicyName?.getPointer(this)) }

fun DhcpV4EnumPolicies(ServerIpAddress: CPointer<*>?, ResumeHandle: CPointer<*>?, PreferredMaximum: UInt, fGlobalPolicy: Int, SubnetAddress: UInt, EnumInfo: CPointer<*>?, ElementsRead: CPointer<*>?, ElementsTotal: CPointer<*>?): UInt = proc(procs, 191, "DHCPSAPI.dll", "DhcpV4EnumPolicies").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), address(ResumeHandle), PreferredMaximum.toInt(), fGlobalPolicy, SubnetAddress.toInt(), address(EnumInfo), address(ElementsRead), address(ElementsTotal)).toUInt()

fun DhcpV4EnumPolicies(ServerIpAddress: CValuesRef<*>?, ResumeHandle: CValuesRef<*>?, PreferredMaximum: UInt, fGlobalPolicy: Int, SubnetAddress: UInt, EnumInfo: CValuesRef<*>?, ElementsRead: CValuesRef<*>?, ElementsTotal: CValuesRef<*>?): UInt = memScoped { DhcpV4EnumPolicies(ServerIpAddress?.getPointer(this), ResumeHandle?.getPointer(this), PreferredMaximum, fGlobalPolicy, SubnetAddress, EnumInfo?.getPointer(this), ElementsRead?.getPointer(this), ElementsTotal?.getPointer(this)) }

fun DhcpV4AddPolicyRange(ServerIpAddress: CPointer<*>?, SubnetAddress: UInt, PolicyName: CPointer<*>?, Range: CPointer<*>?): UInt = proc(procs, 192, "DHCPSAPI.dll", "DhcpV4AddPolicyRange").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(ServerIpAddress), SubnetAddress.toInt(), address(PolicyName), address(Range)).toUInt()

fun DhcpV4AddPolicyRange(ServerIpAddress: CValuesRef<*>?, SubnetAddress: UInt, PolicyName: CValuesRef<*>?, Range: CValuesRef<*>?): UInt = memScoped { DhcpV4AddPolicyRange(ServerIpAddress?.getPointer(this), SubnetAddress, PolicyName?.getPointer(this), Range?.getPointer(this)) }

fun DhcpV4RemovePolicyRange(ServerIpAddress: CPointer<*>?, SubnetAddress: UInt, PolicyName: CPointer<*>?, Range: CPointer<*>?): UInt = proc(procs, 193, "DHCPSAPI.dll", "DhcpV4RemovePolicyRange").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(ServerIpAddress), SubnetAddress.toInt(), address(PolicyName), address(Range)).toUInt()

fun DhcpV4RemovePolicyRange(ServerIpAddress: CValuesRef<*>?, SubnetAddress: UInt, PolicyName: CValuesRef<*>?, Range: CValuesRef<*>?): UInt = memScoped { DhcpV4RemovePolicyRange(ServerIpAddress?.getPointer(this), SubnetAddress, PolicyName?.getPointer(this), Range?.getPointer(this)) }

fun DhcpV6SetStatelessStoreParams(ServerIpAddress: CPointer<*>?, fServerLevel: Int, SubnetAddress: CValue<DHCP_IPV6_ADDRESS>, FieldModified: UInt, Params: CPointer<*>?): UInt = memScoped { proc(procs, 194, "DHCPSAPI.dll", "DhcpV6SetStatelessStoreParams").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), fServerLevel, byValue(SubnetAddress.getPointer(this), sizeOf<DHCP_IPV6_ADDRESS>()), FieldModified.toInt(), address(Params)).toUInt() }

fun DhcpV6SetStatelessStoreParams(ServerIpAddress: CValuesRef<*>?, fServerLevel: Int, SubnetAddress: CValue<DHCP_IPV6_ADDRESS>, FieldModified: UInt, Params: CValuesRef<*>?): UInt = memScoped { DhcpV6SetStatelessStoreParams(ServerIpAddress?.getPointer(this), fServerLevel, SubnetAddress, FieldModified, Params?.getPointer(this)) }

fun DhcpV6GetStatelessStoreParams(ServerIpAddress: CPointer<*>?, fServerLevel: Int, SubnetAddress: CValue<DHCP_IPV6_ADDRESS>, Params: CPointer<*>?): UInt = memScoped { proc(procs, 195, "DHCPSAPI.dll", "DhcpV6GetStatelessStoreParams").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(ServerIpAddress), fServerLevel, byValue(SubnetAddress.getPointer(this), sizeOf<DHCP_IPV6_ADDRESS>()), address(Params)).toUInt() }

fun DhcpV6GetStatelessStoreParams(ServerIpAddress: CValuesRef<*>?, fServerLevel: Int, SubnetAddress: CValue<DHCP_IPV6_ADDRESS>, Params: CValuesRef<*>?): UInt = memScoped { DhcpV6GetStatelessStoreParams(ServerIpAddress?.getPointer(this), fServerLevel, SubnetAddress, Params?.getPointer(this)) }

fun DhcpV6GetStatelessStatistics(ServerIpAddress: CPointer<*>?, StatelessStats: CPointer<*>?): UInt = proc(procs, 196, "DHCPSAPI.dll", "DhcpV6GetStatelessStatistics").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(StatelessStats)).toUInt()

fun DhcpV6GetStatelessStatistics(ServerIpAddress: CValuesRef<*>?, StatelessStats: CValuesRef<*>?): UInt = memScoped { DhcpV6GetStatelessStatistics(ServerIpAddress?.getPointer(this), StatelessStats?.getPointer(this)) }

fun DhcpV4CreateClientInfo(ServerIpAddress: CPointer<*>?, ClientInfo: CPointer<*>?): UInt = proc(procs, 197, "DHCPSAPI.dll", "DhcpV4CreateClientInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(ClientInfo)).toUInt()

fun DhcpV4CreateClientInfo(ServerIpAddress: CValuesRef<*>?, ClientInfo: CValuesRef<*>?): UInt = memScoped { DhcpV4CreateClientInfo(ServerIpAddress?.getPointer(this), ClientInfo?.getPointer(this)) }

fun DhcpV4EnumSubnetClients(ServerIpAddress: CPointer<*>?, SubnetAddress: UInt, ResumeHandle: CPointer<*>?, PreferredMaximum: UInt, ClientInfo: CPointer<*>?, ClientsRead: CPointer<*>?, ClientsTotal: CPointer<*>?): UInt = proc(procs, 198, "DHCPSAPI.dll", "DhcpV4EnumSubnetClients").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), SubnetAddress.toInt(), address(ResumeHandle), PreferredMaximum.toInt(), address(ClientInfo), address(ClientsRead), address(ClientsTotal)).toUInt()

fun DhcpV4EnumSubnetClients(ServerIpAddress: CValuesRef<*>?, SubnetAddress: UInt, ResumeHandle: CValuesRef<*>?, PreferredMaximum: UInt, ClientInfo: CValuesRef<*>?, ClientsRead: CValuesRef<*>?, ClientsTotal: CValuesRef<*>?): UInt = memScoped { DhcpV4EnumSubnetClients(ServerIpAddress?.getPointer(this), SubnetAddress, ResumeHandle?.getPointer(this), PreferredMaximum, ClientInfo?.getPointer(this), ClientsRead?.getPointer(this), ClientsTotal?.getPointer(this)) }

fun DhcpV4GetClientInfo(ServerIpAddress: CPointer<*>?, SearchInfo: CPointer<*>?, ClientInfo: CPointer<*>?): UInt = proc(procs, 199, "DHCPSAPI.dll", "DhcpV4GetClientInfo").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), address(SearchInfo), address(ClientInfo)).toUInt()

fun DhcpV4GetClientInfo(ServerIpAddress: CValuesRef<*>?, SearchInfo: CValuesRef<*>?, ClientInfo: CValuesRef<*>?): UInt = memScoped { DhcpV4GetClientInfo(ServerIpAddress?.getPointer(this), SearchInfo?.getPointer(this), ClientInfo?.getPointer(this)) }

fun DhcpV6CreateClientInfo(ServerIpAddress: CPointer<*>?, ClientInfo: CPointer<*>?): UInt = proc(procs, 200, "DHCPSAPI.dll", "DhcpV6CreateClientInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(ClientInfo)).toUInt()

fun DhcpV6CreateClientInfo(ServerIpAddress: CValuesRef<*>?, ClientInfo: CValuesRef<*>?): UInt = memScoped { DhcpV6CreateClientInfo(ServerIpAddress?.getPointer(this), ClientInfo?.getPointer(this)) }

fun DhcpV4GetFreeIPAddress(ServerIpAddress: CPointer<*>?, ScopeId: UInt, StartIP: UInt, EndIP: UInt, NumFreeAddrReq: UInt, IPAddrList: CPointer<*>?): UInt = proc(procs, 201, "DHCPSAPI.dll", "DhcpV4GetFreeIPAddress").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(ServerIpAddress), ScopeId.toInt(), StartIP.toInt(), EndIP.toInt(), NumFreeAddrReq.toInt(), address(IPAddrList)).toUInt()

fun DhcpV4GetFreeIPAddress(ServerIpAddress: CValuesRef<*>?, ScopeId: UInt, StartIP: UInt, EndIP: UInt, NumFreeAddrReq: UInt, IPAddrList: CValuesRef<*>?): UInt = memScoped { DhcpV4GetFreeIPAddress(ServerIpAddress?.getPointer(this), ScopeId, StartIP, EndIP, NumFreeAddrReq, IPAddrList?.getPointer(this)) }

fun DhcpV6GetFreeIPAddress(ServerIpAddress: CPointer<*>?, ScopeId: CValue<DHCP_IPV6_ADDRESS>, StartIP: CValue<DHCP_IPV6_ADDRESS>, EndIP: CValue<DHCP_IPV6_ADDRESS>, NumFreeAddrReq: UInt, IPAddrList: CPointer<*>?): UInt = memScoped { proc(procs, 202, "DHCPSAPI.dll", "DhcpV6GetFreeIPAddress").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(ServerIpAddress), byValue(ScopeId.getPointer(this), sizeOf<DHCP_IPV6_ADDRESS>()), byValue(StartIP.getPointer(this), sizeOf<DHCP_IPV6_ADDRESS>()), byValue(EndIP.getPointer(this), sizeOf<DHCP_IPV6_ADDRESS>()), NumFreeAddrReq.toInt(), address(IPAddrList)).toUInt() }

fun DhcpV6GetFreeIPAddress(ServerIpAddress: CValuesRef<*>?, ScopeId: CValue<DHCP_IPV6_ADDRESS>, StartIP: CValue<DHCP_IPV6_ADDRESS>, EndIP: CValue<DHCP_IPV6_ADDRESS>, NumFreeAddrReq: UInt, IPAddrList: CValuesRef<*>?): UInt = memScoped { DhcpV6GetFreeIPAddress(ServerIpAddress?.getPointer(this), ScopeId, StartIP, EndIP, NumFreeAddrReq, IPAddrList?.getPointer(this)) }

fun DhcpV4CreateClientInfoEx(ServerIpAddress: CPointer<*>?, ClientInfo: CPointer<*>?): UInt = proc(procs, 203, "DHCPSAPI.dll", "DhcpV4CreateClientInfoEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(ClientInfo)).toUInt()

fun DhcpV4CreateClientInfoEx(ServerIpAddress: CValuesRef<*>?, ClientInfo: CValuesRef<*>?): UInt = memScoped { DhcpV4CreateClientInfoEx(ServerIpAddress?.getPointer(this), ClientInfo?.getPointer(this)) }

fun DhcpV4EnumSubnetClientsEx(ServerIpAddress: CPointer<*>?, SubnetAddress: UInt, ResumeHandle: CPointer<*>?, PreferredMaximum: UInt, ClientInfo: CPointer<*>?, ClientsRead: CPointer<*>?, ClientsTotal: CPointer<*>?): UInt = proc(procs, 204, "DHCPSAPI.dll", "DhcpV4EnumSubnetClientsEx").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), SubnetAddress.toInt(), address(ResumeHandle), PreferredMaximum.toInt(), address(ClientInfo), address(ClientsRead), address(ClientsTotal)).toUInt()

fun DhcpV4EnumSubnetClientsEx(ServerIpAddress: CValuesRef<*>?, SubnetAddress: UInt, ResumeHandle: CValuesRef<*>?, PreferredMaximum: UInt, ClientInfo: CValuesRef<*>?, ClientsRead: CValuesRef<*>?, ClientsTotal: CValuesRef<*>?): UInt = memScoped { DhcpV4EnumSubnetClientsEx(ServerIpAddress?.getPointer(this), SubnetAddress, ResumeHandle?.getPointer(this), PreferredMaximum, ClientInfo?.getPointer(this), ClientsRead?.getPointer(this), ClientsTotal?.getPointer(this)) }

fun DhcpV4GetClientInfoEx(ServerIpAddress: CPointer<*>?, SearchInfo: CPointer<*>?, ClientInfo: CPointer<*>?): UInt = proc(procs, 205, "DHCPSAPI.dll", "DhcpV4GetClientInfoEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), address(SearchInfo), address(ClientInfo)).toUInt()

fun DhcpV4GetClientInfoEx(ServerIpAddress: CValuesRef<*>?, SearchInfo: CValuesRef<*>?, ClientInfo: CValuesRef<*>?): UInt = memScoped { DhcpV4GetClientInfoEx(ServerIpAddress?.getPointer(this), SearchInfo?.getPointer(this), ClientInfo?.getPointer(this)) }

fun DhcpV4CreatePolicyEx(ServerIpAddress: CPointer<*>?, PolicyEx: CPointer<*>?): UInt = proc(procs, 206, "DHCPSAPI.dll", "DhcpV4CreatePolicyEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerIpAddress), address(PolicyEx)).toUInt()

fun DhcpV4CreatePolicyEx(ServerIpAddress: CValuesRef<*>?, PolicyEx: CValuesRef<*>?): UInt = memScoped { DhcpV4CreatePolicyEx(ServerIpAddress?.getPointer(this), PolicyEx?.getPointer(this)) }

fun DhcpV4GetPolicyEx(ServerIpAddress: CPointer<*>?, GlobalPolicy: Int, SubnetAddress: UInt, PolicyName: CPointer<*>?, Policy: CPointer<*>?): UInt = proc(procs, 207, "DHCPSAPI.dll", "DhcpV4GetPolicyEx").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(ServerIpAddress), GlobalPolicy, SubnetAddress.toInt(), address(PolicyName), address(Policy)).toUInt()

fun DhcpV4GetPolicyEx(ServerIpAddress: CValuesRef<*>?, GlobalPolicy: Int, SubnetAddress: UInt, PolicyName: CValuesRef<*>?, Policy: CValuesRef<*>?): UInt = memScoped { DhcpV4GetPolicyEx(ServerIpAddress?.getPointer(this), GlobalPolicy, SubnetAddress, PolicyName?.getPointer(this), Policy?.getPointer(this)) }

fun DhcpV4SetPolicyEx(ServerIpAddress: CPointer<*>?, FieldsModified: UInt, GlobalPolicy: Int, SubnetAddress: UInt, PolicyName: CPointer<*>?, Policy: CPointer<*>?): UInt = proc(procs, 208, "DHCPSAPI.dll", "DhcpV4SetPolicyEx").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(ServerIpAddress), FieldsModified.toInt(), GlobalPolicy, SubnetAddress.toInt(), address(PolicyName), address(Policy)).toUInt()

fun DhcpV4SetPolicyEx(ServerIpAddress: CValuesRef<*>?, FieldsModified: UInt, GlobalPolicy: Int, SubnetAddress: UInt, PolicyName: CValuesRef<*>?, Policy: CValuesRef<*>?): UInt = memScoped { DhcpV4SetPolicyEx(ServerIpAddress?.getPointer(this), FieldsModified, GlobalPolicy, SubnetAddress, PolicyName?.getPointer(this), Policy?.getPointer(this)) }

fun DhcpV4EnumPoliciesEx(ServerIpAddress: CPointer<*>?, ResumeHandle: CPointer<*>?, PreferredMaximum: UInt, GlobalPolicy: Int, SubnetAddress: UInt, EnumInfo: CPointer<*>?, ElementsRead: CPointer<*>?, ElementsTotal: CPointer<*>?): UInt = proc(procs, 209, "DHCPSAPI.dll", "DhcpV4EnumPoliciesEx").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(ServerIpAddress), address(ResumeHandle), PreferredMaximum.toInt(), GlobalPolicy, SubnetAddress.toInt(), address(EnumInfo), address(ElementsRead), address(ElementsTotal)).toUInt()

fun DhcpV4EnumPoliciesEx(ServerIpAddress: CValuesRef<*>?, ResumeHandle: CValuesRef<*>?, PreferredMaximum: UInt, GlobalPolicy: Int, SubnetAddress: UInt, EnumInfo: CValuesRef<*>?, ElementsRead: CValuesRef<*>?, ElementsTotal: CValuesRef<*>?): UInt = memScoped { DhcpV4EnumPoliciesEx(ServerIpAddress?.getPointer(this), ResumeHandle?.getPointer(this), PreferredMaximum, GlobalPolicy, SubnetAddress, EnumInfo?.getPointer(this), ElementsRead?.getPointer(this), ElementsTotal?.getPointer(this)) }

class DATE_TIME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwLowDateTime: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwHighDateTime: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class DHCPAPI_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var OptionId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var IsVendor: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var Data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var nBytesData: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class DHCPCAPI_CLASSID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var nBytesData: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class DHCPCAPI_PARAMS_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var nParams: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Params: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCPDS_SERVER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ServerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ServerAddress: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var State: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var DsLocation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var DsLocType: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class DHCPDS_SERVERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var NumElements: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Servers: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCPV4_FAILOVER_CLIENT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var ClientIpAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SubnetMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val ClientHardwareAddress: DHCP_BINARY_DATA get() = memberAt(8L)
    var ClientName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ClientComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val ClientLeaseExpires: DATE_TIME get() = memberAt(40L)
    val OwnerHost: DHCP_HOST_INFO get() = memberAt(48L)
    var bClientType: UByte
        get() = memberAt<UByteVar>(72L).value
        set(value) {
            memberAt<UByteVar>(72L).value = value
        }
    var AddressState: UByte
        get() = memberAt<UByteVar>(73L).value
        set(value) {
            memberAt<UByteVar>(73L).value = value
        }
    var Status: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
    val ProbationEnds: DATE_TIME get() = memberAt(80L)
    var QuarantineCapable: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var SentPotExpTime: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var AckPotExpTime: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var RecvPotExpTime: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var StartTime: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var CltLastTransTime: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var LastBndUpdTime: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var BndMsgStatus: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var PolicyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var Flags: UByte
        get() = memberAt<UByteVar>(128L).value
        set(value) {
            memberAt<UByteVar>(128L).value = value
        }
}

class DHCPV4_FAILOVER_CLIENT_INFO_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Clients: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCPV4_FAILOVER_CLIENT_INFO_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var ClientIpAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SubnetMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val ClientHardwareAddress: DHCP_BINARY_DATA get() = memberAt(8L)
    var ClientName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ClientComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val ClientLeaseExpires: DATE_TIME get() = memberAt(40L)
    val OwnerHost: DHCP_HOST_INFO get() = memberAt(48L)
    var bClientType: UByte
        get() = memberAt<UByteVar>(72L).value
        set(value) {
            memberAt<UByteVar>(72L).value = value
        }
    var AddressState: UByte
        get() = memberAt<UByteVar>(73L).value
        set(value) {
            memberAt<UByteVar>(73L).value = value
        }
    var Status: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
    val ProbationEnds: DATE_TIME get() = memberAt(80L)
    var QuarantineCapable: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var SentPotExpTime: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var AckPotExpTime: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var RecvPotExpTime: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var StartTime: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var CltLastTransTime: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var LastBndUpdTime: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var BndMsgStatus: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var PolicyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var Flags: UByte
        get() = memberAt<UByteVar>(128L).value
        set(value) {
            memberAt<UByteVar>(128L).value = value
        }
    var AddressStateEx: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
}

class DHCPV6CAPI_CLASSID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var nBytesData: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class DHCPV6CAPI_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var OptionId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var IsVendor: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var Data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var nBytesData: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class DHCPV6CAPI_PARAMS_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var nParams: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Params: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCPV6Prefix(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val prefix: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var prefixLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var preferredLifeTime: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var validLifeTime: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var status: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
}

class DHCPV6PrefixLeaseInformation(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var nPrefixes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var prefixArray: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var iaid: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var T1: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var T2: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var MaxLeaseExpirationTime: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var LastRenewalTime: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var status: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var ServerId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var ServerIdLen: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
}

class DHCPV6_BIND_ELEMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fBoundToDHCPServer: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val AdapterPrimaryAddress: DHCP_IPV6_ADDRESS get() = memberAt(8L)
    val AdapterSubnetAddress: DHCP_IPV6_ADDRESS get() = memberAt(24L)
    var IfDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var IpV6IfIndex: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var IfIdSize: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var IfId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class DHCPV6_BIND_ELEMENT_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Elements: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCPV6_IP_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Elements: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCPV6_STATELESS_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Status: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var PurgeInterval: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias DHCPV6_STATELESS_PARAM_TYPE = Int

const val DhcpStatelessPurgeInterval: Int = 1

const val DhcpStatelessStatus: Int = 2

class DHCPV6_STATELESS_SCOPE_STATS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val SubnetAddress: DHCP_IPV6_ADDRESS get() = memberAt(0L)
    var NumStatelessClientsAdded: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var NumStatelessClientsRemoved: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

class DHCPV6_STATELESS_STATS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumScopes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ScopeStats: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCP_ADDR_PATTERN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(268, 4)

    var MatchHWType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var HWType: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var IsWildcard: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var Length: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    val Pattern: CPointer<UByteVar> get() = arrayMemberAt(13L)
}

class DHCP_ALL_OPTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var NonVendorOptions: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var NumVendorOptions: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var VendorOptions: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class DHCP_ALL_OPTION_VALUES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var NumElements: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Options: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCP_ALL_OPTION_VALUES_PB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var NumElements: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Options: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCP_ATTRIB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var DhcpAttribBool: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var DhcpAttribUlong: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var DhcpAttribId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DhcpAttribType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class DHCP_ATTRIB_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DhcpAttribs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCP_BINARY_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var DataLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCP_BIND_ELEMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fBoundToDHCPServer: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var AdapterPrimaryAddress: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var AdapterSubnetAddress: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var IfDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var IfIdSize: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var IfId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class DHCP_BIND_ELEMENT_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Elements: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCP_BOOTP_IP_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var StartAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var EndAddress: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var BootpAllocated: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var MaxBootpAllowed: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class DHCP_CALLOUT_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var DhcpControlHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var DhcpNewPktHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var DhcpPktDropHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var DhcpPktSendHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var DhcpAddressDelHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var DhcpAddressOfferHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var DhcpHandleOptionsHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var DhcpDeleteClientHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var DhcpExtensionHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var DhcpReservedHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class DHCP_CLASS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var ClassName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ClassComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ClassDataLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var IsVendor: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ClassData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class DHCP_CLASS_INFO_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Classes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCP_CLASS_INFO_ARRAY_V6(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Classes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCP_CLASS_INFO_V6(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var ClassName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ClassComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ClassDataLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var IsVendor: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var EnterpriseNumber: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var ClassData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class DHCP_CLIENT_FILTER_STATUS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var ClientIpAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SubnetMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val ClientHardwareAddress: DHCP_BINARY_DATA get() = memberAt(8L)
    var ClientName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ClientComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val ClientLeaseExpires: DATE_TIME get() = memberAt(40L)
    val OwnerHost: DHCP_HOST_INFO get() = memberAt(48L)
    var bClientType: UByte
        get() = memberAt<UByteVar>(72L).value
        set(value) {
            memberAt<UByteVar>(72L).value = value
        }
    var AddressState: UByte
        get() = memberAt<UByteVar>(73L).value
        set(value) {
            memberAt<UByteVar>(73L).value = value
        }
    var Status: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
    val ProbationEnds: DATE_TIME get() = memberAt(80L)
    var QuarantineCapable: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var FilterStatus: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
}

class DHCP_CLIENT_FILTER_STATUS_INFO_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Clients: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCP_CLIENT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var ClientIpAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SubnetMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val ClientHardwareAddress: DHCP_BINARY_DATA get() = memberAt(8L)
    var ClientName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ClientComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val ClientLeaseExpires: DATE_TIME get() = memberAt(40L)
    val OwnerHost: DHCP_HOST_INFO get() = memberAt(48L)
}

class DHCP_CLIENT_INFO_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Clients: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCP_CLIENT_INFO_ARRAY_V4(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Clients: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCP_CLIENT_INFO_ARRAY_V5(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Clients: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCP_CLIENT_INFO_ARRAY_V6(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Clients: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCP_CLIENT_INFO_ARRAY_VQ(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Clients: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCP_CLIENT_INFO_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var ClientIpAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SubnetMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val ClientHardwareAddress: DHCP_BINARY_DATA get() = memberAt(8L)
    var ClientName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ClientComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val ClientLeaseExpires: DATE_TIME get() = memberAt(40L)
    val OwnerHost: DHCP_HOST_INFO get() = memberAt(48L)
    var bClientType: UByte
        get() = memberAt<UByteVar>(72L).value
        set(value) {
            memberAt<UByteVar>(72L).value = value
        }
    var AddressState: UByte
        get() = memberAt<UByteVar>(73L).value
        set(value) {
            memberAt<UByteVar>(73L).value = value
        }
    var Status: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
    val ProbationEnds: DATE_TIME get() = memberAt(80L)
    var QuarantineCapable: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var FilterStatus: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var PolicyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var Properties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
}

class DHCP_CLIENT_INFO_EX_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Clients: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCP_CLIENT_INFO_PB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var ClientIpAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SubnetMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val ClientHardwareAddress: DHCP_BINARY_DATA get() = memberAt(8L)
    var ClientName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ClientComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val ClientLeaseExpires: DATE_TIME get() = memberAt(40L)
    val OwnerHost: DHCP_HOST_INFO get() = memberAt(48L)
    var bClientType: UByte
        get() = memberAt<UByteVar>(72L).value
        set(value) {
            memberAt<UByteVar>(72L).value = value
        }
    var AddressState: UByte
        get() = memberAt<UByteVar>(73L).value
        set(value) {
            memberAt<UByteVar>(73L).value = value
        }
    var Status: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
    val ProbationEnds: DATE_TIME get() = memberAt(80L)
    var QuarantineCapable: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var FilterStatus: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var PolicyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
}

class DHCP_CLIENT_INFO_PB_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Clients: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCP_CLIENT_INFO_V4(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var ClientIpAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SubnetMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val ClientHardwareAddress: DHCP_BINARY_DATA get() = memberAt(8L)
    var ClientName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ClientComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val ClientLeaseExpires: DATE_TIME get() = memberAt(40L)
    val OwnerHost: DHCP_HOST_INFO get() = memberAt(48L)
    var bClientType: UByte
        get() = memberAt<UByteVar>(72L).value
        set(value) {
            memberAt<UByteVar>(72L).value = value
        }
}

class DHCP_CLIENT_INFO_V5(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var ClientIpAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SubnetMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val ClientHardwareAddress: DHCP_BINARY_DATA get() = memberAt(8L)
    var ClientName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ClientComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val ClientLeaseExpires: DATE_TIME get() = memberAt(40L)
    val OwnerHost: DHCP_HOST_INFO get() = memberAt(48L)
    var bClientType: UByte
        get() = memberAt<UByteVar>(72L).value
        set(value) {
            memberAt<UByteVar>(72L).value = value
        }
    var AddressState: UByte
        get() = memberAt<UByteVar>(73L).value
        set(value) {
            memberAt<UByteVar>(73L).value = value
        }
}

class DHCP_CLIENT_INFO_V6(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    val ClientIpAddress: DHCP_IPV6_ADDRESS get() = memberAt(0L)
    val ClientDUID: DHCP_BINARY_DATA get() = memberAt(16L)
    var AddressType: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var IAID: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var ClientName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var ClientComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    val ClientValidLeaseExpires: DATE_TIME get() = memberAt(56L)
    val ClientPrefLeaseExpires: DATE_TIME get() = memberAt(64L)
    val OwnerHost: DHCP_HOST_INFO_V6 get() = memberAt(72L)
}

class DHCP_CLIENT_INFO_VQ(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var ClientIpAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SubnetMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val ClientHardwareAddress: DHCP_BINARY_DATA get() = memberAt(8L)
    var ClientName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ClientComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val ClientLeaseExpires: DATE_TIME get() = memberAt(40L)
    val OwnerHost: DHCP_HOST_INFO get() = memberAt(48L)
    var bClientType: UByte
        get() = memberAt<UByteVar>(72L).value
        set(value) {
            memberAt<UByteVar>(72L).value = value
        }
    var AddressState: UByte
        get() = memberAt<UByteVar>(73L).value
        set(value) {
            memberAt<UByteVar>(73L).value = value
        }
    var Status: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
    val ProbationEnds: DATE_TIME get() = memberAt(80L)
    var QuarantineCapable: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
}

typealias DHCP_FAILOVER_MODE = Int

const val LoadBalance: Int = 0

const val HotStandby: Int = 1

class DHCP_FAILOVER_RELATIONSHIP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var PrimaryServer: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SecondaryServer: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Mode: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var ServerType: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var State: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var PrevState: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var Mclt: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var SafePeriod: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var RelationshipName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var PrimaryServerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var SecondaryServerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pScopes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var Percentage: UByte
        get() = memberAt<UByteVar>(64L).value
        set(value) {
            memberAt<UByteVar>(64L).value = value
        }
    var SharedSecret: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class DHCP_FAILOVER_RELATIONSHIP_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pRelationships: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias DHCP_FAILOVER_SERVER = Int

const val PrimaryServer: Int = 0

const val SecondaryServer: Int = 1

class DHCP_FAILOVER_STATISTICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var NumAddr: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var AddrFree: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var AddrInUse: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var PartnerAddrFree: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ThisAddrFree: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var PartnerAddrInUse: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var ThisAddrInUse: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class DHCP_FILTER_ADD_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(288, 8)

    val AddrPatt: DHCP_ADDR_PATTERN get() = memberAt(0L)
    var Comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(272L).value
        set(value) {
            memberAt<COpaquePointerVar>(272L).value = value
        }
    var ListType: Int
        get() = memberAt<IntVar>(280L).value
        set(value) {
            memberAt<IntVar>(280L).value = value
        }
}

class DHCP_FILTER_ENUM_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pEnumRecords: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCP_FILTER_GLOBAL_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var EnforceAllowList: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var EnforceDenyList: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

typealias DHCP_FILTER_LIST_TYPE = Int

const val Deny: Int = 0

const val Allow: Int = 1

class DHCP_FILTER_RECORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(280, 8)

    val AddrPatt: DHCP_ADDR_PATTERN get() = memberAt(0L)
    var Comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(272L).value
        set(value) {
            memberAt<COpaquePointerVar>(272L).value = value
        }
}

typealias DHCP_FORCE_FLAG = Int

const val DhcpFullForce: Int = 0

const val DhcpNoForce: Int = 1

const val DhcpFailoverForce: Int = 2

class DHCP_HOST_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var IpAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var NetBiosName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var HostName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DHCP_HOST_INFO_V6(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val IpAddress: DHCP_IPV6_ADDRESS get() = memberAt(0L)
    var NetBiosName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var HostName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class DHCP_IPV6_ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var HighOrderBits: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var LowOrderBits: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class DHCP_IP_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Elements: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCP_IP_CLUSTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var ClusterAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ClusterMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class DHCP_IP_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var StartAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var EndAddress: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class DHCP_IP_RANGE_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Elements: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCP_IP_RANGE_V6(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val StartAddress: DHCP_IPV6_ADDRESS get() = memberAt(0L)
    val EndAddress: DHCP_IPV6_ADDRESS get() = memberAt(16L)
}

class DHCP_IP_RESERVATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ReservedIpAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ReservedForClient: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCP_IP_RESERVATION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var ReservedIpAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ReservedForClient: DHCP_BINARY_DATA get() = memberAt(8L)
    var ReservedClientName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ReservedClientDesc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var bAllowedClientTypes: UByte
        get() = memberAt<UByteVar>(40L).value
        set(value) {
            memberAt<UByteVar>(40L).value = value
        }
    var fOptionsPresent: UByte
        get() = memberAt<UByteVar>(41L).value
        set(value) {
            memberAt<UByteVar>(41L).value = value
        }
}

class DHCP_IP_RESERVATION_V4(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ReservedIpAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ReservedForClient: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var bAllowedClientTypes: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
}

class DHCP_IP_RESERVATION_V6(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val ReservedIpAddress: DHCP_IPV6_ADDRESS get() = memberAt(0L)
    var ReservedForClient: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var InterfaceId: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class DHCP_MIB_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var Discovers: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Offers: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Requests: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Acks: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Naks: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Declines: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Releases: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val ServerStartTime: DATE_TIME get() = memberAt(28L)
    var Scopes: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var ScopeInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class DHCP_MIB_INFO_V5(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var Discovers: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Offers: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Requests: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Acks: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Naks: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Declines: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Releases: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val ServerStartTime: DATE_TIME get() = memberAt(28L)
    var QtnNumLeases: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var QtnPctQtnLeases: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var QtnProbationLeases: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var QtnNonQtnLeases: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var QtnExemptLeases: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var QtnCapableClients: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var QtnIASErrors: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var DelayedOffers: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var ScopesWithDelayedOffers: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var Scopes: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var ScopeInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class DHCP_MIB_INFO_V6(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var Solicits: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Advertises: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Requests: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Renews: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Rebinds: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Replies: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Confirms: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Declines: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var Releases: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var Informs: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    val ServerStartTime: DATE_TIME get() = memberAt(40L)
    var Scopes: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var ScopeInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class DHCP_MIB_INFO_VQ(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var Discovers: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Offers: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Requests: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Acks: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Naks: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Declines: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Releases: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val ServerStartTime: DATE_TIME get() = memberAt(28L)
    var QtnNumLeases: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var QtnPctQtnLeases: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var QtnProbationLeases: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var QtnNonQtnLeases: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var QtnExemptLeases: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var QtnCapableClients: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var QtnIASErrors: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var Scopes: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var ScopeInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class DHCP_OPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var OptionID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var OptionName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OptionComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val DefaultValue: DHCP_OPTION_DATA get() = memberAt(24L)
    var OptionType: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
}

class DHCP_OPTION_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Options: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCP_OPTION_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Elements: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCP_OPTION_DATA_ELEMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class DHCP_OPTION_ELEMENT_UNION(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var ByteOption: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        var WordOption: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        var DWordOption: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val DWordDWordOption: DWORD_DWORD get() = memberAt(0L)
        var IpAddressOption: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var StringDataOption: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        val BinaryDataOption: DHCP_BINARY_DATA get() = memberAt(0L)
        val EncapsulatedDataOption: DHCP_BINARY_DATA get() = memberAt(0L)
        var Ipv6AddressDataOption: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var OptionType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Element: DHCP_OPTION_ELEMENT_UNION get() = memberAt(8L)
}

typealias DHCP_OPTION_DATA_TYPE = Int

const val DhcpByteOption: Int = 0

const val DhcpWordOption: Int = 1

const val DhcpDWordOption: Int = 2

const val DhcpDWordDWordOption: Int = 3

const val DhcpIpAddressOption: Int = 4

const val DhcpStringDataOption: Int = 5

const val DhcpBinaryDataOption: Int = 6

const val DhcpEncapsulatedDataOption: Int = 7

const val DhcpIpv6AddressOption: Int = 8

class DHCP_OPTION_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumOptions: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Options: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCP_OPTION_SCOPE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _DHCP_OPTION_SCOPE_UNION(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var DefaultScopeInfo: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var GlobalScopeInfo: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var SubnetScopeInfo: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val ReservedScopeInfo: DHCP_RESERVED_SCOPE get() = memberAt(0L)
        var MScopeInfo: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var ScopeType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val ScopeInfo: _DHCP_OPTION_SCOPE_UNION get() = memberAt(8L)
}

class DHCP_OPTION_SCOPE_INFO6(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    class DHCP_OPTION_SCOPE_UNION6(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(32, 8)

        var DefaultScopeInfo: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        val SubnetScopeInfo: DHCP_IPV6_ADDRESS get() = memberAt(0L)
        val ReservedScopeInfo: DHCP_RESERVED_SCOPE6 get() = memberAt(0L)
    }

    var ScopeType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val ScopeInfo: DHCP_OPTION_SCOPE_UNION6 get() = memberAt(8L)
}

typealias DHCP_OPTION_SCOPE_TYPE = Int

const val DhcpDefaultOptions: Int = 0

const val DhcpGlobalOptions: Int = 1

const val DhcpSubnetOptions: Int = 2

const val DhcpReservedOptions: Int = 3

const val DhcpMScopeOptions: Int = 4

typealias DHCP_OPTION_SCOPE_TYPE6 = Int

const val DhcpDefaultOptions6: Int = 0

const val DhcpScopeOptions6: Int = 1

const val DhcpReservedOptions6: Int = 2

const val DhcpGlobalOptions6: Int = 3

typealias DHCP_OPTION_TYPE = Int

const val DhcpUnaryElementTypeOption: Int = 0

const val DhcpArrayTypeOption: Int = 1

class DHCP_OPTION_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var OptionID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Value: DHCP_OPTION_DATA get() = memberAt(8L)
}

class DHCP_OPTION_VALUE_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Values: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCP_PERF_STATS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(76, 4)

    var dwNumPacketsReceived: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwNumPacketsDuplicate: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwNumPacketsExpired: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwNumMilliSecondsProcessed: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwNumPacketsInActiveQueue: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwNumPacketsInPingQueue: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwNumDiscoversReceived: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwNumOffersSent: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwNumRequestsReceived: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwNumInformsReceived: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwNumAcksSent: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwNumNacksSent: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwNumDeclinesReceived: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwNumReleasesReceived: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwNumDelayedOfferInQueue: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var dwNumPacketsProcessed: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var dwNumPacketsInQuarWaitingQueue: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var dwNumPacketsInQuarReadyQueue: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var dwNumPacketsInQuarDecisionQueue: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
}

class DHCP_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var PolicyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var IsGlobalPolicy: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var Subnet: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ProcessingOrder: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Conditions: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Expressions: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Ranges: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var Description: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var Enabled: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
}

class DHCP_POLICY_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Elements: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCP_POLICY_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var PolicyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var IsGlobalPolicy: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var Subnet: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ProcessingOrder: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Conditions: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Expressions: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Ranges: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var Description: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var Enabled: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var Properties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class DHCP_POLICY_EX_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Elements: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias DHCP_POLICY_FIELDS_TO_UPDATE = Int

const val DhcpUpdatePolicyName: Int = 1

const val DhcpUpdatePolicyOrder: Int = 2

const val DhcpUpdatePolicyExpr: Int = 4

const val DhcpUpdatePolicyRanges: Int = 8

const val DhcpUpdatePolicyDescr: Int = 16

const val DhcpUpdatePolicyStatus: Int = 32

const val DhcpUpdatePolicyDnsSuffix: Int = 64

typealias DHCP_POL_ATTR_TYPE = Int

const val DhcpAttrHWAddr: Int = 0

const val DhcpAttrOption: Int = 1

const val DhcpAttrSubOption: Int = 2

const val DhcpAttrFqdn: Int = 3

const val DhcpAttrFqdnSingleLabel: Int = 4

typealias DHCP_POL_COMPARATOR = Int

const val DhcpCompEqual: Int = 0

const val DhcpCompNotEqual: Int = 1

const val DhcpCompBeginsWith: Int = 2

const val DhcpCompNotBeginWith: Int = 3

const val DhcpCompEndsWith: Int = 4

const val DhcpCompNotEndWith: Int = 5

class DHCP_POL_COND(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var ParentExpr: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Type: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var OptionID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var SubOptionID: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var VendorName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Operator: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var Value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ValueLength: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class DHCP_POL_COND_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Elements: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCP_POL_EXPR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var ParentExpr: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Operator: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class DHCP_POL_EXPR_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Elements: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias DHCP_POL_LOGIC_OPER = Int

const val DhcpLogicalOr: Int = 0

const val DhcpLogicalAnd: Int = 1

class DHCP_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _DHCP_PROPERTY_VALUE_UNION(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var ByteValue: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        var WordValue: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        var DWordValue: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var StringValue: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        val BinaryValue: DHCP_BINARY_DATA get() = memberAt(0L)
    }

    var ID: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Type: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val Value: _DHCP_PROPERTY_VALUE_UNION get() = memberAt(8L)
}

class DHCP_PROPERTY_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Elements: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias DHCP_PROPERTY_ID = Int

const val DhcpPropIdPolicyDnsSuffix: Int = 0

const val DhcpPropIdClientAddressStateEx: Int = 1

typealias DHCP_PROPERTY_TYPE = Int

const val DhcpPropTypeByte: Int = 0

const val DhcpPropTypeWord: Int = 1

const val DhcpPropTypeDword: Int = 2

const val DhcpPropTypeString: Int = 3

const val DhcpPropTypeBinary: Int = 4

class DHCP_RESERVATION_INFO_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Elements: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCP_RESERVED_SCOPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var ReservedIpAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ReservedIpSubnetAddress: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class DHCP_RESERVED_SCOPE6(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val ReservedIpAddress: DHCP_IPV6_ADDRESS get() = memberAt(0L)
    val ReservedIpSubnetAddress: DHCP_IPV6_ADDRESS get() = memberAt(16L)
}

typealias DHCP_SCAN_FLAG = Int

const val DhcpRegistryFix: Int = 0

const val DhcpDatabaseFix: Int = 1

class DHCP_SCAN_ITEM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var IpAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ScanFlag: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class DHCP_SCAN_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumScanItems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ScanItems: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCP_SEARCH_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class DHCP_CLIENT_SEARCH_UNION(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var ClientIpAddress: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val ClientHardwareAddress: DHCP_BINARY_DATA get() = memberAt(0L)
        var ClientName: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var SearchType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val SearchInfo: DHCP_CLIENT_SEARCH_UNION get() = memberAt(8L)
}

typealias DHCP_SEARCH_INFO_TYPE = Int

const val DhcpClientIpAddress: Int = 0

const val DhcpClientHardwareAddress: Int = 1

const val DhcpClientName: Int = 2

typealias DHCP_SEARCH_INFO_TYPE_V6 = Int

const val Dhcpv6ClientIpAddress: Int = 0

const val Dhcpv6ClientDUID: Int = 1

const val Dhcpv6ClientName: Int = 2

class DHCP_SEARCH_INFO_V6(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _DHCP_CLIENT_SEARCH_UNION_V6(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        val ClientIpAddress: DHCP_IPV6_ADDRESS get() = memberAt(0L)
        val ClientDUID: DHCP_BINARY_DATA get() = memberAt(0L)
        var ClientName: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var SearchType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val SearchInfo: _DHCP_CLIENT_SEARCH_UNION_V6 get() = memberAt(8L)
}

class DHCP_SERVER_CONFIG_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var APIProtocolSupport: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DatabaseName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var DatabasePath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var BackupPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var BackupInterval: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var DatabaseLoggingFlag: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var RestoreFlag: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var DatabaseCleanupInterval: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var DebugFlag: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

class DHCP_SERVER_CONFIG_INFO_V4(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var APIProtocolSupport: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DatabaseName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var DatabasePath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var BackupPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var BackupInterval: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var DatabaseLoggingFlag: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var RestoreFlag: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var DatabaseCleanupInterval: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var DebugFlag: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwPingRetries: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var cbBootTableString: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var wszBootTableString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var fAuditLog: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
}

class DHCP_SERVER_CONFIG_INFO_V6(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var UnicastFlag: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var RapidCommitFlag: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var PreferredLifetime: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ValidLifetime: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var T1: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var T2: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var PreferredLifetimeIATA: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ValidLifetimeIATA: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var fAuditLog: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

class DHCP_SERVER_CONFIG_INFO_VQ(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var APIProtocolSupport: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DatabaseName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var DatabasePath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var BackupPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var BackupInterval: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var DatabaseLoggingFlag: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var RestoreFlag: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var DatabaseCleanupInterval: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var DebugFlag: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwPingRetries: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var cbBootTableString: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var wszBootTableString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var fAuditLog: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var QuarantineOn: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
    var QuarDefFail: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var QuarRuntimeStatus: Int
        get() = memberAt<IntVar>(84L).value
        set(value) {
            memberAt<IntVar>(84L).value = value
        }
}

class DHCP_SERVER_OPTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(176, 8)

    var MessageType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var SubnetMask: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var RequestedAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var RequestLeaseTime: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var OverlayFields: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var RouterAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var Server: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var ParameterRequestList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var ParameterRequestListLength: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var MachineName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var MachineNameLength: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var ClientHardwareAddressType: UByte
        get() = memberAt<UByteVar>(84L).value
        set(value) {
            memberAt<UByteVar>(84L).value = value
        }
    var ClientHardwareAddressLength: UByte
        get() = memberAt<UByteVar>(85L).value
        set(value) {
            memberAt<UByteVar>(85L).value = value
        }
    var ClientHardwareAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var ClassIdentifier: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var ClassIdentifierLength: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var VendorClass: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var VendorClassLength: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var DNSFlags: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
    var DNSNameLength: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var DNSName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var DSDomainNameRequested: UByte
        get() = memberAt<UByteVar>(144L).value
        set(value) {
            memberAt<UByteVar>(144L).value = value
        }
    var DSDomainName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var DSDomainNameLen: UInt
        get() = memberAt<UIntVar>(160L).value
        set(value) {
            memberAt<UIntVar>(160L).value = value
        }
    var ScopeId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
}

class DHCP_SERVER_SPECIFIC_STRINGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var DefaultVendorClassName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var DefaultUserClassName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCP_SUBNET_ELEMENT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class DHCP_SUBNET_ELEMENT_UNION(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var IpRange: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var SecondaryHost: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var ReservedIp: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var ExcludeIpRange: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var IpUsedCluster: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var ElementType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Element: DHCP_SUBNET_ELEMENT_UNION get() = memberAt(8L)
}

class DHCP_SUBNET_ELEMENT_DATA_V4(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class DHCP_SUBNET_ELEMENT_UNION_V4(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var IpRange: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var SecondaryHost: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var ReservedIp: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var ExcludeIpRange: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var IpUsedCluster: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var ElementType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Element: DHCP_SUBNET_ELEMENT_UNION_V4 get() = memberAt(8L)
}

class DHCP_SUBNET_ELEMENT_DATA_V5(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _DHCP_SUBNET_ELEMENT_UNION_V5(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var IpRange: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var SecondaryHost: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var ReservedIp: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var ExcludeIpRange: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var IpUsedCluster: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var ElementType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Element: _DHCP_SUBNET_ELEMENT_UNION_V5 get() = memberAt(8L)
}

class DHCP_SUBNET_ELEMENT_DATA_V6(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class DHCP_SUBNET_ELEMENT_UNION_V6(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var IpRange: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var ReservedIp: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var ExcludeIpRange: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var ElementType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Element: DHCP_SUBNET_ELEMENT_UNION_V6 get() = memberAt(8L)
}

class DHCP_SUBNET_ELEMENT_INFO_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Elements: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCP_SUBNET_ELEMENT_INFO_ARRAY_V4(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Elements: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCP_SUBNET_ELEMENT_INFO_ARRAY_V5(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Elements: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCP_SUBNET_ELEMENT_INFO_ARRAY_V6(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Elements: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias DHCP_SUBNET_ELEMENT_TYPE = Int

const val DhcpIpRanges: Int = 0

const val DhcpSecondaryHosts: Int = 1

const val DhcpReservedIps: Int = 2

const val DhcpExcludedIpRanges: Int = 3

const val DhcpIpUsedClusters: Int = 4

const val DhcpIpRangesDhcpOnly: Int = 5

const val DhcpIpRangesDhcpBootp: Int = 6

const val DhcpIpRangesBootpOnly: Int = 7

typealias DHCP_SUBNET_ELEMENT_TYPE_V6 = Int

const val Dhcpv6IpRanges: Int = 0

const val Dhcpv6ReservedIps: Int = 1

const val Dhcpv6ExcludedIpRanges: Int = 2

class DHCP_SUBNET_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var SubnetAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SubnetMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SubnetName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var SubnetComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val PrimaryHost: DHCP_HOST_INFO get() = memberAt(24L)
    var SubnetState: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
}

class DHCP_SUBNET_INFO_V6(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val SubnetAddress: DHCP_IPV6_ADDRESS get() = memberAt(0L)
    var Prefix: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Preference: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
    var SubnetName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var SubnetComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var State: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var ScopeId: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class DHCP_SUBNET_INFO_VQ(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var SubnetAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SubnetMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SubnetName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var SubnetComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val PrimaryHost: DHCP_HOST_INFO get() = memberAt(24L)
    var SubnetState: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var QuarantineOn: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var Reserved1: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var Reserved2: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var Reserved3: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
    var Reserved4: Long
        get() = memberAt<LongVar>(72L).value
        set(value) {
            memberAt<LongVar>(72L).value = value
        }
}

typealias DHCP_SUBNET_STATE = Int

const val DhcpSubnetEnabled: Int = 0

const val DhcpSubnetDisabled: Int = 1

const val DhcpSubnetEnabledSwitched: Int = 2

const val DhcpSubnetDisabledSwitched: Int = 3

const val DhcpSubnetInvalidState: Int = 4

class DHCP_SUPER_SCOPE_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pEntries: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DHCP_SUPER_SCOPE_TABLE_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var SubnetAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SuperScopeNumber: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NextInSuperScope: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var SuperScopeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DWORD_DWORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var DWord1: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DWord2: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias FSM_STATE = Int

const val NO_STATE: Int = 0

const val INIT: Int = 1

const val STARTUP: Int = 2

const val NORMAL: Int = 3

const val COMMUNICATION_INT: Int = 4

const val PARTNER_DOWN: Int = 5

const val POTENTIAL_CONFLICT: Int = 6

const val CONFLICT_DONE: Int = 7

const val RESOLUTION_INT: Int = 8

const val RECOVER: Int = 9

const val RECOVER_WAIT: Int = 10

const val RECOVER_DONE: Int = 11

const val PAUSED: Int = 12

const val SHUTDOWN: Int = 13

typealias QuarantineStatus = Int

const val NOQUARANTINE: Int = 0

const val RESTRICTEDACCESS: Int = 1

const val DROPPACKET: Int = 2

const val PROBATION: Int = 3

const val EXEMPT: Int = 4

const val DEFAULTQUARSETTING: Int = 5

const val NOQUARINFO: Int = 6

class SCOPE_MIB_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var Subnet: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var NumAddressesInuse: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NumAddressesFree: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var NumPendingOffers: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class SCOPE_MIB_INFO_V5(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var Subnet: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var NumAddressesInuse: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NumAddressesFree: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var NumPendingOffers: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class SCOPE_MIB_INFO_V6(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val Subnet: DHCP_IPV6_ADDRESS get() = memberAt(0L)
    var NumAddressesInuse: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var NumAddressesFree: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var NumPendingAdvertises: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
}

class SCOPE_MIB_INFO_VQ(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    var Subnet: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var NumAddressesInuse: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NumAddressesFree: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var NumPendingOffers: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var QtnNumLeases: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var QtnPctQtnLeases: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var QtnProbationLeases: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var QtnNonQtnLeases: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var QtnExemptLeases: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var QtnCapableClients: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

typealias StatusCode = Int

const val STATUS_NO_ERROR: Int = 0

const val STATUS_UNSPECIFIED_FAILURE: Int = 1

const val STATUS_NO_BINDING: Int = 3

const val STATUS_NOPREFIX_AVAIL: Int = 6

