@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.networkmanagement.networkdiagnosticsframework

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(16)

typealias ATTRIBUTE_TYPE = Int

const val AT_INVALID: Int = 0

const val AT_BOOLEAN: Int = 1

const val AT_INT8: Int = 2

const val AT_UINT8: Int = 3

const val AT_INT16: Int = 4

const val AT_UINT16: Int = 5

const val AT_INT32: Int = 6

const val AT_UINT32: Int = 7

const val AT_INT64: Int = 8

const val AT_UINT64: Int = 9

const val AT_STRING: Int = 10

const val AT_GUID: Int = 11

const val AT_LIFE_TIME: Int = 12

const val AT_SOCKADDR: Int = 13

const val AT_OCTET_STRING: Int = 14

const val NDF_ERROR_START: UInt = 0xf900u

const val NDF_E_LENGTH_EXCEEDED: Int = -2146895616

const val NDF_E_NOHELPERCLASS: Int = -2146895615

const val NDF_E_CANCELLED: Int = -2146895614

const val NDF_E_DISABLED: Int = -2146895612

const val NDF_E_BAD_PARAM: Int = -2146895611

const val NDF_E_VALIDATION: Int = -2146895610

const val NDF_E_UNKNOWN: Int = -2146895609

const val NDF_E_PROBLEM_PRESENT: Int = -2146895608

const val RF_WORKAROUND: UInt = 0x20000000u

const val RF_USER_ACTION: UInt = 0x10000000u

const val RF_USER_CONFIRMATION: UInt = 0x8000000u

const val RF_INFORMATION_ONLY: UInt = 0x2000000u

const val RF_UI_ONLY: UInt = 0x1000000u

const val RF_SHOW_EVENTS: UInt = 0x800000u

const val RF_VALIDATE_HELPTOPIC: UInt = 0x400000u

const val RF_REPRO: UInt = 0x200000u

const val RF_CONTACT_ADMIN: UInt = 0x20000u

const val RF_RESERVED: UInt = 0x40000000u

const val RF_RESERVED_CA: UInt = 0x80000000u

const val RF_RESERVED_LNI: UInt = 0x10000u

const val RCF_ISLEAF: UInt = 0x1u

const val RCF_ISCONFIRMED: UInt = 0x2u

const val RCF_ISTHIRDPARTY: UInt = 0x4u

const val DF_IMPERSONATION: UInt = 0x80000000u

const val DF_TRACELESS: UInt = 0x40000000u

const val NDF_INBOUND_FLAG_EDGETRAVERSAL: UInt = 0x1u

const val NDF_INBOUND_FLAG_HEALTHCHECK: UInt = 0x2u

const val NDF_ADD_CAPTURE_TRACE: UInt = 0x1u

const val NDF_APPLY_INCLUSION_LIST_FILTER: UInt = 0x2u

fun NdfCreateIncident(helperClassName: CPointer<*>?, celt: UInt, attributes: CPointer<*>?, handle: CPointer<*>?): Int = proc(procs, 0, "NDFAPI.dll", "NdfCreateIncident").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(helperClassName), celt.toInt(), address(attributes), address(handle))

fun NdfCreateIncident(helperClassName: CValuesRef<*>?, celt: UInt, attributes: CValuesRef<*>?, handle: CValuesRef<*>?): Int = memScoped { NdfCreateIncident(helperClassName?.getPointer(this), celt, attributes?.getPointer(this), handle?.getPointer(this)) }

fun NdfCreateWinSockIncident(sock: ULong, host: CPointer<*>?, port: UShort, appId: CPointer<*>?, userId: CPointer<*>?, handle: CPointer<*>?): Int = proc(procs, 1, "NDFAPI.dll", "NdfCreateWinSockIncident").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(sock.toLong(), address(host), port.toInt(), address(appId), address(userId), address(handle))

fun NdfCreateWinSockIncident(sock: ULong, host: CValuesRef<*>?, port: UShort, appId: CValuesRef<*>?, userId: CValuesRef<*>?, handle: CValuesRef<*>?): Int = memScoped { NdfCreateWinSockIncident(sock, host?.getPointer(this), port, appId?.getPointer(this), userId?.getPointer(this), handle?.getPointer(this)) }

fun NdfCreateWebIncident(url: CPointer<*>?, handle: CPointer<*>?): Int = proc(procs, 2, "NDFAPI.dll", "NdfCreateWebIncident").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(url), address(handle))

fun NdfCreateWebIncident(url: CValuesRef<*>?, handle: CValuesRef<*>?): Int = memScoped { NdfCreateWebIncident(url?.getPointer(this), handle?.getPointer(this)) }

fun NdfCreateWebIncidentEx(url: CPointer<*>?, useWinHTTP: Int, moduleName: CPointer<*>?, handle: CPointer<*>?): Int = proc(procs, 3, "NDFAPI.dll", "NdfCreateWebIncidentEx").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(url), useWinHTTP, address(moduleName), address(handle))

fun NdfCreateWebIncidentEx(url: CValuesRef<*>?, useWinHTTP: Int, moduleName: CValuesRef<*>?, handle: CValuesRef<*>?): Int = memScoped { NdfCreateWebIncidentEx(url?.getPointer(this), useWinHTTP, moduleName?.getPointer(this), handle?.getPointer(this)) }

fun NdfCreateSharingIncident(UNCPath: CPointer<*>?, handle: CPointer<*>?): Int = proc(procs, 4, "NDFAPI.dll", "NdfCreateSharingIncident").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(UNCPath), address(handle))

fun NdfCreateSharingIncident(UNCPath: CValuesRef<*>?, handle: CValuesRef<*>?): Int = memScoped { NdfCreateSharingIncident(UNCPath?.getPointer(this), handle?.getPointer(this)) }

fun NdfCreateDNSIncident(hostname: CPointer<*>?, queryType: UShort, handle: CPointer<*>?): Int = proc(procs, 5, "NDFAPI.dll", "NdfCreateDNSIncident").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hostname), queryType.toInt(), address(handle))

fun NdfCreateDNSIncident(hostname: CValuesRef<*>?, queryType: UShort, handle: CValuesRef<*>?): Int = memScoped { NdfCreateDNSIncident(hostname?.getPointer(this), queryType, handle?.getPointer(this)) }

fun NdfCreateConnectivityIncident(handle: CPointer<*>?): Int = proc(procs, 6, "NDFAPI.dll", "NdfCreateConnectivityIncident").toCPointer<CFunction<(Long) -> Int>>()!!(address(handle))

fun NdfCreateConnectivityIncident(handle: CValuesRef<*>?): Int = memScoped { NdfCreateConnectivityIncident(handle?.getPointer(this)) }

fun NdfCreateNetConnectionIncident(handle: CPointer<*>?, id: CValue<GUID>): Int = memScoped { proc(procs, 7, "NDFAPI.dll", "NdfCreateNetConnectionIncident").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(handle), byValue(id.getPointer(this), sizeOf<GUID>())) }

fun NdfCreateNetConnectionIncident(handle: CValuesRef<*>?, id: CValue<GUID>): Int = memScoped { NdfCreateNetConnectionIncident(handle?.getPointer(this), id) }

fun NdfCreatePnrpIncident(cloudname: CPointer<*>?, peername: CPointer<*>?, diagnosePublish: Int, appId: CPointer<*>?, handle: CPointer<*>?): Int = proc(procs, 8, "NDFAPI.dll", "NdfCreatePnrpIncident").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(cloudname), address(peername), diagnosePublish, address(appId), address(handle))

fun NdfCreatePnrpIncident(cloudname: CValuesRef<*>?, peername: CValuesRef<*>?, diagnosePublish: Int, appId: CValuesRef<*>?, handle: CValuesRef<*>?): Int = memScoped { NdfCreatePnrpIncident(cloudname?.getPointer(this), peername?.getPointer(this), diagnosePublish, appId?.getPointer(this), handle?.getPointer(this)) }

fun NdfCreateGroupingIncident(CloudName: CPointer<*>?, GroupName: CPointer<*>?, Identity: CPointer<*>?, Invitation: CPointer<*>?, Addresses: CPointer<*>?, appId: CPointer<*>?, handle: CPointer<*>?): Int = proc(procs, 9, "NDFAPI.dll", "NdfCreateGroupingIncident").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(CloudName), address(GroupName), address(Identity), address(Invitation), address(Addresses), address(appId), address(handle))

fun NdfCreateGroupingIncident(CloudName: CValuesRef<*>?, GroupName: CValuesRef<*>?, Identity: CValuesRef<*>?, Invitation: CValuesRef<*>?, Addresses: CValuesRef<*>?, appId: CValuesRef<*>?, handle: CValuesRef<*>?): Int = memScoped { NdfCreateGroupingIncident(CloudName?.getPointer(this), GroupName?.getPointer(this), Identity?.getPointer(this), Invitation?.getPointer(this), Addresses?.getPointer(this), appId?.getPointer(this), handle?.getPointer(this)) }

fun NdfExecuteDiagnosis(handle: CPointer<*>?, hwnd: CPointer<*>?): Int = proc(procs, 10, "NDFAPI.dll", "NdfExecuteDiagnosis").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(handle), address(hwnd))

fun NdfExecuteDiagnosis(handle: CValuesRef<*>?, hwnd: CValuesRef<*>?): Int = memScoped { NdfExecuteDiagnosis(handle?.getPointer(this), hwnd?.getPointer(this)) }

fun NdfCloseIncident(handle: CPointer<*>?): Int = proc(procs, 11, "NDFAPI.dll", "NdfCloseIncident").toCPointer<CFunction<(Long) -> Int>>()!!(address(handle))

fun NdfCloseIncident(handle: CValuesRef<*>?): Int = memScoped { NdfCloseIncident(handle?.getPointer(this)) }

fun NdfDiagnoseIncident(Handle: CPointer<*>?, RootCauseCount: CPointer<*>?, RootCauses: CPointer<*>?, dwWait: UInt, dwFlags: UInt): Int = proc(procs, 12, "NDFAPI.dll", "NdfDiagnoseIncident").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(Handle), address(RootCauseCount), address(RootCauses), dwWait.toInt(), dwFlags.toInt())

fun NdfDiagnoseIncident(Handle: CValuesRef<*>?, RootCauseCount: CValuesRef<*>?, RootCauses: CValuesRef<*>?, dwWait: UInt, dwFlags: UInt): Int = memScoped { NdfDiagnoseIncident(Handle?.getPointer(this), RootCauseCount?.getPointer(this), RootCauses?.getPointer(this), dwWait, dwFlags) }

fun NdfRepairIncident(Handle: CPointer<*>?, RepairEx: CPointer<*>?, dwWait: UInt): Int = proc(procs, 13, "NDFAPI.dll", "NdfRepairIncident").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(Handle), address(RepairEx), dwWait.toInt())

fun NdfRepairIncident(Handle: CValuesRef<*>?, RepairEx: CValuesRef<*>?, dwWait: UInt): Int = memScoped { NdfRepairIncident(Handle?.getPointer(this), RepairEx?.getPointer(this), dwWait) }

fun NdfCancelIncident(Handle: CPointer<*>?): Int = proc(procs, 14, "NDFAPI.dll", "NdfCancelIncident").toCPointer<CFunction<(Long) -> Int>>()!!(address(Handle))

fun NdfCancelIncident(Handle: CValuesRef<*>?): Int = memScoped { NdfCancelIncident(Handle?.getPointer(this)) }

fun NdfGetTraceFile(Handle: CPointer<*>?, TraceFileLocation: CPointer<*>?): Int = proc(procs, 15, "NDFAPI.dll", "NdfGetTraceFile").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Handle), address(TraceFileLocation))

fun NdfGetTraceFile(Handle: CValuesRef<*>?, TraceFileLocation: CValuesRef<*>?): Int = memScoped { NdfGetTraceFile(Handle?.getPointer(this), TraceFileLocation?.getPointer(this)) }

typealias DIAGNOSIS_STATUS = Int

const val DS_NOT_IMPLEMENTED: Int = 0

const val DS_CONFIRMED: Int = 1

const val DS_REJECTED: Int = 2

const val DS_INDETERMINATE: Int = 3

const val DS_DEFERRED: Int = 4

const val DS_PASSTHROUGH: Int = 5

class DIAG_SOCKADDR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 2)

    var family: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val data: CPointer<ByteVar> get() = arrayMemberAt(2L)
}

class DiagnosticsInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cost: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class HELPER_ATTRIBUTE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(128, 8)

        var Boolean: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var Char: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        var Byte: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        var Short: Short
            get() = memberAt<ShortVar>(0L).value
            set(value) {
                memberAt<ShortVar>(0L).value = value
            }
        var Word: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        var Int: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var DWord: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var Int64: Long
            get() = memberAt<LongVar>(0L).value
            set(value) {
                memberAt<LongVar>(0L).value = value
            }
        var UInt64: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var PWStr: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        val Guid: GUID get() = memberAt(0L)
        val LifeTime: LIFE_TIME get() = memberAt(0L)
        val Address: DIAG_SOCKADDR get() = memberAt(0L)
        val OctetString: OCTET_STRING get() = memberAt(0L)
    }

    var pwszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var type: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(16L)
}

class HYPOTHESIS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pwszClassName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pwszDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var celt: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var rgAttributes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class HelperAttributeInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pwszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var type: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class HypothesisResult(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val hypothesis: HYPOTHESIS get() = memberAt(0L)
    var pathStatus: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

private fun abiINetDiagExtensibleHelper_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

open class INetDiagExtensibleHelper(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ResolveAttributes(celt: UInt, rgKeyAttributes: CPointer<*>?, pcelt: CPointer<*>?, prgMatchValues: CPointer<*>?): Int = checkHresult(abiINetDiagExtensibleHelper_3(ptr, celt, rgKeyAttributes, pcelt, prgMatchValues))
    fun ResolveAttributes(celt: UInt, rgKeyAttributes: CValuesRef<*>?, pcelt: CValuesRef<*>?, prgMatchValues: CValuesRef<*>?): Int = memScoped { ResolveAttributes(celt, rgKeyAttributes?.getPointer(this), pcelt?.getPointer(this), prgMatchValues?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0b35748u, 0xebf5u, 0x11d8u, 0xbbe9505054503030uL)
    }
}

interface INetDiagExtensibleHelperImpl {
    fun ResolveAttributes(celt: UInt, rgKeyAttributes: COpaquePointer?, pcelt: COpaquePointer?, prgMatchValues: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0b35748u, 0xebf5u, 0x11d8u, 0xbbe9505054503030uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc0b35748u, 0xebf5u, 0x11d8u, 0xbbe9505054503030uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as INetDiagExtensibleHelperImpl).ResolveAttributes(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiINetDiagHelper_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiINetDiagHelper_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetDiagHelper_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINetDiagHelper_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiINetDiagHelper_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiINetDiagHelper_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINetDiagHelper_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINetDiagHelper_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINetDiagHelper_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINetDiagHelper_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiINetDiagHelper_13(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiINetDiagHelper_14(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiINetDiagHelper_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetDiagHelper_16(self: COpaquePointer?, a0: CValue<LIFE_TIME>): Int = memScoped { method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<LIFE_TIME>())) }

private fun abiINetDiagHelper_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetDiagHelper_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINetDiagHelper_19(self: COpaquePointer?): Int = method(self, 19).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiINetDiagHelper_20(self: COpaquePointer?): Int = method(self, 20).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class INetDiagHelper(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(celt: UInt, rgAttributes: CPointer<*>?): Int = checkHresult(abiINetDiagHelper_3(ptr, celt, rgAttributes))
    fun Initialize(celt: UInt, rgAttributes: CValuesRef<*>?): Int = memScoped { Initialize(celt, rgAttributes?.getPointer(this)) }
    fun GetDiagnosticsInfo(ppInfo: CPointer<*>?): Int = checkHresult(abiINetDiagHelper_4(ptr, ppInfo))
    fun GetDiagnosticsInfo(ppInfo: CValuesRef<*>?): Int = memScoped { GetDiagnosticsInfo(ppInfo?.getPointer(this)) }
    fun GetKeyAttributes(pcelt: CPointer<*>?, pprgAttributes: CPointer<*>?): Int = checkHresult(abiINetDiagHelper_5(ptr, pcelt, pprgAttributes))
    fun GetKeyAttributes(pcelt: CValuesRef<*>?, pprgAttributes: CValuesRef<*>?): Int = memScoped { GetKeyAttributes(pcelt?.getPointer(this), pprgAttributes?.getPointer(this)) }
    fun LowHealth(pwszInstanceDescription: CPointer<*>?, ppwszDescription: CPointer<*>?, pDeferredTime: CPointer<*>?, pStatus: CPointer<*>?): Int = checkHresult(abiINetDiagHelper_6(ptr, pwszInstanceDescription, ppwszDescription, pDeferredTime, pStatus))
    fun LowHealth(pwszInstanceDescription: CValuesRef<*>?, ppwszDescription: CValuesRef<*>?, pDeferredTime: CValuesRef<*>?, pStatus: CValuesRef<*>?): Int = memScoped { LowHealth(pwszInstanceDescription?.getPointer(this), ppwszDescription?.getPointer(this), pDeferredTime?.getPointer(this), pStatus?.getPointer(this)) }
    fun HighUtilization(pwszInstanceDescription: CPointer<*>?, ppwszDescription: CPointer<*>?, pDeferredTime: CPointer<*>?, pStatus: CPointer<*>?): Int = checkHresult(abiINetDiagHelper_7(ptr, pwszInstanceDescription, ppwszDescription, pDeferredTime, pStatus))
    fun HighUtilization(pwszInstanceDescription: CValuesRef<*>?, ppwszDescription: CValuesRef<*>?, pDeferredTime: CValuesRef<*>?, pStatus: CValuesRef<*>?): Int = memScoped { HighUtilization(pwszInstanceDescription?.getPointer(this), ppwszDescription?.getPointer(this), pDeferredTime?.getPointer(this), pStatus?.getPointer(this)) }
    fun GetLowerHypotheses(pcelt: CPointer<*>?, pprgHypotheses: CPointer<*>?): Int = checkHresult(abiINetDiagHelper_8(ptr, pcelt, pprgHypotheses))
    fun GetLowerHypotheses(pcelt: CValuesRef<*>?, pprgHypotheses: CValuesRef<*>?): Int = memScoped { GetLowerHypotheses(pcelt?.getPointer(this), pprgHypotheses?.getPointer(this)) }
    fun GetDownStreamHypotheses(pcelt: CPointer<*>?, pprgHypotheses: CPointer<*>?): Int = checkHresult(abiINetDiagHelper_9(ptr, pcelt, pprgHypotheses))
    fun GetDownStreamHypotheses(pcelt: CValuesRef<*>?, pprgHypotheses: CValuesRef<*>?): Int = memScoped { GetDownStreamHypotheses(pcelt?.getPointer(this), pprgHypotheses?.getPointer(this)) }
    fun GetHigherHypotheses(pcelt: CPointer<*>?, pprgHypotheses: CPointer<*>?): Int = checkHresult(abiINetDiagHelper_10(ptr, pcelt, pprgHypotheses))
    fun GetHigherHypotheses(pcelt: CValuesRef<*>?, pprgHypotheses: CValuesRef<*>?): Int = memScoped { GetHigherHypotheses(pcelt?.getPointer(this), pprgHypotheses?.getPointer(this)) }
    fun GetUpStreamHypotheses(pcelt: CPointer<*>?, pprgHypotheses: CPointer<*>?): Int = checkHresult(abiINetDiagHelper_11(ptr, pcelt, pprgHypotheses))
    fun GetUpStreamHypotheses(pcelt: CValuesRef<*>?, pprgHypotheses: CValuesRef<*>?): Int = memScoped { GetUpStreamHypotheses(pcelt?.getPointer(this), pprgHypotheses?.getPointer(this)) }
    fun Repair(pInfo: CPointer<*>?, pDeferredTime: CPointer<*>?, pStatus: CPointer<*>?): Int = checkHresult(abiINetDiagHelper_12(ptr, pInfo, pDeferredTime, pStatus))
    fun Repair(pInfo: CValuesRef<*>?, pDeferredTime: CValuesRef<*>?, pStatus: CValuesRef<*>?): Int = memScoped { Repair(pInfo?.getPointer(this), pDeferredTime?.getPointer(this), pStatus?.getPointer(this)) }
    fun Validate(problem: Int, pDeferredTime: CPointer<*>?, pStatus: CPointer<*>?): Int = checkHresult(abiINetDiagHelper_13(ptr, problem, pDeferredTime, pStatus))
    fun Validate(problem: Int, pDeferredTime: CValuesRef<*>?, pStatus: CValuesRef<*>?): Int = memScoped { Validate(problem, pDeferredTime?.getPointer(this), pStatus?.getPointer(this)) }
    fun GetRepairInfo(problem: Int, pcelt: CPointer<*>?, ppInfo: CPointer<*>?): Int = checkHresult(abiINetDiagHelper_14(ptr, problem, pcelt, ppInfo))
    fun GetRepairInfo(problem: Int, pcelt: CValuesRef<*>?, ppInfo: CValuesRef<*>?): Int = memScoped { GetRepairInfo(problem, pcelt?.getPointer(this), ppInfo?.getPointer(this)) }
    fun GetLifeTime(pLifeTime: CPointer<*>?): Int = checkHresult(abiINetDiagHelper_15(ptr, pLifeTime))
    fun GetLifeTime(pLifeTime: CValuesRef<*>?): Int = memScoped { GetLifeTime(pLifeTime?.getPointer(this)) }
    fun SetLifeTime(lifeTime: CValue<LIFE_TIME>): Int = checkHresult(abiINetDiagHelper_16(ptr, lifeTime))
    fun GetCacheTime(pCacheTime: CPointer<*>?): Int = checkHresult(abiINetDiagHelper_17(ptr, pCacheTime))
    fun GetCacheTime(pCacheTime: CValuesRef<*>?): Int = memScoped { GetCacheTime(pCacheTime?.getPointer(this)) }
    fun GetAttributes(pcelt: CPointer<*>?, pprgAttributes: CPointer<*>?): Int = checkHresult(abiINetDiagHelper_18(ptr, pcelt, pprgAttributes))
    fun GetAttributes(pcelt: CValuesRef<*>?, pprgAttributes: CValuesRef<*>?): Int = memScoped { GetAttributes(pcelt?.getPointer(this), pprgAttributes?.getPointer(this)) }
    fun Cancel(): Int = checkHresult(abiINetDiagHelper_19(ptr))
    fun Cleanup(): Int = checkHresult(abiINetDiagHelper_20(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0b35746u, 0xebf5u, 0x11d8u, 0xbbe9505054503030uL)
    }
}

interface INetDiagHelperImpl {
    fun Initialize(celt: UInt, rgAttributes: COpaquePointer?): Int
    fun GetDiagnosticsInfo(ppInfo: COpaquePointer?): Int
    fun GetKeyAttributes(pcelt: COpaquePointer?, pprgAttributes: COpaquePointer?): Int
    fun LowHealth(pwszInstanceDescription: COpaquePointer?, ppwszDescription: COpaquePointer?, pDeferredTime: COpaquePointer?, pStatus: COpaquePointer?): Int
    fun HighUtilization(pwszInstanceDescription: COpaquePointer?, ppwszDescription: COpaquePointer?, pDeferredTime: COpaquePointer?, pStatus: COpaquePointer?): Int
    fun GetLowerHypotheses(pcelt: COpaquePointer?, pprgHypotheses: COpaquePointer?): Int
    fun GetDownStreamHypotheses(pcelt: COpaquePointer?, pprgHypotheses: COpaquePointer?): Int
    fun GetHigherHypotheses(pcelt: COpaquePointer?, pprgHypotheses: COpaquePointer?): Int
    fun GetUpStreamHypotheses(pcelt: COpaquePointer?, pprgHypotheses: COpaquePointer?): Int
    fun Repair(pInfo: COpaquePointer?, pDeferredTime: COpaquePointer?, pStatus: COpaquePointer?): Int
    fun Validate(problem: Int, pDeferredTime: COpaquePointer?, pStatus: COpaquePointer?): Int
    fun GetRepairInfo(problem: Int, pcelt: COpaquePointer?, ppInfo: COpaquePointer?): Int
    fun GetLifeTime(pLifeTime: COpaquePointer?): Int
    fun GetCacheTime(pCacheTime: COpaquePointer?): Int
    fun GetAttributes(pcelt: COpaquePointer?, pprgAttributes: COpaquePointer?): Int
    fun Cancel(): Int
    fun Cleanup(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0b35746u, 0xebf5u, 0x11d8u, 0xbbe9505054503030uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc0b35746u, 0xebf5u, 0x11d8u, 0xbbe9505054503030uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as INetDiagHelperImpl).Initialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetDiagHelperImpl).GetDiagnosticsInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as INetDiagHelperImpl).GetKeyAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as INetDiagHelperImpl).LowHealth(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as INetDiagHelperImpl).HighUtilization(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as INetDiagHelperImpl).GetLowerHypotheses(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as INetDiagHelperImpl).GetDownStreamHypotheses(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as INetDiagHelperImpl).GetHigherHypotheses(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as INetDiagHelperImpl).GetUpStreamHypotheses(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as INetDiagHelperImpl).Repair(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as INetDiagHelperImpl).Validate(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as INetDiagHelperImpl).GetRepairInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetDiagHelperImpl).GetLifeTime(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetDiagHelperImpl).GetCacheTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as INetDiagHelperImpl).GetAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as INetDiagHelperImpl).Cancel() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as INetDiagHelperImpl).Cleanup() } },
            ))
        }
    }
}

private fun abiINetDiagHelperEx_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiINetDiagHelperEx_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetDiagHelperEx_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class INetDiagHelperEx(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ReconfirmLowHealth(celt: UInt, pResults: CPointer<*>?, ppwszUpdatedDescription: CPointer<*>?, pUpdatedStatus: CPointer<*>?): Int = checkHresult(abiINetDiagHelperEx_3(ptr, celt, pResults, ppwszUpdatedDescription, pUpdatedStatus))
    fun ReconfirmLowHealth(celt: UInt, pResults: CValuesRef<*>?, ppwszUpdatedDescription: CValuesRef<*>?, pUpdatedStatus: CValuesRef<*>?): Int = memScoped { ReconfirmLowHealth(celt, pResults?.getPointer(this), ppwszUpdatedDescription?.getPointer(this), pUpdatedStatus?.getPointer(this)) }
    fun SetUtilities(pUtilities: CPointer<*>?): Int = checkHresult(abiINetDiagHelperEx_4(ptr, pUtilities))
    fun SetUtilities(pUtilities: CValuesRef<*>?): Int = memScoped { SetUtilities(pUtilities?.getPointer(this)) }
    fun ReproduceFailure(): Int = checkHresult(abiINetDiagHelperEx_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x972dab4du, 0xe4e3u, 0x4fc6u, 0xae545f65ccde4a15uL)
    }
}

interface INetDiagHelperExImpl {
    fun ReconfirmLowHealth(celt: UInt, pResults: COpaquePointer?, ppwszUpdatedDescription: COpaquePointer?, pUpdatedStatus: COpaquePointer?): Int
    fun SetUtilities(pUtilities: COpaquePointer?): Int
    fun ReproduceFailure(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x972dab4du, 0xe4e3u, 0x4fc6u, 0xae545f65ccde4a15uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x972dab4du, 0xe4e3u, 0x4fc6u, 0xae545f65ccde4a15uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as INetDiagHelperExImpl).ReconfirmLowHealth(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetDiagHelperExImpl).SetUtilities(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as INetDiagHelperExImpl).ReproduceFailure() } },
            ))
        }
    }
}

private fun abiINetDiagHelperInfo_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class INetDiagHelperInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetAttributeInfo(pcelt: CPointer<*>?, pprgAttributeInfos: CPointer<*>?): Int = checkHresult(abiINetDiagHelperInfo_3(ptr, pcelt, pprgAttributeInfos))
    fun GetAttributeInfo(pcelt: CValuesRef<*>?, pprgAttributeInfos: CValuesRef<*>?): Int = memScoped { GetAttributeInfo(pcelt?.getPointer(this), pprgAttributeInfos?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0b35747u, 0xebf5u, 0x11d8u, 0xbbe9505054503030uL)
    }
}

interface INetDiagHelperInfoImpl {
    fun GetAttributeInfo(pcelt: COpaquePointer?, pprgAttributeInfos: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0b35747u, 0xebf5u, 0x11d8u, 0xbbe9505054503030uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc0b35747u, 0xebf5u, 0x11d8u, 0xbbe9505054503030uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as INetDiagHelperInfoImpl).GetAttributeInfo(a0, a1) } },
            ))
        }
    }
}

private fun abiINetDiagHelperUtilFactory_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class INetDiagHelperUtilFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateUtilityInstance(riid: CPointer<*>?, ppvObject: CPointer<*>?): Int = checkHresult(abiINetDiagHelperUtilFactory_3(ptr, riid, ppvObject))
    fun CreateUtilityInstance(riid: CValuesRef<*>?, ppvObject: CValuesRef<*>?): Int = memScoped { CreateUtilityInstance(riid?.getPointer(this), ppvObject?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x104613fbu, 0xbc57u, 0x4178u, 0x95ba88809698354auL)
    }
}

interface INetDiagHelperUtilFactoryImpl {
    fun CreateUtilityInstance(riid: COpaquePointer?, ppvObject: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x104613fbu, 0xbc57u, 0x4178u, 0x95ba88809698354auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x104613fbu, 0xbc57u, 0x4178u, 0x95ba88809698354auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as INetDiagHelperUtilFactoryImpl).CreateUtilityInstance(a0, a1) } },
            ))
        }
    }
}

class LIFE_TIME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val startTime: platform.windows.FILETIME get() = memberAt(0L)
    val endTime: platform.windows.FILETIME get() = memberAt(8L)
}

class OCTET_STRING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias PROBLEM_TYPE = Int

const val PT_INVALID: Int = 0

const val PT_LOW_HEALTH: Int = 1

const val PT_LOWER_HEALTH: Int = 2

const val PT_DOWN_STREAM_HEALTH: Int = 4

const val PT_HIGH_UTILIZATION: Int = 8

const val PT_HIGHER_UTILIZATION: Int = 16

const val PT_UP_STREAM_UTILIZATION: Int = 32

typealias REPAIR_RISK = Int

const val RR_NOROLLBACK: Int = 0

const val RR_ROLLBACK: Int = 1

const val RR_NORISK: Int = 2

typealias REPAIR_SCOPE = Int

const val RS_SYSTEM: Int = 0

const val RS_USER: Int = 1

const val RS_APPLICATION: Int = 2

const val RS_PROCESS: Int = 3

typealias REPAIR_STATUS = Int

const val RS_NOT_IMPLEMENTED: Int = 0

const val RS_REPAIRED: Int = 1

const val RS_UNREPAIRED: Int = 2

const val RS_DEFERRED: Int = 3

const val RS_USER_ACTION: Int = 4

class RepairInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    val guid: GUID get() = memberAt(0L)
    var pwszClassName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwszDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var sidType: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var cost: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var flags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var scope: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var risk: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    val UiInfo: UiInfo get() = memberAt(56L)
    var rootCauseIndex: Int
        get() = memberAt<IntVar>(104L).value
        set(value) {
            memberAt<IntVar>(104L).value = value
        }
}

class RepairInfoEx(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    val repair: RepairInfo get() = memberAt(0L)
    var repairRank: UShort
        get() = memberAt<UShortVar>(112L).value
        set(value) {
            memberAt<UShortVar>(112L).value = value
        }
}

class RootCauseInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var pwszDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val rootCauseID: GUID get() = memberAt(8L)
    var rootCauseFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val networkInterfaceID: GUID get() = memberAt(28L)
    var pRepairs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var repairCount: UShort
        get() = memberAt<UShortVar>(56L).value
        set(value) {
            memberAt<UShortVar>(56L).value = value
        }
}

class ShellCommandInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var pwszOperation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pwszFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwszParameters: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwszDirectory: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var nShowCmd: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

typealias UI_INFO_TYPE = Int

const val UIT_INVALID: Int = 0

const val UIT_NONE: Int = 1

const val UIT_SHELL_COMMAND: Int = 2

const val UIT_HELP_PANE: Int = 3

const val UIT_DUI: Int = 4

class UiInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(40, 8)

        var pwzNull: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        val ShellInfo: ShellCommandInfo get() = memberAt(0L)
        var pwzHelpUrl: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pwzDui: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

