@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.security.isolation

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(11)

const val WDAG_CLIPBOARD_TAG: String = "CrossIsolatedEnvironmentContent"

fun GetAppContainerNamedObjectPath(Token: CPointer<*>?, AppContainerSid: CPointer<*>?, ObjectPathLength: UInt, ObjectPath: CPointer<*>?, ReturnLength: CPointer<*>?): Int = proc(procs, 0, "KERNEL32.dll", "GetAppContainerNamedObjectPath").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(Token), address(AppContainerSid), ObjectPathLength.toInt(), address(ObjectPath), address(ReturnLength))

fun GetAppContainerNamedObjectPath(Token: CValuesRef<*>?, AppContainerSid: CValuesRef<*>?, ObjectPathLength: UInt, ObjectPath: CValuesRef<*>?, ReturnLength: CValuesRef<*>?): Int = memScoped { GetAppContainerNamedObjectPath(Token?.getPointer(this), AppContainerSid?.getPointer(this), ObjectPathLength, ObjectPath?.getPointer(this), ReturnLength?.getPointer(this)) }

fun IsProcessInWDAGContainer(Reserved: CPointer<*>?, isProcessInWDAGContainer: CPointer<*>?): Int = proc(procs, 1, "api-ms-win-security-isolatedcontainer-l1-1-1.dll", "IsProcessInWDAGContainer").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Reserved), address(isProcessInWDAGContainer))

fun IsProcessInWDAGContainer(Reserved: CValuesRef<*>?, isProcessInWDAGContainer: CValuesRef<*>?): Int = memScoped { IsProcessInWDAGContainer(Reserved?.getPointer(this), isProcessInWDAGContainer?.getPointer(this)) }

fun IsProcessInIsolatedContainer(isProcessInIsolatedContainer: CPointer<*>?): Int = proc(procs, 2, "api-ms-win-security-isolatedcontainer-l1-1-0.dll", "IsProcessInIsolatedContainer").toCPointer<CFunction<(Long) -> Int>>()!!(address(isProcessInIsolatedContainer))

fun IsProcessInIsolatedContainer(isProcessInIsolatedContainer: CValuesRef<*>?): Int = memScoped { IsProcessInIsolatedContainer(isProcessInIsolatedContainer?.getPointer(this)) }

fun IsProcessInIsolatedWindowsEnvironment(isProcessInIsolatedWindowsEnvironment: CPointer<*>?): Int = proc(procs, 3, "IsolatedWindowsEnvironmentUtils.dll", "IsProcessInIsolatedWindowsEnvironment").toCPointer<CFunction<(Long) -> Int>>()!!(address(isProcessInIsolatedWindowsEnvironment))

fun IsProcessInIsolatedWindowsEnvironment(isProcessInIsolatedWindowsEnvironment: CValuesRef<*>?): Int = memScoped { IsProcessInIsolatedWindowsEnvironment(isProcessInIsolatedWindowsEnvironment?.getPointer(this)) }

fun IsCrossIsolatedEnvironmentClipboardContent(isCrossIsolatedEnvironmentClipboardContent: CPointer<*>?): Int = proc(procs, 4, "IsolatedWindowsEnvironmentUtils.dll", "IsCrossIsolatedEnvironmentClipboardContent").toCPointer<CFunction<(Long) -> Int>>()!!(address(isCrossIsolatedEnvironmentClipboardContent))

fun IsCrossIsolatedEnvironmentClipboardContent(isCrossIsolatedEnvironmentClipboardContent: CValuesRef<*>?): Int = memScoped { IsCrossIsolatedEnvironmentClipboardContent(isCrossIsolatedEnvironmentClipboardContent?.getPointer(this)) }

fun CreateAppContainerProfile(pszAppContainerName: CPointer<*>?, pszDisplayName: CPointer<*>?, pszDescription: CPointer<*>?, pCapabilities: CPointer<*>?, dwCapabilityCount: UInt, ppSidAppContainerSid: CPointer<*>?): Int = proc(procs, 5, "USERENV.dll", "CreateAppContainerProfile").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(pszAppContainerName), address(pszDisplayName), address(pszDescription), address(pCapabilities), dwCapabilityCount.toInt(), address(ppSidAppContainerSid))

fun CreateAppContainerProfile(pszAppContainerName: CValuesRef<*>?, pszDisplayName: CValuesRef<*>?, pszDescription: CValuesRef<*>?, pCapabilities: CValuesRef<*>?, dwCapabilityCount: UInt, ppSidAppContainerSid: CValuesRef<*>?): Int = memScoped { CreateAppContainerProfile(pszAppContainerName?.getPointer(this), pszDisplayName?.getPointer(this), pszDescription?.getPointer(this), pCapabilities?.getPointer(this), dwCapabilityCount, ppSidAppContainerSid?.getPointer(this)) }

fun DeleteAppContainerProfile(pszAppContainerName: CPointer<*>?): Int = proc(procs, 6, "USERENV.dll", "DeleteAppContainerProfile").toCPointer<CFunction<(Long) -> Int>>()!!(address(pszAppContainerName))

fun DeleteAppContainerProfile(pszAppContainerName: CValuesRef<*>?): Int = memScoped { DeleteAppContainerProfile(pszAppContainerName?.getPointer(this)) }

fun GetAppContainerRegistryLocation(desiredAccess: UInt, phAppContainerKey: CPointer<*>?): Int = proc(procs, 7, "USERENV.dll", "GetAppContainerRegistryLocation").toCPointer<CFunction<(Int, Long) -> Int>>()!!(desiredAccess.toInt(), address(phAppContainerKey))

fun GetAppContainerRegistryLocation(desiredAccess: UInt, phAppContainerKey: CValuesRef<*>?): Int = memScoped { GetAppContainerRegistryLocation(desiredAccess, phAppContainerKey?.getPointer(this)) }

fun GetAppContainerFolderPath(pszAppContainerSid: CPointer<*>?, ppszPath: CPointer<*>?): Int = proc(procs, 8, "USERENV.dll", "GetAppContainerFolderPath").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pszAppContainerSid), address(ppszPath))

fun GetAppContainerFolderPath(pszAppContainerSid: CValuesRef<*>?, ppszPath: CValuesRef<*>?): Int = memScoped { GetAppContainerFolderPath(pszAppContainerSid?.getPointer(this), ppszPath?.getPointer(this)) }

fun DeriveRestrictedAppContainerSidFromAppContainerSidAndRestrictedName(psidAppContainerSid: CPointer<*>?, pszRestrictedAppContainerName: CPointer<*>?, ppsidRestrictedAppContainerSid: CPointer<*>?): Int = proc(procs, 9, "USERENV.dll", "DeriveRestrictedAppContainerSidFromAppContainerSidAndRestrictedName").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(psidAppContainerSid), address(pszRestrictedAppContainerName), address(ppsidRestrictedAppContainerSid))

fun DeriveRestrictedAppContainerSidFromAppContainerSidAndRestrictedName(psidAppContainerSid: CValuesRef<*>?, pszRestrictedAppContainerName: CValuesRef<*>?, ppsidRestrictedAppContainerSid: CValuesRef<*>?): Int = memScoped { DeriveRestrictedAppContainerSidFromAppContainerSidAndRestrictedName(psidAppContainerSid?.getPointer(this), pszRestrictedAppContainerName?.getPointer(this), ppsidRestrictedAppContainerSid?.getPointer(this)) }

fun DeriveAppContainerSidFromAppContainerName(pszAppContainerName: CPointer<*>?, ppsidAppContainerSid: CPointer<*>?): Int = proc(procs, 10, "USERENV.dll", "DeriveAppContainerSidFromAppContainerName").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pszAppContainerName), address(ppsidAppContainerSid))

fun DeriveAppContainerSidFromAppContainerName(pszAppContainerName: CValuesRef<*>?, ppsidAppContainerSid: CValuesRef<*>?): Int = memScoped { DeriveAppContainerSidFromAppContainerName(pszAppContainerName?.getPointer(this), ppsidAppContainerSid?.getPointer(this)) }

private fun abiIIsolatedAppLauncher_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IIsolatedAppLauncher(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Launch(appUserModelId: CPointer<*>?, arguments: CPointer<*>?, telemetryParameters: CPointer<*>?): Int = checkHresult(abiIIsolatedAppLauncher_3(ptr, appUserModelId, arguments, telemetryParameters))
    fun Launch(appUserModelId: CValuesRef<*>?, arguments: CValuesRef<*>?, telemetryParameters: CValuesRef<*>?): Int = memScoped { Launch(appUserModelId?.getPointer(this), arguments?.getPointer(this), telemetryParameters?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf686878fu, 0x7b42u, 0x4cc4u, 0x96fbf4f3b6e3d24duL)
    }
}

interface IIsolatedAppLauncherImpl {
    fun Launch(appUserModelId: COpaquePointer?, arguments: COpaquePointer?, telemetryParameters: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf686878fu, 0x7b42u, 0x4cc4u, 0x96fbf4f3b6e3d24duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf686878fu, 0x7b42u, 0x4cc4u, 0x96fbf4f3b6e3d24duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IIsolatedAppLauncherImpl).Launch(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIIsolatedProcessLauncher_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIIsolatedProcessLauncher_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIIsolatedProcessLauncher_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedProcessLauncher_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIIsolatedProcessLauncher_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IIsolatedProcessLauncher(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun LaunchProcess(process: CPointer<*>?, arguments: CPointer<*>?, workingDirectory: CPointer<*>?): Int = checkHresult(abiIIsolatedProcessLauncher_3(ptr, process, arguments, workingDirectory))
    fun LaunchProcess(process: CValuesRef<*>?, arguments: CValuesRef<*>?, workingDirectory: CValuesRef<*>?): Int = memScoped { LaunchProcess(process?.getPointer(this), arguments?.getPointer(this), workingDirectory?.getPointer(this)) }
    fun ShareDirectory(hostPath: CPointer<*>?, containerPath: CPointer<*>?, readOnly: Int): Int = checkHresult(abiIIsolatedProcessLauncher_4(ptr, hostPath, containerPath, readOnly))
    fun ShareDirectory(hostPath: CValuesRef<*>?, containerPath: CValuesRef<*>?, readOnly: Int): Int = memScoped { ShareDirectory(hostPath?.getPointer(this), containerPath?.getPointer(this), readOnly) }
    fun GetContainerGuid(guid: CPointer<*>?): Int = checkHresult(abiIIsolatedProcessLauncher_5(ptr, guid))
    fun GetContainerGuid(guid: CValuesRef<*>?): Int = memScoped { GetContainerGuid(guid?.getPointer(this)) }
    fun AllowSetForegroundAccess(pid: UInt): Int = checkHresult(abiIIsolatedProcessLauncher_6(ptr, pid))
    fun IsContainerRunning(running: CPointer<*>?): Int = checkHresult(abiIIsolatedProcessLauncher_7(ptr, running))
    fun IsContainerRunning(running: CValuesRef<*>?): Int = memScoped { IsContainerRunning(running?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1aa24232u, 0x9a91u, 0x4201u, 0x88cb122f9d6522e0uL)
    }
}

interface IIsolatedProcessLauncherImpl {
    fun LaunchProcess(process: COpaquePointer?, arguments: COpaquePointer?, workingDirectory: COpaquePointer?): Int
    fun ShareDirectory(hostPath: COpaquePointer?, containerPath: COpaquePointer?, readOnly: Int): Int
    fun GetContainerGuid(guid: COpaquePointer?): Int
    fun AllowSetForegroundAccess(pid: UInt): Int
    fun IsContainerRunning(running: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1aa24232u, 0x9a91u, 0x4201u, 0x88cb122f9d6522e0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1aa24232u, 0x9a91u, 0x4201u, 0x88cb122f9d6522e0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IIsolatedProcessLauncherImpl).LaunchProcess(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IIsolatedProcessLauncherImpl).ShareDirectory(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIsolatedProcessLauncherImpl).GetContainerGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IIsolatedProcessLauncherImpl).AllowSetForegroundAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIsolatedProcessLauncherImpl).IsContainerRunning(a0) } },
            ))
        }
    }
}

private fun abiIIsolatedProcessLauncher2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IIsolatedProcessLauncher2(ptr: COpaquePointer) : IIsolatedProcessLauncher(ptr) {
    fun LaunchProcess2(process: CPointer<*>?, arguments: CPointer<*>?, workingDirectory: CPointer<*>?, correlationGuid: CPointer<*>?): Int = checkHresult(abiIIsolatedProcessLauncher2_8(ptr, process, arguments, workingDirectory, correlationGuid))
    fun LaunchProcess2(process: CValuesRef<*>?, arguments: CValuesRef<*>?, workingDirectory: CValuesRef<*>?, correlationGuid: CValuesRef<*>?): Int = memScoped { LaunchProcess2(process?.getPointer(this), arguments?.getPointer(this), workingDirectory?.getPointer(this), correlationGuid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x780e4416u, 0x5e72u, 0x4123u, 0x808e66dc6479feefuL)
    }
}

interface IIsolatedProcessLauncher2Impl : IIsolatedProcessLauncherImpl {
    fun LaunchProcess2(process: COpaquePointer?, arguments: COpaquePointer?, workingDirectory: COpaquePointer?, correlationGuid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x780e4416u, 0x5e72u, 0x4123u, 0x808e66dc6479feefuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x780e4416u, 0x5e72u, 0x4123u, 0x808e66dc6479feefuL), guidOf(0x1aa24232u, 0x9a91u, 0x4201u, 0x88cb122f9d6522e0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IIsolatedProcessLauncher2Impl).LaunchProcess(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IIsolatedProcessLauncher2Impl).ShareDirectory(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIsolatedProcessLauncher2Impl).GetContainerGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IIsolatedProcessLauncher2Impl).AllowSetForegroundAccess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIsolatedProcessLauncher2Impl).IsContainerRunning(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IIsolatedProcessLauncher2Impl).LaunchProcess2(a0, a1, a2, a3) } },
            ))
        }
    }
}

val IsolatedAppLauncher: CValue<GUID> get() = guidOf(0xbc812430u, 0xe75eu, 0x4fd1u, 0x96411f9f1e2d9a1fuL)

class IsolatedAppLauncherTelemetryParameters(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var EnableForLaunch: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val CorrelationGUID: GUID get() = memberAt(4L)
}

