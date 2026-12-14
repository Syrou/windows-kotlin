@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.distributedtransactioncoordinator

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(4)

typealias APPLICATIONTYPE = Int

const val LOCAL_APPLICATIONTYPE: Int = 0

const val CLUSTERRESOURCE_APPLICATIONTYPE: Int = 1

typealias AUTHENTICATION_LEVEL = Int

const val NO_AUTHENTICATION_REQUIRED: Int = 0

const val INCOMING_AUTHENTICATION_REQUIRED: Int = 1

const val MUTUAL_AUTHENTICATION_REQUIRED: Int = 2

const val DTCINSTALL_E_CLIENT_ALREADY_INSTALLED: Int = 384

const val DTCINSTALL_E_SERVER_ALREADY_INSTALLED: Int = 385

const val XA_SWITCH_F_DTC: UInt = 0x1u

const val XA_FMTID_DTC: UInt = 0x445443u

const val XA_FMTID_DTC_VER1: UInt = 0x1445443u

const val XIDDATASIZE: UInt = 0x80u

const val MAXGTRIDSIZE: UInt = 0x40u

const val MAXBQUALSIZE: UInt = 0x40u

const val RMNAMESZ: UInt = 0x20u

const val MAXINFOSIZE: UInt = 0x100u

const val TMNOFLAGS: Int = 0

const val TMREGISTER: Int = 1

const val TMNOMIGRATE: Int = 2

const val TMUSEASYNC: Int = 4

const val TMASYNC: Int = -2147483648

const val TMONEPHASE: Int = 1073741824

const val TMFAIL: Int = 536870912

const val TMNOWAIT: Int = 268435456

const val TMRESUME: Int = 134217728

const val TMSUCCESS: Int = 67108864

const val TMSUSPEND: Int = 33554432

const val TMSTARTRSCAN: Int = 16777216

const val TMENDRSCAN: Int = 8388608

const val TMMULTIPLE: Int = 4194304

const val TMJOIN: Int = 2097152

const val TMMIGRATE: Int = 1048576

const val TM_JOIN: UInt = 0x2u

const val TM_RESUME: UInt = 0x1u

const val TM_OK: UInt = 0x0u

const val TMER_TMERR: Int = -1

const val TMER_INVAL: Int = -2

const val TMER_PROTO: Int = -3

const val XA_RBBASE: UInt = 0x64u

const val XA_RBROLLBACK: UInt = 0x64u

const val XA_RBCOMMFAIL: UInt = 0x65u

const val XA_RBDEADLOCK: UInt = 0x66u

const val XA_RBINTEGRITY: UInt = 0x67u

const val XA_RBOTHER: UInt = 0x68u

const val XA_RBPROTO: UInt = 0x69u

const val XA_RBTIMEOUT: UInt = 0x6au

const val XA_RBTRANSIENT: UInt = 0x6bu

const val XA_RBEND: UInt = 0x6bu

const val XA_NOMIGRATE: UInt = 0x9u

const val XA_HEURHAZ: UInt = 0x8u

const val XA_HEURCOM: UInt = 0x7u

const val XA_HEURRB: UInt = 0x6u

const val XA_HEURMIX: UInt = 0x5u

const val XA_RETRY: UInt = 0x4u

const val XA_RDONLY: UInt = 0x3u

const val XA_OK: UInt = 0x0u

const val XAER_ASYNC: Int = -2

const val XAER_RMERR: Int = -3

const val XAER_NOTA: Int = -4

const val XAER_INVAL: Int = -5

const val XAER_PROTO: Int = -6

const val XAER_RMFAIL: Int = -7

const val XAER_DUPID: Int = -8

const val XAER_OUTSIDE: Int = -9

const val DTC_INSTALL_OVERWRITE_CLIENT: UInt = 0x1u

const val DTC_INSTALL_OVERWRITE_SERVER: UInt = 0x2u

const val OLE_TM_CONFIG_VERSION_1: UInt = 0x1u

const val OLE_TM_CONFIG_VERSION_2: UInt = 0x2u

const val OLE_TM_FLAG_NONE: UInt = 0x0u

const val OLE_TM_FLAG_NODEMANDSTART: UInt = 0x1u

const val OLE_TM_FLAG_NOAGILERECOVERY: UInt = 0x2u

const val OLE_TM_FLAG_QUERY_SERVICE_LOCKSTATUS: UInt = 0x80000000u

const val OLE_TM_FLAG_INTERNAL_TO_TM: UInt = 0x40000000u

val CLSID_MSDtcTransactionManager: CValue<GUID> get() = guidOf(0x5b18ab61u, 0x91du, 0x11d1u, 0x97df00c04fb9618auL)

val CLSID_MSDtcTransaction: CValue<GUID> get() = guidOf(0x39f8d76bu, 0x928u, 0x11d1u, 0x97df00c04fb9618auL)

fun DtcGetTransactionManager(i_pszHost: CPointer<*>?, i_pszTmName: CPointer<*>?, i_riid: CPointer<*>?, i_dwReserved1: UInt, i_wcbReserved2: UShort, i_pvReserved2: CPointer<*>?, o_ppvObject: CPointer<*>?): Int = proc(procs, 0, "XOLEHLP.dll", "DtcGetTransactionManager").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(i_pszHost), address(i_pszTmName), address(i_riid), i_dwReserved1.toInt(), i_wcbReserved2.toInt(), address(i_pvReserved2), address(o_ppvObject))

fun DtcGetTransactionManager(i_pszHost: CValuesRef<*>?, i_pszTmName: CValuesRef<*>?, i_riid: CValuesRef<*>?, i_dwReserved1: UInt, i_wcbReserved2: UShort, i_pvReserved2: CValuesRef<*>?, o_ppvObject: CValuesRef<*>?): Int = memScoped { DtcGetTransactionManager(i_pszHost?.getPointer(this), i_pszTmName?.getPointer(this), i_riid?.getPointer(this), i_dwReserved1, i_wcbReserved2, i_pvReserved2?.getPointer(this), o_ppvObject?.getPointer(this)) }

fun DtcGetTransactionManagerC(i_pszHost: CPointer<*>?, i_pszTmName: CPointer<*>?, i_riid: CPointer<*>?, i_dwReserved1: UInt, i_wcbReserved2: UShort, i_pvReserved2: CPointer<*>?, o_ppvObject: CPointer<*>?): Int = proc(procs, 1, "XOLEHLP.dll", "DtcGetTransactionManagerC").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(i_pszHost), address(i_pszTmName), address(i_riid), i_dwReserved1.toInt(), i_wcbReserved2.toInt(), address(i_pvReserved2), address(o_ppvObject))

fun DtcGetTransactionManagerC(i_pszHost: CValuesRef<*>?, i_pszTmName: CValuesRef<*>?, i_riid: CValuesRef<*>?, i_dwReserved1: UInt, i_wcbReserved2: UShort, i_pvReserved2: CValuesRef<*>?, o_ppvObject: CValuesRef<*>?): Int = memScoped { DtcGetTransactionManagerC(i_pszHost?.getPointer(this), i_pszTmName?.getPointer(this), i_riid?.getPointer(this), i_dwReserved1, i_wcbReserved2, i_pvReserved2?.getPointer(this), o_ppvObject?.getPointer(this)) }

fun DtcGetTransactionManagerExA(i_pszHost: CPointer<*>?, i_pszTmName: CPointer<*>?, i_riid: CPointer<*>?, i_grfOptions: UInt, i_pvConfigParams: CPointer<*>?, o_ppvObject: CPointer<*>?): Int = proc(procs, 2, "XOLEHLP.dll", "DtcGetTransactionManagerExA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(i_pszHost), address(i_pszTmName), address(i_riid), i_grfOptions.toInt(), address(i_pvConfigParams), address(o_ppvObject))

fun DtcGetTransactionManagerExA(i_pszHost: CValuesRef<*>?, i_pszTmName: CValuesRef<*>?, i_riid: CValuesRef<*>?, i_grfOptions: UInt, i_pvConfigParams: CValuesRef<*>?, o_ppvObject: CValuesRef<*>?): Int = memScoped { DtcGetTransactionManagerExA(i_pszHost?.getPointer(this), i_pszTmName?.getPointer(this), i_riid?.getPointer(this), i_grfOptions, i_pvConfigParams?.getPointer(this), o_ppvObject?.getPointer(this)) }

fun DtcGetTransactionManagerExW(i_pwszHost: CPointer<*>?, i_pwszTmName: CPointer<*>?, i_riid: CPointer<*>?, i_grfOptions: UInt, i_pvConfigParams: CPointer<*>?, o_ppvObject: CPointer<*>?): Int = proc(procs, 3, "XOLEHLP.dll", "DtcGetTransactionManagerExW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(i_pwszHost), address(i_pwszTmName), address(i_riid), i_grfOptions.toInt(), address(i_pvConfigParams), address(o_ppvObject))

fun DtcGetTransactionManagerExW(i_pwszHost: CValuesRef<*>?, i_pwszTmName: CValuesRef<*>?, i_riid: CValuesRef<*>?, i_grfOptions: UInt, i_pvConfigParams: CValuesRef<*>?, o_ppvObject: CValuesRef<*>?): Int = memScoped { DtcGetTransactionManagerExW(i_pwszHost?.getPointer(this), i_pwszTmName?.getPointer(this), i_riid?.getPointer(this), i_grfOptions, i_pvConfigParams?.getPointer(this), o_ppvObject?.getPointer(this)) }

class BOID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    val rgb: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

typealias DTCINITIATEDRECOVERYWORK = Int

const val DTCINITIATEDRECOVERYWORK_CHECKLUSTATUS: Int = 1

const val DTCINITIATEDRECOVERYWORK_TRANS: Int = 2

const val DTCINITIATEDRECOVERYWORK_TMDOWN: Int = 3

typealias DTCLUCOMPARESTATE = Int

const val DTCLUCOMPARESTATE_COMMITTED: Int = 1

const val DTCLUCOMPARESTATE_HEURISTICCOMMITTED: Int = 2

const val DTCLUCOMPARESTATE_HEURISTICMIXED: Int = 3

const val DTCLUCOMPARESTATE_HEURISTICRESET: Int = 4

const val DTCLUCOMPARESTATE_INDOUBT: Int = 5

const val DTCLUCOMPARESTATE_RESET: Int = 6

typealias DTCLUCOMPARESTATESCONFIRMATION = Int

const val DTCLUCOMPARESTATESCONFIRMATION_CONFIRM: Int = 1

const val DTCLUCOMPARESTATESCONFIRMATION_PROTOCOL: Int = 2

typealias DTCLUCOMPARESTATESERROR = Int

const val DTCLUCOMPARESTATESERROR_PROTOCOL: Int = 1

typealias DTCLUCOMPARESTATESRESPONSE = Int

const val DTCLUCOMPARESTATESRESPONSE_OK: Int = 1

const val DTCLUCOMPARESTATESRESPONSE_PROTOCOL: Int = 2

typealias DTCLUXLN = Int

const val DTCLUXLN_COLD: Int = 1

const val DTCLUXLN_WARM: Int = 2

typealias DTCLUXLNCONFIRMATION = Int

const val DTCLUXLNCONFIRMATION_CONFIRM: Int = 1

const val DTCLUXLNCONFIRMATION_LOGNAMEMISMATCH: Int = 2

const val DTCLUXLNCONFIRMATION_COLDWARMMISMATCH: Int = 3

const val DTCLUXLNCONFIRMATION_OBSOLETE: Int = 4

typealias DTCLUXLNERROR = Int

const val DTCLUXLNERROR_PROTOCOL: Int = 1

const val DTCLUXLNERROR_LOGNAMEMISMATCH: Int = 2

const val DTCLUXLNERROR_COLDWARMMISMATCH: Int = 3

typealias DTCLUXLNRESPONSE = Int

const val DTCLUXLNRESPONSE_OK_SENDOURXLNBACK: Int = 1

const val DTCLUXLNRESPONSE_OK_SENDCONFIRMATION: Int = 2

const val DTCLUXLNRESPONSE_LOGNAMEMISMATCH: Int = 3

const val DTCLUXLNRESPONSE_COLDWARMMISMATCH: Int = 4

typealias DTC_STATUS_ = Int

const val DTC_STATUS_UNKNOWN: Int = 0

const val DTC_STATUS_STARTING: Int = 1

const val DTC_STATUS_STARTED: Int = 2

const val DTC_STATUS_PAUSING: Int = 3

const val DTC_STATUS_PAUSED: Int = 4

const val DTC_STATUS_CONTINUING: Int = 5

const val DTC_STATUS_STOPPING: Int = 6

const val DTC_STATUS_STOPPED: Int = 7

const val DTC_STATUS_E_CANTCONTROL: Int = 8

const val DTC_STATUS_FAILED: Int = 9

private fun abiIDtcLuConfigure_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDtcLuConfigure_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class IDtcLuConfigure(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Add(pucLuPair: CPointer<*>?, cbLuPair: UInt): Int = checkHresult(abiIDtcLuConfigure_3(ptr, pucLuPair, cbLuPair))
    fun Add(pucLuPair: CValuesRef<*>?, cbLuPair: UInt): Int = memScoped { Add(pucLuPair?.getPointer(this), cbLuPair) }
    fun Delete(pucLuPair: CPointer<*>?, cbLuPair: UInt): Int = checkHresult(abiIDtcLuConfigure_4(ptr, pucLuPair, cbLuPair))
    fun Delete(pucLuPair: CValuesRef<*>?, cbLuPair: UInt): Int = memScoped { Delete(pucLuPair?.getPointer(this), cbLuPair) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4131e760u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)
    }
}

interface IDtcLuConfigureImpl {
    fun Add(pucLuPair: COpaquePointer?, cbLuPair: UInt): Int
    fun Delete(pucLuPair: COpaquePointer?, cbLuPair: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4131e760u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4131e760u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDtcLuConfigureImpl).Add(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDtcLuConfigureImpl).Delete(a0, a1) } },
            ))
        }
    }
}

open class IDtcLuRecovery(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac2b8ad2u, 0xd6f0u, 0x11d0u, 0xb38600a0c9083365uL)
    }
}

interface IDtcLuRecoveryImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac2b8ad2u, 0xd6f0u, 0x11d0u, 0xb38600a0c9083365uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xac2b8ad2u, 0xd6f0u, 0x11d0u, 0xb38600a0c9083365uL)), listOf(
            ))
        }
    }
}

private fun abiIDtcLuRecoveryFactory_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class IDtcLuRecoveryFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Create(pucLuPair: CPointer<*>?, cbLuPair: UInt, ppRecovery: CPointer<*>?): Int = checkHresult(abiIDtcLuRecoveryFactory_3(ptr, pucLuPair, cbLuPair, ppRecovery))
    fun Create(pucLuPair: CValuesRef<*>?, cbLuPair: UInt, ppRecovery: CValuesRef<*>?): Int = memScoped { Create(pucLuPair?.getPointer(this), cbLuPair, ppRecovery?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4131e762u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)
    }
}

interface IDtcLuRecoveryFactoryImpl {
    fun Create(pucLuPair: COpaquePointer?, cbLuPair: UInt, ppRecovery: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4131e762u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4131e762u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDtcLuRecoveryFactoryImpl).Create(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDtcLuRecoveryInitiatedByDtc_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDtcLuRecoveryInitiatedByDtc(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetWork(pWork: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIDtcLuRecoveryInitiatedByDtc_3(ptr, pWork, ppv))
    fun GetWork(pWork: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetWork(pWork?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4131e764u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)
    }
}

interface IDtcLuRecoveryInitiatedByDtcImpl {
    fun GetWork(pWork: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4131e764u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4131e764u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDtcLuRecoveryInitiatedByDtcImpl).GetWork(a0, a1) } },
            ))
        }
    }
}

private fun abiIDtcLuRecoveryInitiatedByDtcStatusWork_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IDtcLuRecoveryInitiatedByDtcStatusWork(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun HandleCheckLuStatus(lRecoverySeqNum: Int): Int = checkHresult(abiIDtcLuRecoveryInitiatedByDtcStatusWork_3(ptr, lRecoverySeqNum))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4131e766u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)
    }
}

interface IDtcLuRecoveryInitiatedByDtcStatusWorkImpl {
    fun HandleCheckLuStatus(lRecoverySeqNum: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4131e766u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4131e766u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcLuRecoveryInitiatedByDtcStatusWorkImpl).HandleCheckLuStatus(a0) } },
            ))
        }
    }
}

private fun abiIDtcLuRecoveryInitiatedByDtcTransWork_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDtcLuRecoveryInitiatedByDtcTransWork_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIDtcLuRecoveryInitiatedByDtcTransWork_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDtcLuRecoveryInitiatedByDtcTransWork_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(self), a0, address(a1), a2.toInt(), a3.toInt(), address(a4))

private fun abiIDtcLuRecoveryInitiatedByDtcTransWork_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDtcLuRecoveryInitiatedByDtcTransWork_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDtcLuRecoveryInitiatedByDtcTransWork_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDtcLuRecoveryInitiatedByDtcTransWork_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDtcLuRecoveryInitiatedByDtcTransWork_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDtcLuRecoveryInitiatedByDtcTransWork_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDtcLuRecoveryInitiatedByDtcTransWork_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDtcLuRecoveryInitiatedByDtcTransWork_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDtcLuRecoveryInitiatedByDtcTransWork_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IDtcLuRecoveryInitiatedByDtcTransWork(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetLogNameSizes(pcbOurLogName: CPointer<*>?, pcbRemoteLogName: CPointer<*>?): Int = checkHresult(abiIDtcLuRecoveryInitiatedByDtcTransWork_3(ptr, pcbOurLogName, pcbRemoteLogName))
    fun GetLogNameSizes(pcbOurLogName: CValuesRef<*>?, pcbRemoteLogName: CValuesRef<*>?): Int = memScoped { GetLogNameSizes(pcbOurLogName?.getPointer(this), pcbRemoteLogName?.getPointer(this)) }
    fun GetOurXln(pXln: CPointer<*>?, pOurLogName: CPointer<*>?, pRemoteLogName: CPointer<*>?, pdwProtocol: CPointer<*>?): Int = checkHresult(abiIDtcLuRecoveryInitiatedByDtcTransWork_4(ptr, pXln, pOurLogName, pRemoteLogName, pdwProtocol))
    fun GetOurXln(pXln: CValuesRef<*>?, pOurLogName: CValuesRef<*>?, pRemoteLogName: CValuesRef<*>?, pdwProtocol: CValuesRef<*>?): Int = memScoped { GetOurXln(pXln?.getPointer(this), pOurLogName?.getPointer(this), pRemoteLogName?.getPointer(this), pdwProtocol?.getPointer(this)) }
    fun HandleConfirmationFromOurXln(Confirmation: Int): Int = checkHresult(abiIDtcLuRecoveryInitiatedByDtcTransWork_5(ptr, Confirmation))
    fun HandleTheirXlnResponse(Xln: Int, pRemoteLogName: CPointer<*>?, cbRemoteLogName: UInt, dwProtocol: UInt, pConfirmation: CPointer<*>?): Int = checkHresult(abiIDtcLuRecoveryInitiatedByDtcTransWork_6(ptr, Xln, pRemoteLogName, cbRemoteLogName, dwProtocol, pConfirmation))
    fun HandleTheirXlnResponse(Xln: Int, pRemoteLogName: CValuesRef<*>?, cbRemoteLogName: UInt, dwProtocol: UInt, pConfirmation: CValuesRef<*>?): Int = memScoped { HandleTheirXlnResponse(Xln, pRemoteLogName?.getPointer(this), cbRemoteLogName, dwProtocol, pConfirmation?.getPointer(this)) }
    fun HandleErrorFromOurXln(Error: Int): Int = checkHresult(abiIDtcLuRecoveryInitiatedByDtcTransWork_7(ptr, Error))
    fun CheckForCompareStates(fCompareStates: CPointer<*>?): Int = checkHresult(abiIDtcLuRecoveryInitiatedByDtcTransWork_8(ptr, fCompareStates))
    fun CheckForCompareStates(fCompareStates: CValuesRef<*>?): Int = memScoped { CheckForCompareStates(fCompareStates?.getPointer(this)) }
    fun GetOurTransIdSize(pcbOurTransId: CPointer<*>?): Int = checkHresult(abiIDtcLuRecoveryInitiatedByDtcTransWork_9(ptr, pcbOurTransId))
    fun GetOurTransIdSize(pcbOurTransId: CValuesRef<*>?): Int = memScoped { GetOurTransIdSize(pcbOurTransId?.getPointer(this)) }
    fun GetOurCompareStates(pOurTransId: CPointer<*>?, pCompareState: CPointer<*>?): Int = checkHresult(abiIDtcLuRecoveryInitiatedByDtcTransWork_10(ptr, pOurTransId, pCompareState))
    fun GetOurCompareStates(pOurTransId: CValuesRef<*>?, pCompareState: CValuesRef<*>?): Int = memScoped { GetOurCompareStates(pOurTransId?.getPointer(this), pCompareState?.getPointer(this)) }
    fun HandleTheirCompareStatesResponse(CompareState: Int, pConfirmation: CPointer<*>?): Int = checkHresult(abiIDtcLuRecoveryInitiatedByDtcTransWork_11(ptr, CompareState, pConfirmation))
    fun HandleTheirCompareStatesResponse(CompareState: Int, pConfirmation: CValuesRef<*>?): Int = memScoped { HandleTheirCompareStatesResponse(CompareState, pConfirmation?.getPointer(this)) }
    fun HandleErrorFromOurCompareStates(Error: Int): Int = checkHresult(abiIDtcLuRecoveryInitiatedByDtcTransWork_12(ptr, Error))
    fun ConversationLost(): Int = checkHresult(abiIDtcLuRecoveryInitiatedByDtcTransWork_13(ptr))
    fun GetRecoverySeqNum(plRecoverySeqNum: CPointer<*>?): Int = checkHresult(abiIDtcLuRecoveryInitiatedByDtcTransWork_14(ptr, plRecoverySeqNum))
    fun GetRecoverySeqNum(plRecoverySeqNum: CValuesRef<*>?): Int = memScoped { GetRecoverySeqNum(plRecoverySeqNum?.getPointer(this)) }
    fun ObsoleteRecoverySeqNum(lNewRecoverySeqNum: Int): Int = checkHresult(abiIDtcLuRecoveryInitiatedByDtcTransWork_15(ptr, lNewRecoverySeqNum))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4131e765u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)
    }
}

interface IDtcLuRecoveryInitiatedByDtcTransWorkImpl {
    fun GetLogNameSizes(pcbOurLogName: COpaquePointer?, pcbRemoteLogName: COpaquePointer?): Int
    fun GetOurXln(pXln: COpaquePointer?, pOurLogName: COpaquePointer?, pRemoteLogName: COpaquePointer?, pdwProtocol: COpaquePointer?): Int
    fun HandleConfirmationFromOurXln(Confirmation: Int): Int
    fun HandleTheirXlnResponse(Xln: Int, pRemoteLogName: COpaquePointer?, cbRemoteLogName: UInt, dwProtocol: UInt, pConfirmation: COpaquePointer?): Int
    fun HandleErrorFromOurXln(Error: Int): Int
    fun CheckForCompareStates(fCompareStates: COpaquePointer?): Int
    fun GetOurTransIdSize(pcbOurTransId: COpaquePointer?): Int
    fun GetOurCompareStates(pOurTransId: COpaquePointer?, pCompareState: COpaquePointer?): Int
    fun HandleTheirCompareStatesResponse(CompareState: Int, pConfirmation: COpaquePointer?): Int
    fun HandleErrorFromOurCompareStates(Error: Int): Int
    fun ConversationLost(): Int
    fun GetRecoverySeqNum(plRecoverySeqNum: COpaquePointer?): Int
    fun ObsoleteRecoverySeqNum(lNewRecoverySeqNum: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4131e765u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4131e765u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDtcLuRecoveryInitiatedByDtcTransWorkImpl).GetLogNameSizes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDtcLuRecoveryInitiatedByDtcTransWorkImpl).GetOurXln(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcLuRecoveryInitiatedByDtcTransWorkImpl).HandleConfirmationFromOurXln(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDtcLuRecoveryInitiatedByDtcTransWorkImpl).HandleTheirXlnResponse(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcLuRecoveryInitiatedByDtcTransWorkImpl).HandleErrorFromOurXln(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDtcLuRecoveryInitiatedByDtcTransWorkImpl).CheckForCompareStates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDtcLuRecoveryInitiatedByDtcTransWorkImpl).GetOurTransIdSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDtcLuRecoveryInitiatedByDtcTransWorkImpl).GetOurCompareStates(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDtcLuRecoveryInitiatedByDtcTransWorkImpl).HandleTheirCompareStatesResponse(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcLuRecoveryInitiatedByDtcTransWorkImpl).HandleErrorFromOurCompareStates(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDtcLuRecoveryInitiatedByDtcTransWorkImpl).ConversationLost() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDtcLuRecoveryInitiatedByDtcTransWorkImpl).GetRecoverySeqNum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcLuRecoveryInitiatedByDtcTransWorkImpl).ObsoleteRecoverySeqNum(a0) } },
            ))
        }
    }
}

private fun abiIDtcLuRecoveryInitiatedByLu_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDtcLuRecoveryInitiatedByLu(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetObjectToHandleWorkFromLu(ppWork: CPointer<*>?): Int = checkHresult(abiIDtcLuRecoveryInitiatedByLu_3(ptr, ppWork))
    fun GetObjectToHandleWorkFromLu(ppWork: CValuesRef<*>?): Int = memScoped { GetObjectToHandleWorkFromLu(ppWork?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4131e768u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)
    }
}

interface IDtcLuRecoveryInitiatedByLuImpl {
    fun GetObjectToHandleWorkFromLu(ppWork: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4131e768u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4131e768u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDtcLuRecoveryInitiatedByLuImpl).GetObjectToHandleWorkFromLu(a0) } },
            ))
        }
    }
}

private fun abiIDtcLuRecoveryInitiatedByLuWork_3(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: UInt, a6: UInt, a7: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2), a3.toInt(), address(a4), a5.toInt(), a6.toInt(), address(a7))

private fun abiIDtcLuRecoveryInitiatedByLuWork_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDtcLuRecoveryInitiatedByLuWork_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDtcLuRecoveryInitiatedByLuWork_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDtcLuRecoveryInitiatedByLuWork_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2, address(a3), address(a4))

private fun abiIDtcLuRecoveryInitiatedByLuWork_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDtcLuRecoveryInitiatedByLuWork_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDtcLuRecoveryInitiatedByLuWork_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDtcLuRecoveryInitiatedByLuWork(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun HandleTheirXln(lRecoverySeqNum: Int, Xln: Int, pRemoteLogName: CPointer<*>?, cbRemoteLogName: UInt, pOurLogName: CPointer<*>?, cbOurLogName: UInt, dwProtocol: UInt, pResponse: CPointer<*>?): Int = checkHresult(abiIDtcLuRecoveryInitiatedByLuWork_3(ptr, lRecoverySeqNum, Xln, pRemoteLogName, cbRemoteLogName, pOurLogName, cbOurLogName, dwProtocol, pResponse))
    fun HandleTheirXln(lRecoverySeqNum: Int, Xln: Int, pRemoteLogName: CValuesRef<*>?, cbRemoteLogName: UInt, pOurLogName: CValuesRef<*>?, cbOurLogName: UInt, dwProtocol: UInt, pResponse: CValuesRef<*>?): Int = memScoped { HandleTheirXln(lRecoverySeqNum, Xln, pRemoteLogName?.getPointer(this), cbRemoteLogName, pOurLogName?.getPointer(this), cbOurLogName, dwProtocol, pResponse?.getPointer(this)) }
    fun GetOurLogNameSize(pcbOurLogName: CPointer<*>?): Int = checkHresult(abiIDtcLuRecoveryInitiatedByLuWork_4(ptr, pcbOurLogName))
    fun GetOurLogNameSize(pcbOurLogName: CValuesRef<*>?): Int = memScoped { GetOurLogNameSize(pcbOurLogName?.getPointer(this)) }
    fun GetOurXln(pXln: CPointer<*>?, pOurLogName: CPointer<*>?, pdwProtocol: CPointer<*>?): Int = checkHresult(abiIDtcLuRecoveryInitiatedByLuWork_5(ptr, pXln, pOurLogName, pdwProtocol))
    fun GetOurXln(pXln: CValuesRef<*>?, pOurLogName: CValuesRef<*>?, pdwProtocol: CValuesRef<*>?): Int = memScoped { GetOurXln(pXln?.getPointer(this), pOurLogName?.getPointer(this), pdwProtocol?.getPointer(this)) }
    fun HandleConfirmationOfOurXln(Confirmation: Int): Int = checkHresult(abiIDtcLuRecoveryInitiatedByLuWork_6(ptr, Confirmation))
    fun HandleTheirCompareStates(pRemoteTransId: CPointer<*>?, cbRemoteTransId: UInt, CompareState: Int, pResponse: CPointer<*>?, pCompareState: CPointer<*>?): Int = checkHresult(abiIDtcLuRecoveryInitiatedByLuWork_7(ptr, pRemoteTransId, cbRemoteTransId, CompareState, pResponse, pCompareState))
    fun HandleTheirCompareStates(pRemoteTransId: CValuesRef<*>?, cbRemoteTransId: UInt, CompareState: Int, pResponse: CValuesRef<*>?, pCompareState: CValuesRef<*>?): Int = memScoped { HandleTheirCompareStates(pRemoteTransId?.getPointer(this), cbRemoteTransId, CompareState, pResponse?.getPointer(this), pCompareState?.getPointer(this)) }
    fun HandleConfirmationOfOurCompareStates(Confirmation: Int): Int = checkHresult(abiIDtcLuRecoveryInitiatedByLuWork_8(ptr, Confirmation))
    fun HandleErrorFromOurCompareStates(Error: Int): Int = checkHresult(abiIDtcLuRecoveryInitiatedByLuWork_9(ptr, Error))
    fun ConversationLost(): Int = checkHresult(abiIDtcLuRecoveryInitiatedByLuWork_10(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac2b8ad1u, 0xd6f0u, 0x11d0u, 0xb38600a0c9083365uL)
    }
}

interface IDtcLuRecoveryInitiatedByLuWorkImpl {
    fun HandleTheirXln(lRecoverySeqNum: Int, Xln: Int, pRemoteLogName: COpaquePointer?, cbRemoteLogName: UInt, pOurLogName: COpaquePointer?, cbOurLogName: UInt, dwProtocol: UInt, pResponse: COpaquePointer?): Int
    fun GetOurLogNameSize(pcbOurLogName: COpaquePointer?): Int
    fun GetOurXln(pXln: COpaquePointer?, pOurLogName: COpaquePointer?, pdwProtocol: COpaquePointer?): Int
    fun HandleConfirmationOfOurXln(Confirmation: Int): Int
    fun HandleTheirCompareStates(pRemoteTransId: COpaquePointer?, cbRemoteTransId: UInt, CompareState: Int, pResponse: COpaquePointer?, pCompareState: COpaquePointer?): Int
    fun HandleConfirmationOfOurCompareStates(Confirmation: Int): Int
    fun HandleErrorFromOurCompareStates(Error: Int): Int
    fun ConversationLost(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac2b8ad1u, 0xd6f0u, 0x11d0u, 0xb38600a0c9083365uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xac2b8ad1u, 0xd6f0u, 0x11d0u, 0xb38600a0c9083365uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: UInt, a7: COpaquePointer? -> implemented(self) { (it as IDtcLuRecoveryInitiatedByLuWorkImpl).HandleTheirXln(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDtcLuRecoveryInitiatedByLuWorkImpl).GetOurLogNameSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDtcLuRecoveryInitiatedByLuWorkImpl).GetOurXln(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcLuRecoveryInitiatedByLuWorkImpl).HandleConfirmationOfOurXln(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDtcLuRecoveryInitiatedByLuWorkImpl).HandleTheirCompareStates(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcLuRecoveryInitiatedByLuWorkImpl).HandleConfirmationOfOurCompareStates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcLuRecoveryInitiatedByLuWorkImpl).HandleErrorFromOurCompareStates(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDtcLuRecoveryInitiatedByLuWorkImpl).ConversationLost() } },
            ))
        }
    }
}

private fun abiIDtcLuRmEnlistment_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDtcLuRmEnlistment_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDtcLuRmEnlistment_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDtcLuRmEnlistment_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDtcLuRmEnlistment_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDtcLuRmEnlistment_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDtcLuRmEnlistment(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Unplug(fConversationLost: Int): Int = checkHresult(abiIDtcLuRmEnlistment_3(ptr, fConversationLost))
    fun BackedOut(): Int = checkHresult(abiIDtcLuRmEnlistment_4(ptr))
    fun BackOut(): Int = checkHresult(abiIDtcLuRmEnlistment_5(ptr))
    fun Committed(): Int = checkHresult(abiIDtcLuRmEnlistment_6(ptr))
    fun Forget(): Int = checkHresult(abiIDtcLuRmEnlistment_7(ptr))
    fun RequestCommit(): Int = checkHresult(abiIDtcLuRmEnlistment_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4131e769u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)
    }
}

interface IDtcLuRmEnlistmentImpl {
    fun Unplug(fConversationLost: Int): Int
    fun BackedOut(): Int
    fun BackOut(): Int
    fun Committed(): Int
    fun Forget(): Int
    fun RequestCommit(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4131e769u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4131e769u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcLuRmEnlistmentImpl).Unplug(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDtcLuRmEnlistmentImpl).BackedOut() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDtcLuRmEnlistmentImpl).BackOut() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDtcLuRmEnlistmentImpl).Committed() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDtcLuRmEnlistmentImpl).Forget() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDtcLuRmEnlistmentImpl).RequestCommit() } },
            ))
        }
    }
}

private fun abiIDtcLuRmEnlistmentFactory_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), a4.toInt(), address(a5), address(a6))

open class IDtcLuRmEnlistmentFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Create(pucLuPair: CPointer<*>?, cbLuPair: UInt, pITransaction: CPointer<*>?, pTransId: CPointer<*>?, cbTransId: UInt, pRmEnlistmentSink: CPointer<*>?, ppRmEnlistment: CPointer<*>?): Int = checkHresult(abiIDtcLuRmEnlistmentFactory_3(ptr, pucLuPair, cbLuPair, pITransaction, pTransId, cbTransId, pRmEnlistmentSink, ppRmEnlistment))
    fun Create(pucLuPair: CValuesRef<*>?, cbLuPair: UInt, pITransaction: CValuesRef<*>?, pTransId: CValuesRef<*>?, cbTransId: UInt, pRmEnlistmentSink: CValuesRef<*>?, ppRmEnlistment: CValuesRef<*>?): Int = memScoped { Create(pucLuPair?.getPointer(this), cbLuPair, pITransaction?.getPointer(this), pTransId?.getPointer(this), cbTransId, pRmEnlistmentSink?.getPointer(this), ppRmEnlistment?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4131e771u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)
    }
}

interface IDtcLuRmEnlistmentFactoryImpl {
    fun Create(pucLuPair: COpaquePointer?, cbLuPair: UInt, pITransaction: COpaquePointer?, pTransId: COpaquePointer?, cbTransId: UInt, pRmEnlistmentSink: COpaquePointer?, ppRmEnlistment: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4131e771u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4131e771u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IDtcLuRmEnlistmentFactoryImpl).Create(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiIDtcLuRmEnlistmentSink_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDtcLuRmEnlistmentSink_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDtcLuRmEnlistmentSink_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDtcLuRmEnlistmentSink_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDtcLuRmEnlistmentSink_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDtcLuRmEnlistmentSink_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDtcLuRmEnlistmentSink_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDtcLuRmEnlistmentSink_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDtcLuRmEnlistmentSink_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDtcLuRmEnlistmentSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AckUnplug(): Int = checkHresult(abiIDtcLuRmEnlistmentSink_3(ptr))
    fun TmDown(): Int = checkHresult(abiIDtcLuRmEnlistmentSink_4(ptr))
    fun SessionLost(): Int = checkHresult(abiIDtcLuRmEnlistmentSink_5(ptr))
    fun BackedOut(): Int = checkHresult(abiIDtcLuRmEnlistmentSink_6(ptr))
    fun BackOut(): Int = checkHresult(abiIDtcLuRmEnlistmentSink_7(ptr))
    fun Committed(): Int = checkHresult(abiIDtcLuRmEnlistmentSink_8(ptr))
    fun Forget(): Int = checkHresult(abiIDtcLuRmEnlistmentSink_9(ptr))
    fun Prepare(): Int = checkHresult(abiIDtcLuRmEnlistmentSink_10(ptr))
    fun RequestCommit(): Int = checkHresult(abiIDtcLuRmEnlistmentSink_11(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4131e770u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)
    }
}

interface IDtcLuRmEnlistmentSinkImpl {
    fun AckUnplug(): Int
    fun TmDown(): Int
    fun SessionLost(): Int
    fun BackedOut(): Int
    fun BackOut(): Int
    fun Committed(): Int
    fun Forget(): Int
    fun Prepare(): Int
    fun RequestCommit(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4131e770u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4131e770u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDtcLuRmEnlistmentSinkImpl).AckUnplug() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDtcLuRmEnlistmentSinkImpl).TmDown() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDtcLuRmEnlistmentSinkImpl).SessionLost() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDtcLuRmEnlistmentSinkImpl).BackedOut() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDtcLuRmEnlistmentSinkImpl).BackOut() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDtcLuRmEnlistmentSinkImpl).Committed() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDtcLuRmEnlistmentSinkImpl).Forget() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDtcLuRmEnlistmentSinkImpl).Prepare() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDtcLuRmEnlistmentSinkImpl).RequestCommit() } },
            ))
        }
    }
}

private fun abiIDtcLuSubordinateDtc_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDtcLuSubordinateDtc_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDtcLuSubordinateDtc_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDtcLuSubordinateDtc_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDtcLuSubordinateDtc_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDtcLuSubordinateDtc_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDtcLuSubordinateDtc_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDtcLuSubordinateDtc(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Unplug(fConversationLost: Int): Int = checkHresult(abiIDtcLuSubordinateDtc_3(ptr, fConversationLost))
    fun BackedOut(): Int = checkHresult(abiIDtcLuSubordinateDtc_4(ptr))
    fun BackOut(): Int = checkHresult(abiIDtcLuSubordinateDtc_5(ptr))
    fun Committed(): Int = checkHresult(abiIDtcLuSubordinateDtc_6(ptr))
    fun Forget(): Int = checkHresult(abiIDtcLuSubordinateDtc_7(ptr))
    fun Prepare(): Int = checkHresult(abiIDtcLuSubordinateDtc_8(ptr))
    fun RequestCommit(): Int = checkHresult(abiIDtcLuSubordinateDtc_9(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4131e773u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)
    }
}

interface IDtcLuSubordinateDtcImpl {
    fun Unplug(fConversationLost: Int): Int
    fun BackedOut(): Int
    fun BackOut(): Int
    fun Committed(): Int
    fun Forget(): Int
    fun Prepare(): Int
    fun RequestCommit(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4131e773u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4131e773u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcLuSubordinateDtcImpl).Unplug(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDtcLuSubordinateDtcImpl).BackedOut() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDtcLuSubordinateDtcImpl).BackOut() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDtcLuSubordinateDtcImpl).Committed() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDtcLuSubordinateDtcImpl).Forget() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDtcLuSubordinateDtcImpl).Prepare() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDtcLuSubordinateDtcImpl).RequestCommit() } },
            ))
        }
    }
}

private fun abiIDtcLuSubordinateDtcFactory_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: Int, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: UInt, a9: CPointer<*>?, a10: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Int, Int, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3, a4.toInt(), address(a5), address(a6), address(a7), a8.toInt(), address(a9), address(a10))

open class IDtcLuSubordinateDtcFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Create(pucLuPair: CPointer<*>?, cbLuPair: UInt, punkTransactionOuter: CPointer<*>?, isoLevel: Int, isoFlags: UInt, pOptions: CPointer<*>?, ppTransaction: CPointer<*>?, pTransId: CPointer<*>?, cbTransId: UInt, pSubordinateDtcSink: CPointer<*>?, ppSubordinateDtc: CPointer<*>?): Int = checkHresult(abiIDtcLuSubordinateDtcFactory_3(ptr, pucLuPair, cbLuPair, punkTransactionOuter, isoLevel, isoFlags, pOptions, ppTransaction, pTransId, cbTransId, pSubordinateDtcSink, ppSubordinateDtc))
    fun Create(pucLuPair: CValuesRef<*>?, cbLuPair: UInt, punkTransactionOuter: CValuesRef<*>?, isoLevel: Int, isoFlags: UInt, pOptions: CValuesRef<*>?, ppTransaction: CValuesRef<*>?, pTransId: CValuesRef<*>?, cbTransId: UInt, pSubordinateDtcSink: CValuesRef<*>?, ppSubordinateDtc: CValuesRef<*>?): Int = memScoped { Create(pucLuPair?.getPointer(this), cbLuPair, punkTransactionOuter?.getPointer(this), isoLevel, isoFlags, pOptions?.getPointer(this), ppTransaction?.getPointer(this), pTransId?.getPointer(this), cbTransId, pSubordinateDtcSink?.getPointer(this), ppSubordinateDtc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4131e775u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)
    }
}

interface IDtcLuSubordinateDtcFactoryImpl {
    fun Create(pucLuPair: COpaquePointer?, cbLuPair: UInt, punkTransactionOuter: COpaquePointer?, isoLevel: Int, isoFlags: UInt, pOptions: COpaquePointer?, ppTransaction: COpaquePointer?, pTransId: COpaquePointer?, cbTransId: UInt, pSubordinateDtcSink: COpaquePointer?, ppSubordinateDtc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4131e775u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4131e775u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Int, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: UInt, a9: COpaquePointer?, a10: COpaquePointer? -> implemented(self) { (it as IDtcLuSubordinateDtcFactoryImpl).Create(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10) } },
            ))
        }
    }
}

private fun abiIDtcLuSubordinateDtcSink_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDtcLuSubordinateDtcSink_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDtcLuSubordinateDtcSink_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDtcLuSubordinateDtcSink_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDtcLuSubordinateDtcSink_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDtcLuSubordinateDtcSink_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDtcLuSubordinateDtcSink_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDtcLuSubordinateDtcSink_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDtcLuSubordinateDtcSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AckUnplug(): Int = checkHresult(abiIDtcLuSubordinateDtcSink_3(ptr))
    fun TmDown(): Int = checkHresult(abiIDtcLuSubordinateDtcSink_4(ptr))
    fun SessionLost(): Int = checkHresult(abiIDtcLuSubordinateDtcSink_5(ptr))
    fun BackedOut(): Int = checkHresult(abiIDtcLuSubordinateDtcSink_6(ptr))
    fun BackOut(): Int = checkHresult(abiIDtcLuSubordinateDtcSink_7(ptr))
    fun Committed(): Int = checkHresult(abiIDtcLuSubordinateDtcSink_8(ptr))
    fun Forget(): Int = checkHresult(abiIDtcLuSubordinateDtcSink_9(ptr))
    fun RequestCommit(): Int = checkHresult(abiIDtcLuSubordinateDtcSink_10(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4131e774u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)
    }
}

interface IDtcLuSubordinateDtcSinkImpl {
    fun AckUnplug(): Int
    fun TmDown(): Int
    fun SessionLost(): Int
    fun BackedOut(): Int
    fun BackOut(): Int
    fun Committed(): Int
    fun Forget(): Int
    fun RequestCommit(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4131e774u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4131e774u, 0x1aeau, 0x11d0u, 0x944b00a0c905416euL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDtcLuSubordinateDtcSinkImpl).AckUnplug() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDtcLuSubordinateDtcSinkImpl).TmDown() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDtcLuSubordinateDtcSinkImpl).SessionLost() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDtcLuSubordinateDtcSinkImpl).BackedOut() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDtcLuSubordinateDtcSinkImpl).BackOut() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDtcLuSubordinateDtcSinkImpl).Committed() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDtcLuSubordinateDtcSinkImpl).Forget() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDtcLuSubordinateDtcSinkImpl).RequestCommit() } },
            ))
        }
    }
}

private fun abiIDtcNetworkAccessConfig_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDtcNetworkAccessConfig_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDtcNetworkAccessConfig_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDtcNetworkAccessConfig_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDtcNetworkAccessConfig_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDtcNetworkAccessConfig_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDtcNetworkAccessConfig_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDtcNetworkAccessConfig_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDtcNetworkAccessConfig_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDtcNetworkAccessConfig_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDtcNetworkAccessConfig_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDtcNetworkAccessConfig_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDtcNetworkAccessConfig_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDtcNetworkAccessConfig(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetAnyNetworkAccess(pbAnyNetworkAccess: CPointer<*>?): Int = checkHresult(abiIDtcNetworkAccessConfig_3(ptr, pbAnyNetworkAccess))
    fun GetAnyNetworkAccess(pbAnyNetworkAccess: CValuesRef<*>?): Int = memScoped { GetAnyNetworkAccess(pbAnyNetworkAccess?.getPointer(this)) }
    fun SetAnyNetworkAccess(bAnyNetworkAccess: Int): Int = checkHresult(abiIDtcNetworkAccessConfig_4(ptr, bAnyNetworkAccess))
    fun GetNetworkAdministrationAccess(pbNetworkAdministrationAccess: CPointer<*>?): Int = checkHresult(abiIDtcNetworkAccessConfig_5(ptr, pbNetworkAdministrationAccess))
    fun GetNetworkAdministrationAccess(pbNetworkAdministrationAccess: CValuesRef<*>?): Int = memScoped { GetNetworkAdministrationAccess(pbNetworkAdministrationAccess?.getPointer(this)) }
    fun SetNetworkAdministrationAccess(bNetworkAdministrationAccess: Int): Int = checkHresult(abiIDtcNetworkAccessConfig_6(ptr, bNetworkAdministrationAccess))
    fun GetNetworkTransactionAccess(pbNetworkTransactionAccess: CPointer<*>?): Int = checkHresult(abiIDtcNetworkAccessConfig_7(ptr, pbNetworkTransactionAccess))
    fun GetNetworkTransactionAccess(pbNetworkTransactionAccess: CValuesRef<*>?): Int = memScoped { GetNetworkTransactionAccess(pbNetworkTransactionAccess?.getPointer(this)) }
    fun SetNetworkTransactionAccess(bNetworkTransactionAccess: Int): Int = checkHresult(abiIDtcNetworkAccessConfig_8(ptr, bNetworkTransactionAccess))
    fun GetNetworkClientAccess(pbNetworkClientAccess: CPointer<*>?): Int = checkHresult(abiIDtcNetworkAccessConfig_9(ptr, pbNetworkClientAccess))
    fun GetNetworkClientAccess(pbNetworkClientAccess: CValuesRef<*>?): Int = memScoped { GetNetworkClientAccess(pbNetworkClientAccess?.getPointer(this)) }
    fun SetNetworkClientAccess(bNetworkClientAccess: Int): Int = checkHresult(abiIDtcNetworkAccessConfig_10(ptr, bNetworkClientAccess))
    fun GetNetworkTIPAccess(pbNetworkTIPAccess: CPointer<*>?): Int = checkHresult(abiIDtcNetworkAccessConfig_11(ptr, pbNetworkTIPAccess))
    fun GetNetworkTIPAccess(pbNetworkTIPAccess: CValuesRef<*>?): Int = memScoped { GetNetworkTIPAccess(pbNetworkTIPAccess?.getPointer(this)) }
    fun SetNetworkTIPAccess(bNetworkTIPAccess: Int): Int = checkHresult(abiIDtcNetworkAccessConfig_12(ptr, bNetworkTIPAccess))
    fun GetXAAccess(pbXAAccess: CPointer<*>?): Int = checkHresult(abiIDtcNetworkAccessConfig_13(ptr, pbXAAccess))
    fun GetXAAccess(pbXAAccess: CValuesRef<*>?): Int = memScoped { GetXAAccess(pbXAAccess?.getPointer(this)) }
    fun SetXAAccess(bXAAccess: Int): Int = checkHresult(abiIDtcNetworkAccessConfig_14(ptr, bXAAccess))
    fun RestartDtcService(): Int = checkHresult(abiIDtcNetworkAccessConfig_15(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9797c15du, 0xa428u, 0x4291u, 0x87b60995031a678duL)
    }
}

interface IDtcNetworkAccessConfigImpl {
    fun GetAnyNetworkAccess(pbAnyNetworkAccess: COpaquePointer?): Int
    fun SetAnyNetworkAccess(bAnyNetworkAccess: Int): Int
    fun GetNetworkAdministrationAccess(pbNetworkAdministrationAccess: COpaquePointer?): Int
    fun SetNetworkAdministrationAccess(bNetworkAdministrationAccess: Int): Int
    fun GetNetworkTransactionAccess(pbNetworkTransactionAccess: COpaquePointer?): Int
    fun SetNetworkTransactionAccess(bNetworkTransactionAccess: Int): Int
    fun GetNetworkClientAccess(pbNetworkClientAccess: COpaquePointer?): Int
    fun SetNetworkClientAccess(bNetworkClientAccess: Int): Int
    fun GetNetworkTIPAccess(pbNetworkTIPAccess: COpaquePointer?): Int
    fun SetNetworkTIPAccess(bNetworkTIPAccess: Int): Int
    fun GetXAAccess(pbXAAccess: COpaquePointer?): Int
    fun SetXAAccess(bXAAccess: Int): Int
    fun RestartDtcService(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9797c15du, 0xa428u, 0x4291u, 0x87b60995031a678duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9797c15du, 0xa428u, 0x4291u, 0x87b60995031a678duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDtcNetworkAccessConfigImpl).GetAnyNetworkAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcNetworkAccessConfigImpl).SetAnyNetworkAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDtcNetworkAccessConfigImpl).GetNetworkAdministrationAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcNetworkAccessConfigImpl).SetNetworkAdministrationAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDtcNetworkAccessConfigImpl).GetNetworkTransactionAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcNetworkAccessConfigImpl).SetNetworkTransactionAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDtcNetworkAccessConfigImpl).GetNetworkClientAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcNetworkAccessConfigImpl).SetNetworkClientAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDtcNetworkAccessConfigImpl).GetNetworkTIPAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcNetworkAccessConfigImpl).SetNetworkTIPAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDtcNetworkAccessConfigImpl).GetXAAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcNetworkAccessConfigImpl).SetXAAccess(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDtcNetworkAccessConfigImpl).RestartDtcService() } },
            ))
        }
    }
}

private fun abiIDtcNetworkAccessConfig2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDtcNetworkAccessConfig2_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDtcNetworkAccessConfig2_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDtcNetworkAccessConfig2_19(self: COpaquePointer?, a0: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDtcNetworkAccessConfig2_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDtcNetworkAccessConfig2_21(self: COpaquePointer?, a0: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IDtcNetworkAccessConfig2(ptr: COpaquePointer) : IDtcNetworkAccessConfig(ptr) {
    fun GetNetworkInboundAccess(pbInbound: CPointer<*>?): Int = checkHresult(abiIDtcNetworkAccessConfig2_16(ptr, pbInbound))
    fun GetNetworkInboundAccess(pbInbound: CValuesRef<*>?): Int = memScoped { GetNetworkInboundAccess(pbInbound?.getPointer(this)) }
    fun GetNetworkOutboundAccess(pbOutbound: CPointer<*>?): Int = checkHresult(abiIDtcNetworkAccessConfig2_17(ptr, pbOutbound))
    fun GetNetworkOutboundAccess(pbOutbound: CValuesRef<*>?): Int = memScoped { GetNetworkOutboundAccess(pbOutbound?.getPointer(this)) }
    fun SetNetworkInboundAccess(bInbound: Int): Int = checkHresult(abiIDtcNetworkAccessConfig2_18(ptr, bInbound))
    fun SetNetworkOutboundAccess(bOutbound: Int): Int = checkHresult(abiIDtcNetworkAccessConfig2_19(ptr, bOutbound))
    fun GetAuthenticationLevel(pAuthLevel: CPointer<*>?): Int = checkHresult(abiIDtcNetworkAccessConfig2_20(ptr, pAuthLevel))
    fun GetAuthenticationLevel(pAuthLevel: CValuesRef<*>?): Int = memScoped { GetAuthenticationLevel(pAuthLevel?.getPointer(this)) }
    fun SetAuthenticationLevel(AuthLevel: Int): Int = checkHresult(abiIDtcNetworkAccessConfig2_21(ptr, AuthLevel))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7aa013bu, 0xeb7du, 0x4f42u, 0xb41cb2dec09ae034uL)
    }
}

interface IDtcNetworkAccessConfig2Impl : IDtcNetworkAccessConfigImpl {
    fun GetNetworkInboundAccess(pbInbound: COpaquePointer?): Int
    fun GetNetworkOutboundAccess(pbOutbound: COpaquePointer?): Int
    fun SetNetworkInboundAccess(bInbound: Int): Int
    fun SetNetworkOutboundAccess(bOutbound: Int): Int
    fun GetAuthenticationLevel(pAuthLevel: COpaquePointer?): Int
    fun SetAuthenticationLevel(AuthLevel: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7aa013bu, 0xeb7du, 0x4f42u, 0xb41cb2dec09ae034uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa7aa013bu, 0xeb7du, 0x4f42u, 0xb41cb2dec09ae034uL), guidOf(0x9797c15du, 0xa428u, 0x4291u, 0x87b60995031a678duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDtcNetworkAccessConfig2Impl).GetAnyNetworkAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcNetworkAccessConfig2Impl).SetAnyNetworkAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDtcNetworkAccessConfig2Impl).GetNetworkAdministrationAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcNetworkAccessConfig2Impl).SetNetworkAdministrationAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDtcNetworkAccessConfig2Impl).GetNetworkTransactionAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcNetworkAccessConfig2Impl).SetNetworkTransactionAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDtcNetworkAccessConfig2Impl).GetNetworkClientAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcNetworkAccessConfig2Impl).SetNetworkClientAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDtcNetworkAccessConfig2Impl).GetNetworkTIPAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcNetworkAccessConfig2Impl).SetNetworkTIPAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDtcNetworkAccessConfig2Impl).GetXAAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcNetworkAccessConfig2Impl).SetXAAccess(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDtcNetworkAccessConfig2Impl).RestartDtcService() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDtcNetworkAccessConfig2Impl).GetNetworkInboundAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDtcNetworkAccessConfig2Impl).GetNetworkOutboundAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcNetworkAccessConfig2Impl).SetNetworkInboundAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcNetworkAccessConfig2Impl).SetNetworkOutboundAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDtcNetworkAccessConfig2Impl).GetAuthenticationLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcNetworkAccessConfig2Impl).SetAuthenticationLevel(a0) } },
            ))
        }
    }
}

private fun abiIDtcNetworkAccessConfig3_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDtcNetworkAccessConfig3_23(self: COpaquePointer?, a0: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IDtcNetworkAccessConfig3(ptr: COpaquePointer) : IDtcNetworkAccessConfig2(ptr) {
    fun GetLUAccess(pbLUAccess: CPointer<*>?): Int = checkHresult(abiIDtcNetworkAccessConfig3_22(ptr, pbLUAccess))
    fun GetLUAccess(pbLUAccess: CValuesRef<*>?): Int = memScoped { GetLUAccess(pbLUAccess?.getPointer(this)) }
    fun SetLUAccess(bLUAccess: Int): Int = checkHresult(abiIDtcNetworkAccessConfig3_23(ptr, bLUAccess))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76e4b4f3u, 0x2ca5u, 0x466bu, 0x89d5fd218ee75b49uL)
    }
}

interface IDtcNetworkAccessConfig3Impl : IDtcNetworkAccessConfig2Impl {
    fun GetLUAccess(pbLUAccess: COpaquePointer?): Int
    fun SetLUAccess(bLUAccess: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76e4b4f3u, 0x2ca5u, 0x466bu, 0x89d5fd218ee75b49uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x76e4b4f3u, 0x2ca5u, 0x466bu, 0x89d5fd218ee75b49uL), guidOf(0xa7aa013bu, 0xeb7du, 0x4f42u, 0xb41cb2dec09ae034uL), guidOf(0x9797c15du, 0xa428u, 0x4291u, 0x87b60995031a678duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDtcNetworkAccessConfig3Impl).GetAnyNetworkAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcNetworkAccessConfig3Impl).SetAnyNetworkAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDtcNetworkAccessConfig3Impl).GetNetworkAdministrationAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcNetworkAccessConfig3Impl).SetNetworkAdministrationAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDtcNetworkAccessConfig3Impl).GetNetworkTransactionAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcNetworkAccessConfig3Impl).SetNetworkTransactionAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDtcNetworkAccessConfig3Impl).GetNetworkClientAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcNetworkAccessConfig3Impl).SetNetworkClientAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDtcNetworkAccessConfig3Impl).GetNetworkTIPAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcNetworkAccessConfig3Impl).SetNetworkTIPAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDtcNetworkAccessConfig3Impl).GetXAAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcNetworkAccessConfig3Impl).SetXAAccess(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDtcNetworkAccessConfig3Impl).RestartDtcService() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDtcNetworkAccessConfig3Impl).GetNetworkInboundAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDtcNetworkAccessConfig3Impl).GetNetworkOutboundAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcNetworkAccessConfig3Impl).SetNetworkInboundAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcNetworkAccessConfig3Impl).SetNetworkOutboundAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDtcNetworkAccessConfig3Impl).GetAuthenticationLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcNetworkAccessConfig3Impl).SetAuthenticationLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDtcNetworkAccessConfig3Impl).GetLUAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcNetworkAccessConfig3Impl).SetLUAccess(a0) } },
            ))
        }
    }
}

private fun abiIDtcToXaHelper_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDtcToXaHelper_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IDtcToXaHelper(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Close(i_fDoRecovery: Int): Int = checkHresult(abiIDtcToXaHelper_3(ptr, i_fDoRecovery))
    fun TranslateTridToXid(pITransaction: CPointer<*>?, pguidBqual: CPointer<*>?, pXid: CPointer<*>?): Int = checkHresult(abiIDtcToXaHelper_4(ptr, pITransaction, pguidBqual, pXid))
    fun TranslateTridToXid(pITransaction: CValuesRef<*>?, pguidBqual: CValuesRef<*>?, pXid: CValuesRef<*>?): Int = memScoped { TranslateTridToXid(pITransaction?.getPointer(this), pguidBqual?.getPointer(this), pXid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9861611u, 0x304au, 0x11d1u, 0x981300a0c905416euL)
    }
}

interface IDtcToXaHelperImpl {
    fun Close(i_fDoRecovery: Int): Int
    fun TranslateTridToXid(pITransaction: COpaquePointer?, pguidBqual: COpaquePointer?, pXid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9861611u, 0x304au, 0x11d1u, 0x981300a0c905416euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa9861611u, 0x304au, 0x11d1u, 0x981300a0c905416euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDtcToXaHelperImpl).Close(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDtcToXaHelperImpl).TranslateTridToXid(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDtcToXaHelperFactory_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IDtcToXaHelperFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Create(pszDSN: CPointer<*>?, pszClientDllName: CPointer<*>?, pguidRm: CPointer<*>?, ppXaHelper: CPointer<*>?): Int = checkHresult(abiIDtcToXaHelperFactory_3(ptr, pszDSN, pszClientDllName, pguidRm, ppXaHelper))
    fun Create(pszDSN: CValuesRef<*>?, pszClientDllName: CValuesRef<*>?, pguidRm: CValuesRef<*>?, ppXaHelper: CValuesRef<*>?): Int = memScoped { Create(pszDSN?.getPointer(this), pszClientDllName?.getPointer(this), pguidRm?.getPointer(this), ppXaHelper?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9861610u, 0x304au, 0x11d1u, 0x981300a0c905416euL)
    }
}

interface IDtcToXaHelperFactoryImpl {
    fun Create(pszDSN: COpaquePointer?, pszClientDllName: COpaquePointer?, pguidRm: COpaquePointer?, ppXaHelper: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9861610u, 0x304au, 0x11d1u, 0x981300a0c905416euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa9861610u, 0x304au, 0x11d1u, 0x981300a0c905416euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDtcToXaHelperFactoryImpl).Create(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIDtcToXaHelperSinglePipe_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDtcToXaHelperSinglePipe_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIDtcToXaHelperSinglePipe_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIDtcToXaHelperSinglePipe_6(self: COpaquePointer?, a0: UInt, a1: Int): Unit = method(self, 6).toCPointer<CFunction<(Long, Int, Int) -> Unit>>()!!(address(self), a0.toInt(), a1)

open class IDtcToXaHelperSinglePipe(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun XARMCreate(pszDSN: CPointer<*>?, pszClientDll: CPointer<*>?, pdwRMCookie: CPointer<*>?): Int = checkHresult(abiIDtcToXaHelperSinglePipe_3(ptr, pszDSN, pszClientDll, pdwRMCookie))
    fun XARMCreate(pszDSN: CValuesRef<*>?, pszClientDll: CValuesRef<*>?, pdwRMCookie: CValuesRef<*>?): Int = memScoped { XARMCreate(pszDSN?.getPointer(this), pszClientDll?.getPointer(this), pdwRMCookie?.getPointer(this)) }
    fun ConvertTridToXID(pdwITrans: CPointer<*>?, dwRMCookie: UInt, pxid: CPointer<*>?): Int = checkHresult(abiIDtcToXaHelperSinglePipe_4(ptr, pdwITrans, dwRMCookie, pxid))
    fun ConvertTridToXID(pdwITrans: CValuesRef<*>?, dwRMCookie: UInt, pxid: CValuesRef<*>?): Int = memScoped { ConvertTridToXID(pdwITrans?.getPointer(this), dwRMCookie, pxid?.getPointer(this)) }
    fun EnlistWithRM(dwRMCookie: UInt, i_pITransaction: CPointer<*>?, i_pITransRes: CPointer<*>?, o_ppITransEnslitment: CPointer<*>?): Int = checkHresult(abiIDtcToXaHelperSinglePipe_5(ptr, dwRMCookie, i_pITransaction, i_pITransRes, o_ppITransEnslitment))
    fun EnlistWithRM(dwRMCookie: UInt, i_pITransaction: CValuesRef<*>?, i_pITransRes: CValuesRef<*>?, o_ppITransEnslitment: CValuesRef<*>?): Int = memScoped { EnlistWithRM(dwRMCookie, i_pITransaction?.getPointer(this), i_pITransRes?.getPointer(this), o_ppITransEnslitment?.getPointer(this)) }
    fun ReleaseRMCookie(i_dwRMCookie: UInt, i_fNormal: Int): Unit = abiIDtcToXaHelperSinglePipe_6(ptr, i_dwRMCookie, i_fNormal)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x47ed4971u, 0x53b3u, 0x11d1u, 0xbbb900c04fd658f6uL)
    }
}

interface IDtcToXaHelperSinglePipeImpl {
    fun XARMCreate(pszDSN: COpaquePointer?, pszClientDll: COpaquePointer?, pdwRMCookie: COpaquePointer?): Int
    fun ConvertTridToXID(pdwITrans: COpaquePointer?, dwRMCookie: UInt, pxid: COpaquePointer?): Int
    fun EnlistWithRM(dwRMCookie: UInt, i_pITransaction: COpaquePointer?, i_pITransRes: COpaquePointer?, o_ppITransEnslitment: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x47ed4971u, 0x53b3u, 0x11d1u, 0xbbb900c04fd658f6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x47ed4971u, 0x53b3u, 0x11d1u, 0xbbb900c04fd658f6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDtcToXaHelperSinglePipeImpl).XARMCreate(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDtcToXaHelperSinglePipeImpl).ConvertTridToXID(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDtcToXaHelperSinglePipeImpl).EnlistWithRM(a0, a1, a2, a3) } },
                null,
            ))
        }
    }
}

private fun abiIDtcToXaMapper_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDtcToXaMapper_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIDtcToXaMapper_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDtcToXaMapper_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IDtcToXaMapper(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RequestNewResourceManager(pszDSN: CPointer<*>?, pszClientDllName: CPointer<*>?, pdwRMCookie: CPointer<*>?): Int = checkHresult(abiIDtcToXaMapper_3(ptr, pszDSN, pszClientDllName, pdwRMCookie))
    fun RequestNewResourceManager(pszDSN: CValuesRef<*>?, pszClientDllName: CValuesRef<*>?, pdwRMCookie: CValuesRef<*>?): Int = memScoped { RequestNewResourceManager(pszDSN?.getPointer(this), pszClientDllName?.getPointer(this), pdwRMCookie?.getPointer(this)) }
    fun TranslateTridToXid(pdwITransaction: CPointer<*>?, dwRMCookie: UInt, pXid: CPointer<*>?): Int = checkHresult(abiIDtcToXaMapper_4(ptr, pdwITransaction, dwRMCookie, pXid))
    fun TranslateTridToXid(pdwITransaction: CValuesRef<*>?, dwRMCookie: UInt, pXid: CValuesRef<*>?): Int = memScoped { TranslateTridToXid(pdwITransaction?.getPointer(this), dwRMCookie, pXid?.getPointer(this)) }
    fun EnlistResourceManager(dwRMCookie: UInt, pdwITransaction: CPointer<*>?): Int = checkHresult(abiIDtcToXaMapper_5(ptr, dwRMCookie, pdwITransaction))
    fun EnlistResourceManager(dwRMCookie: UInt, pdwITransaction: CValuesRef<*>?): Int = memScoped { EnlistResourceManager(dwRMCookie, pdwITransaction?.getPointer(this)) }
    fun ReleaseResourceManager(dwRMCookie: UInt): Int = checkHresult(abiIDtcToXaMapper_6(ptr, dwRMCookie))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64ffabe0u, 0x7ce9u, 0x11d0u, 0x8ce600c04fdc877euL)
    }
}

interface IDtcToXaMapperImpl {
    fun RequestNewResourceManager(pszDSN: COpaquePointer?, pszClientDllName: COpaquePointer?, pdwRMCookie: COpaquePointer?): Int
    fun TranslateTridToXid(pdwITransaction: COpaquePointer?, dwRMCookie: UInt, pXid: COpaquePointer?): Int
    fun EnlistResourceManager(dwRMCookie: UInt, pdwITransaction: COpaquePointer?): Int
    fun ReleaseResourceManager(dwRMCookie: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64ffabe0u, 0x7ce9u, 0x11d0u, 0x8ce600c04fdc877euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x64ffabe0u, 0x7ce9u, 0x11d0u, 0x8ce600c04fdc877euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDtcToXaMapperImpl).RequestNewResourceManager(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDtcToXaMapperImpl).TranslateTridToXid(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDtcToXaMapperImpl).EnlistResourceManager(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDtcToXaMapperImpl).ReleaseResourceManager(a0) } },
            ))
        }
    }
}

private fun abiIGetDispenser_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IGetDispenser(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDispenser(iid: CPointer<*>?, ppvObject: CPointer<*>?): Int = checkHresult(abiIGetDispenser_3(ptr, iid, ppvObject))
    fun GetDispenser(iid: CValuesRef<*>?, ppvObject: CValuesRef<*>?): Int = memScoped { GetDispenser(iid?.getPointer(this), ppvObject?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc23cc370u, 0x87efu, 0x11ceu, 0x80810080c758527euL)
    }
}

interface IGetDispenserImpl {
    fun GetDispenser(iid: COpaquePointer?, ppvObject: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc23cc370u, 0x87efu, 0x11ceu, 0x80810080c758527euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc23cc370u, 0x87efu, 0x11ceu, 0x80810080c758527euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGetDispenserImpl).GetDispenser(a0, a1) } },
            ))
        }
    }
}

private fun abiIKernelTransaction_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IKernelTransaction(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetHandle(pHandle: CPointer<*>?): Int = checkHresult(abiIKernelTransaction_3(ptr, pHandle))
    fun GetHandle(pHandle: CValuesRef<*>?): Int = memScoped { GetHandle(pHandle?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79427a2bu, 0xf895u, 0x40e0u, 0xbe79b57dc82ed231uL)
    }
}

interface IKernelTransactionImpl {
    fun GetHandle(pHandle: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79427a2bu, 0xf895u, 0x40e0u, 0xbe79b57dc82ed231uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79427a2bu, 0xf895u, 0x40e0u, 0xbe79b57dc82ed231uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IKernelTransactionImpl).GetHandle(a0) } },
            ))
        }
    }
}

private fun abiILastResourceManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiILastResourceManager_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ILastResourceManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun TransactionCommitted(pPrepInfo: CPointer<*>?, cbPrepInfo: UInt): Int = checkHresult(abiILastResourceManager_3(ptr, pPrepInfo, cbPrepInfo))
    fun TransactionCommitted(pPrepInfo: CValuesRef<*>?, cbPrepInfo: UInt): Int = memScoped { TransactionCommitted(pPrepInfo?.getPointer(this), cbPrepInfo) }
    fun RecoveryDone(): Int = checkHresult(abiILastResourceManager_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4d964ad4u, 0x5b33u, 0x11d3u, 0x8a9100c04f79eb6duL)
    }
}

interface ILastResourceManagerImpl {
    fun TransactionCommitted(pPrepInfo: COpaquePointer?, cbPrepInfo: UInt): Int
    fun RecoveryDone(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4d964ad4u, 0x5b33u, 0x11d3u, 0x8a9100c04f79eb6duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4d964ad4u, 0x5b33u, 0x11d3u, 0x8a9100c04f79eb6duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ILastResourceManagerImpl).TransactionCommitted(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ILastResourceManagerImpl).RecoveryDone() } },
            ))
        }
    }
}

private fun abiIPrepareInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrepareInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPrepareInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPrepareInfoSize(pcbPrepInfo: CPointer<*>?): Int = checkHresult(abiIPrepareInfo_3(ptr, pcbPrepInfo))
    fun GetPrepareInfoSize(pcbPrepInfo: CValuesRef<*>?): Int = memScoped { GetPrepareInfoSize(pcbPrepInfo?.getPointer(this)) }
    fun GetPrepareInfo(pPrepInfo: CPointer<*>?): Int = checkHresult(abiIPrepareInfo_4(ptr, pPrepInfo))
    fun GetPrepareInfo(pPrepInfo: CValuesRef<*>?): Int = memScoped { GetPrepareInfo(pPrepInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80c7bfd0u, 0x87eeu, 0x11ceu, 0x80810080c758527euL)
    }
}

interface IPrepareInfoImpl {
    fun GetPrepareInfoSize(pcbPrepInfo: COpaquePointer?): Int
    fun GetPrepareInfo(pPrepInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80c7bfd0u, 0x87eeu, 0x11ceu, 0x80810080c758527euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x80c7bfd0u, 0x87eeu, 0x11ceu, 0x80810080c758527euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrepareInfoImpl).GetPrepareInfoSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrepareInfoImpl).GetPrepareInfo(a0) } },
            ))
        }
    }
}

private fun abiIPrepareInfo2_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrepareInfo2_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IPrepareInfo2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPrepareInfoSize(pcbPrepInfo: CPointer<*>?): Int = checkHresult(abiIPrepareInfo2_3(ptr, pcbPrepInfo))
    fun GetPrepareInfoSize(pcbPrepInfo: CValuesRef<*>?): Int = memScoped { GetPrepareInfoSize(pcbPrepInfo?.getPointer(this)) }
    fun GetPrepareInfo(cbPrepareInfo: UInt, pPrepInfo: CPointer<*>?): Int = checkHresult(abiIPrepareInfo2_4(ptr, cbPrepareInfo, pPrepInfo))
    fun GetPrepareInfo(cbPrepareInfo: UInt, pPrepInfo: CValuesRef<*>?): Int = memScoped { GetPrepareInfo(cbPrepareInfo, pPrepInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5fab2547u, 0x9779u, 0x11d1u, 0xb88600c04fb9618auL)
    }
}

interface IPrepareInfo2Impl {
    fun GetPrepareInfoSize(pcbPrepInfo: COpaquePointer?): Int
    fun GetPrepareInfo(cbPrepareInfo: UInt, pPrepInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5fab2547u, 0x9779u, 0x11d1u, 0xb88600c04fb9618auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5fab2547u, 0x9779u, 0x11d1u, 0xb88600c04fb9618auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrepareInfo2Impl).GetPrepareInfoSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPrepareInfo2Impl).GetPrepareInfo(a0, a1) } },
            ))
        }
    }
}

private fun abiIRMHelper_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRMHelper_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CValue<GUID>): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3), byValue(a4.getPointer(this), sizeOf<GUID>())) }

open class IRMHelper(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RMCount(dwcTotalNumberOfRMs: UInt): Int = checkHresult(abiIRMHelper_3(ptr, dwcTotalNumberOfRMs))
    fun RMInfo(pXa_Switch: CPointer<*>?, fCDeclCallingConv: Int, pszOpenString: CPointer<*>?, pszCloseString: CPointer<*>?, guidRMRecovery: CValue<GUID>): Int = checkHresult(abiIRMHelper_4(ptr, pXa_Switch, fCDeclCallingConv, pszOpenString, pszCloseString, guidRMRecovery))
    fun RMInfo(pXa_Switch: CValuesRef<*>?, fCDeclCallingConv: Int, pszOpenString: CValuesRef<*>?, pszCloseString: CValuesRef<*>?, guidRMRecovery: CValue<GUID>): Int = memScoped { RMInfo(pXa_Switch?.getPointer(this), fCDeclCallingConv, pszOpenString?.getPointer(this), pszCloseString?.getPointer(this), guidRMRecovery) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe793f6d1u, 0xf53du, 0x11cfu, 0xa60d00a0c905416euL)
    }
}

interface IRMHelperImpl {
    fun RMCount(dwcTotalNumberOfRMs: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe793f6d1u, 0xf53du, 0x11cfu, 0xa60d00a0c905416euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe793f6d1u, 0xf53du, 0x11cfu, 0xa60d00a0c905416euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IRMHelperImpl).RMCount(a0) } },
                null,
            ))
        }
    }
}

private fun abiIResourceManager_3_61195(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIResourceManager_4_61196(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiIResourceManager_5_61197(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIResourceManager_6_61198(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IResourceManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Enlist(pTransaction: CPointer<*>?, pRes: CPointer<*>?, pUOW: CPointer<*>?, pisoLevel: CPointer<*>?, ppEnlist: CPointer<*>?): Int = checkHresult(abiIResourceManager_3_61195(ptr, pTransaction, pRes, pUOW, pisoLevel, ppEnlist))
    fun Enlist(pTransaction: CValuesRef<*>?, pRes: CValuesRef<*>?, pUOW: CValuesRef<*>?, pisoLevel: CValuesRef<*>?, ppEnlist: CValuesRef<*>?): Int = memScoped { Enlist(pTransaction?.getPointer(this), pRes?.getPointer(this), pUOW?.getPointer(this), pisoLevel?.getPointer(this), ppEnlist?.getPointer(this)) }
    fun Reenlist(pPrepInfo: CPointer<*>?, cbPrepInfo: UInt, lTimeout: UInt, pXactStat: CPointer<*>?): Int = checkHresult(abiIResourceManager_4_61196(ptr, pPrepInfo, cbPrepInfo, lTimeout, pXactStat))
    fun Reenlist(pPrepInfo: CValuesRef<*>?, cbPrepInfo: UInt, lTimeout: UInt, pXactStat: CValuesRef<*>?): Int = memScoped { Reenlist(pPrepInfo?.getPointer(this), cbPrepInfo, lTimeout, pXactStat?.getPointer(this)) }
    fun ReenlistmentComplete(): Int = checkHresult(abiIResourceManager_5_61197(ptr))
    fun GetDistributedTransactionManager(iid: CPointer<*>?, ppvObject: CPointer<*>?): Int = checkHresult(abiIResourceManager_6_61198(ptr, iid, ppvObject))
    fun GetDistributedTransactionManager(iid: CValuesRef<*>?, ppvObject: CValuesRef<*>?): Int = memScoped { GetDistributedTransactionManager(iid?.getPointer(this), ppvObject?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13741d21u, 0x87ebu, 0x11ceu, 0x80810080c758527euL)
    }
}

interface IResourceManagerImpl {
    fun Enlist(pTransaction: COpaquePointer?, pRes: COpaquePointer?, pUOW: COpaquePointer?, pisoLevel: COpaquePointer?, ppEnlist: COpaquePointer?): Int
    fun Reenlist(pPrepInfo: COpaquePointer?, cbPrepInfo: UInt, lTimeout: UInt, pXactStat: COpaquePointer?): Int
    fun ReenlistmentComplete(): Int
    fun GetDistributedTransactionManager(iid: COpaquePointer?, ppvObject: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13741d21u, 0x87ebu, 0x11ceu, 0x80810080c758527euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x13741d21u, 0x87ebu, 0x11ceu, 0x80810080c758527euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IResourceManagerImpl).Enlist(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IResourceManagerImpl).Reenlist(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IResourceManagerImpl).ReenlistmentComplete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IResourceManagerImpl).GetDistributedTransactionManager(a0, a1) } },
            ))
        }
    }
}

private fun abiIResourceManager2_7_61199(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIResourceManager2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class IResourceManager2(ptr: COpaquePointer) : IResourceManager(ptr) {
    fun Enlist2(pTransaction: CPointer<*>?, pResAsync: CPointer<*>?, pUOW: CPointer<*>?, pisoLevel: CPointer<*>?, pXid: CPointer<*>?, ppEnlist: CPointer<*>?): Int = checkHresult(abiIResourceManager2_7_61199(ptr, pTransaction, pResAsync, pUOW, pisoLevel, pXid, ppEnlist))
    fun Enlist2(pTransaction: CValuesRef<*>?, pResAsync: CValuesRef<*>?, pUOW: CValuesRef<*>?, pisoLevel: CValuesRef<*>?, pXid: CValuesRef<*>?, ppEnlist: CValuesRef<*>?): Int = memScoped { Enlist2(pTransaction?.getPointer(this), pResAsync?.getPointer(this), pUOW?.getPointer(this), pisoLevel?.getPointer(this), pXid?.getPointer(this), ppEnlist?.getPointer(this)) }
    fun Reenlist2(pXid: CPointer<*>?, dwTimeout: UInt, pXactStat: CPointer<*>?): Int = checkHresult(abiIResourceManager2_8(ptr, pXid, dwTimeout, pXactStat))
    fun Reenlist2(pXid: CValuesRef<*>?, dwTimeout: UInt, pXactStat: CValuesRef<*>?): Int = memScoped { Reenlist2(pXid?.getPointer(this), dwTimeout, pXactStat?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd136c69au, 0xf749u, 0x11d1u, 0x8f4700c04f8ee57duL)
    }
}

interface IResourceManager2Impl : IResourceManagerImpl {
    fun Enlist2(pTransaction: COpaquePointer?, pResAsync: COpaquePointer?, pUOW: COpaquePointer?, pisoLevel: COpaquePointer?, pXid: COpaquePointer?, ppEnlist: COpaquePointer?): Int
    fun Reenlist2(pXid: COpaquePointer?, dwTimeout: UInt, pXactStat: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd136c69au, 0xf749u, 0x11d1u, 0x8f4700c04f8ee57duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd136c69au, 0xf749u, 0x11d1u, 0x8f4700c04f8ee57duL), guidOf(0x13741d21u, 0x87ebu, 0x11ceu, 0x80810080c758527euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IResourceManager2Impl).Enlist(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IResourceManager2Impl).Reenlist(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IResourceManager2Impl).ReenlistmentComplete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IResourceManager2Impl).GetDistributedTransactionManager(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IResourceManager2Impl).Enlist2(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IResourceManager2Impl).Reenlist2(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIResourceManagerFactory_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IResourceManagerFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Create(pguidRM: CPointer<*>?, pszRMName: CPointer<*>?, pIResMgrSink: CPointer<*>?, ppResMgr: CPointer<*>?): Int = checkHresult(abiIResourceManagerFactory_3(ptr, pguidRM, pszRMName, pIResMgrSink, ppResMgr))
    fun Create(pguidRM: CValuesRef<*>?, pszRMName: CValuesRef<*>?, pIResMgrSink: CValuesRef<*>?, ppResMgr: CValuesRef<*>?): Int = memScoped { Create(pguidRM?.getPointer(this), pszRMName?.getPointer(this), pIResMgrSink?.getPointer(this), ppResMgr?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13741d20u, 0x87ebu, 0x11ceu, 0x80810080c758527euL)
    }
}

interface IResourceManagerFactoryImpl {
    fun Create(pguidRM: COpaquePointer?, pszRMName: COpaquePointer?, pIResMgrSink: COpaquePointer?, ppResMgr: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13741d20u, 0x87ebu, 0x11ceu, 0x80810080c758527euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x13741d20u, 0x87ebu, 0x11ceu, 0x80810080c758527euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IResourceManagerFactoryImpl).Create(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIResourceManagerFactory2_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

open class IResourceManagerFactory2(ptr: COpaquePointer) : IResourceManagerFactory(ptr) {
    fun CreateEx(pguidRM: CPointer<*>?, pszRMName: CPointer<*>?, pIResMgrSink: CPointer<*>?, riidRequested: CPointer<*>?, ppvResMgr: CPointer<*>?): Int = checkHresult(abiIResourceManagerFactory2_4(ptr, pguidRM, pszRMName, pIResMgrSink, riidRequested, ppvResMgr))
    fun CreateEx(pguidRM: CValuesRef<*>?, pszRMName: CValuesRef<*>?, pIResMgrSink: CValuesRef<*>?, riidRequested: CValuesRef<*>?, ppvResMgr: CValuesRef<*>?): Int = memScoped { CreateEx(pguidRM?.getPointer(this), pszRMName?.getPointer(this), pIResMgrSink?.getPointer(this), riidRequested?.getPointer(this), ppvResMgr?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b369c21u, 0xfbd2u, 0x11d1u, 0x8f4700c04f8ee57duL)
    }
}

interface IResourceManagerFactory2Impl : IResourceManagerFactoryImpl {
    fun CreateEx(pguidRM: COpaquePointer?, pszRMName: COpaquePointer?, pIResMgrSink: COpaquePointer?, riidRequested: COpaquePointer?, ppvResMgr: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b369c21u, 0xfbd2u, 0x11d1u, 0x8f4700c04f8ee57duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6b369c21u, 0xfbd2u, 0x11d1u, 0x8f4700c04f8ee57duL), guidOf(0x13741d20u, 0x87ebu, 0x11ceu, 0x80810080c758527euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IResourceManagerFactory2Impl).Create(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IResourceManagerFactory2Impl).CreateEx(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIResourceManagerRejoinable_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

open class IResourceManagerRejoinable(ptr: COpaquePointer) : IResourceManager2(ptr) {
    fun Rejoin(pPrepInfo: CPointer<*>?, cbPrepInfo: UInt, lTimeout: UInt, pXactStat: CPointer<*>?): Int = checkHresult(abiIResourceManagerRejoinable_9(ptr, pPrepInfo, cbPrepInfo, lTimeout, pXactStat))
    fun Rejoin(pPrepInfo: CValuesRef<*>?, cbPrepInfo: UInt, lTimeout: UInt, pXactStat: CValuesRef<*>?): Int = memScoped { Rejoin(pPrepInfo?.getPointer(this), cbPrepInfo, lTimeout, pXactStat?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f6de620u, 0xb5dfu, 0x4f3eu, 0x9cfac8aebd05172buL)
    }
}

interface IResourceManagerRejoinableImpl : IResourceManager2Impl {
    fun Rejoin(pPrepInfo: COpaquePointer?, cbPrepInfo: UInt, lTimeout: UInt, pXactStat: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f6de620u, 0xb5dfu, 0x4f3eu, 0x9cfac8aebd05172buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6f6de620u, 0xb5dfu, 0x4f3eu, 0x9cfac8aebd05172buL), guidOf(0xd136c69au, 0xf749u, 0x11d1u, 0x8f4700c04f8ee57duL), guidOf(0x13741d21u, 0x87ebu, 0x11ceu, 0x80810080c758527euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IResourceManagerRejoinableImpl).Enlist(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IResourceManagerRejoinableImpl).Reenlist(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IResourceManagerRejoinableImpl).ReenlistmentComplete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IResourceManagerRejoinableImpl).GetDistributedTransactionManager(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IResourceManagerRejoinableImpl).Enlist2(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IResourceManagerRejoinableImpl).Reenlist2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IResourceManagerRejoinableImpl).Rejoin(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIResourceManagerSink_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IResourceManagerSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun TMDown(): Int = checkHresult(abiIResourceManagerSink_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd563181u, 0xdefbu, 0x11ceu, 0xaed100aa0051e2c4uL)
    }
}

interface IResourceManagerSinkImpl {
    fun TMDown(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd563181u, 0xdefbu, 0x11ceu, 0xaed100aa0051e2c4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd563181u, 0xdefbu, 0x11ceu, 0xaed100aa0051e2c4uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IResourceManagerSinkImpl).TMDown() } },
            ))
        }
    }
}

typealias ISOFLAG = Int

const val ISOFLAG_RETAIN_COMMIT_DC: Int = 1

const val ISOFLAG_RETAIN_COMMIT: Int = 2

const val ISOFLAG_RETAIN_COMMIT_NO: Int = 3

const val ISOFLAG_RETAIN_ABORT_DC: Int = 4

const val ISOFLAG_RETAIN_ABORT: Int = 8

const val ISOFLAG_RETAIN_ABORT_NO: Int = 12

const val ISOFLAG_RETAIN_DONTCARE: Int = 5

const val ISOFLAG_RETAIN_BOTH: Int = 10

const val ISOFLAG_RETAIN_NONE: Int = 15

const val ISOFLAG_OPTIMISTIC: Int = 16

const val ISOFLAG_READONLY: Int = 32

typealias ISOLATIONLEVEL = Int

const val ISOLATIONLEVEL_UNSPECIFIED: Int = -1

const val ISOLATIONLEVEL_CHAOS: Int = 16

const val ISOLATIONLEVEL_READUNCOMMITTED: Int = 256

const val ISOLATIONLEVEL_BROWSE: Int = 256

const val ISOLATIONLEVEL_CURSORSTABILITY: Int = 4096

const val ISOLATIONLEVEL_READCOMMITTED: Int = 4096

const val ISOLATIONLEVEL_REPEATABLEREAD: Int = 65536

const val ISOLATIONLEVEL_SERIALIZABLE: Int = 1048576

const val ISOLATIONLEVEL_ISOLATED: Int = 1048576

private fun abiITipHelper_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITipHelper_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITipHelper_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITipHelper(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Pull(i_pszTxUrl: CPointer<*>?, o_ppITransaction: CPointer<*>?): Int = checkHresult(abiITipHelper_3(ptr, i_pszTxUrl, o_ppITransaction))
    fun Pull(i_pszTxUrl: CValuesRef<*>?, o_ppITransaction: CValuesRef<*>?): Int = memScoped { Pull(i_pszTxUrl?.getPointer(this), o_ppITransaction?.getPointer(this)) }
    fun PullAsync(i_pszTxUrl: CPointer<*>?, i_pTipPullSink: CPointer<*>?, o_ppITransaction: CPointer<*>?): Int = checkHresult(abiITipHelper_4(ptr, i_pszTxUrl, i_pTipPullSink, o_ppITransaction))
    fun PullAsync(i_pszTxUrl: CValuesRef<*>?, i_pTipPullSink: CValuesRef<*>?, o_ppITransaction: CValuesRef<*>?): Int = memScoped { PullAsync(i_pszTxUrl?.getPointer(this), i_pTipPullSink?.getPointer(this), o_ppITransaction?.getPointer(this)) }
    fun GetLocalTmUrl(o_ppszLocalTmUrl: CPointer<*>?): Int = checkHresult(abiITipHelper_5(ptr, o_ppszLocalTmUrl))
    fun GetLocalTmUrl(o_ppszLocalTmUrl: CValuesRef<*>?): Int = memScoped { GetLocalTmUrl(o_ppszLocalTmUrl?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x17cf72d1u, 0xbac5u, 0x11d1u, 0xb1bf00c04fc2f3efuL)
    }
}

interface ITipHelperImpl {
    fun Pull(i_pszTxUrl: COpaquePointer?, o_ppITransaction: COpaquePointer?): Int
    fun PullAsync(i_pszTxUrl: COpaquePointer?, i_pTipPullSink: COpaquePointer?, o_ppITransaction: COpaquePointer?): Int
    fun GetLocalTmUrl(o_ppszLocalTmUrl: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x17cf72d1u, 0xbac5u, 0x11d1u, 0xb1bf00c04fc2f3efuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x17cf72d1u, 0xbac5u, 0x11d1u, 0xb1bf00c04fc2f3efuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITipHelperImpl).Pull(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITipHelperImpl).PullAsync(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITipHelperImpl).GetLocalTmUrl(a0) } },
            ))
        }
    }
}

private fun abiITipPullSink_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class ITipPullSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun PullComplete(i_hrPull: Int): Int = checkHresult(abiITipPullSink_3(ptr, i_hrPull))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x17cf72d2u, 0xbac5u, 0x11d1u, 0xb1bf00c04fc2f3efuL)
    }
}

interface ITipPullSinkImpl {
    fun PullComplete(i_hrPull: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x17cf72d2u, 0xbac5u, 0x11d1u, 0xb1bf00c04fc2f3efuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x17cf72d2u, 0xbac5u, 0x11d1u, 0xb1bf00c04fc2f3efuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITipPullSinkImpl).PullComplete(a0) } },
            ))
        }
    }
}

private fun abiITipTransaction_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITipTransaction_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITipTransaction(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Push(i_pszRemoteTmUrl: CPointer<*>?, o_ppszRemoteTxUrl: CPointer<*>?): Int = checkHresult(abiITipTransaction_3(ptr, i_pszRemoteTmUrl, o_ppszRemoteTxUrl))
    fun Push(i_pszRemoteTmUrl: CValuesRef<*>?, o_ppszRemoteTxUrl: CValuesRef<*>?): Int = memScoped { Push(i_pszRemoteTmUrl?.getPointer(this), o_ppszRemoteTxUrl?.getPointer(this)) }
    fun GetTransactionUrl(o_ppszLocalTxUrl: CPointer<*>?): Int = checkHresult(abiITipTransaction_4(ptr, o_ppszLocalTxUrl))
    fun GetTransactionUrl(o_ppszLocalTxUrl: CValuesRef<*>?): Int = memScoped { GetTransactionUrl(o_ppszLocalTxUrl?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x17cf72d0u, 0xbac5u, 0x11d1u, 0xb1bf00c04fc2f3efuL)
    }
}

interface ITipTransactionImpl {
    fun Push(i_pszRemoteTmUrl: COpaquePointer?, o_ppszRemoteTxUrl: COpaquePointer?): Int
    fun GetTransactionUrl(o_ppszLocalTxUrl: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x17cf72d0u, 0xbac5u, 0x11d1u, 0xb1bf00c04fc2f3efuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x17cf72d0u, 0xbac5u, 0x11d1u, 0xb1bf00c04fc2f3efuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITipTransactionImpl).Push(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITipTransactionImpl).GetTransactionUrl(a0) } },
            ))
        }
    }
}

private fun abiITmNodeName_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITmNodeName_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class ITmNodeName(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetNodeNameSize(pcbNodeNameSize: CPointer<*>?): Int = checkHresult(abiITmNodeName_3(ptr, pcbNodeNameSize))
    fun GetNodeNameSize(pcbNodeNameSize: CValuesRef<*>?): Int = memScoped { GetNodeNameSize(pcbNodeNameSize?.getPointer(this)) }
    fun GetNodeName(cbNodeNameBufferSize: UInt, pNodeNameBuffer: CPointer<*>?): Int = checkHresult(abiITmNodeName_4(ptr, cbNodeNameBufferSize, pNodeNameBuffer))
    fun GetNodeName(cbNodeNameBufferSize: UInt, pNodeNameBuffer: CValuesRef<*>?): Int = memScoped { GetNodeName(cbNodeNameBufferSize, pNodeNameBuffer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30274f88u, 0x6ee4u, 0x474eu, 0x9b957807bc9ef8cfuL)
    }
}

interface ITmNodeNameImpl {
    fun GetNodeNameSize(pcbNodeNameSize: COpaquePointer?): Int
    fun GetNodeName(cbNodeNameBufferSize: UInt, pNodeNameBuffer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30274f88u, 0x6ee4u, 0x474eu, 0x9b957807bc9ef8cfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x30274f88u, 0x6ee4u, 0x474eu, 0x9b957807bc9ef8cfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITmNodeNameImpl).GetNodeNameSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITmNodeNameImpl).GetNodeName(a0, a1) } },
            ))
        }
    }
}

private fun abiITransaction_3(self: COpaquePointer?, a0: Int, a1: UInt, a2: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt(), a2.toInt())

private fun abiITransaction_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiITransaction_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITransaction(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Commit(fRetaining: Int, grfTC: UInt, grfRM: UInt): Int = checkHresult(abiITransaction_3(ptr, fRetaining, grfTC, grfRM))
    fun Abort(pboidReason: CPointer<*>?, fRetaining: Int, fAsync: Int): Int = checkHresult(abiITransaction_4(ptr, pboidReason, fRetaining, fAsync))
    fun Abort(pboidReason: CValuesRef<*>?, fRetaining: Int, fAsync: Int): Int = memScoped { Abort(pboidReason?.getPointer(this), fRetaining, fAsync) }
    fun GetTransactionInfo(pinfo: CPointer<*>?): Int = checkHresult(abiITransaction_5(ptr, pinfo))
    fun GetTransactionInfo(pinfo: CValuesRef<*>?): Int = memScoped { GetTransactionInfo(pinfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb15084u, 0xaf41u, 0x11ceu, 0xbd2b204c4f4f5020uL)
    }
}

interface ITransactionImpl {
    fun Commit(fRetaining: Int, grfTC: UInt, grfRM: UInt): Int
    fun Abort(pboidReason: COpaquePointer?, fRetaining: Int, fAsync: Int): Int
    fun GetTransactionInfo(pinfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb15084u, 0xaf41u, 0x11ceu, 0xbd2b204c4f4f5020uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfb15084u, 0xaf41u, 0x11ceu, 0xbd2b204c4f4f5020uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: UInt -> implemented(self) { (it as ITransactionImpl).Commit(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as ITransactionImpl).Abort(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransactionImpl).GetTransactionInfo(a0) } },
            ))
        }
    }
}

private fun abiITransaction2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITransaction2(ptr: COpaquePointer) : ITransactionCloner(ptr) {
    fun GetTransactionInfo2(pinfo: CPointer<*>?): Int = checkHresult(abiITransaction2_7(ptr, pinfo))
    fun GetTransactionInfo2(pinfo: CValuesRef<*>?): Int = memScoped { GetTransactionInfo2(pinfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x34021548u, 0x65u, 0x11d3u, 0xbac100c04f797be2uL)
    }
}

interface ITransaction2Impl : ITransactionClonerImpl {
    fun GetTransactionInfo2(pinfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x34021548u, 0x65u, 0x11d3u, 0xbac100c04f797be2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x34021548u, 0x65u, 0x11d3u, 0xbac100c04f797be2uL), guidOf(0x2656950u, 0x2152u, 0x11d0u, 0x944c00a0c905416euL), guidOf(0xfb15084u, 0xaf41u, 0x11ceu, 0xbd2b204c4f4f5020uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: UInt -> implemented(self) { (it as ITransaction2Impl).Commit(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as ITransaction2Impl).Abort(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransaction2Impl).GetTransactionInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransaction2Impl).CloneWithCommitDisabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransaction2Impl).GetTransactionInfo2(a0) } },
            ))
        }
    }
}

private fun abiITransactionCloner_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITransactionCloner(ptr: COpaquePointer) : ITransaction(ptr) {
    fun CloneWithCommitDisabled(ppITransaction: CPointer<*>?): Int = checkHresult(abiITransactionCloner_6(ptr, ppITransaction))
    fun CloneWithCommitDisabled(ppITransaction: CValuesRef<*>?): Int = memScoped { CloneWithCommitDisabled(ppITransaction?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2656950u, 0x2152u, 0x11d0u, 0x944c00a0c905416euL)
    }
}

interface ITransactionClonerImpl : ITransactionImpl {
    fun CloneWithCommitDisabled(ppITransaction: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2656950u, 0x2152u, 0x11d0u, 0x944c00a0c905416euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2656950u, 0x2152u, 0x11d0u, 0x944c00a0c905416euL), guidOf(0xfb15084u, 0xaf41u, 0x11ceu, 0xbd2b204c4f4f5020uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: UInt -> implemented(self) { (it as ITransactionClonerImpl).Commit(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as ITransactionClonerImpl).Abort(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransactionClonerImpl).GetTransactionInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransactionClonerImpl).CloneWithCommitDisabled(a0) } },
            ))
        }
    }
}

private fun abiITransactionDispenser_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransactionDispenser_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), address(a3), address(a4))

open class ITransactionDispenser(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetOptionsObject(ppOptions: CPointer<*>?): Int = checkHresult(abiITransactionDispenser_3(ptr, ppOptions))
    fun GetOptionsObject(ppOptions: CValuesRef<*>?): Int = memScoped { GetOptionsObject(ppOptions?.getPointer(this)) }
    fun BeginTransaction(punkOuter: CPointer<*>?, isoLevel: Int, isoFlags: UInt, pOptions: CPointer<*>?, ppTransaction: CPointer<*>?): Int = checkHresult(abiITransactionDispenser_4(ptr, punkOuter, isoLevel, isoFlags, pOptions, ppTransaction))
    fun BeginTransaction(punkOuter: CValuesRef<*>?, isoLevel: Int, isoFlags: UInt, pOptions: CValuesRef<*>?, ppTransaction: CValuesRef<*>?): Int = memScoped { BeginTransaction(punkOuter?.getPointer(this), isoLevel, isoFlags, pOptions?.getPointer(this), ppTransaction?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a6ad9e1u, 0x23b9u, 0x11cfu, 0xad6000aa00a74ccduL)
    }
}

interface ITransactionDispenserImpl {
    fun GetOptionsObject(ppOptions: COpaquePointer?): Int
    fun BeginTransaction(punkOuter: COpaquePointer?, isoLevel: Int, isoFlags: UInt, pOptions: COpaquePointer?, ppTransaction: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a6ad9e1u, 0x23b9u, 0x11cfu, 0xad6000aa00a74ccduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3a6ad9e1u, 0x23b9u, 0x11cfu, 0xad6000aa00a74ccduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransactionDispenserImpl).GetOptionsObject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITransactionDispenserImpl).BeginTransaction(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiITransactionEnlistmentAsync_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiITransactionEnlistmentAsync_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITransactionEnlistmentAsync_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class ITransactionEnlistmentAsync(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun PrepareRequestDone(hr: Int, pmk: CPointer<*>?, pboidReason: CPointer<*>?): Int = checkHresult(abiITransactionEnlistmentAsync_3(ptr, hr, pmk, pboidReason))
    fun PrepareRequestDone(hr: Int, pmk: CValuesRef<*>?, pboidReason: CValuesRef<*>?): Int = memScoped { PrepareRequestDone(hr, pmk?.getPointer(this), pboidReason?.getPointer(this)) }
    fun CommitRequestDone(hr: Int): Int = checkHresult(abiITransactionEnlistmentAsync_4(ptr, hr))
    fun AbortRequestDone(hr: Int): Int = checkHresult(abiITransactionEnlistmentAsync_5(ptr, hr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb15081u, 0xaf41u, 0x11ceu, 0xbd2b204c4f4f5020uL)
    }
}

interface ITransactionEnlistmentAsyncImpl {
    fun PrepareRequestDone(hr: Int, pmk: COpaquePointer?, pboidReason: COpaquePointer?): Int
    fun CommitRequestDone(hr: Int): Int
    fun AbortRequestDone(hr: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb15081u, 0xaf41u, 0x11ceu, 0xbd2b204c4f4f5020uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfb15081u, 0xaf41u, 0x11ceu, 0xbd2b204c4f4f5020uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITransactionEnlistmentAsyncImpl).PrepareRequestDone(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITransactionEnlistmentAsyncImpl).CommitRequestDone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITransactionEnlistmentAsyncImpl).AbortRequestDone(a0) } },
            ))
        }
    }
}

private fun abiITransactionExport_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITransactionExport_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

open class ITransactionExport(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Export(punkTransaction: CPointer<*>?, pcbTransactionCookie: CPointer<*>?): Int = checkHresult(abiITransactionExport_3(ptr, punkTransaction, pcbTransactionCookie))
    fun Export(punkTransaction: CValuesRef<*>?, pcbTransactionCookie: CValuesRef<*>?): Int = memScoped { Export(punkTransaction?.getPointer(this), pcbTransactionCookie?.getPointer(this)) }
    fun GetTransactionCookie(punkTransaction: CPointer<*>?, cbTransactionCookie: UInt, rgbTransactionCookie: CPointer<*>?, pcbUsed: CPointer<*>?): Int = checkHresult(abiITransactionExport_4(ptr, punkTransaction, cbTransactionCookie, rgbTransactionCookie, pcbUsed))
    fun GetTransactionCookie(punkTransaction: CValuesRef<*>?, cbTransactionCookie: UInt, rgbTransactionCookie: CValuesRef<*>?, pcbUsed: CValuesRef<*>?): Int = memScoped { GetTransactionCookie(punkTransaction?.getPointer(this), cbTransactionCookie, rgbTransactionCookie?.getPointer(this), pcbUsed?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x141fda5u, 0x8fc0u, 0x11ceu, 0xbd18204c4f4f5020uL)
    }
}

interface ITransactionExportImpl {
    fun Export(punkTransaction: COpaquePointer?, pcbTransactionCookie: COpaquePointer?): Int
    fun GetTransactionCookie(punkTransaction: COpaquePointer?, cbTransactionCookie: UInt, rgbTransactionCookie: COpaquePointer?, pcbUsed: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x141fda5u, 0x8fc0u, 0x11ceu, 0xbd18204c4f4f5020uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x141fda5u, 0x8fc0u, 0x11ceu, 0xbd18204c4f4f5020uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITransactionExportImpl).Export(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITransactionExportImpl).GetTransactionCookie(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiITransactionExportFactory_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransactionExportFactory_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class ITransactionExportFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetRemoteClassId(pclsid: CPointer<*>?): Int = checkHresult(abiITransactionExportFactory_3(ptr, pclsid))
    fun GetRemoteClassId(pclsid: CValuesRef<*>?): Int = memScoped { GetRemoteClassId(pclsid?.getPointer(this)) }
    fun Create(cbWhereabouts: UInt, rgbWhereabouts: CPointer<*>?, ppExport: CPointer<*>?): Int = checkHresult(abiITransactionExportFactory_4(ptr, cbWhereabouts, rgbWhereabouts, ppExport))
    fun Create(cbWhereabouts: UInt, rgbWhereabouts: CValuesRef<*>?, ppExport: CValuesRef<*>?): Int = memScoped { Create(cbWhereabouts, rgbWhereabouts?.getPointer(this), ppExport?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe1cf9b53u, 0x8745u, 0x11ceu, 0xa9ba00aa006c3706uL)
    }
}

interface ITransactionExportFactoryImpl {
    fun GetRemoteClassId(pclsid: COpaquePointer?): Int
    fun Create(cbWhereabouts: UInt, rgbWhereabouts: COpaquePointer?, ppExport: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe1cf9b53u, 0x8745u, 0x11ceu, 0xa9ba00aa006c3706uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe1cf9b53u, 0x8745u, 0x11ceu, 0xa9ba00aa006c3706uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransactionExportFactoryImpl).GetRemoteClassId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITransactionExportFactoryImpl).Create(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiITransactionImport_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

open class ITransactionImport(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Import(cbTransactionCookie: UInt, rgbTransactionCookie: CPointer<*>?, piid: CPointer<*>?, ppvTransaction: CPointer<*>?): Int = checkHresult(abiITransactionImport_3(ptr, cbTransactionCookie, rgbTransactionCookie, piid, ppvTransaction))
    fun Import(cbTransactionCookie: UInt, rgbTransactionCookie: CValuesRef<*>?, piid: CValuesRef<*>?, ppvTransaction: CValuesRef<*>?): Int = memScoped { Import(cbTransactionCookie, rgbTransactionCookie?.getPointer(this), piid?.getPointer(this), ppvTransaction?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe1cf9b5au, 0x8745u, 0x11ceu, 0xa9ba00aa006c3706uL)
    }
}

interface ITransactionImportImpl {
    fun Import(cbTransactionCookie: UInt, rgbTransactionCookie: COpaquePointer?, piid: COpaquePointer?, ppvTransaction: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe1cf9b5au, 0x8745u, 0x11ceu, 0xa9ba00aa006c3706uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe1cf9b5au, 0x8745u, 0x11ceu, 0xa9ba00aa006c3706uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITransactionImportImpl).Import(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiITransactionImportWhereabouts_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransactionImportWhereabouts_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class ITransactionImportWhereabouts(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetWhereaboutsSize(pcbWhereabouts: CPointer<*>?): Int = checkHresult(abiITransactionImportWhereabouts_3(ptr, pcbWhereabouts))
    fun GetWhereaboutsSize(pcbWhereabouts: CValuesRef<*>?): Int = memScoped { GetWhereaboutsSize(pcbWhereabouts?.getPointer(this)) }
    fun GetWhereabouts(cbWhereabouts: UInt, rgbWhereabouts: CPointer<*>?, pcbUsed: CPointer<*>?): Int = checkHresult(abiITransactionImportWhereabouts_4(ptr, cbWhereabouts, rgbWhereabouts, pcbUsed))
    fun GetWhereabouts(cbWhereabouts: UInt, rgbWhereabouts: CValuesRef<*>?, pcbUsed: CValuesRef<*>?): Int = memScoped { GetWhereabouts(cbWhereabouts, rgbWhereabouts?.getPointer(this), pcbUsed?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x141fda4u, 0x8fc0u, 0x11ceu, 0xbd18204c4f4f5020uL)
    }
}

interface ITransactionImportWhereaboutsImpl {
    fun GetWhereaboutsSize(pcbWhereabouts: COpaquePointer?): Int
    fun GetWhereabouts(cbWhereabouts: UInt, rgbWhereabouts: COpaquePointer?, pcbUsed: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x141fda4u, 0x8fc0u, 0x11ceu, 0xbd18204c4f4f5020uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x141fda4u, 0x8fc0u, 0x11ceu, 0xbd18204c4f4f5020uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransactionImportWhereaboutsImpl).GetWhereaboutsSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITransactionImportWhereaboutsImpl).GetWhereabouts(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiITransactionLastEnlistmentAsync_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class ITransactionLastEnlistmentAsync(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun TransactionOutcome(XactStat: Int, pboidReason: CPointer<*>?): Int = checkHresult(abiITransactionLastEnlistmentAsync_3(ptr, XactStat, pboidReason))
    fun TransactionOutcome(XactStat: Int, pboidReason: CValuesRef<*>?): Int = memScoped { TransactionOutcome(XactStat, pboidReason?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc82bd533u, 0x5b30u, 0x11d3u, 0x8a9100c04f79eb6duL)
    }
}

interface ITransactionLastEnlistmentAsyncImpl {
    fun TransactionOutcome(XactStat: Int, pboidReason: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc82bd533u, 0x5b30u, 0x11d3u, 0x8a9100c04f79eb6duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc82bd533u, 0x5b30u, 0x11d3u, 0x8a9100c04f79eb6duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITransactionLastEnlistmentAsyncImpl).TransactionOutcome(a0, a1) } },
            ))
        }
    }
}

private fun abiITransactionLastResourceAsync_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITransactionLastResourceAsync_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITransactionLastResourceAsync(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun DelegateCommit(grfRM: UInt): Int = checkHresult(abiITransactionLastResourceAsync_3(ptr, grfRM))
    fun ForgetRequest(pNewUOW: CPointer<*>?): Int = checkHresult(abiITransactionLastResourceAsync_4(ptr, pNewUOW))
    fun ForgetRequest(pNewUOW: CValuesRef<*>?): Int = memScoped { ForgetRequest(pNewUOW?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc82bd532u, 0x5b30u, 0x11d3u, 0x8a9100c04f79eb6duL)
    }
}

interface ITransactionLastResourceAsyncImpl {
    fun DelegateCommit(grfRM: UInt): Int
    fun ForgetRequest(pNewUOW: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc82bd532u, 0x5b30u, 0x11d3u, 0x8a9100c04f79eb6duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc82bd532u, 0x5b30u, 0x11d3u, 0x8a9100c04f79eb6duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITransactionLastResourceAsyncImpl).DelegateCommit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransactionLastResourceAsyncImpl).ForgetRequest(a0) } },
            ))
        }
    }
}

private fun abiITransactionOptions_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransactionOptions_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITransactionOptions(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetOptions(pOptions: CPointer<*>?): Int = checkHresult(abiITransactionOptions_3(ptr, pOptions))
    fun SetOptions(pOptions: CValuesRef<*>?): Int = memScoped { SetOptions(pOptions?.getPointer(this)) }
    fun GetOptions(pOptions: CPointer<*>?): Int = checkHresult(abiITransactionOptions_4(ptr, pOptions))
    fun GetOptions(pOptions: CValuesRef<*>?): Int = memScoped { GetOptions(pOptions?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a6ad9e0u, 0x23b9u, 0x11cfu, 0xad6000aa00a74ccduL)
    }
}

interface ITransactionOptionsImpl {
    fun SetOptions(pOptions: COpaquePointer?): Int
    fun GetOptions(pOptions: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a6ad9e0u, 0x23b9u, 0x11cfu, 0xad6000aa00a74ccduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3a6ad9e0u, 0x23b9u, 0x11cfu, 0xad6000aa00a74ccduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransactionOptionsImpl).SetOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransactionOptionsImpl).GetOptions(a0) } },
            ))
        }
    }
}

private fun abiITransactionOutcomeEvents_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0, address(a1), a2)

private fun abiITransactionOutcomeEvents_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3)

private fun abiITransactionOutcomeEvents_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2)

private fun abiITransactionOutcomeEvents_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ITransactionOutcomeEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Committed(fRetaining: Int, pNewUOW: CPointer<*>?, hr: Int): Int = checkHresult(abiITransactionOutcomeEvents_3(ptr, fRetaining, pNewUOW, hr))
    fun Committed(fRetaining: Int, pNewUOW: CValuesRef<*>?, hr: Int): Int = memScoped { Committed(fRetaining, pNewUOW?.getPointer(this), hr) }
    fun Aborted(pboidReason: CPointer<*>?, fRetaining: Int, pNewUOW: CPointer<*>?, hr: Int): Int = checkHresult(abiITransactionOutcomeEvents_4(ptr, pboidReason, fRetaining, pNewUOW, hr))
    fun Aborted(pboidReason: CValuesRef<*>?, fRetaining: Int, pNewUOW: CValuesRef<*>?, hr: Int): Int = memScoped { Aborted(pboidReason?.getPointer(this), fRetaining, pNewUOW?.getPointer(this), hr) }
    fun HeuristicDecision(dwDecision: UInt, pboidReason: CPointer<*>?, hr: Int): Int = checkHresult(abiITransactionOutcomeEvents_5(ptr, dwDecision, pboidReason, hr))
    fun HeuristicDecision(dwDecision: UInt, pboidReason: CValuesRef<*>?, hr: Int): Int = memScoped { HeuristicDecision(dwDecision, pboidReason?.getPointer(this), hr) }
    fun Indoubt(): Int = checkHresult(abiITransactionOutcomeEvents_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a6ad9e2u, 0x23b9u, 0x11cfu, 0xad6000aa00a74ccduL)
    }
}

interface ITransactionOutcomeEventsImpl {
    fun Committed(fRetaining: Int, pNewUOW: COpaquePointer?, hr: Int): Int
    fun Aborted(pboidReason: COpaquePointer?, fRetaining: Int, pNewUOW: COpaquePointer?, hr: Int): Int
    fun HeuristicDecision(dwDecision: UInt, pboidReason: COpaquePointer?, hr: Int): Int
    fun Indoubt(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a6ad9e2u, 0x23b9u, 0x11cfu, 0xad6000aa00a74ccduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3a6ad9e2u, 0x23b9u, 0x11cfu, 0xad6000aa00a74ccduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ITransactionOutcomeEventsImpl).Committed(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as ITransactionOutcomeEventsImpl).Aborted(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ITransactionOutcomeEventsImpl).HeuristicDecision(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITransactionOutcomeEventsImpl).Indoubt() } },
            ))
        }
    }
}

private fun abiITransactionPhase0EnlistmentAsync_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITransactionPhase0EnlistmentAsync_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITransactionPhase0EnlistmentAsync_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITransactionPhase0EnlistmentAsync_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITransactionPhase0EnlistmentAsync_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITransactionPhase0EnlistmentAsync(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Enable(): Int = checkHresult(abiITransactionPhase0EnlistmentAsync_3(ptr))
    fun WaitForEnlistment(): Int = checkHresult(abiITransactionPhase0EnlistmentAsync_4(ptr))
    fun Phase0Done(): Int = checkHresult(abiITransactionPhase0EnlistmentAsync_5(ptr))
    fun Unenlist(): Int = checkHresult(abiITransactionPhase0EnlistmentAsync_6(ptr))
    fun GetTransaction(ppITransaction: CPointer<*>?): Int = checkHresult(abiITransactionPhase0EnlistmentAsync_7(ptr, ppITransaction))
    fun GetTransaction(ppITransaction: CValuesRef<*>?): Int = memScoped { GetTransaction(ppITransaction?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x82dc88e1u, 0xa954u, 0x11d1u, 0x8f8800600895e7d5uL)
    }
}

interface ITransactionPhase0EnlistmentAsyncImpl {
    fun Enable(): Int
    fun WaitForEnlistment(): Int
    fun Phase0Done(): Int
    fun Unenlist(): Int
    fun GetTransaction(ppITransaction: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x82dc88e1u, 0xa954u, 0x11d1u, 0x8f8800600895e7d5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x82dc88e1u, 0xa954u, 0x11d1u, 0x8f8800600895e7d5uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITransactionPhase0EnlistmentAsyncImpl).Enable() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITransactionPhase0EnlistmentAsyncImpl).WaitForEnlistment() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITransactionPhase0EnlistmentAsyncImpl).Phase0Done() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITransactionPhase0EnlistmentAsyncImpl).Unenlist() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransactionPhase0EnlistmentAsyncImpl).GetTransaction(a0) } },
            ))
        }
    }
}

private fun abiITransactionPhase0Factory_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ITransactionPhase0Factory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Create(pPhase0Notify: CPointer<*>?, ppPhase0Enlistment: CPointer<*>?): Int = checkHresult(abiITransactionPhase0Factory_3(ptr, pPhase0Notify, ppPhase0Enlistment))
    fun Create(pPhase0Notify: CValuesRef<*>?, ppPhase0Enlistment: CValuesRef<*>?): Int = memScoped { Create(pPhase0Notify?.getPointer(this), ppPhase0Enlistment?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x82dc88e0u, 0xa954u, 0x11d1u, 0x8f8800600895e7d5uL)
    }
}

interface ITransactionPhase0FactoryImpl {
    fun Create(pPhase0Notify: COpaquePointer?, ppPhase0Enlistment: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x82dc88e0u, 0xa954u, 0x11d1u, 0x8f8800600895e7d5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x82dc88e0u, 0xa954u, 0x11d1u, 0x8f8800600895e7d5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITransactionPhase0FactoryImpl).Create(a0, a1) } },
            ))
        }
    }
}

private fun abiITransactionPhase0NotifyAsync_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITransactionPhase0NotifyAsync_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class ITransactionPhase0NotifyAsync(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Phase0Request(fAbortingHint: Int): Int = checkHresult(abiITransactionPhase0NotifyAsync_3(ptr, fAbortingHint))
    fun EnlistCompleted(status: Int): Int = checkHresult(abiITransactionPhase0NotifyAsync_4(ptr, status))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef081809u, 0xc76u, 0x11d2u, 0x87a600c04f990f34uL)
    }
}

interface ITransactionPhase0NotifyAsyncImpl {
    fun Phase0Request(fAbortingHint: Int): Int
    fun EnlistCompleted(status: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef081809u, 0xc76u, 0x11d2u, 0x87a600c04f990f34uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xef081809u, 0xc76u, 0x11d2u, 0x87a600c04f990f34uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITransactionPhase0NotifyAsyncImpl).Phase0Request(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITransactionPhase0NotifyAsyncImpl).EnlistCompleted(a0) } },
            ))
        }
    }
}

private fun abiITransactionReceiver_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiITransactionReceiver_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransactionReceiver_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiITransactionReceiver_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ITransactionReceiver(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun UnmarshalPropagationToken(cbToken: UInt, rgbToken: CPointer<*>?, ppTransaction: CPointer<*>?): Int = checkHresult(abiITransactionReceiver_3(ptr, cbToken, rgbToken, ppTransaction))
    fun UnmarshalPropagationToken(cbToken: UInt, rgbToken: CValuesRef<*>?, ppTransaction: CValuesRef<*>?): Int = memScoped { UnmarshalPropagationToken(cbToken, rgbToken?.getPointer(this), ppTransaction?.getPointer(this)) }
    fun GetReturnTokenSize(pcbReturnToken: CPointer<*>?): Int = checkHresult(abiITransactionReceiver_4(ptr, pcbReturnToken))
    fun GetReturnTokenSize(pcbReturnToken: CValuesRef<*>?): Int = memScoped { GetReturnTokenSize(pcbReturnToken?.getPointer(this)) }
    fun MarshalReturnToken(cbReturnToken: UInt, rgbReturnToken: CPointer<*>?, pcbUsed: CPointer<*>?): Int = checkHresult(abiITransactionReceiver_5(ptr, cbReturnToken, rgbReturnToken, pcbUsed))
    fun MarshalReturnToken(cbReturnToken: UInt, rgbReturnToken: CValuesRef<*>?, pcbUsed: CValuesRef<*>?): Int = memScoped { MarshalReturnToken(cbReturnToken, rgbReturnToken?.getPointer(this), pcbUsed?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiITransactionReceiver_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59313e03u, 0xb36cu, 0x11cfu, 0xa53900aa006887c3uL)
    }
}

interface ITransactionReceiverImpl {
    fun UnmarshalPropagationToken(cbToken: UInt, rgbToken: COpaquePointer?, ppTransaction: COpaquePointer?): Int
    fun GetReturnTokenSize(pcbReturnToken: COpaquePointer?): Int
    fun MarshalReturnToken(cbReturnToken: UInt, rgbReturnToken: COpaquePointer?, pcbUsed: COpaquePointer?): Int
    fun Reset(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59313e03u, 0xb36cu, 0x11cfu, 0xa53900aa006887c3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x59313e03u, 0xb36cu, 0x11cfu, 0xa53900aa006887c3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITransactionReceiverImpl).UnmarshalPropagationToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransactionReceiverImpl).GetReturnTokenSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITransactionReceiverImpl).MarshalReturnToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITransactionReceiverImpl).Reset() } },
            ))
        }
    }
}

private fun abiITransactionReceiverFactory_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITransactionReceiverFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Create(ppReceiver: CPointer<*>?): Int = checkHresult(abiITransactionReceiverFactory_3(ptr, ppReceiver))
    fun Create(ppReceiver: CValuesRef<*>?): Int = memScoped { Create(ppReceiver?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59313e02u, 0xb36cu, 0x11cfu, 0xa53900aa006887c3uL)
    }
}

interface ITransactionReceiverFactoryImpl {
    fun Create(ppReceiver: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59313e02u, 0xb36cu, 0x11cfu, 0xa53900aa006887c3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x59313e02u, 0xb36cu, 0x11cfu, 0xa53900aa006887c3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransactionReceiverFactoryImpl).Create(a0) } },
            ))
        }
    }
}

private fun abiITransactionResource_3(self: COpaquePointer?, a0: Int, a1: UInt, a2: Int, a3: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt(), a2, a3)

private fun abiITransactionResource_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITransactionResource_5(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiITransactionResource_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ITransactionResource(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun PrepareRequest(fRetaining: Int, grfRM: UInt, fWantMoniker: Int, fSinglePhase: Int): Int = checkHresult(abiITransactionResource_3(ptr, fRetaining, grfRM, fWantMoniker, fSinglePhase))
    fun CommitRequest(grfRM: UInt, pNewUOW: CPointer<*>?): Int = checkHresult(abiITransactionResource_4(ptr, grfRM, pNewUOW))
    fun CommitRequest(grfRM: UInt, pNewUOW: CValuesRef<*>?): Int = memScoped { CommitRequest(grfRM, pNewUOW?.getPointer(this)) }
    fun AbortRequest(pboidReason: CPointer<*>?, fRetaining: Int, pNewUOW: CPointer<*>?): Int = checkHresult(abiITransactionResource_5(ptr, pboidReason, fRetaining, pNewUOW))
    fun AbortRequest(pboidReason: CValuesRef<*>?, fRetaining: Int, pNewUOW: CValuesRef<*>?): Int = memScoped { AbortRequest(pboidReason?.getPointer(this), fRetaining, pNewUOW?.getPointer(this)) }
    fun TMDown(): Int = checkHresult(abiITransactionResource_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee5ff7b3u, 0x4572u, 0x11d0u, 0x945200a0c905416euL)
    }
}

interface ITransactionResourceImpl {
    fun PrepareRequest(fRetaining: Int, grfRM: UInt, fWantMoniker: Int, fSinglePhase: Int): Int
    fun CommitRequest(grfRM: UInt, pNewUOW: COpaquePointer?): Int
    fun AbortRequest(pboidReason: COpaquePointer?, fRetaining: Int, pNewUOW: COpaquePointer?): Int
    fun TMDown(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee5ff7b3u, 0x4572u, 0x11d0u, 0x945200a0c905416euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xee5ff7b3u, 0x4572u, 0x11d0u, 0x945200a0c905416euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: Int, a3: Int -> implemented(self) { (it as ITransactionResourceImpl).PrepareRequest(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITransactionResourceImpl).CommitRequest(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITransactionResourceImpl).AbortRequest(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITransactionResourceImpl).TMDown() } },
            ))
        }
    }
}

private fun abiITransactionResourceAsync_3(self: COpaquePointer?, a0: Int, a1: UInt, a2: Int, a3: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt(), a2, a3)

private fun abiITransactionResourceAsync_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITransactionResourceAsync_5(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiITransactionResourceAsync_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ITransactionResourceAsync(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun PrepareRequest(fRetaining: Int, grfRM: UInt, fWantMoniker: Int, fSinglePhase: Int): Int = checkHresult(abiITransactionResourceAsync_3(ptr, fRetaining, grfRM, fWantMoniker, fSinglePhase))
    fun CommitRequest(grfRM: UInt, pNewUOW: CPointer<*>?): Int = checkHresult(abiITransactionResourceAsync_4(ptr, grfRM, pNewUOW))
    fun CommitRequest(grfRM: UInt, pNewUOW: CValuesRef<*>?): Int = memScoped { CommitRequest(grfRM, pNewUOW?.getPointer(this)) }
    fun AbortRequest(pboidReason: CPointer<*>?, fRetaining: Int, pNewUOW: CPointer<*>?): Int = checkHresult(abiITransactionResourceAsync_5(ptr, pboidReason, fRetaining, pNewUOW))
    fun AbortRequest(pboidReason: CValuesRef<*>?, fRetaining: Int, pNewUOW: CValuesRef<*>?): Int = memScoped { AbortRequest(pboidReason?.getPointer(this), fRetaining, pNewUOW?.getPointer(this)) }
    fun TMDown(): Int = checkHresult(abiITransactionResourceAsync_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69e971f0u, 0x23ceu, 0x11cfu, 0xad6000aa00a74ccduL)
    }
}

interface ITransactionResourceAsyncImpl {
    fun PrepareRequest(fRetaining: Int, grfRM: UInt, fWantMoniker: Int, fSinglePhase: Int): Int
    fun CommitRequest(grfRM: UInt, pNewUOW: COpaquePointer?): Int
    fun AbortRequest(pboidReason: COpaquePointer?, fRetaining: Int, pNewUOW: COpaquePointer?): Int
    fun TMDown(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69e971f0u, 0x23ceu, 0x11cfu, 0xad6000aa00a74ccduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x69e971f0u, 0x23ceu, 0x11cfu, 0xad6000aa00a74ccduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: Int, a3: Int -> implemented(self) { (it as ITransactionResourceAsyncImpl).PrepareRequest(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITransactionResourceAsyncImpl).CommitRequest(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITransactionResourceAsyncImpl).AbortRequest(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITransactionResourceAsyncImpl).TMDown() } },
            ))
        }
    }
}

private fun abiITransactionTransmitter_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransactionTransmitter_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransactionTransmitter_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiITransactionTransmitter_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITransactionTransmitter_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ITransactionTransmitter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Set(pTransaction: CPointer<*>?): Int = checkHresult(abiITransactionTransmitter_3(ptr, pTransaction))
    fun Set(pTransaction: CValuesRef<*>?): Int = memScoped { Set(pTransaction?.getPointer(this)) }
    fun GetPropagationTokenSize(pcbToken: CPointer<*>?): Int = checkHresult(abiITransactionTransmitter_4(ptr, pcbToken))
    fun GetPropagationTokenSize(pcbToken: CValuesRef<*>?): Int = memScoped { GetPropagationTokenSize(pcbToken?.getPointer(this)) }
    fun MarshalPropagationToken(cbToken: UInt, rgbToken: CPointer<*>?, pcbUsed: CPointer<*>?): Int = checkHresult(abiITransactionTransmitter_5(ptr, cbToken, rgbToken, pcbUsed))
    fun MarshalPropagationToken(cbToken: UInt, rgbToken: CValuesRef<*>?, pcbUsed: CValuesRef<*>?): Int = memScoped { MarshalPropagationToken(cbToken, rgbToken?.getPointer(this), pcbUsed?.getPointer(this)) }
    fun UnmarshalReturnToken(cbReturnToken: UInt, rgbReturnToken: CPointer<*>?): Int = checkHresult(abiITransactionTransmitter_6(ptr, cbReturnToken, rgbReturnToken))
    fun UnmarshalReturnToken(cbReturnToken: UInt, rgbReturnToken: CValuesRef<*>?): Int = memScoped { UnmarshalReturnToken(cbReturnToken, rgbReturnToken?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiITransactionTransmitter_7(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59313e01u, 0xb36cu, 0x11cfu, 0xa53900aa006887c3uL)
    }
}

interface ITransactionTransmitterImpl {
    fun Set(pTransaction: COpaquePointer?): Int
    fun GetPropagationTokenSize(pcbToken: COpaquePointer?): Int
    fun MarshalPropagationToken(cbToken: UInt, rgbToken: COpaquePointer?, pcbUsed: COpaquePointer?): Int
    fun UnmarshalReturnToken(cbReturnToken: UInt, rgbReturnToken: COpaquePointer?): Int
    fun Reset(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59313e01u, 0xb36cu, 0x11cfu, 0xa53900aa006887c3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x59313e01u, 0xb36cu, 0x11cfu, 0xa53900aa006887c3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransactionTransmitterImpl).Set(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransactionTransmitterImpl).GetPropagationTokenSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITransactionTransmitterImpl).MarshalPropagationToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITransactionTransmitterImpl).UnmarshalReturnToken(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITransactionTransmitterImpl).Reset() } },
            ))
        }
    }
}

private fun abiITransactionTransmitterFactory_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITransactionTransmitterFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Create(ppTransmitter: CPointer<*>?): Int = checkHresult(abiITransactionTransmitterFactory_3(ptr, ppTransmitter))
    fun Create(ppTransmitter: CValuesRef<*>?): Int = memScoped { Create(ppTransmitter?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59313e00u, 0xb36cu, 0x11cfu, 0xa53900aa006887c3uL)
    }
}

interface ITransactionTransmitterFactoryImpl {
    fun Create(ppTransmitter: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59313e00u, 0xb36cu, 0x11cfu, 0xa53900aa006887c3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x59313e00u, 0xb36cu, 0x11cfu, 0xa53900aa006887c3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransactionTransmitterFactoryImpl).Create(a0) } },
            ))
        }
    }
}

private fun abiITransactionVoterBallotAsync2_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class ITransactionVoterBallotAsync2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun VoteRequestDone(hr: Int, pboidReason: CPointer<*>?): Int = checkHresult(abiITransactionVoterBallotAsync2_3(ptr, hr, pboidReason))
    fun VoteRequestDone(hr: Int, pboidReason: CValuesRef<*>?): Int = memScoped { VoteRequestDone(hr, pboidReason?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5433376cu, 0x414du, 0x11d3u, 0xb20600c04fc2f3efuL)
    }
}

interface ITransactionVoterBallotAsync2Impl {
    fun VoteRequestDone(hr: Int, pboidReason: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5433376cu, 0x414du, 0x11d3u, 0xb20600c04fc2f3efuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5433376cu, 0x414du, 0x11d3u, 0xb20600c04fc2f3efuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITransactionVoterBallotAsync2Impl).VoteRequestDone(a0, a1) } },
            ))
        }
    }
}

private fun abiITransactionVoterFactory2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class ITransactionVoterFactory2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Create(pTransaction: CPointer<*>?, pVoterNotify: CPointer<*>?, ppVoterBallot: CPointer<*>?): Int = checkHresult(abiITransactionVoterFactory2_3(ptr, pTransaction, pVoterNotify, ppVoterBallot))
    fun Create(pTransaction: CValuesRef<*>?, pVoterNotify: CValuesRef<*>?, ppVoterBallot: CValuesRef<*>?): Int = memScoped { Create(pTransaction?.getPointer(this), pVoterNotify?.getPointer(this), ppVoterBallot?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5433376au, 0x414du, 0x11d3u, 0xb20600c04fc2f3efuL)
    }
}

interface ITransactionVoterFactory2Impl {
    fun Create(pTransaction: COpaquePointer?, pVoterNotify: COpaquePointer?, ppVoterBallot: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5433376au, 0x414du, 0x11d3u, 0xb20600c04fc2f3efuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5433376au, 0x414du, 0x11d3u, 0xb20600c04fc2f3efuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITransactionVoterFactory2Impl).Create(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiITransactionVoterNotifyAsync2_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ITransactionVoterNotifyAsync2(ptr: COpaquePointer) : ITransactionOutcomeEvents(ptr) {
    fun VoteRequest(): Int = checkHresult(abiITransactionVoterNotifyAsync2_7(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5433376bu, 0x414du, 0x11d3u, 0xb20600c04fc2f3efuL)
    }
}

interface ITransactionVoterNotifyAsync2Impl : ITransactionOutcomeEventsImpl {
    fun VoteRequest(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5433376bu, 0x414du, 0x11d3u, 0xb20600c04fc2f3efuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5433376bu, 0x414du, 0x11d3u, 0xb20600c04fc2f3efuL), guidOf(0x3a6ad9e2u, 0x23b9u, 0x11cfu, 0xad6000aa00a74ccduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ITransactionVoterNotifyAsync2Impl).Committed(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as ITransactionVoterNotifyAsync2Impl).Aborted(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ITransactionVoterNotifyAsync2Impl).HeuristicDecision(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITransactionVoterNotifyAsync2Impl).Indoubt() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITransactionVoterNotifyAsync2Impl).VoteRequest() } },
            ))
        }
    }
}

private fun abiIXAConfig_3(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIXAConfig_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IXAConfig(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(clsidHelperDll: CValue<GUID>): Int = checkHresult(abiIXAConfig_3(ptr, clsidHelperDll))
    fun Terminate(): Int = checkHresult(abiIXAConfig_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8a6e3a1u, 0x9a8cu, 0x11cfu, 0xa30800a0c905416euL)
    }
}

interface IXAConfigImpl {
    fun Terminate(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8a6e3a1u, 0x9a8cu, 0x11cfu, 0xa30800a0c905416euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc8a6e3a1u, 0x9a8cu, 0x11cfu, 0xa30800a0c905416euL)), listOf(
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXAConfigImpl).Terminate() } },
            ))
        }
    }
}

private fun abiIXAObtainRMInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXAObtainRMInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ObtainRMInfo(pIRMHelper: CPointer<*>?): Int = checkHresult(abiIXAObtainRMInfo_3(ptr, pIRMHelper))
    fun ObtainRMInfo(pIRMHelper: CValuesRef<*>?): Int = memScoped { ObtainRMInfo(pIRMHelper?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe793f6d2u, 0xf53du, 0x11cfu, 0xa60d00a0c905416euL)
    }
}

interface IXAObtainRMInfoImpl {
    fun ObtainRMInfo(pIRMHelper: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe793f6d2u, 0xf53du, 0x11cfu, 0xa60d00a0c905416euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe793f6d2u, 0xf53du, 0x11cfu, 0xa60d00a0c905416euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXAObtainRMInfoImpl).ObtainRMInfo(a0) } },
            ))
        }
    }
}

private fun abiIXATransLookup_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXATransLookup(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Lookup(ppTransaction: CPointer<*>?): Int = checkHresult(abiIXATransLookup_3(ptr, ppTransaction))
    fun Lookup(ppTransaction: CValuesRef<*>?): Int = memScoped { Lookup(ppTransaction?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf3b1f131u, 0xeedau, 0x11ceu, 0xaed400aa0051e2c4uL)
    }
}

interface IXATransLookupImpl {
    fun Lookup(ppTransaction: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf3b1f131u, 0xeedau, 0x11ceu, 0xaed400aa0051e2c4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf3b1f131u, 0xeedau, 0x11ceu, 0xaed400aa0051e2c4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXATransLookupImpl).Lookup(a0) } },
            ))
        }
    }
}

private fun abiIXATransLookup2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IXATransLookup2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Lookup(pXID: CPointer<*>?, ppTransaction: CPointer<*>?): Int = checkHresult(abiIXATransLookup2_3(ptr, pXID, ppTransaction))
    fun Lookup(pXID: CValuesRef<*>?, ppTransaction: CValuesRef<*>?): Int = memScoped { Lookup(pXID?.getPointer(this), ppTransaction?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbf193c85u, 0xd1au, 0x4290u, 0xb88fd2cb8873d1e7uL)
    }
}

interface IXATransLookup2Impl {
    fun Lookup(pXID: COpaquePointer?, ppTransaction: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbf193c85u, 0xd1au, 0x4290u, 0xb88fd2cb8873d1e7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbf193c85u, 0xd1au, 0x4290u, 0xb88fd2cb8873d1e7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXATransLookup2Impl).Lookup(a0, a1) } },
            ))
        }
    }
}

class OLE_TM_CONFIG_PARAMS_V1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwcConcurrencyHint: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class OLE_TM_CONFIG_PARAMS_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwcConcurrencyHint: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var applicationType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val clusterResourceId: GUID get() = memberAt(12L)
}

class PROXY_CONFIG_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 2)

    var wcThreadsMax: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
}

typealias TX_MISC_CONSTANTS = Int

const val MAX_TRAN_DESC: Int = 40

typealias XACTCONST = Int

const val XACTCONST_TIMEOUTINFINITE: Int = 0

typealias XACTHEURISTIC = Int

const val XACTHEURISTIC_ABORT: Int = 1

const val XACTHEURISTIC_COMMIT: Int = 2

const val XACTHEURISTIC_DAMAGE: Int = 3

const val XACTHEURISTIC_DANGER: Int = 4

class XACTOPT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    var ulTimeout: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val szDescription: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

typealias XACTRM = Int

const val XACTRM_OPTIMISTICLASTWINS: Int = 1

const val XACTRM_NOREADONLYPREPARES: Int = 2

typealias XACTSTAT = Int

const val XACTSTAT_NONE: Int = 0

const val XACTSTAT_OPENNORMAL: Int = 1

const val XACTSTAT_OPENREFUSED: Int = 2

const val XACTSTAT_PREPARING: Int = 4

const val XACTSTAT_PREPARED: Int = 8

const val XACTSTAT_PREPARERETAINING: Int = 16

const val XACTSTAT_PREPARERETAINED: Int = 32

const val XACTSTAT_COMMITTING: Int = 64

const val XACTSTAT_COMMITRETAINING: Int = 128

const val XACTSTAT_ABORTING: Int = 256

const val XACTSTAT_ABORTED: Int = 512

const val XACTSTAT_COMMITTED: Int = 1024

const val XACTSTAT_HEURISTIC_ABORT: Int = 2048

const val XACTSTAT_HEURISTIC_COMMIT: Int = 4096

const val XACTSTAT_HEURISTIC_DAMAGE: Int = 8192

const val XACTSTAT_HEURISTIC_DANGER: Int = 16384

const val XACTSTAT_FORCED_ABORT: Int = 32768

const val XACTSTAT_FORCED_COMMIT: Int = 65536

const val XACTSTAT_INDOUBT: Int = 131072

const val XACTSTAT_CLOSED: Int = 262144

const val XACTSTAT_OPEN: Int = 3

const val XACTSTAT_NOTPREPARED: Int = 524227

const val XACTSTAT_ALL: Int = 524287

class XACTSTATS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var cOpen: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cCommitting: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cCommitted: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cAborting: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var cAborted: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cInDoubt: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var cHeuristicDecision: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val timeTransactionsUp: platform.windows.FILETIME get() = memberAt(28L)
}

typealias XACTTC = Int

const val XACTTC_NONE: Int = 0

const val XACTTC_SYNC_PHASEONE: Int = 1

const val XACTTC_SYNC_PHASETWO: Int = 2

const val XACTTC_SYNC: Int = 2

const val XACTTC_ASYNC_PHASEONE: Int = 4

const val XACTTC_ASYNC: Int = 4

class XACTTRANSINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    val uow: BOID get() = memberAt(0L)
    var isoLevel: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var isoFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var grfTCSupported: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var grfRMSupported: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var grfTCSupportedRetaining: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var grfRMSupportedRetaining: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

typealias XACT_DTC_CONSTANTS = Int

const val XACT_E_CONNECTION_REQUEST_DENIED: Int = -2147168000

const val XACT_E_TOOMANY_ENLISTMENTS: Int = -2147167999

const val XACT_E_DUPLICATE_GUID: Int = -2147167998

const val XACT_E_NOTSINGLEPHASE: Int = -2147167997

const val XACT_E_RECOVERYALREADYDONE: Int = -2147167996

const val XACT_E_PROTOCOL: Int = -2147167995

const val XACT_E_RM_FAILURE: Int = -2147167994

const val XACT_E_RECOVERY_FAILED: Int = -2147167993

const val XACT_E_LU_NOT_FOUND: Int = -2147167992

const val XACT_E_DUPLICATE_LU: Int = -2147167991

const val XACT_E_LU_NOT_CONNECTED: Int = -2147167990

const val XACT_E_DUPLICATE_TRANSID: Int = -2147167989

const val XACT_E_LU_BUSY: Int = -2147167988

const val XACT_E_LU_NO_RECOVERY_PROCESS: Int = -2147167987

const val XACT_E_LU_DOWN: Int = -2147167986

const val XACT_E_LU_RECOVERING: Int = -2147167985

const val XACT_E_LU_RECOVERY_MISMATCH: Int = -2147167984

const val XACT_E_RM_UNAVAILABLE: Int = -2147167983

const val XACT_E_LRMRECOVERYALREADYDONE: Int = -2147167982

const val XACT_E_NOLASTRESOURCEINTERFACE: Int = -2147167981

const val XACT_S_NONOTIFY: Int = 315648

const val XACT_OK_NONOTIFY: Int = 315649

const val dwUSER_MS_SQLSERVER: Int = 65535

class XID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(140, 4)

    var formatID: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var gtrid_length: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var bqual_length: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val data: CPointer<ByteVar> get() = arrayMemberAt(12L)
}

class xa_switch_t(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    val name: CPointer<ByteVar> get() = arrayMemberAt(0L)
    var flags: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var version: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var xa_open_entry: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var xa_close_entry: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var xa_start_entry: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
    var xa_end_entry: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
    var xa_rollback_entry: Long
        get() = memberAt<LongVar>(72L).value
        set(value) {
            memberAt<LongVar>(72L).value = value
        }
    var xa_prepare_entry: Long
        get() = memberAt<LongVar>(80L).value
        set(value) {
            memberAt<LongVar>(80L).value = value
        }
    var xa_commit_entry: Long
        get() = memberAt<LongVar>(88L).value
        set(value) {
            memberAt<LongVar>(88L).value = value
        }
    var xa_recover_entry: Long
        get() = memberAt<LongVar>(96L).value
        set(value) {
            memberAt<LongVar>(96L).value = value
        }
    var xa_forget_entry: Long
        get() = memberAt<LongVar>(104L).value
        set(value) {
            memberAt<LongVar>(104L).value = value
        }
    var xa_complete_entry: Long
        get() = memberAt<LongVar>(112L).value
        set(value) {
            memberAt<LongVar>(112L).value = value
        }
}

