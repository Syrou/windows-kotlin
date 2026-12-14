@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.security.credentials

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(127)

const val CRED_MAX_CREDENTIAL_BLOB_SIZE: UInt = 0xa00u

const val CRED_MAX_USERNAME_LENGTH: UInt = 0x201u

const val CRED_MAX_DOMAIN_TARGET_NAME_LENGTH: UInt = 0x151u

const val FILE_DEVICE_SMARTCARD: UInt = 0x31u

val GUID_DEVINTERFACE_SMARTCARD_READER: CValue<GUID> get() = guidOf(0x50dd5230u, 0xba8au, 0x11d1u, 0xbf5d0000f805f530uL)

const val SCARD_ATR_LENGTH: UInt = 0x21u

const val SCARD_PROTOCOL_UNDEFINED: UInt = 0x0u

const val SCARD_PROTOCOL_T0: UInt = 0x1u

const val SCARD_PROTOCOL_T1: UInt = 0x2u

const val SCARD_PROTOCOL_RAW: UInt = 0x10000u

const val SCARD_PROTOCOL_DEFAULT: UInt = 0x80000000u

const val SCARD_PROTOCOL_OPTIMAL: UInt = 0x0u

const val SCARD_POWER_DOWN: UInt = 0x0u

const val SCARD_COLD_RESET: UInt = 0x1u

const val SCARD_WARM_RESET: UInt = 0x2u

const val MAXIMUM_ATTR_STRING_LENGTH: UInt = 0x20u

const val MAXIMUM_SMARTCARD_READERS: UInt = 0xau

const val SCARD_CLASS_VENDOR_INFO: UInt = 0x1u

const val SCARD_CLASS_COMMUNICATIONS: UInt = 0x2u

const val SCARD_CLASS_PROTOCOL: UInt = 0x3u

const val SCARD_CLASS_POWER_MGMT: UInt = 0x4u

const val SCARD_CLASS_SECURITY: UInt = 0x5u

const val SCARD_CLASS_MECHANICAL: UInt = 0x6u

const val SCARD_CLASS_VENDOR_DEFINED: UInt = 0x7u

const val SCARD_CLASS_IFD_PROTOCOL: UInt = 0x8u

const val SCARD_CLASS_ICC_STATE: UInt = 0x9u

const val SCARD_CLASS_PERF: UInt = 0x7ffeu

const val SCARD_CLASS_SYSTEM: UInt = 0x7fffu

const val SCARD_T0_HEADER_LENGTH: UInt = 0x7u

const val SCARD_T0_CMD_LENGTH: UInt = 0x5u

const val SCARD_T1_PROLOGUE_LENGTH: UInt = 0x3u

const val SCARD_T1_EPILOGUE_LENGTH: UInt = 0x2u

const val SCARD_T1_EPILOGUE_LENGTH_LRC: UInt = 0x1u

const val SCARD_T1_MAX_IFS: UInt = 0xfeu

const val SCARD_UNKNOWN: UInt = 0x0u

const val SCARD_ABSENT: UInt = 0x1u

const val SCARD_PRESENT: UInt = 0x2u

const val SCARD_SWALLOWED: UInt = 0x3u

const val SCARD_POWERED: UInt = 0x4u

const val SCARD_NEGOTIABLE: UInt = 0x5u

const val SCARD_SPECIFIC: UInt = 0x6u

const val SCARD_READER_SWALLOWS: UInt = 0x1u

const val SCARD_READER_EJECTS: UInt = 0x2u

const val SCARD_READER_CONFISCATES: UInt = 0x4u

const val SCARD_READER_CONTACTLESS: UInt = 0x8u

const val SCARD_READER_TYPE_SERIAL: UInt = 0x1u

const val SCARD_READER_TYPE_PARALELL: UInt = 0x2u

const val SCARD_READER_TYPE_KEYBOARD: UInt = 0x4u

const val SCARD_READER_TYPE_SCSI: UInt = 0x8u

const val SCARD_READER_TYPE_IDE: UInt = 0x10u

const val SCARD_READER_TYPE_USB: UInt = 0x20u

const val SCARD_READER_TYPE_PCMCIA: UInt = 0x40u

const val SCARD_READER_TYPE_TPM: UInt = 0x80u

const val SCARD_READER_TYPE_NFC: UInt = 0x100u

const val SCARD_READER_TYPE_UICC: UInt = 0x200u

const val SCARD_READER_TYPE_NGC: UInt = 0x400u

const val SCARD_READER_TYPE_EMBEDDEDSE: UInt = 0x800u

const val SCARD_READER_TYPE_VENDOR: UInt = 0xf0u

const val STATUS_LOGON_FAILURE: Int = -1073741715

const val STATUS_WRONG_PASSWORD: Int = -1073741718

const val STATUS_PASSWORD_EXPIRED: Int = -1073741711

const val STATUS_PASSWORD_MUST_CHANGE: Int = -1073741276

const val STATUS_DOWNGRADE_DETECTED: Int = -1073740920

const val STATUS_AUTHENTICATION_FIREWALL_FAILED: Int = -1073740781

const val STATUS_ACCOUNT_DISABLED: Int = -1073741710

const val STATUS_ACCOUNT_RESTRICTION: Int = -1073741714

const val STATUS_ACCOUNT_LOCKED_OUT: Int = -1073741260

const val STATUS_ACCOUNT_EXPIRED: Int = -1073741421

const val STATUS_LOGON_TYPE_NOT_GRANTED: Int = -1073741477

const val STATUS_NO_SUCH_LOGON_SESSION: Int = -1073741729

const val STATUS_NO_SUCH_USER: Int = -1073741724

const val CRED_MAX_STRING_LENGTH: UInt = 0x100u

const val CRED_MAX_GENERIC_TARGET_NAME_LENGTH: UInt = 0x7fffu

const val CRED_MAX_TARGETNAME_NAMESPACE_LENGTH: UInt = 0x100u

const val CRED_MAX_TARGETNAME_ATTRIBUTE_LENGTH: UInt = 0x100u

const val CRED_MAX_VALUE_SIZE: UInt = 0x100u

const val CRED_MAX_ATTRIBUTES: UInt = 0x40u

const val CRED_SESSION_WILDCARD_NAME_W: String = "*Session"

const val CRED_SESSION_WILDCARD_NAME_A: String = "*Session"

const val CRED_TARGETNAME_DOMAIN_NAMESPACE_W: String = "Domain"

const val CRED_TARGETNAME_DOMAIN_NAMESPACE_A: String = "Domain"

const val CRED_TARGETNAME_LEGACYGENERIC_NAMESPACE_W: String = "LegacyGeneric"

const val CRED_TARGETNAME_LEGACYGENERIC_NAMESPACE_A: String = "LegacyGeneric"

const val CRED_TARGETNAME_ATTRIBUTE_TARGET_W: String = "target"

const val CRED_TARGETNAME_ATTRIBUTE_TARGET_A: String = "target"

const val CRED_TARGETNAME_ATTRIBUTE_NAME_W: String = "name"

const val CRED_TARGETNAME_ATTRIBUTE_NAME_A: String = "name"

const val CRED_TARGETNAME_ATTRIBUTE_BATCH_W: String = "batch"

const val CRED_TARGETNAME_ATTRIBUTE_BATCH_A: String = "batch"

const val CRED_TARGETNAME_ATTRIBUTE_INTERACTIVE_W: String = "interactive"

const val CRED_TARGETNAME_ATTRIBUTE_INTERACTIVE_A: String = "interactive"

const val CRED_TARGETNAME_ATTRIBUTE_SERVICE_W: String = "service"

const val CRED_TARGETNAME_ATTRIBUTE_SERVICE_A: String = "service"

const val CRED_TARGETNAME_ATTRIBUTE_NETWORK_W: String = "network"

const val CRED_TARGETNAME_ATTRIBUTE_NETWORK_A: String = "network"

const val CRED_TARGETNAME_ATTRIBUTE_NETWORKCLEARTEXT_W: String = "networkcleartext"

const val CRED_TARGETNAME_ATTRIBUTE_NETWORKCLEARTEXT_A: String = "networkcleartext"

const val CRED_TARGETNAME_ATTRIBUTE_REMOTEINTERACTIVE_W: String = "remoteinteractive"

const val CRED_TARGETNAME_ATTRIBUTE_REMOTEINTERACTIVE_A: String = "remoteinteractive"

const val CRED_TARGETNAME_ATTRIBUTE_CACHEDINTERACTIVE_W: String = "cachedinteractive"

const val CRED_TARGETNAME_ATTRIBUTE_CACHEDINTERACTIVE_A: String = "cachedinteractive"

const val CRED_SESSION_WILDCARD_NAME: String = "*Session"

const val CRED_TARGETNAME_DOMAIN_NAMESPACE: String = "Domain"

const val CRED_TARGETNAME_ATTRIBUTE_NAME: String = "name"

const val CRED_TARGETNAME_ATTRIBUTE_TARGET: String = "target"

const val CRED_TARGETNAME_ATTRIBUTE_BATCH: String = "batch"

const val CRED_TARGETNAME_ATTRIBUTE_INTERACTIVE: String = "interactive"

const val CRED_TARGETNAME_ATTRIBUTE_SERVICE: String = "service"

const val CRED_TARGETNAME_ATTRIBUTE_NETWORK: String = "network"

const val CRED_TARGETNAME_ATTRIBUTE_NETWORKCLEARTEXT: String = "networkcleartext"

const val CRED_TARGETNAME_ATTRIBUTE_REMOTEINTERACTIVE: String = "remoteinteractive"

const val CRED_TARGETNAME_ATTRIBUTE_CACHEDINTERACTIVE: String = "cachedinteractive"

const val CRED_LOGON_TYPES_MASK: UInt = 0xf000u

const val CRED_TI_SERVER_FORMAT_UNKNOWN: UInt = 0x1u

const val CRED_TI_DOMAIN_FORMAT_UNKNOWN: UInt = 0x2u

const val CRED_TI_ONLY_PASSWORD_REQUIRED: UInt = 0x4u

const val CRED_TI_USERNAME_TARGET: UInt = 0x8u

const val CRED_TI_CREATE_EXPLICIT_CRED: UInt = 0x10u

const val CRED_TI_WORKGROUP_MEMBER: UInt = 0x20u

const val CRED_TI_DNSTREE_IS_DFS_SERVER: UInt = 0x40u

const val CRED_TI_VALID_FLAGS: UInt = 0xf07fu

const val CERT_HASH_LENGTH: UInt = 0x14u

const val CREDUI_MAX_MESSAGE_LENGTH: UInt = 0x400u

const val CREDUI_MAX_CAPTION_LENGTH: UInt = 0x80u

const val CREDUI_MAX_GENERIC_TARGET_LENGTH: UInt = 0x7fffu

const val CREDUI_MAX_DOMAIN_TARGET_LENGTH: UInt = 0x151u

const val CREDUI_MAX_USERNAME_LENGTH: UInt = 0x201u

const val CREDUIWIN_USE_V2: UInt = 0x40u

const val CREDUIWIN_IGNORE_CLOUDAUTHORITY_NAME: UInt = 0x40000u

const val CREDUIWIN_DOWNLEVEL_HELLO_AS_SMART_CARD: UInt = 0x80000000u

const val BACK_BUTTON_IDENTIFY_AUTH_PACKAGE: UInt = 0xcad00001u

const val CREDUI_FOOTER_LINK_AUTHPACKAGE_ID: UInt = 0xcad0002u

const val CREDUI_PICKERSCREEN_AUTHPACKAGE_ID: UInt = 0xcad0003u

const val CRED_PRESERVE_CREDENTIAL_BLOB: UInt = 0x1u

const val CRED_CACHE_TARGET_INFORMATION: UInt = 0x1u

const val CRED_ALLOW_NAME_RESOLUTION: UInt = 0x1u

const val CRED_PROTECT_AS_SELF: UInt = 0x1u

const val CRED_PROTECT_TO_SYSTEM: UInt = 0x2u

const val CRED_UNPROTECT_AS_SELF: UInt = 0x1u

const val CRED_UNPROTECT_ALLOW_TO_SYSTEM: UInt = 0x2u

const val SCARD_SCOPE_TERMINAL: UInt = 0x1u

const val SCARD_ALL_READERS: String = "SCard\$AllReaders\u000000"

const val SCARD_DEFAULT_READERS: String = "SCard\$DefaultReaders\u000000"

const val SCARD_LOCAL_READERS: String = "SCard\$LocalReaders\u000000"

const val SCARD_SYSTEM_READERS: String = "SCard\$SystemReaders\u000000"

const val SCARD_PROVIDER_PRIMARY: UInt = 0x1u

const val SCARD_PROVIDER_CSP: UInt = 0x2u

const val SCARD_PROVIDER_KSP: UInt = 0x3u

const val SCARD_STATE_UNPOWERED: UInt = 0x400u

const val SCARD_SHARE_EXCLUSIVE: UInt = 0x1u

const val SCARD_SHARE_SHARED: UInt = 0x2u

const val SCARD_SHARE_DIRECT: UInt = 0x3u

const val SCARD_LEAVE_CARD: UInt = 0x0u

const val SCARD_RESET_CARD: UInt = 0x1u

const val SCARD_UNPOWER_CARD: UInt = 0x2u

const val SCARD_EJECT_CARD: UInt = 0x3u

const val SC_DLG_MINIMAL_UI: UInt = 0x1u

const val SC_DLG_NO_UI: UInt = 0x2u

const val SC_DLG_FORCE_UI: UInt = 0x4u

const val SCERR_NOCARDNAME: UInt = 0x4000u

const val SCERR_NOGUIDS: UInt = 0x8000u

const val SCARD_AUDIT_CHV_FAILURE: UInt = 0x0u

const val SCARD_AUDIT_CHV_SUCCESS: UInt = 0x1u

const val CREDSSP_NAME: String = "CREDSSP"

const val TS_SSP_NAME_A: String = "TSSSP"

const val TS_SSP_NAME: String = "TSSSP"

const val szOID_TS_KP_TS_SERVER_AUTH: String = "1.3.6.1.4.1.311.54.1.2"

const val CREDSSP_SERVER_AUTH_NEGOTIATE: UInt = 0x1u

const val CREDSSP_SERVER_AUTH_CERTIFICATE: UInt = 0x2u

const val CREDSSP_SERVER_AUTH_LOOPBACK: UInt = 0x4u

const val SECPKG_ALT_ATTR: UInt = 0x80000000u

const val SECPKG_ATTR_C_FULL_IDENT_TOKEN: UInt = 0x80000085u

const val CREDSSP_CRED_EX_VERSION: UInt = 0x0u

const val CREDSSP_FLAG_REDIRECT: UInt = 0x1u

fun KeyCredentialManagerGetOperationErrorStates(keyCredentialManagerOperationType: Int, isReady: CPointer<*>?, keyCredentialManagerOperationErrorStates: CPointer<*>?): Int = proc(procs, 0, "KeyCredMgr.dll", "KeyCredentialManagerGetOperationErrorStates").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(keyCredentialManagerOperationType, address(isReady), address(keyCredentialManagerOperationErrorStates))

fun KeyCredentialManagerGetOperationErrorStates(keyCredentialManagerOperationType: Int, isReady: CValuesRef<*>?, keyCredentialManagerOperationErrorStates: CValuesRef<*>?): Int = memScoped { KeyCredentialManagerGetOperationErrorStates(keyCredentialManagerOperationType, isReady?.getPointer(this), keyCredentialManagerOperationErrorStates?.getPointer(this)) }

fun KeyCredentialManagerShowUIOperation(hWndOwner: CPointer<*>?, keyCredentialManagerOperationType: Int): Int = proc(procs, 1, "KeyCredMgr.dll", "KeyCredentialManagerShowUIOperation").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hWndOwner), keyCredentialManagerOperationType)

fun KeyCredentialManagerShowUIOperation(hWndOwner: CValuesRef<*>?, keyCredentialManagerOperationType: Int): Int = memScoped { KeyCredentialManagerShowUIOperation(hWndOwner?.getPointer(this), keyCredentialManagerOperationType) }

fun KeyCredentialManagerGetInformation(keyCredentialManagerInfo: CPointer<*>?): Int = proc(procs, 2, "KeyCredMgr.dll", "KeyCredentialManagerGetInformation").toCPointer<CFunction<(Long) -> Int>>()!!(address(keyCredentialManagerInfo))

fun KeyCredentialManagerGetInformation(keyCredentialManagerInfo: CValuesRef<*>?): Int = memScoped { KeyCredentialManagerGetInformation(keyCredentialManagerInfo?.getPointer(this)) }

fun KeyCredentialManagerFreeInformation(keyCredentialManagerInfo: CPointer<*>?): Unit = proc(procs, 3, "KeyCredMgr.dll", "KeyCredentialManagerFreeInformation").toCPointer<CFunction<(Long) -> Unit>>()!!(address(keyCredentialManagerInfo))

fun KeyCredentialManagerFreeInformation(keyCredentialManagerInfo: CValuesRef<*>?): Unit = memScoped { KeyCredentialManagerFreeInformation(keyCredentialManagerInfo?.getPointer(this)) }

fun CredWriteW(Credential: CPointer<*>?, Flags: UInt): Int = proc(procs, 4, "ADVAPI32.dll", "CredWriteW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(Credential), Flags.toInt())

fun CredWriteW(Credential: CValuesRef<*>?, Flags: UInt): Int = memScoped { CredWriteW(Credential?.getPointer(this), Flags) }

fun CredWriteA(Credential: CPointer<*>?, Flags: UInt): Int = proc(procs, 5, "ADVAPI32.dll", "CredWriteA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(Credential), Flags.toInt())

fun CredWriteA(Credential: CValuesRef<*>?, Flags: UInt): Int = memScoped { CredWriteA(Credential?.getPointer(this), Flags) }

fun CredReadW(TargetName: CPointer<*>?, Type: UInt, Flags: UInt, Credential: CPointer<*>?): Int = proc(procs, 6, "ADVAPI32.dll", "CredReadW").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(TargetName), Type.toInt(), Flags.toInt(), address(Credential))

fun CredReadW(TargetName: CValuesRef<*>?, Type: UInt, Flags: UInt, Credential: CValuesRef<*>?): Int = memScoped { CredReadW(TargetName?.getPointer(this), Type, Flags, Credential?.getPointer(this)) }

fun CredReadA(TargetName: CPointer<*>?, Type: UInt, Flags: UInt, Credential: CPointer<*>?): Int = proc(procs, 7, "ADVAPI32.dll", "CredReadA").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(TargetName), Type.toInt(), Flags.toInt(), address(Credential))

fun CredReadA(TargetName: CValuesRef<*>?, Type: UInt, Flags: UInt, Credential: CValuesRef<*>?): Int = memScoped { CredReadA(TargetName?.getPointer(this), Type, Flags, Credential?.getPointer(this)) }

fun CredEnumerateW(Filter: CPointer<*>?, Flags: UInt, Count: CPointer<*>?, Credential: CPointer<*>?): Int = proc(procs, 8, "ADVAPI32.dll", "CredEnumerateW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(Filter), Flags.toInt(), address(Count), address(Credential))

fun CredEnumerateW(Filter: CValuesRef<*>?, Flags: UInt, Count: CValuesRef<*>?, Credential: CValuesRef<*>?): Int = memScoped { CredEnumerateW(Filter?.getPointer(this), Flags, Count?.getPointer(this), Credential?.getPointer(this)) }

fun CredEnumerateA(Filter: CPointer<*>?, Flags: UInt, Count: CPointer<*>?, Credential: CPointer<*>?): Int = proc(procs, 9, "ADVAPI32.dll", "CredEnumerateA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(Filter), Flags.toInt(), address(Count), address(Credential))

fun CredEnumerateA(Filter: CValuesRef<*>?, Flags: UInt, Count: CValuesRef<*>?, Credential: CValuesRef<*>?): Int = memScoped { CredEnumerateA(Filter?.getPointer(this), Flags, Count?.getPointer(this), Credential?.getPointer(this)) }

fun CredWriteDomainCredentialsW(TargetInfo: CPointer<*>?, Credential: CPointer<*>?, Flags: UInt): Int = proc(procs, 10, "ADVAPI32.dll", "CredWriteDomainCredentialsW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(TargetInfo), address(Credential), Flags.toInt())

fun CredWriteDomainCredentialsW(TargetInfo: CValuesRef<*>?, Credential: CValuesRef<*>?, Flags: UInt): Int = memScoped { CredWriteDomainCredentialsW(TargetInfo?.getPointer(this), Credential?.getPointer(this), Flags) }

fun CredWriteDomainCredentialsA(TargetInfo: CPointer<*>?, Credential: CPointer<*>?, Flags: UInt): Int = proc(procs, 11, "ADVAPI32.dll", "CredWriteDomainCredentialsA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(TargetInfo), address(Credential), Flags.toInt())

fun CredWriteDomainCredentialsA(TargetInfo: CValuesRef<*>?, Credential: CValuesRef<*>?, Flags: UInt): Int = memScoped { CredWriteDomainCredentialsA(TargetInfo?.getPointer(this), Credential?.getPointer(this), Flags) }

fun CredReadDomainCredentialsW(TargetInfo: CPointer<*>?, Flags: UInt, Count: CPointer<*>?, Credential: CPointer<*>?): Int = proc(procs, 12, "ADVAPI32.dll", "CredReadDomainCredentialsW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(TargetInfo), Flags.toInt(), address(Count), address(Credential))

fun CredReadDomainCredentialsW(TargetInfo: CValuesRef<*>?, Flags: UInt, Count: CValuesRef<*>?, Credential: CValuesRef<*>?): Int = memScoped { CredReadDomainCredentialsW(TargetInfo?.getPointer(this), Flags, Count?.getPointer(this), Credential?.getPointer(this)) }

fun CredReadDomainCredentialsA(TargetInfo: CPointer<*>?, Flags: UInt, Count: CPointer<*>?, Credential: CPointer<*>?): Int = proc(procs, 13, "ADVAPI32.dll", "CredReadDomainCredentialsA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(TargetInfo), Flags.toInt(), address(Count), address(Credential))

fun CredReadDomainCredentialsA(TargetInfo: CValuesRef<*>?, Flags: UInt, Count: CValuesRef<*>?, Credential: CValuesRef<*>?): Int = memScoped { CredReadDomainCredentialsA(TargetInfo?.getPointer(this), Flags, Count?.getPointer(this), Credential?.getPointer(this)) }

fun CredDeleteW(TargetName: CPointer<*>?, Type: UInt, Flags: UInt): Int = proc(procs, 14, "ADVAPI32.dll", "CredDeleteW").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(TargetName), Type.toInt(), Flags.toInt())

fun CredDeleteW(TargetName: CValuesRef<*>?, Type: UInt, Flags: UInt): Int = memScoped { CredDeleteW(TargetName?.getPointer(this), Type, Flags) }

fun CredDeleteA(TargetName: CPointer<*>?, Type: UInt, Flags: UInt): Int = proc(procs, 15, "ADVAPI32.dll", "CredDeleteA").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(TargetName), Type.toInt(), Flags.toInt())

fun CredDeleteA(TargetName: CValuesRef<*>?, Type: UInt, Flags: UInt): Int = memScoped { CredDeleteA(TargetName?.getPointer(this), Type, Flags) }

fun CredRenameW(OldTargetName: CPointer<*>?, NewTargetName: CPointer<*>?, Type: UInt, Flags: UInt): Int = proc(procs, 16, "ADVAPI32.dll", "CredRenameW").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(OldTargetName), address(NewTargetName), Type.toInt(), Flags.toInt())

fun CredRenameW(OldTargetName: CValuesRef<*>?, NewTargetName: CValuesRef<*>?, Type: UInt, Flags: UInt): Int = memScoped { CredRenameW(OldTargetName?.getPointer(this), NewTargetName?.getPointer(this), Type, Flags) }

fun CredRenameA(OldTargetName: CPointer<*>?, NewTargetName: CPointer<*>?, Type: UInt, Flags: UInt): Int = proc(procs, 17, "ADVAPI32.dll", "CredRenameA").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(OldTargetName), address(NewTargetName), Type.toInt(), Flags.toInt())

fun CredRenameA(OldTargetName: CValuesRef<*>?, NewTargetName: CValuesRef<*>?, Type: UInt, Flags: UInt): Int = memScoped { CredRenameA(OldTargetName?.getPointer(this), NewTargetName?.getPointer(this), Type, Flags) }

fun CredGetTargetInfoW(TargetName: CPointer<*>?, Flags: UInt, TargetInfo: CPointer<*>?): Int = proc(procs, 18, "ADVAPI32.dll", "CredGetTargetInfoW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(TargetName), Flags.toInt(), address(TargetInfo))

fun CredGetTargetInfoW(TargetName: CValuesRef<*>?, Flags: UInt, TargetInfo: CValuesRef<*>?): Int = memScoped { CredGetTargetInfoW(TargetName?.getPointer(this), Flags, TargetInfo?.getPointer(this)) }

fun CredGetTargetInfoA(TargetName: CPointer<*>?, Flags: UInt, TargetInfo: CPointer<*>?): Int = proc(procs, 19, "ADVAPI32.dll", "CredGetTargetInfoA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(TargetName), Flags.toInt(), address(TargetInfo))

fun CredGetTargetInfoA(TargetName: CValuesRef<*>?, Flags: UInt, TargetInfo: CValuesRef<*>?): Int = memScoped { CredGetTargetInfoA(TargetName?.getPointer(this), Flags, TargetInfo?.getPointer(this)) }

fun CredMarshalCredentialW(CredType: Int, Credential: CPointer<*>?, MarshaledCredential: CPointer<*>?): Int = proc(procs, 20, "ADVAPI32.dll", "CredMarshalCredentialW").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(CredType, address(Credential), address(MarshaledCredential))

fun CredMarshalCredentialW(CredType: Int, Credential: CValuesRef<*>?, MarshaledCredential: CValuesRef<*>?): Int = memScoped { CredMarshalCredentialW(CredType, Credential?.getPointer(this), MarshaledCredential?.getPointer(this)) }

fun CredMarshalCredentialA(CredType: Int, Credential: CPointer<*>?, MarshaledCredential: CPointer<*>?): Int = proc(procs, 21, "ADVAPI32.dll", "CredMarshalCredentialA").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(CredType, address(Credential), address(MarshaledCredential))

fun CredMarshalCredentialA(CredType: Int, Credential: CValuesRef<*>?, MarshaledCredential: CValuesRef<*>?): Int = memScoped { CredMarshalCredentialA(CredType, Credential?.getPointer(this), MarshaledCredential?.getPointer(this)) }

fun CredUnmarshalCredentialW(MarshaledCredential: CPointer<*>?, CredType: CPointer<*>?, Credential: CPointer<*>?): Int = proc(procs, 22, "ADVAPI32.dll", "CredUnmarshalCredentialW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(MarshaledCredential), address(CredType), address(Credential))

fun CredUnmarshalCredentialW(MarshaledCredential: CValuesRef<*>?, CredType: CValuesRef<*>?, Credential: CValuesRef<*>?): Int = memScoped { CredUnmarshalCredentialW(MarshaledCredential?.getPointer(this), CredType?.getPointer(this), Credential?.getPointer(this)) }

fun CredUnmarshalCredentialA(MarshaledCredential: CPointer<*>?, CredType: CPointer<*>?, Credential: CPointer<*>?): Int = proc(procs, 23, "ADVAPI32.dll", "CredUnmarshalCredentialA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(MarshaledCredential), address(CredType), address(Credential))

fun CredUnmarshalCredentialA(MarshaledCredential: CValuesRef<*>?, CredType: CValuesRef<*>?, Credential: CValuesRef<*>?): Int = memScoped { CredUnmarshalCredentialA(MarshaledCredential?.getPointer(this), CredType?.getPointer(this), Credential?.getPointer(this)) }

fun CredIsMarshaledCredentialW(MarshaledCredential: CPointer<*>?): Int = proc(procs, 24, "ADVAPI32.dll", "CredIsMarshaledCredentialW").toCPointer<CFunction<(Long) -> Int>>()!!(address(MarshaledCredential))

fun CredIsMarshaledCredentialW(MarshaledCredential: CValuesRef<*>?): Int = memScoped { CredIsMarshaledCredentialW(MarshaledCredential?.getPointer(this)) }

fun CredIsMarshaledCredentialA(MarshaledCredential: CPointer<*>?): Int = proc(procs, 25, "ADVAPI32.dll", "CredIsMarshaledCredentialA").toCPointer<CFunction<(Long) -> Int>>()!!(address(MarshaledCredential))

fun CredIsMarshaledCredentialA(MarshaledCredential: CValuesRef<*>?): Int = memScoped { CredIsMarshaledCredentialA(MarshaledCredential?.getPointer(this)) }

fun CredUnPackAuthenticationBufferW(dwFlags: UInt, pAuthBuffer: CPointer<*>?, cbAuthBuffer: UInt, pszUserName: CPointer<*>?, pcchMaxUserName: CPointer<*>?, pszDomainName: CPointer<*>?, pcchMaxDomainName: CPointer<*>?, pszPassword: CPointer<*>?, pcchMaxPassword: CPointer<*>?): Int = proc(procs, 26, "credui.dll", "CredUnPackAuthenticationBufferW").toCPointer<CFunction<(Int, Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(pAuthBuffer), cbAuthBuffer.toInt(), address(pszUserName), address(pcchMaxUserName), address(pszDomainName), address(pcchMaxDomainName), address(pszPassword), address(pcchMaxPassword))

fun CredUnPackAuthenticationBufferW(dwFlags: UInt, pAuthBuffer: CValuesRef<*>?, cbAuthBuffer: UInt, pszUserName: CValuesRef<*>?, pcchMaxUserName: CValuesRef<*>?, pszDomainName: CValuesRef<*>?, pcchMaxDomainName: CValuesRef<*>?, pszPassword: CValuesRef<*>?, pcchMaxPassword: CValuesRef<*>?): Int = memScoped { CredUnPackAuthenticationBufferW(dwFlags, pAuthBuffer?.getPointer(this), cbAuthBuffer, pszUserName?.getPointer(this), pcchMaxUserName?.getPointer(this), pszDomainName?.getPointer(this), pcchMaxDomainName?.getPointer(this), pszPassword?.getPointer(this), pcchMaxPassword?.getPointer(this)) }

fun CredUnPackAuthenticationBufferA(dwFlags: UInt, pAuthBuffer: CPointer<*>?, cbAuthBuffer: UInt, pszUserName: CPointer<*>?, pcchlMaxUserName: CPointer<*>?, pszDomainName: CPointer<*>?, pcchMaxDomainName: CPointer<*>?, pszPassword: CPointer<*>?, pcchMaxPassword: CPointer<*>?): Int = proc(procs, 27, "credui.dll", "CredUnPackAuthenticationBufferA").toCPointer<CFunction<(Int, Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(pAuthBuffer), cbAuthBuffer.toInt(), address(pszUserName), address(pcchlMaxUserName), address(pszDomainName), address(pcchMaxDomainName), address(pszPassword), address(pcchMaxPassword))

fun CredUnPackAuthenticationBufferA(dwFlags: UInt, pAuthBuffer: CValuesRef<*>?, cbAuthBuffer: UInt, pszUserName: CValuesRef<*>?, pcchlMaxUserName: CValuesRef<*>?, pszDomainName: CValuesRef<*>?, pcchMaxDomainName: CValuesRef<*>?, pszPassword: CValuesRef<*>?, pcchMaxPassword: CValuesRef<*>?): Int = memScoped { CredUnPackAuthenticationBufferA(dwFlags, pAuthBuffer?.getPointer(this), cbAuthBuffer, pszUserName?.getPointer(this), pcchlMaxUserName?.getPointer(this), pszDomainName?.getPointer(this), pcchMaxDomainName?.getPointer(this), pszPassword?.getPointer(this), pcchMaxPassword?.getPointer(this)) }

fun CredPackAuthenticationBufferW(dwFlags: UInt, pszUserName: CPointer<*>?, pszPassword: CPointer<*>?, pPackedCredentials: CPointer<*>?, pcbPackedCredentials: CPointer<*>?): Int = proc(procs, 28, "credui.dll", "CredPackAuthenticationBufferW").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(pszUserName), address(pszPassword), address(pPackedCredentials), address(pcbPackedCredentials))

fun CredPackAuthenticationBufferW(dwFlags: UInt, pszUserName: CValuesRef<*>?, pszPassword: CValuesRef<*>?, pPackedCredentials: CValuesRef<*>?, pcbPackedCredentials: CValuesRef<*>?): Int = memScoped { CredPackAuthenticationBufferW(dwFlags, pszUserName?.getPointer(this), pszPassword?.getPointer(this), pPackedCredentials?.getPointer(this), pcbPackedCredentials?.getPointer(this)) }

fun CredPackAuthenticationBufferA(dwFlags: UInt, pszUserName: CPointer<*>?, pszPassword: CPointer<*>?, pPackedCredentials: CPointer<*>?, pcbPackedCredentials: CPointer<*>?): Int = proc(procs, 29, "credui.dll", "CredPackAuthenticationBufferA").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(pszUserName), address(pszPassword), address(pPackedCredentials), address(pcbPackedCredentials))

fun CredPackAuthenticationBufferA(dwFlags: UInt, pszUserName: CValuesRef<*>?, pszPassword: CValuesRef<*>?, pPackedCredentials: CValuesRef<*>?, pcbPackedCredentials: CValuesRef<*>?): Int = memScoped { CredPackAuthenticationBufferA(dwFlags, pszUserName?.getPointer(this), pszPassword?.getPointer(this), pPackedCredentials?.getPointer(this), pcbPackedCredentials?.getPointer(this)) }

fun CredProtectW(fAsSelf: Int, pszCredentials: CPointer<*>?, cchCredentials: UInt, pszProtectedCredentials: CPointer<*>?, pcchMaxChars: CPointer<*>?, ProtectionType: CPointer<*>?): Int = proc(procs, 30, "ADVAPI32.dll", "CredProtectW").toCPointer<CFunction<(Int, Long, Int, Long, Long, Long) -> Int>>()!!(fAsSelf, address(pszCredentials), cchCredentials.toInt(), address(pszProtectedCredentials), address(pcchMaxChars), address(ProtectionType))

fun CredProtectW(fAsSelf: Int, pszCredentials: CValuesRef<*>?, cchCredentials: UInt, pszProtectedCredentials: CValuesRef<*>?, pcchMaxChars: CValuesRef<*>?, ProtectionType: CValuesRef<*>?): Int = memScoped { CredProtectW(fAsSelf, pszCredentials?.getPointer(this), cchCredentials, pszProtectedCredentials?.getPointer(this), pcchMaxChars?.getPointer(this), ProtectionType?.getPointer(this)) }

fun CredProtectA(fAsSelf: Int, pszCredentials: CPointer<*>?, cchCredentials: UInt, pszProtectedCredentials: CPointer<*>?, pcchMaxChars: CPointer<*>?, ProtectionType: CPointer<*>?): Int = proc(procs, 31, "ADVAPI32.dll", "CredProtectA").toCPointer<CFunction<(Int, Long, Int, Long, Long, Long) -> Int>>()!!(fAsSelf, address(pszCredentials), cchCredentials.toInt(), address(pszProtectedCredentials), address(pcchMaxChars), address(ProtectionType))

fun CredProtectA(fAsSelf: Int, pszCredentials: CValuesRef<*>?, cchCredentials: UInt, pszProtectedCredentials: CValuesRef<*>?, pcchMaxChars: CValuesRef<*>?, ProtectionType: CValuesRef<*>?): Int = memScoped { CredProtectA(fAsSelf, pszCredentials?.getPointer(this), cchCredentials, pszProtectedCredentials?.getPointer(this), pcchMaxChars?.getPointer(this), ProtectionType?.getPointer(this)) }

fun CredUnprotectW(fAsSelf: Int, pszProtectedCredentials: CPointer<*>?, cchProtectedCredentials: UInt, pszCredentials: CPointer<*>?, pcchMaxChars: CPointer<*>?): Int = proc(procs, 32, "ADVAPI32.dll", "CredUnprotectW").toCPointer<CFunction<(Int, Long, Int, Long, Long) -> Int>>()!!(fAsSelf, address(pszProtectedCredentials), cchProtectedCredentials.toInt(), address(pszCredentials), address(pcchMaxChars))

fun CredUnprotectW(fAsSelf: Int, pszProtectedCredentials: CValuesRef<*>?, cchProtectedCredentials: UInt, pszCredentials: CValuesRef<*>?, pcchMaxChars: CValuesRef<*>?): Int = memScoped { CredUnprotectW(fAsSelf, pszProtectedCredentials?.getPointer(this), cchProtectedCredentials, pszCredentials?.getPointer(this), pcchMaxChars?.getPointer(this)) }

fun CredUnprotectA(fAsSelf: Int, pszProtectedCredentials: CPointer<*>?, cchProtectedCredentials: UInt, pszCredentials: CPointer<*>?, pcchMaxChars: CPointer<*>?): Int = proc(procs, 33, "ADVAPI32.dll", "CredUnprotectA").toCPointer<CFunction<(Int, Long, Int, Long, Long) -> Int>>()!!(fAsSelf, address(pszProtectedCredentials), cchProtectedCredentials.toInt(), address(pszCredentials), address(pcchMaxChars))

fun CredUnprotectA(fAsSelf: Int, pszProtectedCredentials: CValuesRef<*>?, cchProtectedCredentials: UInt, pszCredentials: CValuesRef<*>?, pcchMaxChars: CValuesRef<*>?): Int = memScoped { CredUnprotectA(fAsSelf, pszProtectedCredentials?.getPointer(this), cchProtectedCredentials, pszCredentials?.getPointer(this), pcchMaxChars?.getPointer(this)) }

fun CredIsProtectedW(pszProtectedCredentials: CPointer<*>?, pProtectionType: CPointer<*>?): Int = proc(procs, 34, "ADVAPI32.dll", "CredIsProtectedW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pszProtectedCredentials), address(pProtectionType))

fun CredIsProtectedW(pszProtectedCredentials: CValuesRef<*>?, pProtectionType: CValuesRef<*>?): Int = memScoped { CredIsProtectedW(pszProtectedCredentials?.getPointer(this), pProtectionType?.getPointer(this)) }

fun CredIsProtectedA(pszProtectedCredentials: CPointer<*>?, pProtectionType: CPointer<*>?): Int = proc(procs, 35, "ADVAPI32.dll", "CredIsProtectedA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pszProtectedCredentials), address(pProtectionType))

fun CredIsProtectedA(pszProtectedCredentials: CValuesRef<*>?, pProtectionType: CValuesRef<*>?): Int = memScoped { CredIsProtectedA(pszProtectedCredentials?.getPointer(this), pProtectionType?.getPointer(this)) }

fun CredFindBestCredentialW(TargetName: CPointer<*>?, Type: UInt, Flags: UInt, Credential: CPointer<*>?): Int = proc(procs, 36, "ADVAPI32.dll", "CredFindBestCredentialW").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(TargetName), Type.toInt(), Flags.toInt(), address(Credential))

fun CredFindBestCredentialW(TargetName: CValuesRef<*>?, Type: UInt, Flags: UInt, Credential: CValuesRef<*>?): Int = memScoped { CredFindBestCredentialW(TargetName?.getPointer(this), Type, Flags, Credential?.getPointer(this)) }

fun CredFindBestCredentialA(TargetName: CPointer<*>?, Type: UInt, Flags: UInt, Credential: CPointer<*>?): Int = proc(procs, 37, "ADVAPI32.dll", "CredFindBestCredentialA").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(TargetName), Type.toInt(), Flags.toInt(), address(Credential))

fun CredFindBestCredentialA(TargetName: CValuesRef<*>?, Type: UInt, Flags: UInt, Credential: CValuesRef<*>?): Int = memScoped { CredFindBestCredentialA(TargetName?.getPointer(this), Type, Flags, Credential?.getPointer(this)) }

fun CredGetSessionTypes(MaximumPersistCount: UInt, MaximumPersist: CPointer<*>?): Int = proc(procs, 38, "ADVAPI32.dll", "CredGetSessionTypes").toCPointer<CFunction<(Int, Long) -> Int>>()!!(MaximumPersistCount.toInt(), address(MaximumPersist))

fun CredGetSessionTypes(MaximumPersistCount: UInt, MaximumPersist: CValuesRef<*>?): Int = memScoped { CredGetSessionTypes(MaximumPersistCount, MaximumPersist?.getPointer(this)) }

fun CredFree(Buffer: CPointer<*>?): Unit = proc(procs, 39, "ADVAPI32.dll", "CredFree").toCPointer<CFunction<(Long) -> Unit>>()!!(address(Buffer))

fun CredFree(Buffer: CValuesRef<*>?): Unit = memScoped { CredFree(Buffer?.getPointer(this)) }

fun CredUIPromptForCredentialsW(pUiInfo: CPointer<*>?, pszTargetName: CPointer<*>?, pContext: CPointer<*>?, dwAuthError: UInt, pszUserName: CPointer<*>?, ulUserNameBufferSize: UInt, pszPassword: CPointer<*>?, ulPasswordBufferSize: UInt, save: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 40, "credui.dll", "CredUIPromptForCredentialsW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(pUiInfo), address(pszTargetName), address(pContext), dwAuthError.toInt(), address(pszUserName), ulUserNameBufferSize.toInt(), address(pszPassword), ulPasswordBufferSize.toInt(), address(save), dwFlags.toInt()).toUInt()

fun CredUIPromptForCredentialsW(pUiInfo: CValuesRef<*>?, pszTargetName: CValuesRef<*>?, pContext: CValuesRef<*>?, dwAuthError: UInt, pszUserName: CValuesRef<*>?, ulUserNameBufferSize: UInt, pszPassword: CValuesRef<*>?, ulPasswordBufferSize: UInt, save: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { CredUIPromptForCredentialsW(pUiInfo?.getPointer(this), pszTargetName?.getPointer(this), pContext?.getPointer(this), dwAuthError, pszUserName?.getPointer(this), ulUserNameBufferSize, pszPassword?.getPointer(this), ulPasswordBufferSize, save?.getPointer(this), dwFlags) }

fun CredUIPromptForCredentialsA(pUiInfo: CPointer<*>?, pszTargetName: CPointer<*>?, pContext: CPointer<*>?, dwAuthError: UInt, pszUserName: CPointer<*>?, ulUserNameBufferSize: UInt, pszPassword: CPointer<*>?, ulPasswordBufferSize: UInt, save: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 41, "credui.dll", "CredUIPromptForCredentialsA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(pUiInfo), address(pszTargetName), address(pContext), dwAuthError.toInt(), address(pszUserName), ulUserNameBufferSize.toInt(), address(pszPassword), ulPasswordBufferSize.toInt(), address(save), dwFlags.toInt()).toUInt()

fun CredUIPromptForCredentialsA(pUiInfo: CValuesRef<*>?, pszTargetName: CValuesRef<*>?, pContext: CValuesRef<*>?, dwAuthError: UInt, pszUserName: CValuesRef<*>?, ulUserNameBufferSize: UInt, pszPassword: CValuesRef<*>?, ulPasswordBufferSize: UInt, save: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { CredUIPromptForCredentialsA(pUiInfo?.getPointer(this), pszTargetName?.getPointer(this), pContext?.getPointer(this), dwAuthError, pszUserName?.getPointer(this), ulUserNameBufferSize, pszPassword?.getPointer(this), ulPasswordBufferSize, save?.getPointer(this), dwFlags) }

fun CredUIPromptForWindowsCredentialsW(pUiInfo: CPointer<*>?, dwAuthError: UInt, pulAuthPackage: CPointer<*>?, pvInAuthBuffer: CPointer<*>?, ulInAuthBufferSize: UInt, ppvOutAuthBuffer: CPointer<*>?, pulOutAuthBufferSize: CPointer<*>?, pfSave: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 42, "credui.dll", "CredUIPromptForWindowsCredentialsW").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long, Long, Int) -> Int>>()!!(address(pUiInfo), dwAuthError.toInt(), address(pulAuthPackage), address(pvInAuthBuffer), ulInAuthBufferSize.toInt(), address(ppvOutAuthBuffer), address(pulOutAuthBufferSize), address(pfSave), dwFlags.toInt()).toUInt()

fun CredUIPromptForWindowsCredentialsW(pUiInfo: CValuesRef<*>?, dwAuthError: UInt, pulAuthPackage: CValuesRef<*>?, pvInAuthBuffer: CValuesRef<*>?, ulInAuthBufferSize: UInt, ppvOutAuthBuffer: CValuesRef<*>?, pulOutAuthBufferSize: CValuesRef<*>?, pfSave: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { CredUIPromptForWindowsCredentialsW(pUiInfo?.getPointer(this), dwAuthError, pulAuthPackage?.getPointer(this), pvInAuthBuffer?.getPointer(this), ulInAuthBufferSize, ppvOutAuthBuffer?.getPointer(this), pulOutAuthBufferSize?.getPointer(this), pfSave?.getPointer(this), dwFlags) }

fun CredUIPromptForWindowsCredentialsA(pUiInfo: CPointer<*>?, dwAuthError: UInt, pulAuthPackage: CPointer<*>?, pvInAuthBuffer: CPointer<*>?, ulInAuthBufferSize: UInt, ppvOutAuthBuffer: CPointer<*>?, pulOutAuthBufferSize: CPointer<*>?, pfSave: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 43, "credui.dll", "CredUIPromptForWindowsCredentialsA").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long, Long, Int) -> Int>>()!!(address(pUiInfo), dwAuthError.toInt(), address(pulAuthPackage), address(pvInAuthBuffer), ulInAuthBufferSize.toInt(), address(ppvOutAuthBuffer), address(pulOutAuthBufferSize), address(pfSave), dwFlags.toInt()).toUInt()

fun CredUIPromptForWindowsCredentialsA(pUiInfo: CValuesRef<*>?, dwAuthError: UInt, pulAuthPackage: CValuesRef<*>?, pvInAuthBuffer: CValuesRef<*>?, ulInAuthBufferSize: UInt, ppvOutAuthBuffer: CValuesRef<*>?, pulOutAuthBufferSize: CValuesRef<*>?, pfSave: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { CredUIPromptForWindowsCredentialsA(pUiInfo?.getPointer(this), dwAuthError, pulAuthPackage?.getPointer(this), pvInAuthBuffer?.getPointer(this), ulInAuthBufferSize, ppvOutAuthBuffer?.getPointer(this), pulOutAuthBufferSize?.getPointer(this), pfSave?.getPointer(this), dwFlags) }

fun CredUIParseUserNameW(UserName: CPointer<*>?, user: CPointer<*>?, userBufferSize: UInt, domain: CPointer<*>?, domainBufferSize: UInt): UInt = proc(procs, 44, "credui.dll", "CredUIParseUserNameW").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(UserName), address(user), userBufferSize.toInt(), address(domain), domainBufferSize.toInt()).toUInt()

fun CredUIParseUserNameW(UserName: CValuesRef<*>?, user: CValuesRef<*>?, userBufferSize: UInt, domain: CValuesRef<*>?, domainBufferSize: UInt): UInt = memScoped { CredUIParseUserNameW(UserName?.getPointer(this), user?.getPointer(this), userBufferSize, domain?.getPointer(this), domainBufferSize) }

fun CredUIParseUserNameA(userName: CPointer<*>?, user: CPointer<*>?, userBufferSize: UInt, domain: CPointer<*>?, domainBufferSize: UInt): UInt = proc(procs, 45, "credui.dll", "CredUIParseUserNameA").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(userName), address(user), userBufferSize.toInt(), address(domain), domainBufferSize.toInt()).toUInt()

fun CredUIParseUserNameA(userName: CValuesRef<*>?, user: CValuesRef<*>?, userBufferSize: UInt, domain: CValuesRef<*>?, domainBufferSize: UInt): UInt = memScoped { CredUIParseUserNameA(userName?.getPointer(this), user?.getPointer(this), userBufferSize, domain?.getPointer(this), domainBufferSize) }

fun CredUICmdLinePromptForCredentialsW(pszTargetName: CPointer<*>?, pContext: CPointer<*>?, dwAuthError: UInt, UserName: CPointer<*>?, ulUserBufferSize: UInt, pszPassword: CPointer<*>?, ulPasswordBufferSize: UInt, pfSave: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 46, "credui.dll", "CredUICmdLinePromptForCredentialsW").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(pszTargetName), address(pContext), dwAuthError.toInt(), address(UserName), ulUserBufferSize.toInt(), address(pszPassword), ulPasswordBufferSize.toInt(), address(pfSave), dwFlags.toInt()).toUInt()

fun CredUICmdLinePromptForCredentialsW(pszTargetName: CValuesRef<*>?, pContext: CValuesRef<*>?, dwAuthError: UInt, UserName: CValuesRef<*>?, ulUserBufferSize: UInt, pszPassword: CValuesRef<*>?, ulPasswordBufferSize: UInt, pfSave: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { CredUICmdLinePromptForCredentialsW(pszTargetName?.getPointer(this), pContext?.getPointer(this), dwAuthError, UserName?.getPointer(this), ulUserBufferSize, pszPassword?.getPointer(this), ulPasswordBufferSize, pfSave?.getPointer(this), dwFlags) }

fun CredUICmdLinePromptForCredentialsA(pszTargetName: CPointer<*>?, pContext: CPointer<*>?, dwAuthError: UInt, UserName: CPointer<*>?, ulUserBufferSize: UInt, pszPassword: CPointer<*>?, ulPasswordBufferSize: UInt, pfSave: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 47, "credui.dll", "CredUICmdLinePromptForCredentialsA").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(pszTargetName), address(pContext), dwAuthError.toInt(), address(UserName), ulUserBufferSize.toInt(), address(pszPassword), ulPasswordBufferSize.toInt(), address(pfSave), dwFlags.toInt()).toUInt()

fun CredUICmdLinePromptForCredentialsA(pszTargetName: CValuesRef<*>?, pContext: CValuesRef<*>?, dwAuthError: UInt, UserName: CValuesRef<*>?, ulUserBufferSize: UInt, pszPassword: CValuesRef<*>?, ulPasswordBufferSize: UInt, pfSave: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { CredUICmdLinePromptForCredentialsA(pszTargetName?.getPointer(this), pContext?.getPointer(this), dwAuthError, UserName?.getPointer(this), ulUserBufferSize, pszPassword?.getPointer(this), ulPasswordBufferSize, pfSave?.getPointer(this), dwFlags) }

fun CredUIConfirmCredentialsW(pszTargetName: CPointer<*>?, bConfirm: Int): UInt = proc(procs, 48, "credui.dll", "CredUIConfirmCredentialsW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pszTargetName), bConfirm).toUInt()

fun CredUIConfirmCredentialsW(pszTargetName: CValuesRef<*>?, bConfirm: Int): UInt = memScoped { CredUIConfirmCredentialsW(pszTargetName?.getPointer(this), bConfirm) }

fun CredUIConfirmCredentialsA(pszTargetName: CPointer<*>?, bConfirm: Int): UInt = proc(procs, 49, "credui.dll", "CredUIConfirmCredentialsA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pszTargetName), bConfirm).toUInt()

fun CredUIConfirmCredentialsA(pszTargetName: CValuesRef<*>?, bConfirm: Int): UInt = memScoped { CredUIConfirmCredentialsA(pszTargetName?.getPointer(this), bConfirm) }

fun CredUIStoreSSOCredW(pszRealm: CPointer<*>?, pszUsername: CPointer<*>?, pszPassword: CPointer<*>?, bPersist: Int): UInt = proc(procs, 50, "credui.dll", "CredUIStoreSSOCredW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(pszRealm), address(pszUsername), address(pszPassword), bPersist).toUInt()

fun CredUIStoreSSOCredW(pszRealm: CValuesRef<*>?, pszUsername: CValuesRef<*>?, pszPassword: CValuesRef<*>?, bPersist: Int): UInt = memScoped { CredUIStoreSSOCredW(pszRealm?.getPointer(this), pszUsername?.getPointer(this), pszPassword?.getPointer(this), bPersist) }

fun CredUIReadSSOCredW(pszRealm: CPointer<*>?, ppszUsername: CPointer<*>?): UInt = proc(procs, 51, "credui.dll", "CredUIReadSSOCredW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pszRealm), address(ppszUsername)).toUInt()

fun CredUIReadSSOCredW(pszRealm: CValuesRef<*>?, ppszUsername: CValuesRef<*>?): UInt = memScoped { CredUIReadSSOCredW(pszRealm?.getPointer(this), ppszUsername?.getPointer(this)) }

fun SCardEstablishContext(dwScope: UInt, pvReserved1: CPointer<*>?, pvReserved2: CPointer<*>?, phContext: CPointer<*>?): Int = proc(procs, 52, "WinSCard.dll", "SCardEstablishContext").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(dwScope.toInt(), address(pvReserved1), address(pvReserved2), address(phContext))

fun SCardEstablishContext(dwScope: UInt, pvReserved1: CValuesRef<*>?, pvReserved2: CValuesRef<*>?, phContext: CValuesRef<*>?): Int = memScoped { SCardEstablishContext(dwScope, pvReserved1?.getPointer(this), pvReserved2?.getPointer(this), phContext?.getPointer(this)) }

fun SCardReleaseContext(hContext: ULong): Int = proc(procs, 53, "WinSCard.dll", "SCardReleaseContext").toCPointer<CFunction<(Long) -> Int>>()!!(hContext.toLong())

fun SCardIsValidContext(hContext: ULong): Int = proc(procs, 54, "WinSCard.dll", "SCardIsValidContext").toCPointer<CFunction<(Long) -> Int>>()!!(hContext.toLong())

fun SCardListReaderGroupsA(hContext: ULong, mszGroups: CPointer<*>?, pcchGroups: CPointer<*>?): Int = proc(procs, 55, "WinSCard.dll", "SCardListReaderGroupsA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hContext.toLong(), address(mszGroups), address(pcchGroups))

fun SCardListReaderGroupsA(hContext: ULong, mszGroups: CValuesRef<*>?, pcchGroups: CValuesRef<*>?): Int = memScoped { SCardListReaderGroupsA(hContext, mszGroups?.getPointer(this), pcchGroups?.getPointer(this)) }

fun SCardListReaderGroupsW(hContext: ULong, mszGroups: CPointer<*>?, pcchGroups: CPointer<*>?): Int = proc(procs, 56, "WinSCard.dll", "SCardListReaderGroupsW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hContext.toLong(), address(mszGroups), address(pcchGroups))

fun SCardListReaderGroupsW(hContext: ULong, mszGroups: CValuesRef<*>?, pcchGroups: CValuesRef<*>?): Int = memScoped { SCardListReaderGroupsW(hContext, mszGroups?.getPointer(this), pcchGroups?.getPointer(this)) }

fun SCardListReadersA(hContext: ULong, mszGroups: CPointer<*>?, mszReaders: CPointer<*>?, pcchReaders: CPointer<*>?): Int = proc(procs, 57, "WinSCard.dll", "SCardListReadersA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(hContext.toLong(), address(mszGroups), address(mszReaders), address(pcchReaders))

fun SCardListReadersA(hContext: ULong, mszGroups: CValuesRef<*>?, mszReaders: CValuesRef<*>?, pcchReaders: CValuesRef<*>?): Int = memScoped { SCardListReadersA(hContext, mszGroups?.getPointer(this), mszReaders?.getPointer(this), pcchReaders?.getPointer(this)) }

fun SCardListReadersW(hContext: ULong, mszGroups: CPointer<*>?, mszReaders: CPointer<*>?, pcchReaders: CPointer<*>?): Int = proc(procs, 58, "WinSCard.dll", "SCardListReadersW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(hContext.toLong(), address(mszGroups), address(mszReaders), address(pcchReaders))

fun SCardListReadersW(hContext: ULong, mszGroups: CValuesRef<*>?, mszReaders: CValuesRef<*>?, pcchReaders: CValuesRef<*>?): Int = memScoped { SCardListReadersW(hContext, mszGroups?.getPointer(this), mszReaders?.getPointer(this), pcchReaders?.getPointer(this)) }

fun SCardListCardsA(hContext: ULong, pbAtr: CPointer<*>?, rgquidInterfaces: CPointer<*>?, cguidInterfaceCount: UInt, mszCards: CPointer<*>?, pcchCards: CPointer<*>?): Int = proc(procs, 59, "WinSCard.dll", "SCardListCardsA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(hContext.toLong(), address(pbAtr), address(rgquidInterfaces), cguidInterfaceCount.toInt(), address(mszCards), address(pcchCards))

fun SCardListCardsA(hContext: ULong, pbAtr: CValuesRef<*>?, rgquidInterfaces: CValuesRef<*>?, cguidInterfaceCount: UInt, mszCards: CValuesRef<*>?, pcchCards: CValuesRef<*>?): Int = memScoped { SCardListCardsA(hContext, pbAtr?.getPointer(this), rgquidInterfaces?.getPointer(this), cguidInterfaceCount, mszCards?.getPointer(this), pcchCards?.getPointer(this)) }

fun SCardListCardsW(hContext: ULong, pbAtr: CPointer<*>?, rgquidInterfaces: CPointer<*>?, cguidInterfaceCount: UInt, mszCards: CPointer<*>?, pcchCards: CPointer<*>?): Int = proc(procs, 60, "WinSCard.dll", "SCardListCardsW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(hContext.toLong(), address(pbAtr), address(rgquidInterfaces), cguidInterfaceCount.toInt(), address(mszCards), address(pcchCards))

fun SCardListCardsW(hContext: ULong, pbAtr: CValuesRef<*>?, rgquidInterfaces: CValuesRef<*>?, cguidInterfaceCount: UInt, mszCards: CValuesRef<*>?, pcchCards: CValuesRef<*>?): Int = memScoped { SCardListCardsW(hContext, pbAtr?.getPointer(this), rgquidInterfaces?.getPointer(this), cguidInterfaceCount, mszCards?.getPointer(this), pcchCards?.getPointer(this)) }

fun SCardListInterfacesA(hContext: ULong, szCard: CPointer<*>?, pguidInterfaces: CPointer<*>?, pcguidInterfaces: CPointer<*>?): Int = proc(procs, 61, "WinSCard.dll", "SCardListInterfacesA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(hContext.toLong(), address(szCard), address(pguidInterfaces), address(pcguidInterfaces))

fun SCardListInterfacesA(hContext: ULong, szCard: CValuesRef<*>?, pguidInterfaces: CValuesRef<*>?, pcguidInterfaces: CValuesRef<*>?): Int = memScoped { SCardListInterfacesA(hContext, szCard?.getPointer(this), pguidInterfaces?.getPointer(this), pcguidInterfaces?.getPointer(this)) }

fun SCardListInterfacesW(hContext: ULong, szCard: CPointer<*>?, pguidInterfaces: CPointer<*>?, pcguidInterfaces: CPointer<*>?): Int = proc(procs, 62, "WinSCard.dll", "SCardListInterfacesW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(hContext.toLong(), address(szCard), address(pguidInterfaces), address(pcguidInterfaces))

fun SCardListInterfacesW(hContext: ULong, szCard: CValuesRef<*>?, pguidInterfaces: CValuesRef<*>?, pcguidInterfaces: CValuesRef<*>?): Int = memScoped { SCardListInterfacesW(hContext, szCard?.getPointer(this), pguidInterfaces?.getPointer(this), pcguidInterfaces?.getPointer(this)) }

fun SCardGetProviderIdA(hContext: ULong, szCard: CPointer<*>?, pguidProviderId: CPointer<*>?): Int = proc(procs, 63, "WinSCard.dll", "SCardGetProviderIdA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hContext.toLong(), address(szCard), address(pguidProviderId))

fun SCardGetProviderIdA(hContext: ULong, szCard: CValuesRef<*>?, pguidProviderId: CValuesRef<*>?): Int = memScoped { SCardGetProviderIdA(hContext, szCard?.getPointer(this), pguidProviderId?.getPointer(this)) }

fun SCardGetProviderIdW(hContext: ULong, szCard: CPointer<*>?, pguidProviderId: CPointer<*>?): Int = proc(procs, 64, "WinSCard.dll", "SCardGetProviderIdW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hContext.toLong(), address(szCard), address(pguidProviderId))

fun SCardGetProviderIdW(hContext: ULong, szCard: CValuesRef<*>?, pguidProviderId: CValuesRef<*>?): Int = memScoped { SCardGetProviderIdW(hContext, szCard?.getPointer(this), pguidProviderId?.getPointer(this)) }

fun SCardGetCardTypeProviderNameA(hContext: ULong, szCardName: CPointer<*>?, dwProviderId: UInt, szProvider: CPointer<*>?, pcchProvider: CPointer<*>?): Int = proc(procs, 65, "WinSCard.dll", "SCardGetCardTypeProviderNameA").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(hContext.toLong(), address(szCardName), dwProviderId.toInt(), address(szProvider), address(pcchProvider))

fun SCardGetCardTypeProviderNameA(hContext: ULong, szCardName: CValuesRef<*>?, dwProviderId: UInt, szProvider: CValuesRef<*>?, pcchProvider: CValuesRef<*>?): Int = memScoped { SCardGetCardTypeProviderNameA(hContext, szCardName?.getPointer(this), dwProviderId, szProvider?.getPointer(this), pcchProvider?.getPointer(this)) }

fun SCardGetCardTypeProviderNameW(hContext: ULong, szCardName: CPointer<*>?, dwProviderId: UInt, szProvider: CPointer<*>?, pcchProvider: CPointer<*>?): Int = proc(procs, 66, "WinSCard.dll", "SCardGetCardTypeProviderNameW").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(hContext.toLong(), address(szCardName), dwProviderId.toInt(), address(szProvider), address(pcchProvider))

fun SCardGetCardTypeProviderNameW(hContext: ULong, szCardName: CValuesRef<*>?, dwProviderId: UInt, szProvider: CValuesRef<*>?, pcchProvider: CValuesRef<*>?): Int = memScoped { SCardGetCardTypeProviderNameW(hContext, szCardName?.getPointer(this), dwProviderId, szProvider?.getPointer(this), pcchProvider?.getPointer(this)) }

fun SCardIntroduceReaderGroupA(hContext: ULong, szGroupName: CPointer<*>?): Int = proc(procs, 67, "WinSCard.dll", "SCardIntroduceReaderGroupA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hContext.toLong(), address(szGroupName))

fun SCardIntroduceReaderGroupA(hContext: ULong, szGroupName: CValuesRef<*>?): Int = memScoped { SCardIntroduceReaderGroupA(hContext, szGroupName?.getPointer(this)) }

fun SCardIntroduceReaderGroupW(hContext: ULong, szGroupName: CPointer<*>?): Int = proc(procs, 68, "WinSCard.dll", "SCardIntroduceReaderGroupW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hContext.toLong(), address(szGroupName))

fun SCardIntroduceReaderGroupW(hContext: ULong, szGroupName: CValuesRef<*>?): Int = memScoped { SCardIntroduceReaderGroupW(hContext, szGroupName?.getPointer(this)) }

fun SCardForgetReaderGroupA(hContext: ULong, szGroupName: CPointer<*>?): Int = proc(procs, 69, "WinSCard.dll", "SCardForgetReaderGroupA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hContext.toLong(), address(szGroupName))

fun SCardForgetReaderGroupA(hContext: ULong, szGroupName: CValuesRef<*>?): Int = memScoped { SCardForgetReaderGroupA(hContext, szGroupName?.getPointer(this)) }

fun SCardForgetReaderGroupW(hContext: ULong, szGroupName: CPointer<*>?): Int = proc(procs, 70, "WinSCard.dll", "SCardForgetReaderGroupW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hContext.toLong(), address(szGroupName))

fun SCardForgetReaderGroupW(hContext: ULong, szGroupName: CValuesRef<*>?): Int = memScoped { SCardForgetReaderGroupW(hContext, szGroupName?.getPointer(this)) }

fun SCardIntroduceReaderA(hContext: ULong, szReaderName: CPointer<*>?, szDeviceName: CPointer<*>?): Int = proc(procs, 71, "WinSCard.dll", "SCardIntroduceReaderA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hContext.toLong(), address(szReaderName), address(szDeviceName))

fun SCardIntroduceReaderA(hContext: ULong, szReaderName: CValuesRef<*>?, szDeviceName: CValuesRef<*>?): Int = memScoped { SCardIntroduceReaderA(hContext, szReaderName?.getPointer(this), szDeviceName?.getPointer(this)) }

fun SCardIntroduceReaderW(hContext: ULong, szReaderName: CPointer<*>?, szDeviceName: CPointer<*>?): Int = proc(procs, 72, "WinSCard.dll", "SCardIntroduceReaderW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hContext.toLong(), address(szReaderName), address(szDeviceName))

fun SCardIntroduceReaderW(hContext: ULong, szReaderName: CValuesRef<*>?, szDeviceName: CValuesRef<*>?): Int = memScoped { SCardIntroduceReaderW(hContext, szReaderName?.getPointer(this), szDeviceName?.getPointer(this)) }

fun SCardForgetReaderA(hContext: ULong, szReaderName: CPointer<*>?): Int = proc(procs, 73, "WinSCard.dll", "SCardForgetReaderA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hContext.toLong(), address(szReaderName))

fun SCardForgetReaderA(hContext: ULong, szReaderName: CValuesRef<*>?): Int = memScoped { SCardForgetReaderA(hContext, szReaderName?.getPointer(this)) }

fun SCardForgetReaderW(hContext: ULong, szReaderName: CPointer<*>?): Int = proc(procs, 74, "WinSCard.dll", "SCardForgetReaderW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hContext.toLong(), address(szReaderName))

fun SCardForgetReaderW(hContext: ULong, szReaderName: CValuesRef<*>?): Int = memScoped { SCardForgetReaderW(hContext, szReaderName?.getPointer(this)) }

fun SCardAddReaderToGroupA(hContext: ULong, szReaderName: CPointer<*>?, szGroupName: CPointer<*>?): Int = proc(procs, 75, "WinSCard.dll", "SCardAddReaderToGroupA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hContext.toLong(), address(szReaderName), address(szGroupName))

fun SCardAddReaderToGroupA(hContext: ULong, szReaderName: CValuesRef<*>?, szGroupName: CValuesRef<*>?): Int = memScoped { SCardAddReaderToGroupA(hContext, szReaderName?.getPointer(this), szGroupName?.getPointer(this)) }

fun SCardAddReaderToGroupW(hContext: ULong, szReaderName: CPointer<*>?, szGroupName: CPointer<*>?): Int = proc(procs, 76, "WinSCard.dll", "SCardAddReaderToGroupW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hContext.toLong(), address(szReaderName), address(szGroupName))

fun SCardAddReaderToGroupW(hContext: ULong, szReaderName: CValuesRef<*>?, szGroupName: CValuesRef<*>?): Int = memScoped { SCardAddReaderToGroupW(hContext, szReaderName?.getPointer(this), szGroupName?.getPointer(this)) }

fun SCardRemoveReaderFromGroupA(hContext: ULong, szReaderName: CPointer<*>?, szGroupName: CPointer<*>?): Int = proc(procs, 77, "WinSCard.dll", "SCardRemoveReaderFromGroupA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hContext.toLong(), address(szReaderName), address(szGroupName))

fun SCardRemoveReaderFromGroupA(hContext: ULong, szReaderName: CValuesRef<*>?, szGroupName: CValuesRef<*>?): Int = memScoped { SCardRemoveReaderFromGroupA(hContext, szReaderName?.getPointer(this), szGroupName?.getPointer(this)) }

fun SCardRemoveReaderFromGroupW(hContext: ULong, szReaderName: CPointer<*>?, szGroupName: CPointer<*>?): Int = proc(procs, 78, "WinSCard.dll", "SCardRemoveReaderFromGroupW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hContext.toLong(), address(szReaderName), address(szGroupName))

fun SCardRemoveReaderFromGroupW(hContext: ULong, szReaderName: CValuesRef<*>?, szGroupName: CValuesRef<*>?): Int = memScoped { SCardRemoveReaderFromGroupW(hContext, szReaderName?.getPointer(this), szGroupName?.getPointer(this)) }

fun SCardIntroduceCardTypeA(hContext: ULong, szCardName: CPointer<*>?, pguidPrimaryProvider: CPointer<*>?, rgguidInterfaces: CPointer<*>?, dwInterfaceCount: UInt, pbAtr: CPointer<*>?, pbAtrMask: CPointer<*>?, cbAtrLen: UInt): Int = proc(procs, 79, "WinSCard.dll", "SCardIntroduceCardTypeA").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long, Int) -> Int>>()!!(hContext.toLong(), address(szCardName), address(pguidPrimaryProvider), address(rgguidInterfaces), dwInterfaceCount.toInt(), address(pbAtr), address(pbAtrMask), cbAtrLen.toInt())

fun SCardIntroduceCardTypeA(hContext: ULong, szCardName: CValuesRef<*>?, pguidPrimaryProvider: CValuesRef<*>?, rgguidInterfaces: CValuesRef<*>?, dwInterfaceCount: UInt, pbAtr: CValuesRef<*>?, pbAtrMask: CValuesRef<*>?, cbAtrLen: UInt): Int = memScoped { SCardIntroduceCardTypeA(hContext, szCardName?.getPointer(this), pguidPrimaryProvider?.getPointer(this), rgguidInterfaces?.getPointer(this), dwInterfaceCount, pbAtr?.getPointer(this), pbAtrMask?.getPointer(this), cbAtrLen) }

fun SCardIntroduceCardTypeW(hContext: ULong, szCardName: CPointer<*>?, pguidPrimaryProvider: CPointer<*>?, rgguidInterfaces: CPointer<*>?, dwInterfaceCount: UInt, pbAtr: CPointer<*>?, pbAtrMask: CPointer<*>?, cbAtrLen: UInt): Int = proc(procs, 80, "WinSCard.dll", "SCardIntroduceCardTypeW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long, Int) -> Int>>()!!(hContext.toLong(), address(szCardName), address(pguidPrimaryProvider), address(rgguidInterfaces), dwInterfaceCount.toInt(), address(pbAtr), address(pbAtrMask), cbAtrLen.toInt())

fun SCardIntroduceCardTypeW(hContext: ULong, szCardName: CValuesRef<*>?, pguidPrimaryProvider: CValuesRef<*>?, rgguidInterfaces: CValuesRef<*>?, dwInterfaceCount: UInt, pbAtr: CValuesRef<*>?, pbAtrMask: CValuesRef<*>?, cbAtrLen: UInt): Int = memScoped { SCardIntroduceCardTypeW(hContext, szCardName?.getPointer(this), pguidPrimaryProvider?.getPointer(this), rgguidInterfaces?.getPointer(this), dwInterfaceCount, pbAtr?.getPointer(this), pbAtrMask?.getPointer(this), cbAtrLen) }

fun SCardSetCardTypeProviderNameA(hContext: ULong, szCardName: CPointer<*>?, dwProviderId: UInt, szProvider: CPointer<*>?): Int = proc(procs, 81, "WinSCard.dll", "SCardSetCardTypeProviderNameA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(hContext.toLong(), address(szCardName), dwProviderId.toInt(), address(szProvider))

fun SCardSetCardTypeProviderNameA(hContext: ULong, szCardName: CValuesRef<*>?, dwProviderId: UInt, szProvider: CValuesRef<*>?): Int = memScoped { SCardSetCardTypeProviderNameA(hContext, szCardName?.getPointer(this), dwProviderId, szProvider?.getPointer(this)) }

fun SCardSetCardTypeProviderNameW(hContext: ULong, szCardName: CPointer<*>?, dwProviderId: UInt, szProvider: CPointer<*>?): Int = proc(procs, 82, "WinSCard.dll", "SCardSetCardTypeProviderNameW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(hContext.toLong(), address(szCardName), dwProviderId.toInt(), address(szProvider))

fun SCardSetCardTypeProviderNameW(hContext: ULong, szCardName: CValuesRef<*>?, dwProviderId: UInt, szProvider: CValuesRef<*>?): Int = memScoped { SCardSetCardTypeProviderNameW(hContext, szCardName?.getPointer(this), dwProviderId, szProvider?.getPointer(this)) }

fun SCardForgetCardTypeA(hContext: ULong, szCardName: CPointer<*>?): Int = proc(procs, 83, "WinSCard.dll", "SCardForgetCardTypeA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hContext.toLong(), address(szCardName))

fun SCardForgetCardTypeA(hContext: ULong, szCardName: CValuesRef<*>?): Int = memScoped { SCardForgetCardTypeA(hContext, szCardName?.getPointer(this)) }

fun SCardForgetCardTypeW(hContext: ULong, szCardName: CPointer<*>?): Int = proc(procs, 84, "WinSCard.dll", "SCardForgetCardTypeW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hContext.toLong(), address(szCardName))

fun SCardForgetCardTypeW(hContext: ULong, szCardName: CValuesRef<*>?): Int = memScoped { SCardForgetCardTypeW(hContext, szCardName?.getPointer(this)) }

fun SCardFreeMemory(hContext: ULong, pvMem: CPointer<*>?): Int = proc(procs, 85, "WinSCard.dll", "SCardFreeMemory").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hContext.toLong(), address(pvMem))

fun SCardFreeMemory(hContext: ULong, pvMem: CValuesRef<*>?): Int = memScoped { SCardFreeMemory(hContext, pvMem?.getPointer(this)) }

fun SCardAccessStartedEvent(): COpaquePointer? = proc(procs, 86, "WinSCard.dll", "SCardAccessStartedEvent").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun SCardReleaseStartedEvent(): Unit = proc(procs, 87, "WinSCard.dll", "SCardReleaseStartedEvent").toCPointer<CFunction<() -> Unit>>()!!()

fun SCardLocateCardsA(hContext: ULong, mszCards: CPointer<*>?, rgReaderStates: CPointer<*>?, cReaders: UInt): Int = proc(procs, 88, "WinSCard.dll", "SCardLocateCardsA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(hContext.toLong(), address(mszCards), address(rgReaderStates), cReaders.toInt())

fun SCardLocateCardsA(hContext: ULong, mszCards: CValuesRef<*>?, rgReaderStates: CValuesRef<*>?, cReaders: UInt): Int = memScoped { SCardLocateCardsA(hContext, mszCards?.getPointer(this), rgReaderStates?.getPointer(this), cReaders) }

fun SCardLocateCardsW(hContext: ULong, mszCards: CPointer<*>?, rgReaderStates: CPointer<*>?, cReaders: UInt): Int = proc(procs, 89, "WinSCard.dll", "SCardLocateCardsW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(hContext.toLong(), address(mszCards), address(rgReaderStates), cReaders.toInt())

fun SCardLocateCardsW(hContext: ULong, mszCards: CValuesRef<*>?, rgReaderStates: CValuesRef<*>?, cReaders: UInt): Int = memScoped { SCardLocateCardsW(hContext, mszCards?.getPointer(this), rgReaderStates?.getPointer(this), cReaders) }

fun SCardLocateCardsByATRA(hContext: ULong, rgAtrMasks: CPointer<*>?, cAtrs: UInt, rgReaderStates: CPointer<*>?, cReaders: UInt): Int = proc(procs, 90, "WinSCard.dll", "SCardLocateCardsByATRA").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(hContext.toLong(), address(rgAtrMasks), cAtrs.toInt(), address(rgReaderStates), cReaders.toInt())

fun SCardLocateCardsByATRA(hContext: ULong, rgAtrMasks: CValuesRef<*>?, cAtrs: UInt, rgReaderStates: CValuesRef<*>?, cReaders: UInt): Int = memScoped { SCardLocateCardsByATRA(hContext, rgAtrMasks?.getPointer(this), cAtrs, rgReaderStates?.getPointer(this), cReaders) }

fun SCardLocateCardsByATRW(hContext: ULong, rgAtrMasks: CPointer<*>?, cAtrs: UInt, rgReaderStates: CPointer<*>?, cReaders: UInt): Int = proc(procs, 91, "WinSCard.dll", "SCardLocateCardsByATRW").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(hContext.toLong(), address(rgAtrMasks), cAtrs.toInt(), address(rgReaderStates), cReaders.toInt())

fun SCardLocateCardsByATRW(hContext: ULong, rgAtrMasks: CValuesRef<*>?, cAtrs: UInt, rgReaderStates: CValuesRef<*>?, cReaders: UInt): Int = memScoped { SCardLocateCardsByATRW(hContext, rgAtrMasks?.getPointer(this), cAtrs, rgReaderStates?.getPointer(this), cReaders) }

fun SCardGetStatusChangeA(hContext: ULong, dwTimeout: UInt, rgReaderStates: CPointer<*>?, cReaders: UInt): Int = proc(procs, 92, "WinSCard.dll", "SCardGetStatusChangeA").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(hContext.toLong(), dwTimeout.toInt(), address(rgReaderStates), cReaders.toInt())

fun SCardGetStatusChangeA(hContext: ULong, dwTimeout: UInt, rgReaderStates: CValuesRef<*>?, cReaders: UInt): Int = memScoped { SCardGetStatusChangeA(hContext, dwTimeout, rgReaderStates?.getPointer(this), cReaders) }

fun SCardGetStatusChangeW(hContext: ULong, dwTimeout: UInt, rgReaderStates: CPointer<*>?, cReaders: UInt): Int = proc(procs, 93, "WinSCard.dll", "SCardGetStatusChangeW").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(hContext.toLong(), dwTimeout.toInt(), address(rgReaderStates), cReaders.toInt())

fun SCardGetStatusChangeW(hContext: ULong, dwTimeout: UInt, rgReaderStates: CValuesRef<*>?, cReaders: UInt): Int = memScoped { SCardGetStatusChangeW(hContext, dwTimeout, rgReaderStates?.getPointer(this), cReaders) }

fun SCardCancel(hContext: ULong): Int = proc(procs, 94, "WinSCard.dll", "SCardCancel").toCPointer<CFunction<(Long) -> Int>>()!!(hContext.toLong())

fun SCardConnectA(hContext: ULong, szReader: CPointer<*>?, dwShareMode: UInt, dwPreferredProtocols: UInt, phCard: CPointer<*>?, pdwActiveProtocol: CPointer<*>?): Int = proc(procs, 95, "WinSCard.dll", "SCardConnectA").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(hContext.toLong(), address(szReader), dwShareMode.toInt(), dwPreferredProtocols.toInt(), address(phCard), address(pdwActiveProtocol))

fun SCardConnectA(hContext: ULong, szReader: CValuesRef<*>?, dwShareMode: UInt, dwPreferredProtocols: UInt, phCard: CValuesRef<*>?, pdwActiveProtocol: CValuesRef<*>?): Int = memScoped { SCardConnectA(hContext, szReader?.getPointer(this), dwShareMode, dwPreferredProtocols, phCard?.getPointer(this), pdwActiveProtocol?.getPointer(this)) }

fun SCardConnectW(hContext: ULong, szReader: CPointer<*>?, dwShareMode: UInt, dwPreferredProtocols: UInt, phCard: CPointer<*>?, pdwActiveProtocol: CPointer<*>?): Int = proc(procs, 96, "WinSCard.dll", "SCardConnectW").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(hContext.toLong(), address(szReader), dwShareMode.toInt(), dwPreferredProtocols.toInt(), address(phCard), address(pdwActiveProtocol))

fun SCardConnectW(hContext: ULong, szReader: CValuesRef<*>?, dwShareMode: UInt, dwPreferredProtocols: UInt, phCard: CValuesRef<*>?, pdwActiveProtocol: CValuesRef<*>?): Int = memScoped { SCardConnectW(hContext, szReader?.getPointer(this), dwShareMode, dwPreferredProtocols, phCard?.getPointer(this), pdwActiveProtocol?.getPointer(this)) }

fun SCardReconnect(hCard: ULong, dwShareMode: UInt, dwPreferredProtocols: UInt, dwInitialization: UInt, pdwActiveProtocol: CPointer<*>?): Int = proc(procs, 97, "WinSCard.dll", "SCardReconnect").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(hCard.toLong(), dwShareMode.toInt(), dwPreferredProtocols.toInt(), dwInitialization.toInt(), address(pdwActiveProtocol))

fun SCardReconnect(hCard: ULong, dwShareMode: UInt, dwPreferredProtocols: UInt, dwInitialization: UInt, pdwActiveProtocol: CValuesRef<*>?): Int = memScoped { SCardReconnect(hCard, dwShareMode, dwPreferredProtocols, dwInitialization, pdwActiveProtocol?.getPointer(this)) }

fun SCardDisconnect(hCard: ULong, dwDisposition: UInt): Int = proc(procs, 98, "WinSCard.dll", "SCardDisconnect").toCPointer<CFunction<(Long, Int) -> Int>>()!!(hCard.toLong(), dwDisposition.toInt())

fun SCardBeginTransaction(hCard: ULong): Int = proc(procs, 99, "WinSCard.dll", "SCardBeginTransaction").toCPointer<CFunction<(Long) -> Int>>()!!(hCard.toLong())

fun SCardEndTransaction(hCard: ULong, dwDisposition: UInt): Int = proc(procs, 100, "WinSCard.dll", "SCardEndTransaction").toCPointer<CFunction<(Long, Int) -> Int>>()!!(hCard.toLong(), dwDisposition.toInt())

fun SCardState(hCard: ULong, pdwState: CPointer<*>?, pdwProtocol: CPointer<*>?, pbAtr: CPointer<*>?, pcbAtrLen: CPointer<*>?): Int = proc(procs, 101, "WinSCard.dll", "SCardState").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(hCard.toLong(), address(pdwState), address(pdwProtocol), address(pbAtr), address(pcbAtrLen))

fun SCardState(hCard: ULong, pdwState: CValuesRef<*>?, pdwProtocol: CValuesRef<*>?, pbAtr: CValuesRef<*>?, pcbAtrLen: CValuesRef<*>?): Int = memScoped { SCardState(hCard, pdwState?.getPointer(this), pdwProtocol?.getPointer(this), pbAtr?.getPointer(this), pcbAtrLen?.getPointer(this)) }

fun SCardStatusA(hCard: ULong, mszReaderNames: CPointer<*>?, pcchReaderLen: CPointer<*>?, pdwState: CPointer<*>?, pdwProtocol: CPointer<*>?, pbAtr: CPointer<*>?, pcbAtrLen: CPointer<*>?): Int = proc(procs, 102, "WinSCard.dll", "SCardStatusA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(hCard.toLong(), address(mszReaderNames), address(pcchReaderLen), address(pdwState), address(pdwProtocol), address(pbAtr), address(pcbAtrLen))

fun SCardStatusA(hCard: ULong, mszReaderNames: CValuesRef<*>?, pcchReaderLen: CValuesRef<*>?, pdwState: CValuesRef<*>?, pdwProtocol: CValuesRef<*>?, pbAtr: CValuesRef<*>?, pcbAtrLen: CValuesRef<*>?): Int = memScoped { SCardStatusA(hCard, mszReaderNames?.getPointer(this), pcchReaderLen?.getPointer(this), pdwState?.getPointer(this), pdwProtocol?.getPointer(this), pbAtr?.getPointer(this), pcbAtrLen?.getPointer(this)) }

fun SCardStatusW(hCard: ULong, mszReaderNames: CPointer<*>?, pcchReaderLen: CPointer<*>?, pdwState: CPointer<*>?, pdwProtocol: CPointer<*>?, pbAtr: CPointer<*>?, pcbAtrLen: CPointer<*>?): Int = proc(procs, 103, "WinSCard.dll", "SCardStatusW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(hCard.toLong(), address(mszReaderNames), address(pcchReaderLen), address(pdwState), address(pdwProtocol), address(pbAtr), address(pcbAtrLen))

fun SCardStatusW(hCard: ULong, mszReaderNames: CValuesRef<*>?, pcchReaderLen: CValuesRef<*>?, pdwState: CValuesRef<*>?, pdwProtocol: CValuesRef<*>?, pbAtr: CValuesRef<*>?, pcbAtrLen: CValuesRef<*>?): Int = memScoped { SCardStatusW(hCard, mszReaderNames?.getPointer(this), pcchReaderLen?.getPointer(this), pdwState?.getPointer(this), pdwProtocol?.getPointer(this), pbAtr?.getPointer(this), pcbAtrLen?.getPointer(this)) }

fun SCardTransmit(hCard: ULong, pioSendPci: CPointer<*>?, pbSendBuffer: CPointer<*>?, cbSendLength: UInt, pioRecvPci: CPointer<*>?, pbRecvBuffer: CPointer<*>?, pcbRecvLength: CPointer<*>?): Int = proc(procs, 104, "WinSCard.dll", "SCardTransmit").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(hCard.toLong(), address(pioSendPci), address(pbSendBuffer), cbSendLength.toInt(), address(pioRecvPci), address(pbRecvBuffer), address(pcbRecvLength))

fun SCardTransmit(hCard: ULong, pioSendPci: CValuesRef<*>?, pbSendBuffer: CValuesRef<*>?, cbSendLength: UInt, pioRecvPci: CValuesRef<*>?, pbRecvBuffer: CValuesRef<*>?, pcbRecvLength: CValuesRef<*>?): Int = memScoped { SCardTransmit(hCard, pioSendPci?.getPointer(this), pbSendBuffer?.getPointer(this), cbSendLength, pioRecvPci?.getPointer(this), pbRecvBuffer?.getPointer(this), pcbRecvLength?.getPointer(this)) }

fun SCardGetTransmitCount(hCard: ULong, pcTransmitCount: CPointer<*>?): Int = proc(procs, 105, "WinSCard.dll", "SCardGetTransmitCount").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hCard.toLong(), address(pcTransmitCount))

fun SCardGetTransmitCount(hCard: ULong, pcTransmitCount: CValuesRef<*>?): Int = memScoped { SCardGetTransmitCount(hCard, pcTransmitCount?.getPointer(this)) }

fun SCardControl(hCard: ULong, dwControlCode: UInt, lpInBuffer: CPointer<*>?, cbInBufferSize: UInt, lpOutBuffer: CPointer<*>?, cbOutBufferSize: UInt, lpBytesReturned: CPointer<*>?): Int = proc(procs, 106, "WinSCard.dll", "SCardControl").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(hCard.toLong(), dwControlCode.toInt(), address(lpInBuffer), cbInBufferSize.toInt(), address(lpOutBuffer), cbOutBufferSize.toInt(), address(lpBytesReturned))

fun SCardControl(hCard: ULong, dwControlCode: UInt, lpInBuffer: CValuesRef<*>?, cbInBufferSize: UInt, lpOutBuffer: CValuesRef<*>?, cbOutBufferSize: UInt, lpBytesReturned: CValuesRef<*>?): Int = memScoped { SCardControl(hCard, dwControlCode, lpInBuffer?.getPointer(this), cbInBufferSize, lpOutBuffer?.getPointer(this), cbOutBufferSize, lpBytesReturned?.getPointer(this)) }

fun SCardGetAttrib(hCard: ULong, dwAttrId: UInt, pbAttr: CPointer<*>?, pcbAttrLen: CPointer<*>?): Int = proc(procs, 107, "WinSCard.dll", "SCardGetAttrib").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(hCard.toLong(), dwAttrId.toInt(), address(pbAttr), address(pcbAttrLen))

fun SCardGetAttrib(hCard: ULong, dwAttrId: UInt, pbAttr: CValuesRef<*>?, pcbAttrLen: CValuesRef<*>?): Int = memScoped { SCardGetAttrib(hCard, dwAttrId, pbAttr?.getPointer(this), pcbAttrLen?.getPointer(this)) }

fun SCardSetAttrib(hCard: ULong, dwAttrId: UInt, pbAttr: CPointer<*>?, cbAttrLen: UInt): Int = proc(procs, 108, "WinSCard.dll", "SCardSetAttrib").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(hCard.toLong(), dwAttrId.toInt(), address(pbAttr), cbAttrLen.toInt())

fun SCardSetAttrib(hCard: ULong, dwAttrId: UInt, pbAttr: CValuesRef<*>?, cbAttrLen: UInt): Int = memScoped { SCardSetAttrib(hCard, dwAttrId, pbAttr?.getPointer(this), cbAttrLen) }

fun SCardUIDlgSelectCardA(param0: CPointer<*>?): Int = proc(procs, 109, "SCARDDLG.dll", "SCardUIDlgSelectCardA").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0))

fun SCardUIDlgSelectCardA(param0: CValuesRef<*>?): Int = memScoped { SCardUIDlgSelectCardA(param0?.getPointer(this)) }

fun SCardUIDlgSelectCardW(param0: CPointer<*>?): Int = proc(procs, 110, "SCARDDLG.dll", "SCardUIDlgSelectCardW").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0))

fun SCardUIDlgSelectCardW(param0: CValuesRef<*>?): Int = memScoped { SCardUIDlgSelectCardW(param0?.getPointer(this)) }

fun GetOpenCardNameA(param0: CPointer<*>?): Int = proc(procs, 111, "SCARDDLG.dll", "GetOpenCardNameA").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0))

fun GetOpenCardNameA(param0: CValuesRef<*>?): Int = memScoped { GetOpenCardNameA(param0?.getPointer(this)) }

fun GetOpenCardNameW(param0: CPointer<*>?): Int = proc(procs, 112, "SCARDDLG.dll", "GetOpenCardNameW").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0))

fun GetOpenCardNameW(param0: CValuesRef<*>?): Int = memScoped { GetOpenCardNameW(param0?.getPointer(this)) }

fun SCardDlgExtendedError(): Int = proc(procs, 113, "SCARDDLG.dll", "SCardDlgExtendedError").toCPointer<CFunction<() -> Int>>()!!()

fun SCardReadCacheA(hContext: ULong, CardIdentifier: CPointer<*>?, FreshnessCounter: UInt, LookupName: CPointer<*>?, Data: CPointer<*>?, DataLen: CPointer<*>?): Int = proc(procs, 114, "WinSCard.dll", "SCardReadCacheA").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(hContext.toLong(), address(CardIdentifier), FreshnessCounter.toInt(), address(LookupName), address(Data), address(DataLen))

fun SCardReadCacheA(hContext: ULong, CardIdentifier: CValuesRef<*>?, FreshnessCounter: UInt, LookupName: CValuesRef<*>?, Data: CValuesRef<*>?, DataLen: CValuesRef<*>?): Int = memScoped { SCardReadCacheA(hContext, CardIdentifier?.getPointer(this), FreshnessCounter, LookupName?.getPointer(this), Data?.getPointer(this), DataLen?.getPointer(this)) }

fun SCardReadCacheW(hContext: ULong, CardIdentifier: CPointer<*>?, FreshnessCounter: UInt, LookupName: CPointer<*>?, Data: CPointer<*>?, DataLen: CPointer<*>?): Int = proc(procs, 115, "WinSCard.dll", "SCardReadCacheW").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(hContext.toLong(), address(CardIdentifier), FreshnessCounter.toInt(), address(LookupName), address(Data), address(DataLen))

fun SCardReadCacheW(hContext: ULong, CardIdentifier: CValuesRef<*>?, FreshnessCounter: UInt, LookupName: CValuesRef<*>?, Data: CValuesRef<*>?, DataLen: CValuesRef<*>?): Int = memScoped { SCardReadCacheW(hContext, CardIdentifier?.getPointer(this), FreshnessCounter, LookupName?.getPointer(this), Data?.getPointer(this), DataLen?.getPointer(this)) }

fun SCardWriteCacheA(hContext: ULong, CardIdentifier: CPointer<*>?, FreshnessCounter: UInt, LookupName: CPointer<*>?, Data: CPointer<*>?, DataLen: UInt): Int = proc(procs, 116, "WinSCard.dll", "SCardWriteCacheA").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Int>>()!!(hContext.toLong(), address(CardIdentifier), FreshnessCounter.toInt(), address(LookupName), address(Data), DataLen.toInt())

fun SCardWriteCacheA(hContext: ULong, CardIdentifier: CValuesRef<*>?, FreshnessCounter: UInt, LookupName: CValuesRef<*>?, Data: CValuesRef<*>?, DataLen: UInt): Int = memScoped { SCardWriteCacheA(hContext, CardIdentifier?.getPointer(this), FreshnessCounter, LookupName?.getPointer(this), Data?.getPointer(this), DataLen) }

fun SCardWriteCacheW(hContext: ULong, CardIdentifier: CPointer<*>?, FreshnessCounter: UInt, LookupName: CPointer<*>?, Data: CPointer<*>?, DataLen: UInt): Int = proc(procs, 117, "WinSCard.dll", "SCardWriteCacheW").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Int>>()!!(hContext.toLong(), address(CardIdentifier), FreshnessCounter.toInt(), address(LookupName), address(Data), DataLen.toInt())

fun SCardWriteCacheW(hContext: ULong, CardIdentifier: CValuesRef<*>?, FreshnessCounter: UInt, LookupName: CValuesRef<*>?, Data: CValuesRef<*>?, DataLen: UInt): Int = memScoped { SCardWriteCacheW(hContext, CardIdentifier?.getPointer(this), FreshnessCounter, LookupName?.getPointer(this), Data?.getPointer(this), DataLen) }

fun SCardGetReaderIconA(hContext: ULong, szReaderName: CPointer<*>?, pbIcon: CPointer<*>?, pcbIcon: CPointer<*>?): Int = proc(procs, 118, "WinSCard.dll", "SCardGetReaderIconA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(hContext.toLong(), address(szReaderName), address(pbIcon), address(pcbIcon))

fun SCardGetReaderIconA(hContext: ULong, szReaderName: CValuesRef<*>?, pbIcon: CValuesRef<*>?, pcbIcon: CValuesRef<*>?): Int = memScoped { SCardGetReaderIconA(hContext, szReaderName?.getPointer(this), pbIcon?.getPointer(this), pcbIcon?.getPointer(this)) }

fun SCardGetReaderIconW(hContext: ULong, szReaderName: CPointer<*>?, pbIcon: CPointer<*>?, pcbIcon: CPointer<*>?): Int = proc(procs, 119, "WinSCard.dll", "SCardGetReaderIconW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(hContext.toLong(), address(szReaderName), address(pbIcon), address(pcbIcon))

fun SCardGetReaderIconW(hContext: ULong, szReaderName: CValuesRef<*>?, pbIcon: CValuesRef<*>?, pcbIcon: CValuesRef<*>?): Int = memScoped { SCardGetReaderIconW(hContext, szReaderName?.getPointer(this), pbIcon?.getPointer(this), pcbIcon?.getPointer(this)) }

fun SCardGetDeviceTypeIdA(hContext: ULong, szReaderName: CPointer<*>?, pdwDeviceTypeId: CPointer<*>?): Int = proc(procs, 120, "WinSCard.dll", "SCardGetDeviceTypeIdA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hContext.toLong(), address(szReaderName), address(pdwDeviceTypeId))

fun SCardGetDeviceTypeIdA(hContext: ULong, szReaderName: CValuesRef<*>?, pdwDeviceTypeId: CValuesRef<*>?): Int = memScoped { SCardGetDeviceTypeIdA(hContext, szReaderName?.getPointer(this), pdwDeviceTypeId?.getPointer(this)) }

fun SCardGetDeviceTypeIdW(hContext: ULong, szReaderName: CPointer<*>?, pdwDeviceTypeId: CPointer<*>?): Int = proc(procs, 121, "WinSCard.dll", "SCardGetDeviceTypeIdW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hContext.toLong(), address(szReaderName), address(pdwDeviceTypeId))

fun SCardGetDeviceTypeIdW(hContext: ULong, szReaderName: CValuesRef<*>?, pdwDeviceTypeId: CValuesRef<*>?): Int = memScoped { SCardGetDeviceTypeIdW(hContext, szReaderName?.getPointer(this), pdwDeviceTypeId?.getPointer(this)) }

fun SCardGetReaderDeviceInstanceIdA(hContext: ULong, szReaderName: CPointer<*>?, szDeviceInstanceId: CPointer<*>?, pcchDeviceInstanceId: CPointer<*>?): Int = proc(procs, 122, "WinSCard.dll", "SCardGetReaderDeviceInstanceIdA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(hContext.toLong(), address(szReaderName), address(szDeviceInstanceId), address(pcchDeviceInstanceId))

fun SCardGetReaderDeviceInstanceIdA(hContext: ULong, szReaderName: CValuesRef<*>?, szDeviceInstanceId: CValuesRef<*>?, pcchDeviceInstanceId: CValuesRef<*>?): Int = memScoped { SCardGetReaderDeviceInstanceIdA(hContext, szReaderName?.getPointer(this), szDeviceInstanceId?.getPointer(this), pcchDeviceInstanceId?.getPointer(this)) }

fun SCardGetReaderDeviceInstanceIdW(hContext: ULong, szReaderName: CPointer<*>?, szDeviceInstanceId: CPointer<*>?, pcchDeviceInstanceId: CPointer<*>?): Int = proc(procs, 123, "WinSCard.dll", "SCardGetReaderDeviceInstanceIdW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(hContext.toLong(), address(szReaderName), address(szDeviceInstanceId), address(pcchDeviceInstanceId))

fun SCardGetReaderDeviceInstanceIdW(hContext: ULong, szReaderName: CValuesRef<*>?, szDeviceInstanceId: CValuesRef<*>?, pcchDeviceInstanceId: CValuesRef<*>?): Int = memScoped { SCardGetReaderDeviceInstanceIdW(hContext, szReaderName?.getPointer(this), szDeviceInstanceId?.getPointer(this), pcchDeviceInstanceId?.getPointer(this)) }

fun SCardListReadersWithDeviceInstanceIdA(hContext: ULong, szDeviceInstanceId: CPointer<*>?, mszReaders: CPointer<*>?, pcchReaders: CPointer<*>?): Int = proc(procs, 124, "WinSCard.dll", "SCardListReadersWithDeviceInstanceIdA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(hContext.toLong(), address(szDeviceInstanceId), address(mszReaders), address(pcchReaders))

fun SCardListReadersWithDeviceInstanceIdA(hContext: ULong, szDeviceInstanceId: CValuesRef<*>?, mszReaders: CValuesRef<*>?, pcchReaders: CValuesRef<*>?): Int = memScoped { SCardListReadersWithDeviceInstanceIdA(hContext, szDeviceInstanceId?.getPointer(this), mszReaders?.getPointer(this), pcchReaders?.getPointer(this)) }

fun SCardListReadersWithDeviceInstanceIdW(hContext: ULong, szDeviceInstanceId: CPointer<*>?, mszReaders: CPointer<*>?, pcchReaders: CPointer<*>?): Int = proc(procs, 125, "WinSCard.dll", "SCardListReadersWithDeviceInstanceIdW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(hContext.toLong(), address(szDeviceInstanceId), address(mszReaders), address(pcchReaders))

fun SCardListReadersWithDeviceInstanceIdW(hContext: ULong, szDeviceInstanceId: CValuesRef<*>?, mszReaders: CValuesRef<*>?, pcchReaders: CValuesRef<*>?): Int = memScoped { SCardListReadersWithDeviceInstanceIdW(hContext, szDeviceInstanceId?.getPointer(this), mszReaders?.getPointer(this), pcchReaders?.getPointer(this)) }

fun SCardAudit(hContext: ULong, dwEvent: UInt): Int = proc(procs, 126, "WinSCard.dll", "SCardAudit").toCPointer<CFunction<(Long, Int) -> Int>>()!!(hContext.toLong(), dwEvent.toInt())

class BINARY_BLOB_CREDENTIAL_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbBlob: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbBlob: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CERT_CREDENTIAL_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val rgbHashOfCert: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class CREDENTIALA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Type: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var TargetName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val LastWritten: platform.windows.FILETIME get() = memberAt(24L)
    var CredentialBlobSize: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var CredentialBlob: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var Persist: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var AttributeCount: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var Attributes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var TargetAlias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var UserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class CREDENTIALW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Type: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var TargetName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val LastWritten: platform.windows.FILETIME get() = memberAt(24L)
    var CredentialBlobSize: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var CredentialBlob: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var Persist: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var AttributeCount: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var Attributes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var TargetAlias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var UserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class CREDENTIAL_ATTRIBUTEA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Keyword: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ValueSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class CREDENTIAL_ATTRIBUTEW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Keyword: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ValueSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class CREDENTIAL_TARGET_INFORMATIONA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var TargetName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var NetbiosServerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var DnsServerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var NetbiosDomainName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var DnsDomainName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var DnsTreeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var PackageName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var CredTypeCount: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var CredTypes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class CREDENTIAL_TARGET_INFORMATIONW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var TargetName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var NetbiosServerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var DnsServerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var NetbiosDomainName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var DnsDomainName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var DnsTreeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var PackageName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var CredTypeCount: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var CredTypes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

typealias CREDSPP_SUBMIT_TYPE = Int

const val CredsspPasswordCreds: Int = 2

const val CredsspSchannelCreds: Int = 4

const val CredsspCertificateCreds: Int = 13

const val CredsspSubmitBufferBoth: Int = 50

const val CredsspSubmitBufferBothOld: Int = 51

const val CredsspCredEx: Int = 100

class CREDSSP_CRED(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var pSchannelCred: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pSpnegoCred: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class CREDSSP_CRED_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val Cred: CREDSSP_CRED get() = memberAt(16L)
}

typealias CREDUIWIN_FLAGS = UInt

const val CREDUIWIN_GENERIC: UInt = 0x1u

const val CREDUIWIN_CHECKBOX: UInt = 0x2u

const val CREDUIWIN_AUTHPACKAGE_ONLY: UInt = 0x10u

const val CREDUIWIN_IN_CRED_ONLY: UInt = 0x20u

const val CREDUIWIN_ENUMERATE_ADMINS: UInt = 0x100u

const val CREDUIWIN_ENUMERATE_CURRENT_USER: UInt = 0x200u

const val CREDUIWIN_SECURE_PROMPT: UInt = 0x1000u

const val CREDUIWIN_PREPROMPTING: UInt = 0x2000u

const val CREDUIWIN_PACK_32_WOW: UInt = 0x10000000u

typealias CREDUI_FLAGS = UInt

const val CREDUI_FLAGS_ALWAYS_SHOW_UI: UInt = 0x80u

const val CREDUI_FLAGS_COMPLETE_USERNAME: UInt = 0x800u

const val CREDUI_FLAGS_DO_NOT_PERSIST: UInt = 0x2u

const val CREDUI_FLAGS_EXCLUDE_CERTIFICATES: UInt = 0x8u

const val CREDUI_FLAGS_EXPECT_CONFIRMATION: UInt = 0x20000u

const val CREDUI_FLAGS_GENERIC_CREDENTIALS: UInt = 0x40000u

const val CREDUI_FLAGS_INCORRECT_PASSWORD: UInt = 0x1u

const val CREDUI_FLAGS_KEEP_USERNAME: UInt = 0x100000u

const val CREDUI_FLAGS_PASSWORD_ONLY_OK: UInt = 0x200u

const val CREDUI_FLAGS_PERSIST: UInt = 0x1000u

const val CREDUI_FLAGS_REQUEST_ADMINISTRATOR: UInt = 0x4u

const val CREDUI_FLAGS_REQUIRE_CERTIFICATE: UInt = 0x10u

const val CREDUI_FLAGS_REQUIRE_SMARTCARD: UInt = 0x100u

const val CREDUI_FLAGS_SERVER_CREDENTIAL: UInt = 0x4000u

const val CREDUI_FLAGS_SHOW_SAVE_CHECK_BOX: UInt = 0x40u

const val CREDUI_FLAGS_USERNAME_TARGET_CREDENTIALS: UInt = 0x80000u

const val CREDUI_FLAGS_VALIDATE_USERNAME: UInt = 0x400u

class CREDUI_INFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszMessageText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pszCaptionText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var hbmBanner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class CREDUI_INFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszMessageText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pszCaptionText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var hbmBanner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

typealias CRED_ENUMERATE_FLAGS = UInt

const val CRED_ENUMERATE_ALL_CREDENTIALS: UInt = 0x1u

typealias CRED_FLAGS = UInt

const val CRED_FLAGS_PASSWORD_FOR_CERT: UInt = 0x1u

const val CRED_FLAGS_PROMPT_NOW: UInt = 0x2u

const val CRED_FLAGS_USERNAME_TARGET: UInt = 0x4u

const val CRED_FLAGS_OWF_CRED_BLOB: UInt = 0x8u

const val CRED_FLAGS_REQUIRE_CONFIRMATION: UInt = 0x10u

const val CRED_FLAGS_WILDCARD_MATCH: UInt = 0x20u

const val CRED_FLAGS_VSM_PROTECTED: UInt = 0x40u

const val CRED_FLAGS_NGC_CERT: UInt = 0x80u

const val CRED_FLAGS_VALID_FLAGS: UInt = 0xf0ffu

const val CRED_FLAGS_VALID_INPUT_FLAGS: UInt = 0xf09fu

typealias CRED_MARSHAL_TYPE = Int

const val CertCredential: Int = 1

const val UsernameTargetCredential: Int = 2

const val BinaryBlobCredential: Int = 3

const val UsernameForPackedCredentials: Int = 4

const val BinaryBlobForSystem: Int = 5

typealias CRED_PACK_FLAGS = UInt

const val CRED_PACK_PROTECTED_CREDENTIALS: UInt = 0x1u

const val CRED_PACK_WOW_BUFFER: UInt = 0x2u

const val CRED_PACK_GENERIC_CREDENTIALS: UInt = 0x4u

const val CRED_PACK_ID_PROVIDER_CREDENTIALS: UInt = 0x8u

typealias CRED_PERSIST = UInt

const val CRED_PERSIST_NONE: UInt = 0x0u

const val CRED_PERSIST_SESSION: UInt = 0x1u

const val CRED_PERSIST_LOCAL_MACHINE: UInt = 0x2u

const val CRED_PERSIST_ENTERPRISE: UInt = 0x3u

typealias CRED_PROTECTION_TYPE = Int

const val CredUnprotected: Int = 0

const val CredUserProtection: Int = 1

const val CredTrustedProtection: Int = 2

const val CredForSystemProtection: Int = 3

typealias CRED_TYPE = UInt

const val CRED_TYPE_GENERIC: UInt = 0x1u

const val CRED_TYPE_DOMAIN_PASSWORD: UInt = 0x2u

const val CRED_TYPE_DOMAIN_CERTIFICATE: UInt = 0x3u

const val CRED_TYPE_DOMAIN_VISIBLE_PASSWORD: UInt = 0x4u

const val CRED_TYPE_GENERIC_CERTIFICATE: UInt = 0x5u

const val CRED_TYPE_DOMAIN_EXTENDED: UInt = 0x6u

const val CRED_TYPE_MAXIMUM: UInt = 0x7u

const val CRED_TYPE_MAXIMUM_EX: UInt = 0x3efu

class KeyCredentialManagerInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val containerId: GUID get() = memberAt(0L)
}

typealias KeyCredentialManagerOperationErrorStates = Int

const val KeyCredentialManagerOperationErrorStateNone: Int = 0

const val KeyCredentialManagerOperationErrorStateDeviceJoinFailure: Int = 1

const val KeyCredentialManagerOperationErrorStateTokenFailure: Int = 2

const val KeyCredentialManagerOperationErrorStateCertificateFailure: Int = 4

const val KeyCredentialManagerOperationErrorStateRemoteSessionFailure: Int = 8

const val KeyCredentialManagerOperationErrorStatePolicyFailure: Int = 16

const val KeyCredentialManagerOperationErrorStateHardwareFailure: Int = 32

const val KeyCredentialManagerOperationErrorStatePinExistsFailure: Int = 64

typealias KeyCredentialManagerOperationType = Int

const val KeyCredentialManagerProvisioning: Int = 0

const val KeyCredentialManagerPinChange: Int = 1

const val KeyCredentialManagerPinReset: Int = 2

class OPENCARDNAMEA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(176, 8)

    var dwStructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hSCardContext: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var lpstrGroupNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var nMaxGroupNames: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var lpstrCardNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var nMaxCardNames: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var rgguidInterfaces: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var cguidInterfaces: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var lpstrRdr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var nMaxRdr: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var lpstrCard: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var nMaxCard: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var lpstrTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var pvUserData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var dwShareMode: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var dwPreferredProtocols: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var dwActiveProtocol: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var lpfnConnect: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var lpfnCheck: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var lpfnDisconnect: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
    var hCardHandle: ULong
        get() = memberAt<ULongVar>(168L).value
        set(value) {
            memberAt<ULongVar>(168L).value = value
        }
}

class OPENCARDNAMEW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(176, 8)

    var dwStructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hSCardContext: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var lpstrGroupNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var nMaxGroupNames: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var lpstrCardNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var nMaxCardNames: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var rgguidInterfaces: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var cguidInterfaces: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var lpstrRdr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var nMaxRdr: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var lpstrCard: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var nMaxCard: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var lpstrTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var pvUserData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var dwShareMode: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var dwPreferredProtocols: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var dwActiveProtocol: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var lpfnConnect: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var lpfnCheck: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var lpfnDisconnect: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
    var hCardHandle: ULong
        get() = memberAt<ULongVar>(168L).value
        set(value) {
            memberAt<ULongVar>(168L).value = value
        }
}

class OPENCARDNAME_EXA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    var dwStructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hSCardContext: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var lpstrTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var lpstrSearchDesc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var hIcon: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pOpenCardSearchCriteria: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lpfnConnect: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pvUserData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var dwShareMode: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var dwPreferredProtocols: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var lpstrRdr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var nMaxRdr: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var lpstrCard: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var nMaxCard: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var dwActiveProtocol: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var hCardHandle: ULong
        get() = memberAt<ULongVar>(120L).value
        set(value) {
            memberAt<ULongVar>(120L).value = value
        }
}

class OPENCARDNAME_EXW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    var dwStructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hSCardContext: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var lpstrTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var lpstrSearchDesc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var hIcon: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pOpenCardSearchCriteria: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lpfnConnect: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pvUserData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var dwShareMode: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var dwPreferredProtocols: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var lpstrRdr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var nMaxRdr: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var lpstrCard: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var nMaxCard: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var dwActiveProtocol: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var hCardHandle: ULong
        get() = memberAt<ULongVar>(120L).value
        set(value) {
            memberAt<ULongVar>(120L).value = value
        }
}

class OPENCARD_SEARCH_CRITERIAA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var dwStructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpstrGroupNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var nMaxGroupNames: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var rgguidInterfaces: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cguidInterfaces: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var lpstrCardNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var nMaxCardNames: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var lpfnCheck: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lpfnConnect: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var lpfnDisconnect: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pvUserData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var dwShareMode: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var dwPreferredProtocols: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
}

class OPENCARD_SEARCH_CRITERIAW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var dwStructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpstrGroupNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var nMaxGroupNames: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var rgguidInterfaces: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cguidInterfaces: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var lpstrCardNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var nMaxCardNames: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var lpfnCheck: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lpfnConnect: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var lpfnDisconnect: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pvUserData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var dwShareMode: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var dwPreferredProtocols: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
}

class READER_SEL_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 4)

        class _ReaderAndContainerParameter_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 4)

            var cbReaderNameOffset: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var cchReaderNameLength: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var cbContainerNameOffset: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var cchContainerNameLength: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var dwDesiredCardModuleVersion: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var dwCspFlags: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _SerialNumberParameter_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(12, 4)

            var cbSerialNumberOffset: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var cbSerialNumberLength: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var dwDesiredCardModuleVersion: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
        }

        val ReaderAndContainerParameter: _ReaderAndContainerParameter_e__Struct get() = memberAt(0L)
        val SerialNumberParameter: _SerialNumberParameter_e__Struct get() = memberAt(0L)
    }

    var dwShareMode: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwPreferredProtocols: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MatchType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(12L)
}

typealias READER_SEL_REQUEST_MATCH_TYPE = Int

const val RSR_MATCH_TYPE_READER_AND_CONTAINER: Int = 1

const val RSR_MATCH_TYPE_SERIAL_NUMBER: Int = 2

const val RSR_MATCH_TYPE_ALL_CARDS: Int = 3

class READER_SEL_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var cbReaderNameOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cchReaderNameLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbCardNameOffset: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cchCardNameLength: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class SCARD_ATRMASK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(76, 4)

    var cbAtr: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val rgbAtr: CPointer<UByteVar> get() = arrayMemberAt(4L)
    val rgbMask: CPointer<UByteVar> get() = arrayMemberAt(40L)
}

class SCARD_IO_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwProtocol: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbPciLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class SCARD_READERSTATEA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var szReader: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pvUserData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwCurrentState: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwEventState: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var cbAtr: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val rgbAtr: CPointer<UByteVar> get() = arrayMemberAt(28L)
}

class SCARD_READERSTATEW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var szReader: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pvUserData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwCurrentState: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwEventState: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var cbAtr: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val rgbAtr: CPointer<UByteVar> get() = arrayMemberAt(28L)
}

typealias SCARD_SCOPE = UInt

const val SCARD_SCOPE_USER: UInt = 0x0u

const val SCARD_SCOPE_SYSTEM: UInt = 0x2u

typealias SCARD_STATE = UInt

const val SCARD_STATE_UNAWARE: UInt = 0x0u

const val SCARD_STATE_IGNORE: UInt = 0x1u

const val SCARD_STATE_UNAVAILABLE: UInt = 0x8u

const val SCARD_STATE_EMPTY: UInt = 0x10u

const val SCARD_STATE_PRESENT: UInt = 0x20u

const val SCARD_STATE_ATRMATCH: UInt = 0x40u

const val SCARD_STATE_EXCLUSIVE: UInt = 0x80u

const val SCARD_STATE_INUSE: UInt = 0x100u

const val SCARD_STATE_MUTE: UInt = 0x200u

const val SCARD_STATE_CHANGED: UInt = 0x2u

const val SCARD_STATE_UNKNOWN: UInt = 0x4u

class SCARD_T0_COMMAND(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(5, 1)

    var bCla: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bIns: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var bP1: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var bP2: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var bP3: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
}

class SCARD_T0_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(5, 1)

        val CmdBytes: SCARD_T0_COMMAND get() = memberAt(0L)
        val rgbHeader: CPointer<UByteVar> get() = arrayMemberAt(0L)
    }

    val ioRequest: SCARD_IO_REQUEST get() = memberAt(0L)
    var bSw1: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var bSw2: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(10L)
}

class SCARD_T1_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val ioRequest: SCARD_IO_REQUEST get() = memberAt(0L)
}

class SecHandle(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwLower: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwUpper: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class SecPkgContext_ClientCreds(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var AuthBufferLen: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var AuthBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class USERNAME_TARGET_CREDENTIAL_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var UserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

