@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.com.structuredstorage

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(124)

const val PROPSETFLAG_DEFAULT: UInt = 0x0u

const val PROPSETFLAG_NONSIMPLE: UInt = 0x1u

const val PROPSETFLAG_ANSI: UInt = 0x2u

const val PROPSETFLAG_UNBUFFERED: UInt = 0x4u

const val PROPSETFLAG_CASE_SENSITIVE: UInt = 0x8u

const val PROPSET_BEHAVIOR_CASE_SENSITIVE: UInt = 0x1u

const val PID_DICTIONARY: UInt = 0x0u

const val PID_CODEPAGE: UInt = 0x1u

const val PID_FIRST_USABLE: UInt = 0x2u

const val PID_FIRST_NAME_DEFAULT: UInt = 0xfffu

const val PID_LOCALE: UInt = 0x80000000u

const val PID_MODIFY_TIME: UInt = 0x80000001u

const val PID_SECURITY: UInt = 0x80000002u

const val PID_BEHAVIOR: UInt = 0x80000003u

const val PID_ILLEGAL: UInt = 0xffffffffu

const val PID_MIN_READONLY: UInt = 0x80000000u

const val PID_MAX_READONLY: UInt = 0xbfffffffu

const val PRSPEC_INVALID: UInt = 0xffffffffu

const val PROPSETHDR_OSVERSION_UNKNOWN: UInt = 0xffffffffu

const val PIDDI_THUMBNAIL: Int = 2

const val PIDSI_TITLE: Int = 2

const val PIDSI_SUBJECT: Int = 3

const val PIDSI_AUTHOR: Int = 4

const val PIDSI_KEYWORDS: Int = 5

const val PIDSI_COMMENTS: Int = 6

const val PIDSI_TEMPLATE: Int = 7

const val PIDSI_LASTAUTHOR: Int = 8

const val PIDSI_REVNUMBER: Int = 9

const val PIDSI_EDITTIME: Int = 10

const val PIDSI_LASTPRINTED: Int = 11

const val PIDSI_CREATE_DTM: Int = 12

const val PIDSI_LASTSAVE_DTM: Int = 13

const val PIDSI_PAGECOUNT: Int = 14

const val PIDSI_WORDCOUNT: Int = 15

const val PIDSI_CHARCOUNT: Int = 16

const val PIDSI_THUMBNAIL: Int = 17

const val PIDSI_APPNAME: Int = 18

const val PIDSI_DOC_SECURITY: Int = 19

const val PIDDSI_CATEGORY: UInt = 0x2u

const val PIDDSI_PRESFORMAT: UInt = 0x3u

const val PIDDSI_BYTECOUNT: UInt = 0x4u

const val PIDDSI_LINECOUNT: UInt = 0x5u

const val PIDDSI_PARCOUNT: UInt = 0x6u

const val PIDDSI_SLIDECOUNT: UInt = 0x7u

const val PIDDSI_NOTECOUNT: UInt = 0x8u

const val PIDDSI_HIDDENCOUNT: UInt = 0x9u

const val PIDDSI_MMCLIPCOUNT: UInt = 0xau

const val PIDDSI_SCALE: UInt = 0xbu

const val PIDDSI_HEADINGPAIR: UInt = 0xcu

const val PIDDSI_DOCPARTS: UInt = 0xdu

const val PIDDSI_MANAGER: UInt = 0xeu

const val PIDDSI_COMPANY: UInt = 0xfu

const val PIDDSI_LINKSDIRTY: UInt = 0x10u

const val PIDMSI_EDITOR: Int = 2

const val PIDMSI_SUPPLIER: Int = 3

const val PIDMSI_SOURCE: Int = 4

const val PIDMSI_SEQUENCE_NO: Int = 5

const val PIDMSI_PROJECT: Int = 6

const val PIDMSI_STATUS: Int = 7

const val PIDMSI_OWNER: Int = 8

const val PIDMSI_RATING: Int = 9

const val PIDMSI_PRODUCTION: Int = 10

const val PIDMSI_COPYRIGHT: Int = 11

const val CWCSTORAGENAME: UInt = 0x20u

const val STGOPTIONS_VERSION: UInt = 0x1u

const val CCH_MAX_PROPSTG_NAME: UInt = 0x1fu

fun CoGetInstanceFromFile(pServerInfo: CPointer<*>?, pClsid: CPointer<*>?, punkOuter: CPointer<*>?, dwClsCtx: UInt, grfMode: UInt, pwszName: CPointer<*>?, dwCount: UInt, pResults: CPointer<*>?): Int = proc(procs, 0, "OLE32.dll", "CoGetInstanceFromFile").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(pServerInfo), address(pClsid), address(punkOuter), dwClsCtx.toInt(), grfMode.toInt(), address(pwszName), dwCount.toInt(), address(pResults))

fun CoGetInstanceFromFile(pServerInfo: CValuesRef<*>?, pClsid: CValuesRef<*>?, punkOuter: CValuesRef<*>?, dwClsCtx: UInt, grfMode: UInt, pwszName: CValuesRef<*>?, dwCount: UInt, pResults: CValuesRef<*>?): Int = memScoped { CoGetInstanceFromFile(pServerInfo?.getPointer(this), pClsid?.getPointer(this), punkOuter?.getPointer(this), dwClsCtx, grfMode, pwszName?.getPointer(this), dwCount, pResults?.getPointer(this)) }

fun CoGetInstanceFromIStorage(pServerInfo: CPointer<*>?, pClsid: CPointer<*>?, punkOuter: CPointer<*>?, dwClsCtx: UInt, pstg: CPointer<*>?, dwCount: UInt, pResults: CPointer<*>?): Int = proc(procs, 1, "OLE32.dll", "CoGetInstanceFromIStorage").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(pServerInfo), address(pClsid), address(punkOuter), dwClsCtx.toInt(), address(pstg), dwCount.toInt(), address(pResults))

fun CoGetInstanceFromIStorage(pServerInfo: CValuesRef<*>?, pClsid: CValuesRef<*>?, punkOuter: CValuesRef<*>?, dwClsCtx: UInt, pstg: CValuesRef<*>?, dwCount: UInt, pResults: CValuesRef<*>?): Int = memScoped { CoGetInstanceFromIStorage(pServerInfo?.getPointer(this), pClsid?.getPointer(this), punkOuter?.getPointer(this), dwClsCtx, pstg?.getPointer(this), dwCount, pResults?.getPointer(this)) }

fun StgOpenAsyncDocfileOnIFillLockBytes(pflb: CPointer<*>?, grfMode: UInt, asyncFlags: UInt, ppstgOpen: CPointer<*>?): Int = proc(procs, 2, "ole32.dll", "StgOpenAsyncDocfileOnIFillLockBytes").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(pflb), grfMode.toInt(), asyncFlags.toInt(), address(ppstgOpen))

fun StgOpenAsyncDocfileOnIFillLockBytes(pflb: CValuesRef<*>?, grfMode: UInt, asyncFlags: UInt, ppstgOpen: CValuesRef<*>?): Int = memScoped { StgOpenAsyncDocfileOnIFillLockBytes(pflb?.getPointer(this), grfMode, asyncFlags, ppstgOpen?.getPointer(this)) }

fun StgGetIFillLockBytesOnILockBytes(pilb: CPointer<*>?, ppflb: CPointer<*>?): Int = proc(procs, 3, "ole32.dll", "StgGetIFillLockBytesOnILockBytes").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pilb), address(ppflb))

fun StgGetIFillLockBytesOnILockBytes(pilb: CValuesRef<*>?, ppflb: CValuesRef<*>?): Int = memScoped { StgGetIFillLockBytesOnILockBytes(pilb?.getPointer(this), ppflb?.getPointer(this)) }

fun StgGetIFillLockBytesOnFile(pwcsName: CPointer<*>?, ppflb: CPointer<*>?): Int = proc(procs, 4, "ole32.dll", "StgGetIFillLockBytesOnFile").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pwcsName), address(ppflb))

fun StgGetIFillLockBytesOnFile(pwcsName: CValuesRef<*>?, ppflb: CValuesRef<*>?): Int = memScoped { StgGetIFillLockBytesOnFile(pwcsName?.getPointer(this), ppflb?.getPointer(this)) }

fun StgOpenLayoutDocfile(pwcsDfName: CPointer<*>?, grfMode: UInt, reserved: UInt, ppstgOpen: CPointer<*>?): Int = proc(procs, 5, "dflayout.dll", "StgOpenLayoutDocfile").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(pwcsDfName), grfMode.toInt(), reserved.toInt(), address(ppstgOpen))

fun StgOpenLayoutDocfile(pwcsDfName: CValuesRef<*>?, grfMode: UInt, reserved: UInt, ppstgOpen: CValuesRef<*>?): Int = memScoped { StgOpenLayoutDocfile(pwcsDfName?.getPointer(this), grfMode, reserved, ppstgOpen?.getPointer(this)) }

fun CreateStreamOnHGlobal(hGlobal: CPointer<*>?, fDeleteOnRelease: Int, ppstm: CPointer<*>?): Int = proc(procs, 6, "OLE32.dll", "CreateStreamOnHGlobal").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hGlobal), fDeleteOnRelease, address(ppstm))

fun CreateStreamOnHGlobal(hGlobal: CValuesRef<*>?, fDeleteOnRelease: Int, ppstm: CValuesRef<*>?): Int = memScoped { CreateStreamOnHGlobal(hGlobal?.getPointer(this), fDeleteOnRelease, ppstm?.getPointer(this)) }

fun GetHGlobalFromStream(pstm: CPointer<*>?, phglobal: CPointer<*>?): Int = proc(procs, 7, "OLE32.dll", "GetHGlobalFromStream").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pstm), address(phglobal))

fun GetHGlobalFromStream(pstm: CValuesRef<*>?, phglobal: CValuesRef<*>?): Int = memScoped { GetHGlobalFromStream(pstm?.getPointer(this), phglobal?.getPointer(this)) }

fun CoGetInterfaceAndReleaseStream(pStm: CPointer<*>?, iid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 8, "OLE32.dll", "CoGetInterfaceAndReleaseStream").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pStm), address(iid), address(ppv))

fun CoGetInterfaceAndReleaseStream(pStm: CValuesRef<*>?, iid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CoGetInterfaceAndReleaseStream(pStm?.getPointer(this), iid?.getPointer(this), ppv?.getPointer(this)) }

fun PropVariantCopy(pvarDest: CPointer<*>?, pvarSrc: CPointer<*>?): Int = proc(procs, 9, "OLE32.dll", "PropVariantCopy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pvarDest), address(pvarSrc))

fun PropVariantCopy(pvarDest: CValuesRef<*>?, pvarSrc: CValuesRef<*>?): Int = memScoped { PropVariantCopy(pvarDest?.getPointer(this), pvarSrc?.getPointer(this)) }

fun PropVariantClear(pvar: CPointer<*>?): Int = proc(procs, 10, "OLE32.dll", "PropVariantClear").toCPointer<CFunction<(Long) -> Int>>()!!(address(pvar))

fun PropVariantClear(pvar: CValuesRef<*>?): Int = memScoped { PropVariantClear(pvar?.getPointer(this)) }

fun FreePropVariantArray(cVariants: UInt, rgvars: CPointer<*>?): Int = proc(procs, 11, "OLE32.dll", "FreePropVariantArray").toCPointer<CFunction<(Int, Long) -> Int>>()!!(cVariants.toInt(), address(rgvars))

fun FreePropVariantArray(cVariants: UInt, rgvars: CValuesRef<*>?): Int = memScoped { FreePropVariantArray(cVariants, rgvars?.getPointer(this)) }

fun StgCreateDocfile(pwcsName: CPointer<*>?, grfMode: UInt, reserved: UInt, ppstgOpen: CPointer<*>?): Int = proc(procs, 12, "OLE32.dll", "StgCreateDocfile").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(pwcsName), grfMode.toInt(), reserved.toInt(), address(ppstgOpen))

fun StgCreateDocfile(pwcsName: CValuesRef<*>?, grfMode: UInt, reserved: UInt, ppstgOpen: CValuesRef<*>?): Int = memScoped { StgCreateDocfile(pwcsName?.getPointer(this), grfMode, reserved, ppstgOpen?.getPointer(this)) }

fun StgCreateDocfileOnILockBytes(plkbyt: CPointer<*>?, grfMode: UInt, reserved: UInt, ppstgOpen: CPointer<*>?): Int = proc(procs, 13, "OLE32.dll", "StgCreateDocfileOnILockBytes").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(plkbyt), grfMode.toInt(), reserved.toInt(), address(ppstgOpen))

fun StgCreateDocfileOnILockBytes(plkbyt: CValuesRef<*>?, grfMode: UInt, reserved: UInt, ppstgOpen: CValuesRef<*>?): Int = memScoped { StgCreateDocfileOnILockBytes(plkbyt?.getPointer(this), grfMode, reserved, ppstgOpen?.getPointer(this)) }

fun StgOpenStorage(pwcsName: CPointer<*>?, pstgPriority: CPointer<*>?, grfMode: UInt, snbExclude: CPointer<*>?, reserved: UInt, ppstgOpen: CPointer<*>?): Int = proc(procs, 14, "OLE32.dll", "StgOpenStorage").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(pwcsName), address(pstgPriority), grfMode.toInt(), address(snbExclude), reserved.toInt(), address(ppstgOpen))

fun StgOpenStorage(pwcsName: CValuesRef<*>?, pstgPriority: CValuesRef<*>?, grfMode: UInt, snbExclude: CValuesRef<*>?, reserved: UInt, ppstgOpen: CValuesRef<*>?): Int = memScoped { StgOpenStorage(pwcsName?.getPointer(this), pstgPriority?.getPointer(this), grfMode, snbExclude?.getPointer(this), reserved, ppstgOpen?.getPointer(this)) }

fun StgOpenStorageOnILockBytes(plkbyt: CPointer<*>?, pstgPriority: CPointer<*>?, grfMode: UInt, snbExclude: CPointer<*>?, reserved: UInt, ppstgOpen: CPointer<*>?): Int = proc(procs, 15, "OLE32.dll", "StgOpenStorageOnILockBytes").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(plkbyt), address(pstgPriority), grfMode.toInt(), address(snbExclude), reserved.toInt(), address(ppstgOpen))

fun StgOpenStorageOnILockBytes(plkbyt: CValuesRef<*>?, pstgPriority: CValuesRef<*>?, grfMode: UInt, snbExclude: CValuesRef<*>?, reserved: UInt, ppstgOpen: CValuesRef<*>?): Int = memScoped { StgOpenStorageOnILockBytes(plkbyt?.getPointer(this), pstgPriority?.getPointer(this), grfMode, snbExclude?.getPointer(this), reserved, ppstgOpen?.getPointer(this)) }

fun StgIsStorageFile(pwcsName: CPointer<*>?): Int = proc(procs, 16, "OLE32.dll", "StgIsStorageFile").toCPointer<CFunction<(Long) -> Int>>()!!(address(pwcsName))

fun StgIsStorageFile(pwcsName: CValuesRef<*>?): Int = memScoped { StgIsStorageFile(pwcsName?.getPointer(this)) }

fun StgIsStorageILockBytes(plkbyt: CPointer<*>?): Int = proc(procs, 17, "OLE32.dll", "StgIsStorageILockBytes").toCPointer<CFunction<(Long) -> Int>>()!!(address(plkbyt))

fun StgIsStorageILockBytes(plkbyt: CValuesRef<*>?): Int = memScoped { StgIsStorageILockBytes(plkbyt?.getPointer(this)) }

fun StgSetTimes(lpszName: CPointer<*>?, pctime: CPointer<*>?, patime: CPointer<*>?, pmtime: CPointer<*>?): Int = proc(procs, 18, "OLE32.dll", "StgSetTimes").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(lpszName), address(pctime), address(patime), address(pmtime))

fun StgSetTimes(lpszName: CValuesRef<*>?, pctime: CValuesRef<*>?, patime: CValuesRef<*>?, pmtime: CValuesRef<*>?): Int = memScoped { StgSetTimes(lpszName?.getPointer(this), pctime?.getPointer(this), patime?.getPointer(this), pmtime?.getPointer(this)) }

fun StgCreateStorageEx(pwcsName: CPointer<*>?, grfMode: UInt, stgfmt: UInt, grfAttrs: UInt, pStgOptions: CPointer<*>?, pSecurityDescriptor: CPointer<*>?, riid: CPointer<*>?, ppObjectOpen: CPointer<*>?): Int = proc(procs, 19, "OLE32.dll", "StgCreateStorageEx").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(pwcsName), grfMode.toInt(), stgfmt.toInt(), grfAttrs.toInt(), address(pStgOptions), address(pSecurityDescriptor), address(riid), address(ppObjectOpen))

fun StgCreateStorageEx(pwcsName: CValuesRef<*>?, grfMode: UInt, stgfmt: UInt, grfAttrs: UInt, pStgOptions: CValuesRef<*>?, pSecurityDescriptor: CValuesRef<*>?, riid: CValuesRef<*>?, ppObjectOpen: CValuesRef<*>?): Int = memScoped { StgCreateStorageEx(pwcsName?.getPointer(this), grfMode, stgfmt, grfAttrs, pStgOptions?.getPointer(this), pSecurityDescriptor?.getPointer(this), riid?.getPointer(this), ppObjectOpen?.getPointer(this)) }

fun StgOpenStorageEx(pwcsName: CPointer<*>?, grfMode: UInt, stgfmt: UInt, grfAttrs: UInt, pStgOptions: CPointer<*>?, pSecurityDescriptor: CPointer<*>?, riid: CPointer<*>?, ppObjectOpen: CPointer<*>?): Int = proc(procs, 20, "OLE32.dll", "StgOpenStorageEx").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(pwcsName), grfMode.toInt(), stgfmt.toInt(), grfAttrs.toInt(), address(pStgOptions), address(pSecurityDescriptor), address(riid), address(ppObjectOpen))

fun StgOpenStorageEx(pwcsName: CValuesRef<*>?, grfMode: UInt, stgfmt: UInt, grfAttrs: UInt, pStgOptions: CValuesRef<*>?, pSecurityDescriptor: CValuesRef<*>?, riid: CValuesRef<*>?, ppObjectOpen: CValuesRef<*>?): Int = memScoped { StgOpenStorageEx(pwcsName?.getPointer(this), grfMode, stgfmt, grfAttrs, pStgOptions?.getPointer(this), pSecurityDescriptor?.getPointer(this), riid?.getPointer(this), ppObjectOpen?.getPointer(this)) }

fun StgCreatePropStg(pUnk: CPointer<*>?, fmtid: CPointer<*>?, pclsid: CPointer<*>?, grfFlags: UInt, dwReserved: UInt, ppPropStg: CPointer<*>?): Int = proc(procs, 21, "OLE32.dll", "StgCreatePropStg").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(pUnk), address(fmtid), address(pclsid), grfFlags.toInt(), dwReserved.toInt(), address(ppPropStg))

fun StgCreatePropStg(pUnk: CValuesRef<*>?, fmtid: CValuesRef<*>?, pclsid: CValuesRef<*>?, grfFlags: UInt, dwReserved: UInt, ppPropStg: CValuesRef<*>?): Int = memScoped { StgCreatePropStg(pUnk?.getPointer(this), fmtid?.getPointer(this), pclsid?.getPointer(this), grfFlags, dwReserved, ppPropStg?.getPointer(this)) }

fun StgOpenPropStg(pUnk: CPointer<*>?, fmtid: CPointer<*>?, grfFlags: UInt, dwReserved: UInt, ppPropStg: CPointer<*>?): Int = proc(procs, 22, "OLE32.dll", "StgOpenPropStg").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(pUnk), address(fmtid), grfFlags.toInt(), dwReserved.toInt(), address(ppPropStg))

fun StgOpenPropStg(pUnk: CValuesRef<*>?, fmtid: CValuesRef<*>?, grfFlags: UInt, dwReserved: UInt, ppPropStg: CValuesRef<*>?): Int = memScoped { StgOpenPropStg(pUnk?.getPointer(this), fmtid?.getPointer(this), grfFlags, dwReserved, ppPropStg?.getPointer(this)) }

fun StgCreatePropSetStg(pStorage: CPointer<*>?, dwReserved: UInt, ppPropSetStg: CPointer<*>?): Int = proc(procs, 23, "OLE32.dll", "StgCreatePropSetStg").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pStorage), dwReserved.toInt(), address(ppPropSetStg))

fun StgCreatePropSetStg(pStorage: CValuesRef<*>?, dwReserved: UInt, ppPropSetStg: CValuesRef<*>?): Int = memScoped { StgCreatePropSetStg(pStorage?.getPointer(this), dwReserved, ppPropSetStg?.getPointer(this)) }

fun FmtIdToPropStgName(pfmtid: CPointer<*>?, oszName: CPointer<*>?): Int = proc(procs, 24, "OLE32.dll", "FmtIdToPropStgName").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pfmtid), address(oszName))

fun FmtIdToPropStgName(pfmtid: CValuesRef<*>?, oszName: CValuesRef<*>?): Int = memScoped { FmtIdToPropStgName(pfmtid?.getPointer(this), oszName?.getPointer(this)) }

fun PropStgNameToFmtId(oszName: CPointer<*>?, pfmtid: CPointer<*>?): Int = proc(procs, 25, "OLE32.dll", "PropStgNameToFmtId").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(oszName), address(pfmtid))

fun PropStgNameToFmtId(oszName: CValuesRef<*>?, pfmtid: CValuesRef<*>?): Int = memScoped { PropStgNameToFmtId(oszName?.getPointer(this), pfmtid?.getPointer(this)) }

fun ReadClassStg(pStg: CPointer<*>?, pclsid: CPointer<*>?): Int = proc(procs, 26, "OLE32.dll", "ReadClassStg").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pStg), address(pclsid))

fun ReadClassStg(pStg: CValuesRef<*>?, pclsid: CValuesRef<*>?): Int = memScoped { ReadClassStg(pStg?.getPointer(this), pclsid?.getPointer(this)) }

fun WriteClassStg(pStg: CPointer<*>?, rclsid: CPointer<*>?): Int = proc(procs, 27, "OLE32.dll", "WriteClassStg").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pStg), address(rclsid))

fun WriteClassStg(pStg: CValuesRef<*>?, rclsid: CValuesRef<*>?): Int = memScoped { WriteClassStg(pStg?.getPointer(this), rclsid?.getPointer(this)) }

fun ReadClassStm(pStm: CPointer<*>?, pclsid: CPointer<*>?): Int = proc(procs, 28, "OLE32.dll", "ReadClassStm").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pStm), address(pclsid))

fun ReadClassStm(pStm: CValuesRef<*>?, pclsid: CValuesRef<*>?): Int = memScoped { ReadClassStm(pStm?.getPointer(this), pclsid?.getPointer(this)) }

fun WriteClassStm(pStm: CPointer<*>?, rclsid: CPointer<*>?): Int = proc(procs, 29, "OLE32.dll", "WriteClassStm").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pStm), address(rclsid))

fun WriteClassStm(pStm: CValuesRef<*>?, rclsid: CValuesRef<*>?): Int = memScoped { WriteClassStm(pStm?.getPointer(this), rclsid?.getPointer(this)) }

fun GetHGlobalFromILockBytes(plkbyt: CPointer<*>?, phglobal: CPointer<*>?): Int = proc(procs, 30, "OLE32.dll", "GetHGlobalFromILockBytes").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(plkbyt), address(phglobal))

fun GetHGlobalFromILockBytes(plkbyt: CValuesRef<*>?, phglobal: CValuesRef<*>?): Int = memScoped { GetHGlobalFromILockBytes(plkbyt?.getPointer(this), phglobal?.getPointer(this)) }

fun CreateILockBytesOnHGlobal(hGlobal: CPointer<*>?, fDeleteOnRelease: Int, pplkbyt: CPointer<*>?): Int = proc(procs, 31, "OLE32.dll", "CreateILockBytesOnHGlobal").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hGlobal), fDeleteOnRelease, address(pplkbyt))

fun CreateILockBytesOnHGlobal(hGlobal: CValuesRef<*>?, fDeleteOnRelease: Int, pplkbyt: CValuesRef<*>?): Int = memScoped { CreateILockBytesOnHGlobal(hGlobal?.getPointer(this), fDeleteOnRelease, pplkbyt?.getPointer(this)) }

fun GetConvertStg(pStg: CPointer<*>?): Int = proc(procs, 32, "OLE32.dll", "GetConvertStg").toCPointer<CFunction<(Long) -> Int>>()!!(address(pStg))

fun GetConvertStg(pStg: CValuesRef<*>?): Int = memScoped { GetConvertStg(pStg?.getPointer(this)) }

fun StgConvertVariantToProperty(pvar: CPointer<*>?, CodePage: UShort, pprop: CPointer<*>?, pcb: CPointer<*>?, pid: UInt, fReserved: UByte, pcIndirect: CPointer<*>?): COpaquePointer? = proc(procs, 33, "ole32.dll", "StgConvertVariantToProperty").toCPointer<CFunction<(Long, Int, Long, Long, Int, Int, Long) -> Long>>()!!(address(pvar), CodePage.toInt(), address(pprop), address(pcb), pid.toInt(), fReserved.toInt(), address(pcIndirect)).toCPointer<COpaque>()

fun StgConvertVariantToProperty(pvar: CValuesRef<*>?, CodePage: UShort, pprop: CValuesRef<*>?, pcb: CValuesRef<*>?, pid: UInt, fReserved: UByte, pcIndirect: CValuesRef<*>?): COpaquePointer? = memScoped { StgConvertVariantToProperty(pvar?.getPointer(this), CodePage, pprop?.getPointer(this), pcb?.getPointer(this), pid, fReserved, pcIndirect?.getPointer(this)) }

fun StgConvertPropertyToVariant(pprop: CPointer<*>?, CodePage: UShort, pvar: CPointer<*>?, pma: CPointer<*>?): UByte = proc(procs, 34, "ole32.dll", "StgConvertPropertyToVariant").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pprop), CodePage.toInt(), address(pvar), address(pma)).toUByte()

fun StgConvertPropertyToVariant(pprop: CValuesRef<*>?, CodePage: UShort, pvar: CValuesRef<*>?, pma: CValuesRef<*>?): UByte = memScoped { StgConvertPropertyToVariant(pprop?.getPointer(this), CodePage, pvar?.getPointer(this), pma?.getPointer(this)) }

fun StgPropertyLengthAsVariant(pProp: CPointer<*>?, cbProp: UInt, CodePage: UShort, bReserved: UByte): UInt = proc(procs, 35, "ole32.dll", "StgPropertyLengthAsVariant").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(pProp), cbProp.toInt(), CodePage.toInt(), bReserved.toInt()).toUInt()

fun StgPropertyLengthAsVariant(pProp: CValuesRef<*>?, cbProp: UInt, CodePage: UShort, bReserved: UByte): UInt = memScoped { StgPropertyLengthAsVariant(pProp?.getPointer(this), cbProp, CodePage, bReserved) }

fun WriteFmtUserTypeStg(pstg: CPointer<*>?, cf: UShort, lpszUserType: CPointer<*>?): Int = proc(procs, 36, "OLE32.dll", "WriteFmtUserTypeStg").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pstg), cf.toInt(), address(lpszUserType))

fun WriteFmtUserTypeStg(pstg: CValuesRef<*>?, cf: UShort, lpszUserType: CValuesRef<*>?): Int = memScoped { WriteFmtUserTypeStg(pstg?.getPointer(this), cf, lpszUserType?.getPointer(this)) }

fun ReadFmtUserTypeStg(pstg: CPointer<*>?, pcf: CPointer<*>?, lplpszUserType: CPointer<*>?): Int = proc(procs, 37, "OLE32.dll", "ReadFmtUserTypeStg").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pstg), address(pcf), address(lplpszUserType))

fun ReadFmtUserTypeStg(pstg: CValuesRef<*>?, pcf: CValuesRef<*>?, lplpszUserType: CValuesRef<*>?): Int = memScoped { ReadFmtUserTypeStg(pstg?.getPointer(this), pcf?.getPointer(this), lplpszUserType?.getPointer(this)) }

fun OleConvertOLESTREAMToIStorage(lpolestream: CPointer<*>?, pstg: CPointer<*>?, ptd: CPointer<*>?): Int = proc(procs, 38, "ole32.dll", "OleConvertOLESTREAMToIStorage").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpolestream), address(pstg), address(ptd))

fun OleConvertOLESTREAMToIStorage(lpolestream: CValuesRef<*>?, pstg: CValuesRef<*>?, ptd: CValuesRef<*>?): Int = memScoped { OleConvertOLESTREAMToIStorage(lpolestream?.getPointer(this), pstg?.getPointer(this), ptd?.getPointer(this)) }

fun OleConvertIStorageToOLESTREAM(pstg: CPointer<*>?, lpolestream: CPointer<*>?): Int = proc(procs, 39, "ole32.dll", "OleConvertIStorageToOLESTREAM").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pstg), address(lpolestream))

fun OleConvertIStorageToOLESTREAM(pstg: CValuesRef<*>?, lpolestream: CValuesRef<*>?): Int = memScoped { OleConvertIStorageToOLESTREAM(pstg?.getPointer(this), lpolestream?.getPointer(this)) }

fun SetConvertStg(pStg: CPointer<*>?, fConvert: Int): Int = proc(procs, 40, "OLE32.dll", "SetConvertStg").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pStg), fConvert)

fun SetConvertStg(pStg: CValuesRef<*>?, fConvert: Int): Int = memScoped { SetConvertStg(pStg?.getPointer(this), fConvert) }

fun OleConvertIStorageToOLESTREAMEx(pstg: CPointer<*>?, cfFormat: UShort, lWidth: Int, lHeight: Int, dwSize: UInt, pmedium: CPointer<*>?, polestm: CPointer<*>?): Int = proc(procs, 41, "ole32.dll", "OleConvertIStorageToOLESTREAMEx").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long, Long) -> Int>>()!!(address(pstg), cfFormat.toInt(), lWidth, lHeight, dwSize.toInt(), address(pmedium), address(polestm))

fun OleConvertIStorageToOLESTREAMEx(pstg: CValuesRef<*>?, cfFormat: UShort, lWidth: Int, lHeight: Int, dwSize: UInt, pmedium: CValuesRef<*>?, polestm: CValuesRef<*>?): Int = memScoped { OleConvertIStorageToOLESTREAMEx(pstg?.getPointer(this), cfFormat, lWidth, lHeight, dwSize, pmedium?.getPointer(this), polestm?.getPointer(this)) }

fun OleConvertOLESTREAMToIStorageEx(polestm: CPointer<*>?, pstg: CPointer<*>?, pcfFormat: CPointer<*>?, plwWidth: CPointer<*>?, plHeight: CPointer<*>?, pdwSize: CPointer<*>?, pmedium: CPointer<*>?): Int = proc(procs, 42, "ole32.dll", "OleConvertOLESTREAMToIStorageEx").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(polestm), address(pstg), address(pcfFormat), address(plwWidth), address(plHeight), address(pdwSize), address(pmedium))

fun OleConvertOLESTREAMToIStorageEx(polestm: CValuesRef<*>?, pstg: CValuesRef<*>?, pcfFormat: CValuesRef<*>?, plwWidth: CValuesRef<*>?, plHeight: CValuesRef<*>?, pdwSize: CValuesRef<*>?, pmedium: CValuesRef<*>?): Int = memScoped { OleConvertOLESTREAMToIStorageEx(polestm?.getPointer(this), pstg?.getPointer(this), pcfFormat?.getPointer(this), plwWidth?.getPointer(this), plHeight?.getPointer(this), pdwSize?.getPointer(this), pmedium?.getPointer(this)) }

fun PropVariantToWinRTPropertyValue(propvar: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 43, "PROPSYS.dll", "PropVariantToWinRTPropertyValue").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propvar), address(riid), address(ppv))

fun PropVariantToWinRTPropertyValue(propvar: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { PropVariantToWinRTPropertyValue(propvar?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

fun WinRTPropertyValueToPropVariant(punkPropertyValue: CPointer<*>?, ppropvar: CPointer<*>?): Int = proc(procs, 44, "PROPSYS.dll", "WinRTPropertyValueToPropVariant").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(punkPropertyValue), address(ppropvar))

fun WinRTPropertyValueToPropVariant(punkPropertyValue: CValuesRef<*>?, ppropvar: CValuesRef<*>?): Int = memScoped { WinRTPropertyValueToPropVariant(punkPropertyValue?.getPointer(this), ppropvar?.getPointer(this)) }

fun InitPropVariantFromResource(hinst: CPointer<*>?, id: UInt, ppropvar: CPointer<*>?): Int = proc(procs, 45, "PROPSYS.dll", "InitPropVariantFromResource").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hinst), id.toInt(), address(ppropvar))

fun InitPropVariantFromResource(hinst: CValuesRef<*>?, id: UInt, ppropvar: CValuesRef<*>?): Int = memScoped { InitPropVariantFromResource(hinst?.getPointer(this), id, ppropvar?.getPointer(this)) }

fun InitPropVariantFromBuffer(pv: CPointer<*>?, cb: UInt, ppropvar: CPointer<*>?): Int = proc(procs, 46, "PROPSYS.dll", "InitPropVariantFromBuffer").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pv), cb.toInt(), address(ppropvar))

fun InitPropVariantFromBuffer(pv: CValuesRef<*>?, cb: UInt, ppropvar: CValuesRef<*>?): Int = memScoped { InitPropVariantFromBuffer(pv?.getPointer(this), cb, ppropvar?.getPointer(this)) }

fun InitPropVariantFromCLSID(clsid: CPointer<*>?, ppropvar: CPointer<*>?): Int = proc(procs, 47, "PROPSYS.dll", "InitPropVariantFromCLSID").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(clsid), address(ppropvar))

fun InitPropVariantFromCLSID(clsid: CValuesRef<*>?, ppropvar: CValuesRef<*>?): Int = memScoped { InitPropVariantFromCLSID(clsid?.getPointer(this), ppropvar?.getPointer(this)) }

fun InitPropVariantFromGUIDAsString(guid: CPointer<*>?, ppropvar: CPointer<*>?): Int = proc(procs, 48, "PROPSYS.dll", "InitPropVariantFromGUIDAsString").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(guid), address(ppropvar))

fun InitPropVariantFromGUIDAsString(guid: CValuesRef<*>?, ppropvar: CValuesRef<*>?): Int = memScoped { InitPropVariantFromGUIDAsString(guid?.getPointer(this), ppropvar?.getPointer(this)) }

fun InitPropVariantFromFileTime(pftIn: CPointer<*>?, ppropvar: CPointer<*>?): Int = proc(procs, 49, "PROPSYS.dll", "InitPropVariantFromFileTime").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pftIn), address(ppropvar))

fun InitPropVariantFromFileTime(pftIn: CValuesRef<*>?, ppropvar: CValuesRef<*>?): Int = memScoped { InitPropVariantFromFileTime(pftIn?.getPointer(this), ppropvar?.getPointer(this)) }

fun InitPropVariantFromPropVariantVectorElem(propvarIn: CPointer<*>?, iElem: UInt, ppropvar: CPointer<*>?): Int = proc(procs, 50, "PROPSYS.dll", "InitPropVariantFromPropVariantVectorElem").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(propvarIn), iElem.toInt(), address(ppropvar))

fun InitPropVariantFromPropVariantVectorElem(propvarIn: CValuesRef<*>?, iElem: UInt, ppropvar: CValuesRef<*>?): Int = memScoped { InitPropVariantFromPropVariantVectorElem(propvarIn?.getPointer(this), iElem, ppropvar?.getPointer(this)) }

fun InitPropVariantVectorFromPropVariant(propvarSingle: CPointer<*>?, ppropvarVector: CPointer<*>?): Int = proc(procs, 51, "PROPSYS.dll", "InitPropVariantVectorFromPropVariant").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(propvarSingle), address(ppropvarVector))

fun InitPropVariantVectorFromPropVariant(propvarSingle: CValuesRef<*>?, ppropvarVector: CValuesRef<*>?): Int = memScoped { InitPropVariantVectorFromPropVariant(propvarSingle?.getPointer(this), ppropvarVector?.getPointer(this)) }

fun InitPropVariantFromBooleanVector(prgf: CPointer<*>?, cElems: UInt, ppropvar: CPointer<*>?): Int = proc(procs, 52, "PROPSYS.dll", "InitPropVariantFromBooleanVector").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(prgf), cElems.toInt(), address(ppropvar))

fun InitPropVariantFromBooleanVector(prgf: CValuesRef<*>?, cElems: UInt, ppropvar: CValuesRef<*>?): Int = memScoped { InitPropVariantFromBooleanVector(prgf?.getPointer(this), cElems, ppropvar?.getPointer(this)) }

fun InitPropVariantFromInt16Vector(prgn: CPointer<*>?, cElems: UInt, ppropvar: CPointer<*>?): Int = proc(procs, 53, "PROPSYS.dll", "InitPropVariantFromInt16Vector").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(prgn), cElems.toInt(), address(ppropvar))

fun InitPropVariantFromInt16Vector(prgn: CValuesRef<*>?, cElems: UInt, ppropvar: CValuesRef<*>?): Int = memScoped { InitPropVariantFromInt16Vector(prgn?.getPointer(this), cElems, ppropvar?.getPointer(this)) }

fun InitPropVariantFromUInt16Vector(prgn: CPointer<*>?, cElems: UInt, ppropvar: CPointer<*>?): Int = proc(procs, 54, "PROPSYS.dll", "InitPropVariantFromUInt16Vector").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(prgn), cElems.toInt(), address(ppropvar))

fun InitPropVariantFromUInt16Vector(prgn: CValuesRef<*>?, cElems: UInt, ppropvar: CValuesRef<*>?): Int = memScoped { InitPropVariantFromUInt16Vector(prgn?.getPointer(this), cElems, ppropvar?.getPointer(this)) }

fun InitPropVariantFromInt32Vector(prgn: CPointer<*>?, cElems: UInt, ppropvar: CPointer<*>?): Int = proc(procs, 55, "PROPSYS.dll", "InitPropVariantFromInt32Vector").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(prgn), cElems.toInt(), address(ppropvar))

fun InitPropVariantFromInt32Vector(prgn: CValuesRef<*>?, cElems: UInt, ppropvar: CValuesRef<*>?): Int = memScoped { InitPropVariantFromInt32Vector(prgn?.getPointer(this), cElems, ppropvar?.getPointer(this)) }

fun InitPropVariantFromUInt32Vector(prgn: CPointer<*>?, cElems: UInt, ppropvar: CPointer<*>?): Int = proc(procs, 56, "PROPSYS.dll", "InitPropVariantFromUInt32Vector").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(prgn), cElems.toInt(), address(ppropvar))

fun InitPropVariantFromUInt32Vector(prgn: CValuesRef<*>?, cElems: UInt, ppropvar: CValuesRef<*>?): Int = memScoped { InitPropVariantFromUInt32Vector(prgn?.getPointer(this), cElems, ppropvar?.getPointer(this)) }

fun InitPropVariantFromInt64Vector(prgn: CPointer<*>?, cElems: UInt, ppropvar: CPointer<*>?): Int = proc(procs, 57, "PROPSYS.dll", "InitPropVariantFromInt64Vector").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(prgn), cElems.toInt(), address(ppropvar))

fun InitPropVariantFromInt64Vector(prgn: CValuesRef<*>?, cElems: UInt, ppropvar: CValuesRef<*>?): Int = memScoped { InitPropVariantFromInt64Vector(prgn?.getPointer(this), cElems, ppropvar?.getPointer(this)) }

fun InitPropVariantFromUInt64Vector(prgn: CPointer<*>?, cElems: UInt, ppropvar: CPointer<*>?): Int = proc(procs, 58, "PROPSYS.dll", "InitPropVariantFromUInt64Vector").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(prgn), cElems.toInt(), address(ppropvar))

fun InitPropVariantFromUInt64Vector(prgn: CValuesRef<*>?, cElems: UInt, ppropvar: CValuesRef<*>?): Int = memScoped { InitPropVariantFromUInt64Vector(prgn?.getPointer(this), cElems, ppropvar?.getPointer(this)) }

fun InitPropVariantFromDoubleVector(prgn: CPointer<*>?, cElems: UInt, ppropvar: CPointer<*>?): Int = proc(procs, 59, "PROPSYS.dll", "InitPropVariantFromDoubleVector").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(prgn), cElems.toInt(), address(ppropvar))

fun InitPropVariantFromDoubleVector(prgn: CValuesRef<*>?, cElems: UInt, ppropvar: CValuesRef<*>?): Int = memScoped { InitPropVariantFromDoubleVector(prgn?.getPointer(this), cElems, ppropvar?.getPointer(this)) }

fun InitPropVariantFromFileTimeVector(prgft: CPointer<*>?, cElems: UInt, ppropvar: CPointer<*>?): Int = proc(procs, 60, "PROPSYS.dll", "InitPropVariantFromFileTimeVector").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(prgft), cElems.toInt(), address(ppropvar))

fun InitPropVariantFromFileTimeVector(prgft: CValuesRef<*>?, cElems: UInt, ppropvar: CValuesRef<*>?): Int = memScoped { InitPropVariantFromFileTimeVector(prgft?.getPointer(this), cElems, ppropvar?.getPointer(this)) }

fun InitPropVariantFromStringVector(prgsz: CPointer<*>?, cElems: UInt, ppropvar: CPointer<*>?): Int = proc(procs, 61, "PROPSYS.dll", "InitPropVariantFromStringVector").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(prgsz), cElems.toInt(), address(ppropvar))

fun InitPropVariantFromStringVector(prgsz: CValuesRef<*>?, cElems: UInt, ppropvar: CValuesRef<*>?): Int = memScoped { InitPropVariantFromStringVector(prgsz?.getPointer(this), cElems, ppropvar?.getPointer(this)) }

fun InitPropVariantFromStringAsVector(psz: CPointer<*>?, ppropvar: CPointer<*>?): Int = proc(procs, 62, "PROPSYS.dll", "InitPropVariantFromStringAsVector").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(psz), address(ppropvar))

fun InitPropVariantFromStringAsVector(psz: CValuesRef<*>?, ppropvar: CValuesRef<*>?): Int = memScoped { InitPropVariantFromStringAsVector(psz?.getPointer(this), ppropvar?.getPointer(this)) }

fun PropVariantToBooleanWithDefault(propvarIn: CPointer<*>?, fDefault: Int): Int = proc(procs, 63, "PROPSYS.dll", "PropVariantToBooleanWithDefault").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(propvarIn), fDefault)

fun PropVariantToBooleanWithDefault(propvarIn: CValuesRef<*>?, fDefault: Int): Int = memScoped { PropVariantToBooleanWithDefault(propvarIn?.getPointer(this), fDefault) }

fun PropVariantToInt16WithDefault(propvarIn: CPointer<*>?, iDefault: Short): Short = proc(procs, 64, "PROPSYS.dll", "PropVariantToInt16WithDefault").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(propvarIn), iDefault.toInt()).toShort()

fun PropVariantToInt16WithDefault(propvarIn: CValuesRef<*>?, iDefault: Short): Short = memScoped { PropVariantToInt16WithDefault(propvarIn?.getPointer(this), iDefault) }

fun PropVariantToUInt16WithDefault(propvarIn: CPointer<*>?, uiDefault: UShort): UShort = proc(procs, 65, "PROPSYS.dll", "PropVariantToUInt16WithDefault").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(propvarIn), uiDefault.toInt()).toUShort()

fun PropVariantToUInt16WithDefault(propvarIn: CValuesRef<*>?, uiDefault: UShort): UShort = memScoped { PropVariantToUInt16WithDefault(propvarIn?.getPointer(this), uiDefault) }

fun PropVariantToInt32WithDefault(propvarIn: CPointer<*>?, lDefault: Int): Int = proc(procs, 66, "PROPSYS.dll", "PropVariantToInt32WithDefault").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(propvarIn), lDefault)

fun PropVariantToInt32WithDefault(propvarIn: CValuesRef<*>?, lDefault: Int): Int = memScoped { PropVariantToInt32WithDefault(propvarIn?.getPointer(this), lDefault) }

fun PropVariantToUInt32WithDefault(propvarIn: CPointer<*>?, ulDefault: UInt): UInt = proc(procs, 67, "PROPSYS.dll", "PropVariantToUInt32WithDefault").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(propvarIn), ulDefault.toInt()).toUInt()

fun PropVariantToUInt32WithDefault(propvarIn: CValuesRef<*>?, ulDefault: UInt): UInt = memScoped { PropVariantToUInt32WithDefault(propvarIn?.getPointer(this), ulDefault) }

fun PropVariantToInt64WithDefault(propvarIn: CPointer<*>?, llDefault: Long): Long = proc(procs, 68, "PROPSYS.dll", "PropVariantToInt64WithDefault").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(propvarIn), llDefault)

fun PropVariantToInt64WithDefault(propvarIn: CValuesRef<*>?, llDefault: Long): Long = memScoped { PropVariantToInt64WithDefault(propvarIn?.getPointer(this), llDefault) }

fun PropVariantToUInt64WithDefault(propvarIn: CPointer<*>?, ullDefault: ULong): ULong = proc(procs, 69, "PROPSYS.dll", "PropVariantToUInt64WithDefault").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(propvarIn), ullDefault.toLong()).toULong()

fun PropVariantToUInt64WithDefault(propvarIn: CValuesRef<*>?, ullDefault: ULong): ULong = memScoped { PropVariantToUInt64WithDefault(propvarIn?.getPointer(this), ullDefault) }

fun PropVariantToDoubleWithDefault(propvarIn: CPointer<*>?, dblDefault: Double): Double = proc(procs, 70, "PROPSYS.dll", "PropVariantToDoubleWithDefault").toCPointer<CFunction<(Long, Double) -> Double>>()!!(address(propvarIn), dblDefault)

fun PropVariantToDoubleWithDefault(propvarIn: CValuesRef<*>?, dblDefault: Double): Double = memScoped { PropVariantToDoubleWithDefault(propvarIn?.getPointer(this), dblDefault) }

fun PropVariantToStringWithDefault(propvarIn: CPointer<*>?, pszDefault: CPointer<*>?): COpaquePointer? = proc(procs, 71, "PROPSYS.dll", "PropVariantToStringWithDefault").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(propvarIn), address(pszDefault)).toCPointer<COpaque>()

fun PropVariantToStringWithDefault(propvarIn: CValuesRef<*>?, pszDefault: CValuesRef<*>?): COpaquePointer? = memScoped { PropVariantToStringWithDefault(propvarIn?.getPointer(this), pszDefault?.getPointer(this)) }

fun PropVariantToBoolean(propvarIn: CPointer<*>?, pfRet: CPointer<*>?): Int = proc(procs, 72, "PROPSYS.dll", "PropVariantToBoolean").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(propvarIn), address(pfRet))

fun PropVariantToBoolean(propvarIn: CValuesRef<*>?, pfRet: CValuesRef<*>?): Int = memScoped { PropVariantToBoolean(propvarIn?.getPointer(this), pfRet?.getPointer(this)) }

fun PropVariantToInt16(propvarIn: CPointer<*>?, piRet: CPointer<*>?): Int = proc(procs, 73, "PROPSYS.dll", "PropVariantToInt16").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(propvarIn), address(piRet))

fun PropVariantToInt16(propvarIn: CValuesRef<*>?, piRet: CValuesRef<*>?): Int = memScoped { PropVariantToInt16(propvarIn?.getPointer(this), piRet?.getPointer(this)) }

fun PropVariantToUInt16(propvarIn: CPointer<*>?, puiRet: CPointer<*>?): Int = proc(procs, 74, "PROPSYS.dll", "PropVariantToUInt16").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(propvarIn), address(puiRet))

fun PropVariantToUInt16(propvarIn: CValuesRef<*>?, puiRet: CValuesRef<*>?): Int = memScoped { PropVariantToUInt16(propvarIn?.getPointer(this), puiRet?.getPointer(this)) }

fun PropVariantToInt32(propvarIn: CPointer<*>?, plRet: CPointer<*>?): Int = proc(procs, 75, "PROPSYS.dll", "PropVariantToInt32").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(propvarIn), address(plRet))

fun PropVariantToInt32(propvarIn: CValuesRef<*>?, plRet: CValuesRef<*>?): Int = memScoped { PropVariantToInt32(propvarIn?.getPointer(this), plRet?.getPointer(this)) }

fun PropVariantToUInt32(propvarIn: CPointer<*>?, pulRet: CPointer<*>?): Int = proc(procs, 76, "PROPSYS.dll", "PropVariantToUInt32").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(propvarIn), address(pulRet))

fun PropVariantToUInt32(propvarIn: CValuesRef<*>?, pulRet: CValuesRef<*>?): Int = memScoped { PropVariantToUInt32(propvarIn?.getPointer(this), pulRet?.getPointer(this)) }

fun PropVariantToInt64(propvarIn: CPointer<*>?, pllRet: CPointer<*>?): Int = proc(procs, 77, "PROPSYS.dll", "PropVariantToInt64").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(propvarIn), address(pllRet))

fun PropVariantToInt64(propvarIn: CValuesRef<*>?, pllRet: CValuesRef<*>?): Int = memScoped { PropVariantToInt64(propvarIn?.getPointer(this), pllRet?.getPointer(this)) }

fun PropVariantToUInt64(propvarIn: CPointer<*>?, pullRet: CPointer<*>?): Int = proc(procs, 78, "PROPSYS.dll", "PropVariantToUInt64").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(propvarIn), address(pullRet))

fun PropVariantToUInt64(propvarIn: CValuesRef<*>?, pullRet: CValuesRef<*>?): Int = memScoped { PropVariantToUInt64(propvarIn?.getPointer(this), pullRet?.getPointer(this)) }

fun PropVariantToDouble(propvarIn: CPointer<*>?, pdblRet: CPointer<*>?): Int = proc(procs, 79, "PROPSYS.dll", "PropVariantToDouble").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(propvarIn), address(pdblRet))

fun PropVariantToDouble(propvarIn: CValuesRef<*>?, pdblRet: CValuesRef<*>?): Int = memScoped { PropVariantToDouble(propvarIn?.getPointer(this), pdblRet?.getPointer(this)) }

fun PropVariantToBuffer(propvar: CPointer<*>?, pv: CPointer<*>?, cb: UInt): Int = proc(procs, 80, "PROPSYS.dll", "PropVariantToBuffer").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(propvar), address(pv), cb.toInt())

fun PropVariantToBuffer(propvar: CValuesRef<*>?, pv: CValuesRef<*>?, cb: UInt): Int = memScoped { PropVariantToBuffer(propvar?.getPointer(this), pv?.getPointer(this), cb) }

fun PropVariantToString(propvar: CPointer<*>?, psz: CPointer<*>?, cch: UInt): Int = proc(procs, 81, "PROPSYS.dll", "PropVariantToString").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(propvar), address(psz), cch.toInt())

fun PropVariantToString(propvar: CValuesRef<*>?, psz: CValuesRef<*>?, cch: UInt): Int = memScoped { PropVariantToString(propvar?.getPointer(this), psz?.getPointer(this), cch) }

fun PropVariantToGUID(propvar: CPointer<*>?, pguid: CPointer<*>?): Int = proc(procs, 82, "PROPSYS.dll", "PropVariantToGUID").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(propvar), address(pguid))

fun PropVariantToGUID(propvar: CValuesRef<*>?, pguid: CValuesRef<*>?): Int = memScoped { PropVariantToGUID(propvar?.getPointer(this), pguid?.getPointer(this)) }

fun PropVariantToStringAlloc(propvar: CPointer<*>?, ppszOut: CPointer<*>?): Int = proc(procs, 83, "PROPSYS.dll", "PropVariantToStringAlloc").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(propvar), address(ppszOut))

fun PropVariantToStringAlloc(propvar: CValuesRef<*>?, ppszOut: CValuesRef<*>?): Int = memScoped { PropVariantToStringAlloc(propvar?.getPointer(this), ppszOut?.getPointer(this)) }

fun PropVariantToBSTR(propvar: CPointer<*>?, pbstrOut: CPointer<*>?): Int = proc(procs, 84, "PROPSYS.dll", "PropVariantToBSTR").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(propvar), address(pbstrOut))

fun PropVariantToBSTR(propvar: CValuesRef<*>?, pbstrOut: CValuesRef<*>?): Int = memScoped { PropVariantToBSTR(propvar?.getPointer(this), pbstrOut?.getPointer(this)) }

fun PropVariantToFileTime(propvar: CPointer<*>?, pstfOut: Int, pftOut: CPointer<*>?): Int = proc(procs, 85, "PROPSYS.dll", "PropVariantToFileTime").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(propvar), pstfOut, address(pftOut))

fun PropVariantToFileTime(propvar: CValuesRef<*>?, pstfOut: Int, pftOut: CValuesRef<*>?): Int = memScoped { PropVariantToFileTime(propvar?.getPointer(this), pstfOut, pftOut?.getPointer(this)) }

fun PropVariantGetElementCount(propvar: CPointer<*>?): UInt = proc(procs, 86, "PROPSYS.dll", "PropVariantGetElementCount").toCPointer<CFunction<(Long) -> Int>>()!!(address(propvar)).toUInt()

fun PropVariantGetElementCount(propvar: CValuesRef<*>?): UInt = memScoped { PropVariantGetElementCount(propvar?.getPointer(this)) }

fun PropVariantToBooleanVector(propvar: CPointer<*>?, prgf: CPointer<*>?, crgf: UInt, pcElem: CPointer<*>?): Int = proc(procs, 87, "PROPSYS.dll", "PropVariantToBooleanVector").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(propvar), address(prgf), crgf.toInt(), address(pcElem))

fun PropVariantToBooleanVector(propvar: CValuesRef<*>?, prgf: CValuesRef<*>?, crgf: UInt, pcElem: CValuesRef<*>?): Int = memScoped { PropVariantToBooleanVector(propvar?.getPointer(this), prgf?.getPointer(this), crgf, pcElem?.getPointer(this)) }

fun PropVariantToInt16Vector(propvar: CPointer<*>?, prgn: CPointer<*>?, crgn: UInt, pcElem: CPointer<*>?): Int = proc(procs, 88, "PROPSYS.dll", "PropVariantToInt16Vector").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(propvar), address(prgn), crgn.toInt(), address(pcElem))

fun PropVariantToInt16Vector(propvar: CValuesRef<*>?, prgn: CValuesRef<*>?, crgn: UInt, pcElem: CValuesRef<*>?): Int = memScoped { PropVariantToInt16Vector(propvar?.getPointer(this), prgn?.getPointer(this), crgn, pcElem?.getPointer(this)) }

fun PropVariantToUInt16Vector(propvar: CPointer<*>?, prgn: CPointer<*>?, crgn: UInt, pcElem: CPointer<*>?): Int = proc(procs, 89, "PROPSYS.dll", "PropVariantToUInt16Vector").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(propvar), address(prgn), crgn.toInt(), address(pcElem))

fun PropVariantToUInt16Vector(propvar: CValuesRef<*>?, prgn: CValuesRef<*>?, crgn: UInt, pcElem: CValuesRef<*>?): Int = memScoped { PropVariantToUInt16Vector(propvar?.getPointer(this), prgn?.getPointer(this), crgn, pcElem?.getPointer(this)) }

fun PropVariantToInt32Vector(propvar: CPointer<*>?, prgn: CPointer<*>?, crgn: UInt, pcElem: CPointer<*>?): Int = proc(procs, 90, "PROPSYS.dll", "PropVariantToInt32Vector").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(propvar), address(prgn), crgn.toInt(), address(pcElem))

fun PropVariantToInt32Vector(propvar: CValuesRef<*>?, prgn: CValuesRef<*>?, crgn: UInt, pcElem: CValuesRef<*>?): Int = memScoped { PropVariantToInt32Vector(propvar?.getPointer(this), prgn?.getPointer(this), crgn, pcElem?.getPointer(this)) }

fun PropVariantToUInt32Vector(propvar: CPointer<*>?, prgn: CPointer<*>?, crgn: UInt, pcElem: CPointer<*>?): Int = proc(procs, 91, "PROPSYS.dll", "PropVariantToUInt32Vector").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(propvar), address(prgn), crgn.toInt(), address(pcElem))

fun PropVariantToUInt32Vector(propvar: CValuesRef<*>?, prgn: CValuesRef<*>?, crgn: UInt, pcElem: CValuesRef<*>?): Int = memScoped { PropVariantToUInt32Vector(propvar?.getPointer(this), prgn?.getPointer(this), crgn, pcElem?.getPointer(this)) }

fun PropVariantToInt64Vector(propvar: CPointer<*>?, prgn: CPointer<*>?, crgn: UInt, pcElem: CPointer<*>?): Int = proc(procs, 92, "PROPSYS.dll", "PropVariantToInt64Vector").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(propvar), address(prgn), crgn.toInt(), address(pcElem))

fun PropVariantToInt64Vector(propvar: CValuesRef<*>?, prgn: CValuesRef<*>?, crgn: UInt, pcElem: CValuesRef<*>?): Int = memScoped { PropVariantToInt64Vector(propvar?.getPointer(this), prgn?.getPointer(this), crgn, pcElem?.getPointer(this)) }

fun PropVariantToUInt64Vector(propvar: CPointer<*>?, prgn: CPointer<*>?, crgn: UInt, pcElem: CPointer<*>?): Int = proc(procs, 93, "PROPSYS.dll", "PropVariantToUInt64Vector").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(propvar), address(prgn), crgn.toInt(), address(pcElem))

fun PropVariantToUInt64Vector(propvar: CValuesRef<*>?, prgn: CValuesRef<*>?, crgn: UInt, pcElem: CValuesRef<*>?): Int = memScoped { PropVariantToUInt64Vector(propvar?.getPointer(this), prgn?.getPointer(this), crgn, pcElem?.getPointer(this)) }

fun PropVariantToDoubleVector(propvar: CPointer<*>?, prgn: CPointer<*>?, crgn: UInt, pcElem: CPointer<*>?): Int = proc(procs, 94, "PROPSYS.dll", "PropVariantToDoubleVector").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(propvar), address(prgn), crgn.toInt(), address(pcElem))

fun PropVariantToDoubleVector(propvar: CValuesRef<*>?, prgn: CValuesRef<*>?, crgn: UInt, pcElem: CValuesRef<*>?): Int = memScoped { PropVariantToDoubleVector(propvar?.getPointer(this), prgn?.getPointer(this), crgn, pcElem?.getPointer(this)) }

fun PropVariantToFileTimeVector(propvar: CPointer<*>?, prgft: CPointer<*>?, crgft: UInt, pcElem: CPointer<*>?): Int = proc(procs, 95, "PROPSYS.dll", "PropVariantToFileTimeVector").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(propvar), address(prgft), crgft.toInt(), address(pcElem))

fun PropVariantToFileTimeVector(propvar: CValuesRef<*>?, prgft: CValuesRef<*>?, crgft: UInt, pcElem: CValuesRef<*>?): Int = memScoped { PropVariantToFileTimeVector(propvar?.getPointer(this), prgft?.getPointer(this), crgft, pcElem?.getPointer(this)) }

fun PropVariantToStringVector(propvar: CPointer<*>?, prgsz: CPointer<*>?, crgsz: UInt, pcElem: CPointer<*>?): Int = proc(procs, 96, "PROPSYS.dll", "PropVariantToStringVector").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(propvar), address(prgsz), crgsz.toInt(), address(pcElem))

fun PropVariantToStringVector(propvar: CValuesRef<*>?, prgsz: CValuesRef<*>?, crgsz: UInt, pcElem: CValuesRef<*>?): Int = memScoped { PropVariantToStringVector(propvar?.getPointer(this), prgsz?.getPointer(this), crgsz, pcElem?.getPointer(this)) }

fun PropVariantToBooleanVectorAlloc(propvar: CPointer<*>?, pprgf: CPointer<*>?, pcElem: CPointer<*>?): Int = proc(procs, 97, "PROPSYS.dll", "PropVariantToBooleanVectorAlloc").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propvar), address(pprgf), address(pcElem))

fun PropVariantToBooleanVectorAlloc(propvar: CValuesRef<*>?, pprgf: CValuesRef<*>?, pcElem: CValuesRef<*>?): Int = memScoped { PropVariantToBooleanVectorAlloc(propvar?.getPointer(this), pprgf?.getPointer(this), pcElem?.getPointer(this)) }

fun PropVariantToInt16VectorAlloc(propvar: CPointer<*>?, pprgn: CPointer<*>?, pcElem: CPointer<*>?): Int = proc(procs, 98, "PROPSYS.dll", "PropVariantToInt16VectorAlloc").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propvar), address(pprgn), address(pcElem))

fun PropVariantToInt16VectorAlloc(propvar: CValuesRef<*>?, pprgn: CValuesRef<*>?, pcElem: CValuesRef<*>?): Int = memScoped { PropVariantToInt16VectorAlloc(propvar?.getPointer(this), pprgn?.getPointer(this), pcElem?.getPointer(this)) }

fun PropVariantToUInt16VectorAlloc(propvar: CPointer<*>?, pprgn: CPointer<*>?, pcElem: CPointer<*>?): Int = proc(procs, 99, "PROPSYS.dll", "PropVariantToUInt16VectorAlloc").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propvar), address(pprgn), address(pcElem))

fun PropVariantToUInt16VectorAlloc(propvar: CValuesRef<*>?, pprgn: CValuesRef<*>?, pcElem: CValuesRef<*>?): Int = memScoped { PropVariantToUInt16VectorAlloc(propvar?.getPointer(this), pprgn?.getPointer(this), pcElem?.getPointer(this)) }

fun PropVariantToInt32VectorAlloc(propvar: CPointer<*>?, pprgn: CPointer<*>?, pcElem: CPointer<*>?): Int = proc(procs, 100, "PROPSYS.dll", "PropVariantToInt32VectorAlloc").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propvar), address(pprgn), address(pcElem))

fun PropVariantToInt32VectorAlloc(propvar: CValuesRef<*>?, pprgn: CValuesRef<*>?, pcElem: CValuesRef<*>?): Int = memScoped { PropVariantToInt32VectorAlloc(propvar?.getPointer(this), pprgn?.getPointer(this), pcElem?.getPointer(this)) }

fun PropVariantToUInt32VectorAlloc(propvar: CPointer<*>?, pprgn: CPointer<*>?, pcElem: CPointer<*>?): Int = proc(procs, 101, "PROPSYS.dll", "PropVariantToUInt32VectorAlloc").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propvar), address(pprgn), address(pcElem))

fun PropVariantToUInt32VectorAlloc(propvar: CValuesRef<*>?, pprgn: CValuesRef<*>?, pcElem: CValuesRef<*>?): Int = memScoped { PropVariantToUInt32VectorAlloc(propvar?.getPointer(this), pprgn?.getPointer(this), pcElem?.getPointer(this)) }

fun PropVariantToInt64VectorAlloc(propvar: CPointer<*>?, pprgn: CPointer<*>?, pcElem: CPointer<*>?): Int = proc(procs, 102, "PROPSYS.dll", "PropVariantToInt64VectorAlloc").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propvar), address(pprgn), address(pcElem))

fun PropVariantToInt64VectorAlloc(propvar: CValuesRef<*>?, pprgn: CValuesRef<*>?, pcElem: CValuesRef<*>?): Int = memScoped { PropVariantToInt64VectorAlloc(propvar?.getPointer(this), pprgn?.getPointer(this), pcElem?.getPointer(this)) }

fun PropVariantToUInt64VectorAlloc(propvar: CPointer<*>?, pprgn: CPointer<*>?, pcElem: CPointer<*>?): Int = proc(procs, 103, "PROPSYS.dll", "PropVariantToUInt64VectorAlloc").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propvar), address(pprgn), address(pcElem))

fun PropVariantToUInt64VectorAlloc(propvar: CValuesRef<*>?, pprgn: CValuesRef<*>?, pcElem: CValuesRef<*>?): Int = memScoped { PropVariantToUInt64VectorAlloc(propvar?.getPointer(this), pprgn?.getPointer(this), pcElem?.getPointer(this)) }

fun PropVariantToDoubleVectorAlloc(propvar: CPointer<*>?, pprgn: CPointer<*>?, pcElem: CPointer<*>?): Int = proc(procs, 104, "PROPSYS.dll", "PropVariantToDoubleVectorAlloc").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propvar), address(pprgn), address(pcElem))

fun PropVariantToDoubleVectorAlloc(propvar: CValuesRef<*>?, pprgn: CValuesRef<*>?, pcElem: CValuesRef<*>?): Int = memScoped { PropVariantToDoubleVectorAlloc(propvar?.getPointer(this), pprgn?.getPointer(this), pcElem?.getPointer(this)) }

fun PropVariantToFileTimeVectorAlloc(propvar: CPointer<*>?, pprgft: CPointer<*>?, pcElem: CPointer<*>?): Int = proc(procs, 105, "PROPSYS.dll", "PropVariantToFileTimeVectorAlloc").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propvar), address(pprgft), address(pcElem))

fun PropVariantToFileTimeVectorAlloc(propvar: CValuesRef<*>?, pprgft: CValuesRef<*>?, pcElem: CValuesRef<*>?): Int = memScoped { PropVariantToFileTimeVectorAlloc(propvar?.getPointer(this), pprgft?.getPointer(this), pcElem?.getPointer(this)) }

fun PropVariantToStringVectorAlloc(propvar: CPointer<*>?, pprgsz: CPointer<*>?, pcElem: CPointer<*>?): Int = proc(procs, 106, "PROPSYS.dll", "PropVariantToStringVectorAlloc").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propvar), address(pprgsz), address(pcElem))

fun PropVariantToStringVectorAlloc(propvar: CValuesRef<*>?, pprgsz: CValuesRef<*>?, pcElem: CValuesRef<*>?): Int = memScoped { PropVariantToStringVectorAlloc(propvar?.getPointer(this), pprgsz?.getPointer(this), pcElem?.getPointer(this)) }

fun PropVariantGetBooleanElem(propvar: CPointer<*>?, iElem: UInt, pfVal: CPointer<*>?): Int = proc(procs, 107, "PROPSYS.dll", "PropVariantGetBooleanElem").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(propvar), iElem.toInt(), address(pfVal))

fun PropVariantGetBooleanElem(propvar: CValuesRef<*>?, iElem: UInt, pfVal: CValuesRef<*>?): Int = memScoped { PropVariantGetBooleanElem(propvar?.getPointer(this), iElem, pfVal?.getPointer(this)) }

fun PropVariantGetInt16Elem(propvar: CPointer<*>?, iElem: UInt, pnVal: CPointer<*>?): Int = proc(procs, 108, "PROPSYS.dll", "PropVariantGetInt16Elem").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(propvar), iElem.toInt(), address(pnVal))

fun PropVariantGetInt16Elem(propvar: CValuesRef<*>?, iElem: UInt, pnVal: CValuesRef<*>?): Int = memScoped { PropVariantGetInt16Elem(propvar?.getPointer(this), iElem, pnVal?.getPointer(this)) }

fun PropVariantGetUInt16Elem(propvar: CPointer<*>?, iElem: UInt, pnVal: CPointer<*>?): Int = proc(procs, 109, "PROPSYS.dll", "PropVariantGetUInt16Elem").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(propvar), iElem.toInt(), address(pnVal))

fun PropVariantGetUInt16Elem(propvar: CValuesRef<*>?, iElem: UInt, pnVal: CValuesRef<*>?): Int = memScoped { PropVariantGetUInt16Elem(propvar?.getPointer(this), iElem, pnVal?.getPointer(this)) }

fun PropVariantGetInt32Elem(propvar: CPointer<*>?, iElem: UInt, pnVal: CPointer<*>?): Int = proc(procs, 110, "PROPSYS.dll", "PropVariantGetInt32Elem").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(propvar), iElem.toInt(), address(pnVal))

fun PropVariantGetInt32Elem(propvar: CValuesRef<*>?, iElem: UInt, pnVal: CValuesRef<*>?): Int = memScoped { PropVariantGetInt32Elem(propvar?.getPointer(this), iElem, pnVal?.getPointer(this)) }

fun PropVariantGetUInt32Elem(propvar: CPointer<*>?, iElem: UInt, pnVal: CPointer<*>?): Int = proc(procs, 111, "PROPSYS.dll", "PropVariantGetUInt32Elem").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(propvar), iElem.toInt(), address(pnVal))

fun PropVariantGetUInt32Elem(propvar: CValuesRef<*>?, iElem: UInt, pnVal: CValuesRef<*>?): Int = memScoped { PropVariantGetUInt32Elem(propvar?.getPointer(this), iElem, pnVal?.getPointer(this)) }

fun PropVariantGetInt64Elem(propvar: CPointer<*>?, iElem: UInt, pnVal: CPointer<*>?): Int = proc(procs, 112, "PROPSYS.dll", "PropVariantGetInt64Elem").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(propvar), iElem.toInt(), address(pnVal))

fun PropVariantGetInt64Elem(propvar: CValuesRef<*>?, iElem: UInt, pnVal: CValuesRef<*>?): Int = memScoped { PropVariantGetInt64Elem(propvar?.getPointer(this), iElem, pnVal?.getPointer(this)) }

fun PropVariantGetUInt64Elem(propvar: CPointer<*>?, iElem: UInt, pnVal: CPointer<*>?): Int = proc(procs, 113, "PROPSYS.dll", "PropVariantGetUInt64Elem").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(propvar), iElem.toInt(), address(pnVal))

fun PropVariantGetUInt64Elem(propvar: CValuesRef<*>?, iElem: UInt, pnVal: CValuesRef<*>?): Int = memScoped { PropVariantGetUInt64Elem(propvar?.getPointer(this), iElem, pnVal?.getPointer(this)) }

fun PropVariantGetDoubleElem(propvar: CPointer<*>?, iElem: UInt, pnVal: CPointer<*>?): Int = proc(procs, 114, "PROPSYS.dll", "PropVariantGetDoubleElem").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(propvar), iElem.toInt(), address(pnVal))

fun PropVariantGetDoubleElem(propvar: CValuesRef<*>?, iElem: UInt, pnVal: CValuesRef<*>?): Int = memScoped { PropVariantGetDoubleElem(propvar?.getPointer(this), iElem, pnVal?.getPointer(this)) }

fun PropVariantGetFileTimeElem(propvar: CPointer<*>?, iElem: UInt, pftVal: CPointer<*>?): Int = proc(procs, 115, "PROPSYS.dll", "PropVariantGetFileTimeElem").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(propvar), iElem.toInt(), address(pftVal))

fun PropVariantGetFileTimeElem(propvar: CValuesRef<*>?, iElem: UInt, pftVal: CValuesRef<*>?): Int = memScoped { PropVariantGetFileTimeElem(propvar?.getPointer(this), iElem, pftVal?.getPointer(this)) }

fun PropVariantGetStringElem(propvar: CPointer<*>?, iElem: UInt, ppszVal: CPointer<*>?): Int = proc(procs, 116, "PROPSYS.dll", "PropVariantGetStringElem").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(propvar), iElem.toInt(), address(ppszVal))

fun PropVariantGetStringElem(propvar: CValuesRef<*>?, iElem: UInt, ppszVal: CValuesRef<*>?): Int = memScoped { PropVariantGetStringElem(propvar?.getPointer(this), iElem, ppszVal?.getPointer(this)) }

fun ClearPropVariantArray(rgPropVar: CPointer<*>?, cVars: UInt): Unit = proc(procs, 117, "PROPSYS.dll", "ClearPropVariantArray").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(rgPropVar), cVars.toInt())

fun ClearPropVariantArray(rgPropVar: CValuesRef<*>?, cVars: UInt): Unit = memScoped { ClearPropVariantArray(rgPropVar?.getPointer(this), cVars) }

fun PropVariantCompareEx(propvar1: CPointer<*>?, propvar2: CPointer<*>?, unit: Int, flags: Int): Int = proc(procs, 118, "PROPSYS.dll", "PropVariantCompareEx").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(propvar1), address(propvar2), unit, flags)

fun PropVariantCompareEx(propvar1: CValuesRef<*>?, propvar2: CValuesRef<*>?, unit: Int, flags: Int): Int = memScoped { PropVariantCompareEx(propvar1?.getPointer(this), propvar2?.getPointer(this), unit, flags) }

fun PropVariantChangeType(ppropvarDest: CPointer<*>?, propvarSrc: CPointer<*>?, flags: Int, vt: UShort): Int = proc(procs, 119, "PROPSYS.dll", "PropVariantChangeType").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(ppropvarDest), address(propvarSrc), flags, vt.toInt())

fun PropVariantChangeType(ppropvarDest: CValuesRef<*>?, propvarSrc: CValuesRef<*>?, flags: Int, vt: UShort): Int = memScoped { PropVariantChangeType(ppropvarDest?.getPointer(this), propvarSrc?.getPointer(this), flags, vt) }

fun PropVariantToVariant(pPropVar: CPointer<*>?, pVar: CPointer<*>?): Int = proc(procs, 120, "PROPSYS.dll", "PropVariantToVariant").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pPropVar), address(pVar))

fun PropVariantToVariant(pPropVar: CValuesRef<*>?, pVar: CValuesRef<*>?): Int = memScoped { PropVariantToVariant(pPropVar?.getPointer(this), pVar?.getPointer(this)) }

fun VariantToPropVariant(pVar: CPointer<*>?, pPropVar: CPointer<*>?): Int = proc(procs, 121, "PROPSYS.dll", "VariantToPropVariant").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pVar), address(pPropVar))

fun VariantToPropVariant(pVar: CValuesRef<*>?, pPropVar: CValuesRef<*>?): Int = memScoped { VariantToPropVariant(pVar?.getPointer(this), pPropVar?.getPointer(this)) }

fun StgSerializePropVariant(ppropvar: CPointer<*>?, ppProp: CPointer<*>?, pcb: CPointer<*>?): Int = proc(procs, 122, "PROPSYS.dll", "StgSerializePropVariant").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ppropvar), address(ppProp), address(pcb))

fun StgSerializePropVariant(ppropvar: CValuesRef<*>?, ppProp: CValuesRef<*>?, pcb: CValuesRef<*>?): Int = memScoped { StgSerializePropVariant(ppropvar?.getPointer(this), ppProp?.getPointer(this), pcb?.getPointer(this)) }

fun StgDeserializePropVariant(pprop: CPointer<*>?, cbMax: UInt, ppropvar: CPointer<*>?): Int = proc(procs, 123, "PROPSYS.dll", "StgDeserializePropVariant").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pprop), cbMax.toInt(), address(ppropvar))

fun StgDeserializePropVariant(pprop: CValuesRef<*>?, cbMax: UInt, ppropvar: CValuesRef<*>?): Int = memScoped { StgDeserializePropVariant(pprop?.getPointer(this), cbMax, ppropvar?.getPointer(this)) }

class BSTRBLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbSize: UInt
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

class CABOOL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cElems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pElems: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CABSTR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cElems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pElems: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CABSTRBLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cElems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pElems: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CAC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cElems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pElems: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CACLIPDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cElems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pElems: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CACLSID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cElems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pElems: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CACY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cElems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pElems: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CADATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cElems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pElems: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CADBL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cElems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pElems: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CAFILETIME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cElems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pElems: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CAFLT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cElems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pElems: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CAH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cElems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pElems: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CAI(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cElems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pElems: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cElems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pElems: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CALPSTR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cElems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pElems: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CALPWSTR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cElems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pElems: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CAPROPVARIANT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cElems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pElems: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CASCODE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cElems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pElems: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CAUB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cElems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pElems: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CAUH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cElems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pElems: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CAUI(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cElems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pElems: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CAUL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cElems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pElems: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CLIPDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulClipFmt: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var pClipData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

private fun abiIDirectWriterLock_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDirectWriterLock_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDirectWriterLock_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDirectWriterLock(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun WaitForWriteAccess(dwTimeout: UInt): Int = checkHresult(abiIDirectWriterLock_3(ptr, dwTimeout))
    fun ReleaseWriteAccess(): Int = checkHresult(abiIDirectWriterLock_4(ptr))
    fun HaveWriteAccess(): Int = checkHresult(abiIDirectWriterLock_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe6d4d92u, 0x6738u, 0x11cfu, 0x960800aa00680db4uL)
    }
}

interface IDirectWriterLockImpl {
    fun WaitForWriteAccess(dwTimeout: UInt): Int
    fun ReleaseWriteAccess(): Int
    fun HaveWriteAccess(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe6d4d92u, 0x6738u, 0x11cfu, 0x960800aa00680db4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe6d4d92u, 0x6738u, 0x11cfu, 0x960800aa00680db4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDirectWriterLockImpl).WaitForWriteAccess(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDirectWriterLockImpl).ReleaseWriteAccess() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDirectWriterLockImpl).HaveWriteAccess() } },
            ))
        }
    }
}

private fun abiIEnumSTATPROPSETSTG_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumSTATPROPSETSTG_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumSTATPROPSETSTG_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumSTATPROPSETSTG_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumSTATPROPSETSTG(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumSTATPROPSETSTG_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumSTATPROPSETSTG_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumSTATPROPSETSTG_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIEnumSTATPROPSETSTG_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13bu, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IEnumSTATPROPSETSTGImpl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13bu, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x13bu, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumSTATPROPSETSTGImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumSTATPROPSETSTGImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumSTATPROPSETSTGImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumSTATPROPSETSTGImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumSTATPROPSTG_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumSTATPROPSTG_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumSTATPROPSTG_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumSTATPROPSTG_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumSTATPROPSTG(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumSTATPROPSTG_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumSTATPROPSTG_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumSTATPROPSTG_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIEnumSTATPROPSTG_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x139u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IEnumSTATPROPSTGImpl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x139u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x139u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumSTATPROPSTGImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumSTATPROPSTGImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumSTATPROPSTGImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumSTATPROPSTGImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumSTATSTG_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumSTATSTG_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumSTATSTG_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumSTATSTG_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumSTATSTG(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumSTATSTG_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumSTATSTG_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumSTATSTG_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIEnumSTATSTG_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdu, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IEnumSTATSTGImpl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdu, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdu, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumSTATSTGImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumSTATSTGImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumSTATSTGImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumSTATSTGImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIFillLockBytes_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIFillLockBytes_4(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), a2.toInt(), address(a3))

private fun abiIFillLockBytes_5(self: COpaquePointer?, a0: ULong): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIFillLockBytes_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IFillLockBytes(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun FillAppend(pv: CPointer<*>?, cb: UInt, pcbWritten: CPointer<*>?): Int = checkHresult(abiIFillLockBytes_3(ptr, pv, cb, pcbWritten))
    fun FillAppend(pv: CValuesRef<*>?, cb: UInt, pcbWritten: CValuesRef<*>?): Int = memScoped { FillAppend(pv?.getPointer(this), cb, pcbWritten?.getPointer(this)) }
    fun FillAt(ulOffset: ULong, pv: CPointer<*>?, cb: UInt, pcbWritten: CPointer<*>?): Int = checkHresult(abiIFillLockBytes_4(ptr, ulOffset, pv, cb, pcbWritten))
    fun FillAt(ulOffset: ULong, pv: CValuesRef<*>?, cb: UInt, pcbWritten: CValuesRef<*>?): Int = memScoped { FillAt(ulOffset, pv?.getPointer(this), cb, pcbWritten?.getPointer(this)) }
    fun SetFillSize(ulSize: ULong): Int = checkHresult(abiIFillLockBytes_5(ptr, ulSize))
    fun Terminate(bCanceled: Int): Int = checkHresult(abiIFillLockBytes_6(ptr, bCanceled))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x99caf010u, 0x415eu, 0x11cfu, 0x881400aa00b569f5uL)
    }
}

interface IFillLockBytesImpl {
    fun FillAppend(pv: COpaquePointer?, cb: UInt, pcbWritten: COpaquePointer?): Int
    fun FillAt(ulOffset: ULong, pv: COpaquePointer?, cb: UInt, pcbWritten: COpaquePointer?): Int
    fun SetFillSize(ulSize: ULong): Int
    fun Terminate(bCanceled: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x99caf010u, 0x415eu, 0x11cfu, 0x881400aa00b569f5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x99caf010u, 0x415eu, 0x11cfu, 0x881400aa00b569f5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFillLockBytesImpl).FillAppend(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IFillLockBytesImpl).FillAt(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IFillLockBytesImpl).SetFillSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFillLockBytesImpl).Terminate(a0) } },
            ))
        }
    }
}

private fun abiILayoutStorage_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiILayoutStorage_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiILayoutStorage_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiILayoutStorage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILayoutStorage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ILayoutStorage(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun LayoutScript(pStorageLayout: CPointer<*>?, nEntries: UInt, glfInterleavedFlag: UInt): Int = checkHresult(abiILayoutStorage_3(ptr, pStorageLayout, nEntries, glfInterleavedFlag))
    fun LayoutScript(pStorageLayout: CValuesRef<*>?, nEntries: UInt, glfInterleavedFlag: UInt): Int = memScoped { LayoutScript(pStorageLayout?.getPointer(this), nEntries, glfInterleavedFlag) }
    fun BeginMonitor(): Int = checkHresult(abiILayoutStorage_4(ptr))
    fun EndMonitor(): Int = checkHresult(abiILayoutStorage_5(ptr))
    fun ReLayoutDocfile(pwcsNewDfName: CPointer<*>?): Int = checkHresult(abiILayoutStorage_6(ptr, pwcsNewDfName))
    fun ReLayoutDocfile(pwcsNewDfName: CValuesRef<*>?): Int = memScoped { ReLayoutDocfile(pwcsNewDfName?.getPointer(this)) }
    fun ReLayoutDocfileOnILockBytes(pILockBytes: CPointer<*>?): Int = checkHresult(abiILayoutStorage_7(ptr, pILockBytes))
    fun ReLayoutDocfileOnILockBytes(pILockBytes: CValuesRef<*>?): Int = memScoped { ReLayoutDocfileOnILockBytes(pILockBytes?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe6d4d90u, 0x6738u, 0x11cfu, 0x960800aa00680db4uL)
    }
}

interface ILayoutStorageImpl {
    fun LayoutScript(pStorageLayout: COpaquePointer?, nEntries: UInt, glfInterleavedFlag: UInt): Int
    fun BeginMonitor(): Int
    fun EndMonitor(): Int
    fun ReLayoutDocfile(pwcsNewDfName: COpaquePointer?): Int
    fun ReLayoutDocfileOnILockBytes(pILockBytes: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe6d4d90u, 0x6738u, 0x11cfu, 0x960800aa00680db4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe6d4d90u, 0x6738u, 0x11cfu, 0x960800aa00680db4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ILayoutStorageImpl).LayoutScript(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ILayoutStorageImpl).BeginMonitor() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ILayoutStorageImpl).EndMonitor() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILayoutStorageImpl).ReLayoutDocfile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILayoutStorageImpl).ReLayoutDocfileOnILockBytes(a0) } },
            ))
        }
    }
}

private fun abiILockBytes_3(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), a2.toInt(), address(a3))

private fun abiILockBytes_4(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), a2.toInt(), address(a3))

private fun abiILockBytes_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiILockBytes_6(self: COpaquePointer?, a0: ULong): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiILockBytes_7(self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), a2.toInt())

private fun abiILockBytes_8(self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), a2.toInt())

private fun abiILockBytes_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class ILockBytes(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ReadAt(ulOffset: ULong, pv: CPointer<*>?, cb: UInt, pcbRead: CPointer<*>?): Int = checkHresult(abiILockBytes_3(ptr, ulOffset, pv, cb, pcbRead))
    fun ReadAt(ulOffset: ULong, pv: CValuesRef<*>?, cb: UInt, pcbRead: CValuesRef<*>?): Int = memScoped { ReadAt(ulOffset, pv?.getPointer(this), cb, pcbRead?.getPointer(this)) }
    fun WriteAt(ulOffset: ULong, pv: CPointer<*>?, cb: UInt, pcbWritten: CPointer<*>?): Int = checkHresult(abiILockBytes_4(ptr, ulOffset, pv, cb, pcbWritten))
    fun WriteAt(ulOffset: ULong, pv: CValuesRef<*>?, cb: UInt, pcbWritten: CValuesRef<*>?): Int = memScoped { WriteAt(ulOffset, pv?.getPointer(this), cb, pcbWritten?.getPointer(this)) }
    fun Flush(): Int = checkHresult(abiILockBytes_5(ptr))
    fun SetSize(cb: ULong): Int = checkHresult(abiILockBytes_6(ptr, cb))
    fun LockRegion(libOffset: ULong, cb: ULong, dwLockType: UInt): Int = checkHresult(abiILockBytes_7(ptr, libOffset, cb, dwLockType))
    fun UnlockRegion(libOffset: ULong, cb: ULong, dwLockType: UInt): Int = checkHresult(abiILockBytes_8(ptr, libOffset, cb, dwLockType))
    fun Stat(pstatstg: CPointer<*>?, grfStatFlag: UInt): Int = checkHresult(abiILockBytes_9(ptr, pstatstg, grfStatFlag))
    fun Stat(pstatstg: CValuesRef<*>?, grfStatFlag: UInt): Int = memScoped { Stat(pstatstg?.getPointer(this), grfStatFlag) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xau, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface ILockBytesImpl {
    fun ReadAt(ulOffset: ULong, pv: COpaquePointer?, cb: UInt, pcbRead: COpaquePointer?): Int
    fun WriteAt(ulOffset: ULong, pv: COpaquePointer?, cb: UInt, pcbWritten: COpaquePointer?): Int
    fun Flush(): Int
    fun SetSize(cb: ULong): Int
    fun LockRegion(libOffset: ULong, cb: ULong, dwLockType: UInt): Int
    fun UnlockRegion(libOffset: ULong, cb: ULong, dwLockType: UInt): Int
    fun Stat(pstatstg: COpaquePointer?, grfStatFlag: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xau, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xau, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ILockBytesImpl).ReadAt(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ILockBytesImpl).WriteAt(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ILockBytesImpl).Flush() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ILockBytesImpl).SetSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt -> implemented(self) { (it as ILockBytesImpl).LockRegion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt -> implemented(self) { (it as ILockBytesImpl).UnlockRegion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ILockBytesImpl).Stat(a0, a1) } },
            ))
        }
    }
}

private fun abiIMemoryAllocator_0(self: COpaquePointer?, a0: UInt): COpaquePointer? = method(self, 0).toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(self), a0.toInt()).toCPointer<COpaque>()

private fun abiIMemoryAllocator_1(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 1).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class IMemoryAllocator(ptr: COpaquePointer) : ComObject(ptr) {
    fun Allocate(cbSize: UInt): COpaquePointer? = abiIMemoryAllocator_0(ptr, cbSize)
    fun Free(pv: CPointer<*>?): Unit = abiIMemoryAllocator_1(ptr, pv)
    fun Free(pv: CValuesRef<*>?): Unit = memScoped { Free(pv?.getPointer(this)) }
}

private fun abiIPersistStorage_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPersistStorage_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPersistStorage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPersistStorage_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIPersistStorage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPersistStorage_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPersistStorage(ptr: COpaquePointer) : windows.win32.system.com.IPersist(ptr) {
    fun IsDirty(): Int = checkHresult(abiIPersistStorage_4(ptr))
    fun InitNew(pStg: CPointer<*>?): Int = checkHresult(abiIPersistStorage_5(ptr, pStg))
    fun InitNew(pStg: CValuesRef<*>?): Int = memScoped { InitNew(pStg?.getPointer(this)) }
    fun Load(pStg: CPointer<*>?): Int = checkHresult(abiIPersistStorage_6(ptr, pStg))
    fun Load(pStg: CValuesRef<*>?): Int = memScoped { Load(pStg?.getPointer(this)) }
    fun Save(pStgSave: CPointer<*>?, fSameAsLoad: Int): Int = checkHresult(abiIPersistStorage_7(ptr, pStgSave, fSameAsLoad))
    fun Save(pStgSave: CValuesRef<*>?, fSameAsLoad: Int): Int = memScoped { Save(pStgSave?.getPointer(this), fSameAsLoad) }
    fun SaveCompleted(pStgNew: CPointer<*>?): Int = checkHresult(abiIPersistStorage_8(ptr, pStgNew))
    fun SaveCompleted(pStgNew: CValuesRef<*>?): Int = memScoped { SaveCompleted(pStgNew?.getPointer(this)) }
    fun HandsOffStorage(): Int = checkHresult(abiIPersistStorage_9(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10au, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IPersistStorageImpl : windows.win32.system.com.IPersistImpl {
    fun IsDirty(): Int
    fun InitNew(pStg: COpaquePointer?): Int
    fun Load(pStg: COpaquePointer?): Int
    fun Save(pStgSave: COpaquePointer?, fSameAsLoad: Int): Int
    fun SaveCompleted(pStgNew: COpaquePointer?): Int
    fun HandsOffStorage(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10au, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x10au, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0x10cu, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPersistStorageImpl).GetClassID(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPersistStorageImpl).IsDirty() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPersistStorageImpl).InitNew(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPersistStorageImpl).Load(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IPersistStorageImpl).Save(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPersistStorageImpl).SaveCompleted(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPersistStorageImpl).HandsOffStorage() } },
            ))
        }
    }
}

private fun abiIPropertyBag_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPropertyBag_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IPropertyBag(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Read(pszPropName: CPointer<*>?, pVar: CPointer<*>?, pErrorLog: CPointer<*>?): Int = checkHresult(abiIPropertyBag_3(ptr, pszPropName, pVar, pErrorLog))
    fun Read(pszPropName: CValuesRef<*>?, pVar: CValuesRef<*>?, pErrorLog: CValuesRef<*>?): Int = memScoped { Read(pszPropName?.getPointer(this), pVar?.getPointer(this), pErrorLog?.getPointer(this)) }
    fun Write(pszPropName: CPointer<*>?, pVar: CPointer<*>?): Int = checkHresult(abiIPropertyBag_4(ptr, pszPropName, pVar))
    fun Write(pszPropName: CValuesRef<*>?, pVar: CValuesRef<*>?): Int = memScoped { Write(pszPropName?.getPointer(this), pVar?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55272a00u, 0x42cbu, 0x11ceu, 0x813500aa004bb851uL)
    }
}

interface IPropertyBagImpl {
    fun Read(pszPropName: COpaquePointer?, pVar: COpaquePointer?, pErrorLog: COpaquePointer?): Int
    fun Write(pszPropName: COpaquePointer?, pVar: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55272a00u, 0x42cbu, 0x11ceu, 0x813500aa004bb851uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x55272a00u, 0x42cbu, 0x11ceu, 0x813500aa004bb851uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPropertyBagImpl).Read(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPropertyBagImpl).Write(a0, a1) } },
            ))
        }
    }
}

private fun abiIPropertyBag2_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4))

private fun abiIPropertyBag2_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIPropertyBag2_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyBag2_6(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiIPropertyBag2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

open class IPropertyBag2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Read(cProperties: UInt, pPropBag: CPointer<*>?, pErrLog: CPointer<*>?, pvarValue: CPointer<*>?, phrError: CPointer<*>?): Int = checkHresult(abiIPropertyBag2_3(ptr, cProperties, pPropBag, pErrLog, pvarValue, phrError))
    fun Read(cProperties: UInt, pPropBag: CValuesRef<*>?, pErrLog: CValuesRef<*>?, pvarValue: CValuesRef<*>?, phrError: CValuesRef<*>?): Int = memScoped { Read(cProperties, pPropBag?.getPointer(this), pErrLog?.getPointer(this), pvarValue?.getPointer(this), phrError?.getPointer(this)) }
    fun Write(cProperties: UInt, pPropBag: CPointer<*>?, pvarValue: CPointer<*>?): Int = checkHresult(abiIPropertyBag2_4(ptr, cProperties, pPropBag, pvarValue))
    fun Write(cProperties: UInt, pPropBag: CValuesRef<*>?, pvarValue: CValuesRef<*>?): Int = memScoped { Write(cProperties, pPropBag?.getPointer(this), pvarValue?.getPointer(this)) }
    fun CountProperties(pcProperties: CPointer<*>?): Int = checkHresult(abiIPropertyBag2_5(ptr, pcProperties))
    fun CountProperties(pcProperties: CValuesRef<*>?): Int = memScoped { CountProperties(pcProperties?.getPointer(this)) }
    fun GetPropertyInfo(iProperty: UInt, cProperties: UInt, pPropBag: CPointer<*>?, pcProperties: CPointer<*>?): Int = checkHresult(abiIPropertyBag2_6(ptr, iProperty, cProperties, pPropBag, pcProperties))
    fun GetPropertyInfo(iProperty: UInt, cProperties: UInt, pPropBag: CValuesRef<*>?, pcProperties: CValuesRef<*>?): Int = memScoped { GetPropertyInfo(iProperty, cProperties, pPropBag?.getPointer(this), pcProperties?.getPointer(this)) }
    fun LoadObject(pstrName: CPointer<*>?, dwHint: UInt, pUnkObject: CPointer<*>?, pErrLog: CPointer<*>?): Int = checkHresult(abiIPropertyBag2_7(ptr, pstrName, dwHint, pUnkObject, pErrLog))
    fun LoadObject(pstrName: CValuesRef<*>?, dwHint: UInt, pUnkObject: CValuesRef<*>?, pErrLog: CValuesRef<*>?): Int = memScoped { LoadObject(pstrName?.getPointer(this), dwHint, pUnkObject?.getPointer(this), pErrLog?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x22f55882u, 0x280bu, 0x11d0u, 0xa8a900a0c90c2004uL)
    }
}

interface IPropertyBag2Impl {
    fun Read(cProperties: UInt, pPropBag: COpaquePointer?, pErrLog: COpaquePointer?, pvarValue: COpaquePointer?, phrError: COpaquePointer?): Int
    fun Write(cProperties: UInt, pPropBag: COpaquePointer?, pvarValue: COpaquePointer?): Int
    fun CountProperties(pcProperties: COpaquePointer?): Int
    fun GetPropertyInfo(iProperty: UInt, cProperties: UInt, pPropBag: COpaquePointer?, pcProperties: COpaquePointer?): Int
    fun LoadObject(pstrName: COpaquePointer?, dwHint: UInt, pUnkObject: COpaquePointer?, pErrLog: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x22f55882u, 0x280bu, 0x11d0u, 0xa8a900a0c90c2004uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x22f55882u, 0x280bu, 0x11d0u, 0xa8a900a0c90c2004uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IPropertyBag2Impl).Read(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPropertyBag2Impl).Write(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyBag2Impl).CountProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPropertyBag2Impl).GetPropertyInfo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPropertyBag2Impl).LoadObject(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIPropertySetStorage_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), address(a4))

private fun abiIPropertySetStorage_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIPropertySetStorage_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertySetStorage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPropertySetStorage(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Create(rfmtid: CPointer<*>?, pclsid: CPointer<*>?, grfFlags: UInt, grfMode: UInt, ppprstg: CPointer<*>?): Int = checkHresult(abiIPropertySetStorage_3(ptr, rfmtid, pclsid, grfFlags, grfMode, ppprstg))
    fun Create(rfmtid: CValuesRef<*>?, pclsid: CValuesRef<*>?, grfFlags: UInt, grfMode: UInt, ppprstg: CValuesRef<*>?): Int = memScoped { Create(rfmtid?.getPointer(this), pclsid?.getPointer(this), grfFlags, grfMode, ppprstg?.getPointer(this)) }
    fun Open(rfmtid: CPointer<*>?, grfMode: UInt, ppprstg: CPointer<*>?): Int = checkHresult(abiIPropertySetStorage_4(ptr, rfmtid, grfMode, ppprstg))
    fun Open(rfmtid: CValuesRef<*>?, grfMode: UInt, ppprstg: CValuesRef<*>?): Int = memScoped { Open(rfmtid?.getPointer(this), grfMode, ppprstg?.getPointer(this)) }
    fun Delete(rfmtid: CPointer<*>?): Int = checkHresult(abiIPropertySetStorage_5(ptr, rfmtid))
    fun Delete(rfmtid: CValuesRef<*>?): Int = memScoped { Delete(rfmtid?.getPointer(this)) }
    fun Enum(ppenum: CPointer<*>?): Int = checkHresult(abiIPropertySetStorage_6(ptr, ppenum))
    fun Enum(ppenum: CValuesRef<*>?): Int = memScoped { Enum(ppenum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13au, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IPropertySetStorageImpl {
    fun Create(rfmtid: COpaquePointer?, pclsid: COpaquePointer?, grfFlags: UInt, grfMode: UInt, ppprstg: COpaquePointer?): Int
    fun Open(rfmtid: COpaquePointer?, grfMode: UInt, ppprstg: COpaquePointer?): Int
    fun Delete(rfmtid: COpaquePointer?): Int
    fun Enum(ppenum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13au, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x13au, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPropertySetStorageImpl).Create(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPropertySetStorageImpl).Open(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertySetStorageImpl).Delete(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertySetStorageImpl).Enum(a0) } },
            ))
        }
    }
}

private fun abiIPropertyStorage_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIPropertyStorage_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt())

private fun abiIPropertyStorage_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPropertyStorage_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIPropertyStorage_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIPropertyStorage_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPropertyStorage_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPropertyStorage_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPropertyStorage_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyStorage_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPropertyStorage_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyStorage_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPropertyStorage(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ReadMultiple(cpspec: UInt, rgpspec: CPointer<*>?, rgpropvar: CPointer<*>?): Int = checkHresult(abiIPropertyStorage_3(ptr, cpspec, rgpspec, rgpropvar))
    fun ReadMultiple(cpspec: UInt, rgpspec: CValuesRef<*>?, rgpropvar: CValuesRef<*>?): Int = memScoped { ReadMultiple(cpspec, rgpspec?.getPointer(this), rgpropvar?.getPointer(this)) }
    fun WriteMultiple(cpspec: UInt, rgpspec: CPointer<*>?, rgpropvar: CPointer<*>?, propidNameFirst: UInt): Int = checkHresult(abiIPropertyStorage_4(ptr, cpspec, rgpspec, rgpropvar, propidNameFirst))
    fun WriteMultiple(cpspec: UInt, rgpspec: CValuesRef<*>?, rgpropvar: CValuesRef<*>?, propidNameFirst: UInt): Int = memScoped { WriteMultiple(cpspec, rgpspec?.getPointer(this), rgpropvar?.getPointer(this), propidNameFirst) }
    fun DeleteMultiple(cpspec: UInt, rgpspec: CPointer<*>?): Int = checkHresult(abiIPropertyStorage_5(ptr, cpspec, rgpspec))
    fun DeleteMultiple(cpspec: UInt, rgpspec: CValuesRef<*>?): Int = memScoped { DeleteMultiple(cpspec, rgpspec?.getPointer(this)) }
    fun ReadPropertyNames(cpropid: UInt, rgpropid: CPointer<*>?, rglpwstrName: CPointer<*>?): Int = checkHresult(abiIPropertyStorage_6(ptr, cpropid, rgpropid, rglpwstrName))
    fun ReadPropertyNames(cpropid: UInt, rgpropid: CValuesRef<*>?, rglpwstrName: CValuesRef<*>?): Int = memScoped { ReadPropertyNames(cpropid, rgpropid?.getPointer(this), rglpwstrName?.getPointer(this)) }
    fun WritePropertyNames(cpropid: UInt, rgpropid: CPointer<*>?, rglpwstrName: CPointer<*>?): Int = checkHresult(abiIPropertyStorage_7(ptr, cpropid, rgpropid, rglpwstrName))
    fun WritePropertyNames(cpropid: UInt, rgpropid: CValuesRef<*>?, rglpwstrName: CValuesRef<*>?): Int = memScoped { WritePropertyNames(cpropid, rgpropid?.getPointer(this), rglpwstrName?.getPointer(this)) }
    fun DeletePropertyNames(cpropid: UInt, rgpropid: CPointer<*>?): Int = checkHresult(abiIPropertyStorage_8(ptr, cpropid, rgpropid))
    fun DeletePropertyNames(cpropid: UInt, rgpropid: CValuesRef<*>?): Int = memScoped { DeletePropertyNames(cpropid, rgpropid?.getPointer(this)) }
    fun Commit(grfCommitFlags: UInt): Int = checkHresult(abiIPropertyStorage_9(ptr, grfCommitFlags))
    fun Revert(): Int = checkHresult(abiIPropertyStorage_10(ptr))
    fun Enum(ppenum: CPointer<*>?): Int = checkHresult(abiIPropertyStorage_11(ptr, ppenum))
    fun Enum(ppenum: CValuesRef<*>?): Int = memScoped { Enum(ppenum?.getPointer(this)) }
    fun SetTimes(pctime: CPointer<*>?, patime: CPointer<*>?, pmtime: CPointer<*>?): Int = checkHresult(abiIPropertyStorage_12(ptr, pctime, patime, pmtime))
    fun SetTimes(pctime: CValuesRef<*>?, patime: CValuesRef<*>?, pmtime: CValuesRef<*>?): Int = memScoped { SetTimes(pctime?.getPointer(this), patime?.getPointer(this), pmtime?.getPointer(this)) }
    fun SetClass(clsid: CPointer<*>?): Int = checkHresult(abiIPropertyStorage_13(ptr, clsid))
    fun SetClass(clsid: CValuesRef<*>?): Int = memScoped { SetClass(clsid?.getPointer(this)) }
    fun Stat(pstatpsstg: CPointer<*>?): Int = checkHresult(abiIPropertyStorage_14(ptr, pstatpsstg))
    fun Stat(pstatpsstg: CValuesRef<*>?): Int = memScoped { Stat(pstatpsstg?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x138u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IPropertyStorageImpl {
    fun ReadMultiple(cpspec: UInt, rgpspec: COpaquePointer?, rgpropvar: COpaquePointer?): Int
    fun WriteMultiple(cpspec: UInt, rgpspec: COpaquePointer?, rgpropvar: COpaquePointer?, propidNameFirst: UInt): Int
    fun DeleteMultiple(cpspec: UInt, rgpspec: COpaquePointer?): Int
    fun ReadPropertyNames(cpropid: UInt, rgpropid: COpaquePointer?, rglpwstrName: COpaquePointer?): Int
    fun WritePropertyNames(cpropid: UInt, rgpropid: COpaquePointer?, rglpwstrName: COpaquePointer?): Int
    fun DeletePropertyNames(cpropid: UInt, rgpropid: COpaquePointer?): Int
    fun Commit(grfCommitFlags: UInt): Int
    fun Revert(): Int
    fun Enum(ppenum: COpaquePointer?): Int
    fun SetTimes(pctime: COpaquePointer?, patime: COpaquePointer?, pmtime: COpaquePointer?): Int
    fun SetClass(clsid: COpaquePointer?): Int
    fun Stat(pstatpsstg: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x138u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x138u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPropertyStorageImpl).ReadMultiple(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IPropertyStorageImpl).WriteMultiple(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPropertyStorageImpl).DeleteMultiple(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPropertyStorageImpl).ReadPropertyNames(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPropertyStorageImpl).WritePropertyNames(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPropertyStorageImpl).DeletePropertyNames(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IPropertyStorageImpl).Commit(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPropertyStorageImpl).Revert() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyStorageImpl).Enum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPropertyStorageImpl).SetTimes(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyStorageImpl).SetClass(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyStorageImpl).Stat(a0) } },
            ))
        }
    }
}

private fun abiIRootStorage_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRootStorage(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SwitchToFile(pszFile: CPointer<*>?): Int = checkHresult(abiIRootStorage_3(ptr, pszFile))
    fun SwitchToFile(pszFile: CValuesRef<*>?): Int = memScoped { SwitchToFile(pszFile?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x12u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IRootStorageImpl {
    fun SwitchToFile(pszFile: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x12u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x12u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRootStorageImpl).SwitchToFile(a0) } },
            ))
        }
    }
}

private fun abiIStorage_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: UInt, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toInt(), address(a4))

private fun abiIStorage_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), address(a4))

private fun abiIStorage_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: UInt, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toInt(), address(a4))

private fun abiIStorage_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), a4.toInt(), address(a5))

private fun abiIStorage_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIStorage_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt())

private fun abiIStorage_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStorage_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIStorage_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3))

private fun abiIStorage_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorage_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorage_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIStorage_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorage_16(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIStorage_17(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class IStorage(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateStream(pwcsName: CPointer<*>?, grfMode: UInt, reserved1: UInt, reserved2: UInt, ppstm: CPointer<*>?): Int = checkHresult(abiIStorage_3(ptr, pwcsName, grfMode, reserved1, reserved2, ppstm))
    fun CreateStream(pwcsName: CValuesRef<*>?, grfMode: UInt, reserved1: UInt, reserved2: UInt, ppstm: CValuesRef<*>?): Int = memScoped { CreateStream(pwcsName?.getPointer(this), grfMode, reserved1, reserved2, ppstm?.getPointer(this)) }
    fun OpenStream(pwcsName: CPointer<*>?, reserved1: CPointer<*>?, grfMode: UInt, reserved2: UInt, ppstm: CPointer<*>?): Int = checkHresult(abiIStorage_4(ptr, pwcsName, reserved1, grfMode, reserved2, ppstm))
    fun OpenStream(pwcsName: CValuesRef<*>?, reserved1: CValuesRef<*>?, grfMode: UInt, reserved2: UInt, ppstm: CValuesRef<*>?): Int = memScoped { OpenStream(pwcsName?.getPointer(this), reserved1?.getPointer(this), grfMode, reserved2, ppstm?.getPointer(this)) }
    fun CreateStorage(pwcsName: CPointer<*>?, grfMode: UInt, reserved1: UInt, reserved2: UInt, ppstg: CPointer<*>?): Int = checkHresult(abiIStorage_5(ptr, pwcsName, grfMode, reserved1, reserved2, ppstg))
    fun CreateStorage(pwcsName: CValuesRef<*>?, grfMode: UInt, reserved1: UInt, reserved2: UInt, ppstg: CValuesRef<*>?): Int = memScoped { CreateStorage(pwcsName?.getPointer(this), grfMode, reserved1, reserved2, ppstg?.getPointer(this)) }
    fun OpenStorage(pwcsName: CPointer<*>?, pstgPriority: CPointer<*>?, grfMode: UInt, snbExclude: CPointer<*>?, reserved: UInt, ppstg: CPointer<*>?): Int = checkHresult(abiIStorage_6(ptr, pwcsName, pstgPriority, grfMode, snbExclude, reserved, ppstg))
    fun OpenStorage(pwcsName: CValuesRef<*>?, pstgPriority: CValuesRef<*>?, grfMode: UInt, snbExclude: CValuesRef<*>?, reserved: UInt, ppstg: CValuesRef<*>?): Int = memScoped { OpenStorage(pwcsName?.getPointer(this), pstgPriority?.getPointer(this), grfMode, snbExclude?.getPointer(this), reserved, ppstg?.getPointer(this)) }
    fun CopyTo(ciidExclude: UInt, rgiidExclude: CPointer<*>?, snbExclude: CPointer<*>?, pstgDest: CPointer<*>?): Int = checkHresult(abiIStorage_7(ptr, ciidExclude, rgiidExclude, snbExclude, pstgDest))
    fun CopyTo(ciidExclude: UInt, rgiidExclude: CValuesRef<*>?, snbExclude: CValuesRef<*>?, pstgDest: CValuesRef<*>?): Int = memScoped { CopyTo(ciidExclude, rgiidExclude?.getPointer(this), snbExclude?.getPointer(this), pstgDest?.getPointer(this)) }
    fun MoveElementTo(pwcsName: CPointer<*>?, pstgDest: CPointer<*>?, pwcsNewName: CPointer<*>?, grfFlags: UInt): Int = checkHresult(abiIStorage_8(ptr, pwcsName, pstgDest, pwcsNewName, grfFlags))
    fun MoveElementTo(pwcsName: CValuesRef<*>?, pstgDest: CValuesRef<*>?, pwcsNewName: CValuesRef<*>?, grfFlags: UInt): Int = memScoped { MoveElementTo(pwcsName?.getPointer(this), pstgDest?.getPointer(this), pwcsNewName?.getPointer(this), grfFlags) }
    fun Commit(grfCommitFlags: UInt): Int = checkHresult(abiIStorage_9(ptr, grfCommitFlags))
    fun Revert(): Int = checkHresult(abiIStorage_10(ptr))
    fun EnumElements(reserved1: UInt, reserved2: CPointer<*>?, reserved3: UInt, ppenum: CPointer<*>?): Int = checkHresult(abiIStorage_11(ptr, reserved1, reserved2, reserved3, ppenum))
    fun EnumElements(reserved1: UInt, reserved2: CValuesRef<*>?, reserved3: UInt, ppenum: CValuesRef<*>?): Int = memScoped { EnumElements(reserved1, reserved2?.getPointer(this), reserved3, ppenum?.getPointer(this)) }
    fun DestroyElement(pwcsName: CPointer<*>?): Int = checkHresult(abiIStorage_12(ptr, pwcsName))
    fun DestroyElement(pwcsName: CValuesRef<*>?): Int = memScoped { DestroyElement(pwcsName?.getPointer(this)) }
    fun RenameElement(pwcsOldName: CPointer<*>?, pwcsNewName: CPointer<*>?): Int = checkHresult(abiIStorage_13(ptr, pwcsOldName, pwcsNewName))
    fun RenameElement(pwcsOldName: CValuesRef<*>?, pwcsNewName: CValuesRef<*>?): Int = memScoped { RenameElement(pwcsOldName?.getPointer(this), pwcsNewName?.getPointer(this)) }
    fun SetElementTimes(pwcsName: CPointer<*>?, pctime: CPointer<*>?, patime: CPointer<*>?, pmtime: CPointer<*>?): Int = checkHresult(abiIStorage_14(ptr, pwcsName, pctime, patime, pmtime))
    fun SetElementTimes(pwcsName: CValuesRef<*>?, pctime: CValuesRef<*>?, patime: CValuesRef<*>?, pmtime: CValuesRef<*>?): Int = memScoped { SetElementTimes(pwcsName?.getPointer(this), pctime?.getPointer(this), patime?.getPointer(this), pmtime?.getPointer(this)) }
    fun SetClass(clsid: CPointer<*>?): Int = checkHresult(abiIStorage_15(ptr, clsid))
    fun SetClass(clsid: CValuesRef<*>?): Int = memScoped { SetClass(clsid?.getPointer(this)) }
    fun SetStateBits(grfStateBits: UInt, grfMask: UInt): Int = checkHresult(abiIStorage_16(ptr, grfStateBits, grfMask))
    fun Stat(pstatstg: CPointer<*>?, grfStatFlag: UInt): Int = checkHresult(abiIStorage_17(ptr, pstatstg, grfStatFlag))
    fun Stat(pstatstg: CValuesRef<*>?, grfStatFlag: UInt): Int = memScoped { Stat(pstatstg?.getPointer(this), grfStatFlag) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbu, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IStorageImpl {
    fun CreateStream(pwcsName: COpaquePointer?, grfMode: UInt, reserved1: UInt, reserved2: UInt, ppstm: COpaquePointer?): Int
    fun OpenStream(pwcsName: COpaquePointer?, reserved1: COpaquePointer?, grfMode: UInt, reserved2: UInt, ppstm: COpaquePointer?): Int
    fun CreateStorage(pwcsName: COpaquePointer?, grfMode: UInt, reserved1: UInt, reserved2: UInt, ppstg: COpaquePointer?): Int
    fun OpenStorage(pwcsName: COpaquePointer?, pstgPriority: COpaquePointer?, grfMode: UInt, snbExclude: COpaquePointer?, reserved: UInt, ppstg: COpaquePointer?): Int
    fun CopyTo(ciidExclude: UInt, rgiidExclude: COpaquePointer?, snbExclude: COpaquePointer?, pstgDest: COpaquePointer?): Int
    fun MoveElementTo(pwcsName: COpaquePointer?, pstgDest: COpaquePointer?, pwcsNewName: COpaquePointer?, grfFlags: UInt): Int
    fun Commit(grfCommitFlags: UInt): Int
    fun Revert(): Int
    fun EnumElements(reserved1: UInt, reserved2: COpaquePointer?, reserved3: UInt, ppenum: COpaquePointer?): Int
    fun DestroyElement(pwcsName: COpaquePointer?): Int
    fun RenameElement(pwcsOldName: COpaquePointer?, pwcsNewName: COpaquePointer?): Int
    fun SetElementTimes(pwcsName: COpaquePointer?, pctime: COpaquePointer?, patime: COpaquePointer?, pmtime: COpaquePointer?): Int
    fun SetClass(clsid: COpaquePointer?): Int
    fun SetStateBits(grfStateBits: UInt, grfMask: UInt): Int
    fun Stat(pstatstg: COpaquePointer?, grfStatFlag: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbu, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbu, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IStorageImpl).CreateStream(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IStorageImpl).OpenStream(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IStorageImpl).CreateStorage(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IStorageImpl).OpenStorage(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IStorageImpl).CopyTo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IStorageImpl).MoveElementTo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IStorageImpl).Commit(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IStorageImpl).Revert() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IStorageImpl).EnumElements(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStorageImpl).DestroyElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IStorageImpl).RenameElement(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IStorageImpl).SetElementTimes(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStorageImpl).SetClass(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IStorageImpl).SetStateBits(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IStorageImpl).Stat(a0, a1) } },
            ))
        }
    }
}

class OLESTREAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var lpstbl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class OLESTREAMVTBL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Get: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var Put: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
}

typealias PIDMSI_STATUS_VALUE = Int

const val PIDMSI_STATUS_NORMAL: Int = 0

const val PIDMSI_STATUS_NEW: Int = 1

const val PIDMSI_STATUS_PRELIM: Int = 2

const val PIDMSI_STATUS_DRAFT: Int = 3

const val PIDMSI_STATUS_INPROGRESS: Int = 4

const val PIDMSI_STATUS_EDIT: Int = 5

const val PIDMSI_STATUS_REVIEW: Int = 6

const val PIDMSI_STATUS_PROOF: Int = 7

const val PIDMSI_STATUS_FINAL: Int = 8

const val PIDMSI_STATUS_OTHER: Int = 32767

class PROPBAG2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var vt: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var cfType: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var dwHint: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pstrName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val clsid: GUID get() = memberAt(24L)
}

class PROPSPEC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var propid: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var lpwstr: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var ulKind: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias PROPSPEC_KIND = UInt

const val PRSPEC_LPWSTR: UInt = 0x0u

const val PRSPEC_PROPID: UInt = 0x1u

class PROPVARIANT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 8)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
                companion object : CStructVar.Type(16, 8)

                var cVal: Byte
                    get() = memberAt<ByteVar>(0L).value
                    set(value) {
                        memberAt<ByteVar>(0L).value = value
                    }
                var bVal: UByte
                    get() = memberAt<UByteVar>(0L).value
                    set(value) {
                        memberAt<UByteVar>(0L).value = value
                    }
                var iVal: Short
                    get() = memberAt<ShortVar>(0L).value
                    set(value) {
                        memberAt<ShortVar>(0L).value = value
                    }
                var uiVal: UShort
                    get() = memberAt<UShortVar>(0L).value
                    set(value) {
                        memberAt<UShortVar>(0L).value = value
                    }
                var lVal: Int
                    get() = memberAt<IntVar>(0L).value
                    set(value) {
                        memberAt<IntVar>(0L).value = value
                    }
                var ulVal: UInt
                    get() = memberAt<UIntVar>(0L).value
                    set(value) {
                        memberAt<UIntVar>(0L).value = value
                    }
                var intVal: Int
                    get() = memberAt<IntVar>(0L).value
                    set(value) {
                        memberAt<IntVar>(0L).value = value
                    }
                var uintVal: UInt
                    get() = memberAt<UIntVar>(0L).value
                    set(value) {
                        memberAt<UIntVar>(0L).value = value
                    }
                var hVal: Long
                    get() = memberAt<LongVar>(0L).value
                    set(value) {
                        memberAt<LongVar>(0L).value = value
                    }
                var uhVal: ULong
                    get() = memberAt<ULongVar>(0L).value
                    set(value) {
                        memberAt<ULongVar>(0L).value = value
                    }
                var fltVal: Float
                    get() = memberAt<FloatVar>(0L).value
                    set(value) {
                        memberAt<FloatVar>(0L).value = value
                    }
                var dblVal: Double
                    get() = memberAt<DoubleVar>(0L).value
                    set(value) {
                        memberAt<DoubleVar>(0L).value = value
                    }
                var boolVal: Short
                    get() = memberAt<ShortVar>(0L).value
                    set(value) {
                        memberAt<ShortVar>(0L).value = value
                    }
                var __OBSOLETE__VARIANT_BOOL: Short
                    get() = memberAt<ShortVar>(0L).value
                    set(value) {
                        memberAt<ShortVar>(0L).value = value
                    }
                var scode: Int
                    get() = memberAt<IntVar>(0L).value
                    set(value) {
                        memberAt<IntVar>(0L).value = value
                    }
                val cyVal: windows.win32.system.com.CY get() = memberAt(0L)
                var date: Double
                    get() = memberAt<DoubleVar>(0L).value
                    set(value) {
                        memberAt<DoubleVar>(0L).value = value
                    }
                val filetime: platform.windows.FILETIME get() = memberAt(0L)
                var puuid: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pclipdata: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var bstrVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                val bstrblobVal: BSTRBLOB get() = memberAt(0L)
                val blob: windows.win32.system.com.BLOB get() = memberAt(0L)
                var pszVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pwszVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var punkVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pdispVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pStream: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pStorage: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pVersionedStream: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var parray: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                val cac: CAC get() = memberAt(0L)
                val caub: CAUB get() = memberAt(0L)
                val cai: CAI get() = memberAt(0L)
                val caui: CAUI get() = memberAt(0L)
                val cal: CAL get() = memberAt(0L)
                val caul: CAUL get() = memberAt(0L)
                val cah: CAH get() = memberAt(0L)
                val cauh: CAUH get() = memberAt(0L)
                val caflt: CAFLT get() = memberAt(0L)
                val cadbl: CADBL get() = memberAt(0L)
                val cabool: CABOOL get() = memberAt(0L)
                val cascode: CASCODE get() = memberAt(0L)
                val cacy: CACY get() = memberAt(0L)
                val cadate: CADATE get() = memberAt(0L)
                val cafiletime: CAFILETIME get() = memberAt(0L)
                val cauuid: CACLSID get() = memberAt(0L)
                val caclipdata: CACLIPDATA get() = memberAt(0L)
                val cabstr: CABSTR get() = memberAt(0L)
                val cabstrblob: CABSTRBLOB get() = memberAt(0L)
                val calpstr: CALPSTR get() = memberAt(0L)
                val calpwstr: CALPWSTR get() = memberAt(0L)
                val capropvar: CAPROPVARIANT get() = memberAt(0L)
                var pcVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pbVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var piVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var puiVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var plVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pulVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pintVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var puintVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pfltVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pdblVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pboolVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pdecVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pscode: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pcyVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pdate: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pbstrVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var ppunkVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var ppdispVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pparray: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pvarVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
            }

            var vt: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
            var wReserved1: UShort
                get() = memberAt<UShortVar>(2L).value
                set(value) {
                    memberAt<UShortVar>(2L).value = value
                }
            var wReserved2: UShort
                get() = memberAt<UShortVar>(4L).value
                set(value) {
                    memberAt<UShortVar>(4L).value = value
                }
            var wReserved3: UShort
                get() = memberAt<UShortVar>(6L).value
                set(value) {
                    memberAt<UShortVar>(6L).value = value
                }
            val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        val decVal: platform.windows.DECIMAL get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

typealias PROPVAR_CHANGE_FLAGS = Int

const val PVCHF_DEFAULT: Int = 0

const val PVCHF_NOVALUEPROP: Int = 1

const val PVCHF_ALPHABOOL: Int = 2

const val PVCHF_NOUSEROVERRIDE: Int = 4

const val PVCHF_LOCALBOOL: Int = 8

const val PVCHF_NOHEXSTRING: Int = 16

typealias PROPVAR_COMPARE_FLAGS = Int

const val PVCF_DEFAULT: Int = 0

const val PVCF_TREATEMPTYASGREATERTHAN: Int = 1

const val PVCF_USESTRCMP: Int = 2

const val PVCF_USESTRCMPC: Int = 4

const val PVCF_USESTRCMPI: Int = 8

const val PVCF_USESTRCMPIC: Int = 16

const val PVCF_DIGITSASNUMBERS_CASESENSITIVE: Int = 32

typealias PROPVAR_COMPARE_UNIT = Int

const val PVCU_DEFAULT: Int = 0

const val PVCU_SECOND: Int = 1

const val PVCU_MINUTE: Int = 2

const val PVCU_HOUR: Int = 3

const val PVCU_DAY: Int = 4

const val PVCU_MONTH: Int = 5

const val PVCU_YEAR: Int = 6

class RemSNB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var ulCntStr: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulCntChar: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val rgString: CPointer<UShortVar> get() = arrayMemberAt(8L)
}

class SERIALIZEDPROPERTYVALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val rgb: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class STATPROPSETSTG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 4)

    val fmtid: GUID get() = memberAt(0L)
    val clsid: GUID get() = memberAt(16L)
    var grfFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val mtime: platform.windows.FILETIME get() = memberAt(36L)
    val ctime: platform.windows.FILETIME get() = memberAt(44L)
    val atime: platform.windows.FILETIME get() = memberAt(52L)
    var dwOSVersion: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
}

class STATPROPSTG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var lpwstrName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var propid: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var vt: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
}

typealias STGFMT = UInt

const val STGFMT_STORAGE: UInt = 0x0u

const val STGFMT_NATIVE: UInt = 0x1u

const val STGFMT_FILE: UInt = 0x3u

const val STGFMT_ANY: UInt = 0x4u

const val STGFMT_DOCFILE: UInt = 0x5u

const val STGFMT_DOCUMENT: UInt = 0x0u

typealias STGMOVE = Int

const val STGMOVE_MOVE: Int = 0

const val STGMOVE_COPY: Int = 1

const val STGMOVE_SHALLOWCOPY: Int = 2

class STGOPTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var usVersion: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var reserved: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var ulSectorSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pwcsTemplateFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class VERSIONEDSTREAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val guidVersion: GUID get() = memberAt(0L)
    var pStream: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

