@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.security.networkaccessprotection

import kotlinx.cinterop.*
import windows.runtime.*

const val maxSoHAttributeCount: UInt = 0x64u

const val maxSoHAttributeSize: UInt = 0xfa0u

const val minNetworkSoHSize: UInt = 0xcu

const val maxNetworkSoHSize: UInt = 0xfa0u

const val maxStringLength: UInt = 0x400u

const val maxSystemHealthEntityCount: UInt = 0x14u

const val maxEnforcerCount: UInt = 0x14u

const val maxPrivateDataSize: UInt = 0xc8u

const val maxConnectionCountPerEnforcer: UInt = 0x14u

const val freshSoHRequest: UInt = 0x1u

const val shaFixup: UInt = 0x1u

const val failureCategoryCount: UInt = 0x5u

const val ComponentTypeEnforcementClientSoH: UInt = 0x1u

const val ComponentTypeEnforcementClientRp: UInt = 0x2u

const val percentageNotSupported: UInt = 0x65u

class CorrelationId(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val connId: GUID get() = memberAt(0L)
    val timeStamp: platform.windows.FILETIME get() = memberAt(16L)
}

class CountedString(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var length: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var string: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias ExtendedIsolationState = Int

const val extendedIsolationStateNoData: Int = 0

const val extendedIsolationStateTransition: Int = 1

const val extendedIsolationStateInfected: Int = 2

const val extendedIsolationStateUnknown: Int = 3

typealias FailureCategory = Int

const val failureCategoryNone: Int = 0

const val failureCategoryOther: Int = 1

const val failureCategoryClientComponent: Int = 2

const val failureCategoryClientCommunication: Int = 3

const val failureCategoryServerComponent: Int = 4

const val failureCategoryServerCommunication: Int = 5

class FailureCategoryMapping(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val mappingCompliance: CPointer<IntVar> get() = arrayMemberAt(0L)
}

class FixupInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var state: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var percentage: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    val resultCodes: ResultCodes get() = memberAt(8L)
    var fixupMsgId: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

typealias FixupState = Int

const val fixupStateSuccess: Int = 0

const val fixupStateInProgress: Int = 1

const val fixupStateCouldNotUpdate: Int = 2

class Ipv4Address(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    val addr: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class Ipv6Address(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    val addr: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class IsolationInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var isolationState: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val probEndTime: platform.windows.FILETIME get() = memberAt(4L)
    val failureUrl: CountedString get() = memberAt(16L)
}

class IsolationInfoEx(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var isolationState: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var extendedIsolationState: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val probEndTime: platform.windows.FILETIME get() = memberAt(8L)
    val failureUrl: CountedString get() = memberAt(16L)
}

typealias IsolationState = Int

const val isolationStateNotRestricted: Int = 1

const val isolationStateInProbation: Int = 2

const val isolationStateRestrictedAccess: Int = 3

class NapComponentRegistrationInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    var id: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val friendlyName: CountedString get() = memberAt(8L)
    val description: CountedString get() = memberAt(24L)
    val version: CountedString get() = memberAt(40L)
    val vendorName: CountedString get() = memberAt(56L)
    val infoClsid: GUID get() = memberAt(72L)
    val configClsid: GUID get() = memberAt(88L)
    val registrationDate: platform.windows.FILETIME get() = memberAt(104L)
    var componentType: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
}

typealias NapNotifyType = Int

const val napNotifyTypeUnknown: Int = 0

const val napNotifyTypeServiceState: Int = 1

const val napNotifyTypeQuarState: Int = 2

typealias NapTracingLevel = Int

const val tracingLevelUndefined: Int = 0

const val tracingLevelBasic: Int = 1

const val tracingLevelAdvanced: Int = 2

const val tracingLevelDebug: Int = 3

class NetworkSoH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var size: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class PrivateData(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var size: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias RemoteConfigurationType = Int

const val remoteConfigTypeMachine: Int = 1

const val remoteConfigTypeConfigBlob: Int = 2

class ResultCodes(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var count: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var results: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SoH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var count: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var attributes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SoHAttribute(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var type: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var size: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SystemHealthAgentState(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var id: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val shaResultCodes: ResultCodes get() = memberAt(8L)
    var failureCategory: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    val fixupInfo: FixupInfo get() = memberAt(32L)
}

