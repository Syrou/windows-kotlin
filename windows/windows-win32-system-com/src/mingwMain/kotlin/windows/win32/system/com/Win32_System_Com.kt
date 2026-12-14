@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.com

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(110)

typealias ADVANCED_FEATURE_FLAGS = UShort

const val FADF_AUTO: UShort = 1u

const val FADF_STATIC: UShort = 2u

const val FADF_EMBEDDED: UShort = 4u

const val FADF_FIXEDSIZE: UShort = 16u

const val FADF_RECORD: UShort = 32u

const val FADF_HAVEIID: UShort = 64u

const val FADF_HAVEVARTYPE: UShort = 128u

const val FADF_BSTR: UShort = 256u

const val FADF_UNKNOWN: UShort = 512u

const val FADF_DISPATCH: UShort = 1024u

const val FADF_VARIANT: UShort = 2048u

const val FADF_RESERVED: UShort = 61448u

typealias ADVF = Int

const val ADVF_NODATA: Int = 1

const val ADVF_PRIMEFIRST: Int = 2

const val ADVF_ONLYONCE: Int = 4

const val ADVF_DATAONSTOP: Int = 64

const val ADVFCACHE_NOHANDLER: Int = 8

const val ADVFCACHE_FORCEBUILTIN: Int = 16

const val ADVFCACHE_ONSAVE: Int = 32

typealias APTTYPE = Int

const val APTTYPE_CURRENT: Int = -1

const val APTTYPE_STA: Int = 0

const val APTTYPE_MTA: Int = 1

const val APTTYPE_NA: Int = 2

const val APTTYPE_MAINSTA: Int = 3

typealias APTTYPEQUALIFIER = Int

const val APTTYPEQUALIFIER_NONE: Int = 0

const val APTTYPEQUALIFIER_IMPLICIT_MTA: Int = 1

const val APTTYPEQUALIFIER_NA_ON_MTA: Int = 2

const val APTTYPEQUALIFIER_NA_ON_STA: Int = 3

const val APTTYPEQUALIFIER_NA_ON_IMPLICIT_MTA: Int = 4

const val APTTYPEQUALIFIER_NA_ON_MAINSTA: Int = 5

const val APTTYPEQUALIFIER_APPLICATION_STA: Int = 6

const val APTTYPEQUALIFIER_RESERVED_1: Int = 7

class AUTHENTICATEINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

val COLE_DEFAULT_PRINCIPAL: COpaquePointer? get() = (-1L).toCPointer()

const val COLE_DEFAULT_AUTHINFO: Int = -1

val CLSID_GlobalOptions: CValue<GUID> get() = guidOf(0x34bu, 0x0u, 0x0u, 0xc000000000000046uL)

const val MARSHALINTERFACE_MIN: UInt = 0x1f4u

const val ASYNC_MODE_COMPATIBILITY: Int = 1

const val ASYNC_MODE_DEFAULT: Int = 0

const val STGTY_REPEAT: Int = 256

const val STG_TOEND: Int = -1

const val STG_LAYOUT_SEQUENTIAL: Int = 0

const val STG_LAYOUT_INTERLEAVED: Int = 1

const val COM_RIGHTS_EXECUTE: UInt = 0x1u

const val COM_RIGHTS_EXECUTE_LOCAL: UInt = 0x2u

const val COM_RIGHTS_EXECUTE_REMOTE: UInt = 0x4u

const val COM_RIGHTS_ACTIVATE_LOCAL: UInt = 0x8u

const val COM_RIGHTS_ACTIVATE_REMOTE: UInt = 0x10u

const val COM_RIGHTS_RESERVED1: UInt = 0x20u

const val COM_RIGHTS_RESERVED2: UInt = 0x40u

const val CWMO_MAX_HANDLES: UInt = 0x38u

const val ROTREGFLAGS_ALLOWANYCLIENT: UInt = 0x1u

const val APPIDREGFLAGS_ACTIVATE_IUSERVER_INDESKTOP: UInt = 0x1u

const val APPIDREGFLAGS_SECURE_SERVER_PROCESS_SD_AND_BIND: UInt = 0x2u

const val APPIDREGFLAGS_ISSUE_ACTIVATION_RPC_AT_IDENTIFY: UInt = 0x4u

const val APPIDREGFLAGS_IUSERVER_UNMODIFIED_LOGON_TOKEN: UInt = 0x8u

const val APPIDREGFLAGS_IUSERVER_SELF_SID_IN_LAUNCH_PERMISSION: UInt = 0x10u

const val APPIDREGFLAGS_IUSERVER_ACTIVATE_IN_CLIENT_SESSION_ONLY: UInt = 0x20u

const val APPIDREGFLAGS_RESERVED1: UInt = 0x40u

const val APPIDREGFLAGS_RESERVED2: UInt = 0x80u

const val APPIDREGFLAGS_RESERVED3: UInt = 0x100u

const val APPIDREGFLAGS_RESERVED4: UInt = 0x200u

const val APPIDREGFLAGS_RESERVED5: UInt = 0x400u

const val APPIDREGFLAGS_AAA_NO_IMPLICIT_ACTIVATE_AS_IU: UInt = 0x800u

const val APPIDREGFLAGS_RESERVED7: UInt = 0x1000u

const val APPIDREGFLAGS_RESERVED8: UInt = 0x2000u

const val APPIDREGFLAGS_RESERVED9: UInt = 0x4000u

const val APPIDREGFLAGS_RESERVED10: UInt = 0x8000u

const val DCOMSCM_ACTIVATION_USE_ALL_AUTHNSERVICES: UInt = 0x1u

const val DCOMSCM_ACTIVATION_DISALLOW_UNSECURE_CALL: UInt = 0x2u

const val DCOMSCM_RESOLVE_USE_ALL_AUTHNSERVICES: UInt = 0x4u

const val DCOMSCM_RESOLVE_DISALLOW_UNSECURE_CALL: UInt = 0x8u

const val DCOMSCM_PING_USE_MID_AUTHNSERVICE: UInt = 0x10u

const val DCOMSCM_PING_DISALLOW_UNSECURE_CALL: UInt = 0x20u

const val MAXLSN: ULong = 0x7fffffffffffffffuL

const val DMUS_ERRBASE: UInt = 0x1000u

fun CoBuildVersion(): UInt = proc(procs, 0, "ole32.dll", "CoBuildVersion").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun CoInitialize(pvReserved: CPointer<*>?): Int = proc(procs, 1, "OLE32.dll", "CoInitialize").toCPointer<CFunction<(Long) -> Int>>()!!(address(pvReserved))

fun CoInitialize(pvReserved: CValuesRef<*>?): Int = memScoped { CoInitialize(pvReserved?.getPointer(this)) }

fun CoRegisterMallocSpy(pMallocSpy: CPointer<*>?): Int = proc(procs, 2, "OLE32.dll", "CoRegisterMallocSpy").toCPointer<CFunction<(Long) -> Int>>()!!(address(pMallocSpy))

fun CoRegisterMallocSpy(pMallocSpy: CValuesRef<*>?): Int = memScoped { CoRegisterMallocSpy(pMallocSpy?.getPointer(this)) }

fun CoRevokeMallocSpy(): Int = proc(procs, 3, "OLE32.dll", "CoRevokeMallocSpy").toCPointer<CFunction<() -> Int>>()!!()

fun CoRegisterInitializeSpy(pSpy: CPointer<*>?, puliCookie: CPointer<*>?): Int = proc(procs, 4, "OLE32.dll", "CoRegisterInitializeSpy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pSpy), address(puliCookie))

fun CoRegisterInitializeSpy(pSpy: CValuesRef<*>?, puliCookie: CValuesRef<*>?): Int = memScoped { CoRegisterInitializeSpy(pSpy?.getPointer(this), puliCookie?.getPointer(this)) }

fun CoRevokeInitializeSpy(uliCookie: ULong): Int = proc(procs, 5, "OLE32.dll", "CoRevokeInitializeSpy").toCPointer<CFunction<(Long) -> Int>>()!!(uliCookie.toLong())

fun CoGetSystemSecurityPermissions(comSDType: Int, ppSD: CPointer<*>?): Int = proc(procs, 6, "OLE32.dll", "CoGetSystemSecurityPermissions").toCPointer<CFunction<(Int, Long) -> Int>>()!!(comSDType, address(ppSD))

fun CoGetSystemSecurityPermissions(comSDType: Int, ppSD: CValuesRef<*>?): Int = memScoped { CoGetSystemSecurityPermissions(comSDType, ppSD?.getPointer(this)) }

fun CoLoadLibrary(lpszLibName: CPointer<*>?, bAutoFree: Int): COpaquePointer? = proc(procs, 7, "OLE32.dll", "CoLoadLibrary").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(lpszLibName), bAutoFree).toCPointer<COpaque>()

fun CoLoadLibrary(lpszLibName: CValuesRef<*>?, bAutoFree: Int): COpaquePointer? = memScoped { CoLoadLibrary(lpszLibName?.getPointer(this), bAutoFree) }

fun CoFreeLibrary(hInst: CPointer<*>?): Unit = proc(procs, 8, "OLE32.dll", "CoFreeLibrary").toCPointer<CFunction<(Long) -> Unit>>()!!(address(hInst))

fun CoFreeLibrary(hInst: CValuesRef<*>?): Unit = memScoped { CoFreeLibrary(hInst?.getPointer(this)) }

fun CoFreeAllLibraries(): Unit = proc(procs, 9, "OLE32.dll", "CoFreeAllLibraries").toCPointer<CFunction<() -> Unit>>()!!()

fun CoAllowSetForegroundWindow(pUnk: CPointer<*>?, lpvReserved: CPointer<*>?): Int = proc(procs, 10, "OLE32.dll", "CoAllowSetForegroundWindow").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pUnk), address(lpvReserved))

fun CoAllowSetForegroundWindow(pUnk: CValuesRef<*>?, lpvReserved: CValuesRef<*>?): Int = memScoped { CoAllowSetForegroundWindow(pUnk?.getPointer(this), lpvReserved?.getPointer(this)) }

fun DcomChannelSetHResult(pvReserved: CPointer<*>?, pulReserved: CPointer<*>?, appsHR: Int): Int = proc(procs, 11, "ole32.dll", "DcomChannelSetHResult").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pvReserved), address(pulReserved), appsHR)

fun DcomChannelSetHResult(pvReserved: CValuesRef<*>?, pulReserved: CValuesRef<*>?, appsHR: Int): Int = memScoped { DcomChannelSetHResult(pvReserved?.getPointer(this), pulReserved?.getPointer(this), appsHR) }

fun CoIsOle1Class(rclsid: CPointer<*>?): Int = proc(procs, 12, "ole32.dll", "CoIsOle1Class").toCPointer<CFunction<(Long) -> Int>>()!!(address(rclsid))

fun CoIsOle1Class(rclsid: CValuesRef<*>?): Int = memScoped { CoIsOle1Class(rclsid?.getPointer(this)) }

fun CLSIDFromProgIDEx(lpszProgID: CPointer<*>?, lpclsid: CPointer<*>?): Int = proc(procs, 13, "OLE32.dll", "CLSIDFromProgIDEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpszProgID), address(lpclsid))

fun CLSIDFromProgIDEx(lpszProgID: CValuesRef<*>?, lpclsid: CValuesRef<*>?): Int = memScoped { CLSIDFromProgIDEx(lpszProgID?.getPointer(this), lpclsid?.getPointer(this)) }

fun CoFileTimeToDosDateTime(lpFileTime: CPointer<*>?, lpDosDate: CPointer<*>?, lpDosTime: CPointer<*>?): Int = proc(procs, 14, "OLE32.dll", "CoFileTimeToDosDateTime").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpFileTime), address(lpDosDate), address(lpDosTime))

fun CoFileTimeToDosDateTime(lpFileTime: CValuesRef<*>?, lpDosDate: CValuesRef<*>?, lpDosTime: CValuesRef<*>?): Int = memScoped { CoFileTimeToDosDateTime(lpFileTime?.getPointer(this), lpDosDate?.getPointer(this), lpDosTime?.getPointer(this)) }

fun CoDosDateTimeToFileTime(nDosDate: UShort, nDosTime: UShort, lpFileTime: CPointer<*>?): Int = proc(procs, 15, "OLE32.dll", "CoDosDateTimeToFileTime").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(nDosDate.toInt(), nDosTime.toInt(), address(lpFileTime))

fun CoDosDateTimeToFileTime(nDosDate: UShort, nDosTime: UShort, lpFileTime: CValuesRef<*>?): Int = memScoped { CoDosDateTimeToFileTime(nDosDate, nDosTime, lpFileTime?.getPointer(this)) }

fun CoFileTimeNow(lpFileTime: CPointer<*>?): Int = proc(procs, 16, "OLE32.dll", "CoFileTimeNow").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpFileTime))

fun CoFileTimeNow(lpFileTime: CValuesRef<*>?): Int = memScoped { CoFileTimeNow(lpFileTime?.getPointer(this)) }

fun CoRegisterChannelHook(ExtensionUuid: CPointer<*>?, pChannelHook: CPointer<*>?): Int = proc(procs, 17, "ole32.dll", "CoRegisterChannelHook").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ExtensionUuid), address(pChannelHook))

fun CoRegisterChannelHook(ExtensionUuid: CValuesRef<*>?, pChannelHook: CValuesRef<*>?): Int = memScoped { CoRegisterChannelHook(ExtensionUuid?.getPointer(this), pChannelHook?.getPointer(this)) }

fun CoTreatAsClass(clsidOld: CPointer<*>?, clsidNew: CPointer<*>?): Int = proc(procs, 18, "OLE32.dll", "CoTreatAsClass").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(clsidOld), address(clsidNew))

fun CoTreatAsClass(clsidOld: CValuesRef<*>?, clsidNew: CValuesRef<*>?): Int = memScoped { CoTreatAsClass(clsidOld?.getPointer(this), clsidNew?.getPointer(this)) }

fun CreateDataAdviseHolder(ppDAHolder: CPointer<*>?): Int = proc(procs, 19, "OLE32.dll", "CreateDataAdviseHolder").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppDAHolder))

fun CreateDataAdviseHolder(ppDAHolder: CValuesRef<*>?): Int = memScoped { CreateDataAdviseHolder(ppDAHolder?.getPointer(this)) }

fun CreateDataCache(pUnkOuter: CPointer<*>?, rclsid: CPointer<*>?, iid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 20, "OLE32.dll", "CreateDataCache").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pUnkOuter), address(rclsid), address(iid), address(ppv))

fun CreateDataCache(pUnkOuter: CValuesRef<*>?, rclsid: CValuesRef<*>?, iid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CreateDataCache(pUnkOuter?.getPointer(this), rclsid?.getPointer(this), iid?.getPointer(this), ppv?.getPointer(this)) }

fun CoInstall(pbc: CPointer<*>?, dwFlags: UInt, pClassSpec: CPointer<*>?, pQuery: CPointer<*>?, pszCodeBase: CPointer<*>?): Int = proc(procs, 21, "ole32.dll", "CoInstall").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(pbc), dwFlags.toInt(), address(pClassSpec), address(pQuery), address(pszCodeBase))

fun CoInstall(pbc: CValuesRef<*>?, dwFlags: UInt, pClassSpec: CValuesRef<*>?, pQuery: CValuesRef<*>?, pszCodeBase: CValuesRef<*>?): Int = memScoped { CoInstall(pbc?.getPointer(this), dwFlags, pClassSpec?.getPointer(this), pQuery?.getPointer(this), pszCodeBase?.getPointer(this)) }

fun BindMoniker(pmk: CPointer<*>?, grfOpt: UInt, iidResult: CPointer<*>?, ppvResult: CPointer<*>?): Int = proc(procs, 22, "OLE32.dll", "BindMoniker").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pmk), grfOpt.toInt(), address(iidResult), address(ppvResult))

fun BindMoniker(pmk: CValuesRef<*>?, grfOpt: UInt, iidResult: CValuesRef<*>?, ppvResult: CValuesRef<*>?): Int = memScoped { BindMoniker(pmk?.getPointer(this), grfOpt, iidResult?.getPointer(this), ppvResult?.getPointer(this)) }

fun CoGetObject(pszName: CPointer<*>?, pBindOptions: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 23, "OLE32.dll", "CoGetObject").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pszName), address(pBindOptions), address(riid), address(ppv))

fun CoGetObject(pszName: CValuesRef<*>?, pBindOptions: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CoGetObject(pszName?.getPointer(this), pBindOptions?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

fun MkParseDisplayName(pbc: CPointer<*>?, szUserName: CPointer<*>?, pchEaten: CPointer<*>?, ppmk: CPointer<*>?): Int = proc(procs, 24, "OLE32.dll", "MkParseDisplayName").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pbc), address(szUserName), address(pchEaten), address(ppmk))

fun MkParseDisplayName(pbc: CValuesRef<*>?, szUserName: CValuesRef<*>?, pchEaten: CValuesRef<*>?, ppmk: CValuesRef<*>?): Int = memScoped { MkParseDisplayName(pbc?.getPointer(this), szUserName?.getPointer(this), pchEaten?.getPointer(this), ppmk?.getPointer(this)) }

fun MonikerRelativePathTo(pmkSrc: CPointer<*>?, pmkDest: CPointer<*>?, ppmkRelPath: CPointer<*>?, dwReserved: Int): Int = proc(procs, 25, "ole32.dll", "MonikerRelativePathTo").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(pmkSrc), address(pmkDest), address(ppmkRelPath), dwReserved)

fun MonikerRelativePathTo(pmkSrc: CValuesRef<*>?, pmkDest: CValuesRef<*>?, ppmkRelPath: CValuesRef<*>?, dwReserved: Int): Int = memScoped { MonikerRelativePathTo(pmkSrc?.getPointer(this), pmkDest?.getPointer(this), ppmkRelPath?.getPointer(this), dwReserved) }

fun MonikerCommonPrefixWith(pmkThis: CPointer<*>?, pmkOther: CPointer<*>?, ppmkCommon: CPointer<*>?): Int = proc(procs, 26, "ole32.dll", "MonikerCommonPrefixWith").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pmkThis), address(pmkOther), address(ppmkCommon))

fun MonikerCommonPrefixWith(pmkThis: CValuesRef<*>?, pmkOther: CValuesRef<*>?, ppmkCommon: CValuesRef<*>?): Int = memScoped { MonikerCommonPrefixWith(pmkThis?.getPointer(this), pmkOther?.getPointer(this), ppmkCommon?.getPointer(this)) }

fun CreateBindCtx(reserved: UInt, ppbc: CPointer<*>?): Int = proc(procs, 27, "OLE32.dll", "CreateBindCtx").toCPointer<CFunction<(Int, Long) -> Int>>()!!(reserved.toInt(), address(ppbc))

fun CreateBindCtx(reserved: UInt, ppbc: CValuesRef<*>?): Int = memScoped { CreateBindCtx(reserved, ppbc?.getPointer(this)) }

fun CreateGenericComposite(pmkFirst: CPointer<*>?, pmkRest: CPointer<*>?, ppmkComposite: CPointer<*>?): Int = proc(procs, 28, "OLE32.dll", "CreateGenericComposite").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pmkFirst), address(pmkRest), address(ppmkComposite))

fun CreateGenericComposite(pmkFirst: CValuesRef<*>?, pmkRest: CValuesRef<*>?, ppmkComposite: CValuesRef<*>?): Int = memScoped { CreateGenericComposite(pmkFirst?.getPointer(this), pmkRest?.getPointer(this), ppmkComposite?.getPointer(this)) }

fun GetClassFile(szFilename: CPointer<*>?, pclsid: CPointer<*>?): Int = proc(procs, 29, "OLE32.dll", "GetClassFile").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(szFilename), address(pclsid))

fun GetClassFile(szFilename: CValuesRef<*>?, pclsid: CValuesRef<*>?): Int = memScoped { GetClassFile(szFilename?.getPointer(this), pclsid?.getPointer(this)) }

fun CreateClassMoniker(rclsid: CPointer<*>?, ppmk: CPointer<*>?): Int = proc(procs, 30, "OLE32.dll", "CreateClassMoniker").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(rclsid), address(ppmk))

fun CreateClassMoniker(rclsid: CValuesRef<*>?, ppmk: CValuesRef<*>?): Int = memScoped { CreateClassMoniker(rclsid?.getPointer(this), ppmk?.getPointer(this)) }

fun CreateFileMoniker(lpszPathName: CPointer<*>?, ppmk: CPointer<*>?): Int = proc(procs, 31, "OLE32.dll", "CreateFileMoniker").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpszPathName), address(ppmk))

fun CreateFileMoniker(lpszPathName: CValuesRef<*>?, ppmk: CValuesRef<*>?): Int = memScoped { CreateFileMoniker(lpszPathName?.getPointer(this), ppmk?.getPointer(this)) }

fun CreateItemMoniker(lpszDelim: CPointer<*>?, lpszItem: CPointer<*>?, ppmk: CPointer<*>?): Int = proc(procs, 32, "OLE32.dll", "CreateItemMoniker").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpszDelim), address(lpszItem), address(ppmk))

fun CreateItemMoniker(lpszDelim: CValuesRef<*>?, lpszItem: CValuesRef<*>?, ppmk: CValuesRef<*>?): Int = memScoped { CreateItemMoniker(lpszDelim?.getPointer(this), lpszItem?.getPointer(this), ppmk?.getPointer(this)) }

fun CreateAntiMoniker(ppmk: CPointer<*>?): Int = proc(procs, 33, "OLE32.dll", "CreateAntiMoniker").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppmk))

fun CreateAntiMoniker(ppmk: CValuesRef<*>?): Int = memScoped { CreateAntiMoniker(ppmk?.getPointer(this)) }

fun CreatePointerMoniker(punk: CPointer<*>?, ppmk: CPointer<*>?): Int = proc(procs, 34, "OLE32.dll", "CreatePointerMoniker").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(punk), address(ppmk))

fun CreatePointerMoniker(punk: CValuesRef<*>?, ppmk: CValuesRef<*>?): Int = memScoped { CreatePointerMoniker(punk?.getPointer(this), ppmk?.getPointer(this)) }

fun CreateObjrefMoniker(punk: CPointer<*>?, ppmk: CPointer<*>?): Int = proc(procs, 35, "OLE32.dll", "CreateObjrefMoniker").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(punk), address(ppmk))

fun CreateObjrefMoniker(punk: CValuesRef<*>?, ppmk: CValuesRef<*>?): Int = memScoped { CreateObjrefMoniker(punk?.getPointer(this), ppmk?.getPointer(this)) }

fun GetRunningObjectTable(reserved: UInt, pprot: CPointer<*>?): Int = proc(procs, 36, "OLE32.dll", "GetRunningObjectTable").toCPointer<CFunction<(Int, Long) -> Int>>()!!(reserved.toInt(), address(pprot))

fun GetRunningObjectTable(reserved: UInt, pprot: CValuesRef<*>?): Int = memScoped { GetRunningObjectTable(reserved, pprot?.getPointer(this)) }

fun CreateStdProgressIndicator(hwndParent: CPointer<*>?, pszTitle: CPointer<*>?, pIbscCaller: CPointer<*>?, ppIbsc: CPointer<*>?): Int = proc(procs, 37, "ole32.dll", "CreateStdProgressIndicator").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hwndParent), address(pszTitle), address(pIbscCaller), address(ppIbsc))

fun CreateStdProgressIndicator(hwndParent: CValuesRef<*>?, pszTitle: CValuesRef<*>?, pIbscCaller: CValuesRef<*>?, ppIbsc: CValuesRef<*>?): Int = memScoped { CreateStdProgressIndicator(hwndParent?.getPointer(this), pszTitle?.getPointer(this), pIbscCaller?.getPointer(this), ppIbsc?.getPointer(this)) }

fun CoGetMalloc(dwMemContext: UInt, ppMalloc: CPointer<*>?): Int = proc(procs, 38, "OLE32.dll", "CoGetMalloc").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwMemContext.toInt(), address(ppMalloc))

fun CoGetMalloc(dwMemContext: UInt, ppMalloc: CValuesRef<*>?): Int = memScoped { CoGetMalloc(dwMemContext, ppMalloc?.getPointer(this)) }

fun CoUninitialize(): Unit = proc(procs, 39, "OLE32.dll", "CoUninitialize").toCPointer<CFunction<() -> Unit>>()!!()

fun CoGetCurrentProcess(): UInt = proc(procs, 40, "OLE32.dll", "CoGetCurrentProcess").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun CoInitializeEx(pvReserved: CPointer<*>?, dwCoInit: UInt): Int = proc(procs, 41, "OLE32.dll", "CoInitializeEx").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pvReserved), dwCoInit.toInt())

fun CoInitializeEx(pvReserved: CValuesRef<*>?, dwCoInit: UInt): Int = memScoped { CoInitializeEx(pvReserved?.getPointer(this), dwCoInit) }

fun CoGetCallerTID(lpdwTID: CPointer<*>?): Int = proc(procs, 42, "OLE32.dll", "CoGetCallerTID").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpdwTID))

fun CoGetCallerTID(lpdwTID: CValuesRef<*>?): Int = memScoped { CoGetCallerTID(lpdwTID?.getPointer(this)) }

fun CoGetCurrentLogicalThreadId(pguid: CPointer<*>?): Int = proc(procs, 43, "OLE32.dll", "CoGetCurrentLogicalThreadId").toCPointer<CFunction<(Long) -> Int>>()!!(address(pguid))

fun CoGetCurrentLogicalThreadId(pguid: CValuesRef<*>?): Int = memScoped { CoGetCurrentLogicalThreadId(pguid?.getPointer(this)) }

fun CoGetContextToken(pToken: CPointer<*>?): Int = proc(procs, 44, "OLE32.dll", "CoGetContextToken").toCPointer<CFunction<(Long) -> Int>>()!!(address(pToken))

fun CoGetContextToken(pToken: CValuesRef<*>?): Int = memScoped { CoGetContextToken(pToken?.getPointer(this)) }

fun CoGetApartmentType(pAptType: CPointer<*>?, pAptQualifier: CPointer<*>?): Int = proc(procs, 45, "OLE32.dll", "CoGetApartmentType").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pAptType), address(pAptQualifier))

fun CoGetApartmentType(pAptType: CValuesRef<*>?, pAptQualifier: CValuesRef<*>?): Int = memScoped { CoGetApartmentType(pAptType?.getPointer(this), pAptQualifier?.getPointer(this)) }

fun CoIncrementMTAUsage(pCookie: CPointer<*>?): Int = proc(procs, 46, "OLE32.dll", "CoIncrementMTAUsage").toCPointer<CFunction<(Long) -> Int>>()!!(address(pCookie))

fun CoIncrementMTAUsage(pCookie: CValuesRef<*>?): Int = memScoped { CoIncrementMTAUsage(pCookie?.getPointer(this)) }

fun CoDecrementMTAUsage(Cookie: CPointer<*>?): Int = proc(procs, 47, "OLE32.dll", "CoDecrementMTAUsage").toCPointer<CFunction<(Long) -> Int>>()!!(address(Cookie))

fun CoDecrementMTAUsage(Cookie: CValuesRef<*>?): Int = memScoped { CoDecrementMTAUsage(Cookie?.getPointer(this)) }

fun CoAllowUnmarshalerCLSID(clsid: CPointer<*>?): Int = proc(procs, 48, "OLE32.dll", "CoAllowUnmarshalerCLSID").toCPointer<CFunction<(Long) -> Int>>()!!(address(clsid))

fun CoAllowUnmarshalerCLSID(clsid: CValuesRef<*>?): Int = memScoped { CoAllowUnmarshalerCLSID(clsid?.getPointer(this)) }

fun CoGetObjectContext(riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 49, "OLE32.dll", "CoGetObjectContext").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(riid), address(ppv))

fun CoGetObjectContext(riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CoGetObjectContext(riid?.getPointer(this), ppv?.getPointer(this)) }

fun CoGetClassObject(rclsid: CPointer<*>?, dwClsContext: UInt, pvReserved: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 50, "OLE32.dll", "CoGetClassObject").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(rclsid), dwClsContext.toInt(), address(pvReserved), address(riid), address(ppv))

fun CoGetClassObject(rclsid: CValuesRef<*>?, dwClsContext: UInt, pvReserved: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CoGetClassObject(rclsid?.getPointer(this), dwClsContext, pvReserved?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

fun CoRegisterClassObject(rclsid: CPointer<*>?, pUnk: CPointer<*>?, dwClsContext: UInt, flags: UInt, lpdwRegister: CPointer<*>?): Int = proc(procs, 51, "OLE32.dll", "CoRegisterClassObject").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(rclsid), address(pUnk), dwClsContext.toInt(), flags.toInt(), address(lpdwRegister))

fun CoRegisterClassObject(rclsid: CValuesRef<*>?, pUnk: CValuesRef<*>?, dwClsContext: UInt, flags: UInt, lpdwRegister: CValuesRef<*>?): Int = memScoped { CoRegisterClassObject(rclsid?.getPointer(this), pUnk?.getPointer(this), dwClsContext, flags, lpdwRegister?.getPointer(this)) }

fun CoRevokeClassObject(dwRegister: UInt): Int = proc(procs, 52, "OLE32.dll", "CoRevokeClassObject").toCPointer<CFunction<(Int) -> Int>>()!!(dwRegister.toInt())

fun CoResumeClassObjects(): Int = proc(procs, 53, "OLE32.dll", "CoResumeClassObjects").toCPointer<CFunction<() -> Int>>()!!()

fun CoSuspendClassObjects(): Int = proc(procs, 54, "OLE32.dll", "CoSuspendClassObjects").toCPointer<CFunction<() -> Int>>()!!()

fun CoAddRefServerProcess(): UInt = proc(procs, 55, "OLE32.dll", "CoAddRefServerProcess").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun CoReleaseServerProcess(): UInt = proc(procs, 56, "OLE32.dll", "CoReleaseServerProcess").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun CoGetPSClsid(riid: CPointer<*>?, pClsid: CPointer<*>?): Int = proc(procs, 57, "OLE32.dll", "CoGetPSClsid").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(riid), address(pClsid))

fun CoGetPSClsid(riid: CValuesRef<*>?, pClsid: CValuesRef<*>?): Int = memScoped { CoGetPSClsid(riid?.getPointer(this), pClsid?.getPointer(this)) }

fun CoRegisterPSClsid(riid: CPointer<*>?, rclsid: CPointer<*>?): Int = proc(procs, 58, "OLE32.dll", "CoRegisterPSClsid").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(riid), address(rclsid))

fun CoRegisterPSClsid(riid: CValuesRef<*>?, rclsid: CValuesRef<*>?): Int = memScoped { CoRegisterPSClsid(riid?.getPointer(this), rclsid?.getPointer(this)) }

fun CoRegisterSurrogate(pSurrogate: CPointer<*>?): Int = proc(procs, 59, "OLE32.dll", "CoRegisterSurrogate").toCPointer<CFunction<(Long) -> Int>>()!!(address(pSurrogate))

fun CoRegisterSurrogate(pSurrogate: CValuesRef<*>?): Int = memScoped { CoRegisterSurrogate(pSurrogate?.getPointer(this)) }

fun CoDisconnectObject(pUnk: CPointer<*>?, dwReserved: UInt): Int = proc(procs, 60, "OLE32.dll", "CoDisconnectObject").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pUnk), dwReserved.toInt())

fun CoDisconnectObject(pUnk: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { CoDisconnectObject(pUnk?.getPointer(this), dwReserved) }

fun CoLockObjectExternal(pUnk: CPointer<*>?, fLock: Int, fLastUnlockReleases: Int): Int = proc(procs, 61, "OLE32.dll", "CoLockObjectExternal").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(pUnk), fLock, fLastUnlockReleases)

fun CoLockObjectExternal(pUnk: CValuesRef<*>?, fLock: Int, fLastUnlockReleases: Int): Int = memScoped { CoLockObjectExternal(pUnk?.getPointer(this), fLock, fLastUnlockReleases) }

fun CoIsHandlerConnected(pUnk: CPointer<*>?): Int = proc(procs, 62, "OLE32.dll", "CoIsHandlerConnected").toCPointer<CFunction<(Long) -> Int>>()!!(address(pUnk))

fun CoIsHandlerConnected(pUnk: CValuesRef<*>?): Int = memScoped { CoIsHandlerConnected(pUnk?.getPointer(this)) }

fun CoCreateFreeThreadedMarshaler(punkOuter: CPointer<*>?, ppunkMarshal: CPointer<*>?): Int = proc(procs, 63, "OLE32.dll", "CoCreateFreeThreadedMarshaler").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(punkOuter), address(ppunkMarshal))

fun CoCreateFreeThreadedMarshaler(punkOuter: CValuesRef<*>?, ppunkMarshal: CValuesRef<*>?): Int = memScoped { CoCreateFreeThreadedMarshaler(punkOuter?.getPointer(this), ppunkMarshal?.getPointer(this)) }

fun CoFreeUnusedLibraries(): Unit = proc(procs, 64, "OLE32.dll", "CoFreeUnusedLibraries").toCPointer<CFunction<() -> Unit>>()!!()

fun CoFreeUnusedLibrariesEx(dwUnloadDelay: UInt, dwReserved: UInt): Unit = proc(procs, 65, "OLE32.dll", "CoFreeUnusedLibrariesEx").toCPointer<CFunction<(Int, Int) -> Unit>>()!!(dwUnloadDelay.toInt(), dwReserved.toInt())

fun CoDisconnectContext(dwTimeout: UInt): Int = proc(procs, 66, "OLE32.dll", "CoDisconnectContext").toCPointer<CFunction<(Int) -> Int>>()!!(dwTimeout.toInt())

fun CoInitializeSecurity(pSecDesc: CPointer<*>?, cAuthSvc: Int, asAuthSvc: CPointer<*>?, pReserved1: CPointer<*>?, dwAuthnLevel: UInt, dwImpLevel: UInt, pAuthList: CPointer<*>?, dwCapabilities: UInt, pReserved3: CPointer<*>?): Int = proc(procs, 67, "OLE32.dll", "CoInitializeSecurity").toCPointer<CFunction<(Long, Int, Long, Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(pSecDesc), cAuthSvc, address(asAuthSvc), address(pReserved1), dwAuthnLevel.toInt(), dwImpLevel.toInt(), address(pAuthList), dwCapabilities.toInt(), address(pReserved3))

fun CoInitializeSecurity(pSecDesc: CValuesRef<*>?, cAuthSvc: Int, asAuthSvc: CValuesRef<*>?, pReserved1: CValuesRef<*>?, dwAuthnLevel: UInt, dwImpLevel: UInt, pAuthList: CValuesRef<*>?, dwCapabilities: UInt, pReserved3: CValuesRef<*>?): Int = memScoped { CoInitializeSecurity(pSecDesc?.getPointer(this), cAuthSvc, asAuthSvc?.getPointer(this), pReserved1?.getPointer(this), dwAuthnLevel, dwImpLevel, pAuthList?.getPointer(this), dwCapabilities, pReserved3?.getPointer(this)) }

fun CoGetCallContext(riid: CPointer<*>?, ppInterface: CPointer<*>?): Int = proc(procs, 68, "OLE32.dll", "CoGetCallContext").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(riid), address(ppInterface))

fun CoGetCallContext(riid: CValuesRef<*>?, ppInterface: CValuesRef<*>?): Int = memScoped { CoGetCallContext(riid?.getPointer(this), ppInterface?.getPointer(this)) }

fun CoQueryProxyBlanket(pProxy: CPointer<*>?, pwAuthnSvc: CPointer<*>?, pAuthzSvc: CPointer<*>?, pServerPrincName: CPointer<*>?, pAuthnLevel: CPointer<*>?, pImpLevel: CPointer<*>?, pAuthInfo: CPointer<*>?, pCapabilites: CPointer<*>?): Int = proc(procs, 69, "OLE32.dll", "CoQueryProxyBlanket").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(pProxy), address(pwAuthnSvc), address(pAuthzSvc), address(pServerPrincName), address(pAuthnLevel), address(pImpLevel), address(pAuthInfo), address(pCapabilites))

fun CoQueryProxyBlanket(pProxy: CValuesRef<*>?, pwAuthnSvc: CValuesRef<*>?, pAuthzSvc: CValuesRef<*>?, pServerPrincName: CValuesRef<*>?, pAuthnLevel: CValuesRef<*>?, pImpLevel: CValuesRef<*>?, pAuthInfo: CValuesRef<*>?, pCapabilites: CValuesRef<*>?): Int = memScoped { CoQueryProxyBlanket(pProxy?.getPointer(this), pwAuthnSvc?.getPointer(this), pAuthzSvc?.getPointer(this), pServerPrincName?.getPointer(this), pAuthnLevel?.getPointer(this), pImpLevel?.getPointer(this), pAuthInfo?.getPointer(this), pCapabilites?.getPointer(this)) }

fun CoSetProxyBlanket(pProxy: CPointer<*>?, dwAuthnSvc: UInt, dwAuthzSvc: UInt, pServerPrincName: CPointer<*>?, dwAuthnLevel: UInt, dwImpLevel: UInt, pAuthInfo: CPointer<*>?, dwCapabilities: UInt): Int = proc(procs, 70, "OLE32.dll", "CoSetProxyBlanket").toCPointer<CFunction<(Long, Int, Int, Long, Int, Int, Long, Int) -> Int>>()!!(address(pProxy), dwAuthnSvc.toInt(), dwAuthzSvc.toInt(), address(pServerPrincName), dwAuthnLevel.toInt(), dwImpLevel.toInt(), address(pAuthInfo), dwCapabilities.toInt())

fun CoSetProxyBlanket(pProxy: CValuesRef<*>?, dwAuthnSvc: UInt, dwAuthzSvc: UInt, pServerPrincName: CValuesRef<*>?, dwAuthnLevel: UInt, dwImpLevel: UInt, pAuthInfo: CValuesRef<*>?, dwCapabilities: UInt): Int = memScoped { CoSetProxyBlanket(pProxy?.getPointer(this), dwAuthnSvc, dwAuthzSvc, pServerPrincName?.getPointer(this), dwAuthnLevel, dwImpLevel, pAuthInfo?.getPointer(this), dwCapabilities) }

fun CoCopyProxy(pProxy: CPointer<*>?, ppCopy: CPointer<*>?): Int = proc(procs, 71, "OLE32.dll", "CoCopyProxy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pProxy), address(ppCopy))

fun CoCopyProxy(pProxy: CValuesRef<*>?, ppCopy: CValuesRef<*>?): Int = memScoped { CoCopyProxy(pProxy?.getPointer(this), ppCopy?.getPointer(this)) }

fun CoQueryClientBlanket(pAuthnSvc: CPointer<*>?, pAuthzSvc: CPointer<*>?, pServerPrincName: CPointer<*>?, pAuthnLevel: CPointer<*>?, pImpLevel: CPointer<*>?, pPrivs: CPointer<*>?, pCapabilities: CPointer<*>?): Int = proc(procs, 72, "OLE32.dll", "CoQueryClientBlanket").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(pAuthnSvc), address(pAuthzSvc), address(pServerPrincName), address(pAuthnLevel), address(pImpLevel), address(pPrivs), address(pCapabilities))

fun CoQueryClientBlanket(pAuthnSvc: CValuesRef<*>?, pAuthzSvc: CValuesRef<*>?, pServerPrincName: CValuesRef<*>?, pAuthnLevel: CValuesRef<*>?, pImpLevel: CValuesRef<*>?, pPrivs: CValuesRef<*>?, pCapabilities: CValuesRef<*>?): Int = memScoped { CoQueryClientBlanket(pAuthnSvc?.getPointer(this), pAuthzSvc?.getPointer(this), pServerPrincName?.getPointer(this), pAuthnLevel?.getPointer(this), pImpLevel?.getPointer(this), pPrivs?.getPointer(this), pCapabilities?.getPointer(this)) }

fun CoImpersonateClient(): Int = proc(procs, 73, "OLE32.dll", "CoImpersonateClient").toCPointer<CFunction<() -> Int>>()!!()

fun CoRevertToSelf(): Int = proc(procs, 74, "OLE32.dll", "CoRevertToSelf").toCPointer<CFunction<() -> Int>>()!!()

fun CoQueryAuthenticationServices(pcAuthSvc: CPointer<*>?, asAuthSvc: CPointer<*>?): Int = proc(procs, 75, "OLE32.dll", "CoQueryAuthenticationServices").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pcAuthSvc), address(asAuthSvc))

fun CoQueryAuthenticationServices(pcAuthSvc: CValuesRef<*>?, asAuthSvc: CValuesRef<*>?): Int = memScoped { CoQueryAuthenticationServices(pcAuthSvc?.getPointer(this), asAuthSvc?.getPointer(this)) }

fun CoSwitchCallContext(pNewObject: CPointer<*>?, ppOldObject: CPointer<*>?): Int = proc(procs, 76, "OLE32.dll", "CoSwitchCallContext").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pNewObject), address(ppOldObject))

fun CoSwitchCallContext(pNewObject: CValuesRef<*>?, ppOldObject: CValuesRef<*>?): Int = memScoped { CoSwitchCallContext(pNewObject?.getPointer(this), ppOldObject?.getPointer(this)) }

fun CoCreateInstance(rclsid: CPointer<*>?, pUnkOuter: CPointer<*>?, dwClsContext: UInt, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 77, "OLE32.dll", "CoCreateInstance").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(rclsid), address(pUnkOuter), dwClsContext.toInt(), address(riid), address(ppv))

fun CoCreateInstance(rclsid: CValuesRef<*>?, pUnkOuter: CValuesRef<*>?, dwClsContext: UInt, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CoCreateInstance(rclsid?.getPointer(this), pUnkOuter?.getPointer(this), dwClsContext, riid?.getPointer(this), ppv?.getPointer(this)) }

fun CoCreateInstanceEx(Clsid: CPointer<*>?, punkOuter: CPointer<*>?, dwClsCtx: UInt, pServerInfo: CPointer<*>?, dwCount: UInt, pResults: CPointer<*>?): Int = proc(procs, 78, "OLE32.dll", "CoCreateInstanceEx").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(Clsid), address(punkOuter), dwClsCtx.toInt(), address(pServerInfo), dwCount.toInt(), address(pResults))

fun CoCreateInstanceEx(Clsid: CValuesRef<*>?, punkOuter: CValuesRef<*>?, dwClsCtx: UInt, pServerInfo: CValuesRef<*>?, dwCount: UInt, pResults: CValuesRef<*>?): Int = memScoped { CoCreateInstanceEx(Clsid?.getPointer(this), punkOuter?.getPointer(this), dwClsCtx, pServerInfo?.getPointer(this), dwCount, pResults?.getPointer(this)) }

fun CoCreateInstanceFromApp(Clsid: CPointer<*>?, punkOuter: CPointer<*>?, dwClsCtx: UInt, reserved: CPointer<*>?, dwCount: UInt, pResults: CPointer<*>?): Int = proc(procs, 79, "OLE32.dll", "CoCreateInstanceFromApp").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(Clsid), address(punkOuter), dwClsCtx.toInt(), address(reserved), dwCount.toInt(), address(pResults))

fun CoCreateInstanceFromApp(Clsid: CValuesRef<*>?, punkOuter: CValuesRef<*>?, dwClsCtx: UInt, reserved: CValuesRef<*>?, dwCount: UInt, pResults: CValuesRef<*>?): Int = memScoped { CoCreateInstanceFromApp(Clsid?.getPointer(this), punkOuter?.getPointer(this), dwClsCtx, reserved?.getPointer(this), dwCount, pResults?.getPointer(this)) }

fun CoRegisterActivationFilter(pActivationFilter: CPointer<*>?): Int = proc(procs, 80, "OLE32.dll", "CoRegisterActivationFilter").toCPointer<CFunction<(Long) -> Int>>()!!(address(pActivationFilter))

fun CoRegisterActivationFilter(pActivationFilter: CValuesRef<*>?): Int = memScoped { CoRegisterActivationFilter(pActivationFilter?.getPointer(this)) }

fun CoGetCancelObject(dwThreadId: UInt, iid: CPointer<*>?, ppUnk: CPointer<*>?): Int = proc(procs, 81, "OLE32.dll", "CoGetCancelObject").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(dwThreadId.toInt(), address(iid), address(ppUnk))

fun CoGetCancelObject(dwThreadId: UInt, iid: CValuesRef<*>?, ppUnk: CValuesRef<*>?): Int = memScoped { CoGetCancelObject(dwThreadId, iid?.getPointer(this), ppUnk?.getPointer(this)) }

fun CoSetCancelObject(pUnk: CPointer<*>?): Int = proc(procs, 82, "OLE32.dll", "CoSetCancelObject").toCPointer<CFunction<(Long) -> Int>>()!!(address(pUnk))

fun CoSetCancelObject(pUnk: CValuesRef<*>?): Int = memScoped { CoSetCancelObject(pUnk?.getPointer(this)) }

fun CoCancelCall(dwThreadId: UInt, ulTimeout: UInt): Int = proc(procs, 83, "OLE32.dll", "CoCancelCall").toCPointer<CFunction<(Int, Int) -> Int>>()!!(dwThreadId.toInt(), ulTimeout.toInt())

fun CoTestCancel(): Int = proc(procs, 84, "OLE32.dll", "CoTestCancel").toCPointer<CFunction<() -> Int>>()!!()

fun CoEnableCallCancellation(pReserved: CPointer<*>?): Int = proc(procs, 85, "OLE32.dll", "CoEnableCallCancellation").toCPointer<CFunction<(Long) -> Int>>()!!(address(pReserved))

fun CoEnableCallCancellation(pReserved: CValuesRef<*>?): Int = memScoped { CoEnableCallCancellation(pReserved?.getPointer(this)) }

fun CoDisableCallCancellation(pReserved: CPointer<*>?): Int = proc(procs, 86, "OLE32.dll", "CoDisableCallCancellation").toCPointer<CFunction<(Long) -> Int>>()!!(address(pReserved))

fun CoDisableCallCancellation(pReserved: CValuesRef<*>?): Int = memScoped { CoDisableCallCancellation(pReserved?.getPointer(this)) }

fun StringFromCLSID(rclsid: CPointer<*>?, lplpsz: CPointer<*>?): Int = proc(procs, 87, "OLE32.dll", "StringFromCLSID").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(rclsid), address(lplpsz))

fun StringFromCLSID(rclsid: CValuesRef<*>?, lplpsz: CValuesRef<*>?): Int = memScoped { StringFromCLSID(rclsid?.getPointer(this), lplpsz?.getPointer(this)) }

fun CLSIDFromString(lpsz: CPointer<*>?, pclsid: CPointer<*>?): Int = proc(procs, 88, "OLE32.dll", "CLSIDFromString").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpsz), address(pclsid))

fun CLSIDFromString(lpsz: CValuesRef<*>?, pclsid: CValuesRef<*>?): Int = memScoped { CLSIDFromString(lpsz?.getPointer(this), pclsid?.getPointer(this)) }

fun StringFromIID(rclsid: CPointer<*>?, lplpsz: CPointer<*>?): Int = proc(procs, 89, "OLE32.dll", "StringFromIID").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(rclsid), address(lplpsz))

fun StringFromIID(rclsid: CValuesRef<*>?, lplpsz: CValuesRef<*>?): Int = memScoped { StringFromIID(rclsid?.getPointer(this), lplpsz?.getPointer(this)) }

fun IIDFromString(lpsz: CPointer<*>?, lpiid: CPointer<*>?): Int = proc(procs, 90, "OLE32.dll", "IIDFromString").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpsz), address(lpiid))

fun IIDFromString(lpsz: CValuesRef<*>?, lpiid: CValuesRef<*>?): Int = memScoped { IIDFromString(lpsz?.getPointer(this), lpiid?.getPointer(this)) }

fun ProgIDFromCLSID(clsid: CPointer<*>?, lplpszProgID: CPointer<*>?): Int = proc(procs, 91, "OLE32.dll", "ProgIDFromCLSID").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(clsid), address(lplpszProgID))

fun ProgIDFromCLSID(clsid: CValuesRef<*>?, lplpszProgID: CValuesRef<*>?): Int = memScoped { ProgIDFromCLSID(clsid?.getPointer(this), lplpszProgID?.getPointer(this)) }

fun CLSIDFromProgID(lpszProgID: CPointer<*>?, lpclsid: CPointer<*>?): Int = proc(procs, 92, "OLE32.dll", "CLSIDFromProgID").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpszProgID), address(lpclsid))

fun CLSIDFromProgID(lpszProgID: CValuesRef<*>?, lpclsid: CValuesRef<*>?): Int = memScoped { CLSIDFromProgID(lpszProgID?.getPointer(this), lpclsid?.getPointer(this)) }

fun StringFromGUID2(rguid: CPointer<*>?, lpsz: CPointer<*>?, cchMax: Int): Int = proc(procs, 93, "OLE32.dll", "StringFromGUID2").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(rguid), address(lpsz), cchMax)

fun StringFromGUID2(rguid: CValuesRef<*>?, lpsz: CValuesRef<*>?, cchMax: Int): Int = memScoped { StringFromGUID2(rguid?.getPointer(this), lpsz?.getPointer(this), cchMax) }

fun CoCreateGuid(pguid: CPointer<*>?): Int = proc(procs, 94, "OLE32.dll", "CoCreateGuid").toCPointer<CFunction<(Long) -> Int>>()!!(address(pguid))

fun CoCreateGuid(pguid: CValuesRef<*>?): Int = memScoped { CoCreateGuid(pguid?.getPointer(this)) }

fun CoWaitForMultipleHandles(dwFlags: UInt, dwTimeout: UInt, cHandles: UInt, pHandles: CPointer<*>?, lpdwindex: CPointer<*>?): Int = proc(procs, 95, "OLE32.dll", "CoWaitForMultipleHandles").toCPointer<CFunction<(Int, Int, Int, Long, Long) -> Int>>()!!(dwFlags.toInt(), dwTimeout.toInt(), cHandles.toInt(), address(pHandles), address(lpdwindex))

fun CoWaitForMultipleHandles(dwFlags: UInt, dwTimeout: UInt, cHandles: UInt, pHandles: CValuesRef<*>?, lpdwindex: CValuesRef<*>?): Int = memScoped { CoWaitForMultipleHandles(dwFlags, dwTimeout, cHandles, pHandles?.getPointer(this), lpdwindex?.getPointer(this)) }

fun CoWaitForMultipleObjects(dwFlags: UInt, dwTimeout: UInt, cHandles: UInt, pHandles: CPointer<*>?, lpdwindex: CPointer<*>?): Int = proc(procs, 96, "OLE32.dll", "CoWaitForMultipleObjects").toCPointer<CFunction<(Int, Int, Int, Long, Long) -> Int>>()!!(dwFlags.toInt(), dwTimeout.toInt(), cHandles.toInt(), address(pHandles), address(lpdwindex))

fun CoWaitForMultipleObjects(dwFlags: UInt, dwTimeout: UInt, cHandles: UInt, pHandles: CValuesRef<*>?, lpdwindex: CValuesRef<*>?): Int = memScoped { CoWaitForMultipleObjects(dwFlags, dwTimeout, cHandles, pHandles?.getPointer(this), lpdwindex?.getPointer(this)) }

fun CoGetTreatAsClass(clsidOld: CPointer<*>?, pClsidNew: CPointer<*>?): Int = proc(procs, 97, "OLE32.dll", "CoGetTreatAsClass").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(clsidOld), address(pClsidNew))

fun CoGetTreatAsClass(clsidOld: CValuesRef<*>?, pClsidNew: CValuesRef<*>?): Int = memScoped { CoGetTreatAsClass(clsidOld?.getPointer(this), pClsidNew?.getPointer(this)) }

fun CoInvalidateRemoteMachineBindings(pszMachineName: CPointer<*>?): Int = proc(procs, 98, "OLE32.dll", "CoInvalidateRemoteMachineBindings").toCPointer<CFunction<(Long) -> Int>>()!!(address(pszMachineName))

fun CoInvalidateRemoteMachineBindings(pszMachineName: CValuesRef<*>?): Int = memScoped { CoInvalidateRemoteMachineBindings(pszMachineName?.getPointer(this)) }

fun CoTaskMemAlloc(cb: ULong): COpaquePointer? = proc(procs, 99, "OLE32.dll", "CoTaskMemAlloc").toCPointer<CFunction<(Long) -> Long>>()!!(cb.toLong()).toCPointer<COpaque>()

fun CoTaskMemRealloc(pv: CPointer<*>?, cb: ULong): COpaquePointer? = proc(procs, 100, "OLE32.dll", "CoTaskMemRealloc").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(pv), cb.toLong()).toCPointer<COpaque>()

fun CoTaskMemRealloc(pv: CValuesRef<*>?, cb: ULong): COpaquePointer? = memScoped { CoTaskMemRealloc(pv?.getPointer(this), cb) }

fun CoTaskMemFree(pv: CPointer<*>?): Unit = proc(procs, 101, "OLE32.dll", "CoTaskMemFree").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pv))

fun CoTaskMemFree(pv: CValuesRef<*>?): Unit = memScoped { CoTaskMemFree(pv?.getPointer(this)) }

fun CoRegisterDeviceCatalog(deviceInstanceId: CPointer<*>?, cookie: CPointer<*>?): Int = proc(procs, 102, "OLE32.dll", "CoRegisterDeviceCatalog").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(deviceInstanceId), address(cookie))

fun CoRegisterDeviceCatalog(deviceInstanceId: CValuesRef<*>?, cookie: CValuesRef<*>?): Int = memScoped { CoRegisterDeviceCatalog(deviceInstanceId?.getPointer(this), cookie?.getPointer(this)) }

fun CoRevokeDeviceCatalog(cookie: CPointer<*>?): Int = proc(procs, 103, "OLE32.dll", "CoRevokeDeviceCatalog").toCPointer<CFunction<(Long) -> Int>>()!!(address(cookie))

fun CoRevokeDeviceCatalog(cookie: CValuesRef<*>?): Int = memScoped { CoRevokeDeviceCatalog(cookie?.getPointer(this)) }

fun CreateUri(pwzURI: CPointer<*>?, dwFlags: UInt, dwReserved: ULong, ppURI: CPointer<*>?): Int = proc(procs, 104, "URLMON.dll", "CreateUri").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pwzURI), dwFlags.toInt(), dwReserved.toLong(), address(ppURI))

fun CreateUri(pwzURI: CValuesRef<*>?, dwFlags: UInt, dwReserved: ULong, ppURI: CValuesRef<*>?): Int = memScoped { CreateUri(pwzURI?.getPointer(this), dwFlags, dwReserved, ppURI?.getPointer(this)) }

fun CreateUriWithFragment(pwzURI: CPointer<*>?, pwzFragment: CPointer<*>?, dwFlags: UInt, dwReserved: ULong, ppURI: CPointer<*>?): Int = proc(procs, 105, "URLMON.dll", "CreateUriWithFragment").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(pwzURI), address(pwzFragment), dwFlags.toInt(), dwReserved.toLong(), address(ppURI))

fun CreateUriWithFragment(pwzURI: CValuesRef<*>?, pwzFragment: CValuesRef<*>?, dwFlags: UInt, dwReserved: ULong, ppURI: CValuesRef<*>?): Int = memScoped { CreateUriWithFragment(pwzURI?.getPointer(this), pwzFragment?.getPointer(this), dwFlags, dwReserved, ppURI?.getPointer(this)) }

fun CreateUriFromMultiByteString(pszANSIInputUri: CPointer<*>?, dwEncodingFlags: UInt, dwCodePage: UInt, dwCreateFlags: UInt, dwReserved: ULong, ppUri: CPointer<*>?): Int = proc(procs, 106, "urlmon.dll", "CreateUriFromMultiByteString").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(pszANSIInputUri), dwEncodingFlags.toInt(), dwCodePage.toInt(), dwCreateFlags.toInt(), dwReserved.toLong(), address(ppUri))

fun CreateUriFromMultiByteString(pszANSIInputUri: CValuesRef<*>?, dwEncodingFlags: UInt, dwCodePage: UInt, dwCreateFlags: UInt, dwReserved: ULong, ppUri: CValuesRef<*>?): Int = memScoped { CreateUriFromMultiByteString(pszANSIInputUri?.getPointer(this), dwEncodingFlags, dwCodePage, dwCreateFlags, dwReserved, ppUri?.getPointer(this)) }

fun CreateIUriBuilder(pIUri: CPointer<*>?, dwFlags: UInt, dwReserved: ULong, ppIUriBuilder: CPointer<*>?): Int = proc(procs, 107, "URLMON.dll", "CreateIUriBuilder").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pIUri), dwFlags.toInt(), dwReserved.toLong(), address(ppIUriBuilder))

fun CreateIUriBuilder(pIUri: CValuesRef<*>?, dwFlags: UInt, dwReserved: ULong, ppIUriBuilder: CValuesRef<*>?): Int = memScoped { CreateIUriBuilder(pIUri?.getPointer(this), dwFlags, dwReserved, ppIUriBuilder?.getPointer(this)) }

fun SetErrorInfo(dwReserved: UInt, perrinfo: CPointer<*>?): Int = proc(procs, 108, "OLEAUT32.dll", "SetErrorInfo").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwReserved.toInt(), address(perrinfo))

fun SetErrorInfo(dwReserved: UInt, perrinfo: CValuesRef<*>?): Int = memScoped { SetErrorInfo(dwReserved, perrinfo?.getPointer(this)) }

fun GetErrorInfo(dwReserved: UInt, pperrinfo: CPointer<*>?): Int = proc(procs, 109, "OLEAUT32.dll", "GetErrorInfo").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwReserved.toInt(), address(pperrinfo))

fun GetErrorInfo(dwReserved: UInt, pperrinfo: CValuesRef<*>?): Int = memScoped { GetErrorInfo(dwReserved, pperrinfo?.getPointer(this)) }

typealias ApplicationType = Int

const val ServerApplication: Int = 0

const val LibraryApplication: Int = 1

private fun abiAsyncIAdviseSink_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

private fun abiAsyncIAdviseSink_4(self: COpaquePointer?): Unit = method(self, 4).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiAsyncIAdviseSink_5(self: COpaquePointer?, a0: UInt, a1: Int): Unit = method(self, 5).toCPointer<CFunction<(Long, Int, Int) -> Unit>>()!!(address(self), a0.toInt(), a1)

private fun abiAsyncIAdviseSink_6(self: COpaquePointer?): Unit = method(self, 6).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiAsyncIAdviseSink_7(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 7).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiAsyncIAdviseSink_8(self: COpaquePointer?): Unit = method(self, 8).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiAsyncIAdviseSink_9(self: COpaquePointer?): Unit = method(self, 9).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiAsyncIAdviseSink_10(self: COpaquePointer?): Unit = method(self, 10).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiAsyncIAdviseSink_11(self: COpaquePointer?): Unit = method(self, 11).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiAsyncIAdviseSink_12(self: COpaquePointer?): Unit = method(self, 12).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

open class AsyncIAdviseSink(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Begin_OnDataChange(pFormatetc: CPointer<*>?, pStgmed: CPointer<*>?): Unit = abiAsyncIAdviseSink_3(ptr, pFormatetc, pStgmed)
    fun Begin_OnDataChange(pFormatetc: CValuesRef<*>?, pStgmed: CValuesRef<*>?): Unit = memScoped { Begin_OnDataChange(pFormatetc?.getPointer(this), pStgmed?.getPointer(this)) }
    fun Finish_OnDataChange(): Unit = abiAsyncIAdviseSink_4(ptr)
    fun Begin_OnViewChange(dwAspect: UInt, lindex: Int): Unit = abiAsyncIAdviseSink_5(ptr, dwAspect, lindex)
    fun Finish_OnViewChange(): Unit = abiAsyncIAdviseSink_6(ptr)
    fun Begin_OnRename(pmk: CPointer<*>?): Unit = abiAsyncIAdviseSink_7(ptr, pmk)
    fun Begin_OnRename(pmk: CValuesRef<*>?): Unit = memScoped { Begin_OnRename(pmk?.getPointer(this)) }
    fun Finish_OnRename(): Unit = abiAsyncIAdviseSink_8(ptr)
    fun Begin_OnSave(): Unit = abiAsyncIAdviseSink_9(ptr)
    fun Finish_OnSave(): Unit = abiAsyncIAdviseSink_10(ptr)
    fun Begin_OnClose(): Unit = abiAsyncIAdviseSink_11(ptr)
    fun Finish_OnClose(): Unit = abiAsyncIAdviseSink_12(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x150u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface AsyncIAdviseSinkImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x150u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x150u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiAsyncIAdviseSink2_13(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 13).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiAsyncIAdviseSink2_14(self: COpaquePointer?): Unit = method(self, 14).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

open class AsyncIAdviseSink2(ptr: COpaquePointer) : AsyncIAdviseSink(ptr) {
    fun Begin_OnLinkSrcChange(pmk: CPointer<*>?): Unit = abiAsyncIAdviseSink2_13(ptr, pmk)
    fun Begin_OnLinkSrcChange(pmk: CValuesRef<*>?): Unit = memScoped { Begin_OnLinkSrcChange(pmk?.getPointer(this)) }
    fun Finish_OnLinkSrcChange(): Unit = abiAsyncIAdviseSink2_14(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x151u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface AsyncIAdviseSink2Impl : AsyncIAdviseSinkImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x151u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x151u, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0x150u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiAsyncIMultiQI_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiAsyncIMultiQI_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class AsyncIMultiQI(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Begin_QueryMultipleInterfaces(cMQIs: UInt, pMQIs: CPointer<*>?): Int = checkHresult(abiAsyncIMultiQI_3(ptr, cMQIs, pMQIs))
    fun Begin_QueryMultipleInterfaces(cMQIs: UInt, pMQIs: CValuesRef<*>?): Int = memScoped { Begin_QueryMultipleInterfaces(cMQIs, pMQIs?.getPointer(this)) }
    fun Finish_QueryMultipleInterfaces(pMQIs: CPointer<*>?): Int = checkHresult(abiAsyncIMultiQI_4(ptr, pMQIs))
    fun Finish_QueryMultipleInterfaces(pMQIs: CValuesRef<*>?): Int = memScoped { Finish_QueryMultipleInterfaces(pMQIs?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe0020u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface AsyncIMultiQIImpl {
    fun Begin_QueryMultipleInterfaces(cMQIs: UInt, pMQIs: COpaquePointer?): Int
    fun Finish_QueryMultipleInterfaces(pMQIs: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe0020u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe0020u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as AsyncIMultiQIImpl).Begin_QueryMultipleInterfaces(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as AsyncIMultiQIImpl).Finish_QueryMultipleInterfaces(a0) } },
            ))
        }
    }
}

private fun abiAsyncIPipeByte_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiAsyncIPipeByte_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiAsyncIPipeByte_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiAsyncIPipeByte_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class AsyncIPipeByte(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Begin_Pull(cRequest: UInt): Int = checkHresult(abiAsyncIPipeByte_3(ptr, cRequest))
    fun Finish_Pull(buf: CPointer<*>?, pcReturned: CPointer<*>?): Int = checkHresult(abiAsyncIPipeByte_4(ptr, buf, pcReturned))
    fun Finish_Pull(buf: CValuesRef<*>?, pcReturned: CValuesRef<*>?): Int = memScoped { Finish_Pull(buf?.getPointer(this), pcReturned?.getPointer(this)) }
    fun Begin_Push(buf: CPointer<*>?, cSent: UInt): Int = checkHresult(abiAsyncIPipeByte_5(ptr, buf, cSent))
    fun Begin_Push(buf: CValuesRef<*>?, cSent: UInt): Int = memScoped { Begin_Push(buf?.getPointer(this), cSent) }
    fun Finish_Push(): Int = checkHresult(abiAsyncIPipeByte_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb2f3acbu, 0x2f86u, 0x11d1u, 0x8e0400c04fb9989auL)
    }
}

interface AsyncIPipeByteImpl {
    fun Begin_Pull(cRequest: UInt): Int
    fun Finish_Pull(buf: COpaquePointer?, pcReturned: COpaquePointer?): Int
    fun Begin_Push(buf: COpaquePointer?, cSent: UInt): Int
    fun Finish_Push(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb2f3acbu, 0x2f86u, 0x11d1u, 0x8e0400c04fb9989auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdb2f3acbu, 0x2f86u, 0x11d1u, 0x8e0400c04fb9989auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as AsyncIPipeByteImpl).Begin_Pull(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as AsyncIPipeByteImpl).Finish_Pull(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as AsyncIPipeByteImpl).Begin_Push(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIPipeByteImpl).Finish_Push() } },
            ))
        }
    }
}

private fun abiAsyncIPipeDouble_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiAsyncIPipeDouble_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiAsyncIPipeDouble_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiAsyncIPipeDouble_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class AsyncIPipeDouble(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Begin_Pull(cRequest: UInt): Int = checkHresult(abiAsyncIPipeDouble_3(ptr, cRequest))
    fun Finish_Pull(buf: CPointer<*>?, pcReturned: CPointer<*>?): Int = checkHresult(abiAsyncIPipeDouble_4(ptr, buf, pcReturned))
    fun Finish_Pull(buf: CValuesRef<*>?, pcReturned: CValuesRef<*>?): Int = memScoped { Finish_Pull(buf?.getPointer(this), pcReturned?.getPointer(this)) }
    fun Begin_Push(buf: CPointer<*>?, cSent: UInt): Int = checkHresult(abiAsyncIPipeDouble_5(ptr, buf, cSent))
    fun Begin_Push(buf: CValuesRef<*>?, cSent: UInt): Int = memScoped { Begin_Push(buf?.getPointer(this), cSent) }
    fun Finish_Push(): Int = checkHresult(abiAsyncIPipeDouble_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb2f3acfu, 0x2f86u, 0x11d1u, 0x8e0400c04fb9989auL)
    }
}

interface AsyncIPipeDoubleImpl {
    fun Begin_Pull(cRequest: UInt): Int
    fun Finish_Pull(buf: COpaquePointer?, pcReturned: COpaquePointer?): Int
    fun Begin_Push(buf: COpaquePointer?, cSent: UInt): Int
    fun Finish_Push(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb2f3acfu, 0x2f86u, 0x11d1u, 0x8e0400c04fb9989auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdb2f3acfu, 0x2f86u, 0x11d1u, 0x8e0400c04fb9989auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as AsyncIPipeDoubleImpl).Begin_Pull(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as AsyncIPipeDoubleImpl).Finish_Pull(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as AsyncIPipeDoubleImpl).Begin_Push(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIPipeDoubleImpl).Finish_Push() } },
            ))
        }
    }
}

private fun abiAsyncIPipeLong_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiAsyncIPipeLong_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiAsyncIPipeLong_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiAsyncIPipeLong_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class AsyncIPipeLong(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Begin_Pull(cRequest: UInt): Int = checkHresult(abiAsyncIPipeLong_3(ptr, cRequest))
    fun Finish_Pull(buf: CPointer<*>?, pcReturned: CPointer<*>?): Int = checkHresult(abiAsyncIPipeLong_4(ptr, buf, pcReturned))
    fun Finish_Pull(buf: CValuesRef<*>?, pcReturned: CValuesRef<*>?): Int = memScoped { Finish_Pull(buf?.getPointer(this), pcReturned?.getPointer(this)) }
    fun Begin_Push(buf: CPointer<*>?, cSent: UInt): Int = checkHresult(abiAsyncIPipeLong_5(ptr, buf, cSent))
    fun Begin_Push(buf: CValuesRef<*>?, cSent: UInt): Int = memScoped { Begin_Push(buf?.getPointer(this), cSent) }
    fun Finish_Push(): Int = checkHresult(abiAsyncIPipeLong_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb2f3acdu, 0x2f86u, 0x11d1u, 0x8e0400c04fb9989auL)
    }
}

interface AsyncIPipeLongImpl {
    fun Begin_Pull(cRequest: UInt): Int
    fun Finish_Pull(buf: COpaquePointer?, pcReturned: COpaquePointer?): Int
    fun Begin_Push(buf: COpaquePointer?, cSent: UInt): Int
    fun Finish_Push(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb2f3acdu, 0x2f86u, 0x11d1u, 0x8e0400c04fb9989auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdb2f3acdu, 0x2f86u, 0x11d1u, 0x8e0400c04fb9989auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as AsyncIPipeLongImpl).Begin_Pull(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as AsyncIPipeLongImpl).Finish_Pull(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as AsyncIPipeLongImpl).Begin_Push(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIPipeLongImpl).Finish_Push() } },
            ))
        }
    }
}

private fun abiAsyncIUnknown_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiAsyncIUnknown_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiAsyncIUnknown_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiAsyncIUnknown_6(self: COpaquePointer?): UInt = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiAsyncIUnknown_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiAsyncIUnknown_8(self: COpaquePointer?): UInt = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

open class AsyncIUnknown(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Begin_QueryInterface(riid: CPointer<*>?): Int = checkHresult(abiAsyncIUnknown_3(ptr, riid))
    fun Begin_QueryInterface(riid: CValuesRef<*>?): Int = memScoped { Begin_QueryInterface(riid?.getPointer(this)) }
    fun Finish_QueryInterface(ppvObject: CPointer<*>?): Int = checkHresult(abiAsyncIUnknown_4(ptr, ppvObject))
    fun Finish_QueryInterface(ppvObject: CValuesRef<*>?): Int = memScoped { Finish_QueryInterface(ppvObject?.getPointer(this)) }
    fun Begin_AddRef(): Int = checkHresult(abiAsyncIUnknown_5(ptr))
    fun Finish_AddRef(): UInt = abiAsyncIUnknown_6(ptr)
    fun Begin_Release(): Int = checkHresult(abiAsyncIUnknown_7(ptr))
    fun Finish_Release(): UInt = abiAsyncIUnknown_8(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe0000u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface AsyncIUnknownImpl {
    fun Begin_QueryInterface(riid: COpaquePointer?): Int
    fun Finish_QueryInterface(ppvObject: COpaquePointer?): Int
    fun Begin_AddRef(): Int
    fun Begin_Release(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe0000u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe0000u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as AsyncIUnknownImpl).Begin_QueryInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as AsyncIUnknownImpl).Finish_QueryInterface(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIUnknownImpl).Begin_AddRef() } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIUnknownImpl).Begin_Release() } },
                null,
            ))
        }
    }
}

class BINDINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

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
    val stgmedData: STGMEDIUM get() = memberAt(16L)
    var grfBindInfoF: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwBindVerb: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var szCustomVerb: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var cbstgmedData: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var dwOptions: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var dwOptionsFlags: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var dwCodePage: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    val securityAttributes: windows.win32.security.SECURITY_ATTRIBUTES get() = memberAt(72L)
    val iid: GUID get() = memberAt(96L)
    var pUnk: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
}

typealias BINDINFOF = Int

const val BINDINFOF_URLENCODESTGMEDDATA: Int = 1

const val BINDINFOF_URLENCODEDEXTRAINFO: Int = 2

class BINDPTR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var lpfuncdesc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lpvardesc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lptcomp: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

typealias BIND_FLAGS = Int

const val BIND_MAYBOTHERUSER: Int = 1

const val BIND_JUSTTESTEXISTENCE: Int = 2

class BIND_OPTS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var grfFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var grfMode: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwTickCountDeadline: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class BIND_OPTS2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val Base: BIND_OPTS get() = memberAt(0L)
    var dwTrackFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwClassContext: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var locale: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var pServerInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class BIND_OPTS3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val Base: BIND_OPTS2 get() = memberAt(0L)
    var hwnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pBlobData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class BYTE_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var clSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val abData: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class BYTE_SIZEDARR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var clSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias CALLCONV = Int

const val CC_FASTCALL: Int = 0

const val CC_CDECL: Int = 1

const val CC_MSCPASCAL: Int = 2

const val CC_PASCAL: Int = 2

const val CC_MACPASCAL: Int = 3

const val CC_STDCALL: Int = 4

const val CC_FPFASTCALL: Int = 5

const val CC_SYSCALL: Int = 6

const val CC_MPWCDECL: Int = 7

const val CC_MPWPASCAL: Int = 8

const val CC_MAX: Int = 9

typealias CALLTYPE = Int

const val CALLTYPE_TOPLEVEL: Int = 1

const val CALLTYPE_NESTED: Int = 2

const val CALLTYPE_ASYNC: Int = 3

const val CALLTYPE_TOPLEVEL_CALLPENDING: Int = 4

const val CALLTYPE_ASYNC_CALLPENDING: Int = 5

class CATEGORYINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(276, 4)

    val catid: GUID get() = memberAt(0L)
    var lcid: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val szDescription: CPointer<UShortVar> get() = arrayMemberAt(20L)
}

typealias CLSCTX = UInt

const val CLSCTX_INPROC_SERVER: UInt = 0x1u

const val CLSCTX_INPROC_HANDLER: UInt = 0x2u

const val CLSCTX_LOCAL_SERVER: UInt = 0x4u

const val CLSCTX_INPROC_SERVER16: UInt = 0x8u

const val CLSCTX_REMOTE_SERVER: UInt = 0x10u

const val CLSCTX_INPROC_HANDLER16: UInt = 0x20u

const val CLSCTX_RESERVED1: UInt = 0x40u

const val CLSCTX_RESERVED2: UInt = 0x80u

const val CLSCTX_RESERVED3: UInt = 0x100u

const val CLSCTX_RESERVED4: UInt = 0x200u

const val CLSCTX_NO_CODE_DOWNLOAD: UInt = 0x400u

const val CLSCTX_RESERVED5: UInt = 0x800u

const val CLSCTX_NO_CUSTOM_MARSHAL: UInt = 0x1000u

const val CLSCTX_ENABLE_CODE_DOWNLOAD: UInt = 0x2000u

const val CLSCTX_NO_FAILURE_LOG: UInt = 0x4000u

const val CLSCTX_DISABLE_AAA: UInt = 0x8000u

const val CLSCTX_ENABLE_AAA: UInt = 0x10000u

const val CLSCTX_FROM_DEFAULT_CONTEXT: UInt = 0x20000u

const val CLSCTX_ACTIVATE_X86_SERVER: UInt = 0x40000u

const val CLSCTX_ACTIVATE_32_BIT_SERVER: UInt = 0x40000u

const val CLSCTX_ACTIVATE_64_BIT_SERVER: UInt = 0x80000u

const val CLSCTX_ENABLE_CLOAKING: UInt = 0x100000u

const val CLSCTX_APPCONTAINER: UInt = 0x400000u

const val CLSCTX_ACTIVATE_AAA_AS_IU: UInt = 0x800000u

const val CLSCTX_RESERVED6: UInt = 0x1000000u

const val CLSCTX_ACTIVATE_ARM32_SERVER: UInt = 0x2000000u

const val CLSCTX_ALLOW_LOWER_TRUST_REGISTRATION: UInt = 0x4000000u

const val CLSCTX_SERVER_MUST_BE_EQUAL_OR_GREATER_PRIVILEGE: UInt = 0x8000000u

const val CLSCTX_DO_NOT_ELEVATE_SERVER: UInt = 0x10000000u

const val CLSCTX_PS_DLL: UInt = 0x80000000u

const val CLSCTX_ALL: UInt = 0x17u

const val CLSCTX_SERVER: UInt = 0x15u

class COAUTHIDENTITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var User: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var UserLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Domain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var DomainLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Password: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var PasswordLength: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class COAUTHINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwAuthnSvc: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwAuthzSvc: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pwszServerPrincName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwAuthnLevel: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwImpersonationLevel: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var pAuthIdentityData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwCapabilities: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

typealias COINIT = Int

const val COINIT_APARTMENTTHREADED: Int = 2

const val COINIT_MULTITHREADED: Int = 0

const val COINIT_DISABLE_OLE1DDE: Int = 4

const val COINIT_SPEED_OVER_MEMORY: Int = 8

typealias COINITBASE = Int

const val COINITBASE_MULTITHREADED: Int = 0

typealias COMSD = Int

const val SD_LAUNCHPERMISSIONS: Int = 0

const val SD_ACCESSPERMISSIONS: Int = 1

const val SD_LAUNCHRESTRICTIONS: Int = 2

const val SD_ACCESSRESTRICTIONS: Int = 3

class CONNECTDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pUnk: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwCookie: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class COSERVERINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwReserved1: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pwszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pAuthInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwReserved2: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

typealias COWAIT_FLAGS = Int

const val COWAIT_DEFAULT: Int = 0

const val COWAIT_WAITALL: Int = 1

const val COWAIT_ALERTABLE: Int = 2

const val COWAIT_INPUTAVAILABLE: Int = 4

const val COWAIT_DISPATCH_CALLS: Int = 8

const val COWAIT_DISPATCH_WINDOW_MESSAGES: Int = 16

typealias CO_DEVICE_CATALOG_COOKIE = COpaquePointer?

typealias CO_MARSHALING_CONTEXT_ATTRIBUTES = Int

const val CO_MARSHALING_SOURCE_IS_APP_CONTAINER: Int = 0

const val CO_MARSHALING_CONTEXT_ATTRIBUTE_RESERVED_1: Int = -2147483648

const val CO_MARSHALING_CONTEXT_ATTRIBUTE_RESERVED_2: Int = -2147483647

const val CO_MARSHALING_CONTEXT_ATTRIBUTE_RESERVED_3: Int = -2147483646

const val CO_MARSHALING_CONTEXT_ATTRIBUTE_RESERVED_4: Int = -2147483645

const val CO_MARSHALING_CONTEXT_ATTRIBUTE_RESERVED_5: Int = -2147483644

const val CO_MARSHALING_CONTEXT_ATTRIBUTE_RESERVED_6: Int = -2147483643

const val CO_MARSHALING_CONTEXT_ATTRIBUTE_RESERVED_7: Int = -2147483642

const val CO_MARSHALING_CONTEXT_ATTRIBUTE_RESERVED_8: Int = -2147483641

const val CO_MARSHALING_CONTEXT_ATTRIBUTE_RESERVED_9: Int = -2147483640

const val CO_MARSHALING_CONTEXT_ATTRIBUTE_RESERVED_10: Int = -2147483639

const val CO_MARSHALING_CONTEXT_ATTRIBUTE_RESERVED_11: Int = -2147483638

const val CO_MARSHALING_CONTEXT_ATTRIBUTE_RESERVED_12: Int = -2147483637

const val CO_MARSHALING_CONTEXT_ATTRIBUTE_RESERVED_13: Int = -2147483636

const val CO_MARSHALING_CONTEXT_ATTRIBUTE_RESERVED_14: Int = -2147483635

const val CO_MARSHALING_CONTEXT_ATTRIBUTE_RESERVED_15: Int = -2147483634

const val CO_MARSHALING_CONTEXT_ATTRIBUTE_RESERVED_16: Int = -2147483633

const val CO_MARSHALING_CONTEXT_ATTRIBUTE_RESERVED_17: Int = -2147483632

const val CO_MARSHALING_CONTEXT_ATTRIBUTE_RESERVED_18: Int = -2147483631

typealias CO_MTA_USAGE_COOKIE = COpaquePointer?

class CSPLATFORM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dwPlatformId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwVersionHi: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwVersionLo: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwProcessorArch: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class CUSTDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cCustData: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var prgCustData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CUSTDATAITEM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val guid: GUID get() = memberAt(0L)
    val varValue: windows.win32.system.variant.VARIANT get() = memberAt(16L)
}

typealias CWMO_FLAGS = Int

const val CWMO_DEFAULT: Int = 0

const val CWMO_DISPATCH_CALLS: Int = 1

const val CWMO_DISPATCH_WINDOW_MESSAGES: Int = 2

class CY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 4)

        var Lo: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var Hi: Int
            get() = memberAt<IntVar>(4L).value
            set(value) {
                memberAt<IntVar>(4L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var int64: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
}

class ComCallData(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwDispid: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pUserDefined: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class ContextProperty(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val policyId: GUID get() = memberAt(0L)
    var flags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pUnk: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias DATADIR = Int

const val DATADIR_GET: Int = 1

const val DATADIR_SET: Int = 2

typealias DCOM_CALL_STATE = Int

const val DCOM_NONE: Int = 0

const val DCOM_CALL_COMPLETE: Int = 1

const val DCOM_CALL_CANCELED: Int = 2

typealias DESCKIND = Int

const val DESCKIND_NONE: Int = 0

const val DESCKIND_FUNCDESC: Int = 1

const val DESCKIND_VARDESC: Int = 2

const val DESCKIND_TYPECOMP: Int = 3

const val DESCKIND_IMPLICITAPPOBJ: Int = 4

const val DESCKIND_MAX: Int = 5

typealias DISPATCH_FLAGS = UShort

const val DISPATCH_METHOD: UShort = 1u

const val DISPATCH_PROPERTYGET: UShort = 2u

const val DISPATCH_PROPERTYPUT: UShort = 4u

const val DISPATCH_PROPERTYPUTREF: UShort = 8u

class DISPPARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var rgvarg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var rgdispidNamedArgs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cArgs: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cNamedArgs: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

typealias DVASPECT = UInt

const val DVASPECT_CONTENT: UInt = 0x1u

const val DVASPECT_THUMBNAIL: UInt = 0x2u

const val DVASPECT_ICON: UInt = 0x4u

const val DVASPECT_DOCPRINT: UInt = 0x8u

const val DVASPECT_OPAQUE: UInt = 0x10u

const val DVASPECT_TRANSPARENT: UInt = 0x20u

class DVTARGETDEVICE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var tdSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var tdDriverNameOffset: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var tdDeviceNameOffset: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var tdPortNameOffset: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var tdExtDevmodeOffset: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    val tdData: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

class DWORD_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var clSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val alData: CPointer<UIntVar> get() = arrayMemberAt(4L)
}

class DWORD_SIZEDARR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var clSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class ELEMDESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        val idldesc: IDLDESC get() = memberAt(0L)
        val paramdesc: windows.win32.system.ole.PARAMDESC get() = memberAt(0L)
    }

    val tdesc: TYPEDESC get() = memberAt(0L)
    val Anonymous: _Anonymous_e__Union get() = memberAt(16L)
}

typealias EOLE_AUTHENTICATION_CAPABILITIES = Int

const val EOAC_NONE: Int = 0

const val EOAC_MUTUAL_AUTH: Int = 1

const val EOAC_STATIC_CLOAKING: Int = 32

const val EOAC_DYNAMIC_CLOAKING: Int = 64

const val EOAC_ANY_AUTHORITY: Int = 128

const val EOAC_MAKE_FULLSIC: Int = 256

const val EOAC_DEFAULT: Int = 2048

const val EOAC_SECURE_REFS: Int = 2

const val EOAC_ACCESS_CONTROL: Int = 4

const val EOAC_APPID: Int = 8

const val EOAC_DYNAMIC: Int = 16

const val EOAC_REQUIRE_FULLSIC: Int = 512

const val EOAC_AUTO_IMPERSONATE: Int = 1024

const val EOAC_DISABLE_AAA: Int = 4096

const val EOAC_NO_CUSTOM_MARSHAL: Int = 8192

const val EOAC_RESERVED1: Int = 16384

class EXCEPINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var wCode: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wReserved: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var bstrSource: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var bstrDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var bstrHelpFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwHelpContext: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pvReserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pfnDeferredFillIn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var scode: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
}

typealias EXTCONN = Int

const val EXTCONN_STRONG: Int = 1

const val EXTCONN_WEAK: Int = 2

const val EXTCONN_CALLABLE: Int = 4

class FLAGGED_BYTE_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var fFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var clSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val abData: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class FLAGGED_WORD_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var fFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var clSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val asData: CPointer<UShortVar> get() = arrayMemberAt(8L)
}

class FLAG_STGMEDIUM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var ContextFlags: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var fPassOwnership: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val Stgmed: STGMEDIUM get() = memberAt(8L)
}

class FORMATETC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cfFormat: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var ptd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwAspect: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var lindex: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var tymed: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class FUNCDESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var memid: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var lprgscode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lprgelemdescParam: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var funckind: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var invkind: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var callconv: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var cParams: Short
        get() = memberAt<ShortVar>(36L).value
        set(value) {
            memberAt<ShortVar>(36L).value = value
        }
    var cParamsOpt: Short
        get() = memberAt<ShortVar>(38L).value
        set(value) {
            memberAt<ShortVar>(38L).value = value
        }
    var oVft: Short
        get() = memberAt<ShortVar>(40L).value
        set(value) {
            memberAt<ShortVar>(40L).value = value
        }
    var cScodes: Short
        get() = memberAt<ShortVar>(42L).value
        set(value) {
            memberAt<ShortVar>(42L).value = value
        }
    val elemdescFunc: ELEMDESC get() = memberAt(48L)
    var wFuncFlags: UShort
        get() = memberAt<UShortVar>(80L).value
        set(value) {
            memberAt<UShortVar>(80L).value = value
        }
}

typealias FUNCFLAGS = UShort

const val FUNCFLAG_FRESTRICTED: UShort = 1u

const val FUNCFLAG_FSOURCE: UShort = 2u

const val FUNCFLAG_FBINDABLE: UShort = 4u

const val FUNCFLAG_FREQUESTEDIT: UShort = 8u

const val FUNCFLAG_FDISPLAYBIND: UShort = 16u

const val FUNCFLAG_FDEFAULTBIND: UShort = 32u

const val FUNCFLAG_FHIDDEN: UShort = 64u

const val FUNCFLAG_FUSESGETLASTERROR: UShort = 128u

const val FUNCFLAG_FDEFAULTCOLLELEM: UShort = 256u

const val FUNCFLAG_FUIDEFAULT: UShort = 512u

const val FUNCFLAG_FNONBROWSABLE: UShort = 1024u

const val FUNCFLAG_FREPLACEABLE: UShort = 2048u

const val FUNCFLAG_FIMMEDIATEBIND: UShort = 4096u

typealias FUNCKIND = Int

const val FUNC_VIRTUAL: Int = 0

const val FUNC_PUREVIRTUAL: Int = 1

const val FUNC_NONVIRTUAL: Int = 2

const val FUNC_STATIC: Int = 3

const val FUNC_DISPATCH: Int = 4

class GDI_OBJECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _u_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hBitmap: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var hPalette: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var hGeneric: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var ObjectType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val u: _u_e__Struct get() = memberAt(8L)
}

typealias GLOBALOPT_EH_VALUES = Int

const val COMGLB_EXCEPTION_HANDLE: Int = 0

const val COMGLB_EXCEPTION_DONOT_HANDLE_FATAL: Int = 1

const val COMGLB_EXCEPTION_DONOT_HANDLE: Int = 1

const val COMGLB_EXCEPTION_DONOT_HANDLE_ANY: Int = 2

typealias GLOBALOPT_PROPERTIES = Int

const val COMGLB_EXCEPTION_HANDLING: Int = 1

const val COMGLB_APPID: Int = 2

const val COMGLB_RPC_THREADPOOL_SETTING: Int = 3

const val COMGLB_RO_SETTINGS: Int = 4

const val COMGLB_UNMARSHALING_POLICY: Int = 5

const val COMGLB_PROPERTIES_RESERVED1: Int = 6

const val COMGLB_PROPERTIES_RESERVED2: Int = 7

const val COMGLB_PROPERTIES_RESERVED3: Int = 8

typealias GLOBALOPT_RO_FLAGS = Int

const val COMGLB_STA_MODALLOOP_REMOVE_TOUCH_MESSAGES: Int = 1

const val COMGLB_STA_MODALLOOP_SHARED_QUEUE_REMOVE_INPUT_MESSAGES: Int = 2

const val COMGLB_STA_MODALLOOP_SHARED_QUEUE_DONOT_REMOVE_INPUT_MESSAGES: Int = 4

const val COMGLB_FAST_RUNDOWN: Int = 8

const val COMGLB_RESERVED1: Int = 16

const val COMGLB_RESERVED2: Int = 32

const val COMGLB_RESERVED3: Int = 64

const val COMGLB_STA_MODALLOOP_SHARED_QUEUE_REORDER_POINTER_MESSAGES: Int = 128

const val COMGLB_RESERVED4: Int = 256

const val COMGLB_RESERVED5: Int = 512

const val COMGLB_RESERVED6: Int = 1024

typealias GLOBALOPT_RPCTP_VALUES = Int

const val COMGLB_RPC_THREADPOOL_SETTING_DEFAULT_POOL: Int = 0

const val COMGLB_RPC_THREADPOOL_SETTING_PRIVATE_POOL: Int = 1

typealias GLOBALOPT_UNMARSHALING_POLICY_VALUES = Int

const val COMGLB_UNMARSHALING_POLICY_NORMAL: Int = 0

const val COMGLB_UNMARSHALING_POLICY_STRONG: Int = 1

const val COMGLB_UNMARSHALING_POLICY_HYBRID: Int = 2

class HYPER_SIZEDARR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var clSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

private fun abiIActivationFilter_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IActivationFilter(ptr: COpaquePointer) : IUnknown(ptr) {
    fun HandleActivation(dwActivationType: UInt, rclsid: CPointer<*>?, pReplacementClsId: CPointer<*>?): Int = checkHresult(abiIActivationFilter_3(ptr, dwActivationType, rclsid, pReplacementClsId))
    fun HandleActivation(dwActivationType: UInt, rclsid: CValuesRef<*>?, pReplacementClsId: CValuesRef<*>?): Int = memScoped { HandleActivation(dwActivationType, rclsid?.getPointer(this), pReplacementClsId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x17u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IActivationFilterImpl {
    fun HandleActivation(dwActivationType: UInt, rclsid: COpaquePointer?, pReplacementClsId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x17u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x17u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IActivationFilterImpl).HandleActivation(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIAddrExclusionControl_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAddrExclusionControl_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAddrExclusionControl(ptr: COpaquePointer) : IUnknown(ptr) {
    fun GetCurrentAddrExclusionList(riid: CPointer<*>?, ppEnumerator: CPointer<*>?): Int = checkHresult(abiIAddrExclusionControl_3(ptr, riid, ppEnumerator))
    fun GetCurrentAddrExclusionList(riid: CValuesRef<*>?, ppEnumerator: CValuesRef<*>?): Int = memScoped { GetCurrentAddrExclusionList(riid?.getPointer(this), ppEnumerator?.getPointer(this)) }
    fun UpdateAddrExclusionList(pEnumerator: CPointer<*>?): Int = checkHresult(abiIAddrExclusionControl_4(ptr, pEnumerator))
    fun UpdateAddrExclusionList(pEnumerator: CValuesRef<*>?): Int = memScoped { UpdateAddrExclusionList(pEnumerator?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x148u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IAddrExclusionControlImpl {
    fun GetCurrentAddrExclusionList(riid: COpaquePointer?, ppEnumerator: COpaquePointer?): Int
    fun UpdateAddrExclusionList(pEnumerator: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x148u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x148u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAddrExclusionControlImpl).GetCurrentAddrExclusionList(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAddrExclusionControlImpl).UpdateAddrExclusionList(a0) } },
            ))
        }
    }
}

private fun abiIAddrTrackingControl_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAddrTrackingControl_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IAddrTrackingControl(ptr: COpaquePointer) : IUnknown(ptr) {
    fun EnableCOMDynamicAddrTracking(): Int = checkHresult(abiIAddrTrackingControl_3(ptr))
    fun DisableCOMDynamicAddrTracking(): Int = checkHresult(abiIAddrTrackingControl_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x147u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IAddrTrackingControlImpl {
    fun EnableCOMDynamicAddrTracking(): Int
    fun DisableCOMDynamicAddrTracking(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x147u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x147u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAddrTrackingControlImpl).EnableCOMDynamicAddrTracking() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAddrTrackingControlImpl).DisableCOMDynamicAddrTracking() } },
            ))
        }
    }
}

private fun abiIAdviseSink_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

private fun abiIAdviseSink_4(self: COpaquePointer?, a0: UInt, a1: Int): Unit = method(self, 4).toCPointer<CFunction<(Long, Int, Int) -> Unit>>()!!(address(self), a0.toInt(), a1)

private fun abiIAdviseSink_5(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 5).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIAdviseSink_6(self: COpaquePointer?): Unit = method(self, 6).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIAdviseSink_7(self: COpaquePointer?): Unit = method(self, 7).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

open class IAdviseSink(ptr: COpaquePointer) : IUnknown(ptr) {
    fun OnDataChange(pFormatetc: CPointer<*>?, pStgmed: CPointer<*>?): Unit = abiIAdviseSink_3(ptr, pFormatetc, pStgmed)
    fun OnDataChange(pFormatetc: CValuesRef<*>?, pStgmed: CValuesRef<*>?): Unit = memScoped { OnDataChange(pFormatetc?.getPointer(this), pStgmed?.getPointer(this)) }
    fun OnViewChange(dwAspect: UInt, lindex: Int): Unit = abiIAdviseSink_4(ptr, dwAspect, lindex)
    fun OnRename(pmk: CPointer<*>?): Unit = abiIAdviseSink_5(ptr, pmk)
    fun OnRename(pmk: CValuesRef<*>?): Unit = memScoped { OnRename(pmk?.getPointer(this)) }
    fun OnSave(): Unit = abiIAdviseSink_6(ptr)
    fun OnClose(): Unit = abiIAdviseSink_7(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10fu, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IAdviseSinkImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10fu, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x10fu, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                null,
                null,
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIAdviseSink2_8(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 8).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class IAdviseSink2(ptr: COpaquePointer) : IAdviseSink(ptr) {
    fun OnLinkSrcChange(pmk: CPointer<*>?): Unit = abiIAdviseSink2_8(ptr, pmk)
    fun OnLinkSrcChange(pmk: CValuesRef<*>?): Unit = memScoped { OnLinkSrcChange(pmk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x125u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IAdviseSink2Impl : IAdviseSinkImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x125u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x125u, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0x10fu, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                null,
                null,
                null,
                null,
                null,
                null,
            ))
        }
    }
}

open class IAgileObject(ptr: COpaquePointer) : IUnknown(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94ea2b94u, 0xe9ccu, 0x49e0u, 0xc0ffee64ca8f5b90uL)
    }
}

interface IAgileObjectImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94ea2b94u, 0xe9ccu, 0x49e0u, 0xc0ffee64ca8f5b90uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x94ea2b94u, 0xe9ccu, 0x49e0u, 0xc0ffee64ca8f5b90uL)), listOf(
            ))
        }
    }
}

private fun abiIAsyncManager_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAsyncManager_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAsyncManager_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAsyncManager(ptr: COpaquePointer) : IUnknown(ptr) {
    fun CompleteCall(Result: Int): Int = checkHresult(abiIAsyncManager_3(ptr, Result))
    fun GetCallContext(riid: CPointer<*>?, pInterface: CPointer<*>?): Int = checkHresult(abiIAsyncManager_4(ptr, riid, pInterface))
    fun GetCallContext(riid: CValuesRef<*>?, pInterface: CValuesRef<*>?): Int = memScoped { GetCallContext(riid?.getPointer(this), pInterface?.getPointer(this)) }
    fun GetState(pulStateFlags: CPointer<*>?): Int = checkHresult(abiIAsyncManager_5(ptr, pulStateFlags))
    fun GetState(pulStateFlags: CValuesRef<*>?): Int = memScoped { GetState(pulStateFlags?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2au, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IAsyncManagerImpl {
    fun CompleteCall(Result: Int): Int
    fun GetCallContext(riid: COpaquePointer?, pInterface: COpaquePointer?): Int
    fun GetState(pulStateFlags: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2au, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2au, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAsyncManagerImpl).CompleteCall(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAsyncManagerImpl).GetCallContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAsyncManagerImpl).GetState(a0) } },
            ))
        }
    }
}

private fun abiIAsyncRpcChannelBuffer_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAsyncRpcChannelBuffer_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAsyncRpcChannelBuffer_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IAsyncRpcChannelBuffer(ptr: COpaquePointer) : IRpcChannelBuffer2(ptr) {
    fun Send(pMsg: CPointer<*>?, pSync: CPointer<*>?, pulStatus: CPointer<*>?): Int = checkHresult(abiIAsyncRpcChannelBuffer_9(ptr, pMsg, pSync, pulStatus))
    fun Send(pMsg: CValuesRef<*>?, pSync: CValuesRef<*>?, pulStatus: CValuesRef<*>?): Int = memScoped { Send(pMsg?.getPointer(this), pSync?.getPointer(this), pulStatus?.getPointer(this)) }
    fun Receive(pMsg: CPointer<*>?, pulStatus: CPointer<*>?): Int = checkHresult(abiIAsyncRpcChannelBuffer_10(ptr, pMsg, pulStatus))
    fun Receive(pMsg: CValuesRef<*>?, pulStatus: CValuesRef<*>?): Int = memScoped { Receive(pMsg?.getPointer(this), pulStatus?.getPointer(this)) }
    fun GetDestCtxEx(pMsg: CPointer<*>?, pdwDestContext: CPointer<*>?, ppvDestContext: CPointer<*>?): Int = checkHresult(abiIAsyncRpcChannelBuffer_11(ptr, pMsg, pdwDestContext, ppvDestContext))
    fun GetDestCtxEx(pMsg: CValuesRef<*>?, pdwDestContext: CValuesRef<*>?, ppvDestContext: CValuesRef<*>?): Int = memScoped { GetDestCtxEx(pMsg?.getPointer(this), pdwDestContext?.getPointer(this), ppvDestContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa5029fb6u, 0x3c34u, 0x11d1u, 0x9c9900c04fb998aauL)
    }
}

interface IAsyncRpcChannelBufferImpl : IRpcChannelBuffer2Impl {
    fun Send(pMsg: COpaquePointer?, pSync: COpaquePointer?, pulStatus: COpaquePointer?): Int
    fun Receive(pMsg: COpaquePointer?, pulStatus: COpaquePointer?): Int
    fun GetDestCtxEx(pMsg: COpaquePointer?, pdwDestContext: COpaquePointer?, ppvDestContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa5029fb6u, 0x3c34u, 0x11d1u, 0x9c9900c04fb998aauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa5029fb6u, 0x3c34u, 0x11d1u, 0x9c9900c04fb998aauL), guidOf(0x594f31d0u, 0x7f19u, 0x11d0u, 0xb19400a0c90dc8bfuL), guidOf(0xd5f56b60u, 0x593bu, 0x101au, 0xb56908002b2dbf7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAsyncRpcChannelBufferImpl).GetBuffer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAsyncRpcChannelBufferImpl).SendReceive(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAsyncRpcChannelBufferImpl).FreeBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAsyncRpcChannelBufferImpl).GetDestCtx(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAsyncRpcChannelBufferImpl).IsConnected() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAsyncRpcChannelBufferImpl).GetProtocolVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAsyncRpcChannelBufferImpl).Send(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAsyncRpcChannelBufferImpl).Receive(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAsyncRpcChannelBufferImpl).GetDestCtxEx(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIAuthenticate_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IAuthenticate(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Authenticate(phwnd: CPointer<*>?, pszUsername: CPointer<*>?, pszPassword: CPointer<*>?): Int = checkHresult(abiIAuthenticate_3(ptr, phwnd, pszUsername, pszPassword))
    fun Authenticate(phwnd: CValuesRef<*>?, pszUsername: CValuesRef<*>?, pszPassword: CValuesRef<*>?): Int = memScoped { Authenticate(phwnd?.getPointer(this), pszUsername?.getPointer(this), pszPassword?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9d0u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)
    }
}

interface IAuthenticateImpl {
    fun Authenticate(phwnd: COpaquePointer?, pszUsername: COpaquePointer?, pszPassword: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9d0u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79eac9d0u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAuthenticateImpl).Authenticate(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIAuthenticateEx_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IAuthenticateEx(ptr: COpaquePointer) : IAuthenticate(ptr) {
    fun AuthenticateEx(phwnd: CPointer<*>?, pszUsername: CPointer<*>?, pszPassword: CPointer<*>?, pauthinfo: CPointer<*>?): Int = checkHresult(abiIAuthenticateEx_4(ptr, phwnd, pszUsername, pszPassword, pauthinfo))
    fun AuthenticateEx(phwnd: CValuesRef<*>?, pszUsername: CValuesRef<*>?, pszPassword: CValuesRef<*>?, pauthinfo: CValuesRef<*>?): Int = memScoped { AuthenticateEx(phwnd?.getPointer(this), pszUsername?.getPointer(this), pszPassword?.getPointer(this), pauthinfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2ad1edafu, 0xd83du, 0x48b5u, 0x9adf03dbe19f53bduL)
    }
}

interface IAuthenticateExImpl : IAuthenticateImpl {
    fun AuthenticateEx(phwnd: COpaquePointer?, pszUsername: COpaquePointer?, pszPassword: COpaquePointer?, pauthinfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2ad1edafu, 0xd83du, 0x48b5u, 0x9adf03dbe19f53bduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2ad1edafu, 0xd83du, 0x48b5u, 0x9adf03dbe19f53bduL), guidOf(0x79eac9d0u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAuthenticateExImpl).Authenticate(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IAuthenticateExImpl).AuthenticateEx(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIBindCtx_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBindCtx_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBindCtx_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBindCtx_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBindCtx_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBindCtx_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBindCtx_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBindCtx_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBindCtx_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBindCtx_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IBindCtx(ptr: COpaquePointer) : IUnknown(ptr) {
    fun RegisterObjectBound(punk: CPointer<*>?): Int = checkHresult(abiIBindCtx_3(ptr, punk))
    fun RegisterObjectBound(punk: CValuesRef<*>?): Int = memScoped { RegisterObjectBound(punk?.getPointer(this)) }
    fun RevokeObjectBound(punk: CPointer<*>?): Int = checkHresult(abiIBindCtx_4(ptr, punk))
    fun RevokeObjectBound(punk: CValuesRef<*>?): Int = memScoped { RevokeObjectBound(punk?.getPointer(this)) }
    fun ReleaseBoundObjects(): Int = checkHresult(abiIBindCtx_5(ptr))
    fun SetBindOptions(pbindopts: CPointer<*>?): Int = checkHresult(abiIBindCtx_6(ptr, pbindopts))
    fun SetBindOptions(pbindopts: CValuesRef<*>?): Int = memScoped { SetBindOptions(pbindopts?.getPointer(this)) }
    fun GetBindOptions(pbindopts: CPointer<*>?): Int = checkHresult(abiIBindCtx_7(ptr, pbindopts))
    fun GetBindOptions(pbindopts: CValuesRef<*>?): Int = memScoped { GetBindOptions(pbindopts?.getPointer(this)) }
    fun GetRunningObjectTable(pprot: CPointer<*>?): Int = checkHresult(abiIBindCtx_8(ptr, pprot))
    fun GetRunningObjectTable(pprot: CValuesRef<*>?): Int = memScoped { GetRunningObjectTable(pprot?.getPointer(this)) }
    fun RegisterObjectParam(pszKey: CPointer<*>?, punk: CPointer<*>?): Int = checkHresult(abiIBindCtx_9(ptr, pszKey, punk))
    fun RegisterObjectParam(pszKey: CValuesRef<*>?, punk: CValuesRef<*>?): Int = memScoped { RegisterObjectParam(pszKey?.getPointer(this), punk?.getPointer(this)) }
    fun GetObjectParam(pszKey: CPointer<*>?, ppunk: CPointer<*>?): Int = checkHresult(abiIBindCtx_10(ptr, pszKey, ppunk))
    fun GetObjectParam(pszKey: CValuesRef<*>?, ppunk: CValuesRef<*>?): Int = memScoped { GetObjectParam(pszKey?.getPointer(this), ppunk?.getPointer(this)) }
    fun EnumObjectParam(ppenum: CPointer<*>?): Int = checkHresult(abiIBindCtx_11(ptr, ppenum))
    fun EnumObjectParam(ppenum: CValuesRef<*>?): Int = memScoped { EnumObjectParam(ppenum?.getPointer(this)) }
    fun RevokeObjectParam(pszKey: CPointer<*>?): Int = checkHresult(abiIBindCtx_12(ptr, pszKey))
    fun RevokeObjectParam(pszKey: CValuesRef<*>?): Int = memScoped { RevokeObjectParam(pszKey?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeu, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IBindCtxImpl {
    fun RegisterObjectBound(punk: COpaquePointer?): Int
    fun RevokeObjectBound(punk: COpaquePointer?): Int
    fun ReleaseBoundObjects(): Int
    fun SetBindOptions(pbindopts: COpaquePointer?): Int
    fun GetBindOptions(pbindopts: COpaquePointer?): Int
    fun GetRunningObjectTable(pprot: COpaquePointer?): Int
    fun RegisterObjectParam(pszKey: COpaquePointer?, punk: COpaquePointer?): Int
    fun GetObjectParam(pszKey: COpaquePointer?, ppunk: COpaquePointer?): Int
    fun EnumObjectParam(ppenum: COpaquePointer?): Int
    fun RevokeObjectParam(pszKey: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeu, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeu, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBindCtxImpl).RegisterObjectBound(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBindCtxImpl).RevokeObjectBound(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBindCtxImpl).ReleaseBoundObjects() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBindCtxImpl).SetBindOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBindCtxImpl).GetBindOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBindCtxImpl).GetRunningObjectTable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBindCtxImpl).RegisterObjectParam(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBindCtxImpl).GetObjectParam(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBindCtxImpl).EnumObjectParam(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBindCtxImpl).RevokeObjectParam(a0) } },
            ))
        }
    }
}

private fun abiIBindHost_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt())

private fun abiIBindHost_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIBindHost_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

open class IBindHost(ptr: COpaquePointer) : IUnknown(ptr) {
    fun CreateMoniker(szName: CPointer<*>?, pBC: CPointer<*>?, ppmk: CPointer<*>?, dwReserved: UInt): Int = checkHresult(abiIBindHost_3(ptr, szName, pBC, ppmk, dwReserved))
    fun CreateMoniker(szName: CValuesRef<*>?, pBC: CValuesRef<*>?, ppmk: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { CreateMoniker(szName?.getPointer(this), pBC?.getPointer(this), ppmk?.getPointer(this), dwReserved) }
    fun MonikerBindToStorage(pMk: CPointer<*>?, pBC: CPointer<*>?, pBSC: CPointer<*>?, riid: CPointer<*>?, ppvObj: CPointer<*>?): Int = checkHresult(abiIBindHost_4(ptr, pMk, pBC, pBSC, riid, ppvObj))
    fun MonikerBindToStorage(pMk: CValuesRef<*>?, pBC: CValuesRef<*>?, pBSC: CValuesRef<*>?, riid: CValuesRef<*>?, ppvObj: CValuesRef<*>?): Int = memScoped { MonikerBindToStorage(pMk?.getPointer(this), pBC?.getPointer(this), pBSC?.getPointer(this), riid?.getPointer(this), ppvObj?.getPointer(this)) }
    fun MonikerBindToObject(pMk: CPointer<*>?, pBC: CPointer<*>?, pBSC: CPointer<*>?, riid: CPointer<*>?, ppvObj: CPointer<*>?): Int = checkHresult(abiIBindHost_5(ptr, pMk, pBC, pBSC, riid, ppvObj))
    fun MonikerBindToObject(pMk: CValuesRef<*>?, pBC: CValuesRef<*>?, pBSC: CValuesRef<*>?, riid: CValuesRef<*>?, ppvObj: CValuesRef<*>?): Int = memScoped { MonikerBindToObject(pMk?.getPointer(this), pBC?.getPointer(this), pBSC?.getPointer(this), riid?.getPointer(this), ppvObj?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc4801a1u, 0x2ba9u, 0x11cfu, 0xa22900aa003d7352uL)
    }
}

interface IBindHostImpl {
    fun CreateMoniker(szName: COpaquePointer?, pBC: COpaquePointer?, ppmk: COpaquePointer?, dwReserved: UInt): Int
    fun MonikerBindToStorage(pMk: COpaquePointer?, pBC: COpaquePointer?, pBSC: COpaquePointer?, riid: COpaquePointer?, ppvObj: COpaquePointer?): Int
    fun MonikerBindToObject(pMk: COpaquePointer?, pBC: COpaquePointer?, pBSC: COpaquePointer?, riid: COpaquePointer?, ppvObj: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc4801a1u, 0x2ba9u, 0x11cfu, 0xa22900aa003d7352uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfc4801a1u, 0x2ba9u, 0x11cfu, 0xa22900aa003d7352uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IBindHostImpl).CreateMoniker(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IBindHostImpl).MonikerBindToStorage(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IBindHostImpl).MonikerBindToObject(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIBindStatusCallback_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIBindStatusCallback_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBindStatusCallback_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBindStatusCallback_6(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3))

private fun abiIBindStatusCallback_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIBindStatusCallback_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBindStatusCallback_9(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiIBindStatusCallback_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IBindStatusCallback(ptr: COpaquePointer) : IUnknown(ptr) {
    fun OnStartBinding(dwReserved: UInt, pib: CPointer<*>?): Int = checkHresult(abiIBindStatusCallback_3(ptr, dwReserved, pib))
    fun OnStartBinding(dwReserved: UInt, pib: CValuesRef<*>?): Int = memScoped { OnStartBinding(dwReserved, pib?.getPointer(this)) }
    fun GetPriority(pnPriority: CPointer<*>?): Int = checkHresult(abiIBindStatusCallback_4(ptr, pnPriority))
    fun GetPriority(pnPriority: CValuesRef<*>?): Int = memScoped { GetPriority(pnPriority?.getPointer(this)) }
    fun OnLowResource(reserved: UInt): Int = checkHresult(abiIBindStatusCallback_5(ptr, reserved))
    fun OnProgress(ulProgress: UInt, ulProgressMax: UInt, ulStatusCode: UInt, szStatusText: CPointer<*>?): Int = checkHresult(abiIBindStatusCallback_6(ptr, ulProgress, ulProgressMax, ulStatusCode, szStatusText))
    fun OnProgress(ulProgress: UInt, ulProgressMax: UInt, ulStatusCode: UInt, szStatusText: CValuesRef<*>?): Int = memScoped { OnProgress(ulProgress, ulProgressMax, ulStatusCode, szStatusText?.getPointer(this)) }
    fun OnStopBinding(hresult: Int, szError: CPointer<*>?): Int = checkHresult(abiIBindStatusCallback_7(ptr, hresult, szError))
    fun OnStopBinding(hresult: Int, szError: CValuesRef<*>?): Int = memScoped { OnStopBinding(hresult, szError?.getPointer(this)) }
    fun GetBindInfo(grfBINDF: CPointer<*>?, pbindinfo: CPointer<*>?): Int = checkHresult(abiIBindStatusCallback_8(ptr, grfBINDF, pbindinfo))
    fun GetBindInfo(grfBINDF: CValuesRef<*>?, pbindinfo: CValuesRef<*>?): Int = memScoped { GetBindInfo(grfBINDF?.getPointer(this), pbindinfo?.getPointer(this)) }
    fun OnDataAvailable(grfBSCF: UInt, dwSize: UInt, pformatetc: CPointer<*>?, pstgmed: CPointer<*>?): Int = checkHresult(abiIBindStatusCallback_9(ptr, grfBSCF, dwSize, pformatetc, pstgmed))
    fun OnDataAvailable(grfBSCF: UInt, dwSize: UInt, pformatetc: CValuesRef<*>?, pstgmed: CValuesRef<*>?): Int = memScoped { OnDataAvailable(grfBSCF, dwSize, pformatetc?.getPointer(this), pstgmed?.getPointer(this)) }
    fun OnObjectAvailable(riid: CPointer<*>?, punk: CPointer<*>?): Int = checkHresult(abiIBindStatusCallback_10(ptr, riid, punk))
    fun OnObjectAvailable(riid: CValuesRef<*>?, punk: CValuesRef<*>?): Int = memScoped { OnObjectAvailable(riid?.getPointer(this), punk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9c1u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)
    }
}

interface IBindStatusCallbackImpl {
    fun OnStartBinding(dwReserved: UInt, pib: COpaquePointer?): Int
    fun GetPriority(pnPriority: COpaquePointer?): Int
    fun OnLowResource(reserved: UInt): Int
    fun OnProgress(ulProgress: UInt, ulProgressMax: UInt, ulStatusCode: UInt, szStatusText: COpaquePointer?): Int
    fun OnStopBinding(hresult: Int, szError: COpaquePointer?): Int
    fun GetBindInfo(grfBINDF: COpaquePointer?, pbindinfo: COpaquePointer?): Int
    fun OnDataAvailable(grfBSCF: UInt, dwSize: UInt, pformatetc: COpaquePointer?, pstgmed: COpaquePointer?): Int
    fun OnObjectAvailable(riid: COpaquePointer?, punk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9c1u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79eac9c1u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IBindStatusCallbackImpl).OnStartBinding(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBindStatusCallbackImpl).GetPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IBindStatusCallbackImpl).OnLowResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IBindStatusCallbackImpl).OnProgress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IBindStatusCallbackImpl).OnStopBinding(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBindStatusCallbackImpl).GetBindInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IBindStatusCallbackImpl).OnDataAvailable(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBindStatusCallbackImpl).OnObjectAvailable(a0, a1) } },
            ))
        }
    }
}

private fun abiIBindStatusCallbackEx_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IBindStatusCallbackEx(ptr: COpaquePointer) : IBindStatusCallback(ptr) {
    fun GetBindInfoEx(grfBINDF: CPointer<*>?, pbindinfo: CPointer<*>?, grfBINDF2: CPointer<*>?, pdwReserved: CPointer<*>?): Int = checkHresult(abiIBindStatusCallbackEx_11(ptr, grfBINDF, pbindinfo, grfBINDF2, pdwReserved))
    fun GetBindInfoEx(grfBINDF: CValuesRef<*>?, pbindinfo: CValuesRef<*>?, grfBINDF2: CValuesRef<*>?, pdwReserved: CValuesRef<*>?): Int = memScoped { GetBindInfoEx(grfBINDF?.getPointer(this), pbindinfo?.getPointer(this), grfBINDF2?.getPointer(this), pdwReserved?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaaa74ef9u, 0x8ee7u, 0x4659u, 0x88d9f8c504da73ccuL)
    }
}

interface IBindStatusCallbackExImpl : IBindStatusCallbackImpl {
    fun GetBindInfoEx(grfBINDF: COpaquePointer?, pbindinfo: COpaquePointer?, grfBINDF2: COpaquePointer?, pdwReserved: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaaa74ef9u, 0x8ee7u, 0x4659u, 0x88d9f8c504da73ccuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaaa74ef9u, 0x8ee7u, 0x4659u, 0x88d9f8c504da73ccuL), guidOf(0x79eac9c1u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IBindStatusCallbackExImpl).OnStartBinding(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBindStatusCallbackExImpl).GetPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IBindStatusCallbackExImpl).OnLowResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IBindStatusCallbackExImpl).OnProgress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IBindStatusCallbackExImpl).OnStopBinding(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBindStatusCallbackExImpl).GetBindInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IBindStatusCallbackExImpl).OnDataAvailable(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBindStatusCallbackExImpl).OnObjectAvailable(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IBindStatusCallbackExImpl).GetBindInfoEx(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIBinding_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBinding_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBinding_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBinding_6_55556(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIBinding_7_55557(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBinding_8_55558(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IBinding(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Abort(): Int = checkHresult(abiIBinding_3(ptr))
    fun Suspend(): Int = checkHresult(abiIBinding_4(ptr))
    fun Resume(): Int = checkHresult(abiIBinding_5(ptr))
    fun SetPriority(nPriority: Int): Int = checkHresult(abiIBinding_6_55556(ptr, nPriority))
    fun GetPriority(pnPriority: CPointer<*>?): Int = checkHresult(abiIBinding_7_55557(ptr, pnPriority))
    fun GetPriority(pnPriority: CValuesRef<*>?): Int = memScoped { GetPriority(pnPriority?.getPointer(this)) }
    fun GetBindResult(pclsidProtocol: CPointer<*>?, pdwResult: CPointer<*>?, pszResult: CPointer<*>?, pdwReserved: CPointer<*>?): Int = checkHresult(abiIBinding_8_55558(ptr, pclsidProtocol, pdwResult, pszResult, pdwReserved))
    fun GetBindResult(pclsidProtocol: CValuesRef<*>?, pdwResult: CValuesRef<*>?, pszResult: CValuesRef<*>?, pdwReserved: CValuesRef<*>?): Int = memScoped { GetBindResult(pclsidProtocol?.getPointer(this), pdwResult?.getPointer(this), pszResult?.getPointer(this), pdwReserved?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9c0u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)
    }
}

interface IBindingImpl {
    fun Abort(): Int
    fun Suspend(): Int
    fun Resume(): Int
    fun SetPriority(nPriority: Int): Int
    fun GetPriority(pnPriority: COpaquePointer?): Int
    fun GetBindResult(pclsidProtocol: COpaquePointer?, pdwResult: COpaquePointer?, pszResult: COpaquePointer?, pdwReserved: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eac9c0u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79eac9c0u, 0xbaf9u, 0x11ceu, 0x8c8200aa004ba90buL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBindingImpl).Abort() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBindingImpl).Suspend() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBindingImpl).Resume() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IBindingImpl).SetPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBindingImpl).GetPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IBindingImpl).GetBindResult(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIBlockingLock_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBlockingLock_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IBlockingLock(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Lock(dwTimeout: UInt): Int = checkHresult(abiIBlockingLock_3(ptr, dwTimeout))
    fun Unlock(): Int = checkHresult(abiIBlockingLock_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30f3d47au, 0x6447u, 0x11d1u, 0x8e3c00c04fb9386duL)
    }
}

interface IBlockingLockImpl {
    fun Lock(dwTimeout: UInt): Int
    fun Unlock(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30f3d47au, 0x6447u, 0x11d1u, 0x8e3c00c04fb9386duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x30f3d47au, 0x6447u, 0x11d1u, 0x8e3c00c04fb9386duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IBlockingLockImpl).Lock(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBlockingLockImpl).Unlock() } },
            ))
        }
    }
}

private fun abiICallFactory_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class ICallFactory(ptr: COpaquePointer) : IUnknown(ptr) {
    fun CreateCall(riid: CPointer<*>?, pCtrlUnk: CPointer<*>?, riid2: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiICallFactory_3(ptr, riid, pCtrlUnk, riid2, ppv))
    fun CreateCall(riid: CValuesRef<*>?, pCtrlUnk: CValuesRef<*>?, riid2: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CreateCall(riid?.getPointer(this), pCtrlUnk?.getPointer(this), riid2?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c733a30u, 0x2a1cu, 0x11ceu, 0xade500aa0044773duL)
    }
}

interface ICallFactoryImpl {
    fun CreateCall(riid: COpaquePointer?, pCtrlUnk: COpaquePointer?, riid2: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c733a30u, 0x2a1cu, 0x11ceu, 0xade500aa0044773duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1c733a30u, 0x2a1cu, 0x11ceu, 0xade500aa0044773duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICallFactoryImpl).CreateCall(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiICancelMethodCalls_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICancelMethodCalls_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ICancelMethodCalls(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Cancel(ulSeconds: UInt): Int = checkHresult(abiICancelMethodCalls_3(ptr, ulSeconds))
    fun TestCancel(): Int = checkHresult(abiICancelMethodCalls_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface ICancelMethodCallsImpl {
    fun Cancel(ulSeconds: UInt): Int
    fun TestCancel(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x29u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICancelMethodCallsImpl).Cancel(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICancelMethodCallsImpl).TestCancel() } },
            ))
        }
    }
}

private fun abiICatInformation_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiICatInformation_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiICatInformation_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiICatInformation_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiICatInformation_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICatInformation_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ICatInformation(ptr: COpaquePointer) : IUnknown(ptr) {
    fun EnumCategories(lcid: UInt, ppenumCategoryInfo: CPointer<*>?): Int = checkHresult(abiICatInformation_3(ptr, lcid, ppenumCategoryInfo))
    fun EnumCategories(lcid: UInt, ppenumCategoryInfo: CValuesRef<*>?): Int = memScoped { EnumCategories(lcid, ppenumCategoryInfo?.getPointer(this)) }
    fun GetCategoryDesc(rcatid: CPointer<*>?, lcid: UInt, pszDesc: CPointer<*>?): Int = checkHresult(abiICatInformation_4(ptr, rcatid, lcid, pszDesc))
    fun GetCategoryDesc(rcatid: CValuesRef<*>?, lcid: UInt, pszDesc: CValuesRef<*>?): Int = memScoped { GetCategoryDesc(rcatid?.getPointer(this), lcid, pszDesc?.getPointer(this)) }
    fun EnumClassesOfCategories(cImplemented: UInt, rgcatidImpl: CPointer<*>?, cRequired: UInt, rgcatidReq: CPointer<*>?, ppenumClsid: CPointer<*>?): Int = checkHresult(abiICatInformation_5(ptr, cImplemented, rgcatidImpl, cRequired, rgcatidReq, ppenumClsid))
    fun EnumClassesOfCategories(cImplemented: UInt, rgcatidImpl: CValuesRef<*>?, cRequired: UInt, rgcatidReq: CValuesRef<*>?, ppenumClsid: CValuesRef<*>?): Int = memScoped { EnumClassesOfCategories(cImplemented, rgcatidImpl?.getPointer(this), cRequired, rgcatidReq?.getPointer(this), ppenumClsid?.getPointer(this)) }
    fun IsClassOfCategories(rclsid: CPointer<*>?, cImplemented: UInt, rgcatidImpl: CPointer<*>?, cRequired: UInt, rgcatidReq: CPointer<*>?): Int = checkHresult(abiICatInformation_6(ptr, rclsid, cImplemented, rgcatidImpl, cRequired, rgcatidReq))
    fun IsClassOfCategories(rclsid: CValuesRef<*>?, cImplemented: UInt, rgcatidImpl: CValuesRef<*>?, cRequired: UInt, rgcatidReq: CValuesRef<*>?): Int = memScoped { IsClassOfCategories(rclsid?.getPointer(this), cImplemented, rgcatidImpl?.getPointer(this), cRequired, rgcatidReq?.getPointer(this)) }
    fun EnumImplCategoriesOfClass(rclsid: CPointer<*>?, ppenumCatid: CPointer<*>?): Int = checkHresult(abiICatInformation_7(ptr, rclsid, ppenumCatid))
    fun EnumImplCategoriesOfClass(rclsid: CValuesRef<*>?, ppenumCatid: CValuesRef<*>?): Int = memScoped { EnumImplCategoriesOfClass(rclsid?.getPointer(this), ppenumCatid?.getPointer(this)) }
    fun EnumReqCategoriesOfClass(rclsid: CPointer<*>?, ppenumCatid: CPointer<*>?): Int = checkHresult(abiICatInformation_8(ptr, rclsid, ppenumCatid))
    fun EnumReqCategoriesOfClass(rclsid: CValuesRef<*>?, ppenumCatid: CValuesRef<*>?): Int = memScoped { EnumReqCategoriesOfClass(rclsid?.getPointer(this), ppenumCatid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e013u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface ICatInformationImpl {
    fun EnumCategories(lcid: UInt, ppenumCategoryInfo: COpaquePointer?): Int
    fun GetCategoryDesc(rcatid: COpaquePointer?, lcid: UInt, pszDesc: COpaquePointer?): Int
    fun EnumClassesOfCategories(cImplemented: UInt, rgcatidImpl: COpaquePointer?, cRequired: UInt, rgcatidReq: COpaquePointer?, ppenumClsid: COpaquePointer?): Int
    fun IsClassOfCategories(rclsid: COpaquePointer?, cImplemented: UInt, rgcatidImpl: COpaquePointer?, cRequired: UInt, rgcatidReq: COpaquePointer?): Int
    fun EnumImplCategoriesOfClass(rclsid: COpaquePointer?, ppenumCatid: COpaquePointer?): Int
    fun EnumReqCategoriesOfClass(rclsid: COpaquePointer?, ppenumCatid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e013u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2e013u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICatInformationImpl).EnumCategories(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICatInformationImpl).GetCategoryDesc(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICatInformationImpl).EnumClassesOfCategories(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ICatInformationImpl).IsClassOfCategories(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICatInformationImpl).EnumImplCategoriesOfClass(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICatInformationImpl).EnumReqCategoriesOfClass(a0, a1) } },
            ))
        }
    }
}

private fun abiICatRegister_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiICatRegister_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiICatRegister_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiICatRegister_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiICatRegister_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiICatRegister_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class ICatRegister(ptr: COpaquePointer) : IUnknown(ptr) {
    fun RegisterCategories(cCategories: UInt, rgCategoryInfo: CPointer<*>?): Int = checkHresult(abiICatRegister_3(ptr, cCategories, rgCategoryInfo))
    fun RegisterCategories(cCategories: UInt, rgCategoryInfo: CValuesRef<*>?): Int = memScoped { RegisterCategories(cCategories, rgCategoryInfo?.getPointer(this)) }
    fun UnRegisterCategories(cCategories: UInt, rgcatid: CPointer<*>?): Int = checkHresult(abiICatRegister_4(ptr, cCategories, rgcatid))
    fun UnRegisterCategories(cCategories: UInt, rgcatid: CValuesRef<*>?): Int = memScoped { UnRegisterCategories(cCategories, rgcatid?.getPointer(this)) }
    fun RegisterClassImplCategories(rclsid: CPointer<*>?, cCategories: UInt, rgcatid: CPointer<*>?): Int = checkHresult(abiICatRegister_5(ptr, rclsid, cCategories, rgcatid))
    fun RegisterClassImplCategories(rclsid: CValuesRef<*>?, cCategories: UInt, rgcatid: CValuesRef<*>?): Int = memScoped { RegisterClassImplCategories(rclsid?.getPointer(this), cCategories, rgcatid?.getPointer(this)) }
    fun UnRegisterClassImplCategories(rclsid: CPointer<*>?, cCategories: UInt, rgcatid: CPointer<*>?): Int = checkHresult(abiICatRegister_6(ptr, rclsid, cCategories, rgcatid))
    fun UnRegisterClassImplCategories(rclsid: CValuesRef<*>?, cCategories: UInt, rgcatid: CValuesRef<*>?): Int = memScoped { UnRegisterClassImplCategories(rclsid?.getPointer(this), cCategories, rgcatid?.getPointer(this)) }
    fun RegisterClassReqCategories(rclsid: CPointer<*>?, cCategories: UInt, rgcatid: CPointer<*>?): Int = checkHresult(abiICatRegister_7(ptr, rclsid, cCategories, rgcatid))
    fun RegisterClassReqCategories(rclsid: CValuesRef<*>?, cCategories: UInt, rgcatid: CValuesRef<*>?): Int = memScoped { RegisterClassReqCategories(rclsid?.getPointer(this), cCategories, rgcatid?.getPointer(this)) }
    fun UnRegisterClassReqCategories(rclsid: CPointer<*>?, cCategories: UInt, rgcatid: CPointer<*>?): Int = checkHresult(abiICatRegister_8(ptr, rclsid, cCategories, rgcatid))
    fun UnRegisterClassReqCategories(rclsid: CValuesRef<*>?, cCategories: UInt, rgcatid: CValuesRef<*>?): Int = memScoped { UnRegisterClassReqCategories(rclsid?.getPointer(this), cCategories, rgcatid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e012u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface ICatRegisterImpl {
    fun RegisterCategories(cCategories: UInt, rgCategoryInfo: COpaquePointer?): Int
    fun UnRegisterCategories(cCategories: UInt, rgcatid: COpaquePointer?): Int
    fun RegisterClassImplCategories(rclsid: COpaquePointer?, cCategories: UInt, rgcatid: COpaquePointer?): Int
    fun UnRegisterClassImplCategories(rclsid: COpaquePointer?, cCategories: UInt, rgcatid: COpaquePointer?): Int
    fun RegisterClassReqCategories(rclsid: COpaquePointer?, cCategories: UInt, rgcatid: COpaquePointer?): Int
    fun UnRegisterClassReqCategories(rclsid: COpaquePointer?, cCategories: UInt, rgcatid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e012u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2e012u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICatRegisterImpl).RegisterCategories(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICatRegisterImpl).UnRegisterCategories(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICatRegisterImpl).RegisterClassImplCategories(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICatRegisterImpl).UnRegisterClassImplCategories(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICatRegisterImpl).RegisterClassReqCategories(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICatRegisterImpl).UnRegisterClassReqCategories(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIChannelHook_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Unit = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIChannelHook_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Unit = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIChannelHook_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: Int): Unit = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Int) -> Unit>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), a4.toInt(), a5)

private fun abiIChannelHook_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: UInt): Unit = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Long, Int) -> Unit>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), a4.toInt())

private fun abiIChannelHook_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Unit = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Unit>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIChannelHook_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: Int): Unit = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Unit>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4)

open class IChannelHook(ptr: COpaquePointer) : IUnknown(ptr) {
    fun ClientGetSize(uExtent: CPointer<*>?, riid: CPointer<*>?, pDataSize: CPointer<*>?): Unit = abiIChannelHook_3(ptr, uExtent, riid, pDataSize)
    fun ClientGetSize(uExtent: CValuesRef<*>?, riid: CValuesRef<*>?, pDataSize: CValuesRef<*>?): Unit = memScoped { ClientGetSize(uExtent?.getPointer(this), riid?.getPointer(this), pDataSize?.getPointer(this)) }
    fun ClientFillBuffer(uExtent: CPointer<*>?, riid: CPointer<*>?, pDataSize: CPointer<*>?, pDataBuffer: CPointer<*>?): Unit = abiIChannelHook_4(ptr, uExtent, riid, pDataSize, pDataBuffer)
    fun ClientFillBuffer(uExtent: CValuesRef<*>?, riid: CValuesRef<*>?, pDataSize: CValuesRef<*>?, pDataBuffer: CValuesRef<*>?): Unit = memScoped { ClientFillBuffer(uExtent?.getPointer(this), riid?.getPointer(this), pDataSize?.getPointer(this), pDataBuffer?.getPointer(this)) }
    fun ClientNotify(uExtent: CPointer<*>?, riid: CPointer<*>?, cbDataSize: UInt, pDataBuffer: CPointer<*>?, lDataRep: UInt, hrFault: Int): Unit = abiIChannelHook_5(ptr, uExtent, riid, cbDataSize, pDataBuffer, lDataRep, hrFault)
    fun ClientNotify(uExtent: CValuesRef<*>?, riid: CValuesRef<*>?, cbDataSize: UInt, pDataBuffer: CValuesRef<*>?, lDataRep: UInt, hrFault: Int): Unit = memScoped { ClientNotify(uExtent?.getPointer(this), riid?.getPointer(this), cbDataSize, pDataBuffer?.getPointer(this), lDataRep, hrFault) }
    fun ServerNotify(uExtent: CPointer<*>?, riid: CPointer<*>?, cbDataSize: UInt, pDataBuffer: CPointer<*>?, lDataRep: UInt): Unit = abiIChannelHook_6(ptr, uExtent, riid, cbDataSize, pDataBuffer, lDataRep)
    fun ServerNotify(uExtent: CValuesRef<*>?, riid: CValuesRef<*>?, cbDataSize: UInt, pDataBuffer: CValuesRef<*>?, lDataRep: UInt): Unit = memScoped { ServerNotify(uExtent?.getPointer(this), riid?.getPointer(this), cbDataSize, pDataBuffer?.getPointer(this), lDataRep) }
    fun ServerGetSize(uExtent: CPointer<*>?, riid: CPointer<*>?, hrFault: Int, pDataSize: CPointer<*>?): Unit = abiIChannelHook_7(ptr, uExtent, riid, hrFault, pDataSize)
    fun ServerGetSize(uExtent: CValuesRef<*>?, riid: CValuesRef<*>?, hrFault: Int, pDataSize: CValuesRef<*>?): Unit = memScoped { ServerGetSize(uExtent?.getPointer(this), riid?.getPointer(this), hrFault, pDataSize?.getPointer(this)) }
    fun ServerFillBuffer(uExtent: CPointer<*>?, riid: CPointer<*>?, pDataSize: CPointer<*>?, pDataBuffer: CPointer<*>?, hrFault: Int): Unit = abiIChannelHook_8(ptr, uExtent, riid, pDataSize, pDataBuffer, hrFault)
    fun ServerFillBuffer(uExtent: CValuesRef<*>?, riid: CValuesRef<*>?, pDataSize: CValuesRef<*>?, pDataBuffer: CValuesRef<*>?, hrFault: Int): Unit = memScoped { ServerFillBuffer(uExtent?.getPointer(this), riid?.getPointer(this), pDataSize?.getPointer(this), pDataBuffer?.getPointer(this), hrFault) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1008c4a0u, 0x7613u, 0x11cfu, 0x9af10020af6e72f4uL)
    }
}

interface IChannelHookImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1008c4a0u, 0x7613u, 0x11cfu, 0x9af10020af6e72f4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1008c4a0u, 0x7613u, 0x11cfu, 0x9af10020af6e72f4uL)), listOf(
                null,
                null,
                null,
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIClassActivator_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4))

open class IClassActivator(ptr: COpaquePointer) : IUnknown(ptr) {
    fun GetClassObject(rclsid: CPointer<*>?, dwClassContext: UInt, locale: UInt, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIClassActivator_3(ptr, rclsid, dwClassContext, locale, riid, ppv))
    fun GetClassObject(rclsid: CValuesRef<*>?, dwClassContext: UInt, locale: UInt, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetClassObject(rclsid?.getPointer(this), dwClassContext, locale, riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x140u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IClassActivatorImpl {
    fun GetClassObject(rclsid: COpaquePointer?, dwClassContext: UInt, locale: UInt, riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x140u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x140u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IClassActivatorImpl).GetClassObject(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIClassFactory_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIClassFactory_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IClassFactory(ptr: COpaquePointer) : IUnknown(ptr) {
    fun CreateInstance(pUnkOuter: CPointer<*>?, riid: CPointer<*>?, ppvObject: CPointer<*>?): Int = checkHresult(abiIClassFactory_3(ptr, pUnkOuter, riid, ppvObject))
    fun CreateInstance(pUnkOuter: CValuesRef<*>?, riid: CValuesRef<*>?, ppvObject: CValuesRef<*>?): Int = memScoped { CreateInstance(pUnkOuter?.getPointer(this), riid?.getPointer(this), ppvObject?.getPointer(this)) }
    fun LockServer(fLock: Int): Int = checkHresult(abiIClassFactory_4(ptr, fLock))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IClassFactoryImpl {
    fun CreateInstance(pUnkOuter: COpaquePointer?, riid: COpaquePointer?, ppvObject: COpaquePointer?): Int
    fun LockServer(fLock: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IClassFactoryImpl).CreateInstance(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IClassFactoryImpl).LockServer(a0) } },
            ))
        }
    }
}

private fun abiIClientSecurity_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6), address(a7))

private fun abiIClientSecurity_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: UInt, a6: CPointer<*>?, a7: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), a4.toInt(), a5.toInt(), address(a6), a7.toInt())

private fun abiIClientSecurity_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IClientSecurity(ptr: COpaquePointer) : IUnknown(ptr) {
    fun QueryBlanket(pProxy: CPointer<*>?, pAuthnSvc: CPointer<*>?, pAuthzSvc: CPointer<*>?, pServerPrincName: CPointer<*>?, pAuthnLevel: CPointer<*>?, pImpLevel: CPointer<*>?, pAuthInfo: CPointer<*>?, pCapabilites: CPointer<*>?): Int = checkHresult(abiIClientSecurity_3(ptr, pProxy, pAuthnSvc, pAuthzSvc, pServerPrincName, pAuthnLevel, pImpLevel, pAuthInfo, pCapabilites))
    fun QueryBlanket(pProxy: CValuesRef<*>?, pAuthnSvc: CValuesRef<*>?, pAuthzSvc: CValuesRef<*>?, pServerPrincName: CValuesRef<*>?, pAuthnLevel: CValuesRef<*>?, pImpLevel: CValuesRef<*>?, pAuthInfo: CValuesRef<*>?, pCapabilites: CValuesRef<*>?): Int = memScoped { QueryBlanket(pProxy?.getPointer(this), pAuthnSvc?.getPointer(this), pAuthzSvc?.getPointer(this), pServerPrincName?.getPointer(this), pAuthnLevel?.getPointer(this), pImpLevel?.getPointer(this), pAuthInfo?.getPointer(this), pCapabilites?.getPointer(this)) }
    fun SetBlanket(pProxy: CPointer<*>?, dwAuthnSvc: UInt, dwAuthzSvc: UInt, pServerPrincName: CPointer<*>?, dwAuthnLevel: UInt, dwImpLevel: UInt, pAuthInfo: CPointer<*>?, dwCapabilities: UInt): Int = checkHresult(abiIClientSecurity_4(ptr, pProxy, dwAuthnSvc, dwAuthzSvc, pServerPrincName, dwAuthnLevel, dwImpLevel, pAuthInfo, dwCapabilities))
    fun SetBlanket(pProxy: CValuesRef<*>?, dwAuthnSvc: UInt, dwAuthzSvc: UInt, pServerPrincName: CValuesRef<*>?, dwAuthnLevel: UInt, dwImpLevel: UInt, pAuthInfo: CValuesRef<*>?, dwCapabilities: UInt): Int = memScoped { SetBlanket(pProxy?.getPointer(this), dwAuthnSvc, dwAuthzSvc, pServerPrincName?.getPointer(this), dwAuthnLevel, dwImpLevel, pAuthInfo?.getPointer(this), dwCapabilities) }
    fun CopyProxy(pProxy: CPointer<*>?, ppCopy: CPointer<*>?): Int = checkHresult(abiIClientSecurity_5(ptr, pProxy, ppCopy))
    fun CopyProxy(pProxy: CValuesRef<*>?, ppCopy: CValuesRef<*>?): Int = memScoped { CopyProxy(pProxy?.getPointer(this), ppCopy?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13du, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IClientSecurityImpl {
    fun QueryBlanket(pProxy: COpaquePointer?, pAuthnSvc: COpaquePointer?, pAuthzSvc: COpaquePointer?, pServerPrincName: COpaquePointer?, pAuthnLevel: COpaquePointer?, pImpLevel: COpaquePointer?, pAuthInfo: COpaquePointer?, pCapabilites: COpaquePointer?): Int
    fun SetBlanket(pProxy: COpaquePointer?, dwAuthnSvc: UInt, dwAuthzSvc: UInt, pServerPrincName: COpaquePointer?, dwAuthnLevel: UInt, dwImpLevel: UInt, pAuthInfo: COpaquePointer?, dwCapabilities: UInt): Int
    fun CopyProxy(pProxy: COpaquePointer?, ppCopy: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13du, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x13du, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IClientSecurityImpl).QueryBlanket(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: UInt, a6: COpaquePointer?, a7: UInt -> implemented(self) { (it as IClientSecurityImpl).SetBlanket(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IClientSecurityImpl).CopyProxy(a0, a1) } },
            ))
        }
    }
}

private fun abiIComThreadingInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIComThreadingInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIComThreadingInfo_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIComThreadingInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IComThreadingInfo(ptr: COpaquePointer) : IUnknown(ptr) {
    fun GetCurrentApartmentType(pAptType: CPointer<*>?): Int = checkHresult(abiIComThreadingInfo_3(ptr, pAptType))
    fun GetCurrentApartmentType(pAptType: CValuesRef<*>?): Int = memScoped { GetCurrentApartmentType(pAptType?.getPointer(this)) }
    fun GetCurrentThreadType(pThreadType: CPointer<*>?): Int = checkHresult(abiIComThreadingInfo_4(ptr, pThreadType))
    fun GetCurrentThreadType(pThreadType: CValuesRef<*>?): Int = memScoped { GetCurrentThreadType(pThreadType?.getPointer(this)) }
    fun GetCurrentLogicalThreadId(pguidLogicalThreadId: CPointer<*>?): Int = checkHresult(abiIComThreadingInfo_5(ptr, pguidLogicalThreadId))
    fun GetCurrentLogicalThreadId(pguidLogicalThreadId: CValuesRef<*>?): Int = memScoped { GetCurrentLogicalThreadId(pguidLogicalThreadId?.getPointer(this)) }
    fun SetCurrentLogicalThreadId(rguid: CPointer<*>?): Int = checkHresult(abiIComThreadingInfo_6(ptr, rguid))
    fun SetCurrentLogicalThreadId(rguid: CValuesRef<*>?): Int = memScoped { SetCurrentLogicalThreadId(rguid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ceu, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IComThreadingInfoImpl {
    fun GetCurrentApartmentType(pAptType: COpaquePointer?): Int
    fun GetCurrentThreadType(pThreadType: COpaquePointer?): Int
    fun GetCurrentLogicalThreadId(pguidLogicalThreadId: COpaquePointer?): Int
    fun SetCurrentLogicalThreadId(rguid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ceu, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1ceu, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComThreadingInfoImpl).GetCurrentApartmentType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComThreadingInfoImpl).GetCurrentThreadType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComThreadingInfoImpl).GetCurrentLogicalThreadId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComThreadingInfoImpl).SetCurrentLogicalThreadId(a0) } },
            ))
        }
    }
}

private fun abiIConnectionPoint_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectionPoint_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectionPoint_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIConnectionPoint_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIConnectionPoint_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IConnectionPoint(ptr: COpaquePointer) : IUnknown(ptr) {
    fun GetConnectionInterface(pIID: CPointer<*>?): Int = checkHresult(abiIConnectionPoint_3(ptr, pIID))
    fun GetConnectionInterface(pIID: CValuesRef<*>?): Int = memScoped { GetConnectionInterface(pIID?.getPointer(this)) }
    fun GetConnectionPointContainer(ppCPC: CPointer<*>?): Int = checkHresult(abiIConnectionPoint_4(ptr, ppCPC))
    fun GetConnectionPointContainer(ppCPC: CValuesRef<*>?): Int = memScoped { GetConnectionPointContainer(ppCPC?.getPointer(this)) }
    fun Advise(pUnkSink: CPointer<*>?, pdwCookie: CPointer<*>?): Int = checkHresult(abiIConnectionPoint_5(ptr, pUnkSink, pdwCookie))
    fun Advise(pUnkSink: CValuesRef<*>?, pdwCookie: CValuesRef<*>?): Int = memScoped { Advise(pUnkSink?.getPointer(this), pdwCookie?.getPointer(this)) }
    fun Unadvise(dwCookie: UInt): Int = checkHresult(abiIConnectionPoint_6(ptr, dwCookie))
    fun EnumConnections(ppEnum: CPointer<*>?): Int = checkHresult(abiIConnectionPoint_7(ptr, ppEnum))
    fun EnumConnections(ppEnum: CValuesRef<*>?): Int = memScoped { EnumConnections(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb196b286u, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)
    }
}

interface IConnectionPointImpl {
    fun GetConnectionInterface(pIID: COpaquePointer?): Int
    fun GetConnectionPointContainer(ppCPC: COpaquePointer?): Int
    fun Advise(pUnkSink: COpaquePointer?, pdwCookie: COpaquePointer?): Int
    fun Unadvise(dwCookie: UInt): Int
    fun EnumConnections(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb196b286u, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb196b286u, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConnectionPointImpl).GetConnectionInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConnectionPointImpl).GetConnectionPointContainer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IConnectionPointImpl).Advise(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IConnectionPointImpl).Unadvise(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConnectionPointImpl).EnumConnections(a0) } },
            ))
        }
    }
}

private fun abiIConnectionPointContainer_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectionPointContainer_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IConnectionPointContainer(ptr: COpaquePointer) : IUnknown(ptr) {
    fun EnumConnectionPoints(ppEnum: CPointer<*>?): Int = checkHresult(abiIConnectionPointContainer_3(ptr, ppEnum))
    fun EnumConnectionPoints(ppEnum: CValuesRef<*>?): Int = memScoped { EnumConnectionPoints(ppEnum?.getPointer(this)) }
    fun FindConnectionPoint(riid: CPointer<*>?, ppCP: CPointer<*>?): Int = checkHresult(abiIConnectionPointContainer_4(ptr, riid, ppCP))
    fun FindConnectionPoint(riid: CValuesRef<*>?, ppCP: CValuesRef<*>?): Int = memScoped { FindConnectionPoint(riid?.getPointer(this), ppCP?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb196b284u, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)
    }
}

interface IConnectionPointContainerImpl {
    fun EnumConnectionPoints(ppEnum: COpaquePointer?): Int
    fun FindConnectionPoint(riid: COpaquePointer?, ppCP: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb196b284u, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb196b284u, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConnectionPointContainerImpl).EnumConnectionPoints(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IConnectionPointContainerImpl).FindConnectionPoint(a0, a1) } },
            ))
        }
    }
}

private fun abiIContext_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIContext_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContext_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIContext_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IContext(ptr: COpaquePointer) : IUnknown(ptr) {
    fun SetProperty(rpolicyId: CPointer<*>?, flags: UInt, pUnk: CPointer<*>?): Int = checkHresult(abiIContext_3(ptr, rpolicyId, flags, pUnk))
    fun SetProperty(rpolicyId: CValuesRef<*>?, flags: UInt, pUnk: CValuesRef<*>?): Int = memScoped { SetProperty(rpolicyId?.getPointer(this), flags, pUnk?.getPointer(this)) }
    fun RemoveProperty(rPolicyId: CPointer<*>?): Int = checkHresult(abiIContext_4(ptr, rPolicyId))
    fun RemoveProperty(rPolicyId: CValuesRef<*>?): Int = memScoped { RemoveProperty(rPolicyId?.getPointer(this)) }
    fun GetProperty(rGuid: CPointer<*>?, pFlags: CPointer<*>?, ppUnk: CPointer<*>?): Int = checkHresult(abiIContext_5(ptr, rGuid, pFlags, ppUnk))
    fun GetProperty(rGuid: CValuesRef<*>?, pFlags: CValuesRef<*>?, ppUnk: CValuesRef<*>?): Int = memScoped { GetProperty(rGuid?.getPointer(this), pFlags?.getPointer(this), ppUnk?.getPointer(this)) }
    fun EnumContextProps(ppEnumContextProps: CPointer<*>?): Int = checkHresult(abiIContext_6(ptr, ppEnumContextProps))
    fun EnumContextProps(ppEnumContextProps: CValuesRef<*>?): Int = memScoped { EnumContextProps(ppEnumContextProps?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c0u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IContextImpl {
    fun SetProperty(rpolicyId: COpaquePointer?, flags: UInt, pUnk: COpaquePointer?): Int
    fun RemoveProperty(rPolicyId: COpaquePointer?): Int
    fun GetProperty(rGuid: COpaquePointer?, pFlags: COpaquePointer?, ppUnk: COpaquePointer?): Int
    fun EnumContextProps(ppEnumContextProps: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c0u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1c0u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IContextImpl).SetProperty(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContextImpl).RemoveProperty(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IContextImpl).GetProperty(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContextImpl).EnumContextProps(a0) } },
            ))
        }
    }
}

private fun abiIContextCallback_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, address(a4))

open class IContextCallback(ptr: COpaquePointer) : IUnknown(ptr) {
    fun ContextCallback(pfnCallback: CPointer<*>?, pParam: CPointer<*>?, riid: CPointer<*>?, iMethod: Int, pUnk: CPointer<*>?): Int = checkHresult(abiIContextCallback_3(ptr, pfnCallback, pParam, riid, iMethod, pUnk))
    fun ContextCallback(pfnCallback: CValuesRef<*>?, pParam: CValuesRef<*>?, riid: CValuesRef<*>?, iMethod: Int, pUnk: CValuesRef<*>?): Int = memScoped { ContextCallback(pfnCallback?.getPointer(this), pParam?.getPointer(this), riid?.getPointer(this), iMethod, pUnk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dau, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IContextCallbackImpl {
    fun ContextCallback(pfnCallback: COpaquePointer?, pParam: COpaquePointer?, riid: COpaquePointer?, iMethod: Int, pUnk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dau, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1dau, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IContextCallbackImpl).ContextCallback(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

class IDLDESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwReserved: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var wIDLFlags: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
}

typealias IDLFLAGS = UShort

const val IDLFLAG_NONE: UShort = 0u

const val IDLFLAG_FIN: UShort = 1u

const val IDLFLAG_FOUT: UShort = 2u

const val IDLFLAG_FLCID: UShort = 4u

const val IDLFLAG_FRETVAL: UShort = 8u

private fun abiIDataAdviseHolder_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIDataAdviseHolder_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDataAdviseHolder_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataAdviseHolder_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

open class IDataAdviseHolder(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Advise(pDataObject: CPointer<*>?, pFetc: CPointer<*>?, advf: UInt, pAdvise: CPointer<*>?, pdwConnection: CPointer<*>?): Int = checkHresult(abiIDataAdviseHolder_3(ptr, pDataObject, pFetc, advf, pAdvise, pdwConnection))
    fun Advise(pDataObject: CValuesRef<*>?, pFetc: CValuesRef<*>?, advf: UInt, pAdvise: CValuesRef<*>?, pdwConnection: CValuesRef<*>?): Int = memScoped { Advise(pDataObject?.getPointer(this), pFetc?.getPointer(this), advf, pAdvise?.getPointer(this), pdwConnection?.getPointer(this)) }
    fun Unadvise(dwConnection: UInt): Int = checkHresult(abiIDataAdviseHolder_4(ptr, dwConnection))
    fun EnumAdvise(ppenumAdvise: CPointer<*>?): Int = checkHresult(abiIDataAdviseHolder_5(ptr, ppenumAdvise))
    fun EnumAdvise(ppenumAdvise: CValuesRef<*>?): Int = memScoped { EnumAdvise(ppenumAdvise?.getPointer(this)) }
    fun SendOnDataChange(pDataObject: CPointer<*>?, dwReserved: UInt, advf: UInt): Int = checkHresult(abiIDataAdviseHolder_6(ptr, pDataObject, dwReserved, advf))
    fun SendOnDataChange(pDataObject: CValuesRef<*>?, dwReserved: UInt, advf: UInt): Int = memScoped { SendOnDataChange(pDataObject?.getPointer(this), dwReserved, advf) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x110u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IDataAdviseHolderImpl {
    fun Advise(pDataObject: COpaquePointer?, pFetc: COpaquePointer?, advf: UInt, pAdvise: COpaquePointer?, pdwConnection: COpaquePointer?): Int
    fun Unadvise(dwConnection: UInt): Int
    fun EnumAdvise(ppenumAdvise: COpaquePointer?): Int
    fun SendOnDataChange(pDataObject: COpaquePointer?, dwReserved: UInt, advf: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x110u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x110u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDataAdviseHolderImpl).Advise(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDataAdviseHolderImpl).Unadvise(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataAdviseHolderImpl).EnumAdvise(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as IDataAdviseHolderImpl).SendOnDataChange(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDataObject_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDataObject_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDataObject_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataObject_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDataObject_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIDataObject_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDataObject_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIDataObject_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDataObject_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDataObject(ptr: COpaquePointer) : IUnknown(ptr) {
    fun GetData(pformatetcIn: CPointer<*>?, pmedium: CPointer<*>?): Int = checkHresult(abiIDataObject_3(ptr, pformatetcIn, pmedium))
    fun GetData(pformatetcIn: CValuesRef<*>?, pmedium: CValuesRef<*>?): Int = memScoped { GetData(pformatetcIn?.getPointer(this), pmedium?.getPointer(this)) }
    fun GetDataHere(pformatetc: CPointer<*>?, pmedium: CPointer<*>?): Int = checkHresult(abiIDataObject_4(ptr, pformatetc, pmedium))
    fun GetDataHere(pformatetc: CValuesRef<*>?, pmedium: CValuesRef<*>?): Int = memScoped { GetDataHere(pformatetc?.getPointer(this), pmedium?.getPointer(this)) }
    fun QueryGetData(pformatetc: CPointer<*>?): Int = checkHresult(abiIDataObject_5(ptr, pformatetc))
    fun QueryGetData(pformatetc: CValuesRef<*>?): Int = memScoped { QueryGetData(pformatetc?.getPointer(this)) }
    fun GetCanonicalFormatEtc(pformatectIn: CPointer<*>?, pformatetcOut: CPointer<*>?): Int = checkHresult(abiIDataObject_6(ptr, pformatectIn, pformatetcOut))
    fun GetCanonicalFormatEtc(pformatectIn: CValuesRef<*>?, pformatetcOut: CValuesRef<*>?): Int = memScoped { GetCanonicalFormatEtc(pformatectIn?.getPointer(this), pformatetcOut?.getPointer(this)) }
    fun SetData(pformatetc: CPointer<*>?, pmedium: CPointer<*>?, fRelease: Int): Int = checkHresult(abiIDataObject_7(ptr, pformatetc, pmedium, fRelease))
    fun SetData(pformatetc: CValuesRef<*>?, pmedium: CValuesRef<*>?, fRelease: Int): Int = memScoped { SetData(pformatetc?.getPointer(this), pmedium?.getPointer(this), fRelease) }
    fun EnumFormatEtc(dwDirection: UInt, ppenumFormatEtc: CPointer<*>?): Int = checkHresult(abiIDataObject_8(ptr, dwDirection, ppenumFormatEtc))
    fun EnumFormatEtc(dwDirection: UInt, ppenumFormatEtc: CValuesRef<*>?): Int = memScoped { EnumFormatEtc(dwDirection, ppenumFormatEtc?.getPointer(this)) }
    fun DAdvise(pformatetc: CPointer<*>?, advf: UInt, pAdvSink: CPointer<*>?, pdwConnection: CPointer<*>?): Int = checkHresult(abiIDataObject_9(ptr, pformatetc, advf, pAdvSink, pdwConnection))
    fun DAdvise(pformatetc: CValuesRef<*>?, advf: UInt, pAdvSink: CValuesRef<*>?, pdwConnection: CValuesRef<*>?): Int = memScoped { DAdvise(pformatetc?.getPointer(this), advf, pAdvSink?.getPointer(this), pdwConnection?.getPointer(this)) }
    fun DUnadvise(dwConnection: UInt): Int = checkHresult(abiIDataObject_10(ptr, dwConnection))
    fun EnumDAdvise(ppenumAdvise: CPointer<*>?): Int = checkHresult(abiIDataObject_11(ptr, ppenumAdvise))
    fun EnumDAdvise(ppenumAdvise: CValuesRef<*>?): Int = memScoped { EnumDAdvise(ppenumAdvise?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10eu, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IDataObjectImpl {
    fun GetData(pformatetcIn: COpaquePointer?, pmedium: COpaquePointer?): Int
    fun GetDataHere(pformatetc: COpaquePointer?, pmedium: COpaquePointer?): Int
    fun QueryGetData(pformatetc: COpaquePointer?): Int
    fun GetCanonicalFormatEtc(pformatectIn: COpaquePointer?, pformatetcOut: COpaquePointer?): Int
    fun SetData(pformatetc: COpaquePointer?, pmedium: COpaquePointer?, fRelease: Int): Int
    fun EnumFormatEtc(dwDirection: UInt, ppenumFormatEtc: COpaquePointer?): Int
    fun DAdvise(pformatetc: COpaquePointer?, advf: UInt, pAdvSink: COpaquePointer?, pdwConnection: COpaquePointer?): Int
    fun DUnadvise(dwConnection: UInt): Int
    fun EnumDAdvise(ppenumAdvise: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10eu, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x10eu, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDataObjectImpl).GetData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDataObjectImpl).GetDataHere(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataObjectImpl).QueryGetData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDataObjectImpl).GetCanonicalFormatEtc(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IDataObjectImpl).SetData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDataObjectImpl).EnumFormatEtc(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDataObjectImpl).DAdvise(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDataObjectImpl).DUnadvise(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataObjectImpl).EnumDAdvise(a0) } },
            ))
        }
    }
}

private fun abiIDispatch_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDispatch_4(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIDispatch_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), address(a4))

private fun abiIDispatch_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: UInt, a3: UShort, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), a2.toInt(), a3.toInt(), address(a4), address(a5), address(a6), address(a7))

open class IDispatch(ptr: COpaquePointer) : IUnknown(ptr) {
    fun GetTypeInfoCount(pctinfo: CPointer<*>?): Int = checkHresult(abiIDispatch_3(ptr, pctinfo))
    fun GetTypeInfoCount(pctinfo: CValuesRef<*>?): Int = memScoped { GetTypeInfoCount(pctinfo?.getPointer(this)) }
    fun GetTypeInfo(iTInfo: UInt, lcid: UInt, ppTInfo: CPointer<*>?): Int = checkHresult(abiIDispatch_4(ptr, iTInfo, lcid, ppTInfo))
    fun GetTypeInfo(iTInfo: UInt, lcid: UInt, ppTInfo: CValuesRef<*>?): Int = memScoped { GetTypeInfo(iTInfo, lcid, ppTInfo?.getPointer(this)) }
    fun GetIDsOfNames(riid: CPointer<*>?, rgszNames: CPointer<*>?, cNames: UInt, lcid: UInt, rgDispId: CPointer<*>?): Int = checkHresult(abiIDispatch_5(ptr, riid, rgszNames, cNames, lcid, rgDispId))
    fun GetIDsOfNames(riid: CValuesRef<*>?, rgszNames: CValuesRef<*>?, cNames: UInt, lcid: UInt, rgDispId: CValuesRef<*>?): Int = memScoped { GetIDsOfNames(riid?.getPointer(this), rgszNames?.getPointer(this), cNames, lcid, rgDispId?.getPointer(this)) }
    fun Invoke(dispIdMember: Int, riid: CPointer<*>?, lcid: UInt, wFlags: UShort, pDispParams: CPointer<*>?, pVarResult: CPointer<*>?, pExcepInfo: CPointer<*>?, puArgErr: CPointer<*>?): Int = checkHresult(abiIDispatch_6(ptr, dispIdMember, riid, lcid, wFlags, pDispParams, pVarResult, pExcepInfo, puArgErr))
    fun Invoke(dispIdMember: Int, riid: CValuesRef<*>?, lcid: UInt, wFlags: UShort, pDispParams: CValuesRef<*>?, pVarResult: CValuesRef<*>?, pExcepInfo: CValuesRef<*>?, puArgErr: CValuesRef<*>?): Int = memScoped { Invoke(dispIdMember, riid?.getPointer(this), lcid, wFlags, pDispParams?.getPointer(this), pVarResult?.getPointer(this), pExcepInfo?.getPointer(this), puArgErr?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IDispatchImpl {
    fun GetTypeInfoCount(pctinfo: COpaquePointer?): Int
    fun GetTypeInfo(iTInfo: UInt, lcid: UInt, ppTInfo: COpaquePointer?): Int
    fun GetIDsOfNames(riid: COpaquePointer?, rgszNames: COpaquePointer?, cNames: UInt, lcid: UInt, rgDispId: COpaquePointer?): Int
    fun Invoke(dispIdMember: Int, riid: COpaquePointer?, lcid: UInt, wFlags: UShort, pDispParams: COpaquePointer?, pVarResult: COpaquePointer?, pExcepInfo: COpaquePointer?, puArgErr: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDispatchImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDispatchImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDispatchImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDispatchImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIEnumCATEGORYINFO_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumCATEGORYINFO_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumCATEGORYINFO_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumCATEGORYINFO_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumCATEGORYINFO(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumCATEGORYINFO_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumCATEGORYINFO_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumCATEGORYINFO_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIEnumCATEGORYINFO_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e011u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IEnumCATEGORYINFOImpl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e011u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2e011u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumCATEGORYINFOImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumCATEGORYINFOImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumCATEGORYINFOImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumCATEGORYINFOImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumConnectionPoints_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumConnectionPoints_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumConnectionPoints_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumConnectionPoints_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumConnectionPoints(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Next(cConnections: UInt, ppCP: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumConnectionPoints_3(ptr, cConnections, ppCP, pcFetched))
    fun Next(cConnections: UInt, ppCP: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(cConnections, ppCP?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Skip(cConnections: UInt): Int = checkHresult(abiIEnumConnectionPoints_4(ptr, cConnections))
    fun Reset(): Int = checkHresult(abiIEnumConnectionPoints_5(ptr))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumConnectionPoints_6(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb196b285u, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)
    }
}

interface IEnumConnectionPointsImpl {
    fun Next(cConnections: UInt, ppCP: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Skip(cConnections: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb196b285u, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb196b285u, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumConnectionPointsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumConnectionPointsImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumConnectionPointsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumConnectionPointsImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumConnections_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumConnections_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumConnections_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumConnections_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumConnections(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Next(cConnections: UInt, rgcd: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumConnections_3(ptr, cConnections, rgcd, pcFetched))
    fun Next(cConnections: UInt, rgcd: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(cConnections, rgcd?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Skip(cConnections: UInt): Int = checkHresult(abiIEnumConnections_4(ptr, cConnections))
    fun Reset(): Int = checkHresult(abiIEnumConnections_5(ptr))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumConnections_6(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb196b287u, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)
    }
}

interface IEnumConnectionsImpl {
    fun Next(cConnections: UInt, rgcd: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Skip(cConnections: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb196b287u, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb196b287u, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumConnectionsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumConnectionsImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumConnectionsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumConnectionsImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumContextProps_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumContextProps_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumContextProps_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumContextProps_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumContextProps_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumContextProps(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Next(celt: UInt, pContextProperties: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumContextProps_3(ptr, celt, pContextProperties, pceltFetched))
    fun Next(celt: UInt, pContextProperties: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, pContextProperties?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumContextProps_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumContextProps_5(ptr))
    fun Clone(ppEnumContextProps: CPointer<*>?): Int = checkHresult(abiIEnumContextProps_6(ptr, ppEnumContextProps))
    fun Clone(ppEnumContextProps: CValuesRef<*>?): Int = memScoped { Clone(ppEnumContextProps?.getPointer(this)) }
    fun Count(pcelt: CPointer<*>?): Int = checkHresult(abiIEnumContextProps_7(ptr, pcelt))
    fun Count(pcelt: CValuesRef<*>?): Int = memScoped { Count(pcelt?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c1u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IEnumContextPropsImpl {
    fun Next(celt: UInt, pContextProperties: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnumContextProps: COpaquePointer?): Int
    fun Count(pcelt: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c1u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1c1u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumContextPropsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumContextPropsImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumContextPropsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumContextPropsImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumContextPropsImpl).Count(a0) } },
            ))
        }
    }
}

private fun abiIEnumFORMATETC_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumFORMATETC_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumFORMATETC_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumFORMATETC_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumFORMATETC(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumFORMATETC_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumFORMATETC_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumFORMATETC_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIEnumFORMATETC_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x103u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IEnumFORMATETCImpl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x103u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x103u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumFORMATETCImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumFORMATETCImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumFORMATETCImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumFORMATETCImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumGUID_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumGUID_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumGUID_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumGUID_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumGUID(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumGUID_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumGUID_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumGUID_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIEnumGUID_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e000u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IEnumGUIDImpl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e000u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2e000u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumGUIDImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumGUIDImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumGUIDImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumGUIDImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumMoniker_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumMoniker_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumMoniker_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumMoniker_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumMoniker(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumMoniker_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumMoniker_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumMoniker_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIEnumMoniker_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x102u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IEnumMonikerImpl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x102u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x102u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumMonikerImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumMonikerImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumMonikerImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumMonikerImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumSTATDATA_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumSTATDATA_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumSTATDATA_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumSTATDATA_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumSTATDATA(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumSTATDATA_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumSTATDATA_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumSTATDATA_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIEnumSTATDATA_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x105u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IEnumSTATDATAImpl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x105u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x105u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumSTATDATAImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumSTATDATAImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumSTATDATAImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumSTATDATAImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumString_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumString_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumString_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumString_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumString(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumString_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumString_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumString_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIEnumString_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x101u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IEnumStringImpl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x101u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x101u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumStringImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumStringImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumStringImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumStringImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumUnknown_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumUnknown_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumUnknown_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumUnknown_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumUnknown(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumUnknown_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumUnknown_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumUnknown_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIEnumUnknown_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x100u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IEnumUnknownImpl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x100u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x100u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumUnknownImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumUnknownImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumUnknownImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumUnknownImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIErrorInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIErrorInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIErrorInfo_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIErrorInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIErrorInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IErrorInfo(ptr: COpaquePointer) : IUnknown(ptr) {
    fun GetGUID(pGUID: CPointer<*>?): Int = checkHresult(abiIErrorInfo_3(ptr, pGUID))
    fun GetGUID(pGUID: CValuesRef<*>?): Int = memScoped { GetGUID(pGUID?.getPointer(this)) }
    fun GetSource(pBstrSource: CPointer<*>?): Int = checkHresult(abiIErrorInfo_4(ptr, pBstrSource))
    fun GetSource(pBstrSource: CValuesRef<*>?): Int = memScoped { GetSource(pBstrSource?.getPointer(this)) }
    fun GetDescription(pBstrDescription: CPointer<*>?): Int = checkHresult(abiIErrorInfo_5(ptr, pBstrDescription))
    fun GetDescription(pBstrDescription: CValuesRef<*>?): Int = memScoped { GetDescription(pBstrDescription?.getPointer(this)) }
    fun GetHelpFile(pBstrHelpFile: CPointer<*>?): Int = checkHresult(abiIErrorInfo_6(ptr, pBstrHelpFile))
    fun GetHelpFile(pBstrHelpFile: CValuesRef<*>?): Int = memScoped { GetHelpFile(pBstrHelpFile?.getPointer(this)) }
    fun GetHelpContext(pdwHelpContext: CPointer<*>?): Int = checkHresult(abiIErrorInfo_7(ptr, pdwHelpContext))
    fun GetHelpContext(pdwHelpContext: CValuesRef<*>?): Int = memScoped { GetHelpContext(pdwHelpContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1cf2b120u, 0x547du, 0x101bu, 0x8e6508002b2bd119uL)
    }
}

interface IErrorInfoImpl {
    fun GetGUID(pGUID: COpaquePointer?): Int
    fun GetSource(pBstrSource: COpaquePointer?): Int
    fun GetDescription(pBstrDescription: COpaquePointer?): Int
    fun GetHelpFile(pBstrHelpFile: COpaquePointer?): Int
    fun GetHelpContext(pdwHelpContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1cf2b120u, 0x547du, 0x101bu, 0x8e6508002b2bd119uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1cf2b120u, 0x547du, 0x101bu, 0x8e6508002b2bd119uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IErrorInfoImpl).GetGUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IErrorInfoImpl).GetSource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IErrorInfoImpl).GetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IErrorInfoImpl).GetHelpFile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IErrorInfoImpl).GetHelpContext(a0) } },
            ))
        }
    }
}

private fun abiIErrorLog_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IErrorLog(ptr: COpaquePointer) : IUnknown(ptr) {
    fun AddError(pszPropName: CPointer<*>?, pExcepInfo: CPointer<*>?): Int = checkHresult(abiIErrorLog_3(ptr, pszPropName, pExcepInfo))
    fun AddError(pszPropName: CValuesRef<*>?, pExcepInfo: CValuesRef<*>?): Int = memScoped { AddError(pszPropName?.getPointer(this), pExcepInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3127ca40u, 0x446eu, 0x11ceu, 0x813500aa004bb851uL)
    }
}

interface IErrorLogImpl {
    fun AddError(pszPropName: COpaquePointer?, pExcepInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3127ca40u, 0x446eu, 0x11ceu, 0x813500aa004bb851uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3127ca40u, 0x446eu, 0x11ceu, 0x813500aa004bb851uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IErrorLogImpl).AddError(a0, a1) } },
            ))
        }
    }
}

private fun abiIExternalConnection_3(self: COpaquePointer?, a0: UInt, a1: UInt): UInt = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt()).toUInt()

private fun abiIExternalConnection_4(self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int): UInt = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2).toUInt()

open class IExternalConnection(ptr: COpaquePointer) : IUnknown(ptr) {
    fun AddConnection(extconn: UInt, reserved: UInt): UInt = abiIExternalConnection_3(ptr, extconn, reserved)
    fun ReleaseConnection(extconn: UInt, reserved: UInt, fLastReleaseCloses: Int): UInt = abiIExternalConnection_4(ptr, extconn, reserved, fLastReleaseCloses)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IExternalConnectionImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x19u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                null,
                null,
            ))
        }
    }
}

open class IFastRundown(ptr: COpaquePointer) : IUnknown(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IFastRundownImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x40u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
            ))
        }
    }
}

private fun abiIForegroundTransfer_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IForegroundTransfer(ptr: COpaquePointer) : IUnknown(ptr) {
    fun AllowForegroundTransfer(lpvReserved: CPointer<*>?): Int = checkHresult(abiIForegroundTransfer_3(ptr, lpvReserved))
    fun AllowForegroundTransfer(lpvReserved: CValuesRef<*>?): Int = memScoped { AllowForegroundTransfer(lpvReserved?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x145u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IForegroundTransferImpl {
    fun AllowForegroundTransfer(lpvReserved: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x145u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x145u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IForegroundTransferImpl).AllowForegroundTransfer(a0) } },
            ))
        }
    }
}

private fun abiIGlobalInterfaceTable_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIGlobalInterfaceTable_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGlobalInterfaceTable_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IGlobalInterfaceTable(ptr: COpaquePointer) : IUnknown(ptr) {
    fun RegisterInterfaceInGlobal(pUnk: CPointer<*>?, riid: CPointer<*>?, pdwCookie: CPointer<*>?): Int = checkHresult(abiIGlobalInterfaceTable_3(ptr, pUnk, riid, pdwCookie))
    fun RegisterInterfaceInGlobal(pUnk: CValuesRef<*>?, riid: CValuesRef<*>?, pdwCookie: CValuesRef<*>?): Int = memScoped { RegisterInterfaceInGlobal(pUnk?.getPointer(this), riid?.getPointer(this), pdwCookie?.getPointer(this)) }
    fun RevokeInterfaceFromGlobal(dwCookie: UInt): Int = checkHresult(abiIGlobalInterfaceTable_4(ptr, dwCookie))
    fun GetInterfaceFromGlobal(dwCookie: UInt, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIGlobalInterfaceTable_5(ptr, dwCookie, riid, ppv))
    fun GetInterfaceFromGlobal(dwCookie: UInt, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetInterfaceFromGlobal(dwCookie, riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x146u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IGlobalInterfaceTableImpl {
    fun RegisterInterfaceInGlobal(pUnk: COpaquePointer?, riid: COpaquePointer?, pdwCookie: COpaquePointer?): Int
    fun RevokeInterfaceFromGlobal(dwCookie: UInt): Int
    fun GetInterfaceFromGlobal(dwCookie: UInt, riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x146u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x146u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IGlobalInterfaceTableImpl).RegisterInterfaceInGlobal(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IGlobalInterfaceTableImpl).RevokeInterfaceFromGlobal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IGlobalInterfaceTableImpl).GetInterfaceFromGlobal(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIGlobalOptions_3(self: COpaquePointer?, a0: Int, a1: ULong): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, a1.toLong())

private fun abiIGlobalOptions_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IGlobalOptions(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Set(dwProperty: Int, dwValue: ULong): Int = checkHresult(abiIGlobalOptions_3(ptr, dwProperty, dwValue))
    fun Query(dwProperty: Int, pdwValue: CPointer<*>?): Int = checkHresult(abiIGlobalOptions_4(ptr, dwProperty, pdwValue))
    fun Query(dwProperty: Int, pdwValue: CValuesRef<*>?): Int = memScoped { Query(dwProperty, pdwValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x15bu, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IGlobalOptionsImpl {
    fun Set(dwProperty: Int, dwValue: ULong): Int
    fun Query(dwProperty: Int, pdwValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x15bu, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x15bu, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: ULong -> implemented(self) { (it as IGlobalOptionsImpl).Set(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IGlobalOptionsImpl).Query(a0, a1) } },
            ))
        }
    }
}

private fun abiIInitializeSpy_3(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIInitializeSpy_4(self: COpaquePointer?, a0: Int, a1: UInt, a2: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt(), a2.toInt())

private fun abiIInitializeSpy_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInitializeSpy_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IInitializeSpy(ptr: COpaquePointer) : IUnknown(ptr) {
    fun PreInitialize(dwCoInit: UInt, dwCurThreadAptRefs: UInt): Int = checkHresult(abiIInitializeSpy_3(ptr, dwCoInit, dwCurThreadAptRefs))
    fun PostInitialize(hrCoInit: Int, dwCoInit: UInt, dwNewThreadAptRefs: UInt): Int = checkHresult(abiIInitializeSpy_4(ptr, hrCoInit, dwCoInit, dwNewThreadAptRefs))
    fun PreUninitialize(dwCurThreadAptRefs: UInt): Int = checkHresult(abiIInitializeSpy_5(ptr, dwCurThreadAptRefs))
    fun PostUninitialize(dwNewThreadAptRefs: UInt): Int = checkHresult(abiIInitializeSpy_6(ptr, dwNewThreadAptRefs))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x34u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IInitializeSpyImpl {
    fun PreInitialize(dwCoInit: UInt, dwCurThreadAptRefs: UInt): Int
    fun PostInitialize(hrCoInit: Int, dwCoInit: UInt, dwNewThreadAptRefs: UInt): Int
    fun PreUninitialize(dwCurThreadAptRefs: UInt): Int
    fun PostUninitialize(dwNewThreadAptRefs: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x34u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x34u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IInitializeSpyImpl).PreInitialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: UInt -> implemented(self) { (it as IInitializeSpyImpl).PostInitialize(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IInitializeSpyImpl).PreUninitialize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IInitializeSpyImpl).PostUninitialize(a0) } },
            ))
        }
    }
}

private fun abiIInternalUnknown_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IInternalUnknown(ptr: COpaquePointer) : IUnknown(ptr) {
    fun QueryInternalInterface(riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIInternalUnknown_3(ptr, riid, ppv))
    fun QueryInternalInterface(riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { QueryInternalInterface(riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x21u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IInternalUnknownImpl {
    fun QueryInternalInterface(riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x21u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x21u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IInternalUnknownImpl).QueryInternalInterface(a0, a1) } },
            ))
        }
    }
}

typealias IMPLTYPEFLAGS = Int

const val IMPLTYPEFLAG_FDEFAULT: Int = 1

const val IMPLTYPEFLAG_FSOURCE: Int = 2

const val IMPLTYPEFLAG_FRESTRICTED: Int = 4

const val IMPLTYPEFLAG_FDEFAULTVTABLE: Int = 8

private fun abiIMachineGlobalObjectTable_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIMachineGlobalObjectTable_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIMachineGlobalObjectTable_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMachineGlobalObjectTable(ptr: COpaquePointer) : IUnknown(ptr) {
    fun RegisterObject(clsid: CPointer<*>?, identifier: CPointer<*>?, `object`: CPointer<*>?, token: CPointer<*>?): Int = checkHresult(abiIMachineGlobalObjectTable_3(ptr, clsid, identifier, `object`, token))
    fun RegisterObject(clsid: CValuesRef<*>?, identifier: CValuesRef<*>?, `object`: CValuesRef<*>?, token: CValuesRef<*>?): Int = memScoped { RegisterObject(clsid?.getPointer(this), identifier?.getPointer(this), `object`?.getPointer(this), token?.getPointer(this)) }
    fun GetObject(clsid: CPointer<*>?, identifier: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIMachineGlobalObjectTable_4(ptr, clsid, identifier, riid, ppv))
    fun GetObject(clsid: CValuesRef<*>?, identifier: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetObject(clsid?.getPointer(this), identifier?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }
    fun RevokeObject(token: CPointer<*>?): Int = checkHresult(abiIMachineGlobalObjectTable_5(ptr, token))
    fun RevokeObject(token: CValuesRef<*>?): Int = memScoped { RevokeObject(token?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x26d709acu, 0xf70bu, 0x4421u, 0xa96fd2878fafb00duL)
    }
}

interface IMachineGlobalObjectTableImpl {
    fun RegisterObject(clsid: COpaquePointer?, identifier: COpaquePointer?, `object`: COpaquePointer?, token: COpaquePointer?): Int
    fun GetObject(clsid: COpaquePointer?, identifier: COpaquePointer?, riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun RevokeObject(token: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x26d709acu, 0xf70bu, 0x4421u, 0xa96fd2878fafb00duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x26d709acu, 0xf70bu, 0x4421u, 0xa96fd2878fafb00duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMachineGlobalObjectTableImpl).RegisterObject(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMachineGlobalObjectTableImpl).GetObject(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMachineGlobalObjectTableImpl).RevokeObject(a0) } },
            ))
        }
    }
}

private fun abiIMalloc_3(self: COpaquePointer?, a0: ULong): COpaquePointer? = method(self, 3).toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(self), a0.toLong()).toCPointer<COpaque>()

private fun abiIMalloc_4(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong): COpaquePointer? = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(self), address(a0), a1.toLong()).toCPointer<COpaque>()

private fun abiIMalloc_5(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 5).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIMalloc_6(self: COpaquePointer?, a0: CPointer<*>?): ULong = method(self, 6).toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(self), address(a0)).toULong()

private fun abiIMalloc_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMalloc_8(self: COpaquePointer?): Unit = method(self, 8).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

open class IMalloc(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Alloc(cb: ULong): COpaquePointer? = abiIMalloc_3(ptr, cb)
    fun Realloc(pv: CPointer<*>?, cb: ULong): COpaquePointer? = abiIMalloc_4(ptr, pv, cb)
    fun Realloc(pv: CValuesRef<*>?, cb: ULong): COpaquePointer? = memScoped { Realloc(pv?.getPointer(this), cb) }
    fun Free(pv: CPointer<*>?): Unit = abiIMalloc_5(ptr, pv)
    fun Free(pv: CValuesRef<*>?): Unit = memScoped { Free(pv?.getPointer(this)) }
    fun GetSize(pv: CPointer<*>?): ULong = abiIMalloc_6(ptr, pv)
    fun GetSize(pv: CValuesRef<*>?): ULong = memScoped { GetSize(pv?.getPointer(this)) }
    fun DidAlloc(pv: CPointer<*>?): Int = abiIMalloc_7(ptr, pv)
    fun DidAlloc(pv: CValuesRef<*>?): Int = memScoped { DidAlloc(pv?.getPointer(this)) }
    fun HeapMinimize(): Unit = abiIMalloc_8(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IMallocImpl {
    fun DidAlloc(pv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMallocImpl).DidAlloc(a0) } },
                null,
            ))
        }
    }
}

private fun abiIMallocSpy_3(self: COpaquePointer?, a0: ULong): ULong = method(self, 3).toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(self), a0.toLong()).toULong()

private fun abiIMallocSpy_4(self: COpaquePointer?, a0: CPointer<*>?): COpaquePointer? = method(self, 4).toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(self), address(a0)).toCPointer<COpaque>()

private fun abiIMallocSpy_5(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): COpaquePointer? = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(self), address(a0), a1).toCPointer<COpaque>()

private fun abiIMallocSpy_6(self: COpaquePointer?, a0: Int): Unit = method(self, 6).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiIMallocSpy_7(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: CPointer<*>?, a3: Int): ULong = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Long>>()!!(address(self), address(a0), a1.toLong(), address(a2), a3).toULong()

private fun abiIMallocSpy_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): COpaquePointer? = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(self), address(a0), a1).toCPointer<COpaque>()

private fun abiIMallocSpy_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): COpaquePointer? = method(self, 9).toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(self), address(a0), a1).toCPointer<COpaque>()

private fun abiIMallocSpy_10(self: COpaquePointer?, a0: ULong, a1: Int): ULong = method(self, 10).toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(self), a0.toLong(), a1).toULong()

private fun abiIMallocSpy_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): COpaquePointer? = method(self, 11).toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(self), address(a0), a1).toCPointer<COpaque>()

private fun abiIMallocSpy_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIMallocSpy_13(self: COpaquePointer?): Unit = method(self, 13).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIMallocSpy_14(self: COpaquePointer?): Unit = method(self, 14).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

open class IMallocSpy(ptr: COpaquePointer) : IUnknown(ptr) {
    fun PreAlloc(cbRequest: ULong): ULong = abiIMallocSpy_3(ptr, cbRequest)
    fun PostAlloc(pActual: CPointer<*>?): COpaquePointer? = abiIMallocSpy_4(ptr, pActual)
    fun PostAlloc(pActual: CValuesRef<*>?): COpaquePointer? = memScoped { PostAlloc(pActual?.getPointer(this)) }
    fun PreFree(pRequest: CPointer<*>?, fSpyed: Int): COpaquePointer? = abiIMallocSpy_5(ptr, pRequest, fSpyed)
    fun PreFree(pRequest: CValuesRef<*>?, fSpyed: Int): COpaquePointer? = memScoped { PreFree(pRequest?.getPointer(this), fSpyed) }
    fun PostFree(fSpyed: Int): Unit = abiIMallocSpy_6(ptr, fSpyed)
    fun PreRealloc(pRequest: CPointer<*>?, cbRequest: ULong, ppNewRequest: CPointer<*>?, fSpyed: Int): ULong = abiIMallocSpy_7(ptr, pRequest, cbRequest, ppNewRequest, fSpyed)
    fun PreRealloc(pRequest: CValuesRef<*>?, cbRequest: ULong, ppNewRequest: CValuesRef<*>?, fSpyed: Int): ULong = memScoped { PreRealloc(pRequest?.getPointer(this), cbRequest, ppNewRequest?.getPointer(this), fSpyed) }
    fun PostRealloc(pActual: CPointer<*>?, fSpyed: Int): COpaquePointer? = abiIMallocSpy_8(ptr, pActual, fSpyed)
    fun PostRealloc(pActual: CValuesRef<*>?, fSpyed: Int): COpaquePointer? = memScoped { PostRealloc(pActual?.getPointer(this), fSpyed) }
    fun PreGetSize(pRequest: CPointer<*>?, fSpyed: Int): COpaquePointer? = abiIMallocSpy_9(ptr, pRequest, fSpyed)
    fun PreGetSize(pRequest: CValuesRef<*>?, fSpyed: Int): COpaquePointer? = memScoped { PreGetSize(pRequest?.getPointer(this), fSpyed) }
    fun PostGetSize(cbActual: ULong, fSpyed: Int): ULong = abiIMallocSpy_10(ptr, cbActual, fSpyed)
    fun PreDidAlloc(pRequest: CPointer<*>?, fSpyed: Int): COpaquePointer? = abiIMallocSpy_11(ptr, pRequest, fSpyed)
    fun PreDidAlloc(pRequest: CValuesRef<*>?, fSpyed: Int): COpaquePointer? = memScoped { PreDidAlloc(pRequest?.getPointer(this), fSpyed) }
    fun PostDidAlloc(pRequest: CPointer<*>?, fSpyed: Int, fActual: Int): Int = abiIMallocSpy_12(ptr, pRequest, fSpyed, fActual)
    fun PostDidAlloc(pRequest: CValuesRef<*>?, fSpyed: Int, fActual: Int): Int = memScoped { PostDidAlloc(pRequest?.getPointer(this), fSpyed, fActual) }
    fun PreHeapMinimize(): Unit = abiIMallocSpy_13(ptr)
    fun PostHeapMinimize(): Unit = abiIMallocSpy_14(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1du, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IMallocSpyImpl {
    fun PostDidAlloc(pRequest: COpaquePointer?, fSpyed: Int, fActual: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1du, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1du, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as IMallocSpyImpl).PostDidAlloc(a0, a1, a2) } },
                null,
                null,
            ))
        }
    }
}

private fun abiIMoniker_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIMoniker_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIMoniker_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIMoniker_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIMoniker_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMoniker_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMoniker_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMoniker_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMoniker_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMoniker_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMoniker_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMoniker_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMoniker_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMoniker_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIMoniker_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMoniker(ptr: COpaquePointer) : IPersistStream(ptr) {
    fun BindToObject(pbc: CPointer<*>?, pmkToLeft: CPointer<*>?, riidResult: CPointer<*>?, ppvResult: CPointer<*>?): Int = checkHresult(abiIMoniker_8(ptr, pbc, pmkToLeft, riidResult, ppvResult))
    fun BindToObject(pbc: CValuesRef<*>?, pmkToLeft: CValuesRef<*>?, riidResult: CValuesRef<*>?, ppvResult: CValuesRef<*>?): Int = memScoped { BindToObject(pbc?.getPointer(this), pmkToLeft?.getPointer(this), riidResult?.getPointer(this), ppvResult?.getPointer(this)) }
    fun BindToStorage(pbc: CPointer<*>?, pmkToLeft: CPointer<*>?, riid: CPointer<*>?, ppvObj: CPointer<*>?): Int = checkHresult(abiIMoniker_9(ptr, pbc, pmkToLeft, riid, ppvObj))
    fun BindToStorage(pbc: CValuesRef<*>?, pmkToLeft: CValuesRef<*>?, riid: CValuesRef<*>?, ppvObj: CValuesRef<*>?): Int = memScoped { BindToStorage(pbc?.getPointer(this), pmkToLeft?.getPointer(this), riid?.getPointer(this), ppvObj?.getPointer(this)) }
    fun Reduce(pbc: CPointer<*>?, dwReduceHowFar: UInt, ppmkToLeft: CPointer<*>?, ppmkReduced: CPointer<*>?): Int = checkHresult(abiIMoniker_10(ptr, pbc, dwReduceHowFar, ppmkToLeft, ppmkReduced))
    fun Reduce(pbc: CValuesRef<*>?, dwReduceHowFar: UInt, ppmkToLeft: CValuesRef<*>?, ppmkReduced: CValuesRef<*>?): Int = memScoped { Reduce(pbc?.getPointer(this), dwReduceHowFar, ppmkToLeft?.getPointer(this), ppmkReduced?.getPointer(this)) }
    fun ComposeWith(pmkRight: CPointer<*>?, fOnlyIfNotGeneric: Int, ppmkComposite: CPointer<*>?): Int = checkHresult(abiIMoniker_11(ptr, pmkRight, fOnlyIfNotGeneric, ppmkComposite))
    fun ComposeWith(pmkRight: CValuesRef<*>?, fOnlyIfNotGeneric: Int, ppmkComposite: CValuesRef<*>?): Int = memScoped { ComposeWith(pmkRight?.getPointer(this), fOnlyIfNotGeneric, ppmkComposite?.getPointer(this)) }
    fun Enum(fForward: Int, ppenumMoniker: CPointer<*>?): Int = checkHresult(abiIMoniker_12(ptr, fForward, ppenumMoniker))
    fun Enum(fForward: Int, ppenumMoniker: CValuesRef<*>?): Int = memScoped { Enum(fForward, ppenumMoniker?.getPointer(this)) }
    fun IsEqual(pmkOtherMoniker: CPointer<*>?): Int = checkHresult(abiIMoniker_13(ptr, pmkOtherMoniker))
    fun IsEqual(pmkOtherMoniker: CValuesRef<*>?): Int = memScoped { IsEqual(pmkOtherMoniker?.getPointer(this)) }
    fun Hash(pdwHash: CPointer<*>?): Int = checkHresult(abiIMoniker_14(ptr, pdwHash))
    fun Hash(pdwHash: CValuesRef<*>?): Int = memScoped { Hash(pdwHash?.getPointer(this)) }
    fun IsRunning(pbc: CPointer<*>?, pmkToLeft: CPointer<*>?, pmkNewlyRunning: CPointer<*>?): Int = checkHresult(abiIMoniker_15(ptr, pbc, pmkToLeft, pmkNewlyRunning))
    fun IsRunning(pbc: CValuesRef<*>?, pmkToLeft: CValuesRef<*>?, pmkNewlyRunning: CValuesRef<*>?): Int = memScoped { IsRunning(pbc?.getPointer(this), pmkToLeft?.getPointer(this), pmkNewlyRunning?.getPointer(this)) }
    fun GetTimeOfLastChange(pbc: CPointer<*>?, pmkToLeft: CPointer<*>?, pFileTime: CPointer<*>?): Int = checkHresult(abiIMoniker_16(ptr, pbc, pmkToLeft, pFileTime))
    fun GetTimeOfLastChange(pbc: CValuesRef<*>?, pmkToLeft: CValuesRef<*>?, pFileTime: CValuesRef<*>?): Int = memScoped { GetTimeOfLastChange(pbc?.getPointer(this), pmkToLeft?.getPointer(this), pFileTime?.getPointer(this)) }
    fun Inverse(ppmk: CPointer<*>?): Int = checkHresult(abiIMoniker_17(ptr, ppmk))
    fun Inverse(ppmk: CValuesRef<*>?): Int = memScoped { Inverse(ppmk?.getPointer(this)) }
    fun CommonPrefixWith(pmkOther: CPointer<*>?, ppmkPrefix: CPointer<*>?): Int = checkHresult(abiIMoniker_18(ptr, pmkOther, ppmkPrefix))
    fun CommonPrefixWith(pmkOther: CValuesRef<*>?, ppmkPrefix: CValuesRef<*>?): Int = memScoped { CommonPrefixWith(pmkOther?.getPointer(this), ppmkPrefix?.getPointer(this)) }
    fun RelativePathTo(pmkOther: CPointer<*>?, ppmkRelPath: CPointer<*>?): Int = checkHresult(abiIMoniker_19(ptr, pmkOther, ppmkRelPath))
    fun RelativePathTo(pmkOther: CValuesRef<*>?, ppmkRelPath: CValuesRef<*>?): Int = memScoped { RelativePathTo(pmkOther?.getPointer(this), ppmkRelPath?.getPointer(this)) }
    fun GetDisplayName(pbc: CPointer<*>?, pmkToLeft: CPointer<*>?, ppszDisplayName: CPointer<*>?): Int = checkHresult(abiIMoniker_20(ptr, pbc, pmkToLeft, ppszDisplayName))
    fun GetDisplayName(pbc: CValuesRef<*>?, pmkToLeft: CValuesRef<*>?, ppszDisplayName: CValuesRef<*>?): Int = memScoped { GetDisplayName(pbc?.getPointer(this), pmkToLeft?.getPointer(this), ppszDisplayName?.getPointer(this)) }
    fun ParseDisplayName(pbc: CPointer<*>?, pmkToLeft: CPointer<*>?, pszDisplayName: CPointer<*>?, pchEaten: CPointer<*>?, ppmkOut: CPointer<*>?): Int = checkHresult(abiIMoniker_21(ptr, pbc, pmkToLeft, pszDisplayName, pchEaten, ppmkOut))
    fun ParseDisplayName(pbc: CValuesRef<*>?, pmkToLeft: CValuesRef<*>?, pszDisplayName: CValuesRef<*>?, pchEaten: CValuesRef<*>?, ppmkOut: CValuesRef<*>?): Int = memScoped { ParseDisplayName(pbc?.getPointer(this), pmkToLeft?.getPointer(this), pszDisplayName?.getPointer(this), pchEaten?.getPointer(this), ppmkOut?.getPointer(this)) }
    fun IsSystemMoniker(pdwMksys: CPointer<*>?): Int = checkHresult(abiIMoniker_22(ptr, pdwMksys))
    fun IsSystemMoniker(pdwMksys: CValuesRef<*>?): Int = memScoped { IsSystemMoniker(pdwMksys?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfu, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IMonikerImpl : IPersistStreamImpl {
    fun BindToObject(pbc: COpaquePointer?, pmkToLeft: COpaquePointer?, riidResult: COpaquePointer?, ppvResult: COpaquePointer?): Int
    fun BindToStorage(pbc: COpaquePointer?, pmkToLeft: COpaquePointer?, riid: COpaquePointer?, ppvObj: COpaquePointer?): Int
    fun Reduce(pbc: COpaquePointer?, dwReduceHowFar: UInt, ppmkToLeft: COpaquePointer?, ppmkReduced: COpaquePointer?): Int
    fun ComposeWith(pmkRight: COpaquePointer?, fOnlyIfNotGeneric: Int, ppmkComposite: COpaquePointer?): Int
    fun Enum(fForward: Int, ppenumMoniker: COpaquePointer?): Int
    fun IsEqual(pmkOtherMoniker: COpaquePointer?): Int
    fun Hash(pdwHash: COpaquePointer?): Int
    fun IsRunning(pbc: COpaquePointer?, pmkToLeft: COpaquePointer?, pmkNewlyRunning: COpaquePointer?): Int
    fun GetTimeOfLastChange(pbc: COpaquePointer?, pmkToLeft: COpaquePointer?, pFileTime: COpaquePointer?): Int
    fun Inverse(ppmk: COpaquePointer?): Int
    fun CommonPrefixWith(pmkOther: COpaquePointer?, ppmkPrefix: COpaquePointer?): Int
    fun RelativePathTo(pmkOther: COpaquePointer?, ppmkRelPath: COpaquePointer?): Int
    fun GetDisplayName(pbc: COpaquePointer?, pmkToLeft: COpaquePointer?, ppszDisplayName: COpaquePointer?): Int
    fun ParseDisplayName(pbc: COpaquePointer?, pmkToLeft: COpaquePointer?, pszDisplayName: COpaquePointer?, pchEaten: COpaquePointer?, ppmkOut: COpaquePointer?): Int
    fun IsSystemMoniker(pdwMksys: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfu, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfu, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0x109u, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0x10cu, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonikerImpl).GetClassID(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMonikerImpl).IsDirty() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonikerImpl).Load(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IMonikerImpl).Save(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonikerImpl).GetSizeMax(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMonikerImpl).BindToObject(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMonikerImpl).BindToStorage(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMonikerImpl).Reduce(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IMonikerImpl).ComposeWith(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IMonikerImpl).Enum(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonikerImpl).IsEqual(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonikerImpl).Hash(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMonikerImpl).IsRunning(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMonikerImpl).GetTimeOfLastChange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonikerImpl).Inverse(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMonikerImpl).CommonPrefixWith(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMonikerImpl).RelativePathTo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMonikerImpl).GetDisplayName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMonikerImpl).ParseDisplayName(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonikerImpl).IsSystemMoniker(a0) } },
            ))
        }
    }
}

private fun abiIMultiQI_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IMultiQI(ptr: COpaquePointer) : IUnknown(ptr) {
    fun QueryMultipleInterfaces(cMQIs: UInt, pMQIs: CPointer<*>?): Int = checkHresult(abiIMultiQI_3(ptr, cMQIs, pMQIs))
    fun QueryMultipleInterfaces(cMQIs: UInt, pMQIs: CValuesRef<*>?): Int = memScoped { QueryMultipleInterfaces(cMQIs, pMQIs?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IMultiQIImpl {
    fun QueryMultipleInterfaces(cMQIs: UInt, pMQIs: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x20u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMultiQIImpl).QueryMultipleInterfaces(a0, a1) } },
            ))
        }
    }
}

class INTERFACEINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pUnk: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val iid: GUID get() = memberAt(8L)
    var wMethod: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
}

typealias INVOKEKIND = Int

const val INVOKE_FUNC: Int = 1

const val INVOKE_PROPERTYGET: Int = 2

const val INVOKE_PROPERTYPUT: Int = 4

const val INVOKE_PROPERTYPUTREF: Int = 8

open class INoMarshal(ptr: COpaquePointer) : IUnknown(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xecc8691bu, 0xc1dbu, 0x4dc0u, 0x855e65f6c551af49uL)
    }
}

interface INoMarshalImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xecc8691bu, 0xc1dbu, 0x4dc0u, 0x855e65f6c551af49uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xecc8691bu, 0xc1dbu, 0x4dc0u, 0x855e65f6c551af49uL)), listOf(
            ))
        }
    }
}

private fun abiIOplockStorage_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toInt(), address(a4), address(a5))

private fun abiIOplockStorage_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toInt(), address(a4), address(a5))

open class IOplockStorage(ptr: COpaquePointer) : IUnknown(ptr) {
    fun CreateStorageEx(pwcsName: CPointer<*>?, grfMode: UInt, stgfmt: UInt, grfAttrs: UInt, riid: CPointer<*>?, ppstgOpen: CPointer<*>?): Int = checkHresult(abiIOplockStorage_3(ptr, pwcsName, grfMode, stgfmt, grfAttrs, riid, ppstgOpen))
    fun CreateStorageEx(pwcsName: CValuesRef<*>?, grfMode: UInt, stgfmt: UInt, grfAttrs: UInt, riid: CValuesRef<*>?, ppstgOpen: CValuesRef<*>?): Int = memScoped { CreateStorageEx(pwcsName?.getPointer(this), grfMode, stgfmt, grfAttrs, riid?.getPointer(this), ppstgOpen?.getPointer(this)) }
    fun OpenStorageEx(pwcsName: CPointer<*>?, grfMode: UInt, stgfmt: UInt, grfAttrs: UInt, riid: CPointer<*>?, ppstgOpen: CPointer<*>?): Int = checkHresult(abiIOplockStorage_4(ptr, pwcsName, grfMode, stgfmt, grfAttrs, riid, ppstgOpen))
    fun OpenStorageEx(pwcsName: CValuesRef<*>?, grfMode: UInt, stgfmt: UInt, grfAttrs: UInt, riid: CValuesRef<*>?, ppstgOpen: CValuesRef<*>?): Int = memScoped { OpenStorageEx(pwcsName?.getPointer(this), grfMode, stgfmt, grfAttrs, riid?.getPointer(this), ppstgOpen?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d19c834u, 0x8879u, 0x11d1u, 0x83e900c04fc2c6d4uL)
    }
}

interface IOplockStorageImpl {
    fun CreateStorageEx(pwcsName: COpaquePointer?, grfMode: UInt, stgfmt: UInt, grfAttrs: UInt, riid: COpaquePointer?, ppstgOpen: COpaquePointer?): Int
    fun OpenStorageEx(pwcsName: COpaquePointer?, grfMode: UInt, stgfmt: UInt, grfAttrs: UInt, riid: COpaquePointer?, ppstgOpen: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d19c834u, 0x8879u, 0x11d1u, 0x83e900c04fc2c6d4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8d19c834u, 0x8879u, 0x11d1u, 0x83e900c04fc2c6d4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IOplockStorageImpl).CreateStorageEx(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IOplockStorageImpl).OpenStorageEx(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIPSFactoryBuffer_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIPSFactoryBuffer_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IPSFactoryBuffer(ptr: COpaquePointer) : IUnknown(ptr) {
    fun CreateProxy(pUnkOuter: CPointer<*>?, riid: CPointer<*>?, ppProxy: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIPSFactoryBuffer_3(ptr, pUnkOuter, riid, ppProxy, ppv))
    fun CreateProxy(pUnkOuter: CValuesRef<*>?, riid: CValuesRef<*>?, ppProxy: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CreateProxy(pUnkOuter?.getPointer(this), riid?.getPointer(this), ppProxy?.getPointer(this), ppv?.getPointer(this)) }
    fun CreateStub(riid: CPointer<*>?, pUnkServer: CPointer<*>?, ppStub: CPointer<*>?): Int = checkHresult(abiIPSFactoryBuffer_4(ptr, riid, pUnkServer, ppStub))
    fun CreateStub(riid: CValuesRef<*>?, pUnkServer: CValuesRef<*>?, ppStub: CValuesRef<*>?): Int = memScoped { CreateStub(riid?.getPointer(this), pUnkServer?.getPointer(this), ppStub?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5f569d0u, 0x593bu, 0x101au, 0xb56908002b2dbf7auL)
    }
}

interface IPSFactoryBufferImpl {
    fun CreateProxy(pUnkOuter: COpaquePointer?, riid: COpaquePointer?, ppProxy: COpaquePointer?, ppv: COpaquePointer?): Int
    fun CreateStub(riid: COpaquePointer?, pUnkServer: COpaquePointer?, ppStub: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5f569d0u, 0x593bu, 0x101au, 0xb56908002b2dbf7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd5f569d0u, 0x593bu, 0x101au, 0xb56908002b2dbf7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPSFactoryBufferImpl).CreateProxy(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPSFactoryBufferImpl).CreateStub(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIPackagedComSyntaxSupport_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPackagedComSyntaxSupport(ptr: COpaquePointer) : IUnknown(ptr) {
    fun GetSupportedVersion(supportedVersion: CPointer<*>?): Int = checkHresult(abiIPackagedComSyntaxSupport_3(ptr, supportedVersion))
    fun GetSupportedVersion(supportedVersion: CValuesRef<*>?): Int = memScoped { GetSupportedVersion(supportedVersion?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f146474u, 0xb228u, 0x48fbu, 0xa58c105ebb273abcuL)
    }
}

interface IPackagedComSyntaxSupportImpl {
    fun GetSupportedVersion(supportedVersion: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f146474u, 0xb228u, 0x48fbu, 0xa58c105ebb273abcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8f146474u, 0xb228u, 0x48fbu, 0xa58c105ebb273abcuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPackagedComSyntaxSupportImpl).GetSupportedVersion(a0) } },
            ))
        }
    }
}

private fun abiIPersist_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPersist(ptr: COpaquePointer) : IUnknown(ptr) {
    fun GetClassID(pClassID: CPointer<*>?): Int = checkHresult(abiIPersist_3(ptr, pClassID))
    fun GetClassID(pClassID: CValuesRef<*>?): Int = memScoped { GetClassID(pClassID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10cu, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IPersistImpl {
    fun GetClassID(pClassID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10cu, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x10cu, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPersistImpl).GetClassID(a0) } },
            ))
        }
    }
}

private fun abiIPersistFile_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPersistFile_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIPersistFile_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIPersistFile_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPersistFile_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPersistFile(ptr: COpaquePointer) : IPersist(ptr) {
    fun IsDirty(): Int = checkHresult(abiIPersistFile_4(ptr))
    fun Load(pszFileName: CPointer<*>?, dwMode: UInt): Int = checkHresult(abiIPersistFile_5(ptr, pszFileName, dwMode))
    fun Load(pszFileName: CValuesRef<*>?, dwMode: UInt): Int = memScoped { Load(pszFileName?.getPointer(this), dwMode) }
    fun Save(pszFileName: CPointer<*>?, fRemember: Int): Int = checkHresult(abiIPersistFile_6(ptr, pszFileName, fRemember))
    fun Save(pszFileName: CValuesRef<*>?, fRemember: Int): Int = memScoped { Save(pszFileName?.getPointer(this), fRemember) }
    fun SaveCompleted(pszFileName: CPointer<*>?): Int = checkHresult(abiIPersistFile_7(ptr, pszFileName))
    fun SaveCompleted(pszFileName: CValuesRef<*>?): Int = memScoped { SaveCompleted(pszFileName?.getPointer(this)) }
    fun GetCurFile(ppszFileName: CPointer<*>?): Int = checkHresult(abiIPersistFile_8(ptr, ppszFileName))
    fun GetCurFile(ppszFileName: CValuesRef<*>?): Int = memScoped { GetCurFile(ppszFileName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10bu, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IPersistFileImpl : IPersistImpl {
    fun IsDirty(): Int
    fun Load(pszFileName: COpaquePointer?, dwMode: UInt): Int
    fun Save(pszFileName: COpaquePointer?, fRemember: Int): Int
    fun SaveCompleted(pszFileName: COpaquePointer?): Int
    fun GetCurFile(ppszFileName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10bu, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x10bu, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0x10cu, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPersistFileImpl).GetClassID(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPersistFileImpl).IsDirty() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IPersistFileImpl).Load(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IPersistFileImpl).Save(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPersistFileImpl).SaveCompleted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPersistFileImpl).GetCurFile(a0) } },
            ))
        }
    }
}

private fun abiIPersistMemory_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPersistMemory_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIPersistMemory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2.toInt())

private fun abiIPersistMemory_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPersistMemory_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPersistMemory(ptr: COpaquePointer) : IPersist(ptr) {
    fun IsDirty(): Int = checkHresult(abiIPersistMemory_4(ptr))
    fun Load(pMem: CPointer<*>?, cbSize: UInt): Int = checkHresult(abiIPersistMemory_5(ptr, pMem, cbSize))
    fun Load(pMem: CValuesRef<*>?, cbSize: UInt): Int = memScoped { Load(pMem?.getPointer(this), cbSize) }
    fun Save(pMem: CPointer<*>?, fClearDirty: Int, cbSize: UInt): Int = checkHresult(abiIPersistMemory_6(ptr, pMem, fClearDirty, cbSize))
    fun Save(pMem: CValuesRef<*>?, fClearDirty: Int, cbSize: UInt): Int = memScoped { Save(pMem?.getPointer(this), fClearDirty, cbSize) }
    fun GetSizeMax(pCbSize: CPointer<*>?): Int = checkHresult(abiIPersistMemory_7(ptr, pCbSize))
    fun GetSizeMax(pCbSize: CValuesRef<*>?): Int = memScoped { GetSizeMax(pCbSize?.getPointer(this)) }
    fun InitNew(): Int = checkHresult(abiIPersistMemory_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbd1ae5e0u, 0xa6aeu, 0x11ceu, 0xbd37504200c10000uL)
    }
}

interface IPersistMemoryImpl : IPersistImpl {
    fun IsDirty(): Int
    fun Load(pMem: COpaquePointer?, cbSize: UInt): Int
    fun Save(pMem: COpaquePointer?, fClearDirty: Int, cbSize: UInt): Int
    fun GetSizeMax(pCbSize: COpaquePointer?): Int
    fun InitNew(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbd1ae5e0u, 0xa6aeu, 0x11ceu, 0xbd37504200c10000uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbd1ae5e0u, 0xa6aeu, 0x11ceu, 0xbd37504200c10000uL), guidOf(0x10cu, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPersistMemoryImpl).GetClassID(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPersistMemoryImpl).IsDirty() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IPersistMemoryImpl).Load(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: UInt -> implemented(self) { (it as IPersistMemoryImpl).Save(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPersistMemoryImpl).GetSizeMax(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPersistMemoryImpl).InitNew() } },
            ))
        }
    }
}

private fun abiIPersistStream_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPersistStream_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPersistStream_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIPersistStream_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPersistStream(ptr: COpaquePointer) : IPersist(ptr) {
    fun IsDirty(): Int = checkHresult(abiIPersistStream_4(ptr))
    fun Load(pStm: CPointer<*>?): Int = checkHresult(abiIPersistStream_5(ptr, pStm))
    fun Load(pStm: CValuesRef<*>?): Int = memScoped { Load(pStm?.getPointer(this)) }
    fun Save(pStm: CPointer<*>?, fClearDirty: Int): Int = checkHresult(abiIPersistStream_6(ptr, pStm, fClearDirty))
    fun Save(pStm: CValuesRef<*>?, fClearDirty: Int): Int = memScoped { Save(pStm?.getPointer(this), fClearDirty) }
    fun GetSizeMax(pcbSize: CPointer<*>?): Int = checkHresult(abiIPersistStream_7(ptr, pcbSize))
    fun GetSizeMax(pcbSize: CValuesRef<*>?): Int = memScoped { GetSizeMax(pcbSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x109u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IPersistStreamImpl : IPersistImpl {
    fun IsDirty(): Int
    fun Load(pStm: COpaquePointer?): Int
    fun Save(pStm: COpaquePointer?, fClearDirty: Int): Int
    fun GetSizeMax(pcbSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x109u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x109u, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0x10cu, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPersistStreamImpl).GetClassID(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPersistStreamImpl).IsDirty() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPersistStreamImpl).Load(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IPersistStreamImpl).Save(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPersistStreamImpl).GetSizeMax(a0) } },
            ))
        }
    }
}

private fun abiIPersistStreamInit_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPersistStreamInit_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPersistStreamInit_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIPersistStreamInit_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPersistStreamInit_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPersistStreamInit(ptr: COpaquePointer) : IPersist(ptr) {
    fun IsDirty(): Int = checkHresult(abiIPersistStreamInit_4(ptr))
    fun Load(pStm: CPointer<*>?): Int = checkHresult(abiIPersistStreamInit_5(ptr, pStm))
    fun Load(pStm: CValuesRef<*>?): Int = memScoped { Load(pStm?.getPointer(this)) }
    fun Save(pStm: CPointer<*>?, fClearDirty: Int): Int = checkHresult(abiIPersistStreamInit_6(ptr, pStm, fClearDirty))
    fun Save(pStm: CValuesRef<*>?, fClearDirty: Int): Int = memScoped { Save(pStm?.getPointer(this), fClearDirty) }
    fun GetSizeMax(pCbSize: CPointer<*>?): Int = checkHresult(abiIPersistStreamInit_7(ptr, pCbSize))
    fun GetSizeMax(pCbSize: CValuesRef<*>?): Int = memScoped { GetSizeMax(pCbSize?.getPointer(this)) }
    fun InitNew(): Int = checkHresult(abiIPersistStreamInit_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7fd52380u, 0x4e07u, 0x101bu, 0xae2d08002b2ec713uL)
    }
}

interface IPersistStreamInitImpl : IPersistImpl {
    fun IsDirty(): Int
    fun Load(pStm: COpaquePointer?): Int
    fun Save(pStm: COpaquePointer?, fClearDirty: Int): Int
    fun GetSizeMax(pCbSize: COpaquePointer?): Int
    fun InitNew(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7fd52380u, 0x4e07u, 0x101bu, 0xae2d08002b2ec713uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7fd52380u, 0x4e07u, 0x101bu, 0xae2d08002b2ec713uL), guidOf(0x10cu, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPersistStreamInitImpl).GetClassID(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPersistStreamInitImpl).IsDirty() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPersistStreamInitImpl).Load(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IPersistStreamInitImpl).Save(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPersistStreamInitImpl).GetSizeMax(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPersistStreamInitImpl).InitNew() } },
            ))
        }
    }
}

private fun abiIPipeByte_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIPipeByte_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class IPipeByte(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Pull(buf: CPointer<*>?, cRequest: UInt, pcReturned: CPointer<*>?): Int = checkHresult(abiIPipeByte_3(ptr, buf, cRequest, pcReturned))
    fun Pull(buf: CValuesRef<*>?, cRequest: UInt, pcReturned: CValuesRef<*>?): Int = memScoped { Pull(buf?.getPointer(this), cRequest, pcReturned?.getPointer(this)) }
    fun Push(buf: CPointer<*>?, cSent: UInt): Int = checkHresult(abiIPipeByte_4(ptr, buf, cSent))
    fun Push(buf: CValuesRef<*>?, cSent: UInt): Int = memScoped { Push(buf?.getPointer(this), cSent) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb2f3acau, 0x2f86u, 0x11d1u, 0x8e0400c04fb9989auL)
    }
}

interface IPipeByteImpl {
    fun Pull(buf: COpaquePointer?, cRequest: UInt, pcReturned: COpaquePointer?): Int
    fun Push(buf: COpaquePointer?, cSent: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb2f3acau, 0x2f86u, 0x11d1u, 0x8e0400c04fb9989auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdb2f3acau, 0x2f86u, 0x11d1u, 0x8e0400c04fb9989auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPipeByteImpl).Pull(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IPipeByteImpl).Push(a0, a1) } },
            ))
        }
    }
}

private fun abiIPipeDouble_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIPipeDouble_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class IPipeDouble(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Pull(buf: CPointer<*>?, cRequest: UInt, pcReturned: CPointer<*>?): Int = checkHresult(abiIPipeDouble_3(ptr, buf, cRequest, pcReturned))
    fun Pull(buf: CValuesRef<*>?, cRequest: UInt, pcReturned: CValuesRef<*>?): Int = memScoped { Pull(buf?.getPointer(this), cRequest, pcReturned?.getPointer(this)) }
    fun Push(buf: CPointer<*>?, cSent: UInt): Int = checkHresult(abiIPipeDouble_4(ptr, buf, cSent))
    fun Push(buf: CValuesRef<*>?, cSent: UInt): Int = memScoped { Push(buf?.getPointer(this), cSent) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb2f3aceu, 0x2f86u, 0x11d1u, 0x8e0400c04fb9989auL)
    }
}

interface IPipeDoubleImpl {
    fun Pull(buf: COpaquePointer?, cRequest: UInt, pcReturned: COpaquePointer?): Int
    fun Push(buf: COpaquePointer?, cSent: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb2f3aceu, 0x2f86u, 0x11d1u, 0x8e0400c04fb9989auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdb2f3aceu, 0x2f86u, 0x11d1u, 0x8e0400c04fb9989auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPipeDoubleImpl).Pull(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IPipeDoubleImpl).Push(a0, a1) } },
            ))
        }
    }
}

private fun abiIPipeLong_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIPipeLong_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class IPipeLong(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Pull(buf: CPointer<*>?, cRequest: UInt, pcReturned: CPointer<*>?): Int = checkHresult(abiIPipeLong_3(ptr, buf, cRequest, pcReturned))
    fun Pull(buf: CValuesRef<*>?, cRequest: UInt, pcReturned: CValuesRef<*>?): Int = memScoped { Pull(buf?.getPointer(this), cRequest, pcReturned?.getPointer(this)) }
    fun Push(buf: CPointer<*>?, cSent: UInt): Int = checkHresult(abiIPipeLong_4(ptr, buf, cSent))
    fun Push(buf: CValuesRef<*>?, cSent: UInt): Int = memScoped { Push(buf?.getPointer(this), cSent) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb2f3accu, 0x2f86u, 0x11d1u, 0x8e0400c04fb9989auL)
    }
}

interface IPipeLongImpl {
    fun Pull(buf: COpaquePointer?, cRequest: UInt, pcReturned: COpaquePointer?): Int
    fun Push(buf: COpaquePointer?, cSent: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb2f3accu, 0x2f86u, 0x11d1u, 0x8e0400c04fb9989auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdb2f3accu, 0x2f86u, 0x11d1u, 0x8e0400c04fb9989auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPipeLongImpl).Pull(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IPipeLongImpl).Push(a0, a1) } },
            ))
        }
    }
}

private fun abiIProcessInitControl_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IProcessInitControl(ptr: COpaquePointer) : IUnknown(ptr) {
    fun ResetInitializerTimeout(dwSecondsRemaining: UInt): Int = checkHresult(abiIProcessInitControl_3(ptr, dwSecondsRemaining))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72380d55u, 0x8d2bu, 0x43a3u, 0x85132b6ef31434e9uL)
    }
}

interface IProcessInitControlImpl {
    fun ResetInitializerTimeout(dwSecondsRemaining: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72380d55u, 0x8d2bu, 0x43a3u, 0x85132b6ef31434e9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x72380d55u, 0x8d2bu, 0x43a3u, 0x85132b6ef31434e9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IProcessInitControlImpl).ResetInitializerTimeout(a0) } },
            ))
        }
    }
}

private fun abiIProcessLock_3(self: COpaquePointer?): UInt = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIProcessLock_4(self: COpaquePointer?): UInt = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

open class IProcessLock(ptr: COpaquePointer) : IUnknown(ptr) {
    fun AddRefOnProcess(): UInt = abiIProcessLock_3(ptr)
    fun ReleaseRefOnProcess(): UInt = abiIProcessLock_4(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d5u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IProcessLockImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d5u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1d5u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                null,
                null,
            ))
        }
    }
}

private fun abiIProgressNotify_3(self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2, a3)

open class IProgressNotify(ptr: COpaquePointer) : IUnknown(ptr) {
    fun OnProgress(dwProgressCurrent: UInt, dwProgressMaximum: UInt, fAccurate: Int, fOwner: Int): Int = checkHresult(abiIProgressNotify_3(ptr, dwProgressCurrent, dwProgressMaximum, fAccurate, fOwner))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9d758a0u, 0x4617u, 0x11cfu, 0x95fc00aa00680db4uL)
    }
}

interface IProgressNotifyImpl {
    fun OnProgress(dwProgressCurrent: UInt, dwProgressMaximum: UInt, fAccurate: Int, fOwner: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9d758a0u, 0x4617u, 0x11cfu, 0x95fc00aa00680db4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa9d758a0u, 0x4617u, 0x11cfu, 0x95fc00aa00680db4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: Int -> implemented(self) { (it as IProgressNotifyImpl).OnProgress(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIROTData_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class IROTData(ptr: COpaquePointer) : IUnknown(ptr) {
    fun GetComparisonData(pbData: CPointer<*>?, cbMax: UInt, pcbData: CPointer<*>?): Int = checkHresult(abiIROTData_3(ptr, pbData, cbMax, pcbData))
    fun GetComparisonData(pbData: CValuesRef<*>?, cbMax: UInt, pcbData: CValuesRef<*>?): Int = memScoped { GetComparisonData(pbData?.getPointer(this), cbMax, pcbData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf29f6bc0u, 0x5021u, 0x11ceu, 0xaa1500006901293fuL)
    }
}

interface IROTDataImpl {
    fun GetComparisonData(pbData: COpaquePointer?, cbMax: UInt, pcbData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf29f6bc0u, 0x5021u, 0x11ceu, 0xaa1500006901293fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf29f6bc0u, 0x5021u, 0x11ceu, 0xaa1500006901293fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IROTDataImpl).GetComparisonData(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIReleaseMarshalBuffers_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class IReleaseMarshalBuffers(ptr: COpaquePointer) : IUnknown(ptr) {
    fun ReleaseMarshalBuffer(pMsg: CPointer<*>?, dwFlags: UInt, pChnl: CPointer<*>?): Int = checkHresult(abiIReleaseMarshalBuffers_3(ptr, pMsg, dwFlags, pChnl))
    fun ReleaseMarshalBuffer(pMsg: CValuesRef<*>?, dwFlags: UInt, pChnl: CValuesRef<*>?): Int = memScoped { ReleaseMarshalBuffer(pMsg?.getPointer(this), dwFlags, pChnl?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeb0cb9e8u, 0x7996u, 0x11d2u, 0x872e0000f8080859uL)
    }
}

interface IReleaseMarshalBuffersImpl {
    fun ReleaseMarshalBuffer(pMsg: COpaquePointer?, dwFlags: UInt, pChnl: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeb0cb9e8u, 0x7996u, 0x11d2u, 0x872e0000f8080859uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeb0cb9e8u, 0x7996u, 0x11d2u, 0x872e0000f8080859uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IReleaseMarshalBuffersImpl).ReleaseMarshalBuffer(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIRpcChannelBuffer_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRpcChannelBuffer_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRpcChannelBuffer_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRpcChannelBuffer_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRpcChannelBuffer_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IRpcChannelBuffer(ptr: COpaquePointer) : IUnknown(ptr) {
    fun GetBuffer(pMessage: CPointer<*>?, riid: CPointer<*>?): Int = checkHresult(abiIRpcChannelBuffer_3(ptr, pMessage, riid))
    fun GetBuffer(pMessage: CValuesRef<*>?, riid: CValuesRef<*>?): Int = memScoped { GetBuffer(pMessage?.getPointer(this), riid?.getPointer(this)) }
    fun SendReceive(pMessage: CPointer<*>?, pStatus: CPointer<*>?): Int = checkHresult(abiIRpcChannelBuffer_4(ptr, pMessage, pStatus))
    fun SendReceive(pMessage: CValuesRef<*>?, pStatus: CValuesRef<*>?): Int = memScoped { SendReceive(pMessage?.getPointer(this), pStatus?.getPointer(this)) }
    fun FreeBuffer(pMessage: CPointer<*>?): Int = checkHresult(abiIRpcChannelBuffer_5(ptr, pMessage))
    fun FreeBuffer(pMessage: CValuesRef<*>?): Int = memScoped { FreeBuffer(pMessage?.getPointer(this)) }
    fun GetDestCtx(pdwDestContext: CPointer<*>?, ppvDestContext: CPointer<*>?): Int = checkHresult(abiIRpcChannelBuffer_6(ptr, pdwDestContext, ppvDestContext))
    fun GetDestCtx(pdwDestContext: CValuesRef<*>?, ppvDestContext: CValuesRef<*>?): Int = memScoped { GetDestCtx(pdwDestContext?.getPointer(this), ppvDestContext?.getPointer(this)) }
    fun IsConnected(): Int = checkHresult(abiIRpcChannelBuffer_7(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5f56b60u, 0x593bu, 0x101au, 0xb56908002b2dbf7auL)
    }
}

interface IRpcChannelBufferImpl {
    fun GetBuffer(pMessage: COpaquePointer?, riid: COpaquePointer?): Int
    fun SendReceive(pMessage: COpaquePointer?, pStatus: COpaquePointer?): Int
    fun FreeBuffer(pMessage: COpaquePointer?): Int
    fun GetDestCtx(pdwDestContext: COpaquePointer?, ppvDestContext: COpaquePointer?): Int
    fun IsConnected(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5f56b60u, 0x593bu, 0x101au, 0xb56908002b2dbf7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd5f56b60u, 0x593bu, 0x101au, 0xb56908002b2dbf7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRpcChannelBufferImpl).GetBuffer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRpcChannelBufferImpl).SendReceive(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRpcChannelBufferImpl).FreeBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRpcChannelBufferImpl).GetDestCtx(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRpcChannelBufferImpl).IsConnected() } },
            ))
        }
    }
}

private fun abiIRpcChannelBuffer2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRpcChannelBuffer2(ptr: COpaquePointer) : IRpcChannelBuffer(ptr) {
    fun GetProtocolVersion(pdwVersion: CPointer<*>?): Int = checkHresult(abiIRpcChannelBuffer2_8(ptr, pdwVersion))
    fun GetProtocolVersion(pdwVersion: CValuesRef<*>?): Int = memScoped { GetProtocolVersion(pdwVersion?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x594f31d0u, 0x7f19u, 0x11d0u, 0xb19400a0c90dc8bfuL)
    }
}

interface IRpcChannelBuffer2Impl : IRpcChannelBufferImpl {
    fun GetProtocolVersion(pdwVersion: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x594f31d0u, 0x7f19u, 0x11d0u, 0xb19400a0c90dc8bfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x594f31d0u, 0x7f19u, 0x11d0u, 0xb19400a0c90dc8bfuL), guidOf(0xd5f56b60u, 0x593bu, 0x101au, 0xb56908002b2dbf7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRpcChannelBuffer2Impl).GetBuffer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRpcChannelBuffer2Impl).SendReceive(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRpcChannelBuffer2Impl).FreeBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRpcChannelBuffer2Impl).GetDestCtx(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRpcChannelBuffer2Impl).IsConnected() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRpcChannelBuffer2Impl).GetProtocolVersion(a0) } },
            ))
        }
    }
}

private fun abiIRpcChannelBuffer3_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRpcChannelBuffer3_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIRpcChannelBuffer3_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRpcChannelBuffer3_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIRpcChannelBuffer3_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIRpcChannelBuffer3_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRpcChannelBuffer3_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IRpcChannelBuffer3(ptr: COpaquePointer) : IRpcChannelBuffer2(ptr) {
    fun Send(pMsg: CPointer<*>?, pulStatus: CPointer<*>?): Int = checkHresult(abiIRpcChannelBuffer3_9(ptr, pMsg, pulStatus))
    fun Send(pMsg: CValuesRef<*>?, pulStatus: CValuesRef<*>?): Int = memScoped { Send(pMsg?.getPointer(this), pulStatus?.getPointer(this)) }
    fun Receive(pMsg: CPointer<*>?, ulSize: UInt, pulStatus: CPointer<*>?): Int = checkHresult(abiIRpcChannelBuffer3_10(ptr, pMsg, ulSize, pulStatus))
    fun Receive(pMsg: CValuesRef<*>?, ulSize: UInt, pulStatus: CValuesRef<*>?): Int = memScoped { Receive(pMsg?.getPointer(this), ulSize, pulStatus?.getPointer(this)) }
    fun Cancel(pMsg: CPointer<*>?): Int = checkHresult(abiIRpcChannelBuffer3_11(ptr, pMsg))
    fun Cancel(pMsg: CValuesRef<*>?): Int = memScoped { Cancel(pMsg?.getPointer(this)) }
    fun GetCallContext(pMsg: CPointer<*>?, riid: CPointer<*>?, pInterface: CPointer<*>?): Int = checkHresult(abiIRpcChannelBuffer3_12(ptr, pMsg, riid, pInterface))
    fun GetCallContext(pMsg: CValuesRef<*>?, riid: CValuesRef<*>?, pInterface: CValuesRef<*>?): Int = memScoped { GetCallContext(pMsg?.getPointer(this), riid?.getPointer(this), pInterface?.getPointer(this)) }
    fun GetDestCtxEx(pMsg: CPointer<*>?, pdwDestContext: CPointer<*>?, ppvDestContext: CPointer<*>?): Int = checkHresult(abiIRpcChannelBuffer3_13(ptr, pMsg, pdwDestContext, ppvDestContext))
    fun GetDestCtxEx(pMsg: CValuesRef<*>?, pdwDestContext: CValuesRef<*>?, ppvDestContext: CValuesRef<*>?): Int = memScoped { GetDestCtxEx(pMsg?.getPointer(this), pdwDestContext?.getPointer(this), ppvDestContext?.getPointer(this)) }
    fun GetState(pMsg: CPointer<*>?, pState: CPointer<*>?): Int = checkHresult(abiIRpcChannelBuffer3_14(ptr, pMsg, pState))
    fun GetState(pMsg: CValuesRef<*>?, pState: CValuesRef<*>?): Int = memScoped { GetState(pMsg?.getPointer(this), pState?.getPointer(this)) }
    fun RegisterAsync(pMsg: CPointer<*>?, pAsyncMgr: CPointer<*>?): Int = checkHresult(abiIRpcChannelBuffer3_15(ptr, pMsg, pAsyncMgr))
    fun RegisterAsync(pMsg: CValuesRef<*>?, pAsyncMgr: CValuesRef<*>?): Int = memScoped { RegisterAsync(pMsg?.getPointer(this), pAsyncMgr?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x25b15600u, 0x115u, 0x11d0u, 0xbf0d00aa00b8dfd2uL)
    }
}

interface IRpcChannelBuffer3Impl : IRpcChannelBuffer2Impl {
    fun Send(pMsg: COpaquePointer?, pulStatus: COpaquePointer?): Int
    fun Receive(pMsg: COpaquePointer?, ulSize: UInt, pulStatus: COpaquePointer?): Int
    fun Cancel(pMsg: COpaquePointer?): Int
    fun GetCallContext(pMsg: COpaquePointer?, riid: COpaquePointer?, pInterface: COpaquePointer?): Int
    fun GetDestCtxEx(pMsg: COpaquePointer?, pdwDestContext: COpaquePointer?, ppvDestContext: COpaquePointer?): Int
    fun GetState(pMsg: COpaquePointer?, pState: COpaquePointer?): Int
    fun RegisterAsync(pMsg: COpaquePointer?, pAsyncMgr: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x25b15600u, 0x115u, 0x11d0u, 0xbf0d00aa00b8dfd2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x25b15600u, 0x115u, 0x11d0u, 0xbf0d00aa00b8dfd2uL), guidOf(0x594f31d0u, 0x7f19u, 0x11d0u, 0xb19400a0c90dc8bfuL), guidOf(0xd5f56b60u, 0x593bu, 0x101au, 0xb56908002b2dbf7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRpcChannelBuffer3Impl).GetBuffer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRpcChannelBuffer3Impl).SendReceive(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRpcChannelBuffer3Impl).FreeBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRpcChannelBuffer3Impl).GetDestCtx(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRpcChannelBuffer3Impl).IsConnected() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRpcChannelBuffer3Impl).GetProtocolVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRpcChannelBuffer3Impl).Send(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRpcChannelBuffer3Impl).Receive(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRpcChannelBuffer3Impl).Cancel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRpcChannelBuffer3Impl).GetCallContext(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRpcChannelBuffer3Impl).GetDestCtxEx(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRpcChannelBuffer3Impl).GetState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRpcChannelBuffer3Impl).RegisterAsync(a0, a1) } },
            ))
        }
    }
}

private fun abiIRpcHelper_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRpcHelper_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IRpcHelper(ptr: COpaquePointer) : IUnknown(ptr) {
    fun GetDCOMProtocolVersion(pComVersion: CPointer<*>?): Int = checkHresult(abiIRpcHelper_3(ptr, pComVersion))
    fun GetDCOMProtocolVersion(pComVersion: CValuesRef<*>?): Int = memScoped { GetDCOMProtocolVersion(pComVersion?.getPointer(this)) }
    fun GetIIDFromOBJREF(pObjRef: CPointer<*>?, piid: CPointer<*>?): Int = checkHresult(abiIRpcHelper_4(ptr, pObjRef, piid))
    fun GetIIDFromOBJREF(pObjRef: CValuesRef<*>?, piid: CValuesRef<*>?): Int = memScoped { GetIIDFromOBJREF(pObjRef?.getPointer(this), piid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x149u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IRpcHelperImpl {
    fun GetDCOMProtocolVersion(pComVersion: COpaquePointer?): Int
    fun GetIIDFromOBJREF(pObjRef: COpaquePointer?, piid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x149u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x149u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRpcHelperImpl).GetDCOMProtocolVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRpcHelperImpl).GetIIDFromOBJREF(a0, a1) } },
            ))
        }
    }
}

private fun abiIRpcOptions_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: ULong): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2.toLong())

private fun abiIRpcOptions_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

open class IRpcOptions(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Set(pPrx: CPointer<*>?, dwProperty: Int, dwValue: ULong): Int = checkHresult(abiIRpcOptions_3(ptr, pPrx, dwProperty, dwValue))
    fun Set(pPrx: CValuesRef<*>?, dwProperty: Int, dwValue: ULong): Int = memScoped { Set(pPrx?.getPointer(this), dwProperty, dwValue) }
    fun Query(pPrx: CPointer<*>?, dwProperty: Int, pdwValue: CPointer<*>?): Int = checkHresult(abiIRpcOptions_4(ptr, pPrx, dwProperty, pdwValue))
    fun Query(pPrx: CValuesRef<*>?, dwProperty: Int, pdwValue: CValuesRef<*>?): Int = memScoped { Query(pPrx?.getPointer(this), dwProperty, pdwValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x144u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IRpcOptionsImpl {
    fun Set(pPrx: COpaquePointer?, dwProperty: Int, dwValue: ULong): Int
    fun Query(pPrx: COpaquePointer?, dwProperty: Int, pdwValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x144u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x144u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: ULong -> implemented(self) { (it as IRpcOptionsImpl).Set(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IRpcOptionsImpl).Query(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIRpcProxyBuffer_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRpcProxyBuffer_4(self: COpaquePointer?): Unit = method(self, 4).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

open class IRpcProxyBuffer(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Connect(pRpcChannelBuffer: CPointer<*>?): Int = checkHresult(abiIRpcProxyBuffer_3(ptr, pRpcChannelBuffer))
    fun Connect(pRpcChannelBuffer: CValuesRef<*>?): Int = memScoped { Connect(pRpcChannelBuffer?.getPointer(this)) }
    fun Disconnect(): Unit = abiIRpcProxyBuffer_4(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5f56a34u, 0x593bu, 0x101au, 0xb56908002b2dbf7auL)
    }
}

interface IRpcProxyBufferImpl {
    fun Connect(pRpcChannelBuffer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5f56a34u, 0x593bu, 0x101au, 0xb56908002b2dbf7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd5f56a34u, 0x593bu, 0x101au, 0xb56908002b2dbf7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRpcProxyBufferImpl).Connect(a0) } },
                null,
            ))
        }
    }
}

private fun abiIRpcStubBuffer_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRpcStubBuffer_4(self: COpaquePointer?): Unit = method(self, 4).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIRpcStubBuffer_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRpcStubBuffer_6(self: COpaquePointer?, a0: CPointer<*>?): COpaquePointer? = method(self, 6).toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(self), address(a0)).toCPointer<COpaque>()

private fun abiIRpcStubBuffer_7(self: COpaquePointer?): UInt = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIRpcStubBuffer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRpcStubBuffer_9(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 9).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class IRpcStubBuffer(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Connect(pUnkServer: CPointer<*>?): Int = checkHresult(abiIRpcStubBuffer_3(ptr, pUnkServer))
    fun Connect(pUnkServer: CValuesRef<*>?): Int = memScoped { Connect(pUnkServer?.getPointer(this)) }
    fun Disconnect(): Unit = abiIRpcStubBuffer_4(ptr)
    fun Invoke(_prpcmsg: CPointer<*>?, _pRpcChannelBuffer: CPointer<*>?): Int = checkHresult(abiIRpcStubBuffer_5(ptr, _prpcmsg, _pRpcChannelBuffer))
    fun Invoke(_prpcmsg: CValuesRef<*>?, _pRpcChannelBuffer: CValuesRef<*>?): Int = memScoped { Invoke(_prpcmsg?.getPointer(this), _pRpcChannelBuffer?.getPointer(this)) }
    fun IsIIDSupported(riid: CPointer<*>?): COpaquePointer? = abiIRpcStubBuffer_6(ptr, riid)
    fun IsIIDSupported(riid: CValuesRef<*>?): COpaquePointer? = memScoped { IsIIDSupported(riid?.getPointer(this)) }
    fun CountRefs(): UInt = abiIRpcStubBuffer_7(ptr)
    fun DebugServerQueryInterface(ppv: CPointer<*>?): Int = checkHresult(abiIRpcStubBuffer_8(ptr, ppv))
    fun DebugServerQueryInterface(ppv: CValuesRef<*>?): Int = memScoped { DebugServerQueryInterface(ppv?.getPointer(this)) }
    fun DebugServerRelease(pv: CPointer<*>?): Unit = abiIRpcStubBuffer_9(ptr, pv)
    fun DebugServerRelease(pv: CValuesRef<*>?): Unit = memScoped { DebugServerRelease(pv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5f56afcu, 0x593bu, 0x101au, 0xb56908002b2dbf7auL)
    }
}

interface IRpcStubBufferImpl {
    fun Connect(pUnkServer: COpaquePointer?): Int
    fun Invoke(_prpcmsg: COpaquePointer?, _pRpcChannelBuffer: COpaquePointer?): Int
    fun DebugServerQueryInterface(ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5f56afcu, 0x593bu, 0x101au, 0xb56908002b2dbf7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd5f56afcu, 0x593bu, 0x101au, 0xb56908002b2dbf7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRpcStubBufferImpl).Connect(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRpcStubBufferImpl).Invoke(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRpcStubBufferImpl).DebugServerQueryInterface(a0) } },
                null,
            ))
        }
    }
}

private fun abiIRpcSyntaxNegotiate_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRpcSyntaxNegotiate(ptr: COpaquePointer) : IUnknown(ptr) {
    fun NegotiateSyntax(pMsg: CPointer<*>?): Int = checkHresult(abiIRpcSyntaxNegotiate_3(ptr, pMsg))
    fun NegotiateSyntax(pMsg: CValuesRef<*>?): Int = memScoped { NegotiateSyntax(pMsg?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x58a08519u, 0x24c8u, 0x4935u, 0xb4823fd823333a4fuL)
    }
}

interface IRpcSyntaxNegotiateImpl {
    fun NegotiateSyntax(pMsg: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x58a08519u, 0x24c8u, 0x4935u, 0xb4823fd823333a4fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x58a08519u, 0x24c8u, 0x4935u, 0xb4823fd823333a4fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRpcSyntaxNegotiateImpl).NegotiateSyntax(a0) } },
            ))
        }
    }
}

private fun abiIRunnableObject_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRunnableObject_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRunnableObject_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRunnableObject_6(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIRunnableObject_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IRunnableObject(ptr: COpaquePointer) : IUnknown(ptr) {
    fun GetRunningClass(lpClsid: CPointer<*>?): Int = checkHresult(abiIRunnableObject_3(ptr, lpClsid))
    fun GetRunningClass(lpClsid: CValuesRef<*>?): Int = memScoped { GetRunningClass(lpClsid?.getPointer(this)) }
    fun Run(pbc: CPointer<*>?): Int = checkHresult(abiIRunnableObject_4(ptr, pbc))
    fun Run(pbc: CValuesRef<*>?): Int = memScoped { Run(pbc?.getPointer(this)) }
    fun IsRunning(): Int = abiIRunnableObject_5(ptr)
    fun LockRunning(fLock: Int, fLastUnlockCloses: Int): Int = checkHresult(abiIRunnableObject_6(ptr, fLock, fLastUnlockCloses))
    fun SetContainedObject(fContained: Int): Int = checkHresult(abiIRunnableObject_7(ptr, fContained))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x126u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IRunnableObjectImpl {
    fun GetRunningClass(lpClsid: COpaquePointer?): Int
    fun Run(pbc: COpaquePointer?): Int
    fun IsRunning(): Int
    fun LockRunning(fLock: Int, fLastUnlockCloses: Int): Int
    fun SetContainedObject(fContained: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x126u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x126u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRunnableObjectImpl).GetRunningClass(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRunnableObjectImpl).Run(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRunnableObjectImpl).IsRunning() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IRunnableObjectImpl).LockRunning(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRunnableObjectImpl).SetContainedObject(a0) } },
            ))
        }
    }
}

private fun abiIRunningObjectTable_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIRunningObjectTable_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRunningObjectTable_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRunningObjectTable_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRunningObjectTable_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIRunningObjectTable_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRunningObjectTable_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRunningObjectTable(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Register(grfFlags: UInt, punkObject: CPointer<*>?, pmkObjectName: CPointer<*>?, pdwRegister: CPointer<*>?): Int = checkHresult(abiIRunningObjectTable_3(ptr, grfFlags, punkObject, pmkObjectName, pdwRegister))
    fun Register(grfFlags: UInt, punkObject: CValuesRef<*>?, pmkObjectName: CValuesRef<*>?, pdwRegister: CValuesRef<*>?): Int = memScoped { Register(grfFlags, punkObject?.getPointer(this), pmkObjectName?.getPointer(this), pdwRegister?.getPointer(this)) }
    fun Revoke(dwRegister: UInt): Int = checkHresult(abiIRunningObjectTable_4(ptr, dwRegister))
    fun IsRunning(pmkObjectName: CPointer<*>?): Int = checkHresult(abiIRunningObjectTable_5(ptr, pmkObjectName))
    fun IsRunning(pmkObjectName: CValuesRef<*>?): Int = memScoped { IsRunning(pmkObjectName?.getPointer(this)) }
    fun GetObject(pmkObjectName: CPointer<*>?, ppunkObject: CPointer<*>?): Int = checkHresult(abiIRunningObjectTable_6(ptr, pmkObjectName, ppunkObject))
    fun GetObject(pmkObjectName: CValuesRef<*>?, ppunkObject: CValuesRef<*>?): Int = memScoped { GetObject(pmkObjectName?.getPointer(this), ppunkObject?.getPointer(this)) }
    fun NoteChangeTime(dwRegister: UInt, pfiletime: CPointer<*>?): Int = checkHresult(abiIRunningObjectTable_7(ptr, dwRegister, pfiletime))
    fun NoteChangeTime(dwRegister: UInt, pfiletime: CValuesRef<*>?): Int = memScoped { NoteChangeTime(dwRegister, pfiletime?.getPointer(this)) }
    fun GetTimeOfLastChange(pmkObjectName: CPointer<*>?, pfiletime: CPointer<*>?): Int = checkHresult(abiIRunningObjectTable_8(ptr, pmkObjectName, pfiletime))
    fun GetTimeOfLastChange(pmkObjectName: CValuesRef<*>?, pfiletime: CValuesRef<*>?): Int = memScoped { GetTimeOfLastChange(pmkObjectName?.getPointer(this), pfiletime?.getPointer(this)) }
    fun EnumRunning(ppenumMoniker: CPointer<*>?): Int = checkHresult(abiIRunningObjectTable_9(ptr, ppenumMoniker))
    fun EnumRunning(ppenumMoniker: CValuesRef<*>?): Int = memScoped { EnumRunning(ppenumMoniker?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IRunningObjectTableImpl {
    fun Register(grfFlags: UInt, punkObject: COpaquePointer?, pmkObjectName: COpaquePointer?, pdwRegister: COpaquePointer?): Int
    fun Revoke(dwRegister: UInt): Int
    fun IsRunning(pmkObjectName: COpaquePointer?): Int
    fun GetObject(pmkObjectName: COpaquePointer?, ppunkObject: COpaquePointer?): Int
    fun NoteChangeTime(dwRegister: UInt, pfiletime: COpaquePointer?): Int
    fun GetTimeOfLastChange(pmkObjectName: COpaquePointer?, pfiletime: COpaquePointer?): Int
    fun EnumRunning(ppenumMoniker: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x10u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IRunningObjectTableImpl).Register(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IRunningObjectTableImpl).Revoke(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRunningObjectTableImpl).IsRunning(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRunningObjectTableImpl).GetObject(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IRunningObjectTableImpl).NoteChangeTime(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRunningObjectTableImpl).GetTimeOfLastChange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRunningObjectTableImpl).EnumRunning(a0) } },
            ))
        }
    }
}

private fun abiISequentialStream_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiISequentialStream_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class ISequentialStream(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Read(pv: CPointer<*>?, cb: UInt, pcbRead: CPointer<*>?): Int = checkHresult(abiISequentialStream_3(ptr, pv, cb, pcbRead))
    fun Read(pv: CValuesRef<*>?, cb: UInt, pcbRead: CValuesRef<*>?): Int = memScoped { Read(pv?.getPointer(this), cb, pcbRead?.getPointer(this)) }
    fun Write(pv: CPointer<*>?, cb: UInt, pcbWritten: CPointer<*>?): Int = checkHresult(abiISequentialStream_4(ptr, pv, cb, pcbWritten))
    fun Write(pv: CValuesRef<*>?, cb: UInt, pcbWritten: CValuesRef<*>?): Int = memScoped { Write(pv?.getPointer(this), cb, pcbWritten?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc733a30u, 0x2a1cu, 0x11ceu, 0xade500aa0044773duL)
    }
}

interface ISequentialStreamImpl {
    fun Read(pv: COpaquePointer?, cb: UInt, pcbRead: COpaquePointer?): Int
    fun Write(pv: COpaquePointer?, cb: UInt, pcbWritten: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc733a30u, 0x2a1cu, 0x11ceu, 0xade500aa0044773duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc733a30u, 0x2a1cu, 0x11ceu, 0xade500aa0044773duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISequentialStreamImpl).Read(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISequentialStreamImpl).Write(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIServerSecurity_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6))

private fun abiIServerSecurity_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIServerSecurity_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIServerSecurity_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IServerSecurity(ptr: COpaquePointer) : IUnknown(ptr) {
    fun QueryBlanket(pAuthnSvc: CPointer<*>?, pAuthzSvc: CPointer<*>?, pServerPrincName: CPointer<*>?, pAuthnLevel: CPointer<*>?, pImpLevel: CPointer<*>?, pPrivs: CPointer<*>?, pCapabilities: CPointer<*>?): Int = checkHresult(abiIServerSecurity_3(ptr, pAuthnSvc, pAuthzSvc, pServerPrincName, pAuthnLevel, pImpLevel, pPrivs, pCapabilities))
    fun QueryBlanket(pAuthnSvc: CValuesRef<*>?, pAuthzSvc: CValuesRef<*>?, pServerPrincName: CValuesRef<*>?, pAuthnLevel: CValuesRef<*>?, pImpLevel: CValuesRef<*>?, pPrivs: CValuesRef<*>?, pCapabilities: CValuesRef<*>?): Int = memScoped { QueryBlanket(pAuthnSvc?.getPointer(this), pAuthzSvc?.getPointer(this), pServerPrincName?.getPointer(this), pAuthnLevel?.getPointer(this), pImpLevel?.getPointer(this), pPrivs?.getPointer(this), pCapabilities?.getPointer(this)) }
    fun ImpersonateClient(): Int = checkHresult(abiIServerSecurity_4(ptr))
    fun RevertToSelf(): Int = checkHresult(abiIServerSecurity_5(ptr))
    fun IsImpersonating(): Int = abiIServerSecurity_6(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13eu, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IServerSecurityImpl {
    fun QueryBlanket(pAuthnSvc: COpaquePointer?, pAuthzSvc: COpaquePointer?, pServerPrincName: COpaquePointer?, pAuthnLevel: COpaquePointer?, pImpLevel: COpaquePointer?, pPrivs: COpaquePointer?, pCapabilities: COpaquePointer?): Int
    fun ImpersonateClient(): Int
    fun RevertToSelf(): Int
    fun IsImpersonating(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13eu, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x13eu, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IServerSecurityImpl).QueryBlanket(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IServerSecurityImpl).ImpersonateClient() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IServerSecurityImpl).RevertToSelf() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IServerSecurityImpl).IsImpersonating() } },
            ))
        }
    }
}

private fun abiIServiceProvider_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IServiceProvider(ptr: COpaquePointer) : IUnknown(ptr) {
    fun QueryService(guidService: CPointer<*>?, riid: CPointer<*>?, ppvObject: CPointer<*>?): Int = checkHresult(abiIServiceProvider_3(ptr, guidService, riid, ppvObject))
    fun QueryService(guidService: CValuesRef<*>?, riid: CValuesRef<*>?, ppvObject: CValuesRef<*>?): Int = memScoped { QueryService(guidService?.getPointer(this), riid?.getPointer(this), ppvObject?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d5140c1u, 0x7436u, 0x11ceu, 0x803400aa006009fauL)
    }
}

interface IServiceProviderImpl {
    fun QueryService(guidService: COpaquePointer?, riid: COpaquePointer?, ppvObject: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d5140c1u, 0x7436u, 0x11ceu, 0x803400aa006009fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6d5140c1u, 0x7436u, 0x11ceu, 0x803400aa006009fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IServiceProviderImpl).QueryService(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIStdMarshalInfo_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IStdMarshalInfo(ptr: COpaquePointer) : IUnknown(ptr) {
    fun GetClassForHandler(dwDestContext: UInt, pvDestContext: CPointer<*>?, pClsid: CPointer<*>?): Int = checkHresult(abiIStdMarshalInfo_3(ptr, dwDestContext, pvDestContext, pClsid))
    fun GetClassForHandler(dwDestContext: UInt, pvDestContext: CValuesRef<*>?, pClsid: CValuesRef<*>?): Int = memScoped { GetClassForHandler(dwDestContext, pvDestContext?.getPointer(this), pClsid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x18u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IStdMarshalInfoImpl {
    fun GetClassForHandler(dwDestContext: UInt, pvDestContext: COpaquePointer?, pClsid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x18u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x18u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IStdMarshalInfoImpl).GetClassForHandler(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIStream_5(self: COpaquePointer?, a0: Long, a1: UInt, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiIStream_6(self: COpaquePointer?, a0: ULong): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIStream_7(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), address(a2), address(a3))

private fun abiIStream_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStream_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIStream_10(self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), a2.toInt())

private fun abiIStream_11(self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), a2.toInt())

private fun abiIStream_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIStream_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IStream(ptr: COpaquePointer) : ISequentialStream(ptr) {
    fun Seek(dlibMove: Long, dwOrigin: UInt, plibNewPosition: CPointer<*>?): Int = checkHresult(abiIStream_5(ptr, dlibMove, dwOrigin, plibNewPosition))
    fun Seek(dlibMove: Long, dwOrigin: UInt, plibNewPosition: CValuesRef<*>?): Int = memScoped { Seek(dlibMove, dwOrigin, plibNewPosition?.getPointer(this)) }
    fun SetSize(libNewSize: ULong): Int = checkHresult(abiIStream_6(ptr, libNewSize))
    fun CopyTo(pstm: CPointer<*>?, cb: ULong, pcbRead: CPointer<*>?, pcbWritten: CPointer<*>?): Int = checkHresult(abiIStream_7(ptr, pstm, cb, pcbRead, pcbWritten))
    fun CopyTo(pstm: CValuesRef<*>?, cb: ULong, pcbRead: CValuesRef<*>?, pcbWritten: CValuesRef<*>?): Int = memScoped { CopyTo(pstm?.getPointer(this), cb, pcbRead?.getPointer(this), pcbWritten?.getPointer(this)) }
    fun Commit(grfCommitFlags: UInt): Int = checkHresult(abiIStream_8(ptr, grfCommitFlags))
    fun Revert(): Int = checkHresult(abiIStream_9(ptr))
    fun LockRegion(libOffset: ULong, cb: ULong, dwLockType: UInt): Int = checkHresult(abiIStream_10(ptr, libOffset, cb, dwLockType))
    fun UnlockRegion(libOffset: ULong, cb: ULong, dwLockType: UInt): Int = checkHresult(abiIStream_11(ptr, libOffset, cb, dwLockType))
    fun Stat(pstatstg: CPointer<*>?, grfStatFlag: UInt): Int = checkHresult(abiIStream_12(ptr, pstatstg, grfStatFlag))
    fun Stat(pstatstg: CValuesRef<*>?, grfStatFlag: UInt): Int = memScoped { Stat(pstatstg?.getPointer(this), grfStatFlag) }
    fun Clone(ppstm: CPointer<*>?): Int = checkHresult(abiIStream_13(ptr, ppstm))
    fun Clone(ppstm: CValuesRef<*>?): Int = memScoped { Clone(ppstm?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcu, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IStreamImpl : ISequentialStreamImpl {
    fun Seek(dlibMove: Long, dwOrigin: UInt, plibNewPosition: COpaquePointer?): Int
    fun SetSize(libNewSize: ULong): Int
    fun CopyTo(pstm: COpaquePointer?, cb: ULong, pcbRead: COpaquePointer?, pcbWritten: COpaquePointer?): Int
    fun Commit(grfCommitFlags: UInt): Int
    fun Revert(): Int
    fun LockRegion(libOffset: ULong, cb: ULong, dwLockType: UInt): Int
    fun UnlockRegion(libOffset: ULong, cb: ULong, dwLockType: UInt): Int
    fun Stat(pstatstg: COpaquePointer?, grfStatFlag: UInt): Int
    fun Clone(ppstm: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcu, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcu, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0xc733a30u, 0x2a1cu, 0x11ceu, 0xade500aa0044773duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IStreamImpl).Read(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IStreamImpl).Write(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IStreamImpl).Seek(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IStreamImpl).SetSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IStreamImpl).CopyTo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IStreamImpl).Commit(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IStreamImpl).Revert() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt -> implemented(self) { (it as IStreamImpl).LockRegion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt -> implemented(self) { (it as IStreamImpl).UnlockRegion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IStreamImpl).Stat(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStreamImpl).Clone(a0) } },
            ))
        }
    }
}

open class ISupportActivateAsActivatorPackaged(ptr: COpaquePointer) : IUnknown(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x765d1df2u, 0xf0afu, 0x4ef8u, 0xaa5084789ca330eduL)
    }
}

interface ISupportActivateAsActivatorPackagedImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x765d1df2u, 0xf0afu, 0x4ef8u, 0xaa5084789ca330eduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x765d1df2u, 0xf0afu, 0x4ef8u, 0xaa5084789ca330eduL)), listOf(
            ))
        }
    }
}

open class ISupportActivationFromPackage(ptr: COpaquePointer) : IUnknown(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa18aae5u, 0x5caau, 0x48c5u, 0xa9f46e46dcd58ad5uL)
    }
}

interface ISupportActivationFromPackageImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa18aae5u, 0x5caau, 0x48c5u, 0xa9f46e46dcd58ad5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa18aae5u, 0x5caau, 0x48c5u, 0xa9f46e46dcd58ad5uL)), listOf(
            ))
        }
    }
}

open class ISupportAllowLowerTrustActivation(ptr: COpaquePointer) : IUnknown(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe9956ef2u, 0x3828u, 0x4b4bu, 0x8fa97db61dee4954uL)
    }
}

interface ISupportAllowLowerTrustActivationImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe9956ef2u, 0x3828u, 0x4b4bu, 0x8fa97db61dee4954uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe9956ef2u, 0x3828u, 0x4b4bu, 0x8fa97db61dee4954uL)), listOf(
            ))
        }
    }
}

open class ISupportCoAddComDependencyOnPackage(ptr: COpaquePointer) : IUnknown(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8059efcu, 0x4e98u, 0x4fd0u, 0xbfc644190b80b823uL)
    }
}

interface ISupportCoAddComDependencyOnPackageImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8059efcu, 0x4e98u, 0x4fd0u, 0xbfc644190b80b823uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc8059efcu, 0x4e98u, 0x4fd0u, 0xbfc644190b80b823uL)), listOf(
            ))
        }
    }
}

open class ISupportDoNotElevateServerActivation(ptr: COpaquePointer) : IUnknown(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40aefe22u, 0x3ff6u, 0x43dcu, 0x8108c8c402d57b5cuL)
    }
}

interface ISupportDoNotElevateServerActivationImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40aefe22u, 0x3ff6u, 0x43dcu, 0x8108c8c402d57b5cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x40aefe22u, 0x3ff6u, 0x43dcu, 0x8108c8c402d57b5cuL)), listOf(
            ))
        }
    }
}

private fun abiISupportErrorInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISupportErrorInfo(ptr: COpaquePointer) : IUnknown(ptr) {
    fun InterfaceSupportsErrorInfo(riid: CPointer<*>?): Int = checkHresult(abiISupportErrorInfo_3(ptr, riid))
    fun InterfaceSupportsErrorInfo(riid: CValuesRef<*>?): Int = memScoped { InterfaceSupportsErrorInfo(riid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdf0b3d60u, 0x548fu, 0x101bu, 0x8e6508002b2bd119uL)
    }
}

interface ISupportErrorInfoImpl {
    fun InterfaceSupportsErrorInfo(riid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdf0b3d60u, 0x548fu, 0x101bu, 0x8e6508002b2bd119uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdf0b3d60u, 0x548fu, 0x101bu, 0x8e6508002b2bd119uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISupportErrorInfoImpl).InterfaceSupportsErrorInfo(a0) } },
            ))
        }
    }
}

open class ISupportPackagedComElevationEnabledClasses(ptr: COpaquePointer) : IUnknown(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb4219019u, 0xf712u, 0x4d4fu, 0xade7f468276af0b8uL)
    }
}

interface ISupportPackagedComElevationEnabledClassesImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb4219019u, 0xf712u, 0x4d4fu, 0xade7f468276af0b8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb4219019u, 0xf712u, 0x4d4fu, 0xade7f468276af0b8uL)), listOf(
            ))
        }
    }
}

open class ISupportPackagedComRegistrationVisibility(ptr: COpaquePointer) : IUnknown(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8dc3444eu, 0xc7eeu, 0x449au, 0x9fb8b9173988d66auL)
    }
}

interface ISupportPackagedComRegistrationVisibilityImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8dc3444eu, 0xc7eeu, 0x449au, 0x9fb8b9173988d66auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8dc3444eu, 0xc7eeu, 0x449au, 0x9fb8b9173988d66auL)), listOf(
            ))
        }
    }
}

open class ISupportServerMustBeEqualOrGreaterPrivilegeActivation(ptr: COpaquePointer) : IUnknown(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5bdb3ee2u, 0x46bcu, 0x4313u, 0xb5fb801c360ba5f9uL)
    }
}

interface ISupportServerMustBeEqualOrGreaterPrivilegeActivationImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5bdb3ee2u, 0x46bcu, 0x4313u, 0xb5fb801c360ba5f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5bdb3ee2u, 0x46bcu, 0x4313u, 0xb5fb801c360ba5f9uL)), listOf(
            ))
        }
    }
}

private fun abiISurrogate_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISurrogate_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ISurrogate(ptr: COpaquePointer) : IUnknown(ptr) {
    fun LoadDllServer(Clsid: CPointer<*>?): Int = checkHresult(abiISurrogate_3(ptr, Clsid))
    fun LoadDllServer(Clsid: CValuesRef<*>?): Int = memScoped { LoadDllServer(Clsid?.getPointer(this)) }
    fun FreeSurrogate(): Int = checkHresult(abiISurrogate_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x22u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface ISurrogateImpl {
    fun LoadDllServer(Clsid: COpaquePointer?): Int
    fun FreeSurrogate(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x22u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x22u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISurrogateImpl).LoadDllServer(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISurrogateImpl).FreeSurrogate() } },
            ))
        }
    }
}

private fun abiISurrogateService_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISurrogateService_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISurrogateService_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISurrogateService_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISurrogateService_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class ISurrogateService(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Init(rguidProcessID: CPointer<*>?, pProcessLock: CPointer<*>?, pfApplicationAware: CPointer<*>?): Int = checkHresult(abiISurrogateService_3(ptr, rguidProcessID, pProcessLock, pfApplicationAware))
    fun Init(rguidProcessID: CValuesRef<*>?, pProcessLock: CValuesRef<*>?, pfApplicationAware: CValuesRef<*>?): Int = memScoped { Init(rguidProcessID?.getPointer(this), pProcessLock?.getPointer(this), pfApplicationAware?.getPointer(this)) }
    fun ApplicationLaunch(rguidApplID: CPointer<*>?, appType: Int): Int = checkHresult(abiISurrogateService_4(ptr, rguidApplID, appType))
    fun ApplicationLaunch(rguidApplID: CValuesRef<*>?, appType: Int): Int = memScoped { ApplicationLaunch(rguidApplID?.getPointer(this), appType) }
    fun ApplicationFree(rguidApplID: CPointer<*>?): Int = checkHresult(abiISurrogateService_5(ptr, rguidApplID))
    fun ApplicationFree(rguidApplID: CValuesRef<*>?): Int = memScoped { ApplicationFree(rguidApplID?.getPointer(this)) }
    fun CatalogRefresh(ulReserved: UInt): Int = checkHresult(abiISurrogateService_6(ptr, ulReserved))
    fun ProcessShutdown(shutdownType: Int): Int = checkHresult(abiISurrogateService_7(ptr, shutdownType))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d4u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface ISurrogateServiceImpl {
    fun Init(rguidProcessID: COpaquePointer?, pProcessLock: COpaquePointer?, pfApplicationAware: COpaquePointer?): Int
    fun ApplicationLaunch(rguidApplID: COpaquePointer?, appType: Int): Int
    fun ApplicationFree(rguidApplID: COpaquePointer?): Int
    fun CatalogRefresh(ulReserved: UInt): Int
    fun ProcessShutdown(shutdownType: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d4u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1d4u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISurrogateServiceImpl).Init(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISurrogateServiceImpl).ApplicationLaunch(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISurrogateServiceImpl).ApplicationFree(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISurrogateServiceImpl).CatalogRefresh(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISurrogateServiceImpl).ProcessShutdown(a0) } },
            ))
        }
    }
}

private fun abiISynchronize_3(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiISynchronize_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISynchronize_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ISynchronize(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Wait(dwFlags: UInt, dwMilliseconds: UInt): Int = checkHresult(abiISynchronize_3(ptr, dwFlags, dwMilliseconds))
    fun Signal(): Int = checkHresult(abiISynchronize_4(ptr))
    fun Reset(): Int = checkHresult(abiISynchronize_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface ISynchronizeImpl {
    fun Wait(dwFlags: UInt, dwMilliseconds: UInt): Int
    fun Signal(): Int
    fun Reset(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x30u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as ISynchronizeImpl).Wait(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISynchronizeImpl).Signal() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISynchronizeImpl).Reset() } },
            ))
        }
    }
}

private fun abiISynchronizeContainer_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISynchronizeContainer_4(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

open class ISynchronizeContainer(ptr: COpaquePointer) : IUnknown(ptr) {
    fun AddSynchronize(pSync: CPointer<*>?): Int = checkHresult(abiISynchronizeContainer_3(ptr, pSync))
    fun AddSynchronize(pSync: CValuesRef<*>?): Int = memScoped { AddSynchronize(pSync?.getPointer(this)) }
    fun WaitMultiple(dwFlags: UInt, dwTimeOut: UInt, ppSync: CPointer<*>?): Int = checkHresult(abiISynchronizeContainer_4(ptr, dwFlags, dwTimeOut, ppSync))
    fun WaitMultiple(dwFlags: UInt, dwTimeOut: UInt, ppSync: CValuesRef<*>?): Int = memScoped { WaitMultiple(dwFlags, dwTimeOut, ppSync?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface ISynchronizeContainerImpl {
    fun AddSynchronize(pSync: COpaquePointer?): Int
    fun WaitMultiple(dwFlags: UInt, dwTimeOut: UInt, ppSync: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x33u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISynchronizeContainerImpl).AddSynchronize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISynchronizeContainerImpl).WaitMultiple(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiISynchronizeEvent_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISynchronizeEvent(ptr: COpaquePointer) : ISynchronizeHandle(ptr) {
    fun SetEventHandle(ph: CPointer<*>?): Int = checkHresult(abiISynchronizeEvent_4(ptr, ph))
    fun SetEventHandle(ph: CValuesRef<*>?): Int = memScoped { SetEventHandle(ph?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x32u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface ISynchronizeEventImpl : ISynchronizeHandleImpl {
    fun SetEventHandle(ph: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x32u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x32u, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0x31u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISynchronizeEventImpl).GetHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISynchronizeEventImpl).SetEventHandle(a0) } },
            ))
        }
    }
}

private fun abiISynchronizeHandle_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISynchronizeHandle(ptr: COpaquePointer) : IUnknown(ptr) {
    fun GetHandle(ph: CPointer<*>?): Int = checkHresult(abiISynchronizeHandle_3(ptr, ph))
    fun GetHandle(ph: CValuesRef<*>?): Int = memScoped { GetHandle(ph?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x31u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface ISynchronizeHandleImpl {
    fun GetHandle(ph: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x31u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x31u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISynchronizeHandleImpl).GetHandle(a0) } },
            ))
        }
    }
}

private fun abiISynchronizeMutex_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ISynchronizeMutex(ptr: COpaquePointer) : ISynchronize(ptr) {
    fun ReleaseMutex(): Int = checkHresult(abiISynchronizeMutex_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x25u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface ISynchronizeMutexImpl : ISynchronizeImpl {
    fun ReleaseMutex(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x25u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x25u, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0x30u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as ISynchronizeMutexImpl).Wait(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISynchronizeMutexImpl).Signal() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISynchronizeMutexImpl).Reset() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISynchronizeMutexImpl).ReleaseMutex() } },
            ))
        }
    }
}

private fun abiITimeAndNoticeControl_3(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

open class ITimeAndNoticeControl(ptr: COpaquePointer) : IUnknown(ptr) {
    fun SuppressChanges(res1: UInt, res2: UInt): Int = checkHresult(abiITimeAndNoticeControl_3(ptr, res1, res2))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc0bf6aeu, 0x8878u, 0x11d1u, 0x83e900c04fc2c6d4uL)
    }
}

interface ITimeAndNoticeControlImpl {
    fun SuppressChanges(res1: UInt, res2: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc0bf6aeu, 0x8878u, 0x11d1u, 0x83e900c04fc2c6d4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbc0bf6aeu, 0x8878u, 0x11d1u, 0x83e900c04fc2c6d4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as ITimeAndNoticeControlImpl).SuppressChanges(a0, a1) } },
            ))
        }
    }
}

private fun abiITypeComp_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UShort, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4), address(a5))

private fun abiITypeComp_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

open class ITypeComp(ptr: COpaquePointer) : IUnknown(ptr) {
    fun Bind(szName: CPointer<*>?, lHashVal: UInt, wFlags: UShort, ppTInfo: CPointer<*>?, pDescKind: CPointer<*>?, pBindPtr: CPointer<*>?): Int = checkHresult(abiITypeComp_3(ptr, szName, lHashVal, wFlags, ppTInfo, pDescKind, pBindPtr))
    fun Bind(szName: CValuesRef<*>?, lHashVal: UInt, wFlags: UShort, ppTInfo: CValuesRef<*>?, pDescKind: CValuesRef<*>?, pBindPtr: CValuesRef<*>?): Int = memScoped { Bind(szName?.getPointer(this), lHashVal, wFlags, ppTInfo?.getPointer(this), pDescKind?.getPointer(this), pBindPtr?.getPointer(this)) }
    fun BindType(szName: CPointer<*>?, lHashVal: UInt, ppTInfo: CPointer<*>?, ppTComp: CPointer<*>?): Int = checkHresult(abiITypeComp_4(ptr, szName, lHashVal, ppTInfo, ppTComp))
    fun BindType(szName: CValuesRef<*>?, lHashVal: UInt, ppTInfo: CValuesRef<*>?, ppTComp: CValuesRef<*>?): Int = memScoped { BindType(szName?.getPointer(this), lHashVal, ppTInfo?.getPointer(this), ppTComp?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20403u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface ITypeCompImpl {
    fun Bind(szName: COpaquePointer?, lHashVal: UInt, wFlags: UShort, ppTInfo: COpaquePointer?, pDescKind: COpaquePointer?, pBindPtr: COpaquePointer?): Int
    fun BindType(szName: COpaquePointer?, lHashVal: UInt, ppTInfo: COpaquePointer?, ppTComp: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20403u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x20403u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UShort, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ITypeCompImpl).Bind(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITypeCompImpl).BindType(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiITypeInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypeInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypeInfo_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITypeInfo_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITypeInfo_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1), a2.toInt(), address(a3))

private fun abiITypeInfo_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITypeInfo_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITypeInfo_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiITypeInfo_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UShort, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), address(a3), address(a4), address(a5), address(a6))

private fun abiITypeInfo_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4))

private fun abiITypeInfo_13(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3), address(a4))

private fun abiITypeInfo_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITypeInfo_15(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiITypeInfo_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITypeInfo_17(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITypeInfo_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypeInfo_19(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 19).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiITypeInfo_20(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 20).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiITypeInfo_21(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 21).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ITypeInfo(ptr: COpaquePointer) : IUnknown(ptr) {
    fun GetTypeAttr(ppTypeAttr: CPointer<*>?): Int = checkHresult(abiITypeInfo_3(ptr, ppTypeAttr))
    fun GetTypeAttr(ppTypeAttr: CValuesRef<*>?): Int = memScoped { GetTypeAttr(ppTypeAttr?.getPointer(this)) }
    fun GetTypeComp(ppTComp: CPointer<*>?): Int = checkHresult(abiITypeInfo_4(ptr, ppTComp))
    fun GetTypeComp(ppTComp: CValuesRef<*>?): Int = memScoped { GetTypeComp(ppTComp?.getPointer(this)) }
    fun GetFuncDesc(index: UInt, ppFuncDesc: CPointer<*>?): Int = checkHresult(abiITypeInfo_5(ptr, index, ppFuncDesc))
    fun GetFuncDesc(index: UInt, ppFuncDesc: CValuesRef<*>?): Int = memScoped { GetFuncDesc(index, ppFuncDesc?.getPointer(this)) }
    fun GetVarDesc(index: UInt, ppVarDesc: CPointer<*>?): Int = checkHresult(abiITypeInfo_6(ptr, index, ppVarDesc))
    fun GetVarDesc(index: UInt, ppVarDesc: CValuesRef<*>?): Int = memScoped { GetVarDesc(index, ppVarDesc?.getPointer(this)) }
    fun GetNames(memid: Int, rgBstrNames: CPointer<*>?, cMaxNames: UInt, pcNames: CPointer<*>?): Int = checkHresult(abiITypeInfo_7(ptr, memid, rgBstrNames, cMaxNames, pcNames))
    fun GetNames(memid: Int, rgBstrNames: CValuesRef<*>?, cMaxNames: UInt, pcNames: CValuesRef<*>?): Int = memScoped { GetNames(memid, rgBstrNames?.getPointer(this), cMaxNames, pcNames?.getPointer(this)) }
    fun GetRefTypeOfImplType(index: UInt, pRefType: CPointer<*>?): Int = checkHresult(abiITypeInfo_8(ptr, index, pRefType))
    fun GetRefTypeOfImplType(index: UInt, pRefType: CValuesRef<*>?): Int = memScoped { GetRefTypeOfImplType(index, pRefType?.getPointer(this)) }
    fun GetImplTypeFlags(index: UInt, pImplTypeFlags: CPointer<*>?): Int = checkHresult(abiITypeInfo_9(ptr, index, pImplTypeFlags))
    fun GetImplTypeFlags(index: UInt, pImplTypeFlags: CValuesRef<*>?): Int = memScoped { GetImplTypeFlags(index, pImplTypeFlags?.getPointer(this)) }
    fun GetIDsOfNames(rgszNames: CPointer<*>?, cNames: UInt, pMemId: CPointer<*>?): Int = checkHresult(abiITypeInfo_10(ptr, rgszNames, cNames, pMemId))
    fun GetIDsOfNames(rgszNames: CValuesRef<*>?, cNames: UInt, pMemId: CValuesRef<*>?): Int = memScoped { GetIDsOfNames(rgszNames?.getPointer(this), cNames, pMemId?.getPointer(this)) }
    fun Invoke(pvInstance: CPointer<*>?, memid: Int, wFlags: UShort, pDispParams: CPointer<*>?, pVarResult: CPointer<*>?, pExcepInfo: CPointer<*>?, puArgErr: CPointer<*>?): Int = checkHresult(abiITypeInfo_11(ptr, pvInstance, memid, wFlags, pDispParams, pVarResult, pExcepInfo, puArgErr))
    fun Invoke(pvInstance: CValuesRef<*>?, memid: Int, wFlags: UShort, pDispParams: CValuesRef<*>?, pVarResult: CValuesRef<*>?, pExcepInfo: CValuesRef<*>?, puArgErr: CValuesRef<*>?): Int = memScoped { Invoke(pvInstance?.getPointer(this), memid, wFlags, pDispParams?.getPointer(this), pVarResult?.getPointer(this), pExcepInfo?.getPointer(this), puArgErr?.getPointer(this)) }
    fun GetDocumentation(memid: Int, pBstrName: CPointer<*>?, pBstrDocString: CPointer<*>?, pdwHelpContext: CPointer<*>?, pBstrHelpFile: CPointer<*>?): Int = checkHresult(abiITypeInfo_12(ptr, memid, pBstrName, pBstrDocString, pdwHelpContext, pBstrHelpFile))
    fun GetDocumentation(memid: Int, pBstrName: CValuesRef<*>?, pBstrDocString: CValuesRef<*>?, pdwHelpContext: CValuesRef<*>?, pBstrHelpFile: CValuesRef<*>?): Int = memScoped { GetDocumentation(memid, pBstrName?.getPointer(this), pBstrDocString?.getPointer(this), pdwHelpContext?.getPointer(this), pBstrHelpFile?.getPointer(this)) }
    fun GetDllEntry(memid: Int, invKind: Int, pBstrDllName: CPointer<*>?, pBstrName: CPointer<*>?, pwOrdinal: CPointer<*>?): Int = checkHresult(abiITypeInfo_13(ptr, memid, invKind, pBstrDllName, pBstrName, pwOrdinal))
    fun GetDllEntry(memid: Int, invKind: Int, pBstrDllName: CValuesRef<*>?, pBstrName: CValuesRef<*>?, pwOrdinal: CValuesRef<*>?): Int = memScoped { GetDllEntry(memid, invKind, pBstrDllName?.getPointer(this), pBstrName?.getPointer(this), pwOrdinal?.getPointer(this)) }
    fun GetRefTypeInfo(hRefType: UInt, ppTInfo: CPointer<*>?): Int = checkHresult(abiITypeInfo_14(ptr, hRefType, ppTInfo))
    fun GetRefTypeInfo(hRefType: UInt, ppTInfo: CValuesRef<*>?): Int = memScoped { GetRefTypeInfo(hRefType, ppTInfo?.getPointer(this)) }
    fun AddressOfMember(memid: Int, invKind: Int, ppv: CPointer<*>?): Int = checkHresult(abiITypeInfo_15(ptr, memid, invKind, ppv))
    fun AddressOfMember(memid: Int, invKind: Int, ppv: CValuesRef<*>?): Int = memScoped { AddressOfMember(memid, invKind, ppv?.getPointer(this)) }
    fun CreateInstance(pUnkOuter: CPointer<*>?, riid: CPointer<*>?, ppvObj: CPointer<*>?): Int = checkHresult(abiITypeInfo_16(ptr, pUnkOuter, riid, ppvObj))
    fun CreateInstance(pUnkOuter: CValuesRef<*>?, riid: CValuesRef<*>?, ppvObj: CValuesRef<*>?): Int = memScoped { CreateInstance(pUnkOuter?.getPointer(this), riid?.getPointer(this), ppvObj?.getPointer(this)) }
    fun GetMops(memid: Int, pBstrMops: CPointer<*>?): Int = checkHresult(abiITypeInfo_17(ptr, memid, pBstrMops))
    fun GetMops(memid: Int, pBstrMops: CValuesRef<*>?): Int = memScoped { GetMops(memid, pBstrMops?.getPointer(this)) }
    fun GetContainingTypeLib(ppTLib: CPointer<*>?, pIndex: CPointer<*>?): Int = checkHresult(abiITypeInfo_18(ptr, ppTLib, pIndex))
    fun GetContainingTypeLib(ppTLib: CValuesRef<*>?, pIndex: CValuesRef<*>?): Int = memScoped { GetContainingTypeLib(ppTLib?.getPointer(this), pIndex?.getPointer(this)) }
    fun ReleaseTypeAttr(pTypeAttr: CPointer<*>?): Unit = abiITypeInfo_19(ptr, pTypeAttr)
    fun ReleaseTypeAttr(pTypeAttr: CValuesRef<*>?): Unit = memScoped { ReleaseTypeAttr(pTypeAttr?.getPointer(this)) }
    fun ReleaseFuncDesc(pFuncDesc: CPointer<*>?): Unit = abiITypeInfo_20(ptr, pFuncDesc)
    fun ReleaseFuncDesc(pFuncDesc: CValuesRef<*>?): Unit = memScoped { ReleaseFuncDesc(pFuncDesc?.getPointer(this)) }
    fun ReleaseVarDesc(pVarDesc: CPointer<*>?): Unit = abiITypeInfo_21(ptr, pVarDesc)
    fun ReleaseVarDesc(pVarDesc: CValuesRef<*>?): Unit = memScoped { ReleaseVarDesc(pVarDesc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20401u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface ITypeInfoImpl {
    fun GetTypeAttr(ppTypeAttr: COpaquePointer?): Int
    fun GetTypeComp(ppTComp: COpaquePointer?): Int
    fun GetFuncDesc(index: UInt, ppFuncDesc: COpaquePointer?): Int
    fun GetVarDesc(index: UInt, ppVarDesc: COpaquePointer?): Int
    fun GetNames(memid: Int, rgBstrNames: COpaquePointer?, cMaxNames: UInt, pcNames: COpaquePointer?): Int
    fun GetRefTypeOfImplType(index: UInt, pRefType: COpaquePointer?): Int
    fun GetImplTypeFlags(index: UInt, pImplTypeFlags: COpaquePointer?): Int
    fun GetIDsOfNames(rgszNames: COpaquePointer?, cNames: UInt, pMemId: COpaquePointer?): Int
    fun Invoke(pvInstance: COpaquePointer?, memid: Int, wFlags: UShort, pDispParams: COpaquePointer?, pVarResult: COpaquePointer?, pExcepInfo: COpaquePointer?, puArgErr: COpaquePointer?): Int
    fun GetDocumentation(memid: Int, pBstrName: COpaquePointer?, pBstrDocString: COpaquePointer?, pdwHelpContext: COpaquePointer?, pBstrHelpFile: COpaquePointer?): Int
    fun GetDllEntry(memid: Int, invKind: Int, pBstrDllName: COpaquePointer?, pBstrName: COpaquePointer?, pwOrdinal: COpaquePointer?): Int
    fun GetRefTypeInfo(hRefType: UInt, ppTInfo: COpaquePointer?): Int
    fun AddressOfMember(memid: Int, invKind: Int, ppv: COpaquePointer?): Int
    fun CreateInstance(pUnkOuter: COpaquePointer?, riid: COpaquePointer?, ppvObj: COpaquePointer?): Int
    fun GetMops(memid: Int, pBstrMops: COpaquePointer?): Int
    fun GetContainingTypeLib(ppTLib: COpaquePointer?, pIndex: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20401u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x20401u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITypeInfoImpl).GetTypeAttr(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITypeInfoImpl).GetTypeComp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITypeInfoImpl).GetFuncDesc(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITypeInfoImpl).GetVarDesc(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ITypeInfoImpl).GetNames(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITypeInfoImpl).GetRefTypeOfImplType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITypeInfoImpl).GetImplTypeFlags(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITypeInfoImpl).GetIDsOfNames(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: UShort, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ITypeInfoImpl).Invoke(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITypeInfoImpl).GetDocumentation(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITypeInfoImpl).GetDllEntry(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITypeInfoImpl).GetRefTypeInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITypeInfoImpl).AddressOfMember(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITypeInfoImpl).CreateInstance(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITypeInfoImpl).GetMops(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITypeInfoImpl).GetContainingTypeLib(a0, a1) } },
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiITypeInfo2_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypeInfo2_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypeInfo2_24(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiITypeInfo2_25(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITypeInfo2_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypeInfo2_27(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiITypeInfo2_28(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiITypeInfo2_29(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiITypeInfo2_30(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiITypeInfo2_31(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2), address(a3), address(a4))

private fun abiITypeInfo2_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypeInfo2_33(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITypeInfo2_34(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiITypeInfo2_35(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITypeInfo2_36(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class ITypeInfo2(ptr: COpaquePointer) : ITypeInfo(ptr) {
    fun GetTypeKind(pTypeKind: CPointer<*>?): Int = checkHresult(abiITypeInfo2_22(ptr, pTypeKind))
    fun GetTypeKind(pTypeKind: CValuesRef<*>?): Int = memScoped { GetTypeKind(pTypeKind?.getPointer(this)) }
    fun GetTypeFlags(pTypeFlags: CPointer<*>?): Int = checkHresult(abiITypeInfo2_23(ptr, pTypeFlags))
    fun GetTypeFlags(pTypeFlags: CValuesRef<*>?): Int = memScoped { GetTypeFlags(pTypeFlags?.getPointer(this)) }
    fun GetFuncIndexOfMemId(memid: Int, invKind: Int, pFuncIndex: CPointer<*>?): Int = checkHresult(abiITypeInfo2_24(ptr, memid, invKind, pFuncIndex))
    fun GetFuncIndexOfMemId(memid: Int, invKind: Int, pFuncIndex: CValuesRef<*>?): Int = memScoped { GetFuncIndexOfMemId(memid, invKind, pFuncIndex?.getPointer(this)) }
    fun GetVarIndexOfMemId(memid: Int, pVarIndex: CPointer<*>?): Int = checkHresult(abiITypeInfo2_25(ptr, memid, pVarIndex))
    fun GetVarIndexOfMemId(memid: Int, pVarIndex: CValuesRef<*>?): Int = memScoped { GetVarIndexOfMemId(memid, pVarIndex?.getPointer(this)) }
    fun GetCustData(guid: CPointer<*>?, pVarVal: CPointer<*>?): Int = checkHresult(abiITypeInfo2_26(ptr, guid, pVarVal))
    fun GetCustData(guid: CValuesRef<*>?, pVarVal: CValuesRef<*>?): Int = memScoped { GetCustData(guid?.getPointer(this), pVarVal?.getPointer(this)) }
    fun GetFuncCustData(index: UInt, guid: CPointer<*>?, pVarVal: CPointer<*>?): Int = checkHresult(abiITypeInfo2_27(ptr, index, guid, pVarVal))
    fun GetFuncCustData(index: UInt, guid: CValuesRef<*>?, pVarVal: CValuesRef<*>?): Int = memScoped { GetFuncCustData(index, guid?.getPointer(this), pVarVal?.getPointer(this)) }
    fun GetParamCustData(indexFunc: UInt, indexParam: UInt, guid: CPointer<*>?, pVarVal: CPointer<*>?): Int = checkHresult(abiITypeInfo2_28(ptr, indexFunc, indexParam, guid, pVarVal))
    fun GetParamCustData(indexFunc: UInt, indexParam: UInt, guid: CValuesRef<*>?, pVarVal: CValuesRef<*>?): Int = memScoped { GetParamCustData(indexFunc, indexParam, guid?.getPointer(this), pVarVal?.getPointer(this)) }
    fun GetVarCustData(index: UInt, guid: CPointer<*>?, pVarVal: CPointer<*>?): Int = checkHresult(abiITypeInfo2_29(ptr, index, guid, pVarVal))
    fun GetVarCustData(index: UInt, guid: CValuesRef<*>?, pVarVal: CValuesRef<*>?): Int = memScoped { GetVarCustData(index, guid?.getPointer(this), pVarVal?.getPointer(this)) }
    fun GetImplTypeCustData(index: UInt, guid: CPointer<*>?, pVarVal: CPointer<*>?): Int = checkHresult(abiITypeInfo2_30(ptr, index, guid, pVarVal))
    fun GetImplTypeCustData(index: UInt, guid: CValuesRef<*>?, pVarVal: CValuesRef<*>?): Int = memScoped { GetImplTypeCustData(index, guid?.getPointer(this), pVarVal?.getPointer(this)) }
    fun GetDocumentation2(memid: Int, lcid: UInt, pbstrHelpString: CPointer<*>?, pdwHelpStringContext: CPointer<*>?, pbstrHelpStringDll: CPointer<*>?): Int = checkHresult(abiITypeInfo2_31(ptr, memid, lcid, pbstrHelpString, pdwHelpStringContext, pbstrHelpStringDll))
    fun GetDocumentation2(memid: Int, lcid: UInt, pbstrHelpString: CValuesRef<*>?, pdwHelpStringContext: CValuesRef<*>?, pbstrHelpStringDll: CValuesRef<*>?): Int = memScoped { GetDocumentation2(memid, lcid, pbstrHelpString?.getPointer(this), pdwHelpStringContext?.getPointer(this), pbstrHelpStringDll?.getPointer(this)) }
    fun GetAllCustData(pCustData: CPointer<*>?): Int = checkHresult(abiITypeInfo2_32(ptr, pCustData))
    fun GetAllCustData(pCustData: CValuesRef<*>?): Int = memScoped { GetAllCustData(pCustData?.getPointer(this)) }
    fun GetAllFuncCustData(index: UInt, pCustData: CPointer<*>?): Int = checkHresult(abiITypeInfo2_33(ptr, index, pCustData))
    fun GetAllFuncCustData(index: UInt, pCustData: CValuesRef<*>?): Int = memScoped { GetAllFuncCustData(index, pCustData?.getPointer(this)) }
    fun GetAllParamCustData(indexFunc: UInt, indexParam: UInt, pCustData: CPointer<*>?): Int = checkHresult(abiITypeInfo2_34(ptr, indexFunc, indexParam, pCustData))
    fun GetAllParamCustData(indexFunc: UInt, indexParam: UInt, pCustData: CValuesRef<*>?): Int = memScoped { GetAllParamCustData(indexFunc, indexParam, pCustData?.getPointer(this)) }
    fun GetAllVarCustData(index: UInt, pCustData: CPointer<*>?): Int = checkHresult(abiITypeInfo2_35(ptr, index, pCustData))
    fun GetAllVarCustData(index: UInt, pCustData: CValuesRef<*>?): Int = memScoped { GetAllVarCustData(index, pCustData?.getPointer(this)) }
    fun GetAllImplTypeCustData(index: UInt, pCustData: CPointer<*>?): Int = checkHresult(abiITypeInfo2_36(ptr, index, pCustData))
    fun GetAllImplTypeCustData(index: UInt, pCustData: CValuesRef<*>?): Int = memScoped { GetAllImplTypeCustData(index, pCustData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20412u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface ITypeInfo2Impl : ITypeInfoImpl {
    fun GetTypeKind(pTypeKind: COpaquePointer?): Int
    fun GetTypeFlags(pTypeFlags: COpaquePointer?): Int
    fun GetFuncIndexOfMemId(memid: Int, invKind: Int, pFuncIndex: COpaquePointer?): Int
    fun GetVarIndexOfMemId(memid: Int, pVarIndex: COpaquePointer?): Int
    fun GetCustData(guid: COpaquePointer?, pVarVal: COpaquePointer?): Int
    fun GetFuncCustData(index: UInt, guid: COpaquePointer?, pVarVal: COpaquePointer?): Int
    fun GetParamCustData(indexFunc: UInt, indexParam: UInt, guid: COpaquePointer?, pVarVal: COpaquePointer?): Int
    fun GetVarCustData(index: UInt, guid: COpaquePointer?, pVarVal: COpaquePointer?): Int
    fun GetImplTypeCustData(index: UInt, guid: COpaquePointer?, pVarVal: COpaquePointer?): Int
    fun GetDocumentation2(memid: Int, lcid: UInt, pbstrHelpString: COpaquePointer?, pdwHelpStringContext: COpaquePointer?, pbstrHelpStringDll: COpaquePointer?): Int
    fun GetAllCustData(pCustData: COpaquePointer?): Int
    fun GetAllFuncCustData(index: UInt, pCustData: COpaquePointer?): Int
    fun GetAllParamCustData(indexFunc: UInt, indexParam: UInt, pCustData: COpaquePointer?): Int
    fun GetAllVarCustData(index: UInt, pCustData: COpaquePointer?): Int
    fun GetAllImplTypeCustData(index: UInt, pCustData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20412u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x20412u, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0x20401u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITypeInfo2Impl).GetTypeAttr(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITypeInfo2Impl).GetTypeComp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITypeInfo2Impl).GetFuncDesc(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITypeInfo2Impl).GetVarDesc(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ITypeInfo2Impl).GetNames(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITypeInfo2Impl).GetRefTypeOfImplType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITypeInfo2Impl).GetImplTypeFlags(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITypeInfo2Impl).GetIDsOfNames(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: UShort, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ITypeInfo2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITypeInfo2Impl).GetDocumentation(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITypeInfo2Impl).GetDllEntry(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITypeInfo2Impl).GetRefTypeInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITypeInfo2Impl).AddressOfMember(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITypeInfo2Impl).CreateInstance(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITypeInfo2Impl).GetMops(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITypeInfo2Impl).GetContainingTypeLib(a0, a1) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITypeInfo2Impl).GetTypeKind(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITypeInfo2Impl).GetTypeFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITypeInfo2Impl).GetFuncIndexOfMemId(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITypeInfo2Impl).GetVarIndexOfMemId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITypeInfo2Impl).GetCustData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITypeInfo2Impl).GetFuncCustData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITypeInfo2Impl).GetParamCustData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITypeInfo2Impl).GetVarCustData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITypeInfo2Impl).GetImplTypeCustData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITypeInfo2Impl).GetDocumentation2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITypeInfo2Impl).GetAllCustData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITypeInfo2Impl).GetAllFuncCustData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITypeInfo2Impl).GetAllParamCustData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITypeInfo2Impl).GetAllVarCustData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITypeInfo2Impl).GetAllImplTypeCustData(a0, a1) } },
            ))
        }
    }
}

private fun abiITypeLib_3(self: COpaquePointer?): UInt = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiITypeLib_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITypeLib_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITypeLib_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypeLib_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypeLib_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypeLib_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4))

private fun abiITypeLib_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiITypeLib_11(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4))

private fun abiITypeLib_12(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 12).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ITypeLib(ptr: COpaquePointer) : IUnknown(ptr) {
    fun GetTypeInfoCount(): UInt = abiITypeLib_3(ptr)
    fun GetTypeInfo(index: UInt, ppTInfo: CPointer<*>?): Int = checkHresult(abiITypeLib_4(ptr, index, ppTInfo))
    fun GetTypeInfo(index: UInt, ppTInfo: CValuesRef<*>?): Int = memScoped { GetTypeInfo(index, ppTInfo?.getPointer(this)) }
    fun GetTypeInfoType(index: UInt, pTKind: CPointer<*>?): Int = checkHresult(abiITypeLib_5(ptr, index, pTKind))
    fun GetTypeInfoType(index: UInt, pTKind: CValuesRef<*>?): Int = memScoped { GetTypeInfoType(index, pTKind?.getPointer(this)) }
    fun GetTypeInfoOfGuid(guid: CPointer<*>?, ppTinfo: CPointer<*>?): Int = checkHresult(abiITypeLib_6(ptr, guid, ppTinfo))
    fun GetTypeInfoOfGuid(guid: CValuesRef<*>?, ppTinfo: CValuesRef<*>?): Int = memScoped { GetTypeInfoOfGuid(guid?.getPointer(this), ppTinfo?.getPointer(this)) }
    fun GetLibAttr(ppTLibAttr: CPointer<*>?): Int = checkHresult(abiITypeLib_7(ptr, ppTLibAttr))
    fun GetLibAttr(ppTLibAttr: CValuesRef<*>?): Int = memScoped { GetLibAttr(ppTLibAttr?.getPointer(this)) }
    fun GetTypeComp(ppTComp: CPointer<*>?): Int = checkHresult(abiITypeLib_8(ptr, ppTComp))
    fun GetTypeComp(ppTComp: CValuesRef<*>?): Int = memScoped { GetTypeComp(ppTComp?.getPointer(this)) }
    fun GetDocumentation(index: Int, pBstrName: CPointer<*>?, pBstrDocString: CPointer<*>?, pdwHelpContext: CPointer<*>?, pBstrHelpFile: CPointer<*>?): Int = checkHresult(abiITypeLib_9(ptr, index, pBstrName, pBstrDocString, pdwHelpContext, pBstrHelpFile))
    fun GetDocumentation(index: Int, pBstrName: CValuesRef<*>?, pBstrDocString: CValuesRef<*>?, pdwHelpContext: CValuesRef<*>?, pBstrHelpFile: CValuesRef<*>?): Int = memScoped { GetDocumentation(index, pBstrName?.getPointer(this), pBstrDocString?.getPointer(this), pdwHelpContext?.getPointer(this), pBstrHelpFile?.getPointer(this)) }
    fun IsName(szNameBuf: CPointer<*>?, lHashVal: UInt, pfName: CPointer<*>?): Int = checkHresult(abiITypeLib_10(ptr, szNameBuf, lHashVal, pfName))
    fun IsName(szNameBuf: CValuesRef<*>?, lHashVal: UInt, pfName: CValuesRef<*>?): Int = memScoped { IsName(szNameBuf?.getPointer(this), lHashVal, pfName?.getPointer(this)) }
    fun FindName(szNameBuf: CPointer<*>?, lHashVal: UInt, ppTInfo: CPointer<*>?, rgMemId: CPointer<*>?, pcFound: CPointer<*>?): Int = checkHresult(abiITypeLib_11(ptr, szNameBuf, lHashVal, ppTInfo, rgMemId, pcFound))
    fun FindName(szNameBuf: CValuesRef<*>?, lHashVal: UInt, ppTInfo: CValuesRef<*>?, rgMemId: CValuesRef<*>?, pcFound: CValuesRef<*>?): Int = memScoped { FindName(szNameBuf?.getPointer(this), lHashVal, ppTInfo?.getPointer(this), rgMemId?.getPointer(this), pcFound?.getPointer(this)) }
    fun ReleaseTLibAttr(pTLibAttr: CPointer<*>?): Unit = abiITypeLib_12(ptr, pTLibAttr)
    fun ReleaseTLibAttr(pTLibAttr: CValuesRef<*>?): Unit = memScoped { ReleaseTLibAttr(pTLibAttr?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20402u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface ITypeLibImpl {
    fun GetTypeInfo(index: UInt, ppTInfo: COpaquePointer?): Int
    fun GetTypeInfoType(index: UInt, pTKind: COpaquePointer?): Int
    fun GetTypeInfoOfGuid(guid: COpaquePointer?, ppTinfo: COpaquePointer?): Int
    fun GetLibAttr(ppTLibAttr: COpaquePointer?): Int
    fun GetTypeComp(ppTComp: COpaquePointer?): Int
    fun GetDocumentation(index: Int, pBstrName: COpaquePointer?, pBstrDocString: COpaquePointer?, pdwHelpContext: COpaquePointer?, pBstrHelpFile: COpaquePointer?): Int
    fun IsName(szNameBuf: COpaquePointer?, lHashVal: UInt, pfName: COpaquePointer?): Int
    fun FindName(szNameBuf: COpaquePointer?, lHashVal: UInt, ppTInfo: COpaquePointer?, rgMemId: COpaquePointer?, pcFound: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20402u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x20402u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITypeLibImpl).GetTypeInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITypeLibImpl).GetTypeInfoType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITypeLibImpl).GetTypeInfoOfGuid(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITypeLibImpl).GetLibAttr(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITypeLibImpl).GetTypeComp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITypeLibImpl).GetDocumentation(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITypeLibImpl).IsName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITypeLibImpl).FindName(a0, a1, a2, a3, a4) } },
                null,
            ))
        }
    }
}

private fun abiITypeLib2_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypeLib2_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypeLib2_15(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2), address(a3), address(a4))

private fun abiITypeLib2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITypeLib2(ptr: COpaquePointer) : ITypeLib(ptr) {
    fun GetCustData(guid: CPointer<*>?, pVarVal: CPointer<*>?): Int = checkHresult(abiITypeLib2_13(ptr, guid, pVarVal))
    fun GetCustData(guid: CValuesRef<*>?, pVarVal: CValuesRef<*>?): Int = memScoped { GetCustData(guid?.getPointer(this), pVarVal?.getPointer(this)) }
    fun GetLibStatistics(pcUniqueNames: CPointer<*>?, pcchUniqueNames: CPointer<*>?): Int = checkHresult(abiITypeLib2_14(ptr, pcUniqueNames, pcchUniqueNames))
    fun GetLibStatistics(pcUniqueNames: CValuesRef<*>?, pcchUniqueNames: CValuesRef<*>?): Int = memScoped { GetLibStatistics(pcUniqueNames?.getPointer(this), pcchUniqueNames?.getPointer(this)) }
    fun GetDocumentation2(index: Int, lcid: UInt, pbstrHelpString: CPointer<*>?, pdwHelpStringContext: CPointer<*>?, pbstrHelpStringDll: CPointer<*>?): Int = checkHresult(abiITypeLib2_15(ptr, index, lcid, pbstrHelpString, pdwHelpStringContext, pbstrHelpStringDll))
    fun GetDocumentation2(index: Int, lcid: UInt, pbstrHelpString: CValuesRef<*>?, pdwHelpStringContext: CValuesRef<*>?, pbstrHelpStringDll: CValuesRef<*>?): Int = memScoped { GetDocumentation2(index, lcid, pbstrHelpString?.getPointer(this), pdwHelpStringContext?.getPointer(this), pbstrHelpStringDll?.getPointer(this)) }
    fun GetAllCustData(pCustData: CPointer<*>?): Int = checkHresult(abiITypeLib2_16(ptr, pCustData))
    fun GetAllCustData(pCustData: CValuesRef<*>?): Int = memScoped { GetAllCustData(pCustData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20411u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface ITypeLib2Impl : ITypeLibImpl {
    fun GetCustData(guid: COpaquePointer?, pVarVal: COpaquePointer?): Int
    fun GetLibStatistics(pcUniqueNames: COpaquePointer?, pcchUniqueNames: COpaquePointer?): Int
    fun GetDocumentation2(index: Int, lcid: UInt, pbstrHelpString: COpaquePointer?, pdwHelpStringContext: COpaquePointer?, pbstrHelpStringDll: COpaquePointer?): Int
    fun GetAllCustData(pCustData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20411u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x20411u, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0x20402u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITypeLib2Impl).GetTypeInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITypeLib2Impl).GetTypeInfoType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITypeLib2Impl).GetTypeInfoOfGuid(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITypeLib2Impl).GetLibAttr(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITypeLib2Impl).GetTypeComp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITypeLib2Impl).GetDocumentation(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITypeLib2Impl).IsName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITypeLib2Impl).FindName(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITypeLib2Impl).GetCustData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITypeLib2Impl).GetLibStatistics(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITypeLib2Impl).GetDocumentation2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITypeLib2Impl).GetAllCustData(a0) } },
            ))
        }
    }
}

private fun abiITypeLibRegistration_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypeLibRegistration_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypeLibRegistration_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypeLibRegistration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypeLibRegistration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypeLibRegistration_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypeLibRegistration_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypeLibRegistration_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITypeLibRegistration(ptr: COpaquePointer) : IUnknown(ptr) {
    fun GetGuid(pGuid: CPointer<*>?): Int = checkHresult(abiITypeLibRegistration_3(ptr, pGuid))
    fun GetGuid(pGuid: CValuesRef<*>?): Int = memScoped { GetGuid(pGuid?.getPointer(this)) }
    fun GetVersion(pVersion: CPointer<*>?): Int = checkHresult(abiITypeLibRegistration_4(ptr, pVersion))
    fun GetVersion(pVersion: CValuesRef<*>?): Int = memScoped { GetVersion(pVersion?.getPointer(this)) }
    fun GetLcid(pLcid: CPointer<*>?): Int = checkHresult(abiITypeLibRegistration_5(ptr, pLcid))
    fun GetLcid(pLcid: CValuesRef<*>?): Int = memScoped { GetLcid(pLcid?.getPointer(this)) }
    fun GetWin32Path(pWin32Path: CPointer<*>?): Int = checkHresult(abiITypeLibRegistration_6(ptr, pWin32Path))
    fun GetWin32Path(pWin32Path: CValuesRef<*>?): Int = memScoped { GetWin32Path(pWin32Path?.getPointer(this)) }
    fun GetWin64Path(pWin64Path: CPointer<*>?): Int = checkHresult(abiITypeLibRegistration_7(ptr, pWin64Path))
    fun GetWin64Path(pWin64Path: CValuesRef<*>?): Int = memScoped { GetWin64Path(pWin64Path?.getPointer(this)) }
    fun GetDisplayName(pDisplayName: CPointer<*>?): Int = checkHresult(abiITypeLibRegistration_8(ptr, pDisplayName))
    fun GetDisplayName(pDisplayName: CValuesRef<*>?): Int = memScoped { GetDisplayName(pDisplayName?.getPointer(this)) }
    fun GetFlags(pFlags: CPointer<*>?): Int = checkHresult(abiITypeLibRegistration_9(ptr, pFlags))
    fun GetFlags(pFlags: CValuesRef<*>?): Int = memScoped { GetFlags(pFlags?.getPointer(this)) }
    fun GetHelpDir(pHelpDir: CPointer<*>?): Int = checkHresult(abiITypeLibRegistration_10(ptr, pHelpDir))
    fun GetHelpDir(pHelpDir: CValuesRef<*>?): Int = memScoped { GetHelpDir(pHelpDir?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76a3e735u, 0x2dfu, 0x4a12u, 0x98eb043ad3600af3uL)
    }
}

interface ITypeLibRegistrationImpl {
    fun GetGuid(pGuid: COpaquePointer?): Int
    fun GetVersion(pVersion: COpaquePointer?): Int
    fun GetLcid(pLcid: COpaquePointer?): Int
    fun GetWin32Path(pWin32Path: COpaquePointer?): Int
    fun GetWin64Path(pWin64Path: COpaquePointer?): Int
    fun GetDisplayName(pDisplayName: COpaquePointer?): Int
    fun GetFlags(pFlags: COpaquePointer?): Int
    fun GetHelpDir(pHelpDir: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76a3e735u, 0x2dfu, 0x4a12u, 0x98eb043ad3600af3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x76a3e735u, 0x2dfu, 0x4a12u, 0x98eb043ad3600af3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITypeLibRegistrationImpl).GetGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITypeLibRegistrationImpl).GetVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITypeLibRegistrationImpl).GetLcid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITypeLibRegistrationImpl).GetWin32Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITypeLibRegistrationImpl).GetWin64Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITypeLibRegistrationImpl).GetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITypeLibRegistrationImpl).GetFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITypeLibRegistrationImpl).GetHelpDir(a0) } },
            ))
        }
    }
}

private fun abiITypeLibRegistrationReader_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITypeLibRegistrationReader(ptr: COpaquePointer) : IUnknown(ptr) {
    fun EnumTypeLibRegistrations(ppEnumUnknown: CPointer<*>?): Int = checkHresult(abiITypeLibRegistrationReader_3(ptr, ppEnumUnknown))
    fun EnumTypeLibRegistrations(ppEnumUnknown: CValuesRef<*>?): Int = memScoped { EnumTypeLibRegistrations(ppEnumUnknown?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xed6a8a2au, 0xb160u, 0x4e77u, 0x8f73aa7435cd5c27uL)
    }
}

interface ITypeLibRegistrationReaderImpl {
    fun EnumTypeLibRegistrations(ppEnumUnknown: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xed6a8a2au, 0xb160u, 0x4e77u, 0x8f73aa7435cd5c27uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xed6a8a2au, 0xb160u, 0x4e77u, 0x8f73aa7435cd5c27uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITypeLibRegistrationReaderImpl).EnumTypeLibRegistrations(a0) } },
            ))
        }
    }
}

private fun abiIUnknown_0(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 0).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUnknown_1(self: COpaquePointer?): UInt = method(self, 1).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIUnknown_2(self: COpaquePointer?): UInt = method(self, 2).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

open class IUnknown(ptr: COpaquePointer) : ComObject(ptr) {
    fun QueryInterface(riid: CPointer<*>?, ppvObject: CPointer<*>?): Int = checkHresult(abiIUnknown_0(ptr, riid, ppvObject))
    fun QueryInterface(riid: CValuesRef<*>?, ppvObject: CValuesRef<*>?): Int = memScoped { QueryInterface(riid?.getPointer(this), ppvObject?.getPointer(this)) }
    fun AddRef(): UInt = abiIUnknown_1(ptr)
    fun Release(): UInt = abiIUnknown_2(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x0u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IUnknownImpl {
    fun QueryInterface(riid: COpaquePointer?, ppvObject: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x0u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x0u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUnknownImpl).QueryInterface(a0, a1) } },
                null,
                null,
            ))
        }
    }
}

private fun abiIUri_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0, address(a1), a2.toInt())

private fun abiIUri_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0, address(a1), a2.toInt())

private fun abiIUri_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0, address(a1), a2.toInt())

private fun abiIUri_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUri_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUri_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUri_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUri_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUri_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUri_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUri_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUri_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUri_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUri_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUri_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUri_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUri_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUri_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUri_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUri_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUri_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUri_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUri_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUri_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUri_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IUri(ptr: COpaquePointer) : IUnknown(ptr) {
    fun GetPropertyBSTR(uriProp: Int, pbstrProperty: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIUri_3(ptr, uriProp, pbstrProperty, dwFlags))
    fun GetPropertyBSTR(uriProp: Int, pbstrProperty: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { GetPropertyBSTR(uriProp, pbstrProperty?.getPointer(this), dwFlags) }
    fun GetPropertyLength(uriProp: Int, pcchProperty: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIUri_4(ptr, uriProp, pcchProperty, dwFlags))
    fun GetPropertyLength(uriProp: Int, pcchProperty: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { GetPropertyLength(uriProp, pcchProperty?.getPointer(this), dwFlags) }
    fun GetPropertyDWORD(uriProp: Int, pdwProperty: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIUri_5(ptr, uriProp, pdwProperty, dwFlags))
    fun GetPropertyDWORD(uriProp: Int, pdwProperty: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { GetPropertyDWORD(uriProp, pdwProperty?.getPointer(this), dwFlags) }
    fun HasProperty(uriProp: Int, pfHasProperty: CPointer<*>?): Int = checkHresult(abiIUri_6(ptr, uriProp, pfHasProperty))
    fun HasProperty(uriProp: Int, pfHasProperty: CValuesRef<*>?): Int = memScoped { HasProperty(uriProp, pfHasProperty?.getPointer(this)) }
    fun GetAbsoluteUri(pbstrAbsoluteUri: CPointer<*>?): Int = checkHresult(abiIUri_7(ptr, pbstrAbsoluteUri))
    fun GetAbsoluteUri(pbstrAbsoluteUri: CValuesRef<*>?): Int = memScoped { GetAbsoluteUri(pbstrAbsoluteUri?.getPointer(this)) }
    fun GetAuthority(pbstrAuthority: CPointer<*>?): Int = checkHresult(abiIUri_8(ptr, pbstrAuthority))
    fun GetAuthority(pbstrAuthority: CValuesRef<*>?): Int = memScoped { GetAuthority(pbstrAuthority?.getPointer(this)) }
    fun GetDisplayUri(pbstrDisplayString: CPointer<*>?): Int = checkHresult(abiIUri_9(ptr, pbstrDisplayString))
    fun GetDisplayUri(pbstrDisplayString: CValuesRef<*>?): Int = memScoped { GetDisplayUri(pbstrDisplayString?.getPointer(this)) }
    fun GetDomain(pbstrDomain: CPointer<*>?): Int = checkHresult(abiIUri_10(ptr, pbstrDomain))
    fun GetDomain(pbstrDomain: CValuesRef<*>?): Int = memScoped { GetDomain(pbstrDomain?.getPointer(this)) }
    fun GetExtension(pbstrExtension: CPointer<*>?): Int = checkHresult(abiIUri_11(ptr, pbstrExtension))
    fun GetExtension(pbstrExtension: CValuesRef<*>?): Int = memScoped { GetExtension(pbstrExtension?.getPointer(this)) }
    fun GetFragment(pbstrFragment: CPointer<*>?): Int = checkHresult(abiIUri_12(ptr, pbstrFragment))
    fun GetFragment(pbstrFragment: CValuesRef<*>?): Int = memScoped { GetFragment(pbstrFragment?.getPointer(this)) }
    fun GetHost(pbstrHost: CPointer<*>?): Int = checkHresult(abiIUri_13(ptr, pbstrHost))
    fun GetHost(pbstrHost: CValuesRef<*>?): Int = memScoped { GetHost(pbstrHost?.getPointer(this)) }
    fun GetPassword(pbstrPassword: CPointer<*>?): Int = checkHresult(abiIUri_14(ptr, pbstrPassword))
    fun GetPassword(pbstrPassword: CValuesRef<*>?): Int = memScoped { GetPassword(pbstrPassword?.getPointer(this)) }
    fun GetPath(pbstrPath: CPointer<*>?): Int = checkHresult(abiIUri_15(ptr, pbstrPath))
    fun GetPath(pbstrPath: CValuesRef<*>?): Int = memScoped { GetPath(pbstrPath?.getPointer(this)) }
    fun GetPathAndQuery(pbstrPathAndQuery: CPointer<*>?): Int = checkHresult(abiIUri_16(ptr, pbstrPathAndQuery))
    fun GetPathAndQuery(pbstrPathAndQuery: CValuesRef<*>?): Int = memScoped { GetPathAndQuery(pbstrPathAndQuery?.getPointer(this)) }
    fun GetQuery(pbstrQuery: CPointer<*>?): Int = checkHresult(abiIUri_17(ptr, pbstrQuery))
    fun GetQuery(pbstrQuery: CValuesRef<*>?): Int = memScoped { GetQuery(pbstrQuery?.getPointer(this)) }
    fun GetRawUri(pbstrRawUri: CPointer<*>?): Int = checkHresult(abiIUri_18(ptr, pbstrRawUri))
    fun GetRawUri(pbstrRawUri: CValuesRef<*>?): Int = memScoped { GetRawUri(pbstrRawUri?.getPointer(this)) }
    fun GetSchemeName(pbstrSchemeName: CPointer<*>?): Int = checkHresult(abiIUri_19(ptr, pbstrSchemeName))
    fun GetSchemeName(pbstrSchemeName: CValuesRef<*>?): Int = memScoped { GetSchemeName(pbstrSchemeName?.getPointer(this)) }
    fun GetUserInfo(pbstrUserInfo: CPointer<*>?): Int = checkHresult(abiIUri_20(ptr, pbstrUserInfo))
    fun GetUserInfo(pbstrUserInfo: CValuesRef<*>?): Int = memScoped { GetUserInfo(pbstrUserInfo?.getPointer(this)) }
    fun GetUserName(pbstrUserName: CPointer<*>?): Int = checkHresult(abiIUri_21(ptr, pbstrUserName))
    fun GetUserName(pbstrUserName: CValuesRef<*>?): Int = memScoped { GetUserName(pbstrUserName?.getPointer(this)) }
    fun GetHostType(pdwHostType: CPointer<*>?): Int = checkHresult(abiIUri_22(ptr, pdwHostType))
    fun GetHostType(pdwHostType: CValuesRef<*>?): Int = memScoped { GetHostType(pdwHostType?.getPointer(this)) }
    fun GetPort(pdwPort: CPointer<*>?): Int = checkHresult(abiIUri_23(ptr, pdwPort))
    fun GetPort(pdwPort: CValuesRef<*>?): Int = memScoped { GetPort(pdwPort?.getPointer(this)) }
    fun GetScheme(pdwScheme: CPointer<*>?): Int = checkHresult(abiIUri_24(ptr, pdwScheme))
    fun GetScheme(pdwScheme: CValuesRef<*>?): Int = memScoped { GetScheme(pdwScheme?.getPointer(this)) }
    fun GetZone(pdwZone: CPointer<*>?): Int = checkHresult(abiIUri_25(ptr, pdwZone))
    fun GetZone(pdwZone: CValuesRef<*>?): Int = memScoped { GetZone(pdwZone?.getPointer(this)) }
    fun GetProperties(pdwFlags: CPointer<*>?): Int = checkHresult(abiIUri_26(ptr, pdwFlags))
    fun GetProperties(pdwFlags: CValuesRef<*>?): Int = memScoped { GetProperties(pdwFlags?.getPointer(this)) }
    fun IsEqual(pUri: CPointer<*>?, pfEqual: CPointer<*>?): Int = checkHresult(abiIUri_27(ptr, pUri, pfEqual))
    fun IsEqual(pUri: CValuesRef<*>?, pfEqual: CValuesRef<*>?): Int = memScoped { IsEqual(pUri?.getPointer(this), pfEqual?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa39ee748u, 0x6a27u, 0x4817u, 0xa6f213914bef5890uL)
    }
}

interface IUriImpl {
    fun GetPropertyBSTR(uriProp: Int, pbstrProperty: COpaquePointer?, dwFlags: UInt): Int
    fun GetPropertyLength(uriProp: Int, pcchProperty: COpaquePointer?, dwFlags: UInt): Int
    fun GetPropertyDWORD(uriProp: Int, pdwProperty: COpaquePointer?, dwFlags: UInt): Int
    fun HasProperty(uriProp: Int, pfHasProperty: COpaquePointer?): Int
    fun GetAbsoluteUri(pbstrAbsoluteUri: COpaquePointer?): Int
    fun GetAuthority(pbstrAuthority: COpaquePointer?): Int
    fun GetDisplayUri(pbstrDisplayString: COpaquePointer?): Int
    fun GetDomain(pbstrDomain: COpaquePointer?): Int
    fun GetExtension(pbstrExtension: COpaquePointer?): Int
    fun GetFragment(pbstrFragment: COpaquePointer?): Int
    fun GetHost(pbstrHost: COpaquePointer?): Int
    fun GetPassword(pbstrPassword: COpaquePointer?): Int
    fun GetPath(pbstrPath: COpaquePointer?): Int
    fun GetPathAndQuery(pbstrPathAndQuery: COpaquePointer?): Int
    fun GetQuery(pbstrQuery: COpaquePointer?): Int
    fun GetRawUri(pbstrRawUri: COpaquePointer?): Int
    fun GetSchemeName(pbstrSchemeName: COpaquePointer?): Int
    fun GetUserInfo(pbstrUserInfo: COpaquePointer?): Int
    fun GetUserName(pbstrUserName: COpaquePointer?): Int
    fun GetHostType(pdwHostType: COpaquePointer?): Int
    fun GetPort(pdwPort: COpaquePointer?): Int
    fun GetScheme(pdwScheme: COpaquePointer?): Int
    fun GetZone(pdwZone: COpaquePointer?): Int
    fun GetProperties(pdwFlags: COpaquePointer?): Int
    fun IsEqual(pUri: COpaquePointer?, pfEqual: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa39ee748u, 0x6a27u, 0x4817u, 0xa6f213914bef5890uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa39ee748u, 0x6a27u, 0x4817u, 0xa6f213914bef5890uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IUriImpl).GetPropertyBSTR(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IUriImpl).GetPropertyLength(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IUriImpl).GetPropertyDWORD(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUriImpl).HasProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUriImpl).GetAbsoluteUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUriImpl).GetAuthority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUriImpl).GetDisplayUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUriImpl).GetDomain(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUriImpl).GetExtension(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUriImpl).GetFragment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUriImpl).GetHost(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUriImpl).GetPassword(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUriImpl).GetPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUriImpl).GetPathAndQuery(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUriImpl).GetQuery(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUriImpl).GetRawUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUriImpl).GetSchemeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUriImpl).GetUserInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUriImpl).GetUserName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUriImpl).GetHostType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUriImpl).GetPort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUriImpl).GetScheme(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUriImpl).GetZone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUriImpl).GetProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUriImpl).IsEqual(a0, a1) } },
            ))
        }
    }
}

private fun abiIUriBuilder_3(self: COpaquePointer?, a0: UInt, a1: ULong, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), address(a2))

private fun abiIUriBuilder_4(self: COpaquePointer?, a0: UInt, a1: UInt, a2: ULong, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toLong(), address(a3))

private fun abiIUriBuilder_5(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: ULong, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), a3.toLong(), address(a4))

private fun abiIUriBuilder_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUriBuilder_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUriBuilder_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUriBuilder_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUriBuilder_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUriBuilder_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUriBuilder_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUriBuilder_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUriBuilder_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUriBuilder_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUriBuilder_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUriBuilder_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUriBuilder_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUriBuilder_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUriBuilder_20(self: COpaquePointer?, a0: Int, a1: UInt): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIUriBuilder_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUriBuilder_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUriBuilder_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUriBuilder_24(self: COpaquePointer?, a0: UInt): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUriBuilder_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUriBuilder(ptr: COpaquePointer) : IUnknown(ptr) {
    fun CreateUriSimple(dwAllowEncodingPropertyMask: UInt, dwReserved: ULong, ppIUri: CPointer<*>?): Int = checkHresult(abiIUriBuilder_3(ptr, dwAllowEncodingPropertyMask, dwReserved, ppIUri))
    fun CreateUriSimple(dwAllowEncodingPropertyMask: UInt, dwReserved: ULong, ppIUri: CValuesRef<*>?): Int = memScoped { CreateUriSimple(dwAllowEncodingPropertyMask, dwReserved, ppIUri?.getPointer(this)) }
    fun CreateUri(dwCreateFlags: UInt, dwAllowEncodingPropertyMask: UInt, dwReserved: ULong, ppIUri: CPointer<*>?): Int = checkHresult(abiIUriBuilder_4(ptr, dwCreateFlags, dwAllowEncodingPropertyMask, dwReserved, ppIUri))
    fun CreateUri(dwCreateFlags: UInt, dwAllowEncodingPropertyMask: UInt, dwReserved: ULong, ppIUri: CValuesRef<*>?): Int = memScoped { CreateUri(dwCreateFlags, dwAllowEncodingPropertyMask, dwReserved, ppIUri?.getPointer(this)) }
    fun CreateUriWithFlags(dwCreateFlags: UInt, dwUriBuilderFlags: UInt, dwAllowEncodingPropertyMask: UInt, dwReserved: ULong, ppIUri: CPointer<*>?): Int = checkHresult(abiIUriBuilder_5(ptr, dwCreateFlags, dwUriBuilderFlags, dwAllowEncodingPropertyMask, dwReserved, ppIUri))
    fun CreateUriWithFlags(dwCreateFlags: UInt, dwUriBuilderFlags: UInt, dwAllowEncodingPropertyMask: UInt, dwReserved: ULong, ppIUri: CValuesRef<*>?): Int = memScoped { CreateUriWithFlags(dwCreateFlags, dwUriBuilderFlags, dwAllowEncodingPropertyMask, dwReserved, ppIUri?.getPointer(this)) }
    fun GetIUri(ppIUri: CPointer<*>?): Int = checkHresult(abiIUriBuilder_6(ptr, ppIUri))
    fun GetIUri(ppIUri: CValuesRef<*>?): Int = memScoped { GetIUri(ppIUri?.getPointer(this)) }
    fun SetIUri(pIUri: CPointer<*>?): Int = checkHresult(abiIUriBuilder_7(ptr, pIUri))
    fun SetIUri(pIUri: CValuesRef<*>?): Int = memScoped { SetIUri(pIUri?.getPointer(this)) }
    fun GetFragment(pcchFragment: CPointer<*>?, ppwzFragment: CPointer<*>?): Int = checkHresult(abiIUriBuilder_8(ptr, pcchFragment, ppwzFragment))
    fun GetFragment(pcchFragment: CValuesRef<*>?, ppwzFragment: CValuesRef<*>?): Int = memScoped { GetFragment(pcchFragment?.getPointer(this), ppwzFragment?.getPointer(this)) }
    fun GetHost(pcchHost: CPointer<*>?, ppwzHost: CPointer<*>?): Int = checkHresult(abiIUriBuilder_9(ptr, pcchHost, ppwzHost))
    fun GetHost(pcchHost: CValuesRef<*>?, ppwzHost: CValuesRef<*>?): Int = memScoped { GetHost(pcchHost?.getPointer(this), ppwzHost?.getPointer(this)) }
    fun GetPassword(pcchPassword: CPointer<*>?, ppwzPassword: CPointer<*>?): Int = checkHresult(abiIUriBuilder_10(ptr, pcchPassword, ppwzPassword))
    fun GetPassword(pcchPassword: CValuesRef<*>?, ppwzPassword: CValuesRef<*>?): Int = memScoped { GetPassword(pcchPassword?.getPointer(this), ppwzPassword?.getPointer(this)) }
    fun GetPath(pcchPath: CPointer<*>?, ppwzPath: CPointer<*>?): Int = checkHresult(abiIUriBuilder_11(ptr, pcchPath, ppwzPath))
    fun GetPath(pcchPath: CValuesRef<*>?, ppwzPath: CValuesRef<*>?): Int = memScoped { GetPath(pcchPath?.getPointer(this), ppwzPath?.getPointer(this)) }
    fun GetPort(pfHasPort: CPointer<*>?, pdwPort: CPointer<*>?): Int = checkHresult(abiIUriBuilder_12(ptr, pfHasPort, pdwPort))
    fun GetPort(pfHasPort: CValuesRef<*>?, pdwPort: CValuesRef<*>?): Int = memScoped { GetPort(pfHasPort?.getPointer(this), pdwPort?.getPointer(this)) }
    fun GetQuery(pcchQuery: CPointer<*>?, ppwzQuery: CPointer<*>?): Int = checkHresult(abiIUriBuilder_13(ptr, pcchQuery, ppwzQuery))
    fun GetQuery(pcchQuery: CValuesRef<*>?, ppwzQuery: CValuesRef<*>?): Int = memScoped { GetQuery(pcchQuery?.getPointer(this), ppwzQuery?.getPointer(this)) }
    fun GetSchemeName(pcchSchemeName: CPointer<*>?, ppwzSchemeName: CPointer<*>?): Int = checkHresult(abiIUriBuilder_14(ptr, pcchSchemeName, ppwzSchemeName))
    fun GetSchemeName(pcchSchemeName: CValuesRef<*>?, ppwzSchemeName: CValuesRef<*>?): Int = memScoped { GetSchemeName(pcchSchemeName?.getPointer(this), ppwzSchemeName?.getPointer(this)) }
    fun GetUserName(pcchUserName: CPointer<*>?, ppwzUserName: CPointer<*>?): Int = checkHresult(abiIUriBuilder_15(ptr, pcchUserName, ppwzUserName))
    fun GetUserName(pcchUserName: CValuesRef<*>?, ppwzUserName: CValuesRef<*>?): Int = memScoped { GetUserName(pcchUserName?.getPointer(this), ppwzUserName?.getPointer(this)) }
    fun SetFragment(pwzNewValue: CPointer<*>?): Int = checkHresult(abiIUriBuilder_16(ptr, pwzNewValue))
    fun SetFragment(pwzNewValue: CValuesRef<*>?): Int = memScoped { SetFragment(pwzNewValue?.getPointer(this)) }
    fun SetHost(pwzNewValue: CPointer<*>?): Int = checkHresult(abiIUriBuilder_17(ptr, pwzNewValue))
    fun SetHost(pwzNewValue: CValuesRef<*>?): Int = memScoped { SetHost(pwzNewValue?.getPointer(this)) }
    fun SetPassword(pwzNewValue: CPointer<*>?): Int = checkHresult(abiIUriBuilder_18(ptr, pwzNewValue))
    fun SetPassword(pwzNewValue: CValuesRef<*>?): Int = memScoped { SetPassword(pwzNewValue?.getPointer(this)) }
    fun SetPath(pwzNewValue: CPointer<*>?): Int = checkHresult(abiIUriBuilder_19(ptr, pwzNewValue))
    fun SetPath(pwzNewValue: CValuesRef<*>?): Int = memScoped { SetPath(pwzNewValue?.getPointer(this)) }
    fun SetPort(fHasPort: Int, dwNewValue: UInt): Int = checkHresult(abiIUriBuilder_20(ptr, fHasPort, dwNewValue))
    fun SetQuery(pwzNewValue: CPointer<*>?): Int = checkHresult(abiIUriBuilder_21(ptr, pwzNewValue))
    fun SetQuery(pwzNewValue: CValuesRef<*>?): Int = memScoped { SetQuery(pwzNewValue?.getPointer(this)) }
    fun SetSchemeName(pwzNewValue: CPointer<*>?): Int = checkHresult(abiIUriBuilder_22(ptr, pwzNewValue))
    fun SetSchemeName(pwzNewValue: CValuesRef<*>?): Int = memScoped { SetSchemeName(pwzNewValue?.getPointer(this)) }
    fun SetUserName(pwzNewValue: CPointer<*>?): Int = checkHresult(abiIUriBuilder_23(ptr, pwzNewValue))
    fun SetUserName(pwzNewValue: CValuesRef<*>?): Int = memScoped { SetUserName(pwzNewValue?.getPointer(this)) }
    fun RemoveProperties(dwPropertyMask: UInt): Int = checkHresult(abiIUriBuilder_24(ptr, dwPropertyMask))
    fun HasBeenModified(pfModified: CPointer<*>?): Int = checkHresult(abiIUriBuilder_25(ptr, pfModified))
    fun HasBeenModified(pfModified: CValuesRef<*>?): Int = memScoped { HasBeenModified(pfModified?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4221b2e1u, 0x8955u, 0x46c0u, 0xbd5bde9897565de7uL)
    }
}

interface IUriBuilderImpl {
    fun CreateUriSimple(dwAllowEncodingPropertyMask: UInt, dwReserved: ULong, ppIUri: COpaquePointer?): Int
    fun CreateUri(dwCreateFlags: UInt, dwAllowEncodingPropertyMask: UInt, dwReserved: ULong, ppIUri: COpaquePointer?): Int
    fun CreateUriWithFlags(dwCreateFlags: UInt, dwUriBuilderFlags: UInt, dwAllowEncodingPropertyMask: UInt, dwReserved: ULong, ppIUri: COpaquePointer?): Int
    fun GetIUri(ppIUri: COpaquePointer?): Int
    fun SetIUri(pIUri: COpaquePointer?): Int
    fun GetFragment(pcchFragment: COpaquePointer?, ppwzFragment: COpaquePointer?): Int
    fun GetHost(pcchHost: COpaquePointer?, ppwzHost: COpaquePointer?): Int
    fun GetPassword(pcchPassword: COpaquePointer?, ppwzPassword: COpaquePointer?): Int
    fun GetPath(pcchPath: COpaquePointer?, ppwzPath: COpaquePointer?): Int
    fun GetPort(pfHasPort: COpaquePointer?, pdwPort: COpaquePointer?): Int
    fun GetQuery(pcchQuery: COpaquePointer?, ppwzQuery: COpaquePointer?): Int
    fun GetSchemeName(pcchSchemeName: COpaquePointer?, ppwzSchemeName: COpaquePointer?): Int
    fun GetUserName(pcchUserName: COpaquePointer?, ppwzUserName: COpaquePointer?): Int
    fun SetFragment(pwzNewValue: COpaquePointer?): Int
    fun SetHost(pwzNewValue: COpaquePointer?): Int
    fun SetPassword(pwzNewValue: COpaquePointer?): Int
    fun SetPath(pwzNewValue: COpaquePointer?): Int
    fun SetPort(fHasPort: Int, dwNewValue: UInt): Int
    fun SetQuery(pwzNewValue: COpaquePointer?): Int
    fun SetSchemeName(pwzNewValue: COpaquePointer?): Int
    fun SetUserName(pwzNewValue: COpaquePointer?): Int
    fun RemoveProperties(dwPropertyMask: UInt): Int
    fun HasBeenModified(pfModified: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4221b2e1u, 0x8955u, 0x46c0u, 0xbd5bde9897565de7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4221b2e1u, 0x8955u, 0x46c0u, 0xbd5bde9897565de7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as IUriBuilderImpl).CreateUriSimple(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as IUriBuilderImpl).CreateUri(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: ULong, a4: COpaquePointer? -> implemented(self) { (it as IUriBuilderImpl).CreateUriWithFlags(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUriBuilderImpl).GetIUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUriBuilderImpl).SetIUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUriBuilderImpl).GetFragment(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUriBuilderImpl).GetHost(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUriBuilderImpl).GetPassword(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUriBuilderImpl).GetPath(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUriBuilderImpl).GetPort(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUriBuilderImpl).GetQuery(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUriBuilderImpl).GetSchemeName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUriBuilderImpl).GetUserName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUriBuilderImpl).SetFragment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUriBuilderImpl).SetHost(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUriBuilderImpl).SetPassword(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUriBuilderImpl).SetPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as IUriBuilderImpl).SetPort(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUriBuilderImpl).SetQuery(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUriBuilderImpl).SetSchemeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUriBuilderImpl).SetUserName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IUriBuilderImpl).RemoveProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUriBuilderImpl).HasBeenModified(a0) } },
            ))
        }
    }
}

private fun abiIUrlMon_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?, a7: UInt, a8: CPointer<*>?, a9: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), a4.toInt(), address(a5), address(a6), a7.toInt(), address(a8), a9.toInt())

open class IUrlMon(ptr: COpaquePointer) : IUnknown(ptr) {
    fun AsyncGetClassBits(rclsid: CPointer<*>?, pszTYPE: CPointer<*>?, pszExt: CPointer<*>?, dwFileVersionMS: UInt, dwFileVersionLS: UInt, pszCodeBase: CPointer<*>?, pbc: CPointer<*>?, dwClassContext: UInt, riid: CPointer<*>?, flags: UInt): Int = checkHresult(abiIUrlMon_3(ptr, rclsid, pszTYPE, pszExt, dwFileVersionMS, dwFileVersionLS, pszCodeBase, pbc, dwClassContext, riid, flags))
    fun AsyncGetClassBits(rclsid: CValuesRef<*>?, pszTYPE: CValuesRef<*>?, pszExt: CValuesRef<*>?, dwFileVersionMS: UInt, dwFileVersionLS: UInt, pszCodeBase: CValuesRef<*>?, pbc: CValuesRef<*>?, dwClassContext: UInt, riid: CValuesRef<*>?, flags: UInt): Int = memScoped { AsyncGetClassBits(rclsid?.getPointer(this), pszTYPE?.getPointer(this), pszExt?.getPointer(this), dwFileVersionMS, dwFileVersionLS, pszCodeBase?.getPointer(this), pbc?.getPointer(this), dwClassContext, riid?.getPointer(this), flags) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x26u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IUrlMonImpl {
    fun AsyncGetClassBits(rclsid: COpaquePointer?, pszTYPE: COpaquePointer?, pszExt: COpaquePointer?, dwFileVersionMS: UInt, dwFileVersionLS: UInt, pszCodeBase: COpaquePointer?, pbc: COpaquePointer?, dwClassContext: UInt, riid: COpaquePointer?, flags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x26u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x26u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer?, a7: UInt, a8: COpaquePointer?, a9: UInt -> implemented(self) { (it as IUrlMonImpl).AsyncGetClassBits(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
            ))
        }
    }
}

private fun abiIWaitMultiple_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWaitMultiple_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWaitMultiple(ptr: COpaquePointer) : IUnknown(ptr) {
    fun WaitMultiple(timeout: UInt, pSync: CPointer<*>?): Int = checkHresult(abiIWaitMultiple_3(ptr, timeout, pSync))
    fun WaitMultiple(timeout: UInt, pSync: CValuesRef<*>?): Int = memScoped { WaitMultiple(timeout, pSync?.getPointer(this)) }
    fun AddSynchronize(pSync: CPointer<*>?): Int = checkHresult(abiIWaitMultiple_4(ptr, pSync))
    fun AddSynchronize(pSync: CValuesRef<*>?): Int = memScoped { AddSynchronize(pSync?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2bu, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IWaitMultipleImpl {
    fun WaitMultiple(timeout: UInt, pSync: COpaquePointer?): Int
    fun AddSynchronize(pSync: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2bu, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2bu, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWaitMultipleImpl).WaitMultiple(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWaitMultipleImpl).AddSynchronize(a0) } },
            ))
        }
    }
}

typealias LOCKTYPE = Int

const val LOCK_WRITE: Int = 1

const val LOCK_EXCLUSIVE: Int = 2

const val LOCK_ONLYONCE: Int = 4

typealias MEMCTX = Int

const val MEMCTX_TASK: Int = 1

const val MEMCTX_SHARED: Int = 2

const val MEMCTX_MACSYSTEM: Int = 3

const val MEMCTX_UNKNOWN: Int = -1

const val MEMCTX_SAME: Int = -2

typealias MKRREDUCE = Int

const val MKRREDUCE_ONE: Int = 196608

const val MKRREDUCE_TOUSER: Int = 131072

const val MKRREDUCE_THROUGHUSER: Int = 65536

const val MKRREDUCE_ALL: Int = 0

typealias MKSYS = Int

const val MKSYS_NONE: Int = 0

const val MKSYS_GENERICCOMPOSITE: Int = 1

const val MKSYS_FILEMONIKER: Int = 2

const val MKSYS_ANTIMONIKER: Int = 3

const val MKSYS_ITEMMONIKER: Int = 4

const val MKSYS_POINTERMONIKER: Int = 5

const val MKSYS_CLASSMONIKER: Int = 7

const val MKSYS_OBJREFMONIKER: Int = 8

const val MKSYS_SESSIONMONIKER: Int = 9

const val MKSYS_LUAMONIKER: Int = 10

typealias MSHCTX = Int

const val MSHCTX_LOCAL: Int = 0

const val MSHCTX_NOSHAREDMEM: Int = 1

const val MSHCTX_DIFFERENTMACHINE: Int = 2

const val MSHCTX_INPROC: Int = 3

const val MSHCTX_CROSSCTX: Int = 4

const val MSHCTX_CONTAINER: Int = 5

typealias MSHLFLAGS = Int

const val MSHLFLAGS_NORMAL: Int = 0

const val MSHLFLAGS_TABLESTRONG: Int = 1

const val MSHLFLAGS_TABLEWEAK: Int = 2

const val MSHLFLAGS_NOPING: Int = 4

const val MSHLFLAGS_RESERVED1: Int = 8

const val MSHLFLAGS_RESERVED2: Int = 16

const val MSHLFLAGS_RESERVED3: Int = 32

const val MSHLFLAGS_RESERVED4: Int = 64

class MULTI_QI(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pIID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pItf: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hr: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

typealias MachineGlobalObjectTableRegistrationToken = COpaquePointer?

typealias PENDINGMSG = Int

const val PENDINGMSG_CANCELCALL: Int = 0

const val PENDINGMSG_WAITNOPROCESS: Int = 1

const val PENDINGMSG_WAITDEFPROCESS: Int = 2

typealias PENDINGTYPE = Int

const val PENDINGTYPE_TOPLEVEL: Int = 1

const val PENDINGTYPE_NESTED: Int = 2

class QUERYCONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var dwContext: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Platform: CSPLATFORM get() = memberAt(4L)
    var Locale: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwVersionHi: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwVersionLo: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

typealias REGCLS = Int

const val REGCLS_SINGLEUSE: Int = 0

const val REGCLS_MULTIPLEUSE: Int = 1

const val REGCLS_MULTI_SEPARATE: Int = 2

const val REGCLS_SUSPENDED: Int = 4

const val REGCLS_SURROGATE: Int = 8

const val REGCLS_AGILE: Int = 16

typealias ROT_FLAGS = UInt

const val ROTFLAGS_REGISTRATIONKEEPSALIVE: UInt = 0x1u

const val ROTFLAGS_ALLOWANYCLIENT: UInt = 0x2u

class RPCOLEMESSAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var reserved1: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dataRepresentation: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Buffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cbBuffer: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var iMethod: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val reserved2: CPointer<COpaquePointerVar> get() = arrayMemberAt(32L)
    var rpcFlags: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
}

typealias RPCOPT_PROPERTIES = Int

const val COMBND_RPCTIMEOUT: Int = 1

const val COMBND_SERVER_LOCALITY: Int = 2

const val COMBND_RESERVED1: Int = 4

const val COMBND_RESERVED2: Int = 5

const val COMBND_RESERVED3: Int = 8

const val COMBND_RESERVED4: Int = 16

typealias RPCOPT_SERVER_LOCALITY_VALUES = Int

const val SERVER_LOCALITY_PROCESS_LOCAL: Int = 0

const val SERVER_LOCALITY_MACHINE_LOCAL: Int = 1

const val SERVER_LOCALITY_REMOTE: Int = 2

typealias RPC_C_AUTHN_LEVEL = UInt

const val RPC_C_AUTHN_LEVEL_DEFAULT: UInt = 0x0u

const val RPC_C_AUTHN_LEVEL_NONE: UInt = 0x1u

const val RPC_C_AUTHN_LEVEL_CONNECT: UInt = 0x2u

const val RPC_C_AUTHN_LEVEL_CALL: UInt = 0x3u

const val RPC_C_AUTHN_LEVEL_PKT: UInt = 0x4u

const val RPC_C_AUTHN_LEVEL_PKT_INTEGRITY: UInt = 0x5u

const val RPC_C_AUTHN_LEVEL_PKT_PRIVACY: UInt = 0x6u

typealias RPC_C_IMP_LEVEL = UInt

const val RPC_C_IMP_LEVEL_DEFAULT: UInt = 0x0u

const val RPC_C_IMP_LEVEL_ANONYMOUS: UInt = 0x1u

const val RPC_C_IMP_LEVEL_IDENTIFY: UInt = 0x2u

const val RPC_C_IMP_LEVEL_IMPERSONATE: UInt = 0x3u

const val RPC_C_IMP_LEVEL_DELEGATE: UInt = 0x4u

class RemSTGMEDIUM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var tymed: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwHandleType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pData: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pUnkForRelease: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val data: CPointer<UByteVar> get() = arrayMemberAt(20L)
}

class SAFEARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cDims: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var fFeatures: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var cbElements: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cLocks: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pvData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val rgsabound: CPointer<SAFEARRAYBOUND> get() = arrayMemberAt(24L)
}

class SAFEARRAYBOUND(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lLbound: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class SChannelHookCallInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val iid: GUID get() = memberAt(0L)
    var cbSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val uCausality: GUID get() = memberAt(20L)
    var dwServerPid: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var iMethod: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var pObject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

typealias SERVERCALL = Int

const val SERVERCALL_ISHANDLED: Int = 0

const val SERVERCALL_REJECTED: Int = 1

const val SERVERCALL_RETRYLATER: Int = 2

class SOLE_AUTHENTICATION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwAuthnSvc: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwAuthzSvc: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pAuthInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SOLE_AUTHENTICATION_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cAuthInfo: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var aAuthInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SOLE_AUTHENTICATION_SERVICE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwAuthnSvc: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwAuthzSvc: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pPrincipalName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hr: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class STATDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val formatetc: FORMATETC get() = memberAt(0L)
    var advf: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pAdvSink: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var dwConnection: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

typealias STATFLAG = Int

const val STATFLAG_DEFAULT: Int = 0

const val STATFLAG_NONAME: Int = 1

const val STATFLAG_NOOPEN: Int = 2

class STATSTG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var pwcsName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var type: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cbSize: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    val mtime: platform.windows.FILETIME get() = memberAt(24L)
    val ctime: platform.windows.FILETIME get() = memberAt(32L)
    val atime: platform.windows.FILETIME get() = memberAt(40L)
    var grfMode: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var grfLocksSupported: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    val clsid: GUID get() = memberAt(56L)
    var grfStateBits: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var reserved: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
}

typealias STGC = Int

const val STGC_DEFAULT: Int = 0

const val STGC_OVERWRITE: Int = 1

const val STGC_ONLYIFCURRENT: Int = 2

const val STGC_DANGEROUSLYCOMMITMERELYTODISKCACHE: Int = 4

const val STGC_CONSOLIDATE: Int = 8

typealias STGM = UInt

const val STGM_DIRECT: UInt = 0x0u

const val STGM_TRANSACTED: UInt = 0x10000u

const val STGM_SIMPLE: UInt = 0x8000000u

const val STGM_READ: UInt = 0x0u

const val STGM_WRITE: UInt = 0x1u

const val STGM_READWRITE: UInt = 0x2u

const val STGM_SHARE_DENY_NONE: UInt = 0x40u

const val STGM_SHARE_DENY_READ: UInt = 0x30u

const val STGM_SHARE_DENY_WRITE: UInt = 0x20u

const val STGM_SHARE_EXCLUSIVE: UInt = 0x10u

const val STGM_PRIORITY: UInt = 0x40000u

const val STGM_DELETEONRELEASE: UInt = 0x4000000u

const val STGM_NOSCRATCH: UInt = 0x100000u

const val STGM_CREATE: UInt = 0x1000u

const val STGM_CONVERT: UInt = 0x20000u

const val STGM_FAILIFTHERE: UInt = 0x0u

const val STGM_NOSNAPSHOT: UInt = 0x200000u

const val STGM_DIRECT_SWMR: UInt = 0x400000u

class STGMEDIUM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _u_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hBitmap: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var hMetaFilePict: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var hEnhMetaFile: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var hGlobal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var lpszFileName: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pstm: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pstg: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var tymed: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val u: _u_e__Union get() = memberAt(8L)
    var pUnkForRelease: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias STGTY = Int

const val STGTY_STORAGE: Int = 1

const val STGTY_STREAM: Int = 2

const val STGTY_LOCKBYTES: Int = 3

const val STGTY_PROPERTY: Int = 4

typealias STREAM_SEEK = UInt

const val STREAM_SEEK_SET: UInt = 0x0u

const val STREAM_SEEK_CUR: UInt = 0x1u

const val STREAM_SEEK_END: UInt = 0x2u

typealias SYSKIND = Int

const val SYS_WIN16: Int = 0

const val SYS_WIN32: Int = 1

const val SYS_MAC: Int = 2

const val SYS_WIN64: Int = 3

typealias ShutdownType = Int

const val IdleShutdown: Int = 0

const val ForcedShutdown: Int = 1

class StorageLayout(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var LayoutType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pwcsElementName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cOffset: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var cBytes: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
}

typealias THDTYPE = Int

const val THDTYPE_BLOCKMESSAGES: Int = 0

const val THDTYPE_PROCESSMESSAGES: Int = 1

class TLIBATTR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val guid: GUID get() = memberAt(0L)
    var lcid: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var syskind: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var wMajorVerNum: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    var wMinorVerNum: UShort
        get() = memberAt<UShortVar>(26L).value
        set(value) {
            memberAt<UShortVar>(26L).value = value
        }
    var wLibFlags: UShort
        get() = memberAt<UShortVar>(28L).value
        set(value) {
            memberAt<UShortVar>(28L).value = value
        }
}

typealias TYMED = Int

const val TYMED_HGLOBAL: Int = 1

const val TYMED_FILE: Int = 2

const val TYMED_ISTREAM: Int = 4

const val TYMED_ISTORAGE: Int = 8

const val TYMED_GDI: Int = 16

const val TYMED_MFPICT: Int = 32

const val TYMED_ENHMF: Int = 64

const val TYMED_NULL: Int = 0

class TYPEATTR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    val guid: GUID get() = memberAt(0L)
    var lcid: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var memidConstructor: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var memidDestructor: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var lpstrSchema: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cbSizeInstance: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var typekind: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var cFuncs: UShort
        get() = memberAt<UShortVar>(48L).value
        set(value) {
            memberAt<UShortVar>(48L).value = value
        }
    var cVars: UShort
        get() = memberAt<UShortVar>(50L).value
        set(value) {
            memberAt<UShortVar>(50L).value = value
        }
    var cImplTypes: UShort
        get() = memberAt<UShortVar>(52L).value
        set(value) {
            memberAt<UShortVar>(52L).value = value
        }
    var cbSizeVft: UShort
        get() = memberAt<UShortVar>(54L).value
        set(value) {
            memberAt<UShortVar>(54L).value = value
        }
    var cbAlignment: UShort
        get() = memberAt<UShortVar>(56L).value
        set(value) {
            memberAt<UShortVar>(56L).value = value
        }
    var wTypeFlags: UShort
        get() = memberAt<UShortVar>(58L).value
        set(value) {
            memberAt<UShortVar>(58L).value = value
        }
    var wMajorVerNum: UShort
        get() = memberAt<UShortVar>(60L).value
        set(value) {
            memberAt<UShortVar>(60L).value = value
        }
    var wMinorVerNum: UShort
        get() = memberAt<UShortVar>(62L).value
        set(value) {
            memberAt<UShortVar>(62L).value = value
        }
    val tdescAlias: TYPEDESC get() = memberAt(64L)
    val idldescType: IDLDESC get() = memberAt(80L)
}

class TYPEDESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var lptdesc: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var lpadesc: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var hreftype: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var vt: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
}

typealias TYPEKIND = Int

const val TKIND_ENUM: Int = 0

const val TKIND_RECORD: Int = 1

const val TKIND_MODULE: Int = 2

const val TKIND_INTERFACE: Int = 3

const val TKIND_DISPATCH: Int = 4

const val TKIND_COCLASS: Int = 5

const val TKIND_ALIAS: Int = 6

const val TKIND_UNION: Int = 7

const val TKIND_MAX: Int = 8

typealias TYSPEC = Int

const val TYSPEC_CLSID: Int = 0

const val TYSPEC_FILEEXT: Int = 1

const val TYSPEC_MIMETYPE: Int = 2

const val TYSPEC_FILENAME: Int = 3

const val TYSPEC_PROGID: Int = 4

const val TYSPEC_PACKAGENAME: Int = 5

const val TYSPEC_OBJECTID: Int = 6

typealias URI_CREATE_FLAGS = UInt

const val Uri_CREATE_ALLOW_RELATIVE: UInt = 0x1u

const val Uri_CREATE_ALLOW_IMPLICIT_WILDCARD_SCHEME: UInt = 0x2u

const val Uri_CREATE_ALLOW_IMPLICIT_FILE_SCHEME: UInt = 0x4u

const val Uri_CREATE_NOFRAG: UInt = 0x8u

const val Uri_CREATE_NO_CANONICALIZE: UInt = 0x10u

const val Uri_CREATE_CANONICALIZE: UInt = 0x100u

const val Uri_CREATE_FILE_USE_DOS_PATH: UInt = 0x20u

const val Uri_CREATE_DECODE_EXTRA_INFO: UInt = 0x40u

const val Uri_CREATE_NO_DECODE_EXTRA_INFO: UInt = 0x80u

const val Uri_CREATE_CRACK_UNKNOWN_SCHEMES: UInt = 0x200u

const val Uri_CREATE_NO_CRACK_UNKNOWN_SCHEMES: UInt = 0x400u

const val Uri_CREATE_PRE_PROCESS_HTML_URI: UInt = 0x800u

const val Uri_CREATE_NO_PRE_PROCESS_HTML_URI: UInt = 0x1000u

const val Uri_CREATE_IE_SETTINGS: UInt = 0x2000u

const val Uri_CREATE_NO_IE_SETTINGS: UInt = 0x4000u

const val Uri_CREATE_NO_ENCODE_FORBIDDEN_CHARACTERS: UInt = 0x8000u

const val Uri_CREATE_NORMALIZE_INTL_CHARACTERS: UInt = 0x10000u

const val Uri_CREATE_CANONICALIZE_ABSOLUTE: UInt = 0x20000u

typealias Uri_PROPERTY = Int

const val Uri_PROPERTY_ABSOLUTE_URI: Int = 0

const val Uri_PROPERTY_STRING_START: Int = 0

const val Uri_PROPERTY_AUTHORITY: Int = 1

const val Uri_PROPERTY_DISPLAY_URI: Int = 2

const val Uri_PROPERTY_DOMAIN: Int = 3

const val Uri_PROPERTY_EXTENSION: Int = 4

const val Uri_PROPERTY_FRAGMENT: Int = 5

const val Uri_PROPERTY_HOST: Int = 6

const val Uri_PROPERTY_PASSWORD: Int = 7

const val Uri_PROPERTY_PATH: Int = 8

const val Uri_PROPERTY_PATH_AND_QUERY: Int = 9

const val Uri_PROPERTY_QUERY: Int = 10

const val Uri_PROPERTY_RAW_URI: Int = 11

const val Uri_PROPERTY_SCHEME_NAME: Int = 12

const val Uri_PROPERTY_USER_INFO: Int = 13

const val Uri_PROPERTY_USER_NAME: Int = 14

const val Uri_PROPERTY_STRING_LAST: Int = 14

const val Uri_PROPERTY_HOST_TYPE: Int = 15

const val Uri_PROPERTY_DWORD_START: Int = 15

const val Uri_PROPERTY_PORT: Int = 16

const val Uri_PROPERTY_SCHEME: Int = 17

const val Uri_PROPERTY_ZONE: Int = 18

const val Uri_PROPERTY_DWORD_LAST: Int = 18

class VARDESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var oInst: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var lpvarValue: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var memid: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var lpstrSchema: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(16L)
    val elemdescVar: ELEMDESC get() = memberAt(24L)
    var wVarFlags: UShort
        get() = memberAt<UShortVar>(56L).value
        set(value) {
            memberAt<UShortVar>(56L).value = value
        }
    var varkind: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
}

typealias VARFLAGS = UShort

const val VARFLAG_FREADONLY: UShort = 1u

const val VARFLAG_FSOURCE: UShort = 2u

const val VARFLAG_FBINDABLE: UShort = 4u

const val VARFLAG_FREQUESTEDIT: UShort = 8u

const val VARFLAG_FDISPLAYBIND: UShort = 16u

const val VARFLAG_FDEFAULTBIND: UShort = 32u

const val VARFLAG_FHIDDEN: UShort = 64u

const val VARFLAG_FRESTRICTED: UShort = 128u

const val VARFLAG_FDEFAULTCOLLELEM: UShort = 256u

const val VARFLAG_FUIDEFAULT: UShort = 512u

const val VARFLAG_FNONBROWSABLE: UShort = 1024u

const val VARFLAG_FREPLACEABLE: UShort = 2048u

const val VARFLAG_FIMMEDIATEBIND: UShort = 4096u

typealias VARKIND = Int

const val VAR_PERINSTANCE: Int = 0

const val VAR_STATIC: Int = 1

const val VAR_CONST: Int = 2

const val VAR_DISPATCH: Int = 3

class WORD_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var clSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val asData: CPointer<UShortVar> get() = arrayMemberAt(4L)
}

class WORD_SIZEDARR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var clSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class uCLSSPEC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    class _tagged_union_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(32, 8)

        class _ByName_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            var pPackageName: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            val PolicyId: GUID get() = memberAt(8L)
        }

        class _ByObjectId_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(32, 4)

            val ObjectId: GUID get() = memberAt(0L)
            val PolicyId: GUID get() = memberAt(16L)
        }

        val clsid: GUID get() = memberAt(0L)
        var pFileExt: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pMimeType: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pProgId: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pFileName: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        val ByName: _ByName_e__Struct get() = memberAt(0L)
        val ByObjectId: _ByObjectId_e__Struct get() = memberAt(0L)
    }

    var tyspec: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val tagged_union: _tagged_union_e__Struct get() = memberAt(8L)
}

class userFLAG_STGMEDIUM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var ContextFlags: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var fPassOwnership: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val Stgmed: userSTGMEDIUM get() = memberAt(8L)
}

class userSTGMEDIUM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _STGMEDIUM_UNION(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        class _u_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 8)

            var hMetaFilePict: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            var hHEnhMetaFile: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            var hGdiHandle: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            var hGlobal: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            var lpszFileName: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            var pstm: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            var pstg: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
        }

        var tymed: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val u: _u_e__Struct get() = memberAt(8L)
    }

    val u: _STGMEDIUM_UNION get() = memberAt(0L)
    var pUnkForRelease: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

