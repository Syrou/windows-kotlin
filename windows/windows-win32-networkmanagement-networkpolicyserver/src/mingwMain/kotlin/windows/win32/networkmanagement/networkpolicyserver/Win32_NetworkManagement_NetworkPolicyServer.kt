@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.networkmanagement.networkpolicyserver

import kotlinx.cinterop.*
import windows.runtime.*

typealias ACCOUNTINGPROPERTIES = Int

const val PROPERTY_ACCOUNTING_LOG_ACCOUNTING: Int = 1026

const val PROPERTY_ACCOUNTING_LOG_ACCOUNTING_INTERIM: Int = 1027

const val PROPERTY_ACCOUNTING_LOG_AUTHENTICATION: Int = 1028

const val PROPERTY_ACCOUNTING_LOG_OPEN_NEW_FREQUENCY: Int = 1029

const val PROPERTY_ACCOUNTING_LOG_OPEN_NEW_SIZE: Int = 1030

const val PROPERTY_ACCOUNTING_LOG_FILE_DIRECTORY: Int = 1031

const val PROPERTY_ACCOUNTING_LOG_IAS1_FORMAT: Int = 1032

const val PROPERTY_ACCOUNTING_LOG_ENABLE_LOGGING: Int = 1033

const val PROPERTY_ACCOUNTING_LOG_DELETE_IF_FULL: Int = 1034

const val PROPERTY_ACCOUNTING_SQL_MAX_SESSIONS: Int = 1035

const val PROPERTY_ACCOUNTING_LOG_AUTHENTICATION_INTERIM: Int = 1036

const val PROPERTY_ACCOUNTING_LOG_FILE_IS_BACKUP: Int = 1037

const val PROPERTY_ACCOUNTING_DISCARD_REQUEST_ON_FAILURE: Int = 1038

typealias ATTRIBUTEFILTER = Int

const val ATTRIBUTE_FILTER_NONE: Int = 0

const val ATTRIBUTE_FILTER_VPN_DIALUP: Int = 1

const val ATTRIBUTE_FILTER_IEEE_802_1x: Int = 2

typealias ATTRIBUTEID = UInt

const val ATTRIBUTE_UNDEFINED: UInt = 0x0u

const val ATTRIBUTE_MIN_VALUE: UInt = 0x1u

const val RADIUS_ATTRIBUTE_USER_NAME: UInt = 0x1u

const val RADIUS_ATTRIBUTE_USER_PASSWORD: UInt = 0x2u

const val RADIUS_ATTRIBUTE_CHAP_PASSWORD: UInt = 0x3u

const val RADIUS_ATTRIBUTE_NAS_IP_ADDRESS: UInt = 0x4u

const val RADIUS_ATTRIBUTE_NAS_PORT: UInt = 0x5u

const val RADIUS_ATTRIBUTE_SERVICE_TYPE: UInt = 0x6u

const val RADIUS_ATTRIBUTE_FRAMED_PROTOCOL: UInt = 0x7u

const val RADIUS_ATTRIBUTE_FRAMED_IP_ADDRESS: UInt = 0x8u

const val RADIUS_ATTRIBUTE_FRAMED_IP_NETMASK: UInt = 0x9u

const val RADIUS_ATTRIBUTE_FRAMED_ROUTING: UInt = 0xau

const val RADIUS_ATTRIBUTE_FILTER_ID: UInt = 0xbu

const val RADIUS_ATTRIBUTE_FRAMED_MTU: UInt = 0xcu

const val RADIUS_ATTRIBUTE_FRAMED_COMPRESSION: UInt = 0xdu

const val RADIUS_ATTRIBUTE_LOGIN_IP_HOST: UInt = 0xeu

const val RADIUS_ATTRIBUTE_LOGIN_SERVICE: UInt = 0xfu

const val RADIUS_ATTRIBUTE_LOGIN_TCP_PORT: UInt = 0x10u

const val RADIUS_ATTRIBUTE_UNASSIGNED1: UInt = 0x11u

const val RADIUS_ATTRIBUTE_REPLY_MESSAGE: UInt = 0x12u

const val RADIUS_ATTRIBUTE_CALLBACK_NUMBER: UInt = 0x13u

const val RADIUS_ATTRIBUTE_CALLBACK_ID: UInt = 0x14u

const val RADIUS_ATTRIBUTE_UNASSIGNED2: UInt = 0x15u

const val RADIUS_ATTRIBUTE_FRAMED_ROUTE: UInt = 0x16u

const val RADIUS_ATTRIBUTE_FRAMED_IPX_NETWORK: UInt = 0x17u

const val RADIUS_ATTRIBUTE_STATE: UInt = 0x18u

const val RADIUS_ATTRIBUTE_CLASS: UInt = 0x19u

const val RADIUS_ATTRIBUTE_VENDOR_SPECIFIC: UInt = 0x1au

const val RADIUS_ATTRIBUTE_SESSION_TIMEOUT: UInt = 0x1bu

const val RADIUS_ATTRIBUTE_IDLE_TIMEOUT: UInt = 0x1cu

const val RADIUS_ATTRIBUTE_TERMINATION_ACTION: UInt = 0x1du

const val RADIUS_ATTRIBUTE_CALLED_STATION_ID: UInt = 0x1eu

const val RADIUS_ATTRIBUTE_CALLING_STATION_ID: UInt = 0x1fu

const val RADIUS_ATTRIBUTE_NAS_IDENTIFIER: UInt = 0x20u

const val RADIUS_ATTRIBUTE_PROXY_STATE: UInt = 0x21u

const val RADIUS_ATTRIBUTE_LOGIN_LAT_SERVICE: UInt = 0x22u

const val RADIUS_ATTRIBUTE_LOGIN_LAT_NODE: UInt = 0x23u

const val RADIUS_ATTRIBUTE_LOGIN_LAT_GROUP: UInt = 0x24u

const val RADIUS_ATTRIBUTE_FRAMED_APPLETALK_LINK: UInt = 0x25u

const val RADIUS_ATTRIBUTE_FRAMED_APPLETALK_NET: UInt = 0x26u

const val RADIUS_ATTRIBUTE_FRAMED_APPLETALK_ZONE: UInt = 0x27u

const val RADIUS_ATTRIBUTE_ACCT_STATUS_TYPE: UInt = 0x28u

const val RADIUS_ATTRIBUTE_ACCT_DELAY_TIME: UInt = 0x29u

const val RADIUS_ATTRIBUTE_ACCT_INPUT_OCTETS: UInt = 0x2au

const val RADIUS_ATTRIBUTE_ACCT_OUTPUT_OCTETS: UInt = 0x2bu

const val RADIUS_ATTRIBUTE_ACCT_SESSION_ID: UInt = 0x2cu

const val RADIUS_ATTRIBUTE_ACCT_AUTHENTIC: UInt = 0x2du

const val RADIUS_ATTRIBUTE_ACCT_SESSION_TIME: UInt = 0x2eu

const val RADIUS_ATTRIBUTE_ACCT_INPUT_PACKETS: UInt = 0x2fu

const val RADIUS_ATTRIBUTE_ACCT_OUTPUT_PACKETS: UInt = 0x30u

const val RADIUS_ATTRIBUTE_ACCT_TERMINATE_CAUSE: UInt = 0x31u

const val RADIUS_ATTRIBUTE_ACCT_MULTI_SSN_ID: UInt = 0x32u

const val RADIUS_ATTRIBUTE_ACCT_LINK_COUNT: UInt = 0x33u

const val RADIUS_ATTRIBUTE_CHAP_CHALLENGE: UInt = 0x3cu

const val RADIUS_ATTRIBUTE_NAS_PORT_TYPE: UInt = 0x3du

const val RADIUS_ATTRIBUTE_PORT_LIMIT: UInt = 0x3eu

const val RADIUS_ATTRIBUTE_LOGIN_LAT_PORT: UInt = 0x3fu

const val RADIUS_ATTRIBUTE_TUNNEL_TYPE: UInt = 0x40u

const val RADIUS_ATTRIBUTE_TUNNEL_MEDIUM_TYPE: UInt = 0x41u

const val RADIUS_ATTRIBUTE_TUNNEL_CLIENT_ENDPT: UInt = 0x42u

const val RADIUS_ATTRIBUTE_TUNNEL_SERVER_ENDPT: UInt = 0x43u

const val RADIUS_ATTRIBUTE_ACCT_TUNNEL_CONN: UInt = 0x44u

const val RADIUS_ATTRIBUTE_TUNNEL_PASSWORD: UInt = 0x45u

const val RADIUS_ATTRIBUTE_ARAP_PASSWORD: UInt = 0x46u

const val RADIUS_ATTRIBUTE_ARAP_FEATURES: UInt = 0x47u

const val RADIUS_ATTRIBUTE_ARAP_ZONE_ACCESS: UInt = 0x48u

const val RADIUS_ATTRIBUTE_ARAP_SECURITY: UInt = 0x49u

const val RADIUS_ATTRIBUTE_ARAP_SECURITY_DATA: UInt = 0x4au

const val RADIUS_ATTRIBUTE_PASSWORD_RETRY: UInt = 0x4bu

const val RADIUS_ATTRIBUTE_PROMPT: UInt = 0x4cu

const val RADIUS_ATTRIBUTE_CONNECT_INFO: UInt = 0x4du

const val RADIUS_ATTRIBUTE_CONFIGURATION_TOKEN: UInt = 0x4eu

const val RADIUS_ATTRIBUTE_EAP_MESSAGE: UInt = 0x4fu

const val RADIUS_ATTRIBUTE_SIGNATURE: UInt = 0x50u

const val RADIUS_ATTRIBUTE_TUNNEL_PVT_GROUP_ID: UInt = 0x51u

const val RADIUS_ATTRIBUTE_TUNNEL_ASSIGNMENT_ID: UInt = 0x52u

const val RADIUS_ATTRIBUTE_TUNNEL_PREFERENCE: UInt = 0x53u

const val RADIUS_ATTRIBUTE_ARAP_CHALLENGE_RESPONSE: UInt = 0x54u

const val RADIUS_ATTRIBUTE_ACCT_INTERIM_INTERVAL: UInt = 0x55u

const val RADIUS_ATTRIBUTE_NAS_IPv6_ADDRESS: UInt = 0x5fu

const val RADIUS_ATTRIBUTE_FRAMED_INTERFACE_ID: UInt = 0x60u

const val RADIUS_ATTRIBUTE_FRAMED_IPv6_PREFIX: UInt = 0x61u

const val RADIUS_ATTRIBUTE_LOGIN_IPv6_HOST: UInt = 0x62u

const val RADIUS_ATTRIBUTE_FRAMED_IPv6_ROUTE: UInt = 0x63u

const val RADIUS_ATTRIBUTE_FRAMED_IPv6_POOL: UInt = 0x64u

const val IAS_ATTRIBUTE_SAVED_RADIUS_FRAMED_IP_ADDRESS: UInt = 0x1000u

const val IAS_ATTRIBUTE_SAVED_RADIUS_CALLBACK_NUMBER: UInt = 0x1001u

const val IAS_ATTRIBUTE_NP_CALLING_STATION_ID: UInt = 0x1002u

const val IAS_ATTRIBUTE_SAVED_NP_CALLING_STATION_ID: UInt = 0x1003u

const val IAS_ATTRIBUTE_SAVED_RADIUS_FRAMED_ROUTE: UInt = 0x1004u

const val IAS_ATTRIBUTE_IGNORE_USER_DIALIN_PROPERTIES: UInt = 0x1005u

const val IAS_ATTRIBUTE_NP_TIME_OF_DAY: UInt = 0x1006u

const val IAS_ATTRIBUTE_NP_CALLED_STATION_ID: UInt = 0x1007u

const val IAS_ATTRIBUTE_NP_ALLOWED_PORT_TYPES: UInt = 0x1008u

const val IAS_ATTRIBUTE_NP_AUTHENTICATION_TYPE: UInt = 0x1009u

const val IAS_ATTRIBUTE_NP_ALLOWED_EAP_TYPE: UInt = 0x100au

const val IAS_ATTRIBUTE_SHARED_SECRET: UInt = 0x100bu

const val IAS_ATTRIBUTE_CLIENT_IP_ADDRESS: UInt = 0x100cu

const val IAS_ATTRIBUTE_CLIENT_PACKET_HEADER: UInt = 0x100du

const val IAS_ATTRIBUTE_TOKEN_GROUPS: UInt = 0x100eu

const val IAS_ATTRIBUTE_ALLOW_DIALIN: UInt = 0x100fu

const val IAS_ATTRIBUTE_REQUEST_ID: UInt = 0x1010u

const val IAS_ATTRIBUTE_MANIPULATION_TARGET: UInt = 0x1011u

const val IAS_ATTRIBUTE_MANIPULATION_RULE: UInt = 0x1012u

const val IAS_ATTRIBUTE_ORIGINAL_USER_NAME: UInt = 0x1013u

const val IAS_ATTRIBUTE_CLIENT_VENDOR_TYPE: UInt = 0x1014u

const val IAS_ATTRIBUTE_CLIENT_UDP_PORT: UInt = 0x1015u

const val MS_ATTRIBUTE_CHAP_CHALLENGE: UInt = 0x1016u

const val MS_ATTRIBUTE_CHAP_RESPONSE: UInt = 0x1017u

const val MS_ATTRIBUTE_CHAP_DOMAIN: UInt = 0x1018u

const val MS_ATTRIBUTE_CHAP_ERROR: UInt = 0x1019u

const val MS_ATTRIBUTE_CHAP_CPW1: UInt = 0x101au

const val MS_ATTRIBUTE_CHAP_CPW2: UInt = 0x101bu

const val MS_ATTRIBUTE_CHAP_LM_ENC_PW: UInt = 0x101cu

const val MS_ATTRIBUTE_CHAP_NT_ENC_PW: UInt = 0x101du

const val MS_ATTRIBUTE_CHAP_MPPE_KEYS: UInt = 0x101eu

const val IAS_ATTRIBUTE_AUTHENTICATION_TYPE: UInt = 0x101fu

const val IAS_ATTRIBUTE_CLIENT_NAME: UInt = 0x1020u

const val IAS_ATTRIBUTE_NT4_ACCOUNT_NAME: UInt = 0x1021u

const val IAS_ATTRIBUTE_FULLY_QUALIFIED_USER_NAME: UInt = 0x1022u

const val IAS_ATTRIBUTE_NTGROUPS: UInt = 0x1023u

const val IAS_ATTRIBUTE_EAP_FRIENDLY_NAME: UInt = 0x1024u

const val IAS_ATTRIBUTE_AUTH_PROVIDER_TYPE: UInt = 0x1025u

const val MS_ATTRIBUTE_ACCT_AUTH_TYPE: UInt = 0x1026u

const val MS_ATTRIBUTE_ACCT_EAP_TYPE: UInt = 0x1027u

const val IAS_ATTRIBUTE_PACKET_TYPE: UInt = 0x1028u

const val IAS_ATTRIBUTE_AUTH_PROVIDER_NAME: UInt = 0x1029u

const val IAS_ATTRIBUTE_ACCT_PROVIDER_TYPE: UInt = 0x102au

const val IAS_ATTRIBUTE_ACCT_PROVIDER_NAME: UInt = 0x102bu

const val MS_ATTRIBUTE_MPPE_SEND_KEY: UInt = 0x102cu

const val MS_ATTRIBUTE_MPPE_RECV_KEY: UInt = 0x102du

const val IAS_ATTRIBUTE_REASON_CODE: UInt = 0x102eu

const val MS_ATTRIBUTE_FILTER: UInt = 0x102fu

const val MS_ATTRIBUTE_CHAP2_RESPONSE: UInt = 0x1030u

const val MS_ATTRIBUTE_CHAP2_SUCCESS: UInt = 0x1031u

const val MS_ATTRIBUTE_CHAP2_CPW: UInt = 0x1032u

const val MS_ATTRIBUTE_RAS_VENDOR: UInt = 0x1033u

const val MS_ATTRIBUTE_RAS_VERSION: UInt = 0x1034u

const val IAS_ATTRIBUTE_NP_NAME: UInt = 0x1035u

const val MS_ATTRIBUTE_PRIMARY_DNS_SERVER: UInt = 0x1036u

const val MS_ATTRIBUTE_SECONDARY_DNS_SERVER: UInt = 0x1037u

const val MS_ATTRIBUTE_PRIMARY_NBNS_SERVER: UInt = 0x1038u

const val MS_ATTRIBUTE_SECONDARY_NBNS_SERVER: UInt = 0x1039u

const val IAS_ATTRIBUTE_PROXY_POLICY_NAME: UInt = 0x103au

const val IAS_ATTRIBUTE_PROVIDER_TYPE: UInt = 0x103bu

const val IAS_ATTRIBUTE_PROVIDER_NAME: UInt = 0x103cu

const val IAS_ATTRIBUTE_REMOTE_SERVER_ADDRESS: UInt = 0x103du

const val IAS_ATTRIBUTE_GENERATE_CLASS_ATTRIBUTE: UInt = 0x103eu

const val MS_ATTRIBUTE_RAS_CLIENT_NAME: UInt = 0x103fu

const val MS_ATTRIBUTE_RAS_CLIENT_VERSION: UInt = 0x1040u

const val IAS_ATTRIBUTE_ALLOWED_CERTIFICATE_EKU: UInt = 0x1041u

const val IAS_ATTRIBUTE_EXTENSION_STATE: UInt = 0x1042u

const val IAS_ATTRIBUTE_GENERATE_SESSION_TIMEOUT: UInt = 0x1043u

const val IAS_ATTRIBUTE_SESSION_TIMEOUT: UInt = 0x1044u

const val MS_ATTRIBUTE_QUARANTINE_IPFILTER: UInt = 0x1045u

const val MS_ATTRIBUTE_QUARANTINE_SESSION_TIMEOUT: UInt = 0x1046u

const val MS_ATTRIBUTE_USER_SECURITY_IDENTITY: UInt = 0x1047u

const val IAS_ATTRIBUTE_REMOTE_RADIUS_TO_WINDOWS_USER_MAPPING: UInt = 0x1048u

const val IAS_ATTRIBUTE_PASSPORT_USER_MAPPING_UPN_SUFFIX: UInt = 0x1049u

const val IAS_ATTRIBUTE_TUNNEL_TAG: UInt = 0x104au

const val IAS_ATTRIBUTE_NP_PEAPUPFRONT_ENABLED: UInt = 0x104bu

const val IAS_ATTRIBUTE_CERTIFICATE_EKU: UInt = 0x1fa1u

const val IAS_ATTRIBUTE_EAP_CONFIG: UInt = 0x1fa2u

const val IAS_ATTRIBUTE_PEAP_EMBEDDED_EAP_TYPEID: UInt = 0x1fa3u

const val IAS_ATTRIBUTE_PEAP_FAST_ROAMED_SESSION: UInt = 0x1fa4u

const val IAS_ATTRIBUTE_EAP_TYPEID: UInt = 0x1fa5u

const val MS_ATTRIBUTE_EAP_TLV: UInt = 0x1fa6u

const val IAS_ATTRIBUTE_REJECT_REASON_CODE: UInt = 0x1fa7u

const val IAS_ATTRIBUTE_PROXY_EAP_CONFIG: UInt = 0x1fa8u

const val IAS_ATTRIBUTE_EAP_SESSION: UInt = 0x1fa9u

const val IAS_ATTRIBUTE_IS_REPLAY: UInt = 0x1faau

const val IAS_ATTRIBUTE_CLEAR_TEXT_PASSWORD: UInt = 0x1fabu

const val MS_ATTRIBUTE_IDENTITY_TYPE: UInt = 0x1facu

const val MS_ATTRIBUTE_SERVICE_CLASS: UInt = 0x1fadu

const val MS_ATTRIBUTE_QUARANTINE_USER_CLASS: UInt = 0x1faeu

const val MS_ATTRIBUTE_QUARANTINE_STATE: UInt = 0x1fafu

const val IAS_ATTRIBUTE_OVERRIDE_RAP_AUTH: UInt = 0x1fb0u

const val IAS_ATTRIBUTE_PEAP_CHANNEL_UP: UInt = 0x1fb1u

const val IAS_ATTRIBUTE_NAME_MAPPED: UInt = 0x1fb2u

const val IAS_ATTRIBUTE_POLICY_ENFORCED: UInt = 0x1fb3u

const val IAS_ATTRIBUTE_MACHINE_NTGROUPS: UInt = 0x1fb4u

const val IAS_ATTRIBUTE_USER_NTGROUPS: UInt = 0x1fb5u

const val IAS_ATTRIBUTE_MACHINE_TOKEN_GROUPS: UInt = 0x1fb6u

const val IAS_ATTRIBUTE_USER_TOKEN_GROUPS: UInt = 0x1fb7u

const val MS_ATTRIBUTE_QUARANTINE_GRACE_TIME: UInt = 0x1fb8u

const val IAS_ATTRIBUTE_QUARANTINE_URL: UInt = 0x1fb9u

const val IAS_ATTRIBUTE_QUARANTINE_FIXUP_SERVERS: UInt = 0x1fbau

const val MS_ATTRIBUTE_NOT_QUARANTINE_CAPABLE: UInt = 0x1fbbu

const val IAS_ATTRIBUTE_QUARANTINE_SYSTEM_HEALTH_RESULT: UInt = 0x1fbcu

const val IAS_ATTRIBUTE_QUARANTINE_SYSTEM_HEALTH_VALIDATORS: UInt = 0x1fbdu

const val IAS_ATTRIBUTE_MACHINE_NAME: UInt = 0x1fbeu

const val IAS_ATTRIBUTE_NT4_MACHINE_NAME: UInt = 0x1fbfu

const val IAS_ATTRIBUTE_QUARANTINE_SESSION_HANDLE: UInt = 0x1fc0u

const val IAS_ATTRIBUTE_FULLY_QUALIFIED_MACHINE_NAME: UInt = 0x1fc1u

const val IAS_ATTRIBUTE_QUARANTINE_FIXUP_SERVERS_CONFIGURATION: UInt = 0x1fc2u

const val IAS_ATTRIBUTE_CLIENT_QUARANTINE_COMPATIBLE: UInt = 0x1fc3u

const val MS_ATTRIBUTE_NETWORK_ACCESS_SERVER_TYPE: UInt = 0x1fc4u

const val IAS_ATTRIBUTE_QUARANTINE_SESSION_ID: UInt = 0x1fc5u

const val MS_ATTRIBUTE_AFW_QUARANTINE_ZONE: UInt = 0x1fc6u

const val MS_ATTRIBUTE_AFW_PROTECTION_LEVEL: UInt = 0x1fc7u

const val IAS_ATTRIBUTE_QUARANTINE_UPDATE_NON_COMPLIANT: UInt = 0x1fc8u

const val IAS_ATTRIBUTE_REQUEST_START_TIME: UInt = 0x1fc9u

const val MS_ATTRIBUTE_MACHINE_NAME: UInt = 0x1fcau

const val IAS_ATTRIBUTE_CLIENT_IPv6_ADDRESS: UInt = 0x1fcbu

const val IAS_ATTRIBUTE_SAVED_RADIUS_FRAMED_INTERFACE_ID: UInt = 0x1fccu

const val IAS_ATTRIBUTE_SAVED_RADIUS_FRAMED_IPv6_PREFIX: UInt = 0x1fcdu

const val IAS_ATTRIBUTE_SAVED_RADIUS_FRAMED_IPv6_ROUTE: UInt = 0x1fceu

const val MS_ATTRIBUTE_QUARANTINE_GRACE_TIME_CONFIGURATION: UInt = 0x1fcfu

const val MS_ATTRIBUTE_IPv6_FILTER: UInt = 0x1fd0u

const val MS_ATTRIBUTE_IPV4_REMEDIATION_SERVERS: UInt = 0x1fd1u

const val MS_ATTRIBUTE_IPV6_REMEDIATION_SERVERS: UInt = 0x1fd2u

const val IAS_ATTRIBUTE_PROXY_RETRY_COUNT: UInt = 0x1fd3u

const val IAS_ATTRIBUTE_MACHINE_INVENTORY: UInt = 0x1fd4u

const val IAS_ATTRIBUTE_ABSOLUTE_TIME: UInt = 0x1fd5u

const val MS_ATTRIBUTE_QUARANTINE_SOH: UInt = 0x1fd6u

const val IAS_ATTRIBUTE_EAP_TYPES_CONFIGURED_IN_PROXYPOLICY: UInt = 0x1fd7u

const val MS_ATTRIBUTE_HCAP_LOCATION_GROUP_NAME: UInt = 0x1fd8u

const val MS_ATTRIBUTE_EXTENDED_QUARANTINE_STATE: UInt = 0x1fd9u

const val IAS_ATTRIBUTE_SOH_CARRIER_EAPTLV: UInt = 0x1fdau

const val MS_ATTRIBUTE_HCAP_USER_GROUPS: UInt = 0x1fdbu

const val IAS_ATTRIBUTE_SAVED_MACHINE_HEALTHCHECK_ONLY: UInt = 0x1fdcu

const val IAS_ATTRIBUTE_POLICY_EVALUATED_SHV: UInt = 0x1fddu

const val MS_ATTRIBUTE_RAS_CORRELATION_ID: UInt = 0x1fdeu

const val MS_ATTRIBUTE_HCAP_USER_NAME: UInt = 0x1fdfu

const val IAS_ATTRIBUTE_NT4_HCAP_ACCOUNT_NAME: UInt = 0x1fe0u

const val IAS_ATTRIBUTE_USER_TOKEN_SID: UInt = 0x1fe1u

const val IAS_ATTRIBUTE_MACHINE_TOKEN_SID: UInt = 0x1fe2u

const val IAS_ATTRIBUTE_MACHINE_VALIDATED: UInt = 0x1fe3u

const val MS_ATTRIBUTE_USER_IPv4_ADDRESS: UInt = 0x1fe4u

const val MS_ATTRIBUTE_USER_IPv6_ADDRESS: UInt = 0x1fe5u

const val MS_ATTRIBUTE_TSG_DEVICE_REDIRECTION: UInt = 0x1fe6u

const val IAS_ATTRIBUTE_ACCEPT_REASON_CODE: UInt = 0x1fe7u

const val IAS_ATTRIBUTE_LOGGING_RESULT: UInt = 0x1fe8u

const val IAS_ATTRIBUTE_SERVER_IP_ADDRESS: UInt = 0x1fe9u

const val IAS_ATTRIBUTE_SERVER_IPv6_ADDRESS: UInt = 0x1feau

const val IAS_ATTRIBUTE_RADIUS_USERNAME_ENCODING_ASCII: UInt = 0x1febu

const val MS_ATTRIBUTE_RAS_ROUTING_DOMAIN_ID: UInt = 0x1fecu

const val MS_ATTRIBUTE_AZURE_POLICY_ID: UInt = 0x1fedu

const val IAS_ATTRIBUTE_CERTIFICATE_THUMBPRINT: UInt = 0x203au

const val RAS_ATTRIBUTE_ENCRYPTION_TYPE: UInt = 0xffffffa6u

const val RAS_ATTRIBUTE_ENCRYPTION_POLICY: UInt = 0xffffffa7u

const val RAS_ATTRIBUTE_BAP_REQUIRED: UInt = 0xffffffa8u

const val RAS_ATTRIBUTE_BAP_LINE_DOWN_TIME: UInt = 0xffffffa9u

const val RAS_ATTRIBUTE_BAP_LINE_DOWN_LIMIT: UInt = 0xffffffaau

typealias ATTRIBUTEINFO = Int

const val NAME: Int = 1

const val SYNTAX: Int = 2

const val RESTRICTIONS: Int = 3

const val DESCRIPTION: Int = 4

const val VENDORID: Int = 5

const val LDAPNAME: Int = 6

const val VENDORTYPE: Int = 7

typealias ATTRIBUTEPROPERTIES = Int

const val PROPERTY_ATTRIBUTE_ID: Int = 1024

const val PROPERTY_ATTRIBUTE_VENDOR_ID: Int = 1025

const val PROPERTY_ATTRIBUTE_VENDOR_TYPE_ID: Int = 1026

const val PROPERTY_ATTRIBUTE_IS_ENUMERABLE: Int = 1027

const val PROPERTY_ATTRIBUTE_ENUM_NAMES: Int = 1028

const val PROPERTY_ATTRIBUTE_ENUM_VALUES: Int = 1029

const val PROPERTY_ATTRIBUTE_SYNTAX: Int = 1030

const val PROPERTY_ATTRIBUTE_ALLOW_MULTIPLE: Int = 1031

const val PROPERTY_ATTRIBUTE_ALLOW_LOG_ORDINAL: Int = 1032

const val PROPERTY_ATTRIBUTE_ALLOW_IN_PROFILE: Int = 1033

const val PROPERTY_ATTRIBUTE_ALLOW_IN_CONDITION: Int = 1034

const val PROPERTY_ATTRIBUTE_DISPLAY_NAME: Int = 1035

const val PROPERTY_ATTRIBUTE_VALUE: Int = 1036

const val PROPERTY_ATTRIBUTE_ALLOW_IN_PROXY_PROFILE: Int = 1037

const val PROPERTY_ATTRIBUTE_ALLOW_IN_PROXY_CONDITION: Int = 1038

const val PROPERTY_ATTRIBUTE_ALLOW_IN_VPNDIALUP: Int = 1039

const val PROPERTY_ATTRIBUTE_ALLOW_IN_8021X: Int = 1040

const val PROPERTY_ATTRIBUTE_ENUM_FILTERS: Int = 1041

typealias ATTRIBUTERESTRICTIONS = Int

const val MULTIVALUED: Int = 1

const val ALLOWEDINPROFILE: Int = 2

const val ALLOWEDINCONDITION: Int = 4

const val ALLOWEDINPROXYPROFILE: Int = 8

const val ALLOWEDINPROXYCONDITION: Int = 16

const val ALLOWEDINVPNDIALUP: Int = 32

const val ALLOWEDIN8021X: Int = 64

typealias ATTRIBUTESYNTAX = Int

const val IAS_SYNTAX_BOOLEAN: Int = 1

const val IAS_SYNTAX_INTEGER: Int = 2

const val IAS_SYNTAX_ENUMERATOR: Int = 3

const val IAS_SYNTAX_INETADDR: Int = 4

const val IAS_SYNTAX_STRING: Int = 5

const val IAS_SYNTAX_OCTETSTRING: Int = 6

const val IAS_SYNTAX_UTCTIME: Int = 7

const val IAS_SYNTAX_PROVIDERSPECIFIC: Int = 8

const val IAS_SYNTAX_UNSIGNEDINTEGER: Int = 9

const val IAS_SYNTAX_INETADDR6: Int = 10

typealias AUTHENTICATION_TYPE = Int

const val IAS_AUTH_INVALID: Int = 0

const val IAS_AUTH_PAP: Int = 1

const val IAS_AUTH_MD5CHAP: Int = 2

const val IAS_AUTH_MSCHAP: Int = 3

const val IAS_AUTH_MSCHAP2: Int = 4

const val IAS_AUTH_EAP: Int = 5

const val IAS_AUTH_ARAP: Int = 6

const val IAS_AUTH_NONE: Int = 7

const val IAS_AUTH_CUSTOM: Int = 8

const val IAS_AUTH_MSCHAP_CPW: Int = 9

const val IAS_AUTH_MSCHAP2_CPW: Int = 10

const val IAS_AUTH_PEAP: Int = 11

const val RADIUS_EXTENSION_INIT: String = "RadiusExtensionInit"

const val RADIUS_EXTENSION_TERM: String = "RadiusExtensionTerm"

const val RADIUS_EXTENSION_PROCESS: String = "RadiusExtensionProcess"

const val RADIUS_EXTENSION_PROCESS_EX: String = "RadiusExtensionProcessEx"

const val RADIUS_EXTENSION_FREE_ATTRIBUTES: String = "RadiusExtensionFreeAttributes"

const val AUTHSRV_PARAMETERS_KEY_W: String = "System\\CurrentControlSet\\Services\\AuthSrv\\Parameters"

const val AUTHSRV_EXTENSIONS_VALUE_W: String = "ExtensionDLLs"

const val AUTHSRV_AUTHORIZATION_VALUE_W: String = "AuthorizationDLLs"

const val AUTHSRV_ENFORCE_NP_FOR_PAP_CHALLENGE_RESPONSE_VALUE_W: String = "EnforceNetworkPolicyForPAPBasedChallengeResponse"

const val RADIUS_EXTENSION_VERSION: UInt = 0x1u

const val RADIUS_EXTENSION_PROCESS2: String = "RadiusExtensionProcess2"

typealias CLIENTPROPERTIES = Int

const val PROPERTY_CLIENT_REQUIRE_SIGNATURE: Int = 1024

const val PROPERTY_CLIENT_UNUSED: Int = 1025

const val PROPERTY_CLIENT_SHARED_SECRET: Int = 1026

const val PROPERTY_CLIENT_NAS_MANUFACTURER: Int = 1027

const val PROPERTY_CLIENT_ADDRESS: Int = 1028

const val PROPERTY_CLIENT_QUARANTINE_COMPATIBLE: Int = 1029

const val PROPERTY_CLIENT_ENABLED: Int = 1030

const val PROPERTY_CLIENT_SECRET_TEMPLATE_GUID: Int = 1031

typealias CONDITIONPROPERTIES = Int

const val PROPERTY_CONDITION_TEXT: Int = 1024

typealias DICTIONARYPROPERTIES = Int

const val PROPERTY_DICTIONARY_ATTRIBUTES_COLLECTION: Int = 1024

const val PROPERTY_DICTIONARY_LOCATION: Int = 1025

typealias IASCOMMONPROPERTIES = Int

const val PROPERTY_SDO_RESERVED: Int = 0

const val PROPERTY_SDO_CLASS: Int = 1

const val PROPERTY_SDO_NAME: Int = 2

const val PROPERTY_SDO_DESCRIPTION: Int = 3

const val PROPERTY_SDO_ID: Int = 4

const val PROPERTY_SDO_DATASTORE_NAME: Int = 5

const val PROPERTY_SDO_TEMPLATE_GUID: Int = 6

const val PROPERTY_SDO_OPAQUE: Int = 7

const val PROPERTY_SDO_START: Int = 1024

typealias IASCOMPONENTPROPERTIES = Int

const val PROPERTY_COMPONENT_ID: Int = 1024

const val PROPERTY_COMPONENT_PROG_ID: Int = 1025

const val PROPERTY_COMPONENT_START: Int = 1026

typealias IASDATASTORE = Int

const val DATA_STORE_LOCAL: Int = 0

const val DATA_STORE_DIRECTORY: Int = 1

typealias IASDOMAINTYPE = Int

const val DOMAIN_TYPE_NONE: Int = 0

const val DOMAIN_TYPE_NT4: Int = 1

const val DOMAIN_TYPE_NT5: Int = 2

const val DOMAIN_TYPE_MIXED: Int = 3

typealias IASOSTYPE = Int

const val SYSTEM_TYPE_NT4_WORKSTATION: Int = 0

const val SYSTEM_TYPE_NT5_WORKSTATION: Int = 1

const val SYSTEM_TYPE_NT6_WORKSTATION: Int = 2

const val SYSTEM_TYPE_NT6_1_WORKSTATION: Int = 3

const val SYSTEM_TYPE_NT6_2_WORKSTATION: Int = 4

const val SYSTEM_TYPE_NT6_3_WORKSTATION: Int = 5

const val SYSTEM_TYPE_NT10_0_WORKSTATION: Int = 6

const val SYSTEM_TYPE_NT4_SERVER: Int = 7

const val SYSTEM_TYPE_NT5_SERVER: Int = 8

const val SYSTEM_TYPE_NT6_SERVER: Int = 9

const val SYSTEM_TYPE_NT6_1_SERVER: Int = 10

const val SYSTEM_TYPE_NT6_2_SERVER: Int = 11

const val SYSTEM_TYPE_NT6_3_SERVER: Int = 12

const val SYSTEM_TYPE_NT10_0_SERVER: Int = 13

typealias IASPROPERTIES = Int

const val PROPERTY_IAS_RADIUSSERVERGROUPS_COLLECTION: Int = 1024

const val PROPERTY_IAS_POLICIES_COLLECTION: Int = 1025

const val PROPERTY_IAS_PROFILES_COLLECTION: Int = 1026

const val PROPERTY_IAS_PROTOCOLS_COLLECTION: Int = 1027

const val PROPERTY_IAS_AUDITORS_COLLECTION: Int = 1028

const val PROPERTY_IAS_REQUESTHANDLERS_COLLECTION: Int = 1029

const val PROPERTY_IAS_PROXYPOLICIES_COLLECTION: Int = 1030

const val PROPERTY_IAS_PROXYPROFILES_COLLECTION: Int = 1031

const val PROPERTY_IAS_REMEDIATIONSERVERGROUPS_COLLECTION: Int = 1032

const val PROPERTY_IAS_SHVTEMPLATES_COLLECTION: Int = 1033

typealias IDENTITY_TYPE = Int

const val IAS_IDENTITY_NO_DEFAULT: Int = 1

typealias IPFILTERPROPERTIES = Int

const val PROPERTY_IPFILTER_ATTRIBUTES_COLLECTION: Int = 1024

private fun abiISdo_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISdo_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISdo_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISdo_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISdo_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISdo_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISdo_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISdo(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetPropertyInfo(Id: Int, ppPropertyInfo: CPointer<*>?): Int = checkHresult(abiISdo_7(ptr, Id, ppPropertyInfo))
    fun GetPropertyInfo(Id: Int, ppPropertyInfo: CValuesRef<*>?): Int = memScoped { GetPropertyInfo(Id, ppPropertyInfo?.getPointer(this)) }
    fun GetProperty(Id: Int, pValue: CPointer<*>?): Int = checkHresult(abiISdo_8(ptr, Id, pValue))
    fun GetProperty(Id: Int, pValue: CValuesRef<*>?): Int = memScoped { GetProperty(Id, pValue?.getPointer(this)) }
    fun PutProperty(Id: Int, pValue: CPointer<*>?): Int = checkHresult(abiISdo_9(ptr, Id, pValue))
    fun PutProperty(Id: Int, pValue: CValuesRef<*>?): Int = memScoped { PutProperty(Id, pValue?.getPointer(this)) }
    fun ResetProperty(Id: Int): Int = checkHresult(abiISdo_10(ptr, Id))
    fun Apply(): Int = checkHresult(abiISdo_11(ptr))
    fun Restore(): Int = checkHresult(abiISdo_12(ptr))
    fun get__NewEnum(ppEnumVARIANT: CPointer<*>?): Int = checkHresult(abiISdo_13(ptr, ppEnumVARIANT))
    fun get__NewEnum(ppEnumVARIANT: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppEnumVARIANT?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56bc53deu, 0x96dbu, 0x11d1u, 0xbf3f000000000000uL)
    }
}

interface ISdoImpl : windows.win32.system.com.IDispatchImpl {
    fun GetPropertyInfo(Id: Int, ppPropertyInfo: COpaquePointer?): Int
    fun GetProperty(Id: Int, pValue: COpaquePointer?): Int
    fun PutProperty(Id: Int, pValue: COpaquePointer?): Int
    fun ResetProperty(Id: Int): Int
    fun Apply(): Int
    fun Restore(): Int
    fun get__NewEnum(ppEnumVARIANT: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56bc53deu, 0x96dbu, 0x11d1u, 0xbf3f000000000000uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x56bc53deu, 0x96dbu, 0x11d1u, 0xbf3f000000000000uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISdoImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISdoImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISdoImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISdoImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISdoImpl).GetPropertyInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISdoImpl).GetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISdoImpl).PutProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISdoImpl).ResetProperty(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISdoImpl).Apply() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISdoImpl).Restore() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISdoImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiISdoCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISdoCollection_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISdoCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISdoCollection_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISdoCollection_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISdoCollection_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISdoCollection_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISdoCollection_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISdoCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(pCount: CPointer<*>?): Int = checkHresult(abiISdoCollection_7(ptr, pCount))
    fun get_Count(pCount: CValuesRef<*>?): Int = memScoped { get_Count(pCount?.getPointer(this)) }
    fun Add(bstrName: CPointer<*>?, ppItem: CPointer<*>?): Int = checkHresult(abiISdoCollection_8(ptr, bstrName, ppItem))
    fun Add(bstrName: CValuesRef<*>?, ppItem: CValuesRef<*>?): Int = memScoped { Add(bstrName?.getPointer(this), ppItem?.getPointer(this)) }
    fun Remove(pItem: CPointer<*>?): Int = checkHresult(abiISdoCollection_9(ptr, pItem))
    fun Remove(pItem: CValuesRef<*>?): Int = memScoped { Remove(pItem?.getPointer(this)) }
    fun RemoveAll(): Int = checkHresult(abiISdoCollection_10(ptr))
    fun Reload(): Int = checkHresult(abiISdoCollection_11(ptr))
    fun IsNameUnique(bstrName: CPointer<*>?, pBool: CPointer<*>?): Int = checkHresult(abiISdoCollection_12(ptr, bstrName, pBool))
    fun IsNameUnique(bstrName: CValuesRef<*>?, pBool: CValuesRef<*>?): Int = memScoped { IsNameUnique(bstrName?.getPointer(this), pBool?.getPointer(this)) }
    fun Item(Name: CPointer<*>?, pItem: CPointer<*>?): Int = checkHresult(abiISdoCollection_13(ptr, Name, pItem))
    fun Item(Name: CValuesRef<*>?, pItem: CValuesRef<*>?): Int = memScoped { Item(Name?.getPointer(this), pItem?.getPointer(this)) }
    fun get__NewEnum(ppEnumVARIANT: CPointer<*>?): Int = checkHresult(abiISdoCollection_14(ptr, ppEnumVARIANT))
    fun get__NewEnum(ppEnumVARIANT: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppEnumVARIANT?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56bc53e2u, 0x96dbu, 0x11d1u, 0xbf3f000000000000uL)
    }
}

interface ISdoCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(pCount: COpaquePointer?): Int
    fun Add(bstrName: COpaquePointer?, ppItem: COpaquePointer?): Int
    fun Remove(pItem: COpaquePointer?): Int
    fun RemoveAll(): Int
    fun Reload(): Int
    fun IsNameUnique(bstrName: COpaquePointer?, pBool: COpaquePointer?): Int
    fun Item(Name: COpaquePointer?, pItem: COpaquePointer?): Int
    fun get__NewEnum(ppEnumVARIANT: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56bc53e2u, 0x96dbu, 0x11d1u, 0xbf3f000000000000uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x56bc53e2u, 0x96dbu, 0x11d1u, 0xbf3f000000000000uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISdoCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISdoCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISdoCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISdoCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISdoCollectionImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISdoCollectionImpl).Add(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISdoCollectionImpl).Remove(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISdoCollectionImpl).RemoveAll() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISdoCollectionImpl).Reload() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISdoCollectionImpl).IsNameUnique(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISdoCollectionImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISdoCollectionImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiISdoDictionaryOld_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISdoDictionaryOld_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiISdoDictionaryOld_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiISdoDictionaryOld_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiISdoDictionaryOld_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISdoDictionaryOld(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun EnumAttributes(Id: CPointer<*>?, pValues: CPointer<*>?): Int = checkHresult(abiISdoDictionaryOld_7(ptr, Id, pValues))
    fun EnumAttributes(Id: CValuesRef<*>?, pValues: CValuesRef<*>?): Int = memScoped { EnumAttributes(Id?.getPointer(this), pValues?.getPointer(this)) }
    fun GetAttributeInfo(Id: UInt, pInfoIDs: CPointer<*>?, pInfoValues: CPointer<*>?): Int = checkHresult(abiISdoDictionaryOld_8(ptr, Id, pInfoIDs, pInfoValues))
    fun GetAttributeInfo(Id: UInt, pInfoIDs: CValuesRef<*>?, pInfoValues: CValuesRef<*>?): Int = memScoped { GetAttributeInfo(Id, pInfoIDs?.getPointer(this), pInfoValues?.getPointer(this)) }
    fun EnumAttributeValues(Id: UInt, pValueIds: CPointer<*>?, pValuesDesc: CPointer<*>?): Int = checkHresult(abiISdoDictionaryOld_9(ptr, Id, pValueIds, pValuesDesc))
    fun EnumAttributeValues(Id: UInt, pValueIds: CValuesRef<*>?, pValuesDesc: CValuesRef<*>?): Int = memScoped { EnumAttributeValues(Id, pValueIds?.getPointer(this), pValuesDesc?.getPointer(this)) }
    fun CreateAttribute(Id: UInt, ppAttributeObject: CPointer<*>?): Int = checkHresult(abiISdoDictionaryOld_10(ptr, Id, ppAttributeObject))
    fun CreateAttribute(Id: UInt, ppAttributeObject: CValuesRef<*>?): Int = memScoped { CreateAttribute(Id, ppAttributeObject?.getPointer(this)) }
    fun GetAttributeID(bstrAttributeName: CPointer<*>?, pId: CPointer<*>?): Int = checkHresult(abiISdoDictionaryOld_11(ptr, bstrAttributeName, pId))
    fun GetAttributeID(bstrAttributeName: CValuesRef<*>?, pId: CValuesRef<*>?): Int = memScoped { GetAttributeID(bstrAttributeName?.getPointer(this), pId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd432e5f4u, 0x53d8u, 0x11d2u, 0x9a3a00c04fb998acuL)
    }
}

interface ISdoDictionaryOldImpl : windows.win32.system.com.IDispatchImpl {
    fun EnumAttributes(Id: COpaquePointer?, pValues: COpaquePointer?): Int
    fun GetAttributeInfo(Id: UInt, pInfoIDs: COpaquePointer?, pInfoValues: COpaquePointer?): Int
    fun EnumAttributeValues(Id: UInt, pValueIds: COpaquePointer?, pValuesDesc: COpaquePointer?): Int
    fun CreateAttribute(Id: UInt, ppAttributeObject: COpaquePointer?): Int
    fun GetAttributeID(bstrAttributeName: COpaquePointer?, pId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd432e5f4u, 0x53d8u, 0x11d2u, 0x9a3a00c04fb998acuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd432e5f4u, 0x53d8u, 0x11d2u, 0x9a3a00c04fb998acuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISdoDictionaryOldImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISdoDictionaryOldImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISdoDictionaryOldImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISdoDictionaryOldImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISdoDictionaryOldImpl).EnumAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISdoDictionaryOldImpl).GetAttributeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISdoDictionaryOldImpl).EnumAttributeValues(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ISdoDictionaryOldImpl).CreateAttribute(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISdoDictionaryOldImpl).GetAttributeID(a0, a1) } },
            ))
        }
    }
}

private fun abiISdoMachine_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISdoMachine_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISdoMachine_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiISdoMachine_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiISdoMachine_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISdoMachine_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISdoMachine_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISdoMachine_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISdoMachine_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISdoMachine(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Attach(bstrComputerName: CPointer<*>?): Int = checkHresult(abiISdoMachine_7(ptr, bstrComputerName))
    fun Attach(bstrComputerName: CValuesRef<*>?): Int = memScoped { Attach(bstrComputerName?.getPointer(this)) }
    fun GetDictionarySDO(ppDictionarySDO: CPointer<*>?): Int = checkHresult(abiISdoMachine_8(ptr, ppDictionarySDO))
    fun GetDictionarySDO(ppDictionarySDO: CValuesRef<*>?): Int = memScoped { GetDictionarySDO(ppDictionarySDO?.getPointer(this)) }
    fun GetServiceSDO(eDataStore: Int, bstrServiceName: CPointer<*>?, ppServiceSDO: CPointer<*>?): Int = checkHresult(abiISdoMachine_9(ptr, eDataStore, bstrServiceName, ppServiceSDO))
    fun GetServiceSDO(eDataStore: Int, bstrServiceName: CValuesRef<*>?, ppServiceSDO: CValuesRef<*>?): Int = memScoped { GetServiceSDO(eDataStore, bstrServiceName?.getPointer(this), ppServiceSDO?.getPointer(this)) }
    fun GetUserSDO(eDataStore: Int, bstrUserName: CPointer<*>?, ppUserSDO: CPointer<*>?): Int = checkHresult(abiISdoMachine_10(ptr, eDataStore, bstrUserName, ppUserSDO))
    fun GetUserSDO(eDataStore: Int, bstrUserName: CValuesRef<*>?, ppUserSDO: CValuesRef<*>?): Int = memScoped { GetUserSDO(eDataStore, bstrUserName?.getPointer(this), ppUserSDO?.getPointer(this)) }
    fun GetOSType(eOSType: CPointer<*>?): Int = checkHresult(abiISdoMachine_11(ptr, eOSType))
    fun GetOSType(eOSType: CValuesRef<*>?): Int = memScoped { GetOSType(eOSType?.getPointer(this)) }
    fun GetDomainType(eDomainType: CPointer<*>?): Int = checkHresult(abiISdoMachine_12(ptr, eDomainType))
    fun GetDomainType(eDomainType: CValuesRef<*>?): Int = memScoped { GetDomainType(eDomainType?.getPointer(this)) }
    fun IsDirectoryAvailable(boolDirectoryAvailable: CPointer<*>?): Int = checkHresult(abiISdoMachine_13(ptr, boolDirectoryAvailable))
    fun IsDirectoryAvailable(boolDirectoryAvailable: CValuesRef<*>?): Int = memScoped { IsDirectoryAvailable(boolDirectoryAvailable?.getPointer(this)) }
    fun GetAttachedComputer(bstrComputerName: CPointer<*>?): Int = checkHresult(abiISdoMachine_14(ptr, bstrComputerName))
    fun GetAttachedComputer(bstrComputerName: CValuesRef<*>?): Int = memScoped { GetAttachedComputer(bstrComputerName?.getPointer(this)) }
    fun GetSDOSchema(ppSDOSchema: CPointer<*>?): Int = checkHresult(abiISdoMachine_15(ptr, ppSDOSchema))
    fun GetSDOSchema(ppSDOSchema: CValuesRef<*>?): Int = memScoped { GetSDOSchema(ppSDOSchema?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x479f6e75u, 0x49a2u, 0x11d2u, 0x8eca00c04fc2f519uL)
    }
}

interface ISdoMachineImpl : windows.win32.system.com.IDispatchImpl {
    fun Attach(bstrComputerName: COpaquePointer?): Int
    fun GetDictionarySDO(ppDictionarySDO: COpaquePointer?): Int
    fun GetServiceSDO(eDataStore: Int, bstrServiceName: COpaquePointer?, ppServiceSDO: COpaquePointer?): Int
    fun GetUserSDO(eDataStore: Int, bstrUserName: COpaquePointer?, ppUserSDO: COpaquePointer?): Int
    fun GetOSType(eOSType: COpaquePointer?): Int
    fun GetDomainType(eDomainType: COpaquePointer?): Int
    fun IsDirectoryAvailable(boolDirectoryAvailable: COpaquePointer?): Int
    fun GetAttachedComputer(bstrComputerName: COpaquePointer?): Int
    fun GetSDOSchema(ppSDOSchema: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x479f6e75u, 0x49a2u, 0x11d2u, 0x8eca00c04fc2f519uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x479f6e75u, 0x49a2u, 0x11d2u, 0x8eca00c04fc2f519uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISdoMachineImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISdoMachineImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISdoMachineImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISdoMachineImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISdoMachineImpl).Attach(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISdoMachineImpl).GetDictionarySDO(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISdoMachineImpl).GetServiceSDO(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISdoMachineImpl).GetUserSDO(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISdoMachineImpl).GetOSType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISdoMachineImpl).GetDomainType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISdoMachineImpl).IsDirectoryAvailable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISdoMachineImpl).GetAttachedComputer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISdoMachineImpl).GetSDOSchema(a0) } },
            ))
        }
    }
}

private fun abiISdoMachine2_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISdoMachine2_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISdoMachine2_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Short): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt())

private fun abiISdoMachine2_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISdoMachine2_20(self: COpaquePointer?): Int = method(self, 20).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ISdoMachine2(ptr: COpaquePointer) : ISdoMachine(ptr) {
    fun GetTemplatesSDO(bstrServiceName: CPointer<*>?, ppTemplatesSDO: CPointer<*>?): Int = checkHresult(abiISdoMachine2_16(ptr, bstrServiceName, ppTemplatesSDO))
    fun GetTemplatesSDO(bstrServiceName: CValuesRef<*>?, ppTemplatesSDO: CValuesRef<*>?): Int = memScoped { GetTemplatesSDO(bstrServiceName?.getPointer(this), ppTemplatesSDO?.getPointer(this)) }
    fun EnableTemplates(): Int = checkHresult(abiISdoMachine2_17(ptr))
    fun SyncConfigAgainstTemplates(bstrServiceName: CPointer<*>?, ppConfigRoot: CPointer<*>?, ppTemplatesRoot: CPointer<*>?, bForcedSync: Short): Int = checkHresult(abiISdoMachine2_18(ptr, bstrServiceName, ppConfigRoot, ppTemplatesRoot, bForcedSync))
    fun SyncConfigAgainstTemplates(bstrServiceName: CValuesRef<*>?, ppConfigRoot: CValuesRef<*>?, ppTemplatesRoot: CValuesRef<*>?, bForcedSync: Short): Int = memScoped { SyncConfigAgainstTemplates(bstrServiceName?.getPointer(this), ppConfigRoot?.getPointer(this), ppTemplatesRoot?.getPointer(this), bForcedSync) }
    fun ImportRemoteTemplates(pLocalTemplatesRoot: CPointer<*>?, bstrRemoteMachineName: CPointer<*>?): Int = checkHresult(abiISdoMachine2_19(ptr, pLocalTemplatesRoot, bstrRemoteMachineName))
    fun ImportRemoteTemplates(pLocalTemplatesRoot: CValuesRef<*>?, bstrRemoteMachineName: CValuesRef<*>?): Int = memScoped { ImportRemoteTemplates(pLocalTemplatesRoot?.getPointer(this), bstrRemoteMachineName?.getPointer(this)) }
    fun Reload(): Int = checkHresult(abiISdoMachine2_20(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x518e5ffeu, 0xd8ceu, 0x4f7eu, 0xa5dbb40a35419d3buL)
    }
}

interface ISdoMachine2Impl : ISdoMachineImpl {
    fun GetTemplatesSDO(bstrServiceName: COpaquePointer?, ppTemplatesSDO: COpaquePointer?): Int
    fun EnableTemplates(): Int
    fun SyncConfigAgainstTemplates(bstrServiceName: COpaquePointer?, ppConfigRoot: COpaquePointer?, ppTemplatesRoot: COpaquePointer?, bForcedSync: Short): Int
    fun ImportRemoteTemplates(pLocalTemplatesRoot: COpaquePointer?, bstrRemoteMachineName: COpaquePointer?): Int
    fun Reload(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x518e5ffeu, 0xd8ceu, 0x4f7eu, 0xa5dbb40a35419d3buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x518e5ffeu, 0xd8ceu, 0x4f7eu, 0xa5dbb40a35419d3buL), guidOf(0x479f6e75u, 0x49a2u, 0x11d2u, 0x8eca00c04fc2f519uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISdoMachine2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISdoMachine2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISdoMachine2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISdoMachine2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISdoMachine2Impl).Attach(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISdoMachine2Impl).GetDictionarySDO(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISdoMachine2Impl).GetServiceSDO(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISdoMachine2Impl).GetUserSDO(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISdoMachine2Impl).GetOSType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISdoMachine2Impl).GetDomainType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISdoMachine2Impl).IsDirectoryAvailable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISdoMachine2Impl).GetAttachedComputer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISdoMachine2Impl).GetSDOSchema(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISdoMachine2Impl).GetTemplatesSDO(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISdoMachine2Impl).EnableTemplates() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Short -> implemented(self) { (it as ISdoMachine2Impl).SyncConfigAgainstTemplates(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISdoMachine2Impl).ImportRemoteTemplates(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISdoMachine2Impl).Reload() } },
            ))
        }
    }
}

private fun abiISdoServiceControl_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISdoServiceControl_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISdoServiceControl_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISdoServiceControl_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ISdoServiceControl(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun StartService(): Int = checkHresult(abiISdoServiceControl_7(ptr))
    fun StopService(): Int = checkHresult(abiISdoServiceControl_8(ptr))
    fun GetServiceStatus(status: CPointer<*>?): Int = checkHresult(abiISdoServiceControl_9(ptr, status))
    fun GetServiceStatus(status: CValuesRef<*>?): Int = memScoped { GetServiceStatus(status?.getPointer(this)) }
    fun ResetService(): Int = checkHresult(abiISdoServiceControl_10(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x479f6e74u, 0x49a2u, 0x11d2u, 0x8eca00c04fc2f519uL)
    }
}

interface ISdoServiceControlImpl : windows.win32.system.com.IDispatchImpl {
    fun StartService(): Int
    fun StopService(): Int
    fun GetServiceStatus(status: COpaquePointer?): Int
    fun ResetService(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x479f6e74u, 0x49a2u, 0x11d2u, 0x8eca00c04fc2f519uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x479f6e74u, 0x49a2u, 0x11d2u, 0x8eca00c04fc2f519uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISdoServiceControlImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISdoServiceControlImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISdoServiceControlImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISdoServiceControlImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISdoServiceControlImpl).StartService() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISdoServiceControlImpl).StopService() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISdoServiceControlImpl).GetServiceStatus(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISdoServiceControlImpl).ResetService() } },
            ))
        }
    }
}

private fun abiITemplateSdo_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITemplateSdo_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITemplateSdo_16(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class ITemplateSdo(ptr: COpaquePointer) : ISdo(ptr) {
    fun AddToCollection(bstrName: CPointer<*>?, pCollection: CPointer<*>?, ppItem: CPointer<*>?): Int = checkHresult(abiITemplateSdo_14(ptr, bstrName, pCollection, ppItem))
    fun AddToCollection(bstrName: CValuesRef<*>?, pCollection: CValuesRef<*>?, ppItem: CValuesRef<*>?): Int = memScoped { AddToCollection(bstrName?.getPointer(this), pCollection?.getPointer(this), ppItem?.getPointer(this)) }
    fun AddToSdo(bstrName: CPointer<*>?, pSdoTarget: CPointer<*>?, ppItem: CPointer<*>?): Int = checkHresult(abiITemplateSdo_15(ptr, bstrName, pSdoTarget, ppItem))
    fun AddToSdo(bstrName: CValuesRef<*>?, pSdoTarget: CValuesRef<*>?, ppItem: CValuesRef<*>?): Int = memScoped { AddToSdo(bstrName?.getPointer(this), pSdoTarget?.getPointer(this), ppItem?.getPointer(this)) }
    fun AddToSdoAsProperty(pSdoTarget: CPointer<*>?, id: Int): Int = checkHresult(abiITemplateSdo_16(ptr, pSdoTarget, id))
    fun AddToSdoAsProperty(pSdoTarget: CValuesRef<*>?, id: Int): Int = memScoped { AddToSdoAsProperty(pSdoTarget?.getPointer(this), id) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8aa85302u, 0xd2e2u, 0x4e20u, 0x8b1fa571e437d6c9uL)
    }
}

interface ITemplateSdoImpl : ISdoImpl {
    fun AddToCollection(bstrName: COpaquePointer?, pCollection: COpaquePointer?, ppItem: COpaquePointer?): Int
    fun AddToSdo(bstrName: COpaquePointer?, pSdoTarget: COpaquePointer?, ppItem: COpaquePointer?): Int
    fun AddToSdoAsProperty(pSdoTarget: COpaquePointer?, id: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8aa85302u, 0xd2e2u, 0x4e20u, 0x8b1fa571e437d6c9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8aa85302u, 0xd2e2u, 0x4e20u, 0x8b1fa571e437d6c9uL), guidOf(0x56bc53deu, 0x96dbu, 0x11d1u, 0xbf3f000000000000uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITemplateSdoImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITemplateSdoImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITemplateSdoImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITemplateSdoImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITemplateSdoImpl).GetPropertyInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITemplateSdoImpl).GetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITemplateSdoImpl).PutProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITemplateSdoImpl).ResetProperty(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITemplateSdoImpl).Apply() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITemplateSdoImpl).Restore() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITemplateSdoImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITemplateSdoImpl).AddToCollection(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITemplateSdoImpl).AddToSdo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ITemplateSdoImpl).AddToSdoAsProperty(a0, a1) } },
            ))
        }
    }
}

typealias NAMESPROPERTIES = Int

const val PROPERTY_NAMES_REALMS: Int = 1026

typealias NAPPROPERTIES = Int

const val PROPERTY_NAP_POLICIES_COLLECTION: Int = 1026

const val PROPERTY_SHV_TEMPLATES_COLLECTION: Int = 1027

typealias NEW_LOG_FILE_FREQUENCY = Int

const val IAS_LOGGING_UNLIMITED_SIZE: Int = 0

const val IAS_LOGGING_DAILY: Int = 1

const val IAS_LOGGING_WEEKLY: Int = 2

const val IAS_LOGGING_MONTHLY: Int = 3

const val IAS_LOGGING_WHEN_FILE_SIZE_REACHES: Int = 4

typealias NTEVENTLOGPROPERTIES = Int

const val PROPERTY_EVENTLOG_LOG_APPLICATION_EVENTS: Int = 1026

const val PROPERTY_EVENTLOG_LOG_MALFORMED: Int = 1027

const val PROPERTY_EVENTLOG_LOG_DEBUG: Int = 1028

typealias NTSAMPROPERTIES = Int

const val PROPERTY_NTSAM_ALLOW_LM_AUTHENTICATION: Int = 1026

typealias POLICYPROPERTIES = Int

const val PROPERTY_POLICY_CONSTRAINT: Int = 1024

const val PROPERTY_POLICY_MERIT: Int = 1025

const val PROPERTY_POLICY_UNUSED0: Int = 1026

const val PROPERTY_POLICY_UNUSED1: Int = 1027

const val PROPERTY_POLICY_PROFILE_NAME: Int = 1028

const val PROPERTY_POLICY_ACTION: Int = 1029

const val PROPERTY_POLICY_CONDITIONS_COLLECTION: Int = 1030

const val PROPERTY_POLICY_ENABLED: Int = 1031

const val PROPERTY_POLICY_SOURCETAG: Int = 1032

typealias PROFILEPROPERTIES = Int

const val PROPERTY_PROFILE_ATTRIBUTES_COLLECTION: Int = 1024

const val PROPERTY_PROFILE_IPFILTER_TEMPLATE_GUID: Int = 1025

typealias PROTOCOLPROPERTIES = Int

const val PROPERTY_PROTOCOL_REQUEST_HANDLER: Int = 1026

const val PROPERTY_PROTOCOL_START: Int = 1027

typealias RADIUSPROPERTIES = Int

const val PROPERTY_RADIUS_ACCOUNTING_PORT: Int = 1027

const val PROPERTY_RADIUS_AUTHENTICATION_PORT: Int = 1028

const val PROPERTY_RADIUS_CLIENTS_COLLECTION: Int = 1029

const val PROPERTY_RADIUS_VENDORS_COLLECTION: Int = 1030

typealias RADIUSPROXYPROPERTIES = Int

const val PROPERTY_RADIUSPROXY_SERVERGROUPS: Int = 1026

typealias RADIUSSERVERGROUPPROPERTIES = Int

const val PROPERTY_RADIUSSERVERGROUP_SERVERS_COLLECTION: Int = 1024

typealias RADIUSSERVERPROPERTIES = Int

const val PROPERTY_RADIUSSERVER_AUTH_PORT: Int = 1024

const val PROPERTY_RADIUSSERVER_AUTH_SECRET: Int = 1025

const val PROPERTY_RADIUSSERVER_ACCT_PORT: Int = 1026

const val PROPERTY_RADIUSSERVER_ACCT_SECRET: Int = 1027

const val PROPERTY_RADIUSSERVER_ADDRESS: Int = 1028

const val PROPERTY_RADIUSSERVER_FORWARD_ACCT_ONOFF: Int = 1029

const val PROPERTY_RADIUSSERVER_PRIORITY: Int = 1030

const val PROPERTY_RADIUSSERVER_WEIGHT: Int = 1031

const val PROPERTY_RADIUSSERVER_TIMEOUT: Int = 1032

const val PROPERTY_RADIUSSERVER_MAX_LOST: Int = 1033

const val PROPERTY_RADIUSSERVER_BLACKOUT: Int = 1034

const val PROPERTY_RADIUSSERVER_SEND_SIGNATURE: Int = 1035

const val PROPERTY_RADIUSSERVER_AUTH_SECRET_TEMPLATE_GUID: Int = 1036

const val PROPERTY_RADIUSSERVER_ACCT_SECRET_TEMPLATE_GUID: Int = 1037

typealias RADIUS_ACTION = Int

const val raContinue: Int = 0

const val raReject: Int = 1

const val raAccept: Int = 2

class RADIUS_ATTRIBUTE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var dwValue: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var lpValue: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var dwAttrType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fDataType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var cbDataLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(16L)
}

class RADIUS_ATTRIBUTE_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Add: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var AttributeAt: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var GetSize: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var InsertAt: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var RemoveAt: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var SetAt: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
}

typealias RADIUS_ATTRIBUTE_TYPE = Int

const val ratMinimum: Int = 0

const val ratUserName: Int = 1

const val ratUserPassword: Int = 2

const val ratCHAPPassword: Int = 3

const val ratNASIPAddress: Int = 4

const val ratNASPort: Int = 5

const val ratServiceType: Int = 6

const val ratFramedProtocol: Int = 7

const val ratFramedIPAddress: Int = 8

const val ratFramedIPNetmask: Int = 9

const val ratFramedRouting: Int = 10

const val ratFilterId: Int = 11

const val ratFramedMTU: Int = 12

const val ratFramedCompression: Int = 13

const val ratLoginIPHost: Int = 14

const val ratLoginService: Int = 15

const val ratLoginPort: Int = 16

const val ratReplyMessage: Int = 18

const val ratCallbackNumber: Int = 19

const val ratCallbackId: Int = 20

const val ratFramedRoute: Int = 22

const val ratFramedIPXNetwork: Int = 23

const val ratState: Int = 24

const val ratClass: Int = 25

const val ratVendorSpecific: Int = 26

const val ratSessionTimeout: Int = 27

const val ratIdleTimeout: Int = 28

const val ratTerminationAction: Int = 29

const val ratCalledStationId: Int = 30

const val ratCallingStationId: Int = 31

const val ratNASIdentifier: Int = 32

const val ratProxyState: Int = 33

const val ratLoginLATService: Int = 34

const val ratLoginLATNode: Int = 35

const val ratLoginLATGroup: Int = 36

const val ratFramedAppleTalkLink: Int = 37

const val ratFramedAppleTalkNetwork: Int = 38

const val ratFramedAppleTalkZone: Int = 39

const val ratAcctStatusType: Int = 40

const val ratAcctDelayTime: Int = 41

const val ratAcctInputOctets: Int = 42

const val ratAcctOutputOctets: Int = 43

const val ratAcctSessionId: Int = 44

const val ratAcctAuthentic: Int = 45

const val ratAcctSessionTime: Int = 46

const val ratAcctInputPackets: Int = 47

const val ratAcctOutputPackets: Int = 48

const val ratAcctTerminationCause: Int = 49

const val ratCHAPChallenge: Int = 60

const val ratNASPortType: Int = 61

const val ratPortLimit: Int = 62

const val ratTunnelType: Int = 64

const val ratMediumType: Int = 65

const val ratTunnelPassword: Int = 69

const val ratTunnelPrivateGroupID: Int = 81

const val ratNASIPv6Address: Int = 95

const val ratFramedInterfaceId: Int = 96

const val ratFramedIPv6Prefix: Int = 97

const val ratLoginIPv6Host: Int = 98

const val ratFramedIPv6Route: Int = 99

const val ratFramedIPv6Pool: Int = 100

const val ratCode: Int = 262

const val ratIdentifier: Int = 263

const val ratAuthenticator: Int = 264

const val ratSrcIPAddress: Int = 265

const val ratSrcPort: Int = 266

const val ratProvider: Int = 267

const val ratStrippedUserName: Int = 268

const val ratFQUserName: Int = 269

const val ratPolicyName: Int = 270

const val ratUniqueId: Int = 271

const val ratExtensionState: Int = 272

const val ratEAPTLV: Int = 273

const val ratRejectReasonCode: Int = 274

const val ratCRPPolicyName: Int = 275

const val ratProviderName: Int = 276

const val ratClearTextPassword: Int = 277

const val ratSrcIPv6Address: Int = 278

const val ratCertificateThumbprint: Int = 279

typealias RADIUS_AUTHENTICATION_PROVIDER = Int

const val rapUnknown: Int = 0

const val rapUsersFile: Int = 1

const val rapProxy: Int = 2

const val rapWindowsNT: Int = 3

const val rapMCIS: Int = 4

const val rapODBC: Int = 5

const val rapNone: Int = 6

typealias RADIUS_CODE = Int

const val rcUnknown: Int = 0

const val rcAccessRequest: Int = 1

const val rcAccessAccept: Int = 2

const val rcAccessReject: Int = 3

const val rcAccountingRequest: Int = 4

const val rcAccountingResponse: Int = 5

const val rcAccessChallenge: Int = 11

const val rcDiscard: Int = 256

typealias RADIUS_DATA_TYPE = Int

const val rdtUnknown: Int = 0

const val rdtString: Int = 1

const val rdtAddress: Int = 2

const val rdtInteger: Int = 3

const val rdtTime: Int = 4

const val rdtIpv6Address: Int = 5

class RADIUS_EXTENSION_CONTROL_BLOCK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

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
    var repPoint: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var rcRequestType: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var rcResponseType: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var GetRequest: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var GetResponse: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var SetResponseType: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
}

typealias RADIUS_EXTENSION_POINT = Int

const val repAuthentication: Int = 0

const val repAuthorization: Int = 1

typealias RADIUS_REJECT_REASON_CODE = Int

const val rrrcUndefined: Int = 0

const val rrrcAccountUnknown: Int = 1

const val rrrcAccountDisabled: Int = 2

const val rrrcAccountExpired: Int = 3

const val rrrcAuthenticationFailure: Int = 4

class RADIUS_VSA_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(7, 1)

    val VendorId: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var VendorType: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var VendorLength: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    val AttributeSpecific: CPointer<UByteVar> get() = arrayMemberAt(6L)
}

typealias REMEDIATIONSERVERGROUPPROPERTIES = Int

const val PROPERTY_REMEDIATIONSERVERGROUP_SERVERS_COLLECTION: Int = 1024

typealias REMEDIATIONSERVERPROPERTIES = Int

const val PROPERTY_REMEDIATIONSERVER_ADDRESS: Int = 1024

const val PROPERTY_REMEDIATIONSERVER_FRIENDLY_NAME: Int = 1025

typealias REMEDIATIONSERVERSPROPERTIES = Int

const val PROPERTY_REMEDIATIONSERVERS_SERVERGROUPS: Int = 1026

typealias SERVICE_TYPE = Int

const val SERVICE_TYPE_IAS: Int = 0

const val SERVICE_TYPE_RAS: Int = 1

const val SERVICE_TYPE_RAMGMTSVC: Int = 2

const val SERVICE_TYPE_MAX: Int = 3

typealias SHAREDSECRETPROPERTIES = Int

const val PROPERTY_SHAREDSECRET_STRING: Int = 1024

typealias SHVTEMPLATEPROPERTIES = Int

const val PROPERTY_SHV_COMBINATION_TYPE: Int = 1024

const val PROPERTY_SHV_LIST: Int = 1025

const val PROPERTY_SHVCONFIG_LIST: Int = 1026

typealias SHV_COMBINATION_TYPE = Int

const val SHV_COMBINATION_TYPE_ALL_PASS: Int = 0

const val SHV_COMBINATION_TYPE_ALL_FAIL: Int = 1

const val SHV_COMBINATION_TYPE_ONE_OR_MORE_PASS: Int = 2

const val SHV_COMBINATION_TYPE_ONE_OR_MORE_FAIL: Int = 3

const val SHV_COMBINATION_TYPE_ONE_OR_MORE_INFECTED: Int = 4

const val SHV_COMBINATION_TYPE_ONE_OR_MORE_TRANSITIONAL: Int = 5

const val SHV_COMBINATION_TYPE_ONE_OR_MORE_UNKNOWN: Int = 6

const val SHV_COMBINATION_TYPE_MAX: Int = 7

val SdoMachine: CValue<GUID> get() = guidOf(0xe9218ae7u, 0x9e91u, 0x11d1u, 0xbf600080c7846bc0uL)

typealias TEMPLATESPROPERTIES = Int

const val PROPERTY_TEMPLATES_POLICIES_TEMPLATES: Int = 1024

const val PROPERTY_TEMPLATES_PROFILES_TEMPLATES: Int = 1025

const val PROPERTY_TEMPLATES_PROFILES_COLLECTION: Int = 1026

const val PROPERTY_TEMPLATES_PROXYPOLICIES_TEMPLATES: Int = 1027

const val PROPERTY_TEMPLATES_PROXYPROFILES_TEMPLATES: Int = 1028

const val PROPERTY_TEMPLATES_PROXYPROFILES_COLLECTION: Int = 1029

const val PROPERTY_TEMPLATES_REMEDIATIONSERVERGROUPS_TEMPLATES: Int = 1030

const val PROPERTY_TEMPLATES_SHVTEMPLATES_TEMPLATES: Int = 1031

const val PROPERTY_TEMPLATES_CLIENTS_TEMPLATES: Int = 1032

const val PROPERTY_TEMPLATES_RADIUSSERVERS_TEMPLATES: Int = 1033

const val PROPERTY_TEMPLATES_SHAREDSECRETS_TEMPLATES: Int = 1034

const val PROPERTY_TEMPLATES_IPFILTERS_TEMPLATES: Int = 1035

typealias USERPROPERTIES = Int

const val PROPERTY_USER_CALLING_STATION_ID: Int = 1024

const val PROPERTY_USER_SAVED_CALLING_STATION_ID: Int = 1025

const val PROPERTY_USER_RADIUS_CALLBACK_NUMBER: Int = 1026

const val PROPERTY_USER_RADIUS_FRAMED_ROUTE: Int = 1027

const val PROPERTY_USER_RADIUS_FRAMED_IP_ADDRESS: Int = 1028

const val PROPERTY_USER_SAVED_RADIUS_CALLBACK_NUMBER: Int = 1029

const val PROPERTY_USER_SAVED_RADIUS_FRAMED_ROUTE: Int = 1030

const val PROPERTY_USER_SAVED_RADIUS_FRAMED_IP_ADDRESS: Int = 1031

const val PROPERTY_USER_ALLOW_DIALIN: Int = 1032

const val PROPERTY_USER_SERVICE_TYPE: Int = 1033

const val PROPERTY_USER_RADIUS_FRAMED_IPV6_ROUTE: Int = 1034

const val PROPERTY_USER_SAVED_RADIUS_FRAMED_IPV6_ROUTE: Int = 1035

const val PROPERTY_USER_RADIUS_FRAMED_INTERFACE_ID: Int = 1036

const val PROPERTY_USER_SAVED_RADIUS_FRAMED_INTERFACE_ID: Int = 1037

const val PROPERTY_USER_RADIUS_FRAMED_IPV6_PREFIX: Int = 1038

const val PROPERTY_USER_SAVED_RADIUS_FRAMED_IPV6_PREFIX: Int = 1039

typealias VENDORPROPERTIES = Int

const val PROPERTY_NAS_VENDOR_ID: Int = 1024

