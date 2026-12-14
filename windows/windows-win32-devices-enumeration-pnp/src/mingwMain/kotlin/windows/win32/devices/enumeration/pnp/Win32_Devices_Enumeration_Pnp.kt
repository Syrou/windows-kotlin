@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.devices.enumeration.pnp

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(9)

const val UPNP_E_ROOT_ELEMENT_EXPECTED: Int = -2147220992

const val UPNP_E_DEVICE_ELEMENT_EXPECTED: Int = -2147220991

const val UPNP_E_SERVICE_ELEMENT_EXPECTED: Int = -2147220990

const val UPNP_E_SERVICE_NODE_INCOMPLETE: Int = -2147220989

const val UPNP_E_DEVICE_NODE_INCOMPLETE: Int = -2147220988

const val UPNP_E_ICON_ELEMENT_EXPECTED: Int = -2147220987

const val UPNP_E_ICON_NODE_INCOMPLETE: Int = -2147220986

const val UPNP_E_INVALID_ACTION: Int = -2147220985

const val UPNP_E_INVALID_ARGUMENTS: Int = -2147220984

const val UPNP_E_OUT_OF_SYNC: Int = -2147220983

const val UPNP_E_ACTION_REQUEST_FAILED: Int = -2147220976

const val UPNP_E_TRANSPORT_ERROR: Int = -2147220975

const val UPNP_E_VARIABLE_VALUE_UNKNOWN: Int = -2147220974

const val UPNP_E_INVALID_VARIABLE: Int = -2147220973

const val UPNP_E_DEVICE_ERROR: Int = -2147220972

const val UPNP_E_PROTOCOL_ERROR: Int = -2147220971

const val UPNP_E_ERROR_PROCESSING_RESPONSE: Int = -2147220970

const val UPNP_E_DEVICE_TIMEOUT: Int = -2147220969

const val UPNP_E_INVALID_DOCUMENT: Int = -2147220224

const val UPNP_E_EVENT_SUBSCRIPTION_FAILED: Int = -2147220223

const val FAULT_INVALID_ACTION: UInt = 0x191u

const val FAULT_INVALID_ARG: UInt = 0x192u

const val FAULT_INVALID_SEQUENCE_NUMBER: UInt = 0x193u

const val FAULT_INVALID_VARIABLE: UInt = 0x194u

const val FAULT_DEVICE_INTERNAL_ERROR: UInt = 0x1f5u

const val FAULT_ACTION_SPECIFIC_BASE: UInt = 0x258u

const val FAULT_ACTION_SPECIFIC_MAX: UInt = 0x383u

const val UPNP_E_ACTION_SPECIFIC_BASE: Int = -2147220736

const val UPNP_ADDRESSFAMILY_IPv4: UInt = 0x1u

const val UPNP_ADDRESSFAMILY_IPv6: UInt = 0x2u

const val UPNP_ADDRESSFAMILY_BOTH: UInt = 0x3u

const val UPNP_SERVICE_DELAY_SCPD_AND_SUBSCRIPTION: UInt = 0x1u

const val UPNP_E_REQUIRED_ELEMENT_ERROR: Int = -2147180512

const val UPNP_E_DUPLICATE_NOT_ALLOWED: Int = -2147180511

const val UPNP_E_DUPLICATE_SERVICE_ID: Int = -2147180510

const val UPNP_E_INVALID_DESCRIPTION: Int = -2147180509

const val UPNP_E_INVALID_SERVICE: Int = -2147180508

const val UPNP_E_INVALID_ICON: Int = -2147180507

const val UPNP_E_INVALID_XML: Int = -2147180506

const val UPNP_E_INVALID_ROOT_NAMESPACE: Int = -2147180505

const val UPNP_E_SUFFIX_TOO_LONG: Int = -2147180504

const val UPNP_E_URLBASE_PRESENT: Int = -2147180503

const val UPNP_E_VALUE_TOO_LONG: Int = -2147180496

const val UPNP_E_DEVICE_RUNNING: Int = -2147180495

const val UPNP_E_DEVICE_NOTREGISTERED: Int = -2147180494

const val REMOTE_ADDRESS_VALUE_NAME: String = "RemoteAddress"

const val ADDRESS_FAMILY_VALUE_NAME: String = "AddressFamily"

fun SwDeviceCreate(pszEnumeratorName: CPointer<*>?, pszParentDeviceInstance: CPointer<*>?, pCreateInfo: CPointer<*>?, cPropertyCount: UInt, pProperties: CPointer<*>?, pCallback: CPointer<*>?, pContext: CPointer<*>?, phSwDevice: CPointer<*>?): Int = proc(procs, 0, "CFGMGR32.dll", "SwDeviceCreate").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(pszEnumeratorName), address(pszParentDeviceInstance), address(pCreateInfo), cPropertyCount.toInt(), address(pProperties), address(pCallback), address(pContext), address(phSwDevice))

fun SwDeviceCreate(pszEnumeratorName: CValuesRef<*>?, pszParentDeviceInstance: CValuesRef<*>?, pCreateInfo: CValuesRef<*>?, cPropertyCount: UInt, pProperties: CValuesRef<*>?, pCallback: CValuesRef<*>?, pContext: CValuesRef<*>?, phSwDevice: CValuesRef<*>?): Int = memScoped { SwDeviceCreate(pszEnumeratorName?.getPointer(this), pszParentDeviceInstance?.getPointer(this), pCreateInfo?.getPointer(this), cPropertyCount, pProperties?.getPointer(this), pCallback?.getPointer(this), pContext?.getPointer(this), phSwDevice?.getPointer(this)) }

fun SwDeviceClose(hSwDevice: CPointer<*>?): Unit = proc(procs, 1, "CFGMGR32.dll", "SwDeviceClose").toCPointer<CFunction<(Long) -> Unit>>()!!(address(hSwDevice))

fun SwDeviceClose(hSwDevice: CValuesRef<*>?): Unit = memScoped { SwDeviceClose(hSwDevice?.getPointer(this)) }

fun SwDeviceSetLifetime(hSwDevice: CPointer<*>?, Lifetime: Int): Int = proc(procs, 2, "CFGMGR32.dll", "SwDeviceSetLifetime").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hSwDevice), Lifetime)

fun SwDeviceSetLifetime(hSwDevice: CValuesRef<*>?, Lifetime: Int): Int = memScoped { SwDeviceSetLifetime(hSwDevice?.getPointer(this), Lifetime) }

fun SwDeviceGetLifetime(hSwDevice: CPointer<*>?, pLifetime: CPointer<*>?): Int = proc(procs, 3, "CFGMGR32.dll", "SwDeviceGetLifetime").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hSwDevice), address(pLifetime))

fun SwDeviceGetLifetime(hSwDevice: CValuesRef<*>?, pLifetime: CValuesRef<*>?): Int = memScoped { SwDeviceGetLifetime(hSwDevice?.getPointer(this), pLifetime?.getPointer(this)) }

fun SwDevicePropertySet(hSwDevice: CPointer<*>?, cPropertyCount: UInt, pProperties: CPointer<*>?): Int = proc(procs, 4, "CFGMGR32.dll", "SwDevicePropertySet").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hSwDevice), cPropertyCount.toInt(), address(pProperties))

fun SwDevicePropertySet(hSwDevice: CValuesRef<*>?, cPropertyCount: UInt, pProperties: CValuesRef<*>?): Int = memScoped { SwDevicePropertySet(hSwDevice?.getPointer(this), cPropertyCount, pProperties?.getPointer(this)) }

fun SwDeviceInterfaceRegister(hSwDevice: CPointer<*>?, pInterfaceClassGuid: CPointer<*>?, pszReferenceString: CPointer<*>?, cPropertyCount: UInt, pProperties: CPointer<*>?, fEnabled: Int, ppszDeviceInterfaceId: CPointer<*>?): Int = proc(procs, 5, "CFGMGR32.dll", "SwDeviceInterfaceRegister").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(hSwDevice), address(pInterfaceClassGuid), address(pszReferenceString), cPropertyCount.toInt(), address(pProperties), fEnabled, address(ppszDeviceInterfaceId))

fun SwDeviceInterfaceRegister(hSwDevice: CValuesRef<*>?, pInterfaceClassGuid: CValuesRef<*>?, pszReferenceString: CValuesRef<*>?, cPropertyCount: UInt, pProperties: CValuesRef<*>?, fEnabled: Int, ppszDeviceInterfaceId: CValuesRef<*>?): Int = memScoped { SwDeviceInterfaceRegister(hSwDevice?.getPointer(this), pInterfaceClassGuid?.getPointer(this), pszReferenceString?.getPointer(this), cPropertyCount, pProperties?.getPointer(this), fEnabled, ppszDeviceInterfaceId?.getPointer(this)) }

fun SwMemFree(pMem: CPointer<*>?): Unit = proc(procs, 6, "CFGMGR32.dll", "SwMemFree").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pMem))

fun SwMemFree(pMem: CValuesRef<*>?): Unit = memScoped { SwMemFree(pMem?.getPointer(this)) }

fun SwDeviceInterfaceSetState(hSwDevice: CPointer<*>?, pszDeviceInterfaceId: CPointer<*>?, fEnabled: Int): Int = proc(procs, 7, "CFGMGR32.dll", "SwDeviceInterfaceSetState").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hSwDevice), address(pszDeviceInterfaceId), fEnabled)

fun SwDeviceInterfaceSetState(hSwDevice: CValuesRef<*>?, pszDeviceInterfaceId: CValuesRef<*>?, fEnabled: Int): Int = memScoped { SwDeviceInterfaceSetState(hSwDevice?.getPointer(this), pszDeviceInterfaceId?.getPointer(this), fEnabled) }

fun SwDeviceInterfacePropertySet(hSwDevice: CPointer<*>?, pszDeviceInterfaceId: CPointer<*>?, cPropertyCount: UInt, pProperties: CPointer<*>?): Int = proc(procs, 8, "CFGMGR32.dll", "SwDeviceInterfacePropertySet").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hSwDevice), address(pszDeviceInterfaceId), cPropertyCount.toInt(), address(pProperties))

fun SwDeviceInterfacePropertySet(hSwDevice: CValuesRef<*>?, pszDeviceInterfaceId: CValuesRef<*>?, cPropertyCount: UInt, pProperties: CValuesRef<*>?): Int = memScoped { SwDeviceInterfacePropertySet(hSwDevice?.getPointer(this), pszDeviceInterfaceId?.getPointer(this), cPropertyCount, pProperties?.getPointer(this)) }

typealias HSWDEVICE = COpaquePointer?

private fun abiIUPnPAddressFamilyControl_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUPnPAddressFamilyControl_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUPnPAddressFamilyControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetAddressFamily(dwFlags: Int): Int = checkHresult(abiIUPnPAddressFamilyControl_3(ptr, dwFlags))
    fun GetAddressFamily(pdwFlags: CPointer<*>?): Int = checkHresult(abiIUPnPAddressFamilyControl_4(ptr, pdwFlags))
    fun GetAddressFamily(pdwFlags: CValuesRef<*>?): Int = memScoped { GetAddressFamily(pdwFlags?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3bf6178u, 0x694eu, 0x459fu, 0xa5a6191ea0ffa1c7uL)
    }
}

interface IUPnPAddressFamilyControlImpl {
    fun SetAddressFamily(dwFlags: Int): Int
    fun GetAddressFamily(pdwFlags: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3bf6178u, 0x694eu, 0x459fu, 0xa5a6191ea0ffa1c7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe3bf6178u, 0x694eu, 0x459fu, 0xa5a6191ea0ffa1c7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUPnPAddressFamilyControlImpl).SetAddressFamily(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPAddressFamilyControlImpl).GetAddressFamily(a0) } },
            ))
        }
    }
}

private fun abiIUPnPAsyncResult_3(self: COpaquePointer?, a0: ULong): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

open class IUPnPAsyncResult(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AsyncOperationComplete(ullRequestID: ULong): Int = checkHresult(abiIUPnPAsyncResult_3(ptr, ullRequestID))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4d65fd08u, 0xd13eu, 0x4274u, 0x9c8bdd8d028c8644uL)
    }
}

interface IUPnPAsyncResultImpl {
    fun AsyncOperationComplete(ullRequestID: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4d65fd08u, 0xd13eu, 0x4274u, 0x9c8bdd8d028c8644uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4d65fd08u, 0xd13eu, 0x4274u, 0x9c8bdd8d028c8644uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IUPnPAsyncResultImpl).AsyncOperationComplete(a0) } },
            ))
        }
    }
}

private fun abiIUPnPDescriptionDocument_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUPnPDescriptionDocument_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUPnPDescriptionDocument_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUPnPDescriptionDocument_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUPnPDescriptionDocument_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUPnPDescriptionDocument_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUPnPDescriptionDocument_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IUPnPDescriptionDocument(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_ReadyState(plReadyState: CPointer<*>?): Int = checkHresult(abiIUPnPDescriptionDocument_7(ptr, plReadyState))
    fun get_ReadyState(plReadyState: CValuesRef<*>?): Int = memScoped { get_ReadyState(plReadyState?.getPointer(this)) }
    fun Load(bstrUrl: CPointer<*>?): Int = checkHresult(abiIUPnPDescriptionDocument_8(ptr, bstrUrl))
    fun Load(bstrUrl: CValuesRef<*>?): Int = memScoped { Load(bstrUrl?.getPointer(this)) }
    fun LoadAsync(bstrUrl: CPointer<*>?, punkCallback: CPointer<*>?): Int = checkHresult(abiIUPnPDescriptionDocument_9(ptr, bstrUrl, punkCallback))
    fun LoadAsync(bstrUrl: CValuesRef<*>?, punkCallback: CValuesRef<*>?): Int = memScoped { LoadAsync(bstrUrl?.getPointer(this), punkCallback?.getPointer(this)) }
    fun get_LoadResult(phrError: CPointer<*>?): Int = checkHresult(abiIUPnPDescriptionDocument_10(ptr, phrError))
    fun get_LoadResult(phrError: CValuesRef<*>?): Int = memScoped { get_LoadResult(phrError?.getPointer(this)) }
    fun Abort(): Int = checkHresult(abiIUPnPDescriptionDocument_11(ptr))
    fun RootDevice(ppudRootDevice: CPointer<*>?): Int = checkHresult(abiIUPnPDescriptionDocument_12(ptr, ppudRootDevice))
    fun RootDevice(ppudRootDevice: CValuesRef<*>?): Int = memScoped { RootDevice(ppudRootDevice?.getPointer(this)) }
    fun DeviceByUDN(bstrUDN: CPointer<*>?, ppudDevice: CPointer<*>?): Int = checkHresult(abiIUPnPDescriptionDocument_13(ptr, bstrUDN, ppudDevice))
    fun DeviceByUDN(bstrUDN: CValuesRef<*>?, ppudDevice: CValuesRef<*>?): Int = memScoped { DeviceByUDN(bstrUDN?.getPointer(this), ppudDevice?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11d1c1b2u, 0x7daau, 0x4c9eu, 0x95957f82ed206d1euL)
    }
}

interface IUPnPDescriptionDocumentImpl : windows.win32.system.com.IDispatchImpl {
    fun get_ReadyState(plReadyState: COpaquePointer?): Int
    fun Load(bstrUrl: COpaquePointer?): Int
    fun LoadAsync(bstrUrl: COpaquePointer?, punkCallback: COpaquePointer?): Int
    fun get_LoadResult(phrError: COpaquePointer?): Int
    fun Abort(): Int
    fun RootDevice(ppudRootDevice: COpaquePointer?): Int
    fun DeviceByUDN(bstrUDN: COpaquePointer?, ppudDevice: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11d1c1b2u, 0x7daau, 0x4c9eu, 0x95957f82ed206d1euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x11d1c1b2u, 0x7daau, 0x4c9eu, 0x95957f82ed206d1euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPDescriptionDocumentImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUPnPDescriptionDocumentImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUPnPDescriptionDocumentImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUPnPDescriptionDocumentImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPDescriptionDocumentImpl).get_ReadyState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPDescriptionDocumentImpl).Load(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUPnPDescriptionDocumentImpl).LoadAsync(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPDescriptionDocumentImpl).get_LoadResult(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUPnPDescriptionDocumentImpl).Abort() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPDescriptionDocumentImpl).RootDevice(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUPnPDescriptionDocumentImpl).DeviceByUDN(a0, a1) } },
            ))
        }
    }
}

private fun abiIUPnPDescriptionDocumentCallback_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IUPnPDescriptionDocumentCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun LoadComplete(hrLoadResult: Int): Int = checkHresult(abiIUPnPDescriptionDocumentCallback_3(ptr, hrLoadResult))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x77394c69u, 0x5486u, 0x40d6u, 0x9bc34991983e02dauL)
    }
}

interface IUPnPDescriptionDocumentCallbackImpl {
    fun LoadComplete(hrLoadResult: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x77394c69u, 0x5486u, 0x40d6u, 0x9bc34991983e02dauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x77394c69u, 0x5486u, 0x40d6u, 0x9bc34991983e02dauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUPnPDescriptionDocumentCallbackImpl).LoadComplete(a0) } },
            ))
        }
    }
}

private fun abiIUPnPDevice_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUPnPDevice_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUPnPDevice_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUPnPDevice_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUPnPDevice_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUPnPDevice_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUPnPDevice_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUPnPDevice_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUPnPDevice_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUPnPDevice_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUPnPDevice_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUPnPDevice_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUPnPDevice_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUPnPDevice_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUPnPDevice_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUPnPDevice_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUPnPDevice_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUPnPDevice_24(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: Int, a4: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, address(a4))

private fun abiIUPnPDevice_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUPnPDevice(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_IsRootDevice(pvarb: CPointer<*>?): Int = checkHresult(abiIUPnPDevice_7(ptr, pvarb))
    fun get_IsRootDevice(pvarb: CValuesRef<*>?): Int = memScoped { get_IsRootDevice(pvarb?.getPointer(this)) }
    fun get_RootDevice(ppudRootDevice: CPointer<*>?): Int = checkHresult(abiIUPnPDevice_8(ptr, ppudRootDevice))
    fun get_RootDevice(ppudRootDevice: CValuesRef<*>?): Int = memScoped { get_RootDevice(ppudRootDevice?.getPointer(this)) }
    fun get_ParentDevice(ppudDeviceParent: CPointer<*>?): Int = checkHresult(abiIUPnPDevice_9(ptr, ppudDeviceParent))
    fun get_ParentDevice(ppudDeviceParent: CValuesRef<*>?): Int = memScoped { get_ParentDevice(ppudDeviceParent?.getPointer(this)) }
    fun get_HasChildren(pvarb: CPointer<*>?): Int = checkHresult(abiIUPnPDevice_10(ptr, pvarb))
    fun get_HasChildren(pvarb: CValuesRef<*>?): Int = memScoped { get_HasChildren(pvarb?.getPointer(this)) }
    fun get_Children(ppudChildren: CPointer<*>?): Int = checkHresult(abiIUPnPDevice_11(ptr, ppudChildren))
    fun get_Children(ppudChildren: CValuesRef<*>?): Int = memScoped { get_Children(ppudChildren?.getPointer(this)) }
    fun get_UniqueDeviceName(pbstr: CPointer<*>?): Int = checkHresult(abiIUPnPDevice_12(ptr, pbstr))
    fun get_UniqueDeviceName(pbstr: CValuesRef<*>?): Int = memScoped { get_UniqueDeviceName(pbstr?.getPointer(this)) }
    fun get_FriendlyName(pbstr: CPointer<*>?): Int = checkHresult(abiIUPnPDevice_13(ptr, pbstr))
    fun get_FriendlyName(pbstr: CValuesRef<*>?): Int = memScoped { get_FriendlyName(pbstr?.getPointer(this)) }
    fun get_Type(pbstr: CPointer<*>?): Int = checkHresult(abiIUPnPDevice_14(ptr, pbstr))
    fun get_Type(pbstr: CValuesRef<*>?): Int = memScoped { get_Type(pbstr?.getPointer(this)) }
    fun get_PresentationURL(pbstr: CPointer<*>?): Int = checkHresult(abiIUPnPDevice_15(ptr, pbstr))
    fun get_PresentationURL(pbstr: CValuesRef<*>?): Int = memScoped { get_PresentationURL(pbstr?.getPointer(this)) }
    fun get_ManufacturerName(pbstr: CPointer<*>?): Int = checkHresult(abiIUPnPDevice_16(ptr, pbstr))
    fun get_ManufacturerName(pbstr: CValuesRef<*>?): Int = memScoped { get_ManufacturerName(pbstr?.getPointer(this)) }
    fun get_ManufacturerURL(pbstr: CPointer<*>?): Int = checkHresult(abiIUPnPDevice_17(ptr, pbstr))
    fun get_ManufacturerURL(pbstr: CValuesRef<*>?): Int = memScoped { get_ManufacturerURL(pbstr?.getPointer(this)) }
    fun get_ModelName(pbstr: CPointer<*>?): Int = checkHresult(abiIUPnPDevice_18(ptr, pbstr))
    fun get_ModelName(pbstr: CValuesRef<*>?): Int = memScoped { get_ModelName(pbstr?.getPointer(this)) }
    fun get_ModelNumber(pbstr: CPointer<*>?): Int = checkHresult(abiIUPnPDevice_19(ptr, pbstr))
    fun get_ModelNumber(pbstr: CValuesRef<*>?): Int = memScoped { get_ModelNumber(pbstr?.getPointer(this)) }
    fun get_Description(pbstr: CPointer<*>?): Int = checkHresult(abiIUPnPDevice_20(ptr, pbstr))
    fun get_Description(pbstr: CValuesRef<*>?): Int = memScoped { get_Description(pbstr?.getPointer(this)) }
    fun get_ModelURL(pbstr: CPointer<*>?): Int = checkHresult(abiIUPnPDevice_21(ptr, pbstr))
    fun get_ModelURL(pbstr: CValuesRef<*>?): Int = memScoped { get_ModelURL(pbstr?.getPointer(this)) }
    fun get_UPC(pbstr: CPointer<*>?): Int = checkHresult(abiIUPnPDevice_22(ptr, pbstr))
    fun get_UPC(pbstr: CValuesRef<*>?): Int = memScoped { get_UPC(pbstr?.getPointer(this)) }
    fun get_SerialNumber(pbstr: CPointer<*>?): Int = checkHresult(abiIUPnPDevice_23(ptr, pbstr))
    fun get_SerialNumber(pbstr: CValuesRef<*>?): Int = memScoped { get_SerialNumber(pbstr?.getPointer(this)) }
    fun IconURL(bstrEncodingFormat: CPointer<*>?, lSizeX: Int, lSizeY: Int, lBitDepth: Int, pbstrIconURL: CPointer<*>?): Int = checkHresult(abiIUPnPDevice_24(ptr, bstrEncodingFormat, lSizeX, lSizeY, lBitDepth, pbstrIconURL))
    fun IconURL(bstrEncodingFormat: CValuesRef<*>?, lSizeX: Int, lSizeY: Int, lBitDepth: Int, pbstrIconURL: CValuesRef<*>?): Int = memScoped { IconURL(bstrEncodingFormat?.getPointer(this), lSizeX, lSizeY, lBitDepth, pbstrIconURL?.getPointer(this)) }
    fun get_Services(ppusServices: CPointer<*>?): Int = checkHresult(abiIUPnPDevice_25(ptr, ppusServices))
    fun get_Services(ppusServices: CValuesRef<*>?): Int = memScoped { get_Services(ppusServices?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d44d0d1u, 0x98c9u, 0x4889u, 0xacd1f9d674bf2221uL)
    }
}

interface IUPnPDeviceImpl : windows.win32.system.com.IDispatchImpl {
    fun get_IsRootDevice(pvarb: COpaquePointer?): Int
    fun get_RootDevice(ppudRootDevice: COpaquePointer?): Int
    fun get_ParentDevice(ppudDeviceParent: COpaquePointer?): Int
    fun get_HasChildren(pvarb: COpaquePointer?): Int
    fun get_Children(ppudChildren: COpaquePointer?): Int
    fun get_UniqueDeviceName(pbstr: COpaquePointer?): Int
    fun get_FriendlyName(pbstr: COpaquePointer?): Int
    fun get_Type(pbstr: COpaquePointer?): Int
    fun get_PresentationURL(pbstr: COpaquePointer?): Int
    fun get_ManufacturerName(pbstr: COpaquePointer?): Int
    fun get_ManufacturerURL(pbstr: COpaquePointer?): Int
    fun get_ModelName(pbstr: COpaquePointer?): Int
    fun get_ModelNumber(pbstr: COpaquePointer?): Int
    fun get_Description(pbstr: COpaquePointer?): Int
    fun get_ModelURL(pbstr: COpaquePointer?): Int
    fun get_UPC(pbstr: COpaquePointer?): Int
    fun get_SerialNumber(pbstr: COpaquePointer?): Int
    fun IconURL(bstrEncodingFormat: COpaquePointer?, lSizeX: Int, lSizeY: Int, lBitDepth: Int, pbstrIconURL: COpaquePointer?): Int
    fun get_Services(ppusServices: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d44d0d1u, 0x98c9u, 0x4889u, 0xacd1f9d674bf2221uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3d44d0d1u, 0x98c9u, 0x4889u, 0xacd1f9d674bf2221uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceImpl).get_IsRootDevice(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceImpl).get_RootDevice(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceImpl).get_ParentDevice(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceImpl).get_HasChildren(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceImpl).get_Children(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceImpl).get_UniqueDeviceName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceImpl).get_FriendlyName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceImpl).get_PresentationURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceImpl).get_ManufacturerName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceImpl).get_ManufacturerURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceImpl).get_ModelName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceImpl).get_ModelNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceImpl).get_ModelURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceImpl).get_UPC(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceImpl).get_SerialNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceImpl).IconURL(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceImpl).get_Services(a0) } },
            ))
        }
    }
}

private fun abiIUPnPDeviceControl_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIUPnPDeviceControl_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IUPnPDeviceControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(bstrXMLDesc: CPointer<*>?, bstrDeviceIdentifier: CPointer<*>?, bstrInitString: CPointer<*>?): Int = checkHresult(abiIUPnPDeviceControl_3(ptr, bstrXMLDesc, bstrDeviceIdentifier, bstrInitString))
    fun Initialize(bstrXMLDesc: CValuesRef<*>?, bstrDeviceIdentifier: CValuesRef<*>?, bstrInitString: CValuesRef<*>?): Int = memScoped { Initialize(bstrXMLDesc?.getPointer(this), bstrDeviceIdentifier?.getPointer(this), bstrInitString?.getPointer(this)) }
    fun GetServiceObject(bstrUDN: CPointer<*>?, bstrServiceId: CPointer<*>?, ppdispService: CPointer<*>?): Int = checkHresult(abiIUPnPDeviceControl_4(ptr, bstrUDN, bstrServiceId, ppdispService))
    fun GetServiceObject(bstrUDN: CValuesRef<*>?, bstrServiceId: CValuesRef<*>?, ppdispService: CValuesRef<*>?): Int = memScoped { GetServiceObject(bstrUDN?.getPointer(this), bstrServiceId?.getPointer(this), ppdispService?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x204810bau, 0x73b2u, 0x11d4u, 0xbf4200b0d0118b56uL)
    }
}

interface IUPnPDeviceControlImpl {
    fun Initialize(bstrXMLDesc: COpaquePointer?, bstrDeviceIdentifier: COpaquePointer?, bstrInitString: COpaquePointer?): Int
    fun GetServiceObject(bstrUDN: COpaquePointer?, bstrServiceId: COpaquePointer?, ppdispService: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x204810bau, 0x73b2u, 0x11d4u, 0xbf4200b0d0118b56uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x204810bau, 0x73b2u, 0x11d4u, 0xbf4200b0d0118b56uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceControlImpl).Initialize(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceControlImpl).GetServiceObject(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIUPnPDeviceControlHttpHeaders_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUPnPDeviceControlHttpHeaders(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetAdditionalResponseHeaders(bstrHttpResponseHeaders: CPointer<*>?): Int = checkHresult(abiIUPnPDeviceControlHttpHeaders_3(ptr, bstrHttpResponseHeaders))
    fun GetAdditionalResponseHeaders(bstrHttpResponseHeaders: CValuesRef<*>?): Int = memScoped { GetAdditionalResponseHeaders(bstrHttpResponseHeaders?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x204810bbu, 0x73b2u, 0x11d4u, 0xbf4200b0d0118b56uL)
    }
}

interface IUPnPDeviceControlHttpHeadersImpl {
    fun GetAdditionalResponseHeaders(bstrHttpResponseHeaders: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x204810bbu, 0x73b2u, 0x11d4u, 0xbf4200b0d0118b56uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x204810bbu, 0x73b2u, 0x11d4u, 0xbf4200b0d0118b56uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceControlHttpHeadersImpl).GetAdditionalResponseHeaders(a0) } },
            ))
        }
    }
}

private fun abiIUPnPDeviceDocumentAccess_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUPnPDeviceDocumentAccess(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDocumentURL(pbstrDocument: CPointer<*>?): Int = checkHresult(abiIUPnPDeviceDocumentAccess_3(ptr, pbstrDocument))
    fun GetDocumentURL(pbstrDocument: CValuesRef<*>?): Int = memScoped { GetDocumentURL(pbstrDocument?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7772804u, 0x3287u, 0x418eu, 0x9072cf2b47238981uL)
    }
}

interface IUPnPDeviceDocumentAccessImpl {
    fun GetDocumentURL(pbstrDocument: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7772804u, 0x3287u, 0x418eu, 0x9072cf2b47238981uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe7772804u, 0x3287u, 0x418eu, 0x9072cf2b47238981uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceDocumentAccessImpl).GetDocumentURL(a0) } },
            ))
        }
    }
}

private fun abiIUPnPDeviceDocumentAccessEx_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUPnPDeviceDocumentAccessEx(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDocument(pbstrDocument: CPointer<*>?): Int = checkHresult(abiIUPnPDeviceDocumentAccessEx_3(ptr, pbstrDocument))
    fun GetDocument(pbstrDocument: CValuesRef<*>?): Int = memScoped { GetDocument(pbstrDocument?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc4bc4050u, 0x6178u, 0x4bd1u, 0xa4b86398321f3247uL)
    }
}

interface IUPnPDeviceDocumentAccessExImpl {
    fun GetDocument(pbstrDocument: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc4bc4050u, 0x6178u, 0x4bd1u, 0xa4b86398321f3247uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc4bc4050u, 0x6178u, 0x4bd1u, 0xa4b86398321f3247uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceDocumentAccessExImpl).GetDocument(a0) } },
            ))
        }
    }
}

private fun abiIUPnPDeviceFinder_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIUPnPDeviceFinder_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIUPnPDeviceFinder_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUPnPDeviceFinder_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUPnPDeviceFinder_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IUPnPDeviceFinder(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun FindByType(bstrTypeURI: CPointer<*>?, dwFlags: UInt, pDevices: CPointer<*>?): Int = checkHresult(abiIUPnPDeviceFinder_7(ptr, bstrTypeURI, dwFlags, pDevices))
    fun FindByType(bstrTypeURI: CValuesRef<*>?, dwFlags: UInt, pDevices: CValuesRef<*>?): Int = memScoped { FindByType(bstrTypeURI?.getPointer(this), dwFlags, pDevices?.getPointer(this)) }
    fun CreateAsyncFind(bstrTypeURI: CPointer<*>?, dwFlags: UInt, punkDeviceFinderCallback: CPointer<*>?, plFindData: CPointer<*>?): Int = checkHresult(abiIUPnPDeviceFinder_8(ptr, bstrTypeURI, dwFlags, punkDeviceFinderCallback, plFindData))
    fun CreateAsyncFind(bstrTypeURI: CValuesRef<*>?, dwFlags: UInt, punkDeviceFinderCallback: CValuesRef<*>?, plFindData: CValuesRef<*>?): Int = memScoped { CreateAsyncFind(bstrTypeURI?.getPointer(this), dwFlags, punkDeviceFinderCallback?.getPointer(this), plFindData?.getPointer(this)) }
    fun StartAsyncFind(lFindData: Int): Int = checkHresult(abiIUPnPDeviceFinder_9(ptr, lFindData))
    fun CancelAsyncFind(lFindData: Int): Int = checkHresult(abiIUPnPDeviceFinder_10(ptr, lFindData))
    fun FindByUDN(bstrUDN: CPointer<*>?, pDevice: CPointer<*>?): Int = checkHresult(abiIUPnPDeviceFinder_11(ptr, bstrUDN, pDevice))
    fun FindByUDN(bstrUDN: CValuesRef<*>?, pDevice: CValuesRef<*>?): Int = memScoped { FindByUDN(bstrUDN?.getPointer(this), pDevice?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xadda3d55u, 0x6f72u, 0x4319u, 0xbff918600a539b10uL)
    }
}

interface IUPnPDeviceFinderImpl : windows.win32.system.com.IDispatchImpl {
    fun FindByType(bstrTypeURI: COpaquePointer?, dwFlags: UInt, pDevices: COpaquePointer?): Int
    fun CreateAsyncFind(bstrTypeURI: COpaquePointer?, dwFlags: UInt, punkDeviceFinderCallback: COpaquePointer?, plFindData: COpaquePointer?): Int
    fun StartAsyncFind(lFindData: Int): Int
    fun CancelAsyncFind(lFindData: Int): Int
    fun FindByUDN(bstrUDN: COpaquePointer?, pDevice: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xadda3d55u, 0x6f72u, 0x4319u, 0xbff918600a539b10uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xadda3d55u, 0x6f72u, 0x4319u, 0xbff918600a539b10uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceFinderImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceFinderImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceFinderImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceFinderImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceFinderImpl).FindByType(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceFinderImpl).CreateAsyncFind(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUPnPDeviceFinderImpl).StartAsyncFind(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUPnPDeviceFinderImpl).CancelAsyncFind(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceFinderImpl).FindByUDN(a0, a1) } },
            ))
        }
    }
}

private fun abiIUPnPDeviceFinderAddCallbackWithInterface_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

open class IUPnPDeviceFinderAddCallbackWithInterface(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun DeviceAddedWithInterface(lFindData: Int, pDevice: CPointer<*>?, pguidInterface: CPointer<*>?): Int = checkHresult(abiIUPnPDeviceFinderAddCallbackWithInterface_3(ptr, lFindData, pDevice, pguidInterface))
    fun DeviceAddedWithInterface(lFindData: Int, pDevice: CValuesRef<*>?, pguidInterface: CValuesRef<*>?): Int = memScoped { DeviceAddedWithInterface(lFindData, pDevice?.getPointer(this), pguidInterface?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x983dfc0bu, 0x1796u, 0x44dfu, 0x8975ca545b620ee5uL)
    }
}

interface IUPnPDeviceFinderAddCallbackWithInterfaceImpl {
    fun DeviceAddedWithInterface(lFindData: Int, pDevice: COpaquePointer?, pguidInterface: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x983dfc0bu, 0x1796u, 0x44dfu, 0x8975ca545b620ee5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x983dfc0bu, 0x1796u, 0x44dfu, 0x8975ca545b620ee5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceFinderAddCallbackWithInterfaceImpl).DeviceAddedWithInterface(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIUPnPDeviceFinderCallback_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUPnPDeviceFinderCallback_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUPnPDeviceFinderCallback_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IUPnPDeviceFinderCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun DeviceAdded(lFindData: Int, pDevice: CPointer<*>?): Int = checkHresult(abiIUPnPDeviceFinderCallback_3(ptr, lFindData, pDevice))
    fun DeviceAdded(lFindData: Int, pDevice: CValuesRef<*>?): Int = memScoped { DeviceAdded(lFindData, pDevice?.getPointer(this)) }
    fun DeviceRemoved(lFindData: Int, bstrUDN: CPointer<*>?): Int = checkHresult(abiIUPnPDeviceFinderCallback_4(ptr, lFindData, bstrUDN))
    fun DeviceRemoved(lFindData: Int, bstrUDN: CValuesRef<*>?): Int = memScoped { DeviceRemoved(lFindData, bstrUDN?.getPointer(this)) }
    fun SearchComplete(lFindData: Int): Int = checkHresult(abiIUPnPDeviceFinderCallback_5(ptr, lFindData))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x415a984au, 0x88b3u, 0x49f3u, 0x92af0508bedf0d6cuL)
    }
}

interface IUPnPDeviceFinderCallbackImpl {
    fun DeviceAdded(lFindData: Int, pDevice: COpaquePointer?): Int
    fun DeviceRemoved(lFindData: Int, bstrUDN: COpaquePointer?): Int
    fun SearchComplete(lFindData: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x415a984au, 0x88b3u, 0x49f3u, 0x92af0508bedf0d6cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x415a984au, 0x88b3u, 0x49f3u, 0x92af0508bedf0d6cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceFinderCallbackImpl).DeviceAdded(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceFinderCallbackImpl).DeviceRemoved(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUPnPDeviceFinderCallbackImpl).SearchComplete(a0) } },
            ))
        }
    }
}

private fun abiIUPnPDeviceProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUPnPDeviceProvider_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IUPnPDeviceProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Start(bstrInitString: CPointer<*>?): Int = checkHresult(abiIUPnPDeviceProvider_3(ptr, bstrInitString))
    fun Start(bstrInitString: CValuesRef<*>?): Int = memScoped { Start(bstrInitString?.getPointer(this)) }
    fun Stop(): Int = checkHresult(abiIUPnPDeviceProvider_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x204810b8u, 0x73b2u, 0x11d4u, 0xbf4200b0d0118b56uL)
    }
}

interface IUPnPDeviceProviderImpl {
    fun Start(bstrInitString: COpaquePointer?): Int
    fun Stop(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x204810b8u, 0x73b2u, 0x11d4u, 0xbf4200b0d0118b56uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x204810b8u, 0x73b2u, 0x11d4u, 0xbf4200b0d0118b56uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceProviderImpl).Start(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUPnPDeviceProviderImpl).Stop() } },
            ))
        }
    }
}

private fun abiIUPnPDevices_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUPnPDevices_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUPnPDevices_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IUPnPDevices(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiIUPnPDevices_7(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(ppunk: CPointer<*>?): Int = checkHresult(abiIUPnPDevices_8(ptr, ppunk))
    fun get__NewEnum(ppunk: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppunk?.getPointer(this)) }
    fun get_Item(bstrUDN: CPointer<*>?, ppDevice: CPointer<*>?): Int = checkHresult(abiIUPnPDevices_9(ptr, bstrUDN, ppDevice))
    fun get_Item(bstrUDN: CValuesRef<*>?, ppDevice: CValuesRef<*>?): Int = memScoped { get_Item(bstrUDN?.getPointer(this), ppDevice?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfdbc0c73u, 0xbda3u, 0x4c66u, 0xac4ff2d96fdad68cuL)
    }
}

interface IUPnPDevicesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(ppunk: COpaquePointer?): Int
    fun get_Item(bstrUDN: COpaquePointer?, ppDevice: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfdbc0c73u, 0xbda3u, 0x4c66u, 0xac4ff2d96fdad68cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfdbc0c73u, 0xbda3u, 0x4c66u, 0xac4ff2d96fdad68cuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPDevicesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUPnPDevicesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUPnPDevicesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUPnPDevicesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPDevicesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPDevicesImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUPnPDevicesImpl).get_Item(a0, a1) } },
            ))
        }
    }
}

private fun abiIUPnPEventSink_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIUPnPEventSink_4(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IUPnPEventSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnStateChanged(cChanges: UInt, rgdispidChanges: CPointer<*>?): Int = checkHresult(abiIUPnPEventSink_3(ptr, cChanges, rgdispidChanges))
    fun OnStateChanged(cChanges: UInt, rgdispidChanges: CValuesRef<*>?): Int = memScoped { OnStateChanged(cChanges, rgdispidChanges?.getPointer(this)) }
    fun OnStateChangedSafe(varsadispidChanges: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIUPnPEventSink_4(ptr, varsadispidChanges))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x204810b4u, 0x73b2u, 0x11d4u, 0xbf4200b0d0118b56uL)
    }
}

interface IUPnPEventSinkImpl {
    fun OnStateChanged(cChanges: UInt, rgdispidChanges: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x204810b4u, 0x73b2u, 0x11d4u, 0xbf4200b0d0118b56uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x204810b4u, 0x73b2u, 0x11d4u, 0xbf4200b0d0118b56uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IUPnPEventSinkImpl).OnStateChanged(a0, a1) } },
                null,
            ))
        }
    }
}

private fun abiIUPnPEventSource_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUPnPEventSource_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUPnPEventSource(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Advise(pesSubscriber: CPointer<*>?): Int = checkHresult(abiIUPnPEventSource_3(ptr, pesSubscriber))
    fun Advise(pesSubscriber: CValuesRef<*>?): Int = memScoped { Advise(pesSubscriber?.getPointer(this)) }
    fun Unadvise(pesSubscriber: CPointer<*>?): Int = checkHresult(abiIUPnPEventSource_4(ptr, pesSubscriber))
    fun Unadvise(pesSubscriber: CValuesRef<*>?): Int = memScoped { Unadvise(pesSubscriber?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x204810b5u, 0x73b2u, 0x11d4u, 0xbf4200b0d0118b56uL)
    }
}

interface IUPnPEventSourceImpl {
    fun Advise(pesSubscriber: COpaquePointer?): Int
    fun Unadvise(pesSubscriber: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x204810b5u, 0x73b2u, 0x11d4u, 0xbf4200b0d0118b56uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x204810b5u, 0x73b2u, 0x11d4u, 0xbf4200b0d0118b56uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPEventSourceImpl).Advise(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPEventSourceImpl).Unadvise(a0) } },
            ))
        }
    }
}

private fun abiIUPnPHttpHeaderControl_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUPnPHttpHeaderControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddRequestHeaders(bstrHttpHeaders: CPointer<*>?): Int = checkHresult(abiIUPnPHttpHeaderControl_3(ptr, bstrHttpHeaders))
    fun AddRequestHeaders(bstrHttpHeaders: CValuesRef<*>?): Int = memScoped { AddRequestHeaders(bstrHttpHeaders?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x405af4fu, 0x8b5cu, 0x447cu, 0x80f2b75984a31f3cuL)
    }
}

interface IUPnPHttpHeaderControlImpl {
    fun AddRequestHeaders(bstrHttpHeaders: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x405af4fu, 0x8b5cu, 0x447cu, 0x80f2b75984a31f3cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x405af4fu, 0x8b5cu, 0x447cu, 0x80f2b75984a31f3cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPHttpHeaderControlImpl).AddRequestHeaders(a0) } },
            ))
        }
    }
}

private fun abiIUPnPRegistrar_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: Int, a6: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5, address(a6))

private fun abiIUPnPRegistrar_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: Int, a5: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4, address(a5))

private fun abiIUPnPRegistrar_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIUPnPRegistrar_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIUPnPRegistrar_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIUPnPRegistrar_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUPnPRegistrar(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RegisterDevice(bstrXMLDesc: CPointer<*>?, bstrProgIDDeviceControlClass: CPointer<*>?, bstrInitString: CPointer<*>?, bstrContainerId: CPointer<*>?, bstrResourcePath: CPointer<*>?, nLifeTime: Int, pbstrDeviceIdentifier: CPointer<*>?): Int = checkHresult(abiIUPnPRegistrar_3(ptr, bstrXMLDesc, bstrProgIDDeviceControlClass, bstrInitString, bstrContainerId, bstrResourcePath, nLifeTime, pbstrDeviceIdentifier))
    fun RegisterDevice(bstrXMLDesc: CValuesRef<*>?, bstrProgIDDeviceControlClass: CValuesRef<*>?, bstrInitString: CValuesRef<*>?, bstrContainerId: CValuesRef<*>?, bstrResourcePath: CValuesRef<*>?, nLifeTime: Int, pbstrDeviceIdentifier: CValuesRef<*>?): Int = memScoped { RegisterDevice(bstrXMLDesc?.getPointer(this), bstrProgIDDeviceControlClass?.getPointer(this), bstrInitString?.getPointer(this), bstrContainerId?.getPointer(this), bstrResourcePath?.getPointer(this), nLifeTime, pbstrDeviceIdentifier?.getPointer(this)) }
    fun RegisterRunningDevice(bstrXMLDesc: CPointer<*>?, punkDeviceControl: CPointer<*>?, bstrInitString: CPointer<*>?, bstrResourcePath: CPointer<*>?, nLifeTime: Int, pbstrDeviceIdentifier: CPointer<*>?): Int = checkHresult(abiIUPnPRegistrar_4(ptr, bstrXMLDesc, punkDeviceControl, bstrInitString, bstrResourcePath, nLifeTime, pbstrDeviceIdentifier))
    fun RegisterRunningDevice(bstrXMLDesc: CValuesRef<*>?, punkDeviceControl: CValuesRef<*>?, bstrInitString: CValuesRef<*>?, bstrResourcePath: CValuesRef<*>?, nLifeTime: Int, pbstrDeviceIdentifier: CValuesRef<*>?): Int = memScoped { RegisterRunningDevice(bstrXMLDesc?.getPointer(this), punkDeviceControl?.getPointer(this), bstrInitString?.getPointer(this), bstrResourcePath?.getPointer(this), nLifeTime, pbstrDeviceIdentifier?.getPointer(this)) }
    fun RegisterDeviceProvider(bstrProviderName: CPointer<*>?, bstrProgIDProviderClass: CPointer<*>?, bstrInitString: CPointer<*>?, bstrContainerId: CPointer<*>?): Int = checkHresult(abiIUPnPRegistrar_5(ptr, bstrProviderName, bstrProgIDProviderClass, bstrInitString, bstrContainerId))
    fun RegisterDeviceProvider(bstrProviderName: CValuesRef<*>?, bstrProgIDProviderClass: CValuesRef<*>?, bstrInitString: CValuesRef<*>?, bstrContainerId: CValuesRef<*>?): Int = memScoped { RegisterDeviceProvider(bstrProviderName?.getPointer(this), bstrProgIDProviderClass?.getPointer(this), bstrInitString?.getPointer(this), bstrContainerId?.getPointer(this)) }
    fun GetUniqueDeviceName(bstrDeviceIdentifier: CPointer<*>?, bstrTemplateUDN: CPointer<*>?, pbstrUDN: CPointer<*>?): Int = checkHresult(abiIUPnPRegistrar_6(ptr, bstrDeviceIdentifier, bstrTemplateUDN, pbstrUDN))
    fun GetUniqueDeviceName(bstrDeviceIdentifier: CValuesRef<*>?, bstrTemplateUDN: CValuesRef<*>?, pbstrUDN: CValuesRef<*>?): Int = memScoped { GetUniqueDeviceName(bstrDeviceIdentifier?.getPointer(this), bstrTemplateUDN?.getPointer(this), pbstrUDN?.getPointer(this)) }
    fun UnregisterDevice(bstrDeviceIdentifier: CPointer<*>?, fPermanent: Int): Int = checkHresult(abiIUPnPRegistrar_7(ptr, bstrDeviceIdentifier, fPermanent))
    fun UnregisterDevice(bstrDeviceIdentifier: CValuesRef<*>?, fPermanent: Int): Int = memScoped { UnregisterDevice(bstrDeviceIdentifier?.getPointer(this), fPermanent) }
    fun UnregisterDeviceProvider(bstrProviderName: CPointer<*>?): Int = checkHresult(abiIUPnPRegistrar_8(ptr, bstrProviderName))
    fun UnregisterDeviceProvider(bstrProviderName: CValuesRef<*>?): Int = memScoped { UnregisterDeviceProvider(bstrProviderName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x204810b6u, 0x73b2u, 0x11d4u, 0xbf4200b0d0118b56uL)
    }
}

interface IUPnPRegistrarImpl {
    fun RegisterDevice(bstrXMLDesc: COpaquePointer?, bstrProgIDDeviceControlClass: COpaquePointer?, bstrInitString: COpaquePointer?, bstrContainerId: COpaquePointer?, bstrResourcePath: COpaquePointer?, nLifeTime: Int, pbstrDeviceIdentifier: COpaquePointer?): Int
    fun RegisterRunningDevice(bstrXMLDesc: COpaquePointer?, punkDeviceControl: COpaquePointer?, bstrInitString: COpaquePointer?, bstrResourcePath: COpaquePointer?, nLifeTime: Int, pbstrDeviceIdentifier: COpaquePointer?): Int
    fun RegisterDeviceProvider(bstrProviderName: COpaquePointer?, bstrProgIDProviderClass: COpaquePointer?, bstrInitString: COpaquePointer?, bstrContainerId: COpaquePointer?): Int
    fun GetUniqueDeviceName(bstrDeviceIdentifier: COpaquePointer?, bstrTemplateUDN: COpaquePointer?, pbstrUDN: COpaquePointer?): Int
    fun UnregisterDevice(bstrDeviceIdentifier: COpaquePointer?, fPermanent: Int): Int
    fun UnregisterDeviceProvider(bstrProviderName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x204810b6u, 0x73b2u, 0x11d4u, 0xbf4200b0d0118b56uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x204810b6u, 0x73b2u, 0x11d4u, 0xbf4200b0d0118b56uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: Int, a6: COpaquePointer? -> implemented(self) { (it as IUPnPRegistrarImpl).RegisterDevice(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IUPnPRegistrarImpl).RegisterRunningDevice(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUPnPRegistrarImpl).RegisterDeviceProvider(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUPnPRegistrarImpl).GetUniqueDeviceName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IUPnPRegistrarImpl).UnregisterDevice(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPRegistrarImpl).UnregisterDeviceProvider(a0) } },
            ))
        }
    }
}

private fun abiIUPnPRemoteEndpointInfo_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUPnPRemoteEndpointInfo_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUPnPRemoteEndpointInfo_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IUPnPRemoteEndpointInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDwordValue(bstrValueName: CPointer<*>?, pdwValue: CPointer<*>?): Int = checkHresult(abiIUPnPRemoteEndpointInfo_3(ptr, bstrValueName, pdwValue))
    fun GetDwordValue(bstrValueName: CValuesRef<*>?, pdwValue: CValuesRef<*>?): Int = memScoped { GetDwordValue(bstrValueName?.getPointer(this), pdwValue?.getPointer(this)) }
    fun GetStringValue(bstrValueName: CPointer<*>?, pbstrValue: CPointer<*>?): Int = checkHresult(abiIUPnPRemoteEndpointInfo_4(ptr, bstrValueName, pbstrValue))
    fun GetStringValue(bstrValueName: CValuesRef<*>?, pbstrValue: CValuesRef<*>?): Int = memScoped { GetStringValue(bstrValueName?.getPointer(this), pbstrValue?.getPointer(this)) }
    fun GetGuidValue(bstrValueName: CPointer<*>?, pguidValue: CPointer<*>?): Int = checkHresult(abiIUPnPRemoteEndpointInfo_5(ptr, bstrValueName, pguidValue))
    fun GetGuidValue(bstrValueName: CValuesRef<*>?, pguidValue: CValuesRef<*>?): Int = memScoped { GetGuidValue(bstrValueName?.getPointer(this), pguidValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc92eb863u, 0x269u, 0x4affu, 0x9c7275321bba2952uL)
    }
}

interface IUPnPRemoteEndpointInfoImpl {
    fun GetDwordValue(bstrValueName: COpaquePointer?, pdwValue: COpaquePointer?): Int
    fun GetStringValue(bstrValueName: COpaquePointer?, pbstrValue: COpaquePointer?): Int
    fun GetGuidValue(bstrValueName: COpaquePointer?, pguidValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc92eb863u, 0x269u, 0x4affu, 0x9c7275321bba2952uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc92eb863u, 0x269u, 0x4affu, 0x9c7275321bba2952uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUPnPRemoteEndpointInfoImpl).GetDwordValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUPnPRemoteEndpointInfoImpl).GetStringValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUPnPRemoteEndpointInfoImpl).GetGuidValue(a0, a1) } },
            ))
        }
    }
}

private fun abiIUPnPReregistrar_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), a6)

private fun abiIUPnPReregistrar_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5)

open class IUPnPReregistrar(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ReregisterDevice(bstrDeviceIdentifier: CPointer<*>?, bstrXMLDesc: CPointer<*>?, bstrProgIDDeviceControlClass: CPointer<*>?, bstrInitString: CPointer<*>?, bstrContainerId: CPointer<*>?, bstrResourcePath: CPointer<*>?, nLifeTime: Int): Int = checkHresult(abiIUPnPReregistrar_3(ptr, bstrDeviceIdentifier, bstrXMLDesc, bstrProgIDDeviceControlClass, bstrInitString, bstrContainerId, bstrResourcePath, nLifeTime))
    fun ReregisterDevice(bstrDeviceIdentifier: CValuesRef<*>?, bstrXMLDesc: CValuesRef<*>?, bstrProgIDDeviceControlClass: CValuesRef<*>?, bstrInitString: CValuesRef<*>?, bstrContainerId: CValuesRef<*>?, bstrResourcePath: CValuesRef<*>?, nLifeTime: Int): Int = memScoped { ReregisterDevice(bstrDeviceIdentifier?.getPointer(this), bstrXMLDesc?.getPointer(this), bstrProgIDDeviceControlClass?.getPointer(this), bstrInitString?.getPointer(this), bstrContainerId?.getPointer(this), bstrResourcePath?.getPointer(this), nLifeTime) }
    fun ReregisterRunningDevice(bstrDeviceIdentifier: CPointer<*>?, bstrXMLDesc: CPointer<*>?, punkDeviceControl: CPointer<*>?, bstrInitString: CPointer<*>?, bstrResourcePath: CPointer<*>?, nLifeTime: Int): Int = checkHresult(abiIUPnPReregistrar_4(ptr, bstrDeviceIdentifier, bstrXMLDesc, punkDeviceControl, bstrInitString, bstrResourcePath, nLifeTime))
    fun ReregisterRunningDevice(bstrDeviceIdentifier: CValuesRef<*>?, bstrXMLDesc: CValuesRef<*>?, punkDeviceControl: CValuesRef<*>?, bstrInitString: CValuesRef<*>?, bstrResourcePath: CValuesRef<*>?, nLifeTime: Int): Int = memScoped { ReregisterRunningDevice(bstrDeviceIdentifier?.getPointer(this), bstrXMLDesc?.getPointer(this), punkDeviceControl?.getPointer(this), bstrInitString?.getPointer(this), bstrResourcePath?.getPointer(this), nLifeTime) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x204810b7u, 0x73b2u, 0x11d4u, 0xbf4200b0d0118b56uL)
    }
}

interface IUPnPReregistrarImpl {
    fun ReregisterDevice(bstrDeviceIdentifier: COpaquePointer?, bstrXMLDesc: COpaquePointer?, bstrProgIDDeviceControlClass: COpaquePointer?, bstrInitString: COpaquePointer?, bstrContainerId: COpaquePointer?, bstrResourcePath: COpaquePointer?, nLifeTime: Int): Int
    fun ReregisterRunningDevice(bstrDeviceIdentifier: COpaquePointer?, bstrXMLDesc: COpaquePointer?, punkDeviceControl: COpaquePointer?, bstrInitString: COpaquePointer?, bstrResourcePath: COpaquePointer?, nLifeTime: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x204810b7u, 0x73b2u, 0x11d4u, 0xbf4200b0d0118b56uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x204810b7u, 0x73b2u, 0x11d4u, 0xbf4200b0d0118b56uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: Int -> implemented(self) { (it as IUPnPReregistrarImpl).ReregisterDevice(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: Int -> implemented(self) { (it as IUPnPReregistrarImpl).ReregisterRunningDevice(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIUPnPService_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUPnPService_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?, a3: CPointer<*>?): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2), address(a3)) }

private fun abiIUPnPService_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUPnPService_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUPnPService_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUPnPService_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUPnPService(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun QueryStateVariable(bstrVariableName: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiIUPnPService_7(ptr, bstrVariableName, pValue))
    fun QueryStateVariable(bstrVariableName: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { QueryStateVariable(bstrVariableName?.getPointer(this), pValue?.getPointer(this)) }
    fun InvokeAction(bstrActionName: CPointer<*>?, vInActionArgs: CValue<windows.win32.system.variant.VARIANT>, pvOutActionArgs: CPointer<*>?, pvRetVal: CPointer<*>?): Int = checkHresult(abiIUPnPService_8(ptr, bstrActionName, vInActionArgs, pvOutActionArgs, pvRetVal))
    fun InvokeAction(bstrActionName: CValuesRef<*>?, vInActionArgs: CValue<windows.win32.system.variant.VARIANT>, pvOutActionArgs: CValuesRef<*>?, pvRetVal: CValuesRef<*>?): Int = memScoped { InvokeAction(bstrActionName?.getPointer(this), vInActionArgs, pvOutActionArgs?.getPointer(this), pvRetVal?.getPointer(this)) }
    fun get_ServiceTypeIdentifier(pVal: CPointer<*>?): Int = checkHresult(abiIUPnPService_9(ptr, pVal))
    fun get_ServiceTypeIdentifier(pVal: CValuesRef<*>?): Int = memScoped { get_ServiceTypeIdentifier(pVal?.getPointer(this)) }
    fun AddCallback(pUnkCallback: CPointer<*>?): Int = checkHresult(abiIUPnPService_10(ptr, pUnkCallback))
    fun AddCallback(pUnkCallback: CValuesRef<*>?): Int = memScoped { AddCallback(pUnkCallback?.getPointer(this)) }
    fun get_Id(pbstrId: CPointer<*>?): Int = checkHresult(abiIUPnPService_11(ptr, pbstrId))
    fun get_Id(pbstrId: CValuesRef<*>?): Int = memScoped { get_Id(pbstrId?.getPointer(this)) }
    fun get_LastTransportStatus(plValue: CPointer<*>?): Int = checkHresult(abiIUPnPService_12(ptr, plValue))
    fun get_LastTransportStatus(plValue: CValuesRef<*>?): Int = memScoped { get_LastTransportStatus(plValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa295019cu, 0xdc65u, 0x47ddu, 0x90dc7fe918a1ab44uL)
    }
}

interface IUPnPServiceImpl : windows.win32.system.com.IDispatchImpl {
    fun QueryStateVariable(bstrVariableName: COpaquePointer?, pValue: COpaquePointer?): Int
    fun get_ServiceTypeIdentifier(pVal: COpaquePointer?): Int
    fun AddCallback(pUnkCallback: COpaquePointer?): Int
    fun get_Id(pbstrId: COpaquePointer?): Int
    fun get_LastTransportStatus(plValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa295019cu, 0xdc65u, 0x47ddu, 0x90dc7fe918a1ab44uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa295019cu, 0xdc65u, 0x47ddu, 0x90dc7fe918a1ab44uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPServiceImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUPnPServiceImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUPnPServiceImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUPnPServiceImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUPnPServiceImpl).QueryStateVariable(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPServiceImpl).get_ServiceTypeIdentifier(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPServiceImpl).AddCallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPServiceImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPServiceImpl).get_LastTransportStatus(a0) } },
            ))
        }
    }
}

private fun abiIUPnPServiceAsync_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?, a3: CPointer<*>?): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2), address(a3)) }

private fun abiIUPnPServiceAsync_4(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), address(a2))

private fun abiIUPnPServiceAsync_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIUPnPServiceAsync_6(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIUPnPServiceAsync_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIUPnPServiceAsync_8(self: COpaquePointer?, a0: ULong): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIUPnPServiceAsync_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUPnPServiceAsync_10(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIUPnPServiceAsync_11(self: COpaquePointer?, a0: ULong): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

open class IUPnPServiceAsync(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun BeginInvokeAction(bstrActionName: CPointer<*>?, vInActionArgs: CValue<windows.win32.system.variant.VARIANT>, pAsyncResult: CPointer<*>?, pullRequestID: CPointer<*>?): Int = checkHresult(abiIUPnPServiceAsync_3(ptr, bstrActionName, vInActionArgs, pAsyncResult, pullRequestID))
    fun BeginInvokeAction(bstrActionName: CValuesRef<*>?, vInActionArgs: CValue<windows.win32.system.variant.VARIANT>, pAsyncResult: CValuesRef<*>?, pullRequestID: CValuesRef<*>?): Int = memScoped { BeginInvokeAction(bstrActionName?.getPointer(this), vInActionArgs, pAsyncResult?.getPointer(this), pullRequestID?.getPointer(this)) }
    fun EndInvokeAction(ullRequestID: ULong, pvOutActionArgs: CPointer<*>?, pvRetVal: CPointer<*>?): Int = checkHresult(abiIUPnPServiceAsync_4(ptr, ullRequestID, pvOutActionArgs, pvRetVal))
    fun EndInvokeAction(ullRequestID: ULong, pvOutActionArgs: CValuesRef<*>?, pvRetVal: CValuesRef<*>?): Int = memScoped { EndInvokeAction(ullRequestID, pvOutActionArgs?.getPointer(this), pvRetVal?.getPointer(this)) }
    fun BeginQueryStateVariable(bstrVariableName: CPointer<*>?, pAsyncResult: CPointer<*>?, pullRequestID: CPointer<*>?): Int = checkHresult(abiIUPnPServiceAsync_5(ptr, bstrVariableName, pAsyncResult, pullRequestID))
    fun BeginQueryStateVariable(bstrVariableName: CValuesRef<*>?, pAsyncResult: CValuesRef<*>?, pullRequestID: CValuesRef<*>?): Int = memScoped { BeginQueryStateVariable(bstrVariableName?.getPointer(this), pAsyncResult?.getPointer(this), pullRequestID?.getPointer(this)) }
    fun EndQueryStateVariable(ullRequestID: ULong, pValue: CPointer<*>?): Int = checkHresult(abiIUPnPServiceAsync_6(ptr, ullRequestID, pValue))
    fun EndQueryStateVariable(ullRequestID: ULong, pValue: CValuesRef<*>?): Int = memScoped { EndQueryStateVariable(ullRequestID, pValue?.getPointer(this)) }
    fun BeginSubscribeToEvents(pUnkCallback: CPointer<*>?, pAsyncResult: CPointer<*>?, pullRequestID: CPointer<*>?): Int = checkHresult(abiIUPnPServiceAsync_7(ptr, pUnkCallback, pAsyncResult, pullRequestID))
    fun BeginSubscribeToEvents(pUnkCallback: CValuesRef<*>?, pAsyncResult: CValuesRef<*>?, pullRequestID: CValuesRef<*>?): Int = memScoped { BeginSubscribeToEvents(pUnkCallback?.getPointer(this), pAsyncResult?.getPointer(this), pullRequestID?.getPointer(this)) }
    fun EndSubscribeToEvents(ullRequestID: ULong): Int = checkHresult(abiIUPnPServiceAsync_8(ptr, ullRequestID))
    fun BeginSCPDDownload(pAsyncResult: CPointer<*>?, pullRequestID: CPointer<*>?): Int = checkHresult(abiIUPnPServiceAsync_9(ptr, pAsyncResult, pullRequestID))
    fun BeginSCPDDownload(pAsyncResult: CValuesRef<*>?, pullRequestID: CValuesRef<*>?): Int = memScoped { BeginSCPDDownload(pAsyncResult?.getPointer(this), pullRequestID?.getPointer(this)) }
    fun EndSCPDDownload(ullRequestID: ULong, pbstrSCPDDoc: CPointer<*>?): Int = checkHresult(abiIUPnPServiceAsync_10(ptr, ullRequestID, pbstrSCPDDoc))
    fun EndSCPDDownload(ullRequestID: ULong, pbstrSCPDDoc: CValuesRef<*>?): Int = memScoped { EndSCPDDownload(ullRequestID, pbstrSCPDDoc?.getPointer(this)) }
    fun CancelAsyncOperation(ullRequestID: ULong): Int = checkHresult(abiIUPnPServiceAsync_11(ptr, ullRequestID))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98bdaf5u, 0x5ec1u, 0x49e7u, 0xa260b3a11dd8680cuL)
    }
}

interface IUPnPServiceAsyncImpl {
    fun EndInvokeAction(ullRequestID: ULong, pvOutActionArgs: COpaquePointer?, pvRetVal: COpaquePointer?): Int
    fun BeginQueryStateVariable(bstrVariableName: COpaquePointer?, pAsyncResult: COpaquePointer?, pullRequestID: COpaquePointer?): Int
    fun EndQueryStateVariable(ullRequestID: ULong, pValue: COpaquePointer?): Int
    fun BeginSubscribeToEvents(pUnkCallback: COpaquePointer?, pAsyncResult: COpaquePointer?, pullRequestID: COpaquePointer?): Int
    fun EndSubscribeToEvents(ullRequestID: ULong): Int
    fun BeginSCPDDownload(pAsyncResult: COpaquePointer?, pullRequestID: COpaquePointer?): Int
    fun EndSCPDDownload(ullRequestID: ULong, pbstrSCPDDoc: COpaquePointer?): Int
    fun CancelAsyncOperation(ullRequestID: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98bdaf5u, 0x5ec1u, 0x49e7u, 0xa260b3a11dd8680cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x98bdaf5u, 0x5ec1u, 0x49e7u, 0xa260b3a11dd8680cuL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUPnPServiceAsyncImpl).EndInvokeAction(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUPnPServiceAsyncImpl).BeginQueryStateVariable(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as IUPnPServiceAsyncImpl).EndQueryStateVariable(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUPnPServiceAsyncImpl).BeginSubscribeToEvents(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IUPnPServiceAsyncImpl).EndSubscribeToEvents(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUPnPServiceAsyncImpl).BeginSCPDDownload(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as IUPnPServiceAsyncImpl).EndSCPDDownload(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IUPnPServiceAsyncImpl).CancelAsyncOperation(a0) } },
            ))
        }
    }
}

private fun abiIUPnPServiceCallback_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIUPnPServiceCallback_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUPnPServiceCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun StateVariableChanged(pus: CPointer<*>?, pcwszStateVarName: CPointer<*>?, vaValue: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIUPnPServiceCallback_3(ptr, pus, pcwszStateVarName, vaValue))
    fun StateVariableChanged(pus: CValuesRef<*>?, pcwszStateVarName: CValuesRef<*>?, vaValue: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { StateVariableChanged(pus?.getPointer(this), pcwszStateVarName?.getPointer(this), vaValue) }
    fun ServiceInstanceDied(pus: CPointer<*>?): Int = checkHresult(abiIUPnPServiceCallback_4(ptr, pus))
    fun ServiceInstanceDied(pus: CValuesRef<*>?): Int = memScoped { ServiceInstanceDied(pus?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x31fadca9u, 0xab73u, 0x464bu, 0xb67d5c1d0f83c8b8uL)
    }
}

interface IUPnPServiceCallbackImpl {
    fun ServiceInstanceDied(pus: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x31fadca9u, 0xab73u, 0x464bu, 0xb67d5c1d0f83c8b8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x31fadca9u, 0xab73u, 0x464bu, 0xb67d5c1d0f83c8b8uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPServiceCallbackImpl).ServiceInstanceDied(a0) } },
            ))
        }
    }
}

private fun abiIUPnPServiceDocumentAccess_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUPnPServiceDocumentAccess_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUPnPServiceDocumentAccess(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDocumentURL(pbstrDocUrl: CPointer<*>?): Int = checkHresult(abiIUPnPServiceDocumentAccess_3(ptr, pbstrDocUrl))
    fun GetDocumentURL(pbstrDocUrl: CValuesRef<*>?): Int = memScoped { GetDocumentURL(pbstrDocUrl?.getPointer(this)) }
    fun GetDocument(pbstrDoc: CPointer<*>?): Int = checkHresult(abiIUPnPServiceDocumentAccess_4(ptr, pbstrDoc))
    fun GetDocument(pbstrDoc: CValuesRef<*>?): Int = memScoped { GetDocument(pbstrDoc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x21905529u, 0xa5eu, 0x4589u, 0x825d7e6d87ea6998uL)
    }
}

interface IUPnPServiceDocumentAccessImpl {
    fun GetDocumentURL(pbstrDocUrl: COpaquePointer?): Int
    fun GetDocument(pbstrDoc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x21905529u, 0xa5eu, 0x4589u, 0x825d7e6d87ea6998uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x21905529u, 0xa5eu, 0x4589u, 0x825d7e6d87ea6998uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPServiceDocumentAccessImpl).GetDocumentURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPServiceDocumentAccessImpl).GetDocument(a0) } },
            ))
        }
    }
}

private fun abiIUPnPServiceEnumProperty_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IUPnPServiceEnumProperty(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetServiceEnumProperty(dwMask: UInt): Int = checkHresult(abiIUPnPServiceEnumProperty_3(ptr, dwMask))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38873b37u, 0x91bbu, 0x49f4u, 0xb2492e8efbb8a816uL)
    }
}

interface IUPnPServiceEnumPropertyImpl {
    fun SetServiceEnumProperty(dwMask: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38873b37u, 0x91bbu, 0x49f4u, 0xb2492e8efbb8a816uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x38873b37u, 0x91bbu, 0x49f4u, 0xb2492e8efbb8a816uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IUPnPServiceEnumPropertyImpl).SetServiceEnumProperty(a0) } },
            ))
        }
    }
}

private fun abiIUPnPServices_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUPnPServices_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUPnPServices_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IUPnPServices(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiIUPnPServices_7(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(ppunk: CPointer<*>?): Int = checkHresult(abiIUPnPServices_8(ptr, ppunk))
    fun get__NewEnum(ppunk: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppunk?.getPointer(this)) }
    fun get_Item(bstrServiceId: CPointer<*>?, ppService: CPointer<*>?): Int = checkHresult(abiIUPnPServices_9(ptr, bstrServiceId, ppService))
    fun get_Item(bstrServiceId: CValuesRef<*>?, ppService: CValuesRef<*>?): Int = memScoped { get_Item(bstrServiceId?.getPointer(this), ppService?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3f8c8e9eu, 0x9a7au, 0x4dc8u, 0xbc41ff31fa374956uL)
    }
}

interface IUPnPServicesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(ppunk: COpaquePointer?): Int
    fun get_Item(bstrServiceId: COpaquePointer?, ppService: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3f8c8e9eu, 0x9a7au, 0x4dc8u, 0xbc41ff31fa374956uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3f8c8e9eu, 0x9a7au, 0x4dc8u, 0xbc41ff31fa374956uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPServicesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUPnPServicesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUPnPServicesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUPnPServicesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPServicesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPServicesImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUPnPServicesImpl).get_Item(a0, a1) } },
            ))
        }
    }
}

typealias SW_DEVICE_CAPABILITIES = Int

const val SWDeviceCapabilitiesNone: Int = 0

const val SWDeviceCapabilitiesRemovable: Int = 1

const val SWDeviceCapabilitiesSilentInstall: Int = 2

const val SWDeviceCapabilitiesNoDisplayInUI: Int = 4

const val SWDeviceCapabilitiesDriverRequired: Int = 8

class SW_DEVICE_CREATE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pszInstanceId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszzHardwareIds: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pszzCompatibleIds: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pContainerId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var CapabilityFlags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var pszDeviceDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pszDeviceLocation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pSecurityDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

typealias SW_DEVICE_LIFETIME = Int

const val SWDeviceLifetimeHandle: Int = 0

const val SWDeviceLifetimeParentPresent: Int = 1

const val SWDeviceLifetimeMax: Int = 2

val UPnPDescriptionDocument: CValue<GUID> get() = guidOf(0x1d8a9b47u, 0x3a28u, 0x4ce2u, 0x8a4bbd34e45bceebuL)

val UPnPDescriptionDocumentEx: CValue<GUID> get() = guidOf(0x33fd0563u, 0xd81au, 0x4393u, 0x83cc0195b1da2f91uL)

val UPnPDevice: CValue<GUID> get() = guidOf(0xa32552c5u, 0xba61u, 0x457au, 0xb59aa2561e125e33uL)

val UPnPDeviceFinder: CValue<GUID> get() = guidOf(0xe2085f28u, 0xfeb7u, 0x404au, 0xb8e7e659bdeaaa02uL)

val UPnPDeviceFinderEx: CValue<GUID> get() = guidOf(0x181b54fcu, 0x380bu, 0x4a75u, 0xb3f14ac45e9605b0uL)

val UPnPDevices: CValue<GUID> get() = guidOf(0xb9e84ffdu, 0xad3cu, 0x40a4u, 0xb8350882ebcbaaa8uL)

val UPnPRegistrar: CValue<GUID> get() = guidOf(0x204810b9u, 0x73b2u, 0x11d4u, 0xbf4200b0d0118b56uL)

val UPnPRemoteEndpointInfo: CValue<GUID> get() = guidOf(0x2e5e84e9u, 0x4049u, 0x4244u, 0xb7282d24227157c7uL)

val UPnPService: CValue<GUID> get() = guidOf(0xc624ba95u, 0xfbcbu, 0x4409u, 0x8c038cceec533ef1uL)

val UPnPServices: CValue<GUID> get() = guidOf(0xc0bc4b4au, 0xa406u, 0x4efcu, 0x932fb8546b8100ccuL)

