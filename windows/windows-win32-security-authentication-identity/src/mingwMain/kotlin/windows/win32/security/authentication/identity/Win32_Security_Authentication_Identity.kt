@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.security.authentication.identity

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(219)

typealias ASC_REQ_FLAGS = UInt

const val ASC_REQ_DELEGATE: UInt = 0x1u

const val ASC_REQ_MUTUAL_AUTH: UInt = 0x2u

const val ASC_REQ_REPLAY_DETECT: UInt = 0x4u

const val ASC_REQ_SEQUENCE_DETECT: UInt = 0x8u

const val ASC_REQ_CONFIDENTIALITY: UInt = 0x10u

const val ASC_REQ_USE_SESSION_KEY: UInt = 0x20u

const val ASC_REQ_SESSION_TICKET: UInt = 0x40u

const val ASC_REQ_ALLOCATE_MEMORY: UInt = 0x100u

const val ASC_REQ_USE_DCE_STYLE: UInt = 0x200u

const val ASC_REQ_DATAGRAM: UInt = 0x400u

const val ASC_REQ_CONNECTION: UInt = 0x800u

const val ASC_REQ_CALL_LEVEL: UInt = 0x1000u

const val ASC_REQ_FRAGMENT_SUPPLIED: UInt = 0x2000u

const val ASC_REQ_EXTENDED_ERROR: UInt = 0x8000u

const val ASC_REQ_STREAM: UInt = 0x10000u

const val ASC_REQ_INTEGRITY: UInt = 0x20000u

const val ASC_REQ_LICENSING: UInt = 0x40000u

const val ASC_REQ_IDENTIFY: UInt = 0x80000u

const val ASC_REQ_ALLOW_NULL_SESSION: UInt = 0x100000u

const val ASC_REQ_ALLOW_NON_USER_LOGONS: UInt = 0x200000u

const val ASC_REQ_ALLOW_CONTEXT_REPLAY: UInt = 0x400000u

const val ASC_REQ_FRAGMENT_TO_FIT: UInt = 0x800000u

const val ASC_REQ_NO_TOKEN: UInt = 0x1000000u

const val ASC_REQ_PROXY_BINDINGS: UInt = 0x4000000u

const val ASC_REQ_ALLOW_MISSING_BINDINGS: UInt = 0x10000000u

typealias ASC_REQ_HIGH_FLAGS = ULong

const val ASC_REQ_MESSAGES: ULong = 0x100000000uL

const val ASC_REQ_EXPLICIT_SESSION: ULong = 0x1000000000uL

class AUDIT_POLICY_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    val AuditSubCategoryGuid: GUID get() = memberAt(0L)
    var AuditingInformation: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val AuditCategoryGuid: GUID get() = memberAt(20L)
}

const val NTLMSP_NAME_A: String = "NTLM"

const val NTLMSP_NAME: String = "NTLM"

const val MICROSOFT_KERBEROS_NAME_A: String = "Kerberos"

const val MICROSOFT_KERBEROS_NAME_W: String = "Kerberos"

const val MICROSOFT_KERBEROS_NAME: String = "Kerberos"

const val NEGOSSP_NAME_W: String = "Negotiate"

const val NEGOSSP_NAME_A: String = "Negotiate"

const val NEGOSSP_NAME: String = "Negotiate"

const val CLOUDAP_NAME_W: String = "CloudAP"

const val ClOUDAP_NAME_A: String = "CloudAP"

const val CLOUDAP_NAME: String = "CloudAP"

const val ISSP_LEVEL: UInt = 0x20u

const val ISSP_MODE: UInt = 0x1u

const val SECPKG_FLAG_INTEGRITY: UInt = 0x1u

const val SECPKG_FLAG_PRIVACY: UInt = 0x2u

const val SECPKG_FLAG_TOKEN_ONLY: UInt = 0x4u

const val SECPKG_FLAG_DATAGRAM: UInt = 0x8u

const val SECPKG_FLAG_CONNECTION: UInt = 0x10u

const val SECPKG_FLAG_MULTI_REQUIRED: UInt = 0x20u

const val SECPKG_FLAG_CLIENT_ONLY: UInt = 0x40u

const val SECPKG_FLAG_EXTENDED_ERROR: UInt = 0x80u

const val SECPKG_FLAG_IMPERSONATION: UInt = 0x100u

const val SECPKG_FLAG_ACCEPT_WIN32_NAME: UInt = 0x200u

const val SECPKG_FLAG_STREAM: UInt = 0x400u

const val SECPKG_FLAG_NEGOTIABLE: UInt = 0x800u

const val SECPKG_FLAG_GSS_COMPATIBLE: UInt = 0x1000u

const val SECPKG_FLAG_LOGON: UInt = 0x2000u

const val SECPKG_FLAG_ASCII_BUFFERS: UInt = 0x4000u

const val SECPKG_FLAG_FRAGMENT: UInt = 0x8000u

const val SECPKG_FLAG_MUTUAL_AUTH: UInt = 0x10000u

const val SECPKG_FLAG_DELEGATION: UInt = 0x20000u

const val SECPKG_FLAG_READONLY_WITH_CHECKSUM: UInt = 0x40000u

const val SECPKG_FLAG_RESTRICTED_TOKENS: UInt = 0x80000u

const val SECPKG_FLAG_NEGO_EXTENDER: UInt = 0x100000u

const val SECPKG_FLAG_NEGOTIABLE2: UInt = 0x200000u

const val SECPKG_FLAG_APPCONTAINER_PASSTHROUGH: UInt = 0x400000u

const val SECPKG_FLAG_APPCONTAINER_CHECKS: UInt = 0x800000u

const val SECPKG_FLAG_CREDENTIAL_ISOLATION_ENABLED: UInt = 0x1000000u

const val SECPKG_FLAG_APPLY_LOOPBACK: UInt = 0x2000000u

const val SECPKG_ID_NONE: UInt = 0xffffu

const val SECPKG_CALLFLAGS_APPCONTAINER: UInt = 0x1u

const val SECPKG_CALLFLAGS_APPCONTAINER_AUTHCAPABLE: UInt = 0x2u

const val SECPKG_CALLFLAGS_FORCE_SUPPLIED: UInt = 0x4u

const val SECPKG_CALLFLAGS_APPCONTAINER_UPNCAPABLE: UInt = 0x8u

const val SECBUFFER_VERSION: UInt = 0x0u

const val SECBUFFER_EMPTY: UInt = 0x0u

const val SECBUFFER_DATA: UInt = 0x1u

const val SECBUFFER_TOKEN: UInt = 0x2u

const val SECBUFFER_PKG_PARAMS: UInt = 0x3u

const val SECBUFFER_MISSING: UInt = 0x4u

const val SECBUFFER_EXTRA: UInt = 0x5u

const val SECBUFFER_STREAM_TRAILER: UInt = 0x6u

const val SECBUFFER_STREAM_HEADER: UInt = 0x7u

const val SECBUFFER_NEGOTIATION_INFO: UInt = 0x8u

const val SECBUFFER_PADDING: UInt = 0x9u

const val SECBUFFER_STREAM: UInt = 0xau

const val SECBUFFER_MECHLIST: UInt = 0xbu

const val SECBUFFER_MECHLIST_SIGNATURE: UInt = 0xcu

const val SECBUFFER_TARGET: UInt = 0xdu

const val SECBUFFER_CHANNEL_BINDINGS: UInt = 0xeu

const val SECBUFFER_CHANGE_PASS_RESPONSE: UInt = 0xfu

const val SECBUFFER_TARGET_HOST: UInt = 0x10u

const val SECBUFFER_ALERT: UInt = 0x11u

const val SECBUFFER_APPLICATION_PROTOCOLS: UInt = 0x12u

const val SECBUFFER_SRTP_PROTECTION_PROFILES: UInt = 0x13u

const val SECBUFFER_SRTP_MASTER_KEY_IDENTIFIER: UInt = 0x14u

const val SECBUFFER_TOKEN_BINDING: UInt = 0x15u

const val SECBUFFER_PRESHARED_KEY: UInt = 0x16u

const val SECBUFFER_PRESHARED_KEY_IDENTITY: UInt = 0x17u

const val SECBUFFER_DTLS_MTU: UInt = 0x18u

const val SECBUFFER_SEND_GENERIC_TLS_EXTENSION: UInt = 0x19u

const val SECBUFFER_SUBSCRIBE_GENERIC_TLS_EXTENSION: UInt = 0x1au

const val SECBUFFER_FLAGS: UInt = 0x1bu

const val SECBUFFER_TRAFFIC_SECRETS: UInt = 0x1cu

const val SECBUFFER_CERTIFICATE_REQUEST_CONTEXT: UInt = 0x1du

const val SECBUFFER_CHANNEL_BINDINGS_RESULT: UInt = 0x1eu

const val SECBUFFER_APP_SESSION_STATE: UInt = 0x1fu

const val SECBUFFER_SESSION_TICKET: UInt = 0x20u

const val SECBUFFER_ATTRMASK: UInt = 0xf0000000u

const val SECBUFFER_READONLY: UInt = 0x80000000u

const val SECBUFFER_READONLY_WITH_CHECKSUM: UInt = 0x10000000u

const val SECBUFFER_RESERVED: UInt = 0x60000000u

const val SEC_CHANNEL_BINDINGS_AUDIT_BINDINGS: UInt = 0x1u

const val SEC_CHANNEL_BINDINGS_VALID_FLAGS: UInt = 0x1u

const val SEC_CHANNEL_BINDINGS_RESULT_CLIENT_SUPPORT: UInt = 0x1u

const val SEC_CHANNEL_BINDINGS_RESULT_ABSENT: UInt = 0x2u

const val SEC_CHANNEL_BINDINGS_RESULT_NOTVALID_MISMATCH: UInt = 0x4u

const val SEC_CHANNEL_BINDINGS_RESULT_NOTVALID_MISSING: UInt = 0x8u

const val SEC_CHANNEL_BINDINGS_RESULT_VALID_MATCHED: UInt = 0x10u

const val SEC_CHANNEL_BINDINGS_RESULT_VALID_PROXY: UInt = 0x20u

const val SEC_CHANNEL_BINDINGS_RESULT_VALID_MISSING: UInt = 0x40u

const val SZ_ALG_MAX_SIZE: UInt = 0x40u

const val SECURITY_NATIVE_DREP: UInt = 0x10u

const val SECURITY_NETWORK_DREP: UInt = 0x0u

const val SECPKG_CRED_BOTH: UInt = 0x3u

const val SECPKG_CRED_DEFAULT: UInt = 0x4u

const val SECPKG_CRED_RESERVED: UInt = 0xf0000000u

const val SECPKG_CRED_AUTOLOGON_RESTRICTED: UInt = 0x10u

const val SECPKG_CRED_PROCESS_POLICY_ONLY: UInt = 0x20u

const val SECPKG_CRED_KERB_ANCHOR_DS_VERSION: UInt = 0x40u

const val ISC_RET_DELEGATE: UInt = 0x1u

const val ISC_RET_MUTUAL_AUTH: UInt = 0x2u

const val ISC_RET_REPLAY_DETECT: UInt = 0x4u

const val ISC_RET_SEQUENCE_DETECT: UInt = 0x8u

const val ISC_RET_CONFIDENTIALITY: UInt = 0x10u

const val ISC_RET_USE_SESSION_KEY: UInt = 0x20u

const val ISC_RET_USED_COLLECTED_CREDS: UInt = 0x40u

const val ISC_RET_USED_SUPPLIED_CREDS: UInt = 0x80u

const val ISC_RET_ALLOCATED_MEMORY: UInt = 0x100u

const val ISC_RET_USED_DCE_STYLE: UInt = 0x200u

const val ISC_RET_DATAGRAM: UInt = 0x400u

const val ISC_RET_CONNECTION: UInt = 0x800u

const val ISC_RET_INTERMEDIATE_RETURN: UInt = 0x1000u

const val ISC_RET_CALL_LEVEL: UInt = 0x2000u

const val ISC_RET_EXTENDED_ERROR: UInt = 0x4000u

const val ISC_RET_STREAM: UInt = 0x8000u

const val ISC_RET_INTEGRITY: UInt = 0x10000u

const val ISC_RET_IDENTIFY: UInt = 0x20000u

const val ISC_RET_NULL_SESSION: UInt = 0x40000u

const val ISC_RET_MANUAL_CRED_VALIDATION: UInt = 0x80000u

const val ISC_RET_RESERVED1: UInt = 0x100000u

const val ISC_RET_FRAGMENT_ONLY: UInt = 0x200000u

const val ISC_RET_FORWARD_CREDENTIALS: UInt = 0x400000u

const val ISC_RET_USED_HTTP_STYLE: UInt = 0x1000000u

const val ISC_RET_NO_ADDITIONAL_TOKEN: UInt = 0x2000000u

const val ISC_RET_REAUTHENTICATION: UInt = 0x8000000u

const val ISC_RET_CONFIDENTIALITY_ONLY: UInt = 0x40000000u

const val ISC_RET_MESSAGES: ULong = 0x100000000uL

const val ISC_RET_DEFERRED_CRED_VALIDATION: ULong = 0x200000000uL

const val ISC_RET_NO_POST_HANDSHAKE_AUTH: ULong = 0x400000000uL

const val ISC_RET_REUSE_SESSION_TICKETS: ULong = 0x800000000uL

const val ISC_RET_EXPLICIT_SESSION: ULong = 0x1000000000uL

const val ASC_RET_DELEGATE: UInt = 0x1u

const val ASC_RET_MUTUAL_AUTH: UInt = 0x2u

const val ASC_RET_REPLAY_DETECT: UInt = 0x4u

const val ASC_RET_SEQUENCE_DETECT: UInt = 0x8u

const val ASC_RET_CONFIDENTIALITY: UInt = 0x10u

const val ASC_RET_USE_SESSION_KEY: UInt = 0x20u

const val ASC_RET_SESSION_TICKET: UInt = 0x40u

const val ASC_RET_ALLOCATED_MEMORY: UInt = 0x100u

const val ASC_RET_USED_DCE_STYLE: UInt = 0x200u

const val ASC_RET_DATAGRAM: UInt = 0x400u

const val ASC_RET_CONNECTION: UInt = 0x800u

const val ASC_RET_CALL_LEVEL: UInt = 0x2000u

const val ASC_RET_THIRD_LEG_FAILED: UInt = 0x4000u

const val ASC_RET_EXTENDED_ERROR: UInt = 0x8000u

const val ASC_RET_STREAM: UInt = 0x10000u

const val ASC_RET_INTEGRITY: UInt = 0x20000u

const val ASC_RET_LICENSING: UInt = 0x40000u

const val ASC_RET_IDENTIFY: UInt = 0x80000u

const val ASC_RET_NULL_SESSION: UInt = 0x100000u

const val ASC_RET_ALLOW_NON_USER_LOGONS: UInt = 0x200000u

const val ASC_RET_ALLOW_CONTEXT_REPLAY: UInt = 0x400000u

const val ASC_RET_FRAGMENT_ONLY: UInt = 0x800000u

const val ASC_RET_NO_TOKEN: UInt = 0x1000000u

const val ASC_RET_NO_ADDITIONAL_TOKEN: UInt = 0x2000000u

const val ASC_RET_MESSAGES: ULong = 0x100000000uL

const val ASC_RET_REUSE_SESSION_TICKETS: ULong = 0x800000000uL

const val ASC_RET_EXPLICIT_SESSION: ULong = 0x1000000000uL

const val SECPKG_CRED_ATTR_NAMES: UInt = 0x1u

const val SECPKG_CRED_ATTR_SSI_PROVIDER: UInt = 0x2u

const val SECPKG_CRED_ATTR_KDC_PROXY_SETTINGS: UInt = 0x3u

const val SECPKG_CRED_ATTR_KDC_NETWORK_SETTINGS: UInt = 0x3u

const val SECPKG_CRED_ATTR_CERT: UInt = 0x4u

const val SECPKG_CRED_ATTR_PAC_BYPASS: UInt = 0x5u

const val KDC_PROXY_SETTINGS_V1: UInt = 0x1u

const val KDC_NETWORK_SETTINGS_V2: UInt = 0x2u

const val KDC_PROXY_SETTINGS_FLAGS_FORCEPROXY: UInt = 0x1u

const val KDC_NETWORK_SETTINGS_FLAGS_FORCEPROXY: UInt = 0x1u

const val KDC_NETWORK_SETTINGS_FLAGS_CONFIGURE_PROXY: UInt = 0x80000000u

const val KDC_NETWORK_SETTINGS_FLAGS_CONFIGURE_DISCOVERY: UInt = 0x40000000u

const val KDC_NETWORK_DISCOVERY_FLAGS_DS13_REQUIRED: UInt = 0x80000000u

const val SECPKG_ATTR_PROTO_INFO: UInt = 0x7u

const val SECPKG_ATTR_USER_FLAGS: UInt = 0xbu

const val SECPKG_ATTR_USE_VALIDATED: UInt = 0xfu

const val SECPKG_ATTR_CREDENTIAL_NAME: UInt = 0x10u

const val SECPKG_ATTR_TARGET: UInt = 0x13u

const val SECPKG_ATTR_AUTHENTICATION_ID: UInt = 0x14u

const val SECPKG_ATTR_LOGOFF_TIME: UInt = 0x15u

const val SECPKG_ATTR_NEGO_KEYS: UInt = 0x16u

const val SECPKG_ATTR_PROMPTING_NEEDED: UInt = 0x18u

const val SECPKG_ATTR_NEGO_PKG_INFO: UInt = 0x1fu

const val SECPKG_ATTR_NEGO_STATUS: UInt = 0x20u

const val SECPKG_ATTR_CONTEXT_DELETED: UInt = 0x21u

const val SECPKG_ATTR_APPLICATION_PROTOCOL: UInt = 0x23u

const val SECPKG_ATTR_NEGOTIATED_TLS_EXTENSIONS: UInt = 0x24u

const val SECPKG_ATTR_IS_LOOPBACK: UInt = 0x25u

const val SECPKG_ATTR_NEGO_INFO_FLAG_NO_KERBEROS: UInt = 0x1u

const val SECPKG_ATTR_NEGO_INFO_FLAG_NO_NTLM: UInt = 0x2u

const val SECPKG_NEGOTIATION_COMPLETE: UInt = 0x0u

const val SECPKG_NEGOTIATION_OPTIMISTIC: UInt = 0x1u

const val SECPKG_NEGOTIATION_IN_PROGRESS: UInt = 0x2u

const val SECPKG_NEGOTIATION_DIRECT: UInt = 0x3u

const val SECPKG_NEGOTIATION_TRY_MULTICRED: UInt = 0x4u

const val MAX_PROTOCOL_ID_SIZE: UInt = 0xffu

const val SECQOP_WRAP_NO_ENCRYPT: UInt = 0x80000001u

const val SECQOP_WRAP_OOB_DATA: UInt = 0x40000000u

const val SECURITY_ENTRYPOINT_ANSIW: String = "InitSecurityInterfaceW"

const val SECURITY_ENTRYPOINT_ANSIA: String = "InitSecurityInterfaceA"

const val SECURITY_ENTRYPOINT16: String = "INITSECURITYINTERFACEA"

const val SECURITY_ENTRYPOINT_ANSI: String = "InitSecurityInterfaceW"

const val SECURITY_ENTRYPOINT: String = "INITSECURITYINTERFACEA"

const val SECURITY_SUPPORT_PROVIDER_INTERFACE_VERSION: UInt = 0x1u

const val SECURITY_SUPPORT_PROVIDER_INTERFACE_VERSION_2: UInt = 0x2u

const val SECURITY_SUPPORT_PROVIDER_INTERFACE_VERSION_3: UInt = 0x3u

const val SECURITY_SUPPORT_PROVIDER_INTERFACE_VERSION_4: UInt = 0x4u

const val SECURITY_SUPPORT_PROVIDER_INTERFACE_VERSION_5: UInt = 0x5u

const val SASL_OPTION_SEND_SIZE: UInt = 0x1u

const val SASL_OPTION_RECV_SIZE: UInt = 0x2u

const val SASL_OPTION_AUTHZ_STRING: UInt = 0x3u

const val SASL_OPTION_AUTHZ_PROCESSING: UInt = 0x4u

const val SEC_WINNT_AUTH_IDENTITY_VERSION_2: UInt = 0x201u

const val SEC_WINNT_AUTH_IDENTITY_VERSION: UInt = 0x200u

const val SEC_WINNT_AUTH_IDENTITY_FLAGS_PROCESS_ENCRYPTED: UInt = 0x10u

const val SEC_WINNT_AUTH_IDENTITY_FLAGS_SYSTEM_PROTECTED: UInt = 0x20u

const val SEC_WINNT_AUTH_IDENTITY_FLAGS_USER_PROTECTED: UInt = 0x40u

const val SEC_WINNT_AUTH_IDENTITY_FLAGS_SYSTEM_ENCRYPTED: UInt = 0x80u

const val SEC_WINNT_AUTH_IDENTITY_FLAGS_RESERVED: UInt = 0x10000u

const val SEC_WINNT_AUTH_IDENTITY_FLAGS_NULL_USER: UInt = 0x20000u

const val SEC_WINNT_AUTH_IDENTITY_FLAGS_NULL_DOMAIN: UInt = 0x40000u

const val SEC_WINNT_AUTH_IDENTITY_FLAGS_ID_PROVIDER: UInt = 0x80000u

const val SEC_WINNT_AUTH_IDENTITY_FLAGS_SSPIPFC_USE_MASK: UInt = 0xff000000u

const val SEC_WINNT_AUTH_IDENTITY_FLAGS_SSPIPFC_CREDPROV_DO_NOT_SAVE: UInt = 0x80000000u

const val SEC_WINNT_AUTH_IDENTITY_FLAGS_SSPIPFC_SAVE_CRED_BY_CALLER: UInt = 0x80000000u

const val SEC_WINNT_AUTH_IDENTITY_FLAGS_SSPIPFC_SAVE_CRED_CHECKED: UInt = 0x40000000u

const val SEC_WINNT_AUTH_IDENTITY_FLAGS_SSPIPFC_NO_CHECKBOX: UInt = 0x20000000u

const val SEC_WINNT_AUTH_IDENTITY_FLAGS_SSPIPFC_CREDPROV_DO_NOT_LOAD: UInt = 0x10000000u

const val SSPIPFC_CREDPROV_DO_NOT_SAVE: UInt = 0x1u

const val SSPIPFC_SAVE_CRED_BY_CALLER: UInt = 0x1u

const val SSPIPFC_NO_CHECKBOX: UInt = 0x2u

const val SSPIPFC_CREDPROV_DO_NOT_LOAD: UInt = 0x4u

const val SSPIPFC_USE_CREDUIBROKER: UInt = 0x8u

const val NGC_DATA_FLAG_KERB_CERTIFICATE_LOGON_FLAG_CHECK_DUPLICATES: UInt = 0x1u

const val NGC_DATA_FLAG_KERB_CERTIFICATE_LOGON_FLAG_USE_CERTIFICATE_INFO: UInt = 0x2u

const val NGC_DATA_FLAG_IS_SMARTCARD_DATA: UInt = 0x4u

const val NGC_DATA_FLAG_IS_CLOUD_TRUST_CRED: UInt = 0x8u

const val SEC_WINNT_AUTH_IDENTITY_ENCRYPT_SAME_LOGON: UInt = 0x1u

const val SEC_WINNT_AUTH_IDENTITY_ENCRYPT_SAME_PROCESS: UInt = 0x2u

const val SEC_WINNT_AUTH_IDENTITY_ENCRYPT_FOR_SYSTEM: UInt = 0x4u

const val SEC_WINNT_AUTH_IDENTITY_MARSHALLED: UInt = 0x4u

const val SEC_WINNT_AUTH_IDENTITY_ONLY: UInt = 0x8u

const val SECPKG_OPTIONS_PERMANENT: UInt = 0x1u

const val LOOKUP_VIEW_LOCAL_INFORMATION: UInt = 0x1u

const val LOOKUP_TRANSLATE_NAMES: UInt = 0x800u

const val SECPKG_ATTR_ISSUER_LIST: UInt = 0x50u

const val SECPKG_ATTR_REMOTE_CRED: UInt = 0x51u

const val SECPKG_ATTR_SUPPORTED_ALGS: UInt = 0x56u

const val SECPKG_ATTR_CIPHER_STRENGTHS: UInt = 0x57u

const val SECPKG_ATTR_SUPPORTED_PROTOCOLS: UInt = 0x58u

const val SECPKG_ATTR_MAPPED_CRED_ATTR: UInt = 0x5cu

const val SECPKG_ATTR_REMOTE_CERTIFICATES: UInt = 0x5fu

const val SECPKG_ATTR_CLIENT_CERT_POLICY: UInt = 0x60u

const val SECPKG_ATTR_CC_POLICY_RESULT: UInt = 0x61u

const val SECPKG_ATTR_USE_NCRYPT: UInt = 0x62u

const val SECPKG_ATTR_LOCAL_CERT_INFO: UInt = 0x63u

const val SECPKG_ATTR_CIPHER_INFO: UInt = 0x64u

const val SECPKG_ATTR_REMOTE_CERT_CHAIN: UInt = 0x67u

const val SECPKG_ATTR_UI_INFO: UInt = 0x68u

const val SECPKG_ATTR_KEYING_MATERIAL: UInt = 0x6bu

const val SECPKG_ATTR_SRTP_PARAMETERS: UInt = 0x6cu

const val SECPKG_ATTR_TOKEN_BINDING: UInt = 0x6du

const val SECPKG_ATTR_CONNECTION_INFO_EX: UInt = 0x6eu

const val SECPKG_ATTR_KEYING_MATERIAL_TOKEN_BINDING: UInt = 0x6fu

const val SECPKG_ATTR_KEYING_MATERIAL_INPROC: UInt = 0x70u

const val SECPKG_ATTR_CERT_CHECK_RESULT: UInt = 0x71u

const val SECPKG_ATTR_CERT_CHECK_RESULT_INPROC: UInt = 0x72u

const val SECPKG_ATTR_SESSION_TICKET_KEYS: UInt = 0x73u

const val SECPKG_ATTR_SERIALIZED_REMOTE_CERT_CONTEXT_INPROC: UInt = 0x74u

const val SECPKG_ATTR_SERIALIZED_REMOTE_CERT_CONTEXT: UInt = 0x75u

const val SESSION_TICKET_INFO_V0: UInt = 0x0u

const val SESSION_TICKET_INFO_VERSION: UInt = 0x0u

const val LSA_MODE_PASSWORD_PROTECTED: Int = 1

const val LSA_MODE_INDIVIDUAL_ACCOUNTS: Int = 2

const val LSA_MODE_MANDATORY_ACCESS: Int = 4

const val LSA_MODE_LOG_FULL: Int = 8

const val LSA_MAXIMUM_SID_COUNT: Int = 256

const val LSA_MAXIMUM_ENUMERATION_LENGTH: UInt = 0x7d00u

const val LSA_CALL_LICENSE_SERVER: UInt = 0x80000000u

const val SE_ADT_OBJECT_ONLY: UInt = 0x1u

const val SE_MAX_AUDIT_PARAMETERS: UInt = 0x20u

const val SE_MAX_GENERIC_AUDIT_PARAMETERS: UInt = 0x1cu

const val SE_ADT_PARAMETERS_SELF_RELATIVE: UInt = 0x1u

const val SE_ADT_PARAMETERS_SEND_TO_LSA: UInt = 0x2u

const val SE_ADT_PARAMETER_EXTENSIBLE_AUDIT: UInt = 0x4u

const val SE_ADT_PARAMETER_GENERIC_AUDIT: UInt = 0x8u

const val SE_ADT_PARAMETER_WRITE_SYNCHRONOUS: UInt = 0x10u

const val LSA_ADT_SECURITY_SOURCE_NAME: String = "Microsoft-Windows-Security-Auditing"

const val LSA_ADT_LEGACY_SECURITY_SOURCE_NAME: String = "Security"

const val SE_ADT_POLICY_AUDIT_EVENT_TYPE_EX_BEGIN: UInt = 0x64u

const val POLICY_AUDIT_EVENT_UNCHANGED: Int = 0

const val POLICY_AUDIT_EVENT_SUCCESS: Int = 1

const val POLICY_AUDIT_EVENT_FAILURE: Int = 2

const val POLICY_AUDIT_EVENT_NONE: Int = 4

const val LSA_AP_NAME_INITIALIZE_PACKAGE: String = "LsaApInitializePackage\u0000"

const val LSA_AP_NAME_LOGON_USER: String = "LsaApLogonUser\u0000"

const val LSA_AP_NAME_LOGON_USER_EX: String = "LsaApLogonUserEx\u0000"

const val LSA_AP_NAME_CALL_PACKAGE: String = "LsaApCallPackage\u0000"

const val LSA_AP_NAME_LOGON_TERMINATED: String = "LsaApLogonTerminated\u0000"

const val LSA_AP_NAME_CALL_PACKAGE_UNTRUSTED: String = "LsaApCallPackageUntrusted\u0000"

const val LSA_AP_NAME_CALL_PACKAGE_PASSTHROUGH: String = "LsaApCallPackagePassthrough\u0000"

const val POLICY_VIEW_LOCAL_INFORMATION: Int = 1

const val POLICY_VIEW_AUDIT_INFORMATION: Int = 2

const val POLICY_GET_PRIVATE_INFORMATION: Int = 4

const val POLICY_TRUST_ADMIN: Int = 8

const val POLICY_CREATE_ACCOUNT: Int = 16

const val POLICY_CREATE_SECRET: Int = 32

const val POLICY_CREATE_PRIVILEGE: Int = 64

const val POLICY_SET_DEFAULT_QUOTA_LIMITS: Int = 128

const val POLICY_SET_AUDIT_REQUIREMENTS: Int = 256

const val POLICY_AUDIT_LOG_ADMIN: Int = 512

const val POLICY_SERVER_ADMIN: Int = 1024

const val POLICY_LOOKUP_NAMES: Int = 2048

const val POLICY_NOTIFICATION: Int = 4096

const val POLICY_MODE_COUNT: UInt = 0xbu

const val LSA_LOOKUP_ISOLATED_AS_LOCAL: UInt = 0x80000000u

const val LSA_LOOKUP_PREFER_EXTERNAL_SID: UInt = 0x40000000u

const val LSA_LOOKUP_DISALLOW_CONNECTED_ACCOUNT_INTERNET_SID: UInt = 0x80000000u

const val LSA_LOOKUP_PREFER_INTERNET_NAMES: UInt = 0x40000000u

const val PER_USER_POLICY_UNCHANGED: UInt = 0x0u

const val PER_USER_AUDIT_SUCCESS_INCLUDE: UInt = 0x1u

const val PER_USER_AUDIT_SUCCESS_EXCLUDE: UInt = 0x2u

const val PER_USER_AUDIT_FAILURE_INCLUDE: UInt = 0x4u

const val PER_USER_AUDIT_FAILURE_EXCLUDE: UInt = 0x8u

const val PER_USER_AUDIT_NONE: UInt = 0x10u

const val POLICY_QOS_SCHANNEL_REQUIRED: UInt = 0x1u

const val POLICY_QOS_OUTBOUND_INTEGRITY: UInt = 0x2u

const val POLICY_QOS_OUTBOUND_CONFIDENTIALITY: UInt = 0x4u

const val POLICY_QOS_INBOUND_INTEGRITY: UInt = 0x8u

const val POLICY_QOS_INBOUND_CONFIDENTIALITY: UInt = 0x10u

const val POLICY_QOS_ALLOW_LOCAL_ROOT_CERT_STORE: UInt = 0x20u

const val POLICY_QOS_RAS_SERVER_ALLOWED: UInt = 0x40u

const val POLICY_QOS_DHCP_SERVER_ALLOWED: UInt = 0x80u

const val POLICY_KERBEROS_VALIDATE_CLIENT: UInt = 0x80u

const val ACCOUNT_VIEW: Int = 1

const val ACCOUNT_ADJUST_PRIVILEGES: Int = 2

const val ACCOUNT_ADJUST_QUOTAS: Int = 4

const val ACCOUNT_ADJUST_SYSTEM_ACCESS: Int = 8

const val TRUSTED_QUERY_DOMAIN_NAME: Int = 1

const val TRUSTED_QUERY_CONTROLLERS: Int = 2

const val TRUSTED_SET_CONTROLLERS: Int = 4

const val TRUSTED_QUERY_POSIX: Int = 8

const val TRUSTED_SET_POSIX: Int = 16

const val TRUSTED_SET_AUTH: Int = 32

const val TRUSTED_QUERY_AUTH: Int = 64

const val LSAD_AES_CRYPT_SHA512_HASH_SIZE: UInt = 0x40u

const val LSAD_AES_KEY_SIZE: UInt = 0x10u

const val LSAD_AES_SALT_SIZE: UInt = 0x10u

const val LSAD_AES_BLOCK_SIZE: UInt = 0x10u

const val TRUST_TYPE_AAD: UInt = 0x5u

const val TRUST_ATTRIBUTE_TREE_PARENT: UInt = 0x400000u

const val TRUST_ATTRIBUTE_TREE_ROOT: UInt = 0x800000u

const val TRUST_ATTRIBUTES_VALID: UInt = 0xff02ffffu

const val TRUST_ATTRIBUTE_QUARANTINED_DOMAIN: UInt = 0x4u

const val TRUST_ATTRIBUTE_TRUST_USES_RC4_ENCRYPTION: UInt = 0x80u

const val TRUST_ATTRIBUTE_TRUST_USES_AES_KEYS: UInt = 0x100u

const val TRUST_ATTRIBUTE_CROSS_ORGANIZATION_NO_TGT_DELEGATION: UInt = 0x200u

const val TRUST_ATTRIBUTE_PIM_TRUST: UInt = 0x400u

const val TRUST_ATTRIBUTE_CROSS_ORGANIZATION_ENABLE_TGT_DELEGATION: UInt = 0x800u

const val TRUST_ATTRIBUTE_DISABLE_AUTH_TARGET_VALIDATION: UInt = 0x1000u

const val TRUST_ATTRIBUTES_USER: UInt = 0xff000000u

const val LSA_FOREST_TRUST_RECORD_TYPE_UNRECOGNIZED: UInt = 0x80000000u

const val LSA_FTRECORD_DISABLED_REASONS: Int = 65535

const val LSA_TLN_DISABLED_NEW: Int = 1

const val LSA_TLN_DISABLED_ADMIN: Int = 2

const val LSA_TLN_DISABLED_CONFLICT: Int = 4

const val LSA_SID_DISABLED_ADMIN: Int = 1

const val LSA_SID_DISABLED_CONFLICT: Int = 2

const val LSA_NB_DISABLED_ADMIN: Int = 4

const val LSA_NB_DISABLED_CONFLICT: Int = 8

const val LSA_SCANNER_INFO_DISABLE_AUTH_TARGET_VALIDATION: Int = 1

const val LSA_SCANNER_INFO_ADMIN_ALL_FLAGS: Int = 1

const val MAX_RECORDS_IN_FOREST_TRUST_INFO: UInt = 0xfa0u

const val SECRET_SET_VALUE: Int = 1

const val SECRET_QUERY_VALUE: Int = 2

const val LSA_GLOBAL_SECRET_PREFIX: String = "G\$"

const val LSA_GLOBAL_SECRET_PREFIX_LENGTH: UInt = 0x2u

const val LSA_LOCAL_SECRET_PREFIX: String = "L\$"

const val LSA_LOCAL_SECRET_PREFIX_LENGTH: UInt = 0x2u

const val LSA_MACHINE_SECRET_PREFIX: String = "M\$"

const val LSA_SECRET_MAXIMUM_COUNT: Int = 4096

const val LSA_SECRET_MAXIMUM_LENGTH: Int = 512

const val MAXIMUM_CAPES_PER_CAP: UInt = 0x7fu

const val CENTRAL_ACCESS_POLICY_OWNER_RIGHTS_PRESENT_FLAG: UInt = 0x1u

const val CENTRAL_ACCESS_POLICY_STAGED_OWNER_RIGHTS_PRESENT_FLAG: UInt = 0x100u

const val CENTRAL_ACCESS_POLICY_STAGED_FLAG: UInt = 0x10000u

const val LSASETCAPS_RELOAD_FLAG: UInt = 0x1u

const val LSASETCAPS_VALID_FLAG_MASK: UInt = 0x1u

const val SE_INTERACTIVE_LOGON_NAME: String = "SeInteractiveLogonRight"

const val SE_NETWORK_LOGON_NAME: String = "SeNetworkLogonRight"

const val SE_BATCH_LOGON_NAME: String = "SeBatchLogonRight"

const val SE_SERVICE_LOGON_NAME: String = "SeServiceLogonRight"

const val SE_DENY_INTERACTIVE_LOGON_NAME: String = "SeDenyInteractiveLogonRight"

const val SE_DENY_NETWORK_LOGON_NAME: String = "SeDenyNetworkLogonRight"

const val SE_DENY_BATCH_LOGON_NAME: String = "SeDenyBatchLogonRight"

const val SE_DENY_SERVICE_LOGON_NAME: String = "SeDenyServiceLogonRight"

const val SE_REMOTE_INTERACTIVE_LOGON_NAME: String = "SeRemoteInteractiveLogonRight"

const val SE_DENY_REMOTE_INTERACTIVE_LOGON_NAME: String = "SeDenyRemoteInteractiveLogonRight"

const val NEGOTIATE_MAX_PREFIX: UInt = 0x20u

const val NEGOTIATE_ALLOW_NTLM: UInt = 0x10000000u

const val NEGOTIATE_NEG_NTLM: UInt = 0x20000000u

const val MAX_USER_RECORDS: UInt = 0x3e8u

const val versionbyte: UInt = 0x1u

const val versionbyte_length: UInt = 0x1u

const val LSAD_AES_256_ALG: String = "AEAD-AES-256-CBC-HMAC-SHA512"

const val LSAD_AES256_ENC_KEY_STRING: String = "Microsoft LSAD encryption key AEAD-AES-256-CBC-HMAC-SHA512 16"

const val LSAD_AES256_MAC_KEY_STRING: String = "Microsoft LSAD MAC key AEAD-AES-256-CBC-HMAC-SHA512 16"

val Audit_System_SecurityStateChange: CValue<GUID> get() = guidOf(0xcce9210u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_System_SecuritySubsystemExtension: CValue<GUID> get() = guidOf(0xcce9211u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_System_Integrity: CValue<GUID> get() = guidOf(0xcce9212u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_System_IPSecDriverEvents: CValue<GUID> get() = guidOf(0xcce9213u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_System_Others: CValue<GUID> get() = guidOf(0xcce9214u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_Logon_Logon: CValue<GUID> get() = guidOf(0xcce9215u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_Logon_Logoff: CValue<GUID> get() = guidOf(0xcce9216u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_Logon_AccountLockout: CValue<GUID> get() = guidOf(0xcce9217u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_Logon_IPSecMainMode: CValue<GUID> get() = guidOf(0xcce9218u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_Logon_IPSecQuickMode: CValue<GUID> get() = guidOf(0xcce9219u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_Logon_IPSecUserMode: CValue<GUID> get() = guidOf(0xcce921au, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_Logon_SpecialLogon: CValue<GUID> get() = guidOf(0xcce921bu, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_Logon_Others: CValue<GUID> get() = guidOf(0xcce921cu, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_ObjectAccess_FileSystem: CValue<GUID> get() = guidOf(0xcce921du, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_ObjectAccess_Registry: CValue<GUID> get() = guidOf(0xcce921eu, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_ObjectAccess_Kernel: CValue<GUID> get() = guidOf(0xcce921fu, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_ObjectAccess_Sam: CValue<GUID> get() = guidOf(0xcce9220u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_ObjectAccess_CertificationServices: CValue<GUID> get() = guidOf(0xcce9221u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_ObjectAccess_ApplicationGenerated: CValue<GUID> get() = guidOf(0xcce9222u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_ObjectAccess_Handle: CValue<GUID> get() = guidOf(0xcce9223u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_ObjectAccess_Share: CValue<GUID> get() = guidOf(0xcce9224u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_ObjectAccess_FirewallPacketDrops: CValue<GUID> get() = guidOf(0xcce9225u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_ObjectAccess_FirewallConnection: CValue<GUID> get() = guidOf(0xcce9226u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_ObjectAccess_Other: CValue<GUID> get() = guidOf(0xcce9227u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_PrivilegeUse_Sensitive: CValue<GUID> get() = guidOf(0xcce9228u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_PrivilegeUse_NonSensitive: CValue<GUID> get() = guidOf(0xcce9229u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_PrivilegeUse_Others: CValue<GUID> get() = guidOf(0xcce922au, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_DetailedTracking_ProcessCreation: CValue<GUID> get() = guidOf(0xcce922bu, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_DetailedTracking_ProcessTermination: CValue<GUID> get() = guidOf(0xcce922cu, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_DetailedTracking_DpapiActivity: CValue<GUID> get() = guidOf(0xcce922du, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_DetailedTracking_RpcCall: CValue<GUID> get() = guidOf(0xcce922eu, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_PolicyChange_AuditPolicy: CValue<GUID> get() = guidOf(0xcce922fu, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_PolicyChange_AuthenticationPolicy: CValue<GUID> get() = guidOf(0xcce9230u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_PolicyChange_AuthorizationPolicy: CValue<GUID> get() = guidOf(0xcce9231u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_PolicyChange_MpsscvRulePolicy: CValue<GUID> get() = guidOf(0xcce9232u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_PolicyChange_WfpIPSecPolicy: CValue<GUID> get() = guidOf(0xcce9233u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_PolicyChange_Others: CValue<GUID> get() = guidOf(0xcce9234u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_AccountManagement_UserAccount: CValue<GUID> get() = guidOf(0xcce9235u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_AccountManagement_ComputerAccount: CValue<GUID> get() = guidOf(0xcce9236u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_AccountManagement_SecurityGroup: CValue<GUID> get() = guidOf(0xcce9237u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_AccountManagement_DistributionGroup: CValue<GUID> get() = guidOf(0xcce9238u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_AccountManagement_ApplicationGroup: CValue<GUID> get() = guidOf(0xcce9239u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_AccountManagement_Others: CValue<GUID> get() = guidOf(0xcce923au, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_DSAccess_DSAccess: CValue<GUID> get() = guidOf(0xcce923bu, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_DsAccess_AdAuditChanges: CValue<GUID> get() = guidOf(0xcce923cu, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_Ds_Replication: CValue<GUID> get() = guidOf(0xcce923du, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_Ds_DetailedReplication: CValue<GUID> get() = guidOf(0xcce923eu, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_AccountLogon_CredentialValidation: CValue<GUID> get() = guidOf(0xcce923fu, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_AccountLogon_Kerberos: CValue<GUID> get() = guidOf(0xcce9240u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_AccountLogon_Others: CValue<GUID> get() = guidOf(0xcce9241u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_AccountLogon_KerbCredentialValidation: CValue<GUID> get() = guidOf(0xcce9242u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_Logon_NPS: CValue<GUID> get() = guidOf(0xcce9243u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_ObjectAccess_DetailedFileShare: CValue<GUID> get() = guidOf(0xcce9244u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_ObjectAccess_RemovableStorage: CValue<GUID> get() = guidOf(0xcce9245u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_ObjectAccess_CbacStaging: CValue<GUID> get() = guidOf(0xcce9246u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_Logon_Claims: CValue<GUID> get() = guidOf(0xcce9247u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_DetailedTracking_PnpActivity: CValue<GUID> get() = guidOf(0xcce9248u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_Logon_Groups: CValue<GUID> get() = guidOf(0xcce9249u, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_DetailedTracking_TokenRightAdjusted: CValue<GUID> get() = guidOf(0xcce924au, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_Logon_AccessRights: CValue<GUID> get() = guidOf(0xcce924bu, 0x69aeu, 0x11d9u, 0xbed3505054503030uL)

val Audit_System: CValue<GUID> get() = guidOf(0x69979848u, 0x797au, 0x11d9u, 0xbed3505054503030uL)

val Audit_Logon: CValue<GUID> get() = guidOf(0x69979849u, 0x797au, 0x11d9u, 0xbed3505054503030uL)

val Audit_ObjectAccess: CValue<GUID> get() = guidOf(0x6997984au, 0x797au, 0x11d9u, 0xbed3505054503030uL)

val Audit_PrivilegeUse: CValue<GUID> get() = guidOf(0x6997984bu, 0x797au, 0x11d9u, 0xbed3505054503030uL)

val Audit_DetailedTracking: CValue<GUID> get() = guidOf(0x6997984cu, 0x797au, 0x11d9u, 0xbed3505054503030uL)

val Audit_PolicyChange: CValue<GUID> get() = guidOf(0x6997984du, 0x797au, 0x11d9u, 0xbed3505054503030uL)

val Audit_AccountManagement: CValue<GUID> get() = guidOf(0x6997984eu, 0x797au, 0x11d9u, 0xbed3505054503030uL)

val Audit_DirectoryServiceAccess: CValue<GUID> get() = guidOf(0x6997984fu, 0x797au, 0x11d9u, 0xbed3505054503030uL)

val Audit_AccountLogon: CValue<GUID> get() = guidOf(0x69979850u, 0x797au, 0x11d9u, 0xbed3505054503030uL)

const val DOMAIN_NO_LM_OWF_CHANGE: Int = 64

const val SAM_PASSWORD_CHANGE_NOTIFY_ROUTINE: String = "PasswordChangeNotify"

const val SAM_INIT_NOTIFICATION_ROUTINE: String = "InitializeChangeNotify"

const val SAM_PASSWORD_FILTER_ROUTINE: String = "PasswordFilter"

const val MSV1_0_PACKAGE_NAME: String = "MICROSOFT_AUTHENTICATION_PACKAGE_V1_0"

const val MSV1_0_PACKAGE_NAMEW: String = "MICROSOFT_AUTHENTICATION_PACKAGE_V1_0"

const val MSV1_0_SUBAUTHENTICATION_KEY: String = "SYSTEM\\CurrentControlSet\\Control\\Lsa\\MSV1_0"

const val MSV1_0_SUBAUTHENTICATION_VALUE: String = "Auth"

const val MSV1_0_CHALLENGE_LENGTH: UInt = 0x8u

const val MSV1_0_USER_SESSION_KEY_LENGTH: UInt = 0x10u

const val MSV1_0_LANMAN_SESSION_KEY_LENGTH: UInt = 0x8u

const val MSV1_0_USE_CLIENT_CHALLENGE: UInt = 0x80u

const val MSV1_0_DISABLE_PERSONAL_FALLBACK: UInt = 0x1000u

const val MSV1_0_ALLOW_FORCE_GUEST: UInt = 0x2000u

const val MSV1_0_CLEARTEXT_PASSWORD_SUPPLIED: UInt = 0x4000u

const val MSV1_0_USE_DOMAIN_FOR_ROUTING_ONLY: UInt = 0x8000u

const val MSV1_0_SUBAUTHENTICATION_DLL_EX: UInt = 0x100000u

const val MSV1_0_ALLOW_MSVCHAPV2: UInt = 0x10000u

const val MSV1_0_S4U2SELF: UInt = 0x20000u

const val MSV1_0_CHECK_LOGONHOURS_FOR_S4U: UInt = 0x40000u

const val MSV1_0_INTERNET_DOMAIN: UInt = 0x80000u

const val MSV1_0_SUBAUTHENTICATION_DLL: UInt = 0xff000000u

const val MSV1_0_SUBAUTHENTICATION_DLL_SHIFT: UInt = 0x18u

const val MSV1_0_MNS_LOGON: UInt = 0x1000000u

const val MSV1_0_SUBAUTHENTICATION_DLL_RAS: UInt = 0x2u

const val MSV1_0_SUBAUTHENTICATION_DLL_IIS: UInt = 0x84u

const val MSV1_0_S4U_LOGON_FLAG_CHECK_LOGONHOURS: UInt = 0x2u

const val LOGON_NTLMV2_ENABLED: UInt = 0x100u

const val LOGON_NT_V2: UInt = 0x800u

const val LOGON_LM_V2: UInt = 0x1000u

const val LOGON_NTLM_V2: UInt = 0x2000u

const val LOGON_OPTIMIZED: UInt = 0x4000u

const val LOGON_WINLOGON: UInt = 0x8000u

const val LOGON_PKINIT: UInt = 0x10000u

const val LOGON_NO_OPTIMIZED: UInt = 0x20000u

const val LOGON_NO_ELEVATION: UInt = 0x40000u

const val LOGON_MANAGED_SERVICE: UInt = 0x80000u

const val MSV1_0_SUBAUTHENTICATION_FLAGS: UInt = 0xff000000u

const val LOGON_GRACE_LOGON: UInt = 0x1000000u

const val MSV1_0_OWF_PASSWORD_LENGTH: UInt = 0x10u

const val MSV1_0_SHA_PASSWORD_LENGTH: UInt = 0x14u

const val MSV1_0_CREDENTIAL_KEY_LENGTH: UInt = 0x14u

const val MSV1_0_CRED_REMOVED: UInt = 0x4u

const val MSV1_0_CRED_CREDKEY_PRESENT: UInt = 0x8u

const val MSV1_0_CRED_SHA_PRESENT: UInt = 0x10u

const val MSV1_0_CRED_VERSION_V2: UInt = 0x2u

const val MSV1_0_CRED_VERSION_V3: UInt = 0x4u

const val MSV1_0_CRED_VERSION_IUM: UInt = 0xffff0001u

const val MSV1_0_CRED_VERSION_REMOTE: UInt = 0xffff0002u

const val MSV1_0_CRED_VERSION_ARSO: UInt = 0xffff0003u

const val MSV1_0_CRED_VERSION_RESERVED_1: UInt = 0xfffffffeu

const val MSV1_0_CRED_VERSION_INVALID: UInt = 0xffffffffu

const val MSV1_0_NTLM3_RESPONSE_LENGTH: UInt = 0x10u

const val MSV1_0_NTLM3_OWF_LENGTH: UInt = 0x10u

const val MSV1_0_MAX_NTLM3_LIFE: UInt = 0x708u

const val MSV1_0_MAX_AVL_SIZE: UInt = 0xfa00u

const val MSV1_0_AV_FLAG_FORCE_GUEST: UInt = 0x1u

const val MSV1_0_AV_FLAG_MIC_HANDSHAKE_MESSAGES: UInt = 0x2u

const val MSV1_0_AV_FLAG_UNVERIFIED_TARGET: UInt = 0x4u

const val RTL_ENCRYPT_MEMORY_SIZE: UInt = 0x8u

const val RTL_ENCRYPT_OPTION_CROSS_PROCESS: UInt = 0x1u

const val RTL_ENCRYPT_OPTION_SAME_LOGON: UInt = 0x2u

const val RTL_ENCRYPT_OPTION_FOR_SYSTEM: UInt = 0x4u

const val KERBEROS_VERSION: UInt = 0x5u

const val KERBEROS_REVISION: UInt = 0x6u

const val KERB_ETYPE_AES128_CTS_HMAC_SHA1_96: UInt = 0x11u

const val KERB_ETYPE_AES256_CTS_HMAC_SHA1_96: UInt = 0x12u

const val KERB_ETYPE_AES128_CTS_HMAC_SHA256: UInt = 0x13u

const val KERB_ETYPE_AES256_CTS_HMAC_SHA384: UInt = 0x14u

const val KERB_ETYPE_RC4_PLAIN2: Int = -129

const val KERB_ETYPE_RC4_LM: Int = -130

const val KERB_ETYPE_RC4_SHA: Int = -131

const val KERB_ETYPE_DES_PLAIN: Int = -132

const val KERB_ETYPE_RC4_HMAC_OLD: Int = -133

const val KERB_ETYPE_RC4_PLAIN_OLD: Int = -134

const val KERB_ETYPE_RC4_HMAC_OLD_EXP: Int = -135

const val KERB_ETYPE_RC4_PLAIN_OLD_EXP: Int = -136

const val KERB_ETYPE_RC4_PLAIN: Int = -140

const val KERB_ETYPE_RC4_PLAIN_EXP: Int = -141

const val KERB_ETYPE_AES128_CTS_HMAC_SHA1_96_PLAIN: Int = -148

const val KERB_ETYPE_AES256_CTS_HMAC_SHA1_96_PLAIN: Int = -149

const val KERB_ETYPE_DSA_SHA1_CMS: UInt = 0x9u

const val KERB_ETYPE_RSA_MD5_CMS: UInt = 0xau

const val KERB_ETYPE_RSA_SHA1_CMS: UInt = 0xbu

const val KERB_ETYPE_RC2_CBC_ENV: UInt = 0xcu

const val KERB_ETYPE_RSA_ENV: UInt = 0xdu

const val KERB_ETYPE_RSA_ES_OEAP_ENV: UInt = 0xeu

const val KERB_ETYPE_DES_EDE3_CBC_ENV: UInt = 0xfu

const val KERB_ETYPE_DSA_SIGN: UInt = 0x8u

const val KERB_ETYPE_RSA_PRIV: UInt = 0x9u

const val KERB_ETYPE_RSA_PUB: UInt = 0xau

const val KERB_ETYPE_RSA_PUB_MD5: UInt = 0xbu

const val KERB_ETYPE_RSA_PUB_SHA1: UInt = 0xcu

const val KERB_ETYPE_PKCS7_PUB: UInt = 0xdu

const val KERB_ETYPE_DES3_CBC_MD5: UInt = 0x5u

const val KERB_ETYPE_DES3_CBC_SHA1: UInt = 0x7u

const val KERB_ETYPE_DES3_CBC_SHA1_KD: UInt = 0x10u

const val KERB_ETYPE_DES_CBC_MD5_NT: UInt = 0x14u

const val KERB_ETYPE_RC4_HMAC_NT_EXP: UInt = 0x18u

const val KERB_CHECKSUM_NONE: UInt = 0x0u

const val KERB_CHECKSUM_CRC32: UInt = 0x1u

const val KERB_CHECKSUM_MD4: UInt = 0x2u

const val KERB_CHECKSUM_KRB_DES_MAC: UInt = 0x4u

const val KERB_CHECKSUM_KRB_DES_MAC_K: UInt = 0x5u

const val KERB_CHECKSUM_MD5: UInt = 0x7u

const val KERB_CHECKSUM_MD5_DES: UInt = 0x8u

const val KERB_CHECKSUM_SHA1_NEW: UInt = 0xeu

const val KERB_CHECKSUM_HMAC_SHA1_96_AES128: UInt = 0xfu

const val KERB_CHECKSUM_HMAC_SHA1_96_AES256: UInt = 0x10u

const val KERB_CHECKSUM_LM: Int = -130

const val KERB_CHECKSUM_SHA1: Int = -131

const val KERB_CHECKSUM_REAL_CRC32: Int = -132

const val KERB_CHECKSUM_DES_MAC: Int = -133

const val KERB_CHECKSUM_DES_MAC_MD5: Int = -134

const val KERB_CHECKSUM_MD25: Int = -135

const val KERB_CHECKSUM_RC4_MD5: Int = -136

const val KERB_CHECKSUM_MD5_HMAC: Int = -137

const val KERB_CHECKSUM_HMAC_MD5: Int = -138

const val KERB_CHECKSUM_SHA256: Int = -139

const val KERB_CHECKSUM_SHA384: Int = -140

const val KERB_CHECKSUM_SHA512: Int = -141

const val KERB_CHECKSUM_HMAC_SHA1_96_AES128_Ki: Int = -150

const val KERB_CHECKSUM_HMAC_SHA1_96_AES256_Ki: Int = -151

const val AUTH_REQ_ALLOW_FORWARDABLE: UInt = 0x1u

const val AUTH_REQ_ALLOW_PROXIABLE: UInt = 0x2u

const val AUTH_REQ_ALLOW_POSTDATE: UInt = 0x4u

const val AUTH_REQ_ALLOW_RENEWABLE: UInt = 0x8u

const val AUTH_REQ_ALLOW_NOADDRESS: UInt = 0x10u

const val AUTH_REQ_ALLOW_ENC_TKT_IN_SKEY: UInt = 0x20u

const val AUTH_REQ_ALLOW_VALIDATE: UInt = 0x40u

const val AUTH_REQ_VALIDATE_CLIENT: UInt = 0x80u

const val AUTH_REQ_OK_AS_DELEGATE: UInt = 0x100u

const val AUTH_REQ_PREAUTH_REQUIRED: UInt = 0x200u

const val AUTH_REQ_TRANSITIVE_TRUST: UInt = 0x400u

const val AUTH_REQ_ALLOW_S4U_DELEGATE: UInt = 0x800u

const val KERB_TICKET_FLAGS_name_canonicalize: UInt = 0x10000u

const val KERB_TICKET_FLAGS_cname_in_pa_data: UInt = 0x40000u

const val KERB_TICKET_FLAGS_enc_pa_rep: UInt = 0x10000u

const val KRB_NT_UNKNOWN: UInt = 0x0u

const val KRB_NT_PRINCIPAL: UInt = 0x1u

const val KRB_NT_PRINCIPAL_AND_ID: Int = -131

const val KRB_NT_SRV_INST: UInt = 0x2u

const val KRB_NT_SRV_INST_AND_ID: Int = -132

const val KRB_NT_SRV_HST: UInt = 0x3u

const val KRB_NT_SRV_XHST: UInt = 0x4u

const val KRB_NT_UID: UInt = 0x5u

const val KRB_NT_ENTERPRISE_PRINCIPAL: UInt = 0xau

const val KRB_NT_WELLKNOWN: UInt = 0xbu

const val KRB_NT_ENT_PRINCIPAL_AND_ID: Int = -130

const val KRB_NT_MS_PRINCIPAL: Int = -128

const val KRB_NT_MS_PRINCIPAL_AND_ID: Int = -129

const val KRB_NT_MS_BRANCH_ID: Int = -133

const val KRB_NT_X500_PRINCIPAL: UInt = 0x6u

const val KRB_WELLKNOWN_STRING: String = "WELLKNOWN"

const val KRB_ANONYMOUS_STRING: String = "ANONYMOUS"

const val KERB_WRAP_NO_ENCRYPT: UInt = 0x80000001u

const val KERB_CERTIFICATE_LOGON_FLAG_CHECK_DUPLICATES: UInt = 0x1u

const val KERB_CERTIFICATE_LOGON_FLAG_USE_CERTIFICATE_INFO: UInt = 0x2u

const val KERB_CERTIFICATE_S4U_LOGON_FLAG_CHECK_DUPLICATES: UInt = 0x1u

const val KERB_CERTIFICATE_S4U_LOGON_FLAG_CHECK_LOGONHOURS: UInt = 0x2u

const val KERB_CERTIFICATE_S4U_LOGON_FLAG_FAIL_IF_NT_AUTH_POLICY_REQUIRED: UInt = 0x4u

const val KERB_CERTIFICATE_S4U_LOGON_FLAG_IDENTIFY: UInt = 0x8u

const val KERB_LOGON_FLAG_ALLOW_EXPIRED_TICKET: UInt = 0x1u

const val KERB_LOGON_FLAG_REDIRECTED: UInt = 0x2u

const val KERB_S4U_LOGON_FLAG_CHECK_LOGONHOURS: UInt = 0x2u

const val KERB_S4U_LOGON_FLAG_IDENTIFY: UInt = 0x8u

const val KERB_USE_DEFAULT_TICKET_FLAGS: UInt = 0x0u

const val KERB_RETRIEVE_TICKET_DEFAULT: UInt = 0x0u

const val KERB_RETRIEVE_TICKET_DONT_USE_CACHE: UInt = 0x1u

const val KERB_RETRIEVE_TICKET_USE_CACHE_ONLY: UInt = 0x2u

const val KERB_RETRIEVE_TICKET_USE_CREDHANDLE: UInt = 0x4u

const val KERB_RETRIEVE_TICKET_AS_KERB_CRED: UInt = 0x8u

const val KERB_RETRIEVE_TICKET_WITH_SEC_CRED: UInt = 0x10u

const val KERB_RETRIEVE_TICKET_CACHE_TICKET: UInt = 0x20u

const val KERB_RETRIEVE_TICKET_MAX_LIFETIME: UInt = 0x40u

const val KERB_ETYPE_DEFAULT: UInt = 0x0u

const val KERB_PURGE_ALL_TICKETS: UInt = 0x1u

const val KERB_S4U2PROXY_CACHE_ENTRY_INFO_FLAG_NEGATIVE: UInt = 0x1u

const val KERB_S4U2PROXY_CRED_FLAG_NEGATIVE: UInt = 0x1u

const val KERB_REFRESH_POLICY_KERBEROS: UInt = 0x1u

const val KERB_REFRESH_POLICY_KDC: UInt = 0x2u

const val KERB_CLOUD_KERBEROS_DEBUG_DATA_VERSION: UInt = 0x1u

const val DS_UNKNOWN_ADDRESS_TYPE: UInt = 0x0u

const val KERB_SETPASS_USE_LOGONID: UInt = 0x1u

const val KERB_SETPASS_USE_CREDHANDLE: UInt = 0x2u

const val KERB_DECRYPT_FLAG_DEFAULT_KEY: UInt = 0x1u

const val KERB_REFRESH_SCCRED_RELEASE: UInt = 0x0u

const val KERB_REFRESH_SCCRED_GETTGT: UInt = 0x1u

const val KERB_REQUEST_CRED_LOCAL_ACCOUNT: UInt = 0x8u

const val KERB_TRANSFER_CRED_WITH_TICKETS: UInt = 0x1u

const val KERB_TRANSFER_CRED_CLEANUP_CREDENTIALS: UInt = 0x2u

const val KERB_QUERY_DOMAIN_EXTENDED_POLICIES_RESPONSE_FLAG_DAC_DISABLED: UInt = 0x1u

const val AUDIT_SET_SYSTEM_POLICY: UInt = 0x1u

const val AUDIT_QUERY_SYSTEM_POLICY: UInt = 0x2u

const val AUDIT_SET_USER_POLICY: UInt = 0x4u

const val AUDIT_QUERY_USER_POLICY: UInt = 0x8u

const val AUDIT_ENUMERATE_USERS: UInt = 0x10u

const val AUDIT_SET_MISC_POLICY: UInt = 0x20u

const val AUDIT_QUERY_MISC_POLICY: UInt = 0x40u

const val PKU2U_PACKAGE_NAME_A: String = "pku2u"

const val PKU2U_PACKAGE_NAME: String = "pku2u"

const val PKU2U_PACKAGE_NAME_W: String = "pku2u"

const val SAM_CREDENTIAL_UPDATE_NOTIFY_ROUTINE: String = "CredentialUpdateNotify"

const val SAM_CREDENTIAL_UPDATE_REGISTER_ROUTINE: String = "CredentialUpdateRegister"

const val SAM_CREDENTIAL_UPDATE_FREE_ROUTINE: String = "CredentialUpdateFree"

const val SAM_CREDENTIAL_UPDATE_REGISTER_MAPPED_ENTRYPOINTS_ROUTINE: String = "RegisterMappedEntrypoints"

const val SECPKG_CLIENT_PROCESS_TERMINATED: UInt = 0x1u

const val SECPKG_CLIENT_THREAD_TERMINATED: UInt = 0x2u

const val SECPKG_CALL_KERNEL_MODE: UInt = 0x1u

const val SECPKG_CALL_ANSI: UInt = 0x2u

const val SECPKG_CALL_URGENT: UInt = 0x4u

const val SECPKG_CALL_RECURSIVE: UInt = 0x8u

const val SECPKG_CALL_IN_PROC: UInt = 0x10u

const val SECPKG_CALL_CLEANUP: UInt = 0x20u

const val SECPKG_CALL_WOWCLIENT: UInt = 0x40u

const val SECPKG_CALL_THREAD_TERM: UInt = 0x80u

const val SECPKG_CALL_PROCESS_TERM: UInt = 0x100u

const val SECPKG_CALL_IS_TCB: UInt = 0x200u

const val SECPKG_CALL_NETWORK_ONLY: UInt = 0x400u

const val SECPKG_CALL_WINLOGON: UInt = 0x800u

const val SECPKG_CALL_ASYNC_UPDATE: UInt = 0x1000u

const val SECPKG_CALL_SYSTEM_PROC: UInt = 0x2000u

const val SECPKG_CALL_NEGO: UInt = 0x4000u

const val SECPKG_CALL_NEGO_EXTENDER: UInt = 0x8000u

const val SECPKG_CALL_BUFFER_MARSHAL: UInt = 0x10000u

const val SECPKG_CALL_UNLOCK: UInt = 0x20000u

const val SECPKG_CALL_CLOUDAP_CONNECT: UInt = 0x40000u

const val SECPKG_CALL_AGENT_LOGON: UInt = 0x80000u

const val SECPKG_CALL_WOWX86: UInt = 0x40u

const val SECPKG_CALL_WOWA32: UInt = 0x40000u

const val SECPKG_CREDENTIAL_VERSION: UInt = 0xc9u

const val SECPKG_CREDENTIAL_FLAGS_CALLER_HAS_TCB: UInt = 0x1u

const val SECPKG_CREDENTIAL_FLAGS_CREDMAN_CRED: UInt = 0x2u

const val SECPKG_SURROGATE_LOGON_VERSION_1: UInt = 0x1u

const val SECBUFFER_UNMAPPED: UInt = 0x40000000u

const val SECBUFFER_KERNEL_MAP: UInt = 0x20000000u

const val PRIMARY_CRED_CLEAR_PASSWORD: UInt = 0x1u

const val PRIMARY_CRED_OWF_PASSWORD: UInt = 0x2u

const val PRIMARY_CRED_UPDATE: UInt = 0x4u

const val PRIMARY_CRED_CACHED_LOGON: UInt = 0x8u

const val PRIMARY_CRED_LOGON_NO_TCB: UInt = 0x10u

const val PRIMARY_CRED_LOGON_LUA: UInt = 0x20u

const val PRIMARY_CRED_INTERACTIVE_SMARTCARD_LOGON: UInt = 0x40u

const val PRIMARY_CRED_REFRESH_NEEDED: UInt = 0x80u

const val PRIMARY_CRED_INTERNET_USER: UInt = 0x100u

const val PRIMARY_CRED_AUTH_ID: UInt = 0x200u

const val PRIMARY_CRED_DO_NOT_SPLIT: UInt = 0x400u

const val PRIMARY_CRED_PROTECTED_USER: UInt = 0x800u

const val PRIMARY_CRED_EX: UInt = 0x1000u

const val PRIMARY_CRED_TRANSFER: UInt = 0x2000u

const val PRIMARY_CRED_RESTRICTED_TS: UInt = 0x4000u

const val PRIMARY_CRED_PACKED_CREDS: UInt = 0x8000u

const val PRIMARY_CRED_ENTERPRISE_INTERNET_USER: UInt = 0x10000u

const val PRIMARY_CRED_ENCRYPTED_CREDGUARD_PASSWORD: UInt = 0x20000u

const val PRIMARY_CRED_CACHED_INTERACTIVE_LOGON: UInt = 0x40000u

const val PRIMARY_CRED_INTERACTIVE_NGC_LOGON: UInt = 0x80000u

const val PRIMARY_CRED_INTERACTIVE_FIDO_LOGON: UInt = 0x100000u

const val PRIMARY_CRED_ARSO_LOGON: UInt = 0x200000u

const val PRIMARY_CRED_SUPPLEMENTAL: UInt = 0x400000u

const val PRIMARY_CRED_FOR_PASSWORD_CHANGE: UInt = 0x800000u

const val PRIMARY_CRED_LOCAL_USER: UInt = 0x1000000u

const val PRIMARY_CRED_LOGON_PACKAGE_SHIFT: UInt = 0x18u

const val PRIMARY_CRED_PACKAGE_MASK: UInt = 0xff000000u

const val SECPKG_PRIMARY_CRED_EX_FLAGS_EX_DELEGATION_TOKEN: UInt = 0x1u

const val MAX_CRED_SIZE: UInt = 0x400u

const val SECPKG_STATE_ENCRYPTION_PERMITTED: UInt = 0x1u

const val SECPKG_STATE_STRONG_ENCRYPTION_PERMITTED: UInt = 0x2u

const val SECPKG_STATE_DOMAIN_CONTROLLER: UInt = 0x4u

const val SECPKG_STATE_WORKSTATION: UInt = 0x8u

const val SECPKG_STATE_STANDALONE: UInt = 0x10u

const val SECPKG_STATE_CRED_ISOLATION_ENABLED: UInt = 0x20u

const val SECPKG_STATE_RESERVED_1: UInt = 0x80000000u

const val SECPKG_MAX_OID_LENGTH: UInt = 0x20u

const val SECPKG_MSVAV_FLAGS_VALID: UInt = 0x1u

const val SECPKG_MSVAV_TIMESTAMP_VALID: UInt = 0x2u

const val SECPKG_ATTR_SASL_CONTEXT: UInt = 0x10000u

const val SECPKG_ATTR_THUNK_ALL: UInt = 0x10000u

const val UNDERSTANDS_LONG_NAMES: UInt = 0x1u

const val NO_LONG_NAMES: UInt = 0x2u

const val SECPKG_CALL_PACKAGE_TRANSFER_CRED_REQUEST_FLAG_OPTIMISTIC_LOGON: UInt = 0x1u

const val SECPKG_CALL_PACKAGE_TRANSFER_CRED_REQUEST_FLAG_CLEANUP_CREDENTIALS: UInt = 0x2u

const val SECPKG_CALL_PACKAGE_TRANSFER_CRED_REQUEST_FLAG_TO_SSO_SESSION: UInt = 0x4u

val SECPKG_REDIRECTED_LOGON_GUID_INITIALIZER: CValue<GUID> get() = guidOf(0xc2be5457u, 0x82ebu, 0x483eu, 0xae4e7468ef14d509uL)

const val NOTIFIER_FLAG_NEW_THREAD: UInt = 0x1u

const val NOTIFIER_FLAG_ONE_SHOT: UInt = 0x2u

const val NOTIFIER_FLAG_SECONDS: UInt = 0x80000000u

const val NOTIFIER_TYPE_INTERVAL: UInt = 0x1u

const val NOTIFIER_TYPE_HANDLE_WAIT: UInt = 0x2u

const val NOTIFIER_TYPE_STATE_CHANGE: UInt = 0x3u

const val NOTIFIER_TYPE_NOTIFY_EVENT: UInt = 0x4u

const val NOTIFIER_TYPE_IMMEDIATE: UInt = 0x10u

const val NOTIFY_CLASS_PACKAGE_CHANGE: UInt = 0x1u

const val NOTIFY_CLASS_ROLE_CHANGE: UInt = 0x2u

const val NOTIFY_CLASS_DOMAIN_CHANGE: UInt = 0x3u

const val NOTIFY_CLASS_REGISTRY_CHANGE: UInt = 0x4u

const val LSA_QUERY_CLIENT_PRELOGON_SESSION_ID: UInt = 0x1u

const val CREDP_FLAGS_IN_PROCESS: UInt = 0x1u

const val CREDP_FLAGS_USE_MIDL_HEAP: UInt = 0x2u

const val CREDP_FLAGS_DONT_CACHE_TI: UInt = 0x4u

const val CREDP_FLAGS_CLEAR_PASSWORD: UInt = 0x8u

const val CREDP_FLAGS_USER_ENCRYPTED_PASSWORD: UInt = 0x10u

const val CREDP_FLAGS_TRUSTED_CALLER: UInt = 0x20u

const val CREDP_FLAGS_VALIDATE_PROXY_TARGET: UInt = 0x40u

const val CRED_MARSHALED_TI_SIZE_SIZE: UInt = 0xcu

const val LSA_AP_NAME_LOGON_USER_EX2: String = "LsaApLogonUserEx2\u0000"

const val SP_ACCEPT_CREDENTIALS_NAME: String = "SpAcceptCredentials\u0000"

const val SECPKG_UNICODE_ATTRIBUTE: UInt = 0x80000000u

const val SECPKG_ANSI_ATTRIBUTE: UInt = 0x0u

const val SECPKG_CREDENTIAL_ATTRIBUTE: UInt = 0x0u

const val SECPKG_LSAMODEINIT_NAME: String = "SpLsaModeInitialize"

const val SECPKG_USERMODEINIT_NAME: String = "SpUserModeInitialize"

const val SECPKG_INTERFACE_VERSION: UInt = 0x10000u

const val SECPKG_INTERFACE_VERSION_2: UInt = 0x20000u

const val SECPKG_INTERFACE_VERSION_3: UInt = 0x40000u

const val SECPKG_INTERFACE_VERSION_4: UInt = 0x80000u

const val SECPKG_INTERFACE_VERSION_5: UInt = 0x100000u

const val SECPKG_INTERFACE_VERSION_6: UInt = 0x200000u

const val SECPKG_INTERFACE_VERSION_7: UInt = 0x400000u

const val SECPKG_INTERFACE_VERSION_8: UInt = 0x800000u

const val SECPKG_INTERFACE_VERSION_9: UInt = 0x1000000u

const val SECPKG_INTERFACE_VERSION_10: UInt = 0x2000000u

const val SECPKG_INTERFACE_VERSION_11: UInt = 0x4000000u

const val UNISP_NAME_A: String = "Microsoft Unified Security Protocol Provider"

const val UNISP_NAME_W: String = "Microsoft Unified Security Protocol Provider"

const val SSL2SP_NAME_A: String = "Microsoft SSL 2.0"

const val SSL2SP_NAME_W: String = "Microsoft SSL 2.0"

const val SSL3SP_NAME_A: String = "Microsoft SSL 3.0"

const val SSL3SP_NAME_W: String = "Microsoft SSL 3.0"

const val TLS1SP_NAME_A: String = "Microsoft TLS 1.0"

const val TLS1SP_NAME_W: String = "Microsoft TLS 1.0"

const val PCT1SP_NAME_A: String = "Microsoft PCT 1.0"

const val PCT1SP_NAME_W: String = "Microsoft PCT 1.0"

const val SCHANNEL_NAME_A: String = "Schannel"

const val SCHANNEL_NAME_W: String = "Schannel"

const val DEFAULT_TLS_SSP_NAME_A: String = "Default TLS SSP"

const val DEFAULT_TLS_SSP_NAME_W: String = "Default TLS SSP"

const val UNISP_NAME: String = "Microsoft Unified Security Protocol Provider"

const val PCT1SP_NAME: String = "Microsoft PCT 1.0"

const val SSL2SP_NAME: String = "Microsoft SSL 2.0"

const val SSL3SP_NAME: String = "Microsoft SSL 3.0"

const val TLS1SP_NAME: String = "Microsoft TLS 1.0"

const val SCHANNEL_NAME: String = "Schannel"

const val DEFAULT_TLS_SSP_NAME: String = "Default TLS SSP"

const val UNISP_RPC_ID: UInt = 0xeu

const val RCRED_STATUS_NOCRED: UInt = 0x0u

const val RCRED_CRED_EXISTS: UInt = 0x1u

const val RCRED_STATUS_UNKNOWN_ISSUER: UInt = 0x2u

const val LCRED_STATUS_NOCRED: UInt = 0x0u

const val LCRED_CRED_EXISTS: UInt = 0x1u

const val LCRED_STATUS_UNKNOWN_ISSUER: UInt = 0x2u

const val SECPKGCONTEXT_CONNECTION_INFO_EX_V1: UInt = 0x1u

const val SECPKGCONTEXT_CIPHERINFO_V1: UInt = 0x1u

const val SSL_SESSION_RECONNECT: UInt = 0x1u

const val KERN_CONTEXT_CERT_INFO_V1: UInt = 0x0u

const val ENABLE_TLS_CLIENT_EARLY_START: UInt = 0x1u

const val SCH_CRED_V1: UInt = 0x1u

const val SCH_CRED_V2: UInt = 0x2u

const val SCH_CRED_VERSION: UInt = 0x2u

const val SCH_CRED_V3: UInt = 0x3u

const val SCHANNEL_CRED_VERSION: UInt = 0x4u

const val SCH_CREDENTIALS_VERSION: UInt = 0x5u

const val SCHANNEL_RSA_PSS_PADDING_ALGORITHM: String = "SCH_RSA_PSS_PAD"

const val SCHANNEL_RSA_PKCS_PADDING_ALGORITHM: String = "SCH_RSA_PKCS_PAD"

const val TLS_PARAMS_OPTIONAL: UInt = 0x1u

const val SCH_CRED_MAX_SUPPORTED_PARAMETERS: UInt = 0x10u

const val SCH_CRED_MAX_SUPPORTED_ALPN_IDS: UInt = 0x10u

const val SCH_CRED_MAX_SUPPORTED_CRYPTO_SETTINGS: UInt = 0x10u

const val SCH_CRED_MAX_SUPPORTED_CHAINING_MODES: UInt = 0x10u

const val SCH_MAX_EXT_SUBSCRIPTIONS: UInt = 0x2u

const val SCH_CRED_FORMAT_CERT_CONTEXT: UInt = 0x0u

const val SCH_CRED_FORMAT_CERT_HASH: UInt = 0x1u

const val SCH_CRED_FORMAT_CERT_HASH_STORE: UInt = 0x2u

const val SCH_CRED_MAX_STORE_NAME_SIZE: UInt = 0x80u

const val SCH_CRED_MAX_SUPPORTED_ALGS: UInt = 0x100u

const val SCH_CRED_MAX_SUPPORTED_CERTS: UInt = 0x64u

const val SCH_MACHINE_CERT_HASH: UInt = 0x1u

const val SCH_CRED_DISABLE_RECONNECTS: UInt = 0x80u

const val SCH_CRED_RESTRICTED_ROOTS: UInt = 0x2000u

const val SCH_CRED_REVOCATION_CHECK_CACHE_ONLY: UInt = 0x4000u

const val SCH_CRED_CACHE_ONLY_URL_RETRIEVAL: UInt = 0x8000u

const val SCH_CRED_MEMORY_STORE_CERT: UInt = 0x10000u

const val SCH_CRED_SNI_CREDENTIAL: UInt = 0x80000u

const val SCH_CRED_SNI_ENABLE_OCSP: UInt = 0x100000u

const val SCH_USE_DTLS_ONLY: UInt = 0x1000000u

const val SCH_ALLOW_NULL_ENCRYPTION: UInt = 0x2000000u

const val SCH_CRED_DEFERRED_CRED_VALIDATION: UInt = 0x4000000u

const val SCHANNEL_RENEGOTIATE: UInt = 0x0u

const val SCHANNEL_SHUTDOWN: UInt = 0x1u

const val SCHANNEL_ALERT: UInt = 0x2u

const val SCHANNEL_SESSION: UInt = 0x3u

const val TLS1_ALERT_CLOSE_NOTIFY: UInt = 0x0u

const val TLS1_ALERT_UNEXPECTED_MESSAGE: UInt = 0xau

const val TLS1_ALERT_BAD_RECORD_MAC: UInt = 0x14u

const val TLS1_ALERT_DECRYPTION_FAILED: UInt = 0x15u

const val TLS1_ALERT_RECORD_OVERFLOW: UInt = 0x16u

const val TLS1_ALERT_DECOMPRESSION_FAIL: UInt = 0x1eu

const val TLS1_ALERT_HANDSHAKE_FAILURE: UInt = 0x28u

const val TLS1_ALERT_BAD_CERTIFICATE: UInt = 0x2au

const val TLS1_ALERT_UNSUPPORTED_CERT: UInt = 0x2bu

const val TLS1_ALERT_CERTIFICATE_REVOKED: UInt = 0x2cu

const val TLS1_ALERT_CERTIFICATE_EXPIRED: UInt = 0x2du

const val TLS1_ALERT_CERTIFICATE_UNKNOWN: UInt = 0x2eu

const val TLS1_ALERT_ILLEGAL_PARAMETER: UInt = 0x2fu

const val TLS1_ALERT_UNKNOWN_CA: UInt = 0x30u

const val TLS1_ALERT_ACCESS_DENIED: UInt = 0x31u

const val TLS1_ALERT_DECODE_ERROR: UInt = 0x32u

const val TLS1_ALERT_DECRYPT_ERROR: UInt = 0x33u

const val TLS1_ALERT_EXPORT_RESTRICTION: UInt = 0x3cu

const val TLS1_ALERT_PROTOCOL_VERSION: UInt = 0x46u

const val TLS1_ALERT_INSUFFIENT_SECURITY: UInt = 0x47u

const val TLS1_ALERT_INTERNAL_ERROR: UInt = 0x50u

const val TLS1_ALERT_USER_CANCELED: UInt = 0x5au

const val TLS1_ALERT_NO_RENEGOTIATION: UInt = 0x64u

const val TLS1_ALERT_UNSUPPORTED_EXT: UInt = 0x6eu

const val TLS1_ALERT_UNKNOWN_PSK_IDENTITY: UInt = 0x73u

const val TLS1_ALERT_NO_APP_PROTOCOL: UInt = 0x78u

const val SP_PROT_PCT1_SERVER: UInt = 0x1u

const val SP_PROT_PCT1_CLIENT: UInt = 0x2u

const val SP_PROT_SSL2_SERVER: UInt = 0x4u

const val SP_PROT_SSL2_CLIENT: UInt = 0x8u

const val SP_PROT_SSL3_SERVER: UInt = 0x10u

const val SP_PROT_SSL3_CLIENT: UInt = 0x20u

const val SP_PROT_TLS1_SERVER: UInt = 0x40u

const val SP_PROT_TLS1_CLIENT: UInt = 0x80u

const val SP_PROT_UNI_SERVER: UInt = 0x40000000u

const val SP_PROT_UNI_CLIENT: UInt = 0x80000000u

const val SP_PROT_ALL: UInt = 0xffffffffu

const val SP_PROT_NONE: UInt = 0x0u

const val SP_PROT_TLS1_0_SERVER: UInt = 0x40u

const val SP_PROT_TLS1_0_CLIENT: UInt = 0x80u

const val SP_PROT_TLS1_1_SERVER: UInt = 0x100u

const val SP_PROT_TLS1_1_CLIENT: UInt = 0x200u

const val SP_PROT_TLS1_2_SERVER: UInt = 0x400u

const val SP_PROT_TLS1_2_CLIENT: UInt = 0x800u

const val SP_PROT_TLS1_3_SERVER: UInt = 0x1000u

const val SP_PROT_TLS1_3_CLIENT: UInt = 0x2000u

const val SP_PROT_DTLS_SERVER: UInt = 0x10000u

const val SP_PROT_DTLS_CLIENT: UInt = 0x20000u

const val SP_PROT_DTLS1_0_SERVER: UInt = 0x10000u

const val SP_PROT_DTLS1_0_CLIENT: UInt = 0x20000u

const val SP_PROT_DTLS1_2_SERVER: UInt = 0x40000u

const val SP_PROT_DTLS1_2_CLIENT: UInt = 0x80000u

const val SP_PROT_TLS1_3PLUS_SERVER: UInt = 0x1000u

const val SP_PROT_TLS1_3PLUS_CLIENT: UInt = 0x2000u

const val SCHANNEL_SECRET_TYPE_CAPI: UInt = 0x1u

const val SCHANNEL_SECRET_PRIVKEY: UInt = 0x2u

const val SCH_CRED_X509_CERTCHAIN: UInt = 0x1u

const val SCH_CRED_X509_CAPI: UInt = 0x2u

const val SCH_CRED_CERT_CONTEXT: UInt = 0x3u

const val SSL_CRACK_CERTIFICATE_NAME: String = "SslCrackCertificate"

const val SSL_FREE_CERTIFICATE_NAME: String = "SslFreeCertificate"

const val SL_INFO_KEY_CHANNEL: String = "Channel"

const val SL_INFO_KEY_NAME: String = "Name"

const val SL_INFO_KEY_AUTHOR: String = "Author"

const val SL_INFO_KEY_DESCRIPTION: String = "Description"

const val SL_INFO_KEY_LICENSOR_URL: String = "LicensorUrl"

const val SL_INFO_KEY_DIGITAL_PID: String = "DigitalPID"

const val SL_INFO_KEY_DIGITAL_PID2: String = "DigitalPID2"

const val SL_INFO_KEY_PARTIAL_PRODUCT_KEY: String = "PartialProductKey"

const val SL_INFO_KEY_PRODUCT_SKU_ID: String = "ProductSkuId"

const val SL_INFO_KEY_LICENSE_TYPE: String = "LicenseType"

const val SL_INFO_KEY_VERSION: String = "Version"

const val SL_INFO_KEY_SYSTEM_STATE: String = "SystemState"

const val SL_INFO_KEY_ACTIVE_PLUGINS: String = "ActivePlugins"

const val SL_INFO_KEY_SECURE_STORE_ID: String = "SecureStoreId"

const val SL_INFO_KEY_BIOS_PKEY: String = "BiosProductKey"

const val SL_INFO_KEY_BIOS_SLIC_STATE: String = "BiosSlicState"

const val SL_INFO_KEY_BIOS_OA2_MINOR_VERSION: String = "BiosOA2MinorVersion"

const val SL_INFO_KEY_BIOS_PKEY_DESCRIPTION: String = "BiosProductKeyDescription"

const val SL_INFO_KEY_BIOS_PKEY_PKPN: String = "BiosProductKeyPkPn"

const val SL_INFO_KEY_SECURE_PROCESSOR_ACTIVATION_URL: String = "SPCURL"

const val SL_INFO_KEY_RIGHT_ACCOUNT_ACTIVATION_URL: String = "RACURL"

const val SL_INFO_KEY_PRODUCT_KEY_ACTIVATION_URL: String = "PKCURL"

const val SL_INFO_KEY_USE_LICENSE_ACTIVATION_URL: String = "EULURL"

const val SL_INFO_KEY_IS_KMS: String = "IsKeyManagementService"

const val SL_INFO_KEY_KMS_CURRENT_COUNT: String = "KeyManagementServiceCurrentCount"

const val SL_INFO_KEY_KMS_REQUIRED_CLIENT_COUNT: String = "KeyManagementServiceRequiredClientCount"

const val SL_INFO_KEY_KMS_UNLICENSED_REQUESTS: String = "KeyManagementServiceUnlicensedRequests"

const val SL_INFO_KEY_KMS_LICENSED_REQUESTS: String = "KeyManagementServiceLicensedRequests"

const val SL_INFO_KEY_KMS_OOB_GRACE_REQUESTS: String = "KeyManagementServiceOOBGraceRequests"

const val SL_INFO_KEY_KMS_OOT_GRACE_REQUESTS: String = "KeyManagementServiceOOTGraceRequests"

const val SL_INFO_KEY_KMS_NON_GENUINE_GRACE_REQUESTS: String = "KeyManagementServiceNonGenuineGraceRequests"

const val SL_INFO_KEY_KMS_NOTIFICATION_REQUESTS: String = "KeyManagementServiceNotificationRequests"

const val SL_INFO_KEY_KMS_TOTAL_REQUESTS: String = "KeyManagementServiceTotalRequests"

const val SL_INFO_KEY_KMS_FAILED_REQUESTS: String = "KeyManagementServiceFailedRequests"

const val SL_INFO_KEY_IS_PRS: String = "IsPRS"

const val SL_PKEY_MS2005: String = "msft:rm/algorithm/pkey/2005"

const val SL_PKEY_MS2009: String = "msft:rm/algorithm/pkey/2009"

const val SL_PKEY_DETECT: String = "msft:rm/algorithm/pkey/detect"

const val SL_EVENT_LICENSING_STATE_CHANGED: String = "msft:rm/event/licensingstatechanged"

const val SL_EVENT_POLICY_CHANGED: String = "msft:rm/event/policychanged"

const val SL_EVENT_USER_NOTIFICATION: String = "msft:rm/event/usernotification"

const val SL_SYSTEM_STATE_REBOOT_POLICY_FOUND: UInt = 0x1u

const val SL_SYSTEM_STATE_TAMPERED: UInt = 0x2u

const val SL_REARM_REBOOT_REQUIRED: UInt = 0x1u

const val SPP_MIGRATION_GATHER_MIGRATABLE_APPS: UInt = 0x1u

const val SPP_MIGRATION_GATHER_ACTIVATED_WINDOWS_STATE: UInt = 0x2u

const val SPP_MIGRATION_GATHER_ALL: UInt = 0xffffffffu

const val SL_PROP_BRT_DATA: String = "SL_BRT_DATA"

const val SL_PROP_BRT_COMMIT: String = "SL_BRT_COMMIT"

const val SL_PROP_GENUINE_RESULT: String = "SL_GENUINE_RESULT"

const val SL_PROP_NONGENUINE_GRACE_FLAG: String = "SL_NONGENUINE_GRACE_FLAG"

const val SL_PROP_GET_GENUINE_AUTHZ: String = "SL_GET_GENUINE_AUTHZ"

const val SL_PROP_GET_GENUINE_SERVER_AUTHZ: String = "SL_GET_GENUINE_SERVER_AUTHZ"

const val SL_PROP_LAST_ACT_ATTEMPT_HRESULT: String = "SL_LAST_ACT_ATTEMPT_HRESULT"

const val SL_PROP_LAST_ACT_ATTEMPT_TIME: String = "SL_LAST_ACT_ATTEMPT_TIME"

const val SL_PROP_LAST_ACT_ATTEMPT_SERVER_FLAGS: String = "SL_LAST_ACT_ATTEMPT_SERVER_FLAGS"

const val SL_PROP_ACTIVATION_VALIDATION_IN_PROGRESS: String = "SL_ACTIVATION_VALIDATION_IN_PROGRESS"

const val SL_POLICY_EVALUATION_MODE_ENABLED: String = "Security-SPP-EvaluationModeEnabled"

const val SL_DEFAULT_MIGRATION_ENCRYPTOR_URI: String = "msft:spp/migrationencryptor/tokenact/1.0"

const val ID_CAP_SLAPI: String = "slapiQueryLicenseValue"

const val USER_ACCOUNT_DISABLED: UInt = 0x1u

const val USER_HOME_DIRECTORY_REQUIRED: UInt = 0x2u

const val USER_PASSWORD_NOT_REQUIRED: UInt = 0x4u

const val USER_TEMP_DUPLICATE_ACCOUNT: UInt = 0x8u

const val USER_NORMAL_ACCOUNT: UInt = 0x10u

const val USER_MNS_LOGON_ACCOUNT: UInt = 0x20u

const val USER_INTERDOMAIN_TRUST_ACCOUNT: UInt = 0x40u

const val USER_WORKSTATION_TRUST_ACCOUNT: UInt = 0x80u

const val USER_SERVER_TRUST_ACCOUNT: UInt = 0x100u

const val USER_DONT_EXPIRE_PASSWORD: UInt = 0x200u

const val USER_ACCOUNT_AUTO_LOCKED: UInt = 0x400u

const val USER_ENCRYPTED_TEXT_PASSWORD_ALLOWED: UInt = 0x800u

const val USER_SMARTCARD_REQUIRED: UInt = 0x1000u

const val USER_TRUSTED_FOR_DELEGATION: UInt = 0x2000u

const val USER_NOT_DELEGATED: UInt = 0x4000u

const val USER_USE_DES_KEY_ONLY: UInt = 0x8000u

const val USER_DONT_REQUIRE_PREAUTH: UInt = 0x10000u

const val USER_PASSWORD_EXPIRED: UInt = 0x20000u

const val USER_TRUSTED_TO_AUTHENTICATE_FOR_DELEGATION: UInt = 0x40000u

const val USER_NO_AUTH_DATA_REQUIRED: UInt = 0x80000u

const val USER_PARTIAL_SECRETS_ACCOUNT: UInt = 0x100000u

const val USER_USE_AES_KEYS: UInt = 0x200000u

const val USER_SHADOW_ACCOUNT: UInt = 0x400000u

const val SAM_DAYS_PER_WEEK: UInt = 0x7u

const val USER_ALL_PARAMETERS: UInt = 0x200000u

const val CLEAR_BLOCK_LENGTH: UInt = 0x8u

const val CYPHER_BLOCK_LENGTH: UInt = 0x8u

const val NETLOGON_TARGET_INFO_TYPE_NTLM: UInt = 0x1u

const val NETLOGON_TARGET_INFO_TYPE_KERBEROS: UInt = 0x2u

const val MSV1_0_KERBEROS_LOGON: UInt = 0x4u

const val MSV1_0_VALIDATION_LOGOFF_TIME: UInt = 0x1u

const val MSV1_0_VALIDATION_KICKOFF_TIME: UInt = 0x2u

const val MSV1_0_VALIDATION_LOGON_SERVER: UInt = 0x4u

const val MSV1_0_VALIDATION_LOGON_DOMAIN: UInt = 0x8u

const val MSV1_0_VALIDATION_SESSION_KEY: UInt = 0x10u

const val MSV1_0_VALIDATION_USER_FLAGS: UInt = 0x20u

const val MSV1_0_VALIDATION_USER_ID: UInt = 0x40u

const val MSV1_0_SUBAUTH_ACCOUNT_DISABLED: UInt = 0x1u

const val MSV1_0_SUBAUTH_PASSWORD: UInt = 0x2u

const val MSV1_0_SUBAUTH_WORKSTATIONS: UInt = 0x4u

const val MSV1_0_SUBAUTH_LOGON_HOURS: UInt = 0x8u

const val MSV1_0_SUBAUTH_ACCOUNT_EXPIRY: UInt = 0x10u

const val MSV1_0_SUBAUTH_PASSWORD_EXPIRY: UInt = 0x20u

const val MSV1_0_SUBAUTH_ACCOUNT_TYPE: UInt = 0x40u

const val MSV1_0_SUBAUTH_LOCKOUT: UInt = 0x80u

const val SL_MDOLLAR_ZONE: UInt = 0xa000u

const val SL_SERVER_ZONE: UInt = 0xb000u

const val SL_MSCH_ZONE: UInt = 0xc000u

const val SL_INTERNAL_ZONE: UInt = 0xe000u

const val SL_CLIENTAPI_ZONE: UInt = 0xf000u

const val FACILITY_SL_ITF: UInt = 0x4u

const val FACILITY_SL_ACS: UInt = 0x14u

const val _FACILITY_WINDOWS_STORE: UInt = 0x3fu

const val SL_E_SRV_INVALID_PUBLISH_LICENSE: Int = -1073434623

const val SL_E_SRV_INVALID_PRODUCT_KEY_LICENSE: Int = -1073434622

const val SL_E_SRV_INVALID_RIGHTS_ACCOUNT_LICENSE: Int = -1073434621

const val SL_E_SRV_INVALID_LICENSE_STRUCTURE: Int = -1073434620

const val SL_E_SRV_AUTHORIZATION_FAILED: Int = -1073434619

const val SL_E_SRV_INVALID_BINDING: Int = -1073434618

const val SL_E_SRV_SERVER_PONG: Int = -1073434617

const val SL_E_SRV_INVALID_PAYLOAD: Int = -1073434616

const val SL_E_SRV_INVALID_SECURITY_PROCESSOR_LICENSE: Int = -1073434615

const val SL_E_SRV_BUSINESS_TOKEN_ENTRY_NOT_FOUND: Int = -1073434608

const val SL_E_SRV_CLIENT_CLOCK_OUT_OF_SYNC: Int = -1073434607

const val SL_E_SRV_GENERAL_ERROR: Int = -1073434368

const val SL_E_CHPA_PRODUCT_KEY_OUT_OF_RANGE: Int = -1073430527

const val SL_E_CHPA_INVALID_BINDING: Int = -1073430526

const val SL_E_CHPA_PRODUCT_KEY_BLOCKED: Int = -1073430525

const val SL_E_CHPA_INVALID_PRODUCT_KEY: Int = -1073430524

const val SL_E_CHPA_BINDING_NOT_FOUND: Int = -1073430523

const val SL_E_CHPA_BINDING_MAPPING_NOT_FOUND: Int = -1073430522

const val SL_E_CHPA_UNSUPPORTED_PRODUCT_KEY: Int = -1073430521

const val SL_E_CHPA_MAXIMUM_UNLOCK_EXCEEDED: Int = -1073430520

const val SL_E_CHPA_ACTCONFIG_ID_NOT_FOUND: Int = -1073430519

const val SL_E_CHPA_INVALID_PRODUCT_DATA_ID: Int = -1073430518

const val SL_E_CHPA_INVALID_PRODUCT_DATA: Int = -1073430517

const val SL_E_CHPA_SYSTEM_ERROR: Int = -1073430516

const val SL_E_CHPA_INVALID_ACTCONFIG_ID: Int = -1073430515

const val SL_E_CHPA_INVALID_PRODUCT_KEY_LENGTH: Int = -1073430514

const val SL_E_CHPA_INVALID_PRODUCT_KEY_FORMAT: Int = -1073430513

const val SL_E_CHPA_INVALID_PRODUCT_KEY_CHAR: Int = -1073430512

const val SL_E_CHPA_INVALID_BINDING_URI: Int = -1073430511

const val SL_E_CHPA_NETWORK_ERROR: Int = -1073430510

const val SL_E_CHPA_DATABASE_ERROR: Int = -1073430509

const val SL_E_CHPA_INVALID_ARGUMENT: Int = -1073430508

const val SL_E_CHPA_DMAK_LIMIT_EXCEEDED: Int = -1073430496

const val SL_E_CHPA_DMAK_EXTENSION_LIMIT_EXCEEDED: Int = -1073430495

const val SL_E_CHPA_REISSUANCE_LIMIT_NOT_FOUND: Int = -1073430494

const val SL_E_CHPA_OVERRIDE_REQUEST_NOT_FOUND: Int = -1073430493

const val SL_E_CHPA_OEM_SLP_COA0: Int = -1073430506

const val SL_E_CHPA_PRODUCT_KEY_BLOCKED_IPLOCATION: Int = -1073430505

const val SL_E_CHPA_RESPONSE_NOT_AVAILABLE: Int = -1073430507

const val SL_E_CHPA_GENERAL_ERROR: Int = -1073430448

const val SL_E_CHPA_TIMEBASED_ACTIVATION_BEFORE_START_DATE: Int = -1073430480

const val SL_E_CHPA_TIMEBASED_ACTIVATION_AFTER_END_DATE: Int = -1073430479

const val SL_E_CHPA_TIMEBASED_ACTIVATION_NOT_AVAILABLE: Int = -1073430478

const val SL_E_CHPA_TIMEBASED_PRODUCT_KEY_NOT_CONFIGURED: Int = -1073430477

const val SL_E_CHPA_NO_RULES_TO_ACTIVATE: Int = -1073430449

const val SL_E_CHPA_DIGITALMARKER_INVALID_BINDING: Int = -1073430447

const val SL_E_CHPA_DIGITALMARKER_BINDING_NOT_CONFIGURED: Int = -1072381870

const val SL_E_CHPA_DYNAMICALLY_BLOCKED_PRODUCT_KEY: Int = -1073430432

const val SL_E_CHPA_MSCH_RESPONSE_NOT_AVAILABLE_VGA: Int = -1073429505

const val SL_E_CHPA_BUSINESS_RULE_INPUT_NOT_FOUND: Int = -1073428736

const val SL_E_CHPA_NULL_VALUE_FOR_PROPERTY_NAME_OR_ID: Int = -1073428656

const val SL_E_CHPA_UNKNOWN_PROPERTY_NAME: Int = -1073428655

const val SL_E_CHPA_UNKNOWN_PROPERTY_ID: Int = -1073428654

const val SL_E_CHPA_FAILED_TO_UPDATE_PRODUCTKEY_BINDING: Int = -1073428651

const val SL_E_CHPA_FAILED_TO_INSERT_PRODUCTKEY_BINDING: Int = -1073428650

const val SL_E_CHPA_FAILED_TO_DELETE_PRODUCTKEY_BINDING: Int = -1073428649

const val SL_E_CHPA_FAILED_TO_PROCESS_PRODUCT_KEY_BINDINGS_XML: Int = -1073428648

const val SL_E_CHPA_FAILED_TO_INSERT_PRODUCT_KEY_PROPERTY: Int = -1073428646

const val SL_E_CHPA_FAILED_TO_UPDATE_PRODUCT_KEY_PROPERTY: Int = -1073428645

const val SL_E_CHPA_FAILED_TO_DELETE_PRODUCT_KEY_PROPERTY: Int = -1073428644

const val SL_E_CHPA_UNKNOWN_PRODUCT_KEY_TYPE: Int = -1073428636

const val SL_E_CHPA_PRODUCT_KEY_BEING_USED: Int = -1073428624

const val SL_E_CHPA_FAILED_TO_INSERT_PRODUCT_KEY_RECORD: Int = -1073428608

const val SL_E_CHPA_FAILED_TO_UPDATE_PRODUCT_KEY_RECORD: Int = -1073428607

const val SL_E_INVALID_LICENSE_STATE_BREACH_GRACE: Int = -1073429871

const val SL_E_INVALID_LICENSE_STATE_BREACH_GRACE_EXPIRED: Int = -1073429870

const val SL_E_INVALID_TEMPLATE_ID: Int = -1073429770

const val SL_E_INVALID_XML_BLOB: Int = -1073429766

const val SL_E_VALIDATION_BLOB_PARAM_NOT_FOUND: Int = -1073429721

const val SL_E_INVALID_CLIENT_TOKEN: Int = -1073429720

const val SL_E_INVALID_OFFLINE_BLOB: Int = -1073429719

const val SL_E_OFFLINE_VALIDATION_BLOB_PARAM_NOT_FOUND: Int = -1073429718

const val SL_E_INVALID_OSVERSION_TEMPLATEID: Int = -1073429717

const val SL_E_OFFLINE_GENUINE_BLOB_REVOKED: Int = -1073429716

const val SL_E_OFFLINE_GENUINE_BLOB_NOT_FOUND: Int = -1073429715

const val SL_E_INVALID_OS_FOR_PRODUCT_KEY: Int = -1073429503

const val SL_E_INVALID_FILE_HASH: Int = -1073429343

const val SL_E_VALIDATION_BLOCKED_PRODUCT_KEY: Int = -1073429342

const val SL_E_MISMATCHED_KEY_TYPES: Int = -1073429340

const val SL_E_VALIDATION_INVALID_PRODUCT_KEY: Int = -1073429339

const val SL_E_INVALID_OEM_OR_VOLUME_BINDING_DATA: Int = -1073429337

const val SL_E_INVALID_LICENSE_STATE: Int = -1073429336

const val SL_E_IP_LOCATION_FALIED: Int = -1073429335

const val SL_E_SOFTMOD_EXPLOIT_DETECTED: Int = -1073429333

const val SL_E_INVALID_TOKEN_DATA: Int = -1073429332

const val SL_E_HEALTH_CHECK_FAILED_NEUTRAL_FILES: Int = -1073429331

const val SL_E_HEALTH_CHECK_FAILED_MUI_FILES: Int = -1073429330

const val SL_E_INVALID_AD_DATA: Int = -1073429329

const val SL_E_INVALID_RSDP_COUNT: Int = -1073429328

const val SL_E_ENGINE_DETECTED_EXPLOIT: Int = -1073429327

const val SL_E_NON_GENUINE_STATUS_LAST: Int = -1073428992

const val SL_E_NOTIFICATION_BREACH_DETECTED: Int = -1073429199

const val SL_E_NOTIFICATION_GRACE_EXPIRED: Int = -1073429198

const val SL_E_NOTIFICATION_OTHER_REASONS: Int = -1073429197

const val SL_E_INVALID_CONTEXT: Int = -1073422335

const val SL_E_TOKEN_STORE_INVALID_STATE: Int = -1073422334

const val SL_E_EVALUATION_FAILED: Int = -1073422333

const val SL_E_NOT_EVALUATED: Int = -1073422332

const val SL_E_NOT_ACTIVATED: Int = -1073422331

const val SL_E_INVALID_GUID: Int = -1073422330

const val SL_E_TOKSTO_TOKEN_NOT_FOUND: Int = -1073422329

const val SL_E_TOKSTO_NO_PROPERTIES: Int = -1073422328

const val SL_E_TOKSTO_NOT_INITIALIZED: Int = -1073422327

const val SL_E_TOKSTO_ALREADY_INITIALIZED: Int = -1073422326

const val SL_E_TOKSTO_NO_ID_SET: Int = -1073422325

const val SL_E_TOKSTO_CANT_CREATE_FILE: Int = -1073422324

const val SL_E_TOKSTO_CANT_WRITE_TO_FILE: Int = -1073422323

const val SL_E_TOKSTO_CANT_READ_FILE: Int = -1073422322

const val SL_E_TOKSTO_CANT_PARSE_PROPERTIES: Int = -1073422321

const val SL_E_TOKSTO_PROPERTY_NOT_FOUND: Int = -1073422320

const val SL_E_TOKSTO_INVALID_FILE: Int = -1073422319

const val SL_E_TOKSTO_CANT_CREATE_MUTEX: Int = -1073422318

const val SL_E_TOKSTO_CANT_ACQUIRE_MUTEX: Int = -1073422317

const val SL_E_TOKSTO_NO_TOKEN_DATA: Int = -1073422316

const val SL_E_EUL_CONSUMPTION_FAILED: Int = -1073422315

const val SL_E_PKEY_INVALID_CONFIG: Int = -1073422314

const val SL_E_PKEY_INVALID_UNIQUEID: Int = -1073422313

const val SL_E_PKEY_INVALID_ALGORITHM: Int = -1073422312

const val SL_E_PKEY_INTERNAL_ERROR: Int = -1073422311

const val SL_E_LICENSE_INVALID_ADDON_INFO: Int = -1073422310

const val SL_E_HWID_ERROR: Int = -1073422309

const val SL_E_PKEY_INVALID_KEYCHANGE1: Int = -1073422308

const val SL_E_PKEY_INVALID_KEYCHANGE2: Int = -1073422307

const val SL_E_PKEY_INVALID_KEYCHANGE3: Int = -1073422306

const val SL_E_POLICY_OTHERINFO_MISMATCH: Int = -1073422304

const val SL_E_PRODUCT_UNIQUENESS_GROUP_ID_INVALID: Int = -1073422303

const val SL_E_SECURE_STORE_ID_MISMATCH: Int = -1073422302

const val SL_E_INVALID_RULESET_RULE: Int = -1073422301

const val SL_E_INVALID_CONTEXT_DATA: Int = -1073422300

const val SL_E_INVALID_HASH: Int = -1073422299

const val SL_E_INVALID_USE_OF_ADD_ON_PKEY: Int = -2147164122

const val SL_E_WINDOWS_VERSION_MISMATCH: Int = -1073422297

const val SL_E_ACTIVATION_IN_PROGRESS: Int = -1073422296

const val SL_E_STORE_UPGRADE_TOKEN_REQUIRED: Int = -1073422295

const val SL_E_STORE_UPGRADE_TOKEN_WRONG_EDITION: Int = -1073422294

const val SL_E_STORE_UPGRADE_TOKEN_WRONG_PID: Int = -1073422293

const val SL_E_STORE_UPGRADE_TOKEN_NOT_PRS_SIGNED: Int = -1073422292

const val SL_E_STORE_UPGRADE_TOKEN_WRONG_VERSION: Int = -1073422291

const val SL_E_STORE_UPGRADE_TOKEN_NOT_AUTHORIZED: Int = -1073422290

const val SL_E_SFS_INVALID_FS_VERSION: Int = -2147163903

const val SL_E_SFS_INVALID_FD_TABLE: Int = -2147163902

const val SL_E_SFS_INVALID_SYNC: Int = -2147163901

const val SL_E_SFS_BAD_TOKEN_NAME: Int = -2147163900

const val SL_E_SFS_BAD_TOKEN_EXT: Int = -2147163899

const val SL_E_SFS_DUPLICATE_TOKEN_NAME: Int = -2147163898

const val SL_E_SFS_TOKEN_SIZE_MISMATCH: Int = -2147163897

const val SL_E_SFS_INVALID_TOKEN_DATA_HASH: Int = -2147163896

const val SL_E_SFS_FILE_READ_ERROR: Int = -2147163895

const val SL_E_SFS_FILE_WRITE_ERROR: Int = -2147163894

const val SL_E_SFS_INVALID_FILE_POSITION: Int = -2147163893

const val SL_E_SFS_NO_ACTIVE_TRANSACTION: Int = -2147163892

const val SL_E_SFS_INVALID_FS_HEADER: Int = -2147163891

const val SL_E_SFS_INVALID_TOKEN_DESCRIPTOR: Int = -2147163890

const val SL_E_INTERNAL_ERROR: Int = -1073418239

const val SL_E_RIGHT_NOT_CONSUMED: Int = -1073418238

const val SL_E_USE_LICENSE_NOT_INSTALLED: Int = -1073418237

const val SL_E_MISMATCHED_PKEY_RANGE: Int = -1073418236

const val SL_E_MISMATCHED_PID: Int = -1073418235

const val SL_E_EXTERNAL_SIGNATURE_NOT_FOUND: Int = -1073418234

const val SL_E_RAC_NOT_AVAILABLE: Int = -1073418233

const val SL_E_SPC_NOT_AVAILABLE: Int = -1073418232

const val SL_E_GRACE_TIME_EXPIRED: Int = -1073418231

const val SL_E_MISMATCHED_APPID: Int = -1073418230

const val SL_E_NO_PID_CONFIG_DATA: Int = -1073418229

const val SL_I_OOB_GRACE_PERIOD: Int = 1074065420

const val SL_I_OOT_GRACE_PERIOD: Int = 1074065421

const val SL_E_MISMATCHED_SECURITY_PROCESSOR: Int = -1073418226

const val SL_E_OUT_OF_TOLERANCE: Int = -1073418225

const val SL_E_INVALID_PKEY: Int = -1073418224

const val SL_E_LICENSE_FILE_NOT_INSTALLED: Int = -1073418223

const val SL_E_VALUE_NOT_FOUND: Int = -1073418222

const val SL_E_RIGHT_NOT_GRANTED: Int = -1073418221

const val SL_E_PKEY_NOT_INSTALLED: Int = -1073418220

const val SL_E_PRODUCT_SKU_NOT_INSTALLED: Int = -1073418219

const val SL_E_NOT_SUPPORTED: Int = -1073418218

const val SL_E_PUBLISHING_LICENSE_NOT_INSTALLED: Int = -1073418217

const val SL_E_LICENSE_SERVER_URL_NOT_FOUND: Int = -1073418216

const val SL_E_INVALID_EVENT_ID: Int = -1073418215

const val SL_E_EVENT_NOT_REGISTERED: Int = -1073418214

const val SL_E_EVENT_ALREADY_REGISTERED: Int = -1073418213

const val SL_E_DECRYPTION_LICENSES_NOT_AVAILABLE: Int = -1073418212

const val SL_E_LICENSE_SIGNATURE_VERIFICATION_FAILED: Int = -1073418211

const val SL_E_DATATYPE_MISMATCHED: Int = -1073418210

const val SL_E_INVALID_LICENSE: Int = -1073418209

const val SL_E_INVALID_PACKAGE: Int = -1073418208

const val SL_E_VALIDITY_TIME_EXPIRED: Int = -1073418207

const val SL_E_LICENSE_AUTHORIZATION_FAILED: Int = -1073418206

const val SL_E_LICENSE_DECRYPTION_FAILED: Int = -1073418205

const val SL_E_WINDOWS_INVALID_LICENSE_STATE: Int = -1073418204

const val SL_E_LUA_ACCESSDENIED: Int = -1073418203

const val SL_E_PROXY_KEY_NOT_FOUND: Int = -1073418202

const val SL_E_TAMPER_DETECTED: Int = -1073418201

const val SL_E_POLICY_CACHE_INVALID: Int = -1073418200

const val SL_E_INVALID_RUNNING_MODE: Int = -1073418199

const val SL_E_SLP_NOT_SIGNED: Int = -1073418198

const val SL_E_CIDIID_INVALID_DATA: Int = -1073418196

const val SL_E_CIDIID_INVALID_VERSION: Int = -1073418195

const val SL_E_CIDIID_VERSION_NOT_SUPPORTED: Int = -1073418194

const val SL_E_CIDIID_INVALID_DATA_LENGTH: Int = -1073418193

const val SL_E_CIDIID_NOT_DEPOSITED: Int = -1073418192

const val SL_E_CIDIID_MISMATCHED: Int = -1073418191

const val SL_E_INVALID_BINDING_BLOB: Int = -1073418190

const val SL_E_PRODUCT_KEY_INSTALLATION_NOT_ALLOWED: Int = -1073418189

const val SL_E_EUL_NOT_AVAILABLE: Int = -1073418188

const val SL_E_VL_NOT_WINDOWS_SLP: Int = -1073418187

const val SL_E_VL_NOT_ENOUGH_COUNT: Int = -1073418184

const val SL_E_VL_BINDING_SERVICE_NOT_ENABLED: Int = -1073418183

const val SL_E_VL_INFO_PRODUCT_USER_RIGHT: Int = 1074065472

const val SL_E_VL_KEY_MANAGEMENT_SERVICE_NOT_ACTIVATED: Int = -1073418175

const val SL_E_VL_KEY_MANAGEMENT_SERVICE_ID_MISMATCH: Int = -1073418174

const val SL_E_PROXY_POLICY_NOT_UPDATED: Int = -1073418169

const val SL_E_CIDIID_INVALID_CHECK_DIGITS: Int = -1073418163

const val SL_E_LICENSE_MANAGEMENT_DATA_NOT_FOUND: Int = -1073418161

const val SL_E_INVALID_PRODUCT_KEY: Int = -1073418160

const val SL_E_BLOCKED_PRODUCT_KEY: Int = -1073418159

const val SL_E_DUPLICATE_POLICY: Int = -1073418158

const val SL_E_MISSING_OVERRIDE_ONLY_ATTRIBUTE: Int = -1073418157

const val SL_E_LICENSE_MANAGEMENT_DATA_DUPLICATED: Int = -1073418156

const val SL_E_BASE_SKU_NOT_AVAILABLE: Int = -1073418155

const val SL_E_VL_MACHINE_NOT_BOUND: Int = -1073418154

const val SL_E_SLP_MISSING_ACPI_SLIC: Int = -1073418153

const val SL_E_SLP_MISSING_SLP_MARKER: Int = -1073418152

const val SL_E_SLP_BAD_FORMAT: Int = -1073418151

const val SL_E_INVALID_PACKAGE_VERSION: Int = -1073418144

const val SL_E_PKEY_INVALID_UPGRADE: Int = -1073418143

const val SL_E_ISSUANCE_LICENSE_NOT_INSTALLED: Int = -1073418142

const val SL_E_SLP_OEM_CERT_MISSING: Int = -1073418141

const val SL_E_NONGENUINE_GRACE_TIME_EXPIRED: Int = -1073418140

const val SL_I_NONGENUINE_GRACE_PERIOD: Int = 1074065509

const val SL_E_DEPENDENT_PROPERTY_NOT_SET: Int = -1073418138

const val SL_E_NONGENUINE_GRACE_TIME_EXPIRED_2: Int = -1073418137

const val SL_I_NONGENUINE_GRACE_PERIOD_2: Int = 1074065512

const val SL_E_MISMATCHED_PRODUCT_SKU: Int = -1073418135

const val SL_E_OPERATION_NOT_ALLOWED: Int = -1073418134

const val SL_E_VL_KEY_MANAGEMENT_SERVICE_VM_NOT_SUPPORTED: Int = -1073418133

const val SL_E_VL_INVALID_TIMESTAMP: Int = -1073418132

const val SL_E_PLUGIN_INVALID_MANIFEST: Int = -1073418127

const val SL_E_APPLICATION_POLICIES_MISSING: Int = -1073418126

const val SL_E_APPLICATION_POLICIES_NOT_LOADED: Int = -1073418125

const val SL_E_VL_BINDING_SERVICE_UNAVAILABLE: Int = -1073418124

const val SL_E_SERVICE_STOPPING: Int = -1073418123

const val SL_E_PLUGIN_NOT_REGISTERED: Int = -1073418122

const val SL_E_AUTHN_WRONG_VERSION: Int = -1073418121

const val SL_E_AUTHN_MISMATCHED_KEY: Int = -1073418120

const val SL_E_AUTHN_CHALLENGE_NOT_SET: Int = -1073418119

const val SL_E_AUTHN_CANT_VERIFY: Int = -1073418118

const val SL_E_SERVICE_RUNNING: Int = -1073418117

const val SL_E_SLP_INVALID_MARKER_VERSION: Int = -1073418116

const val SL_E_INVALID_PRODUCT_KEY_TYPE: Int = -1073418115

const val SL_E_CIDIID_MISMATCHED_PKEY: Int = -1073418114

const val SL_E_CIDIID_NOT_BOUND: Int = -1073418113

const val SL_E_LICENSE_NOT_BOUND: Int = -1073418112

const val SL_E_VL_AD_AO_NOT_FOUND: Int = -1073418111

const val SL_E_VL_AD_AO_NAME_TOO_LONG: Int = -1073418110

const val SL_E_VL_AD_SCHEMA_VERSION_NOT_SUPPORTED: Int = -1073418109

const val SL_E_SLP_MSOA_BAD_FORMAT: Int = -1073418096

const val SL_E_SLP_MSOA_BAD_DATA_HEADER: Int = -1073418095

const val SL_E_SLP_MSOA_INVALID_DATA_LENGTH: Int = -1073418094

const val SL_E_SLP_MSOA_INVALID_PRODUCT_KEY: Int = -1073418093

const val SL_E_INCOMPLETE_OR_OLD_DISM_BINARIES: Int = -1073418092

const val SL_E_SLP_MSOA_PRODUCT_KEY_MISMATCH: Int = -1073418091

const val SL_E_NOT_GENUINE: Int = -1073417728

const val SL_E_EDITION_MISMATCHED: Int = -1073417712

const val SL_E_HWID_CHANGED: Int = -1073417711

const val SL_E_OEM_KEY_EDITION_MISMATCH: Int = -1073417710

const val SL_E_NO_PRODUCT_KEY_FOUND: Int = -1073417709

const val SL_E_DOWNLEVEL_SETUP_KEY: Int = -1073417708

const val SL_E_BIOS_KEY: Int = -1073417707

const val SL_E_TKA_CHALLENGE_EXPIRED: Int = -1073417471

const val SL_E_TKA_SILENT_ACTIVATION_FAILURE: Int = -1073417470

const val SL_E_TKA_INVALID_CERT_CHAIN: Int = -1073417469

const val SL_E_TKA_GRANT_NOT_FOUND: Int = -1073417468

const val SL_E_TKA_CERT_NOT_FOUND: Int = -1073417467

const val SL_E_TKA_INVALID_SKU_ID: Int = -1073417466

const val SL_E_TKA_INVALID_BLOB: Int = -1073417465

const val SL_E_TKA_TAMPERED_CERT_CHAIN: Int = -1073417464

const val SL_E_TKA_CHALLENGE_MISMATCH: Int = -1073417463

const val SL_E_TKA_INVALID_CERTIFICATE: Int = -1073417462

const val SL_E_TKA_INVALID_SMARTCARD: Int = -1073417461

const val SL_E_TKA_FAILED_GRANT_PARSING: Int = -1073417460

const val SL_E_TKA_INVALID_THUMBPRINT: Int = -1073417459

const val SL_E_TKA_THUMBPRINT_CERT_NOT_FOUND: Int = -1073417458

const val SL_E_TKA_CRITERIA_MISMATCH: Int = -1073417457

const val SL_E_TKA_TPID_MISMATCH: Int = -1073417456

const val SL_E_TKA_SOFT_CERT_DISALLOWED: Int = -1073417455

const val SL_E_TKA_SOFT_CERT_INVALID: Int = -1073417454

const val SL_E_TKA_CERT_CNG_NOT_AVAILABLE: Int = -1073417453

const val SL_I_STORE_BASED_ACTIVATION: Int = 1074066433

const val E_RM_UNKNOWN_ERROR: Int = -1073415165

const val SL_I_TIMEBASED_VALIDITY_PERIOD: Int = 1074068484

const val SL_I_PERPETUAL_OOB_GRACE_PERIOD: Int = 1074068485

const val SL_I_TIMEBASED_EXTENDED_GRACE_PERIOD: Int = 1074068486

const val SL_E_VALIDITY_PERIOD_EXPIRED: Int = -1073415161

const val SL_E_IA_THROTTLE_LIMIT_EXCEEDED: Int = -1073414912

const val SL_E_IA_INVALID_VIRTUALIZATION_PLATFORM: Int = -1073414911

const val SL_E_IA_PARENT_PARTITION_NOT_ACTIVATED: Int = -1073414910

const val SL_E_IA_ID_MISMATCH: Int = -1073414909

const val SL_E_IA_MACHINE_NOT_BOUND: Int = -1073414908

const val SL_E_TAMPER_RECOVERY_REQUIRES_ACTIVATION: Int = -1073414656

const val SL_REMAPPING_SP_PUB_GENERAL_NOT_INITIALIZED: Int = -1073426175

const val SL_REMAPPING_SP_STATUS_SYSTEM_TIME_SKEWED: Int = -2147167998

const val SL_REMAPPING_SP_STATUS_GENERIC_FAILURE: Int = -1073426173

const val SL_REMAPPING_SP_STATUS_INVALIDARG: Int = -1073426172

const val SL_REMAPPING_SP_STATUS_ALREADY_EXISTS: Int = -1073426171

const val SL_REMAPPING_SP_STATUS_INSUFFICIENT_BUFFER: Int = -1073426169

const val SL_REMAPPING_SP_STATUS_INVALIDDATA: Int = -1073426168

const val SL_REMAPPING_SP_STATUS_INVALID_SPAPI_CALL: Int = -1073426167

const val SL_REMAPPING_SP_STATUS_INVALID_SPAPI_VERSION: Int = -1073426166

const val SL_REMAPPING_SP_STATUS_DEBUGGER_DETECTED: Int = -2147167989

const val SL_REMAPPING_SP_STATUS_NO_MORE_DATA: Int = -1073426164

const val SL_REMAPPING_SP_PUB_CRYPTO_INVALID_KEYLENGTH: Int = -1073425919

const val SL_REMAPPING_SP_PUB_CRYPTO_INVALID_BLOCKLENGTH: Int = -1073425918

const val SL_REMAPPING_SP_PUB_CRYPTO_INVALID_CIPHER: Int = -1073425917

const val SL_REMAPPING_SP_PUB_CRYPTO_INVALID_CIPHERMODE: Int = -1073425916

const val SL_REMAPPING_SP_PUB_CRYPTO_UNKNOWN_PROVIDERID: Int = -1073425915

const val SL_REMAPPING_SP_PUB_CRYPTO_UNKNOWN_KEYID: Int = -1073425914

const val SL_REMAPPING_SP_PUB_CRYPTO_UNKNOWN_HASHID: Int = -1073425913

const val SL_REMAPPING_SP_PUB_CRYPTO_UNKNOWN_ATTRIBUTEID: Int = -1073425912

const val SL_REMAPPING_SP_PUB_CRYPTO_HASH_FINALIZED: Int = -1073425911

const val SL_REMAPPING_SP_PUB_CRYPTO_KEY_NOT_AVAILABLE: Int = -1073425910

const val SL_REMAPPING_SP_PUB_CRYPTO_KEY_NOT_FOUND: Int = -1073425909

const val SL_REMAPPING_SP_PUB_CRYPTO_NOT_BLOCK_ALIGNED: Int = -1073425908

const val SL_REMAPPING_SP_PUB_CRYPTO_INVALID_SIGNATURELENGTH: Int = -1073425907

const val SL_REMAPPING_SP_PUB_CRYPTO_INVALID_SIGNATURE: Int = -1073425906

const val SL_REMAPPING_SP_PUB_CRYPTO_INVALID_BLOCK: Int = -1073425905

const val SL_REMAPPING_SP_PUB_CRYPTO_INVALID_FORMAT: Int = -1073425904

const val SL_REMAPPING_SP_PUB_CRYPTO_INVALID_PADDING: Int = -1073425903

const val SL_REMAPPING_SP_PUB_TS_TAMPERED: Int = -1073425663

const val SL_REMAPPING_SP_PUB_TS_REARMED: Int = -1073425662

const val SL_REMAPPING_SP_PUB_TS_RECREATED: Int = -1073425661

const val SL_REMAPPING_SP_PUB_TS_ENTRY_KEY_NOT_FOUND: Int = -1073425660

const val SL_REMAPPING_SP_PUB_TS_ENTRY_KEY_ALREADY_EXISTS: Int = -1073425659

const val SL_REMAPPING_SP_PUB_TS_ENTRY_KEY_SIZE_TOO_BIG: Int = -1073425658

const val SL_REMAPPING_SP_PUB_TS_MAX_REARM_REACHED: Int = -1073425657

const val SL_REMAPPING_SP_PUB_TS_DATA_SIZE_TOO_BIG: Int = -1073425656

const val SL_REMAPPING_SP_PUB_TS_INVALID_HW_BINDING: Int = -1073425655

const val SL_REMAPPING_SP_PUB_TIMER_ALREADY_EXISTS: Int = -1073425654

const val SL_REMAPPING_SP_PUB_TIMER_NOT_FOUND: Int = -1073425653

const val SL_REMAPPING_SP_PUB_TIMER_EXPIRED: Int = -1073425652

const val SL_REMAPPING_SP_PUB_TIMER_NAME_SIZE_TOO_BIG: Int = -1073425651

const val SL_REMAPPING_SP_PUB_TS_FULL: Int = -1073425650

const val SL_REMAPPING_SP_PUB_TRUSTED_TIME_OK: Int = 1074057999

const val SL_REMAPPING_SP_PUB_TS_ENTRY_READ_ONLY: Int = -1073425648

const val SL_REMAPPING_SP_PUB_TIMER_READ_ONLY: Int = -1073425647

const val SL_REMAPPING_SP_PUB_TS_ATTRIBUTE_READ_ONLY: Int = -1073425646

const val SL_REMAPPING_SP_PUB_TS_ATTRIBUTE_NOT_FOUND: Int = -1073425645

const val SL_REMAPPING_SP_PUB_TS_ACCESS_DENIED: Int = -1073425644

const val SL_REMAPPING_SP_PUB_TS_NAMESPACE_NOT_FOUND: Int = -1073425643

const val SL_REMAPPING_SP_PUB_TS_NAMESPACE_IN_USE: Int = -1073425642

const val SL_REMAPPING_SP_PUB_TS_TAMPERED_BREADCRUMB_LOAD_INVALID: Int = -1073425641

const val SL_REMAPPING_SP_PUB_TS_TAMPERED_BREADCRUMB_GENERATION: Int = -1073425640

const val SL_REMAPPING_SP_PUB_TS_TAMPERED_INVALID_DATA: Int = -1073425639

const val SL_REMAPPING_SP_PUB_TS_TAMPERED_NO_DATA: Int = -1073425638

const val SL_REMAPPING_SP_PUB_TS_TAMPERED_DATA_BREADCRUMB_MISMATCH: Int = -1073425637

const val SL_REMAPPING_SP_PUB_TS_TAMPERED_DATA_VERSION_MISMATCH: Int = -1073425636

const val SL_REMAPPING_SP_PUB_TAMPER_MODULE_AUTHENTICATION: Int = -1073425407

const val SL_REMAPPING_SP_PUB_TAMPER_SECURITY_PROCESSOR_PATCHED: Int = -1073425406

const val SL_REMAPPING_SP_PUB_KM_CACHE_TAMPER: Int = -1073425151

const val SL_REMAPPING_SP_PUB_KM_CACHE_TAMPER_RESTORE_FAILED: Int = -1073425150

const val SL_REMAPPING_SP_PUB_KM_CACHE_IDENTICAL: Int = 1074058753

const val SL_REMAPPING_SP_PUB_KM_CACHE_POLICY_CHANGED: Int = 1074058754

const val SL_REMAPPING_SP_STATUS_PUSHKEY_CONFLICT: Int = -1073424639

const val SL_REMAPPING_SP_PUB_PROXY_SOFT_TAMPER: Int = -1073424638

const val SL_REMAPPING_SP_PUB_API_INVALID_LICENSE: Int = -1073426432

const val SL_REMAPPING_SP_PUB_API_INVALID_ALGORITHM_TYPE: Int = -1073426423

const val SL_REMAPPING_SP_PUB_API_TOO_MANY_LOADED_ENVIRONMENTS: Int = -1073426420

const val SL_REMAPPING_SP_PUB_API_BAD_GET_INFO_QUERY: Int = -1073426414

const val SL_REMAPPING_SP_PUB_API_INVALID_HANDLE: Int = -1073426388

const val SL_REMAPPING_SP_PUB_API_INVALID_KEY_LENGTH: Int = -1073426347

const val SL_REMAPPING_SP_PUB_API_NO_AES_PROVIDER: Int = -1073426317

const val SL_REMAPPING_SP_PUB_API_HANDLE_NOT_COMMITED: Int = -1073426303

const val SL_REMAPPING_MDOLLAR_PRODUCT_KEY_OUT_OF_RANGE: Int = -2143313819

const val SL_REMAPPING_MDOLLAR_INVALID_BINDING: Int = -2143313818

const val SL_REMAPPING_MDOLLAR_PRODUCT_KEY_BLOCKED: Int = -2143313817

const val SL_REMAPPING_MDOLLAR_INVALID_PRODUCT_KEY: Int = -2143313816

const val SL_REMAPPING_MDOLLAR_UNSUPPORTED_PRODUCT_KEY: Int = -2143313812

const val SL_REMAPPING_MDOLLAR_MAXIMUM_UNLOCK_EXCEEDED: Int = -2143313807

const val SL_REMAPPING_MDOLLAR_INVALID_PRODUCT_DATA_ID: Int = -2143313805

const val SL_REMAPPING_MDOLLAR_INVALID_PRODUCT_DATA: Int = -2143313804

const val SL_REMAPPING_MDOLLAR_INVALID_ACTCONFIG_ID: Int = -2143313802

const val SL_REMAPPING_MDOLLAR_INVALID_PRODUCT_KEY_LENGTH: Int = -2143313801

const val SL_REMAPPING_MDOLLAR_INVALID_PRODUCT_KEY_FORMAT: Int = -2143313800

const val SL_REMAPPING_MDOLLAR_INVALID_BINDING_URI: Int = -2143313798

const val SL_REMAPPING_MDOLLAR_INVALID_ARGUMENT: Int = -2143313795

const val SL_REMAPPING_MDOLLAR_DMAK_LIMIT_EXCEEDED: Int = -2143313793

const val SL_REMAPPING_MDOLLAR_DMAK_EXTENSION_LIMIT_EXCEEDED: Int = -2143313792

const val SL_REMAPPING_MDOLLAR_OEM_SLP_COA0: Int = -2143313789

const val SL_REMAPPING_MDOLLAR_CIDIID_INVALID_VERSION: Int = -2143313779

const val SL_REMAPPING_MDOLLAR_CIDIID_INVALID_DATA: Int = -2143313778

const val SL_REMAPPING_MDOLLAR_CIDIID_INVALID_DATA_LENGTH: Int = -2143313777

const val SL_REMAPPING_MDOLLAR_CIDIID_INVALID_CHECK_DIGITS: Int = -2143313776

const val SL_REMAPPING_MDOLLAR_TIMEBASED_ACTIVATION_BEFORE_START_DATE: Int = -2143313769

const val SL_REMAPPING_MDOLLAR_TIMEBASED_ACTIVATION_AFTER_END_DATE: Int = -2143313768

const val SL_REMAPPING_MDOLLAR_TIMEBASED_ACTIVATION_NOT_AVAILABLE: Int = -2143313767

const val SL_REMAPPING_MDOLLAR_TIMEBASED_PRODUCT_KEY_NOT_CONFIGURED: Int = -2143313766

const val SL_REMAPPING_MDOLLAR_NO_RULES_TO_ACTIVATE: Int = -2143313720

const val SL_REMAPPING_MDOLLAR_PRODUCT_KEY_BLOCKED_IPLOCATION: Int = -2143313717

const val SL_REMAPPING_MDOLLAR_DIGITALMARKER_INVALID_BINDING: Int = -2143313709

const val SL_REMAPPING_MDOLLAR_DIGITALMARKER_BINDING_NOT_CONFIGURED: Int = -2143313708

const val SL_REMAPPING_MDOLLAR_ROT_OVERRIDE_LIMIT_REACHED: Int = -2143313707

const val SL_REMAPPING_MDOLLAR_DMAK_OVERRIDE_LIMIT_REACHED: Int = -2143313706

const val SL_REMAPPING_MDOLLAR_FREE_OFFER_EXPIRED: Int = -2143312896

const val SL_REMAPPING_MDOLLAR_OSR_DONOR_HWID_NO_ENTITLEMENT: Int = -2143310920

const val SL_REMAPPING_MDOLLAR_OSR_GENERIC_ERROR: Int = -2143310919

const val SL_REMAPPING_MDOLLAR_OSR_NO_ASSOCIATION: Int = -2143310918

const val SL_REMAPPING_MDOLLAR_OSR_NOT_ADMIN: Int = -2143310917

const val SL_REMAPPING_MDOLLAR_OSR_USER_THROTTLED: Int = -2143310916

const val SL_REMAPPING_MDOLLAR_OSR_LICENSE_THROTTLED: Int = -2143310915

const val SL_REMAPPING_MDOLLAR_OSR_DEVICE_THROTTLED: Int = -2143310914

const val SL_REMAPPING_MDOLLAR_OSR_GP_DISABLED: Int = -2143310913

const val SL_REMAPPING_MDOLLAR_OSR_HARDWARE_BLOCKED: Int = -2143310912

const val SL_REMAPPING_MDOLLAR_OSR_USER_BLOCKED: Int = -2143310911

const val SL_REMAPPING_MDOLLAR_OSR_LICENSE_BLOCKED: Int = -2143310910

const val SL_REMAPPING_MDOLLAR_OSR_DEVICE_BLOCKED: Int = -2143310909

val WINDOWS_SLID: CValue<GUID> get() = guidOf(0x55c92734u, 0xd682u, 0x4d71u, 0x983ed6ec3f16059fuL)

const val WDIGEST_SP_NAME_A: String = "WDigest"

const val WDIGEST_SP_NAME_W: String = "WDigest"

const val WDIGEST_SP_NAME: String = "WDigest"

fun RtlGenRandom(RandomBuffer: CPointer<*>?, RandomBufferLength: UInt): UByte = proc(procs, 0, "ADVAPI32.dll", "RtlGenRandom").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(RandomBuffer), RandomBufferLength.toInt()).toUByte()

fun RtlGenRandom(RandomBuffer: CValuesRef<*>?, RandomBufferLength: UInt): UByte = memScoped { RtlGenRandom(RandomBuffer?.getPointer(this), RandomBufferLength) }

fun RtlEncryptMemory(Memory: CPointer<*>?, MemorySize: UInt, OptionFlags: UInt): Int = proc(procs, 1, "ADVAPI32.dll", "RtlEncryptMemory").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(Memory), MemorySize.toInt(), OptionFlags.toInt())

fun RtlEncryptMemory(Memory: CValuesRef<*>?, MemorySize: UInt, OptionFlags: UInt): Int = memScoped { RtlEncryptMemory(Memory?.getPointer(this), MemorySize, OptionFlags) }

fun RtlDecryptMemory(Memory: CPointer<*>?, MemorySize: UInt, OptionFlags: UInt): Int = proc(procs, 2, "ADVAPI32.dll", "RtlDecryptMemory").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(Memory), MemorySize.toInt(), OptionFlags.toInt())

fun RtlDecryptMemory(Memory: CValuesRef<*>?, MemorySize: UInt, OptionFlags: UInt): Int = memScoped { RtlDecryptMemory(Memory?.getPointer(this), MemorySize, OptionFlags) }

fun LsaRegisterLogonProcess(LogonProcessName: CPointer<*>?, LsaHandle: CPointer<*>?, SecurityMode: CPointer<*>?): Int = proc(procs, 3, "SECUR32.dll", "LsaRegisterLogonProcess").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(LogonProcessName), address(LsaHandle), address(SecurityMode))

fun LsaRegisterLogonProcess(LogonProcessName: CValuesRef<*>?, LsaHandle: CValuesRef<*>?, SecurityMode: CValuesRef<*>?): Int = memScoped { LsaRegisterLogonProcess(LogonProcessName?.getPointer(this), LsaHandle?.getPointer(this), SecurityMode?.getPointer(this)) }

fun LsaLogonUser(LsaHandle: CPointer<*>?, OriginName: CPointer<*>?, LogonType: Int, AuthenticationPackage: UInt, AuthenticationInformation: CPointer<*>?, AuthenticationInformationLength: UInt, LocalGroups: CPointer<*>?, SourceContext: CPointer<*>?, ProfileBuffer: CPointer<*>?, ProfileBufferLength: CPointer<*>?, LogonId: CPointer<*>?, Token: CPointer<*>?, Quotas: CPointer<*>?, SubStatus: CPointer<*>?): Int = proc(procs, 4, "SECUR32.dll", "LsaLogonUser").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(LsaHandle), address(OriginName), LogonType, AuthenticationPackage.toInt(), address(AuthenticationInformation), AuthenticationInformationLength.toInt(), address(LocalGroups), address(SourceContext), address(ProfileBuffer), address(ProfileBufferLength), address(LogonId), address(Token), address(Quotas), address(SubStatus))

fun LsaLogonUser(LsaHandle: CValuesRef<*>?, OriginName: CValuesRef<*>?, LogonType: Int, AuthenticationPackage: UInt, AuthenticationInformation: CValuesRef<*>?, AuthenticationInformationLength: UInt, LocalGroups: CValuesRef<*>?, SourceContext: CValuesRef<*>?, ProfileBuffer: CValuesRef<*>?, ProfileBufferLength: CValuesRef<*>?, LogonId: CValuesRef<*>?, Token: CValuesRef<*>?, Quotas: CValuesRef<*>?, SubStatus: CValuesRef<*>?): Int = memScoped { LsaLogonUser(LsaHandle?.getPointer(this), OriginName?.getPointer(this), LogonType, AuthenticationPackage, AuthenticationInformation?.getPointer(this), AuthenticationInformationLength, LocalGroups?.getPointer(this), SourceContext?.getPointer(this), ProfileBuffer?.getPointer(this), ProfileBufferLength?.getPointer(this), LogonId?.getPointer(this), Token?.getPointer(this), Quotas?.getPointer(this), SubStatus?.getPointer(this)) }

fun LsaLookupAuthenticationPackage(LsaHandle: CPointer<*>?, PackageName: CPointer<*>?, AuthenticationPackage: CPointer<*>?): Int = proc(procs, 5, "SECUR32.dll", "LsaLookupAuthenticationPackage").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(LsaHandle), address(PackageName), address(AuthenticationPackage))

fun LsaLookupAuthenticationPackage(LsaHandle: CValuesRef<*>?, PackageName: CValuesRef<*>?, AuthenticationPackage: CValuesRef<*>?): Int = memScoped { LsaLookupAuthenticationPackage(LsaHandle?.getPointer(this), PackageName?.getPointer(this), AuthenticationPackage?.getPointer(this)) }

fun LsaFreeReturnBuffer(Buffer: CPointer<*>?): Int = proc(procs, 6, "SECUR32.dll", "LsaFreeReturnBuffer").toCPointer<CFunction<(Long) -> Int>>()!!(address(Buffer))

fun LsaFreeReturnBuffer(Buffer: CValuesRef<*>?): Int = memScoped { LsaFreeReturnBuffer(Buffer?.getPointer(this)) }

fun LsaCallAuthenticationPackage(LsaHandle: CPointer<*>?, AuthenticationPackage: UInt, ProtocolSubmitBuffer: CPointer<*>?, SubmitBufferLength: UInt, ProtocolReturnBuffer: CPointer<*>?, ReturnBufferLength: CPointer<*>?, ProtocolStatus: CPointer<*>?): Int = proc(procs, 7, "SECUR32.dll", "LsaCallAuthenticationPackage").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(LsaHandle), AuthenticationPackage.toInt(), address(ProtocolSubmitBuffer), SubmitBufferLength.toInt(), address(ProtocolReturnBuffer), address(ReturnBufferLength), address(ProtocolStatus))

fun LsaCallAuthenticationPackage(LsaHandle: CValuesRef<*>?, AuthenticationPackage: UInt, ProtocolSubmitBuffer: CValuesRef<*>?, SubmitBufferLength: UInt, ProtocolReturnBuffer: CValuesRef<*>?, ReturnBufferLength: CValuesRef<*>?, ProtocolStatus: CValuesRef<*>?): Int = memScoped { LsaCallAuthenticationPackage(LsaHandle?.getPointer(this), AuthenticationPackage, ProtocolSubmitBuffer?.getPointer(this), SubmitBufferLength, ProtocolReturnBuffer?.getPointer(this), ReturnBufferLength?.getPointer(this), ProtocolStatus?.getPointer(this)) }

fun LsaDeregisterLogonProcess(LsaHandle: CPointer<*>?): Int = proc(procs, 8, "SECUR32.dll", "LsaDeregisterLogonProcess").toCPointer<CFunction<(Long) -> Int>>()!!(address(LsaHandle))

fun LsaDeregisterLogonProcess(LsaHandle: CValuesRef<*>?): Int = memScoped { LsaDeregisterLogonProcess(LsaHandle?.getPointer(this)) }

fun LsaConnectUntrusted(LsaHandle: CPointer<*>?): Int = proc(procs, 9, "SECUR32.dll", "LsaConnectUntrusted").toCPointer<CFunction<(Long) -> Int>>()!!(address(LsaHandle))

fun LsaConnectUntrusted(LsaHandle: CValuesRef<*>?): Int = memScoped { LsaConnectUntrusted(LsaHandle?.getPointer(this)) }

fun LsaFreeMemory(Buffer: CPointer<*>?): Int = proc(procs, 10, "ADVAPI32.dll", "LsaFreeMemory").toCPointer<CFunction<(Long) -> Int>>()!!(address(Buffer))

fun LsaFreeMemory(Buffer: CValuesRef<*>?): Int = memScoped { LsaFreeMemory(Buffer?.getPointer(this)) }

fun LsaClose(ObjectHandle: Long): Int = proc(procs, 11, "ADVAPI32.dll", "LsaClose").toCPointer<CFunction<(Long) -> Int>>()!!(ObjectHandle)

fun LsaEnumerateLogonSessions(LogonSessionCount: CPointer<*>?, LogonSessionList: CPointer<*>?): Int = proc(procs, 12, "SECUR32.dll", "LsaEnumerateLogonSessions").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(LogonSessionCount), address(LogonSessionList))

fun LsaEnumerateLogonSessions(LogonSessionCount: CValuesRef<*>?, LogonSessionList: CValuesRef<*>?): Int = memScoped { LsaEnumerateLogonSessions(LogonSessionCount?.getPointer(this), LogonSessionList?.getPointer(this)) }

fun LsaGetLogonSessionData(LogonId: CPointer<*>?, ppLogonSessionData: CPointer<*>?): Int = proc(procs, 13, "SECUR32.dll", "LsaGetLogonSessionData").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(LogonId), address(ppLogonSessionData))

fun LsaGetLogonSessionData(LogonId: CValuesRef<*>?, ppLogonSessionData: CValuesRef<*>?): Int = memScoped { LsaGetLogonSessionData(LogonId?.getPointer(this), ppLogonSessionData?.getPointer(this)) }

fun LsaOpenPolicy(SystemName: CPointer<*>?, ObjectAttributes: CPointer<*>?, DesiredAccess: UInt, PolicyHandle: CPointer<*>?): Int = proc(procs, 14, "ADVAPI32.dll", "LsaOpenPolicy").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(SystemName), address(ObjectAttributes), DesiredAccess.toInt(), address(PolicyHandle))

fun LsaOpenPolicy(SystemName: CValuesRef<*>?, ObjectAttributes: CValuesRef<*>?, DesiredAccess: UInt, PolicyHandle: CValuesRef<*>?): Int = memScoped { LsaOpenPolicy(SystemName?.getPointer(this), ObjectAttributes?.getPointer(this), DesiredAccess, PolicyHandle?.getPointer(this)) }

fun LsaSetCAPs(CAPDNs: CPointer<*>?, CAPDNCount: UInt, Flags: UInt): Int = proc(procs, 15, "ADVAPI32.dll", "LsaSetCAPs").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(CAPDNs), CAPDNCount.toInt(), Flags.toInt())

fun LsaSetCAPs(CAPDNs: CValuesRef<*>?, CAPDNCount: UInt, Flags: UInt): Int = memScoped { LsaSetCAPs(CAPDNs?.getPointer(this), CAPDNCount, Flags) }

fun LsaGetAppliedCAPIDs(SystemName: CPointer<*>?, CAPIDs: CPointer<*>?, CAPIDCount: CPointer<*>?): Int = proc(procs, 16, "ADVAPI32.dll", "LsaGetAppliedCAPIDs").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(SystemName), address(CAPIDs), address(CAPIDCount))

fun LsaGetAppliedCAPIDs(SystemName: CValuesRef<*>?, CAPIDs: CValuesRef<*>?, CAPIDCount: CValuesRef<*>?): Int = memScoped { LsaGetAppliedCAPIDs(SystemName?.getPointer(this), CAPIDs?.getPointer(this), CAPIDCount?.getPointer(this)) }

fun LsaQueryCAPs(CAPIDs: CPointer<*>?, CAPIDCount: UInt, CAPs: CPointer<*>?, CAPCount: CPointer<*>?): Int = proc(procs, 17, "ADVAPI32.dll", "LsaQueryCAPs").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(CAPIDs), CAPIDCount.toInt(), address(CAPs), address(CAPCount))

fun LsaQueryCAPs(CAPIDs: CValuesRef<*>?, CAPIDCount: UInt, CAPs: CValuesRef<*>?, CAPCount: CValuesRef<*>?): Int = memScoped { LsaQueryCAPs(CAPIDs?.getPointer(this), CAPIDCount, CAPs?.getPointer(this), CAPCount?.getPointer(this)) }

fun LsaQueryInformationPolicy(PolicyHandle: Long, InformationClass: Int, Buffer: CPointer<*>?): Int = proc(procs, 18, "ADVAPI32.dll", "LsaQueryInformationPolicy").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(PolicyHandle, InformationClass, address(Buffer))

fun LsaQueryInformationPolicy(PolicyHandle: Long, InformationClass: Int, Buffer: CValuesRef<*>?): Int = memScoped { LsaQueryInformationPolicy(PolicyHandle, InformationClass, Buffer?.getPointer(this)) }

fun LsaSetInformationPolicy(PolicyHandle: Long, InformationClass: Int, Buffer: CPointer<*>?): Int = proc(procs, 19, "ADVAPI32.dll", "LsaSetInformationPolicy").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(PolicyHandle, InformationClass, address(Buffer))

fun LsaSetInformationPolicy(PolicyHandle: Long, InformationClass: Int, Buffer: CValuesRef<*>?): Int = memScoped { LsaSetInformationPolicy(PolicyHandle, InformationClass, Buffer?.getPointer(this)) }

fun LsaQueryDomainInformationPolicy(PolicyHandle: Long, InformationClass: Int, Buffer: CPointer<*>?): Int = proc(procs, 20, "ADVAPI32.dll", "LsaQueryDomainInformationPolicy").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(PolicyHandle, InformationClass, address(Buffer))

fun LsaQueryDomainInformationPolicy(PolicyHandle: Long, InformationClass: Int, Buffer: CValuesRef<*>?): Int = memScoped { LsaQueryDomainInformationPolicy(PolicyHandle, InformationClass, Buffer?.getPointer(this)) }

fun LsaSetDomainInformationPolicy(PolicyHandle: Long, InformationClass: Int, Buffer: CPointer<*>?): Int = proc(procs, 21, "ADVAPI32.dll", "LsaSetDomainInformationPolicy").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(PolicyHandle, InformationClass, address(Buffer))

fun LsaSetDomainInformationPolicy(PolicyHandle: Long, InformationClass: Int, Buffer: CValuesRef<*>?): Int = memScoped { LsaSetDomainInformationPolicy(PolicyHandle, InformationClass, Buffer?.getPointer(this)) }

fun LsaRegisterPolicyChangeNotification(InformationClass: Int, NotificationEventHandle: CPointer<*>?): Int = proc(procs, 22, "SECUR32.dll", "LsaRegisterPolicyChangeNotification").toCPointer<CFunction<(Int, Long) -> Int>>()!!(InformationClass, address(NotificationEventHandle))

fun LsaRegisterPolicyChangeNotification(InformationClass: Int, NotificationEventHandle: CValuesRef<*>?): Int = memScoped { LsaRegisterPolicyChangeNotification(InformationClass, NotificationEventHandle?.getPointer(this)) }

fun LsaUnregisterPolicyChangeNotification(InformationClass: Int, NotificationEventHandle: CPointer<*>?): Int = proc(procs, 23, "SECUR32.dll", "LsaUnregisterPolicyChangeNotification").toCPointer<CFunction<(Int, Long) -> Int>>()!!(InformationClass, address(NotificationEventHandle))

fun LsaUnregisterPolicyChangeNotification(InformationClass: Int, NotificationEventHandle: CValuesRef<*>?): Int = memScoped { LsaUnregisterPolicyChangeNotification(InformationClass, NotificationEventHandle?.getPointer(this)) }

fun LsaEnumerateTrustedDomains(PolicyHandle: Long, EnumerationContext: CPointer<*>?, Buffer: CPointer<*>?, PreferedMaximumLength: UInt, CountReturned: CPointer<*>?): Int = proc(procs, 24, "ADVAPI32.dll", "LsaEnumerateTrustedDomains").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(PolicyHandle, address(EnumerationContext), address(Buffer), PreferedMaximumLength.toInt(), address(CountReturned))

fun LsaEnumerateTrustedDomains(PolicyHandle: Long, EnumerationContext: CValuesRef<*>?, Buffer: CValuesRef<*>?, PreferedMaximumLength: UInt, CountReturned: CValuesRef<*>?): Int = memScoped { LsaEnumerateTrustedDomains(PolicyHandle, EnumerationContext?.getPointer(this), Buffer?.getPointer(this), PreferedMaximumLength, CountReturned?.getPointer(this)) }

fun LsaLookupNames(PolicyHandle: Long, Count: UInt, Names: CPointer<*>?, ReferencedDomains: CPointer<*>?, Sids: CPointer<*>?): Int = proc(procs, 25, "ADVAPI32.dll", "LsaLookupNames").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(PolicyHandle, Count.toInt(), address(Names), address(ReferencedDomains), address(Sids))

fun LsaLookupNames(PolicyHandle: Long, Count: UInt, Names: CValuesRef<*>?, ReferencedDomains: CValuesRef<*>?, Sids: CValuesRef<*>?): Int = memScoped { LsaLookupNames(PolicyHandle, Count, Names?.getPointer(this), ReferencedDomains?.getPointer(this), Sids?.getPointer(this)) }

fun LsaLookupNames2(PolicyHandle: Long, Flags: UInt, Count: UInt, Names: CPointer<*>?, ReferencedDomains: CPointer<*>?, Sids: CPointer<*>?): Int = proc(procs, 26, "ADVAPI32.dll", "LsaLookupNames2").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(PolicyHandle, Flags.toInt(), Count.toInt(), address(Names), address(ReferencedDomains), address(Sids))

fun LsaLookupNames2(PolicyHandle: Long, Flags: UInt, Count: UInt, Names: CValuesRef<*>?, ReferencedDomains: CValuesRef<*>?, Sids: CValuesRef<*>?): Int = memScoped { LsaLookupNames2(PolicyHandle, Flags, Count, Names?.getPointer(this), ReferencedDomains?.getPointer(this), Sids?.getPointer(this)) }

fun LsaLookupSids(PolicyHandle: Long, Count: UInt, Sids: CPointer<*>?, ReferencedDomains: CPointer<*>?, Names: CPointer<*>?): Int = proc(procs, 27, "ADVAPI32.dll", "LsaLookupSids").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(PolicyHandle, Count.toInt(), address(Sids), address(ReferencedDomains), address(Names))

fun LsaLookupSids(PolicyHandle: Long, Count: UInt, Sids: CValuesRef<*>?, ReferencedDomains: CValuesRef<*>?, Names: CValuesRef<*>?): Int = memScoped { LsaLookupSids(PolicyHandle, Count, Sids?.getPointer(this), ReferencedDomains?.getPointer(this), Names?.getPointer(this)) }

fun LsaLookupSids2(PolicyHandle: Long, LookupOptions: UInt, Count: UInt, Sids: CPointer<*>?, ReferencedDomains: CPointer<*>?, Names: CPointer<*>?): Int = proc(procs, 28, "ADVAPI32.dll", "LsaLookupSids2").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(PolicyHandle, LookupOptions.toInt(), Count.toInt(), address(Sids), address(ReferencedDomains), address(Names))

fun LsaLookupSids2(PolicyHandle: Long, LookupOptions: UInt, Count: UInt, Sids: CValuesRef<*>?, ReferencedDomains: CValuesRef<*>?, Names: CValuesRef<*>?): Int = memScoped { LsaLookupSids2(PolicyHandle, LookupOptions, Count, Sids?.getPointer(this), ReferencedDomains?.getPointer(this), Names?.getPointer(this)) }

fun LsaEnumerateAccountsWithUserRight(PolicyHandle: Long, UserRight: CPointer<*>?, Buffer: CPointer<*>?, CountReturned: CPointer<*>?): Int = proc(procs, 29, "ADVAPI32.dll", "LsaEnumerateAccountsWithUserRight").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(PolicyHandle, address(UserRight), address(Buffer), address(CountReturned))

fun LsaEnumerateAccountsWithUserRight(PolicyHandle: Long, UserRight: CValuesRef<*>?, Buffer: CValuesRef<*>?, CountReturned: CValuesRef<*>?): Int = memScoped { LsaEnumerateAccountsWithUserRight(PolicyHandle, UserRight?.getPointer(this), Buffer?.getPointer(this), CountReturned?.getPointer(this)) }

fun LsaEnumerateAccountRights(PolicyHandle: Long, AccountSid: CPointer<*>?, UserRights: CPointer<*>?, CountOfRights: CPointer<*>?): Int = proc(procs, 30, "ADVAPI32.dll", "LsaEnumerateAccountRights").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(PolicyHandle, address(AccountSid), address(UserRights), address(CountOfRights))

fun LsaEnumerateAccountRights(PolicyHandle: Long, AccountSid: CValuesRef<*>?, UserRights: CValuesRef<*>?, CountOfRights: CValuesRef<*>?): Int = memScoped { LsaEnumerateAccountRights(PolicyHandle, AccountSid?.getPointer(this), UserRights?.getPointer(this), CountOfRights?.getPointer(this)) }

fun LsaAddAccountRights(PolicyHandle: Long, AccountSid: CPointer<*>?, UserRights: CPointer<*>?, CountOfRights: UInt): Int = proc(procs, 31, "ADVAPI32.dll", "LsaAddAccountRights").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(PolicyHandle, address(AccountSid), address(UserRights), CountOfRights.toInt())

fun LsaAddAccountRights(PolicyHandle: Long, AccountSid: CValuesRef<*>?, UserRights: CValuesRef<*>?, CountOfRights: UInt): Int = memScoped { LsaAddAccountRights(PolicyHandle, AccountSid?.getPointer(this), UserRights?.getPointer(this), CountOfRights) }

fun LsaRemoveAccountRights(PolicyHandle: Long, AccountSid: CPointer<*>?, AllRights: UByte, UserRights: CPointer<*>?, CountOfRights: UInt): Int = proc(procs, 32, "ADVAPI32.dll", "LsaRemoveAccountRights").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(PolicyHandle, address(AccountSid), AllRights.toInt(), address(UserRights), CountOfRights.toInt())

fun LsaRemoveAccountRights(PolicyHandle: Long, AccountSid: CValuesRef<*>?, AllRights: UByte, UserRights: CValuesRef<*>?, CountOfRights: UInt): Int = memScoped { LsaRemoveAccountRights(PolicyHandle, AccountSid?.getPointer(this), AllRights, UserRights?.getPointer(this), CountOfRights) }

fun LsaOpenTrustedDomainByName(PolicyHandle: Long, TrustedDomainName: CPointer<*>?, DesiredAccess: UInt, TrustedDomainHandle: CPointer<*>?): Int = proc(procs, 33, "ADVAPI32.dll", "LsaOpenTrustedDomainByName").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(PolicyHandle, address(TrustedDomainName), DesiredAccess.toInt(), address(TrustedDomainHandle))

fun LsaOpenTrustedDomainByName(PolicyHandle: Long, TrustedDomainName: CValuesRef<*>?, DesiredAccess: UInt, TrustedDomainHandle: CValuesRef<*>?): Int = memScoped { LsaOpenTrustedDomainByName(PolicyHandle, TrustedDomainName?.getPointer(this), DesiredAccess, TrustedDomainHandle?.getPointer(this)) }

fun LsaQueryTrustedDomainInfo(PolicyHandle: Long, TrustedDomainSid: CPointer<*>?, InformationClass: Int, Buffer: CPointer<*>?): Int = proc(procs, 34, "ADVAPI32.dll", "LsaQueryTrustedDomainInfo").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(PolicyHandle, address(TrustedDomainSid), InformationClass, address(Buffer))

fun LsaQueryTrustedDomainInfo(PolicyHandle: Long, TrustedDomainSid: CValuesRef<*>?, InformationClass: Int, Buffer: CValuesRef<*>?): Int = memScoped { LsaQueryTrustedDomainInfo(PolicyHandle, TrustedDomainSid?.getPointer(this), InformationClass, Buffer?.getPointer(this)) }

fun LsaSetTrustedDomainInformation(PolicyHandle: Long, TrustedDomainSid: CPointer<*>?, InformationClass: Int, Buffer: CPointer<*>?): Int = proc(procs, 35, "ADVAPI32.dll", "LsaSetTrustedDomainInformation").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(PolicyHandle, address(TrustedDomainSid), InformationClass, address(Buffer))

fun LsaSetTrustedDomainInformation(PolicyHandle: Long, TrustedDomainSid: CValuesRef<*>?, InformationClass: Int, Buffer: CValuesRef<*>?): Int = memScoped { LsaSetTrustedDomainInformation(PolicyHandle, TrustedDomainSid?.getPointer(this), InformationClass, Buffer?.getPointer(this)) }

fun LsaDeleteTrustedDomain(PolicyHandle: Long, TrustedDomainSid: CPointer<*>?): Int = proc(procs, 36, "ADVAPI32.dll", "LsaDeleteTrustedDomain").toCPointer<CFunction<(Long, Long) -> Int>>()!!(PolicyHandle, address(TrustedDomainSid))

fun LsaDeleteTrustedDomain(PolicyHandle: Long, TrustedDomainSid: CValuesRef<*>?): Int = memScoped { LsaDeleteTrustedDomain(PolicyHandle, TrustedDomainSid?.getPointer(this)) }

fun LsaQueryTrustedDomainInfoByName(PolicyHandle: Long, TrustedDomainName: CPointer<*>?, InformationClass: Int, Buffer: CPointer<*>?): Int = proc(procs, 37, "ADVAPI32.dll", "LsaQueryTrustedDomainInfoByName").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(PolicyHandle, address(TrustedDomainName), InformationClass, address(Buffer))

fun LsaQueryTrustedDomainInfoByName(PolicyHandle: Long, TrustedDomainName: CValuesRef<*>?, InformationClass: Int, Buffer: CValuesRef<*>?): Int = memScoped { LsaQueryTrustedDomainInfoByName(PolicyHandle, TrustedDomainName?.getPointer(this), InformationClass, Buffer?.getPointer(this)) }

fun LsaSetTrustedDomainInfoByName(PolicyHandle: Long, TrustedDomainName: CPointer<*>?, InformationClass: Int, Buffer: CPointer<*>?): Int = proc(procs, 38, "ADVAPI32.dll", "LsaSetTrustedDomainInfoByName").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(PolicyHandle, address(TrustedDomainName), InformationClass, address(Buffer))

fun LsaSetTrustedDomainInfoByName(PolicyHandle: Long, TrustedDomainName: CValuesRef<*>?, InformationClass: Int, Buffer: CValuesRef<*>?): Int = memScoped { LsaSetTrustedDomainInfoByName(PolicyHandle, TrustedDomainName?.getPointer(this), InformationClass, Buffer?.getPointer(this)) }

fun LsaEnumerateTrustedDomainsEx(PolicyHandle: Long, EnumerationContext: CPointer<*>?, Buffer: CPointer<*>?, PreferedMaximumLength: UInt, CountReturned: CPointer<*>?): Int = proc(procs, 39, "ADVAPI32.dll", "LsaEnumerateTrustedDomainsEx").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(PolicyHandle, address(EnumerationContext), address(Buffer), PreferedMaximumLength.toInt(), address(CountReturned))

fun LsaEnumerateTrustedDomainsEx(PolicyHandle: Long, EnumerationContext: CValuesRef<*>?, Buffer: CValuesRef<*>?, PreferedMaximumLength: UInt, CountReturned: CValuesRef<*>?): Int = memScoped { LsaEnumerateTrustedDomainsEx(PolicyHandle, EnumerationContext?.getPointer(this), Buffer?.getPointer(this), PreferedMaximumLength, CountReturned?.getPointer(this)) }

fun LsaCreateTrustedDomainEx(PolicyHandle: Long, TrustedDomainInformation: CPointer<*>?, AuthenticationInformation: CPointer<*>?, DesiredAccess: UInt, TrustedDomainHandle: CPointer<*>?): Int = proc(procs, 40, "ADVAPI32.dll", "LsaCreateTrustedDomainEx").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(PolicyHandle, address(TrustedDomainInformation), address(AuthenticationInformation), DesiredAccess.toInt(), address(TrustedDomainHandle))

fun LsaCreateTrustedDomainEx(PolicyHandle: Long, TrustedDomainInformation: CValuesRef<*>?, AuthenticationInformation: CValuesRef<*>?, DesiredAccess: UInt, TrustedDomainHandle: CValuesRef<*>?): Int = memScoped { LsaCreateTrustedDomainEx(PolicyHandle, TrustedDomainInformation?.getPointer(this), AuthenticationInformation?.getPointer(this), DesiredAccess, TrustedDomainHandle?.getPointer(this)) }

fun LsaQueryForestTrustInformation(PolicyHandle: Long, TrustedDomainName: CPointer<*>?, ForestTrustInfo: CPointer<*>?): Int = proc(procs, 41, "ADVAPI32.dll", "LsaQueryForestTrustInformation").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(PolicyHandle, address(TrustedDomainName), address(ForestTrustInfo))

fun LsaQueryForestTrustInformation(PolicyHandle: Long, TrustedDomainName: CValuesRef<*>?, ForestTrustInfo: CValuesRef<*>?): Int = memScoped { LsaQueryForestTrustInformation(PolicyHandle, TrustedDomainName?.getPointer(this), ForestTrustInfo?.getPointer(this)) }

fun LsaSetForestTrustInformation(PolicyHandle: Long, TrustedDomainName: CPointer<*>?, ForestTrustInfo: CPointer<*>?, CheckOnly: UByte, CollisionInfo: CPointer<*>?): Int = proc(procs, 42, "ADVAPI32.dll", "LsaSetForestTrustInformation").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(PolicyHandle, address(TrustedDomainName), address(ForestTrustInfo), CheckOnly.toInt(), address(CollisionInfo))

fun LsaSetForestTrustInformation(PolicyHandle: Long, TrustedDomainName: CValuesRef<*>?, ForestTrustInfo: CValuesRef<*>?, CheckOnly: UByte, CollisionInfo: CValuesRef<*>?): Int = memScoped { LsaSetForestTrustInformation(PolicyHandle, TrustedDomainName?.getPointer(this), ForestTrustInfo?.getPointer(this), CheckOnly, CollisionInfo?.getPointer(this)) }

fun LsaStorePrivateData(PolicyHandle: Long, KeyName: CPointer<*>?, PrivateData: CPointer<*>?): Int = proc(procs, 43, "ADVAPI32.dll", "LsaStorePrivateData").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(PolicyHandle, address(KeyName), address(PrivateData))

fun LsaStorePrivateData(PolicyHandle: Long, KeyName: CValuesRef<*>?, PrivateData: CValuesRef<*>?): Int = memScoped { LsaStorePrivateData(PolicyHandle, KeyName?.getPointer(this), PrivateData?.getPointer(this)) }

fun LsaRetrievePrivateData(PolicyHandle: Long, KeyName: CPointer<*>?, PrivateData: CPointer<*>?): Int = proc(procs, 44, "ADVAPI32.dll", "LsaRetrievePrivateData").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(PolicyHandle, address(KeyName), address(PrivateData))

fun LsaRetrievePrivateData(PolicyHandle: Long, KeyName: CValuesRef<*>?, PrivateData: CValuesRef<*>?): Int = memScoped { LsaRetrievePrivateData(PolicyHandle, KeyName?.getPointer(this), PrivateData?.getPointer(this)) }

fun LsaNtStatusToWinError(Status: Int): UInt = proc(procs, 45, "ADVAPI32.dll", "LsaNtStatusToWinError").toCPointer<CFunction<(Int) -> Int>>()!!(Status).toUInt()

fun LsaQueryForestTrustInformation2(PolicyHandle: Long, TrustedDomainName: CPointer<*>?, HighestRecordType: Int, ForestTrustInfo: CPointer<*>?): Int = proc(procs, 46, "ADVAPI32.dll", "LsaQueryForestTrustInformation2").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(PolicyHandle, address(TrustedDomainName), HighestRecordType, address(ForestTrustInfo))

fun LsaQueryForestTrustInformation2(PolicyHandle: Long, TrustedDomainName: CValuesRef<*>?, HighestRecordType: Int, ForestTrustInfo: CValuesRef<*>?): Int = memScoped { LsaQueryForestTrustInformation2(PolicyHandle, TrustedDomainName?.getPointer(this), HighestRecordType, ForestTrustInfo?.getPointer(this)) }

fun LsaSetForestTrustInformation2(PolicyHandle: Long, TrustedDomainName: CPointer<*>?, HighestRecordType: Int, ForestTrustInfo: CPointer<*>?, CheckOnly: UByte, CollisionInfo: CPointer<*>?): Int = proc(procs, 47, "ADVAPI32.dll", "LsaSetForestTrustInformation2").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(PolicyHandle, address(TrustedDomainName), HighestRecordType, address(ForestTrustInfo), CheckOnly.toInt(), address(CollisionInfo))

fun LsaSetForestTrustInformation2(PolicyHandle: Long, TrustedDomainName: CValuesRef<*>?, HighestRecordType: Int, ForestTrustInfo: CValuesRef<*>?, CheckOnly: UByte, CollisionInfo: CValuesRef<*>?): Int = memScoped { LsaSetForestTrustInformation2(PolicyHandle, TrustedDomainName?.getPointer(this), HighestRecordType, ForestTrustInfo?.getPointer(this), CheckOnly, CollisionInfo?.getPointer(this)) }

fun AuditSetSystemPolicy(pAuditPolicy: CPointer<*>?, dwPolicyCount: UInt): UByte = proc(procs, 48, "ADVAPI32.dll", "AuditSetSystemPolicy").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pAuditPolicy), dwPolicyCount.toInt()).toUByte()

fun AuditSetSystemPolicy(pAuditPolicy: CValuesRef<*>?, dwPolicyCount: UInt): UByte = memScoped { AuditSetSystemPolicy(pAuditPolicy?.getPointer(this), dwPolicyCount) }

fun AuditSetPerUserPolicy(pSid: CPointer<*>?, pAuditPolicy: CPointer<*>?, dwPolicyCount: UInt): UByte = proc(procs, 49, "ADVAPI32.dll", "AuditSetPerUserPolicy").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pSid), address(pAuditPolicy), dwPolicyCount.toInt()).toUByte()

fun AuditSetPerUserPolicy(pSid: CValuesRef<*>?, pAuditPolicy: CValuesRef<*>?, dwPolicyCount: UInt): UByte = memScoped { AuditSetPerUserPolicy(pSid?.getPointer(this), pAuditPolicy?.getPointer(this), dwPolicyCount) }

fun AuditQuerySystemPolicy(pSubCategoryGuids: CPointer<*>?, dwPolicyCount: UInt, ppAuditPolicy: CPointer<*>?): UByte = proc(procs, 50, "ADVAPI32.dll", "AuditQuerySystemPolicy").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pSubCategoryGuids), dwPolicyCount.toInt(), address(ppAuditPolicy)).toUByte()

fun AuditQuerySystemPolicy(pSubCategoryGuids: CValuesRef<*>?, dwPolicyCount: UInt, ppAuditPolicy: CValuesRef<*>?): UByte = memScoped { AuditQuerySystemPolicy(pSubCategoryGuids?.getPointer(this), dwPolicyCount, ppAuditPolicy?.getPointer(this)) }

fun AuditQueryPerUserPolicy(pSid: CPointer<*>?, pSubCategoryGuids: CPointer<*>?, dwPolicyCount: UInt, ppAuditPolicy: CPointer<*>?): UByte = proc(procs, 51, "ADVAPI32.dll", "AuditQueryPerUserPolicy").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(pSid), address(pSubCategoryGuids), dwPolicyCount.toInt(), address(ppAuditPolicy)).toUByte()

fun AuditQueryPerUserPolicy(pSid: CValuesRef<*>?, pSubCategoryGuids: CValuesRef<*>?, dwPolicyCount: UInt, ppAuditPolicy: CValuesRef<*>?): UByte = memScoped { AuditQueryPerUserPolicy(pSid?.getPointer(this), pSubCategoryGuids?.getPointer(this), dwPolicyCount, ppAuditPolicy?.getPointer(this)) }

fun AuditEnumeratePerUserPolicy(ppAuditSidArray: CPointer<*>?): UByte = proc(procs, 52, "ADVAPI32.dll", "AuditEnumeratePerUserPolicy").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppAuditSidArray)).toUByte()

fun AuditEnumeratePerUserPolicy(ppAuditSidArray: CValuesRef<*>?): UByte = memScoped { AuditEnumeratePerUserPolicy(ppAuditSidArray?.getPointer(this)) }

fun AuditComputeEffectivePolicyBySid(pSid: CPointer<*>?, pSubCategoryGuids: CPointer<*>?, dwPolicyCount: UInt, ppAuditPolicy: CPointer<*>?): UByte = proc(procs, 53, "ADVAPI32.dll", "AuditComputeEffectivePolicyBySid").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(pSid), address(pSubCategoryGuids), dwPolicyCount.toInt(), address(ppAuditPolicy)).toUByte()

fun AuditComputeEffectivePolicyBySid(pSid: CValuesRef<*>?, pSubCategoryGuids: CValuesRef<*>?, dwPolicyCount: UInt, ppAuditPolicy: CValuesRef<*>?): UByte = memScoped { AuditComputeEffectivePolicyBySid(pSid?.getPointer(this), pSubCategoryGuids?.getPointer(this), dwPolicyCount, ppAuditPolicy?.getPointer(this)) }

fun AuditComputeEffectivePolicyByToken(hTokenHandle: CPointer<*>?, pSubCategoryGuids: CPointer<*>?, dwPolicyCount: UInt, ppAuditPolicy: CPointer<*>?): UByte = proc(procs, 54, "ADVAPI32.dll", "AuditComputeEffectivePolicyByToken").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hTokenHandle), address(pSubCategoryGuids), dwPolicyCount.toInt(), address(ppAuditPolicy)).toUByte()

fun AuditComputeEffectivePolicyByToken(hTokenHandle: CValuesRef<*>?, pSubCategoryGuids: CValuesRef<*>?, dwPolicyCount: UInt, ppAuditPolicy: CValuesRef<*>?): UByte = memScoped { AuditComputeEffectivePolicyByToken(hTokenHandle?.getPointer(this), pSubCategoryGuids?.getPointer(this), dwPolicyCount, ppAuditPolicy?.getPointer(this)) }

fun AuditEnumerateCategories(ppAuditCategoriesArray: CPointer<*>?, pdwCountReturned: CPointer<*>?): UByte = proc(procs, 55, "ADVAPI32.dll", "AuditEnumerateCategories").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ppAuditCategoriesArray), address(pdwCountReturned)).toUByte()

fun AuditEnumerateCategories(ppAuditCategoriesArray: CValuesRef<*>?, pdwCountReturned: CValuesRef<*>?): UByte = memScoped { AuditEnumerateCategories(ppAuditCategoriesArray?.getPointer(this), pdwCountReturned?.getPointer(this)) }

fun AuditEnumerateSubCategories(pAuditCategoryGuid: CPointer<*>?, bRetrieveAllSubCategories: UByte, ppAuditSubCategoriesArray: CPointer<*>?, pdwCountReturned: CPointer<*>?): UByte = proc(procs, 56, "ADVAPI32.dll", "AuditEnumerateSubCategories").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pAuditCategoryGuid), bRetrieveAllSubCategories.toInt(), address(ppAuditSubCategoriesArray), address(pdwCountReturned)).toUByte()

fun AuditEnumerateSubCategories(pAuditCategoryGuid: CValuesRef<*>?, bRetrieveAllSubCategories: UByte, ppAuditSubCategoriesArray: CValuesRef<*>?, pdwCountReturned: CValuesRef<*>?): UByte = memScoped { AuditEnumerateSubCategories(pAuditCategoryGuid?.getPointer(this), bRetrieveAllSubCategories, ppAuditSubCategoriesArray?.getPointer(this), pdwCountReturned?.getPointer(this)) }

fun AuditLookupCategoryNameW(pAuditCategoryGuid: CPointer<*>?, ppszCategoryName: CPointer<*>?): UByte = proc(procs, 57, "ADVAPI32.dll", "AuditLookupCategoryNameW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pAuditCategoryGuid), address(ppszCategoryName)).toUByte()

fun AuditLookupCategoryNameW(pAuditCategoryGuid: CValuesRef<*>?, ppszCategoryName: CValuesRef<*>?): UByte = memScoped { AuditLookupCategoryNameW(pAuditCategoryGuid?.getPointer(this), ppszCategoryName?.getPointer(this)) }

fun AuditLookupCategoryNameA(pAuditCategoryGuid: CPointer<*>?, ppszCategoryName: CPointer<*>?): UByte = proc(procs, 58, "ADVAPI32.dll", "AuditLookupCategoryNameA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pAuditCategoryGuid), address(ppszCategoryName)).toUByte()

fun AuditLookupCategoryNameA(pAuditCategoryGuid: CValuesRef<*>?, ppszCategoryName: CValuesRef<*>?): UByte = memScoped { AuditLookupCategoryNameA(pAuditCategoryGuid?.getPointer(this), ppszCategoryName?.getPointer(this)) }

fun AuditLookupSubCategoryNameW(pAuditSubCategoryGuid: CPointer<*>?, ppszSubCategoryName: CPointer<*>?): UByte = proc(procs, 59, "ADVAPI32.dll", "AuditLookupSubCategoryNameW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pAuditSubCategoryGuid), address(ppszSubCategoryName)).toUByte()

fun AuditLookupSubCategoryNameW(pAuditSubCategoryGuid: CValuesRef<*>?, ppszSubCategoryName: CValuesRef<*>?): UByte = memScoped { AuditLookupSubCategoryNameW(pAuditSubCategoryGuid?.getPointer(this), ppszSubCategoryName?.getPointer(this)) }

fun AuditLookupSubCategoryNameA(pAuditSubCategoryGuid: CPointer<*>?, ppszSubCategoryName: CPointer<*>?): UByte = proc(procs, 60, "ADVAPI32.dll", "AuditLookupSubCategoryNameA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pAuditSubCategoryGuid), address(ppszSubCategoryName)).toUByte()

fun AuditLookupSubCategoryNameA(pAuditSubCategoryGuid: CValuesRef<*>?, ppszSubCategoryName: CValuesRef<*>?): UByte = memScoped { AuditLookupSubCategoryNameA(pAuditSubCategoryGuid?.getPointer(this), ppszSubCategoryName?.getPointer(this)) }

fun AuditLookupCategoryIdFromCategoryGuid(pAuditCategoryGuid: CPointer<*>?, pAuditCategoryId: CPointer<*>?): UByte = proc(procs, 61, "ADVAPI32.dll", "AuditLookupCategoryIdFromCategoryGuid").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pAuditCategoryGuid), address(pAuditCategoryId)).toUByte()

fun AuditLookupCategoryIdFromCategoryGuid(pAuditCategoryGuid: CValuesRef<*>?, pAuditCategoryId: CValuesRef<*>?): UByte = memScoped { AuditLookupCategoryIdFromCategoryGuid(pAuditCategoryGuid?.getPointer(this), pAuditCategoryId?.getPointer(this)) }

fun AuditLookupCategoryGuidFromCategoryId(AuditCategoryId: Int, pAuditCategoryGuid: CPointer<*>?): UByte = proc(procs, 62, "ADVAPI32.dll", "AuditLookupCategoryGuidFromCategoryId").toCPointer<CFunction<(Int, Long) -> Int>>()!!(AuditCategoryId, address(pAuditCategoryGuid)).toUByte()

fun AuditLookupCategoryGuidFromCategoryId(AuditCategoryId: Int, pAuditCategoryGuid: CValuesRef<*>?): UByte = memScoped { AuditLookupCategoryGuidFromCategoryId(AuditCategoryId, pAuditCategoryGuid?.getPointer(this)) }

fun AuditSetSecurity(SecurityInformation: UInt, pSecurityDescriptor: CPointer<*>?): UByte = proc(procs, 63, "ADVAPI32.dll", "AuditSetSecurity").toCPointer<CFunction<(Int, Long) -> Int>>()!!(SecurityInformation.toInt(), address(pSecurityDescriptor)).toUByte()

fun AuditSetSecurity(SecurityInformation: UInt, pSecurityDescriptor: CValuesRef<*>?): UByte = memScoped { AuditSetSecurity(SecurityInformation, pSecurityDescriptor?.getPointer(this)) }

fun AuditQuerySecurity(SecurityInformation: UInt, ppSecurityDescriptor: CPointer<*>?): UByte = proc(procs, 64, "ADVAPI32.dll", "AuditQuerySecurity").toCPointer<CFunction<(Int, Long) -> Int>>()!!(SecurityInformation.toInt(), address(ppSecurityDescriptor)).toUByte()

fun AuditQuerySecurity(SecurityInformation: UInt, ppSecurityDescriptor: CValuesRef<*>?): UByte = memScoped { AuditQuerySecurity(SecurityInformation, ppSecurityDescriptor?.getPointer(this)) }

fun AuditSetGlobalSaclW(ObjectTypeName: CPointer<*>?, Acl: CPointer<*>?): UByte = proc(procs, 65, "ADVAPI32.dll", "AuditSetGlobalSaclW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ObjectTypeName), address(Acl)).toUByte()

fun AuditSetGlobalSaclW(ObjectTypeName: CValuesRef<*>?, Acl: CValuesRef<*>?): UByte = memScoped { AuditSetGlobalSaclW(ObjectTypeName?.getPointer(this), Acl?.getPointer(this)) }

fun AuditSetGlobalSaclA(ObjectTypeName: CPointer<*>?, Acl: CPointer<*>?): UByte = proc(procs, 66, "ADVAPI32.dll", "AuditSetGlobalSaclA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ObjectTypeName), address(Acl)).toUByte()

fun AuditSetGlobalSaclA(ObjectTypeName: CValuesRef<*>?, Acl: CValuesRef<*>?): UByte = memScoped { AuditSetGlobalSaclA(ObjectTypeName?.getPointer(this), Acl?.getPointer(this)) }

fun AuditQueryGlobalSaclW(ObjectTypeName: CPointer<*>?, Acl: CPointer<*>?): UByte = proc(procs, 67, "ADVAPI32.dll", "AuditQueryGlobalSaclW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ObjectTypeName), address(Acl)).toUByte()

fun AuditQueryGlobalSaclW(ObjectTypeName: CValuesRef<*>?, Acl: CValuesRef<*>?): UByte = memScoped { AuditQueryGlobalSaclW(ObjectTypeName?.getPointer(this), Acl?.getPointer(this)) }

fun AuditQueryGlobalSaclA(ObjectTypeName: CPointer<*>?, Acl: CPointer<*>?): UByte = proc(procs, 68, "ADVAPI32.dll", "AuditQueryGlobalSaclA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ObjectTypeName), address(Acl)).toUByte()

fun AuditQueryGlobalSaclA(ObjectTypeName: CValuesRef<*>?, Acl: CValuesRef<*>?): UByte = memScoped { AuditQueryGlobalSaclA(ObjectTypeName?.getPointer(this), Acl?.getPointer(this)) }

fun AuditFree(Buffer: CPointer<*>?): Unit = proc(procs, 69, "ADVAPI32.dll", "AuditFree").toCPointer<CFunction<(Long) -> Unit>>()!!(address(Buffer))

fun AuditFree(Buffer: CValuesRef<*>?): Unit = memScoped { AuditFree(Buffer?.getPointer(this)) }

fun AcquireCredentialsHandleW(pszPrincipal: CPointer<*>?, pszPackage: CPointer<*>?, fCredentialUse: UInt, pvLogonId: CPointer<*>?, pAuthData: CPointer<*>?, pGetKeyFn: CPointer<*>?, pvGetKeyArgument: CPointer<*>?, phCredential: CPointer<*>?, ptsExpiry: CPointer<*>?): Int = proc(procs, 70, "SECUR32.dll", "AcquireCredentialsHandleW").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(pszPrincipal), address(pszPackage), fCredentialUse.toInt(), address(pvLogonId), address(pAuthData), address(pGetKeyFn), address(pvGetKeyArgument), address(phCredential), address(ptsExpiry))

fun AcquireCredentialsHandleW(pszPrincipal: CValuesRef<*>?, pszPackage: CValuesRef<*>?, fCredentialUse: UInt, pvLogonId: CValuesRef<*>?, pAuthData: CValuesRef<*>?, pGetKeyFn: CValuesRef<*>?, pvGetKeyArgument: CValuesRef<*>?, phCredential: CValuesRef<*>?, ptsExpiry: CValuesRef<*>?): Int = memScoped { AcquireCredentialsHandleW(pszPrincipal?.getPointer(this), pszPackage?.getPointer(this), fCredentialUse, pvLogonId?.getPointer(this), pAuthData?.getPointer(this), pGetKeyFn?.getPointer(this), pvGetKeyArgument?.getPointer(this), phCredential?.getPointer(this), ptsExpiry?.getPointer(this)) }

fun AcquireCredentialsHandleA(pszPrincipal: CPointer<*>?, pszPackage: CPointer<*>?, fCredentialUse: UInt, pvLogonId: CPointer<*>?, pAuthData: CPointer<*>?, pGetKeyFn: CPointer<*>?, pvGetKeyArgument: CPointer<*>?, phCredential: CPointer<*>?, ptsExpiry: CPointer<*>?): Int = proc(procs, 71, "SECUR32.dll", "AcquireCredentialsHandleA").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(pszPrincipal), address(pszPackage), fCredentialUse.toInt(), address(pvLogonId), address(pAuthData), address(pGetKeyFn), address(pvGetKeyArgument), address(phCredential), address(ptsExpiry))

fun AcquireCredentialsHandleA(pszPrincipal: CValuesRef<*>?, pszPackage: CValuesRef<*>?, fCredentialUse: UInt, pvLogonId: CValuesRef<*>?, pAuthData: CValuesRef<*>?, pGetKeyFn: CValuesRef<*>?, pvGetKeyArgument: CValuesRef<*>?, phCredential: CValuesRef<*>?, ptsExpiry: CValuesRef<*>?): Int = memScoped { AcquireCredentialsHandleA(pszPrincipal?.getPointer(this), pszPackage?.getPointer(this), fCredentialUse, pvLogonId?.getPointer(this), pAuthData?.getPointer(this), pGetKeyFn?.getPointer(this), pvGetKeyArgument?.getPointer(this), phCredential?.getPointer(this), ptsExpiry?.getPointer(this)) }

fun FreeCredentialsHandle(phCredential: CPointer<*>?): Int = proc(procs, 72, "SECUR32.dll", "FreeCredentialsHandle").toCPointer<CFunction<(Long) -> Int>>()!!(address(phCredential))

fun FreeCredentialsHandle(phCredential: CValuesRef<*>?): Int = memScoped { FreeCredentialsHandle(phCredential?.getPointer(this)) }

fun AddCredentialsW(hCredentials: CPointer<*>?, pszPrincipal: CPointer<*>?, pszPackage: CPointer<*>?, fCredentialUse: UInt, pAuthData: CPointer<*>?, pGetKeyFn: CPointer<*>?, pvGetKeyArgument: CPointer<*>?, ptsExpiry: CPointer<*>?): Int = proc(procs, 73, "SECUR32.dll", "AddCredentialsW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(hCredentials), address(pszPrincipal), address(pszPackage), fCredentialUse.toInt(), address(pAuthData), address(pGetKeyFn), address(pvGetKeyArgument), address(ptsExpiry))

fun AddCredentialsW(hCredentials: CValuesRef<*>?, pszPrincipal: CValuesRef<*>?, pszPackage: CValuesRef<*>?, fCredentialUse: UInt, pAuthData: CValuesRef<*>?, pGetKeyFn: CValuesRef<*>?, pvGetKeyArgument: CValuesRef<*>?, ptsExpiry: CValuesRef<*>?): Int = memScoped { AddCredentialsW(hCredentials?.getPointer(this), pszPrincipal?.getPointer(this), pszPackage?.getPointer(this), fCredentialUse, pAuthData?.getPointer(this), pGetKeyFn?.getPointer(this), pvGetKeyArgument?.getPointer(this), ptsExpiry?.getPointer(this)) }

fun AddCredentialsA(hCredentials: CPointer<*>?, pszPrincipal: CPointer<*>?, pszPackage: CPointer<*>?, fCredentialUse: UInt, pAuthData: CPointer<*>?, pGetKeyFn: CPointer<*>?, pvGetKeyArgument: CPointer<*>?, ptsExpiry: CPointer<*>?): Int = proc(procs, 74, "SECUR32.dll", "AddCredentialsA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(hCredentials), address(pszPrincipal), address(pszPackage), fCredentialUse.toInt(), address(pAuthData), address(pGetKeyFn), address(pvGetKeyArgument), address(ptsExpiry))

fun AddCredentialsA(hCredentials: CValuesRef<*>?, pszPrincipal: CValuesRef<*>?, pszPackage: CValuesRef<*>?, fCredentialUse: UInt, pAuthData: CValuesRef<*>?, pGetKeyFn: CValuesRef<*>?, pvGetKeyArgument: CValuesRef<*>?, ptsExpiry: CValuesRef<*>?): Int = memScoped { AddCredentialsA(hCredentials?.getPointer(this), pszPrincipal?.getPointer(this), pszPackage?.getPointer(this), fCredentialUse, pAuthData?.getPointer(this), pGetKeyFn?.getPointer(this), pvGetKeyArgument?.getPointer(this), ptsExpiry?.getPointer(this)) }

fun ChangeAccountPasswordW(pszPackageName: CPointer<*>?, pszDomainName: CPointer<*>?, pszAccountName: CPointer<*>?, pszOldPassword: CPointer<*>?, pszNewPassword: CPointer<*>?, bImpersonating: UByte, dwReserved: UInt, pOutput: CPointer<*>?): Int = proc(procs, 75, "SECUR32.dll", "ChangeAccountPasswordW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(pszPackageName), address(pszDomainName), address(pszAccountName), address(pszOldPassword), address(pszNewPassword), bImpersonating.toInt(), dwReserved.toInt(), address(pOutput))

fun ChangeAccountPasswordW(pszPackageName: CValuesRef<*>?, pszDomainName: CValuesRef<*>?, pszAccountName: CValuesRef<*>?, pszOldPassword: CValuesRef<*>?, pszNewPassword: CValuesRef<*>?, bImpersonating: UByte, dwReserved: UInt, pOutput: CValuesRef<*>?): Int = memScoped { ChangeAccountPasswordW(pszPackageName?.getPointer(this), pszDomainName?.getPointer(this), pszAccountName?.getPointer(this), pszOldPassword?.getPointer(this), pszNewPassword?.getPointer(this), bImpersonating, dwReserved, pOutput?.getPointer(this)) }

fun ChangeAccountPasswordA(pszPackageName: CPointer<*>?, pszDomainName: CPointer<*>?, pszAccountName: CPointer<*>?, pszOldPassword: CPointer<*>?, pszNewPassword: CPointer<*>?, bImpersonating: UByte, dwReserved: UInt, pOutput: CPointer<*>?): Int = proc(procs, 76, "SECUR32.dll", "ChangeAccountPasswordA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(pszPackageName), address(pszDomainName), address(pszAccountName), address(pszOldPassword), address(pszNewPassword), bImpersonating.toInt(), dwReserved.toInt(), address(pOutput))

fun ChangeAccountPasswordA(pszPackageName: CValuesRef<*>?, pszDomainName: CValuesRef<*>?, pszAccountName: CValuesRef<*>?, pszOldPassword: CValuesRef<*>?, pszNewPassword: CValuesRef<*>?, bImpersonating: UByte, dwReserved: UInt, pOutput: CValuesRef<*>?): Int = memScoped { ChangeAccountPasswordA(pszPackageName?.getPointer(this), pszDomainName?.getPointer(this), pszAccountName?.getPointer(this), pszOldPassword?.getPointer(this), pszNewPassword?.getPointer(this), bImpersonating, dwReserved, pOutput?.getPointer(this)) }

fun InitializeSecurityContextW(phCredential: CPointer<*>?, phContext: CPointer<*>?, pszTargetName: CPointer<*>?, fContextReq: UInt, Reserved1: UInt, TargetDataRep: UInt, pInput: CPointer<*>?, Reserved2: UInt, phNewContext: CPointer<*>?, pOutput: CPointer<*>?, pfContextAttr: CPointer<*>?, ptsExpiry: CPointer<*>?): Int = proc(procs, 77, "SECUR32.dll", "InitializeSecurityContextW").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(phCredential), address(phContext), address(pszTargetName), fContextReq.toInt(), Reserved1.toInt(), TargetDataRep.toInt(), address(pInput), Reserved2.toInt(), address(phNewContext), address(pOutput), address(pfContextAttr), address(ptsExpiry))

fun InitializeSecurityContextW(phCredential: CValuesRef<*>?, phContext: CValuesRef<*>?, pszTargetName: CValuesRef<*>?, fContextReq: UInt, Reserved1: UInt, TargetDataRep: UInt, pInput: CValuesRef<*>?, Reserved2: UInt, phNewContext: CValuesRef<*>?, pOutput: CValuesRef<*>?, pfContextAttr: CValuesRef<*>?, ptsExpiry: CValuesRef<*>?): Int = memScoped { InitializeSecurityContextW(phCredential?.getPointer(this), phContext?.getPointer(this), pszTargetName?.getPointer(this), fContextReq, Reserved1, TargetDataRep, pInput?.getPointer(this), Reserved2, phNewContext?.getPointer(this), pOutput?.getPointer(this), pfContextAttr?.getPointer(this), ptsExpiry?.getPointer(this)) }

fun InitializeSecurityContextA(phCredential: CPointer<*>?, phContext: CPointer<*>?, pszTargetName: CPointer<*>?, fContextReq: UInt, Reserved1: UInt, TargetDataRep: UInt, pInput: CPointer<*>?, Reserved2: UInt, phNewContext: CPointer<*>?, pOutput: CPointer<*>?, pfContextAttr: CPointer<*>?, ptsExpiry: CPointer<*>?): Int = proc(procs, 78, "SECUR32.dll", "InitializeSecurityContextA").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(phCredential), address(phContext), address(pszTargetName), fContextReq.toInt(), Reserved1.toInt(), TargetDataRep.toInt(), address(pInput), Reserved2.toInt(), address(phNewContext), address(pOutput), address(pfContextAttr), address(ptsExpiry))

fun InitializeSecurityContextA(phCredential: CValuesRef<*>?, phContext: CValuesRef<*>?, pszTargetName: CValuesRef<*>?, fContextReq: UInt, Reserved1: UInt, TargetDataRep: UInt, pInput: CValuesRef<*>?, Reserved2: UInt, phNewContext: CValuesRef<*>?, pOutput: CValuesRef<*>?, pfContextAttr: CValuesRef<*>?, ptsExpiry: CValuesRef<*>?): Int = memScoped { InitializeSecurityContextA(phCredential?.getPointer(this), phContext?.getPointer(this), pszTargetName?.getPointer(this), fContextReq, Reserved1, TargetDataRep, pInput?.getPointer(this), Reserved2, phNewContext?.getPointer(this), pOutput?.getPointer(this), pfContextAttr?.getPointer(this), ptsExpiry?.getPointer(this)) }

fun AcceptSecurityContext(phCredential: CPointer<*>?, phContext: CPointer<*>?, pInput: CPointer<*>?, fContextReq: UInt, TargetDataRep: UInt, phNewContext: CPointer<*>?, pOutput: CPointer<*>?, pfContextAttr: CPointer<*>?, ptsExpiry: CPointer<*>?): Int = proc(procs, 79, "SECUR32.dll", "AcceptSecurityContext").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(phCredential), address(phContext), address(pInput), fContextReq.toInt(), TargetDataRep.toInt(), address(phNewContext), address(pOutput), address(pfContextAttr), address(ptsExpiry))

fun AcceptSecurityContext(phCredential: CValuesRef<*>?, phContext: CValuesRef<*>?, pInput: CValuesRef<*>?, fContextReq: UInt, TargetDataRep: UInt, phNewContext: CValuesRef<*>?, pOutput: CValuesRef<*>?, pfContextAttr: CValuesRef<*>?, ptsExpiry: CValuesRef<*>?): Int = memScoped { AcceptSecurityContext(phCredential?.getPointer(this), phContext?.getPointer(this), pInput?.getPointer(this), fContextReq, TargetDataRep, phNewContext?.getPointer(this), pOutput?.getPointer(this), pfContextAttr?.getPointer(this), ptsExpiry?.getPointer(this)) }

fun CompleteAuthToken(phContext: CPointer<*>?, pToken: CPointer<*>?): Int = proc(procs, 80, "SECUR32.dll", "CompleteAuthToken").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(phContext), address(pToken))

fun CompleteAuthToken(phContext: CValuesRef<*>?, pToken: CValuesRef<*>?): Int = memScoped { CompleteAuthToken(phContext?.getPointer(this), pToken?.getPointer(this)) }

fun ImpersonateSecurityContext(phContext: CPointer<*>?): Int = proc(procs, 81, "SECUR32.dll", "ImpersonateSecurityContext").toCPointer<CFunction<(Long) -> Int>>()!!(address(phContext))

fun ImpersonateSecurityContext(phContext: CValuesRef<*>?): Int = memScoped { ImpersonateSecurityContext(phContext?.getPointer(this)) }

fun RevertSecurityContext(phContext: CPointer<*>?): Int = proc(procs, 82, "SECUR32.dll", "RevertSecurityContext").toCPointer<CFunction<(Long) -> Int>>()!!(address(phContext))

fun RevertSecurityContext(phContext: CValuesRef<*>?): Int = memScoped { RevertSecurityContext(phContext?.getPointer(this)) }

fun QuerySecurityContextToken(phContext: CPointer<*>?, Token: CPointer<*>?): Int = proc(procs, 83, "SECUR32.dll", "QuerySecurityContextToken").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(phContext), address(Token))

fun QuerySecurityContextToken(phContext: CValuesRef<*>?, Token: CValuesRef<*>?): Int = memScoped { QuerySecurityContextToken(phContext?.getPointer(this), Token?.getPointer(this)) }

fun DeleteSecurityContext(phContext: CPointer<*>?): Int = proc(procs, 84, "SECUR32.dll", "DeleteSecurityContext").toCPointer<CFunction<(Long) -> Int>>()!!(address(phContext))

fun DeleteSecurityContext(phContext: CValuesRef<*>?): Int = memScoped { DeleteSecurityContext(phContext?.getPointer(this)) }

fun ApplyControlToken(phContext: CPointer<*>?, pInput: CPointer<*>?): Int = proc(procs, 85, "SECUR32.dll", "ApplyControlToken").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(phContext), address(pInput))

fun ApplyControlToken(phContext: CValuesRef<*>?, pInput: CValuesRef<*>?): Int = memScoped { ApplyControlToken(phContext?.getPointer(this), pInput?.getPointer(this)) }

fun QueryContextAttributesW(phContext: CPointer<*>?, ulAttribute: UInt, pBuffer: CPointer<*>?): Int = proc(procs, 86, "SECUR32.dll", "QueryContextAttributesW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(phContext), ulAttribute.toInt(), address(pBuffer))

fun QueryContextAttributesW(phContext: CValuesRef<*>?, ulAttribute: UInt, pBuffer: CValuesRef<*>?): Int = memScoped { QueryContextAttributesW(phContext?.getPointer(this), ulAttribute, pBuffer?.getPointer(this)) }

fun QueryContextAttributesExW(phContext: CPointer<*>?, ulAttribute: UInt, pBuffer: CPointer<*>?, cbBuffer: UInt): Int = proc(procs, 87, "SspiCli.dll", "QueryContextAttributesExW").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(phContext), ulAttribute.toInt(), address(pBuffer), cbBuffer.toInt())

fun QueryContextAttributesExW(phContext: CValuesRef<*>?, ulAttribute: UInt, pBuffer: CValuesRef<*>?, cbBuffer: UInt): Int = memScoped { QueryContextAttributesExW(phContext?.getPointer(this), ulAttribute, pBuffer?.getPointer(this), cbBuffer) }

fun QueryContextAttributesA(phContext: CPointer<*>?, ulAttribute: UInt, pBuffer: CPointer<*>?): Int = proc(procs, 88, "SECUR32.dll", "QueryContextAttributesA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(phContext), ulAttribute.toInt(), address(pBuffer))

fun QueryContextAttributesA(phContext: CValuesRef<*>?, ulAttribute: UInt, pBuffer: CValuesRef<*>?): Int = memScoped { QueryContextAttributesA(phContext?.getPointer(this), ulAttribute, pBuffer?.getPointer(this)) }

fun QueryContextAttributesExA(phContext: CPointer<*>?, ulAttribute: UInt, pBuffer: CPointer<*>?, cbBuffer: UInt): Int = proc(procs, 89, "SspiCli.dll", "QueryContextAttributesExA").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(phContext), ulAttribute.toInt(), address(pBuffer), cbBuffer.toInt())

fun QueryContextAttributesExA(phContext: CValuesRef<*>?, ulAttribute: UInt, pBuffer: CValuesRef<*>?, cbBuffer: UInt): Int = memScoped { QueryContextAttributesExA(phContext?.getPointer(this), ulAttribute, pBuffer?.getPointer(this), cbBuffer) }

fun SetContextAttributesW(phContext: CPointer<*>?, ulAttribute: UInt, pBuffer: CPointer<*>?, cbBuffer: UInt): Int = proc(procs, 90, "SECUR32.dll", "SetContextAttributesW").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(phContext), ulAttribute.toInt(), address(pBuffer), cbBuffer.toInt())

fun SetContextAttributesW(phContext: CValuesRef<*>?, ulAttribute: UInt, pBuffer: CValuesRef<*>?, cbBuffer: UInt): Int = memScoped { SetContextAttributesW(phContext?.getPointer(this), ulAttribute, pBuffer?.getPointer(this), cbBuffer) }

fun SetContextAttributesA(phContext: CPointer<*>?, ulAttribute: UInt, pBuffer: CPointer<*>?, cbBuffer: UInt): Int = proc(procs, 91, "SECUR32.dll", "SetContextAttributesA").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(phContext), ulAttribute.toInt(), address(pBuffer), cbBuffer.toInt())

fun SetContextAttributesA(phContext: CValuesRef<*>?, ulAttribute: UInt, pBuffer: CValuesRef<*>?, cbBuffer: UInt): Int = memScoped { SetContextAttributesA(phContext?.getPointer(this), ulAttribute, pBuffer?.getPointer(this), cbBuffer) }

fun QueryCredentialsAttributesW(phCredential: CPointer<*>?, ulAttribute: UInt, pBuffer: CPointer<*>?): Int = proc(procs, 92, "SECUR32.dll", "QueryCredentialsAttributesW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(phCredential), ulAttribute.toInt(), address(pBuffer))

fun QueryCredentialsAttributesW(phCredential: CValuesRef<*>?, ulAttribute: UInt, pBuffer: CValuesRef<*>?): Int = memScoped { QueryCredentialsAttributesW(phCredential?.getPointer(this), ulAttribute, pBuffer?.getPointer(this)) }

fun QueryCredentialsAttributesExW(phCredential: CPointer<*>?, ulAttribute: UInt, pBuffer: CPointer<*>?, cbBuffer: UInt): Int = proc(procs, 93, "SspiCli.dll", "QueryCredentialsAttributesExW").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(phCredential), ulAttribute.toInt(), address(pBuffer), cbBuffer.toInt())

fun QueryCredentialsAttributesExW(phCredential: CValuesRef<*>?, ulAttribute: UInt, pBuffer: CValuesRef<*>?, cbBuffer: UInt): Int = memScoped { QueryCredentialsAttributesExW(phCredential?.getPointer(this), ulAttribute, pBuffer?.getPointer(this), cbBuffer) }

fun QueryCredentialsAttributesA(phCredential: CPointer<*>?, ulAttribute: UInt, pBuffer: CPointer<*>?): Int = proc(procs, 94, "SECUR32.dll", "QueryCredentialsAttributesA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(phCredential), ulAttribute.toInt(), address(pBuffer))

fun QueryCredentialsAttributesA(phCredential: CValuesRef<*>?, ulAttribute: UInt, pBuffer: CValuesRef<*>?): Int = memScoped { QueryCredentialsAttributesA(phCredential?.getPointer(this), ulAttribute, pBuffer?.getPointer(this)) }

fun QueryCredentialsAttributesExA(phCredential: CPointer<*>?, ulAttribute: UInt, pBuffer: CPointer<*>?, cbBuffer: UInt): Int = proc(procs, 95, "SspiCli.dll", "QueryCredentialsAttributesExA").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(phCredential), ulAttribute.toInt(), address(pBuffer), cbBuffer.toInt())

fun QueryCredentialsAttributesExA(phCredential: CValuesRef<*>?, ulAttribute: UInt, pBuffer: CValuesRef<*>?, cbBuffer: UInt): Int = memScoped { QueryCredentialsAttributesExA(phCredential?.getPointer(this), ulAttribute, pBuffer?.getPointer(this), cbBuffer) }

fun SetCredentialsAttributesW(phCredential: CPointer<*>?, ulAttribute: UInt, pBuffer: CPointer<*>?, cbBuffer: UInt): Int = proc(procs, 96, "SECUR32.dll", "SetCredentialsAttributesW").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(phCredential), ulAttribute.toInt(), address(pBuffer), cbBuffer.toInt())

fun SetCredentialsAttributesW(phCredential: CValuesRef<*>?, ulAttribute: UInt, pBuffer: CValuesRef<*>?, cbBuffer: UInt): Int = memScoped { SetCredentialsAttributesW(phCredential?.getPointer(this), ulAttribute, pBuffer?.getPointer(this), cbBuffer) }

fun SetCredentialsAttributesA(phCredential: CPointer<*>?, ulAttribute: UInt, pBuffer: CPointer<*>?, cbBuffer: UInt): Int = proc(procs, 97, "SECUR32.dll", "SetCredentialsAttributesA").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(phCredential), ulAttribute.toInt(), address(pBuffer), cbBuffer.toInt())

fun SetCredentialsAttributesA(phCredential: CValuesRef<*>?, ulAttribute: UInt, pBuffer: CValuesRef<*>?, cbBuffer: UInt): Int = memScoped { SetCredentialsAttributesA(phCredential?.getPointer(this), ulAttribute, pBuffer?.getPointer(this), cbBuffer) }

fun FreeContextBuffer(pvContextBuffer: CPointer<*>?): Int = proc(procs, 98, "SECUR32.dll", "FreeContextBuffer").toCPointer<CFunction<(Long) -> Int>>()!!(address(pvContextBuffer))

fun FreeContextBuffer(pvContextBuffer: CValuesRef<*>?): Int = memScoped { FreeContextBuffer(pvContextBuffer?.getPointer(this)) }

fun SecAllocateAndSetIPAddress(lpIpAddress: CPointer<*>?, cchIpAddress: UInt, FreeCallContext: CPointer<*>?): Int = proc(procs, 99, "SspiCli.dll", "SecAllocateAndSetIPAddress").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpIpAddress), cchIpAddress.toInt(), address(FreeCallContext))

fun SecAllocateAndSetIPAddress(lpIpAddress: CValuesRef<*>?, cchIpAddress: UInt, FreeCallContext: CValuesRef<*>?): Int = memScoped { SecAllocateAndSetIPAddress(lpIpAddress?.getPointer(this), cchIpAddress, FreeCallContext?.getPointer(this)) }

fun SecAllocateAndSetCallTarget(lpIpAddress: CPointer<*>?, cchIpAddress: UInt, TargetName: CPointer<*>?, FreeCallContext: CPointer<*>?): Int = proc(procs, 100, "SspiCli.dll", "SecAllocateAndSetCallTarget").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(lpIpAddress), cchIpAddress.toInt(), address(TargetName), address(FreeCallContext))

fun SecAllocateAndSetCallTarget(lpIpAddress: CValuesRef<*>?, cchIpAddress: UInt, TargetName: CValuesRef<*>?, FreeCallContext: CValuesRef<*>?): Int = memScoped { SecAllocateAndSetCallTarget(lpIpAddress?.getPointer(this), cchIpAddress, TargetName?.getPointer(this), FreeCallContext?.getPointer(this)) }

fun SecFreeCallContext(): Unit = proc(procs, 101, "SspiCli.dll", "SecFreeCallContext").toCPointer<CFunction<() -> Unit>>()!!()

fun MakeSignature(phContext: CPointer<*>?, fQOP: UInt, pMessage: CPointer<*>?, MessageSeqNo: UInt): Int = proc(procs, 102, "SECUR32.dll", "MakeSignature").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(phContext), fQOP.toInt(), address(pMessage), MessageSeqNo.toInt())

fun MakeSignature(phContext: CValuesRef<*>?, fQOP: UInt, pMessage: CValuesRef<*>?, MessageSeqNo: UInt): Int = memScoped { MakeSignature(phContext?.getPointer(this), fQOP, pMessage?.getPointer(this), MessageSeqNo) }

fun VerifySignature(phContext: CPointer<*>?, pMessage: CPointer<*>?, MessageSeqNo: UInt, pfQOP: CPointer<*>?): Int = proc(procs, 103, "SECUR32.dll", "VerifySignature").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(phContext), address(pMessage), MessageSeqNo.toInt(), address(pfQOP))

fun VerifySignature(phContext: CValuesRef<*>?, pMessage: CValuesRef<*>?, MessageSeqNo: UInt, pfQOP: CValuesRef<*>?): Int = memScoped { VerifySignature(phContext?.getPointer(this), pMessage?.getPointer(this), MessageSeqNo, pfQOP?.getPointer(this)) }

fun EncryptMessage(phContext: CPointer<*>?, fQOP: UInt, pMessage: CPointer<*>?, MessageSeqNo: UInt): Int = proc(procs, 104, "SECUR32.dll", "EncryptMessage").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(phContext), fQOP.toInt(), address(pMessage), MessageSeqNo.toInt())

fun EncryptMessage(phContext: CValuesRef<*>?, fQOP: UInt, pMessage: CValuesRef<*>?, MessageSeqNo: UInt): Int = memScoped { EncryptMessage(phContext?.getPointer(this), fQOP, pMessage?.getPointer(this), MessageSeqNo) }

fun DecryptMessage(phContext: CPointer<*>?, pMessage: CPointer<*>?, MessageSeqNo: UInt, pfQOP: CPointer<*>?): Int = proc(procs, 105, "SECUR32.dll", "DecryptMessage").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(phContext), address(pMessage), MessageSeqNo.toInt(), address(pfQOP))

fun DecryptMessage(phContext: CValuesRef<*>?, pMessage: CValuesRef<*>?, MessageSeqNo: UInt, pfQOP: CValuesRef<*>?): Int = memScoped { DecryptMessage(phContext?.getPointer(this), pMessage?.getPointer(this), MessageSeqNo, pfQOP?.getPointer(this)) }

fun EnumerateSecurityPackagesW(pcPackages: CPointer<*>?, ppPackageInfo: CPointer<*>?): Int = proc(procs, 106, "SECUR32.dll", "EnumerateSecurityPackagesW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pcPackages), address(ppPackageInfo))

fun EnumerateSecurityPackagesW(pcPackages: CValuesRef<*>?, ppPackageInfo: CValuesRef<*>?): Int = memScoped { EnumerateSecurityPackagesW(pcPackages?.getPointer(this), ppPackageInfo?.getPointer(this)) }

fun EnumerateSecurityPackagesA(pcPackages: CPointer<*>?, ppPackageInfo: CPointer<*>?): Int = proc(procs, 107, "SECUR32.dll", "EnumerateSecurityPackagesA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pcPackages), address(ppPackageInfo))

fun EnumerateSecurityPackagesA(pcPackages: CValuesRef<*>?, ppPackageInfo: CValuesRef<*>?): Int = memScoped { EnumerateSecurityPackagesA(pcPackages?.getPointer(this), ppPackageInfo?.getPointer(this)) }

fun QuerySecurityPackageInfoW(pszPackageName: CPointer<*>?, ppPackageInfo: CPointer<*>?): Int = proc(procs, 108, "SECUR32.dll", "QuerySecurityPackageInfoW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pszPackageName), address(ppPackageInfo))

fun QuerySecurityPackageInfoW(pszPackageName: CValuesRef<*>?, ppPackageInfo: CValuesRef<*>?): Int = memScoped { QuerySecurityPackageInfoW(pszPackageName?.getPointer(this), ppPackageInfo?.getPointer(this)) }

fun QuerySecurityPackageInfoA(pszPackageName: CPointer<*>?, ppPackageInfo: CPointer<*>?): Int = proc(procs, 109, "SECUR32.dll", "QuerySecurityPackageInfoA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pszPackageName), address(ppPackageInfo))

fun QuerySecurityPackageInfoA(pszPackageName: CValuesRef<*>?, ppPackageInfo: CValuesRef<*>?): Int = memScoped { QuerySecurityPackageInfoA(pszPackageName?.getPointer(this), ppPackageInfo?.getPointer(this)) }

fun ExportSecurityContext(phContext: CPointer<*>?, fFlags: UInt, pPackedContext: CPointer<*>?, pToken: CPointer<*>?): Int = proc(procs, 110, "SECUR32.dll", "ExportSecurityContext").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(phContext), fFlags.toInt(), address(pPackedContext), address(pToken))

fun ExportSecurityContext(phContext: CValuesRef<*>?, fFlags: UInt, pPackedContext: CValuesRef<*>?, pToken: CValuesRef<*>?): Int = memScoped { ExportSecurityContext(phContext?.getPointer(this), fFlags, pPackedContext?.getPointer(this), pToken?.getPointer(this)) }

fun ImportSecurityContextW(pszPackage: CPointer<*>?, pPackedContext: CPointer<*>?, Token: CPointer<*>?, phContext: CPointer<*>?): Int = proc(procs, 111, "SECUR32.dll", "ImportSecurityContextW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pszPackage), address(pPackedContext), address(Token), address(phContext))

fun ImportSecurityContextW(pszPackage: CValuesRef<*>?, pPackedContext: CValuesRef<*>?, Token: CValuesRef<*>?, phContext: CValuesRef<*>?): Int = memScoped { ImportSecurityContextW(pszPackage?.getPointer(this), pPackedContext?.getPointer(this), Token?.getPointer(this), phContext?.getPointer(this)) }

fun ImportSecurityContextA(pszPackage: CPointer<*>?, pPackedContext: CPointer<*>?, Token: CPointer<*>?, phContext: CPointer<*>?): Int = proc(procs, 112, "SECUR32.dll", "ImportSecurityContextA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pszPackage), address(pPackedContext), address(Token), address(phContext))

fun ImportSecurityContextA(pszPackage: CValuesRef<*>?, pPackedContext: CValuesRef<*>?, Token: CValuesRef<*>?, phContext: CValuesRef<*>?): Int = memScoped { ImportSecurityContextA(pszPackage?.getPointer(this), pPackedContext?.getPointer(this), Token?.getPointer(this), phContext?.getPointer(this)) }

fun InitSecurityInterfaceA(): COpaquePointer? = proc(procs, 113, "SECUR32.dll", "InitSecurityInterfaceA").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun InitSecurityInterfaceW(): COpaquePointer? = proc(procs, 114, "SECUR32.dll", "InitSecurityInterfaceW").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun SaslEnumerateProfilesA(ProfileList: CPointer<*>?, ProfileCount: CPointer<*>?): Int = proc(procs, 115, "SECUR32.dll", "SaslEnumerateProfilesA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ProfileList), address(ProfileCount))

fun SaslEnumerateProfilesA(ProfileList: CValuesRef<*>?, ProfileCount: CValuesRef<*>?): Int = memScoped { SaslEnumerateProfilesA(ProfileList?.getPointer(this), ProfileCount?.getPointer(this)) }

fun SaslEnumerateProfilesW(ProfileList: CPointer<*>?, ProfileCount: CPointer<*>?): Int = proc(procs, 116, "SECUR32.dll", "SaslEnumerateProfilesW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ProfileList), address(ProfileCount))

fun SaslEnumerateProfilesW(ProfileList: CValuesRef<*>?, ProfileCount: CValuesRef<*>?): Int = memScoped { SaslEnumerateProfilesW(ProfileList?.getPointer(this), ProfileCount?.getPointer(this)) }

fun SaslGetProfilePackageA(ProfileName: CPointer<*>?, PackageInfo: CPointer<*>?): Int = proc(procs, 117, "SECUR32.dll", "SaslGetProfilePackageA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ProfileName), address(PackageInfo))

fun SaslGetProfilePackageA(ProfileName: CValuesRef<*>?, PackageInfo: CValuesRef<*>?): Int = memScoped { SaslGetProfilePackageA(ProfileName?.getPointer(this), PackageInfo?.getPointer(this)) }

fun SaslGetProfilePackageW(ProfileName: CPointer<*>?, PackageInfo: CPointer<*>?): Int = proc(procs, 118, "SECUR32.dll", "SaslGetProfilePackageW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ProfileName), address(PackageInfo))

fun SaslGetProfilePackageW(ProfileName: CValuesRef<*>?, PackageInfo: CValuesRef<*>?): Int = memScoped { SaslGetProfilePackageW(ProfileName?.getPointer(this), PackageInfo?.getPointer(this)) }

fun SaslIdentifyPackageA(pInput: CPointer<*>?, PackageInfo: CPointer<*>?): Int = proc(procs, 119, "SECUR32.dll", "SaslIdentifyPackageA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pInput), address(PackageInfo))

fun SaslIdentifyPackageA(pInput: CValuesRef<*>?, PackageInfo: CValuesRef<*>?): Int = memScoped { SaslIdentifyPackageA(pInput?.getPointer(this), PackageInfo?.getPointer(this)) }

fun SaslIdentifyPackageW(pInput: CPointer<*>?, PackageInfo: CPointer<*>?): Int = proc(procs, 120, "SECUR32.dll", "SaslIdentifyPackageW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pInput), address(PackageInfo))

fun SaslIdentifyPackageW(pInput: CValuesRef<*>?, PackageInfo: CValuesRef<*>?): Int = memScoped { SaslIdentifyPackageW(pInput?.getPointer(this), PackageInfo?.getPointer(this)) }

fun SaslInitializeSecurityContextW(phCredential: CPointer<*>?, phContext: CPointer<*>?, pszTargetName: CPointer<*>?, fContextReq: UInt, Reserved1: UInt, TargetDataRep: UInt, pInput: CPointer<*>?, Reserved2: UInt, phNewContext: CPointer<*>?, pOutput: CPointer<*>?, pfContextAttr: CPointer<*>?, ptsExpiry: CPointer<*>?): Int = proc(procs, 121, "SECUR32.dll", "SaslInitializeSecurityContextW").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(phCredential), address(phContext), address(pszTargetName), fContextReq.toInt(), Reserved1.toInt(), TargetDataRep.toInt(), address(pInput), Reserved2.toInt(), address(phNewContext), address(pOutput), address(pfContextAttr), address(ptsExpiry))

fun SaslInitializeSecurityContextW(phCredential: CValuesRef<*>?, phContext: CValuesRef<*>?, pszTargetName: CValuesRef<*>?, fContextReq: UInt, Reserved1: UInt, TargetDataRep: UInt, pInput: CValuesRef<*>?, Reserved2: UInt, phNewContext: CValuesRef<*>?, pOutput: CValuesRef<*>?, pfContextAttr: CValuesRef<*>?, ptsExpiry: CValuesRef<*>?): Int = memScoped { SaslInitializeSecurityContextW(phCredential?.getPointer(this), phContext?.getPointer(this), pszTargetName?.getPointer(this), fContextReq, Reserved1, TargetDataRep, pInput?.getPointer(this), Reserved2, phNewContext?.getPointer(this), pOutput?.getPointer(this), pfContextAttr?.getPointer(this), ptsExpiry?.getPointer(this)) }

fun SaslInitializeSecurityContextA(phCredential: CPointer<*>?, phContext: CPointer<*>?, pszTargetName: CPointer<*>?, fContextReq: UInt, Reserved1: UInt, TargetDataRep: UInt, pInput: CPointer<*>?, Reserved2: UInt, phNewContext: CPointer<*>?, pOutput: CPointer<*>?, pfContextAttr: CPointer<*>?, ptsExpiry: CPointer<*>?): Int = proc(procs, 122, "SECUR32.dll", "SaslInitializeSecurityContextA").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(phCredential), address(phContext), address(pszTargetName), fContextReq.toInt(), Reserved1.toInt(), TargetDataRep.toInt(), address(pInput), Reserved2.toInt(), address(phNewContext), address(pOutput), address(pfContextAttr), address(ptsExpiry))

fun SaslInitializeSecurityContextA(phCredential: CValuesRef<*>?, phContext: CValuesRef<*>?, pszTargetName: CValuesRef<*>?, fContextReq: UInt, Reserved1: UInt, TargetDataRep: UInt, pInput: CValuesRef<*>?, Reserved2: UInt, phNewContext: CValuesRef<*>?, pOutput: CValuesRef<*>?, pfContextAttr: CValuesRef<*>?, ptsExpiry: CValuesRef<*>?): Int = memScoped { SaslInitializeSecurityContextA(phCredential?.getPointer(this), phContext?.getPointer(this), pszTargetName?.getPointer(this), fContextReq, Reserved1, TargetDataRep, pInput?.getPointer(this), Reserved2, phNewContext?.getPointer(this), pOutput?.getPointer(this), pfContextAttr?.getPointer(this), ptsExpiry?.getPointer(this)) }

fun SaslAcceptSecurityContext(phCredential: CPointer<*>?, phContext: CPointer<*>?, pInput: CPointer<*>?, fContextReq: UInt, TargetDataRep: UInt, phNewContext: CPointer<*>?, pOutput: CPointer<*>?, pfContextAttr: CPointer<*>?, ptsExpiry: CPointer<*>?): Int = proc(procs, 123, "SECUR32.dll", "SaslAcceptSecurityContext").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(phCredential), address(phContext), address(pInput), fContextReq.toInt(), TargetDataRep.toInt(), address(phNewContext), address(pOutput), address(pfContextAttr), address(ptsExpiry))

fun SaslAcceptSecurityContext(phCredential: CValuesRef<*>?, phContext: CValuesRef<*>?, pInput: CValuesRef<*>?, fContextReq: UInt, TargetDataRep: UInt, phNewContext: CValuesRef<*>?, pOutput: CValuesRef<*>?, pfContextAttr: CValuesRef<*>?, ptsExpiry: CValuesRef<*>?): Int = memScoped { SaslAcceptSecurityContext(phCredential?.getPointer(this), phContext?.getPointer(this), pInput?.getPointer(this), fContextReq, TargetDataRep, phNewContext?.getPointer(this), pOutput?.getPointer(this), pfContextAttr?.getPointer(this), ptsExpiry?.getPointer(this)) }

fun SaslSetContextOption(ContextHandle: CPointer<*>?, Option: UInt, Value: CPointer<*>?, Size: UInt): Int = proc(procs, 124, "SECUR32.dll", "SaslSetContextOption").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(ContextHandle), Option.toInt(), address(Value), Size.toInt())

fun SaslSetContextOption(ContextHandle: CValuesRef<*>?, Option: UInt, Value: CValuesRef<*>?, Size: UInt): Int = memScoped { SaslSetContextOption(ContextHandle?.getPointer(this), Option, Value?.getPointer(this), Size) }

fun SaslGetContextOption(ContextHandle: CPointer<*>?, Option: UInt, Value: CPointer<*>?, Size: UInt, Needed: CPointer<*>?): Int = proc(procs, 125, "SECUR32.dll", "SaslGetContextOption").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(ContextHandle), Option.toInt(), address(Value), Size.toInt(), address(Needed))

fun SaslGetContextOption(ContextHandle: CValuesRef<*>?, Option: UInt, Value: CValuesRef<*>?, Size: UInt, Needed: CValuesRef<*>?): Int = memScoped { SaslGetContextOption(ContextHandle?.getPointer(this), Option, Value?.getPointer(this), Size, Needed?.getPointer(this)) }

fun SspiPromptForCredentialsW(pszTargetName: CPointer<*>?, pUiInfo: CPointer<*>?, dwAuthError: UInt, pszPackage: CPointer<*>?, pInputAuthIdentity: CPointer<*>?, ppAuthIdentity: CPointer<*>?, pfSave: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 126, "credui.dll", "SspiPromptForCredentialsW").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Int) -> Int>>()!!(address(pszTargetName), address(pUiInfo), dwAuthError.toInt(), address(pszPackage), address(pInputAuthIdentity), address(ppAuthIdentity), address(pfSave), dwFlags.toInt()).toUInt()

fun SspiPromptForCredentialsW(pszTargetName: CValuesRef<*>?, pUiInfo: CValuesRef<*>?, dwAuthError: UInt, pszPackage: CValuesRef<*>?, pInputAuthIdentity: CValuesRef<*>?, ppAuthIdentity: CValuesRef<*>?, pfSave: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { SspiPromptForCredentialsW(pszTargetName?.getPointer(this), pUiInfo?.getPointer(this), dwAuthError, pszPackage?.getPointer(this), pInputAuthIdentity?.getPointer(this), ppAuthIdentity?.getPointer(this), pfSave?.getPointer(this), dwFlags) }

fun SspiPromptForCredentialsA(pszTargetName: CPointer<*>?, pUiInfo: CPointer<*>?, dwAuthError: UInt, pszPackage: CPointer<*>?, pInputAuthIdentity: CPointer<*>?, ppAuthIdentity: CPointer<*>?, pfSave: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 127, "credui.dll", "SspiPromptForCredentialsA").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Int) -> Int>>()!!(address(pszTargetName), address(pUiInfo), dwAuthError.toInt(), address(pszPackage), address(pInputAuthIdentity), address(ppAuthIdentity), address(pfSave), dwFlags.toInt()).toUInt()

fun SspiPromptForCredentialsA(pszTargetName: CValuesRef<*>?, pUiInfo: CValuesRef<*>?, dwAuthError: UInt, pszPackage: CValuesRef<*>?, pInputAuthIdentity: CValuesRef<*>?, ppAuthIdentity: CValuesRef<*>?, pfSave: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { SspiPromptForCredentialsA(pszTargetName?.getPointer(this), pUiInfo?.getPointer(this), dwAuthError, pszPackage?.getPointer(this), pInputAuthIdentity?.getPointer(this), ppAuthIdentity?.getPointer(this), pfSave?.getPointer(this), dwFlags) }

fun SspiPrepareForCredRead(AuthIdentity: CPointer<*>?, pszTargetName: CPointer<*>?, pCredmanCredentialType: CPointer<*>?, ppszCredmanTargetName: CPointer<*>?): Int = proc(procs, 128, "SECUR32.dll", "SspiPrepareForCredRead").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(AuthIdentity), address(pszTargetName), address(pCredmanCredentialType), address(ppszCredmanTargetName))

fun SspiPrepareForCredRead(AuthIdentity: CValuesRef<*>?, pszTargetName: CValuesRef<*>?, pCredmanCredentialType: CValuesRef<*>?, ppszCredmanTargetName: CValuesRef<*>?): Int = memScoped { SspiPrepareForCredRead(AuthIdentity?.getPointer(this), pszTargetName?.getPointer(this), pCredmanCredentialType?.getPointer(this), ppszCredmanTargetName?.getPointer(this)) }

fun SspiPrepareForCredWrite(AuthIdentity: CPointer<*>?, pszTargetName: CPointer<*>?, pCredmanCredentialType: CPointer<*>?, ppszCredmanTargetName: CPointer<*>?, ppszCredmanUserName: CPointer<*>?, ppCredentialBlob: CPointer<*>?, pCredentialBlobSize: CPointer<*>?): Int = proc(procs, 129, "SECUR32.dll", "SspiPrepareForCredWrite").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(AuthIdentity), address(pszTargetName), address(pCredmanCredentialType), address(ppszCredmanTargetName), address(ppszCredmanUserName), address(ppCredentialBlob), address(pCredentialBlobSize))

fun SspiPrepareForCredWrite(AuthIdentity: CValuesRef<*>?, pszTargetName: CValuesRef<*>?, pCredmanCredentialType: CValuesRef<*>?, ppszCredmanTargetName: CValuesRef<*>?, ppszCredmanUserName: CValuesRef<*>?, ppCredentialBlob: CValuesRef<*>?, pCredentialBlobSize: CValuesRef<*>?): Int = memScoped { SspiPrepareForCredWrite(AuthIdentity?.getPointer(this), pszTargetName?.getPointer(this), pCredmanCredentialType?.getPointer(this), ppszCredmanTargetName?.getPointer(this), ppszCredmanUserName?.getPointer(this), ppCredentialBlob?.getPointer(this), pCredentialBlobSize?.getPointer(this)) }

fun SspiEncryptAuthIdentity(AuthData: CPointer<*>?): Int = proc(procs, 130, "SECUR32.dll", "SspiEncryptAuthIdentity").toCPointer<CFunction<(Long) -> Int>>()!!(address(AuthData))

fun SspiEncryptAuthIdentity(AuthData: CValuesRef<*>?): Int = memScoped { SspiEncryptAuthIdentity(AuthData?.getPointer(this)) }

fun SspiEncryptAuthIdentityEx(Options: UInt, AuthData: CPointer<*>?): Int = proc(procs, 131, "SspiCli.dll", "SspiEncryptAuthIdentityEx").toCPointer<CFunction<(Int, Long) -> Int>>()!!(Options.toInt(), address(AuthData))

fun SspiEncryptAuthIdentityEx(Options: UInt, AuthData: CValuesRef<*>?): Int = memScoped { SspiEncryptAuthIdentityEx(Options, AuthData?.getPointer(this)) }

fun SspiDecryptAuthIdentity(EncryptedAuthData: CPointer<*>?): Int = proc(procs, 132, "SECUR32.dll", "SspiDecryptAuthIdentity").toCPointer<CFunction<(Long) -> Int>>()!!(address(EncryptedAuthData))

fun SspiDecryptAuthIdentity(EncryptedAuthData: CValuesRef<*>?): Int = memScoped { SspiDecryptAuthIdentity(EncryptedAuthData?.getPointer(this)) }

fun SspiDecryptAuthIdentityEx(Options: UInt, EncryptedAuthData: CPointer<*>?): Int = proc(procs, 133, "SspiCli.dll", "SspiDecryptAuthIdentityEx").toCPointer<CFunction<(Int, Long) -> Int>>()!!(Options.toInt(), address(EncryptedAuthData))

fun SspiDecryptAuthIdentityEx(Options: UInt, EncryptedAuthData: CValuesRef<*>?): Int = memScoped { SspiDecryptAuthIdentityEx(Options, EncryptedAuthData?.getPointer(this)) }

fun SspiIsAuthIdentityEncrypted(EncryptedAuthData: CPointer<*>?): UByte = proc(procs, 134, "SECUR32.dll", "SspiIsAuthIdentityEncrypted").toCPointer<CFunction<(Long) -> Int>>()!!(address(EncryptedAuthData)).toUByte()

fun SspiIsAuthIdentityEncrypted(EncryptedAuthData: CValuesRef<*>?): UByte = memScoped { SspiIsAuthIdentityEncrypted(EncryptedAuthData?.getPointer(this)) }

fun SspiEncodeAuthIdentityAsStrings(pAuthIdentity: CPointer<*>?, ppszUserName: CPointer<*>?, ppszDomainName: CPointer<*>?, ppszPackedCredentialsString: CPointer<*>?): Int = proc(procs, 135, "SECUR32.dll", "SspiEncodeAuthIdentityAsStrings").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pAuthIdentity), address(ppszUserName), address(ppszDomainName), address(ppszPackedCredentialsString))

fun SspiEncodeAuthIdentityAsStrings(pAuthIdentity: CValuesRef<*>?, ppszUserName: CValuesRef<*>?, ppszDomainName: CValuesRef<*>?, ppszPackedCredentialsString: CValuesRef<*>?): Int = memScoped { SspiEncodeAuthIdentityAsStrings(pAuthIdentity?.getPointer(this), ppszUserName?.getPointer(this), ppszDomainName?.getPointer(this), ppszPackedCredentialsString?.getPointer(this)) }

fun SspiValidateAuthIdentity(AuthData: CPointer<*>?): Int = proc(procs, 136, "SECUR32.dll", "SspiValidateAuthIdentity").toCPointer<CFunction<(Long) -> Int>>()!!(address(AuthData))

fun SspiValidateAuthIdentity(AuthData: CValuesRef<*>?): Int = memScoped { SspiValidateAuthIdentity(AuthData?.getPointer(this)) }

fun SspiCopyAuthIdentity(AuthData: CPointer<*>?, AuthDataCopy: CPointer<*>?): Int = proc(procs, 137, "SECUR32.dll", "SspiCopyAuthIdentity").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(AuthData), address(AuthDataCopy))

fun SspiCopyAuthIdentity(AuthData: CValuesRef<*>?, AuthDataCopy: CValuesRef<*>?): Int = memScoped { SspiCopyAuthIdentity(AuthData?.getPointer(this), AuthDataCopy?.getPointer(this)) }

fun SspiFreeAuthIdentity(AuthData: CPointer<*>?): Unit = proc(procs, 138, "SECUR32.dll", "SspiFreeAuthIdentity").toCPointer<CFunction<(Long) -> Unit>>()!!(address(AuthData))

fun SspiFreeAuthIdentity(AuthData: CValuesRef<*>?): Unit = memScoped { SspiFreeAuthIdentity(AuthData?.getPointer(this)) }

fun SspiZeroAuthIdentity(AuthData: CPointer<*>?): Unit = proc(procs, 139, "SECUR32.dll", "SspiZeroAuthIdentity").toCPointer<CFunction<(Long) -> Unit>>()!!(address(AuthData))

fun SspiZeroAuthIdentity(AuthData: CValuesRef<*>?): Unit = memScoped { SspiZeroAuthIdentity(AuthData?.getPointer(this)) }

fun SspiLocalFree(DataBuffer: CPointer<*>?): Unit = proc(procs, 140, "SECUR32.dll", "SspiLocalFree").toCPointer<CFunction<(Long) -> Unit>>()!!(address(DataBuffer))

fun SspiLocalFree(DataBuffer: CValuesRef<*>?): Unit = memScoped { SspiLocalFree(DataBuffer?.getPointer(this)) }

fun SspiEncodeStringsAsAuthIdentity(pszUserName: CPointer<*>?, pszDomainName: CPointer<*>?, pszPackedCredentialsString: CPointer<*>?, ppAuthIdentity: CPointer<*>?): Int = proc(procs, 141, "SECUR32.dll", "SspiEncodeStringsAsAuthIdentity").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pszUserName), address(pszDomainName), address(pszPackedCredentialsString), address(ppAuthIdentity))

fun SspiEncodeStringsAsAuthIdentity(pszUserName: CValuesRef<*>?, pszDomainName: CValuesRef<*>?, pszPackedCredentialsString: CValuesRef<*>?, ppAuthIdentity: CValuesRef<*>?): Int = memScoped { SspiEncodeStringsAsAuthIdentity(pszUserName?.getPointer(this), pszDomainName?.getPointer(this), pszPackedCredentialsString?.getPointer(this), ppAuthIdentity?.getPointer(this)) }

fun SspiCompareAuthIdentities(AuthIdentity1: CPointer<*>?, AuthIdentity2: CPointer<*>?, SameSuppliedUser: CPointer<*>?, SameSuppliedIdentity: CPointer<*>?): Int = proc(procs, 142, "SECUR32.dll", "SspiCompareAuthIdentities").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(AuthIdentity1), address(AuthIdentity2), address(SameSuppliedUser), address(SameSuppliedIdentity))

fun SspiCompareAuthIdentities(AuthIdentity1: CValuesRef<*>?, AuthIdentity2: CValuesRef<*>?, SameSuppliedUser: CValuesRef<*>?, SameSuppliedIdentity: CValuesRef<*>?): Int = memScoped { SspiCompareAuthIdentities(AuthIdentity1?.getPointer(this), AuthIdentity2?.getPointer(this), SameSuppliedUser?.getPointer(this), SameSuppliedIdentity?.getPointer(this)) }

fun SspiMarshalAuthIdentity(AuthIdentity: CPointer<*>?, AuthIdentityLength: CPointer<*>?, AuthIdentityByteArray: CPointer<*>?): Int = proc(procs, 143, "SECUR32.dll", "SspiMarshalAuthIdentity").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(AuthIdentity), address(AuthIdentityLength), address(AuthIdentityByteArray))

fun SspiMarshalAuthIdentity(AuthIdentity: CValuesRef<*>?, AuthIdentityLength: CValuesRef<*>?, AuthIdentityByteArray: CValuesRef<*>?): Int = memScoped { SspiMarshalAuthIdentity(AuthIdentity?.getPointer(this), AuthIdentityLength?.getPointer(this), AuthIdentityByteArray?.getPointer(this)) }

fun SspiUnmarshalAuthIdentity(AuthIdentityLength: UInt, AuthIdentityByteArray: CPointer<*>?, ppAuthIdentity: CPointer<*>?): Int = proc(procs, 144, "SECUR32.dll", "SspiUnmarshalAuthIdentity").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(AuthIdentityLength.toInt(), address(AuthIdentityByteArray), address(ppAuthIdentity))

fun SspiUnmarshalAuthIdentity(AuthIdentityLength: UInt, AuthIdentityByteArray: CValuesRef<*>?, ppAuthIdentity: CValuesRef<*>?): Int = memScoped { SspiUnmarshalAuthIdentity(AuthIdentityLength, AuthIdentityByteArray?.getPointer(this), ppAuthIdentity?.getPointer(this)) }

fun SspiIsPromptingNeeded(ErrorOrNtStatus: UInt): UByte = proc(procs, 145, "credui.dll", "SspiIsPromptingNeeded").toCPointer<CFunction<(Int) -> Int>>()!!(ErrorOrNtStatus.toInt()).toUByte()

fun SspiGetTargetHostName(pszTargetName: CPointer<*>?, pszHostName: CPointer<*>?): Int = proc(procs, 146, "SECUR32.dll", "SspiGetTargetHostName").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pszTargetName), address(pszHostName))

fun SspiGetTargetHostName(pszTargetName: CValuesRef<*>?, pszHostName: CValuesRef<*>?): Int = memScoped { SspiGetTargetHostName(pszTargetName?.getPointer(this), pszHostName?.getPointer(this)) }

fun SspiExcludePackage(AuthIdentity: CPointer<*>?, pszPackageName: CPointer<*>?, ppNewAuthIdentity: CPointer<*>?): Int = proc(procs, 147, "SECUR32.dll", "SspiExcludePackage").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(AuthIdentity), address(pszPackageName), address(ppNewAuthIdentity))

fun SspiExcludePackage(AuthIdentity: CValuesRef<*>?, pszPackageName: CValuesRef<*>?, ppNewAuthIdentity: CValuesRef<*>?): Int = memScoped { SspiExcludePackage(AuthIdentity?.getPointer(this), pszPackageName?.getPointer(this), ppNewAuthIdentity?.getPointer(this)) }

fun SspiSetChannelBindingFlags(pBindings: CPointer<*>?, flags: UInt): Int = proc(procs, 148, "SspiCli.dll", "SspiSetChannelBindingFlags").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pBindings), flags.toInt())

fun SspiSetChannelBindingFlags(pBindings: CValuesRef<*>?, flags: UInt): Int = memScoped { SspiSetChannelBindingFlags(pBindings?.getPointer(this), flags) }

fun AddSecurityPackageA(pszPackageName: CPointer<*>?, pOptions: CPointer<*>?): Int = proc(procs, 149, "SECUR32.dll", "AddSecurityPackageA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pszPackageName), address(pOptions))

fun AddSecurityPackageA(pszPackageName: CValuesRef<*>?, pOptions: CValuesRef<*>?): Int = memScoped { AddSecurityPackageA(pszPackageName?.getPointer(this), pOptions?.getPointer(this)) }

fun AddSecurityPackageW(pszPackageName: CPointer<*>?, pOptions: CPointer<*>?): Int = proc(procs, 150, "SECUR32.dll", "AddSecurityPackageW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pszPackageName), address(pOptions))

fun AddSecurityPackageW(pszPackageName: CValuesRef<*>?, pOptions: CValuesRef<*>?): Int = memScoped { AddSecurityPackageW(pszPackageName?.getPointer(this), pOptions?.getPointer(this)) }

fun DeleteSecurityPackageA(pszPackageName: CPointer<*>?): Int = proc(procs, 151, "SECUR32.dll", "DeleteSecurityPackageA").toCPointer<CFunction<(Long) -> Int>>()!!(address(pszPackageName))

fun DeleteSecurityPackageA(pszPackageName: CValuesRef<*>?): Int = memScoped { DeleteSecurityPackageA(pszPackageName?.getPointer(this)) }

fun DeleteSecurityPackageW(pszPackageName: CPointer<*>?): Int = proc(procs, 152, "SECUR32.dll", "DeleteSecurityPackageW").toCPointer<CFunction<(Long) -> Int>>()!!(address(pszPackageName))

fun DeleteSecurityPackageW(pszPackageName: CValuesRef<*>?): Int = memScoped { DeleteSecurityPackageW(pszPackageName?.getPointer(this)) }

fun CredMarshalTargetInfo(InTargetInfo: CPointer<*>?, Buffer: CPointer<*>?, BufferSize: CPointer<*>?): Int = proc(procs, 153, "SECUR32.dll", "CredMarshalTargetInfo").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(InTargetInfo), address(Buffer), address(BufferSize))

fun CredMarshalTargetInfo(InTargetInfo: CValuesRef<*>?, Buffer: CValuesRef<*>?, BufferSize: CValuesRef<*>?): Int = memScoped { CredMarshalTargetInfo(InTargetInfo?.getPointer(this), Buffer?.getPointer(this), BufferSize?.getPointer(this)) }

fun CredUnmarshalTargetInfo(Buffer: CPointer<*>?, BufferSize: UInt, RetTargetInfo: CPointer<*>?, RetActualSize: CPointer<*>?): Int = proc(procs, 154, "SECUR32.dll", "CredUnmarshalTargetInfo").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(Buffer), BufferSize.toInt(), address(RetTargetInfo), address(RetActualSize))

fun CredUnmarshalTargetInfo(Buffer: CValuesRef<*>?, BufferSize: UInt, RetTargetInfo: CValuesRef<*>?, RetActualSize: CValuesRef<*>?): Int = memScoped { CredUnmarshalTargetInfo(Buffer?.getPointer(this), BufferSize, RetTargetInfo?.getPointer(this), RetActualSize?.getPointer(this)) }

fun SslEmptyCacheA(pszTargetName: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 155, "SCHANNEL.dll", "SslEmptyCacheA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pszTargetName), dwFlags.toInt())

fun SslEmptyCacheA(pszTargetName: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SslEmptyCacheA(pszTargetName?.getPointer(this), dwFlags) }

fun SslEmptyCacheW(pszTargetName: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 156, "SCHANNEL.dll", "SslEmptyCacheW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pszTargetName), dwFlags.toInt())

fun SslEmptyCacheW(pszTargetName: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SslEmptyCacheW(pszTargetName?.getPointer(this), dwFlags) }

fun SslGenerateRandomBits(pRandomData: CPointer<*>?, cRandomData: Int): Unit = proc(procs, 157, "SCHANNEL.dll", "SslGenerateRandomBits").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(pRandomData), cRandomData)

fun SslGenerateRandomBits(pRandomData: CValuesRef<*>?, cRandomData: Int): Unit = memScoped { SslGenerateRandomBits(pRandomData?.getPointer(this), cRandomData) }

fun SslCrackCertificate(pbCertificate: CPointer<*>?, cbCertificate: UInt, dwFlags: UInt, ppCertificate: CPointer<*>?): Int = proc(procs, 158, "SCHANNEL.dll", "SslCrackCertificate").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(pbCertificate), cbCertificate.toInt(), dwFlags.toInt(), address(ppCertificate))

fun SslCrackCertificate(pbCertificate: CValuesRef<*>?, cbCertificate: UInt, dwFlags: UInt, ppCertificate: CValuesRef<*>?): Int = memScoped { SslCrackCertificate(pbCertificate?.getPointer(this), cbCertificate, dwFlags, ppCertificate?.getPointer(this)) }

fun SslFreeCertificate(pCertificate: CPointer<*>?): Unit = proc(procs, 159, "SCHANNEL.dll", "SslFreeCertificate").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pCertificate))

fun SslFreeCertificate(pCertificate: CValuesRef<*>?): Unit = memScoped { SslFreeCertificate(pCertificate?.getPointer(this)) }

fun SslGetMaximumKeySize(Reserved: UInt): UInt = proc(procs, 160, "SCHANNEL.dll", "SslGetMaximumKeySize").toCPointer<CFunction<(Int) -> Int>>()!!(Reserved.toInt()).toUInt()

fun SslGetServerIdentity(ClientHello: CPointer<*>?, ClientHelloSize: UInt, ServerIdentity: CPointer<*>?, ServerIdentitySize: CPointer<*>?, Flags: UInt): Int = proc(procs, 161, "SCHANNEL.dll", "SslGetServerIdentity").toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(ClientHello), ClientHelloSize.toInt(), address(ServerIdentity), address(ServerIdentitySize), Flags.toInt())

fun SslGetServerIdentity(ClientHello: CValuesRef<*>?, ClientHelloSize: UInt, ServerIdentity: CValuesRef<*>?, ServerIdentitySize: CValuesRef<*>?, Flags: UInt): Int = memScoped { SslGetServerIdentity(ClientHello?.getPointer(this), ClientHelloSize, ServerIdentity?.getPointer(this), ServerIdentitySize?.getPointer(this), Flags) }

fun SslGetExtensions(clientHello: CPointer<*>?, clientHelloByteSize: UInt, genericExtensions: CPointer<*>?, genericExtensionsCount: UByte, bytesToRead: CPointer<*>?, flags: Int): Int = proc(procs, 162, "SCHANNEL.dll", "SslGetExtensions").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(clientHello), clientHelloByteSize.toInt(), address(genericExtensions), genericExtensionsCount.toInt(), address(bytesToRead), flags)

fun SslGetExtensions(clientHello: CValuesRef<*>?, clientHelloByteSize: UInt, genericExtensions: CValuesRef<*>?, genericExtensionsCount: UByte, bytesToRead: CValuesRef<*>?, flags: Int): Int = memScoped { SslGetExtensions(clientHello?.getPointer(this), clientHelloByteSize, genericExtensions?.getPointer(this), genericExtensionsCount, bytesToRead?.getPointer(this), flags) }

fun SslDeserializeCertificateStore(SerializedCertificateStore: CValue<windows.win32.security.cryptography.CRYPT_INTEGER_BLOB>, ppCertContext: CPointer<*>?): Int = memScoped { proc(procs, 163, "SCHANNEL.dll", "SslDeserializeCertificateStore").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(SerializedCertificateStore.getPointer(this), sizeOf<windows.win32.security.cryptography.CRYPT_INTEGER_BLOB>()), address(ppCertContext)) }

fun SslDeserializeCertificateStore(SerializedCertificateStore: CValue<windows.win32.security.cryptography.CRYPT_INTEGER_BLOB>, ppCertContext: CValuesRef<*>?): Int = memScoped { SslDeserializeCertificateStore(SerializedCertificateStore, ppCertContext?.getPointer(this)) }

fun TokenBindingGenerateBinding(keyType: Int, targetURL: CPointer<*>?, bindingType: Int, tlsEKM: CPointer<*>?, tlsEKMSize: UInt, extensionFormat: Int, extensionData: CPointer<*>?, tokenBinding: CPointer<*>?, tokenBindingSize: CPointer<*>?, resultData: CPointer<*>?): Int = proc(procs, 164, "TOKENBINDING.dll", "TokenBindingGenerateBinding").toCPointer<CFunction<(Int, Long, Int, Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(keyType, address(targetURL), bindingType, address(tlsEKM), tlsEKMSize.toInt(), extensionFormat, address(extensionData), address(tokenBinding), address(tokenBindingSize), address(resultData))

fun TokenBindingGenerateBinding(keyType: Int, targetURL: CValuesRef<*>?, bindingType: Int, tlsEKM: CValuesRef<*>?, tlsEKMSize: UInt, extensionFormat: Int, extensionData: CValuesRef<*>?, tokenBinding: CValuesRef<*>?, tokenBindingSize: CValuesRef<*>?, resultData: CValuesRef<*>?): Int = memScoped { TokenBindingGenerateBinding(keyType, targetURL?.getPointer(this), bindingType, tlsEKM?.getPointer(this), tlsEKMSize, extensionFormat, extensionData?.getPointer(this), tokenBinding?.getPointer(this), tokenBindingSize?.getPointer(this), resultData?.getPointer(this)) }

fun TokenBindingGenerateMessage(tokenBindings: CPointer<*>?, tokenBindingsSize: CPointer<*>?, tokenBindingsCount: UInt, tokenBindingMessage: CPointer<*>?, tokenBindingMessageSize: CPointer<*>?): Int = proc(procs, 165, "TOKENBINDING.dll", "TokenBindingGenerateMessage").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(tokenBindings), address(tokenBindingsSize), tokenBindingsCount.toInt(), address(tokenBindingMessage), address(tokenBindingMessageSize))

fun TokenBindingGenerateMessage(tokenBindings: CValuesRef<*>?, tokenBindingsSize: CValuesRef<*>?, tokenBindingsCount: UInt, tokenBindingMessage: CValuesRef<*>?, tokenBindingMessageSize: CValuesRef<*>?): Int = memScoped { TokenBindingGenerateMessage(tokenBindings?.getPointer(this), tokenBindingsSize?.getPointer(this), tokenBindingsCount, tokenBindingMessage?.getPointer(this), tokenBindingMessageSize?.getPointer(this)) }

fun TokenBindingVerifyMessage(tokenBindingMessage: CPointer<*>?, tokenBindingMessageSize: UInt, keyType: Int, tlsEKM: CPointer<*>?, tlsEKMSize: UInt, resultList: CPointer<*>?): Int = proc(procs, 166, "TOKENBINDING.dll", "TokenBindingVerifyMessage").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(tokenBindingMessage), tokenBindingMessageSize.toInt(), keyType, address(tlsEKM), tlsEKMSize.toInt(), address(resultList))

fun TokenBindingVerifyMessage(tokenBindingMessage: CValuesRef<*>?, tokenBindingMessageSize: UInt, keyType: Int, tlsEKM: CValuesRef<*>?, tlsEKMSize: UInt, resultList: CValuesRef<*>?): Int = memScoped { TokenBindingVerifyMessage(tokenBindingMessage?.getPointer(this), tokenBindingMessageSize, keyType, tlsEKM?.getPointer(this), tlsEKMSize, resultList?.getPointer(this)) }

fun TokenBindingGetKeyTypesClient(keyTypes: CPointer<*>?): Int = proc(procs, 167, "TOKENBINDING.dll", "TokenBindingGetKeyTypesClient").toCPointer<CFunction<(Long) -> Int>>()!!(address(keyTypes))

fun TokenBindingGetKeyTypesClient(keyTypes: CValuesRef<*>?): Int = memScoped { TokenBindingGetKeyTypesClient(keyTypes?.getPointer(this)) }

fun TokenBindingGetKeyTypesServer(keyTypes: CPointer<*>?): Int = proc(procs, 168, "TOKENBINDING.dll", "TokenBindingGetKeyTypesServer").toCPointer<CFunction<(Long) -> Int>>()!!(address(keyTypes))

fun TokenBindingGetKeyTypesServer(keyTypes: CValuesRef<*>?): Int = memScoped { TokenBindingGetKeyTypesServer(keyTypes?.getPointer(this)) }

fun TokenBindingDeleteBinding(targetURL: CPointer<*>?): Int = proc(procs, 169, "TOKENBINDING.dll", "TokenBindingDeleteBinding").toCPointer<CFunction<(Long) -> Int>>()!!(address(targetURL))

fun TokenBindingDeleteBinding(targetURL: CValuesRef<*>?): Int = memScoped { TokenBindingDeleteBinding(targetURL?.getPointer(this)) }

fun TokenBindingDeleteAllBindings(): Int = proc(procs, 170, "TOKENBINDING.dll", "TokenBindingDeleteAllBindings").toCPointer<CFunction<() -> Int>>()!!()

fun TokenBindingGenerateID(keyType: Int, publicKey: CPointer<*>?, publicKeySize: UInt, resultData: CPointer<*>?): Int = proc(procs, 171, "TOKENBINDING.dll", "TokenBindingGenerateID").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(keyType, address(publicKey), publicKeySize.toInt(), address(resultData))

fun TokenBindingGenerateID(keyType: Int, publicKey: CValuesRef<*>?, publicKeySize: UInt, resultData: CValuesRef<*>?): Int = memScoped { TokenBindingGenerateID(keyType, publicKey?.getPointer(this), publicKeySize, resultData?.getPointer(this)) }

fun TokenBindingGenerateIDForUri(keyType: Int, targetUri: CPointer<*>?, resultData: CPointer<*>?): Int = proc(procs, 172, "TOKENBINDING.dll", "TokenBindingGenerateIDForUri").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(keyType, address(targetUri), address(resultData))

fun TokenBindingGenerateIDForUri(keyType: Int, targetUri: CValuesRef<*>?, resultData: CValuesRef<*>?): Int = memScoped { TokenBindingGenerateIDForUri(keyType, targetUri?.getPointer(this), resultData?.getPointer(this)) }

fun TokenBindingGetHighestSupportedVersion(majorVersion: CPointer<*>?, minorVersion: CPointer<*>?): Int = proc(procs, 173, "TOKENBINDING.dll", "TokenBindingGetHighestSupportedVersion").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(majorVersion), address(minorVersion))

fun TokenBindingGetHighestSupportedVersion(majorVersion: CValuesRef<*>?, minorVersion: CValuesRef<*>?): Int = memScoped { TokenBindingGetHighestSupportedVersion(majorVersion?.getPointer(this), minorVersion?.getPointer(this)) }

fun GetUserNameExA(NameFormat: Int, lpNameBuffer: CPointer<*>?, nSize: CPointer<*>?): UByte = proc(procs, 174, "SECUR32.dll", "GetUserNameExA").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(NameFormat, address(lpNameBuffer), address(nSize)).toUByte()

fun GetUserNameExA(NameFormat: Int, lpNameBuffer: CValuesRef<*>?, nSize: CValuesRef<*>?): UByte = memScoped { GetUserNameExA(NameFormat, lpNameBuffer?.getPointer(this), nSize?.getPointer(this)) }

fun GetUserNameExW(NameFormat: Int, lpNameBuffer: CPointer<*>?, nSize: CPointer<*>?): UByte = proc(procs, 175, "SECUR32.dll", "GetUserNameExW").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(NameFormat, address(lpNameBuffer), address(nSize)).toUByte()

fun GetUserNameExW(NameFormat: Int, lpNameBuffer: CValuesRef<*>?, nSize: CValuesRef<*>?): UByte = memScoped { GetUserNameExW(NameFormat, lpNameBuffer?.getPointer(this), nSize?.getPointer(this)) }

fun GetComputerObjectNameA(NameFormat: Int, lpNameBuffer: CPointer<*>?, nSize: CPointer<*>?): UByte = proc(procs, 176, "SECUR32.dll", "GetComputerObjectNameA").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(NameFormat, address(lpNameBuffer), address(nSize)).toUByte()

fun GetComputerObjectNameA(NameFormat: Int, lpNameBuffer: CValuesRef<*>?, nSize: CValuesRef<*>?): UByte = memScoped { GetComputerObjectNameA(NameFormat, lpNameBuffer?.getPointer(this), nSize?.getPointer(this)) }

fun GetComputerObjectNameW(NameFormat: Int, lpNameBuffer: CPointer<*>?, nSize: CPointer<*>?): UByte = proc(procs, 177, "SECUR32.dll", "GetComputerObjectNameW").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(NameFormat, address(lpNameBuffer), address(nSize)).toUByte()

fun GetComputerObjectNameW(NameFormat: Int, lpNameBuffer: CValuesRef<*>?, nSize: CValuesRef<*>?): UByte = memScoped { GetComputerObjectNameW(NameFormat, lpNameBuffer?.getPointer(this), nSize?.getPointer(this)) }

fun TranslateNameA(lpAccountName: CPointer<*>?, AccountNameFormat: Int, DesiredNameFormat: Int, lpTranslatedName: CPointer<*>?, nSize: CPointer<*>?): UByte = proc(procs, 178, "SECUR32.dll", "TranslateNameA").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(lpAccountName), AccountNameFormat, DesiredNameFormat, address(lpTranslatedName), address(nSize)).toUByte()

fun TranslateNameA(lpAccountName: CValuesRef<*>?, AccountNameFormat: Int, DesiredNameFormat: Int, lpTranslatedName: CValuesRef<*>?, nSize: CValuesRef<*>?): UByte = memScoped { TranslateNameA(lpAccountName?.getPointer(this), AccountNameFormat, DesiredNameFormat, lpTranslatedName?.getPointer(this), nSize?.getPointer(this)) }

fun TranslateNameW(lpAccountName: CPointer<*>?, AccountNameFormat: Int, DesiredNameFormat: Int, lpTranslatedName: CPointer<*>?, nSize: CPointer<*>?): UByte = proc(procs, 179, "SECUR32.dll", "TranslateNameW").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(lpAccountName), AccountNameFormat, DesiredNameFormat, address(lpTranslatedName), address(nSize)).toUByte()

fun TranslateNameW(lpAccountName: CValuesRef<*>?, AccountNameFormat: Int, DesiredNameFormat: Int, lpTranslatedName: CValuesRef<*>?, nSize: CValuesRef<*>?): UByte = memScoped { TranslateNameW(lpAccountName?.getPointer(this), AccountNameFormat, DesiredNameFormat, lpTranslatedName?.getPointer(this), nSize?.getPointer(this)) }

fun SLOpen(phSLC: CPointer<*>?): Int = proc(procs, 180, "SLC.dll", "SLOpen").toCPointer<CFunction<(Long) -> Int>>()!!(address(phSLC))

fun SLOpen(phSLC: CValuesRef<*>?): Int = memScoped { SLOpen(phSLC?.getPointer(this)) }

fun SLClose(hSLC: CPointer<*>?): Int = proc(procs, 181, "SLC.dll", "SLClose").toCPointer<CFunction<(Long) -> Int>>()!!(address(hSLC))

fun SLClose(hSLC: CValuesRef<*>?): Int = memScoped { SLClose(hSLC?.getPointer(this)) }

fun SLInstallProofOfPurchase(hSLC: CPointer<*>?, pwszPKeyAlgorithm: CPointer<*>?, pwszPKeyString: CPointer<*>?, cbPKeySpecificData: UInt, pbPKeySpecificData: CPointer<*>?, pPkeyId: CPointer<*>?): Int = proc(procs, 182, "SLC.dll", "SLInstallProofOfPurchase").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(hSLC), address(pwszPKeyAlgorithm), address(pwszPKeyString), cbPKeySpecificData.toInt(), address(pbPKeySpecificData), address(pPkeyId))

fun SLInstallProofOfPurchase(hSLC: CValuesRef<*>?, pwszPKeyAlgorithm: CValuesRef<*>?, pwszPKeyString: CValuesRef<*>?, cbPKeySpecificData: UInt, pbPKeySpecificData: CValuesRef<*>?, pPkeyId: CValuesRef<*>?): Int = memScoped { SLInstallProofOfPurchase(hSLC?.getPointer(this), pwszPKeyAlgorithm?.getPointer(this), pwszPKeyString?.getPointer(this), cbPKeySpecificData, pbPKeySpecificData?.getPointer(this), pPkeyId?.getPointer(this)) }

fun SLUninstallProofOfPurchase(hSLC: CPointer<*>?, pPKeyId: CPointer<*>?): Int = proc(procs, 183, "SLC.dll", "SLUninstallProofOfPurchase").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hSLC), address(pPKeyId))

fun SLUninstallProofOfPurchase(hSLC: CValuesRef<*>?, pPKeyId: CValuesRef<*>?): Int = memScoped { SLUninstallProofOfPurchase(hSLC?.getPointer(this), pPKeyId?.getPointer(this)) }

fun SLInstallLicense(hSLC: CPointer<*>?, cbLicenseBlob: UInt, pbLicenseBlob: CPointer<*>?, pLicenseFileId: CPointer<*>?): Int = proc(procs, 184, "SLC.dll", "SLInstallLicense").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hSLC), cbLicenseBlob.toInt(), address(pbLicenseBlob), address(pLicenseFileId))

fun SLInstallLicense(hSLC: CValuesRef<*>?, cbLicenseBlob: UInt, pbLicenseBlob: CValuesRef<*>?, pLicenseFileId: CValuesRef<*>?): Int = memScoped { SLInstallLicense(hSLC?.getPointer(this), cbLicenseBlob, pbLicenseBlob?.getPointer(this), pLicenseFileId?.getPointer(this)) }

fun SLUninstallLicense(hSLC: CPointer<*>?, pLicenseFileId: CPointer<*>?): Int = proc(procs, 185, "SLC.dll", "SLUninstallLicense").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hSLC), address(pLicenseFileId))

fun SLUninstallLicense(hSLC: CValuesRef<*>?, pLicenseFileId: CValuesRef<*>?): Int = memScoped { SLUninstallLicense(hSLC?.getPointer(this), pLicenseFileId?.getPointer(this)) }

fun SLConsumeRight(hSLC: CPointer<*>?, pAppId: CPointer<*>?, pProductSkuId: CPointer<*>?, pwszRightName: CPointer<*>?, pvReserved: CPointer<*>?): Int = proc(procs, 186, "SLC.dll", "SLConsumeRight").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hSLC), address(pAppId), address(pProductSkuId), address(pwszRightName), address(pvReserved))

fun SLConsumeRight(hSLC: CValuesRef<*>?, pAppId: CValuesRef<*>?, pProductSkuId: CValuesRef<*>?, pwszRightName: CValuesRef<*>?, pvReserved: CValuesRef<*>?): Int = memScoped { SLConsumeRight(hSLC?.getPointer(this), pAppId?.getPointer(this), pProductSkuId?.getPointer(this), pwszRightName?.getPointer(this), pvReserved?.getPointer(this)) }

fun SLGetProductSkuInformation(hSLC: CPointer<*>?, pProductSkuId: CPointer<*>?, pwszValueName: CPointer<*>?, peDataType: CPointer<*>?, pcbValue: CPointer<*>?, ppbValue: CPointer<*>?): Int = proc(procs, 187, "SLC.dll", "SLGetProductSkuInformation").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hSLC), address(pProductSkuId), address(pwszValueName), address(peDataType), address(pcbValue), address(ppbValue))

fun SLGetProductSkuInformation(hSLC: CValuesRef<*>?, pProductSkuId: CValuesRef<*>?, pwszValueName: CValuesRef<*>?, peDataType: CValuesRef<*>?, pcbValue: CValuesRef<*>?, ppbValue: CValuesRef<*>?): Int = memScoped { SLGetProductSkuInformation(hSLC?.getPointer(this), pProductSkuId?.getPointer(this), pwszValueName?.getPointer(this), peDataType?.getPointer(this), pcbValue?.getPointer(this), ppbValue?.getPointer(this)) }

fun SLGetPKeyInformation(hSLC: CPointer<*>?, pPKeyId: CPointer<*>?, pwszValueName: CPointer<*>?, peDataType: CPointer<*>?, pcbValue: CPointer<*>?, ppbValue: CPointer<*>?): Int = proc(procs, 188, "SLC.dll", "SLGetPKeyInformation").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hSLC), address(pPKeyId), address(pwszValueName), address(peDataType), address(pcbValue), address(ppbValue))

fun SLGetPKeyInformation(hSLC: CValuesRef<*>?, pPKeyId: CValuesRef<*>?, pwszValueName: CValuesRef<*>?, peDataType: CValuesRef<*>?, pcbValue: CValuesRef<*>?, ppbValue: CValuesRef<*>?): Int = memScoped { SLGetPKeyInformation(hSLC?.getPointer(this), pPKeyId?.getPointer(this), pwszValueName?.getPointer(this), peDataType?.getPointer(this), pcbValue?.getPointer(this), ppbValue?.getPointer(this)) }

fun SLGetLicenseInformation(hSLC: CPointer<*>?, pSLLicenseId: CPointer<*>?, pwszValueName: CPointer<*>?, peDataType: CPointer<*>?, pcbValue: CPointer<*>?, ppbValue: CPointer<*>?): Int = proc(procs, 189, "SLC.dll", "SLGetLicenseInformation").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hSLC), address(pSLLicenseId), address(pwszValueName), address(peDataType), address(pcbValue), address(ppbValue))

fun SLGetLicenseInformation(hSLC: CValuesRef<*>?, pSLLicenseId: CValuesRef<*>?, pwszValueName: CValuesRef<*>?, peDataType: CValuesRef<*>?, pcbValue: CValuesRef<*>?, ppbValue: CValuesRef<*>?): Int = memScoped { SLGetLicenseInformation(hSLC?.getPointer(this), pSLLicenseId?.getPointer(this), pwszValueName?.getPointer(this), peDataType?.getPointer(this), pcbValue?.getPointer(this), ppbValue?.getPointer(this)) }

fun SLGetLicensingStatusInformation(hSLC: CPointer<*>?, pAppID: CPointer<*>?, pProductSkuId: CPointer<*>?, pwszRightName: CPointer<*>?, pnStatusCount: CPointer<*>?, ppLicensingStatus: CPointer<*>?): Int = proc(procs, 190, "SLC.dll", "SLGetLicensingStatusInformation").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hSLC), address(pAppID), address(pProductSkuId), address(pwszRightName), address(pnStatusCount), address(ppLicensingStatus))

fun SLGetLicensingStatusInformation(hSLC: CValuesRef<*>?, pAppID: CValuesRef<*>?, pProductSkuId: CValuesRef<*>?, pwszRightName: CValuesRef<*>?, pnStatusCount: CValuesRef<*>?, ppLicensingStatus: CValuesRef<*>?): Int = memScoped { SLGetLicensingStatusInformation(hSLC?.getPointer(this), pAppID?.getPointer(this), pProductSkuId?.getPointer(this), pwszRightName?.getPointer(this), pnStatusCount?.getPointer(this), ppLicensingStatus?.getPointer(this)) }

fun SLGetPolicyInformation(hSLC: CPointer<*>?, pwszValueName: CPointer<*>?, peDataType: CPointer<*>?, pcbValue: CPointer<*>?, ppbValue: CPointer<*>?): Int = proc(procs, 191, "SLC.dll", "SLGetPolicyInformation").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hSLC), address(pwszValueName), address(peDataType), address(pcbValue), address(ppbValue))

fun SLGetPolicyInformation(hSLC: CValuesRef<*>?, pwszValueName: CValuesRef<*>?, peDataType: CValuesRef<*>?, pcbValue: CValuesRef<*>?, ppbValue: CValuesRef<*>?): Int = memScoped { SLGetPolicyInformation(hSLC?.getPointer(this), pwszValueName?.getPointer(this), peDataType?.getPointer(this), pcbValue?.getPointer(this), ppbValue?.getPointer(this)) }

fun SLGetPolicyInformationDWORD(hSLC: CPointer<*>?, pwszValueName: CPointer<*>?, pdwValue: CPointer<*>?): Int = proc(procs, 192, "SLC.dll", "SLGetPolicyInformationDWORD").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hSLC), address(pwszValueName), address(pdwValue))

fun SLGetPolicyInformationDWORD(hSLC: CValuesRef<*>?, pwszValueName: CValuesRef<*>?, pdwValue: CValuesRef<*>?): Int = memScoped { SLGetPolicyInformationDWORD(hSLC?.getPointer(this), pwszValueName?.getPointer(this), pdwValue?.getPointer(this)) }

fun SLGetServiceInformation(hSLC: CPointer<*>?, pwszValueName: CPointer<*>?, peDataType: CPointer<*>?, pcbValue: CPointer<*>?, ppbValue: CPointer<*>?): Int = proc(procs, 193, "SLC.dll", "SLGetServiceInformation").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hSLC), address(pwszValueName), address(peDataType), address(pcbValue), address(ppbValue))

fun SLGetServiceInformation(hSLC: CValuesRef<*>?, pwszValueName: CValuesRef<*>?, peDataType: CValuesRef<*>?, pcbValue: CValuesRef<*>?, ppbValue: CValuesRef<*>?): Int = memScoped { SLGetServiceInformation(hSLC?.getPointer(this), pwszValueName?.getPointer(this), peDataType?.getPointer(this), pcbValue?.getPointer(this), ppbValue?.getPointer(this)) }

fun SLGetApplicationInformation(hSLC: CPointer<*>?, pApplicationId: CPointer<*>?, pwszValueName: CPointer<*>?, peDataType: CPointer<*>?, pcbValue: CPointer<*>?, ppbValue: CPointer<*>?): Int = proc(procs, 194, "SLC.dll", "SLGetApplicationInformation").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hSLC), address(pApplicationId), address(pwszValueName), address(peDataType), address(pcbValue), address(ppbValue))

fun SLGetApplicationInformation(hSLC: CValuesRef<*>?, pApplicationId: CValuesRef<*>?, pwszValueName: CValuesRef<*>?, peDataType: CValuesRef<*>?, pcbValue: CValuesRef<*>?, ppbValue: CValuesRef<*>?): Int = memScoped { SLGetApplicationInformation(hSLC?.getPointer(this), pApplicationId?.getPointer(this), pwszValueName?.getPointer(this), peDataType?.getPointer(this), pcbValue?.getPointer(this), ppbValue?.getPointer(this)) }

fun SLActivateProduct(hSLC: CPointer<*>?, pProductSkuId: CPointer<*>?, cbAppSpecificData: UInt, pvAppSpecificData: CPointer<*>?, pActivationInfo: CPointer<*>?, pwszProxyServer: CPointer<*>?, wProxyPort: UShort): Int = proc(procs, 195, "slcext.dll", "SLActivateProduct").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Int) -> Int>>()!!(address(hSLC), address(pProductSkuId), cbAppSpecificData.toInt(), address(pvAppSpecificData), address(pActivationInfo), address(pwszProxyServer), wProxyPort.toInt())

fun SLActivateProduct(hSLC: CValuesRef<*>?, pProductSkuId: CValuesRef<*>?, cbAppSpecificData: UInt, pvAppSpecificData: CValuesRef<*>?, pActivationInfo: CValuesRef<*>?, pwszProxyServer: CValuesRef<*>?, wProxyPort: UShort): Int = memScoped { SLActivateProduct(hSLC?.getPointer(this), pProductSkuId?.getPointer(this), cbAppSpecificData, pvAppSpecificData?.getPointer(this), pActivationInfo?.getPointer(this), pwszProxyServer?.getPointer(this), wProxyPort) }

fun SLGetServerStatus(pwszServerURL: CPointer<*>?, pwszAcquisitionType: CPointer<*>?, pwszProxyServer: CPointer<*>?, wProxyPort: UShort, phrStatus: CPointer<*>?): Int = proc(procs, 196, "slcext.dll", "SLGetServerStatus").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(pwszServerURL), address(pwszAcquisitionType), address(pwszProxyServer), wProxyPort.toInt(), address(phrStatus))

fun SLGetServerStatus(pwszServerURL: CValuesRef<*>?, pwszAcquisitionType: CValuesRef<*>?, pwszProxyServer: CValuesRef<*>?, wProxyPort: UShort, phrStatus: CValuesRef<*>?): Int = memScoped { SLGetServerStatus(pwszServerURL?.getPointer(this), pwszAcquisitionType?.getPointer(this), pwszProxyServer?.getPointer(this), wProxyPort, phrStatus?.getPointer(this)) }

fun SLGenerateOfflineInstallationId(hSLC: CPointer<*>?, pProductSkuId: CPointer<*>?, ppwszInstallationId: CPointer<*>?): Int = proc(procs, 197, "SLC.dll", "SLGenerateOfflineInstallationId").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hSLC), address(pProductSkuId), address(ppwszInstallationId))

fun SLGenerateOfflineInstallationId(hSLC: CValuesRef<*>?, pProductSkuId: CValuesRef<*>?, ppwszInstallationId: CValuesRef<*>?): Int = memScoped { SLGenerateOfflineInstallationId(hSLC?.getPointer(this), pProductSkuId?.getPointer(this), ppwszInstallationId?.getPointer(this)) }

fun SLGenerateOfflineInstallationIdEx(hSLC: CPointer<*>?, pProductSkuId: CPointer<*>?, pActivationInfo: CPointer<*>?, ppwszInstallationId: CPointer<*>?): Int = proc(procs, 198, "SLC.dll", "SLGenerateOfflineInstallationIdEx").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hSLC), address(pProductSkuId), address(pActivationInfo), address(ppwszInstallationId))

fun SLGenerateOfflineInstallationIdEx(hSLC: CValuesRef<*>?, pProductSkuId: CValuesRef<*>?, pActivationInfo: CValuesRef<*>?, ppwszInstallationId: CValuesRef<*>?): Int = memScoped { SLGenerateOfflineInstallationIdEx(hSLC?.getPointer(this), pProductSkuId?.getPointer(this), pActivationInfo?.getPointer(this), ppwszInstallationId?.getPointer(this)) }

fun SLDepositOfflineConfirmationId(hSLC: CPointer<*>?, pProductSkuId: CPointer<*>?, pwszInstallationId: CPointer<*>?, pwszConfirmationId: CPointer<*>?): Int = proc(procs, 199, "SLC.dll", "SLDepositOfflineConfirmationId").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hSLC), address(pProductSkuId), address(pwszInstallationId), address(pwszConfirmationId))

fun SLDepositOfflineConfirmationId(hSLC: CValuesRef<*>?, pProductSkuId: CValuesRef<*>?, pwszInstallationId: CValuesRef<*>?, pwszConfirmationId: CValuesRef<*>?): Int = memScoped { SLDepositOfflineConfirmationId(hSLC?.getPointer(this), pProductSkuId?.getPointer(this), pwszInstallationId?.getPointer(this), pwszConfirmationId?.getPointer(this)) }

fun SLDepositOfflineConfirmationIdEx(hSLC: CPointer<*>?, pProductSkuId: CPointer<*>?, pActivationInfo: CPointer<*>?, pwszInstallationId: CPointer<*>?, pwszConfirmationId: CPointer<*>?): Int = proc(procs, 200, "SLC.dll", "SLDepositOfflineConfirmationIdEx").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hSLC), address(pProductSkuId), address(pActivationInfo), address(pwszInstallationId), address(pwszConfirmationId))

fun SLDepositOfflineConfirmationIdEx(hSLC: CValuesRef<*>?, pProductSkuId: CValuesRef<*>?, pActivationInfo: CValuesRef<*>?, pwszInstallationId: CValuesRef<*>?, pwszConfirmationId: CValuesRef<*>?): Int = memScoped { SLDepositOfflineConfirmationIdEx(hSLC?.getPointer(this), pProductSkuId?.getPointer(this), pActivationInfo?.getPointer(this), pwszInstallationId?.getPointer(this), pwszConfirmationId?.getPointer(this)) }

fun SLGetPKeyId(hSLC: CPointer<*>?, pwszPKeyAlgorithm: CPointer<*>?, pwszPKeyString: CPointer<*>?, cbPKeySpecificData: UInt, pbPKeySpecificData: CPointer<*>?, pPKeyId: CPointer<*>?): Int = proc(procs, 201, "SLC.dll", "SLGetPKeyId").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(hSLC), address(pwszPKeyAlgorithm), address(pwszPKeyString), cbPKeySpecificData.toInt(), address(pbPKeySpecificData), address(pPKeyId))

fun SLGetPKeyId(hSLC: CValuesRef<*>?, pwszPKeyAlgorithm: CValuesRef<*>?, pwszPKeyString: CValuesRef<*>?, cbPKeySpecificData: UInt, pbPKeySpecificData: CValuesRef<*>?, pPKeyId: CValuesRef<*>?): Int = memScoped { SLGetPKeyId(hSLC?.getPointer(this), pwszPKeyAlgorithm?.getPointer(this), pwszPKeyString?.getPointer(this), cbPKeySpecificData, pbPKeySpecificData?.getPointer(this), pPKeyId?.getPointer(this)) }

fun SLGetInstalledProductKeyIds(hSLC: CPointer<*>?, pProductSkuId: CPointer<*>?, pnProductKeyIds: CPointer<*>?, ppProductKeyIds: CPointer<*>?): Int = proc(procs, 202, "SLC.dll", "SLGetInstalledProductKeyIds").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hSLC), address(pProductSkuId), address(pnProductKeyIds), address(ppProductKeyIds))

fun SLGetInstalledProductKeyIds(hSLC: CValuesRef<*>?, pProductSkuId: CValuesRef<*>?, pnProductKeyIds: CValuesRef<*>?, ppProductKeyIds: CValuesRef<*>?): Int = memScoped { SLGetInstalledProductKeyIds(hSLC?.getPointer(this), pProductSkuId?.getPointer(this), pnProductKeyIds?.getPointer(this), ppProductKeyIds?.getPointer(this)) }

fun SLSetCurrentProductKey(hSLC: CPointer<*>?, pProductSkuId: CPointer<*>?, pProductKeyId: CPointer<*>?): Int = proc(procs, 203, "SLC.dll", "SLSetCurrentProductKey").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hSLC), address(pProductSkuId), address(pProductKeyId))

fun SLSetCurrentProductKey(hSLC: CValuesRef<*>?, pProductSkuId: CValuesRef<*>?, pProductKeyId: CValuesRef<*>?): Int = memScoped { SLSetCurrentProductKey(hSLC?.getPointer(this), pProductSkuId?.getPointer(this), pProductKeyId?.getPointer(this)) }

fun SLGetSLIDList(hSLC: CPointer<*>?, eQueryIdType: Int, pQueryId: CPointer<*>?, eReturnIdType: Int, pnReturnIds: CPointer<*>?, ppReturnIds: CPointer<*>?): Int = proc(procs, 204, "SLC.dll", "SLGetSLIDList").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(hSLC), eQueryIdType, address(pQueryId), eReturnIdType, address(pnReturnIds), address(ppReturnIds))

fun SLGetSLIDList(hSLC: CValuesRef<*>?, eQueryIdType: Int, pQueryId: CValuesRef<*>?, eReturnIdType: Int, pnReturnIds: CValuesRef<*>?, ppReturnIds: CValuesRef<*>?): Int = memScoped { SLGetSLIDList(hSLC?.getPointer(this), eQueryIdType, pQueryId?.getPointer(this), eReturnIdType, pnReturnIds?.getPointer(this), ppReturnIds?.getPointer(this)) }

fun SLGetLicenseFileId(hSLC: CPointer<*>?, cbLicenseBlob: UInt, pbLicenseBlob: CPointer<*>?, pLicenseFileId: CPointer<*>?): Int = proc(procs, 205, "SLC.dll", "SLGetLicenseFileId").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hSLC), cbLicenseBlob.toInt(), address(pbLicenseBlob), address(pLicenseFileId))

fun SLGetLicenseFileId(hSLC: CValuesRef<*>?, cbLicenseBlob: UInt, pbLicenseBlob: CValuesRef<*>?, pLicenseFileId: CValuesRef<*>?): Int = memScoped { SLGetLicenseFileId(hSLC?.getPointer(this), cbLicenseBlob, pbLicenseBlob?.getPointer(this), pLicenseFileId?.getPointer(this)) }

fun SLGetLicense(hSLC: CPointer<*>?, pLicenseFileId: CPointer<*>?, pcbLicenseFile: CPointer<*>?, ppbLicenseFile: CPointer<*>?): Int = proc(procs, 206, "SLC.dll", "SLGetLicense").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hSLC), address(pLicenseFileId), address(pcbLicenseFile), address(ppbLicenseFile))

fun SLGetLicense(hSLC: CValuesRef<*>?, pLicenseFileId: CValuesRef<*>?, pcbLicenseFile: CValuesRef<*>?, ppbLicenseFile: CValuesRef<*>?): Int = memScoped { SLGetLicense(hSLC?.getPointer(this), pLicenseFileId?.getPointer(this), pcbLicenseFile?.getPointer(this), ppbLicenseFile?.getPointer(this)) }

fun SLFireEvent(hSLC: CPointer<*>?, pwszEventId: CPointer<*>?, pApplicationId: CPointer<*>?): Int = proc(procs, 207, "SLC.dll", "SLFireEvent").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hSLC), address(pwszEventId), address(pApplicationId))

fun SLFireEvent(hSLC: CValuesRef<*>?, pwszEventId: CValuesRef<*>?, pApplicationId: CValuesRef<*>?): Int = memScoped { SLFireEvent(hSLC?.getPointer(this), pwszEventId?.getPointer(this), pApplicationId?.getPointer(this)) }

fun SLRegisterEvent(hSLC: CPointer<*>?, pwszEventId: CPointer<*>?, pApplicationId: CPointer<*>?, hEvent: CPointer<*>?): Int = proc(procs, 208, "SLC.dll", "SLRegisterEvent").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hSLC), address(pwszEventId), address(pApplicationId), address(hEvent))

fun SLRegisterEvent(hSLC: CValuesRef<*>?, pwszEventId: CValuesRef<*>?, pApplicationId: CValuesRef<*>?, hEvent: CValuesRef<*>?): Int = memScoped { SLRegisterEvent(hSLC?.getPointer(this), pwszEventId?.getPointer(this), pApplicationId?.getPointer(this), hEvent?.getPointer(this)) }

fun SLUnregisterEvent(hSLC: CPointer<*>?, pwszEventId: CPointer<*>?, pApplicationId: CPointer<*>?, hEvent: CPointer<*>?): Int = proc(procs, 209, "SLC.dll", "SLUnregisterEvent").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hSLC), address(pwszEventId), address(pApplicationId), address(hEvent))

fun SLUnregisterEvent(hSLC: CValuesRef<*>?, pwszEventId: CValuesRef<*>?, pApplicationId: CValuesRef<*>?, hEvent: CValuesRef<*>?): Int = memScoped { SLUnregisterEvent(hSLC?.getPointer(this), pwszEventId?.getPointer(this), pApplicationId?.getPointer(this), hEvent?.getPointer(this)) }

fun SLGetWindowsInformation(pwszValueName: CPointer<*>?, peDataType: CPointer<*>?, pcbValue: CPointer<*>?, ppbValue: CPointer<*>?): Int = proc(procs, 210, "SLC.dll", "SLGetWindowsInformation").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pwszValueName), address(peDataType), address(pcbValue), address(ppbValue))

fun SLGetWindowsInformation(pwszValueName: CValuesRef<*>?, peDataType: CValuesRef<*>?, pcbValue: CValuesRef<*>?, ppbValue: CValuesRef<*>?): Int = memScoped { SLGetWindowsInformation(pwszValueName?.getPointer(this), peDataType?.getPointer(this), pcbValue?.getPointer(this), ppbValue?.getPointer(this)) }

fun SLGetWindowsInformationDWORD(pwszValueName: CPointer<*>?, pdwValue: CPointer<*>?): Int = proc(procs, 211, "SLC.dll", "SLGetWindowsInformationDWORD").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pwszValueName), address(pdwValue))

fun SLGetWindowsInformationDWORD(pwszValueName: CValuesRef<*>?, pdwValue: CValuesRef<*>?): Int = memScoped { SLGetWindowsInformationDWORD(pwszValueName?.getPointer(this), pdwValue?.getPointer(this)) }

fun SLIsGenuineLocal(pAppId: CPointer<*>?, pGenuineState: CPointer<*>?, pUIOptions: CPointer<*>?): Int = proc(procs, 212, "SLWGA.dll", "SLIsGenuineLocal").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pAppId), address(pGenuineState), address(pUIOptions))

fun SLIsGenuineLocal(pAppId: CValuesRef<*>?, pGenuineState: CValuesRef<*>?, pUIOptions: CValuesRef<*>?): Int = memScoped { SLIsGenuineLocal(pAppId?.getPointer(this), pGenuineState?.getPointer(this), pUIOptions?.getPointer(this)) }

fun SLAcquireGenuineTicket(ppTicketBlob: CPointer<*>?, pcbTicketBlob: CPointer<*>?, pwszTemplateId: CPointer<*>?, pwszServerUrl: CPointer<*>?, pwszClientToken: CPointer<*>?): Int = proc(procs, 213, "slcext.dll", "SLAcquireGenuineTicket").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(ppTicketBlob), address(pcbTicketBlob), address(pwszTemplateId), address(pwszServerUrl), address(pwszClientToken))

fun SLAcquireGenuineTicket(ppTicketBlob: CValuesRef<*>?, pcbTicketBlob: CValuesRef<*>?, pwszTemplateId: CValuesRef<*>?, pwszServerUrl: CValuesRef<*>?, pwszClientToken: CValuesRef<*>?): Int = memScoped { SLAcquireGenuineTicket(ppTicketBlob?.getPointer(this), pcbTicketBlob?.getPointer(this), pwszTemplateId?.getPointer(this), pwszServerUrl?.getPointer(this), pwszClientToken?.getPointer(this)) }

fun SLSetGenuineInformation(pQueryId: CPointer<*>?, pwszValueName: CPointer<*>?, eDataType: UInt, cbValue: UInt, pbValue: CPointer<*>?): Int = proc(procs, 214, "SLC.dll", "SLSetGenuineInformation").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(pQueryId), address(pwszValueName), eDataType.toInt(), cbValue.toInt(), address(pbValue))

fun SLSetGenuineInformation(pQueryId: CValuesRef<*>?, pwszValueName: CValuesRef<*>?, eDataType: UInt, cbValue: UInt, pbValue: CValuesRef<*>?): Int = memScoped { SLSetGenuineInformation(pQueryId?.getPointer(this), pwszValueName?.getPointer(this), eDataType, cbValue, pbValue?.getPointer(this)) }

fun SLGetReferralInformation(hSLC: CPointer<*>?, eReferralType: Int, pSkuOrAppId: CPointer<*>?, pwszValueName: CPointer<*>?, ppwszValue: CPointer<*>?): Int = proc(procs, 215, "slcext.dll", "SLGetReferralInformation").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(hSLC), eReferralType, address(pSkuOrAppId), address(pwszValueName), address(ppwszValue))

fun SLGetReferralInformation(hSLC: CValuesRef<*>?, eReferralType: Int, pSkuOrAppId: CValuesRef<*>?, pwszValueName: CValuesRef<*>?, ppwszValue: CValuesRef<*>?): Int = memScoped { SLGetReferralInformation(hSLC?.getPointer(this), eReferralType, pSkuOrAppId?.getPointer(this), pwszValueName?.getPointer(this), ppwszValue?.getPointer(this)) }

fun SLGetGenuineInformation(pQueryId: CPointer<*>?, pwszValueName: CPointer<*>?, peDataType: CPointer<*>?, pcbValue: CPointer<*>?, ppbValue: CPointer<*>?): Int = proc(procs, 216, "SLC.dll", "SLGetGenuineInformation").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(pQueryId), address(pwszValueName), address(peDataType), address(pcbValue), address(ppbValue))

fun SLGetGenuineInformation(pQueryId: CValuesRef<*>?, pwszValueName: CValuesRef<*>?, peDataType: CValuesRef<*>?, pcbValue: CValuesRef<*>?, ppbValue: CValuesRef<*>?): Int = memScoped { SLGetGenuineInformation(pQueryId?.getPointer(this), pwszValueName?.getPointer(this), peDataType?.getPointer(this), pcbValue?.getPointer(this), ppbValue?.getPointer(this)) }

fun SLQueryLicenseValueFromApp(valueName: CPointer<*>?, valueType: CPointer<*>?, dataBuffer: CPointer<*>?, dataSize: UInt, resultDataSize: CPointer<*>?): Int = proc(procs, 217, "api-ms-win-core-slapi-l1-1-0.dll", "SLQueryLicenseValueFromApp").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(valueName), address(valueType), address(dataBuffer), dataSize.toInt(), address(resultDataSize))

fun SLQueryLicenseValueFromApp(valueName: CValuesRef<*>?, valueType: CValuesRef<*>?, dataBuffer: CValuesRef<*>?, dataSize: UInt, resultDataSize: CValuesRef<*>?): Int = memScoped { SLQueryLicenseValueFromApp(valueName?.getPointer(this), valueType?.getPointer(this), dataBuffer?.getPointer(this), dataSize, resultDataSize?.getPointer(this)) }

fun SendSAS(AsUser: Int): Unit = proc(procs, 218, "SAS.dll", "SendSAS").toCPointer<CFunction<(Int) -> Unit>>()!!(AsUser)

class CENTRAL_ACCESS_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var CAPID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val Name: LSA_UNICODE_STRING get() = memberAt(8L)
    val Description: LSA_UNICODE_STRING get() = memberAt(24L)
    val ChangeId: LSA_UNICODE_STRING get() = memberAt(40L)
    var Flags: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var CAPECount: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var CAPEs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class CENTRAL_ACCESS_POLICY_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    val Name: LSA_UNICODE_STRING get() = memberAt(0L)
    val Description: LSA_UNICODE_STRING get() = memberAt(16L)
    val ChangeId: LSA_UNICODE_STRING get() = memberAt(32L)
    var LengthAppliesTo: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var AppliesTo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var LengthSD: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var SD: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var LengthStagedSD: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var StagedSD: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
}

class CLEAR_BLOCK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    val data: CPointer<ByteVar> get() = arrayMemberAt(0L)
}

typealias CRED_FETCH = Int

const val CredFetchDefault: Int = 0

const val CredFetchDPAPI: Int = 1

const val CredFetchForced: Int = 2

class CRYPTO_SETTINGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var eAlgorithmUsage: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val strCngAlgId: LSA_UNICODE_STRING get() = memberAt(8L)
    var cChainingModes: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var rgstrChainingModes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dwMinBitLength: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwMaxBitLength: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class DOMAIN_PASSWORD_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var MinPasswordLength: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var PasswordHistoryLength: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var PasswordProperties: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MaxPasswordAge: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var MinPasswordAge: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
}

typealias DOMAIN_PASSWORD_PROPERTIES = UInt

const val DOMAIN_PASSWORD_COMPLEX: UInt = 0x1u

const val DOMAIN_PASSWORD_NO_ANON_CHANGE: UInt = 0x2u

const val DOMAIN_PASSWORD_NO_CLEAR_CHANGE: UInt = 0x4u

const val DOMAIN_LOCKOUT_ADMINS: UInt = 0x8u

const val DOMAIN_PASSWORD_STORE_CLEARTEXT: UInt = 0x10u

const val DOMAIN_REFUSE_PASSWORD_CHANGE: UInt = 0x20u

class ENCRYPTED_CREDENTIALW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    val Cred: windows.win32.security.credentials.CREDENTIALW get() = memberAt(0L)
    var ClearCredentialBlobSize: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
}

typealias EXPORT_SECURITY_CONTEXT_FLAGS = UInt

const val SECPKG_CONTEXT_EXPORT_RESET_NEW: UInt = 0x1u

const val SECPKG_CONTEXT_EXPORT_DELETE_OLD: UInt = 0x2u

const val SECPKG_CONTEXT_EXPORT_TO_KERNEL: UInt = 0x4u

typealias EXTENDED_NAME_FORMAT = Int

const val NameUnknown: Int = 0

const val NameFullyQualifiedDN: Int = 1

const val NameSamCompatible: Int = 2

const val NameDisplay: Int = 3

const val NameUniqueId: Int = 6

const val NameCanonical: Int = 7

const val NameUserPrincipal: Int = 8

const val NameCanonicalEx: Int = 9

const val NameServicePrincipal: Int = 10

const val NameDnsDomain: Int = 12

const val NameGivenName: Int = 13

const val NameSurname: Int = 14

private fun abiICcgDomainAuthCredentials_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class ICcgDomainAuthCredentials(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPasswordCredentials(pluginInput: CPointer<*>?, domainName: CPointer<*>?, username: CPointer<*>?, password: CPointer<*>?): Int = checkHresult(abiICcgDomainAuthCredentials_3(ptr, pluginInput, domainName, username, password))
    fun GetPasswordCredentials(pluginInput: CValuesRef<*>?, domainName: CValuesRef<*>?, username: CValuesRef<*>?, password: CValuesRef<*>?): Int = memScoped { GetPasswordCredentials(pluginInput?.getPointer(this), domainName?.getPointer(this), username?.getPointer(this), password?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6ecda518u, 0x2010u, 0x4437u, 0x8bc346e752b7b172uL)
    }
}

interface ICcgDomainAuthCredentialsImpl {
    fun GetPasswordCredentials(pluginInput: COpaquePointer?, domainName: COpaquePointer?, username: COpaquePointer?, password: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6ecda518u, 0x2010u, 0x4437u, 0x8bc346e752b7b172uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6ecda518u, 0x2010u, 0x4437u, 0x8bc346e752b7b172uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICcgDomainAuthCredentialsImpl).GetPasswordCredentials(a0, a1, a2, a3) } },
            ))
        }
    }
}

typealias ISC_REQ_FLAGS = UInt

const val ISC_REQ_DELEGATE: UInt = 0x1u

const val ISC_REQ_MUTUAL_AUTH: UInt = 0x2u

const val ISC_REQ_REPLAY_DETECT: UInt = 0x4u

const val ISC_REQ_SEQUENCE_DETECT: UInt = 0x8u

const val ISC_REQ_CONFIDENTIALITY: UInt = 0x10u

const val ISC_REQ_USE_SESSION_KEY: UInt = 0x20u

const val ISC_REQ_PROMPT_FOR_CREDS: UInt = 0x40u

const val ISC_REQ_USE_SUPPLIED_CREDS: UInt = 0x80u

const val ISC_REQ_ALLOCATE_MEMORY: UInt = 0x100u

const val ISC_REQ_USE_DCE_STYLE: UInt = 0x200u

const val ISC_REQ_DATAGRAM: UInt = 0x400u

const val ISC_REQ_CONNECTION: UInt = 0x800u

const val ISC_REQ_CALL_LEVEL: UInt = 0x1000u

const val ISC_REQ_FRAGMENT_SUPPLIED: UInt = 0x2000u

const val ISC_REQ_EXTENDED_ERROR: UInt = 0x4000u

const val ISC_REQ_STREAM: UInt = 0x8000u

const val ISC_REQ_INTEGRITY: UInt = 0x10000u

const val ISC_REQ_IDENTIFY: UInt = 0x20000u

const val ISC_REQ_NULL_SESSION: UInt = 0x40000u

const val ISC_REQ_MANUAL_CRED_VALIDATION: UInt = 0x80000u

const val ISC_REQ_RESERVED1: UInt = 0x100000u

const val ISC_REQ_FRAGMENT_TO_FIT: UInt = 0x200000u

const val ISC_REQ_FORWARD_CREDENTIALS: UInt = 0x400000u

const val ISC_REQ_NO_INTEGRITY: UInt = 0x800000u

const val ISC_REQ_USE_HTTP_STYLE: UInt = 0x1000000u

const val ISC_REQ_UNVERIFIED_TARGET_NAME: UInt = 0x20000000u

const val ISC_REQ_CONFIDENTIALITY_ONLY: UInt = 0x40000000u

typealias ISC_REQ_HIGH_FLAGS = ULong

const val ISC_REQ_MESSAGES: ULong = 0x100000000uL

const val ISC_REQ_DEFERRED_CRED_VALIDATION: ULong = 0x200000000uL

const val ISC_REQ_NO_POST_HANDSHAKE_AUTH: ULong = 0x400000000uL

const val ISC_REQ_REUSE_SESSION_TICKETS: ULong = 0x800000000uL

const val ISC_REQ_EXPLICIT_SESSION: ULong = 0x1000000000uL

class KDC_PROXY_CACHE_ENTRY_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var SinceLastUsed: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val DomainName: LSA_UNICODE_STRING get() = memberAt(8L)
    val ProxyServerName: LSA_UNICODE_STRING get() = memberAt(24L)
    val ProxyServerVdir: LSA_UNICODE_STRING get() = memberAt(40L)
    var ProxyServerPort: UShort
        get() = memberAt<UShortVar>(56L).value
        set(value) {
            memberAt<UShortVar>(56L).value = value
        }
    val LogonId: platform.windows.LUID get() = memberAt(60L)
    val CredUserName: LSA_UNICODE_STRING get() = memberAt(72L)
    val CredDomainName: LSA_UNICODE_STRING get() = memberAt(88L)
    var GlobalCache: UByte
        get() = memberAt<UByteVar>(104L).value
        set(value) {
            memberAt<UByteVar>(104L).value = value
        }
}

typealias KERB_ADDRESS_TYPE = UInt

const val DS_INET_ADDRESS: UInt = 0x1u

const val DS_NETBIOS_ADDRESS: UInt = 0x2u

class KERB_ADD_BINDING_CACHE_ENTRY_EX_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val RealmName: LSA_UNICODE_STRING get() = memberAt(8L)
    val KdcAddress: LSA_UNICODE_STRING get() = memberAt(24L)
    var AddressType: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var DcFlags: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class KERB_ADD_BINDING_CACHE_ENTRY_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val RealmName: LSA_UNICODE_STRING get() = memberAt(8L)
    val KdcAddress: LSA_UNICODE_STRING get() = memberAt(24L)
    var AddressType: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class KERB_ADD_CREDENTIALS_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val UserName: LSA_UNICODE_STRING get() = memberAt(8L)
    val DomainName: LSA_UNICODE_STRING get() = memberAt(24L)
    val Password: LSA_UNICODE_STRING get() = memberAt(40L)
    val LogonId: platform.windows.LUID get() = memberAt(56L)
    var Flags: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
}

class KERB_ADD_CREDENTIALS_REQUEST_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    val Credentials: KERB_ADD_CREDENTIALS_REQUEST get() = memberAt(0L)
    var PrincipalNameCount: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    val PrincipalNames: CPointer<LSA_UNICODE_STRING> get() = arrayMemberAt(80L)
}

class KERB_AUTH_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Type: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class KERB_BINDING_CACHE_ENTRY_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var DiscoveryTime: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val RealmName: LSA_UNICODE_STRING get() = memberAt(8L)
    val KdcAddress: LSA_UNICODE_STRING get() = memberAt(24L)
    var AddressType: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var DcFlags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var CacheFlags: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    val KdcName: LSA_UNICODE_STRING get() = memberAt(56L)
}

class KERB_CERTIFICATE_HASHINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var StoreNameLength: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var HashLength: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

class KERB_CERTIFICATE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var CertInfoSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var InfoType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias KERB_CERTIFICATE_INFO_TYPE = Int

const val CertHashInfo: Int = 1

class KERB_CERTIFICATE_LOGON(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val DomainName: LSA_UNICODE_STRING get() = memberAt(8L)
    val UserName: LSA_UNICODE_STRING get() = memberAt(24L)
    val Pin: LSA_UNICODE_STRING get() = memberAt(40L)
    var Flags: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var CspDataLength: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var CspData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class KERB_CERTIFICATE_S4U_LOGON(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val UserPrincipalName: LSA_UNICODE_STRING get() = memberAt(8L)
    val DomainName: LSA_UNICODE_STRING get() = memberAt(24L)
    var CertificateLength: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var Certificate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class KERB_CERTIFICATE_UNLOCK_LOGON(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    val Logon: KERB_CERTIFICATE_LOGON get() = memberAt(0L)
    val LogonId: platform.windows.LUID get() = memberAt(72L)
}

class KERB_CHANGEMACHINEPASSWORD_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ForcePasswordChange: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
}

class KERB_CHANGEPASSWORD_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val DomainName: LSA_UNICODE_STRING get() = memberAt(8L)
    val AccountName: LSA_UNICODE_STRING get() = memberAt(24L)
    val OldPassword: LSA_UNICODE_STRING get() = memberAt(40L)
    val NewPassword: LSA_UNICODE_STRING get() = memberAt(56L)
    var Impersonating: UByte
        get() = memberAt<UByteVar>(72L).value
        set(value) {
            memberAt<UByteVar>(72L).value = value
        }
}

class KERB_CLEANUP_MACHINE_PKINIT_CREDS_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val LogonId: platform.windows.LUID get() = memberAt(4L)
}

class KERB_CLOUD_KERBEROS_DEBUG_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var _bitfield: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class KERB_CLOUD_KERBEROS_DEBUG_DATA_V0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var _bitfield: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class KERB_CLOUD_KERBEROS_DEBUG_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val LogonId: platform.windows.LUID get() = memberAt(4L)
}

class KERB_CLOUD_KERBEROS_DEBUG_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Data: CPointer<UIntVar> get() = arrayMemberAt(12L)
}

class KERB_CRYPTO_KEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var KeyType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class KERB_CRYPTO_KEY32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var KeyType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Offset: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias KERB_CRYPTO_KEY_TYPE = Int

const val KERB_ETYPE_DES_CBC_CRC: Int = 1

const val KERB_ETYPE_DES_CBC_MD4: Int = 2

const val KERB_ETYPE_DES_CBC_MD5: Int = 3

const val KERB_ETYPE_NULL: Int = 0

const val KERB_ETYPE_RC4_HMAC_NT: Int = 23

const val KERB_ETYPE_RC4_MD4: Int = -128

class KERB_DECRYPT_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val LogonId: platform.windows.LUID get() = memberAt(4L)
    var Flags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var CryptoType: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var KeyUsage: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    val Key: KERB_CRYPTO_KEY get() = memberAt(24L)
    var EncryptedDataSize: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var InitialVectorSize: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var InitialVector: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var EncryptedData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class KERB_DECRYPT_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    val DecryptedData: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class KERB_EXTERNAL_NAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var NameType: Short
        get() = memberAt<ShortVar>(0L).value
        set(value) {
            memberAt<ShortVar>(0L).value = value
        }
    var NameCount: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val Names: CPointer<LSA_UNICODE_STRING> get() = arrayMemberAt(8L)
}

class KERB_EXTERNAL_TICKET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    var ServiceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var TargetName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ClientName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val DomainName: LSA_UNICODE_STRING get() = memberAt(24L)
    val TargetDomainName: LSA_UNICODE_STRING get() = memberAt(40L)
    val AltTargetDomainName: LSA_UNICODE_STRING get() = memberAt(56L)
    val SessionKey: KERB_CRYPTO_KEY get() = memberAt(72L)
    var TicketFlags: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var KeyExpirationTime: Long
        get() = memberAt<LongVar>(96L).value
        set(value) {
            memberAt<LongVar>(96L).value = value
        }
    var StartTime: Long
        get() = memberAt<LongVar>(104L).value
        set(value) {
            memberAt<LongVar>(104L).value = value
        }
    var EndTime: Long
        get() = memberAt<LongVar>(112L).value
        set(value) {
            memberAt<LongVar>(112L).value = value
        }
    var RenewUntil: Long
        get() = memberAt<LongVar>(120L).value
        set(value) {
            memberAt<LongVar>(120L).value = value
        }
    var TimeSkew: Long
        get() = memberAt<LongVar>(128L).value
        set(value) {
            memberAt<LongVar>(128L).value = value
        }
    var EncodedTicketSize: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var EncodedTicket: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
}

class KERB_INTERACTIVE_LOGON(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val LogonDomainName: LSA_UNICODE_STRING get() = memberAt(8L)
    val UserName: LSA_UNICODE_STRING get() = memberAt(24L)
    val Password: LSA_UNICODE_STRING get() = memberAt(40L)
}

class KERB_INTERACTIVE_PROFILE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(160, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var LogonCount: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var BadPasswordCount: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var LogonTime: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var LogoffTime: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var KickOffTime: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var PasswordLastSet: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var PasswordCanChange: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var PasswordMustChange: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    val LogonScript: LSA_UNICODE_STRING get() = memberAt(56L)
    val HomeDirectory: LSA_UNICODE_STRING get() = memberAt(72L)
    val FullName: LSA_UNICODE_STRING get() = memberAt(88L)
    val ProfilePath: LSA_UNICODE_STRING get() = memberAt(104L)
    val HomeDirectoryDrive: LSA_UNICODE_STRING get() = memberAt(120L)
    val LogonServer: LSA_UNICODE_STRING get() = memberAt(136L)
    var UserFlags: UInt
        get() = memberAt<UIntVar>(152L).value
        set(value) {
            memberAt<UIntVar>(152L).value = value
        }
}

class KERB_INTERACTIVE_UNLOCK_LOGON(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val Logon: KERB_INTERACTIVE_LOGON get() = memberAt(0L)
    val LogonId: platform.windows.LUID get() = memberAt(56L)
}

typealias KERB_LOGON_SUBMIT_TYPE = Int

const val KerbInteractiveLogon: Int = 2

const val KerbSmartCardLogon: Int = 6

const val KerbWorkstationUnlockLogon: Int = 7

const val KerbSmartCardUnlockLogon: Int = 8

const val KerbProxyLogon: Int = 9

const val KerbTicketLogon: Int = 10

const val KerbTicketUnlockLogon: Int = 11

const val KerbS4ULogon: Int = 12

const val KerbCertificateLogon: Int = 13

const val KerbCertificateS4ULogon: Int = 14

const val KerbCertificateUnlockLogon: Int = 15

const val KerbNoElevationLogon: Int = 83

const val KerbLuidLogon: Int = 84

class KERB_NET_ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Family: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Address: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class KERB_NET_ADDRESSES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Number: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Addresses: CPointer<KERB_NET_ADDRESS> get() = arrayMemberAt(8L)
}

typealias KERB_PROFILE_BUFFER_TYPE = Int

const val KerbInteractiveProfile: Int = 2

const val KerbSmartCardProfile: Int = 4

const val KerbTicketProfile: Int = 6

typealias KERB_PROTOCOL_MESSAGE_TYPE = Int

const val KerbDebugRequestMessage: Int = 0

const val KerbQueryTicketCacheMessage: Int = 1

const val KerbChangeMachinePasswordMessage: Int = 2

const val KerbVerifyPacMessage: Int = 3

const val KerbRetrieveTicketMessage: Int = 4

const val KerbUpdateAddressesMessage: Int = 5

const val KerbPurgeTicketCacheMessage: Int = 6

const val KerbChangePasswordMessage: Int = 7

const val KerbRetrieveEncodedTicketMessage: Int = 8

const val KerbDecryptDataMessage: Int = 9

const val KerbAddBindingCacheEntryMessage: Int = 10

const val KerbSetPasswordMessage: Int = 11

const val KerbSetPasswordExMessage: Int = 12

const val KerbVerifyCredentialsMessage: Int = 13

const val KerbQueryTicketCacheExMessage: Int = 14

const val KerbPurgeTicketCacheExMessage: Int = 15

const val KerbRefreshSmartcardCredentialsMessage: Int = 16

const val KerbAddExtraCredentialsMessage: Int = 17

const val KerbQuerySupplementalCredentialsMessage: Int = 18

const val KerbTransferCredentialsMessage: Int = 19

const val KerbQueryTicketCacheEx2Message: Int = 20

const val KerbSubmitTicketMessage: Int = 21

const val KerbAddExtraCredentialsExMessage: Int = 22

const val KerbQueryKdcProxyCacheMessage: Int = 23

const val KerbPurgeKdcProxyCacheMessage: Int = 24

const val KerbQueryTicketCacheEx3Message: Int = 25

const val KerbCleanupMachinePkinitCredsMessage: Int = 26

const val KerbAddBindingCacheEntryExMessage: Int = 27

const val KerbQueryBindingCacheMessage: Int = 28

const val KerbPurgeBindingCacheMessage: Int = 29

const val KerbPinKdcMessage: Int = 30

const val KerbUnpinAllKdcsMessage: Int = 31

const val KerbQueryDomainExtendedPoliciesMessage: Int = 32

const val KerbQueryS4U2ProxyCacheMessage: Int = 33

const val KerbRetrieveKeyTabMessage: Int = 34

const val KerbRefreshPolicyMessage: Int = 35

const val KerbPrintCloudKerberosDebugMessage: Int = 36

const val KerbNetworkTicketLogonMessage: Int = 37

const val KerbNlChangeMachinePasswordMessage: Int = 38

class KERB_PURGE_BINDING_CACHE_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class KERB_PURGE_KDC_PROXY_CACHE_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val LogonId: platform.windows.LUID get() = memberAt(8L)
}

class KERB_PURGE_KDC_PROXY_CACHE_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var CountOfPurged: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class KERB_PURGE_TKT_CACHE_EX_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val LogonId: platform.windows.LUID get() = memberAt(4L)
    var Flags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val TicketTemplate: KERB_TICKET_CACHE_INFO_EX get() = memberAt(16L)
}

class KERB_PURGE_TKT_CACHE_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val LogonId: platform.windows.LUID get() = memberAt(4L)
    val ServerName: LSA_UNICODE_STRING get() = memberAt(16L)
    val RealmName: LSA_UNICODE_STRING get() = memberAt(32L)
}

class KERB_QUERY_BINDING_CACHE_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class KERB_QUERY_BINDING_CACHE_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var CountOfEntries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Entries: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class KERB_QUERY_DOMAIN_EXTENDED_POLICIES_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val DomainName: LSA_UNICODE_STRING get() = memberAt(8L)
}

class KERB_QUERY_DOMAIN_EXTENDED_POLICIES_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ExtendedPolicies: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var DsFlags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class KERB_QUERY_KDC_PROXY_CACHE_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val LogonId: platform.windows.LUID get() = memberAt(8L)
}

class KERB_QUERY_KDC_PROXY_CACHE_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var CountOfEntries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Entries: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class KERB_QUERY_S4U2PROXY_CACHE_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val LogonId: platform.windows.LUID get() = memberAt(8L)
}

class KERB_QUERY_S4U2PROXY_CACHE_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var CountOfCreds: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Creds: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class KERB_QUERY_TKT_CACHE_EX2_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var CountOfTickets: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Tickets: CPointer<KERB_TICKET_CACHE_INFO_EX2> get() = arrayMemberAt(8L)
}

class KERB_QUERY_TKT_CACHE_EX3_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var CountOfTickets: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Tickets: CPointer<KERB_TICKET_CACHE_INFO_EX3> get() = arrayMemberAt(8L)
}

class KERB_QUERY_TKT_CACHE_EX_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var CountOfTickets: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Tickets: CPointer<KERB_TICKET_CACHE_INFO_EX> get() = arrayMemberAt(8L)
}

class KERB_QUERY_TKT_CACHE_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val LogonId: platform.windows.LUID get() = memberAt(4L)
}

class KERB_QUERY_TKT_CACHE_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var CountOfTickets: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Tickets: CPointer<KERB_TICKET_CACHE_INFO> get() = arrayMemberAt(8L)
}

class KERB_REFRESH_POLICY_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class KERB_REFRESH_POLICY_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class KERB_REFRESH_SCCRED_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val CredentialBlob: LSA_UNICODE_STRING get() = memberAt(8L)
    val LogonId: platform.windows.LUID get() = memberAt(24L)
    var Flags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

typealias KERB_REQUEST_FLAGS = UInt

const val KERB_REQUEST_ADD_CREDENTIAL: UInt = 0x1u

const val KERB_REQUEST_REPLACE_CREDENTIAL: UInt = 0x2u

const val KERB_REQUEST_REMOVE_CREDENTIAL: UInt = 0x4u

class KERB_RETRIEVE_KEY_TAB_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val UserName: LSA_UNICODE_STRING get() = memberAt(8L)
    val DomainName: LSA_UNICODE_STRING get() = memberAt(24L)
    val Password: LSA_UNICODE_STRING get() = memberAt(40L)
}

class KERB_RETRIEVE_KEY_TAB_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var KeyTabLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var KeyTab: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class KERB_RETRIEVE_TKT_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val LogonId: platform.windows.LUID get() = memberAt(4L)
    val TargetName: LSA_UNICODE_STRING get() = memberAt(16L)
    var TicketFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var CacheOptions: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var EncryptionType: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    val CredentialsHandle: windows.win32.security.credentials.SecHandle get() = memberAt(48L)
}

class KERB_RETRIEVE_TKT_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    val Ticket: KERB_EXTERNAL_TICKET get() = memberAt(0L)
}

class KERB_S4U2PROXY_CACHE_ENTRY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val ServerName: LSA_UNICODE_STRING get() = memberAt(0L)
    var Flags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var LastStatus: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var Expiry: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
}

class KERB_S4U2PROXY_CRED(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val UserName: LSA_UNICODE_STRING get() = memberAt(0L)
    val DomainName: LSA_UNICODE_STRING get() = memberAt(16L)
    var Flags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var LastStatus: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var Expiry: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var CountOfEntries: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var Entries: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class KERB_S4U_LOGON(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val ClientUpn: LSA_UNICODE_STRING get() = memberAt(8L)
    val ClientRealm: LSA_UNICODE_STRING get() = memberAt(24L)
}

class KERB_SETPASSWORD_EX_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val LogonId: platform.windows.LUID get() = memberAt(4L)
    val CredentialsHandle: windows.win32.security.credentials.SecHandle get() = memberAt(16L)
    var Flags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val AccountRealm: LSA_UNICODE_STRING get() = memberAt(40L)
    val AccountName: LSA_UNICODE_STRING get() = memberAt(56L)
    val Password: LSA_UNICODE_STRING get() = memberAt(72L)
    val ClientRealm: LSA_UNICODE_STRING get() = memberAt(88L)
    val ClientName: LSA_UNICODE_STRING get() = memberAt(104L)
    var Impersonating: UByte
        get() = memberAt<UByteVar>(120L).value
        set(value) {
            memberAt<UByteVar>(120L).value = value
        }
    val KdcAddress: LSA_UNICODE_STRING get() = memberAt(128L)
    var KdcAddressType: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
}

class KERB_SETPASSWORD_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val LogonId: platform.windows.LUID get() = memberAt(4L)
    val CredentialsHandle: windows.win32.security.credentials.SecHandle get() = memberAt(16L)
    var Flags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val DomainName: LSA_UNICODE_STRING get() = memberAt(40L)
    val AccountName: LSA_UNICODE_STRING get() = memberAt(56L)
    val Password: LSA_UNICODE_STRING get() = memberAt(72L)
}

class KERB_SMART_CARD_LOGON(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Pin: LSA_UNICODE_STRING get() = memberAt(8L)
    var CspDataLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var CspData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class KERB_SMART_CARD_PROFILE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(176, 8)

    val Profile: KERB_INTERACTIVE_PROFILE get() = memberAt(0L)
    var CertificateSize: UInt
        get() = memberAt<UIntVar>(160L).value
        set(value) {
            memberAt<UIntVar>(160L).value = value
        }
    var CertificateData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
}

class KERB_SMART_CARD_UNLOCK_LOGON(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val Logon: KERB_SMART_CARD_LOGON get() = memberAt(0L)
    val LogonId: platform.windows.LUID get() = memberAt(40L)
}

class KERB_SUBMIT_TKT_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val LogonId: platform.windows.LUID get() = memberAt(4L)
    var Flags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val Key: KERB_CRYPTO_KEY32 get() = memberAt(16L)
    var KerbCredSize: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var KerbCredOffset: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class KERB_TICKET_CACHE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val ServerName: LSA_UNICODE_STRING get() = memberAt(0L)
    val RealmName: LSA_UNICODE_STRING get() = memberAt(16L)
    var StartTime: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var EndTime: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var RenewTime: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var EncryptionType: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var TicketFlags: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
}

class KERB_TICKET_CACHE_INFO_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    val ClientName: LSA_UNICODE_STRING get() = memberAt(0L)
    val ClientRealm: LSA_UNICODE_STRING get() = memberAt(16L)
    val ServerName: LSA_UNICODE_STRING get() = memberAt(32L)
    val ServerRealm: LSA_UNICODE_STRING get() = memberAt(48L)
    var StartTime: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
    var EndTime: Long
        get() = memberAt<LongVar>(72L).value
        set(value) {
            memberAt<LongVar>(72L).value = value
        }
    var RenewTime: Long
        get() = memberAt<LongVar>(80L).value
        set(value) {
            memberAt<LongVar>(80L).value = value
        }
    var EncryptionType: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var TicketFlags: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
}

class KERB_TICKET_CACHE_INFO_EX2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    val ClientName: LSA_UNICODE_STRING get() = memberAt(0L)
    val ClientRealm: LSA_UNICODE_STRING get() = memberAt(16L)
    val ServerName: LSA_UNICODE_STRING get() = memberAt(32L)
    val ServerRealm: LSA_UNICODE_STRING get() = memberAt(48L)
    var StartTime: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
    var EndTime: Long
        get() = memberAt<LongVar>(72L).value
        set(value) {
            memberAt<LongVar>(72L).value = value
        }
    var RenewTime: Long
        get() = memberAt<LongVar>(80L).value
        set(value) {
            memberAt<LongVar>(80L).value = value
        }
    var EncryptionType: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var TicketFlags: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var SessionKeyType: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var BranchId: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
}

class KERB_TICKET_CACHE_INFO_EX3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    val ClientName: LSA_UNICODE_STRING get() = memberAt(0L)
    val ClientRealm: LSA_UNICODE_STRING get() = memberAt(16L)
    val ServerName: LSA_UNICODE_STRING get() = memberAt(32L)
    val ServerRealm: LSA_UNICODE_STRING get() = memberAt(48L)
    var StartTime: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
    var EndTime: Long
        get() = memberAt<LongVar>(72L).value
        set(value) {
            memberAt<LongVar>(72L).value = value
        }
    var RenewTime: Long
        get() = memberAt<LongVar>(80L).value
        set(value) {
            memberAt<LongVar>(80L).value = value
        }
    var EncryptionType: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var TicketFlags: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var SessionKeyType: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var BranchId: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var CacheFlags: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    val KdcCalled: LSA_UNICODE_STRING get() = memberAt(112L)
}

typealias KERB_TICKET_FLAGS = UInt

const val KERB_TICKET_FLAGS_forwardable: UInt = 0x40000000u

const val KERB_TICKET_FLAGS_forwarded: UInt = 0x20000000u

const val KERB_TICKET_FLAGS_hw_authent: UInt = 0x100000u

const val KERB_TICKET_FLAGS_initial: UInt = 0x400000u

const val KERB_TICKET_FLAGS_invalid: UInt = 0x1000000u

const val KERB_TICKET_FLAGS_may_postdate: UInt = 0x4000000u

const val KERB_TICKET_FLAGS_ok_as_delegate: UInt = 0x40000u

const val KERB_TICKET_FLAGS_postdated: UInt = 0x2000000u

const val KERB_TICKET_FLAGS_pre_authent: UInt = 0x200000u

const val KERB_TICKET_FLAGS_proxiable: UInt = 0x10000000u

const val KERB_TICKET_FLAGS_proxy: UInt = 0x8000000u

const val KERB_TICKET_FLAGS_renewable: UInt = 0x800000u

const val KERB_TICKET_FLAGS_reserved: UInt = 0x80000000u

const val KERB_TICKET_FLAGS_reserved1: UInt = 0x1u

class KERB_TICKET_LOGON(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ServiceTicketLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var TicketGrantingTicketLength: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ServiceTicket: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var TicketGrantingTicket: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class KERB_TICKET_PROFILE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(176, 8)

    val Profile: KERB_INTERACTIVE_PROFILE get() = memberAt(0L)
    val SessionKey: KERB_CRYPTO_KEY get() = memberAt(160L)
}

class KERB_TICKET_UNLOCK_LOGON(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val Logon: KERB_TICKET_LOGON get() = memberAt(0L)
    val LogonId: platform.windows.LUID get() = memberAt(32L)
}

class KERB_TRANSFER_CRED_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val OriginLogonId: platform.windows.LUID get() = memberAt(4L)
    val DestinationLogonId: platform.windows.LUID get() = memberAt(12L)
    var Flags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

typealias KSEC_CONTEXT_TYPE = Int

const val KSecPaged: Int = 0

const val KSecNonPaged: Int = 1

class KSEC_LIST_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val List: windows.win32.system.kernel.LIST_ENTRY get() = memberAt(0L)
    var RefCount: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var Signature: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var OwningList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Reserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class LOGON_HOURS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var UnitsPerWeek: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var LogonHours: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class LSA_AUTH_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var LastUpdateTime: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var AuthType: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var AuthInfoLength: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var AuthInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias LSA_AUTH_INFORMATION_AUTH_TYPE = UInt

const val TRUST_AUTH_TYPE_NONE: UInt = 0x0u

const val TRUST_AUTH_TYPE_NT4OWF: UInt = 0x1u

const val TRUST_AUTH_TYPE_CLEAR: UInt = 0x2u

const val TRUST_AUTH_TYPE_VERSION: UInt = 0x3u

class LSA_DISPATCH_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var CreateLogonSession: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var DeleteLogonSession: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var AddCredential: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var GetCredentials: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var DeleteCredential: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var AllocateLsaHeap: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var FreeLsaHeap: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var AllocateClientBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var FreeClientBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var CopyToClientBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var CopyFromClientBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class LSA_ENUMERATION_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Sid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class LSA_FOREST_TRUST_BINARY_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Buffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class LSA_FOREST_TRUST_COLLISION_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var RecordCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Entries: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class LSA_FOREST_TRUST_COLLISION_RECORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Index: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Type: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Name: LSA_UNICODE_STRING get() = memberAt(16L)
}

typealias LSA_FOREST_TRUST_COLLISION_RECORD_TYPE = Int

const val CollisionTdo: Int = 0

const val CollisionXref: Int = 1

const val CollisionOther: Int = 2

class LSA_FOREST_TRUST_DOMAIN_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Sid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val DnsName: LSA_UNICODE_STRING get() = memberAt(8L)
    val NetbiosName: LSA_UNICODE_STRING get() = memberAt(24L)
}

class LSA_FOREST_TRUST_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var RecordCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Entries: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class LSA_FOREST_TRUST_INFORMATION2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var RecordCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Entries: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class LSA_FOREST_TRUST_RECORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    class _ForestTrustData_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(40, 8)

        val TopLevelName: LSA_UNICODE_STRING get() = memberAt(0L)
        val DomainInfo: LSA_FOREST_TRUST_DOMAIN_INFO get() = memberAt(0L)
        val Data: LSA_FOREST_TRUST_BINARY_DATA get() = memberAt(0L)
    }

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ForestTrustType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var Time: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    val ForestTrustData: _ForestTrustData_e__Union get() = memberAt(16L)
}

class LSA_FOREST_TRUST_RECORD2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    class _ForestTrustData_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(40, 8)

        val TopLevelName: LSA_UNICODE_STRING get() = memberAt(0L)
        val DomainInfo: LSA_FOREST_TRUST_DOMAIN_INFO get() = memberAt(0L)
        val BinaryData: LSA_FOREST_TRUST_BINARY_DATA get() = memberAt(0L)
        val ScannerInfo: LSA_FOREST_TRUST_SCANNER_INFO get() = memberAt(0L)
    }

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ForestTrustType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var Time: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    val ForestTrustData: _ForestTrustData_e__Union get() = memberAt(16L)
}

typealias LSA_FOREST_TRUST_RECORD_TYPE = Int

const val ForestTrustTopLevelName: Int = 0

const val ForestTrustTopLevelNameEx: Int = 1

const val ForestTrustDomainInfo: Int = 2

const val ForestTrustBinaryInfo: Int = 3

const val ForestTrustScannerInfo: Int = 4

const val ForestTrustRecordTypeLast: Int = 4

class LSA_FOREST_TRUST_SCANNER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var DomainSid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val DnsName: LSA_UNICODE_STRING get() = memberAt(8L)
    val NetbiosName: LSA_UNICODE_STRING get() = memberAt(24L)
}

typealias LSA_HANDLE = Long

class LSA_LAST_INTER_LOGON_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var LastSuccessfulLogon: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var LastFailedLogon: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var FailedAttemptCountSinceLastSuccessfulLogon: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias LSA_LOOKUP_DOMAIN_INFO_CLASS = Int

const val AccountDomainInformation: Int = 5

const val DnsDomainInformation: Int = 12

class LSA_OBJECT_ATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var Length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var RootDirectory: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ObjectName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Attributes: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var SecurityDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var SecurityQualityOfService: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class LSA_REFERENCED_DOMAIN_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Entries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Domains: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class LSA_SECPKG_FUNCTION_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(528, 8)

    var CreateLogonSession: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var DeleteLogonSession: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var AddCredential: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var GetCredentials: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var DeleteCredential: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var AllocateLsaHeap: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var FreeLsaHeap: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var AllocateClientBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var FreeClientBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var CopyToClientBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var CopyFromClientBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var ImpersonateClient: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var UnloadPackage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var DuplicateHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var SaveSupplementalCredentials: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var CreateThread: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var GetClientInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var RegisterNotification: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var CancelNotification: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var MapBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var CreateToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
    var AuditLogon: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
    var CallPackage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(176L).value
        set(value) {
            memberAt<COpaquePointerVar>(176L).value = value
        }
    var FreeReturnBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(184L).value
        set(value) {
            memberAt<COpaquePointerVar>(184L).value = value
        }
    var GetCallInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(192L).value
        set(value) {
            memberAt<COpaquePointerVar>(192L).value = value
        }
    var CallPackageEx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(200L).value
        set(value) {
            memberAt<COpaquePointerVar>(200L).value = value
        }
    var CreateSharedMemory: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(208L).value
        set(value) {
            memberAt<COpaquePointerVar>(208L).value = value
        }
    var AllocateSharedMemory: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(216L).value
        set(value) {
            memberAt<COpaquePointerVar>(216L).value = value
        }
    var FreeSharedMemory: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(224L).value
        set(value) {
            memberAt<COpaquePointerVar>(224L).value = value
        }
    var DeleteSharedMemory: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(232L).value
        set(value) {
            memberAt<COpaquePointerVar>(232L).value = value
        }
    var OpenSamUser: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(240L).value
        set(value) {
            memberAt<COpaquePointerVar>(240L).value = value
        }
    var GetUserCredentials: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(248L).value
        set(value) {
            memberAt<COpaquePointerVar>(248L).value = value
        }
    var GetUserAuthData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(256L).value
        set(value) {
            memberAt<COpaquePointerVar>(256L).value = value
        }
    var CloseSamUser: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(264L).value
        set(value) {
            memberAt<COpaquePointerVar>(264L).value = value
        }
    var ConvertAuthDataToToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(272L).value
        set(value) {
            memberAt<COpaquePointerVar>(272L).value = value
        }
    var ClientCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(280L).value
        set(value) {
            memberAt<COpaquePointerVar>(280L).value = value
        }
    var UpdateCredentials: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(288L).value
        set(value) {
            memberAt<COpaquePointerVar>(288L).value = value
        }
    var GetAuthDataForUser: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(296L).value
        set(value) {
            memberAt<COpaquePointerVar>(296L).value = value
        }
    var CrackSingleName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(304L).value
        set(value) {
            memberAt<COpaquePointerVar>(304L).value = value
        }
    var AuditAccountLogon: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(312L).value
        set(value) {
            memberAt<COpaquePointerVar>(312L).value = value
        }
    var CallPackagePassthrough: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(320L).value
        set(value) {
            memberAt<COpaquePointerVar>(320L).value = value
        }
    var CrediRead: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(328L).value
        set(value) {
            memberAt<COpaquePointerVar>(328L).value = value
        }
    var CrediReadDomainCredentials: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(336L).value
        set(value) {
            memberAt<COpaquePointerVar>(336L).value = value
        }
    var CrediFreeCredentials: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(344L).value
        set(value) {
            memberAt<COpaquePointerVar>(344L).value = value
        }
    var LsaProtectMemory: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(352L).value
        set(value) {
            memberAt<COpaquePointerVar>(352L).value = value
        }
    var LsaUnprotectMemory: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(360L).value
        set(value) {
            memberAt<COpaquePointerVar>(360L).value = value
        }
    var OpenTokenByLogonId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(368L).value
        set(value) {
            memberAt<COpaquePointerVar>(368L).value = value
        }
    var ExpandAuthDataForDomain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(376L).value
        set(value) {
            memberAt<COpaquePointerVar>(376L).value = value
        }
    var AllocatePrivateHeap: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(384L).value
        set(value) {
            memberAt<COpaquePointerVar>(384L).value = value
        }
    var FreePrivateHeap: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(392L).value
        set(value) {
            memberAt<COpaquePointerVar>(392L).value = value
        }
    var CreateTokenEx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(400L).value
        set(value) {
            memberAt<COpaquePointerVar>(400L).value = value
        }
    var CrediWrite: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(408L).value
        set(value) {
            memberAt<COpaquePointerVar>(408L).value = value
        }
    var CrediUnmarshalandDecodeString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(416L).value
        set(value) {
            memberAt<COpaquePointerVar>(416L).value = value
        }
    var DummyFunction6: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(424L).value
        set(value) {
            memberAt<COpaquePointerVar>(424L).value = value
        }
    var GetExtendedCallFlags: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(432L).value
        set(value) {
            memberAt<COpaquePointerVar>(432L).value = value
        }
    var DuplicateTokenHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(440L).value
        set(value) {
            memberAt<COpaquePointerVar>(440L).value = value
        }
    var GetServiceAccountPassword: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(448L).value
        set(value) {
            memberAt<COpaquePointerVar>(448L).value = value
        }
    var DummyFunction7: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(456L).value
        set(value) {
            memberAt<COpaquePointerVar>(456L).value = value
        }
    var AuditLogonEx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(464L).value
        set(value) {
            memberAt<COpaquePointerVar>(464L).value = value
        }
    var CheckProtectedUserByToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(472L).value
        set(value) {
            memberAt<COpaquePointerVar>(472L).value = value
        }
    var QueryClientRequest: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(480L).value
        set(value) {
            memberAt<COpaquePointerVar>(480L).value = value
        }
    var GetAppModeInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(488L).value
        set(value) {
            memberAt<COpaquePointerVar>(488L).value = value
        }
    var SetAppModeInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(496L).value
        set(value) {
            memberAt<COpaquePointerVar>(496L).value = value
        }
    var GetClientInfoEx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(504L).value
        set(value) {
            memberAt<COpaquePointerVar>(504L).value = value
        }
    var GetSecpkgFailureReason: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(512L).value
        set(value) {
            memberAt<COpaquePointerVar>(512L).value = value
        }
    var SetSecpkgFailureReason: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(520L).value
        set(value) {
            memberAt<COpaquePointerVar>(520L).value = value
        }
}

class LSA_STRING(rawPtr: NativePtr) : CStructVar(rawPtr) {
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

class LSA_TOKEN_INFORMATION_NULL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ExpirationTime: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var Groups: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias LSA_TOKEN_INFORMATION_TYPE = Int

const val LsaTokenInformationNull: Int = 0

const val LsaTokenInformationV1: Int = 1

const val LsaTokenInformationV2: Int = 2

const val LsaTokenInformationV3: Int = 3

class LSA_TOKEN_INFORMATION_V1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var ExpirationTime: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    val User: windows.win32.security.TOKEN_USER get() = memberAt(8L)
    var Groups: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val PrimaryGroup: windows.win32.security.TOKEN_PRIMARY_GROUP get() = memberAt(32L)
    var Privileges: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    val Owner: windows.win32.security.TOKEN_OWNER get() = memberAt(48L)
    val DefaultDacl: windows.win32.security.TOKEN_DEFAULT_DACL get() = memberAt(56L)
}

class LSA_TOKEN_INFORMATION_V3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var ExpirationTime: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    val User: windows.win32.security.TOKEN_USER get() = memberAt(8L)
    var Groups: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val PrimaryGroup: windows.win32.security.TOKEN_PRIMARY_GROUP get() = memberAt(32L)
    var Privileges: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    val Owner: windows.win32.security.TOKEN_OWNER get() = memberAt(48L)
    val DefaultDacl: windows.win32.security.TOKEN_DEFAULT_DACL get() = memberAt(56L)
    val UserClaims: windows.win32.security.TOKEN_USER_CLAIMS get() = memberAt(64L)
    val DeviceClaims: windows.win32.security.TOKEN_DEVICE_CLAIMS get() = memberAt(72L)
    var DeviceGroups: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class LSA_TRANSLATED_NAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Use: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Name: LSA_UNICODE_STRING get() = memberAt(8L)
    var DomainIndex: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

class LSA_TRANSLATED_SID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Use: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var RelativeId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var DomainIndex: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class LSA_TRANSLATED_SID2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Use: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Sid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var DomainIndex: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class LSA_TRUST_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val Name: LSA_UNICODE_STRING get() = memberAt(0L)
    var Sid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class LSA_UNICODE_STRING(rawPtr: NativePtr) : CStructVar(rawPtr) {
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

typealias MSV1_0 = UInt

const val MSV1_0_PASSTHRU: UInt = 0x1u

const val MSV1_0_GUEST_LOGON: UInt = 0x2u

typealias MSV1_0_AVID = Int

const val MsvAvEOL: Int = 0

const val MsvAvNbComputerName: Int = 1

const val MsvAvNbDomainName: Int = 2

const val MsvAvDnsComputerName: Int = 3

const val MsvAvDnsDomainName: Int = 4

const val MsvAvDnsTreeName: Int = 5

const val MsvAvFlags: Int = 6

const val MsvAvTimestamp: Int = 7

const val MsvAvRestrictions: Int = 8

const val MsvAvTargetName: Int = 9

const val MsvAvChannelBindings: Int = 10

class MSV1_0_AV_PAIR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var AvId: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var AvLen: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

class MSV1_0_CHANGEPASSWORD_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val DomainName: LSA_UNICODE_STRING get() = memberAt(8L)
    val AccountName: LSA_UNICODE_STRING get() = memberAt(24L)
    val OldPassword: LSA_UNICODE_STRING get() = memberAt(40L)
    val NewPassword: LSA_UNICODE_STRING get() = memberAt(56L)
    var Impersonating: UByte
        get() = memberAt<UByteVar>(72L).value
        set(value) {
            memberAt<UByteVar>(72L).value = value
        }
}

class MSV1_0_CHANGEPASSWORD_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var PasswordInfoValid: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    val DomainPasswordInfo: DOMAIN_PASSWORD_INFORMATION get() = memberAt(8L)
}

class MSV1_0_CREDENTIAL_KEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    val Data: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

typealias MSV1_0_CREDENTIAL_KEY_TYPE = Int

const val InvalidCredKey: Int = 0

const val DeprecatedIUMCredKey: Int = 1

const val DomainUserCredKey: Int = 2

const val LocalUserCredKey: Int = 3

const val ExternallySuppliedCredKey: Int = 4

class MSV1_0_INTERACTIVE_LOGON(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val LogonDomainName: LSA_UNICODE_STRING get() = memberAt(8L)
    val UserName: LSA_UNICODE_STRING get() = memberAt(24L)
    val Password: LSA_UNICODE_STRING get() = memberAt(40L)
}

class MSV1_0_INTERACTIVE_PROFILE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(160, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var LogonCount: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var BadPasswordCount: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var LogonTime: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var LogoffTime: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var KickOffTime: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var PasswordLastSet: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var PasswordCanChange: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var PasswordMustChange: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    val LogonScript: LSA_UNICODE_STRING get() = memberAt(56L)
    val HomeDirectory: LSA_UNICODE_STRING get() = memberAt(72L)
    val FullName: LSA_UNICODE_STRING get() = memberAt(88L)
    val ProfilePath: LSA_UNICODE_STRING get() = memberAt(104L)
    val HomeDirectoryDrive: LSA_UNICODE_STRING get() = memberAt(120L)
    val LogonServer: LSA_UNICODE_STRING get() = memberAt(136L)
    var UserFlags: UInt
        get() = memberAt<UIntVar>(152L).value
        set(value) {
            memberAt<UIntVar>(152L).value = value
        }
}

class MSV1_0_IUM_SUPPLEMENTAL_CREDENTIAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var EncryptedCredsSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val EncryptedCreds: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class MSV1_0_LM20_LOGON(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val LogonDomainName: LSA_UNICODE_STRING get() = memberAt(8L)
    val UserName: LSA_UNICODE_STRING get() = memberAt(24L)
    val Workstation: LSA_UNICODE_STRING get() = memberAt(40L)
    val ChallengeToClient: CPointer<UByteVar> get() = arrayMemberAt(56L)
    val CaseSensitiveChallengeResponse: LSA_STRING get() = memberAt(64L)
    val CaseInsensitiveChallengeResponse: LSA_STRING get() = memberAt(80L)
    var ParameterControl: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
}

class MSV1_0_LM20_LOGON_PROFILE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var KickOffTime: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var LogoffTime: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var UserFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val UserSessionKey: CPointer<UByteVar> get() = arrayMemberAt(28L)
    val LogonDomainName: LSA_UNICODE_STRING get() = memberAt(48L)
    val LanmanSessionKey: CPointer<UByteVar> get() = arrayMemberAt(64L)
    val LogonServer: LSA_UNICODE_STRING get() = memberAt(72L)
    val UserParameters: LSA_UNICODE_STRING get() = memberAt(88L)
}

typealias MSV1_0_LOGON_SUBMIT_TYPE = Int

const val MsV1_0InteractiveLogon: Int = 2

const val MsV1_0Lm20Logon: Int = 3

const val MsV1_0NetworkLogon: Int = 4

const val MsV1_0SubAuthLogon: Int = 5

const val MsV1_0WorkstationUnlockLogon: Int = 7

const val MsV1_0S4ULogon: Int = 12

const val MsV1_0VirtualLogon: Int = 82

const val MsV1_0NoElevationLogon: Int = 83

const val MsV1_0LuidLogon: Int = 84

class MSV1_0_NTLM3_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val Response: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var RespType: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var HiRespType: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
    var Flags: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var MsgWord: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var TimeStamp: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    val ChallengeFromClient: CPointer<UByteVar> get() = arrayMemberAt(32L)
    var AvPairsOff: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val Buffer: CPointer<UByteVar> get() = arrayMemberAt(44L)
}

class MSV1_0_PASSTHROUGH_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val DomainName: LSA_UNICODE_STRING get() = memberAt(8L)
    val PackageName: LSA_UNICODE_STRING get() = memberAt(24L)
    var DataLength: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var LogonData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var Pad: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
}

class MSV1_0_PASSTHROUGH_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Pad: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var DataLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ValidationData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias MSV1_0_PROFILE_BUFFER_TYPE = Int

const val MsV1_0InteractiveProfile: Int = 2

const val MsV1_0Lm20LogonProfile: Int = 3

const val MsV1_0SmartCardProfile: Int = 4

typealias MSV1_0_PROTOCOL_MESSAGE_TYPE = Int

const val MsV1_0Lm20ChallengeRequest: Int = 0

const val MsV1_0Lm20GetChallengeResponse: Int = 1

const val MsV1_0EnumerateUsers: Int = 2

const val MsV1_0GetUserInfo: Int = 3

const val MsV1_0ReLogonUsers: Int = 4

const val MsV1_0ChangePassword: Int = 5

const val MsV1_0ChangeCachedPassword: Int = 6

const val MsV1_0GenericPassthrough: Int = 7

const val MsV1_0CacheLogon: Int = 8

const val MsV1_0SubAuth: Int = 9

const val MsV1_0DeriveCredential: Int = 10

const val MsV1_0CacheLookup: Int = 11

const val MsV1_0SetProcessOption: Int = 12

const val MsV1_0ConfigLocalAliases: Int = 13

const val MsV1_0ClearCachedCredentials: Int = 14

const val MsV1_0LookupToken: Int = 15

const val MsV1_0ValidateAuth: Int = 16

const val MsV1_0CacheLookupEx: Int = 17

const val MsV1_0GetCredentialKey: Int = 18

const val MsV1_0SetThreadOption: Int = 19

const val MsV1_0DecryptDpapiMasterKey: Int = 20

const val MsV1_0GetStrongCredentialKey: Int = 21

const val MsV1_0TransferCred: Int = 22

const val MsV1_0ProvisionTbal: Int = 23

const val MsV1_0DeleteTbalSecrets: Int = 24

class MSV1_0_REMOTE_SUPPLEMENTAL_CREDENTIAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(37, 1)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val CredentialKey: MSV1_0_CREDENTIAL_KEY get() = memberAt(8L)
    var CredentialKeyType: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var EncryptedCredsSize: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val EncryptedCreds: CPointer<UByteVar> get() = arrayMemberAt(36L)
}

class MSV1_0_S4U_LOGON(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val UserPrincipalName: LSA_UNICODE_STRING get() = memberAt(8L)
    val DomainName: LSA_UNICODE_STRING get() = memberAt(24L)
}

class MSV1_0_SUBAUTH_LOGON(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val LogonDomainName: LSA_UNICODE_STRING get() = memberAt(8L)
    val UserName: LSA_UNICODE_STRING get() = memberAt(24L)
    val Workstation: LSA_UNICODE_STRING get() = memberAt(40L)
    val ChallengeToClient: CPointer<UByteVar> get() = arrayMemberAt(56L)
    val AuthenticationInfo1: LSA_STRING get() = memberAt(64L)
    val AuthenticationInfo2: LSA_STRING get() = memberAt(80L)
    var ParameterControl: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var SubAuthPackageId: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
}

class MSV1_0_SUBAUTH_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var SubAuthPackageId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SubAuthInfoLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var SubAuthSubmitBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class MSV1_0_SUBAUTH_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var SubAuthInfoLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SubAuthReturnBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class MSV1_0_SUPPLEMENTAL_CREDENTIAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val LmPassword: CPointer<UByteVar> get() = arrayMemberAt(8L)
    val NtPassword: CPointer<UByteVar> get() = arrayMemberAt(24L)
}

class MSV1_0_SUPPLEMENTAL_CREDENTIAL_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val NtPassword: CPointer<UByteVar> get() = arrayMemberAt(8L)
    val CredentialKey: MSV1_0_CREDENTIAL_KEY get() = memberAt(24L)
}

class MSV1_0_SUPPLEMENTAL_CREDENTIAL_V3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(68, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var CredentialKeyType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val NtPassword: CPointer<UByteVar> get() = arrayMemberAt(12L)
    val CredentialKey: MSV1_0_CREDENTIAL_KEY get() = memberAt(28L)
    val ShaPassword: CPointer<UByteVar> get() = arrayMemberAt(48L)
}

class MSV1_0_VALIDATION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var LogoffTime: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var KickoffTime: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    val LogonServer: LSA_UNICODE_STRING get() = memberAt(16L)
    val LogonDomainName: LSA_UNICODE_STRING get() = memberAt(32L)
    val SessionKey: USER_SESSION_KEY get() = memberAt(48L)
    var Authoritative: UByte
        get() = memberAt<UByteVar>(64L).value
        set(value) {
            memberAt<UByteVar>(64L).value = value
        }
    var UserFlags: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var WhichFields: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var UserId: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
}

typealias MSV_SUBAUTH_LOGON_PARAMETER_CONTROL = UInt

const val MSV1_0_CLEARTEXT_PASSWORD_ALLOWED: UInt = 0x2u

const val MSV1_0_UPDATE_LOGON_STATISTICS: UInt = 0x4u

const val MSV1_0_RETURN_USER_PARAMETERS: UInt = 0x8u

const val MSV1_0_DONT_TRY_GUEST_ACCOUNT: UInt = 0x10u

const val MSV1_0_ALLOW_SERVER_TRUST_ACCOUNT: UInt = 0x20u

const val MSV1_0_RETURN_PASSWORD_EXPIRY: UInt = 0x40u

const val MSV1_0_ALLOW_WORKSTATION_TRUST_ACCOUNT: UInt = 0x800u

const val MSV1_0_TRY_GUEST_ACCOUNT_ONLY: UInt = 0x100u

const val MSV1_0_RETURN_PROFILE_PATH: UInt = 0x200u

const val MSV1_0_TRY_SPECIFIED_DOMAIN_ONLY: UInt = 0x400u

typealias MSV_SUB_AUTHENTICATION_FILTER = UInt

const val LOGON_GUEST: UInt = 0x1u

const val LOGON_NOENCRYPTION: UInt = 0x2u

const val LOGON_CACHED_ACCOUNT: UInt = 0x4u

const val LOGON_USED_LM_PASSWORD: UInt = 0x8u

const val LOGON_EXTRA_SIDS: UInt = 0x20u

const val LOGON_SUBAUTH_SESSION_KEY: UInt = 0x40u

const val LOGON_SERVER_TRUST_ACCOUNT: UInt = 0x80u

const val LOGON_PROFILE_PATH_RETURNED: UInt = 0x400u

const val LOGON_RESOURCE_GROUPS: UInt = 0x200u

typealias MSV_SUPPLEMENTAL_CREDENTIAL_FLAGS = UInt

const val MSV1_0_CRED_LM_PRESENT: UInt = 0x1u

const val MSV1_0_CRED_NT_PRESENT: UInt = 0x2u

const val MSV1_0_CRED_VERSION: UInt = 0x0u

class NEGOTIATE_CALLER_NAME_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var MessageType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val LogonId: platform.windows.LUID get() = memberAt(4L)
}

class NEGOTIATE_CALLER_NAME_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var MessageType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CallerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias NEGOTIATE_MESSAGES = Int

const val NegEnumPackagePrefixes: Int = 0

const val NegGetCallerName: Int = 1

const val NegTransferCredentials: Int = 2

const val NegMsgReserved1: Int = 3

const val NegCallPackageMax: Int = 4

class NEGOTIATE_PACKAGE_PREFIX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var PackageId: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var PackageDataA: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var PackageDataW: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var PrefixLen: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    val Prefix: CPointer<UByteVar> get() = arrayMemberAt(32L)
}

class NEGOTIATE_PACKAGE_PREFIXES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var MessageType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PrefixCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Offset: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Pad: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class NETLOGON_GENERIC_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    val Identity: NETLOGON_LOGON_IDENTITY_INFO get() = memberAt(0L)
    val PackageName: LSA_UNICODE_STRING get() = memberAt(64L)
    var DataLength: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var LogonData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
}

class NETLOGON_INTERACTIVE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    val Identity: NETLOGON_LOGON_IDENTITY_INFO get() = memberAt(0L)
    val LmOwfPassword: windows.win32.system.passwordmanagement.LM_OWF_PASSWORD get() = memberAt(64L)
    val NtOwfPassword: windows.win32.system.passwordmanagement.LM_OWF_PASSWORD get() = memberAt(80L)
}

class NETLOGON_LOGON_IDENTITY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val LogonDomainName: LSA_UNICODE_STRING get() = memberAt(0L)
    var ParameterControl: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var LogonId: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    val UserName: LSA_UNICODE_STRING get() = memberAt(32L)
    val Workstation: LSA_UNICODE_STRING get() = memberAt(48L)
}

typealias NETLOGON_LOGON_INFO_CLASS = Int

const val NetlogonInteractiveInformation: Int = 1

const val NetlogonNetworkInformation: Int = 2

const val NetlogonServiceInformation: Int = 3

const val NetlogonGenericInformation: Int = 4

const val NetlogonInteractiveTransitiveInformation: Int = 5

const val NetlogonNetworkTransitiveInformation: Int = 6

const val NetlogonServiceTransitiveInformation: Int = 7

const val NetlogonTicketLogonInformation: Int = 8

class NETLOGON_NETWORK_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    val Identity: NETLOGON_LOGON_IDENTITY_INFO get() = memberAt(0L)
    val LmChallenge: CLEAR_BLOCK get() = memberAt(64L)
    val NtChallengeResponse: LSA_STRING get() = memberAt(72L)
    val LmChallengeResponse: LSA_STRING get() = memberAt(88L)
}

class NETLOGON_SERVICE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    val Identity: NETLOGON_LOGON_IDENTITY_INFO get() = memberAt(0L)
    val LmOwfPassword: windows.win32.system.passwordmanagement.LM_OWF_PASSWORD get() = memberAt(64L)
    val NtOwfPassword: windows.win32.system.passwordmanagement.LM_OWF_PASSWORD get() = memberAt(80L)
}

class NETLOGON_TARGET_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var Type: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val NbComputerName: LSA_UNICODE_STRING get() = memberAt(8L)
    val NbDomainName: LSA_UNICODE_STRING get() = memberAt(24L)
    val DnsComputerName: LSA_UNICODE_STRING get() = memberAt(40L)
    val DnsDomainName: LSA_UNICODE_STRING get() = memberAt(56L)
    val DnsTreeName: LSA_UNICODE_STRING get() = memberAt(72L)
    val TargetName: LSA_UNICODE_STRING get() = memberAt(88L)
}

class PKU2U_CERTIFICATE_S4U_LOGON(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var MessageType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val UserPrincipalName: LSA_UNICODE_STRING get() = memberAt(8L)
    val DomainName: LSA_UNICODE_STRING get() = memberAt(24L)
    var CertificateLength: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var Certificate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class PKU2U_CERT_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var CertOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CertLength: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
}

class PKU2U_CREDUI_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Version: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var cbHeaderLength: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var cbStructureLength: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var CertArrayCount: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var CertArrayOffset: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

typealias PKU2U_LOGON_SUBMIT_TYPE = Int

const val Pku2uCertificateS4ULogon: Int = 14

class POLICY_ACCOUNT_DOMAIN_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val DomainName: LSA_UNICODE_STRING get() = memberAt(0L)
    var DomainSid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class POLICY_AUDIT_CATEGORIES_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var MaximumCategoryCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SubCategoriesInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class POLICY_AUDIT_EVENTS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var AuditingMode: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var EventAuditingOptions: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var MaximumAuditEventCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias POLICY_AUDIT_EVENT_TYPE = Int

const val AuditCategorySystem: Int = 0

const val AuditCategoryLogon: Int = 1

const val AuditCategoryObjectAccess: Int = 2

const val AuditCategoryPrivilegeUse: Int = 3

const val AuditCategoryDetailedTracking: Int = 4

const val AuditCategoryPolicyChange: Int = 5

const val AuditCategoryAccountManagement: Int = 6

const val AuditCategoryDirectoryServiceAccess: Int = 7

const val AuditCategoryAccountLogon: Int = 8

class POLICY_AUDIT_FULL_QUERY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    var ShutDownOnFull: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var LogIsFull: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
}

class POLICY_AUDIT_FULL_SET_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var ShutDownOnFull: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class POLICY_AUDIT_LOG_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var AuditLogPercentFull: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MaximumLogSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var AuditRetentionPeriod: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var AuditLogFullShutdownInProgress: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var TimeToShutdown: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var NextAuditRecordId: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class POLICY_AUDIT_SID_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var UsersCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var UserSidArray: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class POLICY_AUDIT_SUBCATEGORIES_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var MaximumSubCategoryCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var EventAuditingOptions: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class POLICY_DEFAULT_QUOTA_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val QuotaLimits: windows.win32.security.QUOTA_LIMITS get() = memberAt(0L)
}

class POLICY_DNS_DOMAIN_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val Name: LSA_UNICODE_STRING get() = memberAt(0L)
    val DnsDomainName: LSA_UNICODE_STRING get() = memberAt(16L)
    val DnsForestName: LSA_UNICODE_STRING get() = memberAt(32L)
    val DomainGuid: GUID get() = memberAt(48L)
    var Sid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class POLICY_DOMAIN_EFS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var InfoLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var EfsBlob: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias POLICY_DOMAIN_INFORMATION_CLASS = Int

const val PolicyDomainEfsInformation: Int = 2

const val PolicyDomainKerberosTicketInformation: Int = 3

class POLICY_DOMAIN_KERBEROS_TICKET_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var AuthenticationOptions: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MaxServiceTicketAge: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var MaxTicketAge: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var MaxRenewAge: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var MaxClockSkew: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var Reserved: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
}

typealias POLICY_INFORMATION_CLASS = Int

const val PolicyAuditLogInformation: Int = 1

const val PolicyAuditEventsInformation: Int = 2

const val PolicyPrimaryDomainInformation: Int = 3

const val PolicyPdAccountInformation: Int = 4

const val PolicyAccountDomainInformation: Int = 5

const val PolicyLsaServerRoleInformation: Int = 6

const val PolicyReplicaSourceInformation: Int = 7

const val PolicyDefaultQuotaInformation: Int = 8

const val PolicyModificationInformation: Int = 9

const val PolicyAuditFullSetInformation: Int = 10

const val PolicyAuditFullQueryInformation: Int = 11

const val PolicyDnsDomainInformation: Int = 12

const val PolicyDnsDomainInformationInt: Int = 13

const val PolicyLocalAccountDomainInformation: Int = 14

const val PolicyMachineAccountInformation: Int = 15

const val PolicyMachineAccountInformation2: Int = 16

const val PolicyLastEntry: Int = 17

typealias POLICY_LSA_SERVER_ROLE = Int

const val PolicyServerRoleBackup: Int = 2

const val PolicyServerRolePrimary: Int = 3

class POLICY_LSA_SERVER_ROLE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var LsaServerRole: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class POLICY_MACHINE_ACCT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Rid: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Sid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class POLICY_MACHINE_ACCT_INFO2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Rid: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Sid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val ObjectGuid: GUID get() = memberAt(16L)
}

class POLICY_MODIFICATION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ModifiedId: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var DatabaseCreationTime: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
}

typealias POLICY_NOTIFICATION_INFORMATION_CLASS = Int

const val PolicyNotifyAuditEventsInformation: Int = 1

const val PolicyNotifyAccountDomainInformation: Int = 2

const val PolicyNotifyServerRoleInformation: Int = 3

const val PolicyNotifyDnsDomainInformation: Int = 4

const val PolicyNotifyDomainEfsInformation: Int = 5

const val PolicyNotifyDomainKerberosTicketInformation: Int = 6

const val PolicyNotifyMachineAccountPasswordInformation: Int = 7

const val PolicyNotifyGlobalSaclInformation: Int = 8

const val PolicyNotifyMax: Int = 9

class POLICY_PD_ACCOUNT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val Name: LSA_UNICODE_STRING get() = memberAt(0L)
}

class POLICY_PRIMARY_DOMAIN_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val Name: LSA_UNICODE_STRING get() = memberAt(0L)
    var Sid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class POLICY_REPLICA_SOURCE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val ReplicaSource: LSA_UNICODE_STRING get() = memberAt(0L)
    val ReplicaAccountName: LSA_UNICODE_STRING get() = memberAt(16L)
}

class PctPublicKey(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Type: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbKey: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val pKey: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class SAM_REGISTER_MAPPING_ELEMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Original: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Mapped: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Continuable: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
}

class SAM_REGISTER_MAPPING_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Count: UInt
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

class SAM_REGISTER_MAPPING_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Lists: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias SASL_AUTHZID_STATE = Int

const val Sasl_AuthZIDForbidden: Int = 0

const val Sasl_AuthZIDProcessed: Int = 1

class SCHANNEL_ALERT_TOKEN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwTokenType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwAlertType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwAlertNumber: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias SCHANNEL_ALERT_TOKEN_ALERT_TYPE = UInt

const val TLS1_ALERT_WARNING: UInt = 0x1u

const val TLS1_ALERT_FATAL: UInt = 0x2u

class SCHANNEL_CERT_HASH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hProv: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    val ShaHash: CPointer<UByteVar> get() = arrayMemberAt(16L)
}

class SCHANNEL_CERT_HASH_STORE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(296, 8)

    var dwLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hProv: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    val ShaHash: CPointer<UByteVar> get() = arrayMemberAt(16L)
    val pwszStoreName: CPointer<UShortVar> get() = arrayMemberAt(36L)
}

class SCHANNEL_CLIENT_SIGNATURE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(68, 4)

    var cbLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var aiHash: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbHash: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val HashValue: CPointer<UByteVar> get() = arrayMemberAt(12L)
    val CertThumbprint: CPointer<UByteVar> get() = arrayMemberAt(48L)
}

class SCHANNEL_CRED(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cCreds: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var paCred: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hRootStore: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cMappers: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var aphMappers: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cSupportedAlgs: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var palgSupportedAlgs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var grbitEnabledProtocols: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var dwMinimumCipherStrength: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var dwMaximumCipherStrength: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var dwSessionLifespan: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var dwCredFormat: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
}

typealias SCHANNEL_CRED_FLAGS = UInt

const val SCH_CRED_AUTO_CRED_VALIDATION: UInt = 0x20u

const val SCH_CRED_CACHE_ONLY_URL_RETRIEVAL_ON_CREATE: UInt = 0x20000u

const val SCH_DISABLE_RECONNECTS: UInt = 0x80u

const val SCH_CRED_IGNORE_NO_REVOCATION_CHECK: UInt = 0x800u

const val SCH_CRED_IGNORE_REVOCATION_OFFLINE: UInt = 0x1000u

const val SCH_CRED_MANUAL_CRED_VALIDATION: UInt = 0x8u

const val SCH_CRED_NO_DEFAULT_CREDS: UInt = 0x10u

const val SCH_CRED_NO_SERVERNAME_CHECK: UInt = 0x4u

const val SCH_CRED_NO_SYSTEM_MAPPER: UInt = 0x2u

const val SCH_CRED_REVOCATION_CHECK_CHAIN: UInt = 0x200u

const val SCH_CRED_REVOCATION_CHECK_CHAIN_EXCLUDE_ROOT: UInt = 0x400u

const val SCH_CRED_REVOCATION_CHECK_END_CERT: UInt = 0x100u

const val SCH_CRED_USE_DEFAULT_CREDS: UInt = 0x40u

const val SCH_SEND_AUX_RECORD: UInt = 0x200000u

const val SCH_SEND_ROOT_CERT: UInt = 0x40000u

const val SCH_USE_STRONG_CRYPTO: UInt = 0x400000u

const val SCH_USE_PRESHAREDKEY_ONLY: UInt = 0x800000u

class SCHANNEL_SESSION_TOKEN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwTokenType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias SCHANNEL_SESSION_TOKEN_FLAGS = UInt

const val SSL_SESSION_ENABLE_RECONNECTS: UInt = 0x1u

const val SSL_SESSION_DISABLE_RECONNECTS: UInt = 0x2u

class SCH_CRED(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cCreds: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var paSecret: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var paPublic: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cMappers: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var aphMappers: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class SCH_CREDENTIALS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwCredFormat: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cCreds: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var paCred: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hRootStore: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cMappers: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var aphMappers: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var dwSessionLifespan: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var cTlsParameters: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var pTlsParameters: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class SCH_CRED_PUBLIC_CERTCHAIN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbCertChain: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pCertChain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SCH_CRED_SECRET_CAPI(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hProv: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class SCH_CRED_SECRET_PRIVKEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pPrivateKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbPrivateKey: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pszPassword: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class SCH_EXTENSION_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ExtensionType: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var pExtData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbExtData: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class SECPKG_APP_MODE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var UserFunction: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Argument1: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Argument2: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    val UserData: SecBuffer get() = memberAt(24L)
    var ReturnToLsa: UByte
        get() = memberAt<UByteVar>(40L).value
        set(value) {
            memberAt<UByteVar>(40L).value = value
        }
}

typealias SECPKG_ATTR = UInt

const val SECPKG_ATTR_C_ACCESS_TOKEN: UInt = 0x80000012u

const val SECPKG_ATTR_C_FULL_ACCESS_TOKEN: UInt = 0x80000082u

const val SECPKG_ATTR_CERT_TRUST_STATUS: UInt = 0x80000084u

const val SECPKG_ATTR_CREDS: UInt = 0x80000080u

const val SECPKG_ATTR_CREDS_2: UInt = 0x80000086u

const val SECPKG_ATTR_NEGOTIATION_PACKAGE: UInt = 0x80000081u

const val SECPKG_ATTR_PACKAGE_INFO: UInt = 0xau

const val SECPKG_ATTR_SERVER_AUTH_FLAGS: UInt = 0x80000083u

const val SECPKG_ATTR_SIZES: UInt = 0x0u

const val SECPKG_ATTR_SUBJECT_SECURITY_ATTRIBUTES: UInt = 0x7cu

const val SECPKG_ATTR_APP_DATA: UInt = 0x5eu

const val SECPKG_ATTR_EAP_PRF_INFO: UInt = 0x65u

const val SECPKG_ATTR_EARLY_START: UInt = 0x69u

const val SECPKG_ATTR_DTLS_MTU: UInt = 0x22u

const val SECPKG_ATTR_KEYING_MATERIAL_INFO: UInt = 0x6au

const val SECPKG_ATTR_ACCESS_TOKEN: UInt = 0x12u

const val SECPKG_ATTR_AUTHORITY: UInt = 0x6u

const val SECPKG_ATTR_CLIENT_SPECIFIED_TARGET: UInt = 0x1bu

const val SECPKG_ATTR_CONNECTION_INFO: UInt = 0x5au

const val SECPKG_ATTR_DCE_INFO: UInt = 0x3u

const val SECPKG_ATTR_ENDPOINT_BINDINGS: UInt = 0x1au

const val SECPKG_ATTR_EAP_KEY_BLOCK: UInt = 0x5bu

const val SECPKG_ATTR_FLAGS: UInt = 0xeu

const val SECPKG_ATTR_ISSUER_LIST_EX: UInt = 0x59u

const val SECPKG_ATTR_KEY_INFO: UInt = 0x5u

const val SECPKG_ATTR_LAST_CLIENT_TOKEN_STATUS: UInt = 0x1eu

const val SECPKG_ATTR_LIFESPAN: UInt = 0x2u

const val SECPKG_ATTR_LOCAL_CERT_CONTEXT: UInt = 0x54u

const val SECPKG_ATTR_LOCAL_CRED: UInt = 0x52u

const val SECPKG_ATTR_NAMES: UInt = 0x1u

const val SECPKG_ATTR_NATIVE_NAMES: UInt = 0xdu

const val SECPKG_ATTR_NEGOTIATION_INFO: UInt = 0xcu

const val SECPKG_ATTR_PASSWORD_EXPIRY: UInt = 0x8u

const val SECPKG_ATTR_REMOTE_CERT_CONTEXT: UInt = 0x53u

const val SECPKG_ATTR_ROOT_STORE: UInt = 0x55u

const val SECPKG_ATTR_SESSION_KEY: UInt = 0x9u

const val SECPKG_ATTR_SESSION_INFO: UInt = 0x5du

const val SECPKG_ATTR_STREAM_SIZES: UInt = 0x4u

const val SECPKG_ATTR_SUPPORTED_SIGNATURES: UInt = 0x66u

const val SECPKG_ATTR_TARGET_INFORMATION: UInt = 0x11u

const val SECPKG_ATTR_UNIQUE_BINDINGS: UInt = 0x19u

typealias SECPKG_ATTR_LCT_STATUS = Int

const val SecPkgAttrLastClientTokenYes: Int = 0

const val SecPkgAttrLastClientTokenNo: Int = 1

const val SecPkgAttrLastClientTokenMaybe: Int = 2

class SECPKG_BYTE_VECTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var ByteArrayOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ByteArrayLength: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
}

class SECPKG_CALL_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ProcessId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ThreadId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Attributes: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var CallCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var MechOid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias SECPKG_CALL_PACKAGE_MESSAGE_TYPE = Int

const val SecPkgCallPackageMinMessage: Int = 1024

const val SecPkgCallPackagePinDcMessage: Int = 1024

const val SecPkgCallPackageUnpinAllDcsMessage: Int = 1025

const val SecPkgCallPackageTransferCredMessage: Int = 1026

const val SecPkgCallPackageMaxMessage: Int = 1026

class SECPKG_CALL_PACKAGE_PIN_DC_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var MessageType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val DomainName: LSA_UNICODE_STRING get() = memberAt(8L)
    val DcName: LSA_UNICODE_STRING get() = memberAt(24L)
    var DcFlags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class SECPKG_CALL_PACKAGE_TRANSFER_CRED_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var MessageType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val OriginLogonId: platform.windows.LUID get() = memberAt(4L)
    val DestinationLogonId: platform.windows.LUID get() = memberAt(12L)
    var Flags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class SECPKG_CALL_PACKAGE_UNPIN_ALL_DCS_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var MessageType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class SECPKG_CLIENT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val LogonId: platform.windows.LUID get() = memberAt(0L)
    var ProcessID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ThreadID: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var HasTcbPrivilege: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var Impersonating: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
    var Restricted: UByte
        get() = memberAt<UByteVar>(18L).value
        set(value) {
            memberAt<UByteVar>(18L).value = value
        }
    var ClientFlags: UByte
        get() = memberAt<UByteVar>(19L).value
        set(value) {
            memberAt<UByteVar>(19L).value = value
        }
    var ImpersonationLevel: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var ClientToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class SECPKG_CLIENT_INFO_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val LogonId: platform.windows.LUID get() = memberAt(0L)
    var ProcessID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ThreadID: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var HasTcbPrivilege: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var Impersonating: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
    var Restricted: UByte
        get() = memberAt<UByteVar>(18L).value
        set(value) {
            memberAt<UByteVar>(18L).value = value
        }
    var ClientFlags: UByte
        get() = memberAt<UByteVar>(19L).value
        set(value) {
            memberAt<UByteVar>(19L).value = value
        }
    var ImpersonationLevel: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var ClientToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val IdentificationLogonId: platform.windows.LUID get() = memberAt(32L)
    var IdentificationToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class SECPKG_CONTEXT_THUNKS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var InfoLevelCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Levels: CPointer<UIntVar> get() = arrayMemberAt(4L)
}

typealias SECPKG_CRED = UInt

const val SECPKG_CRED_INBOUND: UInt = 0x1u

const val SECPKG_CRED_OUTBOUND: UInt = 0x2u

class SECPKG_CREDENTIAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var Version: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var cbHeaderLength: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var cbStructureLength: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ClientProcess: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ClientThread: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val LogonId: platform.windows.LUID get() = memberAt(24L)
    var ClientToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var SessionId: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val ModifiedId: platform.windows.LUID get() = memberAt(44L)
    var fCredentials: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    val PrincipalName: SECPKG_BYTE_VECTOR get() = memberAt(60L)
    val PackageList: SECPKG_BYTE_VECTOR get() = memberAt(68L)
    val MarshaledSuppliedCreds: SECPKG_BYTE_VECTOR get() = memberAt(76L)
}

typealias SECPKG_CRED_CLASS = Int

const val SecPkgCredClass_None: Int = 0

const val SecPkgCredClass_Ephemeral: Int = 10

const val SecPkgCredClass_PersistedGeneric: Int = 20

const val SecPkgCredClass_PersistedSpecific: Int = 30

const val SecPkgCredClass_Explicit: Int = 40

class SECPKG_DLL_FUNCTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var AllocateHeap: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var FreeHeap: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var RegisterCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var LocatePackageById: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class SECPKG_EVENT_NOTIFY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var EventClass: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var EventDataSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var EventData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var PackageParameter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class SECPKG_EVENT_PACKAGE_CHANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var ChangeType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PackageId: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    val PackageName: SECURITY_STRING get() = memberAt(16L)
}

class SECPKG_EVENT_ROLE_CHANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var PreviousRole: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var NewRole: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class SECPKG_EXTENDED_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    class _Info_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(48, 8)

        val GssInfo: SECPKG_GSS_INFO get() = memberAt(0L)
        val ContextThunks: SECPKG_CONTEXT_THUNKS get() = memberAt(0L)
        val MutualAuthLevel: SECPKG_MUTUAL_AUTH_LEVEL get() = memberAt(0L)
        val WowClientDll: SECPKG_WOW_CLIENT_DLL get() = memberAt(0L)
        val ExtraOids: SECPKG_EXTRA_OIDS get() = memberAt(0L)
        val Nego2Info: SECPKG_NEGO2_INFO get() = memberAt(0L)
    }

    var Class: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Info: _Info_e__Union get() = memberAt(8L)
}

typealias SECPKG_EXTENDED_INFORMATION_CLASS = Int

const val SecpkgGssInfo: Int = 1

const val SecpkgContextThunks: Int = 2

const val SecpkgMutualAuthLevel: Int = 3

const val SecpkgWowClientDll: Int = 4

const val SecpkgExtraOids: Int = 5

const val SecpkgMaxInfo: Int = 6

const val SecpkgNego2Info: Int = 7

class SECPKG_EXTRA_OIDS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    var OidCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Oids: CPointer<SECPKG_SERIALIZED_OID> get() = arrayMemberAt(4L)
}

class SECPKG_FAILURE_REASON(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Status: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Reason: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

typealias SECPKG_FAILURE_SPECIAL_REASON = Int

const val SecpkgFailureReason_Unknown: Int = 0

const val SecpkgFailureReason_NoFailure: Int = 1

const val SecpkgFailureReason_LocalAccount: Int = 2

const val SecpkgFailureReason_DomainAccount: Int = 3

const val SecpkgFailureReason_CloudAccount: Int = 4

const val SecpkgFailureReason_NullTarget: Int = 5

const val SecpkgFailureReason_UnknownTarget: Int = 6

const val SecpkgFailureReason_IpAddress: Int = 7

const val SecpkgFailureReason_DupTarget: Int = 8

const val SecpkgFailureReason_NoLineOfSight: Int = 9

const val SecpkgFailureReason_Loopback: Int = 10

const val SecpkgFailureReason_NullSession: Int = 11

const val SecpkgFailureReason_GlobalSPN: Int = 12

class SECPKG_FUNCTION_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(344, 8)

    var InitializePackage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var LogonUserA: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var CallPackage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var LogonTerminated: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var CallPackageUntrusted: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var CallPackagePassthrough: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var LogonUserExA: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var LogonUserEx2: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var Initialize: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var Shutdown: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var GetInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var AcceptCredentials: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var AcquireCredentialsHandleA: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var QueryCredentialsAttributesA: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var FreeCredentialsHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var SaveCredentials: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var GetCredentials: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var DeleteCredentials: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var InitLsaModeContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var AcceptLsaModeContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var DeleteContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
    var ApplyControlToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
    var GetUserInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(176L).value
        set(value) {
            memberAt<COpaquePointerVar>(176L).value = value
        }
    var GetExtendedInformation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(184L).value
        set(value) {
            memberAt<COpaquePointerVar>(184L).value = value
        }
    var QueryContextAttributesA: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(192L).value
        set(value) {
            memberAt<COpaquePointerVar>(192L).value = value
        }
    var AddCredentialsA: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(200L).value
        set(value) {
            memberAt<COpaquePointerVar>(200L).value = value
        }
    var SetExtendedInformation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(208L).value
        set(value) {
            memberAt<COpaquePointerVar>(208L).value = value
        }
    var SetContextAttributesA: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(216L).value
        set(value) {
            memberAt<COpaquePointerVar>(216L).value = value
        }
    var SetCredentialsAttributesA: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(224L).value
        set(value) {
            memberAt<COpaquePointerVar>(224L).value = value
        }
    var ChangeAccountPasswordA: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(232L).value
        set(value) {
            memberAt<COpaquePointerVar>(232L).value = value
        }
    var QueryMetaData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(240L).value
        set(value) {
            memberAt<COpaquePointerVar>(240L).value = value
        }
    var ExchangeMetaData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(248L).value
        set(value) {
            memberAt<COpaquePointerVar>(248L).value = value
        }
    var GetCredUIContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(256L).value
        set(value) {
            memberAt<COpaquePointerVar>(256L).value = value
        }
    var UpdateCredentials: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(264L).value
        set(value) {
            memberAt<COpaquePointerVar>(264L).value = value
        }
    var ValidateTargetInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(272L).value
        set(value) {
            memberAt<COpaquePointerVar>(272L).value = value
        }
    var PostLogonUser: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(280L).value
        set(value) {
            memberAt<COpaquePointerVar>(280L).value = value
        }
    var GetRemoteCredGuardLogonBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(288L).value
        set(value) {
            memberAt<COpaquePointerVar>(288L).value = value
        }
    var GetRemoteCredGuardSupplementalCreds: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(296L).value
        set(value) {
            memberAt<COpaquePointerVar>(296L).value = value
        }
    var GetTbalSupplementalCreds: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(304L).value
        set(value) {
            memberAt<COpaquePointerVar>(304L).value = value
        }
    var LogonUserEx3: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(312L).value
        set(value) {
            memberAt<COpaquePointerVar>(312L).value = value
        }
    var PreLogonUserSurrogate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(320L).value
        set(value) {
            memberAt<COpaquePointerVar>(320L).value = value
        }
    var PostLogonUserSurrogate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(328L).value
        set(value) {
            memberAt<COpaquePointerVar>(328L).value = value
        }
    var ExtractTargetInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(336L).value
        set(value) {
            memberAt<COpaquePointerVar>(336L).value = value
        }
}

class SECPKG_GSS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var EncodedIdLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val EncodedId: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class SECPKG_KERNEL_FUNCTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var AllocateHeap: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var FreeHeap: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var CreateContextList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var InsertListEntry: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ReferenceListEntry: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var DereferenceListEntry: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var SerializeWinntAuthData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var SerializeSchannelAuthData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var LocatePackageById: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class SECPKG_KERNEL_FUNCTION_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    var Initialize: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var DeleteContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var InitContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var MapHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Sign: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Verify: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var Seal: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var Unseal: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var GetToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var QueryAttributes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var CompleteToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var ExportContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var ImportContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var SetPackagePagingMode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var SerializeAuthData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
}

class SECPKG_MUTUAL_AUTH_LEVEL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var MutualAuthLevel: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

typealias SECPKG_NAME_TYPE = Int

const val SecNameSamCompatible: Int = 0

const val SecNameAlternateId: Int = 1

const val SecNameFlat: Int = 2

const val SecNameDN: Int = 3

const val SecNameSPN: Int = 4

class SECPKG_NEGO2_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val AuthScheme: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var PackageFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class SECPKG_NTLM_TARGETINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MsvAvNbComputerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var MsvAvNbDomainName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var MsvAvDnsComputerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var MsvAvDnsDomainName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var MsvAvDnsTreeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var MsvAvFlags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    val MsvAvTimestamp: platform.windows.FILETIME get() = memberAt(52L)
    var MsvAvTargetName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

typealias SECPKG_PACKAGE_CHANGE_TYPE = UInt

const val SECPKG_PACKAGE_CHANGE_LOAD: UInt = 0x0u

const val SECPKG_PACKAGE_CHANGE_UNLOAD: UInt = 0x1u

const val SECPKG_PACKAGE_CHANGE_SELECT: UInt = 0x2u

class SECPKG_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MachineState: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SetupMode: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var DomainSid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val DomainName: LSA_UNICODE_STRING get() = memberAt(24L)
    val DnsDomainName: LSA_UNICODE_STRING get() = memberAt(40L)
    val DomainGuid: GUID get() = memberAt(56L)
}

class SECPKG_POST_LOGON_USER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val LogonId: platform.windows.LUID get() = memberAt(4L)
    val LinkedLogonId: platform.windows.LUID get() = memberAt(12L)
}

class SECPKG_PRIMARY_CRED(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(200, 8)

    val LogonId: platform.windows.LUID get() = memberAt(0L)
    val DownlevelName: LSA_UNICODE_STRING get() = memberAt(8L)
    val DomainName: LSA_UNICODE_STRING get() = memberAt(24L)
    val Password: LSA_UNICODE_STRING get() = memberAt(40L)
    val OldPassword: LSA_UNICODE_STRING get() = memberAt(56L)
    var UserSid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    val DnsDomainName: LSA_UNICODE_STRING get() = memberAt(88L)
    val Upn: LSA_UNICODE_STRING get() = memberAt(104L)
    val LogonServer: LSA_UNICODE_STRING get() = memberAt(120L)
    val Spare1: LSA_UNICODE_STRING get() = memberAt(136L)
    val Spare2: LSA_UNICODE_STRING get() = memberAt(152L)
    val Spare3: LSA_UNICODE_STRING get() = memberAt(168L)
    val Spare4: LSA_UNICODE_STRING get() = memberAt(184L)
}

class SECPKG_PRIMARY_CRED_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(224, 8)

    val LogonId: platform.windows.LUID get() = memberAt(0L)
    val DownlevelName: LSA_UNICODE_STRING get() = memberAt(8L)
    val DomainName: LSA_UNICODE_STRING get() = memberAt(24L)
    val Password: LSA_UNICODE_STRING get() = memberAt(40L)
    val OldPassword: LSA_UNICODE_STRING get() = memberAt(56L)
    var UserSid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    val DnsDomainName: LSA_UNICODE_STRING get() = memberAt(88L)
    val Upn: LSA_UNICODE_STRING get() = memberAt(104L)
    val LogonServer: LSA_UNICODE_STRING get() = memberAt(120L)
    val Spare1: LSA_UNICODE_STRING get() = memberAt(136L)
    val Spare2: LSA_UNICODE_STRING get() = memberAt(152L)
    val Spare3: LSA_UNICODE_STRING get() = memberAt(168L)
    val Spare4: LSA_UNICODE_STRING get() = memberAt(184L)
    var PackageId: ULong
        get() = memberAt<ULongVar>(200L).value
        set(value) {
            memberAt<ULongVar>(200L).value = value
        }
    val PrevLogonId: platform.windows.LUID get() = memberAt(208L)
    var FlagsEx: UInt
        get() = memberAt<UIntVar>(216L).value
        set(value) {
            memberAt<UIntVar>(216L).value = value
        }
}

class SECPKG_REDIRECTED_LOGON_BUFFER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val RedirectedLogonGuid: GUID get() = memberAt(0L)
    var RedirectedLogonHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Init: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Callback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var CleanupCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var GetLogonCreds: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var GetSupplementalCreds: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var GetRedirectedLogonSid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class SECPKG_SERIALIZED_OID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    var OidLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var OidAttributes: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val OidValue: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

typealias SECPKG_SESSIONINFO_TYPE = Int

const val SecSessionPrimaryCred: Int = 0

class SECPKG_SHORT_VECTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var ShortArrayOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ShortArrayCount: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
}

class SECPKG_SUPPLEMENTAL_CRED(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val PackageName: LSA_UNICODE_STRING get() = memberAt(0L)
    var CredentialSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Credentials: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class SECPKG_SUPPLEMENTAL_CRED_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var CredentialCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Credentials: CPointer<SECPKG_SUPPLEMENTAL_CRED> get() = arrayMemberAt(8L)
}

class SECPKG_SUPPLIED_CREDENTIAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var cbHeaderLength: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var cbStructureLength: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val UserName: SECPKG_SHORT_VECTOR get() = memberAt(4L)
    val DomainName: SECPKG_SHORT_VECTOR get() = memberAt(12L)
    val PackedCredentials: SECPKG_BYTE_VECTOR get() = memberAt(20L)
    var CredFlags: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class SECPKG_SURROGATE_LOGON(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val SurrogateLogonID: platform.windows.LUID get() = memberAt(4L)
    var EntryCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Entries: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class SECPKG_SURROGATE_LOGON_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val Type: GUID get() = memberAt(0L)
    var Data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class SECPKG_TARGETINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var DomainSid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ComputerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SECPKG_USER_FUNCTION_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    var InstanceInit: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var InitUserModeContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var MakeSignature: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var VerifySignature: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var SealMessage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var UnsealMessage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var GetContextToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var QueryContextAttributesA: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var CompleteAuthToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var DeleteUserModeContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var FormatCredentials: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var MarshallSupplementalCreds: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var ExportContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var ImportContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var MarshalAttributeData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
}

class SECPKG_WOW_CLIENT_DLL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val WowClientDllPath: SECURITY_STRING get() = memberAt(0L)
}

class SECURITY_LOGON_SESSION_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(272, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val LogonId: platform.windows.LUID get() = memberAt(4L)
    val UserName: LSA_UNICODE_STRING get() = memberAt(16L)
    val LogonDomain: LSA_UNICODE_STRING get() = memberAt(32L)
    val AuthenticationPackage: LSA_UNICODE_STRING get() = memberAt(48L)
    var LogonType: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var Session: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var Sid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var LogonTime: Long
        get() = memberAt<LongVar>(80L).value
        set(value) {
            memberAt<LongVar>(80L).value = value
        }
    val LogonServer: LSA_UNICODE_STRING get() = memberAt(88L)
    val DnsDomainName: LSA_UNICODE_STRING get() = memberAt(104L)
    val Upn: LSA_UNICODE_STRING get() = memberAt(120L)
    var UserFlags: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    val LastLogonInfo: LSA_LAST_INTER_LOGON_INFO get() = memberAt(144L)
    val LogonScript: LSA_UNICODE_STRING get() = memberAt(168L)
    val ProfilePath: LSA_UNICODE_STRING get() = memberAt(184L)
    val HomeDirectory: LSA_UNICODE_STRING get() = memberAt(200L)
    val HomeDirectoryDrive: LSA_UNICODE_STRING get() = memberAt(216L)
    var LogoffTime: Long
        get() = memberAt<LongVar>(232L).value
        set(value) {
            memberAt<LongVar>(232L).value = value
        }
    var KickOffTime: Long
        get() = memberAt<LongVar>(240L).value
        set(value) {
            memberAt<LongVar>(240L).value = value
        }
    var PasswordLastSet: Long
        get() = memberAt<LongVar>(248L).value
        set(value) {
            memberAt<LongVar>(248L).value = value
        }
    var PasswordCanChange: Long
        get() = memberAt<LongVar>(256L).value
        set(value) {
            memberAt<LongVar>(256L).value = value
        }
    var PasswordMustChange: Long
        get() = memberAt<LongVar>(264L).value
        set(value) {
            memberAt<LongVar>(264L).value = value
        }
}

typealias SECURITY_LOGON_TYPE = Int

const val UndefinedLogonType: Int = 0

const val Interactive: Int = 2

const val Network: Int = 3

const val Batch: Int = 4

const val Service: Int = 5

const val Proxy: Int = 6

const val Unlock: Int = 7

const val NetworkCleartext: Int = 8

const val NewCredentials: Int = 9

const val RemoteInteractive: Int = 10

const val CachedInteractive: Int = 11

const val CachedRemoteInteractive: Int = 12

const val CachedUnlock: Int = 13

class SECURITY_PACKAGE_OPTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Type: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var SignatureSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Signature: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias SECURITY_PACKAGE_OPTIONS_TYPE = UInt

const val SECPKG_OPTIONS_TYPE_UNKNOWN: UInt = 0x0u

const val SECPKG_OPTIONS_TYPE_LSA: UInt = 0x1u

const val SECPKG_OPTIONS_TYPE_SSPI: UInt = 0x2u

class SECURITY_STRING(rawPtr: NativePtr) : CStructVar(rawPtr) {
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

class SECURITY_USER_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val UserName: SECURITY_STRING get() = memberAt(0L)
    val LogonDomainName: SECURITY_STRING get() = memberAt(16L)
    val LogonServer: SECURITY_STRING get() = memberAt(32L)
    var pSid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class SEC_APPLICATION_PROTOCOLS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var ProtocolListsSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ProtocolLists: CPointer<SEC_APPLICATION_PROTOCOL_LIST> get() = arrayMemberAt(4L)
}

class SEC_APPLICATION_PROTOCOL_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var ProtoNegoExt: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ProtocolListSize: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    val ProtocolList: CPointer<UByteVar> get() = arrayMemberAt(6L)
}

typealias SEC_APPLICATION_PROTOCOL_NEGOTIATION_EXT = Int

const val SecApplicationProtocolNegotiationExt_None: Int = 0

const val SecApplicationProtocolNegotiationExt_NPN: Int = 1

const val SecApplicationProtocolNegotiationExt_ALPN: Int = 2

typealias SEC_APPLICATION_PROTOCOL_NEGOTIATION_STATUS = Int

const val SecApplicationProtocolNegotiationStatus_None: Int = 0

const val SecApplicationProtocolNegotiationStatus_Success: Int = 1

const val SecApplicationProtocolNegotiationStatus_SelectedClientOnly: Int = 2

class SEC_APP_SESSION_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var AppSessionStateSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val AppSessionState: CPointer<UByteVar> get() = arrayMemberAt(2L)
}

class SEC_CERTIFICATE_REQUEST_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    var cbCertificateRequestContext: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val rgCertificateRequestContext: CPointer<UByteVar> get() = arrayMemberAt(1L)
}

class SEC_CHANNEL_BINDINGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var dwInitiatorAddrType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbInitiatorLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwInitiatorOffset: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwAcceptorAddrType: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var cbAcceptorLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwAcceptorOffset: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var cbApplicationDataLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwApplicationDataOffset: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class SEC_CHANNEL_BINDINGS_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    var magicNumber: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbHeaderLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cbStructureLength: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwInitiatorAddrType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cbInitiatorLength: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwInitiatorOffset: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwAcceptorAddrType: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var cbAcceptorLength: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwAcceptorOffset: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var cbApplicationDataLength: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwApplicationDataOffset: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class SEC_CHANNEL_BINDINGS_RESULT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SEC_DTLS_MTU(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 2)

    var PathMTU: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
}

class SEC_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Flags: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class SEC_NEGOTIATION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var NameLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Reserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class SEC_PRESHAREDKEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var KeySize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val Key: CPointer<UByteVar> get() = arrayMemberAt(2L)
}

class SEC_PRESHAREDKEY_IDENTITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var KeyIdentitySize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val KeyIdentity: CPointer<UByteVar> get() = arrayMemberAt(2L)
}

class SEC_SESSION_TICKET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var SessionTicketSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val SessionTicket: CPointer<UByteVar> get() = arrayMemberAt(2L)
}

class SEC_SRTP_MASTER_KEY_IDENTIFIER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    var MasterKeyIdentifierSize: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val MasterKeyIdentifier: CPointer<UByteVar> get() = arrayMemberAt(1L)
}

class SEC_SRTP_PROTECTION_PROFILES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var ProfilesSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val ProfilesList: CPointer<UShortVar> get() = arrayMemberAt(2L)
}

class SEC_TOKEN_BINDING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var MajorVersion: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var MinorVersion: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var KeyParametersSize: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val KeyParameters: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class SEC_TRAFFIC_SECRETS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(400, 4)

    val SymmetricAlgId: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val ChainingMode: CPointer<UShortVar> get() = arrayMemberAt(128L)
    val HashAlgId: CPointer<UShortVar> get() = arrayMemberAt(256L)
    var KeySize: UShort
        get() = memberAt<UShortVar>(384L).value
        set(value) {
            memberAt<UShortVar>(384L).value = value
        }
    var IvSize: UShort
        get() = memberAt<UShortVar>(386L).value
        set(value) {
            memberAt<UShortVar>(386L).value = value
        }
    var MsgSequenceStart: UShort
        get() = memberAt<UShortVar>(388L).value
        set(value) {
            memberAt<UShortVar>(388L).value = value
        }
    var MsgSequenceEnd: UShort
        get() = memberAt<UShortVar>(390L).value
        set(value) {
            memberAt<UShortVar>(390L).value = value
        }
    var TrafficSecretType: Int
        get() = memberAt<IntVar>(392L).value
        set(value) {
            memberAt<IntVar>(392L).value = value
        }
    var TrafficSecretSize: UShort
        get() = memberAt<UShortVar>(396L).value
        set(value) {
            memberAt<UShortVar>(396L).value = value
        }
    val TrafficSecret: CPointer<UByteVar> get() = arrayMemberAt(398L)
}

typealias SEC_TRAFFIC_SECRET_TYPE = Int

const val SecTrafficSecret_None: Int = 0

const val SecTrafficSecret_Client: Int = 1

const val SecTrafficSecret_Server: Int = 2

class SEC_WINNT_AUTH_IDENTITY32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var User: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var UserLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Domain: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var DomainLength: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Password: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var PasswordLength: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class SEC_WINNT_AUTH_IDENTITY_EX2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbHeaderLength: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var cbStructureLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var UserOffset: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var UserLength: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var DomainOffset: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var DomainLength: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    var PackedCredentialsOffset: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var PackedCredentialsLength: UShort
        get() = memberAt<UShortVar>(32L).value
        set(value) {
            memberAt<UShortVar>(32L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var PackageListOffset: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var PackageListLength: UShort
        get() = memberAt<UShortVar>(44L).value
        set(value) {
            memberAt<UShortVar>(44L).value = value
        }
}

class SEC_WINNT_AUTH_IDENTITY_EX32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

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
    var User: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var UserLength: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Domain: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var DomainLength: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Password: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var PasswordLength: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var PackageList: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var PackageListLength: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class SEC_WINNT_AUTH_IDENTITY_EXA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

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
    var User: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var UserLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Domain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var DomainLength: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var Password: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var PasswordLength: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var PackageList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var PackageListLength: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
}

class SEC_WINNT_AUTH_IDENTITY_EXW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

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
    var User: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var UserLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Domain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var DomainLength: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var Password: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var PasswordLength: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var PackageList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var PackageListLength: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
}

class SEC_WINNT_AUTH_IDENTITY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val AuthIdExw: SEC_WINNT_AUTH_IDENTITY_EXW get() = memberAt(0L)
    val AuthIdExa: SEC_WINNT_AUTH_IDENTITY_EXA get() = memberAt(0L)
    val AuthId_a: windows.win32.system.rpc.SEC_WINNT_AUTH_IDENTITY_A get() = memberAt(0L)
    val AuthId_w: windows.win32.system.rpc.SEC_WINNT_AUTH_IDENTITY_W get() = memberAt(0L)
    val AuthIdEx2: SEC_WINNT_AUTH_IDENTITY_EX2 get() = memberAt(0L)
}

class SEND_GENERIC_TLS_EXTENSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var ExtensionType: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var HandshakeType: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var BufferSize: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    val Buffer: CPointer<UByteVar> get() = arrayMemberAt(10L)
}

class SE_ADT_ACCESS_REASON(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    var AccessMask: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val AccessReasons: CPointer<UIntVar> get() = arrayMemberAt(4L)
    var ObjectTypeIndex: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var AccessGranted: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var SecurityDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
}

class SE_ADT_CLAIMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Claims: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SE_ADT_OBJECT_TYPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val ObjectType: GUID get() = memberAt(0L)
    var Flags: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var Level: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var AccessMask: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class SE_ADT_PARAMETER_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1048, 8)

    var CategoryId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var AuditId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ParameterCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var FlatSubCategoryId: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var Type: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val Parameters: CPointer<SE_ADT_PARAMETER_ARRAY_ENTRY> get() = arrayMemberAt(24L)
}

class SE_ADT_PARAMETER_ARRAY_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Data: CPointer<ULongVar> get() = arrayMemberAt(8L)
    var Address: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class SE_ADT_PARAMETER_ARRAY_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1056, 8)

    var CategoryId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var AuditId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ParameterCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var FlatSubCategoryId: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
    var Type: UShort
        get() = memberAt<UShortVar>(22L).value
        set(value) {
            memberAt<UShortVar>(22L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val Parameters: CPointer<SE_ADT_PARAMETER_ARRAY_ENTRY> get() = arrayMemberAt(32L)
}

typealias SE_ADT_PARAMETER_TYPE = Int

const val SeAdtParmTypeNone: Int = 0

const val SeAdtParmTypeString: Int = 1

const val SeAdtParmTypeFileSpec: Int = 2

const val SeAdtParmTypeUlong: Int = 3

const val SeAdtParmTypeSid: Int = 4

const val SeAdtParmTypeLogonId: Int = 5

const val SeAdtParmTypeNoLogonId: Int = 6

const val SeAdtParmTypeAccessMask: Int = 7

const val SeAdtParmTypePrivs: Int = 8

const val SeAdtParmTypeObjectTypes: Int = 9

const val SeAdtParmTypeHexUlong: Int = 10

const val SeAdtParmTypePtr: Int = 11

const val SeAdtParmTypeTime: Int = 12

const val SeAdtParmTypeGuid: Int = 13

const val SeAdtParmTypeLuid: Int = 14

const val SeAdtParmTypeHexInt64: Int = 15

const val SeAdtParmTypeStringList: Int = 16

const val SeAdtParmTypeSidList: Int = 17

const val SeAdtParmTypeDuration: Int = 18

const val SeAdtParmTypeUserAccountControl: Int = 19

const val SeAdtParmTypeNoUac: Int = 20

const val SeAdtParmTypeMessage: Int = 21

const val SeAdtParmTypeDateTime: Int = 22

const val SeAdtParmTypeSockAddr: Int = 23

const val SeAdtParmTypeSD: Int = 24

const val SeAdtParmTypeLogonHours: Int = 25

const val SeAdtParmTypeLogonIdNoSid: Int = 26

const val SeAdtParmTypeUlongNoConv: Int = 27

const val SeAdtParmTypeSockAddrNoPort: Int = 28

const val SeAdtParmTypeAccessReason: Int = 29

const val SeAdtParmTypeStagingReason: Int = 30

const val SeAdtParmTypeResourceAttribute: Int = 31

const val SeAdtParmTypeClaims: Int = 32

const val SeAdtParmTypeLogonIdAsSid: Int = 33

const val SeAdtParmTypeMultiSzString: Int = 34

const val SeAdtParmTypeLogonIdEx: Int = 35

typealias SLDATATYPE = UInt

const val SL_DATA_NONE: UInt = 0x0u

const val SL_DATA_SZ: UInt = 0x1u

const val SL_DATA_DWORD: UInt = 0x4u

const val SL_DATA_BINARY: UInt = 0x3u

const val SL_DATA_MULTI_SZ: UInt = 0x7u

const val SL_DATA_SUM: UInt = 0x64u

typealias SLIDTYPE = Int

const val SL_ID_APPLICATION: Int = 0

const val SL_ID_PRODUCT_SKU: Int = 1

const val SL_ID_LICENSE_FILE: Int = 2

const val SL_ID_LICENSE: Int = 3

const val SL_ID_PKEY: Int = 4

const val SL_ID_ALL_LICENSES: Int = 5

const val SL_ID_ALL_LICENSE_FILES: Int = 6

const val SL_ID_STORE_TOKEN: Int = 7

const val SL_ID_LAST: Int = 8

typealias SLLICENSINGSTATUS = Int

const val SL_LICENSING_STATUS_UNLICENSED: Int = 0

const val SL_LICENSING_STATUS_LICENSED: Int = 1

const val SL_LICENSING_STATUS_IN_GRACE_PERIOD: Int = 2

const val SL_LICENSING_STATUS_NOTIFICATION: Int = 3

const val SL_LICENSING_STATUS_LAST: Int = 4

typealias SLREFERRALTYPE = Int

const val SL_REFERRALTYPE_SKUID: Int = 0

const val SL_REFERRALTYPE_APPID: Int = 1

const val SL_REFERRALTYPE_OVERRIDE_SKUID: Int = 2

const val SL_REFERRALTYPE_OVERRIDE_APPID: Int = 3

const val SL_REFERRALTYPE_BEST_MATCH: Int = 4

class SL_ACTIVATION_INFO_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var type: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

typealias SL_ACTIVATION_TYPE = Int

const val SL_ACTIVATION_TYPE_DEFAULT: Int = 0

const val SL_ACTIVATION_TYPE_ACTIVE_DIRECTORY: Int = 1

class SL_AD_ACTIVATION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val header: SL_ACTIVATION_INFO_HEADER get() = memberAt(0L)
    var pwszProductKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwszActivationObjectName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias SL_GENUINE_STATE = Int

const val SL_GEN_STATE_IS_GENUINE: Int = 0

const val SL_GEN_STATE_INVALID_LICENSE: Int = 1

const val SL_GEN_STATE_TAMPERED: Int = 2

const val SL_GEN_STATE_OFFLINE: Int = 3

const val SL_GEN_STATE_LAST: Int = 4

class SL_LICENSING_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val SkuId: GUID get() = memberAt(0L)
    var eStatus: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var dwGraceTime: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwTotalGraceDays: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var hrReason: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var qwValidityExpiration: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
}

class SL_NONGENUINE_UI_OPTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pComponentId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hResultUI: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class SL_SYSTEM_POLICY_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val Reserved1: CPointer<COpaquePointerVar> get() = arrayMemberAt(0L)
    val Reserved2: CPointer<UIntVar> get() = arrayMemberAt(16L)
}

class SR_SECURITY_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SecurityDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SSL_CREDENTIAL_CERTIFICATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbPrivateKey: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pPrivateKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbCertificate: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pCertificate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pszPassword: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class SUBSCRIBE_GENERIC_TLS_EXTENSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SubscriptionsCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Subscriptions: CPointer<TLS_EXTENSION_SUBSCRIPTION> get() = arrayMemberAt(8L)
}

typealias SchGetExtensionsOptions = Int

const val SCH_EXTENSIONS_OPTIONS_NONE: Int = 0

const val SCH_NO_RECORD_HEADER: Int = 1

class SecBuffer(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbBuffer: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var BufferType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pvBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SecBufferDesc(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ulVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cBuffers: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pBuffers: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias SecDelegationType = Int

const val SecFull: Int = 0

const val SecService: Int = 1

const val SecTree: Int = 2

const val SecDirectory: Int = 3

const val SecObject: Int = 4

class SecPkgContext_AccessToken(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var AccessToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class SecPkgContext_ApplicationProtocol(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(264, 4)

    var ProtoNegoStatus: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ProtoNegoExt: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ProtocolIdSize: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    val ProtocolId: CPointer<UByteVar> get() = arrayMemberAt(9L)
}

class SecPkgContext_AuthorityA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var sAuthorityName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class SecPkgContext_AuthorityW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var sAuthorityName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class SecPkgContext_AuthzID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var AuthzIDLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var AuthzID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SecPkgContext_Bindings(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var BindingsLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Bindings: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SecPkgContext_CertInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbSubjectName: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pwszSubjectName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbIssuerName: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pwszIssuerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwKeySize: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class SecPkgContext_CertificateValidationResult(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwChainErrorStatus: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hrVerifyChainStatus: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class SecPkgContext_Certificates(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cCertificates: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbCertificateChain: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pbCertificateChain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SecPkgContext_CipherInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(680, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwProtocol: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwCipherSuite: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwBaseCipherSuite: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val szCipherSuite: CPointer<UShortVar> get() = arrayMemberAt(16L)
    val szCipher: CPointer<UShortVar> get() = arrayMemberAt(144L)
    var dwCipherLen: UInt
        get() = memberAt<UIntVar>(272L).value
        set(value) {
            memberAt<UIntVar>(272L).value = value
        }
    var dwCipherBlockLen: UInt
        get() = memberAt<UIntVar>(276L).value
        set(value) {
            memberAt<UIntVar>(276L).value = value
        }
    val szHash: CPointer<UShortVar> get() = arrayMemberAt(280L)
    var dwHashLen: UInt
        get() = memberAt<UIntVar>(408L).value
        set(value) {
            memberAt<UIntVar>(408L).value = value
        }
    val szExchange: CPointer<UShortVar> get() = arrayMemberAt(412L)
    var dwMinExchangeLen: UInt
        get() = memberAt<UIntVar>(540L).value
        set(value) {
            memberAt<UIntVar>(540L).value = value
        }
    var dwMaxExchangeLen: UInt
        get() = memberAt<UIntVar>(544L).value
        set(value) {
            memberAt<UIntVar>(544L).value = value
        }
    val szCertificate: CPointer<UShortVar> get() = arrayMemberAt(548L)
    var dwKeyType: UInt
        get() = memberAt<UIntVar>(676L).value
        set(value) {
            memberAt<UIntVar>(676L).value = value
        }
}

class SecPkgContext_ClientCertPolicyResult(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var dwPolicyResult: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val guidPolicyId: GUID get() = memberAt(4L)
}

class SecPkgContext_ClientSpecifiedTarget(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var sTargetName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class SecPkgContext_ConnectionInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var dwProtocol: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var aiCipher: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwCipherStrength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var aiHash: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwHashStrength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var aiExch: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwExchStrength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class SecPkgContext_ConnectionInfoEx(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(404, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwProtocol: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szCipher: CPointer<UShortVar> get() = arrayMemberAt(8L)
    var dwCipherStrength: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    val szHash: CPointer<UShortVar> get() = arrayMemberAt(140L)
    var dwHashStrength: UInt
        get() = memberAt<UIntVar>(268L).value
        set(value) {
            memberAt<UIntVar>(268L).value = value
        }
    val szExchange: CPointer<UShortVar> get() = arrayMemberAt(272L)
    var dwExchStrength: UInt
        get() = memberAt<UIntVar>(400L).value
        set(value) {
            memberAt<UIntVar>(400L).value = value
        }
}

class SecPkgContext_CredInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var CredClass: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var IsPromptingNeeded: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class SecPkgContext_CredentialNameA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var CredentialType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var sCredentialName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SecPkgContext_CredentialNameW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var CredentialType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var sCredentialName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SecPkgContext_DceInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var AuthzSvc: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pPac: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SecPkgContext_EapKeyBlock(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(192, 1)

    val rgbKeys: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val rgbIVs: CPointer<UByteVar> get() = arrayMemberAt(128L)
}

class SecPkgContext_EapPrfInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbPrfData: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pbPrfData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SecPkgContext_EarlyStart(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var dwEarlyStartFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SecPkgContext_Flags(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SecPkgContext_IssuerListInfoEx(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var aIssuers: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var cIssuers: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class SecPkgContext_KeyInfoA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var sSignatureAlgorithmName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var sEncryptAlgorithmName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var KeySize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var SignatureAlgorithm: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var EncryptAlgorithm: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class SecPkgContext_KeyInfoW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var sSignatureAlgorithmName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var sEncryptAlgorithmName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var KeySize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var SignatureAlgorithm: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var EncryptAlgorithm: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class SecPkgContext_KeyingMaterial(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbKeyingMaterial: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbKeyingMaterial: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SecPkgContext_KeyingMaterialInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbLabel: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var pszLabel: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbContextValue: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var pbContextValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cbKeyingMaterial: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class SecPkgContext_KeyingMaterial_Inproc(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cbLabel: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var pszLabel: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbContextValue: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var pbContextValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cbKeyingMaterial: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pbKeyingMaterial: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class SecPkgContext_LastClientTokenStatus(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var LastClientTokenStatus: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class SecPkgContext_Lifespan(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var tsStart: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var tsExpiry: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
}

class SecPkgContext_LocalCredentialInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbCertificateChain: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbCertificateChain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cCertificates: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var fFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwBits: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class SecPkgContext_LogoffTime(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var tsLogoffTime: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
}

class SecPkgContext_MappedCredAttr(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwAttribute: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pvBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SecPkgContext_NamesA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var sUserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class SecPkgContext_NamesW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var sUserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class SecPkgContext_NativeNamesA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var sClientName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var sServerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SecPkgContext_NativeNamesW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var sClientName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var sServerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SecPkgContext_NegoKeys(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var KeyType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var KeyLength: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var KeyValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var VerifyKeyType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var VerifyKeyLength: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
    var VerifyKeyValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class SecPkgContext_NegoPackageInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var PackageMask: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SecPkgContext_NegoStatus(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var LastStatus: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SecPkgContext_NegotiatedTlsExtensions(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ExtensionsCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Extensions: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SecPkgContext_NegotiationInfoA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var PackageInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var NegotiationState: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class SecPkgContext_NegotiationInfoW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var PackageInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var NegotiationState: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class SecPkgContext_PackageInfoA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var PackageInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class SecPkgContext_PackageInfoW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var PackageInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class SecPkgContext_PasswordExpiry(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var tsPasswordExpires: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
}

class SecPkgContext_ProtoInfoA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var sProtocolName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var majorVersion: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var minorVersion: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class SecPkgContext_ProtoInfoW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var sProtocolName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var majorVersion: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var minorVersion: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class SecPkgContext_RemoteCredentialInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbCertificateChain: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbCertificateChain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cCertificates: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var fFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwBits: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class SecPkgContext_SaslContext(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var SaslContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class SecPkgContext_SessionAppData(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbAppData: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pbAppData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SecPkgContext_SessionInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbSessionId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val rgbSessionId: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class SecPkgContext_SessionKey(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var SessionKeyLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SessionKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SecPkgContext_Sizes(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var cbMaxToken: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbMaxSignature: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbBlockSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cbSecurityTrailer: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class SecPkgContext_SrtpParameters(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ProtectionProfile: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var MasterKeyIdentifierSize: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var MasterKeyIdentifier: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SecPkgContext_StreamSizes(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var cbHeader: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbTrailer: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbMaximumMessage: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cBuffers: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var cbBlockSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class SecPkgContext_SubjectAttributes(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var AttributeInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class SecPkgContext_SupportedSignatures(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cSignatureAndHashAlgorithms: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var pSignatureAndHashAlgorithms: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SecPkgContext_Target(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var TargetLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Target: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SecPkgContext_TargetInformation(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var MarshalledTargetInfoLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MarshalledTargetInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SecPkgContext_TokenBinding(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var MajorVersion: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var MinorVersion: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var KeyParametersSize: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var KeyParameters: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SecPkgContext_UiInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var hParentWindow: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class SecPkgContext_UserFlags(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var UserFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SecPkgCred_CipherStrengths(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwMinimumCipherStrength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMaximumCipherStrength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class SecPkgCred_ClientCertPolicy(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val guidPolicyId: GUID get() = memberAt(4L)
    var dwCertFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwUrlRetrievalTimeout: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var fCheckRevocationFreshnessTime: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var dwRevocationFreshnessTime: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var fOmitUsageCheck: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var pwszSslCtlStoreName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pwszSslCtlIdentifier: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class SecPkgCred_SessionTicketKey(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 4)

    var TicketInfoVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val KeyId: CPointer<UByteVar> get() = arrayMemberAt(4L)
    val KeyingMaterial: CPointer<UByteVar> get() = arrayMemberAt(20L)
    var KeyingMaterialSize: UByte
        get() = memberAt<UByteVar>(84L).value
        set(value) {
            memberAt<UByteVar>(84L).value = value
        }
}

class SecPkgCred_SessionTicketKeys(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cSessionTicketKeys: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pSessionTicketKeys: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SecPkgCred_SupportedAlgs(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cSupportedAlgs: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var palgSupportedAlgs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SecPkgCred_SupportedProtocols(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var grbitProtocol: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SecPkgCredentials_Cert(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var EncodedCertSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var EncodedCert: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SecPkgCredentials_KdcNetworkSettingsW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ProxyServerOffset: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var ProxyServerLength: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var ClientTlsCredOffset: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var ClientTlsCredLength: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var DcDiscoveryFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class SecPkgCredentials_KdcProxySettingsW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ProxyServerOffset: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var ProxyServerLength: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var ClientTlsCredOffset: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var ClientTlsCredLength: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
}

class SecPkgCredentials_NamesA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var sUserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class SecPkgCredentials_NamesW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var sUserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class SecPkgCredentials_SSIProviderA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var sProviderName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ProviderInfoLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ProviderInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class SecPkgCredentials_SSIProviderW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var sProviderName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ProviderInfoLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ProviderInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class SecPkgInfoA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var fCapabilities: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wVersion: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var wRPCID: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var cbMaxToken: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class SecPkgInfoW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var fCapabilities: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wVersion: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var wRPCID: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var cbMaxToken: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class SecurityFunctionTableA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(256, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var EnumerateSecurityPackagesA: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var QueryCredentialsAttributesA: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var AcquireCredentialsHandleA: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var FreeCredentialsHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Reserved2: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var InitializeSecurityContextA: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var AcceptSecurityContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var CompleteAuthToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var DeleteSecurityContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var ApplyControlToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var QueryContextAttributesA: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var ImpersonateSecurityContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var RevertSecurityContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var MakeSignature: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var VerifySignature: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var FreeContextBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var QuerySecurityPackageInfoA: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var Reserved3: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var Reserved4: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var ExportSecurityContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
    var ImportSecurityContextA: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
    var AddCredentialsA: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(176L).value
        set(value) {
            memberAt<COpaquePointerVar>(176L).value = value
        }
    var Reserved8: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(184L).value
        set(value) {
            memberAt<COpaquePointerVar>(184L).value = value
        }
    var QuerySecurityContextToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(192L).value
        set(value) {
            memberAt<COpaquePointerVar>(192L).value = value
        }
    var EncryptMessage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(200L).value
        set(value) {
            memberAt<COpaquePointerVar>(200L).value = value
        }
    var DecryptMessage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(208L).value
        set(value) {
            memberAt<COpaquePointerVar>(208L).value = value
        }
    var SetContextAttributesA: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(216L).value
        set(value) {
            memberAt<COpaquePointerVar>(216L).value = value
        }
    var SetCredentialsAttributesA: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(224L).value
        set(value) {
            memberAt<COpaquePointerVar>(224L).value = value
        }
    var ChangeAccountPasswordA: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(232L).value
        set(value) {
            memberAt<COpaquePointerVar>(232L).value = value
        }
    var QueryContextAttributesExA: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(240L).value
        set(value) {
            memberAt<COpaquePointerVar>(240L).value = value
        }
    var QueryCredentialsAttributesExA: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(248L).value
        set(value) {
            memberAt<COpaquePointerVar>(248L).value = value
        }
}

class SecurityFunctionTableW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(256, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var EnumerateSecurityPackagesW: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var QueryCredentialsAttributesW: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var AcquireCredentialsHandleW: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var FreeCredentialsHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Reserved2: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var InitializeSecurityContextW: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var AcceptSecurityContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var CompleteAuthToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var DeleteSecurityContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var ApplyControlToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var QueryContextAttributesW: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var ImpersonateSecurityContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var RevertSecurityContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var MakeSignature: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var VerifySignature: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var FreeContextBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var QuerySecurityPackageInfoW: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var Reserved3: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var Reserved4: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var ExportSecurityContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
    var ImportSecurityContextW: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
    var AddCredentialsW: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(176L).value
        set(value) {
            memberAt<COpaquePointerVar>(176L).value = value
        }
    var Reserved8: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(184L).value
        set(value) {
            memberAt<COpaquePointerVar>(184L).value = value
        }
    var QuerySecurityContextToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(192L).value
        set(value) {
            memberAt<COpaquePointerVar>(192L).value = value
        }
    var EncryptMessage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(200L).value
        set(value) {
            memberAt<COpaquePointerVar>(200L).value = value
        }
    var DecryptMessage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(208L).value
        set(value) {
            memberAt<COpaquePointerVar>(208L).value = value
        }
    var SetContextAttributesW: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(216L).value
        set(value) {
            memberAt<COpaquePointerVar>(216L).value = value
        }
    var SetCredentialsAttributesW: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(224L).value
        set(value) {
            memberAt<COpaquePointerVar>(224L).value = value
        }
    var ChangeAccountPasswordW: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(232L).value
        set(value) {
            memberAt<COpaquePointerVar>(232L).value = value
        }
    var QueryContextAttributesExW: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(240L).value
        set(value) {
            memberAt<COpaquePointerVar>(240L).value = value
        }
    var QueryCredentialsAttributesExW: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(248L).value
        set(value) {
            memberAt<COpaquePointerVar>(248L).value = value
        }
}

class TLS_EXTENSION_SUBSCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var ExtensionType: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var HandshakeType: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

class TLS_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cAlpnIds: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgstrAlpnIds: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var grbitDisabledProtocols: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cDisabledCrypto: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var pDisabledCrypto: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

typealias TOKENBINDING_EXTENSION_FORMAT = Int

const val TOKENBINDING_EXTENSION_FORMAT_UNDEFINED: Int = 0

class TOKENBINDING_IDENTIFIER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var keyType: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

typealias TOKENBINDING_KEY_PARAMETERS_TYPE = Int

const val TOKENBINDING_KEY_PARAMETERS_TYPE_RSA2048_PKCS: Int = 0

const val TOKENBINDING_KEY_PARAMETERS_TYPE_RSA2048_PSS: Int = 1

const val TOKENBINDING_KEY_PARAMETERS_TYPE_ECDSAP256: Int = 2

const val TOKENBINDING_KEY_PARAMETERS_TYPE_ANYEXISTING: Int = 255

class TOKENBINDING_KEY_TYPES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var keyCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var keyType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class TOKENBINDING_RESULT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var bindingType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var identifierSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var identifierData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var extensionFormat: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var extensionSize: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var extensionData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class TOKENBINDING_RESULT_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var resultCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var resultData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias TOKENBINDING_TYPE = Int

const val TOKENBINDING_TYPE_PROVIDED: Int = 0

const val TOKENBINDING_TYPE_REFERRED: Int = 1

class TRUSTED_CONTROLLERS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Entries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Names: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class TRUSTED_DOMAIN_AUTH_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var IncomingAuthInfos: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var IncomingAuthenticationInformation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var IncomingPreviousAuthenticationInformation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var OutgoingAuthInfos: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var OutgoingAuthenticationInformation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var OutgoingPreviousAuthenticationInformation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class TRUSTED_DOMAIN_FULL_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    val Information: TRUSTED_DOMAIN_INFORMATION_EX get() = memberAt(0L)
    val PosixOffset: TRUSTED_POSIX_OFFSET_INFO get() = memberAt(56L)
    val AuthInformation: TRUSTED_DOMAIN_AUTH_INFORMATION get() = memberAt(64L)
}

class TRUSTED_DOMAIN_FULL_INFORMATION2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    val Information: TRUSTED_DOMAIN_INFORMATION_EX2 get() = memberAt(0L)
    val PosixOffset: TRUSTED_POSIX_OFFSET_INFO get() = memberAt(64L)
    val AuthInformation: TRUSTED_DOMAIN_AUTH_INFORMATION get() = memberAt(72L)
}

class TRUSTED_DOMAIN_INFORMATION_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val Name: LSA_UNICODE_STRING get() = memberAt(0L)
    val FlatName: LSA_UNICODE_STRING get() = memberAt(16L)
    var Sid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var TrustDirection: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var TrustType: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var TrustAttributes: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

class TRUSTED_DOMAIN_INFORMATION_EX2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val Name: LSA_UNICODE_STRING get() = memberAt(0L)
    val FlatName: LSA_UNICODE_STRING get() = memberAt(16L)
    var Sid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var TrustDirection: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var TrustType: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var TrustAttributes: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var ForestTrustLength: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var ForestTrustInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class TRUSTED_DOMAIN_NAME_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val Name: LSA_UNICODE_STRING get() = memberAt(0L)
}

class TRUSTED_DOMAIN_SUPPORTED_ENCRYPTION_TYPES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var SupportedEncryptionTypes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

typealias TRUSTED_DOMAIN_TRUST_ATTRIBUTES = UInt

const val TRUST_ATTRIBUTE_NON_TRANSITIVE: UInt = 0x1u

const val TRUST_ATTRIBUTE_UPLEVEL_ONLY: UInt = 0x2u

const val TRUST_ATTRIBUTE_FILTER_SIDS: UInt = 0x4u

const val TRUST_ATTRIBUTE_FOREST_TRANSITIVE: UInt = 0x8u

const val TRUST_ATTRIBUTE_CROSS_ORGANIZATION: UInt = 0x10u

const val TRUST_ATTRIBUTE_TREAT_AS_EXTERNAL: UInt = 0x40u

const val TRUST_ATTRIBUTE_WITHIN_FOREST: UInt = 0x20u

typealias TRUSTED_DOMAIN_TRUST_DIRECTION = UInt

const val TRUST_DIRECTION_DISABLED: UInt = 0x0u

const val TRUST_DIRECTION_INBOUND: UInt = 0x1u

const val TRUST_DIRECTION_OUTBOUND: UInt = 0x2u

const val TRUST_DIRECTION_BIDIRECTIONAL: UInt = 0x3u

typealias TRUSTED_DOMAIN_TRUST_TYPE = UInt

const val TRUST_TYPE_DOWNLEVEL: UInt = 0x1u

const val TRUST_TYPE_UPLEVEL: UInt = 0x2u

const val TRUST_TYPE_MIT: UInt = 0x3u

const val TRUST_TYPE_DCE: UInt = 0x4u

typealias TRUSTED_INFORMATION_CLASS = Int

const val TrustedDomainNameInformation: Int = 1

const val TrustedControllersInformation: Int = 2

const val TrustedPosixOffsetInformation: Int = 3

const val TrustedPasswordInformation: Int = 4

const val TrustedDomainInformationBasic: Int = 5

const val TrustedDomainInformationEx: Int = 6

const val TrustedDomainAuthInformation: Int = 7

const val TrustedDomainFullInformation: Int = 8

const val TrustedDomainAuthInformationInternal: Int = 9

const val TrustedDomainFullInformationInternal: Int = 10

const val TrustedDomainInformationEx2Internal: Int = 11

const val TrustedDomainFullInformation2Internal: Int = 12

const val TrustedDomainSupportedEncryptionTypes: Int = 13

const val TrustedDomainAuthInformationInternalAes: Int = 14

const val TrustedDomainFullInformationInternalAes: Int = 15

class TRUSTED_PASSWORD_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val Password: LSA_UNICODE_STRING get() = memberAt(0L)
    val OldPassword: LSA_UNICODE_STRING get() = memberAt(16L)
}

class TRUSTED_POSIX_OFFSET_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var Offset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class USER_ALL_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(316, 4)

    var LastLogon: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var LastLogoff: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var PasswordLastSet: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var AccountExpires: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var PasswordCanChange: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var PasswordMustChange: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    val UserName: LSA_UNICODE_STRING get() = memberAt(48L)
    val FullName: LSA_UNICODE_STRING get() = memberAt(64L)
    val HomeDirectory: LSA_UNICODE_STRING get() = memberAt(80L)
    val HomeDirectoryDrive: LSA_UNICODE_STRING get() = memberAt(96L)
    val ScriptPath: LSA_UNICODE_STRING get() = memberAt(112L)
    val ProfilePath: LSA_UNICODE_STRING get() = memberAt(128L)
    val AdminComment: LSA_UNICODE_STRING get() = memberAt(144L)
    val WorkStations: LSA_UNICODE_STRING get() = memberAt(160L)
    val UserComment: LSA_UNICODE_STRING get() = memberAt(176L)
    val Parameters: LSA_UNICODE_STRING get() = memberAt(192L)
    val LmPassword: LSA_UNICODE_STRING get() = memberAt(208L)
    val NtPassword: LSA_UNICODE_STRING get() = memberAt(224L)
    val PrivateData: LSA_UNICODE_STRING get() = memberAt(240L)
    val SecurityDescriptor: SR_SECURITY_DESCRIPTOR get() = memberAt(256L)
    var UserId: UInt
        get() = memberAt<UIntVar>(272L).value
        set(value) {
            memberAt<UIntVar>(272L).value = value
        }
    var PrimaryGroupId: UInt
        get() = memberAt<UIntVar>(276L).value
        set(value) {
            memberAt<UIntVar>(276L).value = value
        }
    var UserAccountControl: UInt
        get() = memberAt<UIntVar>(280L).value
        set(value) {
            memberAt<UIntVar>(280L).value = value
        }
    var WhichFields: UInt
        get() = memberAt<UIntVar>(284L).value
        set(value) {
            memberAt<UIntVar>(284L).value = value
        }
    val LogonHours: LOGON_HOURS get() = memberAt(288L)
    var BadPasswordCount: UShort
        get() = memberAt<UShortVar>(304L).value
        set(value) {
            memberAt<UShortVar>(304L).value = value
        }
    var LogonCount: UShort
        get() = memberAt<UShortVar>(306L).value
        set(value) {
            memberAt<UShortVar>(306L).value = value
        }
    var CountryCode: UShort
        get() = memberAt<UShortVar>(308L).value
        set(value) {
            memberAt<UShortVar>(308L).value = value
        }
    var CodePage: UShort
        get() = memberAt<UShortVar>(310L).value
        set(value) {
            memberAt<UShortVar>(310L).value = value
        }
    var LmPasswordPresent: UByte
        get() = memberAt<UByteVar>(312L).value
        set(value) {
            memberAt<UByteVar>(312L).value = value
        }
    var NtPasswordPresent: UByte
        get() = memberAt<UByteVar>(313L).value
        set(value) {
            memberAt<UByteVar>(313L).value = value
        }
    var PasswordExpired: UByte
        get() = memberAt<UByteVar>(314L).value
        set(value) {
            memberAt<UByteVar>(314L).value = value
        }
    var PrivateDataSensitive: UByte
        get() = memberAt<UByteVar>(315L).value
        set(value) {
            memberAt<UByteVar>(315L).value = value
        }
}

class USER_SESSION_KEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    val data: CPointer<windows.win32.system.passwordmanagement.CYPHER_BLOCK> get() = arrayMemberAt(0L)
}

class X509Certificate(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val SerialNumber: CPointer<UIntVar> get() = arrayMemberAt(4L)
    var SignatureAlgorithm: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val ValidFrom: platform.windows.FILETIME get() = memberAt(24L)
    val ValidUntil: platform.windows.FILETIME get() = memberAt(32L)
    var pszIssuer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pszSubject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pPublicKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

typealias _HMAPPER = Long

typealias eTlsAlgorithmUsage = Int

const val TlsParametersCngAlgUsageKeyExchange: Int = 0

const val TlsParametersCngAlgUsageSignature: Int = 1

const val TlsParametersCngAlgUsageCipher: Int = 2

const val TlsParametersCngAlgUsageDigest: Int = 3

const val TlsParametersCngAlgUsageCertSig: Int = 4

typealias eTlsHashAlgorithm = Int

const val TlsHashAlgorithm_None: Int = 0

const val TlsHashAlgorithm_Md5: Int = 1

const val TlsHashAlgorithm_Sha1: Int = 2

const val TlsHashAlgorithm_Sha224: Int = 3

const val TlsHashAlgorithm_Sha256: Int = 4

const val TlsHashAlgorithm_Sha384: Int = 5

const val TlsHashAlgorithm_Sha512: Int = 6

typealias eTlsSignatureAlgorithm = Int

const val TlsSignatureAlgorithm_Anonymous: Int = 0

const val TlsSignatureAlgorithm_Rsa: Int = 1

const val TlsSignatureAlgorithm_Dsa: Int = 2

const val TlsSignatureAlgorithm_Ecdsa: Int = 3

