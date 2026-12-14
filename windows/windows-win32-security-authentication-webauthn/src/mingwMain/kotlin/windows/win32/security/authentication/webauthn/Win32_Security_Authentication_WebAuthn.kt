@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.security.authentication.webauthn

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(42)

typealias AUTHENTICATOR_STATE = Int

const val AuthenticatorState_Disabled: Int = 0

const val AuthenticatorState_Enabled: Int = 1

const val WEBAUTHN_API_VERSION_1: UInt = 0x1u

const val WEBAUTHN_API_VERSION_2: UInt = 0x2u

const val WEBAUTHN_API_VERSION_3: UInt = 0x3u

const val WEBAUTHN_API_VERSION_4: UInt = 0x4u

const val WEBAUTHN_API_VERSION_5: UInt = 0x5u

const val WEBAUTHN_API_VERSION_6: UInt = 0x6u

const val WEBAUTHN_API_VERSION_7: UInt = 0x7u

const val WEBAUTHN_API_VERSION_8: UInt = 0x8u

const val WEBAUTHN_API_VERSION_9: UInt = 0x9u

const val WEBAUTHN_API_CURRENT_VERSION: UInt = 0x9u

const val WEBAUTHN_RP_ENTITY_INFORMATION_VERSION_1: UInt = 0x1u

const val WEBAUTHN_RP_ENTITY_INFORMATION_CURRENT_VERSION: UInt = 0x1u

const val WEBAUTHN_MAX_USER_ID_LENGTH: UInt = 0x40u

const val WEBAUTHN_USER_ENTITY_INFORMATION_VERSION_1: UInt = 0x1u

const val WEBAUTHN_USER_ENTITY_INFORMATION_CURRENT_VERSION: UInt = 0x1u

const val WEBAUTHN_HASH_ALGORITHM_SHA_256: String = "SHA-256"

const val WEBAUTHN_HASH_ALGORITHM_SHA_384: String = "SHA-384"

const val WEBAUTHN_HASH_ALGORITHM_SHA_512: String = "SHA-512"

const val WEBAUTHN_CLIENT_DATA_CURRENT_VERSION: UInt = 0x1u

const val WEBAUTHN_CREDENTIAL_TYPE_PUBLIC_KEY: String = "public-key"

const val WEBAUTHN_COSE_ALGORITHM_ECDSA_P256_WITH_SHA256: Int = -7

const val WEBAUTHN_COSE_ALGORITHM_ECDSA_P384_WITH_SHA384: Int = -35

const val WEBAUTHN_COSE_ALGORITHM_ECDSA_P521_WITH_SHA512: Int = -36

const val WEBAUTHN_COSE_ALGORITHM_RSASSA_PKCS1_V1_5_WITH_SHA256: Int = -257

const val WEBAUTHN_COSE_ALGORITHM_RSASSA_PKCS1_V1_5_WITH_SHA384: Int = -258

const val WEBAUTHN_COSE_ALGORITHM_RSASSA_PKCS1_V1_5_WITH_SHA512: Int = -259

const val WEBAUTHN_COSE_ALGORITHM_RSA_PSS_WITH_SHA256: Int = -37

const val WEBAUTHN_COSE_ALGORITHM_RSA_PSS_WITH_SHA384: Int = -38

const val WEBAUTHN_COSE_ALGORITHM_RSA_PSS_WITH_SHA512: Int = -39

const val WEBAUTHN_COSE_CREDENTIAL_PARAMETER_CURRENT_VERSION: UInt = 0x1u

const val WEBAUTHN_CREDENTIAL_CURRENT_VERSION: UInt = 0x1u

const val WEBAUTHN_CTAP_TRANSPORT_USB: UInt = 0x1u

const val WEBAUTHN_CTAP_TRANSPORT_NFC: UInt = 0x2u

const val WEBAUTHN_CTAP_TRANSPORT_BLE: UInt = 0x4u

const val WEBAUTHN_CTAP_TRANSPORT_TEST: UInt = 0x8u

const val WEBAUTHN_CTAP_TRANSPORT_INTERNAL: UInt = 0x10u

const val WEBAUTHN_CTAP_TRANSPORT_HYBRID: UInt = 0x20u

const val WEBAUTHN_CTAP_TRANSPORT_SMART_CARD: UInt = 0x40u

const val WEBAUTHN_CTAP_TRANSPORT_FLAGS_MASK: UInt = 0x7fu

const val WEBAUTHN_CTAP_TRANSPORT_USB_STRING: String = "usb"

const val WEBAUTHN_CTAP_TRANSPORT_NFC_STRING: String = "nfc"

const val WEBAUTHN_CTAP_TRANSPORT_BLE_STRING: String = "ble"

const val WEBAUTHN_CTAP_TRANSPORT_SMART_CARD_STRING: String = "smart-card"

const val WEBAUTHN_CTAP_TRANSPORT_HYBRID_STRING: String = "hybrid"

const val WEBAUTHN_CTAP_TRANSPORT_INTERNAL_STRING: String = "internal"

const val WEBAUTHN_CREDENTIAL_EX_CURRENT_VERSION: UInt = 0x1u

const val CTAPCBOR_HYBRID_STORAGE_LINKED_DATA_VERSION_1: UInt = 0x1u

const val CTAPCBOR_HYBRID_STORAGE_LINKED_DATA_CURRENT_VERSION: UInt = 0x1u

const val WEBAUTHN_AUTHENTICATOR_DETAILS_OPTIONS_VERSION_1: UInt = 0x1u

const val WEBAUTHN_AUTHENTICATOR_DETAILS_OPTIONS_CURRENT_VERSION: UInt = 0x1u

const val WEBAUTHN_AUTHENTICATOR_DETAILS_VERSION_1: UInt = 0x1u

const val WEBAUTHN_AUTHENTICATOR_DETAILS_CURRENT_VERSION: UInt = 0x1u

const val WEBAUTHN_CREDENTIAL_DETAILS_VERSION_1: UInt = 0x1u

const val WEBAUTHN_CREDENTIAL_DETAILS_VERSION_2: UInt = 0x2u

const val WEBAUTHN_CREDENTIAL_DETAILS_VERSION_3: UInt = 0x3u

const val WEBAUTHN_CREDENTIAL_DETAILS_VERSION_4: UInt = 0x4u

const val WEBAUTHN_CREDENTIAL_DETAILS_CURRENT_VERSION: UInt = 0x4u

const val WEBAUTHN_GET_CREDENTIALS_OPTIONS_VERSION_1: UInt = 0x1u

const val WEBAUTHN_GET_CREDENTIALS_OPTIONS_CURRENT_VERSION: UInt = 0x1u

const val WEBAUTHN_CTAP_ONE_HMAC_SECRET_LENGTH: UInt = 0x20u

const val WEBAUTHN_EXTENSIONS_IDENTIFIER_HMAC_SECRET: String = "hmac-secret"

const val WEBAUTHN_USER_VERIFICATION_ANY: UInt = 0x0u

const val WEBAUTHN_USER_VERIFICATION_OPTIONAL: UInt = 0x1u

const val WEBAUTHN_USER_VERIFICATION_OPTIONAL_WITH_CREDENTIAL_ID_LIST: UInt = 0x2u

const val WEBAUTHN_USER_VERIFICATION_REQUIRED: UInt = 0x3u

const val WEBAUTHN_EXTENSIONS_IDENTIFIER_CRED_PROTECT: String = "credProtect"

const val WEBAUTHN_EXTENSIONS_IDENTIFIER_CRED_BLOB: String = "credBlob"

const val WEBAUTHN_EXTENSIONS_IDENTIFIER_MIN_PIN_LENGTH: String = "minPinLength"

const val WEBAUTHN_AUTHENTICATOR_ATTACHMENT_ANY: UInt = 0x0u

const val WEBAUTHN_AUTHENTICATOR_ATTACHMENT_PLATFORM: UInt = 0x1u

const val WEBAUTHN_AUTHENTICATOR_ATTACHMENT_CROSS_PLATFORM: UInt = 0x2u

const val WEBAUTHN_AUTHENTICATOR_ATTACHMENT_CROSS_PLATFORM_U2F_V2: UInt = 0x3u

const val WEBAUTHN_USER_VERIFICATION_REQUIREMENT_ANY: UInt = 0x0u

const val WEBAUTHN_USER_VERIFICATION_REQUIREMENT_REQUIRED: UInt = 0x1u

const val WEBAUTHN_USER_VERIFICATION_REQUIREMENT_PREFERRED: UInt = 0x2u

const val WEBAUTHN_USER_VERIFICATION_REQUIREMENT_DISCOURAGED: UInt = 0x3u

const val WEBAUTHN_ATTESTATION_CONVEYANCE_PREFERENCE_ANY: UInt = 0x0u

const val WEBAUTHN_ATTESTATION_CONVEYANCE_PREFERENCE_NONE: UInt = 0x1u

const val WEBAUTHN_ATTESTATION_CONVEYANCE_PREFERENCE_INDIRECT: UInt = 0x2u

const val WEBAUTHN_ATTESTATION_CONVEYANCE_PREFERENCE_DIRECT: UInt = 0x3u

const val WEBAUTHN_ENTERPRISE_ATTESTATION_NONE: UInt = 0x0u

const val WEBAUTHN_ENTERPRISE_ATTESTATION_VENDOR_FACILITATED: UInt = 0x1u

const val WEBAUTHN_ENTERPRISE_ATTESTATION_PLATFORM_MANAGED: UInt = 0x2u

const val WEBAUTHN_LARGE_BLOB_SUPPORT_NONE: UInt = 0x0u

const val WEBAUTHN_LARGE_BLOB_SUPPORT_REQUIRED: UInt = 0x1u

const val WEBAUTHN_LARGE_BLOB_SUPPORT_PREFERRED: UInt = 0x2u

const val WEBAUTHN_CREDENTIAL_HINT_SECURITY_KEY: String = "security-key"

const val WEBAUTHN_CREDENTIAL_HINT_CLIENT_DEVICE: String = "client-device"

const val WEBAUTHN_CREDENTIAL_HINT_HYBRID: String = "hybrid"

const val WEBAUTHN_AUTHENTICATOR_MAKE_CREDENTIAL_OPTIONS_VERSION_1: UInt = 0x1u

const val WEBAUTHN_AUTHENTICATOR_MAKE_CREDENTIAL_OPTIONS_VERSION_2: UInt = 0x2u

const val WEBAUTHN_AUTHENTICATOR_MAKE_CREDENTIAL_OPTIONS_VERSION_3: UInt = 0x3u

const val WEBAUTHN_AUTHENTICATOR_MAKE_CREDENTIAL_OPTIONS_VERSION_4: UInt = 0x4u

const val WEBAUTHN_AUTHENTICATOR_MAKE_CREDENTIAL_OPTIONS_VERSION_5: UInt = 0x5u

const val WEBAUTHN_AUTHENTICATOR_MAKE_CREDENTIAL_OPTIONS_VERSION_6: UInt = 0x6u

const val WEBAUTHN_AUTHENTICATOR_MAKE_CREDENTIAL_OPTIONS_VERSION_7: UInt = 0x7u

const val WEBAUTHN_AUTHENTICATOR_MAKE_CREDENTIAL_OPTIONS_VERSION_8: UInt = 0x8u

const val WEBAUTHN_AUTHENTICATOR_MAKE_CREDENTIAL_OPTIONS_VERSION_9: UInt = 0x9u

const val WEBAUTHN_AUTHENTICATOR_MAKE_CREDENTIAL_OPTIONS_CURRENT_VERSION: UInt = 0x9u

const val WEBAUTHN_CRED_LARGE_BLOB_OPERATION_NONE: UInt = 0x0u

const val WEBAUTHN_CRED_LARGE_BLOB_OPERATION_GET: UInt = 0x1u

const val WEBAUTHN_CRED_LARGE_BLOB_OPERATION_SET: UInt = 0x2u

const val WEBAUTHN_CRED_LARGE_BLOB_OPERATION_DELETE: UInt = 0x3u

const val WEBAUTHN_AUTHENTICATOR_GET_ASSERTION_OPTIONS_VERSION_1: UInt = 0x1u

const val WEBAUTHN_AUTHENTICATOR_GET_ASSERTION_OPTIONS_VERSION_2: UInt = 0x2u

const val WEBAUTHN_AUTHENTICATOR_GET_ASSERTION_OPTIONS_VERSION_3: UInt = 0x3u

const val WEBAUTHN_AUTHENTICATOR_GET_ASSERTION_OPTIONS_VERSION_4: UInt = 0x4u

const val WEBAUTHN_AUTHENTICATOR_GET_ASSERTION_OPTIONS_VERSION_5: UInt = 0x5u

const val WEBAUTHN_AUTHENTICATOR_GET_ASSERTION_OPTIONS_VERSION_6: UInt = 0x6u

const val WEBAUTHN_AUTHENTICATOR_GET_ASSERTION_OPTIONS_VERSION_7: UInt = 0x7u

const val WEBAUTHN_AUTHENTICATOR_GET_ASSERTION_OPTIONS_VERSION_8: UInt = 0x8u

const val WEBAUTHN_AUTHENTICATOR_GET_ASSERTION_OPTIONS_VERSION_9: UInt = 0x9u

const val WEBAUTHN_AUTHENTICATOR_GET_ASSERTION_OPTIONS_CURRENT_VERSION: UInt = 0x9u

const val WEBAUTHN_AUTHENTICATOR_HMAC_SECRET_VALUES_FLAG: UInt = 0x100000u

const val WEBAUTHN_ATTESTATION_DECODE_NONE: UInt = 0x0u

const val WEBAUTHN_ATTESTATION_DECODE_COMMON: UInt = 0x1u

const val WEBAUTHN_ATTESTATION_VER_TPM_2_0: String = "2.0"

const val WEBAUTHN_COMMON_ATTESTATION_CURRENT_VERSION: UInt = 0x1u

const val WEBAUTHN_ATTESTATION_TYPE_PACKED: String = "packed"

const val WEBAUTHN_ATTESTATION_TYPE_U2F: String = "fido-u2f"

const val WEBAUTHN_ATTESTATION_TYPE_TPM: String = "tpm"

const val WEBAUTHN_ATTESTATION_TYPE_NONE: String = "none"

const val WEBAUTHN_CREDENTIAL_ATTESTATION_VERSION_1: UInt = 0x1u

const val WEBAUTHN_CREDENTIAL_ATTESTATION_VERSION_2: UInt = 0x2u

const val WEBAUTHN_CREDENTIAL_ATTESTATION_VERSION_3: UInt = 0x3u

const val WEBAUTHN_CREDENTIAL_ATTESTATION_VERSION_4: UInt = 0x4u

const val WEBAUTHN_CREDENTIAL_ATTESTATION_VERSION_5: UInt = 0x5u

const val WEBAUTHN_CREDENTIAL_ATTESTATION_VERSION_6: UInt = 0x6u

const val WEBAUTHN_CREDENTIAL_ATTESTATION_VERSION_7: UInt = 0x7u

const val WEBAUTHN_CREDENTIAL_ATTESTATION_VERSION_8: UInt = 0x8u

const val WEBAUTHN_CREDENTIAL_ATTESTATION_CURRENT_VERSION: UInt = 0x8u

const val WEBAUTHN_CRED_LARGE_BLOB_STATUS_NONE: UInt = 0x0u

const val WEBAUTHN_CRED_LARGE_BLOB_STATUS_SUCCESS: UInt = 0x1u

const val WEBAUTHN_CRED_LARGE_BLOB_STATUS_NOT_SUPPORTED: UInt = 0x2u

const val WEBAUTHN_CRED_LARGE_BLOB_STATUS_INVALID_DATA: UInt = 0x3u

const val WEBAUTHN_CRED_LARGE_BLOB_STATUS_INVALID_PARAMETER: UInt = 0x4u

const val WEBAUTHN_CRED_LARGE_BLOB_STATUS_NOT_FOUND: UInt = 0x5u

const val WEBAUTHN_CRED_LARGE_BLOB_STATUS_MULTIPLE_CREDENTIALS: UInt = 0x6u

const val WEBAUTHN_CRED_LARGE_BLOB_STATUS_LACK_OF_SPACE: UInt = 0x7u

const val WEBAUTHN_CRED_LARGE_BLOB_STATUS_PLATFORM_ERROR: UInt = 0x8u

const val WEBAUTHN_CRED_LARGE_BLOB_STATUS_AUTHENTICATOR_ERROR: UInt = 0x9u

const val WEBAUTHN_ASSERTION_VERSION_1: UInt = 0x1u

const val WEBAUTHN_ASSERTION_VERSION_2: UInt = 0x2u

const val WEBAUTHN_ASSERTION_VERSION_3: UInt = 0x3u

const val WEBAUTHN_ASSERTION_VERSION_4: UInt = 0x4u

const val WEBAUTHN_ASSERTION_VERSION_5: UInt = 0x5u

const val WEBAUTHN_ASSERTION_VERSION_6: UInt = 0x6u

const val WEBAUTHN_ASSERTION_CURRENT_VERSION: UInt = 0x6u

const val EXPERIMENTAL_WEBAUTHN_CTAPCBOR_AUTHENTICATOR_OPTIONS_VERSION_1: UInt = 0x1u

const val EXPERIMENTAL_WEBAUTHN_CTAPCBOR_AUTHENTICATOR_OPTIONS_CURRENT_VERSION: UInt = 0x1u

const val EXPERIMENTAL_WEBAUTHN_CTAPCBOR_ECC_PUBLIC_KEY_VERSION_1: UInt = 0x1u

const val EXPERIMENTAL_WEBAUTHN_CTAPCBOR_ECC_PUBLIC_KEY_CURRENT_VERSION: UInt = 0x1u

const val EXPERIMENTAL_WEBAUTHN_CTAPCBOR_HMAC_SALT_EXTENSION_VERSION_1: UInt = 0x1u

const val EXPERIMENTAL_WEBAUTHN_CTAPCBOR_HMAC_SALT_EXTENSION_CURRENT_VERSION: UInt = 0x1u

const val EXPERIMENTAL_WEBAUTHN_CTAPCBOR_MAKE_CREDENTIAL_REQUEST_VERSION_1: UInt = 0x1u

const val EXPERIMENTAL_WEBAUTHN_CTAPCBOR_MAKE_CREDENTIAL_REQUEST_CURRENT_VERSION: UInt = 0x1u

const val EXPERIMENTAL_WEBAUTHN_CTAPCBOR_GET_ASSERTION_REQUEST_VERSION_1: UInt = 0x1u

const val EXPERIMENTAL_WEBAUTHN_CTAPCBOR_GET_ASSERTION_REQUEST_CURRENT_VERSION: UInt = 0x1u

const val WEBAUTHN_CTAPCBOR_AUTHENTICATOR_OPTIONS_VERSION_1: UInt = 0x1u

const val WEBAUTHN_CTAPCBOR_AUTHENTICATOR_OPTIONS_CURRENT_VERSION: UInt = 0x1u

const val WEBAUTHN_CTAPCBOR_ECC_PUBLIC_KEY_VERSION_1: UInt = 0x1u

const val WEBAUTHN_CTAPCBOR_ECC_PUBLIC_KEY_CURRENT_VERSION: UInt = 0x1u

const val WEBAUTHN_CTAPCBOR_HMAC_SALT_EXTENSION_VERSION_1: UInt = 0x1u

const val WEBAUTHN_CTAPCBOR_HMAC_SALT_EXTENSION_CURRENT_VERSION: UInt = 0x1u

const val WEBAUTHN_CTAPCBOR_MAKE_CREDENTIAL_REQUEST_VERSION_1: UInt = 0x1u

const val WEBAUTHN_CTAPCBOR_MAKE_CREDENTIAL_REQUEST_CURRENT_VERSION: UInt = 0x1u

const val WEBAUTHN_CTAPCBOR_GET_ASSERTION_REQUEST_VERSION_1: UInt = 0x1u

const val WEBAUTHN_CTAPCBOR_GET_ASSERTION_REQUEST_CURRENT_VERSION: UInt = 0x1u

fun WebAuthNGetApiVersionNumber(): UInt = proc(procs, 0, "webauthn.dll", "WebAuthNGetApiVersionNumber").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun WebAuthNIsUserVerifyingPlatformAuthenticatorAvailable(pbIsUserVerifyingPlatformAuthenticatorAvailable: CPointer<*>?): Int = proc(procs, 1, "webauthn.dll", "WebAuthNIsUserVerifyingPlatformAuthenticatorAvailable").toCPointer<CFunction<(Long) -> Int>>()!!(address(pbIsUserVerifyingPlatformAuthenticatorAvailable))

fun WebAuthNIsUserVerifyingPlatformAuthenticatorAvailable(pbIsUserVerifyingPlatformAuthenticatorAvailable: CValuesRef<*>?): Int = memScoped { WebAuthNIsUserVerifyingPlatformAuthenticatorAvailable(pbIsUserVerifyingPlatformAuthenticatorAvailable?.getPointer(this)) }

fun WebAuthNAuthenticatorMakeCredential(hWnd: CPointer<*>?, pRpInformation: CPointer<*>?, pUserInformation: CPointer<*>?, pPubKeyCredParams: CPointer<*>?, pWebAuthNClientData: CPointer<*>?, pWebAuthNMakeCredentialOptions: CPointer<*>?, ppWebAuthNCredentialAttestation: CPointer<*>?): Int = proc(procs, 2, "webauthn.dll", "WebAuthNAuthenticatorMakeCredential").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hWnd), address(pRpInformation), address(pUserInformation), address(pPubKeyCredParams), address(pWebAuthNClientData), address(pWebAuthNMakeCredentialOptions), address(ppWebAuthNCredentialAttestation))

fun WebAuthNAuthenticatorMakeCredential(hWnd: CValuesRef<*>?, pRpInformation: CValuesRef<*>?, pUserInformation: CValuesRef<*>?, pPubKeyCredParams: CValuesRef<*>?, pWebAuthNClientData: CValuesRef<*>?, pWebAuthNMakeCredentialOptions: CValuesRef<*>?, ppWebAuthNCredentialAttestation: CValuesRef<*>?): Int = memScoped { WebAuthNAuthenticatorMakeCredential(hWnd?.getPointer(this), pRpInformation?.getPointer(this), pUserInformation?.getPointer(this), pPubKeyCredParams?.getPointer(this), pWebAuthNClientData?.getPointer(this), pWebAuthNMakeCredentialOptions?.getPointer(this), ppWebAuthNCredentialAttestation?.getPointer(this)) }

fun WebAuthNAuthenticatorGetAssertion(hWnd: CPointer<*>?, pwszRpId: CPointer<*>?, pWebAuthNClientData: CPointer<*>?, pWebAuthNGetAssertionOptions: CPointer<*>?, ppWebAuthNAssertion: CPointer<*>?): Int = proc(procs, 3, "webauthn.dll", "WebAuthNAuthenticatorGetAssertion").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hWnd), address(pwszRpId), address(pWebAuthNClientData), address(pWebAuthNGetAssertionOptions), address(ppWebAuthNAssertion))

fun WebAuthNAuthenticatorGetAssertion(hWnd: CValuesRef<*>?, pwszRpId: CValuesRef<*>?, pWebAuthNClientData: CValuesRef<*>?, pWebAuthNGetAssertionOptions: CValuesRef<*>?, ppWebAuthNAssertion: CValuesRef<*>?): Int = memScoped { WebAuthNAuthenticatorGetAssertion(hWnd?.getPointer(this), pwszRpId?.getPointer(this), pWebAuthNClientData?.getPointer(this), pWebAuthNGetAssertionOptions?.getPointer(this), ppWebAuthNAssertion?.getPointer(this)) }

fun WebAuthNFreeCredentialAttestation(pWebAuthNCredentialAttestation: CPointer<*>?): Unit = proc(procs, 4, "webauthn.dll", "WebAuthNFreeCredentialAttestation").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pWebAuthNCredentialAttestation))

fun WebAuthNFreeCredentialAttestation(pWebAuthNCredentialAttestation: CValuesRef<*>?): Unit = memScoped { WebAuthNFreeCredentialAttestation(pWebAuthNCredentialAttestation?.getPointer(this)) }

fun WebAuthNFreeAssertion(pWebAuthNAssertion: CPointer<*>?): Unit = proc(procs, 5, "webauthn.dll", "WebAuthNFreeAssertion").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pWebAuthNAssertion))

fun WebAuthNFreeAssertion(pWebAuthNAssertion: CValuesRef<*>?): Unit = memScoped { WebAuthNFreeAssertion(pWebAuthNAssertion?.getPointer(this)) }

fun WebAuthNGetCancellationId(pCancellationId: CPointer<*>?): Int = proc(procs, 6, "webauthn.dll", "WebAuthNGetCancellationId").toCPointer<CFunction<(Long) -> Int>>()!!(address(pCancellationId))

fun WebAuthNGetCancellationId(pCancellationId: CValuesRef<*>?): Int = memScoped { WebAuthNGetCancellationId(pCancellationId?.getPointer(this)) }

fun WebAuthNCancelCurrentOperation(pCancellationId: CPointer<*>?): Int = proc(procs, 7, "webauthn.dll", "WebAuthNCancelCurrentOperation").toCPointer<CFunction<(Long) -> Int>>()!!(address(pCancellationId))

fun WebAuthNCancelCurrentOperation(pCancellationId: CValuesRef<*>?): Int = memScoped { WebAuthNCancelCurrentOperation(pCancellationId?.getPointer(this)) }

fun WebAuthNGetPlatformCredentialList(pGetCredentialsOptions: CPointer<*>?, ppCredentialDetailsList: CPointer<*>?): Int = proc(procs, 8, "webauthn.dll", "WebAuthNGetPlatformCredentialList").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pGetCredentialsOptions), address(ppCredentialDetailsList))

fun WebAuthNGetPlatformCredentialList(pGetCredentialsOptions: CValuesRef<*>?, ppCredentialDetailsList: CValuesRef<*>?): Int = memScoped { WebAuthNGetPlatformCredentialList(pGetCredentialsOptions?.getPointer(this), ppCredentialDetailsList?.getPointer(this)) }

fun WebAuthNFreePlatformCredentialList(pCredentialDetailsList: CPointer<*>?): Unit = proc(procs, 9, "webauthn.dll", "WebAuthNFreePlatformCredentialList").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pCredentialDetailsList))

fun WebAuthNFreePlatformCredentialList(pCredentialDetailsList: CValuesRef<*>?): Unit = memScoped { WebAuthNFreePlatformCredentialList(pCredentialDetailsList?.getPointer(this)) }

fun WebAuthNDeletePlatformCredential(cbCredentialId: UInt, pbCredentialId: CPointer<*>?): Int = proc(procs, 10, "webauthn.dll", "WebAuthNDeletePlatformCredential").toCPointer<CFunction<(Int, Long) -> Int>>()!!(cbCredentialId.toInt(), address(pbCredentialId))

fun WebAuthNDeletePlatformCredential(cbCredentialId: UInt, pbCredentialId: CValuesRef<*>?): Int = memScoped { WebAuthNDeletePlatformCredential(cbCredentialId, pbCredentialId?.getPointer(this)) }

fun WebAuthNGetAuthenticatorList(pWebAuthNGetAuthenticatorListOptions: CPointer<*>?, ppAuthenticatorDetailsList: CPointer<*>?): Int = proc(procs, 11, "webauthn.dll", "WebAuthNGetAuthenticatorList").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pWebAuthNGetAuthenticatorListOptions), address(ppAuthenticatorDetailsList))

fun WebAuthNGetAuthenticatorList(pWebAuthNGetAuthenticatorListOptions: CValuesRef<*>?, ppAuthenticatorDetailsList: CValuesRef<*>?): Int = memScoped { WebAuthNGetAuthenticatorList(pWebAuthNGetAuthenticatorListOptions?.getPointer(this), ppAuthenticatorDetailsList?.getPointer(this)) }

fun WebAuthNFreeAuthenticatorList(pAuthenticatorDetailsList: CPointer<*>?): Unit = proc(procs, 12, "webauthn.dll", "WebAuthNFreeAuthenticatorList").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pAuthenticatorDetailsList))

fun WebAuthNFreeAuthenticatorList(pAuthenticatorDetailsList: CValuesRef<*>?): Unit = memScoped { WebAuthNFreeAuthenticatorList(pAuthenticatorDetailsList?.getPointer(this)) }

fun WebAuthNGetErrorName(hr: Int): COpaquePointer? = proc(procs, 13, "webauthn.dll", "WebAuthNGetErrorName").toCPointer<CFunction<(Int) -> Long>>()!!(hr).toCPointer<COpaque>()

fun WebAuthNGetW3CExceptionDOMError(hr: Int): Int = proc(procs, 14, "webauthn.dll", "WebAuthNGetW3CExceptionDOMError").toCPointer<CFunction<(Int) -> Int>>()!!(hr)

fun WebAuthNPluginGetAuthenticatorState(rclsid: CPointer<*>?, pluginAuthenticatorState: CPointer<*>?): Int = proc(procs, 15, "webauthn.dll", "WebAuthNPluginGetAuthenticatorState").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(rclsid), address(pluginAuthenticatorState))

fun WebAuthNPluginGetAuthenticatorState(rclsid: CValuesRef<*>?, pluginAuthenticatorState: CValuesRef<*>?): Int = memScoped { WebAuthNPluginGetAuthenticatorState(rclsid?.getPointer(this), pluginAuthenticatorState?.getPointer(this)) }

fun WebAuthNPluginAddAuthenticator(pPluginAddAuthenticatorOptions: CPointer<*>?, ppPluginAddAuthenticatorResponse: CPointer<*>?): Int = proc(procs, 16, "webauthn.dll", "WebAuthNPluginAddAuthenticator").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pPluginAddAuthenticatorOptions), address(ppPluginAddAuthenticatorResponse))

fun WebAuthNPluginAddAuthenticator(pPluginAddAuthenticatorOptions: CValuesRef<*>?, ppPluginAddAuthenticatorResponse: CValuesRef<*>?): Int = memScoped { WebAuthNPluginAddAuthenticator(pPluginAddAuthenticatorOptions?.getPointer(this), ppPluginAddAuthenticatorResponse?.getPointer(this)) }

fun WebAuthNPluginAddAuthenticator2(pPluginAddAuthenticatorOptions: CPointer<*>?, ppPluginAddAuthenticatorResponse: CPointer<*>?): Int = proc(procs, 17, "webauthn.dll", "WebAuthNPluginAddAuthenticator2").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pPluginAddAuthenticatorOptions), address(ppPluginAddAuthenticatorResponse))

fun WebAuthNPluginAddAuthenticator2(pPluginAddAuthenticatorOptions: CValuesRef<*>?, ppPluginAddAuthenticatorResponse: CValuesRef<*>?): Int = memScoped { WebAuthNPluginAddAuthenticator2(pPluginAddAuthenticatorOptions?.getPointer(this), ppPluginAddAuthenticatorResponse?.getPointer(this)) }

fun WebAuthNPluginFreeAddAuthenticatorResponse(pPluginAddAuthenticatorResponse: CPointer<*>?): Unit = proc(procs, 18, "webauthn.dll", "WebAuthNPluginFreeAddAuthenticatorResponse").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pPluginAddAuthenticatorResponse))

fun WebAuthNPluginFreeAddAuthenticatorResponse(pPluginAddAuthenticatorResponse: CValuesRef<*>?): Unit = memScoped { WebAuthNPluginFreeAddAuthenticatorResponse(pPluginAddAuthenticatorResponse?.getPointer(this)) }

fun WebAuthNPluginRemoveAuthenticator(rclsid: CPointer<*>?): Int = proc(procs, 19, "webauthn.dll", "WebAuthNPluginRemoveAuthenticator").toCPointer<CFunction<(Long) -> Int>>()!!(address(rclsid))

fun WebAuthNPluginRemoveAuthenticator(rclsid: CValuesRef<*>?): Int = memScoped { WebAuthNPluginRemoveAuthenticator(rclsid?.getPointer(this)) }

fun WebAuthNPluginUpdateAuthenticatorDetails(pPluginUpdateAuthenticatorDetails: CPointer<*>?): Int = proc(procs, 20, "webauthn.dll", "WebAuthNPluginUpdateAuthenticatorDetails").toCPointer<CFunction<(Long) -> Int>>()!!(address(pPluginUpdateAuthenticatorDetails))

fun WebAuthNPluginUpdateAuthenticatorDetails(pPluginUpdateAuthenticatorDetails: CValuesRef<*>?): Int = memScoped { WebAuthNPluginUpdateAuthenticatorDetails(pPluginUpdateAuthenticatorDetails?.getPointer(this)) }

fun WebAuthNPluginUpdateAuthenticatorDetails2(pPluginUpdateAuthenticatorDetails: CPointer<*>?): Int = proc(procs, 21, "webauthn.dll", "WebAuthNPluginUpdateAuthenticatorDetails2").toCPointer<CFunction<(Long) -> Int>>()!!(address(pPluginUpdateAuthenticatorDetails))

fun WebAuthNPluginUpdateAuthenticatorDetails2(pPluginUpdateAuthenticatorDetails: CValuesRef<*>?): Int = memScoped { WebAuthNPluginUpdateAuthenticatorDetails2(pPluginUpdateAuthenticatorDetails?.getPointer(this)) }

fun WebAuthNPluginAuthenticatorAddCredentials(rclsid: CPointer<*>?, cCredentialDetails: UInt, pCredentialDetails: CPointer<*>?): Int = proc(procs, 22, "webauthn.dll", "WebAuthNPluginAuthenticatorAddCredentials").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(rclsid), cCredentialDetails.toInt(), address(pCredentialDetails))

fun WebAuthNPluginAuthenticatorAddCredentials(rclsid: CValuesRef<*>?, cCredentialDetails: UInt, pCredentialDetails: CValuesRef<*>?): Int = memScoped { WebAuthNPluginAuthenticatorAddCredentials(rclsid?.getPointer(this), cCredentialDetails, pCredentialDetails?.getPointer(this)) }

fun WebAuthNPluginAuthenticatorRemoveCredentials(rclsid: CPointer<*>?, cCredentialDetails: UInt, pCredentialDetails: CPointer<*>?): Int = proc(procs, 23, "webauthn.dll", "WebAuthNPluginAuthenticatorRemoveCredentials").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(rclsid), cCredentialDetails.toInt(), address(pCredentialDetails))

fun WebAuthNPluginAuthenticatorRemoveCredentials(rclsid: CValuesRef<*>?, cCredentialDetails: UInt, pCredentialDetails: CValuesRef<*>?): Int = memScoped { WebAuthNPluginAuthenticatorRemoveCredentials(rclsid?.getPointer(this), cCredentialDetails, pCredentialDetails?.getPointer(this)) }

fun WebAuthNPluginAuthenticatorRemoveAllCredentials(rclsid: CPointer<*>?): Int = proc(procs, 24, "webauthn.dll", "WebAuthNPluginAuthenticatorRemoveAllCredentials").toCPointer<CFunction<(Long) -> Int>>()!!(address(rclsid))

fun WebAuthNPluginAuthenticatorRemoveAllCredentials(rclsid: CValuesRef<*>?): Int = memScoped { WebAuthNPluginAuthenticatorRemoveAllCredentials(rclsid?.getPointer(this)) }

fun WebAuthNPluginAuthenticatorGetAllCredentials(rclsid: CPointer<*>?, pcCredentialDetails: CPointer<*>?, ppCredentialDetailsArray: CPointer<*>?): Int = proc(procs, 25, "webauthn.dll", "WebAuthNPluginAuthenticatorGetAllCredentials").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(rclsid), address(pcCredentialDetails), address(ppCredentialDetailsArray))

fun WebAuthNPluginAuthenticatorGetAllCredentials(rclsid: CValuesRef<*>?, pcCredentialDetails: CValuesRef<*>?, ppCredentialDetailsArray: CValuesRef<*>?): Int = memScoped { WebAuthNPluginAuthenticatorGetAllCredentials(rclsid?.getPointer(this), pcCredentialDetails?.getPointer(this), ppCredentialDetailsArray?.getPointer(this)) }

fun WebAuthNPluginAuthenticatorFreeCredentialDetailsArray(cCredentialDetails: UInt, pCredentialDetailsArray: CPointer<*>?): Unit = proc(procs, 26, "webauthn.dll", "WebAuthNPluginAuthenticatorFreeCredentialDetailsArray").toCPointer<CFunction<(Int, Long) -> Unit>>()!!(cCredentialDetails.toInt(), address(pCredentialDetailsArray))

fun WebAuthNPluginAuthenticatorFreeCredentialDetailsArray(cCredentialDetails: UInt, pCredentialDetailsArray: CValuesRef<*>?): Unit = memScoped { WebAuthNPluginAuthenticatorFreeCredentialDetailsArray(cCredentialDetails, pCredentialDetailsArray?.getPointer(this)) }

fun WebAuthNPluginPerformUserVerification(pPluginUserVerification: CPointer<*>?, pcbResponse: CPointer<*>?, ppbResponse: CPointer<*>?): Int = proc(procs, 27, "webauthn.dll", "WebAuthNPluginPerformUserVerification").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pPluginUserVerification), address(pcbResponse), address(ppbResponse))

fun WebAuthNPluginPerformUserVerification(pPluginUserVerification: CValuesRef<*>?, pcbResponse: CValuesRef<*>?, ppbResponse: CValuesRef<*>?): Int = memScoped { WebAuthNPluginPerformUserVerification(pPluginUserVerification?.getPointer(this), pcbResponse?.getPointer(this), ppbResponse?.getPointer(this)) }

fun WebAuthNPluginPerformUserVerification2(pPluginUserVerification: CPointer<*>?, pcbResponse: CPointer<*>?, ppbResponse: CPointer<*>?): Int = proc(procs, 28, "webauthn.dll", "WebAuthNPluginPerformUserVerification2").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pPluginUserVerification), address(pcbResponse), address(ppbResponse))

fun WebAuthNPluginPerformUserVerification2(pPluginUserVerification: CValuesRef<*>?, pcbResponse: CValuesRef<*>?, ppbResponse: CValuesRef<*>?): Int = memScoped { WebAuthNPluginPerformUserVerification2(pPluginUserVerification?.getPointer(this), pcbResponse?.getPointer(this), ppbResponse?.getPointer(this)) }

fun WebAuthNPluginFreeUserVerificationResponse(ppbResponse: CPointer<*>?): Unit = proc(procs, 29, "webauthn.dll", "WebAuthNPluginFreeUserVerificationResponse").toCPointer<CFunction<(Long) -> Unit>>()!!(address(ppbResponse))

fun WebAuthNPluginFreeUserVerificationResponse(ppbResponse: CValuesRef<*>?): Unit = memScoped { WebAuthNPluginFreeUserVerificationResponse(ppbResponse?.getPointer(this)) }

fun WebAuthNPluginGetUserVerificationCount(rclsid: CPointer<*>?, pdwVerificationCount: CPointer<*>?): Int = proc(procs, 30, "webauthn.dll", "WebAuthNPluginGetUserVerificationCount").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(rclsid), address(pdwVerificationCount))

fun WebAuthNPluginGetUserVerificationCount(rclsid: CValuesRef<*>?, pdwVerificationCount: CValuesRef<*>?): Int = memScoped { WebAuthNPluginGetUserVerificationCount(rclsid?.getPointer(this), pdwVerificationCount?.getPointer(this)) }

fun WebAuthNPluginGetUserVerificationPublicKey(rclsid: CPointer<*>?, pcbPublicKey: CPointer<*>?, ppbPublicKey: CPointer<*>?): Int = proc(procs, 31, "webauthn.dll", "WebAuthNPluginGetUserVerificationPublicKey").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(rclsid), address(pcbPublicKey), address(ppbPublicKey))

fun WebAuthNPluginGetUserVerificationPublicKey(rclsid: CValuesRef<*>?, pcbPublicKey: CValuesRef<*>?, ppbPublicKey: CValuesRef<*>?): Int = memScoped { WebAuthNPluginGetUserVerificationPublicKey(rclsid?.getPointer(this), pcbPublicKey?.getPointer(this), ppbPublicKey?.getPointer(this)) }

fun WebAuthNPluginGetOperationSigningPublicKey(rclsid: CPointer<*>?, pcbOpSignPubKey: CPointer<*>?, ppbOpSignPubKey: CPointer<*>?): Int = proc(procs, 32, "webauthn.dll", "WebAuthNPluginGetOperationSigningPublicKey").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(rclsid), address(pcbOpSignPubKey), address(ppbOpSignPubKey))

fun WebAuthNPluginGetOperationSigningPublicKey(rclsid: CValuesRef<*>?, pcbOpSignPubKey: CValuesRef<*>?, ppbOpSignPubKey: CValuesRef<*>?): Int = memScoped { WebAuthNPluginGetOperationSigningPublicKey(rclsid?.getPointer(this), pcbOpSignPubKey?.getPointer(this), ppbOpSignPubKey?.getPointer(this)) }

fun WebAuthNPluginFreePublicKeyResponse(pbOpSignPubKey: CPointer<*>?): Unit = proc(procs, 33, "webauthn.dll", "WebAuthNPluginFreePublicKeyResponse").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pbOpSignPubKey))

fun WebAuthNPluginFreePublicKeyResponse(pbOpSignPubKey: CValuesRef<*>?): Unit = memScoped { WebAuthNPluginFreePublicKeyResponse(pbOpSignPubKey?.getPointer(this)) }

fun WebAuthNEncodeMakeCredentialResponse(pCredentialAttestation: CPointer<*>?, pcbResp: CPointer<*>?, ppbResp: CPointer<*>?): Int = proc(procs, 34, "webauthn.dll", "WebAuthNEncodeMakeCredentialResponse").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pCredentialAttestation), address(pcbResp), address(ppbResp))

fun WebAuthNEncodeMakeCredentialResponse(pCredentialAttestation: CValuesRef<*>?, pcbResp: CValuesRef<*>?, ppbResp: CValuesRef<*>?): Int = memScoped { WebAuthNEncodeMakeCredentialResponse(pCredentialAttestation?.getPointer(this), pcbResp?.getPointer(this), ppbResp?.getPointer(this)) }

fun WebAuthNDecodeMakeCredentialRequest(cbEncoded: UInt, pbEncoded: CPointer<*>?, ppMakeCredentialRequest: CPointer<*>?): Int = proc(procs, 35, "webauthn.dll", "WebAuthNDecodeMakeCredentialRequest").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(cbEncoded.toInt(), address(pbEncoded), address(ppMakeCredentialRequest))

fun WebAuthNDecodeMakeCredentialRequest(cbEncoded: UInt, pbEncoded: CValuesRef<*>?, ppMakeCredentialRequest: CValuesRef<*>?): Int = memScoped { WebAuthNDecodeMakeCredentialRequest(cbEncoded, pbEncoded?.getPointer(this), ppMakeCredentialRequest?.getPointer(this)) }

fun WebAuthNFreeDecodedMakeCredentialRequest(pMakeCredentialRequest: CPointer<*>?): Unit = proc(procs, 36, "webauthn.dll", "WebAuthNFreeDecodedMakeCredentialRequest").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pMakeCredentialRequest))

fun WebAuthNFreeDecodedMakeCredentialRequest(pMakeCredentialRequest: CValuesRef<*>?): Unit = memScoped { WebAuthNFreeDecodedMakeCredentialRequest(pMakeCredentialRequest?.getPointer(this)) }

fun WebAuthNDecodeGetAssertionRequest(cbEncoded: UInt, pbEncoded: CPointer<*>?, ppGetAssertionRequest: CPointer<*>?): Int = proc(procs, 37, "webauthn.dll", "WebAuthNDecodeGetAssertionRequest").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(cbEncoded.toInt(), address(pbEncoded), address(ppGetAssertionRequest))

fun WebAuthNDecodeGetAssertionRequest(cbEncoded: UInt, pbEncoded: CValuesRef<*>?, ppGetAssertionRequest: CValuesRef<*>?): Int = memScoped { WebAuthNDecodeGetAssertionRequest(cbEncoded, pbEncoded?.getPointer(this), ppGetAssertionRequest?.getPointer(this)) }

fun WebAuthNFreeDecodedGetAssertionRequest(pGetAssertionRequest: CPointer<*>?): Unit = proc(procs, 38, "webauthn.dll", "WebAuthNFreeDecodedGetAssertionRequest").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pGetAssertionRequest))

fun WebAuthNFreeDecodedGetAssertionRequest(pGetAssertionRequest: CValuesRef<*>?): Unit = memScoped { WebAuthNFreeDecodedGetAssertionRequest(pGetAssertionRequest?.getPointer(this)) }

fun WebAuthNEncodeGetAssertionResponse(pGetAssertionResponse: CPointer<*>?, pcbResp: CPointer<*>?, ppbResp: CPointer<*>?): Int = proc(procs, 39, "webauthn.dll", "WebAuthNEncodeGetAssertionResponse").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pGetAssertionResponse), address(pcbResp), address(ppbResp))

fun WebAuthNEncodeGetAssertionResponse(pGetAssertionResponse: CValuesRef<*>?, pcbResp: CValuesRef<*>?, ppbResp: CValuesRef<*>?): Int = memScoped { WebAuthNEncodeGetAssertionResponse(pGetAssertionResponse?.getPointer(this), pcbResp?.getPointer(this), ppbResp?.getPointer(this)) }

fun WebAuthNPluginRegisterStatusChangeCallback(callback: CPointer<*>?, context: CPointer<*>?, rclsid: CPointer<*>?, pdwRegister: CPointer<*>?): Int = proc(procs, 40, "webauthn.dll", "WebAuthNPluginRegisterStatusChangeCallback").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(callback), address(context), address(rclsid), address(pdwRegister))

fun WebAuthNPluginRegisterStatusChangeCallback(callback: CValuesRef<*>?, context: CValuesRef<*>?, rclsid: CValuesRef<*>?, pdwRegister: CValuesRef<*>?): Int = memScoped { WebAuthNPluginRegisterStatusChangeCallback(callback?.getPointer(this), context?.getPointer(this), rclsid?.getPointer(this), pdwRegister?.getPointer(this)) }

fun WebAuthNPluginUnregisterStatusChangeCallback(pdwRegister: CPointer<*>?): Int = proc(procs, 41, "webauthn.dll", "WebAuthNPluginUnregisterStatusChangeCallback").toCPointer<CFunction<(Long) -> Int>>()!!(address(pdwRegister))

fun WebAuthNPluginUnregisterStatusChangeCallback(pdwRegister: CValuesRef<*>?): Int = memScoped { WebAuthNPluginUnregisterStatusChangeCallback(pdwRegister?.getPointer(this)) }

class CTAPCBOR_HYBRID_STORAGE_LINKED_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbContactId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pbContactId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbLinkId: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pbLinkId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cbLinkSecret: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pbLinkSecret: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var cbPublicKey: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var pbPublicKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pwszAuthenticatorName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var wEncodedTunnelServerDomain: UShort
        get() = memberAt<UShortVar>(72L).value
        set(value) {
            memberAt<UShortVar>(72L).value = value
        }
}

private fun abiEXPERIMENTAL_IPluginAuthenticator_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiEXPERIMENTAL_IPluginAuthenticator_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiEXPERIMENTAL_IPluginAuthenticator_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class EXPERIMENTAL_IPluginAuthenticator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EXPERIMENTAL_PluginMakeCredential(request: CPointer<*>?, response: CPointer<*>?): Int = checkHresult(abiEXPERIMENTAL_IPluginAuthenticator_3(ptr, request, response))
    fun EXPERIMENTAL_PluginMakeCredential(request: CValuesRef<*>?, response: CValuesRef<*>?): Int = memScoped { EXPERIMENTAL_PluginMakeCredential(request?.getPointer(this), response?.getPointer(this)) }
    fun EXPERIMENTAL_PluginGetAssertion(request: CPointer<*>?, response: CPointer<*>?): Int = checkHresult(abiEXPERIMENTAL_IPluginAuthenticator_4(ptr, request, response))
    fun EXPERIMENTAL_PluginGetAssertion(request: CValuesRef<*>?, response: CValuesRef<*>?): Int = memScoped { EXPERIMENTAL_PluginGetAssertion(request?.getPointer(this), response?.getPointer(this)) }
    fun EXPERIMENTAL_PluginCancelOperation(request: CPointer<*>?): Int = checkHresult(abiEXPERIMENTAL_IPluginAuthenticator_5(ptr, request))
    fun EXPERIMENTAL_PluginCancelOperation(request: CValuesRef<*>?): Int = memScoped { EXPERIMENTAL_PluginCancelOperation(request?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe6466e9au, 0xb2f3u, 0x47c5u, 0xb88d89bc14a8d998uL)
    }
}

interface EXPERIMENTAL_IPluginAuthenticatorImpl {
    fun EXPERIMENTAL_PluginMakeCredential(request: COpaquePointer?, response: COpaquePointer?): Int
    fun EXPERIMENTAL_PluginGetAssertion(request: COpaquePointer?, response: COpaquePointer?): Int
    fun EXPERIMENTAL_PluginCancelOperation(request: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe6466e9au, 0xb2f3u, 0x47c5u, 0xb88d89bc14a8d998uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe6466e9au, 0xb2f3u, 0x47c5u, 0xb88d89bc14a8d998uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as EXPERIMENTAL_IPluginAuthenticatorImpl).EXPERIMENTAL_PluginMakeCredential(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as EXPERIMENTAL_IPluginAuthenticatorImpl).EXPERIMENTAL_PluginGetAssertion(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as EXPERIMENTAL_IPluginAuthenticatorImpl).EXPERIMENTAL_PluginCancelOperation(a0) } },
            ))
        }
    }
}

typealias EXPERIMENTAL_PLUGIN_AUTHENTICATOR_STATE = Int

const val PluginAuthenticatorState_Unknown: Int = 0

const val PluginAuthenticatorState_Disabled: Int = 1

const val PluginAuthenticatorState_Enabled: Int = 2

class EXPERIMENTAL_WEBAUTHN_CTAPCBOR_AUTHENTICATOR_OPTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lUp: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var lUv: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var lRequireResidentKey: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

class EXPERIMENTAL_WEBAUTHN_CTAPCBOR_ECC_PUBLIC_KEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lKty: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var lAlg: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var lCrv: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var cbX: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pbX: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cbY: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pbY: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class EXPERIMENTAL_WEBAUTHN_CTAPCBOR_GET_ASSERTION_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(176, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pwszRpId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbRpId: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pbRpId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cbClientDataHash: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pbClientDataHash: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    val CredentialList: WEBAUTHN_CREDENTIAL_LIST get() = memberAt(48L)
    var cbCborExtensionsMap: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var pbCborExtensionsMap: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pAuthenticatorOptions: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var fEmptyPinAuth: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var cbPinAuth: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var pbPinAuth: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var pHmacSaltExtension: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var cbHmacSecretSaltValues: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var pbHmacSecretSaltValues: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var dwPinProtocol: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var lCredBlobExt: Int
        get() = memberAt<IntVar>(132L).value
        set(value) {
            memberAt<IntVar>(132L).value = value
        }
    var lLargeBlobKeyExt: Int
        get() = memberAt<IntVar>(136L).value
        set(value) {
            memberAt<IntVar>(136L).value = value
        }
    var dwCredLargeBlobOperation: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
    var cbCredLargeBlobCompressed: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    var pbCredLargeBlobCompressed: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var dwCredLargeBlobOriginalSize: UInt
        get() = memberAt<UIntVar>(160L).value
        set(value) {
            memberAt<UIntVar>(160L).value = value
        }
    var cbJsonExt: UInt
        get() = memberAt<UIntVar>(164L).value
        set(value) {
            memberAt<UIntVar>(164L).value = value
        }
    var pbJsonExt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
}

class EXPERIMENTAL_WEBAUTHN_CTAPCBOR_GET_ASSERTION_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(216, 8)

    val WebAuthNAssertion: WEBAUTHN_ASSERTION get() = memberAt(0L)
    var pUserInformation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
    var dwNumberOfCredentials: UInt
        get() = memberAt<UIntVar>(176L).value
        set(value) {
            memberAt<UIntVar>(176L).value = value
        }
    var lUserSelected: Int
        get() = memberAt<IntVar>(180L).value
        set(value) {
            memberAt<IntVar>(180L).value = value
        }
    var cbLargeBlobKey: UInt
        get() = memberAt<UIntVar>(184L).value
        set(value) {
            memberAt<UIntVar>(184L).value = value
        }
    var pbLargeBlobKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(192L).value
        set(value) {
            memberAt<COpaquePointerVar>(192L).value = value
        }
    var cbUnsignedExtensionOutputs: UInt
        get() = memberAt<UIntVar>(200L).value
        set(value) {
            memberAt<UIntVar>(200L).value = value
        }
    var pbUnsignedExtensionOutputs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(208L).value
        set(value) {
            memberAt<COpaquePointerVar>(208L).value = value
        }
}

class EXPERIMENTAL_WEBAUTHN_CTAPCBOR_HMAC_SALT_EXTENSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pKeyAgreement: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbEncryptedSalt: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pbEncryptedSalt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cbSaltAuth: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pbSaltAuth: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class EXPERIMENTAL_WEBAUTHN_CTAPCBOR_MAKE_CREDENTIAL_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(200, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbRpId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pbRpId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbClientDataHash: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pbClientDataHash: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pRpInformation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pUserInformation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    val WebAuthNCredentialParameters: WEBAUTHN_COSE_CREDENTIAL_PARAMETERS get() = memberAt(48L)
    val CredentialList: WEBAUTHN_CREDENTIAL_LIST get() = memberAt(64L)
    var cbCborExtensionsMap: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var pbCborExtensionsMap: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var pAuthenticatorOptions: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var fEmptyPinAuth: Int
        get() = memberAt<IntVar>(104L).value
        set(value) {
            memberAt<IntVar>(104L).value = value
        }
    var cbPinAuth: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var pbPinAuth: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var lHmacSecretExt: Int
        get() = memberAt<IntVar>(120L).value
        set(value) {
            memberAt<IntVar>(120L).value = value
        }
    var pHmacSecretMcExtension: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var lPrfExt: Int
        get() = memberAt<IntVar>(136L).value
        set(value) {
            memberAt<IntVar>(136L).value = value
        }
    var cbHmacSecretSaltValues: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
    var pbHmacSecretSaltValues: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var dwCredProtect: UInt
        get() = memberAt<UIntVar>(152L).value
        set(value) {
            memberAt<UIntVar>(152L).value = value
        }
    var dwPinProtocol: UInt
        get() = memberAt<UIntVar>(156L).value
        set(value) {
            memberAt<UIntVar>(156L).value = value
        }
    var dwEnterpriseAttestation: UInt
        get() = memberAt<UIntVar>(160L).value
        set(value) {
            memberAt<UIntVar>(160L).value = value
        }
    var cbCredBlobExt: UInt
        get() = memberAt<UIntVar>(164L).value
        set(value) {
            memberAt<UIntVar>(164L).value = value
        }
    var pbCredBlobExt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
    var lLargeBlobKeyExt: Int
        get() = memberAt<IntVar>(176L).value
        set(value) {
            memberAt<IntVar>(176L).value = value
        }
    var dwLargeBlobSupport: UInt
        get() = memberAt<UIntVar>(180L).value
        set(value) {
            memberAt<UIntVar>(180L).value = value
        }
    var lMinPinLengthExt: Int
        get() = memberAt<IntVar>(184L).value
        set(value) {
            memberAt<IntVar>(184L).value = value
        }
    var cbJsonExt: UInt
        get() = memberAt<UIntVar>(188L).value
        set(value) {
            memberAt<UIntVar>(188L).value = value
        }
    var pbJsonExt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(192L).value
        set(value) {
            memberAt<COpaquePointerVar>(192L).value = value
        }
}

class EXPERIMENTAL_WEBAUTHN_PLUGIN_ADD_AUTHENTICATOR_OPTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var pwszAuthenticatorName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pwszPluginClsId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwszPluginRpId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwszLightThemeLogo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pwszDarkThemeLogo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cbAuthenticatorInfo: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var pbAuthenticatorInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class EXPERIMENTAL_WEBAUTHN_PLUGIN_ADD_AUTHENTICATOR_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbOpSignPubKey: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbOpSignPubKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class EXPERIMENTAL_WEBAUTHN_PLUGIN_CANCEL_OPERATION_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val transactionId: GUID get() = memberAt(0L)
    var cbRequestSignature: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pbRequestSignature: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class EXPERIMENTAL_WEBAUTHN_PLUGIN_CREDENTIAL_DETAILS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var cbCredentialId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbCredentialId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwszRpId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwszRpName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cbUserId: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pbUserId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pwszUserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pwszUserDisplayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class EXPERIMENTAL_WEBAUTHN_PLUGIN_CREDENTIAL_DETAILS_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pwszPluginClsId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var cCredentialDetails: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pCredentialDetails: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class EXPERIMENTAL_WEBAUTHN_PLUGIN_OPERATION_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var hWnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val transactionId: GUID get() = memberAt(8L)
    var cbRequestSignature: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var pbRequestSignature: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cbEncodedRequest: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var pbEncodedRequest: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class EXPERIMENTAL_WEBAUTHN_PLUGIN_OPERATION_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbEncodedResponse: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbEncodedResponse: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class EXPERIMENTAL_WEBAUTHN_PLUGIN_PERFORM_UV(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var hwnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var transactionId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var type: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var pwszUsername: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pwszContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

typealias EXPERIMENTAL_WEBAUTHN_PLUGIN_PERFORM_UV_OPERATION_TYPE = Int

const val PerformUv: Int = 1

const val GetUvCount: Int = 2

const val GetPubKey: Int = 3

class EXPERIMENTAL_WEBAUTHN_PLUGIN_PERFORM_UV_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbResponse: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbResponse: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class EXPERIMENTAL_WEBAUTHN_PLUGIN_UPDATE_AUTHENTICATOR_DETAILS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var pwszAuthenticatorName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pwszPluginClsId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwszNewPluginClsId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwszLightThemeLogo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pwszDarkThemeLogo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cbAuthenticatorInfo: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var pbAuthenticatorInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

private fun abiIPluginAuthenticator_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPluginAuthenticator_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPluginAuthenticator_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPluginAuthenticator_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPluginAuthenticator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun MakeCredential(request: CPointer<*>?, response: CPointer<*>?): Int = checkHresult(abiIPluginAuthenticator_3(ptr, request, response))
    fun MakeCredential(request: CValuesRef<*>?, response: CValuesRef<*>?): Int = memScoped { MakeCredential(request?.getPointer(this), response?.getPointer(this)) }
    fun GetAssertion(request: CPointer<*>?, response: CPointer<*>?): Int = checkHresult(abiIPluginAuthenticator_4(ptr, request, response))
    fun GetAssertion(request: CValuesRef<*>?, response: CValuesRef<*>?): Int = memScoped { GetAssertion(request?.getPointer(this), response?.getPointer(this)) }
    fun CancelOperation(request: CPointer<*>?): Int = checkHresult(abiIPluginAuthenticator_5(ptr, request))
    fun CancelOperation(request: CValuesRef<*>?): Int = memScoped { CancelOperation(request?.getPointer(this)) }
    fun GetLockStatus(lockStatus: CPointer<*>?): Int = checkHresult(abiIPluginAuthenticator_6(ptr, lockStatus))
    fun GetLockStatus(lockStatus: CValuesRef<*>?): Int = memScoped { GetLockStatus(lockStatus?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd26bcf6fu, 0xb54cu, 0x43ffu, 0x9f06d5bf148625f7uL)
    }
}

interface IPluginAuthenticatorImpl {
    fun MakeCredential(request: COpaquePointer?, response: COpaquePointer?): Int
    fun GetAssertion(request: COpaquePointer?, response: COpaquePointer?): Int
    fun CancelOperation(request: COpaquePointer?): Int
    fun GetLockStatus(lockStatus: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd26bcf6fu, 0xb54cu, 0x43ffu, 0x9f06d5bf148625f7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd26bcf6fu, 0xb54cu, 0x43ffu, 0x9f06d5bf148625f7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPluginAuthenticatorImpl).MakeCredential(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPluginAuthenticatorImpl).GetAssertion(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPluginAuthenticatorImpl).CancelOperation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPluginAuthenticatorImpl).GetLockStatus(a0) } },
            ))
        }
    }
}

typealias PLUGIN_LOCK_STATUS = Int

const val PluginLocked: Int = 0

const val PluginUnlocked: Int = 1

class WEBAUTHN_ASSERTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(168, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbAuthenticatorData: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pbAuthenticatorData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbSignature: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pbSignature: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val Credential: WEBAUTHN_CREDENTIAL get() = memberAt(32L)
    var cbUserId: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var pbUserId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    val Extensions: WEBAUTHN_EXTENSIONS get() = memberAt(72L)
    var cbCredLargeBlob: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var pbCredLargeBlob: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var dwCredLargeBlobStatus: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var pHmacSecret: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var dwUsedTransport: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var cbUnsignedExtensionOutputs: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
    var pbUnsignedExtensionOutputs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var cbClientDataJSON: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var pbClientDataJSON: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var cbAuthenticationResponseJSON: UInt
        get() = memberAt<UIntVar>(152L).value
        set(value) {
            memberAt<UIntVar>(152L).value = value
        }
    var pbAuthenticationResponseJSON: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
}

class WEBAUTHN_AUTHENTICATOR_DETAILS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbAuthenticatorId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pbAuthenticatorId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwszAuthenticatorName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cbAuthenticatorLogo: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var pbAuthenticatorLogo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var bLocked: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
}

class WEBAUTHN_AUTHENTICATOR_DETAILS_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cAuthenticatorDetails: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ppAuthenticatorDetails: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WEBAUTHN_AUTHENTICATOR_DETAILS_OPTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class WEBAUTHN_AUTHENTICATOR_GET_ASSERTION_OPTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(200, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwTimeoutMilliseconds: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val CredentialList: WEBAUTHN_CREDENTIALS get() = memberAt(8L)
    val Extensions: WEBAUTHN_EXTENSIONS get() = memberAt(24L)
    var dwAuthenticatorAttachment: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwUserVerificationRequirement: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var pwszU2fAppId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pbU2fAppId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pCancellationId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pAllowCredentialList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var dwCredLargeBlobOperation: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var cbCredLargeBlob: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var pbCredLargeBlob: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var pHmacSecretSaltValues: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var bBrowserInPrivateMode: Int
        get() = memberAt<IntVar>(112L).value
        set(value) {
            memberAt<IntVar>(112L).value = value
        }
    var pLinkedDevice: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var bAutoFill: Int
        get() = memberAt<IntVar>(128L).value
        set(value) {
            memberAt<IntVar>(128L).value = value
        }
    var cbJsonExt: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var pbJsonExt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var cCredentialHints: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    var ppwszCredentialHints: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var pwszRemoteWebOrigin: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
    var cbPublicKeyCredentialRequestOptionsJSON: UInt
        get() = memberAt<UIntVar>(168L).value
        set(value) {
            memberAt<UIntVar>(168L).value = value
        }
    var pbPublicKeyCredentialRequestOptionsJSON: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(176L).value
        set(value) {
            memberAt<COpaquePointerVar>(176L).value = value
        }
    var cbAuthenticatorId: UInt
        get() = memberAt<UIntVar>(184L).value
        set(value) {
            memberAt<UIntVar>(184L).value = value
        }
    var pbAuthenticatorId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(192L).value
        set(value) {
            memberAt<COpaquePointerVar>(192L).value = value
        }
}

class WEBAUTHN_AUTHENTICATOR_MAKE_CREDENTIAL_OPTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(200, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwTimeoutMilliseconds: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val CredentialList: WEBAUTHN_CREDENTIALS get() = memberAt(8L)
    val Extensions: WEBAUTHN_EXTENSIONS get() = memberAt(24L)
    var dwAuthenticatorAttachment: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var bRequireResidentKey: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var dwUserVerificationRequirement: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwAttestationConveyancePreference: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var pCancellationId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pExcludeCredentialList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var dwEnterpriseAttestation: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var dwLargeBlobSupport: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var bPreferResidentKey: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var bBrowserInPrivateMode: Int
        get() = memberAt<IntVar>(92L).value
        set(value) {
            memberAt<IntVar>(92L).value = value
        }
    var bEnablePrf: Int
        get() = memberAt<IntVar>(96L).value
        set(value) {
            memberAt<IntVar>(96L).value = value
        }
    var pLinkedDevice: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var cbJsonExt: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var pbJsonExt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var pPRFGlobalEval: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var cCredentialHints: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var ppwszCredentialHints: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var bThirdPartyPayment: Int
        get() = memberAt<IntVar>(152L).value
        set(value) {
            memberAt<IntVar>(152L).value = value
        }
    var pwszRemoteWebOrigin: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
    var cbPublicKeyCredentialCreationOptionsJSON: UInt
        get() = memberAt<UIntVar>(168L).value
        set(value) {
            memberAt<UIntVar>(168L).value = value
        }
    var pbPublicKeyCredentialCreationOptionsJSON: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(176L).value
        set(value) {
            memberAt<COpaquePointerVar>(176L).value = value
        }
    var cbAuthenticatorId: UInt
        get() = memberAt<UIntVar>(184L).value
        set(value) {
            memberAt<UIntVar>(184L).value = value
        }
    var pbAuthenticatorId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(192L).value
        set(value) {
            memberAt<COpaquePointerVar>(192L).value = value
        }
}

class WEBAUTHN_CLIENT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbClientDataJSON: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pbClientDataJSON: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwszHashAlgId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class WEBAUTHN_COMMON_ATTESTATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pwszAlg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lAlg: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var cbSignature: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var pbSignature: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cX5c: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pX5c: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pwszVer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var cbCertInfo: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var pbCertInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var cbPubArea: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var pbPubArea: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class WEBAUTHN_COSE_CREDENTIAL_PARAMETER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pwszCredentialType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lAlg: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class WEBAUTHN_COSE_CREDENTIAL_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cCredentialParameters: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pCredentialParameters: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WEBAUTHN_CREDENTIAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pbId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwszCredentialType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class WEBAUTHN_CREDENTIALS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cCredentials: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pCredentials: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WEBAUTHN_CREDENTIAL_ATTESTATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(192, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pwszFormatType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbAuthenticatorData: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pbAuthenticatorData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cbAttestation: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pbAttestation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var dwAttestationDecodeType: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var pvAttestationDecode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var cbAttestationObject: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var pbAttestationObject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var cbCredentialId: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var pbCredentialId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    val Extensions: WEBAUTHN_EXTENSIONS get() = memberAt(96L)
    var dwUsedTransport: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var bEpAtt: Int
        get() = memberAt<IntVar>(116L).value
        set(value) {
            memberAt<IntVar>(116L).value = value
        }
    var bLargeBlobSupported: Int
        get() = memberAt<IntVar>(120L).value
        set(value) {
            memberAt<IntVar>(120L).value = value
        }
    var bResidentKey: Int
        get() = memberAt<IntVar>(124L).value
        set(value) {
            memberAt<IntVar>(124L).value = value
        }
    var bPrfEnabled: Int
        get() = memberAt<IntVar>(128L).value
        set(value) {
            memberAt<IntVar>(128L).value = value
        }
    var cbUnsignedExtensionOutputs: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var pbUnsignedExtensionOutputs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var pHmacSecret: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var bThirdPartyPayment: Int
        get() = memberAt<IntVar>(152L).value
        set(value) {
            memberAt<IntVar>(152L).value = value
        }
    var dwTransports: UInt
        get() = memberAt<UIntVar>(156L).value
        set(value) {
            memberAt<UIntVar>(156L).value = value
        }
    var cbClientDataJSON: UInt
        get() = memberAt<UIntVar>(160L).value
        set(value) {
            memberAt<UIntVar>(160L).value = value
        }
    var pbClientDataJSON: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
    var cbRegistrationResponseJSON: UInt
        get() = memberAt<UIntVar>(176L).value
        set(value) {
            memberAt<UIntVar>(176L).value = value
        }
    var pbRegistrationResponseJSON: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(184L).value
        set(value) {
            memberAt<COpaquePointerVar>(184L).value = value
        }
}

class WEBAUTHN_CREDENTIAL_DETAILS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbCredentialID: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pbCredentialID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pRpInformation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pUserInformation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var bRemovable: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var bBackedUp: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var pwszAuthenticatorName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var cbAuthenticatorLogo: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var pbAuthenticatorLogo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var bThirdPartyPayment: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var dwTransports: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
}

class WEBAUTHN_CREDENTIAL_DETAILS_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cCredentialDetails: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ppCredentialDetails: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WEBAUTHN_CREDENTIAL_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pbId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwszCredentialType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwTransports: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class WEBAUTHN_CREDENTIAL_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cCredentials: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ppCredentials: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WEBAUTHN_CRED_BLOB_EXTENSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbCredBlob: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbCredBlob: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WEBAUTHN_CRED_PROTECT_EXTENSION_IN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwCredProtect: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var bRequireCredProtect: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class WEBAUTHN_CRED_WITH_HMAC_SECRET_SALT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbCredID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbCredID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pHmacSecretSalt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class WEBAUTHN_CTAPCBOR_AUTHENTICATOR_OPTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lUp: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var lUv: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var lRequireResidentKey: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

class WEBAUTHN_CTAPCBOR_ECC_PUBLIC_KEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lKty: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var lAlg: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var lCrv: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var cbX: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pbX: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cbY: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pbY: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class WEBAUTHN_CTAPCBOR_GET_ASSERTION_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(176, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pwszRpId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbRpId: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pbRpId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cbClientDataHash: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pbClientDataHash: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    val CredentialList: WEBAUTHN_CREDENTIAL_LIST get() = memberAt(48L)
    var cbCborExtensionsMap: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var pbCborExtensionsMap: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pAuthenticatorOptions: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var fEmptyPinAuth: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var cbPinAuth: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var pbPinAuth: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var pHmacSaltExtension: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var cbHmacSecretSaltValues: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var pbHmacSecretSaltValues: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var dwPinProtocol: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var lCredBlobExt: Int
        get() = memberAt<IntVar>(132L).value
        set(value) {
            memberAt<IntVar>(132L).value = value
        }
    var lLargeBlobKeyExt: Int
        get() = memberAt<IntVar>(136L).value
        set(value) {
            memberAt<IntVar>(136L).value = value
        }
    var dwCredLargeBlobOperation: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
    var cbCredLargeBlobCompressed: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    var pbCredLargeBlobCompressed: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var dwCredLargeBlobOriginalSize: UInt
        get() = memberAt<UIntVar>(160L).value
        set(value) {
            memberAt<UIntVar>(160L).value = value
        }
    var cbJsonExt: UInt
        get() = memberAt<UIntVar>(164L).value
        set(value) {
            memberAt<UIntVar>(164L).value = value
        }
    var pbJsonExt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
}

class WEBAUTHN_CTAPCBOR_GET_ASSERTION_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(216, 8)

    val WebAuthNAssertion: WEBAUTHN_ASSERTION get() = memberAt(0L)
    var pUserInformation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
    var dwNumberOfCredentials: UInt
        get() = memberAt<UIntVar>(176L).value
        set(value) {
            memberAt<UIntVar>(176L).value = value
        }
    var lUserSelected: Int
        get() = memberAt<IntVar>(180L).value
        set(value) {
            memberAt<IntVar>(180L).value = value
        }
    var cbLargeBlobKey: UInt
        get() = memberAt<UIntVar>(184L).value
        set(value) {
            memberAt<UIntVar>(184L).value = value
        }
    var pbLargeBlobKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(192L).value
        set(value) {
            memberAt<COpaquePointerVar>(192L).value = value
        }
    var cbUnsignedExtensionOutputs: UInt
        get() = memberAt<UIntVar>(200L).value
        set(value) {
            memberAt<UIntVar>(200L).value = value
        }
    var pbUnsignedExtensionOutputs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(208L).value
        set(value) {
            memberAt<COpaquePointerVar>(208L).value = value
        }
}

class WEBAUTHN_CTAPCBOR_HMAC_SALT_EXTENSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pKeyAgreement: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbEncryptedSalt: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pbEncryptedSalt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cbSaltAuth: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pbSaltAuth: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class WEBAUTHN_CTAPCBOR_MAKE_CREDENTIAL_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(200, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbRpId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pbRpId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbClientDataHash: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pbClientDataHash: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pRpInformation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pUserInformation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    val WebAuthNCredentialParameters: WEBAUTHN_COSE_CREDENTIAL_PARAMETERS get() = memberAt(48L)
    val CredentialList: WEBAUTHN_CREDENTIAL_LIST get() = memberAt(64L)
    var cbCborExtensionsMap: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var pbCborExtensionsMap: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var pAuthenticatorOptions: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var fEmptyPinAuth: Int
        get() = memberAt<IntVar>(104L).value
        set(value) {
            memberAt<IntVar>(104L).value = value
        }
    var cbPinAuth: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var pbPinAuth: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var lHmacSecretExt: Int
        get() = memberAt<IntVar>(120L).value
        set(value) {
            memberAt<IntVar>(120L).value = value
        }
    var pHmacSecretMcExtension: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var lPrfExt: Int
        get() = memberAt<IntVar>(136L).value
        set(value) {
            memberAt<IntVar>(136L).value = value
        }
    var cbHmacSecretSaltValues: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
    var pbHmacSecretSaltValues: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var dwCredProtect: UInt
        get() = memberAt<UIntVar>(152L).value
        set(value) {
            memberAt<UIntVar>(152L).value = value
        }
    var dwPinProtocol: UInt
        get() = memberAt<UIntVar>(156L).value
        set(value) {
            memberAt<UIntVar>(156L).value = value
        }
    var dwEnterpriseAttestation: UInt
        get() = memberAt<UIntVar>(160L).value
        set(value) {
            memberAt<UIntVar>(160L).value = value
        }
    var cbCredBlobExt: UInt
        get() = memberAt<UIntVar>(164L).value
        set(value) {
            memberAt<UIntVar>(164L).value = value
        }
    var pbCredBlobExt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
    var lLargeBlobKeyExt: Int
        get() = memberAt<IntVar>(176L).value
        set(value) {
            memberAt<IntVar>(176L).value = value
        }
    var dwLargeBlobSupport: UInt
        get() = memberAt<UIntVar>(180L).value
        set(value) {
            memberAt<UIntVar>(180L).value = value
        }
    var lMinPinLengthExt: Int
        get() = memberAt<IntVar>(184L).value
        set(value) {
            memberAt<IntVar>(184L).value = value
        }
    var cbJsonExt: UInt
        get() = memberAt<UIntVar>(188L).value
        set(value) {
            memberAt<UIntVar>(188L).value = value
        }
    var pbJsonExt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(192L).value
        set(value) {
            memberAt<COpaquePointerVar>(192L).value = value
        }
}

class WEBAUTHN_EXTENSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pwszExtensionIdentifier: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var cbExtension: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pvExtension: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class WEBAUTHN_EXTENSIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cExtensions: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pExtensions: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WEBAUTHN_GET_CREDENTIALS_OPTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pwszRpId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var bBrowserInPrivateMode: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class WEBAUTHN_HMAC_SECRET_SALT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbFirst: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbFirst: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbSecond: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pbSecond: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class WEBAUTHN_HMAC_SECRET_SALT_VALUES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pGlobalHmacSalt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var cCredWithHmacSecretSaltList: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pCredWithHmacSecretSaltList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class WEBAUTHN_PLUGIN_ADD_AUTHENTICATOR_OPTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var pwszAuthenticatorName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var rclsid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwszPluginRpId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwszLightThemeLogoSvg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pwszDarkThemeLogoSvg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cbAuthenticatorInfo: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var pbAuthenticatorInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var cSupportedRpIds: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var ppwszSupportedRpIds: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class WEBAUTHN_PLUGIN_ADD_AUTHENTICATOR_OPTIONS_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var pwszAuthenticatorName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pClsid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwszPluginRpId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwszLightThemeLogoSvg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pwszDarkThemeLogoSvg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cbAuthenticatorInfo: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var pbAuthenticatorInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var cSupportedRpIds: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var ppwszSupportedRpIds: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pwszUserVerificationKeyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class WEBAUTHN_PLUGIN_ADD_AUTHENTICATOR_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbOpSignPubKey: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbOpSignPubKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WEBAUTHN_PLUGIN_CANCEL_OPERATION_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val transactionId: GUID get() = memberAt(0L)
    var cbRequestSignature: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pbRequestSignature: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class WEBAUTHN_PLUGIN_CREDENTIAL_DETAILS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var cbCredentialId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbCredentialId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwszRpId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwszRpName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cbUserId: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pbUserId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pwszUserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pwszUserDisplayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class WEBAUTHN_PLUGIN_OPERATION_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var hWnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val transactionId: GUID get() = memberAt(8L)
    var cbRequestSignature: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var pbRequestSignature: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var requestType: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var cbEncodedRequest: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var pbEncodedRequest: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class WEBAUTHN_PLUGIN_OPERATION_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbEncodedResponse: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbEncodedResponse: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias WEBAUTHN_PLUGIN_PERFORM_UV_OPERATION_TYPE = Int

const val PerformUserVerification: Int = 1

const val GetUserVerificationCount: Int = 2

const val GetPublicKey: Int = 3

typealias WEBAUTHN_PLUGIN_REQUEST_TYPE = Int

const val WEBAUTHN_PLUGIN_REQUEST_TYPE_CTAP2_CBOR: Int = 1

class WEBAUTHN_PLUGIN_UPDATE_AUTHENTICATOR_DETAILS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var pwszAuthenticatorName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var rclsid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var rclsidNew: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwszLightThemeLogoSvg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pwszDarkThemeLogoSvg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cbAuthenticatorInfo: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var pbAuthenticatorInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var cSupportedRpIds: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var ppwszSupportedRpIds: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class WEBAUTHN_PLUGIN_UPDATE_AUTHENTICATOR_DETAILS_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var pwszAuthenticatorName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pClsid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pClsidNew: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwszLightThemeLogoSvg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pwszDarkThemeLogoSvg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cbAuthenticatorInfo: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var pbAuthenticatorInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var cSupportedRpIds: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var ppwszSupportedRpIds: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pwszUserVerificationKeyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class WEBAUTHN_PLUGIN_USER_VERIFICATION_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var hwnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var rguidTransactionId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwszUsername: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwszDisplayHint: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class WEBAUTHN_PLUGIN_USER_VERIFICATION_REQUEST_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var hwnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pGuidTransactionId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwszUsername: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwszDisplayHint: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cbBufferToSign: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pbBufferToSign: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class WEBAUTHN_RP_ENTITY_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pwszId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwszIcon: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class WEBAUTHN_USER_ENTITY_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pbId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwszIcon: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pwszDisplayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class WEBAUTHN_X5C(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbData: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

