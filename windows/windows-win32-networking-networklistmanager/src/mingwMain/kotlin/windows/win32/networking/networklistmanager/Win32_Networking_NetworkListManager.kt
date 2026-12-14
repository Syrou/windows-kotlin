@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.networking.networklistmanager

import kotlinx.cinterop.*
import windows.runtime.*

const val NA_DomainAuthenticationFailed: String = "NA_DomainAuthenticationFailed"

const val NA_NetworkClass: String = "NA_NetworkClass"

const val NA_NameSetByPolicy: String = "NA_NameSetByPolicy"

const val NA_IconSetByPolicy: String = "NA_IconSetByPolicy"

const val NA_DescriptionSetByPolicy: String = "NA_DescriptionSetByPolicy"

const val NA_CategorySetByPolicy: String = "NA_CategorySetByPolicy"

const val NA_NameReadOnly: String = "NA_NameReadOnly"

const val NA_IconReadOnly: String = "NA_IconReadOnly"

const val NA_DescriptionReadOnly: String = "NA_DescriptionReadOnly"

const val NA_CategoryReadOnly: String = "NA_CategoryReadOnly"

const val NA_AllowMerge: String = "NA_AllowMerge"

const val NA_InternetConnectivityV4: String = "NA_InternetConnectivityV4"

const val NA_InternetConnectivityV6: String = "NA_InternetConnectivityV6"

const val NLM_MAX_ADDRESS_LIST_SIZE: UInt = 0xau

const val NLM_UNKNOWN_DATAPLAN_STATUS: UInt = 0xffffffffu

private fun abiIEnumNetworkConnections_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumNetworkConnections_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumNetworkConnections_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumNetworkConnections_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumNetworkConnections_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumNetworkConnections(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(ppEnumVar: CPointer<*>?): Int = checkHresult(abiIEnumNetworkConnections_7(ptr, ppEnumVar))
    fun get__NewEnum(ppEnumVar: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppEnumVar?.getPointer(this)) }
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumNetworkConnections_8(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumNetworkConnections_9(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumNetworkConnections_10(ptr))
    fun Clone(ppEnumNetwork: CPointer<*>?): Int = checkHresult(abiIEnumNetworkConnections_11(ptr, ppEnumNetwork))
    fun Clone(ppEnumNetwork: CValuesRef<*>?): Int = memScoped { Clone(ppEnumNetwork?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcb00006u, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL)
    }
}

interface IEnumNetworkConnectionsImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(ppEnumVar: COpaquePointer?): Int
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnumNetwork: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcb00006u, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcb00006u, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumNetworkConnectionsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IEnumNetworkConnectionsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IEnumNetworkConnectionsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IEnumNetworkConnectionsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumNetworkConnectionsImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumNetworkConnectionsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumNetworkConnectionsImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumNetworkConnectionsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumNetworkConnectionsImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumNetworks_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumNetworks_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumNetworks_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumNetworks_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumNetworks_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumNetworks(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(ppEnumVar: CPointer<*>?): Int = checkHresult(abiIEnumNetworks_7(ptr, ppEnumVar))
    fun get__NewEnum(ppEnumVar: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppEnumVar?.getPointer(this)) }
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumNetworks_8(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumNetworks_9(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumNetworks_10(ptr))
    fun Clone(ppEnumNetwork: CPointer<*>?): Int = checkHresult(abiIEnumNetworks_11(ptr, ppEnumNetwork))
    fun Clone(ppEnumNetwork: CValuesRef<*>?): Int = memScoped { Clone(ppEnumNetwork?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcb00003u, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL)
    }
}

interface IEnumNetworksImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(ppEnumVar: COpaquePointer?): Int
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnumNetwork: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcb00003u, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcb00003u, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumNetworksImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IEnumNetworksImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IEnumNetworksImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IEnumNetworksImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumNetworksImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumNetworksImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumNetworksImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumNetworksImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumNetworksImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiINetwork_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetwork_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetwork_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetwork_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetwork_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetwork_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetwork_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetwork_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiINetwork_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetwork_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetwork_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetwork_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetwork_19(self: COpaquePointer?, a0: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class INetwork(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetName(pszNetworkName: CPointer<*>?): Int = checkHresult(abiINetwork_7(ptr, pszNetworkName))
    fun GetName(pszNetworkName: CValuesRef<*>?): Int = memScoped { GetName(pszNetworkName?.getPointer(this)) }
    fun SetName(szNetworkNewName: CPointer<*>?): Int = checkHresult(abiINetwork_8(ptr, szNetworkNewName))
    fun SetName(szNetworkNewName: CValuesRef<*>?): Int = memScoped { SetName(szNetworkNewName?.getPointer(this)) }
    fun GetDescription(pszDescription: CPointer<*>?): Int = checkHresult(abiINetwork_9(ptr, pszDescription))
    fun GetDescription(pszDescription: CValuesRef<*>?): Int = memScoped { GetDescription(pszDescription?.getPointer(this)) }
    fun SetDescription(szDescription: CPointer<*>?): Int = checkHresult(abiINetwork_10(ptr, szDescription))
    fun SetDescription(szDescription: CValuesRef<*>?): Int = memScoped { SetDescription(szDescription?.getPointer(this)) }
    fun GetNetworkId(pgdGuidNetworkId: CPointer<*>?): Int = checkHresult(abiINetwork_11(ptr, pgdGuidNetworkId))
    fun GetNetworkId(pgdGuidNetworkId: CValuesRef<*>?): Int = memScoped { GetNetworkId(pgdGuidNetworkId?.getPointer(this)) }
    fun GetDomainType(pNetworkType: CPointer<*>?): Int = checkHresult(abiINetwork_12(ptr, pNetworkType))
    fun GetDomainType(pNetworkType: CValuesRef<*>?): Int = memScoped { GetDomainType(pNetworkType?.getPointer(this)) }
    fun GetNetworkConnections(ppEnumNetworkConnection: CPointer<*>?): Int = checkHresult(abiINetwork_13(ptr, ppEnumNetworkConnection))
    fun GetNetworkConnections(ppEnumNetworkConnection: CValuesRef<*>?): Int = memScoped { GetNetworkConnections(ppEnumNetworkConnection?.getPointer(this)) }
    fun GetTimeCreatedAndConnected(pdwLowDateTimeCreated: CPointer<*>?, pdwHighDateTimeCreated: CPointer<*>?, pdwLowDateTimeConnected: CPointer<*>?, pdwHighDateTimeConnected: CPointer<*>?): Int = checkHresult(abiINetwork_14(ptr, pdwLowDateTimeCreated, pdwHighDateTimeCreated, pdwLowDateTimeConnected, pdwHighDateTimeConnected))
    fun GetTimeCreatedAndConnected(pdwLowDateTimeCreated: CValuesRef<*>?, pdwHighDateTimeCreated: CValuesRef<*>?, pdwLowDateTimeConnected: CValuesRef<*>?, pdwHighDateTimeConnected: CValuesRef<*>?): Int = memScoped { GetTimeCreatedAndConnected(pdwLowDateTimeCreated?.getPointer(this), pdwHighDateTimeCreated?.getPointer(this), pdwLowDateTimeConnected?.getPointer(this), pdwHighDateTimeConnected?.getPointer(this)) }
    fun get_IsConnectedToInternet(pbIsConnected: CPointer<*>?): Int = checkHresult(abiINetwork_15(ptr, pbIsConnected))
    fun get_IsConnectedToInternet(pbIsConnected: CValuesRef<*>?): Int = memScoped { get_IsConnectedToInternet(pbIsConnected?.getPointer(this)) }
    fun get_IsConnected(pbIsConnected: CPointer<*>?): Int = checkHresult(abiINetwork_16(ptr, pbIsConnected))
    fun get_IsConnected(pbIsConnected: CValuesRef<*>?): Int = memScoped { get_IsConnected(pbIsConnected?.getPointer(this)) }
    fun GetConnectivity(pConnectivity: CPointer<*>?): Int = checkHresult(abiINetwork_17(ptr, pConnectivity))
    fun GetConnectivity(pConnectivity: CValuesRef<*>?): Int = memScoped { GetConnectivity(pConnectivity?.getPointer(this)) }
    fun GetCategory(pCategory: CPointer<*>?): Int = checkHresult(abiINetwork_18(ptr, pCategory))
    fun GetCategory(pCategory: CValuesRef<*>?): Int = memScoped { GetCategory(pCategory?.getPointer(this)) }
    fun SetCategory(NewCategory: Int): Int = checkHresult(abiINetwork_19(ptr, NewCategory))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcb00002u, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL)
    }
}

interface INetworkImpl : windows.win32.system.com.IDispatchImpl {
    fun GetName(pszNetworkName: COpaquePointer?): Int
    fun SetName(szNetworkNewName: COpaquePointer?): Int
    fun GetDescription(pszDescription: COpaquePointer?): Int
    fun SetDescription(szDescription: COpaquePointer?): Int
    fun GetNetworkId(pgdGuidNetworkId: COpaquePointer?): Int
    fun GetDomainType(pNetworkType: COpaquePointer?): Int
    fun GetNetworkConnections(ppEnumNetworkConnection: COpaquePointer?): Int
    fun GetTimeCreatedAndConnected(pdwLowDateTimeCreated: COpaquePointer?, pdwHighDateTimeCreated: COpaquePointer?, pdwLowDateTimeConnected: COpaquePointer?, pdwHighDateTimeConnected: COpaquePointer?): Int
    fun get_IsConnectedToInternet(pbIsConnected: COpaquePointer?): Int
    fun get_IsConnected(pbIsConnected: COpaquePointer?): Int
    fun GetConnectivity(pConnectivity: COpaquePointer?): Int
    fun GetCategory(pCategory: COpaquePointer?): Int
    fun SetCategory(NewCategory: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcb00002u, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcb00002u, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetworkImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetworkImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetworkImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkImpl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkImpl).SetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkImpl).GetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkImpl).SetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkImpl).GetNetworkId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkImpl).GetDomainType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkImpl).GetNetworkConnections(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as INetworkImpl).GetTimeCreatedAndConnected(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkImpl).get_IsConnectedToInternet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkImpl).get_IsConnected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkImpl).GetConnectivity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkImpl).GetCategory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as INetworkImpl).SetCategory(a0) } },
            ))
        }
    }
}

private fun abiINetwork2_20(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class INetwork2(ptr: COpaquePointer) : INetwork(ptr) {
    fun IsDomainAuthenticatedBy(domainAuthenticationKind: Int, pValue: CPointer<*>?): Int = checkHresult(abiINetwork2_20(ptr, domainAuthenticationKind, pValue))
    fun IsDomainAuthenticatedBy(domainAuthenticationKind: Int, pValue: CValuesRef<*>?): Int = memScoped { IsDomainAuthenticatedBy(domainAuthenticationKind, pValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5550abbu, 0x3391u, 0x4310u, 0x804f25dcc325ed81uL)
    }
}

interface INetwork2Impl : INetworkImpl {
    fun IsDomainAuthenticatedBy(domainAuthenticationKind: Int, pValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5550abbu, 0x3391u, 0x4310u, 0x804f25dcc325ed81uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb5550abbu, 0x3391u, 0x4310u, 0x804f25dcc325ed81uL), guidOf(0xdcb00002u, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetwork2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetwork2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetwork2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetwork2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetwork2Impl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetwork2Impl).SetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetwork2Impl).GetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetwork2Impl).SetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetwork2Impl).GetNetworkId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetwork2Impl).GetDomainType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetwork2Impl).GetNetworkConnections(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as INetwork2Impl).GetTimeCreatedAndConnected(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetwork2Impl).get_IsConnectedToInternet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetwork2Impl).get_IsConnected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetwork2Impl).GetConnectivity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetwork2Impl).GetCategory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as INetwork2Impl).SetCategory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as INetwork2Impl).IsDomainAuthenticatedBy(a0, a1) } },
            ))
        }
    }
}

private fun abiINetworkConnection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkConnection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkConnection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkConnection_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkConnection_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkConnection_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkConnection_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class INetworkConnection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetNetwork(ppNetwork: CPointer<*>?): Int = checkHresult(abiINetworkConnection_7(ptr, ppNetwork))
    fun GetNetwork(ppNetwork: CValuesRef<*>?): Int = memScoped { GetNetwork(ppNetwork?.getPointer(this)) }
    fun get_IsConnectedToInternet(pbIsConnected: CPointer<*>?): Int = checkHresult(abiINetworkConnection_8(ptr, pbIsConnected))
    fun get_IsConnectedToInternet(pbIsConnected: CValuesRef<*>?): Int = memScoped { get_IsConnectedToInternet(pbIsConnected?.getPointer(this)) }
    fun get_IsConnected(pbIsConnected: CPointer<*>?): Int = checkHresult(abiINetworkConnection_9(ptr, pbIsConnected))
    fun get_IsConnected(pbIsConnected: CValuesRef<*>?): Int = memScoped { get_IsConnected(pbIsConnected?.getPointer(this)) }
    fun GetConnectivity(pConnectivity: CPointer<*>?): Int = checkHresult(abiINetworkConnection_10(ptr, pConnectivity))
    fun GetConnectivity(pConnectivity: CValuesRef<*>?): Int = memScoped { GetConnectivity(pConnectivity?.getPointer(this)) }
    fun GetConnectionId(pgdConnectionId: CPointer<*>?): Int = checkHresult(abiINetworkConnection_11(ptr, pgdConnectionId))
    fun GetConnectionId(pgdConnectionId: CValuesRef<*>?): Int = memScoped { GetConnectionId(pgdConnectionId?.getPointer(this)) }
    fun GetAdapterId(pgdAdapterId: CPointer<*>?): Int = checkHresult(abiINetworkConnection_12(ptr, pgdAdapterId))
    fun GetAdapterId(pgdAdapterId: CValuesRef<*>?): Int = memScoped { GetAdapterId(pgdAdapterId?.getPointer(this)) }
    fun GetDomainType(pDomainType: CPointer<*>?): Int = checkHresult(abiINetworkConnection_13(ptr, pDomainType))
    fun GetDomainType(pDomainType: CValuesRef<*>?): Int = memScoped { GetDomainType(pDomainType?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcb00005u, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL)
    }
}

interface INetworkConnectionImpl : windows.win32.system.com.IDispatchImpl {
    fun GetNetwork(ppNetwork: COpaquePointer?): Int
    fun get_IsConnectedToInternet(pbIsConnected: COpaquePointer?): Int
    fun get_IsConnected(pbIsConnected: COpaquePointer?): Int
    fun GetConnectivity(pConnectivity: COpaquePointer?): Int
    fun GetConnectionId(pgdConnectionId: COpaquePointer?): Int
    fun GetAdapterId(pgdAdapterId: COpaquePointer?): Int
    fun GetDomainType(pDomainType: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcb00005u, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcb00005u, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkConnectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetworkConnectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetworkConnectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetworkConnectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkConnectionImpl).GetNetwork(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkConnectionImpl).get_IsConnectedToInternet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkConnectionImpl).get_IsConnected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkConnectionImpl).GetConnectivity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkConnectionImpl).GetConnectionId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkConnectionImpl).GetAdapterId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkConnectionImpl).GetDomainType(a0) } },
            ))
        }
    }
}

private fun abiINetworkConnection2_14(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class INetworkConnection2(ptr: COpaquePointer) : INetworkConnection(ptr) {
    fun IsDomainAuthenticatedBy(domainAuthenticationKind: Int, pValue: CPointer<*>?): Int = checkHresult(abiINetworkConnection2_14(ptr, domainAuthenticationKind, pValue))
    fun IsDomainAuthenticatedBy(domainAuthenticationKind: Int, pValue: CValuesRef<*>?): Int = memScoped { IsDomainAuthenticatedBy(domainAuthenticationKind, pValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe676edu, 0x5a35u, 0x4738u, 0x92eb8581738d0f0auL)
    }
}

interface INetworkConnection2Impl : INetworkConnectionImpl {
    fun IsDomainAuthenticatedBy(domainAuthenticationKind: Int, pValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe676edu, 0x5a35u, 0x4738u, 0x92eb8581738d0f0auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe676edu, 0x5a35u, 0x4738u, 0x92eb8581738d0f0auL), guidOf(0xdcb00005u, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkConnection2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetworkConnection2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetworkConnection2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetworkConnection2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkConnection2Impl).GetNetwork(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkConnection2Impl).get_IsConnectedToInternet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkConnection2Impl).get_IsConnected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkConnection2Impl).GetConnectivity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkConnection2Impl).GetConnectionId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkConnection2Impl).GetAdapterId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkConnection2Impl).GetDomainType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as INetworkConnection2Impl).IsDomainAuthenticatedBy(a0, a1) } },
            ))
        }
    }
}

private fun abiINetworkConnectionCost_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkConnectionCost_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class INetworkConnectionCost(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCost(pCost: CPointer<*>?): Int = checkHresult(abiINetworkConnectionCost_3(ptr, pCost))
    fun GetCost(pCost: CValuesRef<*>?): Int = memScoped { GetCost(pCost?.getPointer(this)) }
    fun GetDataPlanStatus(pDataPlanStatus: CPointer<*>?): Int = checkHresult(abiINetworkConnectionCost_4(ptr, pDataPlanStatus))
    fun GetDataPlanStatus(pDataPlanStatus: CValuesRef<*>?): Int = memScoped { GetDataPlanStatus(pDataPlanStatus?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcb0000au, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL)
    }
}

interface INetworkConnectionCostImpl {
    fun GetCost(pCost: COpaquePointer?): Int
    fun GetDataPlanStatus(pDataPlanStatus: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcb0000au, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcb0000au, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkConnectionCostImpl).GetCost(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkConnectionCostImpl).GetDataPlanStatus(a0) } },
            ))
        }
    }
}

private fun abiINetworkConnectionCostEvents_3(self: COpaquePointer?, a0: CValue<GUID>, a1: UInt): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1.toInt()) }

private fun abiINetworkConnectionCostEvents_4(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

open class INetworkConnectionCostEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ConnectionCostChanged(connectionId: CValue<GUID>, newCost: UInt): Int = checkHresult(abiINetworkConnectionCostEvents_3(ptr, connectionId, newCost))
    fun ConnectionDataPlanStatusChanged(connectionId: CValue<GUID>): Int = checkHresult(abiINetworkConnectionCostEvents_4(ptr, connectionId))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcb0000bu, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL)
    }
}

interface INetworkConnectionCostEventsImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcb0000bu, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcb0000bu, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL)), listOf(
                null,
                null,
            ))
        }
    }
}

private fun abiINetworkConnectionEvents_3(self: COpaquePointer?, a0: CValue<GUID>, a1: Int): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1) }

private fun abiINetworkConnectionEvents_4(self: COpaquePointer?, a0: CValue<GUID>, a1: Int): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1) }

open class INetworkConnectionEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun NetworkConnectionConnectivityChanged(connectionId: CValue<GUID>, newConnectivity: Int): Int = checkHresult(abiINetworkConnectionEvents_3(ptr, connectionId, newConnectivity))
    fun NetworkConnectionPropertyChanged(connectionId: CValue<GUID>, flags: Int): Int = checkHresult(abiINetworkConnectionEvents_4(ptr, connectionId, flags))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcb00007u, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL)
    }
}

interface INetworkConnectionEventsImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcb00007u, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcb00007u, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL)), listOf(
                null,
                null,
            ))
        }
    }
}

private fun abiINetworkCostManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINetworkCostManager_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINetworkCostManager_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Short): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

open class INetworkCostManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCost(pCost: CPointer<*>?, pDestIPAddr: CPointer<*>?): Int = checkHresult(abiINetworkCostManager_3(ptr, pCost, pDestIPAddr))
    fun GetCost(pCost: CValuesRef<*>?, pDestIPAddr: CValuesRef<*>?): Int = memScoped { GetCost(pCost?.getPointer(this), pDestIPAddr?.getPointer(this)) }
    fun GetDataPlanStatus(pDataPlanStatus: CPointer<*>?, pDestIPAddr: CPointer<*>?): Int = checkHresult(abiINetworkCostManager_4(ptr, pDataPlanStatus, pDestIPAddr))
    fun GetDataPlanStatus(pDataPlanStatus: CValuesRef<*>?, pDestIPAddr: CValuesRef<*>?): Int = memScoped { GetDataPlanStatus(pDataPlanStatus?.getPointer(this), pDestIPAddr?.getPointer(this)) }
    fun SetDestinationAddresses(length: UInt, pDestIPAddrList: CPointer<*>?, bAppend: Short): Int = checkHresult(abiINetworkCostManager_5(ptr, length, pDestIPAddrList, bAppend))
    fun SetDestinationAddresses(length: UInt, pDestIPAddrList: CValuesRef<*>?, bAppend: Short): Int = memScoped { SetDestinationAddresses(length, pDestIPAddrList?.getPointer(this), bAppend) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcb00008u, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL)
    }
}

interface INetworkCostManagerImpl {
    fun GetCost(pCost: COpaquePointer?, pDestIPAddr: COpaquePointer?): Int
    fun GetDataPlanStatus(pDataPlanStatus: COpaquePointer?, pDestIPAddr: COpaquePointer?): Int
    fun SetDestinationAddresses(length: UInt, pDestIPAddrList: COpaquePointer?, bAppend: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcb00008u, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcb00008u, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as INetworkCostManagerImpl).GetCost(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as INetworkCostManagerImpl).GetDataPlanStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Short -> implemented(self) { (it as INetworkCostManagerImpl).SetDestinationAddresses(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiINetworkCostManagerEvents_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiINetworkCostManagerEvents_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class INetworkCostManagerEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CostChanged(newCost: UInt, pDestAddr: CPointer<*>?): Int = checkHresult(abiINetworkCostManagerEvents_3(ptr, newCost, pDestAddr))
    fun CostChanged(newCost: UInt, pDestAddr: CValuesRef<*>?): Int = memScoped { CostChanged(newCost, pDestAddr?.getPointer(this)) }
    fun DataPlanStatusChanged(pDestAddr: CPointer<*>?): Int = checkHresult(abiINetworkCostManagerEvents_4(ptr, pDestAddr))
    fun DataPlanStatusChanged(pDestAddr: CValuesRef<*>?): Int = memScoped { DataPlanStatusChanged(pDestAddr?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcb00009u, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL)
    }
}

interface INetworkCostManagerEventsImpl {
    fun CostChanged(newCost: UInt, pDestAddr: COpaquePointer?): Int
    fun DataPlanStatusChanged(pDestAddr: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcb00009u, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcb00009u, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as INetworkCostManagerEventsImpl).CostChanged(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkCostManagerEventsImpl).DataPlanStatusChanged(a0) } },
            ))
        }
    }
}

private fun abiINetworkEvents_3(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiINetworkEvents_4(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiINetworkEvents_5(self: COpaquePointer?, a0: CValue<GUID>, a1: Int): Int = memScoped { method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1) }

private fun abiINetworkEvents_6(self: COpaquePointer?, a0: CValue<GUID>, a1: Int): Int = memScoped { method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1) }

open class INetworkEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun NetworkAdded(networkId: CValue<GUID>): Int = checkHresult(abiINetworkEvents_3(ptr, networkId))
    fun NetworkDeleted(networkId: CValue<GUID>): Int = checkHresult(abiINetworkEvents_4(ptr, networkId))
    fun NetworkConnectivityChanged(networkId: CValue<GUID>, newConnectivity: Int): Int = checkHresult(abiINetworkEvents_5(ptr, networkId, newConnectivity))
    fun NetworkPropertyChanged(networkId: CValue<GUID>, flags: Int): Int = checkHresult(abiINetworkEvents_6(ptr, networkId, flags))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcb00004u, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL)
    }
}

interface INetworkEventsImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcb00004u, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcb00004u, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL)), listOf(
                null,
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiINetworkListManager_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiINetworkListManager_8(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

private fun abiINetworkListManager_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkListManager_10(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

private fun abiINetworkListManager_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkListManager_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkListManager_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkListManager_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkListManager_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class INetworkListManager(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetNetworks(Flags: Int, ppEnumNetwork: CPointer<*>?): Int = checkHresult(abiINetworkListManager_7(ptr, Flags, ppEnumNetwork))
    fun GetNetworks(Flags: Int, ppEnumNetwork: CValuesRef<*>?): Int = memScoped { GetNetworks(Flags, ppEnumNetwork?.getPointer(this)) }
    fun GetNetwork(gdNetworkId: CValue<GUID>, ppNetwork: CPointer<*>?): Int = checkHresult(abiINetworkListManager_8(ptr, gdNetworkId, ppNetwork))
    fun GetNetwork(gdNetworkId: CValue<GUID>, ppNetwork: CValuesRef<*>?): Int = memScoped { GetNetwork(gdNetworkId, ppNetwork?.getPointer(this)) }
    fun GetNetworkConnections(ppEnum: CPointer<*>?): Int = checkHresult(abiINetworkListManager_9(ptr, ppEnum))
    fun GetNetworkConnections(ppEnum: CValuesRef<*>?): Int = memScoped { GetNetworkConnections(ppEnum?.getPointer(this)) }
    fun GetNetworkConnection(gdNetworkConnectionId: CValue<GUID>, ppNetworkConnection: CPointer<*>?): Int = checkHresult(abiINetworkListManager_10(ptr, gdNetworkConnectionId, ppNetworkConnection))
    fun GetNetworkConnection(gdNetworkConnectionId: CValue<GUID>, ppNetworkConnection: CValuesRef<*>?): Int = memScoped { GetNetworkConnection(gdNetworkConnectionId, ppNetworkConnection?.getPointer(this)) }
    fun get_IsConnectedToInternet(pbIsConnected: CPointer<*>?): Int = checkHresult(abiINetworkListManager_11(ptr, pbIsConnected))
    fun get_IsConnectedToInternet(pbIsConnected: CValuesRef<*>?): Int = memScoped { get_IsConnectedToInternet(pbIsConnected?.getPointer(this)) }
    fun get_IsConnected(pbIsConnected: CPointer<*>?): Int = checkHresult(abiINetworkListManager_12(ptr, pbIsConnected))
    fun get_IsConnected(pbIsConnected: CValuesRef<*>?): Int = memScoped { get_IsConnected(pbIsConnected?.getPointer(this)) }
    fun GetConnectivity(pConnectivity: CPointer<*>?): Int = checkHresult(abiINetworkListManager_13(ptr, pConnectivity))
    fun GetConnectivity(pConnectivity: CValuesRef<*>?): Int = memScoped { GetConnectivity(pConnectivity?.getPointer(this)) }
    fun SetSimulatedProfileInfo(pSimulatedInfo: CPointer<*>?): Int = checkHresult(abiINetworkListManager_14(ptr, pSimulatedInfo))
    fun SetSimulatedProfileInfo(pSimulatedInfo: CValuesRef<*>?): Int = memScoped { SetSimulatedProfileInfo(pSimulatedInfo?.getPointer(this)) }
    fun ClearSimulatedProfileInfo(): Int = checkHresult(abiINetworkListManager_15(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcb00000u, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL)
    }
}

interface INetworkListManagerImpl : windows.win32.system.com.IDispatchImpl {
    fun GetNetworks(Flags: Int, ppEnumNetwork: COpaquePointer?): Int
    fun GetNetworkConnections(ppEnum: COpaquePointer?): Int
    fun get_IsConnectedToInternet(pbIsConnected: COpaquePointer?): Int
    fun get_IsConnected(pbIsConnected: COpaquePointer?): Int
    fun GetConnectivity(pConnectivity: COpaquePointer?): Int
    fun SetSimulatedProfileInfo(pSimulatedInfo: COpaquePointer?): Int
    fun ClearSimulatedProfileInfo(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcb00000u, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcb00000u, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkListManagerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetworkListManagerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetworkListManagerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetworkListManagerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as INetworkListManagerImpl).GetNetworks(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkListManagerImpl).GetNetworkConnections(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkListManagerImpl).get_IsConnectedToInternet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkListManagerImpl).get_IsConnected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkListManagerImpl).GetConnectivity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkListManagerImpl).SetSimulatedProfileInfo(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as INetworkListManagerImpl).ClearSimulatedProfileInfo() } },
            ))
        }
    }
}

private fun abiINetworkListManagerEvents_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class INetworkListManagerEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ConnectivityChanged(newConnectivity: Int): Int = checkHresult(abiINetworkListManagerEvents_3(ptr, newConnectivity))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcb00001u, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL)
    }
}

interface INetworkListManagerEventsImpl {
    fun ConnectivityChanged(newConnectivity: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcb00001u, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcb00001u, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as INetworkListManagerEventsImpl).ConnectivityChanged(a0) } },
            ))
        }
    }
}

typealias NLM_CONNECTION_COST = Int

const val NLM_CONNECTION_COST_UNKNOWN: Int = 0

const val NLM_CONNECTION_COST_UNRESTRICTED: Int = 1

const val NLM_CONNECTION_COST_FIXED: Int = 2

const val NLM_CONNECTION_COST_VARIABLE: Int = 4

const val NLM_CONNECTION_COST_OVERDATALIMIT: Int = 65536

const val NLM_CONNECTION_COST_CONGESTED: Int = 131072

const val NLM_CONNECTION_COST_ROAMING: Int = 262144

const val NLM_CONNECTION_COST_APPROACHINGDATALIMIT: Int = 524288

typealias NLM_CONNECTION_PROPERTY_CHANGE = Int

const val NLM_CONNECTION_PROPERTY_CHANGE_AUTHENTICATION: Int = 1

typealias NLM_CONNECTIVITY = Int

const val NLM_CONNECTIVITY_DISCONNECTED: Int = 0

const val NLM_CONNECTIVITY_IPV4_NOTRAFFIC: Int = 1

const val NLM_CONNECTIVITY_IPV6_NOTRAFFIC: Int = 2

const val NLM_CONNECTIVITY_IPV4_SUBNET: Int = 16

const val NLM_CONNECTIVITY_IPV4_LOCALNETWORK: Int = 32

const val NLM_CONNECTIVITY_IPV4_INTERNET: Int = 64

const val NLM_CONNECTIVITY_IPV6_SUBNET: Int = 256

const val NLM_CONNECTIVITY_IPV6_LOCALNETWORK: Int = 512

const val NLM_CONNECTIVITY_IPV6_INTERNET: Int = 1024

class NLM_DATAPLAN_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 4)

    val InterfaceGuid: GUID get() = memberAt(0L)
    val UsageData: NLM_USAGE_DATA get() = memberAt(16L)
    var DataLimitInMegabytes: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var InboundBandwidthInKbps: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var OutboundBandwidthInKbps: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    val NextBillingCycle: platform.windows.FILETIME get() = memberAt(40L)
    var MaxTransferSizeInMegabytes: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
}

typealias NLM_DOMAIN_AUTHENTICATION_KIND = Int

const val NLM_DOMAIN_AUTHENTICATION_KIND_NONE: Int = 0

const val NLM_DOMAIN_AUTHENTICATION_KIND_LDAP: Int = 1

const val NLM_DOMAIN_AUTHENTICATION_KIND_TLS: Int = 2

typealias NLM_DOMAIN_TYPE = Int

const val NLM_DOMAIN_TYPE_NON_DOMAIN_NETWORK: Int = 0

const val NLM_DOMAIN_TYPE_DOMAIN_NETWORK: Int = 1

const val NLM_DOMAIN_TYPE_DOMAIN_AUTHENTICATED: Int = 2

typealias NLM_ENUM_NETWORK = Int

const val NLM_ENUM_NETWORK_CONNECTED: Int = 1

const val NLM_ENUM_NETWORK_DISCONNECTED: Int = 2

const val NLM_ENUM_NETWORK_ALL: Int = 3

typealias NLM_INTERNET_CONNECTIVITY = Int

const val NLM_INTERNET_CONNECTIVITY_WEBHIJACK: Int = 1

const val NLM_INTERNET_CONNECTIVITY_PROXIED: Int = 2

const val NLM_INTERNET_CONNECTIVITY_CORPORATE: Int = 4

typealias NLM_NETWORK_CATEGORY = Int

const val NLM_NETWORK_CATEGORY_PUBLIC: Int = 0

const val NLM_NETWORK_CATEGORY_PRIVATE: Int = 1

const val NLM_NETWORK_CATEGORY_DOMAIN_AUTHENTICATED: Int = 2

typealias NLM_NETWORK_CLASS = Int

const val NLM_NETWORK_IDENTIFYING: Int = 1

const val NLM_NETWORK_IDENTIFIED: Int = 2

const val NLM_NETWORK_UNIDENTIFIED: Int = 3

typealias NLM_NETWORK_PROPERTY_CHANGE = Int

const val NLM_NETWORK_PROPERTY_CHANGE_CONNECTION: Int = 1

const val NLM_NETWORK_PROPERTY_CHANGE_DESCRIPTION: Int = 2

const val NLM_NETWORK_PROPERTY_CHANGE_NAME: Int = 4

const val NLM_NETWORK_PROPERTY_CHANGE_ICON: Int = 8

const val NLM_NETWORK_PROPERTY_CHANGE_CATEGORY_VALUE: Int = 16

class NLM_SIMULATED_PROFILE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(524, 4)

    val ProfileName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var cost: Int
        get() = memberAt<IntVar>(512L).value
        set(value) {
            memberAt<IntVar>(512L).value = value
        }
    var UsageInMegabytes: UInt
        get() = memberAt<UIntVar>(516L).value
        set(value) {
            memberAt<UIntVar>(516L).value = value
        }
    var DataLimitInMegabytes: UInt
        get() = memberAt<UIntVar>(520L).value
        set(value) {
            memberAt<UIntVar>(520L).value = value
        }
}

class NLM_SOCKADDR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 1)

    val data: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class NLM_USAGE_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var UsageInMegabytes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val LastSyncTime: platform.windows.FILETIME get() = memberAt(4L)
}

val NetworkListManager: CValue<GUID> get() = guidOf(0xdcb00c01u, 0x570fu, 0x4a9bu, 0x8d69199fdba5723buL)

