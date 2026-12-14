@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.security.extensibleauthenticationprotocol

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(32)

const val FACILITY_EAP_MESSAGE: UInt = 0x842u

const val EAP_GROUP_MASK: Int = 65280

const val EAP_E_EAPHOST_FIRST: Int = -2143158272

const val EAP_E_EAPHOST_LAST: Int = -2143158017

const val EAP_I_EAPHOST_FIRST: Int = -2143158272

const val EAP_I_EAPHOST_LAST: Int = -2143158017

const val EAP_E_CERT_STORE_INACCESSIBLE: UInt = 0x80420010u

const val EAP_E_EAPHOST_METHOD_NOT_INSTALLED: UInt = 0x80420011u

const val EAP_E_EAPHOST_THIRDPARTY_METHOD_HOST_RESET: UInt = 0x80420012u

const val EAP_E_EAPHOST_EAPQEC_INACCESSIBLE: UInt = 0x80420013u

const val EAP_E_EAPHOST_IDENTITY_UNKNOWN: UInt = 0x80420014u

const val EAP_E_AUTHENTICATION_FAILED: UInt = 0x80420015u

const val EAP_I_EAPHOST_EAP_NEGOTIATION_FAILED: UInt = 0x40420016u

const val EAP_E_EAPHOST_METHOD_INVALID_PACKET: UInt = 0x80420017u

const val EAP_E_EAPHOST_REMOTE_INVALID_PACKET: UInt = 0x80420018u

const val EAP_E_EAPHOST_XML_MALFORMED: UInt = 0x80420019u

const val EAP_E_METHOD_CONFIG_DOES_NOT_SUPPORT_SSO: UInt = 0x8042001au

const val EAP_E_EAPHOST_METHOD_OPERATION_NOT_SUPPORTED: UInt = 0x80420020u

const val EAP_E_USER_FIRST: Int = -2143158016

const val EAP_E_USER_LAST: Int = -2143157761

const val EAP_I_USER_FIRST: Int = 1078067456

const val EAP_I_USER_LAST: Int = 1078067711

const val EAP_E_USER_CERT_NOT_FOUND: UInt = 0x80420100u

const val EAP_E_USER_CERT_INVALID: UInt = 0x80420101u

const val EAP_E_USER_CERT_EXPIRED: UInt = 0x80420102u

const val EAP_E_USER_CERT_REVOKED: UInt = 0x80420103u

const val EAP_E_USER_CERT_OTHER_ERROR: UInt = 0x80420104u

const val EAP_E_USER_CERT_REJECTED: UInt = 0x80420105u

const val EAP_I_USER_ACCOUNT_OTHER_ERROR: UInt = 0x40420110u

const val EAP_E_USER_CREDENTIALS_REJECTED: UInt = 0x80420111u

const val EAP_E_USER_NAME_PASSWORD_REJECTED: UInt = 0x80420112u

const val EAP_E_NO_SMART_CARD_READER: UInt = 0x80420113u

const val EAP_E_SERVER_FIRST: Int = -2143157760

const val EAP_E_SERVER_LAST: Int = -2143157505

const val EAP_E_SERVER_CERT_NOT_FOUND: UInt = 0x80420200u

const val EAP_E_SERVER_CERT_INVALID: UInt = 0x80420201u

const val EAP_E_SERVER_CERT_EXPIRED: UInt = 0x80420202u

const val EAP_E_SERVER_CERT_REVOKED: UInt = 0x80420203u

const val EAP_E_SERVER_CERT_OTHER_ERROR: UInt = 0x80420204u

const val EAP_E_USER_ROOT_CERT_FIRST: Int = -2143157504

const val EAP_E_USER_ROOT_CERT_LAST: Int = -2143157249

const val EAP_E_USER_ROOT_CERT_NOT_FOUND: UInt = 0x80420300u

const val EAP_E_USER_ROOT_CERT_INVALID: UInt = 0x80420301u

const val EAP_E_USER_ROOT_CERT_EXPIRED: UInt = 0x80420302u

const val EAP_E_SERVER_ROOT_CERT_FIRST: Int = -2143157248

const val EAP_E_SERVER_ROOT_CERT_LAST: Int = -2143156993

const val EAP_E_SERVER_ROOT_CERT_NOT_FOUND: UInt = 0x80420400u

const val EAP_E_SERVER_ROOT_CERT_INVALID: UInt = 0x80420401u

const val EAP_E_SERVER_ROOT_CERT_NAME_REQUIRED: UInt = 0x80420406u

const val EAP_E_SIM_NOT_VALID: UInt = 0x80420500u

const val EAP_METHOD_INVALID_PACKET: UInt = 0x80420017u

const val EAP_INVALID_PACKET: UInt = 0x80420018u

const val EAP_PEER_FLAG_GUEST_ACCESS: UInt = 0x40u

const val eapPropCipherSuiteNegotiation: UInt = 0x1u

const val eapPropMutualAuth: UInt = 0x2u

const val eapPropIntegrity: UInt = 0x4u

const val eapPropReplayProtection: UInt = 0x8u

const val eapPropConfidentiality: UInt = 0x10u

const val eapPropKeyDerivation: UInt = 0x20u

const val eapPropKeyStrength64: UInt = 0x40u

const val eapPropKeyStrength128: UInt = 0x80u

const val eapPropKeyStrength256: UInt = 0x100u

const val eapPropKeyStrength512: UInt = 0x200u

const val eapPropKeyStrength1024: UInt = 0x400u

const val eapPropDictionaryAttackResistance: UInt = 0x800u

const val eapPropFastReconnect: UInt = 0x1000u

const val eapPropCryptoBinding: UInt = 0x2000u

const val eapPropSessionIndependence: UInt = 0x4000u

const val eapPropFragmentation: UInt = 0x8000u

const val eapPropChannelBinding: UInt = 0x10000u

const val eapPropNap: UInt = 0x20000u

const val eapPropStandalone: UInt = 0x40000u

const val eapPropMppeEncryption: UInt = 0x80000u

const val eapPropTunnelMethod: UInt = 0x100000u

const val eapPropSupportsConfig: UInt = 0x200000u

const val eapPropCertifiedMethod: UInt = 0x400000u

const val eapPropHiddenMethod: UInt = 0x800000u

const val eapPropMachineAuth: UInt = 0x1000000u

const val eapPropUserAuth: UInt = 0x2000000u

const val eapPropIdentityPrivacy: UInt = 0x4000000u

const val eapPropMethodChaining: UInt = 0x8000000u

const val eapPropSharedStateEquivalence: UInt = 0x10000000u

const val eapPropReserved: UInt = 0x80000000u

const val EAP_VALUENAME_PROPERTIES: String = "Properties"

const val EAP_FLAG_Reserved1: UInt = 0x1u

const val EAP_FLAG_NON_INTERACTIVE: UInt = 0x2u

const val EAP_FLAG_LOGON: UInt = 0x4u

const val EAP_FLAG_PREVIEW: UInt = 0x8u

const val EAP_FLAG_Reserved2: UInt = 0x10u

const val EAP_FLAG_MACHINE_AUTH: UInt = 0x20u

const val EAP_FLAG_GUEST_ACCESS: UInt = 0x40u

const val EAP_FLAG_Reserved3: UInt = 0x80u

const val EAP_FLAG_Reserved4: UInt = 0x100u

const val EAP_FLAG_RESUME_FROM_HIBERNATE: UInt = 0x200u

const val EAP_FLAG_Reserved5: UInt = 0x400u

const val EAP_FLAG_Reserved6: UInt = 0x800u

const val EAP_FLAG_FULL_AUTH: UInt = 0x1000u

const val EAP_FLAG_PREFER_ALT_CREDENTIALS: UInt = 0x2000u

const val EAP_FLAG_Reserved7: UInt = 0x4000u

const val EAP_PEER_FLAG_HEALTH_STATE_CHANGE: UInt = 0x8000u

const val EAP_FLAG_SUPRESS_UI: UInt = 0x10000u

const val EAP_FLAG_PRE_LOGON: UInt = 0x20000u

const val EAP_FLAG_USER_AUTH: UInt = 0x40000u

const val EAP_FLAG_CONFG_READONLY: UInt = 0x80000u

const val EAP_FLAG_Reserved8: UInt = 0x100000u

const val EAP_FLAG_Reserved9: UInt = 0x400000u

const val EAP_FLAG_VPN: UInt = 0x800000u

const val EAP_FLAG_ONLY_EAP_TLS: UInt = 0x1000000u

const val EAP_FLAG_SERVER_VALIDATION_REQUIRED: UInt = 0x2000000u

const val EAP_FLAG_DISABLE_SESSION_RESUMPTION: UInt = 0x4000000u

const val EAP_CONFIG_INPUT_FIELD_PROPS_DEFAULT: UInt = 0x0u

const val EAP_CONFIG_INPUT_FIELD_PROPS_NON_DISPLAYABLE: UInt = 0x1u

const val EAP_CONFIG_INPUT_FIELD_PROPS_NON_PERSIST: UInt = 0x2u

const val EAP_UI_INPUT_FIELD_PROPS_DEFAULT: UInt = 0x0u

const val EAP_UI_INPUT_FIELD_PROPS_NON_DISPLAYABLE: UInt = 0x1u

const val EAP_UI_INPUT_FIELD_PROPS_NON_PERSIST: UInt = 0x2u

const val EAP_UI_INPUT_FIELD_PROPS_READ_ONLY: UInt = 0x4u

const val EAP_CREDENTIAL_VERSION: UInt = 0x1u

const val EAP_INTERACTIVE_UI_DATA_VERSION: UInt = 0x1u

const val EAPHOST_PEER_API_VERSION: UInt = 0x1u

const val EAPHOST_METHOD_API_VERSION: UInt = 0x1u

const val MAX_EAP_CONFIG_INPUT_FIELD_LENGTH: UInt = 0x100u

const val MAX_EAP_CONFIG_INPUT_FIELD_VALUE_LENGTH: UInt = 0x400u

const val CERTIFICATE_HASH_LENGTH: UInt = 0x14u

const val NCRYPT_PIN_CACHE_PIN_BYTE_LENGTH: UInt = 0x5au

const val EAP_REGISTRY_LOCATION: String = "System\\CurrentControlSet\\Services\\EapHost\\Methods"

const val EAP_PEER_VALUENAME_DLL_PATH: String = "PeerDllPath"

const val EAP_PEER_VALUENAME_FRIENDLY_NAME: String = "PeerFriendlyName"

const val EAP_PEER_VALUENAME_CONFIGUI: String = "PeerConfigUIPath"

const val EAP_PEER_VALUENAME_REQUIRE_CONFIGUI: String = "PeerRequireConfigUI"

const val EAP_PEER_VALUENAME_IDENTITY: String = "PeerIdentityPath"

const val EAP_PEER_VALUENAME_INTERACTIVEUI: String = "PeerInteractiveUIPath"

const val EAP_PEER_VALUENAME_INVOKE_NAMEDLG: String = "PeerInvokeUsernameDialog"

const val EAP_PEER_VALUENAME_INVOKE_PWDDLG: String = "PeerInvokePasswordDialog"

const val EAP_PEER_VALUENAME_PROPERTIES: String = "Properties"

const val EAP_AUTHENTICATOR_VALUENAME_DLL_PATH: String = "AuthenticatorDllPath"

const val EAP_AUTHENTICATOR_VALUENAME_FRIENDLY_NAME: String = "AuthenticatorFriendlyName"

const val EAP_AUTHENTICATOR_VALUENAME_PROPERTIES: String = "Properties"

const val EAP_AUTHENTICATOR_VALUENAME_CONFIGUI: String = "AuthenticatorConfigUIPath"

const val EAP_METHOD_AUTHENTICATOR_CONFIG_IS_IDENTITY_PRIVACY: UInt = 0x1u

const val RAS_EAP_REGISTRY_LOCATION: String = "System\\CurrentControlSet\\Services\\Rasman\\PPP\\EAP"

const val RAS_EAP_VALUENAME_PATH: String = "Path"

const val RAS_EAP_VALUENAME_CONFIGUI: String = "ConfigUIPath"

const val RAS_EAP_VALUENAME_INTERACTIVEUI: String = "InteractiveUIPath"

const val RAS_EAP_VALUENAME_IDENTITY: String = "IdentityPath"

const val RAS_EAP_VALUENAME_FRIENDLY_NAME: String = "FriendlyName"

const val RAS_EAP_VALUENAME_DEFAULT_DATA: String = "ConfigData"

const val RAS_EAP_VALUENAME_REQUIRE_CONFIGUI: String = "RequireConfigUI"

const val RAS_EAP_VALUENAME_ENCRYPTION: String = "MPPEEncryptionSupported"

const val RAS_EAP_VALUENAME_INVOKE_NAMEDLG: String = "InvokeUsernameDialog"

const val RAS_EAP_VALUENAME_INVOKE_PWDDLG: String = "InvokePasswordDialog"

const val RAS_EAP_VALUENAME_CONFIG_CLSID: String = "ConfigCLSID"

const val RAS_EAP_VALUENAME_STANDALONE_SUPPORTED: String = "StandaloneSupported"

const val RAS_EAP_VALUENAME_ROLES_SUPPORTED: String = "RolesSupported"

const val RAS_EAP_VALUENAME_PER_POLICY_CONFIG: String = "PerPolicyConfig"

const val RAS_EAP_VALUENAME_ISTUNNEL_METHOD: String = "IsTunnelMethod"

const val RAS_EAP_VALUENAME_FILTER_INNERMETHODS: String = "FilterInnerMethods"

const val RAS_EAP_ROLE_AUTHENTICATOR: UInt = 0x1u

const val RAS_EAP_ROLE_AUTHENTICATEE: UInt = 0x2u

const val RAS_EAP_ROLE_EXCLUDE_IN_EAP: UInt = 0x4u

const val RAS_EAP_ROLE_EXCLUDE_IN_PEAP: UInt = 0x8u

const val RAS_EAP_ROLE_EXCLUDE_IN_VPN: UInt = 0x10u

const val raatARAPChallenge: UInt = 0x21u

const val raatARAPOldPassword: UInt = 0x13u

const val raatARAPNewPassword: UInt = 0x14u

const val raatARAPPasswordChangeReason: UInt = 0x15u

const val EAPCODE_Request: UInt = 0x1u

const val EAPCODE_Response: UInt = 0x2u

const val EAPCODE_Success: UInt = 0x3u

const val EAPCODE_Failure: UInt = 0x4u

const val MAXEAPCODE: UInt = 0x4u

const val RAS_EAP_FLAG_ROUTER: UInt = 0x1u

const val RAS_EAP_FLAG_NON_INTERACTIVE: UInt = 0x2u

const val RAS_EAP_FLAG_LOGON: UInt = 0x4u

const val RAS_EAP_FLAG_PREVIEW: UInt = 0x8u

const val RAS_EAP_FLAG_FIRST_LINK: UInt = 0x10u

const val RAS_EAP_FLAG_MACHINE_AUTH: UInt = 0x20u

const val RAS_EAP_FLAG_GUEST_ACCESS: UInt = 0x40u

const val RAS_EAP_FLAG_8021X_AUTH: UInt = 0x80u

const val RAS_EAP_FLAG_HOSTED_IN_PEAP: UInt = 0x100u

const val RAS_EAP_FLAG_RESUME_FROM_HIBERNATE: UInt = 0x200u

const val RAS_EAP_FLAG_PEAP_UPFRONT: UInt = 0x400u

const val RAS_EAP_FLAG_ALTERNATIVE_USER_DB: UInt = 0x800u

const val RAS_EAP_FLAG_PEAP_FORCE_FULL_AUTH: UInt = 0x1000u

const val RAS_EAP_FLAG_PRE_LOGON: UInt = 0x20000u

const val RAS_EAP_FLAG_CONFG_READONLY: UInt = 0x80000u

const val RAS_EAP_FLAG_RESERVED: UInt = 0x100000u

const val RAS_EAP_FLAG_SAVE_CREDMAN: UInt = 0x200000u

const val RAS_EAP_FLAG_SERVER_VALIDATION_REQUIRED: UInt = 0x2000000u

val GUID_EapHost_Default: CValue<GUID> get() = guidOf(0x0u, 0x0u, 0x0u, 0x0uL)

val GUID_EapHost_Cause_MethodDLLNotFound: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d800000001uL)

val GUID_EapHost_Repair_ContactSysadmin: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d800000002uL)

val GUID_EapHost_Cause_CertStoreInaccessible: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d800000004uL)

val GUID_EapHost_Cause_Generic_AuthFailure: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d800000104uL)

val GUID_EapHost_Cause_IdentityUnknown: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d800000204uL)

val GUID_EapHost_Cause_SimNotValid: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d800000304uL)

val GUID_EapHost_Cause_Server_CertExpired: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d800000005uL)

val GUID_EapHost_Cause_Server_CertInvalid: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d800000006uL)

val GUID_EapHost_Cause_Server_CertNotFound: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d800000007uL)

val GUID_EapHost_Cause_Server_CertRevoked: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d800000008uL)

val GUID_EapHost_Cause_Server_CertOtherError: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d800000108uL)

val GUID_EapHost_Cause_User_CertExpired: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d800000009uL)

val GUID_EapHost_Cause_User_CertInvalid: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d80000000auL)

val GUID_EapHost_Cause_User_CertNotFound: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d80000000buL)

val GUID_EapHost_Cause_User_CertOtherError: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d80000000cuL)

val GUID_EapHost_Cause_User_CertRejected: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d80000000duL)

val GUID_EapHost_Cause_User_CertRevoked: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d80000000euL)

val GUID_EapHost_Cause_User_Account_OtherProblem: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d80000010euL)

val GUID_EapHost_Cause_User_CredsRejected: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d80000020euL)

val GUID_EapHost_Cause_User_Root_CertExpired: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d80000000fuL)

val GUID_EapHost_Cause_User_Root_CertInvalid: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d800000010uL)

val GUID_EapHost_Cause_User_Root_CertNotFound: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d800000011uL)

val GUID_EapHost_Cause_Server_Root_CertNameRequired: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d800000012uL)

val GUID_EapHost_Cause_Server_Root_CertNotFound: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d800000112uL)

val GUID_EapHost_Cause_ThirdPartyMethod_Host_Reset: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d800000212uL)

val GUID_EapHost_Cause_EapQecInaccessible: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d800000312uL)

val GUID_EapHost_Repair_Server_ClientSelectServerCert: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d800000018uL)

val GUID_EapHost_Repair_User_AuthFailure: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d800000019uL)

val GUID_EapHost_Repair_User_GetNewCert: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d80000001auL)

val GUID_EapHost_Repair_User_SelectValidCert: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d80000001buL)

val GUID_EapHost_Repair_Retry_Authentication: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d80000011buL)

val GUID_EapHost_Cause_EapNegotiationFailed: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d80000001cuL)

val GUID_EapHost_Cause_XmlMalformed: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d80000001duL)

val GUID_EapHost_Cause_MethodDoesNotSupportOperation: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d80000001euL)

val GUID_EapHost_Repair_ContactAdmin_AuthFailure: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d80000001fuL)

val GUID_EapHost_Repair_ContactAdmin_IdentityUnknown: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d800000020uL)

val GUID_EapHost_Repair_ContactAdmin_NegotiationFailed: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d800000021uL)

val GUID_EapHost_Repair_ContactAdmin_MethodNotFound: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d800000022uL)

val GUID_EapHost_Repair_RestartNap: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d800000023uL)

val GUID_EapHost_Repair_ContactAdmin_CertStoreInaccessible: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d800000024uL)

val GUID_EapHost_Repair_ContactAdmin_InvalidUserAccount: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d800000025uL)

val GUID_EapHost_Repair_ContactAdmin_RootCertInvalid: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d800000026uL)

val GUID_EapHost_Repair_ContactAdmin_RootCertNotFound: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d800000027uL)

val GUID_EapHost_Repair_ContactAdmin_RootExpired: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d800000028uL)

val GUID_EapHost_Repair_ContactAdmin_CertNameAbsent: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d800000029uL)

val GUID_EapHost_Repair_ContactAdmin_NoSmartCardReader: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d80000002auL)

val GUID_EapHost_Cause_No_SmartCardReader_Found: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d80000002buL)

val GUID_EapHost_Repair_ContactAdmin_InvalidUserCert: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d80000002cuL)

val GUID_EapHost_Repair_Method_Not_Support_Sso: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d80000002duL)

val GUID_EapHost_Repair_No_ValidSim_Found: CValue<GUID> get() = guidOf(0x9612fc67u, 0x6150u, 0x4209u, 0xa85ea8d80000002euL)

val GUID_EapHost_Help_ObtainingCerts: CValue<GUID> get() = guidOf(0xf535eea3u, 0x1bddu, 0x46cau, 0xa2fca6655939b7e8uL)

val GUID_EapHost_Help_Troubleshooting: CValue<GUID> get() = guidOf(0x33307acfu, 0x698u, 0x41bau, 0xb014ea0a2eb8d0a8uL)

val GUID_EapHost_Cause_Method_Config_Does_Not_Support_Sso: CValue<GUID> get() = guidOf(0xda18bd32u, 0x4fu, 0x41fau, 0xae080bc85e5845acuL)

fun EapHostPeerGetMethods(pEapMethodInfoArray: CPointer<*>?, ppEapError: CPointer<*>?): UInt = proc(procs, 0, "eappcfg.dll", "EapHostPeerGetMethods").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pEapMethodInfoArray), address(ppEapError)).toUInt()

fun EapHostPeerGetMethods(pEapMethodInfoArray: CValuesRef<*>?, ppEapError: CValuesRef<*>?): UInt = memScoped { EapHostPeerGetMethods(pEapMethodInfoArray?.getPointer(this), ppEapError?.getPointer(this)) }

fun EapHostPeerGetMethodProperties(dwVersion: UInt, dwFlags: UInt, eapMethodType: CValue<EAP_METHOD_TYPE>, hUserImpersonationToken: CPointer<*>?, dwEapConnDataSize: UInt, pbEapConnData: CPointer<*>?, dwUserDataSize: UInt, pbUserData: CPointer<*>?, pMethodPropertyArray: CPointer<*>?, ppEapError: CPointer<*>?): UInt = memScoped { proc(procs, 1, "eappcfg.dll", "EapHostPeerGetMethodProperties").toCPointer<CFunction<(Int, Int, Long, Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(dwVersion.toInt(), dwFlags.toInt(), byValue(eapMethodType.getPointer(this), sizeOf<EAP_METHOD_TYPE>()), address(hUserImpersonationToken), dwEapConnDataSize.toInt(), address(pbEapConnData), dwUserDataSize.toInt(), address(pbUserData), address(pMethodPropertyArray), address(ppEapError)).toUInt() }

fun EapHostPeerGetMethodProperties(dwVersion: UInt, dwFlags: UInt, eapMethodType: CValue<EAP_METHOD_TYPE>, hUserImpersonationToken: CValuesRef<*>?, dwEapConnDataSize: UInt, pbEapConnData: CValuesRef<*>?, dwUserDataSize: UInt, pbUserData: CValuesRef<*>?, pMethodPropertyArray: CValuesRef<*>?, ppEapError: CValuesRef<*>?): UInt = memScoped { EapHostPeerGetMethodProperties(dwVersion, dwFlags, eapMethodType, hUserImpersonationToken?.getPointer(this), dwEapConnDataSize, pbEapConnData?.getPointer(this), dwUserDataSize, pbUserData?.getPointer(this), pMethodPropertyArray?.getPointer(this), ppEapError?.getPointer(this)) }

fun EapHostPeerInvokeConfigUI(hwndParent: CPointer<*>?, dwFlags: UInt, eapMethodType: CValue<EAP_METHOD_TYPE>, dwSizeOfConfigIn: UInt, pConfigIn: CPointer<*>?, pdwSizeOfConfigOut: CPointer<*>?, ppConfigOut: CPointer<*>?, ppEapError: CPointer<*>?): UInt = memScoped { proc(procs, 2, "eappcfg.dll", "EapHostPeerInvokeConfigUI").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(hwndParent), dwFlags.toInt(), byValue(eapMethodType.getPointer(this), sizeOf<EAP_METHOD_TYPE>()), dwSizeOfConfigIn.toInt(), address(pConfigIn), address(pdwSizeOfConfigOut), address(ppConfigOut), address(ppEapError)).toUInt() }

fun EapHostPeerInvokeConfigUI(hwndParent: CValuesRef<*>?, dwFlags: UInt, eapMethodType: CValue<EAP_METHOD_TYPE>, dwSizeOfConfigIn: UInt, pConfigIn: CValuesRef<*>?, pdwSizeOfConfigOut: CValuesRef<*>?, ppConfigOut: CValuesRef<*>?, ppEapError: CValuesRef<*>?): UInt = memScoped { EapHostPeerInvokeConfigUI(hwndParent?.getPointer(this), dwFlags, eapMethodType, dwSizeOfConfigIn, pConfigIn?.getPointer(this), pdwSizeOfConfigOut?.getPointer(this), ppConfigOut?.getPointer(this), ppEapError?.getPointer(this)) }

fun EapHostPeerQueryCredentialInputFields(hUserImpersonationToken: CPointer<*>?, eapMethodType: CValue<EAP_METHOD_TYPE>, dwFlags: UInt, dwEapConnDataSize: UInt, pbEapConnData: CPointer<*>?, pEapConfigInputFieldArray: CPointer<*>?, ppEapError: CPointer<*>?): UInt = memScoped { proc(procs, 3, "eappcfg.dll", "EapHostPeerQueryCredentialInputFields").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(hUserImpersonationToken), byValue(eapMethodType.getPointer(this), sizeOf<EAP_METHOD_TYPE>()), dwFlags.toInt(), dwEapConnDataSize.toInt(), address(pbEapConnData), address(pEapConfigInputFieldArray), address(ppEapError)).toUInt() }

fun EapHostPeerQueryCredentialInputFields(hUserImpersonationToken: CValuesRef<*>?, eapMethodType: CValue<EAP_METHOD_TYPE>, dwFlags: UInt, dwEapConnDataSize: UInt, pbEapConnData: CValuesRef<*>?, pEapConfigInputFieldArray: CValuesRef<*>?, ppEapError: CValuesRef<*>?): UInt = memScoped { EapHostPeerQueryCredentialInputFields(hUserImpersonationToken?.getPointer(this), eapMethodType, dwFlags, dwEapConnDataSize, pbEapConnData?.getPointer(this), pEapConfigInputFieldArray?.getPointer(this), ppEapError?.getPointer(this)) }

fun EapHostPeerQueryUserBlobFromCredentialInputFields(hUserImpersonationToken: CPointer<*>?, eapMethodType: CValue<EAP_METHOD_TYPE>, dwFlags: UInt, dwEapConnDataSize: UInt, pbEapConnData: CPointer<*>?, pEapConfigInputFieldArray: CPointer<*>?, pdwUserBlobSize: CPointer<*>?, ppbUserBlob: CPointer<*>?, ppEapError: CPointer<*>?): UInt = memScoped { proc(procs, 4, "eappcfg.dll", "EapHostPeerQueryUserBlobFromCredentialInputFields").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(hUserImpersonationToken), byValue(eapMethodType.getPointer(this), sizeOf<EAP_METHOD_TYPE>()), dwFlags.toInt(), dwEapConnDataSize.toInt(), address(pbEapConnData), address(pEapConfigInputFieldArray), address(pdwUserBlobSize), address(ppbUserBlob), address(ppEapError)).toUInt() }

fun EapHostPeerQueryUserBlobFromCredentialInputFields(hUserImpersonationToken: CValuesRef<*>?, eapMethodType: CValue<EAP_METHOD_TYPE>, dwFlags: UInt, dwEapConnDataSize: UInt, pbEapConnData: CValuesRef<*>?, pEapConfigInputFieldArray: CValuesRef<*>?, pdwUserBlobSize: CValuesRef<*>?, ppbUserBlob: CValuesRef<*>?, ppEapError: CValuesRef<*>?): UInt = memScoped { EapHostPeerQueryUserBlobFromCredentialInputFields(hUserImpersonationToken?.getPointer(this), eapMethodType, dwFlags, dwEapConnDataSize, pbEapConnData?.getPointer(this), pEapConfigInputFieldArray?.getPointer(this), pdwUserBlobSize?.getPointer(this), ppbUserBlob?.getPointer(this), ppEapError?.getPointer(this)) }

fun EapHostPeerInvokeIdentityUI(dwVersion: UInt, eapMethodType: CValue<EAP_METHOD_TYPE>, dwFlags: UInt, hwndParent: CPointer<*>?, dwSizeofConnectionData: UInt, pConnectionData: CPointer<*>?, dwSizeofUserData: UInt, pUserData: CPointer<*>?, pdwSizeOfUserDataOut: CPointer<*>?, ppUserDataOut: CPointer<*>?, ppwszIdentity: CPointer<*>?, ppEapError: CPointer<*>?, ppvReserved: CPointer<*>?): UInt = memScoped { proc(procs, 5, "eappcfg.dll", "EapHostPeerInvokeIdentityUI").toCPointer<CFunction<(Int, Long, Int, Long, Int, Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(dwVersion.toInt(), byValue(eapMethodType.getPointer(this), sizeOf<EAP_METHOD_TYPE>()), dwFlags.toInt(), address(hwndParent), dwSizeofConnectionData.toInt(), address(pConnectionData), dwSizeofUserData.toInt(), address(pUserData), address(pdwSizeOfUserDataOut), address(ppUserDataOut), address(ppwszIdentity), address(ppEapError), address(ppvReserved)).toUInt() }

fun EapHostPeerInvokeIdentityUI(dwVersion: UInt, eapMethodType: CValue<EAP_METHOD_TYPE>, dwFlags: UInt, hwndParent: CValuesRef<*>?, dwSizeofConnectionData: UInt, pConnectionData: CValuesRef<*>?, dwSizeofUserData: UInt, pUserData: CValuesRef<*>?, pdwSizeOfUserDataOut: CValuesRef<*>?, ppUserDataOut: CValuesRef<*>?, ppwszIdentity: CValuesRef<*>?, ppEapError: CValuesRef<*>?, ppvReserved: CValuesRef<*>?): UInt = memScoped { EapHostPeerInvokeIdentityUI(dwVersion, eapMethodType, dwFlags, hwndParent?.getPointer(this), dwSizeofConnectionData, pConnectionData?.getPointer(this), dwSizeofUserData, pUserData?.getPointer(this), pdwSizeOfUserDataOut?.getPointer(this), ppUserDataOut?.getPointer(this), ppwszIdentity?.getPointer(this), ppEapError?.getPointer(this), ppvReserved?.getPointer(this)) }

fun EapHostPeerInvokeInteractiveUI(hwndParent: CPointer<*>?, dwSizeofUIContextData: UInt, pUIContextData: CPointer<*>?, pdwSizeOfDataFromInteractiveUI: CPointer<*>?, ppDataFromInteractiveUI: CPointer<*>?, ppEapError: CPointer<*>?): UInt = proc(procs, 6, "eappcfg.dll", "EapHostPeerInvokeInteractiveUI").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(hwndParent), dwSizeofUIContextData.toInt(), address(pUIContextData), address(pdwSizeOfDataFromInteractiveUI), address(ppDataFromInteractiveUI), address(ppEapError)).toUInt()

fun EapHostPeerInvokeInteractiveUI(hwndParent: CValuesRef<*>?, dwSizeofUIContextData: UInt, pUIContextData: CValuesRef<*>?, pdwSizeOfDataFromInteractiveUI: CValuesRef<*>?, ppDataFromInteractiveUI: CValuesRef<*>?, ppEapError: CValuesRef<*>?): UInt = memScoped { EapHostPeerInvokeInteractiveUI(hwndParent?.getPointer(this), dwSizeofUIContextData, pUIContextData?.getPointer(this), pdwSizeOfDataFromInteractiveUI?.getPointer(this), ppDataFromInteractiveUI?.getPointer(this), ppEapError?.getPointer(this)) }

fun EapHostPeerQueryInteractiveUIInputFields(dwVersion: UInt, dwFlags: UInt, dwSizeofUIContextData: UInt, pUIContextData: CPointer<*>?, pEapInteractiveUIData: CPointer<*>?, ppEapError: CPointer<*>?, ppvReserved: CPointer<*>?): UInt = proc(procs, 7, "eappcfg.dll", "EapHostPeerQueryInteractiveUIInputFields").toCPointer<CFunction<(Int, Int, Int, Long, Long, Long, Long) -> Int>>()!!(dwVersion.toInt(), dwFlags.toInt(), dwSizeofUIContextData.toInt(), address(pUIContextData), address(pEapInteractiveUIData), address(ppEapError), address(ppvReserved)).toUInt()

fun EapHostPeerQueryInteractiveUIInputFields(dwVersion: UInt, dwFlags: UInt, dwSizeofUIContextData: UInt, pUIContextData: CValuesRef<*>?, pEapInteractiveUIData: CValuesRef<*>?, ppEapError: CValuesRef<*>?, ppvReserved: CValuesRef<*>?): UInt = memScoped { EapHostPeerQueryInteractiveUIInputFields(dwVersion, dwFlags, dwSizeofUIContextData, pUIContextData?.getPointer(this), pEapInteractiveUIData?.getPointer(this), ppEapError?.getPointer(this), ppvReserved?.getPointer(this)) }

fun EapHostPeerQueryUIBlobFromInteractiveUIInputFields(dwVersion: UInt, dwFlags: UInt, dwSizeofUIContextData: UInt, pUIContextData: CPointer<*>?, pEapInteractiveUIData: CPointer<*>?, pdwSizeOfDataFromInteractiveUI: CPointer<*>?, ppDataFromInteractiveUI: CPointer<*>?, ppEapError: CPointer<*>?, ppvReserved: CPointer<*>?): UInt = proc(procs, 8, "eappcfg.dll", "EapHostPeerQueryUIBlobFromInteractiveUIInputFields").toCPointer<CFunction<(Int, Int, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(dwVersion.toInt(), dwFlags.toInt(), dwSizeofUIContextData.toInt(), address(pUIContextData), address(pEapInteractiveUIData), address(pdwSizeOfDataFromInteractiveUI), address(ppDataFromInteractiveUI), address(ppEapError), address(ppvReserved)).toUInt()

fun EapHostPeerQueryUIBlobFromInteractiveUIInputFields(dwVersion: UInt, dwFlags: UInt, dwSizeofUIContextData: UInt, pUIContextData: CValuesRef<*>?, pEapInteractiveUIData: CValuesRef<*>?, pdwSizeOfDataFromInteractiveUI: CValuesRef<*>?, ppDataFromInteractiveUI: CValuesRef<*>?, ppEapError: CValuesRef<*>?, ppvReserved: CValuesRef<*>?): UInt = memScoped { EapHostPeerQueryUIBlobFromInteractiveUIInputFields(dwVersion, dwFlags, dwSizeofUIContextData, pUIContextData?.getPointer(this), pEapInteractiveUIData?.getPointer(this), pdwSizeOfDataFromInteractiveUI?.getPointer(this), ppDataFromInteractiveUI?.getPointer(this), ppEapError?.getPointer(this), ppvReserved?.getPointer(this)) }

fun EapHostPeerConfigXml2Blob(dwFlags: UInt, pConfigDoc: CPointer<*>?, pdwSizeOfConfigOut: CPointer<*>?, ppConfigOut: CPointer<*>?, pEapMethodType: CPointer<*>?, ppEapError: CPointer<*>?): UInt = proc(procs, 9, "eappcfg.dll", "EapHostPeerConfigXml2Blob").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(pConfigDoc), address(pdwSizeOfConfigOut), address(ppConfigOut), address(pEapMethodType), address(ppEapError)).toUInt()

fun EapHostPeerConfigXml2Blob(dwFlags: UInt, pConfigDoc: CValuesRef<*>?, pdwSizeOfConfigOut: CValuesRef<*>?, ppConfigOut: CValuesRef<*>?, pEapMethodType: CValuesRef<*>?, ppEapError: CValuesRef<*>?): UInt = memScoped { EapHostPeerConfigXml2Blob(dwFlags, pConfigDoc?.getPointer(this), pdwSizeOfConfigOut?.getPointer(this), ppConfigOut?.getPointer(this), pEapMethodType?.getPointer(this), ppEapError?.getPointer(this)) }

fun EapHostPeerCredentialsXml2Blob(dwFlags: UInt, pCredentialsDoc: CPointer<*>?, dwSizeOfConfigIn: UInt, pConfigIn: CPointer<*>?, pdwSizeOfCredentialsOut: CPointer<*>?, ppCredentialsOut: CPointer<*>?, pEapMethodType: CPointer<*>?, ppEapError: CPointer<*>?): UInt = proc(procs, 10, "eappcfg.dll", "EapHostPeerCredentialsXml2Blob").toCPointer<CFunction<(Int, Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(pCredentialsDoc), dwSizeOfConfigIn.toInt(), address(pConfigIn), address(pdwSizeOfCredentialsOut), address(ppCredentialsOut), address(pEapMethodType), address(ppEapError)).toUInt()

fun EapHostPeerCredentialsXml2Blob(dwFlags: UInt, pCredentialsDoc: CValuesRef<*>?, dwSizeOfConfigIn: UInt, pConfigIn: CValuesRef<*>?, pdwSizeOfCredentialsOut: CValuesRef<*>?, ppCredentialsOut: CValuesRef<*>?, pEapMethodType: CValuesRef<*>?, ppEapError: CValuesRef<*>?): UInt = memScoped { EapHostPeerCredentialsXml2Blob(dwFlags, pCredentialsDoc?.getPointer(this), dwSizeOfConfigIn, pConfigIn?.getPointer(this), pdwSizeOfCredentialsOut?.getPointer(this), ppCredentialsOut?.getPointer(this), pEapMethodType?.getPointer(this), ppEapError?.getPointer(this)) }

fun EapHostPeerConfigBlob2Xml(dwFlags: UInt, eapMethodType: CValue<EAP_METHOD_TYPE>, dwSizeOfConfigIn: UInt, pConfigIn: CPointer<*>?, ppConfigDoc: CPointer<*>?, ppEapError: CPointer<*>?): UInt = memScoped { proc(procs, 11, "eappcfg.dll", "EapHostPeerConfigBlob2Xml").toCPointer<CFunction<(Int, Long, Int, Long, Long, Long) -> Int>>()!!(dwFlags.toInt(), byValue(eapMethodType.getPointer(this), sizeOf<EAP_METHOD_TYPE>()), dwSizeOfConfigIn.toInt(), address(pConfigIn), address(ppConfigDoc), address(ppEapError)).toUInt() }

fun EapHostPeerConfigBlob2Xml(dwFlags: UInt, eapMethodType: CValue<EAP_METHOD_TYPE>, dwSizeOfConfigIn: UInt, pConfigIn: CValuesRef<*>?, ppConfigDoc: CValuesRef<*>?, ppEapError: CValuesRef<*>?): UInt = memScoped { EapHostPeerConfigBlob2Xml(dwFlags, eapMethodType, dwSizeOfConfigIn, pConfigIn?.getPointer(this), ppConfigDoc?.getPointer(this), ppEapError?.getPointer(this)) }

fun EapHostPeerFreeMemory(pData: CPointer<*>?): Unit = proc(procs, 12, "eappcfg.dll", "EapHostPeerFreeMemory").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pData))

fun EapHostPeerFreeMemory(pData: CValuesRef<*>?): Unit = memScoped { EapHostPeerFreeMemory(pData?.getPointer(this)) }

fun EapHostPeerFreeErrorMemory(pEapError: CPointer<*>?): Unit = proc(procs, 13, "eappcfg.dll", "EapHostPeerFreeErrorMemory").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pEapError))

fun EapHostPeerFreeErrorMemory(pEapError: CValuesRef<*>?): Unit = memScoped { EapHostPeerFreeErrorMemory(pEapError?.getPointer(this)) }

fun EapHostPeerInitialize(): UInt = proc(procs, 14, "eappprxy.dll", "EapHostPeerInitialize").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun EapHostPeerUninitialize(): Unit = proc(procs, 15, "eappprxy.dll", "EapHostPeerUninitialize").toCPointer<CFunction<() -> Unit>>()!!()

fun EapHostPeerBeginSession(dwFlags: UInt, eapType: CValue<EAP_METHOD_TYPE>, pAttributeArray: CPointer<*>?, hTokenImpersonateUser: CPointer<*>?, dwSizeofConnectionData: UInt, pConnectionData: CPointer<*>?, dwSizeofUserData: UInt, pUserData: CPointer<*>?, dwMaxSendPacketSize: UInt, pConnectionId: CPointer<*>?, func: CPointer<*>?, pContextData: CPointer<*>?, pSessionId: CPointer<*>?, ppEapError: CPointer<*>?): UInt = memScoped { proc(procs, 16, "eappprxy.dll", "EapHostPeerBeginSession").toCPointer<CFunction<(Int, Long, Long, Long, Int, Long, Int, Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(dwFlags.toInt(), byValue(eapType.getPointer(this), sizeOf<EAP_METHOD_TYPE>()), address(pAttributeArray), address(hTokenImpersonateUser), dwSizeofConnectionData.toInt(), address(pConnectionData), dwSizeofUserData.toInt(), address(pUserData), dwMaxSendPacketSize.toInt(), address(pConnectionId), address(func), address(pContextData), address(pSessionId), address(ppEapError)).toUInt() }

fun EapHostPeerBeginSession(dwFlags: UInt, eapType: CValue<EAP_METHOD_TYPE>, pAttributeArray: CValuesRef<*>?, hTokenImpersonateUser: CValuesRef<*>?, dwSizeofConnectionData: UInt, pConnectionData: CValuesRef<*>?, dwSizeofUserData: UInt, pUserData: CValuesRef<*>?, dwMaxSendPacketSize: UInt, pConnectionId: CValuesRef<*>?, func: CValuesRef<*>?, pContextData: CValuesRef<*>?, pSessionId: CValuesRef<*>?, ppEapError: CValuesRef<*>?): UInt = memScoped { EapHostPeerBeginSession(dwFlags, eapType, pAttributeArray?.getPointer(this), hTokenImpersonateUser?.getPointer(this), dwSizeofConnectionData, pConnectionData?.getPointer(this), dwSizeofUserData, pUserData?.getPointer(this), dwMaxSendPacketSize, pConnectionId?.getPointer(this), func?.getPointer(this), pContextData?.getPointer(this), pSessionId?.getPointer(this), ppEapError?.getPointer(this)) }

fun EapHostPeerProcessReceivedPacket(sessionHandle: UInt, cbReceivePacket: UInt, pReceivePacket: CPointer<*>?, pEapOutput: CPointer<*>?, ppEapError: CPointer<*>?): UInt = proc(procs, 17, "eappprxy.dll", "EapHostPeerProcessReceivedPacket").toCPointer<CFunction<(Int, Int, Long, Long, Long) -> Int>>()!!(sessionHandle.toInt(), cbReceivePacket.toInt(), address(pReceivePacket), address(pEapOutput), address(ppEapError)).toUInt()

fun EapHostPeerProcessReceivedPacket(sessionHandle: UInt, cbReceivePacket: UInt, pReceivePacket: CValuesRef<*>?, pEapOutput: CValuesRef<*>?, ppEapError: CValuesRef<*>?): UInt = memScoped { EapHostPeerProcessReceivedPacket(sessionHandle, cbReceivePacket, pReceivePacket?.getPointer(this), pEapOutput?.getPointer(this), ppEapError?.getPointer(this)) }

fun EapHostPeerGetSendPacket(sessionHandle: UInt, pcbSendPacket: CPointer<*>?, ppSendPacket: CPointer<*>?, ppEapError: CPointer<*>?): UInt = proc(procs, 18, "eappprxy.dll", "EapHostPeerGetSendPacket").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(sessionHandle.toInt(), address(pcbSendPacket), address(ppSendPacket), address(ppEapError)).toUInt()

fun EapHostPeerGetSendPacket(sessionHandle: UInt, pcbSendPacket: CValuesRef<*>?, ppSendPacket: CValuesRef<*>?, ppEapError: CValuesRef<*>?): UInt = memScoped { EapHostPeerGetSendPacket(sessionHandle, pcbSendPacket?.getPointer(this), ppSendPacket?.getPointer(this), ppEapError?.getPointer(this)) }

fun EapHostPeerGetResult(sessionHandle: UInt, reason: Int, ppResult: CPointer<*>?, ppEapError: CPointer<*>?): UInt = proc(procs, 19, "eappprxy.dll", "EapHostPeerGetResult").toCPointer<CFunction<(Int, Int, Long, Long) -> Int>>()!!(sessionHandle.toInt(), reason, address(ppResult), address(ppEapError)).toUInt()

fun EapHostPeerGetResult(sessionHandle: UInt, reason: Int, ppResult: CValuesRef<*>?, ppEapError: CValuesRef<*>?): UInt = memScoped { EapHostPeerGetResult(sessionHandle, reason, ppResult?.getPointer(this), ppEapError?.getPointer(this)) }

fun EapHostPeerGetUIContext(sessionHandle: UInt, pdwSizeOfUIContextData: CPointer<*>?, ppUIContextData: CPointer<*>?, ppEapError: CPointer<*>?): UInt = proc(procs, 20, "eappprxy.dll", "EapHostPeerGetUIContext").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(sessionHandle.toInt(), address(pdwSizeOfUIContextData), address(ppUIContextData), address(ppEapError)).toUInt()

fun EapHostPeerGetUIContext(sessionHandle: UInt, pdwSizeOfUIContextData: CValuesRef<*>?, ppUIContextData: CValuesRef<*>?, ppEapError: CValuesRef<*>?): UInt = memScoped { EapHostPeerGetUIContext(sessionHandle, pdwSizeOfUIContextData?.getPointer(this), ppUIContextData?.getPointer(this), ppEapError?.getPointer(this)) }

fun EapHostPeerSetUIContext(sessionHandle: UInt, dwSizeOfUIContextData: UInt, pUIContextData: CPointer<*>?, pEapOutput: CPointer<*>?, ppEapError: CPointer<*>?): UInt = proc(procs, 21, "eappprxy.dll", "EapHostPeerSetUIContext").toCPointer<CFunction<(Int, Int, Long, Long, Long) -> Int>>()!!(sessionHandle.toInt(), dwSizeOfUIContextData.toInt(), address(pUIContextData), address(pEapOutput), address(ppEapError)).toUInt()

fun EapHostPeerSetUIContext(sessionHandle: UInt, dwSizeOfUIContextData: UInt, pUIContextData: CValuesRef<*>?, pEapOutput: CValuesRef<*>?, ppEapError: CValuesRef<*>?): UInt = memScoped { EapHostPeerSetUIContext(sessionHandle, dwSizeOfUIContextData, pUIContextData?.getPointer(this), pEapOutput?.getPointer(this), ppEapError?.getPointer(this)) }

fun EapHostPeerGetResponseAttributes(sessionHandle: UInt, pAttribs: CPointer<*>?, ppEapError: CPointer<*>?): UInt = proc(procs, 22, "eappprxy.dll", "EapHostPeerGetResponseAttributes").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(sessionHandle.toInt(), address(pAttribs), address(ppEapError)).toUInt()

fun EapHostPeerGetResponseAttributes(sessionHandle: UInt, pAttribs: CValuesRef<*>?, ppEapError: CValuesRef<*>?): UInt = memScoped { EapHostPeerGetResponseAttributes(sessionHandle, pAttribs?.getPointer(this), ppEapError?.getPointer(this)) }

fun EapHostPeerSetResponseAttributes(sessionHandle: UInt, pAttribs: CPointer<*>?, pEapOutput: CPointer<*>?, ppEapError: CPointer<*>?): UInt = proc(procs, 23, "eappprxy.dll", "EapHostPeerSetResponseAttributes").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(sessionHandle.toInt(), address(pAttribs), address(pEapOutput), address(ppEapError)).toUInt()

fun EapHostPeerSetResponseAttributes(sessionHandle: UInt, pAttribs: CValuesRef<*>?, pEapOutput: CValuesRef<*>?, ppEapError: CValuesRef<*>?): UInt = memScoped { EapHostPeerSetResponseAttributes(sessionHandle, pAttribs?.getPointer(this), pEapOutput?.getPointer(this), ppEapError?.getPointer(this)) }

fun EapHostPeerGetAuthStatus(sessionHandle: UInt, authParam: Int, pcbAuthData: CPointer<*>?, ppAuthData: CPointer<*>?, ppEapError: CPointer<*>?): UInt = proc(procs, 24, "eappprxy.dll", "EapHostPeerGetAuthStatus").toCPointer<CFunction<(Int, Int, Long, Long, Long) -> Int>>()!!(sessionHandle.toInt(), authParam, address(pcbAuthData), address(ppAuthData), address(ppEapError)).toUInt()

fun EapHostPeerGetAuthStatus(sessionHandle: UInt, authParam: Int, pcbAuthData: CValuesRef<*>?, ppAuthData: CValuesRef<*>?, ppEapError: CValuesRef<*>?): UInt = memScoped { EapHostPeerGetAuthStatus(sessionHandle, authParam, pcbAuthData?.getPointer(this), ppAuthData?.getPointer(this), ppEapError?.getPointer(this)) }

fun EapHostPeerEndSession(sessionHandle: UInt, ppEapError: CPointer<*>?): UInt = proc(procs, 25, "eappprxy.dll", "EapHostPeerEndSession").toCPointer<CFunction<(Int, Long) -> Int>>()!!(sessionHandle.toInt(), address(ppEapError)).toUInt()

fun EapHostPeerEndSession(sessionHandle: UInt, ppEapError: CValuesRef<*>?): UInt = memScoped { EapHostPeerEndSession(sessionHandle, ppEapError?.getPointer(this)) }

fun EapHostPeerGetDataToUnplumbCredentials(pConnectionIdThatLastSavedCreds: CPointer<*>?, phCredentialImpersonationToken: CPointer<*>?, sessionHandle: UInt, ppEapError: CPointer<*>?, fSaveToCredMan: CPointer<*>?): UInt = proc(procs, 26, "eappprxy.dll", "EapHostPeerGetDataToUnplumbCredentials").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(pConnectionIdThatLastSavedCreds), address(phCredentialImpersonationToken), sessionHandle.toInt(), address(ppEapError), address(fSaveToCredMan)).toUInt()

fun EapHostPeerGetDataToUnplumbCredentials(pConnectionIdThatLastSavedCreds: CValuesRef<*>?, phCredentialImpersonationToken: CValuesRef<*>?, sessionHandle: UInt, ppEapError: CValuesRef<*>?, fSaveToCredMan: CValuesRef<*>?): UInt = memScoped { EapHostPeerGetDataToUnplumbCredentials(pConnectionIdThatLastSavedCreds?.getPointer(this), phCredentialImpersonationToken?.getPointer(this), sessionHandle, ppEapError?.getPointer(this), fSaveToCredMan?.getPointer(this)) }

fun EapHostPeerClearConnection(pConnectionId: CPointer<*>?, ppEapError: CPointer<*>?): UInt = proc(procs, 27, "eappprxy.dll", "EapHostPeerClearConnection").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pConnectionId), address(ppEapError)).toUInt()

fun EapHostPeerClearConnection(pConnectionId: CValuesRef<*>?, ppEapError: CValuesRef<*>?): UInt = memScoped { EapHostPeerClearConnection(pConnectionId?.getPointer(this), ppEapError?.getPointer(this)) }

fun EapHostPeerFreeEapError(pEapError: CPointer<*>?): Unit = proc(procs, 28, "eappprxy.dll", "EapHostPeerFreeEapError").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pEapError))

fun EapHostPeerFreeEapError(pEapError: CValuesRef<*>?): Unit = memScoped { EapHostPeerFreeEapError(pEapError?.getPointer(this)) }

fun EapHostPeerGetIdentity(dwVersion: UInt, dwFlags: UInt, eapMethodType: CValue<EAP_METHOD_TYPE>, dwSizeofConnectionData: UInt, pConnectionData: CPointer<*>?, dwSizeofUserData: UInt, pUserData: CPointer<*>?, hTokenImpersonateUser: CPointer<*>?, pfInvokeUI: CPointer<*>?, pdwSizeOfUserDataOut: CPointer<*>?, ppUserDataOut: CPointer<*>?, ppwszIdentity: CPointer<*>?, ppEapError: CPointer<*>?, ppvReserved: CPointer<*>?): UInt = memScoped { proc(procs, 29, "eappprxy.dll", "EapHostPeerGetIdentity").toCPointer<CFunction<(Int, Int, Long, Int, Long, Int, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(dwVersion.toInt(), dwFlags.toInt(), byValue(eapMethodType.getPointer(this), sizeOf<EAP_METHOD_TYPE>()), dwSizeofConnectionData.toInt(), address(pConnectionData), dwSizeofUserData.toInt(), address(pUserData), address(hTokenImpersonateUser), address(pfInvokeUI), address(pdwSizeOfUserDataOut), address(ppUserDataOut), address(ppwszIdentity), address(ppEapError), address(ppvReserved)).toUInt() }

fun EapHostPeerGetIdentity(dwVersion: UInt, dwFlags: UInt, eapMethodType: CValue<EAP_METHOD_TYPE>, dwSizeofConnectionData: UInt, pConnectionData: CValuesRef<*>?, dwSizeofUserData: UInt, pUserData: CValuesRef<*>?, hTokenImpersonateUser: CValuesRef<*>?, pfInvokeUI: CValuesRef<*>?, pdwSizeOfUserDataOut: CValuesRef<*>?, ppUserDataOut: CValuesRef<*>?, ppwszIdentity: CValuesRef<*>?, ppEapError: CValuesRef<*>?, ppvReserved: CValuesRef<*>?): UInt = memScoped { EapHostPeerGetIdentity(dwVersion, dwFlags, eapMethodType, dwSizeofConnectionData, pConnectionData?.getPointer(this), dwSizeofUserData, pUserData?.getPointer(this), hTokenImpersonateUser?.getPointer(this), pfInvokeUI?.getPointer(this), pdwSizeOfUserDataOut?.getPointer(this), ppUserDataOut?.getPointer(this), ppwszIdentity?.getPointer(this), ppEapError?.getPointer(this), ppvReserved?.getPointer(this)) }

fun EapHostPeerGetEncryptedPassword(dwSizeofPassword: UInt, szPassword: CPointer<*>?, ppszEncPassword: CPointer<*>?): UInt = proc(procs, 30, "eappprxy.dll", "EapHostPeerGetEncryptedPassword").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(dwSizeofPassword.toInt(), address(szPassword), address(ppszEncPassword)).toUInt()

fun EapHostPeerGetEncryptedPassword(dwSizeofPassword: UInt, szPassword: CValuesRef<*>?, ppszEncPassword: CValuesRef<*>?): UInt = memScoped { EapHostPeerGetEncryptedPassword(dwSizeofPassword, szPassword?.getPointer(this), ppszEncPassword?.getPointer(this)) }

fun EapHostPeerFreeRuntimeMemory(pData: CPointer<*>?): Unit = proc(procs, 31, "eappprxy.dll", "EapHostPeerFreeRuntimeMemory").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pData))

fun EapHostPeerFreeRuntimeMemory(pData: CValuesRef<*>?): Unit = memScoped { EapHostPeerFreeRuntimeMemory(pData?.getPointer(this)) }

class EAPHOST_AUTH_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var status: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var dwErrorCode: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwReasonCode: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias EAPHOST_AUTH_STATUS = Int

const val EapHostInvalidSession: Int = 0

const val EapHostAuthNotStarted: Int = 1

const val EapHostAuthIdentityExchange: Int = 2

const val EapHostAuthNegotiatingType: Int = 3

const val EapHostAuthInProgress: Int = 4

const val EapHostAuthSucceeded: Int = 5

const val EapHostAuthFailed: Int = 6

class EAPHOST_IDENTITY_UI_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    val eapMethodType: EAP_METHOD_TYPE get() = memberAt(0L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwSizeofConnectionData: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var pConnectionData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwSizeofUserData: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pUserData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var dwSizeofUserDataOut: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var pUserDataOut: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pwszIdentity: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var pEapError: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class EAPHOST_INTERACTIVE_UI_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var dwSizeofContextData: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pContextData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwSizeofInteractiveUIData: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pInteractiveUIData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pEapError: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class EAP_ATTRIBUTE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var eaType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var dwLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class EAP_ATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwNumberOfAttributes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pAttribs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias EAP_ATTRIBUTE_TYPE = Int

const val eatMinimum: Int = 0

const val eatUserName: Int = 1

const val eatUserPassword: Int = 2

const val eatMD5CHAPPassword: Int = 3

const val eatNASIPAddress: Int = 4

const val eatNASPort: Int = 5

const val eatServiceType: Int = 6

const val eatFramedProtocol: Int = 7

const val eatFramedIPAddress: Int = 8

const val eatFramedIPNetmask: Int = 9

const val eatFramedRouting: Int = 10

const val eatFilterId: Int = 11

const val eatFramedMTU: Int = 12

const val eatFramedCompression: Int = 13

const val eatLoginIPHost: Int = 14

const val eatLoginService: Int = 15

const val eatLoginTCPPort: Int = 16

const val eatUnassigned17: Int = 17

const val eatReplyMessage: Int = 18

const val eatCallbackNumber: Int = 19

const val eatCallbackId: Int = 20

const val eatUnassigned21: Int = 21

const val eatFramedRoute: Int = 22

const val eatFramedIPXNetwork: Int = 23

const val eatState: Int = 24

const val eatClass: Int = 25

const val eatVendorSpecific: Int = 26

const val eatSessionTimeout: Int = 27

const val eatIdleTimeout: Int = 28

const val eatTerminationAction: Int = 29

const val eatCalledStationId: Int = 30

const val eatCallingStationId: Int = 31

const val eatNASIdentifier: Int = 32

const val eatProxyState: Int = 33

const val eatLoginLATService: Int = 34

const val eatLoginLATNode: Int = 35

const val eatLoginLATGroup: Int = 36

const val eatFramedAppleTalkLink: Int = 37

const val eatFramedAppleTalkNetwork: Int = 38

const val eatFramedAppleTalkZone: Int = 39

const val eatAcctStatusType: Int = 40

const val eatAcctDelayTime: Int = 41

const val eatAcctInputOctets: Int = 42

const val eatAcctOutputOctets: Int = 43

const val eatAcctSessionId: Int = 44

const val eatAcctAuthentic: Int = 45

const val eatAcctSessionTime: Int = 46

const val eatAcctInputPackets: Int = 47

const val eatAcctOutputPackets: Int = 48

const val eatAcctTerminateCause: Int = 49

const val eatAcctMultiSessionId: Int = 50

const val eatAcctLinkCount: Int = 51

const val eatAcctEventTimeStamp: Int = 55

const val eatMD5CHAPChallenge: Int = 60

const val eatNASPortType: Int = 61

const val eatPortLimit: Int = 62

const val eatLoginLATPort: Int = 63

const val eatTunnelType: Int = 64

const val eatTunnelMediumType: Int = 65

const val eatTunnelClientEndpoint: Int = 66

const val eatTunnelServerEndpoint: Int = 67

const val eatARAPPassword: Int = 70

const val eatARAPFeatures: Int = 71

const val eatARAPZoneAccess: Int = 72

const val eatARAPSecurity: Int = 73

const val eatARAPSecurityData: Int = 74

const val eatPasswordRetry: Int = 75

const val eatPrompt: Int = 76

const val eatConnectInfo: Int = 77

const val eatConfigurationToken: Int = 78

const val eatEAPMessage: Int = 79

const val eatSignature: Int = 80

const val eatARAPChallengeResponse: Int = 84

const val eatAcctInterimInterval: Int = 85

const val eatNASIPv6Address: Int = 95

const val eatFramedInterfaceId: Int = 96

const val eatFramedIPv6Prefix: Int = 97

const val eatLoginIPv6Host: Int = 98

const val eatFramedIPv6Route: Int = 99

const val eatFramedIPv6Pool: Int = 100

const val eatARAPGuestLogon: Int = 8096

const val eatCertificateOID: Int = 8097

const val eatEAPConfiguration: Int = 8098

const val eatPEAPEmbeddedEAPTypeId: Int = 8099

const val eatPEAPFastRoamedSession: Int = 8100

const val eatFastRoamedSession: Int = 8100

const val eatEAPTLV: Int = 8102

const val eatCredentialsChanged: Int = 8103

const val eatInnerEapMethodType: Int = 8104

const val eatClearTextPassword: Int = 8107

const val eatQuarantineSoH: Int = 8150

const val eatCertificateThumbprint: Int = 8250

const val eatPeerId: Int = 9000

const val eatServerId: Int = 9001

const val eatMethodId: Int = 9002

const val eatEMSK: Int = 9003

const val eatSessionId: Int = 9004

const val eatReserved: Int = -1

class EAP_AUTHENTICATOR_METHOD_ROUTINES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var dwSizeInBytes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pEapType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var EapMethodAuthenticatorInitialize: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var EapMethodAuthenticatorBeginSession: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var EapMethodAuthenticatorUpdateInnerMethodParams: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var EapMethodAuthenticatorReceivePacket: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var EapMethodAuthenticatorSendPacket: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var EapMethodAuthenticatorGetAttributes: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
    var EapMethodAuthenticatorSetAttributes: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
    var EapMethodAuthenticatorGetResult: Long
        get() = memberAt<LongVar>(72L).value
        set(value) {
            memberAt<LongVar>(72L).value = value
        }
    var EapMethodAuthenticatorEndSession: Long
        get() = memberAt<LongVar>(80L).value
        set(value) {
            memberAt<LongVar>(80L).value = value
        }
    var EapMethodAuthenticatorShutdown: Long
        get() = memberAt<LongVar>(88L).value
        set(value) {
            memberAt<LongVar>(88L).value = value
        }
}

typealias EAP_AUTHENTICATOR_SEND_TIMEOUT = Int

const val EAP_AUTHENTICATOR_SEND_TIMEOUT_NONE: Int = 0

const val EAP_AUTHENTICATOR_SEND_TIMEOUT_BASIC: Int = 1

const val EAP_AUTHENTICATOR_SEND_TIMEOUT_INTERACTIVE: Int = 2

class EAP_CONFIG_INPUT_FIELD_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwNumberOfFields: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pFields: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class EAP_CONFIG_INPUT_FIELD_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Type: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var dwFlagProps: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pwszLabel: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwszData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwMinDataLength: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwMaxDataLength: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

typealias EAP_CONFIG_INPUT_FIELD_TYPE = Int

const val EapConfigInputUsername: Int = 0

const val EapConfigInputPassword: Int = 1

const val EapConfigInputNetworkUsername: Int = 2

const val EapConfigInputNetworkPassword: Int = 3

const val EapConfigInputPin: Int = 4

const val EapConfigInputPSK: Int = 5

const val EapConfigInputEdit: Int = 6

const val EapConfigSmartCardUsername: Int = 7

const val EapConfigSmartCardError: Int = 8

class EAP_CRED_EXPIRY_REQ(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val curCreds: EAP_CONFIG_INPUT_FIELD_ARRAY get() = memberAt(0L)
    val newCreds: EAP_CONFIG_INPUT_FIELD_ARRAY get() = memberAt(16L)
}

class EAP_ERROR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var dwWinError: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val type: EAP_METHOD_TYPE get() = memberAt(4L)
    var dwReasonCode: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val rootCauseGuid: GUID get() = memberAt(24L)
    val repairGuid: GUID get() = memberAt(40L)
    val helpLinkGuid: GUID get() = memberAt(56L)
    var pRootCauseString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pRepairString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class EAP_INTERACTIVE_UI_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwDataType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var cbUiData: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val pbUiData: EAP_UI_DATA_FORMAT get() = memberAt(16L)
}

typealias EAP_INTERACTIVE_UI_DATA_TYPE = Int

const val EapCredReq: Int = 0

const val EapCredResp: Int = 1

const val EapCredExpiryReq: Int = 2

const val EapCredExpiryResp: Int = 3

const val EapCredLogonReq: Int = 4

const val EapCredLogonResp: Int = 5

typealias EAP_METHOD_AUTHENTICATOR_RESPONSE_ACTION = Int

const val EAP_METHOD_AUTHENTICATOR_RESPONSE_DISCARD: Int = 0

const val EAP_METHOD_AUTHENTICATOR_RESPONSE_SEND: Int = 1

const val EAP_METHOD_AUTHENTICATOR_RESPONSE_RESULT: Int = 2

const val EAP_METHOD_AUTHENTICATOR_RESPONSE_RESPOND: Int = 3

const val EAP_METHOD_AUTHENTICATOR_RESPONSE_AUTHENTICATE: Int = 4

const val EAP_METHOD_AUTHENTICATOR_RESPONSE_HANDLE_IDENTITY: Int = 5

class EAP_METHOD_AUTHENTICATOR_RESULT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var fIsSuccess: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var dwFailureReason: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pAuthAttribs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class EAP_METHOD_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val eaptype: EAP_METHOD_TYPE get() = memberAt(0L)
    var pwszAuthorName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwszFriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var eapProperties: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pInnerMethodInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class EAP_METHOD_INFO_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwNumberOfMethods: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pEapMethods: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class EAP_METHOD_INFO_ARRAY_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwNumberOfMethods: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pEapMethods: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class EAP_METHOD_INFO_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val eaptype: EAP_METHOD_TYPE get() = memberAt(0L)
    var pwszAuthorName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwszFriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var eapProperties: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pInnerMethodInfoArray: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class EAP_METHOD_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var eapMethodPropertyType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var eapMethodPropertyValueType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val eapMethodPropertyValue: EAP_METHOD_PROPERTY_VALUE get() = memberAt(8L)
}

class EAP_METHOD_PROPERTY_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwNumberOfProperties: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pMethodProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias EAP_METHOD_PROPERTY_TYPE = Int

const val emptPropCipherSuiteNegotiation: Int = 0

const val emptPropMutualAuth: Int = 1

const val emptPropIntegrity: Int = 2

const val emptPropReplayProtection: Int = 3

const val emptPropConfidentiality: Int = 4

const val emptPropKeyDerivation: Int = 5

const val emptPropKeyStrength64: Int = 6

const val emptPropKeyStrength128: Int = 7

const val emptPropKeyStrength256: Int = 8

const val emptPropKeyStrength512: Int = 9

const val emptPropKeyStrength1024: Int = 10

const val emptPropDictionaryAttackResistance: Int = 11

const val emptPropFastReconnect: Int = 12

const val emptPropCryptoBinding: Int = 13

const val emptPropSessionIndependence: Int = 14

const val emptPropFragmentation: Int = 15

const val emptPropChannelBinding: Int = 16

const val emptPropNap: Int = 17

const val emptPropStandalone: Int = 18

const val emptPropMppeEncryption: Int = 19

const val emptPropTunnelMethod: Int = 20

const val emptPropSupportsConfig: Int = 21

const val emptPropCertifiedMethod: Int = 22

const val emptPropHiddenMethod: Int = 23

const val emptPropMachineAuth: Int = 24

const val emptPropUserAuth: Int = 25

const val emptPropIdentityPrivacy: Int = 26

const val emptPropMethodChaining: Int = 27

const val emptPropSharedStateEquivalence: Int = 28

const val emptLegacyMethodPropertyFlag: Int = 31

const val emptPropVendorSpecific: Int = 255

class EAP_METHOD_PROPERTY_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val empvBool: EAP_METHOD_PROPERTY_VALUE_BOOL get() = memberAt(0L)
    val empvDword: EAP_METHOD_PROPERTY_VALUE_DWORD get() = memberAt(0L)
    val empvString: EAP_METHOD_PROPERTY_VALUE_STRING get() = memberAt(0L)
}

class EAP_METHOD_PROPERTY_VALUE_BOOL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var value: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class EAP_METHOD_PROPERTY_VALUE_DWORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var value: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class EAP_METHOD_PROPERTY_VALUE_STRING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias EAP_METHOD_PROPERTY_VALUE_TYPE = Int

const val empvtBool: Int = 0

const val empvtDword: Int = 1

const val empvtString: Int = 2

class EAP_METHOD_TYPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val eapType: EAP_TYPE get() = memberAt(0L)
    var dwAuthorId: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class EAP_PEER_METHOD_ROUTINES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pEapType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var EapPeerInitialize: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var EapPeerGetIdentity: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var EapPeerBeginSession: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var EapPeerSetCredentials: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var EapPeerProcessRequestPacket: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var EapPeerGetResponsePacket: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
    var EapPeerGetResult: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
    var EapPeerGetUIContext: Long
        get() = memberAt<LongVar>(72L).value
        set(value) {
            memberAt<LongVar>(72L).value = value
        }
    var EapPeerSetUIContext: Long
        get() = memberAt<LongVar>(80L).value
        set(value) {
            memberAt<LongVar>(80L).value = value
        }
    var EapPeerGetResponseAttributes: Long
        get() = memberAt<LongVar>(88L).value
        set(value) {
            memberAt<LongVar>(88L).value = value
        }
    var EapPeerSetResponseAttributes: Long
        get() = memberAt<LongVar>(96L).value
        set(value) {
            memberAt<LongVar>(96L).value = value
        }
    var EapPeerEndSession: Long
        get() = memberAt<LongVar>(104L).value
        set(value) {
            memberAt<LongVar>(104L).value = value
        }
    var EapPeerShutdown: Long
        get() = memberAt<LongVar>(112L).value
        set(value) {
            memberAt<LongVar>(112L).value = value
        }
}

class EAP_TYPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var type: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var dwVendorId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwVendorType: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class EAP_UI_DATA_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var credData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var credExpiryData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var credLogonData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class EapCertificateCredential(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val certHash: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var password: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias EapCode = Int

const val EapCodeMinimum: Int = 1

const val EapCodeRequest: Int = 1

const val EapCodeResponse: Int = 2

const val EapCodeSuccess: Int = 3

const val EapCodeFailure: Int = 4

const val EapCodeMaximum: Int = 4

class EapCredential(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var credType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val credData: EapCredentialTypeData get() = memberAt(8L)
}

typealias EapCredentialType = Int

const val EAP_EMPTY_CREDENTIAL: Int = 0

const val EAP_USERNAME_PASSWORD_CREDENTIAL: Int = 1

const val EAP_WINLOGON_CREDENTIAL: Int = 2

const val EAP_CERTIFICATE_CREDENTIAL: Int = 3

const val EAP_SIM_CREDENTIAL: Int = 4

class EapCredentialTypeData(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val username_password: EapUsernamePasswordCredential get() = memberAt(0L)
    val certificate: EapCertificateCredential get() = memberAt(0L)
    val sim: EapSimCredential get() = memberAt(0L)
}

typealias EapHostPeerAuthParams = Int

const val EapHostPeerAuthStatus: Int = 1

const val EapHostPeerIdentity: Int = 2

const val EapHostPeerIdentityExtendedInfo: Int = 3

const val EapHostNapInfo: Int = 4

class EapHostPeerMethodResult(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var fIsSuccess: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var dwFailureReasonCode: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fSaveConnectionData: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var dwSizeofConnectionData: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var pConnectionData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var fSaveUserData: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var dwSizeofUserData: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var pUserData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pAttribArray: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var isolationState: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var pEapMethodInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pEapError: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

typealias EapHostPeerMethodResultReason = Int

const val EapHostPeerMethodResultAltSuccessReceived: Int = 1

const val EapHostPeerMethodResultTimeout: Int = 2

const val EapHostPeerMethodResultFromMethod: Int = 3

typealias EapHostPeerResponseAction = Int

const val EapHostPeerResponseDiscard: Int = 0

const val EapHostPeerResponseSend: Int = 1

const val EapHostPeerResponseResult: Int = 2

const val EapHostPeerResponseInvokeUi: Int = 3

const val EapHostPeerResponseRespond: Int = 4

const val EapHostPeerResponseStartAuthentication: Int = 5

const val EapHostPeerResponseNone: Int = 6

class EapPacket(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(5, 1)

    var Code: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Id: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val Length: CPointer<UByteVar> get() = arrayMemberAt(2L)
    val Data: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class EapPeerMethodOutput(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var action: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var fAllowNotifications: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

typealias EapPeerMethodResponseAction = Int

const val EapPeerMethodResponseActionDiscard: Int = 0

const val EapPeerMethodResponseActionSend: Int = 1

const val EapPeerMethodResponseActionResult: Int = 2

const val EapPeerMethodResponseActionInvokeUI: Int = 3

const val EapPeerMethodResponseActionRespond: Int = 4

const val EapPeerMethodResponseActionNone: Int = 5

class EapPeerMethodResult(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var fIsSuccess: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var dwFailureReasonCode: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fSaveConnectionData: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var dwSizeofConnectionData: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var pConnectionData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var fSaveUserData: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var dwSizeofUserData: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var pUserData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pAttribArray: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pEapError: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pNgcKerbTicket: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var fSaveToCredMan: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
}

typealias EapPeerMethodResultReason = Int

const val EapPeerMethodResultUnknown: Int = 1

const val EapPeerMethodResultSuccess: Int = 2

const val EapPeerMethodResultFailure: Int = 3

class EapSimCredential(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var iccID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class EapUsernamePasswordCredential(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var username: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var password: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

private fun abiIAccountingProviderConfig_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAccountingProviderConfig_4(self: COpaquePointer?, a0: ULong): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIAccountingProviderConfig_5(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: UInt, a3: ULong, a4: ULong): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), a2.toInt(), a3.toLong(), a4.toLong())

private fun abiIAccountingProviderConfig_6(self: COpaquePointer?, a0: ULong, a1: ULong, a2: ULong): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), a2.toLong())

private fun abiIAccountingProviderConfig_7(self: COpaquePointer?, a0: ULong, a1: ULong, a2: ULong): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), a2.toLong())

open class IAccountingProviderConfig(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pszMachineName: CPointer<*>?, puConnectionParam: CPointer<*>?): Int = checkHresult(abiIAccountingProviderConfig_3(ptr, pszMachineName, puConnectionParam))
    fun Initialize(pszMachineName: CValuesRef<*>?, puConnectionParam: CValuesRef<*>?): Int = memScoped { Initialize(pszMachineName?.getPointer(this), puConnectionParam?.getPointer(this)) }
    fun Uninitialize(uConnectionParam: ULong): Int = checkHresult(abiIAccountingProviderConfig_4(ptr, uConnectionParam))
    fun Configure(uConnectionParam: ULong, hWnd: CPointer<*>?, dwFlags: UInt, uReserved1: ULong, uReserved2: ULong): Int = checkHresult(abiIAccountingProviderConfig_5(ptr, uConnectionParam, hWnd, dwFlags, uReserved1, uReserved2))
    fun Configure(uConnectionParam: ULong, hWnd: CValuesRef<*>?, dwFlags: UInt, uReserved1: ULong, uReserved2: ULong): Int = memScoped { Configure(uConnectionParam, hWnd?.getPointer(this), dwFlags, uReserved1, uReserved2) }
    fun Activate(uConnectionParam: ULong, uReserved1: ULong, uReserved2: ULong): Int = checkHresult(abiIAccountingProviderConfig_6(ptr, uConnectionParam, uReserved1, uReserved2))
    fun Deactivate(uConnectionParam: ULong, uReserved1: ULong, uReserved2: ULong): Int = checkHresult(abiIAccountingProviderConfig_7(ptr, uConnectionParam, uReserved1, uReserved2))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x66a2db18u, 0xd706u, 0x11d0u, 0xa37b00c04fc9da04uL)
    }
}

interface IAccountingProviderConfigImpl {
    fun Initialize(pszMachineName: COpaquePointer?, puConnectionParam: COpaquePointer?): Int
    fun Uninitialize(uConnectionParam: ULong): Int
    fun Configure(uConnectionParam: ULong, hWnd: COpaquePointer?, dwFlags: UInt, uReserved1: ULong, uReserved2: ULong): Int
    fun Activate(uConnectionParam: ULong, uReserved1: ULong, uReserved2: ULong): Int
    fun Deactivate(uConnectionParam: ULong, uReserved1: ULong, uReserved2: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x66a2db18u, 0xd706u, 0x11d0u, 0xa37b00c04fc9da04uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x66a2db18u, 0xd706u, 0x11d0u, 0xa37b00c04fc9da04uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAccountingProviderConfigImpl).Initialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IAccountingProviderConfigImpl).Uninitialize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: ULong, a4: ULong -> implemented(self) { (it as IAccountingProviderConfigImpl).Configure(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: ULong -> implemented(self) { (it as IAccountingProviderConfigImpl).Activate(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: ULong -> implemented(self) { (it as IAccountingProviderConfigImpl).Deactivate(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIAuthenticationProviderConfig_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAuthenticationProviderConfig_4(self: COpaquePointer?, a0: ULong): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIAuthenticationProviderConfig_5(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: UInt, a3: ULong, a4: ULong): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), a2.toInt(), a3.toLong(), a4.toLong())

private fun abiIAuthenticationProviderConfig_6(self: COpaquePointer?, a0: ULong, a1: ULong, a2: ULong): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), a2.toLong())

private fun abiIAuthenticationProviderConfig_7(self: COpaquePointer?, a0: ULong, a1: ULong, a2: ULong): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), a2.toLong())

open class IAuthenticationProviderConfig(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pszMachineName: CPointer<*>?, puConnectionParam: CPointer<*>?): Int = checkHresult(abiIAuthenticationProviderConfig_3(ptr, pszMachineName, puConnectionParam))
    fun Initialize(pszMachineName: CValuesRef<*>?, puConnectionParam: CValuesRef<*>?): Int = memScoped { Initialize(pszMachineName?.getPointer(this), puConnectionParam?.getPointer(this)) }
    fun Uninitialize(uConnectionParam: ULong): Int = checkHresult(abiIAuthenticationProviderConfig_4(ptr, uConnectionParam))
    fun Configure(uConnectionParam: ULong, hWnd: CPointer<*>?, dwFlags: UInt, uReserved1: ULong, uReserved2: ULong): Int = checkHresult(abiIAuthenticationProviderConfig_5(ptr, uConnectionParam, hWnd, dwFlags, uReserved1, uReserved2))
    fun Configure(uConnectionParam: ULong, hWnd: CValuesRef<*>?, dwFlags: UInt, uReserved1: ULong, uReserved2: ULong): Int = memScoped { Configure(uConnectionParam, hWnd?.getPointer(this), dwFlags, uReserved1, uReserved2) }
    fun Activate(uConnectionParam: ULong, uReserved1: ULong, uReserved2: ULong): Int = checkHresult(abiIAuthenticationProviderConfig_6(ptr, uConnectionParam, uReserved1, uReserved2))
    fun Deactivate(uConnectionParam: ULong, uReserved1: ULong, uReserved2: ULong): Int = checkHresult(abiIAuthenticationProviderConfig_7(ptr, uConnectionParam, uReserved1, uReserved2))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x66a2db17u, 0xd706u, 0x11d0u, 0xa37b00c04fc9da04uL)
    }
}

interface IAuthenticationProviderConfigImpl {
    fun Initialize(pszMachineName: COpaquePointer?, puConnectionParam: COpaquePointer?): Int
    fun Uninitialize(uConnectionParam: ULong): Int
    fun Configure(uConnectionParam: ULong, hWnd: COpaquePointer?, dwFlags: UInt, uReserved1: ULong, uReserved2: ULong): Int
    fun Activate(uConnectionParam: ULong, uReserved1: ULong, uReserved2: ULong): Int
    fun Deactivate(uConnectionParam: ULong, uReserved1: ULong, uReserved2: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x66a2db17u, 0xd706u, 0x11d0u, 0xa37b00c04fc9da04uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x66a2db17u, 0xd706u, 0x11d0u, 0xa37b00c04fc9da04uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAuthenticationProviderConfigImpl).Initialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IAuthenticationProviderConfigImpl).Uninitialize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: ULong, a4: ULong -> implemented(self) { (it as IAuthenticationProviderConfigImpl).Configure(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: ULong -> implemented(self) { (it as IAuthenticationProviderConfigImpl).Activate(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: ULong -> implemented(self) { (it as IAuthenticationProviderConfigImpl).Deactivate(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIEAPProviderConfig_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIEAPProviderConfig_4(self: COpaquePointer?, a0: UInt, a1: ULong): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong())

private fun abiIEAPProviderConfig_5(self: COpaquePointer?, a0: UInt, a1: ULong, a2: CPointer<*>?, a3: ULong, a4: ULong): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), address(a2), a3.toLong(), a4.toLong())

private fun abiIEAPProviderConfig_6(self: COpaquePointer?, a0: UInt, a1: ULong, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), address(a2), a3.toInt(), address(a4), a5.toInt(), address(a6), address(a7))

private fun abiIEAPProviderConfig_7(self: COpaquePointer?, a0: UInt, a1: ULong, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?, a7: UInt, a8: CPointer<*>?, a9: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), address(a2), a3.toInt(), address(a4), a5.toInt(), address(a6), a7.toInt(), address(a8), address(a9))

open class IEAPProviderConfig(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pszMachineName: CPointer<*>?, dwEapTypeId: UInt, puConnectionParam: CPointer<*>?): Int = checkHresult(abiIEAPProviderConfig_3(ptr, pszMachineName, dwEapTypeId, puConnectionParam))
    fun Initialize(pszMachineName: CValuesRef<*>?, dwEapTypeId: UInt, puConnectionParam: CValuesRef<*>?): Int = memScoped { Initialize(pszMachineName?.getPointer(this), dwEapTypeId, puConnectionParam?.getPointer(this)) }
    fun Uninitialize(dwEapTypeId: UInt, uConnectionParam: ULong): Int = checkHresult(abiIEAPProviderConfig_4(ptr, dwEapTypeId, uConnectionParam))
    fun ServerInvokeConfigUI(dwEapTypeId: UInt, uConnectionParam: ULong, hWnd: CPointer<*>?, uReserved1: ULong, uReserved2: ULong): Int = checkHresult(abiIEAPProviderConfig_5(ptr, dwEapTypeId, uConnectionParam, hWnd, uReserved1, uReserved2))
    fun ServerInvokeConfigUI(dwEapTypeId: UInt, uConnectionParam: ULong, hWnd: CValuesRef<*>?, uReserved1: ULong, uReserved2: ULong): Int = memScoped { ServerInvokeConfigUI(dwEapTypeId, uConnectionParam, hWnd?.getPointer(this), uReserved1, uReserved2) }
    fun RouterInvokeConfigUI(dwEapTypeId: UInt, uConnectionParam: ULong, hwndParent: CPointer<*>?, dwFlags: UInt, pConnectionDataIn: CPointer<*>?, dwSizeOfConnectionDataIn: UInt, ppConnectionDataOut: CPointer<*>?, pdwSizeOfConnectionDataOut: CPointer<*>?): Int = checkHresult(abiIEAPProviderConfig_6(ptr, dwEapTypeId, uConnectionParam, hwndParent, dwFlags, pConnectionDataIn, dwSizeOfConnectionDataIn, ppConnectionDataOut, pdwSizeOfConnectionDataOut))
    fun RouterInvokeConfigUI(dwEapTypeId: UInt, uConnectionParam: ULong, hwndParent: CValuesRef<*>?, dwFlags: UInt, pConnectionDataIn: CValuesRef<*>?, dwSizeOfConnectionDataIn: UInt, ppConnectionDataOut: CValuesRef<*>?, pdwSizeOfConnectionDataOut: CValuesRef<*>?): Int = memScoped { RouterInvokeConfigUI(dwEapTypeId, uConnectionParam, hwndParent?.getPointer(this), dwFlags, pConnectionDataIn?.getPointer(this), dwSizeOfConnectionDataIn, ppConnectionDataOut?.getPointer(this), pdwSizeOfConnectionDataOut?.getPointer(this)) }
    fun RouterInvokeCredentialsUI(dwEapTypeId: UInt, uConnectionParam: ULong, hwndParent: CPointer<*>?, dwFlags: UInt, pConnectionDataIn: CPointer<*>?, dwSizeOfConnectionDataIn: UInt, pUserDataIn: CPointer<*>?, dwSizeOfUserDataIn: UInt, ppUserDataOut: CPointer<*>?, pdwSizeOfUserDataOut: CPointer<*>?): Int = checkHresult(abiIEAPProviderConfig_7(ptr, dwEapTypeId, uConnectionParam, hwndParent, dwFlags, pConnectionDataIn, dwSizeOfConnectionDataIn, pUserDataIn, dwSizeOfUserDataIn, ppUserDataOut, pdwSizeOfUserDataOut))
    fun RouterInvokeCredentialsUI(dwEapTypeId: UInt, uConnectionParam: ULong, hwndParent: CValuesRef<*>?, dwFlags: UInt, pConnectionDataIn: CValuesRef<*>?, dwSizeOfConnectionDataIn: UInt, pUserDataIn: CValuesRef<*>?, dwSizeOfUserDataIn: UInt, ppUserDataOut: CValuesRef<*>?, pdwSizeOfUserDataOut: CValuesRef<*>?): Int = memScoped { RouterInvokeCredentialsUI(dwEapTypeId, uConnectionParam, hwndParent?.getPointer(this), dwFlags, pConnectionDataIn?.getPointer(this), dwSizeOfConnectionDataIn, pUserDataIn?.getPointer(this), dwSizeOfUserDataIn, ppUserDataOut?.getPointer(this), pdwSizeOfUserDataOut?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x66a2db19u, 0xd706u, 0x11d0u, 0xa37b00c04fc9da04uL)
    }
}

interface IEAPProviderConfigImpl {
    fun Initialize(pszMachineName: COpaquePointer?, dwEapTypeId: UInt, puConnectionParam: COpaquePointer?): Int
    fun Uninitialize(dwEapTypeId: UInt, uConnectionParam: ULong): Int
    fun ServerInvokeConfigUI(dwEapTypeId: UInt, uConnectionParam: ULong, hWnd: COpaquePointer?, uReserved1: ULong, uReserved2: ULong): Int
    fun RouterInvokeConfigUI(dwEapTypeId: UInt, uConnectionParam: ULong, hwndParent: COpaquePointer?, dwFlags: UInt, pConnectionDataIn: COpaquePointer?, dwSizeOfConnectionDataIn: UInt, ppConnectionDataOut: COpaquePointer?, pdwSizeOfConnectionDataOut: COpaquePointer?): Int
    fun RouterInvokeCredentialsUI(dwEapTypeId: UInt, uConnectionParam: ULong, hwndParent: COpaquePointer?, dwFlags: UInt, pConnectionDataIn: COpaquePointer?, dwSizeOfConnectionDataIn: UInt, pUserDataIn: COpaquePointer?, dwSizeOfUserDataIn: UInt, ppUserDataOut: COpaquePointer?, pdwSizeOfUserDataOut: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x66a2db19u, 0xd706u, 0x11d0u, 0xa37b00c04fc9da04uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x66a2db19u, 0xd706u, 0x11d0u, 0xa37b00c04fc9da04uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IEAPProviderConfigImpl).Initialize(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong -> implemented(self) { (it as IEAPProviderConfigImpl).Uninitialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: COpaquePointer?, a3: ULong, a4: ULong -> implemented(self) { (it as IEAPProviderConfigImpl).ServerInvokeConfigUI(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IEAPProviderConfigImpl).RouterInvokeConfigUI(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: UInt, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as IEAPProviderConfigImpl).RouterInvokeCredentialsUI(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
            ))
        }
    }
}

private fun abiIEAPProviderConfig2_8(self: COpaquePointer?, a0: UInt, a1: ULong, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), address(a2), address(a3), a4.toInt(), address(a5), address(a6))

private fun abiIEAPProviderConfig2_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IEAPProviderConfig2(ptr: COpaquePointer) : IEAPProviderConfig(ptr) {
    fun ServerInvokeConfigUI2(dwEapTypeId: UInt, uConnectionParam: ULong, hWnd: CPointer<*>?, pConfigDataIn: CPointer<*>?, dwSizeOfConfigDataIn: UInt, ppConfigDataOut: CPointer<*>?, pdwSizeOfConfigDataOut: CPointer<*>?): Int = checkHresult(abiIEAPProviderConfig2_8(ptr, dwEapTypeId, uConnectionParam, hWnd, pConfigDataIn, dwSizeOfConfigDataIn, ppConfigDataOut, pdwSizeOfConfigDataOut))
    fun ServerInvokeConfigUI2(dwEapTypeId: UInt, uConnectionParam: ULong, hWnd: CValuesRef<*>?, pConfigDataIn: CValuesRef<*>?, dwSizeOfConfigDataIn: UInt, ppConfigDataOut: CValuesRef<*>?, pdwSizeOfConfigDataOut: CValuesRef<*>?): Int = memScoped { ServerInvokeConfigUI2(dwEapTypeId, uConnectionParam, hWnd?.getPointer(this), pConfigDataIn?.getPointer(this), dwSizeOfConfigDataIn, ppConfigDataOut?.getPointer(this), pdwSizeOfConfigDataOut?.getPointer(this)) }
    fun GetGlobalConfig(dwEapTypeId: UInt, ppConfigDataOut: CPointer<*>?, pdwSizeOfConfigDataOut: CPointer<*>?): Int = checkHresult(abiIEAPProviderConfig2_9(ptr, dwEapTypeId, ppConfigDataOut, pdwSizeOfConfigDataOut))
    fun GetGlobalConfig(dwEapTypeId: UInt, ppConfigDataOut: CValuesRef<*>?, pdwSizeOfConfigDataOut: CValuesRef<*>?): Int = memScoped { GetGlobalConfig(dwEapTypeId, ppConfigDataOut?.getPointer(this), pdwSizeOfConfigDataOut?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd565917au, 0x85c4u, 0x4466u, 0x856e671c3742ea9auL)
    }
}

interface IEAPProviderConfig2Impl : IEAPProviderConfigImpl {
    fun ServerInvokeConfigUI2(dwEapTypeId: UInt, uConnectionParam: ULong, hWnd: COpaquePointer?, pConfigDataIn: COpaquePointer?, dwSizeOfConfigDataIn: UInt, ppConfigDataOut: COpaquePointer?, pdwSizeOfConfigDataOut: COpaquePointer?): Int
    fun GetGlobalConfig(dwEapTypeId: UInt, ppConfigDataOut: COpaquePointer?, pdwSizeOfConfigDataOut: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd565917au, 0x85c4u, 0x4466u, 0x856e671c3742ea9auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd565917au, 0x85c4u, 0x4466u, 0x856e671c3742ea9auL), guidOf(0x66a2db19u, 0xd706u, 0x11d0u, 0xa37b00c04fc9da04uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IEAPProviderConfig2Impl).Initialize(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong -> implemented(self) { (it as IEAPProviderConfig2Impl).Uninitialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: COpaquePointer?, a3: ULong, a4: ULong -> implemented(self) { (it as IEAPProviderConfig2Impl).ServerInvokeConfigUI(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IEAPProviderConfig2Impl).RouterInvokeConfigUI(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: UInt, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as IEAPProviderConfig2Impl).RouterInvokeCredentialsUI(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IEAPProviderConfig2Impl).ServerInvokeConfigUI2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEAPProviderConfig2Impl).GetGlobalConfig(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIEAPProviderConfig3_10(self: COpaquePointer?, a0: UInt, a1: ULong, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?, a7: ULong): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), address(a2), address(a3), a4.toInt(), address(a5), address(a6), a7.toLong())

open class IEAPProviderConfig3(ptr: COpaquePointer) : IEAPProviderConfig2(ptr) {
    fun ServerInvokeCertificateConfigUI(dwEapTypeId: UInt, uConnectionParam: ULong, hWnd: CPointer<*>?, pConfigDataIn: CPointer<*>?, dwSizeOfConfigDataIn: UInt, ppConfigDataOut: CPointer<*>?, pdwSizeOfConfigDataOut: CPointer<*>?, uReserved: ULong): Int = checkHresult(abiIEAPProviderConfig3_10(ptr, dwEapTypeId, uConnectionParam, hWnd, pConfigDataIn, dwSizeOfConfigDataIn, ppConfigDataOut, pdwSizeOfConfigDataOut, uReserved))
    fun ServerInvokeCertificateConfigUI(dwEapTypeId: UInt, uConnectionParam: ULong, hWnd: CValuesRef<*>?, pConfigDataIn: CValuesRef<*>?, dwSizeOfConfigDataIn: UInt, ppConfigDataOut: CValuesRef<*>?, pdwSizeOfConfigDataOut: CValuesRef<*>?, uReserved: ULong): Int = memScoped { ServerInvokeCertificateConfigUI(dwEapTypeId, uConnectionParam, hWnd?.getPointer(this), pConfigDataIn?.getPointer(this), dwSizeOfConfigDataIn, ppConfigDataOut?.getPointer(this), pdwSizeOfConfigDataOut?.getPointer(this), uReserved) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb78ecd12u, 0x68bbu, 0x4f86u, 0x9bf08438dd3be982uL)
    }
}

interface IEAPProviderConfig3Impl : IEAPProviderConfig2Impl {
    fun ServerInvokeCertificateConfigUI(dwEapTypeId: UInt, uConnectionParam: ULong, hWnd: COpaquePointer?, pConfigDataIn: COpaquePointer?, dwSizeOfConfigDataIn: UInt, ppConfigDataOut: COpaquePointer?, pdwSizeOfConfigDataOut: COpaquePointer?, uReserved: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb78ecd12u, 0x68bbu, 0x4f86u, 0x9bf08438dd3be982uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb78ecd12u, 0x68bbu, 0x4f86u, 0x9bf08438dd3be982uL), guidOf(0xd565917au, 0x85c4u, 0x4466u, 0x856e671c3742ea9auL), guidOf(0x66a2db19u, 0xd706u, 0x11d0u, 0xa37b00c04fc9da04uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IEAPProviderConfig3Impl).Initialize(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong -> implemented(self) { (it as IEAPProviderConfig3Impl).Uninitialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: COpaquePointer?, a3: ULong, a4: ULong -> implemented(self) { (it as IEAPProviderConfig3Impl).ServerInvokeConfigUI(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IEAPProviderConfig3Impl).RouterInvokeConfigUI(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: UInt, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as IEAPProviderConfig3Impl).RouterInvokeCredentialsUI(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IEAPProviderConfig3Impl).ServerInvokeConfigUI2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEAPProviderConfig3Impl).GetGlobalConfig(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer?, a7: ULong -> implemented(self) { (it as IEAPProviderConfig3Impl).ServerInvokeCertificateConfigUI(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIRouterProtocolConfig_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: ULong): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), a4.toInt(), address(a5), a6.toLong())

private fun abiIRouterProtocolConfig_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: ULong): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), a4.toInt(), address(a5), a6.toLong())

open class IRouterProtocolConfig(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddProtocol(pszMachineName: CPointer<*>?, dwTransportId: UInt, dwProtocolId: UInt, hWnd: CPointer<*>?, dwFlags: UInt, pRouter: CPointer<*>?, uReserved1: ULong): Int = checkHresult(abiIRouterProtocolConfig_3(ptr, pszMachineName, dwTransportId, dwProtocolId, hWnd, dwFlags, pRouter, uReserved1))
    fun AddProtocol(pszMachineName: CValuesRef<*>?, dwTransportId: UInt, dwProtocolId: UInt, hWnd: CValuesRef<*>?, dwFlags: UInt, pRouter: CValuesRef<*>?, uReserved1: ULong): Int = memScoped { AddProtocol(pszMachineName?.getPointer(this), dwTransportId, dwProtocolId, hWnd?.getPointer(this), dwFlags, pRouter?.getPointer(this), uReserved1) }
    fun RemoveProtocol(pszMachineName: CPointer<*>?, dwTransportId: UInt, dwProtocolId: UInt, hWnd: CPointer<*>?, dwFlags: UInt, pRouter: CPointer<*>?, uReserved1: ULong): Int = checkHresult(abiIRouterProtocolConfig_4(ptr, pszMachineName, dwTransportId, dwProtocolId, hWnd, dwFlags, pRouter, uReserved1))
    fun RemoveProtocol(pszMachineName: CValuesRef<*>?, dwTransportId: UInt, dwProtocolId: UInt, hWnd: CValuesRef<*>?, dwFlags: UInt, pRouter: CValuesRef<*>?, uReserved1: ULong): Int = memScoped { RemoveProtocol(pszMachineName?.getPointer(this), dwTransportId, dwProtocolId, hWnd?.getPointer(this), dwFlags, pRouter?.getPointer(this), uReserved1) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x66a2db16u, 0xd706u, 0x11d0u, 0xa37b00c04fc9da04uL)
    }
}

interface IRouterProtocolConfigImpl {
    fun AddProtocol(pszMachineName: COpaquePointer?, dwTransportId: UInt, dwProtocolId: UInt, hWnd: COpaquePointer?, dwFlags: UInt, pRouter: COpaquePointer?, uReserved1: ULong): Int
    fun RemoveProtocol(pszMachineName: COpaquePointer?, dwTransportId: UInt, dwProtocolId: UInt, hWnd: COpaquePointer?, dwFlags: UInt, pRouter: COpaquePointer?, uReserved1: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x66a2db16u, 0xd706u, 0x11d0u, 0xa37b00c04fc9da04uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x66a2db16u, 0xd706u, 0x11d0u, 0xa37b00c04fc9da04uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: ULong -> implemented(self) { (it as IRouterProtocolConfigImpl).AddProtocol(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: ULong -> implemented(self) { (it as IRouterProtocolConfigImpl).RemoveProtocol(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

typealias ISOLATION_STATE = Int

const val ISOLATION_STATE_UNKNOWN: Int = 0

const val ISOLATION_STATE_NOT_RESTRICTED: Int = 1

const val ISOLATION_STATE_IN_PROBATION: Int = 2

const val ISOLATION_STATE_RESTRICTED_ACCESS: Int = 3

class LEGACY_IDENTITY_UI_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var eapType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwSizeofConnectionData: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pConnectionData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwSizeofUserData: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var pUserData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dwSizeofUserDataOut: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var pUserDataOut: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pwszIdentity: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
}

class LEGACY_INTERACTIVE_UI_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var eapType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwSizeofContextData: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pContextData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwSizeofInteractiveUIData: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pInteractiveUIData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class NgcTicketContext(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    val wszTicket: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var hKey: ULong
        get() = memberAt<ULongVar>(96L).value
        set(value) {
            memberAt<ULongVar>(96L).value = value
        }
    var hImpersonateToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
}

typealias PPP_EAP_ACTION = Int

const val EAPACTION_NoAction: Int = 0

const val EAPACTION_Authenticate: Int = 1

const val EAPACTION_Done: Int = 2

const val EAPACTION_SendAndDone: Int = 3

const val EAPACTION_Send: Int = 4

const val EAPACTION_SendWithTimeout: Int = 5

const val EAPACTION_SendWithTimeoutInteractive: Int = 6

const val EAPACTION_IndicateTLV: Int = 7

const val EAPACTION_IndicateIdentity: Int = 8

class PPP_EAP_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwSizeInBytes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwEapTypeId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var RasEapInitialize: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var RasEapBegin: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var RasEapEnd: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var RasEapMakeMessage: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
}

class PPP_EAP_INPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    var dwSizeInBytes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fAuthenticator: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var pwszIdentity: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwszPassword: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var bInitialId: UByte
        get() = memberAt<UByteVar>(32L).value
        set(value) {
            memberAt<UByteVar>(32L).value = value
        }
    var pUserAttributes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var fAuthenticationComplete: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var dwAuthResultCode: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var hTokenImpersonateUser: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var fSuccessPacketReceived: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var fDataReceivedFromInteractiveUI: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
    var pDataFromInteractiveUI: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var dwSizeOfDataFromInteractiveUI: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var pConnectionData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var dwSizeOfConnectionData: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var pUserData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var dwSizeOfUserData: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var hReserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    val guidConnectionId: GUID get() = memberAt(128L)
    var isVpn: Int
        get() = memberAt<IntVar>(144L).value
        set(value) {
            memberAt<IntVar>(144L).value = value
        }
}

class PPP_EAP_OUTPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var dwSizeInBytes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Action: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var dwAuthResultCode: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pUserAttributes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var fInvokeInteractiveUI: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var pUIContextData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dwSizeOfUIContextData: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var fSaveConnectionData: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var pConnectionData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var dwSizeOfConnectionData: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var fSaveUserData: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var pUserData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var dwSizeOfUserData: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var pNgcKerbTicket: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var fSaveToCredMan: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
}

class PPP_EAP_PACKET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(5, 1)

    var Code: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Id: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val Length: CPointer<UByteVar> get() = arrayMemberAt(2L)
    val Data: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class RAS_AUTH_ATTRIBUTE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var raaType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var dwLength: UInt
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

typealias RAS_AUTH_ATTRIBUTE_TYPE = Int

const val raatMinimum: Int = 0

const val raatUserName: Int = 1

const val raatUserPassword: Int = 2

const val raatMD5CHAPPassword: Int = 3

const val raatNASIPAddress: Int = 4

const val raatNASPort: Int = 5

const val raatServiceType: Int = 6

const val raatFramedProtocol: Int = 7

const val raatFramedIPAddress: Int = 8

const val raatFramedIPNetmask: Int = 9

const val raatFramedRouting: Int = 10

const val raatFilterId: Int = 11

const val raatFramedMTU: Int = 12

const val raatFramedCompression: Int = 13

const val raatLoginIPHost: Int = 14

const val raatLoginService: Int = 15

const val raatLoginTCPPort: Int = 16

const val raatUnassigned17: Int = 17

const val raatReplyMessage: Int = 18

const val raatCallbackNumber: Int = 19

const val raatCallbackId: Int = 20

const val raatUnassigned21: Int = 21

const val raatFramedRoute: Int = 22

const val raatFramedIPXNetwork: Int = 23

const val raatState: Int = 24

const val raatClass: Int = 25

const val raatVendorSpecific: Int = 26

const val raatSessionTimeout: Int = 27

const val raatIdleTimeout: Int = 28

const val raatTerminationAction: Int = 29

const val raatCalledStationId: Int = 30

const val raatCallingStationId: Int = 31

const val raatNASIdentifier: Int = 32

const val raatProxyState: Int = 33

const val raatLoginLATService: Int = 34

const val raatLoginLATNode: Int = 35

const val raatLoginLATGroup: Int = 36

const val raatFramedAppleTalkLink: Int = 37

const val raatFramedAppleTalkNetwork: Int = 38

const val raatFramedAppleTalkZone: Int = 39

const val raatAcctStatusType: Int = 40

const val raatAcctDelayTime: Int = 41

const val raatAcctInputOctets: Int = 42

const val raatAcctOutputOctets: Int = 43

const val raatAcctSessionId: Int = 44

const val raatAcctAuthentic: Int = 45

const val raatAcctSessionTime: Int = 46

const val raatAcctInputPackets: Int = 47

const val raatAcctOutputPackets: Int = 48

const val raatAcctTerminateCause: Int = 49

const val raatAcctMultiSessionId: Int = 50

const val raatAcctLinkCount: Int = 51

const val raatAcctEventTimeStamp: Int = 55

const val raatMD5CHAPChallenge: Int = 60

const val raatNASPortType: Int = 61

const val raatPortLimit: Int = 62

const val raatLoginLATPort: Int = 63

const val raatTunnelType: Int = 64

const val raatTunnelMediumType: Int = 65

const val raatTunnelClientEndpoint: Int = 66

const val raatTunnelServerEndpoint: Int = 67

const val raatARAPPassword: Int = 70

const val raatARAPFeatures: Int = 71

const val raatARAPZoneAccess: Int = 72

const val raatARAPSecurity: Int = 73

const val raatARAPSecurityData: Int = 74

const val raatPasswordRetry: Int = 75

const val raatPrompt: Int = 76

const val raatConnectInfo: Int = 77

const val raatConfigurationToken: Int = 78

const val raatEAPMessage: Int = 79

const val raatSignature: Int = 80

const val raatARAPChallengeResponse: Int = 84

const val raatAcctInterimInterval: Int = 85

const val raatNASIPv6Address: Int = 95

const val raatFramedInterfaceId: Int = 96

const val raatFramedIPv6Prefix: Int = 97

const val raatLoginIPv6Host: Int = 98

const val raatFramedIPv6Route: Int = 99

const val raatFramedIPv6Pool: Int = 100

const val raatARAPGuestLogon: Int = 8096

const val raatCertificateOID: Int = 8097

const val raatEAPConfiguration: Int = 8098

const val raatPEAPEmbeddedEAPTypeId: Int = 8099

const val raatInnerEAPTypeId: Int = 8099

const val raatPEAPFastRoamedSession: Int = 8100

const val raatFastRoamedSession: Int = 8100

const val raatEAPTLV: Int = 8102

const val raatCredentialsChanged: Int = 8103

const val raatCertificateThumbprint: Int = 8250

const val raatPeerId: Int = 9000

const val raatServerId: Int = 9001

const val raatMethodId: Int = 9002

const val raatEMSK: Int = 9003

const val raatSessionId: Int = 9004

const val raatReserved: Int = -1

