@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.security.cryptography.ui

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(10)

const val CRYTPDLG_FLAGS_MASK: UInt = 0xff000000u

const val CRYPTDLG_REVOCATION_DEFAULT: UInt = 0x0u

const val CRYPTDLG_REVOCATION_ONLINE: UInt = 0x80000000u

const val CRYPTDLG_REVOCATION_CACHE: UInt = 0x40000000u

const val CRYPTDLG_REVOCATION_NONE: UInt = 0x20000000u

const val CRYPTDLG_CACHE_ONLY_URL_RETRIEVAL: UInt = 0x10000000u

const val CRYPTDLG_DISABLE_AIA: UInt = 0x8000000u

const val CRYPTDLG_POLICY_MASK: UInt = 0xffffu

const val POLICY_IGNORE_NON_CRITICAL_BC: UInt = 0x1u

const val CRYPTDLG_ACTION_MASK: UInt = 0xffff0000u

const val ACTION_REVOCATION_DEFAULT_ONLINE: UInt = 0x10000u

const val ACTION_REVOCATION_DEFAULT_CACHE: UInt = 0x20000u

const val CERT_DISPWELL_SELECT: UInt = 0x1u

const val CERT_DISPWELL_TRUST_CA_CERT: UInt = 0x2u

const val CERT_DISPWELL_TRUST_LEAF_CERT: UInt = 0x3u

const val CERT_DISPWELL_TRUST_ADD_CA_CERT: UInt = 0x4u

const val CERT_DISPWELL_TRUST_ADD_LEAF_CERT: UInt = 0x5u

const val CERT_DISPWELL_DISTRUST_CA_CERT: UInt = 0x6u

const val CERT_DISPWELL_DISTRUST_LEAF_CERT: UInt = 0x7u

const val CERT_DISPWELL_DISTRUST_ADD_CA_CERT: UInt = 0x8u

const val CERT_DISPWELL_DISTRUST_ADD_LEAF_CERT: UInt = 0x9u

const val CSS_SELECTCERT_MASK: UInt = 0xffffffu

const val SELCERT_PROPERTIES: UInt = 0x64u

const val SELCERT_FINEPRINT: UInt = 0x65u

const val SELCERT_CERTLIST: UInt = 0x66u

const val SELCERT_ISSUED_TO: UInt = 0x67u

const val SELCERT_VALIDITY: UInt = 0x68u

const val SELCERT_ALGORITHM: UInt = 0x69u

const val SELCERT_SERIAL_NUM: UInt = 0x6au

const val SELCERT_THUMBPRINT: UInt = 0x6bu

const val CM_VIEWFLAGS_MASK: UInt = 0xffffffu

const val CERTVIEW_CRYPTUI_LPARAM: UInt = 0x800000u

const val CERT_FILTER_OP_EXISTS: UInt = 0x1u

const val CERT_FILTER_OP_NOT_EXISTS: UInt = 0x2u

const val CERT_FILTER_OP_EQUALITY: UInt = 0x3u

const val CERT_FILTER_INCLUDE_V1_CERTS: UInt = 0x1u

const val CERT_FILTER_VALID_TIME_RANGE: UInt = 0x2u

const val CERT_FILTER_VALID_SIGNATURE: UInt = 0x4u

const val CERT_FILTER_LEAF_CERTS_ONLY: UInt = 0x8u

const val CERT_FILTER_ISSUER_CERTS_ONLY: UInt = 0x10u

const val CERT_FILTER_KEY_EXISTS: UInt = 0x20u

val CERT_CERTIFICATE_ACTION_VERIFY: CValue<GUID> get() = guidOf(0x7801ebd0u, 0xcf4bu, 0x11d0u, 0x851f0060979387eauL)

const val szCERT_CERTIFICATE_ACTION_VERIFY: String = "{7801ebd0-cf4b-11d0-851f-0060979387ea}"

const val CERT_VALIDITY_BEFORE_START: UInt = 0x1u

const val CERT_VALIDITY_AFTER_END: UInt = 0x2u

const val CERT_VALIDITY_SIGNATURE_FAILS: UInt = 0x4u

const val CERT_VALIDITY_CERTIFICATE_REVOKED: UInt = 0x8u

const val CERT_VALIDITY_KEY_USAGE_EXT_FAILURE: UInt = 0x10u

const val CERT_VALIDITY_EXTENDED_USAGE_FAILURE: UInt = 0x20u

const val CERT_VALIDITY_NAME_CONSTRAINTS_FAILURE: UInt = 0x40u

const val CERT_VALIDITY_UNKNOWN_CRITICAL_EXTENSION: UInt = 0x80u

const val CERT_VALIDITY_ISSUER_INVALID: UInt = 0x100u

const val CERT_VALIDITY_OTHER_EXTENSION_FAILURE: UInt = 0x200u

const val CERT_VALIDITY_PERIOD_NESTING_FAILURE: UInt = 0x400u

const val CERT_VALIDITY_OTHER_ERROR: UInt = 0x800u

const val CERT_VALIDITY_ISSUER_DISTRUST: UInt = 0x2000000u

const val CERT_VALIDITY_EXPLICITLY_DISTRUSTED: UInt = 0x1000000u

const val CERT_VALIDITY_NO_ISSUER_CERT_FOUND: UInt = 0x10000000u

const val CERT_VALIDITY_NO_CRL_FOUND: UInt = 0x20000000u

const val CERT_VALIDITY_CRL_OUT_OF_DATE: UInt = 0x40000000u

const val CERT_VALIDITY_NO_TRUST_DATA: UInt = 0x80000000u

const val CERT_VALIDITY_MASK_TRUST: UInt = 0xffff0000u

const val CERT_VALIDITY_MASK_VALIDITY: UInt = 0xffffu

const val CERT_TRUST_MASK: UInt = 0xffffffu

const val CERT_TRUST_DO_FULL_SEARCH: UInt = 0x1u

const val CERT_TRUST_PERMIT_MISSING_CRLS: UInt = 0x2u

const val CERT_TRUST_DO_FULL_TRUST: UInt = 0x5u

const val CERT_CREDENTIAL_PROVIDER_ID: Int = -509

const val CRYPTUI_SELECT_ISSUEDTO_COLUMN: ULong = 0x1uL

const val CRYPTUI_SELECT_ISSUEDBY_COLUMN: ULong = 0x2uL

const val CRYPTUI_SELECT_INTENDEDUSE_COLUMN: ULong = 0x4uL

const val CRYPTUI_SELECT_FRIENDLYNAME_COLUMN: ULong = 0x8uL

const val CRYPTUI_SELECT_LOCATION_COLUMN: ULong = 0x10uL

const val CRYPTUI_SELECT_EXPIRATION_COLUMN: ULong = 0x20uL

const val CRYPTUI_CERT_MGR_TAB_MASK: UInt = 0xfu

const val CRYPTUI_CERT_MGR_PUBLISHER_TAB: UInt = 0x4u

const val CRYPTUI_CERT_MGR_SINGLE_TAB_FLAG: UInt = 0x8000u

const val CRYPTUI_WIZ_DIGITAL_SIGN_EXCLUDE_PAGE_HASHES: UInt = 0x2u

const val CRYPTUI_WIZ_DIGITAL_SIGN_INCLUDE_PAGE_HASHES: UInt = 0x4u

const val CRYPTUI_WIZ_EXPORT_FORMAT_SERIALIZED_CERT_STORE: UInt = 0x5u

fun CryptUIDlgViewContext(dwContextType: UInt, pvContext: CPointer<*>?, hwnd: CPointer<*>?, pwszTitle: CPointer<*>?, dwFlags: UInt, pvReserved: CPointer<*>?): Int = proc(procs, 0, "CRYPTUI.dll", "CryptUIDlgViewContext").toCPointer<CFunction<(Int, Long, Long, Long, Int, Long) -> Int>>()!!(dwContextType.toInt(), address(pvContext), address(hwnd), address(pwszTitle), dwFlags.toInt(), address(pvReserved))

fun CryptUIDlgViewContext(dwContextType: UInt, pvContext: CValuesRef<*>?, hwnd: CValuesRef<*>?, pwszTitle: CValuesRef<*>?, dwFlags: UInt, pvReserved: CValuesRef<*>?): Int = memScoped { CryptUIDlgViewContext(dwContextType, pvContext?.getPointer(this), hwnd?.getPointer(this), pwszTitle?.getPointer(this), dwFlags, pvReserved?.getPointer(this)) }

fun CryptUIDlgSelectCertificateFromStore(hCertStore: CPointer<*>?, hwnd: CPointer<*>?, pwszTitle: CPointer<*>?, pwszDisplayString: CPointer<*>?, dwDontUseColumn: UInt, dwFlags: UInt, pvReserved: CPointer<*>?): COpaquePointer? = proc(procs, 1, "CRYPTUI.dll", "CryptUIDlgSelectCertificateFromStore").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Long) -> Long>>()!!(address(hCertStore), address(hwnd), address(pwszTitle), address(pwszDisplayString), dwDontUseColumn.toInt(), dwFlags.toInt(), address(pvReserved)).toCPointer<COpaque>()

fun CryptUIDlgSelectCertificateFromStore(hCertStore: CValuesRef<*>?, hwnd: CValuesRef<*>?, pwszTitle: CValuesRef<*>?, pwszDisplayString: CValuesRef<*>?, dwDontUseColumn: UInt, dwFlags: UInt, pvReserved: CValuesRef<*>?): COpaquePointer? = memScoped { CryptUIDlgSelectCertificateFromStore(hCertStore?.getPointer(this), hwnd?.getPointer(this), pwszTitle?.getPointer(this), pwszDisplayString?.getPointer(this), dwDontUseColumn, dwFlags, pvReserved?.getPointer(this)) }

fun CertSelectionGetSerializedBlob(pcsi: CPointer<*>?, ppOutBuffer: CPointer<*>?, pulOutBufferSize: CPointer<*>?): Int = proc(procs, 2, "CRYPTUI.dll", "CertSelectionGetSerializedBlob").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pcsi), address(ppOutBuffer), address(pulOutBufferSize))

fun CertSelectionGetSerializedBlob(pcsi: CValuesRef<*>?, ppOutBuffer: CValuesRef<*>?, pulOutBufferSize: CValuesRef<*>?): Int = memScoped { CertSelectionGetSerializedBlob(pcsi?.getPointer(this), ppOutBuffer?.getPointer(this), pulOutBufferSize?.getPointer(this)) }

fun CryptUIDlgCertMgr(pCryptUICertMgr: CPointer<*>?): Int = proc(procs, 3, "CRYPTUI.dll", "CryptUIDlgCertMgr").toCPointer<CFunction<(Long) -> Int>>()!!(address(pCryptUICertMgr))

fun CryptUIDlgCertMgr(pCryptUICertMgr: CValuesRef<*>?): Int = memScoped { CryptUIDlgCertMgr(pCryptUICertMgr?.getPointer(this)) }

fun CryptUIWizDigitalSign(dwFlags: UInt, hwndParent: CPointer<*>?, pwszWizardTitle: CPointer<*>?, pDigitalSignInfo: CPointer<*>?, ppSignContext: CPointer<*>?): Int = proc(procs, 4, "CRYPTUI.dll", "CryptUIWizDigitalSign").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(hwndParent), address(pwszWizardTitle), address(pDigitalSignInfo), address(ppSignContext))

fun CryptUIWizDigitalSign(dwFlags: UInt, hwndParent: CValuesRef<*>?, pwszWizardTitle: CValuesRef<*>?, pDigitalSignInfo: CValuesRef<*>?, ppSignContext: CValuesRef<*>?): Int = memScoped { CryptUIWizDigitalSign(dwFlags, hwndParent?.getPointer(this), pwszWizardTitle?.getPointer(this), pDigitalSignInfo?.getPointer(this), ppSignContext?.getPointer(this)) }

fun CryptUIWizFreeDigitalSignContext(pSignContext: CPointer<*>?): Int = proc(procs, 5, "CRYPTUI.dll", "CryptUIWizFreeDigitalSignContext").toCPointer<CFunction<(Long) -> Int>>()!!(address(pSignContext))

fun CryptUIWizFreeDigitalSignContext(pSignContext: CValuesRef<*>?): Int = memScoped { CryptUIWizFreeDigitalSignContext(pSignContext?.getPointer(this)) }

fun CryptUIDlgViewCertificateW(pCertViewInfo: CPointer<*>?, pfPropertiesChanged: CPointer<*>?): Int = proc(procs, 6, "CRYPTUI.dll", "CryptUIDlgViewCertificateW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pCertViewInfo), address(pfPropertiesChanged))

fun CryptUIDlgViewCertificateW(pCertViewInfo: CValuesRef<*>?, pfPropertiesChanged: CValuesRef<*>?): Int = memScoped { CryptUIDlgViewCertificateW(pCertViewInfo?.getPointer(this), pfPropertiesChanged?.getPointer(this)) }

fun CryptUIDlgViewCertificateA(pCertViewInfo: CPointer<*>?, pfPropertiesChanged: CPointer<*>?): Int = proc(procs, 7, "CRYPTUI.dll", "CryptUIDlgViewCertificateA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pCertViewInfo), address(pfPropertiesChanged))

fun CryptUIDlgViewCertificateA(pCertViewInfo: CValuesRef<*>?, pfPropertiesChanged: CValuesRef<*>?): Int = memScoped { CryptUIDlgViewCertificateA(pCertViewInfo?.getPointer(this), pfPropertiesChanged?.getPointer(this)) }

fun CryptUIWizExport(dwFlags: UInt, hwndParent: CPointer<*>?, pwszWizardTitle: CPointer<*>?, pExportInfo: CPointer<*>?, pvoid: CPointer<*>?): Int = proc(procs, 8, "CRYPTUI.dll", "CryptUIWizExport").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(hwndParent), address(pwszWizardTitle), address(pExportInfo), address(pvoid))

fun CryptUIWizExport(dwFlags: UInt, hwndParent: CValuesRef<*>?, pwszWizardTitle: CValuesRef<*>?, pExportInfo: CValuesRef<*>?, pvoid: CValuesRef<*>?): Int = memScoped { CryptUIWizExport(dwFlags, hwndParent?.getPointer(this), pwszWizardTitle?.getPointer(this), pExportInfo?.getPointer(this), pvoid?.getPointer(this)) }

fun CryptUIWizImport(dwFlags: UInt, hwndParent: CPointer<*>?, pwszWizardTitle: CPointer<*>?, pImportSrc: CPointer<*>?, hDestCertStore: CPointer<*>?): Int = proc(procs, 9, "CRYPTUI.dll", "CryptUIWizImport").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(hwndParent), address(pwszWizardTitle), address(pImportSrc), address(hDestCertStore))

fun CryptUIWizImport(dwFlags: UInt, hwndParent: CValuesRef<*>?, pwszWizardTitle: CValuesRef<*>?, pImportSrc: CValuesRef<*>?, hDestCertStore: CValuesRef<*>?): Int = memScoped { CryptUIWizImport(dwFlags, hwndParent?.getPointer(this), pwszWizardTitle?.getPointer(this), pImportSrc?.getPointer(this), hDestCertStore?.getPointer(this)) }

class CERT_FILTER_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cExtensionChecks: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var arrayExtensionChecks: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwCheckingFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class CERT_FILTER_EXTENSION_MATCH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var szExtensionOID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwTestOperation: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pbTestData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cbTestData: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class CERT_SELECTUI_INPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var hStore: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var prgpChain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cChain: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class CERT_SELECT_STRUCT_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pTemplateName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var szTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var cCertStore: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var arrayCertStore: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var szPurposeOid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var cCertContext: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var arrayCertContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(88L).value
        set(value) {
            memberAt<LongVar>(88L).value = value
        }
    var pfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var pfnFilter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var szHelpFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var dwHelpId: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var hprov: ULong
        get() = memberAt<ULongVar>(128L).value
        set(value) {
            memberAt<ULongVar>(128L).value = value
        }
}

typealias CERT_SELECT_STRUCT_FLAGS = UInt

const val CSS_HIDE_PROPERTIES: UInt = 0x1u

const val CSS_ENABLEHOOK: UInt = 0x2u

const val CSS_ALLOWMULTISELECT: UInt = 0x4u

const val CSS_SHOW_HELP: UInt = 0x10u

const val CSS_ENABLETEMPLATE: UInt = 0x20u

const val CSS_ENABLETEMPLATEHANDLE: UInt = 0x40u

class CERT_SELECT_STRUCT_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pTemplateName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var szTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var cCertStore: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var arrayCertStore: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var szPurposeOid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var cCertContext: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var arrayCertContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(88L).value
        set(value) {
            memberAt<LongVar>(88L).value = value
        }
    var pfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var pfnFilter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var szHelpFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var dwHelpId: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var hprov: ULong
        get() = memberAt<ULongVar>(128L).value
        set(value) {
            memberAt<ULongVar>(128L).value = value
        }
}

class CERT_VERIFY_CERTIFICATE_TRUST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pccert: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwIgnoreErr: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var pdwErrors: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pszUsageOid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var hprov: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var cRootStores: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var rghstoreRoots: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var cStores: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var rghstoreCAs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var cTrustStores: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var rghstoreTrust: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(96L).value
        set(value) {
            memberAt<LongVar>(96L).value = value
        }
    var pfnTrustHelper: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var pcChain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var prgChain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var prgdwErrors: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var prgpbTrustInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
}

class CERT_VIEWPROPERTIES_STRUCT_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(160, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var szTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pCertContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var arrayPurposes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var cArrayPurposes: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var cRootStores: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var rghstoreRoots: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var cStores: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var rghstoreCAs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var cTrustStores: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var rghstoreTrust: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var hprov: ULong
        get() = memberAt<ULongVar>(104L).value
        set(value) {
            memberAt<ULongVar>(104L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(112L).value
        set(value) {
            memberAt<LongVar>(112L).value = value
        }
    var dwPad: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var szHelpFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var dwHelpId: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var nStartPage: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
    var cArrayPropSheetPages: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    var arrayPropSheetPages: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
}

typealias CERT_VIEWPROPERTIES_STRUCT_FLAGS = UInt

const val CM_ENABLEHOOK: UInt = 0x1u

const val CM_SHOW_HELP: UInt = 0x2u

const val CM_SHOW_HELPICON: UInt = 0x4u

const val CM_ENABLETEMPLATE: UInt = 0x8u

const val CM_HIDE_ADVANCEPAGE: UInt = 0x10u

const val CM_HIDE_TRUSTPAGE: UInt = 0x20u

const val CM_NO_NAMECHANGE: UInt = 0x40u

const val CM_NO_EDITTRUST: UInt = 0x80u

const val CM_HIDE_DETAILPAGE: UInt = 0x100u

const val CM_ADD_CERT_STORES: UInt = 0x200u

class CERT_VIEWPROPERTIES_STRUCT_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(160, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var szTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pCertContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var arrayPurposes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var cArrayPurposes: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var cRootStores: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var rghstoreRoots: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var cStores: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var rghstoreCAs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var cTrustStores: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var rghstoreTrust: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var hprov: ULong
        get() = memberAt<ULongVar>(104L).value
        set(value) {
            memberAt<ULongVar>(104L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(112L).value
        set(value) {
            memberAt<LongVar>(112L).value = value
        }
    var dwPad: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var szHelpFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var dwHelpId: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var nStartPage: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
    var cArrayPropSheetPages: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    var arrayPropSheetPages: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
}

class CRYPTUI_CERT_MGR_STRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pwszTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pszInitUsageOID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class CRYPTUI_INITDIALOG_STRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var lParam: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var pCertContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias CRYPTUI_VIEWCERTIFICATE_FLAGS = UInt

const val CRYPTUI_HIDE_HIERARCHYPAGE: UInt = 0x1u

const val CRYPTUI_HIDE_DETAILPAGE: UInt = 0x2u

const val CRYPTUI_DISABLE_EDITPROPERTIES: UInt = 0x4u

const val CRYPTUI_ENABLE_EDITPROPERTIES: UInt = 0x8u

const val CRYPTUI_DISABLE_ADDTOSTORE: UInt = 0x10u

const val CRYPTUI_ENABLE_ADDTOSTORE: UInt = 0x20u

const val CRYPTUI_ACCEPT_DECLINE_STYLE: UInt = 0x40u

const val CRYPTUI_IGNORE_UNTRUSTED_ROOT: UInt = 0x80u

const val CRYPTUI_DONT_OPEN_STORES: UInt = 0x100u

const val CRYPTUI_ONLY_OPEN_ROOT_STORE: UInt = 0x200u

const val CRYPTUI_WARN_UNTRUSTED_ROOT: UInt = 0x400u

const val CRYPTUI_ENABLE_REVOCATION_CHECKING: UInt = 0x800u

const val CRYPTUI_WARN_REMOTE_TRUST: UInt = 0x1000u

const val CRYPTUI_DISABLE_EXPORT: UInt = 0x2000u

const val CRYPTUI_ENABLE_REVOCATION_CHECK_END_CERT: UInt = 0x4000u

const val CRYPTUI_ENABLE_REVOCATION_CHECK_CHAIN: UInt = 0x8000u

const val CRYPTUI_ENABLE_REVOCATION_CHECK_CHAIN_EXCLUDE_ROOT: UInt = 0x800u

const val CRYPTUI_DISABLE_HTMLLINK: UInt = 0x10000u

const val CRYPTUI_DISABLE_ISSUERSTATEMENT: UInt = 0x20000u

const val CRYPTUI_CACHE_ONLY_URL_RETRIEVAL: UInt = 0x40000u

class CRYPTUI_VIEWCERTIFICATE_STRUCTA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pCryptProviderData: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var hWVTStateData: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var szTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pCertContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var rgszPurposes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var cPurposes: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(56L)
    var fpCryptProviderDataTrustedUsage: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var idxSigner: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var idxCert: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var fCounterSigner: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
    var idxCounterSigner: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var cStores: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var rghStores: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var cPropSheetPages: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var rgPropSheetPages: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var nStartPage: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
}

class CRYPTUI_VIEWCERTIFICATE_STRUCTW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pCryptProviderData: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var hWVTStateData: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var szTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pCertContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var rgszPurposes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var cPurposes: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(56L)
    var fpCryptProviderDataTrustedUsage: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var idxSigner: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var idxCert: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var fCounterSigner: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
    var idxCounterSigner: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var cStores: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var rghStores: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var cPropSheetPages: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var rgPropSheetPages: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var nStartPage: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
}

typealias CRYPTUI_WIZ_DIGITAL_ADDITIONAL_CERT_CHOICE = UInt

const val CRYPTUI_WIZ_DIGITAL_SIGN_ADD_CHAIN: UInt = 0x1u

const val CRYPTUI_WIZ_DIGITAL_SIGN_ADD_CHAIN_NO_ROOT: UInt = 0x2u

const val CRYPTUI_WIZ_DIGITAL_SIGN_ADD_NONE: UInt = 0x0u

typealias CRYPTUI_WIZ_DIGITAL_SIGN = UInt

const val CRYPTUI_WIZ_DIGITAL_SIGN_CERT: UInt = 0x1u

const val CRYPTUI_WIZ_DIGITAL_SIGN_STORE: UInt = 0x2u

const val CRYPTUI_WIZ_DIGITAL_SIGN_PVK: UInt = 0x3u

const val CRYPTUI_WIZ_DIGITAL_SIGN_NONE: UInt = 0x0u

class CRYPTUI_WIZ_DIGITAL_SIGN_BLOB_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pGuidSubject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbBlob: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pbBlob: COpaquePointer?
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

class CRYPTUI_WIZ_DIGITAL_SIGN_CERT_PVK_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pPvkFileInfo: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pPvkProvInfo: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pwszSigningCertFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwPvkChoice: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(24L)
}

class CRYPTUI_WIZ_DIGITAL_SIGN_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbBlob: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pbBlob: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CRYPTUI_WIZ_DIGITAL_SIGN_EXTENDED_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwAttrFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pwszDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwszMoreInfoLocation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pszHashAlg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pwszSigningCertDisplayString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var hAdditionalCertStore: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var psAuthenticated: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var psUnauthenticated: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class CRYPTUI_WIZ_DIGITAL_SIGN_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pwszFileName: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pSignBlobInfo: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pSigningCertContext: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pSigningCertStore: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pSigningCertPvkInfo: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwSubjectChoice: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(8L)
    var dwSigningCertChoice: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(24L)
    var pwszTimestampURL: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dwAdditionalCertChoice: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var pSignExtInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class CRYPTUI_WIZ_DIGITAL_SIGN_PVK_FILE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pwszPvkFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwszProvName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwProvType: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

typealias CRYPTUI_WIZ_DIGITAL_SIGN_PVK_OPTION = UInt

const val CRYPTUI_WIZ_DIGITAL_SIGN_PVK_FILE: UInt = 0x1u

const val CRYPTUI_WIZ_DIGITAL_SIGN_PVK_PROV: UInt = 0x2u

typealias CRYPTUI_WIZ_DIGITAL_SIGN_SIG_TYPE = UInt

const val CRYPTUI_WIZ_DIGITAL_SIGN_COMMERCIAL: UInt = 0x1u

const val CRYPTUI_WIZ_DIGITAL_SIGN_INDIVIDUAL: UInt = 0x2u

class CRYPTUI_WIZ_DIGITAL_SIGN_STORE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cCertStore: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var rghCertStore: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pFilterCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pvCallbackData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias CRYPTUI_WIZ_DIGITAL_SIGN_SUBJECT = UInt

const val CRYPTUI_WIZ_DIGITAL_SIGN_SUBJECT_BLOB: UInt = 0x2u

const val CRYPTUI_WIZ_DIGITAL_SIGN_SUBJECT_FILE: UInt = 0x1u

const val CRYPTUI_WIZ_DIGITAL_SIGN_SUBJECT_NONE: UInt = 0x0u

class CRYPTUI_WIZ_EXPORT_CERTCONTEXT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwExportFormat: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fExportChain: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var fExportPrivateKeys: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var pwszPassword: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var fStrongEncryption: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

typealias CRYPTUI_WIZ_EXPORT_FORMAT = UInt

const val CRYPTUI_WIZ_EXPORT_FORMAT_DER: UInt = 0x1u

const val CRYPTUI_WIZ_EXPORT_FORMAT_PFX: UInt = 0x2u

const val CRYPTUI_WIZ_EXPORT_FORMAT_PKCS7: UInt = 0x3u

const val CRYPTUI_WIZ_EXPORT_FORMAT_BASE64: UInt = 0x4u

const val CRYPTUI_WIZ_EXPORT_FORMAT_CRL: UInt = 0x6u

const val CRYPTUI_WIZ_EXPORT_FORMAT_CTL: UInt = 0x7u

class CRYPTUI_WIZ_EXPORT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pCertContext: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pCTLContext: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pCRLContext: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var hCertStore: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pwszExportFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwSubjectChoice: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(24L)
    var cStores: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var rghStores: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

typealias CRYPTUI_WIZ_EXPORT_SUBJECT = UInt

const val CRYPTUI_WIZ_EXPORT_CERT_CONTEXT: UInt = 0x1u

const val CRYPTUI_WIZ_EXPORT_CTL_CONTEXT: UInt = 0x2u

const val CRYPTUI_WIZ_EXPORT_CRL_CONTEXT: UInt = 0x3u

const val CRYPTUI_WIZ_EXPORT_CERT_STORE: UInt = 0x4u

const val CRYPTUI_WIZ_EXPORT_CERT_STORE_CERTIFICATES_ONLY: UInt = 0x5u

typealias CRYPTUI_WIZ_FLAGS = UInt

const val CRYPTUI_WIZ_NO_UI: UInt = 0x1u

const val CRYPTUI_WIZ_IGNORE_NO_UI_FLAG_FOR_CSPS: UInt = 0x2u

const val CRYPTUI_WIZ_NO_UI_EXCEPT_CSP: UInt = 0x3u

const val CRYPTUI_WIZ_IMPORT_ALLOW_CERT: UInt = 0x20000u

const val CRYPTUI_WIZ_IMPORT_ALLOW_CRL: UInt = 0x40000u

const val CRYPTUI_WIZ_IMPORT_ALLOW_CTL: UInt = 0x80000u

const val CRYPTUI_WIZ_IMPORT_NO_CHANGE_DEST_STORE: UInt = 0x10000u

const val CRYPTUI_WIZ_IMPORT_TO_LOCALMACHINE: UInt = 0x100000u

const val CRYPTUI_WIZ_IMPORT_TO_CURRENTUSER: UInt = 0x200000u

const val CRYPTUI_WIZ_IMPORT_REMOTE_DEST_STORE: UInt = 0x400000u

const val CRYPTUI_WIZ_EXPORT_PRIVATE_KEY: UInt = 0x100u

const val CRYPTUI_WIZ_EXPORT_NO_DELETE_PRIVATE_KEY: UInt = 0x200u

class CRYPTUI_WIZ_IMPORT_SRC_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pwszFileName: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pCertContext: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pCTLContext: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pCRLContext: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var hCertStore: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwSubjectChoice: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pwszPassword: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias CRYPTUI_WIZ_IMPORT_SUBJECT_OPTION = UInt

const val CRYPTUI_WIZ_IMPORT_SUBJECT_FILE: UInt = 0x1u

const val CRYPTUI_WIZ_IMPORT_SUBJECT_CERT_CONTEXT: UInt = 0x2u

const val CRYPTUI_WIZ_IMPORT_SUBJECT_CTL_CONTEXT: UInt = 0x3u

const val CRYPTUI_WIZ_IMPORT_SUBJECT_CRL_CONTEXT: UInt = 0x4u

const val CRYPTUI_WIZ_IMPORT_SUBJECT_CERT_STORE: UInt = 0x5u

class CTL_MODIFY_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pccert: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwOperation: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

typealias CTL_MODIFY_REQUEST_OPERATION = UInt

const val CTL_MODIFY_REQUEST_ADD_TRUSTED: UInt = 0x3u

const val CTL_MODIFY_REQUEST_ADD_NOT_TRUSTED: UInt = 0x1u

const val CTL_MODIFY_REQUEST_REMOVE: UInt = 0x2u

