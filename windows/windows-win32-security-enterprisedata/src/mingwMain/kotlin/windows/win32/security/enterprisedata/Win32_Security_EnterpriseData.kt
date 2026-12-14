@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.security.enterprisedata

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(14)

fun SrpCreateThreadNetworkContext(enterpriseId: CPointer<*>?, threadNetworkContext: CPointer<*>?): Int = proc(procs, 0, "srpapi.dll", "SrpCreateThreadNetworkContext").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(enterpriseId), address(threadNetworkContext))

fun SrpCreateThreadNetworkContext(enterpriseId: CValuesRef<*>?, threadNetworkContext: CValuesRef<*>?): Int = memScoped { SrpCreateThreadNetworkContext(enterpriseId?.getPointer(this), threadNetworkContext?.getPointer(this)) }

fun SrpCloseThreadNetworkContext(threadNetworkContext: CPointer<*>?): Int = proc(procs, 1, "srpapi.dll", "SrpCloseThreadNetworkContext").toCPointer<CFunction<(Long) -> Int>>()!!(address(threadNetworkContext))

fun SrpCloseThreadNetworkContext(threadNetworkContext: CValuesRef<*>?): Int = memScoped { SrpCloseThreadNetworkContext(threadNetworkContext?.getPointer(this)) }

fun SrpSetTokenEnterpriseId(tokenHandle: CPointer<*>?, enterpriseId: CPointer<*>?): Int = proc(procs, 2, "srpapi.dll", "SrpSetTokenEnterpriseId").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(tokenHandle), address(enterpriseId))

fun SrpSetTokenEnterpriseId(tokenHandle: CValuesRef<*>?, enterpriseId: CValuesRef<*>?): Int = memScoped { SrpSetTokenEnterpriseId(tokenHandle?.getPointer(this), enterpriseId?.getPointer(this)) }

fun SrpGetEnterpriseIds(tokenHandle: CPointer<*>?, numberOfBytes: CPointer<*>?, enterpriseIds: CPointer<*>?, enterpriseIdCount: CPointer<*>?): Int = proc(procs, 3, "srpapi.dll", "SrpGetEnterpriseIds").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(tokenHandle), address(numberOfBytes), address(enterpriseIds), address(enterpriseIdCount))

fun SrpGetEnterpriseIds(tokenHandle: CValuesRef<*>?, numberOfBytes: CValuesRef<*>?, enterpriseIds: CValuesRef<*>?, enterpriseIdCount: CValuesRef<*>?): Int = memScoped { SrpGetEnterpriseIds(tokenHandle?.getPointer(this), numberOfBytes?.getPointer(this), enterpriseIds?.getPointer(this), enterpriseIdCount?.getPointer(this)) }

fun SrpEnablePermissiveModeFileEncryption(enterpriseId: CPointer<*>?): Int = proc(procs, 4, "srpapi.dll", "SrpEnablePermissiveModeFileEncryption").toCPointer<CFunction<(Long) -> Int>>()!!(address(enterpriseId))

fun SrpEnablePermissiveModeFileEncryption(enterpriseId: CValuesRef<*>?): Int = memScoped { SrpEnablePermissiveModeFileEncryption(enterpriseId?.getPointer(this)) }

fun SrpDisablePermissiveModeFileEncryption(): Int = proc(procs, 5, "srpapi.dll", "SrpDisablePermissiveModeFileEncryption").toCPointer<CFunction<() -> Int>>()!!()

fun SrpGetEnterprisePolicy(tokenHandle: CPointer<*>?, policyFlags: CPointer<*>?): Int = proc(procs, 6, "srpapi.dll", "SrpGetEnterprisePolicy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(tokenHandle), address(policyFlags))

fun SrpGetEnterprisePolicy(tokenHandle: CValuesRef<*>?, policyFlags: CValuesRef<*>?): Int = memScoped { SrpGetEnterprisePolicy(tokenHandle?.getPointer(this), policyFlags?.getPointer(this)) }

fun SrpIsTokenService(TokenHandle: CPointer<*>?, IsTokenService: CPointer<*>?): Int = proc(procs, 7, "srpapi.dll", "SrpIsTokenService").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(TokenHandle), address(IsTokenService))

fun SrpIsTokenService(TokenHandle: CValuesRef<*>?, IsTokenService: CValuesRef<*>?): Int = memScoped { SrpIsTokenService(TokenHandle?.getPointer(this), IsTokenService?.getPointer(this)) }

fun SrpDoesPolicyAllowAppExecution(packageId: CPointer<*>?, isAllowed: CPointer<*>?): Int = proc(procs, 8, "srpapi.dll", "SrpDoesPolicyAllowAppExecution").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(packageId), address(isAllowed))

fun SrpDoesPolicyAllowAppExecution(packageId: CValuesRef<*>?, isAllowed: CValuesRef<*>?): Int = memScoped { SrpDoesPolicyAllowAppExecution(packageId?.getPointer(this), isAllowed?.getPointer(this)) }

fun SrpIsAllowed(FileInfo: CPointer<*>?): Int = proc(procs, 9, "srpapi.dll", "SrpIsAllowed").toCPointer<CFunction<(Long) -> Int>>()!!(address(FileInfo))

fun SrpIsAllowed(FileInfo: CValuesRef<*>?): Int = memScoped { SrpIsAllowed(FileInfo?.getPointer(this)) }

fun SrpHostingInitialize(Version: Int, Type: Int, pvData: CPointer<*>?, cbData: UInt): Int = proc(procs, 10, "srpapi.dll", "SrpHostingInitialize").toCPointer<CFunction<(Int, Int, Long, Int) -> Int>>()!!(Version, Type, address(pvData), cbData.toInt())

fun SrpHostingInitialize(Version: Int, Type: Int, pvData: CValuesRef<*>?, cbData: UInt): Int = memScoped { SrpHostingInitialize(Version, Type, pvData?.getPointer(this), cbData) }

fun SrpHostingTerminate(Type: Int): Unit = proc(procs, 11, "srpapi.dll", "SrpHostingTerminate").toCPointer<CFunction<(Int) -> Unit>>()!!(Type)

fun ProtectFileToEnterpriseIdentity(fileOrFolderPath: CPointer<*>?, identity: CPointer<*>?): Int = proc(procs, 12, "efswrt.dll", "ProtectFileToEnterpriseIdentity").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(fileOrFolderPath), address(identity))

fun ProtectFileToEnterpriseIdentity(fileOrFolderPath: CValuesRef<*>?, identity: CValuesRef<*>?): Int = memScoped { ProtectFileToEnterpriseIdentity(fileOrFolderPath?.getPointer(this), identity?.getPointer(this)) }

fun UnprotectFile(fileOrFolderPath: CPointer<*>?, options: CPointer<*>?): Int = proc(procs, 13, "efswrt.dll", "UnprotectFile").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(fileOrFolderPath), address(options))

fun UnprotectFile(fileOrFolderPath: CValuesRef<*>?, options: CValuesRef<*>?): Int = memScoped { UnprotectFile(fileOrFolderPath?.getPointer(this), options?.getPointer(this)) }

typealias ENTERPRISE_DATA_POLICIES = Int

const val ENTERPRISE_POLICY_NONE: Int = 0

const val ENTERPRISE_POLICY_ALLOWED: Int = 1

const val ENTERPRISE_POLICY_ENLIGHTENED: Int = 2

const val ENTERPRISE_POLICY_EXEMPT: Int = 4

class FILE_UNPROTECT_OPTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var audit: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class HTHREAD_NETWORK_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ThreadId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ThreadContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

private fun abiIProtectionPolicyManagerInterop_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIProtectionPolicyManagerInterop_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IProtectionPolicyManagerInterop(ptr: COpaquePointer) : windows.win32.system.winrt.IInspectable(ptr) {
    fun RequestAccessForWindowAsync(appWindow: CPointer<*>?, sourceIdentity: CPointer<*>?, targetIdentity: CPointer<*>?, riid: CPointer<*>?, asyncOperation: CPointer<*>?): Int = checkHresult(abiIProtectionPolicyManagerInterop_6(ptr, appWindow, sourceIdentity, targetIdentity, riid, asyncOperation))
    fun RequestAccessForWindowAsync(appWindow: CValuesRef<*>?, sourceIdentity: CValuesRef<*>?, targetIdentity: CValuesRef<*>?, riid: CValuesRef<*>?, asyncOperation: CValuesRef<*>?): Int = memScoped { RequestAccessForWindowAsync(appWindow?.getPointer(this), sourceIdentity?.getPointer(this), targetIdentity?.getPointer(this), riid?.getPointer(this), asyncOperation?.getPointer(this)) }
    fun GetForWindow(appWindow: CPointer<*>?, riid: CPointer<*>?, result: CPointer<*>?): Int = checkHresult(abiIProtectionPolicyManagerInterop_7(ptr, appWindow, riid, result))
    fun GetForWindow(appWindow: CValuesRef<*>?, riid: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { GetForWindow(appWindow?.getPointer(this), riid?.getPointer(this), result?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4652651du, 0xc1feu, 0x4ba1u, 0x9f0ac0f56596f721uL)
    }
}

interface IProtectionPolicyManagerInteropImpl : windows.win32.system.winrt.IInspectableImpl {
    fun RequestAccessForWindowAsync(appWindow: COpaquePointer?, sourceIdentity: COpaquePointer?, targetIdentity: COpaquePointer?, riid: COpaquePointer?, asyncOperation: COpaquePointer?): Int
    fun GetForWindow(appWindow: COpaquePointer?, riid: COpaquePointer?, result: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4652651du, 0xc1feu, 0x4ba1u, 0x9f0ac0f56596f721uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4652651du, 0xc1feu, 0x4ba1u, 0x9f0ac0f56596f721uL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IProtectionPolicyManagerInteropImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProtectionPolicyManagerInteropImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProtectionPolicyManagerInteropImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IProtectionPolicyManagerInteropImpl).RequestAccessForWindowAsync(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IProtectionPolicyManagerInteropImpl).GetForWindow(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIProtectionPolicyManagerInterop2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIProtectionPolicyManagerInterop2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIProtectionPolicyManagerInterop2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6))

private fun abiIProtectionPolicyManagerInterop2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIProtectionPolicyManagerInterop2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6))

open class IProtectionPolicyManagerInterop2(ptr: COpaquePointer) : windows.win32.system.winrt.IInspectable(ptr) {
    fun RequestAccessForAppWithWindowAsync(appWindow: CPointer<*>?, sourceIdentity: CPointer<*>?, appPackageFamilyName: CPointer<*>?, riid: CPointer<*>?, asyncOperation: CPointer<*>?): Int = checkHresult(abiIProtectionPolicyManagerInterop2_6(ptr, appWindow, sourceIdentity, appPackageFamilyName, riid, asyncOperation))
    fun RequestAccessForAppWithWindowAsync(appWindow: CValuesRef<*>?, sourceIdentity: CValuesRef<*>?, appPackageFamilyName: CValuesRef<*>?, riid: CValuesRef<*>?, asyncOperation: CValuesRef<*>?): Int = memScoped { RequestAccessForAppWithWindowAsync(appWindow?.getPointer(this), sourceIdentity?.getPointer(this), appPackageFamilyName?.getPointer(this), riid?.getPointer(this), asyncOperation?.getPointer(this)) }
    fun RequestAccessWithAuditingInfoForWindowAsync(appWindow: CPointer<*>?, sourceIdentity: CPointer<*>?, targetIdentity: CPointer<*>?, auditInfoUnk: CPointer<*>?, riid: CPointer<*>?, asyncOperation: CPointer<*>?): Int = checkHresult(abiIProtectionPolicyManagerInterop2_7(ptr, appWindow, sourceIdentity, targetIdentity, auditInfoUnk, riid, asyncOperation))
    fun RequestAccessWithAuditingInfoForWindowAsync(appWindow: CValuesRef<*>?, sourceIdentity: CValuesRef<*>?, targetIdentity: CValuesRef<*>?, auditInfoUnk: CValuesRef<*>?, riid: CValuesRef<*>?, asyncOperation: CValuesRef<*>?): Int = memScoped { RequestAccessWithAuditingInfoForWindowAsync(appWindow?.getPointer(this), sourceIdentity?.getPointer(this), targetIdentity?.getPointer(this), auditInfoUnk?.getPointer(this), riid?.getPointer(this), asyncOperation?.getPointer(this)) }
    fun RequestAccessWithMessageForWindowAsync(appWindow: CPointer<*>?, sourceIdentity: CPointer<*>?, targetIdentity: CPointer<*>?, auditInfoUnk: CPointer<*>?, messageFromApp: CPointer<*>?, riid: CPointer<*>?, asyncOperation: CPointer<*>?): Int = checkHresult(abiIProtectionPolicyManagerInterop2_8(ptr, appWindow, sourceIdentity, targetIdentity, auditInfoUnk, messageFromApp, riid, asyncOperation))
    fun RequestAccessWithMessageForWindowAsync(appWindow: CValuesRef<*>?, sourceIdentity: CValuesRef<*>?, targetIdentity: CValuesRef<*>?, auditInfoUnk: CValuesRef<*>?, messageFromApp: CValuesRef<*>?, riid: CValuesRef<*>?, asyncOperation: CValuesRef<*>?): Int = memScoped { RequestAccessWithMessageForWindowAsync(appWindow?.getPointer(this), sourceIdentity?.getPointer(this), targetIdentity?.getPointer(this), auditInfoUnk?.getPointer(this), messageFromApp?.getPointer(this), riid?.getPointer(this), asyncOperation?.getPointer(this)) }
    fun RequestAccessForAppWithAuditingInfoForWindowAsync(appWindow: CPointer<*>?, sourceIdentity: CPointer<*>?, appPackageFamilyName: CPointer<*>?, auditInfoUnk: CPointer<*>?, riid: CPointer<*>?, asyncOperation: CPointer<*>?): Int = checkHresult(abiIProtectionPolicyManagerInterop2_9(ptr, appWindow, sourceIdentity, appPackageFamilyName, auditInfoUnk, riid, asyncOperation))
    fun RequestAccessForAppWithAuditingInfoForWindowAsync(appWindow: CValuesRef<*>?, sourceIdentity: CValuesRef<*>?, appPackageFamilyName: CValuesRef<*>?, auditInfoUnk: CValuesRef<*>?, riid: CValuesRef<*>?, asyncOperation: CValuesRef<*>?): Int = memScoped { RequestAccessForAppWithAuditingInfoForWindowAsync(appWindow?.getPointer(this), sourceIdentity?.getPointer(this), appPackageFamilyName?.getPointer(this), auditInfoUnk?.getPointer(this), riid?.getPointer(this), asyncOperation?.getPointer(this)) }
    fun RequestAccessForAppWithMessageForWindowAsync(appWindow: CPointer<*>?, sourceIdentity: CPointer<*>?, appPackageFamilyName: CPointer<*>?, auditInfoUnk: CPointer<*>?, messageFromApp: CPointer<*>?, riid: CPointer<*>?, asyncOperation: CPointer<*>?): Int = checkHresult(abiIProtectionPolicyManagerInterop2_10(ptr, appWindow, sourceIdentity, appPackageFamilyName, auditInfoUnk, messageFromApp, riid, asyncOperation))
    fun RequestAccessForAppWithMessageForWindowAsync(appWindow: CValuesRef<*>?, sourceIdentity: CValuesRef<*>?, appPackageFamilyName: CValuesRef<*>?, auditInfoUnk: CValuesRef<*>?, messageFromApp: CValuesRef<*>?, riid: CValuesRef<*>?, asyncOperation: CValuesRef<*>?): Int = memScoped { RequestAccessForAppWithMessageForWindowAsync(appWindow?.getPointer(this), sourceIdentity?.getPointer(this), appPackageFamilyName?.getPointer(this), auditInfoUnk?.getPointer(this), messageFromApp?.getPointer(this), riid?.getPointer(this), asyncOperation?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x157cfbe4u, 0xa78du, 0x4156u, 0xb38461fdac41e686uL)
    }
}

interface IProtectionPolicyManagerInterop2Impl : windows.win32.system.winrt.IInspectableImpl {
    fun RequestAccessForAppWithWindowAsync(appWindow: COpaquePointer?, sourceIdentity: COpaquePointer?, appPackageFamilyName: COpaquePointer?, riid: COpaquePointer?, asyncOperation: COpaquePointer?): Int
    fun RequestAccessWithAuditingInfoForWindowAsync(appWindow: COpaquePointer?, sourceIdentity: COpaquePointer?, targetIdentity: COpaquePointer?, auditInfoUnk: COpaquePointer?, riid: COpaquePointer?, asyncOperation: COpaquePointer?): Int
    fun RequestAccessWithMessageForWindowAsync(appWindow: COpaquePointer?, sourceIdentity: COpaquePointer?, targetIdentity: COpaquePointer?, auditInfoUnk: COpaquePointer?, messageFromApp: COpaquePointer?, riid: COpaquePointer?, asyncOperation: COpaquePointer?): Int
    fun RequestAccessForAppWithAuditingInfoForWindowAsync(appWindow: COpaquePointer?, sourceIdentity: COpaquePointer?, appPackageFamilyName: COpaquePointer?, auditInfoUnk: COpaquePointer?, riid: COpaquePointer?, asyncOperation: COpaquePointer?): Int
    fun RequestAccessForAppWithMessageForWindowAsync(appWindow: COpaquePointer?, sourceIdentity: COpaquePointer?, appPackageFamilyName: COpaquePointer?, auditInfoUnk: COpaquePointer?, messageFromApp: COpaquePointer?, riid: COpaquePointer?, asyncOperation: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x157cfbe4u, 0xa78du, 0x4156u, 0xb38461fdac41e686uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x157cfbe4u, 0xa78du, 0x4156u, 0xb38461fdac41e686uL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IProtectionPolicyManagerInterop2Impl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProtectionPolicyManagerInterop2Impl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProtectionPolicyManagerInterop2Impl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IProtectionPolicyManagerInterop2Impl).RequestAccessForAppWithWindowAsync(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IProtectionPolicyManagerInterop2Impl).RequestAccessWithAuditingInfoForWindowAsync(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IProtectionPolicyManagerInterop2Impl).RequestAccessWithMessageForWindowAsync(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IProtectionPolicyManagerInterop2Impl).RequestAccessForAppWithAuditingInfoForWindowAsync(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IProtectionPolicyManagerInterop2Impl).RequestAccessForAppWithMessageForWindowAsync(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiIProtectionPolicyManagerInterop3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5.toInt(), address(a6), address(a7))

private fun abiIProtectionPolicyManagerInterop3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5.toInt(), address(a6), address(a7))

private fun abiIProtectionPolicyManagerInterop3_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIProtectionPolicyManagerInterop3_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5.toInt(), address(a6), address(a7))

private fun abiIProtectionPolicyManagerInterop3_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4), address(a5))

private fun abiIProtectionPolicyManagerInterop3_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4), a5.toInt(), address(a6), address(a7))

open class IProtectionPolicyManagerInterop3(ptr: COpaquePointer) : windows.win32.system.winrt.IInspectable(ptr) {
    fun RequestAccessWithBehaviorForWindowAsync(appWindow: CPointer<*>?, sourceIdentity: CPointer<*>?, targetIdentity: CPointer<*>?, auditInfoUnk: CPointer<*>?, messageFromApp: CPointer<*>?, behavior: UInt, riid: CPointer<*>?, asyncOperation: CPointer<*>?): Int = checkHresult(abiIProtectionPolicyManagerInterop3_6(ptr, appWindow, sourceIdentity, targetIdentity, auditInfoUnk, messageFromApp, behavior, riid, asyncOperation))
    fun RequestAccessWithBehaviorForWindowAsync(appWindow: CValuesRef<*>?, sourceIdentity: CValuesRef<*>?, targetIdentity: CValuesRef<*>?, auditInfoUnk: CValuesRef<*>?, messageFromApp: CValuesRef<*>?, behavior: UInt, riid: CValuesRef<*>?, asyncOperation: CValuesRef<*>?): Int = memScoped { RequestAccessWithBehaviorForWindowAsync(appWindow?.getPointer(this), sourceIdentity?.getPointer(this), targetIdentity?.getPointer(this), auditInfoUnk?.getPointer(this), messageFromApp?.getPointer(this), behavior, riid?.getPointer(this), asyncOperation?.getPointer(this)) }
    fun RequestAccessForAppWithBehaviorForWindowAsync(appWindow: CPointer<*>?, sourceIdentity: CPointer<*>?, appPackageFamilyName: CPointer<*>?, auditInfoUnk: CPointer<*>?, messageFromApp: CPointer<*>?, behavior: UInt, riid: CPointer<*>?, asyncOperation: CPointer<*>?): Int = checkHresult(abiIProtectionPolicyManagerInterop3_7(ptr, appWindow, sourceIdentity, appPackageFamilyName, auditInfoUnk, messageFromApp, behavior, riid, asyncOperation))
    fun RequestAccessForAppWithBehaviorForWindowAsync(appWindow: CValuesRef<*>?, sourceIdentity: CValuesRef<*>?, appPackageFamilyName: CValuesRef<*>?, auditInfoUnk: CValuesRef<*>?, messageFromApp: CValuesRef<*>?, behavior: UInt, riid: CValuesRef<*>?, asyncOperation: CValuesRef<*>?): Int = memScoped { RequestAccessForAppWithBehaviorForWindowAsync(appWindow?.getPointer(this), sourceIdentity?.getPointer(this), appPackageFamilyName?.getPointer(this), auditInfoUnk?.getPointer(this), messageFromApp?.getPointer(this), behavior, riid?.getPointer(this), asyncOperation?.getPointer(this)) }
    fun RequestAccessToFilesForAppForWindowAsync(appWindow: CPointer<*>?, sourceItemListUnk: CPointer<*>?, appPackageFamilyName: CPointer<*>?, auditInfoUnk: CPointer<*>?, riid: CPointer<*>?, asyncOperation: CPointer<*>?): Int = checkHresult(abiIProtectionPolicyManagerInterop3_8(ptr, appWindow, sourceItemListUnk, appPackageFamilyName, auditInfoUnk, riid, asyncOperation))
    fun RequestAccessToFilesForAppForWindowAsync(appWindow: CValuesRef<*>?, sourceItemListUnk: CValuesRef<*>?, appPackageFamilyName: CValuesRef<*>?, auditInfoUnk: CValuesRef<*>?, riid: CValuesRef<*>?, asyncOperation: CValuesRef<*>?): Int = memScoped { RequestAccessToFilesForAppForWindowAsync(appWindow?.getPointer(this), sourceItemListUnk?.getPointer(this), appPackageFamilyName?.getPointer(this), auditInfoUnk?.getPointer(this), riid?.getPointer(this), asyncOperation?.getPointer(this)) }
    fun RequestAccessToFilesForAppWithMessageAndBehaviorForWindowAsync(appWindow: CPointer<*>?, sourceItemListUnk: CPointer<*>?, appPackageFamilyName: CPointer<*>?, auditInfoUnk: CPointer<*>?, messageFromApp: CPointer<*>?, behavior: UInt, riid: CPointer<*>?, asyncOperation: CPointer<*>?): Int = checkHresult(abiIProtectionPolicyManagerInterop3_9(ptr, appWindow, sourceItemListUnk, appPackageFamilyName, auditInfoUnk, messageFromApp, behavior, riid, asyncOperation))
    fun RequestAccessToFilesForAppWithMessageAndBehaviorForWindowAsync(appWindow: CValuesRef<*>?, sourceItemListUnk: CValuesRef<*>?, appPackageFamilyName: CValuesRef<*>?, auditInfoUnk: CValuesRef<*>?, messageFromApp: CValuesRef<*>?, behavior: UInt, riid: CValuesRef<*>?, asyncOperation: CValuesRef<*>?): Int = memScoped { RequestAccessToFilesForAppWithMessageAndBehaviorForWindowAsync(appWindow?.getPointer(this), sourceItemListUnk?.getPointer(this), appPackageFamilyName?.getPointer(this), auditInfoUnk?.getPointer(this), messageFromApp?.getPointer(this), behavior, riid?.getPointer(this), asyncOperation?.getPointer(this)) }
    fun RequestAccessToFilesForProcessForWindowAsync(appWindow: CPointer<*>?, sourceItemListUnk: CPointer<*>?, processId: UInt, auditInfoUnk: CPointer<*>?, riid: CPointer<*>?, asyncOperation: CPointer<*>?): Int = checkHresult(abiIProtectionPolicyManagerInterop3_10(ptr, appWindow, sourceItemListUnk, processId, auditInfoUnk, riid, asyncOperation))
    fun RequestAccessToFilesForProcessForWindowAsync(appWindow: CValuesRef<*>?, sourceItemListUnk: CValuesRef<*>?, processId: UInt, auditInfoUnk: CValuesRef<*>?, riid: CValuesRef<*>?, asyncOperation: CValuesRef<*>?): Int = memScoped { RequestAccessToFilesForProcessForWindowAsync(appWindow?.getPointer(this), sourceItemListUnk?.getPointer(this), processId, auditInfoUnk?.getPointer(this), riid?.getPointer(this), asyncOperation?.getPointer(this)) }
    fun RequestAccessToFilesForProcessWithMessageAndBehaviorForWindowAsync(appWindow: CPointer<*>?, sourceItemListUnk: CPointer<*>?, processId: UInt, auditInfoUnk: CPointer<*>?, messageFromApp: CPointer<*>?, behavior: UInt, riid: CPointer<*>?, asyncOperation: CPointer<*>?): Int = checkHresult(abiIProtectionPolicyManagerInterop3_11(ptr, appWindow, sourceItemListUnk, processId, auditInfoUnk, messageFromApp, behavior, riid, asyncOperation))
    fun RequestAccessToFilesForProcessWithMessageAndBehaviorForWindowAsync(appWindow: CValuesRef<*>?, sourceItemListUnk: CValuesRef<*>?, processId: UInt, auditInfoUnk: CValuesRef<*>?, messageFromApp: CValuesRef<*>?, behavior: UInt, riid: CValuesRef<*>?, asyncOperation: CValuesRef<*>?): Int = memScoped { RequestAccessToFilesForProcessWithMessageAndBehaviorForWindowAsync(appWindow?.getPointer(this), sourceItemListUnk?.getPointer(this), processId, auditInfoUnk?.getPointer(this), messageFromApp?.getPointer(this), behavior, riid?.getPointer(this), asyncOperation?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc1c03933u, 0xb398u, 0x4d93u, 0xb0fd2972adf802c2uL)
    }
}

interface IProtectionPolicyManagerInterop3Impl : windows.win32.system.winrt.IInspectableImpl {
    fun RequestAccessWithBehaviorForWindowAsync(appWindow: COpaquePointer?, sourceIdentity: COpaquePointer?, targetIdentity: COpaquePointer?, auditInfoUnk: COpaquePointer?, messageFromApp: COpaquePointer?, behavior: UInt, riid: COpaquePointer?, asyncOperation: COpaquePointer?): Int
    fun RequestAccessForAppWithBehaviorForWindowAsync(appWindow: COpaquePointer?, sourceIdentity: COpaquePointer?, appPackageFamilyName: COpaquePointer?, auditInfoUnk: COpaquePointer?, messageFromApp: COpaquePointer?, behavior: UInt, riid: COpaquePointer?, asyncOperation: COpaquePointer?): Int
    fun RequestAccessToFilesForAppForWindowAsync(appWindow: COpaquePointer?, sourceItemListUnk: COpaquePointer?, appPackageFamilyName: COpaquePointer?, auditInfoUnk: COpaquePointer?, riid: COpaquePointer?, asyncOperation: COpaquePointer?): Int
    fun RequestAccessToFilesForAppWithMessageAndBehaviorForWindowAsync(appWindow: COpaquePointer?, sourceItemListUnk: COpaquePointer?, appPackageFamilyName: COpaquePointer?, auditInfoUnk: COpaquePointer?, messageFromApp: COpaquePointer?, behavior: UInt, riid: COpaquePointer?, asyncOperation: COpaquePointer?): Int
    fun RequestAccessToFilesForProcessForWindowAsync(appWindow: COpaquePointer?, sourceItemListUnk: COpaquePointer?, processId: UInt, auditInfoUnk: COpaquePointer?, riid: COpaquePointer?, asyncOperation: COpaquePointer?): Int
    fun RequestAccessToFilesForProcessWithMessageAndBehaviorForWindowAsync(appWindow: COpaquePointer?, sourceItemListUnk: COpaquePointer?, processId: UInt, auditInfoUnk: COpaquePointer?, messageFromApp: COpaquePointer?, behavior: UInt, riid: COpaquePointer?, asyncOperation: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc1c03933u, 0xb398u, 0x4d93u, 0xb0fd2972adf802c2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc1c03933u, 0xb398u, 0x4d93u, 0xb0fd2972adf802c2uL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IProtectionPolicyManagerInterop3Impl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProtectionPolicyManagerInterop3Impl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProtectionPolicyManagerInterop3Impl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IProtectionPolicyManagerInterop3Impl).RequestAccessWithBehaviorForWindowAsync(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IProtectionPolicyManagerInterop3Impl).RequestAccessForAppWithBehaviorForWindowAsync(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IProtectionPolicyManagerInterop3Impl).RequestAccessToFilesForAppForWindowAsync(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IProtectionPolicyManagerInterop3Impl).RequestAccessToFilesForAppWithMessageAndBehaviorForWindowAsync(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IProtectionPolicyManagerInterop3Impl).RequestAccessToFilesForProcessForWindowAsync(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IProtectionPolicyManagerInterop3Impl).RequestAccessToFilesForProcessWithMessageAndBehaviorForWindowAsync(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

typealias SRPHOSTING_TYPE = Int

const val SRPHOSTING_TYPE_NONE: Int = 0

const val SRPHOSTING_TYPE_WINHTTP: Int = 1

const val SRPHOSTING_TYPE_WININET: Int = 2

typealias SRPHOSTING_VERSION = Int

const val SRPHOSTING_VERSION1: Int = 1

typealias _SRP_REQUEST = Long

