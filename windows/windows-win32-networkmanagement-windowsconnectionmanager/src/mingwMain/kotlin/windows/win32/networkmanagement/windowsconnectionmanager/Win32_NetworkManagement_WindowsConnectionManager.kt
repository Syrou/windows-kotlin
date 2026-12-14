@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.networkmanagement.windowsconnectionmanager

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(10)

const val WCM_API_VERSION_1_0: UInt = 0x1u

const val WCM_API_VERSION: UInt = 0x1u

const val WCM_UNKNOWN_DATAPLAN_STATUS: UInt = 0xffffffffu

const val WCM_MAX_PROFILE_NAME: UInt = 0x100u

const val NET_INTERFACE_FLAG_NONE: UInt = 0x0u

const val NET_INTERFACE_FLAG_CONNECT_IF_NEEDED: UInt = 0x1u

fun WcmQueryProperty(pInterface: CPointer<*>?, strProfileName: CPointer<*>?, Property: Int, pReserved: CPointer<*>?, pdwDataSize: CPointer<*>?, ppData: CPointer<*>?): UInt = proc(procs, 0, "wcmapi.dll", "WcmQueryProperty").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(pInterface), address(strProfileName), Property, address(pReserved), address(pdwDataSize), address(ppData)).toUInt()

fun WcmQueryProperty(pInterface: CValuesRef<*>?, strProfileName: CValuesRef<*>?, Property: Int, pReserved: CValuesRef<*>?, pdwDataSize: CValuesRef<*>?, ppData: CValuesRef<*>?): UInt = memScoped { WcmQueryProperty(pInterface?.getPointer(this), strProfileName?.getPointer(this), Property, pReserved?.getPointer(this), pdwDataSize?.getPointer(this), ppData?.getPointer(this)) }

fun WcmSetProperty(pInterface: CPointer<*>?, strProfileName: CPointer<*>?, Property: Int, pReserved: CPointer<*>?, dwDataSize: UInt, pbData: CPointer<*>?): UInt = proc(procs, 1, "wcmapi.dll", "WcmSetProperty").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(pInterface), address(strProfileName), Property, address(pReserved), dwDataSize.toInt(), address(pbData)).toUInt()

fun WcmSetProperty(pInterface: CValuesRef<*>?, strProfileName: CValuesRef<*>?, Property: Int, pReserved: CValuesRef<*>?, dwDataSize: UInt, pbData: CValuesRef<*>?): UInt = memScoped { WcmSetProperty(pInterface?.getPointer(this), strProfileName?.getPointer(this), Property, pReserved?.getPointer(this), dwDataSize, pbData?.getPointer(this)) }

fun WcmGetProfileList(pReserved: CPointer<*>?, ppProfileList: CPointer<*>?): UInt = proc(procs, 2, "wcmapi.dll", "WcmGetProfileList").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pReserved), address(ppProfileList)).toUInt()

fun WcmGetProfileList(pReserved: CValuesRef<*>?, ppProfileList: CValuesRef<*>?): UInt = memScoped { WcmGetProfileList(pReserved?.getPointer(this), ppProfileList?.getPointer(this)) }

fun WcmSetProfileList(pProfileList: CPointer<*>?, dwPosition: UInt, fIgnoreUnknownProfiles: Int, pReserved: CPointer<*>?): UInt = proc(procs, 3, "wcmapi.dll", "WcmSetProfileList").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(pProfileList), dwPosition.toInt(), fIgnoreUnknownProfiles, address(pReserved)).toUInt()

fun WcmSetProfileList(pProfileList: CValuesRef<*>?, dwPosition: UInt, fIgnoreUnknownProfiles: Int, pReserved: CValuesRef<*>?): UInt = memScoped { WcmSetProfileList(pProfileList?.getPointer(this), dwPosition, fIgnoreUnknownProfiles, pReserved?.getPointer(this)) }

fun WcmFreeMemory(pMemory: CPointer<*>?): Unit = proc(procs, 4, "wcmapi.dll", "WcmFreeMemory").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pMemory))

fun WcmFreeMemory(pMemory: CValuesRef<*>?): Unit = memScoped { WcmFreeMemory(pMemory?.getPointer(this)) }

fun OnDemandGetRoutingHint(destinationHostName: CPointer<*>?, interfaceIndex: CPointer<*>?): Int = proc(procs, 5, "OnDemandConnRouteHelper.dll", "OnDemandGetRoutingHint").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(destinationHostName), address(interfaceIndex))

fun OnDemandGetRoutingHint(destinationHostName: CValuesRef<*>?, interfaceIndex: CValuesRef<*>?): Int = memScoped { OnDemandGetRoutingHint(destinationHostName?.getPointer(this), interfaceIndex?.getPointer(this)) }

fun OnDemandRegisterNotification(callback: CPointer<*>?, callbackContext: CPointer<*>?, registrationHandle: CPointer<*>?): Int = proc(procs, 6, "OnDemandConnRouteHelper.dll", "OnDemandRegisterNotification").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(callback), address(callbackContext), address(registrationHandle))

fun OnDemandRegisterNotification(callback: CValuesRef<*>?, callbackContext: CValuesRef<*>?, registrationHandle: CValuesRef<*>?): Int = memScoped { OnDemandRegisterNotification(callback?.getPointer(this), callbackContext?.getPointer(this), registrationHandle?.getPointer(this)) }

fun OnDemandUnRegisterNotification(registrationHandle: CPointer<*>?): Int = proc(procs, 7, "OnDemandConnRouteHelper.dll", "OnDemandUnRegisterNotification").toCPointer<CFunction<(Long) -> Int>>()!!(address(registrationHandle))

fun OnDemandUnRegisterNotification(registrationHandle: CValuesRef<*>?): Int = memScoped { OnDemandUnRegisterNotification(registrationHandle?.getPointer(this)) }

fun GetInterfaceContextTableForHostName(HostName: CPointer<*>?, ProxyName: CPointer<*>?, Flags: UInt, ConnectionProfileFilterRawData: CPointer<*>?, ConnectionProfileFilterRawDataSize: UInt, InterfaceContextTable: CPointer<*>?): Int = proc(procs, 8, "OnDemandConnRouteHelper.dll", "GetInterfaceContextTableForHostName").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(HostName), address(ProxyName), Flags.toInt(), address(ConnectionProfileFilterRawData), ConnectionProfileFilterRawDataSize.toInt(), address(InterfaceContextTable))

fun GetInterfaceContextTableForHostName(HostName: CValuesRef<*>?, ProxyName: CValuesRef<*>?, Flags: UInt, ConnectionProfileFilterRawData: CValuesRef<*>?, ConnectionProfileFilterRawDataSize: UInt, InterfaceContextTable: CValuesRef<*>?): Int = memScoped { GetInterfaceContextTableForHostName(HostName?.getPointer(this), ProxyName?.getPointer(this), Flags, ConnectionProfileFilterRawData?.getPointer(this), ConnectionProfileFilterRawDataSize, InterfaceContextTable?.getPointer(this)) }

fun FreeInterfaceContextTable(InterfaceContextTable: CPointer<*>?): Unit = proc(procs, 9, "OnDemandConnRouteHelper.dll", "FreeInterfaceContextTable").toCPointer<CFunction<(Long) -> Unit>>()!!(address(InterfaceContextTable))

fun FreeInterfaceContextTable(InterfaceContextTable: CValuesRef<*>?): Unit = memScoped { FreeInterfaceContextTable(InterfaceContextTable?.getPointer(this)) }

class NET_INTERFACE_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var InterfaceIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ConfigurationName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class NET_INTERFACE_CONTEXT_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InterfaceContextHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var NumberOfEntries: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var InterfaceContextArray: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class WCM_BILLING_CYCLE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    val StartDate: platform.windows.FILETIME get() = memberAt(0L)
    val Duration: WCM_TIME_INTERVAL get() = memberAt(8L)
    var Reset: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

typealias WCM_CONNECTION_COST = Int

const val WCM_CONNECTION_COST_UNKNOWN: Int = 0

const val WCM_CONNECTION_COST_UNRESTRICTED: Int = 1

const val WCM_CONNECTION_COST_FIXED: Int = 2

const val WCM_CONNECTION_COST_VARIABLE: Int = 4

const val WCM_CONNECTION_COST_OVERDATALIMIT: Int = 65536

const val WCM_CONNECTION_COST_CONGESTED: Int = 131072

const val WCM_CONNECTION_COST_ROAMING: Int = 262144

const val WCM_CONNECTION_COST_APPROACHINGDATALIMIT: Int = 524288

class WCM_CONNECTION_COST_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var ConnectionCost: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CostSource: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

typealias WCM_CONNECTION_COST_SOURCE = Int

const val WCM_CONNECTION_COST_SOURCE_DEFAULT: Int = 0

const val WCM_CONNECTION_COST_SOURCE_GP: Int = 1

const val WCM_CONNECTION_COST_SOURCE_USER: Int = 2

const val WCM_CONNECTION_COST_SOURCE_OPERATOR: Int = 3

class WCM_DATAPLAN_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(60, 4)

    val UsageData: WCM_USAGE_DATA get() = memberAt(0L)
    var DataLimitInMegabytes: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var InboundBandwidthInKbps: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var OutboundBandwidthInKbps: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val BillingCycle: WCM_BILLING_CYCLE_INFO get() = memberAt(24L)
    var MaxTransferSizeInMegabytes: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
}

typealias WCM_MEDIA_TYPE = Int

const val wcm_media_unknown: Int = 0

const val wcm_media_ethernet: Int = 1

const val wcm_media_wlan: Int = 2

const val wcm_media_mbn: Int = 3

const val wcm_media_invalid: Int = 4

const val wcm_media_max: Int = 5

class WCM_POLICY_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var fValue: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var fIsGroupPolicy: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class WCM_PROFILE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(532, 4)

    val strProfileName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val AdapterGUID: GUID get() = memberAt(512L)
    var Media: Int
        get() = memberAt<IntVar>(528L).value
        set(value) {
            memberAt<IntVar>(528L).value = value
        }
}

class WCM_PROFILE_INFO_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(536, 4)

    var dwNumberOfItems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ProfileInfo: CPointer<WCM_PROFILE_INFO> get() = arrayMemberAt(4L)
}

typealias WCM_PROPERTY = Int

const val wcm_global_property_domain_policy: Int = 0

const val wcm_global_property_minimize_policy: Int = 1

const val wcm_global_property_roaming_policy: Int = 2

const val wcm_global_property_powermanagement_policy: Int = 3

const val wcm_intf_property_connection_cost: Int = 4

const val wcm_intf_property_dataplan_status: Int = 5

const val wcm_intf_property_hotspot_profile: Int = 6

class WCM_TIME_INTERVAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(14, 2)

    var wYear: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wMonth: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var wDay: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var wHour: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var wMinute: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var wSecond: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var wMilliseconds: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
}

class WCM_USAGE_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var UsageInMegabytes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val LastSyncTime: platform.windows.FILETIME get() = memberAt(4L)
}

