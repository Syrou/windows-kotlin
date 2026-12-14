@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.networkmanagement.windowsfirewall

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(13)

const val NETCON_MAX_NAME_LEN: UInt = 0x100u

const val S_OBJECT_NO_LONGER_VALID: Int = 2

const val NETISO_GEID_FOR_WDAG: UInt = 0x1u

const val NETISO_GEID_FOR_NEUTRAL_AWARE: UInt = 0x2u

fun NcFreeNetconProperties(pProps: CPointer<*>?): Unit = proc(procs, 0, "Netshell.dll", "NcFreeNetconProperties").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pProps))

fun NcFreeNetconProperties(pProps: CValuesRef<*>?): Unit = memScoped { NcFreeNetconProperties(pProps?.getPointer(this)) }

fun NcIsValidConnectionName(pszwName: CPointer<*>?): Int = proc(procs, 1, "Netshell.dll", "NcIsValidConnectionName").toCPointer<CFunction<(Long) -> Int>>()!!(address(pszwName))

fun NcIsValidConnectionName(pszwName: CValuesRef<*>?): Int = memScoped { NcIsValidConnectionName(pszwName?.getPointer(this)) }

fun NetworkIsolationSetupAppContainerBinaries(applicationContainerSid: CPointer<*>?, packageFullName: CPointer<*>?, packageFolder: CPointer<*>?, displayName: CPointer<*>?, bBinariesFullyComputed: Int, binaries: CPointer<*>?, binariesCount: UInt): Int = proc(procs, 2, "api-ms-win-net-isolation-l1-1-0.dll", "NetworkIsolationSetupAppContainerBinaries").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(applicationContainerSid), address(packageFullName), address(packageFolder), address(displayName), bBinariesFullyComputed, address(binaries), binariesCount.toInt())

fun NetworkIsolationSetupAppContainerBinaries(applicationContainerSid: CValuesRef<*>?, packageFullName: CValuesRef<*>?, packageFolder: CValuesRef<*>?, displayName: CValuesRef<*>?, bBinariesFullyComputed: Int, binaries: CValuesRef<*>?, binariesCount: UInt): Int = memScoped { NetworkIsolationSetupAppContainerBinaries(applicationContainerSid?.getPointer(this), packageFullName?.getPointer(this), packageFolder?.getPointer(this), displayName?.getPointer(this), bBinariesFullyComputed, binaries?.getPointer(this), binariesCount) }

fun NetworkIsolationRegisterForAppContainerChanges(flags: UInt, callback: CPointer<*>?, context: CPointer<*>?, registrationObject: CPointer<*>?): UInt = proc(procs, 3, "api-ms-win-net-isolation-l1-1-0.dll", "NetworkIsolationRegisterForAppContainerChanges").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(flags.toInt(), address(callback), address(context), address(registrationObject)).toUInt()

fun NetworkIsolationRegisterForAppContainerChanges(flags: UInt, callback: CValuesRef<*>?, context: CValuesRef<*>?, registrationObject: CValuesRef<*>?): UInt = memScoped { NetworkIsolationRegisterForAppContainerChanges(flags, callback?.getPointer(this), context?.getPointer(this), registrationObject?.getPointer(this)) }

fun NetworkIsolationUnregisterForAppContainerChanges(registrationObject: CPointer<*>?): UInt = proc(procs, 4, "api-ms-win-net-isolation-l1-1-0.dll", "NetworkIsolationUnregisterForAppContainerChanges").toCPointer<CFunction<(Long) -> Int>>()!!(address(registrationObject)).toUInt()

fun NetworkIsolationUnregisterForAppContainerChanges(registrationObject: CValuesRef<*>?): UInt = memScoped { NetworkIsolationUnregisterForAppContainerChanges(registrationObject?.getPointer(this)) }

fun NetworkIsolationEnumerateAppContainerRules(newEnum: CPointer<*>?): Int = proc(procs, 5, "Firewallapi.dll", "NetworkIsolationEnumerateAppContainerRules").toCPointer<CFunction<(Long) -> Int>>()!!(address(newEnum))

fun NetworkIsolationEnumerateAppContainerRules(newEnum: CValuesRef<*>?): Int = memScoped { NetworkIsolationEnumerateAppContainerRules(newEnum?.getPointer(this)) }

fun NetworkIsolationFreeAppContainers(pPublicAppCs: CPointer<*>?): UInt = proc(procs, 6, "api-ms-win-net-isolation-l1-1-0.dll", "NetworkIsolationFreeAppContainers").toCPointer<CFunction<(Long) -> Int>>()!!(address(pPublicAppCs)).toUInt()

fun NetworkIsolationFreeAppContainers(pPublicAppCs: CValuesRef<*>?): UInt = memScoped { NetworkIsolationFreeAppContainers(pPublicAppCs?.getPointer(this)) }

fun NetworkIsolationEnumAppContainers(Flags: UInt, pdwNumPublicAppCs: CPointer<*>?, ppPublicAppCs: CPointer<*>?): UInt = proc(procs, 7, "api-ms-win-net-isolation-l1-1-0.dll", "NetworkIsolationEnumAppContainers").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(Flags.toInt(), address(pdwNumPublicAppCs), address(ppPublicAppCs)).toUInt()

fun NetworkIsolationEnumAppContainers(Flags: UInt, pdwNumPublicAppCs: CValuesRef<*>?, ppPublicAppCs: CValuesRef<*>?): UInt = memScoped { NetworkIsolationEnumAppContainers(Flags, pdwNumPublicAppCs?.getPointer(this), ppPublicAppCs?.getPointer(this)) }

fun NetworkIsolationGetAppContainerConfig(pdwNumPublicAppCs: CPointer<*>?, appContainerSids: CPointer<*>?): UInt = proc(procs, 8, "api-ms-win-net-isolation-l1-1-0.dll", "NetworkIsolationGetAppContainerConfig").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pdwNumPublicAppCs), address(appContainerSids)).toUInt()

fun NetworkIsolationGetAppContainerConfig(pdwNumPublicAppCs: CValuesRef<*>?, appContainerSids: CValuesRef<*>?): UInt = memScoped { NetworkIsolationGetAppContainerConfig(pdwNumPublicAppCs?.getPointer(this), appContainerSids?.getPointer(this)) }

fun NetworkIsolationSetAppContainerConfig(dwNumPublicAppCs: UInt, appContainerSids: CPointer<*>?): UInt = proc(procs, 9, "api-ms-win-net-isolation-l1-1-0.dll", "NetworkIsolationSetAppContainerConfig").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwNumPublicAppCs.toInt(), address(appContainerSids)).toUInt()

fun NetworkIsolationSetAppContainerConfig(dwNumPublicAppCs: UInt, appContainerSids: CValuesRef<*>?): UInt = memScoped { NetworkIsolationSetAppContainerConfig(dwNumPublicAppCs, appContainerSids?.getPointer(this)) }

fun NetworkIsolationDiagnoseConnectFailureAndGetInfo(wszServerName: CPointer<*>?, netIsoError: CPointer<*>?): UInt = proc(procs, 10, "api-ms-win-net-isolation-l1-1-0.dll", "NetworkIsolationDiagnoseConnectFailureAndGetInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(wszServerName), address(netIsoError)).toUInt()

fun NetworkIsolationDiagnoseConnectFailureAndGetInfo(wszServerName: CValuesRef<*>?, netIsoError: CValuesRef<*>?): UInt = memScoped { NetworkIsolationDiagnoseConnectFailureAndGetInfo(wszServerName?.getPointer(this), netIsoError?.getPointer(this)) }

fun NetworkIsolationGetEnterpriseIdAsync(wszServerName: CPointer<*>?, dwFlags: UInt, context: CPointer<*>?, callback: CPointer<*>?, hOperation: CPointer<*>?): UInt = proc(procs, 11, "Firewallapi.dll", "NetworkIsolationGetEnterpriseIdAsync").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(wszServerName), dwFlags.toInt(), address(context), address(callback), address(hOperation)).toUInt()

fun NetworkIsolationGetEnterpriseIdAsync(wszServerName: CValuesRef<*>?, dwFlags: UInt, context: CValuesRef<*>?, callback: CValuesRef<*>?, hOperation: CValuesRef<*>?): UInt = memScoped { NetworkIsolationGetEnterpriseIdAsync(wszServerName?.getPointer(this), dwFlags, context?.getPointer(this), callback?.getPointer(this), hOperation?.getPointer(this)) }

fun NetworkIsolationGetEnterpriseIdClose(hOperation: CPointer<*>?, bWaitForOperation: Int): UInt = proc(procs, 12, "Firewallapi.dll", "NetworkIsolationGetEnterpriseIdClose").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hOperation), bWaitForOperation).toUInt()

fun NetworkIsolationGetEnterpriseIdClose(hOperation: CValuesRef<*>?, bWaitForOperation: Int): UInt = memScoped { NetworkIsolationGetEnterpriseIdClose(hOperation?.getPointer(this), bWaitForOperation) }

class FW_DYNAMIC_KEYWORD_ADDRESS0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val id: GUID get() = memberAt(0L)
    var keyword: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var flags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var addresses: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class FW_DYNAMIC_KEYWORD_ADDRESS_DATA0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val dynamicKeywordAddress: FW_DYNAMIC_KEYWORD_ADDRESS0 get() = memberAt(0L)
    var next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var schemaVersion: UShort
        get() = memberAt<UShortVar>(48L).value
        set(value) {
            memberAt<UShortVar>(48L).value = value
        }
    var originType: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
}

typealias FW_DYNAMIC_KEYWORD_ADDRESS_ENUM_FLAGS = Int

const val FW_DYNAMIC_KEYWORD_ADDRESS_ENUM_FLAGS_AUTO_RESOLVE: Int = 1

const val FW_DYNAMIC_KEYWORD_ADDRESS_ENUM_FLAGS_NON_AUTO_RESOLVE: Int = 2

const val FW_DYNAMIC_KEYWORD_ADDRESS_ENUM_FLAGS_ALL: Int = 3

typealias FW_DYNAMIC_KEYWORD_ADDRESS_FLAGS = Int

const val FW_DYNAMIC_KEYWORD_ADDRESS_FLAGS_AUTO_RESOLVE: Int = 1

typealias FW_DYNAMIC_KEYWORD_ORIGIN_TYPE = Int

const val FW_DYNAMIC_KEYWORD_ORIGIN_INVALID: Int = 0

const val FW_DYNAMIC_KEYWORD_ORIGIN_LOCAL: Int = 1

const val FW_DYNAMIC_KEYWORD_ORIGIN_MDM: Int = 2

typealias ICS_TARGETTYPE = Int

const val ICSTT_NAME: Int = 0

const val ICSTT_IPADDRESS: Int = 1

private fun abiIDynamicPortMapping_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDynamicPortMapping_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDynamicPortMapping_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDynamicPortMapping_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDynamicPortMapping_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDynamicPortMapping_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDynamicPortMapping_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDynamicPortMapping_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDynamicPortMapping_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDynamicPortMapping_16(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDynamicPortMapping_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDynamicPortMapping_18(self: COpaquePointer?, a0: Short): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDynamicPortMapping_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDynamicPortMapping_20(self: COpaquePointer?, a0: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IDynamicPortMapping(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_ExternalIPAddress(pVal: CPointer<*>?): Int = checkHresult(abiIDynamicPortMapping_7(ptr, pVal))
    fun get_ExternalIPAddress(pVal: CValuesRef<*>?): Int = memScoped { get_ExternalIPAddress(pVal?.getPointer(this)) }
    fun get_RemoteHost(pVal: CPointer<*>?): Int = checkHresult(abiIDynamicPortMapping_8(ptr, pVal))
    fun get_RemoteHost(pVal: CValuesRef<*>?): Int = memScoped { get_RemoteHost(pVal?.getPointer(this)) }
    fun get_ExternalPort(pVal: CPointer<*>?): Int = checkHresult(abiIDynamicPortMapping_9(ptr, pVal))
    fun get_ExternalPort(pVal: CValuesRef<*>?): Int = memScoped { get_ExternalPort(pVal?.getPointer(this)) }
    fun get_Protocol(pVal: CPointer<*>?): Int = checkHresult(abiIDynamicPortMapping_10(ptr, pVal))
    fun get_Protocol(pVal: CValuesRef<*>?): Int = memScoped { get_Protocol(pVal?.getPointer(this)) }
    fun get_InternalPort(pVal: CPointer<*>?): Int = checkHresult(abiIDynamicPortMapping_11(ptr, pVal))
    fun get_InternalPort(pVal: CValuesRef<*>?): Int = memScoped { get_InternalPort(pVal?.getPointer(this)) }
    fun get_InternalClient(pVal: CPointer<*>?): Int = checkHresult(abiIDynamicPortMapping_12(ptr, pVal))
    fun get_InternalClient(pVal: CValuesRef<*>?): Int = memScoped { get_InternalClient(pVal?.getPointer(this)) }
    fun get_Enabled(pVal: CPointer<*>?): Int = checkHresult(abiIDynamicPortMapping_13(ptr, pVal))
    fun get_Enabled(pVal: CValuesRef<*>?): Int = memScoped { get_Enabled(pVal?.getPointer(this)) }
    fun get_Description(pVal: CPointer<*>?): Int = checkHresult(abiIDynamicPortMapping_14(ptr, pVal))
    fun get_Description(pVal: CValuesRef<*>?): Int = memScoped { get_Description(pVal?.getPointer(this)) }
    fun get_LeaseDuration(pVal: CPointer<*>?): Int = checkHresult(abiIDynamicPortMapping_15(ptr, pVal))
    fun get_LeaseDuration(pVal: CValuesRef<*>?): Int = memScoped { get_LeaseDuration(pVal?.getPointer(this)) }
    fun RenewLease(lLeaseDurationDesired: Int, pLeaseDurationReturned: CPointer<*>?): Int = checkHresult(abiIDynamicPortMapping_16(ptr, lLeaseDurationDesired, pLeaseDurationReturned))
    fun RenewLease(lLeaseDurationDesired: Int, pLeaseDurationReturned: CValuesRef<*>?): Int = memScoped { RenewLease(lLeaseDurationDesired, pLeaseDurationReturned?.getPointer(this)) }
    fun EditInternalClient(bstrInternalClient: CPointer<*>?): Int = checkHresult(abiIDynamicPortMapping_17(ptr, bstrInternalClient))
    fun EditInternalClient(bstrInternalClient: CValuesRef<*>?): Int = memScoped { EditInternalClient(bstrInternalClient?.getPointer(this)) }
    fun Enable(vb: Short): Int = checkHresult(abiIDynamicPortMapping_18(ptr, vb))
    fun EditDescription(bstrDescription: CPointer<*>?): Int = checkHresult(abiIDynamicPortMapping_19(ptr, bstrDescription))
    fun EditDescription(bstrDescription: CValuesRef<*>?): Int = memScoped { EditDescription(bstrDescription?.getPointer(this)) }
    fun EditInternalPort(lInternalPort: Int): Int = checkHresult(abiIDynamicPortMapping_20(ptr, lInternalPort))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4fc80282u, 0x23b6u, 0x4378u, 0x9a27cd8f17c9400cuL)
    }
}

interface IDynamicPortMappingImpl : windows.win32.system.com.IDispatchImpl {
    fun get_ExternalIPAddress(pVal: COpaquePointer?): Int
    fun get_RemoteHost(pVal: COpaquePointer?): Int
    fun get_ExternalPort(pVal: COpaquePointer?): Int
    fun get_Protocol(pVal: COpaquePointer?): Int
    fun get_InternalPort(pVal: COpaquePointer?): Int
    fun get_InternalClient(pVal: COpaquePointer?): Int
    fun get_Enabled(pVal: COpaquePointer?): Int
    fun get_Description(pVal: COpaquePointer?): Int
    fun get_LeaseDuration(pVal: COpaquePointer?): Int
    fun RenewLease(lLeaseDurationDesired: Int, pLeaseDurationReturned: COpaquePointer?): Int
    fun EditInternalClient(bstrInternalClient: COpaquePointer?): Int
    fun Enable(vb: Short): Int
    fun EditDescription(bstrDescription: COpaquePointer?): Int
    fun EditInternalPort(lInternalPort: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4fc80282u, 0x23b6u, 0x4378u, 0x9a27cd8f17c9400cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4fc80282u, 0x23b6u, 0x4378u, 0x9a27cd8f17c9400cuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDynamicPortMappingImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDynamicPortMappingImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDynamicPortMappingImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDynamicPortMappingImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDynamicPortMappingImpl).get_ExternalIPAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDynamicPortMappingImpl).get_RemoteHost(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDynamicPortMappingImpl).get_ExternalPort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDynamicPortMappingImpl).get_Protocol(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDynamicPortMappingImpl).get_InternalPort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDynamicPortMappingImpl).get_InternalClient(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDynamicPortMappingImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDynamicPortMappingImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDynamicPortMappingImpl).get_LeaseDuration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDynamicPortMappingImpl).RenewLease(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDynamicPortMappingImpl).EditInternalClient(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IDynamicPortMappingImpl).Enable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDynamicPortMappingImpl).EditDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDynamicPortMappingImpl).EditInternalPort(a0) } },
            ))
        }
    }
}

private fun abiIDynamicPortMappingCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDynamicPortMappingCollection_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIDynamicPortMappingCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDynamicPortMappingCollection_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIDynamicPortMappingCollection_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: Short, a6: CPointer<*>?, a7: Int, a8: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3, address(a4), a5.toInt(), address(a6), a7, address(a8))

open class IDynamicPortMappingCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(pVal: CPointer<*>?): Int = checkHresult(abiIDynamicPortMappingCollection_7(ptr, pVal))
    fun get__NewEnum(pVal: CValuesRef<*>?): Int = memScoped { get__NewEnum(pVal?.getPointer(this)) }
    fun get_Item(bstrRemoteHost: CPointer<*>?, lExternalPort: Int, bstrProtocol: CPointer<*>?, ppDPM: CPointer<*>?): Int = checkHresult(abiIDynamicPortMappingCollection_8(ptr, bstrRemoteHost, lExternalPort, bstrProtocol, ppDPM))
    fun get_Item(bstrRemoteHost: CValuesRef<*>?, lExternalPort: Int, bstrProtocol: CValuesRef<*>?, ppDPM: CValuesRef<*>?): Int = memScoped { get_Item(bstrRemoteHost?.getPointer(this), lExternalPort, bstrProtocol?.getPointer(this), ppDPM?.getPointer(this)) }
    fun get_Count(pVal: CPointer<*>?): Int = checkHresult(abiIDynamicPortMappingCollection_9(ptr, pVal))
    fun get_Count(pVal: CValuesRef<*>?): Int = memScoped { get_Count(pVal?.getPointer(this)) }
    fun Remove(bstrRemoteHost: CPointer<*>?, lExternalPort: Int, bstrProtocol: CPointer<*>?): Int = checkHresult(abiIDynamicPortMappingCollection_10(ptr, bstrRemoteHost, lExternalPort, bstrProtocol))
    fun Remove(bstrRemoteHost: CValuesRef<*>?, lExternalPort: Int, bstrProtocol: CValuesRef<*>?): Int = memScoped { Remove(bstrRemoteHost?.getPointer(this), lExternalPort, bstrProtocol?.getPointer(this)) }
    fun Add(bstrRemoteHost: CPointer<*>?, lExternalPort: Int, bstrProtocol: CPointer<*>?, lInternalPort: Int, bstrInternalClient: CPointer<*>?, bEnabled: Short, bstrDescription: CPointer<*>?, lLeaseDuration: Int, ppDPM: CPointer<*>?): Int = checkHresult(abiIDynamicPortMappingCollection_11(ptr, bstrRemoteHost, lExternalPort, bstrProtocol, lInternalPort, bstrInternalClient, bEnabled, bstrDescription, lLeaseDuration, ppDPM))
    fun Add(bstrRemoteHost: CValuesRef<*>?, lExternalPort: Int, bstrProtocol: CValuesRef<*>?, lInternalPort: Int, bstrInternalClient: CValuesRef<*>?, bEnabled: Short, bstrDescription: CValuesRef<*>?, lLeaseDuration: Int, ppDPM: CValuesRef<*>?): Int = memScoped { Add(bstrRemoteHost?.getPointer(this), lExternalPort, bstrProtocol?.getPointer(this), lInternalPort, bstrInternalClient?.getPointer(this), bEnabled, bstrDescription?.getPointer(this), lLeaseDuration, ppDPM?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb60de00fu, 0x156eu, 0x4e8du, 0x9ec13a2342c10899uL)
    }
}

interface IDynamicPortMappingCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(pVal: COpaquePointer?): Int
    fun get_Item(bstrRemoteHost: COpaquePointer?, lExternalPort: Int, bstrProtocol: COpaquePointer?, ppDPM: COpaquePointer?): Int
    fun get_Count(pVal: COpaquePointer?): Int
    fun Remove(bstrRemoteHost: COpaquePointer?, lExternalPort: Int, bstrProtocol: COpaquePointer?): Int
    fun Add(bstrRemoteHost: COpaquePointer?, lExternalPort: Int, bstrProtocol: COpaquePointer?, lInternalPort: Int, bstrInternalClient: COpaquePointer?, bEnabled: Short, bstrDescription: COpaquePointer?, lLeaseDuration: Int, ppDPM: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb60de00fu, 0x156eu, 0x4e8du, 0x9ec13a2342c10899uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb60de00fu, 0x156eu, 0x4e8du, 0x9ec13a2342c10899uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDynamicPortMappingCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDynamicPortMappingCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDynamicPortMappingCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDynamicPortMappingCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDynamicPortMappingCollectionImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDynamicPortMappingCollectionImpl).get_Item(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDynamicPortMappingCollectionImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IDynamicPortMappingCollectionImpl).Remove(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: Short, a6: COpaquePointer?, a7: Int, a8: COpaquePointer? -> implemented(self) { (it as IDynamicPortMappingCollectionImpl).Add(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
            ))
        }
    }
}

private fun abiIEnumNetConnection_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumNetConnection_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumNetConnection_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumNetConnection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumNetConnection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumNetConnection_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumNetConnection_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumNetConnection_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIEnumNetConnection_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc08956a0u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL)
    }
}

interface IEnumNetConnectionImpl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc08956a0u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc08956a0u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumNetConnectionImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumNetConnectionImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumNetConnectionImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumNetConnectionImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumNetSharingEveryConnection_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumNetSharingEveryConnection_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumNetSharingEveryConnection_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumNetSharingEveryConnection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumNetSharingEveryConnection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgVar: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumNetSharingEveryConnection_3(ptr, celt, rgVar, pceltFetched))
    fun Next(celt: UInt, rgVar: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgVar?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumNetSharingEveryConnection_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumNetSharingEveryConnection_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIEnumNetSharingEveryConnection_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc08956b8u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL)
    }
}

interface IEnumNetSharingEveryConnectionImpl {
    fun Next(celt: UInt, rgVar: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc08956b8u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc08956b8u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumNetSharingEveryConnectionImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumNetSharingEveryConnectionImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumNetSharingEveryConnectionImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumNetSharingEveryConnectionImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumNetSharingPortMapping_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumNetSharingPortMapping_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumNetSharingPortMapping_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumNetSharingPortMapping_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumNetSharingPortMapping(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgVar: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumNetSharingPortMapping_3(ptr, celt, rgVar, pceltFetched))
    fun Next(celt: UInt, rgVar: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgVar?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumNetSharingPortMapping_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumNetSharingPortMapping_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIEnumNetSharingPortMapping_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc08956b0u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL)
    }
}

interface IEnumNetSharingPortMappingImpl {
    fun Next(celt: UInt, rgVar: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc08956b0u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc08956b0u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumNetSharingPortMappingImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumNetSharingPortMappingImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumNetSharingPortMappingImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumNetSharingPortMappingImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumNetSharingPrivateConnection_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumNetSharingPrivateConnection_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumNetSharingPrivateConnection_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumNetSharingPrivateConnection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumNetSharingPrivateConnection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgVar: CPointer<*>?, pCeltFetched: CPointer<*>?): Int = checkHresult(abiIEnumNetSharingPrivateConnection_3(ptr, celt, rgVar, pCeltFetched))
    fun Next(celt: UInt, rgVar: CValuesRef<*>?, pCeltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgVar?.getPointer(this), pCeltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumNetSharingPrivateConnection_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumNetSharingPrivateConnection_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIEnumNetSharingPrivateConnection_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc08956b5u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL)
    }
}

interface IEnumNetSharingPrivateConnectionImpl {
    fun Next(celt: UInt, rgVar: COpaquePointer?, pCeltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc08956b5u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc08956b5u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumNetSharingPrivateConnectionImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumNetSharingPrivateConnectionImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumNetSharingPrivateConnectionImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumNetSharingPrivateConnectionImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumNetSharingPublicConnection_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumNetSharingPublicConnection_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumNetSharingPublicConnection_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumNetSharingPublicConnection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumNetSharingPublicConnection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgVar: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumNetSharingPublicConnection_3(ptr, celt, rgVar, pceltFetched))
    fun Next(celt: UInt, rgVar: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgVar?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumNetSharingPublicConnection_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumNetSharingPublicConnection_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIEnumNetSharingPublicConnection_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc08956b4u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL)
    }
}

interface IEnumNetSharingPublicConnectionImpl {
    fun Next(celt: UInt, rgVar: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc08956b4u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc08956b4u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumNetSharingPublicConnectionImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumNetSharingPublicConnectionImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumNetSharingPublicConnectionImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumNetSharingPublicConnectionImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiINATEventManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINATEventManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class INATEventManager(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun put_ExternalIPAddressCallback(pUnk: CPointer<*>?): Int = checkHresult(abiINATEventManager_7(ptr, pUnk))
    fun put_ExternalIPAddressCallback(pUnk: CValuesRef<*>?): Int = memScoped { put_ExternalIPAddressCallback(pUnk?.getPointer(this)) }
    fun put_NumberOfEntriesCallback(pUnk: CPointer<*>?): Int = checkHresult(abiINATEventManager_8(ptr, pUnk))
    fun put_NumberOfEntriesCallback(pUnk: CValuesRef<*>?): Int = memScoped { put_NumberOfEntriesCallback(pUnk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x624bd588u, 0x9060u, 0x4109u, 0xb0b01adbbcac32dfuL)
    }
}

interface INATEventManagerImpl : windows.win32.system.com.IDispatchImpl {
    fun put_ExternalIPAddressCallback(pUnk: COpaquePointer?): Int
    fun put_NumberOfEntriesCallback(pUnk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x624bd588u, 0x9060u, 0x4109u, 0xb0b01adbbcac32dfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x624bd588u, 0x9060u, 0x4109u, 0xb0b01adbbcac32dfuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INATEventManagerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INATEventManagerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INATEventManagerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INATEventManagerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INATEventManagerImpl).put_ExternalIPAddressCallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INATEventManagerImpl).put_NumberOfEntriesCallback(a0) } },
            ))
        }
    }
}

private fun abiINATExternalIPAddressCallback_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class INATExternalIPAddressCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun NewExternalIPAddress(bstrNewExternalIPAddress: CPointer<*>?): Int = checkHresult(abiINATExternalIPAddressCallback_3(ptr, bstrNewExternalIPAddress))
    fun NewExternalIPAddress(bstrNewExternalIPAddress: CValuesRef<*>?): Int = memScoped { NewExternalIPAddress(bstrNewExternalIPAddress?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c416740u, 0xa34eu, 0x446fu, 0xba06abd04c3149aeuL)
    }
}

interface INATExternalIPAddressCallbackImpl {
    fun NewExternalIPAddress(bstrNewExternalIPAddress: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c416740u, 0xa34eu, 0x446fu, 0xba06abd04c3149aeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9c416740u, 0xa34eu, 0x446fu, 0xba06abd04c3149aeuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INATExternalIPAddressCallbackImpl).NewExternalIPAddress(a0) } },
            ))
        }
    }
}

private fun abiINATNumberOfEntriesCallback_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class INATNumberOfEntriesCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun NewNumberOfEntries(lNewNumberOfEntries: Int): Int = checkHresult(abiINATNumberOfEntriesCallback_3(ptr, lNewNumberOfEntries))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc83a0a74u, 0x91eeu, 0x41b6u, 0xb67a67e0f00bbd78uL)
    }
}

interface INATNumberOfEntriesCallbackImpl {
    fun NewNumberOfEntries(lNewNumberOfEntries: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc83a0a74u, 0x91eeu, 0x41b6u, 0xb67a67e0f00bbd78uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc83a0a74u, 0x91eeu, 0x41b6u, 0xb67a67e0f00bbd78uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as INATNumberOfEntriesCallbackImpl).NewNumberOfEntries(a0) } },
            ))
        }
    }
}

class INET_FIREWALL_AC_BINARIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var binaries: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class INET_FIREWALL_AC_CAPABILITIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var capabilities: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class INET_FIREWALL_AC_CHANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        val capabilities: INET_FIREWALL_AC_CAPABILITIES get() = memberAt(0L)
        val binaries: INET_FIREWALL_AC_BINARIES get() = memberAt(0L)
    }

    var changeType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var createType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var appContainerSid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var userSid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var displayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(32L)
}

typealias INET_FIREWALL_AC_CHANGE_TYPE = Int

const val INET_FIREWALL_AC_CHANGE_INVALID: Int = 0

const val INET_FIREWALL_AC_CHANGE_CREATE: Int = 1

const val INET_FIREWALL_AC_CHANGE_DELETE: Int = 2

const val INET_FIREWALL_AC_CHANGE_MAX: Int = 3

typealias INET_FIREWALL_AC_CREATION_TYPE = Int

const val INET_FIREWALL_AC_NONE: Int = 0

const val INET_FIREWALL_AC_PACKAGE_ID_ONLY: Int = 1

const val INET_FIREWALL_AC_BINARY: Int = 2

const val INET_FIREWALL_AC_MAX: Int = 4

class INET_FIREWALL_APP_CONTAINER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var appContainerSid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var userSid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var appContainerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var displayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var description: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val capabilities: INET_FIREWALL_AC_CAPABILITIES get() = memberAt(40L)
    val binaries: INET_FIREWALL_AC_BINARIES get() = memberAt(56L)
    var workingDirectory: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var packageFullName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

private fun abiINetConnection_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiINetConnection_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiINetConnection_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiINetConnection_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINetConnection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetConnection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetConnection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class INetConnection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Connect(): Int = checkHresult(abiINetConnection_3(ptr))
    fun Disconnect(): Int = checkHresult(abiINetConnection_4(ptr))
    fun Delete(): Int = checkHresult(abiINetConnection_5(ptr))
    fun Duplicate(pszwDuplicateName: CPointer<*>?, ppCon: CPointer<*>?): Int = checkHresult(abiINetConnection_6(ptr, pszwDuplicateName, ppCon))
    fun Duplicate(pszwDuplicateName: CValuesRef<*>?, ppCon: CValuesRef<*>?): Int = memScoped { Duplicate(pszwDuplicateName?.getPointer(this), ppCon?.getPointer(this)) }
    fun GetProperties(ppProps: CPointer<*>?): Int = checkHresult(abiINetConnection_7(ptr, ppProps))
    fun GetProperties(ppProps: CValuesRef<*>?): Int = memScoped { GetProperties(ppProps?.getPointer(this)) }
    fun GetUiObjectClassId(pclsid: CPointer<*>?): Int = checkHresult(abiINetConnection_8(ptr, pclsid))
    fun GetUiObjectClassId(pclsid: CValuesRef<*>?): Int = memScoped { GetUiObjectClassId(pclsid?.getPointer(this)) }
    fun Rename(pszwNewName: CPointer<*>?): Int = checkHresult(abiINetConnection_9(ptr, pszwNewName))
    fun Rename(pszwNewName: CValuesRef<*>?): Int = memScoped { Rename(pszwNewName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc08956a1u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL)
    }
}

interface INetConnectionImpl {
    fun Connect(): Int
    fun Disconnect(): Int
    fun Delete(): Int
    fun Duplicate(pszwDuplicateName: COpaquePointer?, ppCon: COpaquePointer?): Int
    fun GetProperties(ppProps: COpaquePointer?): Int
    fun GetUiObjectClassId(pclsid: COpaquePointer?): Int
    fun Rename(pszwNewName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc08956a1u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc08956a1u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as INetConnectionImpl).Connect() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as INetConnectionImpl).Disconnect() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as INetConnectionImpl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as INetConnectionImpl).Duplicate(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetConnectionImpl).GetProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetConnectionImpl).GetUiObjectClassId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetConnectionImpl).Rename(a0) } },
            ))
        }
    }
}

private fun abiINetConnectionConnectUi_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetConnectionConnectUi_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiINetConnectionConnectUi_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class INetConnectionConnectUi(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetConnection(pCon: CPointer<*>?): Int = checkHresult(abiINetConnectionConnectUi_3(ptr, pCon))
    fun SetConnection(pCon: CValuesRef<*>?): Int = memScoped { SetConnection(pCon?.getPointer(this)) }
    fun Connect(hwndParent: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiINetConnectionConnectUi_4(ptr, hwndParent, dwFlags))
    fun Connect(hwndParent: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { Connect(hwndParent?.getPointer(this), dwFlags) }
    fun Disconnect(hwndParent: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiINetConnectionConnectUi_5(ptr, hwndParent, dwFlags))
    fun Disconnect(hwndParent: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { Disconnect(hwndParent?.getPointer(this), dwFlags) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc08956a3u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL)
    }
}

interface INetConnectionConnectUiImpl {
    fun SetConnection(pCon: COpaquePointer?): Int
    fun Connect(hwndParent: COpaquePointer?, dwFlags: UInt): Int
    fun Disconnect(hwndParent: COpaquePointer?, dwFlags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc08956a3u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc08956a3u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetConnectionConnectUiImpl).SetConnection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as INetConnectionConnectUiImpl).Connect(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as INetConnectionConnectUiImpl).Disconnect(a0, a1) } },
            ))
        }
    }
}

private fun abiINetConnectionManager_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class INetConnectionManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EnumConnections(Flags: Int, ppEnum: CPointer<*>?): Int = checkHresult(abiINetConnectionManager_3(ptr, Flags, ppEnum))
    fun EnumConnections(Flags: Int, ppEnum: CValuesRef<*>?): Int = memScoped { EnumConnections(Flags, ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc08956a2u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL)
    }
}

interface INetConnectionManagerImpl {
    fun EnumConnections(Flags: Int, ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc08956a2u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc08956a2u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as INetConnectionManagerImpl).EnumConnections(a0, a1) } },
            ))
        }
    }
}

private fun abiINetConnectionProps_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetConnectionProps_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetConnectionProps_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetConnectionProps_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetConnectionProps_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetConnectionProps_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class INetConnectionProps(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Guid(pbstrGuid: CPointer<*>?): Int = checkHresult(abiINetConnectionProps_7(ptr, pbstrGuid))
    fun get_Guid(pbstrGuid: CValuesRef<*>?): Int = memScoped { get_Guid(pbstrGuid?.getPointer(this)) }
    fun get_Name(pbstrName: CPointer<*>?): Int = checkHresult(abiINetConnectionProps_8(ptr, pbstrName))
    fun get_Name(pbstrName: CValuesRef<*>?): Int = memScoped { get_Name(pbstrName?.getPointer(this)) }
    fun get_DeviceName(pbstrDeviceName: CPointer<*>?): Int = checkHresult(abiINetConnectionProps_9(ptr, pbstrDeviceName))
    fun get_DeviceName(pbstrDeviceName: CValuesRef<*>?): Int = memScoped { get_DeviceName(pbstrDeviceName?.getPointer(this)) }
    fun get_Status(pStatus: CPointer<*>?): Int = checkHresult(abiINetConnectionProps_10(ptr, pStatus))
    fun get_Status(pStatus: CValuesRef<*>?): Int = memScoped { get_Status(pStatus?.getPointer(this)) }
    fun get_MediaType(pMediaType: CPointer<*>?): Int = checkHresult(abiINetConnectionProps_11(ptr, pMediaType))
    fun get_MediaType(pMediaType: CValuesRef<*>?): Int = memScoped { get_MediaType(pMediaType?.getPointer(this)) }
    fun get_Characteristics(pdwFlags: CPointer<*>?): Int = checkHresult(abiINetConnectionProps_12(ptr, pdwFlags))
    fun get_Characteristics(pdwFlags: CValuesRef<*>?): Int = memScoped { get_Characteristics(pdwFlags?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4277c95u, 0xce5bu, 0x463du, 0x81675662d9bcaa72uL)
    }
}

interface INetConnectionPropsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Guid(pbstrGuid: COpaquePointer?): Int
    fun get_Name(pbstrName: COpaquePointer?): Int
    fun get_DeviceName(pbstrDeviceName: COpaquePointer?): Int
    fun get_Status(pStatus: COpaquePointer?): Int
    fun get_MediaType(pMediaType: COpaquePointer?): Int
    fun get_Characteristics(pdwFlags: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4277c95u, 0xce5bu, 0x463du, 0x81675662d9bcaa72uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf4277c95u, 0xce5bu, 0x463du, 0x81675662d9bcaa72uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetConnectionPropsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetConnectionPropsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetConnectionPropsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetConnectionPropsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetConnectionPropsImpl).get_Guid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetConnectionPropsImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetConnectionPropsImpl).get_DeviceName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetConnectionPropsImpl).get_Status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetConnectionPropsImpl).get_MediaType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetConnectionPropsImpl).get_Characteristics(a0) } },
            ))
        }
    }
}

private fun abiINetFwAuthorizedApplication_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwAuthorizedApplication_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwAuthorizedApplication_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwAuthorizedApplication_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwAuthorizedApplication_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwAuthorizedApplication_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiINetFwAuthorizedApplication_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwAuthorizedApplication_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiINetFwAuthorizedApplication_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwAuthorizedApplication_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwAuthorizedApplication_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwAuthorizedApplication_18(self: COpaquePointer?, a0: Short): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class INetFwAuthorizedApplication(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(name: CPointer<*>?): Int = checkHresult(abiINetFwAuthorizedApplication_7(ptr, name))
    fun get_Name(name: CValuesRef<*>?): Int = memScoped { get_Name(name?.getPointer(this)) }
    fun put_Name(name: CPointer<*>?): Int = checkHresult(abiINetFwAuthorizedApplication_8(ptr, name))
    fun put_Name(name: CValuesRef<*>?): Int = memScoped { put_Name(name?.getPointer(this)) }
    fun get_ProcessImageFileName(imageFileName: CPointer<*>?): Int = checkHresult(abiINetFwAuthorizedApplication_9(ptr, imageFileName))
    fun get_ProcessImageFileName(imageFileName: CValuesRef<*>?): Int = memScoped { get_ProcessImageFileName(imageFileName?.getPointer(this)) }
    fun put_ProcessImageFileName(imageFileName: CPointer<*>?): Int = checkHresult(abiINetFwAuthorizedApplication_10(ptr, imageFileName))
    fun put_ProcessImageFileName(imageFileName: CValuesRef<*>?): Int = memScoped { put_ProcessImageFileName(imageFileName?.getPointer(this)) }
    fun get_IpVersion(ipVersion: CPointer<*>?): Int = checkHresult(abiINetFwAuthorizedApplication_11(ptr, ipVersion))
    fun get_IpVersion(ipVersion: CValuesRef<*>?): Int = memScoped { get_IpVersion(ipVersion?.getPointer(this)) }
    fun put_IpVersion(ipVersion: Int): Int = checkHresult(abiINetFwAuthorizedApplication_12(ptr, ipVersion))
    fun get_Scope(scope: CPointer<*>?): Int = checkHresult(abiINetFwAuthorizedApplication_13(ptr, scope))
    fun get_Scope(scope: CValuesRef<*>?): Int = memScoped { get_Scope(scope?.getPointer(this)) }
    fun put_Scope(scope: Int): Int = checkHresult(abiINetFwAuthorizedApplication_14(ptr, scope))
    fun get_RemoteAddresses(remoteAddrs: CPointer<*>?): Int = checkHresult(abiINetFwAuthorizedApplication_15(ptr, remoteAddrs))
    fun get_RemoteAddresses(remoteAddrs: CValuesRef<*>?): Int = memScoped { get_RemoteAddresses(remoteAddrs?.getPointer(this)) }
    fun put_RemoteAddresses(remoteAddrs: CPointer<*>?): Int = checkHresult(abiINetFwAuthorizedApplication_16(ptr, remoteAddrs))
    fun put_RemoteAddresses(remoteAddrs: CValuesRef<*>?): Int = memScoped { put_RemoteAddresses(remoteAddrs?.getPointer(this)) }
    fun get_Enabled(enabled: CPointer<*>?): Int = checkHresult(abiINetFwAuthorizedApplication_17(ptr, enabled))
    fun get_Enabled(enabled: CValuesRef<*>?): Int = memScoped { get_Enabled(enabled?.getPointer(this)) }
    fun put_Enabled(enabled: Short): Int = checkHresult(abiINetFwAuthorizedApplication_18(ptr, enabled))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5e64ffau, 0xc2c5u, 0x444eu, 0xa301fb5e00018050uL)
    }
}

interface INetFwAuthorizedApplicationImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(name: COpaquePointer?): Int
    fun put_Name(name: COpaquePointer?): Int
    fun get_ProcessImageFileName(imageFileName: COpaquePointer?): Int
    fun put_ProcessImageFileName(imageFileName: COpaquePointer?): Int
    fun get_IpVersion(ipVersion: COpaquePointer?): Int
    fun put_IpVersion(ipVersion: Int): Int
    fun get_Scope(scope: COpaquePointer?): Int
    fun put_Scope(scope: Int): Int
    fun get_RemoteAddresses(remoteAddrs: COpaquePointer?): Int
    fun put_RemoteAddresses(remoteAddrs: COpaquePointer?): Int
    fun get_Enabled(enabled: COpaquePointer?): Int
    fun put_Enabled(enabled: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5e64ffau, 0xc2c5u, 0x444eu, 0xa301fb5e00018050uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb5e64ffau, 0xc2c5u, 0x444eu, 0xa301fb5e00018050uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwAuthorizedApplicationImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetFwAuthorizedApplicationImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetFwAuthorizedApplicationImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetFwAuthorizedApplicationImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwAuthorizedApplicationImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwAuthorizedApplicationImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwAuthorizedApplicationImpl).get_ProcessImageFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwAuthorizedApplicationImpl).put_ProcessImageFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwAuthorizedApplicationImpl).get_IpVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as INetFwAuthorizedApplicationImpl).put_IpVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwAuthorizedApplicationImpl).get_Scope(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as INetFwAuthorizedApplicationImpl).put_Scope(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwAuthorizedApplicationImpl).get_RemoteAddresses(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwAuthorizedApplicationImpl).put_RemoteAddresses(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwAuthorizedApplicationImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as INetFwAuthorizedApplicationImpl).put_Enabled(a0) } },
            ))
        }
    }
}

private fun abiINetFwAuthorizedApplications_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwAuthorizedApplications_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwAuthorizedApplications_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwAuthorizedApplications_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINetFwAuthorizedApplications_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class INetFwAuthorizedApplications(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(count: CPointer<*>?): Int = checkHresult(abiINetFwAuthorizedApplications_7(ptr, count))
    fun get_Count(count: CValuesRef<*>?): Int = memScoped { get_Count(count?.getPointer(this)) }
    fun Add(app: CPointer<*>?): Int = checkHresult(abiINetFwAuthorizedApplications_8(ptr, app))
    fun Add(app: CValuesRef<*>?): Int = memScoped { Add(app?.getPointer(this)) }
    fun Remove(imageFileName: CPointer<*>?): Int = checkHresult(abiINetFwAuthorizedApplications_9(ptr, imageFileName))
    fun Remove(imageFileName: CValuesRef<*>?): Int = memScoped { Remove(imageFileName?.getPointer(this)) }
    fun Item(imageFileName: CPointer<*>?, app: CPointer<*>?): Int = checkHresult(abiINetFwAuthorizedApplications_10(ptr, imageFileName, app))
    fun Item(imageFileName: CValuesRef<*>?, app: CValuesRef<*>?): Int = memScoped { Item(imageFileName?.getPointer(this), app?.getPointer(this)) }
    fun get__NewEnum(newEnum: CPointer<*>?): Int = checkHresult(abiINetFwAuthorizedApplications_11(ptr, newEnum))
    fun get__NewEnum(newEnum: CValuesRef<*>?): Int = memScoped { get__NewEnum(newEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x644efd52u, 0xccf9u, 0x486cu, 0x97a239f352570b30uL)
    }
}

interface INetFwAuthorizedApplicationsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(count: COpaquePointer?): Int
    fun Add(app: COpaquePointer?): Int
    fun Remove(imageFileName: COpaquePointer?): Int
    fun Item(imageFileName: COpaquePointer?, app: COpaquePointer?): Int
    fun get__NewEnum(newEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x644efd52u, 0xccf9u, 0x486cu, 0x97a239f352570b30uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x644efd52u, 0xccf9u, 0x486cu, 0x97a239f352570b30uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwAuthorizedApplicationsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetFwAuthorizedApplicationsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetFwAuthorizedApplicationsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetFwAuthorizedApplicationsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwAuthorizedApplicationsImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwAuthorizedApplicationsImpl).Add(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwAuthorizedApplicationsImpl).Remove(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as INetFwAuthorizedApplicationsImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwAuthorizedApplicationsImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiINetFwIcmpSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwIcmpSettings_8(self: COpaquePointer?, a0: Short): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiINetFwIcmpSettings_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwIcmpSettings_10(self: COpaquePointer?, a0: Short): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiINetFwIcmpSettings_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwIcmpSettings_12(self: COpaquePointer?, a0: Short): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiINetFwIcmpSettings_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwIcmpSettings_14(self: COpaquePointer?, a0: Short): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiINetFwIcmpSettings_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwIcmpSettings_16(self: COpaquePointer?, a0: Short): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiINetFwIcmpSettings_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwIcmpSettings_18(self: COpaquePointer?, a0: Short): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiINetFwIcmpSettings_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwIcmpSettings_20(self: COpaquePointer?, a0: Short): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiINetFwIcmpSettings_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwIcmpSettings_22(self: COpaquePointer?, a0: Short): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiINetFwIcmpSettings_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwIcmpSettings_24(self: COpaquePointer?, a0: Short): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiINetFwIcmpSettings_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwIcmpSettings_26(self: COpaquePointer?, a0: Short): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class INetFwIcmpSettings(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_AllowOutboundDestinationUnreachable(allow: CPointer<*>?): Int = checkHresult(abiINetFwIcmpSettings_7(ptr, allow))
    fun get_AllowOutboundDestinationUnreachable(allow: CValuesRef<*>?): Int = memScoped { get_AllowOutboundDestinationUnreachable(allow?.getPointer(this)) }
    fun put_AllowOutboundDestinationUnreachable(allow: Short): Int = checkHresult(abiINetFwIcmpSettings_8(ptr, allow))
    fun get_AllowRedirect(allow: CPointer<*>?): Int = checkHresult(abiINetFwIcmpSettings_9(ptr, allow))
    fun get_AllowRedirect(allow: CValuesRef<*>?): Int = memScoped { get_AllowRedirect(allow?.getPointer(this)) }
    fun put_AllowRedirect(allow: Short): Int = checkHresult(abiINetFwIcmpSettings_10(ptr, allow))
    fun get_AllowInboundEchoRequest(allow: CPointer<*>?): Int = checkHresult(abiINetFwIcmpSettings_11(ptr, allow))
    fun get_AllowInboundEchoRequest(allow: CValuesRef<*>?): Int = memScoped { get_AllowInboundEchoRequest(allow?.getPointer(this)) }
    fun put_AllowInboundEchoRequest(allow: Short): Int = checkHresult(abiINetFwIcmpSettings_12(ptr, allow))
    fun get_AllowOutboundTimeExceeded(allow: CPointer<*>?): Int = checkHresult(abiINetFwIcmpSettings_13(ptr, allow))
    fun get_AllowOutboundTimeExceeded(allow: CValuesRef<*>?): Int = memScoped { get_AllowOutboundTimeExceeded(allow?.getPointer(this)) }
    fun put_AllowOutboundTimeExceeded(allow: Short): Int = checkHresult(abiINetFwIcmpSettings_14(ptr, allow))
    fun get_AllowOutboundParameterProblem(allow: CPointer<*>?): Int = checkHresult(abiINetFwIcmpSettings_15(ptr, allow))
    fun get_AllowOutboundParameterProblem(allow: CValuesRef<*>?): Int = memScoped { get_AllowOutboundParameterProblem(allow?.getPointer(this)) }
    fun put_AllowOutboundParameterProblem(allow: Short): Int = checkHresult(abiINetFwIcmpSettings_16(ptr, allow))
    fun get_AllowOutboundSourceQuench(allow: CPointer<*>?): Int = checkHresult(abiINetFwIcmpSettings_17(ptr, allow))
    fun get_AllowOutboundSourceQuench(allow: CValuesRef<*>?): Int = memScoped { get_AllowOutboundSourceQuench(allow?.getPointer(this)) }
    fun put_AllowOutboundSourceQuench(allow: Short): Int = checkHresult(abiINetFwIcmpSettings_18(ptr, allow))
    fun get_AllowInboundRouterRequest(allow: CPointer<*>?): Int = checkHresult(abiINetFwIcmpSettings_19(ptr, allow))
    fun get_AllowInboundRouterRequest(allow: CValuesRef<*>?): Int = memScoped { get_AllowInboundRouterRequest(allow?.getPointer(this)) }
    fun put_AllowInboundRouterRequest(allow: Short): Int = checkHresult(abiINetFwIcmpSettings_20(ptr, allow))
    fun get_AllowInboundTimestampRequest(allow: CPointer<*>?): Int = checkHresult(abiINetFwIcmpSettings_21(ptr, allow))
    fun get_AllowInboundTimestampRequest(allow: CValuesRef<*>?): Int = memScoped { get_AllowInboundTimestampRequest(allow?.getPointer(this)) }
    fun put_AllowInboundTimestampRequest(allow: Short): Int = checkHresult(abiINetFwIcmpSettings_22(ptr, allow))
    fun get_AllowInboundMaskRequest(allow: CPointer<*>?): Int = checkHresult(abiINetFwIcmpSettings_23(ptr, allow))
    fun get_AllowInboundMaskRequest(allow: CValuesRef<*>?): Int = memScoped { get_AllowInboundMaskRequest(allow?.getPointer(this)) }
    fun put_AllowInboundMaskRequest(allow: Short): Int = checkHresult(abiINetFwIcmpSettings_24(ptr, allow))
    fun get_AllowOutboundPacketTooBig(allow: CPointer<*>?): Int = checkHresult(abiINetFwIcmpSettings_25(ptr, allow))
    fun get_AllowOutboundPacketTooBig(allow: CValuesRef<*>?): Int = memScoped { get_AllowOutboundPacketTooBig(allow?.getPointer(this)) }
    fun put_AllowOutboundPacketTooBig(allow: Short): Int = checkHresult(abiINetFwIcmpSettings_26(ptr, allow))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6207b2eu, 0x7cddu, 0x426au, 0x951e5e1cbc5afeaduL)
    }
}

interface INetFwIcmpSettingsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_AllowOutboundDestinationUnreachable(allow: COpaquePointer?): Int
    fun put_AllowOutboundDestinationUnreachable(allow: Short): Int
    fun get_AllowRedirect(allow: COpaquePointer?): Int
    fun put_AllowRedirect(allow: Short): Int
    fun get_AllowInboundEchoRequest(allow: COpaquePointer?): Int
    fun put_AllowInboundEchoRequest(allow: Short): Int
    fun get_AllowOutboundTimeExceeded(allow: COpaquePointer?): Int
    fun put_AllowOutboundTimeExceeded(allow: Short): Int
    fun get_AllowOutboundParameterProblem(allow: COpaquePointer?): Int
    fun put_AllowOutboundParameterProblem(allow: Short): Int
    fun get_AllowOutboundSourceQuench(allow: COpaquePointer?): Int
    fun put_AllowOutboundSourceQuench(allow: Short): Int
    fun get_AllowInboundRouterRequest(allow: COpaquePointer?): Int
    fun put_AllowInboundRouterRequest(allow: Short): Int
    fun get_AllowInboundTimestampRequest(allow: COpaquePointer?): Int
    fun put_AllowInboundTimestampRequest(allow: Short): Int
    fun get_AllowInboundMaskRequest(allow: COpaquePointer?): Int
    fun put_AllowInboundMaskRequest(allow: Short): Int
    fun get_AllowOutboundPacketTooBig(allow: COpaquePointer?): Int
    fun put_AllowOutboundPacketTooBig(allow: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6207b2eu, 0x7cddu, 0x426au, 0x951e5e1cbc5afeaduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa6207b2eu, 0x7cddu, 0x426au, 0x951e5e1cbc5afeaduL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwIcmpSettingsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetFwIcmpSettingsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetFwIcmpSettingsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetFwIcmpSettingsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwIcmpSettingsImpl).get_AllowOutboundDestinationUnreachable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as INetFwIcmpSettingsImpl).put_AllowOutboundDestinationUnreachable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwIcmpSettingsImpl).get_AllowRedirect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as INetFwIcmpSettingsImpl).put_AllowRedirect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwIcmpSettingsImpl).get_AllowInboundEchoRequest(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as INetFwIcmpSettingsImpl).put_AllowInboundEchoRequest(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwIcmpSettingsImpl).get_AllowOutboundTimeExceeded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as INetFwIcmpSettingsImpl).put_AllowOutboundTimeExceeded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwIcmpSettingsImpl).get_AllowOutboundParameterProblem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as INetFwIcmpSettingsImpl).put_AllowOutboundParameterProblem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwIcmpSettingsImpl).get_AllowOutboundSourceQuench(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as INetFwIcmpSettingsImpl).put_AllowOutboundSourceQuench(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwIcmpSettingsImpl).get_AllowInboundRouterRequest(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as INetFwIcmpSettingsImpl).put_AllowInboundRouterRequest(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwIcmpSettingsImpl).get_AllowInboundTimestampRequest(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as INetFwIcmpSettingsImpl).put_AllowInboundTimestampRequest(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwIcmpSettingsImpl).get_AllowInboundMaskRequest(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as INetFwIcmpSettingsImpl).put_AllowInboundMaskRequest(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwIcmpSettingsImpl).get_AllowOutboundPacketTooBig(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as INetFwIcmpSettingsImpl).put_AllowOutboundPacketTooBig(a0) } },
            ))
        }
    }
}

private fun abiINetFwMgr_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwMgr_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwMgr_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiINetFwMgr_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?, a4: Int, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3), a4, address(a5), address(a6))

private fun abiINetFwMgr_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: UByte, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), a2.toInt(), address(a3), address(a4))

open class INetFwMgr(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_LocalPolicy(localPolicy: CPointer<*>?): Int = checkHresult(abiINetFwMgr_7(ptr, localPolicy))
    fun get_LocalPolicy(localPolicy: CValuesRef<*>?): Int = memScoped { get_LocalPolicy(localPolicy?.getPointer(this)) }
    fun get_CurrentProfileType(profileType: CPointer<*>?): Int = checkHresult(abiINetFwMgr_8(ptr, profileType))
    fun get_CurrentProfileType(profileType: CValuesRef<*>?): Int = memScoped { get_CurrentProfileType(profileType?.getPointer(this)) }
    fun RestoreDefaults(): Int = checkHresult(abiINetFwMgr_9(ptr))
    fun IsPortAllowed(imageFileName: CPointer<*>?, ipVersion: Int, portNumber: Int, localAddress: CPointer<*>?, ipProtocol: Int, allowed: CPointer<*>?, restricted: CPointer<*>?): Int = checkHresult(abiINetFwMgr_10(ptr, imageFileName, ipVersion, portNumber, localAddress, ipProtocol, allowed, restricted))
    fun IsPortAllowed(imageFileName: CValuesRef<*>?, ipVersion: Int, portNumber: Int, localAddress: CValuesRef<*>?, ipProtocol: Int, allowed: CValuesRef<*>?, restricted: CValuesRef<*>?): Int = memScoped { IsPortAllowed(imageFileName?.getPointer(this), ipVersion, portNumber, localAddress?.getPointer(this), ipProtocol, allowed?.getPointer(this), restricted?.getPointer(this)) }
    fun IsIcmpTypeAllowed(ipVersion: Int, localAddress: CPointer<*>?, type: UByte, allowed: CPointer<*>?, restricted: CPointer<*>?): Int = checkHresult(abiINetFwMgr_11(ptr, ipVersion, localAddress, type, allowed, restricted))
    fun IsIcmpTypeAllowed(ipVersion: Int, localAddress: CValuesRef<*>?, type: UByte, allowed: CValuesRef<*>?, restricted: CValuesRef<*>?): Int = memScoped { IsIcmpTypeAllowed(ipVersion, localAddress?.getPointer(this), type, allowed?.getPointer(this), restricted?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf7898af5u, 0xcac4u, 0x4632u, 0xa2ecda06e5111af2uL)
    }
}

interface INetFwMgrImpl : windows.win32.system.com.IDispatchImpl {
    fun get_LocalPolicy(localPolicy: COpaquePointer?): Int
    fun get_CurrentProfileType(profileType: COpaquePointer?): Int
    fun RestoreDefaults(): Int
    fun IsPortAllowed(imageFileName: COpaquePointer?, ipVersion: Int, portNumber: Int, localAddress: COpaquePointer?, ipProtocol: Int, allowed: COpaquePointer?, restricted: COpaquePointer?): Int
    fun IsIcmpTypeAllowed(ipVersion: Int, localAddress: COpaquePointer?, type: UByte, allowed: COpaquePointer?, restricted: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf7898af5u, 0xcac4u, 0x4632u, 0xa2ecda06e5111af2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf7898af5u, 0xcac4u, 0x4632u, 0xa2ecda06e5111af2uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwMgrImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetFwMgrImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetFwMgrImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetFwMgrImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwMgrImpl).get_LocalPolicy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwMgrImpl).get_CurrentProfileType(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as INetFwMgrImpl).RestoreDefaults() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer?, a4: Int, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as INetFwMgrImpl).IsPortAllowed(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UByte, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as INetFwMgrImpl).IsIcmpTypeAllowed(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiINetFwOpenPort_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwOpenPort_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwOpenPort_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwOpenPort_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiINetFwOpenPort_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwOpenPort_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiINetFwOpenPort_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwOpenPort_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiINetFwOpenPort_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwOpenPort_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiINetFwOpenPort_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwOpenPort_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwOpenPort_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwOpenPort_20(self: COpaquePointer?, a0: Short): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiINetFwOpenPort_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class INetFwOpenPort(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(name: CPointer<*>?): Int = checkHresult(abiINetFwOpenPort_7(ptr, name))
    fun get_Name(name: CValuesRef<*>?): Int = memScoped { get_Name(name?.getPointer(this)) }
    fun put_Name(name: CPointer<*>?): Int = checkHresult(abiINetFwOpenPort_8(ptr, name))
    fun put_Name(name: CValuesRef<*>?): Int = memScoped { put_Name(name?.getPointer(this)) }
    fun get_IpVersion(ipVersion: CPointer<*>?): Int = checkHresult(abiINetFwOpenPort_9(ptr, ipVersion))
    fun get_IpVersion(ipVersion: CValuesRef<*>?): Int = memScoped { get_IpVersion(ipVersion?.getPointer(this)) }
    fun put_IpVersion(ipVersion: Int): Int = checkHresult(abiINetFwOpenPort_10(ptr, ipVersion))
    fun get_Protocol(ipProtocol: CPointer<*>?): Int = checkHresult(abiINetFwOpenPort_11(ptr, ipProtocol))
    fun get_Protocol(ipProtocol: CValuesRef<*>?): Int = memScoped { get_Protocol(ipProtocol?.getPointer(this)) }
    fun put_Protocol(ipProtocol: Int): Int = checkHresult(abiINetFwOpenPort_12(ptr, ipProtocol))
    fun get_Port(portNumber: CPointer<*>?): Int = checkHresult(abiINetFwOpenPort_13(ptr, portNumber))
    fun get_Port(portNumber: CValuesRef<*>?): Int = memScoped { get_Port(portNumber?.getPointer(this)) }
    fun put_Port(portNumber: Int): Int = checkHresult(abiINetFwOpenPort_14(ptr, portNumber))
    fun get_Scope(scope: CPointer<*>?): Int = checkHresult(abiINetFwOpenPort_15(ptr, scope))
    fun get_Scope(scope: CValuesRef<*>?): Int = memScoped { get_Scope(scope?.getPointer(this)) }
    fun put_Scope(scope: Int): Int = checkHresult(abiINetFwOpenPort_16(ptr, scope))
    fun get_RemoteAddresses(remoteAddrs: CPointer<*>?): Int = checkHresult(abiINetFwOpenPort_17(ptr, remoteAddrs))
    fun get_RemoteAddresses(remoteAddrs: CValuesRef<*>?): Int = memScoped { get_RemoteAddresses(remoteAddrs?.getPointer(this)) }
    fun put_RemoteAddresses(remoteAddrs: CPointer<*>?): Int = checkHresult(abiINetFwOpenPort_18(ptr, remoteAddrs))
    fun put_RemoteAddresses(remoteAddrs: CValuesRef<*>?): Int = memScoped { put_RemoteAddresses(remoteAddrs?.getPointer(this)) }
    fun get_Enabled(enabled: CPointer<*>?): Int = checkHresult(abiINetFwOpenPort_19(ptr, enabled))
    fun get_Enabled(enabled: CValuesRef<*>?): Int = memScoped { get_Enabled(enabled?.getPointer(this)) }
    fun put_Enabled(enabled: Short): Int = checkHresult(abiINetFwOpenPort_20(ptr, enabled))
    fun get_BuiltIn(builtIn: CPointer<*>?): Int = checkHresult(abiINetFwOpenPort_21(ptr, builtIn))
    fun get_BuiltIn(builtIn: CValuesRef<*>?): Int = memScoped { get_BuiltIn(builtIn?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe0483ba0u, 0x47ffu, 0x4d9cu, 0xa6d67741d0b195f7uL)
    }
}

interface INetFwOpenPortImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(name: COpaquePointer?): Int
    fun put_Name(name: COpaquePointer?): Int
    fun get_IpVersion(ipVersion: COpaquePointer?): Int
    fun put_IpVersion(ipVersion: Int): Int
    fun get_Protocol(ipProtocol: COpaquePointer?): Int
    fun put_Protocol(ipProtocol: Int): Int
    fun get_Port(portNumber: COpaquePointer?): Int
    fun put_Port(portNumber: Int): Int
    fun get_Scope(scope: COpaquePointer?): Int
    fun put_Scope(scope: Int): Int
    fun get_RemoteAddresses(remoteAddrs: COpaquePointer?): Int
    fun put_RemoteAddresses(remoteAddrs: COpaquePointer?): Int
    fun get_Enabled(enabled: COpaquePointer?): Int
    fun put_Enabled(enabled: Short): Int
    fun get_BuiltIn(builtIn: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe0483ba0u, 0x47ffu, 0x4d9cu, 0xa6d67741d0b195f7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe0483ba0u, 0x47ffu, 0x4d9cu, 0xa6d67741d0b195f7uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwOpenPortImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetFwOpenPortImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetFwOpenPortImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetFwOpenPortImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwOpenPortImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwOpenPortImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwOpenPortImpl).get_IpVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as INetFwOpenPortImpl).put_IpVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwOpenPortImpl).get_Protocol(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as INetFwOpenPortImpl).put_Protocol(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwOpenPortImpl).get_Port(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as INetFwOpenPortImpl).put_Port(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwOpenPortImpl).get_Scope(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as INetFwOpenPortImpl).put_Scope(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwOpenPortImpl).get_RemoteAddresses(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwOpenPortImpl).put_RemoteAddresses(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwOpenPortImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as INetFwOpenPortImpl).put_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwOpenPortImpl).get_BuiltIn(a0) } },
            ))
        }
    }
}

private fun abiINetFwOpenPorts_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwOpenPorts_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwOpenPorts_9(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiINetFwOpenPorts_10(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiINetFwOpenPorts_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class INetFwOpenPorts(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(count: CPointer<*>?): Int = checkHresult(abiINetFwOpenPorts_7(ptr, count))
    fun get_Count(count: CValuesRef<*>?): Int = memScoped { get_Count(count?.getPointer(this)) }
    fun Add(port: CPointer<*>?): Int = checkHresult(abiINetFwOpenPorts_8(ptr, port))
    fun Add(port: CValuesRef<*>?): Int = memScoped { Add(port?.getPointer(this)) }
    fun Remove(portNumber: Int, ipProtocol: Int): Int = checkHresult(abiINetFwOpenPorts_9(ptr, portNumber, ipProtocol))
    fun Item(portNumber: Int, ipProtocol: Int, openPort: CPointer<*>?): Int = checkHresult(abiINetFwOpenPorts_10(ptr, portNumber, ipProtocol, openPort))
    fun Item(portNumber: Int, ipProtocol: Int, openPort: CValuesRef<*>?): Int = memScoped { Item(portNumber, ipProtocol, openPort?.getPointer(this)) }
    fun get__NewEnum(newEnum: CPointer<*>?): Int = checkHresult(abiINetFwOpenPorts_11(ptr, newEnum))
    fun get__NewEnum(newEnum: CValuesRef<*>?): Int = memScoped { get__NewEnum(newEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e9d7fau, 0xe07eu, 0x430au, 0xb19a090ce82d92e2uL)
    }
}

interface INetFwOpenPortsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(count: COpaquePointer?): Int
    fun Add(port: COpaquePointer?): Int
    fun Remove(portNumber: Int, ipProtocol: Int): Int
    fun Item(portNumber: Int, ipProtocol: Int, openPort: COpaquePointer?): Int
    fun get__NewEnum(newEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e9d7fau, 0xe07eu, 0x430au, 0xb19a090ce82d92e2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc0e9d7fau, 0xe07eu, 0x430au, 0xb19a090ce82d92e2uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwOpenPortsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetFwOpenPortsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetFwOpenPortsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetFwOpenPortsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwOpenPortsImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwOpenPortsImpl).Add(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as INetFwOpenPortsImpl).Remove(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as INetFwOpenPortsImpl).Item(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwOpenPortsImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiINetFwPolicy_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwPolicy_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class INetFwPolicy(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_CurrentProfile(profile: CPointer<*>?): Int = checkHresult(abiINetFwPolicy_7(ptr, profile))
    fun get_CurrentProfile(profile: CValuesRef<*>?): Int = memScoped { get_CurrentProfile(profile?.getPointer(this)) }
    fun GetProfileByType(profileType: Int, profile: CPointer<*>?): Int = checkHresult(abiINetFwPolicy_8(ptr, profileType, profile))
    fun GetProfileByType(profileType: Int, profile: CValuesRef<*>?): Int = memScoped { GetProfileByType(profileType, profile?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd46d2478u, 0x9ac9u, 0x4008u, 0x9dc75563ce5536ccuL)
    }
}

interface INetFwPolicyImpl : windows.win32.system.com.IDispatchImpl {
    fun get_CurrentProfile(profile: COpaquePointer?): Int
    fun GetProfileByType(profileType: Int, profile: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd46d2478u, 0x9ac9u, 0x4008u, 0x9dc75563ce5536ccuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd46d2478u, 0x9ac9u, 0x4008u, 0x9dc75563ce5536ccuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwPolicyImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetFwPolicyImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetFwPolicyImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetFwPolicyImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwPolicyImpl).get_CurrentProfile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as INetFwPolicyImpl).GetProfileByType(a0, a1) } },
            ))
        }
    }
}

private fun abiINetFwPolicy2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwPolicy2_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiINetFwPolicy2_9(self: COpaquePointer?, a0: Int, a1: Short): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiINetFwPolicy2_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiINetFwPolicy2_11(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiINetFwPolicy2_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiINetFwPolicy2_13(self: COpaquePointer?, a0: Int, a1: Short): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiINetFwPolicy2_14(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiINetFwPolicy2_15(self: COpaquePointer?, a0: Int, a1: Short): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiINetFwPolicy2_16(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiINetFwPolicy2_17(self: COpaquePointer?, a0: Int, a1: Short): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiINetFwPolicy2_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwPolicy2_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwPolicy2_20(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Short): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0, address(a1), a2.toInt())

private fun abiINetFwPolicy2_21(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiINetFwPolicy2_22(self: COpaquePointer?): Int = method(self, 22).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiINetFwPolicy2_23(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiINetFwPolicy2_24(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiINetFwPolicy2_25(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiINetFwPolicy2_26(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiINetFwPolicy2_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINetFwPolicy2_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class INetFwPolicy2(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_CurrentProfileTypes(profileTypesBitmask: CPointer<*>?): Int = checkHresult(abiINetFwPolicy2_7(ptr, profileTypesBitmask))
    fun get_CurrentProfileTypes(profileTypesBitmask: CValuesRef<*>?): Int = memScoped { get_CurrentProfileTypes(profileTypesBitmask?.getPointer(this)) }
    fun get_FirewallEnabled(profileType: Int, enabled: CPointer<*>?): Int = checkHresult(abiINetFwPolicy2_8(ptr, profileType, enabled))
    fun get_FirewallEnabled(profileType: Int, enabled: CValuesRef<*>?): Int = memScoped { get_FirewallEnabled(profileType, enabled?.getPointer(this)) }
    fun put_FirewallEnabled(profileType: Int, enabled: Short): Int = checkHresult(abiINetFwPolicy2_9(ptr, profileType, enabled))
    fun get_ExcludedInterfaces(profileType: Int, interfaces: CPointer<*>?): Int = checkHresult(abiINetFwPolicy2_10(ptr, profileType, interfaces))
    fun get_ExcludedInterfaces(profileType: Int, interfaces: CValuesRef<*>?): Int = memScoped { get_ExcludedInterfaces(profileType, interfaces?.getPointer(this)) }
    fun put_ExcludedInterfaces(profileType: Int, interfaces: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiINetFwPolicy2_11(ptr, profileType, interfaces))
    fun get_BlockAllInboundTraffic(profileType: Int, Block: CPointer<*>?): Int = checkHresult(abiINetFwPolicy2_12(ptr, profileType, Block))
    fun get_BlockAllInboundTraffic(profileType: Int, Block: CValuesRef<*>?): Int = memScoped { get_BlockAllInboundTraffic(profileType, Block?.getPointer(this)) }
    fun put_BlockAllInboundTraffic(profileType: Int, Block: Short): Int = checkHresult(abiINetFwPolicy2_13(ptr, profileType, Block))
    fun get_NotificationsDisabled(profileType: Int, disabled: CPointer<*>?): Int = checkHresult(abiINetFwPolicy2_14(ptr, profileType, disabled))
    fun get_NotificationsDisabled(profileType: Int, disabled: CValuesRef<*>?): Int = memScoped { get_NotificationsDisabled(profileType, disabled?.getPointer(this)) }
    fun put_NotificationsDisabled(profileType: Int, disabled: Short): Int = checkHresult(abiINetFwPolicy2_15(ptr, profileType, disabled))
    fun get_UnicastResponsesToMulticastBroadcastDisabled(profileType: Int, disabled: CPointer<*>?): Int = checkHresult(abiINetFwPolicy2_16(ptr, profileType, disabled))
    fun get_UnicastResponsesToMulticastBroadcastDisabled(profileType: Int, disabled: CValuesRef<*>?): Int = memScoped { get_UnicastResponsesToMulticastBroadcastDisabled(profileType, disabled?.getPointer(this)) }
    fun put_UnicastResponsesToMulticastBroadcastDisabled(profileType: Int, disabled: Short): Int = checkHresult(abiINetFwPolicy2_17(ptr, profileType, disabled))
    fun get_Rules(rules: CPointer<*>?): Int = checkHresult(abiINetFwPolicy2_18(ptr, rules))
    fun get_Rules(rules: CValuesRef<*>?): Int = memScoped { get_Rules(rules?.getPointer(this)) }
    fun get_ServiceRestriction(ServiceRestriction: CPointer<*>?): Int = checkHresult(abiINetFwPolicy2_19(ptr, ServiceRestriction))
    fun get_ServiceRestriction(ServiceRestriction: CValuesRef<*>?): Int = memScoped { get_ServiceRestriction(ServiceRestriction?.getPointer(this)) }
    fun EnableRuleGroup(profileTypesBitmask: Int, group: CPointer<*>?, enable: Short): Int = checkHresult(abiINetFwPolicy2_20(ptr, profileTypesBitmask, group, enable))
    fun EnableRuleGroup(profileTypesBitmask: Int, group: CValuesRef<*>?, enable: Short): Int = memScoped { EnableRuleGroup(profileTypesBitmask, group?.getPointer(this), enable) }
    fun IsRuleGroupEnabled(profileTypesBitmask: Int, group: CPointer<*>?, enabled: CPointer<*>?): Int = checkHresult(abiINetFwPolicy2_21(ptr, profileTypesBitmask, group, enabled))
    fun IsRuleGroupEnabled(profileTypesBitmask: Int, group: CValuesRef<*>?, enabled: CValuesRef<*>?): Int = memScoped { IsRuleGroupEnabled(profileTypesBitmask, group?.getPointer(this), enabled?.getPointer(this)) }
    fun RestoreLocalFirewallDefaults(): Int = checkHresult(abiINetFwPolicy2_22(ptr))
    fun get_DefaultInboundAction(profileType: Int, action: CPointer<*>?): Int = checkHresult(abiINetFwPolicy2_23(ptr, profileType, action))
    fun get_DefaultInboundAction(profileType: Int, action: CValuesRef<*>?): Int = memScoped { get_DefaultInboundAction(profileType, action?.getPointer(this)) }
    fun put_DefaultInboundAction(profileType: Int, action: Int): Int = checkHresult(abiINetFwPolicy2_24(ptr, profileType, action))
    fun get_DefaultOutboundAction(profileType: Int, action: CPointer<*>?): Int = checkHresult(abiINetFwPolicy2_25(ptr, profileType, action))
    fun get_DefaultOutboundAction(profileType: Int, action: CValuesRef<*>?): Int = memScoped { get_DefaultOutboundAction(profileType, action?.getPointer(this)) }
    fun put_DefaultOutboundAction(profileType: Int, action: Int): Int = checkHresult(abiINetFwPolicy2_26(ptr, profileType, action))
    fun get_IsRuleGroupCurrentlyEnabled(group: CPointer<*>?, enabled: CPointer<*>?): Int = checkHresult(abiINetFwPolicy2_27(ptr, group, enabled))
    fun get_IsRuleGroupCurrentlyEnabled(group: CValuesRef<*>?, enabled: CValuesRef<*>?): Int = memScoped { get_IsRuleGroupCurrentlyEnabled(group?.getPointer(this), enabled?.getPointer(this)) }
    fun get_LocalPolicyModifyState(modifyState: CPointer<*>?): Int = checkHresult(abiINetFwPolicy2_28(ptr, modifyState))
    fun get_LocalPolicyModifyState(modifyState: CValuesRef<*>?): Int = memScoped { get_LocalPolicyModifyState(modifyState?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98325047u, 0xc671u, 0x4174u, 0x8d81defcd3f03186uL)
    }
}

interface INetFwPolicy2Impl : windows.win32.system.com.IDispatchImpl {
    fun get_CurrentProfileTypes(profileTypesBitmask: COpaquePointer?): Int
    fun get_FirewallEnabled(profileType: Int, enabled: COpaquePointer?): Int
    fun put_FirewallEnabled(profileType: Int, enabled: Short): Int
    fun get_ExcludedInterfaces(profileType: Int, interfaces: COpaquePointer?): Int
    fun get_BlockAllInboundTraffic(profileType: Int, Block: COpaquePointer?): Int
    fun put_BlockAllInboundTraffic(profileType: Int, Block: Short): Int
    fun get_NotificationsDisabled(profileType: Int, disabled: COpaquePointer?): Int
    fun put_NotificationsDisabled(profileType: Int, disabled: Short): Int
    fun get_UnicastResponsesToMulticastBroadcastDisabled(profileType: Int, disabled: COpaquePointer?): Int
    fun put_UnicastResponsesToMulticastBroadcastDisabled(profileType: Int, disabled: Short): Int
    fun get_Rules(rules: COpaquePointer?): Int
    fun get_ServiceRestriction(ServiceRestriction: COpaquePointer?): Int
    fun EnableRuleGroup(profileTypesBitmask: Int, group: COpaquePointer?, enable: Short): Int
    fun IsRuleGroupEnabled(profileTypesBitmask: Int, group: COpaquePointer?, enabled: COpaquePointer?): Int
    fun RestoreLocalFirewallDefaults(): Int
    fun get_DefaultInboundAction(profileType: Int, action: COpaquePointer?): Int
    fun put_DefaultInboundAction(profileType: Int, action: Int): Int
    fun get_DefaultOutboundAction(profileType: Int, action: COpaquePointer?): Int
    fun put_DefaultOutboundAction(profileType: Int, action: Int): Int
    fun get_IsRuleGroupCurrentlyEnabled(group: COpaquePointer?, enabled: COpaquePointer?): Int
    fun get_LocalPolicyModifyState(modifyState: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98325047u, 0xc671u, 0x4174u, 0x8d81defcd3f03186uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x98325047u, 0xc671u, 0x4174u, 0x8d81defcd3f03186uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwPolicy2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetFwPolicy2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetFwPolicy2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetFwPolicy2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwPolicy2Impl).get_CurrentProfileTypes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as INetFwPolicy2Impl).get_FirewallEnabled(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Short -> implemented(self) { (it as INetFwPolicy2Impl).put_FirewallEnabled(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as INetFwPolicy2Impl).get_ExcludedInterfaces(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as INetFwPolicy2Impl).get_BlockAllInboundTraffic(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Short -> implemented(self) { (it as INetFwPolicy2Impl).put_BlockAllInboundTraffic(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as INetFwPolicy2Impl).get_NotificationsDisabled(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Short -> implemented(self) { (it as INetFwPolicy2Impl).put_NotificationsDisabled(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as INetFwPolicy2Impl).get_UnicastResponsesToMulticastBroadcastDisabled(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Short -> implemented(self) { (it as INetFwPolicy2Impl).put_UnicastResponsesToMulticastBroadcastDisabled(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwPolicy2Impl).get_Rules(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwPolicy2Impl).get_ServiceRestriction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Short -> implemented(self) { (it as INetFwPolicy2Impl).EnableRuleGroup(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as INetFwPolicy2Impl).IsRuleGroupEnabled(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as INetFwPolicy2Impl).RestoreLocalFirewallDefaults() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as INetFwPolicy2Impl).get_DefaultInboundAction(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as INetFwPolicy2Impl).put_DefaultInboundAction(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as INetFwPolicy2Impl).get_DefaultOutboundAction(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as INetFwPolicy2Impl).put_DefaultOutboundAction(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as INetFwPolicy2Impl).get_IsRuleGroupCurrentlyEnabled(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwPolicy2Impl).get_LocalPolicyModifyState(a0) } },
            ))
        }
    }
}

private fun abiINetFwProduct_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwProduct_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiINetFwProduct_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwProduct_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwProduct_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class INetFwProduct(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_RuleCategories(ruleCategories: CPointer<*>?): Int = checkHresult(abiINetFwProduct_7(ptr, ruleCategories))
    fun get_RuleCategories(ruleCategories: CValuesRef<*>?): Int = memScoped { get_RuleCategories(ruleCategories?.getPointer(this)) }
    fun put_RuleCategories(ruleCategories: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiINetFwProduct_8(ptr, ruleCategories))
    fun get_DisplayName(displayName: CPointer<*>?): Int = checkHresult(abiINetFwProduct_9(ptr, displayName))
    fun get_DisplayName(displayName: CValuesRef<*>?): Int = memScoped { get_DisplayName(displayName?.getPointer(this)) }
    fun put_DisplayName(displayName: CPointer<*>?): Int = checkHresult(abiINetFwProduct_10(ptr, displayName))
    fun put_DisplayName(displayName: CValuesRef<*>?): Int = memScoped { put_DisplayName(displayName?.getPointer(this)) }
    fun get_PathToSignedProductExe(path: CPointer<*>?): Int = checkHresult(abiINetFwProduct_11(ptr, path))
    fun get_PathToSignedProductExe(path: CValuesRef<*>?): Int = memScoped { get_PathToSignedProductExe(path?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71881699u, 0x18f4u, 0x458bu, 0xb8923ffce5e07f75uL)
    }
}

interface INetFwProductImpl : windows.win32.system.com.IDispatchImpl {
    fun get_RuleCategories(ruleCategories: COpaquePointer?): Int
    fun get_DisplayName(displayName: COpaquePointer?): Int
    fun put_DisplayName(displayName: COpaquePointer?): Int
    fun get_PathToSignedProductExe(path: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71881699u, 0x18f4u, 0x458bu, 0xb8923ffce5e07f75uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x71881699u, 0x18f4u, 0x458bu, 0xb8923ffce5e07f75uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwProductImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetFwProductImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetFwProductImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetFwProductImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwProductImpl).get_RuleCategories(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwProductImpl).get_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwProductImpl).put_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwProductImpl).get_PathToSignedProductExe(a0) } },
            ))
        }
    }
}

private fun abiINetFwProducts_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwProducts_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINetFwProducts_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiINetFwProducts_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class INetFwProducts(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(count: CPointer<*>?): Int = checkHresult(abiINetFwProducts_7(ptr, count))
    fun get_Count(count: CValuesRef<*>?): Int = memScoped { get_Count(count?.getPointer(this)) }
    fun Register(product: CPointer<*>?, registration: CPointer<*>?): Int = checkHresult(abiINetFwProducts_8(ptr, product, registration))
    fun Register(product: CValuesRef<*>?, registration: CValuesRef<*>?): Int = memScoped { Register(product?.getPointer(this), registration?.getPointer(this)) }
    fun Item(index: Int, product: CPointer<*>?): Int = checkHresult(abiINetFwProducts_9(ptr, index, product))
    fun Item(index: Int, product: CValuesRef<*>?): Int = memScoped { Item(index, product?.getPointer(this)) }
    fun get__NewEnum(newEnum: CPointer<*>?): Int = checkHresult(abiINetFwProducts_10(ptr, newEnum))
    fun get__NewEnum(newEnum: CValuesRef<*>?): Int = memScoped { get__NewEnum(newEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39eb36e0u, 0x2097u, 0x40bdu, 0x8af263a13b525362uL)
    }
}

interface INetFwProductsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(count: COpaquePointer?): Int
    fun Register(product: COpaquePointer?, registration: COpaquePointer?): Int
    fun Item(index: Int, product: COpaquePointer?): Int
    fun get__NewEnum(newEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39eb36e0u, 0x2097u, 0x40bdu, 0x8af263a13b525362uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x39eb36e0u, 0x2097u, 0x40bdu, 0x8af263a13b525362uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwProductsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetFwProductsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetFwProductsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetFwProductsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwProductsImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as INetFwProductsImpl).Register(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as INetFwProductsImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwProductsImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiINetFwProfile_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwProfile_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwProfile_9(self: COpaquePointer?, a0: Short): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiINetFwProfile_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwProfile_11(self: COpaquePointer?, a0: Short): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiINetFwProfile_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwProfile_13(self: COpaquePointer?, a0: Short): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiINetFwProfile_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwProfile_15(self: COpaquePointer?, a0: Short): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiINetFwProfile_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwProfile_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwProfile_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwProfile_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwProfile_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class INetFwProfile(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Type(type: CPointer<*>?): Int = checkHresult(abiINetFwProfile_7(ptr, type))
    fun get_Type(type: CValuesRef<*>?): Int = memScoped { get_Type(type?.getPointer(this)) }
    fun get_FirewallEnabled(enabled: CPointer<*>?): Int = checkHresult(abiINetFwProfile_8(ptr, enabled))
    fun get_FirewallEnabled(enabled: CValuesRef<*>?): Int = memScoped { get_FirewallEnabled(enabled?.getPointer(this)) }
    fun put_FirewallEnabled(enabled: Short): Int = checkHresult(abiINetFwProfile_9(ptr, enabled))
    fun get_ExceptionsNotAllowed(notAllowed: CPointer<*>?): Int = checkHresult(abiINetFwProfile_10(ptr, notAllowed))
    fun get_ExceptionsNotAllowed(notAllowed: CValuesRef<*>?): Int = memScoped { get_ExceptionsNotAllowed(notAllowed?.getPointer(this)) }
    fun put_ExceptionsNotAllowed(notAllowed: Short): Int = checkHresult(abiINetFwProfile_11(ptr, notAllowed))
    fun get_NotificationsDisabled(disabled: CPointer<*>?): Int = checkHresult(abiINetFwProfile_12(ptr, disabled))
    fun get_NotificationsDisabled(disabled: CValuesRef<*>?): Int = memScoped { get_NotificationsDisabled(disabled?.getPointer(this)) }
    fun put_NotificationsDisabled(disabled: Short): Int = checkHresult(abiINetFwProfile_13(ptr, disabled))
    fun get_UnicastResponsesToMulticastBroadcastDisabled(disabled: CPointer<*>?): Int = checkHresult(abiINetFwProfile_14(ptr, disabled))
    fun get_UnicastResponsesToMulticastBroadcastDisabled(disabled: CValuesRef<*>?): Int = memScoped { get_UnicastResponsesToMulticastBroadcastDisabled(disabled?.getPointer(this)) }
    fun put_UnicastResponsesToMulticastBroadcastDisabled(disabled: Short): Int = checkHresult(abiINetFwProfile_15(ptr, disabled))
    fun get_RemoteAdminSettings(remoteAdminSettings: CPointer<*>?): Int = checkHresult(abiINetFwProfile_16(ptr, remoteAdminSettings))
    fun get_RemoteAdminSettings(remoteAdminSettings: CValuesRef<*>?): Int = memScoped { get_RemoteAdminSettings(remoteAdminSettings?.getPointer(this)) }
    fun get_IcmpSettings(icmpSettings: CPointer<*>?): Int = checkHresult(abiINetFwProfile_17(ptr, icmpSettings))
    fun get_IcmpSettings(icmpSettings: CValuesRef<*>?): Int = memScoped { get_IcmpSettings(icmpSettings?.getPointer(this)) }
    fun get_GloballyOpenPorts(openPorts: CPointer<*>?): Int = checkHresult(abiINetFwProfile_18(ptr, openPorts))
    fun get_GloballyOpenPorts(openPorts: CValuesRef<*>?): Int = memScoped { get_GloballyOpenPorts(openPorts?.getPointer(this)) }
    fun get_Services(services: CPointer<*>?): Int = checkHresult(abiINetFwProfile_19(ptr, services))
    fun get_Services(services: CValuesRef<*>?): Int = memScoped { get_Services(services?.getPointer(this)) }
    fun get_AuthorizedApplications(apps: CPointer<*>?): Int = checkHresult(abiINetFwProfile_20(ptr, apps))
    fun get_AuthorizedApplications(apps: CValuesRef<*>?): Int = memScoped { get_AuthorizedApplications(apps?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x174a0ddau, 0xe9f9u, 0x449du, 0x993b21ab667ca456uL)
    }
}

interface INetFwProfileImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Type(type: COpaquePointer?): Int
    fun get_FirewallEnabled(enabled: COpaquePointer?): Int
    fun put_FirewallEnabled(enabled: Short): Int
    fun get_ExceptionsNotAllowed(notAllowed: COpaquePointer?): Int
    fun put_ExceptionsNotAllowed(notAllowed: Short): Int
    fun get_NotificationsDisabled(disabled: COpaquePointer?): Int
    fun put_NotificationsDisabled(disabled: Short): Int
    fun get_UnicastResponsesToMulticastBroadcastDisabled(disabled: COpaquePointer?): Int
    fun put_UnicastResponsesToMulticastBroadcastDisabled(disabled: Short): Int
    fun get_RemoteAdminSettings(remoteAdminSettings: COpaquePointer?): Int
    fun get_IcmpSettings(icmpSettings: COpaquePointer?): Int
    fun get_GloballyOpenPorts(openPorts: COpaquePointer?): Int
    fun get_Services(services: COpaquePointer?): Int
    fun get_AuthorizedApplications(apps: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x174a0ddau, 0xe9f9u, 0x449du, 0x993b21ab667ca456uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x174a0ddau, 0xe9f9u, 0x449du, 0x993b21ab667ca456uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwProfileImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetFwProfileImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetFwProfileImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetFwProfileImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwProfileImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwProfileImpl).get_FirewallEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as INetFwProfileImpl).put_FirewallEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwProfileImpl).get_ExceptionsNotAllowed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as INetFwProfileImpl).put_ExceptionsNotAllowed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwProfileImpl).get_NotificationsDisabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as INetFwProfileImpl).put_NotificationsDisabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwProfileImpl).get_UnicastResponsesToMulticastBroadcastDisabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as INetFwProfileImpl).put_UnicastResponsesToMulticastBroadcastDisabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwProfileImpl).get_RemoteAdminSettings(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwProfileImpl).get_IcmpSettings(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwProfileImpl).get_GloballyOpenPorts(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwProfileImpl).get_Services(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwProfileImpl).get_AuthorizedApplications(a0) } },
            ))
        }
    }
}

private fun abiINetFwRemoteAdminSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRemoteAdminSettings_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiINetFwRemoteAdminSettings_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRemoteAdminSettings_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiINetFwRemoteAdminSettings_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRemoteAdminSettings_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRemoteAdminSettings_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRemoteAdminSettings_14(self: COpaquePointer?, a0: Short): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class INetFwRemoteAdminSettings(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_IpVersion(ipVersion: CPointer<*>?): Int = checkHresult(abiINetFwRemoteAdminSettings_7(ptr, ipVersion))
    fun get_IpVersion(ipVersion: CValuesRef<*>?): Int = memScoped { get_IpVersion(ipVersion?.getPointer(this)) }
    fun put_IpVersion(ipVersion: Int): Int = checkHresult(abiINetFwRemoteAdminSettings_8(ptr, ipVersion))
    fun get_Scope(scope: CPointer<*>?): Int = checkHresult(abiINetFwRemoteAdminSettings_9(ptr, scope))
    fun get_Scope(scope: CValuesRef<*>?): Int = memScoped { get_Scope(scope?.getPointer(this)) }
    fun put_Scope(scope: Int): Int = checkHresult(abiINetFwRemoteAdminSettings_10(ptr, scope))
    fun get_RemoteAddresses(remoteAddrs: CPointer<*>?): Int = checkHresult(abiINetFwRemoteAdminSettings_11(ptr, remoteAddrs))
    fun get_RemoteAddresses(remoteAddrs: CValuesRef<*>?): Int = memScoped { get_RemoteAddresses(remoteAddrs?.getPointer(this)) }
    fun put_RemoteAddresses(remoteAddrs: CPointer<*>?): Int = checkHresult(abiINetFwRemoteAdminSettings_12(ptr, remoteAddrs))
    fun put_RemoteAddresses(remoteAddrs: CValuesRef<*>?): Int = memScoped { put_RemoteAddresses(remoteAddrs?.getPointer(this)) }
    fun get_Enabled(enabled: CPointer<*>?): Int = checkHresult(abiINetFwRemoteAdminSettings_13(ptr, enabled))
    fun get_Enabled(enabled: CValuesRef<*>?): Int = memScoped { get_Enabled(enabled?.getPointer(this)) }
    fun put_Enabled(enabled: Short): Int = checkHresult(abiINetFwRemoteAdminSettings_14(ptr, enabled))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd4becddfu, 0x6f73u, 0x4a83u, 0xb8329c66874cd20euL)
    }
}

interface INetFwRemoteAdminSettingsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_IpVersion(ipVersion: COpaquePointer?): Int
    fun put_IpVersion(ipVersion: Int): Int
    fun get_Scope(scope: COpaquePointer?): Int
    fun put_Scope(scope: Int): Int
    fun get_RemoteAddresses(remoteAddrs: COpaquePointer?): Int
    fun put_RemoteAddresses(remoteAddrs: COpaquePointer?): Int
    fun get_Enabled(enabled: COpaquePointer?): Int
    fun put_Enabled(enabled: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd4becddfu, 0x6f73u, 0x4a83u, 0xb8329c66874cd20euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd4becddfu, 0x6f73u, 0x4a83u, 0xb8329c66874cd20euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRemoteAdminSettingsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetFwRemoteAdminSettingsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetFwRemoteAdminSettingsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetFwRemoteAdminSettingsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRemoteAdminSettingsImpl).get_IpVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as INetFwRemoteAdminSettingsImpl).put_IpVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRemoteAdminSettingsImpl).get_Scope(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as INetFwRemoteAdminSettingsImpl).put_Scope(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRemoteAdminSettingsImpl).get_RemoteAddresses(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRemoteAdminSettingsImpl).put_RemoteAddresses(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRemoteAdminSettingsImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as INetFwRemoteAdminSettingsImpl).put_Enabled(a0) } },
            ))
        }
    }
}

private fun abiINetFwRule_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiINetFwRule_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule_28(self: COpaquePointer?, a0: Int): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiINetFwRule_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule_30(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiINetFwRule_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule_34(self: COpaquePointer?, a0: Short): Int = method(self, 34).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiINetFwRule_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule_38(self: COpaquePointer?, a0: Int): Int = method(self, 38).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiINetFwRule_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule_40(self: COpaquePointer?, a0: Short): Int = method(self, 40).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiINetFwRule_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule_42(self: COpaquePointer?, a0: Int): Int = method(self, 42).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class INetFwRule(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(name: CPointer<*>?): Int = checkHresult(abiINetFwRule_7(ptr, name))
    fun get_Name(name: CValuesRef<*>?): Int = memScoped { get_Name(name?.getPointer(this)) }
    fun put_Name(name: CPointer<*>?): Int = checkHresult(abiINetFwRule_8(ptr, name))
    fun put_Name(name: CValuesRef<*>?): Int = memScoped { put_Name(name?.getPointer(this)) }
    fun get_Description(desc: CPointer<*>?): Int = checkHresult(abiINetFwRule_9(ptr, desc))
    fun get_Description(desc: CValuesRef<*>?): Int = memScoped { get_Description(desc?.getPointer(this)) }
    fun put_Description(desc: CPointer<*>?): Int = checkHresult(abiINetFwRule_10(ptr, desc))
    fun put_Description(desc: CValuesRef<*>?): Int = memScoped { put_Description(desc?.getPointer(this)) }
    fun get_ApplicationName(imageFileName: CPointer<*>?): Int = checkHresult(abiINetFwRule_11(ptr, imageFileName))
    fun get_ApplicationName(imageFileName: CValuesRef<*>?): Int = memScoped { get_ApplicationName(imageFileName?.getPointer(this)) }
    fun put_ApplicationName(imageFileName: CPointer<*>?): Int = checkHresult(abiINetFwRule_12(ptr, imageFileName))
    fun put_ApplicationName(imageFileName: CValuesRef<*>?): Int = memScoped { put_ApplicationName(imageFileName?.getPointer(this)) }
    fun get_ServiceName(serviceName: CPointer<*>?): Int = checkHresult(abiINetFwRule_13(ptr, serviceName))
    fun get_ServiceName(serviceName: CValuesRef<*>?): Int = memScoped { get_ServiceName(serviceName?.getPointer(this)) }
    fun put_ServiceName(serviceName: CPointer<*>?): Int = checkHresult(abiINetFwRule_14(ptr, serviceName))
    fun put_ServiceName(serviceName: CValuesRef<*>?): Int = memScoped { put_ServiceName(serviceName?.getPointer(this)) }
    fun get_Protocol(protocol: CPointer<*>?): Int = checkHresult(abiINetFwRule_15(ptr, protocol))
    fun get_Protocol(protocol: CValuesRef<*>?): Int = memScoped { get_Protocol(protocol?.getPointer(this)) }
    fun put_Protocol(protocol: Int): Int = checkHresult(abiINetFwRule_16(ptr, protocol))
    fun get_LocalPorts(portNumbers: CPointer<*>?): Int = checkHresult(abiINetFwRule_17(ptr, portNumbers))
    fun get_LocalPorts(portNumbers: CValuesRef<*>?): Int = memScoped { get_LocalPorts(portNumbers?.getPointer(this)) }
    fun put_LocalPorts(portNumbers: CPointer<*>?): Int = checkHresult(abiINetFwRule_18(ptr, portNumbers))
    fun put_LocalPorts(portNumbers: CValuesRef<*>?): Int = memScoped { put_LocalPorts(portNumbers?.getPointer(this)) }
    fun get_RemotePorts(portNumbers: CPointer<*>?): Int = checkHresult(abiINetFwRule_19(ptr, portNumbers))
    fun get_RemotePorts(portNumbers: CValuesRef<*>?): Int = memScoped { get_RemotePorts(portNumbers?.getPointer(this)) }
    fun put_RemotePorts(portNumbers: CPointer<*>?): Int = checkHresult(abiINetFwRule_20(ptr, portNumbers))
    fun put_RemotePorts(portNumbers: CValuesRef<*>?): Int = memScoped { put_RemotePorts(portNumbers?.getPointer(this)) }
    fun get_LocalAddresses(localAddrs: CPointer<*>?): Int = checkHresult(abiINetFwRule_21(ptr, localAddrs))
    fun get_LocalAddresses(localAddrs: CValuesRef<*>?): Int = memScoped { get_LocalAddresses(localAddrs?.getPointer(this)) }
    fun put_LocalAddresses(localAddrs: CPointer<*>?): Int = checkHresult(abiINetFwRule_22(ptr, localAddrs))
    fun put_LocalAddresses(localAddrs: CValuesRef<*>?): Int = memScoped { put_LocalAddresses(localAddrs?.getPointer(this)) }
    fun get_RemoteAddresses(remoteAddrs: CPointer<*>?): Int = checkHresult(abiINetFwRule_23(ptr, remoteAddrs))
    fun get_RemoteAddresses(remoteAddrs: CValuesRef<*>?): Int = memScoped { get_RemoteAddresses(remoteAddrs?.getPointer(this)) }
    fun put_RemoteAddresses(remoteAddrs: CPointer<*>?): Int = checkHresult(abiINetFwRule_24(ptr, remoteAddrs))
    fun put_RemoteAddresses(remoteAddrs: CValuesRef<*>?): Int = memScoped { put_RemoteAddresses(remoteAddrs?.getPointer(this)) }
    fun get_IcmpTypesAndCodes(icmpTypesAndCodes: CPointer<*>?): Int = checkHresult(abiINetFwRule_25(ptr, icmpTypesAndCodes))
    fun get_IcmpTypesAndCodes(icmpTypesAndCodes: CValuesRef<*>?): Int = memScoped { get_IcmpTypesAndCodes(icmpTypesAndCodes?.getPointer(this)) }
    fun put_IcmpTypesAndCodes(icmpTypesAndCodes: CPointer<*>?): Int = checkHresult(abiINetFwRule_26(ptr, icmpTypesAndCodes))
    fun put_IcmpTypesAndCodes(icmpTypesAndCodes: CValuesRef<*>?): Int = memScoped { put_IcmpTypesAndCodes(icmpTypesAndCodes?.getPointer(this)) }
    fun get_Direction(dir: CPointer<*>?): Int = checkHresult(abiINetFwRule_27(ptr, dir))
    fun get_Direction(dir: CValuesRef<*>?): Int = memScoped { get_Direction(dir?.getPointer(this)) }
    fun put_Direction(dir: Int): Int = checkHresult(abiINetFwRule_28(ptr, dir))
    fun get_Interfaces(interfaces: CPointer<*>?): Int = checkHresult(abiINetFwRule_29(ptr, interfaces))
    fun get_Interfaces(interfaces: CValuesRef<*>?): Int = memScoped { get_Interfaces(interfaces?.getPointer(this)) }
    fun put_Interfaces(interfaces: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiINetFwRule_30(ptr, interfaces))
    fun get_InterfaceTypes(interfaceTypes: CPointer<*>?): Int = checkHresult(abiINetFwRule_31(ptr, interfaceTypes))
    fun get_InterfaceTypes(interfaceTypes: CValuesRef<*>?): Int = memScoped { get_InterfaceTypes(interfaceTypes?.getPointer(this)) }
    fun put_InterfaceTypes(interfaceTypes: CPointer<*>?): Int = checkHresult(abiINetFwRule_32(ptr, interfaceTypes))
    fun put_InterfaceTypes(interfaceTypes: CValuesRef<*>?): Int = memScoped { put_InterfaceTypes(interfaceTypes?.getPointer(this)) }
    fun get_Enabled(enabled: CPointer<*>?): Int = checkHresult(abiINetFwRule_33(ptr, enabled))
    fun get_Enabled(enabled: CValuesRef<*>?): Int = memScoped { get_Enabled(enabled?.getPointer(this)) }
    fun put_Enabled(enabled: Short): Int = checkHresult(abiINetFwRule_34(ptr, enabled))
    fun get_Grouping(context: CPointer<*>?): Int = checkHresult(abiINetFwRule_35(ptr, context))
    fun get_Grouping(context: CValuesRef<*>?): Int = memScoped { get_Grouping(context?.getPointer(this)) }
    fun put_Grouping(context: CPointer<*>?): Int = checkHresult(abiINetFwRule_36(ptr, context))
    fun put_Grouping(context: CValuesRef<*>?): Int = memScoped { put_Grouping(context?.getPointer(this)) }
    fun get_Profiles(profileTypesBitmask: CPointer<*>?): Int = checkHresult(abiINetFwRule_37(ptr, profileTypesBitmask))
    fun get_Profiles(profileTypesBitmask: CValuesRef<*>?): Int = memScoped { get_Profiles(profileTypesBitmask?.getPointer(this)) }
    fun put_Profiles(profileTypesBitmask: Int): Int = checkHresult(abiINetFwRule_38(ptr, profileTypesBitmask))
    fun get_EdgeTraversal(enabled: CPointer<*>?): Int = checkHresult(abiINetFwRule_39(ptr, enabled))
    fun get_EdgeTraversal(enabled: CValuesRef<*>?): Int = memScoped { get_EdgeTraversal(enabled?.getPointer(this)) }
    fun put_EdgeTraversal(enabled: Short): Int = checkHresult(abiINetFwRule_40(ptr, enabled))
    fun get_Action(action: CPointer<*>?): Int = checkHresult(abiINetFwRule_41(ptr, action))
    fun get_Action(action: CValuesRef<*>?): Int = memScoped { get_Action(action?.getPointer(this)) }
    fun put_Action(action: Int): Int = checkHresult(abiINetFwRule_42(ptr, action))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf230d27u, 0xbabau, 0x4e42u, 0xacedf524f22cfce2uL)
    }
}

interface INetFwRuleImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(name: COpaquePointer?): Int
    fun put_Name(name: COpaquePointer?): Int
    fun get_Description(desc: COpaquePointer?): Int
    fun put_Description(desc: COpaquePointer?): Int
    fun get_ApplicationName(imageFileName: COpaquePointer?): Int
    fun put_ApplicationName(imageFileName: COpaquePointer?): Int
    fun get_ServiceName(serviceName: COpaquePointer?): Int
    fun put_ServiceName(serviceName: COpaquePointer?): Int
    fun get_Protocol(protocol: COpaquePointer?): Int
    fun put_Protocol(protocol: Int): Int
    fun get_LocalPorts(portNumbers: COpaquePointer?): Int
    fun put_LocalPorts(portNumbers: COpaquePointer?): Int
    fun get_RemotePorts(portNumbers: COpaquePointer?): Int
    fun put_RemotePorts(portNumbers: COpaquePointer?): Int
    fun get_LocalAddresses(localAddrs: COpaquePointer?): Int
    fun put_LocalAddresses(localAddrs: COpaquePointer?): Int
    fun get_RemoteAddresses(remoteAddrs: COpaquePointer?): Int
    fun put_RemoteAddresses(remoteAddrs: COpaquePointer?): Int
    fun get_IcmpTypesAndCodes(icmpTypesAndCodes: COpaquePointer?): Int
    fun put_IcmpTypesAndCodes(icmpTypesAndCodes: COpaquePointer?): Int
    fun get_Direction(dir: COpaquePointer?): Int
    fun put_Direction(dir: Int): Int
    fun get_Interfaces(interfaces: COpaquePointer?): Int
    fun get_InterfaceTypes(interfaceTypes: COpaquePointer?): Int
    fun put_InterfaceTypes(interfaceTypes: COpaquePointer?): Int
    fun get_Enabled(enabled: COpaquePointer?): Int
    fun put_Enabled(enabled: Short): Int
    fun get_Grouping(context: COpaquePointer?): Int
    fun put_Grouping(context: COpaquePointer?): Int
    fun get_Profiles(profileTypesBitmask: COpaquePointer?): Int
    fun put_Profiles(profileTypesBitmask: Int): Int
    fun get_EdgeTraversal(enabled: COpaquePointer?): Int
    fun put_EdgeTraversal(enabled: Short): Int
    fun get_Action(action: COpaquePointer?): Int
    fun put_Action(action: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf230d27u, 0xbabau, 0x4e42u, 0xacedf524f22cfce2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaf230d27u, 0xbabau, 0x4e42u, 0xacedf524f22cfce2uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRuleImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetFwRuleImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetFwRuleImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetFwRuleImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRuleImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRuleImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRuleImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRuleImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRuleImpl).get_ApplicationName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRuleImpl).put_ApplicationName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRuleImpl).get_ServiceName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRuleImpl).put_ServiceName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRuleImpl).get_Protocol(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as INetFwRuleImpl).put_Protocol(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRuleImpl).get_LocalPorts(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRuleImpl).put_LocalPorts(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRuleImpl).get_RemotePorts(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRuleImpl).put_RemotePorts(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRuleImpl).get_LocalAddresses(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRuleImpl).put_LocalAddresses(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRuleImpl).get_RemoteAddresses(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRuleImpl).put_RemoteAddresses(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRuleImpl).get_IcmpTypesAndCodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRuleImpl).put_IcmpTypesAndCodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRuleImpl).get_Direction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as INetFwRuleImpl).put_Direction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRuleImpl).get_Interfaces(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRuleImpl).get_InterfaceTypes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRuleImpl).put_InterfaceTypes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRuleImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as INetFwRuleImpl).put_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRuleImpl).get_Grouping(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRuleImpl).put_Grouping(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRuleImpl).get_Profiles(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as INetFwRuleImpl).put_Profiles(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRuleImpl).get_EdgeTraversal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as INetFwRuleImpl).put_EdgeTraversal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRuleImpl).get_Action(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as INetFwRuleImpl).put_Action(a0) } },
            ))
        }
    }
}

private fun abiINetFwRule2_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule2_44(self: COpaquePointer?, a0: Int): Int = method(self, 44).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class INetFwRule2(ptr: COpaquePointer) : INetFwRule(ptr) {
    fun get_EdgeTraversalOptions(lOptions: CPointer<*>?): Int = checkHresult(abiINetFwRule2_43(ptr, lOptions))
    fun get_EdgeTraversalOptions(lOptions: CValuesRef<*>?): Int = memScoped { get_EdgeTraversalOptions(lOptions?.getPointer(this)) }
    fun put_EdgeTraversalOptions(lOptions: Int): Int = checkHresult(abiINetFwRule2_44(ptr, lOptions))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c27c8dau, 0x189bu, 0x4ddeu, 0x89f78b39a316782cuL)
    }
}

interface INetFwRule2Impl : INetFwRuleImpl {
    fun get_EdgeTraversalOptions(lOptions: COpaquePointer?): Int
    fun put_EdgeTraversalOptions(lOptions: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c27c8dau, 0x189bu, 0x4ddeu, 0x89f78b39a316782cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9c27c8dau, 0x189bu, 0x4ddeu, 0x89f78b39a316782cuL), guidOf(0xaf230d27u, 0xbabau, 0x4e42u, 0xacedf524f22cfce2uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).get_ApplicationName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).put_ApplicationName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).get_ServiceName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).put_ServiceName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).get_Protocol(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as INetFwRule2Impl).put_Protocol(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).get_LocalPorts(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).put_LocalPorts(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).get_RemotePorts(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).put_RemotePorts(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).get_LocalAddresses(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).put_LocalAddresses(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).get_RemoteAddresses(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).put_RemoteAddresses(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).get_IcmpTypesAndCodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).put_IcmpTypesAndCodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).get_Direction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as INetFwRule2Impl).put_Direction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).get_Interfaces(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).get_InterfaceTypes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).put_InterfaceTypes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as INetFwRule2Impl).put_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).get_Grouping(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).put_Grouping(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).get_Profiles(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as INetFwRule2Impl).put_Profiles(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).get_EdgeTraversal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as INetFwRule2Impl).put_EdgeTraversal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).get_Action(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as INetFwRule2Impl).put_Action(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule2Impl).get_EdgeTraversalOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as INetFwRule2Impl).put_EdgeTraversalOptions(a0) } },
            ))
        }
    }
}

private fun abiINetFwRule3_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule3_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule3_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule3_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule3_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule3_50(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule3_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule3_52(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule3_53(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule3_54(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule3_55(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRule3_56(self: COpaquePointer?, a0: Int): Int = method(self, 56).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class INetFwRule3(ptr: COpaquePointer) : INetFwRule2(ptr) {
    fun get_LocalAppPackageId(wszPackageId: CPointer<*>?): Int = checkHresult(abiINetFwRule3_45(ptr, wszPackageId))
    fun get_LocalAppPackageId(wszPackageId: CValuesRef<*>?): Int = memScoped { get_LocalAppPackageId(wszPackageId?.getPointer(this)) }
    fun put_LocalAppPackageId(wszPackageId: CPointer<*>?): Int = checkHresult(abiINetFwRule3_46(ptr, wszPackageId))
    fun put_LocalAppPackageId(wszPackageId: CValuesRef<*>?): Int = memScoped { put_LocalAppPackageId(wszPackageId?.getPointer(this)) }
    fun get_LocalUserOwner(wszUserOwner: CPointer<*>?): Int = checkHresult(abiINetFwRule3_47(ptr, wszUserOwner))
    fun get_LocalUserOwner(wszUserOwner: CValuesRef<*>?): Int = memScoped { get_LocalUserOwner(wszUserOwner?.getPointer(this)) }
    fun put_LocalUserOwner(wszUserOwner: CPointer<*>?): Int = checkHresult(abiINetFwRule3_48(ptr, wszUserOwner))
    fun put_LocalUserOwner(wszUserOwner: CValuesRef<*>?): Int = memScoped { put_LocalUserOwner(wszUserOwner?.getPointer(this)) }
    fun get_LocalUserAuthorizedList(wszUserAuthList: CPointer<*>?): Int = checkHresult(abiINetFwRule3_49(ptr, wszUserAuthList))
    fun get_LocalUserAuthorizedList(wszUserAuthList: CValuesRef<*>?): Int = memScoped { get_LocalUserAuthorizedList(wszUserAuthList?.getPointer(this)) }
    fun put_LocalUserAuthorizedList(wszUserAuthList: CPointer<*>?): Int = checkHresult(abiINetFwRule3_50(ptr, wszUserAuthList))
    fun put_LocalUserAuthorizedList(wszUserAuthList: CValuesRef<*>?): Int = memScoped { put_LocalUserAuthorizedList(wszUserAuthList?.getPointer(this)) }
    fun get_RemoteUserAuthorizedList(wszUserAuthList: CPointer<*>?): Int = checkHresult(abiINetFwRule3_51(ptr, wszUserAuthList))
    fun get_RemoteUserAuthorizedList(wszUserAuthList: CValuesRef<*>?): Int = memScoped { get_RemoteUserAuthorizedList(wszUserAuthList?.getPointer(this)) }
    fun put_RemoteUserAuthorizedList(wszUserAuthList: CPointer<*>?): Int = checkHresult(abiINetFwRule3_52(ptr, wszUserAuthList))
    fun put_RemoteUserAuthorizedList(wszUserAuthList: CValuesRef<*>?): Int = memScoped { put_RemoteUserAuthorizedList(wszUserAuthList?.getPointer(this)) }
    fun get_RemoteMachineAuthorizedList(wszUserAuthList: CPointer<*>?): Int = checkHresult(abiINetFwRule3_53(ptr, wszUserAuthList))
    fun get_RemoteMachineAuthorizedList(wszUserAuthList: CValuesRef<*>?): Int = memScoped { get_RemoteMachineAuthorizedList(wszUserAuthList?.getPointer(this)) }
    fun put_RemoteMachineAuthorizedList(wszUserAuthList: CPointer<*>?): Int = checkHresult(abiINetFwRule3_54(ptr, wszUserAuthList))
    fun put_RemoteMachineAuthorizedList(wszUserAuthList: CValuesRef<*>?): Int = memScoped { put_RemoteMachineAuthorizedList(wszUserAuthList?.getPointer(this)) }
    fun get_SecureFlags(lOptions: CPointer<*>?): Int = checkHresult(abiINetFwRule3_55(ptr, lOptions))
    fun get_SecureFlags(lOptions: CValuesRef<*>?): Int = memScoped { get_SecureFlags(lOptions?.getPointer(this)) }
    fun put_SecureFlags(lOptions: Int): Int = checkHresult(abiINetFwRule3_56(ptr, lOptions))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb21563ffu, 0xd696u, 0x4222u, 0xab464e89b73ab34auL)
    }
}

interface INetFwRule3Impl : INetFwRule2Impl {
    fun get_LocalAppPackageId(wszPackageId: COpaquePointer?): Int
    fun put_LocalAppPackageId(wszPackageId: COpaquePointer?): Int
    fun get_LocalUserOwner(wszUserOwner: COpaquePointer?): Int
    fun put_LocalUserOwner(wszUserOwner: COpaquePointer?): Int
    fun get_LocalUserAuthorizedList(wszUserAuthList: COpaquePointer?): Int
    fun put_LocalUserAuthorizedList(wszUserAuthList: COpaquePointer?): Int
    fun get_RemoteUserAuthorizedList(wszUserAuthList: COpaquePointer?): Int
    fun put_RemoteUserAuthorizedList(wszUserAuthList: COpaquePointer?): Int
    fun get_RemoteMachineAuthorizedList(wszUserAuthList: COpaquePointer?): Int
    fun put_RemoteMachineAuthorizedList(wszUserAuthList: COpaquePointer?): Int
    fun get_SecureFlags(lOptions: COpaquePointer?): Int
    fun put_SecureFlags(lOptions: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb21563ffu, 0xd696u, 0x4222u, 0xab464e89b73ab34auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb21563ffu, 0xd696u, 0x4222u, 0xab464e89b73ab34auL), guidOf(0x9c27c8dau, 0x189bu, 0x4ddeu, 0x89f78b39a316782cuL), guidOf(0xaf230d27u, 0xbabau, 0x4e42u, 0xacedf524f22cfce2uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).get_ApplicationName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).put_ApplicationName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).get_ServiceName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).put_ServiceName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).get_Protocol(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as INetFwRule3Impl).put_Protocol(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).get_LocalPorts(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).put_LocalPorts(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).get_RemotePorts(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).put_RemotePorts(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).get_LocalAddresses(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).put_LocalAddresses(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).get_RemoteAddresses(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).put_RemoteAddresses(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).get_IcmpTypesAndCodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).put_IcmpTypesAndCodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).get_Direction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as INetFwRule3Impl).put_Direction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).get_Interfaces(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).get_InterfaceTypes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).put_InterfaceTypes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as INetFwRule3Impl).put_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).get_Grouping(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).put_Grouping(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).get_Profiles(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as INetFwRule3Impl).put_Profiles(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).get_EdgeTraversal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as INetFwRule3Impl).put_EdgeTraversal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).get_Action(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as INetFwRule3Impl).put_Action(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).get_EdgeTraversalOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as INetFwRule3Impl).put_EdgeTraversalOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).get_LocalAppPackageId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).put_LocalAppPackageId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).get_LocalUserOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).put_LocalUserOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).get_LocalUserAuthorizedList(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).put_LocalUserAuthorizedList(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).get_RemoteUserAuthorizedList(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).put_RemoteUserAuthorizedList(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).get_RemoteMachineAuthorizedList(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).put_RemoteMachineAuthorizedList(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRule3Impl).get_SecureFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as INetFwRule3Impl).put_SecureFlags(a0) } },
            ))
        }
    }
}

private fun abiINetFwRules_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRules_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRules_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwRules_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINetFwRules_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class INetFwRules(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(count: CPointer<*>?): Int = checkHresult(abiINetFwRules_7(ptr, count))
    fun get_Count(count: CValuesRef<*>?): Int = memScoped { get_Count(count?.getPointer(this)) }
    fun Add(rule: CPointer<*>?): Int = checkHresult(abiINetFwRules_8(ptr, rule))
    fun Add(rule: CValuesRef<*>?): Int = memScoped { Add(rule?.getPointer(this)) }
    fun Remove(name: CPointer<*>?): Int = checkHresult(abiINetFwRules_9(ptr, name))
    fun Remove(name: CValuesRef<*>?): Int = memScoped { Remove(name?.getPointer(this)) }
    fun Item(name: CPointer<*>?, rule: CPointer<*>?): Int = checkHresult(abiINetFwRules_10(ptr, name, rule))
    fun Item(name: CValuesRef<*>?, rule: CValuesRef<*>?): Int = memScoped { Item(name?.getPointer(this), rule?.getPointer(this)) }
    fun get__NewEnum(newEnum: CPointer<*>?): Int = checkHresult(abiINetFwRules_11(ptr, newEnum))
    fun get__NewEnum(newEnum: CValuesRef<*>?): Int = memScoped { get__NewEnum(newEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c4c6277u, 0x5027u, 0x441eu, 0xafaeca1f542da009uL)
    }
}

interface INetFwRulesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(count: COpaquePointer?): Int
    fun Add(rule: COpaquePointer?): Int
    fun Remove(name: COpaquePointer?): Int
    fun Item(name: COpaquePointer?, rule: COpaquePointer?): Int
    fun get__NewEnum(newEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c4c6277u, 0x5027u, 0x441eu, 0xafaeca1f542da009uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9c4c6277u, 0x5027u, 0x441eu, 0xafaeca1f542da009uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRulesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetFwRulesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetFwRulesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetFwRulesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRulesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRulesImpl).Add(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRulesImpl).Remove(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as INetFwRulesImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwRulesImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiINetFwService_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwService_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwService_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwService_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwService_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiINetFwService_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwService_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiINetFwService_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwService_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwService_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwService_17(self: COpaquePointer?, a0: Short): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiINetFwService_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class INetFwService(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(name: CPointer<*>?): Int = checkHresult(abiINetFwService_7(ptr, name))
    fun get_Name(name: CValuesRef<*>?): Int = memScoped { get_Name(name?.getPointer(this)) }
    fun get_Type(type: CPointer<*>?): Int = checkHresult(abiINetFwService_8(ptr, type))
    fun get_Type(type: CValuesRef<*>?): Int = memScoped { get_Type(type?.getPointer(this)) }
    fun get_Customized(customized: CPointer<*>?): Int = checkHresult(abiINetFwService_9(ptr, customized))
    fun get_Customized(customized: CValuesRef<*>?): Int = memScoped { get_Customized(customized?.getPointer(this)) }
    fun get_IpVersion(ipVersion: CPointer<*>?): Int = checkHresult(abiINetFwService_10(ptr, ipVersion))
    fun get_IpVersion(ipVersion: CValuesRef<*>?): Int = memScoped { get_IpVersion(ipVersion?.getPointer(this)) }
    fun put_IpVersion(ipVersion: Int): Int = checkHresult(abiINetFwService_11(ptr, ipVersion))
    fun get_Scope(scope: CPointer<*>?): Int = checkHresult(abiINetFwService_12(ptr, scope))
    fun get_Scope(scope: CValuesRef<*>?): Int = memScoped { get_Scope(scope?.getPointer(this)) }
    fun put_Scope(scope: Int): Int = checkHresult(abiINetFwService_13(ptr, scope))
    fun get_RemoteAddresses(remoteAddrs: CPointer<*>?): Int = checkHresult(abiINetFwService_14(ptr, remoteAddrs))
    fun get_RemoteAddresses(remoteAddrs: CValuesRef<*>?): Int = memScoped { get_RemoteAddresses(remoteAddrs?.getPointer(this)) }
    fun put_RemoteAddresses(remoteAddrs: CPointer<*>?): Int = checkHresult(abiINetFwService_15(ptr, remoteAddrs))
    fun put_RemoteAddresses(remoteAddrs: CValuesRef<*>?): Int = memScoped { put_RemoteAddresses(remoteAddrs?.getPointer(this)) }
    fun get_Enabled(enabled: CPointer<*>?): Int = checkHresult(abiINetFwService_16(ptr, enabled))
    fun get_Enabled(enabled: CValuesRef<*>?): Int = memScoped { get_Enabled(enabled?.getPointer(this)) }
    fun put_Enabled(enabled: Short): Int = checkHresult(abiINetFwService_17(ptr, enabled))
    fun get_GloballyOpenPorts(openPorts: CPointer<*>?): Int = checkHresult(abiINetFwService_18(ptr, openPorts))
    fun get_GloballyOpenPorts(openPorts: CValuesRef<*>?): Int = memScoped { get_GloballyOpenPorts(openPorts?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79fd57c8u, 0x908eu, 0x4a36u, 0x9888d5b3f0a444cfuL)
    }
}

interface INetFwServiceImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(name: COpaquePointer?): Int
    fun get_Type(type: COpaquePointer?): Int
    fun get_Customized(customized: COpaquePointer?): Int
    fun get_IpVersion(ipVersion: COpaquePointer?): Int
    fun put_IpVersion(ipVersion: Int): Int
    fun get_Scope(scope: COpaquePointer?): Int
    fun put_Scope(scope: Int): Int
    fun get_RemoteAddresses(remoteAddrs: COpaquePointer?): Int
    fun put_RemoteAddresses(remoteAddrs: COpaquePointer?): Int
    fun get_Enabled(enabled: COpaquePointer?): Int
    fun put_Enabled(enabled: Short): Int
    fun get_GloballyOpenPorts(openPorts: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79fd57c8u, 0x908eu, 0x4a36u, 0x9888d5b3f0a444cfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79fd57c8u, 0x908eu, 0x4a36u, 0x9888d5b3f0a444cfuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwServiceImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetFwServiceImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetFwServiceImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetFwServiceImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwServiceImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwServiceImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwServiceImpl).get_Customized(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwServiceImpl).get_IpVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as INetFwServiceImpl).put_IpVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwServiceImpl).get_Scope(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as INetFwServiceImpl).put_Scope(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwServiceImpl).get_RemoteAddresses(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwServiceImpl).put_RemoteAddresses(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwServiceImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as INetFwServiceImpl).put_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwServiceImpl).get_GloballyOpenPorts(a0) } },
            ))
        }
    }
}

private fun abiINetFwServiceRestriction_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Short, a3: Short): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt())

private fun abiINetFwServiceRestriction_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiINetFwServiceRestriction_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class INetFwServiceRestriction(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun RestrictService(serviceName: CPointer<*>?, appName: CPointer<*>?, restrictService: Short, serviceSidRestricted: Short): Int = checkHresult(abiINetFwServiceRestriction_7(ptr, serviceName, appName, restrictService, serviceSidRestricted))
    fun RestrictService(serviceName: CValuesRef<*>?, appName: CValuesRef<*>?, restrictService: Short, serviceSidRestricted: Short): Int = memScoped { RestrictService(serviceName?.getPointer(this), appName?.getPointer(this), restrictService, serviceSidRestricted) }
    fun ServiceRestricted(serviceName: CPointer<*>?, appName: CPointer<*>?, serviceRestricted: CPointer<*>?): Int = checkHresult(abiINetFwServiceRestriction_8(ptr, serviceName, appName, serviceRestricted))
    fun ServiceRestricted(serviceName: CValuesRef<*>?, appName: CValuesRef<*>?, serviceRestricted: CValuesRef<*>?): Int = memScoped { ServiceRestricted(serviceName?.getPointer(this), appName?.getPointer(this), serviceRestricted?.getPointer(this)) }
    fun get_Rules(rules: CPointer<*>?): Int = checkHresult(abiINetFwServiceRestriction_9(ptr, rules))
    fun get_Rules(rules: CValuesRef<*>?): Int = memScoped { get_Rules(rules?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8267bbe3u, 0xf890u, 0x491cu, 0xb7b62db1ef0e5d2buL)
    }
}

interface INetFwServiceRestrictionImpl : windows.win32.system.com.IDispatchImpl {
    fun RestrictService(serviceName: COpaquePointer?, appName: COpaquePointer?, restrictService: Short, serviceSidRestricted: Short): Int
    fun ServiceRestricted(serviceName: COpaquePointer?, appName: COpaquePointer?, serviceRestricted: COpaquePointer?): Int
    fun get_Rules(rules: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8267bbe3u, 0xf890u, 0x491cu, 0xb7b62db1ef0e5d2buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8267bbe3u, 0xf890u, 0x491cu, 0xb7b62db1ef0e5d2buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwServiceRestrictionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetFwServiceRestrictionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetFwServiceRestrictionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetFwServiceRestrictionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Short, a3: Short -> implemented(self) { (it as INetFwServiceRestrictionImpl).RestrictService(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as INetFwServiceRestrictionImpl).ServiceRestricted(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwServiceRestrictionImpl).get_Rules(a0) } },
            ))
        }
    }
}

private fun abiINetFwServices_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetFwServices_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiINetFwServices_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class INetFwServices(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(count: CPointer<*>?): Int = checkHresult(abiINetFwServices_7(ptr, count))
    fun get_Count(count: CValuesRef<*>?): Int = memScoped { get_Count(count?.getPointer(this)) }
    fun Item(svcType: Int, service: CPointer<*>?): Int = checkHresult(abiINetFwServices_8(ptr, svcType, service))
    fun Item(svcType: Int, service: CValuesRef<*>?): Int = memScoped { Item(svcType, service?.getPointer(this)) }
    fun get__NewEnum(newEnum: CPointer<*>?): Int = checkHresult(abiINetFwServices_9(ptr, newEnum))
    fun get__NewEnum(newEnum: CValuesRef<*>?): Int = memScoped { get__NewEnum(newEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79649bb4u, 0x903eu, 0x421bu, 0x94c979848e79f6eeuL)
    }
}

interface INetFwServicesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(count: COpaquePointer?): Int
    fun Item(svcType: Int, service: COpaquePointer?): Int
    fun get__NewEnum(newEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79649bb4u, 0x903eu, 0x421bu, 0x94c979848e79f6eeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79649bb4u, 0x903eu, 0x421bu, 0x94c979848e79f6eeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwServicesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetFwServicesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetFwServicesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetFwServicesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwServicesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as INetFwServicesImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetFwServicesImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiINetSharingConfiguration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetSharingConfiguration_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetSharingConfiguration_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiINetSharingConfiguration_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiINetSharingConfiguration_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetSharingConfiguration_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiINetSharingConfiguration_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiINetSharingConfiguration_14(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiINetSharingConfiguration_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: UShort, a3: UShort, a4: UInt, a5: CPointer<*>?, a6: Int, a7: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toInt(), a4.toInt(), address(a5), a6, address(a7))

private fun abiINetSharingConfiguration_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class INetSharingConfiguration(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_SharingEnabled(pbEnabled: CPointer<*>?): Int = checkHresult(abiINetSharingConfiguration_7(ptr, pbEnabled))
    fun get_SharingEnabled(pbEnabled: CValuesRef<*>?): Int = memScoped { get_SharingEnabled(pbEnabled?.getPointer(this)) }
    fun get_SharingConnectionType(pType: CPointer<*>?): Int = checkHresult(abiINetSharingConfiguration_8(ptr, pType))
    fun get_SharingConnectionType(pType: CValuesRef<*>?): Int = memScoped { get_SharingConnectionType(pType?.getPointer(this)) }
    fun DisableSharing(): Int = checkHresult(abiINetSharingConfiguration_9(ptr))
    fun EnableSharing(Type: Int): Int = checkHresult(abiINetSharingConfiguration_10(ptr, Type))
    fun get_InternetFirewallEnabled(pbEnabled: CPointer<*>?): Int = checkHresult(abiINetSharingConfiguration_11(ptr, pbEnabled))
    fun get_InternetFirewallEnabled(pbEnabled: CValuesRef<*>?): Int = memScoped { get_InternetFirewallEnabled(pbEnabled?.getPointer(this)) }
    fun DisableInternetFirewall(): Int = checkHresult(abiINetSharingConfiguration_12(ptr))
    fun EnableInternetFirewall(): Int = checkHresult(abiINetSharingConfiguration_13(ptr))
    fun get_EnumPortMappings(Flags: Int, ppColl: CPointer<*>?): Int = checkHresult(abiINetSharingConfiguration_14(ptr, Flags, ppColl))
    fun get_EnumPortMappings(Flags: Int, ppColl: CValuesRef<*>?): Int = memScoped { get_EnumPortMappings(Flags, ppColl?.getPointer(this)) }
    fun AddPortMapping(bstrName: CPointer<*>?, ucIPProtocol: UByte, usExternalPort: UShort, usInternalPort: UShort, dwOptions: UInt, bstrTargetNameOrIPAddress: CPointer<*>?, eTargetType: Int, ppMapping: CPointer<*>?): Int = checkHresult(abiINetSharingConfiguration_15(ptr, bstrName, ucIPProtocol, usExternalPort, usInternalPort, dwOptions, bstrTargetNameOrIPAddress, eTargetType, ppMapping))
    fun AddPortMapping(bstrName: CValuesRef<*>?, ucIPProtocol: UByte, usExternalPort: UShort, usInternalPort: UShort, dwOptions: UInt, bstrTargetNameOrIPAddress: CValuesRef<*>?, eTargetType: Int, ppMapping: CValuesRef<*>?): Int = memScoped { AddPortMapping(bstrName?.getPointer(this), ucIPProtocol, usExternalPort, usInternalPort, dwOptions, bstrTargetNameOrIPAddress?.getPointer(this), eTargetType, ppMapping?.getPointer(this)) }
    fun RemovePortMapping(pMapping: CPointer<*>?): Int = checkHresult(abiINetSharingConfiguration_16(ptr, pMapping))
    fun RemovePortMapping(pMapping: CValuesRef<*>?): Int = memScoped { RemovePortMapping(pMapping?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc08956b6u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL)
    }
}

interface INetSharingConfigurationImpl : windows.win32.system.com.IDispatchImpl {
    fun get_SharingEnabled(pbEnabled: COpaquePointer?): Int
    fun get_SharingConnectionType(pType: COpaquePointer?): Int
    fun DisableSharing(): Int
    fun EnableSharing(Type: Int): Int
    fun get_InternetFirewallEnabled(pbEnabled: COpaquePointer?): Int
    fun DisableInternetFirewall(): Int
    fun EnableInternetFirewall(): Int
    fun get_EnumPortMappings(Flags: Int, ppColl: COpaquePointer?): Int
    fun AddPortMapping(bstrName: COpaquePointer?, ucIPProtocol: UByte, usExternalPort: UShort, usInternalPort: UShort, dwOptions: UInt, bstrTargetNameOrIPAddress: COpaquePointer?, eTargetType: Int, ppMapping: COpaquePointer?): Int
    fun RemovePortMapping(pMapping: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc08956b6u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc08956b6u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetSharingConfigurationImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetSharingConfigurationImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetSharingConfigurationImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetSharingConfigurationImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetSharingConfigurationImpl).get_SharingEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetSharingConfigurationImpl).get_SharingConnectionType(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as INetSharingConfigurationImpl).DisableSharing() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as INetSharingConfigurationImpl).EnableSharing(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetSharingConfigurationImpl).get_InternetFirewallEnabled(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as INetSharingConfigurationImpl).DisableInternetFirewall() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as INetSharingConfigurationImpl).EnableInternetFirewall() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as INetSharingConfigurationImpl).get_EnumPortMappings(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UByte, a2: UShort, a3: UShort, a4: UInt, a5: COpaquePointer?, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as INetSharingConfigurationImpl).AddPortMapping(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetSharingConfigurationImpl).RemovePortMapping(a0) } },
            ))
        }
    }
}

private fun abiINetSharingEveryConnectionCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetSharingEveryConnectionCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class INetSharingEveryConnectionCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(pVal: CPointer<*>?): Int = checkHresult(abiINetSharingEveryConnectionCollection_7(ptr, pVal))
    fun get__NewEnum(pVal: CValuesRef<*>?): Int = memScoped { get__NewEnum(pVal?.getPointer(this)) }
    fun get_Count(pVal: CPointer<*>?): Int = checkHresult(abiINetSharingEveryConnectionCollection_8(ptr, pVal))
    fun get_Count(pVal: CValuesRef<*>?): Int = memScoped { get_Count(pVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33c4643cu, 0x7811u, 0x46fau, 0xa89a768597bd7223uL)
    }
}

interface INetSharingEveryConnectionCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(pVal: COpaquePointer?): Int
    fun get_Count(pVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33c4643cu, 0x7811u, 0x46fau, 0xa89a768597bd7223uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x33c4643cu, 0x7811u, 0x46fau, 0xa89a768597bd7223uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetSharingEveryConnectionCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetSharingEveryConnectionCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetSharingEveryConnectionCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetSharingEveryConnectionCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetSharingEveryConnectionCollectionImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetSharingEveryConnectionCollectionImpl).get_Count(a0) } },
            ))
        }
    }
}

private fun abiINetSharingManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetSharingManager_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiINetSharingManager_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiINetSharingManager_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINetSharingManager_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetSharingManager_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class INetSharingManager(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_SharingInstalled(pbInstalled: CPointer<*>?): Int = checkHresult(abiINetSharingManager_7(ptr, pbInstalled))
    fun get_SharingInstalled(pbInstalled: CValuesRef<*>?): Int = memScoped { get_SharingInstalled(pbInstalled?.getPointer(this)) }
    fun get_EnumPublicConnections(Flags: Int, ppColl: CPointer<*>?): Int = checkHresult(abiINetSharingManager_8(ptr, Flags, ppColl))
    fun get_EnumPublicConnections(Flags: Int, ppColl: CValuesRef<*>?): Int = memScoped { get_EnumPublicConnections(Flags, ppColl?.getPointer(this)) }
    fun get_EnumPrivateConnections(Flags: Int, ppColl: CPointer<*>?): Int = checkHresult(abiINetSharingManager_9(ptr, Flags, ppColl))
    fun get_EnumPrivateConnections(Flags: Int, ppColl: CValuesRef<*>?): Int = memScoped { get_EnumPrivateConnections(Flags, ppColl?.getPointer(this)) }
    fun get_INetSharingConfigurationForINetConnection(pNetConnection: CPointer<*>?, ppNetSharingConfiguration: CPointer<*>?): Int = checkHresult(abiINetSharingManager_10(ptr, pNetConnection, ppNetSharingConfiguration))
    fun get_INetSharingConfigurationForINetConnection(pNetConnection: CValuesRef<*>?, ppNetSharingConfiguration: CValuesRef<*>?): Int = memScoped { get_INetSharingConfigurationForINetConnection(pNetConnection?.getPointer(this), ppNetSharingConfiguration?.getPointer(this)) }
    fun get_EnumEveryConnection(ppColl: CPointer<*>?): Int = checkHresult(abiINetSharingManager_11(ptr, ppColl))
    fun get_EnumEveryConnection(ppColl: CValuesRef<*>?): Int = memScoped { get_EnumEveryConnection(ppColl?.getPointer(this)) }
    fun get_NetConnectionProps(pNetConnection: CPointer<*>?, ppProps: CPointer<*>?): Int = checkHresult(abiINetSharingManager_12(ptr, pNetConnection, ppProps))
    fun get_NetConnectionProps(pNetConnection: CValuesRef<*>?, ppProps: CValuesRef<*>?): Int = memScoped { get_NetConnectionProps(pNetConnection?.getPointer(this), ppProps?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc08956b7u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL)
    }
}

interface INetSharingManagerImpl : windows.win32.system.com.IDispatchImpl {
    fun get_SharingInstalled(pbInstalled: COpaquePointer?): Int
    fun get_EnumPublicConnections(Flags: Int, ppColl: COpaquePointer?): Int
    fun get_EnumPrivateConnections(Flags: Int, ppColl: COpaquePointer?): Int
    fun get_INetSharingConfigurationForINetConnection(pNetConnection: COpaquePointer?, ppNetSharingConfiguration: COpaquePointer?): Int
    fun get_EnumEveryConnection(ppColl: COpaquePointer?): Int
    fun get_NetConnectionProps(pNetConnection: COpaquePointer?, ppProps: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc08956b7u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc08956b7u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetSharingManagerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetSharingManagerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetSharingManagerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetSharingManagerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetSharingManagerImpl).get_SharingInstalled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as INetSharingManagerImpl).get_EnumPublicConnections(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as INetSharingManagerImpl).get_EnumPrivateConnections(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as INetSharingManagerImpl).get_INetSharingConfigurationForINetConnection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetSharingManagerImpl).get_EnumEveryConnection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as INetSharingManagerImpl).get_NetConnectionProps(a0, a1) } },
            ))
        }
    }
}

private fun abiINetSharingPortMapping_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiINetSharingPortMapping_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiINetSharingPortMapping_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetSharingPortMapping_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class INetSharingPortMapping(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Disable(): Int = checkHresult(abiINetSharingPortMapping_7(ptr))
    fun Enable(): Int = checkHresult(abiINetSharingPortMapping_8(ptr))
    fun get_Properties(ppNSPMP: CPointer<*>?): Int = checkHresult(abiINetSharingPortMapping_9(ptr, ppNSPMP))
    fun get_Properties(ppNSPMP: CValuesRef<*>?): Int = memScoped { get_Properties(ppNSPMP?.getPointer(this)) }
    fun Delete(): Int = checkHresult(abiINetSharingPortMapping_10(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc08956b1u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL)
    }
}

interface INetSharingPortMappingImpl : windows.win32.system.com.IDispatchImpl {
    fun Disable(): Int
    fun Enable(): Int
    fun get_Properties(ppNSPMP: COpaquePointer?): Int
    fun Delete(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc08956b1u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc08956b1u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetSharingPortMappingImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetSharingPortMappingImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetSharingPortMappingImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetSharingPortMappingImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as INetSharingPortMappingImpl).Disable() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as INetSharingPortMappingImpl).Enable() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetSharingPortMappingImpl).get_Properties(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as INetSharingPortMappingImpl).Delete() } },
            ))
        }
    }
}

private fun abiINetSharingPortMappingCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetSharingPortMappingCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class INetSharingPortMappingCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(pVal: CPointer<*>?): Int = checkHresult(abiINetSharingPortMappingCollection_7(ptr, pVal))
    fun get__NewEnum(pVal: CValuesRef<*>?): Int = memScoped { get__NewEnum(pVal?.getPointer(this)) }
    fun get_Count(pVal: CPointer<*>?): Int = checkHresult(abiINetSharingPortMappingCollection_8(ptr, pVal))
    fun get_Count(pVal: CValuesRef<*>?): Int = memScoped { get_Count(pVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e4a2deu, 0xda20u, 0x4e34u, 0x89c8ac22275a010buL)
    }
}

interface INetSharingPortMappingCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(pVal: COpaquePointer?): Int
    fun get_Count(pVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e4a2deu, 0xda20u, 0x4e34u, 0x89c8ac22275a010buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2e4a2deu, 0xda20u, 0x4e34u, 0x89c8ac22275a010buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetSharingPortMappingCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetSharingPortMappingCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetSharingPortMappingCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetSharingPortMappingCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetSharingPortMappingCollectionImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetSharingPortMappingCollectionImpl).get_Count(a0) } },
            ))
        }
    }
}

private fun abiINetSharingPortMappingProps_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetSharingPortMappingProps_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetSharingPortMappingProps_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetSharingPortMappingProps_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetSharingPortMappingProps_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetSharingPortMappingProps_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetSharingPortMappingProps_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetSharingPortMappingProps_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class INetSharingPortMappingProps(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(pbstrName: CPointer<*>?): Int = checkHresult(abiINetSharingPortMappingProps_7(ptr, pbstrName))
    fun get_Name(pbstrName: CValuesRef<*>?): Int = memScoped { get_Name(pbstrName?.getPointer(this)) }
    fun get_IPProtocol(pucIPProt: CPointer<*>?): Int = checkHresult(abiINetSharingPortMappingProps_8(ptr, pucIPProt))
    fun get_IPProtocol(pucIPProt: CValuesRef<*>?): Int = memScoped { get_IPProtocol(pucIPProt?.getPointer(this)) }
    fun get_ExternalPort(pusPort: CPointer<*>?): Int = checkHresult(abiINetSharingPortMappingProps_9(ptr, pusPort))
    fun get_ExternalPort(pusPort: CValuesRef<*>?): Int = memScoped { get_ExternalPort(pusPort?.getPointer(this)) }
    fun get_InternalPort(pusPort: CPointer<*>?): Int = checkHresult(abiINetSharingPortMappingProps_10(ptr, pusPort))
    fun get_InternalPort(pusPort: CValuesRef<*>?): Int = memScoped { get_InternalPort(pusPort?.getPointer(this)) }
    fun get_Options(pdwOptions: CPointer<*>?): Int = checkHresult(abiINetSharingPortMappingProps_11(ptr, pdwOptions))
    fun get_Options(pdwOptions: CValuesRef<*>?): Int = memScoped { get_Options(pdwOptions?.getPointer(this)) }
    fun get_TargetName(pbstrTargetName: CPointer<*>?): Int = checkHresult(abiINetSharingPortMappingProps_12(ptr, pbstrTargetName))
    fun get_TargetName(pbstrTargetName: CValuesRef<*>?): Int = memScoped { get_TargetName(pbstrTargetName?.getPointer(this)) }
    fun get_TargetIPAddress(pbstrTargetIPAddress: CPointer<*>?): Int = checkHresult(abiINetSharingPortMappingProps_13(ptr, pbstrTargetIPAddress))
    fun get_TargetIPAddress(pbstrTargetIPAddress: CValuesRef<*>?): Int = memScoped { get_TargetIPAddress(pbstrTargetIPAddress?.getPointer(this)) }
    fun get_Enabled(pbool: CPointer<*>?): Int = checkHresult(abiINetSharingPortMappingProps_14(ptr, pbool))
    fun get_Enabled(pbool: CValuesRef<*>?): Int = memScoped { get_Enabled(pbool?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x24b7e9b5u, 0xe38fu, 0x4685u, 0x851b00892cf5f940uL)
    }
}

interface INetSharingPortMappingPropsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(pbstrName: COpaquePointer?): Int
    fun get_IPProtocol(pucIPProt: COpaquePointer?): Int
    fun get_ExternalPort(pusPort: COpaquePointer?): Int
    fun get_InternalPort(pusPort: COpaquePointer?): Int
    fun get_Options(pdwOptions: COpaquePointer?): Int
    fun get_TargetName(pbstrTargetName: COpaquePointer?): Int
    fun get_TargetIPAddress(pbstrTargetIPAddress: COpaquePointer?): Int
    fun get_Enabled(pbool: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x24b7e9b5u, 0xe38fu, 0x4685u, 0x851b00892cf5f940uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x24b7e9b5u, 0xe38fu, 0x4685u, 0x851b00892cf5f940uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetSharingPortMappingPropsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetSharingPortMappingPropsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetSharingPortMappingPropsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetSharingPortMappingPropsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetSharingPortMappingPropsImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetSharingPortMappingPropsImpl).get_IPProtocol(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetSharingPortMappingPropsImpl).get_ExternalPort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetSharingPortMappingPropsImpl).get_InternalPort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetSharingPortMappingPropsImpl).get_Options(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetSharingPortMappingPropsImpl).get_TargetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetSharingPortMappingPropsImpl).get_TargetIPAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetSharingPortMappingPropsImpl).get_Enabled(a0) } },
            ))
        }
    }
}

private fun abiINetSharingPrivateConnectionCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetSharingPrivateConnectionCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class INetSharingPrivateConnectionCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(pVal: CPointer<*>?): Int = checkHresult(abiINetSharingPrivateConnectionCollection_7(ptr, pVal))
    fun get__NewEnum(pVal: CValuesRef<*>?): Int = memScoped { get__NewEnum(pVal?.getPointer(this)) }
    fun get_Count(pVal: CPointer<*>?): Int = checkHresult(abiINetSharingPrivateConnectionCollection_8(ptr, pVal))
    fun get_Count(pVal: CValuesRef<*>?): Int = memScoped { get_Count(pVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38ae69e0u, 0x4409u, 0x402au, 0xa2cbe965c727f840uL)
    }
}

interface INetSharingPrivateConnectionCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(pVal: COpaquePointer?): Int
    fun get_Count(pVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38ae69e0u, 0x4409u, 0x402au, 0xa2cbe965c727f840uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x38ae69e0u, 0x4409u, 0x402au, 0xa2cbe965c727f840uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetSharingPrivateConnectionCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetSharingPrivateConnectionCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetSharingPrivateConnectionCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetSharingPrivateConnectionCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetSharingPrivateConnectionCollectionImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetSharingPrivateConnectionCollectionImpl).get_Count(a0) } },
            ))
        }
    }
}

private fun abiINetSharingPublicConnectionCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetSharingPublicConnectionCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class INetSharingPublicConnectionCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(pVal: CPointer<*>?): Int = checkHresult(abiINetSharingPublicConnectionCollection_7(ptr, pVal))
    fun get__NewEnum(pVal: CValuesRef<*>?): Int = memScoped { get__NewEnum(pVal?.getPointer(this)) }
    fun get_Count(pVal: CPointer<*>?): Int = checkHresult(abiINetSharingPublicConnectionCollection_8(ptr, pVal))
    fun get_Count(pVal: CValuesRef<*>?): Int = memScoped { get_Count(pVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d7a6355u, 0xf372u, 0x4971u, 0xa149bfc927be762auL)
    }
}

interface INetSharingPublicConnectionCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(pVal: COpaquePointer?): Int
    fun get_Count(pVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d7a6355u, 0xf372u, 0x4971u, 0xa149bfc927be762auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7d7a6355u, 0xf372u, 0x4971u, 0xa149bfc927be762auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetSharingPublicConnectionCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetSharingPublicConnectionCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetSharingPublicConnectionCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetSharingPublicConnectionCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetSharingPublicConnectionCollectionImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetSharingPublicConnectionCollectionImpl).get_Count(a0) } },
            ))
        }
    }
}

private fun abiIStaticPortMapping_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStaticPortMapping_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStaticPortMapping_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStaticPortMapping_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStaticPortMapping_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStaticPortMapping_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStaticPortMapping_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStaticPortMapping_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStaticPortMapping_15(self: COpaquePointer?, a0: Short): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStaticPortMapping_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStaticPortMapping_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IStaticPortMapping(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_ExternalIPAddress(pVal: CPointer<*>?): Int = checkHresult(abiIStaticPortMapping_7(ptr, pVal))
    fun get_ExternalIPAddress(pVal: CValuesRef<*>?): Int = memScoped { get_ExternalIPAddress(pVal?.getPointer(this)) }
    fun get_ExternalPort(pVal: CPointer<*>?): Int = checkHresult(abiIStaticPortMapping_8(ptr, pVal))
    fun get_ExternalPort(pVal: CValuesRef<*>?): Int = memScoped { get_ExternalPort(pVal?.getPointer(this)) }
    fun get_InternalPort(pVal: CPointer<*>?): Int = checkHresult(abiIStaticPortMapping_9(ptr, pVal))
    fun get_InternalPort(pVal: CValuesRef<*>?): Int = memScoped { get_InternalPort(pVal?.getPointer(this)) }
    fun get_Protocol(pVal: CPointer<*>?): Int = checkHresult(abiIStaticPortMapping_10(ptr, pVal))
    fun get_Protocol(pVal: CValuesRef<*>?): Int = memScoped { get_Protocol(pVal?.getPointer(this)) }
    fun get_InternalClient(pVal: CPointer<*>?): Int = checkHresult(abiIStaticPortMapping_11(ptr, pVal))
    fun get_InternalClient(pVal: CValuesRef<*>?): Int = memScoped { get_InternalClient(pVal?.getPointer(this)) }
    fun get_Enabled(pVal: CPointer<*>?): Int = checkHresult(abiIStaticPortMapping_12(ptr, pVal))
    fun get_Enabled(pVal: CValuesRef<*>?): Int = memScoped { get_Enabled(pVal?.getPointer(this)) }
    fun get_Description(pVal: CPointer<*>?): Int = checkHresult(abiIStaticPortMapping_13(ptr, pVal))
    fun get_Description(pVal: CValuesRef<*>?): Int = memScoped { get_Description(pVal?.getPointer(this)) }
    fun EditInternalClient(bstrInternalClient: CPointer<*>?): Int = checkHresult(abiIStaticPortMapping_14(ptr, bstrInternalClient))
    fun EditInternalClient(bstrInternalClient: CValuesRef<*>?): Int = memScoped { EditInternalClient(bstrInternalClient?.getPointer(this)) }
    fun Enable(vb: Short): Int = checkHresult(abiIStaticPortMapping_15(ptr, vb))
    fun EditDescription(bstrDescription: CPointer<*>?): Int = checkHresult(abiIStaticPortMapping_16(ptr, bstrDescription))
    fun EditDescription(bstrDescription: CValuesRef<*>?): Int = memScoped { EditDescription(bstrDescription?.getPointer(this)) }
    fun EditInternalPort(lInternalPort: Int): Int = checkHresult(abiIStaticPortMapping_17(ptr, lInternalPort))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f10711fu, 0x729bu, 0x41e5u, 0x93b8f21d0f818df1uL)
    }
}

interface IStaticPortMappingImpl : windows.win32.system.com.IDispatchImpl {
    fun get_ExternalIPAddress(pVal: COpaquePointer?): Int
    fun get_ExternalPort(pVal: COpaquePointer?): Int
    fun get_InternalPort(pVal: COpaquePointer?): Int
    fun get_Protocol(pVal: COpaquePointer?): Int
    fun get_InternalClient(pVal: COpaquePointer?): Int
    fun get_Enabled(pVal: COpaquePointer?): Int
    fun get_Description(pVal: COpaquePointer?): Int
    fun EditInternalClient(bstrInternalClient: COpaquePointer?): Int
    fun Enable(vb: Short): Int
    fun EditDescription(bstrDescription: COpaquePointer?): Int
    fun EditInternalPort(lInternalPort: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f10711fu, 0x729bu, 0x41e5u, 0x93b8f21d0f818df1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6f10711fu, 0x729bu, 0x41e5u, 0x93b8f21d0f818df1uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStaticPortMappingImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IStaticPortMappingImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IStaticPortMappingImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IStaticPortMappingImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStaticPortMappingImpl).get_ExternalIPAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStaticPortMappingImpl).get_ExternalPort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStaticPortMappingImpl).get_InternalPort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStaticPortMappingImpl).get_Protocol(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStaticPortMappingImpl).get_InternalClient(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStaticPortMappingImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStaticPortMappingImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStaticPortMappingImpl).EditInternalClient(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IStaticPortMappingImpl).Enable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStaticPortMappingImpl).EditDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IStaticPortMappingImpl).EditInternalPort(a0) } },
            ))
        }
    }
}

private fun abiIStaticPortMappingCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStaticPortMappingCollection_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIStaticPortMappingCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStaticPortMappingCollection_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIStaticPortMappingCollection_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: Short, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), a2, address(a3), a4.toInt(), address(a5), address(a6))

open class IStaticPortMappingCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(pVal: CPointer<*>?): Int = checkHresult(abiIStaticPortMappingCollection_7(ptr, pVal))
    fun get__NewEnum(pVal: CValuesRef<*>?): Int = memScoped { get__NewEnum(pVal?.getPointer(this)) }
    fun get_Item(lExternalPort: Int, bstrProtocol: CPointer<*>?, ppSPM: CPointer<*>?): Int = checkHresult(abiIStaticPortMappingCollection_8(ptr, lExternalPort, bstrProtocol, ppSPM))
    fun get_Item(lExternalPort: Int, bstrProtocol: CValuesRef<*>?, ppSPM: CValuesRef<*>?): Int = memScoped { get_Item(lExternalPort, bstrProtocol?.getPointer(this), ppSPM?.getPointer(this)) }
    fun get_Count(pVal: CPointer<*>?): Int = checkHresult(abiIStaticPortMappingCollection_9(ptr, pVal))
    fun get_Count(pVal: CValuesRef<*>?): Int = memScoped { get_Count(pVal?.getPointer(this)) }
    fun Remove(lExternalPort: Int, bstrProtocol: CPointer<*>?): Int = checkHresult(abiIStaticPortMappingCollection_10(ptr, lExternalPort, bstrProtocol))
    fun Remove(lExternalPort: Int, bstrProtocol: CValuesRef<*>?): Int = memScoped { Remove(lExternalPort, bstrProtocol?.getPointer(this)) }
    fun Add(lExternalPort: Int, bstrProtocol: CPointer<*>?, lInternalPort: Int, bstrInternalClient: CPointer<*>?, bEnabled: Short, bstrDescription: CPointer<*>?, ppSPM: CPointer<*>?): Int = checkHresult(abiIStaticPortMappingCollection_11(ptr, lExternalPort, bstrProtocol, lInternalPort, bstrInternalClient, bEnabled, bstrDescription, ppSPM))
    fun Add(lExternalPort: Int, bstrProtocol: CValuesRef<*>?, lInternalPort: Int, bstrInternalClient: CValuesRef<*>?, bEnabled: Short, bstrDescription: CValuesRef<*>?, ppSPM: CValuesRef<*>?): Int = memScoped { Add(lExternalPort, bstrProtocol?.getPointer(this), lInternalPort, bstrInternalClient?.getPointer(this), bEnabled, bstrDescription?.getPointer(this), ppSPM?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd1f3e77u, 0x66d6u, 0x4664u, 0x82c736dbb641d0f1uL)
    }
}

interface IStaticPortMappingCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(pVal: COpaquePointer?): Int
    fun get_Item(lExternalPort: Int, bstrProtocol: COpaquePointer?, ppSPM: COpaquePointer?): Int
    fun get_Count(pVal: COpaquePointer?): Int
    fun Remove(lExternalPort: Int, bstrProtocol: COpaquePointer?): Int
    fun Add(lExternalPort: Int, bstrProtocol: COpaquePointer?, lInternalPort: Int, bstrInternalClient: COpaquePointer?, bEnabled: Short, bstrDescription: COpaquePointer?, ppSPM: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd1f3e77u, 0x66d6u, 0x4664u, 0x82c736dbb641d0f1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcd1f3e77u, 0x66d6u, 0x4664u, 0x82c736dbb641d0f1uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStaticPortMappingCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IStaticPortMappingCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IStaticPortMappingCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IStaticPortMappingCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStaticPortMappingCollectionImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IStaticPortMappingCollectionImpl).get_Item(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStaticPortMappingCollectionImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IStaticPortMappingCollectionImpl).Remove(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: Short, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IStaticPortMappingCollectionImpl).Add(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiIUPnPNAT_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUPnPNAT_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUPnPNAT_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUPnPNAT(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_StaticPortMappingCollection(ppSPMs: CPointer<*>?): Int = checkHresult(abiIUPnPNAT_7(ptr, ppSPMs))
    fun get_StaticPortMappingCollection(ppSPMs: CValuesRef<*>?): Int = memScoped { get_StaticPortMappingCollection(ppSPMs?.getPointer(this)) }
    fun get_DynamicPortMappingCollection(ppDPMs: CPointer<*>?): Int = checkHresult(abiIUPnPNAT_8(ptr, ppDPMs))
    fun get_DynamicPortMappingCollection(ppDPMs: CValuesRef<*>?): Int = memScoped { get_DynamicPortMappingCollection(ppDPMs?.getPointer(this)) }
    fun get_NATEventManager(ppNEM: CPointer<*>?): Int = checkHresult(abiIUPnPNAT_9(ptr, ppNEM))
    fun get_NATEventManager(ppNEM: CValuesRef<*>?): Int = memScoped { get_NATEventManager(ppNEM?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb171c812u, 0xcc76u, 0x485au, 0x94d8b6b3a2794e99uL)
    }
}

interface IUPnPNATImpl : windows.win32.system.com.IDispatchImpl {
    fun get_StaticPortMappingCollection(ppSPMs: COpaquePointer?): Int
    fun get_DynamicPortMappingCollection(ppDPMs: COpaquePointer?): Int
    fun get_NATEventManager(ppNEM: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb171c812u, 0xcc76u, 0x485au, 0x94d8b6b3a2794e99uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb171c812u, 0xcc76u, 0x485au, 0x94d8b6b3a2794e99uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPNATImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUPnPNATImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUPnPNATImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUPnPNATImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPNATImpl).get_StaticPortMappingCollection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPNATImpl).get_DynamicPortMappingCollection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUPnPNATImpl).get_NATEventManager(a0) } },
            ))
        }
    }
}

typealias NETCONMGR_ENUM_FLAGS = Int

const val NCME_DEFAULT: Int = 0

const val NCME_HIDDEN: Int = 1

typealias NETCONUI_CONNECT_FLAGS = Int

const val NCUC_DEFAULT: Int = 0

const val NCUC_NO_UI: Int = 1

const val NCUC_ENABLE_DISABLE: Int = 2

typealias NETCON_CHARACTERISTIC_FLAGS = Int

const val NCCF_NONE: Int = 0

const val NCCF_ALL_USERS: Int = 1

const val NCCF_ALLOW_DUPLICATION: Int = 2

const val NCCF_ALLOW_REMOVAL: Int = 4

const val NCCF_ALLOW_RENAME: Int = 8

const val NCCF_INCOMING_ONLY: Int = 32

const val NCCF_OUTGOING_ONLY: Int = 64

const val NCCF_BRANDED: Int = 128

const val NCCF_SHARED: Int = 256

const val NCCF_BRIDGED: Int = 512

const val NCCF_FIREWALLED: Int = 1024

const val NCCF_DEFAULT: Int = 2048

const val NCCF_HOMENET_CAPABLE: Int = 4096

const val NCCF_SHARED_PRIVATE: Int = 8192

const val NCCF_QUARANTINED: Int = 16384

const val NCCF_RESERVED: Int = 32768

const val NCCF_HOSTED_NETWORK: Int = 65536

const val NCCF_VIRTUAL_STATION: Int = 131072

const val NCCF_WIFI_DIRECT: Int = 262144

const val NCCF_BLUETOOTH_MASK: Int = 983040

const val NCCF_LAN_MASK: Int = 15728640

typealias NETCON_MEDIATYPE = Int

const val NCM_NONE: Int = 0

const val NCM_DIRECT: Int = 1

const val NCM_ISDN: Int = 2

const val NCM_LAN: Int = 3

const val NCM_PHONE: Int = 4

const val NCM_TUNNEL: Int = 5

const val NCM_PPPOE: Int = 6

const val NCM_BRIDGE: Int = 7

const val NCM_SHAREDACCESSHOST_LAN: Int = 8

const val NCM_SHAREDACCESSHOST_RAS: Int = 9

class NETCON_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    val guidId: GUID get() = memberAt(0L)
    var pszwName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pszwDeviceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Status: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var MediaType: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var dwCharacter: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val clsidThisObject: GUID get() = memberAt(44L)
    val clsidUiObject: GUID get() = memberAt(60L)
}

typealias NETCON_STATUS = Int

const val NCS_DISCONNECTED: Int = 0

const val NCS_CONNECTING: Int = 1

const val NCS_CONNECTED: Int = 2

const val NCS_DISCONNECTING: Int = 3

const val NCS_HARDWARE_NOT_PRESENT: Int = 4

const val NCS_HARDWARE_DISABLED: Int = 5

const val NCS_HARDWARE_MALFUNCTION: Int = 6

const val NCS_MEDIA_DISCONNECTED: Int = 7

const val NCS_AUTHENTICATING: Int = 8

const val NCS_AUTHENTICATION_SUCCEEDED: Int = 9

const val NCS_AUTHENTICATION_FAILED: Int = 10

const val NCS_INVALID_ADDRESS: Int = 11

const val NCS_CREDENTIALS_REQUIRED: Int = 12

const val NCS_ACTION_REQUIRED: Int = 13

const val NCS_ACTION_REQUIRED_RETRY: Int = 14

const val NCS_CONNECT_FAILED: Int = 15

typealias NETCON_TYPE = Int

const val NCT_DIRECT_CONNECT: Int = 0

const val NCT_INBOUND: Int = 1

const val NCT_INTERNET: Int = 2

const val NCT_LAN: Int = 3

const val NCT_PHONE: Int = 4

const val NCT_TUNNEL: Int = 5

const val NCT_BRIDGE: Int = 6

typealias NETISO_ERROR_TYPE = Int

const val NETISO_ERROR_TYPE_NONE: Int = 0

const val NETISO_ERROR_TYPE_PRIVATE_NETWORK: Int = 1

const val NETISO_ERROR_TYPE_INTERNET_CLIENT: Int = 2

const val NETISO_ERROR_TYPE_INTERNET_CLIENT_SERVER: Int = 3

const val NETISO_ERROR_TYPE_MAX: Int = 4

typealias NETISO_FLAG = Int

const val NETISO_FLAG_FORCE_COMPUTE_BINARIES: Int = 1

const val NETISO_FLAG_MAX: Int = 2

typealias NET_FW_ACTION = Int

const val NET_FW_ACTION_BLOCK: Int = 0

const val NET_FW_ACTION_ALLOW: Int = 1

const val NET_FW_ACTION_MAX: Int = 2

typealias NET_FW_AUTHENTICATE_TYPE = Int

const val NET_FW_AUTHENTICATE_NONE: Int = 0

const val NET_FW_AUTHENTICATE_NO_ENCAPSULATION: Int = 1

const val NET_FW_AUTHENTICATE_WITH_INTEGRITY: Int = 2

const val NET_FW_AUTHENTICATE_AND_NEGOTIATE_ENCRYPTION: Int = 3

const val NET_FW_AUTHENTICATE_AND_ENCRYPT: Int = 4

typealias NET_FW_EDGE_TRAVERSAL_TYPE = Int

const val NET_FW_EDGE_TRAVERSAL_TYPE_DENY: Int = 0

const val NET_FW_EDGE_TRAVERSAL_TYPE_ALLOW: Int = 1

const val NET_FW_EDGE_TRAVERSAL_TYPE_DEFER_TO_APP: Int = 2

const val NET_FW_EDGE_TRAVERSAL_TYPE_DEFER_TO_USER: Int = 3

typealias NET_FW_IP_PROTOCOL = Int

const val NET_FW_IP_PROTOCOL_TCP: Int = 6

const val NET_FW_IP_PROTOCOL_UDP: Int = 17

const val NET_FW_IP_PROTOCOL_ANY: Int = 256

typealias NET_FW_IP_VERSION = Int

const val NET_FW_IP_VERSION_V4: Int = 0

const val NET_FW_IP_VERSION_V6: Int = 1

const val NET_FW_IP_VERSION_ANY: Int = 2

const val NET_FW_IP_VERSION_MAX: Int = 3

typealias NET_FW_MODIFY_STATE = Int

const val NET_FW_MODIFY_STATE_OK: Int = 0

const val NET_FW_MODIFY_STATE_GP_OVERRIDE: Int = 1

const val NET_FW_MODIFY_STATE_INBOUND_BLOCKED: Int = 2

typealias NET_FW_POLICY_TYPE = Int

const val NET_FW_POLICY_GROUP: Int = 0

const val NET_FW_POLICY_LOCAL: Int = 1

const val NET_FW_POLICY_EFFECTIVE: Int = 2

const val NET_FW_POLICY_TYPE_MAX: Int = 3

typealias NET_FW_PROFILE_TYPE = Int

const val NET_FW_PROFILE_DOMAIN: Int = 0

const val NET_FW_PROFILE_STANDARD: Int = 1

const val NET_FW_PROFILE_CURRENT: Int = 2

const val NET_FW_PROFILE_TYPE_MAX: Int = 3

typealias NET_FW_PROFILE_TYPE2 = Int

const val NET_FW_PROFILE2_DOMAIN: Int = 1

const val NET_FW_PROFILE2_PRIVATE: Int = 2

const val NET_FW_PROFILE2_PUBLIC: Int = 4

const val NET_FW_PROFILE2_ALL: Int = 2147483647

typealias NET_FW_RULE_CATEGORY = Int

const val NET_FW_RULE_CATEGORY_BOOT: Int = 0

const val NET_FW_RULE_CATEGORY_STEALTH: Int = 1

const val NET_FW_RULE_CATEGORY_FIREWALL: Int = 2

const val NET_FW_RULE_CATEGORY_CONSEC: Int = 3

const val NET_FW_RULE_CATEGORY_MAX: Int = 4

typealias NET_FW_RULE_DIRECTION = Int

const val NET_FW_RULE_DIR_IN: Int = 1

const val NET_FW_RULE_DIR_OUT: Int = 2

const val NET_FW_RULE_DIR_MAX: Int = 3

typealias NET_FW_SCOPE = Int

const val NET_FW_SCOPE_ALL: Int = 0

const val NET_FW_SCOPE_LOCAL_SUBNET: Int = 1

const val NET_FW_SCOPE_CUSTOM: Int = 2

const val NET_FW_SCOPE_MAX: Int = 3

typealias NET_FW_SERVICE_TYPE = Int

const val NET_FW_SERVICE_FILE_AND_PRINT: Int = 0

const val NET_FW_SERVICE_UPNP: Int = 1

const val NET_FW_SERVICE_REMOTE_DESKTOP: Int = 2

const val NET_FW_SERVICE_NONE: Int = 3

const val NET_FW_SERVICE_TYPE_MAX: Int = 4

val NetFwAuthorizedApplication: CValue<GUID> get() = guidOf(0xec9846b3u, 0x2762u, 0x4a6bu, 0xa2146acb603462d2uL)

val NetFwMgr: CValue<GUID> get() = guidOf(0x304ce942u, 0x6e39u, 0x40d8u, 0x943ab913c40c9cd4uL)

val NetFwOpenPort: CValue<GUID> get() = guidOf(0xca545c6u, 0x37adu, 0x4a6cu, 0xbf929f7610067ef5uL)

val NetFwPolicy2: CValue<GUID> get() = guidOf(0xe2b3c97fu, 0x6ae1u, 0x41acu, 0x817af6f92166d7dduL)

val NetFwProduct: CValue<GUID> get() = guidOf(0x9d745ed8u, 0xc514u, 0x4d1du, 0xbf42751fed2d5ac7uL)

val NetFwProducts: CValue<GUID> get() = guidOf(0xcc19079bu, 0x8272u, 0x4d73u, 0xbb70cdb533527b61uL)

val NetFwRule: CValue<GUID> get() = guidOf(0x2c5bc43eu, 0x3369u, 0x4c33u, 0xab0cbe9469677af4uL)

val NetSharingManager: CValue<GUID> get() = guidOf(0x5c63c1adu, 0x3956u, 0x4ff8u, 0x848640034758315buL)

typealias SHARINGCONNECTIONTYPE = Int

const val ICSSHARINGTYPE_PUBLIC: Int = 0

const val ICSSHARINGTYPE_PRIVATE: Int = 1

typealias SHARINGCONNECTION_ENUM_FLAGS = Int

const val ICSSC_DEFAULT: Int = 0

const val ICSSC_ENABLED: Int = 1

val UPnPNAT: CValue<GUID> get() = guidOf(0xae1e00aau, 0x3fd5u, 0x403cu, 0x8a272bbdc30cd0e1uL)

