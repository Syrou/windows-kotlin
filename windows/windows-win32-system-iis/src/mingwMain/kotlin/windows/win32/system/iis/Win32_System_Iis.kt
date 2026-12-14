@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.iis

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(4)

const val IISADMIN_EXTENSIONS_REG_KEYA: String = "SOFTWARE\\Microsoft\\InetStp\\Extensions"

const val IISADMIN_EXTENSIONS_REG_KEYW: String = "SOFTWARE\\Microsoft\\InetStp\\Extensions"

const val IISADMIN_EXTENSIONS_REG_KEY: String = "SOFTWARE\\Microsoft\\InetStp\\Extensions"

const val IISADMIN_EXTENSIONS_CLSID_MD_KEYA: String = "LM/IISADMIN/EXTENSIONS/DCOMCLSIDS"

const val IISADMIN_EXTENSIONS_CLSID_MD_KEYW: String = "LM/IISADMIN/EXTENSIONS/DCOMCLSIDS"

const val IISADMIN_EXTENSIONS_CLSID_MD_KEY: String = "LM/IISADMIN/EXTENSIONS/DCOMCLSIDS"

const val ADMINDATA_MAX_NAME_LEN: UInt = 0x100u

val CLSID_MSAdminBase_W: CValue<GUID> get() = guidOf(0xa9e69610u, 0xb80du, 0x11d0u, 0xb9b900a0c922e750uL)

const val IMGCHG_SIZE: UInt = 0x1u

const val IMGCHG_VIEW: UInt = 0x2u

const val IMGCHG_COMPLETE: UInt = 0x4u

const val IMGCHG_ANIMATE: UInt = 0x8u

const val IMGCHG_MASK: UInt = 0xfu

const val IMGLOAD_NOTLOADED: UInt = 0x100000u

const val IMGLOAD_LOADING: UInt = 0x200000u

const val IMGLOAD_STOPPED: UInt = 0x400000u

const val IMGLOAD_ERROR: UInt = 0x800000u

const val IMGLOAD_COMPLETE: UInt = 0x1000000u

const val IMGLOAD_MASK: UInt = 0x1f00000u

const val IMGBITS_NONE: UInt = 0x2000000u

const val IMGBITS_PARTIAL: UInt = 0x4000000u

const val IMGBITS_TOTAL: UInt = 0x8000000u

const val IMGBITS_MASK: UInt = 0xe000000u

const val IMGANIM_ANIMATED: UInt = 0x10000000u

const val IMGANIM_MASK: UInt = 0x10000000u

const val IMGTRANS_OPAQUE: UInt = 0x20000000u

const val IMGTRANS_MASK: UInt = 0x20000000u

const val DWN_COLORMODE: UInt = 0x3fu

const val DWN_DOWNLOADONLY: UInt = 0x40u

const val DWN_FORCEDITHER: UInt = 0x80u

const val DWN_RAWIMAGE: UInt = 0x100u

const val DWN_MIRRORIMAGE: UInt = 0x200u

val CLSID_IImgCtx: CValue<GUID> get() = guidOf(0x3050f3d6u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

const val IIS_MD_LOCAL_MACHINE_PATH: String = "LM"

const val IIS_MD_INSTANCE_ROOT: String = "Root"

const val IIS_MD_ISAPI_FILTERS: String = "/Filters"

const val IIS_MD_SVC_INFO_PATH: String = "Info"

const val IIS_MD_ADSI_SCHEMA_PATH_A: String = "/Schema"

const val IIS_MD_ADSI_SCHEMA_PATH_W: String = "/Schema"

const val IIS_MD_ADSI_METAID_BEGIN: UInt = 0x1fbd0u

const val IIS_MD_UT_SERVER: UInt = 0x1u

const val IIS_MD_UT_FILE: UInt = 0x2u

const val IIS_MD_UT_WAM: UInt = 0x64u

const val ASP_MD_UT_APP: UInt = 0x65u

const val IIS_MD_UT_END_RESERVED: UInt = 0x7d0u

const val IIS_MD_ID_BEGIN_RESERVED: UInt = 0x1u

const val IIS_MD_ID_END_RESERVED: UInt = 0x7fffu

const val ASP_MD_ID_BEGIN_RESERVED: UInt = 0x7000u

const val ASP_MD_ID_END_RESERVED: UInt = 0x74ffu

const val WAM_MD_ID_BEGIN_RESERVED: UInt = 0x7500u

const val WAM_MD_ID_END_RESERVED: UInt = 0x7fffu

const val FP_MD_ID_BEGIN_RESERVED: UInt = 0x8000u

const val FP_MD_ID_END_RESERVED: UInt = 0x8fffu

const val SMTP_MD_ID_BEGIN_RESERVED: UInt = 0x9000u

const val SMTP_MD_ID_END_RESERVED: UInt = 0x9fffu

const val POP3_MD_ID_BEGIN_RESERVED: UInt = 0xa000u

const val POP3_MD_ID_END_RESERVED: UInt = 0xafffu

const val NNTP_MD_ID_BEGIN_RESERVED: UInt = 0xb000u

const val NNTP_MD_ID_END_RESERVED: UInt = 0xbfffu

const val IMAP_MD_ID_BEGIN_RESERVED: UInt = 0xc000u

const val IMAP_MD_ID_END_RESERVED: UInt = 0xcfffu

const val MSCS_MD_ID_BEGIN_RESERVED: UInt = 0xd000u

const val MSCS_MD_ID_END_RESERVED: UInt = 0xdfffu

const val APPCTR_MD_ID_BEGIN_RESERVED: UInt = 0xe000u

const val APPCTR_MD_ID_END_RESERVED: UInt = 0xefffu

const val USER_MD_ID_BASE_RESERVED: UInt = 0xffffu

const val IIS_MD_SERVER_BASE: UInt = 0x3e8u

const val MD_MAX_BANDWIDTH: UInt = 0x3e8u

const val MD_KEY_TYPE: UInt = 0x3eau

const val MD_MAX_BANDWIDTH_BLOCKED: UInt = 0x3ebu

const val MD_SCHEMA_METAID: UInt = 0x3ecu

const val MD_SERVER_COMMAND: UInt = 0x3f4u

const val MD_CONNECTION_TIMEOUT: UInt = 0x3f5u

const val MD_MAX_CONNECTIONS: UInt = 0x3f6u

const val MD_SERVER_COMMENT: UInt = 0x3f7u

const val MD_SERVER_STATE: UInt = 0x3f8u

const val MD_SERVER_AUTOSTART: UInt = 0x3f9u

const val MD_SERVER_SIZE: UInt = 0x3fau

const val MD_SERVER_LISTEN_BACKLOG: UInt = 0x3fbu

const val MD_SERVER_LISTEN_TIMEOUT: UInt = 0x3fcu

const val MD_DOWNLEVEL_ADMIN_INSTANCE: UInt = 0x3fdu

const val MD_LEVELS_TO_SCAN: UInt = 0x3feu

const val MD_SERVER_BINDINGS: UInt = 0x3ffu

const val MD_MAX_ENDPOINT_CONNECTIONS: UInt = 0x400u

const val MD_SERVER_CONFIGURATION_INFO: UInt = 0x403u

const val MD_IISADMIN_EXTENSIONS: UInt = 0x404u

const val MD_DISABLE_SOCKET_POOLING: UInt = 0x405u

const val MD_METADATA_ID_REGISTRATION: UInt = 0x406u

const val IIS_MD_HTTP_BASE: UInt = 0x7d0u

const val MD_SECURE_BINDINGS: UInt = 0x7e5u

const val MD_BINDINGS: UInt = 0x7e6u

const val MD_ENABLEDPROTOCOLS: UInt = 0x7e7u

const val MD_FILTER_LOAD_ORDER: UInt = 0x7f8u

const val MD_FILTER_IMAGE_PATH: UInt = 0x7f9u

const val MD_FILTER_STATE: UInt = 0x7fau

const val MD_FILTER_ENABLED: UInt = 0x7fbu

const val MD_FILTER_FLAGS: UInt = 0x7fcu

const val MD_FILTER_DESCRIPTION: UInt = 0x7fdu

const val MD_FILTER_ENABLE_CACHE: UInt = 0x7feu

const val MD_ADV_NOTIFY_PWD_EXP_IN_DAYS: UInt = 0x80fu

const val MD_ADV_CACHE_TTL: UInt = 0x810u

const val MD_NET_LOGON_WKS: UInt = 0x811u

const val MD_USE_HOST_NAME: UInt = 0x812u

const val MD_AUTH_CHANGE_FLAGS: UInt = 0x814u

const val MD_PROCESS_NTCR_IF_LOGGED_ON: UInt = 0x816u

const val MD_FRONTPAGE_WEB: UInt = 0x818u

const val MD_IN_PROCESS_ISAPI_APPS: UInt = 0x819u

const val MD_AUTH_CHANGE_URL: UInt = 0x80cu

const val MD_AUTH_EXPIRED_URL: UInt = 0x80du

const val MD_AUTH_EXPIRED_UNSECUREURL: UInt = 0x813u

const val MD_ALLOW_PATH_INFO_FOR_SCRIPT_MAPPINGS: UInt = 0x82fu

const val MD_APP_FRIENDLY_NAME: UInt = 0x836u

const val MD_APP_ROOT: UInt = 0x837u

const val MD_APP_ISOLATED: UInt = 0x838u

const val MD_APP_WAM_CLSID: UInt = 0x839u

const val MD_APP_PACKAGE_ID: UInt = 0x83au

const val MD_APP_PACKAGE_NAME: UInt = 0x83bu

const val MD_APP_OOP_RECOVER_LIMIT: UInt = 0x83eu

const val MD_APP_PERIODIC_RESTART_TIME: UInt = 0x83fu

const val MD_APP_PERIODIC_RESTART_REQUESTS: UInt = 0x840u

const val MD_APP_PERIODIC_RESTART_SCHEDULE: UInt = 0x841u

const val MD_APP_SHUTDOWN_TIME_LIMIT: UInt = 0x842u

const val MD_ADMIN_INSTANCE: UInt = 0x843u

const val MD_NOT_DELETABLE: UInt = 0x844u

const val MD_APP_TRACE_URL_LIST: UInt = 0x846u

const val MD_CENTRAL_W3C_LOGGING_ENABLED: UInt = 0x847u

const val MD_CUSTOM_ERROR_DESC: UInt = 0x848u

const val MD_CAL_VC_PER_CONNECT: UInt = 0x852u

const val MD_CAL_AUTH_RESERVE_TIMEOUT: UInt = 0x853u

const val MD_CAL_SSL_RESERVE_TIMEOUT: UInt = 0x854u

const val MD_CAL_W3_ERROR: UInt = 0x855u

const val MD_CPU_CGI_ENABLED: UInt = 0x85cu

const val MD_CPU_APP_ENABLED: UInt = 0x85du

const val MD_CPU_LIMITS_ENABLED: UInt = 0x85fu

const val MD_CPU_RESET_INTERVAL: UInt = 0x860u

const val MD_CPU_LOGGING_INTERVAL: UInt = 0x861u

const val MD_CPU_LOGGING_OPTIONS: UInt = 0x862u

const val MD_CPU_CGI_LIMIT: UInt = 0x864u

const val MD_CPU_LIMIT_LOGEVENT: UInt = 0x865u

const val MD_CPU_LIMIT_PRIORITY: UInt = 0x866u

const val MD_CPU_LIMIT_PROCSTOP: UInt = 0x867u

const val MD_CPU_LIMIT_PAUSE: UInt = 0x868u

const val MD_SET_HOST_NAME: UInt = 0x86au

const val MD_CPU_DISABLE_ALL_LOGGING: UInt = 0x0u

const val MD_CPU_ENABLE_ALL_PROC_LOGGING: UInt = 0x1u

const val MD_CPU_ENABLE_CGI_LOGGING: UInt = 0x2u

const val MD_CPU_ENABLE_APP_LOGGING: UInt = 0x4u

const val MD_CPU_ENABLE_EVENT: UInt = 0x1u

const val MD_CPU_ENABLE_PROC_TYPE: UInt = 0x2u

const val MD_CPU_ENABLE_USER_TIME: UInt = 0x4u

const val MD_CPU_ENABLE_KERNEL_TIME: UInt = 0x8u

const val MD_CPU_ENABLE_PAGE_FAULTS: UInt = 0x10u

const val MD_CPU_ENABLE_TOTAL_PROCS: UInt = 0x20u

const val MD_CPU_ENABLE_ACTIVE_PROCS: UInt = 0x40u

const val MD_CPU_ENABLE_TERMINATED_PROCS: UInt = 0x80u

const val MD_CPU_ENABLE_LOGGING: UInt = 0x80000000u

const val MD_ISAPI_RESTRICTION_LIST: UInt = 0x873u

const val MD_CGI_RESTRICTION_LIST: UInt = 0x874u

const val MD_RESTRICTION_LIST_CUSTOM_DESC: UInt = 0x875u

const val MD_SECURITY_SETUP_REQUIRED: UInt = 0x876u

const val MD_APP_DEPENDENCIES: UInt = 0x877u

const val MD_WEB_SVC_EXT_RESTRICTION_LIST: UInt = 0x878u

const val MD_MD_SERVER_SS_AUTH_MAPPING: UInt = 0x898u

const val MD_CERT_NO_REVOC_CHECK: UInt = 0x1u

const val MD_CERT_CACHE_RETRIEVAL_ONLY: UInt = 0x2u

const val MD_CERT_CHECK_REVOCATION_FRESHNESS_TIME: UInt = 0x4u

const val MD_CERT_NO_USAGE_CHECK: UInt = 0x10000u

const val MD_HC_COMPRESSION_DIRECTORY: UInt = 0x8a2u

const val MD_HC_CACHE_CONTROL_HEADER: UInt = 0x8a3u

const val MD_HC_EXPIRES_HEADER: UInt = 0x8a4u

const val MD_HC_DO_DYNAMIC_COMPRESSION: UInt = 0x8a5u

const val MD_HC_DO_STATIC_COMPRESSION: UInt = 0x8a6u

const val MD_HC_DO_ON_DEMAND_COMPRESSION: UInt = 0x8a7u

const val MD_HC_DO_DISK_SPACE_LIMITING: UInt = 0x8a8u

const val MD_HC_NO_COMPRESSION_FOR_HTTP_10: UInt = 0x8a9u

const val MD_HC_NO_COMPRESSION_FOR_PROXIES: UInt = 0x8aau

const val MD_HC_NO_COMPRESSION_FOR_RANGE: UInt = 0x8abu

const val MD_HC_SEND_CACHE_HEADERS: UInt = 0x8acu

const val MD_HC_MAX_DISK_SPACE_USAGE: UInt = 0x8adu

const val MD_HC_IO_BUFFER_SIZE: UInt = 0x8aeu

const val MD_HC_COMPRESSION_BUFFER_SIZE: UInt = 0x8afu

const val MD_HC_MAX_QUEUE_LENGTH: UInt = 0x8b0u

const val MD_HC_FILES_DELETED_PER_DISK_FREE: UInt = 0x8b1u

const val MD_HC_MIN_FILE_SIZE_FOR_COMP: UInt = 0x8b2u

const val MD_HC_COMPRESSION_DLL: UInt = 0x8bdu

const val MD_HC_FILE_EXTENSIONS: UInt = 0x8beu

const val MD_HC_MIME_TYPE: UInt = 0x8bfu

const val MD_HC_PRIORITY: UInt = 0x8c0u

const val MD_HC_DYNAMIC_COMPRESSION_LEVEL: UInt = 0x8c1u

const val MD_HC_ON_DEMAND_COMP_LEVEL: UInt = 0x8c2u

const val MD_HC_CREATE_FLAGS: UInt = 0x8c3u

const val MD_HC_SCRIPT_FILE_EXTENSIONS: UInt = 0x8c4u

const val MD_HC_DO_NAMESPACE_DYNAMIC_COMPRESSION: UInt = 0x8cfu

const val MD_HC_DO_NAMESPACE_STATIC_COMPRESSION: UInt = 0x8d0u

const val MD_WIN32_ERROR: UInt = 0x44bu

const val IIS_MD_VR_BASE: UInt = 0xbb8u

const val MD_VR_PATH: UInt = 0xbb9u

const val MD_VR_USERNAME: UInt = 0xbbau

const val MD_VR_PASSWORD: UInt = 0xbbbu

const val MD_VR_PASSTHROUGH: UInt = 0xbbeu

const val MD_VR_NO_CACHE: UInt = 0xbbfu

const val MD_VR_IGNORE_TRANSLATE: UInt = 0xbc0u

const val IIS_MD_LOG_BASE: UInt = 0xfa0u

const val MD_LOG_TYPE: UInt = 0xfa0u

const val MD_LOGFILE_DIRECTORY: UInt = 0xfa1u

const val MD_LOG_UNUSED1: UInt = 0xfa2u

const val MD_LOGFILE_PERIOD: UInt = 0xfa3u

const val MD_LOGFILE_TRUNCATE_SIZE: UInt = 0xfa4u

const val MD_LOG_PLUGIN_MOD_ID: UInt = 0xfa5u

const val MD_LOG_PLUGIN_UI_ID: UInt = 0xfa6u

const val MD_LOGSQL_DATA_SOURCES: UInt = 0xfa7u

const val MD_LOGSQL_TABLE_NAME: UInt = 0xfa8u

const val MD_LOGSQL_USER_NAME: UInt = 0xfa9u

const val MD_LOGSQL_PASSWORD: UInt = 0xfaau

const val MD_LOG_PLUGIN_ORDER: UInt = 0xfabu

const val MD_LOG_PLUGINS_AVAILABLE: UInt = 0xfacu

const val MD_LOGEXT_FIELD_MASK: UInt = 0xfadu

const val MD_LOGEXT_FIELD_MASK2: UInt = 0xfaeu

const val MD_LOGFILE_LOCALTIME_ROLLOVER: UInt = 0xfafu

const val IIS_MD_LOG_LAST: UInt = 0xfafu

const val MD_GLOBAL_BINARY_LOGGING_ENABLED: UInt = 0xfb0u

const val MD_LOG_TYPE_DISABLED: UInt = 0x0u

const val MD_LOG_TYPE_ENABLED: UInt = 0x1u

const val MD_LOGFILE_PERIOD_NONE: UInt = 0x0u

const val MD_LOGFILE_PERIOD_MAXSIZE: UInt = 0x0u

const val MD_LOGFILE_PERIOD_DAILY: UInt = 0x1u

const val MD_LOGFILE_PERIOD_WEEKLY: UInt = 0x2u

const val MD_LOGFILE_PERIOD_MONTHLY: UInt = 0x3u

const val MD_LOGFILE_PERIOD_HOURLY: UInt = 0x4u

const val MD_EXTLOG_DATE: UInt = 0x1u

const val MD_EXTLOG_TIME: UInt = 0x2u

const val MD_EXTLOG_CLIENT_IP: UInt = 0x4u

const val MD_EXTLOG_USERNAME: UInt = 0x8u

const val MD_EXTLOG_SITE_NAME: UInt = 0x10u

const val MD_EXTLOG_COMPUTER_NAME: UInt = 0x20u

const val MD_EXTLOG_SERVER_IP: UInt = 0x40u

const val MD_EXTLOG_METHOD: UInt = 0x80u

const val MD_EXTLOG_URI_STEM: UInt = 0x100u

const val MD_EXTLOG_URI_QUERY: UInt = 0x200u

const val MD_EXTLOG_HTTP_STATUS: UInt = 0x400u

const val MD_EXTLOG_WIN32_STATUS: UInt = 0x800u

const val MD_EXTLOG_BYTES_SENT: UInt = 0x1000u

const val MD_EXTLOG_BYTES_RECV: UInt = 0x2000u

const val MD_EXTLOG_TIME_TAKEN: UInt = 0x4000u

const val MD_EXTLOG_SERVER_PORT: UInt = 0x8000u

const val MD_EXTLOG_USER_AGENT: UInt = 0x10000u

const val MD_EXTLOG_COOKIE: UInt = 0x20000u

const val MD_EXTLOG_REFERER: UInt = 0x40000u

const val MD_EXTLOG_PROTOCOL_VERSION: UInt = 0x80000u

const val MD_EXTLOG_HOST: UInt = 0x100000u

const val MD_EXTLOG_HTTP_SUB_STATUS: UInt = 0x200000u

const val IIS_MD_LOGCUSTOM_BASE: UInt = 0x1194u

const val MD_LOGCUSTOM_PROPERTY_NAME: UInt = 0x1195u

const val MD_LOGCUSTOM_PROPERTY_HEADER: UInt = 0x1196u

const val MD_LOGCUSTOM_PROPERTY_ID: UInt = 0x1197u

const val MD_LOGCUSTOM_PROPERTY_MASK: UInt = 0x1198u

const val MD_LOGCUSTOM_PROPERTY_DATATYPE: UInt = 0x1199u

const val MD_LOGCUSTOM_SERVICES_STRING: UInt = 0x119au

const val MD_CPU_LOGGING_MASK: UInt = 0x119bu

const val MD_LOGCUSTOM_PROPERTY_NODE_ID: UInt = 0x119cu

const val IIS_MD_LOGCUSTOM_LAST: UInt = 0x119cu

const val MD_LOGCUSTOM_DATATYPE_INT: UInt = 0x0u

const val MD_LOGCUSTOM_DATATYPE_UINT: UInt = 0x1u

const val MD_LOGCUSTOM_DATATYPE_LONG: UInt = 0x2u

const val MD_LOGCUSTOM_DATATYPE_ULONG: UInt = 0x3u

const val MD_LOGCUSTOM_DATATYPE_FLOAT: UInt = 0x4u

const val MD_LOGCUSTOM_DATATYPE_DOUBLE: UInt = 0x5u

const val MD_LOGCUSTOM_DATATYPE_LPSTR: UInt = 0x6u

const val MD_LOGCUSTOM_DATATYPE_LPWSTR: UInt = 0x7u

const val MD_NOTIFY_SECURE_PORT: UInt = 0x1u

const val MD_NOTIFY_NONSECURE_PORT: UInt = 0x2u

const val MD_NOTIFY_READ_RAW_DATA: UInt = 0x8000u

const val MD_NOTIFY_PREPROC_HEADERS: UInt = 0x4000u

const val MD_NOTIFY_AUTHENTICATION: UInt = 0x2000u

const val MD_NOTIFY_URL_MAP: UInt = 0x1000u

const val MD_NOTIFY_ACCESS_DENIED: UInt = 0x800u

const val MD_NOTIFY_SEND_RESPONSE: UInt = 0x40u

const val MD_NOTIFY_SEND_RAW_DATA: UInt = 0x400u

const val MD_NOTIFY_LOG: UInt = 0x200u

const val MD_NOTIFY_END_OF_REQUEST: UInt = 0x80u

const val MD_NOTIFY_END_OF_NET_SESSION: UInt = 0x100u

const val MD_NOTIFY_AUTH_COMPLETE: UInt = 0x4000000u

const val MD_NOTIFY_ORDER_HIGH: UInt = 0x80000u

const val MD_NOTIFY_ORDER_MEDIUM: UInt = 0x40000u

const val MD_NOTIFY_ORDER_LOW: UInt = 0x20000u

const val MD_NOTIFY_ORDER_DEFAULT: UInt = 0x20000u

const val IIS_MD_FTP_BASE: UInt = 0x1388u

const val MD_EXIT_MESSAGE: UInt = 0x1389u

const val MD_GREETING_MESSAGE: UInt = 0x138au

const val MD_MAX_CLIENTS_MESSAGE: UInt = 0x138bu

const val MD_MSDOS_DIR_OUTPUT: UInt = 0x138cu

const val MD_ALLOW_ANONYMOUS: UInt = 0x138du

const val MD_ANONYMOUS_ONLY: UInt = 0x138eu

const val MD_LOG_ANONYMOUS: UInt = 0x138fu

const val MD_LOG_NONANONYMOUS: UInt = 0x1390u

const val MD_ALLOW_REPLACE_ON_RENAME: UInt = 0x1391u

const val MD_SHOW_4_DIGIT_YEAR: UInt = 0x1392u

const val MD_BANNER_MESSAGE: UInt = 0x1393u

const val MD_USER_ISOLATION: UInt = 0x1394u

const val MD_FTP_LOG_IN_UTF_8: UInt = 0x1395u

const val MD_AD_CONNECTIONS_USERNAME: UInt = 0x1396u

const val MD_AD_CONNECTIONS_PASSWORD: UInt = 0x1397u

const val MD_PASSIVE_PORT_RANGE: UInt = 0x1398u

const val MD_SUPPRESS_DEFAULT_BANNER: UInt = 0x1399u

const val MD_FTP_PASV_RESPONSE_IP: UInt = 0x139au

const val MD_FTP_KEEP_PARTIAL_UPLOADS: UInt = 0x139bu

const val MD_FTP_UTF8_FILE_NAMES: UInt = 0x139cu

const val MD_FTPS_SECURE_CONTROL_CHANNEL: UInt = 0x13bau

const val MD_FTPS_SECURE_DATA_CHANNEL: UInt = 0x13bbu

const val MD_FTPS_SECURE_ANONYMOUS: UInt = 0x13bcu

const val MD_FTPS_128_BITS: UInt = 0x13bdu

const val MD_FTPS_ALLOW_CCC: UInt = 0x13beu

const val IIS_MD_SSL_BASE: UInt = 0x157cu

const val MD_SSL_PUBLIC_KEY: UInt = 0x157cu

const val MD_SSL_PRIVATE_KEY: UInt = 0x157du

const val MD_SSL_KEY_PASSWORD: UInt = 0x157eu

const val MD_SSL_KEY_REQUEST: UInt = 0x157fu

const val MD_SSL_USE_DS_MAPPER: UInt = 0x158fu

const val MD_SSL_ALWAYS_NEGO_CLIENT_CERT: UInt = 0x1591u

const val IIS_MD_FILE_PROP_BASE: UInt = 0x1770u

const val MD_AUTHORIZATION: UInt = 0x1770u

const val MD_REALM: UInt = 0x1771u

const val MD_HTTP_EXPIRES: UInt = 0x1772u

const val MD_HTTP_PICS: UInt = 0x1773u

const val MD_HTTP_CUSTOM: UInt = 0x1774u

const val MD_DIRECTORY_BROWSING: UInt = 0x1775u

const val MD_DEFAULT_LOAD_FILE: UInt = 0x1776u

const val MD_CUSTOM_ERROR: UInt = 0x1778u

const val MD_FOOTER_DOCUMENT: UInt = 0x1779u

const val MD_FOOTER_ENABLED: UInt = 0x177au

const val MD_HTTP_REDIRECT: UInt = 0x177bu

const val MD_DEFAULT_LOGON_DOMAIN: UInt = 0x177cu

const val MD_LOGON_METHOD: UInt = 0x177du

const val MD_SCRIPT_MAPS: UInt = 0x177eu

const val MD_MIME_MAP: UInt = 0x177fu

const val MD_ACCESS_PERM: UInt = 0x1780u

const val MD_IP_SEC: UInt = 0x1783u

const val MD_ANONYMOUS_USER_NAME: UInt = 0x1784u

const val MD_ANONYMOUS_PWD: UInt = 0x1785u

const val MD_ANONYMOUS_USE_SUBAUTH: UInt = 0x1786u

const val MD_DONT_LOG: UInt = 0x1787u

const val MD_ADMIN_ACL: UInt = 0x178bu

const val MD_SSI_EXEC_DISABLED: UInt = 0x178cu

const val MD_DO_REVERSE_DNS: UInt = 0x178du

const val MD_SSL_ACCESS_PERM: UInt = 0x178eu

const val MD_AUTHORIZATION_PERSISTENCE: UInt = 0x178fu

const val MD_NTAUTHENTICATION_PROVIDERS: UInt = 0x1790u

const val MD_SCRIPT_TIMEOUT: UInt = 0x1791u

const val MD_CACHE_EXTENSIONS: UInt = 0x1792u

const val MD_CREATE_PROCESS_AS_USER: UInt = 0x1793u

const val MD_CREATE_PROC_NEW_CONSOLE: UInt = 0x1794u

const val MD_POOL_IDC_TIMEOUT: UInt = 0x1795u

const val MD_ALLOW_KEEPALIVES: UInt = 0x1796u

const val MD_IS_CONTENT_INDEXED: UInt = 0x1797u

const val MD_CC_NO_CACHE: UInt = 0x1799u

const val MD_CC_MAX_AGE: UInt = 0x179au

const val MD_CC_OTHER: UInt = 0x179bu

const val MD_REDIRECT_HEADERS: UInt = 0x179cu

const val MD_UPLOAD_READAHEAD_SIZE: UInt = 0x179du

const val MD_PUT_READ_SIZE: UInt = 0x179eu

const val MD_USE_DIGEST_SSP: UInt = 0x179fu

const val MD_ENABLE_URL_AUTHORIZATION: UInt = 0x17a0u

const val MD_URL_AUTHORIZATION_STORE_NAME: UInt = 0x17a1u

const val MD_URL_AUTHORIZATION_SCOPE_NAME: UInt = 0x17a2u

const val MD_MAX_REQUEST_ENTITY_ALLOWED: UInt = 0x17a3u

const val MD_PASSPORT_REQUIRE_AD_MAPPING: UInt = 0x17a4u

const val MD_URL_AUTHORIZATION_IMPERSONATION_LEVEL: UInt = 0x17a5u

const val MD_HTTP_FORWARDER_CUSTOM: UInt = 0x17a6u

const val MD_CUSTOM_DEPLOYMENT_DATA: UInt = 0x17a7u

const val MD_HTTPERRORS_EXISTING_RESPONSE: UInt = 0x17a8u

const val ASP_MD_SERVER_BASE: UInt = 0x1b58u

const val MD_ASP_BUFFERINGON: UInt = 0x1b58u

const val MD_ASP_LOGERRORREQUESTS: UInt = 0x1b59u

const val MD_ASP_SCRIPTERRORSSENTTOBROWSER: UInt = 0x1b5au

const val MD_ASP_SCRIPTERRORMESSAGE: UInt = 0x1b5bu

const val MD_ASP_SCRIPTFILECACHESIZE: UInt = 0x1b5cu

const val MD_ASP_SCRIPTENGINECACHEMAX: UInt = 0x1b5du

const val MD_ASP_SCRIPTTIMEOUT: UInt = 0x1b5eu

const val MD_ASP_SESSIONTIMEOUT: UInt = 0x1b5fu

const val MD_ASP_ENABLEPARENTPATHS: UInt = 0x1b60u

const val MD_ASP_MEMFREEFACTOR: UInt = 0x1b61u

const val MD_ASP_MINUSEDBLOCKS: UInt = 0x1b62u

const val MD_ASP_ALLOWSESSIONSTATE: UInt = 0x1b63u

const val MD_ASP_SCRIPTLANGUAGE: UInt = 0x1b64u

const val MD_ASP_QUEUETIMEOUT: UInt = 0x1b65u

const val MD_ASP_ALLOWOUTOFPROCCOMPONENTS: UInt = 0x1b66u

const val MD_ASP_ALLOWOUTOFPROCCMPNTS: UInt = 0x1b66u

const val MD_ASP_EXCEPTIONCATCHENABLE: UInt = 0x1b67u

const val MD_ASP_CODEPAGE: UInt = 0x1b68u

const val MD_ASP_SCRIPTLANGUAGELIST: UInt = 0x1b69u

const val MD_ASP_ENABLESERVERDEBUG: UInt = 0x1b6au

const val MD_ASP_ENABLECLIENTDEBUG: UInt = 0x1b6bu

const val MD_ASP_TRACKTHREADINGMODEL: UInt = 0x1b6cu

const val MD_ASP_ENABLEASPHTMLFALLBACK: UInt = 0x1b6du

const val MD_ASP_ENABLECHUNKEDENCODING: UInt = 0x1b6eu

const val MD_ASP_ENABLETYPELIBCACHE: UInt = 0x1b6fu

const val MD_ASP_ERRORSTONTLOG: UInt = 0x1b70u

const val MD_ASP_PROCESSORTHREADMAX: UInt = 0x1b71u

const val MD_ASP_REQEUSTQUEUEMAX: UInt = 0x1b72u

const val MD_ASP_ENABLEAPPLICATIONRESTART: UInt = 0x1b73u

const val MD_ASP_QUEUECONNECTIONTESTTIME: UInt = 0x1b74u

const val MD_ASP_SESSIONMAX: UInt = 0x1b75u

const val MD_ASP_THREADGATEENABLED: UInt = 0x1b76u

const val MD_ASP_THREADGATETIMESLICE: UInt = 0x1b77u

const val MD_ASP_THREADGATESLEEPDELAY: UInt = 0x1b78u

const val MD_ASP_THREADGATESLEEPMAX: UInt = 0x1b79u

const val MD_ASP_THREADGATELOADLOW: UInt = 0x1b7au

const val MD_ASP_THREADGATELOADHIGH: UInt = 0x1b7bu

const val MD_ASP_DISKTEMPLATECACHEDIRECTORY: UInt = 0x1b7cu

const val MD_ASP_MAXDISKTEMPLATECACHEFILES: UInt = 0x1b80u

const val MD_ASP_EXECUTEINMTA: UInt = 0x1b81u

const val MD_ASP_LCID: UInt = 0x1b82u

const val MD_ASP_KEEPSESSIONIDSECURE: UInt = 0x1b83u

const val MD_ASP_SERVICE_FLAGS: UInt = 0x1b84u

const val MD_ASP_SERVICE_FLAG_TRACKER: UInt = 0x1b85u

const val MD_ASP_SERVICE_FLAG_FUSION: UInt = 0x1b86u

const val MD_ASP_SERVICE_FLAG_PARTITIONS: UInt = 0x1b87u

const val MD_ASP_SERVICE_PARTITION_ID: UInt = 0x1b88u

const val MD_ASP_SERVICE_SXS_NAME: UInt = 0x1b89u

const val MD_ASP_SERVICE_ENABLE_TRACKER: UInt = 0x1u

const val MD_ASP_SERVICE_ENABLE_SXS: UInt = 0x2u

const val MD_ASP_SERVICE_USE_PARTITION: UInt = 0x4u

const val MD_ASP_CALCLINENUMBER: UInt = 0x1b8au

const val MD_ASP_RUN_ONEND_ANON: UInt = 0x1b8bu

const val MD_ASP_BUFFER_LIMIT: UInt = 0x1b8cu

const val MD_ASP_MAX_REQUEST_ENTITY_ALLOWED: UInt = 0x1b8du

const val MD_ASP_MAXREQUESTENTITY: UInt = 0x1b8du

const val MD_ASP_ID_LAST: UInt = 0x1b8du

const val WAM_MD_SERVER_BASE: UInt = 0x1d4cu

const val MD_WAM_USER_NAME: UInt = 0x1d4du

const val MD_WAM_PWD: UInt = 0x1d4eu

const val WEBDAV_MD_SERVER_BASE: UInt = 0x2134u

const val MD_WEBDAV_MAX_ATTRIBUTES_PER_ELEMENT: UInt = 0x2135u

const val IIS_MD_APPPOOL_BASE: UInt = 0x2328u

const val MD_APPPOOL_PERIODIC_RESTART_TIME: UInt = 0x2329u

const val MD_APPPOOL_PERIODIC_RESTART_REQUEST_COUNT: UInt = 0x232au

const val MD_APPPOOL_MAX_PROCESS_COUNT: UInt = 0x232bu

const val MD_APPPOOL_PINGING_ENABLED: UInt = 0x232cu

const val MD_APPPOOL_IDLE_TIMEOUT: UInt = 0x232du

const val MD_APPPOOL_RAPID_FAIL_PROTECTION_ENABLED: UInt = 0x232eu

const val MD_APPPOOL_SMP_AFFINITIZED: UInt = 0x232fu

const val MD_APPPOOL_SMP_AFFINITIZED_PROCESSOR_MASK: UInt = 0x2330u

const val MD_APPPOOL_ORPHAN_PROCESSES_FOR_DEBUGGING: UInt = 0x2331u

const val MD_APPPOOL_STARTUP_TIMELIMIT: UInt = 0x2333u

const val MD_APPPOOL_SHUTDOWN_TIMELIMIT: UInt = 0x2334u

const val MD_APPPOOL_PING_INTERVAL: UInt = 0x2335u

const val MD_APPPOOL_PING_RESPONSE_TIMELIMIT: UInt = 0x2336u

const val MD_APPPOOL_DISALLOW_OVERLAPPING_ROTATION: UInt = 0x2337u

const val MD_APPPOOL_UL_APPPOOL_QUEUE_LENGTH: UInt = 0x2339u

const val MD_APPPOOL_DISALLOW_ROTATION_ON_CONFIG_CHANGE: UInt = 0x233au

const val MD_APPPOOL_PERIODIC_RESTART_SCHEDULE: UInt = 0x233cu

const val MD_APPPOOL_IDENTITY_TYPE: UInt = 0x233du

const val MD_CPU_ACTION: UInt = 0x233eu

const val MD_CPU_LIMIT: UInt = 0x233fu

const val MD_APPPOOL_PERIODIC_RESTART_MEMORY: UInt = 0x2340u

const val MD_APPPOOL_COMMAND: UInt = 0x2342u

const val MD_APPPOOL_STATE: UInt = 0x2343u

const val MD_APPPOOL_AUTO_START: UInt = 0x2344u

const val MD_RAPID_FAIL_PROTECTION_INTERVAL: UInt = 0x2345u

const val MD_RAPID_FAIL_PROTECTION_MAX_CRASHES: UInt = 0x2346u

const val MD_APPPOOL_ORPHAN_ACTION_EXE: UInt = 0x2347u

const val MD_APPPOOL_ORPHAN_ACTION_PARAMS: UInt = 0x2348u

const val MB_DONT_IMPERSONATE: UInt = 0x2349u

const val MD_LOAD_BALANCER_CAPABILITIES: UInt = 0x234au

const val MD_APPPOOL_AUTO_SHUTDOWN_EXE: UInt = 0x234bu

const val MD_APPPOOL_AUTO_SHUTDOWN_PARAMS: UInt = 0x234cu

const val MD_APP_POOL_LOG_EVENT_ON_RECYCLE: UInt = 0x234du

const val MD_APPPOOL_PERIODIC_RESTART_PRIVATE_MEMORY: UInt = 0x234eu

const val MD_APPPOOL_MANAGED_RUNTIME_VERSION: UInt = 0x234fu

const val MD_APPPOOL_32_BIT_APP_ON_WIN64: UInt = 0x2350u

const val MD_APPPOOL_MANAGED_PIPELINE_MODE: UInt = 0x2351u

const val MD_APP_POOL_LOG_EVENT_ON_PROCESSMODEL: UInt = 0x2352u

const val MD_APPPOOL_EMULATION_ON_WINARM64: UInt = 0x2353u

const val MD_APP_POOL_PROCESSMODEL_IDLE_TIMEOUT: UInt = 0x1u

const val MD_APP_POOL_RECYCLE_TIME: UInt = 0x1u

const val MD_APP_POOL_RECYCLE_REQUESTS: UInt = 0x2u

const val MD_APP_POOL_RECYCLE_SCHEDULE: UInt = 0x4u

const val MD_APP_POOL_RECYCLE_MEMORY: UInt = 0x8u

const val MD_APP_POOL_RECYCLE_ISAPI_UNHEALTHY: UInt = 0x10u

const val MD_APP_POOL_RECYCLE_ON_DEMAND: UInt = 0x20u

const val MD_APP_POOL_RECYCLE_CONFIG_CHANGE: UInt = 0x40u

const val MD_APP_POOL_RECYCLE_PRIVATE_MEMORY: UInt = 0x80u

const val MD_CPU_NO_ACTION: UInt = 0x0u

const val MD_CPU_KILL_W3WP: UInt = 0x1u

const val MD_CPU_TRACE: UInt = 0x2u

const val MD_CPU_THROTTLE: UInt = 0x3u

const val MD_APPPOOL_COMMAND_START: UInt = 0x1u

const val MD_APPPOOL_COMMAND_STOP: UInt = 0x2u

const val MD_APPPOOL_STATE_STARTING: UInt = 0x1u

const val MD_APPPOOL_STATE_STARTED: UInt = 0x2u

const val MD_APPPOOL_STATE_STOPPING: UInt = 0x3u

const val MD_APPPOOL_STATE_STOPPED: UInt = 0x4u

const val MD_APPPOOL_IDENTITY_TYPE_LOCALSYSTEM: UInt = 0x0u

const val MD_APPPOOL_IDENTITY_TYPE_LOCALSERVICE: UInt = 0x1u

const val MD_APPPOOL_IDENTITY_TYPE_NETWORKSERVICE: UInt = 0x2u

const val MD_APPPOOL_IDENTITY_TYPE_SPECIFICUSER: UInt = 0x3u

const val MD_LOAD_BALANCER_CAPABILITIES_BASIC: UInt = 0x1u

const val MD_LOAD_BALANCER_CAPABILITIES_SOPHISTICATED: UInt = 0x2u

const val IIS_MD_APP_BASE: UInt = 0x238cu

const val MD_APP_APPPOOL_ID: UInt = 0x238du

const val MD_APP_ALLOW_TRANSIENT_REGISTRATION: UInt = 0x238eu

const val MD_APP_AUTO_START: UInt = 0x238fu

const val MD_APPPOOL_PERIODIC_RESTART_CONNECTIONS: UInt = 0x2390u

const val MD_APPPOOL_APPPOOL_ID: UInt = 0x23f1u

const val MD_APPPOOL_ALLOW_TRANSIENT_REGISTRATION: UInt = 0x23f2u

const val IIS_MD_GLOBAL_BASE: UInt = 0x23f0u

const val MD_MAX_GLOBAL_BANDWIDTH: UInt = 0x23f1u

const val MD_MAX_GLOBAL_CONNECTIONS: UInt = 0x23f2u

const val MD_GLOBAL_STANDARD_APP_MODE_ENABLED: UInt = 0x23f3u

const val MD_HEADER_WAIT_TIMEOUT: UInt = 0x23f4u

const val MD_MIN_FILE_BYTES_PER_SEC: UInt = 0x23f5u

const val MD_GLOBAL_LOG_IN_UTF_8: UInt = 0x23f6u

const val MD_DEMAND_START_THRESHOLD: UInt = 0x23f7u

const val MD_GLOBAL_SESSIONKEY: UInt = 0x270fu

const val MD_ROOT_ENABLE_EDIT_WHILE_RUNNING: UInt = 0x270eu

const val MD_GLOBAL_CHANGE_NUMBER: UInt = 0x270du

const val MD_ROOT_ENABLE_HISTORY: UInt = 0x270cu

const val MD_ROOT_MAX_HISTORY_FILES: UInt = 0x270bu

const val MD_GLOBAL_EDIT_WHILE_RUNNING_MAJOR_VERSION_NUMBER: UInt = 0x270au

const val MD_GLOBAL_EDIT_WHILE_RUNNING_MINOR_VERSION_NUMBER: UInt = 0x2709u

const val MD_GLOBAL_XMLSCHEMATIMESTAMP: UInt = 0x2708u

const val MD_GLOBAL_BINSCHEMATIMESTAMP: UInt = 0x2707u

const val MD_COMMENTS: UInt = 0x2706u

const val MD_LOCATION: UInt = 0x2705u

const val MD_MAX_ERROR_FILES: UInt = 0x2704u

const val MD_STOP_LISTENING: UInt = 0x2703u

const val MD_AUTH_ANONYMOUS: UInt = 0x1u

const val MD_AUTH_BASIC: UInt = 0x2u

const val MD_AUTH_NT: UInt = 0x4u

const val MD_AUTH_MD5: UInt = 0x10u

const val MD_AUTH_PASSPORT: UInt = 0x40u

const val MD_AUTH_SINGLEREQUEST: UInt = 0x40u

const val MD_AUTH_SINGLEREQUESTIFPROXY: UInt = 0x80u

const val MD_AUTH_SINGLEREQUESTALWAYSIFPROXY: UInt = 0x100u

const val MD_ACCESS_READ: UInt = 0x1u

const val MD_ACCESS_WRITE: UInt = 0x2u

const val MD_ACCESS_EXECUTE: UInt = 0x4u

const val MD_ACCESS_SOURCE: UInt = 0x10u

const val MD_ACCESS_SCRIPT: UInt = 0x200u

const val MD_ACCESS_NO_REMOTE_WRITE: UInt = 0x400u

const val MD_ACCESS_NO_REMOTE_READ: UInt = 0x1000u

const val MD_ACCESS_NO_REMOTE_EXECUTE: UInt = 0x2000u

const val MD_ACCESS_NO_REMOTE_SCRIPT: UInt = 0x4000u

const val MD_ACCESS_NO_PHYSICAL_DIR: UInt = 0x8000u

const val MD_ACCESS_SSL: UInt = 0x8u

const val MD_ACCESS_NEGO_CERT: UInt = 0x20u

const val MD_ACCESS_REQUIRE_CERT: UInt = 0x40u

const val MD_ACCESS_MAP_CERT: UInt = 0x80u

const val MD_ACCESS_SSL128: UInt = 0x100u

const val MD_ACCESS_MASK: UInt = 0xffffu

const val MD_DIRBROW_SHOW_DATE: UInt = 0x2u

const val MD_DIRBROW_SHOW_TIME: UInt = 0x4u

const val MD_DIRBROW_SHOW_SIZE: UInt = 0x8u

const val MD_DIRBROW_SHOW_EXTENSION: UInt = 0x10u

const val MD_DIRBROW_LONG_DATE: UInt = 0x20u

const val MD_DIRBROW_ENABLED: UInt = 0x80000000u

const val MD_DIRBROW_LOADDEFAULT: UInt = 0x40000000u

const val MD_LOGON_INTERACTIVE: UInt = 0x0u

const val MD_LOGON_BATCH: UInt = 0x1u

const val MD_LOGON_NETWORK: UInt = 0x2u

const val MD_LOGON_NETWORK_CLEARTEXT: UInt = 0x3u

const val MD_PASSPORT_NO_MAPPING: UInt = 0x0u

const val MD_PASSPORT_TRY_MAPPING: UInt = 0x1u

const val MD_PASSPORT_NEED_MAPPING: UInt = 0x2u

const val MD_NOTIFEXAUTH_NTLMSSL: UInt = 0x1u

const val MD_FILTER_STATE_LOADED: UInt = 0x1u

const val MD_FILTER_STATE_UNLOADED: UInt = 0x4u

const val MD_SERVER_STATE_STARTING: UInt = 0x1u

const val MD_SERVER_STATE_STARTED: UInt = 0x2u

const val MD_SERVER_STATE_STOPPING: UInt = 0x3u

const val MD_SERVER_STATE_STOPPED: UInt = 0x4u

const val MD_SERVER_STATE_PAUSING: UInt = 0x5u

const val MD_SERVER_STATE_PAUSED: UInt = 0x6u

const val MD_SERVER_STATE_CONTINUING: UInt = 0x7u

const val MD_SERVER_COMMAND_START: UInt = 0x1u

const val MD_SERVER_COMMAND_STOP: UInt = 0x2u

const val MD_SERVER_COMMAND_PAUSE: UInt = 0x3u

const val MD_SERVER_COMMAND_CONTINUE: UInt = 0x4u

const val MD_SERVER_SIZE_SMALL: UInt = 0x0u

const val MD_SERVER_SIZE_MEDIUM: UInt = 0x1u

const val MD_SERVER_SIZE_LARGE: UInt = 0x2u

const val MD_SERVER_CONFIG_SSL_40: UInt = 0x1u

const val MD_SERVER_CONFIG_SSL_128: UInt = 0x2u

const val MD_SERVER_CONFIG_ALLOW_ENCRYPT: UInt = 0x4u

const val MD_SERVER_CONFIG_AUTO_PW_SYNC: UInt = 0x8u

const val MD_SCRIPTMAPFLAG_SCRIPT: UInt = 0x1u

const val MD_SCRIPTMAPFLAG_CHECK_PATH_INFO: UInt = 0x4u

const val MD_SCRIPTMAPFLAG_ALLOWED_ON_READ_DIR: UInt = 0x1u

const val MD_AUTH_CHANGE_UNSECURE: UInt = 0x1u

const val MD_AUTH_CHANGE_DISABLE: UInt = 0x2u

const val MD_AUTH_ADVNOTIFY_DISABLE: UInt = 0x4u

const val MD_NETLOGON_WKS_NONE: UInt = 0x0u

const val MD_NETLOGON_WKS_IP: UInt = 0x1u

const val MD_NETLOGON_WKS_DNS: UInt = 0x2u

const val MD_ERROR_SUB400_INVALID_DESTINATION: UInt = 0x1u

const val MD_ERROR_SUB400_INVALID_DEPTH: UInt = 0x2u

const val MD_ERROR_SUB400_INVALID_IF: UInt = 0x3u

const val MD_ERROR_SUB400_INVALID_OVERWRITE: UInt = 0x4u

const val MD_ERROR_SUB400_INVALID_TRANSLATE: UInt = 0x5u

const val MD_ERROR_SUB400_INVALID_REQUEST_BODY: UInt = 0x6u

const val MD_ERROR_SUB400_INVALID_CONTENT_LENGTH: UInt = 0x7u

const val MD_ERROR_SUB400_INVALID_TIMEOUT: UInt = 0x8u

const val MD_ERROR_SUB400_INVALID_LOCK_TOKEN: UInt = 0x9u

const val MD_ERROR_SUB400_INVALID_XFF_HEADER: UInt = 0xau

const val MD_ERROR_SUB400_INVALID_WEBSOCKET_REQUEST: UInt = 0xbu

const val MD_ERROR_SUB401_LOGON: UInt = 0x1u

const val MD_ERROR_SUB401_LOGON_CONFIG: UInt = 0x2u

const val MD_ERROR_SUB401_LOGON_ACL: UInt = 0x3u

const val MD_ERROR_SUB401_FILTER: UInt = 0x4u

const val MD_ERROR_SUB401_APPLICATION: UInt = 0x5u

const val MD_ERROR_SUB401_URLAUTH_POLICY: UInt = 0x7u

const val MD_ERROR_SUB403_EXECUTE_ACCESS_DENIED: UInt = 0x1u

const val MD_ERROR_SUB403_READ_ACCESS_DENIED: UInt = 0x2u

const val MD_ERROR_SUB403_WRITE_ACCESS_DENIED: UInt = 0x3u

const val MD_ERROR_SUB403_SSL_REQUIRED: UInt = 0x4u

const val MD_ERROR_SUB403_SSL128_REQUIRED: UInt = 0x5u

const val MD_ERROR_SUB403_ADDR_REJECT: UInt = 0x6u

const val MD_ERROR_SUB403_CERT_REQUIRED: UInt = 0x7u

const val MD_ERROR_SUB403_SITE_ACCESS_DENIED: UInt = 0x8u

const val MD_ERROR_SUB403_TOO_MANY_USERS: UInt = 0x9u

const val MD_ERROR_SUB403_INVALID_CNFG: UInt = 0xau

const val MD_ERROR_SUB403_PWD_CHANGE: UInt = 0xbu

const val MD_ERROR_SUB403_MAPPER_DENY_ACCESS: UInt = 0xcu

const val MD_ERROR_SUB403_CERT_REVOKED: UInt = 0xdu

const val MD_ERROR_SUB403_DIR_LIST_DENIED: UInt = 0xeu

const val MD_ERROR_SUB403_CAL_EXCEEDED: UInt = 0xfu

const val MD_ERROR_SUB403_CERT_BAD: UInt = 0x10u

const val MD_ERROR_SUB403_CERT_TIME_INVALID: UInt = 0x11u

const val MD_ERROR_SUB403_APPPOOL_DENIED: UInt = 0x12u

const val MD_ERROR_SUB403_INSUFFICIENT_PRIVILEGE_FOR_CGI: UInt = 0x13u

const val MD_ERROR_SUB403_PASSPORT_LOGIN_FAILURE: UInt = 0x14u

const val MD_ERROR_SUB403_SOURCE_ACCESS_DENIED: UInt = 0x15u

const val MD_ERROR_SUB403_INFINITE_DEPTH_DENIED: UInt = 0x16u

const val MD_ERROR_SUB403_LOCK_TOKEN_REQUIRED: UInt = 0x17u

const val MD_ERROR_SUB403_VALIDATION_FAILURE: UInt = 0x18u

const val MD_ERROR_SUB404_SITE_NOT_FOUND: UInt = 0x1u

const val MD_ERROR_SUB404_DENIED_BY_POLICY: UInt = 0x2u

const val MD_ERROR_SUB404_DENIED_BY_MIMEMAP: UInt = 0x3u

const val MD_ERROR_SUB404_NO_HANDLER: UInt = 0x4u

const val MD_ERROR_SUB404_URL_SEQUENCE_DENIED: UInt = 0x5u

const val MD_ERROR_SUB404_VERB_DENIED: UInt = 0x6u

const val MD_ERROR_SUB404_FILE_EXTENSION_DENIED: UInt = 0x7u

const val MD_ERROR_SUB404_HIDDEN_SEGMENT: UInt = 0x8u

const val MD_ERROR_SUB404_FILE_ATTRIBUTE_HIDDEN: UInt = 0x9u

const val MD_ERROR_SUB404_URL_DOUBLE_ESCAPED: UInt = 0xbu

const val MD_ERROR_SUB404_URL_HAS_HIGH_BIT_CHARS: UInt = 0xcu

const val MD_ERROR_SUB404_URL_TOO_LONG: UInt = 0xeu

const val MD_ERROR_SUB404_QUERY_STRING_TOO_LONG: UInt = 0xfu

const val MD_ERROR_SUB404_STATICFILE_DAV: UInt = 0x10u

const val MD_ERROR_SUB404_PRECONDITIONED_HANDLER: UInt = 0x11u

const val MD_ERROR_SUB404_QUERY_STRING_SEQUENCE_DENIED: UInt = 0x12u

const val MD_ERROR_SUB404_DENIED_BY_FILTERING_RULE: UInt = 0x13u

const val MD_ERROR_SUB404_TOO_MANY_URL_SEGMENTS: UInt = 0x14u

const val MD_ERROR_SUB413_CONTENT_LENGTH_TOO_LARGE: UInt = 0x1u

const val MD_ERROR_SUB423_LOCK_TOKEN_SUBMITTED: UInt = 0x1u

const val MD_ERROR_SUB423_NO_CONFLICTING_LOCK: UInt = 0x2u

const val MD_ERROR_SUB500_UNC_ACCESS: UInt = 0x10u

const val MD_ERROR_SUB500_URLAUTH_NO_STORE: UInt = 0x11u

const val MD_ERROR_SUB500_URLAUTH_STORE_ERROR: UInt = 0x12u

const val MD_ERROR_SUB500_BAD_METADATA: UInt = 0x13u

const val MD_ERROR_SUB500_URLAUTH_NO_SCOPE: UInt = 0x14u

const val MD_ERROR_SUB500_HANDLERS_MODULE: UInt = 0x15u

const val MD_ERROR_SUB500_ASPNET_MODULES: UInt = 0x16u

const val MD_ERROR_SUB500_ASPNET_HANDLERS: UInt = 0x17u

const val MD_ERROR_SUB500_ASPNET_IMPERSONATION: UInt = 0x18u

const val MD_ERROR_SUB502_TIMEOUT: UInt = 0x1u

const val MD_ERROR_SUB502_PREMATURE_EXIT: UInt = 0x2u

const val MD_ERROR_SUB502_ARR_CONNECTION_ERROR: UInt = 0x3u

const val MD_ERROR_SUB502_ARR_NO_SERVER: UInt = 0x4u

const val MD_ERROR_SUB503_CPU_LIMIT: UInt = 0x1u

const val MD_ERROR_SUB503_APP_CONCURRENT: UInt = 0x2u

const val MD_ERROR_SUB503_ASPNET_QUEUE_FULL: UInt = 0x3u

const val MD_ERROR_SUB503_FASTCGI_QUEUE_FULL: UInt = 0x4u

const val MD_ERROR_SUB503_CONNECTION_LIMIT: UInt = 0x5u

const val MD_ACR_READ: UInt = 0x1u

const val MD_ACR_WRITE: UInt = 0x2u

const val MD_ACR_RESTRICTED_WRITE: UInt = 0x20u

const val MD_ACR_UNSECURE_PROPS_READ: UInt = 0x80u

const val MD_ACR_ENUM_KEYS: UInt = 0x8u

const val MD_ACR_WRITE_DAC: UInt = 0x40000u

const val MD_USER_ISOLATION_NONE: UInt = 0x0u

const val MD_USER_ISOLATION_BASIC: UInt = 0x1u

const val MD_USER_ISOLATION_AD: UInt = 0x2u

const val MD_USER_ISOLATION_LAST: UInt = 0x2u

const val IIS_CLASS_COMPUTER: String = "IIsComputer"

const val IIS_CLASS_WEB_SERVICE: String = "IIsWebService"

const val IIS_CLASS_WEB_SERVER: String = "IIsWebServer"

const val IIS_CLASS_WEB_INFO: String = "IIsWebInfo"

const val IIS_CLASS_WEB_DIR: String = "IIsWebDirectory"

const val IIS_CLASS_WEB_VDIR: String = "IIsWebVirtualDir"

const val IIS_CLASS_WEB_FILE: String = "IIsWebFile"

const val IIS_CLASS_FTP_SERVICE: String = "IIsFtpService"

const val IIS_CLASS_FTP_SERVER: String = "IIsFtpServer"

const val IIS_CLASS_FTP_INFO: String = "IIsFtpInfo"

const val IIS_CLASS_FTP_VDIR: String = "IIsFtpVirtualDir"

const val IIS_CLASS_FILTERS: String = "IIsFilters"

const val IIS_CLASS_FILTER: String = "IIsFilter"

const val IIS_CLASS_LOG_MODULES: String = "IIsLogModules"

const val IIS_CLASS_LOG_MODULE: String = "IIsLogModule"

const val IIS_CLASS_MIMEMAP: String = "IIsMimeMap"

const val IIS_CLASS_CERTMAPPER: String = "IIsCertMapper"

const val IIS_CLASS_COMPRESS_SCHEMES: String = "IIsCompressionSchemes"

const val IIS_CLASS_COMPRESS_SCHEME: String = "IIsCompressionScheme"

const val IIS_CLASS_COMPUTER_W: String = "IIsComputer"

const val IIS_CLASS_WEB_SERVICE_W: String = "IIsWebService"

const val IIS_CLASS_WEB_SERVER_W: String = "IIsWebServer"

const val IIS_CLASS_WEB_INFO_W: String = "IIsWebInfo"

const val IIS_CLASS_WEB_DIR_W: String = "IIsWebDirectory"

const val IIS_CLASS_WEB_VDIR_W: String = "IIsWebVirtualDir"

const val IIS_CLASS_WEB_FILE_W: String = "IIsWebFile"

const val IIS_CLASS_FTP_SERVICE_W: String = "IIsFtpService"

const val IIS_CLASS_FTP_SERVER_W: String = "IIsFtpServer"

const val IIS_CLASS_FTP_INFO_W: String = "IIsFtpInfo"

const val IIS_CLASS_FTP_VDIR_W: String = "IIsFtpVirtualDir"

const val IIS_CLASS_FILTERS_W: String = "IIsFilters"

const val IIS_CLASS_FILTER_W: String = "IIsFilter"

const val IIS_CLASS_LOG_MODULES_W: String = "IIsLogModules"

const val IIS_CLASS_LOG_MODULE_W: String = "IIsLogModule"

const val IIS_CLASS_MIMEMAP_W: String = "IIsMimeMap"

const val IIS_CLASS_CERTMAPPER_W: String = "IIsCertMapper"

const val IIS_CLASS_COMPRESS_SCHEMES_W: String = "IIsCompressionSchemes"

const val IIS_CLASS_COMPRESS_SCHEME_W: String = "IIsCompressionScheme"

val CLSID_IisServiceControl: CValue<GUID> get() = guidOf(0xe8fb8621u, 0x588fu, 0x11d2u, 0x9d6100c04f79c5feuL)

val LIBID_IISRSTALib: CValue<GUID> get() = guidOf(0xe8fb8614u, 0x588fu, 0x11d2u, 0x9d6100c04f79c5feuL)

const val IIS_WEBSOCKET: String = "websockets"

const val IIS_WEBSOCKET_SERVER_VARIABLE: String = "IIS_WEBSOCK"

val LIBID_WAMREGLib: CValue<GUID> get() = guidOf(0x29822aa8u, 0xf302u, 0x11d0u, 0x995300c04fd919c1uL)

val CLSID_WamAdmin: CValue<GUID> get() = guidOf(0x61738644u, 0xf196u, 0x11d0u, 0x995300c04fd919c1uL)

const val APPSTATUS_STOPPED: UInt = 0x0u

const val APPSTATUS_RUNNING: UInt = 0x1u

const val APPSTATUS_NOTDEFINED: UInt = 0x2u

const val METADATA_MAX_NAME_LEN: UInt = 0x100u

const val METADATA_PERMISSION_READ: UInt = 0x1u

const val METADATA_PERMISSION_WRITE: UInt = 0x2u

const val METADATA_NO_ATTRIBUTES: UInt = 0x0u

const val METADATA_INHERIT: UInt = 0x1u

const val METADATA_PARTIAL_PATH: UInt = 0x2u

const val METADATA_SECURE: UInt = 0x4u

const val METADATA_REFERENCE: UInt = 0x8u

const val METADATA_VOLATILE: UInt = 0x10u

const val METADATA_ISINHERITED: UInt = 0x20u

const val METADATA_INSERT_PATH: UInt = 0x40u

const val METADATA_LOCAL_MACHINE_ONLY: UInt = 0x80u

const val METADATA_NON_SECURE_ONLY: UInt = 0x100u

const val METADATA_DONT_EXPAND: UInt = 0x200u

const val MD_BACKUP_OVERWRITE: UInt = 0x1u

const val MD_BACKUP_SAVE_FIRST: UInt = 0x2u

const val MD_BACKUP_FORCE_BACKUP: UInt = 0x4u

const val MD_BACKUP_NEXT_VERSION: UInt = 0xffffffffu

const val MD_BACKUP_HIGHEST_VERSION: UInt = 0xfffffffeu

const val MD_BACKUP_MAX_VERSION: UInt = 0x270fu

const val MD_BACKUP_MAX_LEN: UInt = 0x64u

const val MD_DEFAULT_BACKUP_LOCATION: String = "MDBackUp"

const val MD_HISTORY_LATEST: UInt = 0x1u

const val MD_EXPORT_INHERITED: UInt = 0x1u

const val MD_EXPORT_NODE_ONLY: UInt = 0x2u

const val MD_IMPORT_INHERITED: UInt = 0x1u

const val MD_IMPORT_NODE_ONLY: UInt = 0x2u

const val MD_IMPORT_MERGE: UInt = 0x4u

const val MD_INSERT_PATH_STRINGA: String = "<%INSERT_PATH%>"

const val MD_INSERT_PATH_STRING: String = "<%INSERT_PATH%>"

const val METADATA_MASTER_ROOT_HANDLE: UInt = 0x0u

const val MD_CHANGE_TYPE_DELETE_OBJECT: UInt = 0x1u

const val MD_CHANGE_TYPE_ADD_OBJECT: UInt = 0x2u

const val MD_CHANGE_TYPE_SET_DATA: UInt = 0x4u

const val MD_CHANGE_TYPE_DELETE_DATA: UInt = 0x8u

const val MD_CHANGE_TYPE_RENAME_OBJECT: UInt = 0x10u

const val MD_CHANGE_TYPE_RESTORE: UInt = 0x20u

const val MD_MAX_CHANGE_ENTRIES: UInt = 0x64u

const val MD_ERROR_NOT_INITIALIZED: Int = -2146646016

const val MD_ERROR_DATA_NOT_FOUND: Int = -2146646015

const val MD_ERROR_INVALID_VERSION: Int = -2146646014

const val MD_WARNING_PATH_NOT_FOUND: Int = 837635

const val MD_WARNING_DUP_NAME: Int = 837636

const val MD_WARNING_INVALID_DATA: Int = 837637

const val MD_ERROR_SECURE_CHANNEL_FAILURE: Int = -2146646010

const val MD_WARNING_PATH_NOT_INSERTED: Int = 837639

const val MD_ERROR_CANNOT_REMOVE_SECURE_ATTRIBUTE: Int = -2146646008

const val MD_WARNING_SAVE_FAILED: Int = 837641

const val MD_ERROR_IISAO_INVALID_SCHEMA: Int = -2146646000

const val MD_ERROR_READ_METABASE_FILE: Int = -2146645991

const val MD_ERROR_NO_SESSION_KEY: Int = -2146645987

val LIBID_ASPTypeLibrary: CValue<GUID> get() = guidOf(0xd97a6da0u, 0xa85cu, 0x11cfu, 0x83ae00a0c90c2bd8uL)

val CLSID_Request: CValue<GUID> get() = guidOf(0x920c25d0u, 0x25d9u, 0x11d0u, 0xa55f00a0c90c2091uL)

val CLSID_Response: CValue<GUID> get() = guidOf(0x46e19ba0u, 0x25ddu, 0x11d0u, 0xa55f00a0c90c2091uL)

val CLSID_Session: CValue<GUID> get() = guidOf(0x509f8f20u, 0x25deu, 0x11d0u, 0xa55f00a0c90c2091uL)

val CLSID_Server: CValue<GUID> get() = guidOf(0xa506d160u, 0x25e0u, 0x11d0u, 0xa55f00a0c90c2091uL)

val CLSID_ScriptingContext: CValue<GUID> get() = guidOf(0xd97a6da0u, 0xa868u, 0x11cfu, 0x83ae11b0c90c2bd8uL)

const val HSE_VERSION_MAJOR: UInt = 0x8u

const val HSE_VERSION_MINOR: UInt = 0x0u

const val HSE_LOG_BUFFER_LEN: UInt = 0x50u

const val HSE_MAX_EXT_DLL_NAME_LEN: UInt = 0x100u

const val HSE_STATUS_SUCCESS: UInt = 0x1u

const val HSE_STATUS_SUCCESS_AND_KEEP_CONN: UInt = 0x2u

const val HSE_STATUS_PENDING: UInt = 0x3u

const val HSE_STATUS_ERROR: UInt = 0x4u

const val HSE_REQ_BASE: UInt = 0x0u

const val HSE_REQ_SEND_URL_REDIRECT_RESP: UInt = 0x1u

const val HSE_REQ_SEND_URL: UInt = 0x2u

const val HSE_REQ_SEND_RESPONSE_HEADER: UInt = 0x3u

const val HSE_REQ_DONE_WITH_SESSION: UInt = 0x4u

const val HSE_REQ_END_RESERVED: UInt = 0x3e8u

const val HSE_REQ_MAP_URL_TO_PATH: UInt = 0x3e9u

const val HSE_REQ_GET_SSPI_INFO: UInt = 0x3eau

const val HSE_APPEND_LOG_PARAMETER: UInt = 0x3ebu

const val HSE_REQ_IO_COMPLETION: UInt = 0x3edu

const val HSE_REQ_TRANSMIT_FILE: UInt = 0x3eeu

const val HSE_REQ_REFRESH_ISAPI_ACL: UInt = 0x3efu

const val HSE_REQ_IS_KEEP_CONN: UInt = 0x3f0u

const val HSE_REQ_ASYNC_READ_CLIENT: UInt = 0x3f2u

const val HSE_REQ_GET_IMPERSONATION_TOKEN: UInt = 0x3f3u

const val HSE_REQ_MAP_URL_TO_PATH_EX: UInt = 0x3f4u

const val HSE_REQ_ABORTIVE_CLOSE: UInt = 0x3f6u

const val HSE_REQ_GET_CERT_INFO_EX: UInt = 0x3f7u

const val HSE_REQ_SEND_RESPONSE_HEADER_EX: UInt = 0x3f8u

const val HSE_REQ_CLOSE_CONNECTION: UInt = 0x3f9u

const val HSE_REQ_IS_CONNECTED: UInt = 0x3fau

const val HSE_REQ_MAP_UNICODE_URL_TO_PATH: UInt = 0x3ffu

const val HSE_REQ_MAP_UNICODE_URL_TO_PATH_EX: UInt = 0x400u

const val HSE_REQ_EXEC_UNICODE_URL: UInt = 0x401u

const val HSE_REQ_EXEC_URL: UInt = 0x402u

const val HSE_REQ_GET_EXEC_URL_STATUS: UInt = 0x403u

const val HSE_REQ_SEND_CUSTOM_ERROR: UInt = 0x404u

const val HSE_REQ_IS_IN_PROCESS: UInt = 0x406u

const val HSE_REQ_REPORT_UNHEALTHY: UInt = 0x408u

const val HSE_REQ_NORMALIZE_URL: UInt = 0x409u

const val HSE_REQ_VECTOR_SEND: UInt = 0x40du

const val HSE_REQ_GET_ANONYMOUS_TOKEN: UInt = 0x40eu

const val HSE_REQ_GET_CACHE_INVALIDATION_CALLBACK: UInt = 0x410u

const val HSE_REQ_GET_UNICODE_ANONYMOUS_TOKEN: UInt = 0x411u

const val HSE_REQ_GET_TRACE_INFO: UInt = 0x412u

const val HSE_REQ_SET_FLUSH_FLAG: UInt = 0x413u

const val HSE_REQ_GET_TRACE_INFO_EX: UInt = 0x414u

const val HSE_REQ_RAISE_TRACE_EVENT: UInt = 0x415u

const val HSE_REQ_GET_CONFIG_OBJECT: UInt = 0x416u

const val HSE_REQ_GET_WORKER_PROCESS_SETTINGS: UInt = 0x417u

const val HSE_REQ_GET_PROTOCOL_MANAGER_CUSTOM_INTERFACE_CALLBACK: UInt = 0x418u

const val HSE_REQ_CANCEL_IO: UInt = 0x419u

const val HSE_REQ_GET_CHANNEL_BINDING_TOKEN: UInt = 0x41au

const val HSE_TERM_ADVISORY_UNLOAD: UInt = 0x1u

const val HSE_TERM_MUST_UNLOAD: UInt = 0x2u

const val HSE_IO_SYNC: UInt = 0x1u

const val HSE_IO_ASYNC: UInt = 0x2u

const val HSE_IO_DISCONNECT_AFTER_SEND: UInt = 0x4u

const val HSE_IO_SEND_HEADERS: UInt = 0x8u

const val HSE_IO_NODELAY: UInt = 0x1000u

const val HSE_IO_FINAL_SEND: UInt = 0x10u

const val HSE_IO_CACHE_RESPONSE: UInt = 0x20u

const val HSE_IO_TRY_SKIP_CUSTOM_ERRORS: UInt = 0x40u

const val HSE_URL_FLAGS_READ: UInt = 0x1u

const val HSE_URL_FLAGS_WRITE: UInt = 0x2u

const val HSE_URL_FLAGS_EXECUTE: UInt = 0x4u

const val HSE_URL_FLAGS_SSL: UInt = 0x8u

const val HSE_URL_FLAGS_DONT_CACHE: UInt = 0x10u

const val HSE_URL_FLAGS_NEGO_CERT: UInt = 0x20u

const val HSE_URL_FLAGS_REQUIRE_CERT: UInt = 0x40u

const val HSE_URL_FLAGS_MAP_CERT: UInt = 0x80u

const val HSE_URL_FLAGS_SSL128: UInt = 0x100u

const val HSE_URL_FLAGS_SCRIPT: UInt = 0x200u

const val HSE_URL_FLAGS_MASK: UInt = 0x3ffu

const val HSE_EXEC_URL_NO_HEADERS: UInt = 0x2u

const val HSE_EXEC_URL_IGNORE_CURRENT_INTERCEPTOR: UInt = 0x4u

const val HSE_EXEC_URL_IGNORE_VALIDATION_AND_RANGE: UInt = 0x10u

const val HSE_EXEC_URL_DISABLE_CUSTOM_ERROR: UInt = 0x20u

const val HSE_EXEC_URL_SSI_CMD: UInt = 0x40u

const val HSE_EXEC_URL_HTTP_CACHE_ELIGIBLE: UInt = 0x80u

const val HSE_VECTOR_ELEMENT_TYPE_MEMORY_BUFFER: UInt = 0x0u

const val HSE_VECTOR_ELEMENT_TYPE_FILE_HANDLE: UInt = 0x1u

const val HSE_APP_FLAG_IN_PROCESS: UInt = 0x0u

const val HSE_APP_FLAG_ISOLATED_OOP: UInt = 0x1u

const val HSE_APP_FLAG_POOLED_OOP: UInt = 0x2u

const val SF_MAX_USERNAME: UInt = 0x101u

const val SF_MAX_PASSWORD: UInt = 0x101u

const val SF_MAX_AUTH_TYPE: UInt = 0x21u

const val SF_MAX_FILTER_DESC_LEN: UInt = 0x101u

const val SF_DENIED_LOGON: UInt = 0x1u

const val SF_DENIED_RESOURCE: UInt = 0x2u

const val SF_DENIED_FILTER: UInt = 0x4u

const val SF_DENIED_APPLICATION: UInt = 0x8u

const val SF_DENIED_BY_CONFIG: UInt = 0x10000u

const val SF_NOTIFY_SECURE_PORT: UInt = 0x1u

const val SF_NOTIFY_NONSECURE_PORT: UInt = 0x2u

const val SF_NOTIFY_READ_RAW_DATA: UInt = 0x8000u

const val SF_NOTIFY_PREPROC_HEADERS: UInt = 0x4000u

const val SF_NOTIFY_AUTHENTICATION: UInt = 0x2000u

const val SF_NOTIFY_URL_MAP: UInt = 0x1000u

const val SF_NOTIFY_ACCESS_DENIED: UInt = 0x800u

const val SF_NOTIFY_SEND_RESPONSE: UInt = 0x40u

const val SF_NOTIFY_SEND_RAW_DATA: UInt = 0x400u

const val SF_NOTIFY_LOG: UInt = 0x200u

const val SF_NOTIFY_END_OF_REQUEST: UInt = 0x80u

const val SF_NOTIFY_END_OF_NET_SESSION: UInt = 0x100u

const val SF_NOTIFY_AUTH_COMPLETE: UInt = 0x4000000u

const val SF_NOTIFY_ORDER_HIGH: UInt = 0x80000u

const val SF_NOTIFY_ORDER_MEDIUM: UInt = 0x40000u

const val SF_NOTIFY_ORDER_LOW: UInt = 0x20000u

const val SF_NOTIFY_ORDER_DEFAULT: UInt = 0x20000u

const val DISPID_HTTPREQUEST_BASE: UInt = 0x1u

const val DISPID_HTTPREQUEST_OPEN: UInt = 0x1u

const val DISPID_HTTPREQUEST_SETREQUESTHEADER: UInt = 0x2u

const val DISPID_HTTPREQUEST_GETRESPONSEHEADER: UInt = 0x3u

const val DISPID_HTTPREQUEST_GETALLRESPONSEHEADERS: UInt = 0x4u

const val DISPID_HTTPREQUEST_SEND: UInt = 0x5u

const val DISPID_HTTPREQUEST_OPTION: UInt = 0x6u

const val DISPID_HTTPREQUEST_STATUS: UInt = 0x7u

const val DISPID_HTTPREQUEST_STATUSTEXT: UInt = 0x8u

const val DISPID_HTTPREQUEST_RESPONSETEXT: UInt = 0x9u

const val DISPID_HTTPREQUEST_RESPONSEBODY: UInt = 0xau

const val DISPID_HTTPREQUEST_RESPONSESTREAM: UInt = 0xbu

const val DISPID_HTTPREQUEST_ABORT: UInt = 0xcu

const val DISPID_HTTPREQUEST_SETPROXY: UInt = 0xdu

const val DISPID_HTTPREQUEST_SETCREDENTIALS: UInt = 0xeu

const val DISPID_HTTPREQUEST_WAITFORRESPONSE: UInt = 0xfu

const val DISPID_HTTPREQUEST_SETTIMEOUTS: UInt = 0x10u

const val DISPID_HTTPREQUEST_SETCLIENTCERTIFICATE: UInt = 0x11u

const val DISPID_HTTPREQUEST_SETAUTOLOGONPOLICY: UInt = 0x12u

const val HTTP_TRACE_EVENT_FLAG_STATIC_DESCRIPTIVE_FIELDS: UInt = 0x1u

const val HTTP_TRACE_LEVEL_START: UInt = 0x6u

const val HTTP_TRACE_LEVEL_END: UInt = 0x7u

val GUID_IIS_ALL_TRACE_PROVIDERS: CValue<GUID> get() = guidOf(0x0u, 0x0u, 0x0u, 0x0uL)

val GUID_IIS_WWW_SERVER_TRACE_PROVIDER: CValue<GUID> get() = guidOf(0x3a2a4e84u, 0x4c21u, 0x4981u, 0xae103fda0d9b0f83uL)

val GUID_IIS_WWW_SERVER_V2_TRACE_PROVIDER: CValue<GUID> get() = guidOf(0xde4649c9u, 0x15e8u, 0x4feau, 0x9d851cdda520c334uL)

val GUID_IIS_ASPNET_TRACE_PROVIDER: CValue<GUID> get() = guidOf(0xaff081feu, 0x247u, 0x4275u, 0x9c4e021f3dc1da35uL)

val GUID_IIS_ASP_TRACE_TRACE_PROVIDER: CValue<GUID> get() = guidOf(0x6b94d9au, 0xb15eu, 0x456eu, 0xa4ef37c984a2cb4buL)

val GUID_IIS_WWW_GLOBAL_TRACE_PROVIDER: CValue<GUID> get() = guidOf(0xd55d3bc9u, 0xcba9u, 0x44dfu, 0x827e132d3a4596c2uL)

val GUID_IIS_ISAPI_TRACE_PROVIDER: CValue<GUID> get() = guidOf(0xa1c2040eu, 0x8840u, 0x4c31u, 0xba119871031a19eauL)

const val WEB_CORE_DLL_NAME: String = "hwebcore.dll"

const val WEB_CORE_ACTIVATE_DLL_ENTRY: String = "WebCoreActivate"

const val WEB_CORE_SHUTDOWN_DLL_ENTRY: String = "WebCoreShutdown"

const val WEB_CORE_SET_METADATA_DLL_ENTRY: String = "WebCoreSetMetadata"

fun GetExtensionVersion(pVer: CPointer<*>?): Int = proc(procs, 0, "RpcProxy.dll", "GetExtensionVersion").toCPointer<CFunction<(Long) -> Int>>()!!(address(pVer))

fun GetExtensionVersion(pVer: CValuesRef<*>?): Int = memScoped { GetExtensionVersion(pVer?.getPointer(this)) }

fun HttpExtensionProc(pECB: CPointer<*>?): UInt = proc(procs, 1, "RpcProxy.dll", "HttpExtensionProc").toCPointer<CFunction<(Long) -> Int>>()!!(address(pECB)).toUInt()

fun HttpExtensionProc(pECB: CValuesRef<*>?): UInt = memScoped { HttpExtensionProc(pECB?.getPointer(this)) }

fun HttpFilterProc(pfc: CPointer<*>?, NotificationType: UInt, pvNotification: CPointer<*>?): UInt = proc(procs, 2, "RpcProxy.dll", "HttpFilterProc").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pfc), NotificationType.toInt(), address(pvNotification)).toUInt()

fun HttpFilterProc(pfc: CValuesRef<*>?, NotificationType: UInt, pvNotification: CValuesRef<*>?): UInt = memScoped { HttpFilterProc(pfc?.getPointer(this), NotificationType, pvNotification?.getPointer(this)) }

fun GetFilterVersion(pVer: CPointer<*>?): Int = proc(procs, 3, "RpcProxy.dll", "GetFilterVersion").toCPointer<CFunction<(Long) -> Int>>()!!(address(pVer))

fun GetFilterVersion(pVer: CValuesRef<*>?): Int = memScoped { GetFilterVersion(pVer?.getPointer(this)) }

private fun abiAsyncIFtpAuthenticationProvider_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiAsyncIFtpAuthenticationProvider_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class AsyncIFtpAuthenticationProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Begin_AuthenticateUser(pszSessionId: CPointer<*>?, pszSiteName: CPointer<*>?, pszUserName: CPointer<*>?, pszPassword: CPointer<*>?): Int = checkHresult(abiAsyncIFtpAuthenticationProvider_3(ptr, pszSessionId, pszSiteName, pszUserName, pszPassword))
    fun Begin_AuthenticateUser(pszSessionId: CValuesRef<*>?, pszSiteName: CValuesRef<*>?, pszUserName: CValuesRef<*>?, pszPassword: CValuesRef<*>?): Int = memScoped { Begin_AuthenticateUser(pszSessionId?.getPointer(this), pszSiteName?.getPointer(this), pszUserName?.getPointer(this), pszPassword?.getPointer(this)) }
    fun Finish_AuthenticateUser(ppszCanonicalUserName: CPointer<*>?, pfAuthenticated: CPointer<*>?): Int = checkHresult(abiAsyncIFtpAuthenticationProvider_4(ptr, ppszCanonicalUserName, pfAuthenticated))
    fun Finish_AuthenticateUser(ppszCanonicalUserName: CValuesRef<*>?, pfAuthenticated: CValuesRef<*>?): Int = memScoped { Finish_AuthenticateUser(ppszCanonicalUserName?.getPointer(this), pfAuthenticated?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc24efb65u, 0x9f3eu, 0x4996u, 0x8fb1ce166916bab5uL)
    }
}

interface AsyncIFtpAuthenticationProviderImpl {
    fun Begin_AuthenticateUser(pszSessionId: COpaquePointer?, pszSiteName: COpaquePointer?, pszUserName: COpaquePointer?, pszPassword: COpaquePointer?): Int
    fun Finish_AuthenticateUser(ppszCanonicalUserName: COpaquePointer?, pfAuthenticated: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc24efb65u, 0x9f3eu, 0x4996u, 0x8fb1ce166916bab5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc24efb65u, 0x9f3eu, 0x4996u, 0x8fb1ce166916bab5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as AsyncIFtpAuthenticationProviderImpl).Begin_AuthenticateUser(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as AsyncIFtpAuthenticationProviderImpl).Finish_AuthenticateUser(a0, a1) } },
            ))
        }
    }
}

private fun abiAsyncIFtpAuthorizationProvider_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiAsyncIFtpAuthorizationProvider_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class AsyncIFtpAuthorizationProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Begin_GetUserAccessPermission(pszSessionId: CPointer<*>?, pszSiteName: CPointer<*>?, pszVirtualPath: CPointer<*>?, pszUserName: CPointer<*>?): Int = checkHresult(abiAsyncIFtpAuthorizationProvider_3(ptr, pszSessionId, pszSiteName, pszVirtualPath, pszUserName))
    fun Begin_GetUserAccessPermission(pszSessionId: CValuesRef<*>?, pszSiteName: CValuesRef<*>?, pszVirtualPath: CValuesRef<*>?, pszUserName: CValuesRef<*>?): Int = memScoped { Begin_GetUserAccessPermission(pszSessionId?.getPointer(this), pszSiteName?.getPointer(this), pszVirtualPath?.getPointer(this), pszUserName?.getPointer(this)) }
    fun Finish_GetUserAccessPermission(pFtpAccess: CPointer<*>?): Int = checkHresult(abiAsyncIFtpAuthorizationProvider_4(ptr, pFtpAccess))
    fun Finish_GetUserAccessPermission(pFtpAccess: CValuesRef<*>?): Int = memScoped { Finish_GetUserAccessPermission(pFtpAccess?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x860dc339u, 0x7e5u, 0x4a5cu, 0x9c618820cea012bcuL)
    }
}

interface AsyncIFtpAuthorizationProviderImpl {
    fun Begin_GetUserAccessPermission(pszSessionId: COpaquePointer?, pszSiteName: COpaquePointer?, pszVirtualPath: COpaquePointer?, pszUserName: COpaquePointer?): Int
    fun Finish_GetUserAccessPermission(pFtpAccess: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x860dc339u, 0x7e5u, 0x4a5cu, 0x9c618820cea012bcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x860dc339u, 0x7e5u, 0x4a5cu, 0x9c618820cea012bcuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as AsyncIFtpAuthorizationProviderImpl).Begin_GetUserAccessPermission(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as AsyncIFtpAuthorizationProviderImpl).Finish_GetUserAccessPermission(a0) } },
            ))
        }
    }
}

private fun abiAsyncIFtpHomeDirectoryProvider_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiAsyncIFtpHomeDirectoryProvider_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class AsyncIFtpHomeDirectoryProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Begin_GetUserHomeDirectoryData(pszSessionId: CPointer<*>?, pszSiteName: CPointer<*>?, pszUserName: CPointer<*>?): Int = checkHresult(abiAsyncIFtpHomeDirectoryProvider_3(ptr, pszSessionId, pszSiteName, pszUserName))
    fun Begin_GetUserHomeDirectoryData(pszSessionId: CValuesRef<*>?, pszSiteName: CValuesRef<*>?, pszUserName: CValuesRef<*>?): Int = memScoped { Begin_GetUserHomeDirectoryData(pszSessionId?.getPointer(this), pszSiteName?.getPointer(this), pszUserName?.getPointer(this)) }
    fun Finish_GetUserHomeDirectoryData(ppszHomeDirectoryData: CPointer<*>?): Int = checkHresult(abiAsyncIFtpHomeDirectoryProvider_4(ptr, ppszHomeDirectoryData))
    fun Finish_GetUserHomeDirectoryData(ppszHomeDirectoryData: CValuesRef<*>?): Int = memScoped { Finish_GetUserHomeDirectoryData(ppszHomeDirectoryData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73f81638u, 0x6295u, 0x42bdu, 0xa2be4a657f7c479cuL)
    }
}

interface AsyncIFtpHomeDirectoryProviderImpl {
    fun Begin_GetUserHomeDirectoryData(pszSessionId: COpaquePointer?, pszSiteName: COpaquePointer?, pszUserName: COpaquePointer?): Int
    fun Finish_GetUserHomeDirectoryData(ppszHomeDirectoryData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73f81638u, 0x6295u, 0x42bdu, 0xa2be4a657f7c479cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x73f81638u, 0x6295u, 0x42bdu, 0xa2be4a657f7c479cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as AsyncIFtpHomeDirectoryProviderImpl).Begin_GetUserHomeDirectoryData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as AsyncIFtpHomeDirectoryProviderImpl).Finish_GetUserHomeDirectoryData(a0) } },
            ))
        }
    }
}

private fun abiAsyncIFtpLogProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiAsyncIFtpLogProvider_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class AsyncIFtpLogProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Begin_Log(pLoggingParameters: CPointer<*>?): Int = checkHresult(abiAsyncIFtpLogProvider_3(ptr, pLoggingParameters))
    fun Begin_Log(pLoggingParameters: CValuesRef<*>?): Int = memScoped { Begin_Log(pLoggingParameters?.getPointer(this)) }
    fun Finish_Log(): Int = checkHresult(abiAsyncIFtpLogProvider_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa0ae46u, 0x2498u, 0x48b2u, 0x95e6df678ed7d49fuL)
    }
}

interface AsyncIFtpLogProviderImpl {
    fun Begin_Log(pLoggingParameters: COpaquePointer?): Int
    fun Finish_Log(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa0ae46u, 0x2498u, 0x48b2u, 0x95e6df678ed7d49fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa0ae46u, 0x2498u, 0x48b2u, 0x95e6df678ed7d49fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as AsyncIFtpLogProviderImpl).Begin_Log(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIFtpLogProviderImpl).Finish_Log() } },
            ))
        }
    }
}

private fun abiAsyncIFtpPostprocessProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiAsyncIFtpPostprocessProvider_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class AsyncIFtpPostprocessProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Begin_HandlePostprocess(pPostProcessParameters: CPointer<*>?): Int = checkHresult(abiAsyncIFtpPostprocessProvider_3(ptr, pPostProcessParameters))
    fun Begin_HandlePostprocess(pPostProcessParameters: CValuesRef<*>?): Int = memScoped { Begin_HandlePostprocess(pPostProcessParameters?.getPointer(this)) }
    fun Finish_HandlePostprocess(pFtpProcessStatus: CPointer<*>?): Int = checkHresult(abiAsyncIFtpPostprocessProvider_4(ptr, pFtpProcessStatus))
    fun Finish_HandlePostprocess(pFtpProcessStatus: CValuesRef<*>?): Int = memScoped { Finish_HandlePostprocess(pFtpProcessStatus?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa16b2542u, 0x9694u, 0x4eb1u, 0xa5646c2e91fdc133uL)
    }
}

interface AsyncIFtpPostprocessProviderImpl {
    fun Begin_HandlePostprocess(pPostProcessParameters: COpaquePointer?): Int
    fun Finish_HandlePostprocess(pFtpProcessStatus: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa16b2542u, 0x9694u, 0x4eb1u, 0xa5646c2e91fdc133uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa16b2542u, 0x9694u, 0x4eb1u, 0xa5646c2e91fdc133uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as AsyncIFtpPostprocessProviderImpl).Begin_HandlePostprocess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as AsyncIFtpPostprocessProviderImpl).Finish_HandlePostprocess(a0) } },
            ))
        }
    }
}

private fun abiAsyncIFtpPreprocessProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiAsyncIFtpPreprocessProvider_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class AsyncIFtpPreprocessProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Begin_HandlePreprocess(pPreProcessParameters: CPointer<*>?): Int = checkHresult(abiAsyncIFtpPreprocessProvider_3(ptr, pPreProcessParameters))
    fun Begin_HandlePreprocess(pPreProcessParameters: CValuesRef<*>?): Int = memScoped { Begin_HandlePreprocess(pPreProcessParameters?.getPointer(this)) }
    fun Finish_HandlePreprocess(pFtpProcessStatus: CPointer<*>?): Int = checkHresult(abiAsyncIFtpPreprocessProvider_4(ptr, pFtpProcessStatus))
    fun Finish_HandlePreprocess(pFtpProcessStatus: CValuesRef<*>?): Int = memScoped { Finish_HandlePreprocess(pFtpProcessStatus?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6ff5fd8fu, 0xfd8eu, 0x48b1u, 0xa3e0bf7073db4db5uL)
    }
}

interface AsyncIFtpPreprocessProviderImpl {
    fun Begin_HandlePreprocess(pPreProcessParameters: COpaquePointer?): Int
    fun Finish_HandlePreprocess(pFtpProcessStatus: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6ff5fd8fu, 0xfd8eu, 0x48b1u, 0xa3e0bf7073db4db5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6ff5fd8fu, 0xfd8eu, 0x48b1u, 0xa3e0bf7073db4db5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as AsyncIFtpPreprocessProviderImpl).Begin_HandlePreprocess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as AsyncIFtpPreprocessProviderImpl).Finish_HandlePreprocess(a0) } },
            ))
        }
    }
}

private fun abiAsyncIFtpRoleProvider_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiAsyncIFtpRoleProvider_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class AsyncIFtpRoleProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Begin_IsUserInRole(pszSessionId: CPointer<*>?, pszSiteName: CPointer<*>?, pszUserName: CPointer<*>?, pszRole: CPointer<*>?): Int = checkHresult(abiAsyncIFtpRoleProvider_3(ptr, pszSessionId, pszSiteName, pszUserName, pszRole))
    fun Begin_IsUserInRole(pszSessionId: CValuesRef<*>?, pszSiteName: CValuesRef<*>?, pszUserName: CValuesRef<*>?, pszRole: CValuesRef<*>?): Int = memScoped { Begin_IsUserInRole(pszSessionId?.getPointer(this), pszSiteName?.getPointer(this), pszUserName?.getPointer(this), pszRole?.getPointer(this)) }
    fun Finish_IsUserInRole(pfIsInRole: CPointer<*>?): Int = checkHresult(abiAsyncIFtpRoleProvider_4(ptr, pfIsInRole))
    fun Finish_IsUserInRole(pfIsInRole: CValuesRef<*>?): Int = memScoped { Finish_IsUserInRole(pfIsInRole?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3e83bf99u, 0x70ecu, 0x41cau, 0x84b6aca7c7a62cafuL)
    }
}

interface AsyncIFtpRoleProviderImpl {
    fun Begin_IsUserInRole(pszSessionId: COpaquePointer?, pszSiteName: COpaquePointer?, pszUserName: COpaquePointer?, pszRole: COpaquePointer?): Int
    fun Finish_IsUserInRole(pfIsInRole: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3e83bf99u, 0x70ecu, 0x41cau, 0x84b6aca7c7a62cafuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3e83bf99u, 0x70ecu, 0x41cau, 0x84b6aca7c7a62cafuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as AsyncIFtpRoleProviderImpl).Begin_IsUserInRole(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as AsyncIFtpRoleProviderImpl).Finish_IsUserInRole(a0) } },
            ))
        }
    }
}

private fun abiAsyncIMSAdminBaseSinkW_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiAsyncIMSAdminBaseSinkW_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiAsyncIMSAdminBaseSinkW_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiAsyncIMSAdminBaseSinkW_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class AsyncIMSAdminBaseSinkW(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Begin_SinkNotify(dwMDNumElements: UInt, pcoChangeList: CPointer<*>?): Int = checkHresult(abiAsyncIMSAdminBaseSinkW_3(ptr, dwMDNumElements, pcoChangeList))
    fun Begin_SinkNotify(dwMDNumElements: UInt, pcoChangeList: CValuesRef<*>?): Int = memScoped { Begin_SinkNotify(dwMDNumElements, pcoChangeList?.getPointer(this)) }
    fun Finish_SinkNotify(): Int = checkHresult(abiAsyncIMSAdminBaseSinkW_4(ptr))
    fun Begin_ShutdownNotify(): Int = checkHresult(abiAsyncIMSAdminBaseSinkW_5(ptr))
    fun Finish_ShutdownNotify(): Int = checkHresult(abiAsyncIMSAdminBaseSinkW_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9e69613u, 0xb80du, 0x11d0u, 0xb9b900a0c922e750uL)
    }
}

interface AsyncIMSAdminBaseSinkWImpl {
    fun Begin_SinkNotify(dwMDNumElements: UInt, pcoChangeList: COpaquePointer?): Int
    fun Finish_SinkNotify(): Int
    fun Begin_ShutdownNotify(): Int
    fun Finish_ShutdownNotify(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9e69613u, 0xb80du, 0x11d0u, 0xb9b900a0c922e750uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa9e69613u, 0xb80du, 0x11d0u, 0xb9b900a0c922e750uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as AsyncIMSAdminBaseSinkWImpl).Begin_SinkNotify(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIMSAdminBaseSinkWImpl).Finish_SinkNotify() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIMSAdminBaseSinkWImpl).Begin_ShutdownNotify() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIMSAdminBaseSinkWImpl).Finish_ShutdownNotify() } },
            ))
        }
    }
}

class CERT_CONTEXT_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val CertContext: windows.win32.security.cryptography.CERT_CONTEXT get() = memberAt(0L)
    var cbAllocated: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwCertificateFlags: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class CONFIGURATION_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var bstrKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var bstrValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class EXTENSION_CONTROL_BLOCK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(192, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ConnID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwHttpStatusCode: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val lpszLogData: CPointer<ByteVar> get() = arrayMemberAt(20L)
    var lpszMethod: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var lpszQueryString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var lpszPathInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var lpszPathTranslated: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var cbTotalBytes: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var cbAvailable: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
    var lpbData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var lpszContentType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var GetServerVariable: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
    var WriteClient: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
    var ReadClient: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(176L).value
        set(value) {
            memberAt<COpaquePointerVar>(176L).value = value
        }
    var ServerSupportFunction: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(184L).value
        set(value) {
            memberAt<COpaquePointerVar>(184L).value = value
        }
}

typealias FTP_ACCESS = Int

const val FTP_ACCESS_NONE: Int = 0

const val FTP_ACCESS_READ: Int = 1

const val FTP_ACCESS_WRITE: Int = 2

const val FTP_ACCESS_READ_WRITE: Int = 3

typealias FTP_PROCESS_STATUS = Int

const val FTP_PROCESS_CONTINUE: Int = 0

const val FTP_PROCESS_CLOSE_SESSION: Int = 1

const val FTP_PROCESS_TERMINATE_SESSION: Int = 2

const val FTP_PROCESS_REJECT_COMMAND: Int = 3

val FtpProvider: CValue<GUID> get() = guidOf(0x70bdc667u, 0x33b2u, 0x45f0u, 0xac52c3ca46f7a656uL)

typealias HCONN = COpaquePointer?

class HSE_CUSTOM_ERROR_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pszStatus: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var uHttpSubError: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var fAsync: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

class HSE_EXEC_UNICODE_URL_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var pszUrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszMethod: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszChildHeaders: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pUserInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pEntity: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dwExecUrlFlags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class HSE_EXEC_UNICODE_URL_USER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var hImpersonationToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszCustomUserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszCustomAuthType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class HSE_EXEC_URL_ENTITY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbAvailable: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpbData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class HSE_EXEC_URL_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var pszUrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszMethod: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszChildHeaders: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pUserInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pEntity: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dwExecUrlFlags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class HSE_EXEC_URL_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var uHttpStatusCode: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var uHttpSubStatus: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var dwWin32Error: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class HSE_EXEC_URL_USER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var hImpersonationToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszCustomUserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszCustomAuthType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class HSE_RESPONSE_VECTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pszStatus: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszHeaders: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var nElementCount: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var lpElementArray: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class HSE_SEND_HEADER_EX_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pszStatus: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszHeader: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cchStatus: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cchHeader: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var fKeepConn: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

class HSE_TF_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var pfnHseIO: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pszStatusCode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var BytesToWrite: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var Offset: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var pHead: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var HeadLength: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var pTail: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var TailLength: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
}

class HSE_TRACE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var fTraceRequest: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val TraceContextId: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var dwReserved1: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwReserved2: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class HSE_UNICODE_URL_MAPEX_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(532, 4)

    val lpszPath: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(520L).value
        set(value) {
            memberAt<UIntVar>(520L).value = value
        }
    var cchMatchingPath: UInt
        get() = memberAt<UIntVar>(524L).value
        set(value) {
            memberAt<UIntVar>(524L).value = value
        }
    var cchMatchingURL: UInt
        get() = memberAt<UIntVar>(528L).value
        set(value) {
            memberAt<UIntVar>(528L).value = value
        }
}

class HSE_URL_MAPEX_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(280, 4)

    val lpszPath: CPointer<ByteVar> get() = arrayMemberAt(0L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(260L).value
        set(value) {
            memberAt<UIntVar>(260L).value = value
        }
    var cchMatchingPath: UInt
        get() = memberAt<UIntVar>(264L).value
        set(value) {
            memberAt<UIntVar>(264L).value = value
        }
    var cchMatchingURL: UInt
        get() = memberAt<UIntVar>(268L).value
        set(value) {
            memberAt<UIntVar>(268L).value = value
        }
    var dwReserved1: UInt
        get() = memberAt<UIntVar>(272L).value
        set(value) {
            memberAt<UIntVar>(272L).value = value
        }
    var dwReserved2: UInt
        get() = memberAt<UIntVar>(276L).value
        set(value) {
            memberAt<UIntVar>(276L).value = value
        }
}

class HSE_VECTOR_ELEMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var ElementType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pvContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbOffset: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var cbSize: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

class HSE_VERSION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(260, 4)

    var dwExtensionVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val lpszExtensionDesc: CPointer<ByteVar> get() = arrayMemberAt(4L)
}

class HTTP_FILTER_ACCESS_DENIED(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pszURL: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszPhysicalPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwReason: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class HTTP_FILTER_AUTHENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pszUser: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var cbUserBuff: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pszPassword: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cbPasswordBuff: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class HTTP_FILTER_AUTH_COMPLETE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var GetHeader: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var SetHeader: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var AddHeader: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var GetUserToken: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var HttpStatus: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var fResetAuth: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class HTTP_FILTER_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Revision: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ServerContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ulReserved: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var fIsSecurePort: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var pFilterContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var GetServerVariable: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var AddResponseHeaders: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var WriteClient: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var AllocMem: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
    var ServerSupportFunction: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
}

class HTTP_FILTER_LOG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var pszClientHostName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszClientUserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszServerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pszOperation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pszTarget: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pszParameters: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var dwHttpStatus: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwWin32Status: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwBytesSent: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var dwBytesRecvd: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var msTimeForProcessing: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
}

class HTTP_FILTER_PREPROC_HEADERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var GetHeader: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var SetHeader: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var AddHeader: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var HttpStatus: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class HTTP_FILTER_RAW_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pvInData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var cbInData: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cbInBuffer: UInt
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

class HTTP_FILTER_URL_MAP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pszURL: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszPhysicalPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbPathBuff: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class HTTP_FILTER_URL_MAP_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var pszURL: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszPhysicalPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbPathBuff: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var cchMatchingPath: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var cchMatchingURL: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var pszScriptMapEntry: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class HTTP_FILTER_VERSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(272, 4)

    var dwServerFilterVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFilterVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val lpszFilterDesc: CPointer<ByteVar> get() = arrayMemberAt(8L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(268L).value
        set(value) {
            memberAt<UIntVar>(268L).value = value
        }
}

class HTTP_TRACE_CONFIGURATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pProviderGuid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwAreas: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwVerbosity: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var fProviderEnabled: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class HTTP_TRACE_EVENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var pProviderGuid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwArea: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pAreaGuid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwEvent: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var pszEventName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dwEventVersion: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwVerbosity: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var pActivityGuid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pRelatedActivityGuid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var dwTimeStamp: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var cEventItems: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var pEventItems: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class HTTP_TRACE_EVENT_ITEM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var pszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwDataType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var pbData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var pszDataDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

typealias HTTP_TRACE_TYPE = Int

const val HTTP_TRACE_TYPE_BYTE: Int = 17

const val HTTP_TRACE_TYPE_USHORT: Int = 18

const val HTTP_TRACE_TYPE_ULONG: Int = 19

const val HTTP_TRACE_TYPE_ULONGLONG: Int = 21

const val HTTP_TRACE_TYPE_CHAR: Int = 16

const val HTTP_TRACE_TYPE_SHORT: Int = 2

const val HTTP_TRACE_TYPE_LONG: Int = 3

const val HTTP_TRACE_TYPE_LONGLONG: Int = 20

const val HTTP_TRACE_TYPE_LPCWSTR: Int = 31

const val HTTP_TRACE_TYPE_LPCSTR: Int = 30

const val HTTP_TRACE_TYPE_LPCGUID: Int = 72

const val HTTP_TRACE_TYPE_BOOL: Int = 11

private fun abiIADMEXT_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIADMEXT_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIADMEXT_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IADMEXT(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(): Int = checkHresult(abiIADMEXT_3(ptr))
    fun EnumDcomCLSIDs(pclsidDcom: CPointer<*>?, dwEnumIndex: UInt): Int = checkHresult(abiIADMEXT_4(ptr, pclsidDcom, dwEnumIndex))
    fun EnumDcomCLSIDs(pclsidDcom: CValuesRef<*>?, dwEnumIndex: UInt): Int = memScoped { EnumDcomCLSIDs(pclsidDcom?.getPointer(this), dwEnumIndex) }
    fun Terminate(): Int = checkHresult(abiIADMEXT_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51dfe970u, 0xf6f2u, 0x11d0u, 0xb9bd00a0c922e750uL)
    }
}

interface IADMEXTImpl {
    fun Initialize(): Int
    fun EnumDcomCLSIDs(pclsidDcom: COpaquePointer?, dwEnumIndex: UInt): Int
    fun Terminate(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51dfe970u, 0xf6f2u, 0x11d0u, 0xb9bd00a0c922e750uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51dfe970u, 0xf6f2u, 0x11d0u, 0xb9bd00a0c922e750uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADMEXTImpl).Initialize() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IADMEXTImpl).EnumDcomCLSIDs(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADMEXTImpl).Terminate() } },
            ))
        }
    }
}

private fun abiIFtpAuthenticationProvider_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

open class IFtpAuthenticationProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AuthenticateUser(pszSessionId: CPointer<*>?, pszSiteName: CPointer<*>?, pszUserName: CPointer<*>?, pszPassword: CPointer<*>?, ppszCanonicalUserName: CPointer<*>?, pfAuthenticated: CPointer<*>?): Int = checkHresult(abiIFtpAuthenticationProvider_3(ptr, pszSessionId, pszSiteName, pszUserName, pszPassword, ppszCanonicalUserName, pfAuthenticated))
    fun AuthenticateUser(pszSessionId: CValuesRef<*>?, pszSiteName: CValuesRef<*>?, pszUserName: CValuesRef<*>?, pszPassword: CValuesRef<*>?, ppszCanonicalUserName: CValuesRef<*>?, pfAuthenticated: CValuesRef<*>?): Int = memScoped { AuthenticateUser(pszSessionId?.getPointer(this), pszSiteName?.getPointer(this), pszUserName?.getPointer(this), pszPassword?.getPointer(this), ppszCanonicalUserName?.getPointer(this), pfAuthenticated?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4659f95cu, 0xd5a8u, 0x4707u, 0xb2fc6fd5794246cfuL)
    }
}

interface IFtpAuthenticationProviderImpl {
    fun AuthenticateUser(pszSessionId: COpaquePointer?, pszSiteName: COpaquePointer?, pszUserName: COpaquePointer?, pszPassword: COpaquePointer?, ppszCanonicalUserName: COpaquePointer?, pfAuthenticated: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4659f95cu, 0xd5a8u, 0x4707u, 0xb2fc6fd5794246cfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4659f95cu, 0xd5a8u, 0x4707u, 0xb2fc6fd5794246cfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IFtpAuthenticationProviderImpl).AuthenticateUser(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIFtpAuthorizationProvider_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

open class IFtpAuthorizationProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetUserAccessPermission(pszSessionId: CPointer<*>?, pszSiteName: CPointer<*>?, pszVirtualPath: CPointer<*>?, pszUserName: CPointer<*>?, pFtpAccess: CPointer<*>?): Int = checkHresult(abiIFtpAuthorizationProvider_3(ptr, pszSessionId, pszSiteName, pszVirtualPath, pszUserName, pFtpAccess))
    fun GetUserAccessPermission(pszSessionId: CValuesRef<*>?, pszSiteName: CValuesRef<*>?, pszVirtualPath: CValuesRef<*>?, pszUserName: CValuesRef<*>?, pFtpAccess: CValuesRef<*>?): Int = memScoped { GetUserAccessPermission(pszSessionId?.getPointer(this), pszSiteName?.getPointer(this), pszVirtualPath?.getPointer(this), pszUserName?.getPointer(this), pFtpAccess?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa50ae7a1u, 0xa35au, 0x42b4u, 0xa4f3f4f7057a05d1uL)
    }
}

interface IFtpAuthorizationProviderImpl {
    fun GetUserAccessPermission(pszSessionId: COpaquePointer?, pszSiteName: COpaquePointer?, pszVirtualPath: COpaquePointer?, pszUserName: COpaquePointer?, pFtpAccess: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa50ae7a1u, 0xa35au, 0x42b4u, 0xa4f3f4f7057a05d1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa50ae7a1u, 0xa35au, 0x42b4u, 0xa4f3f4f7057a05d1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IFtpAuthorizationProviderImpl).GetUserAccessPermission(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIFtpHomeDirectoryProvider_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IFtpHomeDirectoryProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetUserHomeDirectoryData(pszSessionId: CPointer<*>?, pszSiteName: CPointer<*>?, pszUserName: CPointer<*>?, ppszHomeDirectoryData: CPointer<*>?): Int = checkHresult(abiIFtpHomeDirectoryProvider_3(ptr, pszSessionId, pszSiteName, pszUserName, ppszHomeDirectoryData))
    fun GetUserHomeDirectoryData(pszSessionId: CValuesRef<*>?, pszSiteName: CValuesRef<*>?, pszUserName: CValuesRef<*>?, ppszHomeDirectoryData: CValuesRef<*>?): Int = memScoped { GetUserHomeDirectoryData(pszSessionId?.getPointer(this), pszSiteName?.getPointer(this), pszUserName?.getPointer(this), ppszHomeDirectoryData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x933b392u, 0x18ddu, 0x4097u, 0x8b9c83325c35d9a6uL)
    }
}

interface IFtpHomeDirectoryProviderImpl {
    fun GetUserHomeDirectoryData(pszSessionId: COpaquePointer?, pszSiteName: COpaquePointer?, pszUserName: COpaquePointer?, ppszHomeDirectoryData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x933b392u, 0x18ddu, 0x4097u, 0x8b9c83325c35d9a6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x933b392u, 0x18ddu, 0x4097u, 0x8b9c83325c35d9a6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IFtpHomeDirectoryProviderImpl).GetUserHomeDirectoryData(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIFtpLogProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFtpLogProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Log(pLoggingParameters: CPointer<*>?): Int = checkHresult(abiIFtpLogProvider_3(ptr, pLoggingParameters))
    fun Log(pLoggingParameters: CValuesRef<*>?): Int = memScoped { Log(pLoggingParameters?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa18a94ccu, 0x8299u, 0x4408u, 0x816c7c3baca1a40euL)
    }
}

interface IFtpLogProviderImpl {
    fun Log(pLoggingParameters: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa18a94ccu, 0x8299u, 0x4408u, 0x816c7c3baca1a40euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa18a94ccu, 0x8299u, 0x4408u, 0x816c7c3baca1a40euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFtpLogProviderImpl).Log(a0) } },
            ))
        }
    }
}

private fun abiIFtpPostprocessProvider_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IFtpPostprocessProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun HandlePostprocess(pPostProcessParameters: CPointer<*>?, pFtpProcessStatus: CPointer<*>?): Int = checkHresult(abiIFtpPostprocessProvider_3(ptr, pPostProcessParameters, pFtpProcessStatus))
    fun HandlePostprocess(pPostProcessParameters: CValuesRef<*>?, pFtpProcessStatus: CValuesRef<*>?): Int = memScoped { HandlePostprocess(pPostProcessParameters?.getPointer(this), pFtpProcessStatus?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4522cbc6u, 0x16cdu, 0x49adu, 0x86539a2c579e4280uL)
    }
}

interface IFtpPostprocessProviderImpl {
    fun HandlePostprocess(pPostProcessParameters: COpaquePointer?, pFtpProcessStatus: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4522cbc6u, 0x16cdu, 0x49adu, 0x86539a2c579e4280uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4522cbc6u, 0x16cdu, 0x49adu, 0x86539a2c579e4280uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFtpPostprocessProviderImpl).HandlePostprocess(a0, a1) } },
            ))
        }
    }
}

private fun abiIFtpPreprocessProvider_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IFtpPreprocessProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun HandlePreprocess(pPreProcessParameters: CPointer<*>?, pFtpProcessStatus: CPointer<*>?): Int = checkHresult(abiIFtpPreprocessProvider_3(ptr, pPreProcessParameters, pFtpProcessStatus))
    fun HandlePreprocess(pPreProcessParameters: CValuesRef<*>?, pFtpProcessStatus: CValuesRef<*>?): Int = memScoped { HandlePreprocess(pPreProcessParameters?.getPointer(this), pFtpProcessStatus?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa3c19b60u, 0x5a28u, 0x471au, 0x8f93ab30411cee82uL)
    }
}

interface IFtpPreprocessProviderImpl {
    fun HandlePreprocess(pPreProcessParameters: COpaquePointer?, pFtpProcessStatus: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa3c19b60u, 0x5a28u, 0x471au, 0x8f93ab30411cee82uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa3c19b60u, 0x5a28u, 0x471au, 0x8f93ab30411cee82uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFtpPreprocessProviderImpl).HandlePreprocess(a0, a1) } },
            ))
        }
    }
}

private fun abiIFtpProviderConstruct_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFtpProviderConstruct(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Construct(configurationEntries: CPointer<*>?): Int = checkHresult(abiIFtpProviderConstruct_3(ptr, configurationEntries))
    fun Construct(configurationEntries: CValuesRef<*>?): Int = memScoped { Construct(configurationEntries?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4d1a3f7bu, 0x412du, 0x447cu, 0xb19964f967e9a2dauL)
    }
}

interface IFtpProviderConstructImpl {
    fun Construct(configurationEntries: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4d1a3f7bu, 0x412du, 0x447cu, 0xb19964f967e9a2dauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4d1a3f7bu, 0x412du, 0x447cu, 0xb19964f967e9a2dauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFtpProviderConstructImpl).Construct(a0) } },
            ))
        }
    }
}

private fun abiIFtpRoleProvider_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

open class IFtpRoleProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsUserInRole(pszSessionId: CPointer<*>?, pszSiteName: CPointer<*>?, pszUserName: CPointer<*>?, pszRole: CPointer<*>?, pfIsInRole: CPointer<*>?): Int = checkHresult(abiIFtpRoleProvider_3(ptr, pszSessionId, pszSiteName, pszUserName, pszRole, pfIsInRole))
    fun IsUserInRole(pszSessionId: CValuesRef<*>?, pszSiteName: CValuesRef<*>?, pszUserName: CValuesRef<*>?, pszRole: CValuesRef<*>?, pfIsInRole: CValuesRef<*>?): Int = memScoped { IsUserInRole(pszSessionId?.getPointer(this), pszSiteName?.getPointer(this), pszUserName?.getPointer(this), pszRole?.getPointer(this), pfIsInRole?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x909c850du, 0x8ca0u, 0x4674u, 0x96b8cc2941535725uL)
    }
}

interface IFtpRoleProviderImpl {
    fun IsUserInRole(pszSessionId: COpaquePointer?, pszSiteName: COpaquePointer?, pszUserName: COpaquePointer?, pszRole: COpaquePointer?, pfIsInRole: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x909c850du, 0x8ca0u, 0x4674u, 0x96b8cc2941535725uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x909c850du, 0x8ca0u, 0x4674u, 0x96b8cc2941535725uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IFtpRoleProviderImpl).IsUserInRole(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIMSAdminBase2W_34(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiIMSAdminBase2W_35(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiIMSAdminBase2W_36(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 36).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt())

private fun abiIMSAdminBase2W_37(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt): Int = method(self, 37).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt())

private fun abiIMSAdminBase2W_38(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: UInt): Int = method(self, 38).toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toInt())

private fun abiIMSAdminBase2W_39(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt): Int = method(self, 39).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt())

open class IMSAdminBase2W(ptr: COpaquePointer) : IMSAdminBaseW(ptr) {
    fun BackupWithPasswd(pszMDBackupLocation: CPointer<*>?, dwMDVersion: UInt, dwMDFlags: UInt, pszPasswd: CPointer<*>?): Int = checkHresult(abiIMSAdminBase2W_34(ptr, pszMDBackupLocation, dwMDVersion, dwMDFlags, pszPasswd))
    fun BackupWithPasswd(pszMDBackupLocation: CValuesRef<*>?, dwMDVersion: UInt, dwMDFlags: UInt, pszPasswd: CValuesRef<*>?): Int = memScoped { BackupWithPasswd(pszMDBackupLocation?.getPointer(this), dwMDVersion, dwMDFlags, pszPasswd?.getPointer(this)) }
    fun RestoreWithPasswd(pszMDBackupLocation: CPointer<*>?, dwMDVersion: UInt, dwMDFlags: UInt, pszPasswd: CPointer<*>?): Int = checkHresult(abiIMSAdminBase2W_35(ptr, pszMDBackupLocation, dwMDVersion, dwMDFlags, pszPasswd))
    fun RestoreWithPasswd(pszMDBackupLocation: CValuesRef<*>?, dwMDVersion: UInt, dwMDFlags: UInt, pszPasswd: CValuesRef<*>?): Int = memScoped { RestoreWithPasswd(pszMDBackupLocation?.getPointer(this), dwMDVersion, dwMDFlags, pszPasswd?.getPointer(this)) }
    fun Export(pszPasswd: CPointer<*>?, pszFileName: CPointer<*>?, pszSourcePath: CPointer<*>?, dwMDFlags: UInt): Int = checkHresult(abiIMSAdminBase2W_36(ptr, pszPasswd, pszFileName, pszSourcePath, dwMDFlags))
    fun Export(pszPasswd: CValuesRef<*>?, pszFileName: CValuesRef<*>?, pszSourcePath: CValuesRef<*>?, dwMDFlags: UInt): Int = memScoped { Export(pszPasswd?.getPointer(this), pszFileName?.getPointer(this), pszSourcePath?.getPointer(this), dwMDFlags) }
    fun Import(pszPasswd: CPointer<*>?, pszFileName: CPointer<*>?, pszSourcePath: CPointer<*>?, pszDestPath: CPointer<*>?, dwMDFlags: UInt): Int = checkHresult(abiIMSAdminBase2W_37(ptr, pszPasswd, pszFileName, pszSourcePath, pszDestPath, dwMDFlags))
    fun Import(pszPasswd: CValuesRef<*>?, pszFileName: CValuesRef<*>?, pszSourcePath: CValuesRef<*>?, pszDestPath: CValuesRef<*>?, dwMDFlags: UInt): Int = memScoped { Import(pszPasswd?.getPointer(this), pszFileName?.getPointer(this), pszSourcePath?.getPointer(this), pszDestPath?.getPointer(this), dwMDFlags) }
    fun RestoreHistory(pszMDHistoryLocation: CPointer<*>?, dwMDMajorVersion: UInt, dwMDMinorVersion: UInt, dwMDFlags: UInt): Int = checkHresult(abiIMSAdminBase2W_38(ptr, pszMDHistoryLocation, dwMDMajorVersion, dwMDMinorVersion, dwMDFlags))
    fun RestoreHistory(pszMDHistoryLocation: CValuesRef<*>?, dwMDMajorVersion: UInt, dwMDMinorVersion: UInt, dwMDFlags: UInt): Int = memScoped { RestoreHistory(pszMDHistoryLocation?.getPointer(this), dwMDMajorVersion, dwMDMinorVersion, dwMDFlags) }
    fun EnumHistory(pszMDHistoryLocation: CPointer<*>?, pdwMDMajorVersion: CPointer<*>?, pdwMDMinorVersion: CPointer<*>?, pftMDHistoryTime: CPointer<*>?, dwMDEnumIndex: UInt): Int = checkHresult(abiIMSAdminBase2W_39(ptr, pszMDHistoryLocation, pdwMDMajorVersion, pdwMDMinorVersion, pftMDHistoryTime, dwMDEnumIndex))
    fun EnumHistory(pszMDHistoryLocation: CValuesRef<*>?, pdwMDMajorVersion: CValuesRef<*>?, pdwMDMinorVersion: CValuesRef<*>?, pftMDHistoryTime: CValuesRef<*>?, dwMDEnumIndex: UInt): Int = memScoped { EnumHistory(pszMDHistoryLocation?.getPointer(this), pdwMDMajorVersion?.getPointer(this), pdwMDMinorVersion?.getPointer(this), pftMDHistoryTime?.getPointer(this), dwMDEnumIndex) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8298d101u, 0xf992u, 0x43b7u, 0x8eca5052d885b995uL)
    }
}

interface IMSAdminBase2WImpl : IMSAdminBaseWImpl {
    fun BackupWithPasswd(pszMDBackupLocation: COpaquePointer?, dwMDVersion: UInt, dwMDFlags: UInt, pszPasswd: COpaquePointer?): Int
    fun RestoreWithPasswd(pszMDBackupLocation: COpaquePointer?, dwMDVersion: UInt, dwMDFlags: UInt, pszPasswd: COpaquePointer?): Int
    fun Export(pszPasswd: COpaquePointer?, pszFileName: COpaquePointer?, pszSourcePath: COpaquePointer?, dwMDFlags: UInt): Int
    fun Import(pszPasswd: COpaquePointer?, pszFileName: COpaquePointer?, pszSourcePath: COpaquePointer?, pszDestPath: COpaquePointer?, dwMDFlags: UInt): Int
    fun RestoreHistory(pszMDHistoryLocation: COpaquePointer?, dwMDMajorVersion: UInt, dwMDMinorVersion: UInt, dwMDFlags: UInt): Int
    fun EnumHistory(pszMDHistoryLocation: COpaquePointer?, pdwMDMajorVersion: COpaquePointer?, pdwMDMinorVersion: COpaquePointer?, pftMDHistoryTime: COpaquePointer?, dwMDEnumIndex: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8298d101u, 0xf992u, 0x43b7u, 0x8eca5052d885b995uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8298d101u, 0xf992u, 0x43b7u, 0x8eca5052d885b995uL), guidOf(0x70b51430u, 0xb6cau, 0x11d0u, 0xb9b900a0c922e750uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMSAdminBase2WImpl).AddKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMSAdminBase2WImpl).DeleteKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMSAdminBase2WImpl).DeleteChildKeys(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IMSAdminBase2WImpl).EnumKeys(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: Int, a5: Int -> implemented(self) { (it as IMSAdminBase2WImpl).CopyKey(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMSAdminBase2WImpl).RenameKey(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMSAdminBase2WImpl).SetData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMSAdminBase2WImpl).GetData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: UInt -> implemented(self) { (it as IMSAdminBase2WImpl).DeleteData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSAdminBase2WImpl).EnumData(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer?, a7: UInt, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as IMSAdminBase2WImpl).GetAllData(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: UInt -> implemented(self) { (it as IMSAdminBase2WImpl).DeleteAllData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: UInt, a6: UInt, a7: Int -> implemented(self) { (it as IMSAdminBase2WImpl).CopyData(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IMSAdminBase2WImpl).GetDataPaths(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSAdminBase2WImpl).OpenKey(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IMSAdminBase2WImpl).CloseKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt -> implemented(self) { (it as IMSAdminBase2WImpl).ChangePermissions(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSAdminBase2WImpl).SaveData() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMSAdminBase2WImpl).GetHandleInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSAdminBase2WImpl).GetSystemChangeNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMSAdminBase2WImpl).GetDataSetNumber(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IMSAdminBase2WImpl).SetLastChangeTime(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IMSAdminBase2WImpl).GetLastChangeTime(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSAdminBase2WImpl).KeyExchangePhase1() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSAdminBase2WImpl).KeyExchangePhase2() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as IMSAdminBase2WImpl).Backup(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as IMSAdminBase2WImpl).Restore(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IMSAdminBase2WImpl).EnumBackups(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IMSAdminBase2WImpl).DeleteBackup(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSAdminBase2WImpl).UnmarshalInterface(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSAdminBase2WImpl).GetServerGuid() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMSAdminBase2WImpl).BackupWithPasswd(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMSAdminBase2WImpl).RestoreWithPasswd(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IMSAdminBase2WImpl).Export(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as IMSAdminBase2WImpl).Import(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: UInt -> implemented(self) { (it as IMSAdminBase2WImpl).RestoreHistory(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as IMSAdminBase2WImpl).EnumHistory(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIMSAdminBase3W_40(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), address(a4))

open class IMSAdminBase3W(ptr: COpaquePointer) : IMSAdminBase2W(ptr) {
    fun GetChildPaths(hMDHandle: UInt, pszMDPath: CPointer<*>?, cchMDBufferSize: UInt, pszBuffer: CPointer<*>?, pcchMDRequiredBufferSize: CPointer<*>?): Int = checkHresult(abiIMSAdminBase3W_40(ptr, hMDHandle, pszMDPath, cchMDBufferSize, pszBuffer, pcchMDRequiredBufferSize))
    fun GetChildPaths(hMDHandle: UInt, pszMDPath: CValuesRef<*>?, cchMDBufferSize: UInt, pszBuffer: CValuesRef<*>?, pcchMDRequiredBufferSize: CValuesRef<*>?): Int = memScoped { GetChildPaths(hMDHandle, pszMDPath?.getPointer(this), cchMDBufferSize, pszBuffer?.getPointer(this), pcchMDRequiredBufferSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf612954du, 0x3b0bu, 0x4c56u, 0x9563227b7be624b4uL)
    }
}

interface IMSAdminBase3WImpl : IMSAdminBase2WImpl {
    fun GetChildPaths(hMDHandle: UInt, pszMDPath: COpaquePointer?, cchMDBufferSize: UInt, pszBuffer: COpaquePointer?, pcchMDRequiredBufferSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf612954du, 0x3b0bu, 0x4c56u, 0x9563227b7be624b4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf612954du, 0x3b0bu, 0x4c56u, 0x9563227b7be624b4uL), guidOf(0x8298d101u, 0xf992u, 0x43b7u, 0x8eca5052d885b995uL), guidOf(0x70b51430u, 0xb6cau, 0x11d0u, 0xb9b900a0c922e750uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMSAdminBase3WImpl).AddKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMSAdminBase3WImpl).DeleteKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMSAdminBase3WImpl).DeleteChildKeys(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IMSAdminBase3WImpl).EnumKeys(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: Int, a5: Int -> implemented(self) { (it as IMSAdminBase3WImpl).CopyKey(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMSAdminBase3WImpl).RenameKey(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMSAdminBase3WImpl).SetData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMSAdminBase3WImpl).GetData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: UInt -> implemented(self) { (it as IMSAdminBase3WImpl).DeleteData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSAdminBase3WImpl).EnumData(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer?, a7: UInt, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as IMSAdminBase3WImpl).GetAllData(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: UInt -> implemented(self) { (it as IMSAdminBase3WImpl).DeleteAllData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: UInt, a6: UInt, a7: Int -> implemented(self) { (it as IMSAdminBase3WImpl).CopyData(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IMSAdminBase3WImpl).GetDataPaths(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSAdminBase3WImpl).OpenKey(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IMSAdminBase3WImpl).CloseKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt -> implemented(self) { (it as IMSAdminBase3WImpl).ChangePermissions(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSAdminBase3WImpl).SaveData() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMSAdminBase3WImpl).GetHandleInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSAdminBase3WImpl).GetSystemChangeNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMSAdminBase3WImpl).GetDataSetNumber(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IMSAdminBase3WImpl).SetLastChangeTime(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IMSAdminBase3WImpl).GetLastChangeTime(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSAdminBase3WImpl).KeyExchangePhase1() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSAdminBase3WImpl).KeyExchangePhase2() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as IMSAdminBase3WImpl).Backup(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as IMSAdminBase3WImpl).Restore(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IMSAdminBase3WImpl).EnumBackups(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IMSAdminBase3WImpl).DeleteBackup(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSAdminBase3WImpl).UnmarshalInterface(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSAdminBase3WImpl).GetServerGuid() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMSAdminBase3WImpl).BackupWithPasswd(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMSAdminBase3WImpl).RestoreWithPasswd(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IMSAdminBase3WImpl).Export(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as IMSAdminBase3WImpl).Import(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: UInt -> implemented(self) { (it as IMSAdminBase3WImpl).RestoreHistory(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as IMSAdminBase3WImpl).EnumHistory(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMSAdminBase3WImpl).GetChildPaths(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIMSAdminBaseSinkW_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMSAdminBaseSinkW_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IMSAdminBaseSinkW(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SinkNotify(dwMDNumElements: UInt, pcoChangeList: CPointer<*>?): Int = checkHresult(abiIMSAdminBaseSinkW_3(ptr, dwMDNumElements, pcoChangeList))
    fun SinkNotify(dwMDNumElements: UInt, pcoChangeList: CValuesRef<*>?): Int = memScoped { SinkNotify(dwMDNumElements, pcoChangeList?.getPointer(this)) }
    fun ShutdownNotify(): Int = checkHresult(abiIMSAdminBaseSinkW_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9e69612u, 0xb80du, 0x11d0u, 0xb9b900a0c922e750uL)
    }
}

interface IMSAdminBaseSinkWImpl {
    fun SinkNotify(dwMDNumElements: UInt, pcoChangeList: COpaquePointer?): Int
    fun ShutdownNotify(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9e69612u, 0xb80du, 0x11d0u, 0xb9b900a0c922e750uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa9e69612u, 0xb80du, 0x11d0u, 0xb9b900a0c922e750uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMSAdminBaseSinkWImpl).SinkNotify(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSAdminBaseSinkWImpl).ShutdownNotify() } },
            ))
        }
    }
}

private fun abiIMSAdminBaseW_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMSAdminBaseW_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMSAdminBaseW_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMSAdminBaseW_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt())

private fun abiIMSAdminBaseW_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: Int, a5: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), a4, a5)

private fun abiIMSAdminBaseW_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIMSAdminBaseW_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIMSAdminBaseW_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIMSAdminBaseW_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), a3.toInt())

private fun abiIMSAdminBaseW_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt(), address(a4))

private fun abiIMSAdminBaseW_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?, a7: UInt, a8: CPointer<*>?, a9: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Int, Int, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), a3.toInt(), a4.toInt(), address(a5), address(a6), a7.toInt(), address(a8), address(a9))

private fun abiIMSAdminBaseW_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), a3.toInt())

private fun abiIMSAdminBaseW_15(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: UInt, a6: UInt, a7: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), a4.toInt(), a5.toInt(), a6.toInt(), a7)

private fun abiIMSAdminBaseW_16(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), a3.toInt(), a4.toInt(), address(a5), address(a6))

private fun abiIMSAdminBaseW_17(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), a3.toInt(), address(a4))

private fun abiIMSAdminBaseW_18(self: COpaquePointer?, a0: UInt): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMSAdminBaseW_19(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt())

private fun abiIMSAdminBaseW_20(self: COpaquePointer?): Int = method(self, 20).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSAdminBaseW_21(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMSAdminBaseW_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSAdminBaseW_23(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIMSAdminBaseW_24(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3)

private fun abiIMSAdminBaseW_25(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int): Int = method(self, 25).toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3)

private fun abiIMSAdminBaseW_26(self: COpaquePointer?): Int = method(self, 26).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSAdminBaseW_27(self: COpaquePointer?): Int = method(self, 27).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSAdminBaseW_28(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiIMSAdminBaseW_29(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiIMSAdminBaseW_30(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt())

private fun abiIMSAdminBaseW_31(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIMSAdminBaseW_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSAdminBaseW_33(self: COpaquePointer?): Int = method(self, 33).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IMSAdminBaseW(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddKey(hMDHandle: UInt, pszMDPath: CPointer<*>?): Int = checkHresult(abiIMSAdminBaseW_3(ptr, hMDHandle, pszMDPath))
    fun AddKey(hMDHandle: UInt, pszMDPath: CValuesRef<*>?): Int = memScoped { AddKey(hMDHandle, pszMDPath?.getPointer(this)) }
    fun DeleteKey(hMDHandle: UInt, pszMDPath: CPointer<*>?): Int = checkHresult(abiIMSAdminBaseW_4(ptr, hMDHandle, pszMDPath))
    fun DeleteKey(hMDHandle: UInt, pszMDPath: CValuesRef<*>?): Int = memScoped { DeleteKey(hMDHandle, pszMDPath?.getPointer(this)) }
    fun DeleteChildKeys(hMDHandle: UInt, pszMDPath: CPointer<*>?): Int = checkHresult(abiIMSAdminBaseW_5(ptr, hMDHandle, pszMDPath))
    fun DeleteChildKeys(hMDHandle: UInt, pszMDPath: CValuesRef<*>?): Int = memScoped { DeleteChildKeys(hMDHandle, pszMDPath?.getPointer(this)) }
    fun EnumKeys(hMDHandle: UInt, pszMDPath: CPointer<*>?, pszMDName: CPointer<*>?, dwMDEnumObjectIndex: UInt): Int = checkHresult(abiIMSAdminBaseW_6(ptr, hMDHandle, pszMDPath, pszMDName, dwMDEnumObjectIndex))
    fun EnumKeys(hMDHandle: UInt, pszMDPath: CValuesRef<*>?, pszMDName: CValuesRef<*>?, dwMDEnumObjectIndex: UInt): Int = memScoped { EnumKeys(hMDHandle, pszMDPath?.getPointer(this), pszMDName?.getPointer(this), dwMDEnumObjectIndex) }
    fun CopyKey(hMDSourceHandle: UInt, pszMDSourcePath: CPointer<*>?, hMDDestHandle: UInt, pszMDDestPath: CPointer<*>?, bMDOverwriteFlag: Int, bMDCopyFlag: Int): Int = checkHresult(abiIMSAdminBaseW_7(ptr, hMDSourceHandle, pszMDSourcePath, hMDDestHandle, pszMDDestPath, bMDOverwriteFlag, bMDCopyFlag))
    fun CopyKey(hMDSourceHandle: UInt, pszMDSourcePath: CValuesRef<*>?, hMDDestHandle: UInt, pszMDDestPath: CValuesRef<*>?, bMDOverwriteFlag: Int, bMDCopyFlag: Int): Int = memScoped { CopyKey(hMDSourceHandle, pszMDSourcePath?.getPointer(this), hMDDestHandle, pszMDDestPath?.getPointer(this), bMDOverwriteFlag, bMDCopyFlag) }
    fun RenameKey(hMDHandle: UInt, pszMDPath: CPointer<*>?, pszMDNewName: CPointer<*>?): Int = checkHresult(abiIMSAdminBaseW_8(ptr, hMDHandle, pszMDPath, pszMDNewName))
    fun RenameKey(hMDHandle: UInt, pszMDPath: CValuesRef<*>?, pszMDNewName: CValuesRef<*>?): Int = memScoped { RenameKey(hMDHandle, pszMDPath?.getPointer(this), pszMDNewName?.getPointer(this)) }
    fun SetData(hMDHandle: UInt, pszMDPath: CPointer<*>?, pmdrMDData: CPointer<*>?): Int = checkHresult(abiIMSAdminBaseW_9(ptr, hMDHandle, pszMDPath, pmdrMDData))
    fun SetData(hMDHandle: UInt, pszMDPath: CValuesRef<*>?, pmdrMDData: CValuesRef<*>?): Int = memScoped { SetData(hMDHandle, pszMDPath?.getPointer(this), pmdrMDData?.getPointer(this)) }
    fun GetData(hMDHandle: UInt, pszMDPath: CPointer<*>?, pmdrMDData: CPointer<*>?, pdwMDRequiredDataLen: CPointer<*>?): Int = checkHresult(abiIMSAdminBaseW_10(ptr, hMDHandle, pszMDPath, pmdrMDData, pdwMDRequiredDataLen))
    fun GetData(hMDHandle: UInt, pszMDPath: CValuesRef<*>?, pmdrMDData: CValuesRef<*>?, pdwMDRequiredDataLen: CValuesRef<*>?): Int = memScoped { GetData(hMDHandle, pszMDPath?.getPointer(this), pmdrMDData?.getPointer(this), pdwMDRequiredDataLen?.getPointer(this)) }
    fun DeleteData(hMDHandle: UInt, pszMDPath: CPointer<*>?, dwMDIdentifier: UInt, dwMDDataType: UInt): Int = checkHresult(abiIMSAdminBaseW_11(ptr, hMDHandle, pszMDPath, dwMDIdentifier, dwMDDataType))
    fun DeleteData(hMDHandle: UInt, pszMDPath: CValuesRef<*>?, dwMDIdentifier: UInt, dwMDDataType: UInt): Int = memScoped { DeleteData(hMDHandle, pszMDPath?.getPointer(this), dwMDIdentifier, dwMDDataType) }
    fun EnumData(hMDHandle: UInt, pszMDPath: CPointer<*>?, pmdrMDData: CPointer<*>?, dwMDEnumDataIndex: UInt, pdwMDRequiredDataLen: CPointer<*>?): Int = checkHresult(abiIMSAdminBaseW_12(ptr, hMDHandle, pszMDPath, pmdrMDData, dwMDEnumDataIndex, pdwMDRequiredDataLen))
    fun EnumData(hMDHandle: UInt, pszMDPath: CValuesRef<*>?, pmdrMDData: CValuesRef<*>?, dwMDEnumDataIndex: UInt, pdwMDRequiredDataLen: CValuesRef<*>?): Int = memScoped { EnumData(hMDHandle, pszMDPath?.getPointer(this), pmdrMDData?.getPointer(this), dwMDEnumDataIndex, pdwMDRequiredDataLen?.getPointer(this)) }
    fun GetAllData(hMDHandle: UInt, pszMDPath: CPointer<*>?, dwMDAttributes: UInt, dwMDUserType: UInt, dwMDDataType: UInt, pdwMDNumDataEntries: CPointer<*>?, pdwMDDataSetNumber: CPointer<*>?, dwMDBufferSize: UInt, pbMDBuffer: CPointer<*>?, pdwMDRequiredBufferSize: CPointer<*>?): Int = checkHresult(abiIMSAdminBaseW_13(ptr, hMDHandle, pszMDPath, dwMDAttributes, dwMDUserType, dwMDDataType, pdwMDNumDataEntries, pdwMDDataSetNumber, dwMDBufferSize, pbMDBuffer, pdwMDRequiredBufferSize))
    fun GetAllData(hMDHandle: UInt, pszMDPath: CValuesRef<*>?, dwMDAttributes: UInt, dwMDUserType: UInt, dwMDDataType: UInt, pdwMDNumDataEntries: CValuesRef<*>?, pdwMDDataSetNumber: CValuesRef<*>?, dwMDBufferSize: UInt, pbMDBuffer: CValuesRef<*>?, pdwMDRequiredBufferSize: CValuesRef<*>?): Int = memScoped { GetAllData(hMDHandle, pszMDPath?.getPointer(this), dwMDAttributes, dwMDUserType, dwMDDataType, pdwMDNumDataEntries?.getPointer(this), pdwMDDataSetNumber?.getPointer(this), dwMDBufferSize, pbMDBuffer?.getPointer(this), pdwMDRequiredBufferSize?.getPointer(this)) }
    fun DeleteAllData(hMDHandle: UInt, pszMDPath: CPointer<*>?, dwMDUserType: UInt, dwMDDataType: UInt): Int = checkHresult(abiIMSAdminBaseW_14(ptr, hMDHandle, pszMDPath, dwMDUserType, dwMDDataType))
    fun DeleteAllData(hMDHandle: UInt, pszMDPath: CValuesRef<*>?, dwMDUserType: UInt, dwMDDataType: UInt): Int = memScoped { DeleteAllData(hMDHandle, pszMDPath?.getPointer(this), dwMDUserType, dwMDDataType) }
    fun CopyData(hMDSourceHandle: UInt, pszMDSourcePath: CPointer<*>?, hMDDestHandle: UInt, pszMDDestPath: CPointer<*>?, dwMDAttributes: UInt, dwMDUserType: UInt, dwMDDataType: UInt, bMDCopyFlag: Int): Int = checkHresult(abiIMSAdminBaseW_15(ptr, hMDSourceHandle, pszMDSourcePath, hMDDestHandle, pszMDDestPath, dwMDAttributes, dwMDUserType, dwMDDataType, bMDCopyFlag))
    fun CopyData(hMDSourceHandle: UInt, pszMDSourcePath: CValuesRef<*>?, hMDDestHandle: UInt, pszMDDestPath: CValuesRef<*>?, dwMDAttributes: UInt, dwMDUserType: UInt, dwMDDataType: UInt, bMDCopyFlag: Int): Int = memScoped { CopyData(hMDSourceHandle, pszMDSourcePath?.getPointer(this), hMDDestHandle, pszMDDestPath?.getPointer(this), dwMDAttributes, dwMDUserType, dwMDDataType, bMDCopyFlag) }
    fun GetDataPaths(hMDHandle: UInt, pszMDPath: CPointer<*>?, dwMDIdentifier: UInt, dwMDDataType: UInt, dwMDBufferSize: UInt, pszBuffer: CPointer<*>?, pdwMDRequiredBufferSize: CPointer<*>?): Int = checkHresult(abiIMSAdminBaseW_16(ptr, hMDHandle, pszMDPath, dwMDIdentifier, dwMDDataType, dwMDBufferSize, pszBuffer, pdwMDRequiredBufferSize))
    fun GetDataPaths(hMDHandle: UInt, pszMDPath: CValuesRef<*>?, dwMDIdentifier: UInt, dwMDDataType: UInt, dwMDBufferSize: UInt, pszBuffer: CValuesRef<*>?, pdwMDRequiredBufferSize: CValuesRef<*>?): Int = memScoped { GetDataPaths(hMDHandle, pszMDPath?.getPointer(this), dwMDIdentifier, dwMDDataType, dwMDBufferSize, pszBuffer?.getPointer(this), pdwMDRequiredBufferSize?.getPointer(this)) }
    fun OpenKey(hMDHandle: UInt, pszMDPath: CPointer<*>?, dwMDAccessRequested: UInt, dwMDTimeOut: UInt, phMDNewHandle: CPointer<*>?): Int = checkHresult(abiIMSAdminBaseW_17(ptr, hMDHandle, pszMDPath, dwMDAccessRequested, dwMDTimeOut, phMDNewHandle))
    fun OpenKey(hMDHandle: UInt, pszMDPath: CValuesRef<*>?, dwMDAccessRequested: UInt, dwMDTimeOut: UInt, phMDNewHandle: CValuesRef<*>?): Int = memScoped { OpenKey(hMDHandle, pszMDPath?.getPointer(this), dwMDAccessRequested, dwMDTimeOut, phMDNewHandle?.getPointer(this)) }
    fun CloseKey(hMDHandle: UInt): Int = checkHresult(abiIMSAdminBaseW_18(ptr, hMDHandle))
    fun ChangePermissions(hMDHandle: UInt, dwMDTimeOut: UInt, dwMDAccessRequested: UInt): Int = checkHresult(abiIMSAdminBaseW_19(ptr, hMDHandle, dwMDTimeOut, dwMDAccessRequested))
    fun SaveData(): Int = checkHresult(abiIMSAdminBaseW_20(ptr))
    fun GetHandleInfo(hMDHandle: UInt, pmdhiInfo: CPointer<*>?): Int = checkHresult(abiIMSAdminBaseW_21(ptr, hMDHandle, pmdhiInfo))
    fun GetHandleInfo(hMDHandle: UInt, pmdhiInfo: CValuesRef<*>?): Int = memScoped { GetHandleInfo(hMDHandle, pmdhiInfo?.getPointer(this)) }
    fun GetSystemChangeNumber(pdwSystemChangeNumber: CPointer<*>?): Int = checkHresult(abiIMSAdminBaseW_22(ptr, pdwSystemChangeNumber))
    fun GetSystemChangeNumber(pdwSystemChangeNumber: CValuesRef<*>?): Int = memScoped { GetSystemChangeNumber(pdwSystemChangeNumber?.getPointer(this)) }
    fun GetDataSetNumber(hMDHandle: UInt, pszMDPath: CPointer<*>?, pdwMDDataSetNumber: CPointer<*>?): Int = checkHresult(abiIMSAdminBaseW_23(ptr, hMDHandle, pszMDPath, pdwMDDataSetNumber))
    fun GetDataSetNumber(hMDHandle: UInt, pszMDPath: CValuesRef<*>?, pdwMDDataSetNumber: CValuesRef<*>?): Int = memScoped { GetDataSetNumber(hMDHandle, pszMDPath?.getPointer(this), pdwMDDataSetNumber?.getPointer(this)) }
    fun SetLastChangeTime(hMDHandle: UInt, pszMDPath: CPointer<*>?, pftMDLastChangeTime: CPointer<*>?, bLocalTime: Int): Int = checkHresult(abiIMSAdminBaseW_24(ptr, hMDHandle, pszMDPath, pftMDLastChangeTime, bLocalTime))
    fun SetLastChangeTime(hMDHandle: UInt, pszMDPath: CValuesRef<*>?, pftMDLastChangeTime: CValuesRef<*>?, bLocalTime: Int): Int = memScoped { SetLastChangeTime(hMDHandle, pszMDPath?.getPointer(this), pftMDLastChangeTime?.getPointer(this), bLocalTime) }
    fun GetLastChangeTime(hMDHandle: UInt, pszMDPath: CPointer<*>?, pftMDLastChangeTime: CPointer<*>?, bLocalTime: Int): Int = checkHresult(abiIMSAdminBaseW_25(ptr, hMDHandle, pszMDPath, pftMDLastChangeTime, bLocalTime))
    fun GetLastChangeTime(hMDHandle: UInt, pszMDPath: CValuesRef<*>?, pftMDLastChangeTime: CValuesRef<*>?, bLocalTime: Int): Int = memScoped { GetLastChangeTime(hMDHandle, pszMDPath?.getPointer(this), pftMDLastChangeTime?.getPointer(this), bLocalTime) }
    fun KeyExchangePhase1(): Int = checkHresult(abiIMSAdminBaseW_26(ptr))
    fun KeyExchangePhase2(): Int = checkHresult(abiIMSAdminBaseW_27(ptr))
    fun Backup(pszMDBackupLocation: CPointer<*>?, dwMDVersion: UInt, dwMDFlags: UInt): Int = checkHresult(abiIMSAdminBaseW_28(ptr, pszMDBackupLocation, dwMDVersion, dwMDFlags))
    fun Backup(pszMDBackupLocation: CValuesRef<*>?, dwMDVersion: UInt, dwMDFlags: UInt): Int = memScoped { Backup(pszMDBackupLocation?.getPointer(this), dwMDVersion, dwMDFlags) }
    fun Restore(pszMDBackupLocation: CPointer<*>?, dwMDVersion: UInt, dwMDFlags: UInt): Int = checkHresult(abiIMSAdminBaseW_29(ptr, pszMDBackupLocation, dwMDVersion, dwMDFlags))
    fun Restore(pszMDBackupLocation: CValuesRef<*>?, dwMDVersion: UInt, dwMDFlags: UInt): Int = memScoped { Restore(pszMDBackupLocation?.getPointer(this), dwMDVersion, dwMDFlags) }
    fun EnumBackups(pszMDBackupLocation: CPointer<*>?, pdwMDVersion: CPointer<*>?, pftMDBackupTime: CPointer<*>?, dwMDEnumIndex: UInt): Int = checkHresult(abiIMSAdminBaseW_30(ptr, pszMDBackupLocation, pdwMDVersion, pftMDBackupTime, dwMDEnumIndex))
    fun EnumBackups(pszMDBackupLocation: CValuesRef<*>?, pdwMDVersion: CValuesRef<*>?, pftMDBackupTime: CValuesRef<*>?, dwMDEnumIndex: UInt): Int = memScoped { EnumBackups(pszMDBackupLocation?.getPointer(this), pdwMDVersion?.getPointer(this), pftMDBackupTime?.getPointer(this), dwMDEnumIndex) }
    fun DeleteBackup(pszMDBackupLocation: CPointer<*>?, dwMDVersion: UInt): Int = checkHresult(abiIMSAdminBaseW_31(ptr, pszMDBackupLocation, dwMDVersion))
    fun DeleteBackup(pszMDBackupLocation: CValuesRef<*>?, dwMDVersion: UInt): Int = memScoped { DeleteBackup(pszMDBackupLocation?.getPointer(this), dwMDVersion) }
    fun UnmarshalInterface(piadmbwInterface: CPointer<*>?): Int = checkHresult(abiIMSAdminBaseW_32(ptr, piadmbwInterface))
    fun UnmarshalInterface(piadmbwInterface: CValuesRef<*>?): Int = memScoped { UnmarshalInterface(piadmbwInterface?.getPointer(this)) }
    fun GetServerGuid(): Int = checkHresult(abiIMSAdminBaseW_33(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70b51430u, 0xb6cau, 0x11d0u, 0xb9b900a0c922e750uL)
    }
}

interface IMSAdminBaseWImpl {
    fun AddKey(hMDHandle: UInt, pszMDPath: COpaquePointer?): Int
    fun DeleteKey(hMDHandle: UInt, pszMDPath: COpaquePointer?): Int
    fun DeleteChildKeys(hMDHandle: UInt, pszMDPath: COpaquePointer?): Int
    fun EnumKeys(hMDHandle: UInt, pszMDPath: COpaquePointer?, pszMDName: COpaquePointer?, dwMDEnumObjectIndex: UInt): Int
    fun CopyKey(hMDSourceHandle: UInt, pszMDSourcePath: COpaquePointer?, hMDDestHandle: UInt, pszMDDestPath: COpaquePointer?, bMDOverwriteFlag: Int, bMDCopyFlag: Int): Int
    fun RenameKey(hMDHandle: UInt, pszMDPath: COpaquePointer?, pszMDNewName: COpaquePointer?): Int
    fun SetData(hMDHandle: UInt, pszMDPath: COpaquePointer?, pmdrMDData: COpaquePointer?): Int
    fun GetData(hMDHandle: UInt, pszMDPath: COpaquePointer?, pmdrMDData: COpaquePointer?, pdwMDRequiredDataLen: COpaquePointer?): Int
    fun DeleteData(hMDHandle: UInt, pszMDPath: COpaquePointer?, dwMDIdentifier: UInt, dwMDDataType: UInt): Int
    fun EnumData(hMDHandle: UInt, pszMDPath: COpaquePointer?, pmdrMDData: COpaquePointer?, dwMDEnumDataIndex: UInt, pdwMDRequiredDataLen: COpaquePointer?): Int
    fun GetAllData(hMDHandle: UInt, pszMDPath: COpaquePointer?, dwMDAttributes: UInt, dwMDUserType: UInt, dwMDDataType: UInt, pdwMDNumDataEntries: COpaquePointer?, pdwMDDataSetNumber: COpaquePointer?, dwMDBufferSize: UInt, pbMDBuffer: COpaquePointer?, pdwMDRequiredBufferSize: COpaquePointer?): Int
    fun DeleteAllData(hMDHandle: UInt, pszMDPath: COpaquePointer?, dwMDUserType: UInt, dwMDDataType: UInt): Int
    fun CopyData(hMDSourceHandle: UInt, pszMDSourcePath: COpaquePointer?, hMDDestHandle: UInt, pszMDDestPath: COpaquePointer?, dwMDAttributes: UInt, dwMDUserType: UInt, dwMDDataType: UInt, bMDCopyFlag: Int): Int
    fun GetDataPaths(hMDHandle: UInt, pszMDPath: COpaquePointer?, dwMDIdentifier: UInt, dwMDDataType: UInt, dwMDBufferSize: UInt, pszBuffer: COpaquePointer?, pdwMDRequiredBufferSize: COpaquePointer?): Int
    fun OpenKey(hMDHandle: UInt, pszMDPath: COpaquePointer?, dwMDAccessRequested: UInt, dwMDTimeOut: UInt, phMDNewHandle: COpaquePointer?): Int
    fun CloseKey(hMDHandle: UInt): Int
    fun ChangePermissions(hMDHandle: UInt, dwMDTimeOut: UInt, dwMDAccessRequested: UInt): Int
    fun SaveData(): Int
    fun GetHandleInfo(hMDHandle: UInt, pmdhiInfo: COpaquePointer?): Int
    fun GetSystemChangeNumber(pdwSystemChangeNumber: COpaquePointer?): Int
    fun GetDataSetNumber(hMDHandle: UInt, pszMDPath: COpaquePointer?, pdwMDDataSetNumber: COpaquePointer?): Int
    fun SetLastChangeTime(hMDHandle: UInt, pszMDPath: COpaquePointer?, pftMDLastChangeTime: COpaquePointer?, bLocalTime: Int): Int
    fun GetLastChangeTime(hMDHandle: UInt, pszMDPath: COpaquePointer?, pftMDLastChangeTime: COpaquePointer?, bLocalTime: Int): Int
    fun KeyExchangePhase1(): Int
    fun KeyExchangePhase2(): Int
    fun Backup(pszMDBackupLocation: COpaquePointer?, dwMDVersion: UInt, dwMDFlags: UInt): Int
    fun Restore(pszMDBackupLocation: COpaquePointer?, dwMDVersion: UInt, dwMDFlags: UInt): Int
    fun EnumBackups(pszMDBackupLocation: COpaquePointer?, pdwMDVersion: COpaquePointer?, pftMDBackupTime: COpaquePointer?, dwMDEnumIndex: UInt): Int
    fun DeleteBackup(pszMDBackupLocation: COpaquePointer?, dwMDVersion: UInt): Int
    fun UnmarshalInterface(piadmbwInterface: COpaquePointer?): Int
    fun GetServerGuid(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70b51430u, 0xb6cau, 0x11d0u, 0xb9b900a0c922e750uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x70b51430u, 0xb6cau, 0x11d0u, 0xb9b900a0c922e750uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMSAdminBaseWImpl).AddKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMSAdminBaseWImpl).DeleteKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMSAdminBaseWImpl).DeleteChildKeys(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IMSAdminBaseWImpl).EnumKeys(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: Int, a5: Int -> implemented(self) { (it as IMSAdminBaseWImpl).CopyKey(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMSAdminBaseWImpl).RenameKey(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMSAdminBaseWImpl).SetData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMSAdminBaseWImpl).GetData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: UInt -> implemented(self) { (it as IMSAdminBaseWImpl).DeleteData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSAdminBaseWImpl).EnumData(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer?, a7: UInt, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as IMSAdminBaseWImpl).GetAllData(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: UInt -> implemented(self) { (it as IMSAdminBaseWImpl).DeleteAllData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: UInt, a6: UInt, a7: Int -> implemented(self) { (it as IMSAdminBaseWImpl).CopyData(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IMSAdminBaseWImpl).GetDataPaths(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSAdminBaseWImpl).OpenKey(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IMSAdminBaseWImpl).CloseKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt -> implemented(self) { (it as IMSAdminBaseWImpl).ChangePermissions(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSAdminBaseWImpl).SaveData() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMSAdminBaseWImpl).GetHandleInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSAdminBaseWImpl).GetSystemChangeNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMSAdminBaseWImpl).GetDataSetNumber(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IMSAdminBaseWImpl).SetLastChangeTime(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IMSAdminBaseWImpl).GetLastChangeTime(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSAdminBaseWImpl).KeyExchangePhase1() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSAdminBaseWImpl).KeyExchangePhase2() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as IMSAdminBaseWImpl).Backup(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as IMSAdminBaseWImpl).Restore(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IMSAdminBaseWImpl).EnumBackups(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IMSAdminBaseWImpl).DeleteBackup(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSAdminBaseWImpl).UnmarshalInterface(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSAdminBaseWImpl).GetServerGuid() } },
            ))
        }
    }
}

private fun abiIMSImpExpHelpW_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

open class IMSImpExpHelpW(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EnumeratePathsInFile(pszFileName: CPointer<*>?, pszKeyType: CPointer<*>?, dwMDBufferSize: UInt, pszBuffer: CPointer<*>?, pdwMDRequiredBufferSize: CPointer<*>?): Int = checkHresult(abiIMSImpExpHelpW_3(ptr, pszFileName, pszKeyType, dwMDBufferSize, pszBuffer, pdwMDRequiredBufferSize))
    fun EnumeratePathsInFile(pszFileName: CValuesRef<*>?, pszKeyType: CValuesRef<*>?, dwMDBufferSize: UInt, pszBuffer: CValuesRef<*>?, pdwMDRequiredBufferSize: CValuesRef<*>?): Int = memScoped { EnumeratePathsInFile(pszFileName?.getPointer(this), pszKeyType?.getPointer(this), dwMDBufferSize, pszBuffer?.getPointer(this), pdwMDRequiredBufferSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29ff67ffu, 0x8050u, 0x480fu, 0x9f30cc41635f2f9duL)
    }
}

interface IMSImpExpHelpWImpl {
    fun EnumeratePathsInFile(pszFileName: COpaquePointer?, pszKeyType: COpaquePointer?, dwMDBufferSize: UInt, pszBuffer: COpaquePointer?, pdwMDRequiredBufferSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29ff67ffu, 0x8050u, 0x480fu, 0x9f30cc41635f2f9duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x29ff67ffu, 0x8050u, 0x480fu, 0x9f30cc41635f2f9duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMSImpExpHelpWImpl).EnumeratePathsInFile(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

class LOGGING_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    var pszSessionId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszSiteName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszUserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pszHostName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pszRemoteIpAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dwRemoteIpPort: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var pszLocalIpAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var dwLocalIpPort: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var BytesSent: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    var BytesReceived: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var pszCommand: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var pszCommandParameters: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var pszFullPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var dwElapsedMilliseconds: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var FtpStatus: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var FtpSubStatus: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var hrStatus: Int
        get() = memberAt<IntVar>(116L).value
        set(value) {
            memberAt<IntVar>(116L).value = value
        }
    var pszInformation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
}

class MD_CHANGE_OBJECT_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pszMDPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwMDChangeType: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwMDNumDataIDs: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var pdwMDDataIDs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias METADATATYPES = Int

const val ALL_METADATA: Int = 0

const val DWORD_METADATA: Int = 1

const val STRING_METADATA: Int = 2

const val BINARY_METADATA: Int = 3

const val EXPANDSZ_METADATA: Int = 4

const val MULTISZ_METADATA: Int = 5

const val INVALID_END_METADATA: Int = 6

class METADATA_GETALL_INTERNAL_RECORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var dwMDDataOffset: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var pbMDData: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var dwMDIdentifier: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMDAttributes: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwMDUserType: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwMDDataType: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwMDDataLen: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(24L)
    var dwMDDataTag: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class METADATA_GETALL_RECORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var dwMDIdentifier: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMDAttributes: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwMDUserType: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwMDDataType: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwMDDataLen: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwMDDataOffset: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwMDDataTag: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class METADATA_HANDLE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwMDPermissions: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMDSystemChangeNumber: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class METADATA_RECORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwMDIdentifier: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMDAttributes: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwMDUserType: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwMDDataType: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwMDDataLen: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pbMDData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwMDDataTag: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class POST_PROCESS_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    var pszSessionId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszSiteName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszUserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pszHostName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pszRemoteIpAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dwRemoteIpPort: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var pszLocalIpAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var dwLocalIpPort: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var BytesSent: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    var BytesReceived: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var pszCommand: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var pszCommandParameters: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var pszFullPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var pszPhysicalPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var FtpStatus: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var FtpSubStatus: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var hrStatus: Int
        get() = memberAt<IntVar>(120L).value
        set(value) {
            memberAt<IntVar>(120L).value = value
        }
    val SessionStartTime: platform.windows.FILETIME get() = memberAt(124L)
    var BytesSentPerSession: ULong
        get() = memberAt<ULongVar>(136L).value
        set(value) {
            memberAt<ULongVar>(136L).value = value
        }
    var BytesReceivedPerSession: ULong
        get() = memberAt<ULongVar>(144L).value
        set(value) {
            memberAt<ULongVar>(144L).value = value
        }
}

class PRE_PROCESS_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var pszSessionId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszSiteName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszUserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pszHostName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pszRemoteIpAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dwRemoteIpPort: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var pszLocalIpAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var dwLocalIpPort: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var pszCommand: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pszCommandParameters: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    val SessionStartTime: platform.windows.FILETIME get() = memberAt(80L)
    var BytesSentPerSession: ULong
        get() = memberAt<ULongVar>(88L).value
        set(value) {
            memberAt<ULongVar>(88L).value = value
        }
    var BytesReceivedPerSession: ULong
        get() = memberAt<ULongVar>(96L).value
        set(value) {
            memberAt<ULongVar>(96L).value = value
        }
}

typealias SF_PROPERTY_IIS = Int

const val SF_PROPERTY_SSL_CTXT: Int = 0

const val SF_PROPERTY_INSTANCE_NUM_ID: Int = 1

typealias SF_REQ_TYPE = Int

const val SF_REQ_SEND_RESPONSE_HEADER: Int = 0

const val SF_REQ_ADD_HEADERS_ON_DENIAL: Int = 1

const val SF_REQ_SET_NEXT_READ_SIZE: Int = 2

const val SF_REQ_SET_PROXY_INFO: Int = 3

const val SF_REQ_GET_CONNID: Int = 4

const val SF_REQ_SET_CERTIFICATE_INFO: Int = 5

const val SF_REQ_GET_PROPERTY: Int = 6

const val SF_REQ_NORMALIZE_URL: Int = 7

const val SF_REQ_DISABLE_NOTIFICATIONS: Int = 8

typealias SF_STATUS_TYPE = Int

const val SF_STATUS_REQ_FINISHED: Int = 134217728

const val SF_STATUS_REQ_FINISHED_KEEP_CONN: Int = 134217729

const val SF_STATUS_REQ_NEXT_NOTIFICATION: Int = 134217730

const val SF_STATUS_REQ_HANDLED_NOTIFICATION: Int = 134217731

const val SF_STATUS_REQ_ERROR: Int = 134217732

const val SF_STATUS_REQ_READ_NEXT: Int = 134217733

