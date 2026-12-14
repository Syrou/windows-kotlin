@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.com.urlmon

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(73)

typealias AUTHENTICATEF = Int

const val AUTHENTICATEF_PROXY: Int = 1

const val AUTHENTICATEF_BASIC: Int = 2

const val AUTHENTICATEF_HTTP: Int = 4

const val MKSYS_URLMONIKER: UInt = 0x6u

const val URL_MK_LEGACY: UInt = 0x0u

const val URL_MK_UNIFORM: UInt = 0x1u

const val URL_MK_NO_CANONICALIZE: UInt = 0x2u

const val FIEF_FLAG_FORCE_JITUI: UInt = 0x1u

const val FIEF_FLAG_PEEK: UInt = 0x2u

const val FIEF_FLAG_SKIP_INSTALLED_VERSION_CHECK: UInt = 0x4u

const val FIEF_FLAG_RESERVED_0: UInt = 0x8u

const val FMFD_DEFAULT: UInt = 0x0u

const val FMFD_URLASFILENAME: UInt = 0x1u

const val FMFD_ENABLEMIMESNIFFING: UInt = 0x2u

const val FMFD_IGNOREMIMETEXTPLAIN: UInt = 0x4u

const val FMFD_SERVERMIME: UInt = 0x8u

const val FMFD_RESPECTTEXTPLAIN: UInt = 0x10u

const val FMFD_RETURNUPDATEDIMGMIMES: UInt = 0x20u

const val FMFD_RESERVED_1: UInt = 0x40u

const val FMFD_RESERVED_2: UInt = 0x80u

const val UAS_EXACTLEGACY: UInt = 0x1000u

const val URLMON_OPTION_USERAGENT: UInt = 0x10000001u

const val URLMON_OPTION_USERAGENT_REFRESH: UInt = 0x10000002u

const val URLMON_OPTION_URL_ENCODING: UInt = 0x10000004u

const val URLMON_OPTION_USE_BINDSTRINGCREDS: UInt = 0x10000008u

const val URLMON_OPTION_USE_BROWSERAPPSDOCUMENTS: UInt = 0x10000010u

const val CF_NULL: UInt = 0x0u

const val MK_S_ASYNCHRONOUS: Int = 262632

const val S_ASYNCHRONOUS: Int = 262632

const val E_PENDING: Int = -2147483638

const val INET_E_INVALID_URL: Int = -2146697214

const val INET_E_NO_SESSION: Int = -2146697213

const val INET_E_CANNOT_CONNECT: Int = -2146697212

const val INET_E_RESOURCE_NOT_FOUND: Int = -2146697211

const val INET_E_OBJECT_NOT_FOUND: Int = -2146697210

const val INET_E_DATA_NOT_AVAILABLE: Int = -2146697209

const val INET_E_DOWNLOAD_FAILURE: Int = -2146697208

const val INET_E_AUTHENTICATION_REQUIRED: Int = -2146697207

const val INET_E_NO_VALID_MEDIA: Int = -2146697206

const val INET_E_CONNECTION_TIMEOUT: Int = -2146697205

const val INET_E_INVALID_REQUEST: Int = -2146697204

const val INET_E_UNKNOWN_PROTOCOL: Int = -2146697203

const val INET_E_SECURITY_PROBLEM: Int = -2146697202

const val INET_E_CANNOT_LOAD_DATA: Int = -2146697201

const val INET_E_CANNOT_INSTANTIATE_OBJECT: Int = -2146697200

const val INET_E_INVALID_CERTIFICATE: Int = -2146697191

const val INET_E_REDIRECT_FAILED: Int = -2146697196

const val INET_E_REDIRECT_TO_DIR: Int = -2146697195

const val INET_E_CANNOT_LOCK_REQUEST: Int = -2146697194

const val INET_E_USE_EXTEND_BINDING: Int = -2146697193

const val INET_E_TERMINATED_BIND: Int = -2146697192

const val INET_E_RESERVED_1: Int = -2146697190

const val INET_E_BLOCKED_REDIRECT_XSECURITYID: Int = -2146697189

const val INET_E_DOMINJECTIONVALIDATION: Int = -2146697188

const val INET_E_VTAB_SWITCH_FORCE_ENGINE: Int = -2146697187

const val INET_E_HSTS_CERTIFICATE_ERROR: Int = -2146697186

const val INET_E_RESERVED_2: Int = -2146697185

const val INET_E_RESERVED_3: Int = -2146697184

const val INET_E_RESERVED_4: Int = -2146697183

const val INET_E_RESERVED_5: Int = -2146697182

const val INET_E_ERROR_FIRST: Int = -2146697214

const val INET_E_CODE_DOWNLOAD_DECLINED: Int = -2146696960

const val INET_E_RESULT_DISPATCHED: Int = -2146696704

const val INET_E_CANNOT_REPLACE_SFP_FILE: Int = -2146696448

const val INET_E_CODE_INSTALL_SUPPRESSED: Int = -2146696192

const val INET_E_CODE_INSTALL_BLOCKED_BY_HASH_POLICY: Int = -2146695936

const val INET_E_DOWNLOAD_BLOCKED_BY_INPRIVATE: Int = -2146695935

const val INET_E_CODE_INSTALL_BLOCKED_IMMERSIVE: Int = -2146695934

const val INET_E_FORBIDFRAMING: Int = -2146695933

const val INET_E_CODE_INSTALL_BLOCKED_ARM: Int = -2146695932

const val INET_E_BLOCKED_PLUGGABLE_PROTOCOL: Int = -2146695931

const val INET_E_BLOCKED_ENHANCEDPROTECTEDMODE: Int = -2146695930

const val INET_E_CODE_INSTALL_BLOCKED_BITNESS: Int = -2146695929

const val INET_E_DOWNLOAD_BLOCKED_BY_CSP: Int = -2146695928

const val INET_E_ERROR_LAST: Int = -2146695928

const val Uri_DISPLAY_NO_FRAGMENT: UInt = 0x1u

const val Uri_PUNYCODE_IDN_HOST: UInt = 0x2u

const val Uri_DISPLAY_IDN_HOST: UInt = 0x4u

const val Uri_DISPLAY_NO_PUNYCODE: UInt = 0x8u

const val Uri_ENCODING_USER_INFO_AND_PATH_IS_PERCENT_ENCODED_UTF8: UInt = 0x1u

const val Uri_ENCODING_USER_INFO_AND_PATH_IS_CP: UInt = 0x2u

const val Uri_ENCODING_HOST_IS_IDN: UInt = 0x4u

const val Uri_ENCODING_HOST_IS_PERCENT_ENCODED_UTF8: UInt = 0x8u

const val Uri_ENCODING_HOST_IS_PERCENT_ENCODED_CP: UInt = 0x10u

const val Uri_ENCODING_QUERY_AND_FRAGMENT_IS_PERCENT_ENCODED_UTF8: UInt = 0x20u

const val Uri_ENCODING_QUERY_AND_FRAGMENT_IS_CP: UInt = 0x40u

const val UriBuilder_USE_ORIGINAL_FLAGS: UInt = 0x1u

const val WININETINFO_OPTION_LOCK_HANDLE: UInt = 0xfffeu

const val URLOSTRM_USECACHEDCOPY_ONLY: UInt = 0x1u

const val URLOSTRM_USECACHEDCOPY: UInt = 0x2u

const val URLOSTRM_GETNEWESTVERSION: UInt = 0x3u

const val SET_FEATURE_ON_THREAD: UInt = 0x1u

const val SET_FEATURE_ON_PROCESS: UInt = 0x2u

const val SET_FEATURE_IN_REGISTRY: UInt = 0x4u

const val SET_FEATURE_ON_THREAD_LOCALMACHINE: UInt = 0x8u

const val SET_FEATURE_ON_THREAD_INTRANET: UInt = 0x10u

const val SET_FEATURE_ON_THREAD_TRUSTED: UInt = 0x20u

const val SET_FEATURE_ON_THREAD_INTERNET: UInt = 0x40u

const val SET_FEATURE_ON_THREAD_RESTRICTED: UInt = 0x80u

const val GET_FEATURE_FROM_THREAD: UInt = 0x1u

const val GET_FEATURE_FROM_PROCESS: UInt = 0x2u

const val GET_FEATURE_FROM_REGISTRY: UInt = 0x4u

const val GET_FEATURE_FROM_THREAD_LOCALMACHINE: UInt = 0x8u

const val GET_FEATURE_FROM_THREAD_INTRANET: UInt = 0x10u

const val GET_FEATURE_FROM_THREAD_TRUSTED: UInt = 0x20u

const val GET_FEATURE_FROM_THREAD_INTERNET: UInt = 0x40u

const val GET_FEATURE_FROM_THREAD_RESTRICTED: UInt = 0x80u

const val INET_E_USE_DEFAULT_PROTOCOLHANDLER: Int = -2146697199

const val INET_E_USE_DEFAULT_SETTING: Int = -2146697198

const val INET_E_DEFAULT_ACTION: Int = -2146697199

const val INET_E_QUERYOPTION_UNKNOWN: Int = -2146697197

const val INET_E_REDIRECTING: Int = -2146697196

const val PROTOCOLFLAG_NO_PICS_CHECK: UInt = 0x1u

const val MUTZ_NOSAVEDFILECHECK: UInt = 0x1u

const val MUTZ_ISFILE: UInt = 0x2u

const val MUTZ_ACCEPT_WILDCARD_SCHEME: UInt = 0x80u

const val MUTZ_ENFORCERESTRICTED: UInt = 0x100u

const val MUTZ_RESERVED: UInt = 0x200u

const val MUTZ_REQUIRESAVEDFILECHECK: UInt = 0x400u

const val MUTZ_DONT_UNESCAPE: UInt = 0x800u

const val MUTZ_DONT_USE_CACHE: UInt = 0x1000u

const val MUTZ_FORCE_INTRANET_FLAGS: UInt = 0x2000u

const val MUTZ_IGNORE_ZONE_MAPPINGS: UInt = 0x4000u

const val MAX_SIZE_SECURITY_ID: UInt = 0x200u

const val URLACTION_MIN: UInt = 0x1000u

const val URLACTION_DOWNLOAD_MIN: UInt = 0x1000u

const val URLACTION_DOWNLOAD_SIGNED_ACTIVEX: UInt = 0x1001u

const val URLACTION_DOWNLOAD_UNSIGNED_ACTIVEX: UInt = 0x1004u

const val URLACTION_DOWNLOAD_CURR_MAX: UInt = 0x1004u

const val URLACTION_DOWNLOAD_MAX: UInt = 0x11ffu

const val URLACTION_ACTIVEX_MIN: UInt = 0x1200u

const val URLACTION_ACTIVEX_RUN: UInt = 0x1200u

const val URLPOLICY_ACTIVEX_CHECK_LIST: UInt = 0x10000u

const val URLACTION_ACTIVEX_OVERRIDE_OBJECT_SAFETY: UInt = 0x1201u

const val URLACTION_ACTIVEX_OVERRIDE_DATA_SAFETY: UInt = 0x1202u

const val URLACTION_ACTIVEX_OVERRIDE_SCRIPT_SAFETY: UInt = 0x1203u

const val URLACTION_SCRIPT_OVERRIDE_SAFETY: UInt = 0x1401u

const val URLACTION_ACTIVEX_CONFIRM_NOOBJECTSAFETY: UInt = 0x1204u

const val URLACTION_ACTIVEX_TREATASUNTRUSTED: UInt = 0x1205u

const val URLACTION_ACTIVEX_NO_WEBOC_SCRIPT: UInt = 0x1206u

const val URLACTION_ACTIVEX_OVERRIDE_REPURPOSEDETECTION: UInt = 0x1207u

const val URLACTION_ACTIVEX_OVERRIDE_OPTIN: UInt = 0x1208u

const val URLACTION_ACTIVEX_SCRIPTLET_RUN: UInt = 0x1209u

const val URLACTION_ACTIVEX_DYNSRC_VIDEO_AND_ANIMATION: UInt = 0x120au

const val URLACTION_ACTIVEX_OVERRIDE_DOMAINLIST: UInt = 0x120bu

const val URLACTION_ACTIVEX_ALLOW_TDC: UInt = 0x120cu

const val URLACTION_ACTIVEX_CURR_MAX: UInt = 0x120cu

const val URLACTION_ACTIVEX_MAX: UInt = 0x13ffu

const val URLACTION_SCRIPT_MIN: UInt = 0x1400u

const val URLACTION_SCRIPT_RUN: UInt = 0x1400u

const val URLACTION_SCRIPT_JAVA_USE: UInt = 0x1402u

const val URLACTION_SCRIPT_SAFE_ACTIVEX: UInt = 0x1405u

const val URLACTION_CROSS_DOMAIN_DATA: UInt = 0x1406u

const val URLACTION_SCRIPT_PASTE: UInt = 0x1407u

const val URLACTION_ALLOW_XDOMAIN_SUBFRAME_RESIZE: UInt = 0x1408u

const val URLACTION_SCRIPT_XSSFILTER: UInt = 0x1409u

const val URLACTION_SCRIPT_NAVIGATE: UInt = 0x140au

const val URLACTION_PLUGGABLE_PROTOCOL_XHR: UInt = 0x140bu

const val URLACTION_ALLOW_VBSCRIPT_IE: UInt = 0x140cu

const val URLACTION_ALLOW_JSCRIPT_IE: UInt = 0x140du

const val URLACTION_SCRIPT_CURR_MAX: UInt = 0x140du

const val URLACTION_SCRIPT_MAX: UInt = 0x15ffu

const val URLACTION_HTML_MIN: UInt = 0x1600u

const val URLACTION_HTML_SUBMIT_FORMS: UInt = 0x1601u

const val URLACTION_HTML_SUBMIT_FORMS_FROM: UInt = 0x1602u

const val URLACTION_HTML_SUBMIT_FORMS_TO: UInt = 0x1603u

const val URLACTION_HTML_FONT_DOWNLOAD: UInt = 0x1604u

const val URLACTION_HTML_JAVA_RUN: UInt = 0x1605u

const val URLACTION_HTML_USERDATA_SAVE: UInt = 0x1606u

const val URLACTION_HTML_SUBFRAME_NAVIGATE: UInt = 0x1607u

const val URLACTION_HTML_META_REFRESH: UInt = 0x1608u

const val URLACTION_HTML_MIXED_CONTENT: UInt = 0x1609u

const val URLACTION_HTML_INCLUDE_FILE_PATH: UInt = 0x160au

const val URLACTION_HTML_ALLOW_INJECTED_DYNAMIC_HTML: UInt = 0x160bu

const val URLACTION_HTML_REQUIRE_UTF8_DOCUMENT_CODEPAGE: UInt = 0x160cu

const val URLACTION_HTML_ALLOW_CROSS_DOMAIN_CANVAS: UInt = 0x160du

const val URLACTION_HTML_ALLOW_WINDOW_CLOSE: UInt = 0x160eu

const val URLACTION_HTML_ALLOW_CROSS_DOMAIN_WEBWORKER: UInt = 0x160fu

const val URLACTION_HTML_ALLOW_CROSS_DOMAIN_TEXTTRACK: UInt = 0x1610u

const val URLACTION_HTML_ALLOW_INDEXEDDB: UInt = 0x1611u

const val URLACTION_HTML_MAX: UInt = 0x17ffu

const val URLACTION_SHELL_MIN: UInt = 0x1800u

const val URLACTION_SHELL_INSTALL_DTITEMS: UInt = 0x1800u

const val URLACTION_SHELL_MOVE_OR_COPY: UInt = 0x1802u

const val URLACTION_SHELL_FILE_DOWNLOAD: UInt = 0x1803u

const val URLACTION_SHELL_VERB: UInt = 0x1804u

const val URLACTION_SHELL_WEBVIEW_VERB: UInt = 0x1805u

const val URLACTION_SHELL_SHELLEXECUTE: UInt = 0x1806u

const val URLACTION_SHELL_EXECUTE_HIGHRISK: UInt = 0x1806u

const val URLACTION_SHELL_EXECUTE_MODRISK: UInt = 0x1807u

const val URLACTION_SHELL_EXECUTE_LOWRISK: UInt = 0x1808u

const val URLACTION_SHELL_POPUPMGR: UInt = 0x1809u

const val URLACTION_SHELL_RTF_OBJECTS_LOAD: UInt = 0x180au

const val URLACTION_SHELL_ENHANCED_DRAGDROP_SECURITY: UInt = 0x180bu

const val URLACTION_SHELL_EXTENSIONSECURITY: UInt = 0x180cu

const val URLACTION_SHELL_SECURE_DRAGSOURCE: UInt = 0x180du

const val URLACTION_SHELL_REMOTEQUERY: UInt = 0x180eu

const val URLACTION_SHELL_PREVIEW: UInt = 0x180fu

const val URLACTION_SHELL_SHARE: UInt = 0x1810u

const val URLACTION_SHELL_ALLOW_CROSS_SITE_SHARE: UInt = 0x1811u

const val URLACTION_SHELL_TOCTOU_RISK: UInt = 0x1812u

const val URLACTION_SHELL_CURR_MAX: UInt = 0x1812u

const val URLACTION_SHELL_MAX: UInt = 0x19ffu

const val URLACTION_NETWORK_MIN: UInt = 0x1a00u

const val URLACTION_CREDENTIALS_USE: UInt = 0x1a00u

const val URLPOLICY_CREDENTIALS_SILENT_LOGON_OK: UInt = 0x0u

const val URLPOLICY_CREDENTIALS_MUST_PROMPT_USER: UInt = 0x10000u

const val URLPOLICY_CREDENTIALS_CONDITIONAL_PROMPT: UInt = 0x20000u

const val URLPOLICY_CREDENTIALS_ANONYMOUS_ONLY: UInt = 0x30000u

const val URLACTION_AUTHENTICATE_CLIENT: UInt = 0x1a01u

const val URLPOLICY_AUTHENTICATE_CLEARTEXT_OK: UInt = 0x0u

const val URLPOLICY_AUTHENTICATE_CHALLENGE_RESPONSE: UInt = 0x10000u

const val URLPOLICY_AUTHENTICATE_MUTUAL_ONLY: UInt = 0x30000u

const val URLACTION_COOKIES: UInt = 0x1a02u

const val URLACTION_COOKIES_SESSION: UInt = 0x1a03u

const val URLACTION_CLIENT_CERT_PROMPT: UInt = 0x1a04u

const val URLACTION_COOKIES_THIRD_PARTY: UInt = 0x1a05u

const val URLACTION_COOKIES_SESSION_THIRD_PARTY: UInt = 0x1a06u

const val URLACTION_COOKIES_ENABLED: UInt = 0x1a10u

const val URLACTION_NETWORK_CURR_MAX: UInt = 0x1a10u

const val URLACTION_NETWORK_MAX: UInt = 0x1bffu

const val URLACTION_JAVA_MIN: UInt = 0x1c00u

const val URLACTION_JAVA_PERMISSIONS: UInt = 0x1c00u

const val URLPOLICY_JAVA_PROHIBIT: UInt = 0x0u

const val URLPOLICY_JAVA_HIGH: UInt = 0x10000u

const val URLPOLICY_JAVA_MEDIUM: UInt = 0x20000u

const val URLPOLICY_JAVA_LOW: UInt = 0x30000u

const val URLPOLICY_JAVA_CUSTOM: UInt = 0x800000u

const val URLACTION_JAVA_CURR_MAX: UInt = 0x1c00u

const val URLACTION_JAVA_MAX: UInt = 0x1cffu

const val URLACTION_INFODELIVERY_MIN: UInt = 0x1d00u

const val URLACTION_INFODELIVERY_NO_ADDING_CHANNELS: UInt = 0x1d00u

const val URLACTION_INFODELIVERY_NO_EDITING_CHANNELS: UInt = 0x1d01u

const val URLACTION_INFODELIVERY_NO_REMOVING_CHANNELS: UInt = 0x1d02u

const val URLACTION_INFODELIVERY_NO_ADDING_SUBSCRIPTIONS: UInt = 0x1d03u

const val URLACTION_INFODELIVERY_NO_EDITING_SUBSCRIPTIONS: UInt = 0x1d04u

const val URLACTION_INFODELIVERY_NO_REMOVING_SUBSCRIPTIONS: UInt = 0x1d05u

const val URLACTION_INFODELIVERY_NO_CHANNEL_LOGGING: UInt = 0x1d06u

const val URLACTION_INFODELIVERY_CURR_MAX: UInt = 0x1d06u

const val URLACTION_INFODELIVERY_MAX: UInt = 0x1dffu

const val URLACTION_CHANNEL_SOFTDIST_MIN: UInt = 0x1e00u

const val URLACTION_CHANNEL_SOFTDIST_PERMISSIONS: UInt = 0x1e05u

const val URLPOLICY_CHANNEL_SOFTDIST_PROHIBIT: UInt = 0x10000u

const val URLPOLICY_CHANNEL_SOFTDIST_PRECACHE: UInt = 0x20000u

const val URLPOLICY_CHANNEL_SOFTDIST_AUTOINSTALL: UInt = 0x30000u

const val URLACTION_CHANNEL_SOFTDIST_MAX: UInt = 0x1effu

const val URLACTION_DOTNET_USERCONTROLS: UInt = 0x2005u

const val URLACTION_BEHAVIOR_MIN: UInt = 0x2000u

const val URLACTION_BEHAVIOR_RUN: UInt = 0x2000u

const val URLPOLICY_BEHAVIOR_CHECK_LIST: UInt = 0x10000u

const val URLACTION_FEATURE_MIN: UInt = 0x2100u

const val URLACTION_FEATURE_MIME_SNIFFING: UInt = 0x2100u

const val URLACTION_FEATURE_ZONE_ELEVATION: UInt = 0x2101u

const val URLACTION_FEATURE_WINDOW_RESTRICTIONS: UInt = 0x2102u

const val URLACTION_FEATURE_SCRIPT_STATUS_BAR: UInt = 0x2103u

const val URLACTION_FEATURE_FORCE_ADDR_AND_STATUS: UInt = 0x2104u

const val URLACTION_FEATURE_BLOCK_INPUT_PROMPTS: UInt = 0x2105u

const val URLACTION_FEATURE_DATA_BINDING: UInt = 0x2106u

const val URLACTION_FEATURE_CROSSDOMAIN_FOCUS_CHANGE: UInt = 0x2107u

const val URLACTION_AUTOMATIC_DOWNLOAD_UI_MIN: UInt = 0x2200u

const val URLACTION_AUTOMATIC_DOWNLOAD_UI: UInt = 0x2200u

const val URLACTION_AUTOMATIC_ACTIVEX_UI: UInt = 0x2201u

const val URLACTION_ALLOW_RESTRICTEDPROTOCOLS: UInt = 0x2300u

const val URLACTION_ALLOW_APEVALUATION: UInt = 0x2301u

const val URLACTION_ALLOW_XHR_EVALUATION: UInt = 0x2302u

const val URLACTION_WINDOWS_BROWSER_APPLICATIONS: UInt = 0x2400u

const val URLACTION_XPS_DOCUMENTS: UInt = 0x2401u

const val URLACTION_LOOSE_XAML: UInt = 0x2402u

const val URLACTION_LOWRIGHTS: UInt = 0x2500u

const val URLACTION_WINFX_SETUP: UInt = 0x2600u

const val URLACTION_INPRIVATE_BLOCKING: UInt = 0x2700u

const val URLACTION_ALLOW_AUDIO_VIDEO: UInt = 0x2701u

const val URLACTION_ALLOW_ACTIVEX_FILTERING: UInt = 0x2702u

const val URLACTION_ALLOW_STRUCTURED_STORAGE_SNIFFING: UInt = 0x2703u

const val URLACTION_ALLOW_AUDIO_VIDEO_PLUGINS: UInt = 0x2704u

const val URLACTION_ALLOW_ZONE_ELEVATION_VIA_OPT_OUT: UInt = 0x2705u

const val URLACTION_ALLOW_ZONE_ELEVATION_OPT_OUT_ADDITION: UInt = 0x2706u

const val URLACTION_ALLOW_CROSSDOMAIN_DROP_WITHIN_WINDOW: UInt = 0x2708u

const val URLACTION_ALLOW_CROSSDOMAIN_DROP_ACROSS_WINDOWS: UInt = 0x2709u

const val URLACTION_ALLOW_CROSSDOMAIN_APPCACHE_MANIFEST: UInt = 0x270au

const val URLACTION_ALLOW_RENDER_LEGACY_DXTFILTERS: UInt = 0x270bu

const val URLACTION_ALLOW_ANTIMALWARE_SCANNING_OF_ACTIVEX: UInt = 0x270cu

const val URLACTION_ALLOW_CSS_EXPRESSIONS: UInt = 0x270du

const val URLPOLICY_ALLOW: UInt = 0x0u

const val URLPOLICY_QUERY: UInt = 0x1u

const val URLPOLICY_DISALLOW: UInt = 0x3u

const val URLPOLICY_NOTIFY_ON_ALLOW: UInt = 0x10u

const val URLPOLICY_NOTIFY_ON_DISALLOW: UInt = 0x20u

const val URLPOLICY_LOG_ON_ALLOW: UInt = 0x40u

const val URLPOLICY_LOG_ON_DISALLOW: UInt = 0x80u

const val URLPOLICY_MASK_PERMISSIONS: UInt = 0xfu

const val URLPOLICY_DONTCHECKDLGBOX: UInt = 0x100u

const val URLZONE_ESC_FLAG: UInt = 0x100u

const val SECURITY_IE_STATE_GREEN: UInt = 0x0u

const val SECURITY_IE_STATE_RED: UInt = 0x1u

const val SOFTDIST_FLAG_USAGE_EMAIL: UInt = 0x1u

const val SOFTDIST_FLAG_USAGE_PRECACHE: UInt = 0x2u

const val SOFTDIST_FLAG_USAGE_AUTOINSTALL: UInt = 0x4u

const val SOFTDIST_FLAG_DELETE_SUBSCRIPTION: UInt = 0x8u

const val SOFTDIST_ADSTATE_NONE: UInt = 0x0u

const val SOFTDIST_ADSTATE_AVAILABLE: UInt = 0x1u

const val SOFTDIST_ADSTATE_DOWNLOADED: UInt = 0x2u

const val SOFTDIST_ADSTATE_INSTALLED: UInt = 0x3u

const val CONFIRMSAFETYACTION_LOADOBJECT: UInt = 0x1u

fun CreateURLMoniker(pMkCtx: CPointer<*>?, szURL: CPointer<*>?, ppmk: CPointer<*>?): Int = proc(procs, 0, "urlmon.dll", "CreateURLMoniker").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pMkCtx), address(szURL), address(ppmk))

fun CreateURLMoniker(pMkCtx: CValuesRef<*>?, szURL: CValuesRef<*>?, ppmk: CValuesRef<*>?): Int = memScoped { CreateURLMoniker(pMkCtx?.getPointer(this), szURL?.getPointer(this), ppmk?.getPointer(this)) }

fun CreateURLMonikerEx(pMkCtx: CPointer<*>?, szURL: CPointer<*>?, ppmk: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 1, "urlmon.dll", "CreateURLMonikerEx").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(pMkCtx), address(szURL), address(ppmk), dwFlags.toInt())

fun CreateURLMonikerEx(pMkCtx: CValuesRef<*>?, szURL: CValuesRef<*>?, ppmk: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { CreateURLMonikerEx(pMkCtx?.getPointer(this), szURL?.getPointer(this), ppmk?.getPointer(this), dwFlags) }

fun GetClassURL(szURL: CPointer<*>?, pClsID: CPointer<*>?): Int = proc(procs, 2, "urlmon.dll", "GetClassURL").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(szURL), address(pClsID))

fun GetClassURL(szURL: CValuesRef<*>?, pClsID: CValuesRef<*>?): Int = memScoped { GetClassURL(szURL?.getPointer(this), pClsID?.getPointer(this)) }

fun CreateAsyncBindCtx(reserved: UInt, pBSCb: CPointer<*>?, pEFetc: CPointer<*>?, ppBC: CPointer<*>?): Int = proc(procs, 3, "urlmon.dll", "CreateAsyncBindCtx").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(reserved.toInt(), address(pBSCb), address(pEFetc), address(ppBC))

fun CreateAsyncBindCtx(reserved: UInt, pBSCb: CValuesRef<*>?, pEFetc: CValuesRef<*>?, ppBC: CValuesRef<*>?): Int = memScoped { CreateAsyncBindCtx(reserved, pBSCb?.getPointer(this), pEFetc?.getPointer(this), ppBC?.getPointer(this)) }

fun CreateURLMonikerEx2(pMkCtx: CPointer<*>?, pUri: CPointer<*>?, ppmk: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 4, "urlmon.dll", "CreateURLMonikerEx2").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(pMkCtx), address(pUri), address(ppmk), dwFlags.toInt())

fun CreateURLMonikerEx2(pMkCtx: CValuesRef<*>?, pUri: CValuesRef<*>?, ppmk: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { CreateURLMonikerEx2(pMkCtx?.getPointer(this), pUri?.getPointer(this), ppmk?.getPointer(this), dwFlags) }

fun CreateAsyncBindCtxEx(pbc: CPointer<*>?, dwOptions: UInt, pBSCb: CPointer<*>?, pEnum: CPointer<*>?, ppBC: CPointer<*>?, reserved: UInt): Int = proc(procs, 5, "urlmon.dll", "CreateAsyncBindCtxEx").toCPointer<CFunction<(Long, Int, Long, Long, Long, Int) -> Int>>()!!(address(pbc), dwOptions.toInt(), address(pBSCb), address(pEnum), address(ppBC), reserved.toInt())

fun CreateAsyncBindCtxEx(pbc: CValuesRef<*>?, dwOptions: UInt, pBSCb: CValuesRef<*>?, pEnum: CValuesRef<*>?, ppBC: CValuesRef<*>?, reserved: UInt): Int = memScoped { CreateAsyncBindCtxEx(pbc?.getPointer(this), dwOptions, pBSCb?.getPointer(this), pEnum?.getPointer(this), ppBC?.getPointer(this), reserved) }

fun MkParseDisplayNameEx(pbc: CPointer<*>?, szDisplayName: CPointer<*>?, pchEaten: CPointer<*>?, ppmk: CPointer<*>?): Int = proc(procs, 6, "urlmon.dll", "MkParseDisplayNameEx").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pbc), address(szDisplayName), address(pchEaten), address(ppmk))

fun MkParseDisplayNameEx(pbc: CValuesRef<*>?, szDisplayName: CValuesRef<*>?, pchEaten: CValuesRef<*>?, ppmk: CValuesRef<*>?): Int = memScoped { MkParseDisplayNameEx(pbc?.getPointer(this), szDisplayName?.getPointer(this), pchEaten?.getPointer(this), ppmk?.getPointer(this)) }

fun RegisterBindStatusCallback(pBC: CPointer<*>?, pBSCb: CPointer<*>?, ppBSCBPrev: CPointer<*>?, dwReserved: UInt): Int = proc(procs, 7, "urlmon.dll", "RegisterBindStatusCallback").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(pBC), address(pBSCb), address(ppBSCBPrev), dwReserved.toInt())

fun RegisterBindStatusCallback(pBC: CValuesRef<*>?, pBSCb: CValuesRef<*>?, ppBSCBPrev: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { RegisterBindStatusCallback(pBC?.getPointer(this), pBSCb?.getPointer(this), ppBSCBPrev?.getPointer(this), dwReserved) }

fun RevokeBindStatusCallback(pBC: CPointer<*>?, pBSCb: CPointer<*>?): Int = proc(procs, 8, "urlmon.dll", "RevokeBindStatusCallback").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pBC), address(pBSCb))

fun RevokeBindStatusCallback(pBC: CValuesRef<*>?, pBSCb: CValuesRef<*>?): Int = memScoped { RevokeBindStatusCallback(pBC?.getPointer(this), pBSCb?.getPointer(this)) }

fun GetClassFileOrMime(pBC: CPointer<*>?, szFilename: CPointer<*>?, pBuffer: CPointer<*>?, cbSize: UInt, szMime: CPointer<*>?, dwReserved: UInt, pclsid: CPointer<*>?): Int = proc(procs, 9, "urlmon.dll", "GetClassFileOrMime").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(pBC), address(szFilename), address(pBuffer), cbSize.toInt(), address(szMime), dwReserved.toInt(), address(pclsid))

fun GetClassFileOrMime(pBC: CValuesRef<*>?, szFilename: CValuesRef<*>?, pBuffer: CValuesRef<*>?, cbSize: UInt, szMime: CValuesRef<*>?, dwReserved: UInt, pclsid: CValuesRef<*>?): Int = memScoped { GetClassFileOrMime(pBC?.getPointer(this), szFilename?.getPointer(this), pBuffer?.getPointer(this), cbSize, szMime?.getPointer(this), dwReserved, pclsid?.getPointer(this)) }

fun IsValidURL(pBC: CPointer<*>?, szURL: CPointer<*>?, dwReserved: UInt): Int = proc(procs, 10, "urlmon.dll", "IsValidURL").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pBC), address(szURL), dwReserved.toInt())

fun IsValidURL(pBC: CValuesRef<*>?, szURL: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { IsValidURL(pBC?.getPointer(this), szURL?.getPointer(this), dwReserved) }

fun CoGetClassObjectFromURL(rCLASSID: CPointer<*>?, szCODE: CPointer<*>?, dwFileVersionMS: UInt, dwFileVersionLS: UInt, szTYPE: CPointer<*>?, pBindCtx: CPointer<*>?, dwClsContext: UInt, pvReserved: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 11, "urlmon.dll", "CoGetClassObjectFromURL").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(rCLASSID), address(szCODE), dwFileVersionMS.toInt(), dwFileVersionLS.toInt(), address(szTYPE), address(pBindCtx), dwClsContext.toInt(), address(pvReserved), address(riid), address(ppv))

fun CoGetClassObjectFromURL(rCLASSID: CValuesRef<*>?, szCODE: CValuesRef<*>?, dwFileVersionMS: UInt, dwFileVersionLS: UInt, szTYPE: CValuesRef<*>?, pBindCtx: CValuesRef<*>?, dwClsContext: UInt, pvReserved: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CoGetClassObjectFromURL(rCLASSID?.getPointer(this), szCODE?.getPointer(this), dwFileVersionMS, dwFileVersionLS, szTYPE?.getPointer(this), pBindCtx?.getPointer(this), dwClsContext, pvReserved?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

fun IEInstallScope(pdwScope: CPointer<*>?): Int = proc(procs, 12, "urlmon.dll", "IEInstallScope").toCPointer<CFunction<(Long) -> Int>>()!!(address(pdwScope))

fun IEInstallScope(pdwScope: CValuesRef<*>?): Int = memScoped { IEInstallScope(pdwScope?.getPointer(this)) }

fun FaultInIEFeature(hWnd: CPointer<*>?, pClassSpec: CPointer<*>?, pQuery: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 13, "urlmon.dll", "FaultInIEFeature").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hWnd), address(pClassSpec), address(pQuery), dwFlags.toInt())

fun FaultInIEFeature(hWnd: CValuesRef<*>?, pClassSpec: CValuesRef<*>?, pQuery: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { FaultInIEFeature(hWnd?.getPointer(this), pClassSpec?.getPointer(this), pQuery?.getPointer(this), dwFlags) }

fun GetComponentIDFromCLSSPEC(pClassspec: CPointer<*>?, ppszComponentID: CPointer<*>?): Int = proc(procs, 14, "urlmon.dll", "GetComponentIDFromCLSSPEC").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pClassspec), address(ppszComponentID))

fun GetComponentIDFromCLSSPEC(pClassspec: CValuesRef<*>?, ppszComponentID: CValuesRef<*>?): Int = memScoped { GetComponentIDFromCLSSPEC(pClassspec?.getPointer(this), ppszComponentID?.getPointer(this)) }

fun IsAsyncMoniker(pmk: CPointer<*>?): Int = proc(procs, 15, "urlmon.dll", "IsAsyncMoniker").toCPointer<CFunction<(Long) -> Int>>()!!(address(pmk))

fun IsAsyncMoniker(pmk: CValuesRef<*>?): Int = memScoped { IsAsyncMoniker(pmk?.getPointer(this)) }

fun RegisterMediaTypes(ctypes: UInt, rgszTypes: CPointer<*>?, rgcfTypes: CPointer<*>?): Int = proc(procs, 16, "urlmon.dll", "RegisterMediaTypes").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(ctypes.toInt(), address(rgszTypes), address(rgcfTypes))

fun RegisterMediaTypes(ctypes: UInt, rgszTypes: CValuesRef<*>?, rgcfTypes: CValuesRef<*>?): Int = memScoped { RegisterMediaTypes(ctypes, rgszTypes?.getPointer(this), rgcfTypes?.getPointer(this)) }

fun FindMediaType(rgszTypes: CPointer<*>?, rgcfTypes: CPointer<*>?): Int = proc(procs, 17, "urlmon.dll", "FindMediaType").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(rgszTypes), address(rgcfTypes))

fun FindMediaType(rgszTypes: CValuesRef<*>?, rgcfTypes: CValuesRef<*>?): Int = memScoped { FindMediaType(rgszTypes?.getPointer(this), rgcfTypes?.getPointer(this)) }

fun CreateFormatEnumerator(cfmtetc: UInt, rgfmtetc: CPointer<*>?, ppenumfmtetc: CPointer<*>?): Int = proc(procs, 18, "urlmon.dll", "CreateFormatEnumerator").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(cfmtetc.toInt(), address(rgfmtetc), address(ppenumfmtetc))

fun CreateFormatEnumerator(cfmtetc: UInt, rgfmtetc: CValuesRef<*>?, ppenumfmtetc: CValuesRef<*>?): Int = memScoped { CreateFormatEnumerator(cfmtetc, rgfmtetc?.getPointer(this), ppenumfmtetc?.getPointer(this)) }

fun RegisterFormatEnumerator(pBC: CPointer<*>?, pEFetc: CPointer<*>?, reserved: UInt): Int = proc(procs, 19, "urlmon.dll", "RegisterFormatEnumerator").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pBC), address(pEFetc), reserved.toInt())

fun RegisterFormatEnumerator(pBC: CValuesRef<*>?, pEFetc: CValuesRef<*>?, reserved: UInt): Int = memScoped { RegisterFormatEnumerator(pBC?.getPointer(this), pEFetc?.getPointer(this), reserved) }

fun RevokeFormatEnumerator(pBC: CPointer<*>?, pEFetc: CPointer<*>?): Int = proc(procs, 20, "urlmon.dll", "RevokeFormatEnumerator").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pBC), address(pEFetc))

fun RevokeFormatEnumerator(pBC: CValuesRef<*>?, pEFetc: CValuesRef<*>?): Int = memScoped { RevokeFormatEnumerator(pBC?.getPointer(this), pEFetc?.getPointer(this)) }

fun RegisterMediaTypeClass(pBC: CPointer<*>?, ctypes: UInt, rgszTypes: CPointer<*>?, rgclsID: CPointer<*>?, reserved: UInt): Int = proc(procs, 21, "urlmon.dll", "RegisterMediaTypeClass").toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(pBC), ctypes.toInt(), address(rgszTypes), address(rgclsID), reserved.toInt())

fun RegisterMediaTypeClass(pBC: CValuesRef<*>?, ctypes: UInt, rgszTypes: CValuesRef<*>?, rgclsID: CValuesRef<*>?, reserved: UInt): Int = memScoped { RegisterMediaTypeClass(pBC?.getPointer(this), ctypes, rgszTypes?.getPointer(this), rgclsID?.getPointer(this), reserved) }

fun FindMediaTypeClass(pBC: CPointer<*>?, szType: CPointer<*>?, pclsID: CPointer<*>?, reserved: UInt): Int = proc(procs, 22, "urlmon.dll", "FindMediaTypeClass").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(pBC), address(szType), address(pclsID), reserved.toInt())

fun FindMediaTypeClass(pBC: CValuesRef<*>?, szType: CValuesRef<*>?, pclsID: CValuesRef<*>?, reserved: UInt): Int = memScoped { FindMediaTypeClass(pBC?.getPointer(this), szType?.getPointer(this), pclsID?.getPointer(this), reserved) }

fun UrlMkSetSessionOption(dwOption: UInt, pBuffer: CPointer<*>?, dwBufferLength: UInt, dwReserved: UInt): Int = proc(procs, 23, "urlmon.dll", "UrlMkSetSessionOption").toCPointer<CFunction<(Int, Long, Int, Int) -> Int>>()!!(dwOption.toInt(), address(pBuffer), dwBufferLength.toInt(), dwReserved.toInt())

fun UrlMkSetSessionOption(dwOption: UInt, pBuffer: CValuesRef<*>?, dwBufferLength: UInt, dwReserved: UInt): Int = memScoped { UrlMkSetSessionOption(dwOption, pBuffer?.getPointer(this), dwBufferLength, dwReserved) }

fun UrlMkGetSessionOption(dwOption: UInt, pBuffer: CPointer<*>?, dwBufferLength: UInt, pdwBufferLengthOut: CPointer<*>?, dwReserved: UInt): Int = proc(procs, 24, "urlmon.dll", "UrlMkGetSessionOption").toCPointer<CFunction<(Int, Long, Int, Long, Int) -> Int>>()!!(dwOption.toInt(), address(pBuffer), dwBufferLength.toInt(), address(pdwBufferLengthOut), dwReserved.toInt())

fun UrlMkGetSessionOption(dwOption: UInt, pBuffer: CValuesRef<*>?, dwBufferLength: UInt, pdwBufferLengthOut: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { UrlMkGetSessionOption(dwOption, pBuffer?.getPointer(this), dwBufferLength, pdwBufferLengthOut?.getPointer(this), dwReserved) }

fun FindMimeFromData(pBC: CPointer<*>?, pwzUrl: CPointer<*>?, pBuffer: CPointer<*>?, cbSize: UInt, pwzMimeProposed: CPointer<*>?, dwMimeFlags: UInt, ppwzMimeOut: CPointer<*>?, dwReserved: UInt): Int = proc(procs, 25, "urlmon.dll", "FindMimeFromData").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(pBC), address(pwzUrl), address(pBuffer), cbSize.toInt(), address(pwzMimeProposed), dwMimeFlags.toInt(), address(ppwzMimeOut), dwReserved.toInt())

fun FindMimeFromData(pBC: CValuesRef<*>?, pwzUrl: CValuesRef<*>?, pBuffer: CValuesRef<*>?, cbSize: UInt, pwzMimeProposed: CValuesRef<*>?, dwMimeFlags: UInt, ppwzMimeOut: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { FindMimeFromData(pBC?.getPointer(this), pwzUrl?.getPointer(this), pBuffer?.getPointer(this), cbSize, pwzMimeProposed?.getPointer(this), dwMimeFlags, ppwzMimeOut?.getPointer(this), dwReserved) }

fun ObtainUserAgentString(dwOption: UInt, pszUAOut: CPointer<*>?, cbSize: CPointer<*>?): Int = proc(procs, 26, "urlmon.dll", "ObtainUserAgentString").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(dwOption.toInt(), address(pszUAOut), address(cbSize))

fun ObtainUserAgentString(dwOption: UInt, pszUAOut: CValuesRef<*>?, cbSize: CValuesRef<*>?): Int = memScoped { ObtainUserAgentString(dwOption, pszUAOut?.getPointer(this), cbSize?.getPointer(this)) }

fun CompareSecurityIds(pbSecurityId1: CPointer<*>?, dwLen1: UInt, pbSecurityId2: CPointer<*>?, dwLen2: UInt, dwReserved: UInt): Int = proc(procs, 27, "urlmon.dll", "CompareSecurityIds").toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Int>>()!!(address(pbSecurityId1), dwLen1.toInt(), address(pbSecurityId2), dwLen2.toInt(), dwReserved.toInt())

fun CompareSecurityIds(pbSecurityId1: CValuesRef<*>?, dwLen1: UInt, pbSecurityId2: CValuesRef<*>?, dwLen2: UInt, dwReserved: UInt): Int = memScoped { CompareSecurityIds(pbSecurityId1?.getPointer(this), dwLen1, pbSecurityId2?.getPointer(this), dwLen2, dwReserved) }

fun CompatFlagsFromClsid(pclsid: CPointer<*>?, pdwCompatFlags: CPointer<*>?, pdwMiscStatusFlags: CPointer<*>?): Int = proc(procs, 28, "urlmon.dll", "CompatFlagsFromClsid").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pclsid), address(pdwCompatFlags), address(pdwMiscStatusFlags))

fun CompatFlagsFromClsid(pclsid: CValuesRef<*>?, pdwCompatFlags: CValuesRef<*>?, pdwMiscStatusFlags: CValuesRef<*>?): Int = memScoped { CompatFlagsFromClsid(pclsid?.getPointer(this), pdwCompatFlags?.getPointer(this), pdwMiscStatusFlags?.getPointer(this)) }

fun SetAccessForIEAppContainer(hObject: CPointer<*>?, ieObjectType: Int, dwAccessMask: UInt): Int = proc(procs, 29, "urlmon.dll", "SetAccessForIEAppContainer").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hObject), ieObjectType, dwAccessMask.toInt())

fun SetAccessForIEAppContainer(hObject: CValuesRef<*>?, ieObjectType: Int, dwAccessMask: UInt): Int = memScoped { SetAccessForIEAppContainer(hObject?.getPointer(this), ieObjectType, dwAccessMask) }

fun HlinkSimpleNavigateToString(szTarget: CPointer<*>?, szLocation: CPointer<*>?, szTargetFrameName: CPointer<*>?, pUnk: CPointer<*>?, pbc: CPointer<*>?, param5: CPointer<*>?, grfHLNF: UInt, dwReserved: UInt): Int = proc(procs, 30, "urlmon.dll", "HlinkSimpleNavigateToString").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(szTarget), address(szLocation), address(szTargetFrameName), address(pUnk), address(pbc), address(param5), grfHLNF.toInt(), dwReserved.toInt())

fun HlinkSimpleNavigateToString(szTarget: CValuesRef<*>?, szLocation: CValuesRef<*>?, szTargetFrameName: CValuesRef<*>?, pUnk: CValuesRef<*>?, pbc: CValuesRef<*>?, param5: CValuesRef<*>?, grfHLNF: UInt, dwReserved: UInt): Int = memScoped { HlinkSimpleNavigateToString(szTarget?.getPointer(this), szLocation?.getPointer(this), szTargetFrameName?.getPointer(this), pUnk?.getPointer(this), pbc?.getPointer(this), param5?.getPointer(this), grfHLNF, dwReserved) }

fun HlinkSimpleNavigateToMoniker(pmkTarget: CPointer<*>?, szLocation: CPointer<*>?, szTargetFrameName: CPointer<*>?, pUnk: CPointer<*>?, pbc: CPointer<*>?, param5: CPointer<*>?, grfHLNF: UInt, dwReserved: UInt): Int = proc(procs, 31, "urlmon.dll", "HlinkSimpleNavigateToMoniker").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(pmkTarget), address(szLocation), address(szTargetFrameName), address(pUnk), address(pbc), address(param5), grfHLNF.toInt(), dwReserved.toInt())

fun HlinkSimpleNavigateToMoniker(pmkTarget: CValuesRef<*>?, szLocation: CValuesRef<*>?, szTargetFrameName: CValuesRef<*>?, pUnk: CValuesRef<*>?, pbc: CValuesRef<*>?, param5: CValuesRef<*>?, grfHLNF: UInt, dwReserved: UInt): Int = memScoped { HlinkSimpleNavigateToMoniker(pmkTarget?.getPointer(this), szLocation?.getPointer(this), szTargetFrameName?.getPointer(this), pUnk?.getPointer(this), pbc?.getPointer(this), param5?.getPointer(this), grfHLNF, dwReserved) }

fun URLOpenStreamA(param0: CPointer<*>?, param1: CPointer<*>?, param2: UInt, param3: CPointer<*>?): Int = proc(procs, 32, "urlmon.dll", "URLOpenStreamA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(param0), address(param1), param2.toInt(), address(param3))

fun URLOpenStreamA(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: UInt, param3: CValuesRef<*>?): Int = memScoped { URLOpenStreamA(param0?.getPointer(this), param1?.getPointer(this), param2, param3?.getPointer(this)) }

fun URLOpenStreamW(param0: CPointer<*>?, param1: CPointer<*>?, param2: UInt, param3: CPointer<*>?): Int = proc(procs, 33, "urlmon.dll", "URLOpenStreamW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(param0), address(param1), param2.toInt(), address(param3))

fun URLOpenStreamW(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: UInt, param3: CValuesRef<*>?): Int = memScoped { URLOpenStreamW(param0?.getPointer(this), param1?.getPointer(this), param2, param3?.getPointer(this)) }

fun URLOpenPullStreamA(param0: CPointer<*>?, param1: CPointer<*>?, param2: UInt, param3: CPointer<*>?): Int = proc(procs, 34, "urlmon.dll", "URLOpenPullStreamA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(param0), address(param1), param2.toInt(), address(param3))

fun URLOpenPullStreamA(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: UInt, param3: CValuesRef<*>?): Int = memScoped { URLOpenPullStreamA(param0?.getPointer(this), param1?.getPointer(this), param2, param3?.getPointer(this)) }

fun URLOpenPullStreamW(param0: CPointer<*>?, param1: CPointer<*>?, param2: UInt, param3: CPointer<*>?): Int = proc(procs, 35, "urlmon.dll", "URLOpenPullStreamW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(param0), address(param1), param2.toInt(), address(param3))

fun URLOpenPullStreamW(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: UInt, param3: CValuesRef<*>?): Int = memScoped { URLOpenPullStreamW(param0?.getPointer(this), param1?.getPointer(this), param2, param3?.getPointer(this)) }

fun URLDownloadToFileA(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?, param3: UInt, param4: CPointer<*>?): Int = proc(procs, 36, "urlmon.dll", "URLDownloadToFileA").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(param0), address(param1), address(param2), param3.toInt(), address(param4))

fun URLDownloadToFileA(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?, param3: UInt, param4: CValuesRef<*>?): Int = memScoped { URLDownloadToFileA(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this), param3, param4?.getPointer(this)) }

fun URLDownloadToFileW(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?, param3: UInt, param4: CPointer<*>?): Int = proc(procs, 37, "urlmon.dll", "URLDownloadToFileW").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(param0), address(param1), address(param2), param3.toInt(), address(param4))

fun URLDownloadToFileW(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?, param3: UInt, param4: CValuesRef<*>?): Int = memScoped { URLDownloadToFileW(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this), param3, param4?.getPointer(this)) }

fun URLDownloadToCacheFileA(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?, cchFileName: UInt, param4: UInt, param5: CPointer<*>?): Int = proc(procs, 38, "urlmon.dll", "URLDownloadToCacheFileA").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(param0), address(param1), address(param2), cchFileName.toInt(), param4.toInt(), address(param5))

fun URLDownloadToCacheFileA(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?, cchFileName: UInt, param4: UInt, param5: CValuesRef<*>?): Int = memScoped { URLDownloadToCacheFileA(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this), cchFileName, param4, param5?.getPointer(this)) }

fun URLDownloadToCacheFileW(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?, cchFileName: UInt, param4: UInt, param5: CPointer<*>?): Int = proc(procs, 39, "urlmon.dll", "URLDownloadToCacheFileW").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(param0), address(param1), address(param2), cchFileName.toInt(), param4.toInt(), address(param5))

fun URLDownloadToCacheFileW(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?, cchFileName: UInt, param4: UInt, param5: CValuesRef<*>?): Int = memScoped { URLDownloadToCacheFileW(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this), cchFileName, param4, param5?.getPointer(this)) }

fun URLOpenBlockingStreamA(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?, param3: UInt, param4: CPointer<*>?): Int = proc(procs, 40, "urlmon.dll", "URLOpenBlockingStreamA").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(param0), address(param1), address(param2), param3.toInt(), address(param4))

fun URLOpenBlockingStreamA(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?, param3: UInt, param4: CValuesRef<*>?): Int = memScoped { URLOpenBlockingStreamA(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this), param3, param4?.getPointer(this)) }

fun URLOpenBlockingStreamW(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?, param3: UInt, param4: CPointer<*>?): Int = proc(procs, 41, "urlmon.dll", "URLOpenBlockingStreamW").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(param0), address(param1), address(param2), param3.toInt(), address(param4))

fun URLOpenBlockingStreamW(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?, param3: UInt, param4: CValuesRef<*>?): Int = memScoped { URLOpenBlockingStreamW(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this), param3, param4?.getPointer(this)) }

fun HlinkGoBack(pUnk: CPointer<*>?): Int = proc(procs, 42, "urlmon.dll", "HlinkGoBack").toCPointer<CFunction<(Long) -> Int>>()!!(address(pUnk))

fun HlinkGoBack(pUnk: CValuesRef<*>?): Int = memScoped { HlinkGoBack(pUnk?.getPointer(this)) }

fun HlinkGoForward(pUnk: CPointer<*>?): Int = proc(procs, 43, "urlmon.dll", "HlinkGoForward").toCPointer<CFunction<(Long) -> Int>>()!!(address(pUnk))

fun HlinkGoForward(pUnk: CValuesRef<*>?): Int = memScoped { HlinkGoForward(pUnk?.getPointer(this)) }

fun HlinkNavigateString(pUnk: CPointer<*>?, szTarget: CPointer<*>?): Int = proc(procs, 44, "urlmon.dll", "HlinkNavigateString").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pUnk), address(szTarget))

fun HlinkNavigateString(pUnk: CValuesRef<*>?, szTarget: CValuesRef<*>?): Int = memScoped { HlinkNavigateString(pUnk?.getPointer(this), szTarget?.getPointer(this)) }

fun HlinkNavigateMoniker(pUnk: CPointer<*>?, pmkTarget: CPointer<*>?): Int = proc(procs, 45, "urlmon.dll", "HlinkNavigateMoniker").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pUnk), address(pmkTarget))

fun HlinkNavigateMoniker(pUnk: CValuesRef<*>?, pmkTarget: CValuesRef<*>?): Int = memScoped { HlinkNavigateMoniker(pUnk?.getPointer(this), pmkTarget?.getPointer(this)) }

fun CoInternetParseUrl(pwzUrl: CPointer<*>?, ParseAction: Int, dwFlags: UInt, pszResult: CPointer<*>?, cchResult: UInt, pcchResult: CPointer<*>?, dwReserved: UInt): Int = proc(procs, 46, "urlmon.dll", "CoInternetParseUrl").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Int) -> Int>>()!!(address(pwzUrl), ParseAction, dwFlags.toInt(), address(pszResult), cchResult.toInt(), address(pcchResult), dwReserved.toInt())

fun CoInternetParseUrl(pwzUrl: CValuesRef<*>?, ParseAction: Int, dwFlags: UInt, pszResult: CValuesRef<*>?, cchResult: UInt, pcchResult: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { CoInternetParseUrl(pwzUrl?.getPointer(this), ParseAction, dwFlags, pszResult?.getPointer(this), cchResult, pcchResult?.getPointer(this), dwReserved) }

fun CoInternetParseIUri(pIUri: CPointer<*>?, ParseAction: Int, dwFlags: UInt, pwzResult: CPointer<*>?, cchResult: UInt, pcchResult: CPointer<*>?, dwReserved: ULong): Int = proc(procs, 47, "urlmon.dll", "CoInternetParseIUri").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(pIUri), ParseAction, dwFlags.toInt(), address(pwzResult), cchResult.toInt(), address(pcchResult), dwReserved.toLong())

fun CoInternetParseIUri(pIUri: CValuesRef<*>?, ParseAction: Int, dwFlags: UInt, pwzResult: CValuesRef<*>?, cchResult: UInt, pcchResult: CValuesRef<*>?, dwReserved: ULong): Int = memScoped { CoInternetParseIUri(pIUri?.getPointer(this), ParseAction, dwFlags, pwzResult?.getPointer(this), cchResult, pcchResult?.getPointer(this), dwReserved) }

fun CoInternetCombineUrl(pwzBaseUrl: CPointer<*>?, pwzRelativeUrl: CPointer<*>?, dwCombineFlags: UInt, pszResult: CPointer<*>?, cchResult: UInt, pcchResult: CPointer<*>?, dwReserved: UInt): Int = proc(procs, 48, "urlmon.dll", "CoInternetCombineUrl").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(pwzBaseUrl), address(pwzRelativeUrl), dwCombineFlags.toInt(), address(pszResult), cchResult.toInt(), address(pcchResult), dwReserved.toInt())

fun CoInternetCombineUrl(pwzBaseUrl: CValuesRef<*>?, pwzRelativeUrl: CValuesRef<*>?, dwCombineFlags: UInt, pszResult: CValuesRef<*>?, cchResult: UInt, pcchResult: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { CoInternetCombineUrl(pwzBaseUrl?.getPointer(this), pwzRelativeUrl?.getPointer(this), dwCombineFlags, pszResult?.getPointer(this), cchResult, pcchResult?.getPointer(this), dwReserved) }

fun CoInternetCombineUrlEx(pBaseUri: CPointer<*>?, pwzRelativeUrl: CPointer<*>?, dwCombineFlags: UInt, ppCombinedUri: CPointer<*>?, dwReserved: ULong): Int = proc(procs, 49, "urlmon.dll", "CoInternetCombineUrlEx").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(pBaseUri), address(pwzRelativeUrl), dwCombineFlags.toInt(), address(ppCombinedUri), dwReserved.toLong())

fun CoInternetCombineUrlEx(pBaseUri: CValuesRef<*>?, pwzRelativeUrl: CValuesRef<*>?, dwCombineFlags: UInt, ppCombinedUri: CValuesRef<*>?, dwReserved: ULong): Int = memScoped { CoInternetCombineUrlEx(pBaseUri?.getPointer(this), pwzRelativeUrl?.getPointer(this), dwCombineFlags, ppCombinedUri?.getPointer(this), dwReserved) }

fun CoInternetCombineIUri(pBaseUri: CPointer<*>?, pRelativeUri: CPointer<*>?, dwCombineFlags: UInt, ppCombinedUri: CPointer<*>?, dwReserved: ULong): Int = proc(procs, 50, "urlmon.dll", "CoInternetCombineIUri").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(pBaseUri), address(pRelativeUri), dwCombineFlags.toInt(), address(ppCombinedUri), dwReserved.toLong())

fun CoInternetCombineIUri(pBaseUri: CValuesRef<*>?, pRelativeUri: CValuesRef<*>?, dwCombineFlags: UInt, ppCombinedUri: CValuesRef<*>?, dwReserved: ULong): Int = memScoped { CoInternetCombineIUri(pBaseUri?.getPointer(this), pRelativeUri?.getPointer(this), dwCombineFlags, ppCombinedUri?.getPointer(this), dwReserved) }

fun CoInternetCompareUrl(pwzUrl1: CPointer<*>?, pwzUrl2: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 51, "urlmon.dll", "CoInternetCompareUrl").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pwzUrl1), address(pwzUrl2), dwFlags.toInt())

fun CoInternetCompareUrl(pwzUrl1: CValuesRef<*>?, pwzUrl2: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { CoInternetCompareUrl(pwzUrl1?.getPointer(this), pwzUrl2?.getPointer(this), dwFlags) }

fun CoInternetGetProtocolFlags(pwzUrl: CPointer<*>?, pdwFlags: CPointer<*>?, dwReserved: UInt): Int = proc(procs, 52, "urlmon.dll", "CoInternetGetProtocolFlags").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pwzUrl), address(pdwFlags), dwReserved.toInt())

fun CoInternetGetProtocolFlags(pwzUrl: CValuesRef<*>?, pdwFlags: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { CoInternetGetProtocolFlags(pwzUrl?.getPointer(this), pdwFlags?.getPointer(this), dwReserved) }

fun CoInternetQueryInfo(pwzUrl: CPointer<*>?, QueryOptions: Int, dwQueryFlags: UInt, pvBuffer: CPointer<*>?, cbBuffer: UInt, pcbBuffer: CPointer<*>?, dwReserved: UInt): Int = proc(procs, 53, "urlmon.dll", "CoInternetQueryInfo").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Int) -> Int>>()!!(address(pwzUrl), QueryOptions, dwQueryFlags.toInt(), address(pvBuffer), cbBuffer.toInt(), address(pcbBuffer), dwReserved.toInt())

fun CoInternetQueryInfo(pwzUrl: CValuesRef<*>?, QueryOptions: Int, dwQueryFlags: UInt, pvBuffer: CValuesRef<*>?, cbBuffer: UInt, pcbBuffer: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { CoInternetQueryInfo(pwzUrl?.getPointer(this), QueryOptions, dwQueryFlags, pvBuffer?.getPointer(this), cbBuffer, pcbBuffer?.getPointer(this), dwReserved) }

fun CoInternetGetSession(dwSessionMode: UInt, ppIInternetSession: CPointer<*>?, dwReserved: UInt): Int = proc(procs, 54, "urlmon.dll", "CoInternetGetSession").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(dwSessionMode.toInt(), address(ppIInternetSession), dwReserved.toInt())

fun CoInternetGetSession(dwSessionMode: UInt, ppIInternetSession: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { CoInternetGetSession(dwSessionMode, ppIInternetSession?.getPointer(this), dwReserved) }

fun CoInternetGetSecurityUrl(pwszUrl: CPointer<*>?, ppwszSecUrl: CPointer<*>?, psuAction: Int, dwReserved: UInt): Int = proc(procs, 55, "urlmon.dll", "CoInternetGetSecurityUrl").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(pwszUrl), address(ppwszSecUrl), psuAction, dwReserved.toInt())

fun CoInternetGetSecurityUrl(pwszUrl: CValuesRef<*>?, ppwszSecUrl: CValuesRef<*>?, psuAction: Int, dwReserved: UInt): Int = memScoped { CoInternetGetSecurityUrl(pwszUrl?.getPointer(this), ppwszSecUrl?.getPointer(this), psuAction, dwReserved) }

fun CoInternetGetSecurityUrlEx(pUri: CPointer<*>?, ppSecUri: CPointer<*>?, psuAction: Int, dwReserved: ULong): Int = proc(procs, 56, "urlmon.dll", "CoInternetGetSecurityUrlEx").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(pUri), address(ppSecUri), psuAction, dwReserved.toLong())

fun CoInternetGetSecurityUrlEx(pUri: CValuesRef<*>?, ppSecUri: CValuesRef<*>?, psuAction: Int, dwReserved: ULong): Int = memScoped { CoInternetGetSecurityUrlEx(pUri?.getPointer(this), ppSecUri?.getPointer(this), psuAction, dwReserved) }

fun CoInternetSetFeatureEnabled(FeatureEntry: Int, dwFlags: UInt, fEnable: Int): Int = proc(procs, 57, "urlmon.dll", "CoInternetSetFeatureEnabled").toCPointer<CFunction<(Int, Int, Int) -> Int>>()!!(FeatureEntry, dwFlags.toInt(), fEnable)

fun CoInternetIsFeatureEnabled(FeatureEntry: Int, dwFlags: UInt): Int = proc(procs, 58, "urlmon.dll", "CoInternetIsFeatureEnabled").toCPointer<CFunction<(Int, Int) -> Int>>()!!(FeatureEntry, dwFlags.toInt())

fun CoInternetIsFeatureEnabledForUrl(FeatureEntry: Int, dwFlags: UInt, szURL: CPointer<*>?, pSecMgr: CPointer<*>?): Int = proc(procs, 59, "urlmon.dll", "CoInternetIsFeatureEnabledForUrl").toCPointer<CFunction<(Int, Int, Long, Long) -> Int>>()!!(FeatureEntry, dwFlags.toInt(), address(szURL), address(pSecMgr))

fun CoInternetIsFeatureEnabledForUrl(FeatureEntry: Int, dwFlags: UInt, szURL: CValuesRef<*>?, pSecMgr: CValuesRef<*>?): Int = memScoped { CoInternetIsFeatureEnabledForUrl(FeatureEntry, dwFlags, szURL?.getPointer(this), pSecMgr?.getPointer(this)) }

fun CoInternetIsFeatureEnabledForIUri(FeatureEntry: Int, dwFlags: UInt, pIUri: CPointer<*>?, pSecMgr: CPointer<*>?): Int = proc(procs, 60, "urlmon.dll", "CoInternetIsFeatureEnabledForIUri").toCPointer<CFunction<(Int, Int, Long, Long) -> Int>>()!!(FeatureEntry, dwFlags.toInt(), address(pIUri), address(pSecMgr))

fun CoInternetIsFeatureEnabledForIUri(FeatureEntry: Int, dwFlags: UInt, pIUri: CValuesRef<*>?, pSecMgr: CValuesRef<*>?): Int = memScoped { CoInternetIsFeatureEnabledForIUri(FeatureEntry, dwFlags, pIUri?.getPointer(this), pSecMgr?.getPointer(this)) }

fun CoInternetIsFeatureZoneElevationEnabled(szFromURL: CPointer<*>?, szToURL: CPointer<*>?, pSecMgr: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 61, "urlmon.dll", "CoInternetIsFeatureZoneElevationEnabled").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(szFromURL), address(szToURL), address(pSecMgr), dwFlags.toInt())

fun CoInternetIsFeatureZoneElevationEnabled(szFromURL: CValuesRef<*>?, szToURL: CValuesRef<*>?, pSecMgr: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { CoInternetIsFeatureZoneElevationEnabled(szFromURL?.getPointer(this), szToURL?.getPointer(this), pSecMgr?.getPointer(this), dwFlags) }

fun CopyStgMedium(pcstgmedSrc: CPointer<*>?, pstgmedDest: CPointer<*>?): Int = proc(procs, 62, "urlmon.dll", "CopyStgMedium").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pcstgmedSrc), address(pstgmedDest))

fun CopyStgMedium(pcstgmedSrc: CValuesRef<*>?, pstgmedDest: CValuesRef<*>?): Int = memScoped { CopyStgMedium(pcstgmedSrc?.getPointer(this), pstgmedDest?.getPointer(this)) }

fun CopyBindInfo(pcbiSrc: CPointer<*>?, pbiDest: CPointer<*>?): Int = proc(procs, 63, "urlmon.dll", "CopyBindInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pcbiSrc), address(pbiDest))

fun CopyBindInfo(pcbiSrc: CValuesRef<*>?, pbiDest: CValuesRef<*>?): Int = memScoped { CopyBindInfo(pcbiSrc?.getPointer(this), pbiDest?.getPointer(this)) }

fun ReleaseBindInfo(pbindinfo: CPointer<*>?): Unit = proc(procs, 64, "urlmon.dll", "ReleaseBindInfo").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pbindinfo))

fun ReleaseBindInfo(pbindinfo: CValuesRef<*>?): Unit = memScoped { ReleaseBindInfo(pbindinfo?.getPointer(this)) }

fun IEGetUserPrivateNamespaceName(): COpaquePointer? = proc(procs, 65, "urlmon.dll", "IEGetUserPrivateNamespaceName").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun CoInternetCreateSecurityManager(pSP: CPointer<*>?, ppSM: CPointer<*>?, dwReserved: UInt): Int = proc(procs, 66, "urlmon.dll", "CoInternetCreateSecurityManager").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pSP), address(ppSM), dwReserved.toInt())

fun CoInternetCreateSecurityManager(pSP: CValuesRef<*>?, ppSM: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { CoInternetCreateSecurityManager(pSP?.getPointer(this), ppSM?.getPointer(this), dwReserved) }

fun CoInternetCreateZoneManager(pSP: CPointer<*>?, ppZM: CPointer<*>?, dwReserved: UInt): Int = proc(procs, 67, "urlmon.dll", "CoInternetCreateZoneManager").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pSP), address(ppZM), dwReserved.toInt())

fun CoInternetCreateZoneManager(pSP: CValuesRef<*>?, ppZM: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { CoInternetCreateZoneManager(pSP?.getPointer(this), ppZM?.getPointer(this), dwReserved) }

fun GetSoftwareUpdateInfo(szDistUnit: CPointer<*>?, psdi: CPointer<*>?): Int = proc(procs, 68, "urlmon.dll", "GetSoftwareUpdateInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(szDistUnit), address(psdi))

fun GetSoftwareUpdateInfo(szDistUnit: CValuesRef<*>?, psdi: CValuesRef<*>?): Int = memScoped { GetSoftwareUpdateInfo(szDistUnit?.getPointer(this), psdi?.getPointer(this)) }

fun SetSoftwareUpdateAdvertisementState(szDistUnit: CPointer<*>?, dwAdState: UInt, dwAdvertisedVersionMS: UInt, dwAdvertisedVersionLS: UInt): Int = proc(procs, 69, "urlmon.dll", "SetSoftwareUpdateAdvertisementState").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(szDistUnit), dwAdState.toInt(), dwAdvertisedVersionMS.toInt(), dwAdvertisedVersionLS.toInt())

fun SetSoftwareUpdateAdvertisementState(szDistUnit: CValuesRef<*>?, dwAdState: UInt, dwAdvertisedVersionMS: UInt, dwAdvertisedVersionLS: UInt): Int = memScoped { SetSoftwareUpdateAdvertisementState(szDistUnit?.getPointer(this), dwAdState, dwAdvertisedVersionMS, dwAdvertisedVersionLS) }

fun IsLoggingEnabledA(pszUrl: CPointer<*>?): Int = proc(procs, 70, "urlmon.dll", "IsLoggingEnabledA").toCPointer<CFunction<(Long) -> Int>>()!!(address(pszUrl))

fun IsLoggingEnabledA(pszUrl: CValuesRef<*>?): Int = memScoped { IsLoggingEnabledA(pszUrl?.getPointer(this)) }

fun IsLoggingEnabledW(pwszUrl: CPointer<*>?): Int = proc(procs, 71, "urlmon.dll", "IsLoggingEnabledW").toCPointer<CFunction<(Long) -> Int>>()!!(address(pwszUrl))

fun IsLoggingEnabledW(pwszUrl: CValuesRef<*>?): Int = memScoped { IsLoggingEnabledW(pwszUrl?.getPointer(this)) }

fun WriteHitLogging(lpLogginginfo: CPointer<*>?): Int = proc(procs, 72, "urlmon.dll", "WriteHitLogging").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpLogginginfo))

fun WriteHitLogging(lpLogginginfo: CValuesRef<*>?): Int = memScoped { WriteHitLogging(lpLogginginfo?.getPointer(this)) }

typealias BINDF = Int

const val BINDF_ASYNCHRONOUS: Int = 1

const val BINDF_ASYNCSTORAGE: Int = 2

const val BINDF_NOPROGRESSIVERENDERING: Int = 4

const val BINDF_OFFLINEOPERATION: Int = 8

const val BINDF_GETNEWESTVERSION: Int = 16

const val BINDF_NOWRITECACHE: Int = 32

const val BINDF_NEEDFILE: Int = 64

const val BINDF_PULLDATA: Int = 128

const val BINDF_IGNORESECURITYPROBLEM: Int = 256

const val BINDF_RESYNCHRONIZE: Int = 512

const val BINDF_HYPERLINK: Int = 1024

const val BINDF_NO_UI: Int = 2048

const val BINDF_SILENTOPERATION: Int = 4096

const val BINDF_PRAGMA_NO_CACHE: Int = 8192

const val BINDF_GETCLASSOBJECT: Int = 16384

const val BINDF_RESERVED_1: Int = 32768

const val BINDF_FREE_THREADED: Int = 65536

const val BINDF_DIRECT_READ: Int = 131072

const val BINDF_FORMS_SUBMIT: Int = 262144

const val BINDF_GETFROMCACHE_IF_NET_FAIL: Int = 524288

const val BINDF_FROMURLMON: Int = 1048576

const val BINDF_FWD_BACK: Int = 2097152

const val BINDF_PREFERDEFAULTHANDLER: Int = 4194304

const val BINDF_ENFORCERESTRICTED: Int = 8388608

const val BINDF_RESERVED_2: Int = -2147483648

const val BINDF_RESERVED_3: Int = 16777216

const val BINDF_RESERVED_4: Int = 33554432

const val BINDF_RESERVED_5: Int = 67108864

const val BINDF_RESERVED_6: Int = 134217728

const val BINDF_RESERVED_7: Int = 1073741824

const val BINDF_RESERVED_8: Int = 536870912

typealias BINDF2 = Int

const val BINDF2_DISABLEBASICOVERHTTP: Int = 1

const val BINDF2_DISABLEAUTOCOOKIEHANDLING: Int = 2

const val BINDF2_READ_DATA_GREATER_THAN_4GB: Int = 4

const val BINDF2_DISABLE_HTTP_REDIRECT_XSECURITYID: Int = 8

const val BINDF2_SETDOWNLOADMODE: Int = 32

const val BINDF2_DISABLE_HTTP_REDIRECT_CACHING: Int = 64

const val BINDF2_KEEP_CALLBACK_MODULE_LOADED: Int = 128

const val BINDF2_ALLOW_PROXY_CRED_PROMPT: Int = 256

const val BINDF2_RESERVED_17: Int = 512

const val BINDF2_RESERVED_16: Int = 1024

const val BINDF2_RESERVED_15: Int = 2048

const val BINDF2_RESERVED_14: Int = 4096

const val BINDF2_RESERVED_13: Int = 8192

const val BINDF2_RESERVED_12: Int = 16384

const val BINDF2_RESERVED_11: Int = 32768

const val BINDF2_RESERVED_10: Int = 65536

const val BINDF2_RESERVED_F: Int = 131072

const val BINDF2_RESERVED_E: Int = 262144

const val BINDF2_RESERVED_D: Int = 524288

const val BINDF2_RESERVED_C: Int = 1048576

const val BINDF2_RESERVED_B: Int = 2097152

const val BINDF2_RESERVED_A: Int = 4194304

const val BINDF2_RESERVED_9: Int = 8388608

const val BINDF2_RESERVED_8: Int = 16777216

const val BINDF2_RESERVED_7: Int = 33554432

const val BINDF2_RESERVED_6: Int = 67108864

const val BINDF2_RESERVED_5: Int = 134217728

const val BINDF2_RESERVED_4: Int = 268435456

const val BINDF2_RESERVED_3: Int = 536870912

const val BINDF2_RESERVED_2: Int = 1073741824

const val BINDF2_RESERVED_1: Int = -2147483648

typealias BINDHANDLETYPES = Int

const val BINDHANDLETYPES_APPCACHE: Int = 0

const val BINDHANDLETYPES_DEPENDENCY: Int = 1

const val BINDHANDLETYPES_COUNT: Int = 2

typealias BINDINFO_OPTIONS = Int

const val BINDINFO_OPTIONS_WININETFLAG: Int = 65536

const val BINDINFO_OPTIONS_ENABLE_UTF8: Int = 131072

const val BINDINFO_OPTIONS_DISABLE_UTF8: Int = 262144

const val BINDINFO_OPTIONS_USE_IE_ENCODING: Int = 524288

const val BINDINFO_OPTIONS_BINDTOOBJECT: Int = 1048576

const val BINDINFO_OPTIONS_SECURITYOPTOUT: Int = 2097152

const val BINDINFO_OPTIONS_IGNOREMIMETEXTPLAIN: Int = 4194304

const val BINDINFO_OPTIONS_USEBINDSTRINGCREDS: Int = 8388608

const val BINDINFO_OPTIONS_IGNOREHTTPHTTPSREDIRECTS: Int = 16777216

const val BINDINFO_OPTIONS_IGNORE_SSLERRORS_ONCE: Int = 33554432

const val BINDINFO_WPC_DOWNLOADBLOCKED: Int = 134217728

const val BINDINFO_WPC_LOGGING_ENABLED: Int = 268435456

const val BINDINFO_OPTIONS_ALLOWCONNECTDATA: Int = 536870912

const val BINDINFO_OPTIONS_DISABLEAUTOREDIRECTS: Int = 1073741824

const val BINDINFO_OPTIONS_SHDOCVW_NAVIGATE: Int = -2147483648

typealias BINDSTATUS = Int

const val BINDSTATUS_FINDINGRESOURCE: Int = 1

const val BINDSTATUS_CONNECTING: Int = 2

const val BINDSTATUS_REDIRECTING: Int = 3

const val BINDSTATUS_BEGINDOWNLOADDATA: Int = 4

const val BINDSTATUS_DOWNLOADINGDATA: Int = 5

const val BINDSTATUS_ENDDOWNLOADDATA: Int = 6

const val BINDSTATUS_BEGINDOWNLOADCOMPONENTS: Int = 7

const val BINDSTATUS_INSTALLINGCOMPONENTS: Int = 8

const val BINDSTATUS_ENDDOWNLOADCOMPONENTS: Int = 9

const val BINDSTATUS_USINGCACHEDCOPY: Int = 10

const val BINDSTATUS_SENDINGREQUEST: Int = 11

const val BINDSTATUS_CLASSIDAVAILABLE: Int = 12

const val BINDSTATUS_MIMETYPEAVAILABLE: Int = 13

const val BINDSTATUS_CACHEFILENAMEAVAILABLE: Int = 14

const val BINDSTATUS_BEGINSYNCOPERATION: Int = 15

const val BINDSTATUS_ENDSYNCOPERATION: Int = 16

const val BINDSTATUS_BEGINUPLOADDATA: Int = 17

const val BINDSTATUS_UPLOADINGDATA: Int = 18

const val BINDSTATUS_ENDUPLOADDATA: Int = 19

const val BINDSTATUS_PROTOCOLCLASSID: Int = 20

const val BINDSTATUS_ENCODING: Int = 21

const val BINDSTATUS_VERIFIEDMIMETYPEAVAILABLE: Int = 22

const val BINDSTATUS_CLASSINSTALLLOCATION: Int = 23

const val BINDSTATUS_DECODING: Int = 24

const val BINDSTATUS_LOADINGMIMEHANDLER: Int = 25

const val BINDSTATUS_CONTENTDISPOSITIONATTACH: Int = 26

const val BINDSTATUS_FILTERREPORTMIMETYPE: Int = 27

const val BINDSTATUS_CLSIDCANINSTANTIATE: Int = 28

const val BINDSTATUS_IUNKNOWNAVAILABLE: Int = 29

const val BINDSTATUS_DIRECTBIND: Int = 30

const val BINDSTATUS_RAWMIMETYPE: Int = 31

const val BINDSTATUS_PROXYDETECTING: Int = 32

const val BINDSTATUS_ACCEPTRANGES: Int = 33

const val BINDSTATUS_COOKIE_SENT: Int = 34

const val BINDSTATUS_COMPACT_POLICY_RECEIVED: Int = 35

const val BINDSTATUS_COOKIE_SUPPRESSED: Int = 36

const val BINDSTATUS_COOKIE_STATE_UNKNOWN: Int = 37

const val BINDSTATUS_COOKIE_STATE_ACCEPT: Int = 38

const val BINDSTATUS_COOKIE_STATE_REJECT: Int = 39

const val BINDSTATUS_COOKIE_STATE_PROMPT: Int = 40

const val BINDSTATUS_COOKIE_STATE_LEASH: Int = 41

const val BINDSTATUS_COOKIE_STATE_DOWNGRADE: Int = 42

const val BINDSTATUS_POLICY_HREF: Int = 43

const val BINDSTATUS_P3P_HEADER: Int = 44

const val BINDSTATUS_SESSION_COOKIE_RECEIVED: Int = 45

const val BINDSTATUS_PERSISTENT_COOKIE_RECEIVED: Int = 46

const val BINDSTATUS_SESSION_COOKIES_ALLOWED: Int = 47

const val BINDSTATUS_CACHECONTROL: Int = 48

const val BINDSTATUS_CONTENTDISPOSITIONFILENAME: Int = 49

const val BINDSTATUS_MIMETEXTPLAINMISMATCH: Int = 50

const val BINDSTATUS_PUBLISHERAVAILABLE: Int = 51

const val BINDSTATUS_DISPLAYNAMEAVAILABLE: Int = 52

const val BINDSTATUS_SSLUX_NAVBLOCKED: Int = 53

const val BINDSTATUS_SERVER_MIMETYPEAVAILABLE: Int = 54

const val BINDSTATUS_SNIFFED_CLASSIDAVAILABLE: Int = 55

const val BINDSTATUS_64BIT_PROGRESS: Int = 56

const val BINDSTATUS_LAST: Int = 56

const val BINDSTATUS_RESERVED_0: Int = 57

const val BINDSTATUS_RESERVED_1: Int = 58

const val BINDSTATUS_RESERVED_2: Int = 59

const val BINDSTATUS_RESERVED_3: Int = 60

const val BINDSTATUS_RESERVED_4: Int = 61

const val BINDSTATUS_RESERVED_5: Int = 62

const val BINDSTATUS_RESERVED_6: Int = 63

const val BINDSTATUS_RESERVED_7: Int = 64

const val BINDSTATUS_RESERVED_8: Int = 65

const val BINDSTATUS_RESERVED_9: Int = 66

const val BINDSTATUS_RESERVED_A: Int = 67

const val BINDSTATUS_RESERVED_B: Int = 68

const val BINDSTATUS_RESERVED_C: Int = 69

const val BINDSTATUS_RESERVED_D: Int = 70

const val BINDSTATUS_RESERVED_E: Int = 71

const val BINDSTATUS_RESERVED_F: Int = 72

const val BINDSTATUS_RESERVED_10: Int = 73

const val BINDSTATUS_RESERVED_11: Int = 74

const val BINDSTATUS_RESERVED_12: Int = 75

const val BINDSTATUS_RESERVED_13: Int = 76

const val BINDSTATUS_RESERVED_14: Int = 77

const val BINDSTATUS_LAST_PRIVATE: Int = 77

typealias BINDSTRING = Int

const val BINDSTRING_HEADERS: Int = 1

const val BINDSTRING_ACCEPT_MIMES: Int = 2

const val BINDSTRING_EXTRA_URL: Int = 3

const val BINDSTRING_LANGUAGE: Int = 4

const val BINDSTRING_USERNAME: Int = 5

const val BINDSTRING_PASSWORD: Int = 6

const val BINDSTRING_UA_PIXELS: Int = 7

const val BINDSTRING_UA_COLOR: Int = 8

const val BINDSTRING_OS: Int = 9

const val BINDSTRING_USER_AGENT: Int = 10

const val BINDSTRING_ACCEPT_ENCODINGS: Int = 11

const val BINDSTRING_POST_COOKIE: Int = 12

const val BINDSTRING_POST_DATA_MIME: Int = 13

const val BINDSTRING_URL: Int = 14

const val BINDSTRING_IID: Int = 15

const val BINDSTRING_FLAG_BIND_TO_OBJECT: Int = 16

const val BINDSTRING_PTR_BIND_CONTEXT: Int = 17

const val BINDSTRING_XDR_ORIGIN: Int = 18

const val BINDSTRING_DOWNLOADPATH: Int = 19

const val BINDSTRING_ROOTDOC_URL: Int = 20

const val BINDSTRING_INITIAL_FILENAME: Int = 21

const val BINDSTRING_PROXY_USERNAME: Int = 22

const val BINDSTRING_PROXY_PASSWORD: Int = 23

const val BINDSTRING_ENTERPRISE_ID: Int = 24

const val BINDSTRING_DOC_URL: Int = 25

const val BINDSTRING_SAMESITE_COOKIE_LEVEL: Int = 26

typealias BINDVERB = Int

const val BINDVERB_GET: Int = 0

const val BINDVERB_POST: Int = 1

const val BINDVERB_PUT: Int = 2

const val BINDVERB_CUSTOM: Int = 3

const val BINDVERB_RESERVED1: Int = 4

typealias BSCF = Int

const val BSCF_FIRSTDATANOTIFICATION: Int = 1

const val BSCF_INTERMEDIATEDATANOTIFICATION: Int = 2

const val BSCF_LASTDATANOTIFICATION: Int = 4

const val BSCF_DATAFULLYAVAILABLE: Int = 8

const val BSCF_AVAILABLEDATASIZEUNKNOWN: Int = 16

const val BSCF_SKIPDRAINDATAFORFILEURLS: Int = 32

const val BSCF_64BITLENGTHDOWNLOAD: Int = 64

typealias CIP_STATUS = Int

const val CIP_DISK_FULL: Int = 0

const val CIP_ACCESS_DENIED: Int = 1

const val CIP_NEWER_VERSION_EXISTS: Int = 2

const val CIP_OLDER_VERSION_EXISTS: Int = 3

const val CIP_NAME_CONFLICT: Int = 4

const val CIP_TRUST_VERIFICATION_COMPONENT_MISSING: Int = 5

const val CIP_EXE_SELF_REGISTERATION_TIMEOUT: Int = 6

const val CIP_UNSAFE_TO_ABORT: Int = 7

const val CIP_NEED_REBOOT: Int = 8

const val CIP_NEED_REBOOT_UI_PERMISSION: Int = 9

class CODEBASEHOLD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var szDistUnit: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var szCodeBase: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwVersionMS: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwVersionLS: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwStyle: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class CONFIRMSAFETY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val clsid: GUID get() = memberAt(0L)
    var pUnk: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class DATAINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var ulTotalSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulavrPacketSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulConnectSpeed: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ulProcessorSpeed: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class HIT_LOGGING_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var dwStructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpszLoggedUrlName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val StartTime: platform.windows.SYSTEMTIME get() = memberAt(16L)
    val EndTime: platform.windows.SYSTEMTIME get() = memberAt(32L)
    var lpszExtendedInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

private fun abiIBindCallbackRedirect_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IBindCallbackRedirect(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Redirect(lpcUrl: CPointer<*>?, vbCancel: CPointer<*>?): Int = checkHresult(abiIBindCallbackRedirect_3(ptr, lpcUrl, vbCancel))
    fun Redirect(lpcUrl: CValuesRef<*>?, vbCancel: CValuesRef<*>?): Int = memScoped { Redirect(lpcUrl?.getPointer(this), vbCancel?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11c81bc2u, 0x121eu, 0x4ed5u, 0xb9c4b430bd54f2c0uL)
    }
}

interface IBindCallbackRedirectImpl {
    fun Redirect(lpcUrl: COpaquePointer?, vbCancel: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11c81bc2u, 0x121eu, 0x4ed5u, 0xb9c4b430bd54f2c0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x11c81bc2u, 0x121eu, 0x4ed5u, 0xb9c4b430bd54f2c0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBindCallbackRedirectImpl).Redirect(a0, a1) } },
            ))
        }
    }
}

private fun abiIBindHttpSecurity_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IBindHttpSecurity(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetIgnoreCertMask(pdwIgnoreCertMask: CPointer<*>?): Int = checkHresult(abiIBindHttpSecurity_3(ptr, pdwIgnoreCertMask))
    fun GetIgnoreCertMask(pdwIgnoreCertMask: CValuesRef<*>?): Int = memScoped { GetIgnoreCertMask(pdwIgnoreCertMask?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9eda967u, 0xf50eu, 0x4a33u, 0xb358206f6ef3086duL)
    }
}

interface IBindHttpSecurityImpl {
    fun GetIgnoreCertMask(pdwIgnoreCertMask: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9eda967u, 0xf50eu, 0x4a33u, 0xb358206f6ef3086duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa9eda967u, 0xf50eu, 0x4a33u, 0xb358206f6ef3086duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBindHttpSecurityImpl).GetIgnoreCertMask(a0) } },
            ))
        }
    }
}

private fun abiIBindProtocol_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IBindProtocol(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateBinding(szUrl: CPointer<*>?, pbc: CPointer<*>?, ppb: CPointer<*>?): Int = checkHresult(abiIBindProtocol_3(ptr, szUrl, pbc, ppb))
    fun CreateBinding(szUrl: CValuesRef<*>?, pbc: CValuesRef<*>?, ppb: CValuesRef<*>?): Int = memScoped { CreateBinding(szUrl?.getPointer(this), pbc?.getPointer(this), ppb?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9cdu, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)
    }
}

interface IBindProtocolImpl {
    fun CreateBinding(szUrl: COpaquePointer?, pbc: COpaquePointer?, ppb: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9cdu, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79eac9cdu, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IBindProtocolImpl).CreateBinding(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiICatalogFileInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICatalogFileInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ICatalogFileInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCatalogFile(ppszCatalogFile: CPointer<*>?): Int = checkHresult(abiICatalogFileInfo_3(ptr, ppszCatalogFile))
    fun GetCatalogFile(ppszCatalogFile: CValuesRef<*>?): Int = memScoped { GetCatalogFile(ppszCatalogFile?.getPointer(this)) }
    fun GetJavaTrust(ppJavaTrust: CPointer<*>?): Int = checkHresult(abiICatalogFileInfo_4(ptr, ppJavaTrust))
    fun GetJavaTrust(ppJavaTrust: CValuesRef<*>?): Int = memScoped { GetJavaTrust(ppJavaTrust?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x711c7600u, 0x6b48u, 0x11d1u, 0xb40300aa00b92af1uL)
    }
}

interface ICatalogFileInfoImpl {
    fun GetCatalogFile(ppszCatalogFile: COpaquePointer?): Int
    fun GetJavaTrust(ppJavaTrust: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x711c7600u, 0x6b48u, 0x11d1u, 0xb40300aa00b92af1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x711c7600u, 0x6b48u, 0x11d1u, 0xb40300aa00b92af1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICatalogFileInfoImpl).GetCatalogFile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICatalogFileInfoImpl).GetJavaTrust(a0) } },
            ))
        }
    }
}

private fun abiICodeInstall_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt())

open class ICodeInstall(ptr: COpaquePointer) : IWindowForBindingUI(ptr) {
    fun OnCodeInstallProblem(ulStatusCode: UInt, szDestination: CPointer<*>?, szSource: CPointer<*>?, dwReserved: UInt): Int = checkHresult(abiICodeInstall_4(ptr, ulStatusCode, szDestination, szSource, dwReserved))
    fun OnCodeInstallProblem(ulStatusCode: UInt, szDestination: CValuesRef<*>?, szSource: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { OnCodeInstallProblem(ulStatusCode, szDestination?.getPointer(this), szSource?.getPointer(this), dwReserved) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9d1u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)
    }
}

interface ICodeInstallImpl : IWindowForBindingUIImpl {
    fun OnCodeInstallProblem(ulStatusCode: UInt, szDestination: COpaquePointer?, szSource: COpaquePointer?, dwReserved: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9d1u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79eac9d1u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL), guidOf(0x79eac9d5u, 0xbafau, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICodeInstallImpl).GetWindow(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ICodeInstallImpl).OnCodeInstallProblem(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIDataFilter_3(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: Int, a6: CPointer<*>?, a7: CPointer<*>?, a8: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Int, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2), a3, address(a4), a5, address(a6), address(a7), a8.toInt())

private fun abiIDataFilter_4(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: Int, a6: CPointer<*>?, a7: CPointer<*>?, a8: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Int, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2), a3, address(a4), a5, address(a6), address(a7), a8.toInt())

private fun abiIDataFilter_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IDataFilter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun DoEncode(dwFlags: UInt, lInBufferSize: Int, pbInBuffer: CPointer<*>?, lOutBufferSize: Int, pbOutBuffer: CPointer<*>?, lInBytesAvailable: Int, plInBytesRead: CPointer<*>?, plOutBytesWritten: CPointer<*>?, dwReserved: UInt): Int = checkHresult(abiIDataFilter_3(ptr, dwFlags, lInBufferSize, pbInBuffer, lOutBufferSize, pbOutBuffer, lInBytesAvailable, plInBytesRead, plOutBytesWritten, dwReserved))
    fun DoEncode(dwFlags: UInt, lInBufferSize: Int, pbInBuffer: CValuesRef<*>?, lOutBufferSize: Int, pbOutBuffer: CValuesRef<*>?, lInBytesAvailable: Int, plInBytesRead: CValuesRef<*>?, plOutBytesWritten: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { DoEncode(dwFlags, lInBufferSize, pbInBuffer?.getPointer(this), lOutBufferSize, pbOutBuffer?.getPointer(this), lInBytesAvailable, plInBytesRead?.getPointer(this), plOutBytesWritten?.getPointer(this), dwReserved) }
    fun DoDecode(dwFlags: UInt, lInBufferSize: Int, pbInBuffer: CPointer<*>?, lOutBufferSize: Int, pbOutBuffer: CPointer<*>?, lInBytesAvailable: Int, plInBytesRead: CPointer<*>?, plOutBytesWritten: CPointer<*>?, dwReserved: UInt): Int = checkHresult(abiIDataFilter_4(ptr, dwFlags, lInBufferSize, pbInBuffer, lOutBufferSize, pbOutBuffer, lInBytesAvailable, plInBytesRead, plOutBytesWritten, dwReserved))
    fun DoDecode(dwFlags: UInt, lInBufferSize: Int, pbInBuffer: CValuesRef<*>?, lOutBufferSize: Int, pbOutBuffer: CValuesRef<*>?, lInBytesAvailable: Int, plInBytesRead: CValuesRef<*>?, plOutBytesWritten: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { DoDecode(dwFlags, lInBufferSize, pbInBuffer?.getPointer(this), lOutBufferSize, pbOutBuffer?.getPointer(this), lInBytesAvailable, plInBytesRead?.getPointer(this), plOutBytesWritten?.getPointer(this), dwReserved) }
    fun SetEncodingLevel(dwEncLevel: UInt): Int = checkHresult(abiIDataFilter_5(ptr, dwEncLevel))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69d14c80u, 0xc18eu, 0x11d0u, 0xa9ce006097942311uL)
    }
}

interface IDataFilterImpl {
    fun DoEncode(dwFlags: UInt, lInBufferSize: Int, pbInBuffer: COpaquePointer?, lOutBufferSize: Int, pbOutBuffer: COpaquePointer?, lInBytesAvailable: Int, plInBytesRead: COpaquePointer?, plOutBytesWritten: COpaquePointer?, dwReserved: UInt): Int
    fun DoDecode(dwFlags: UInt, lInBufferSize: Int, pbInBuffer: COpaquePointer?, lOutBufferSize: Int, pbOutBuffer: COpaquePointer?, lInBytesAvailable: Int, plInBytesRead: COpaquePointer?, plOutBytesWritten: COpaquePointer?, dwReserved: UInt): Int
    fun SetEncodingLevel(dwEncLevel: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69d14c80u, 0xc18eu, 0x11d0u, 0xa9ce006097942311uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x69d14c80u, 0xc18eu, 0x11d0u, 0xa9ce006097942311uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: Int, a6: COpaquePointer?, a7: COpaquePointer?, a8: UInt -> implemented(self) { (it as IDataFilterImpl).DoEncode(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: Int, a6: COpaquePointer?, a7: COpaquePointer?, a8: UInt -> implemented(self) { (it as IDataFilterImpl).DoDecode(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDataFilterImpl).SetEncodingLevel(a0) } },
            ))
        }
    }
}

typealias IEObjectType = Int

const val IE_EPM_OBJECT_EVENT: Int = 0

const val IE_EPM_OBJECT_MUTEX: Int = 1

const val IE_EPM_OBJECT_SEMAPHORE: Int = 2

const val IE_EPM_OBJECT_SHARED_MEMORY: Int = 3

const val IE_EPM_OBJECT_WAITABLE_TIMER: Int = 4

const val IE_EPM_OBJECT_FILE: Int = 5

const val IE_EPM_OBJECT_NAMED_PIPE: Int = 6

const val IE_EPM_OBJECT_REGISTRY: Int = 7

private fun abiIEncodingFilterFactory_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CValue<DATAINFO>, a3: CPointer<*>?): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), byValue(a2.getPointer(this), sizeOf<DATAINFO>()), address(a3)) }

private fun abiIEncodingFilterFactory_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IEncodingFilterFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun FindBestFilter(pwzCodeIn: CPointer<*>?, pwzCodeOut: CPointer<*>?, info: CValue<DATAINFO>, ppDF: CPointer<*>?): Int = checkHresult(abiIEncodingFilterFactory_3(ptr, pwzCodeIn, pwzCodeOut, info, ppDF))
    fun FindBestFilter(pwzCodeIn: CValuesRef<*>?, pwzCodeOut: CValuesRef<*>?, info: CValue<DATAINFO>, ppDF: CValuesRef<*>?): Int = memScoped { FindBestFilter(pwzCodeIn?.getPointer(this), pwzCodeOut?.getPointer(this), info, ppDF?.getPointer(this)) }
    fun GetDefaultFilter(pwzCodeIn: CPointer<*>?, pwzCodeOut: CPointer<*>?, ppDF: CPointer<*>?): Int = checkHresult(abiIEncodingFilterFactory_4(ptr, pwzCodeIn, pwzCodeOut, ppDF))
    fun GetDefaultFilter(pwzCodeIn: CValuesRef<*>?, pwzCodeOut: CValuesRef<*>?, ppDF: CValuesRef<*>?): Int = memScoped { GetDefaultFilter(pwzCodeIn?.getPointer(this), pwzCodeOut?.getPointer(this), ppDF?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70bdde00u, 0xc18eu, 0x11d0u, 0xa9ce006097942311uL)
    }
}

interface IEncodingFilterFactoryImpl {
    fun GetDefaultFilter(pwzCodeIn: COpaquePointer?, pwzCodeOut: COpaquePointer?, ppDF: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70bdde00u, 0xc18eu, 0x11d0u, 0xa9ce006097942311uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x70bdde00u, 0xc18eu, 0x11d0u, 0xa9ce006097942311uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEncodingFilterFactoryImpl).GetDefaultFilter(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIGetBindHandle_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IGetBindHandle(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetBindHandle(enumRequestedHandle: Int, pRetHandle: CPointer<*>?): Int = checkHresult(abiIGetBindHandle_3(ptr, enumRequestedHandle, pRetHandle))
    fun GetBindHandle(enumRequestedHandle: Int, pRetHandle: CValuesRef<*>?): Int = memScoped { GetBindHandle(enumRequestedHandle, pRetHandle?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf0ff408u, 0x129du, 0x4b20u, 0x91f002bd23d88352uL)
    }
}

interface IGetBindHandleImpl {
    fun GetBindHandle(enumRequestedHandle: Int, pRetHandle: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf0ff408u, 0x129du, 0x4b20u, 0x91f002bd23d88352uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaf0ff408u, 0x129du, 0x4b20u, 0x91f002bd23d88352uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IGetBindHandleImpl).GetBindHandle(a0, a1) } },
            ))
        }
    }
}

private fun abiIHttpNegotiate_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIHttpNegotiate_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

open class IHttpNegotiate(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun BeginningTransaction(szURL: CPointer<*>?, szHeaders: CPointer<*>?, dwReserved: UInt, pszAdditionalHeaders: CPointer<*>?): Int = checkHresult(abiIHttpNegotiate_3(ptr, szURL, szHeaders, dwReserved, pszAdditionalHeaders))
    fun BeginningTransaction(szURL: CValuesRef<*>?, szHeaders: CValuesRef<*>?, dwReserved: UInt, pszAdditionalHeaders: CValuesRef<*>?): Int = memScoped { BeginningTransaction(szURL?.getPointer(this), szHeaders?.getPointer(this), dwReserved, pszAdditionalHeaders?.getPointer(this)) }
    fun OnResponse(dwResponseCode: UInt, szResponseHeaders: CPointer<*>?, szRequestHeaders: CPointer<*>?, pszAdditionalRequestHeaders: CPointer<*>?): Int = checkHresult(abiIHttpNegotiate_4(ptr, dwResponseCode, szResponseHeaders, szRequestHeaders, pszAdditionalRequestHeaders))
    fun OnResponse(dwResponseCode: UInt, szResponseHeaders: CValuesRef<*>?, szRequestHeaders: CValuesRef<*>?, pszAdditionalRequestHeaders: CValuesRef<*>?): Int = memScoped { OnResponse(dwResponseCode, szResponseHeaders?.getPointer(this), szRequestHeaders?.getPointer(this), pszAdditionalRequestHeaders?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9d2u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)
    }
}

interface IHttpNegotiateImpl {
    fun BeginningTransaction(szURL: COpaquePointer?, szHeaders: COpaquePointer?, dwReserved: UInt, pszAdditionalHeaders: COpaquePointer?): Int
    fun OnResponse(dwResponseCode: UInt, szResponseHeaders: COpaquePointer?, szRequestHeaders: COpaquePointer?, pszAdditionalRequestHeaders: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9d2u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79eac9d2u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IHttpNegotiateImpl).BeginningTransaction(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IHttpNegotiateImpl).OnResponse(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIHttpNegotiate2_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: ULong): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toLong())

open class IHttpNegotiate2(ptr: COpaquePointer) : IHttpNegotiate(ptr) {
    fun GetRootSecurityId(pbSecurityId: CPointer<*>?, pcbSecurityId: CPointer<*>?, dwReserved: ULong): Int = checkHresult(abiIHttpNegotiate2_5(ptr, pbSecurityId, pcbSecurityId, dwReserved))
    fun GetRootSecurityId(pbSecurityId: CValuesRef<*>?, pcbSecurityId: CValuesRef<*>?, dwReserved: ULong): Int = memScoped { GetRootSecurityId(pbSecurityId?.getPointer(this), pcbSecurityId?.getPointer(this), dwReserved) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f9f9fcbu, 0xe0f4u, 0x48ebu, 0xb7abfa2ea9365cb4uL)
    }
}

interface IHttpNegotiate2Impl : IHttpNegotiateImpl {
    fun GetRootSecurityId(pbSecurityId: COpaquePointer?, pcbSecurityId: COpaquePointer?, dwReserved: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f9f9fcbu, 0xe0f4u, 0x48ebu, 0xb7abfa2ea9365cb4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4f9f9fcbu, 0xe0f4u, 0x48ebu, 0xb7abfa2ea9365cb4uL), guidOf(0x79eac9d2u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IHttpNegotiate2Impl).BeginningTransaction(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IHttpNegotiate2Impl).OnResponse(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: ULong -> implemented(self) { (it as IHttpNegotiate2Impl).GetRootSecurityId(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIHttpNegotiate3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IHttpNegotiate3(ptr: COpaquePointer) : IHttpNegotiate2(ptr) {
    fun GetSerializedClientCertContext(ppbCert: CPointer<*>?, pcbCert: CPointer<*>?): Int = checkHresult(abiIHttpNegotiate3_6(ptr, ppbCert, pcbCert))
    fun GetSerializedClientCertContext(ppbCert: CValuesRef<*>?, pcbCert: CValuesRef<*>?): Int = memScoped { GetSerializedClientCertContext(ppbCert?.getPointer(this), pcbCert?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x57b6c80au, 0x34c2u, 0x4602u, 0xbc2666a02fc57153uL)
    }
}

interface IHttpNegotiate3Impl : IHttpNegotiate2Impl {
    fun GetSerializedClientCertContext(ppbCert: COpaquePointer?, pcbCert: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x57b6c80au, 0x34c2u, 0x4602u, 0xbc2666a02fc57153uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x57b6c80au, 0x34c2u, 0x4602u, 0xbc2666a02fc57153uL), guidOf(0x4f9f9fcbu, 0xe0f4u, 0x48ebu, 0xb7abfa2ea9365cb4uL), guidOf(0x79eac9d2u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IHttpNegotiate3Impl).BeginningTransaction(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IHttpNegotiate3Impl).OnResponse(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: ULong -> implemented(self) { (it as IHttpNegotiate3Impl).GetRootSecurityId(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IHttpNegotiate3Impl).GetSerializedClientCertContext(a0, a1) } },
            ))
        }
    }
}

private fun abiIHttpSecurity_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IHttpSecurity(ptr: COpaquePointer) : IWindowForBindingUI(ptr) {
    fun OnSecurityProblem(dwProblem: UInt): Int = checkHresult(abiIHttpSecurity_4(ptr, dwProblem))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9d7u, 0xbafau, 0x11ceu, 0x8c8200aa004ba90buL)
    }
}

interface IHttpSecurityImpl : IWindowForBindingUIImpl {
    fun OnSecurityProblem(dwProblem: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9d7u, 0xbafau, 0x11ceu, 0x8c8200aa004ba90buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79eac9d7u, 0xbafau, 0x11ceu, 0x8c8200aa004ba90buL), guidOf(0x79eac9d5u, 0xbafau, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IHttpSecurityImpl).GetWindow(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IHttpSecurityImpl).OnSecurityProblem(a0) } },
            ))
        }
    }
}

open class IInternet(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9e0u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)
    }
}

interface IInternetImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9e0u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79eac9e0u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
            ))
        }
    }
}

private fun abiIInternetBindInfo_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInternetBindInfo_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3))

open class IInternetBindInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetBindInfo(grfBINDF: CPointer<*>?, pbindinfo: CPointer<*>?): Int = checkHresult(abiIInternetBindInfo_3(ptr, grfBINDF, pbindinfo))
    fun GetBindInfo(grfBINDF: CValuesRef<*>?, pbindinfo: CValuesRef<*>?): Int = memScoped { GetBindInfo(grfBINDF?.getPointer(this), pbindinfo?.getPointer(this)) }
    fun GetBindString(ulStringType: UInt, ppwzStr: CPointer<*>?, cEl: UInt, pcElFetched: CPointer<*>?): Int = checkHresult(abiIInternetBindInfo_4(ptr, ulStringType, ppwzStr, cEl, pcElFetched))
    fun GetBindString(ulStringType: UInt, ppwzStr: CValuesRef<*>?, cEl: UInt, pcElFetched: CValuesRef<*>?): Int = memScoped { GetBindString(ulStringType, ppwzStr?.getPointer(this), cEl, pcElFetched?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9e1u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)
    }
}

interface IInternetBindInfoImpl {
    fun GetBindInfo(grfBINDF: COpaquePointer?, pbindinfo: COpaquePointer?): Int
    fun GetBindString(ulStringType: UInt, ppwzStr: COpaquePointer?, cEl: UInt, pcElFetched: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9e1u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79eac9e1u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IInternetBindInfoImpl).GetBindInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IInternetBindInfoImpl).GetBindString(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIInternetBindInfoEx_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IInternetBindInfoEx(ptr: COpaquePointer) : IInternetBindInfo(ptr) {
    fun GetBindInfoEx(grfBINDF: CPointer<*>?, pbindinfo: CPointer<*>?, grfBINDF2: CPointer<*>?, pdwReserved: CPointer<*>?): Int = checkHresult(abiIInternetBindInfoEx_5(ptr, grfBINDF, pbindinfo, grfBINDF2, pdwReserved))
    fun GetBindInfoEx(grfBINDF: CValuesRef<*>?, pbindinfo: CValuesRef<*>?, grfBINDF2: CValuesRef<*>?, pdwReserved: CValuesRef<*>?): Int = memScoped { GetBindInfoEx(grfBINDF?.getPointer(this), pbindinfo?.getPointer(this), grfBINDF2?.getPointer(this), pdwReserved?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa3e015b7u, 0xa82cu, 0x4dcdu, 0xa150569aeeed36abuL)
    }
}

interface IInternetBindInfoExImpl : IInternetBindInfoImpl {
    fun GetBindInfoEx(grfBINDF: COpaquePointer?, pbindinfo: COpaquePointer?, grfBINDF2: COpaquePointer?, pdwReserved: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa3e015b7u, 0xa82cu, 0x4dcdu, 0xa150569aeeed36abuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa3e015b7u, 0xa82cu, 0x4dcdu, 0xa150569aeeed36abuL), guidOf(0x79eac9e1u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IInternetBindInfoExImpl).GetBindInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IInternetBindInfoExImpl).GetBindString(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IInternetBindInfoExImpl).GetBindInfoEx(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIInternetHostSecurityManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: ULong): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toLong())

private fun abiIInternetHostSecurityManager_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: UInt, a6: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), a4.toInt(), a5.toInt(), a6.toInt())

private fun abiIInternetHostSecurityManager_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt(), a5.toInt())

open class IInternetHostSecurityManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSecurityId(pbSecurityId: CPointer<*>?, pcbSecurityId: CPointer<*>?, dwReserved: ULong): Int = checkHresult(abiIInternetHostSecurityManager_3(ptr, pbSecurityId, pcbSecurityId, dwReserved))
    fun GetSecurityId(pbSecurityId: CValuesRef<*>?, pcbSecurityId: CValuesRef<*>?, dwReserved: ULong): Int = memScoped { GetSecurityId(pbSecurityId?.getPointer(this), pcbSecurityId?.getPointer(this), dwReserved) }
    fun ProcessUrlAction(dwAction: UInt, pPolicy: CPointer<*>?, cbPolicy: UInt, pContext: CPointer<*>?, cbContext: UInt, dwFlags: UInt, dwReserved: UInt): Int = checkHresult(abiIInternetHostSecurityManager_4(ptr, dwAction, pPolicy, cbPolicy, pContext, cbContext, dwFlags, dwReserved))
    fun ProcessUrlAction(dwAction: UInt, pPolicy: CValuesRef<*>?, cbPolicy: UInt, pContext: CValuesRef<*>?, cbContext: UInt, dwFlags: UInt, dwReserved: UInt): Int = memScoped { ProcessUrlAction(dwAction, pPolicy?.getPointer(this), cbPolicy, pContext?.getPointer(this), cbContext, dwFlags, dwReserved) }
    fun QueryCustomPolicy(guidKey: CPointer<*>?, ppPolicy: CPointer<*>?, pcbPolicy: CPointer<*>?, pContext: CPointer<*>?, cbContext: UInt, dwReserved: UInt): Int = checkHresult(abiIInternetHostSecurityManager_5(ptr, guidKey, ppPolicy, pcbPolicy, pContext, cbContext, dwReserved))
    fun QueryCustomPolicy(guidKey: CValuesRef<*>?, ppPolicy: CValuesRef<*>?, pcbPolicy: CValuesRef<*>?, pContext: CValuesRef<*>?, cbContext: UInt, dwReserved: UInt): Int = memScoped { QueryCustomPolicy(guidKey?.getPointer(this), ppPolicy?.getPointer(this), pcbPolicy?.getPointer(this), pContext?.getPointer(this), cbContext, dwReserved) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3af280b6u, 0xcb3fu, 0x11d0u, 0x891e00c04fb6bfc4uL)
    }
}

interface IInternetHostSecurityManagerImpl {
    fun GetSecurityId(pbSecurityId: COpaquePointer?, pcbSecurityId: COpaquePointer?, dwReserved: ULong): Int
    fun ProcessUrlAction(dwAction: UInt, pPolicy: COpaquePointer?, cbPolicy: UInt, pContext: COpaquePointer?, cbContext: UInt, dwFlags: UInt, dwReserved: UInt): Int
    fun QueryCustomPolicy(guidKey: COpaquePointer?, ppPolicy: COpaquePointer?, pcbPolicy: COpaquePointer?, pContext: COpaquePointer?, cbContext: UInt, dwReserved: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3af280b6u, 0xcb3fu, 0x11d0u, 0x891e00c04fb6bfc4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3af280b6u, 0xcb3fu, 0x11d0u, 0x891e00c04fb6bfc4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: ULong -> implemented(self) { (it as IInternetHostSecurityManagerImpl).GetSecurityId(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: UInt, a6: UInt -> implemented(self) { (it as IInternetHostSecurityManagerImpl).ProcessUrlAction(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: UInt -> implemented(self) { (it as IInternetHostSecurityManagerImpl).QueryCustomPolicy(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIInternetPriority_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInternetPriority_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IInternetPriority(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetPriority(nPriority: Int): Int = checkHresult(abiIInternetPriority_3(ptr, nPriority))
    fun GetPriority(pnPriority: CPointer<*>?): Int = checkHresult(abiIInternetPriority_4(ptr, pnPriority))
    fun GetPriority(pnPriority: CValuesRef<*>?): Int = memScoped { GetPriority(pnPriority?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9ebu, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)
    }
}

interface IInternetPriorityImpl {
    fun SetPriority(nPriority: Int): Int
    fun GetPriority(pnPriority: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9ebu, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79eac9ebu, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInternetPriorityImpl).SetPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInternetPriorityImpl).GetPriority(a0) } },
            ))
        }
    }
}

private fun abiIInternetProtocol_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIInternetProtocol_10(self: COpaquePointer?, a0: Long, a1: UInt, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiIInternetProtocol_11(self: COpaquePointer?, a0: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInternetProtocol_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IInternetProtocol(ptr: COpaquePointer) : IInternetProtocolRoot(ptr) {
    fun Read(pv: CPointer<*>?, cb: UInt, pcbRead: CPointer<*>?): Int = checkHresult(abiIInternetProtocol_9(ptr, pv, cb, pcbRead))
    fun Read(pv: CValuesRef<*>?, cb: UInt, pcbRead: CValuesRef<*>?): Int = memScoped { Read(pv?.getPointer(this), cb, pcbRead?.getPointer(this)) }
    fun Seek(dlibMove: Long, dwOrigin: UInt, plibNewPosition: CPointer<*>?): Int = checkHresult(abiIInternetProtocol_10(ptr, dlibMove, dwOrigin, plibNewPosition))
    fun Seek(dlibMove: Long, dwOrigin: UInt, plibNewPosition: CValuesRef<*>?): Int = memScoped { Seek(dlibMove, dwOrigin, plibNewPosition?.getPointer(this)) }
    fun LockRequest(dwOptions: UInt): Int = checkHresult(abiIInternetProtocol_11(ptr, dwOptions))
    fun UnlockRequest(): Int = checkHresult(abiIInternetProtocol_12(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9e4u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)
    }
}

interface IInternetProtocolImpl : IInternetProtocolRootImpl {
    fun Read(pv: COpaquePointer?, cb: UInt, pcbRead: COpaquePointer?): Int
    fun Seek(dlibMove: Long, dwOrigin: UInt, plibNewPosition: COpaquePointer?): Int
    fun LockRequest(dwOptions: UInt): Int
    fun UnlockRequest(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9e4u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79eac9e4u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL), guidOf(0x79eac9e3u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: ULong -> implemented(self) { (it as IInternetProtocolImpl).Start(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInternetProtocolImpl).Continue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as IInternetProtocolImpl).Abort(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IInternetProtocolImpl).Terminate(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IInternetProtocolImpl).Suspend() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IInternetProtocolImpl).Resume() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInternetProtocolImpl).Read(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInternetProtocolImpl).Seek(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IInternetProtocolImpl).LockRequest(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IInternetProtocolImpl).UnlockRequest() } },
            ))
        }
    }
}

private fun abiIInternetProtocolEx_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: ULong): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), a4.toLong())

open class IInternetProtocolEx(ptr: COpaquePointer) : IInternetProtocol(ptr) {
    fun StartEx(pUri: CPointer<*>?, pOIProtSink: CPointer<*>?, pOIBindInfo: CPointer<*>?, grfPI: UInt, dwReserved: ULong): Int = checkHresult(abiIInternetProtocolEx_13(ptr, pUri, pOIProtSink, pOIBindInfo, grfPI, dwReserved))
    fun StartEx(pUri: CValuesRef<*>?, pOIProtSink: CValuesRef<*>?, pOIBindInfo: CValuesRef<*>?, grfPI: UInt, dwReserved: ULong): Int = memScoped { StartEx(pUri?.getPointer(this), pOIProtSink?.getPointer(this), pOIBindInfo?.getPointer(this), grfPI, dwReserved) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc7a98e66u, 0x1010u, 0x492cu, 0xa1c8c809e1f75905uL)
    }
}

interface IInternetProtocolExImpl : IInternetProtocolImpl {
    fun StartEx(pUri: COpaquePointer?, pOIProtSink: COpaquePointer?, pOIBindInfo: COpaquePointer?, grfPI: UInt, dwReserved: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc7a98e66u, 0x1010u, 0x492cu, 0xa1c8c809e1f75905uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc7a98e66u, 0x1010u, 0x492cu, 0xa1c8c809e1f75905uL), guidOf(0x79eac9e4u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL), guidOf(0x79eac9e3u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: ULong -> implemented(self) { (it as IInternetProtocolExImpl).Start(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInternetProtocolExImpl).Continue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as IInternetProtocolExImpl).Abort(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IInternetProtocolExImpl).Terminate(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IInternetProtocolExImpl).Suspend() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IInternetProtocolExImpl).Resume() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInternetProtocolExImpl).Read(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInternetProtocolExImpl).Seek(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IInternetProtocolExImpl).LockRequest(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IInternetProtocolExImpl).UnlockRequest() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: ULong -> implemented(self) { (it as IInternetProtocolExImpl).StartEx(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIInternetProtocolInfo_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), address(a3), a4.toInt(), address(a5), a6.toInt())

private fun abiIInternetProtocolInfo_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), a4.toInt(), address(a5), a6.toInt())

private fun abiIInternetProtocolInfo_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIInternetProtocolInfo_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), address(a3), a4.toInt(), address(a5), a6.toInt())

open class IInternetProtocolInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ParseUrl(pwzUrl: CPointer<*>?, ParseAction: Int, dwParseFlags: UInt, pwzResult: CPointer<*>?, cchResult: UInt, pcchResult: CPointer<*>?, dwReserved: UInt): Int = checkHresult(abiIInternetProtocolInfo_3(ptr, pwzUrl, ParseAction, dwParseFlags, pwzResult, cchResult, pcchResult, dwReserved))
    fun ParseUrl(pwzUrl: CValuesRef<*>?, ParseAction: Int, dwParseFlags: UInt, pwzResult: CValuesRef<*>?, cchResult: UInt, pcchResult: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { ParseUrl(pwzUrl?.getPointer(this), ParseAction, dwParseFlags, pwzResult?.getPointer(this), cchResult, pcchResult?.getPointer(this), dwReserved) }
    fun CombineUrl(pwzBaseUrl: CPointer<*>?, pwzRelativeUrl: CPointer<*>?, dwCombineFlags: UInt, pwzResult: CPointer<*>?, cchResult: UInt, pcchResult: CPointer<*>?, dwReserved: UInt): Int = checkHresult(abiIInternetProtocolInfo_4(ptr, pwzBaseUrl, pwzRelativeUrl, dwCombineFlags, pwzResult, cchResult, pcchResult, dwReserved))
    fun CombineUrl(pwzBaseUrl: CValuesRef<*>?, pwzRelativeUrl: CValuesRef<*>?, dwCombineFlags: UInt, pwzResult: CValuesRef<*>?, cchResult: UInt, pcchResult: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { CombineUrl(pwzBaseUrl?.getPointer(this), pwzRelativeUrl?.getPointer(this), dwCombineFlags, pwzResult?.getPointer(this), cchResult, pcchResult?.getPointer(this), dwReserved) }
    fun CompareUrl(pwzUrl1: CPointer<*>?, pwzUrl2: CPointer<*>?, dwCompareFlags: UInt): Int = checkHresult(abiIInternetProtocolInfo_5(ptr, pwzUrl1, pwzUrl2, dwCompareFlags))
    fun CompareUrl(pwzUrl1: CValuesRef<*>?, pwzUrl2: CValuesRef<*>?, dwCompareFlags: UInt): Int = memScoped { CompareUrl(pwzUrl1?.getPointer(this), pwzUrl2?.getPointer(this), dwCompareFlags) }
    fun QueryInfo(pwzUrl: CPointer<*>?, OueryOption: Int, dwQueryFlags: UInt, pBuffer: CPointer<*>?, cbBuffer: UInt, pcbBuf: CPointer<*>?, dwReserved: UInt): Int = checkHresult(abiIInternetProtocolInfo_6(ptr, pwzUrl, OueryOption, dwQueryFlags, pBuffer, cbBuffer, pcbBuf, dwReserved))
    fun QueryInfo(pwzUrl: CValuesRef<*>?, OueryOption: Int, dwQueryFlags: UInt, pBuffer: CValuesRef<*>?, cbBuffer: UInt, pcbBuf: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { QueryInfo(pwzUrl?.getPointer(this), OueryOption, dwQueryFlags, pBuffer?.getPointer(this), cbBuffer, pcbBuf?.getPointer(this), dwReserved) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9ecu, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)
    }
}

interface IInternetProtocolInfoImpl {
    fun ParseUrl(pwzUrl: COpaquePointer?, ParseAction: Int, dwParseFlags: UInt, pwzResult: COpaquePointer?, cchResult: UInt, pcchResult: COpaquePointer?, dwReserved: UInt): Int
    fun CombineUrl(pwzBaseUrl: COpaquePointer?, pwzRelativeUrl: COpaquePointer?, dwCombineFlags: UInt, pwzResult: COpaquePointer?, cchResult: UInt, pcchResult: COpaquePointer?, dwReserved: UInt): Int
    fun CompareUrl(pwzUrl1: COpaquePointer?, pwzUrl2: COpaquePointer?, dwCompareFlags: UInt): Int
    fun QueryInfo(pwzUrl: COpaquePointer?, OueryOption: Int, dwQueryFlags: UInt, pBuffer: COpaquePointer?, cbBuffer: UInt, pcbBuf: COpaquePointer?, dwReserved: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9ecu, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79eac9ecu, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: UInt -> implemented(self) { (it as IInternetProtocolInfoImpl).ParseUrl(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: UInt -> implemented(self) { (it as IInternetProtocolInfoImpl).CombineUrl(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IInternetProtocolInfoImpl).CompareUrl(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: UInt -> implemented(self) { (it as IInternetProtocolInfoImpl).QueryInfo(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiIInternetProtocolRoot_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: ULong): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), a4.toLong())

private fun abiIInternetProtocolRoot_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInternetProtocolRoot_5(self: COpaquePointer?, a0: Int, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIInternetProtocolRoot_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInternetProtocolRoot_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIInternetProtocolRoot_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IInternetProtocolRoot(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Start(szUrl: CPointer<*>?, pOIProtSink: CPointer<*>?, pOIBindInfo: CPointer<*>?, grfPI: UInt, dwReserved: ULong): Int = checkHresult(abiIInternetProtocolRoot_3(ptr, szUrl, pOIProtSink, pOIBindInfo, grfPI, dwReserved))
    fun Start(szUrl: CValuesRef<*>?, pOIProtSink: CValuesRef<*>?, pOIBindInfo: CValuesRef<*>?, grfPI: UInt, dwReserved: ULong): Int = memScoped { Start(szUrl?.getPointer(this), pOIProtSink?.getPointer(this), pOIBindInfo?.getPointer(this), grfPI, dwReserved) }
    fun Continue(pProtocolData: CPointer<*>?): Int = checkHresult(abiIInternetProtocolRoot_4(ptr, pProtocolData))
    fun Continue(pProtocolData: CValuesRef<*>?): Int = memScoped { Continue(pProtocolData?.getPointer(this)) }
    fun Abort(hrReason: Int, dwOptions: UInt): Int = checkHresult(abiIInternetProtocolRoot_5(ptr, hrReason, dwOptions))
    fun Terminate(dwOptions: UInt): Int = checkHresult(abiIInternetProtocolRoot_6(ptr, dwOptions))
    fun Suspend(): Int = checkHresult(abiIInternetProtocolRoot_7(ptr))
    fun Resume(): Int = checkHresult(abiIInternetProtocolRoot_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9e3u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)
    }
}

interface IInternetProtocolRootImpl {
    fun Start(szUrl: COpaquePointer?, pOIProtSink: COpaquePointer?, pOIBindInfo: COpaquePointer?, grfPI: UInt, dwReserved: ULong): Int
    fun Continue(pProtocolData: COpaquePointer?): Int
    fun Abort(hrReason: Int, dwOptions: UInt): Int
    fun Terminate(dwOptions: UInt): Int
    fun Suspend(): Int
    fun Resume(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9e3u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79eac9e3u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: ULong -> implemented(self) { (it as IInternetProtocolRootImpl).Start(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInternetProtocolRootImpl).Continue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as IInternetProtocolRootImpl).Abort(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IInternetProtocolRootImpl).Terminate(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IInternetProtocolRootImpl).Suspend() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IInternetProtocolRootImpl).Resume() } },
            ))
        }
    }
}

private fun abiIInternetProtocolSink_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInternetProtocolSink_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIInternetProtocolSink_5(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt())

private fun abiIInternetProtocolSink_6(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

open class IInternetProtocolSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Switch(pProtocolData: CPointer<*>?): Int = checkHresult(abiIInternetProtocolSink_3(ptr, pProtocolData))
    fun Switch(pProtocolData: CValuesRef<*>?): Int = memScoped { Switch(pProtocolData?.getPointer(this)) }
    fun ReportProgress(ulStatusCode: UInt, szStatusText: CPointer<*>?): Int = checkHresult(abiIInternetProtocolSink_4(ptr, ulStatusCode, szStatusText))
    fun ReportProgress(ulStatusCode: UInt, szStatusText: CValuesRef<*>?): Int = memScoped { ReportProgress(ulStatusCode, szStatusText?.getPointer(this)) }
    fun ReportData(grfBSCF: UInt, ulProgress: UInt, ulProgressMax: UInt): Int = checkHresult(abiIInternetProtocolSink_5(ptr, grfBSCF, ulProgress, ulProgressMax))
    fun ReportResult(hrResult: Int, dwError: UInt, szResult: CPointer<*>?): Int = checkHresult(abiIInternetProtocolSink_6(ptr, hrResult, dwError, szResult))
    fun ReportResult(hrResult: Int, dwError: UInt, szResult: CValuesRef<*>?): Int = memScoped { ReportResult(hrResult, dwError, szResult?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9e5u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)
    }
}

interface IInternetProtocolSinkImpl {
    fun Switch(pProtocolData: COpaquePointer?): Int
    fun ReportProgress(ulStatusCode: UInt, szStatusText: COpaquePointer?): Int
    fun ReportData(grfBSCF: UInt, ulProgress: UInt, ulProgressMax: UInt): Int
    fun ReportResult(hrResult: Int, dwError: UInt, szResult: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9e5u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79eac9e5u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInternetProtocolSinkImpl).Switch(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IInternetProtocolSinkImpl).ReportProgress(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt -> implemented(self) { (it as IInternetProtocolSinkImpl).ReportData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInternetProtocolSinkImpl).ReportResult(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIInternetProtocolSinkStackable_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInternetProtocolSinkStackable_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIInternetProtocolSinkStackable_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IInternetProtocolSinkStackable(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SwitchSink(pOIProtSink: CPointer<*>?): Int = checkHresult(abiIInternetProtocolSinkStackable_3(ptr, pOIProtSink))
    fun SwitchSink(pOIProtSink: CValuesRef<*>?): Int = memScoped { SwitchSink(pOIProtSink?.getPointer(this)) }
    fun CommitSwitch(): Int = checkHresult(abiIInternetProtocolSinkStackable_4(ptr))
    fun RollbackSwitch(): Int = checkHresult(abiIInternetProtocolSinkStackable_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9f0u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)
    }
}

interface IInternetProtocolSinkStackableImpl {
    fun SwitchSink(pOIProtSink: COpaquePointer?): Int
    fun CommitSwitch(): Int
    fun RollbackSwitch(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9f0u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79eac9f0u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInternetProtocolSinkStackableImpl).SwitchSink(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IInternetProtocolSinkStackableImpl).CommitSwitch() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IInternetProtocolSinkStackableImpl).RollbackSwitch() } },
            ))
        }
    }
}

private fun abiIInternetSecurityManager_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInternetSecurityManager_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInternetSecurityManager_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIInternetSecurityManager_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: ULong): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toLong())

private fun abiIInternetSecurityManager_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: UInt, a6: UInt, a7: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4), a5.toInt(), a6.toInt(), a7.toInt())

private fun abiIInternetSecurityManager_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5.toInt(), a6.toInt())

private fun abiIInternetSecurityManager_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

private fun abiIInternetSecurityManager_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

open class IInternetSecurityManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetSecuritySite(pSite: CPointer<*>?): Int = checkHresult(abiIInternetSecurityManager_3(ptr, pSite))
    fun SetSecuritySite(pSite: CValuesRef<*>?): Int = memScoped { SetSecuritySite(pSite?.getPointer(this)) }
    fun GetSecuritySite(ppSite: CPointer<*>?): Int = checkHresult(abiIInternetSecurityManager_4(ptr, ppSite))
    fun GetSecuritySite(ppSite: CValuesRef<*>?): Int = memScoped { GetSecuritySite(ppSite?.getPointer(this)) }
    fun MapUrlToZone(pwszUrl: CPointer<*>?, pdwZone: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIInternetSecurityManager_5(ptr, pwszUrl, pdwZone, dwFlags))
    fun MapUrlToZone(pwszUrl: CValuesRef<*>?, pdwZone: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { MapUrlToZone(pwszUrl?.getPointer(this), pdwZone?.getPointer(this), dwFlags) }
    fun GetSecurityId(pwszUrl: CPointer<*>?, pbSecurityId: CPointer<*>?, pcbSecurityId: CPointer<*>?, dwReserved: ULong): Int = checkHresult(abiIInternetSecurityManager_6(ptr, pwszUrl, pbSecurityId, pcbSecurityId, dwReserved))
    fun GetSecurityId(pwszUrl: CValuesRef<*>?, pbSecurityId: CValuesRef<*>?, pcbSecurityId: CValuesRef<*>?, dwReserved: ULong): Int = memScoped { GetSecurityId(pwszUrl?.getPointer(this), pbSecurityId?.getPointer(this), pcbSecurityId?.getPointer(this), dwReserved) }
    fun ProcessUrlAction(pwszUrl: CPointer<*>?, dwAction: UInt, pPolicy: CPointer<*>?, cbPolicy: UInt, pContext: CPointer<*>?, cbContext: UInt, dwFlags: UInt, dwReserved: UInt): Int = checkHresult(abiIInternetSecurityManager_7(ptr, pwszUrl, dwAction, pPolicy, cbPolicy, pContext, cbContext, dwFlags, dwReserved))
    fun ProcessUrlAction(pwszUrl: CValuesRef<*>?, dwAction: UInt, pPolicy: CValuesRef<*>?, cbPolicy: UInt, pContext: CValuesRef<*>?, cbContext: UInt, dwFlags: UInt, dwReserved: UInt): Int = memScoped { ProcessUrlAction(pwszUrl?.getPointer(this), dwAction, pPolicy?.getPointer(this), cbPolicy, pContext?.getPointer(this), cbContext, dwFlags, dwReserved) }
    fun QueryCustomPolicy(pwszUrl: CPointer<*>?, guidKey: CPointer<*>?, ppPolicy: CPointer<*>?, pcbPolicy: CPointer<*>?, pContext: CPointer<*>?, cbContext: UInt, dwReserved: UInt): Int = checkHresult(abiIInternetSecurityManager_8(ptr, pwszUrl, guidKey, ppPolicy, pcbPolicy, pContext, cbContext, dwReserved))
    fun QueryCustomPolicy(pwszUrl: CValuesRef<*>?, guidKey: CValuesRef<*>?, ppPolicy: CValuesRef<*>?, pcbPolicy: CValuesRef<*>?, pContext: CValuesRef<*>?, cbContext: UInt, dwReserved: UInt): Int = memScoped { QueryCustomPolicy(pwszUrl?.getPointer(this), guidKey?.getPointer(this), ppPolicy?.getPointer(this), pcbPolicy?.getPointer(this), pContext?.getPointer(this), cbContext, dwReserved) }
    fun SetZoneMapping(dwZone: UInt, lpszPattern: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIInternetSecurityManager_9(ptr, dwZone, lpszPattern, dwFlags))
    fun SetZoneMapping(dwZone: UInt, lpszPattern: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SetZoneMapping(dwZone, lpszPattern?.getPointer(this), dwFlags) }
    fun GetZoneMappings(dwZone: UInt, ppenumString: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIInternetSecurityManager_10(ptr, dwZone, ppenumString, dwFlags))
    fun GetZoneMappings(dwZone: UInt, ppenumString: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { GetZoneMappings(dwZone, ppenumString?.getPointer(this), dwFlags) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9eeu, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)
    }
}

interface IInternetSecurityManagerImpl {
    fun SetSecuritySite(pSite: COpaquePointer?): Int
    fun GetSecuritySite(ppSite: COpaquePointer?): Int
    fun MapUrlToZone(pwszUrl: COpaquePointer?, pdwZone: COpaquePointer?, dwFlags: UInt): Int
    fun GetSecurityId(pwszUrl: COpaquePointer?, pbSecurityId: COpaquePointer?, pcbSecurityId: COpaquePointer?, dwReserved: ULong): Int
    fun ProcessUrlAction(pwszUrl: COpaquePointer?, dwAction: UInt, pPolicy: COpaquePointer?, cbPolicy: UInt, pContext: COpaquePointer?, cbContext: UInt, dwFlags: UInt, dwReserved: UInt): Int
    fun QueryCustomPolicy(pwszUrl: COpaquePointer?, guidKey: COpaquePointer?, ppPolicy: COpaquePointer?, pcbPolicy: COpaquePointer?, pContext: COpaquePointer?, cbContext: UInt, dwReserved: UInt): Int
    fun SetZoneMapping(dwZone: UInt, lpszPattern: COpaquePointer?, dwFlags: UInt): Int
    fun GetZoneMappings(dwZone: UInt, ppenumString: COpaquePointer?, dwFlags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9eeu, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79eac9eeu, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInternetSecurityManagerImpl).SetSecuritySite(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInternetSecurityManagerImpl).GetSecuritySite(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IInternetSecurityManagerImpl).MapUrlToZone(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: ULong -> implemented(self) { (it as IInternetSecurityManagerImpl).GetSecurityId(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: UInt, a7: UInt -> implemented(self) { (it as IInternetSecurityManagerImpl).ProcessUrlAction(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: UInt -> implemented(self) { (it as IInternetSecurityManagerImpl).QueryCustomPolicy(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IInternetSecurityManagerImpl).SetZoneMapping(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IInternetSecurityManagerImpl).GetZoneMappings(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIInternetSecurityManagerEx_11(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: UInt, a6: UInt, a7: UInt, a8: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4), a5.toInt(), a6.toInt(), a7.toInt(), address(a8))

open class IInternetSecurityManagerEx(ptr: COpaquePointer) : IInternetSecurityManager(ptr) {
    fun ProcessUrlActionEx(pwszUrl: CPointer<*>?, dwAction: UInt, pPolicy: CPointer<*>?, cbPolicy: UInt, pContext: CPointer<*>?, cbContext: UInt, dwFlags: UInt, dwReserved: UInt, pdwOutFlags: CPointer<*>?): Int = checkHresult(abiIInternetSecurityManagerEx_11(ptr, pwszUrl, dwAction, pPolicy, cbPolicy, pContext, cbContext, dwFlags, dwReserved, pdwOutFlags))
    fun ProcessUrlActionEx(pwszUrl: CValuesRef<*>?, dwAction: UInt, pPolicy: CValuesRef<*>?, cbPolicy: UInt, pContext: CValuesRef<*>?, cbContext: UInt, dwFlags: UInt, dwReserved: UInt, pdwOutFlags: CValuesRef<*>?): Int = memScoped { ProcessUrlActionEx(pwszUrl?.getPointer(this), dwAction, pPolicy?.getPointer(this), cbPolicy, pContext?.getPointer(this), cbContext, dwFlags, dwReserved, pdwOutFlags?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf164edf1u, 0xcc7cu, 0x4f0du, 0x9a9434222625c393uL)
    }
}

interface IInternetSecurityManagerExImpl : IInternetSecurityManagerImpl {
    fun ProcessUrlActionEx(pwszUrl: COpaquePointer?, dwAction: UInt, pPolicy: COpaquePointer?, cbPolicy: UInt, pContext: COpaquePointer?, cbContext: UInt, dwFlags: UInt, dwReserved: UInt, pdwOutFlags: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf164edf1u, 0xcc7cu, 0x4f0du, 0x9a9434222625c393uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf164edf1u, 0xcc7cu, 0x4f0du, 0x9a9434222625c393uL), guidOf(0x79eac9eeu, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInternetSecurityManagerExImpl).SetSecuritySite(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInternetSecurityManagerExImpl).GetSecuritySite(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IInternetSecurityManagerExImpl).MapUrlToZone(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: ULong -> implemented(self) { (it as IInternetSecurityManagerExImpl).GetSecurityId(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: UInt, a7: UInt -> implemented(self) { (it as IInternetSecurityManagerExImpl).ProcessUrlAction(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: UInt -> implemented(self) { (it as IInternetSecurityManagerExImpl).QueryCustomPolicy(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IInternetSecurityManagerExImpl).SetZoneMapping(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IInternetSecurityManagerExImpl).GetZoneMappings(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: UInt, a7: UInt, a8: COpaquePointer? -> implemented(self) { (it as IInternetSecurityManagerExImpl).ProcessUrlActionEx(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
            ))
        }
    }
}

private fun abiIInternetSecurityManagerEx2_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIInternetSecurityManagerEx2_13(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: UInt, a6: UInt, a7: ULong, a8: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4), a5.toInt(), a6.toInt(), a7.toLong(), address(a8))

private fun abiIInternetSecurityManagerEx2_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: ULong): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toLong())

private fun abiIInternetSecurityManagerEx2_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: ULong): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5.toInt(), a6.toLong())

open class IInternetSecurityManagerEx2(ptr: COpaquePointer) : IInternetSecurityManagerEx(ptr) {
    fun MapUrlToZoneEx2(pUri: CPointer<*>?, pdwZone: CPointer<*>?, dwFlags: UInt, ppwszMappedUrl: CPointer<*>?, pdwOutFlags: CPointer<*>?): Int = checkHresult(abiIInternetSecurityManagerEx2_12(ptr, pUri, pdwZone, dwFlags, ppwszMappedUrl, pdwOutFlags))
    fun MapUrlToZoneEx2(pUri: CValuesRef<*>?, pdwZone: CValuesRef<*>?, dwFlags: UInt, ppwszMappedUrl: CValuesRef<*>?, pdwOutFlags: CValuesRef<*>?): Int = memScoped { MapUrlToZoneEx2(pUri?.getPointer(this), pdwZone?.getPointer(this), dwFlags, ppwszMappedUrl?.getPointer(this), pdwOutFlags?.getPointer(this)) }
    fun ProcessUrlActionEx2(pUri: CPointer<*>?, dwAction: UInt, pPolicy: CPointer<*>?, cbPolicy: UInt, pContext: CPointer<*>?, cbContext: UInt, dwFlags: UInt, dwReserved: ULong, pdwOutFlags: CPointer<*>?): Int = checkHresult(abiIInternetSecurityManagerEx2_13(ptr, pUri, dwAction, pPolicy, cbPolicy, pContext, cbContext, dwFlags, dwReserved, pdwOutFlags))
    fun ProcessUrlActionEx2(pUri: CValuesRef<*>?, dwAction: UInt, pPolicy: CValuesRef<*>?, cbPolicy: UInt, pContext: CValuesRef<*>?, cbContext: UInt, dwFlags: UInt, dwReserved: ULong, pdwOutFlags: CValuesRef<*>?): Int = memScoped { ProcessUrlActionEx2(pUri?.getPointer(this), dwAction, pPolicy?.getPointer(this), cbPolicy, pContext?.getPointer(this), cbContext, dwFlags, dwReserved, pdwOutFlags?.getPointer(this)) }
    fun GetSecurityIdEx2(pUri: CPointer<*>?, pbSecurityId: CPointer<*>?, pcbSecurityId: CPointer<*>?, dwReserved: ULong): Int = checkHresult(abiIInternetSecurityManagerEx2_14(ptr, pUri, pbSecurityId, pcbSecurityId, dwReserved))
    fun GetSecurityIdEx2(pUri: CValuesRef<*>?, pbSecurityId: CValuesRef<*>?, pcbSecurityId: CValuesRef<*>?, dwReserved: ULong): Int = memScoped { GetSecurityIdEx2(pUri?.getPointer(this), pbSecurityId?.getPointer(this), pcbSecurityId?.getPointer(this), dwReserved) }
    fun QueryCustomPolicyEx2(pUri: CPointer<*>?, guidKey: CPointer<*>?, ppPolicy: CPointer<*>?, pcbPolicy: CPointer<*>?, pContext: CPointer<*>?, cbContext: UInt, dwReserved: ULong): Int = checkHresult(abiIInternetSecurityManagerEx2_15(ptr, pUri, guidKey, ppPolicy, pcbPolicy, pContext, cbContext, dwReserved))
    fun QueryCustomPolicyEx2(pUri: CValuesRef<*>?, guidKey: CValuesRef<*>?, ppPolicy: CValuesRef<*>?, pcbPolicy: CValuesRef<*>?, pContext: CValuesRef<*>?, cbContext: UInt, dwReserved: ULong): Int = memScoped { QueryCustomPolicyEx2(pUri?.getPointer(this), guidKey?.getPointer(this), ppPolicy?.getPointer(this), pcbPolicy?.getPointer(this), pContext?.getPointer(this), cbContext, dwReserved) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1e50292u, 0xa795u, 0x4117u, 0x8e092b560a72ac60uL)
    }
}

interface IInternetSecurityManagerEx2Impl : IInternetSecurityManagerExImpl {
    fun MapUrlToZoneEx2(pUri: COpaquePointer?, pdwZone: COpaquePointer?, dwFlags: UInt, ppwszMappedUrl: COpaquePointer?, pdwOutFlags: COpaquePointer?): Int
    fun ProcessUrlActionEx2(pUri: COpaquePointer?, dwAction: UInt, pPolicy: COpaquePointer?, cbPolicy: UInt, pContext: COpaquePointer?, cbContext: UInt, dwFlags: UInt, dwReserved: ULong, pdwOutFlags: COpaquePointer?): Int
    fun GetSecurityIdEx2(pUri: COpaquePointer?, pbSecurityId: COpaquePointer?, pcbSecurityId: COpaquePointer?, dwReserved: ULong): Int
    fun QueryCustomPolicyEx2(pUri: COpaquePointer?, guidKey: COpaquePointer?, ppPolicy: COpaquePointer?, pcbPolicy: COpaquePointer?, pContext: COpaquePointer?, cbContext: UInt, dwReserved: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1e50292u, 0xa795u, 0x4117u, 0x8e092b560a72ac60uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf1e50292u, 0xa795u, 0x4117u, 0x8e092b560a72ac60uL), guidOf(0xf164edf1u, 0xcc7cu, 0x4f0du, 0x9a9434222625c393uL), guidOf(0x79eac9eeu, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInternetSecurityManagerEx2Impl).SetSecuritySite(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInternetSecurityManagerEx2Impl).GetSecuritySite(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IInternetSecurityManagerEx2Impl).MapUrlToZone(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: ULong -> implemented(self) { (it as IInternetSecurityManagerEx2Impl).GetSecurityId(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: UInt, a7: UInt -> implemented(self) { (it as IInternetSecurityManagerEx2Impl).ProcessUrlAction(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: UInt -> implemented(self) { (it as IInternetSecurityManagerEx2Impl).QueryCustomPolicy(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IInternetSecurityManagerEx2Impl).SetZoneMapping(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IInternetSecurityManagerEx2Impl).GetZoneMappings(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: UInt, a7: UInt, a8: COpaquePointer? -> implemented(self) { (it as IInternetSecurityManagerEx2Impl).ProcessUrlActionEx(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IInternetSecurityManagerEx2Impl).MapUrlToZoneEx2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: UInt, a7: ULong, a8: COpaquePointer? -> implemented(self) { (it as IInternetSecurityManagerEx2Impl).ProcessUrlActionEx2(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: ULong -> implemented(self) { (it as IInternetSecurityManagerEx2Impl).GetSecurityIdEx2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: ULong -> implemented(self) { (it as IInternetSecurityManagerEx2Impl).QueryCustomPolicyEx2(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiIInternetSecurityMgrSite_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInternetSecurityMgrSite_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IInternetSecurityMgrSite(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetWindow(phwnd: CPointer<*>?): Int = checkHresult(abiIInternetSecurityMgrSite_3(ptr, phwnd))
    fun GetWindow(phwnd: CValuesRef<*>?): Int = memScoped { GetWindow(phwnd?.getPointer(this)) }
    fun EnableModeless(fEnable: Int): Int = checkHresult(abiIInternetSecurityMgrSite_4(ptr, fEnable))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9edu, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)
    }
}

interface IInternetSecurityMgrSiteImpl {
    fun GetWindow(phwnd: COpaquePointer?): Int
    fun EnableModeless(fEnable: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9edu, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79eac9edu, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInternetSecurityMgrSiteImpl).GetWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInternetSecurityMgrSiteImpl).EnableModeless(a0) } },
            ))
        }
    }
}

private fun abiIInternetSession_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4), a5.toInt())

private fun abiIInternetSession_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInternetSession_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIInternetSession_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInternetSession_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5.toInt())

private fun abiIInternetSession_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), a3.toInt())

private fun abiIInternetSession_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt())

open class IInternetSession(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RegisterNameSpace(pCF: CPointer<*>?, rclsid: CPointer<*>?, pwzProtocol: CPointer<*>?, cPatterns: UInt, ppwzPatterns: CPointer<*>?, dwReserved: UInt): Int = checkHresult(abiIInternetSession_3(ptr, pCF, rclsid, pwzProtocol, cPatterns, ppwzPatterns, dwReserved))
    fun RegisterNameSpace(pCF: CValuesRef<*>?, rclsid: CValuesRef<*>?, pwzProtocol: CValuesRef<*>?, cPatterns: UInt, ppwzPatterns: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { RegisterNameSpace(pCF?.getPointer(this), rclsid?.getPointer(this), pwzProtocol?.getPointer(this), cPatterns, ppwzPatterns?.getPointer(this), dwReserved) }
    fun UnregisterNameSpace(pCF: CPointer<*>?, pszProtocol: CPointer<*>?): Int = checkHresult(abiIInternetSession_4(ptr, pCF, pszProtocol))
    fun UnregisterNameSpace(pCF: CValuesRef<*>?, pszProtocol: CValuesRef<*>?): Int = memScoped { UnregisterNameSpace(pCF?.getPointer(this), pszProtocol?.getPointer(this)) }
    fun RegisterMimeFilter(pCF: CPointer<*>?, rclsid: CPointer<*>?, pwzType: CPointer<*>?): Int = checkHresult(abiIInternetSession_5(ptr, pCF, rclsid, pwzType))
    fun RegisterMimeFilter(pCF: CValuesRef<*>?, rclsid: CValuesRef<*>?, pwzType: CValuesRef<*>?): Int = memScoped { RegisterMimeFilter(pCF?.getPointer(this), rclsid?.getPointer(this), pwzType?.getPointer(this)) }
    fun UnregisterMimeFilter(pCF: CPointer<*>?, pwzType: CPointer<*>?): Int = checkHresult(abiIInternetSession_6(ptr, pCF, pwzType))
    fun UnregisterMimeFilter(pCF: CValuesRef<*>?, pwzType: CValuesRef<*>?): Int = memScoped { UnregisterMimeFilter(pCF?.getPointer(this), pwzType?.getPointer(this)) }
    fun CreateBinding(pBC: CPointer<*>?, szUrl: CPointer<*>?, pUnkOuter: CPointer<*>?, ppUnk: CPointer<*>?, ppOInetProt: CPointer<*>?, dwOption: UInt): Int = checkHresult(abiIInternetSession_7(ptr, pBC, szUrl, pUnkOuter, ppUnk, ppOInetProt, dwOption))
    fun CreateBinding(pBC: CValuesRef<*>?, szUrl: CValuesRef<*>?, pUnkOuter: CValuesRef<*>?, ppUnk: CValuesRef<*>?, ppOInetProt: CValuesRef<*>?, dwOption: UInt): Int = memScoped { CreateBinding(pBC?.getPointer(this), szUrl?.getPointer(this), pUnkOuter?.getPointer(this), ppUnk?.getPointer(this), ppOInetProt?.getPointer(this), dwOption) }
    fun SetSessionOption(dwOption: UInt, pBuffer: CPointer<*>?, dwBufferLength: UInt, dwReserved: UInt): Int = checkHresult(abiIInternetSession_8(ptr, dwOption, pBuffer, dwBufferLength, dwReserved))
    fun SetSessionOption(dwOption: UInt, pBuffer: CValuesRef<*>?, dwBufferLength: UInt, dwReserved: UInt): Int = memScoped { SetSessionOption(dwOption, pBuffer?.getPointer(this), dwBufferLength, dwReserved) }
    fun GetSessionOption(dwOption: UInt, pBuffer: CPointer<*>?, pdwBufferLength: CPointer<*>?, dwReserved: UInt): Int = checkHresult(abiIInternetSession_9(ptr, dwOption, pBuffer, pdwBufferLength, dwReserved))
    fun GetSessionOption(dwOption: UInt, pBuffer: CValuesRef<*>?, pdwBufferLength: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { GetSessionOption(dwOption, pBuffer?.getPointer(this), pdwBufferLength?.getPointer(this), dwReserved) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9e7u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)
    }
}

interface IInternetSessionImpl {
    fun RegisterNameSpace(pCF: COpaquePointer?, rclsid: COpaquePointer?, pwzProtocol: COpaquePointer?, cPatterns: UInt, ppwzPatterns: COpaquePointer?, dwReserved: UInt): Int
    fun UnregisterNameSpace(pCF: COpaquePointer?, pszProtocol: COpaquePointer?): Int
    fun RegisterMimeFilter(pCF: COpaquePointer?, rclsid: COpaquePointer?, pwzType: COpaquePointer?): Int
    fun UnregisterMimeFilter(pCF: COpaquePointer?, pwzType: COpaquePointer?): Int
    fun CreateBinding(pBC: COpaquePointer?, szUrl: COpaquePointer?, pUnkOuter: COpaquePointer?, ppUnk: COpaquePointer?, ppOInetProt: COpaquePointer?, dwOption: UInt): Int
    fun SetSessionOption(dwOption: UInt, pBuffer: COpaquePointer?, dwBufferLength: UInt, dwReserved: UInt): Int
    fun GetSessionOption(dwOption: UInt, pBuffer: COpaquePointer?, pdwBufferLength: COpaquePointer?, dwReserved: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9e7u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79eac9e7u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as IInternetSessionImpl).RegisterNameSpace(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IInternetSessionImpl).UnregisterNameSpace(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IInternetSessionImpl).RegisterMimeFilter(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IInternetSessionImpl).UnregisterMimeFilter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as IInternetSessionImpl).CreateBinding(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: UInt -> implemented(self) { (it as IInternetSessionImpl).SetSessionOption(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IInternetSessionImpl).GetSessionOption(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIInternetThreadSwitch_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIInternetThreadSwitch_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IInternetThreadSwitch(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Prepare(): Int = checkHresult(abiIInternetThreadSwitch_3(ptr))
    fun Continue(): Int = checkHresult(abiIInternetThreadSwitch_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9e8u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)
    }
}

interface IInternetThreadSwitchImpl {
    fun Prepare(): Int
    fun Continue(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9e8u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79eac9e8u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IInternetThreadSwitchImpl).Prepare() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IInternetThreadSwitchImpl).Continue() } },
            ))
        }
    }
}

private fun abiIInternetZoneManager_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIInternetZoneManager_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIInternetZoneManager_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), a4)

private fun abiIInternetZoneManager_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt(), a4)

private fun abiIInternetZoneManager_7(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), a3.toInt(), a4)

private fun abiIInternetZoneManager_8(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), a3.toInt(), a4)

private fun abiIInternetZoneManager_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), a4.toInt())

private fun abiIInternetZoneManager_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt())

private fun abiIInternetZoneManager_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIInternetZoneManager_12(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIInternetZoneManager_13(self: COpaquePointer?, a0: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInternetZoneManager_14(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt())

open class IInternetZoneManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetZoneAttributes(dwZone: UInt, pZoneAttributes: CPointer<*>?): Int = checkHresult(abiIInternetZoneManager_3(ptr, dwZone, pZoneAttributes))
    fun GetZoneAttributes(dwZone: UInt, pZoneAttributes: CValuesRef<*>?): Int = memScoped { GetZoneAttributes(dwZone, pZoneAttributes?.getPointer(this)) }
    fun SetZoneAttributes(dwZone: UInt, pZoneAttributes: CPointer<*>?): Int = checkHresult(abiIInternetZoneManager_4(ptr, dwZone, pZoneAttributes))
    fun SetZoneAttributes(dwZone: UInt, pZoneAttributes: CValuesRef<*>?): Int = memScoped { SetZoneAttributes(dwZone, pZoneAttributes?.getPointer(this)) }
    fun GetZoneCustomPolicy(dwZone: UInt, guidKey: CPointer<*>?, ppPolicy: CPointer<*>?, pcbPolicy: CPointer<*>?, urlZoneReg: Int): Int = checkHresult(abiIInternetZoneManager_5(ptr, dwZone, guidKey, ppPolicy, pcbPolicy, urlZoneReg))
    fun GetZoneCustomPolicy(dwZone: UInt, guidKey: CValuesRef<*>?, ppPolicy: CValuesRef<*>?, pcbPolicy: CValuesRef<*>?, urlZoneReg: Int): Int = memScoped { GetZoneCustomPolicy(dwZone, guidKey?.getPointer(this), ppPolicy?.getPointer(this), pcbPolicy?.getPointer(this), urlZoneReg) }
    fun SetZoneCustomPolicy(dwZone: UInt, guidKey: CPointer<*>?, pPolicy: CPointer<*>?, cbPolicy: UInt, urlZoneReg: Int): Int = checkHresult(abiIInternetZoneManager_6(ptr, dwZone, guidKey, pPolicy, cbPolicy, urlZoneReg))
    fun SetZoneCustomPolicy(dwZone: UInt, guidKey: CValuesRef<*>?, pPolicy: CValuesRef<*>?, cbPolicy: UInt, urlZoneReg: Int): Int = memScoped { SetZoneCustomPolicy(dwZone, guidKey?.getPointer(this), pPolicy?.getPointer(this), cbPolicy, urlZoneReg) }
    fun GetZoneActionPolicy(dwZone: UInt, dwAction: UInt, pPolicy: CPointer<*>?, cbPolicy: UInt, urlZoneReg: Int): Int = checkHresult(abiIInternetZoneManager_7(ptr, dwZone, dwAction, pPolicy, cbPolicy, urlZoneReg))
    fun GetZoneActionPolicy(dwZone: UInt, dwAction: UInt, pPolicy: CValuesRef<*>?, cbPolicy: UInt, urlZoneReg: Int): Int = memScoped { GetZoneActionPolicy(dwZone, dwAction, pPolicy?.getPointer(this), cbPolicy, urlZoneReg) }
    fun SetZoneActionPolicy(dwZone: UInt, dwAction: UInt, pPolicy: CPointer<*>?, cbPolicy: UInt, urlZoneReg: Int): Int = checkHresult(abiIInternetZoneManager_8(ptr, dwZone, dwAction, pPolicy, cbPolicy, urlZoneReg))
    fun SetZoneActionPolicy(dwZone: UInt, dwAction: UInt, pPolicy: CValuesRef<*>?, cbPolicy: UInt, urlZoneReg: Int): Int = memScoped { SetZoneActionPolicy(dwZone, dwAction, pPolicy?.getPointer(this), cbPolicy, urlZoneReg) }
    fun PromptAction(dwAction: UInt, hwndParent: CPointer<*>?, pwszUrl: CPointer<*>?, pwszText: CPointer<*>?, dwPromptFlags: UInt): Int = checkHresult(abiIInternetZoneManager_9(ptr, dwAction, hwndParent, pwszUrl, pwszText, dwPromptFlags))
    fun PromptAction(dwAction: UInt, hwndParent: CValuesRef<*>?, pwszUrl: CValuesRef<*>?, pwszText: CValuesRef<*>?, dwPromptFlags: UInt): Int = memScoped { PromptAction(dwAction, hwndParent?.getPointer(this), pwszUrl?.getPointer(this), pwszText?.getPointer(this), dwPromptFlags) }
    fun LogAction(dwAction: UInt, pwszUrl: CPointer<*>?, pwszText: CPointer<*>?, dwLogFlags: UInt): Int = checkHresult(abiIInternetZoneManager_10(ptr, dwAction, pwszUrl, pwszText, dwLogFlags))
    fun LogAction(dwAction: UInt, pwszUrl: CValuesRef<*>?, pwszText: CValuesRef<*>?, dwLogFlags: UInt): Int = memScoped { LogAction(dwAction, pwszUrl?.getPointer(this), pwszText?.getPointer(this), dwLogFlags) }
    fun CreateZoneEnumerator(pdwEnum: CPointer<*>?, pdwCount: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIInternetZoneManager_11(ptr, pdwEnum, pdwCount, dwFlags))
    fun CreateZoneEnumerator(pdwEnum: CValuesRef<*>?, pdwCount: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { CreateZoneEnumerator(pdwEnum?.getPointer(this), pdwCount?.getPointer(this), dwFlags) }
    fun GetZoneAt(dwEnum: UInt, dwIndex: UInt, pdwZone: CPointer<*>?): Int = checkHresult(abiIInternetZoneManager_12(ptr, dwEnum, dwIndex, pdwZone))
    fun GetZoneAt(dwEnum: UInt, dwIndex: UInt, pdwZone: CValuesRef<*>?): Int = memScoped { GetZoneAt(dwEnum, dwIndex, pdwZone?.getPointer(this)) }
    fun DestroyZoneEnumerator(dwEnum: UInt): Int = checkHresult(abiIInternetZoneManager_13(ptr, dwEnum))
    fun CopyTemplatePoliciesToZone(dwTemplate: UInt, dwZone: UInt, dwReserved: UInt): Int = checkHresult(abiIInternetZoneManager_14(ptr, dwTemplate, dwZone, dwReserved))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9efu, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)
    }
}

interface IInternetZoneManagerImpl {
    fun GetZoneAttributes(dwZone: UInt, pZoneAttributes: COpaquePointer?): Int
    fun SetZoneAttributes(dwZone: UInt, pZoneAttributes: COpaquePointer?): Int
    fun GetZoneCustomPolicy(dwZone: UInt, guidKey: COpaquePointer?, ppPolicy: COpaquePointer?, pcbPolicy: COpaquePointer?, urlZoneReg: Int): Int
    fun SetZoneCustomPolicy(dwZone: UInt, guidKey: COpaquePointer?, pPolicy: COpaquePointer?, cbPolicy: UInt, urlZoneReg: Int): Int
    fun GetZoneActionPolicy(dwZone: UInt, dwAction: UInt, pPolicy: COpaquePointer?, cbPolicy: UInt, urlZoneReg: Int): Int
    fun SetZoneActionPolicy(dwZone: UInt, dwAction: UInt, pPolicy: COpaquePointer?, cbPolicy: UInt, urlZoneReg: Int): Int
    fun PromptAction(dwAction: UInt, hwndParent: COpaquePointer?, pwszUrl: COpaquePointer?, pwszText: COpaquePointer?, dwPromptFlags: UInt): Int
    fun LogAction(dwAction: UInt, pwszUrl: COpaquePointer?, pwszText: COpaquePointer?, dwLogFlags: UInt): Int
    fun CreateZoneEnumerator(pdwEnum: COpaquePointer?, pdwCount: COpaquePointer?, dwFlags: UInt): Int
    fun GetZoneAt(dwEnum: UInt, dwIndex: UInt, pdwZone: COpaquePointer?): Int
    fun DestroyZoneEnumerator(dwEnum: UInt): Int
    fun CopyTemplatePoliciesToZone(dwTemplate: UInt, dwZone: UInt, dwReserved: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9efu, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79eac9efu, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IInternetZoneManagerImpl).GetZoneAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IInternetZoneManagerImpl).SetZoneAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: Int -> implemented(self) { (it as IInternetZoneManagerImpl).GetZoneCustomPolicy(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: Int -> implemented(self) { (it as IInternetZoneManagerImpl).SetZoneCustomPolicy(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: Int -> implemented(self) { (it as IInternetZoneManagerImpl).GetZoneActionPolicy(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: Int -> implemented(self) { (it as IInternetZoneManagerImpl).SetZoneActionPolicy(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as IInternetZoneManagerImpl).PromptAction(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IInternetZoneManagerImpl).LogAction(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IInternetZoneManagerImpl).CreateZoneEnumerator(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInternetZoneManagerImpl).GetZoneAt(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IInternetZoneManagerImpl).DestroyZoneEnumerator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt -> implemented(self) { (it as IInternetZoneManagerImpl).CopyTemplatePoliciesToZone(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIInternetZoneManagerEx_15(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: Int, a5: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Int, Long, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), a3.toInt(), a4, a5.toInt())

private fun abiIInternetZoneManagerEx_16(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: Int, a5: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Int, Long, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), a3.toInt(), a4, a5.toInt())

open class IInternetZoneManagerEx(ptr: COpaquePointer) : IInternetZoneManager(ptr) {
    fun GetZoneActionPolicyEx(dwZone: UInt, dwAction: UInt, pPolicy: CPointer<*>?, cbPolicy: UInt, urlZoneReg: Int, dwFlags: UInt): Int = checkHresult(abiIInternetZoneManagerEx_15(ptr, dwZone, dwAction, pPolicy, cbPolicy, urlZoneReg, dwFlags))
    fun GetZoneActionPolicyEx(dwZone: UInt, dwAction: UInt, pPolicy: CValuesRef<*>?, cbPolicy: UInt, urlZoneReg: Int, dwFlags: UInt): Int = memScoped { GetZoneActionPolicyEx(dwZone, dwAction, pPolicy?.getPointer(this), cbPolicy, urlZoneReg, dwFlags) }
    fun SetZoneActionPolicyEx(dwZone: UInt, dwAction: UInt, pPolicy: CPointer<*>?, cbPolicy: UInt, urlZoneReg: Int, dwFlags: UInt): Int = checkHresult(abiIInternetZoneManagerEx_16(ptr, dwZone, dwAction, pPolicy, cbPolicy, urlZoneReg, dwFlags))
    fun SetZoneActionPolicyEx(dwZone: UInt, dwAction: UInt, pPolicy: CValuesRef<*>?, cbPolicy: UInt, urlZoneReg: Int, dwFlags: UInt): Int = memScoped { SetZoneActionPolicyEx(dwZone, dwAction, pPolicy?.getPointer(this), cbPolicy, urlZoneReg, dwFlags) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa4c23339u, 0x8e06u, 0x431eu, 0x9bf47e711c085648uL)
    }
}

interface IInternetZoneManagerExImpl : IInternetZoneManagerImpl {
    fun GetZoneActionPolicyEx(dwZone: UInt, dwAction: UInt, pPolicy: COpaquePointer?, cbPolicy: UInt, urlZoneReg: Int, dwFlags: UInt): Int
    fun SetZoneActionPolicyEx(dwZone: UInt, dwAction: UInt, pPolicy: COpaquePointer?, cbPolicy: UInt, urlZoneReg: Int, dwFlags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa4c23339u, 0x8e06u, 0x431eu, 0x9bf47e711c085648uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa4c23339u, 0x8e06u, 0x431eu, 0x9bf47e711c085648uL), guidOf(0x79eac9efu, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IInternetZoneManagerExImpl).GetZoneAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IInternetZoneManagerExImpl).SetZoneAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: Int -> implemented(self) { (it as IInternetZoneManagerExImpl).GetZoneCustomPolicy(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: Int -> implemented(self) { (it as IInternetZoneManagerExImpl).SetZoneCustomPolicy(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: Int -> implemented(self) { (it as IInternetZoneManagerExImpl).GetZoneActionPolicy(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: Int -> implemented(self) { (it as IInternetZoneManagerExImpl).SetZoneActionPolicy(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as IInternetZoneManagerExImpl).PromptAction(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IInternetZoneManagerExImpl).LogAction(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IInternetZoneManagerExImpl).CreateZoneEnumerator(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInternetZoneManagerExImpl).GetZoneAt(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IInternetZoneManagerExImpl).DestroyZoneEnumerator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt -> implemented(self) { (it as IInternetZoneManagerExImpl).CopyTemplatePoliciesToZone(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: Int, a5: UInt -> implemented(self) { (it as IInternetZoneManagerExImpl).GetZoneActionPolicyEx(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: Int, a5: UInt -> implemented(self) { (it as IInternetZoneManagerExImpl).SetZoneActionPolicyEx(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIInternetZoneManagerEx2_17(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

private fun abiIInternetZoneManagerEx2_18(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2), address(a3))

private fun abiIInternetZoneManagerEx2_19(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(self), a0, address(a1), address(a2), a3)

private fun abiIInternetZoneManagerEx2_20(self: COpaquePointer?): Int = method(self, 20).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IInternetZoneManagerEx2(ptr: COpaquePointer) : IInternetZoneManagerEx(ptr) {
    fun GetZoneAttributesEx(dwZone: UInt, pZoneAttributes: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIInternetZoneManagerEx2_17(ptr, dwZone, pZoneAttributes, dwFlags))
    fun GetZoneAttributesEx(dwZone: UInt, pZoneAttributes: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { GetZoneAttributesEx(dwZone, pZoneAttributes?.getPointer(this), dwFlags) }
    fun GetZoneSecurityState(dwZoneIndex: UInt, fRespectPolicy: Int, pdwState: CPointer<*>?, pfPolicyEncountered: CPointer<*>?): Int = checkHresult(abiIInternetZoneManagerEx2_18(ptr, dwZoneIndex, fRespectPolicy, pdwState, pfPolicyEncountered))
    fun GetZoneSecurityState(dwZoneIndex: UInt, fRespectPolicy: Int, pdwState: CValuesRef<*>?, pfPolicyEncountered: CValuesRef<*>?): Int = memScoped { GetZoneSecurityState(dwZoneIndex, fRespectPolicy, pdwState?.getPointer(this), pfPolicyEncountered?.getPointer(this)) }
    fun GetIESecurityState(fRespectPolicy: Int, pdwState: CPointer<*>?, pfPolicyEncountered: CPointer<*>?, fNoCache: Int): Int = checkHresult(abiIInternetZoneManagerEx2_19(ptr, fRespectPolicy, pdwState, pfPolicyEncountered, fNoCache))
    fun GetIESecurityState(fRespectPolicy: Int, pdwState: CValuesRef<*>?, pfPolicyEncountered: CValuesRef<*>?, fNoCache: Int): Int = memScoped { GetIESecurityState(fRespectPolicy, pdwState?.getPointer(this), pfPolicyEncountered?.getPointer(this), fNoCache) }
    fun FixUnsecureSettings(): Int = checkHresult(abiIInternetZoneManagerEx2_20(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xedc17559u, 0xdd5du, 0x4846u, 0x8eef8becba5a4abfuL)
    }
}

interface IInternetZoneManagerEx2Impl : IInternetZoneManagerExImpl {
    fun GetZoneAttributesEx(dwZone: UInt, pZoneAttributes: COpaquePointer?, dwFlags: UInt): Int
    fun GetZoneSecurityState(dwZoneIndex: UInt, fRespectPolicy: Int, pdwState: COpaquePointer?, pfPolicyEncountered: COpaquePointer?): Int
    fun GetIESecurityState(fRespectPolicy: Int, pdwState: COpaquePointer?, pfPolicyEncountered: COpaquePointer?, fNoCache: Int): Int
    fun FixUnsecureSettings(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xedc17559u, 0xdd5du, 0x4846u, 0x8eef8becba5a4abfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xedc17559u, 0xdd5du, 0x4846u, 0x8eef8becba5a4abfuL), guidOf(0xa4c23339u, 0x8e06u, 0x431eu, 0x9bf47e711c085648uL), guidOf(0x79eac9efu, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IInternetZoneManagerEx2Impl).GetZoneAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IInternetZoneManagerEx2Impl).SetZoneAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: Int -> implemented(self) { (it as IInternetZoneManagerEx2Impl).GetZoneCustomPolicy(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: Int -> implemented(self) { (it as IInternetZoneManagerEx2Impl).SetZoneCustomPolicy(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: Int -> implemented(self) { (it as IInternetZoneManagerEx2Impl).GetZoneActionPolicy(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: Int -> implemented(self) { (it as IInternetZoneManagerEx2Impl).SetZoneActionPolicy(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as IInternetZoneManagerEx2Impl).PromptAction(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IInternetZoneManagerEx2Impl).LogAction(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IInternetZoneManagerEx2Impl).CreateZoneEnumerator(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInternetZoneManagerEx2Impl).GetZoneAt(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IInternetZoneManagerEx2Impl).DestroyZoneEnumerator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt -> implemented(self) { (it as IInternetZoneManagerEx2Impl).CopyTemplatePoliciesToZone(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: Int, a5: UInt -> implemented(self) { (it as IInternetZoneManagerEx2Impl).GetZoneActionPolicyEx(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: Int, a5: UInt -> implemented(self) { (it as IInternetZoneManagerEx2Impl).SetZoneActionPolicyEx(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IInternetZoneManagerEx2Impl).GetZoneAttributesEx(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IInternetZoneManagerEx2Impl).GetZoneSecurityState(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IInternetZoneManagerEx2Impl).GetIESecurityState(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IInternetZoneManagerEx2Impl).FixUnsecureSettings() } },
            ))
        }
    }
}

private fun abiIMonikerProp_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IMonikerProp(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun PutProperty(mkp: Int, `val`: CPointer<*>?): Int = checkHresult(abiIMonikerProp_3(ptr, mkp, `val`))
    fun PutProperty(mkp: Int, `val`: CValuesRef<*>?): Int = memScoped { PutProperty(mkp, `val`?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa5ca5f7fu, 0x1847u, 0x4d87u, 0x9c5b918509f7511duL)
    }
}

interface IMonikerPropImpl {
    fun PutProperty(mkp: Int, `val`: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa5ca5f7fu, 0x1847u, 0x4d87u, 0x9c5b918509f7511duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa5ca5f7fu, 0x1847u, 0x4d87u, 0x9c5b918509f7511duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IMonikerPropImpl).PutProperty(a0, a1) } },
            ))
        }
    }
}

typealias INET_ZONE_MANAGER_CONSTANTS = Int

const val MAX_ZONE_PATH: Int = 260

const val MAX_ZONE_DESCRIPTION: Int = 200

typealias INTERNETFEATURELIST = Int

const val FEATURE_OBJECT_CACHING: Int = 0

const val FEATURE_ZONE_ELEVATION: Int = 1

const val FEATURE_MIME_HANDLING: Int = 2

const val FEATURE_MIME_SNIFFING: Int = 3

const val FEATURE_WINDOW_RESTRICTIONS: Int = 4

const val FEATURE_WEBOC_POPUPMANAGEMENT: Int = 5

const val FEATURE_BEHAVIORS: Int = 6

const val FEATURE_DISABLE_MK_PROTOCOL: Int = 7

const val FEATURE_LOCALMACHINE_LOCKDOWN: Int = 8

const val FEATURE_SECURITYBAND: Int = 9

const val FEATURE_RESTRICT_ACTIVEXINSTALL: Int = 10

const val FEATURE_VALIDATE_NAVIGATE_URL: Int = 11

const val FEATURE_RESTRICT_FILEDOWNLOAD: Int = 12

const val FEATURE_ADDON_MANAGEMENT: Int = 13

const val FEATURE_PROTOCOL_LOCKDOWN: Int = 14

const val FEATURE_HTTP_USERNAME_PASSWORD_DISABLE: Int = 15

const val FEATURE_SAFE_BINDTOOBJECT: Int = 16

const val FEATURE_UNC_SAVEDFILECHECK: Int = 17

const val FEATURE_GET_URL_DOM_FILEPATH_UNENCODED: Int = 18

const val FEATURE_TABBED_BROWSING: Int = 19

const val FEATURE_SSLUX: Int = 20

const val FEATURE_DISABLE_NAVIGATION_SOUNDS: Int = 21

const val FEATURE_DISABLE_LEGACY_COMPRESSION: Int = 22

const val FEATURE_FORCE_ADDR_AND_STATUS: Int = 23

const val FEATURE_XMLHTTP: Int = 24

const val FEATURE_DISABLE_TELNET_PROTOCOL: Int = 25

const val FEATURE_FEEDS: Int = 26

const val FEATURE_BLOCK_INPUT_PROMPTS: Int = 27

const val FEATURE_ENTRY_COUNT: Int = 28

private fun abiIPersistMoniker_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPersistMoniker_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPersistMoniker_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(self), a0, address(a1), address(a2), a3.toInt())

private fun abiIPersistMoniker_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIPersistMoniker_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPersistMoniker_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPersistMoniker(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetClassID(pClassID: CPointer<*>?): Int = checkHresult(abiIPersistMoniker_3(ptr, pClassID))
    fun GetClassID(pClassID: CValuesRef<*>?): Int = memScoped { GetClassID(pClassID?.getPointer(this)) }
    fun IsDirty(): Int = checkHresult(abiIPersistMoniker_4(ptr))
    fun Load(fFullyAvailable: Int, pimkName: CPointer<*>?, pibc: CPointer<*>?, grfMode: UInt): Int = checkHresult(abiIPersistMoniker_5(ptr, fFullyAvailable, pimkName, pibc, grfMode))
    fun Load(fFullyAvailable: Int, pimkName: CValuesRef<*>?, pibc: CValuesRef<*>?, grfMode: UInt): Int = memScoped { Load(fFullyAvailable, pimkName?.getPointer(this), pibc?.getPointer(this), grfMode) }
    fun Save(pimkName: CPointer<*>?, pbc: CPointer<*>?, fRemember: Int): Int = checkHresult(abiIPersistMoniker_6(ptr, pimkName, pbc, fRemember))
    fun Save(pimkName: CValuesRef<*>?, pbc: CValuesRef<*>?, fRemember: Int): Int = memScoped { Save(pimkName?.getPointer(this), pbc?.getPointer(this), fRemember) }
    fun SaveCompleted(pimkName: CPointer<*>?, pibc: CPointer<*>?): Int = checkHresult(abiIPersistMoniker_7(ptr, pimkName, pibc))
    fun SaveCompleted(pimkName: CValuesRef<*>?, pibc: CValuesRef<*>?): Int = memScoped { SaveCompleted(pimkName?.getPointer(this), pibc?.getPointer(this)) }
    fun GetCurMoniker(ppimkName: CPointer<*>?): Int = checkHresult(abiIPersistMoniker_8(ptr, ppimkName))
    fun GetCurMoniker(ppimkName: CValuesRef<*>?): Int = memScoped { GetCurMoniker(ppimkName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9c9u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)
    }
}

interface IPersistMonikerImpl {
    fun GetClassID(pClassID: COpaquePointer?): Int
    fun IsDirty(): Int
    fun Load(fFullyAvailable: Int, pimkName: COpaquePointer?, pibc: COpaquePointer?, grfMode: UInt): Int
    fun Save(pimkName: COpaquePointer?, pbc: COpaquePointer?, fRemember: Int): Int
    fun SaveCompleted(pimkName: COpaquePointer?, pibc: COpaquePointer?): Int
    fun GetCurMoniker(ppimkName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9c9u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79eac9c9u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPersistMonikerImpl).GetClassID(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPersistMonikerImpl).IsDirty() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IPersistMonikerImpl).Load(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IPersistMonikerImpl).Save(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPersistMonikerImpl).SaveCompleted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPersistMonikerImpl).GetCurMoniker(a0) } },
            ))
        }
    }
}

private fun abiISoftDistExt_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISoftDistExt_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISoftDistExt_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISoftDistExt_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

open class ISoftDistExt(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ProcessSoftDist(szCDFURL: CPointer<*>?, pSoftDistElement: CPointer<*>?, lpsdi: CPointer<*>?): Int = checkHresult(abiISoftDistExt_3(ptr, szCDFURL, pSoftDistElement, lpsdi))
    fun ProcessSoftDist(szCDFURL: CValuesRef<*>?, pSoftDistElement: CValuesRef<*>?, lpsdi: CValuesRef<*>?): Int = memScoped { ProcessSoftDist(szCDFURL?.getPointer(this), pSoftDistElement?.getPointer(this), lpsdi?.getPointer(this)) }
    fun GetFirstCodeBase(szCodeBase: CPointer<*>?, dwMaxSize: CPointer<*>?): Int = checkHresult(abiISoftDistExt_4(ptr, szCodeBase, dwMaxSize))
    fun GetFirstCodeBase(szCodeBase: CValuesRef<*>?, dwMaxSize: CValuesRef<*>?): Int = memScoped { GetFirstCodeBase(szCodeBase?.getPointer(this), dwMaxSize?.getPointer(this)) }
    fun GetNextCodeBase(szCodeBase: CPointer<*>?, dwMaxSize: CPointer<*>?): Int = checkHresult(abiISoftDistExt_5(ptr, szCodeBase, dwMaxSize))
    fun GetNextCodeBase(szCodeBase: CValuesRef<*>?, dwMaxSize: CValuesRef<*>?): Int = memScoped { GetNextCodeBase(szCodeBase?.getPointer(this), dwMaxSize?.getPointer(this)) }
    fun AsyncInstallDistributionUnit(pbc: CPointer<*>?, pvReserved: CPointer<*>?, flags: UInt, lpcbh: CPointer<*>?): Int = checkHresult(abiISoftDistExt_6(ptr, pbc, pvReserved, flags, lpcbh))
    fun AsyncInstallDistributionUnit(pbc: CValuesRef<*>?, pvReserved: CValuesRef<*>?, flags: UInt, lpcbh: CValuesRef<*>?): Int = memScoped { AsyncInstallDistributionUnit(pbc?.getPointer(this), pvReserved?.getPointer(this), flags, lpcbh?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb15b8dc1u, 0xc7e1u, 0x11d0u, 0x868000aa00bdcb71uL)
    }
}

interface ISoftDistExtImpl {
    fun ProcessSoftDist(szCDFURL: COpaquePointer?, pSoftDistElement: COpaquePointer?, lpsdi: COpaquePointer?): Int
    fun GetFirstCodeBase(szCodeBase: COpaquePointer?, dwMaxSize: COpaquePointer?): Int
    fun GetNextCodeBase(szCodeBase: COpaquePointer?, dwMaxSize: COpaquePointer?): Int
    fun AsyncInstallDistributionUnit(pbc: COpaquePointer?, pvReserved: COpaquePointer?, flags: UInt, lpcbh: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb15b8dc1u, 0xc7e1u, 0x11d0u, 0x868000aa00bdcb71uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb15b8dc1u, 0xc7e1u, 0x11d0u, 0x868000aa00bdcb71uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISoftDistExtImpl).ProcessSoftDist(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISoftDistExtImpl).GetFirstCodeBase(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISoftDistExtImpl).GetNextCodeBase(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ISoftDistExtImpl).AsyncInstallDistributionUnit(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIUriBuilderFactory_3(self: COpaquePointer?, a0: UInt, a1: ULong, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), address(a2))

private fun abiIUriBuilderFactory_4(self: COpaquePointer?, a0: UInt, a1: ULong, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), address(a2))

open class IUriBuilderFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateIUriBuilder(dwFlags: UInt, dwReserved: ULong, ppIUriBuilder: CPointer<*>?): Int = checkHresult(abiIUriBuilderFactory_3(ptr, dwFlags, dwReserved, ppIUriBuilder))
    fun CreateIUriBuilder(dwFlags: UInt, dwReserved: ULong, ppIUriBuilder: CValuesRef<*>?): Int = memScoped { CreateIUriBuilder(dwFlags, dwReserved, ppIUriBuilder?.getPointer(this)) }
    fun CreateInitializedIUriBuilder(dwFlags: UInt, dwReserved: ULong, ppIUriBuilder: CPointer<*>?): Int = checkHresult(abiIUriBuilderFactory_4(ptr, dwFlags, dwReserved, ppIUriBuilder))
    fun CreateInitializedIUriBuilder(dwFlags: UInt, dwReserved: ULong, ppIUriBuilder: CValuesRef<*>?): Int = memScoped { CreateInitializedIUriBuilder(dwFlags, dwReserved, ppIUriBuilder?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe982ce48u, 0xb96u, 0x440cu, 0xbc370c869b27a29euL)
    }
}

interface IUriBuilderFactoryImpl {
    fun CreateIUriBuilder(dwFlags: UInt, dwReserved: ULong, ppIUriBuilder: COpaquePointer?): Int
    fun CreateInitializedIUriBuilder(dwFlags: UInt, dwReserved: ULong, ppIUriBuilder: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe982ce48u, 0xb96u, 0x440cu, 0xbc370c869b27a29euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe982ce48u, 0xb96u, 0x440cu, 0xbc370c869b27a29euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as IUriBuilderFactoryImpl).CreateIUriBuilder(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as IUriBuilderFactoryImpl).CreateInitializedIUriBuilder(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIUriContainer_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUriContainer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetIUri(ppIUri: CPointer<*>?): Int = checkHresult(abiIUriContainer_3(ptr, ppIUri))
    fun GetIUri(ppIUri: CValuesRef<*>?): Int = memScoped { GetIUri(ppIUri?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa158a630u, 0xed6fu, 0x45fbu, 0xb987f68676f57752uL)
    }
}

interface IUriContainerImpl {
    fun GetIUri(ppIUri: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa158a630u, 0xed6fu, 0x45fbu, 0xb987f68676f57752uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa158a630u, 0xed6fu, 0x45fbu, 0xb987f68676f57752uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUriContainerImpl).GetIUri(a0) } },
            ))
        }
    }
}

private fun abiIWinInetCacheHints_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

open class IWinInetCacheHints(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetCacheExtension(pwzExt: CPointer<*>?, pszCacheFile: CPointer<*>?, pcbCacheFile: CPointer<*>?, pdwWinInetError: CPointer<*>?, pdwReserved: CPointer<*>?): Int = checkHresult(abiIWinInetCacheHints_3(ptr, pwzExt, pszCacheFile, pcbCacheFile, pdwWinInetError, pdwReserved))
    fun SetCacheExtension(pwzExt: CValuesRef<*>?, pszCacheFile: CValuesRef<*>?, pcbCacheFile: CValuesRef<*>?, pdwWinInetError: CValuesRef<*>?, pdwReserved: CValuesRef<*>?): Int = memScoped { SetCacheExtension(pwzExt?.getPointer(this), pszCacheFile?.getPointer(this), pcbCacheFile?.getPointer(this), pdwWinInetError?.getPointer(this), pdwReserved?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdd1ec3b3u, 0x8391u, 0x4fdbu, 0xa9e6347c3caaa7dduL)
    }
}

interface IWinInetCacheHintsImpl {
    fun SetCacheExtension(pwzExt: COpaquePointer?, pszCacheFile: COpaquePointer?, pcbCacheFile: COpaquePointer?, pdwWinInetError: COpaquePointer?, pdwReserved: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdd1ec3b3u, 0x8391u, 0x4fdbu, 0xa9e6347c3caaa7dduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdd1ec3b3u, 0x8391u, 0x4fdbu, 0xa9e6347c3caaa7dduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWinInetCacheHintsImpl).SetCacheExtension(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIWinInetCacheHints2_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

open class IWinInetCacheHints2(ptr: COpaquePointer) : IWinInetCacheHints(ptr) {
    fun SetCacheExtension2(pwzExt: CPointer<*>?, pwzCacheFile: CPointer<*>?, pcchCacheFile: CPointer<*>?, pdwWinInetError: CPointer<*>?, pdwReserved: CPointer<*>?): Int = checkHresult(abiIWinInetCacheHints2_4(ptr, pwzExt, pwzCacheFile, pcchCacheFile, pdwWinInetError, pdwReserved))
    fun SetCacheExtension2(pwzExt: CValuesRef<*>?, pwzCacheFile: CValuesRef<*>?, pcchCacheFile: CValuesRef<*>?, pdwWinInetError: CValuesRef<*>?, pdwReserved: CValuesRef<*>?): Int = memScoped { SetCacheExtension2(pwzExt?.getPointer(this), pwzCacheFile?.getPointer(this), pcchCacheFile?.getPointer(this), pdwWinInetError?.getPointer(this), pdwReserved?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7857aeacu, 0xd31fu, 0x49bfu, 0x884edd46df36780auL)
    }
}

interface IWinInetCacheHints2Impl : IWinInetCacheHintsImpl {
    fun SetCacheExtension2(pwzExt: COpaquePointer?, pwzCacheFile: COpaquePointer?, pcchCacheFile: COpaquePointer?, pdwWinInetError: COpaquePointer?, pdwReserved: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7857aeacu, 0xd31fu, 0x49bfu, 0x884edd46df36780auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7857aeacu, 0xd31fu, 0x49bfu, 0x884edd46df36780auL), guidOf(0xdd1ec3b3u, 0x8391u, 0x4fdbu, 0xa9e6347c3caaa7dduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWinInetCacheHints2Impl).SetCacheExtension(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWinInetCacheHints2Impl).SetCacheExtension2(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIWinInetFileStream_3(self: COpaquePointer?, a0: ULong, a1: ULong): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong())

private fun abiIWinInetFileStream_4(self: COpaquePointer?, a0: ULong): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

open class IWinInetFileStream(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetHandleForUnlock(hWinInetLockHandle: ULong, dwReserved: ULong): Int = checkHresult(abiIWinInetFileStream_3(ptr, hWinInetLockHandle, dwReserved))
    fun SetDeleteFile(dwReserved: ULong): Int = checkHresult(abiIWinInetFileStream_4(ptr, dwReserved))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf134c4b7u, 0xb1f8u, 0x4e75u, 0xb88674b90943becbuL)
    }
}

interface IWinInetFileStreamImpl {
    fun SetHandleForUnlock(hWinInetLockHandle: ULong, dwReserved: ULong): Int
    fun SetDeleteFile(dwReserved: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf134c4b7u, 0xb1f8u, 0x4e75u, 0xb88674b90943becbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf134c4b7u, 0xb1f8u, 0x4e75u, 0xb88674b90943becbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as IWinInetFileStreamImpl).SetHandleForUnlock(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IWinInetFileStreamImpl).SetDeleteFile(a0) } },
            ))
        }
    }
}

private fun abiIWinInetHttpInfo_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4))

open class IWinInetHttpInfo(ptr: COpaquePointer) : IWinInetInfo(ptr) {
    fun QueryInfo(dwOption: UInt, pBuffer: CPointer<*>?, pcbBuf: CPointer<*>?, pdwFlags: CPointer<*>?, pdwReserved: CPointer<*>?): Int = checkHresult(abiIWinInetHttpInfo_4(ptr, dwOption, pBuffer, pcbBuf, pdwFlags, pdwReserved))
    fun QueryInfo(dwOption: UInt, pBuffer: CValuesRef<*>?, pcbBuf: CValuesRef<*>?, pdwFlags: CValuesRef<*>?, pdwReserved: CValuesRef<*>?): Int = memScoped { QueryInfo(dwOption, pBuffer?.getPointer(this), pcbBuf?.getPointer(this), pdwFlags?.getPointer(this), pdwReserved?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9d8u, 0xbafau, 0x11ceu, 0x8c8200aa004ba90buL)
    }
}

interface IWinInetHttpInfoImpl : IWinInetInfoImpl {
    fun QueryInfo(dwOption: UInt, pBuffer: COpaquePointer?, pcbBuf: COpaquePointer?, pdwFlags: COpaquePointer?, pdwReserved: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9d8u, 0xbafau, 0x11ceu, 0x8c8200aa004ba90buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79eac9d8u, 0xbafau, 0x11ceu, 0x8c8200aa004ba90buL), guidOf(0x79eac9d6u, 0xbafau, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWinInetHttpInfoImpl).QueryOption(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWinInetHttpInfoImpl).QueryInfo(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIWinInetHttpTimeouts_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IWinInetHttpTimeouts(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetRequestTimeouts(pdwConnectTimeout: CPointer<*>?, pdwSendTimeout: CPointer<*>?, pdwReceiveTimeout: CPointer<*>?): Int = checkHresult(abiIWinInetHttpTimeouts_3(ptr, pdwConnectTimeout, pdwSendTimeout, pdwReceiveTimeout))
    fun GetRequestTimeouts(pdwConnectTimeout: CValuesRef<*>?, pdwSendTimeout: CValuesRef<*>?, pdwReceiveTimeout: CValuesRef<*>?): Int = memScoped { GetRequestTimeouts(pdwConnectTimeout?.getPointer(this), pdwSendTimeout?.getPointer(this), pdwReceiveTimeout?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf286fa56u, 0xc1fdu, 0x4270u, 0x8e67b3eb790a81e8uL)
    }
}

interface IWinInetHttpTimeoutsImpl {
    fun GetRequestTimeouts(pdwConnectTimeout: COpaquePointer?, pdwSendTimeout: COpaquePointer?, pdwReceiveTimeout: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf286fa56u, 0xc1fdu, 0x4270u, 0x8e67b3eb790a81e8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf286fa56u, 0xc1fdu, 0x4270u, 0x8e67b3eb790a81e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWinInetHttpTimeoutsImpl).GetRequestTimeouts(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWinInetInfo_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IWinInetInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QueryOption(dwOption: UInt, pBuffer: CPointer<*>?, pcbBuf: CPointer<*>?): Int = checkHresult(abiIWinInetInfo_3(ptr, dwOption, pBuffer, pcbBuf))
    fun QueryOption(dwOption: UInt, pBuffer: CValuesRef<*>?, pcbBuf: CValuesRef<*>?): Int = memScoped { QueryOption(dwOption, pBuffer?.getPointer(this), pcbBuf?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9d6u, 0xbafau, 0x11ceu, 0x8c8200aa004ba90buL)
    }
}

interface IWinInetInfoImpl {
    fun QueryOption(dwOption: UInt, pBuffer: COpaquePointer?, pcbBuf: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9d6u, 0xbafau, 0x11ceu, 0x8c8200aa004ba90buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79eac9d6u, 0xbafau, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWinInetInfoImpl).QueryOption(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWindowForBindingUI_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWindowForBindingUI(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetWindow(rguidReason: CPointer<*>?, phwnd: CPointer<*>?): Int = checkHresult(abiIWindowForBindingUI_3(ptr, rguidReason, phwnd))
    fun GetWindow(rguidReason: CValuesRef<*>?, phwnd: CValuesRef<*>?): Int = memScoped { GetWindow(rguidReason?.getPointer(this), phwnd?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9d5u, 0xbafau, 0x11ceu, 0x8c8200aa004ba90buL)
    }
}

interface IWindowForBindingUIImpl {
    fun GetWindow(rguidReason: COpaquePointer?, phwnd: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9d5u, 0xbafau, 0x11ceu, 0x8c8200aa004ba90buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79eac9d5u, 0xbafau, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWindowForBindingUIImpl).GetWindow(a0, a1) } },
            ))
        }
    }
}

private fun abiIWrappedProtocol_3(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong())

open class IWrappedProtocol(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetWrapperCode(pnCode: CPointer<*>?, dwReserved: ULong): Int = checkHresult(abiIWrappedProtocol_3(ptr, pnCode, dwReserved))
    fun GetWrapperCode(pnCode: CValuesRef<*>?, dwReserved: ULong): Int = memScoped { GetWrapperCode(pnCode?.getPointer(this), dwReserved) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x53c84785u, 0x8425u, 0x4dc5u, 0x971be58d9c19f9b6uL)
    }
}

interface IWrappedProtocolImpl {
    fun GetWrapperCode(pnCode: COpaquePointer?, dwReserved: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x53c84785u, 0x8425u, 0x4dc5u, 0x971be58d9c19f9b6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x53c84785u, 0x8425u, 0x4dc5u, 0x971be58d9c19f9b6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong -> implemented(self) { (it as IWrappedProtocolImpl).GetWrapperCode(a0, a1) } },
            ))
        }
    }
}

private fun abiIZoneIdentifier_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIZoneIdentifier_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIZoneIdentifier_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IZoneIdentifier(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetId(pdwZone: CPointer<*>?): Int = checkHresult(abiIZoneIdentifier_3(ptr, pdwZone))
    fun GetId(pdwZone: CValuesRef<*>?): Int = memScoped { GetId(pdwZone?.getPointer(this)) }
    fun SetId(dwZone: UInt): Int = checkHresult(abiIZoneIdentifier_4(ptr, dwZone))
    fun Remove(): Int = checkHresult(abiIZoneIdentifier_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd45f185u, 0x1b21u, 0x48e2u, 0x967bead743a8914euL)
    }
}

interface IZoneIdentifierImpl {
    fun GetId(pdwZone: COpaquePointer?): Int
    fun SetId(dwZone: UInt): Int
    fun Remove(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd45f185u, 0x1b21u, 0x48e2u, 0x967bead743a8914euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcd45f185u, 0x1b21u, 0x48e2u, 0x967bead743a8914euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IZoneIdentifierImpl).GetId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IZoneIdentifierImpl).SetId(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IZoneIdentifierImpl).Remove() } },
            ))
        }
    }
}

private fun abiIZoneIdentifier2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIZoneIdentifier2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIZoneIdentifier2_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIZoneIdentifier2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIZoneIdentifier2_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIZoneIdentifier2_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IZoneIdentifier2(ptr: COpaquePointer) : IZoneIdentifier(ptr) {
    fun GetLastWriterPackageFamilyName(packageFamilyName: CPointer<*>?): Int = checkHresult(abiIZoneIdentifier2_6(ptr, packageFamilyName))
    fun GetLastWriterPackageFamilyName(packageFamilyName: CValuesRef<*>?): Int = memScoped { GetLastWriterPackageFamilyName(packageFamilyName?.getPointer(this)) }
    fun SetLastWriterPackageFamilyName(packageFamilyName: CPointer<*>?): Int = checkHresult(abiIZoneIdentifier2_7(ptr, packageFamilyName))
    fun SetLastWriterPackageFamilyName(packageFamilyName: CValuesRef<*>?): Int = memScoped { SetLastWriterPackageFamilyName(packageFamilyName?.getPointer(this)) }
    fun RemoveLastWriterPackageFamilyName(): Int = checkHresult(abiIZoneIdentifier2_8(ptr))
    fun GetAppZoneId(zone: CPointer<*>?): Int = checkHresult(abiIZoneIdentifier2_9(ptr, zone))
    fun GetAppZoneId(zone: CValuesRef<*>?): Int = memScoped { GetAppZoneId(zone?.getPointer(this)) }
    fun SetAppZoneId(zone: UInt): Int = checkHresult(abiIZoneIdentifier2_10(ptr, zone))
    fun RemoveAppZoneId(): Int = checkHresult(abiIZoneIdentifier2_11(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeb5e760cu, 0x9efu, 0x45c0u, 0xb51070830ce31e6auL)
    }
}

interface IZoneIdentifier2Impl : IZoneIdentifierImpl {
    fun GetLastWriterPackageFamilyName(packageFamilyName: COpaquePointer?): Int
    fun SetLastWriterPackageFamilyName(packageFamilyName: COpaquePointer?): Int
    fun RemoveLastWriterPackageFamilyName(): Int
    fun GetAppZoneId(zone: COpaquePointer?): Int
    fun SetAppZoneId(zone: UInt): Int
    fun RemoveAppZoneId(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeb5e760cu, 0x9efu, 0x45c0u, 0xb51070830ce31e6auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeb5e760cu, 0x9efu, 0x45c0u, 0xb51070830ce31e6auL), guidOf(0xcd45f185u, 0x1b21u, 0x48e2u, 0x967bead743a8914euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IZoneIdentifier2Impl).GetId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IZoneIdentifier2Impl).SetId(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IZoneIdentifier2Impl).Remove() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IZoneIdentifier2Impl).GetLastWriterPackageFamilyName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IZoneIdentifier2Impl).SetLastWriterPackageFamilyName(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IZoneIdentifier2Impl).RemoveLastWriterPackageFamilyName() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IZoneIdentifier2Impl).GetAppZoneId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IZoneIdentifier2Impl).SetAppZoneId(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IZoneIdentifier2Impl).RemoveAppZoneId() } },
            ))
        }
    }
}

typealias MONIKERPROPERTY = Int

const val MIMETYPEPROP: Int = 0

const val USE_SRC_URL: Int = 1

const val CLASSIDPROP: Int = 2

const val TRUSTEDDOWNLOADPROP: Int = 3

const val POPUPLEVELPROP: Int = 4

typealias OIBDG_FLAGS = Int

const val OIBDG_APARTMENTTHREADED: Int = 256

const val OIBDG_DATAONLY: Int = 4096

typealias PARSEACTION = Int

const val PARSE_CANONICALIZE: Int = 1

const val PARSE_FRIENDLY: Int = 2

const val PARSE_SECURITY_URL: Int = 3

const val PARSE_ROOTDOCUMENT: Int = 4

const val PARSE_DOCUMENT: Int = 5

const val PARSE_ANCHOR: Int = 6

const val PARSE_ENCODE_IS_UNESCAPE: Int = 7

const val PARSE_DECODE_IS_ESCAPE: Int = 8

const val PARSE_PATH_FROM_URL: Int = 9

const val PARSE_URL_FROM_PATH: Int = 10

const val PARSE_MIME: Int = 11

const val PARSE_SERVER: Int = 12

const val PARSE_SCHEMA: Int = 13

const val PARSE_SITE: Int = 14

const val PARSE_DOMAIN: Int = 15

const val PARSE_LOCATION: Int = 16

const val PARSE_SECURITY_DOMAIN: Int = 17

const val PARSE_ESCAPE: Int = 18

const val PARSE_UNESCAPE: Int = 19

typealias PI_FLAGS = Int

const val PI_PARSE_URL: Int = 1

const val PI_FILTER_MODE: Int = 2

const val PI_FORCE_ASYNC: Int = 4

const val PI_USE_WORKERTHREAD: Int = 8

const val PI_MIMEVERIFICATION: Int = 16

const val PI_CLSIDLOOKUP: Int = 32

const val PI_DATAPROGRESS: Int = 64

const val PI_SYNCHRONOUS: Int = 128

const val PI_APARTMENTTHREADED: Int = 256

const val PI_CLASSINSTALL: Int = 512

const val PI_PASSONBINDCTX: Int = 8192

const val PI_NOMIMEHANDLER: Int = 32768

const val PI_LOADAPPDIRECT: Int = 16384

const val PD_FORCE_SWITCH: Int = 65536

const val PI_PREFERDEFAULTHANDLER: Int = 131072

class PROTOCOLDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var grfFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwState: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class PROTOCOLFILTERDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pProtocolSink: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pProtocol: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pUnk: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwFilterFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class PROTOCOL_ARGUMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var szMethod: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var szTargetUrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias PSUACTION = Int

const val PSU_DEFAULT: Int = 1

const val PSU_SECURITY_URL_ONLY: Int = 2

typealias PUAF = Int

const val PUAF_DEFAULT: Int = 0

const val PUAF_NOUI: Int = 1

const val PUAF_ISFILE: Int = 2

const val PUAF_WARN_IF_DENIED: Int = 4

const val PUAF_FORCEUI_FOREGROUND: Int = 8

const val PUAF_CHECK_TIFS: Int = 16

const val PUAF_DONTCHECKBOXINDIALOG: Int = 32

const val PUAF_TRUSTED: Int = 64

const val PUAF_ACCEPT_WILDCARD_SCHEME: Int = 128

const val PUAF_ENFORCERESTRICTED: Int = 256

const val PUAF_NOSAVEDFILECHECK: Int = 512

const val PUAF_REQUIRESAVEDFILECHECK: Int = 1024

const val PUAF_DONT_USE_CACHE: Int = 4096

const val PUAF_RESERVED1: Int = 8192

const val PUAF_RESERVED2: Int = 16384

const val PUAF_LMZ_UNLOCKED: Int = 65536

const val PUAF_LMZ_LOCKED: Int = 131072

const val PUAF_DEFAULTZONEPOL: Int = 262144

const val PUAF_NPL_USE_LOCKED_IF_RESTRICTED: Int = 524288

const val PUAF_NOUIIFLOCKED: Int = 1048576

const val PUAF_DRAGPROTOCOLCHECK: Int = 2097152

typealias PUAFOUT = Int

const val PUAFOUT_DEFAULT: Int = 0

const val PUAFOUT_ISLOCKZONEPOLICY: Int = 1

typealias QUERYOPTION = Int

const val QUERY_EXPIRATION_DATE: Int = 1

const val QUERY_TIME_OF_LAST_CHANGE: Int = 2

const val QUERY_CONTENT_ENCODING: Int = 3

const val QUERY_CONTENT_TYPE: Int = 4

const val QUERY_REFRESH: Int = 5

const val QUERY_RECOMBINE: Int = 6

const val QUERY_CAN_NAVIGATE: Int = 7

const val QUERY_USES_NETWORK: Int = 8

const val QUERY_IS_CACHED: Int = 9

const val QUERY_IS_INSTALLEDENTRY: Int = 10

const val QUERY_IS_CACHED_OR_MAPPED: Int = 11

const val QUERY_USES_CACHE: Int = 12

const val QUERY_IS_SECURE: Int = 13

const val QUERY_IS_SAFE: Int = 14

const val QUERY_USES_HISTORYFOLDER: Int = 15

const val QUERY_IS_CACHED_AND_USABLE_OFFLINE: Int = 16

class REMSECURITY_ATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var nLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpSecurityDescriptor: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var bInheritHandle: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class RemBINDINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var szExtraInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var grfBindInfoF: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwBindVerb: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var szCustomVerb: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cbstgmedData: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwOptions: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwOptionsFlags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwCodePage: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    val securityAttributes: REMSECURITY_ATTRIBUTES get() = memberAt(48L)
    val iid: GUID get() = memberAt(60L)
    var pUnk: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
}

class RemFORMATETC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var cfFormat: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ptd: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwAspect: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lindex: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var tymed: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class SOFTDISTINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwAdState: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var szTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var szAbstract: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var szHREF: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dwInstalledVersionMS: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwInstalledVersionLS: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwUpdateVersionMS: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwUpdateVersionLS: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwAdvertisedVersionMS: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var dwAdvertisedVersionLS: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
}

typealias SZM_FLAGS = Int

const val SZM_CREATE: Int = 0

const val SZM_DELETE: Int = 1

class StartParam(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val iid: GUID get() = memberAt(0L)
    var pIBindCtx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pItf: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias URLTEMPLATE = Int

const val URLTEMPLATE_CUSTOM: Int = 0

const val URLTEMPLATE_PREDEFINED_MIN: Int = 65536

const val URLTEMPLATE_LOW: Int = 65536

const val URLTEMPLATE_MEDLOW: Int = 66816

const val URLTEMPLATE_MEDIUM: Int = 69632

const val URLTEMPLATE_MEDHIGH: Int = 70912

const val URLTEMPLATE_HIGH: Int = 73728

const val URLTEMPLATE_PREDEFINED_MAX: Int = 131072

typealias URLZONE = Int

const val URLZONE_INVALID: Int = -1

const val URLZONE_PREDEFINED_MIN: Int = 0

const val URLZONE_LOCAL_MACHINE: Int = 0

const val URLZONE_INTRANET: Int = 1

const val URLZONE_TRUSTED: Int = 2

const val URLZONE_INTERNET: Int = 3

const val URLZONE_UNTRUSTED: Int = 4

const val URLZONE_PREDEFINED_MAX: Int = 999

const val URLZONE_USER_MIN: Int = 1000

const val URLZONE_USER_MAX: Int = 10000

typealias URLZONEREG = Int

const val URLZONEREG_DEFAULT: Int = 0

const val URLZONEREG_HKLM: Int = 1

const val URLZONEREG_HKCU: Int = 2

typealias URL_ENCODING = Int

const val URL_ENCODING_NONE: Int = 0

const val URL_ENCODING_ENABLE_UTF8: Int = 268435456

const val URL_ENCODING_DISABLE_UTF8: Int = 536870912

typealias Uri_HOST_TYPE = Int

const val Uri_HOST_UNKNOWN: Int = 0

const val Uri_HOST_DNS: Int = 1

const val Uri_HOST_IPV4: Int = 2

const val Uri_HOST_IPV6: Int = 3

const val Uri_HOST_IDN: Int = 4

typealias ZAFLAGS = Int

const val ZAFLAGS_CUSTOM_EDIT: Int = 1

const val ZAFLAGS_ADD_SITES: Int = 2

const val ZAFLAGS_REQUIRE_VERIFICATION: Int = 4

const val ZAFLAGS_INCLUDE_PROXY_OVERRIDE: Int = 8

const val ZAFLAGS_INCLUDE_INTRANET_SITES: Int = 16

const val ZAFLAGS_NO_UI: Int = 32

const val ZAFLAGS_SUPPORTS_VERIFICATION: Int = 64

const val ZAFLAGS_UNC_AS_INTRANET: Int = 128

const val ZAFLAGS_DETECT_INTRANET: Int = 256

const val ZAFLAGS_USE_LOCKED_ZONES: Int = 65536

const val ZAFLAGS_VERIFY_TEMPLATE_SETTINGS: Int = 131072

const val ZAFLAGS_NO_CACHE: Int = 262144

class ZONEATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1460, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val szDisplayName: CPointer<UShortVar> get() = arrayMemberAt(4L)
    val szDescription: CPointer<UShortVar> get() = arrayMemberAt(524L)
    val szIconPath: CPointer<UShortVar> get() = arrayMemberAt(924L)
    var dwTemplateMinLevel: UInt
        get() = memberAt<UIntVar>(1444L).value
        set(value) {
            memberAt<UIntVar>(1444L).value = value
        }
    var dwTemplateRecommended: UInt
        get() = memberAt<UIntVar>(1448L).value
        set(value) {
            memberAt<UIntVar>(1448L).value = value
        }
    var dwTemplateCurrentLevel: UInt
        get() = memberAt<UIntVar>(1452L).value
        set(value) {
            memberAt<UIntVar>(1452L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(1456L).value
        set(value) {
            memberAt<UIntVar>(1456L).value = value
        }
}

