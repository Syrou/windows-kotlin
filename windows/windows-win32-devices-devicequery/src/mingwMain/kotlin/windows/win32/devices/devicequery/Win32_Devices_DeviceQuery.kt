@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.devices.devicequery

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(14)

fun DevCreateObjectQuery(ObjectType: Int, QueryFlags: UInt, cRequestedProperties: UInt, pRequestedProperties: CPointer<*>?, cFilterExpressionCount: UInt, pFilter: CPointer<*>?, pCallback: CPointer<*>?, pContext: CPointer<*>?, phDevQuery: CPointer<*>?): Int = proc(procs, 0, "api-ms-win-devices-query-l1-1-0.dll", "DevCreateObjectQuery").toCPointer<CFunction<(Int, Int, Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(ObjectType, QueryFlags.toInt(), cRequestedProperties.toInt(), address(pRequestedProperties), cFilterExpressionCount.toInt(), address(pFilter), address(pCallback), address(pContext), address(phDevQuery))

fun DevCreateObjectQuery(ObjectType: Int, QueryFlags: UInt, cRequestedProperties: UInt, pRequestedProperties: CValuesRef<*>?, cFilterExpressionCount: UInt, pFilter: CValuesRef<*>?, pCallback: CValuesRef<*>?, pContext: CValuesRef<*>?, phDevQuery: CValuesRef<*>?): Int = memScoped { DevCreateObjectQuery(ObjectType, QueryFlags, cRequestedProperties, pRequestedProperties?.getPointer(this), cFilterExpressionCount, pFilter?.getPointer(this), pCallback?.getPointer(this), pContext?.getPointer(this), phDevQuery?.getPointer(this)) }

fun DevCreateObjectQueryEx(ObjectType: Int, QueryFlags: UInt, cRequestedProperties: UInt, pRequestedProperties: CPointer<*>?, cFilterExpressionCount: UInt, pFilter: CPointer<*>?, cExtendedParameterCount: UInt, pExtendedParameters: CPointer<*>?, pCallback: CPointer<*>?, pContext: CPointer<*>?, phDevQuery: CPointer<*>?): Int = proc(procs, 1, "api-ms-win-devices-query-l1-1-1.dll", "DevCreateObjectQueryEx").toCPointer<CFunction<(Int, Int, Int, Long, Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(ObjectType, QueryFlags.toInt(), cRequestedProperties.toInt(), address(pRequestedProperties), cFilterExpressionCount.toInt(), address(pFilter), cExtendedParameterCount.toInt(), address(pExtendedParameters), address(pCallback), address(pContext), address(phDevQuery))

fun DevCreateObjectQueryEx(ObjectType: Int, QueryFlags: UInt, cRequestedProperties: UInt, pRequestedProperties: CValuesRef<*>?, cFilterExpressionCount: UInt, pFilter: CValuesRef<*>?, cExtendedParameterCount: UInt, pExtendedParameters: CValuesRef<*>?, pCallback: CValuesRef<*>?, pContext: CValuesRef<*>?, phDevQuery: CValuesRef<*>?): Int = memScoped { DevCreateObjectQueryEx(ObjectType, QueryFlags, cRequestedProperties, pRequestedProperties?.getPointer(this), cFilterExpressionCount, pFilter?.getPointer(this), cExtendedParameterCount, pExtendedParameters?.getPointer(this), pCallback?.getPointer(this), pContext?.getPointer(this), phDevQuery?.getPointer(this)) }

fun DevCreateObjectQueryFromId(ObjectType: Int, pszObjectId: CPointer<*>?, QueryFlags: UInt, cRequestedProperties: UInt, pRequestedProperties: CPointer<*>?, cFilterExpressionCount: UInt, pFilter: CPointer<*>?, pCallback: CPointer<*>?, pContext: CPointer<*>?, phDevQuery: CPointer<*>?): Int = proc(procs, 2, "api-ms-win-devices-query-l1-1-0.dll", "DevCreateObjectQueryFromId").toCPointer<CFunction<(Int, Long, Int, Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(ObjectType, address(pszObjectId), QueryFlags.toInt(), cRequestedProperties.toInt(), address(pRequestedProperties), cFilterExpressionCount.toInt(), address(pFilter), address(pCallback), address(pContext), address(phDevQuery))

fun DevCreateObjectQueryFromId(ObjectType: Int, pszObjectId: CValuesRef<*>?, QueryFlags: UInt, cRequestedProperties: UInt, pRequestedProperties: CValuesRef<*>?, cFilterExpressionCount: UInt, pFilter: CValuesRef<*>?, pCallback: CValuesRef<*>?, pContext: CValuesRef<*>?, phDevQuery: CValuesRef<*>?): Int = memScoped { DevCreateObjectQueryFromId(ObjectType, pszObjectId?.getPointer(this), QueryFlags, cRequestedProperties, pRequestedProperties?.getPointer(this), cFilterExpressionCount, pFilter?.getPointer(this), pCallback?.getPointer(this), pContext?.getPointer(this), phDevQuery?.getPointer(this)) }

fun DevCreateObjectQueryFromIdEx(ObjectType: Int, pszObjectId: CPointer<*>?, QueryFlags: UInt, cRequestedProperties: UInt, pRequestedProperties: CPointer<*>?, cFilterExpressionCount: UInt, pFilter: CPointer<*>?, cExtendedParameterCount: UInt, pExtendedParameters: CPointer<*>?, pCallback: CPointer<*>?, pContext: CPointer<*>?, phDevQuery: CPointer<*>?): Int = proc(procs, 3, "api-ms-win-devices-query-l1-1-1.dll", "DevCreateObjectQueryFromIdEx").toCPointer<CFunction<(Int, Long, Int, Int, Long, Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(ObjectType, address(pszObjectId), QueryFlags.toInt(), cRequestedProperties.toInt(), address(pRequestedProperties), cFilterExpressionCount.toInt(), address(pFilter), cExtendedParameterCount.toInt(), address(pExtendedParameters), address(pCallback), address(pContext), address(phDevQuery))

fun DevCreateObjectQueryFromIdEx(ObjectType: Int, pszObjectId: CValuesRef<*>?, QueryFlags: UInt, cRequestedProperties: UInt, pRequestedProperties: CValuesRef<*>?, cFilterExpressionCount: UInt, pFilter: CValuesRef<*>?, cExtendedParameterCount: UInt, pExtendedParameters: CValuesRef<*>?, pCallback: CValuesRef<*>?, pContext: CValuesRef<*>?, phDevQuery: CValuesRef<*>?): Int = memScoped { DevCreateObjectQueryFromIdEx(ObjectType, pszObjectId?.getPointer(this), QueryFlags, cRequestedProperties, pRequestedProperties?.getPointer(this), cFilterExpressionCount, pFilter?.getPointer(this), cExtendedParameterCount, pExtendedParameters?.getPointer(this), pCallback?.getPointer(this), pContext?.getPointer(this), phDevQuery?.getPointer(this)) }

fun DevCreateObjectQueryFromIds(ObjectType: Int, pszzObjectIds: CPointer<*>?, QueryFlags: UInt, cRequestedProperties: UInt, pRequestedProperties: CPointer<*>?, cFilterExpressionCount: UInt, pFilter: CPointer<*>?, pCallback: CPointer<*>?, pContext: CPointer<*>?, phDevQuery: CPointer<*>?): Int = proc(procs, 4, "api-ms-win-devices-query-l1-1-0.dll", "DevCreateObjectQueryFromIds").toCPointer<CFunction<(Int, Long, Int, Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(ObjectType, address(pszzObjectIds), QueryFlags.toInt(), cRequestedProperties.toInt(), address(pRequestedProperties), cFilterExpressionCount.toInt(), address(pFilter), address(pCallback), address(pContext), address(phDevQuery))

fun DevCreateObjectQueryFromIds(ObjectType: Int, pszzObjectIds: CValuesRef<*>?, QueryFlags: UInt, cRequestedProperties: UInt, pRequestedProperties: CValuesRef<*>?, cFilterExpressionCount: UInt, pFilter: CValuesRef<*>?, pCallback: CValuesRef<*>?, pContext: CValuesRef<*>?, phDevQuery: CValuesRef<*>?): Int = memScoped { DevCreateObjectQueryFromIds(ObjectType, pszzObjectIds?.getPointer(this), QueryFlags, cRequestedProperties, pRequestedProperties?.getPointer(this), cFilterExpressionCount, pFilter?.getPointer(this), pCallback?.getPointer(this), pContext?.getPointer(this), phDevQuery?.getPointer(this)) }

fun DevCreateObjectQueryFromIdsEx(ObjectType: Int, pszzObjectIds: CPointer<*>?, QueryFlags: UInt, cRequestedProperties: UInt, pRequestedProperties: CPointer<*>?, cFilterExpressionCount: UInt, pFilter: CPointer<*>?, cExtendedParameterCount: UInt, pExtendedParameters: CPointer<*>?, pCallback: CPointer<*>?, pContext: CPointer<*>?, phDevQuery: CPointer<*>?): Int = proc(procs, 5, "api-ms-win-devices-query-l1-1-1.dll", "DevCreateObjectQueryFromIdsEx").toCPointer<CFunction<(Int, Long, Int, Int, Long, Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(ObjectType, address(pszzObjectIds), QueryFlags.toInt(), cRequestedProperties.toInt(), address(pRequestedProperties), cFilterExpressionCount.toInt(), address(pFilter), cExtendedParameterCount.toInt(), address(pExtendedParameters), address(pCallback), address(pContext), address(phDevQuery))

fun DevCreateObjectQueryFromIdsEx(ObjectType: Int, pszzObjectIds: CValuesRef<*>?, QueryFlags: UInt, cRequestedProperties: UInt, pRequestedProperties: CValuesRef<*>?, cFilterExpressionCount: UInt, pFilter: CValuesRef<*>?, cExtendedParameterCount: UInt, pExtendedParameters: CValuesRef<*>?, pCallback: CValuesRef<*>?, pContext: CValuesRef<*>?, phDevQuery: CValuesRef<*>?): Int = memScoped { DevCreateObjectQueryFromIdsEx(ObjectType, pszzObjectIds?.getPointer(this), QueryFlags, cRequestedProperties, pRequestedProperties?.getPointer(this), cFilterExpressionCount, pFilter?.getPointer(this), cExtendedParameterCount, pExtendedParameters?.getPointer(this), pCallback?.getPointer(this), pContext?.getPointer(this), phDevQuery?.getPointer(this)) }

fun DevCloseObjectQuery(hDevQuery: CPointer<*>?): Unit = proc(procs, 6, "api-ms-win-devices-query-l1-1-0.dll", "DevCloseObjectQuery").toCPointer<CFunction<(Long) -> Unit>>()!!(address(hDevQuery))

fun DevCloseObjectQuery(hDevQuery: CValuesRef<*>?): Unit = memScoped { DevCloseObjectQuery(hDevQuery?.getPointer(this)) }

fun DevGetObjects(ObjectType: Int, QueryFlags: UInt, cRequestedProperties: UInt, pRequestedProperties: CPointer<*>?, cFilterExpressionCount: UInt, pFilter: CPointer<*>?, pcObjectCount: CPointer<*>?, ppObjects: CPointer<*>?): Int = proc(procs, 7, "api-ms-win-devices-query-l1-1-0.dll", "DevGetObjects").toCPointer<CFunction<(Int, Int, Int, Long, Int, Long, Long, Long) -> Int>>()!!(ObjectType, QueryFlags.toInt(), cRequestedProperties.toInt(), address(pRequestedProperties), cFilterExpressionCount.toInt(), address(pFilter), address(pcObjectCount), address(ppObjects))

fun DevGetObjects(ObjectType: Int, QueryFlags: UInt, cRequestedProperties: UInt, pRequestedProperties: CValuesRef<*>?, cFilterExpressionCount: UInt, pFilter: CValuesRef<*>?, pcObjectCount: CValuesRef<*>?, ppObjects: CValuesRef<*>?): Int = memScoped { DevGetObjects(ObjectType, QueryFlags, cRequestedProperties, pRequestedProperties?.getPointer(this), cFilterExpressionCount, pFilter?.getPointer(this), pcObjectCount?.getPointer(this), ppObjects?.getPointer(this)) }

fun DevGetObjectsEx(ObjectType: Int, QueryFlags: UInt, cRequestedProperties: UInt, pRequestedProperties: CPointer<*>?, cFilterExpressionCount: UInt, pFilter: CPointer<*>?, cExtendedParameterCount: UInt, pExtendedParameters: CPointer<*>?, pcObjectCount: CPointer<*>?, ppObjects: CPointer<*>?): Int = proc(procs, 8, "api-ms-win-devices-query-l1-1-1.dll", "DevGetObjectsEx").toCPointer<CFunction<(Int, Int, Int, Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(ObjectType, QueryFlags.toInt(), cRequestedProperties.toInt(), address(pRequestedProperties), cFilterExpressionCount.toInt(), address(pFilter), cExtendedParameterCount.toInt(), address(pExtendedParameters), address(pcObjectCount), address(ppObjects))

fun DevGetObjectsEx(ObjectType: Int, QueryFlags: UInt, cRequestedProperties: UInt, pRequestedProperties: CValuesRef<*>?, cFilterExpressionCount: UInt, pFilter: CValuesRef<*>?, cExtendedParameterCount: UInt, pExtendedParameters: CValuesRef<*>?, pcObjectCount: CValuesRef<*>?, ppObjects: CValuesRef<*>?): Int = memScoped { DevGetObjectsEx(ObjectType, QueryFlags, cRequestedProperties, pRequestedProperties?.getPointer(this), cFilterExpressionCount, pFilter?.getPointer(this), cExtendedParameterCount, pExtendedParameters?.getPointer(this), pcObjectCount?.getPointer(this), ppObjects?.getPointer(this)) }

fun DevFreeObjects(cObjectCount: UInt, pObjects: CPointer<*>?): Unit = proc(procs, 9, "api-ms-win-devices-query-l1-1-0.dll", "DevFreeObjects").toCPointer<CFunction<(Int, Long) -> Unit>>()!!(cObjectCount.toInt(), address(pObjects))

fun DevFreeObjects(cObjectCount: UInt, pObjects: CValuesRef<*>?): Unit = memScoped { DevFreeObjects(cObjectCount, pObjects?.getPointer(this)) }

fun DevGetObjectProperties(ObjectType: Int, pszObjectId: CPointer<*>?, QueryFlags: UInt, cRequestedProperties: UInt, pRequestedProperties: CPointer<*>?, pcPropertyCount: CPointer<*>?, ppProperties: CPointer<*>?): Int = proc(procs, 10, "api-ms-win-devices-query-l1-1-0.dll", "DevGetObjectProperties").toCPointer<CFunction<(Int, Long, Int, Int, Long, Long, Long) -> Int>>()!!(ObjectType, address(pszObjectId), QueryFlags.toInt(), cRequestedProperties.toInt(), address(pRequestedProperties), address(pcPropertyCount), address(ppProperties))

fun DevGetObjectProperties(ObjectType: Int, pszObjectId: CValuesRef<*>?, QueryFlags: UInt, cRequestedProperties: UInt, pRequestedProperties: CValuesRef<*>?, pcPropertyCount: CValuesRef<*>?, ppProperties: CValuesRef<*>?): Int = memScoped { DevGetObjectProperties(ObjectType, pszObjectId?.getPointer(this), QueryFlags, cRequestedProperties, pRequestedProperties?.getPointer(this), pcPropertyCount?.getPointer(this), ppProperties?.getPointer(this)) }

fun DevGetObjectPropertiesEx(ObjectType: Int, pszObjectId: CPointer<*>?, QueryFlags: UInt, cRequestedProperties: UInt, pRequestedProperties: CPointer<*>?, cExtendedParameterCount: UInt, pExtendedParameters: CPointer<*>?, pcPropertyCount: CPointer<*>?, ppProperties: CPointer<*>?): Int = proc(procs, 11, "api-ms-win-devices-query-l1-1-1.dll", "DevGetObjectPropertiesEx").toCPointer<CFunction<(Int, Long, Int, Int, Long, Int, Long, Long, Long) -> Int>>()!!(ObjectType, address(pszObjectId), QueryFlags.toInt(), cRequestedProperties.toInt(), address(pRequestedProperties), cExtendedParameterCount.toInt(), address(pExtendedParameters), address(pcPropertyCount), address(ppProperties))

fun DevGetObjectPropertiesEx(ObjectType: Int, pszObjectId: CValuesRef<*>?, QueryFlags: UInt, cRequestedProperties: UInt, pRequestedProperties: CValuesRef<*>?, cExtendedParameterCount: UInt, pExtendedParameters: CValuesRef<*>?, pcPropertyCount: CValuesRef<*>?, ppProperties: CValuesRef<*>?): Int = memScoped { DevGetObjectPropertiesEx(ObjectType, pszObjectId?.getPointer(this), QueryFlags, cRequestedProperties, pRequestedProperties?.getPointer(this), cExtendedParameterCount, pExtendedParameters?.getPointer(this), pcPropertyCount?.getPointer(this), ppProperties?.getPointer(this)) }

fun DevFreeObjectProperties(cPropertyCount: UInt, pProperties: CPointer<*>?): Unit = proc(procs, 12, "api-ms-win-devices-query-l1-1-0.dll", "DevFreeObjectProperties").toCPointer<CFunction<(Int, Long) -> Unit>>()!!(cPropertyCount.toInt(), address(pProperties))

fun DevFreeObjectProperties(cPropertyCount: UInt, pProperties: CValuesRef<*>?): Unit = memScoped { DevFreeObjectProperties(cPropertyCount, pProperties?.getPointer(this)) }

fun DevFindProperty(pKey: CPointer<*>?, Store: Int, pszLocaleName: CPointer<*>?, cProperties: UInt, pProperties: CPointer<*>?): COpaquePointer? = proc(procs, 13, "api-ms-win-devices-query-l1-1-0.dll", "DevFindProperty").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Long>>()!!(address(pKey), Store, address(pszLocaleName), cProperties.toInt(), address(pProperties)).toCPointer<COpaque>()

fun DevFindProperty(pKey: CValuesRef<*>?, Store: Int, pszLocaleName: CValuesRef<*>?, cProperties: UInt, pProperties: CValuesRef<*>?): COpaquePointer? = memScoped { DevFindProperty(pKey?.getPointer(this), Store, pszLocaleName?.getPointer(this), cProperties, pProperties?.getPointer(this)) }

class DEVPROP_FILTER_EXPRESSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var Operator: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Property: windows.win32.devices.properties.DEVPROPERTY get() = memberAt(8L)
}

typealias DEVPROP_OPERATOR = UInt

const val DEVPROP_OPERATOR_MODIFIER_NOT: UInt = 0x10000u

const val DEVPROP_OPERATOR_MODIFIER_IGNORE_CASE: UInt = 0x20000u

const val DEVPROP_OPERATOR_NONE: UInt = 0x0u

const val DEVPROP_OPERATOR_EXISTS: UInt = 0x1u

const val DEVPROP_OPERATOR_NOT_EXISTS: UInt = 0x10001u

const val DEVPROP_OPERATOR_EQUALS: UInt = 0x2u

const val DEVPROP_OPERATOR_NOT_EQUALS: UInt = 0x10002u

const val DEVPROP_OPERATOR_GREATER_THAN: UInt = 0x3u

const val DEVPROP_OPERATOR_LESS_THAN: UInt = 0x4u

const val DEVPROP_OPERATOR_GREATER_THAN_EQUALS: UInt = 0x5u

const val DEVPROP_OPERATOR_LESS_THAN_EQUALS: UInt = 0x6u

const val DEVPROP_OPERATOR_EQUALS_IGNORE_CASE: UInt = 0x20002u

const val DEVPROP_OPERATOR_NOT_EQUALS_IGNORE_CASE: UInt = 0x30002u

const val DEVPROP_OPERATOR_BITWISE_AND: UInt = 0x7u

const val DEVPROP_OPERATOR_BITWISE_OR: UInt = 0x8u

const val DEVPROP_OPERATOR_BEGINS_WITH: UInt = 0x9u

const val DEVPROP_OPERATOR_ENDS_WITH: UInt = 0xau

const val DEVPROP_OPERATOR_CONTAINS: UInt = 0xbu

const val DEVPROP_OPERATOR_BEGINS_WITH_IGNORE_CASE: UInt = 0x20009u

const val DEVPROP_OPERATOR_ENDS_WITH_IGNORE_CASE: UInt = 0x2000au

const val DEVPROP_OPERATOR_CONTAINS_IGNORE_CASE: UInt = 0x2000bu

const val DEVPROP_OPERATOR_LIST_CONTAINS: UInt = 0x1000u

const val DEVPROP_OPERATOR_LIST_ELEMENT_BEGINS_WITH: UInt = 0x2000u

const val DEVPROP_OPERATOR_LIST_ELEMENT_ENDS_WITH: UInt = 0x3000u

const val DEVPROP_OPERATOR_LIST_ELEMENT_CONTAINS: UInt = 0x4000u

const val DEVPROP_OPERATOR_LIST_CONTAINS_IGNORE_CASE: UInt = 0x21000u

const val DEVPROP_OPERATOR_LIST_ELEMENT_BEGINS_WITH_IGNORE_CASE: UInt = 0x22000u

const val DEVPROP_OPERATOR_LIST_ELEMENT_ENDS_WITH_IGNORE_CASE: UInt = 0x23000u

const val DEVPROP_OPERATOR_LIST_ELEMENT_CONTAINS_IGNORE_CASE: UInt = 0x24000u

const val DEVPROP_OPERATOR_AND_OPEN: UInt = 0x100000u

const val DEVPROP_OPERATOR_AND_CLOSE: UInt = 0x200000u

const val DEVPROP_OPERATOR_OR_OPEN: UInt = 0x300000u

const val DEVPROP_OPERATOR_OR_CLOSE: UInt = 0x400000u

const val DEVPROP_OPERATOR_NOT_OPEN: UInt = 0x500000u

const val DEVPROP_OPERATOR_NOT_CLOSE: UInt = 0x600000u

const val DEVPROP_OPERATOR_ARRAY_CONTAINS: UInt = 0x10000000u

const val DEVPROP_OPERATOR_MASK_EVAL: UInt = 0xfffu

const val DEVPROP_OPERATOR_MASK_LIST: UInt = 0xf000u

const val DEVPROP_OPERATOR_MASK_MODIFIER: UInt = 0xf0000u

const val DEVPROP_OPERATOR_MASK_NOT_LOGICAL: UInt = 0xf00fffffu

const val DEVPROP_OPERATOR_MASK_LOGICAL: UInt = 0xff00000u

const val DEVPROP_OPERATOR_MASK_ARRAY: UInt = 0xf0000000u

class DEV_OBJECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var ObjectType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var pszObjectId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cPropertyCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pProperties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias DEV_OBJECT_TYPE = Int

const val DevObjectTypeUnknown: Int = 0

const val DevObjectTypeDeviceInterface: Int = 1

const val DevObjectTypeDeviceContainer: Int = 2

const val DevObjectTypeDevice: Int = 3

const val DevObjectTypeDeviceInterfaceClass: Int = 4

const val DevObjectTypeAEP: Int = 5

const val DevObjectTypeAEPContainer: Int = 6

const val DevObjectTypeDeviceInstallerClass: Int = 7

const val DevObjectTypeDeviceInterfaceDisplay: Int = 8

const val DevObjectTypeDeviceContainerDisplay: Int = 9

const val DevObjectTypeAEPService: Int = 10

const val DevObjectTypeDevicePanel: Int = 11

const val DevObjectTypeAEPProtocol: Int = 12

typealias DEV_QUERY_FLAGS = Int

const val DevQueryFlagNone: Int = 0

const val DevQueryFlagUpdateResults: Int = 1

const val DevQueryFlagAllProperties: Int = 2

const val DevQueryFlagLocalize: Int = 4

const val DevQueryFlagAsyncClose: Int = 8

class DEV_QUERY_PARAMETER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val Key: windows.win32.foundation.DEVPROPKEY get() = memberAt(0L)
    var Type: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var BufferSize: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Buffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

typealias DEV_QUERY_RESULT_ACTION = Int

const val DevQueryResultStateChange: Int = 0

const val DevQueryResultAdd: Int = 1

const val DevQueryResultUpdate: Int = 2

const val DevQueryResultRemove: Int = 3

class DEV_QUERY_RESULT_ACTION_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    class _DEV_QUERY_RESULT_UPDATE_PAYLOAD(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(32, 8)

        var State: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        val DeviceObject: DEV_OBJECT get() = memberAt(0L)
    }

    var Action: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Data: _DEV_QUERY_RESULT_UPDATE_PAYLOAD get() = memberAt(8L)
}

typealias DEV_QUERY_STATE = Int

const val DevQueryStateInitialized: Int = 0

const val DevQueryStateEnumCompleted: Int = 1

const val DevQueryStateAborted: Int = 2

const val DevQueryStateClosed: Int = 3

typealias HDEVQUERY = COpaquePointer?

