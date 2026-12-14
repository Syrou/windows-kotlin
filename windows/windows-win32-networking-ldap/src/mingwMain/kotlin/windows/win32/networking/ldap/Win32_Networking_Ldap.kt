@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.networking.ldap

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(243)

const val LBER_ERROR: Int = -1

const val LBER_DEFAULT: Int = -1

const val LDAP_UNICODE: UInt = 0x1u

const val LDAP_PORT: UInt = 0x185u

const val LDAP_SSL_PORT: UInt = 0x27cu

const val LDAP_GC_PORT: UInt = 0xcc4u

const val LDAP_SSL_GC_PORT: UInt = 0xcc5u

const val LDAP_VERSION1: UInt = 0x1u

const val LDAP_VERSION2: UInt = 0x2u

const val LDAP_VERSION3: UInt = 0x3u

const val LDAP_VERSION: UInt = 0x2u

const val LDAP_BIND_CMD: Int = 96

const val LDAP_UNBIND_CMD: Int = 66

const val LDAP_SEARCH_CMD: Int = 99

const val LDAP_MODIFY_CMD: Int = 102

const val LDAP_ADD_CMD: Int = 104

const val LDAP_DELETE_CMD: Int = 74

const val LDAP_MODRDN_CMD: Int = 108

const val LDAP_COMPARE_CMD: Int = 110

const val LDAP_ABANDON_CMD: Int = 80

const val LDAP_SESSION_CMD: Int = 113

const val LDAP_EXTENDED_CMD: Int = 119

const val LDAP_RES_BIND: Int = 97

const val LDAP_RES_SEARCH_ENTRY: Int = 100

const val LDAP_RES_SEARCH_RESULT: Int = 101

const val LDAP_RES_MODIFY: Int = 103

const val LDAP_RES_ADD: Int = 105

const val LDAP_RES_DELETE: Int = 107

const val LDAP_RES_MODRDN: Int = 109

const val LDAP_RES_COMPARE: Int = 111

const val LDAP_RES_SESSION: Int = 114

const val LDAP_RES_REFERRAL: Int = 115

const val LDAP_RES_EXTENDED: Int = 120

const val LDAP_RES_ANY: Int = -1

const val LDAP_INVALID_CMD: UInt = 0xffu

const val LDAP_INVALID_RES: UInt = 0xffu

const val LDAP_AUTH_SIMPLE: Int = 128

const val LDAP_AUTH_SASL: Int = 131

const val LDAP_AUTH_OTHERKIND: Int = 134

const val LDAP_FILTER_AND: UInt = 0xa0u

const val LDAP_FILTER_OR: UInt = 0xa1u

const val LDAP_FILTER_NOT: UInt = 0xa2u

const val LDAP_FILTER_EQUALITY: UInt = 0xa3u

const val LDAP_FILTER_SUBSTRINGS: UInt = 0xa4u

const val LDAP_FILTER_GE: UInt = 0xa5u

const val LDAP_FILTER_LE: UInt = 0xa6u

const val LDAP_FILTER_PRESENT: UInt = 0x87u

const val LDAP_FILTER_APPROX: UInt = 0xa8u

const val LDAP_FILTER_EXTENSIBLE: UInt = 0xa9u

const val LDAP_SUBSTRING_INITIAL: Int = 128

const val LDAP_SUBSTRING_ANY: Int = 129

const val LDAP_SUBSTRING_FINAL: Int = 130

const val LDAP_DEREF_NEVER: UInt = 0x0u

const val LDAP_DEREF_SEARCHING: UInt = 0x1u

const val LDAP_DEREF_FINDING: UInt = 0x2u

const val LDAP_DEREF_ALWAYS: UInt = 0x3u

const val LDAP_NO_LIMIT: UInt = 0x0u

const val LDAP_OPT_DNS: UInt = 0x1u

const val LDAP_OPT_CHASE_REFERRALS: UInt = 0x2u

const val LDAP_OPT_RETURN_REFS: UInt = 0x4u

const val LDAP_CONTROL_REFERRALS_W: String = "1.2.840.113556.1.4.616"

const val LDAP_CONTROL_REFERRALS: String = "1.2.840.113556.1.4.616"

const val LDAP_MOD_ADD: UInt = 0x0u

const val LDAP_MOD_DELETE: UInt = 0x1u

const val LDAP_MOD_REPLACE: UInt = 0x2u

const val LDAP_MOD_BVALUES: UInt = 0x80u

const val LDAP_OPT_API_INFO: UInt = 0x0u

const val LDAP_OPT_DESC: UInt = 0x1u

const val LDAP_OPT_DEREF: UInt = 0x2u

const val LDAP_OPT_SIZELIMIT: UInt = 0x3u

const val LDAP_OPT_TIMELIMIT: UInt = 0x4u

const val LDAP_OPT_THREAD_FN_PTRS: UInt = 0x5u

const val LDAP_OPT_REBIND_FN: UInt = 0x6u

const val LDAP_OPT_REBIND_ARG: UInt = 0x7u

const val LDAP_OPT_REFERRALS: UInt = 0x8u

const val LDAP_OPT_RESTART: UInt = 0x9u

const val LDAP_OPT_SSL: UInt = 0xau

const val LDAP_OPT_IO_FN_PTRS: UInt = 0xbu

const val LDAP_OPT_CACHE_FN_PTRS: UInt = 0xdu

const val LDAP_OPT_CACHE_STRATEGY: UInt = 0xeu

const val LDAP_OPT_CACHE_ENABLE: UInt = 0xfu

const val LDAP_OPT_REFERRAL_HOP_LIMIT: UInt = 0x10u

const val LDAP_OPT_PROTOCOL_VERSION: UInt = 0x11u

const val LDAP_OPT_VERSION: UInt = 0x11u

const val LDAP_OPT_API_FEATURE_INFO: UInt = 0x15u

const val LDAP_OPT_HOST_NAME: UInt = 0x30u

const val LDAP_OPT_ERROR_NUMBER: UInt = 0x31u

const val LDAP_OPT_ERROR_STRING: UInt = 0x32u

const val LDAP_OPT_SERVER_ERROR: UInt = 0x33u

const val LDAP_OPT_SERVER_EXT_ERROR: UInt = 0x34u

const val LDAP_OPT_HOST_REACHABLE: UInt = 0x3eu

const val LDAP_OPT_PING_KEEP_ALIVE: UInt = 0x36u

const val LDAP_OPT_PING_WAIT_TIME: UInt = 0x37u

const val LDAP_OPT_PING_LIMIT: UInt = 0x38u

const val LDAP_OPT_DNSDOMAIN_NAME: UInt = 0x3bu

const val LDAP_OPT_GETDSNAME_FLAGS: UInt = 0x3du

const val LDAP_OPT_PROMPT_CREDENTIALS: UInt = 0x3fu

const val LDAP_OPT_AUTO_RECONNECT: UInt = 0x91u

const val LDAP_OPT_SSPI_FLAGS: UInt = 0x92u

const val LDAP_OPT_SSL_INFO: UInt = 0x93u

const val LDAP_OPT_TLS: UInt = 0xau

const val LDAP_OPT_TLS_INFO: UInt = 0x93u

const val LDAP_OPT_SIGN: UInt = 0x95u

const val LDAP_OPT_ENCRYPT: UInt = 0x96u

const val LDAP_OPT_SASL_METHOD: UInt = 0x97u

const val LDAP_OPT_AREC_EXCLUSIVE: UInt = 0x98u

const val LDAP_OPT_SECURITY_CONTEXT: UInt = 0x99u

const val LDAP_OPT_ROOTDSE_CACHE: UInt = 0x9au

const val LDAP_OPT_TCP_KEEPALIVE: UInt = 0x40u

const val LDAP_OPT_FAST_CONCURRENT_BIND: UInt = 0x41u

const val LDAP_OPT_SEND_TIMEOUT: UInt = 0x42u

const val LDAP_OPT_SCH_FLAGS: UInt = 0x43u

const val LDAP_OPT_SOCKET_BIND_ADDRESSES: UInt = 0x44u

const val LDAP_OPT_CLDAP_TIMEOUT: UInt = 0x45u

const val LDAP_OPT_CLDAP_TRIES: UInt = 0x46u

const val LDAP_OPT_ANONYMOUS_MAX_VAL_RANGE: UInt = 0x47u

const val LDAP_CHASE_SUBORDINATE_REFERRALS: UInt = 0x20u

const val LDAP_CHASE_EXTERNAL_REFERRALS: UInt = 0x40u

const val LDAP_SCOPE_BASE: UInt = 0x0u

const val LDAP_SCOPE_ONELEVEL: UInt = 0x1u

const val LDAP_SCOPE_SUBTREE: UInt = 0x2u

const val LDAP_MSG_ONE: UInt = 0x0u

const val LDAP_MSG_ALL: UInt = 0x1u

const val LDAP_MSG_RECEIVED: UInt = 0x2u

const val LBER_USE_DER: UInt = 0x1u

const val LBER_USE_INDEFINITE_LEN: UInt = 0x2u

const val LBER_TRANSLATE_STRINGS: UInt = 0x4u

const val LAPI_MAJOR_VER1: UInt = 0x1u

const val LAPI_MINOR_VER1: UInt = 0x1u

const val LDAP_API_INFO_VERSION: UInt = 0x1u

const val LDAP_API_VERSION: UInt = 0x7d4u

const val LDAP_VERSION_MIN: UInt = 0x2u

const val LDAP_VERSION_MAX: UInt = 0x3u

const val LDAP_VENDOR_NAME: String = "Microsoft Corporation."

const val LDAP_VENDOR_NAME_W: String = "Microsoft Corporation."

const val LDAP_VENDOR_VERSION: UInt = 0x1feu

const val LDAP_FEATURE_INFO_VERSION: UInt = 0x1u

const val LDAP_SERVER_SORT_OID: String = "1.2.840.113556.1.4.473"

const val LDAP_SERVER_SORT_OID_W: String = "1.2.840.113556.1.4.473"

const val LDAP_SERVER_RESP_SORT_OID: String = "1.2.840.113556.1.4.474"

const val LDAP_SERVER_RESP_SORT_OID_W: String = "1.2.840.113556.1.4.474"

const val LDAP_PAGED_RESULT_OID_STRING: String = "1.2.840.113556.1.4.319"

const val LDAP_PAGED_RESULT_OID_STRING_W: String = "1.2.840.113556.1.4.319"

const val LDAP_CONTROL_VLVREQUEST: String = "2.16.840.1.113730.3.4.9"

const val LDAP_CONTROL_VLVREQUEST_W: String = "2.16.840.1.113730.3.4.9"

const val LDAP_CONTROL_VLVRESPONSE: String = "2.16.840.1.113730.3.4.10"

const val LDAP_CONTROL_VLVRESPONSE_W: String = "2.16.840.1.113730.3.4.10"

const val LDAP_API_FEATURE_VIRTUAL_LIST_VIEW: UInt = 0x3e9u

const val LDAP_VLVINFO_VERSION: UInt = 0x1u

const val LDAP_START_TLS_OID: String = "1.3.6.1.4.1.1466.20037"

const val LDAP_START_TLS_OID_W: String = "1.3.6.1.4.1.1466.20037"

const val LDAP_TTL_EXTENDED_OP_OID: String = "1.3.6.1.4.1.1466.101.119.1"

const val LDAP_TTL_EXTENDED_OP_OID_W: String = "1.3.6.1.4.1.1466.101.119.1"

const val LDAP_OPT_REFERRAL_CALLBACK: UInt = 0x70u

const val LDAP_OPT_CLIENT_CERTIFICATE: UInt = 0x80u

const val LDAP_OPT_SERVER_CERTIFICATE: UInt = 0x81u

const val LDAP_OPT_REF_DEREF_CONN_PER_MSG: UInt = 0x94u

const val LDAP_SERVER_FORCE_UPDATE_OID: String = "1.2.840.113556.1.4.1974"

const val LDAP_SERVER_FORCE_UPDATE_OID_W: String = "1.2.840.113556.1.4.1974"

const val LDAP_SERVER_PERMISSIVE_MODIFY_OID: String = "1.2.840.113556.1.4.1413"

const val LDAP_SERVER_PERMISSIVE_MODIFY_OID_W: String = "1.2.840.113556.1.4.1413"

const val LDAP_SERVER_SHOW_DELETED_OID: String = "1.2.840.113556.1.4.417"

const val LDAP_SERVER_SHOW_DELETED_OID_W: String = "1.2.840.113556.1.4.417"

const val LDAP_SERVER_SHOW_RECYCLED_OID: String = "1.2.840.113556.1.4.2064"

const val LDAP_SERVER_SHOW_RECYCLED_OID_W: String = "1.2.840.113556.1.4.2064"

const val LDAP_SERVER_EXPECTED_ENTRY_COUNT_OID: String = "1.2.840.113556.1.4.2211"

const val LDAP_SERVER_EXPECTED_ENTRY_COUNT_OID_W: String = "1.2.840.113556.1.4.2211"

const val LDAP_SERVER_SEARCH_HINTS_OID: String = "1.2.840.113556.1.4.2206"

const val LDAP_SERVER_SEARCH_HINTS_OID_W: String = "1.2.840.113556.1.4.2206"

const val LDAP_SEARCH_HINT_INDEX_ONLY_OID: String = "1.2.840.113556.1.4.2207"

const val LDAP_SEARCH_HINT_INDEX_ONLY_OID_W: String = "1.2.840.113556.1.4.2207"

const val LDAP_SEARCH_HINT_SOFT_SIZE_LIMIT_OID: String = "1.2.840.113556.1.4.2210"

const val LDAP_SEARCH_HINT_SOFT_SIZE_LIMIT_OID_W: String = "1.2.840.113556.1.4.2210"

const val LDAP_SEARCH_HINT_REQUIRED_INDEX_OID: String = "1.2.840.113556.1.4.2306"

const val LDAP_SEARCH_HINT_REQUIRED_INDEX_OID_W: String = "1.2.840.113556.1.4.2306"

const val LDAP_SERVER_UPDATE_STATS_OID: String = "1.2.840.113556.1.4.2205"

const val LDAP_SERVER_UPDATE_STATS_OID_W: String = "1.2.840.113556.1.4.2205"

const val LDAP_UPDATE_STATS_USN_OID: String = "1.2.840.113556.1.4.2208"

const val LDAP_UPDATE_STATS_USN_OID_W: String = "1.2.840.113556.1.4.2208"

const val LDAP_UPDATE_STATS_INVOCATIONID_OID: String = "1.2.840.113556.1.4.2209"

const val LDAP_UPDATE_STATS_INVOCATIONID_OID_W: String = "1.2.840.113556.1.4.2209"

const val LDAP_SERVER_GET_STATS_OID: String = "1.2.840.113556.1.4.970"

const val LDAP_SERVER_GET_STATS_OID_W: String = "1.2.840.113556.1.4.970"

const val LDAP_SERVER_SHOW_DEACTIVATED_LINK_OID: String = "1.2.840.113556.1.4.2065"

const val LDAP_SERVER_SHOW_DEACTIVATED_LINK_OID_W: String = "1.2.840.113556.1.4.2065"

const val LDAP_SERVER_POLICY_HINTS_DEPRECATED_OID: String = "1.2.840.113556.1.4.2066"

const val LDAP_SERVER_POLICY_HINTS_DEPRECATED_OID_W: String = "1.2.840.113556.1.4.2066"

const val LDAP_SERVER_POLICY_HINTS_OID: String = "1.2.840.113556.1.4.2239"

const val LDAP_SERVER_POLICY_HINTS_OID_W: String = "1.2.840.113556.1.4.2239"

const val LDAP_SERVER_RANGE_OPTION_OID: String = "1.2.840.113556.1.4.802"

const val LDAP_SERVER_RANGE_OPTION_OID_W: String = "1.2.840.113556.1.4.802"

const val LDAP_SERVER_CROSSDOM_MOVE_TARGET_OID: String = "1.2.840.113556.1.4.521"

const val LDAP_SERVER_CROSSDOM_MOVE_TARGET_OID_W: String = "1.2.840.113556.1.4.521"

const val LDAP_SERVER_NOTIFICATION_OID: String = "1.2.840.113556.1.4.528"

const val LDAP_SERVER_NOTIFICATION_OID_W: String = "1.2.840.113556.1.4.528"

const val LDAP_SERVER_SHUTDOWN_NOTIFY_OID: String = "1.2.840.113556.1.4.1907"

const val LDAP_SERVER_SHUTDOWN_NOTIFY_OID_W: String = "1.2.840.113556.1.4.1907"

const val LDAP_SERVER_LAZY_COMMIT_OID: String = "1.2.840.113556.1.4.619"

const val LDAP_SERVER_LAZY_COMMIT_OID_W: String = "1.2.840.113556.1.4.619"

const val LDAP_SERVER_SD_FLAGS_OID: String = "1.2.840.113556.1.4.801"

const val LDAP_SERVER_SD_FLAGS_OID_W: String = "1.2.840.113556.1.4.801"

const val LDAP_SERVER_TREE_DELETE_EX_OID: String = "1.2.840.113556.1.4.2204"

const val LDAP_SERVER_TREE_DELETE_EX_OID_W: String = "1.2.840.113556.1.4.2204"

const val LDAP_SERVER_TREE_DELETE_OID: String = "1.2.840.113556.1.4.805"

const val LDAP_SERVER_TREE_DELETE_OID_W: String = "1.2.840.113556.1.4.805"

const val LDAP_SERVER_ASQ_OID: String = "1.2.840.113556.1.4.1504"

const val LDAP_SERVER_ASQ_OID_W: String = "1.2.840.113556.1.4.1504"

const val LDAP_SERVER_DIRSYNC_OID: String = "1.2.840.113556.1.4.841"

const val LDAP_SERVER_DIRSYNC_OID_W: String = "1.2.840.113556.1.4.841"

const val LDAP_SERVER_DIRSYNC_EX_OID: String = "1.2.840.113556.1.4.2090"

const val LDAP_SERVER_DIRSYNC_EX_OID_W: String = "1.2.840.113556.1.4.2090"

const val LDAP_SERVER_EXTENDED_DN_OID: String = "1.2.840.113556.1.4.529"

const val LDAP_SERVER_EXTENDED_DN_OID_W: String = "1.2.840.113556.1.4.529"

const val LDAP_SERVER_VERIFY_NAME_OID: String = "1.2.840.113556.1.4.1338"

const val LDAP_SERVER_VERIFY_NAME_OID_W: String = "1.2.840.113556.1.4.1338"

const val LDAP_SERVER_DOMAIN_SCOPE_OID: String = "1.2.840.113556.1.4.1339"

const val LDAP_SERVER_DOMAIN_SCOPE_OID_W: String = "1.2.840.113556.1.4.1339"

const val LDAP_SERVER_SEARCH_OPTIONS_OID: String = "1.2.840.113556.1.4.1340"

const val LDAP_SERVER_SEARCH_OPTIONS_OID_W: String = "1.2.840.113556.1.4.1340"

const val SERVER_SEARCH_FLAG_DOMAIN_SCOPE: UInt = 0x1u

const val SERVER_SEARCH_FLAG_PHANTOM_ROOT: UInt = 0x2u

const val LDAP_SERVER_QUOTA_CONTROL_OID: String = "1.2.840.113556.1.4.1852"

const val LDAP_SERVER_QUOTA_CONTROL_OID_W: String = "1.2.840.113556.1.4.1852"

const val LDAP_SERVER_RANGE_RETRIEVAL_NOERR_OID: String = "1.2.840.113556.1.4.1948"

const val LDAP_SERVER_RANGE_RETRIEVAL_NOERR_OID_W: String = "1.2.840.113556.1.4.1948"

const val LDAP_SERVER_DN_INPUT_OID: String = "1.2.840.113556.1.4.2026"

const val LDAP_SERVER_DN_INPUT_OID_W: String = "1.2.840.113556.1.4.2026"

const val LDAP_SERVER_SET_OWNER_OID: String = "1.2.840.113556.1.4.2255"

const val LDAP_SERVER_SET_OWNER_OID_W: String = "1.2.840.113556.1.4.2255"

const val LDAP_SERVER_BYPASS_QUOTA_OID: String = "1.2.840.113556.1.4.2256"

const val LDAP_SERVER_BYPASS_QUOTA_OID_W: String = "1.2.840.113556.1.4.2256"

const val LDAP_SERVER_LINK_TTL_OID: String = "1.2.840.113556.1.4.2309"

const val LDAP_SERVER_LINK_TTL_OID_W: String = "1.2.840.113556.1.4.2309"

const val LDAP_OPATT_BECOME_DOM_MASTER: String = "becomeDomainMaster"

const val LDAP_OPATT_BECOME_DOM_MASTER_W: String = "becomeDomainMaster"

const val LDAP_OPATT_BECOME_RID_MASTER: String = "becomeRidMaster"

const val LDAP_OPATT_BECOME_RID_MASTER_W: String = "becomeRidMaster"

const val LDAP_OPATT_BECOME_SCHEMA_MASTER: String = "becomeSchemaMaster"

const val LDAP_OPATT_BECOME_SCHEMA_MASTER_W: String = "becomeSchemaMaster"

const val LDAP_OPATT_RECALC_HIERARCHY: String = "recalcHierarchy"

const val LDAP_OPATT_RECALC_HIERARCHY_W: String = "recalcHierarchy"

const val LDAP_OPATT_SCHEMA_UPDATE_NOW: String = "schemaUpdateNow"

const val LDAP_OPATT_SCHEMA_UPDATE_NOW_W: String = "schemaUpdateNow"

const val LDAP_OPATT_BECOME_PDC: String = "becomePdc"

const val LDAP_OPATT_BECOME_PDC_W: String = "becomePdc"

const val LDAP_OPATT_FIXUP_INHERITANCE: String = "fixupInheritance"

const val LDAP_OPATT_FIXUP_INHERITANCE_W: String = "fixupInheritance"

const val LDAP_OPATT_INVALIDATE_RID_POOL: String = "invalidateRidPool"

const val LDAP_OPATT_INVALIDATE_RID_POOL_W: String = "invalidateRidPool"

const val LDAP_OPATT_ABANDON_REPL: String = "abandonReplication"

const val LDAP_OPATT_ABANDON_REPL_W: String = "abandonReplication"

const val LDAP_OPATT_DO_GARBAGE_COLLECTION: String = "doGarbageCollection"

const val LDAP_OPATT_DO_GARBAGE_COLLECTION_W: String = "doGarbageCollection"

const val LDAP_OPATT_SUBSCHEMA_SUBENTRY: String = "subschemaSubentry"

const val LDAP_OPATT_SUBSCHEMA_SUBENTRY_W: String = "subschemaSubentry"

const val LDAP_OPATT_CURRENT_TIME: String = "currentTime"

const val LDAP_OPATT_CURRENT_TIME_W: String = "currentTime"

const val LDAP_OPATT_SERVER_NAME: String = "serverName"

const val LDAP_OPATT_SERVER_NAME_W: String = "serverName"

const val LDAP_OPATT_NAMING_CONTEXTS: String = "namingContexts"

const val LDAP_OPATT_NAMING_CONTEXTS_W: String = "namingContexts"

const val LDAP_OPATT_DEFAULT_NAMING_CONTEXT: String = "defaultNamingContext"

const val LDAP_OPATT_DEFAULT_NAMING_CONTEXT_W: String = "defaultNamingContext"

const val LDAP_OPATT_SUPPORTED_CONTROL: String = "supportedControl"

const val LDAP_OPATT_SUPPORTED_CONTROL_W: String = "supportedControl"

const val LDAP_OPATT_HIGHEST_COMMITTED_USN: String = "highestCommitedUSN"

const val LDAP_OPATT_HIGHEST_COMMITTED_USN_W: String = "highestCommitedUSN"

const val LDAP_OPATT_SUPPORTED_LDAP_VERSION: String = "supportedLDAPVersion"

const val LDAP_OPATT_SUPPORTED_LDAP_VERSION_W: String = "supportedLDAPVersion"

const val LDAP_OPATT_SUPPORTED_LDAP_POLICIES: String = "supportedLDAPPolicies"

const val LDAP_OPATT_SUPPORTED_LDAP_POLICIES_W: String = "supportedLDAPPolicies"

const val LDAP_OPATT_SCHEMA_NAMING_CONTEXT: String = "schemaNamingContext"

const val LDAP_OPATT_SCHEMA_NAMING_CONTEXT_W: String = "schemaNamingContext"

const val LDAP_OPATT_CONFIG_NAMING_CONTEXT: String = "configurationNamingContext"

const val LDAP_OPATT_CONFIG_NAMING_CONTEXT_W: String = "configurationNamingContext"

const val LDAP_OPATT_ROOT_DOMAIN_NAMING_CONTEXT: String = "rootDomainNamingContext"

const val LDAP_OPATT_ROOT_DOMAIN_NAMING_CONTEXT_W: String = "rootDomainNamingContext"

const val LDAP_OPATT_SUPPORTED_SASL_MECHANISM: String = "supportedSASLMechanisms"

const val LDAP_OPATT_SUPPORTED_SASL_MECHANISM_W: String = "supportedSASLMechanisms"

const val LDAP_OPATT_DNS_HOST_NAME: String = "dnsHostName"

const val LDAP_OPATT_DNS_HOST_NAME_W: String = "dnsHostName"

const val LDAP_OPATT_LDAP_SERVICE_NAME: String = "ldapServiceName"

const val LDAP_OPATT_LDAP_SERVICE_NAME_W: String = "ldapServiceName"

const val LDAP_OPATT_DS_SERVICE_NAME: String = "dsServiceName"

const val LDAP_OPATT_DS_SERVICE_NAME_W: String = "dsServiceName"

const val LDAP_OPATT_SUPPORTED_CAPABILITIES: String = "supportedCapabilities"

const val LDAP_OPATT_SUPPORTED_CAPABILITIES_W: String = "supportedCapabilities"

const val LDAP_CAP_ACTIVE_DIRECTORY_OID: String = "1.2.840.113556.1.4.800"

const val LDAP_CAP_ACTIVE_DIRECTORY_OID_W: String = "1.2.840.113556.1.4.800"

const val LDAP_CAP_ACTIVE_DIRECTORY_V51_OID: String = "1.2.840.113556.1.4.1670"

const val LDAP_CAP_ACTIVE_DIRECTORY_V51_OID_W: String = "1.2.840.113556.1.4.1670"

const val LDAP_CAP_ACTIVE_DIRECTORY_LDAP_INTEG_OID: String = "1.2.840.113556.1.4.1791"

const val LDAP_CAP_ACTIVE_DIRECTORY_LDAP_INTEG_OID_W: String = "1.2.840.113556.1.4.1791"

const val LDAP_CAP_ACTIVE_DIRECTORY_ADAM_OID: String = "1.2.840.113556.1.4.1851"

const val LDAP_CAP_ACTIVE_DIRECTORY_ADAM_OID_W: String = "1.2.840.113556.1.4.1851"

const val LDAP_CAP_ACTIVE_DIRECTORY_PARTIAL_SECRETS_OID: String = "1.2.840.113556.1.4.1920"

const val LDAP_CAP_ACTIVE_DIRECTORY_PARTIAL_SECRETS_OID_W: String = "1.2.840.113556.1.4.1920"

const val LDAP_CAP_ACTIVE_DIRECTORY_V60_OID: String = "1.2.840.113556.1.4.1935"

const val LDAP_CAP_ACTIVE_DIRECTORY_V60_OID_W: String = "1.2.840.113556.1.4.1935"

const val LDAP_CAP_ACTIVE_DIRECTORY_V61_OID: String = "1.2.840.113556.1.4.1935"

const val LDAP_CAP_ACTIVE_DIRECTORY_V61_OID_W: String = "1.2.840.113556.1.4.1935"

const val LDAP_CAP_ACTIVE_DIRECTORY_V61_R2_OID: String = "1.2.840.113556.1.4.2080"

const val LDAP_CAP_ACTIVE_DIRECTORY_V61_R2_OID_W: String = "1.2.840.113556.1.4.2080"

const val LDAP_CAP_ACTIVE_DIRECTORY_W8_OID: String = "1.2.840.113556.1.4.2237"

const val LDAP_CAP_ACTIVE_DIRECTORY_W8_OID_W: String = "1.2.840.113556.1.4.2237"

const val LDAP_MATCHING_RULE_BIT_AND: String = "1.2.840.113556.1.4.803"

const val LDAP_MATCHING_RULE_BIT_AND_W: String = "1.2.840.113556.1.4.803"

const val LDAP_MATCHING_RULE_BIT_OR: String = "1.2.840.113556.1.4.804"

const val LDAP_MATCHING_RULE_BIT_OR_W: String = "1.2.840.113556.1.4.804"

const val LDAP_MATCHING_RULE_TRANSITIVE_EVALUATION: String = "1.2.840.113556.1.4.1941"

const val LDAP_MATCHING_RULE_TRANSITIVE_EVALUATION_W: String = "1.2.840.113556.1.4.1941"

const val LDAP_MATCHING_RULE_DN_BINARY_COMPLEX: String = "1.2.840.113556.1.4.2253"

const val LDAP_MATCHING_RULE_DN_BINARY_COMPLEX_W: String = "1.2.840.113556.1.4.2253"

const val LDAP_SERVER_FAST_BIND_OID: String = "1.2.840.113556.1.4.1781"

const val LDAP_SERVER_FAST_BIND_OID_W: String = "1.2.840.113556.1.4.1781"

const val LDAP_SERVER_WHO_AM_I_OID: String = "1.3.6.1.4.1.4203.1.11.3"

const val LDAP_SERVER_WHO_AM_I_OID_W: String = "1.3.6.1.4.1.4203.1.11.3"

const val LDAP_SERVER_BATCH_REQUEST_OID: String = "1.2.840.113556.1.4.2212"

const val LDAP_SERVER_BATCH_REQUEST_OID_W: String = "1.2.840.113556.1.4.2212"

const val LDAP_DIRSYNC_OBJECT_SECURITY: UInt = 0x1u

const val LDAP_DIRSYNC_ANCESTORS_FIRST_ORDER: UInt = 0x800u

const val LDAP_DIRSYNC_PUBLIC_DATA_ONLY: UInt = 0x2000u

const val LDAP_DIRSYNC_INCREMENTAL_VALUES: UInt = 0x80000000u

const val LDAP_DIRSYNC_ROPAS_DATA_ONLY: UInt = 0x40000000u

const val LDAP_POLICYHINT_APPLY_FULLPWDPOLICY: UInt = 0x1u

fun ldap_openW(HostName: CPointer<*>?, PortNumber: UInt): COpaquePointer? = proc(procs, 0, "WLDAP32.dll", "ldap_openW").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(HostName), PortNumber.toInt()).toCPointer<COpaque>()

fun ldap_openW(HostName: CValuesRef<*>?, PortNumber: UInt): COpaquePointer? = memScoped { ldap_openW(HostName?.getPointer(this), PortNumber) }

fun ldap_openA(HostName: CPointer<*>?, PortNumber: UInt): COpaquePointer? = proc(procs, 1, "WLDAP32.dll", "ldap_openA").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(HostName), PortNumber.toInt()).toCPointer<COpaque>()

fun ldap_openA(HostName: CValuesRef<*>?, PortNumber: UInt): COpaquePointer? = memScoped { ldap_openA(HostName?.getPointer(this), PortNumber) }

fun ldap_initW(HostName: CPointer<*>?, PortNumber: UInt): COpaquePointer? = proc(procs, 2, "WLDAP32.dll", "ldap_initW").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(HostName), PortNumber.toInt()).toCPointer<COpaque>()

fun ldap_initW(HostName: CValuesRef<*>?, PortNumber: UInt): COpaquePointer? = memScoped { ldap_initW(HostName?.getPointer(this), PortNumber) }

fun ldap_initA(HostName: CPointer<*>?, PortNumber: UInt): COpaquePointer? = proc(procs, 3, "WLDAP32.dll", "ldap_initA").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(HostName), PortNumber.toInt()).toCPointer<COpaque>()

fun ldap_initA(HostName: CValuesRef<*>?, PortNumber: UInt): COpaquePointer? = memScoped { ldap_initA(HostName?.getPointer(this), PortNumber) }

fun ldap_sslinitW(HostName: CPointer<*>?, PortNumber: UInt, secure: Int): COpaquePointer? = proc(procs, 4, "WLDAP32.dll", "ldap_sslinitW").toCPointer<CFunction<(Long, Int, Int) -> Long>>()!!(address(HostName), PortNumber.toInt(), secure).toCPointer<COpaque>()

fun ldap_sslinitW(HostName: CValuesRef<*>?, PortNumber: UInt, secure: Int): COpaquePointer? = memScoped { ldap_sslinitW(HostName?.getPointer(this), PortNumber, secure) }

fun ldap_sslinitA(HostName: CPointer<*>?, PortNumber: UInt, secure: Int): COpaquePointer? = proc(procs, 5, "WLDAP32.dll", "ldap_sslinitA").toCPointer<CFunction<(Long, Int, Int) -> Long>>()!!(address(HostName), PortNumber.toInt(), secure).toCPointer<COpaque>()

fun ldap_sslinitA(HostName: CValuesRef<*>?, PortNumber: UInt, secure: Int): COpaquePointer? = memScoped { ldap_sslinitA(HostName?.getPointer(this), PortNumber, secure) }

fun ldap_connect(ld: CPointer<*>?, timeout: CPointer<*>?): UInt = proc(procs, 6, "WLDAP32.dll", "ldap_connect").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ld), address(timeout)).toUInt()

fun ldap_connect(ld: CValuesRef<*>?, timeout: CValuesRef<*>?): UInt = memScoped { ldap_connect(ld?.getPointer(this), timeout?.getPointer(this)) }

fun ldap_open(HostName: CPointer<*>?, PortNumber: UInt): COpaquePointer? = proc(procs, 7, "WLDAP32.dll", "ldap_open").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(HostName), PortNumber.toInt()).toCPointer<COpaque>()

fun ldap_open(HostName: CValuesRef<*>?, PortNumber: UInt): COpaquePointer? = memScoped { ldap_open(HostName?.getPointer(this), PortNumber) }

fun ldap_init(HostName: CPointer<*>?, PortNumber: UInt): COpaquePointer? = proc(procs, 8, "WLDAP32.dll", "ldap_init").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(HostName), PortNumber.toInt()).toCPointer<COpaque>()

fun ldap_init(HostName: CValuesRef<*>?, PortNumber: UInt): COpaquePointer? = memScoped { ldap_init(HostName?.getPointer(this), PortNumber) }

fun ldap_sslinit(HostName: CPointer<*>?, PortNumber: UInt, secure: Int): COpaquePointer? = proc(procs, 9, "WLDAP32.dll", "ldap_sslinit").toCPointer<CFunction<(Long, Int, Int) -> Long>>()!!(address(HostName), PortNumber.toInt(), secure).toCPointer<COpaque>()

fun ldap_sslinit(HostName: CValuesRef<*>?, PortNumber: UInt, secure: Int): COpaquePointer? = memScoped { ldap_sslinit(HostName?.getPointer(this), PortNumber, secure) }

fun cldap_openW(HostName: CPointer<*>?, PortNumber: UInt): COpaquePointer? = proc(procs, 10, "WLDAP32.dll", "cldap_openW").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(HostName), PortNumber.toInt()).toCPointer<COpaque>()

fun cldap_openW(HostName: CValuesRef<*>?, PortNumber: UInt): COpaquePointer? = memScoped { cldap_openW(HostName?.getPointer(this), PortNumber) }

fun cldap_openA(HostName: CPointer<*>?, PortNumber: UInt): COpaquePointer? = proc(procs, 11, "WLDAP32.dll", "cldap_openA").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(HostName), PortNumber.toInt()).toCPointer<COpaque>()

fun cldap_openA(HostName: CValuesRef<*>?, PortNumber: UInt): COpaquePointer? = memScoped { cldap_openA(HostName?.getPointer(this), PortNumber) }

fun cldap_open(HostName: CPointer<*>?, PortNumber: UInt): COpaquePointer? = proc(procs, 12, "WLDAP32.dll", "cldap_open").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(HostName), PortNumber.toInt()).toCPointer<COpaque>()

fun cldap_open(HostName: CValuesRef<*>?, PortNumber: UInt): COpaquePointer? = memScoped { cldap_open(HostName?.getPointer(this), PortNumber) }

fun ldap_unbind(ld: CPointer<*>?): UInt = proc(procs, 13, "WLDAP32.dll", "ldap_unbind").toCPointer<CFunction<(Long) -> Int>>()!!(address(ld)).toUInt()

fun ldap_unbind(ld: CValuesRef<*>?): UInt = memScoped { ldap_unbind(ld?.getPointer(this)) }

fun ldap_unbind_s(ld: CPointer<*>?): UInt = proc(procs, 14, "WLDAP32.dll", "ldap_unbind_s").toCPointer<CFunction<(Long) -> Int>>()!!(address(ld)).toUInt()

fun ldap_unbind_s(ld: CValuesRef<*>?): UInt = memScoped { ldap_unbind_s(ld?.getPointer(this)) }

fun ldap_get_option(ld: CPointer<*>?, option: Int, outvalue: CPointer<*>?): UInt = proc(procs, 15, "WLDAP32.dll", "ldap_get_option").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ld), option, address(outvalue)).toUInt()

fun ldap_get_option(ld: CValuesRef<*>?, option: Int, outvalue: CValuesRef<*>?): UInt = memScoped { ldap_get_option(ld?.getPointer(this), option, outvalue?.getPointer(this)) }

fun ldap_get_optionW(ld: CPointer<*>?, option: Int, outvalue: CPointer<*>?): UInt = proc(procs, 16, "WLDAP32.dll", "ldap_get_optionW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ld), option, address(outvalue)).toUInt()

fun ldap_get_optionW(ld: CValuesRef<*>?, option: Int, outvalue: CValuesRef<*>?): UInt = memScoped { ldap_get_optionW(ld?.getPointer(this), option, outvalue?.getPointer(this)) }

fun ldap_set_option(ld: CPointer<*>?, option: Int, invalue: CPointer<*>?): UInt = proc(procs, 17, "WLDAP32.dll", "ldap_set_option").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ld), option, address(invalue)).toUInt()

fun ldap_set_option(ld: CValuesRef<*>?, option: Int, invalue: CValuesRef<*>?): UInt = memScoped { ldap_set_option(ld?.getPointer(this), option, invalue?.getPointer(this)) }

fun ldap_set_optionW(ld: CPointer<*>?, option: Int, invalue: CPointer<*>?): UInt = proc(procs, 18, "WLDAP32.dll", "ldap_set_optionW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ld), option, address(invalue)).toUInt()

fun ldap_set_optionW(ld: CValuesRef<*>?, option: Int, invalue: CValuesRef<*>?): UInt = memScoped { ldap_set_optionW(ld?.getPointer(this), option, invalue?.getPointer(this)) }

fun ldap_simple_bindW(ld: CPointer<*>?, dn: CPointer<*>?, passwd: CPointer<*>?): UInt = proc(procs, 19, "WLDAP32.dll", "ldap_simple_bindW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(passwd)).toUInt()

fun ldap_simple_bindW(ld: CValuesRef<*>?, dn: CValuesRef<*>?, passwd: CValuesRef<*>?): UInt = memScoped { ldap_simple_bindW(ld?.getPointer(this), dn?.getPointer(this), passwd?.getPointer(this)) }

fun ldap_simple_bindA(ld: CPointer<*>?, dn: CPointer<*>?, passwd: CPointer<*>?): UInt = proc(procs, 20, "WLDAP32.dll", "ldap_simple_bindA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(passwd)).toUInt()

fun ldap_simple_bindA(ld: CValuesRef<*>?, dn: CValuesRef<*>?, passwd: CValuesRef<*>?): UInt = memScoped { ldap_simple_bindA(ld?.getPointer(this), dn?.getPointer(this), passwd?.getPointer(this)) }

fun ldap_simple_bind_sW(ld: CPointer<*>?, dn: CPointer<*>?, passwd: CPointer<*>?): UInt = proc(procs, 21, "WLDAP32.dll", "ldap_simple_bind_sW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(passwd)).toUInt()

fun ldap_simple_bind_sW(ld: CValuesRef<*>?, dn: CValuesRef<*>?, passwd: CValuesRef<*>?): UInt = memScoped { ldap_simple_bind_sW(ld?.getPointer(this), dn?.getPointer(this), passwd?.getPointer(this)) }

fun ldap_simple_bind_sA(ld: CPointer<*>?, dn: CPointer<*>?, passwd: CPointer<*>?): UInt = proc(procs, 22, "WLDAP32.dll", "ldap_simple_bind_sA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(passwd)).toUInt()

fun ldap_simple_bind_sA(ld: CValuesRef<*>?, dn: CValuesRef<*>?, passwd: CValuesRef<*>?): UInt = memScoped { ldap_simple_bind_sA(ld?.getPointer(this), dn?.getPointer(this), passwd?.getPointer(this)) }

fun ldap_bindW(ld: CPointer<*>?, dn: CPointer<*>?, cred: CPointer<*>?, method0: UInt): UInt = proc(procs, 23, "WLDAP32.dll", "ldap_bindW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(ld), address(dn), address(cred), method0.toInt()).toUInt()

fun ldap_bindW(ld: CValuesRef<*>?, dn: CValuesRef<*>?, cred: CValuesRef<*>?, method0: UInt): UInt = memScoped { ldap_bindW(ld?.getPointer(this), dn?.getPointer(this), cred?.getPointer(this), method0) }

fun ldap_bindA(ld: CPointer<*>?, dn: CPointer<*>?, cred: CPointer<*>?, method0: UInt): UInt = proc(procs, 24, "WLDAP32.dll", "ldap_bindA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(ld), address(dn), address(cred), method0.toInt()).toUInt()

fun ldap_bindA(ld: CValuesRef<*>?, dn: CValuesRef<*>?, cred: CValuesRef<*>?, method0: UInt): UInt = memScoped { ldap_bindA(ld?.getPointer(this), dn?.getPointer(this), cred?.getPointer(this), method0) }

fun ldap_bind_sW(ld: CPointer<*>?, dn: CPointer<*>?, cred: CPointer<*>?, method0: UInt): UInt = proc(procs, 25, "WLDAP32.dll", "ldap_bind_sW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(ld), address(dn), address(cred), method0.toInt()).toUInt()

fun ldap_bind_sW(ld: CValuesRef<*>?, dn: CValuesRef<*>?, cred: CValuesRef<*>?, method0: UInt): UInt = memScoped { ldap_bind_sW(ld?.getPointer(this), dn?.getPointer(this), cred?.getPointer(this), method0) }

fun ldap_bind_sA(ld: CPointer<*>?, dn: CPointer<*>?, cred: CPointer<*>?, method0: UInt): UInt = proc(procs, 26, "WLDAP32.dll", "ldap_bind_sA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(ld), address(dn), address(cred), method0.toInt()).toUInt()

fun ldap_bind_sA(ld: CValuesRef<*>?, dn: CValuesRef<*>?, cred: CValuesRef<*>?, method0: UInt): UInt = memScoped { ldap_bind_sA(ld?.getPointer(this), dn?.getPointer(this), cred?.getPointer(this), method0) }

fun ldap_sasl_bindA(ExternalHandle: CPointer<*>?, DistName: CPointer<*>?, AuthMechanism: CPointer<*>?, cred: CPointer<*>?, ServerCtrls: CPointer<*>?, ClientCtrls: CPointer<*>?, MessageNumber: CPointer<*>?): Int = proc(procs, 27, "WLDAP32.dll", "ldap_sasl_bindA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(ExternalHandle), address(DistName), address(AuthMechanism), address(cred), address(ServerCtrls), address(ClientCtrls), address(MessageNumber))

fun ldap_sasl_bindA(ExternalHandle: CValuesRef<*>?, DistName: CValuesRef<*>?, AuthMechanism: CValuesRef<*>?, cred: CValuesRef<*>?, ServerCtrls: CValuesRef<*>?, ClientCtrls: CValuesRef<*>?, MessageNumber: CValuesRef<*>?): Int = memScoped { ldap_sasl_bindA(ExternalHandle?.getPointer(this), DistName?.getPointer(this), AuthMechanism?.getPointer(this), cred?.getPointer(this), ServerCtrls?.getPointer(this), ClientCtrls?.getPointer(this), MessageNumber?.getPointer(this)) }

fun ldap_sasl_bindW(ExternalHandle: CPointer<*>?, DistName: CPointer<*>?, AuthMechanism: CPointer<*>?, cred: CPointer<*>?, ServerCtrls: CPointer<*>?, ClientCtrls: CPointer<*>?, MessageNumber: CPointer<*>?): Int = proc(procs, 28, "WLDAP32.dll", "ldap_sasl_bindW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(ExternalHandle), address(DistName), address(AuthMechanism), address(cred), address(ServerCtrls), address(ClientCtrls), address(MessageNumber))

fun ldap_sasl_bindW(ExternalHandle: CValuesRef<*>?, DistName: CValuesRef<*>?, AuthMechanism: CValuesRef<*>?, cred: CValuesRef<*>?, ServerCtrls: CValuesRef<*>?, ClientCtrls: CValuesRef<*>?, MessageNumber: CValuesRef<*>?): Int = memScoped { ldap_sasl_bindW(ExternalHandle?.getPointer(this), DistName?.getPointer(this), AuthMechanism?.getPointer(this), cred?.getPointer(this), ServerCtrls?.getPointer(this), ClientCtrls?.getPointer(this), MessageNumber?.getPointer(this)) }

fun ldap_sasl_bind_sA(ExternalHandle: CPointer<*>?, DistName: CPointer<*>?, AuthMechanism: CPointer<*>?, cred: CPointer<*>?, ServerCtrls: CPointer<*>?, ClientCtrls: CPointer<*>?, ServerData: CPointer<*>?): Int = proc(procs, 29, "WLDAP32.dll", "ldap_sasl_bind_sA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(ExternalHandle), address(DistName), address(AuthMechanism), address(cred), address(ServerCtrls), address(ClientCtrls), address(ServerData))

fun ldap_sasl_bind_sA(ExternalHandle: CValuesRef<*>?, DistName: CValuesRef<*>?, AuthMechanism: CValuesRef<*>?, cred: CValuesRef<*>?, ServerCtrls: CValuesRef<*>?, ClientCtrls: CValuesRef<*>?, ServerData: CValuesRef<*>?): Int = memScoped { ldap_sasl_bind_sA(ExternalHandle?.getPointer(this), DistName?.getPointer(this), AuthMechanism?.getPointer(this), cred?.getPointer(this), ServerCtrls?.getPointer(this), ClientCtrls?.getPointer(this), ServerData?.getPointer(this)) }

fun ldap_sasl_bind_sW(ExternalHandle: CPointer<*>?, DistName: CPointer<*>?, AuthMechanism: CPointer<*>?, cred: CPointer<*>?, ServerCtrls: CPointer<*>?, ClientCtrls: CPointer<*>?, ServerData: CPointer<*>?): Int = proc(procs, 30, "WLDAP32.dll", "ldap_sasl_bind_sW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(ExternalHandle), address(DistName), address(AuthMechanism), address(cred), address(ServerCtrls), address(ClientCtrls), address(ServerData))

fun ldap_sasl_bind_sW(ExternalHandle: CValuesRef<*>?, DistName: CValuesRef<*>?, AuthMechanism: CValuesRef<*>?, cred: CValuesRef<*>?, ServerCtrls: CValuesRef<*>?, ClientCtrls: CValuesRef<*>?, ServerData: CValuesRef<*>?): Int = memScoped { ldap_sasl_bind_sW(ExternalHandle?.getPointer(this), DistName?.getPointer(this), AuthMechanism?.getPointer(this), cred?.getPointer(this), ServerCtrls?.getPointer(this), ClientCtrls?.getPointer(this), ServerData?.getPointer(this)) }

fun ldap_simple_bind(ld: CPointer<*>?, dn: CPointer<*>?, passwd: CPointer<*>?): UInt = proc(procs, 31, "WLDAP32.dll", "ldap_simple_bind").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(passwd)).toUInt()

fun ldap_simple_bind(ld: CValuesRef<*>?, dn: CValuesRef<*>?, passwd: CValuesRef<*>?): UInt = memScoped { ldap_simple_bind(ld?.getPointer(this), dn?.getPointer(this), passwd?.getPointer(this)) }

fun ldap_simple_bind_s(ld: CPointer<*>?, dn: CPointer<*>?, passwd: CPointer<*>?): UInt = proc(procs, 32, "WLDAP32.dll", "ldap_simple_bind_s").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(passwd)).toUInt()

fun ldap_simple_bind_s(ld: CValuesRef<*>?, dn: CValuesRef<*>?, passwd: CValuesRef<*>?): UInt = memScoped { ldap_simple_bind_s(ld?.getPointer(this), dn?.getPointer(this), passwd?.getPointer(this)) }

fun ldap_bind(ld: CPointer<*>?, dn: CPointer<*>?, cred: CPointer<*>?, method0: UInt): UInt = proc(procs, 33, "WLDAP32.dll", "ldap_bind").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(ld), address(dn), address(cred), method0.toInt()).toUInt()

fun ldap_bind(ld: CValuesRef<*>?, dn: CValuesRef<*>?, cred: CValuesRef<*>?, method0: UInt): UInt = memScoped { ldap_bind(ld?.getPointer(this), dn?.getPointer(this), cred?.getPointer(this), method0) }

fun ldap_bind_s(ld: CPointer<*>?, dn: CPointer<*>?, cred: CPointer<*>?, method0: UInt): UInt = proc(procs, 34, "WLDAP32.dll", "ldap_bind_s").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(ld), address(dn), address(cred), method0.toInt()).toUInt()

fun ldap_bind_s(ld: CValuesRef<*>?, dn: CValuesRef<*>?, cred: CValuesRef<*>?, method0: UInt): UInt = memScoped { ldap_bind_s(ld?.getPointer(this), dn?.getPointer(this), cred?.getPointer(this), method0) }

fun ldap_searchW(ld: CPointer<*>?, base: CPointer<*>?, scope: UInt, filter: CPointer<*>?, attrs: CPointer<*>?, attrsonly: UInt): UInt = proc(procs, 35, "WLDAP32.dll", "ldap_searchW").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Int>>()!!(address(ld), address(base), scope.toInt(), address(filter), address(attrs), attrsonly.toInt()).toUInt()

fun ldap_searchW(ld: CValuesRef<*>?, base: CValuesRef<*>?, scope: UInt, filter: CValuesRef<*>?, attrs: CValuesRef<*>?, attrsonly: UInt): UInt = memScoped { ldap_searchW(ld?.getPointer(this), base?.getPointer(this), scope, filter?.getPointer(this), attrs?.getPointer(this), attrsonly) }

fun ldap_searchA(ld: CPointer<*>?, base: CPointer<*>?, scope: UInt, filter: CPointer<*>?, attrs: CPointer<*>?, attrsonly: UInt): UInt = proc(procs, 36, "WLDAP32.dll", "ldap_searchA").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Int>>()!!(address(ld), address(base), scope.toInt(), address(filter), address(attrs), attrsonly.toInt()).toUInt()

fun ldap_searchA(ld: CValuesRef<*>?, base: CValuesRef<*>?, scope: UInt, filter: CValuesRef<*>?, attrs: CValuesRef<*>?, attrsonly: UInt): UInt = memScoped { ldap_searchA(ld?.getPointer(this), base?.getPointer(this), scope, filter?.getPointer(this), attrs?.getPointer(this), attrsonly) }

fun ldap_search_sW(ld: CPointer<*>?, base: CPointer<*>?, scope: UInt, filter: CPointer<*>?, attrs: CPointer<*>?, attrsonly: UInt, res: CPointer<*>?): UInt = proc(procs, 37, "WLDAP32.dll", "ldap_search_sW").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(ld), address(base), scope.toInt(), address(filter), address(attrs), attrsonly.toInt(), address(res)).toUInt()

fun ldap_search_sW(ld: CValuesRef<*>?, base: CValuesRef<*>?, scope: UInt, filter: CValuesRef<*>?, attrs: CValuesRef<*>?, attrsonly: UInt, res: CValuesRef<*>?): UInt = memScoped { ldap_search_sW(ld?.getPointer(this), base?.getPointer(this), scope, filter?.getPointer(this), attrs?.getPointer(this), attrsonly, res?.getPointer(this)) }

fun ldap_search_sA(ld: CPointer<*>?, base: CPointer<*>?, scope: UInt, filter: CPointer<*>?, attrs: CPointer<*>?, attrsonly: UInt, res: CPointer<*>?): UInt = proc(procs, 38, "WLDAP32.dll", "ldap_search_sA").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(ld), address(base), scope.toInt(), address(filter), address(attrs), attrsonly.toInt(), address(res)).toUInt()

fun ldap_search_sA(ld: CValuesRef<*>?, base: CValuesRef<*>?, scope: UInt, filter: CValuesRef<*>?, attrs: CValuesRef<*>?, attrsonly: UInt, res: CValuesRef<*>?): UInt = memScoped { ldap_search_sA(ld?.getPointer(this), base?.getPointer(this), scope, filter?.getPointer(this), attrs?.getPointer(this), attrsonly, res?.getPointer(this)) }

fun ldap_search_stW(ld: CPointer<*>?, base: CPointer<*>?, scope: UInt, filter: CPointer<*>?, attrs: CPointer<*>?, attrsonly: UInt, timeout: CPointer<*>?, res: CPointer<*>?): UInt = proc(procs, 39, "WLDAP32.dll", "ldap_search_stW").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(ld), address(base), scope.toInt(), address(filter), address(attrs), attrsonly.toInt(), address(timeout), address(res)).toUInt()

fun ldap_search_stW(ld: CValuesRef<*>?, base: CValuesRef<*>?, scope: UInt, filter: CValuesRef<*>?, attrs: CValuesRef<*>?, attrsonly: UInt, timeout: CValuesRef<*>?, res: CValuesRef<*>?): UInt = memScoped { ldap_search_stW(ld?.getPointer(this), base?.getPointer(this), scope, filter?.getPointer(this), attrs?.getPointer(this), attrsonly, timeout?.getPointer(this), res?.getPointer(this)) }

fun ldap_search_stA(ld: CPointer<*>?, base: CPointer<*>?, scope: UInt, filter: CPointer<*>?, attrs: CPointer<*>?, attrsonly: UInt, timeout: CPointer<*>?, res: CPointer<*>?): UInt = proc(procs, 40, "WLDAP32.dll", "ldap_search_stA").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(ld), address(base), scope.toInt(), address(filter), address(attrs), attrsonly.toInt(), address(timeout), address(res)).toUInt()

fun ldap_search_stA(ld: CValuesRef<*>?, base: CValuesRef<*>?, scope: UInt, filter: CValuesRef<*>?, attrs: CValuesRef<*>?, attrsonly: UInt, timeout: CValuesRef<*>?, res: CValuesRef<*>?): UInt = memScoped { ldap_search_stA(ld?.getPointer(this), base?.getPointer(this), scope, filter?.getPointer(this), attrs?.getPointer(this), attrsonly, timeout?.getPointer(this), res?.getPointer(this)) }

fun ldap_search_extW(ld: CPointer<*>?, base: CPointer<*>?, scope: UInt, filter: CPointer<*>?, attrs: CPointer<*>?, attrsonly: UInt, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?, TimeLimit: UInt, SizeLimit: UInt, MessageNumber: CPointer<*>?): UInt = proc(procs, 41, "WLDAP32.dll", "ldap_search_extW").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long, Long, Int, Int, Long) -> Int>>()!!(address(ld), address(base), scope.toInt(), address(filter), address(attrs), attrsonly.toInt(), address(ServerControls), address(ClientControls), TimeLimit.toInt(), SizeLimit.toInt(), address(MessageNumber)).toUInt()

fun ldap_search_extW(ld: CValuesRef<*>?, base: CValuesRef<*>?, scope: UInt, filter: CValuesRef<*>?, attrs: CValuesRef<*>?, attrsonly: UInt, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?, TimeLimit: UInt, SizeLimit: UInt, MessageNumber: CValuesRef<*>?): UInt = memScoped { ldap_search_extW(ld?.getPointer(this), base?.getPointer(this), scope, filter?.getPointer(this), attrs?.getPointer(this), attrsonly, ServerControls?.getPointer(this), ClientControls?.getPointer(this), TimeLimit, SizeLimit, MessageNumber?.getPointer(this)) }

fun ldap_search_extA(ld: CPointer<*>?, base: CPointer<*>?, scope: UInt, filter: CPointer<*>?, attrs: CPointer<*>?, attrsonly: UInt, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?, TimeLimit: UInt, SizeLimit: UInt, MessageNumber: CPointer<*>?): UInt = proc(procs, 42, "WLDAP32.dll", "ldap_search_extA").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long, Long, Int, Int, Long) -> Int>>()!!(address(ld), address(base), scope.toInt(), address(filter), address(attrs), attrsonly.toInt(), address(ServerControls), address(ClientControls), TimeLimit.toInt(), SizeLimit.toInt(), address(MessageNumber)).toUInt()

fun ldap_search_extA(ld: CValuesRef<*>?, base: CValuesRef<*>?, scope: UInt, filter: CValuesRef<*>?, attrs: CValuesRef<*>?, attrsonly: UInt, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?, TimeLimit: UInt, SizeLimit: UInt, MessageNumber: CValuesRef<*>?): UInt = memScoped { ldap_search_extA(ld?.getPointer(this), base?.getPointer(this), scope, filter?.getPointer(this), attrs?.getPointer(this), attrsonly, ServerControls?.getPointer(this), ClientControls?.getPointer(this), TimeLimit, SizeLimit, MessageNumber?.getPointer(this)) }

fun ldap_search_ext_sW(ld: CPointer<*>?, base: CPointer<*>?, scope: UInt, filter: CPointer<*>?, attrs: CPointer<*>?, attrsonly: UInt, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?, timeout: CPointer<*>?, SizeLimit: UInt, res: CPointer<*>?): UInt = proc(procs, 43, "WLDAP32.dll", "ldap_search_ext_sW").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long, Long, Long, Int, Long) -> Int>>()!!(address(ld), address(base), scope.toInt(), address(filter), address(attrs), attrsonly.toInt(), address(ServerControls), address(ClientControls), address(timeout), SizeLimit.toInt(), address(res)).toUInt()

fun ldap_search_ext_sW(ld: CValuesRef<*>?, base: CValuesRef<*>?, scope: UInt, filter: CValuesRef<*>?, attrs: CValuesRef<*>?, attrsonly: UInt, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?, timeout: CValuesRef<*>?, SizeLimit: UInt, res: CValuesRef<*>?): UInt = memScoped { ldap_search_ext_sW(ld?.getPointer(this), base?.getPointer(this), scope, filter?.getPointer(this), attrs?.getPointer(this), attrsonly, ServerControls?.getPointer(this), ClientControls?.getPointer(this), timeout?.getPointer(this), SizeLimit, res?.getPointer(this)) }

fun ldap_search_ext_sA(ld: CPointer<*>?, base: CPointer<*>?, scope: UInt, filter: CPointer<*>?, attrs: CPointer<*>?, attrsonly: UInt, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?, timeout: CPointer<*>?, SizeLimit: UInt, res: CPointer<*>?): UInt = proc(procs, 44, "WLDAP32.dll", "ldap_search_ext_sA").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long, Long, Long, Int, Long) -> Int>>()!!(address(ld), address(base), scope.toInt(), address(filter), address(attrs), attrsonly.toInt(), address(ServerControls), address(ClientControls), address(timeout), SizeLimit.toInt(), address(res)).toUInt()

fun ldap_search_ext_sA(ld: CValuesRef<*>?, base: CValuesRef<*>?, scope: UInt, filter: CValuesRef<*>?, attrs: CValuesRef<*>?, attrsonly: UInt, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?, timeout: CValuesRef<*>?, SizeLimit: UInt, res: CValuesRef<*>?): UInt = memScoped { ldap_search_ext_sA(ld?.getPointer(this), base?.getPointer(this), scope, filter?.getPointer(this), attrs?.getPointer(this), attrsonly, ServerControls?.getPointer(this), ClientControls?.getPointer(this), timeout?.getPointer(this), SizeLimit, res?.getPointer(this)) }

fun ldap_search(ld: CPointer<*>?, base: CPointer<*>?, scope: UInt, filter: CPointer<*>?, attrs: CPointer<*>?, attrsonly: UInt): UInt = proc(procs, 45, "WLDAP32.dll", "ldap_search").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Int>>()!!(address(ld), address(base), scope.toInt(), address(filter), address(attrs), attrsonly.toInt()).toUInt()

fun ldap_search(ld: CValuesRef<*>?, base: CValuesRef<*>?, scope: UInt, filter: CValuesRef<*>?, attrs: CValuesRef<*>?, attrsonly: UInt): UInt = memScoped { ldap_search(ld?.getPointer(this), base?.getPointer(this), scope, filter?.getPointer(this), attrs?.getPointer(this), attrsonly) }

fun ldap_search_s(ld: CPointer<*>?, base: CPointer<*>?, scope: UInt, filter: CPointer<*>?, attrs: CPointer<*>?, attrsonly: UInt, res: CPointer<*>?): UInt = proc(procs, 46, "WLDAP32.dll", "ldap_search_s").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(ld), address(base), scope.toInt(), address(filter), address(attrs), attrsonly.toInt(), address(res)).toUInt()

fun ldap_search_s(ld: CValuesRef<*>?, base: CValuesRef<*>?, scope: UInt, filter: CValuesRef<*>?, attrs: CValuesRef<*>?, attrsonly: UInt, res: CValuesRef<*>?): UInt = memScoped { ldap_search_s(ld?.getPointer(this), base?.getPointer(this), scope, filter?.getPointer(this), attrs?.getPointer(this), attrsonly, res?.getPointer(this)) }

fun ldap_search_st(ld: CPointer<*>?, base: CPointer<*>?, scope: UInt, filter: CPointer<*>?, attrs: CPointer<*>?, attrsonly: UInt, timeout: CPointer<*>?, res: CPointer<*>?): UInt = proc(procs, 47, "WLDAP32.dll", "ldap_search_st").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(ld), address(base), scope.toInt(), address(filter), address(attrs), attrsonly.toInt(), address(timeout), address(res)).toUInt()

fun ldap_search_st(ld: CValuesRef<*>?, base: CValuesRef<*>?, scope: UInt, filter: CValuesRef<*>?, attrs: CValuesRef<*>?, attrsonly: UInt, timeout: CValuesRef<*>?, res: CValuesRef<*>?): UInt = memScoped { ldap_search_st(ld?.getPointer(this), base?.getPointer(this), scope, filter?.getPointer(this), attrs?.getPointer(this), attrsonly, timeout?.getPointer(this), res?.getPointer(this)) }

fun ldap_search_ext(ld: CPointer<*>?, base: CPointer<*>?, scope: UInt, filter: CPointer<*>?, attrs: CPointer<*>?, attrsonly: UInt, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?, TimeLimit: UInt, SizeLimit: UInt, MessageNumber: CPointer<*>?): UInt = proc(procs, 48, "WLDAP32.dll", "ldap_search_ext").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long, Long, Int, Int, Long) -> Int>>()!!(address(ld), address(base), scope.toInt(), address(filter), address(attrs), attrsonly.toInt(), address(ServerControls), address(ClientControls), TimeLimit.toInt(), SizeLimit.toInt(), address(MessageNumber)).toUInt()

fun ldap_search_ext(ld: CValuesRef<*>?, base: CValuesRef<*>?, scope: UInt, filter: CValuesRef<*>?, attrs: CValuesRef<*>?, attrsonly: UInt, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?, TimeLimit: UInt, SizeLimit: UInt, MessageNumber: CValuesRef<*>?): UInt = memScoped { ldap_search_ext(ld?.getPointer(this), base?.getPointer(this), scope, filter?.getPointer(this), attrs?.getPointer(this), attrsonly, ServerControls?.getPointer(this), ClientControls?.getPointer(this), TimeLimit, SizeLimit, MessageNumber?.getPointer(this)) }

fun ldap_search_ext_s(ld: CPointer<*>?, base: CPointer<*>?, scope: UInt, filter: CPointer<*>?, attrs: CPointer<*>?, attrsonly: UInt, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?, timeout: CPointer<*>?, SizeLimit: UInt, res: CPointer<*>?): UInt = proc(procs, 49, "WLDAP32.dll", "ldap_search_ext_s").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long, Long, Long, Int, Long) -> Int>>()!!(address(ld), address(base), scope.toInt(), address(filter), address(attrs), attrsonly.toInt(), address(ServerControls), address(ClientControls), address(timeout), SizeLimit.toInt(), address(res)).toUInt()

fun ldap_search_ext_s(ld: CValuesRef<*>?, base: CValuesRef<*>?, scope: UInt, filter: CValuesRef<*>?, attrs: CValuesRef<*>?, attrsonly: UInt, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?, timeout: CValuesRef<*>?, SizeLimit: UInt, res: CValuesRef<*>?): UInt = memScoped { ldap_search_ext_s(ld?.getPointer(this), base?.getPointer(this), scope, filter?.getPointer(this), attrs?.getPointer(this), attrsonly, ServerControls?.getPointer(this), ClientControls?.getPointer(this), timeout?.getPointer(this), SizeLimit, res?.getPointer(this)) }

fun ldap_check_filterW(ld: CPointer<*>?, SearchFilter: CPointer<*>?): UInt = proc(procs, 50, "WLDAP32.dll", "ldap_check_filterW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ld), address(SearchFilter)).toUInt()

fun ldap_check_filterW(ld: CValuesRef<*>?, SearchFilter: CValuesRef<*>?): UInt = memScoped { ldap_check_filterW(ld?.getPointer(this), SearchFilter?.getPointer(this)) }

fun ldap_check_filterA(ld: CPointer<*>?, SearchFilter: CPointer<*>?): UInt = proc(procs, 51, "WLDAP32.dll", "ldap_check_filterA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ld), address(SearchFilter)).toUInt()

fun ldap_check_filterA(ld: CValuesRef<*>?, SearchFilter: CValuesRef<*>?): UInt = memScoped { ldap_check_filterA(ld?.getPointer(this), SearchFilter?.getPointer(this)) }

fun ldap_modifyW(ld: CPointer<*>?, dn: CPointer<*>?, mods: CPointer<*>?): UInt = proc(procs, 52, "WLDAP32.dll", "ldap_modifyW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(mods)).toUInt()

fun ldap_modifyW(ld: CValuesRef<*>?, dn: CValuesRef<*>?, mods: CValuesRef<*>?): UInt = memScoped { ldap_modifyW(ld?.getPointer(this), dn?.getPointer(this), mods?.getPointer(this)) }

fun ldap_modifyA(ld: CPointer<*>?, dn: CPointer<*>?, mods: CPointer<*>?): UInt = proc(procs, 53, "WLDAP32.dll", "ldap_modifyA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(mods)).toUInt()

fun ldap_modifyA(ld: CValuesRef<*>?, dn: CValuesRef<*>?, mods: CValuesRef<*>?): UInt = memScoped { ldap_modifyA(ld?.getPointer(this), dn?.getPointer(this), mods?.getPointer(this)) }

fun ldap_modify_sW(ld: CPointer<*>?, dn: CPointer<*>?, mods: CPointer<*>?): UInt = proc(procs, 54, "WLDAP32.dll", "ldap_modify_sW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(mods)).toUInt()

fun ldap_modify_sW(ld: CValuesRef<*>?, dn: CValuesRef<*>?, mods: CValuesRef<*>?): UInt = memScoped { ldap_modify_sW(ld?.getPointer(this), dn?.getPointer(this), mods?.getPointer(this)) }

fun ldap_modify_sA(ld: CPointer<*>?, dn: CPointer<*>?, mods: CPointer<*>?): UInt = proc(procs, 55, "WLDAP32.dll", "ldap_modify_sA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(mods)).toUInt()

fun ldap_modify_sA(ld: CValuesRef<*>?, dn: CValuesRef<*>?, mods: CValuesRef<*>?): UInt = memScoped { ldap_modify_sA(ld?.getPointer(this), dn?.getPointer(this), mods?.getPointer(this)) }

fun ldap_modify_extW(ld: CPointer<*>?, dn: CPointer<*>?, mods: CPointer<*>?, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?, MessageNumber: CPointer<*>?): UInt = proc(procs, 56, "WLDAP32.dll", "ldap_modify_extW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(mods), address(ServerControls), address(ClientControls), address(MessageNumber)).toUInt()

fun ldap_modify_extW(ld: CValuesRef<*>?, dn: CValuesRef<*>?, mods: CValuesRef<*>?, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?, MessageNumber: CValuesRef<*>?): UInt = memScoped { ldap_modify_extW(ld?.getPointer(this), dn?.getPointer(this), mods?.getPointer(this), ServerControls?.getPointer(this), ClientControls?.getPointer(this), MessageNumber?.getPointer(this)) }

fun ldap_modify_extA(ld: CPointer<*>?, dn: CPointer<*>?, mods: CPointer<*>?, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?, MessageNumber: CPointer<*>?): UInt = proc(procs, 57, "WLDAP32.dll", "ldap_modify_extA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(mods), address(ServerControls), address(ClientControls), address(MessageNumber)).toUInt()

fun ldap_modify_extA(ld: CValuesRef<*>?, dn: CValuesRef<*>?, mods: CValuesRef<*>?, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?, MessageNumber: CValuesRef<*>?): UInt = memScoped { ldap_modify_extA(ld?.getPointer(this), dn?.getPointer(this), mods?.getPointer(this), ServerControls?.getPointer(this), ClientControls?.getPointer(this), MessageNumber?.getPointer(this)) }

fun ldap_modify_ext_sW(ld: CPointer<*>?, dn: CPointer<*>?, mods: CPointer<*>?, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?): UInt = proc(procs, 58, "WLDAP32.dll", "ldap_modify_ext_sW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(mods), address(ServerControls), address(ClientControls)).toUInt()

fun ldap_modify_ext_sW(ld: CValuesRef<*>?, dn: CValuesRef<*>?, mods: CValuesRef<*>?, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?): UInt = memScoped { ldap_modify_ext_sW(ld?.getPointer(this), dn?.getPointer(this), mods?.getPointer(this), ServerControls?.getPointer(this), ClientControls?.getPointer(this)) }

fun ldap_modify_ext_sA(ld: CPointer<*>?, dn: CPointer<*>?, mods: CPointer<*>?, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?): UInt = proc(procs, 59, "WLDAP32.dll", "ldap_modify_ext_sA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(mods), address(ServerControls), address(ClientControls)).toUInt()

fun ldap_modify_ext_sA(ld: CValuesRef<*>?, dn: CValuesRef<*>?, mods: CValuesRef<*>?, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?): UInt = memScoped { ldap_modify_ext_sA(ld?.getPointer(this), dn?.getPointer(this), mods?.getPointer(this), ServerControls?.getPointer(this), ClientControls?.getPointer(this)) }

fun ldap_modify(ld: CPointer<*>?, dn: CPointer<*>?, mods: CPointer<*>?): UInt = proc(procs, 60, "WLDAP32.dll", "ldap_modify").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(mods)).toUInt()

fun ldap_modify(ld: CValuesRef<*>?, dn: CValuesRef<*>?, mods: CValuesRef<*>?): UInt = memScoped { ldap_modify(ld?.getPointer(this), dn?.getPointer(this), mods?.getPointer(this)) }

fun ldap_modify_s(ld: CPointer<*>?, dn: CPointer<*>?, mods: CPointer<*>?): UInt = proc(procs, 61, "WLDAP32.dll", "ldap_modify_s").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(mods)).toUInt()

fun ldap_modify_s(ld: CValuesRef<*>?, dn: CValuesRef<*>?, mods: CValuesRef<*>?): UInt = memScoped { ldap_modify_s(ld?.getPointer(this), dn?.getPointer(this), mods?.getPointer(this)) }

fun ldap_modify_ext(ld: CPointer<*>?, dn: CPointer<*>?, mods: CPointer<*>?, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?, MessageNumber: CPointer<*>?): UInt = proc(procs, 62, "WLDAP32.dll", "ldap_modify_ext").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(mods), address(ServerControls), address(ClientControls), address(MessageNumber)).toUInt()

fun ldap_modify_ext(ld: CValuesRef<*>?, dn: CValuesRef<*>?, mods: CValuesRef<*>?, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?, MessageNumber: CValuesRef<*>?): UInt = memScoped { ldap_modify_ext(ld?.getPointer(this), dn?.getPointer(this), mods?.getPointer(this), ServerControls?.getPointer(this), ClientControls?.getPointer(this), MessageNumber?.getPointer(this)) }

fun ldap_modify_ext_s(ld: CPointer<*>?, dn: CPointer<*>?, mods: CPointer<*>?, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?): UInt = proc(procs, 63, "WLDAP32.dll", "ldap_modify_ext_s").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(mods), address(ServerControls), address(ClientControls)).toUInt()

fun ldap_modify_ext_s(ld: CValuesRef<*>?, dn: CValuesRef<*>?, mods: CValuesRef<*>?, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?): UInt = memScoped { ldap_modify_ext_s(ld?.getPointer(this), dn?.getPointer(this), mods?.getPointer(this), ServerControls?.getPointer(this), ClientControls?.getPointer(this)) }

fun ldap_modrdn2W(ExternalHandle: CPointer<*>?, DistinguishedName: CPointer<*>?, NewDistinguishedName: CPointer<*>?, DeleteOldRdn: Int): UInt = proc(procs, 64, "WLDAP32.dll", "ldap_modrdn2W").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(ExternalHandle), address(DistinguishedName), address(NewDistinguishedName), DeleteOldRdn).toUInt()

fun ldap_modrdn2W(ExternalHandle: CValuesRef<*>?, DistinguishedName: CValuesRef<*>?, NewDistinguishedName: CValuesRef<*>?, DeleteOldRdn: Int): UInt = memScoped { ldap_modrdn2W(ExternalHandle?.getPointer(this), DistinguishedName?.getPointer(this), NewDistinguishedName?.getPointer(this), DeleteOldRdn) }

fun ldap_modrdn2A(ExternalHandle: CPointer<*>?, DistinguishedName: CPointer<*>?, NewDistinguishedName: CPointer<*>?, DeleteOldRdn: Int): UInt = proc(procs, 65, "WLDAP32.dll", "ldap_modrdn2A").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(ExternalHandle), address(DistinguishedName), address(NewDistinguishedName), DeleteOldRdn).toUInt()

fun ldap_modrdn2A(ExternalHandle: CValuesRef<*>?, DistinguishedName: CValuesRef<*>?, NewDistinguishedName: CValuesRef<*>?, DeleteOldRdn: Int): UInt = memScoped { ldap_modrdn2A(ExternalHandle?.getPointer(this), DistinguishedName?.getPointer(this), NewDistinguishedName?.getPointer(this), DeleteOldRdn) }

fun ldap_modrdnW(ExternalHandle: CPointer<*>?, DistinguishedName: CPointer<*>?, NewDistinguishedName: CPointer<*>?): UInt = proc(procs, 66, "WLDAP32.dll", "ldap_modrdnW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ExternalHandle), address(DistinguishedName), address(NewDistinguishedName)).toUInt()

fun ldap_modrdnW(ExternalHandle: CValuesRef<*>?, DistinguishedName: CValuesRef<*>?, NewDistinguishedName: CValuesRef<*>?): UInt = memScoped { ldap_modrdnW(ExternalHandle?.getPointer(this), DistinguishedName?.getPointer(this), NewDistinguishedName?.getPointer(this)) }

fun ldap_modrdnA(ExternalHandle: CPointer<*>?, DistinguishedName: CPointer<*>?, NewDistinguishedName: CPointer<*>?): UInt = proc(procs, 67, "WLDAP32.dll", "ldap_modrdnA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ExternalHandle), address(DistinguishedName), address(NewDistinguishedName)).toUInt()

fun ldap_modrdnA(ExternalHandle: CValuesRef<*>?, DistinguishedName: CValuesRef<*>?, NewDistinguishedName: CValuesRef<*>?): UInt = memScoped { ldap_modrdnA(ExternalHandle?.getPointer(this), DistinguishedName?.getPointer(this), NewDistinguishedName?.getPointer(this)) }

fun ldap_modrdn2_sW(ExternalHandle: CPointer<*>?, DistinguishedName: CPointer<*>?, NewDistinguishedName: CPointer<*>?, DeleteOldRdn: Int): UInt = proc(procs, 68, "WLDAP32.dll", "ldap_modrdn2_sW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(ExternalHandle), address(DistinguishedName), address(NewDistinguishedName), DeleteOldRdn).toUInt()

fun ldap_modrdn2_sW(ExternalHandle: CValuesRef<*>?, DistinguishedName: CValuesRef<*>?, NewDistinguishedName: CValuesRef<*>?, DeleteOldRdn: Int): UInt = memScoped { ldap_modrdn2_sW(ExternalHandle?.getPointer(this), DistinguishedName?.getPointer(this), NewDistinguishedName?.getPointer(this), DeleteOldRdn) }

fun ldap_modrdn2_sA(ExternalHandle: CPointer<*>?, DistinguishedName: CPointer<*>?, NewDistinguishedName: CPointer<*>?, DeleteOldRdn: Int): UInt = proc(procs, 69, "WLDAP32.dll", "ldap_modrdn2_sA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(ExternalHandle), address(DistinguishedName), address(NewDistinguishedName), DeleteOldRdn).toUInt()

fun ldap_modrdn2_sA(ExternalHandle: CValuesRef<*>?, DistinguishedName: CValuesRef<*>?, NewDistinguishedName: CValuesRef<*>?, DeleteOldRdn: Int): UInt = memScoped { ldap_modrdn2_sA(ExternalHandle?.getPointer(this), DistinguishedName?.getPointer(this), NewDistinguishedName?.getPointer(this), DeleteOldRdn) }

fun ldap_modrdn_sW(ExternalHandle: CPointer<*>?, DistinguishedName: CPointer<*>?, NewDistinguishedName: CPointer<*>?): UInt = proc(procs, 70, "WLDAP32.dll", "ldap_modrdn_sW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ExternalHandle), address(DistinguishedName), address(NewDistinguishedName)).toUInt()

fun ldap_modrdn_sW(ExternalHandle: CValuesRef<*>?, DistinguishedName: CValuesRef<*>?, NewDistinguishedName: CValuesRef<*>?): UInt = memScoped { ldap_modrdn_sW(ExternalHandle?.getPointer(this), DistinguishedName?.getPointer(this), NewDistinguishedName?.getPointer(this)) }

fun ldap_modrdn_sA(ExternalHandle: CPointer<*>?, DistinguishedName: CPointer<*>?, NewDistinguishedName: CPointer<*>?): UInt = proc(procs, 71, "WLDAP32.dll", "ldap_modrdn_sA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ExternalHandle), address(DistinguishedName), address(NewDistinguishedName)).toUInt()

fun ldap_modrdn_sA(ExternalHandle: CValuesRef<*>?, DistinguishedName: CValuesRef<*>?, NewDistinguishedName: CValuesRef<*>?): UInt = memScoped { ldap_modrdn_sA(ExternalHandle?.getPointer(this), DistinguishedName?.getPointer(this), NewDistinguishedName?.getPointer(this)) }

fun ldap_modrdn2(ExternalHandle: CPointer<*>?, DistinguishedName: CPointer<*>?, NewDistinguishedName: CPointer<*>?, DeleteOldRdn: Int): UInt = proc(procs, 72, "WLDAP32.dll", "ldap_modrdn2").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(ExternalHandle), address(DistinguishedName), address(NewDistinguishedName), DeleteOldRdn).toUInt()

fun ldap_modrdn2(ExternalHandle: CValuesRef<*>?, DistinguishedName: CValuesRef<*>?, NewDistinguishedName: CValuesRef<*>?, DeleteOldRdn: Int): UInt = memScoped { ldap_modrdn2(ExternalHandle?.getPointer(this), DistinguishedName?.getPointer(this), NewDistinguishedName?.getPointer(this), DeleteOldRdn) }

fun ldap_modrdn(ExternalHandle: CPointer<*>?, DistinguishedName: CPointer<*>?, NewDistinguishedName: CPointer<*>?): UInt = proc(procs, 73, "WLDAP32.dll", "ldap_modrdn").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ExternalHandle), address(DistinguishedName), address(NewDistinguishedName)).toUInt()

fun ldap_modrdn(ExternalHandle: CValuesRef<*>?, DistinguishedName: CValuesRef<*>?, NewDistinguishedName: CValuesRef<*>?): UInt = memScoped { ldap_modrdn(ExternalHandle?.getPointer(this), DistinguishedName?.getPointer(this), NewDistinguishedName?.getPointer(this)) }

fun ldap_modrdn2_s(ExternalHandle: CPointer<*>?, DistinguishedName: CPointer<*>?, NewDistinguishedName: CPointer<*>?, DeleteOldRdn: Int): UInt = proc(procs, 74, "WLDAP32.dll", "ldap_modrdn2_s").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(ExternalHandle), address(DistinguishedName), address(NewDistinguishedName), DeleteOldRdn).toUInt()

fun ldap_modrdn2_s(ExternalHandle: CValuesRef<*>?, DistinguishedName: CValuesRef<*>?, NewDistinguishedName: CValuesRef<*>?, DeleteOldRdn: Int): UInt = memScoped { ldap_modrdn2_s(ExternalHandle?.getPointer(this), DistinguishedName?.getPointer(this), NewDistinguishedName?.getPointer(this), DeleteOldRdn) }

fun ldap_modrdn_s(ExternalHandle: CPointer<*>?, DistinguishedName: CPointer<*>?, NewDistinguishedName: CPointer<*>?): UInt = proc(procs, 75, "WLDAP32.dll", "ldap_modrdn_s").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ExternalHandle), address(DistinguishedName), address(NewDistinguishedName)).toUInt()

fun ldap_modrdn_s(ExternalHandle: CValuesRef<*>?, DistinguishedName: CValuesRef<*>?, NewDistinguishedName: CValuesRef<*>?): UInt = memScoped { ldap_modrdn_s(ExternalHandle?.getPointer(this), DistinguishedName?.getPointer(this), NewDistinguishedName?.getPointer(this)) }

fun ldap_rename_extW(ld: CPointer<*>?, dn: CPointer<*>?, NewRDN: CPointer<*>?, NewParent: CPointer<*>?, DeleteOldRdn: Int, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?, MessageNumber: CPointer<*>?): UInt = proc(procs, 76, "WLDAP32.dll", "ldap_rename_extW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(NewRDN), address(NewParent), DeleteOldRdn, address(ServerControls), address(ClientControls), address(MessageNumber)).toUInt()

fun ldap_rename_extW(ld: CValuesRef<*>?, dn: CValuesRef<*>?, NewRDN: CValuesRef<*>?, NewParent: CValuesRef<*>?, DeleteOldRdn: Int, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?, MessageNumber: CValuesRef<*>?): UInt = memScoped { ldap_rename_extW(ld?.getPointer(this), dn?.getPointer(this), NewRDN?.getPointer(this), NewParent?.getPointer(this), DeleteOldRdn, ServerControls?.getPointer(this), ClientControls?.getPointer(this), MessageNumber?.getPointer(this)) }

fun ldap_rename_extA(ld: CPointer<*>?, dn: CPointer<*>?, NewRDN: CPointer<*>?, NewParent: CPointer<*>?, DeleteOldRdn: Int, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?, MessageNumber: CPointer<*>?): UInt = proc(procs, 77, "WLDAP32.dll", "ldap_rename_extA").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(NewRDN), address(NewParent), DeleteOldRdn, address(ServerControls), address(ClientControls), address(MessageNumber)).toUInt()

fun ldap_rename_extA(ld: CValuesRef<*>?, dn: CValuesRef<*>?, NewRDN: CValuesRef<*>?, NewParent: CValuesRef<*>?, DeleteOldRdn: Int, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?, MessageNumber: CValuesRef<*>?): UInt = memScoped { ldap_rename_extA(ld?.getPointer(this), dn?.getPointer(this), NewRDN?.getPointer(this), NewParent?.getPointer(this), DeleteOldRdn, ServerControls?.getPointer(this), ClientControls?.getPointer(this), MessageNumber?.getPointer(this)) }

fun ldap_rename_ext_sW(ld: CPointer<*>?, dn: CPointer<*>?, NewRDN: CPointer<*>?, NewParent: CPointer<*>?, DeleteOldRdn: Int, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?): UInt = proc(procs, 78, "WLDAP32.dll", "ldap_rename_ext_sW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(ld), address(dn), address(NewRDN), address(NewParent), DeleteOldRdn, address(ServerControls), address(ClientControls)).toUInt()

fun ldap_rename_ext_sW(ld: CValuesRef<*>?, dn: CValuesRef<*>?, NewRDN: CValuesRef<*>?, NewParent: CValuesRef<*>?, DeleteOldRdn: Int, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?): UInt = memScoped { ldap_rename_ext_sW(ld?.getPointer(this), dn?.getPointer(this), NewRDN?.getPointer(this), NewParent?.getPointer(this), DeleteOldRdn, ServerControls?.getPointer(this), ClientControls?.getPointer(this)) }

fun ldap_rename_ext_sA(ld: CPointer<*>?, dn: CPointer<*>?, NewRDN: CPointer<*>?, NewParent: CPointer<*>?, DeleteOldRdn: Int, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?): UInt = proc(procs, 79, "WLDAP32.dll", "ldap_rename_ext_sA").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(ld), address(dn), address(NewRDN), address(NewParent), DeleteOldRdn, address(ServerControls), address(ClientControls)).toUInt()

fun ldap_rename_ext_sA(ld: CValuesRef<*>?, dn: CValuesRef<*>?, NewRDN: CValuesRef<*>?, NewParent: CValuesRef<*>?, DeleteOldRdn: Int, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?): UInt = memScoped { ldap_rename_ext_sA(ld?.getPointer(this), dn?.getPointer(this), NewRDN?.getPointer(this), NewParent?.getPointer(this), DeleteOldRdn, ServerControls?.getPointer(this), ClientControls?.getPointer(this)) }

fun ldap_rename_ext(ld: CPointer<*>?, dn: CPointer<*>?, NewRDN: CPointer<*>?, NewParent: CPointer<*>?, DeleteOldRdn: Int, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?, MessageNumber: CPointer<*>?): UInt = proc(procs, 80, "WLDAP32.dll", "ldap_rename_ext").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(NewRDN), address(NewParent), DeleteOldRdn, address(ServerControls), address(ClientControls), address(MessageNumber)).toUInt()

fun ldap_rename_ext(ld: CValuesRef<*>?, dn: CValuesRef<*>?, NewRDN: CValuesRef<*>?, NewParent: CValuesRef<*>?, DeleteOldRdn: Int, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?, MessageNumber: CValuesRef<*>?): UInt = memScoped { ldap_rename_ext(ld?.getPointer(this), dn?.getPointer(this), NewRDN?.getPointer(this), NewParent?.getPointer(this), DeleteOldRdn, ServerControls?.getPointer(this), ClientControls?.getPointer(this), MessageNumber?.getPointer(this)) }

fun ldap_rename_ext_s(ld: CPointer<*>?, dn: CPointer<*>?, NewRDN: CPointer<*>?, NewParent: CPointer<*>?, DeleteOldRdn: Int, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?): UInt = proc(procs, 81, "WLDAP32.dll", "ldap_rename_ext_s").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(ld), address(dn), address(NewRDN), address(NewParent), DeleteOldRdn, address(ServerControls), address(ClientControls)).toUInt()

fun ldap_rename_ext_s(ld: CValuesRef<*>?, dn: CValuesRef<*>?, NewRDN: CValuesRef<*>?, NewParent: CValuesRef<*>?, DeleteOldRdn: Int, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?): UInt = memScoped { ldap_rename_ext_s(ld?.getPointer(this), dn?.getPointer(this), NewRDN?.getPointer(this), NewParent?.getPointer(this), DeleteOldRdn, ServerControls?.getPointer(this), ClientControls?.getPointer(this)) }

fun ldap_addW(ld: CPointer<*>?, dn: CPointer<*>?, attrs: CPointer<*>?): UInt = proc(procs, 82, "WLDAP32.dll", "ldap_addW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(attrs)).toUInt()

fun ldap_addW(ld: CValuesRef<*>?, dn: CValuesRef<*>?, attrs: CValuesRef<*>?): UInt = memScoped { ldap_addW(ld?.getPointer(this), dn?.getPointer(this), attrs?.getPointer(this)) }

fun ldap_addA(ld: CPointer<*>?, dn: CPointer<*>?, attrs: CPointer<*>?): UInt = proc(procs, 83, "WLDAP32.dll", "ldap_addA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(attrs)).toUInt()

fun ldap_addA(ld: CValuesRef<*>?, dn: CValuesRef<*>?, attrs: CValuesRef<*>?): UInt = memScoped { ldap_addA(ld?.getPointer(this), dn?.getPointer(this), attrs?.getPointer(this)) }

fun ldap_add_sW(ld: CPointer<*>?, dn: CPointer<*>?, attrs: CPointer<*>?): UInt = proc(procs, 84, "WLDAP32.dll", "ldap_add_sW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(attrs)).toUInt()

fun ldap_add_sW(ld: CValuesRef<*>?, dn: CValuesRef<*>?, attrs: CValuesRef<*>?): UInt = memScoped { ldap_add_sW(ld?.getPointer(this), dn?.getPointer(this), attrs?.getPointer(this)) }

fun ldap_add_sA(ld: CPointer<*>?, dn: CPointer<*>?, attrs: CPointer<*>?): UInt = proc(procs, 85, "WLDAP32.dll", "ldap_add_sA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(attrs)).toUInt()

fun ldap_add_sA(ld: CValuesRef<*>?, dn: CValuesRef<*>?, attrs: CValuesRef<*>?): UInt = memScoped { ldap_add_sA(ld?.getPointer(this), dn?.getPointer(this), attrs?.getPointer(this)) }

fun ldap_add_extW(ld: CPointer<*>?, dn: CPointer<*>?, attrs: CPointer<*>?, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?, MessageNumber: CPointer<*>?): UInt = proc(procs, 86, "WLDAP32.dll", "ldap_add_extW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(attrs), address(ServerControls), address(ClientControls), address(MessageNumber)).toUInt()

fun ldap_add_extW(ld: CValuesRef<*>?, dn: CValuesRef<*>?, attrs: CValuesRef<*>?, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?, MessageNumber: CValuesRef<*>?): UInt = memScoped { ldap_add_extW(ld?.getPointer(this), dn?.getPointer(this), attrs?.getPointer(this), ServerControls?.getPointer(this), ClientControls?.getPointer(this), MessageNumber?.getPointer(this)) }

fun ldap_add_extA(ld: CPointer<*>?, dn: CPointer<*>?, attrs: CPointer<*>?, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?, MessageNumber: CPointer<*>?): UInt = proc(procs, 87, "WLDAP32.dll", "ldap_add_extA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(attrs), address(ServerControls), address(ClientControls), address(MessageNumber)).toUInt()

fun ldap_add_extA(ld: CValuesRef<*>?, dn: CValuesRef<*>?, attrs: CValuesRef<*>?, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?, MessageNumber: CValuesRef<*>?): UInt = memScoped { ldap_add_extA(ld?.getPointer(this), dn?.getPointer(this), attrs?.getPointer(this), ServerControls?.getPointer(this), ClientControls?.getPointer(this), MessageNumber?.getPointer(this)) }

fun ldap_add_ext_sW(ld: CPointer<*>?, dn: CPointer<*>?, attrs: CPointer<*>?, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?): UInt = proc(procs, 88, "WLDAP32.dll", "ldap_add_ext_sW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(attrs), address(ServerControls), address(ClientControls)).toUInt()

fun ldap_add_ext_sW(ld: CValuesRef<*>?, dn: CValuesRef<*>?, attrs: CValuesRef<*>?, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?): UInt = memScoped { ldap_add_ext_sW(ld?.getPointer(this), dn?.getPointer(this), attrs?.getPointer(this), ServerControls?.getPointer(this), ClientControls?.getPointer(this)) }

fun ldap_add_ext_sA(ld: CPointer<*>?, dn: CPointer<*>?, attrs: CPointer<*>?, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?): UInt = proc(procs, 89, "WLDAP32.dll", "ldap_add_ext_sA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(attrs), address(ServerControls), address(ClientControls)).toUInt()

fun ldap_add_ext_sA(ld: CValuesRef<*>?, dn: CValuesRef<*>?, attrs: CValuesRef<*>?, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?): UInt = memScoped { ldap_add_ext_sA(ld?.getPointer(this), dn?.getPointer(this), attrs?.getPointer(this), ServerControls?.getPointer(this), ClientControls?.getPointer(this)) }

fun ldap_add(ld: CPointer<*>?, dn: CPointer<*>?, attrs: CPointer<*>?): UInt = proc(procs, 90, "WLDAP32.dll", "ldap_add").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(attrs)).toUInt()

fun ldap_add(ld: CValuesRef<*>?, dn: CValuesRef<*>?, attrs: CValuesRef<*>?): UInt = memScoped { ldap_add(ld?.getPointer(this), dn?.getPointer(this), attrs?.getPointer(this)) }

fun ldap_add_s(ld: CPointer<*>?, dn: CPointer<*>?, attrs: CPointer<*>?): UInt = proc(procs, 91, "WLDAP32.dll", "ldap_add_s").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(attrs)).toUInt()

fun ldap_add_s(ld: CValuesRef<*>?, dn: CValuesRef<*>?, attrs: CValuesRef<*>?): UInt = memScoped { ldap_add_s(ld?.getPointer(this), dn?.getPointer(this), attrs?.getPointer(this)) }

fun ldap_add_ext(ld: CPointer<*>?, dn: CPointer<*>?, attrs: CPointer<*>?, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?, MessageNumber: CPointer<*>?): UInt = proc(procs, 92, "WLDAP32.dll", "ldap_add_ext").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(attrs), address(ServerControls), address(ClientControls), address(MessageNumber)).toUInt()

fun ldap_add_ext(ld: CValuesRef<*>?, dn: CValuesRef<*>?, attrs: CValuesRef<*>?, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?, MessageNumber: CValuesRef<*>?): UInt = memScoped { ldap_add_ext(ld?.getPointer(this), dn?.getPointer(this), attrs?.getPointer(this), ServerControls?.getPointer(this), ClientControls?.getPointer(this), MessageNumber?.getPointer(this)) }

fun ldap_add_ext_s(ld: CPointer<*>?, dn: CPointer<*>?, attrs: CPointer<*>?, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?): UInt = proc(procs, 93, "WLDAP32.dll", "ldap_add_ext_s").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(attrs), address(ServerControls), address(ClientControls)).toUInt()

fun ldap_add_ext_s(ld: CValuesRef<*>?, dn: CValuesRef<*>?, attrs: CValuesRef<*>?, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?): UInt = memScoped { ldap_add_ext_s(ld?.getPointer(this), dn?.getPointer(this), attrs?.getPointer(this), ServerControls?.getPointer(this), ClientControls?.getPointer(this)) }

fun ldap_compareW(ld: CPointer<*>?, dn: CPointer<*>?, attr: CPointer<*>?, value0: CPointer<*>?): UInt = proc(procs, 94, "WLDAP32.dll", "ldap_compareW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(attr), address(value0)).toUInt()

fun ldap_compareW(ld: CValuesRef<*>?, dn: CValuesRef<*>?, attr: CValuesRef<*>?, value0: CValuesRef<*>?): UInt = memScoped { ldap_compareW(ld?.getPointer(this), dn?.getPointer(this), attr?.getPointer(this), value0?.getPointer(this)) }

fun ldap_compareA(ld: CPointer<*>?, dn: CPointer<*>?, attr: CPointer<*>?, value0: CPointer<*>?): UInt = proc(procs, 95, "WLDAP32.dll", "ldap_compareA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(attr), address(value0)).toUInt()

fun ldap_compareA(ld: CValuesRef<*>?, dn: CValuesRef<*>?, attr: CValuesRef<*>?, value0: CValuesRef<*>?): UInt = memScoped { ldap_compareA(ld?.getPointer(this), dn?.getPointer(this), attr?.getPointer(this), value0?.getPointer(this)) }

fun ldap_compare_sW(ld: CPointer<*>?, dn: CPointer<*>?, attr: CPointer<*>?, value0: CPointer<*>?): UInt = proc(procs, 96, "WLDAP32.dll", "ldap_compare_sW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(attr), address(value0)).toUInt()

fun ldap_compare_sW(ld: CValuesRef<*>?, dn: CValuesRef<*>?, attr: CValuesRef<*>?, value0: CValuesRef<*>?): UInt = memScoped { ldap_compare_sW(ld?.getPointer(this), dn?.getPointer(this), attr?.getPointer(this), value0?.getPointer(this)) }

fun ldap_compare_sA(ld: CPointer<*>?, dn: CPointer<*>?, attr: CPointer<*>?, value0: CPointer<*>?): UInt = proc(procs, 97, "WLDAP32.dll", "ldap_compare_sA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(attr), address(value0)).toUInt()

fun ldap_compare_sA(ld: CValuesRef<*>?, dn: CValuesRef<*>?, attr: CValuesRef<*>?, value0: CValuesRef<*>?): UInt = memScoped { ldap_compare_sA(ld?.getPointer(this), dn?.getPointer(this), attr?.getPointer(this), value0?.getPointer(this)) }

fun ldap_compare(ld: CPointer<*>?, dn: CPointer<*>?, attr: CPointer<*>?, value0: CPointer<*>?): UInt = proc(procs, 98, "WLDAP32.dll", "ldap_compare").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(attr), address(value0)).toUInt()

fun ldap_compare(ld: CValuesRef<*>?, dn: CValuesRef<*>?, attr: CValuesRef<*>?, value0: CValuesRef<*>?): UInt = memScoped { ldap_compare(ld?.getPointer(this), dn?.getPointer(this), attr?.getPointer(this), value0?.getPointer(this)) }

fun ldap_compare_s(ld: CPointer<*>?, dn: CPointer<*>?, attr: CPointer<*>?, value0: CPointer<*>?): UInt = proc(procs, 99, "WLDAP32.dll", "ldap_compare_s").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(attr), address(value0)).toUInt()

fun ldap_compare_s(ld: CValuesRef<*>?, dn: CValuesRef<*>?, attr: CValuesRef<*>?, value0: CValuesRef<*>?): UInt = memScoped { ldap_compare_s(ld?.getPointer(this), dn?.getPointer(this), attr?.getPointer(this), value0?.getPointer(this)) }

fun ldap_compare_extW(ld: CPointer<*>?, dn: CPointer<*>?, Attr: CPointer<*>?, Value: CPointer<*>?, Data: CPointer<*>?, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?, MessageNumber: CPointer<*>?): UInt = proc(procs, 100, "WLDAP32.dll", "ldap_compare_extW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(Attr), address(Value), address(Data), address(ServerControls), address(ClientControls), address(MessageNumber)).toUInt()

fun ldap_compare_extW(ld: CValuesRef<*>?, dn: CValuesRef<*>?, Attr: CValuesRef<*>?, Value: CValuesRef<*>?, Data: CValuesRef<*>?, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?, MessageNumber: CValuesRef<*>?): UInt = memScoped { ldap_compare_extW(ld?.getPointer(this), dn?.getPointer(this), Attr?.getPointer(this), Value?.getPointer(this), Data?.getPointer(this), ServerControls?.getPointer(this), ClientControls?.getPointer(this), MessageNumber?.getPointer(this)) }

fun ldap_compare_extA(ld: CPointer<*>?, dn: CPointer<*>?, Attr: CPointer<*>?, Value: CPointer<*>?, Data: CPointer<*>?, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?, MessageNumber: CPointer<*>?): UInt = proc(procs, 101, "WLDAP32.dll", "ldap_compare_extA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(Attr), address(Value), address(Data), address(ServerControls), address(ClientControls), address(MessageNumber)).toUInt()

fun ldap_compare_extA(ld: CValuesRef<*>?, dn: CValuesRef<*>?, Attr: CValuesRef<*>?, Value: CValuesRef<*>?, Data: CValuesRef<*>?, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?, MessageNumber: CValuesRef<*>?): UInt = memScoped { ldap_compare_extA(ld?.getPointer(this), dn?.getPointer(this), Attr?.getPointer(this), Value?.getPointer(this), Data?.getPointer(this), ServerControls?.getPointer(this), ClientControls?.getPointer(this), MessageNumber?.getPointer(this)) }

fun ldap_compare_ext_sW(ld: CPointer<*>?, dn: CPointer<*>?, Attr: CPointer<*>?, Value: CPointer<*>?, Data: CPointer<*>?, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?): UInt = proc(procs, 102, "WLDAP32.dll", "ldap_compare_ext_sW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(Attr), address(Value), address(Data), address(ServerControls), address(ClientControls)).toUInt()

fun ldap_compare_ext_sW(ld: CValuesRef<*>?, dn: CValuesRef<*>?, Attr: CValuesRef<*>?, Value: CValuesRef<*>?, Data: CValuesRef<*>?, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?): UInt = memScoped { ldap_compare_ext_sW(ld?.getPointer(this), dn?.getPointer(this), Attr?.getPointer(this), Value?.getPointer(this), Data?.getPointer(this), ServerControls?.getPointer(this), ClientControls?.getPointer(this)) }

fun ldap_compare_ext_sA(ld: CPointer<*>?, dn: CPointer<*>?, Attr: CPointer<*>?, Value: CPointer<*>?, Data: CPointer<*>?, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?): UInt = proc(procs, 103, "WLDAP32.dll", "ldap_compare_ext_sA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(Attr), address(Value), address(Data), address(ServerControls), address(ClientControls)).toUInt()

fun ldap_compare_ext_sA(ld: CValuesRef<*>?, dn: CValuesRef<*>?, Attr: CValuesRef<*>?, Value: CValuesRef<*>?, Data: CValuesRef<*>?, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?): UInt = memScoped { ldap_compare_ext_sA(ld?.getPointer(this), dn?.getPointer(this), Attr?.getPointer(this), Value?.getPointer(this), Data?.getPointer(this), ServerControls?.getPointer(this), ClientControls?.getPointer(this)) }

fun ldap_compare_ext(ld: CPointer<*>?, dn: CPointer<*>?, Attr: CPointer<*>?, Value: CPointer<*>?, Data: CPointer<*>?, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?, MessageNumber: CPointer<*>?): UInt = proc(procs, 104, "WLDAP32.dll", "ldap_compare_ext").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(Attr), address(Value), address(Data), address(ServerControls), address(ClientControls), address(MessageNumber)).toUInt()

fun ldap_compare_ext(ld: CValuesRef<*>?, dn: CValuesRef<*>?, Attr: CValuesRef<*>?, Value: CValuesRef<*>?, Data: CValuesRef<*>?, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?, MessageNumber: CValuesRef<*>?): UInt = memScoped { ldap_compare_ext(ld?.getPointer(this), dn?.getPointer(this), Attr?.getPointer(this), Value?.getPointer(this), Data?.getPointer(this), ServerControls?.getPointer(this), ClientControls?.getPointer(this), MessageNumber?.getPointer(this)) }

fun ldap_compare_ext_s(ld: CPointer<*>?, dn: CPointer<*>?, Attr: CPointer<*>?, Value: CPointer<*>?, Data: CPointer<*>?, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?): UInt = proc(procs, 105, "WLDAP32.dll", "ldap_compare_ext_s").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(Attr), address(Value), address(Data), address(ServerControls), address(ClientControls)).toUInt()

fun ldap_compare_ext_s(ld: CValuesRef<*>?, dn: CValuesRef<*>?, Attr: CValuesRef<*>?, Value: CValuesRef<*>?, Data: CValuesRef<*>?, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?): UInt = memScoped { ldap_compare_ext_s(ld?.getPointer(this), dn?.getPointer(this), Attr?.getPointer(this), Value?.getPointer(this), Data?.getPointer(this), ServerControls?.getPointer(this), ClientControls?.getPointer(this)) }

fun ldap_deleteW(ld: CPointer<*>?, dn: CPointer<*>?): UInt = proc(procs, 106, "WLDAP32.dll", "ldap_deleteW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ld), address(dn)).toUInt()

fun ldap_deleteW(ld: CValuesRef<*>?, dn: CValuesRef<*>?): UInt = memScoped { ldap_deleteW(ld?.getPointer(this), dn?.getPointer(this)) }

fun ldap_deleteA(ld: CPointer<*>?, dn: CPointer<*>?): UInt = proc(procs, 107, "WLDAP32.dll", "ldap_deleteA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ld), address(dn)).toUInt()

fun ldap_deleteA(ld: CValuesRef<*>?, dn: CValuesRef<*>?): UInt = memScoped { ldap_deleteA(ld?.getPointer(this), dn?.getPointer(this)) }

fun ldap_delete_sW(ld: CPointer<*>?, dn: CPointer<*>?): UInt = proc(procs, 108, "WLDAP32.dll", "ldap_delete_sW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ld), address(dn)).toUInt()

fun ldap_delete_sW(ld: CValuesRef<*>?, dn: CValuesRef<*>?): UInt = memScoped { ldap_delete_sW(ld?.getPointer(this), dn?.getPointer(this)) }

fun ldap_delete_sA(ld: CPointer<*>?, dn: CPointer<*>?): UInt = proc(procs, 109, "WLDAP32.dll", "ldap_delete_sA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ld), address(dn)).toUInt()

fun ldap_delete_sA(ld: CValuesRef<*>?, dn: CValuesRef<*>?): UInt = memScoped { ldap_delete_sA(ld?.getPointer(this), dn?.getPointer(this)) }

fun ldap_delete_extW(ld: CPointer<*>?, dn: CPointer<*>?, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?, MessageNumber: CPointer<*>?): UInt = proc(procs, 110, "WLDAP32.dll", "ldap_delete_extW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(ServerControls), address(ClientControls), address(MessageNumber)).toUInt()

fun ldap_delete_extW(ld: CValuesRef<*>?, dn: CValuesRef<*>?, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?, MessageNumber: CValuesRef<*>?): UInt = memScoped { ldap_delete_extW(ld?.getPointer(this), dn?.getPointer(this), ServerControls?.getPointer(this), ClientControls?.getPointer(this), MessageNumber?.getPointer(this)) }

fun ldap_delete_extA(ld: CPointer<*>?, dn: CPointer<*>?, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?, MessageNumber: CPointer<*>?): UInt = proc(procs, 111, "WLDAP32.dll", "ldap_delete_extA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(ServerControls), address(ClientControls), address(MessageNumber)).toUInt()

fun ldap_delete_extA(ld: CValuesRef<*>?, dn: CValuesRef<*>?, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?, MessageNumber: CValuesRef<*>?): UInt = memScoped { ldap_delete_extA(ld?.getPointer(this), dn?.getPointer(this), ServerControls?.getPointer(this), ClientControls?.getPointer(this), MessageNumber?.getPointer(this)) }

fun ldap_delete_ext_sW(ld: CPointer<*>?, dn: CPointer<*>?, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?): UInt = proc(procs, 112, "WLDAP32.dll", "ldap_delete_ext_sW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(ServerControls), address(ClientControls)).toUInt()

fun ldap_delete_ext_sW(ld: CValuesRef<*>?, dn: CValuesRef<*>?, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?): UInt = memScoped { ldap_delete_ext_sW(ld?.getPointer(this), dn?.getPointer(this), ServerControls?.getPointer(this), ClientControls?.getPointer(this)) }

fun ldap_delete_ext_sA(ld: CPointer<*>?, dn: CPointer<*>?, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?): UInt = proc(procs, 113, "WLDAP32.dll", "ldap_delete_ext_sA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(ServerControls), address(ClientControls)).toUInt()

fun ldap_delete_ext_sA(ld: CValuesRef<*>?, dn: CValuesRef<*>?, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?): UInt = memScoped { ldap_delete_ext_sA(ld?.getPointer(this), dn?.getPointer(this), ServerControls?.getPointer(this), ClientControls?.getPointer(this)) }

fun ldap_delete(ld: CPointer<*>?, dn: CPointer<*>?): UInt = proc(procs, 114, "WLDAP32.dll", "ldap_delete").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ld), address(dn)).toUInt()

fun ldap_delete(ld: CValuesRef<*>?, dn: CValuesRef<*>?): UInt = memScoped { ldap_delete(ld?.getPointer(this), dn?.getPointer(this)) }

fun ldap_delete_s(ld: CPointer<*>?, dn: CPointer<*>?): UInt = proc(procs, 115, "WLDAP32.dll", "ldap_delete_s").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ld), address(dn)).toUInt()

fun ldap_delete_s(ld: CValuesRef<*>?, dn: CValuesRef<*>?): UInt = memScoped { ldap_delete_s(ld?.getPointer(this), dn?.getPointer(this)) }

fun ldap_delete_ext(ld: CPointer<*>?, dn: CPointer<*>?, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?, MessageNumber: CPointer<*>?): UInt = proc(procs, 116, "WLDAP32.dll", "ldap_delete_ext").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(ServerControls), address(ClientControls), address(MessageNumber)).toUInt()

fun ldap_delete_ext(ld: CValuesRef<*>?, dn: CValuesRef<*>?, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?, MessageNumber: CValuesRef<*>?): UInt = memScoped { ldap_delete_ext(ld?.getPointer(this), dn?.getPointer(this), ServerControls?.getPointer(this), ClientControls?.getPointer(this), MessageNumber?.getPointer(this)) }

fun ldap_delete_ext_s(ld: CPointer<*>?, dn: CPointer<*>?, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?): UInt = proc(procs, 117, "WLDAP32.dll", "ldap_delete_ext_s").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(ld), address(dn), address(ServerControls), address(ClientControls)).toUInt()

fun ldap_delete_ext_s(ld: CValuesRef<*>?, dn: CValuesRef<*>?, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?): UInt = memScoped { ldap_delete_ext_s(ld?.getPointer(this), dn?.getPointer(this), ServerControls?.getPointer(this), ClientControls?.getPointer(this)) }

fun ldap_abandon(ld: CPointer<*>?, msgid: UInt): UInt = proc(procs, 118, "WLDAP32.dll", "ldap_abandon").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(ld), msgid.toInt()).toUInt()

fun ldap_abandon(ld: CValuesRef<*>?, msgid: UInt): UInt = memScoped { ldap_abandon(ld?.getPointer(this), msgid) }

fun ldap_result(ld: CPointer<*>?, msgid: UInt, all: UInt, timeout: CPointer<*>?, res: CPointer<*>?): UInt = proc(procs, 119, "WLDAP32.dll", "ldap_result").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(ld), msgid.toInt(), all.toInt(), address(timeout), address(res)).toUInt()

fun ldap_result(ld: CValuesRef<*>?, msgid: UInt, all: UInt, timeout: CValuesRef<*>?, res: CValuesRef<*>?): UInt = memScoped { ldap_result(ld?.getPointer(this), msgid, all, timeout?.getPointer(this), res?.getPointer(this)) }

fun ldap_msgfree(res: CPointer<*>?): UInt = proc(procs, 120, "WLDAP32.dll", "ldap_msgfree").toCPointer<CFunction<(Long) -> Int>>()!!(address(res)).toUInt()

fun ldap_msgfree(res: CValuesRef<*>?): UInt = memScoped { ldap_msgfree(res?.getPointer(this)) }

fun ldap_result2error(ld: CPointer<*>?, res: CPointer<*>?, freeit: UInt): UInt = proc(procs, 121, "WLDAP32.dll", "ldap_result2error").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(ld), address(res), freeit.toInt()).toUInt()

fun ldap_result2error(ld: CValuesRef<*>?, res: CValuesRef<*>?, freeit: UInt): UInt = memScoped { ldap_result2error(ld?.getPointer(this), res?.getPointer(this), freeit) }

fun ldap_parse_resultW(Connection: CPointer<*>?, ResultMessage: CPointer<*>?, ReturnCode: CPointer<*>?, MatchedDNs: CPointer<*>?, ErrorMessage: CPointer<*>?, Referrals: CPointer<*>?, ServerControls: CPointer<*>?, Freeit: UByte): UInt = proc(procs, 122, "WLDAP32.dll", "ldap_parse_resultW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(Connection), address(ResultMessage), address(ReturnCode), address(MatchedDNs), address(ErrorMessage), address(Referrals), address(ServerControls), Freeit.toInt()).toUInt()

fun ldap_parse_resultW(Connection: CValuesRef<*>?, ResultMessage: CValuesRef<*>?, ReturnCode: CValuesRef<*>?, MatchedDNs: CValuesRef<*>?, ErrorMessage: CValuesRef<*>?, Referrals: CValuesRef<*>?, ServerControls: CValuesRef<*>?, Freeit: UByte): UInt = memScoped { ldap_parse_resultW(Connection?.getPointer(this), ResultMessage?.getPointer(this), ReturnCode?.getPointer(this), MatchedDNs?.getPointer(this), ErrorMessage?.getPointer(this), Referrals?.getPointer(this), ServerControls?.getPointer(this), Freeit) }

fun ldap_parse_resultA(Connection: CPointer<*>?, ResultMessage: CPointer<*>?, ReturnCode: CPointer<*>?, MatchedDNs: CPointer<*>?, ErrorMessage: CPointer<*>?, Referrals: CPointer<*>?, ServerControls: CPointer<*>?, Freeit: UByte): UInt = proc(procs, 123, "WLDAP32.dll", "ldap_parse_resultA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(Connection), address(ResultMessage), address(ReturnCode), address(MatchedDNs), address(ErrorMessage), address(Referrals), address(ServerControls), Freeit.toInt()).toUInt()

fun ldap_parse_resultA(Connection: CValuesRef<*>?, ResultMessage: CValuesRef<*>?, ReturnCode: CValuesRef<*>?, MatchedDNs: CValuesRef<*>?, ErrorMessage: CValuesRef<*>?, Referrals: CValuesRef<*>?, ServerControls: CValuesRef<*>?, Freeit: UByte): UInt = memScoped { ldap_parse_resultA(Connection?.getPointer(this), ResultMessage?.getPointer(this), ReturnCode?.getPointer(this), MatchedDNs?.getPointer(this), ErrorMessage?.getPointer(this), Referrals?.getPointer(this), ServerControls?.getPointer(this), Freeit) }

fun ldap_parse_extended_resultA(Connection: CPointer<*>?, ResultMessage: CPointer<*>?, ResultOID: CPointer<*>?, ResultData: CPointer<*>?, Freeit: UByte): UInt = proc(procs, 124, "WLDAP32.dll", "ldap_parse_extended_resultA").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(Connection), address(ResultMessage), address(ResultOID), address(ResultData), Freeit.toInt()).toUInt()

fun ldap_parse_extended_resultA(Connection: CValuesRef<*>?, ResultMessage: CValuesRef<*>?, ResultOID: CValuesRef<*>?, ResultData: CValuesRef<*>?, Freeit: UByte): UInt = memScoped { ldap_parse_extended_resultA(Connection?.getPointer(this), ResultMessage?.getPointer(this), ResultOID?.getPointer(this), ResultData?.getPointer(this), Freeit) }

fun ldap_parse_extended_resultW(Connection: CPointer<*>?, ResultMessage: CPointer<*>?, ResultOID: CPointer<*>?, ResultData: CPointer<*>?, Freeit: UByte): UInt = proc(procs, 125, "WLDAP32.dll", "ldap_parse_extended_resultW").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(Connection), address(ResultMessage), address(ResultOID), address(ResultData), Freeit.toInt()).toUInt()

fun ldap_parse_extended_resultW(Connection: CValuesRef<*>?, ResultMessage: CValuesRef<*>?, ResultOID: CValuesRef<*>?, ResultData: CValuesRef<*>?, Freeit: UByte): UInt = memScoped { ldap_parse_extended_resultW(Connection?.getPointer(this), ResultMessage?.getPointer(this), ResultOID?.getPointer(this), ResultData?.getPointer(this), Freeit) }

fun ldap_controls_freeA(Controls: CPointer<*>?): UInt = proc(procs, 126, "WLDAP32.dll", "ldap_controls_freeA").toCPointer<CFunction<(Long) -> Int>>()!!(address(Controls)).toUInt()

fun ldap_controls_freeA(Controls: CValuesRef<*>?): UInt = memScoped { ldap_controls_freeA(Controls?.getPointer(this)) }

fun ldap_control_freeA(Controls: CPointer<*>?): UInt = proc(procs, 127, "WLDAP32.dll", "ldap_control_freeA").toCPointer<CFunction<(Long) -> Int>>()!!(address(Controls)).toUInt()

fun ldap_control_freeA(Controls: CValuesRef<*>?): UInt = memScoped { ldap_control_freeA(Controls?.getPointer(this)) }

fun ldap_controls_freeW(Control: CPointer<*>?): UInt = proc(procs, 128, "WLDAP32.dll", "ldap_controls_freeW").toCPointer<CFunction<(Long) -> Int>>()!!(address(Control)).toUInt()

fun ldap_controls_freeW(Control: CValuesRef<*>?): UInt = memScoped { ldap_controls_freeW(Control?.getPointer(this)) }

fun ldap_control_freeW(Control: CPointer<*>?): UInt = proc(procs, 129, "WLDAP32.dll", "ldap_control_freeW").toCPointer<CFunction<(Long) -> Int>>()!!(address(Control)).toUInt()

fun ldap_control_freeW(Control: CValuesRef<*>?): UInt = memScoped { ldap_control_freeW(Control?.getPointer(this)) }

fun ldap_free_controlsW(Controls: CPointer<*>?): UInt = proc(procs, 130, "WLDAP32.dll", "ldap_free_controlsW").toCPointer<CFunction<(Long) -> Int>>()!!(address(Controls)).toUInt()

fun ldap_free_controlsW(Controls: CValuesRef<*>?): UInt = memScoped { ldap_free_controlsW(Controls?.getPointer(this)) }

fun ldap_free_controlsA(Controls: CPointer<*>?): UInt = proc(procs, 131, "WLDAP32.dll", "ldap_free_controlsA").toCPointer<CFunction<(Long) -> Int>>()!!(address(Controls)).toUInt()

fun ldap_free_controlsA(Controls: CValuesRef<*>?): UInt = memScoped { ldap_free_controlsA(Controls?.getPointer(this)) }

fun ldap_parse_result(Connection: CPointer<*>?, ResultMessage: CPointer<*>?, ReturnCode: CPointer<*>?, MatchedDNs: CPointer<*>?, ErrorMessage: CPointer<*>?, Referrals: CPointer<*>?, ServerControls: CPointer<*>?, Freeit: UByte): UInt = proc(procs, 132, "WLDAP32.dll", "ldap_parse_result").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(Connection), address(ResultMessage), address(ReturnCode), address(MatchedDNs), address(ErrorMessage), address(Referrals), address(ServerControls), Freeit.toInt()).toUInt()

fun ldap_parse_result(Connection: CValuesRef<*>?, ResultMessage: CValuesRef<*>?, ReturnCode: CValuesRef<*>?, MatchedDNs: CValuesRef<*>?, ErrorMessage: CValuesRef<*>?, Referrals: CValuesRef<*>?, ServerControls: CValuesRef<*>?, Freeit: UByte): UInt = memScoped { ldap_parse_result(Connection?.getPointer(this), ResultMessage?.getPointer(this), ReturnCode?.getPointer(this), MatchedDNs?.getPointer(this), ErrorMessage?.getPointer(this), Referrals?.getPointer(this), ServerControls?.getPointer(this), Freeit) }

fun ldap_controls_free(Controls: CPointer<*>?): UInt = proc(procs, 133, "WLDAP32.dll", "ldap_controls_free").toCPointer<CFunction<(Long) -> Int>>()!!(address(Controls)).toUInt()

fun ldap_controls_free(Controls: CValuesRef<*>?): UInt = memScoped { ldap_controls_free(Controls?.getPointer(this)) }

fun ldap_control_free(Control: CPointer<*>?): UInt = proc(procs, 134, "WLDAP32.dll", "ldap_control_free").toCPointer<CFunction<(Long) -> Int>>()!!(address(Control)).toUInt()

fun ldap_control_free(Control: CValuesRef<*>?): UInt = memScoped { ldap_control_free(Control?.getPointer(this)) }

fun ldap_free_controls(Controls: CPointer<*>?): UInt = proc(procs, 135, "WLDAP32.dll", "ldap_free_controls").toCPointer<CFunction<(Long) -> Int>>()!!(address(Controls)).toUInt()

fun ldap_free_controls(Controls: CValuesRef<*>?): UInt = memScoped { ldap_free_controls(Controls?.getPointer(this)) }

fun ldap_err2stringW(err: UInt): COpaquePointer? = proc(procs, 136, "WLDAP32.dll", "ldap_err2stringW").toCPointer<CFunction<(Int) -> Long>>()!!(err.toInt()).toCPointer<COpaque>()

fun ldap_err2stringA(err: UInt): COpaquePointer? = proc(procs, 137, "WLDAP32.dll", "ldap_err2stringA").toCPointer<CFunction<(Int) -> Long>>()!!(err.toInt()).toCPointer<COpaque>()

fun ldap_err2string(err: UInt): COpaquePointer? = proc(procs, 138, "WLDAP32.dll", "ldap_err2string").toCPointer<CFunction<(Int) -> Long>>()!!(err.toInt()).toCPointer<COpaque>()

fun ldap_perror(ld: CPointer<*>?, msg: CPointer<*>?): Unit = proc(procs, 139, "WLDAP32.dll", "ldap_perror").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(ld), address(msg))

fun ldap_perror(ld: CValuesRef<*>?, msg: CValuesRef<*>?): Unit = memScoped { ldap_perror(ld?.getPointer(this), msg?.getPointer(this)) }

fun ldap_first_entry(ld: CPointer<*>?, res: CPointer<*>?): COpaquePointer? = proc(procs, 140, "WLDAP32.dll", "ldap_first_entry").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(ld), address(res)).toCPointer<COpaque>()

fun ldap_first_entry(ld: CValuesRef<*>?, res: CValuesRef<*>?): COpaquePointer? = memScoped { ldap_first_entry(ld?.getPointer(this), res?.getPointer(this)) }

fun ldap_next_entry(ld: CPointer<*>?, entry: CPointer<*>?): COpaquePointer? = proc(procs, 141, "WLDAP32.dll", "ldap_next_entry").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(ld), address(entry)).toCPointer<COpaque>()

fun ldap_next_entry(ld: CValuesRef<*>?, entry: CValuesRef<*>?): COpaquePointer? = memScoped { ldap_next_entry(ld?.getPointer(this), entry?.getPointer(this)) }

fun ldap_count_entries(ld: CPointer<*>?, res: CPointer<*>?): UInt = proc(procs, 142, "WLDAP32.dll", "ldap_count_entries").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ld), address(res)).toUInt()

fun ldap_count_entries(ld: CValuesRef<*>?, res: CValuesRef<*>?): UInt = memScoped { ldap_count_entries(ld?.getPointer(this), res?.getPointer(this)) }

fun ldap_first_attributeW(ld: CPointer<*>?, entry: CPointer<*>?, ptr0: CPointer<*>?): COpaquePointer? = proc(procs, 143, "WLDAP32.dll", "ldap_first_attributeW").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(ld), address(entry), address(ptr0)).toCPointer<COpaque>()

fun ldap_first_attributeW(ld: CValuesRef<*>?, entry: CValuesRef<*>?, ptr0: CValuesRef<*>?): COpaquePointer? = memScoped { ldap_first_attributeW(ld?.getPointer(this), entry?.getPointer(this), ptr0?.getPointer(this)) }

fun ldap_first_attributeA(ld: CPointer<*>?, entry: CPointer<*>?, ptr0: CPointer<*>?): COpaquePointer? = proc(procs, 144, "WLDAP32.dll", "ldap_first_attributeA").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(ld), address(entry), address(ptr0)).toCPointer<COpaque>()

fun ldap_first_attributeA(ld: CValuesRef<*>?, entry: CValuesRef<*>?, ptr0: CValuesRef<*>?): COpaquePointer? = memScoped { ldap_first_attributeA(ld?.getPointer(this), entry?.getPointer(this), ptr0?.getPointer(this)) }

fun ldap_first_attribute(ld: CPointer<*>?, entry: CPointer<*>?, ptr0: CPointer<*>?): COpaquePointer? = proc(procs, 145, "WLDAP32.dll", "ldap_first_attribute").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(ld), address(entry), address(ptr0)).toCPointer<COpaque>()

fun ldap_first_attribute(ld: CValuesRef<*>?, entry: CValuesRef<*>?, ptr0: CValuesRef<*>?): COpaquePointer? = memScoped { ldap_first_attribute(ld?.getPointer(this), entry?.getPointer(this), ptr0?.getPointer(this)) }

fun ldap_next_attributeW(ld: CPointer<*>?, entry: CPointer<*>?, ptr0: CPointer<*>?): COpaquePointer? = proc(procs, 146, "WLDAP32.dll", "ldap_next_attributeW").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(ld), address(entry), address(ptr0)).toCPointer<COpaque>()

fun ldap_next_attributeW(ld: CValuesRef<*>?, entry: CValuesRef<*>?, ptr0: CValuesRef<*>?): COpaquePointer? = memScoped { ldap_next_attributeW(ld?.getPointer(this), entry?.getPointer(this), ptr0?.getPointer(this)) }

fun ldap_next_attributeA(ld: CPointer<*>?, entry: CPointer<*>?, ptr0: CPointer<*>?): COpaquePointer? = proc(procs, 147, "WLDAP32.dll", "ldap_next_attributeA").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(ld), address(entry), address(ptr0)).toCPointer<COpaque>()

fun ldap_next_attributeA(ld: CValuesRef<*>?, entry: CValuesRef<*>?, ptr0: CValuesRef<*>?): COpaquePointer? = memScoped { ldap_next_attributeA(ld?.getPointer(this), entry?.getPointer(this), ptr0?.getPointer(this)) }

fun ldap_next_attribute(ld: CPointer<*>?, entry: CPointer<*>?, ptr0: CPointer<*>?): COpaquePointer? = proc(procs, 148, "WLDAP32.dll", "ldap_next_attribute").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(ld), address(entry), address(ptr0)).toCPointer<COpaque>()

fun ldap_next_attribute(ld: CValuesRef<*>?, entry: CValuesRef<*>?, ptr0: CValuesRef<*>?): COpaquePointer? = memScoped { ldap_next_attribute(ld?.getPointer(this), entry?.getPointer(this), ptr0?.getPointer(this)) }

fun ldap_get_valuesW(ld: CPointer<*>?, entry: CPointer<*>?, attr: CPointer<*>?): COpaquePointer? = proc(procs, 149, "WLDAP32.dll", "ldap_get_valuesW").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(ld), address(entry), address(attr)).toCPointer<COpaque>()

fun ldap_get_valuesW(ld: CValuesRef<*>?, entry: CValuesRef<*>?, attr: CValuesRef<*>?): COpaquePointer? = memScoped { ldap_get_valuesW(ld?.getPointer(this), entry?.getPointer(this), attr?.getPointer(this)) }

fun ldap_get_valuesA(ld: CPointer<*>?, entry: CPointer<*>?, attr: CPointer<*>?): COpaquePointer? = proc(procs, 150, "WLDAP32.dll", "ldap_get_valuesA").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(ld), address(entry), address(attr)).toCPointer<COpaque>()

fun ldap_get_valuesA(ld: CValuesRef<*>?, entry: CValuesRef<*>?, attr: CValuesRef<*>?): COpaquePointer? = memScoped { ldap_get_valuesA(ld?.getPointer(this), entry?.getPointer(this), attr?.getPointer(this)) }

fun ldap_get_values(ld: CPointer<*>?, entry: CPointer<*>?, attr: CPointer<*>?): COpaquePointer? = proc(procs, 151, "WLDAP32.dll", "ldap_get_values").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(ld), address(entry), address(attr)).toCPointer<COpaque>()

fun ldap_get_values(ld: CValuesRef<*>?, entry: CValuesRef<*>?, attr: CValuesRef<*>?): COpaquePointer? = memScoped { ldap_get_values(ld?.getPointer(this), entry?.getPointer(this), attr?.getPointer(this)) }

fun ldap_get_values_lenW(ExternalHandle: CPointer<*>?, Message: CPointer<*>?, attr: CPointer<*>?): COpaquePointer? = proc(procs, 152, "WLDAP32.dll", "ldap_get_values_lenW").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(ExternalHandle), address(Message), address(attr)).toCPointer<COpaque>()

fun ldap_get_values_lenW(ExternalHandle: CValuesRef<*>?, Message: CValuesRef<*>?, attr: CValuesRef<*>?): COpaquePointer? = memScoped { ldap_get_values_lenW(ExternalHandle?.getPointer(this), Message?.getPointer(this), attr?.getPointer(this)) }

fun ldap_get_values_lenA(ExternalHandle: CPointer<*>?, Message: CPointer<*>?, attr: CPointer<*>?): COpaquePointer? = proc(procs, 153, "WLDAP32.dll", "ldap_get_values_lenA").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(ExternalHandle), address(Message), address(attr)).toCPointer<COpaque>()

fun ldap_get_values_lenA(ExternalHandle: CValuesRef<*>?, Message: CValuesRef<*>?, attr: CValuesRef<*>?): COpaquePointer? = memScoped { ldap_get_values_lenA(ExternalHandle?.getPointer(this), Message?.getPointer(this), attr?.getPointer(this)) }

fun ldap_get_values_len(ExternalHandle: CPointer<*>?, Message: CPointer<*>?, attr: CPointer<*>?): COpaquePointer? = proc(procs, 154, "WLDAP32.dll", "ldap_get_values_len").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(ExternalHandle), address(Message), address(attr)).toCPointer<COpaque>()

fun ldap_get_values_len(ExternalHandle: CValuesRef<*>?, Message: CValuesRef<*>?, attr: CValuesRef<*>?): COpaquePointer? = memScoped { ldap_get_values_len(ExternalHandle?.getPointer(this), Message?.getPointer(this), attr?.getPointer(this)) }

fun ldap_count_valuesW(vals: CPointer<*>?): UInt = proc(procs, 155, "WLDAP32.dll", "ldap_count_valuesW").toCPointer<CFunction<(Long) -> Int>>()!!(address(vals)).toUInt()

fun ldap_count_valuesW(vals: CValuesRef<*>?): UInt = memScoped { ldap_count_valuesW(vals?.getPointer(this)) }

fun ldap_count_valuesA(vals: CPointer<*>?): UInt = proc(procs, 156, "WLDAP32.dll", "ldap_count_valuesA").toCPointer<CFunction<(Long) -> Int>>()!!(address(vals)).toUInt()

fun ldap_count_valuesA(vals: CValuesRef<*>?): UInt = memScoped { ldap_count_valuesA(vals?.getPointer(this)) }

fun ldap_count_values(vals: CPointer<*>?): UInt = proc(procs, 157, "WLDAP32.dll", "ldap_count_values").toCPointer<CFunction<(Long) -> Int>>()!!(address(vals)).toUInt()

fun ldap_count_values(vals: CValuesRef<*>?): UInt = memScoped { ldap_count_values(vals?.getPointer(this)) }

fun ldap_count_values_len(vals: CPointer<*>?): UInt = proc(procs, 158, "WLDAP32.dll", "ldap_count_values_len").toCPointer<CFunction<(Long) -> Int>>()!!(address(vals)).toUInt()

fun ldap_count_values_len(vals: CValuesRef<*>?): UInt = memScoped { ldap_count_values_len(vals?.getPointer(this)) }

fun ldap_value_freeW(vals: CPointer<*>?): UInt = proc(procs, 159, "WLDAP32.dll", "ldap_value_freeW").toCPointer<CFunction<(Long) -> Int>>()!!(address(vals)).toUInt()

fun ldap_value_freeW(vals: CValuesRef<*>?): UInt = memScoped { ldap_value_freeW(vals?.getPointer(this)) }

fun ldap_value_freeA(vals: CPointer<*>?): UInt = proc(procs, 160, "WLDAP32.dll", "ldap_value_freeA").toCPointer<CFunction<(Long) -> Int>>()!!(address(vals)).toUInt()

fun ldap_value_freeA(vals: CValuesRef<*>?): UInt = memScoped { ldap_value_freeA(vals?.getPointer(this)) }

fun ldap_value_free(vals: CPointer<*>?): UInt = proc(procs, 161, "WLDAP32.dll", "ldap_value_free").toCPointer<CFunction<(Long) -> Int>>()!!(address(vals)).toUInt()

fun ldap_value_free(vals: CValuesRef<*>?): UInt = memScoped { ldap_value_free(vals?.getPointer(this)) }

fun ldap_value_free_len(vals: CPointer<*>?): UInt = proc(procs, 162, "WLDAP32.dll", "ldap_value_free_len").toCPointer<CFunction<(Long) -> Int>>()!!(address(vals)).toUInt()

fun ldap_value_free_len(vals: CValuesRef<*>?): UInt = memScoped { ldap_value_free_len(vals?.getPointer(this)) }

fun ldap_get_dnW(ld: CPointer<*>?, entry: CPointer<*>?): COpaquePointer? = proc(procs, 163, "WLDAP32.dll", "ldap_get_dnW").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(ld), address(entry)).toCPointer<COpaque>()

fun ldap_get_dnW(ld: CValuesRef<*>?, entry: CValuesRef<*>?): COpaquePointer? = memScoped { ldap_get_dnW(ld?.getPointer(this), entry?.getPointer(this)) }

fun ldap_get_dnA(ld: CPointer<*>?, entry: CPointer<*>?): COpaquePointer? = proc(procs, 164, "WLDAP32.dll", "ldap_get_dnA").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(ld), address(entry)).toCPointer<COpaque>()

fun ldap_get_dnA(ld: CValuesRef<*>?, entry: CValuesRef<*>?): COpaquePointer? = memScoped { ldap_get_dnA(ld?.getPointer(this), entry?.getPointer(this)) }

fun ldap_get_dn(ld: CPointer<*>?, entry: CPointer<*>?): COpaquePointer? = proc(procs, 165, "WLDAP32.dll", "ldap_get_dn").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(ld), address(entry)).toCPointer<COpaque>()

fun ldap_get_dn(ld: CValuesRef<*>?, entry: CValuesRef<*>?): COpaquePointer? = memScoped { ldap_get_dn(ld?.getPointer(this), entry?.getPointer(this)) }

fun ldap_explode_dnW(dn: CPointer<*>?, notypes: UInt): COpaquePointer? = proc(procs, 166, "WLDAP32.dll", "ldap_explode_dnW").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(dn), notypes.toInt()).toCPointer<COpaque>()

fun ldap_explode_dnW(dn: CValuesRef<*>?, notypes: UInt): COpaquePointer? = memScoped { ldap_explode_dnW(dn?.getPointer(this), notypes) }

fun ldap_explode_dnA(dn: CPointer<*>?, notypes: UInt): COpaquePointer? = proc(procs, 167, "WLDAP32.dll", "ldap_explode_dnA").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(dn), notypes.toInt()).toCPointer<COpaque>()

fun ldap_explode_dnA(dn: CValuesRef<*>?, notypes: UInt): COpaquePointer? = memScoped { ldap_explode_dnA(dn?.getPointer(this), notypes) }

fun ldap_explode_dn(dn: CPointer<*>?, notypes: UInt): COpaquePointer? = proc(procs, 168, "WLDAP32.dll", "ldap_explode_dn").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(dn), notypes.toInt()).toCPointer<COpaque>()

fun ldap_explode_dn(dn: CValuesRef<*>?, notypes: UInt): COpaquePointer? = memScoped { ldap_explode_dn(dn?.getPointer(this), notypes) }

fun ldap_dn2ufnW(dn: CPointer<*>?): COpaquePointer? = proc(procs, 169, "WLDAP32.dll", "ldap_dn2ufnW").toCPointer<CFunction<(Long) -> Long>>()!!(address(dn)).toCPointer<COpaque>()

fun ldap_dn2ufnW(dn: CValuesRef<*>?): COpaquePointer? = memScoped { ldap_dn2ufnW(dn?.getPointer(this)) }

fun ldap_dn2ufnA(dn: CPointer<*>?): COpaquePointer? = proc(procs, 170, "WLDAP32.dll", "ldap_dn2ufnA").toCPointer<CFunction<(Long) -> Long>>()!!(address(dn)).toCPointer<COpaque>()

fun ldap_dn2ufnA(dn: CValuesRef<*>?): COpaquePointer? = memScoped { ldap_dn2ufnA(dn?.getPointer(this)) }

fun ldap_dn2ufn(dn: CPointer<*>?): COpaquePointer? = proc(procs, 171, "WLDAP32.dll", "ldap_dn2ufn").toCPointer<CFunction<(Long) -> Long>>()!!(address(dn)).toCPointer<COpaque>()

fun ldap_dn2ufn(dn: CValuesRef<*>?): COpaquePointer? = memScoped { ldap_dn2ufn(dn?.getPointer(this)) }

fun ldap_memfreeW(Block: CPointer<*>?): Unit = proc(procs, 172, "WLDAP32.dll", "ldap_memfreeW").toCPointer<CFunction<(Long) -> Unit>>()!!(address(Block))

fun ldap_memfreeW(Block: CValuesRef<*>?): Unit = memScoped { ldap_memfreeW(Block?.getPointer(this)) }

fun ldap_memfreeA(Block: CPointer<*>?): Unit = proc(procs, 173, "WLDAP32.dll", "ldap_memfreeA").toCPointer<CFunction<(Long) -> Unit>>()!!(address(Block))

fun ldap_memfreeA(Block: CValuesRef<*>?): Unit = memScoped { ldap_memfreeA(Block?.getPointer(this)) }

fun ber_bvfree(bv: CPointer<*>?): Unit = proc(procs, 174, "WLDAP32.dll", "ber_bvfree").toCPointer<CFunction<(Long) -> Unit>>()!!(address(bv))

fun ber_bvfree(bv: CValuesRef<*>?): Unit = memScoped { ber_bvfree(bv?.getPointer(this)) }

fun ldap_memfree(Block: CPointer<*>?): Unit = proc(procs, 175, "WLDAP32.dll", "ldap_memfree").toCPointer<CFunction<(Long) -> Unit>>()!!(address(Block))

fun ldap_memfree(Block: CValuesRef<*>?): Unit = memScoped { ldap_memfree(Block?.getPointer(this)) }

fun ldap_ufn2dnW(ufn: CPointer<*>?, pDn: CPointer<*>?): UInt = proc(procs, 176, "WLDAP32.dll", "ldap_ufn2dnW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ufn), address(pDn)).toUInt()

fun ldap_ufn2dnW(ufn: CValuesRef<*>?, pDn: CValuesRef<*>?): UInt = memScoped { ldap_ufn2dnW(ufn?.getPointer(this), pDn?.getPointer(this)) }

fun ldap_ufn2dnA(ufn: CPointer<*>?, pDn: CPointer<*>?): UInt = proc(procs, 177, "WLDAP32.dll", "ldap_ufn2dnA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ufn), address(pDn)).toUInt()

fun ldap_ufn2dnA(ufn: CValuesRef<*>?, pDn: CValuesRef<*>?): UInt = memScoped { ldap_ufn2dnA(ufn?.getPointer(this), pDn?.getPointer(this)) }

fun ldap_ufn2dn(ufn: CPointer<*>?, pDn: CPointer<*>?): UInt = proc(procs, 178, "WLDAP32.dll", "ldap_ufn2dn").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ufn), address(pDn)).toUInt()

fun ldap_ufn2dn(ufn: CValuesRef<*>?, pDn: CValuesRef<*>?): UInt = memScoped { ldap_ufn2dn(ufn?.getPointer(this), pDn?.getPointer(this)) }

fun ldap_startup(version: CPointer<*>?, Instance: CPointer<*>?): UInt = proc(procs, 179, "WLDAP32.dll", "ldap_startup").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(version), address(Instance)).toUInt()

fun ldap_startup(version: CValuesRef<*>?, Instance: CValuesRef<*>?): UInt = memScoped { ldap_startup(version?.getPointer(this), Instance?.getPointer(this)) }

fun ldap_cleanup(hInstance: CPointer<*>?): UInt = proc(procs, 180, "WLDAP32.dll", "ldap_cleanup").toCPointer<CFunction<(Long) -> Int>>()!!(address(hInstance)).toUInt()

fun ldap_cleanup(hInstance: CValuesRef<*>?): UInt = memScoped { ldap_cleanup(hInstance?.getPointer(this)) }

fun ldap_escape_filter_elementW(sourceFilterElement: CPointer<*>?, sourceLength: UInt, destFilterElement: CPointer<*>?, destLength: UInt): UInt = proc(procs, 181, "WLDAP32.dll", "ldap_escape_filter_elementW").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(sourceFilterElement), sourceLength.toInt(), address(destFilterElement), destLength.toInt()).toUInt()

fun ldap_escape_filter_elementW(sourceFilterElement: CValuesRef<*>?, sourceLength: UInt, destFilterElement: CValuesRef<*>?, destLength: UInt): UInt = memScoped { ldap_escape_filter_elementW(sourceFilterElement?.getPointer(this), sourceLength, destFilterElement?.getPointer(this), destLength) }

fun ldap_escape_filter_elementA(sourceFilterElement: CPointer<*>?, sourceLength: UInt, destFilterElement: CPointer<*>?, destLength: UInt): UInt = proc(procs, 182, "WLDAP32.dll", "ldap_escape_filter_elementA").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(sourceFilterElement), sourceLength.toInt(), address(destFilterElement), destLength.toInt()).toUInt()

fun ldap_escape_filter_elementA(sourceFilterElement: CValuesRef<*>?, sourceLength: UInt, destFilterElement: CValuesRef<*>?, destLength: UInt): UInt = memScoped { ldap_escape_filter_elementA(sourceFilterElement?.getPointer(this), sourceLength, destFilterElement?.getPointer(this), destLength) }

fun ldap_escape_filter_element(sourceFilterElement: CPointer<*>?, sourceLength: UInt, destFilterElement: CPointer<*>?, destLength: UInt): UInt = proc(procs, 183, "WLDAP32.dll", "ldap_escape_filter_element").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(sourceFilterElement), sourceLength.toInt(), address(destFilterElement), destLength.toInt()).toUInt()

fun ldap_escape_filter_element(sourceFilterElement: CValuesRef<*>?, sourceLength: UInt, destFilterElement: CValuesRef<*>?, destLength: UInt): UInt = memScoped { ldap_escape_filter_element(sourceFilterElement?.getPointer(this), sourceLength, destFilterElement?.getPointer(this), destLength) }

fun ldap_set_dbg_flags(NewFlags: UInt): UInt = proc(procs, 184, "WLDAP32.dll", "ldap_set_dbg_flags").toCPointer<CFunction<(Int) -> Int>>()!!(NewFlags.toInt()).toUInt()

fun ldap_set_dbg_routine(DebugPrintRoutine: CPointer<*>?): Unit = proc(procs, 185, "WLDAP32.dll", "ldap_set_dbg_routine").toCPointer<CFunction<(Long) -> Unit>>()!!(address(DebugPrintRoutine))

fun ldap_set_dbg_routine(DebugPrintRoutine: CValuesRef<*>?): Unit = memScoped { ldap_set_dbg_routine(DebugPrintRoutine?.getPointer(this)) }

fun LdapUTF8ToUnicode(lpSrcStr: CPointer<*>?, cchSrc: Int, lpDestStr: CPointer<*>?, cchDest: Int): Int = proc(procs, 186, "WLDAP32.dll", "LdapUTF8ToUnicode").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(lpSrcStr), cchSrc, address(lpDestStr), cchDest)

fun LdapUTF8ToUnicode(lpSrcStr: CValuesRef<*>?, cchSrc: Int, lpDestStr: CValuesRef<*>?, cchDest: Int): Int = memScoped { LdapUTF8ToUnicode(lpSrcStr?.getPointer(this), cchSrc, lpDestStr?.getPointer(this), cchDest) }

fun LdapUnicodeToUTF8(lpSrcStr: CPointer<*>?, cchSrc: Int, lpDestStr: CPointer<*>?, cchDest: Int): Int = proc(procs, 187, "WLDAP32.dll", "LdapUnicodeToUTF8").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(lpSrcStr), cchSrc, address(lpDestStr), cchDest)

fun LdapUnicodeToUTF8(lpSrcStr: CValuesRef<*>?, cchSrc: Int, lpDestStr: CValuesRef<*>?, cchDest: Int): Int = memScoped { LdapUnicodeToUTF8(lpSrcStr?.getPointer(this), cchSrc, lpDestStr?.getPointer(this), cchDest) }

fun ldap_create_sort_controlA(ExternalHandle: CPointer<*>?, SortKeys: CPointer<*>?, IsCritical: UByte, Control: CPointer<*>?): UInt = proc(procs, 188, "WLDAP32.dll", "ldap_create_sort_controlA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(ExternalHandle), address(SortKeys), IsCritical.toInt(), address(Control)).toUInt()

fun ldap_create_sort_controlA(ExternalHandle: CValuesRef<*>?, SortKeys: CValuesRef<*>?, IsCritical: UByte, Control: CValuesRef<*>?): UInt = memScoped { ldap_create_sort_controlA(ExternalHandle?.getPointer(this), SortKeys?.getPointer(this), IsCritical, Control?.getPointer(this)) }

fun ldap_create_sort_controlW(ExternalHandle: CPointer<*>?, SortKeys: CPointer<*>?, IsCritical: UByte, Control: CPointer<*>?): UInt = proc(procs, 189, "WLDAP32.dll", "ldap_create_sort_controlW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(ExternalHandle), address(SortKeys), IsCritical.toInt(), address(Control)).toUInt()

fun ldap_create_sort_controlW(ExternalHandle: CValuesRef<*>?, SortKeys: CValuesRef<*>?, IsCritical: UByte, Control: CValuesRef<*>?): UInt = memScoped { ldap_create_sort_controlW(ExternalHandle?.getPointer(this), SortKeys?.getPointer(this), IsCritical, Control?.getPointer(this)) }

fun ldap_parse_sort_controlA(ExternalHandle: CPointer<*>?, Control: CPointer<*>?, Result: CPointer<*>?, Attribute: CPointer<*>?): UInt = proc(procs, 190, "WLDAP32.dll", "ldap_parse_sort_controlA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(ExternalHandle), address(Control), address(Result), address(Attribute)).toUInt()

fun ldap_parse_sort_controlA(ExternalHandle: CValuesRef<*>?, Control: CValuesRef<*>?, Result: CValuesRef<*>?, Attribute: CValuesRef<*>?): UInt = memScoped { ldap_parse_sort_controlA(ExternalHandle?.getPointer(this), Control?.getPointer(this), Result?.getPointer(this), Attribute?.getPointer(this)) }

fun ldap_parse_sort_controlW(ExternalHandle: CPointer<*>?, Control: CPointer<*>?, Result: CPointer<*>?, Attribute: CPointer<*>?): UInt = proc(procs, 191, "WLDAP32.dll", "ldap_parse_sort_controlW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(ExternalHandle), address(Control), address(Result), address(Attribute)).toUInt()

fun ldap_parse_sort_controlW(ExternalHandle: CValuesRef<*>?, Control: CValuesRef<*>?, Result: CValuesRef<*>?, Attribute: CValuesRef<*>?): UInt = memScoped { ldap_parse_sort_controlW(ExternalHandle?.getPointer(this), Control?.getPointer(this), Result?.getPointer(this), Attribute?.getPointer(this)) }

fun ldap_create_sort_control(ExternalHandle: CPointer<*>?, SortKeys: CPointer<*>?, IsCritical: UByte, Control: CPointer<*>?): UInt = proc(procs, 192, "WLDAP32.dll", "ldap_create_sort_control").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(ExternalHandle), address(SortKeys), IsCritical.toInt(), address(Control)).toUInt()

fun ldap_create_sort_control(ExternalHandle: CValuesRef<*>?, SortKeys: CValuesRef<*>?, IsCritical: UByte, Control: CValuesRef<*>?): UInt = memScoped { ldap_create_sort_control(ExternalHandle?.getPointer(this), SortKeys?.getPointer(this), IsCritical, Control?.getPointer(this)) }

fun ldap_parse_sort_control(ExternalHandle: CPointer<*>?, Control: CPointer<*>?, Result: CPointer<*>?, Attribute: CPointer<*>?): UInt = proc(procs, 193, "WLDAP32.dll", "ldap_parse_sort_control").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(ExternalHandle), address(Control), address(Result), address(Attribute)).toUInt()

fun ldap_parse_sort_control(ExternalHandle: CValuesRef<*>?, Control: CValuesRef<*>?, Result: CValuesRef<*>?, Attribute: CValuesRef<*>?): UInt = memScoped { ldap_parse_sort_control(ExternalHandle?.getPointer(this), Control?.getPointer(this), Result?.getPointer(this), Attribute?.getPointer(this)) }

fun ldap_encode_sort_controlW(ExternalHandle: CPointer<*>?, SortKeys: CPointer<*>?, Control: CPointer<*>?, Criticality: UByte): UInt = proc(procs, 194, "WLDAP32.dll", "ldap_encode_sort_controlW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(ExternalHandle), address(SortKeys), address(Control), Criticality.toInt()).toUInt()

fun ldap_encode_sort_controlW(ExternalHandle: CValuesRef<*>?, SortKeys: CValuesRef<*>?, Control: CValuesRef<*>?, Criticality: UByte): UInt = memScoped { ldap_encode_sort_controlW(ExternalHandle?.getPointer(this), SortKeys?.getPointer(this), Control?.getPointer(this), Criticality) }

fun ldap_encode_sort_controlA(ExternalHandle: CPointer<*>?, SortKeys: CPointer<*>?, Control: CPointer<*>?, Criticality: UByte): UInt = proc(procs, 195, "WLDAP32.dll", "ldap_encode_sort_controlA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(ExternalHandle), address(SortKeys), address(Control), Criticality.toInt()).toUInt()

fun ldap_encode_sort_controlA(ExternalHandle: CValuesRef<*>?, SortKeys: CValuesRef<*>?, Control: CValuesRef<*>?, Criticality: UByte): UInt = memScoped { ldap_encode_sort_controlA(ExternalHandle?.getPointer(this), SortKeys?.getPointer(this), Control?.getPointer(this), Criticality) }

fun ldap_create_page_controlW(ExternalHandle: CPointer<*>?, PageSize: UInt, Cookie: CPointer<*>?, IsCritical: UByte, Control: CPointer<*>?): UInt = proc(procs, 196, "WLDAP32.dll", "ldap_create_page_controlW").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(ExternalHandle), PageSize.toInt(), address(Cookie), IsCritical.toInt(), address(Control)).toUInt()

fun ldap_create_page_controlW(ExternalHandle: CValuesRef<*>?, PageSize: UInt, Cookie: CValuesRef<*>?, IsCritical: UByte, Control: CValuesRef<*>?): UInt = memScoped { ldap_create_page_controlW(ExternalHandle?.getPointer(this), PageSize, Cookie?.getPointer(this), IsCritical, Control?.getPointer(this)) }

fun ldap_create_page_controlA(ExternalHandle: CPointer<*>?, PageSize: UInt, Cookie: CPointer<*>?, IsCritical: UByte, Control: CPointer<*>?): UInt = proc(procs, 197, "WLDAP32.dll", "ldap_create_page_controlA").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(ExternalHandle), PageSize.toInt(), address(Cookie), IsCritical.toInt(), address(Control)).toUInt()

fun ldap_create_page_controlA(ExternalHandle: CValuesRef<*>?, PageSize: UInt, Cookie: CValuesRef<*>?, IsCritical: UByte, Control: CValuesRef<*>?): UInt = memScoped { ldap_create_page_controlA(ExternalHandle?.getPointer(this), PageSize, Cookie?.getPointer(this), IsCritical, Control?.getPointer(this)) }

fun ldap_parse_page_controlW(ExternalHandle: CPointer<*>?, ServerControls: CPointer<*>?, TotalCount: CPointer<*>?, Cookie: CPointer<*>?): UInt = proc(procs, 198, "WLDAP32.dll", "ldap_parse_page_controlW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(ExternalHandle), address(ServerControls), address(TotalCount), address(Cookie)).toUInt()

fun ldap_parse_page_controlW(ExternalHandle: CValuesRef<*>?, ServerControls: CValuesRef<*>?, TotalCount: CValuesRef<*>?, Cookie: CValuesRef<*>?): UInt = memScoped { ldap_parse_page_controlW(ExternalHandle?.getPointer(this), ServerControls?.getPointer(this), TotalCount?.getPointer(this), Cookie?.getPointer(this)) }

fun ldap_parse_page_controlA(ExternalHandle: CPointer<*>?, ServerControls: CPointer<*>?, TotalCount: CPointer<*>?, Cookie: CPointer<*>?): UInt = proc(procs, 199, "WLDAP32.dll", "ldap_parse_page_controlA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(ExternalHandle), address(ServerControls), address(TotalCount), address(Cookie)).toUInt()

fun ldap_parse_page_controlA(ExternalHandle: CValuesRef<*>?, ServerControls: CValuesRef<*>?, TotalCount: CValuesRef<*>?, Cookie: CValuesRef<*>?): UInt = memScoped { ldap_parse_page_controlA(ExternalHandle?.getPointer(this), ServerControls?.getPointer(this), TotalCount?.getPointer(this), Cookie?.getPointer(this)) }

fun ldap_create_page_control(ExternalHandle: CPointer<*>?, PageSize: UInt, Cookie: CPointer<*>?, IsCritical: UByte, Control: CPointer<*>?): UInt = proc(procs, 200, "WLDAP32.dll", "ldap_create_page_control").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(ExternalHandle), PageSize.toInt(), address(Cookie), IsCritical.toInt(), address(Control)).toUInt()

fun ldap_create_page_control(ExternalHandle: CValuesRef<*>?, PageSize: UInt, Cookie: CValuesRef<*>?, IsCritical: UByte, Control: CValuesRef<*>?): UInt = memScoped { ldap_create_page_control(ExternalHandle?.getPointer(this), PageSize, Cookie?.getPointer(this), IsCritical, Control?.getPointer(this)) }

fun ldap_parse_page_control(ExternalHandle: CPointer<*>?, ServerControls: CPointer<*>?, TotalCount: CPointer<*>?, Cookie: CPointer<*>?): UInt = proc(procs, 201, "WLDAP32.dll", "ldap_parse_page_control").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(ExternalHandle), address(ServerControls), address(TotalCount), address(Cookie)).toUInt()

fun ldap_parse_page_control(ExternalHandle: CValuesRef<*>?, ServerControls: CValuesRef<*>?, TotalCount: CValuesRef<*>?, Cookie: CValuesRef<*>?): UInt = memScoped { ldap_parse_page_control(ExternalHandle?.getPointer(this), ServerControls?.getPointer(this), TotalCount?.getPointer(this), Cookie?.getPointer(this)) }

fun ldap_search_init_pageW(ExternalHandle: CPointer<*>?, DistinguishedName: CPointer<*>?, ScopeOfSearch: UInt, SearchFilter: CPointer<*>?, AttributeList: CPointer<*>?, AttributesOnly: UInt, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?, PageTimeLimit: UInt, TotalSizeLimit: UInt, SortKeys: CPointer<*>?): Long = proc(procs, 202, "WLDAP32.dll", "ldap_search_init_pageW").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long, Long, Int, Int, Long) -> Long>>()!!(address(ExternalHandle), address(DistinguishedName), ScopeOfSearch.toInt(), address(SearchFilter), address(AttributeList), AttributesOnly.toInt(), address(ServerControls), address(ClientControls), PageTimeLimit.toInt(), TotalSizeLimit.toInt(), address(SortKeys))

fun ldap_search_init_pageW(ExternalHandle: CValuesRef<*>?, DistinguishedName: CValuesRef<*>?, ScopeOfSearch: UInt, SearchFilter: CValuesRef<*>?, AttributeList: CValuesRef<*>?, AttributesOnly: UInt, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?, PageTimeLimit: UInt, TotalSizeLimit: UInt, SortKeys: CValuesRef<*>?): Long = memScoped { ldap_search_init_pageW(ExternalHandle?.getPointer(this), DistinguishedName?.getPointer(this), ScopeOfSearch, SearchFilter?.getPointer(this), AttributeList?.getPointer(this), AttributesOnly, ServerControls?.getPointer(this), ClientControls?.getPointer(this), PageTimeLimit, TotalSizeLimit, SortKeys?.getPointer(this)) }

fun ldap_search_init_pageA(ExternalHandle: CPointer<*>?, DistinguishedName: CPointer<*>?, ScopeOfSearch: UInt, SearchFilter: CPointer<*>?, AttributeList: CPointer<*>?, AttributesOnly: UInt, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?, PageTimeLimit: UInt, TotalSizeLimit: UInt, SortKeys: CPointer<*>?): Long = proc(procs, 203, "WLDAP32.dll", "ldap_search_init_pageA").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long, Long, Int, Int, Long) -> Long>>()!!(address(ExternalHandle), address(DistinguishedName), ScopeOfSearch.toInt(), address(SearchFilter), address(AttributeList), AttributesOnly.toInt(), address(ServerControls), address(ClientControls), PageTimeLimit.toInt(), TotalSizeLimit.toInt(), address(SortKeys))

fun ldap_search_init_pageA(ExternalHandle: CValuesRef<*>?, DistinguishedName: CValuesRef<*>?, ScopeOfSearch: UInt, SearchFilter: CValuesRef<*>?, AttributeList: CValuesRef<*>?, AttributesOnly: UInt, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?, PageTimeLimit: UInt, TotalSizeLimit: UInt, SortKeys: CValuesRef<*>?): Long = memScoped { ldap_search_init_pageA(ExternalHandle?.getPointer(this), DistinguishedName?.getPointer(this), ScopeOfSearch, SearchFilter?.getPointer(this), AttributeList?.getPointer(this), AttributesOnly, ServerControls?.getPointer(this), ClientControls?.getPointer(this), PageTimeLimit, TotalSizeLimit, SortKeys?.getPointer(this)) }

fun ldap_search_init_page(ExternalHandle: CPointer<*>?, DistinguishedName: CPointer<*>?, ScopeOfSearch: UInt, SearchFilter: CPointer<*>?, AttributeList: CPointer<*>?, AttributesOnly: UInt, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?, PageTimeLimit: UInt, TotalSizeLimit: UInt, SortKeys: CPointer<*>?): Long = proc(procs, 204, "WLDAP32.dll", "ldap_search_init_page").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long, Long, Int, Int, Long) -> Long>>()!!(address(ExternalHandle), address(DistinguishedName), ScopeOfSearch.toInt(), address(SearchFilter), address(AttributeList), AttributesOnly.toInt(), address(ServerControls), address(ClientControls), PageTimeLimit.toInt(), TotalSizeLimit.toInt(), address(SortKeys))

fun ldap_search_init_page(ExternalHandle: CValuesRef<*>?, DistinguishedName: CValuesRef<*>?, ScopeOfSearch: UInt, SearchFilter: CValuesRef<*>?, AttributeList: CValuesRef<*>?, AttributesOnly: UInt, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?, PageTimeLimit: UInt, TotalSizeLimit: UInt, SortKeys: CValuesRef<*>?): Long = memScoped { ldap_search_init_page(ExternalHandle?.getPointer(this), DistinguishedName?.getPointer(this), ScopeOfSearch, SearchFilter?.getPointer(this), AttributeList?.getPointer(this), AttributesOnly, ServerControls?.getPointer(this), ClientControls?.getPointer(this), PageTimeLimit, TotalSizeLimit, SortKeys?.getPointer(this)) }

fun ldap_get_next_page(ExternalHandle: CPointer<*>?, SearchHandle: Long, PageSize: UInt, MessageNumber: CPointer<*>?): UInt = proc(procs, 205, "WLDAP32.dll", "ldap_get_next_page").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(ExternalHandle), SearchHandle, PageSize.toInt(), address(MessageNumber)).toUInt()

fun ldap_get_next_page(ExternalHandle: CValuesRef<*>?, SearchHandle: Long, PageSize: UInt, MessageNumber: CValuesRef<*>?): UInt = memScoped { ldap_get_next_page(ExternalHandle?.getPointer(this), SearchHandle, PageSize, MessageNumber?.getPointer(this)) }

fun ldap_get_next_page_s(ExternalHandle: CPointer<*>?, SearchHandle: Long, timeout: CPointer<*>?, PageSize: UInt, TotalCount: CPointer<*>?, Results: CPointer<*>?): UInt = proc(procs, 206, "WLDAP32.dll", "ldap_get_next_page_s").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(ExternalHandle), SearchHandle, address(timeout), PageSize.toInt(), address(TotalCount), address(Results)).toUInt()

fun ldap_get_next_page_s(ExternalHandle: CValuesRef<*>?, SearchHandle: Long, timeout: CValuesRef<*>?, PageSize: UInt, TotalCount: CValuesRef<*>?, Results: CValuesRef<*>?): UInt = memScoped { ldap_get_next_page_s(ExternalHandle?.getPointer(this), SearchHandle, timeout?.getPointer(this), PageSize, TotalCount?.getPointer(this), Results?.getPointer(this)) }

fun ldap_get_paged_count(ExternalHandle: CPointer<*>?, SearchBlock: Long, TotalCount: CPointer<*>?, Results: CPointer<*>?): UInt = proc(procs, 207, "WLDAP32.dll", "ldap_get_paged_count").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(ExternalHandle), SearchBlock, address(TotalCount), address(Results)).toUInt()

fun ldap_get_paged_count(ExternalHandle: CValuesRef<*>?, SearchBlock: Long, TotalCount: CValuesRef<*>?, Results: CValuesRef<*>?): UInt = memScoped { ldap_get_paged_count(ExternalHandle?.getPointer(this), SearchBlock, TotalCount?.getPointer(this), Results?.getPointer(this)) }

fun ldap_search_abandon_page(ExternalHandle: CPointer<*>?, SearchBlock: Long): UInt = proc(procs, 208, "WLDAP32.dll", "ldap_search_abandon_page").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ExternalHandle), SearchBlock).toUInt()

fun ldap_search_abandon_page(ExternalHandle: CValuesRef<*>?, SearchBlock: Long): UInt = memScoped { ldap_search_abandon_page(ExternalHandle?.getPointer(this), SearchBlock) }

fun ldap_create_vlv_controlW(ExternalHandle: CPointer<*>?, VlvInfo: CPointer<*>?, IsCritical: UByte, Control: CPointer<*>?): Int = proc(procs, 209, "WLDAP32.dll", "ldap_create_vlv_controlW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(ExternalHandle), address(VlvInfo), IsCritical.toInt(), address(Control))

fun ldap_create_vlv_controlW(ExternalHandle: CValuesRef<*>?, VlvInfo: CValuesRef<*>?, IsCritical: UByte, Control: CValuesRef<*>?): Int = memScoped { ldap_create_vlv_controlW(ExternalHandle?.getPointer(this), VlvInfo?.getPointer(this), IsCritical, Control?.getPointer(this)) }

fun ldap_create_vlv_controlA(ExternalHandle: CPointer<*>?, VlvInfo: CPointer<*>?, IsCritical: UByte, Control: CPointer<*>?): Int = proc(procs, 210, "WLDAP32.dll", "ldap_create_vlv_controlA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(ExternalHandle), address(VlvInfo), IsCritical.toInt(), address(Control))

fun ldap_create_vlv_controlA(ExternalHandle: CValuesRef<*>?, VlvInfo: CValuesRef<*>?, IsCritical: UByte, Control: CValuesRef<*>?): Int = memScoped { ldap_create_vlv_controlA(ExternalHandle?.getPointer(this), VlvInfo?.getPointer(this), IsCritical, Control?.getPointer(this)) }

fun ldap_parse_vlv_controlW(ExternalHandle: CPointer<*>?, Control: CPointer<*>?, TargetPos: CPointer<*>?, ListCount: CPointer<*>?, Context: CPointer<*>?, ErrCode: CPointer<*>?): Int = proc(procs, 211, "WLDAP32.dll", "ldap_parse_vlv_controlW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(ExternalHandle), address(Control), address(TargetPos), address(ListCount), address(Context), address(ErrCode))

fun ldap_parse_vlv_controlW(ExternalHandle: CValuesRef<*>?, Control: CValuesRef<*>?, TargetPos: CValuesRef<*>?, ListCount: CValuesRef<*>?, Context: CValuesRef<*>?, ErrCode: CValuesRef<*>?): Int = memScoped { ldap_parse_vlv_controlW(ExternalHandle?.getPointer(this), Control?.getPointer(this), TargetPos?.getPointer(this), ListCount?.getPointer(this), Context?.getPointer(this), ErrCode?.getPointer(this)) }

fun ldap_parse_vlv_controlA(ExternalHandle: CPointer<*>?, Control: CPointer<*>?, TargetPos: CPointer<*>?, ListCount: CPointer<*>?, Context: CPointer<*>?, ErrCode: CPointer<*>?): Int = proc(procs, 212, "WLDAP32.dll", "ldap_parse_vlv_controlA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(ExternalHandle), address(Control), address(TargetPos), address(ListCount), address(Context), address(ErrCode))

fun ldap_parse_vlv_controlA(ExternalHandle: CValuesRef<*>?, Control: CValuesRef<*>?, TargetPos: CValuesRef<*>?, ListCount: CValuesRef<*>?, Context: CValuesRef<*>?, ErrCode: CValuesRef<*>?): Int = memScoped { ldap_parse_vlv_controlA(ExternalHandle?.getPointer(this), Control?.getPointer(this), TargetPos?.getPointer(this), ListCount?.getPointer(this), Context?.getPointer(this), ErrCode?.getPointer(this)) }

fun ldap_start_tls_sW(ExternalHandle: CPointer<*>?, ServerReturnValue: CPointer<*>?, result: CPointer<*>?, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?): UInt = proc(procs, 213, "WLDAP32.dll", "ldap_start_tls_sW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(ExternalHandle), address(ServerReturnValue), address(result), address(ServerControls), address(ClientControls)).toUInt()

fun ldap_start_tls_sW(ExternalHandle: CValuesRef<*>?, ServerReturnValue: CValuesRef<*>?, result: CValuesRef<*>?, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?): UInt = memScoped { ldap_start_tls_sW(ExternalHandle?.getPointer(this), ServerReturnValue?.getPointer(this), result?.getPointer(this), ServerControls?.getPointer(this), ClientControls?.getPointer(this)) }

fun ldap_start_tls_sA(ExternalHandle: CPointer<*>?, ServerReturnValue: CPointer<*>?, result: CPointer<*>?, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?): UInt = proc(procs, 214, "WLDAP32.dll", "ldap_start_tls_sA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(ExternalHandle), address(ServerReturnValue), address(result), address(ServerControls), address(ClientControls)).toUInt()

fun ldap_start_tls_sA(ExternalHandle: CValuesRef<*>?, ServerReturnValue: CValuesRef<*>?, result: CValuesRef<*>?, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?): UInt = memScoped { ldap_start_tls_sA(ExternalHandle?.getPointer(this), ServerReturnValue?.getPointer(this), result?.getPointer(this), ServerControls?.getPointer(this), ClientControls?.getPointer(this)) }

fun ldap_stop_tls_s(ExternalHandle: CPointer<*>?): UByte = proc(procs, 215, "WLDAP32.dll", "ldap_stop_tls_s").toCPointer<CFunction<(Long) -> Int>>()!!(address(ExternalHandle)).toUByte()

fun ldap_stop_tls_s(ExternalHandle: CValuesRef<*>?): UByte = memScoped { ldap_stop_tls_s(ExternalHandle?.getPointer(this)) }

fun ldap_first_reference(ld: CPointer<*>?, res: CPointer<*>?): COpaquePointer? = proc(procs, 216, "WLDAP32.dll", "ldap_first_reference").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(ld), address(res)).toCPointer<COpaque>()

fun ldap_first_reference(ld: CValuesRef<*>?, res: CValuesRef<*>?): COpaquePointer? = memScoped { ldap_first_reference(ld?.getPointer(this), res?.getPointer(this)) }

fun ldap_next_reference(ld: CPointer<*>?, entry: CPointer<*>?): COpaquePointer? = proc(procs, 217, "WLDAP32.dll", "ldap_next_reference").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(ld), address(entry)).toCPointer<COpaque>()

fun ldap_next_reference(ld: CValuesRef<*>?, entry: CValuesRef<*>?): COpaquePointer? = memScoped { ldap_next_reference(ld?.getPointer(this), entry?.getPointer(this)) }

fun ldap_count_references(ld: CPointer<*>?, res: CPointer<*>?): UInt = proc(procs, 218, "WLDAP32.dll", "ldap_count_references").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ld), address(res)).toUInt()

fun ldap_count_references(ld: CValuesRef<*>?, res: CValuesRef<*>?): UInt = memScoped { ldap_count_references(ld?.getPointer(this), res?.getPointer(this)) }

fun ldap_parse_referenceW(Connection: CPointer<*>?, ResultMessage: CPointer<*>?, Referrals: CPointer<*>?): UInt = proc(procs, 219, "WLDAP32.dll", "ldap_parse_referenceW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Connection), address(ResultMessage), address(Referrals)).toUInt()

fun ldap_parse_referenceW(Connection: CValuesRef<*>?, ResultMessage: CValuesRef<*>?, Referrals: CValuesRef<*>?): UInt = memScoped { ldap_parse_referenceW(Connection?.getPointer(this), ResultMessage?.getPointer(this), Referrals?.getPointer(this)) }

fun ldap_parse_referenceA(Connection: CPointer<*>?, ResultMessage: CPointer<*>?, Referrals: CPointer<*>?): UInt = proc(procs, 220, "WLDAP32.dll", "ldap_parse_referenceA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Connection), address(ResultMessage), address(Referrals)).toUInt()

fun ldap_parse_referenceA(Connection: CValuesRef<*>?, ResultMessage: CValuesRef<*>?, Referrals: CValuesRef<*>?): UInt = memScoped { ldap_parse_referenceA(Connection?.getPointer(this), ResultMessage?.getPointer(this), Referrals?.getPointer(this)) }

fun ldap_parse_reference(Connection: CPointer<*>?, ResultMessage: CPointer<*>?, Referrals: CPointer<*>?): UInt = proc(procs, 221, "WLDAP32.dll", "ldap_parse_reference").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Connection), address(ResultMessage), address(Referrals)).toUInt()

fun ldap_parse_reference(Connection: CValuesRef<*>?, ResultMessage: CValuesRef<*>?, Referrals: CValuesRef<*>?): UInt = memScoped { ldap_parse_reference(Connection?.getPointer(this), ResultMessage?.getPointer(this), Referrals?.getPointer(this)) }

fun ldap_extended_operationW(ld: CPointer<*>?, Oid: CPointer<*>?, Data: CPointer<*>?, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?, MessageNumber: CPointer<*>?): UInt = proc(procs, 222, "WLDAP32.dll", "ldap_extended_operationW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(ld), address(Oid), address(Data), address(ServerControls), address(ClientControls), address(MessageNumber)).toUInt()

fun ldap_extended_operationW(ld: CValuesRef<*>?, Oid: CValuesRef<*>?, Data: CValuesRef<*>?, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?, MessageNumber: CValuesRef<*>?): UInt = memScoped { ldap_extended_operationW(ld?.getPointer(this), Oid?.getPointer(this), Data?.getPointer(this), ServerControls?.getPointer(this), ClientControls?.getPointer(this), MessageNumber?.getPointer(this)) }

fun ldap_extended_operationA(ld: CPointer<*>?, Oid: CPointer<*>?, Data: CPointer<*>?, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?, MessageNumber: CPointer<*>?): UInt = proc(procs, 223, "WLDAP32.dll", "ldap_extended_operationA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(ld), address(Oid), address(Data), address(ServerControls), address(ClientControls), address(MessageNumber)).toUInt()

fun ldap_extended_operationA(ld: CValuesRef<*>?, Oid: CValuesRef<*>?, Data: CValuesRef<*>?, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?, MessageNumber: CValuesRef<*>?): UInt = memScoped { ldap_extended_operationA(ld?.getPointer(this), Oid?.getPointer(this), Data?.getPointer(this), ServerControls?.getPointer(this), ClientControls?.getPointer(this), MessageNumber?.getPointer(this)) }

fun ldap_extended_operation_sA(ExternalHandle: CPointer<*>?, Oid: CPointer<*>?, Data: CPointer<*>?, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?, ReturnedOid: CPointer<*>?, ReturnedData: CPointer<*>?): UInt = proc(procs, 224, "WLDAP32.dll", "ldap_extended_operation_sA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(ExternalHandle), address(Oid), address(Data), address(ServerControls), address(ClientControls), address(ReturnedOid), address(ReturnedData)).toUInt()

fun ldap_extended_operation_sA(ExternalHandle: CValuesRef<*>?, Oid: CValuesRef<*>?, Data: CValuesRef<*>?, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?, ReturnedOid: CValuesRef<*>?, ReturnedData: CValuesRef<*>?): UInt = memScoped { ldap_extended_operation_sA(ExternalHandle?.getPointer(this), Oid?.getPointer(this), Data?.getPointer(this), ServerControls?.getPointer(this), ClientControls?.getPointer(this), ReturnedOid?.getPointer(this), ReturnedData?.getPointer(this)) }

fun ldap_extended_operation_sW(ExternalHandle: CPointer<*>?, Oid: CPointer<*>?, Data: CPointer<*>?, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?, ReturnedOid: CPointer<*>?, ReturnedData: CPointer<*>?): UInt = proc(procs, 225, "WLDAP32.dll", "ldap_extended_operation_sW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(ExternalHandle), address(Oid), address(Data), address(ServerControls), address(ClientControls), address(ReturnedOid), address(ReturnedData)).toUInt()

fun ldap_extended_operation_sW(ExternalHandle: CValuesRef<*>?, Oid: CValuesRef<*>?, Data: CValuesRef<*>?, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?, ReturnedOid: CValuesRef<*>?, ReturnedData: CValuesRef<*>?): UInt = memScoped { ldap_extended_operation_sW(ExternalHandle?.getPointer(this), Oid?.getPointer(this), Data?.getPointer(this), ServerControls?.getPointer(this), ClientControls?.getPointer(this), ReturnedOid?.getPointer(this), ReturnedData?.getPointer(this)) }

fun ldap_extended_operation(ld: CPointer<*>?, Oid: CPointer<*>?, Data: CPointer<*>?, ServerControls: CPointer<*>?, ClientControls: CPointer<*>?, MessageNumber: CPointer<*>?): UInt = proc(procs, 226, "WLDAP32.dll", "ldap_extended_operation").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(ld), address(Oid), address(Data), address(ServerControls), address(ClientControls), address(MessageNumber)).toUInt()

fun ldap_extended_operation(ld: CValuesRef<*>?, Oid: CValuesRef<*>?, Data: CValuesRef<*>?, ServerControls: CValuesRef<*>?, ClientControls: CValuesRef<*>?, MessageNumber: CValuesRef<*>?): UInt = memScoped { ldap_extended_operation(ld?.getPointer(this), Oid?.getPointer(this), Data?.getPointer(this), ServerControls?.getPointer(this), ClientControls?.getPointer(this), MessageNumber?.getPointer(this)) }

fun ldap_close_extended_op(ld: CPointer<*>?, MessageNumber: UInt): UInt = proc(procs, 227, "WLDAP32.dll", "ldap_close_extended_op").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(ld), MessageNumber.toInt()).toUInt()

fun ldap_close_extended_op(ld: CValuesRef<*>?, MessageNumber: UInt): UInt = memScoped { ldap_close_extended_op(ld?.getPointer(this), MessageNumber) }

fun LdapGetLastError(): UInt = proc(procs, 228, "WLDAP32.dll", "LdapGetLastError").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun LdapMapErrorToWin32(LdapError: UInt): UInt = proc(procs, 229, "WLDAP32.dll", "LdapMapErrorToWin32").toCPointer<CFunction<(Int) -> Int>>()!!(LdapError.toInt()).toUInt()

fun ldap_conn_from_msg(PrimaryConn: CPointer<*>?, res: CPointer<*>?): COpaquePointer? = proc(procs, 230, "WLDAP32.dll", "ldap_conn_from_msg").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(PrimaryConn), address(res)).toCPointer<COpaque>()

fun ldap_conn_from_msg(PrimaryConn: CValuesRef<*>?, res: CValuesRef<*>?): COpaquePointer? = memScoped { ldap_conn_from_msg(PrimaryConn?.getPointer(this), res?.getPointer(this)) }

fun ber_init(pBerVal: CPointer<*>?): COpaquePointer? = proc(procs, 231, "WLDAP32.dll", "ber_init").toCPointer<CFunction<(Long) -> Long>>()!!(address(pBerVal)).toCPointer<COpaque>()

fun ber_init(pBerVal: CValuesRef<*>?): COpaquePointer? = memScoped { ber_init(pBerVal?.getPointer(this)) }

fun ber_free(pBerElement: CPointer<*>?, fbuf: Int): Unit = proc(procs, 232, "WLDAP32.dll", "ber_free").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(pBerElement), fbuf)

fun ber_free(pBerElement: CValuesRef<*>?, fbuf: Int): Unit = memScoped { ber_free(pBerElement?.getPointer(this), fbuf) }

fun ber_bvecfree(pBerVal: CPointer<*>?): Unit = proc(procs, 233, "WLDAP32.dll", "ber_bvecfree").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pBerVal))

fun ber_bvecfree(pBerVal: CValuesRef<*>?): Unit = memScoped { ber_bvecfree(pBerVal?.getPointer(this)) }

fun ber_bvdup(pBerVal: CPointer<*>?): COpaquePointer? = proc(procs, 234, "WLDAP32.dll", "ber_bvdup").toCPointer<CFunction<(Long) -> Long>>()!!(address(pBerVal)).toCPointer<COpaque>()

fun ber_bvdup(pBerVal: CValuesRef<*>?): COpaquePointer? = memScoped { ber_bvdup(pBerVal?.getPointer(this)) }

fun ber_alloc_t(options: Int): COpaquePointer? = proc(procs, 235, "WLDAP32.dll", "ber_alloc_t").toCPointer<CFunction<(Int) -> Long>>()!!(options).toCPointer<COpaque>()

fun ber_skip_tag(pBerElement: CPointer<*>?, pLen: CPointer<*>?): UInt = proc(procs, 236, "WLDAP32.dll", "ber_skip_tag").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pBerElement), address(pLen)).toUInt()

fun ber_skip_tag(pBerElement: CValuesRef<*>?, pLen: CValuesRef<*>?): UInt = memScoped { ber_skip_tag(pBerElement?.getPointer(this), pLen?.getPointer(this)) }

fun ber_peek_tag(pBerElement: CPointer<*>?, pLen: CPointer<*>?): UInt = proc(procs, 237, "WLDAP32.dll", "ber_peek_tag").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pBerElement), address(pLen)).toUInt()

fun ber_peek_tag(pBerElement: CValuesRef<*>?, pLen: CValuesRef<*>?): UInt = memScoped { ber_peek_tag(pBerElement?.getPointer(this), pLen?.getPointer(this)) }

fun ber_first_element(pBerElement: CPointer<*>?, pLen: CPointer<*>?, ppOpaque: CPointer<*>?): UInt = proc(procs, 238, "WLDAP32.dll", "ber_first_element").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pBerElement), address(pLen), address(ppOpaque)).toUInt()

fun ber_first_element(pBerElement: CValuesRef<*>?, pLen: CValuesRef<*>?, ppOpaque: CValuesRef<*>?): UInt = memScoped { ber_first_element(pBerElement?.getPointer(this), pLen?.getPointer(this), ppOpaque?.getPointer(this)) }

fun ber_next_element(pBerElement: CPointer<*>?, pLen: CPointer<*>?, opaque: CPointer<*>?): UInt = proc(procs, 239, "WLDAP32.dll", "ber_next_element").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pBerElement), address(pLen), address(opaque)).toUInt()

fun ber_next_element(pBerElement: CValuesRef<*>?, pLen: CValuesRef<*>?, opaque: CValuesRef<*>?): UInt = memScoped { ber_next_element(pBerElement?.getPointer(this), pLen?.getPointer(this), opaque?.getPointer(this)) }

fun ber_flatten(pBerElement: CPointer<*>?, pBerVal: CPointer<*>?): Int = proc(procs, 240, "WLDAP32.dll", "ber_flatten").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pBerElement), address(pBerVal))

fun ber_flatten(pBerElement: CValuesRef<*>?, pBerVal: CValuesRef<*>?): Int = memScoped { ber_flatten(pBerElement?.getPointer(this), pBerVal?.getPointer(this)) }

fun ber_printf(pBerElement: CPointer<*>?, fmt: CPointer<*>?): Int = proc(procs, 241, "WLDAP32.dll", "ber_printf").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pBerElement), address(fmt))

fun ber_printf(pBerElement: CValuesRef<*>?, fmt: CValuesRef<*>?): Int = memScoped { ber_printf(pBerElement?.getPointer(this), fmt?.getPointer(this)) }

fun ber_scanf(pBerElement: CPointer<*>?, fmt: CPointer<*>?): UInt = proc(procs, 242, "WLDAP32.dll", "ber_scanf").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pBerElement), address(fmt)).toUInt()

fun ber_scanf(pBerElement: CValuesRef<*>?, fmt: CValuesRef<*>?): UInt = memScoped { ber_scanf(pBerElement?.getPointer(this), fmt?.getPointer(this)) }

class BerElement(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var opaque: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class LDAP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(192, 8)

    class _ld_sb_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(88, 8)

        var sb_sd: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(8L)
        var sb_naddr: ULong
            get() = memberAt<ULongVar>(56L).value
            set(value) {
                memberAt<ULongVar>(56L).value = value
            }
        val Reserved2: CPointer<UByteVar> get() = arrayMemberAt(64L)
    }

    val ld_sb: _ld_sb_e__Struct get() = memberAt(0L)
    var ld_host: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var ld_version: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var ld_lberoptions: UByte
        get() = memberAt<UByteVar>(100L).value
        set(value) {
            memberAt<UByteVar>(100L).value = value
        }
    var ld_deref: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var ld_timelimit: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var ld_sizelimit: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var ld_errno: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var ld_matched: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var ld_error: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var ld_msgid: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    val Reserved3: CPointer<UByteVar> get() = arrayMemberAt(140L)
    var ld_cldaptries: UInt
        get() = memberAt<UIntVar>(168L).value
        set(value) {
            memberAt<UIntVar>(168L).value = value
        }
    var ld_cldaptimeout: UInt
        get() = memberAt<UIntVar>(172L).value
        set(value) {
            memberAt<UIntVar>(172L).value = value
        }
    var ld_refhoplimit: UInt
        get() = memberAt<UIntVar>(176L).value
        set(value) {
            memberAt<UIntVar>(176L).value = value
        }
    var ld_options: UInt
        get() = memberAt<UIntVar>(180L).value
        set(value) {
            memberAt<UIntVar>(180L).value = value
        }
    var ld_anonymousmaxvalrange: UInt
        get() = memberAt<UIntVar>(184L).value
        set(value) {
            memberAt<UIntVar>(184L).value = value
        }
}

class LDAPAPIFeatureInfoA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ldapaif_info_version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ldapaif_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ldapaif_version: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class LDAPAPIFeatureInfoW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ldapaif_info_version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ldapaif_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ldapaif_version: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class LDAPAPIInfoA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var ldapai_info_version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ldapai_api_version: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ldapai_protocol_version: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var ldapai_extensions: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ldapai_vendor_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ldapai_vendor_version: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

class LDAPAPIInfoW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var ldapai_info_version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ldapai_api_version: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ldapai_protocol_version: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var ldapai_extensions: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ldapai_vendor_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ldapai_vendor_version: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

class LDAPControlA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var ldctl_oid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val ldctl_value: LDAP_BERVAL get() = memberAt(8L)
    var ldctl_iscritical: UByte
        get() = memberAt<UByteVar>(24L).value
        set(value) {
            memberAt<UByteVar>(24L).value = value
        }
}

class LDAPControlW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var ldctl_oid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val ldctl_value: LDAP_BERVAL get() = memberAt(8L)
    var ldctl_iscritical: UByte
        get() = memberAt<UByteVar>(24L).value
        set(value) {
            memberAt<UByteVar>(24L).value = value
        }
}

class LDAPMessage(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var lm_msgid: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lm_msgtype: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lm_ber: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lm_chain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lm_next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lm_time: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var Connection: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var Request: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var lm_returncode: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var lm_referral: UShort
        get() = memberAt<UShortVar>(60L).value
        set(value) {
            memberAt<UShortVar>(60L).value = value
        }
    var lm_chased: UByte
        get() = memberAt<UByteVar>(62L).value
        set(value) {
            memberAt<UByteVar>(62L).value = value
        }
    var lm_eom: UByte
        get() = memberAt<UByteVar>(63L).value
        set(value) {
            memberAt<UByteVar>(63L).value = value
        }
    var ConnectionReferenced: UByte
        get() = memberAt<UByteVar>(64L).value
        set(value) {
            memberAt<UByteVar>(64L).value = value
        }
}

class LDAPModA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _mod_vals_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var modv_strvals: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var modv_bvals: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var mod_op: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var mod_type: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val mod_vals: _mod_vals_e__Union get() = memberAt(16L)
}

class LDAPModW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _mod_vals_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var modv_strvals: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var modv_bvals: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var mod_op: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var mod_type: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val mod_vals: _mod_vals_e__Union get() = memberAt(16L)
}

class LDAPSortKeyA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var sk_attrtype: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var sk_matchruleoid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var sk_reverseorder: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
}

class LDAPSortKeyW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var sk_attrtype: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var sk_matchruleoid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var sk_reverseorder: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
}

class LDAPVLVInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var ldvlv_version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ldvlv_before_count: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ldvlv_after_count: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ldvlv_offset: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ldvlv_count: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ldvlv_attrvalue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ldvlv_context: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ldvlv_extradata: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class LDAP_BERVAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var bv_len: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var bv_val: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class LDAP_REFERRAL_CALLBACK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var SizeOfCallbacks: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var QueryForConnection: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var NotifyRoutine: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var DereferenceRoutine: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias LDAP_RETCODE = Int

const val LDAP_SUCCESS: Int = 0

const val LDAP_OPERATIONS_ERROR: Int = 1

const val LDAP_PROTOCOL_ERROR: Int = 2

const val LDAP_TIMELIMIT_EXCEEDED: Int = 3

const val LDAP_SIZELIMIT_EXCEEDED: Int = 4

const val LDAP_COMPARE_FALSE: Int = 5

const val LDAP_COMPARE_TRUE: Int = 6

const val LDAP_AUTH_METHOD_NOT_SUPPORTED: Int = 7

const val LDAP_STRONG_AUTH_REQUIRED: Int = 8

const val LDAP_REFERRAL_V2: Int = 9

const val LDAP_PARTIAL_RESULTS: Int = 9

const val LDAP_REFERRAL: Int = 10

const val LDAP_ADMIN_LIMIT_EXCEEDED: Int = 11

const val LDAP_UNAVAILABLE_CRIT_EXTENSION: Int = 12

const val LDAP_CONFIDENTIALITY_REQUIRED: Int = 13

const val LDAP_SASL_BIND_IN_PROGRESS: Int = 14

const val LDAP_NO_SUCH_ATTRIBUTE: Int = 16

const val LDAP_UNDEFINED_TYPE: Int = 17

const val LDAP_INAPPROPRIATE_MATCHING: Int = 18

const val LDAP_CONSTRAINT_VIOLATION: Int = 19

const val LDAP_ATTRIBUTE_OR_VALUE_EXISTS: Int = 20

const val LDAP_INVALID_SYNTAX: Int = 21

const val LDAP_NO_SUCH_OBJECT: Int = 32

const val LDAP_ALIAS_PROBLEM: Int = 33

const val LDAP_INVALID_DN_SYNTAX: Int = 34

const val LDAP_IS_LEAF: Int = 35

const val LDAP_ALIAS_DEREF_PROBLEM: Int = 36

const val LDAP_INAPPROPRIATE_AUTH: Int = 48

const val LDAP_INVALID_CREDENTIALS: Int = 49

const val LDAP_INSUFFICIENT_RIGHTS: Int = 50

const val LDAP_BUSY: Int = 51

const val LDAP_UNAVAILABLE: Int = 52

const val LDAP_UNWILLING_TO_PERFORM: Int = 53

const val LDAP_LOOP_DETECT: Int = 54

const val LDAP_SORT_CONTROL_MISSING: Int = 60

const val LDAP_OFFSET_RANGE_ERROR: Int = 61

const val LDAP_NAMING_VIOLATION: Int = 64

const val LDAP_OBJECT_CLASS_VIOLATION: Int = 65

const val LDAP_NOT_ALLOWED_ON_NONLEAF: Int = 66

const val LDAP_NOT_ALLOWED_ON_RDN: Int = 67

const val LDAP_ALREADY_EXISTS: Int = 68

const val LDAP_NO_OBJECT_CLASS_MODS: Int = 69

const val LDAP_RESULTS_TOO_LARGE: Int = 70

const val LDAP_AFFECTS_MULTIPLE_DSAS: Int = 71

const val LDAP_VIRTUAL_LIST_VIEW_ERROR: Int = 76

const val LDAP_OTHER: Int = 80

const val LDAP_SERVER_DOWN: Int = 81

const val LDAP_LOCAL_ERROR: Int = 82

const val LDAP_ENCODING_ERROR: Int = 83

const val LDAP_DECODING_ERROR: Int = 84

const val LDAP_TIMEOUT: Int = 85

const val LDAP_AUTH_UNKNOWN: Int = 86

const val LDAP_FILTER_ERROR: Int = 87

const val LDAP_USER_CANCELLED: Int = 88

const val LDAP_PARAM_ERROR: Int = 89

const val LDAP_NO_MEMORY: Int = 90

const val LDAP_CONNECT_ERROR: Int = 91

const val LDAP_NOT_SUPPORTED: Int = 92

const val LDAP_NO_RESULTS_RETURNED: Int = 94

const val LDAP_CONTROL_NOT_FOUND: Int = 93

const val LDAP_MORE_RESULTS_TO_RETURN: Int = 95

const val LDAP_CLIENT_LOOP: Int = 96

const val LDAP_REFERRAL_LIMIT_EXCEEDED: Int = 97

class LDAP_TIMEVAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var tv_sec: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var tv_usec: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class LDAP_VERSION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var lv_size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lv_major: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lv_minor: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias PLDAPSearch = Long

