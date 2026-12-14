@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.security.wintrust

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(18)

const val WINTRUST_CONFIG_REGPATH: String = "Software\\Microsoft\\Cryptography\\Wintrust\\Config"

const val WINTRUST_MAX_HEADER_BYTES_TO_MAP_VALUE_NAME: String = "MaxHeaderBytesToMap"

const val WINTRUST_MAX_HEADER_BYTES_TO_MAP_DEFAULT: UInt = 0xa00000u

const val WINTRUST_MAX_HASH_BYTES_TO_MAP_VALUE_NAME: String = "MaxHashBytesToMap"

const val WINTRUST_MAX_HASH_BYTES_TO_MAP_DEFAULT: UInt = 0x100000u

const val WTD_CHOICE_DETACHED_SIG: UInt = 0x6u

const val WTD_PROV_FLAGS_MASK: UInt = 0xffffu

const val WTD_USE_LOCAL_MACHINE_CERTS: UInt = 0x8u

const val WTD_CODE_INTEGRITY_DRIVER_MODE: UInt = 0x8000u

const val WSS_VERIFY_SEALING: UInt = 0x4u

const val WSS_INPUT_FLAG_MASK: UInt = 0x7u

const val WSS_OUT_SEALING_STATUS_VERIFIED: UInt = 0x80000000u

const val WSS_OUT_HAS_SEALING_INTENT: UInt = 0x40000000u

const val WSS_OUT_FILE_SUPPORTS_SEAL: UInt = 0x20000000u

const val WSS_OUTPUT_FLAG_MASK: UInt = 0xe0000000u

const val WINTRUST_DETACHED_SIG_CHOICE_HANDLE: UInt = 0x1u

const val WINTRUST_DETACHED_SIG_CHOICE_BLOB: UInt = 0x2u

const val WTCI_DONT_OPEN_STORES: UInt = 0x1u

const val WTCI_OPEN_ONLY_ROOT: UInt = 0x2u

const val WTCI_USE_LOCAL_MACHINE: UInt = 0x4u

const val TRUSTERROR_STEP_WVTPARAMS: UInt = 0x0u

const val TRUSTERROR_STEP_FILEIO: UInt = 0x2u

const val TRUSTERROR_STEP_SIP: UInt = 0x3u

const val TRUSTERROR_STEP_SIPSUBJINFO: UInt = 0x5u

const val TRUSTERROR_STEP_CATALOGFILE: UInt = 0x6u

const val TRUSTERROR_STEP_CERTSTORE: UInt = 0x7u

const val TRUSTERROR_STEP_MESSAGE: UInt = 0x8u

const val TRUSTERROR_STEP_MSG_SIGNERCOUNT: UInt = 0x9u

const val TRUSTERROR_STEP_MSG_INNERCNTTYPE: UInt = 0xau

const val TRUSTERROR_STEP_MSG_INNERCNT: UInt = 0xbu

const val TRUSTERROR_STEP_MSG_STORE: UInt = 0xcu

const val TRUSTERROR_STEP_MSG_SIGNERINFO: UInt = 0xdu

const val TRUSTERROR_STEP_MSG_SIGNERCERT: UInt = 0xeu

const val TRUSTERROR_STEP_MSG_CERTCHAIN: UInt = 0xfu

const val TRUSTERROR_STEP_MSG_COUNTERSIGINFO: UInt = 0x10u

const val TRUSTERROR_STEP_MSG_COUNTERSIGCERT: UInt = 0x11u

const val TRUSTERROR_STEP_VERIFY_MSGHASH: UInt = 0x12u

const val TRUSTERROR_STEP_VERIFY_MSGINDIRECTDATA: UInt = 0x13u

const val TRUSTERROR_STEP_FINAL_WVTINIT: UInt = 0x1eu

const val TRUSTERROR_STEP_FINAL_INITPROV: UInt = 0x1fu

const val TRUSTERROR_STEP_FINAL_OBJPROV: UInt = 0x20u

const val TRUSTERROR_STEP_FINAL_SIGPROV: UInt = 0x21u

const val TRUSTERROR_STEP_FINAL_CERTPROV: UInt = 0x22u

const val TRUSTERROR_STEP_FINAL_CERTCHKPROV: UInt = 0x23u

const val TRUSTERROR_STEP_FINAL_POLICYPROV: UInt = 0x24u

const val TRUSTERROR_STEP_FINAL_UIPROV: UInt = 0x25u

const val TRUSTERROR_MAX_STEPS: UInt = 0x26u

const val CPD_CHOICE_SIP: UInt = 0x1u

const val CPD_USE_NT5_CHAIN_FLAG: UInt = 0x80000000u

const val CPD_REVOCATION_CHECK_NONE: UInt = 0x10000u

const val CPD_REVOCATION_CHECK_END_CERT: UInt = 0x20000u

const val CPD_REVOCATION_CHECK_CHAIN: UInt = 0x40000u

const val CPD_REVOCATION_CHECK_CHAIN_EXCLUDE_ROOT: UInt = 0x80000u

const val CPD_RETURN_LOWER_QUALITY_CHAINS: UInt = 0x100000u

const val CPD_RFC3161v21: UInt = 0x200000u

const val CPD_UISTATE_MODE_PROMPT: UInt = 0x0u

const val CPD_UISTATE_MODE_BLOCK: UInt = 0x1u

const val CPD_UISTATE_MODE_ALLOW: UInt = 0x2u

const val CPD_UISTATE_MODE_MASK: UInt = 0x3u

const val WSS_OBJTRUST_SUPPORT: UInt = 0x1u

const val WSS_SIGTRUST_SUPPORT: UInt = 0x2u

const val WSS_CERTTRUST_SUPPORT: UInt = 0x4u

const val SGNR_TYPE_TIMESTAMP: UInt = 0x10u

const val CERT_CONFIDENCE_SIG: UInt = 0x10000000u

const val CERT_CONFIDENCE_TIME: UInt = 0x1000000u

const val CERT_CONFIDENCE_TIMENEST: UInt = 0x100000u

const val CERT_CONFIDENCE_AUTHIDEXT: UInt = 0x10000u

const val CERT_CONFIDENCE_HYGIENE: UInt = 0x1000u

const val CERT_CONFIDENCE_HIGHEST: UInt = 0x11111000u

const val WT_CURRENT_VERSION: UInt = 0x200u

const val WT_PROVIDER_DLL_NAME: String = "WINTRUST.DLL"

const val WT_PROVIDER_CERTTRUST_FUNCTION: String = "WintrustCertificateTrust"

const val WT_ADD_ACTION_ID_RET_RESULT_FLAG: UInt = 0x1u

const val szOID_TRUSTED_CODESIGNING_CA_LIST: String = "1.3.6.1.4.1.311.2.2.1"

const val szOID_TRUSTED_CLIENT_AUTH_CA_LIST: String = "1.3.6.1.4.1.311.2.2.2"

const val szOID_TRUSTED_SERVER_AUTH_CA_LIST: String = "1.3.6.1.4.1.311.2.2.3"

const val SPC_COMMON_NAME_OBJID: String = "2.5.4.3"

const val SPC_TIME_STAMP_REQUEST_OBJID: String = "1.3.6.1.4.1.311.3.2.1"

const val SPC_INDIRECT_DATA_OBJID: String = "1.3.6.1.4.1.311.2.1.4"

const val SPC_SP_AGENCY_INFO_OBJID: String = "1.3.6.1.4.1.311.2.1.10"

const val SPC_STATEMENT_TYPE_OBJID: String = "1.3.6.1.4.1.311.2.1.11"

const val SPC_SP_OPUS_INFO_OBJID: String = "1.3.6.1.4.1.311.2.1.12"

const val SPC_CERT_EXTENSIONS_OBJID: String = "1.3.6.1.4.1.311.2.1.14"

const val SPC_PE_IMAGE_DATA_OBJID: String = "1.3.6.1.4.1.311.2.1.15"

const val SPC_RAW_FILE_DATA_OBJID: String = "1.3.6.1.4.1.311.2.1.18"

const val SPC_STRUCTURED_STORAGE_DATA_OBJID: String = "1.3.6.1.4.1.311.2.1.19"

const val SPC_JAVA_CLASS_DATA_OBJID: String = "1.3.6.1.4.1.311.2.1.20"

const val SPC_INDIVIDUAL_SP_KEY_PURPOSE_OBJID: String = "1.3.6.1.4.1.311.2.1.21"

const val SPC_COMMERCIAL_SP_KEY_PURPOSE_OBJID: String = "1.3.6.1.4.1.311.2.1.22"

const val SPC_CAB_DATA_OBJID: String = "1.3.6.1.4.1.311.2.1.25"

const val SPC_GLUE_RDN_OBJID: String = "1.3.6.1.4.1.311.2.1.25"

const val SPC_MINIMAL_CRITERIA_OBJID: String = "1.3.6.1.4.1.311.2.1.26"

const val SPC_FINANCIAL_CRITERIA_OBJID: String = "1.3.6.1.4.1.311.2.1.27"

const val SPC_LINK_OBJID: String = "1.3.6.1.4.1.311.2.1.28"

const val SPC_SIGINFO_OBJID: String = "1.3.6.1.4.1.311.2.1.30"

const val SPC_PE_IMAGE_PAGE_HASHES_V1_OBJID: String = "1.3.6.1.4.1.311.2.3.1"

const val SPC_PE_IMAGE_PAGE_HASHES_V2_OBJID: String = "1.3.6.1.4.1.311.2.3.2"

const val szOID_NESTED_SIGNATURE: String = "1.3.6.1.4.1.311.2.4.1"

const val szOID_INTENT_TO_SEAL: String = "1.3.6.1.4.1.311.2.4.2"

const val szOID_SEALING_SIGNATURE: String = "1.3.6.1.4.1.311.2.4.3"

const val szOID_SEALING_TIMESTAMP: String = "1.3.6.1.4.1.311.2.4.4"

const val szOID_ENHANCED_HASH: String = "1.3.6.1.4.1.311.2.5.1"

const val SPC_RELAXED_PE_MARKER_CHECK_OBJID: String = "1.3.6.1.4.1.311.2.6.1"

const val SPC_ENCRYPTED_DIGEST_RETRY_COUNT_OBJID: String = "1.3.6.1.4.1.311.2.6.2"

const val szOID_SIGNED_ATTRIBUTE_INTERNAL_NAME: String = "1.3.6.1.4.1.311.2.7.1"

const val szOID_SIGNED_ATTRIBUTE_FILE_VERSION: String = "1.3.6.1.4.1.311.2.7.2"

const val szOID_SIGNED_ATTRIBUTE_FILE_DESCRIPTION: String = "1.3.6.1.4.1.311.2.7.3"

const val szOID_SIGNED_ATTRIBUTE_PRODUCT: String = "1.3.6.1.4.1.311.2.7.4"

const val szOID_SIGNED_ATTRIBUTE_PRODUCT_VERSION: String = "1.3.6.1.4.1.311.2.7.5"

const val szOID_SIGNED_ATTRIBUTE_ORIGINAL_FILENAME: String = "1.3.6.1.4.1.311.2.7.6"

const val szOID_SIGNED_ATTRIBUTE_LANGUAGE: String = "1.3.6.1.4.1.311.2.7.7"

const val szOID_SIGNED_ATTRIBUTE_AUTHOR: String = "1.3.6.1.4.1.311.2.7.8"

const val szOID_SIGNED_ATTRIBUTE_PUBLISH_TIME: String = "1.3.6.1.4.1.311.2.7.9"

const val szOID_SIGNED_ATTRIBUTE_SOURCE_URL: String = "1.3.6.1.4.1.311.2.7.10"

const val szOID_PKCS_9_SEQUENCE_NUMBER: String = "1.2.840.113549.1.9.25.4"

const val CAT_NAMEVALUE_OBJID: String = "1.3.6.1.4.1.311.12.2.1"

const val CAT_MEMBERINFO_OBJID: String = "1.3.6.1.4.1.311.12.2.2"

const val CAT_MEMBERINFO2_OBJID: String = "1.3.6.1.4.1.311.12.2.3"

const val SPC_WINDOWS_HELLO_COMPATIBILITY_OBJID: String = "1.3.6.1.4.1.311.10.41.1"

const val SPC_NATURAL_AUTH_PLUGIN_OBJID: String = "1.3.6.1.4.1.311.96.1.1"

val SPC_SP_AGENCY_INFO_STRUCT: COpaquePointer? get() = (2000L).toCPointer()

val SPC_MINIMAL_CRITERIA_STRUCT: COpaquePointer? get() = (2001L).toCPointer()

val SPC_FINANCIAL_CRITERIA_STRUCT: COpaquePointer? get() = (2002L).toCPointer()

val SPC_INDIRECT_DATA_CONTENT_STRUCT: COpaquePointer? get() = (2003L).toCPointer()

val SPC_PE_IMAGE_DATA_STRUCT: COpaquePointer? get() = (2004L).toCPointer()

val SPC_LINK_STRUCT: COpaquePointer? get() = (2005L).toCPointer()

val SPC_STATEMENT_TYPE_STRUCT: COpaquePointer? get() = (2006L).toCPointer()

val SPC_SP_OPUS_INFO_STRUCT: COpaquePointer? get() = (2007L).toCPointer()

val SPC_CAB_DATA_STRUCT: COpaquePointer? get() = (2008L).toCPointer()

val SPC_JAVA_CLASS_DATA_STRUCT: COpaquePointer? get() = (2009L).toCPointer()

val INTENT_TO_SEAL_ATTRIBUTE_STRUCT: COpaquePointer? get() = (2010L).toCPointer()

val SEALING_SIGNATURE_ATTRIBUTE_STRUCT: COpaquePointer? get() = (2011L).toCPointer()

val SEALING_TIMESTAMP_ATTRIBUTE_STRUCT: COpaquePointer? get() = (2012L).toCPointer()

val SPC_SIGINFO_STRUCT: COpaquePointer? get() = (2130L).toCPointer()

val CAT_NAMEVALUE_STRUCT: COpaquePointer? get() = (2221L).toCPointer()

val CAT_MEMBERINFO_STRUCT: COpaquePointer? get() = (2222L).toCPointer()

val CAT_MEMBERINFO2_STRUCT: COpaquePointer? get() = (2223L).toCPointer()

const val SPC_UUID_LENGTH: UInt = 0x10u

const val SPC_URL_LINK_CHOICE: UInt = 0x1u

const val SPC_MONIKER_LINK_CHOICE: UInt = 0x2u

const val SPC_FILE_LINK_CHOICE: UInt = 0x3u

const val WIN_CERT_REVISION_1_0: UInt = 0x100u

const val WIN_CERT_REVISION_2_0: UInt = 0x200u

const val WIN_CERT_TYPE_X509: UInt = 0x1u

const val WIN_CERT_TYPE_PKCS_SIGNED_DATA: UInt = 0x2u

const val WIN_CERT_TYPE_RESERVED_1: UInt = 0x3u

const val WIN_CERT_TYPE_TS_STACK_SIGNED: UInt = 0x4u

val WIN_TRUST_SUBJTYPE_RAW_FILE: CValue<GUID> get() = guidOf(0x959dc450u, 0x8d9eu, 0x11cfu, 0x873600aa00a485ebuL)

val WIN_TRUST_SUBJTYPE_PE_IMAGE: CValue<GUID> get() = guidOf(0x43c9a1e0u, 0x8da0u, 0x11cfu, 0x873600aa00a485ebuL)

val WIN_TRUST_SUBJTYPE_JAVA_CLASS: CValue<GUID> get() = guidOf(0x8ad3990u, 0x8da1u, 0x11cfu, 0x873600aa00a485ebuL)

val WIN_TRUST_SUBJTYPE_CABINET: CValue<GUID> get() = guidOf(0xd17c5374u, 0xa392u, 0x11cfu, 0x9df500aa00c184e0uL)

val WIN_TRUST_SUBJTYPE_RAW_FILEEX: CValue<GUID> get() = guidOf(0x6f458110u, 0xc2f1u, 0x11cfu, 0x8a6900aa006c3706uL)

val WIN_TRUST_SUBJTYPE_PE_IMAGEEX: CValue<GUID> get() = guidOf(0x6f458111u, 0xc2f1u, 0x11cfu, 0x8a6900aa006c3706uL)

val WIN_TRUST_SUBJTYPE_JAVA_CLASSEX: CValue<GUID> get() = guidOf(0x6f458113u, 0xc2f1u, 0x11cfu, 0x8a6900aa006c3706uL)

val WIN_TRUST_SUBJTYPE_CABINETEX: CValue<GUID> get() = guidOf(0x6f458114u, 0xc2f1u, 0x11cfu, 0x8a6900aa006c3706uL)

val WIN_TRUST_SUBJTYPE_OLE_STORAGE: CValue<GUID> get() = guidOf(0xc257e740u, 0x8da0u, 0x11cfu, 0x873600aa00a485ebuL)

val WIN_SPUB_ACTION_TRUSTED_PUBLISHER: CValue<GUID> get() = guidOf(0x66426730u, 0x8da1u, 0x11cfu, 0x873600aa00a485ebuL)

val WIN_SPUB_ACTION_NT_ACTIVATE_IMAGE: CValue<GUID> get() = guidOf(0x8bc96b00u, 0x8da1u, 0x11cfu, 0x873600aa00a485ebuL)

val WIN_SPUB_ACTION_PUBLISHED_SOFTWARE: CValue<GUID> get() = guidOf(0x64b9d180u, 0x8da2u, 0x11cfu, 0x873600aa00a485ebuL)

const val WT_TRUSTDBDIALOG_NO_UI_FLAG: UInt = 0x1u

const val WT_TRUSTDBDIALOG_ONLY_PUB_TAB_FLAG: UInt = 0x2u

const val WT_TRUSTDBDIALOG_WRITE_LEGACY_REG_FLAG: UInt = 0x100u

const val WT_TRUSTDBDIALOG_WRITE_IEAK_STORE_FLAG: UInt = 0x200u

const val SP_POLICY_PROVIDER_DLL_NAME: String = "WINTRUST.DLL"

val WINTRUST_ACTION_GENERIC_VERIFY_V2: CValue<GUID> get() = guidOf(0xaac56bu, 0xcd44u, 0x11d0u, 0x8cc200c04fc295eeuL)

const val SP_INIT_FUNCTION: String = "SoftpubInitialize"

const val SP_OBJTRUST_FUNCTION: String = "SoftpubLoadMessage"

const val SP_SIGTRUST_FUNCTION: String = "SoftpubLoadSignature"

const val SP_CHKCERT_FUNCTION: String = "SoftpubCheckCert"

const val SP_FINALPOLICY_FUNCTION: String = "SoftpubAuthenticode"

const val SP_CLEANUPPOLICY_FUNCTION: String = "SoftpubCleanup"

val WINTRUST_ACTION_TRUSTPROVIDER_TEST: CValue<GUID> get() = guidOf(0x573e31f8u, 0xddbau, 0x11d0u, 0x8ccb00c04fc295eeuL)

const val SP_TESTDUMPPOLICY_FUNCTION_TEST: String = "SoftpubDumpStructure"

val WINTRUST_ACTION_GENERIC_CERT_VERIFY: CValue<GUID> get() = guidOf(0x189a3842u, 0x3041u, 0x11d1u, 0x85e100c04fc295eeuL)

const val SP_GENERIC_CERT_INIT_FUNCTION: String = "SoftpubDefCertInit"

val WINTRUST_ACTION_GENERIC_CHAIN_VERIFY: CValue<GUID> get() = guidOf(0xfc451c16u, 0xac75u, 0x11d1u, 0xb4b800c04fb66ea0uL)

const val GENERIC_CHAIN_FINALPOLICY_FUNCTION: String = "GenericChainFinalProv"

const val GENERIC_CHAIN_CERTTRUST_FUNCTION: String = "GenericChainCertificateTrust"

val HTTPSPROV_ACTION: CValue<GUID> get() = guidOf(0x573e31f8u, 0xaabau, 0x11d0u, 0x8ccb00c04fc295eeuL)

const val HTTPS_FINALPOLICY_FUNCTION: String = "HTTPSFinalProv"

const val HTTPS_CHKCERT_FUNCTION: String = "HTTPSCheckCertProv"

const val HTTPS_CERTTRUST_FUNCTION: String = "HTTPSCertificateTrust"

val OFFICESIGN_ACTION_VERIFY: CValue<GUID> get() = guidOf(0x5555c2cdu, 0x17fbu, 0x11d1u, 0x85c400c04fc295eeuL)

const val OFFICE_POLICY_PROVIDER_DLL_NAME: String = "WINTRUST.DLL"

const val OFFICE_INITPROV_FUNCTION: String = "OfficeInitializePolicy"

const val OFFICE_CLEANUPPOLICY_FUNCTION: String = "OfficeCleanupPolicy"

val DRIVER_ACTION_VERIFY: CValue<GUID> get() = guidOf(0xf750e6c3u, 0x38eeu, 0x11d1u, 0x85e500c04fc295eeuL)

const val DRIVER_INITPROV_FUNCTION: String = "DriverInitializePolicy"

const val DRIVER_FINALPOLPROV_FUNCTION: String = "DriverFinalPolicy"

const val DRIVER_CLEANUPPOLICY_FUNCTION: String = "DriverCleanupPolicy"

val CONFIG_CI_ACTION_VERIFY: CValue<GUID> get() = guidOf(0x6078065bu, 0x8f22u, 0x4b13u, 0xbd9b5b762776f386uL)

const val CCPI_RESULT_ALLOW: UInt = 0x1u

const val CCPI_RESULT_DENY: UInt = 0x2u

const val CCPI_RESULT_AUDIT: UInt = 0x3u

fun WinVerifyTrust(hwnd: CPointer<*>?, pgActionID: CPointer<*>?, pWVTData: CPointer<*>?): Int = proc(procs, 0, "WINTRUST.dll", "WinVerifyTrust").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hwnd), address(pgActionID), address(pWVTData))

fun WinVerifyTrust(hwnd: CValuesRef<*>?, pgActionID: CValuesRef<*>?, pWVTData: CValuesRef<*>?): Int = memScoped { WinVerifyTrust(hwnd?.getPointer(this), pgActionID?.getPointer(this), pWVTData?.getPointer(this)) }

fun WinVerifyTrustEx(hwnd: CPointer<*>?, pgActionID: CPointer<*>?, pWinTrustData: CPointer<*>?): Int = proc(procs, 1, "WINTRUST.dll", "WinVerifyTrustEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hwnd), address(pgActionID), address(pWinTrustData))

fun WinVerifyTrustEx(hwnd: CValuesRef<*>?, pgActionID: CValuesRef<*>?, pWinTrustData: CValuesRef<*>?): Int = memScoped { WinVerifyTrustEx(hwnd?.getPointer(this), pgActionID?.getPointer(this), pWinTrustData?.getPointer(this)) }

fun WintrustGetRegPolicyFlags(pdwPolicyFlags: CPointer<*>?): Unit = proc(procs, 2, "WINTRUST.dll", "WintrustGetRegPolicyFlags").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pdwPolicyFlags))

fun WintrustGetRegPolicyFlags(pdwPolicyFlags: CValuesRef<*>?): Unit = memScoped { WintrustGetRegPolicyFlags(pdwPolicyFlags?.getPointer(this)) }

fun WintrustSetRegPolicyFlags(dwPolicyFlags: UInt): Int = proc(procs, 3, "WINTRUST.dll", "WintrustSetRegPolicyFlags").toCPointer<CFunction<(Int) -> Int>>()!!(dwPolicyFlags.toInt())

fun WintrustAddActionID(pgActionID: CPointer<*>?, fdwFlags: UInt, psProvInfo: CPointer<*>?): Int = proc(procs, 4, "WINTRUST.dll", "WintrustAddActionID").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pgActionID), fdwFlags.toInt(), address(psProvInfo))

fun WintrustAddActionID(pgActionID: CValuesRef<*>?, fdwFlags: UInt, psProvInfo: CValuesRef<*>?): Int = memScoped { WintrustAddActionID(pgActionID?.getPointer(this), fdwFlags, psProvInfo?.getPointer(this)) }

fun WintrustRemoveActionID(pgActionID: CPointer<*>?): Int = proc(procs, 5, "WINTRUST.dll", "WintrustRemoveActionID").toCPointer<CFunction<(Long) -> Int>>()!!(address(pgActionID))

fun WintrustRemoveActionID(pgActionID: CValuesRef<*>?): Int = memScoped { WintrustRemoveActionID(pgActionID?.getPointer(this)) }

fun WintrustLoadFunctionPointers(pgActionID: CPointer<*>?, pPfns: CPointer<*>?): Int = proc(procs, 6, "WINTRUST.dll", "WintrustLoadFunctionPointers").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pgActionID), address(pPfns))

fun WintrustLoadFunctionPointers(pgActionID: CValuesRef<*>?, pPfns: CValuesRef<*>?): Int = memScoped { WintrustLoadFunctionPointers(pgActionID?.getPointer(this), pPfns?.getPointer(this)) }

fun WintrustAddDefaultForUsage(pszUsageOID: CPointer<*>?, psDefUsage: CPointer<*>?): Int = proc(procs, 7, "WINTRUST.dll", "WintrustAddDefaultForUsage").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pszUsageOID), address(psDefUsage))

fun WintrustAddDefaultForUsage(pszUsageOID: CValuesRef<*>?, psDefUsage: CValuesRef<*>?): Int = memScoped { WintrustAddDefaultForUsage(pszUsageOID?.getPointer(this), psDefUsage?.getPointer(this)) }

fun WintrustGetDefaultForUsage(dwAction: UInt, pszUsageOID: CPointer<*>?, psUsage: CPointer<*>?): Int = proc(procs, 8, "WINTRUST.dll", "WintrustGetDefaultForUsage").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(dwAction.toInt(), address(pszUsageOID), address(psUsage))

fun WintrustGetDefaultForUsage(dwAction: UInt, pszUsageOID: CValuesRef<*>?, psUsage: CValuesRef<*>?): Int = memScoped { WintrustGetDefaultForUsage(dwAction, pszUsageOID?.getPointer(this), psUsage?.getPointer(this)) }

fun WTHelperGetProvSignerFromChain(pProvData: CPointer<*>?, idxSigner: UInt, fCounterSigner: Int, idxCounterSigner: UInt): COpaquePointer? = proc(procs, 9, "WINTRUST.dll", "WTHelperGetProvSignerFromChain").toCPointer<CFunction<(Long, Int, Int, Int) -> Long>>()!!(address(pProvData), idxSigner.toInt(), fCounterSigner, idxCounterSigner.toInt()).toCPointer<COpaque>()

fun WTHelperGetProvSignerFromChain(pProvData: CValuesRef<*>?, idxSigner: UInt, fCounterSigner: Int, idxCounterSigner: UInt): COpaquePointer? = memScoped { WTHelperGetProvSignerFromChain(pProvData?.getPointer(this), idxSigner, fCounterSigner, idxCounterSigner) }

fun WTHelperGetProvCertFromChain(pSgnr: CPointer<*>?, idxCert: UInt): COpaquePointer? = proc(procs, 10, "WINTRUST.dll", "WTHelperGetProvCertFromChain").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(pSgnr), idxCert.toInt()).toCPointer<COpaque>()

fun WTHelperGetProvCertFromChain(pSgnr: CValuesRef<*>?, idxCert: UInt): COpaquePointer? = memScoped { WTHelperGetProvCertFromChain(pSgnr?.getPointer(this), idxCert) }

fun WTHelperProvDataFromStateData(hStateData: CPointer<*>?): COpaquePointer? = proc(procs, 11, "WINTRUST.dll", "WTHelperProvDataFromStateData").toCPointer<CFunction<(Long) -> Long>>()!!(address(hStateData)).toCPointer<COpaque>()

fun WTHelperProvDataFromStateData(hStateData: CValuesRef<*>?): COpaquePointer? = memScoped { WTHelperProvDataFromStateData(hStateData?.getPointer(this)) }

fun WTHelperGetProvPrivateDataFromChain(pProvData: CPointer<*>?, pgProviderID: CPointer<*>?): COpaquePointer? = proc(procs, 12, "WINTRUST.dll", "WTHelperGetProvPrivateDataFromChain").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(pProvData), address(pgProviderID)).toCPointer<COpaque>()

fun WTHelperGetProvPrivateDataFromChain(pProvData: CValuesRef<*>?, pgProviderID: CValuesRef<*>?): COpaquePointer? = memScoped { WTHelperGetProvPrivateDataFromChain(pProvData?.getPointer(this), pgProviderID?.getPointer(this)) }

fun WTHelperCertIsSelfSigned(dwEncoding: UInt, pCert: CPointer<*>?): Int = proc(procs, 13, "WINTRUST.dll", "WTHelperCertIsSelfSigned").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwEncoding.toInt(), address(pCert))

fun WTHelperCertIsSelfSigned(dwEncoding: UInt, pCert: CValuesRef<*>?): Int = memScoped { WTHelperCertIsSelfSigned(dwEncoding, pCert?.getPointer(this)) }

fun WTHelperCertCheckValidSignature(pProvData: CPointer<*>?): Int = proc(procs, 14, "WINTRUST.dll", "WTHelperCertCheckValidSignature").toCPointer<CFunction<(Long) -> Int>>()!!(address(pProvData))

fun WTHelperCertCheckValidSignature(pProvData: CValuesRef<*>?): Int = memScoped { WTHelperCertCheckValidSignature(pProvData?.getPointer(this)) }

fun OpenPersonalTrustDBDialogEx(hwndParent: CPointer<*>?, dwFlags: UInt, pvReserved: CPointer<*>?): Int = proc(procs, 15, "WINTRUST.dll", "OpenPersonalTrustDBDialogEx").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hwndParent), dwFlags.toInt(), address(pvReserved))

fun OpenPersonalTrustDBDialogEx(hwndParent: CValuesRef<*>?, dwFlags: UInt, pvReserved: CValuesRef<*>?): Int = memScoped { OpenPersonalTrustDBDialogEx(hwndParent?.getPointer(this), dwFlags, pvReserved?.getPointer(this)) }

fun OpenPersonalTrustDBDialog(hwndParent: CPointer<*>?): Int = proc(procs, 16, "WINTRUST.dll", "OpenPersonalTrustDBDialog").toCPointer<CFunction<(Long) -> Int>>()!!(address(hwndParent))

fun OpenPersonalTrustDBDialog(hwndParent: CValuesRef<*>?): Int = memScoped { OpenPersonalTrustDBDialog(hwndParent?.getPointer(this)) }

fun WintrustSetDefaultIncludePEPageHashes(fIncludePEPageHashes: Int): Unit = proc(procs, 17, "WINTRUST.dll", "WintrustSetDefaultIncludePEPageHashes").toCPointer<CFunction<(Int) -> Unit>>()!!(fIncludePEPageHashes)

class CAT_MEMBERINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pwszSubjGuid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwCertVersion: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class CAT_MEMBERINFO2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val SubjectGuid: GUID get() = memberAt(0L)
    var dwCertVersion: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class CAT_NAMEVALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pwszTag: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var fdwFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Value: windows.win32.security.cryptography.CRYPT_INTEGER_BLOB get() = memberAt(16L)
}

class CONFIG_CI_PROV_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwPolicies: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pPolicies: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val result: CONFIG_CI_PROV_INFO_RESULT get() = memberAt(16L)
    var dwScenario: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var result2: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class CONFIG_CI_PROV_INFO_RESULT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var hr: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var dwResult: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwPolicyIndex: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var fIsExplicitDeny: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
}

class CONFIG_CI_PROV_INFO_RESULT2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hr: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var dwResult: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwPolicyIndex: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var fIsExplicitDeny: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var cbCalculatedFileHash: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var pbCalculatedFileHash: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class CRYPT_PROVIDER_CERT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pCert: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var fCommercial: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var fTrustedRoot: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var fSelfSigned: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var fTestCert: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var dwRevokedReason: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwConfidence: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var pTrustListContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var fTrustListSignerCert: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var pCtlContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var dwCtlError: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var fIsCyclic: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
    var pChainElement: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class CRYPT_PROVIDER_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(240, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pPDSip: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pWintrustData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var fOpenedFile: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var hWndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pgActionID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var hProv: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwRegSecuritySettings: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwRegPolicySettings: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var psPfns: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var cdwTrustStepErrors: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var padwTrustStepErrors: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var chStores: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var pahStores: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var dwEncoding: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var hMsg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var csSigners: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var pasSigners: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var csProvPrivData: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var pasProvPrivData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var dwSubjectChoice: UInt
        get() = memberAt<UIntVar>(152L).value
        set(value) {
            memberAt<UIntVar>(152L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(160L)
    var pszUsageOID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
    var fRecallWithState: Int
        get() = memberAt<IntVar>(176L).value
        set(value) {
            memberAt<IntVar>(176L).value = value
        }
    val sftSystemTime: platform.windows.FILETIME get() = memberAt(180L)
    var pszCTLSignerUsageOID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(192L).value
        set(value) {
            memberAt<COpaquePointerVar>(192L).value = value
        }
    var dwProvFlags: UInt
        get() = memberAt<UIntVar>(200L).value
        set(value) {
            memberAt<UIntVar>(200L).value = value
        }
    var dwFinalError: UInt
        get() = memberAt<UIntVar>(204L).value
        set(value) {
            memberAt<UIntVar>(204L).value = value
        }
    var pRequestUsage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(208L).value
        set(value) {
            memberAt<COpaquePointerVar>(208L).value = value
        }
    var dwTrustPubSettings: UInt
        get() = memberAt<UIntVar>(216L).value
        set(value) {
            memberAt<UIntVar>(216L).value = value
        }
    var dwUIStateFlags: UInt
        get() = memberAt<UIntVar>(220L).value
        set(value) {
            memberAt<UIntVar>(220L).value = value
        }
    var pSigState: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(224L).value
        set(value) {
            memberAt<COpaquePointerVar>(224L).value = value
        }
    var pSigSettings: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(232L).value
        set(value) {
            memberAt<COpaquePointerVar>(232L).value = value
        }
}

class CRYPT_PROVIDER_DEFUSAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val gActionID: GUID get() = memberAt(4L)
    var pDefPolicyCallbackData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pDefSIPClientData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class CRYPT_PROVIDER_FUNCTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pfnAlloc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pfnFree: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pfnAddStore2Chain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pfnAddSgnr2Chain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pfnAddCert2Chain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pfnAddPrivData2Chain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pfnInitialize: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pfnObjectTrust: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pfnSignatureTrust: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pfnCertificateTrust: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var pfnFinalPolicy: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var pfnCertCheckPolicy: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var pfnTestFinalPolicy: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var psUIpfns: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var pfnCleanupPolicy: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
}

class CRYPT_PROVIDER_PRIVDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val gProviderID: GUID get() = memberAt(4L)
    var cbProvData: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var pvProvData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class CRYPT_PROVIDER_REGDEFUSAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pgActionID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwszDllName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwszLoadCallbackDataFunctionName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pwszFreeCallbackDataFunctionName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class CRYPT_PROVIDER_SGNR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val sftVerifyAsOf: platform.windows.FILETIME get() = memberAt(4L)
    var csCertChain: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var pasCertChain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwSignerType: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var psSigner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var csCounterSigners: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var pasCounterSigners: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pChainContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class CRYPT_PROVIDER_SIGSTATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rhSecondarySigs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hPrimarySig: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var fFirstAttemptMade: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var fNoMoreSigs: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var cSecondarySigs: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwCurrentIndex: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var fSupportMultiSig: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var dwCryptoPolicySupport: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var iAttemptCount: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var fCheckedSealing: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var pSealingSignature: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class CRYPT_PROVUI_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFinalError: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pYesButtonText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pNoButtonText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pMoreInfoButtonText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pAdvancedLinkText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pCopyActionText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pCopyActionTextNoTS: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pCopyActionTextNotSigned: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class CRYPT_PROVUI_FUNCS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var psUIData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pfnOnMoreInfoClick: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pfnOnMoreInfoClickDefault: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pfnOnAdvancedClick: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pfnOnAdvancedClickDefault: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class CRYPT_REGISTER_ACTIONID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(200, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val sInitProvider: CRYPT_TRUST_REG_ENTRY get() = memberAt(8L)
    val sObjectProvider: CRYPT_TRUST_REG_ENTRY get() = memberAt(32L)
    val sSignatureProvider: CRYPT_TRUST_REG_ENTRY get() = memberAt(56L)
    val sCertificateProvider: CRYPT_TRUST_REG_ENTRY get() = memberAt(80L)
    val sCertificatePolicyProvider: CRYPT_TRUST_REG_ENTRY get() = memberAt(104L)
    val sFinalPolicyProvider: CRYPT_TRUST_REG_ENTRY get() = memberAt(128L)
    val sTestPolicyProvider: CRYPT_TRUST_REG_ENTRY get() = memberAt(152L)
    val sCleanupProvider: CRYPT_TRUST_REG_ENTRY get() = memberAt(176L)
}

class CRYPT_TRUST_REG_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pwszDLLName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwszFunctionName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DRIVER_VER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1104, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwReserved1: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var dwReserved2: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var dwPlatform: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwVersion: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val wszVersion: CPointer<UShortVar> get() = arrayMemberAt(32L)
    val wszSignedBy: CPointer<UShortVar> get() = arrayMemberAt(552L)
    var pcSignerCertContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(1072L).value
        set(value) {
            memberAt<COpaquePointerVar>(1072L).value = value
        }
    val sOSVersionLow: DRIVER_VER_MAJORMINOR get() = memberAt(1080L)
    val sOSVersionHigh: DRIVER_VER_MAJORMINOR get() = memberAt(1088L)
    var dwBuildNumberLow: UInt
        get() = memberAt<UIntVar>(1096L).value
        set(value) {
            memberAt<UIntVar>(1096L).value = value
        }
    var dwBuildNumberHigh: UInt
        get() = memberAt<UIntVar>(1100L).value
        set(value) {
            memberAt<UIntVar>(1100L).value = value
        }
}

class DRIVER_VER_MAJORMINOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwMajor: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMinor: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class INTENT_TO_SEAL_ATTRIBUTE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var seal: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
}

class PROVDATA_SIP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val gSubject: GUID get() = memberAt(4L)
    var pSip: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pCATSip: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var psSipSubjectInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var psSipCATSubjectInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var psIndirectData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class SEALING_SIGNATURE_ATTRIBUTE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var signerIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val signatureAlgorithm: windows.win32.security.cryptography.CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(8L)
    val encryptedDigest: windows.win32.security.cryptography.CRYPT_INTEGER_BLOB get() = memberAt(32L)
}

class SEALING_TIMESTAMP_ATTRIBUTE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var signerIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val sealTimeStampToken: windows.win32.security.cryptography.CRYPT_INTEGER_BLOB get() = memberAt(8L)
}

class SPC_FINANCIAL_CRITERIA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var fFinancialInfoAvailable: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var fMeetsCriteria: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class SPC_IMAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var pImageLink: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val Bitmap: windows.win32.security.cryptography.CRYPT_INTEGER_BLOB get() = memberAt(8L)
    val Metafile: windows.win32.security.cryptography.CRYPT_INTEGER_BLOB get() = memberAt(24L)
    val EnhancedMetafile: windows.win32.security.cryptography.CRYPT_INTEGER_BLOB get() = memberAt(40L)
    val GifFile: windows.win32.security.cryptography.CRYPT_INTEGER_BLOB get() = memberAt(56L)
}

class SPC_INDIRECT_DATA_CONTENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val Data: windows.win32.security.cryptography.CRYPT_ATTRIBUTE_TYPE_VALUE get() = memberAt(0L)
    val DigestAlgorithm: windows.win32.security.cryptography.CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(24L)
    val Digest: windows.win32.security.cryptography.CRYPT_INTEGER_BLOB get() = memberAt(48L)
}

class SPC_LINK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(32, 8)

        var pwszUrl: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        val Moniker: SPC_SERIALIZED_OBJECT get() = memberAt(0L)
        var pwszFile: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var dwLinkChoice: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class SPC_PE_IMAGE_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val Flags: windows.win32.security.cryptography.CRYPT_BIT_BLOB get() = memberAt(0L)
    var pFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class SPC_SERIALIZED_OBJECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val ClassId: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val SerializedData: windows.win32.security.cryptography.CRYPT_INTEGER_BLOB get() = memberAt(16L)
}

class SPC_SIGINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    var dwSipVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val gSIPGuid: GUID get() = memberAt(4L)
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
    var dwReserved3: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwReserved4: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwReserved5: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class SPC_SP_AGENCY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pPolicyInformation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pwszPolicyDisplayText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pLogoImage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pLogoLink: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class SPC_SP_OPUS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pwszProgramName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pMoreInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pPublisherInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class SPC_STATEMENT_TYPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cKeyPurposeId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgpszKeyPurposeId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WINTRUST_BLOB_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val gSubject: GUID get() = memberAt(4L)
    var pcwszDisplayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cbMemObject: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pbMemObject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var cbMemSignedMsg: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var pbMemSignedMsg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class WINTRUST_CATALOG_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwCatalogVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pcwszCatalogFilePath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pcwszMemberTag: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pcwszMemberFilePath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var hMemberFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pbCalculatedFileHash: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var cbCalculatedFileHash: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var pcCatalogContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var hCatAdmin: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
}

class WINTRUST_CERT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pcwszDisplayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var psCertContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var chStores: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var pahStores: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var psftVerifyAsOf: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class WINTRUST_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pFile: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pCatalog: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pBlob: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pSgnr: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pCert: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pDetachedSig: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pPolicyCallbackData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pSIPClientData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwUIChoice: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var fdwRevocationChecks: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwUnionChoice: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(40L)
    var dwStateAction: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var hWVTStateData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pwszURLReference: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var dwProvFlags: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var dwUIContext: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var pSignatureSettings: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

typealias WINTRUST_DATA_PROVIDER_FLAGS = UInt

const val WTD_USE_IE4_TRUST_FLAG: UInt = 0x1u

const val WTD_NO_IE4_CHAIN_FLAG: UInt = 0x2u

const val WTD_NO_POLICY_USAGE_FLAG: UInt = 0x4u

const val WTD_REVOCATION_CHECK_NONE: UInt = 0x10u

const val WTD_REVOCATION_CHECK_END_CERT: UInt = 0x20u

const val WTD_REVOCATION_CHECK_CHAIN: UInt = 0x40u

const val WTD_REVOCATION_CHECK_CHAIN_EXCLUDE_ROOT: UInt = 0x80u

const val WTD_SAFER_FLAG: UInt = 0x100u

const val WTD_HASH_ONLY_FLAG: UInt = 0x200u

const val WTD_USE_DEFAULT_OSVER_CHECK: UInt = 0x400u

const val WTD_LIFETIME_SIGNING_FLAG: UInt = 0x800u

const val WTD_CACHE_ONLY_URL_RETRIEVAL: UInt = 0x1000u

const val WTD_DISABLE_MD2_MD4: UInt = 0x2000u

const val WTD_MOTW: UInt = 0x4000u

typealias WINTRUST_DATA_REVOCATION_CHECKS = UInt

const val WTD_REVOKE_NONE: UInt = 0x0u

const val WTD_REVOKE_WHOLECHAIN: UInt = 0x1u

typealias WINTRUST_DATA_STATE_ACTION = UInt

const val WTD_STATEACTION_IGNORE: UInt = 0x0u

const val WTD_STATEACTION_VERIFY: UInt = 0x1u

const val WTD_STATEACTION_CLOSE: UInt = 0x2u

const val WTD_STATEACTION_AUTO_CACHE: UInt = 0x3u

const val WTD_STATEACTION_AUTO_CACHE_FLUSH: UInt = 0x4u

typealias WINTRUST_DATA_UICHOICE = UInt

const val WTD_UI_ALL: UInt = 0x1u

const val WTD_UI_NONE: UInt = 0x2u

const val WTD_UI_NOBAD: UInt = 0x3u

const val WTD_UI_NOGOOD: UInt = 0x4u

typealias WINTRUST_DATA_UICONTEXT = UInt

const val WTD_UICONTEXT_EXECUTE: UInt = 0x0u

const val WTD_UICONTEXT_INSTALL: UInt = 0x1u

typealias WINTRUST_DATA_UNION_CHOICE = UInt

const val WTD_CHOICE_FILE: UInt = 0x1u

const val WTD_CHOICE_CATALOG: UInt = 0x2u

const val WTD_CHOICE_BLOB: UInt = 0x3u

const val WTD_CHOICE_SIGNER: UInt = 0x4u

const val WTD_CHOICE_CERT: UInt = 0x5u

class WINTRUST_DETACHED_SIG_BLOBS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbContentObject: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var pbContentObject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbSignatureObject: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pbSignatureObject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class WINTRUST_DETACHED_SIG_FILE_HANDLES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var hContentFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var hSignatureFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WINTRUST_DETACHED_SIG_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pDetachedSigHandles: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pDetachedSigBlobs: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwUnionChoice: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class WINTRUST_FILE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pcwszFilePath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pgKnownSubject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias WINTRUST_GET_DEFAULT_FOR_USAGE_ACTION = UInt

const val DWACTION_ALLOCANDFILL: UInt = 0x1u

const val DWACTION_FREE: UInt = 0x2u

typealias WINTRUST_POLICY_FLAGS = UInt

const val WTPF_TRUSTTEST: UInt = 0x20u

const val WTPF_TESTCANBEVALID: UInt = 0x80u

const val WTPF_IGNOREEXPIRATION: UInt = 0x100u

const val WTPF_IGNOREREVOKATION: UInt = 0x200u

const val WTPF_OFFLINEOK_IND: UInt = 0x400u

const val WTPF_OFFLINEOK_COM: UInt = 0x800u

const val WTPF_OFFLINEOKNBU_IND: UInt = 0x1000u

const val WTPF_OFFLINEOKNBU_COM: UInt = 0x2000u

const val WTPF_VERIFY_V1_OFF: UInt = 0x10000u

const val WTPF_IGNOREREVOCATIONONTS: UInt = 0x20000u

const val WTPF_ALLOWONLYPERTRUST: UInt = 0x40000u

class WINTRUST_SGNR_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pcwszDisplayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var psSignerInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var chStores: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var pahStores: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class WINTRUST_SIGNATURE_SETTINGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cSecondarySigs: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwVerifiedSigIndex: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pCryptoPolicy: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias WINTRUST_SIGNATURE_SETTINGS_FLAGS = UInt

const val WSS_VERIFY_SPECIFIC: UInt = 0x1u

const val WSS_GET_SECONDARY_SIG_COUNT: UInt = 0x2u

class WIN_CERTIFICATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wRevision: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var wCertificateType: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    val bCertificate: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class WIN_SPUB_TRUSTED_PUBLISHER_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var hClientToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lpCertificate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WIN_TRUST_ACTDATA_CONTEXT_WITH_SUBJECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var hClientToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var SubjectType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Subject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class WIN_TRUST_ACTDATA_SUBJECT_ONLY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var SubjectType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Subject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WIN_TRUST_SUBJECT_FILE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var hFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lpPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WIN_TRUST_SUBJECT_FILE_AND_DISPLAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var hFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lpPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpDisplayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class WTD_GENERIC_CHAIN_POLICY_CREATE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var cbStruct: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var cbSize: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var hChainEngine: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pChainPara: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var pvReserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class WTD_GENERIC_CHAIN_POLICY_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var cbStruct: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var cbSize: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var pSignerChainInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pCounterSignerChainInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pfnPolicyCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pvPolicyArg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class WTD_GENERIC_CHAIN_POLICY_SIGNER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var cbStruct: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var cbSize: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var pChainContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwSignerType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pMsgSignerInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var cCounterSigner: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var rgpCounterSigner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

