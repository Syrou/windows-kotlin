@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.securitycenter

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(6)

fun WscRegisterForChanges(Reserved: CPointer<*>?, phCallbackRegistration: CPointer<*>?, lpCallbackAddress: CPointer<*>?, pContext: CPointer<*>?): Int = proc(procs, 0, "WSCAPI.dll", "WscRegisterForChanges").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(Reserved), address(phCallbackRegistration), address(lpCallbackAddress), address(pContext))

fun WscRegisterForChanges(Reserved: CValuesRef<*>?, phCallbackRegistration: CValuesRef<*>?, lpCallbackAddress: CValuesRef<*>?, pContext: CValuesRef<*>?): Int = memScoped { WscRegisterForChanges(Reserved?.getPointer(this), phCallbackRegistration?.getPointer(this), lpCallbackAddress?.getPointer(this), pContext?.getPointer(this)) }

fun WscUnRegisterChanges(hRegistrationHandle: CPointer<*>?): Int = proc(procs, 1, "WSCAPI.dll", "WscUnRegisterChanges").toCPointer<CFunction<(Long) -> Int>>()!!(address(hRegistrationHandle))

fun WscUnRegisterChanges(hRegistrationHandle: CValuesRef<*>?): Int = memScoped { WscUnRegisterChanges(hRegistrationHandle?.getPointer(this)) }

fun WscRegisterForUserNotifications(): Int = proc(procs, 2, "WSCAPI.dll", "WscRegisterForUserNotifications").toCPointer<CFunction<() -> Int>>()!!()

fun WscGetSecurityProviderHealth(Providers: UInt, pHealth: CPointer<*>?): Int = proc(procs, 3, "WSCAPI.dll", "WscGetSecurityProviderHealth").toCPointer<CFunction<(Int, Long) -> Int>>()!!(Providers.toInt(), address(pHealth))

fun WscGetSecurityProviderHealth(Providers: UInt, pHealth: CValuesRef<*>?): Int = memScoped { WscGetSecurityProviderHealth(Providers, pHealth?.getPointer(this)) }

fun WscQueryAntiMalwareUri(): Int = proc(procs, 4, "WSCAPI.dll", "WscQueryAntiMalwareUri").toCPointer<CFunction<() -> Int>>()!!()

fun WscGetAntiMalwareUri(ppszUri: CPointer<*>?): Int = proc(procs, 5, "WSCAPI.dll", "WscGetAntiMalwareUri").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppszUri))

fun WscGetAntiMalwareUri(ppszUri: CValuesRef<*>?): Int = memScoped { WscGetAntiMalwareUri(ppszUri?.getPointer(this)) }

private fun abiIWSCDefaultProduct_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IWSCDefaultProduct(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun SetDefaultProduct(eType: Int, pGuid: CPointer<*>?): Int = checkHresult(abiIWSCDefaultProduct_7(ptr, eType, pGuid))
    fun SetDefaultProduct(eType: Int, pGuid: CValuesRef<*>?): Int = memScoped { SetDefaultProduct(eType, pGuid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x476d69cu, 0xf21au, 0x11e5u, 0x9ce95e5517507c66uL)
    }
}

interface IWSCDefaultProductImpl : windows.win32.system.com.IDispatchImpl {
    fun SetDefaultProduct(eType: Int, pGuid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x476d69cu, 0xf21au, 0x11e5u, 0x9ce95e5517507c66uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x476d69cu, 0xf21au, 0x11e5u, 0x9ce95e5517507c66uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSCDefaultProductImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWSCDefaultProductImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWSCDefaultProductImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWSCDefaultProductImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWSCDefaultProductImpl).SetDefaultProduct(a0, a1) } },
            ))
        }
    }
}

private fun abiIWSCProductList_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWSCProductList_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSCProductList_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IWSCProductList(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Initialize(provider: UInt): Int = checkHresult(abiIWSCProductList_7(ptr, provider))
    fun get_Count(pVal: CPointer<*>?): Int = checkHresult(abiIWSCProductList_8(ptr, pVal))
    fun get_Count(pVal: CValuesRef<*>?): Int = memScoped { get_Count(pVal?.getPointer(this)) }
    fun get_Item(index: UInt, pVal: CPointer<*>?): Int = checkHresult(abiIWSCProductList_9(ptr, index, pVal))
    fun get_Item(index: UInt, pVal: CValuesRef<*>?): Int = memScoped { get_Item(index, pVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x722a338cu, 0x6e8eu, 0x4e72u, 0xac271417fb0c81c2uL)
    }
}

interface IWSCProductListImpl : windows.win32.system.com.IDispatchImpl {
    fun Initialize(provider: UInt): Int
    fun get_Count(pVal: COpaquePointer?): Int
    fun get_Item(index: UInt, pVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x722a338cu, 0x6e8eu, 0x4e72u, 0xac271417fb0c81c2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x722a338cu, 0x6e8eu, 0x4e72u, 0xac271417fb0c81c2uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSCProductListImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWSCProductListImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWSCProductListImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWSCProductListImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWSCProductListImpl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSCProductListImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWSCProductListImpl).get_Item(a0, a1) } },
            ))
        }
    }
}

private fun abiIWscProduct_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWscProduct_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWscProduct_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWscProduct_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWscProduct_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWscProduct_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWscProduct_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWscProduct(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_ProductName(pVal: CPointer<*>?): Int = checkHresult(abiIWscProduct_7(ptr, pVal))
    fun get_ProductName(pVal: CValuesRef<*>?): Int = memScoped { get_ProductName(pVal?.getPointer(this)) }
    fun get_ProductState(pVal: CPointer<*>?): Int = checkHresult(abiIWscProduct_8(ptr, pVal))
    fun get_ProductState(pVal: CValuesRef<*>?): Int = memScoped { get_ProductState(pVal?.getPointer(this)) }
    fun get_SignatureStatus(pVal: CPointer<*>?): Int = checkHresult(abiIWscProduct_9(ptr, pVal))
    fun get_SignatureStatus(pVal: CValuesRef<*>?): Int = memScoped { get_SignatureStatus(pVal?.getPointer(this)) }
    fun get_RemediationPath(pVal: CPointer<*>?): Int = checkHresult(abiIWscProduct_10(ptr, pVal))
    fun get_RemediationPath(pVal: CValuesRef<*>?): Int = memScoped { get_RemediationPath(pVal?.getPointer(this)) }
    fun get_ProductStateTimestamp(pVal: CPointer<*>?): Int = checkHresult(abiIWscProduct_11(ptr, pVal))
    fun get_ProductStateTimestamp(pVal: CValuesRef<*>?): Int = memScoped { get_ProductStateTimestamp(pVal?.getPointer(this)) }
    fun get_ProductGuid(pVal: CPointer<*>?): Int = checkHresult(abiIWscProduct_12(ptr, pVal))
    fun get_ProductGuid(pVal: CValuesRef<*>?): Int = memScoped { get_ProductGuid(pVal?.getPointer(this)) }
    fun get_ProductIsDefault(pVal: CPointer<*>?): Int = checkHresult(abiIWscProduct_13(ptr, pVal))
    fun get_ProductIsDefault(pVal: CValuesRef<*>?): Int = memScoped { get_ProductIsDefault(pVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c38232eu, 0x3a45u, 0x4a27u, 0x92b01a16a975f669uL)
    }
}

interface IWscProductImpl : windows.win32.system.com.IDispatchImpl {
    fun get_ProductName(pVal: COpaquePointer?): Int
    fun get_ProductState(pVal: COpaquePointer?): Int
    fun get_SignatureStatus(pVal: COpaquePointer?): Int
    fun get_RemediationPath(pVal: COpaquePointer?): Int
    fun get_ProductStateTimestamp(pVal: COpaquePointer?): Int
    fun get_ProductGuid(pVal: COpaquePointer?): Int
    fun get_ProductIsDefault(pVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c38232eu, 0x3a45u, 0x4a27u, 0x92b01a16a975f669uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8c38232eu, 0x3a45u, 0x4a27u, 0x92b01a16a975f669uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProductImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWscProductImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWscProductImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWscProductImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProductImpl).get_ProductName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProductImpl).get_ProductState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProductImpl).get_SignatureStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProductImpl).get_RemediationPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProductImpl).get_ProductStateTimestamp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProductImpl).get_ProductGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProductImpl).get_ProductIsDefault(a0) } },
            ))
        }
    }
}

private fun abiIWscProduct2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWscProduct2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWscProduct2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWscProduct2_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWscProduct2_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWscProduct2_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWscProduct2(ptr: COpaquePointer) : IWscProduct(ptr) {
    fun get_AntivirusScanSubstatus(peStatus: CPointer<*>?): Int = checkHresult(abiIWscProduct2_14(ptr, peStatus))
    fun get_AntivirusScanSubstatus(peStatus: CValuesRef<*>?): Int = memScoped { get_AntivirusScanSubstatus(peStatus?.getPointer(this)) }
    fun get_AntivirusSettingsSubstatus(peStatus: CPointer<*>?): Int = checkHresult(abiIWscProduct2_15(ptr, peStatus))
    fun get_AntivirusSettingsSubstatus(peStatus: CValuesRef<*>?): Int = memScoped { get_AntivirusSettingsSubstatus(peStatus?.getPointer(this)) }
    fun get_AntivirusProtectionUpdateSubstatus(peStatus: CPointer<*>?): Int = checkHresult(abiIWscProduct2_16(ptr, peStatus))
    fun get_AntivirusProtectionUpdateSubstatus(peStatus: CValuesRef<*>?): Int = memScoped { get_AntivirusProtectionUpdateSubstatus(peStatus?.getPointer(this)) }
    fun get_FirewallDomainProfileSubstatus(peStatus: CPointer<*>?): Int = checkHresult(abiIWscProduct2_17(ptr, peStatus))
    fun get_FirewallDomainProfileSubstatus(peStatus: CValuesRef<*>?): Int = memScoped { get_FirewallDomainProfileSubstatus(peStatus?.getPointer(this)) }
    fun get_FirewallPrivateProfileSubstatus(peStatus: CPointer<*>?): Int = checkHresult(abiIWscProduct2_18(ptr, peStatus))
    fun get_FirewallPrivateProfileSubstatus(peStatus: CValuesRef<*>?): Int = memScoped { get_FirewallPrivateProfileSubstatus(peStatus?.getPointer(this)) }
    fun get_FirewallPublicProfileSubstatus(peStatus: CPointer<*>?): Int = checkHresult(abiIWscProduct2_19(ptr, peStatus))
    fun get_FirewallPublicProfileSubstatus(peStatus: CValuesRef<*>?): Int = memScoped { get_FirewallPublicProfileSubstatus(peStatus?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf896ca54u, 0xfe09u, 0x4403u, 0x86d423cb488d81d8uL)
    }
}

interface IWscProduct2Impl : IWscProductImpl {
    fun get_AntivirusScanSubstatus(peStatus: COpaquePointer?): Int
    fun get_AntivirusSettingsSubstatus(peStatus: COpaquePointer?): Int
    fun get_AntivirusProtectionUpdateSubstatus(peStatus: COpaquePointer?): Int
    fun get_FirewallDomainProfileSubstatus(peStatus: COpaquePointer?): Int
    fun get_FirewallPrivateProfileSubstatus(peStatus: COpaquePointer?): Int
    fun get_FirewallPublicProfileSubstatus(peStatus: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf896ca54u, 0xfe09u, 0x4403u, 0x86d423cb488d81d8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf896ca54u, 0xfe09u, 0x4403u, 0x86d423cb488d81d8uL), guidOf(0x8c38232eu, 0x3a45u, 0x4a27u, 0x92b01a16a975f669uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProduct2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWscProduct2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWscProduct2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWscProduct2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProduct2Impl).get_ProductName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProduct2Impl).get_ProductState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProduct2Impl).get_SignatureStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProduct2Impl).get_RemediationPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProduct2Impl).get_ProductStateTimestamp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProduct2Impl).get_ProductGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProduct2Impl).get_ProductIsDefault(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProduct2Impl).get_AntivirusScanSubstatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProduct2Impl).get_AntivirusSettingsSubstatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProduct2Impl).get_AntivirusProtectionUpdateSubstatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProduct2Impl).get_FirewallDomainProfileSubstatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProduct2Impl).get_FirewallPrivateProfileSubstatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProduct2Impl).get_FirewallPublicProfileSubstatus(a0) } },
            ))
        }
    }
}

private fun abiIWscProduct3_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWscProduct3(ptr: COpaquePointer) : IWscProduct2(ptr) {
    fun get_AntivirusDaysUntilExpired(pdwDays: CPointer<*>?): Int = checkHresult(abiIWscProduct3_20(ptr, pdwDays))
    fun get_AntivirusDaysUntilExpired(pdwDays: CValuesRef<*>?): Int = memScoped { get_AntivirusDaysUntilExpired(pdwDays?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55536524u, 0xd1d1u, 0x4726u, 0x8c7c04996a1904e7uL)
    }
}

interface IWscProduct3Impl : IWscProduct2Impl {
    fun get_AntivirusDaysUntilExpired(pdwDays: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55536524u, 0xd1d1u, 0x4726u, 0x8c7c04996a1904e7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x55536524u, 0xd1d1u, 0x4726u, 0x8c7c04996a1904e7uL), guidOf(0xf896ca54u, 0xfe09u, 0x4403u, 0x86d423cb488d81d8uL), guidOf(0x8c38232eu, 0x3a45u, 0x4a27u, 0x92b01a16a975f669uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProduct3Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWscProduct3Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWscProduct3Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWscProduct3Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProduct3Impl).get_ProductName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProduct3Impl).get_ProductState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProduct3Impl).get_SignatureStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProduct3Impl).get_RemediationPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProduct3Impl).get_ProductStateTimestamp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProduct3Impl).get_ProductGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProduct3Impl).get_ProductIsDefault(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProduct3Impl).get_AntivirusScanSubstatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProduct3Impl).get_AntivirusSettingsSubstatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProduct3Impl).get_AntivirusProtectionUpdateSubstatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProduct3Impl).get_FirewallDomainProfileSubstatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProduct3Impl).get_FirewallPrivateProfileSubstatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProduct3Impl).get_FirewallPublicProfileSubstatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWscProduct3Impl).get_AntivirusDaysUntilExpired(a0) } },
            ))
        }
    }
}

typealias SECURITY_PRODUCT_TYPE = Int

const val SECURITY_PRODUCT_TYPE_ANTIVIRUS: Int = 0

const val SECURITY_PRODUCT_TYPE_FIREWALL: Int = 1

const val SECURITY_PRODUCT_TYPE_ANTISPYWARE: Int = 2

val WSCDefaultProduct: CValue<GUID> get() = guidOf(0x2981a36eu, 0xf22du, 0x11e5u, 0x9ce95e5517507c66uL)

val WSCProductList: CValue<GUID> get() = guidOf(0x17072f7bu, 0x9abeu, 0x4a74u, 0xa2611eb76b55107auL)

typealias WSC_SECURITY_PRODUCT_STATE = Int

const val WSC_SECURITY_PRODUCT_STATE_ON: Int = 0

const val WSC_SECURITY_PRODUCT_STATE_OFF: Int = 1

const val WSC_SECURITY_PRODUCT_STATE_SNOOZED: Int = 2

const val WSC_SECURITY_PRODUCT_STATE_EXPIRED: Int = 3

typealias WSC_SECURITY_PRODUCT_SUBSTATUS = Int

const val WSC_SECURITY_PRODUCT_SUBSTATUS_NOT_SET: Int = 0

const val WSC_SECURITY_PRODUCT_SUBSTATUS_NO_ACTION: Int = 1

const val WSC_SECURITY_PRODUCT_SUBSTATUS_ACTION_RECOMMENDED: Int = 2

const val WSC_SECURITY_PRODUCT_SUBSTATUS_ACTION_NEEDED: Int = 3

typealias WSC_SECURITY_PROVIDER = Int

const val WSC_SECURITY_PROVIDER_FIREWALL: Int = 1

const val WSC_SECURITY_PROVIDER_AUTOUPDATE_SETTINGS: Int = 2

const val WSC_SECURITY_PROVIDER_ANTIVIRUS: Int = 4

const val WSC_SECURITY_PROVIDER_ANTISPYWARE: Int = 8

const val WSC_SECURITY_PROVIDER_INTERNET_SETTINGS: Int = 16

const val WSC_SECURITY_PROVIDER_USER_ACCOUNT_CONTROL: Int = 32

const val WSC_SECURITY_PROVIDER_SERVICE: Int = 64

const val WSC_SECURITY_PROVIDER_NONE: Int = 0

const val WSC_SECURITY_PROVIDER_ALL: Int = 127

typealias WSC_SECURITY_PROVIDER_HEALTH = Int

const val WSC_SECURITY_PROVIDER_HEALTH_GOOD: Int = 0

const val WSC_SECURITY_PROVIDER_HEALTH_NOTMONITORED: Int = 1

const val WSC_SECURITY_PROVIDER_HEALTH_POOR: Int = 2

const val WSC_SECURITY_PROVIDER_HEALTH_SNOOZE: Int = 3

typealias WSC_SECURITY_SIGNATURE_STATUS = Int

const val WSC_SECURITY_PRODUCT_OUT_OF_DATE: Int = 0

const val WSC_SECURITY_PRODUCT_UP_TO_DATE: Int = 1

