@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.networkmanagement.multicast

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(7)

const val MCAST_CLIENT_ID_LEN: UInt = 0x11u

const val MCAST_API_CURRENT_VERSION: Int = 1

const val MCAST_API_VERSION_0: Int = 0

const val MCAST_API_VERSION_1: Int = 1

fun McastApiStartup(Version: CPointer<*>?): UInt = proc(procs, 0, "dhcpcsvc.dll", "McastApiStartup").toCPointer<CFunction<(Long) -> Int>>()!!(address(Version)).toUInt()

fun McastApiStartup(Version: CValuesRef<*>?): UInt = memScoped { McastApiStartup(Version?.getPointer(this)) }

fun McastApiCleanup(): Unit = proc(procs, 1, "dhcpcsvc.dll", "McastApiCleanup").toCPointer<CFunction<() -> Unit>>()!!()

fun McastGenUID(pRequestID: CPointer<*>?): UInt = proc(procs, 2, "dhcpcsvc.dll", "McastGenUID").toCPointer<CFunction<(Long) -> Int>>()!!(address(pRequestID)).toUInt()

fun McastGenUID(pRequestID: CValuesRef<*>?): UInt = memScoped { McastGenUID(pRequestID?.getPointer(this)) }

fun McastEnumerateScopes(AddrFamily: UShort, ReQuery: Int, pScopeList: CPointer<*>?, pScopeLen: CPointer<*>?, pScopeCount: CPointer<*>?): UInt = proc(procs, 3, "dhcpcsvc.dll", "McastEnumerateScopes").toCPointer<CFunction<(Int, Int, Long, Long, Long) -> Int>>()!!(AddrFamily.toInt(), ReQuery, address(pScopeList), address(pScopeLen), address(pScopeCount)).toUInt()

fun McastEnumerateScopes(AddrFamily: UShort, ReQuery: Int, pScopeList: CValuesRef<*>?, pScopeLen: CValuesRef<*>?, pScopeCount: CValuesRef<*>?): UInt = memScoped { McastEnumerateScopes(AddrFamily, ReQuery, pScopeList?.getPointer(this), pScopeLen?.getPointer(this), pScopeCount?.getPointer(this)) }

fun McastRequestAddress(AddrFamily: UShort, pRequestID: CPointer<*>?, pScopeCtx: CPointer<*>?, pAddrRequest: CPointer<*>?, pAddrResponse: CPointer<*>?): UInt = proc(procs, 4, "dhcpcsvc.dll", "McastRequestAddress").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(AddrFamily.toInt(), address(pRequestID), address(pScopeCtx), address(pAddrRequest), address(pAddrResponse)).toUInt()

fun McastRequestAddress(AddrFamily: UShort, pRequestID: CValuesRef<*>?, pScopeCtx: CValuesRef<*>?, pAddrRequest: CValuesRef<*>?, pAddrResponse: CValuesRef<*>?): UInt = memScoped { McastRequestAddress(AddrFamily, pRequestID?.getPointer(this), pScopeCtx?.getPointer(this), pAddrRequest?.getPointer(this), pAddrResponse?.getPointer(this)) }

fun McastRenewAddress(AddrFamily: UShort, pRequestID: CPointer<*>?, pRenewRequest: CPointer<*>?, pRenewResponse: CPointer<*>?): UInt = proc(procs, 5, "dhcpcsvc.dll", "McastRenewAddress").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(AddrFamily.toInt(), address(pRequestID), address(pRenewRequest), address(pRenewResponse)).toUInt()

fun McastRenewAddress(AddrFamily: UShort, pRequestID: CValuesRef<*>?, pRenewRequest: CValuesRef<*>?, pRenewResponse: CValuesRef<*>?): UInt = memScoped { McastRenewAddress(AddrFamily, pRequestID?.getPointer(this), pRenewRequest?.getPointer(this), pRenewResponse?.getPointer(this)) }

fun McastReleaseAddress(AddrFamily: UShort, pRequestID: CPointer<*>?, pReleaseRequest: CPointer<*>?): UInt = proc(procs, 6, "dhcpcsvc.dll", "McastReleaseAddress").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(AddrFamily.toInt(), address(pRequestID), address(pReleaseRequest)).toUInt()

fun McastReleaseAddress(AddrFamily: UShort, pRequestID: CValuesRef<*>?, pReleaseRequest: CValuesRef<*>?): UInt = memScoped { McastReleaseAddress(AddrFamily, pRequestID?.getPointer(this), pReleaseRequest?.getPointer(this)) }

class IPNG_ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var IpAddrV4: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val IpAddrV6: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class MCAST_CLIENT_UID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ClientUID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ClientUIDLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MCAST_LEASE_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var LeaseStartTime: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var MaxLeaseStartTime: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var LeaseDuration: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var MinLeaseDuration: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val ServerAddress: IPNG_ADDRESS get() = memberAt(16L)
    var MinAddrCount: UShort
        get() = memberAt<UShortVar>(32L).value
        set(value) {
            memberAt<UShortVar>(32L).value = value
        }
    var AddrCount: UShort
        get() = memberAt<UShortVar>(34L).value
        set(value) {
            memberAt<UShortVar>(34L).value = value
        }
    var pAddrBuf: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class MCAST_LEASE_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var LeaseStartTime: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var LeaseEndTime: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val ServerAddress: IPNG_ADDRESS get() = memberAt(8L)
    var AddrCount: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    var pAddrBuf: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class MCAST_SCOPE_CTX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    val ScopeID: IPNG_ADDRESS get() = memberAt(0L)
    val Interface: IPNG_ADDRESS get() = memberAt(16L)
    val ServerID: IPNG_ADDRESS get() = memberAt(32L)
}

class MCAST_SCOPE_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    val ScopeCtx: MCAST_SCOPE_CTX get() = memberAt(0L)
    val LastAddr: IPNG_ADDRESS get() = memberAt(48L)
    var TTL: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    val ScopeDesc: windows.win32.foundation.UNICODE_STRING get() = memberAt(72L)
}

