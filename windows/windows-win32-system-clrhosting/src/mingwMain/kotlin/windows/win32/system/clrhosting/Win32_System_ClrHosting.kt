@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.clrhosting

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(27)

typealias APPDOMAIN_SECURITY_FLAGS = Int

const val APPDOMAIN_SECURITY_DEFAULT: Int = 0

const val APPDOMAIN_SECURITY_SANDBOXED: Int = 1

const val APPDOMAIN_SECURITY_FORBID_CROSSAD_REVERSE_PINVOKE: Int = 2

const val APPDOMAIN_FORCE_TRIVIAL_WAIT_OPERATIONS: Int = 8

const val DEPRECATED_CLR_API_MESG: String = "This API has been deprecated. Refer to https://go.microsoft.com/fwlink/?LinkId=143720 for more details."

const val CLR_MAJOR_VERSION: UInt = 0x4u

const val CLR_MINOR_VERSION: UInt = 0x0u

const val CLR_BUILD_VERSION: UInt = 0x56ccu

const val CLR_ASSEMBLY_MAJOR_VERSION: UInt = 0x4u

const val CLR_ASSEMBLY_MINOR_VERSION: UInt = 0x0u

const val CLR_ASSEMBLY_BUILD_VERSION: UInt = 0x0u

const val BucketParamsCount: UInt = 0xau

const val BucketParamLength: UInt = 0xffu

val LIBID_mscoree: CValue<GUID> get() = guidOf(0x5477469eu, 0x83b1u, 0x11d2u, 0x8b4900a0c9b7c9c4uL)

val CLSID_CLRStrongName: CValue<GUID> get() = guidOf(0xb79b0acdu, 0xf5cdu, 0x409bu, 0xb5a5a16244610b92uL)

val CLSID_CLRMetaHost: CValue<GUID> get() = guidOf(0x9280188du, 0xe8eu, 0x4867u, 0xb30c7fa83884e8deuL)

val CLSID_CLRMetaHostPolicy: CValue<GUID> get() = guidOf(0x2ebcd49au, 0x1b47u, 0x4a61u, 0xb13a4a03701e594buL)

val CLSID_CLRDebugging: CValue<GUID> get() = guidOf(0xbacc578du, 0xfbddu, 0x48a4u, 0x969f02d932b74634uL)

val CLSID_CLRDebuggingLegacy: CValue<GUID> get() = guidOf(0xdf8395b5u, 0xa4bau, 0x450bu, 0xa77ca9a47762c520uL)

val CLSID_CLRProfiling: CValue<GUID> get() = guidOf(0xbd097ed8u, 0x733eu, 0x43feu, 0x8ed7a95ff9a8448cuL)

fun GetCORSystemDirectory(pbuffer: CPointer<*>?, cchBuffer: UInt, dwLength: CPointer<*>?): Int = proc(procs, 0, "MSCorEE.dll", "GetCORSystemDirectory").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pbuffer), cchBuffer.toInt(), address(dwLength))

fun GetCORSystemDirectory(pbuffer: CValuesRef<*>?, cchBuffer: UInt, dwLength: CValuesRef<*>?): Int = memScoped { GetCORSystemDirectory(pbuffer?.getPointer(this), cchBuffer, dwLength?.getPointer(this)) }

fun GetCORVersion(pbBuffer: CPointer<*>?, cchBuffer: UInt, dwLength: CPointer<*>?): Int = proc(procs, 1, "MSCorEE.dll", "GetCORVersion").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pbBuffer), cchBuffer.toInt(), address(dwLength))

fun GetCORVersion(pbBuffer: CValuesRef<*>?, cchBuffer: UInt, dwLength: CValuesRef<*>?): Int = memScoped { GetCORVersion(pbBuffer?.getPointer(this), cchBuffer, dwLength?.getPointer(this)) }

fun GetFileVersion(szFilename: CPointer<*>?, szBuffer: CPointer<*>?, cchBuffer: UInt, dwLength: CPointer<*>?): Int = proc(procs, 2, "MSCorEE.dll", "GetFileVersion").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(szFilename), address(szBuffer), cchBuffer.toInt(), address(dwLength))

fun GetFileVersion(szFilename: CValuesRef<*>?, szBuffer: CValuesRef<*>?, cchBuffer: UInt, dwLength: CValuesRef<*>?): Int = memScoped { GetFileVersion(szFilename?.getPointer(this), szBuffer?.getPointer(this), cchBuffer, dwLength?.getPointer(this)) }

fun GetCORRequiredVersion(pbuffer: CPointer<*>?, cchBuffer: UInt, dwLength: CPointer<*>?): Int = proc(procs, 3, "MSCorEE.dll", "GetCORRequiredVersion").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pbuffer), cchBuffer.toInt(), address(dwLength))

fun GetCORRequiredVersion(pbuffer: CValuesRef<*>?, cchBuffer: UInt, dwLength: CValuesRef<*>?): Int = memScoped { GetCORRequiredVersion(pbuffer?.getPointer(this), cchBuffer, dwLength?.getPointer(this)) }

fun GetRequestedRuntimeInfo(pExe: CPointer<*>?, pwszVersion: CPointer<*>?, pConfigurationFile: CPointer<*>?, startupFlags: UInt, runtimeInfoFlags: UInt, pDirectory: CPointer<*>?, dwDirectory: UInt, dwDirectoryLength: CPointer<*>?, pVersion: CPointer<*>?, cchBuffer: UInt, dwlength: CPointer<*>?): Int = proc(procs, 4, "MSCorEE.dll", "GetRequestedRuntimeInfo").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(pExe), address(pwszVersion), address(pConfigurationFile), startupFlags.toInt(), runtimeInfoFlags.toInt(), address(pDirectory), dwDirectory.toInt(), address(dwDirectoryLength), address(pVersion), cchBuffer.toInt(), address(dwlength))

fun GetRequestedRuntimeInfo(pExe: CValuesRef<*>?, pwszVersion: CValuesRef<*>?, pConfigurationFile: CValuesRef<*>?, startupFlags: UInt, runtimeInfoFlags: UInt, pDirectory: CValuesRef<*>?, dwDirectory: UInt, dwDirectoryLength: CValuesRef<*>?, pVersion: CValuesRef<*>?, cchBuffer: UInt, dwlength: CValuesRef<*>?): Int = memScoped { GetRequestedRuntimeInfo(pExe?.getPointer(this), pwszVersion?.getPointer(this), pConfigurationFile?.getPointer(this), startupFlags, runtimeInfoFlags, pDirectory?.getPointer(this), dwDirectory, dwDirectoryLength?.getPointer(this), pVersion?.getPointer(this), cchBuffer, dwlength?.getPointer(this)) }

fun GetRequestedRuntimeVersion(pExe: CPointer<*>?, pVersion: CPointer<*>?, cchBuffer: UInt, dwLength: CPointer<*>?): Int = proc(procs, 5, "MSCorEE.dll", "GetRequestedRuntimeVersion").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(pExe), address(pVersion), cchBuffer.toInt(), address(dwLength))

fun GetRequestedRuntimeVersion(pExe: CValuesRef<*>?, pVersion: CValuesRef<*>?, cchBuffer: UInt, dwLength: CValuesRef<*>?): Int = memScoped { GetRequestedRuntimeVersion(pExe?.getPointer(this), pVersion?.getPointer(this), cchBuffer, dwLength?.getPointer(this)) }

fun CorBindToRuntimeHost(pwszVersion: CPointer<*>?, pwszBuildFlavor: CPointer<*>?, pwszHostConfigFile: CPointer<*>?, pReserved: CPointer<*>?, startupFlags: UInt, rclsid: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 6, "MSCorEE.dll", "CorBindToRuntimeHost").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(pwszVersion), address(pwszBuildFlavor), address(pwszHostConfigFile), address(pReserved), startupFlags.toInt(), address(rclsid), address(riid), address(ppv))

fun CorBindToRuntimeHost(pwszVersion: CValuesRef<*>?, pwszBuildFlavor: CValuesRef<*>?, pwszHostConfigFile: CValuesRef<*>?, pReserved: CValuesRef<*>?, startupFlags: UInt, rclsid: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CorBindToRuntimeHost(pwszVersion?.getPointer(this), pwszBuildFlavor?.getPointer(this), pwszHostConfigFile?.getPointer(this), pReserved?.getPointer(this), startupFlags, rclsid?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

fun CorBindToRuntimeEx(pwszVersion: CPointer<*>?, pwszBuildFlavor: CPointer<*>?, startupFlags: UInt, rclsid: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 7, "MSCorEE.dll", "CorBindToRuntimeEx").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(pwszVersion), address(pwszBuildFlavor), startupFlags.toInt(), address(rclsid), address(riid), address(ppv))

fun CorBindToRuntimeEx(pwszVersion: CValuesRef<*>?, pwszBuildFlavor: CValuesRef<*>?, startupFlags: UInt, rclsid: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CorBindToRuntimeEx(pwszVersion?.getPointer(this), pwszBuildFlavor?.getPointer(this), startupFlags, rclsid?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

fun CorBindToRuntimeByCfg(pCfgStream: CPointer<*>?, reserved: UInt, startupFlags: UInt, rclsid: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 8, "MSCorEE.dll", "CorBindToRuntimeByCfg").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(pCfgStream), reserved.toInt(), startupFlags.toInt(), address(rclsid), address(riid), address(ppv))

fun CorBindToRuntimeByCfg(pCfgStream: CValuesRef<*>?, reserved: UInt, startupFlags: UInt, rclsid: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CorBindToRuntimeByCfg(pCfgStream?.getPointer(this), reserved, startupFlags, rclsid?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

fun CorBindToRuntime(pwszVersion: CPointer<*>?, pwszBuildFlavor: CPointer<*>?, rclsid: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 9, "MSCorEE.dll", "CorBindToRuntime").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(pwszVersion), address(pwszBuildFlavor), address(rclsid), address(riid), address(ppv))

fun CorBindToRuntime(pwszVersion: CValuesRef<*>?, pwszBuildFlavor: CValuesRef<*>?, rclsid: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CorBindToRuntime(pwszVersion?.getPointer(this), pwszBuildFlavor?.getPointer(this), rclsid?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

fun CorBindToCurrentRuntime(pwszFileName: CPointer<*>?, rclsid: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 10, "MSCorEE.dll", "CorBindToCurrentRuntime").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pwszFileName), address(rclsid), address(riid), address(ppv))

fun CorBindToCurrentRuntime(pwszFileName: CValuesRef<*>?, rclsid: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CorBindToCurrentRuntime(pwszFileName?.getPointer(this), rclsid?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

fun ClrCreateManagedInstance(pTypeName: CPointer<*>?, riid: CPointer<*>?, ppObject: CPointer<*>?): Int = proc(procs, 11, "MSCorEE.dll", "ClrCreateManagedInstance").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pTypeName), address(riid), address(ppObject))

fun ClrCreateManagedInstance(pTypeName: CValuesRef<*>?, riid: CValuesRef<*>?, ppObject: CValuesRef<*>?): Int = memScoped { ClrCreateManagedInstance(pTypeName?.getPointer(this), riid?.getPointer(this), ppObject?.getPointer(this)) }

fun CorMarkThreadInThreadPool(): Unit = proc(procs, 12, "MSCorEE.dll", "CorMarkThreadInThreadPool").toCPointer<CFunction<() -> Unit>>()!!()

fun RunDll32ShimW(hwnd: CPointer<*>?, hinst: CPointer<*>?, lpszCmdLine: CPointer<*>?, nCmdShow: Int): Int = proc(procs, 13, "MSCorEE.dll", "RunDll32ShimW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hwnd), address(hinst), address(lpszCmdLine), nCmdShow)

fun RunDll32ShimW(hwnd: CValuesRef<*>?, hinst: CValuesRef<*>?, lpszCmdLine: CValuesRef<*>?, nCmdShow: Int): Int = memScoped { RunDll32ShimW(hwnd?.getPointer(this), hinst?.getPointer(this), lpszCmdLine?.getPointer(this), nCmdShow) }

fun LoadLibraryShim(szDllName: CPointer<*>?, szVersion: CPointer<*>?, pvReserved: CPointer<*>?, phModDll: CPointer<*>?): Int = proc(procs, 14, "MSCorEE.dll", "LoadLibraryShim").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(szDllName), address(szVersion), address(pvReserved), address(phModDll))

fun LoadLibraryShim(szDllName: CValuesRef<*>?, szVersion: CValuesRef<*>?, pvReserved: CValuesRef<*>?, phModDll: CValuesRef<*>?): Int = memScoped { LoadLibraryShim(szDllName?.getPointer(this), szVersion?.getPointer(this), pvReserved?.getPointer(this), phModDll?.getPointer(this)) }

fun CallFunctionShim(szDllName: CPointer<*>?, szFunctionName: CPointer<*>?, lpvArgument1: CPointer<*>?, lpvArgument2: CPointer<*>?, szVersion: CPointer<*>?, pvReserved: CPointer<*>?): Int = proc(procs, 15, "MSCorEE.dll", "CallFunctionShim").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(szDllName), address(szFunctionName), address(lpvArgument1), address(lpvArgument2), address(szVersion), address(pvReserved))

fun CallFunctionShim(szDllName: CValuesRef<*>?, szFunctionName: CValuesRef<*>?, lpvArgument1: CValuesRef<*>?, lpvArgument2: CValuesRef<*>?, szVersion: CValuesRef<*>?, pvReserved: CValuesRef<*>?): Int = memScoped { CallFunctionShim(szDllName?.getPointer(this), szFunctionName?.getPointer(this), lpvArgument1?.getPointer(this), lpvArgument2?.getPointer(this), szVersion?.getPointer(this), pvReserved?.getPointer(this)) }

fun GetRealProcAddress(pwszProcName: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 16, "MSCorEE.dll", "GetRealProcAddress").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pwszProcName), address(ppv))

fun GetRealProcAddress(pwszProcName: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetRealProcAddress(pwszProcName?.getPointer(this), ppv?.getPointer(this)) }

fun CorExitProcess(exitCode: Int): Unit = proc(procs, 17, "MSCorEE.dll", "CorExitProcess").toCPointer<CFunction<(Int) -> Unit>>()!!(exitCode)

fun LoadStringRC(iResouceID: UInt, szBuffer: CPointer<*>?, iMax: Int, bQuiet: Int): Int = proc(procs, 18, "MSCorEE.dll", "LoadStringRC").toCPointer<CFunction<(Int, Long, Int, Int) -> Int>>()!!(iResouceID.toInt(), address(szBuffer), iMax, bQuiet)

fun LoadStringRC(iResouceID: UInt, szBuffer: CValuesRef<*>?, iMax: Int, bQuiet: Int): Int = memScoped { LoadStringRC(iResouceID, szBuffer?.getPointer(this), iMax, bQuiet) }

fun LoadStringRCEx(lcid: UInt, iResouceID: UInt, szBuffer: CPointer<*>?, iMax: Int, bQuiet: Int, pcwchUsed: CPointer<*>?): Int = proc(procs, 19, "MSCorEE.dll", "LoadStringRCEx").toCPointer<CFunction<(Int, Int, Long, Int, Int, Long) -> Int>>()!!(lcid.toInt(), iResouceID.toInt(), address(szBuffer), iMax, bQuiet, address(pcwchUsed))

fun LoadStringRCEx(lcid: UInt, iResouceID: UInt, szBuffer: CValuesRef<*>?, iMax: Int, bQuiet: Int, pcwchUsed: CValuesRef<*>?): Int = memScoped { LoadStringRCEx(lcid, iResouceID, szBuffer?.getPointer(this), iMax, bQuiet, pcwchUsed?.getPointer(this)) }

fun LockClrVersion(hostCallback: CPointer<*>?, pBeginHostSetup: CPointer<*>?, pEndHostSetup: CPointer<*>?): Int = proc(procs, 20, "MSCorEE.dll", "LockClrVersion").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hostCallback), address(pBeginHostSetup), address(pEndHostSetup))

fun LockClrVersion(hostCallback: CValuesRef<*>?, pBeginHostSetup: CValuesRef<*>?, pEndHostSetup: CValuesRef<*>?): Int = memScoped { LockClrVersion(hostCallback?.getPointer(this), pBeginHostSetup?.getPointer(this), pEndHostSetup?.getPointer(this)) }

fun CreateDebuggingInterfaceFromVersion(iDebuggerVersion: Int, szDebuggeeVersion: CPointer<*>?, ppCordb: CPointer<*>?): Int = proc(procs, 21, "MSCorEE.dll", "CreateDebuggingInterfaceFromVersion").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(iDebuggerVersion, address(szDebuggeeVersion), address(ppCordb))

fun CreateDebuggingInterfaceFromVersion(iDebuggerVersion: Int, szDebuggeeVersion: CValuesRef<*>?, ppCordb: CValuesRef<*>?): Int = memScoped { CreateDebuggingInterfaceFromVersion(iDebuggerVersion, szDebuggeeVersion?.getPointer(this), ppCordb?.getPointer(this)) }

fun GetVersionFromProcess(hProcess: CPointer<*>?, pVersion: CPointer<*>?, cchBuffer: UInt, dwLength: CPointer<*>?): Int = proc(procs, 22, "MSCorEE.dll", "GetVersionFromProcess").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hProcess), address(pVersion), cchBuffer.toInt(), address(dwLength))

fun GetVersionFromProcess(hProcess: CValuesRef<*>?, pVersion: CValuesRef<*>?, cchBuffer: UInt, dwLength: CValuesRef<*>?): Int = memScoped { GetVersionFromProcess(hProcess?.getPointer(this), pVersion?.getPointer(this), cchBuffer, dwLength?.getPointer(this)) }

fun CorLaunchApplication(dwClickOnceHost: Int, pwzAppFullName: CPointer<*>?, dwManifestPaths: UInt, ppwzManifestPaths: CPointer<*>?, dwActivationData: UInt, ppwzActivationData: CPointer<*>?, lpProcessInformation: CPointer<*>?): Int = proc(procs, 23, "MSCorEE.dll", "CorLaunchApplication").toCPointer<CFunction<(Int, Long, Int, Long, Int, Long, Long) -> Int>>()!!(dwClickOnceHost, address(pwzAppFullName), dwManifestPaths.toInt(), address(ppwzManifestPaths), dwActivationData.toInt(), address(ppwzActivationData), address(lpProcessInformation))

fun CorLaunchApplication(dwClickOnceHost: Int, pwzAppFullName: CValuesRef<*>?, dwManifestPaths: UInt, ppwzManifestPaths: CValuesRef<*>?, dwActivationData: UInt, ppwzActivationData: CValuesRef<*>?, lpProcessInformation: CValuesRef<*>?): Int = memScoped { CorLaunchApplication(dwClickOnceHost, pwzAppFullName?.getPointer(this), dwManifestPaths, ppwzManifestPaths?.getPointer(this), dwActivationData, ppwzActivationData?.getPointer(this), lpProcessInformation?.getPointer(this)) }

fun GetRequestedRuntimeVersionForCLSID(rclsid: CPointer<*>?, pVersion: CPointer<*>?, cchBuffer: UInt, dwLength: CPointer<*>?, dwResolutionFlags: Int): Int = proc(procs, 24, "MSCorEE.dll", "GetRequestedRuntimeVersionForCLSID").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(rclsid), address(pVersion), cchBuffer.toInt(), address(dwLength), dwResolutionFlags)

fun GetRequestedRuntimeVersionForCLSID(rclsid: CValuesRef<*>?, pVersion: CValuesRef<*>?, cchBuffer: UInt, dwLength: CValuesRef<*>?, dwResolutionFlags: Int): Int = memScoped { GetRequestedRuntimeVersionForCLSID(rclsid?.getPointer(this), pVersion?.getPointer(this), cchBuffer, dwLength?.getPointer(this), dwResolutionFlags) }

fun GetCLRIdentityManager(riid: CPointer<*>?, ppManager: CPointer<*>?): Int = proc(procs, 25, "MSCorEE.dll", "GetCLRIdentityManager").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(riid), address(ppManager))

fun GetCLRIdentityManager(riid: CValuesRef<*>?, ppManager: CValuesRef<*>?): Int = memScoped { GetCLRIdentityManager(riid?.getPointer(this), ppManager?.getPointer(this)) }

fun CLRCreateInstance(clsid: CPointer<*>?, riid: CPointer<*>?, ppInterface: CPointer<*>?): Int = proc(procs, 26, "MSCorEE.dll", "CLRCreateInstance").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(clsid), address(riid), address(ppInterface))

fun CLRCreateInstance(clsid: CValuesRef<*>?, riid: CValuesRef<*>?, ppInterface: CValuesRef<*>?): Int = memScoped { CLRCreateInstance(clsid?.getPointer(this), riid?.getPointer(this), ppInterface?.getPointer(this)) }

class AssemblyBindInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwAppDomainId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpReferencedIdentity: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpPostPolicyIdentity: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ePolicyLevel: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

typealias BucketParameterIndex = Int

const val Parameter1: Int = 0

const val Parameter2: Int = 1

const val Parameter3: Int = 2

const val Parameter4: Int = 3

const val Parameter5: Int = 4

const val Parameter6: Int = 5

const val Parameter7: Int = 6

const val Parameter8: Int = 7

const val Parameter9: Int = 8

const val InvalidBucketParamIndex: Int = 9

class BucketParameters(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(5616, 4)

    var fInited: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val pszEventTypeName: CPointer<UShortVar> get() = arrayMemberAt(4L)
    val pszParams: CPointer<UShortVar> get() = arrayMemberAt(514L)
}

val CLRRuntimeHost: CValue<GUID> get() = guidOf(0x90f1a06eu, 0x7712u, 0x4762u, 0x86b57a5eba6bdb02uL)

typealias CLR_DEBUGGING_PROCESS_FLAGS = Int

const val CLR_DEBUGGING_MANAGED_EVENT_PENDING: Int = 1

const val CLR_DEBUGGING_MANAGED_EVENT_DEBUGGER_LAUNCH: Int = 2

class CLR_DEBUGGING_VERSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(10, 2)

    var wStructVersion: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wMajor: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var wMinor: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var wBuild: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var wRevision: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
}

typealias CLSID_RESOLUTION_FLAGS = Int

const val CLSID_RESOLUTION_DEFAULT: Int = 0

const val CLSID_RESOLUTION_REGISTERED: Int = 1

class COR_GC_STATS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ExplicitGCCount: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    val GenCollectionsTaken: CPointer<ULongVar> get() = arrayMemberAt(16L)
    var CommittedKBytes: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var ReservedKBytes: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var Gen0HeapSizeKBytes: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var Gen1HeapSizeKBytes: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    var Gen2HeapSizeKBytes: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var LargeObjectHeapSizeKBytes: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    var KBytesPromotedFromGen0: ULong
        get() = memberAt<ULongVar>(88L).value
        set(value) {
            memberAt<ULongVar>(88L).value = value
        }
    var KBytesPromotedFromGen1: ULong
        get() = memberAt<ULongVar>(96L).value
        set(value) {
            memberAt<ULongVar>(96L).value = value
        }
}

typealias COR_GC_STAT_TYPES = Int

const val COR_GC_COUNTS: Int = 1

const val COR_GC_MEMORYUSAGE: Int = 2

class COR_GC_THREAD_STATS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var PerThreadAllocation: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias COR_GC_THREAD_STATS_TYPES = Int

const val COR_GC_THREAD_HAS_PROMOTED_BYTES: Int = 1

val ComCallUnmarshal: CValue<GUID> get() = guidOf(0x3f281000u, 0xe95au, 0x11d2u, 0x886b00c04f869f04uL)

val ComCallUnmarshalV4: CValue<GUID> get() = guidOf(0x45fb4600u, 0xe6e8u, 0x4928u, 0xb25e50476ff79425uL)

val CorRuntimeHost: CValue<GUID> get() = guidOf(0xcb2f6723u, 0xab3au, 0x11d2u, 0x9c4000c04fa30a3euL)

class CustomDumpItem(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pReserved: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    var itemKind: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias EApiCategories = Int

const val eNoChecks: Int = 0

const val eSynchronization: Int = 1

const val eSharedState: Int = 2

const val eExternalProcessMgmt: Int = 4

const val eSelfAffectingProcessMgmt: Int = 8

const val eExternalThreading: Int = 16

const val eSelfAffectingThreading: Int = 32

const val eSecurityInfrastructure: Int = 64

const val eUI: Int = 128

const val eMayLeakOnAbort: Int = 256

const val eAll: Int = 511

typealias EBindPolicyLevels = Int

const val ePolicyLevelNone: Int = 0

const val ePolicyLevelRetargetable: Int = 1

const val ePolicyUnifiedToCLR: Int = 2

const val ePolicyLevelApp: Int = 4

const val ePolicyLevelPublisher: Int = 8

const val ePolicyLevelHost: Int = 16

const val ePolicyLevelAdmin: Int = 32

const val ePolicyPortability: Int = 64

typealias ECLRAssemblyIdentityFlags = Int

const val CLR_ASSEMBLY_IDENTITY_FLAGS_DEFAULT: Int = 0

typealias EClrEvent = Int

const val Event_DomainUnload: Int = 0

const val Event_ClrDisabled: Int = 1

const val Event_MDAFired: Int = 2

const val Event_StackOverflow: Int = 3

const val MaxClrEvent: Int = 4

typealias EClrFailure = Int

const val FAIL_NonCriticalResource: Int = 0

const val FAIL_CriticalResource: Int = 1

const val FAIL_FatalRuntime: Int = 2

const val FAIL_OrphanedLock: Int = 3

const val FAIL_StackOverflow: Int = 4

const val FAIL_AccessViolation: Int = 5

const val FAIL_CodeContract: Int = 6

const val MaxClrFailure: Int = 7

typealias EClrOperation = Int

const val OPR_ThreadAbort: Int = 0

const val OPR_ThreadRudeAbortInNonCriticalRegion: Int = 1

const val OPR_ThreadRudeAbortInCriticalRegion: Int = 2

const val OPR_AppDomainUnload: Int = 3

const val OPR_AppDomainRudeUnload: Int = 4

const val OPR_ProcessExit: Int = 5

const val OPR_FinalizerRun: Int = 6

const val MaxClrOperation: Int = 7

typealias EClrUnhandledException = Int

const val eRuntimeDeterminedPolicy: Int = 0

const val eHostDeterminedPolicy: Int = 1

typealias EContextType = Int

const val eCurrentContext: Int = 0

const val eRestrictedContext: Int = 1

typealias ECustomDumpFlavor = Int

const val DUMP_FLAVOR_Mini: Int = 0

const val DUMP_FLAVOR_CriticalCLRState: Int = 1

const val DUMP_FLAVOR_NonHeapCLRState: Int = 2

const val DUMP_FLAVOR_Default: Int = 0

typealias ECustomDumpItemKind = Int

const val DUMP_ITEM_None: Int = 0

typealias EHostApplicationPolicy = Int

const val HOST_APPLICATION_BINDING_POLICY: Int = 1

typealias EHostBindingPolicyModifyFlags = Int

const val HOST_BINDING_POLICY_MODIFY_DEFAULT: Int = 0

const val HOST_BINDING_POLICY_MODIFY_CHAIN: Int = 1

const val HOST_BINDING_POLICY_MODIFY_REMOVE: Int = 2

const val HOST_BINDING_POLICY_MODIFY_MAX: Int = 3

typealias EInitializeNewDomainFlags = Int

const val eInitializeNewDomainFlags_None: Int = 0

const val eInitializeNewDomainFlags_NoSecurityChanges: Int = 2

typealias EMemoryAvailable = Int

const val eMemoryAvailableLow: Int = 1

const val eMemoryAvailableNeutral: Int = 2

const val eMemoryAvailableHigh: Int = 3

typealias EMemoryCriticalLevel = Int

const val eTaskCritical: Int = 0

const val eAppDomainCritical: Int = 1

const val eProcessCritical: Int = 2

typealias EPolicyAction = Int

const val eNoAction: Int = 0

const val eThrowException: Int = 1

const val eAbortThread: Int = 2

const val eRudeAbortThread: Int = 3

const val eUnloadAppDomain: Int = 4

const val eRudeUnloadAppDomain: Int = 5

const val eExitProcess: Int = 6

const val eFastExitProcess: Int = 7

const val eRudeExitProcess: Int = 8

const val eDisableRuntime: Int = 9

const val MaxPolicyAction: Int = 10

typealias ESymbolReadingPolicy = Int

const val eSymbolReadingNever: Int = 0

const val eSymbolReadingAlways: Int = 1

const val eSymbolReadingFullTrustOnly: Int = 2

typealias ETaskType = Int

const val TT_DEBUGGERHELPER: Int = 1

const val TT_GC: Int = 2

const val TT_FINALIZER: Int = 4

const val TT_THREADPOOL_TIMER: Int = 8

const val TT_THREADPOOL_GATE: Int = 16

const val TT_THREADPOOL_WORKER: Int = 32

const val TT_THREADPOOL_IOCOMPLETION: Int = 64

const val TT_ADUNLOAD: Int = 128

const val TT_USER: Int = 256

const val TT_THREADPOOL_WAIT: Int = 512

const val TT_UNKNOWN: Int = -2147483648

typealias HOST_TYPE = Int

const val HOST_TYPE_DEFAULT: Int = 0

const val HOST_TYPE_APPLAUNCH: Int = 1

const val HOST_TYPE_CORFLAG: Int = 2

private fun abiIActionOnCLREvent_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IActionOnCLREvent(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnEvent(event: Int, data: CPointer<*>?): Int = checkHresult(abiIActionOnCLREvent_3(ptr, event, data))
    fun OnEvent(event: Int, data: CValuesRef<*>?): Int = memScoped { OnEvent(event, data?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x607be24bu, 0xd91bu, 0x4e28u, 0xa24261871ce56e35uL)
    }
}

interface IActionOnCLREventImpl {
    fun OnEvent(event: Int, data: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x607be24bu, 0xd91bu, 0x4e28u, 0xa24261871ce56e35uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x607be24bu, 0xd91bu, 0x4e28u, 0xa24261871ce56e35uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IActionOnCLREventImpl).OnEvent(a0, a1) } },
            ))
        }
    }
}

private fun abiIApartmentCallback_3(self: COpaquePointer?, a0: ULong, a1: ULong): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong())

open class IApartmentCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun DoCallback(pFunc: ULong, pData: ULong): Int = checkHresult(abiIApartmentCallback_3(ptr, pFunc, pData))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x178e5337u, 0x1528u, 0x4591u, 0xb1c91c6e484686d8uL)
    }
}

interface IApartmentCallbackImpl {
    fun DoCallback(pFunc: ULong, pData: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x178e5337u, 0x1528u, 0x4591u, 0xb1c91c6e484686d8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x178e5337u, 0x1528u, 0x4591u, 0xb1c91c6e484686d8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as IApartmentCallbackImpl).DoCallback(a0, a1) } },
            ))
        }
    }
}

private fun abiIAppDomainBinding_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppDomainBinding(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnAppDomain(pAppdomain: CPointer<*>?): Int = checkHresult(abiIAppDomainBinding_3(ptr, pAppdomain))
    fun OnAppDomain(pAppdomain: CValuesRef<*>?): Int = memScoped { OnAppDomain(pAppdomain?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c2b07a7u, 0x1e98u, 0x11d3u, 0x872f00c04f79ed0duL)
    }
}

interface IAppDomainBindingImpl {
    fun OnAppDomain(pAppdomain: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c2b07a7u, 0x1e98u, 0x11d3u, 0x872f00c04f79ed0duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5c2b07a7u, 0x1e98u, 0x11d3u, 0x872f00c04f79ed0duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppDomainBindingImpl).OnAppDomain(a0) } },
            ))
        }
    }
}

private fun abiICLRAppDomainResourceMonitor_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiICLRAppDomainResourceMonitor_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiICLRAppDomainResourceMonitor_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class ICLRAppDomainResourceMonitor(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCurrentAllocated(dwAppDomainId: UInt, pBytesAllocated: CPointer<*>?): Int = checkHresult(abiICLRAppDomainResourceMonitor_3(ptr, dwAppDomainId, pBytesAllocated))
    fun GetCurrentAllocated(dwAppDomainId: UInt, pBytesAllocated: CValuesRef<*>?): Int = memScoped { GetCurrentAllocated(dwAppDomainId, pBytesAllocated?.getPointer(this)) }
    fun GetCurrentSurvived(dwAppDomainId: UInt, pAppDomainBytesSurvived: CPointer<*>?, pTotalBytesSurvived: CPointer<*>?): Int = checkHresult(abiICLRAppDomainResourceMonitor_4(ptr, dwAppDomainId, pAppDomainBytesSurvived, pTotalBytesSurvived))
    fun GetCurrentSurvived(dwAppDomainId: UInt, pAppDomainBytesSurvived: CValuesRef<*>?, pTotalBytesSurvived: CValuesRef<*>?): Int = memScoped { GetCurrentSurvived(dwAppDomainId, pAppDomainBytesSurvived?.getPointer(this), pTotalBytesSurvived?.getPointer(this)) }
    fun GetCurrentCpuTime(dwAppDomainId: UInt, pMilliseconds: CPointer<*>?): Int = checkHresult(abiICLRAppDomainResourceMonitor_5(ptr, dwAppDomainId, pMilliseconds))
    fun GetCurrentCpuTime(dwAppDomainId: UInt, pMilliseconds: CValuesRef<*>?): Int = memScoped { GetCurrentCpuTime(dwAppDomainId, pMilliseconds?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc62de18cu, 0x2e23u, 0x4aeau, 0x8423b40c1fc59eaeuL)
    }
}

interface ICLRAppDomainResourceMonitorImpl {
    fun GetCurrentAllocated(dwAppDomainId: UInt, pBytesAllocated: COpaquePointer?): Int
    fun GetCurrentSurvived(dwAppDomainId: UInt, pAppDomainBytesSurvived: COpaquePointer?, pTotalBytesSurvived: COpaquePointer?): Int
    fun GetCurrentCpuTime(dwAppDomainId: UInt, pMilliseconds: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc62de18cu, 0x2e23u, 0x4aeau, 0x8423b40c1fc59eaeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc62de18cu, 0x2e23u, 0x4aeau, 0x8423b40c1fc59eaeuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICLRAppDomainResourceMonitorImpl).GetCurrentAllocated(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICLRAppDomainResourceMonitorImpl).GetCurrentSurvived(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICLRAppDomainResourceMonitorImpl).GetCurrentCpuTime(a0, a1) } },
            ))
        }
    }
}

private fun abiICLRAssemblyIdentityManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiICLRAssemblyIdentityManager_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiICLRAssemblyIdentityManager_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiICLRAssemblyIdentityManager_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiICLRAssemblyIdentityManager_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiICLRAssemblyIdentityManager_8(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiICLRAssemblyIdentityManager_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ICLRAssemblyIdentityManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCLRAssemblyReferenceList(ppwzAssemblyReferences: CPointer<*>?, dwNumOfReferences: UInt, ppReferenceList: CPointer<*>?): Int = checkHresult(abiICLRAssemblyIdentityManager_3(ptr, ppwzAssemblyReferences, dwNumOfReferences, ppReferenceList))
    fun GetCLRAssemblyReferenceList(ppwzAssemblyReferences: CValuesRef<*>?, dwNumOfReferences: UInt, ppReferenceList: CValuesRef<*>?): Int = memScoped { GetCLRAssemblyReferenceList(ppwzAssemblyReferences?.getPointer(this), dwNumOfReferences, ppReferenceList?.getPointer(this)) }
    fun GetBindingIdentityFromFile(pwzFilePath: CPointer<*>?, dwFlags: UInt, pwzBuffer: CPointer<*>?, pcchBufferSize: CPointer<*>?): Int = checkHresult(abiICLRAssemblyIdentityManager_4(ptr, pwzFilePath, dwFlags, pwzBuffer, pcchBufferSize))
    fun GetBindingIdentityFromFile(pwzFilePath: CValuesRef<*>?, dwFlags: UInt, pwzBuffer: CValuesRef<*>?, pcchBufferSize: CValuesRef<*>?): Int = memScoped { GetBindingIdentityFromFile(pwzFilePath?.getPointer(this), dwFlags, pwzBuffer?.getPointer(this), pcchBufferSize?.getPointer(this)) }
    fun GetBindingIdentityFromStream(pStream: CPointer<*>?, dwFlags: UInt, pwzBuffer: CPointer<*>?, pcchBufferSize: CPointer<*>?): Int = checkHresult(abiICLRAssemblyIdentityManager_5(ptr, pStream, dwFlags, pwzBuffer, pcchBufferSize))
    fun GetBindingIdentityFromStream(pStream: CValuesRef<*>?, dwFlags: UInt, pwzBuffer: CValuesRef<*>?, pcchBufferSize: CValuesRef<*>?): Int = memScoped { GetBindingIdentityFromStream(pStream?.getPointer(this), dwFlags, pwzBuffer?.getPointer(this), pcchBufferSize?.getPointer(this)) }
    fun GetReferencedAssembliesFromFile(pwzFilePath: CPointer<*>?, dwFlags: UInt, pExcludeAssembliesList: CPointer<*>?, ppReferenceEnum: CPointer<*>?): Int = checkHresult(abiICLRAssemblyIdentityManager_6(ptr, pwzFilePath, dwFlags, pExcludeAssembliesList, ppReferenceEnum))
    fun GetReferencedAssembliesFromFile(pwzFilePath: CValuesRef<*>?, dwFlags: UInt, pExcludeAssembliesList: CValuesRef<*>?, ppReferenceEnum: CValuesRef<*>?): Int = memScoped { GetReferencedAssembliesFromFile(pwzFilePath?.getPointer(this), dwFlags, pExcludeAssembliesList?.getPointer(this), ppReferenceEnum?.getPointer(this)) }
    fun GetReferencedAssembliesFromStream(pStream: CPointer<*>?, dwFlags: UInt, pExcludeAssembliesList: CPointer<*>?, ppReferenceEnum: CPointer<*>?): Int = checkHresult(abiICLRAssemblyIdentityManager_7(ptr, pStream, dwFlags, pExcludeAssembliesList, ppReferenceEnum))
    fun GetReferencedAssembliesFromStream(pStream: CValuesRef<*>?, dwFlags: UInt, pExcludeAssembliesList: CValuesRef<*>?, ppReferenceEnum: CValuesRef<*>?): Int = memScoped { GetReferencedAssembliesFromStream(pStream?.getPointer(this), dwFlags, pExcludeAssembliesList?.getPointer(this), ppReferenceEnum?.getPointer(this)) }
    fun GetProbingAssembliesFromReference(dwMachineType: UInt, dwFlags: UInt, pwzReferenceIdentity: CPointer<*>?, ppProbingAssemblyEnum: CPointer<*>?): Int = checkHresult(abiICLRAssemblyIdentityManager_8(ptr, dwMachineType, dwFlags, pwzReferenceIdentity, ppProbingAssemblyEnum))
    fun GetProbingAssembliesFromReference(dwMachineType: UInt, dwFlags: UInt, pwzReferenceIdentity: CValuesRef<*>?, ppProbingAssemblyEnum: CValuesRef<*>?): Int = memScoped { GetProbingAssembliesFromReference(dwMachineType, dwFlags, pwzReferenceIdentity?.getPointer(this), ppProbingAssemblyEnum?.getPointer(this)) }
    fun IsStronglyNamed(pwzAssemblyIdentity: CPointer<*>?, pbIsStronglyNamed: CPointer<*>?): Int = checkHresult(abiICLRAssemblyIdentityManager_9(ptr, pwzAssemblyIdentity, pbIsStronglyNamed))
    fun IsStronglyNamed(pwzAssemblyIdentity: CValuesRef<*>?, pbIsStronglyNamed: CValuesRef<*>?): Int = memScoped { IsStronglyNamed(pwzAssemblyIdentity?.getPointer(this), pbIsStronglyNamed?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x15f0a9dau, 0x3ff6u, 0x4393u, 0x9da9fdfd284e6972uL)
    }
}

interface ICLRAssemblyIdentityManagerImpl {
    fun GetCLRAssemblyReferenceList(ppwzAssemblyReferences: COpaquePointer?, dwNumOfReferences: UInt, ppReferenceList: COpaquePointer?): Int
    fun GetBindingIdentityFromFile(pwzFilePath: COpaquePointer?, dwFlags: UInt, pwzBuffer: COpaquePointer?, pcchBufferSize: COpaquePointer?): Int
    fun GetBindingIdentityFromStream(pStream: COpaquePointer?, dwFlags: UInt, pwzBuffer: COpaquePointer?, pcchBufferSize: COpaquePointer?): Int
    fun GetReferencedAssembliesFromFile(pwzFilePath: COpaquePointer?, dwFlags: UInt, pExcludeAssembliesList: COpaquePointer?, ppReferenceEnum: COpaquePointer?): Int
    fun GetReferencedAssembliesFromStream(pStream: COpaquePointer?, dwFlags: UInt, pExcludeAssembliesList: COpaquePointer?, ppReferenceEnum: COpaquePointer?): Int
    fun GetProbingAssembliesFromReference(dwMachineType: UInt, dwFlags: UInt, pwzReferenceIdentity: COpaquePointer?, ppProbingAssemblyEnum: COpaquePointer?): Int
    fun IsStronglyNamed(pwzAssemblyIdentity: COpaquePointer?, pbIsStronglyNamed: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x15f0a9dau, 0x3ff6u, 0x4393u, 0x9da9fdfd284e6972uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x15f0a9dau, 0x3ff6u, 0x4393u, 0x9da9fdfd284e6972uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICLRAssemblyIdentityManagerImpl).GetCLRAssemblyReferenceList(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICLRAssemblyIdentityManagerImpl).GetBindingIdentityFromFile(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICLRAssemblyIdentityManagerImpl).GetBindingIdentityFromStream(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICLRAssemblyIdentityManagerImpl).GetReferencedAssembliesFromFile(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICLRAssemblyIdentityManagerImpl).GetReferencedAssembliesFromStream(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICLRAssemblyIdentityManagerImpl).GetProbingAssembliesFromReference(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICLRAssemblyIdentityManagerImpl).IsStronglyNamed(a0, a1) } },
            ))
        }
    }
}

private fun abiICLRAssemblyReferenceList_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICLRAssemblyReferenceList_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ICLRAssemblyReferenceList(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsStringAssemblyReferenceInList(pwzAssemblyName: CPointer<*>?): Int = checkHresult(abiICLRAssemblyReferenceList_3(ptr, pwzAssemblyName))
    fun IsStringAssemblyReferenceInList(pwzAssemblyName: CValuesRef<*>?): Int = memScoped { IsStringAssemblyReferenceInList(pwzAssemblyName?.getPointer(this)) }
    fun IsAssemblyReferenceInList(pName: CPointer<*>?): Int = checkHresult(abiICLRAssemblyReferenceList_4(ptr, pName))
    fun IsAssemblyReferenceInList(pName: CValuesRef<*>?): Int = memScoped { IsAssemblyReferenceInList(pName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b2c9750u, 0x2e66u, 0x4bdau, 0x8b440a642c5cd733uL)
    }
}

interface ICLRAssemblyReferenceListImpl {
    fun IsStringAssemblyReferenceInList(pwzAssemblyName: COpaquePointer?): Int
    fun IsAssemblyReferenceInList(pName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b2c9750u, 0x2e66u, 0x4bdau, 0x8b440a642c5cd733uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1b2c9750u, 0x2e66u, 0x4bdau, 0x8b440a642c5cd733uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICLRAssemblyReferenceListImpl).IsStringAssemblyReferenceInList(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICLRAssemblyReferenceListImpl).IsAssemblyReferenceInList(a0) } },
            ))
        }
    }
}

private fun abiICLRControl_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICLRControl_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ICLRControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCLRManager(riid: CPointer<*>?, ppObject: CPointer<*>?): Int = checkHresult(abiICLRControl_3(ptr, riid, ppObject))
    fun GetCLRManager(riid: CValuesRef<*>?, ppObject: CValuesRef<*>?): Int = memScoped { GetCLRManager(riid?.getPointer(this), ppObject?.getPointer(this)) }
    fun SetAppDomainManagerType(pwzAppDomainManagerAssembly: CPointer<*>?, pwzAppDomainManagerType: CPointer<*>?): Int = checkHresult(abiICLRControl_4(ptr, pwzAppDomainManagerAssembly, pwzAppDomainManagerType))
    fun SetAppDomainManagerType(pwzAppDomainManagerAssembly: CValuesRef<*>?, pwzAppDomainManagerType: CValuesRef<*>?): Int = memScoped { SetAppDomainManagerType(pwzAppDomainManagerAssembly?.getPointer(this), pwzAppDomainManagerType?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9065597eu, 0xd1a1u, 0x4fb2u, 0xb6ba7e1fce230f61uL)
    }
}

interface ICLRControlImpl {
    fun GetCLRManager(riid: COpaquePointer?, ppObject: COpaquePointer?): Int
    fun SetAppDomainManagerType(pwzAppDomainManagerAssembly: COpaquePointer?, pwzAppDomainManagerType: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9065597eu, 0xd1a1u, 0x4fb2u, 0xb6ba7e1fce230f61uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9065597eu, 0xd1a1u, 0x4fb2u, 0xb6ba7e1fce230f61uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICLRControlImpl).GetCLRManager(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICLRControlImpl).SetAppDomainManagerType(a0, a1) } },
            ))
        }
    }
}

private fun abiICLRDebugManager_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiICLRDebugManager_4(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiICLRDebugManager_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICLRDebugManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICLRDebugManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICLRDebugManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICLRDebugManager_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class ICLRDebugManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun BeginConnection(dwConnectionId: UInt, szConnectionName: CPointer<*>?): Int = checkHresult(abiICLRDebugManager_3(ptr, dwConnectionId, szConnectionName))
    fun BeginConnection(dwConnectionId: UInt, szConnectionName: CValuesRef<*>?): Int = memScoped { BeginConnection(dwConnectionId, szConnectionName?.getPointer(this)) }
    fun SetConnectionTasks(id: UInt, dwCount: UInt, ppCLRTask: CPointer<*>?): Int = checkHresult(abiICLRDebugManager_4(ptr, id, dwCount, ppCLRTask))
    fun SetConnectionTasks(id: UInt, dwCount: UInt, ppCLRTask: CValuesRef<*>?): Int = memScoped { SetConnectionTasks(id, dwCount, ppCLRTask?.getPointer(this)) }
    fun EndConnection(dwConnectionId: UInt): Int = checkHresult(abiICLRDebugManager_5(ptr, dwConnectionId))
    fun SetDacl(pacl: CPointer<*>?): Int = checkHresult(abiICLRDebugManager_6(ptr, pacl))
    fun SetDacl(pacl: CValuesRef<*>?): Int = memScoped { SetDacl(pacl?.getPointer(this)) }
    fun GetDacl(pacl: CPointer<*>?): Int = checkHresult(abiICLRDebugManager_7(ptr, pacl))
    fun GetDacl(pacl: CValuesRef<*>?): Int = memScoped { GetDacl(pacl?.getPointer(this)) }
    fun IsDebuggerAttached(pbAttached: CPointer<*>?): Int = checkHresult(abiICLRDebugManager_8(ptr, pbAttached))
    fun IsDebuggerAttached(pbAttached: CValuesRef<*>?): Int = memScoped { IsDebuggerAttached(pbAttached?.getPointer(this)) }
    fun SetSymbolReadingPolicy(policy: Int): Int = checkHresult(abiICLRDebugManager_9(ptr, policy))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcaec6u, 0x2ac0u, 0x43a9u, 0xacf91e36c139b10duL)
    }
}

interface ICLRDebugManagerImpl {
    fun BeginConnection(dwConnectionId: UInt, szConnectionName: COpaquePointer?): Int
    fun SetConnectionTasks(id: UInt, dwCount: UInt, ppCLRTask: COpaquePointer?): Int
    fun EndConnection(dwConnectionId: UInt): Int
    fun SetDacl(pacl: COpaquePointer?): Int
    fun GetDacl(pacl: COpaquePointer?): Int
    fun IsDebuggerAttached(pbAttached: COpaquePointer?): Int
    fun SetSymbolReadingPolicy(policy: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcaec6u, 0x2ac0u, 0x43a9u, 0xacf91e36c139b10duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcaec6u, 0x2ac0u, 0x43a9u, 0xacf91e36c139b10duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICLRDebugManagerImpl).BeginConnection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICLRDebugManagerImpl).SetConnectionTasks(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICLRDebugManagerImpl).EndConnection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICLRDebugManagerImpl).SetDacl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICLRDebugManagerImpl).GetDacl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICLRDebugManagerImpl).IsDebuggerAttached(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ICLRDebugManagerImpl).SetSymbolReadingPolicy(a0) } },
            ))
        }
    }
}

private fun abiICLRDebugging_3(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6), address(a7))

private fun abiICLRDebugging_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ICLRDebugging(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OpenVirtualProcess(moduleBaseAddress: ULong, pDataTarget: CPointer<*>?, pLibraryProvider: CPointer<*>?, pMaxDebuggerSupportedVersion: CPointer<*>?, riidProcess: CPointer<*>?, ppProcess: CPointer<*>?, pVersion: CPointer<*>?, pdwFlags: CPointer<*>?): Int = checkHresult(abiICLRDebugging_3(ptr, moduleBaseAddress, pDataTarget, pLibraryProvider, pMaxDebuggerSupportedVersion, riidProcess, ppProcess, pVersion, pdwFlags))
    fun OpenVirtualProcess(moduleBaseAddress: ULong, pDataTarget: CValuesRef<*>?, pLibraryProvider: CValuesRef<*>?, pMaxDebuggerSupportedVersion: CValuesRef<*>?, riidProcess: CValuesRef<*>?, ppProcess: CValuesRef<*>?, pVersion: CValuesRef<*>?, pdwFlags: CValuesRef<*>?): Int = memScoped { OpenVirtualProcess(moduleBaseAddress, pDataTarget?.getPointer(this), pLibraryProvider?.getPointer(this), pMaxDebuggerSupportedVersion?.getPointer(this), riidProcess?.getPointer(this), ppProcess?.getPointer(this), pVersion?.getPointer(this), pdwFlags?.getPointer(this)) }
    fun CanUnloadNow(hModule: CPointer<*>?): Int = checkHresult(abiICLRDebugging_4(ptr, hModule))
    fun CanUnloadNow(hModule: CValuesRef<*>?): Int = memScoped { CanUnloadNow(hModule?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd28f3c5au, 0x9634u, 0x4206u, 0xa509477552eefb10uL)
    }
}

interface ICLRDebuggingImpl {
    fun OpenVirtualProcess(moduleBaseAddress: ULong, pDataTarget: COpaquePointer?, pLibraryProvider: COpaquePointer?, pMaxDebuggerSupportedVersion: COpaquePointer?, riidProcess: COpaquePointer?, ppProcess: COpaquePointer?, pVersion: COpaquePointer?, pdwFlags: COpaquePointer?): Int
    fun CanUnloadNow(hModule: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd28f3c5au, 0x9634u, 0x4206u, 0xa509477552eefb10uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd28f3c5au, 0x9634u, 0x4206u, 0xa509477552eefb10uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ICLRDebuggingImpl).OpenVirtualProcess(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICLRDebuggingImpl).CanUnloadNow(a0) } },
            ))
        }
    }
}

private fun abiICLRDebuggingLibraryProvider_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

open class ICLRDebuggingLibraryProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ProvideLibrary(pwszFileName: CPointer<*>?, dwTimestamp: UInt, dwSizeOfImage: UInt, phModule: CPointer<*>?): Int = checkHresult(abiICLRDebuggingLibraryProvider_3(ptr, pwszFileName, dwTimestamp, dwSizeOfImage, phModule))
    fun ProvideLibrary(pwszFileName: CValuesRef<*>?, dwTimestamp: UInt, dwSizeOfImage: UInt, phModule: CValuesRef<*>?): Int = memScoped { ProvideLibrary(pwszFileName?.getPointer(this), dwTimestamp, dwSizeOfImage, phModule?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3151c08du, 0x4d09u, 0x4f9bu, 0x88382880bf18fe51uL)
    }
}

interface ICLRDebuggingLibraryProviderImpl {
    fun ProvideLibrary(pwszFileName: COpaquePointer?, dwTimestamp: UInt, dwSizeOfImage: UInt, phModule: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3151c08du, 0x4d09u, 0x4f9bu, 0x88382880bf18fe51uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3151c08du, 0x4d09u, 0x4f9bu, 0x88382880bf18fe51uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ICLRDebuggingLibraryProviderImpl).ProvideLibrary(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiICLRDomainManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiICLRDomainManager_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class ICLRDomainManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetAppDomainManagerType(wszAppDomainManagerAssembly: CPointer<*>?, wszAppDomainManagerType: CPointer<*>?, dwInitializeDomainFlags: Int): Int = checkHresult(abiICLRDomainManager_3(ptr, wszAppDomainManagerAssembly, wszAppDomainManagerType, dwInitializeDomainFlags))
    fun SetAppDomainManagerType(wszAppDomainManagerAssembly: CValuesRef<*>?, wszAppDomainManagerType: CValuesRef<*>?, dwInitializeDomainFlags: Int): Int = memScoped { SetAppDomainManagerType(wszAppDomainManagerAssembly?.getPointer(this), wszAppDomainManagerType?.getPointer(this), dwInitializeDomainFlags) }
    fun SetPropertiesForDefaultAppDomain(nProperties: UInt, pwszPropertyNames: CPointer<*>?, pwszPropertyValues: CPointer<*>?): Int = checkHresult(abiICLRDomainManager_4(ptr, nProperties, pwszPropertyNames, pwszPropertyValues))
    fun SetPropertiesForDefaultAppDomain(nProperties: UInt, pwszPropertyNames: CValuesRef<*>?, pwszPropertyValues: CValuesRef<*>?): Int = memScoped { SetPropertiesForDefaultAppDomain(nProperties, pwszPropertyNames?.getPointer(this), pwszPropertyValues?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x270d00a2u, 0x8e15u, 0x4d0bu, 0xadeb37bc3e47df77uL)
    }
}

interface ICLRDomainManagerImpl {
    fun SetAppDomainManagerType(wszAppDomainManagerAssembly: COpaquePointer?, wszAppDomainManagerType: COpaquePointer?, dwInitializeDomainFlags: Int): Int
    fun SetPropertiesForDefaultAppDomain(nProperties: UInt, pwszPropertyNames: COpaquePointer?, pwszPropertyValues: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x270d00a2u, 0x8e15u, 0x4d0bu, 0xadeb37bc3e47df77uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x270d00a2u, 0x8e15u, 0x4d0bu, 0xadeb37bc3e47df77uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ICLRDomainManagerImpl).SetAppDomainManagerType(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICLRDomainManagerImpl).SetPropertiesForDefaultAppDomain(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiICLRErrorReportingManager_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICLRErrorReportingManager_4(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?, a3: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2), a3.toInt())

private fun abiICLRErrorReportingManager_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ICLRErrorReportingManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetBucketParametersForCurrentException(pParams: CPointer<*>?): Int = checkHresult(abiICLRErrorReportingManager_3(ptr, pParams))
    fun GetBucketParametersForCurrentException(pParams: CValuesRef<*>?): Int = memScoped { GetBucketParametersForCurrentException(pParams?.getPointer(this)) }
    fun BeginCustomDump(dwFlavor: Int, dwNumItems: UInt, items: CPointer<*>?, dwReserved: UInt): Int = checkHresult(abiICLRErrorReportingManager_4(ptr, dwFlavor, dwNumItems, items, dwReserved))
    fun BeginCustomDump(dwFlavor: Int, dwNumItems: UInt, items: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { BeginCustomDump(dwFlavor, dwNumItems, items?.getPointer(this), dwReserved) }
    fun EndCustomDump(): Int = checkHresult(abiICLRErrorReportingManager_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x980d2f1au, 0xbf79u, 0x4c08u, 0x812abb9778928f78uL)
    }
}

interface ICLRErrorReportingManagerImpl {
    fun GetBucketParametersForCurrentException(pParams: COpaquePointer?): Int
    fun BeginCustomDump(dwFlavor: Int, dwNumItems: UInt, items: COpaquePointer?, dwReserved: UInt): Int
    fun EndCustomDump(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x980d2f1au, 0xbf79u, 0x4c08u, 0x812abb9778928f78uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x980d2f1au, 0xbf79u, 0x4c08u, 0x812abb9778928f78uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICLRErrorReportingManagerImpl).GetBucketParametersForCurrentException(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ICLRErrorReportingManagerImpl).BeginCustomDump(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICLRErrorReportingManagerImpl).EndCustomDump() } },
            ))
        }
    }
}

private fun abiICLRGCManager_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICLRGCManager_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICLRGCManager_5(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

open class ICLRGCManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Collect(Generation: Int): Int = checkHresult(abiICLRGCManager_3(ptr, Generation))
    fun GetStats(pStats: CPointer<*>?): Int = checkHresult(abiICLRGCManager_4(ptr, pStats))
    fun GetStats(pStats: CValuesRef<*>?): Int = memScoped { GetStats(pStats?.getPointer(this)) }
    fun SetGCStartupLimits(SegmentSize: UInt, MaxGen0Size: UInt): Int = checkHresult(abiICLRGCManager_5(ptr, SegmentSize, MaxGen0Size))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x54d9007eu, 0xa8e2u, 0x4885u, 0xb7bff998deee4f2auL)
    }
}

interface ICLRGCManagerImpl {
    fun Collect(Generation: Int): Int
    fun GetStats(pStats: COpaquePointer?): Int
    fun SetGCStartupLimits(SegmentSize: UInt, MaxGen0Size: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x54d9007eu, 0xa8e2u, 0x4885u, 0xb7bff998deee4f2auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x54d9007eu, 0xa8e2u, 0x4885u, 0xb7bff998deee4f2auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ICLRGCManagerImpl).Collect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICLRGCManagerImpl).GetStats(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as ICLRGCManagerImpl).SetGCStartupLimits(a0, a1) } },
            ))
        }
    }
}

private fun abiICLRGCManager2_6(self: COpaquePointer?, a0: ULong, a1: ULong): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong())

open class ICLRGCManager2(ptr: COpaquePointer) : ICLRGCManager(ptr) {
    fun SetGCStartupLimitsEx(SegmentSize: ULong, MaxGen0Size: ULong): Int = checkHresult(abiICLRGCManager2_6(ptr, SegmentSize, MaxGen0Size))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x603b793u, 0xa97au, 0x4712u, 0x9cb40cd1c74c0f7cuL)
    }
}

interface ICLRGCManager2Impl : ICLRGCManagerImpl {
    fun SetGCStartupLimitsEx(SegmentSize: ULong, MaxGen0Size: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x603b793u, 0xa97au, 0x4712u, 0x9cb40cd1c74c0f7cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x603b793u, 0xa97au, 0x4712u, 0x9cb40cd1c74c0f7cuL), guidOf(0x54d9007eu, 0xa8e2u, 0x4885u, 0xb7bff998deee4f2auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ICLRGCManager2Impl).Collect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICLRGCManager2Impl).GetStats(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as ICLRGCManager2Impl).SetGCStartupLimits(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICLRGCManager2Impl).SetGCStartupLimitsEx(a0, a1) } },
            ))
        }
    }
}

private fun abiICLRHostBindingPolicyManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), a4.toInt(), address(a5), address(a6))

private fun abiICLRHostBindingPolicyManager_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4), address(a5))

open class ICLRHostBindingPolicyManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ModifyApplicationPolicy(pwzSourceAssemblyIdentity: CPointer<*>?, pwzTargetAssemblyIdentity: CPointer<*>?, pbApplicationPolicy: CPointer<*>?, cbAppPolicySize: UInt, dwPolicyModifyFlags: UInt, pbNewApplicationPolicy: CPointer<*>?, pcbNewAppPolicySize: CPointer<*>?): Int = checkHresult(abiICLRHostBindingPolicyManager_3(ptr, pwzSourceAssemblyIdentity, pwzTargetAssemblyIdentity, pbApplicationPolicy, cbAppPolicySize, dwPolicyModifyFlags, pbNewApplicationPolicy, pcbNewAppPolicySize))
    fun ModifyApplicationPolicy(pwzSourceAssemblyIdentity: CValuesRef<*>?, pwzTargetAssemblyIdentity: CValuesRef<*>?, pbApplicationPolicy: CValuesRef<*>?, cbAppPolicySize: UInt, dwPolicyModifyFlags: UInt, pbNewApplicationPolicy: CValuesRef<*>?, pcbNewAppPolicySize: CValuesRef<*>?): Int = memScoped { ModifyApplicationPolicy(pwzSourceAssemblyIdentity?.getPointer(this), pwzTargetAssemblyIdentity?.getPointer(this), pbApplicationPolicy?.getPointer(this), cbAppPolicySize, dwPolicyModifyFlags, pbNewApplicationPolicy?.getPointer(this), pcbNewAppPolicySize?.getPointer(this)) }
    fun EvaluatePolicy(pwzReferenceIdentity: CPointer<*>?, pbApplicationPolicy: CPointer<*>?, cbAppPolicySize: UInt, pwzPostPolicyReferenceIdentity: CPointer<*>?, pcchPostPolicyReferenceIdentity: CPointer<*>?, pdwPoliciesApplied: CPointer<*>?): Int = checkHresult(abiICLRHostBindingPolicyManager_4(ptr, pwzReferenceIdentity, pbApplicationPolicy, cbAppPolicySize, pwzPostPolicyReferenceIdentity, pcchPostPolicyReferenceIdentity, pdwPoliciesApplied))
    fun EvaluatePolicy(pwzReferenceIdentity: CValuesRef<*>?, pbApplicationPolicy: CValuesRef<*>?, cbAppPolicySize: UInt, pwzPostPolicyReferenceIdentity: CValuesRef<*>?, pcchPostPolicyReferenceIdentity: CValuesRef<*>?, pdwPoliciesApplied: CValuesRef<*>?): Int = memScoped { EvaluatePolicy(pwzReferenceIdentity?.getPointer(this), pbApplicationPolicy?.getPointer(this), cbAppPolicySize, pwzPostPolicyReferenceIdentity?.getPointer(this), pcchPostPolicyReferenceIdentity?.getPointer(this), pdwPoliciesApplied?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b3545e7u, 0x1856u, 0x48c9u, 0xa8ba24b21a753c09uL)
    }
}

interface ICLRHostBindingPolicyManagerImpl {
    fun ModifyApplicationPolicy(pwzSourceAssemblyIdentity: COpaquePointer?, pwzTargetAssemblyIdentity: COpaquePointer?, pbApplicationPolicy: COpaquePointer?, cbAppPolicySize: UInt, dwPolicyModifyFlags: UInt, pbNewApplicationPolicy: COpaquePointer?, pcbNewAppPolicySize: COpaquePointer?): Int
    fun EvaluatePolicy(pwzReferenceIdentity: COpaquePointer?, pbApplicationPolicy: COpaquePointer?, cbAppPolicySize: UInt, pwzPostPolicyReferenceIdentity: COpaquePointer?, pcchPostPolicyReferenceIdentity: COpaquePointer?, pdwPoliciesApplied: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b3545e7u, 0x1856u, 0x48c9u, 0xa8ba24b21a753c09uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4b3545e7u, 0x1856u, 0x48c9u, 0xa8ba24b21a753c09uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICLRHostBindingPolicyManagerImpl).ModifyApplicationPolicy(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICLRHostBindingPolicyManagerImpl).EvaluatePolicy(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiICLRHostProtectionManager_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICLRHostProtectionManager_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ICLRHostProtectionManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetProtectedCategories(categories: Int): Int = checkHresult(abiICLRHostProtectionManager_3(ptr, categories))
    fun SetEagerSerializeGrantSets(): Int = checkHresult(abiICLRHostProtectionManager_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x89f25f5cu, 0xceefu, 0x43e1u, 0x9cfaa68ce863aaacuL)
    }
}

interface ICLRHostProtectionManagerImpl {
    fun SetProtectedCategories(categories: Int): Int
    fun SetEagerSerializeGrantSets(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x89f25f5cu, 0xceefu, 0x43e1u, 0x9cfaa68ce863aaacuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x89f25f5cu, 0xceefu, 0x43e1u, 0x9cfaa68ce863aaacuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ICLRHostProtectionManagerImpl).SetProtectedCategories(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICLRHostProtectionManagerImpl).SetEagerSerializeGrantSets() } },
            ))
        }
    }
}

private fun abiICLRIoCompletionManager_3(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

open class ICLRIoCompletionManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnComplete(dwErrorCode: UInt, NumberOfBytesTransferred: UInt, pvOverlapped: CPointer<*>?): Int = checkHresult(abiICLRIoCompletionManager_3(ptr, dwErrorCode, NumberOfBytesTransferred, pvOverlapped))
    fun OnComplete(dwErrorCode: UInt, NumberOfBytesTransferred: UInt, pvOverlapped: CValuesRef<*>?): Int = memScoped { OnComplete(dwErrorCode, NumberOfBytesTransferred, pvOverlapped?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2d74ce86u, 0xb8d6u, 0x4c84u, 0xb3a79768933b3c12uL)
    }
}

interface ICLRIoCompletionManagerImpl {
    fun OnComplete(dwErrorCode: UInt, NumberOfBytesTransferred: UInt, pvOverlapped: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2d74ce86u, 0xb8d6u, 0x4c84u, 0xb3a79768933b3c12uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2d74ce86u, 0xb8d6u, 0x4c84u, 0xb3a79768933b3c12uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICLRIoCompletionManagerImpl).OnComplete(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiICLRMemoryNotificationCallback_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class ICLRMemoryNotificationCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnMemoryNotification(eMemoryAvailable: Int): Int = checkHresult(abiICLRMemoryNotificationCallback_3(ptr, eMemoryAvailable))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x47eb8e57u, 0x846u, 0x4546u, 0xaf766f42fcfc2649uL)
    }
}

interface ICLRMemoryNotificationCallbackImpl {
    fun OnMemoryNotification(eMemoryAvailable: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x47eb8e57u, 0x846u, 0x4546u, 0xaf766f42fcfc2649uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x47eb8e57u, 0x846u, 0x4546u, 0xaf766f42fcfc2649uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ICLRMemoryNotificationCallbackImpl).OnMemoryNotification(a0) } },
            ))
        }
    }
}

private fun abiICLRMetaHost_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICLRMetaHost_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICLRMetaHost_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICLRMetaHost_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICLRMetaHost_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICLRMetaHost_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICLRMetaHost_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class ICLRMetaHost(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetRuntime(pwzVersion: CPointer<*>?, riid: CPointer<*>?, ppRuntime: CPointer<*>?): Int = checkHresult(abiICLRMetaHost_3(ptr, pwzVersion, riid, ppRuntime))
    fun GetRuntime(pwzVersion: CValuesRef<*>?, riid: CValuesRef<*>?, ppRuntime: CValuesRef<*>?): Int = memScoped { GetRuntime(pwzVersion?.getPointer(this), riid?.getPointer(this), ppRuntime?.getPointer(this)) }
    fun GetVersionFromFile(pwzFilePath: CPointer<*>?, pwzBuffer: CPointer<*>?, pcchBuffer: CPointer<*>?): Int = checkHresult(abiICLRMetaHost_4(ptr, pwzFilePath, pwzBuffer, pcchBuffer))
    fun GetVersionFromFile(pwzFilePath: CValuesRef<*>?, pwzBuffer: CValuesRef<*>?, pcchBuffer: CValuesRef<*>?): Int = memScoped { GetVersionFromFile(pwzFilePath?.getPointer(this), pwzBuffer?.getPointer(this), pcchBuffer?.getPointer(this)) }
    fun EnumerateInstalledRuntimes(ppEnumerator: CPointer<*>?): Int = checkHresult(abiICLRMetaHost_5(ptr, ppEnumerator))
    fun EnumerateInstalledRuntimes(ppEnumerator: CValuesRef<*>?): Int = memScoped { EnumerateInstalledRuntimes(ppEnumerator?.getPointer(this)) }
    fun EnumerateLoadedRuntimes(hndProcess: CPointer<*>?, ppEnumerator: CPointer<*>?): Int = checkHresult(abiICLRMetaHost_6(ptr, hndProcess, ppEnumerator))
    fun EnumerateLoadedRuntimes(hndProcess: CValuesRef<*>?, ppEnumerator: CValuesRef<*>?): Int = memScoped { EnumerateLoadedRuntimes(hndProcess?.getPointer(this), ppEnumerator?.getPointer(this)) }
    fun RequestRuntimeLoadedNotification(pCallbackFunction: CPointer<*>?): Int = checkHresult(abiICLRMetaHost_7(ptr, pCallbackFunction))
    fun RequestRuntimeLoadedNotification(pCallbackFunction: CValuesRef<*>?): Int = memScoped { RequestRuntimeLoadedNotification(pCallbackFunction?.getPointer(this)) }
    fun QueryLegacyV2RuntimeBinding(riid: CPointer<*>?, ppUnk: CPointer<*>?): Int = checkHresult(abiICLRMetaHost_8(ptr, riid, ppUnk))
    fun QueryLegacyV2RuntimeBinding(riid: CValuesRef<*>?, ppUnk: CValuesRef<*>?): Int = memScoped { QueryLegacyV2RuntimeBinding(riid?.getPointer(this), ppUnk?.getPointer(this)) }
    fun ExitProcess(iExitCode: Int): Int = checkHresult(abiICLRMetaHost_9(ptr, iExitCode))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd332db9eu, 0xb9b3u, 0x4125u, 0x8207a14884f53216uL)
    }
}

interface ICLRMetaHostImpl {
    fun GetRuntime(pwzVersion: COpaquePointer?, riid: COpaquePointer?, ppRuntime: COpaquePointer?): Int
    fun GetVersionFromFile(pwzFilePath: COpaquePointer?, pwzBuffer: COpaquePointer?, pcchBuffer: COpaquePointer?): Int
    fun EnumerateInstalledRuntimes(ppEnumerator: COpaquePointer?): Int
    fun EnumerateLoadedRuntimes(hndProcess: COpaquePointer?, ppEnumerator: COpaquePointer?): Int
    fun RequestRuntimeLoadedNotification(pCallbackFunction: COpaquePointer?): Int
    fun QueryLegacyV2RuntimeBinding(riid: COpaquePointer?, ppUnk: COpaquePointer?): Int
    fun ExitProcess(iExitCode: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd332db9eu, 0xb9b3u, 0x4125u, 0x8207a14884f53216uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd332db9eu, 0xb9b3u, 0x4125u, 0x8207a14884f53216uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICLRMetaHostImpl).GetRuntime(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICLRMetaHostImpl).GetVersionFromFile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICLRMetaHostImpl).EnumerateInstalledRuntimes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICLRMetaHostImpl).EnumerateLoadedRuntimes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICLRMetaHostImpl).RequestRuntimeLoadedNotification(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICLRMetaHostImpl).QueryLegacyV2RuntimeBinding(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ICLRMetaHostImpl).ExitProcess(a0) } },
            ))
        }
    }
}

private fun abiICLRMetaHostPolicy_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4), address(a5), address(a6), address(a7), address(a8), address(a9))

open class ICLRMetaHostPolicy(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetRequestedRuntime(dwPolicyFlags: Int, pwzBinary: CPointer<*>?, pCfgStream: CPointer<*>?, pwzVersion: CPointer<*>?, pcchVersion: CPointer<*>?, pwzImageVersion: CPointer<*>?, pcchImageVersion: CPointer<*>?, pdwConfigFlags: CPointer<*>?, riid: CPointer<*>?, ppRuntime: CPointer<*>?): Int = checkHresult(abiICLRMetaHostPolicy_3(ptr, dwPolicyFlags, pwzBinary, pCfgStream, pwzVersion, pcchVersion, pwzImageVersion, pcchImageVersion, pdwConfigFlags, riid, ppRuntime))
    fun GetRequestedRuntime(dwPolicyFlags: Int, pwzBinary: CValuesRef<*>?, pCfgStream: CValuesRef<*>?, pwzVersion: CValuesRef<*>?, pcchVersion: CValuesRef<*>?, pwzImageVersion: CValuesRef<*>?, pcchImageVersion: CValuesRef<*>?, pdwConfigFlags: CValuesRef<*>?, riid: CValuesRef<*>?, ppRuntime: CValuesRef<*>?): Int = memScoped { GetRequestedRuntime(dwPolicyFlags, pwzBinary?.getPointer(this), pCfgStream?.getPointer(this), pwzVersion?.getPointer(this), pcchVersion?.getPointer(this), pwzImageVersion?.getPointer(this), pcchImageVersion?.getPointer(this), pdwConfigFlags?.getPointer(this), riid?.getPointer(this), ppRuntime?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2190695u, 0x77b2u, 0x492eu, 0x8e14c4b3a7fdd593uL)
    }
}

interface ICLRMetaHostPolicyImpl {
    fun GetRequestedRuntime(dwPolicyFlags: Int, pwzBinary: COpaquePointer?, pCfgStream: COpaquePointer?, pwzVersion: COpaquePointer?, pcchVersion: COpaquePointer?, pwzImageVersion: COpaquePointer?, pcchImageVersion: COpaquePointer?, pdwConfigFlags: COpaquePointer?, riid: COpaquePointer?, ppRuntime: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2190695u, 0x77b2u, 0x492eu, 0x8e14c4b3a7fdd593uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe2190695u, 0x77b2u, 0x492eu, 0x8e14c4b3a7fdd593uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as ICLRMetaHostPolicyImpl).GetRequestedRuntime(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
            ))
        }
    }
}

private fun abiICLROnEventManager_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICLROnEventManager_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class ICLROnEventManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RegisterActionOnEvent(event: Int, pAction: CPointer<*>?): Int = checkHresult(abiICLROnEventManager_3(ptr, event, pAction))
    fun RegisterActionOnEvent(event: Int, pAction: CValuesRef<*>?): Int = memScoped { RegisterActionOnEvent(event, pAction?.getPointer(this)) }
    fun UnregisterActionOnEvent(event: Int, pAction: CPointer<*>?): Int = checkHresult(abiICLROnEventManager_4(ptr, event, pAction))
    fun UnregisterActionOnEvent(event: Int, pAction: CValuesRef<*>?): Int = memScoped { UnregisterActionOnEvent(event, pAction?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d0e0132u, 0xe64fu, 0x493du, 0x9260025c0e32c175uL)
    }
}

interface ICLROnEventManagerImpl {
    fun RegisterActionOnEvent(event: Int, pAction: COpaquePointer?): Int
    fun UnregisterActionOnEvent(event: Int, pAction: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d0e0132u, 0xe64fu, 0x493du, 0x9260025c0e32c175uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1d0e0132u, 0xe64fu, 0x493du, 0x9260025c0e32c175uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ICLROnEventManagerImpl).RegisterActionOnEvent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ICLROnEventManagerImpl).UnregisterActionOnEvent(a0, a1) } },
            ))
        }
    }
}

private fun abiICLRPolicyManager_3(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiICLRPolicyManager_4(self: COpaquePointer?, a0: Int, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiICLRPolicyManager_5(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiICLRPolicyManager_6(self: COpaquePointer?, a0: Int, a1: UInt, a2: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt(), a2)

private fun abiICLRPolicyManager_7(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiICLRPolicyManager_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class ICLRPolicyManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetDefaultAction(operation0: Int, action: Int): Int = checkHresult(abiICLRPolicyManager_3(ptr, operation0, action))
    fun SetTimeout(operation0: Int, dwMilliseconds: UInt): Int = checkHresult(abiICLRPolicyManager_4(ptr, operation0, dwMilliseconds))
    fun SetActionOnTimeout(operation0: Int, action: Int): Int = checkHresult(abiICLRPolicyManager_5(ptr, operation0, action))
    fun SetTimeoutAndAction(operation0: Int, dwMilliseconds: UInt, action: Int): Int = checkHresult(abiICLRPolicyManager_6(ptr, operation0, dwMilliseconds, action))
    fun SetActionOnFailure(failure: Int, action: Int): Int = checkHresult(abiICLRPolicyManager_7(ptr, failure, action))
    fun SetUnhandledExceptionPolicy(policy: Int): Int = checkHresult(abiICLRPolicyManager_8(ptr, policy))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d290010u, 0xd781u, 0x45dau, 0xa6f8aa5d711a730euL)
    }
}

interface ICLRPolicyManagerImpl {
    fun SetDefaultAction(operation0: Int, action: Int): Int
    fun SetTimeout(operation0: Int, dwMilliseconds: UInt): Int
    fun SetActionOnTimeout(operation0: Int, action: Int): Int
    fun SetTimeoutAndAction(operation0: Int, dwMilliseconds: UInt, action: Int): Int
    fun SetActionOnFailure(failure: Int, action: Int): Int
    fun SetUnhandledExceptionPolicy(policy: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d290010u, 0xd781u, 0x45dau, 0xa6f8aa5d711a730euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7d290010u, 0xd781u, 0x45dau, 0xa6f8aa5d711a730euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ICLRPolicyManagerImpl).SetDefaultAction(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as ICLRPolicyManagerImpl).SetTimeout(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ICLRPolicyManagerImpl).SetActionOnTimeout(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: Int -> implemented(self) { (it as ICLRPolicyManagerImpl).SetTimeoutAndAction(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ICLRPolicyManagerImpl).SetActionOnFailure(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ICLRPolicyManagerImpl).SetUnhandledExceptionPolicy(a0) } },
            ))
        }
    }
}

private fun abiICLRProbingAssemblyEnum_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class ICLRProbingAssemblyEnum(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Get(dwIndex: UInt, pwzBuffer: CPointer<*>?, pcchBufferSize: CPointer<*>?): Int = checkHresult(abiICLRProbingAssemblyEnum_3(ptr, dwIndex, pwzBuffer, pcchBufferSize))
    fun Get(dwIndex: UInt, pwzBuffer: CValuesRef<*>?, pcchBufferSize: CValuesRef<*>?): Int = memScoped { Get(dwIndex, pwzBuffer?.getPointer(this), pcchBufferSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd0c5fb1fu, 0x416bu, 0x4f97u, 0x81f47ac7dc24dd5duL)
    }
}

interface ICLRProbingAssemblyEnumImpl {
    fun Get(dwIndex: UInt, pwzBuffer: COpaquePointer?, pcchBufferSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd0c5fb1fu, 0x416bu, 0x4f97u, 0x81f47ac7dc24dd5duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd0c5fb1fu, 0x416bu, 0x4f97u, 0x81f47ac7dc24dd5duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICLRProbingAssemblyEnumImpl).Get(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiICLRProfiling_3(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3), address(a4), a5.toInt())

open class ICLRProfiling(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AttachProfiler(dwProfileeProcessID: UInt, dwMillisecondsMax: UInt, pClsidProfiler: CPointer<*>?, wszProfilerPath: CPointer<*>?, pvClientData: CPointer<*>?, cbClientData: UInt): Int = checkHresult(abiICLRProfiling_3(ptr, dwProfileeProcessID, dwMillisecondsMax, pClsidProfiler, wszProfilerPath, pvClientData, cbClientData))
    fun AttachProfiler(dwProfileeProcessID: UInt, dwMillisecondsMax: UInt, pClsidProfiler: CValuesRef<*>?, wszProfilerPath: CValuesRef<*>?, pvClientData: CValuesRef<*>?, cbClientData: UInt): Int = memScoped { AttachProfiler(dwProfileeProcessID, dwMillisecondsMax, pClsidProfiler?.getPointer(this), wszProfilerPath?.getPointer(this), pvClientData?.getPointer(this), cbClientData) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb349abe3u, 0xb56fu, 0x4689u, 0xbfcd76bf39d888eauL)
    }
}

interface ICLRProfilingImpl {
    fun AttachProfiler(dwProfileeProcessID: UInt, dwMillisecondsMax: UInt, pClsidProfiler: COpaquePointer?, wszProfilerPath: COpaquePointer?, pvClientData: COpaquePointer?, cbClientData: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb349abe3u, 0xb56fu, 0x4689u, 0xbfcd76bf39d888eauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb349abe3u, 0xb56fu, 0x4689u, 0xbfcd76bf39d888eauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as ICLRProfilingImpl).AttachProfiler(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiICLRReferenceAssemblyEnum_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class ICLRReferenceAssemblyEnum(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Get(dwIndex: UInt, pwzBuffer: CPointer<*>?, pcchBufferSize: CPointer<*>?): Int = checkHresult(abiICLRReferenceAssemblyEnum_3(ptr, dwIndex, pwzBuffer, pcchBufferSize))
    fun Get(dwIndex: UInt, pwzBuffer: CValuesRef<*>?, pcchBufferSize: CValuesRef<*>?): Int = memScoped { Get(dwIndex, pwzBuffer?.getPointer(this), pcchBufferSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd509cb5du, 0xcf32u, 0x4876u, 0xae6167770cf91973uL)
    }
}

interface ICLRReferenceAssemblyEnumImpl {
    fun Get(dwIndex: UInt, pwzBuffer: COpaquePointer?, pcchBufferSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd509cb5du, 0xcf32u, 0x4876u, 0xae6167770cf91973uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd509cb5du, 0xcf32u, 0x4876u, 0xae6167770cf91973uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICLRReferenceAssemblyEnumImpl).Get(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiICLRRuntimeHost_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICLRRuntimeHost_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICLRRuntimeHost_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICLRRuntimeHost_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICLRRuntimeHost_7(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiICLRRuntimeHost_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiICLRRuntimeHost_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICLRRuntimeHost_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4), address(a5))

private fun abiICLRRuntimeHost_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

open class ICLRRuntimeHost(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Start(): Int = checkHresult(abiICLRRuntimeHost_3(ptr))
    fun Stop(): Int = checkHresult(abiICLRRuntimeHost_4(ptr))
    fun SetHostControl(pHostControl: CPointer<*>?): Int = checkHresult(abiICLRRuntimeHost_5(ptr, pHostControl))
    fun SetHostControl(pHostControl: CValuesRef<*>?): Int = memScoped { SetHostControl(pHostControl?.getPointer(this)) }
    fun GetCLRControl(pCLRControl: CPointer<*>?): Int = checkHresult(abiICLRRuntimeHost_6(ptr, pCLRControl))
    fun GetCLRControl(pCLRControl: CValuesRef<*>?): Int = memScoped { GetCLRControl(pCLRControl?.getPointer(this)) }
    fun UnloadAppDomain(dwAppDomainId: UInt, fWaitUntilDone: Int): Int = checkHresult(abiICLRRuntimeHost_7(ptr, dwAppDomainId, fWaitUntilDone))
    fun ExecuteInAppDomain(dwAppDomainId: UInt, pCallback: CPointer<*>?, cookie: CPointer<*>?): Int = checkHresult(abiICLRRuntimeHost_8(ptr, dwAppDomainId, pCallback, cookie))
    fun ExecuteInAppDomain(dwAppDomainId: UInt, pCallback: CValuesRef<*>?, cookie: CValuesRef<*>?): Int = memScoped { ExecuteInAppDomain(dwAppDomainId, pCallback?.getPointer(this), cookie?.getPointer(this)) }
    fun GetCurrentAppDomainId(pdwAppDomainId: CPointer<*>?): Int = checkHresult(abiICLRRuntimeHost_9(ptr, pdwAppDomainId))
    fun GetCurrentAppDomainId(pdwAppDomainId: CValuesRef<*>?): Int = memScoped { GetCurrentAppDomainId(pdwAppDomainId?.getPointer(this)) }
    fun ExecuteApplication(pwzAppFullName: CPointer<*>?, dwManifestPaths: UInt, ppwzManifestPaths: CPointer<*>?, dwActivationData: UInt, ppwzActivationData: CPointer<*>?, pReturnValue: CPointer<*>?): Int = checkHresult(abiICLRRuntimeHost_10(ptr, pwzAppFullName, dwManifestPaths, ppwzManifestPaths, dwActivationData, ppwzActivationData, pReturnValue))
    fun ExecuteApplication(pwzAppFullName: CValuesRef<*>?, dwManifestPaths: UInt, ppwzManifestPaths: CValuesRef<*>?, dwActivationData: UInt, ppwzActivationData: CValuesRef<*>?, pReturnValue: CValuesRef<*>?): Int = memScoped { ExecuteApplication(pwzAppFullName?.getPointer(this), dwManifestPaths, ppwzManifestPaths?.getPointer(this), dwActivationData, ppwzActivationData?.getPointer(this), pReturnValue?.getPointer(this)) }
    fun ExecuteInDefaultAppDomain(pwzAssemblyPath: CPointer<*>?, pwzTypeName: CPointer<*>?, pwzMethodName: CPointer<*>?, pwzArgument: CPointer<*>?, pReturnValue: CPointer<*>?): Int = checkHresult(abiICLRRuntimeHost_11(ptr, pwzAssemblyPath, pwzTypeName, pwzMethodName, pwzArgument, pReturnValue))
    fun ExecuteInDefaultAppDomain(pwzAssemblyPath: CValuesRef<*>?, pwzTypeName: CValuesRef<*>?, pwzMethodName: CValuesRef<*>?, pwzArgument: CValuesRef<*>?, pReturnValue: CValuesRef<*>?): Int = memScoped { ExecuteInDefaultAppDomain(pwzAssemblyPath?.getPointer(this), pwzTypeName?.getPointer(this), pwzMethodName?.getPointer(this), pwzArgument?.getPointer(this), pReturnValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x90f1a06cu, 0x7712u, 0x4762u, 0x86b57a5eba6bdb02uL)
    }
}

interface ICLRRuntimeHostImpl {
    fun Start(): Int
    fun Stop(): Int
    fun SetHostControl(pHostControl: COpaquePointer?): Int
    fun GetCLRControl(pCLRControl: COpaquePointer?): Int
    fun UnloadAppDomain(dwAppDomainId: UInt, fWaitUntilDone: Int): Int
    fun ExecuteInAppDomain(dwAppDomainId: UInt, pCallback: COpaquePointer?, cookie: COpaquePointer?): Int
    fun GetCurrentAppDomainId(pdwAppDomainId: COpaquePointer?): Int
    fun ExecuteApplication(pwzAppFullName: COpaquePointer?, dwManifestPaths: UInt, ppwzManifestPaths: COpaquePointer?, dwActivationData: UInt, ppwzActivationData: COpaquePointer?, pReturnValue: COpaquePointer?): Int
    fun ExecuteInDefaultAppDomain(pwzAssemblyPath: COpaquePointer?, pwzTypeName: COpaquePointer?, pwzMethodName: COpaquePointer?, pwzArgument: COpaquePointer?, pReturnValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x90f1a06cu, 0x7712u, 0x4762u, 0x86b57a5eba6bdb02uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x90f1a06cu, 0x7712u, 0x4762u, 0x86b57a5eba6bdb02uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICLRRuntimeHostImpl).Start() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICLRRuntimeHostImpl).Stop() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICLRRuntimeHostImpl).SetHostControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICLRRuntimeHostImpl).GetCLRControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int -> implemented(self) { (it as ICLRRuntimeHostImpl).UnloadAppDomain(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICLRRuntimeHostImpl).ExecuteInAppDomain(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICLRRuntimeHostImpl).GetCurrentAppDomainId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICLRRuntimeHostImpl).ExecuteApplication(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICLRRuntimeHostImpl).ExecuteInDefaultAppDomain(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiICLRRuntimeInfo_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICLRRuntimeInfo_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICLRRuntimeInfo_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICLRRuntimeInfo_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3)

private fun abiICLRRuntimeInfo_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICLRRuntimeInfo_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICLRRuntimeInfo_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICLRRuntimeInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICLRRuntimeInfo_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiICLRRuntimeInfo_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICLRRuntimeInfo_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICLRRuntimeInfo_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ICLRRuntimeInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetVersionString(pwzBuffer: CPointer<*>?, pcchBuffer: CPointer<*>?): Int = checkHresult(abiICLRRuntimeInfo_3(ptr, pwzBuffer, pcchBuffer))
    fun GetVersionString(pwzBuffer: CValuesRef<*>?, pcchBuffer: CValuesRef<*>?): Int = memScoped { GetVersionString(pwzBuffer?.getPointer(this), pcchBuffer?.getPointer(this)) }
    fun GetRuntimeDirectory(pwzBuffer: CPointer<*>?, pcchBuffer: CPointer<*>?): Int = checkHresult(abiICLRRuntimeInfo_4(ptr, pwzBuffer, pcchBuffer))
    fun GetRuntimeDirectory(pwzBuffer: CValuesRef<*>?, pcchBuffer: CValuesRef<*>?): Int = memScoped { GetRuntimeDirectory(pwzBuffer?.getPointer(this), pcchBuffer?.getPointer(this)) }
    fun IsLoaded(hndProcess: CPointer<*>?, pbLoaded: CPointer<*>?): Int = checkHresult(abiICLRRuntimeInfo_5(ptr, hndProcess, pbLoaded))
    fun IsLoaded(hndProcess: CValuesRef<*>?, pbLoaded: CValuesRef<*>?): Int = memScoped { IsLoaded(hndProcess?.getPointer(this), pbLoaded?.getPointer(this)) }
    fun LoadErrorString(iResourceID: UInt, pwzBuffer: CPointer<*>?, pcchBuffer: CPointer<*>?, iLocaleID: Int): Int = checkHresult(abiICLRRuntimeInfo_6(ptr, iResourceID, pwzBuffer, pcchBuffer, iLocaleID))
    fun LoadErrorString(iResourceID: UInt, pwzBuffer: CValuesRef<*>?, pcchBuffer: CValuesRef<*>?, iLocaleID: Int): Int = memScoped { LoadErrorString(iResourceID, pwzBuffer?.getPointer(this), pcchBuffer?.getPointer(this), iLocaleID) }
    fun LoadLibraryA(pwzDllName: CPointer<*>?, phndModule: CPointer<*>?): Int = checkHresult(abiICLRRuntimeInfo_7(ptr, pwzDllName, phndModule))
    fun LoadLibraryA(pwzDllName: CValuesRef<*>?, phndModule: CValuesRef<*>?): Int = memScoped { LoadLibraryA(pwzDllName?.getPointer(this), phndModule?.getPointer(this)) }
    fun GetProcAddress(pszProcName: CPointer<*>?, ppProc: CPointer<*>?): Int = checkHresult(abiICLRRuntimeInfo_8(ptr, pszProcName, ppProc))
    fun GetProcAddress(pszProcName: CValuesRef<*>?, ppProc: CValuesRef<*>?): Int = memScoped { GetProcAddress(pszProcName?.getPointer(this), ppProc?.getPointer(this)) }
    fun GetInterface(rclsid: CPointer<*>?, riid: CPointer<*>?, ppUnk: CPointer<*>?): Int = checkHresult(abiICLRRuntimeInfo_9(ptr, rclsid, riid, ppUnk))
    fun GetInterface(rclsid: CValuesRef<*>?, riid: CValuesRef<*>?, ppUnk: CValuesRef<*>?): Int = memScoped { GetInterface(rclsid?.getPointer(this), riid?.getPointer(this), ppUnk?.getPointer(this)) }
    fun IsLoadable(pbLoadable: CPointer<*>?): Int = checkHresult(abiICLRRuntimeInfo_10(ptr, pbLoadable))
    fun IsLoadable(pbLoadable: CValuesRef<*>?): Int = memScoped { IsLoadable(pbLoadable?.getPointer(this)) }
    fun SetDefaultStartupFlags(dwStartupFlags: UInt, pwzHostConfigFile: CPointer<*>?): Int = checkHresult(abiICLRRuntimeInfo_11(ptr, dwStartupFlags, pwzHostConfigFile))
    fun SetDefaultStartupFlags(dwStartupFlags: UInt, pwzHostConfigFile: CValuesRef<*>?): Int = memScoped { SetDefaultStartupFlags(dwStartupFlags, pwzHostConfigFile?.getPointer(this)) }
    fun GetDefaultStartupFlags(pdwStartupFlags: CPointer<*>?, pwzHostConfigFile: CPointer<*>?, pcchHostConfigFile: CPointer<*>?): Int = checkHresult(abiICLRRuntimeInfo_12(ptr, pdwStartupFlags, pwzHostConfigFile, pcchHostConfigFile))
    fun GetDefaultStartupFlags(pdwStartupFlags: CValuesRef<*>?, pwzHostConfigFile: CValuesRef<*>?, pcchHostConfigFile: CValuesRef<*>?): Int = memScoped { GetDefaultStartupFlags(pdwStartupFlags?.getPointer(this), pwzHostConfigFile?.getPointer(this), pcchHostConfigFile?.getPointer(this)) }
    fun BindAsLegacyV2Runtime(): Int = checkHresult(abiICLRRuntimeInfo_13(ptr))
    fun IsStarted(pbStarted: CPointer<*>?, pdwStartupFlags: CPointer<*>?): Int = checkHresult(abiICLRRuntimeInfo_14(ptr, pbStarted, pdwStartupFlags))
    fun IsStarted(pbStarted: CValuesRef<*>?, pdwStartupFlags: CValuesRef<*>?): Int = memScoped { IsStarted(pbStarted?.getPointer(this), pdwStartupFlags?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbd39d1d2u, 0xba2fu, 0x486au, 0x89b0b4b0cb466891uL)
    }
}

interface ICLRRuntimeInfoImpl {
    fun GetVersionString(pwzBuffer: COpaquePointer?, pcchBuffer: COpaquePointer?): Int
    fun GetRuntimeDirectory(pwzBuffer: COpaquePointer?, pcchBuffer: COpaquePointer?): Int
    fun IsLoaded(hndProcess: COpaquePointer?, pbLoaded: COpaquePointer?): Int
    fun LoadErrorString(iResourceID: UInt, pwzBuffer: COpaquePointer?, pcchBuffer: COpaquePointer?, iLocaleID: Int): Int
    fun LoadLibraryA(pwzDllName: COpaquePointer?, phndModule: COpaquePointer?): Int
    fun GetProcAddress(pszProcName: COpaquePointer?, ppProc: COpaquePointer?): Int
    fun GetInterface(rclsid: COpaquePointer?, riid: COpaquePointer?, ppUnk: COpaquePointer?): Int
    fun IsLoadable(pbLoadable: COpaquePointer?): Int
    fun SetDefaultStartupFlags(dwStartupFlags: UInt, pwzHostConfigFile: COpaquePointer?): Int
    fun GetDefaultStartupFlags(pdwStartupFlags: COpaquePointer?, pwzHostConfigFile: COpaquePointer?, pcchHostConfigFile: COpaquePointer?): Int
    fun BindAsLegacyV2Runtime(): Int
    fun IsStarted(pbStarted: COpaquePointer?, pdwStartupFlags: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbd39d1d2u, 0xba2fu, 0x486au, 0x89b0b4b0cb466891uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbd39d1d2u, 0xba2fu, 0x486au, 0x89b0b4b0cb466891uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICLRRuntimeInfoImpl).GetVersionString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICLRRuntimeInfoImpl).GetRuntimeDirectory(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICLRRuntimeInfoImpl).IsLoaded(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as ICLRRuntimeInfoImpl).LoadErrorString(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICLRRuntimeInfoImpl).LoadLibraryA(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICLRRuntimeInfoImpl).GetProcAddress(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICLRRuntimeInfoImpl).GetInterface(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICLRRuntimeInfoImpl).IsLoadable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICLRRuntimeInfoImpl).SetDefaultStartupFlags(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICLRRuntimeInfoImpl).GetDefaultStartupFlags(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICLRRuntimeInfoImpl).BindAsLegacyV2Runtime() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICLRRuntimeInfoImpl).IsStarted(a0, a1) } },
            ))
        }
    }
}

private fun abiICLRStrongName_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4))

private fun abiICLRStrongName_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4))

private fun abiICLRStrongName_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), a4.toInt(), address(a5))

private fun abiICLRStrongName_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4))

private fun abiICLRStrongName_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4))

private fun abiICLRStrongName_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4))

private fun abiICLRStrongName_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICLRStrongName_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICLRStrongName_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICLRStrongName_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiICLRStrongName_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiICLRStrongName_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiICLRStrongName_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICLRStrongName_16(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiICLRStrongName_17(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4))

private fun abiICLRStrongName_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiICLRStrongName_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4), address(a5))

private fun abiICLRStrongName_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?, a6: UInt): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4), address(a5), a6.toInt())

private fun abiICLRStrongName_21(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiICLRStrongName_22(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiICLRStrongName_23(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiICLRStrongName_24(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiICLRStrongName_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICLRStrongName_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiICLRStrongName_27(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

open class ICLRStrongName(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetHashFromAssemblyFile(pszFilePath: CPointer<*>?, piHashAlg: CPointer<*>?, pbHash: CPointer<*>?, cchHash: UInt, pchHash: CPointer<*>?): Int = checkHresult(abiICLRStrongName_3(ptr, pszFilePath, piHashAlg, pbHash, cchHash, pchHash))
    fun GetHashFromAssemblyFile(pszFilePath: CValuesRef<*>?, piHashAlg: CValuesRef<*>?, pbHash: CValuesRef<*>?, cchHash: UInt, pchHash: CValuesRef<*>?): Int = memScoped { GetHashFromAssemblyFile(pszFilePath?.getPointer(this), piHashAlg?.getPointer(this), pbHash?.getPointer(this), cchHash, pchHash?.getPointer(this)) }
    fun GetHashFromAssemblyFileW(pwzFilePath: CPointer<*>?, piHashAlg: CPointer<*>?, pbHash: CPointer<*>?, cchHash: UInt, pchHash: CPointer<*>?): Int = checkHresult(abiICLRStrongName_4(ptr, pwzFilePath, piHashAlg, pbHash, cchHash, pchHash))
    fun GetHashFromAssemblyFileW(pwzFilePath: CValuesRef<*>?, piHashAlg: CValuesRef<*>?, pbHash: CValuesRef<*>?, cchHash: UInt, pchHash: CValuesRef<*>?): Int = memScoped { GetHashFromAssemblyFileW(pwzFilePath?.getPointer(this), piHashAlg?.getPointer(this), pbHash?.getPointer(this), cchHash, pchHash?.getPointer(this)) }
    fun GetHashFromBlob(pbBlob: CPointer<*>?, cchBlob: UInt, piHashAlg: CPointer<*>?, pbHash: CPointer<*>?, cchHash: UInt, pchHash: CPointer<*>?): Int = checkHresult(abiICLRStrongName_5(ptr, pbBlob, cchBlob, piHashAlg, pbHash, cchHash, pchHash))
    fun GetHashFromBlob(pbBlob: CValuesRef<*>?, cchBlob: UInt, piHashAlg: CValuesRef<*>?, pbHash: CValuesRef<*>?, cchHash: UInt, pchHash: CValuesRef<*>?): Int = memScoped { GetHashFromBlob(pbBlob?.getPointer(this), cchBlob, piHashAlg?.getPointer(this), pbHash?.getPointer(this), cchHash, pchHash?.getPointer(this)) }
    fun GetHashFromFile(pszFilePath: CPointer<*>?, piHashAlg: CPointer<*>?, pbHash: CPointer<*>?, cchHash: UInt, pchHash: CPointer<*>?): Int = checkHresult(abiICLRStrongName_6(ptr, pszFilePath, piHashAlg, pbHash, cchHash, pchHash))
    fun GetHashFromFile(pszFilePath: CValuesRef<*>?, piHashAlg: CValuesRef<*>?, pbHash: CValuesRef<*>?, cchHash: UInt, pchHash: CValuesRef<*>?): Int = memScoped { GetHashFromFile(pszFilePath?.getPointer(this), piHashAlg?.getPointer(this), pbHash?.getPointer(this), cchHash, pchHash?.getPointer(this)) }
    fun GetHashFromFileW(pwzFilePath: CPointer<*>?, piHashAlg: CPointer<*>?, pbHash: CPointer<*>?, cchHash: UInt, pchHash: CPointer<*>?): Int = checkHresult(abiICLRStrongName_7(ptr, pwzFilePath, piHashAlg, pbHash, cchHash, pchHash))
    fun GetHashFromFileW(pwzFilePath: CValuesRef<*>?, piHashAlg: CValuesRef<*>?, pbHash: CValuesRef<*>?, cchHash: UInt, pchHash: CValuesRef<*>?): Int = memScoped { GetHashFromFileW(pwzFilePath?.getPointer(this), piHashAlg?.getPointer(this), pbHash?.getPointer(this), cchHash, pchHash?.getPointer(this)) }
    fun GetHashFromHandle(hFile: CPointer<*>?, piHashAlg: CPointer<*>?, pbHash: CPointer<*>?, cchHash: UInt, pchHash: CPointer<*>?): Int = checkHresult(abiICLRStrongName_8(ptr, hFile, piHashAlg, pbHash, cchHash, pchHash))
    fun GetHashFromHandle(hFile: CValuesRef<*>?, piHashAlg: CValuesRef<*>?, pbHash: CValuesRef<*>?, cchHash: UInt, pchHash: CValuesRef<*>?): Int = memScoped { GetHashFromHandle(hFile?.getPointer(this), piHashAlg?.getPointer(this), pbHash?.getPointer(this), cchHash, pchHash?.getPointer(this)) }
    fun StrongNameCompareAssemblies(pwzAssembly1: CPointer<*>?, pwzAssembly2: CPointer<*>?, pdwResult: CPointer<*>?): Int = checkHresult(abiICLRStrongName_9(ptr, pwzAssembly1, pwzAssembly2, pdwResult))
    fun StrongNameCompareAssemblies(pwzAssembly1: CValuesRef<*>?, pwzAssembly2: CValuesRef<*>?, pdwResult: CValuesRef<*>?): Int = memScoped { StrongNameCompareAssemblies(pwzAssembly1?.getPointer(this), pwzAssembly2?.getPointer(this), pdwResult?.getPointer(this)) }
    fun StrongNameFreeBuffer(pbMemory: CPointer<*>?): Int = checkHresult(abiICLRStrongName_10(ptr, pbMemory))
    fun StrongNameFreeBuffer(pbMemory: CValuesRef<*>?): Int = memScoped { StrongNameFreeBuffer(pbMemory?.getPointer(this)) }
    fun StrongNameGetBlob(pwzFilePath: CPointer<*>?, pbBlob: CPointer<*>?, pcbBlob: CPointer<*>?): Int = checkHresult(abiICLRStrongName_11(ptr, pwzFilePath, pbBlob, pcbBlob))
    fun StrongNameGetBlob(pwzFilePath: CValuesRef<*>?, pbBlob: CValuesRef<*>?, pcbBlob: CValuesRef<*>?): Int = memScoped { StrongNameGetBlob(pwzFilePath?.getPointer(this), pbBlob?.getPointer(this), pcbBlob?.getPointer(this)) }
    fun StrongNameGetBlobFromImage(pbBase: CPointer<*>?, dwLength: UInt, pbBlob: CPointer<*>?, pcbBlob: CPointer<*>?): Int = checkHresult(abiICLRStrongName_12(ptr, pbBase, dwLength, pbBlob, pcbBlob))
    fun StrongNameGetBlobFromImage(pbBase: CValuesRef<*>?, dwLength: UInt, pbBlob: CValuesRef<*>?, pcbBlob: CValuesRef<*>?): Int = memScoped { StrongNameGetBlobFromImage(pbBase?.getPointer(this), dwLength, pbBlob?.getPointer(this), pcbBlob?.getPointer(this)) }
    fun StrongNameGetPublicKey(pwzKeyContainer: CPointer<*>?, pbKeyBlob: CPointer<*>?, cbKeyBlob: UInt, ppbPublicKeyBlob: CPointer<*>?, pcbPublicKeyBlob: CPointer<*>?): Int = checkHresult(abiICLRStrongName_13(ptr, pwzKeyContainer, pbKeyBlob, cbKeyBlob, ppbPublicKeyBlob, pcbPublicKeyBlob))
    fun StrongNameGetPublicKey(pwzKeyContainer: CValuesRef<*>?, pbKeyBlob: CValuesRef<*>?, cbKeyBlob: UInt, ppbPublicKeyBlob: CValuesRef<*>?, pcbPublicKeyBlob: CValuesRef<*>?): Int = memScoped { StrongNameGetPublicKey(pwzKeyContainer?.getPointer(this), pbKeyBlob?.getPointer(this), cbKeyBlob, ppbPublicKeyBlob?.getPointer(this), pcbPublicKeyBlob?.getPointer(this)) }
    fun StrongNameHashSize(ulHashAlg: UInt, pcbSize: CPointer<*>?): Int = checkHresult(abiICLRStrongName_14(ptr, ulHashAlg, pcbSize))
    fun StrongNameHashSize(ulHashAlg: UInt, pcbSize: CValuesRef<*>?): Int = memScoped { StrongNameHashSize(ulHashAlg, pcbSize?.getPointer(this)) }
    fun StrongNameKeyDelete(pwzKeyContainer: CPointer<*>?): Int = checkHresult(abiICLRStrongName_15(ptr, pwzKeyContainer))
    fun StrongNameKeyDelete(pwzKeyContainer: CValuesRef<*>?): Int = memScoped { StrongNameKeyDelete(pwzKeyContainer?.getPointer(this)) }
    fun StrongNameKeyGen(pwzKeyContainer: CPointer<*>?, dwFlags: UInt, ppbKeyBlob: CPointer<*>?, pcbKeyBlob: CPointer<*>?): Int = checkHresult(abiICLRStrongName_16(ptr, pwzKeyContainer, dwFlags, ppbKeyBlob, pcbKeyBlob))
    fun StrongNameKeyGen(pwzKeyContainer: CValuesRef<*>?, dwFlags: UInt, ppbKeyBlob: CValuesRef<*>?, pcbKeyBlob: CValuesRef<*>?): Int = memScoped { StrongNameKeyGen(pwzKeyContainer?.getPointer(this), dwFlags, ppbKeyBlob?.getPointer(this), pcbKeyBlob?.getPointer(this)) }
    fun StrongNameKeyGenEx(pwzKeyContainer: CPointer<*>?, dwFlags: UInt, dwKeySize: UInt, ppbKeyBlob: CPointer<*>?, pcbKeyBlob: CPointer<*>?): Int = checkHresult(abiICLRStrongName_17(ptr, pwzKeyContainer, dwFlags, dwKeySize, ppbKeyBlob, pcbKeyBlob))
    fun StrongNameKeyGenEx(pwzKeyContainer: CValuesRef<*>?, dwFlags: UInt, dwKeySize: UInt, ppbKeyBlob: CValuesRef<*>?, pcbKeyBlob: CValuesRef<*>?): Int = memScoped { StrongNameKeyGenEx(pwzKeyContainer?.getPointer(this), dwFlags, dwKeySize, ppbKeyBlob?.getPointer(this), pcbKeyBlob?.getPointer(this)) }
    fun StrongNameKeyInstall(pwzKeyContainer: CPointer<*>?, pbKeyBlob: CPointer<*>?, cbKeyBlob: UInt): Int = checkHresult(abiICLRStrongName_18(ptr, pwzKeyContainer, pbKeyBlob, cbKeyBlob))
    fun StrongNameKeyInstall(pwzKeyContainer: CValuesRef<*>?, pbKeyBlob: CValuesRef<*>?, cbKeyBlob: UInt): Int = memScoped { StrongNameKeyInstall(pwzKeyContainer?.getPointer(this), pbKeyBlob?.getPointer(this), cbKeyBlob) }
    fun StrongNameSignatureGeneration(pwzFilePath: CPointer<*>?, pwzKeyContainer: CPointer<*>?, pbKeyBlob: CPointer<*>?, cbKeyBlob: UInt, ppbSignatureBlob: CPointer<*>?, pcbSignatureBlob: CPointer<*>?): Int = checkHresult(abiICLRStrongName_19(ptr, pwzFilePath, pwzKeyContainer, pbKeyBlob, cbKeyBlob, ppbSignatureBlob, pcbSignatureBlob))
    fun StrongNameSignatureGeneration(pwzFilePath: CValuesRef<*>?, pwzKeyContainer: CValuesRef<*>?, pbKeyBlob: CValuesRef<*>?, cbKeyBlob: UInt, ppbSignatureBlob: CValuesRef<*>?, pcbSignatureBlob: CValuesRef<*>?): Int = memScoped { StrongNameSignatureGeneration(pwzFilePath?.getPointer(this), pwzKeyContainer?.getPointer(this), pbKeyBlob?.getPointer(this), cbKeyBlob, ppbSignatureBlob?.getPointer(this), pcbSignatureBlob?.getPointer(this)) }
    fun StrongNameSignatureGenerationEx(wszFilePath: CPointer<*>?, wszKeyContainer: CPointer<*>?, pbKeyBlob: CPointer<*>?, cbKeyBlob: UInt, ppbSignatureBlob: CPointer<*>?, pcbSignatureBlob: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiICLRStrongName_20(ptr, wszFilePath, wszKeyContainer, pbKeyBlob, cbKeyBlob, ppbSignatureBlob, pcbSignatureBlob, dwFlags))
    fun StrongNameSignatureGenerationEx(wszFilePath: CValuesRef<*>?, wszKeyContainer: CValuesRef<*>?, pbKeyBlob: CValuesRef<*>?, cbKeyBlob: UInt, ppbSignatureBlob: CValuesRef<*>?, pcbSignatureBlob: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { StrongNameSignatureGenerationEx(wszFilePath?.getPointer(this), wszKeyContainer?.getPointer(this), pbKeyBlob?.getPointer(this), cbKeyBlob, ppbSignatureBlob?.getPointer(this), pcbSignatureBlob?.getPointer(this), dwFlags) }
    fun StrongNameSignatureSize(pbPublicKeyBlob: CPointer<*>?, cbPublicKeyBlob: UInt, pcbSize: CPointer<*>?): Int = checkHresult(abiICLRStrongName_21(ptr, pbPublicKeyBlob, cbPublicKeyBlob, pcbSize))
    fun StrongNameSignatureSize(pbPublicKeyBlob: CValuesRef<*>?, cbPublicKeyBlob: UInt, pcbSize: CValuesRef<*>?): Int = memScoped { StrongNameSignatureSize(pbPublicKeyBlob?.getPointer(this), cbPublicKeyBlob, pcbSize?.getPointer(this)) }
    fun StrongNameSignatureVerification(pwzFilePath: CPointer<*>?, dwInFlags: UInt, pdwOutFlags: CPointer<*>?): Int = checkHresult(abiICLRStrongName_22(ptr, pwzFilePath, dwInFlags, pdwOutFlags))
    fun StrongNameSignatureVerification(pwzFilePath: CValuesRef<*>?, dwInFlags: UInt, pdwOutFlags: CValuesRef<*>?): Int = memScoped { StrongNameSignatureVerification(pwzFilePath?.getPointer(this), dwInFlags, pdwOutFlags?.getPointer(this)) }
    fun StrongNameSignatureVerificationEx(pwzFilePath: CPointer<*>?, fForceVerification: UByte, pfWasVerified: CPointer<*>?): Int = checkHresult(abiICLRStrongName_23(ptr, pwzFilePath, fForceVerification, pfWasVerified))
    fun StrongNameSignatureVerificationEx(pwzFilePath: CValuesRef<*>?, fForceVerification: UByte, pfWasVerified: CValuesRef<*>?): Int = memScoped { StrongNameSignatureVerificationEx(pwzFilePath?.getPointer(this), fForceVerification, pfWasVerified?.getPointer(this)) }
    fun StrongNameSignatureVerificationFromImage(pbBase: CPointer<*>?, dwLength: UInt, dwInFlags: UInt, pdwOutFlags: CPointer<*>?): Int = checkHresult(abiICLRStrongName_24(ptr, pbBase, dwLength, dwInFlags, pdwOutFlags))
    fun StrongNameSignatureVerificationFromImage(pbBase: CValuesRef<*>?, dwLength: UInt, dwInFlags: UInt, pdwOutFlags: CValuesRef<*>?): Int = memScoped { StrongNameSignatureVerificationFromImage(pbBase?.getPointer(this), dwLength, dwInFlags, pdwOutFlags?.getPointer(this)) }
    fun StrongNameTokenFromAssembly(pwzFilePath: CPointer<*>?, ppbStrongNameToken: CPointer<*>?, pcbStrongNameToken: CPointer<*>?): Int = checkHresult(abiICLRStrongName_25(ptr, pwzFilePath, ppbStrongNameToken, pcbStrongNameToken))
    fun StrongNameTokenFromAssembly(pwzFilePath: CValuesRef<*>?, ppbStrongNameToken: CValuesRef<*>?, pcbStrongNameToken: CValuesRef<*>?): Int = memScoped { StrongNameTokenFromAssembly(pwzFilePath?.getPointer(this), ppbStrongNameToken?.getPointer(this), pcbStrongNameToken?.getPointer(this)) }
    fun StrongNameTokenFromAssemblyEx(pwzFilePath: CPointer<*>?, ppbStrongNameToken: CPointer<*>?, pcbStrongNameToken: CPointer<*>?, ppbPublicKeyBlob: CPointer<*>?, pcbPublicKeyBlob: CPointer<*>?): Int = checkHresult(abiICLRStrongName_26(ptr, pwzFilePath, ppbStrongNameToken, pcbStrongNameToken, ppbPublicKeyBlob, pcbPublicKeyBlob))
    fun StrongNameTokenFromAssemblyEx(pwzFilePath: CValuesRef<*>?, ppbStrongNameToken: CValuesRef<*>?, pcbStrongNameToken: CValuesRef<*>?, ppbPublicKeyBlob: CValuesRef<*>?, pcbPublicKeyBlob: CValuesRef<*>?): Int = memScoped { StrongNameTokenFromAssemblyEx(pwzFilePath?.getPointer(this), ppbStrongNameToken?.getPointer(this), pcbStrongNameToken?.getPointer(this), ppbPublicKeyBlob?.getPointer(this), pcbPublicKeyBlob?.getPointer(this)) }
    fun StrongNameTokenFromPublicKey(pbPublicKeyBlob: CPointer<*>?, cbPublicKeyBlob: UInt, ppbStrongNameToken: CPointer<*>?, pcbStrongNameToken: CPointer<*>?): Int = checkHresult(abiICLRStrongName_27(ptr, pbPublicKeyBlob, cbPublicKeyBlob, ppbStrongNameToken, pcbStrongNameToken))
    fun StrongNameTokenFromPublicKey(pbPublicKeyBlob: CValuesRef<*>?, cbPublicKeyBlob: UInt, ppbStrongNameToken: CValuesRef<*>?, pcbStrongNameToken: CValuesRef<*>?): Int = memScoped { StrongNameTokenFromPublicKey(pbPublicKeyBlob?.getPointer(this), cbPublicKeyBlob, ppbStrongNameToken?.getPointer(this), pcbStrongNameToken?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9fd93ccfu, 0x3280u, 0x4391u, 0xb3a996e1cde77c8duL)
    }
}

interface ICLRStrongNameImpl {
    fun GetHashFromAssemblyFile(pszFilePath: COpaquePointer?, piHashAlg: COpaquePointer?, pbHash: COpaquePointer?, cchHash: UInt, pchHash: COpaquePointer?): Int
    fun GetHashFromAssemblyFileW(pwzFilePath: COpaquePointer?, piHashAlg: COpaquePointer?, pbHash: COpaquePointer?, cchHash: UInt, pchHash: COpaquePointer?): Int
    fun GetHashFromBlob(pbBlob: COpaquePointer?, cchBlob: UInt, piHashAlg: COpaquePointer?, pbHash: COpaquePointer?, cchHash: UInt, pchHash: COpaquePointer?): Int
    fun GetHashFromFile(pszFilePath: COpaquePointer?, piHashAlg: COpaquePointer?, pbHash: COpaquePointer?, cchHash: UInt, pchHash: COpaquePointer?): Int
    fun GetHashFromFileW(pwzFilePath: COpaquePointer?, piHashAlg: COpaquePointer?, pbHash: COpaquePointer?, cchHash: UInt, pchHash: COpaquePointer?): Int
    fun GetHashFromHandle(hFile: COpaquePointer?, piHashAlg: COpaquePointer?, pbHash: COpaquePointer?, cchHash: UInt, pchHash: COpaquePointer?): Int
    fun StrongNameCompareAssemblies(pwzAssembly1: COpaquePointer?, pwzAssembly2: COpaquePointer?, pdwResult: COpaquePointer?): Int
    fun StrongNameFreeBuffer(pbMemory: COpaquePointer?): Int
    fun StrongNameGetBlob(pwzFilePath: COpaquePointer?, pbBlob: COpaquePointer?, pcbBlob: COpaquePointer?): Int
    fun StrongNameGetBlobFromImage(pbBase: COpaquePointer?, dwLength: UInt, pbBlob: COpaquePointer?, pcbBlob: COpaquePointer?): Int
    fun StrongNameGetPublicKey(pwzKeyContainer: COpaquePointer?, pbKeyBlob: COpaquePointer?, cbKeyBlob: UInt, ppbPublicKeyBlob: COpaquePointer?, pcbPublicKeyBlob: COpaquePointer?): Int
    fun StrongNameHashSize(ulHashAlg: UInt, pcbSize: COpaquePointer?): Int
    fun StrongNameKeyDelete(pwzKeyContainer: COpaquePointer?): Int
    fun StrongNameKeyGen(pwzKeyContainer: COpaquePointer?, dwFlags: UInt, ppbKeyBlob: COpaquePointer?, pcbKeyBlob: COpaquePointer?): Int
    fun StrongNameKeyGenEx(pwzKeyContainer: COpaquePointer?, dwFlags: UInt, dwKeySize: UInt, ppbKeyBlob: COpaquePointer?, pcbKeyBlob: COpaquePointer?): Int
    fun StrongNameKeyInstall(pwzKeyContainer: COpaquePointer?, pbKeyBlob: COpaquePointer?, cbKeyBlob: UInt): Int
    fun StrongNameSignatureGeneration(pwzFilePath: COpaquePointer?, pwzKeyContainer: COpaquePointer?, pbKeyBlob: COpaquePointer?, cbKeyBlob: UInt, ppbSignatureBlob: COpaquePointer?, pcbSignatureBlob: COpaquePointer?): Int
    fun StrongNameSignatureGenerationEx(wszFilePath: COpaquePointer?, wszKeyContainer: COpaquePointer?, pbKeyBlob: COpaquePointer?, cbKeyBlob: UInt, ppbSignatureBlob: COpaquePointer?, pcbSignatureBlob: COpaquePointer?, dwFlags: UInt): Int
    fun StrongNameSignatureSize(pbPublicKeyBlob: COpaquePointer?, cbPublicKeyBlob: UInt, pcbSize: COpaquePointer?): Int
    fun StrongNameSignatureVerification(pwzFilePath: COpaquePointer?, dwInFlags: UInt, pdwOutFlags: COpaquePointer?): Int
    fun StrongNameSignatureVerificationEx(pwzFilePath: COpaquePointer?, fForceVerification: UByte, pfWasVerified: COpaquePointer?): Int
    fun StrongNameSignatureVerificationFromImage(pbBase: COpaquePointer?, dwLength: UInt, dwInFlags: UInt, pdwOutFlags: COpaquePointer?): Int
    fun StrongNameTokenFromAssembly(pwzFilePath: COpaquePointer?, ppbStrongNameToken: COpaquePointer?, pcbStrongNameToken: COpaquePointer?): Int
    fun StrongNameTokenFromAssemblyEx(pwzFilePath: COpaquePointer?, ppbStrongNameToken: COpaquePointer?, pcbStrongNameToken: COpaquePointer?, ppbPublicKeyBlob: COpaquePointer?, pcbPublicKeyBlob: COpaquePointer?): Int
    fun StrongNameTokenFromPublicKey(pbPublicKeyBlob: COpaquePointer?, cbPublicKeyBlob: UInt, ppbStrongNameToken: COpaquePointer?, pcbStrongNameToken: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9fd93ccfu, 0x3280u, 0x4391u, 0xb3a996e1cde77c8duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9fd93ccfu, 0x3280u, 0x4391u, 0xb3a996e1cde77c8duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ICLRStrongNameImpl).GetHashFromAssemblyFile(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ICLRStrongNameImpl).GetHashFromAssemblyFileW(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as ICLRStrongNameImpl).GetHashFromBlob(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ICLRStrongNameImpl).GetHashFromFile(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ICLRStrongNameImpl).GetHashFromFileW(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ICLRStrongNameImpl).GetHashFromHandle(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICLRStrongNameImpl).StrongNameCompareAssemblies(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICLRStrongNameImpl).StrongNameFreeBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICLRStrongNameImpl).StrongNameGetBlob(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICLRStrongNameImpl).StrongNameGetBlobFromImage(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICLRStrongNameImpl).StrongNameGetPublicKey(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICLRStrongNameImpl).StrongNameHashSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICLRStrongNameImpl).StrongNameKeyDelete(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICLRStrongNameImpl).StrongNameKeyGen(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICLRStrongNameImpl).StrongNameKeyGenEx(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ICLRStrongNameImpl).StrongNameKeyInstall(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICLRStrongNameImpl).StrongNameSignatureGeneration(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt -> implemented(self) { (it as ICLRStrongNameImpl).StrongNameSignatureGenerationEx(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICLRStrongNameImpl).StrongNameSignatureSize(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICLRStrongNameImpl).StrongNameSignatureVerification(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UByte, a2: COpaquePointer? -> implemented(self) { (it as ICLRStrongNameImpl).StrongNameSignatureVerificationEx(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ICLRStrongNameImpl).StrongNameSignatureVerificationFromImage(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICLRStrongNameImpl).StrongNameTokenFromAssembly(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICLRStrongNameImpl).StrongNameTokenFromAssemblyEx(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICLRStrongNameImpl).StrongNameTokenFromPublicKey(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiICLRStrongName2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4), a5.toInt(), a6.toInt())

private fun abiICLRStrongName2_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

open class ICLRStrongName2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun StrongNameGetPublicKeyEx(pwzKeyContainer: CPointer<*>?, pbKeyBlob: CPointer<*>?, cbKeyBlob: UInt, ppbPublicKeyBlob: CPointer<*>?, pcbPublicKeyBlob: CPointer<*>?, uHashAlgId: UInt, uReserved: UInt): Int = checkHresult(abiICLRStrongName2_3(ptr, pwzKeyContainer, pbKeyBlob, cbKeyBlob, ppbPublicKeyBlob, pcbPublicKeyBlob, uHashAlgId, uReserved))
    fun StrongNameGetPublicKeyEx(pwzKeyContainer: CValuesRef<*>?, pbKeyBlob: CValuesRef<*>?, cbKeyBlob: UInt, ppbPublicKeyBlob: CValuesRef<*>?, pcbPublicKeyBlob: CValuesRef<*>?, uHashAlgId: UInt, uReserved: UInt): Int = memScoped { StrongNameGetPublicKeyEx(pwzKeyContainer?.getPointer(this), pbKeyBlob?.getPointer(this), cbKeyBlob, ppbPublicKeyBlob?.getPointer(this), pcbPublicKeyBlob?.getPointer(this), uHashAlgId, uReserved) }
    fun StrongNameSignatureVerificationEx2(wszFilePath: CPointer<*>?, fForceVerification: UByte, pbEcmaPublicKey: CPointer<*>?, cbEcmaPublicKey: UInt, pfWasVerified: CPointer<*>?): Int = checkHresult(abiICLRStrongName2_4(ptr, wszFilePath, fForceVerification, pbEcmaPublicKey, cbEcmaPublicKey, pfWasVerified))
    fun StrongNameSignatureVerificationEx2(wszFilePath: CValuesRef<*>?, fForceVerification: UByte, pbEcmaPublicKey: CValuesRef<*>?, cbEcmaPublicKey: UInt, pfWasVerified: CValuesRef<*>?): Int = memScoped { StrongNameSignatureVerificationEx2(wszFilePath?.getPointer(this), fForceVerification, pbEcmaPublicKey?.getPointer(this), cbEcmaPublicKey, pfWasVerified?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc22ed5c5u, 0x4b59u, 0x4975u, 0x90eb85ea55c0069buL)
    }
}

interface ICLRStrongName2Impl {
    fun StrongNameGetPublicKeyEx(pwzKeyContainer: COpaquePointer?, pbKeyBlob: COpaquePointer?, cbKeyBlob: UInt, ppbPublicKeyBlob: COpaquePointer?, pcbPublicKeyBlob: COpaquePointer?, uHashAlgId: UInt, uReserved: UInt): Int
    fun StrongNameSignatureVerificationEx2(wszFilePath: COpaquePointer?, fForceVerification: UByte, pbEcmaPublicKey: COpaquePointer?, cbEcmaPublicKey: UInt, pfWasVerified: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc22ed5c5u, 0x4b59u, 0x4975u, 0x90eb85ea55c0069buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc22ed5c5u, 0x4b59u, 0x4975u, 0x90eb85ea55c0069buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: UInt -> implemented(self) { (it as ICLRStrongName2Impl).StrongNameGetPublicKeyEx(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UByte, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ICLRStrongName2Impl).StrongNameSignatureVerificationEx2(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiICLRStrongName3_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt())

private fun abiICLRStrongName3_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: UInt, a6: CPointer<*>?, a7: CPointer<*>?, a8: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Int, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), a4.toInt(), a5.toInt(), address(a6), address(a7), a8.toInt())

private fun abiICLRStrongName3_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

open class ICLRStrongName3(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun StrongNameDigestGenerate(wszFilePath: CPointer<*>?, ppbDigestBlob: CPointer<*>?, pcbDigestBlob: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiICLRStrongName3_3(ptr, wszFilePath, ppbDigestBlob, pcbDigestBlob, dwFlags))
    fun StrongNameDigestGenerate(wszFilePath: CValuesRef<*>?, ppbDigestBlob: CValuesRef<*>?, pcbDigestBlob: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { StrongNameDigestGenerate(wszFilePath?.getPointer(this), ppbDigestBlob?.getPointer(this), pcbDigestBlob?.getPointer(this), dwFlags) }
    fun StrongNameDigestSign(wszKeyContainer: CPointer<*>?, pbKeyBlob: CPointer<*>?, cbKeyBlob: UInt, pbDigestBlob: CPointer<*>?, cbDigestBlob: UInt, hashAlgId: UInt, ppbSignatureBlob: CPointer<*>?, pcbSignatureBlob: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiICLRStrongName3_4(ptr, wszKeyContainer, pbKeyBlob, cbKeyBlob, pbDigestBlob, cbDigestBlob, hashAlgId, ppbSignatureBlob, pcbSignatureBlob, dwFlags))
    fun StrongNameDigestSign(wszKeyContainer: CValuesRef<*>?, pbKeyBlob: CValuesRef<*>?, cbKeyBlob: UInt, pbDigestBlob: CValuesRef<*>?, cbDigestBlob: UInt, hashAlgId: UInt, ppbSignatureBlob: CValuesRef<*>?, pcbSignatureBlob: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { StrongNameDigestSign(wszKeyContainer?.getPointer(this), pbKeyBlob?.getPointer(this), cbKeyBlob, pbDigestBlob?.getPointer(this), cbDigestBlob, hashAlgId, ppbSignatureBlob?.getPointer(this), pcbSignatureBlob?.getPointer(this), dwFlags) }
    fun StrongNameDigestEmbed(wszFilePath: CPointer<*>?, pbSignatureBlob: CPointer<*>?, cbSignatureBlob: UInt): Int = checkHresult(abiICLRStrongName3_5(ptr, wszFilePath, pbSignatureBlob, cbSignatureBlob))
    fun StrongNameDigestEmbed(wszFilePath: CValuesRef<*>?, pbSignatureBlob: CValuesRef<*>?, cbSignatureBlob: UInt): Int = memScoped { StrongNameDigestEmbed(wszFilePath?.getPointer(this), pbSignatureBlob?.getPointer(this), cbSignatureBlob) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x22c7089bu, 0xbbd3u, 0x414au, 0xb698210f263f1feduL)
    }
}

interface ICLRStrongName3Impl {
    fun StrongNameDigestGenerate(wszFilePath: COpaquePointer?, ppbDigestBlob: COpaquePointer?, pcbDigestBlob: COpaquePointer?, dwFlags: UInt): Int
    fun StrongNameDigestSign(wszKeyContainer: COpaquePointer?, pbKeyBlob: COpaquePointer?, cbKeyBlob: UInt, pbDigestBlob: COpaquePointer?, cbDigestBlob: UInt, hashAlgId: UInt, ppbSignatureBlob: COpaquePointer?, pcbSignatureBlob: COpaquePointer?, dwFlags: UInt): Int
    fun StrongNameDigestEmbed(wszFilePath: COpaquePointer?, pbSignatureBlob: COpaquePointer?, cbSignatureBlob: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x22c7089bu, 0xbbd3u, 0x414au, 0xb698210f263f1feduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x22c7089bu, 0xbbd3u, 0x414au, 0xb698210f263f1feduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ICLRStrongName3Impl).StrongNameDigestGenerate(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer?, a8: UInt -> implemented(self) { (it as ICLRStrongName3Impl).StrongNameDigestSign(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ICLRStrongName3Impl).StrongNameDigestEmbed(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiICLRSyncManager_3(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiICLRSyncManager_4(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiICLRSyncManager_5(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiICLRSyncManager_6(self: COpaquePointer?, a0: ULong): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

open class ICLRSyncManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetMonitorOwner(Cookie: ULong, ppOwnerHostTask: CPointer<*>?): Int = checkHresult(abiICLRSyncManager_3(ptr, Cookie, ppOwnerHostTask))
    fun GetMonitorOwner(Cookie: ULong, ppOwnerHostTask: CValuesRef<*>?): Int = memScoped { GetMonitorOwner(Cookie, ppOwnerHostTask?.getPointer(this)) }
    fun CreateRWLockOwnerIterator(Cookie: ULong, pIterator: CPointer<*>?): Int = checkHresult(abiICLRSyncManager_4(ptr, Cookie, pIterator))
    fun CreateRWLockOwnerIterator(Cookie: ULong, pIterator: CValuesRef<*>?): Int = memScoped { CreateRWLockOwnerIterator(Cookie, pIterator?.getPointer(this)) }
    fun GetRWLockOwnerNext(Iterator: ULong, ppOwnerHostTask: CPointer<*>?): Int = checkHresult(abiICLRSyncManager_5(ptr, Iterator, ppOwnerHostTask))
    fun GetRWLockOwnerNext(Iterator: ULong, ppOwnerHostTask: CValuesRef<*>?): Int = memScoped { GetRWLockOwnerNext(Iterator, ppOwnerHostTask?.getPointer(this)) }
    fun DeleteRWLockOwnerIterator(Iterator: ULong): Int = checkHresult(abiICLRSyncManager_6(ptr, Iterator))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55ff199du, 0xad21u, 0x48f9u, 0xa16cf24ebbb8727duL)
    }
}

interface ICLRSyncManagerImpl {
    fun GetMonitorOwner(Cookie: ULong, ppOwnerHostTask: COpaquePointer?): Int
    fun CreateRWLockOwnerIterator(Cookie: ULong, pIterator: COpaquePointer?): Int
    fun GetRWLockOwnerNext(Iterator: ULong, ppOwnerHostTask: COpaquePointer?): Int
    fun DeleteRWLockOwnerIterator(Iterator: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55ff199du, 0xad21u, 0x48f9u, 0xa16cf24ebbb8727duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x55ff199du, 0xad21u, 0x48f9u, 0xa16cf24ebbb8727duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICLRSyncManagerImpl).GetMonitorOwner(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICLRSyncManagerImpl).CreateRWLockOwnerIterator(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICLRSyncManagerImpl).GetRWLockOwnerNext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICLRSyncManagerImpl).DeleteRWLockOwnerIterator(a0) } },
            ))
        }
    }
}

private fun abiICLRTask_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICLRTask_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICLRTask_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICLRTask_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICLRTask_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICLRTask_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICLRTask_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICLRTask_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICLRTask_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICLRTask_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICLRTask_13(self: COpaquePointer?, a0: ULong): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

open class ICLRTask(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SwitchIn(threadHandle: CPointer<*>?): Int = checkHresult(abiICLRTask_3(ptr, threadHandle))
    fun SwitchIn(threadHandle: CValuesRef<*>?): Int = memScoped { SwitchIn(threadHandle?.getPointer(this)) }
    fun SwitchOut(): Int = checkHresult(abiICLRTask_4(ptr))
    fun GetMemStats(memUsage: CPointer<*>?): Int = checkHresult(abiICLRTask_5(ptr, memUsage))
    fun GetMemStats(memUsage: CValuesRef<*>?): Int = memScoped { GetMemStats(memUsage?.getPointer(this)) }
    fun Reset(fFull: Int): Int = checkHresult(abiICLRTask_6(ptr, fFull))
    fun ExitTask(): Int = checkHresult(abiICLRTask_7(ptr))
    fun Abort(): Int = checkHresult(abiICLRTask_8(ptr))
    fun RudeAbort(): Int = checkHresult(abiICLRTask_9(ptr))
    fun NeedsPriorityScheduling(pbNeedsPriorityScheduling: CPointer<*>?): Int = checkHresult(abiICLRTask_10(ptr, pbNeedsPriorityScheduling))
    fun NeedsPriorityScheduling(pbNeedsPriorityScheduling: CValuesRef<*>?): Int = memScoped { NeedsPriorityScheduling(pbNeedsPriorityScheduling?.getPointer(this)) }
    fun YieldTask(): Int = checkHresult(abiICLRTask_11(ptr))
    fun LocksHeld(pLockCount: CPointer<*>?): Int = checkHresult(abiICLRTask_12(ptr, pLockCount))
    fun LocksHeld(pLockCount: CValuesRef<*>?): Int = memScoped { LocksHeld(pLockCount?.getPointer(this)) }
    fun SetTaskIdentifier(asked: ULong): Int = checkHresult(abiICLRTask_13(ptr, asked))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28e66a4au, 0x9906u, 0x4225u, 0xb2319187c3eb8611uL)
    }
}

interface ICLRTaskImpl {
    fun SwitchIn(threadHandle: COpaquePointer?): Int
    fun SwitchOut(): Int
    fun GetMemStats(memUsage: COpaquePointer?): Int
    fun Reset(fFull: Int): Int
    fun ExitTask(): Int
    fun Abort(): Int
    fun RudeAbort(): Int
    fun NeedsPriorityScheduling(pbNeedsPriorityScheduling: COpaquePointer?): Int
    fun YieldTask(): Int
    fun LocksHeld(pLockCount: COpaquePointer?): Int
    fun SetTaskIdentifier(asked: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28e66a4au, 0x9906u, 0x4225u, 0xb2319187c3eb8611uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x28e66a4au, 0x9906u, 0x4225u, 0xb2319187c3eb8611uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICLRTaskImpl).SwitchIn(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICLRTaskImpl).SwitchOut() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICLRTaskImpl).GetMemStats(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ICLRTaskImpl).Reset(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICLRTaskImpl).ExitTask() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICLRTaskImpl).Abort() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICLRTaskImpl).RudeAbort() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICLRTaskImpl).NeedsPriorityScheduling(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICLRTaskImpl).YieldTask() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICLRTaskImpl).LocksHeld(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICLRTaskImpl).SetTaskIdentifier(a0) } },
            ))
        }
    }
}

private fun abiICLRTask2_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICLRTask2_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ICLRTask2(ptr: COpaquePointer) : ICLRTask(ptr) {
    fun BeginPreventAsyncAbort(): Int = checkHresult(abiICLRTask2_14(ptr))
    fun EndPreventAsyncAbort(): Int = checkHresult(abiICLRTask2_15(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28e66a4au, 0x9906u, 0x4225u, 0xb2319187c3eb8612uL)
    }
}

interface ICLRTask2Impl : ICLRTaskImpl {
    fun BeginPreventAsyncAbort(): Int
    fun EndPreventAsyncAbort(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28e66a4au, 0x9906u, 0x4225u, 0xb2319187c3eb8612uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x28e66a4au, 0x9906u, 0x4225u, 0xb2319187c3eb8612uL), guidOf(0x28e66a4au, 0x9906u, 0x4225u, 0xb2319187c3eb8611uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICLRTask2Impl).SwitchIn(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICLRTask2Impl).SwitchOut() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICLRTask2Impl).GetMemStats(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ICLRTask2Impl).Reset(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICLRTask2Impl).ExitTask() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICLRTask2Impl).Abort() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICLRTask2Impl).RudeAbort() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICLRTask2Impl).NeedsPriorityScheduling(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICLRTask2Impl).YieldTask() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICLRTask2Impl).LocksHeld(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICLRTask2Impl).SetTaskIdentifier(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICLRTask2Impl).BeginPreventAsyncAbort() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICLRTask2Impl).EndPreventAsyncAbort() } },
            ))
        }
    }
}

private fun abiICLRTaskManager_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICLRTaskManager_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICLRTaskManager_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICLRTaskManager_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICLRTaskManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ICLRTaskManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateTask(pTask: CPointer<*>?): Int = checkHresult(abiICLRTaskManager_3(ptr, pTask))
    fun CreateTask(pTask: CValuesRef<*>?): Int = memScoped { CreateTask(pTask?.getPointer(this)) }
    fun GetCurrentTask(pTask: CPointer<*>?): Int = checkHresult(abiICLRTaskManager_4(ptr, pTask))
    fun GetCurrentTask(pTask: CValuesRef<*>?): Int = memScoped { GetCurrentTask(pTask?.getPointer(this)) }
    fun SetUILocale(lcid: UInt): Int = checkHresult(abiICLRTaskManager_5(ptr, lcid))
    fun SetLocale(lcid: UInt): Int = checkHresult(abiICLRTaskManager_6(ptr, lcid))
    fun GetCurrentTaskType(pTaskType: CPointer<*>?): Int = checkHresult(abiICLRTaskManager_7(ptr, pTaskType))
    fun GetCurrentTaskType(pTaskType: CValuesRef<*>?): Int = memScoped { GetCurrentTaskType(pTaskType?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4862efbeu, 0x3ae5u, 0x44f8u, 0x8feb346190ee8a34uL)
    }
}

interface ICLRTaskManagerImpl {
    fun CreateTask(pTask: COpaquePointer?): Int
    fun GetCurrentTask(pTask: COpaquePointer?): Int
    fun SetUILocale(lcid: UInt): Int
    fun SetLocale(lcid: UInt): Int
    fun GetCurrentTaskType(pTaskType: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4862efbeu, 0x3ae5u, 0x44f8u, 0x8feb346190ee8a34uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4862efbeu, 0x3ae5u, 0x44f8u, 0x8feb346190ee8a34uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICLRTaskManagerImpl).CreateTask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICLRTaskManagerImpl).GetCurrentTask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICLRTaskManagerImpl).SetUILocale(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICLRTaskManagerImpl).SetLocale(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICLRTaskManagerImpl).GetCurrentTaskType(a0) } },
            ))
        }
    }
}

private fun abiICatalogServices_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICatalogServices_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ICatalogServices(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Autodone(): Int = checkHresult(abiICatalogServices_3(ptr))
    fun NotAutodone(): Int = checkHresult(abiICatalogServices_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c6be1eu, 0x1db1u, 0x4058u, 0xab7a700cccfbf254uL)
    }
}

interface ICatalogServicesImpl {
    fun Autodone(): Int
    fun NotAutodone(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c6be1eu, 0x1db1u, 0x4058u, 0xab7a700cccfbf254uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4c6be1eu, 0x1db1u, 0x4058u, 0xab7a700cccfbf254uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICatalogServicesImpl).Autodone() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICatalogServicesImpl).NotAutodone() } },
            ))
        }
    }
}

private fun abiICorConfiguration_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorConfiguration_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorConfiguration_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorConfiguration_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ICorConfiguration(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetGCThreadControl(pGCThreadControl: CPointer<*>?): Int = checkHresult(abiICorConfiguration_3(ptr, pGCThreadControl))
    fun SetGCThreadControl(pGCThreadControl: CValuesRef<*>?): Int = memScoped { SetGCThreadControl(pGCThreadControl?.getPointer(this)) }
    fun SetGCHostControl(pGCHostControl: CPointer<*>?): Int = checkHresult(abiICorConfiguration_4(ptr, pGCHostControl))
    fun SetGCHostControl(pGCHostControl: CValuesRef<*>?): Int = memScoped { SetGCHostControl(pGCHostControl?.getPointer(this)) }
    fun SetDebuggerThreadControl(pDebuggerThreadControl: CPointer<*>?): Int = checkHresult(abiICorConfiguration_5(ptr, pDebuggerThreadControl))
    fun SetDebuggerThreadControl(pDebuggerThreadControl: CValuesRef<*>?): Int = memScoped { SetDebuggerThreadControl(pDebuggerThreadControl?.getPointer(this)) }
    fun AddDebuggerSpecialThread(dwSpecialThreadId: UInt): Int = checkHresult(abiICorConfiguration_6(ptr, dwSpecialThreadId))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c2b07a5u, 0x1e98u, 0x11d3u, 0x872f00c04f79ed0duL)
    }
}

interface ICorConfigurationImpl {
    fun SetGCThreadControl(pGCThreadControl: COpaquePointer?): Int
    fun SetGCHostControl(pGCHostControl: COpaquePointer?): Int
    fun SetDebuggerThreadControl(pDebuggerThreadControl: COpaquePointer?): Int
    fun AddDebuggerSpecialThread(dwSpecialThreadId: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c2b07a5u, 0x1e98u, 0x11d3u, 0x872f00c04f79ed0duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5c2b07a5u, 0x1e98u, 0x11d3u, 0x872f00c04f79ed0duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorConfigurationImpl).SetGCThreadControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorConfigurationImpl).SetGCHostControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorConfigurationImpl).SetDebuggerThreadControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorConfigurationImpl).AddDebuggerSpecialThread(a0) } },
            ))
        }
    }
}

private fun abiICorRuntimeHost_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICorRuntimeHost_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICorRuntimeHost_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorRuntimeHost_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorRuntimeHost_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorRuntimeHost_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICorRuntimeHost_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorRuntimeHost_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICorRuntimeHost_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICorRuntimeHost_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICorRuntimeHost_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorRuntimeHost_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorRuntimeHost_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICorRuntimeHost_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorRuntimeHost_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiICorRuntimeHost_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorRuntimeHost_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorRuntimeHost_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorRuntimeHost_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ICorRuntimeHost(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateLogicalThreadState(): Int = checkHresult(abiICorRuntimeHost_3(ptr))
    fun DeleteLogicalThreadState(): Int = checkHresult(abiICorRuntimeHost_4(ptr))
    fun SwitchInLogicalThreadState(pFiberCookie: CPointer<*>?): Int = checkHresult(abiICorRuntimeHost_5(ptr, pFiberCookie))
    fun SwitchInLogicalThreadState(pFiberCookie: CValuesRef<*>?): Int = memScoped { SwitchInLogicalThreadState(pFiberCookie?.getPointer(this)) }
    fun SwitchOutLogicalThreadState(pFiberCookie: CPointer<*>?): Int = checkHresult(abiICorRuntimeHost_6(ptr, pFiberCookie))
    fun SwitchOutLogicalThreadState(pFiberCookie: CValuesRef<*>?): Int = memScoped { SwitchOutLogicalThreadState(pFiberCookie?.getPointer(this)) }
    fun LocksHeldByLogicalThread(pCount: CPointer<*>?): Int = checkHresult(abiICorRuntimeHost_7(ptr, pCount))
    fun LocksHeldByLogicalThread(pCount: CValuesRef<*>?): Int = memScoped { LocksHeldByLogicalThread(pCount?.getPointer(this)) }
    fun MapFile(hFile: CPointer<*>?, hMapAddress: CPointer<*>?): Int = checkHresult(abiICorRuntimeHost_8(ptr, hFile, hMapAddress))
    fun MapFile(hFile: CValuesRef<*>?, hMapAddress: CValuesRef<*>?): Int = memScoped { MapFile(hFile?.getPointer(this), hMapAddress?.getPointer(this)) }
    fun GetConfiguration(pConfiguration: CPointer<*>?): Int = checkHresult(abiICorRuntimeHost_9(ptr, pConfiguration))
    fun GetConfiguration(pConfiguration: CValuesRef<*>?): Int = memScoped { GetConfiguration(pConfiguration?.getPointer(this)) }
    fun Start(): Int = checkHresult(abiICorRuntimeHost_10(ptr))
    fun Stop(): Int = checkHresult(abiICorRuntimeHost_11(ptr))
    fun CreateDomain(pwzFriendlyName: CPointer<*>?, pIdentityArray: CPointer<*>?, pAppDomain: CPointer<*>?): Int = checkHresult(abiICorRuntimeHost_12(ptr, pwzFriendlyName, pIdentityArray, pAppDomain))
    fun CreateDomain(pwzFriendlyName: CValuesRef<*>?, pIdentityArray: CValuesRef<*>?, pAppDomain: CValuesRef<*>?): Int = memScoped { CreateDomain(pwzFriendlyName?.getPointer(this), pIdentityArray?.getPointer(this), pAppDomain?.getPointer(this)) }
    fun GetDefaultDomain(pAppDomain: CPointer<*>?): Int = checkHresult(abiICorRuntimeHost_13(ptr, pAppDomain))
    fun GetDefaultDomain(pAppDomain: CValuesRef<*>?): Int = memScoped { GetDefaultDomain(pAppDomain?.getPointer(this)) }
    fun EnumDomains(hEnum: CPointer<*>?): Int = checkHresult(abiICorRuntimeHost_14(ptr, hEnum))
    fun EnumDomains(hEnum: CValuesRef<*>?): Int = memScoped { EnumDomains(hEnum?.getPointer(this)) }
    fun NextDomain(hEnum: CPointer<*>?, pAppDomain: CPointer<*>?): Int = checkHresult(abiICorRuntimeHost_15(ptr, hEnum, pAppDomain))
    fun NextDomain(hEnum: CValuesRef<*>?, pAppDomain: CValuesRef<*>?): Int = memScoped { NextDomain(hEnum?.getPointer(this), pAppDomain?.getPointer(this)) }
    fun CloseEnum(hEnum: CPointer<*>?): Int = checkHresult(abiICorRuntimeHost_16(ptr, hEnum))
    fun CloseEnum(hEnum: CValuesRef<*>?): Int = memScoped { CloseEnum(hEnum?.getPointer(this)) }
    fun CreateDomainEx(pwzFriendlyName: CPointer<*>?, pSetup: CPointer<*>?, pEvidence: CPointer<*>?, pAppDomain: CPointer<*>?): Int = checkHresult(abiICorRuntimeHost_17(ptr, pwzFriendlyName, pSetup, pEvidence, pAppDomain))
    fun CreateDomainEx(pwzFriendlyName: CValuesRef<*>?, pSetup: CValuesRef<*>?, pEvidence: CValuesRef<*>?, pAppDomain: CValuesRef<*>?): Int = memScoped { CreateDomainEx(pwzFriendlyName?.getPointer(this), pSetup?.getPointer(this), pEvidence?.getPointer(this), pAppDomain?.getPointer(this)) }
    fun CreateDomainSetup(pAppDomainSetup: CPointer<*>?): Int = checkHresult(abiICorRuntimeHost_18(ptr, pAppDomainSetup))
    fun CreateDomainSetup(pAppDomainSetup: CValuesRef<*>?): Int = memScoped { CreateDomainSetup(pAppDomainSetup?.getPointer(this)) }
    fun CreateEvidence(pEvidence: CPointer<*>?): Int = checkHresult(abiICorRuntimeHost_19(ptr, pEvidence))
    fun CreateEvidence(pEvidence: CValuesRef<*>?): Int = memScoped { CreateEvidence(pEvidence?.getPointer(this)) }
    fun UnloadDomain(pAppDomain: CPointer<*>?): Int = checkHresult(abiICorRuntimeHost_20(ptr, pAppDomain))
    fun UnloadDomain(pAppDomain: CValuesRef<*>?): Int = memScoped { UnloadDomain(pAppDomain?.getPointer(this)) }
    fun CurrentDomain(pAppDomain: CPointer<*>?): Int = checkHresult(abiICorRuntimeHost_21(ptr, pAppDomain))
    fun CurrentDomain(pAppDomain: CValuesRef<*>?): Int = memScoped { CurrentDomain(pAppDomain?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb2f6722u, 0xab3au, 0x11d2u, 0x9c4000c04fa30a3euL)
    }
}

interface ICorRuntimeHostImpl {
    fun CreateLogicalThreadState(): Int
    fun DeleteLogicalThreadState(): Int
    fun SwitchInLogicalThreadState(pFiberCookie: COpaquePointer?): Int
    fun SwitchOutLogicalThreadState(pFiberCookie: COpaquePointer?): Int
    fun LocksHeldByLogicalThread(pCount: COpaquePointer?): Int
    fun MapFile(hFile: COpaquePointer?, hMapAddress: COpaquePointer?): Int
    fun GetConfiguration(pConfiguration: COpaquePointer?): Int
    fun Start(): Int
    fun Stop(): Int
    fun CreateDomain(pwzFriendlyName: COpaquePointer?, pIdentityArray: COpaquePointer?, pAppDomain: COpaquePointer?): Int
    fun GetDefaultDomain(pAppDomain: COpaquePointer?): Int
    fun EnumDomains(hEnum: COpaquePointer?): Int
    fun NextDomain(hEnum: COpaquePointer?, pAppDomain: COpaquePointer?): Int
    fun CloseEnum(hEnum: COpaquePointer?): Int
    fun CreateDomainEx(pwzFriendlyName: COpaquePointer?, pSetup: COpaquePointer?, pEvidence: COpaquePointer?, pAppDomain: COpaquePointer?): Int
    fun CreateDomainSetup(pAppDomainSetup: COpaquePointer?): Int
    fun CreateEvidence(pEvidence: COpaquePointer?): Int
    fun UnloadDomain(pAppDomain: COpaquePointer?): Int
    fun CurrentDomain(pAppDomain: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb2f6722u, 0xab3au, 0x11d2u, 0x9c4000c04fa30a3euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcb2f6722u, 0xab3au, 0x11d2u, 0x9c4000c04fa30a3euL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorRuntimeHostImpl).CreateLogicalThreadState() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorRuntimeHostImpl).DeleteLogicalThreadState() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorRuntimeHostImpl).SwitchInLogicalThreadState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorRuntimeHostImpl).SwitchOutLogicalThreadState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorRuntimeHostImpl).LocksHeldByLogicalThread(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorRuntimeHostImpl).MapFile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorRuntimeHostImpl).GetConfiguration(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorRuntimeHostImpl).Start() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorRuntimeHostImpl).Stop() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorRuntimeHostImpl).CreateDomain(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorRuntimeHostImpl).GetDefaultDomain(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorRuntimeHostImpl).EnumDomains(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorRuntimeHostImpl).NextDomain(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorRuntimeHostImpl).CloseEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorRuntimeHostImpl).CreateDomainEx(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorRuntimeHostImpl).CreateDomainSetup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorRuntimeHostImpl).CreateEvidence(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorRuntimeHostImpl).UnloadDomain(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorRuntimeHostImpl).CurrentDomain(a0) } },
            ))
        }
    }
}

private fun abiICorThreadpool_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: Int, a6: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt(), a5, address(a6))

private fun abiICorThreadpool_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICorThreadpool_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiICorThreadpool_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: UInt, a5: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), a4.toInt(), address(a5))

private fun abiICorThreadpool_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiICorThreadpool_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICorThreadpool_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICorThreadpool_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICorThreadpool_11(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiICorThreadpool_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICorThreadpool_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ICorThreadpool(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CorRegisterWaitForSingleObject(phNewWaitObject: CPointer<*>?, hWaitObject: CPointer<*>?, Callback: CPointer<*>?, Context: CPointer<*>?, timeout: UInt, executeOnlyOnce: Int, result: CPointer<*>?): Int = checkHresult(abiICorThreadpool_3(ptr, phNewWaitObject, hWaitObject, Callback, Context, timeout, executeOnlyOnce, result))
    fun CorRegisterWaitForSingleObject(phNewWaitObject: CValuesRef<*>?, hWaitObject: CValuesRef<*>?, Callback: CValuesRef<*>?, Context: CValuesRef<*>?, timeout: UInt, executeOnlyOnce: Int, result: CValuesRef<*>?): Int = memScoped { CorRegisterWaitForSingleObject(phNewWaitObject?.getPointer(this), hWaitObject?.getPointer(this), Callback?.getPointer(this), Context?.getPointer(this), timeout, executeOnlyOnce, result?.getPointer(this)) }
    fun CorUnregisterWait(hWaitObject: CPointer<*>?, CompletionEvent: CPointer<*>?, result: CPointer<*>?): Int = checkHresult(abiICorThreadpool_4(ptr, hWaitObject, CompletionEvent, result))
    fun CorUnregisterWait(hWaitObject: CValuesRef<*>?, CompletionEvent: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { CorUnregisterWait(hWaitObject?.getPointer(this), CompletionEvent?.getPointer(this), result?.getPointer(this)) }
    fun CorQueueUserWorkItem(Function: CPointer<*>?, Context: CPointer<*>?, executeOnlyOnce: Int, result: CPointer<*>?): Int = checkHresult(abiICorThreadpool_5(ptr, Function, Context, executeOnlyOnce, result))
    fun CorQueueUserWorkItem(Function: CValuesRef<*>?, Context: CValuesRef<*>?, executeOnlyOnce: Int, result: CValuesRef<*>?): Int = memScoped { CorQueueUserWorkItem(Function?.getPointer(this), Context?.getPointer(this), executeOnlyOnce, result?.getPointer(this)) }
    fun CorCreateTimer(phNewTimer: CPointer<*>?, Callback: CPointer<*>?, Parameter: CPointer<*>?, DueTime: UInt, Period: UInt, result: CPointer<*>?): Int = checkHresult(abiICorThreadpool_6(ptr, phNewTimer, Callback, Parameter, DueTime, Period, result))
    fun CorCreateTimer(phNewTimer: CValuesRef<*>?, Callback: CValuesRef<*>?, Parameter: CValuesRef<*>?, DueTime: UInt, Period: UInt, result: CValuesRef<*>?): Int = memScoped { CorCreateTimer(phNewTimer?.getPointer(this), Callback?.getPointer(this), Parameter?.getPointer(this), DueTime, Period, result?.getPointer(this)) }
    fun CorChangeTimer(Timer: CPointer<*>?, DueTime: UInt, Period: UInt, result: CPointer<*>?): Int = checkHresult(abiICorThreadpool_7(ptr, Timer, DueTime, Period, result))
    fun CorChangeTimer(Timer: CValuesRef<*>?, DueTime: UInt, Period: UInt, result: CValuesRef<*>?): Int = memScoped { CorChangeTimer(Timer?.getPointer(this), DueTime, Period, result?.getPointer(this)) }
    fun CorDeleteTimer(Timer: CPointer<*>?, CompletionEvent: CPointer<*>?, result: CPointer<*>?): Int = checkHresult(abiICorThreadpool_8(ptr, Timer, CompletionEvent, result))
    fun CorDeleteTimer(Timer: CValuesRef<*>?, CompletionEvent: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { CorDeleteTimer(Timer?.getPointer(this), CompletionEvent?.getPointer(this), result?.getPointer(this)) }
    fun CorBindIoCompletionCallback(fileHandle: CPointer<*>?, callback: CPointer<*>?): Int = checkHresult(abiICorThreadpool_9(ptr, fileHandle, callback))
    fun CorBindIoCompletionCallback(fileHandle: CValuesRef<*>?, callback: CValuesRef<*>?): Int = memScoped { CorBindIoCompletionCallback(fileHandle?.getPointer(this), callback?.getPointer(this)) }
    fun CorCallOrQueueUserWorkItem(Function: CPointer<*>?, Context: CPointer<*>?, result: CPointer<*>?): Int = checkHresult(abiICorThreadpool_10(ptr, Function, Context, result))
    fun CorCallOrQueueUserWorkItem(Function: CValuesRef<*>?, Context: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { CorCallOrQueueUserWorkItem(Function?.getPointer(this), Context?.getPointer(this), result?.getPointer(this)) }
    fun CorSetMaxThreads(MaxWorkerThreads: UInt, MaxIOCompletionThreads: UInt): Int = checkHresult(abiICorThreadpool_11(ptr, MaxWorkerThreads, MaxIOCompletionThreads))
    fun CorGetMaxThreads(MaxWorkerThreads: CPointer<*>?, MaxIOCompletionThreads: CPointer<*>?): Int = checkHresult(abiICorThreadpool_12(ptr, MaxWorkerThreads, MaxIOCompletionThreads))
    fun CorGetMaxThreads(MaxWorkerThreads: CValuesRef<*>?, MaxIOCompletionThreads: CValuesRef<*>?): Int = memScoped { CorGetMaxThreads(MaxWorkerThreads?.getPointer(this), MaxIOCompletionThreads?.getPointer(this)) }
    fun CorGetAvailableThreads(AvailableWorkerThreads: CPointer<*>?, AvailableIOCompletionThreads: CPointer<*>?): Int = checkHresult(abiICorThreadpool_13(ptr, AvailableWorkerThreads, AvailableIOCompletionThreads))
    fun CorGetAvailableThreads(AvailableWorkerThreads: CValuesRef<*>?, AvailableIOCompletionThreads: CValuesRef<*>?): Int = memScoped { CorGetAvailableThreads(AvailableWorkerThreads?.getPointer(this), AvailableIOCompletionThreads?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84680d3au, 0xb2c1u, 0x46e8u, 0xacc2dbc0a359159auL)
    }
}

interface ICorThreadpoolImpl {
    fun CorRegisterWaitForSingleObject(phNewWaitObject: COpaquePointer?, hWaitObject: COpaquePointer?, Callback: COpaquePointer?, Context: COpaquePointer?, timeout: UInt, executeOnlyOnce: Int, result: COpaquePointer?): Int
    fun CorUnregisterWait(hWaitObject: COpaquePointer?, CompletionEvent: COpaquePointer?, result: COpaquePointer?): Int
    fun CorQueueUserWorkItem(Function: COpaquePointer?, Context: COpaquePointer?, executeOnlyOnce: Int, result: COpaquePointer?): Int
    fun CorCreateTimer(phNewTimer: COpaquePointer?, Callback: COpaquePointer?, Parameter: COpaquePointer?, DueTime: UInt, Period: UInt, result: COpaquePointer?): Int
    fun CorChangeTimer(Timer: COpaquePointer?, DueTime: UInt, Period: UInt, result: COpaquePointer?): Int
    fun CorDeleteTimer(Timer: COpaquePointer?, CompletionEvent: COpaquePointer?, result: COpaquePointer?): Int
    fun CorBindIoCompletionCallback(fileHandle: COpaquePointer?, callback: COpaquePointer?): Int
    fun CorCallOrQueueUserWorkItem(Function: COpaquePointer?, Context: COpaquePointer?, result: COpaquePointer?): Int
    fun CorSetMaxThreads(MaxWorkerThreads: UInt, MaxIOCompletionThreads: UInt): Int
    fun CorGetMaxThreads(MaxWorkerThreads: COpaquePointer?, MaxIOCompletionThreads: COpaquePointer?): Int
    fun CorGetAvailableThreads(AvailableWorkerThreads: COpaquePointer?, AvailableIOCompletionThreads: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84680d3au, 0xb2c1u, 0x46e8u, 0xacc2dbc0a359159auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x84680d3au, 0xb2c1u, 0x46e8u, 0xacc2dbc0a359159auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: Int, a6: COpaquePointer? -> implemented(self) { (it as ICorThreadpoolImpl).CorRegisterWaitForSingleObject(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorThreadpoolImpl).CorUnregisterWait(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ICorThreadpoolImpl).CorQueueUserWorkItem(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as ICorThreadpoolImpl).CorCreateTimer(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ICorThreadpoolImpl).CorChangeTimer(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorThreadpoolImpl).CorDeleteTimer(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorThreadpoolImpl).CorBindIoCompletionCallback(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorThreadpoolImpl).CorCallOrQueueUserWorkItem(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as ICorThreadpoolImpl).CorSetMaxThreads(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorThreadpoolImpl).CorGetMaxThreads(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorThreadpoolImpl).CorGetAvailableThreads(a0, a1) } },
            ))
        }
    }
}

private fun abiIDebuggerInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDebuggerInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsDebuggerAttached(pbAttached: CPointer<*>?): Int = checkHresult(abiIDebuggerInfo_3(ptr, pbAttached))
    fun IsDebuggerAttached(pbAttached: CValuesRef<*>?): Int = memScoped { IsDebuggerAttached(pbAttached?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbf24142du, 0xa47du, 0x4d24u, 0xa66d8c2141944e44uL)
    }
}

interface IDebuggerInfoImpl {
    fun IsDebuggerAttached(pbAttached: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbf24142du, 0xa47du, 0x4d24u, 0xa66d8c2141944e44uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbf24142du, 0xa47du, 0x4d24u, 0xa66d8c2141944e44uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebuggerInfoImpl).IsDebuggerAttached(a0) } },
            ))
        }
    }
}

private fun abiIDebuggerThreadControl_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDebuggerThreadControl_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDebuggerThreadControl_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IDebuggerThreadControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ThreadIsBlockingForDebugger(): Int = checkHresult(abiIDebuggerThreadControl_3(ptr))
    fun ReleaseAllRuntimeThreads(): Int = checkHresult(abiIDebuggerThreadControl_4(ptr))
    fun StartBlockingForDebugger(dwUnused: UInt): Int = checkHresult(abiIDebuggerThreadControl_5(ptr, dwUnused))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23d86786u, 0xbb5u, 0x4774u, 0x8fb5e3522add6246uL)
    }
}

interface IDebuggerThreadControlImpl {
    fun ThreadIsBlockingForDebugger(): Int
    fun ReleaseAllRuntimeThreads(): Int
    fun StartBlockingForDebugger(dwUnused: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23d86786u, 0xbb5u, 0x4774u, 0x8fb5e3522add6246uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x23d86786u, 0xbb5u, 0x4774u, 0x8fb5e3522add6246uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebuggerThreadControlImpl).ThreadIsBlockingForDebugger() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebuggerThreadControlImpl).ReleaseAllRuntimeThreads() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDebuggerThreadControlImpl).StartBlockingForDebugger(a0) } },
            ))
        }
    }
}

private fun abiIGCHost_3(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIGCHost_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIGCHost_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGCHost_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGCHost_7(self: COpaquePointer?, a0: ULong): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

open class IGCHost(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetGCStartupLimits(SegmentSize: UInt, MaxGen0Size: UInt): Int = checkHresult(abiIGCHost_3(ptr, SegmentSize, MaxGen0Size))
    fun Collect(Generation: Int): Int = checkHresult(abiIGCHost_4(ptr, Generation))
    fun GetStats(pStats: CPointer<*>?): Int = checkHresult(abiIGCHost_5(ptr, pStats))
    fun GetStats(pStats: CValuesRef<*>?): Int = memScoped { GetStats(pStats?.getPointer(this)) }
    fun GetThreadStats(pFiberCookie: CPointer<*>?, pStats: CPointer<*>?): Int = checkHresult(abiIGCHost_6(ptr, pFiberCookie, pStats))
    fun GetThreadStats(pFiberCookie: CValuesRef<*>?, pStats: CValuesRef<*>?): Int = memScoped { GetThreadStats(pFiberCookie?.getPointer(this), pStats?.getPointer(this)) }
    fun SetVirtualMemLimit(sztMaxVirtualMemMB: ULong): Int = checkHresult(abiIGCHost_7(ptr, sztMaxVirtualMemMB))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfac34f6eu, 0xdcdu, 0x47b5u, 0x8021531bc5ecca63uL)
    }
}

interface IGCHostImpl {
    fun SetGCStartupLimits(SegmentSize: UInt, MaxGen0Size: UInt): Int
    fun Collect(Generation: Int): Int
    fun GetStats(pStats: COpaquePointer?): Int
    fun GetThreadStats(pFiberCookie: COpaquePointer?, pStats: COpaquePointer?): Int
    fun SetVirtualMemLimit(sztMaxVirtualMemMB: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfac34f6eu, 0xdcdu, 0x47b5u, 0x8021531bc5ecca63uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfac34f6eu, 0xdcdu, 0x47b5u, 0x8021531bc5ecca63uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IGCHostImpl).SetGCStartupLimits(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IGCHostImpl).Collect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGCHostImpl).GetStats(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGCHostImpl).GetThreadStats(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IGCHostImpl).SetVirtualMemLimit(a0) } },
            ))
        }
    }
}

private fun abiIGCHost2_8(self: COpaquePointer?, a0: ULong, a1: ULong): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong())

open class IGCHost2(ptr: COpaquePointer) : IGCHost(ptr) {
    fun SetGCStartupLimitsEx(SegmentSize: ULong, MaxGen0Size: ULong): Int = checkHresult(abiIGCHost2_8(ptr, SegmentSize, MaxGen0Size))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1d70cecu, 0x2dbeu, 0x4e2fu, 0x9291fdf81438a1dfuL)
    }
}

interface IGCHost2Impl : IGCHostImpl {
    fun SetGCStartupLimitsEx(SegmentSize: ULong, MaxGen0Size: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1d70cecu, 0x2dbeu, 0x4e2fu, 0x9291fdf81438a1dfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa1d70cecu, 0x2dbeu, 0x4e2fu, 0x9291fdf81438a1dfuL), guidOf(0xfac34f6eu, 0xdcdu, 0x47b5u, 0x8021531bc5ecca63uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IGCHost2Impl).SetGCStartupLimits(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IGCHost2Impl).Collect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGCHost2Impl).GetStats(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGCHost2Impl).GetThreadStats(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IGCHost2Impl).SetVirtualMemLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as IGCHost2Impl).SetGCStartupLimitsEx(a0, a1) } },
            ))
        }
    }
}

private fun abiIGCHostControl_3(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

open class IGCHostControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RequestVirtualMemLimit(sztMaxVirtualMemMB: ULong, psztNewMaxVirtualMemMB: CPointer<*>?): Int = checkHresult(abiIGCHostControl_3(ptr, sztMaxVirtualMemMB, psztNewMaxVirtualMemMB))
    fun RequestVirtualMemLimit(sztMaxVirtualMemMB: ULong, psztNewMaxVirtualMemMB: CValuesRef<*>?): Int = memScoped { RequestVirtualMemLimit(sztMaxVirtualMemMB, psztNewMaxVirtualMemMB?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5513d564u, 0x8374u, 0x4cb9u, 0xaed90083f4160a1duL)
    }
}

interface IGCHostControlImpl {
    fun RequestVirtualMemLimit(sztMaxVirtualMemMB: ULong, psztNewMaxVirtualMemMB: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5513d564u, 0x8374u, 0x4cb9u, 0xaed90083f4160a1duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5513d564u, 0x8374u, 0x4cb9u, 0xaed90083f4160a1duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as IGCHostControlImpl).RequestVirtualMemLimit(a0, a1) } },
            ))
        }
    }
}

private fun abiIGCThreadControl_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGCThreadControl_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGCThreadControl_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IGCThreadControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ThreadIsBlockingForSuspension(): Int = checkHresult(abiIGCThreadControl_3(ptr))
    fun SuspensionStarting(): Int = checkHresult(abiIGCThreadControl_4(ptr))
    fun SuspensionEnding(Generation: UInt): Int = checkHresult(abiIGCThreadControl_5(ptr, Generation))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf31d1788u, 0xc397u, 0x4725u, 0x87a56af3472c2791uL)
    }
}

interface IGCThreadControlImpl {
    fun ThreadIsBlockingForSuspension(): Int
    fun SuspensionStarting(): Int
    fun SuspensionEnding(Generation: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf31d1788u, 0xc397u, 0x4725u, 0x87a56af3472c2791uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf31d1788u, 0xc397u, 0x4725u, 0x87a56af3472c2791uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IGCThreadControlImpl).ThreadIsBlockingForSuspension() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IGCThreadControlImpl).SuspensionStarting() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IGCThreadControlImpl).SuspensionEnding(a0) } },
            ))
        }
    }
}

private fun abiIHostAssemblyManager_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHostAssemblyManager_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IHostAssemblyManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetNonHostStoreAssemblies(ppReferenceList: CPointer<*>?): Int = checkHresult(abiIHostAssemblyManager_3(ptr, ppReferenceList))
    fun GetNonHostStoreAssemblies(ppReferenceList: CValuesRef<*>?): Int = memScoped { GetNonHostStoreAssemblies(ppReferenceList?.getPointer(this)) }
    fun GetAssemblyStore(ppAssemblyStore: CPointer<*>?): Int = checkHresult(abiIHostAssemblyManager_4(ptr, ppAssemblyStore))
    fun GetAssemblyStore(ppAssemblyStore: CValuesRef<*>?): Int = memScoped { GetAssemblyStore(ppAssemblyStore?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x613dabd7u, 0x62b2u, 0x493eu, 0x9e65c1e32a1e0c5euL)
    }
}

interface IHostAssemblyManagerImpl {
    fun GetNonHostStoreAssemblies(ppReferenceList: COpaquePointer?): Int
    fun GetAssemblyStore(ppAssemblyStore: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x613dabd7u, 0x62b2u, 0x493eu, 0x9e65c1e32a1e0c5euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x613dabd7u, 0x62b2u, 0x493eu, 0x9e65c1e32a1e0c5euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHostAssemblyManagerImpl).GetNonHostStoreAssemblies(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHostAssemblyManagerImpl).GetAssemblyStore(a0) } },
            ))
        }
    }
}

private fun abiIHostAssemblyStore_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIHostAssemblyStore_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IHostAssemblyStore(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ProvideAssembly(pBindInfo: CPointer<*>?, pAssemblyId: CPointer<*>?, pContext: CPointer<*>?, ppStmAssemblyImage: CPointer<*>?, ppStmPDB: CPointer<*>?): Int = checkHresult(abiIHostAssemblyStore_3(ptr, pBindInfo, pAssemblyId, pContext, ppStmAssemblyImage, ppStmPDB))
    fun ProvideAssembly(pBindInfo: CValuesRef<*>?, pAssemblyId: CValuesRef<*>?, pContext: CValuesRef<*>?, ppStmAssemblyImage: CValuesRef<*>?, ppStmPDB: CValuesRef<*>?): Int = memScoped { ProvideAssembly(pBindInfo?.getPointer(this), pAssemblyId?.getPointer(this), pContext?.getPointer(this), ppStmAssemblyImage?.getPointer(this), ppStmPDB?.getPointer(this)) }
    fun ProvideModule(pBindInfo: CPointer<*>?, pdwModuleId: CPointer<*>?, ppStmModuleImage: CPointer<*>?, ppStmPDB: CPointer<*>?): Int = checkHresult(abiIHostAssemblyStore_4(ptr, pBindInfo, pdwModuleId, ppStmModuleImage, ppStmPDB))
    fun ProvideModule(pBindInfo: CValuesRef<*>?, pdwModuleId: CValuesRef<*>?, ppStmModuleImage: CValuesRef<*>?, ppStmPDB: CValuesRef<*>?): Int = memScoped { ProvideModule(pBindInfo?.getPointer(this), pdwModuleId?.getPointer(this), ppStmModuleImage?.getPointer(this), ppStmPDB?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7b102a88u, 0x3f7fu, 0x496du, 0x8fa2c35374e01af3uL)
    }
}

interface IHostAssemblyStoreImpl {
    fun ProvideAssembly(pBindInfo: COpaquePointer?, pAssemblyId: COpaquePointer?, pContext: COpaquePointer?, ppStmAssemblyImage: COpaquePointer?, ppStmPDB: COpaquePointer?): Int
    fun ProvideModule(pBindInfo: COpaquePointer?, pdwModuleId: COpaquePointer?, ppStmModuleImage: COpaquePointer?, ppStmPDB: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7b102a88u, 0x3f7fu, 0x496du, 0x8fa2c35374e01af3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7b102a88u, 0x3f7fu, 0x496du, 0x8fa2c35374e01af3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IHostAssemblyStoreImpl).ProvideAssembly(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IHostAssemblyStoreImpl).ProvideModule(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIHostAutoEvent_3(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIHostAutoEvent_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IHostAutoEvent(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Wait(dwMilliseconds: UInt, option: UInt): Int = checkHresult(abiIHostAutoEvent_3(ptr, dwMilliseconds, option))
    fun Set(): Int = checkHresult(abiIHostAutoEvent_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50b0cfceu, 0x4063u, 0x4278u, 0x9673e5cb4ed0bdb8uL)
    }
}

interface IHostAutoEventImpl {
    fun Wait(dwMilliseconds: UInt, option: UInt): Int
    fun Set(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50b0cfceu, 0x4063u, 0x4278u, 0x9673e5cb4ed0bdb8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x50b0cfceu, 0x4063u, 0x4278u, 0x9673e5cb4ed0bdb8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IHostAutoEventImpl).Wait(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IHostAutoEventImpl).Set() } },
            ))
        }
    }
}

private fun abiIHostControl_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHostControl_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IHostControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetHostManager(riid: CPointer<*>?, ppObject: CPointer<*>?): Int = checkHresult(abiIHostControl_3(ptr, riid, ppObject))
    fun GetHostManager(riid: CValuesRef<*>?, ppObject: CValuesRef<*>?): Int = memScoped { GetHostManager(riid?.getPointer(this), ppObject?.getPointer(this)) }
    fun SetAppDomainManager(dwAppDomainID: UInt, pUnkAppDomainManager: CPointer<*>?): Int = checkHresult(abiIHostControl_4(ptr, dwAppDomainID, pUnkAppDomainManager))
    fun SetAppDomainManager(dwAppDomainID: UInt, pUnkAppDomainManager: CValuesRef<*>?): Int = memScoped { SetAppDomainManager(dwAppDomainID, pUnkAppDomainManager?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2ca073cu, 0x7079u, 0x4860u, 0x880ac2f7a449c991uL)
    }
}

interface IHostControlImpl {
    fun GetHostManager(riid: COpaquePointer?, ppObject: COpaquePointer?): Int
    fun SetAppDomainManager(dwAppDomainID: UInt, pUnkAppDomainManager: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2ca073cu, 0x7079u, 0x4860u, 0x880ac2f7a449c991uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2ca073cu, 0x7079u, 0x4860u, 0x880ac2f7a449c991uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IHostControlImpl).GetHostManager(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IHostControlImpl).SetAppDomainManager(a0, a1) } },
            ))
        }
    }
}

private fun abiIHostCrst_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHostCrst_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIHostCrst_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIHostCrst_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IHostCrst(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Enter(option: UInt): Int = checkHresult(abiIHostCrst_3(ptr, option))
    fun Leave(): Int = checkHresult(abiIHostCrst_4(ptr))
    fun TryEnter(option: UInt, pbSucceeded: CPointer<*>?): Int = checkHresult(abiIHostCrst_5(ptr, option, pbSucceeded))
    fun TryEnter(option: UInt, pbSucceeded: CValuesRef<*>?): Int = memScoped { TryEnter(option, pbSucceeded?.getPointer(this)) }
    fun SetSpinCount(dwSpinCount: UInt): Int = checkHresult(abiIHostCrst_6(ptr, dwSpinCount))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6df710a6u, 0x26a4u, 0x4a65u, 0x8cd57237b8bda8dcuL)
    }
}

interface IHostCrstImpl {
    fun Enter(option: UInt): Int
    fun Leave(): Int
    fun TryEnter(option: UInt, pbSucceeded: COpaquePointer?): Int
    fun SetSpinCount(dwSpinCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6df710a6u, 0x26a4u, 0x4a65u, 0x8cd57237b8bda8dcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6df710a6u, 0x26a4u, 0x4a65u, 0x8cd57237b8bda8dcuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IHostCrstImpl).Enter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IHostCrstImpl).Leave() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IHostCrstImpl).TryEnter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IHostCrstImpl).SetSpinCount(a0) } },
            ))
        }
    }
}

private fun abiIHostGCManager_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIHostGCManager_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIHostGCManager_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IHostGCManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ThreadIsBlockingForSuspension(): Int = checkHresult(abiIHostGCManager_3(ptr))
    fun SuspensionStarting(): Int = checkHresult(abiIHostGCManager_4(ptr))
    fun SuspensionEnding(Generation: UInt): Int = checkHresult(abiIHostGCManager_5(ptr, Generation))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d4ec34eu, 0xf248u, 0x457bu, 0xb603255faaba0d21uL)
    }
}

interface IHostGCManagerImpl {
    fun ThreadIsBlockingForSuspension(): Int
    fun SuspensionStarting(): Int
    fun SuspensionEnding(Generation: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d4ec34eu, 0xf248u, 0x457bu, 0xb603255faaba0d21uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5d4ec34eu, 0xf248u, 0x457bu, 0xb603255faaba0d21uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IHostGCManagerImpl).ThreadIsBlockingForSuspension() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IHostGCManagerImpl).SuspensionStarting() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IHostGCManagerImpl).SuspensionEnding(a0) } },
            ))
        }
    }
}

private fun abiIHostIoCompletionManager_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHostIoCompletionManager_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHostIoCompletionManager_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHostIoCompletionManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHostIoCompletionManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHostIoCompletionManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHostIoCompletionManager_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHostIoCompletionManager_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHostIoCompletionManager_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHostIoCompletionManager_12(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHostIoCompletionManager_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IHostIoCompletionManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateIoCompletionPort(phPort: CPointer<*>?): Int = checkHresult(abiIHostIoCompletionManager_3(ptr, phPort))
    fun CreateIoCompletionPort(phPort: CValuesRef<*>?): Int = memScoped { CreateIoCompletionPort(phPort?.getPointer(this)) }
    fun CloseIoCompletionPort(hPort: CPointer<*>?): Int = checkHresult(abiIHostIoCompletionManager_4(ptr, hPort))
    fun CloseIoCompletionPort(hPort: CValuesRef<*>?): Int = memScoped { CloseIoCompletionPort(hPort?.getPointer(this)) }
    fun SetMaxThreads(dwMaxIOCompletionThreads: UInt): Int = checkHresult(abiIHostIoCompletionManager_5(ptr, dwMaxIOCompletionThreads))
    fun GetMaxThreads(pdwMaxIOCompletionThreads: CPointer<*>?): Int = checkHresult(abiIHostIoCompletionManager_6(ptr, pdwMaxIOCompletionThreads))
    fun GetMaxThreads(pdwMaxIOCompletionThreads: CValuesRef<*>?): Int = memScoped { GetMaxThreads(pdwMaxIOCompletionThreads?.getPointer(this)) }
    fun GetAvailableThreads(pdwAvailableIOCompletionThreads: CPointer<*>?): Int = checkHresult(abiIHostIoCompletionManager_7(ptr, pdwAvailableIOCompletionThreads))
    fun GetAvailableThreads(pdwAvailableIOCompletionThreads: CValuesRef<*>?): Int = memScoped { GetAvailableThreads(pdwAvailableIOCompletionThreads?.getPointer(this)) }
    fun GetHostOverlappedSize(pcbSize: CPointer<*>?): Int = checkHresult(abiIHostIoCompletionManager_8(ptr, pcbSize))
    fun GetHostOverlappedSize(pcbSize: CValuesRef<*>?): Int = memScoped { GetHostOverlappedSize(pcbSize?.getPointer(this)) }
    fun SetCLRIoCompletionManager(pManager: CPointer<*>?): Int = checkHresult(abiIHostIoCompletionManager_9(ptr, pManager))
    fun SetCLRIoCompletionManager(pManager: CValuesRef<*>?): Int = memScoped { SetCLRIoCompletionManager(pManager?.getPointer(this)) }
    fun InitializeHostOverlapped(pvOverlapped: CPointer<*>?): Int = checkHresult(abiIHostIoCompletionManager_10(ptr, pvOverlapped))
    fun InitializeHostOverlapped(pvOverlapped: CValuesRef<*>?): Int = memScoped { InitializeHostOverlapped(pvOverlapped?.getPointer(this)) }
    fun Bind(hPort: CPointer<*>?, hHandle: CPointer<*>?): Int = checkHresult(abiIHostIoCompletionManager_11(ptr, hPort, hHandle))
    fun Bind(hPort: CValuesRef<*>?, hHandle: CValuesRef<*>?): Int = memScoped { Bind(hPort?.getPointer(this), hHandle?.getPointer(this)) }
    fun SetMinThreads(dwMinIOCompletionThreads: UInt): Int = checkHresult(abiIHostIoCompletionManager_12(ptr, dwMinIOCompletionThreads))
    fun GetMinThreads(pdwMinIOCompletionThreads: CPointer<*>?): Int = checkHresult(abiIHostIoCompletionManager_13(ptr, pdwMinIOCompletionThreads))
    fun GetMinThreads(pdwMinIOCompletionThreads: CValuesRef<*>?): Int = memScoped { GetMinThreads(pdwMinIOCompletionThreads?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8bde9d80u, 0xec06u, 0x41d6u, 0x83e622580effcc20uL)
    }
}

interface IHostIoCompletionManagerImpl {
    fun CreateIoCompletionPort(phPort: COpaquePointer?): Int
    fun CloseIoCompletionPort(hPort: COpaquePointer?): Int
    fun SetMaxThreads(dwMaxIOCompletionThreads: UInt): Int
    fun GetMaxThreads(pdwMaxIOCompletionThreads: COpaquePointer?): Int
    fun GetAvailableThreads(pdwAvailableIOCompletionThreads: COpaquePointer?): Int
    fun GetHostOverlappedSize(pcbSize: COpaquePointer?): Int
    fun SetCLRIoCompletionManager(pManager: COpaquePointer?): Int
    fun InitializeHostOverlapped(pvOverlapped: COpaquePointer?): Int
    fun Bind(hPort: COpaquePointer?, hHandle: COpaquePointer?): Int
    fun SetMinThreads(dwMinIOCompletionThreads: UInt): Int
    fun GetMinThreads(pdwMinIOCompletionThreads: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8bde9d80u, 0xec06u, 0x41d6u, 0x83e622580effcc20uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8bde9d80u, 0xec06u, 0x41d6u, 0x83e622580effcc20uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHostIoCompletionManagerImpl).CreateIoCompletionPort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHostIoCompletionManagerImpl).CloseIoCompletionPort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IHostIoCompletionManagerImpl).SetMaxThreads(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHostIoCompletionManagerImpl).GetMaxThreads(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHostIoCompletionManagerImpl).GetAvailableThreads(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHostIoCompletionManagerImpl).GetHostOverlappedSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHostIoCompletionManagerImpl).SetCLRIoCompletionManager(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHostIoCompletionManagerImpl).InitializeHostOverlapped(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IHostIoCompletionManagerImpl).Bind(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IHostIoCompletionManagerImpl).SetMinThreads(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHostIoCompletionManagerImpl).GetMinThreads(a0) } },
            ))
        }
    }
}

private fun abiIHostMalloc_3(self: COpaquePointer?, a0: ULong, a1: Int, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toLong(), a1, address(a2))

private fun abiIHostMalloc_4(self: COpaquePointer?, a0: ULong, a1: Int, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toLong(), a1, address(a2), a3, address(a4))

private fun abiIHostMalloc_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IHostMalloc(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Alloc(cbSize: ULong, eCriticalLevel: Int, ppMem: CPointer<*>?): Int = checkHresult(abiIHostMalloc_3(ptr, cbSize, eCriticalLevel, ppMem))
    fun Alloc(cbSize: ULong, eCriticalLevel: Int, ppMem: CValuesRef<*>?): Int = memScoped { Alloc(cbSize, eCriticalLevel, ppMem?.getPointer(this)) }
    fun DebugAlloc(cbSize: ULong, eCriticalLevel: Int, pszFileName: CPointer<*>?, iLineNo: Int, ppMem: CPointer<*>?): Int = checkHresult(abiIHostMalloc_4(ptr, cbSize, eCriticalLevel, pszFileName, iLineNo, ppMem))
    fun DebugAlloc(cbSize: ULong, eCriticalLevel: Int, pszFileName: CValuesRef<*>?, iLineNo: Int, ppMem: CValuesRef<*>?): Int = memScoped { DebugAlloc(cbSize, eCriticalLevel, pszFileName?.getPointer(this), iLineNo, ppMem?.getPointer(this)) }
    fun Free(pMem: CPointer<*>?): Int = checkHresult(abiIHostMalloc_5(ptr, pMem))
    fun Free(pMem: CValuesRef<*>?): Int = memScoped { Free(pMem?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1831991cu, 0xcc53u, 0x4a31u, 0xb21804e910446479uL)
    }
}

interface IHostMallocImpl {
    fun Alloc(cbSize: ULong, eCriticalLevel: Int, ppMem: COpaquePointer?): Int
    fun DebugAlloc(cbSize: ULong, eCriticalLevel: Int, pszFileName: COpaquePointer?, iLineNo: Int, ppMem: COpaquePointer?): Int
    fun Free(pMem: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1831991cu, 0xcc53u, 0x4a31u, 0xb21804e910446479uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1831991cu, 0xcc53u, 0x4a31u, 0xb21804e910446479uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IHostMallocImpl).Alloc(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IHostMallocImpl).DebugAlloc(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHostMallocImpl).Free(a0) } },
            ))
        }
    }
}

private fun abiIHostManualEvent_3(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIHostManualEvent_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIHostManualEvent_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IHostManualEvent(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Wait(dwMilliseconds: UInt, option: UInt): Int = checkHresult(abiIHostManualEvent_3(ptr, dwMilliseconds, option))
    fun Reset(): Int = checkHresult(abiIHostManualEvent_4(ptr))
    fun Set(): Int = checkHresult(abiIHostManualEvent_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1bf4ec38u, 0xaffeu, 0x4fb9u, 0x85a6525268f15b54uL)
    }
}

interface IHostManualEventImpl {
    fun Wait(dwMilliseconds: UInt, option: UInt): Int
    fun Reset(): Int
    fun Set(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1bf4ec38u, 0xaffeu, 0x4fb9u, 0x85a6525268f15b54uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1bf4ec38u, 0xaffeu, 0x4fb9u, 0x85a6525268f15b54uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IHostManualEventImpl).Wait(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IHostManualEventImpl).Reset() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IHostManualEventImpl).Set() } },
            ))
        }
    }
}

private fun abiIHostMemoryManager_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIHostMemoryManager_4(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: UInt, a3: UInt, a4: Int, a5: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2.toInt(), a3.toInt(), a4, address(a5))

private fun abiIHostMemoryManager_5(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2.toInt())

private fun abiIHostMemoryManager_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: ULong, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toLong(), address(a3))

private fun abiIHostMemoryManager_7(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: UInt, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2.toInt(), address(a3))

private fun abiIHostMemoryManager_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHostMemoryManager_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHostMemoryManager_10(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong())

private fun abiIHostMemoryManager_11(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong())

private fun abiIHostMemoryManager_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IHostMemoryManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateMalloc(dwMallocType: UInt, ppMalloc: CPointer<*>?): Int = checkHresult(abiIHostMemoryManager_3(ptr, dwMallocType, ppMalloc))
    fun CreateMalloc(dwMallocType: UInt, ppMalloc: CValuesRef<*>?): Int = memScoped { CreateMalloc(dwMallocType, ppMalloc?.getPointer(this)) }
    fun VirtualAlloc(pAddress: CPointer<*>?, dwSize: ULong, flAllocationType: UInt, flProtect: UInt, eCriticalLevel: Int, ppMem: CPointer<*>?): Int = checkHresult(abiIHostMemoryManager_4(ptr, pAddress, dwSize, flAllocationType, flProtect, eCriticalLevel, ppMem))
    fun VirtualAlloc(pAddress: CValuesRef<*>?, dwSize: ULong, flAllocationType: UInt, flProtect: UInt, eCriticalLevel: Int, ppMem: CValuesRef<*>?): Int = memScoped { VirtualAlloc(pAddress?.getPointer(this), dwSize, flAllocationType, flProtect, eCriticalLevel, ppMem?.getPointer(this)) }
    fun VirtualFree(lpAddress: CPointer<*>?, dwSize: ULong, dwFreeType: UInt): Int = checkHresult(abiIHostMemoryManager_5(ptr, lpAddress, dwSize, dwFreeType))
    fun VirtualFree(lpAddress: CValuesRef<*>?, dwSize: ULong, dwFreeType: UInt): Int = memScoped { VirtualFree(lpAddress?.getPointer(this), dwSize, dwFreeType) }
    fun VirtualQuery(lpAddress: CPointer<*>?, lpBuffer: CPointer<*>?, dwLength: ULong, pResult: CPointer<*>?): Int = checkHresult(abiIHostMemoryManager_6(ptr, lpAddress, lpBuffer, dwLength, pResult))
    fun VirtualQuery(lpAddress: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, dwLength: ULong, pResult: CValuesRef<*>?): Int = memScoped { VirtualQuery(lpAddress?.getPointer(this), lpBuffer?.getPointer(this), dwLength, pResult?.getPointer(this)) }
    fun VirtualProtect(lpAddress: CPointer<*>?, dwSize: ULong, flNewProtect: UInt, pflOldProtect: CPointer<*>?): Int = checkHresult(abiIHostMemoryManager_7(ptr, lpAddress, dwSize, flNewProtect, pflOldProtect))
    fun VirtualProtect(lpAddress: CValuesRef<*>?, dwSize: ULong, flNewProtect: UInt, pflOldProtect: CValuesRef<*>?): Int = memScoped { VirtualProtect(lpAddress?.getPointer(this), dwSize, flNewProtect, pflOldProtect?.getPointer(this)) }
    fun GetMemoryLoad(pMemoryLoad: CPointer<*>?, pAvailableBytes: CPointer<*>?): Int = checkHresult(abiIHostMemoryManager_8(ptr, pMemoryLoad, pAvailableBytes))
    fun GetMemoryLoad(pMemoryLoad: CValuesRef<*>?, pAvailableBytes: CValuesRef<*>?): Int = memScoped { GetMemoryLoad(pMemoryLoad?.getPointer(this), pAvailableBytes?.getPointer(this)) }
    fun RegisterMemoryNotificationCallback(pCallback: CPointer<*>?): Int = checkHresult(abiIHostMemoryManager_9(ptr, pCallback))
    fun RegisterMemoryNotificationCallback(pCallback: CValuesRef<*>?): Int = memScoped { RegisterMemoryNotificationCallback(pCallback?.getPointer(this)) }
    fun NeedsVirtualAddressSpace(startAddress: CPointer<*>?, size: ULong): Int = checkHresult(abiIHostMemoryManager_10(ptr, startAddress, size))
    fun NeedsVirtualAddressSpace(startAddress: CValuesRef<*>?, size: ULong): Int = memScoped { NeedsVirtualAddressSpace(startAddress?.getPointer(this), size) }
    fun AcquiredVirtualAddressSpace(startAddress: CPointer<*>?, size: ULong): Int = checkHresult(abiIHostMemoryManager_11(ptr, startAddress, size))
    fun AcquiredVirtualAddressSpace(startAddress: CValuesRef<*>?, size: ULong): Int = memScoped { AcquiredVirtualAddressSpace(startAddress?.getPointer(this), size) }
    fun ReleasedVirtualAddressSpace(startAddress: CPointer<*>?): Int = checkHresult(abiIHostMemoryManager_12(ptr, startAddress))
    fun ReleasedVirtualAddressSpace(startAddress: CValuesRef<*>?): Int = memScoped { ReleasedVirtualAddressSpace(startAddress?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7bc698d1u, 0xf9e3u, 0x4460u, 0x9cded04248e9fa25uL)
    }
}

interface IHostMemoryManagerImpl {
    fun CreateMalloc(dwMallocType: UInt, ppMalloc: COpaquePointer?): Int
    fun VirtualAlloc(pAddress: COpaquePointer?, dwSize: ULong, flAllocationType: UInt, flProtect: UInt, eCriticalLevel: Int, ppMem: COpaquePointer?): Int
    fun VirtualFree(lpAddress: COpaquePointer?, dwSize: ULong, dwFreeType: UInt): Int
    fun VirtualQuery(lpAddress: COpaquePointer?, lpBuffer: COpaquePointer?, dwLength: ULong, pResult: COpaquePointer?): Int
    fun VirtualProtect(lpAddress: COpaquePointer?, dwSize: ULong, flNewProtect: UInt, pflOldProtect: COpaquePointer?): Int
    fun GetMemoryLoad(pMemoryLoad: COpaquePointer?, pAvailableBytes: COpaquePointer?): Int
    fun RegisterMemoryNotificationCallback(pCallback: COpaquePointer?): Int
    fun NeedsVirtualAddressSpace(startAddress: COpaquePointer?, size: ULong): Int
    fun AcquiredVirtualAddressSpace(startAddress: COpaquePointer?, size: ULong): Int
    fun ReleasedVirtualAddressSpace(startAddress: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7bc698d1u, 0xf9e3u, 0x4460u, 0x9cded04248e9fa25uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7bc698d1u, 0xf9e3u, 0x4460u, 0x9cded04248e9fa25uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IHostMemoryManagerImpl).CreateMalloc(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: UInt, a3: UInt, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IHostMemoryManagerImpl).VirtualAlloc(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: UInt -> implemented(self) { (it as IHostMemoryManagerImpl).VirtualFree(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as IHostMemoryManagerImpl).VirtualQuery(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IHostMemoryManagerImpl).VirtualProtect(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IHostMemoryManagerImpl).GetMemoryLoad(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHostMemoryManagerImpl).RegisterMemoryNotificationCallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong -> implemented(self) { (it as IHostMemoryManagerImpl).NeedsVirtualAddressSpace(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong -> implemented(self) { (it as IHostMemoryManagerImpl).AcquiredVirtualAddressSpace(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHostMemoryManagerImpl).ReleasedVirtualAddressSpace(a0) } },
            ))
        }
    }
}

private fun abiIHostPolicyManager_3(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIHostPolicyManager_4(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIHostPolicyManager_5(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

open class IHostPolicyManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnDefaultAction(operation0: Int, action: Int): Int = checkHresult(abiIHostPolicyManager_3(ptr, operation0, action))
    fun OnTimeout(operation0: Int, action: Int): Int = checkHresult(abiIHostPolicyManager_4(ptr, operation0, action))
    fun OnFailure(failure: Int, action: Int): Int = checkHresult(abiIHostPolicyManager_5(ptr, failure, action))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7ae49844u, 0xb1e3u, 0x4683u, 0xba7c1e8212ea3b79uL)
    }
}

interface IHostPolicyManagerImpl {
    fun OnDefaultAction(operation0: Int, action: Int): Int
    fun OnTimeout(operation0: Int, action: Int): Int
    fun OnFailure(failure: Int, action: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7ae49844u, 0xb1e3u, 0x4683u, 0xba7c1e8212ea3b79uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7ae49844u, 0xb1e3u, 0x4683u, 0xba7c1e8212ea3b79uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IHostPolicyManagerImpl).OnDefaultAction(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IHostPolicyManagerImpl).OnTimeout(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IHostPolicyManagerImpl).OnFailure(a0, a1) } },
            ))
        }
    }
}

private fun abiIHostSecurityContext_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IHostSecurityContext(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Capture(ppClonedContext: CPointer<*>?): Int = checkHresult(abiIHostSecurityContext_3(ptr, ppClonedContext))
    fun Capture(ppClonedContext: CValuesRef<*>?): Int = memScoped { Capture(ppClonedContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e573ce4u, 0x343u, 0x4423u, 0x98d76318348a1d3cuL)
    }
}

interface IHostSecurityContextImpl {
    fun Capture(ppClonedContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e573ce4u, 0x343u, 0x4423u, 0x98d76318348a1d3cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7e573ce4u, 0x343u, 0x4423u, 0x98d76318348a1d3cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHostSecurityContextImpl).Capture(a0) } },
            ))
        }
    }
}

private fun abiIHostSecurityManager_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHostSecurityManager_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIHostSecurityManager_5(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2))

private fun abiIHostSecurityManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHostSecurityManager_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIHostSecurityManager_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IHostSecurityManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ImpersonateLoggedOnUser(hToken: CPointer<*>?): Int = checkHresult(abiIHostSecurityManager_3(ptr, hToken))
    fun ImpersonateLoggedOnUser(hToken: CValuesRef<*>?): Int = memScoped { ImpersonateLoggedOnUser(hToken?.getPointer(this)) }
    fun RevertToSelf(): Int = checkHresult(abiIHostSecurityManager_4(ptr))
    fun OpenThreadToken(dwDesiredAccess: UInt, bOpenAsSelf: Int, phThreadToken: CPointer<*>?): Int = checkHresult(abiIHostSecurityManager_5(ptr, dwDesiredAccess, bOpenAsSelf, phThreadToken))
    fun OpenThreadToken(dwDesiredAccess: UInt, bOpenAsSelf: Int, phThreadToken: CValuesRef<*>?): Int = memScoped { OpenThreadToken(dwDesiredAccess, bOpenAsSelf, phThreadToken?.getPointer(this)) }
    fun SetThreadToken(hToken: CPointer<*>?): Int = checkHresult(abiIHostSecurityManager_6(ptr, hToken))
    fun SetThreadToken(hToken: CValuesRef<*>?): Int = memScoped { SetThreadToken(hToken?.getPointer(this)) }
    fun GetSecurityContext(eContextType: Int, ppSecurityContext: CPointer<*>?): Int = checkHresult(abiIHostSecurityManager_7(ptr, eContextType, ppSecurityContext))
    fun GetSecurityContext(eContextType: Int, ppSecurityContext: CValuesRef<*>?): Int = memScoped { GetSecurityContext(eContextType, ppSecurityContext?.getPointer(this)) }
    fun SetSecurityContext(eContextType: Int, pSecurityContext: CPointer<*>?): Int = checkHresult(abiIHostSecurityManager_8(ptr, eContextType, pSecurityContext))
    fun SetSecurityContext(eContextType: Int, pSecurityContext: CValuesRef<*>?): Int = memScoped { SetSecurityContext(eContextType, pSecurityContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75ad2468u, 0xa349u, 0x4d02u, 0xa76476a68aee0c4fuL)
    }
}

interface IHostSecurityManagerImpl {
    fun ImpersonateLoggedOnUser(hToken: COpaquePointer?): Int
    fun RevertToSelf(): Int
    fun OpenThreadToken(dwDesiredAccess: UInt, bOpenAsSelf: Int, phThreadToken: COpaquePointer?): Int
    fun SetThreadToken(hToken: COpaquePointer?): Int
    fun GetSecurityContext(eContextType: Int, ppSecurityContext: COpaquePointer?): Int
    fun SetSecurityContext(eContextType: Int, pSecurityContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75ad2468u, 0xa349u, 0x4d02u, 0xa76476a68aee0c4fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x75ad2468u, 0xa349u, 0x4d02u, 0xa76476a68aee0c4fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHostSecurityManagerImpl).ImpersonateLoggedOnUser(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IHostSecurityManagerImpl).RevertToSelf() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IHostSecurityManagerImpl).OpenThreadToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHostSecurityManagerImpl).SetThreadToken(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IHostSecurityManagerImpl).GetSecurityContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IHostSecurityManagerImpl).SetSecurityContext(a0, a1) } },
            ))
        }
    }
}

private fun abiIHostSemaphore_3(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIHostSemaphore_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IHostSemaphore(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Wait(dwMilliseconds: UInt, option: UInt): Int = checkHresult(abiIHostSemaphore_3(ptr, dwMilliseconds, option))
    fun ReleaseSemaphore(lReleaseCount: Int, lpPreviousCount: CPointer<*>?): Int = checkHresult(abiIHostSemaphore_4(ptr, lReleaseCount, lpPreviousCount))
    fun ReleaseSemaphore(lReleaseCount: Int, lpPreviousCount: CValuesRef<*>?): Int = memScoped { ReleaseSemaphore(lReleaseCount, lpPreviousCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x855efd47u, 0xcc09u, 0x463au, 0xa97d16acab882661uL)
    }
}

interface IHostSemaphoreImpl {
    fun Wait(dwMilliseconds: UInt, option: UInt): Int
    fun ReleaseSemaphore(lReleaseCount: Int, lpPreviousCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x855efd47u, 0xcc09u, 0x463au, 0xa97d16acab882661uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x855efd47u, 0xcc09u, 0x463au, 0xa97d16acab882661uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IHostSemaphoreImpl).Wait(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IHostSemaphoreImpl).ReleaseSemaphore(a0, a1) } },
            ))
        }
    }
}

private fun abiIHostSyncManager_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHostSyncManager_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHostSyncManager_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIHostSyncManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHostSyncManager_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIHostSyncManager_8(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIHostSyncManager_9(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIHostSyncManager_10(self: COpaquePointer?, a0: Int, a1: ULong, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, a1.toLong(), address(a2))

private fun abiIHostSyncManager_11(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

open class IHostSyncManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetCLRSyncManager(pManager: CPointer<*>?): Int = checkHresult(abiIHostSyncManager_3(ptr, pManager))
    fun SetCLRSyncManager(pManager: CValuesRef<*>?): Int = memScoped { SetCLRSyncManager(pManager?.getPointer(this)) }
    fun CreateCrst(ppCrst: CPointer<*>?): Int = checkHresult(abiIHostSyncManager_4(ptr, ppCrst))
    fun CreateCrst(ppCrst: CValuesRef<*>?): Int = memScoped { CreateCrst(ppCrst?.getPointer(this)) }
    fun CreateCrstWithSpinCount(dwSpinCount: UInt, ppCrst: CPointer<*>?): Int = checkHresult(abiIHostSyncManager_5(ptr, dwSpinCount, ppCrst))
    fun CreateCrstWithSpinCount(dwSpinCount: UInt, ppCrst: CValuesRef<*>?): Int = memScoped { CreateCrstWithSpinCount(dwSpinCount, ppCrst?.getPointer(this)) }
    fun CreateAutoEvent(ppEvent: CPointer<*>?): Int = checkHresult(abiIHostSyncManager_6(ptr, ppEvent))
    fun CreateAutoEvent(ppEvent: CValuesRef<*>?): Int = memScoped { CreateAutoEvent(ppEvent?.getPointer(this)) }
    fun CreateManualEvent(bInitialState: Int, ppEvent: CPointer<*>?): Int = checkHresult(abiIHostSyncManager_7(ptr, bInitialState, ppEvent))
    fun CreateManualEvent(bInitialState: Int, ppEvent: CValuesRef<*>?): Int = memScoped { CreateManualEvent(bInitialState, ppEvent?.getPointer(this)) }
    fun CreateMonitorEvent(Cookie: ULong, ppEvent: CPointer<*>?): Int = checkHresult(abiIHostSyncManager_8(ptr, Cookie, ppEvent))
    fun CreateMonitorEvent(Cookie: ULong, ppEvent: CValuesRef<*>?): Int = memScoped { CreateMonitorEvent(Cookie, ppEvent?.getPointer(this)) }
    fun CreateRWLockWriterEvent(Cookie: ULong, ppEvent: CPointer<*>?): Int = checkHresult(abiIHostSyncManager_9(ptr, Cookie, ppEvent))
    fun CreateRWLockWriterEvent(Cookie: ULong, ppEvent: CValuesRef<*>?): Int = memScoped { CreateRWLockWriterEvent(Cookie, ppEvent?.getPointer(this)) }
    fun CreateRWLockReaderEvent(bInitialState: Int, Cookie: ULong, ppEvent: CPointer<*>?): Int = checkHresult(abiIHostSyncManager_10(ptr, bInitialState, Cookie, ppEvent))
    fun CreateRWLockReaderEvent(bInitialState: Int, Cookie: ULong, ppEvent: CValuesRef<*>?): Int = memScoped { CreateRWLockReaderEvent(bInitialState, Cookie, ppEvent?.getPointer(this)) }
    fun CreateSemaphoreA(dwInitial: UInt, dwMax: UInt, ppSemaphore: CPointer<*>?): Int = checkHresult(abiIHostSyncManager_11(ptr, dwInitial, dwMax, ppSemaphore))
    fun CreateSemaphoreA(dwInitial: UInt, dwMax: UInt, ppSemaphore: CValuesRef<*>?): Int = memScoped { CreateSemaphoreA(dwInitial, dwMax, ppSemaphore?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x234330c7u, 0x5f10u, 0x4f20u, 0x96155122dab7a0acuL)
    }
}

interface IHostSyncManagerImpl {
    fun SetCLRSyncManager(pManager: COpaquePointer?): Int
    fun CreateCrst(ppCrst: COpaquePointer?): Int
    fun CreateCrstWithSpinCount(dwSpinCount: UInt, ppCrst: COpaquePointer?): Int
    fun CreateAutoEvent(ppEvent: COpaquePointer?): Int
    fun CreateManualEvent(bInitialState: Int, ppEvent: COpaquePointer?): Int
    fun CreateMonitorEvent(Cookie: ULong, ppEvent: COpaquePointer?): Int
    fun CreateRWLockWriterEvent(Cookie: ULong, ppEvent: COpaquePointer?): Int
    fun CreateRWLockReaderEvent(bInitialState: Int, Cookie: ULong, ppEvent: COpaquePointer?): Int
    fun CreateSemaphoreA(dwInitial: UInt, dwMax: UInt, ppSemaphore: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x234330c7u, 0x5f10u, 0x4f20u, 0x96155122dab7a0acuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x234330c7u, 0x5f10u, 0x4f20u, 0x96155122dab7a0acuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHostSyncManagerImpl).SetCLRSyncManager(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHostSyncManagerImpl).CreateCrst(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IHostSyncManagerImpl).CreateCrstWithSpinCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHostSyncManagerImpl).CreateAutoEvent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IHostSyncManagerImpl).CreateManualEvent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as IHostSyncManagerImpl).CreateMonitorEvent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as IHostSyncManagerImpl).CreateRWLockWriterEvent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as IHostSyncManagerImpl).CreateRWLockReaderEvent(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IHostSyncManagerImpl).CreateSemaphoreA(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIHostTask_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIHostTask_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIHostTask_5(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIHostTask_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIHostTask_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHostTask_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IHostTask(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Start(): Int = checkHresult(abiIHostTask_3(ptr))
    fun Alert(): Int = checkHresult(abiIHostTask_4(ptr))
    fun Join(dwMilliseconds: UInt, option: UInt): Int = checkHresult(abiIHostTask_5(ptr, dwMilliseconds, option))
    fun SetPriority(newPriority: Int): Int = checkHresult(abiIHostTask_6(ptr, newPriority))
    fun GetPriority(pPriority: CPointer<*>?): Int = checkHresult(abiIHostTask_7(ptr, pPriority))
    fun GetPriority(pPriority: CValuesRef<*>?): Int = memScoped { GetPriority(pPriority?.getPointer(this)) }
    fun SetCLRTask(pCLRTask: CPointer<*>?): Int = checkHresult(abiIHostTask_8(ptr, pCLRTask))
    fun SetCLRTask(pCLRTask: CValuesRef<*>?): Int = memScoped { SetCLRTask(pCLRTask?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2275828u, 0xc4b1u, 0x4b55u, 0x82c992135f74df1auL)
    }
}

interface IHostTaskImpl {
    fun Start(): Int
    fun Alert(): Int
    fun Join(dwMilliseconds: UInt, option: UInt): Int
    fun SetPriority(newPriority: Int): Int
    fun GetPriority(pPriority: COpaquePointer?): Int
    fun SetCLRTask(pCLRTask: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2275828u, 0xc4b1u, 0x4b55u, 0x82c992135f74df1auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc2275828u, 0xc4b1u, 0x4b55u, 0x82c992135f74df1auL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IHostTaskImpl).Start() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IHostTaskImpl).Alert() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IHostTaskImpl).Join(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IHostTaskImpl).SetPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHostTaskImpl).GetPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHostTaskImpl).SetCLRTask(a0) } },
            ))
        }
    }
}

private fun abiIHostTaskManager_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHostTaskManager_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIHostTaskManager_5(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIHostTaskManager_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHostTaskManager_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHostTaskManager_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHostTaskManager_9(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIHostTaskManager_10(self: COpaquePointer?, a0: ULong): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIHostTaskManager_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIHostTaskManager_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIHostTaskManager_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIHostTaskManager_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIHostTaskManager_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIHostTaskManager_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIHostTaskManager_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIHostTaskManager_18(self: COpaquePointer?, a0: UInt): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHostTaskManager_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHostTaskManager_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IHostTaskManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCurrentTask(pTask: CPointer<*>?): Int = checkHresult(abiIHostTaskManager_3(ptr, pTask))
    fun GetCurrentTask(pTask: CValuesRef<*>?): Int = memScoped { GetCurrentTask(pTask?.getPointer(this)) }
    fun CreateTask(dwStackSize: UInt, pStartAddress: CPointer<*>?, pParameter: CPointer<*>?, ppTask: CPointer<*>?): Int = checkHresult(abiIHostTaskManager_4(ptr, dwStackSize, pStartAddress, pParameter, ppTask))
    fun CreateTask(dwStackSize: UInt, pStartAddress: CValuesRef<*>?, pParameter: CValuesRef<*>?, ppTask: CValuesRef<*>?): Int = memScoped { CreateTask(dwStackSize, pStartAddress?.getPointer(this), pParameter?.getPointer(this), ppTask?.getPointer(this)) }
    fun Sleep(dwMilliseconds: UInt, option: UInt): Int = checkHresult(abiIHostTaskManager_5(ptr, dwMilliseconds, option))
    fun SwitchToTask(option: UInt): Int = checkHresult(abiIHostTaskManager_6(ptr, option))
    fun SetUILocale(lcid: UInt): Int = checkHresult(abiIHostTaskManager_7(ptr, lcid))
    fun SetLocale(lcid: UInt): Int = checkHresult(abiIHostTaskManager_8(ptr, lcid))
    fun CallNeedsHostHook(target: ULong, pbCallNeedsHostHook: CPointer<*>?): Int = checkHresult(abiIHostTaskManager_9(ptr, target, pbCallNeedsHostHook))
    fun CallNeedsHostHook(target: ULong, pbCallNeedsHostHook: CValuesRef<*>?): Int = memScoped { CallNeedsHostHook(target, pbCallNeedsHostHook?.getPointer(this)) }
    fun LeaveRuntime(target: ULong): Int = checkHresult(abiIHostTaskManager_10(ptr, target))
    fun EnterRuntime(): Int = checkHresult(abiIHostTaskManager_11(ptr))
    fun ReverseLeaveRuntime(): Int = checkHresult(abiIHostTaskManager_12(ptr))
    fun ReverseEnterRuntime(): Int = checkHresult(abiIHostTaskManager_13(ptr))
    fun BeginDelayAbort(): Int = checkHresult(abiIHostTaskManager_14(ptr))
    fun EndDelayAbort(): Int = checkHresult(abiIHostTaskManager_15(ptr))
    fun BeginThreadAffinity(): Int = checkHresult(abiIHostTaskManager_16(ptr))
    fun EndThreadAffinity(): Int = checkHresult(abiIHostTaskManager_17(ptr))
    fun SetStackGuarantee(guarantee: UInt): Int = checkHresult(abiIHostTaskManager_18(ptr, guarantee))
    fun GetStackGuarantee(pGuarantee: CPointer<*>?): Int = checkHresult(abiIHostTaskManager_19(ptr, pGuarantee))
    fun GetStackGuarantee(pGuarantee: CValuesRef<*>?): Int = memScoped { GetStackGuarantee(pGuarantee?.getPointer(this)) }
    fun SetCLRTaskManager(ppManager: CPointer<*>?): Int = checkHresult(abiIHostTaskManager_20(ptr, ppManager))
    fun SetCLRTaskManager(ppManager: CValuesRef<*>?): Int = memScoped { SetCLRTaskManager(ppManager?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x997ff24cu, 0x43b7u, 0x4352u, 0x86670dc04fafd354uL)
    }
}

interface IHostTaskManagerImpl {
    fun GetCurrentTask(pTask: COpaquePointer?): Int
    fun CreateTask(dwStackSize: UInt, pStartAddress: COpaquePointer?, pParameter: COpaquePointer?, ppTask: COpaquePointer?): Int
    fun Sleep(dwMilliseconds: UInt, option: UInt): Int
    fun SwitchToTask(option: UInt): Int
    fun SetUILocale(lcid: UInt): Int
    fun SetLocale(lcid: UInt): Int
    fun CallNeedsHostHook(target: ULong, pbCallNeedsHostHook: COpaquePointer?): Int
    fun LeaveRuntime(target: ULong): Int
    fun EnterRuntime(): Int
    fun ReverseLeaveRuntime(): Int
    fun ReverseEnterRuntime(): Int
    fun BeginDelayAbort(): Int
    fun EndDelayAbort(): Int
    fun BeginThreadAffinity(): Int
    fun EndThreadAffinity(): Int
    fun SetStackGuarantee(guarantee: UInt): Int
    fun GetStackGuarantee(pGuarantee: COpaquePointer?): Int
    fun SetCLRTaskManager(ppManager: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x997ff24cu, 0x43b7u, 0x4352u, 0x86670dc04fafd354uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x997ff24cu, 0x43b7u, 0x4352u, 0x86670dc04fafd354uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHostTaskManagerImpl).GetCurrentTask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IHostTaskManagerImpl).CreateTask(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IHostTaskManagerImpl).Sleep(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IHostTaskManagerImpl).SwitchToTask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IHostTaskManagerImpl).SetUILocale(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IHostTaskManagerImpl).SetLocale(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as IHostTaskManagerImpl).CallNeedsHostHook(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IHostTaskManagerImpl).LeaveRuntime(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IHostTaskManagerImpl).EnterRuntime() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IHostTaskManagerImpl).ReverseLeaveRuntime() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IHostTaskManagerImpl).ReverseEnterRuntime() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IHostTaskManagerImpl).BeginDelayAbort() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IHostTaskManagerImpl).EndDelayAbort() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IHostTaskManagerImpl).BeginThreadAffinity() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IHostTaskManagerImpl).EndThreadAffinity() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IHostTaskManagerImpl).SetStackGuarantee(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHostTaskManagerImpl).GetStackGuarantee(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHostTaskManagerImpl).SetCLRTaskManager(a0) } },
            ))
        }
    }
}

private fun abiIHostThreadpoolManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIHostThreadpoolManager_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHostThreadpoolManager_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHostThreadpoolManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHostThreadpoolManager_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHostThreadpoolManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IHostThreadpoolManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QueueUserWorkItem(Function: CPointer<*>?, Context: CPointer<*>?, Flags: UInt): Int = checkHresult(abiIHostThreadpoolManager_3(ptr, Function, Context, Flags))
    fun QueueUserWorkItem(Function: CValuesRef<*>?, Context: CValuesRef<*>?, Flags: UInt): Int = memScoped { QueueUserWorkItem(Function?.getPointer(this), Context?.getPointer(this), Flags) }
    fun SetMaxThreads(dwMaxWorkerThreads: UInt): Int = checkHresult(abiIHostThreadpoolManager_4(ptr, dwMaxWorkerThreads))
    fun GetMaxThreads(pdwMaxWorkerThreads: CPointer<*>?): Int = checkHresult(abiIHostThreadpoolManager_5(ptr, pdwMaxWorkerThreads))
    fun GetMaxThreads(pdwMaxWorkerThreads: CValuesRef<*>?): Int = memScoped { GetMaxThreads(pdwMaxWorkerThreads?.getPointer(this)) }
    fun GetAvailableThreads(pdwAvailableWorkerThreads: CPointer<*>?): Int = checkHresult(abiIHostThreadpoolManager_6(ptr, pdwAvailableWorkerThreads))
    fun GetAvailableThreads(pdwAvailableWorkerThreads: CValuesRef<*>?): Int = memScoped { GetAvailableThreads(pdwAvailableWorkerThreads?.getPointer(this)) }
    fun SetMinThreads(dwMinIOCompletionThreads: UInt): Int = checkHresult(abiIHostThreadpoolManager_7(ptr, dwMinIOCompletionThreads))
    fun GetMinThreads(pdwMinIOCompletionThreads: CPointer<*>?): Int = checkHresult(abiIHostThreadpoolManager_8(ptr, pdwMinIOCompletionThreads))
    fun GetMinThreads(pdwMinIOCompletionThreads: CValuesRef<*>?): Int = memScoped { GetMinThreads(pdwMinIOCompletionThreads?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x983d50e2u, 0xcb15u, 0x466bu, 0x80fc845dc6e8c5fduL)
    }
}

interface IHostThreadpoolManagerImpl {
    fun QueueUserWorkItem(Function: COpaquePointer?, Context: COpaquePointer?, Flags: UInt): Int
    fun SetMaxThreads(dwMaxWorkerThreads: UInt): Int
    fun GetMaxThreads(pdwMaxWorkerThreads: COpaquePointer?): Int
    fun GetAvailableThreads(pdwAvailableWorkerThreads: COpaquePointer?): Int
    fun SetMinThreads(dwMinIOCompletionThreads: UInt): Int
    fun GetMinThreads(pdwMinIOCompletionThreads: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x983d50e2u, 0xcb15u, 0x466bu, 0x80fc845dc6e8c5fduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x983d50e2u, 0xcb15u, 0x466bu, 0x80fc845dc6e8c5fduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IHostThreadpoolManagerImpl).QueueUserWorkItem(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IHostThreadpoolManagerImpl).SetMaxThreads(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHostThreadpoolManagerImpl).GetMaxThreads(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHostThreadpoolManagerImpl).GetAvailableThreads(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IHostThreadpoolManagerImpl).SetMinThreads(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHostThreadpoolManagerImpl).GetMinThreads(a0) } },
            ))
        }
    }
}

private fun abiIManagedObject_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManagedObject_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IManagedObject(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSerializedBuffer(pBSTR: CPointer<*>?): Int = checkHresult(abiIManagedObject_3(ptr, pBSTR))
    fun GetSerializedBuffer(pBSTR: CValuesRef<*>?): Int = memScoped { GetSerializedBuffer(pBSTR?.getPointer(this)) }
    fun GetObjectIdentity(pBSTRGUID: CPointer<*>?, AppDomainID: CPointer<*>?, pCCW: CPointer<*>?): Int = checkHresult(abiIManagedObject_4(ptr, pBSTRGUID, AppDomainID, pCCW))
    fun GetObjectIdentity(pBSTRGUID: CValuesRef<*>?, AppDomainID: CValuesRef<*>?, pCCW: CValuesRef<*>?): Int = memScoped { GetObjectIdentity(pBSTRGUID?.getPointer(this), AppDomainID?.getPointer(this), pCCW?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc3fcc19eu, 0xa970u, 0x11d2u, 0x8b5a00a0c9b7c9c4uL)
    }
}

interface IManagedObjectImpl {
    fun GetSerializedBuffer(pBSTR: COpaquePointer?): Int
    fun GetObjectIdentity(pBSTRGUID: COpaquePointer?, AppDomainID: COpaquePointer?, pCCW: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc3fcc19eu, 0xa970u, 0x11d2u, 0x8b5a00a0c9b7c9c4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc3fcc19eu, 0xa970u, 0x11d2u, 0x8b5a00a0c9b7c9c4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IManagedObjectImpl).GetSerializedBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IManagedObjectImpl).GetObjectIdentity(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIObjectHandle_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IObjectHandle(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Unwrap(ppv: CPointer<*>?): Int = checkHresult(abiIObjectHandle_3(ptr, ppv))
    fun Unwrap(ppv: CValuesRef<*>?): Int = memScoped { Unwrap(ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc460e2b4u, 0xe199u, 0x412au, 0x845684dc3e4838c3uL)
    }
}

interface IObjectHandleImpl {
    fun Unwrap(ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc460e2b4u, 0xe199u, 0x412au, 0x845684dc3e4838c3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc460e2b4u, 0xe199u, 0x412au, 0x845684dc3e4838c3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IObjectHandleImpl).Unwrap(a0) } },
            ))
        }
    }
}

private fun abiITypeName_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypeName_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiITypeName_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypeName_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiITypeName_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypeName_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiITypeName_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITypeName(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetNameCount(pCount: CPointer<*>?): Int = checkHresult(abiITypeName_3(ptr, pCount))
    fun GetNameCount(pCount: CValuesRef<*>?): Int = memScoped { GetNameCount(pCount?.getPointer(this)) }
    fun GetNames(count: UInt, rgbszNames: CPointer<*>?, pCount: CPointer<*>?): Int = checkHresult(abiITypeName_4(ptr, count, rgbszNames, pCount))
    fun GetNames(count: UInt, rgbszNames: CValuesRef<*>?, pCount: CValuesRef<*>?): Int = memScoped { GetNames(count, rgbszNames?.getPointer(this), pCount?.getPointer(this)) }
    fun GetTypeArgumentCount(pCount: CPointer<*>?): Int = checkHresult(abiITypeName_5(ptr, pCount))
    fun GetTypeArgumentCount(pCount: CValuesRef<*>?): Int = memScoped { GetTypeArgumentCount(pCount?.getPointer(this)) }
    fun GetTypeArguments(count: UInt, rgpArguments: CPointer<*>?, pCount: CPointer<*>?): Int = checkHresult(abiITypeName_6(ptr, count, rgpArguments, pCount))
    fun GetTypeArguments(count: UInt, rgpArguments: CValuesRef<*>?, pCount: CValuesRef<*>?): Int = memScoped { GetTypeArguments(count, rgpArguments?.getPointer(this), pCount?.getPointer(this)) }
    fun GetModifierLength(pCount: CPointer<*>?): Int = checkHresult(abiITypeName_7(ptr, pCount))
    fun GetModifierLength(pCount: CValuesRef<*>?): Int = memScoped { GetModifierLength(pCount?.getPointer(this)) }
    fun GetModifiers(count: UInt, rgModifiers: CPointer<*>?, pCount: CPointer<*>?): Int = checkHresult(abiITypeName_8(ptr, count, rgModifiers, pCount))
    fun GetModifiers(count: UInt, rgModifiers: CValuesRef<*>?, pCount: CValuesRef<*>?): Int = memScoped { GetModifiers(count, rgModifiers?.getPointer(this), pCount?.getPointer(this)) }
    fun GetAssemblyName(rgbszAssemblyNames: CPointer<*>?): Int = checkHresult(abiITypeName_9(ptr, rgbszAssemblyNames))
    fun GetAssemblyName(rgbszAssemblyNames: CValuesRef<*>?): Int = memScoped { GetAssemblyName(rgbszAssemblyNames?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb81ff171u, 0x20f3u, 0x11d2u, 0x8dcc00a0c9b00522uL)
    }
}

interface ITypeNameImpl {
    fun GetNameCount(pCount: COpaquePointer?): Int
    fun GetNames(count: UInt, rgbszNames: COpaquePointer?, pCount: COpaquePointer?): Int
    fun GetTypeArgumentCount(pCount: COpaquePointer?): Int
    fun GetTypeArguments(count: UInt, rgpArguments: COpaquePointer?, pCount: COpaquePointer?): Int
    fun GetModifierLength(pCount: COpaquePointer?): Int
    fun GetModifiers(count: UInt, rgModifiers: COpaquePointer?, pCount: COpaquePointer?): Int
    fun GetAssemblyName(rgbszAssemblyNames: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb81ff171u, 0x20f3u, 0x11d2u, 0x8dcc00a0c9b00522uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb81ff171u, 0x20f3u, 0x11d2u, 0x8dcc00a0c9b00522uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITypeNameImpl).GetNameCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITypeNameImpl).GetNames(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITypeNameImpl).GetTypeArgumentCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITypeNameImpl).GetTypeArguments(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITypeNameImpl).GetModifierLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITypeNameImpl).GetModifiers(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITypeNameImpl).GetAssemblyName(a0) } },
            ))
        }
    }
}

private fun abiITypeNameBuilder_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITypeNameBuilder_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITypeNameBuilder_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITypeNameBuilder_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITypeNameBuilder_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypeNameBuilder_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITypeNameBuilder_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITypeNameBuilder_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITypeNameBuilder_11(self: COpaquePointer?, a0: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITypeNameBuilder_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypeNameBuilder_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypeNameBuilder_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ITypeNameBuilder(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OpenGenericArguments(): Int = checkHresult(abiITypeNameBuilder_3(ptr))
    fun CloseGenericArguments(): Int = checkHresult(abiITypeNameBuilder_4(ptr))
    fun OpenGenericArgument(): Int = checkHresult(abiITypeNameBuilder_5(ptr))
    fun CloseGenericArgument(): Int = checkHresult(abiITypeNameBuilder_6(ptr))
    fun AddName(szName: CPointer<*>?): Int = checkHresult(abiITypeNameBuilder_7(ptr, szName))
    fun AddName(szName: CValuesRef<*>?): Int = memScoped { AddName(szName?.getPointer(this)) }
    fun AddPointer(): Int = checkHresult(abiITypeNameBuilder_8(ptr))
    fun AddByRef(): Int = checkHresult(abiITypeNameBuilder_9(ptr))
    fun AddSzArray(): Int = checkHresult(abiITypeNameBuilder_10(ptr))
    fun AddArray(rank: UInt): Int = checkHresult(abiITypeNameBuilder_11(ptr, rank))
    fun AddAssemblySpec(szAssemblySpec: CPointer<*>?): Int = checkHresult(abiITypeNameBuilder_12(ptr, szAssemblySpec))
    fun AddAssemblySpec(szAssemblySpec: CValuesRef<*>?): Int = memScoped { AddAssemblySpec(szAssemblySpec?.getPointer(this)) }
    fun ToString(pszStringRepresentation: CPointer<*>?): Int = checkHresult(abiITypeNameBuilder_13(ptr, pszStringRepresentation))
    fun ToString(pszStringRepresentation: CValuesRef<*>?): Int = memScoped { ToString(pszStringRepresentation?.getPointer(this)) }
    fun Clear(): Int = checkHresult(abiITypeNameBuilder_14(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb81ff171u, 0x20f3u, 0x11d2u, 0x8dcc00a0c9b00523uL)
    }
}

interface ITypeNameBuilderImpl {
    fun OpenGenericArguments(): Int
    fun CloseGenericArguments(): Int
    fun OpenGenericArgument(): Int
    fun CloseGenericArgument(): Int
    fun AddName(szName: COpaquePointer?): Int
    fun AddPointer(): Int
    fun AddByRef(): Int
    fun AddSzArray(): Int
    fun AddArray(rank: UInt): Int
    fun AddAssemblySpec(szAssemblySpec: COpaquePointer?): Int
    fun ToString(pszStringRepresentation: COpaquePointer?): Int
    fun Clear(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb81ff171u, 0x20f3u, 0x11d2u, 0x8dcc00a0c9b00523uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb81ff171u, 0x20f3u, 0x11d2u, 0x8dcc00a0c9b00523uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITypeNameBuilderImpl).OpenGenericArguments() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITypeNameBuilderImpl).CloseGenericArguments() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITypeNameBuilderImpl).OpenGenericArgument() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITypeNameBuilderImpl).CloseGenericArgument() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITypeNameBuilderImpl).AddName(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITypeNameBuilderImpl).AddPointer() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITypeNameBuilderImpl).AddByRef() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITypeNameBuilderImpl).AddSzArray() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITypeNameBuilderImpl).AddArray(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITypeNameBuilderImpl).AddAssemblySpec(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITypeNameBuilderImpl).ToString(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITypeNameBuilderImpl).Clear() } },
            ))
        }
    }
}

private fun abiITypeNameFactory_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITypeNameFactory_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITypeNameFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ParseTypeName(szName: CPointer<*>?, pError: CPointer<*>?, ppTypeName: CPointer<*>?): Int = checkHresult(abiITypeNameFactory_3(ptr, szName, pError, ppTypeName))
    fun ParseTypeName(szName: CValuesRef<*>?, pError: CValuesRef<*>?, ppTypeName: CValuesRef<*>?): Int = memScoped { ParseTypeName(szName?.getPointer(this), pError?.getPointer(this), ppTypeName?.getPointer(this)) }
    fun GetTypeNameBuilder(ppTypeBuilder: CPointer<*>?): Int = checkHresult(abiITypeNameFactory_4(ptr, ppTypeBuilder))
    fun GetTypeNameBuilder(ppTypeBuilder: CValuesRef<*>?): Int = memScoped { GetTypeNameBuilder(ppTypeBuilder?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb81ff171u, 0x20f3u, 0x11d2u, 0x8dcc00a0c9b00521uL)
    }
}

interface ITypeNameFactoryImpl {
    fun ParseTypeName(szName: COpaquePointer?, pError: COpaquePointer?, ppTypeName: COpaquePointer?): Int
    fun GetTypeNameBuilder(ppTypeBuilder: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb81ff171u, 0x20f3u, 0x11d2u, 0x8dcc00a0c9b00521uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb81ff171u, 0x20f3u, 0x11d2u, 0x8dcc00a0c9b00521uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITypeNameFactoryImpl).ParseTypeName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITypeNameFactoryImpl).GetTypeNameBuilder(a0) } },
            ))
        }
    }
}

typealias MALLOC_TYPE = Int

const val MALLOC_THREADSAFE: Int = 1

const val MALLOC_EXECUTABLE: Int = 2

class MDAInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var lpMDACaption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lpMDAMessage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpStackTrace: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias METAHOST_CONFIG_FLAGS = Int

const val METAHOST_CONFIG_FLAGS_LEGACY_V2_ACTIVATION_POLICY_UNSET: Int = 0

const val METAHOST_CONFIG_FLAGS_LEGACY_V2_ACTIVATION_POLICY_TRUE: Int = 1

const val METAHOST_CONFIG_FLAGS_LEGACY_V2_ACTIVATION_POLICY_FALSE: Int = 2

const val METAHOST_CONFIG_FLAGS_LEGACY_V2_ACTIVATION_POLICY_MASK: Int = 3

typealias METAHOST_POLICY_FLAGS = Int

const val METAHOST_POLICY_HIGHCOMPAT: Int = 0

const val METAHOST_POLICY_APPLY_UPGRADE_POLICY: Int = 8

const val METAHOST_POLICY_EMULATE_EXE_LAUNCH: Int = 16

const val METAHOST_POLICY_SHOW_ERROR_DIALOG: Int = 32

const val METAHOST_POLICY_USE_PROCESS_IMAGE_PATH: Int = 64

const val METAHOST_POLICY_ENSURE_SKU_SUPPORTED: Int = 128

const val METAHOST_POLICY_IGNORE_ERROR_MODE: Int = 4096

class ModuleBindInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwAppDomainId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpAssemblyIdentity: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpModuleName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias RUNTIME_INFO_FLAGS = Int

const val RUNTIME_INFO_UPGRADE_VERSION: Int = 1

const val RUNTIME_INFO_REQUEST_IA64: Int = 2

const val RUNTIME_INFO_REQUEST_AMD64: Int = 4

const val RUNTIME_INFO_REQUEST_X86: Int = 8

const val RUNTIME_INFO_DONT_RETURN_DIRECTORY: Int = 16

const val RUNTIME_INFO_DONT_RETURN_VERSION: Int = 32

const val RUNTIME_INFO_DONT_SHOW_ERROR_DIALOG: Int = 64

const val RUNTIME_INFO_IGNORE_ERROR_MODE: Int = 4096

const val RUNTIME_INFO_REQUEST_ARM64: Int = 8192

typealias STARTUP_FLAGS = Int

const val STARTUP_CONCURRENT_GC: Int = 1

const val STARTUP_LOADER_OPTIMIZATION_MASK: Int = 6

const val STARTUP_LOADER_OPTIMIZATION_SINGLE_DOMAIN: Int = 2

const val STARTUP_LOADER_OPTIMIZATION_MULTI_DOMAIN: Int = 4

const val STARTUP_LOADER_OPTIMIZATION_MULTI_DOMAIN_HOST: Int = 6

const val STARTUP_LOADER_SAFEMODE: Int = 16

const val STARTUP_LOADER_SETPREFERENCE: Int = 256

const val STARTUP_SERVER_GC: Int = 4096

const val STARTUP_HOARD_GC_VM: Int = 8192

const val STARTUP_SINGLE_VERSION_HOSTING_INTERFACE: Int = 16384

const val STARTUP_LEGACY_IMPERSONATION: Int = 65536

const val STARTUP_DISABLE_COMMITTHREADSTACK: Int = 131072

const val STARTUP_ALWAYSFLOW_IMPERSONATION: Int = 262144

const val STARTUP_TRIM_GC_COMMIT: Int = 524288

const val STARTUP_ETW: Int = 1048576

const val STARTUP_ARM: Int = 4194304

class StackOverflowInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var soType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var pExceptionInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias StackOverflowType = Int

const val SO_Managed: Int = 0

const val SO_ClrEngine: Int = 1

const val SO_Other: Int = 2

val TypeNameFactory: CValue<GUID> get() = guidOf(0xb81ff171u, 0x20f3u, 0x11d2u, 0x8dcc00a0c9b00525uL)

typealias WAIT_OPTION = Int

const val WAIT_MSGPUMP: Int = 1

const val WAIT_ALERTABLE: Int = 2

const val WAIT_NOTINDEADLOCK: Int = 4

