@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.dataexchange

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(77)

const val WM_DDE_FIRST: UInt = 0x3e0u

const val WM_DDE_INITIATE: UInt = 0x3e0u

const val WM_DDE_TERMINATE: UInt = 0x3e1u

const val WM_DDE_ADVISE: UInt = 0x3e2u

const val WM_DDE_UNADVISE: UInt = 0x3e3u

const val WM_DDE_ACK: UInt = 0x3e4u

const val WM_DDE_DATA: UInt = 0x3e5u

const val WM_DDE_REQUEST: UInt = 0x3e6u

const val WM_DDE_POKE: UInt = 0x3e7u

const val WM_DDE_EXECUTE: UInt = 0x3e8u

const val WM_DDE_LAST: UInt = 0x3e8u

const val CADV_LATEACK: UInt = 0xffffu

const val DDE_FACK: UInt = 0x8000u

const val DDE_FBUSY: UInt = 0x4000u

const val DDE_FDEFERUPD: UInt = 0x4000u

const val DDE_FACKREQ: UInt = 0x8000u

const val DDE_FRELEASE: UInt = 0x2000u

const val DDE_FREQUESTED: UInt = 0x1000u

const val DDE_FAPPSTATUS: UInt = 0xffu

const val DDE_FNOTPROCESSED: UInt = 0x0u

const val MSGF_DDEMGR: UInt = 0x8001u

const val CP_WINANSI: Int = 1004

const val CP_WINUNICODE: Int = 1200

const val CP_WINNEUTRAL: Int = 1200

const val XTYPF_NOBLOCK: UInt = 0x2u

const val XTYPF_NODATA: UInt = 0x4u

const val XTYPF_ACKREQ: UInt = 0x8u

const val XCLASS_MASK: UInt = 0xfc00u

const val XCLASS_BOOL: UInt = 0x1000u

const val XCLASS_DATA: UInt = 0x2000u

const val XCLASS_FLAGS: UInt = 0x4000u

const val XCLASS_NOTIFICATION: UInt = 0x8000u

const val XTYP_MASK: UInt = 0xf0u

const val XTYP_SHIFT: UInt = 0x4u

const val TIMEOUT_ASYNC: UInt = 0xffffffffu

const val QID_SYNC: UInt = 0xffffffffu

const val SZDDESYS_TOPIC: String = "System"

const val SZDDESYS_ITEM_TOPICS: String = "Topics"

const val SZDDESYS_ITEM_SYSITEMS: String = "SysItems"

const val SZDDESYS_ITEM_RTNMSG: String = "ReturnMessage"

const val SZDDESYS_ITEM_STATUS: String = "Status"

const val SZDDESYS_ITEM_FORMATS: String = "Formats"

const val SZDDESYS_ITEM_HELP: String = "Help"

const val SZDDE_ITEM_ITEMLIST: String = "TopicItemList"

const val APPCMD_MASK: Int = 4080

const val APPCLASS_MASK: Int = 15

const val HDATA_APPOWNED: UInt = 0x1u

const val DMLERR_NO_ERROR: UInt = 0x0u

const val DMLERR_FIRST: UInt = 0x4000u

const val DMLERR_ADVACKTIMEOUT: UInt = 0x4000u

const val DMLERR_BUSY: UInt = 0x4001u

const val DMLERR_DATAACKTIMEOUT: UInt = 0x4002u

const val DMLERR_DLL_NOT_INITIALIZED: UInt = 0x4003u

const val DMLERR_DLL_USAGE: UInt = 0x4004u

const val DMLERR_EXECACKTIMEOUT: UInt = 0x4005u

const val DMLERR_INVALIDPARAMETER: UInt = 0x4006u

const val DMLERR_LOW_MEMORY: UInt = 0x4007u

const val DMLERR_MEMORY_ERROR: UInt = 0x4008u

const val DMLERR_NOTPROCESSED: UInt = 0x4009u

const val DMLERR_NO_CONV_ESTABLISHED: UInt = 0x400au

const val DMLERR_POKEACKTIMEOUT: UInt = 0x400bu

const val DMLERR_POSTMSG_FAILED: UInt = 0x400cu

const val DMLERR_REENTRANCY: UInt = 0x400du

const val DMLERR_SERVER_DIED: UInt = 0x400eu

const val DMLERR_SYS_ERROR: UInt = 0x400fu

const val DMLERR_UNADVACKTIMEOUT: UInt = 0x4010u

const val DMLERR_UNFOUND_QUEUE_ID: UInt = 0x4011u

const val DMLERR_LAST: UInt = 0x4011u

const val MH_CREATE: UInt = 0x1u

const val MH_KEEP: UInt = 0x2u

const val MH_DELETE: UInt = 0x3u

const val MH_CLEANUP: UInt = 0x4u

const val MAX_MONITORS: UInt = 0x4u

const val MF_MASK: UInt = 0xff000000u

fun DdeSetQualityOfService(hwndClient: CPointer<*>?, pqosNew: CPointer<*>?, pqosPrev: CPointer<*>?): Int = proc(procs, 0, "USER32.dll", "DdeSetQualityOfService").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hwndClient), address(pqosNew), address(pqosPrev))

fun DdeSetQualityOfService(hwndClient: CValuesRef<*>?, pqosNew: CValuesRef<*>?, pqosPrev: CValuesRef<*>?): Int = memScoped { DdeSetQualityOfService(hwndClient?.getPointer(this), pqosNew?.getPointer(this), pqosPrev?.getPointer(this)) }

fun ImpersonateDdeClientWindow(hWndClient: CPointer<*>?, hWndServer: CPointer<*>?): Int = proc(procs, 1, "USER32.dll", "ImpersonateDdeClientWindow").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWndClient), address(hWndServer))

fun ImpersonateDdeClientWindow(hWndClient: CValuesRef<*>?, hWndServer: CValuesRef<*>?): Int = memScoped { ImpersonateDdeClientWindow(hWndClient?.getPointer(this), hWndServer?.getPointer(this)) }

fun PackDDElParam(msg: UInt, uiLo: ULong, uiHi: ULong): Long = proc(procs, 2, "USER32.dll", "PackDDElParam").toCPointer<CFunction<(Int, Long, Long) -> Long>>()!!(msg.toInt(), uiLo.toLong(), uiHi.toLong())

fun UnpackDDElParam(msg: UInt, lParam: Long, puiLo: CPointer<*>?, puiHi: CPointer<*>?): Int = proc(procs, 3, "USER32.dll", "UnpackDDElParam").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(msg.toInt(), lParam, address(puiLo), address(puiHi))

fun UnpackDDElParam(msg: UInt, lParam: Long, puiLo: CValuesRef<*>?, puiHi: CValuesRef<*>?): Int = memScoped { UnpackDDElParam(msg, lParam, puiLo?.getPointer(this), puiHi?.getPointer(this)) }

fun FreeDDElParam(msg: UInt, lParam: Long): Int = proc(procs, 4, "USER32.dll", "FreeDDElParam").toCPointer<CFunction<(Int, Long) -> Int>>()!!(msg.toInt(), lParam)

fun ReuseDDElParam(lParam: Long, msgIn: UInt, msgOut: UInt, uiLo: ULong, uiHi: ULong): Long = proc(procs, 5, "USER32.dll", "ReuseDDElParam").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Long>>()!!(lParam, msgIn.toInt(), msgOut.toInt(), uiLo.toLong(), uiHi.toLong())

fun DdeInitializeA(pidInst: CPointer<*>?, pfnCallback: CPointer<*>?, afCmd: UInt, ulRes: UInt): UInt = proc(procs, 6, "USER32.dll", "DdeInitializeA").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(pidInst), address(pfnCallback), afCmd.toInt(), ulRes.toInt()).toUInt()

fun DdeInitializeA(pidInst: CValuesRef<*>?, pfnCallback: CValuesRef<*>?, afCmd: UInt, ulRes: UInt): UInt = memScoped { DdeInitializeA(pidInst?.getPointer(this), pfnCallback?.getPointer(this), afCmd, ulRes) }

fun DdeInitializeW(pidInst: CPointer<*>?, pfnCallback: CPointer<*>?, afCmd: UInt, ulRes: UInt): UInt = proc(procs, 7, "USER32.dll", "DdeInitializeW").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(pidInst), address(pfnCallback), afCmd.toInt(), ulRes.toInt()).toUInt()

fun DdeInitializeW(pidInst: CValuesRef<*>?, pfnCallback: CValuesRef<*>?, afCmd: UInt, ulRes: UInt): UInt = memScoped { DdeInitializeW(pidInst?.getPointer(this), pfnCallback?.getPointer(this), afCmd, ulRes) }

fun DdeUninitialize(idInst: UInt): Int = proc(procs, 8, "USER32.dll", "DdeUninitialize").toCPointer<CFunction<(Int) -> Int>>()!!(idInst.toInt())

fun DdeConnectList(idInst: UInt, hszService: CPointer<*>?, hszTopic: CPointer<*>?, hConvList: CPointer<*>?, pCC: CPointer<*>?): COpaquePointer? = proc(procs, 9, "USER32.dll", "DdeConnectList").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Long>>()!!(idInst.toInt(), address(hszService), address(hszTopic), address(hConvList), address(pCC)).toCPointer<COpaque>()

fun DdeConnectList(idInst: UInt, hszService: CValuesRef<*>?, hszTopic: CValuesRef<*>?, hConvList: CValuesRef<*>?, pCC: CValuesRef<*>?): COpaquePointer? = memScoped { DdeConnectList(idInst, hszService?.getPointer(this), hszTopic?.getPointer(this), hConvList?.getPointer(this), pCC?.getPointer(this)) }

fun DdeQueryNextServer(hConvList: CPointer<*>?, hConvPrev: CPointer<*>?): COpaquePointer? = proc(procs, 10, "USER32.dll", "DdeQueryNextServer").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hConvList), address(hConvPrev)).toCPointer<COpaque>()

fun DdeQueryNextServer(hConvList: CValuesRef<*>?, hConvPrev: CValuesRef<*>?): COpaquePointer? = memScoped { DdeQueryNextServer(hConvList?.getPointer(this), hConvPrev?.getPointer(this)) }

fun DdeDisconnectList(hConvList: CPointer<*>?): Int = proc(procs, 11, "USER32.dll", "DdeDisconnectList").toCPointer<CFunction<(Long) -> Int>>()!!(address(hConvList))

fun DdeDisconnectList(hConvList: CValuesRef<*>?): Int = memScoped { DdeDisconnectList(hConvList?.getPointer(this)) }

fun DdeConnect(idInst: UInt, hszService: CPointer<*>?, hszTopic: CPointer<*>?, pCC: CPointer<*>?): COpaquePointer? = proc(procs, 12, "USER32.dll", "DdeConnect").toCPointer<CFunction<(Int, Long, Long, Long) -> Long>>()!!(idInst.toInt(), address(hszService), address(hszTopic), address(pCC)).toCPointer<COpaque>()

fun DdeConnect(idInst: UInt, hszService: CValuesRef<*>?, hszTopic: CValuesRef<*>?, pCC: CValuesRef<*>?): COpaquePointer? = memScoped { DdeConnect(idInst, hszService?.getPointer(this), hszTopic?.getPointer(this), pCC?.getPointer(this)) }

fun DdeDisconnect(hConv: CPointer<*>?): Int = proc(procs, 13, "USER32.dll", "DdeDisconnect").toCPointer<CFunction<(Long) -> Int>>()!!(address(hConv))

fun DdeDisconnect(hConv: CValuesRef<*>?): Int = memScoped { DdeDisconnect(hConv?.getPointer(this)) }

fun DdeReconnect(hConv: CPointer<*>?): COpaquePointer? = proc(procs, 14, "USER32.dll", "DdeReconnect").toCPointer<CFunction<(Long) -> Long>>()!!(address(hConv)).toCPointer<COpaque>()

fun DdeReconnect(hConv: CValuesRef<*>?): COpaquePointer? = memScoped { DdeReconnect(hConv?.getPointer(this)) }

fun DdeQueryConvInfo(hConv: CPointer<*>?, idTransaction: UInt, pConvInfo: CPointer<*>?): UInt = proc(procs, 15, "USER32.dll", "DdeQueryConvInfo").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hConv), idTransaction.toInt(), address(pConvInfo)).toUInt()

fun DdeQueryConvInfo(hConv: CValuesRef<*>?, idTransaction: UInt, pConvInfo: CValuesRef<*>?): UInt = memScoped { DdeQueryConvInfo(hConv?.getPointer(this), idTransaction, pConvInfo?.getPointer(this)) }

fun DdeSetUserHandle(hConv: CPointer<*>?, id: UInt, hUser: ULong): Int = proc(procs, 16, "USER32.dll", "DdeSetUserHandle").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hConv), id.toInt(), hUser.toLong())

fun DdeSetUserHandle(hConv: CValuesRef<*>?, id: UInt, hUser: ULong): Int = memScoped { DdeSetUserHandle(hConv?.getPointer(this), id, hUser) }

fun DdeAbandonTransaction(idInst: UInt, hConv: CPointer<*>?, idTransaction: UInt): Int = proc(procs, 17, "USER32.dll", "DdeAbandonTransaction").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(idInst.toInt(), address(hConv), idTransaction.toInt())

fun DdeAbandonTransaction(idInst: UInt, hConv: CValuesRef<*>?, idTransaction: UInt): Int = memScoped { DdeAbandonTransaction(idInst, hConv?.getPointer(this), idTransaction) }

fun DdePostAdvise(idInst: UInt, hszTopic: CPointer<*>?, hszItem: CPointer<*>?): Int = proc(procs, 18, "USER32.dll", "DdePostAdvise").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(idInst.toInt(), address(hszTopic), address(hszItem))

fun DdePostAdvise(idInst: UInt, hszTopic: CValuesRef<*>?, hszItem: CValuesRef<*>?): Int = memScoped { DdePostAdvise(idInst, hszTopic?.getPointer(this), hszItem?.getPointer(this)) }

fun DdeEnableCallback(idInst: UInt, hConv: CPointer<*>?, wCmd: UInt): Int = proc(procs, 19, "USER32.dll", "DdeEnableCallback").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(idInst.toInt(), address(hConv), wCmd.toInt())

fun DdeEnableCallback(idInst: UInt, hConv: CValuesRef<*>?, wCmd: UInt): Int = memScoped { DdeEnableCallback(idInst, hConv?.getPointer(this), wCmd) }

fun DdeImpersonateClient(hConv: CPointer<*>?): Int = proc(procs, 20, "USER32.dll", "DdeImpersonateClient").toCPointer<CFunction<(Long) -> Int>>()!!(address(hConv))

fun DdeImpersonateClient(hConv: CValuesRef<*>?): Int = memScoped { DdeImpersonateClient(hConv?.getPointer(this)) }

fun DdeNameService(idInst: UInt, hsz1: CPointer<*>?, hsz2: CPointer<*>?, afCmd: UInt): COpaquePointer? = proc(procs, 21, "USER32.dll", "DdeNameService").toCPointer<CFunction<(Int, Long, Long, Int) -> Long>>()!!(idInst.toInt(), address(hsz1), address(hsz2), afCmd.toInt()).toCPointer<COpaque>()

fun DdeNameService(idInst: UInt, hsz1: CValuesRef<*>?, hsz2: CValuesRef<*>?, afCmd: UInt): COpaquePointer? = memScoped { DdeNameService(idInst, hsz1?.getPointer(this), hsz2?.getPointer(this), afCmd) }

fun DdeClientTransaction(pData: CPointer<*>?, cbData: UInt, hConv: CPointer<*>?, hszItem: CPointer<*>?, wFmt: UInt, wType: UInt, dwTimeout: UInt, pdwResult: CPointer<*>?): COpaquePointer? = proc(procs, 22, "USER32.dll", "DdeClientTransaction").toCPointer<CFunction<(Long, Int, Long, Long, Int, Int, Int, Long) -> Long>>()!!(address(pData), cbData.toInt(), address(hConv), address(hszItem), wFmt.toInt(), wType.toInt(), dwTimeout.toInt(), address(pdwResult)).toCPointer<COpaque>()

fun DdeClientTransaction(pData: CValuesRef<*>?, cbData: UInt, hConv: CValuesRef<*>?, hszItem: CValuesRef<*>?, wFmt: UInt, wType: UInt, dwTimeout: UInt, pdwResult: CValuesRef<*>?): COpaquePointer? = memScoped { DdeClientTransaction(pData?.getPointer(this), cbData, hConv?.getPointer(this), hszItem?.getPointer(this), wFmt, wType, dwTimeout, pdwResult?.getPointer(this)) }

fun DdeCreateDataHandle(idInst: UInt, pSrc: CPointer<*>?, cb: UInt, cbOff: UInt, hszItem: CPointer<*>?, wFmt: UInt, afCmd: UInt): COpaquePointer? = proc(procs, 23, "USER32.dll", "DdeCreateDataHandle").toCPointer<CFunction<(Int, Long, Int, Int, Long, Int, Int) -> Long>>()!!(idInst.toInt(), address(pSrc), cb.toInt(), cbOff.toInt(), address(hszItem), wFmt.toInt(), afCmd.toInt()).toCPointer<COpaque>()

fun DdeCreateDataHandle(idInst: UInt, pSrc: CValuesRef<*>?, cb: UInt, cbOff: UInt, hszItem: CValuesRef<*>?, wFmt: UInt, afCmd: UInt): COpaquePointer? = memScoped { DdeCreateDataHandle(idInst, pSrc?.getPointer(this), cb, cbOff, hszItem?.getPointer(this), wFmt, afCmd) }

fun DdeAddData(hData: CPointer<*>?, pSrc: CPointer<*>?, cb: UInt, cbOff: UInt): COpaquePointer? = proc(procs, 24, "USER32.dll", "DdeAddData").toCPointer<CFunction<(Long, Long, Int, Int) -> Long>>()!!(address(hData), address(pSrc), cb.toInt(), cbOff.toInt()).toCPointer<COpaque>()

fun DdeAddData(hData: CValuesRef<*>?, pSrc: CValuesRef<*>?, cb: UInt, cbOff: UInt): COpaquePointer? = memScoped { DdeAddData(hData?.getPointer(this), pSrc?.getPointer(this), cb, cbOff) }

fun DdeGetData(hData: CPointer<*>?, pDst: CPointer<*>?, cbMax: UInt, cbOff: UInt): UInt = proc(procs, 25, "USER32.dll", "DdeGetData").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(hData), address(pDst), cbMax.toInt(), cbOff.toInt()).toUInt()

fun DdeGetData(hData: CValuesRef<*>?, pDst: CValuesRef<*>?, cbMax: UInt, cbOff: UInt): UInt = memScoped { DdeGetData(hData?.getPointer(this), pDst?.getPointer(this), cbMax, cbOff) }

fun DdeAccessData(hData: CPointer<*>?, pcbDataSize: CPointer<*>?): COpaquePointer? = proc(procs, 26, "USER32.dll", "DdeAccessData").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hData), address(pcbDataSize)).toCPointer<COpaque>()

fun DdeAccessData(hData: CValuesRef<*>?, pcbDataSize: CValuesRef<*>?): COpaquePointer? = memScoped { DdeAccessData(hData?.getPointer(this), pcbDataSize?.getPointer(this)) }

fun DdeUnaccessData(hData: CPointer<*>?): Int = proc(procs, 27, "USER32.dll", "DdeUnaccessData").toCPointer<CFunction<(Long) -> Int>>()!!(address(hData))

fun DdeUnaccessData(hData: CValuesRef<*>?): Int = memScoped { DdeUnaccessData(hData?.getPointer(this)) }

fun DdeFreeDataHandle(hData: CPointer<*>?): Int = proc(procs, 28, "USER32.dll", "DdeFreeDataHandle").toCPointer<CFunction<(Long) -> Int>>()!!(address(hData))

fun DdeFreeDataHandle(hData: CValuesRef<*>?): Int = memScoped { DdeFreeDataHandle(hData?.getPointer(this)) }

fun DdeGetLastError(idInst: UInt): UInt = proc(procs, 29, "USER32.dll", "DdeGetLastError").toCPointer<CFunction<(Int) -> Int>>()!!(idInst.toInt()).toUInt()

fun DdeCreateStringHandleA(idInst: UInt, psz: CPointer<*>?, iCodePage: Int): COpaquePointer? = proc(procs, 30, "USER32.dll", "DdeCreateStringHandleA").toCPointer<CFunction<(Int, Long, Int) -> Long>>()!!(idInst.toInt(), address(psz), iCodePage).toCPointer<COpaque>()

fun DdeCreateStringHandleA(idInst: UInt, psz: CValuesRef<*>?, iCodePage: Int): COpaquePointer? = memScoped { DdeCreateStringHandleA(idInst, psz?.getPointer(this), iCodePage) }

fun DdeCreateStringHandleW(idInst: UInt, psz: CPointer<*>?, iCodePage: Int): COpaquePointer? = proc(procs, 31, "USER32.dll", "DdeCreateStringHandleW").toCPointer<CFunction<(Int, Long, Int) -> Long>>()!!(idInst.toInt(), address(psz), iCodePage).toCPointer<COpaque>()

fun DdeCreateStringHandleW(idInst: UInt, psz: CValuesRef<*>?, iCodePage: Int): COpaquePointer? = memScoped { DdeCreateStringHandleW(idInst, psz?.getPointer(this), iCodePage) }

fun DdeQueryStringA(idInst: UInt, hsz: CPointer<*>?, psz: CPointer<*>?, cchMax: UInt, iCodePage: Int): UInt = proc(procs, 32, "USER32.dll", "DdeQueryStringA").toCPointer<CFunction<(Int, Long, Long, Int, Int) -> Int>>()!!(idInst.toInt(), address(hsz), address(psz), cchMax.toInt(), iCodePage).toUInt()

fun DdeQueryStringA(idInst: UInt, hsz: CValuesRef<*>?, psz: CValuesRef<*>?, cchMax: UInt, iCodePage: Int): UInt = memScoped { DdeQueryStringA(idInst, hsz?.getPointer(this), psz?.getPointer(this), cchMax, iCodePage) }

fun DdeQueryStringW(idInst: UInt, hsz: CPointer<*>?, psz: CPointer<*>?, cchMax: UInt, iCodePage: Int): UInt = proc(procs, 33, "USER32.dll", "DdeQueryStringW").toCPointer<CFunction<(Int, Long, Long, Int, Int) -> Int>>()!!(idInst.toInt(), address(hsz), address(psz), cchMax.toInt(), iCodePage).toUInt()

fun DdeQueryStringW(idInst: UInt, hsz: CValuesRef<*>?, psz: CValuesRef<*>?, cchMax: UInt, iCodePage: Int): UInt = memScoped { DdeQueryStringW(idInst, hsz?.getPointer(this), psz?.getPointer(this), cchMax, iCodePage) }

fun DdeFreeStringHandle(idInst: UInt, hsz: CPointer<*>?): Int = proc(procs, 34, "USER32.dll", "DdeFreeStringHandle").toCPointer<CFunction<(Int, Long) -> Int>>()!!(idInst.toInt(), address(hsz))

fun DdeFreeStringHandle(idInst: UInt, hsz: CValuesRef<*>?): Int = memScoped { DdeFreeStringHandle(idInst, hsz?.getPointer(this)) }

fun DdeKeepStringHandle(idInst: UInt, hsz: CPointer<*>?): Int = proc(procs, 35, "USER32.dll", "DdeKeepStringHandle").toCPointer<CFunction<(Int, Long) -> Int>>()!!(idInst.toInt(), address(hsz))

fun DdeKeepStringHandle(idInst: UInt, hsz: CValuesRef<*>?): Int = memScoped { DdeKeepStringHandle(idInst, hsz?.getPointer(this)) }

fun DdeCmpStringHandles(hsz1: CPointer<*>?, hsz2: CPointer<*>?): Int = proc(procs, 36, "USER32.dll", "DdeCmpStringHandles").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hsz1), address(hsz2))

fun DdeCmpStringHandles(hsz1: CValuesRef<*>?, hsz2: CValuesRef<*>?): Int = memScoped { DdeCmpStringHandles(hsz1?.getPointer(this), hsz2?.getPointer(this)) }

fun SetWinMetaFileBits(nSize: UInt, lpMeta16Data: CPointer<*>?, hdcRef: CPointer<*>?, lpMFP: CPointer<*>?): COpaquePointer? = proc(procs, 37, "GDI32.dll", "SetWinMetaFileBits").toCPointer<CFunction<(Int, Long, Long, Long) -> Long>>()!!(nSize.toInt(), address(lpMeta16Data), address(hdcRef), address(lpMFP)).toCPointer<COpaque>()

fun SetWinMetaFileBits(nSize: UInt, lpMeta16Data: CValuesRef<*>?, hdcRef: CValuesRef<*>?, lpMFP: CValuesRef<*>?): COpaquePointer? = memScoped { SetWinMetaFileBits(nSize, lpMeta16Data?.getPointer(this), hdcRef?.getPointer(this), lpMFP?.getPointer(this)) }

fun OpenClipboard(hWndNewOwner: CPointer<*>?): Int = proc(procs, 38, "USER32.dll", "OpenClipboard").toCPointer<CFunction<(Long) -> Int>>()!!(address(hWndNewOwner))

fun OpenClipboard(hWndNewOwner: CValuesRef<*>?): Int = memScoped { OpenClipboard(hWndNewOwner?.getPointer(this)) }

fun CloseClipboard(): Int = proc(procs, 39, "USER32.dll", "CloseClipboard").toCPointer<CFunction<() -> Int>>()!!()

fun GetClipboardSequenceNumber(): UInt = proc(procs, 40, "USER32.dll", "GetClipboardSequenceNumber").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun GetClipboardOwner(): COpaquePointer? = proc(procs, 41, "USER32.dll", "GetClipboardOwner").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun SetClipboardViewer(hWndNewViewer: CPointer<*>?): COpaquePointer? = proc(procs, 42, "USER32.dll", "SetClipboardViewer").toCPointer<CFunction<(Long) -> Long>>()!!(address(hWndNewViewer)).toCPointer<COpaque>()

fun SetClipboardViewer(hWndNewViewer: CValuesRef<*>?): COpaquePointer? = memScoped { SetClipboardViewer(hWndNewViewer?.getPointer(this)) }

fun GetClipboardViewer(): COpaquePointer? = proc(procs, 43, "USER32.dll", "GetClipboardViewer").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun ChangeClipboardChain(hWndRemove: CPointer<*>?, hWndNewNext: CPointer<*>?): Int = proc(procs, 44, "USER32.dll", "ChangeClipboardChain").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWndRemove), address(hWndNewNext))

fun ChangeClipboardChain(hWndRemove: CValuesRef<*>?, hWndNewNext: CValuesRef<*>?): Int = memScoped { ChangeClipboardChain(hWndRemove?.getPointer(this), hWndNewNext?.getPointer(this)) }

fun SetClipboardData(uFormat: UInt, hMem: CPointer<*>?): COpaquePointer? = proc(procs, 45, "USER32.dll", "SetClipboardData").toCPointer<CFunction<(Int, Long) -> Long>>()!!(uFormat.toInt(), address(hMem)).toCPointer<COpaque>()

fun SetClipboardData(uFormat: UInt, hMem: CValuesRef<*>?): COpaquePointer? = memScoped { SetClipboardData(uFormat, hMem?.getPointer(this)) }

fun GetClipboardData(uFormat: UInt): COpaquePointer? = proc(procs, 46, "USER32.dll", "GetClipboardData").toCPointer<CFunction<(Int) -> Long>>()!!(uFormat.toInt()).toCPointer<COpaque>()

fun RegisterClipboardFormatA(lpszFormat: CPointer<*>?): UInt = proc(procs, 47, "USER32.dll", "RegisterClipboardFormatA").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpszFormat)).toUInt()

fun RegisterClipboardFormatA(lpszFormat: CValuesRef<*>?): UInt = memScoped { RegisterClipboardFormatA(lpszFormat?.getPointer(this)) }

fun RegisterClipboardFormatW(lpszFormat: CPointer<*>?): UInt = proc(procs, 48, "USER32.dll", "RegisterClipboardFormatW").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpszFormat)).toUInt()

fun RegisterClipboardFormatW(lpszFormat: CValuesRef<*>?): UInt = memScoped { RegisterClipboardFormatW(lpszFormat?.getPointer(this)) }

fun CountClipboardFormats(): Int = proc(procs, 49, "USER32.dll", "CountClipboardFormats").toCPointer<CFunction<() -> Int>>()!!()

fun EnumClipboardFormats(format: UInt): UInt = proc(procs, 50, "USER32.dll", "EnumClipboardFormats").toCPointer<CFunction<(Int) -> Int>>()!!(format.toInt()).toUInt()

fun GetClipboardFormatNameA(format: UInt, lpszFormatName: CPointer<*>?, cchMaxCount: Int): Int = proc(procs, 51, "USER32.dll", "GetClipboardFormatNameA").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(format.toInt(), address(lpszFormatName), cchMaxCount)

fun GetClipboardFormatNameA(format: UInt, lpszFormatName: CValuesRef<*>?, cchMaxCount: Int): Int = memScoped { GetClipboardFormatNameA(format, lpszFormatName?.getPointer(this), cchMaxCount) }

fun GetClipboardFormatNameW(format: UInt, lpszFormatName: CPointer<*>?, cchMaxCount: Int): Int = proc(procs, 52, "USER32.dll", "GetClipboardFormatNameW").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(format.toInt(), address(lpszFormatName), cchMaxCount)

fun GetClipboardFormatNameW(format: UInt, lpszFormatName: CValuesRef<*>?, cchMaxCount: Int): Int = memScoped { GetClipboardFormatNameW(format, lpszFormatName?.getPointer(this), cchMaxCount) }

fun EmptyClipboard(): Int = proc(procs, 53, "USER32.dll", "EmptyClipboard").toCPointer<CFunction<() -> Int>>()!!()

fun IsClipboardFormatAvailable(format: UInt): Int = proc(procs, 54, "USER32.dll", "IsClipboardFormatAvailable").toCPointer<CFunction<(Int) -> Int>>()!!(format.toInt())

fun GetPriorityClipboardFormat(paFormatPriorityList: CPointer<*>?, cFormats: Int): Int = proc(procs, 55, "USER32.dll", "GetPriorityClipboardFormat").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(paFormatPriorityList), cFormats)

fun GetPriorityClipboardFormat(paFormatPriorityList: CValuesRef<*>?, cFormats: Int): Int = memScoped { GetPriorityClipboardFormat(paFormatPriorityList?.getPointer(this), cFormats) }

fun GetOpenClipboardWindow(): COpaquePointer? = proc(procs, 56, "USER32.dll", "GetOpenClipboardWindow").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun AddClipboardFormatListener(hwnd: CPointer<*>?): Int = proc(procs, 57, "USER32.dll", "AddClipboardFormatListener").toCPointer<CFunction<(Long) -> Int>>()!!(address(hwnd))

fun AddClipboardFormatListener(hwnd: CValuesRef<*>?): Int = memScoped { AddClipboardFormatListener(hwnd?.getPointer(this)) }

fun RemoveClipboardFormatListener(hwnd: CPointer<*>?): Int = proc(procs, 58, "USER32.dll", "RemoveClipboardFormatListener").toCPointer<CFunction<(Long) -> Int>>()!!(address(hwnd))

fun RemoveClipboardFormatListener(hwnd: CValuesRef<*>?): Int = memScoped { RemoveClipboardFormatListener(hwnd?.getPointer(this)) }

fun GetUpdatedClipboardFormats(lpuiFormats: CPointer<*>?, cFormats: UInt, pcFormatsOut: CPointer<*>?): Int = proc(procs, 59, "USER32.dll", "GetUpdatedClipboardFormats").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpuiFormats), cFormats.toInt(), address(pcFormatsOut))

fun GetUpdatedClipboardFormats(lpuiFormats: CValuesRef<*>?, cFormats: UInt, pcFormatsOut: CValuesRef<*>?): Int = memScoped { GetUpdatedClipboardFormats(lpuiFormats?.getPointer(this), cFormats, pcFormatsOut?.getPointer(this)) }

fun GlobalDeleteAtom(nAtom: UShort): UShort = proc(procs, 60, "KERNEL32.dll", "GlobalDeleteAtom").toCPointer<CFunction<(Int) -> Int>>()!!(nAtom.toInt()).toUShort()

fun InitAtomTable(nSize: UInt): Int = proc(procs, 61, "KERNEL32.dll", "InitAtomTable").toCPointer<CFunction<(Int) -> Int>>()!!(nSize.toInt())

fun DeleteAtom(nAtom: UShort): UShort = proc(procs, 62, "KERNEL32.dll", "DeleteAtom").toCPointer<CFunction<(Int) -> Int>>()!!(nAtom.toInt()).toUShort()

fun GlobalAddAtomA(lpString: CPointer<*>?): UShort = proc(procs, 63, "KERNEL32.dll", "GlobalAddAtomA").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpString)).toUShort()

fun GlobalAddAtomA(lpString: CValuesRef<*>?): UShort = memScoped { GlobalAddAtomA(lpString?.getPointer(this)) }

fun GlobalAddAtomW(lpString: CPointer<*>?): UShort = proc(procs, 64, "KERNEL32.dll", "GlobalAddAtomW").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpString)).toUShort()

fun GlobalAddAtomW(lpString: CValuesRef<*>?): UShort = memScoped { GlobalAddAtomW(lpString?.getPointer(this)) }

fun GlobalAddAtomExA(lpString: CPointer<*>?, Flags: UInt): UShort = proc(procs, 65, "KERNEL32.dll", "GlobalAddAtomExA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpString), Flags.toInt()).toUShort()

fun GlobalAddAtomExA(lpString: CValuesRef<*>?, Flags: UInt): UShort = memScoped { GlobalAddAtomExA(lpString?.getPointer(this), Flags) }

fun GlobalAddAtomExW(lpString: CPointer<*>?, Flags: UInt): UShort = proc(procs, 66, "KERNEL32.dll", "GlobalAddAtomExW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpString), Flags.toInt()).toUShort()

fun GlobalAddAtomExW(lpString: CValuesRef<*>?, Flags: UInt): UShort = memScoped { GlobalAddAtomExW(lpString?.getPointer(this), Flags) }

fun GlobalFindAtomA(lpString: CPointer<*>?): UShort = proc(procs, 67, "KERNEL32.dll", "GlobalFindAtomA").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpString)).toUShort()

fun GlobalFindAtomA(lpString: CValuesRef<*>?): UShort = memScoped { GlobalFindAtomA(lpString?.getPointer(this)) }

fun GlobalFindAtomW(lpString: CPointer<*>?): UShort = proc(procs, 68, "KERNEL32.dll", "GlobalFindAtomW").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpString)).toUShort()

fun GlobalFindAtomW(lpString: CValuesRef<*>?): UShort = memScoped { GlobalFindAtomW(lpString?.getPointer(this)) }

fun GlobalGetAtomNameA(nAtom: UShort, lpBuffer: CPointer<*>?, nSize: Int): UInt = proc(procs, 69, "KERNEL32.dll", "GlobalGetAtomNameA").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(nAtom.toInt(), address(lpBuffer), nSize).toUInt()

fun GlobalGetAtomNameA(nAtom: UShort, lpBuffer: CValuesRef<*>?, nSize: Int): UInt = memScoped { GlobalGetAtomNameA(nAtom, lpBuffer?.getPointer(this), nSize) }

fun GlobalGetAtomNameW(nAtom: UShort, lpBuffer: CPointer<*>?, nSize: Int): UInt = proc(procs, 70, "KERNEL32.dll", "GlobalGetAtomNameW").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(nAtom.toInt(), address(lpBuffer), nSize).toUInt()

fun GlobalGetAtomNameW(nAtom: UShort, lpBuffer: CValuesRef<*>?, nSize: Int): UInt = memScoped { GlobalGetAtomNameW(nAtom, lpBuffer?.getPointer(this), nSize) }

fun AddAtomA(lpString: CPointer<*>?): UShort = proc(procs, 71, "KERNEL32.dll", "AddAtomA").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpString)).toUShort()

fun AddAtomA(lpString: CValuesRef<*>?): UShort = memScoped { AddAtomA(lpString?.getPointer(this)) }

fun AddAtomW(lpString: CPointer<*>?): UShort = proc(procs, 72, "KERNEL32.dll", "AddAtomW").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpString)).toUShort()

fun AddAtomW(lpString: CValuesRef<*>?): UShort = memScoped { AddAtomW(lpString?.getPointer(this)) }

fun FindAtomA(lpString: CPointer<*>?): UShort = proc(procs, 73, "KERNEL32.dll", "FindAtomA").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpString)).toUShort()

fun FindAtomA(lpString: CValuesRef<*>?): UShort = memScoped { FindAtomA(lpString?.getPointer(this)) }

fun FindAtomW(lpString: CPointer<*>?): UShort = proc(procs, 74, "KERNEL32.dll", "FindAtomW").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpString)).toUShort()

fun FindAtomW(lpString: CValuesRef<*>?): UShort = memScoped { FindAtomW(lpString?.getPointer(this)) }

fun GetAtomNameA(nAtom: UShort, lpBuffer: CPointer<*>?, nSize: Int): UInt = proc(procs, 75, "KERNEL32.dll", "GetAtomNameA").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(nAtom.toInt(), address(lpBuffer), nSize).toUInt()

fun GetAtomNameA(nAtom: UShort, lpBuffer: CValuesRef<*>?, nSize: Int): UInt = memScoped { GetAtomNameA(nAtom, lpBuffer?.getPointer(this), nSize) }

fun GetAtomNameW(nAtom: UShort, lpBuffer: CPointer<*>?, nSize: Int): UInt = proc(procs, 76, "KERNEL32.dll", "GetAtomNameW").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(nAtom.toInt(), address(lpBuffer), nSize).toUInt()

fun GetAtomNameW(nAtom: UShort, lpBuffer: CValuesRef<*>?, nSize: Int): UInt = memScoped { GetAtomNameW(nAtom, lpBuffer?.getPointer(this), nSize) }

class CONVCONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var cb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var wCountryID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var iCodePage: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var dwLangID: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwSecurity: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val qos: windows.win32.security.SECURITY_QUALITY_OF_SERVICE get() = memberAt(24L)
}

class CONVINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    var cb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hUser: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var hConvPartner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hszSvcPartner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var hszServiceReq: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var hszTopic: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var hszItem: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var wFmt: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var wType: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var wStatus: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var wConvst: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var wLastError: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var hConvList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    val ConvCtxt: CONVCONTEXT get() = memberAt(88L)
    var hwnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var hwndPartner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
}

typealias CONVINFO_CONVERSATION_STATE = UInt

const val XST_ADVACKRCVD: UInt = 0xdu

const val XST_ADVDATAACKRCVD: UInt = 0x10u

const val XST_ADVDATASENT: UInt = 0xfu

const val XST_ADVSENT: UInt = 0xbu

const val XST_CONNECTED: UInt = 0x2u

const val XST_DATARCVD: UInt = 0x6u

const val XST_EXECACKRCVD: UInt = 0xau

const val XST_EXECSENT: UInt = 0x9u

const val XST_INCOMPLETE: UInt = 0x1u

const val XST_INIT1: UInt = 0x3u

const val XST_INIT2: UInt = 0x4u

const val XST_NULL: UInt = 0x0u

const val XST_POKEACKRCVD: UInt = 0x8u

const val XST_POKESENT: UInt = 0x7u

const val XST_REQSENT: UInt = 0x5u

const val XST_UNADVACKRCVD: UInt = 0xeu

const val XST_UNADVSENT: UInt = 0xcu

typealias CONVINFO_STATUS = UInt

const val ST_ADVISE: UInt = 0x2u

const val ST_BLOCKED: UInt = 0x8u

const val ST_BLOCKNEXT: UInt = 0x80u

const val ST_CLIENT: UInt = 0x10u

const val ST_CONNECTED: UInt = 0x1u

const val ST_INLIST: UInt = 0x40u

const val ST_ISLOCAL: UInt = 0x4u

const val ST_ISSELF: UInt = 0x100u

const val ST_TERMINATED: UInt = 0x20u

class COPYDATASTRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwData: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lpData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DDEACK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 2)

    var _bitfield: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
}

class DDEADVISE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var _bitfield: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var cfFormat: Short
        get() = memberAt<ShortVar>(2L).value
        set(value) {
            memberAt<ShortVar>(2L).value = value
        }
}

class DDEDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var _bitfield: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var cfFormat: Short
        get() = memberAt<ShortVar>(2L).value
        set(value) {
            memberAt<ShortVar>(2L).value = value
        }
    val Value: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class DDELN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var _bitfield: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var cfFormat: Short
        get() = memberAt<ShortVar>(2L).value
        set(value) {
            memberAt<ShortVar>(2L).value = value
        }
}

class DDEML_MSG_HOOK_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var uiLo: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var uiHi: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val Data: CPointer<UIntVar> get() = arrayMemberAt(20L)
}

class DDEPOKE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var _bitfield: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var cfFormat: Short
        get() = memberAt<ShortVar>(2L).value
        set(value) {
            memberAt<ShortVar>(2L).value = value
        }
    val Value: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class DDEUP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var _bitfield: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var cfFormat: Short
        get() = memberAt<ShortVar>(2L).value
        set(value) {
            memberAt<ShortVar>(2L).value = value
        }
    val rgb: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

typealias DDE_CLIENT_TRANSACTION_TYPE = UInt

const val XTYP_ADVSTART: UInt = 0x1030u

const val XTYP_ADVSTOP: UInt = 0x8040u

const val XTYP_EXECUTE: UInt = 0x4050u

const val XTYP_POKE: UInt = 0x4090u

const val XTYP_REQUEST: UInt = 0x20b0u

const val XTYP_ADVDATA: UInt = 0x4010u

const val XTYP_ADVREQ: UInt = 0x2022u

const val XTYP_CONNECT: UInt = 0x1062u

const val XTYP_CONNECT_CONFIRM: UInt = 0x8072u

const val XTYP_DISCONNECT: UInt = 0x80c2u

const val XTYP_MONITOR: UInt = 0x80f2u

const val XTYP_REGISTER: UInt = 0x80a2u

const val XTYP_UNREGISTER: UInt = 0x80d2u

const val XTYP_WILDCONNECT: UInt = 0x20e2u

const val XTYP_XACT_COMPLETE: UInt = 0x8080u

typealias DDE_ENABLE_CALLBACK_CMD = UInt

const val EC_ENABLEALL: UInt = 0x0u

const val EC_ENABLEONE: UInt = 0x80u

const val EC_DISABLE: UInt = 0x8u

const val EC_QUERYWAITING: UInt = 0x2u

typealias DDE_INITIALIZE_COMMAND = UInt

const val APPCLASS_MONITOR: UInt = 0x1u

const val APPCLASS_STANDARD: UInt = 0x0u

const val APPCMD_CLIENTONLY: UInt = 0x10u

const val APPCMD_FILTERINITS: UInt = 0x20u

const val CBF_FAIL_ALLSVRXACTIONS: UInt = 0x3f000u

const val CBF_FAIL_ADVISES: UInt = 0x4000u

const val CBF_FAIL_CONNECTIONS: UInt = 0x2000u

const val CBF_FAIL_EXECUTES: UInt = 0x8000u

const val CBF_FAIL_POKES: UInt = 0x10000u

const val CBF_FAIL_REQUESTS: UInt = 0x20000u

const val CBF_FAIL_SELFCONNECTIONS: UInt = 0x1000u

const val CBF_SKIP_ALLNOTIFICATIONS: UInt = 0x3c0000u

const val CBF_SKIP_CONNECT_CONFIRMS: UInt = 0x40000u

const val CBF_SKIP_DISCONNECTS: UInt = 0x200000u

const val CBF_SKIP_REGISTRATIONS: UInt = 0x80000u

const val CBF_SKIP_UNREGISTRATIONS: UInt = 0x100000u

const val MF_CALLBACKS: UInt = 0x8000000u

const val MF_CONV: UInt = 0x40000000u

const val MF_ERRORS: UInt = 0x10000000u

const val MF_HSZ_INFO: UInt = 0x1000000u

const val MF_LINKS: UInt = 0x20000000u

const val MF_POSTMSGS: UInt = 0x4000000u

const val MF_SENDMSGS: UInt = 0x2000000u

typealias DDE_NAME_SERVICE_CMD = UInt

const val DNS_REGISTER: UInt = 0x1u

const val DNS_UNREGISTER: UInt = 0x2u

const val DNS_FILTERON: UInt = 0x4u

const val DNS_FILTEROFF: UInt = 0x8u

typealias HCONV = COpaquePointer?

typealias HCONVLIST = COpaquePointer?

typealias HDDEDATA = COpaquePointer?

typealias HSZ = COpaquePointer?

class HSZPAIR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var hszSvc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var hszTopic: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class METAFILEPICT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var mm: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var xExt: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var yExt: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var hMF: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class MONCBSTRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    var cb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwTime: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hTask: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwRet: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var wType: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var wFmt: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var hConv: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var hsz1: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var hsz2: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var hData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var dwData1: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    var dwData2: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    val cc: CONVCONTEXT get() = memberAt(80L)
    var cbData: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    val Data: CPointer<UIntVar> get() = arrayMemberAt(120L)
}

class MONCONVSTRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var cb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fConnect: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var dwTime: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var hTask: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hszSvc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var hszTopic: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var hConvClient: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var hConvServer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class MONERRSTRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wLastError: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwTime: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var hTask: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class MONHSZSTRUCTA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fsAction: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var dwTime: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var hsz: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hTask: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val str: CPointer<ByteVar> get() = arrayMemberAt(32L)
}

class MONHSZSTRUCTW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fsAction: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var dwTime: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var hsz: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hTask: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val str: CPointer<UShortVar> get() = arrayMemberAt(32L)
}

class MONLINKSTRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var cb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwTime: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hTask: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var fEstablished: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var fNoData: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var hszSvc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var hszTopic: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var hszItem: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var wFmt: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var fServer: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var hConvServer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var hConvClient: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class MONMSGSTRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var cb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndTo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwTime: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var hTask: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var wMsg: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var wParam: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    val dmhd: DDEML_MSG_HOOK_DATA get() = memberAt(56L)
}

