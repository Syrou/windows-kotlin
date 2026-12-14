@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.windowssync

import kotlinx.cinterop.*
import windows.runtime.*

const val SYNC_VERSION_FLAG_FROM_FEED: UInt = 0x1u

const val SYNC_VERSION_FLAG_HAS_BY: UInt = 0x2u

const val SYNC_SERIALIZE_REPLICA_KEY_MAP: UInt = 0x1u

const val SYNC_FILTER_INFO_FLAG_ITEM_LIST: UInt = 0x1u

const val SYNC_FILTER_INFO_FLAG_CHANGE_UNIT_LIST: UInt = 0x2u

const val SYNC_FILTER_INFO_FLAG_CUSTOM: UInt = 0x4u

const val SYNC_FILTER_INFO_COMBINED: UInt = 0x8u

const val SYNC_CHANGE_FLAG_DELETED: UInt = 0x1u

const val SYNC_CHANGE_FLAG_DOES_NOT_EXIST: UInt = 0x2u

const val SYNC_CHANGE_FLAG_GHOST: UInt = 0x4u

const val SCC_DEFAULT: UInt = 0x0u

const val SCC_CAN_CREATE_WITHOUT_UI: UInt = 0x1u

const val SCC_CAN_MODIFY_WITHOUT_UI: UInt = 0x2u

const val SCC_CREATE_NOT_SUPPORTED: UInt = 0x4u

const val SCC_MODIFY_NOT_SUPPORTED: UInt = 0x8u

const val SPC_DEFAULT: UInt = 0x0u

const val SYNC_PROVIDER_STATE_ENABLED: UInt = 0x1u

const val SYNC_PROVIDER_STATE_DIRTY: UInt = 0x2u

const val SYNC_PROVIDER_CONFIGURATION_VERSION: UInt = 0x1u

const val SYNC_PROVIDER_CONFIGUI_CONFIGURATION_VERSION: UInt = 0x1u

const val SYNC_32_BIT_SUPPORTED: UInt = 0x1u

const val SYNC_64_BIT_SUPPORTED: UInt = 0x2u

val PKEY_PROVIDER_INSTANCEID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x84179e61u, 0x60f6u, 0x4c1cu, 0x88edf1c531b32bdauL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_PROVIDER_CLSID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x84179e61u, 0x60f6u, 0x4c1cu, 0x88edf1c531b32bdauL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_PROVIDER_CONFIGUI: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x84179e61u, 0x60f6u, 0x4c1cu, 0x88edf1c531b32bdauL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_PROVIDER_CONTENTTYPE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x84179e61u, 0x60f6u, 0x4c1cu, 0x88edf1c531b32bdauL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_PROVIDER_CAPABILITIES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x84179e61u, 0x60f6u, 0x4c1cu, 0x88edf1c531b32bdauL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_PROVIDER_SUPPORTED_ARCHITECTURE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x84179e61u, 0x60f6u, 0x4c1cu, 0x88edf1c531b32bdauL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_PROVIDER_NAME: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x84179e61u, 0x60f6u, 0x4c1cu, 0x88edf1c531b32bdauL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_PROVIDER_DESCRIPTION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x84179e61u, 0x60f6u, 0x4c1cu, 0x88edf1c531b32bdauL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_PROVIDER_TOOLTIPS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x84179e61u, 0x60f6u, 0x4c1cu, 0x88edf1c531b32bdauL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val PKEY_PROVIDER_ICON: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x84179e61u, 0x60f6u, 0x4c1cu, 0x88edf1c531b32bdauL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val PKEY_CONFIGUI_INSTANCEID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x554b24eau, 0xe8e3u, 0x45bau, 0x9352dfb561e171e4uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_CONFIGUI_CLSID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x554b24eau, 0xe8e3u, 0x45bau, 0x9352dfb561e171e4uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_CONFIGUI_CONTENTTYPE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x554b24eau, 0xe8e3u, 0x45bau, 0x9352dfb561e171e4uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_CONFIGUI_CAPABILITIES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x554b24eau, 0xe8e3u, 0x45bau, 0x9352dfb561e171e4uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_CONFIGUI_SUPPORTED_ARCHITECTURE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x554b24eau, 0xe8e3u, 0x45bau, 0x9352dfb561e171e4uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_CONFIGUI_IS_GLOBAL: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x554b24eau, 0xe8e3u, 0x45bau, 0x9352dfb561e171e4uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_CONFIGUI_NAME: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x554b24eau, 0xe8e3u, 0x45bau, 0x9352dfb561e171e4uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_CONFIGUI_DESCRIPTION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x554b24eau, 0xe8e3u, 0x45bau, 0x9352dfb561e171e4uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_CONFIGUI_TOOLTIPS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x554b24eau, 0xe8e3u, 0x45bau, 0x9352dfb561e171e4uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val PKEY_CONFIGUI_ICON: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x554b24eau, 0xe8e3u, 0x45bau, 0x9352dfb561e171e4uL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val PKEY_CONFIGUI_MENUITEM_NOUI: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x554b24eau, 0xe8e3u, 0x45bau, 0x9352dfb561e171e4uL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val PKEY_CONFIGUI_MENUITEM: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x554b24eau, 0xe8e3u, 0x45bau, 0x9352dfb561e171e4uL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

typealias CONFLICT_RESOLUTION_POLICY = Int

const val CRP_NONE: Int = 0

const val CRP_DESTINATION_PROVIDER_WINS: Int = 1

const val CRP_SOURCE_PROVIDER_WINS: Int = 2

const val CRP_LAST: Int = 3

typealias CONSTRAINT_CONFLICT_REASON = Int

const val CCR_OTHER: Int = 0

const val CCR_COLLISION: Int = 1

const val CCR_NOPARENT: Int = 2

const val CCR_IDENTITY: Int = 3

typealias FILTERING_TYPE = Int

const val FT_CURRENT_ITEMS_ONLY: Int = 0

const val FT_CURRENT_ITEMS_AND_VERSIONS_FOR_MOVED_OUT_ITEMS: Int = 1

typealias FILTER_COMBINATION_TYPE = Int

const val FCT_INTERSECTION: Int = 0

private fun abiIAsynchronousDataRetriever_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsynchronousDataRetriever_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsynchronousDataRetriever_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsynchronousDataRetriever_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAsynchronousDataRetriever(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetIdParameters(pIdParameters: CPointer<*>?): Int = checkHresult(abiIAsynchronousDataRetriever_3(ptr, pIdParameters))
    fun GetIdParameters(pIdParameters: CValuesRef<*>?): Int = memScoped { GetIdParameters(pIdParameters?.getPointer(this)) }
    fun RegisterCallback(pDataRetrieverCallback: CPointer<*>?): Int = checkHresult(abiIAsynchronousDataRetriever_4(ptr, pDataRetrieverCallback))
    fun RegisterCallback(pDataRetrieverCallback: CValuesRef<*>?): Int = memScoped { RegisterCallback(pDataRetrieverCallback?.getPointer(this)) }
    fun RevokeCallback(pDataRetrieverCallback: CPointer<*>?): Int = checkHresult(abiIAsynchronousDataRetriever_5(ptr, pDataRetrieverCallback))
    fun RevokeCallback(pDataRetrieverCallback: CValuesRef<*>?): Int = memScoped { RevokeCallback(pDataRetrieverCallback?.getPointer(this)) }
    fun LoadChangeData(pLoadChangeContext: CPointer<*>?): Int = checkHresult(abiIAsynchronousDataRetriever_6(ptr, pLoadChangeContext))
    fun LoadChangeData(pLoadChangeContext: CValuesRef<*>?): Int = memScoped { LoadChangeData(pLoadChangeContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9fc7e470u, 0x61eau, 0x4a88u, 0x9be4df56a27cfef2uL)
    }
}

interface IAsynchronousDataRetrieverImpl {
    fun GetIdParameters(pIdParameters: COpaquePointer?): Int
    fun RegisterCallback(pDataRetrieverCallback: COpaquePointer?): Int
    fun RevokeCallback(pDataRetrieverCallback: COpaquePointer?): Int
    fun LoadChangeData(pLoadChangeContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9fc7e470u, 0x61eau, 0x4a88u, 0x9be4df56a27cfef2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9fc7e470u, 0x61eau, 0x4a88u, 0x9be4df56a27cfef2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAsynchronousDataRetrieverImpl).GetIdParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAsynchronousDataRetrieverImpl).RegisterCallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAsynchronousDataRetrieverImpl).RevokeCallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAsynchronousDataRetrieverImpl).LoadChangeData(a0) } },
            ))
        }
    }
}

private fun abiIChangeConflict_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChangeConflict_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChangeConflict_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChangeConflict_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChangeConflict_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChangeConflict_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIChangeConflict_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIChangeConflict_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IChangeConflict(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDestinationProviderConflictingChange(ppConflictingChange: CPointer<*>?): Int = checkHresult(abiIChangeConflict_3(ptr, ppConflictingChange))
    fun GetDestinationProviderConflictingChange(ppConflictingChange: CValuesRef<*>?): Int = memScoped { GetDestinationProviderConflictingChange(ppConflictingChange?.getPointer(this)) }
    fun GetSourceProviderConflictingChange(ppConflictingChange: CPointer<*>?): Int = checkHresult(abiIChangeConflict_4(ptr, ppConflictingChange))
    fun GetSourceProviderConflictingChange(ppConflictingChange: CValuesRef<*>?): Int = memScoped { GetSourceProviderConflictingChange(ppConflictingChange?.getPointer(this)) }
    fun GetDestinationProviderConflictingData(ppConflictingData: CPointer<*>?): Int = checkHresult(abiIChangeConflict_5(ptr, ppConflictingData))
    fun GetDestinationProviderConflictingData(ppConflictingData: CValuesRef<*>?): Int = memScoped { GetDestinationProviderConflictingData(ppConflictingData?.getPointer(this)) }
    fun GetSourceProviderConflictingData(ppConflictingData: CPointer<*>?): Int = checkHresult(abiIChangeConflict_6(ptr, ppConflictingData))
    fun GetSourceProviderConflictingData(ppConflictingData: CValuesRef<*>?): Int = memScoped { GetSourceProviderConflictingData(ppConflictingData?.getPointer(this)) }
    fun GetResolveActionForChange(pResolveAction: CPointer<*>?): Int = checkHresult(abiIChangeConflict_7(ptr, pResolveAction))
    fun GetResolveActionForChange(pResolveAction: CValuesRef<*>?): Int = memScoped { GetResolveActionForChange(pResolveAction?.getPointer(this)) }
    fun SetResolveActionForChange(resolveAction: Int): Int = checkHresult(abiIChangeConflict_8(ptr, resolveAction))
    fun GetResolveActionForChangeUnit(pChangeUnit: CPointer<*>?, pResolveAction: CPointer<*>?): Int = checkHresult(abiIChangeConflict_9(ptr, pChangeUnit, pResolveAction))
    fun GetResolveActionForChangeUnit(pChangeUnit: CValuesRef<*>?, pResolveAction: CValuesRef<*>?): Int = memScoped { GetResolveActionForChangeUnit(pChangeUnit?.getPointer(this), pResolveAction?.getPointer(this)) }
    fun SetResolveActionForChangeUnit(pChangeUnit: CPointer<*>?, resolveAction: Int): Int = checkHresult(abiIChangeConflict_10(ptr, pChangeUnit, resolveAction))
    fun SetResolveActionForChangeUnit(pChangeUnit: CValuesRef<*>?, resolveAction: Int): Int = memScoped { SetResolveActionForChangeUnit(pChangeUnit?.getPointer(this), resolveAction) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x14ebf97u, 0x9f20u, 0x4f7au, 0xbdd425979c77c002uL)
    }
}

interface IChangeConflictImpl {
    fun GetDestinationProviderConflictingChange(ppConflictingChange: COpaquePointer?): Int
    fun GetSourceProviderConflictingChange(ppConflictingChange: COpaquePointer?): Int
    fun GetDestinationProviderConflictingData(ppConflictingData: COpaquePointer?): Int
    fun GetSourceProviderConflictingData(ppConflictingData: COpaquePointer?): Int
    fun GetResolveActionForChange(pResolveAction: COpaquePointer?): Int
    fun SetResolveActionForChange(resolveAction: Int): Int
    fun GetResolveActionForChangeUnit(pChangeUnit: COpaquePointer?, pResolveAction: COpaquePointer?): Int
    fun SetResolveActionForChangeUnit(pChangeUnit: COpaquePointer?, resolveAction: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x14ebf97u, 0x9f20u, 0x4f7au, 0xbdd425979c77c002uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x14ebf97u, 0x9f20u, 0x4f7au, 0xbdd425979c77c002uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IChangeConflictImpl).GetDestinationProviderConflictingChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IChangeConflictImpl).GetSourceProviderConflictingChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IChangeConflictImpl).GetDestinationProviderConflictingData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IChangeConflictImpl).GetSourceProviderConflictingData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IChangeConflictImpl).GetResolveActionForChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IChangeConflictImpl).SetResolveActionForChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IChangeConflictImpl).GetResolveActionForChangeUnit(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IChangeConflictImpl).SetResolveActionForChangeUnit(a0, a1) } },
            ))
        }
    }
}

private fun abiIChangeUnitException_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIChangeUnitException_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIChangeUnitException_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IChangeUnitException(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetItemId(pbItemId: CPointer<*>?, pcbIdSize: CPointer<*>?): Int = checkHresult(abiIChangeUnitException_3(ptr, pbItemId, pcbIdSize))
    fun GetItemId(pbItemId: CValuesRef<*>?, pcbIdSize: CValuesRef<*>?): Int = memScoped { GetItemId(pbItemId?.getPointer(this), pcbIdSize?.getPointer(this)) }
    fun GetChangeUnitId(pbChangeUnitId: CPointer<*>?, pcbIdSize: CPointer<*>?): Int = checkHresult(abiIChangeUnitException_4(ptr, pbChangeUnitId, pcbIdSize))
    fun GetChangeUnitId(pbChangeUnitId: CValuesRef<*>?, pcbIdSize: CValuesRef<*>?): Int = memScoped { GetChangeUnitId(pbChangeUnitId?.getPointer(this), pcbIdSize?.getPointer(this)) }
    fun GetClockVector(riid: CPointer<*>?, ppUnk: CPointer<*>?): Int = checkHresult(abiIChangeUnitException_5(ptr, riid, ppUnk))
    fun GetClockVector(riid: CValuesRef<*>?, ppUnk: CValuesRef<*>?): Int = memScoped { GetClockVector(riid?.getPointer(this), ppUnk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd7ee7cu, 0xfec0u, 0x4021u, 0x99eef0e5348f2a5fuL)
    }
}

interface IChangeUnitExceptionImpl {
    fun GetItemId(pbItemId: COpaquePointer?, pcbIdSize: COpaquePointer?): Int
    fun GetChangeUnitId(pbChangeUnitId: COpaquePointer?, pcbIdSize: COpaquePointer?): Int
    fun GetClockVector(riid: COpaquePointer?, ppUnk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd7ee7cu, 0xfec0u, 0x4021u, 0x99eef0e5348f2a5fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcd7ee7cu, 0xfec0u, 0x4021u, 0x99eef0e5348f2a5fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IChangeUnitExceptionImpl).GetItemId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IChangeUnitExceptionImpl).GetChangeUnitId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IChangeUnitExceptionImpl).GetClockVector(a0, a1) } },
            ))
        }
    }
}

private fun abiIChangeUnitListFilterInfo_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIChangeUnitListFilterInfo_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChangeUnitListFilterInfo_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IChangeUnitListFilterInfo(ptr: COpaquePointer) : ISyncFilterInfo(ptr) {
    fun Initialize(ppbChangeUnitIds: CPointer<*>?, dwChangeUnitCount: UInt): Int = checkHresult(abiIChangeUnitListFilterInfo_4(ptr, ppbChangeUnitIds, dwChangeUnitCount))
    fun Initialize(ppbChangeUnitIds: CValuesRef<*>?, dwChangeUnitCount: UInt): Int = memScoped { Initialize(ppbChangeUnitIds?.getPointer(this), dwChangeUnitCount) }
    fun GetChangeUnitIdCount(pdwChangeUnitIdCount: CPointer<*>?): Int = checkHresult(abiIChangeUnitListFilterInfo_5(ptr, pdwChangeUnitIdCount))
    fun GetChangeUnitIdCount(pdwChangeUnitIdCount: CValuesRef<*>?): Int = memScoped { GetChangeUnitIdCount(pdwChangeUnitIdCount?.getPointer(this)) }
    fun GetChangeUnitId(dwChangeUnitIdIndex: UInt, pbChangeUnitId: CPointer<*>?, pcbIdSize: CPointer<*>?): Int = checkHresult(abiIChangeUnitListFilterInfo_6(ptr, dwChangeUnitIdIndex, pbChangeUnitId, pcbIdSize))
    fun GetChangeUnitId(dwChangeUnitIdIndex: UInt, pbChangeUnitId: CValuesRef<*>?, pcbIdSize: CValuesRef<*>?): Int = memScoped { GetChangeUnitId(dwChangeUnitIdIndex, pbChangeUnitId?.getPointer(this), pcbIdSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2837671u, 0xbdfu, 0x43fau, 0xb502232375fb50c2uL)
    }
}

interface IChangeUnitListFilterInfoImpl : ISyncFilterInfoImpl {
    fun Initialize(ppbChangeUnitIds: COpaquePointer?, dwChangeUnitCount: UInt): Int
    fun GetChangeUnitIdCount(pdwChangeUnitIdCount: COpaquePointer?): Int
    fun GetChangeUnitId(dwChangeUnitIdIndex: UInt, pbChangeUnitId: COpaquePointer?, pcbIdSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2837671u, 0xbdfu, 0x43fau, 0xb502232375fb50c2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2837671u, 0xbdfu, 0x43fau, 0xb502232375fb50c2uL), guidOf(0x794eaaf8u, 0x3f2eu, 0x47e6u, 0x972817e6fcf94cb7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IChangeUnitListFilterInfoImpl).Serialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IChangeUnitListFilterInfoImpl).Initialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IChangeUnitListFilterInfoImpl).GetChangeUnitIdCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IChangeUnitListFilterInfoImpl).GetChangeUnitId(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIClockVector_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIClockVector_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IClockVector(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetClockVectorElements(riid: CPointer<*>?, ppiEnumClockVector: CPointer<*>?): Int = checkHresult(abiIClockVector_3(ptr, riid, ppiEnumClockVector))
    fun GetClockVectorElements(riid: CValuesRef<*>?, ppiEnumClockVector: CValuesRef<*>?): Int = memScoped { GetClockVectorElements(riid?.getPointer(this), ppiEnumClockVector?.getPointer(this)) }
    fun GetClockVectorElementCount(pdwCount: CPointer<*>?): Int = checkHresult(abiIClockVector_4(ptr, pdwCount))
    fun GetClockVectorElementCount(pdwCount: CValuesRef<*>?): Int = memScoped { GetClockVectorElementCount(pdwCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x14b2274au, 0x8698u, 0x4cc6u, 0x9333f89bd1d47bc4uL)
    }
}

interface IClockVectorImpl {
    fun GetClockVectorElements(riid: COpaquePointer?, ppiEnumClockVector: COpaquePointer?): Int
    fun GetClockVectorElementCount(pdwCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x14b2274au, 0x8698u, 0x4cc6u, 0x9333f89bd1d47bc4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x14b2274au, 0x8698u, 0x4cc6u, 0x9333f89bd1d47bc4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IClockVectorImpl).GetClockVectorElements(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IClockVectorImpl).GetClockVectorElementCount(a0) } },
            ))
        }
    }
}

private fun abiIClockVectorElement_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClockVectorElement_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IClockVectorElement(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetReplicaKey(pdwReplicaKey: CPointer<*>?): Int = checkHresult(abiIClockVectorElement_3(ptr, pdwReplicaKey))
    fun GetReplicaKey(pdwReplicaKey: CValuesRef<*>?): Int = memScoped { GetReplicaKey(pdwReplicaKey?.getPointer(this)) }
    fun GetTickCount(pullTickCount: CPointer<*>?): Int = checkHresult(abiIClockVectorElement_4(ptr, pullTickCount))
    fun GetTickCount(pullTickCount: CValuesRef<*>?): Int = memScoped { GetTickCount(pullTickCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe71c4250u, 0xadf8u, 0x4a07u, 0x8fae5669596909c1uL)
    }
}

interface IClockVectorElementImpl {
    fun GetReplicaKey(pdwReplicaKey: COpaquePointer?): Int
    fun GetTickCount(pullTickCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe71c4250u, 0xadf8u, 0x4a07u, 0x8fae5669596909c1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe71c4250u, 0xadf8u, 0x4a07u, 0x8fae5669596909c1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IClockVectorElementImpl).GetReplicaKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IClockVectorElementImpl).GetTickCount(a0) } },
            ))
        }
    }
}

private fun abiICombinedFilterInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICombinedFilterInfo_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiICombinedFilterInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ICombinedFilterInfo(ptr: COpaquePointer) : ISyncFilterInfo(ptr) {
    fun GetFilterCount(pdwFilterCount: CPointer<*>?): Int = checkHresult(abiICombinedFilterInfo_4(ptr, pdwFilterCount))
    fun GetFilterCount(pdwFilterCount: CValuesRef<*>?): Int = memScoped { GetFilterCount(pdwFilterCount?.getPointer(this)) }
    fun GetFilterInfo(dwFilterIndex: UInt, ppIFilterInfo: CPointer<*>?): Int = checkHresult(abiICombinedFilterInfo_5(ptr, dwFilterIndex, ppIFilterInfo))
    fun GetFilterInfo(dwFilterIndex: UInt, ppIFilterInfo: CValuesRef<*>?): Int = memScoped { GetFilterInfo(dwFilterIndex, ppIFilterInfo?.getPointer(this)) }
    fun GetFilterCombinationType(pFilterCombinationType: CPointer<*>?): Int = checkHresult(abiICombinedFilterInfo_6(ptr, pFilterCombinationType))
    fun GetFilterCombinationType(pFilterCombinationType: CValuesRef<*>?): Int = memScoped { GetFilterCombinationType(pFilterCombinationType?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11f9de71u, 0x2818u, 0x4779u, 0xb2ac42d450565f45uL)
    }
}

interface ICombinedFilterInfoImpl : ISyncFilterInfoImpl {
    fun GetFilterCount(pdwFilterCount: COpaquePointer?): Int
    fun GetFilterInfo(dwFilterIndex: UInt, ppIFilterInfo: COpaquePointer?): Int
    fun GetFilterCombinationType(pFilterCombinationType: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11f9de71u, 0x2818u, 0x4779u, 0xb2ac42d450565f45uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x11f9de71u, 0x2818u, 0x4779u, 0xb2ac42d450565f45uL), guidOf(0x794eaaf8u, 0x3f2eu, 0x47e6u, 0x972817e6fcf94cb7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICombinedFilterInfoImpl).Serialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICombinedFilterInfoImpl).GetFilterCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICombinedFilterInfoImpl).GetFilterInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICombinedFilterInfoImpl).GetFilterCombinationType(a0) } },
            ))
        }
    }
}

private fun abiIConstraintConflict_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConstraintConflict_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConstraintConflict_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConstraintConflict_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConstraintConflict_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConstraintConflict_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConstraintConflict_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConstraintConflict_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIConstraintConflict_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIConstraintConflict_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIConstraintConflict_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConstraintConflict_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IConstraintConflict(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDestinationProviderConflictingChange(ppConflictingChange: CPointer<*>?): Int = checkHresult(abiIConstraintConflict_3(ptr, ppConflictingChange))
    fun GetDestinationProviderConflictingChange(ppConflictingChange: CValuesRef<*>?): Int = memScoped { GetDestinationProviderConflictingChange(ppConflictingChange?.getPointer(this)) }
    fun GetSourceProviderConflictingChange(ppConflictingChange: CPointer<*>?): Int = checkHresult(abiIConstraintConflict_4(ptr, ppConflictingChange))
    fun GetSourceProviderConflictingChange(ppConflictingChange: CValuesRef<*>?): Int = memScoped { GetSourceProviderConflictingChange(ppConflictingChange?.getPointer(this)) }
    fun GetDestinationProviderOriginalChange(ppOriginalChange: CPointer<*>?): Int = checkHresult(abiIConstraintConflict_5(ptr, ppOriginalChange))
    fun GetDestinationProviderOriginalChange(ppOriginalChange: CValuesRef<*>?): Int = memScoped { GetDestinationProviderOriginalChange(ppOriginalChange?.getPointer(this)) }
    fun GetDestinationProviderConflictingData(ppConflictingData: CPointer<*>?): Int = checkHresult(abiIConstraintConflict_6(ptr, ppConflictingData))
    fun GetDestinationProviderConflictingData(ppConflictingData: CValuesRef<*>?): Int = memScoped { GetDestinationProviderConflictingData(ppConflictingData?.getPointer(this)) }
    fun GetSourceProviderConflictingData(ppConflictingData: CPointer<*>?): Int = checkHresult(abiIConstraintConflict_7(ptr, ppConflictingData))
    fun GetSourceProviderConflictingData(ppConflictingData: CValuesRef<*>?): Int = memScoped { GetSourceProviderConflictingData(ppConflictingData?.getPointer(this)) }
    fun GetDestinationProviderOriginalData(ppOriginalData: CPointer<*>?): Int = checkHresult(abiIConstraintConflict_8(ptr, ppOriginalData))
    fun GetDestinationProviderOriginalData(ppOriginalData: CValuesRef<*>?): Int = memScoped { GetDestinationProviderOriginalData(ppOriginalData?.getPointer(this)) }
    fun GetConstraintResolveActionForChange(pConstraintResolveAction: CPointer<*>?): Int = checkHresult(abiIConstraintConflict_9(ptr, pConstraintResolveAction))
    fun GetConstraintResolveActionForChange(pConstraintResolveAction: CValuesRef<*>?): Int = memScoped { GetConstraintResolveActionForChange(pConstraintResolveAction?.getPointer(this)) }
    fun SetConstraintResolveActionForChange(constraintResolveAction: Int): Int = checkHresult(abiIConstraintConflict_10(ptr, constraintResolveAction))
    fun GetConstraintResolveActionForChangeUnit(pChangeUnit: CPointer<*>?, pConstraintResolveAction: CPointer<*>?): Int = checkHresult(abiIConstraintConflict_11(ptr, pChangeUnit, pConstraintResolveAction))
    fun GetConstraintResolveActionForChangeUnit(pChangeUnit: CValuesRef<*>?, pConstraintResolveAction: CValuesRef<*>?): Int = memScoped { GetConstraintResolveActionForChangeUnit(pChangeUnit?.getPointer(this), pConstraintResolveAction?.getPointer(this)) }
    fun SetConstraintResolveActionForChangeUnit(pChangeUnit: CPointer<*>?, constraintResolveAction: Int): Int = checkHresult(abiIConstraintConflict_12(ptr, pChangeUnit, constraintResolveAction))
    fun SetConstraintResolveActionForChangeUnit(pChangeUnit: CValuesRef<*>?, constraintResolveAction: Int): Int = memScoped { SetConstraintResolveActionForChangeUnit(pChangeUnit?.getPointer(this), constraintResolveAction) }
    fun GetConstraintConflictReason(pConstraintConflictReason: CPointer<*>?): Int = checkHresult(abiIConstraintConflict_13(ptr, pConstraintConflictReason))
    fun GetConstraintConflictReason(pConstraintConflictReason: CValuesRef<*>?): Int = memScoped { GetConstraintConflictReason(pConstraintConflictReason?.getPointer(this)) }
    fun IsTemporary(): Int = checkHresult(abiIConstraintConflict_14(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2302eu, 0x1cf8u, 0x4835u, 0xb85fb7ca4f799e0auL)
    }
}

interface IConstraintConflictImpl {
    fun GetDestinationProviderConflictingChange(ppConflictingChange: COpaquePointer?): Int
    fun GetSourceProviderConflictingChange(ppConflictingChange: COpaquePointer?): Int
    fun GetDestinationProviderOriginalChange(ppOriginalChange: COpaquePointer?): Int
    fun GetDestinationProviderConflictingData(ppConflictingData: COpaquePointer?): Int
    fun GetSourceProviderConflictingData(ppConflictingData: COpaquePointer?): Int
    fun GetDestinationProviderOriginalData(ppOriginalData: COpaquePointer?): Int
    fun GetConstraintResolveActionForChange(pConstraintResolveAction: COpaquePointer?): Int
    fun SetConstraintResolveActionForChange(constraintResolveAction: Int): Int
    fun GetConstraintResolveActionForChangeUnit(pChangeUnit: COpaquePointer?, pConstraintResolveAction: COpaquePointer?): Int
    fun SetConstraintResolveActionForChangeUnit(pChangeUnit: COpaquePointer?, constraintResolveAction: Int): Int
    fun GetConstraintConflictReason(pConstraintConflictReason: COpaquePointer?): Int
    fun IsTemporary(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2302eu, 0x1cf8u, 0x4835u, 0xb85fb7ca4f799e0auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd2302eu, 0x1cf8u, 0x4835u, 0xb85fb7ca4f799e0auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConstraintConflictImpl).GetDestinationProviderConflictingChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConstraintConflictImpl).GetSourceProviderConflictingChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConstraintConflictImpl).GetDestinationProviderOriginalChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConstraintConflictImpl).GetDestinationProviderConflictingData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConstraintConflictImpl).GetSourceProviderConflictingData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConstraintConflictImpl).GetDestinationProviderOriginalData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConstraintConflictImpl).GetConstraintResolveActionForChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IConstraintConflictImpl).SetConstraintResolveActionForChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IConstraintConflictImpl).GetConstraintResolveActionForChangeUnit(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IConstraintConflictImpl).SetConstraintResolveActionForChangeUnit(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConstraintConflictImpl).GetConstraintConflictReason(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IConstraintConflictImpl).IsTemporary() } },
            ))
        }
    }
}

private fun abiIConstructReplicaKeyMap_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IConstructReplicaKeyMap(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun FindOrAddReplica(pbReplicaId: CPointer<*>?, pdwReplicaKey: CPointer<*>?): Int = checkHresult(abiIConstructReplicaKeyMap_3(ptr, pbReplicaId, pdwReplicaKey))
    fun FindOrAddReplica(pbReplicaId: CValuesRef<*>?, pdwReplicaKey: CValuesRef<*>?): Int = memScoped { FindOrAddReplica(pbReplicaId?.getPointer(this), pdwReplicaKey?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xded10970u, 0xec85u, 0x4115u, 0xb52c4405845642a5uL)
    }
}

interface IConstructReplicaKeyMapImpl {
    fun FindOrAddReplica(pbReplicaId: COpaquePointer?, pdwReplicaKey: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xded10970u, 0xec85u, 0x4115u, 0xb52c4405845642a5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xded10970u, 0xec85u, 0x4115u, 0xb52c4405845642a5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IConstructReplicaKeyMapImpl).FindOrAddReplica(a0, a1) } },
            ))
        }
    }
}

private fun abiICoreFragment_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICoreFragment_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICoreFragment_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICoreFragment_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreFragment_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ICoreFragment(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun NextColumn(pChangeUnitId: CPointer<*>?, pChangeUnitIdSize: CPointer<*>?): Int = checkHresult(abiICoreFragment_3(ptr, pChangeUnitId, pChangeUnitIdSize))
    fun NextColumn(pChangeUnitId: CValuesRef<*>?, pChangeUnitIdSize: CValuesRef<*>?): Int = memScoped { NextColumn(pChangeUnitId?.getPointer(this), pChangeUnitIdSize?.getPointer(this)) }
    fun NextRange(pItemId: CPointer<*>?, pItemIdSize: CPointer<*>?, piClockVector: CPointer<*>?): Int = checkHresult(abiICoreFragment_4(ptr, pItemId, pItemIdSize, piClockVector))
    fun NextRange(pItemId: CValuesRef<*>?, pItemIdSize: CValuesRef<*>?, piClockVector: CValuesRef<*>?): Int = memScoped { NextRange(pItemId?.getPointer(this), pItemIdSize?.getPointer(this), piClockVector?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiICoreFragment_5(ptr))
    fun GetColumnCount(pColumnCount: CPointer<*>?): Int = checkHresult(abiICoreFragment_6(ptr, pColumnCount))
    fun GetColumnCount(pColumnCount: CValuesRef<*>?): Int = memScoped { GetColumnCount(pColumnCount?.getPointer(this)) }
    fun GetRangeCount(pRangeCount: CPointer<*>?): Int = checkHresult(abiICoreFragment_7(ptr, pRangeCount))
    fun GetRangeCount(pRangeCount: CValuesRef<*>?): Int = memScoped { GetRangeCount(pRangeCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x613b2ab5u, 0xb304u, 0x47d9u, 0x9c31ce6c54401a15uL)
    }
}

interface ICoreFragmentImpl {
    fun NextColumn(pChangeUnitId: COpaquePointer?, pChangeUnitIdSize: COpaquePointer?): Int
    fun NextRange(pItemId: COpaquePointer?, pItemIdSize: COpaquePointer?, piClockVector: COpaquePointer?): Int
    fun Reset(): Int
    fun GetColumnCount(pColumnCount: COpaquePointer?): Int
    fun GetRangeCount(pRangeCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x613b2ab5u, 0xb304u, 0x47d9u, 0x9c31ce6c54401a15uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x613b2ab5u, 0xb304u, 0x47d9u, 0x9c31ce6c54401a15uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICoreFragmentImpl).NextColumn(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICoreFragmentImpl).NextRange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICoreFragmentImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICoreFragmentImpl).GetColumnCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICoreFragmentImpl).GetRangeCount(a0) } },
            ))
        }
    }
}

private fun abiICoreFragmentInspector_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiICoreFragmentInspector_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ICoreFragmentInspector(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun NextCoreFragments(requestedCount: UInt, ppiCoreFragments: CPointer<*>?, pFetchedCount: CPointer<*>?): Int = checkHresult(abiICoreFragmentInspector_3(ptr, requestedCount, ppiCoreFragments, pFetchedCount))
    fun NextCoreFragments(requestedCount: UInt, ppiCoreFragments: CValuesRef<*>?, pFetchedCount: CValuesRef<*>?): Int = memScoped { NextCoreFragments(requestedCount, ppiCoreFragments?.getPointer(this), pFetchedCount?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiICoreFragmentInspector_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf7fcc5fdu, 0xae26u, 0x4679u, 0xba1696aac583c134uL)
    }
}

interface ICoreFragmentInspectorImpl {
    fun NextCoreFragments(requestedCount: UInt, ppiCoreFragments: COpaquePointer?, pFetchedCount: COpaquePointer?): Int
    fun Reset(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf7fcc5fdu, 0xae26u, 0x4679u, 0xba1696aac583c134uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf7fcc5fdu, 0xae26u, 0x4679u, 0xba1696aac583c134uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICoreFragmentInspectorImpl).NextCoreFragments(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICoreFragmentInspectorImpl).Reset() } },
            ))
        }
    }
}

private fun abiICustomFilterInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ICustomFilterInfo(ptr: COpaquePointer) : ISyncFilterInfo(ptr) {
    fun GetSyncFilter(pISyncFilter: CPointer<*>?): Int = checkHresult(abiICustomFilterInfo_4(ptr, pISyncFilter))
    fun GetSyncFilter(pISyncFilter: CValuesRef<*>?): Int = memScoped { GetSyncFilter(pISyncFilter?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d335dffu, 0x6f88u, 0x4e4du, 0x91a8a3f351cfd473uL)
    }
}

interface ICustomFilterInfoImpl : ISyncFilterInfoImpl {
    fun GetSyncFilter(pISyncFilter: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d335dffu, 0x6f88u, 0x4e4du, 0x91a8a3f351cfd473uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1d335dffu, 0x6f88u, 0x4e4du, 0x91a8a3f351cfd473uL), guidOf(0x794eaaf8u, 0x3f2eu, 0x47e6u, 0x972817e6fcf94cb7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICustomFilterInfoImpl).Serialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICustomFilterInfoImpl).GetSyncFilter(a0) } },
            ))
        }
    }
}

class ID_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val replicaId: ID_PARAMETER_PAIR get() = memberAt(4L)
    val itemId: ID_PARAMETER_PAIR get() = memberAt(12L)
    val changeUnitId: ID_PARAMETER_PAIR get() = memberAt(20L)
}

class ID_PARAMETER_PAIR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var fIsVariable: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var cbIdSize: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
}

private fun abiIDataRetrieverCallback_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataRetrieverCallback_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IDataRetrieverCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun LoadChangeDataComplete(pUnkData: CPointer<*>?): Int = checkHresult(abiIDataRetrieverCallback_3(ptr, pUnkData))
    fun LoadChangeDataComplete(pUnkData: CValuesRef<*>?): Int = memScoped { LoadChangeDataComplete(pUnkData?.getPointer(this)) }
    fun LoadChangeDataError(hrError: Int): Int = checkHresult(abiIDataRetrieverCallback_4(ptr, hrError))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71b4863bu, 0xf969u, 0x4676u, 0xbbc33d9fdc3fb2c7uL)
    }
}

interface IDataRetrieverCallbackImpl {
    fun LoadChangeDataComplete(pUnkData: COpaquePointer?): Int
    fun LoadChangeDataError(hrError: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71b4863bu, 0xf969u, 0x4676u, 0xbbc33d9fdc3fb2c7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x71b4863bu, 0xf969u, 0x4676u, 0xbbc33d9fdc3fb2c7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataRetrieverCallbackImpl).LoadChangeDataComplete(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDataRetrieverCallbackImpl).LoadChangeDataError(a0) } },
            ))
        }
    }
}

private fun abiIEnumChangeUnitExceptions_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumChangeUnitExceptions_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumChangeUnitExceptions_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumChangeUnitExceptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumChangeUnitExceptions(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(cExceptions: UInt, ppChangeUnitException: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumChangeUnitExceptions_3(ptr, cExceptions, ppChangeUnitException, pcFetched))
    fun Next(cExceptions: UInt, ppChangeUnitException: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(cExceptions, ppChangeUnitException?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Skip(cExceptions: UInt): Int = checkHresult(abiIEnumChangeUnitExceptions_4(ptr, cExceptions))
    fun Reset(): Int = checkHresult(abiIEnumChangeUnitExceptions_5(ptr))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumChangeUnitExceptions_6(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3074e802u, 0x9319u, 0x4420u, 0xbe211022e2e21da8uL)
    }
}

interface IEnumChangeUnitExceptionsImpl {
    fun Next(cExceptions: UInt, ppChangeUnitException: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Skip(cExceptions: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3074e802u, 0x9319u, 0x4420u, 0xbe211022e2e21da8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3074e802u, 0x9319u, 0x4420u, 0xbe211022e2e21da8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumChangeUnitExceptionsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumChangeUnitExceptionsImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumChangeUnitExceptionsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumChangeUnitExceptionsImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumClockVector_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumClockVector_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumClockVector_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumClockVector_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumClockVector(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(cClockVectorElements: UInt, ppiClockVectorElements: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumClockVector_3(ptr, cClockVectorElements, ppiClockVectorElements, pcFetched))
    fun Next(cClockVectorElements: UInt, ppiClockVectorElements: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(cClockVectorElements, ppiClockVectorElements?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Skip(cSyncVersions: UInt): Int = checkHresult(abiIEnumClockVector_4(ptr, cSyncVersions))
    fun Reset(): Int = checkHresult(abiIEnumClockVector_5(ptr))
    fun Clone(ppiEnum: CPointer<*>?): Int = checkHresult(abiIEnumClockVector_6(ptr, ppiEnum))
    fun Clone(ppiEnum: CValuesRef<*>?): Int = memScoped { Clone(ppiEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x525844dbu, 0x2837u, 0x4799u, 0x9e8081a66e02220cuL)
    }
}

interface IEnumClockVectorImpl {
    fun Next(cClockVectorElements: UInt, ppiClockVectorElements: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Skip(cSyncVersions: UInt): Int
    fun Reset(): Int
    fun Clone(ppiEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x525844dbu, 0x2837u, 0x4799u, 0x9e8081a66e02220cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x525844dbu, 0x2837u, 0x4799u, 0x9e8081a66e02220cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumClockVectorImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumClockVectorImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumClockVectorImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumClockVectorImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumFeedClockVector_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumFeedClockVector_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumFeedClockVector_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumFeedClockVector_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumFeedClockVector(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(cClockVectorElements: UInt, ppiClockVectorElements: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumFeedClockVector_3(ptr, cClockVectorElements, ppiClockVectorElements, pcFetched))
    fun Next(cClockVectorElements: UInt, ppiClockVectorElements: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(cClockVectorElements, ppiClockVectorElements?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Skip(cSyncVersions: UInt): Int = checkHresult(abiIEnumFeedClockVector_4(ptr, cSyncVersions))
    fun Reset(): Int = checkHresult(abiIEnumFeedClockVector_5(ptr))
    fun Clone(ppiEnum: CPointer<*>?): Int = checkHresult(abiIEnumFeedClockVector_6(ptr, ppiEnum))
    fun Clone(ppiEnum: CValuesRef<*>?): Int = memScoped { Clone(ppiEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x550f763du, 0x146au, 0x48f6u, 0xabeb6c88c7f70514uL)
    }
}

interface IEnumFeedClockVectorImpl {
    fun Next(cClockVectorElements: UInt, ppiClockVectorElements: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Skip(cSyncVersions: UInt): Int
    fun Reset(): Int
    fun Clone(ppiEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x550f763du, 0x146au, 0x48f6u, 0xabeb6c88c7f70514uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x550f763du, 0x146au, 0x48f6u, 0xabeb6c88c7f70514uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumFeedClockVectorImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumFeedClockVectorImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumFeedClockVectorImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumFeedClockVectorImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumItemIds_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IEnumItemIds(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(pbItemId: CPointer<*>?, pcbItemIdSize: CPointer<*>?): Int = checkHresult(abiIEnumItemIds_3(ptr, pbItemId, pcbItemIdSize))
    fun Next(pbItemId: CValuesRef<*>?, pcbItemIdSize: CValuesRef<*>?): Int = memScoped { Next(pbItemId?.getPointer(this), pcbItemIdSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43aa3f61u, 0x4b2eu, 0x4b60u, 0x83dfb110d3e148f1uL)
    }
}

interface IEnumItemIdsImpl {
    fun Next(pbItemId: COpaquePointer?, pcbItemIdSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43aa3f61u, 0x4b2eu, 0x4b60u, 0x83dfb110d3e148f1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x43aa3f61u, 0x4b2eu, 0x4b60u, 0x83dfb110d3e148f1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IEnumItemIdsImpl).Next(a0, a1) } },
            ))
        }
    }
}

private fun abiIEnumRangeExceptions_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumRangeExceptions_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumRangeExceptions_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumRangeExceptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumRangeExceptions(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(cExceptions: UInt, ppRangeException: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumRangeExceptions_3(ptr, cExceptions, ppRangeException, pcFetched))
    fun Next(cExceptions: UInt, ppRangeException: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(cExceptions, ppRangeException?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Skip(cExceptions: UInt): Int = checkHresult(abiIEnumRangeExceptions_4(ptr, cExceptions))
    fun Reset(): Int = checkHresult(abiIEnumRangeExceptions_5(ptr))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumRangeExceptions_6(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x944439fu, 0xddb1u, 0x4176u, 0xb703046ff22a2386uL)
    }
}

interface IEnumRangeExceptionsImpl {
    fun Next(cExceptions: UInt, ppRangeException: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Skip(cExceptions: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x944439fu, 0xddb1u, 0x4176u, 0xb703046ff22a2386uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x944439fu, 0xddb1u, 0x4176u, 0xb703046ff22a2386uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumRangeExceptionsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumRangeExceptionsImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumRangeExceptionsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumRangeExceptionsImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumSingleItemExceptions_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumSingleItemExceptions_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumSingleItemExceptions_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumSingleItemExceptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumSingleItemExceptions(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(cExceptions: UInt, ppSingleItemException: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumSingleItemExceptions_3(ptr, cExceptions, ppSingleItemException, pcFetched))
    fun Next(cExceptions: UInt, ppSingleItemException: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(cExceptions, ppSingleItemException?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Skip(cExceptions: UInt): Int = checkHresult(abiIEnumSingleItemExceptions_4(ptr, cExceptions))
    fun Reset(): Int = checkHresult(abiIEnumSingleItemExceptions_5(ptr))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumSingleItemExceptions_6(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe563381cu, 0x1b4du, 0x4c66u, 0x9796c86faccdcd40uL)
    }
}

interface IEnumSingleItemExceptionsImpl {
    fun Next(cExceptions: UInt, ppSingleItemException: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Skip(cExceptions: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe563381cu, 0x1b4du, 0x4c66u, 0x9796c86faccdcd40uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe563381cu, 0x1b4du, 0x4c66u, 0x9796c86faccdcd40uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumSingleItemExceptionsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumSingleItemExceptionsImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumSingleItemExceptionsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumSingleItemExceptionsImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumSyncChangeUnits_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumSyncChangeUnits_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumSyncChangeUnits_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumSyncChangeUnits_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumSyncChangeUnits(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(cChanges: UInt, ppChangeUnit: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumSyncChangeUnits_3(ptr, cChanges, ppChangeUnit, pcFetched))
    fun Next(cChanges: UInt, ppChangeUnit: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(cChanges, ppChangeUnit?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Skip(cChanges: UInt): Int = checkHresult(abiIEnumSyncChangeUnits_4(ptr, cChanges))
    fun Reset(): Int = checkHresult(abiIEnumSyncChangeUnits_5(ptr))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumSyncChangeUnits_6(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x346b35f1u, 0x8703u, 0x4c6du, 0xab1a4dbca2cff97fuL)
    }
}

interface IEnumSyncChangeUnitsImpl {
    fun Next(cChanges: UInt, ppChangeUnit: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Skip(cChanges: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x346b35f1u, 0x8703u, 0x4c6du, 0xab1a4dbca2cff97fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x346b35f1u, 0x8703u, 0x4c6du, 0xab1a4dbca2cff97fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumSyncChangeUnitsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumSyncChangeUnitsImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumSyncChangeUnitsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumSyncChangeUnitsImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumSyncChanges_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumSyncChanges_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumSyncChanges_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumSyncChanges_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumSyncChanges(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(cChanges: UInt, ppChange: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumSyncChanges_3(ptr, cChanges, ppChange, pcFetched))
    fun Next(cChanges: UInt, ppChange: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(cChanges, ppChange?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Skip(cChanges: UInt): Int = checkHresult(abiIEnumSyncChanges_4(ptr, cChanges))
    fun Reset(): Int = checkHresult(abiIEnumSyncChanges_5(ptr))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumSyncChanges_6(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f86be4au, 0x5e78u, 0x4e32u, 0xac1cc24fd223ef85uL)
    }
}

interface IEnumSyncChangesImpl {
    fun Next(cChanges: UInt, ppChange: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Skip(cChanges: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f86be4au, 0x5e78u, 0x4e32u, 0xac1cc24fd223ef85uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5f86be4au, 0x5e78u, 0x4e32u, 0xac1cc24fd223ef85uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumSyncChangesImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumSyncChangesImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumSyncChangesImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumSyncChangesImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumSyncProviderConfigUIInfos_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumSyncProviderConfigUIInfos_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumSyncProviderConfigUIInfos_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumSyncProviderConfigUIInfos_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumSyncProviderConfigUIInfos(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(cFactories: UInt, ppSyncProviderConfigUIInfo: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumSyncProviderConfigUIInfos_3(ptr, cFactories, ppSyncProviderConfigUIInfo, pcFetched))
    fun Next(cFactories: UInt, ppSyncProviderConfigUIInfo: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(cFactories, ppSyncProviderConfigUIInfo?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Skip(cFactories: UInt): Int = checkHresult(abiIEnumSyncProviderConfigUIInfos_4(ptr, cFactories))
    fun Reset(): Int = checkHresult(abiIEnumSyncProviderConfigUIInfos_5(ptr))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumSyncProviderConfigUIInfos_6(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6be2602u, 0x17c6u, 0x4658u, 0xa2d768ed3330f641uL)
    }
}

interface IEnumSyncProviderConfigUIInfosImpl {
    fun Next(cFactories: UInt, ppSyncProviderConfigUIInfo: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Skip(cFactories: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6be2602u, 0x17c6u, 0x4658u, 0xa2d768ed3330f641uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf6be2602u, 0x17c6u, 0x4658u, 0xa2d768ed3330f641uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumSyncProviderConfigUIInfosImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumSyncProviderConfigUIInfosImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumSyncProviderConfigUIInfosImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumSyncProviderConfigUIInfosImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumSyncProviderInfos_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumSyncProviderInfos_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumSyncProviderInfos_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumSyncProviderInfos_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumSyncProviderInfos(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(cInstances: UInt, ppSyncProviderInfo: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumSyncProviderInfos_3(ptr, cInstances, ppSyncProviderInfo, pcFetched))
    fun Next(cInstances: UInt, ppSyncProviderInfo: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(cInstances, ppSyncProviderInfo?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Skip(cInstances: UInt): Int = checkHresult(abiIEnumSyncProviderInfos_4(ptr, cInstances))
    fun Reset(): Int = checkHresult(abiIEnumSyncProviderInfos_5(ptr))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumSyncProviderInfos_6(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa04ba850u, 0x5eb1u, 0x460du, 0xa973393fcb608a11uL)
    }
}

interface IEnumSyncProviderInfosImpl {
    fun Next(cInstances: UInt, ppSyncProviderInfo: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Skip(cInstances: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa04ba850u, 0x5eb1u, 0x460du, 0xa973393fcb608a11uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa04ba850u, 0x5eb1u, 0x460du, 0xa973393fcb608a11uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumSyncProviderInfosImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumSyncProviderInfosImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumSyncProviderInfosImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumSyncProviderInfosImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIFeedClockVector_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedClockVector_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFeedClockVector(ptr: COpaquePointer) : IClockVector(ptr) {
    fun GetUpdateCount(pdwUpdateCount: CPointer<*>?): Int = checkHresult(abiIFeedClockVector_5(ptr, pdwUpdateCount))
    fun GetUpdateCount(pdwUpdateCount: CValuesRef<*>?): Int = memScoped { GetUpdateCount(pdwUpdateCount?.getPointer(this)) }
    fun IsNoConflictsSpecified(pfIsNoConflictsSpecified: CPointer<*>?): Int = checkHresult(abiIFeedClockVector_6(ptr, pfIsNoConflictsSpecified))
    fun IsNoConflictsSpecified(pfIsNoConflictsSpecified: CValuesRef<*>?): Int = memScoped { IsNoConflictsSpecified(pfIsNoConflictsSpecified?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d1d98d1u, 0x9fb8u, 0x4ec9u, 0xa55354dd924e0f67uL)
    }
}

interface IFeedClockVectorImpl : IClockVectorImpl {
    fun GetUpdateCount(pdwUpdateCount: COpaquePointer?): Int
    fun IsNoConflictsSpecified(pfIsNoConflictsSpecified: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d1d98d1u, 0x9fb8u, 0x4ec9u, 0xa55354dd924e0f67uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8d1d98d1u, 0x9fb8u, 0x4ec9u, 0xa55354dd924e0f67uL), guidOf(0x14b2274au, 0x8698u, 0x4cc6u, 0x9333f89bd1d47bc4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFeedClockVectorImpl).GetClockVectorElements(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedClockVectorImpl).GetClockVectorElementCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedClockVectorImpl).GetUpdateCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedClockVectorImpl).IsNoConflictsSpecified(a0) } },
            ))
        }
    }
}

private fun abiIFeedClockVectorElement_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedClockVectorElement_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFeedClockVectorElement(ptr: COpaquePointer) : IClockVectorElement(ptr) {
    fun GetSyncTime(pSyncTime: CPointer<*>?): Int = checkHresult(abiIFeedClockVectorElement_5(ptr, pSyncTime))
    fun GetSyncTime(pSyncTime: CValuesRef<*>?): Int = memScoped { GetSyncTime(pSyncTime?.getPointer(this)) }
    fun GetFlags(pbFlags: CPointer<*>?): Int = checkHresult(abiIFeedClockVectorElement_6(ptr, pbFlags))
    fun GetFlags(pbFlags: CValuesRef<*>?): Int = memScoped { GetFlags(pbFlags?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa40b46d2u, 0xe97bu, 0x4156u, 0xb6da991f501b0f05uL)
    }
}

interface IFeedClockVectorElementImpl : IClockVectorElementImpl {
    fun GetSyncTime(pSyncTime: COpaquePointer?): Int
    fun GetFlags(pbFlags: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa40b46d2u, 0xe97bu, 0x4156u, 0xb6da991f501b0f05uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa40b46d2u, 0xe97bu, 0x4156u, 0xb6da991f501b0f05uL), guidOf(0xe71c4250u, 0xadf8u, 0x4a07u, 0x8fae5669596909c1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedClockVectorElementImpl).GetReplicaKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedClockVectorElementImpl).GetTickCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedClockVectorElementImpl).GetSyncTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedClockVectorElementImpl).GetFlags(a0) } },
            ))
        }
    }
}

private fun abiIFilterKeyMap_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFilterKeyMap_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFilterKeyMap_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIFilterKeyMap_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IFilterKeyMap(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(pdwCount: CPointer<*>?): Int = checkHresult(abiIFilterKeyMap_3(ptr, pdwCount))
    fun GetCount(pdwCount: CValuesRef<*>?): Int = memScoped { GetCount(pdwCount?.getPointer(this)) }
    fun AddFilter(pISyncFilter: CPointer<*>?, pdwFilterKey: CPointer<*>?): Int = checkHresult(abiIFilterKeyMap_4(ptr, pISyncFilter, pdwFilterKey))
    fun AddFilter(pISyncFilter: CValuesRef<*>?, pdwFilterKey: CValuesRef<*>?): Int = memScoped { AddFilter(pISyncFilter?.getPointer(this), pdwFilterKey?.getPointer(this)) }
    fun GetFilter(dwFilterKey: UInt, ppISyncFilter: CPointer<*>?): Int = checkHresult(abiIFilterKeyMap_5(ptr, dwFilterKey, ppISyncFilter))
    fun GetFilter(dwFilterKey: UInt, ppISyncFilter: CValuesRef<*>?): Int = memScoped { GetFilter(dwFilterKey, ppISyncFilter?.getPointer(this)) }
    fun Serialize(pbFilterKeyMap: CPointer<*>?, pcbFilterKeyMap: CPointer<*>?): Int = checkHresult(abiIFilterKeyMap_6(ptr, pbFilterKeyMap, pcbFilterKeyMap))
    fun Serialize(pbFilterKeyMap: CValuesRef<*>?, pcbFilterKeyMap: CValuesRef<*>?): Int = memScoped { Serialize(pbFilterKeyMap?.getPointer(this), pcbFilterKeyMap?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca169652u, 0x7c6u, 0x4708u, 0xa3da6e4eba8d2297uL)
    }
}

interface IFilterKeyMapImpl {
    fun GetCount(pdwCount: COpaquePointer?): Int
    fun AddFilter(pISyncFilter: COpaquePointer?, pdwFilterKey: COpaquePointer?): Int
    fun GetFilter(dwFilterKey: UInt, ppISyncFilter: COpaquePointer?): Int
    fun Serialize(pbFilterKeyMap: COpaquePointer?, pcbFilterKeyMap: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca169652u, 0x7c6u, 0x4708u, 0xa3da6e4eba8d2297uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xca169652u, 0x7c6u, 0x4708u, 0xa3da6e4eba8d2297uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFilterKeyMapImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFilterKeyMapImpl).AddFilter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IFilterKeyMapImpl).GetFilter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFilterKeyMapImpl).Serialize(a0, a1) } },
            ))
        }
    }
}

private fun abiIFilterRequestCallback_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IFilterRequestCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RequestFilter(pFilter: CPointer<*>?, filteringType: Int): Int = checkHresult(abiIFilterRequestCallback_3(ptr, pFilter, filteringType))
    fun RequestFilter(pFilter: CValuesRef<*>?, filteringType: Int): Int = memScoped { RequestFilter(pFilter?.getPointer(this), filteringType) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x82df8873u, 0x6360u, 0x463au, 0xa8a1ede5e1a1594duL)
    }
}

interface IFilterRequestCallbackImpl {
    fun RequestFilter(pFilter: COpaquePointer?, filteringType: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x82df8873u, 0x6360u, 0x463au, 0xa8a1ede5e1a1594duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x82df8873u, 0x6360u, 0x463au, 0xa8a1ede5e1a1594duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IFilterRequestCallbackImpl).RequestFilter(a0, a1) } },
            ))
        }
    }
}

private fun abiIFilterTrackingProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFilterTrackingProvider_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFilterTrackingProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SpecifyTrackedFilters(pCallback: CPointer<*>?): Int = checkHresult(abiIFilterTrackingProvider_3(ptr, pCallback))
    fun SpecifyTrackedFilters(pCallback: CValuesRef<*>?): Int = memScoped { SpecifyTrackedFilters(pCallback?.getPointer(this)) }
    fun AddTrackedFilter(pFilter: CPointer<*>?): Int = checkHresult(abiIFilterTrackingProvider_4(ptr, pFilter))
    fun AddTrackedFilter(pFilter: CValuesRef<*>?): Int = memScoped { AddTrackedFilter(pFilter?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x743383c0u, 0xfc4eu, 0x45bau, 0xad81d9d84c7a24f8uL)
    }
}

interface IFilterTrackingProviderImpl {
    fun SpecifyTrackedFilters(pCallback: COpaquePointer?): Int
    fun AddTrackedFilter(pFilter: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x743383c0u, 0xfc4eu, 0x45bau, 0xad81d9d84c7a24f8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x743383c0u, 0xfc4eu, 0x45bau, 0xad81d9d84c7a24f8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFilterTrackingProviderImpl).SpecifyTrackedFilters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFilterTrackingProviderImpl).AddTrackedFilter(a0) } },
            ))
        }
    }
}

private fun abiIFilterTrackingRequestCallback_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFilterTrackingRequestCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RequestTrackedFilter(pFilter: CPointer<*>?): Int = checkHresult(abiIFilterTrackingRequestCallback_3(ptr, pFilter))
    fun RequestTrackedFilter(pFilter: CValuesRef<*>?): Int = memScoped { RequestTrackedFilter(pFilter?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x713ca7bbu, 0xc858u, 0x4674u, 0xb4b61122436587a9uL)
    }
}

interface IFilterTrackingRequestCallbackImpl {
    fun RequestTrackedFilter(pFilter: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x713ca7bbu, 0xc858u, 0x4674u, 0xb4b61122436587a9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x713ca7bbu, 0xc858u, 0x4674u, 0xb4b61122436587a9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFilterTrackingRequestCallbackImpl).RequestTrackedFilter(a0) } },
            ))
        }
    }
}

private fun abiIFilterTrackingSyncChangeBuilder_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIFilterTrackingSyncChangeBuilder_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IFilterTrackingSyncChangeBuilder(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddFilterChange(dwFilterKey: UInt, pFilterChange: CPointer<*>?): Int = checkHresult(abiIFilterTrackingSyncChangeBuilder_3(ptr, dwFilterKey, pFilterChange))
    fun AddFilterChange(dwFilterKey: UInt, pFilterChange: CValuesRef<*>?): Int = memScoped { AddFilterChange(dwFilterKey, pFilterChange?.getPointer(this)) }
    fun SetAllChangeUnitsPresentFlag(): Int = checkHresult(abiIFilterTrackingSyncChangeBuilder_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x295024a0u, 0x70dau, 0x4c58u, 0x883cce2afb308d0buL)
    }
}

interface IFilterTrackingSyncChangeBuilderImpl {
    fun AddFilterChange(dwFilterKey: UInt, pFilterChange: COpaquePointer?): Int
    fun SetAllChangeUnitsPresentFlag(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x295024a0u, 0x70dau, 0x4c58u, 0x883cce2afb308d0buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x295024a0u, 0x70dau, 0x4c58u, 0x883cce2afb308d0buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IFilterTrackingSyncChangeBuilderImpl).AddFilterChange(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFilterTrackingSyncChangeBuilderImpl).SetAllChangeUnitsPresentFlag() } },
            ))
        }
    }
}

private fun abiIForgottenKnowledge_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IForgottenKnowledge(ptr: COpaquePointer) : ISyncKnowledge(ptr) {
    fun ForgetToVersion(pKnowledge: CPointer<*>?, pVersion: CPointer<*>?): Int = checkHresult(abiIForgottenKnowledge_27(ptr, pKnowledge, pVersion))
    fun ForgetToVersion(pKnowledge: CValuesRef<*>?, pVersion: CValuesRef<*>?): Int = memScoped { ForgetToVersion(pKnowledge?.getPointer(this), pVersion?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x456e0f96u, 0x6036u, 0x452bu, 0x9f9dbcc4b4a85db2uL)
    }
}

interface IForgottenKnowledgeImpl : ISyncKnowledgeImpl {
    fun ForgetToVersion(pKnowledge: COpaquePointer?, pVersion: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x456e0f96u, 0x6036u, 0x452bu, 0x9f9dbcc4b4a85db2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x456e0f96u, 0x6036u, 0x452bu, 0x9f9dbcc4b4a85db2uL), guidOf(0x615bbb53u, 0xc945u, 0x4203u, 0xbf4b2cb65919a0aauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IForgottenKnowledgeImpl).GetOwnerReplicaId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IForgottenKnowledgeImpl).Serialize(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IForgottenKnowledgeImpl).SetLocalTickCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IForgottenKnowledgeImpl).ContainsChange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IForgottenKnowledgeImpl).ContainsChangeUnit(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IForgottenKnowledgeImpl).GetScopeVector(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IForgottenKnowledgeImpl).GetReplicaKeyMap(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IForgottenKnowledgeImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IForgottenKnowledgeImpl).ConvertVersion(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IForgottenKnowledgeImpl).MapRemoteToLocal(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IForgottenKnowledgeImpl).Union(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IForgottenKnowledgeImpl).ProjectOntoItem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IForgottenKnowledgeImpl).ProjectOntoChangeUnit(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IForgottenKnowledgeImpl).ProjectOntoRange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IForgottenKnowledgeImpl).ExcludeItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IForgottenKnowledgeImpl).ExcludeChangeUnit(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IForgottenKnowledgeImpl).ContainsKnowledge(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IForgottenKnowledgeImpl).FindMinTickCountForReplica(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IForgottenKnowledgeImpl).GetRangeExceptions(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IForgottenKnowledgeImpl).GetSingleItemExceptions(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IForgottenKnowledgeImpl).GetChangeUnitExceptions(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IForgottenKnowledgeImpl).FindClockVectorForItem(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IForgottenKnowledgeImpl).FindClockVectorForChangeUnit(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IForgottenKnowledgeImpl).GetVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IForgottenKnowledgeImpl).ForgetToVersion(a0, a1) } },
            ))
        }
    }
}

private fun abiIKnowledgeSyncProvider_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIKnowledgeSyncProvider_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIKnowledgeSyncProvider_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIKnowledgeSyncProvider_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4))

private fun abiIKnowledgeSyncProvider_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4))

private fun abiIKnowledgeSyncProvider_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4))

private fun abiIKnowledgeSyncProvider_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IKnowledgeSyncProvider(ptr: COpaquePointer) : ISyncProvider(ptr) {
    fun BeginSession(role: Int, pSessionState: CPointer<*>?): Int = checkHresult(abiIKnowledgeSyncProvider_4(ptr, role, pSessionState))
    fun BeginSession(role: Int, pSessionState: CValuesRef<*>?): Int = memScoped { BeginSession(role, pSessionState?.getPointer(this)) }
    fun GetSyncBatchParameters(ppSyncKnowledge: CPointer<*>?, pdwRequestedBatchSize: CPointer<*>?): Int = checkHresult(abiIKnowledgeSyncProvider_5(ptr, ppSyncKnowledge, pdwRequestedBatchSize))
    fun GetSyncBatchParameters(ppSyncKnowledge: CValuesRef<*>?, pdwRequestedBatchSize: CValuesRef<*>?): Int = memScoped { GetSyncBatchParameters(ppSyncKnowledge?.getPointer(this), pdwRequestedBatchSize?.getPointer(this)) }
    fun GetChangeBatch(dwBatchSize: UInt, pSyncKnowledge: CPointer<*>?, ppSyncChangeBatch: CPointer<*>?, ppUnkDataRetriever: CPointer<*>?): Int = checkHresult(abiIKnowledgeSyncProvider_6(ptr, dwBatchSize, pSyncKnowledge, ppSyncChangeBatch, ppUnkDataRetriever))
    fun GetChangeBatch(dwBatchSize: UInt, pSyncKnowledge: CValuesRef<*>?, ppSyncChangeBatch: CValuesRef<*>?, ppUnkDataRetriever: CValuesRef<*>?): Int = memScoped { GetChangeBatch(dwBatchSize, pSyncKnowledge?.getPointer(this), ppSyncChangeBatch?.getPointer(this), ppUnkDataRetriever?.getPointer(this)) }
    fun GetFullEnumerationChangeBatch(dwBatchSize: UInt, pbLowerEnumerationBound: CPointer<*>?, pSyncKnowledge: CPointer<*>?, ppSyncChangeBatch: CPointer<*>?, ppUnkDataRetriever: CPointer<*>?): Int = checkHresult(abiIKnowledgeSyncProvider_7(ptr, dwBatchSize, pbLowerEnumerationBound, pSyncKnowledge, ppSyncChangeBatch, ppUnkDataRetriever))
    fun GetFullEnumerationChangeBatch(dwBatchSize: UInt, pbLowerEnumerationBound: CValuesRef<*>?, pSyncKnowledge: CValuesRef<*>?, ppSyncChangeBatch: CValuesRef<*>?, ppUnkDataRetriever: CValuesRef<*>?): Int = memScoped { GetFullEnumerationChangeBatch(dwBatchSize, pbLowerEnumerationBound?.getPointer(this), pSyncKnowledge?.getPointer(this), ppSyncChangeBatch?.getPointer(this), ppUnkDataRetriever?.getPointer(this)) }
    fun ProcessChangeBatch(resolutionPolicy: Int, pSourceChangeBatch: CPointer<*>?, pUnkDataRetriever: CPointer<*>?, pCallback: CPointer<*>?, pSyncSessionStatistics: CPointer<*>?): Int = checkHresult(abiIKnowledgeSyncProvider_8(ptr, resolutionPolicy, pSourceChangeBatch, pUnkDataRetriever, pCallback, pSyncSessionStatistics))
    fun ProcessChangeBatch(resolutionPolicy: Int, pSourceChangeBatch: CValuesRef<*>?, pUnkDataRetriever: CValuesRef<*>?, pCallback: CValuesRef<*>?, pSyncSessionStatistics: CValuesRef<*>?): Int = memScoped { ProcessChangeBatch(resolutionPolicy, pSourceChangeBatch?.getPointer(this), pUnkDataRetriever?.getPointer(this), pCallback?.getPointer(this), pSyncSessionStatistics?.getPointer(this)) }
    fun ProcessFullEnumerationChangeBatch(resolutionPolicy: Int, pSourceChangeBatch: CPointer<*>?, pUnkDataRetriever: CPointer<*>?, pCallback: CPointer<*>?, pSyncSessionStatistics: CPointer<*>?): Int = checkHresult(abiIKnowledgeSyncProvider_9(ptr, resolutionPolicy, pSourceChangeBatch, pUnkDataRetriever, pCallback, pSyncSessionStatistics))
    fun ProcessFullEnumerationChangeBatch(resolutionPolicy: Int, pSourceChangeBatch: CValuesRef<*>?, pUnkDataRetriever: CValuesRef<*>?, pCallback: CValuesRef<*>?, pSyncSessionStatistics: CValuesRef<*>?): Int = memScoped { ProcessFullEnumerationChangeBatch(resolutionPolicy, pSourceChangeBatch?.getPointer(this), pUnkDataRetriever?.getPointer(this), pCallback?.getPointer(this), pSyncSessionStatistics?.getPointer(this)) }
    fun EndSession(pSessionState: CPointer<*>?): Int = checkHresult(abiIKnowledgeSyncProvider_10(ptr, pSessionState))
    fun EndSession(pSessionState: CValuesRef<*>?): Int = memScoped { EndSession(pSessionState?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43434a49u, 0x8da4u, 0x47f2u, 0x8172ad7b8b024978uL)
    }
}

interface IKnowledgeSyncProviderImpl : ISyncProviderImpl {
    fun BeginSession(role: Int, pSessionState: COpaquePointer?): Int
    fun GetSyncBatchParameters(ppSyncKnowledge: COpaquePointer?, pdwRequestedBatchSize: COpaquePointer?): Int
    fun GetChangeBatch(dwBatchSize: UInt, pSyncKnowledge: COpaquePointer?, ppSyncChangeBatch: COpaquePointer?, ppUnkDataRetriever: COpaquePointer?): Int
    fun GetFullEnumerationChangeBatch(dwBatchSize: UInt, pbLowerEnumerationBound: COpaquePointer?, pSyncKnowledge: COpaquePointer?, ppSyncChangeBatch: COpaquePointer?, ppUnkDataRetriever: COpaquePointer?): Int
    fun ProcessChangeBatch(resolutionPolicy: Int, pSourceChangeBatch: COpaquePointer?, pUnkDataRetriever: COpaquePointer?, pCallback: COpaquePointer?, pSyncSessionStatistics: COpaquePointer?): Int
    fun ProcessFullEnumerationChangeBatch(resolutionPolicy: Int, pSourceChangeBatch: COpaquePointer?, pUnkDataRetriever: COpaquePointer?, pCallback: COpaquePointer?, pSyncSessionStatistics: COpaquePointer?): Int
    fun EndSession(pSessionState: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43434a49u, 0x8da4u, 0x47f2u, 0x8172ad7b8b024978uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x43434a49u, 0x8da4u, 0x47f2u, 0x8172ad7b8b024978uL), guidOf(0x8f657056u, 0x2bceu, 0x4a17u, 0x8c68c7bb7898b56fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IKnowledgeSyncProviderImpl).GetIdParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IKnowledgeSyncProviderImpl).BeginSession(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IKnowledgeSyncProviderImpl).GetSyncBatchParameters(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IKnowledgeSyncProviderImpl).GetChangeBatch(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IKnowledgeSyncProviderImpl).GetFullEnumerationChangeBatch(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IKnowledgeSyncProviderImpl).ProcessChangeBatch(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IKnowledgeSyncProviderImpl).ProcessFullEnumerationChangeBatch(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IKnowledgeSyncProviderImpl).EndSession(a0) } },
            ))
        }
    }
}

private fun abiILoadChangeContext_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoadChangeContext_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiILoadChangeContext_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

open class ILoadChangeContext(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSyncChange(ppSyncChange: CPointer<*>?): Int = checkHresult(abiILoadChangeContext_3(ptr, ppSyncChange))
    fun GetSyncChange(ppSyncChange: CValuesRef<*>?): Int = memScoped { GetSyncChange(ppSyncChange?.getPointer(this)) }
    fun SetRecoverableErrorOnChange(hrError: Int, pErrorData: CPointer<*>?): Int = checkHresult(abiILoadChangeContext_4(ptr, hrError, pErrorData))
    fun SetRecoverableErrorOnChange(hrError: Int, pErrorData: CValuesRef<*>?): Int = memScoped { SetRecoverableErrorOnChange(hrError, pErrorData?.getPointer(this)) }
    fun SetRecoverableErrorOnChangeUnit(hrError: Int, pChangeUnit: CPointer<*>?, pErrorData: CPointer<*>?): Int = checkHresult(abiILoadChangeContext_5(ptr, hrError, pChangeUnit, pErrorData))
    fun SetRecoverableErrorOnChangeUnit(hrError: Int, pChangeUnit: CValuesRef<*>?, pErrorData: CValuesRef<*>?): Int = memScoped { SetRecoverableErrorOnChangeUnit(hrError, pChangeUnit?.getPointer(this), pErrorData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x44a4aacau, 0xec39u, 0x46d5u, 0xb5c9d633c0ee67e2uL)
    }
}

interface ILoadChangeContextImpl {
    fun GetSyncChange(ppSyncChange: COpaquePointer?): Int
    fun SetRecoverableErrorOnChange(hrError: Int, pErrorData: COpaquePointer?): Int
    fun SetRecoverableErrorOnChangeUnit(hrError: Int, pChangeUnit: COpaquePointer?, pErrorData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x44a4aacau, 0xec39u, 0x46d5u, 0xb5c9d633c0ee67e2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x44a4aacau, 0xec39u, 0x46d5u, 0xb5c9d633c0ee67e2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILoadChangeContextImpl).GetSyncChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ILoadChangeContextImpl).SetRecoverableErrorOnChange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ILoadChangeContextImpl).SetRecoverableErrorOnChangeUnit(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIProviderConverter_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IProviderConverter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pISyncProvider: CPointer<*>?): Int = checkHresult(abiIProviderConverter_3(ptr, pISyncProvider))
    fun Initialize(pISyncProvider: CValuesRef<*>?): Int = memScoped { Initialize(pISyncProvider?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x809b7276u, 0x98cfu, 0x4957u, 0x93a50ebdd3dddffduL)
    }
}

interface IProviderConverterImpl {
    fun Initialize(pISyncProvider: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x809b7276u, 0x98cfu, 0x4957u, 0x93a50ebdd3dddffduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x809b7276u, 0x98cfu, 0x4957u, 0x93a50ebdd3dddffduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProviderConverterImpl).Initialize(a0) } },
            ))
        }
    }
}

private fun abiIRangeException_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRangeException_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRangeException_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IRangeException(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetClosedRangeStart(pbClosedRangeStart: CPointer<*>?, pcbIdSize: CPointer<*>?): Int = checkHresult(abiIRangeException_3(ptr, pbClosedRangeStart, pcbIdSize))
    fun GetClosedRangeStart(pbClosedRangeStart: CValuesRef<*>?, pcbIdSize: CValuesRef<*>?): Int = memScoped { GetClosedRangeStart(pbClosedRangeStart?.getPointer(this), pcbIdSize?.getPointer(this)) }
    fun GetClosedRangeEnd(pbClosedRangeEnd: CPointer<*>?, pcbIdSize: CPointer<*>?): Int = checkHresult(abiIRangeException_4(ptr, pbClosedRangeEnd, pcbIdSize))
    fun GetClosedRangeEnd(pbClosedRangeEnd: CValuesRef<*>?, pcbIdSize: CValuesRef<*>?): Int = memScoped { GetClosedRangeEnd(pbClosedRangeEnd?.getPointer(this), pcbIdSize?.getPointer(this)) }
    fun GetClockVector(riid: CPointer<*>?, ppUnk: CPointer<*>?): Int = checkHresult(abiIRangeException_5(ptr, riid, ppUnk))
    fun GetClockVector(riid: CValuesRef<*>?, ppUnk: CValuesRef<*>?): Int = memScoped { GetClockVector(riid?.getPointer(this), ppUnk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75ae8777u, 0x6848u, 0x49f7u, 0x956ca3a92f5096e8uL)
    }
}

interface IRangeExceptionImpl {
    fun GetClosedRangeStart(pbClosedRangeStart: COpaquePointer?, pcbIdSize: COpaquePointer?): Int
    fun GetClosedRangeEnd(pbClosedRangeEnd: COpaquePointer?, pcbIdSize: COpaquePointer?): Int
    fun GetClockVector(riid: COpaquePointer?, ppUnk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75ae8777u, 0x6848u, 0x49f7u, 0x956ca3a92f5096e8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x75ae8777u, 0x6848u, 0x49f7u, 0x956ca3a92f5096e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRangeExceptionImpl).GetClosedRangeStart(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRangeExceptionImpl).GetClosedRangeEnd(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRangeExceptionImpl).GetClockVector(a0, a1) } },
            ))
        }
    }
}

private fun abiIRecoverableError_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRecoverableError_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRecoverableError_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRecoverableError_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRecoverableError_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IRecoverableError(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetStage(pStage: CPointer<*>?): Int = checkHresult(abiIRecoverableError_3(ptr, pStage))
    fun GetStage(pStage: CValuesRef<*>?): Int = memScoped { GetStage(pStage?.getPointer(this)) }
    fun GetProvider(pProviderRole: CPointer<*>?): Int = checkHresult(abiIRecoverableError_4(ptr, pProviderRole))
    fun GetProvider(pProviderRole: CValuesRef<*>?): Int = memScoped { GetProvider(pProviderRole?.getPointer(this)) }
    fun GetChangeWithRecoverableError(ppChangeWithRecoverableError: CPointer<*>?): Int = checkHresult(abiIRecoverableError_5(ptr, ppChangeWithRecoverableError))
    fun GetChangeWithRecoverableError(ppChangeWithRecoverableError: CValuesRef<*>?): Int = memScoped { GetChangeWithRecoverableError(ppChangeWithRecoverableError?.getPointer(this)) }
    fun GetRecoverableErrorDataForChange(phrError: CPointer<*>?, ppErrorData: CPointer<*>?): Int = checkHresult(abiIRecoverableError_6(ptr, phrError, ppErrorData))
    fun GetRecoverableErrorDataForChange(phrError: CValuesRef<*>?, ppErrorData: CValuesRef<*>?): Int = memScoped { GetRecoverableErrorDataForChange(phrError?.getPointer(this), ppErrorData?.getPointer(this)) }
    fun GetRecoverableErrorDataForChangeUnit(pChangeUnit: CPointer<*>?, phrError: CPointer<*>?, ppErrorData: CPointer<*>?): Int = checkHresult(abiIRecoverableError_7(ptr, pChangeUnit, phrError, ppErrorData))
    fun GetRecoverableErrorDataForChangeUnit(pChangeUnit: CValuesRef<*>?, phrError: CValuesRef<*>?, ppErrorData: CValuesRef<*>?): Int = memScoped { GetRecoverableErrorDataForChangeUnit(pChangeUnit?.getPointer(this), phrError?.getPointer(this), ppErrorData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf5625e8u, 0xa7bu, 0x45eeu, 0x96371ce13645909euL)
    }
}

interface IRecoverableErrorImpl {
    fun GetStage(pStage: COpaquePointer?): Int
    fun GetProvider(pProviderRole: COpaquePointer?): Int
    fun GetChangeWithRecoverableError(ppChangeWithRecoverableError: COpaquePointer?): Int
    fun GetRecoverableErrorDataForChange(phrError: COpaquePointer?, ppErrorData: COpaquePointer?): Int
    fun GetRecoverableErrorDataForChangeUnit(pChangeUnit: COpaquePointer?, phrError: COpaquePointer?, ppErrorData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf5625e8u, 0xa7bu, 0x45eeu, 0x96371ce13645909euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf5625e8u, 0xa7bu, 0x45eeu, 0x96371ce13645909euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRecoverableErrorImpl).GetStage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRecoverableErrorImpl).GetProvider(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRecoverableErrorImpl).GetChangeWithRecoverableError(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRecoverableErrorImpl).GetRecoverableErrorDataForChange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRecoverableErrorImpl).GetRecoverableErrorDataForChangeUnit(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIRecoverableErrorData_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRecoverableErrorData_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRecoverableErrorData_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IRecoverableErrorData(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pcszItemDisplayName: CPointer<*>?, pcszErrorDescription: CPointer<*>?): Int = checkHresult(abiIRecoverableErrorData_3(ptr, pcszItemDisplayName, pcszErrorDescription))
    fun Initialize(pcszItemDisplayName: CValuesRef<*>?, pcszErrorDescription: CValuesRef<*>?): Int = memScoped { Initialize(pcszItemDisplayName?.getPointer(this), pcszErrorDescription?.getPointer(this)) }
    fun GetItemDisplayName(pszItemDisplayName: CPointer<*>?, pcchItemDisplayName: CPointer<*>?): Int = checkHresult(abiIRecoverableErrorData_4(ptr, pszItemDisplayName, pcchItemDisplayName))
    fun GetItemDisplayName(pszItemDisplayName: CValuesRef<*>?, pcchItemDisplayName: CValuesRef<*>?): Int = memScoped { GetItemDisplayName(pszItemDisplayName?.getPointer(this), pcchItemDisplayName?.getPointer(this)) }
    fun GetErrorDescription(pszErrorDescription: CPointer<*>?, pcchErrorDescription: CPointer<*>?): Int = checkHresult(abiIRecoverableErrorData_5(ptr, pszErrorDescription, pcchErrorDescription))
    fun GetErrorDescription(pszErrorDescription: CValuesRef<*>?, pcchErrorDescription: CValuesRef<*>?): Int = memScoped { GetErrorDescription(pszErrorDescription?.getPointer(this), pcchErrorDescription?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb37c4a0au, 0x4b7du, 0x4c2du, 0x97113b00d119b1c8uL)
    }
}

interface IRecoverableErrorDataImpl {
    fun Initialize(pcszItemDisplayName: COpaquePointer?, pcszErrorDescription: COpaquePointer?): Int
    fun GetItemDisplayName(pszItemDisplayName: COpaquePointer?, pcchItemDisplayName: COpaquePointer?): Int
    fun GetErrorDescription(pszErrorDescription: COpaquePointer?, pcchErrorDescription: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb37c4a0au, 0x4b7du, 0x4c2du, 0x97113b00d119b1c8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb37c4a0au, 0x4b7du, 0x4c2du, 0x97113b00d119b1c8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRecoverableErrorDataImpl).Initialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRecoverableErrorDataImpl).GetItemDisplayName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRecoverableErrorDataImpl).GetErrorDescription(a0, a1) } },
            ))
        }
    }
}

private fun abiIRegisteredSyncProvider_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIRegisteredSyncProvider_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegisteredSyncProvider_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IRegisteredSyncProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Init(pguidInstanceId: CPointer<*>?, pguidContentType: CPointer<*>?, pContextPropertyStore: CPointer<*>?): Int = checkHresult(abiIRegisteredSyncProvider_3(ptr, pguidInstanceId, pguidContentType, pContextPropertyStore))
    fun Init(pguidInstanceId: CValuesRef<*>?, pguidContentType: CValuesRef<*>?, pContextPropertyStore: CValuesRef<*>?): Int = memScoped { Init(pguidInstanceId?.getPointer(this), pguidContentType?.getPointer(this), pContextPropertyStore?.getPointer(this)) }
    fun GetInstanceId(pguidInstanceId: CPointer<*>?): Int = checkHresult(abiIRegisteredSyncProvider_4(ptr, pguidInstanceId))
    fun GetInstanceId(pguidInstanceId: CValuesRef<*>?): Int = memScoped { GetInstanceId(pguidInstanceId?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIRegisteredSyncProvider_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x913bcf76u, 0x47c1u, 0x40b5u, 0xa8965e8a9c414c14uL)
    }
}

interface IRegisteredSyncProviderImpl {
    fun Init(pguidInstanceId: COpaquePointer?, pguidContentType: COpaquePointer?, pContextPropertyStore: COpaquePointer?): Int
    fun GetInstanceId(pguidInstanceId: COpaquePointer?): Int
    fun Reset(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x913bcf76u, 0x47c1u, 0x40b5u, 0xa8965e8a9c414c14uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x913bcf76u, 0x47c1u, 0x40b5u, 0xa8965e8a9c414c14uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRegisteredSyncProviderImpl).Init(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegisteredSyncProviderImpl).GetInstanceId(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRegisteredSyncProviderImpl).Reset() } },
            ))
        }
    }
}

private fun abiIReplicaKeyMap_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIReplicaKeyMap_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIReplicaKeyMap_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IReplicaKeyMap(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun LookupReplicaKey(pbReplicaId: CPointer<*>?, pdwReplicaKey: CPointer<*>?): Int = checkHresult(abiIReplicaKeyMap_3(ptr, pbReplicaId, pdwReplicaKey))
    fun LookupReplicaKey(pbReplicaId: CValuesRef<*>?, pdwReplicaKey: CValuesRef<*>?): Int = memScoped { LookupReplicaKey(pbReplicaId?.getPointer(this), pdwReplicaKey?.getPointer(this)) }
    fun LookupReplicaId(dwReplicaKey: UInt, pbReplicaId: CPointer<*>?, pcbIdSize: CPointer<*>?): Int = checkHresult(abiIReplicaKeyMap_4(ptr, dwReplicaKey, pbReplicaId, pcbIdSize))
    fun LookupReplicaId(dwReplicaKey: UInt, pbReplicaId: CValuesRef<*>?, pcbIdSize: CValuesRef<*>?): Int = memScoped { LookupReplicaId(dwReplicaKey, pbReplicaId?.getPointer(this), pcbIdSize?.getPointer(this)) }
    fun Serialize(pbReplicaKeyMap: CPointer<*>?, pcbReplicaKeyMap: CPointer<*>?): Int = checkHresult(abiIReplicaKeyMap_5(ptr, pbReplicaKeyMap, pcbReplicaKeyMap))
    fun Serialize(pbReplicaKeyMap: CValuesRef<*>?, pcbReplicaKeyMap: CValuesRef<*>?): Int = memScoped { Serialize(pbReplicaKeyMap?.getPointer(this), pcbReplicaKeyMap?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2209f4fcu, 0xfd10u, 0x4ff0u, 0x84a8f0a1982e440euL)
    }
}

interface IReplicaKeyMapImpl {
    fun LookupReplicaKey(pbReplicaId: COpaquePointer?, pdwReplicaKey: COpaquePointer?): Int
    fun LookupReplicaId(dwReplicaKey: UInt, pbReplicaId: COpaquePointer?, pcbIdSize: COpaquePointer?): Int
    fun Serialize(pbReplicaKeyMap: COpaquePointer?, pcbReplicaKeyMap: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2209f4fcu, 0xfd10u, 0x4ff0u, 0x84a8f0a1982e440euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2209f4fcu, 0xfd10u, 0x4ff0u, 0x84a8f0a1982e440euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IReplicaKeyMapImpl).LookupReplicaKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IReplicaKeyMapImpl).LookupReplicaId(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IReplicaKeyMapImpl).Serialize(a0, a1) } },
            ))
        }
    }
}

private fun abiIRequestFilteredSync_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRequestFilteredSync(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SpecifyFilter(pCallback: CPointer<*>?): Int = checkHresult(abiIRequestFilteredSync_3(ptr, pCallback))
    fun SpecifyFilter(pCallback: CValuesRef<*>?): Int = memScoped { SpecifyFilter(pCallback?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e020184u, 0x6d18u, 0x46a7u, 0xa32ada4aeb06696cuL)
    }
}

interface IRequestFilteredSyncImpl {
    fun SpecifyFilter(pCallback: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e020184u, 0x6d18u, 0x46a7u, 0xa32ada4aeb06696cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2e020184u, 0x6d18u, 0x46a7u, 0xa32ada4aeb06696cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRequestFilteredSyncImpl).SpecifyFilter(a0) } },
            ))
        }
    }
}

private fun abiISingleItemException_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISingleItemException_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISingleItemException(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetItemId(pbItemId: CPointer<*>?, pcbIdSize: CPointer<*>?): Int = checkHresult(abiISingleItemException_3(ptr, pbItemId, pcbIdSize))
    fun GetItemId(pbItemId: CValuesRef<*>?, pcbIdSize: CValuesRef<*>?): Int = memScoped { GetItemId(pbItemId?.getPointer(this), pcbIdSize?.getPointer(this)) }
    fun GetClockVector(riid: CPointer<*>?, ppUnk: CPointer<*>?): Int = checkHresult(abiISingleItemException_4(ptr, riid, ppUnk))
    fun GetClockVector(riid: CValuesRef<*>?, ppUnk: CValuesRef<*>?): Int = memScoped { GetClockVector(riid?.getPointer(this), ppUnk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x892fb9b0u, 0x7c55u, 0x4a18u, 0x9316fdf449569b64uL)
    }
}

interface ISingleItemExceptionImpl {
    fun GetItemId(pbItemId: COpaquePointer?, pcbIdSize: COpaquePointer?): Int
    fun GetClockVector(riid: COpaquePointer?, ppUnk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x892fb9b0u, 0x7c55u, 0x4a18u, 0x9316fdf449569b64uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x892fb9b0u, 0x7c55u, 0x4a18u, 0x9316fdf449569b64uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISingleItemExceptionImpl).GetItemId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISingleItemExceptionImpl).GetClockVector(a0, a1) } },
            ))
        }
    }
}

private fun abiISupportFilteredSync_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class ISupportFilteredSync(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddFilter(pFilter: CPointer<*>?, filteringType: Int): Int = checkHresult(abiISupportFilteredSync_3(ptr, pFilter, filteringType))
    fun AddFilter(pFilter: CValuesRef<*>?, filteringType: Int): Int = memScoped { AddFilter(pFilter?.getPointer(this), filteringType) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d128dedu, 0xd555u, 0x4e0du, 0xbf4bfb213a8a9302uL)
    }
}

interface ISupportFilteredSyncImpl {
    fun AddFilter(pFilter: COpaquePointer?, filteringType: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d128dedu, 0xd555u, 0x4e0du, 0xbf4bfb213a8a9302uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3d128dedu, 0xd555u, 0x4e0du, 0xbf4bfb213a8a9302uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISupportFilteredSyncImpl).AddFilter(a0, a1) } },
            ))
        }
    }
}

private fun abiISupportLastWriteTime_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISupportLastWriteTime_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class ISupportLastWriteTime(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetItemChangeTime(pbItemId: CPointer<*>?, pullTimestamp: CPointer<*>?): Int = checkHresult(abiISupportLastWriteTime_3(ptr, pbItemId, pullTimestamp))
    fun GetItemChangeTime(pbItemId: CValuesRef<*>?, pullTimestamp: CValuesRef<*>?): Int = memScoped { GetItemChangeTime(pbItemId?.getPointer(this), pullTimestamp?.getPointer(this)) }
    fun GetChangeUnitChangeTime(pbItemId: CPointer<*>?, pbChangeUnitId: CPointer<*>?, pullTimestamp: CPointer<*>?): Int = checkHresult(abiISupportLastWriteTime_4(ptr, pbItemId, pbChangeUnitId, pullTimestamp))
    fun GetChangeUnitChangeTime(pbItemId: CValuesRef<*>?, pbChangeUnitId: CValuesRef<*>?, pullTimestamp: CValuesRef<*>?): Int = memScoped { GetChangeUnitChangeTime(pbItemId?.getPointer(this), pbChangeUnitId?.getPointer(this), pullTimestamp?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeadf816fu, 0xd0bdu, 0x43cau, 0x8f405acdc6c06f7auL)
    }
}

interface ISupportLastWriteTimeImpl {
    fun GetItemChangeTime(pbItemId: COpaquePointer?, pullTimestamp: COpaquePointer?): Int
    fun GetChangeUnitChangeTime(pbItemId: COpaquePointer?, pbChangeUnitId: COpaquePointer?, pullTimestamp: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeadf816fu, 0xd0bdu, 0x43cau, 0x8f405acdc6c06f7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeadf816fu, 0xd0bdu, 0x43cau, 0x8f405acdc6c06f7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISupportLastWriteTimeImpl).GetItemChangeTime(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISupportLastWriteTimeImpl).GetChangeUnitChangeTime(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiISyncCallback_3(self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(self), a0, a1, a2.toInt(), a3.toInt())

private fun abiISyncCallback_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncCallback_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncCallback_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncCallback_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISyncCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnProgress(provider: Int, syncStage: Int, dwCompletedWork: UInt, dwTotalWork: UInt): Int = checkHresult(abiISyncCallback_3(ptr, provider, syncStage, dwCompletedWork, dwTotalWork))
    fun OnChange(pSyncChange: CPointer<*>?): Int = checkHresult(abiISyncCallback_4(ptr, pSyncChange))
    fun OnChange(pSyncChange: CValuesRef<*>?): Int = memScoped { OnChange(pSyncChange?.getPointer(this)) }
    fun OnConflict(pConflict: CPointer<*>?): Int = checkHresult(abiISyncCallback_5(ptr, pConflict))
    fun OnConflict(pConflict: CValuesRef<*>?): Int = memScoped { OnConflict(pConflict?.getPointer(this)) }
    fun OnFullEnumerationNeeded(pFullEnumerationAction: CPointer<*>?): Int = checkHresult(abiISyncCallback_6(ptr, pFullEnumerationAction))
    fun OnFullEnumerationNeeded(pFullEnumerationAction: CValuesRef<*>?): Int = memScoped { OnFullEnumerationNeeded(pFullEnumerationAction?.getPointer(this)) }
    fun OnRecoverableError(pRecoverableError: CPointer<*>?): Int = checkHresult(abiISyncCallback_7(ptr, pRecoverableError))
    fun OnRecoverableError(pRecoverableError: CValuesRef<*>?): Int = memScoped { OnRecoverableError(pRecoverableError?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x599797fu, 0x5ed9u, 0x485cu, 0xae360c5d1bf2e7a5uL)
    }
}

interface ISyncCallbackImpl {
    fun OnProgress(provider: Int, syncStage: Int, dwCompletedWork: UInt, dwTotalWork: UInt): Int
    fun OnChange(pSyncChange: COpaquePointer?): Int
    fun OnConflict(pConflict: COpaquePointer?): Int
    fun OnFullEnumerationNeeded(pFullEnumerationAction: COpaquePointer?): Int
    fun OnRecoverableError(pRecoverableError: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x599797fu, 0x5ed9u, 0x485cu, 0xae360c5d1bf2e7a5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x599797fu, 0x5ed9u, 0x485cu, 0xae360c5d1bf2e7a5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: UInt -> implemented(self) { (it as ISyncCallbackImpl).OnProgress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncCallbackImpl).OnChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncCallbackImpl).OnConflict(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncCallbackImpl).OnFullEnumerationNeeded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncCallbackImpl).OnRecoverableError(a0) } },
            ))
        }
    }
}

private fun abiISyncCallback2_8(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiISyncCallback2_9(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

open class ISyncCallback2(ptr: COpaquePointer) : ISyncCallback(ptr) {
    fun OnChangeApplied(dwChangesApplied: UInt, dwChangesFailed: UInt): Int = checkHresult(abiISyncCallback2_8(ptr, dwChangesApplied, dwChangesFailed))
    fun OnChangeFailed(dwChangesApplied: UInt, dwChangesFailed: UInt): Int = checkHresult(abiISyncCallback2_9(ptr, dwChangesApplied, dwChangesFailed))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x47ce84afu, 0x7442u, 0x4eadu, 0x863012015e030ad7uL)
    }
}

interface ISyncCallback2Impl : ISyncCallbackImpl {
    fun OnChangeApplied(dwChangesApplied: UInt, dwChangesFailed: UInt): Int
    fun OnChangeFailed(dwChangesApplied: UInt, dwChangesFailed: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x47ce84afu, 0x7442u, 0x4eadu, 0x863012015e030ad7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x47ce84afu, 0x7442u, 0x4eadu, 0x863012015e030ad7uL), guidOf(0x599797fu, 0x5ed9u, 0x485cu, 0xae360c5d1bf2e7a5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: UInt -> implemented(self) { (it as ISyncCallback2Impl).OnProgress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncCallback2Impl).OnChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncCallback2Impl).OnConflict(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncCallback2Impl).OnFullEnumerationNeeded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncCallback2Impl).OnRecoverableError(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as ISyncCallback2Impl).OnChangeApplied(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as ISyncCallback2Impl).OnChangeFailed(a0, a1) } },
            ))
        }
    }
}

private fun abiISyncChange_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyncChange_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyncChange_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyncChange_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyncChange_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncChange_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncChange_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncChange_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncChange_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncChange_12(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ISyncChange(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetOwnerReplicaId(pbReplicaId: CPointer<*>?, pcbIdSize: CPointer<*>?): Int = checkHresult(abiISyncChange_3(ptr, pbReplicaId, pcbIdSize))
    fun GetOwnerReplicaId(pbReplicaId: CValuesRef<*>?, pcbIdSize: CValuesRef<*>?): Int = memScoped { GetOwnerReplicaId(pbReplicaId?.getPointer(this), pcbIdSize?.getPointer(this)) }
    fun GetRootItemId(pbRootItemId: CPointer<*>?, pcbIdSize: CPointer<*>?): Int = checkHresult(abiISyncChange_4(ptr, pbRootItemId, pcbIdSize))
    fun GetRootItemId(pbRootItemId: CValuesRef<*>?, pcbIdSize: CValuesRef<*>?): Int = memScoped { GetRootItemId(pbRootItemId?.getPointer(this), pcbIdSize?.getPointer(this)) }
    fun GetChangeVersion(pbCurrentReplicaId: CPointer<*>?, pVersion: CPointer<*>?): Int = checkHresult(abiISyncChange_5(ptr, pbCurrentReplicaId, pVersion))
    fun GetChangeVersion(pbCurrentReplicaId: CValuesRef<*>?, pVersion: CValuesRef<*>?): Int = memScoped { GetChangeVersion(pbCurrentReplicaId?.getPointer(this), pVersion?.getPointer(this)) }
    fun GetCreationVersion(pbCurrentReplicaId: CPointer<*>?, pVersion: CPointer<*>?): Int = checkHresult(abiISyncChange_6(ptr, pbCurrentReplicaId, pVersion))
    fun GetCreationVersion(pbCurrentReplicaId: CValuesRef<*>?, pVersion: CValuesRef<*>?): Int = memScoped { GetCreationVersion(pbCurrentReplicaId?.getPointer(this), pVersion?.getPointer(this)) }
    fun GetFlags(pdwFlags: CPointer<*>?): Int = checkHresult(abiISyncChange_7(ptr, pdwFlags))
    fun GetFlags(pdwFlags: CValuesRef<*>?): Int = memScoped { GetFlags(pdwFlags?.getPointer(this)) }
    fun GetWorkEstimate(pdwWork: CPointer<*>?): Int = checkHresult(abiISyncChange_8(ptr, pdwWork))
    fun GetWorkEstimate(pdwWork: CValuesRef<*>?): Int = memScoped { GetWorkEstimate(pdwWork?.getPointer(this)) }
    fun GetChangeUnits(ppEnum: CPointer<*>?): Int = checkHresult(abiISyncChange_9(ptr, ppEnum))
    fun GetChangeUnits(ppEnum: CValuesRef<*>?): Int = memScoped { GetChangeUnits(ppEnum?.getPointer(this)) }
    fun GetMadeWithKnowledge(ppMadeWithKnowledge: CPointer<*>?): Int = checkHresult(abiISyncChange_10(ptr, ppMadeWithKnowledge))
    fun GetMadeWithKnowledge(ppMadeWithKnowledge: CValuesRef<*>?): Int = memScoped { GetMadeWithKnowledge(ppMadeWithKnowledge?.getPointer(this)) }
    fun GetLearnedKnowledge(ppLearnedKnowledge: CPointer<*>?): Int = checkHresult(abiISyncChange_11(ptr, ppLearnedKnowledge))
    fun GetLearnedKnowledge(ppLearnedKnowledge: CValuesRef<*>?): Int = memScoped { GetLearnedKnowledge(ppLearnedKnowledge?.getPointer(this)) }
    fun SetWorkEstimate(dwWork: UInt): Int = checkHresult(abiISyncChange_12(ptr, dwWork))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1952bebu, 0xf6bu, 0x4711u, 0xb13601da85b968a6uL)
    }
}

interface ISyncChangeImpl {
    fun GetOwnerReplicaId(pbReplicaId: COpaquePointer?, pcbIdSize: COpaquePointer?): Int
    fun GetRootItemId(pbRootItemId: COpaquePointer?, pcbIdSize: COpaquePointer?): Int
    fun GetChangeVersion(pbCurrentReplicaId: COpaquePointer?, pVersion: COpaquePointer?): Int
    fun GetCreationVersion(pbCurrentReplicaId: COpaquePointer?, pVersion: COpaquePointer?): Int
    fun GetFlags(pdwFlags: COpaquePointer?): Int
    fun GetWorkEstimate(pdwWork: COpaquePointer?): Int
    fun GetChangeUnits(ppEnum: COpaquePointer?): Int
    fun GetMadeWithKnowledge(ppMadeWithKnowledge: COpaquePointer?): Int
    fun GetLearnedKnowledge(ppLearnedKnowledge: COpaquePointer?): Int
    fun SetWorkEstimate(dwWork: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1952bebu, 0xf6bu, 0x4711u, 0xb13601da85b968a6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa1952bebu, 0xf6bu, 0x4711u, 0xb13601da85b968a6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncChangeImpl).GetOwnerReplicaId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncChangeImpl).GetRootItemId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncChangeImpl).GetChangeVersion(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncChangeImpl).GetCreationVersion(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeImpl).GetFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeImpl).GetWorkEstimate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeImpl).GetChangeUnits(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeImpl).GetMadeWithKnowledge(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeImpl).GetLearnedKnowledge(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISyncChangeImpl).SetWorkEstimate(a0) } },
            ))
        }
    }
}

private fun abiISyncChangeBatch_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISyncChangeBatch_18(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISyncChangeBatch_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: UInt, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt(), a5.toInt(), address(a6), address(a7))

open class ISyncChangeBatch(ptr: COpaquePointer) : ISyncChangeBatchBase(ptr) {
    fun BeginUnorderedGroup(): Int = checkHresult(abiISyncChangeBatch_17(ptr))
    fun EndUnorderedGroup(pMadeWithKnowledge: CPointer<*>?, fAllChangesForKnowledge: Int): Int = checkHresult(abiISyncChangeBatch_18(ptr, pMadeWithKnowledge, fAllChangesForKnowledge))
    fun EndUnorderedGroup(pMadeWithKnowledge: CValuesRef<*>?, fAllChangesForKnowledge: Int): Int = memScoped { EndUnorderedGroup(pMadeWithKnowledge?.getPointer(this), fAllChangesForKnowledge) }
    fun AddLoggedConflict(pbOwnerReplicaId: CPointer<*>?, pbItemId: CPointer<*>?, pChangeVersion: CPointer<*>?, pCreationVersion: CPointer<*>?, dwFlags: UInt, dwWorkForChange: UInt, pConflictKnowledge: CPointer<*>?, ppChangeBuilder: CPointer<*>?): Int = checkHresult(abiISyncChangeBatch_19(ptr, pbOwnerReplicaId, pbItemId, pChangeVersion, pCreationVersion, dwFlags, dwWorkForChange, pConflictKnowledge, ppChangeBuilder))
    fun AddLoggedConflict(pbOwnerReplicaId: CValuesRef<*>?, pbItemId: CValuesRef<*>?, pChangeVersion: CValuesRef<*>?, pCreationVersion: CValuesRef<*>?, dwFlags: UInt, dwWorkForChange: UInt, pConflictKnowledge: CValuesRef<*>?, ppChangeBuilder: CValuesRef<*>?): Int = memScoped { AddLoggedConflict(pbOwnerReplicaId?.getPointer(this), pbItemId?.getPointer(this), pChangeVersion?.getPointer(this), pCreationVersion?.getPointer(this), dwFlags, dwWorkForChange, pConflictKnowledge?.getPointer(this), ppChangeBuilder?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70c64deeu, 0x380fu, 0x4c2eu, 0x8f7031c55bd5f9b3uL)
    }
}

interface ISyncChangeBatchImpl : ISyncChangeBatchBaseImpl {
    fun BeginUnorderedGroup(): Int
    fun EndUnorderedGroup(pMadeWithKnowledge: COpaquePointer?, fAllChangesForKnowledge: Int): Int
    fun AddLoggedConflict(pbOwnerReplicaId: COpaquePointer?, pbItemId: COpaquePointer?, pChangeVersion: COpaquePointer?, pCreationVersion: COpaquePointer?, dwFlags: UInt, dwWorkForChange: UInt, pConflictKnowledge: COpaquePointer?, ppChangeBuilder: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70c64deeu, 0x380fu, 0x4c2eu, 0x8f7031c55bd5f9b3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x70c64deeu, 0x380fu, 0x4c2eu, 0x8f7031c55bd5f9b3uL), guidOf(0x52f6e694u, 0x6a71u, 0x4494u, 0xa184a8311bf5d227uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchImpl).GetChangeEnumerator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchImpl).GetIsLastBatch(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchImpl).GetWorkEstimateForBatch(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchImpl).GetRemainingWorkEstimateForSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchImpl).BeginOrderedGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchImpl).EndOrderedGroup(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchImpl).AddItemMetadataToGroup(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchImpl).GetLearnedKnowledge(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchImpl).GetPrerequisiteKnowledge(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchImpl).GetSourceForgottenKnowledge(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchImpl).SetLastBatch() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISyncChangeBatchImpl).SetWorkEstimateForBatch(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISyncChangeBatchImpl).SetRemainingWorkEstimateForSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchImpl).Serialize(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchImpl).BeginUnorderedGroup() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISyncChangeBatchImpl).EndUnorderedGroup(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchImpl).AddLoggedConflict(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiISyncChangeBatch2_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5.toInt(), address(a6))

private fun abiISyncChangeBatch2_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5.toInt(), address(a6), address(a7))

open class ISyncChangeBatch2(ptr: COpaquePointer) : ISyncChangeBatch(ptr) {
    fun AddMergeTombstoneMetadataToGroup(pbOwnerReplicaId: CPointer<*>?, pbWinnerItemId: CPointer<*>?, pbItemId: CPointer<*>?, pChangeVersion: CPointer<*>?, pCreationVersion: CPointer<*>?, dwWorkForChange: UInt, ppChangeBuilder: CPointer<*>?): Int = checkHresult(abiISyncChangeBatch2_20(ptr, pbOwnerReplicaId, pbWinnerItemId, pbItemId, pChangeVersion, pCreationVersion, dwWorkForChange, ppChangeBuilder))
    fun AddMergeTombstoneMetadataToGroup(pbOwnerReplicaId: CValuesRef<*>?, pbWinnerItemId: CValuesRef<*>?, pbItemId: CValuesRef<*>?, pChangeVersion: CValuesRef<*>?, pCreationVersion: CValuesRef<*>?, dwWorkForChange: UInt, ppChangeBuilder: CValuesRef<*>?): Int = memScoped { AddMergeTombstoneMetadataToGroup(pbOwnerReplicaId?.getPointer(this), pbWinnerItemId?.getPointer(this), pbItemId?.getPointer(this), pChangeVersion?.getPointer(this), pCreationVersion?.getPointer(this), dwWorkForChange, ppChangeBuilder?.getPointer(this)) }
    fun AddMergeTombstoneLoggedConflict(pbOwnerReplicaId: CPointer<*>?, pbWinnerItemId: CPointer<*>?, pbItemId: CPointer<*>?, pChangeVersion: CPointer<*>?, pCreationVersion: CPointer<*>?, dwWorkForChange: UInt, pConflictKnowledge: CPointer<*>?, ppChangeBuilder: CPointer<*>?): Int = checkHresult(abiISyncChangeBatch2_21(ptr, pbOwnerReplicaId, pbWinnerItemId, pbItemId, pChangeVersion, pCreationVersion, dwWorkForChange, pConflictKnowledge, ppChangeBuilder))
    fun AddMergeTombstoneLoggedConflict(pbOwnerReplicaId: CValuesRef<*>?, pbWinnerItemId: CValuesRef<*>?, pbItemId: CValuesRef<*>?, pChangeVersion: CValuesRef<*>?, pCreationVersion: CValuesRef<*>?, dwWorkForChange: UInt, pConflictKnowledge: CValuesRef<*>?, ppChangeBuilder: CValuesRef<*>?): Int = memScoped { AddMergeTombstoneLoggedConflict(pbOwnerReplicaId?.getPointer(this), pbWinnerItemId?.getPointer(this), pbItemId?.getPointer(this), pChangeVersion?.getPointer(this), pCreationVersion?.getPointer(this), dwWorkForChange, pConflictKnowledge?.getPointer(this), ppChangeBuilder?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x225f4a33u, 0xf5eeu, 0x4cc7u, 0xb03967a262b4b2acuL)
    }
}

interface ISyncChangeBatch2Impl : ISyncChangeBatchImpl {
    fun AddMergeTombstoneMetadataToGroup(pbOwnerReplicaId: COpaquePointer?, pbWinnerItemId: COpaquePointer?, pbItemId: COpaquePointer?, pChangeVersion: COpaquePointer?, pCreationVersion: COpaquePointer?, dwWorkForChange: UInt, ppChangeBuilder: COpaquePointer?): Int
    fun AddMergeTombstoneLoggedConflict(pbOwnerReplicaId: COpaquePointer?, pbWinnerItemId: COpaquePointer?, pbItemId: COpaquePointer?, pChangeVersion: COpaquePointer?, pCreationVersion: COpaquePointer?, dwWorkForChange: UInt, pConflictKnowledge: COpaquePointer?, ppChangeBuilder: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x225f4a33u, 0xf5eeu, 0x4cc7u, 0xb03967a262b4b2acuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x225f4a33u, 0xf5eeu, 0x4cc7u, 0xb03967a262b4b2acuL), guidOf(0x70c64deeu, 0x380fu, 0x4c2eu, 0x8f7031c55bd5f9b3uL), guidOf(0x52f6e694u, 0x6a71u, 0x4494u, 0xa184a8311bf5d227uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatch2Impl).GetChangeEnumerator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatch2Impl).GetIsLastBatch(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatch2Impl).GetWorkEstimateForBatch(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatch2Impl).GetRemainingWorkEstimateForSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatch2Impl).BeginOrderedGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatch2Impl).EndOrderedGroup(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatch2Impl).AddItemMetadataToGroup(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatch2Impl).GetLearnedKnowledge(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatch2Impl).GetPrerequisiteKnowledge(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatch2Impl).GetSourceForgottenKnowledge(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatch2Impl).SetLastBatch() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISyncChangeBatch2Impl).SetWorkEstimateForBatch(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISyncChangeBatch2Impl).SetRemainingWorkEstimateForSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatch2Impl).Serialize(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatch2Impl).BeginUnorderedGroup() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISyncChangeBatch2Impl).EndUnorderedGroup(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatch2Impl).AddLoggedConflict(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatch2Impl).AddMergeTombstoneMetadataToGroup(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatch2Impl).AddMergeTombstoneLoggedConflict(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiISyncChangeBatchAdvanced_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncChangeBatchAdvanced_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncChangeBatchAdvanced_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyncChangeBatchAdvanced_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISyncChangeBatchAdvanced(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetFilterInfo(ppFilterInfo: CPointer<*>?): Int = checkHresult(abiISyncChangeBatchAdvanced_3(ptr, ppFilterInfo))
    fun GetFilterInfo(ppFilterInfo: CValuesRef<*>?): Int = memScoped { GetFilterInfo(ppFilterInfo?.getPointer(this)) }
    fun ConvertFullEnumerationChangeBatchToRegularChangeBatch(ppChangeBatch: CPointer<*>?): Int = checkHresult(abiISyncChangeBatchAdvanced_4(ptr, ppChangeBatch))
    fun ConvertFullEnumerationChangeBatchToRegularChangeBatch(ppChangeBatch: CValuesRef<*>?): Int = memScoped { ConvertFullEnumerationChangeBatchToRegularChangeBatch(ppChangeBatch?.getPointer(this)) }
    fun GetUpperBoundItemId(pbItemId: CPointer<*>?, pcbIdSize: CPointer<*>?): Int = checkHresult(abiISyncChangeBatchAdvanced_5(ptr, pbItemId, pcbIdSize))
    fun GetUpperBoundItemId(pbItemId: CValuesRef<*>?, pcbIdSize: CValuesRef<*>?): Int = memScoped { GetUpperBoundItemId(pbItemId?.getPointer(this), pcbIdSize?.getPointer(this)) }
    fun GetBatchLevelKnowledgeShouldBeApplied(pfBatchKnowledgeShouldBeApplied: CPointer<*>?): Int = checkHresult(abiISyncChangeBatchAdvanced_6(ptr, pfBatchKnowledgeShouldBeApplied))
    fun GetBatchLevelKnowledgeShouldBeApplied(pfBatchKnowledgeShouldBeApplied: CValuesRef<*>?): Int = memScoped { GetBatchLevelKnowledgeShouldBeApplied(pfBatchKnowledgeShouldBeApplied?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1a4995u, 0xcbc8u, 0x421du, 0xb5505d0bebf3e9a5uL)
    }
}

interface ISyncChangeBatchAdvancedImpl {
    fun GetFilterInfo(ppFilterInfo: COpaquePointer?): Int
    fun ConvertFullEnumerationChangeBatchToRegularChangeBatch(ppChangeBatch: COpaquePointer?): Int
    fun GetUpperBoundItemId(pbItemId: COpaquePointer?, pcbIdSize: COpaquePointer?): Int
    fun GetBatchLevelKnowledgeShouldBeApplied(pfBatchKnowledgeShouldBeApplied: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1a4995u, 0xcbc8u, 0x421du, 0xb5505d0bebf3e9a5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf1a4995u, 0xcbc8u, 0x421du, 0xb5505d0bebf3e9a5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchAdvancedImpl).GetFilterInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchAdvancedImpl).ConvertFullEnumerationChangeBatchToRegularChangeBatch(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchAdvancedImpl).GetUpperBoundItemId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchAdvancedImpl).GetBatchLevelKnowledgeShouldBeApplied(a0) } },
            ))
        }
    }
}

private fun abiISyncChangeBatchBase_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncChangeBatchBase_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncChangeBatchBase_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncChangeBatchBase_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncChangeBatchBase_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncChangeBatchBase_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyncChangeBatchBase_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: UInt, a6: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt(), a5.toInt(), address(a6))

private fun abiISyncChangeBatchBase_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncChangeBatchBase_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncChangeBatchBase_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncChangeBatchBase_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISyncChangeBatchBase_14(self: COpaquePointer?, a0: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISyncChangeBatchBase_15(self: COpaquePointer?, a0: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISyncChangeBatchBase_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISyncChangeBatchBase(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetChangeEnumerator(ppEnum: CPointer<*>?): Int = checkHresult(abiISyncChangeBatchBase_3(ptr, ppEnum))
    fun GetChangeEnumerator(ppEnum: CValuesRef<*>?): Int = memScoped { GetChangeEnumerator(ppEnum?.getPointer(this)) }
    fun GetIsLastBatch(pfLastBatch: CPointer<*>?): Int = checkHresult(abiISyncChangeBatchBase_4(ptr, pfLastBatch))
    fun GetIsLastBatch(pfLastBatch: CValuesRef<*>?): Int = memScoped { GetIsLastBatch(pfLastBatch?.getPointer(this)) }
    fun GetWorkEstimateForBatch(pdwWorkForBatch: CPointer<*>?): Int = checkHresult(abiISyncChangeBatchBase_5(ptr, pdwWorkForBatch))
    fun GetWorkEstimateForBatch(pdwWorkForBatch: CValuesRef<*>?): Int = memScoped { GetWorkEstimateForBatch(pdwWorkForBatch?.getPointer(this)) }
    fun GetRemainingWorkEstimateForSession(pdwRemainingWorkForSession: CPointer<*>?): Int = checkHresult(abiISyncChangeBatchBase_6(ptr, pdwRemainingWorkForSession))
    fun GetRemainingWorkEstimateForSession(pdwRemainingWorkForSession: CValuesRef<*>?): Int = memScoped { GetRemainingWorkEstimateForSession(pdwRemainingWorkForSession?.getPointer(this)) }
    fun BeginOrderedGroup(pbLowerBound: CPointer<*>?): Int = checkHresult(abiISyncChangeBatchBase_7(ptr, pbLowerBound))
    fun BeginOrderedGroup(pbLowerBound: CValuesRef<*>?): Int = memScoped { BeginOrderedGroup(pbLowerBound?.getPointer(this)) }
    fun EndOrderedGroup(pbUpperBound: CPointer<*>?, pMadeWithKnowledge: CPointer<*>?): Int = checkHresult(abiISyncChangeBatchBase_8(ptr, pbUpperBound, pMadeWithKnowledge))
    fun EndOrderedGroup(pbUpperBound: CValuesRef<*>?, pMadeWithKnowledge: CValuesRef<*>?): Int = memScoped { EndOrderedGroup(pbUpperBound?.getPointer(this), pMadeWithKnowledge?.getPointer(this)) }
    fun AddItemMetadataToGroup(pbOwnerReplicaId: CPointer<*>?, pbItemId: CPointer<*>?, pChangeVersion: CPointer<*>?, pCreationVersion: CPointer<*>?, dwFlags: UInt, dwWorkForChange: UInt, ppChangeBuilder: CPointer<*>?): Int = checkHresult(abiISyncChangeBatchBase_9(ptr, pbOwnerReplicaId, pbItemId, pChangeVersion, pCreationVersion, dwFlags, dwWorkForChange, ppChangeBuilder))
    fun AddItemMetadataToGroup(pbOwnerReplicaId: CValuesRef<*>?, pbItemId: CValuesRef<*>?, pChangeVersion: CValuesRef<*>?, pCreationVersion: CValuesRef<*>?, dwFlags: UInt, dwWorkForChange: UInt, ppChangeBuilder: CValuesRef<*>?): Int = memScoped { AddItemMetadataToGroup(pbOwnerReplicaId?.getPointer(this), pbItemId?.getPointer(this), pChangeVersion?.getPointer(this), pCreationVersion?.getPointer(this), dwFlags, dwWorkForChange, ppChangeBuilder?.getPointer(this)) }
    fun GetLearnedKnowledge(ppLearnedKnowledge: CPointer<*>?): Int = checkHresult(abiISyncChangeBatchBase_10(ptr, ppLearnedKnowledge))
    fun GetLearnedKnowledge(ppLearnedKnowledge: CValuesRef<*>?): Int = memScoped { GetLearnedKnowledge(ppLearnedKnowledge?.getPointer(this)) }
    fun GetPrerequisiteKnowledge(ppPrerequisteKnowledge: CPointer<*>?): Int = checkHresult(abiISyncChangeBatchBase_11(ptr, ppPrerequisteKnowledge))
    fun GetPrerequisiteKnowledge(ppPrerequisteKnowledge: CValuesRef<*>?): Int = memScoped { GetPrerequisiteKnowledge(ppPrerequisteKnowledge?.getPointer(this)) }
    fun GetSourceForgottenKnowledge(ppSourceForgottenKnowledge: CPointer<*>?): Int = checkHresult(abiISyncChangeBatchBase_12(ptr, ppSourceForgottenKnowledge))
    fun GetSourceForgottenKnowledge(ppSourceForgottenKnowledge: CValuesRef<*>?): Int = memScoped { GetSourceForgottenKnowledge(ppSourceForgottenKnowledge?.getPointer(this)) }
    fun SetLastBatch(): Int = checkHresult(abiISyncChangeBatchBase_13(ptr))
    fun SetWorkEstimateForBatch(dwWorkForBatch: UInt): Int = checkHresult(abiISyncChangeBatchBase_14(ptr, dwWorkForBatch))
    fun SetRemainingWorkEstimateForSession(dwRemainingWorkForSession: UInt): Int = checkHresult(abiISyncChangeBatchBase_15(ptr, dwRemainingWorkForSession))
    fun Serialize(pbChangeBatch: CPointer<*>?, pcbChangeBatch: CPointer<*>?): Int = checkHresult(abiISyncChangeBatchBase_16(ptr, pbChangeBatch, pcbChangeBatch))
    fun Serialize(pbChangeBatch: CValuesRef<*>?, pcbChangeBatch: CValuesRef<*>?): Int = memScoped { Serialize(pbChangeBatch?.getPointer(this), pcbChangeBatch?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x52f6e694u, 0x6a71u, 0x4494u, 0xa184a8311bf5d227uL)
    }
}

interface ISyncChangeBatchBaseImpl {
    fun GetChangeEnumerator(ppEnum: COpaquePointer?): Int
    fun GetIsLastBatch(pfLastBatch: COpaquePointer?): Int
    fun GetWorkEstimateForBatch(pdwWorkForBatch: COpaquePointer?): Int
    fun GetRemainingWorkEstimateForSession(pdwRemainingWorkForSession: COpaquePointer?): Int
    fun BeginOrderedGroup(pbLowerBound: COpaquePointer?): Int
    fun EndOrderedGroup(pbUpperBound: COpaquePointer?, pMadeWithKnowledge: COpaquePointer?): Int
    fun AddItemMetadataToGroup(pbOwnerReplicaId: COpaquePointer?, pbItemId: COpaquePointer?, pChangeVersion: COpaquePointer?, pCreationVersion: COpaquePointer?, dwFlags: UInt, dwWorkForChange: UInt, ppChangeBuilder: COpaquePointer?): Int
    fun GetLearnedKnowledge(ppLearnedKnowledge: COpaquePointer?): Int
    fun GetPrerequisiteKnowledge(ppPrerequisteKnowledge: COpaquePointer?): Int
    fun GetSourceForgottenKnowledge(ppSourceForgottenKnowledge: COpaquePointer?): Int
    fun SetLastBatch(): Int
    fun SetWorkEstimateForBatch(dwWorkForBatch: UInt): Int
    fun SetRemainingWorkEstimateForSession(dwRemainingWorkForSession: UInt): Int
    fun Serialize(pbChangeBatch: COpaquePointer?, pcbChangeBatch: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x52f6e694u, 0x6a71u, 0x4494u, 0xa184a8311bf5d227uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x52f6e694u, 0x6a71u, 0x4494u, 0xa184a8311bf5d227uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchBaseImpl).GetChangeEnumerator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchBaseImpl).GetIsLastBatch(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchBaseImpl).GetWorkEstimateForBatch(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchBaseImpl).GetRemainingWorkEstimateForSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchBaseImpl).BeginOrderedGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchBaseImpl).EndOrderedGroup(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchBaseImpl).AddItemMetadataToGroup(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchBaseImpl).GetLearnedKnowledge(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchBaseImpl).GetPrerequisiteKnowledge(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchBaseImpl).GetSourceForgottenKnowledge(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchBaseImpl).SetLastBatch() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISyncChangeBatchBaseImpl).SetWorkEstimateForBatch(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISyncChangeBatchBaseImpl).SetRemainingWorkEstimateForSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchBaseImpl).Serialize(a0, a1) } },
            ))
        }
    }
}

private fun abiISyncChangeBatchBase2_17(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2), address(a3))

open class ISyncChangeBatchBase2(ptr: COpaquePointer) : ISyncChangeBatchBase(ptr) {
    fun SerializeWithOptions(targetFormatVersion: Int, dwFlags: UInt, pbBuffer: CPointer<*>?, pdwSerializedSize: CPointer<*>?): Int = checkHresult(abiISyncChangeBatchBase2_17(ptr, targetFormatVersion, dwFlags, pbBuffer, pdwSerializedSize))
    fun SerializeWithOptions(targetFormatVersion: Int, dwFlags: UInt, pbBuffer: CValuesRef<*>?, pdwSerializedSize: CValuesRef<*>?): Int = memScoped { SerializeWithOptions(targetFormatVersion, dwFlags, pbBuffer?.getPointer(this), pdwSerializedSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6fdb596au, 0xd755u, 0x4584u, 0xbd0cc0c23a548fbfuL)
    }
}

interface ISyncChangeBatchBase2Impl : ISyncChangeBatchBaseImpl {
    fun SerializeWithOptions(targetFormatVersion: Int, dwFlags: UInt, pbBuffer: COpaquePointer?, pdwSerializedSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6fdb596au, 0xd755u, 0x4584u, 0xbd0cc0c23a548fbfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6fdb596au, 0xd755u, 0x4584u, 0xbd0cc0c23a548fbfuL), guidOf(0x52f6e694u, 0x6a71u, 0x4494u, 0xa184a8311bf5d227uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchBase2Impl).GetChangeEnumerator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchBase2Impl).GetIsLastBatch(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchBase2Impl).GetWorkEstimateForBatch(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchBase2Impl).GetRemainingWorkEstimateForSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchBase2Impl).BeginOrderedGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchBase2Impl).EndOrderedGroup(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchBase2Impl).AddItemMetadataToGroup(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchBase2Impl).GetLearnedKnowledge(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchBase2Impl).GetPrerequisiteKnowledge(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchBase2Impl).GetSourceForgottenKnowledge(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchBase2Impl).SetLastBatch() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISyncChangeBatchBase2Impl).SetWorkEstimateForBatch(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISyncChangeBatchBase2Impl).SetRemainingWorkEstimateForSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchBase2Impl).Serialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchBase2Impl).SerializeWithOptions(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiISyncChangeBatchWithFilterKeyMap_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncChangeBatchWithFilterKeyMap_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncChangeBatchWithFilterKeyMap_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiISyncChangeBatchWithFilterKeyMap_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISyncChangeBatchWithFilterKeyMap_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiISyncChangeBatchWithFilterKeyMap_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISyncChangeBatchWithFilterKeyMap_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISyncChangeBatchWithFilterKeyMap_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

open class ISyncChangeBatchWithFilterKeyMap(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetFilterKeyMap(ppIFilterKeyMap: CPointer<*>?): Int = checkHresult(abiISyncChangeBatchWithFilterKeyMap_3(ptr, ppIFilterKeyMap))
    fun GetFilterKeyMap(ppIFilterKeyMap: CValuesRef<*>?): Int = memScoped { GetFilterKeyMap(ppIFilterKeyMap?.getPointer(this)) }
    fun SetFilterKeyMap(pIFilterKeyMap: CPointer<*>?): Int = checkHresult(abiISyncChangeBatchWithFilterKeyMap_4(ptr, pIFilterKeyMap))
    fun SetFilterKeyMap(pIFilterKeyMap: CValuesRef<*>?): Int = memScoped { SetFilterKeyMap(pIFilterKeyMap?.getPointer(this)) }
    fun SetFilterForgottenKnowledge(dwFilterKey: UInt, pFilterForgottenKnowledge: CPointer<*>?): Int = checkHresult(abiISyncChangeBatchWithFilterKeyMap_5(ptr, dwFilterKey, pFilterForgottenKnowledge))
    fun SetFilterForgottenKnowledge(dwFilterKey: UInt, pFilterForgottenKnowledge: CValuesRef<*>?): Int = memScoped { SetFilterForgottenKnowledge(dwFilterKey, pFilterForgottenKnowledge?.getPointer(this)) }
    fun GetFilteredReplicaLearnedKnowledge(pDestinationKnowledge: CPointer<*>?, pNewMoveins: CPointer<*>?, ppLearnedForgottenKnowledge: CPointer<*>?): Int = checkHresult(abiISyncChangeBatchWithFilterKeyMap_6(ptr, pDestinationKnowledge, pNewMoveins, ppLearnedForgottenKnowledge))
    fun GetFilteredReplicaLearnedKnowledge(pDestinationKnowledge: CValuesRef<*>?, pNewMoveins: CValuesRef<*>?, ppLearnedForgottenKnowledge: CValuesRef<*>?): Int = memScoped { GetFilteredReplicaLearnedKnowledge(pDestinationKnowledge?.getPointer(this), pNewMoveins?.getPointer(this), ppLearnedForgottenKnowledge?.getPointer(this)) }
    fun GetLearnedFilterForgottenKnowledge(pDestinationKnowledge: CPointer<*>?, pNewMoveins: CPointer<*>?, dwFilterKey: UInt, ppLearnedFilterForgottenKnowledge: CPointer<*>?): Int = checkHresult(abiISyncChangeBatchWithFilterKeyMap_7(ptr, pDestinationKnowledge, pNewMoveins, dwFilterKey, ppLearnedFilterForgottenKnowledge))
    fun GetLearnedFilterForgottenKnowledge(pDestinationKnowledge: CValuesRef<*>?, pNewMoveins: CValuesRef<*>?, dwFilterKey: UInt, ppLearnedFilterForgottenKnowledge: CValuesRef<*>?): Int = memScoped { GetLearnedFilterForgottenKnowledge(pDestinationKnowledge?.getPointer(this), pNewMoveins?.getPointer(this), dwFilterKey, ppLearnedFilterForgottenKnowledge?.getPointer(this)) }
    fun GetFilteredReplicaLearnedForgottenKnowledge(pDestinationKnowledge: CPointer<*>?, pNewMoveins: CPointer<*>?, ppLearnedForgottenKnowledge: CPointer<*>?): Int = checkHresult(abiISyncChangeBatchWithFilterKeyMap_8(ptr, pDestinationKnowledge, pNewMoveins, ppLearnedForgottenKnowledge))
    fun GetFilteredReplicaLearnedForgottenKnowledge(pDestinationKnowledge: CValuesRef<*>?, pNewMoveins: CValuesRef<*>?, ppLearnedForgottenKnowledge: CValuesRef<*>?): Int = memScoped { GetFilteredReplicaLearnedForgottenKnowledge(pDestinationKnowledge?.getPointer(this), pNewMoveins?.getPointer(this), ppLearnedForgottenKnowledge?.getPointer(this)) }
    fun GetFilteredReplicaLearnedForgottenKnowledgeAfterRecoveryComplete(pDestinationKnowledge: CPointer<*>?, pNewMoveins: CPointer<*>?, ppLearnedForgottenKnowledge: CPointer<*>?): Int = checkHresult(abiISyncChangeBatchWithFilterKeyMap_9(ptr, pDestinationKnowledge, pNewMoveins, ppLearnedForgottenKnowledge))
    fun GetFilteredReplicaLearnedForgottenKnowledgeAfterRecoveryComplete(pDestinationKnowledge: CValuesRef<*>?, pNewMoveins: CValuesRef<*>?, ppLearnedForgottenKnowledge: CValuesRef<*>?): Int = memScoped { GetFilteredReplicaLearnedForgottenKnowledgeAfterRecoveryComplete(pDestinationKnowledge?.getPointer(this), pNewMoveins?.getPointer(this), ppLearnedForgottenKnowledge?.getPointer(this)) }
    fun GetLearnedFilterForgottenKnowledgeAfterRecoveryComplete(pDestinationKnowledge: CPointer<*>?, pNewMoveins: CPointer<*>?, dwFilterKey: UInt, ppLearnedFilterForgottenKnowledge: CPointer<*>?): Int = checkHresult(abiISyncChangeBatchWithFilterKeyMap_10(ptr, pDestinationKnowledge, pNewMoveins, dwFilterKey, ppLearnedFilterForgottenKnowledge))
    fun GetLearnedFilterForgottenKnowledgeAfterRecoveryComplete(pDestinationKnowledge: CValuesRef<*>?, pNewMoveins: CValuesRef<*>?, dwFilterKey: UInt, ppLearnedFilterForgottenKnowledge: CValuesRef<*>?): Int = memScoped { GetLearnedFilterForgottenKnowledgeAfterRecoveryComplete(pDestinationKnowledge?.getPointer(this), pNewMoveins?.getPointer(this), dwFilterKey, ppLearnedFilterForgottenKnowledge?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xde247002u, 0x566du, 0x459au, 0xa6eda5aab3459fb7uL)
    }
}

interface ISyncChangeBatchWithFilterKeyMapImpl {
    fun GetFilterKeyMap(ppIFilterKeyMap: COpaquePointer?): Int
    fun SetFilterKeyMap(pIFilterKeyMap: COpaquePointer?): Int
    fun SetFilterForgottenKnowledge(dwFilterKey: UInt, pFilterForgottenKnowledge: COpaquePointer?): Int
    fun GetFilteredReplicaLearnedKnowledge(pDestinationKnowledge: COpaquePointer?, pNewMoveins: COpaquePointer?, ppLearnedForgottenKnowledge: COpaquePointer?): Int
    fun GetLearnedFilterForgottenKnowledge(pDestinationKnowledge: COpaquePointer?, pNewMoveins: COpaquePointer?, dwFilterKey: UInt, ppLearnedFilterForgottenKnowledge: COpaquePointer?): Int
    fun GetFilteredReplicaLearnedForgottenKnowledge(pDestinationKnowledge: COpaquePointer?, pNewMoveins: COpaquePointer?, ppLearnedForgottenKnowledge: COpaquePointer?): Int
    fun GetFilteredReplicaLearnedForgottenKnowledgeAfterRecoveryComplete(pDestinationKnowledge: COpaquePointer?, pNewMoveins: COpaquePointer?, ppLearnedForgottenKnowledge: COpaquePointer?): Int
    fun GetLearnedFilterForgottenKnowledgeAfterRecoveryComplete(pDestinationKnowledge: COpaquePointer?, pNewMoveins: COpaquePointer?, dwFilterKey: UInt, ppLearnedFilterForgottenKnowledge: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xde247002u, 0x566du, 0x459au, 0xa6eda5aab3459fb7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xde247002u, 0x566du, 0x459au, 0xa6eda5aab3459fb7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchWithFilterKeyMapImpl).GetFilterKeyMap(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchWithFilterKeyMapImpl).SetFilterKeyMap(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchWithFilterKeyMapImpl).SetFilterForgottenKnowledge(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchWithFilterKeyMapImpl).GetFilteredReplicaLearnedKnowledge(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchWithFilterKeyMapImpl).GetLearnedFilterForgottenKnowledge(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchWithFilterKeyMapImpl).GetFilteredReplicaLearnedForgottenKnowledge(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchWithFilterKeyMapImpl).GetFilteredReplicaLearnedForgottenKnowledgeAfterRecoveryComplete(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchWithFilterKeyMapImpl).GetLearnedFilterForgottenKnowledgeAfterRecoveryComplete(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiISyncChangeBatchWithPrerequisite_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncChangeBatchWithPrerequisite_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyncChangeBatchWithPrerequisite_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISyncChangeBatchWithPrerequisite(ptr: COpaquePointer) : ISyncChangeBatchBase(ptr) {
    fun SetPrerequisiteKnowledge(pPrerequisiteKnowledge: CPointer<*>?): Int = checkHresult(abiISyncChangeBatchWithPrerequisite_17(ptr, pPrerequisiteKnowledge))
    fun SetPrerequisiteKnowledge(pPrerequisiteKnowledge: CValuesRef<*>?): Int = memScoped { SetPrerequisiteKnowledge(pPrerequisiteKnowledge?.getPointer(this)) }
    fun GetLearnedKnowledgeWithPrerequisite(pDestinationKnowledge: CPointer<*>?, ppLearnedWithPrerequisiteKnowledge: CPointer<*>?): Int = checkHresult(abiISyncChangeBatchWithPrerequisite_18(ptr, pDestinationKnowledge, ppLearnedWithPrerequisiteKnowledge))
    fun GetLearnedKnowledgeWithPrerequisite(pDestinationKnowledge: CValuesRef<*>?, ppLearnedWithPrerequisiteKnowledge: CValuesRef<*>?): Int = memScoped { GetLearnedKnowledgeWithPrerequisite(pDestinationKnowledge?.getPointer(this), ppLearnedWithPrerequisiteKnowledge?.getPointer(this)) }
    fun GetLearnedForgottenKnowledge(ppLearnedForgottenKnowledge: CPointer<*>?): Int = checkHresult(abiISyncChangeBatchWithPrerequisite_19(ptr, ppLearnedForgottenKnowledge))
    fun GetLearnedForgottenKnowledge(ppLearnedForgottenKnowledge: CValuesRef<*>?): Int = memScoped { GetLearnedForgottenKnowledge(ppLearnedForgottenKnowledge?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97f13beu, 0x5b92u, 0x4048u, 0xb3f27b42a2515e07uL)
    }
}

interface ISyncChangeBatchWithPrerequisiteImpl : ISyncChangeBatchBaseImpl {
    fun SetPrerequisiteKnowledge(pPrerequisiteKnowledge: COpaquePointer?): Int
    fun GetLearnedKnowledgeWithPrerequisite(pDestinationKnowledge: COpaquePointer?, ppLearnedWithPrerequisiteKnowledge: COpaquePointer?): Int
    fun GetLearnedForgottenKnowledge(ppLearnedForgottenKnowledge: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97f13beu, 0x5b92u, 0x4048u, 0xb3f27b42a2515e07uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x97f13beu, 0x5b92u, 0x4048u, 0xb3f27b42a2515e07uL), guidOf(0x52f6e694u, 0x6a71u, 0x4494u, 0xa184a8311bf5d227uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchWithPrerequisiteImpl).GetChangeEnumerator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchWithPrerequisiteImpl).GetIsLastBatch(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchWithPrerequisiteImpl).GetWorkEstimateForBatch(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchWithPrerequisiteImpl).GetRemainingWorkEstimateForSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchWithPrerequisiteImpl).BeginOrderedGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchWithPrerequisiteImpl).EndOrderedGroup(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchWithPrerequisiteImpl).AddItemMetadataToGroup(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchWithPrerequisiteImpl).GetLearnedKnowledge(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchWithPrerequisiteImpl).GetPrerequisiteKnowledge(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchWithPrerequisiteImpl).GetSourceForgottenKnowledge(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchWithPrerequisiteImpl).SetLastBatch() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISyncChangeBatchWithPrerequisiteImpl).SetWorkEstimateForBatch(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISyncChangeBatchWithPrerequisiteImpl).SetRemainingWorkEstimateForSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchWithPrerequisiteImpl).Serialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchWithPrerequisiteImpl).SetPrerequisiteKnowledge(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchWithPrerequisiteImpl).GetLearnedKnowledgeWithPrerequisite(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeBatchWithPrerequisiteImpl).GetLearnedForgottenKnowledge(a0) } },
            ))
        }
    }
}

private fun abiISyncChangeBuilder_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISyncChangeBuilder(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddChangeUnitMetadata(pbChangeUnitId: CPointer<*>?, pChangeUnitVersion: CPointer<*>?): Int = checkHresult(abiISyncChangeBuilder_3(ptr, pbChangeUnitId, pChangeUnitVersion))
    fun AddChangeUnitMetadata(pbChangeUnitId: CValuesRef<*>?, pChangeUnitVersion: CValuesRef<*>?): Int = memScoped { AddChangeUnitMetadata(pbChangeUnitId?.getPointer(this), pChangeUnitVersion?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56f14771u, 0x8677u, 0x484fu, 0xa170e386e418a676uL)
    }
}

interface ISyncChangeBuilderImpl {
    fun AddChangeUnitMetadata(pbChangeUnitId: COpaquePointer?, pChangeUnitVersion: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56f14771u, 0x8677u, 0x484fu, 0xa170e386e418a676uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x56f14771u, 0x8677u, 0x484fu, 0xa170e386e418a676uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncChangeBuilderImpl).AddChangeUnitMetadata(a0, a1) } },
            ))
        }
    }
}

private fun abiISyncChangeUnit_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncChangeUnit_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyncChangeUnit_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISyncChangeUnit(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetItemChange(ppSyncChange: CPointer<*>?): Int = checkHresult(abiISyncChangeUnit_3(ptr, ppSyncChange))
    fun GetItemChange(ppSyncChange: CValuesRef<*>?): Int = memScoped { GetItemChange(ppSyncChange?.getPointer(this)) }
    fun GetChangeUnitId(pbChangeUnitId: CPointer<*>?, pcbIdSize: CPointer<*>?): Int = checkHresult(abiISyncChangeUnit_4(ptr, pbChangeUnitId, pcbIdSize))
    fun GetChangeUnitId(pbChangeUnitId: CValuesRef<*>?, pcbIdSize: CValuesRef<*>?): Int = memScoped { GetChangeUnitId(pbChangeUnitId?.getPointer(this), pcbIdSize?.getPointer(this)) }
    fun GetChangeUnitVersion(pbCurrentReplicaId: CPointer<*>?, pVersion: CPointer<*>?): Int = checkHresult(abiISyncChangeUnit_5(ptr, pbCurrentReplicaId, pVersion))
    fun GetChangeUnitVersion(pbCurrentReplicaId: CValuesRef<*>?, pVersion: CValuesRef<*>?): Int = memScoped { GetChangeUnitVersion(pbCurrentReplicaId?.getPointer(this), pVersion?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60edd8cau, 0x7341u, 0x4bb7u, 0x95cefab6394b51cbuL)
    }
}

interface ISyncChangeUnitImpl {
    fun GetItemChange(ppSyncChange: COpaquePointer?): Int
    fun GetChangeUnitId(pbChangeUnitId: COpaquePointer?, pcbIdSize: COpaquePointer?): Int
    fun GetChangeUnitVersion(pbCurrentReplicaId: COpaquePointer?, pVersion: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60edd8cau, 0x7341u, 0x4bb7u, 0x95cefab6394b51cbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x60edd8cau, 0x7341u, 0x4bb7u, 0x95cefab6394b51cbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeUnitImpl).GetItemChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncChangeUnitImpl).GetChangeUnitId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncChangeUnitImpl).GetChangeUnitVersion(a0, a1) } },
            ))
        }
    }
}

private fun abiISyncChangeWithFilterKeyMap_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncChangeWithFilterKeyMap_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiISyncChangeWithFilterKeyMap_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncChangeWithFilterKeyMap_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiISyncChangeWithFilterKeyMap_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISyncChangeWithFilterKeyMap_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiISyncChangeWithFilterKeyMap_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISyncChangeWithFilterKeyMap_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISyncChangeWithFilterKeyMap_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

open class ISyncChangeWithFilterKeyMap(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetFilterCount(pdwFilterCount: CPointer<*>?): Int = checkHresult(abiISyncChangeWithFilterKeyMap_3(ptr, pdwFilterCount))
    fun GetFilterCount(pdwFilterCount: CValuesRef<*>?): Int = memScoped { GetFilterCount(pdwFilterCount?.getPointer(this)) }
    fun GetFilterChange(dwFilterKey: UInt, pFilterChange: CPointer<*>?): Int = checkHresult(abiISyncChangeWithFilterKeyMap_4(ptr, dwFilterKey, pFilterChange))
    fun GetFilterChange(dwFilterKey: UInt, pFilterChange: CValuesRef<*>?): Int = memScoped { GetFilterChange(dwFilterKey, pFilterChange?.getPointer(this)) }
    fun GetAllChangeUnitsPresentFlag(pfAllChangeUnitsPresent: CPointer<*>?): Int = checkHresult(abiISyncChangeWithFilterKeyMap_5(ptr, pfAllChangeUnitsPresent))
    fun GetAllChangeUnitsPresentFlag(pfAllChangeUnitsPresent: CValuesRef<*>?): Int = memScoped { GetAllChangeUnitsPresentFlag(pfAllChangeUnitsPresent?.getPointer(this)) }
    fun GetFilterForgottenKnowledge(dwFilterKey: UInt, ppIFilterForgottenKnowledge: CPointer<*>?): Int = checkHresult(abiISyncChangeWithFilterKeyMap_6(ptr, dwFilterKey, ppIFilterForgottenKnowledge))
    fun GetFilterForgottenKnowledge(dwFilterKey: UInt, ppIFilterForgottenKnowledge: CValuesRef<*>?): Int = memScoped { GetFilterForgottenKnowledge(dwFilterKey, ppIFilterForgottenKnowledge?.getPointer(this)) }
    fun GetFilteredReplicaLearnedKnowledge(pDestinationKnowledge: CPointer<*>?, pNewMoveins: CPointer<*>?, ppLearnedKnowledge: CPointer<*>?): Int = checkHresult(abiISyncChangeWithFilterKeyMap_7(ptr, pDestinationKnowledge, pNewMoveins, ppLearnedKnowledge))
    fun GetFilteredReplicaLearnedKnowledge(pDestinationKnowledge: CValuesRef<*>?, pNewMoveins: CValuesRef<*>?, ppLearnedKnowledge: CValuesRef<*>?): Int = memScoped { GetFilteredReplicaLearnedKnowledge(pDestinationKnowledge?.getPointer(this), pNewMoveins?.getPointer(this), ppLearnedKnowledge?.getPointer(this)) }
    fun GetLearnedFilterForgottenKnowledge(pDestinationKnowledge: CPointer<*>?, pNewMoveins: CPointer<*>?, dwFilterKey: UInt, ppLearnedFilterForgottenKnowledge: CPointer<*>?): Int = checkHresult(abiISyncChangeWithFilterKeyMap_8(ptr, pDestinationKnowledge, pNewMoveins, dwFilterKey, ppLearnedFilterForgottenKnowledge))
    fun GetLearnedFilterForgottenKnowledge(pDestinationKnowledge: CValuesRef<*>?, pNewMoveins: CValuesRef<*>?, dwFilterKey: UInt, ppLearnedFilterForgottenKnowledge: CValuesRef<*>?): Int = memScoped { GetLearnedFilterForgottenKnowledge(pDestinationKnowledge?.getPointer(this), pNewMoveins?.getPointer(this), dwFilterKey, ppLearnedFilterForgottenKnowledge?.getPointer(this)) }
    fun GetFilteredReplicaLearnedForgottenKnowledge(pDestinationKnowledge: CPointer<*>?, pNewMoveins: CPointer<*>?, ppLearnedForgottenKnowledge: CPointer<*>?): Int = checkHresult(abiISyncChangeWithFilterKeyMap_9(ptr, pDestinationKnowledge, pNewMoveins, ppLearnedForgottenKnowledge))
    fun GetFilteredReplicaLearnedForgottenKnowledge(pDestinationKnowledge: CValuesRef<*>?, pNewMoveins: CValuesRef<*>?, ppLearnedForgottenKnowledge: CValuesRef<*>?): Int = memScoped { GetFilteredReplicaLearnedForgottenKnowledge(pDestinationKnowledge?.getPointer(this), pNewMoveins?.getPointer(this), ppLearnedForgottenKnowledge?.getPointer(this)) }
    fun GetFilteredReplicaLearnedForgottenKnowledgeAfterRecoveryComplete(pDestinationKnowledge: CPointer<*>?, pNewMoveins: CPointer<*>?, ppLearnedForgottenKnowledge: CPointer<*>?): Int = checkHresult(abiISyncChangeWithFilterKeyMap_10(ptr, pDestinationKnowledge, pNewMoveins, ppLearnedForgottenKnowledge))
    fun GetFilteredReplicaLearnedForgottenKnowledgeAfterRecoveryComplete(pDestinationKnowledge: CValuesRef<*>?, pNewMoveins: CValuesRef<*>?, ppLearnedForgottenKnowledge: CValuesRef<*>?): Int = memScoped { GetFilteredReplicaLearnedForgottenKnowledgeAfterRecoveryComplete(pDestinationKnowledge?.getPointer(this), pNewMoveins?.getPointer(this), ppLearnedForgottenKnowledge?.getPointer(this)) }
    fun GetLearnedFilterForgottenKnowledgeAfterRecoveryComplete(pDestinationKnowledge: CPointer<*>?, pNewMoveins: CPointer<*>?, dwFilterKey: UInt, ppLearnedFilterForgottenKnowledge: CPointer<*>?): Int = checkHresult(abiISyncChangeWithFilterKeyMap_11(ptr, pDestinationKnowledge, pNewMoveins, dwFilterKey, ppLearnedFilterForgottenKnowledge))
    fun GetLearnedFilterForgottenKnowledgeAfterRecoveryComplete(pDestinationKnowledge: CValuesRef<*>?, pNewMoveins: CValuesRef<*>?, dwFilterKey: UInt, ppLearnedFilterForgottenKnowledge: CValuesRef<*>?): Int = memScoped { GetLearnedFilterForgottenKnowledgeAfterRecoveryComplete(pDestinationKnowledge?.getPointer(this), pNewMoveins?.getPointer(this), dwFilterKey, ppLearnedFilterForgottenKnowledge?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbfe1ef00u, 0xe87du, 0x42fdu, 0xa4e9242d70414aefuL)
    }
}

interface ISyncChangeWithFilterKeyMapImpl {
    fun GetFilterCount(pdwFilterCount: COpaquePointer?): Int
    fun GetFilterChange(dwFilterKey: UInt, pFilterChange: COpaquePointer?): Int
    fun GetAllChangeUnitsPresentFlag(pfAllChangeUnitsPresent: COpaquePointer?): Int
    fun GetFilterForgottenKnowledge(dwFilterKey: UInt, ppIFilterForgottenKnowledge: COpaquePointer?): Int
    fun GetFilteredReplicaLearnedKnowledge(pDestinationKnowledge: COpaquePointer?, pNewMoveins: COpaquePointer?, ppLearnedKnowledge: COpaquePointer?): Int
    fun GetLearnedFilterForgottenKnowledge(pDestinationKnowledge: COpaquePointer?, pNewMoveins: COpaquePointer?, dwFilterKey: UInt, ppLearnedFilterForgottenKnowledge: COpaquePointer?): Int
    fun GetFilteredReplicaLearnedForgottenKnowledge(pDestinationKnowledge: COpaquePointer?, pNewMoveins: COpaquePointer?, ppLearnedForgottenKnowledge: COpaquePointer?): Int
    fun GetFilteredReplicaLearnedForgottenKnowledgeAfterRecoveryComplete(pDestinationKnowledge: COpaquePointer?, pNewMoveins: COpaquePointer?, ppLearnedForgottenKnowledge: COpaquePointer?): Int
    fun GetLearnedFilterForgottenKnowledgeAfterRecoveryComplete(pDestinationKnowledge: COpaquePointer?, pNewMoveins: COpaquePointer?, dwFilterKey: UInt, ppLearnedFilterForgottenKnowledge: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbfe1ef00u, 0xe87du, 0x42fdu, 0xa4e9242d70414aefuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbfe1ef00u, 0xe87du, 0x42fdu, 0xa4e9242d70414aefuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeWithFilterKeyMapImpl).GetFilterCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ISyncChangeWithFilterKeyMapImpl).GetFilterChange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeWithFilterKeyMapImpl).GetAllChangeUnitsPresentFlag(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ISyncChangeWithFilterKeyMapImpl).GetFilterForgottenKnowledge(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISyncChangeWithFilterKeyMapImpl).GetFilteredReplicaLearnedKnowledge(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ISyncChangeWithFilterKeyMapImpl).GetLearnedFilterForgottenKnowledge(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISyncChangeWithFilterKeyMapImpl).GetFilteredReplicaLearnedForgottenKnowledge(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISyncChangeWithFilterKeyMapImpl).GetFilteredReplicaLearnedForgottenKnowledgeAfterRecoveryComplete(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ISyncChangeWithFilterKeyMapImpl).GetLearnedFilterForgottenKnowledgeAfterRecoveryComplete(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiISyncChangeWithPrerequisite_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncChangeWithPrerequisite_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISyncChangeWithPrerequisite(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPrerequisiteKnowledge(ppPrerequisiteKnowledge: CPointer<*>?): Int = checkHresult(abiISyncChangeWithPrerequisite_3(ptr, ppPrerequisiteKnowledge))
    fun GetPrerequisiteKnowledge(ppPrerequisiteKnowledge: CValuesRef<*>?): Int = memScoped { GetPrerequisiteKnowledge(ppPrerequisiteKnowledge?.getPointer(this)) }
    fun GetLearnedKnowledgeWithPrerequisite(pDestinationKnowledge: CPointer<*>?, ppLearnedKnowledgeWithPrerequisite: CPointer<*>?): Int = checkHresult(abiISyncChangeWithPrerequisite_4(ptr, pDestinationKnowledge, ppLearnedKnowledgeWithPrerequisite))
    fun GetLearnedKnowledgeWithPrerequisite(pDestinationKnowledge: CValuesRef<*>?, ppLearnedKnowledgeWithPrerequisite: CValuesRef<*>?): Int = memScoped { GetLearnedKnowledgeWithPrerequisite(pDestinationKnowledge?.getPointer(this), ppLearnedKnowledgeWithPrerequisite?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e38382fu, 0x1589u, 0x48c3u, 0x92e405ecdcb4f3f7uL)
    }
}

interface ISyncChangeWithPrerequisiteImpl {
    fun GetPrerequisiteKnowledge(ppPrerequisiteKnowledge: COpaquePointer?): Int
    fun GetLearnedKnowledgeWithPrerequisite(pDestinationKnowledge: COpaquePointer?, ppLearnedKnowledgeWithPrerequisite: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e38382fu, 0x1589u, 0x48c3u, 0x92e405ecdcb4f3f7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9e38382fu, 0x1589u, 0x48c3u, 0x92e405ecdcb4f3f7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncChangeWithPrerequisiteImpl).GetPrerequisiteKnowledge(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncChangeWithPrerequisiteImpl).GetLearnedKnowledgeWithPrerequisite(a0, a1) } },
            ))
        }
    }
}

private fun abiISyncConstraintCallback_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISyncConstraintCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnConstraintConflict(pConflict: CPointer<*>?): Int = checkHresult(abiISyncConstraintCallback_3(ptr, pConflict))
    fun OnConstraintConflict(pConflict: CValuesRef<*>?): Int = memScoped { OnConstraintConflict(pConflict?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8af3843eu, 0x75b3u, 0x438cu, 0xbb516f020d70d3cbuL)
    }
}

interface ISyncConstraintCallbackImpl {
    fun OnConstraintConflict(pConflict: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8af3843eu, 0x75b3u, 0x438cu, 0xbb516f020d70d3cbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8af3843eu, 0x75b3u, 0x438cu, 0xbb516f020d70d3cbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncConstraintCallbackImpl).OnConstraintConflict(a0) } },
            ))
        }
    }
}

private fun abiISyncDataConverter_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISyncDataConverter_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISyncDataConverter_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISyncDataConverter_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class ISyncDataConverter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ConvertDataRetrieverFromProviderFormat(pUnkDataRetrieverIn: CPointer<*>?, pEnumSyncChanges: CPointer<*>?, ppUnkDataOut: CPointer<*>?): Int = checkHresult(abiISyncDataConverter_3(ptr, pUnkDataRetrieverIn, pEnumSyncChanges, ppUnkDataOut))
    fun ConvertDataRetrieverFromProviderFormat(pUnkDataRetrieverIn: CValuesRef<*>?, pEnumSyncChanges: CValuesRef<*>?, ppUnkDataOut: CValuesRef<*>?): Int = memScoped { ConvertDataRetrieverFromProviderFormat(pUnkDataRetrieverIn?.getPointer(this), pEnumSyncChanges?.getPointer(this), ppUnkDataOut?.getPointer(this)) }
    fun ConvertDataRetrieverToProviderFormat(pUnkDataRetrieverIn: CPointer<*>?, pEnumSyncChanges: CPointer<*>?, ppUnkDataOut: CPointer<*>?): Int = checkHresult(abiISyncDataConverter_4(ptr, pUnkDataRetrieverIn, pEnumSyncChanges, ppUnkDataOut))
    fun ConvertDataRetrieverToProviderFormat(pUnkDataRetrieverIn: CValuesRef<*>?, pEnumSyncChanges: CValuesRef<*>?, ppUnkDataOut: CValuesRef<*>?): Int = memScoped { ConvertDataRetrieverToProviderFormat(pUnkDataRetrieverIn?.getPointer(this), pEnumSyncChanges?.getPointer(this), ppUnkDataOut?.getPointer(this)) }
    fun ConvertDataFromProviderFormat(pDataContext: CPointer<*>?, pUnkDataIn: CPointer<*>?, ppUnkDataOut: CPointer<*>?): Int = checkHresult(abiISyncDataConverter_5(ptr, pDataContext, pUnkDataIn, ppUnkDataOut))
    fun ConvertDataFromProviderFormat(pDataContext: CValuesRef<*>?, pUnkDataIn: CValuesRef<*>?, ppUnkDataOut: CValuesRef<*>?): Int = memScoped { ConvertDataFromProviderFormat(pDataContext?.getPointer(this), pUnkDataIn?.getPointer(this), ppUnkDataOut?.getPointer(this)) }
    fun ConvertDataToProviderFormat(pDataContext: CPointer<*>?, pUnkDataOut: CPointer<*>?, ppUnkDataout: CPointer<*>?): Int = checkHresult(abiISyncDataConverter_6(ptr, pDataContext, pUnkDataOut, ppUnkDataout))
    fun ConvertDataToProviderFormat(pDataContext: CValuesRef<*>?, pUnkDataOut: CValuesRef<*>?, ppUnkDataout: CValuesRef<*>?): Int = memScoped { ConvertDataToProviderFormat(pDataContext?.getPointer(this), pUnkDataOut?.getPointer(this), ppUnkDataout?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x435d4861u, 0x68d5u, 0x44aau, 0xa0f972a0b00ef9cfuL)
    }
}

interface ISyncDataConverterImpl {
    fun ConvertDataRetrieverFromProviderFormat(pUnkDataRetrieverIn: COpaquePointer?, pEnumSyncChanges: COpaquePointer?, ppUnkDataOut: COpaquePointer?): Int
    fun ConvertDataRetrieverToProviderFormat(pUnkDataRetrieverIn: COpaquePointer?, pEnumSyncChanges: COpaquePointer?, ppUnkDataOut: COpaquePointer?): Int
    fun ConvertDataFromProviderFormat(pDataContext: COpaquePointer?, pUnkDataIn: COpaquePointer?, ppUnkDataOut: COpaquePointer?): Int
    fun ConvertDataToProviderFormat(pDataContext: COpaquePointer?, pUnkDataOut: COpaquePointer?, ppUnkDataout: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x435d4861u, 0x68d5u, 0x44aau, 0xa0f972a0b00ef9cfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x435d4861u, 0x68d5u, 0x44aau, 0xa0f972a0b00ef9cfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISyncDataConverterImpl).ConvertDataRetrieverFromProviderFormat(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISyncDataConverterImpl).ConvertDataRetrieverToProviderFormat(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISyncDataConverterImpl).ConvertDataFromProviderFormat(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISyncDataConverterImpl).ConvertDataToProviderFormat(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiISyncFilter_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncFilter_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISyncFilter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsIdentical(pSyncFilter: CPointer<*>?): Int = checkHresult(abiISyncFilter_3(ptr, pSyncFilter))
    fun IsIdentical(pSyncFilter: CValuesRef<*>?): Int = memScoped { IsIdentical(pSyncFilter?.getPointer(this)) }
    fun Serialize(pbSyncFilter: CPointer<*>?, pcbSyncFilter: CPointer<*>?): Int = checkHresult(abiISyncFilter_4(ptr, pbSyncFilter, pcbSyncFilter))
    fun Serialize(pbSyncFilter: CValuesRef<*>?, pcbSyncFilter: CValuesRef<*>?): Int = memScoped { Serialize(pbSyncFilter?.getPointer(this), pcbSyncFilter?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x87a3f15u, 0xfcbu, 0x44c1u, 0x963953c14e2b5506uL)
    }
}

interface ISyncFilterImpl {
    fun IsIdentical(pSyncFilter: COpaquePointer?): Int
    fun Serialize(pbSyncFilter: COpaquePointer?, pcbSyncFilter: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x87a3f15u, 0xfcbu, 0x44c1u, 0x963953c14e2b5506uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x87a3f15u, 0xfcbu, 0x44c1u, 0x963953c14e2b5506uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncFilterImpl).IsIdentical(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncFilterImpl).Serialize(a0, a1) } },
            ))
        }
    }
}

private fun abiISyncFilterDeserializer_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class ISyncFilterDeserializer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun DeserializeSyncFilter(pbSyncFilter: CPointer<*>?, dwCbSyncFilter: UInt, ppISyncFilter: CPointer<*>?): Int = checkHresult(abiISyncFilterDeserializer_3(ptr, pbSyncFilter, dwCbSyncFilter, ppISyncFilter))
    fun DeserializeSyncFilter(pbSyncFilter: CValuesRef<*>?, dwCbSyncFilter: UInt, ppISyncFilter: CValuesRef<*>?): Int = memScoped { DeserializeSyncFilter(pbSyncFilter?.getPointer(this), dwCbSyncFilter, ppISyncFilter?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb45b7a72u, 0xe5c7u, 0x46beu, 0x9c8277b8b15dab8auL)
    }
}

interface ISyncFilterDeserializerImpl {
    fun DeserializeSyncFilter(pbSyncFilter: COpaquePointer?, dwCbSyncFilter: UInt, ppISyncFilter: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb45b7a72u, 0xe5c7u, 0x46beu, 0x9c8277b8b15dab8auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb45b7a72u, 0xe5c7u, 0x46beu, 0x9c8277b8b15dab8auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISyncFilterDeserializerImpl).DeserializeSyncFilter(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiISyncFilterInfo_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISyncFilterInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Serialize(pbBuffer: CPointer<*>?, pcbBuffer: CPointer<*>?): Int = checkHresult(abiISyncFilterInfo_3(ptr, pbBuffer, pcbBuffer))
    fun Serialize(pbBuffer: CValuesRef<*>?, pcbBuffer: CValuesRef<*>?): Int = memScoped { Serialize(pbBuffer?.getPointer(this), pcbBuffer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x794eaaf8u, 0x3f2eu, 0x47e6u, 0x972817e6fcf94cb7uL)
    }
}

interface ISyncFilterInfoImpl {
    fun Serialize(pbBuffer: COpaquePointer?, pcbBuffer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x794eaaf8u, 0x3f2eu, 0x47e6u, 0x972817e6fcf94cb7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x794eaaf8u, 0x3f2eu, 0x47e6u, 0x972817e6fcf94cb7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncFilterInfoImpl).Serialize(a0, a1) } },
            ))
        }
    }
}

private fun abiISyncFilterInfo2_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISyncFilterInfo2(ptr: COpaquePointer) : ISyncFilterInfo(ptr) {
    fun GetFlags(pdwFlags: CPointer<*>?): Int = checkHresult(abiISyncFilterInfo2_4(ptr, pdwFlags))
    fun GetFlags(pdwFlags: CValuesRef<*>?): Int = memScoped { GetFlags(pdwFlags?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19b394bau, 0xe3d0u, 0x468cu, 0x934d321968b2ab34uL)
    }
}

interface ISyncFilterInfo2Impl : ISyncFilterInfoImpl {
    fun GetFlags(pdwFlags: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19b394bau, 0xe3d0u, 0x468cu, 0x934d321968b2ab34uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x19b394bau, 0xe3d0u, 0x468cu, 0x934d321968b2ab34uL), guidOf(0x794eaaf8u, 0x3f2eu, 0x47e6u, 0x972817e6fcf94cb7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncFilterInfo2Impl).Serialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncFilterInfo2Impl).GetFlags(a0) } },
            ))
        }
    }
}

private fun abiISyncFullEnumerationChange_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncFullEnumerationChange_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISyncFullEnumerationChange(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetLearnedKnowledgeAfterRecoveryComplete(ppLearnedKnowledge: CPointer<*>?): Int = checkHresult(abiISyncFullEnumerationChange_3(ptr, ppLearnedKnowledge))
    fun GetLearnedKnowledgeAfterRecoveryComplete(ppLearnedKnowledge: CValuesRef<*>?): Int = memScoped { GetLearnedKnowledgeAfterRecoveryComplete(ppLearnedKnowledge?.getPointer(this)) }
    fun GetLearnedForgottenKnowledge(ppLearnedForgottenKnowledge: CPointer<*>?): Int = checkHresult(abiISyncFullEnumerationChange_4(ptr, ppLearnedForgottenKnowledge))
    fun GetLearnedForgottenKnowledge(ppLearnedForgottenKnowledge: CValuesRef<*>?): Int = memScoped { GetLearnedForgottenKnowledge(ppLearnedForgottenKnowledge?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9785e0bdu, 0xbdffu, 0x40c4u, 0x98c5b34b2f1991b3uL)
    }
}

interface ISyncFullEnumerationChangeImpl {
    fun GetLearnedKnowledgeAfterRecoveryComplete(ppLearnedKnowledge: COpaquePointer?): Int
    fun GetLearnedForgottenKnowledge(ppLearnedForgottenKnowledge: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9785e0bdu, 0xbdffu, 0x40c4u, 0x98c5b34b2f1991b3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9785e0bdu, 0xbdffu, 0x40c4u, 0x98c5b34b2f1991b3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncFullEnumerationChangeImpl).GetLearnedKnowledgeAfterRecoveryComplete(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncFullEnumerationChangeImpl).GetLearnedForgottenKnowledge(a0) } },
            ))
        }
    }
}

private fun abiISyncFullEnumerationChangeBatch_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncFullEnumerationChangeBatch_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyncFullEnumerationChangeBatch_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISyncFullEnumerationChangeBatch(ptr: COpaquePointer) : ISyncChangeBatchBase(ptr) {
    fun GetLearnedKnowledgeAfterRecoveryComplete(ppLearnedKnowledgeAfterRecoveryComplete: CPointer<*>?): Int = checkHresult(abiISyncFullEnumerationChangeBatch_17(ptr, ppLearnedKnowledgeAfterRecoveryComplete))
    fun GetLearnedKnowledgeAfterRecoveryComplete(ppLearnedKnowledgeAfterRecoveryComplete: CValuesRef<*>?): Int = memScoped { GetLearnedKnowledgeAfterRecoveryComplete(ppLearnedKnowledgeAfterRecoveryComplete?.getPointer(this)) }
    fun GetClosedLowerBoundItemId(pbClosedLowerBoundItemId: CPointer<*>?, pcbIdSize: CPointer<*>?): Int = checkHresult(abiISyncFullEnumerationChangeBatch_18(ptr, pbClosedLowerBoundItemId, pcbIdSize))
    fun GetClosedLowerBoundItemId(pbClosedLowerBoundItemId: CValuesRef<*>?, pcbIdSize: CValuesRef<*>?): Int = memScoped { GetClosedLowerBoundItemId(pbClosedLowerBoundItemId?.getPointer(this), pcbIdSize?.getPointer(this)) }
    fun GetClosedUpperBoundItemId(pbClosedUpperBoundItemId: CPointer<*>?, pcbIdSize: CPointer<*>?): Int = checkHresult(abiISyncFullEnumerationChangeBatch_19(ptr, pbClosedUpperBoundItemId, pcbIdSize))
    fun GetClosedUpperBoundItemId(pbClosedUpperBoundItemId: CValuesRef<*>?, pcbIdSize: CValuesRef<*>?): Int = memScoped { GetClosedUpperBoundItemId(pbClosedUpperBoundItemId?.getPointer(this), pcbIdSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef64197du, 0x4f44u, 0x4ea2u, 0xb3554524713e3beduL)
    }
}

interface ISyncFullEnumerationChangeBatchImpl : ISyncChangeBatchBaseImpl {
    fun GetLearnedKnowledgeAfterRecoveryComplete(ppLearnedKnowledgeAfterRecoveryComplete: COpaquePointer?): Int
    fun GetClosedLowerBoundItemId(pbClosedLowerBoundItemId: COpaquePointer?, pcbIdSize: COpaquePointer?): Int
    fun GetClosedUpperBoundItemId(pbClosedUpperBoundItemId: COpaquePointer?, pcbIdSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef64197du, 0x4f44u, 0x4ea2u, 0xb3554524713e3beduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xef64197du, 0x4f44u, 0x4ea2u, 0xb3554524713e3beduL), guidOf(0x52f6e694u, 0x6a71u, 0x4494u, 0xa184a8311bf5d227uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncFullEnumerationChangeBatchImpl).GetChangeEnumerator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncFullEnumerationChangeBatchImpl).GetIsLastBatch(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncFullEnumerationChangeBatchImpl).GetWorkEstimateForBatch(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncFullEnumerationChangeBatchImpl).GetRemainingWorkEstimateForSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncFullEnumerationChangeBatchImpl).BeginOrderedGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncFullEnumerationChangeBatchImpl).EndOrderedGroup(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as ISyncFullEnumerationChangeBatchImpl).AddItemMetadataToGroup(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncFullEnumerationChangeBatchImpl).GetLearnedKnowledge(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncFullEnumerationChangeBatchImpl).GetPrerequisiteKnowledge(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncFullEnumerationChangeBatchImpl).GetSourceForgottenKnowledge(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISyncFullEnumerationChangeBatchImpl).SetLastBatch() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISyncFullEnumerationChangeBatchImpl).SetWorkEstimateForBatch(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISyncFullEnumerationChangeBatchImpl).SetRemainingWorkEstimateForSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncFullEnumerationChangeBatchImpl).Serialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncFullEnumerationChangeBatchImpl).GetLearnedKnowledgeAfterRecoveryComplete(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncFullEnumerationChangeBatchImpl).GetClosedLowerBoundItemId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncFullEnumerationChangeBatchImpl).GetClosedUpperBoundItemId(a0, a1) } },
            ))
        }
    }
}

private fun abiISyncFullEnumerationChangeBatch2_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5.toInt(), address(a6))

open class ISyncFullEnumerationChangeBatch2(ptr: COpaquePointer) : ISyncFullEnumerationChangeBatch(ptr) {
    fun AddMergeTombstoneMetadataToGroup(pbOwnerReplicaId: CPointer<*>?, pbWinnerItemId: CPointer<*>?, pbItemId: CPointer<*>?, pChangeVersion: CPointer<*>?, pCreationVersion: CPointer<*>?, dwWorkForChange: UInt, ppChangeBuilder: CPointer<*>?): Int = checkHresult(abiISyncFullEnumerationChangeBatch2_20(ptr, pbOwnerReplicaId, pbWinnerItemId, pbItemId, pChangeVersion, pCreationVersion, dwWorkForChange, ppChangeBuilder))
    fun AddMergeTombstoneMetadataToGroup(pbOwnerReplicaId: CValuesRef<*>?, pbWinnerItemId: CValuesRef<*>?, pbItemId: CValuesRef<*>?, pChangeVersion: CValuesRef<*>?, pCreationVersion: CValuesRef<*>?, dwWorkForChange: UInt, ppChangeBuilder: CValuesRef<*>?): Int = memScoped { AddMergeTombstoneMetadataToGroup(pbOwnerReplicaId?.getPointer(this), pbWinnerItemId?.getPointer(this), pbItemId?.getPointer(this), pChangeVersion?.getPointer(this), pCreationVersion?.getPointer(this), dwWorkForChange, ppChangeBuilder?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe06449f4u, 0xa205u, 0x4b65u, 0x972401b22101eec1uL)
    }
}

interface ISyncFullEnumerationChangeBatch2Impl : ISyncFullEnumerationChangeBatchImpl {
    fun AddMergeTombstoneMetadataToGroup(pbOwnerReplicaId: COpaquePointer?, pbWinnerItemId: COpaquePointer?, pbItemId: COpaquePointer?, pChangeVersion: COpaquePointer?, pCreationVersion: COpaquePointer?, dwWorkForChange: UInt, ppChangeBuilder: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe06449f4u, 0xa205u, 0x4b65u, 0x972401b22101eec1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe06449f4u, 0xa205u, 0x4b65u, 0x972401b22101eec1uL), guidOf(0xef64197du, 0x4f44u, 0x4ea2u, 0xb3554524713e3beduL), guidOf(0x52f6e694u, 0x6a71u, 0x4494u, 0xa184a8311bf5d227uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncFullEnumerationChangeBatch2Impl).GetChangeEnumerator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncFullEnumerationChangeBatch2Impl).GetIsLastBatch(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncFullEnumerationChangeBatch2Impl).GetWorkEstimateForBatch(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncFullEnumerationChangeBatch2Impl).GetRemainingWorkEstimateForSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncFullEnumerationChangeBatch2Impl).BeginOrderedGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncFullEnumerationChangeBatch2Impl).EndOrderedGroup(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as ISyncFullEnumerationChangeBatch2Impl).AddItemMetadataToGroup(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncFullEnumerationChangeBatch2Impl).GetLearnedKnowledge(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncFullEnumerationChangeBatch2Impl).GetPrerequisiteKnowledge(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncFullEnumerationChangeBatch2Impl).GetSourceForgottenKnowledge(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISyncFullEnumerationChangeBatch2Impl).SetLastBatch() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISyncFullEnumerationChangeBatch2Impl).SetWorkEstimateForBatch(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISyncFullEnumerationChangeBatch2Impl).SetRemainingWorkEstimateForSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncFullEnumerationChangeBatch2Impl).Serialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncFullEnumerationChangeBatch2Impl).GetLearnedKnowledgeAfterRecoveryComplete(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncFullEnumerationChangeBatch2Impl).GetClosedLowerBoundItemId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncFullEnumerationChangeBatch2Impl).GetClosedUpperBoundItemId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as ISyncFullEnumerationChangeBatch2Impl).AddMergeTombstoneMetadataToGroup(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiISyncKnowledge_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyncKnowledge_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiISyncKnowledge_5(self: COpaquePointer?, a0: ULong): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiISyncKnowledge_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISyncKnowledge_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiISyncKnowledge_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyncKnowledge_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncKnowledge_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncKnowledge_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiISyncKnowledge_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyncKnowledge_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncKnowledge_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyncKnowledge_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISyncKnowledge_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyncKnowledge_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncKnowledge_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyncKnowledge_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncKnowledge_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyncKnowledge_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyncKnowledge_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyncKnowledge_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyncKnowledge_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISyncKnowledge_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiISyncKnowledge_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISyncKnowledge(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetOwnerReplicaId(pbReplicaId: CPointer<*>?, pcbIdSize: CPointer<*>?): Int = checkHresult(abiISyncKnowledge_3(ptr, pbReplicaId, pcbIdSize))
    fun GetOwnerReplicaId(pbReplicaId: CValuesRef<*>?, pcbIdSize: CValuesRef<*>?): Int = memScoped { GetOwnerReplicaId(pbReplicaId?.getPointer(this), pcbIdSize?.getPointer(this)) }
    fun Serialize(fSerializeReplicaKeyMap: Int, pbKnowledge: CPointer<*>?, pcbKnowledge: CPointer<*>?): Int = checkHresult(abiISyncKnowledge_4(ptr, fSerializeReplicaKeyMap, pbKnowledge, pcbKnowledge))
    fun Serialize(fSerializeReplicaKeyMap: Int, pbKnowledge: CValuesRef<*>?, pcbKnowledge: CValuesRef<*>?): Int = memScoped { Serialize(fSerializeReplicaKeyMap, pbKnowledge?.getPointer(this), pcbKnowledge?.getPointer(this)) }
    fun SetLocalTickCount(ullTickCount: ULong): Int = checkHresult(abiISyncKnowledge_5(ptr, ullTickCount))
    fun ContainsChange(pbVersionOwnerReplicaId: CPointer<*>?, pgidItemId: CPointer<*>?, pSyncVersion: CPointer<*>?): Int = checkHresult(abiISyncKnowledge_6(ptr, pbVersionOwnerReplicaId, pgidItemId, pSyncVersion))
    fun ContainsChange(pbVersionOwnerReplicaId: CValuesRef<*>?, pgidItemId: CValuesRef<*>?, pSyncVersion: CValuesRef<*>?): Int = memScoped { ContainsChange(pbVersionOwnerReplicaId?.getPointer(this), pgidItemId?.getPointer(this), pSyncVersion?.getPointer(this)) }
    fun ContainsChangeUnit(pbVersionOwnerReplicaId: CPointer<*>?, pbItemId: CPointer<*>?, pbChangeUnitId: CPointer<*>?, pSyncVersion: CPointer<*>?): Int = checkHresult(abiISyncKnowledge_7(ptr, pbVersionOwnerReplicaId, pbItemId, pbChangeUnitId, pSyncVersion))
    fun ContainsChangeUnit(pbVersionOwnerReplicaId: CValuesRef<*>?, pbItemId: CValuesRef<*>?, pbChangeUnitId: CValuesRef<*>?, pSyncVersion: CValuesRef<*>?): Int = memScoped { ContainsChangeUnit(pbVersionOwnerReplicaId?.getPointer(this), pbItemId?.getPointer(this), pbChangeUnitId?.getPointer(this), pSyncVersion?.getPointer(this)) }
    fun GetScopeVector(riid: CPointer<*>?, ppUnk: CPointer<*>?): Int = checkHresult(abiISyncKnowledge_8(ptr, riid, ppUnk))
    fun GetScopeVector(riid: CValuesRef<*>?, ppUnk: CValuesRef<*>?): Int = memScoped { GetScopeVector(riid?.getPointer(this), ppUnk?.getPointer(this)) }
    fun GetReplicaKeyMap(ppReplicaKeyMap: CPointer<*>?): Int = checkHresult(abiISyncKnowledge_9(ptr, ppReplicaKeyMap))
    fun GetReplicaKeyMap(ppReplicaKeyMap: CValuesRef<*>?): Int = memScoped { GetReplicaKeyMap(ppReplicaKeyMap?.getPointer(this)) }
    fun Clone(ppClonedKnowledge: CPointer<*>?): Int = checkHresult(abiISyncKnowledge_10(ptr, ppClonedKnowledge))
    fun Clone(ppClonedKnowledge: CValuesRef<*>?): Int = memScoped { Clone(ppClonedKnowledge?.getPointer(this)) }
    fun ConvertVersion(pKnowledgeIn: CPointer<*>?, pbCurrentOwnerId: CPointer<*>?, pVersionIn: CPointer<*>?, pbNewOwnerId: CPointer<*>?, pcbIdSize: CPointer<*>?, pVersionOut: CPointer<*>?): Int = checkHresult(abiISyncKnowledge_11(ptr, pKnowledgeIn, pbCurrentOwnerId, pVersionIn, pbNewOwnerId, pcbIdSize, pVersionOut))
    fun ConvertVersion(pKnowledgeIn: CValuesRef<*>?, pbCurrentOwnerId: CValuesRef<*>?, pVersionIn: CValuesRef<*>?, pbNewOwnerId: CValuesRef<*>?, pcbIdSize: CValuesRef<*>?, pVersionOut: CValuesRef<*>?): Int = memScoped { ConvertVersion(pKnowledgeIn?.getPointer(this), pbCurrentOwnerId?.getPointer(this), pVersionIn?.getPointer(this), pbNewOwnerId?.getPointer(this), pcbIdSize?.getPointer(this), pVersionOut?.getPointer(this)) }
    fun MapRemoteToLocal(pRemoteKnowledge: CPointer<*>?, ppMappedKnowledge: CPointer<*>?): Int = checkHresult(abiISyncKnowledge_12(ptr, pRemoteKnowledge, ppMappedKnowledge))
    fun MapRemoteToLocal(pRemoteKnowledge: CValuesRef<*>?, ppMappedKnowledge: CValuesRef<*>?): Int = memScoped { MapRemoteToLocal(pRemoteKnowledge?.getPointer(this), ppMappedKnowledge?.getPointer(this)) }
    fun Union(pKnowledge: CPointer<*>?): Int = checkHresult(abiISyncKnowledge_13(ptr, pKnowledge))
    fun Union(pKnowledge: CValuesRef<*>?): Int = memScoped { Union(pKnowledge?.getPointer(this)) }
    fun ProjectOntoItem(pbItemId: CPointer<*>?, ppKnowledgeOut: CPointer<*>?): Int = checkHresult(abiISyncKnowledge_14(ptr, pbItemId, ppKnowledgeOut))
    fun ProjectOntoItem(pbItemId: CValuesRef<*>?, ppKnowledgeOut: CValuesRef<*>?): Int = memScoped { ProjectOntoItem(pbItemId?.getPointer(this), ppKnowledgeOut?.getPointer(this)) }
    fun ProjectOntoChangeUnit(pbItemId: CPointer<*>?, pbChangeUnitId: CPointer<*>?, ppKnowledgeOut: CPointer<*>?): Int = checkHresult(abiISyncKnowledge_15(ptr, pbItemId, pbChangeUnitId, ppKnowledgeOut))
    fun ProjectOntoChangeUnit(pbItemId: CValuesRef<*>?, pbChangeUnitId: CValuesRef<*>?, ppKnowledgeOut: CValuesRef<*>?): Int = memScoped { ProjectOntoChangeUnit(pbItemId?.getPointer(this), pbChangeUnitId?.getPointer(this), ppKnowledgeOut?.getPointer(this)) }
    fun ProjectOntoRange(psrngSyncRange: CPointer<*>?, ppKnowledgeOut: CPointer<*>?): Int = checkHresult(abiISyncKnowledge_16(ptr, psrngSyncRange, ppKnowledgeOut))
    fun ProjectOntoRange(psrngSyncRange: CValuesRef<*>?, ppKnowledgeOut: CValuesRef<*>?): Int = memScoped { ProjectOntoRange(psrngSyncRange?.getPointer(this), ppKnowledgeOut?.getPointer(this)) }
    fun ExcludeItem(pbItemId: CPointer<*>?): Int = checkHresult(abiISyncKnowledge_17(ptr, pbItemId))
    fun ExcludeItem(pbItemId: CValuesRef<*>?): Int = memScoped { ExcludeItem(pbItemId?.getPointer(this)) }
    fun ExcludeChangeUnit(pbItemId: CPointer<*>?, pbChangeUnitId: CPointer<*>?): Int = checkHresult(abiISyncKnowledge_18(ptr, pbItemId, pbChangeUnitId))
    fun ExcludeChangeUnit(pbItemId: CValuesRef<*>?, pbChangeUnitId: CValuesRef<*>?): Int = memScoped { ExcludeChangeUnit(pbItemId?.getPointer(this), pbChangeUnitId?.getPointer(this)) }
    fun ContainsKnowledge(pKnowledge: CPointer<*>?): Int = checkHresult(abiISyncKnowledge_19(ptr, pKnowledge))
    fun ContainsKnowledge(pKnowledge: CValuesRef<*>?): Int = memScoped { ContainsKnowledge(pKnowledge?.getPointer(this)) }
    fun FindMinTickCountForReplica(pbReplicaId: CPointer<*>?, pullReplicaTickCount: CPointer<*>?): Int = checkHresult(abiISyncKnowledge_20(ptr, pbReplicaId, pullReplicaTickCount))
    fun FindMinTickCountForReplica(pbReplicaId: CValuesRef<*>?, pullReplicaTickCount: CValuesRef<*>?): Int = memScoped { FindMinTickCountForReplica(pbReplicaId?.getPointer(this), pullReplicaTickCount?.getPointer(this)) }
    fun GetRangeExceptions(riid: CPointer<*>?, ppUnk: CPointer<*>?): Int = checkHresult(abiISyncKnowledge_21(ptr, riid, ppUnk))
    fun GetRangeExceptions(riid: CValuesRef<*>?, ppUnk: CValuesRef<*>?): Int = memScoped { GetRangeExceptions(riid?.getPointer(this), ppUnk?.getPointer(this)) }
    fun GetSingleItemExceptions(riid: CPointer<*>?, ppUnk: CPointer<*>?): Int = checkHresult(abiISyncKnowledge_22(ptr, riid, ppUnk))
    fun GetSingleItemExceptions(riid: CValuesRef<*>?, ppUnk: CValuesRef<*>?): Int = memScoped { GetSingleItemExceptions(riid?.getPointer(this), ppUnk?.getPointer(this)) }
    fun GetChangeUnitExceptions(riid: CPointer<*>?, ppUnk: CPointer<*>?): Int = checkHresult(abiISyncKnowledge_23(ptr, riid, ppUnk))
    fun GetChangeUnitExceptions(riid: CValuesRef<*>?, ppUnk: CValuesRef<*>?): Int = memScoped { GetChangeUnitExceptions(riid?.getPointer(this), ppUnk?.getPointer(this)) }
    fun FindClockVectorForItem(pbItemId: CPointer<*>?, riid: CPointer<*>?, ppUnk: CPointer<*>?): Int = checkHresult(abiISyncKnowledge_24(ptr, pbItemId, riid, ppUnk))
    fun FindClockVectorForItem(pbItemId: CValuesRef<*>?, riid: CValuesRef<*>?, ppUnk: CValuesRef<*>?): Int = memScoped { FindClockVectorForItem(pbItemId?.getPointer(this), riid?.getPointer(this), ppUnk?.getPointer(this)) }
    fun FindClockVectorForChangeUnit(pbItemId: CPointer<*>?, pbChangeUnitId: CPointer<*>?, riid: CPointer<*>?, ppUnk: CPointer<*>?): Int = checkHresult(abiISyncKnowledge_25(ptr, pbItemId, pbChangeUnitId, riid, ppUnk))
    fun FindClockVectorForChangeUnit(pbItemId: CValuesRef<*>?, pbChangeUnitId: CValuesRef<*>?, riid: CValuesRef<*>?, ppUnk: CValuesRef<*>?): Int = memScoped { FindClockVectorForChangeUnit(pbItemId?.getPointer(this), pbChangeUnitId?.getPointer(this), riid?.getPointer(this), ppUnk?.getPointer(this)) }
    fun GetVersion(pdwVersion: CPointer<*>?): Int = checkHresult(abiISyncKnowledge_26(ptr, pdwVersion))
    fun GetVersion(pdwVersion: CValuesRef<*>?): Int = memScoped { GetVersion(pdwVersion?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x615bbb53u, 0xc945u, 0x4203u, 0xbf4b2cb65919a0aauL)
    }
}

interface ISyncKnowledgeImpl {
    fun GetOwnerReplicaId(pbReplicaId: COpaquePointer?, pcbIdSize: COpaquePointer?): Int
    fun Serialize(fSerializeReplicaKeyMap: Int, pbKnowledge: COpaquePointer?, pcbKnowledge: COpaquePointer?): Int
    fun SetLocalTickCount(ullTickCount: ULong): Int
    fun ContainsChange(pbVersionOwnerReplicaId: COpaquePointer?, pgidItemId: COpaquePointer?, pSyncVersion: COpaquePointer?): Int
    fun ContainsChangeUnit(pbVersionOwnerReplicaId: COpaquePointer?, pbItemId: COpaquePointer?, pbChangeUnitId: COpaquePointer?, pSyncVersion: COpaquePointer?): Int
    fun GetScopeVector(riid: COpaquePointer?, ppUnk: COpaquePointer?): Int
    fun GetReplicaKeyMap(ppReplicaKeyMap: COpaquePointer?): Int
    fun Clone(ppClonedKnowledge: COpaquePointer?): Int
    fun ConvertVersion(pKnowledgeIn: COpaquePointer?, pbCurrentOwnerId: COpaquePointer?, pVersionIn: COpaquePointer?, pbNewOwnerId: COpaquePointer?, pcbIdSize: COpaquePointer?, pVersionOut: COpaquePointer?): Int
    fun MapRemoteToLocal(pRemoteKnowledge: COpaquePointer?, ppMappedKnowledge: COpaquePointer?): Int
    fun Union(pKnowledge: COpaquePointer?): Int
    fun ProjectOntoItem(pbItemId: COpaquePointer?, ppKnowledgeOut: COpaquePointer?): Int
    fun ProjectOntoChangeUnit(pbItemId: COpaquePointer?, pbChangeUnitId: COpaquePointer?, ppKnowledgeOut: COpaquePointer?): Int
    fun ProjectOntoRange(psrngSyncRange: COpaquePointer?, ppKnowledgeOut: COpaquePointer?): Int
    fun ExcludeItem(pbItemId: COpaquePointer?): Int
    fun ExcludeChangeUnit(pbItemId: COpaquePointer?, pbChangeUnitId: COpaquePointer?): Int
    fun ContainsKnowledge(pKnowledge: COpaquePointer?): Int
    fun FindMinTickCountForReplica(pbReplicaId: COpaquePointer?, pullReplicaTickCount: COpaquePointer?): Int
    fun GetRangeExceptions(riid: COpaquePointer?, ppUnk: COpaquePointer?): Int
    fun GetSingleItemExceptions(riid: COpaquePointer?, ppUnk: COpaquePointer?): Int
    fun GetChangeUnitExceptions(riid: COpaquePointer?, ppUnk: COpaquePointer?): Int
    fun FindClockVectorForItem(pbItemId: COpaquePointer?, riid: COpaquePointer?, ppUnk: COpaquePointer?): Int
    fun FindClockVectorForChangeUnit(pbItemId: COpaquePointer?, pbChangeUnitId: COpaquePointer?, riid: COpaquePointer?, ppUnk: COpaquePointer?): Int
    fun GetVersion(pdwVersion: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x615bbb53u, 0xc945u, 0x4203u, 0xbf4b2cb65919a0aauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x615bbb53u, 0xc945u, 0x4203u, 0xbf4b2cb65919a0aauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncKnowledgeImpl).GetOwnerReplicaId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISyncKnowledgeImpl).Serialize(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ISyncKnowledgeImpl).SetLocalTickCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISyncKnowledgeImpl).ContainsChange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISyncKnowledgeImpl).ContainsChangeUnit(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncKnowledgeImpl).GetScopeVector(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncKnowledgeImpl).GetReplicaKeyMap(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncKnowledgeImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ISyncKnowledgeImpl).ConvertVersion(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncKnowledgeImpl).MapRemoteToLocal(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncKnowledgeImpl).Union(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncKnowledgeImpl).ProjectOntoItem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISyncKnowledgeImpl).ProjectOntoChangeUnit(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncKnowledgeImpl).ProjectOntoRange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncKnowledgeImpl).ExcludeItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncKnowledgeImpl).ExcludeChangeUnit(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncKnowledgeImpl).ContainsKnowledge(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncKnowledgeImpl).FindMinTickCountForReplica(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncKnowledgeImpl).GetRangeExceptions(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncKnowledgeImpl).GetSingleItemExceptions(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncKnowledgeImpl).GetChangeUnitExceptions(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISyncKnowledgeImpl).FindClockVectorForItem(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISyncKnowledgeImpl).FindClockVectorForChangeUnit(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncKnowledgeImpl).GetVersion(a0) } },
            ))
        }
    }
}

private fun abiISyncKnowledge2_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncKnowledge2_28(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiISyncKnowledge2_29(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2), address(a3))

private fun abiISyncKnowledge2_30(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISyncKnowledge2_31(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyncKnowledge2_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncKnowledge2_33(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISyncKnowledge2_34(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyncKnowledge2_35(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISyncKnowledge2_36(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISyncKnowledge2_37(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyncKnowledge2_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncKnowledge2_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncKnowledge2_40(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISyncKnowledge2(ptr: COpaquePointer) : ISyncKnowledge(ptr) {
    fun GetIdParameters(pIdParameters: CPointer<*>?): Int = checkHresult(abiISyncKnowledge2_27(ptr, pIdParameters))
    fun GetIdParameters(pIdParameters: CValuesRef<*>?): Int = memScoped { GetIdParameters(pIdParameters?.getPointer(this)) }
    fun ProjectOntoColumnSet(ppColumns: CPointer<*>?, count: UInt, ppiKnowledgeOut: CPointer<*>?): Int = checkHresult(abiISyncKnowledge2_28(ptr, ppColumns, count, ppiKnowledgeOut))
    fun ProjectOntoColumnSet(ppColumns: CValuesRef<*>?, count: UInt, ppiKnowledgeOut: CValuesRef<*>?): Int = memScoped { ProjectOntoColumnSet(ppColumns?.getPointer(this), count, ppiKnowledgeOut?.getPointer(this)) }
    fun SerializeWithOptions(targetFormatVersion: Int, dwFlags: UInt, pbBuffer: CPointer<*>?, pdwSerializedSize: CPointer<*>?): Int = checkHresult(abiISyncKnowledge2_29(ptr, targetFormatVersion, dwFlags, pbBuffer, pdwSerializedSize))
    fun SerializeWithOptions(targetFormatVersion: Int, dwFlags: UInt, pbBuffer: CValuesRef<*>?, pdwSerializedSize: CValuesRef<*>?): Int = memScoped { SerializeWithOptions(targetFormatVersion, dwFlags, pbBuffer?.getPointer(this), pdwSerializedSize?.getPointer(this)) }
    fun GetLowestUncontainedId(piSyncKnowledge: CPointer<*>?, pbItemId: CPointer<*>?, pcbItemIdSize: CPointer<*>?): Int = checkHresult(abiISyncKnowledge2_30(ptr, piSyncKnowledge, pbItemId, pcbItemIdSize))
    fun GetLowestUncontainedId(piSyncKnowledge: CValuesRef<*>?, pbItemId: CValuesRef<*>?, pcbItemIdSize: CValuesRef<*>?): Int = memScoped { GetLowestUncontainedId(piSyncKnowledge?.getPointer(this), pbItemId?.getPointer(this), pcbItemIdSize?.getPointer(this)) }
    fun GetInspector(riid: CPointer<*>?, ppiInspector: CPointer<*>?): Int = checkHresult(abiISyncKnowledge2_31(ptr, riid, ppiInspector))
    fun GetInspector(riid: CValuesRef<*>?, ppiInspector: CValuesRef<*>?): Int = memScoped { GetInspector(riid?.getPointer(this), ppiInspector?.getPointer(this)) }
    fun GetMinimumSupportedVersion(pVersion: CPointer<*>?): Int = checkHresult(abiISyncKnowledge2_32(ptr, pVersion))
    fun GetMinimumSupportedVersion(pVersion: CValuesRef<*>?): Int = memScoped { GetMinimumSupportedVersion(pVersion?.getPointer(this)) }
    fun GetStatistics(which: Int, pValue: CPointer<*>?): Int = checkHresult(abiISyncKnowledge2_33(ptr, which, pValue))
    fun GetStatistics(which: Int, pValue: CValuesRef<*>?): Int = memScoped { GetStatistics(which, pValue?.getPointer(this)) }
    fun ContainsKnowledgeForItem(pKnowledge: CPointer<*>?, pbItemId: CPointer<*>?): Int = checkHresult(abiISyncKnowledge2_34(ptr, pKnowledge, pbItemId))
    fun ContainsKnowledgeForItem(pKnowledge: CValuesRef<*>?, pbItemId: CValuesRef<*>?): Int = memScoped { ContainsKnowledgeForItem(pKnowledge?.getPointer(this), pbItemId?.getPointer(this)) }
    fun ContainsKnowledgeForChangeUnit(pKnowledge: CPointer<*>?, pbItemId: CPointer<*>?, pbChangeUnitId: CPointer<*>?): Int = checkHresult(abiISyncKnowledge2_35(ptr, pKnowledge, pbItemId, pbChangeUnitId))
    fun ContainsKnowledgeForChangeUnit(pKnowledge: CValuesRef<*>?, pbItemId: CValuesRef<*>?, pbChangeUnitId: CValuesRef<*>?): Int = memScoped { ContainsKnowledgeForChangeUnit(pKnowledge?.getPointer(this), pbItemId?.getPointer(this), pbChangeUnitId?.getPointer(this)) }
    fun ProjectOntoKnowledgeWithPrerequisite(pPrerequisiteKnowledge: CPointer<*>?, pTemplateKnowledge: CPointer<*>?, ppProjectedKnowledge: CPointer<*>?): Int = checkHresult(abiISyncKnowledge2_36(ptr, pPrerequisiteKnowledge, pTemplateKnowledge, ppProjectedKnowledge))
    fun ProjectOntoKnowledgeWithPrerequisite(pPrerequisiteKnowledge: CValuesRef<*>?, pTemplateKnowledge: CValuesRef<*>?, ppProjectedKnowledge: CValuesRef<*>?): Int = memScoped { ProjectOntoKnowledgeWithPrerequisite(pPrerequisiteKnowledge?.getPointer(this), pTemplateKnowledge?.getPointer(this), ppProjectedKnowledge?.getPointer(this)) }
    fun Complement(pSyncKnowledge: CPointer<*>?, ppComplementedKnowledge: CPointer<*>?): Int = checkHresult(abiISyncKnowledge2_37(ptr, pSyncKnowledge, ppComplementedKnowledge))
    fun Complement(pSyncKnowledge: CValuesRef<*>?, ppComplementedKnowledge: CValuesRef<*>?): Int = memScoped { Complement(pSyncKnowledge?.getPointer(this), ppComplementedKnowledge?.getPointer(this)) }
    fun IntersectsWithKnowledge(pSyncKnowledge: CPointer<*>?): Int = checkHresult(abiISyncKnowledge2_38(ptr, pSyncKnowledge))
    fun IntersectsWithKnowledge(pSyncKnowledge: CValuesRef<*>?): Int = memScoped { IntersectsWithKnowledge(pSyncKnowledge?.getPointer(this)) }
    fun GetKnowledgeCookie(ppKnowledgeCookie: CPointer<*>?): Int = checkHresult(abiISyncKnowledge2_39(ptr, ppKnowledgeCookie))
    fun GetKnowledgeCookie(ppKnowledgeCookie: CValuesRef<*>?): Int = memScoped { GetKnowledgeCookie(ppKnowledgeCookie?.getPointer(this)) }
    fun CompareToKnowledgeCookie(pKnowledgeCookie: CPointer<*>?, pResult: CPointer<*>?): Int = checkHresult(abiISyncKnowledge2_40(ptr, pKnowledgeCookie, pResult))
    fun CompareToKnowledgeCookie(pKnowledgeCookie: CValuesRef<*>?, pResult: CValuesRef<*>?): Int = memScoped { CompareToKnowledgeCookie(pKnowledgeCookie?.getPointer(this), pResult?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xed0addc0u, 0x3b4bu, 0x46a1u, 0x9a4545661d2114c8uL)
    }
}

interface ISyncKnowledge2Impl : ISyncKnowledgeImpl {
    fun GetIdParameters(pIdParameters: COpaquePointer?): Int
    fun ProjectOntoColumnSet(ppColumns: COpaquePointer?, count: UInt, ppiKnowledgeOut: COpaquePointer?): Int
    fun SerializeWithOptions(targetFormatVersion: Int, dwFlags: UInt, pbBuffer: COpaquePointer?, pdwSerializedSize: COpaquePointer?): Int
    fun GetLowestUncontainedId(piSyncKnowledge: COpaquePointer?, pbItemId: COpaquePointer?, pcbItemIdSize: COpaquePointer?): Int
    fun GetInspector(riid: COpaquePointer?, ppiInspector: COpaquePointer?): Int
    fun GetMinimumSupportedVersion(pVersion: COpaquePointer?): Int
    fun GetStatistics(which: Int, pValue: COpaquePointer?): Int
    fun ContainsKnowledgeForItem(pKnowledge: COpaquePointer?, pbItemId: COpaquePointer?): Int
    fun ContainsKnowledgeForChangeUnit(pKnowledge: COpaquePointer?, pbItemId: COpaquePointer?, pbChangeUnitId: COpaquePointer?): Int
    fun ProjectOntoKnowledgeWithPrerequisite(pPrerequisiteKnowledge: COpaquePointer?, pTemplateKnowledge: COpaquePointer?, ppProjectedKnowledge: COpaquePointer?): Int
    fun Complement(pSyncKnowledge: COpaquePointer?, ppComplementedKnowledge: COpaquePointer?): Int
    fun IntersectsWithKnowledge(pSyncKnowledge: COpaquePointer?): Int
    fun GetKnowledgeCookie(ppKnowledgeCookie: COpaquePointer?): Int
    fun CompareToKnowledgeCookie(pKnowledgeCookie: COpaquePointer?, pResult: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xed0addc0u, 0x3b4bu, 0x46a1u, 0x9a4545661d2114c8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xed0addc0u, 0x3b4bu, 0x46a1u, 0x9a4545661d2114c8uL), guidOf(0x615bbb53u, 0xc945u, 0x4203u, 0xbf4b2cb65919a0aauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).GetOwnerReplicaId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).Serialize(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ISyncKnowledge2Impl).SetLocalTickCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).ContainsChange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).ContainsChangeUnit(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).GetScopeVector(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).GetReplicaKeyMap(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).ConvertVersion(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).MapRemoteToLocal(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).Union(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).ProjectOntoItem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).ProjectOntoChangeUnit(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).ProjectOntoRange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).ExcludeItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).ExcludeChangeUnit(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).ContainsKnowledge(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).FindMinTickCountForReplica(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).GetRangeExceptions(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).GetSingleItemExceptions(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).GetChangeUnitExceptions(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).FindClockVectorForItem(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).FindClockVectorForChangeUnit(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).GetVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).GetIdParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).ProjectOntoColumnSet(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).SerializeWithOptions(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).GetLowestUncontainedId(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).GetInspector(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).GetMinimumSupportedVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).GetStatistics(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).ContainsKnowledgeForItem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).ContainsKnowledgeForChangeUnit(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).ProjectOntoKnowledgeWithPrerequisite(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).Complement(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).IntersectsWithKnowledge(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).GetKnowledgeCookie(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncKnowledge2Impl).CompareToKnowledgeCookie(a0, a1) } },
            ))
        }
    }
}

private fun abiISyncMergeTombstoneChange_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISyncMergeTombstoneChange(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetWinnerItemId(pbWinnerItemId: CPointer<*>?, pcbIdSize: CPointer<*>?): Int = checkHresult(abiISyncMergeTombstoneChange_3(ptr, pbWinnerItemId, pcbIdSize))
    fun GetWinnerItemId(pbWinnerItemId: CValuesRef<*>?, pcbIdSize: CValuesRef<*>?): Int = memScoped { GetWinnerItemId(pbWinnerItemId?.getPointer(this), pcbIdSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6ec62597u, 0x903u, 0x484cu, 0xad6136d6e938f47buL)
    }
}

interface ISyncMergeTombstoneChangeImpl {
    fun GetWinnerItemId(pbWinnerItemId: COpaquePointer?, pcbIdSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6ec62597u, 0x903u, 0x484cu, 0xad6136d6e938f47buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6ec62597u, 0x903u, 0x484cu, 0xad6136d6e938f47buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncMergeTombstoneChangeImpl).GetWinnerItemId(a0, a1) } },
            ))
        }
    }
}

private fun abiISyncProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISyncProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetIdParameters(pIdParameters: CPointer<*>?): Int = checkHresult(abiISyncProvider_3(ptr, pIdParameters))
    fun GetIdParameters(pIdParameters: CValuesRef<*>?): Int = memScoped { GetIdParameters(pIdParameters?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f657056u, 0x2bceu, 0x4a17u, 0x8c68c7bb7898b56fuL)
    }
}

interface ISyncProviderImpl {
    fun GetIdParameters(pIdParameters: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f657056u, 0x2bceu, 0x4a17u, 0x8c68c7bb7898b56fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8f657056u, 0x2bceu, 0x4a17u, 0x8c68c7bb7898b56fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncProviderImpl).GetIdParameters(a0) } },
            ))
        }
    }
}

private fun abiISyncProviderConfigUI_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISyncProviderConfigUI_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncProviderConfigUI_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISyncProviderConfigUI_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class ISyncProviderConfigUI(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Init(pguidInstanceId: CPointer<*>?, pguidContentType: CPointer<*>?, pConfigurationProperties: CPointer<*>?): Int = checkHresult(abiISyncProviderConfigUI_3(ptr, pguidInstanceId, pguidContentType, pConfigurationProperties))
    fun Init(pguidInstanceId: CValuesRef<*>?, pguidContentType: CValuesRef<*>?, pConfigurationProperties: CValuesRef<*>?): Int = memScoped { Init(pguidInstanceId?.getPointer(this), pguidContentType?.getPointer(this), pConfigurationProperties?.getPointer(this)) }
    fun GetRegisteredProperties(ppConfigUIProperties: CPointer<*>?): Int = checkHresult(abiISyncProviderConfigUI_4(ptr, ppConfigUIProperties))
    fun GetRegisteredProperties(ppConfigUIProperties: CValuesRef<*>?): Int = memScoped { GetRegisteredProperties(ppConfigUIProperties?.getPointer(this)) }
    fun CreateAndRegisterNewSyncProvider(hwndParent: CPointer<*>?, pUnkContext: CPointer<*>?, ppProviderInfo: CPointer<*>?): Int = checkHresult(abiISyncProviderConfigUI_5(ptr, hwndParent, pUnkContext, ppProviderInfo))
    fun CreateAndRegisterNewSyncProvider(hwndParent: CValuesRef<*>?, pUnkContext: CValuesRef<*>?, ppProviderInfo: CValuesRef<*>?): Int = memScoped { CreateAndRegisterNewSyncProvider(hwndParent?.getPointer(this), pUnkContext?.getPointer(this), ppProviderInfo?.getPointer(this)) }
    fun ModifySyncProvider(hwndParent: CPointer<*>?, pUnkContext: CPointer<*>?, pProviderInfo: CPointer<*>?): Int = checkHresult(abiISyncProviderConfigUI_6(ptr, hwndParent, pUnkContext, pProviderInfo))
    fun ModifySyncProvider(hwndParent: CValuesRef<*>?, pUnkContext: CValuesRef<*>?, pProviderInfo: CValuesRef<*>?): Int = memScoped { ModifySyncProvider(hwndParent?.getPointer(this), pUnkContext?.getPointer(this), pProviderInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7b0705f6u, 0xcbcdu, 0x4071u, 0xab053bdc364d4a0cuL)
    }
}

interface ISyncProviderConfigUIImpl {
    fun Init(pguidInstanceId: COpaquePointer?, pguidContentType: COpaquePointer?, pConfigurationProperties: COpaquePointer?): Int
    fun GetRegisteredProperties(ppConfigUIProperties: COpaquePointer?): Int
    fun CreateAndRegisterNewSyncProvider(hwndParent: COpaquePointer?, pUnkContext: COpaquePointer?, ppProviderInfo: COpaquePointer?): Int
    fun ModifySyncProvider(hwndParent: COpaquePointer?, pUnkContext: COpaquePointer?, pProviderInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7b0705f6u, 0xcbcdu, 0x4071u, 0xab053bdc364d4a0cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7b0705f6u, 0xcbcdu, 0x4071u, 0xab053bdc364d4a0cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISyncProviderConfigUIImpl).Init(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncProviderConfigUIImpl).GetRegisteredProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISyncProviderConfigUIImpl).CreateAndRegisterNewSyncProvider(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISyncProviderConfigUIImpl).ModifySyncProvider(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiISyncProviderConfigUIInfo_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class ISyncProviderConfigUIInfo(ptr: COpaquePointer) : windows.win32.ui.shell.propertiessystem.IPropertyStore(ptr) {
    fun GetSyncProviderConfigUI(dwClsContext: UInt, ppSyncProviderConfigUI: CPointer<*>?): Int = checkHresult(abiISyncProviderConfigUIInfo_8(ptr, dwClsContext, ppSyncProviderConfigUI))
    fun GetSyncProviderConfigUI(dwClsContext: UInt, ppSyncProviderConfigUI: CValuesRef<*>?): Int = memScoped { GetSyncProviderConfigUI(dwClsContext, ppSyncProviderConfigUI?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x214141aeu, 0x33d7u, 0x4d8du, 0x8e37f227e880ce50uL)
    }
}

interface ISyncProviderConfigUIInfoImpl : windows.win32.ui.shell.propertiessystem.IPropertyStoreImpl {
    fun GetSyncProviderConfigUI(dwClsContext: UInt, ppSyncProviderConfigUI: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x214141aeu, 0x33d7u, 0x4d8du, 0x8e37f227e880ce50uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x214141aeu, 0x33d7u, 0x4d8du, 0x8e37f227e880ce50uL), guidOf(0x886d8eebu, 0x8cf2u, 0x4446u, 0x8d02cdba1dbdcf99uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncProviderConfigUIInfoImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ISyncProviderConfigUIInfoImpl).GetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncProviderConfigUIInfoImpl).GetValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncProviderConfigUIInfoImpl).SetValue(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISyncProviderConfigUIInfoImpl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ISyncProviderConfigUIInfoImpl).GetSyncProviderConfigUI(a0, a1) } },
            ))
        }
    }
}

private fun abiISyncProviderInfo_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class ISyncProviderInfo(ptr: COpaquePointer) : windows.win32.ui.shell.propertiessystem.IPropertyStore(ptr) {
    fun GetSyncProvider(dwClsContext: UInt, ppSyncProvider: CPointer<*>?): Int = checkHresult(abiISyncProviderInfo_8(ptr, dwClsContext, ppSyncProvider))
    fun GetSyncProvider(dwClsContext: UInt, ppSyncProvider: CValuesRef<*>?): Int = memScoped { GetSyncProvider(dwClsContext, ppSyncProvider?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ee135deu, 0x88a4u, 0x4504u, 0xb0d0f7920d7e5ba6uL)
    }
}

interface ISyncProviderInfoImpl : windows.win32.ui.shell.propertiessystem.IPropertyStoreImpl {
    fun GetSyncProvider(dwClsContext: UInt, ppSyncProvider: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ee135deu, 0x88a4u, 0x4504u, 0xb0d0f7920d7e5ba6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1ee135deu, 0x88a4u, 0x4504u, 0xb0d0f7920d7e5ba6uL), guidOf(0x886d8eebu, 0x8cf2u, 0x4446u, 0x8d02cdba1dbdcf99uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncProviderInfoImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ISyncProviderInfoImpl).GetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncProviderInfoImpl).GetValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncProviderInfoImpl).SetValue(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISyncProviderInfoImpl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ISyncProviderInfoImpl).GetSyncProvider(a0, a1) } },
            ))
        }
    }
}

private fun abiISyncProviderRegistration_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyncProviderRegistration_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncProviderRegistration_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiISyncProviderRegistration_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyncProviderRegistration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncProviderRegistration_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyncProviderRegistration_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), a4.toInt(), address(a5))

private fun abiISyncProviderRegistration_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyncProviderRegistration_11(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiISyncProviderRegistration_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyncProviderRegistration_13(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiISyncProviderRegistration_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyncProviderRegistration_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiISyncProviderRegistration_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncProviderRegistration_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncProviderRegistration_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISyncProviderRegistration(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateSyncProviderConfigUIRegistrationInstance(pConfigUIConfig: CPointer<*>?, ppConfigUIInfo: CPointer<*>?): Int = checkHresult(abiISyncProviderRegistration_3(ptr, pConfigUIConfig, ppConfigUIInfo))
    fun CreateSyncProviderConfigUIRegistrationInstance(pConfigUIConfig: CValuesRef<*>?, ppConfigUIInfo: CValuesRef<*>?): Int = memScoped { CreateSyncProviderConfigUIRegistrationInstance(pConfigUIConfig?.getPointer(this), ppConfigUIInfo?.getPointer(this)) }
    fun UnregisterSyncProviderConfigUI(pguidInstanceId: CPointer<*>?): Int = checkHresult(abiISyncProviderRegistration_4(ptr, pguidInstanceId))
    fun UnregisterSyncProviderConfigUI(pguidInstanceId: CValuesRef<*>?): Int = memScoped { UnregisterSyncProviderConfigUI(pguidInstanceId?.getPointer(this)) }
    fun EnumerateSyncProviderConfigUIs(pguidContentType: CPointer<*>?, dwSupportedArchitecture: UInt, ppEnumSyncProviderConfigUIInfos: CPointer<*>?): Int = checkHresult(abiISyncProviderRegistration_5(ptr, pguidContentType, dwSupportedArchitecture, ppEnumSyncProviderConfigUIInfos))
    fun EnumerateSyncProviderConfigUIs(pguidContentType: CValuesRef<*>?, dwSupportedArchitecture: UInt, ppEnumSyncProviderConfigUIInfos: CValuesRef<*>?): Int = memScoped { EnumerateSyncProviderConfigUIs(pguidContentType?.getPointer(this), dwSupportedArchitecture, ppEnumSyncProviderConfigUIInfos?.getPointer(this)) }
    fun CreateSyncProviderRegistrationInstance(pProviderConfiguration: CPointer<*>?, ppProviderInfo: CPointer<*>?): Int = checkHresult(abiISyncProviderRegistration_6(ptr, pProviderConfiguration, ppProviderInfo))
    fun CreateSyncProviderRegistrationInstance(pProviderConfiguration: CValuesRef<*>?, ppProviderInfo: CValuesRef<*>?): Int = memScoped { CreateSyncProviderRegistrationInstance(pProviderConfiguration?.getPointer(this), ppProviderInfo?.getPointer(this)) }
    fun UnregisterSyncProvider(pguidInstanceId: CPointer<*>?): Int = checkHresult(abiISyncProviderRegistration_7(ptr, pguidInstanceId))
    fun UnregisterSyncProvider(pguidInstanceId: CValuesRef<*>?): Int = memScoped { UnregisterSyncProvider(pguidInstanceId?.getPointer(this)) }
    fun GetSyncProviderConfigUIInfoforProvider(pguidProviderInstanceId: CPointer<*>?, ppProviderConfigUIInfo: CPointer<*>?): Int = checkHresult(abiISyncProviderRegistration_8(ptr, pguidProviderInstanceId, ppProviderConfigUIInfo))
    fun GetSyncProviderConfigUIInfoforProvider(pguidProviderInstanceId: CValuesRef<*>?, ppProviderConfigUIInfo: CValuesRef<*>?): Int = memScoped { GetSyncProviderConfigUIInfoforProvider(pguidProviderInstanceId?.getPointer(this), ppProviderConfigUIInfo?.getPointer(this)) }
    fun EnumerateSyncProviders(pguidContentType: CPointer<*>?, dwStateFlagsToFilterMask: UInt, dwStateFlagsToFilter: UInt, refProviderClsId: CPointer<*>?, dwSupportedArchitecture: UInt, ppEnumSyncProviderInfos: CPointer<*>?): Int = checkHresult(abiISyncProviderRegistration_9(ptr, pguidContentType, dwStateFlagsToFilterMask, dwStateFlagsToFilter, refProviderClsId, dwSupportedArchitecture, ppEnumSyncProviderInfos))
    fun EnumerateSyncProviders(pguidContentType: CValuesRef<*>?, dwStateFlagsToFilterMask: UInt, dwStateFlagsToFilter: UInt, refProviderClsId: CValuesRef<*>?, dwSupportedArchitecture: UInt, ppEnumSyncProviderInfos: CValuesRef<*>?): Int = memScoped { EnumerateSyncProviders(pguidContentType?.getPointer(this), dwStateFlagsToFilterMask, dwStateFlagsToFilter, refProviderClsId?.getPointer(this), dwSupportedArchitecture, ppEnumSyncProviderInfos?.getPointer(this)) }
    fun GetSyncProviderInfo(pguidInstanceId: CPointer<*>?, ppProviderInfo: CPointer<*>?): Int = checkHresult(abiISyncProviderRegistration_10(ptr, pguidInstanceId, ppProviderInfo))
    fun GetSyncProviderInfo(pguidInstanceId: CValuesRef<*>?, ppProviderInfo: CValuesRef<*>?): Int = memScoped { GetSyncProviderInfo(pguidInstanceId?.getPointer(this), ppProviderInfo?.getPointer(this)) }
    fun GetSyncProviderFromInstanceId(pguidInstanceId: CPointer<*>?, dwClsContext: UInt, ppSyncProvider: CPointer<*>?): Int = checkHresult(abiISyncProviderRegistration_11(ptr, pguidInstanceId, dwClsContext, ppSyncProvider))
    fun GetSyncProviderFromInstanceId(pguidInstanceId: CValuesRef<*>?, dwClsContext: UInt, ppSyncProvider: CValuesRef<*>?): Int = memScoped { GetSyncProviderFromInstanceId(pguidInstanceId?.getPointer(this), dwClsContext, ppSyncProvider?.getPointer(this)) }
    fun GetSyncProviderConfigUIInfo(pguidInstanceId: CPointer<*>?, ppConfigUIInfo: CPointer<*>?): Int = checkHresult(abiISyncProviderRegistration_12(ptr, pguidInstanceId, ppConfigUIInfo))
    fun GetSyncProviderConfigUIInfo(pguidInstanceId: CValuesRef<*>?, ppConfigUIInfo: CValuesRef<*>?): Int = memScoped { GetSyncProviderConfigUIInfo(pguidInstanceId?.getPointer(this), ppConfigUIInfo?.getPointer(this)) }
    fun GetSyncProviderConfigUIFromInstanceId(pguidInstanceId: CPointer<*>?, dwClsContext: UInt, ppConfigUI: CPointer<*>?): Int = checkHresult(abiISyncProviderRegistration_13(ptr, pguidInstanceId, dwClsContext, ppConfigUI))
    fun GetSyncProviderConfigUIFromInstanceId(pguidInstanceId: CValuesRef<*>?, dwClsContext: UInt, ppConfigUI: CValuesRef<*>?): Int = memScoped { GetSyncProviderConfigUIFromInstanceId(pguidInstanceId?.getPointer(this), dwClsContext, ppConfigUI?.getPointer(this)) }
    fun GetSyncProviderState(pguidInstanceId: CPointer<*>?, pdwStateFlags: CPointer<*>?): Int = checkHresult(abiISyncProviderRegistration_14(ptr, pguidInstanceId, pdwStateFlags))
    fun GetSyncProviderState(pguidInstanceId: CValuesRef<*>?, pdwStateFlags: CValuesRef<*>?): Int = memScoped { GetSyncProviderState(pguidInstanceId?.getPointer(this), pdwStateFlags?.getPointer(this)) }
    fun SetSyncProviderState(pguidInstanceId: CPointer<*>?, dwStateFlagsMask: UInt, dwStateFlags: UInt): Int = checkHresult(abiISyncProviderRegistration_15(ptr, pguidInstanceId, dwStateFlagsMask, dwStateFlags))
    fun SetSyncProviderState(pguidInstanceId: CValuesRef<*>?, dwStateFlagsMask: UInt, dwStateFlags: UInt): Int = memScoped { SetSyncProviderState(pguidInstanceId?.getPointer(this), dwStateFlagsMask, dwStateFlags) }
    fun RegisterForEvent(phEvent: CPointer<*>?): Int = checkHresult(abiISyncProviderRegistration_16(ptr, phEvent))
    fun RegisterForEvent(phEvent: CValuesRef<*>?): Int = memScoped { RegisterForEvent(phEvent?.getPointer(this)) }
    fun RevokeEvent(hEvent: CPointer<*>?): Int = checkHresult(abiISyncProviderRegistration_17(ptr, hEvent))
    fun RevokeEvent(hEvent: CValuesRef<*>?): Int = memScoped { RevokeEvent(hEvent?.getPointer(this)) }
    fun GetChange(hEvent: CPointer<*>?, ppChange: CPointer<*>?): Int = checkHresult(abiISyncProviderRegistration_18(ptr, hEvent, ppChange))
    fun GetChange(hEvent: CValuesRef<*>?, ppChange: CValuesRef<*>?): Int = memScoped { GetChange(hEvent?.getPointer(this), ppChange?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb45953bu, 0x7624u, 0x47bcu, 0xa472eb8cac6b222euL)
    }
}

interface ISyncProviderRegistrationImpl {
    fun CreateSyncProviderConfigUIRegistrationInstance(pConfigUIConfig: COpaquePointer?, ppConfigUIInfo: COpaquePointer?): Int
    fun UnregisterSyncProviderConfigUI(pguidInstanceId: COpaquePointer?): Int
    fun EnumerateSyncProviderConfigUIs(pguidContentType: COpaquePointer?, dwSupportedArchitecture: UInt, ppEnumSyncProviderConfigUIInfos: COpaquePointer?): Int
    fun CreateSyncProviderRegistrationInstance(pProviderConfiguration: COpaquePointer?, ppProviderInfo: COpaquePointer?): Int
    fun UnregisterSyncProvider(pguidInstanceId: COpaquePointer?): Int
    fun GetSyncProviderConfigUIInfoforProvider(pguidProviderInstanceId: COpaquePointer?, ppProviderConfigUIInfo: COpaquePointer?): Int
    fun EnumerateSyncProviders(pguidContentType: COpaquePointer?, dwStateFlagsToFilterMask: UInt, dwStateFlagsToFilter: UInt, refProviderClsId: COpaquePointer?, dwSupportedArchitecture: UInt, ppEnumSyncProviderInfos: COpaquePointer?): Int
    fun GetSyncProviderInfo(pguidInstanceId: COpaquePointer?, ppProviderInfo: COpaquePointer?): Int
    fun GetSyncProviderFromInstanceId(pguidInstanceId: COpaquePointer?, dwClsContext: UInt, ppSyncProvider: COpaquePointer?): Int
    fun GetSyncProviderConfigUIInfo(pguidInstanceId: COpaquePointer?, ppConfigUIInfo: COpaquePointer?): Int
    fun GetSyncProviderConfigUIFromInstanceId(pguidInstanceId: COpaquePointer?, dwClsContext: UInt, ppConfigUI: COpaquePointer?): Int
    fun GetSyncProviderState(pguidInstanceId: COpaquePointer?, pdwStateFlags: COpaquePointer?): Int
    fun SetSyncProviderState(pguidInstanceId: COpaquePointer?, dwStateFlagsMask: UInt, dwStateFlags: UInt): Int
    fun RegisterForEvent(phEvent: COpaquePointer?): Int
    fun RevokeEvent(hEvent: COpaquePointer?): Int
    fun GetChange(hEvent: COpaquePointer?, ppChange: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb45953bu, 0x7624u, 0x47bcu, 0xa472eb8cac6b222euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcb45953bu, 0x7624u, 0x47bcu, 0xa472eb8cac6b222euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncProviderRegistrationImpl).CreateSyncProviderConfigUIRegistrationInstance(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncProviderRegistrationImpl).UnregisterSyncProviderConfigUI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISyncProviderRegistrationImpl).EnumerateSyncProviderConfigUIs(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncProviderRegistrationImpl).CreateSyncProviderRegistrationInstance(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncProviderRegistrationImpl).UnregisterSyncProvider(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncProviderRegistrationImpl).GetSyncProviderConfigUIInfoforProvider(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as ISyncProviderRegistrationImpl).EnumerateSyncProviders(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncProviderRegistrationImpl).GetSyncProviderInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISyncProviderRegistrationImpl).GetSyncProviderFromInstanceId(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncProviderRegistrationImpl).GetSyncProviderConfigUIInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISyncProviderRegistrationImpl).GetSyncProviderConfigUIFromInstanceId(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncProviderRegistrationImpl).GetSyncProviderState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ISyncProviderRegistrationImpl).SetSyncProviderState(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncProviderRegistrationImpl).RegisterForEvent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncProviderRegistrationImpl).RevokeEvent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncProviderRegistrationImpl).GetChange(a0, a1) } },
            ))
        }
    }
}

private fun abiISyncRegistrationChange_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncRegistrationChange_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISyncRegistrationChange(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetEvent(psreEvent: CPointer<*>?): Int = checkHresult(abiISyncRegistrationChange_3(ptr, psreEvent))
    fun GetEvent(psreEvent: CValuesRef<*>?): Int = memScoped { GetEvent(psreEvent?.getPointer(this)) }
    fun GetInstanceId(pguidInstanceId: CPointer<*>?): Int = checkHresult(abiISyncRegistrationChange_4(ptr, pguidInstanceId))
    fun GetInstanceId(pguidInstanceId: CValuesRef<*>?): Int = memScoped { GetInstanceId(pguidInstanceId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeea0d9aeu, 0x6b29u, 0x43b4u, 0x9e70e3ae33bb2c3buL)
    }
}

interface ISyncRegistrationChangeImpl {
    fun GetEvent(psreEvent: COpaquePointer?): Int
    fun GetInstanceId(pguidInstanceId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeea0d9aeu, 0x6b29u, 0x43b4u, 0x9e70e3ae33bb2c3buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeea0d9aeu, 0x6b29u, 0x43b4u, 0x9e70e3ae33bb2c3buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncRegistrationChangeImpl).GetEvent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncRegistrationChangeImpl).GetInstanceId(a0) } },
            ))
        }
    }
}

private fun abiISyncSessionExtendedErrorInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISyncSessionExtendedErrorInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSyncProviderWithError(ppProviderWithError: CPointer<*>?): Int = checkHresult(abiISyncSessionExtendedErrorInfo_3(ptr, ppProviderWithError))
    fun GetSyncProviderWithError(ppProviderWithError: CValuesRef<*>?): Int = memScoped { GetSyncProviderWithError(ppProviderWithError?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x326c6810u, 0x790au, 0x409bu, 0xb7416999388761ebuL)
    }
}

interface ISyncSessionExtendedErrorInfoImpl {
    fun GetSyncProviderWithError(ppProviderWithError: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x326c6810u, 0x790au, 0x409bu, 0xb7416999388761ebuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x326c6810u, 0x790au, 0x409bu, 0xb7416999388761ebuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncSessionExtendedErrorInfoImpl).GetSyncProviderWithError(a0) } },
            ))
        }
    }
}

private fun abiISyncSessionState_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncSessionState_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyncSessionState_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiISyncSessionState_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyncSessionState_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISyncSessionState_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISyncSessionState_9(self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(self), a0, a1, a2.toInt(), a3.toInt())

open class ISyncSessionState(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsCanceled(pfIsCanceled: CPointer<*>?): Int = checkHresult(abiISyncSessionState_3(ptr, pfIsCanceled))
    fun IsCanceled(pfIsCanceled: CValuesRef<*>?): Int = memScoped { IsCanceled(pfIsCanceled?.getPointer(this)) }
    fun GetInfoForChangeApplication(pbChangeApplierInfo: CPointer<*>?, pcbChangeApplierInfo: CPointer<*>?): Int = checkHresult(abiISyncSessionState_4(ptr, pbChangeApplierInfo, pcbChangeApplierInfo))
    fun GetInfoForChangeApplication(pbChangeApplierInfo: CValuesRef<*>?, pcbChangeApplierInfo: CValuesRef<*>?): Int = memScoped { GetInfoForChangeApplication(pbChangeApplierInfo?.getPointer(this), pcbChangeApplierInfo?.getPointer(this)) }
    fun LoadInfoFromChangeApplication(pbChangeApplierInfo: CPointer<*>?, cbChangeApplierInfo: UInt): Int = checkHresult(abiISyncSessionState_5(ptr, pbChangeApplierInfo, cbChangeApplierInfo))
    fun LoadInfoFromChangeApplication(pbChangeApplierInfo: CValuesRef<*>?, cbChangeApplierInfo: UInt): Int = memScoped { LoadInfoFromChangeApplication(pbChangeApplierInfo?.getPointer(this), cbChangeApplierInfo) }
    fun GetForgottenKnowledgeRecoveryRangeStart(pbRangeStart: CPointer<*>?, pcbRangeStart: CPointer<*>?): Int = checkHresult(abiISyncSessionState_6(ptr, pbRangeStart, pcbRangeStart))
    fun GetForgottenKnowledgeRecoveryRangeStart(pbRangeStart: CValuesRef<*>?, pcbRangeStart: CValuesRef<*>?): Int = memScoped { GetForgottenKnowledgeRecoveryRangeStart(pbRangeStart?.getPointer(this), pcbRangeStart?.getPointer(this)) }
    fun GetForgottenKnowledgeRecoveryRangeEnd(pbRangeEnd: CPointer<*>?, pcbRangeEnd: CPointer<*>?): Int = checkHresult(abiISyncSessionState_7(ptr, pbRangeEnd, pcbRangeEnd))
    fun GetForgottenKnowledgeRecoveryRangeEnd(pbRangeEnd: CValuesRef<*>?, pcbRangeEnd: CValuesRef<*>?): Int = memScoped { GetForgottenKnowledgeRecoveryRangeEnd(pbRangeEnd?.getPointer(this), pcbRangeEnd?.getPointer(this)) }
    fun SetForgottenKnowledgeRecoveryRange(pRange: CPointer<*>?): Int = checkHresult(abiISyncSessionState_8(ptr, pRange))
    fun SetForgottenKnowledgeRecoveryRange(pRange: CValuesRef<*>?): Int = memScoped { SetForgottenKnowledgeRecoveryRange(pRange?.getPointer(this)) }
    fun OnProgress(provider: Int, syncStage: Int, dwCompletedWork: UInt, dwTotalWork: UInt): Int = checkHresult(abiISyncSessionState_9(ptr, provider, syncStage, dwCompletedWork, dwTotalWork))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb8a940feu, 0x9f01u, 0x483bu, 0x9434c37d361225d9uL)
    }
}

interface ISyncSessionStateImpl {
    fun IsCanceled(pfIsCanceled: COpaquePointer?): Int
    fun GetInfoForChangeApplication(pbChangeApplierInfo: COpaquePointer?, pcbChangeApplierInfo: COpaquePointer?): Int
    fun LoadInfoFromChangeApplication(pbChangeApplierInfo: COpaquePointer?, cbChangeApplierInfo: UInt): Int
    fun GetForgottenKnowledgeRecoveryRangeStart(pbRangeStart: COpaquePointer?, pcbRangeStart: COpaquePointer?): Int
    fun GetForgottenKnowledgeRecoveryRangeEnd(pbRangeEnd: COpaquePointer?, pcbRangeEnd: COpaquePointer?): Int
    fun SetForgottenKnowledgeRecoveryRange(pRange: COpaquePointer?): Int
    fun OnProgress(provider: Int, syncStage: Int, dwCompletedWork: UInt, dwTotalWork: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb8a940feu, 0x9f01u, 0x483bu, 0x9434c37d361225d9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb8a940feu, 0x9f01u, 0x483bu, 0x9434c37d361225d9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncSessionStateImpl).IsCanceled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncSessionStateImpl).GetInfoForChangeApplication(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ISyncSessionStateImpl).LoadInfoFromChangeApplication(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncSessionStateImpl).GetForgottenKnowledgeRecoveryRangeStart(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncSessionStateImpl).GetForgottenKnowledgeRecoveryRangeEnd(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncSessionStateImpl).SetForgottenKnowledgeRecoveryRange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: UInt -> implemented(self) { (it as ISyncSessionStateImpl).OnProgress(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiISyncSessionState2_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISyncSessionState2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISyncSessionState2(ptr: COpaquePointer) : ISyncSessionState(ptr) {
    fun SetProviderWithError(fSelf: Int): Int = checkHresult(abiISyncSessionState2_10(ptr, fSelf))
    fun GetSessionErrorStatus(phrSessionError: CPointer<*>?): Int = checkHresult(abiISyncSessionState2_11(ptr, phrSessionError))
    fun GetSessionErrorStatus(phrSessionError: CValuesRef<*>?): Int = memScoped { GetSessionErrorStatus(phrSessionError?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e37cfa3u, 0x9e38u, 0x4c61u, 0x9ca3ffe810b45ca2uL)
    }
}

interface ISyncSessionState2Impl : ISyncSessionStateImpl {
    fun SetProviderWithError(fSelf: Int): Int
    fun GetSessionErrorStatus(phrSessionError: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e37cfa3u, 0x9e38u, 0x4c61u, 0x9ca3ffe810b45ca2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9e37cfa3u, 0x9e38u, 0x4c61u, 0x9ca3ffe810b45ca2uL), guidOf(0xb8a940feu, 0x9f01u, 0x483bu, 0x9434c37d361225d9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncSessionState2Impl).IsCanceled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncSessionState2Impl).GetInfoForChangeApplication(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ISyncSessionState2Impl).LoadInfoFromChangeApplication(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncSessionState2Impl).GetForgottenKnowledgeRecoveryRangeStart(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISyncSessionState2Impl).GetForgottenKnowledgeRecoveryRangeEnd(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncSessionState2Impl).SetForgottenKnowledgeRecoveryRange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: UInt -> implemented(self) { (it as ISyncSessionState2Impl).OnProgress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISyncSessionState2Impl).SetProviderWithError(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISyncSessionState2Impl).GetSessionErrorStatus(a0) } },
            ))
        }
    }
}

private fun abiISynchronousDataRetriever_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISynchronousDataRetriever_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISynchronousDataRetriever(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetIdParameters(pIdParameters: CPointer<*>?): Int = checkHresult(abiISynchronousDataRetriever_3(ptr, pIdParameters))
    fun GetIdParameters(pIdParameters: CValuesRef<*>?): Int = memScoped { GetIdParameters(pIdParameters?.getPointer(this)) }
    fun LoadChangeData(pLoadChangeContext: CPointer<*>?, ppUnkData: CPointer<*>?): Int = checkHresult(abiISynchronousDataRetriever_4(ptr, pLoadChangeContext, ppUnkData))
    fun LoadChangeData(pLoadChangeContext: CValuesRef<*>?, ppUnkData: CValuesRef<*>?): Int = memScoped { LoadChangeData(pLoadChangeContext?.getPointer(this), ppUnkData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b22f2a9u, 0xa4cdu, 0x4648u, 0x9d8e3a510d4da04buL)
    }
}

interface ISynchronousDataRetrieverImpl {
    fun GetIdParameters(pIdParameters: COpaquePointer?): Int
    fun LoadChangeData(pLoadChangeContext: COpaquePointer?, ppUnkData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b22f2a9u, 0xa4cdu, 0x4648u, 0x9d8e3a510d4da04buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b22f2a9u, 0xa4cdu, 0x4648u, 0x9d8e3a510d4da04buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISynchronousDataRetrieverImpl).GetIdParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISynchronousDataRetrieverImpl).LoadChangeData(a0, a1) } },
            ))
        }
    }
}

typealias KNOWLEDGE_COOKIE_COMPARISON_RESULT = Int

const val KCCR_COOKIE_KNOWLEDGE_EQUAL: Int = 0

const val KCCR_COOKIE_KNOWLEDGE_CONTAINED: Int = 1

const val KCCR_COOKIE_KNOWLEDGE_CONTAINS: Int = 2

const val KCCR_COOKIE_KNOWLEDGE_NOT_COMPARABLE: Int = 3

typealias SYNC_CONSTRAINT_RESOLVE_ACTION = Int

const val SCRA_DEFER: Int = 0

const val SCRA_ACCEPT_DESTINATION_PROVIDER: Int = 1

const val SCRA_ACCEPT_SOURCE_PROVIDER: Int = 2

const val SCRA_TRANSFER_AND_DEFER: Int = 3

const val SCRA_MERGE: Int = 4

const val SCRA_RENAME_SOURCE: Int = 5

const val SCRA_RENAME_DESTINATION: Int = 6

class SYNC_FILTER_CHANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var fMoveIn: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val moveVersion: SYNC_VERSION get() = memberAt(8L)
}

typealias SYNC_FULL_ENUMERATION_ACTION = Int

const val SFEA_FULL_ENUMERATION: Int = 0

const val SFEA_PARTIAL_SYNC: Int = 1

const val SFEA_ABORT: Int = 2

typealias SYNC_PROGRESS_STAGE = Int

const val SPS_CHANGE_DETECTION: Int = 0

const val SPS_CHANGE_ENUMERATION: Int = 1

const val SPS_CHANGE_APPLICATION: Int = 2

typealias SYNC_PROVIDER_ROLE = Int

const val SPR_SOURCE: Int = 0

const val SPR_DESTINATION: Int = 1

class SYNC_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pbClosedLowerBound: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pbClosedUpperBound: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias SYNC_REGISTRATION_EVENT = Int

const val SRE_PROVIDER_ADDED: Int = 0

const val SRE_PROVIDER_REMOVED: Int = 1

const val SRE_PROVIDER_UPDATED: Int = 2

const val SRE_PROVIDER_STATE_CHANGED: Int = 3

const val SRE_CONFIGUI_ADDED: Int = 4

const val SRE_CONFIGUI_REMOVED: Int = 5

const val SRE_CONFIGUI_UPDATED: Int = 6

typealias SYNC_RESOLVE_ACTION = Int

const val SRA_DEFER: Int = 0

const val SRA_ACCEPT_DESTINATION_PROVIDER: Int = 1

const val SRA_ACCEPT_SOURCE_PROVIDER: Int = 2

const val SRA_MERGE: Int = 3

const val SRA_TRANSFER_AND_DEFER: Int = 4

const val SRA_LAST: Int = 5

typealias SYNC_SERIALIZATION_VERSION = Int

const val SYNC_SERIALIZATION_VERSION_V1: Int = 1

const val SYNC_SERIALIZATION_VERSION_V2: Int = 4

const val SYNC_SERIALIZATION_VERSION_V3: Int = 5

class SYNC_SESSION_STATISTICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwChangesApplied: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwChangesFailed: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias SYNC_STATISTICS = Int

const val SYNC_STATISTICS_RANGE_COUNT: Int = 0

class SYNC_TIME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwDate: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwTime: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class SYNC_VERSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwLastUpdatingReplicaKey: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ullTickCount: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class SyncProviderConfigUIConfiguration(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val guidInstanceId: GUID get() = memberAt(4L)
    val clsidConfigUI: GUID get() = memberAt(20L)
    val guidContentType: GUID get() = memberAt(36L)
    var dwCapabilities: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwSupportedArchitecture: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var fIsGlobal: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
}

class SyncProviderConfiguration(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(76, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val guidInstanceId: GUID get() = memberAt(4L)
    val clsidProvider: GUID get() = memberAt(20L)
    val guidConfigUIInstanceId: GUID get() = memberAt(36L)
    val guidContentType: GUID get() = memberAt(52L)
    var dwCapabilities: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var dwSupportedArchitecture: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
}

val SyncProviderRegistration: CValue<GUID> get() = guidOf(0xf82b4ef1u, 0x93a9u, 0x4ddeu, 0x8015f7950a1a6e31uL)

