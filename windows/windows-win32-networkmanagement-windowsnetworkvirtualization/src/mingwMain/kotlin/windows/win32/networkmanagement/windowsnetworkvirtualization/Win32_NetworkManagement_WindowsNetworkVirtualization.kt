@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.networkmanagement.windowsnetworkvirtualization

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(2)

const val WNV_API_MAJOR_VERSION_1: UInt = 0x1u

const val WNV_API_MINOR_VERSION_0: UInt = 0x0u

fun WnvOpen(): COpaquePointer? = proc(procs, 0, "wnvapi.dll", "WnvOpen").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun WnvRequestNotification(WnvHandle: CPointer<*>?, NotificationParam: CPointer<*>?, Overlapped: CPointer<*>?, BytesTransferred: CPointer<*>?): UInt = proc(procs, 1, "wnvapi.dll", "WnvRequestNotification").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(WnvHandle), address(NotificationParam), address(Overlapped), address(BytesTransferred)).toUInt()

fun WnvRequestNotification(WnvHandle: CValuesRef<*>?, NotificationParam: CValuesRef<*>?, Overlapped: CValuesRef<*>?, BytesTransferred: CValuesRef<*>?): UInt = memScoped { WnvRequestNotification(WnvHandle?.getPointer(this), NotificationParam?.getPointer(this), Overlapped?.getPointer(this), BytesTransferred?.getPointer(this)) }

typealias WNV_CA_NOTIFICATION_TYPE = Int

const val WnvCustomerAddressAdded: Int = 0

const val WnvCustomerAddressDeleted: Int = 1

const val WnvCustomerAddressMoved: Int = 2

const val WnvCustomerAddressMax: Int = 3

class WNV_CUSTOMER_ADDRESS_CHANGE_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    val MACAddress: windows.win32.networking.winsock.DL_EUI48 get() = memberAt(0L)
    var CAFamily: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    val CA: WNV_IP_ADDRESS get() = memberAt(8L)
    var VirtualSubnetId: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var PAFamily: UShort
        get() = memberAt<UShortVar>(28L).value
        set(value) {
            memberAt<UShortVar>(28L).value = value
        }
    val PA: WNV_IP_ADDRESS get() = memberAt(32L)
    var NotificationReason: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
}

class WNV_IP_ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    class _IP_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 4)

        val v4: windows.win32.networking.winsock.IN_ADDR get() = memberAt(0L)
        val v6: windows.win32.networking.winsock.IN6_ADDR get() = memberAt(0L)
        val Addr: CPointer<UByteVar> get() = arrayMemberAt(0L)
    }

    val IP: _IP_e__Union get() = memberAt(0L)
}

class WNV_NOTIFICATION_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val Header: WNV_OBJECT_HEADER get() = memberAt(0L)
    var NotificationType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var PendingNotifications: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Buffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias WNV_NOTIFICATION_TYPE = Int

const val WnvPolicyMismatchType: Int = 0

const val WnvRedirectType: Int = 1

const val WnvObjectChangeType: Int = 2

const val WnvNotificationTypeMax: Int = 3

class WNV_OBJECT_CHANGE_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 4)

    class _ObjectParam_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(52, 4)

        val ProviderAddressChange: WNV_PROVIDER_ADDRESS_CHANGE_PARAM get() = memberAt(0L)
        val CustomerAddressChange: WNV_CUSTOMER_ADDRESS_CHANGE_PARAM get() = memberAt(0L)
    }

    var ObjectType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val ObjectParam: _ObjectParam_e__Union get() = memberAt(4L)
}

class WNV_OBJECT_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var MajorVersion: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var MinorVersion: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias WNV_OBJECT_TYPE = Int

const val WnvProviderAddressType: Int = 0

const val WnvCustomerAddressType: Int = 1

const val WnvObjectTypeMax: Int = 2

class WNV_POLICY_MISMATCH_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    var CAFamily: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var PAFamily: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var VirtualSubnetId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val CA: WNV_IP_ADDRESS get() = memberAt(8L)
    val PA: WNV_IP_ADDRESS get() = memberAt(24L)
}

class WNV_PROVIDER_ADDRESS_CHANGE_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var PAFamily: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val PA: WNV_IP_ADDRESS get() = memberAt(4L)
    var AddressState: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
}

class WNV_REDIRECT_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(60, 4)

    var CAFamily: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var PAFamily: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var NewPAFamily: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var VirtualSubnetId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val CA: WNV_IP_ADDRESS get() = memberAt(12L)
    val PA: WNV_IP_ADDRESS get() = memberAt(28L)
    val NewPA: WNV_IP_ADDRESS get() = memberAt(44L)
}

