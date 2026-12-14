@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.eventcollector

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(15)

const val EC_VARIANT_TYPE_MASK: UInt = 0x7fu

const val EC_VARIANT_TYPE_ARRAY: UInt = 0x80u

const val EC_READ_ACCESS: UInt = 0x1u

const val EC_WRITE_ACCESS: UInt = 0x2u

const val EC_OPEN_ALWAYS: UInt = 0x0u

const val EC_CREATE_NEW: UInt = 0x1u

const val EC_OPEN_EXISTING: UInt = 0x2u

fun EcOpenSubscriptionEnum(Flags: UInt): Long = proc(procs, 0, "WecApi.dll", "EcOpenSubscriptionEnum").toCPointer<CFunction<(Int) -> Long>>()!!(Flags.toInt())

fun EcEnumNextSubscription(SubscriptionEnum: Long, SubscriptionNameBufferSize: UInt, SubscriptionNameBuffer: CPointer<*>?, SubscriptionNameBufferUsed: CPointer<*>?): Int = proc(procs, 1, "WecApi.dll", "EcEnumNextSubscription").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(SubscriptionEnum, SubscriptionNameBufferSize.toInt(), address(SubscriptionNameBuffer), address(SubscriptionNameBufferUsed))

fun EcEnumNextSubscription(SubscriptionEnum: Long, SubscriptionNameBufferSize: UInt, SubscriptionNameBuffer: CValuesRef<*>?, SubscriptionNameBufferUsed: CValuesRef<*>?): Int = memScoped { EcEnumNextSubscription(SubscriptionEnum, SubscriptionNameBufferSize, SubscriptionNameBuffer?.getPointer(this), SubscriptionNameBufferUsed?.getPointer(this)) }

fun EcOpenSubscription(SubscriptionName: CPointer<*>?, AccessMask: UInt, Flags: UInt): Long = proc(procs, 2, "WecApi.dll", "EcOpenSubscription").toCPointer<CFunction<(Long, Int, Int) -> Long>>()!!(address(SubscriptionName), AccessMask.toInt(), Flags.toInt())

fun EcOpenSubscription(SubscriptionName: CValuesRef<*>?, AccessMask: UInt, Flags: UInt): Long = memScoped { EcOpenSubscription(SubscriptionName?.getPointer(this), AccessMask, Flags) }

fun EcSetSubscriptionProperty(Subscription: Long, PropertyId: Int, Flags: UInt, PropertyValue: CPointer<*>?): Int = proc(procs, 3, "WecApi.dll", "EcSetSubscriptionProperty").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(Subscription, PropertyId, Flags.toInt(), address(PropertyValue))

fun EcSetSubscriptionProperty(Subscription: Long, PropertyId: Int, Flags: UInt, PropertyValue: CValuesRef<*>?): Int = memScoped { EcSetSubscriptionProperty(Subscription, PropertyId, Flags, PropertyValue?.getPointer(this)) }

fun EcGetSubscriptionProperty(Subscription: Long, PropertyId: Int, Flags: UInt, PropertyValueBufferSize: UInt, PropertyValueBuffer: CPointer<*>?, PropertyValueBufferUsed: CPointer<*>?): Int = proc(procs, 4, "WecApi.dll", "EcGetSubscriptionProperty").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(Subscription, PropertyId, Flags.toInt(), PropertyValueBufferSize.toInt(), address(PropertyValueBuffer), address(PropertyValueBufferUsed))

fun EcGetSubscriptionProperty(Subscription: Long, PropertyId: Int, Flags: UInt, PropertyValueBufferSize: UInt, PropertyValueBuffer: CValuesRef<*>?, PropertyValueBufferUsed: CValuesRef<*>?): Int = memScoped { EcGetSubscriptionProperty(Subscription, PropertyId, Flags, PropertyValueBufferSize, PropertyValueBuffer?.getPointer(this), PropertyValueBufferUsed?.getPointer(this)) }

fun EcSaveSubscription(Subscription: Long, Flags: UInt): Int = proc(procs, 5, "WecApi.dll", "EcSaveSubscription").toCPointer<CFunction<(Long, Int) -> Int>>()!!(Subscription, Flags.toInt())

fun EcDeleteSubscription(SubscriptionName: CPointer<*>?, Flags: UInt): Int = proc(procs, 6, "WecApi.dll", "EcDeleteSubscription").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(SubscriptionName), Flags.toInt())

fun EcDeleteSubscription(SubscriptionName: CValuesRef<*>?, Flags: UInt): Int = memScoped { EcDeleteSubscription(SubscriptionName?.getPointer(this), Flags) }

fun EcGetObjectArraySize(ObjectArray: Long, ObjectArraySize: CPointer<*>?): Int = proc(procs, 7, "WecApi.dll", "EcGetObjectArraySize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(ObjectArray, address(ObjectArraySize))

fun EcGetObjectArraySize(ObjectArray: Long, ObjectArraySize: CValuesRef<*>?): Int = memScoped { EcGetObjectArraySize(ObjectArray, ObjectArraySize?.getPointer(this)) }

fun EcSetObjectArrayProperty(ObjectArray: Long, PropertyId: Int, ArrayIndex: UInt, Flags: UInt, PropertyValue: CPointer<*>?): Int = proc(procs, 8, "WecApi.dll", "EcSetObjectArrayProperty").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(ObjectArray, PropertyId, ArrayIndex.toInt(), Flags.toInt(), address(PropertyValue))

fun EcSetObjectArrayProperty(ObjectArray: Long, PropertyId: Int, ArrayIndex: UInt, Flags: UInt, PropertyValue: CValuesRef<*>?): Int = memScoped { EcSetObjectArrayProperty(ObjectArray, PropertyId, ArrayIndex, Flags, PropertyValue?.getPointer(this)) }

fun EcGetObjectArrayProperty(ObjectArray: Long, PropertyId: Int, ArrayIndex: UInt, Flags: UInt, PropertyValueBufferSize: UInt, PropertyValueBuffer: CPointer<*>?, PropertyValueBufferUsed: CPointer<*>?): Int = proc(procs, 9, "WecApi.dll", "EcGetObjectArrayProperty").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long, Long) -> Int>>()!!(ObjectArray, PropertyId, ArrayIndex.toInt(), Flags.toInt(), PropertyValueBufferSize.toInt(), address(PropertyValueBuffer), address(PropertyValueBufferUsed))

fun EcGetObjectArrayProperty(ObjectArray: Long, PropertyId: Int, ArrayIndex: UInt, Flags: UInt, PropertyValueBufferSize: UInt, PropertyValueBuffer: CValuesRef<*>?, PropertyValueBufferUsed: CValuesRef<*>?): Int = memScoped { EcGetObjectArrayProperty(ObjectArray, PropertyId, ArrayIndex, Flags, PropertyValueBufferSize, PropertyValueBuffer?.getPointer(this), PropertyValueBufferUsed?.getPointer(this)) }

fun EcInsertObjectArrayElement(ObjectArray: Long, ArrayIndex: UInt): Int = proc(procs, 10, "WecApi.dll", "EcInsertObjectArrayElement").toCPointer<CFunction<(Long, Int) -> Int>>()!!(ObjectArray, ArrayIndex.toInt())

fun EcRemoveObjectArrayElement(ObjectArray: Long, ArrayIndex: UInt): Int = proc(procs, 11, "WecApi.dll", "EcRemoveObjectArrayElement").toCPointer<CFunction<(Long, Int) -> Int>>()!!(ObjectArray, ArrayIndex.toInt())

fun EcGetSubscriptionRunTimeStatus(SubscriptionName: CPointer<*>?, StatusInfoId: Int, EventSourceName: CPointer<*>?, Flags: UInt, StatusValueBufferSize: UInt, StatusValueBuffer: CPointer<*>?, StatusValueBufferUsed: CPointer<*>?): Int = proc(procs, 12, "WecApi.dll", "EcGetSubscriptionRunTimeStatus").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long, Long) -> Int>>()!!(address(SubscriptionName), StatusInfoId, address(EventSourceName), Flags.toInt(), StatusValueBufferSize.toInt(), address(StatusValueBuffer), address(StatusValueBufferUsed))

fun EcGetSubscriptionRunTimeStatus(SubscriptionName: CValuesRef<*>?, StatusInfoId: Int, EventSourceName: CValuesRef<*>?, Flags: UInt, StatusValueBufferSize: UInt, StatusValueBuffer: CValuesRef<*>?, StatusValueBufferUsed: CValuesRef<*>?): Int = memScoped { EcGetSubscriptionRunTimeStatus(SubscriptionName?.getPointer(this), StatusInfoId, EventSourceName?.getPointer(this), Flags, StatusValueBufferSize, StatusValueBuffer?.getPointer(this), StatusValueBufferUsed?.getPointer(this)) }

fun EcRetrySubscription(SubscriptionName: CPointer<*>?, EventSourceName: CPointer<*>?, Flags: UInt): Int = proc(procs, 13, "WecApi.dll", "EcRetrySubscription").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(SubscriptionName), address(EventSourceName), Flags.toInt())

fun EcRetrySubscription(SubscriptionName: CValuesRef<*>?, EventSourceName: CValuesRef<*>?, Flags: UInt): Int = memScoped { EcRetrySubscription(SubscriptionName?.getPointer(this), EventSourceName?.getPointer(this), Flags) }

fun EcClose(Object: Long): Int = proc(procs, 14, "WecApi.dll", "EcClose").toCPointer<CFunction<(Long) -> Int>>()!!(Object)

typealias EC_SUBSCRIPTION_CONFIGURATION_MODE = Int

const val EcConfigurationModeNormal: Int = 0

const val EcConfigurationModeCustom: Int = 1

const val EcConfigurationModeMinLatency: Int = 2

const val EcConfigurationModeMinBandwidth: Int = 3

typealias EC_SUBSCRIPTION_CONTENT_FORMAT = Int

const val EcContentFormatEvents: Int = 1

const val EcContentFormatRenderedText: Int = 2

typealias EC_SUBSCRIPTION_CREDENTIALS_TYPE = Int

const val EcSubscriptionCredDefault: Int = 0

const val EcSubscriptionCredNegotiate: Int = 1

const val EcSubscriptionCredDigest: Int = 2

const val EcSubscriptionCredBasic: Int = 3

const val EcSubscriptionCredLocalMachine: Int = 4

typealias EC_SUBSCRIPTION_DELIVERY_MODE = Int

const val EcDeliveryModePull: Int = 1

const val EcDeliveryModePush: Int = 2

typealias EC_SUBSCRIPTION_PROPERTY_ID = Int

const val EcSubscriptionEnabled: Int = 0

const val EcSubscriptionEventSources: Int = 1

const val EcSubscriptionEventSourceAddress: Int = 2

const val EcSubscriptionEventSourceEnabled: Int = 3

const val EcSubscriptionEventSourceUserName: Int = 4

const val EcSubscriptionEventSourcePassword: Int = 5

const val EcSubscriptionDescription: Int = 6

const val EcSubscriptionURI: Int = 7

const val EcSubscriptionConfigurationMode: Int = 8

const val EcSubscriptionExpires: Int = 9

const val EcSubscriptionQuery: Int = 10

const val EcSubscriptionTransportName: Int = 11

const val EcSubscriptionTransportPort: Int = 12

const val EcSubscriptionDeliveryMode: Int = 13

const val EcSubscriptionDeliveryMaxItems: Int = 14

const val EcSubscriptionDeliveryMaxLatencyTime: Int = 15

const val EcSubscriptionHeartbeatInterval: Int = 16

const val EcSubscriptionLocale: Int = 17

const val EcSubscriptionContentFormat: Int = 18

const val EcSubscriptionLogFile: Int = 19

const val EcSubscriptionPublisherName: Int = 20

const val EcSubscriptionCredentialsType: Int = 21

const val EcSubscriptionCommonUserName: Int = 22

const val EcSubscriptionCommonPassword: Int = 23

const val EcSubscriptionHostName: Int = 24

const val EcSubscriptionReadExistingEvents: Int = 25

const val EcSubscriptionDialect: Int = 26

const val EcSubscriptionType: Int = 27

const val EcSubscriptionAllowedIssuerCAs: Int = 28

const val EcSubscriptionAllowedSubjects: Int = 29

const val EcSubscriptionDeniedSubjects: Int = 30

const val EcSubscriptionAllowedSourceDomainComputers: Int = 31

const val EcSubscriptionPropertyIdEND: Int = 32

typealias EC_SUBSCRIPTION_RUNTIME_STATUS_ACTIVE_STATUS = Int

const val EcRuntimeStatusActiveStatusDisabled: Int = 1

const val EcRuntimeStatusActiveStatusActive: Int = 2

const val EcRuntimeStatusActiveStatusInactive: Int = 3

const val EcRuntimeStatusActiveStatusTrying: Int = 4

typealias EC_SUBSCRIPTION_RUNTIME_STATUS_INFO_ID = Int

const val EcSubscriptionRunTimeStatusActive: Int = 0

const val EcSubscriptionRunTimeStatusLastError: Int = 1

const val EcSubscriptionRunTimeStatusLastErrorMessage: Int = 2

const val EcSubscriptionRunTimeStatusLastErrorTime: Int = 3

const val EcSubscriptionRunTimeStatusNextRetryTime: Int = 4

const val EcSubscriptionRunTimeStatusEventSources: Int = 5

const val EcSubscriptionRunTimeStatusLastHeartbeatTime: Int = 6

const val EcSubscriptionRunTimeStatusInfoIdEND: Int = 7

typealias EC_SUBSCRIPTION_TYPE = Int

const val EcSubscriptionTypeSourceInitiated: Int = 0

const val EcSubscriptionTypeCollectorInitiated: Int = 1

class EC_VARIANT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var BooleanVal: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var UInt32Val: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var DateTimeVal: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var StringVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var BinaryVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var BooleanArr: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var Int32Arr: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var StringArr: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var PropertyHandleVal: Long
            get() = memberAt<LongVar>(0L).value
            set(value) {
                memberAt<LongVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var Count: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Type: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

typealias EC_VARIANT_TYPE = Int

const val EcVarTypeNull: Int = 0

const val EcVarTypeBoolean: Int = 1

const val EcVarTypeUInt32: Int = 2

const val EcVarTypeDateTime: Int = 3

const val EcVarTypeString: Int = 4

const val EcVarObjectArrayPropertyHandle: Int = 5

