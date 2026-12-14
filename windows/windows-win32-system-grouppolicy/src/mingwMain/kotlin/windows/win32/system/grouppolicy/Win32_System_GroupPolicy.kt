@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.grouppolicy

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(32)

typealias APPSTATE = Int

const val ABSENT: Int = 0

const val ASSIGNED: Int = 1

const val PUBLISHED: Int = 2

const val GPM_USE_PDC: UInt = 0x0u

const val GPM_USE_ANYDC: UInt = 0x1u

const val GPM_DONOTUSE_W2KDC: UInt = 0x2u

const val GPM_DONOT_VALIDATEDC: UInt = 0x1u

const val GPM_MIGRATIONTABLE_ONLY: UInt = 0x1u

const val GPM_PROCESS_SECURITY: UInt = 0x2u

const val RSOP_NO_COMPUTER: UInt = 0x10000u

const val RSOP_NO_USER: UInt = 0x20000u

const val RSOP_PLANNING_ASSUME_SLOW_LINK: UInt = 0x1u

const val RSOP_PLANNING_ASSUME_LOOPBACK_MERGE: UInt = 0x2u

const val RSOP_PLANNING_ASSUME_LOOPBACK_REPLACE: UInt = 0x4u

const val RSOP_PLANNING_ASSUME_USER_WQLFILTER_TRUE: UInt = 0x8u

const val RSOP_PLANNING_ASSUME_COMP_WQLFILTER_TRUE: UInt = 0x10u

const val PI_NOUI: UInt = 0x1u

const val PI_APPLYPOLICY: UInt = 0x2u

const val PT_TEMPORARY: UInt = 0x1u

const val PT_ROAMING: UInt = 0x2u

const val PT_MANDATORY: UInt = 0x4u

const val PT_ROAMING_PREEXISTING: UInt = 0x8u

const val RP_FORCE: UInt = 0x1u

const val RP_SYNC: UInt = 0x2u

const val GPC_BLOCK_POLICY: UInt = 0x1u

const val GPO_FLAG_DISABLE: UInt = 0x1u

const val GPO_FLAG_FORCE: UInt = 0x2u

const val GPO_LIST_FLAG_MACHINE: UInt = 0x1u

const val GPO_LIST_FLAG_SITEONLY: UInt = 0x2u

const val GPO_LIST_FLAG_NO_WMIFILTERS: UInt = 0x4u

const val GPO_LIST_FLAG_NO_SECURITYFILTERS: UInt = 0x8u

const val GP_DLLNAME: String = "DllName"

const val GP_ENABLEASYNCHRONOUSPROCESSING: String = "EnableAsynchronousProcessing"

const val GP_MAXNOGPOLISTCHANGESINTERVAL: String = "MaxNoGPOListChangesInterval"

const val GP_NOBACKGROUNDPOLICY: String = "NoBackgroundPolicy"

const val GP_NOGPOLISTCHANGES: String = "NoGPOListChanges"

const val GP_NOMACHINEPOLICY: String = "NoMachinePolicy"

const val GP_NOSLOWLINK: String = "NoSlowLink"

const val GP_NOTIFYLINKTRANSITION: String = "NotifyLinkTransition"

const val GP_NOUSERPOLICY: String = "NoUserPolicy"

const val GP_PERUSERLOCALSETTINGS: String = "PerUserLocalSettings"

const val GP_PROCESSGROUPPOLICY: String = "ProcessGroupPolicy"

const val GP_REQUIRESSUCCESSFULREGISTRY: String = "RequiresSuccessfulRegistry"

const val GPO_INFO_FLAG_MACHINE: UInt = 0x1u

const val GPO_INFO_FLAG_BACKGROUND: UInt = 0x10u

const val GPO_INFO_FLAG_SLOWLINK: UInt = 0x20u

const val GPO_INFO_FLAG_VERBOSE: UInt = 0x40u

const val GPO_INFO_FLAG_NOCHANGES: UInt = 0x80u

const val GPO_INFO_FLAG_LINKTRANSITION: UInt = 0x100u

const val GPO_INFO_FLAG_LOGRSOP_TRANSITION: UInt = 0x200u

const val GPO_INFO_FLAG_FORCED_REFRESH: UInt = 0x400u

const val GPO_INFO_FLAG_SAFEMODE_BOOT: UInt = 0x800u

const val GPO_INFO_FLAG_ASYNC_FOREGROUND: UInt = 0x1000u

val REGISTRY_EXTENSION_GUID: CValue<GUID> get() = guidOf(0x35378eacu, 0x683fu, 0x11d2u, 0xa89a00c04fbbcfa2uL)

val GROUP_POLICY_TRIGGER_EVENT_PROVIDER_GUID: CValue<GUID> get() = guidOf(0xbd2f4252u, 0x5e1eu, 0x49fcu, 0x9a30f3978ad89ee2uL)

val MACHINE_POLICY_PRESENT_TRIGGER_GUID: CValue<GUID> get() = guidOf(0x659fcae6u, 0x5bdbu, 0x4da9u, 0xb1ffca2a178d46e0uL)

val USER_POLICY_PRESENT_TRIGGER_GUID: CValue<GUID> get() = guidOf(0x54fb46c8u, 0xf089u, 0x464cu, 0xb1fd59d1b62c3b50uL)

const val FLAG_NO_GPO_FILTER: UInt = 0x80000000u

const val FLAG_NO_CSE_INVOKE: UInt = 0x40000000u

const val FLAG_ASSUME_SLOW_LINK: UInt = 0x20000000u

const val FLAG_LOOPBACK_MERGE: UInt = 0x10000000u

const val FLAG_LOOPBACK_REPLACE: UInt = 0x8000000u

const val FLAG_ASSUME_USER_WQLFILTER_TRUE: UInt = 0x4000000u

const val FLAG_ASSUME_COMP_WQLFILTER_TRUE: UInt = 0x2000000u

const val FLAG_PLANNING_MODE: UInt = 0x1000000u

const val FLAG_NO_USER: UInt = 0x1u

const val FLAG_NO_COMPUTER: UInt = 0x2u

const val FLAG_FORCE_CREATENAMESPACE: UInt = 0x4u

const val RSOP_USER_ACCESS_DENIED: UInt = 0x1u

const val RSOP_COMPUTER_ACCESS_DENIED: UInt = 0x2u

const val RSOP_TEMPNAMESPACE_EXISTS: UInt = 0x4u

const val LOCALSTATE_ASSIGNED: UInt = 0x1u

const val LOCALSTATE_PUBLISHED: UInt = 0x2u

const val LOCALSTATE_UNINSTALL_UNMANAGED: UInt = 0x4u

const val LOCALSTATE_POLICYREMOVE_ORPHAN: UInt = 0x8u

const val LOCALSTATE_POLICYREMOVE_UNINSTALL: UInt = 0x10u

const val LOCALSTATE_ORPHANED: UInt = 0x20u

const val LOCALSTATE_UNINSTALLED: UInt = 0x40u

const val MANAGED_APPS_USERAPPLICATIONS: UInt = 0x1u

const val MANAGED_APPS_FROMCATEGORY: UInt = 0x2u

const val MANAGED_APPS_INFOLEVEL_DEFAULT: UInt = 0x10000u

const val MANAGED_APPTYPE_WINDOWSINSTALLER: UInt = 0x1u

const val MANAGED_APPTYPE_SETUPEXE: UInt = 0x2u

const val MANAGED_APPTYPE_UNSUPPORTED: UInt = 0x3u

val CLSID_GPESnapIn: CValue<GUID> get() = guidOf(0x8fc0b734u, 0xa0e1u, 0x11d1u, 0xa7d30000f87571e3uL)

val NODEID_Machine: CValue<GUID> get() = guidOf(0x8fc0b737u, 0xa0e1u, 0x11d1u, 0xa7d30000f87571e3uL)

val NODEID_MachineSWSettings: CValue<GUID> get() = guidOf(0x8fc0b73au, 0xa0e1u, 0x11d1u, 0xa7d30000f87571e3uL)

val NODEID_User: CValue<GUID> get() = guidOf(0x8fc0b738u, 0xa0e1u, 0x11d1u, 0xa7d30000f87571e3uL)

val NODEID_UserSWSettings: CValue<GUID> get() = guidOf(0x8fc0b73cu, 0xa0e1u, 0x11d1u, 0xa7d30000f87571e3uL)

val CLSID_GroupPolicyObject: CValue<GUID> get() = guidOf(0xea502722u, 0xa23du, 0x11d1u, 0xa7d30000f87571e3uL)

val ADMXCOMMENTS_EXTENSION_GUID: CValue<GUID> get() = guidOf(0x6c5a2a86u, 0x9eb3u, 0x42b9u, 0xaa83a7371ba011b9uL)

val CLSID_RSOPSnapIn: CValue<GUID> get() = guidOf(0x6dc3804bu, 0x7212u, 0x458du, 0xadb09a07e2ae1fa2uL)

val NODEID_RSOPMachine: CValue<GUID> get() = guidOf(0xbd4c1a2eu, 0xb7au, 0x4a62u, 0xa6b0c0577539c97euL)

val NODEID_RSOPMachineSWSettings: CValue<GUID> get() = guidOf(0x6a76273eu, 0xeb8eu, 0x45dbu, 0x94c525663a5f2c1auL)

val NODEID_RSOPUser: CValue<GUID> get() = guidOf(0xab87364fu, 0xcecu, 0x4cd8u, 0x9bf8898f34628fb8uL)

val NODEID_RSOPUserSWSettings: CValue<GUID> get() = guidOf(0xe52c5ce3u, 0xfd27u, 0x4402u, 0x84ded9a5f2858910uL)

const val RSOP_INFO_FLAG_DIAGNOSTIC_MODE: UInt = 0x1u

const val GPO_BROWSE_DISABLENEW: UInt = 0x1u

const val GPO_BROWSE_NOCOMPUTERS: UInt = 0x2u

const val GPO_BROWSE_NODSGPOS: UInt = 0x4u

const val GPO_BROWSE_OPENBUTTON: UInt = 0x8u

const val GPO_BROWSE_INITTOALL: UInt = 0x10u

const val GPO_BROWSE_NOUSERGPOS: UInt = 0x20u

const val GPO_BROWSE_SENDAPPLYONEDIT: UInt = 0x40u

fun RefreshPolicy(bMachine: Int): Int = proc(procs, 0, "USERENV.dll", "RefreshPolicy").toCPointer<CFunction<(Int) -> Int>>()!!(bMachine)

fun RefreshPolicyEx(bMachine: Int, dwOptions: UInt): Int = proc(procs, 1, "USERENV.dll", "RefreshPolicyEx").toCPointer<CFunction<(Int, Int) -> Int>>()!!(bMachine, dwOptions.toInt())

fun EnterCriticalPolicySection(bMachine: Int): COpaquePointer? = proc(procs, 2, "USERENV.dll", "EnterCriticalPolicySection").toCPointer<CFunction<(Int) -> Long>>()!!(bMachine).toCPointer<COpaque>()

fun LeaveCriticalPolicySection(hSection: CPointer<*>?): Int = proc(procs, 3, "USERENV.dll", "LeaveCriticalPolicySection").toCPointer<CFunction<(Long) -> Int>>()!!(address(hSection))

fun LeaveCriticalPolicySection(hSection: CValuesRef<*>?): Int = memScoped { LeaveCriticalPolicySection(hSection?.getPointer(this)) }

fun RegisterGPNotification(hEvent: CPointer<*>?, bMachine: Int): Int = proc(procs, 4, "USERENV.dll", "RegisterGPNotification").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hEvent), bMachine)

fun RegisterGPNotification(hEvent: CValuesRef<*>?, bMachine: Int): Int = memScoped { RegisterGPNotification(hEvent?.getPointer(this), bMachine) }

fun UnregisterGPNotification(hEvent: CPointer<*>?): Int = proc(procs, 5, "USERENV.dll", "UnregisterGPNotification").toCPointer<CFunction<(Long) -> Int>>()!!(address(hEvent))

fun UnregisterGPNotification(hEvent: CValuesRef<*>?): Int = memScoped { UnregisterGPNotification(hEvent?.getPointer(this)) }

fun GetGPOListA(hToken: CPointer<*>?, lpName: CPointer<*>?, lpHostName: CPointer<*>?, lpComputerName: CPointer<*>?, dwFlags: UInt, pGPOList: CPointer<*>?): Int = proc(procs, 6, "USERENV.dll", "GetGPOListA").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(hToken), address(lpName), address(lpHostName), address(lpComputerName), dwFlags.toInt(), address(pGPOList))

fun GetGPOListA(hToken: CValuesRef<*>?, lpName: CValuesRef<*>?, lpHostName: CValuesRef<*>?, lpComputerName: CValuesRef<*>?, dwFlags: UInt, pGPOList: CValuesRef<*>?): Int = memScoped { GetGPOListA(hToken?.getPointer(this), lpName?.getPointer(this), lpHostName?.getPointer(this), lpComputerName?.getPointer(this), dwFlags, pGPOList?.getPointer(this)) }

fun GetGPOListW(hToken: CPointer<*>?, lpName: CPointer<*>?, lpHostName: CPointer<*>?, lpComputerName: CPointer<*>?, dwFlags: UInt, pGPOList: CPointer<*>?): Int = proc(procs, 7, "USERENV.dll", "GetGPOListW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(hToken), address(lpName), address(lpHostName), address(lpComputerName), dwFlags.toInt(), address(pGPOList))

fun GetGPOListW(hToken: CValuesRef<*>?, lpName: CValuesRef<*>?, lpHostName: CValuesRef<*>?, lpComputerName: CValuesRef<*>?, dwFlags: UInt, pGPOList: CValuesRef<*>?): Int = memScoped { GetGPOListW(hToken?.getPointer(this), lpName?.getPointer(this), lpHostName?.getPointer(this), lpComputerName?.getPointer(this), dwFlags, pGPOList?.getPointer(this)) }

fun FreeGPOListA(pGPOList: CPointer<*>?): Int = proc(procs, 8, "USERENV.dll", "FreeGPOListA").toCPointer<CFunction<(Long) -> Int>>()!!(address(pGPOList))

fun FreeGPOListA(pGPOList: CValuesRef<*>?): Int = memScoped { FreeGPOListA(pGPOList?.getPointer(this)) }

fun FreeGPOListW(pGPOList: CPointer<*>?): Int = proc(procs, 9, "USERENV.dll", "FreeGPOListW").toCPointer<CFunction<(Long) -> Int>>()!!(address(pGPOList))

fun FreeGPOListW(pGPOList: CValuesRef<*>?): Int = memScoped { FreeGPOListW(pGPOList?.getPointer(this)) }

fun GetAppliedGPOListA(dwFlags: UInt, pMachineName: CPointer<*>?, pSidUser: CPointer<*>?, pGuidExtension: CPointer<*>?, ppGPOList: CPointer<*>?): UInt = proc(procs, 10, "USERENV.dll", "GetAppliedGPOListA").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(pMachineName), address(pSidUser), address(pGuidExtension), address(ppGPOList)).toUInt()

fun GetAppliedGPOListA(dwFlags: UInt, pMachineName: CValuesRef<*>?, pSidUser: CValuesRef<*>?, pGuidExtension: CValuesRef<*>?, ppGPOList: CValuesRef<*>?): UInt = memScoped { GetAppliedGPOListA(dwFlags, pMachineName?.getPointer(this), pSidUser?.getPointer(this), pGuidExtension?.getPointer(this), ppGPOList?.getPointer(this)) }

fun GetAppliedGPOListW(dwFlags: UInt, pMachineName: CPointer<*>?, pSidUser: CPointer<*>?, pGuidExtension: CPointer<*>?, ppGPOList: CPointer<*>?): UInt = proc(procs, 11, "USERENV.dll", "GetAppliedGPOListW").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(pMachineName), address(pSidUser), address(pGuidExtension), address(ppGPOList)).toUInt()

fun GetAppliedGPOListW(dwFlags: UInt, pMachineName: CValuesRef<*>?, pSidUser: CValuesRef<*>?, pGuidExtension: CValuesRef<*>?, ppGPOList: CValuesRef<*>?): UInt = memScoped { GetAppliedGPOListW(dwFlags, pMachineName?.getPointer(this), pSidUser?.getPointer(this), pGuidExtension?.getPointer(this), ppGPOList?.getPointer(this)) }

fun ProcessGroupPolicyCompleted(extensionId: CPointer<*>?, pAsyncHandle: ULong, dwStatus: UInt): UInt = proc(procs, 12, "USERENV.dll", "ProcessGroupPolicyCompleted").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(extensionId), pAsyncHandle.toLong(), dwStatus.toInt()).toUInt()

fun ProcessGroupPolicyCompleted(extensionId: CValuesRef<*>?, pAsyncHandle: ULong, dwStatus: UInt): UInt = memScoped { ProcessGroupPolicyCompleted(extensionId?.getPointer(this), pAsyncHandle, dwStatus) }

fun ProcessGroupPolicyCompletedEx(extensionId: CPointer<*>?, pAsyncHandle: ULong, dwStatus: UInt, RsopStatus: Int): UInt = proc(procs, 13, "USERENV.dll", "ProcessGroupPolicyCompletedEx").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(extensionId), pAsyncHandle.toLong(), dwStatus.toInt(), RsopStatus).toUInt()

fun ProcessGroupPolicyCompletedEx(extensionId: CValuesRef<*>?, pAsyncHandle: ULong, dwStatus: UInt, RsopStatus: Int): UInt = memScoped { ProcessGroupPolicyCompletedEx(extensionId?.getPointer(this), pAsyncHandle, dwStatus, RsopStatus) }

fun RsopAccessCheckByType(pSecurityDescriptor: CPointer<*>?, pPrincipalSelfSid: CPointer<*>?, pRsopToken: CPointer<*>?, dwDesiredAccessMask: UInt, pObjectTypeList: CPointer<*>?, ObjectTypeListLength: UInt, pGenericMapping: CPointer<*>?, pPrivilegeSet: CPointer<*>?, pdwPrivilegeSetLength: CPointer<*>?, pdwGrantedAccessMask: CPointer<*>?, pbAccessStatus: CPointer<*>?): Int = proc(procs, 14, "USERENV.dll", "RsopAccessCheckByType").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(pSecurityDescriptor), address(pPrincipalSelfSid), address(pRsopToken), dwDesiredAccessMask.toInt(), address(pObjectTypeList), ObjectTypeListLength.toInt(), address(pGenericMapping), address(pPrivilegeSet), address(pdwPrivilegeSetLength), address(pdwGrantedAccessMask), address(pbAccessStatus))

fun RsopAccessCheckByType(pSecurityDescriptor: CValuesRef<*>?, pPrincipalSelfSid: CValuesRef<*>?, pRsopToken: CValuesRef<*>?, dwDesiredAccessMask: UInt, pObjectTypeList: CValuesRef<*>?, ObjectTypeListLength: UInt, pGenericMapping: CValuesRef<*>?, pPrivilegeSet: CValuesRef<*>?, pdwPrivilegeSetLength: CValuesRef<*>?, pdwGrantedAccessMask: CValuesRef<*>?, pbAccessStatus: CValuesRef<*>?): Int = memScoped { RsopAccessCheckByType(pSecurityDescriptor?.getPointer(this), pPrincipalSelfSid?.getPointer(this), pRsopToken?.getPointer(this), dwDesiredAccessMask, pObjectTypeList?.getPointer(this), ObjectTypeListLength, pGenericMapping?.getPointer(this), pPrivilegeSet?.getPointer(this), pdwPrivilegeSetLength?.getPointer(this), pdwGrantedAccessMask?.getPointer(this), pbAccessStatus?.getPointer(this)) }

fun RsopFileAccessCheck(pszFileName: CPointer<*>?, pRsopToken: CPointer<*>?, dwDesiredAccessMask: UInt, pdwGrantedAccessMask: CPointer<*>?, pbAccessStatus: CPointer<*>?): Int = proc(procs, 15, "USERENV.dll", "RsopFileAccessCheck").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(pszFileName), address(pRsopToken), dwDesiredAccessMask.toInt(), address(pdwGrantedAccessMask), address(pbAccessStatus))

fun RsopFileAccessCheck(pszFileName: CValuesRef<*>?, pRsopToken: CValuesRef<*>?, dwDesiredAccessMask: UInt, pdwGrantedAccessMask: CValuesRef<*>?, pbAccessStatus: CValuesRef<*>?): Int = memScoped { RsopFileAccessCheck(pszFileName?.getPointer(this), pRsopToken?.getPointer(this), dwDesiredAccessMask, pdwGrantedAccessMask?.getPointer(this), pbAccessStatus?.getPointer(this)) }

fun RsopSetPolicySettingStatus(dwFlags: UInt, pServices: CPointer<*>?, pSettingInstance: CPointer<*>?, nInfo: UInt, pStatus: CPointer<*>?): Int = proc(procs, 16, "USERENV.dll", "RsopSetPolicySettingStatus").toCPointer<CFunction<(Int, Long, Long, Int, Long) -> Int>>()!!(dwFlags.toInt(), address(pServices), address(pSettingInstance), nInfo.toInt(), address(pStatus))

fun RsopSetPolicySettingStatus(dwFlags: UInt, pServices: CValuesRef<*>?, pSettingInstance: CValuesRef<*>?, nInfo: UInt, pStatus: CValuesRef<*>?): Int = memScoped { RsopSetPolicySettingStatus(dwFlags, pServices?.getPointer(this), pSettingInstance?.getPointer(this), nInfo, pStatus?.getPointer(this)) }

fun RsopResetPolicySettingStatus(dwFlags: UInt, pServices: CPointer<*>?, pSettingInstance: CPointer<*>?): Int = proc(procs, 17, "USERENV.dll", "RsopResetPolicySettingStatus").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(pServices), address(pSettingInstance))

fun RsopResetPolicySettingStatus(dwFlags: UInt, pServices: CValuesRef<*>?, pSettingInstance: CValuesRef<*>?): Int = memScoped { RsopResetPolicySettingStatus(dwFlags, pServices?.getPointer(this), pSettingInstance?.getPointer(this)) }

fun GenerateGPNotification(bMachine: Int, lpwszMgmtProduct: CPointer<*>?, dwMgmtProductOptions: UInt): UInt = proc(procs, 18, "USERENV.dll", "GenerateGPNotification").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(bMachine, address(lpwszMgmtProduct), dwMgmtProductOptions.toInt()).toUInt()

fun GenerateGPNotification(bMachine: Int, lpwszMgmtProduct: CValuesRef<*>?, dwMgmtProductOptions: UInt): UInt = memScoped { GenerateGPNotification(bMachine, lpwszMgmtProduct?.getPointer(this), dwMgmtProductOptions) }

fun InstallApplication(pInstallInfo: CPointer<*>?): UInt = proc(procs, 19, "ADVAPI32.dll", "InstallApplication").toCPointer<CFunction<(Long) -> Int>>()!!(address(pInstallInfo)).toUInt()

fun InstallApplication(pInstallInfo: CValuesRef<*>?): UInt = memScoped { InstallApplication(pInstallInfo?.getPointer(this)) }

fun UninstallApplication(ProductCode: CPointer<*>?, dwStatus: UInt): UInt = proc(procs, 20, "ADVAPI32.dll", "UninstallApplication").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(ProductCode), dwStatus.toInt()).toUInt()

fun UninstallApplication(ProductCode: CValuesRef<*>?, dwStatus: UInt): UInt = memScoped { UninstallApplication(ProductCode?.getPointer(this), dwStatus) }

fun CommandLineFromMsiDescriptor(Descriptor: CPointer<*>?, CommandLine: CPointer<*>?, CommandLineLength: CPointer<*>?): UInt = proc(procs, 21, "ADVAPI32.dll", "CommandLineFromMsiDescriptor").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Descriptor), address(CommandLine), address(CommandLineLength)).toUInt()

fun CommandLineFromMsiDescriptor(Descriptor: CValuesRef<*>?, CommandLine: CValuesRef<*>?, CommandLineLength: CValuesRef<*>?): UInt = memScoped { CommandLineFromMsiDescriptor(Descriptor?.getPointer(this), CommandLine?.getPointer(this), CommandLineLength?.getPointer(this)) }

fun GetManagedApplications(pCategory: CPointer<*>?, dwQueryFlags: UInt, dwInfoLevel: UInt, pdwApps: CPointer<*>?, prgManagedApps: CPointer<*>?): UInt = proc(procs, 22, "ADVAPI32.dll", "GetManagedApplications").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(pCategory), dwQueryFlags.toInt(), dwInfoLevel.toInt(), address(pdwApps), address(prgManagedApps)).toUInt()

fun GetManagedApplications(pCategory: CValuesRef<*>?, dwQueryFlags: UInt, dwInfoLevel: UInt, pdwApps: CValuesRef<*>?, prgManagedApps: CValuesRef<*>?): UInt = memScoped { GetManagedApplications(pCategory?.getPointer(this), dwQueryFlags, dwInfoLevel, pdwApps?.getPointer(this), prgManagedApps?.getPointer(this)) }

fun GetLocalManagedApplications(bUserApps: Int, pdwApps: CPointer<*>?, prgLocalApps: CPointer<*>?): UInt = proc(procs, 23, "ADVAPI32.dll", "GetLocalManagedApplications").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(bUserApps, address(pdwApps), address(prgLocalApps)).toUInt()

fun GetLocalManagedApplications(bUserApps: Int, pdwApps: CValuesRef<*>?, prgLocalApps: CValuesRef<*>?): UInt = memScoped { GetLocalManagedApplications(bUserApps, pdwApps?.getPointer(this), prgLocalApps?.getPointer(this)) }

fun GetLocalManagedApplicationData(ProductCode: CPointer<*>?, DisplayName: CPointer<*>?, SupportUrl: CPointer<*>?): Unit = proc(procs, 24, "ADVAPI32.dll", "GetLocalManagedApplicationData").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(ProductCode), address(DisplayName), address(SupportUrl))

fun GetLocalManagedApplicationData(ProductCode: CValuesRef<*>?, DisplayName: CValuesRef<*>?, SupportUrl: CValuesRef<*>?): Unit = memScoped { GetLocalManagedApplicationData(ProductCode?.getPointer(this), DisplayName?.getPointer(this), SupportUrl?.getPointer(this)) }

fun GetManagedApplicationCategories(dwReserved: UInt, pAppCategory: CPointer<*>?): UInt = proc(procs, 25, "ADVAPI32.dll", "GetManagedApplicationCategories").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwReserved.toInt(), address(pAppCategory)).toUInt()

fun GetManagedApplicationCategories(dwReserved: UInt, pAppCategory: CValuesRef<*>?): UInt = memScoped { GetManagedApplicationCategories(dwReserved, pAppCategory?.getPointer(this)) }

fun CreateGPOLink(lpGPO: CPointer<*>?, lpContainer: CPointer<*>?, fHighPriority: Int): Int = proc(procs, 26, "GPEDIT.dll", "CreateGPOLink").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpGPO), address(lpContainer), fHighPriority)

fun CreateGPOLink(lpGPO: CValuesRef<*>?, lpContainer: CValuesRef<*>?, fHighPriority: Int): Int = memScoped { CreateGPOLink(lpGPO?.getPointer(this), lpContainer?.getPointer(this), fHighPriority) }

fun DeleteGPOLink(lpGPO: CPointer<*>?, lpContainer: CPointer<*>?): Int = proc(procs, 27, "GPEDIT.dll", "DeleteGPOLink").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpGPO), address(lpContainer))

fun DeleteGPOLink(lpGPO: CValuesRef<*>?, lpContainer: CValuesRef<*>?): Int = memScoped { DeleteGPOLink(lpGPO?.getPointer(this), lpContainer?.getPointer(this)) }

fun DeleteAllGPOLinks(lpContainer: CPointer<*>?): Int = proc(procs, 28, "GPEDIT.dll", "DeleteAllGPOLinks").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpContainer))

fun DeleteAllGPOLinks(lpContainer: CValuesRef<*>?): Int = memScoped { DeleteAllGPOLinks(lpContainer?.getPointer(this)) }

fun BrowseForGPO(lpBrowseInfo: CPointer<*>?): Int = proc(procs, 29, "GPEDIT.dll", "BrowseForGPO").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpBrowseInfo))

fun BrowseForGPO(lpBrowseInfo: CValuesRef<*>?): Int = memScoped { BrowseForGPO(lpBrowseInfo?.getPointer(this)) }

fun ImportRSoPData(lpNameSpace: CPointer<*>?, lpFileName: CPointer<*>?): Int = proc(procs, 30, "GPEDIT.dll", "ImportRSoPData").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpNameSpace), address(lpFileName))

fun ImportRSoPData(lpNameSpace: CValuesRef<*>?, lpFileName: CValuesRef<*>?): Int = memScoped { ImportRSoPData(lpNameSpace?.getPointer(this), lpFileName?.getPointer(this)) }

fun ExportRSoPData(lpNameSpace: CPointer<*>?, lpFileName: CPointer<*>?): Int = proc(procs, 31, "GPEDIT.dll", "ExportRSoPData").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpNameSpace), address(lpFileName))

fun ExportRSoPData(lpNameSpace: CValuesRef<*>?, lpFileName: CValuesRef<*>?): Int = memScoped { ExportRSoPData(lpNameSpace?.getPointer(this), lpFileName?.getPointer(this)) }

val GPM: CValue<GUID> get() = guidOf(0xf5694708u, 0x88feu, 0x4b35u, 0xbabfe56162d5fbc8uL)

val GPMAsyncCancel: CValue<GUID> get() = guidOf(0x372796a9u, 0x76ecu, 0x479du, 0xad6c556318ed5f9duL)

val GPMBackup: CValue<GUID> get() = guidOf(0xed1a54b8u, 0x5efau, 0x482au, 0x93c08ad86f0d68c3uL)

val GPMBackupCollection: CValue<GUID> get() = guidOf(0xeb8f035bu, 0x70dbu, 0x4a9fu, 0x967637c25994e9dcuL)

val GPMBackupDir: CValue<GUID> get() = guidOf(0xfce4a59du, 0xf21u, 0x4afau, 0xb859e6d0c62cd10cuL)

val GPMBackupDirEx: CValue<GUID> get() = guidOf(0xe8c0988au, 0xcf03u, 0x4c5bu, 0x8be22aa9ad32aadauL)

typealias GPMBackupType = Int

const val typeGPO: Int = 0

const val typeStarterGPO: Int = 1

val GPMCSECollection: CValue<GUID> get() = guidOf(0xcf92b828u, 0x2d44u, 0x4b61u, 0xb10ab327afd42da8uL)

val GPMClientSideExtension: CValue<GUID> get() = guidOf(0xc1a2e70eu, 0x659cu, 0x4b1au, 0x940bf88b0af9c8a4uL)

val GPMConstants: CValue<GUID> get() = guidOf(0x3855e880u, 0xcd9eu, 0x4d0cu, 0x9eaf1579283a1888uL)

typealias GPMDestinationOption = Int

const val opDestinationSameAsSource: Int = 0

const val opDestinationNone: Int = 1

const val opDestinationByRelativeName: Int = 2

const val opDestinationSet: Int = 3

val GPMDomain: CValue<GUID> get() = guidOf(0x710901beu, 0x1050u, 0x4cb1u, 0x838ac5cff259e183uL)

typealias GPMEntryType = Int

const val typeUser: Int = 0

const val typeComputer: Int = 1

const val typeLocalGroup: Int = 2

const val typeGlobalGroup: Int = 3

const val typeUniversalGroup: Int = 4

const val typeUNCPath: Int = 5

const val typeUnknown: Int = 6

val GPMGPO: CValue<GUID> get() = guidOf(0xd2ce2994u, 0x59b5u, 0x4064u, 0xb5814d68486a16c4uL)

val GPMGPOCollection: CValue<GUID> get() = guidOf(0x7a057325u, 0x832du, 0x4de3u, 0xa41fc780436a4e09uL)

val GPMGPOLink: CValue<GUID> get() = guidOf(0xc1df9880u, 0x5303u, 0x42c6u, 0x8a3c0488e1bf7364uL)

val GPMGPOLinksCollection: CValue<GUID> get() = guidOf(0xf6ed581au, 0x49a5u, 0x47e2u, 0xb771fd8dc02b6259uL)

val GPMMapEntry: CValue<GUID> get() = guidOf(0x8c975253u, 0x5431u, 0x4471u, 0xb35d0626c928258auL)

val GPMMapEntryCollection: CValue<GUID> get() = guidOf(0xcf75d5bu, 0xa3a1u, 0x4c55u, 0xb4fe9e149c41f66duL)

val GPMMigrationTable: CValue<GUID> get() = guidOf(0x55af4043u, 0x2a06u, 0x4f72u, 0xabef631b44079c76uL)

val GPMPermission: CValue<GUID> get() = guidOf(0x5871a40au, 0xe9c0u, 0x46ecu, 0x913e944ef9225a94uL)

typealias GPMPermissionType = Int

const val permGPOApply: Int = 65536

const val permGPORead: Int = 65792

const val permGPOEdit: Int = 65793

const val permGPOEditSecurityAndDelete: Int = 65794

const val permGPOCustom: Int = 65795

const val permWMIFilterEdit: Int = 131072

const val permWMIFilterFullControl: Int = 131073

const val permWMIFilterCustom: Int = 131074

const val permSOMLink: Int = 1835008

const val permSOMLogging: Int = 1573120

const val permSOMPlanning: Int = 1573376

const val permSOMWMICreate: Int = 1049344

const val permSOMWMIFullControl: Int = 1049345

const val permSOMGPOCreate: Int = 1049600

const val permStarterGPORead: Int = 197888

const val permStarterGPOEdit: Int = 197889

const val permStarterGPOFullControl: Int = 197890

const val permStarterGPOCustom: Int = 197891

const val permSOMStarterGPOCreate: Int = 1049856

val GPMRSOP: CValue<GUID> get() = guidOf(0x489b0cafu, 0x9ec2u, 0x4eb7u, 0x91f5b6f71d43da8cuL)

typealias GPMRSOPMode = Int

const val rsopUnknown: Int = 0

const val rsopPlanning: Int = 1

const val rsopLogging: Int = 2

typealias GPMReportType = Int

const val repXML: Int = 0

const val repHTML: Int = 1

const val repInfraXML: Int = 2

const val repInfraRefreshXML: Int = 3

const val repClientHealthXML: Int = 4

const val repClientHealthRefreshXML: Int = 5

typealias GPMReportingOptions = Int

const val opReportLegacy: Int = 0

const val opReportComments: Int = 1

val GPMResult: CValue<GUID> get() = guidOf(0x92101ac0u, 0x9287u, 0x4206u, 0xa3b24bdb73d225f6uL)

val GPMSOM: CValue<GUID> get() = guidOf(0x32d93facu, 0x450eu, 0x44cfu, 0x829c8b22ff6bdae1uL)

val GPMSOMCollection: CValue<GUID> get() = guidOf(0x24c1f147u, 0x3720u, 0x4f5bu, 0xa9c306b4e4f931d2uL)

typealias GPMSOMType = Int

const val somSite: Int = 0

const val somDomain: Int = 1

const val somOU: Int = 2

val GPMSearchCriteria: CValue<GUID> get() = guidOf(0x17aaca26u, 0x5ce0u, 0x44fau, 0x8cc05259e6483566uL)

typealias GPMSearchOperation = Int

const val opEquals: Int = 0

const val opContains: Int = 1

const val opNotContains: Int = 2

const val opNotEquals: Int = 3

typealias GPMSearchProperty = Int

const val gpoPermissions: Int = 0

const val gpoEffectivePermissions: Int = 1

const val gpoDisplayName: Int = 2

const val gpoWMIFilter: Int = 3

const val gpoID: Int = 4

const val gpoComputerExtensions: Int = 5

const val gpoUserExtensions: Int = 6

const val somLinks: Int = 7

const val gpoDomain: Int = 8

const val backupMostRecent: Int = 9

const val starterGPOPermissions: Int = 10

const val starterGPOEffectivePermissions: Int = 11

const val starterGPODisplayName: Int = 12

const val starterGPOID: Int = 13

const val starterGPODomain: Int = 14

val GPMSecurityInfo: CValue<GUID> get() = guidOf(0x547a5e8fu, 0x9162u, 0x4516u, 0xa4df9ddb9686d846uL)

val GPMSitesContainer: CValue<GUID> get() = guidOf(0x229f5c42u, 0x852cu, 0x4b30u, 0x945fc522be9bd386uL)

val GPMStarterGPOBackup: CValue<GUID> get() = guidOf(0x389e400au, 0xd8efu, 0x455bu, 0xa8615f9ca34a6a02uL)

val GPMStarterGPOBackupCollection: CValue<GUID> get() = guidOf(0xe75ea59du, 0x1aebu, 0x4cb5u, 0xa78a281daa582406uL)

val GPMStarterGPOCollection: CValue<GUID> get() = guidOf(0x82f8aa8bu, 0x49bau, 0x43b2u, 0x956e3397f9b94c3auL)

typealias GPMStarterGPOType = Int

const val typeSystem: Int = 0

const val typeCustom: Int = 1

val GPMStatusMessage: CValue<GUID> get() = guidOf(0x4b77cc94u, 0xd255u, 0x409bu, 0xbc62370881715a19uL)

val GPMStatusMsgCollection: CValue<GUID> get() = guidOf(0x2824e4beu, 0x4bccu, 0x4cacu, 0x9e600e3ed7f12496uL)

val GPMTemplate: CValue<GUID> get() = guidOf(0xecf1d454u, 0x71dau, 0x4e2fu, 0xa8c08185465911d9uL)

val GPMTrustee: CValue<GUID> get() = guidOf(0xc54a700du, 0x19b6u, 0x4211u, 0xbcb0e8e2475e471euL)

val GPMWMIFilter: CValue<GUID> get() = guidOf(0x626745d8u, 0xdeau, 0x4062u, 0xbf60cfc5b1ca1286uL)

val GPMWMIFilterCollection: CValue<GUID> get() = guidOf(0x74dc6d28u, 0xe820u, 0x47d6u, 0xa0b8f08d93d7fa33uL)

class GPOBROWSEINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpInitialOU: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lpDSPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dwDSPathSize: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var lpName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var dwNameSize: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var gpoType: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var gpoHint: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
}

typealias GPO_LINK = Int

const val GPLinkUnknown: Int = 0

const val GPLinkMachine: Int = 1

const val GPLinkSite: Int = 2

const val GPLinkDomain: Int = 3

const val GPLinkOrganizationalUnit: Int = 4

typealias GPO_OPEN_FLAGS = UInt

const val GPO_OPEN_LOAD_REGISTRY: UInt = 0x1u

const val GPO_OPEN_READ_ONLY: UInt = 0x2u

typealias GPO_OPTIONS = UInt

const val GPO_OPTION_DISABLE_USER: UInt = 0x1u

const val GPO_OPTION_DISABLE_MACHINE: UInt = 0x2u

typealias GPO_SECTION = UInt

const val GPO_SECTION_ROOT: UInt = 0x0u

const val GPO_SECTION_USER: UInt = 0x1u

const val GPO_SECTION_MACHINE: UInt = 0x2u

typealias GROUP_POLICY_HINT_TYPE = Int

const val GPHintUnknown: Int = 0

const val GPHintMachine: Int = 1

const val GPHintSite: Int = 2

const val GPHintDomain: Int = 3

const val GPHintOrganizationalUnit: Int = 4

class GROUP_POLICY_OBJECTA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var dwOptions: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lpDSPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpFileSysPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpDisplayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val szGPOName: CPointer<ByteVar> get() = arrayMemberAt(32L)
    var GPOLink: Int
        get() = memberAt<IntVar>(84L).value
        set(value) {
            memberAt<IntVar>(84L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(88L).value
        set(value) {
            memberAt<LongVar>(88L).value = value
        }
    var pNext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var pPrev: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var lpExtensions: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var lParam2: Long
        get() = memberAt<LongVar>(120L).value
        set(value) {
            memberAt<LongVar>(120L).value = value
        }
    var lpLink: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
}

class GROUP_POLICY_OBJECTW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(184, 8)

    var dwOptions: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lpDSPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpFileSysPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpDisplayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val szGPOName: CPointer<UShortVar> get() = arrayMemberAt(32L)
    var GPOLink: Int
        get() = memberAt<IntVar>(132L).value
        set(value) {
            memberAt<IntVar>(132L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(136L).value
        set(value) {
            memberAt<LongVar>(136L).value = value
        }
    var pNext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var pPrev: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var lpExtensions: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
    var lParam2: Long
        get() = memberAt<LongVar>(168L).value
        set(value) {
            memberAt<LongVar>(168L).value = value
        }
    var lpLink: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(176L).value
        set(value) {
            memberAt<COpaquePointerVar>(176L).value = value
        }
}

typealias GROUP_POLICY_OBJECT_TYPE = Int

const val GPOTypeLocal: Int = 0

const val GPOTypeRemote: Int = 1

const val GPOTypeDS: Int = 2

const val GPOTypeLocalUser: Int = 3

const val GPOTypeLocalGroup: Int = 4

private fun abiIGPEInformation_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIGPEInformation_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIGPEInformation_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIGPEInformation_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2)

private fun abiIGPEInformation_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2)

private fun abiIGPEInformation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPEInformation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPEInformation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPEInformation_11(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

open class IGPEInformation(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetName(pszName: CPointer<*>?, cchMaxLength: Int): Int = checkHresult(abiIGPEInformation_3(ptr, pszName, cchMaxLength))
    fun GetName(pszName: CValuesRef<*>?, cchMaxLength: Int): Int = memScoped { GetName(pszName?.getPointer(this), cchMaxLength) }
    fun GetDisplayName(pszName: CPointer<*>?, cchMaxLength: Int): Int = checkHresult(abiIGPEInformation_4(ptr, pszName, cchMaxLength))
    fun GetDisplayName(pszName: CValuesRef<*>?, cchMaxLength: Int): Int = memScoped { GetDisplayName(pszName?.getPointer(this), cchMaxLength) }
    fun GetRegistryKey(dwSection: UInt, hKey: CPointer<*>?): Int = checkHresult(abiIGPEInformation_5(ptr, dwSection, hKey))
    fun GetRegistryKey(dwSection: UInt, hKey: CValuesRef<*>?): Int = memScoped { GetRegistryKey(dwSection, hKey?.getPointer(this)) }
    fun GetDSPath(dwSection: UInt, pszPath: CPointer<*>?, cchMaxPath: Int): Int = checkHresult(abiIGPEInformation_6(ptr, dwSection, pszPath, cchMaxPath))
    fun GetDSPath(dwSection: UInt, pszPath: CValuesRef<*>?, cchMaxPath: Int): Int = memScoped { GetDSPath(dwSection, pszPath?.getPointer(this), cchMaxPath) }
    fun GetFileSysPath(dwSection: UInt, pszPath: CPointer<*>?, cchMaxPath: Int): Int = checkHresult(abiIGPEInformation_7(ptr, dwSection, pszPath, cchMaxPath))
    fun GetFileSysPath(dwSection: UInt, pszPath: CValuesRef<*>?, cchMaxPath: Int): Int = memScoped { GetFileSysPath(dwSection, pszPath?.getPointer(this), cchMaxPath) }
    fun GetOptions(dwOptions: CPointer<*>?): Int = checkHresult(abiIGPEInformation_8(ptr, dwOptions))
    fun GetOptions(dwOptions: CValuesRef<*>?): Int = memScoped { GetOptions(dwOptions?.getPointer(this)) }
    fun GetType(gpoType: CPointer<*>?): Int = checkHresult(abiIGPEInformation_9(ptr, gpoType))
    fun GetType(gpoType: CValuesRef<*>?): Int = memScoped { GetType(gpoType?.getPointer(this)) }
    fun GetHint(gpHint: CPointer<*>?): Int = checkHresult(abiIGPEInformation_10(ptr, gpHint))
    fun GetHint(gpHint: CValuesRef<*>?): Int = memScoped { GetHint(gpHint?.getPointer(this)) }
    fun PolicyChanged(bMachine: Int, bAdd: Int, pGuidExtension: CPointer<*>?, pGuidSnapin: CPointer<*>?): Int = checkHresult(abiIGPEInformation_11(ptr, bMachine, bAdd, pGuidExtension, pGuidSnapin))
    fun PolicyChanged(bMachine: Int, bAdd: Int, pGuidExtension: CValuesRef<*>?, pGuidSnapin: CValuesRef<*>?): Int = memScoped { PolicyChanged(bMachine, bAdd, pGuidExtension?.getPointer(this), pGuidSnapin?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8fc0b735u, 0xa0e1u, 0x11d1u, 0xa7d30000f87571e3uL)
    }
}

interface IGPEInformationImpl {
    fun GetName(pszName: COpaquePointer?, cchMaxLength: Int): Int
    fun GetDisplayName(pszName: COpaquePointer?, cchMaxLength: Int): Int
    fun GetRegistryKey(dwSection: UInt, hKey: COpaquePointer?): Int
    fun GetDSPath(dwSection: UInt, pszPath: COpaquePointer?, cchMaxPath: Int): Int
    fun GetFileSysPath(dwSection: UInt, pszPath: COpaquePointer?, cchMaxPath: Int): Int
    fun GetOptions(dwOptions: COpaquePointer?): Int
    fun GetType(gpoType: COpaquePointer?): Int
    fun GetHint(gpHint: COpaquePointer?): Int
    fun PolicyChanged(bMachine: Int, bAdd: Int, pGuidExtension: COpaquePointer?, pGuidSnapin: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8fc0b735u, 0xa0e1u, 0x11d1u, 0xa7d30000f87571e3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8fc0b735u, 0xa0e1u, 0x11d1u, 0xa7d30000f87571e3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IGPEInformationImpl).GetName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IGPEInformationImpl).GetDisplayName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IGPEInformationImpl).GetRegistryKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IGPEInformationImpl).GetDSPath(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IGPEInformationImpl).GetFileSysPath(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPEInformationImpl).GetOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPEInformationImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPEInformationImpl).GetHint(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IGPEInformationImpl).PolicyChanged(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIGPM_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIGPM_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGPM_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, address(a4))

private fun abiIGPM_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1), a2, address(a3))

private fun abiIGPM_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Short, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), address(a3))

private fun abiIGPM_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPM_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGPM_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPM_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPM_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGPM_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPM_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IGPM(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetDomain(bstrDomain: CPointer<*>?, bstrDomainController: CPointer<*>?, lDCFlags: Int, pIGPMDomain: CPointer<*>?): Int = checkHresult(abiIGPM_7(ptr, bstrDomain, bstrDomainController, lDCFlags, pIGPMDomain))
    fun GetDomain(bstrDomain: CValuesRef<*>?, bstrDomainController: CValuesRef<*>?, lDCFlags: Int, pIGPMDomain: CValuesRef<*>?): Int = memScoped { GetDomain(bstrDomain?.getPointer(this), bstrDomainController?.getPointer(this), lDCFlags, pIGPMDomain?.getPointer(this)) }
    fun GetBackupDir(bstrBackupDir: CPointer<*>?, pIGPMBackupDir: CPointer<*>?): Int = checkHresult(abiIGPM_8(ptr, bstrBackupDir, pIGPMBackupDir))
    fun GetBackupDir(bstrBackupDir: CValuesRef<*>?, pIGPMBackupDir: CValuesRef<*>?): Int = memScoped { GetBackupDir(bstrBackupDir?.getPointer(this), pIGPMBackupDir?.getPointer(this)) }
    fun GetSitesContainer(bstrForest: CPointer<*>?, bstrDomain: CPointer<*>?, bstrDomainController: CPointer<*>?, lDCFlags: Int, ppIGPMSitesContainer: CPointer<*>?): Int = checkHresult(abiIGPM_9(ptr, bstrForest, bstrDomain, bstrDomainController, lDCFlags, ppIGPMSitesContainer))
    fun GetSitesContainer(bstrForest: CValuesRef<*>?, bstrDomain: CValuesRef<*>?, bstrDomainController: CValuesRef<*>?, lDCFlags: Int, ppIGPMSitesContainer: CValuesRef<*>?): Int = memScoped { GetSitesContainer(bstrForest?.getPointer(this), bstrDomain?.getPointer(this), bstrDomainController?.getPointer(this), lDCFlags, ppIGPMSitesContainer?.getPointer(this)) }
    fun GetRSOP(gpmRSoPMode: Int, bstrNamespace: CPointer<*>?, lFlags: Int, ppIGPMRSOP: CPointer<*>?): Int = checkHresult(abiIGPM_10(ptr, gpmRSoPMode, bstrNamespace, lFlags, ppIGPMRSOP))
    fun GetRSOP(gpmRSoPMode: Int, bstrNamespace: CValuesRef<*>?, lFlags: Int, ppIGPMRSOP: CValuesRef<*>?): Int = memScoped { GetRSOP(gpmRSoPMode, bstrNamespace?.getPointer(this), lFlags, ppIGPMRSOP?.getPointer(this)) }
    fun CreatePermission(bstrTrustee: CPointer<*>?, perm: Int, bInheritable: Short, ppPerm: CPointer<*>?): Int = checkHresult(abiIGPM_11(ptr, bstrTrustee, perm, bInheritable, ppPerm))
    fun CreatePermission(bstrTrustee: CValuesRef<*>?, perm: Int, bInheritable: Short, ppPerm: CValuesRef<*>?): Int = memScoped { CreatePermission(bstrTrustee?.getPointer(this), perm, bInheritable, ppPerm?.getPointer(this)) }
    fun CreateSearchCriteria(ppIGPMSearchCriteria: CPointer<*>?): Int = checkHresult(abiIGPM_12(ptr, ppIGPMSearchCriteria))
    fun CreateSearchCriteria(ppIGPMSearchCriteria: CValuesRef<*>?): Int = memScoped { CreateSearchCriteria(ppIGPMSearchCriteria?.getPointer(this)) }
    fun CreateTrustee(bstrTrustee: CPointer<*>?, ppIGPMTrustee: CPointer<*>?): Int = checkHresult(abiIGPM_13(ptr, bstrTrustee, ppIGPMTrustee))
    fun CreateTrustee(bstrTrustee: CValuesRef<*>?, ppIGPMTrustee: CValuesRef<*>?): Int = memScoped { CreateTrustee(bstrTrustee?.getPointer(this), ppIGPMTrustee?.getPointer(this)) }
    fun GetClientSideExtensions(ppIGPMCSECollection: CPointer<*>?): Int = checkHresult(abiIGPM_14(ptr, ppIGPMCSECollection))
    fun GetClientSideExtensions(ppIGPMCSECollection: CValuesRef<*>?): Int = memScoped { GetClientSideExtensions(ppIGPMCSECollection?.getPointer(this)) }
    fun GetConstants(ppIGPMConstants: CPointer<*>?): Int = checkHresult(abiIGPM_15(ptr, ppIGPMConstants))
    fun GetConstants(ppIGPMConstants: CValuesRef<*>?): Int = memScoped { GetConstants(ppIGPMConstants?.getPointer(this)) }
    fun GetMigrationTable(bstrMigrationTablePath: CPointer<*>?, ppMigrationTable: CPointer<*>?): Int = checkHresult(abiIGPM_16(ptr, bstrMigrationTablePath, ppMigrationTable))
    fun GetMigrationTable(bstrMigrationTablePath: CValuesRef<*>?, ppMigrationTable: CValuesRef<*>?): Int = memScoped { GetMigrationTable(bstrMigrationTablePath?.getPointer(this), ppMigrationTable?.getPointer(this)) }
    fun CreateMigrationTable(ppMigrationTable: CPointer<*>?): Int = checkHresult(abiIGPM_17(ptr, ppMigrationTable))
    fun CreateMigrationTable(ppMigrationTable: CValuesRef<*>?): Int = memScoped { CreateMigrationTable(ppMigrationTable?.getPointer(this)) }
    fun InitializeReporting(bstrAdmPath: CPointer<*>?): Int = checkHresult(abiIGPM_18(ptr, bstrAdmPath))
    fun InitializeReporting(bstrAdmPath: CValuesRef<*>?): Int = memScoped { InitializeReporting(bstrAdmPath?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf5fae809u, 0x3bd6u, 0x4da9u, 0xa65e17665b41d763uL)
    }
}

interface IGPMImpl : windows.win32.system.com.IDispatchImpl {
    fun GetDomain(bstrDomain: COpaquePointer?, bstrDomainController: COpaquePointer?, lDCFlags: Int, pIGPMDomain: COpaquePointer?): Int
    fun GetBackupDir(bstrBackupDir: COpaquePointer?, pIGPMBackupDir: COpaquePointer?): Int
    fun GetSitesContainer(bstrForest: COpaquePointer?, bstrDomain: COpaquePointer?, bstrDomainController: COpaquePointer?, lDCFlags: Int, ppIGPMSitesContainer: COpaquePointer?): Int
    fun GetRSOP(gpmRSoPMode: Int, bstrNamespace: COpaquePointer?, lFlags: Int, ppIGPMRSOP: COpaquePointer?): Int
    fun CreatePermission(bstrTrustee: COpaquePointer?, perm: Int, bInheritable: Short, ppPerm: COpaquePointer?): Int
    fun CreateSearchCriteria(ppIGPMSearchCriteria: COpaquePointer?): Int
    fun CreateTrustee(bstrTrustee: COpaquePointer?, ppIGPMTrustee: COpaquePointer?): Int
    fun GetClientSideExtensions(ppIGPMCSECollection: COpaquePointer?): Int
    fun GetConstants(ppIGPMConstants: COpaquePointer?): Int
    fun GetMigrationTable(bstrMigrationTablePath: COpaquePointer?, ppMigrationTable: COpaquePointer?): Int
    fun CreateMigrationTable(ppMigrationTable: COpaquePointer?): Int
    fun InitializeReporting(bstrAdmPath: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf5fae809u, 0x3bd6u, 0x4da9u, 0xa65e17665b41d763uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf5fae809u, 0x3bd6u, 0x4da9u, 0xa65e17665b41d763uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IGPMImpl).GetDomain(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMImpl).GetBackupDir(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IGPMImpl).GetSitesContainer(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IGPMImpl).GetRSOP(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Short, a3: COpaquePointer? -> implemented(self) { (it as IGPMImpl).CreatePermission(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMImpl).CreateSearchCriteria(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMImpl).CreateTrustee(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMImpl).GetClientSideExtensions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMImpl).GetConstants(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMImpl).GetMigrationTable(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMImpl).CreateMigrationTable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMImpl).InitializeReporting(a0) } },
            ))
        }
    }
}

private fun abiIGPM2_19(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIGPM2_20(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IGPM2(ptr: COpaquePointer) : IGPM(ptr) {
    fun GetBackupDirEx(bstrBackupDir: CPointer<*>?, backupDirType: Int, ppIGPMBackupDirEx: CPointer<*>?): Int = checkHresult(abiIGPM2_19(ptr, bstrBackupDir, backupDirType, ppIGPMBackupDirEx))
    fun GetBackupDirEx(bstrBackupDir: CValuesRef<*>?, backupDirType: Int, ppIGPMBackupDirEx: CValuesRef<*>?): Int = memScoped { GetBackupDirEx(bstrBackupDir?.getPointer(this), backupDirType, ppIGPMBackupDirEx?.getPointer(this)) }
    fun InitializeReportingEx(bstrAdmPath: CPointer<*>?, reportingOptions: Int): Int = checkHresult(abiIGPM2_20(ptr, bstrAdmPath, reportingOptions))
    fun InitializeReportingEx(bstrAdmPath: CValuesRef<*>?, reportingOptions: Int): Int = memScoped { InitializeReportingEx(bstrAdmPath?.getPointer(this), reportingOptions) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x238f8au, 0x3d86u, 0x41acu, 0x8f5e06a6638a634auL)
    }
}

interface IGPM2Impl : IGPMImpl {
    fun GetBackupDirEx(bstrBackupDir: COpaquePointer?, backupDirType: Int, ppIGPMBackupDirEx: COpaquePointer?): Int
    fun InitializeReportingEx(bstrAdmPath: COpaquePointer?, reportingOptions: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x238f8au, 0x3d86u, 0x41acu, 0x8f5e06a6638a634auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x238f8au, 0x3d86u, 0x41acu, 0x8f5e06a6638a634auL), guidOf(0xf5fae809u, 0x3bd6u, 0x4da9u, 0xa65e17665b41d763uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPM2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPM2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPM2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPM2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IGPM2Impl).GetDomain(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPM2Impl).GetBackupDir(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IGPM2Impl).GetSitesContainer(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IGPM2Impl).GetRSOP(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Short, a3: COpaquePointer? -> implemented(self) { (it as IGPM2Impl).CreatePermission(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPM2Impl).CreateSearchCriteria(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPM2Impl).CreateTrustee(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPM2Impl).GetClientSideExtensions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPM2Impl).GetConstants(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPM2Impl).GetMigrationTable(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPM2Impl).CreateMigrationTable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPM2Impl).InitializeReporting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IGPM2Impl).GetBackupDirEx(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IGPM2Impl).InitializeReportingEx(a0, a1) } },
            ))
        }
    }
}

private fun abiIGPMAsyncCancel_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IGPMAsyncCancel(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Cancel(): Int = checkHresult(abiIGPMAsyncCancel_7(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xddc67754u, 0xbe67u, 0x4541u, 0x8166f48166868c9cuL)
    }
}

interface IGPMAsyncCancelImpl : windows.win32.system.com.IDispatchImpl {
    fun Cancel(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xddc67754u, 0xbe67u, 0x4541u, 0x8166f48166868c9cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xddc67754u, 0xbe67u, 0x4541u, 0x8166f48166868c9cuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMAsyncCancelImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMAsyncCancelImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMAsyncCancelImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMAsyncCancelImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IGPMAsyncCancelImpl).Cancel() } },
            ))
        }
    }
}

private fun abiIGPMAsyncProgress_7(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3), address(a4))

open class IGPMAsyncProgress(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Status(lProgressNumerator: Int, lProgressDenominator: Int, hrStatus: Int, pResult: CPointer<*>?, ppIGPMStatusMsgCollection: CPointer<*>?): Int = checkHresult(abiIGPMAsyncProgress_7(ptr, lProgressNumerator, lProgressDenominator, hrStatus, pResult, ppIGPMStatusMsgCollection))
    fun Status(lProgressNumerator: Int, lProgressDenominator: Int, hrStatus: Int, pResult: CValuesRef<*>?, ppIGPMStatusMsgCollection: CValuesRef<*>?): Int = memScoped { Status(lProgressNumerator, lProgressDenominator, hrStatus, pResult?.getPointer(this), ppIGPMStatusMsgCollection?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6aac29f8u, 0x5948u, 0x4324u, 0xbf70423818942dbcuL)
    }
}

interface IGPMAsyncProgressImpl : windows.win32.system.com.IDispatchImpl {
    fun Status(lProgressNumerator: Int, lProgressDenominator: Int, hrStatus: Int, pResult: COpaquePointer?, ppIGPMStatusMsgCollection: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6aac29f8u, 0x5948u, 0x4324u, 0xbf70423818942dbcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6aac29f8u, 0x5948u, 0x4324u, 0xbf70423818942dbcuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMAsyncProgressImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMAsyncProgressImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMAsyncProgressImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMAsyncProgressImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IGPMAsyncProgressImpl).Status(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIGPMBackup_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMBackup_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMBackup_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMBackup_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMBackup_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMBackup_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMBackup_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMBackup_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGPMBackup_15(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiIGPMBackup_16(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

open class IGPMBackup(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_ID(pVal: CPointer<*>?): Int = checkHresult(abiIGPMBackup_7(ptr, pVal))
    fun get_ID(pVal: CValuesRef<*>?): Int = memScoped { get_ID(pVal?.getPointer(this)) }
    fun get_GPOID(pVal: CPointer<*>?): Int = checkHresult(abiIGPMBackup_8(ptr, pVal))
    fun get_GPOID(pVal: CValuesRef<*>?): Int = memScoped { get_GPOID(pVal?.getPointer(this)) }
    fun get_GPODomain(pVal: CPointer<*>?): Int = checkHresult(abiIGPMBackup_9(ptr, pVal))
    fun get_GPODomain(pVal: CValuesRef<*>?): Int = memScoped { get_GPODomain(pVal?.getPointer(this)) }
    fun get_GPODisplayName(pVal: CPointer<*>?): Int = checkHresult(abiIGPMBackup_10(ptr, pVal))
    fun get_GPODisplayName(pVal: CValuesRef<*>?): Int = memScoped { get_GPODisplayName(pVal?.getPointer(this)) }
    fun get_Timestamp(pVal: CPointer<*>?): Int = checkHresult(abiIGPMBackup_11(ptr, pVal))
    fun get_Timestamp(pVal: CValuesRef<*>?): Int = memScoped { get_Timestamp(pVal?.getPointer(this)) }
    fun get_Comment(pVal: CPointer<*>?): Int = checkHresult(abiIGPMBackup_12(ptr, pVal))
    fun get_Comment(pVal: CValuesRef<*>?): Int = memScoped { get_Comment(pVal?.getPointer(this)) }
    fun get_BackupDir(pVal: CPointer<*>?): Int = checkHresult(abiIGPMBackup_13(ptr, pVal))
    fun get_BackupDir(pVal: CValuesRef<*>?): Int = memScoped { get_BackupDir(pVal?.getPointer(this)) }
    fun Delete(): Int = checkHresult(abiIGPMBackup_14(ptr))
    fun GenerateReport(gpmReportType: Int, pvarGPMProgress: CPointer<*>?, pvarGPMCancel: CPointer<*>?, ppIGPMResult: CPointer<*>?): Int = checkHresult(abiIGPMBackup_15(ptr, gpmReportType, pvarGPMProgress, pvarGPMCancel, ppIGPMResult))
    fun GenerateReport(gpmReportType: Int, pvarGPMProgress: CValuesRef<*>?, pvarGPMCancel: CValuesRef<*>?, ppIGPMResult: CValuesRef<*>?): Int = memScoped { GenerateReport(gpmReportType, pvarGPMProgress?.getPointer(this), pvarGPMCancel?.getPointer(this), ppIGPMResult?.getPointer(this)) }
    fun GenerateReportToFile(gpmReportType: Int, bstrTargetFilePath: CPointer<*>?, ppIGPMResult: CPointer<*>?): Int = checkHresult(abiIGPMBackup_16(ptr, gpmReportType, bstrTargetFilePath, ppIGPMResult))
    fun GenerateReportToFile(gpmReportType: Int, bstrTargetFilePath: CValuesRef<*>?, ppIGPMResult: CValuesRef<*>?): Int = memScoped { GenerateReportToFile(gpmReportType, bstrTargetFilePath?.getPointer(this), ppIGPMResult?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8a16a35u, 0x3b0du, 0x416bu, 0x8d024df6f95a7119uL)
    }
}

interface IGPMBackupImpl : windows.win32.system.com.IDispatchImpl {
    fun get_ID(pVal: COpaquePointer?): Int
    fun get_GPOID(pVal: COpaquePointer?): Int
    fun get_GPODomain(pVal: COpaquePointer?): Int
    fun get_GPODisplayName(pVal: COpaquePointer?): Int
    fun get_Timestamp(pVal: COpaquePointer?): Int
    fun get_Comment(pVal: COpaquePointer?): Int
    fun get_BackupDir(pVal: COpaquePointer?): Int
    fun Delete(): Int
    fun GenerateReport(gpmReportType: Int, pvarGPMProgress: COpaquePointer?, pvarGPMCancel: COpaquePointer?, ppIGPMResult: COpaquePointer?): Int
    fun GenerateReportToFile(gpmReportType: Int, bstrTargetFilePath: COpaquePointer?, ppIGPMResult: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8a16a35u, 0x3b0du, 0x416bu, 0x8d024df6f95a7119uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd8a16a35u, 0x3b0du, 0x416bu, 0x8d024df6f95a7119uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMBackupImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMBackupImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMBackupImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMBackupImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMBackupImpl).get_ID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMBackupImpl).get_GPOID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMBackupImpl).get_GPODomain(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMBackupImpl).get_GPODisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMBackupImpl).get_Timestamp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMBackupImpl).get_Comment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMBackupImpl).get_BackupDir(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IGPMBackupImpl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IGPMBackupImpl).GenerateReport(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IGPMBackupImpl).GenerateReportToFile(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIGPMBackupCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMBackupCollection_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIGPMBackupCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IGPMBackupCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(pVal: CPointer<*>?): Int = checkHresult(abiIGPMBackupCollection_7(ptr, pVal))
    fun get_Count(pVal: CValuesRef<*>?): Int = memScoped { get_Count(pVal?.getPointer(this)) }
    fun get_Item(lIndex: Int, pVal: CPointer<*>?): Int = checkHresult(abiIGPMBackupCollection_8(ptr, lIndex, pVal))
    fun get_Item(lIndex: Int, pVal: CValuesRef<*>?): Int = memScoped { get_Item(lIndex, pVal?.getPointer(this)) }
    fun get__NewEnum(ppIGPMBackup: CPointer<*>?): Int = checkHresult(abiIGPMBackupCollection_9(ptr, ppIGPMBackup))
    fun get__NewEnum(ppIGPMBackup: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppIGPMBackup?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc786fc0fu, 0x26d8u, 0x4babu, 0xa74539ca7e800cacuL)
    }
}

interface IGPMBackupCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(pVal: COpaquePointer?): Int
    fun get_Item(lIndex: Int, pVal: COpaquePointer?): Int
    fun get__NewEnum(ppIGPMBackup: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc786fc0fu, 0x26d8u, 0x4babu, 0xa74539ca7e800cacuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc786fc0fu, 0x26d8u, 0x4babu, 0xa74539ca7e800cacuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMBackupCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMBackupCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMBackupCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMBackupCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMBackupCollectionImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IGPMBackupCollectionImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMBackupCollectionImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiIGPMBackupDir_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMBackupDir_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGPMBackupDir_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IGPMBackupDir(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_BackupDirectory(pVal: CPointer<*>?): Int = checkHresult(abiIGPMBackupDir_7(ptr, pVal))
    fun get_BackupDirectory(pVal: CValuesRef<*>?): Int = memScoped { get_BackupDirectory(pVal?.getPointer(this)) }
    fun GetBackup(bstrID: CPointer<*>?, ppBackup: CPointer<*>?): Int = checkHresult(abiIGPMBackupDir_8(ptr, bstrID, ppBackup))
    fun GetBackup(bstrID: CValuesRef<*>?, ppBackup: CValuesRef<*>?): Int = memScoped { GetBackup(bstrID?.getPointer(this), ppBackup?.getPointer(this)) }
    fun SearchBackups(pIGPMSearchCriteria: CPointer<*>?, ppIGPMBackupCollection: CPointer<*>?): Int = checkHresult(abiIGPMBackupDir_9(ptr, pIGPMSearchCriteria, ppIGPMBackupCollection))
    fun SearchBackups(pIGPMSearchCriteria: CValuesRef<*>?, ppIGPMBackupCollection: CValuesRef<*>?): Int = memScoped { SearchBackups(pIGPMSearchCriteria?.getPointer(this), ppIGPMBackupCollection?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb1568bedu, 0xa93u, 0x4accu, 0x810fafe7081019b9uL)
    }
}

interface IGPMBackupDirImpl : windows.win32.system.com.IDispatchImpl {
    fun get_BackupDirectory(pVal: COpaquePointer?): Int
    fun GetBackup(bstrID: COpaquePointer?, ppBackup: COpaquePointer?): Int
    fun SearchBackups(pIGPMSearchCriteria: COpaquePointer?, ppIGPMBackupCollection: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb1568bedu, 0xa93u, 0x4accu, 0x810fafe7081019b9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb1568bedu, 0xa93u, 0x4accu, 0x810fafe7081019b9uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMBackupDirImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMBackupDirImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMBackupDirImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMBackupDirImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMBackupDirImpl).get_BackupDirectory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMBackupDirImpl).GetBackup(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMBackupDirImpl).SearchBackups(a0, a1) } },
            ))
        }
    }
}

private fun abiIGPMBackupDirEx_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMBackupDirEx_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMBackupDirEx_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGPMBackupDirEx_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IGPMBackupDirEx(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_BackupDir(pbstrBackupDir: CPointer<*>?): Int = checkHresult(abiIGPMBackupDirEx_7(ptr, pbstrBackupDir))
    fun get_BackupDir(pbstrBackupDir: CValuesRef<*>?): Int = memScoped { get_BackupDir(pbstrBackupDir?.getPointer(this)) }
    fun get_BackupType(pgpmBackupType: CPointer<*>?): Int = checkHresult(abiIGPMBackupDirEx_8(ptr, pgpmBackupType))
    fun get_BackupType(pgpmBackupType: CValuesRef<*>?): Int = memScoped { get_BackupType(pgpmBackupType?.getPointer(this)) }
    fun GetBackup(bstrID: CPointer<*>?, pvarBackup: CPointer<*>?): Int = checkHresult(abiIGPMBackupDirEx_9(ptr, bstrID, pvarBackup))
    fun GetBackup(bstrID: CValuesRef<*>?, pvarBackup: CValuesRef<*>?): Int = memScoped { GetBackup(bstrID?.getPointer(this), pvarBackup?.getPointer(this)) }
    fun SearchBackups(pIGPMSearchCriteria: CPointer<*>?, pvarBackupCollection: CPointer<*>?): Int = checkHresult(abiIGPMBackupDirEx_10(ptr, pIGPMSearchCriteria, pvarBackupCollection))
    fun SearchBackups(pIGPMSearchCriteria: CValuesRef<*>?, pvarBackupCollection: CValuesRef<*>?): Int = memScoped { SearchBackups(pIGPMSearchCriteria?.getPointer(this), pvarBackupCollection?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf8dc55edu, 0x3ba0u, 0x4864u, 0xaad4d365189ee1d5uL)
    }
}

interface IGPMBackupDirExImpl : windows.win32.system.com.IDispatchImpl {
    fun get_BackupDir(pbstrBackupDir: COpaquePointer?): Int
    fun get_BackupType(pgpmBackupType: COpaquePointer?): Int
    fun GetBackup(bstrID: COpaquePointer?, pvarBackup: COpaquePointer?): Int
    fun SearchBackups(pIGPMSearchCriteria: COpaquePointer?, pvarBackupCollection: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf8dc55edu, 0x3ba0u, 0x4864u, 0xaad4d365189ee1d5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf8dc55edu, 0x3ba0u, 0x4864u, 0xaad4d365189ee1d5uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMBackupDirExImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMBackupDirExImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMBackupDirExImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMBackupDirExImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMBackupDirExImpl).get_BackupDir(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMBackupDirExImpl).get_BackupType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMBackupDirExImpl).GetBackup(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMBackupDirExImpl).SearchBackups(a0, a1) } },
            ))
        }
    }
}

private fun abiIGPMCSECollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMCSECollection_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIGPMCSECollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IGPMCSECollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(pVal: CPointer<*>?): Int = checkHresult(abiIGPMCSECollection_7(ptr, pVal))
    fun get_Count(pVal: CValuesRef<*>?): Int = memScoped { get_Count(pVal?.getPointer(this)) }
    fun get_Item(lIndex: Int, pVal: CPointer<*>?): Int = checkHresult(abiIGPMCSECollection_8(ptr, lIndex, pVal))
    fun get_Item(lIndex: Int, pVal: CValuesRef<*>?): Int = memScoped { get_Item(lIndex, pVal?.getPointer(this)) }
    fun get__NewEnum(ppIGPMCSEs: CPointer<*>?): Int = checkHresult(abiIGPMCSECollection_9(ptr, ppIGPMCSEs))
    fun get__NewEnum(ppIGPMCSEs: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppIGPMCSEs?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e52a97du, 0xa4au, 0x4a6fu, 0x85db201622455da0uL)
    }
}

interface IGPMCSECollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(pVal: COpaquePointer?): Int
    fun get_Item(lIndex: Int, pVal: COpaquePointer?): Int
    fun get__NewEnum(ppIGPMCSEs: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e52a97du, 0xa4au, 0x4a6fu, 0x85db201622455da0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2e52a97du, 0xa4au, 0x4a6fu, 0x85db201622455da0uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMCSECollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMCSECollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMCSECollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMCSECollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMCSECollectionImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IGPMCSECollectionImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMCSECollectionImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiIGPMClientSideExtension_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMClientSideExtension_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMClientSideExtension_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMClientSideExtension_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IGPMClientSideExtension(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_ID(pVal: CPointer<*>?): Int = checkHresult(abiIGPMClientSideExtension_7(ptr, pVal))
    fun get_ID(pVal: CValuesRef<*>?): Int = memScoped { get_ID(pVal?.getPointer(this)) }
    fun get_DisplayName(pVal: CPointer<*>?): Int = checkHresult(abiIGPMClientSideExtension_8(ptr, pVal))
    fun get_DisplayName(pVal: CValuesRef<*>?): Int = memScoped { get_DisplayName(pVal?.getPointer(this)) }
    fun IsUserEnabled(pvbEnabled: CPointer<*>?): Int = checkHresult(abiIGPMClientSideExtension_9(ptr, pvbEnabled))
    fun IsUserEnabled(pvbEnabled: CValuesRef<*>?): Int = memScoped { IsUserEnabled(pvbEnabled?.getPointer(this)) }
    fun IsComputerEnabled(pvbEnabled: CPointer<*>?): Int = checkHresult(abiIGPMClientSideExtension_10(ptr, pvbEnabled))
    fun IsComputerEnabled(pvbEnabled: CValuesRef<*>?): Int = memScoped { IsComputerEnabled(pvbEnabled?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69da7488u, 0xb8dbu, 0x415eu, 0x9266901be4d49928uL)
    }
}

interface IGPMClientSideExtensionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_ID(pVal: COpaquePointer?): Int
    fun get_DisplayName(pVal: COpaquePointer?): Int
    fun IsUserEnabled(pvbEnabled: COpaquePointer?): Int
    fun IsComputerEnabled(pvbEnabled: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69da7488u, 0xb8dbu, 0x415eu, 0x9266901be4d49928uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x69da7488u, 0xb8dbu, 0x415eu, 0x9266901be4d49928uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMClientSideExtensionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMClientSideExtensionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMClientSideExtensionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMClientSideExtensionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMClientSideExtensionImpl).get_ID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMClientSideExtensionImpl).get_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMClientSideExtensionImpl).IsUserEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMClientSideExtensionImpl).IsComputerEnabled(a0) } },
            ))
        }
    }
}

private fun abiIGPMConstants_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_41(self: COpaquePointer?, a0: Short, a1: Short, a2: Short, a3: Short, a4: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), a3.toInt(), address(a4))

private fun abiIGPMConstants_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_50(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_52(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_53(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_54(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_55(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_56(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_57(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_58(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 58).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_59(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_60(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 60).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_61(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 61).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_62(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 62).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_63(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 63).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_64(self: COpaquePointer?, a0: Short, a1: CPointer<*>?): Int = method(self, 64).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIGPMConstants_65(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 65).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants_66(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 66).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IGPMConstants(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_PermGPOApply(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_7(ptr, pVal))
    fun get_PermGPOApply(pVal: CValuesRef<*>?): Int = memScoped { get_PermGPOApply(pVal?.getPointer(this)) }
    fun get_PermGPORead(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_8(ptr, pVal))
    fun get_PermGPORead(pVal: CValuesRef<*>?): Int = memScoped { get_PermGPORead(pVal?.getPointer(this)) }
    fun get_PermGPOEdit(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_9(ptr, pVal))
    fun get_PermGPOEdit(pVal: CValuesRef<*>?): Int = memScoped { get_PermGPOEdit(pVal?.getPointer(this)) }
    fun get_PermGPOEditSecurityAndDelete(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_10(ptr, pVal))
    fun get_PermGPOEditSecurityAndDelete(pVal: CValuesRef<*>?): Int = memScoped { get_PermGPOEditSecurityAndDelete(pVal?.getPointer(this)) }
    fun get_PermGPOCustom(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_11(ptr, pVal))
    fun get_PermGPOCustom(pVal: CValuesRef<*>?): Int = memScoped { get_PermGPOCustom(pVal?.getPointer(this)) }
    fun get_PermWMIFilterEdit(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_12(ptr, pVal))
    fun get_PermWMIFilterEdit(pVal: CValuesRef<*>?): Int = memScoped { get_PermWMIFilterEdit(pVal?.getPointer(this)) }
    fun get_PermWMIFilterFullControl(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_13(ptr, pVal))
    fun get_PermWMIFilterFullControl(pVal: CValuesRef<*>?): Int = memScoped { get_PermWMIFilterFullControl(pVal?.getPointer(this)) }
    fun get_PermWMIFilterCustom(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_14(ptr, pVal))
    fun get_PermWMIFilterCustom(pVal: CValuesRef<*>?): Int = memScoped { get_PermWMIFilterCustom(pVal?.getPointer(this)) }
    fun get_PermSOMLink(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_15(ptr, pVal))
    fun get_PermSOMLink(pVal: CValuesRef<*>?): Int = memScoped { get_PermSOMLink(pVal?.getPointer(this)) }
    fun get_PermSOMLogging(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_16(ptr, pVal))
    fun get_PermSOMLogging(pVal: CValuesRef<*>?): Int = memScoped { get_PermSOMLogging(pVal?.getPointer(this)) }
    fun get_PermSOMPlanning(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_17(ptr, pVal))
    fun get_PermSOMPlanning(pVal: CValuesRef<*>?): Int = memScoped { get_PermSOMPlanning(pVal?.getPointer(this)) }
    fun get_PermSOMGPOCreate(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_18(ptr, pVal))
    fun get_PermSOMGPOCreate(pVal: CValuesRef<*>?): Int = memScoped { get_PermSOMGPOCreate(pVal?.getPointer(this)) }
    fun get_PermSOMWMICreate(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_19(ptr, pVal))
    fun get_PermSOMWMICreate(pVal: CValuesRef<*>?): Int = memScoped { get_PermSOMWMICreate(pVal?.getPointer(this)) }
    fun get_PermSOMWMIFullControl(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_20(ptr, pVal))
    fun get_PermSOMWMIFullControl(pVal: CValuesRef<*>?): Int = memScoped { get_PermSOMWMIFullControl(pVal?.getPointer(this)) }
    fun get_SearchPropertyGPOPermissions(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_21(ptr, pVal))
    fun get_SearchPropertyGPOPermissions(pVal: CValuesRef<*>?): Int = memScoped { get_SearchPropertyGPOPermissions(pVal?.getPointer(this)) }
    fun get_SearchPropertyGPOEffectivePermissions(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_22(ptr, pVal))
    fun get_SearchPropertyGPOEffectivePermissions(pVal: CValuesRef<*>?): Int = memScoped { get_SearchPropertyGPOEffectivePermissions(pVal?.getPointer(this)) }
    fun get_SearchPropertyGPODisplayName(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_23(ptr, pVal))
    fun get_SearchPropertyGPODisplayName(pVal: CValuesRef<*>?): Int = memScoped { get_SearchPropertyGPODisplayName(pVal?.getPointer(this)) }
    fun get_SearchPropertyGPOWMIFilter(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_24(ptr, pVal))
    fun get_SearchPropertyGPOWMIFilter(pVal: CValuesRef<*>?): Int = memScoped { get_SearchPropertyGPOWMIFilter(pVal?.getPointer(this)) }
    fun get_SearchPropertyGPOID(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_25(ptr, pVal))
    fun get_SearchPropertyGPOID(pVal: CValuesRef<*>?): Int = memScoped { get_SearchPropertyGPOID(pVal?.getPointer(this)) }
    fun get_SearchPropertyGPOComputerExtensions(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_26(ptr, pVal))
    fun get_SearchPropertyGPOComputerExtensions(pVal: CValuesRef<*>?): Int = memScoped { get_SearchPropertyGPOComputerExtensions(pVal?.getPointer(this)) }
    fun get_SearchPropertyGPOUserExtensions(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_27(ptr, pVal))
    fun get_SearchPropertyGPOUserExtensions(pVal: CValuesRef<*>?): Int = memScoped { get_SearchPropertyGPOUserExtensions(pVal?.getPointer(this)) }
    fun get_SearchPropertySOMLinks(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_28(ptr, pVal))
    fun get_SearchPropertySOMLinks(pVal: CValuesRef<*>?): Int = memScoped { get_SearchPropertySOMLinks(pVal?.getPointer(this)) }
    fun get_SearchPropertyGPODomain(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_29(ptr, pVal))
    fun get_SearchPropertyGPODomain(pVal: CValuesRef<*>?): Int = memScoped { get_SearchPropertyGPODomain(pVal?.getPointer(this)) }
    fun get_SearchPropertyBackupMostRecent(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_30(ptr, pVal))
    fun get_SearchPropertyBackupMostRecent(pVal: CValuesRef<*>?): Int = memScoped { get_SearchPropertyBackupMostRecent(pVal?.getPointer(this)) }
    fun get_SearchOpEquals(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_31(ptr, pVal))
    fun get_SearchOpEquals(pVal: CValuesRef<*>?): Int = memScoped { get_SearchOpEquals(pVal?.getPointer(this)) }
    fun get_SearchOpContains(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_32(ptr, pVal))
    fun get_SearchOpContains(pVal: CValuesRef<*>?): Int = memScoped { get_SearchOpContains(pVal?.getPointer(this)) }
    fun get_SearchOpNotContains(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_33(ptr, pVal))
    fun get_SearchOpNotContains(pVal: CValuesRef<*>?): Int = memScoped { get_SearchOpNotContains(pVal?.getPointer(this)) }
    fun get_SearchOpNotEquals(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_34(ptr, pVal))
    fun get_SearchOpNotEquals(pVal: CValuesRef<*>?): Int = memScoped { get_SearchOpNotEquals(pVal?.getPointer(this)) }
    fun get_UsePDC(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_35(ptr, pVal))
    fun get_UsePDC(pVal: CValuesRef<*>?): Int = memScoped { get_UsePDC(pVal?.getPointer(this)) }
    fun get_UseAnyDC(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_36(ptr, pVal))
    fun get_UseAnyDC(pVal: CValuesRef<*>?): Int = memScoped { get_UseAnyDC(pVal?.getPointer(this)) }
    fun get_DoNotUseW2KDC(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_37(ptr, pVal))
    fun get_DoNotUseW2KDC(pVal: CValuesRef<*>?): Int = memScoped { get_DoNotUseW2KDC(pVal?.getPointer(this)) }
    fun get_SOMSite(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_38(ptr, pVal))
    fun get_SOMSite(pVal: CValuesRef<*>?): Int = memScoped { get_SOMSite(pVal?.getPointer(this)) }
    fun get_SOMDomain(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_39(ptr, pVal))
    fun get_SOMDomain(pVal: CValuesRef<*>?): Int = memScoped { get_SOMDomain(pVal?.getPointer(this)) }
    fun get_SOMOU(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_40(ptr, pVal))
    fun get_SOMOU(pVal: CValuesRef<*>?): Int = memScoped { get_SOMOU(pVal?.getPointer(this)) }
    fun get_SecurityFlags(vbOwner: Short, vbGroup: Short, vbDACL: Short, vbSACL: Short, pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_41(ptr, vbOwner, vbGroup, vbDACL, vbSACL, pVal))
    fun get_SecurityFlags(vbOwner: Short, vbGroup: Short, vbDACL: Short, vbSACL: Short, pVal: CValuesRef<*>?): Int = memScoped { get_SecurityFlags(vbOwner, vbGroup, vbDACL, vbSACL, pVal?.getPointer(this)) }
    fun get_DoNotValidateDC(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_42(ptr, pVal))
    fun get_DoNotValidateDC(pVal: CValuesRef<*>?): Int = memScoped { get_DoNotValidateDC(pVal?.getPointer(this)) }
    fun get_ReportHTML(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_43(ptr, pVal))
    fun get_ReportHTML(pVal: CValuesRef<*>?): Int = memScoped { get_ReportHTML(pVal?.getPointer(this)) }
    fun get_ReportXML(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_44(ptr, pVal))
    fun get_ReportXML(pVal: CValuesRef<*>?): Int = memScoped { get_ReportXML(pVal?.getPointer(this)) }
    fun get_RSOPModeUnknown(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_45(ptr, pVal))
    fun get_RSOPModeUnknown(pVal: CValuesRef<*>?): Int = memScoped { get_RSOPModeUnknown(pVal?.getPointer(this)) }
    fun get_RSOPModePlanning(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_46(ptr, pVal))
    fun get_RSOPModePlanning(pVal: CValuesRef<*>?): Int = memScoped { get_RSOPModePlanning(pVal?.getPointer(this)) }
    fun get_RSOPModeLogging(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_47(ptr, pVal))
    fun get_RSOPModeLogging(pVal: CValuesRef<*>?): Int = memScoped { get_RSOPModeLogging(pVal?.getPointer(this)) }
    fun get_EntryTypeUser(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_48(ptr, pVal))
    fun get_EntryTypeUser(pVal: CValuesRef<*>?): Int = memScoped { get_EntryTypeUser(pVal?.getPointer(this)) }
    fun get_EntryTypeComputer(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_49(ptr, pVal))
    fun get_EntryTypeComputer(pVal: CValuesRef<*>?): Int = memScoped { get_EntryTypeComputer(pVal?.getPointer(this)) }
    fun get_EntryTypeLocalGroup(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_50(ptr, pVal))
    fun get_EntryTypeLocalGroup(pVal: CValuesRef<*>?): Int = memScoped { get_EntryTypeLocalGroup(pVal?.getPointer(this)) }
    fun get_EntryTypeGlobalGroup(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_51(ptr, pVal))
    fun get_EntryTypeGlobalGroup(pVal: CValuesRef<*>?): Int = memScoped { get_EntryTypeGlobalGroup(pVal?.getPointer(this)) }
    fun get_EntryTypeUniversalGroup(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_52(ptr, pVal))
    fun get_EntryTypeUniversalGroup(pVal: CValuesRef<*>?): Int = memScoped { get_EntryTypeUniversalGroup(pVal?.getPointer(this)) }
    fun get_EntryTypeUNCPath(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_53(ptr, pVal))
    fun get_EntryTypeUNCPath(pVal: CValuesRef<*>?): Int = memScoped { get_EntryTypeUNCPath(pVal?.getPointer(this)) }
    fun get_EntryTypeUnknown(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_54(ptr, pVal))
    fun get_EntryTypeUnknown(pVal: CValuesRef<*>?): Int = memScoped { get_EntryTypeUnknown(pVal?.getPointer(this)) }
    fun get_DestinationOptionSameAsSource(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_55(ptr, pVal))
    fun get_DestinationOptionSameAsSource(pVal: CValuesRef<*>?): Int = memScoped { get_DestinationOptionSameAsSource(pVal?.getPointer(this)) }
    fun get_DestinationOptionNone(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_56(ptr, pVal))
    fun get_DestinationOptionNone(pVal: CValuesRef<*>?): Int = memScoped { get_DestinationOptionNone(pVal?.getPointer(this)) }
    fun get_DestinationOptionByRelativeName(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_57(ptr, pVal))
    fun get_DestinationOptionByRelativeName(pVal: CValuesRef<*>?): Int = memScoped { get_DestinationOptionByRelativeName(pVal?.getPointer(this)) }
    fun get_DestinationOptionSet(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_58(ptr, pVal))
    fun get_DestinationOptionSet(pVal: CValuesRef<*>?): Int = memScoped { get_DestinationOptionSet(pVal?.getPointer(this)) }
    fun get_MigrationTableOnly(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_59(ptr, pVal))
    fun get_MigrationTableOnly(pVal: CValuesRef<*>?): Int = memScoped { get_MigrationTableOnly(pVal?.getPointer(this)) }
    fun get_ProcessSecurity(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_60(ptr, pVal))
    fun get_ProcessSecurity(pVal: CValuesRef<*>?): Int = memScoped { get_ProcessSecurity(pVal?.getPointer(this)) }
    fun get_RsopLoggingNoComputer(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_61(ptr, pVal))
    fun get_RsopLoggingNoComputer(pVal: CValuesRef<*>?): Int = memScoped { get_RsopLoggingNoComputer(pVal?.getPointer(this)) }
    fun get_RsopLoggingNoUser(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_62(ptr, pVal))
    fun get_RsopLoggingNoUser(pVal: CValuesRef<*>?): Int = memScoped { get_RsopLoggingNoUser(pVal?.getPointer(this)) }
    fun get_RsopPlanningAssumeSlowLink(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_63(ptr, pVal))
    fun get_RsopPlanningAssumeSlowLink(pVal: CValuesRef<*>?): Int = memScoped { get_RsopPlanningAssumeSlowLink(pVal?.getPointer(this)) }
    fun get_RsopPlanningLoopbackOption(vbMerge: Short, pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_64(ptr, vbMerge, pVal))
    fun get_RsopPlanningLoopbackOption(vbMerge: Short, pVal: CValuesRef<*>?): Int = memScoped { get_RsopPlanningLoopbackOption(vbMerge, pVal?.getPointer(this)) }
    fun get_RsopPlanningAssumeUserWQLFilterTrue(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_65(ptr, pVal))
    fun get_RsopPlanningAssumeUserWQLFilterTrue(pVal: CValuesRef<*>?): Int = memScoped { get_RsopPlanningAssumeUserWQLFilterTrue(pVal?.getPointer(this)) }
    fun get_RsopPlanningAssumeCompWQLFilterTrue(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants_66(ptr, pVal))
    fun get_RsopPlanningAssumeCompWQLFilterTrue(pVal: CValuesRef<*>?): Int = memScoped { get_RsopPlanningAssumeCompWQLFilterTrue(pVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50ef73e6u, 0xd35cu, 0x4c8du, 0xbe637ea5d2aac5c4uL)
    }
}

interface IGPMConstantsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_PermGPOApply(pVal: COpaquePointer?): Int
    fun get_PermGPORead(pVal: COpaquePointer?): Int
    fun get_PermGPOEdit(pVal: COpaquePointer?): Int
    fun get_PermGPOEditSecurityAndDelete(pVal: COpaquePointer?): Int
    fun get_PermGPOCustom(pVal: COpaquePointer?): Int
    fun get_PermWMIFilterEdit(pVal: COpaquePointer?): Int
    fun get_PermWMIFilterFullControl(pVal: COpaquePointer?): Int
    fun get_PermWMIFilterCustom(pVal: COpaquePointer?): Int
    fun get_PermSOMLink(pVal: COpaquePointer?): Int
    fun get_PermSOMLogging(pVal: COpaquePointer?): Int
    fun get_PermSOMPlanning(pVal: COpaquePointer?): Int
    fun get_PermSOMGPOCreate(pVal: COpaquePointer?): Int
    fun get_PermSOMWMICreate(pVal: COpaquePointer?): Int
    fun get_PermSOMWMIFullControl(pVal: COpaquePointer?): Int
    fun get_SearchPropertyGPOPermissions(pVal: COpaquePointer?): Int
    fun get_SearchPropertyGPOEffectivePermissions(pVal: COpaquePointer?): Int
    fun get_SearchPropertyGPODisplayName(pVal: COpaquePointer?): Int
    fun get_SearchPropertyGPOWMIFilter(pVal: COpaquePointer?): Int
    fun get_SearchPropertyGPOID(pVal: COpaquePointer?): Int
    fun get_SearchPropertyGPOComputerExtensions(pVal: COpaquePointer?): Int
    fun get_SearchPropertyGPOUserExtensions(pVal: COpaquePointer?): Int
    fun get_SearchPropertySOMLinks(pVal: COpaquePointer?): Int
    fun get_SearchPropertyGPODomain(pVal: COpaquePointer?): Int
    fun get_SearchPropertyBackupMostRecent(pVal: COpaquePointer?): Int
    fun get_SearchOpEquals(pVal: COpaquePointer?): Int
    fun get_SearchOpContains(pVal: COpaquePointer?): Int
    fun get_SearchOpNotContains(pVal: COpaquePointer?): Int
    fun get_SearchOpNotEquals(pVal: COpaquePointer?): Int
    fun get_UsePDC(pVal: COpaquePointer?): Int
    fun get_UseAnyDC(pVal: COpaquePointer?): Int
    fun get_DoNotUseW2KDC(pVal: COpaquePointer?): Int
    fun get_SOMSite(pVal: COpaquePointer?): Int
    fun get_SOMDomain(pVal: COpaquePointer?): Int
    fun get_SOMOU(pVal: COpaquePointer?): Int
    fun get_SecurityFlags(vbOwner: Short, vbGroup: Short, vbDACL: Short, vbSACL: Short, pVal: COpaquePointer?): Int
    fun get_DoNotValidateDC(pVal: COpaquePointer?): Int
    fun get_ReportHTML(pVal: COpaquePointer?): Int
    fun get_ReportXML(pVal: COpaquePointer?): Int
    fun get_RSOPModeUnknown(pVal: COpaquePointer?): Int
    fun get_RSOPModePlanning(pVal: COpaquePointer?): Int
    fun get_RSOPModeLogging(pVal: COpaquePointer?): Int
    fun get_EntryTypeUser(pVal: COpaquePointer?): Int
    fun get_EntryTypeComputer(pVal: COpaquePointer?): Int
    fun get_EntryTypeLocalGroup(pVal: COpaquePointer?): Int
    fun get_EntryTypeGlobalGroup(pVal: COpaquePointer?): Int
    fun get_EntryTypeUniversalGroup(pVal: COpaquePointer?): Int
    fun get_EntryTypeUNCPath(pVal: COpaquePointer?): Int
    fun get_EntryTypeUnknown(pVal: COpaquePointer?): Int
    fun get_DestinationOptionSameAsSource(pVal: COpaquePointer?): Int
    fun get_DestinationOptionNone(pVal: COpaquePointer?): Int
    fun get_DestinationOptionByRelativeName(pVal: COpaquePointer?): Int
    fun get_DestinationOptionSet(pVal: COpaquePointer?): Int
    fun get_MigrationTableOnly(pVal: COpaquePointer?): Int
    fun get_ProcessSecurity(pVal: COpaquePointer?): Int
    fun get_RsopLoggingNoComputer(pVal: COpaquePointer?): Int
    fun get_RsopLoggingNoUser(pVal: COpaquePointer?): Int
    fun get_RsopPlanningAssumeSlowLink(pVal: COpaquePointer?): Int
    fun get_RsopPlanningLoopbackOption(vbMerge: Short, pVal: COpaquePointer?): Int
    fun get_RsopPlanningAssumeUserWQLFilterTrue(pVal: COpaquePointer?): Int
    fun get_RsopPlanningAssumeCompWQLFilterTrue(pVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50ef73e6u, 0xd35cu, 0x4c8du, 0xbe637ea5d2aac5c4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x50ef73e6u, 0xd35cu, 0x4c8du, 0xbe637ea5d2aac5c4uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_PermGPOApply(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_PermGPORead(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_PermGPOEdit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_PermGPOEditSecurityAndDelete(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_PermGPOCustom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_PermWMIFilterEdit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_PermWMIFilterFullControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_PermWMIFilterCustom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_PermSOMLink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_PermSOMLogging(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_PermSOMPlanning(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_PermSOMGPOCreate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_PermSOMWMICreate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_PermSOMWMIFullControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_SearchPropertyGPOPermissions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_SearchPropertyGPOEffectivePermissions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_SearchPropertyGPODisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_SearchPropertyGPOWMIFilter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_SearchPropertyGPOID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_SearchPropertyGPOComputerExtensions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_SearchPropertyGPOUserExtensions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_SearchPropertySOMLinks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_SearchPropertyGPODomain(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_SearchPropertyBackupMostRecent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_SearchOpEquals(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_SearchOpContains(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_SearchOpNotContains(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_SearchOpNotEquals(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_UsePDC(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_UseAnyDC(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_DoNotUseW2KDC(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_SOMSite(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_SOMDomain(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_SOMOU(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: Short, a2: Short, a3: Short, a4: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_SecurityFlags(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_DoNotValidateDC(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_ReportHTML(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_ReportXML(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_RSOPModeUnknown(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_RSOPModePlanning(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_RSOPModeLogging(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_EntryTypeUser(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_EntryTypeComputer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_EntryTypeLocalGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_EntryTypeGlobalGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_EntryTypeUniversalGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_EntryTypeUNCPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_EntryTypeUnknown(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_DestinationOptionSameAsSource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_DestinationOptionNone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_DestinationOptionByRelativeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_DestinationOptionSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_MigrationTableOnly(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_ProcessSecurity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_RsopLoggingNoComputer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_RsopLoggingNoUser(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_RsopPlanningAssumeSlowLink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_RsopPlanningLoopbackOption(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_RsopPlanningAssumeUserWQLFilterTrue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstantsImpl).get_RsopPlanningAssumeCompWQLFilterTrue(a0) } },
            ))
        }
    }
}

private fun abiIGPMConstants2_67(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 67).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants2_68(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 68).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants2_69(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 69).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants2_70(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 70).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants2_71(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 71).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants2_72(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 72).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants2_73(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 73).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants2_74(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 74).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants2_75(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 75).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants2_76(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 76).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants2_77(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 77).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants2_78(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 78).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants2_79(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 79).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants2_80(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 80).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMConstants2_81(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 81).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IGPMConstants2(ptr: COpaquePointer) : IGPMConstants(ptr) {
    fun get_BackupTypeGPO(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants2_67(ptr, pVal))
    fun get_BackupTypeGPO(pVal: CValuesRef<*>?): Int = memScoped { get_BackupTypeGPO(pVal?.getPointer(this)) }
    fun get_BackupTypeStarterGPO(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants2_68(ptr, pVal))
    fun get_BackupTypeStarterGPO(pVal: CValuesRef<*>?): Int = memScoped { get_BackupTypeStarterGPO(pVal?.getPointer(this)) }
    fun get_StarterGPOTypeSystem(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants2_69(ptr, pVal))
    fun get_StarterGPOTypeSystem(pVal: CValuesRef<*>?): Int = memScoped { get_StarterGPOTypeSystem(pVal?.getPointer(this)) }
    fun get_StarterGPOTypeCustom(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants2_70(ptr, pVal))
    fun get_StarterGPOTypeCustom(pVal: CValuesRef<*>?): Int = memScoped { get_StarterGPOTypeCustom(pVal?.getPointer(this)) }
    fun get_SearchPropertyStarterGPOPermissions(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants2_71(ptr, pVal))
    fun get_SearchPropertyStarterGPOPermissions(pVal: CValuesRef<*>?): Int = memScoped { get_SearchPropertyStarterGPOPermissions(pVal?.getPointer(this)) }
    fun get_SearchPropertyStarterGPOEffectivePermissions(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants2_72(ptr, pVal))
    fun get_SearchPropertyStarterGPOEffectivePermissions(pVal: CValuesRef<*>?): Int = memScoped { get_SearchPropertyStarterGPOEffectivePermissions(pVal?.getPointer(this)) }
    fun get_SearchPropertyStarterGPODisplayName(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants2_73(ptr, pVal))
    fun get_SearchPropertyStarterGPODisplayName(pVal: CValuesRef<*>?): Int = memScoped { get_SearchPropertyStarterGPODisplayName(pVal?.getPointer(this)) }
    fun get_SearchPropertyStarterGPOID(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants2_74(ptr, pVal))
    fun get_SearchPropertyStarterGPOID(pVal: CValuesRef<*>?): Int = memScoped { get_SearchPropertyStarterGPOID(pVal?.getPointer(this)) }
    fun get_SearchPropertyStarterGPODomain(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants2_75(ptr, pVal))
    fun get_SearchPropertyStarterGPODomain(pVal: CValuesRef<*>?): Int = memScoped { get_SearchPropertyStarterGPODomain(pVal?.getPointer(this)) }
    fun get_PermStarterGPORead(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants2_76(ptr, pVal))
    fun get_PermStarterGPORead(pVal: CValuesRef<*>?): Int = memScoped { get_PermStarterGPORead(pVal?.getPointer(this)) }
    fun get_PermStarterGPOEdit(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants2_77(ptr, pVal))
    fun get_PermStarterGPOEdit(pVal: CValuesRef<*>?): Int = memScoped { get_PermStarterGPOEdit(pVal?.getPointer(this)) }
    fun get_PermStarterGPOFullControl(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants2_78(ptr, pVal))
    fun get_PermStarterGPOFullControl(pVal: CValuesRef<*>?): Int = memScoped { get_PermStarterGPOFullControl(pVal?.getPointer(this)) }
    fun get_PermStarterGPOCustom(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants2_79(ptr, pVal))
    fun get_PermStarterGPOCustom(pVal: CValuesRef<*>?): Int = memScoped { get_PermStarterGPOCustom(pVal?.getPointer(this)) }
    fun get_ReportLegacy(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants2_80(ptr, pVal))
    fun get_ReportLegacy(pVal: CValuesRef<*>?): Int = memScoped { get_ReportLegacy(pVal?.getPointer(this)) }
    fun get_ReportComments(pVal: CPointer<*>?): Int = checkHresult(abiIGPMConstants2_81(ptr, pVal))
    fun get_ReportComments(pVal: CValuesRef<*>?): Int = memScoped { get_ReportComments(pVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5ae21b0u, 0xac09u, 0x4032u, 0xa26f9e7da786dc19uL)
    }
}

interface IGPMConstants2Impl : IGPMConstantsImpl {
    fun get_BackupTypeGPO(pVal: COpaquePointer?): Int
    fun get_BackupTypeStarterGPO(pVal: COpaquePointer?): Int
    fun get_StarterGPOTypeSystem(pVal: COpaquePointer?): Int
    fun get_StarterGPOTypeCustom(pVal: COpaquePointer?): Int
    fun get_SearchPropertyStarterGPOPermissions(pVal: COpaquePointer?): Int
    fun get_SearchPropertyStarterGPOEffectivePermissions(pVal: COpaquePointer?): Int
    fun get_SearchPropertyStarterGPODisplayName(pVal: COpaquePointer?): Int
    fun get_SearchPropertyStarterGPOID(pVal: COpaquePointer?): Int
    fun get_SearchPropertyStarterGPODomain(pVal: COpaquePointer?): Int
    fun get_PermStarterGPORead(pVal: COpaquePointer?): Int
    fun get_PermStarterGPOEdit(pVal: COpaquePointer?): Int
    fun get_PermStarterGPOFullControl(pVal: COpaquePointer?): Int
    fun get_PermStarterGPOCustom(pVal: COpaquePointer?): Int
    fun get_ReportLegacy(pVal: COpaquePointer?): Int
    fun get_ReportComments(pVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5ae21b0u, 0xac09u, 0x4032u, 0xa26f9e7da786dc19uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5ae21b0u, 0xac09u, 0x4032u, 0xa26f9e7da786dc19uL), guidOf(0x50ef73e6u, 0xd35cu, 0x4c8du, 0xbe637ea5d2aac5c4uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_PermGPOApply(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_PermGPORead(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_PermGPOEdit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_PermGPOEditSecurityAndDelete(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_PermGPOCustom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_PermWMIFilterEdit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_PermWMIFilterFullControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_PermWMIFilterCustom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_PermSOMLink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_PermSOMLogging(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_PermSOMPlanning(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_PermSOMGPOCreate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_PermSOMWMICreate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_PermSOMWMIFullControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_SearchPropertyGPOPermissions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_SearchPropertyGPOEffectivePermissions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_SearchPropertyGPODisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_SearchPropertyGPOWMIFilter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_SearchPropertyGPOID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_SearchPropertyGPOComputerExtensions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_SearchPropertyGPOUserExtensions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_SearchPropertySOMLinks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_SearchPropertyGPODomain(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_SearchPropertyBackupMostRecent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_SearchOpEquals(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_SearchOpContains(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_SearchOpNotContains(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_SearchOpNotEquals(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_UsePDC(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_UseAnyDC(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_DoNotUseW2KDC(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_SOMSite(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_SOMDomain(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_SOMOU(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: Short, a2: Short, a3: Short, a4: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_SecurityFlags(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_DoNotValidateDC(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_ReportHTML(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_ReportXML(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_RSOPModeUnknown(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_RSOPModePlanning(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_RSOPModeLogging(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_EntryTypeUser(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_EntryTypeComputer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_EntryTypeLocalGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_EntryTypeGlobalGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_EntryTypeUniversalGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_EntryTypeUNCPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_EntryTypeUnknown(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_DestinationOptionSameAsSource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_DestinationOptionNone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_DestinationOptionByRelativeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_DestinationOptionSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_MigrationTableOnly(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_ProcessSecurity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_RsopLoggingNoComputer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_RsopLoggingNoUser(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_RsopPlanningAssumeSlowLink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_RsopPlanningLoopbackOption(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_RsopPlanningAssumeUserWQLFilterTrue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_RsopPlanningAssumeCompWQLFilterTrue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_BackupTypeGPO(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_BackupTypeStarterGPO(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_StarterGPOTypeSystem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_StarterGPOTypeCustom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_SearchPropertyStarterGPOPermissions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_SearchPropertyStarterGPOEffectivePermissions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_SearchPropertyStarterGPODisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_SearchPropertyStarterGPOID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_SearchPropertyStarterGPODomain(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_PermStarterGPORead(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_PermStarterGPOEdit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_PermStarterGPOFullControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_PermStarterGPOCustom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_ReportLegacy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMConstants2Impl).get_ReportComments(a0) } },
            ))
        }
    }
}

private fun abiIGPMDomain_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMDomain_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMDomain_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMDomain_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGPMDomain_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGPMDomain_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3), address(a4))

private fun abiIGPMDomain_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGPMDomain_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGPMDomain_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGPMDomain_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IGPMDomain(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_DomainController(pVal: CPointer<*>?): Int = checkHresult(abiIGPMDomain_7(ptr, pVal))
    fun get_DomainController(pVal: CValuesRef<*>?): Int = memScoped { get_DomainController(pVal?.getPointer(this)) }
    fun get_Domain(pVal: CPointer<*>?): Int = checkHresult(abiIGPMDomain_8(ptr, pVal))
    fun get_Domain(pVal: CValuesRef<*>?): Int = memScoped { get_Domain(pVal?.getPointer(this)) }
    fun CreateGPO(ppNewGPO: CPointer<*>?): Int = checkHresult(abiIGPMDomain_9(ptr, ppNewGPO))
    fun CreateGPO(ppNewGPO: CValuesRef<*>?): Int = memScoped { CreateGPO(ppNewGPO?.getPointer(this)) }
    fun GetGPO(bstrGuid: CPointer<*>?, ppGPO: CPointer<*>?): Int = checkHresult(abiIGPMDomain_10(ptr, bstrGuid, ppGPO))
    fun GetGPO(bstrGuid: CValuesRef<*>?, ppGPO: CValuesRef<*>?): Int = memScoped { GetGPO(bstrGuid?.getPointer(this), ppGPO?.getPointer(this)) }
    fun SearchGPOs(pIGPMSearchCriteria: CPointer<*>?, ppIGPMGPOCollection: CPointer<*>?): Int = checkHresult(abiIGPMDomain_11(ptr, pIGPMSearchCriteria, ppIGPMGPOCollection))
    fun SearchGPOs(pIGPMSearchCriteria: CValuesRef<*>?, ppIGPMGPOCollection: CValuesRef<*>?): Int = memScoped { SearchGPOs(pIGPMSearchCriteria?.getPointer(this), ppIGPMGPOCollection?.getPointer(this)) }
    fun RestoreGPO(pIGPMBackup: CPointer<*>?, lDCFlags: Int, pvarGPMProgress: CPointer<*>?, pvarGPMCancel: CPointer<*>?, ppIGPMResult: CPointer<*>?): Int = checkHresult(abiIGPMDomain_12(ptr, pIGPMBackup, lDCFlags, pvarGPMProgress, pvarGPMCancel, ppIGPMResult))
    fun RestoreGPO(pIGPMBackup: CValuesRef<*>?, lDCFlags: Int, pvarGPMProgress: CValuesRef<*>?, pvarGPMCancel: CValuesRef<*>?, ppIGPMResult: CValuesRef<*>?): Int = memScoped { RestoreGPO(pIGPMBackup?.getPointer(this), lDCFlags, pvarGPMProgress?.getPointer(this), pvarGPMCancel?.getPointer(this), ppIGPMResult?.getPointer(this)) }
    fun GetSOM(bstrPath: CPointer<*>?, ppSOM: CPointer<*>?): Int = checkHresult(abiIGPMDomain_13(ptr, bstrPath, ppSOM))
    fun GetSOM(bstrPath: CValuesRef<*>?, ppSOM: CValuesRef<*>?): Int = memScoped { GetSOM(bstrPath?.getPointer(this), ppSOM?.getPointer(this)) }
    fun SearchSOMs(pIGPMSearchCriteria: CPointer<*>?, ppIGPMSOMCollection: CPointer<*>?): Int = checkHresult(abiIGPMDomain_14(ptr, pIGPMSearchCriteria, ppIGPMSOMCollection))
    fun SearchSOMs(pIGPMSearchCriteria: CValuesRef<*>?, ppIGPMSOMCollection: CValuesRef<*>?): Int = memScoped { SearchSOMs(pIGPMSearchCriteria?.getPointer(this), ppIGPMSOMCollection?.getPointer(this)) }
    fun GetWMIFilter(bstrPath: CPointer<*>?, ppWMIFilter: CPointer<*>?): Int = checkHresult(abiIGPMDomain_15(ptr, bstrPath, ppWMIFilter))
    fun GetWMIFilter(bstrPath: CValuesRef<*>?, ppWMIFilter: CValuesRef<*>?): Int = memScoped { GetWMIFilter(bstrPath?.getPointer(this), ppWMIFilter?.getPointer(this)) }
    fun SearchWMIFilters(pIGPMSearchCriteria: CPointer<*>?, ppIGPMWMIFilterCollection: CPointer<*>?): Int = checkHresult(abiIGPMDomain_16(ptr, pIGPMSearchCriteria, ppIGPMWMIFilterCollection))
    fun SearchWMIFilters(pIGPMSearchCriteria: CValuesRef<*>?, ppIGPMWMIFilterCollection: CValuesRef<*>?): Int = memScoped { SearchWMIFilters(pIGPMSearchCriteria?.getPointer(this), ppIGPMWMIFilterCollection?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b21cc14u, 0x5a00u, 0x4f44u, 0xa738feec8a94c7e3uL)
    }
}

interface IGPMDomainImpl : windows.win32.system.com.IDispatchImpl {
    fun get_DomainController(pVal: COpaquePointer?): Int
    fun get_Domain(pVal: COpaquePointer?): Int
    fun CreateGPO(ppNewGPO: COpaquePointer?): Int
    fun GetGPO(bstrGuid: COpaquePointer?, ppGPO: COpaquePointer?): Int
    fun SearchGPOs(pIGPMSearchCriteria: COpaquePointer?, ppIGPMGPOCollection: COpaquePointer?): Int
    fun RestoreGPO(pIGPMBackup: COpaquePointer?, lDCFlags: Int, pvarGPMProgress: COpaquePointer?, pvarGPMCancel: COpaquePointer?, ppIGPMResult: COpaquePointer?): Int
    fun GetSOM(bstrPath: COpaquePointer?, ppSOM: COpaquePointer?): Int
    fun SearchSOMs(pIGPMSearchCriteria: COpaquePointer?, ppIGPMSOMCollection: COpaquePointer?): Int
    fun GetWMIFilter(bstrPath: COpaquePointer?, ppWMIFilter: COpaquePointer?): Int
    fun SearchWMIFilters(pIGPMSearchCriteria: COpaquePointer?, ppIGPMWMIFilterCollection: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b21cc14u, 0x5a00u, 0x4f44u, 0xa738feec8a94c7e3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6b21cc14u, 0x5a00u, 0x4f44u, 0xa738feec8a94c7e3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMDomainImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMDomainImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMDomainImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMDomainImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMDomainImpl).get_DomainController(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMDomainImpl).get_Domain(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMDomainImpl).CreateGPO(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMDomainImpl).GetGPO(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMDomainImpl).SearchGPOs(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IGPMDomainImpl).RestoreGPO(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMDomainImpl).GetSOM(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMDomainImpl).SearchSOMs(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMDomainImpl).GetWMIFilter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMDomainImpl).SearchWMIFilters(a0, a1) } },
            ))
        }
    }
}

private fun abiIGPMDomain2_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMDomain2_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGPMDomain2_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGPMDomain2_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGPMDomain2_21(self: COpaquePointer?, a0: CPointer<*>?, a1: Short, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4))

private fun abiIGPMDomain2_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IGPMDomain2(ptr: COpaquePointer) : IGPMDomain(ptr) {
    fun CreateStarterGPO(ppnewTemplate: CPointer<*>?): Int = checkHresult(abiIGPMDomain2_17(ptr, ppnewTemplate))
    fun CreateStarterGPO(ppnewTemplate: CValuesRef<*>?): Int = memScoped { CreateStarterGPO(ppnewTemplate?.getPointer(this)) }
    fun CreateGPOFromStarterGPO(pGPOTemplate: CPointer<*>?, ppnewGPO: CPointer<*>?): Int = checkHresult(abiIGPMDomain2_18(ptr, pGPOTemplate, ppnewGPO))
    fun CreateGPOFromStarterGPO(pGPOTemplate: CValuesRef<*>?, ppnewGPO: CValuesRef<*>?): Int = memScoped { CreateGPOFromStarterGPO(pGPOTemplate?.getPointer(this), ppnewGPO?.getPointer(this)) }
    fun GetStarterGPO(bstrGuid: CPointer<*>?, ppTemplate: CPointer<*>?): Int = checkHresult(abiIGPMDomain2_19(ptr, bstrGuid, ppTemplate))
    fun GetStarterGPO(bstrGuid: CValuesRef<*>?, ppTemplate: CValuesRef<*>?): Int = memScoped { GetStarterGPO(bstrGuid?.getPointer(this), ppTemplate?.getPointer(this)) }
    fun SearchStarterGPOs(pIGPMSearchCriteria: CPointer<*>?, ppIGPMTemplateCollection: CPointer<*>?): Int = checkHresult(abiIGPMDomain2_20(ptr, pIGPMSearchCriteria, ppIGPMTemplateCollection))
    fun SearchStarterGPOs(pIGPMSearchCriteria: CValuesRef<*>?, ppIGPMTemplateCollection: CValuesRef<*>?): Int = memScoped { SearchStarterGPOs(pIGPMSearchCriteria?.getPointer(this), ppIGPMTemplateCollection?.getPointer(this)) }
    fun LoadStarterGPO(bstrLoadFile: CPointer<*>?, bOverwrite: Short, pvarGPMProgress: CPointer<*>?, pvarGPMCancel: CPointer<*>?, ppIGPMResult: CPointer<*>?): Int = checkHresult(abiIGPMDomain2_21(ptr, bstrLoadFile, bOverwrite, pvarGPMProgress, pvarGPMCancel, ppIGPMResult))
    fun LoadStarterGPO(bstrLoadFile: CValuesRef<*>?, bOverwrite: Short, pvarGPMProgress: CValuesRef<*>?, pvarGPMCancel: CValuesRef<*>?, ppIGPMResult: CValuesRef<*>?): Int = memScoped { LoadStarterGPO(bstrLoadFile?.getPointer(this), bOverwrite, pvarGPMProgress?.getPointer(this), pvarGPMCancel?.getPointer(this), ppIGPMResult?.getPointer(this)) }
    fun RestoreStarterGPO(pIGPMTmplBackup: CPointer<*>?, pvarGPMProgress: CPointer<*>?, pvarGPMCancel: CPointer<*>?, ppIGPMResult: CPointer<*>?): Int = checkHresult(abiIGPMDomain2_22(ptr, pIGPMTmplBackup, pvarGPMProgress, pvarGPMCancel, ppIGPMResult))
    fun RestoreStarterGPO(pIGPMTmplBackup: CValuesRef<*>?, pvarGPMProgress: CValuesRef<*>?, pvarGPMCancel: CValuesRef<*>?, ppIGPMResult: CValuesRef<*>?): Int = memScoped { RestoreStarterGPO(pIGPMTmplBackup?.getPointer(this), pvarGPMProgress?.getPointer(this), pvarGPMCancel?.getPointer(this), ppIGPMResult?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7ca6bb8bu, 0xf1ebu, 0x490au, 0x938d3c4e51c768e6uL)
    }
}

interface IGPMDomain2Impl : IGPMDomainImpl {
    fun CreateStarterGPO(ppnewTemplate: COpaquePointer?): Int
    fun CreateGPOFromStarterGPO(pGPOTemplate: COpaquePointer?, ppnewGPO: COpaquePointer?): Int
    fun GetStarterGPO(bstrGuid: COpaquePointer?, ppTemplate: COpaquePointer?): Int
    fun SearchStarterGPOs(pIGPMSearchCriteria: COpaquePointer?, ppIGPMTemplateCollection: COpaquePointer?): Int
    fun LoadStarterGPO(bstrLoadFile: COpaquePointer?, bOverwrite: Short, pvarGPMProgress: COpaquePointer?, pvarGPMCancel: COpaquePointer?, ppIGPMResult: COpaquePointer?): Int
    fun RestoreStarterGPO(pIGPMTmplBackup: COpaquePointer?, pvarGPMProgress: COpaquePointer?, pvarGPMCancel: COpaquePointer?, ppIGPMResult: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7ca6bb8bu, 0xf1ebu, 0x490au, 0x938d3c4e51c768e6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7ca6bb8bu, 0xf1ebu, 0x490au, 0x938d3c4e51c768e6uL), guidOf(0x6b21cc14u, 0x5a00u, 0x4f44u, 0xa738feec8a94c7e3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMDomain2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMDomain2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMDomain2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMDomain2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMDomain2Impl).get_DomainController(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMDomain2Impl).get_Domain(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMDomain2Impl).CreateGPO(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMDomain2Impl).GetGPO(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMDomain2Impl).SearchGPOs(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IGPMDomain2Impl).RestoreGPO(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMDomain2Impl).GetSOM(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMDomain2Impl).SearchSOMs(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMDomain2Impl).GetWMIFilter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMDomain2Impl).SearchWMIFilters(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMDomain2Impl).CreateStarterGPO(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMDomain2Impl).CreateGPOFromStarterGPO(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMDomain2Impl).GetStarterGPO(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMDomain2Impl).SearchStarterGPOs(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IGPMDomain2Impl).LoadStarterGPO(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IGPMDomain2Impl).RestoreStarterGPO(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIGPMDomain3_23(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiIGPMDomain3_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMDomain3_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMDomain3_26(self: COpaquePointer?, a0: UInt): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IGPMDomain3(ptr: COpaquePointer) : IGPMDomain2(ptr) {
    fun GenerateReport(gpmReportType: Int, pvarGPMProgress: CPointer<*>?, pvarGPMCancel: CPointer<*>?, ppIGPMResult: CPointer<*>?): Int = checkHresult(abiIGPMDomain3_23(ptr, gpmReportType, pvarGPMProgress, pvarGPMCancel, ppIGPMResult))
    fun GenerateReport(gpmReportType: Int, pvarGPMProgress: CValuesRef<*>?, pvarGPMCancel: CValuesRef<*>?, ppIGPMResult: CValuesRef<*>?): Int = memScoped { GenerateReport(gpmReportType, pvarGPMProgress?.getPointer(this), pvarGPMCancel?.getPointer(this), ppIGPMResult?.getPointer(this)) }
    fun get_InfrastructureDC(pVal: CPointer<*>?): Int = checkHresult(abiIGPMDomain3_24(ptr, pVal))
    fun get_InfrastructureDC(pVal: CValuesRef<*>?): Int = memScoped { get_InfrastructureDC(pVal?.getPointer(this)) }
    fun put_InfrastructureDC(newVal: CPointer<*>?): Int = checkHresult(abiIGPMDomain3_25(ptr, newVal))
    fun put_InfrastructureDC(newVal: CValuesRef<*>?): Int = memScoped { put_InfrastructureDC(newVal?.getPointer(this)) }
    fun put_InfrastructureFlags(dwFlags: UInt): Int = checkHresult(abiIGPMDomain3_26(ptr, dwFlags))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x77fdfeu, 0x88c7u, 0x4acfu, 0xa11dd10a7c310a03uL)
    }
}

interface IGPMDomain3Impl : IGPMDomain2Impl {
    fun GenerateReport(gpmReportType: Int, pvarGPMProgress: COpaquePointer?, pvarGPMCancel: COpaquePointer?, ppIGPMResult: COpaquePointer?): Int
    fun get_InfrastructureDC(pVal: COpaquePointer?): Int
    fun put_InfrastructureDC(newVal: COpaquePointer?): Int
    fun put_InfrastructureFlags(dwFlags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x77fdfeu, 0x88c7u, 0x4acfu, 0xa11dd10a7c310a03uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x77fdfeu, 0x88c7u, 0x4acfu, 0xa11dd10a7c310a03uL), guidOf(0x7ca6bb8bu, 0xf1ebu, 0x490au, 0x938d3c4e51c768e6uL), guidOf(0x6b21cc14u, 0x5a00u, 0x4f44u, 0xa738feec8a94c7e3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMDomain3Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMDomain3Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMDomain3Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMDomain3Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMDomain3Impl).get_DomainController(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMDomain3Impl).get_Domain(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMDomain3Impl).CreateGPO(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMDomain3Impl).GetGPO(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMDomain3Impl).SearchGPOs(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IGPMDomain3Impl).RestoreGPO(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMDomain3Impl).GetSOM(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMDomain3Impl).SearchSOMs(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMDomain3Impl).GetWMIFilter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMDomain3Impl).SearchWMIFilters(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMDomain3Impl).CreateStarterGPO(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMDomain3Impl).CreateGPOFromStarterGPO(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMDomain3Impl).GetStarterGPO(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMDomain3Impl).SearchStarterGPOs(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IGPMDomain3Impl).LoadStarterGPO(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IGPMDomain3Impl).RestoreStarterGPO(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IGPMDomain3Impl).GenerateReport(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMDomain3Impl).get_InfrastructureDC(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMDomain3Impl).put_InfrastructureDC(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IGPMDomain3Impl).put_InfrastructureFlags(a0) } },
            ))
        }
    }
}

private fun abiIGPMGPO_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMGPO_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMGPO_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMGPO_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMGPO_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMGPO_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMGPO_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMGPO_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMGPO_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMGPO_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMGPO_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMGPO_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMGPO_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMGPO_20(self: COpaquePointer?, a0: Short): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGPMGPO_21(self: COpaquePointer?, a0: Short): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGPMGPO_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMGPO_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMGPO_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMGPO_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMGPO_26(self: COpaquePointer?): Int = method(self, 26).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGPMGPO_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIGPMGPO_28(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIGPMGPO_29(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiIGPMGPO_30(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIGPMGPO_31(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4), address(a5), address(a6))

private fun abiIGPMGPO_32(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIGPMGPO_33(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIGPMGPO_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMGPO_35(self: COpaquePointer?): Int = method(self, 35).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IGPMGPO(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_DisplayName(pVal: CPointer<*>?): Int = checkHresult(abiIGPMGPO_7(ptr, pVal))
    fun get_DisplayName(pVal: CValuesRef<*>?): Int = memScoped { get_DisplayName(pVal?.getPointer(this)) }
    fun put_DisplayName(newVal: CPointer<*>?): Int = checkHresult(abiIGPMGPO_8(ptr, newVal))
    fun put_DisplayName(newVal: CValuesRef<*>?): Int = memScoped { put_DisplayName(newVal?.getPointer(this)) }
    fun get_Path(pVal: CPointer<*>?): Int = checkHresult(abiIGPMGPO_9(ptr, pVal))
    fun get_Path(pVal: CValuesRef<*>?): Int = memScoped { get_Path(pVal?.getPointer(this)) }
    fun get_ID(pVal: CPointer<*>?): Int = checkHresult(abiIGPMGPO_10(ptr, pVal))
    fun get_ID(pVal: CValuesRef<*>?): Int = memScoped { get_ID(pVal?.getPointer(this)) }
    fun get_DomainName(pVal: CPointer<*>?): Int = checkHresult(abiIGPMGPO_11(ptr, pVal))
    fun get_DomainName(pVal: CValuesRef<*>?): Int = memScoped { get_DomainName(pVal?.getPointer(this)) }
    fun get_CreationTime(pDate: CPointer<*>?): Int = checkHresult(abiIGPMGPO_12(ptr, pDate))
    fun get_CreationTime(pDate: CValuesRef<*>?): Int = memScoped { get_CreationTime(pDate?.getPointer(this)) }
    fun get_ModificationTime(pDate: CPointer<*>?): Int = checkHresult(abiIGPMGPO_13(ptr, pDate))
    fun get_ModificationTime(pDate: CValuesRef<*>?): Int = memScoped { get_ModificationTime(pDate?.getPointer(this)) }
    fun get_UserDSVersionNumber(pVal: CPointer<*>?): Int = checkHresult(abiIGPMGPO_14(ptr, pVal))
    fun get_UserDSVersionNumber(pVal: CValuesRef<*>?): Int = memScoped { get_UserDSVersionNumber(pVal?.getPointer(this)) }
    fun get_ComputerDSVersionNumber(pVal: CPointer<*>?): Int = checkHresult(abiIGPMGPO_15(ptr, pVal))
    fun get_ComputerDSVersionNumber(pVal: CValuesRef<*>?): Int = memScoped { get_ComputerDSVersionNumber(pVal?.getPointer(this)) }
    fun get_UserSysvolVersionNumber(pVal: CPointer<*>?): Int = checkHresult(abiIGPMGPO_16(ptr, pVal))
    fun get_UserSysvolVersionNumber(pVal: CValuesRef<*>?): Int = memScoped { get_UserSysvolVersionNumber(pVal?.getPointer(this)) }
    fun get_ComputerSysvolVersionNumber(pVal: CPointer<*>?): Int = checkHresult(abiIGPMGPO_17(ptr, pVal))
    fun get_ComputerSysvolVersionNumber(pVal: CValuesRef<*>?): Int = memScoped { get_ComputerSysvolVersionNumber(pVal?.getPointer(this)) }
    fun GetWMIFilter(ppIGPMWMIFilter: CPointer<*>?): Int = checkHresult(abiIGPMGPO_18(ptr, ppIGPMWMIFilter))
    fun GetWMIFilter(ppIGPMWMIFilter: CValuesRef<*>?): Int = memScoped { GetWMIFilter(ppIGPMWMIFilter?.getPointer(this)) }
    fun SetWMIFilter(pIGPMWMIFilter: CPointer<*>?): Int = checkHresult(abiIGPMGPO_19(ptr, pIGPMWMIFilter))
    fun SetWMIFilter(pIGPMWMIFilter: CValuesRef<*>?): Int = memScoped { SetWMIFilter(pIGPMWMIFilter?.getPointer(this)) }
    fun SetUserEnabled(vbEnabled: Short): Int = checkHresult(abiIGPMGPO_20(ptr, vbEnabled))
    fun SetComputerEnabled(vbEnabled: Short): Int = checkHresult(abiIGPMGPO_21(ptr, vbEnabled))
    fun IsUserEnabled(pvbEnabled: CPointer<*>?): Int = checkHresult(abiIGPMGPO_22(ptr, pvbEnabled))
    fun IsUserEnabled(pvbEnabled: CValuesRef<*>?): Int = memScoped { IsUserEnabled(pvbEnabled?.getPointer(this)) }
    fun IsComputerEnabled(pvbEnabled: CPointer<*>?): Int = checkHresult(abiIGPMGPO_23(ptr, pvbEnabled))
    fun IsComputerEnabled(pvbEnabled: CValuesRef<*>?): Int = memScoped { IsComputerEnabled(pvbEnabled?.getPointer(this)) }
    fun GetSecurityInfo(ppSecurityInfo: CPointer<*>?): Int = checkHresult(abiIGPMGPO_24(ptr, ppSecurityInfo))
    fun GetSecurityInfo(ppSecurityInfo: CValuesRef<*>?): Int = memScoped { GetSecurityInfo(ppSecurityInfo?.getPointer(this)) }
    fun SetSecurityInfo(pSecurityInfo: CPointer<*>?): Int = checkHresult(abiIGPMGPO_25(ptr, pSecurityInfo))
    fun SetSecurityInfo(pSecurityInfo: CValuesRef<*>?): Int = memScoped { SetSecurityInfo(pSecurityInfo?.getPointer(this)) }
    fun Delete(): Int = checkHresult(abiIGPMGPO_26(ptr))
    fun Backup(bstrBackupDir: CPointer<*>?, bstrComment: CPointer<*>?, pvarGPMProgress: CPointer<*>?, pvarGPMCancel: CPointer<*>?, ppIGPMResult: CPointer<*>?): Int = checkHresult(abiIGPMGPO_27(ptr, bstrBackupDir, bstrComment, pvarGPMProgress, pvarGPMCancel, ppIGPMResult))
    fun Backup(bstrBackupDir: CValuesRef<*>?, bstrComment: CValuesRef<*>?, pvarGPMProgress: CValuesRef<*>?, pvarGPMCancel: CValuesRef<*>?, ppIGPMResult: CValuesRef<*>?): Int = memScoped { Backup(bstrBackupDir?.getPointer(this), bstrComment?.getPointer(this), pvarGPMProgress?.getPointer(this), pvarGPMCancel?.getPointer(this), ppIGPMResult?.getPointer(this)) }
    fun Import(lFlags: Int, pIGPMBackup: CPointer<*>?, pvarMigrationTable: CPointer<*>?, pvarGPMProgress: CPointer<*>?, pvarGPMCancel: CPointer<*>?, ppIGPMResult: CPointer<*>?): Int = checkHresult(abiIGPMGPO_28(ptr, lFlags, pIGPMBackup, pvarMigrationTable, pvarGPMProgress, pvarGPMCancel, ppIGPMResult))
    fun Import(lFlags: Int, pIGPMBackup: CValuesRef<*>?, pvarMigrationTable: CValuesRef<*>?, pvarGPMProgress: CValuesRef<*>?, pvarGPMCancel: CValuesRef<*>?, ppIGPMResult: CValuesRef<*>?): Int = memScoped { Import(lFlags, pIGPMBackup?.getPointer(this), pvarMigrationTable?.getPointer(this), pvarGPMProgress?.getPointer(this), pvarGPMCancel?.getPointer(this), ppIGPMResult?.getPointer(this)) }
    fun GenerateReport(gpmReportType: Int, pvarGPMProgress: CPointer<*>?, pvarGPMCancel: CPointer<*>?, ppIGPMResult: CPointer<*>?): Int = checkHresult(abiIGPMGPO_29(ptr, gpmReportType, pvarGPMProgress, pvarGPMCancel, ppIGPMResult))
    fun GenerateReport(gpmReportType: Int, pvarGPMProgress: CValuesRef<*>?, pvarGPMCancel: CValuesRef<*>?, ppIGPMResult: CValuesRef<*>?): Int = memScoped { GenerateReport(gpmReportType, pvarGPMProgress?.getPointer(this), pvarGPMCancel?.getPointer(this), ppIGPMResult?.getPointer(this)) }
    fun GenerateReportToFile(gpmReportType: Int, bstrTargetFilePath: CPointer<*>?, ppIGPMResult: CPointer<*>?): Int = checkHresult(abiIGPMGPO_30(ptr, gpmReportType, bstrTargetFilePath, ppIGPMResult))
    fun GenerateReportToFile(gpmReportType: Int, bstrTargetFilePath: CValuesRef<*>?, ppIGPMResult: CValuesRef<*>?): Int = memScoped { GenerateReportToFile(gpmReportType, bstrTargetFilePath?.getPointer(this), ppIGPMResult?.getPointer(this)) }
    fun CopyTo(lFlags: Int, pIGPMDomain: CPointer<*>?, pvarNewDisplayName: CPointer<*>?, pvarMigrationTable: CPointer<*>?, pvarGPMProgress: CPointer<*>?, pvarGPMCancel: CPointer<*>?, ppIGPMResult: CPointer<*>?): Int = checkHresult(abiIGPMGPO_31(ptr, lFlags, pIGPMDomain, pvarNewDisplayName, pvarMigrationTable, pvarGPMProgress, pvarGPMCancel, ppIGPMResult))
    fun CopyTo(lFlags: Int, pIGPMDomain: CValuesRef<*>?, pvarNewDisplayName: CValuesRef<*>?, pvarMigrationTable: CValuesRef<*>?, pvarGPMProgress: CValuesRef<*>?, pvarGPMCancel: CValuesRef<*>?, ppIGPMResult: CValuesRef<*>?): Int = memScoped { CopyTo(lFlags, pIGPMDomain?.getPointer(this), pvarNewDisplayName?.getPointer(this), pvarMigrationTable?.getPointer(this), pvarGPMProgress?.getPointer(this), pvarGPMCancel?.getPointer(this), ppIGPMResult?.getPointer(this)) }
    fun SetSecurityDescriptor(lFlags: Int, pSD: CPointer<*>?): Int = checkHresult(abiIGPMGPO_32(ptr, lFlags, pSD))
    fun SetSecurityDescriptor(lFlags: Int, pSD: CValuesRef<*>?): Int = memScoped { SetSecurityDescriptor(lFlags, pSD?.getPointer(this)) }
    fun GetSecurityDescriptor(lFlags: Int, ppSD: CPointer<*>?): Int = checkHresult(abiIGPMGPO_33(ptr, lFlags, ppSD))
    fun GetSecurityDescriptor(lFlags: Int, ppSD: CValuesRef<*>?): Int = memScoped { GetSecurityDescriptor(lFlags, ppSD?.getPointer(this)) }
    fun IsACLConsistent(pvbConsistent: CPointer<*>?): Int = checkHresult(abiIGPMGPO_34(ptr, pvbConsistent))
    fun IsACLConsistent(pvbConsistent: CValuesRef<*>?): Int = memScoped { IsACLConsistent(pvbConsistent?.getPointer(this)) }
    fun MakeACLConsistent(): Int = checkHresult(abiIGPMGPO_35(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x58cc4352u, 0x1ca3u, 0x48e5u, 0x98641da4d6e0d60fuL)
    }
}

interface IGPMGPOImpl : windows.win32.system.com.IDispatchImpl {
    fun get_DisplayName(pVal: COpaquePointer?): Int
    fun put_DisplayName(newVal: COpaquePointer?): Int
    fun get_Path(pVal: COpaquePointer?): Int
    fun get_ID(pVal: COpaquePointer?): Int
    fun get_DomainName(pVal: COpaquePointer?): Int
    fun get_CreationTime(pDate: COpaquePointer?): Int
    fun get_ModificationTime(pDate: COpaquePointer?): Int
    fun get_UserDSVersionNumber(pVal: COpaquePointer?): Int
    fun get_ComputerDSVersionNumber(pVal: COpaquePointer?): Int
    fun get_UserSysvolVersionNumber(pVal: COpaquePointer?): Int
    fun get_ComputerSysvolVersionNumber(pVal: COpaquePointer?): Int
    fun GetWMIFilter(ppIGPMWMIFilter: COpaquePointer?): Int
    fun SetWMIFilter(pIGPMWMIFilter: COpaquePointer?): Int
    fun SetUserEnabled(vbEnabled: Short): Int
    fun SetComputerEnabled(vbEnabled: Short): Int
    fun IsUserEnabled(pvbEnabled: COpaquePointer?): Int
    fun IsComputerEnabled(pvbEnabled: COpaquePointer?): Int
    fun GetSecurityInfo(ppSecurityInfo: COpaquePointer?): Int
    fun SetSecurityInfo(pSecurityInfo: COpaquePointer?): Int
    fun Delete(): Int
    fun Backup(bstrBackupDir: COpaquePointer?, bstrComment: COpaquePointer?, pvarGPMProgress: COpaquePointer?, pvarGPMCancel: COpaquePointer?, ppIGPMResult: COpaquePointer?): Int
    fun Import(lFlags: Int, pIGPMBackup: COpaquePointer?, pvarMigrationTable: COpaquePointer?, pvarGPMProgress: COpaquePointer?, pvarGPMCancel: COpaquePointer?, ppIGPMResult: COpaquePointer?): Int
    fun GenerateReport(gpmReportType: Int, pvarGPMProgress: COpaquePointer?, pvarGPMCancel: COpaquePointer?, ppIGPMResult: COpaquePointer?): Int
    fun GenerateReportToFile(gpmReportType: Int, bstrTargetFilePath: COpaquePointer?, ppIGPMResult: COpaquePointer?): Int
    fun CopyTo(lFlags: Int, pIGPMDomain: COpaquePointer?, pvarNewDisplayName: COpaquePointer?, pvarMigrationTable: COpaquePointer?, pvarGPMProgress: COpaquePointer?, pvarGPMCancel: COpaquePointer?, ppIGPMResult: COpaquePointer?): Int
    fun SetSecurityDescriptor(lFlags: Int, pSD: COpaquePointer?): Int
    fun GetSecurityDescriptor(lFlags: Int, ppSD: COpaquePointer?): Int
    fun IsACLConsistent(pvbConsistent: COpaquePointer?): Int
    fun MakeACLConsistent(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x58cc4352u, 0x1ca3u, 0x48e5u, 0x98641da4d6e0d60fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x58cc4352u, 0x1ca3u, 0x48e5u, 0x98641da4d6e0d60fuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPOImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMGPOImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMGPOImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMGPOImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPOImpl).get_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPOImpl).put_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPOImpl).get_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPOImpl).get_ID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPOImpl).get_DomainName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPOImpl).get_CreationTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPOImpl).get_ModificationTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPOImpl).get_UserDSVersionNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPOImpl).get_ComputerDSVersionNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPOImpl).get_UserSysvolVersionNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPOImpl).get_ComputerSysvolVersionNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPOImpl).GetWMIFilter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPOImpl).SetWMIFilter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IGPMGPOImpl).SetUserEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IGPMGPOImpl).SetComputerEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPOImpl).IsUserEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPOImpl).IsComputerEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPOImpl).GetSecurityInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPOImpl).SetSecurityInfo(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IGPMGPOImpl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IGPMGPOImpl).Backup(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IGPMGPOImpl).Import(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IGPMGPOImpl).GenerateReport(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IGPMGPOImpl).GenerateReportToFile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IGPMGPOImpl).CopyTo(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IGPMGPOImpl).SetSecurityDescriptor(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IGPMGPOImpl).GetSecurityDescriptor(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPOImpl).IsACLConsistent(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IGPMGPOImpl).MakeACLConsistent() } },
            ))
        }
    }
}

private fun abiIGPMGPO2_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMGPO2_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IGPMGPO2(ptr: COpaquePointer) : IGPMGPO(ptr) {
    fun get_Description(pVal: CPointer<*>?): Int = checkHresult(abiIGPMGPO2_36(ptr, pVal))
    fun get_Description(pVal: CValuesRef<*>?): Int = memScoped { get_Description(pVal?.getPointer(this)) }
    fun put_Description(newVal: CPointer<*>?): Int = checkHresult(abiIGPMGPO2_37(ptr, newVal))
    fun put_Description(newVal: CValuesRef<*>?): Int = memScoped { put_Description(newVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8a66a210u, 0xb78bu, 0x4d99u, 0x88e2c306a817c925uL)
    }
}

interface IGPMGPO2Impl : IGPMGPOImpl {
    fun get_Description(pVal: COpaquePointer?): Int
    fun put_Description(newVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8a66a210u, 0xb78bu, 0x4d99u, 0x88e2c306a817c925uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8a66a210u, 0xb78bu, 0x4d99u, 0x88e2c306a817c925uL), guidOf(0x58cc4352u, 0x1ca3u, 0x48e5u, 0x98641da4d6e0d60fuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMGPO2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMGPO2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMGPO2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO2Impl).get_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO2Impl).put_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO2Impl).get_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO2Impl).get_ID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO2Impl).get_DomainName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO2Impl).get_CreationTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO2Impl).get_ModificationTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO2Impl).get_UserDSVersionNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO2Impl).get_ComputerDSVersionNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO2Impl).get_UserSysvolVersionNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO2Impl).get_ComputerSysvolVersionNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO2Impl).GetWMIFilter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO2Impl).SetWMIFilter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IGPMGPO2Impl).SetUserEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IGPMGPO2Impl).SetComputerEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO2Impl).IsUserEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO2Impl).IsComputerEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO2Impl).GetSecurityInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO2Impl).SetSecurityInfo(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IGPMGPO2Impl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IGPMGPO2Impl).Backup(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IGPMGPO2Impl).Import(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IGPMGPO2Impl).GenerateReport(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IGPMGPO2Impl).GenerateReportToFile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IGPMGPO2Impl).CopyTo(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IGPMGPO2Impl).SetSecurityDescriptor(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IGPMGPO2Impl).GetSecurityDescriptor(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO2Impl).IsACLConsistent(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IGPMGPO2Impl).MakeACLConsistent() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO2Impl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO2Impl).put_Description(a0) } },
            ))
        }
    }
}

private fun abiIGPMGPO3_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMGPO3_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMGPO3_40(self: COpaquePointer?, a0: UInt): Int = method(self, 40).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IGPMGPO3(ptr: COpaquePointer) : IGPMGPO2(ptr) {
    fun get_InfrastructureDC(pVal: CPointer<*>?): Int = checkHresult(abiIGPMGPO3_38(ptr, pVal))
    fun get_InfrastructureDC(pVal: CValuesRef<*>?): Int = memScoped { get_InfrastructureDC(pVal?.getPointer(this)) }
    fun put_InfrastructureDC(newVal: CPointer<*>?): Int = checkHresult(abiIGPMGPO3_39(ptr, newVal))
    fun put_InfrastructureDC(newVal: CValuesRef<*>?): Int = memScoped { put_InfrastructureDC(newVal?.getPointer(this)) }
    fun put_InfrastructureFlags(dwFlags: UInt): Int = checkHresult(abiIGPMGPO3_40(ptr, dwFlags))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7cf123a1u, 0xf94au, 0x4112u, 0xbfae6aa1db9cb248uL)
    }
}

interface IGPMGPO3Impl : IGPMGPO2Impl {
    fun get_InfrastructureDC(pVal: COpaquePointer?): Int
    fun put_InfrastructureDC(newVal: COpaquePointer?): Int
    fun put_InfrastructureFlags(dwFlags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7cf123a1u, 0xf94au, 0x4112u, 0xbfae6aa1db9cb248uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7cf123a1u, 0xf94au, 0x4112u, 0xbfae6aa1db9cb248uL), guidOf(0x8a66a210u, 0xb78bu, 0x4d99u, 0x88e2c306a817c925uL), guidOf(0x58cc4352u, 0x1ca3u, 0x48e5u, 0x98641da4d6e0d60fuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).get_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).put_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).get_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).get_ID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).get_DomainName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).get_CreationTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).get_ModificationTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).get_UserDSVersionNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).get_ComputerDSVersionNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).get_UserSysvolVersionNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).get_ComputerSysvolVersionNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).GetWMIFilter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).SetWMIFilter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IGPMGPO3Impl).SetUserEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IGPMGPO3Impl).SetComputerEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).IsUserEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).IsComputerEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).GetSecurityInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).SetSecurityInfo(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).Backup(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).Import(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).GenerateReport(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).GenerateReportToFile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).CopyTo(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).SetSecurityDescriptor(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).GetSecurityDescriptor(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).IsACLConsistent(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).MakeACLConsistent() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).get_InfrastructureDC(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPO3Impl).put_InfrastructureDC(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IGPMGPO3Impl).put_InfrastructureFlags(a0) } },
            ))
        }
    }
}

private fun abiIGPMGPOCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMGPOCollection_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIGPMGPOCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IGPMGPOCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(pVal: CPointer<*>?): Int = checkHresult(abiIGPMGPOCollection_7(ptr, pVal))
    fun get_Count(pVal: CValuesRef<*>?): Int = memScoped { get_Count(pVal?.getPointer(this)) }
    fun get_Item(lIndex: Int, pVal: CPointer<*>?): Int = checkHresult(abiIGPMGPOCollection_8(ptr, lIndex, pVal))
    fun get_Item(lIndex: Int, pVal: CValuesRef<*>?): Int = memScoped { get_Item(lIndex, pVal?.getPointer(this)) }
    fun get__NewEnum(ppIGPMGPOs: CPointer<*>?): Int = checkHresult(abiIGPMGPOCollection_9(ptr, ppIGPMGPOs))
    fun get__NewEnum(ppIGPMGPOs: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppIGPMGPOs?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0f0d5cfu, 0x70cau, 0x4c39u, 0x9e29b642f8726c01uL)
    }
}

interface IGPMGPOCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(pVal: COpaquePointer?): Int
    fun get_Item(lIndex: Int, pVal: COpaquePointer?): Int
    fun get__NewEnum(ppIGPMGPOs: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0f0d5cfu, 0x70cau, 0x4c39u, 0x9e29b642f8726c01uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf0f0d5cfu, 0x70cau, 0x4c39u, 0x9e29b642f8726c01uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPOCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMGPOCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMGPOCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMGPOCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPOCollectionImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IGPMGPOCollectionImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPOCollectionImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiIGPMGPOLink_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMGPOLink_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMGPOLink_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMGPOLink_10(self: COpaquePointer?, a0: Short): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGPMGPOLink_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMGPOLink_12(self: COpaquePointer?, a0: Short): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGPMGPOLink_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMGPOLink_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMGPOLink_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IGPMGPOLink(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_GPOID(pVal: CPointer<*>?): Int = checkHresult(abiIGPMGPOLink_7(ptr, pVal))
    fun get_GPOID(pVal: CValuesRef<*>?): Int = memScoped { get_GPOID(pVal?.getPointer(this)) }
    fun get_GPODomain(pVal: CPointer<*>?): Int = checkHresult(abiIGPMGPOLink_8(ptr, pVal))
    fun get_GPODomain(pVal: CValuesRef<*>?): Int = memScoped { get_GPODomain(pVal?.getPointer(this)) }
    fun get_Enabled(pVal: CPointer<*>?): Int = checkHresult(abiIGPMGPOLink_9(ptr, pVal))
    fun get_Enabled(pVal: CValuesRef<*>?): Int = memScoped { get_Enabled(pVal?.getPointer(this)) }
    fun put_Enabled(newVal: Short): Int = checkHresult(abiIGPMGPOLink_10(ptr, newVal))
    fun get_Enforced(pVal: CPointer<*>?): Int = checkHresult(abiIGPMGPOLink_11(ptr, pVal))
    fun get_Enforced(pVal: CValuesRef<*>?): Int = memScoped { get_Enforced(pVal?.getPointer(this)) }
    fun put_Enforced(newVal: Short): Int = checkHresult(abiIGPMGPOLink_12(ptr, newVal))
    fun get_SOMLinkOrder(lVal: CPointer<*>?): Int = checkHresult(abiIGPMGPOLink_13(ptr, lVal))
    fun get_SOMLinkOrder(lVal: CValuesRef<*>?): Int = memScoped { get_SOMLinkOrder(lVal?.getPointer(this)) }
    fun get_SOM(ppIGPMSOM: CPointer<*>?): Int = checkHresult(abiIGPMGPOLink_14(ptr, ppIGPMSOM))
    fun get_SOM(ppIGPMSOM: CValuesRef<*>?): Int = memScoped { get_SOM(ppIGPMSOM?.getPointer(this)) }
    fun Delete(): Int = checkHresult(abiIGPMGPOLink_15(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x434b99bdu, 0x5de7u, 0x478au, 0x809cc251721df70cuL)
    }
}

interface IGPMGPOLinkImpl : windows.win32.system.com.IDispatchImpl {
    fun get_GPOID(pVal: COpaquePointer?): Int
    fun get_GPODomain(pVal: COpaquePointer?): Int
    fun get_Enabled(pVal: COpaquePointer?): Int
    fun put_Enabled(newVal: Short): Int
    fun get_Enforced(pVal: COpaquePointer?): Int
    fun put_Enforced(newVal: Short): Int
    fun get_SOMLinkOrder(lVal: COpaquePointer?): Int
    fun get_SOM(ppIGPMSOM: COpaquePointer?): Int
    fun Delete(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x434b99bdu, 0x5de7u, 0x478au, 0x809cc251721df70cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x434b99bdu, 0x5de7u, 0x478au, 0x809cc251721df70cuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPOLinkImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMGPOLinkImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMGPOLinkImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMGPOLinkImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPOLinkImpl).get_GPOID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPOLinkImpl).get_GPODomain(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPOLinkImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IGPMGPOLinkImpl).put_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPOLinkImpl).get_Enforced(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IGPMGPOLinkImpl).put_Enforced(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPOLinkImpl).get_SOMLinkOrder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPOLinkImpl).get_SOM(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IGPMGPOLinkImpl).Delete() } },
            ))
        }
    }
}

private fun abiIGPMGPOLinksCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMGPOLinksCollection_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIGPMGPOLinksCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IGPMGPOLinksCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(pVal: CPointer<*>?): Int = checkHresult(abiIGPMGPOLinksCollection_7(ptr, pVal))
    fun get_Count(pVal: CValuesRef<*>?): Int = memScoped { get_Count(pVal?.getPointer(this)) }
    fun get_Item(lIndex: Int, pVal: CPointer<*>?): Int = checkHresult(abiIGPMGPOLinksCollection_8(ptr, lIndex, pVal))
    fun get_Item(lIndex: Int, pVal: CValuesRef<*>?): Int = memScoped { get_Item(lIndex, pVal?.getPointer(this)) }
    fun get__NewEnum(ppIGPMLinks: CPointer<*>?): Int = checkHresult(abiIGPMGPOLinksCollection_9(ptr, ppIGPMLinks))
    fun get__NewEnum(ppIGPMLinks: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppIGPMLinks?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x189d7b68u, 0x16bdu, 0x4d0du, 0xa2ec2e6aa2288c7fuL)
    }
}

interface IGPMGPOLinksCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(pVal: COpaquePointer?): Int
    fun get_Item(lIndex: Int, pVal: COpaquePointer?): Int
    fun get__NewEnum(ppIGPMLinks: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x189d7b68u, 0x16bdu, 0x4d0du, 0xa2ec2e6aa2288c7fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x189d7b68u, 0x16bdu, 0x4d0du, 0xa2ec2e6aa2288c7fuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPOLinksCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMGPOLinksCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMGPOLinksCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMGPOLinksCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPOLinksCollectionImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IGPMGPOLinksCollectionImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMGPOLinksCollectionImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiIGPMMapEntry_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMMapEntry_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMMapEntry_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMMapEntry_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IGPMMapEntry(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Source(pbstrSource: CPointer<*>?): Int = checkHresult(abiIGPMMapEntry_7(ptr, pbstrSource))
    fun get_Source(pbstrSource: CValuesRef<*>?): Int = memScoped { get_Source(pbstrSource?.getPointer(this)) }
    fun get_Destination(pbstrDestination: CPointer<*>?): Int = checkHresult(abiIGPMMapEntry_8(ptr, pbstrDestination))
    fun get_Destination(pbstrDestination: CValuesRef<*>?): Int = memScoped { get_Destination(pbstrDestination?.getPointer(this)) }
    fun get_DestinationOption(pgpmDestOption: CPointer<*>?): Int = checkHresult(abiIGPMMapEntry_9(ptr, pgpmDestOption))
    fun get_DestinationOption(pgpmDestOption: CValuesRef<*>?): Int = memScoped { get_DestinationOption(pgpmDestOption?.getPointer(this)) }
    fun get_EntryType(pgpmEntryType: CPointer<*>?): Int = checkHresult(abiIGPMMapEntry_10(ptr, pgpmEntryType))
    fun get_EntryType(pgpmEntryType: CValuesRef<*>?): Int = memScoped { get_EntryType(pgpmEntryType?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8e79ad06u, 0x2381u, 0x4444u, 0xbe4cff693e6e6f2buL)
    }
}

interface IGPMMapEntryImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Source(pbstrSource: COpaquePointer?): Int
    fun get_Destination(pbstrDestination: COpaquePointer?): Int
    fun get_DestinationOption(pgpmDestOption: COpaquePointer?): Int
    fun get_EntryType(pgpmEntryType: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8e79ad06u, 0x2381u, 0x4444u, 0xbe4cff693e6e6f2buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8e79ad06u, 0x2381u, 0x4444u, 0xbe4cff693e6e6f2buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMMapEntryImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMMapEntryImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMMapEntryImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMMapEntryImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMMapEntryImpl).get_Source(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMMapEntryImpl).get_Destination(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMMapEntryImpl).get_DestinationOption(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMMapEntryImpl).get_EntryType(a0) } },
            ))
        }
    }
}

private fun abiIGPMMapEntryCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMMapEntryCollection_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIGPMMapEntryCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IGPMMapEntryCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(pVal: CPointer<*>?): Int = checkHresult(abiIGPMMapEntryCollection_7(ptr, pVal))
    fun get_Count(pVal: CValuesRef<*>?): Int = memScoped { get_Count(pVal?.getPointer(this)) }
    fun get_Item(lIndex: Int, pVal: CPointer<*>?): Int = checkHresult(abiIGPMMapEntryCollection_8(ptr, lIndex, pVal))
    fun get_Item(lIndex: Int, pVal: CValuesRef<*>?): Int = memScoped { get_Item(lIndex, pVal?.getPointer(this)) }
    fun get__NewEnum(pVal: CPointer<*>?): Int = checkHresult(abiIGPMMapEntryCollection_9(ptr, pVal))
    fun get__NewEnum(pVal: CValuesRef<*>?): Int = memScoped { get__NewEnum(pVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb0bf49bu, 0xe53fu, 0x443fu, 0xb8078be22bfb6d42uL)
    }
}

interface IGPMMapEntryCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(pVal: COpaquePointer?): Int
    fun get_Item(lIndex: Int, pVal: COpaquePointer?): Int
    fun get__NewEnum(pVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb0bf49bu, 0xe53fu, 0x443fu, 0xb8078be22bfb6d42uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbb0bf49bu, 0xe53fu, 0x443fu, 0xb8078be22bfb6d42uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMMapEntryCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMMapEntryCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMMapEntryCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMMapEntryCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMMapEntryCollectionImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IGPMMapEntryCollectionImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMMapEntryCollectionImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiIGPMMigrationTable_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMMigrationTable_8(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIGPMMigrationTable_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIGPMMigrationTable_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGPMMigrationTable_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMMigrationTable_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIGPMMigrationTable_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMMigrationTable_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IGPMMigrationTable(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Save(bstrMigrationTablePath: CPointer<*>?): Int = checkHresult(abiIGPMMigrationTable_7(ptr, bstrMigrationTablePath))
    fun Save(bstrMigrationTablePath: CValuesRef<*>?): Int = memScoped { Save(bstrMigrationTablePath?.getPointer(this)) }
    fun Add(lFlags: Int, `var`: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIGPMMigrationTable_8(ptr, lFlags, `var`))
    fun AddEntry(bstrSource: CPointer<*>?, gpmEntryType: Int, pvarDestination: CPointer<*>?, ppEntry: CPointer<*>?): Int = checkHresult(abiIGPMMigrationTable_9(ptr, bstrSource, gpmEntryType, pvarDestination, ppEntry))
    fun AddEntry(bstrSource: CValuesRef<*>?, gpmEntryType: Int, pvarDestination: CValuesRef<*>?, ppEntry: CValuesRef<*>?): Int = memScoped { AddEntry(bstrSource?.getPointer(this), gpmEntryType, pvarDestination?.getPointer(this), ppEntry?.getPointer(this)) }
    fun GetEntry(bstrSource: CPointer<*>?, ppEntry: CPointer<*>?): Int = checkHresult(abiIGPMMigrationTable_10(ptr, bstrSource, ppEntry))
    fun GetEntry(bstrSource: CValuesRef<*>?, ppEntry: CValuesRef<*>?): Int = memScoped { GetEntry(bstrSource?.getPointer(this), ppEntry?.getPointer(this)) }
    fun DeleteEntry(bstrSource: CPointer<*>?): Int = checkHresult(abiIGPMMigrationTable_11(ptr, bstrSource))
    fun DeleteEntry(bstrSource: CValuesRef<*>?): Int = memScoped { DeleteEntry(bstrSource?.getPointer(this)) }
    fun UpdateDestination(bstrSource: CPointer<*>?, pvarDestination: CPointer<*>?, ppEntry: CPointer<*>?): Int = checkHresult(abiIGPMMigrationTable_12(ptr, bstrSource, pvarDestination, ppEntry))
    fun UpdateDestination(bstrSource: CValuesRef<*>?, pvarDestination: CValuesRef<*>?, ppEntry: CValuesRef<*>?): Int = memScoped { UpdateDestination(bstrSource?.getPointer(this), pvarDestination?.getPointer(this), ppEntry?.getPointer(this)) }
    fun Validate(ppResult: CPointer<*>?): Int = checkHresult(abiIGPMMigrationTable_13(ptr, ppResult))
    fun Validate(ppResult: CValuesRef<*>?): Int = memScoped { Validate(ppResult?.getPointer(this)) }
    fun GetEntries(ppEntries: CPointer<*>?): Int = checkHresult(abiIGPMMigrationTable_14(ptr, ppEntries))
    fun GetEntries(ppEntries: CValuesRef<*>?): Int = memScoped { GetEntries(ppEntries?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x48f823b1u, 0xefafu, 0x470bu, 0xb6ed40d14ee1a4ecuL)
    }
}

interface IGPMMigrationTableImpl : windows.win32.system.com.IDispatchImpl {
    fun Save(bstrMigrationTablePath: COpaquePointer?): Int
    fun AddEntry(bstrSource: COpaquePointer?, gpmEntryType: Int, pvarDestination: COpaquePointer?, ppEntry: COpaquePointer?): Int
    fun GetEntry(bstrSource: COpaquePointer?, ppEntry: COpaquePointer?): Int
    fun DeleteEntry(bstrSource: COpaquePointer?): Int
    fun UpdateDestination(bstrSource: COpaquePointer?, pvarDestination: COpaquePointer?, ppEntry: COpaquePointer?): Int
    fun Validate(ppResult: COpaquePointer?): Int
    fun GetEntries(ppEntries: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x48f823b1u, 0xefafu, 0x470bu, 0xb6ed40d14ee1a4ecuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x48f823b1u, 0xefafu, 0x470bu, 0xb6ed40d14ee1a4ecuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMMigrationTableImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMMigrationTableImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMMigrationTableImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMMigrationTableImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMMigrationTableImpl).Save(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IGPMMigrationTableImpl).AddEntry(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMMigrationTableImpl).GetEntry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMMigrationTableImpl).DeleteEntry(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IGPMMigrationTableImpl).UpdateDestination(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMMigrationTableImpl).Validate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMMigrationTableImpl).GetEntries(a0) } },
            ))
        }
    }
}

private fun abiIGPMPermission_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMPermission_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMPermission_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMPermission_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMPermission_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IGPMPermission(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Inherited(pVal: CPointer<*>?): Int = checkHresult(abiIGPMPermission_7(ptr, pVal))
    fun get_Inherited(pVal: CValuesRef<*>?): Int = memScoped { get_Inherited(pVal?.getPointer(this)) }
    fun get_Inheritable(pVal: CPointer<*>?): Int = checkHresult(abiIGPMPermission_8(ptr, pVal))
    fun get_Inheritable(pVal: CValuesRef<*>?): Int = memScoped { get_Inheritable(pVal?.getPointer(this)) }
    fun get_Denied(pVal: CPointer<*>?): Int = checkHresult(abiIGPMPermission_9(ptr, pVal))
    fun get_Denied(pVal: CValuesRef<*>?): Int = memScoped { get_Denied(pVal?.getPointer(this)) }
    fun get_Permission(pVal: CPointer<*>?): Int = checkHresult(abiIGPMPermission_10(ptr, pVal))
    fun get_Permission(pVal: CValuesRef<*>?): Int = memScoped { get_Permission(pVal?.getPointer(this)) }
    fun get_Trustee(ppIGPMTrustee: CPointer<*>?): Int = checkHresult(abiIGPMPermission_11(ptr, ppIGPMTrustee))
    fun get_Trustee(ppIGPMTrustee: CValuesRef<*>?): Int = memScoped { get_Trustee(ppIGPMTrustee?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x35ebca40u, 0xe1a1u, 0x4a02u, 0x8905d79416fb464auL)
    }
}

interface IGPMPermissionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Inherited(pVal: COpaquePointer?): Int
    fun get_Inheritable(pVal: COpaquePointer?): Int
    fun get_Denied(pVal: COpaquePointer?): Int
    fun get_Permission(pVal: COpaquePointer?): Int
    fun get_Trustee(ppIGPMTrustee: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x35ebca40u, 0xe1a1u, 0x4a02u, 0x8905d79416fb464auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x35ebca40u, 0xe1a1u, 0x4a02u, 0x8905d79416fb464auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMPermissionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMPermissionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMPermissionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMPermissionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMPermissionImpl).get_Inherited(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMPermissionImpl).get_Inheritable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMPermissionImpl).get_Denied(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMPermissionImpl).get_Permission(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMPermissionImpl).get_Trustee(a0) } },
            ))
        }
    }
}

private fun abiIGPMRSOP_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMRSOP_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMRSOP_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMRSOP_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMRSOP_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMRSOP_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMRSOP_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIGPMRSOP_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMRSOP_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIGPMRSOP_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMRSOP_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMRSOP_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMRSOP_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMRSOP_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMRSOP_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMRSOP_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMRSOP_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMRSOP_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMRSOP_25(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIGPMRSOP_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMRSOP_27(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIGPMRSOP_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMRSOP_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMRSOP_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMRSOP_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMRSOP_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMRSOP_33(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIGPMRSOP_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMRSOP_35(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIGPMRSOP_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMRSOP_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMRSOP_38(self: COpaquePointer?): Int = method(self, 38).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGPMRSOP_39(self: COpaquePointer?): Int = method(self, 39).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGPMRSOP_40(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiIGPMRSOP_41(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

open class IGPMRSOP(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Mode(pVal: CPointer<*>?): Int = checkHresult(abiIGPMRSOP_7(ptr, pVal))
    fun get_Mode(pVal: CValuesRef<*>?): Int = memScoped { get_Mode(pVal?.getPointer(this)) }
    fun get_Namespace(bstrVal: CPointer<*>?): Int = checkHresult(abiIGPMRSOP_8(ptr, bstrVal))
    fun get_Namespace(bstrVal: CValuesRef<*>?): Int = memScoped { get_Namespace(bstrVal?.getPointer(this)) }
    fun put_LoggingComputer(bstrVal: CPointer<*>?): Int = checkHresult(abiIGPMRSOP_9(ptr, bstrVal))
    fun put_LoggingComputer(bstrVal: CValuesRef<*>?): Int = memScoped { put_LoggingComputer(bstrVal?.getPointer(this)) }
    fun get_LoggingComputer(bstrVal: CPointer<*>?): Int = checkHresult(abiIGPMRSOP_10(ptr, bstrVal))
    fun get_LoggingComputer(bstrVal: CValuesRef<*>?): Int = memScoped { get_LoggingComputer(bstrVal?.getPointer(this)) }
    fun put_LoggingUser(bstrVal: CPointer<*>?): Int = checkHresult(abiIGPMRSOP_11(ptr, bstrVal))
    fun put_LoggingUser(bstrVal: CValuesRef<*>?): Int = memScoped { put_LoggingUser(bstrVal?.getPointer(this)) }
    fun get_LoggingUser(bstrVal: CPointer<*>?): Int = checkHresult(abiIGPMRSOP_12(ptr, bstrVal))
    fun get_LoggingUser(bstrVal: CValuesRef<*>?): Int = memScoped { get_LoggingUser(bstrVal?.getPointer(this)) }
    fun put_LoggingFlags(lVal: Int): Int = checkHresult(abiIGPMRSOP_13(ptr, lVal))
    fun get_LoggingFlags(lVal: CPointer<*>?): Int = checkHresult(abiIGPMRSOP_14(ptr, lVal))
    fun get_LoggingFlags(lVal: CValuesRef<*>?): Int = memScoped { get_LoggingFlags(lVal?.getPointer(this)) }
    fun put_PlanningFlags(lVal: Int): Int = checkHresult(abiIGPMRSOP_15(ptr, lVal))
    fun get_PlanningFlags(lVal: CPointer<*>?): Int = checkHresult(abiIGPMRSOP_16(ptr, lVal))
    fun get_PlanningFlags(lVal: CValuesRef<*>?): Int = memScoped { get_PlanningFlags(lVal?.getPointer(this)) }
    fun put_PlanningDomainController(bstrVal: CPointer<*>?): Int = checkHresult(abiIGPMRSOP_17(ptr, bstrVal))
    fun put_PlanningDomainController(bstrVal: CValuesRef<*>?): Int = memScoped { put_PlanningDomainController(bstrVal?.getPointer(this)) }
    fun get_PlanningDomainController(bstrVal: CPointer<*>?): Int = checkHresult(abiIGPMRSOP_18(ptr, bstrVal))
    fun get_PlanningDomainController(bstrVal: CValuesRef<*>?): Int = memScoped { get_PlanningDomainController(bstrVal?.getPointer(this)) }
    fun put_PlanningSiteName(bstrVal: CPointer<*>?): Int = checkHresult(abiIGPMRSOP_19(ptr, bstrVal))
    fun put_PlanningSiteName(bstrVal: CValuesRef<*>?): Int = memScoped { put_PlanningSiteName(bstrVal?.getPointer(this)) }
    fun get_PlanningSiteName(bstrVal: CPointer<*>?): Int = checkHresult(abiIGPMRSOP_20(ptr, bstrVal))
    fun get_PlanningSiteName(bstrVal: CValuesRef<*>?): Int = memScoped { get_PlanningSiteName(bstrVal?.getPointer(this)) }
    fun put_PlanningUser(bstrVal: CPointer<*>?): Int = checkHresult(abiIGPMRSOP_21(ptr, bstrVal))
    fun put_PlanningUser(bstrVal: CValuesRef<*>?): Int = memScoped { put_PlanningUser(bstrVal?.getPointer(this)) }
    fun get_PlanningUser(bstrVal: CPointer<*>?): Int = checkHresult(abiIGPMRSOP_22(ptr, bstrVal))
    fun get_PlanningUser(bstrVal: CValuesRef<*>?): Int = memScoped { get_PlanningUser(bstrVal?.getPointer(this)) }
    fun put_PlanningUserSOM(bstrVal: CPointer<*>?): Int = checkHresult(abiIGPMRSOP_23(ptr, bstrVal))
    fun put_PlanningUserSOM(bstrVal: CValuesRef<*>?): Int = memScoped { put_PlanningUserSOM(bstrVal?.getPointer(this)) }
    fun get_PlanningUserSOM(bstrVal: CPointer<*>?): Int = checkHresult(abiIGPMRSOP_24(ptr, bstrVal))
    fun get_PlanningUserSOM(bstrVal: CValuesRef<*>?): Int = memScoped { get_PlanningUserSOM(bstrVal?.getPointer(this)) }
    fun put_PlanningUserWMIFilters(varVal: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIGPMRSOP_25(ptr, varVal))
    fun get_PlanningUserWMIFilters(varVal: CPointer<*>?): Int = checkHresult(abiIGPMRSOP_26(ptr, varVal))
    fun get_PlanningUserWMIFilters(varVal: CValuesRef<*>?): Int = memScoped { get_PlanningUserWMIFilters(varVal?.getPointer(this)) }
    fun put_PlanningUserSecurityGroups(varVal: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIGPMRSOP_27(ptr, varVal))
    fun get_PlanningUserSecurityGroups(varVal: CPointer<*>?): Int = checkHresult(abiIGPMRSOP_28(ptr, varVal))
    fun get_PlanningUserSecurityGroups(varVal: CValuesRef<*>?): Int = memScoped { get_PlanningUserSecurityGroups(varVal?.getPointer(this)) }
    fun put_PlanningComputer(bstrVal: CPointer<*>?): Int = checkHresult(abiIGPMRSOP_29(ptr, bstrVal))
    fun put_PlanningComputer(bstrVal: CValuesRef<*>?): Int = memScoped { put_PlanningComputer(bstrVal?.getPointer(this)) }
    fun get_PlanningComputer(bstrVal: CPointer<*>?): Int = checkHresult(abiIGPMRSOP_30(ptr, bstrVal))
    fun get_PlanningComputer(bstrVal: CValuesRef<*>?): Int = memScoped { get_PlanningComputer(bstrVal?.getPointer(this)) }
    fun put_PlanningComputerSOM(bstrVal: CPointer<*>?): Int = checkHresult(abiIGPMRSOP_31(ptr, bstrVal))
    fun put_PlanningComputerSOM(bstrVal: CValuesRef<*>?): Int = memScoped { put_PlanningComputerSOM(bstrVal?.getPointer(this)) }
    fun get_PlanningComputerSOM(bstrVal: CPointer<*>?): Int = checkHresult(abiIGPMRSOP_32(ptr, bstrVal))
    fun get_PlanningComputerSOM(bstrVal: CValuesRef<*>?): Int = memScoped { get_PlanningComputerSOM(bstrVal?.getPointer(this)) }
    fun put_PlanningComputerWMIFilters(varVal: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIGPMRSOP_33(ptr, varVal))
    fun get_PlanningComputerWMIFilters(varVal: CPointer<*>?): Int = checkHresult(abiIGPMRSOP_34(ptr, varVal))
    fun get_PlanningComputerWMIFilters(varVal: CValuesRef<*>?): Int = memScoped { get_PlanningComputerWMIFilters(varVal?.getPointer(this)) }
    fun put_PlanningComputerSecurityGroups(varVal: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIGPMRSOP_35(ptr, varVal))
    fun get_PlanningComputerSecurityGroups(varVal: CPointer<*>?): Int = checkHresult(abiIGPMRSOP_36(ptr, varVal))
    fun get_PlanningComputerSecurityGroups(varVal: CValuesRef<*>?): Int = memScoped { get_PlanningComputerSecurityGroups(varVal?.getPointer(this)) }
    fun LoggingEnumerateUsers(varVal: CPointer<*>?): Int = checkHresult(abiIGPMRSOP_37(ptr, varVal))
    fun LoggingEnumerateUsers(varVal: CValuesRef<*>?): Int = memScoped { LoggingEnumerateUsers(varVal?.getPointer(this)) }
    fun CreateQueryResults(): Int = checkHresult(abiIGPMRSOP_38(ptr))
    fun ReleaseQueryResults(): Int = checkHresult(abiIGPMRSOP_39(ptr))
    fun GenerateReport(gpmReportType: Int, pvarGPMProgress: CPointer<*>?, pvarGPMCancel: CPointer<*>?, ppIGPMResult: CPointer<*>?): Int = checkHresult(abiIGPMRSOP_40(ptr, gpmReportType, pvarGPMProgress, pvarGPMCancel, ppIGPMResult))
    fun GenerateReport(gpmReportType: Int, pvarGPMProgress: CValuesRef<*>?, pvarGPMCancel: CValuesRef<*>?, ppIGPMResult: CValuesRef<*>?): Int = memScoped { GenerateReport(gpmReportType, pvarGPMProgress?.getPointer(this), pvarGPMCancel?.getPointer(this), ppIGPMResult?.getPointer(this)) }
    fun GenerateReportToFile(gpmReportType: Int, bstrTargetFilePath: CPointer<*>?, ppIGPMResult: CPointer<*>?): Int = checkHresult(abiIGPMRSOP_41(ptr, gpmReportType, bstrTargetFilePath, ppIGPMResult))
    fun GenerateReportToFile(gpmReportType: Int, bstrTargetFilePath: CValuesRef<*>?, ppIGPMResult: CValuesRef<*>?): Int = memScoped { GenerateReportToFile(gpmReportType, bstrTargetFilePath?.getPointer(this), ppIGPMResult?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x49ed785au, 0x3237u, 0x4ff2u, 0xb1f0fdf5a8d5a1eeuL)
    }
}

interface IGPMRSOPImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Mode(pVal: COpaquePointer?): Int
    fun get_Namespace(bstrVal: COpaquePointer?): Int
    fun put_LoggingComputer(bstrVal: COpaquePointer?): Int
    fun get_LoggingComputer(bstrVal: COpaquePointer?): Int
    fun put_LoggingUser(bstrVal: COpaquePointer?): Int
    fun get_LoggingUser(bstrVal: COpaquePointer?): Int
    fun put_LoggingFlags(lVal: Int): Int
    fun get_LoggingFlags(lVal: COpaquePointer?): Int
    fun put_PlanningFlags(lVal: Int): Int
    fun get_PlanningFlags(lVal: COpaquePointer?): Int
    fun put_PlanningDomainController(bstrVal: COpaquePointer?): Int
    fun get_PlanningDomainController(bstrVal: COpaquePointer?): Int
    fun put_PlanningSiteName(bstrVal: COpaquePointer?): Int
    fun get_PlanningSiteName(bstrVal: COpaquePointer?): Int
    fun put_PlanningUser(bstrVal: COpaquePointer?): Int
    fun get_PlanningUser(bstrVal: COpaquePointer?): Int
    fun put_PlanningUserSOM(bstrVal: COpaquePointer?): Int
    fun get_PlanningUserSOM(bstrVal: COpaquePointer?): Int
    fun get_PlanningUserWMIFilters(varVal: COpaquePointer?): Int
    fun get_PlanningUserSecurityGroups(varVal: COpaquePointer?): Int
    fun put_PlanningComputer(bstrVal: COpaquePointer?): Int
    fun get_PlanningComputer(bstrVal: COpaquePointer?): Int
    fun put_PlanningComputerSOM(bstrVal: COpaquePointer?): Int
    fun get_PlanningComputerSOM(bstrVal: COpaquePointer?): Int
    fun get_PlanningComputerWMIFilters(varVal: COpaquePointer?): Int
    fun get_PlanningComputerSecurityGroups(varVal: COpaquePointer?): Int
    fun LoggingEnumerateUsers(varVal: COpaquePointer?): Int
    fun CreateQueryResults(): Int
    fun ReleaseQueryResults(): Int
    fun GenerateReport(gpmReportType: Int, pvarGPMProgress: COpaquePointer?, pvarGPMCancel: COpaquePointer?, ppIGPMResult: COpaquePointer?): Int
    fun GenerateReportToFile(gpmReportType: Int, bstrTargetFilePath: COpaquePointer?, ppIGPMResult: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x49ed785au, 0x3237u, 0x4ff2u, 0xb1f0fdf5a8d5a1eeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x49ed785au, 0x3237u, 0x4ff2u, 0xb1f0fdf5a8d5a1eeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMRSOPImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMRSOPImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMRSOPImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMRSOPImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMRSOPImpl).get_Mode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMRSOPImpl).get_Namespace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMRSOPImpl).put_LoggingComputer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMRSOPImpl).get_LoggingComputer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMRSOPImpl).put_LoggingUser(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMRSOPImpl).get_LoggingUser(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IGPMRSOPImpl).put_LoggingFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMRSOPImpl).get_LoggingFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IGPMRSOPImpl).put_PlanningFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMRSOPImpl).get_PlanningFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMRSOPImpl).put_PlanningDomainController(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMRSOPImpl).get_PlanningDomainController(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMRSOPImpl).put_PlanningSiteName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMRSOPImpl).get_PlanningSiteName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMRSOPImpl).put_PlanningUser(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMRSOPImpl).get_PlanningUser(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMRSOPImpl).put_PlanningUserSOM(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMRSOPImpl).get_PlanningUserSOM(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMRSOPImpl).get_PlanningUserWMIFilters(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMRSOPImpl).get_PlanningUserSecurityGroups(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMRSOPImpl).put_PlanningComputer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMRSOPImpl).get_PlanningComputer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMRSOPImpl).put_PlanningComputerSOM(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMRSOPImpl).get_PlanningComputerSOM(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMRSOPImpl).get_PlanningComputerWMIFilters(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMRSOPImpl).get_PlanningComputerSecurityGroups(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMRSOPImpl).LoggingEnumerateUsers(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IGPMRSOPImpl).CreateQueryResults() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IGPMRSOPImpl).ReleaseQueryResults() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IGPMRSOPImpl).GenerateReport(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IGPMRSOPImpl).GenerateReportToFile(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIGPMResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMResult_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IGPMResult(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Status(ppIGPMStatusMsgCollection: CPointer<*>?): Int = checkHresult(abiIGPMResult_7(ptr, ppIGPMStatusMsgCollection))
    fun get_Status(ppIGPMStatusMsgCollection: CValuesRef<*>?): Int = memScoped { get_Status(ppIGPMStatusMsgCollection?.getPointer(this)) }
    fun get_Result(pvarResult: CPointer<*>?): Int = checkHresult(abiIGPMResult_8(ptr, pvarResult))
    fun get_Result(pvarResult: CValuesRef<*>?): Int = memScoped { get_Result(pvarResult?.getPointer(this)) }
    fun OverallStatus(): Int = checkHresult(abiIGPMResult_9(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x86dff7e9u, 0xf76fu, 0x42abu, 0x9570cebc6be8a52duL)
    }
}

interface IGPMResultImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Status(ppIGPMStatusMsgCollection: COpaquePointer?): Int
    fun get_Result(pvarResult: COpaquePointer?): Int
    fun OverallStatus(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x86dff7e9u, 0xf76fu, 0x42abu, 0x9570cebc6be8a52duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x86dff7e9u, 0xf76fu, 0x42abu, 0x9570cebc6be8a52duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMResultImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMResultImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMResultImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMResultImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMResultImpl).get_Status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMResultImpl).get_Result(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IGPMResultImpl).OverallStatus() } },
            ))
        }
    }
}

private fun abiIGPMSOM_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMSOM_8(self: COpaquePointer?, a0: Short): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGPMSOM_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMSOM_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMSOM_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIGPMSOM_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMSOM_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMSOM_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMSOM_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMSOM_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IGPMSOM(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_GPOInheritanceBlocked(pVal: CPointer<*>?): Int = checkHresult(abiIGPMSOM_7(ptr, pVal))
    fun get_GPOInheritanceBlocked(pVal: CValuesRef<*>?): Int = memScoped { get_GPOInheritanceBlocked(pVal?.getPointer(this)) }
    fun put_GPOInheritanceBlocked(newVal: Short): Int = checkHresult(abiIGPMSOM_8(ptr, newVal))
    fun get_Name(pVal: CPointer<*>?): Int = checkHresult(abiIGPMSOM_9(ptr, pVal))
    fun get_Name(pVal: CValuesRef<*>?): Int = memScoped { get_Name(pVal?.getPointer(this)) }
    fun get_Path(pVal: CPointer<*>?): Int = checkHresult(abiIGPMSOM_10(ptr, pVal))
    fun get_Path(pVal: CValuesRef<*>?): Int = memScoped { get_Path(pVal?.getPointer(this)) }
    fun CreateGPOLink(lLinkPos: Int, pGPO: CPointer<*>?, ppNewGPOLink: CPointer<*>?): Int = checkHresult(abiIGPMSOM_11(ptr, lLinkPos, pGPO, ppNewGPOLink))
    fun CreateGPOLink(lLinkPos: Int, pGPO: CValuesRef<*>?, ppNewGPOLink: CValuesRef<*>?): Int = memScoped { CreateGPOLink(lLinkPos, pGPO?.getPointer(this), ppNewGPOLink?.getPointer(this)) }
    fun get_Type(pVal: CPointer<*>?): Int = checkHresult(abiIGPMSOM_12(ptr, pVal))
    fun get_Type(pVal: CValuesRef<*>?): Int = memScoped { get_Type(pVal?.getPointer(this)) }
    fun GetGPOLinks(ppGPOLinks: CPointer<*>?): Int = checkHresult(abiIGPMSOM_13(ptr, ppGPOLinks))
    fun GetGPOLinks(ppGPOLinks: CValuesRef<*>?): Int = memScoped { GetGPOLinks(ppGPOLinks?.getPointer(this)) }
    fun GetInheritedGPOLinks(ppGPOLinks: CPointer<*>?): Int = checkHresult(abiIGPMSOM_14(ptr, ppGPOLinks))
    fun GetInheritedGPOLinks(ppGPOLinks: CValuesRef<*>?): Int = memScoped { GetInheritedGPOLinks(ppGPOLinks?.getPointer(this)) }
    fun GetSecurityInfo(ppSecurityInfo: CPointer<*>?): Int = checkHresult(abiIGPMSOM_15(ptr, ppSecurityInfo))
    fun GetSecurityInfo(ppSecurityInfo: CValuesRef<*>?): Int = memScoped { GetSecurityInfo(ppSecurityInfo?.getPointer(this)) }
    fun SetSecurityInfo(pSecurityInfo: CPointer<*>?): Int = checkHresult(abiIGPMSOM_16(ptr, pSecurityInfo))
    fun SetSecurityInfo(pSecurityInfo: CValuesRef<*>?): Int = memScoped { SetSecurityInfo(pSecurityInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0a7f09eu, 0x5a1u, 0x4f0cu, 0x81589e5c33684f6buL)
    }
}

interface IGPMSOMImpl : windows.win32.system.com.IDispatchImpl {
    fun get_GPOInheritanceBlocked(pVal: COpaquePointer?): Int
    fun put_GPOInheritanceBlocked(newVal: Short): Int
    fun get_Name(pVal: COpaquePointer?): Int
    fun get_Path(pVal: COpaquePointer?): Int
    fun CreateGPOLink(lLinkPos: Int, pGPO: COpaquePointer?, ppNewGPOLink: COpaquePointer?): Int
    fun get_Type(pVal: COpaquePointer?): Int
    fun GetGPOLinks(ppGPOLinks: COpaquePointer?): Int
    fun GetInheritedGPOLinks(ppGPOLinks: COpaquePointer?): Int
    fun GetSecurityInfo(ppSecurityInfo: COpaquePointer?): Int
    fun SetSecurityInfo(pSecurityInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0a7f09eu, 0x5a1u, 0x4f0cu, 0x81589e5c33684f6buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc0a7f09eu, 0x5a1u, 0x4f0cu, 0x81589e5c33684f6buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMSOMImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMSOMImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMSOMImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMSOMImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMSOMImpl).get_GPOInheritanceBlocked(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IGPMSOMImpl).put_GPOInheritanceBlocked(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMSOMImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMSOMImpl).get_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IGPMSOMImpl).CreateGPOLink(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMSOMImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMSOMImpl).GetGPOLinks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMSOMImpl).GetInheritedGPOLinks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMSOMImpl).GetSecurityInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMSOMImpl).SetSecurityInfo(a0) } },
            ))
        }
    }
}

private fun abiIGPMSOMCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMSOMCollection_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIGPMSOMCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IGPMSOMCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(pVal: CPointer<*>?): Int = checkHresult(abiIGPMSOMCollection_7(ptr, pVal))
    fun get_Count(pVal: CValuesRef<*>?): Int = memScoped { get_Count(pVal?.getPointer(this)) }
    fun get_Item(lIndex: Int, pVal: CPointer<*>?): Int = checkHresult(abiIGPMSOMCollection_8(ptr, lIndex, pVal))
    fun get_Item(lIndex: Int, pVal: CValuesRef<*>?): Int = memScoped { get_Item(lIndex, pVal?.getPointer(this)) }
    fun get__NewEnum(ppIGPMSOM: CPointer<*>?): Int = checkHresult(abiIGPMSOMCollection_9(ptr, ppIGPMSOM))
    fun get__NewEnum(ppIGPMSOM: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppIGPMSOM?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xadc1688eu, 0xe4u, 0x4495u, 0xabbabed200df0cabuL)
    }
}

interface IGPMSOMCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(pVal: COpaquePointer?): Int
    fun get_Item(lIndex: Int, pVal: COpaquePointer?): Int
    fun get__NewEnum(ppIGPMSOM: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xadc1688eu, 0xe4u, 0x4495u, 0xabbabed200df0cabuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xadc1688eu, 0xe4u, 0x4495u, 0xabbabed200df0cabuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMSOMCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMSOMCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMSOMCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMSOMCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMSOMCollectionImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IGPMSOMCollectionImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMSOMCollectionImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiIGPMSearchCriteria_7(self: COpaquePointer?, a0: Int, a1: Int, a2: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IGPMSearchCriteria(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Add(searchProperty: Int, searchOperation: Int, varValue: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIGPMSearchCriteria_7(ptr, searchProperty, searchOperation, varValue))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd6f11c42u, 0x829bu, 0x48d4u, 0x83f53615b67dfc22uL)
    }
}

interface IGPMSearchCriteriaImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd6f11c42u, 0x829bu, 0x48d4u, 0x83f53615b67dfc22uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd6f11c42u, 0x829bu, 0x48d4u, 0x83f53615b67dfc22uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMSearchCriteriaImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMSearchCriteriaImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMSearchCriteriaImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMSearchCriteriaImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                null,
            ))
        }
    }
}

private fun abiIGPMSecurityInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMSecurityInfo_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIGPMSecurityInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMSecurityInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMSecurityInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMSecurityInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IGPMSecurityInfo(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(pVal: CPointer<*>?): Int = checkHresult(abiIGPMSecurityInfo_7(ptr, pVal))
    fun get_Count(pVal: CValuesRef<*>?): Int = memScoped { get_Count(pVal?.getPointer(this)) }
    fun get_Item(lIndex: Int, pVal: CPointer<*>?): Int = checkHresult(abiIGPMSecurityInfo_8(ptr, lIndex, pVal))
    fun get_Item(lIndex: Int, pVal: CValuesRef<*>?): Int = memScoped { get_Item(lIndex, pVal?.getPointer(this)) }
    fun get__NewEnum(ppEnum: CPointer<*>?): Int = checkHresult(abiIGPMSecurityInfo_9(ptr, ppEnum))
    fun get__NewEnum(ppEnum: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppEnum?.getPointer(this)) }
    fun Add(pPerm: CPointer<*>?): Int = checkHresult(abiIGPMSecurityInfo_10(ptr, pPerm))
    fun Add(pPerm: CValuesRef<*>?): Int = memScoped { Add(pPerm?.getPointer(this)) }
    fun Remove(pPerm: CPointer<*>?): Int = checkHresult(abiIGPMSecurityInfo_11(ptr, pPerm))
    fun Remove(pPerm: CValuesRef<*>?): Int = memScoped { Remove(pPerm?.getPointer(this)) }
    fun RemoveTrustee(bstrTrustee: CPointer<*>?): Int = checkHresult(abiIGPMSecurityInfo_12(ptr, bstrTrustee))
    fun RemoveTrustee(bstrTrustee: CValuesRef<*>?): Int = memScoped { RemoveTrustee(bstrTrustee?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6c31ed4u, 0x1c93u, 0x4d3eu, 0xae84eb6d61161b60uL)
    }
}

interface IGPMSecurityInfoImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(pVal: COpaquePointer?): Int
    fun get_Item(lIndex: Int, pVal: COpaquePointer?): Int
    fun get__NewEnum(ppEnum: COpaquePointer?): Int
    fun Add(pPerm: COpaquePointer?): Int
    fun Remove(pPerm: COpaquePointer?): Int
    fun RemoveTrustee(bstrTrustee: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6c31ed4u, 0x1c93u, 0x4d3eu, 0xae84eb6d61161b60uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb6c31ed4u, 0x1c93u, 0x4d3eu, 0xae84eb6d61161b60uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMSecurityInfoImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMSecurityInfoImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMSecurityInfoImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMSecurityInfoImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMSecurityInfoImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IGPMSecurityInfoImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMSecurityInfoImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMSecurityInfoImpl).Add(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMSecurityInfoImpl).Remove(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMSecurityInfoImpl).RemoveTrustee(a0) } },
            ))
        }
    }
}

private fun abiIGPMSitesContainer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMSitesContainer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMSitesContainer_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMSitesContainer_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGPMSitesContainer_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IGPMSitesContainer(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_DomainController(pVal: CPointer<*>?): Int = checkHresult(abiIGPMSitesContainer_7(ptr, pVal))
    fun get_DomainController(pVal: CValuesRef<*>?): Int = memScoped { get_DomainController(pVal?.getPointer(this)) }
    fun get_Domain(pVal: CPointer<*>?): Int = checkHresult(abiIGPMSitesContainer_8(ptr, pVal))
    fun get_Domain(pVal: CValuesRef<*>?): Int = memScoped { get_Domain(pVal?.getPointer(this)) }
    fun get_Forest(pVal: CPointer<*>?): Int = checkHresult(abiIGPMSitesContainer_9(ptr, pVal))
    fun get_Forest(pVal: CValuesRef<*>?): Int = memScoped { get_Forest(pVal?.getPointer(this)) }
    fun GetSite(bstrSiteName: CPointer<*>?, ppSOM: CPointer<*>?): Int = checkHresult(abiIGPMSitesContainer_10(ptr, bstrSiteName, ppSOM))
    fun GetSite(bstrSiteName: CValuesRef<*>?, ppSOM: CValuesRef<*>?): Int = memScoped { GetSite(bstrSiteName?.getPointer(this), ppSOM?.getPointer(this)) }
    fun SearchSites(pIGPMSearchCriteria: CPointer<*>?, ppIGPMSOMCollection: CPointer<*>?): Int = checkHresult(abiIGPMSitesContainer_11(ptr, pIGPMSearchCriteria, ppIGPMSOMCollection))
    fun SearchSites(pIGPMSearchCriteria: CValuesRef<*>?, ppIGPMSOMCollection: CValuesRef<*>?): Int = memScoped { SearchSites(pIGPMSearchCriteria?.getPointer(this), ppIGPMSOMCollection?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4725a899u, 0x2782u, 0x4d27u, 0xa6bbd499246ffd72uL)
    }
}

interface IGPMSitesContainerImpl : windows.win32.system.com.IDispatchImpl {
    fun get_DomainController(pVal: COpaquePointer?): Int
    fun get_Domain(pVal: COpaquePointer?): Int
    fun get_Forest(pVal: COpaquePointer?): Int
    fun GetSite(bstrSiteName: COpaquePointer?, ppSOM: COpaquePointer?): Int
    fun SearchSites(pIGPMSearchCriteria: COpaquePointer?, ppIGPMSOMCollection: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4725a899u, 0x2782u, 0x4d27u, 0xa6bbd499246ffd72uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4725a899u, 0x2782u, 0x4d27u, 0xa6bbd499246ffd72uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMSitesContainerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMSitesContainerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMSitesContainerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMSitesContainerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMSitesContainerImpl).get_DomainController(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMSitesContainerImpl).get_Domain(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMSitesContainerImpl).get_Forest(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMSitesContainerImpl).GetSite(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGPMSitesContainerImpl).SearchSites(a0, a1) } },
            ))
        }
    }
}

private fun abiIGPMStarterGPO_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMStarterGPO_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMStarterGPO_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMStarterGPO_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMStarterGPO_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMStarterGPO_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMStarterGPO_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMStarterGPO_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMStarterGPO_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMStarterGPO_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMStarterGPO_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMStarterGPO_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMStarterGPO_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMStarterGPO_20(self: COpaquePointer?): Int = method(self, 20).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGPMStarterGPO_21(self: COpaquePointer?, a0: CPointer<*>?, a1: Short, a2: Short, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?, a10: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4), address(a5), address(a6), address(a7), address(a8), address(a9), address(a10))

private fun abiIGPMStarterGPO_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIGPMStarterGPO_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIGPMStarterGPO_24(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiIGPMStarterGPO_25(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIGPMStarterGPO_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMStarterGPO_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IGPMStarterGPO(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_DisplayName(pVal: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPO_7(ptr, pVal))
    fun get_DisplayName(pVal: CValuesRef<*>?): Int = memScoped { get_DisplayName(pVal?.getPointer(this)) }
    fun put_DisplayName(newVal: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPO_8(ptr, newVal))
    fun put_DisplayName(newVal: CValuesRef<*>?): Int = memScoped { put_DisplayName(newVal?.getPointer(this)) }
    fun get_Description(pVal: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPO_9(ptr, pVal))
    fun get_Description(pVal: CValuesRef<*>?): Int = memScoped { get_Description(pVal?.getPointer(this)) }
    fun put_Description(newVal: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPO_10(ptr, newVal))
    fun put_Description(newVal: CValuesRef<*>?): Int = memScoped { put_Description(newVal?.getPointer(this)) }
    fun get_Author(pVal: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPO_11(ptr, pVal))
    fun get_Author(pVal: CValuesRef<*>?): Int = memScoped { get_Author(pVal?.getPointer(this)) }
    fun get_Product(pVal: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPO_12(ptr, pVal))
    fun get_Product(pVal: CValuesRef<*>?): Int = memScoped { get_Product(pVal?.getPointer(this)) }
    fun get_CreationTime(pVal: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPO_13(ptr, pVal))
    fun get_CreationTime(pVal: CValuesRef<*>?): Int = memScoped { get_CreationTime(pVal?.getPointer(this)) }
    fun get_ID(pVal: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPO_14(ptr, pVal))
    fun get_ID(pVal: CValuesRef<*>?): Int = memScoped { get_ID(pVal?.getPointer(this)) }
    fun get_ModifiedTime(pVal: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPO_15(ptr, pVal))
    fun get_ModifiedTime(pVal: CValuesRef<*>?): Int = memScoped { get_ModifiedTime(pVal?.getPointer(this)) }
    fun get_Type(pVal: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPO_16(ptr, pVal))
    fun get_Type(pVal: CValuesRef<*>?): Int = memScoped { get_Type(pVal?.getPointer(this)) }
    fun get_ComputerVersion(pVal: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPO_17(ptr, pVal))
    fun get_ComputerVersion(pVal: CValuesRef<*>?): Int = memScoped { get_ComputerVersion(pVal?.getPointer(this)) }
    fun get_UserVersion(pVal: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPO_18(ptr, pVal))
    fun get_UserVersion(pVal: CValuesRef<*>?): Int = memScoped { get_UserVersion(pVal?.getPointer(this)) }
    fun get_StarterGPOVersion(pVal: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPO_19(ptr, pVal))
    fun get_StarterGPOVersion(pVal: CValuesRef<*>?): Int = memScoped { get_StarterGPOVersion(pVal?.getPointer(this)) }
    fun Delete(): Int = checkHresult(abiIGPMStarterGPO_20(ptr))
    fun Save(bstrSaveFile: CPointer<*>?, bOverwrite: Short, bSaveAsSystem: Short, bstrLanguage: CPointer<*>?, bstrAuthor: CPointer<*>?, bstrProduct: CPointer<*>?, bstrUniqueID: CPointer<*>?, bstrVersion: CPointer<*>?, pvarGPMProgress: CPointer<*>?, pvarGPMCancel: CPointer<*>?, ppIGPMResult: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPO_21(ptr, bstrSaveFile, bOverwrite, bSaveAsSystem, bstrLanguage, bstrAuthor, bstrProduct, bstrUniqueID, bstrVersion, pvarGPMProgress, pvarGPMCancel, ppIGPMResult))
    fun Save(bstrSaveFile: CValuesRef<*>?, bOverwrite: Short, bSaveAsSystem: Short, bstrLanguage: CValuesRef<*>?, bstrAuthor: CValuesRef<*>?, bstrProduct: CValuesRef<*>?, bstrUniqueID: CValuesRef<*>?, bstrVersion: CValuesRef<*>?, pvarGPMProgress: CValuesRef<*>?, pvarGPMCancel: CValuesRef<*>?, ppIGPMResult: CValuesRef<*>?): Int = memScoped { Save(bstrSaveFile?.getPointer(this), bOverwrite, bSaveAsSystem, bstrLanguage?.getPointer(this), bstrAuthor?.getPointer(this), bstrProduct?.getPointer(this), bstrUniqueID?.getPointer(this), bstrVersion?.getPointer(this), pvarGPMProgress?.getPointer(this), pvarGPMCancel?.getPointer(this), ppIGPMResult?.getPointer(this)) }
    fun Backup(bstrBackupDir: CPointer<*>?, bstrComment: CPointer<*>?, pvarGPMProgress: CPointer<*>?, pvarGPMCancel: CPointer<*>?, ppIGPMResult: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPO_22(ptr, bstrBackupDir, bstrComment, pvarGPMProgress, pvarGPMCancel, ppIGPMResult))
    fun Backup(bstrBackupDir: CValuesRef<*>?, bstrComment: CValuesRef<*>?, pvarGPMProgress: CValuesRef<*>?, pvarGPMCancel: CValuesRef<*>?, ppIGPMResult: CValuesRef<*>?): Int = memScoped { Backup(bstrBackupDir?.getPointer(this), bstrComment?.getPointer(this), pvarGPMProgress?.getPointer(this), pvarGPMCancel?.getPointer(this), ppIGPMResult?.getPointer(this)) }
    fun CopyTo(pvarNewDisplayName: CPointer<*>?, pvarGPMProgress: CPointer<*>?, pvarGPMCancel: CPointer<*>?, ppIGPMResult: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPO_23(ptr, pvarNewDisplayName, pvarGPMProgress, pvarGPMCancel, ppIGPMResult))
    fun CopyTo(pvarNewDisplayName: CValuesRef<*>?, pvarGPMProgress: CValuesRef<*>?, pvarGPMCancel: CValuesRef<*>?, ppIGPMResult: CValuesRef<*>?): Int = memScoped { CopyTo(pvarNewDisplayName?.getPointer(this), pvarGPMProgress?.getPointer(this), pvarGPMCancel?.getPointer(this), ppIGPMResult?.getPointer(this)) }
    fun GenerateReport(gpmReportType: Int, pvarGPMProgress: CPointer<*>?, pvarGPMCancel: CPointer<*>?, ppIGPMResult: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPO_24(ptr, gpmReportType, pvarGPMProgress, pvarGPMCancel, ppIGPMResult))
    fun GenerateReport(gpmReportType: Int, pvarGPMProgress: CValuesRef<*>?, pvarGPMCancel: CValuesRef<*>?, ppIGPMResult: CValuesRef<*>?): Int = memScoped { GenerateReport(gpmReportType, pvarGPMProgress?.getPointer(this), pvarGPMCancel?.getPointer(this), ppIGPMResult?.getPointer(this)) }
    fun GenerateReportToFile(gpmReportType: Int, bstrTargetFilePath: CPointer<*>?, ppIGPMResult: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPO_25(ptr, gpmReportType, bstrTargetFilePath, ppIGPMResult))
    fun GenerateReportToFile(gpmReportType: Int, bstrTargetFilePath: CValuesRef<*>?, ppIGPMResult: CValuesRef<*>?): Int = memScoped { GenerateReportToFile(gpmReportType, bstrTargetFilePath?.getPointer(this), ppIGPMResult?.getPointer(this)) }
    fun GetSecurityInfo(ppSecurityInfo: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPO_26(ptr, ppSecurityInfo))
    fun GetSecurityInfo(ppSecurityInfo: CValuesRef<*>?): Int = memScoped { GetSecurityInfo(ppSecurityInfo?.getPointer(this)) }
    fun SetSecurityInfo(pSecurityInfo: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPO_27(ptr, pSecurityInfo))
    fun SetSecurityInfo(pSecurityInfo: CValuesRef<*>?): Int = memScoped { SetSecurityInfo(pSecurityInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdfc3f61bu, 0x8880u, 0x4490u, 0x9337d29c7ba8c2f0uL)
    }
}

interface IGPMStarterGPOImpl : windows.win32.system.com.IDispatchImpl {
    fun get_DisplayName(pVal: COpaquePointer?): Int
    fun put_DisplayName(newVal: COpaquePointer?): Int
    fun get_Description(pVal: COpaquePointer?): Int
    fun put_Description(newVal: COpaquePointer?): Int
    fun get_Author(pVal: COpaquePointer?): Int
    fun get_Product(pVal: COpaquePointer?): Int
    fun get_CreationTime(pVal: COpaquePointer?): Int
    fun get_ID(pVal: COpaquePointer?): Int
    fun get_ModifiedTime(pVal: COpaquePointer?): Int
    fun get_Type(pVal: COpaquePointer?): Int
    fun get_ComputerVersion(pVal: COpaquePointer?): Int
    fun get_UserVersion(pVal: COpaquePointer?): Int
    fun get_StarterGPOVersion(pVal: COpaquePointer?): Int
    fun Delete(): Int
    fun Save(bstrSaveFile: COpaquePointer?, bOverwrite: Short, bSaveAsSystem: Short, bstrLanguage: COpaquePointer?, bstrAuthor: COpaquePointer?, bstrProduct: COpaquePointer?, bstrUniqueID: COpaquePointer?, bstrVersion: COpaquePointer?, pvarGPMProgress: COpaquePointer?, pvarGPMCancel: COpaquePointer?, ppIGPMResult: COpaquePointer?): Int
    fun Backup(bstrBackupDir: COpaquePointer?, bstrComment: COpaquePointer?, pvarGPMProgress: COpaquePointer?, pvarGPMCancel: COpaquePointer?, ppIGPMResult: COpaquePointer?): Int
    fun CopyTo(pvarNewDisplayName: COpaquePointer?, pvarGPMProgress: COpaquePointer?, pvarGPMCancel: COpaquePointer?, ppIGPMResult: COpaquePointer?): Int
    fun GenerateReport(gpmReportType: Int, pvarGPMProgress: COpaquePointer?, pvarGPMCancel: COpaquePointer?, ppIGPMResult: COpaquePointer?): Int
    fun GenerateReportToFile(gpmReportType: Int, bstrTargetFilePath: COpaquePointer?, ppIGPMResult: COpaquePointer?): Int
    fun GetSecurityInfo(ppSecurityInfo: COpaquePointer?): Int
    fun SetSecurityInfo(pSecurityInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdfc3f61bu, 0x8880u, 0x4490u, 0x9337d29c7ba8c2f0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdfc3f61bu, 0x8880u, 0x4490u, 0x9337d29c7ba8c2f0uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOImpl).get_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOImpl).put_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOImpl).get_Author(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOImpl).get_Product(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOImpl).get_CreationTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOImpl).get_ID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOImpl).get_ModifiedTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOImpl).get_ComputerVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOImpl).get_UserVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOImpl).get_StarterGPOVersion(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOImpl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short, a2: Short, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer?, a10: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOImpl).Save(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOImpl).Backup(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOImpl).CopyTo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOImpl).GenerateReport(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOImpl).GenerateReportToFile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOImpl).GetSecurityInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOImpl).SetSecurityInfo(a0) } },
            ))
        }
    }
}

private fun abiIGPMStarterGPOBackup_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMStarterGPOBackup_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMStarterGPOBackup_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMStarterGPOBackup_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMStarterGPOBackup_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMStarterGPOBackup_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMStarterGPOBackup_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMStarterGPOBackup_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMStarterGPOBackup_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGPMStarterGPOBackup_16(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiIGPMStarterGPOBackup_17(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

open class IGPMStarterGPOBackup(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_BackupDir(pbstrBackupDir: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPOBackup_7(ptr, pbstrBackupDir))
    fun get_BackupDir(pbstrBackupDir: CValuesRef<*>?): Int = memScoped { get_BackupDir(pbstrBackupDir?.getPointer(this)) }
    fun get_Comment(pbstrComment: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPOBackup_8(ptr, pbstrComment))
    fun get_Comment(pbstrComment: CValuesRef<*>?): Int = memScoped { get_Comment(pbstrComment?.getPointer(this)) }
    fun get_DisplayName(pbstrDisplayName: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPOBackup_9(ptr, pbstrDisplayName))
    fun get_DisplayName(pbstrDisplayName: CValuesRef<*>?): Int = memScoped { get_DisplayName(pbstrDisplayName?.getPointer(this)) }
    fun get_Domain(pbstrTemplateDomain: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPOBackup_10(ptr, pbstrTemplateDomain))
    fun get_Domain(pbstrTemplateDomain: CValuesRef<*>?): Int = memScoped { get_Domain(pbstrTemplateDomain?.getPointer(this)) }
    fun get_StarterGPOID(pbstrTemplateID: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPOBackup_11(ptr, pbstrTemplateID))
    fun get_StarterGPOID(pbstrTemplateID: CValuesRef<*>?): Int = memScoped { get_StarterGPOID(pbstrTemplateID?.getPointer(this)) }
    fun get_ID(pbstrID: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPOBackup_12(ptr, pbstrID))
    fun get_ID(pbstrID: CValuesRef<*>?): Int = memScoped { get_ID(pbstrID?.getPointer(this)) }
    fun get_Timestamp(pTimestamp: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPOBackup_13(ptr, pTimestamp))
    fun get_Timestamp(pTimestamp: CValuesRef<*>?): Int = memScoped { get_Timestamp(pTimestamp?.getPointer(this)) }
    fun get_Type(pType: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPOBackup_14(ptr, pType))
    fun get_Type(pType: CValuesRef<*>?): Int = memScoped { get_Type(pType?.getPointer(this)) }
    fun Delete(): Int = checkHresult(abiIGPMStarterGPOBackup_15(ptr))
    fun GenerateReport(gpmReportType: Int, pvarGPMProgress: CPointer<*>?, pvarGPMCancel: CPointer<*>?, ppIGPMResult: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPOBackup_16(ptr, gpmReportType, pvarGPMProgress, pvarGPMCancel, ppIGPMResult))
    fun GenerateReport(gpmReportType: Int, pvarGPMProgress: CValuesRef<*>?, pvarGPMCancel: CValuesRef<*>?, ppIGPMResult: CValuesRef<*>?): Int = memScoped { GenerateReport(gpmReportType, pvarGPMProgress?.getPointer(this), pvarGPMCancel?.getPointer(this), ppIGPMResult?.getPointer(this)) }
    fun GenerateReportToFile(gpmReportType: Int, bstrTargetFilePath: CPointer<*>?, ppIGPMResult: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPOBackup_17(ptr, gpmReportType, bstrTargetFilePath, ppIGPMResult))
    fun GenerateReportToFile(gpmReportType: Int, bstrTargetFilePath: CValuesRef<*>?, ppIGPMResult: CValuesRef<*>?): Int = memScoped { GenerateReportToFile(gpmReportType, bstrTargetFilePath?.getPointer(this), ppIGPMResult?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51d98edau, 0xa87eu, 0x43ddu, 0xb80a0b66ef1938d6uL)
    }
}

interface IGPMStarterGPOBackupImpl : windows.win32.system.com.IDispatchImpl {
    fun get_BackupDir(pbstrBackupDir: COpaquePointer?): Int
    fun get_Comment(pbstrComment: COpaquePointer?): Int
    fun get_DisplayName(pbstrDisplayName: COpaquePointer?): Int
    fun get_Domain(pbstrTemplateDomain: COpaquePointer?): Int
    fun get_StarterGPOID(pbstrTemplateID: COpaquePointer?): Int
    fun get_ID(pbstrID: COpaquePointer?): Int
    fun get_Timestamp(pTimestamp: COpaquePointer?): Int
    fun get_Type(pType: COpaquePointer?): Int
    fun Delete(): Int
    fun GenerateReport(gpmReportType: Int, pvarGPMProgress: COpaquePointer?, pvarGPMCancel: COpaquePointer?, ppIGPMResult: COpaquePointer?): Int
    fun GenerateReportToFile(gpmReportType: Int, bstrTargetFilePath: COpaquePointer?, ppIGPMResult: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51d98edau, 0xa87eu, 0x43ddu, 0xb80a0b66ef1938d6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51d98edau, 0xa87eu, 0x43ddu, 0xb80a0b66ef1938d6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOBackupImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOBackupImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOBackupImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOBackupImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOBackupImpl).get_BackupDir(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOBackupImpl).get_Comment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOBackupImpl).get_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOBackupImpl).get_Domain(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOBackupImpl).get_StarterGPOID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOBackupImpl).get_ID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOBackupImpl).get_Timestamp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOBackupImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOBackupImpl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOBackupImpl).GenerateReport(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOBackupImpl).GenerateReportToFile(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIGPMStarterGPOBackupCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMStarterGPOBackupCollection_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIGPMStarterGPOBackupCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IGPMStarterGPOBackupCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(pVal: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPOBackupCollection_7(ptr, pVal))
    fun get_Count(pVal: CValuesRef<*>?): Int = memScoped { get_Count(pVal?.getPointer(this)) }
    fun get_Item(lIndex: Int, pVal: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPOBackupCollection_8(ptr, lIndex, pVal))
    fun get_Item(lIndex: Int, pVal: CValuesRef<*>?): Int = memScoped { get_Item(lIndex, pVal?.getPointer(this)) }
    fun get__NewEnum(ppIGPMTmplBackup: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPOBackupCollection_9(ptr, ppIGPMTmplBackup))
    fun get__NewEnum(ppIGPMTmplBackup: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppIGPMTmplBackup?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc998031du, 0xadd0u, 0x4bb5u, 0x8dea298505d8423buL)
    }
}

interface IGPMStarterGPOBackupCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(pVal: COpaquePointer?): Int
    fun get_Item(lIndex: Int, pVal: COpaquePointer?): Int
    fun get__NewEnum(ppIGPMTmplBackup: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc998031du, 0xadd0u, 0x4bb5u, 0x8dea298505d8423buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc998031du, 0xadd0u, 0x4bb5u, 0x8dea298505d8423buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOBackupCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOBackupCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOBackupCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOBackupCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOBackupCollectionImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOBackupCollectionImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOBackupCollectionImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiIGPMStarterGPOCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMStarterGPOCollection_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIGPMStarterGPOCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IGPMStarterGPOCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(pVal: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPOCollection_7(ptr, pVal))
    fun get_Count(pVal: CValuesRef<*>?): Int = memScoped { get_Count(pVal?.getPointer(this)) }
    fun get_Item(lIndex: Int, pVal: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPOCollection_8(ptr, lIndex, pVal))
    fun get_Item(lIndex: Int, pVal: CValuesRef<*>?): Int = memScoped { get_Item(lIndex, pVal?.getPointer(this)) }
    fun get__NewEnum(ppIGPMTemplates: CPointer<*>?): Int = checkHresult(abiIGPMStarterGPOCollection_9(ptr, ppIGPMTemplates))
    fun get__NewEnum(ppIGPMTemplates: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppIGPMTemplates?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e522729u, 0x2219u, 0x44adu, 0x933a64dfd650c423uL)
    }
}

interface IGPMStarterGPOCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(pVal: COpaquePointer?): Int
    fun get_Item(lIndex: Int, pVal: COpaquePointer?): Int
    fun get__NewEnum(ppIGPMTemplates: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e522729u, 0x2219u, 0x44adu, 0x933a64dfd650c423uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2e522729u, 0x2219u, 0x44adu, 0x933a64dfd650c423uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOCollectionImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOCollectionImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStarterGPOCollectionImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiIGPMStatusMessage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMStatusMessage_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGPMStatusMessage_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMStatusMessage_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMStatusMessage_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGPMStatusMessage_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IGPMStatusMessage(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_ObjectPath(pVal: CPointer<*>?): Int = checkHresult(abiIGPMStatusMessage_7(ptr, pVal))
    fun get_ObjectPath(pVal: CValuesRef<*>?): Int = memScoped { get_ObjectPath(pVal?.getPointer(this)) }
    fun ErrorCode(): Int = checkHresult(abiIGPMStatusMessage_8(ptr))
    fun get_ExtensionName(pVal: CPointer<*>?): Int = checkHresult(abiIGPMStatusMessage_9(ptr, pVal))
    fun get_ExtensionName(pVal: CValuesRef<*>?): Int = memScoped { get_ExtensionName(pVal?.getPointer(this)) }
    fun get_SettingsName(pVal: CPointer<*>?): Int = checkHresult(abiIGPMStatusMessage_10(ptr, pVal))
    fun get_SettingsName(pVal: CValuesRef<*>?): Int = memScoped { get_SettingsName(pVal?.getPointer(this)) }
    fun OperationCode(): Int = checkHresult(abiIGPMStatusMessage_11(ptr))
    fun get_Message(pVal: CPointer<*>?): Int = checkHresult(abiIGPMStatusMessage_12(ptr, pVal))
    fun get_Message(pVal: CValuesRef<*>?): Int = memScoped { get_Message(pVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8496c22fu, 0xf3deu, 0x4a1fu, 0x8f58603caaa93d7buL)
    }
}

interface IGPMStatusMessageImpl : windows.win32.system.com.IDispatchImpl {
    fun get_ObjectPath(pVal: COpaquePointer?): Int
    fun ErrorCode(): Int
    fun get_ExtensionName(pVal: COpaquePointer?): Int
    fun get_SettingsName(pVal: COpaquePointer?): Int
    fun OperationCode(): Int
    fun get_Message(pVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8496c22fu, 0xf3deu, 0x4a1fu, 0x8f58603caaa93d7buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8496c22fu, 0xf3deu, 0x4a1fu, 0x8f58603caaa93d7buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStatusMessageImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMStatusMessageImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMStatusMessageImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMStatusMessageImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStatusMessageImpl).get_ObjectPath(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IGPMStatusMessageImpl).ErrorCode() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStatusMessageImpl).get_ExtensionName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStatusMessageImpl).get_SettingsName(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IGPMStatusMessageImpl).OperationCode() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStatusMessageImpl).get_Message(a0) } },
            ))
        }
    }
}

private fun abiIGPMStatusMsgCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMStatusMsgCollection_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIGPMStatusMsgCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IGPMStatusMsgCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(pVal: CPointer<*>?): Int = checkHresult(abiIGPMStatusMsgCollection_7(ptr, pVal))
    fun get_Count(pVal: CValuesRef<*>?): Int = memScoped { get_Count(pVal?.getPointer(this)) }
    fun get_Item(lIndex: Int, pVal: CPointer<*>?): Int = checkHresult(abiIGPMStatusMsgCollection_8(ptr, lIndex, pVal))
    fun get_Item(lIndex: Int, pVal: CValuesRef<*>?): Int = memScoped { get_Item(lIndex, pVal?.getPointer(this)) }
    fun get__NewEnum(pVal: CPointer<*>?): Int = checkHresult(abiIGPMStatusMsgCollection_9(ptr, pVal))
    fun get__NewEnum(pVal: CValuesRef<*>?): Int = memScoped { get__NewEnum(pVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b6e1af0u, 0x1a92u, 0x40f3u, 0xa59df36ac1f728b7uL)
    }
}

interface IGPMStatusMsgCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(pVal: COpaquePointer?): Int
    fun get_Item(lIndex: Int, pVal: COpaquePointer?): Int
    fun get__NewEnum(pVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b6e1af0u, 0x1a92u, 0x40f3u, 0xa59df36ac1f728b7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b6e1af0u, 0x1a92u, 0x40f3u, 0xa59df36ac1f728b7uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStatusMsgCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMStatusMsgCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMStatusMsgCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMStatusMsgCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStatusMsgCollectionImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IGPMStatusMsgCollectionImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMStatusMsgCollectionImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiIGPMTrustee_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMTrustee_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMTrustee_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMTrustee_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMTrustee_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IGPMTrustee(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_TrusteeSid(bstrVal: CPointer<*>?): Int = checkHresult(abiIGPMTrustee_7(ptr, bstrVal))
    fun get_TrusteeSid(bstrVal: CValuesRef<*>?): Int = memScoped { get_TrusteeSid(bstrVal?.getPointer(this)) }
    fun get_TrusteeName(bstrVal: CPointer<*>?): Int = checkHresult(abiIGPMTrustee_8(ptr, bstrVal))
    fun get_TrusteeName(bstrVal: CValuesRef<*>?): Int = memScoped { get_TrusteeName(bstrVal?.getPointer(this)) }
    fun get_TrusteeDomain(bstrVal: CPointer<*>?): Int = checkHresult(abiIGPMTrustee_9(ptr, bstrVal))
    fun get_TrusteeDomain(bstrVal: CValuesRef<*>?): Int = memScoped { get_TrusteeDomain(bstrVal?.getPointer(this)) }
    fun get_TrusteeDSPath(pVal: CPointer<*>?): Int = checkHresult(abiIGPMTrustee_10(ptr, pVal))
    fun get_TrusteeDSPath(pVal: CValuesRef<*>?): Int = memScoped { get_TrusteeDSPath(pVal?.getPointer(this)) }
    fun get_TrusteeType(lVal: CPointer<*>?): Int = checkHresult(abiIGPMTrustee_11(ptr, lVal))
    fun get_TrusteeType(lVal: CValuesRef<*>?): Int = memScoped { get_TrusteeType(lVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b466da8u, 0xc1a4u, 0x4b2au, 0x999abefcdd56cefbuL)
    }
}

interface IGPMTrusteeImpl : windows.win32.system.com.IDispatchImpl {
    fun get_TrusteeSid(bstrVal: COpaquePointer?): Int
    fun get_TrusteeName(bstrVal: COpaquePointer?): Int
    fun get_TrusteeDomain(bstrVal: COpaquePointer?): Int
    fun get_TrusteeDSPath(pVal: COpaquePointer?): Int
    fun get_TrusteeType(lVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b466da8u, 0xc1a4u, 0x4b2au, 0x999abefcdd56cefbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3b466da8u, 0xc1a4u, 0x4b2au, 0x999abefcdd56cefbuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMTrusteeImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMTrusteeImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMTrusteeImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMTrusteeImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMTrusteeImpl).get_TrusteeSid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMTrusteeImpl).get_TrusteeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMTrusteeImpl).get_TrusteeDomain(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMTrusteeImpl).get_TrusteeDSPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMTrusteeImpl).get_TrusteeType(a0) } },
            ))
        }
    }
}

private fun abiIGPMWMIFilter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMWMIFilter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMWMIFilter_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMWMIFilter_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMWMIFilter_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMWMIFilter_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMWMIFilter_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMWMIFilter_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IGPMWMIFilter(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Path(pVal: CPointer<*>?): Int = checkHresult(abiIGPMWMIFilter_7(ptr, pVal))
    fun get_Path(pVal: CValuesRef<*>?): Int = memScoped { get_Path(pVal?.getPointer(this)) }
    fun put_Name(newVal: CPointer<*>?): Int = checkHresult(abiIGPMWMIFilter_8(ptr, newVal))
    fun put_Name(newVal: CValuesRef<*>?): Int = memScoped { put_Name(newVal?.getPointer(this)) }
    fun get_Name(pVal: CPointer<*>?): Int = checkHresult(abiIGPMWMIFilter_9(ptr, pVal))
    fun get_Name(pVal: CValuesRef<*>?): Int = memScoped { get_Name(pVal?.getPointer(this)) }
    fun put_Description(newVal: CPointer<*>?): Int = checkHresult(abiIGPMWMIFilter_10(ptr, newVal))
    fun put_Description(newVal: CValuesRef<*>?): Int = memScoped { put_Description(newVal?.getPointer(this)) }
    fun get_Description(pVal: CPointer<*>?): Int = checkHresult(abiIGPMWMIFilter_11(ptr, pVal))
    fun get_Description(pVal: CValuesRef<*>?): Int = memScoped { get_Description(pVal?.getPointer(this)) }
    fun GetQueryList(pQryList: CPointer<*>?): Int = checkHresult(abiIGPMWMIFilter_12(ptr, pQryList))
    fun GetQueryList(pQryList: CValuesRef<*>?): Int = memScoped { GetQueryList(pQryList?.getPointer(this)) }
    fun GetSecurityInfo(ppSecurityInfo: CPointer<*>?): Int = checkHresult(abiIGPMWMIFilter_13(ptr, ppSecurityInfo))
    fun GetSecurityInfo(ppSecurityInfo: CValuesRef<*>?): Int = memScoped { GetSecurityInfo(ppSecurityInfo?.getPointer(this)) }
    fun SetSecurityInfo(pSecurityInfo: CPointer<*>?): Int = checkHresult(abiIGPMWMIFilter_14(ptr, pSecurityInfo))
    fun SetSecurityInfo(pSecurityInfo: CValuesRef<*>?): Int = memScoped { SetSecurityInfo(pSecurityInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef2ff9b4u, 0x3c27u, 0x459au, 0xb979038305cec75duL)
    }
}

interface IGPMWMIFilterImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Path(pVal: COpaquePointer?): Int
    fun put_Name(newVal: COpaquePointer?): Int
    fun get_Name(pVal: COpaquePointer?): Int
    fun put_Description(newVal: COpaquePointer?): Int
    fun get_Description(pVal: COpaquePointer?): Int
    fun GetQueryList(pQryList: COpaquePointer?): Int
    fun GetSecurityInfo(ppSecurityInfo: COpaquePointer?): Int
    fun SetSecurityInfo(pSecurityInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef2ff9b4u, 0x3c27u, 0x459au, 0xb979038305cec75duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xef2ff9b4u, 0x3c27u, 0x459au, 0xb979038305cec75duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMWMIFilterImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMWMIFilterImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMWMIFilterImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMWMIFilterImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMWMIFilterImpl).get_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMWMIFilterImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMWMIFilterImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMWMIFilterImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMWMIFilterImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMWMIFilterImpl).GetQueryList(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMWMIFilterImpl).GetSecurityInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMWMIFilterImpl).SetSecurityInfo(a0) } },
            ))
        }
    }
}

private fun abiIGPMWMIFilterCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGPMWMIFilterCollection_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIGPMWMIFilterCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IGPMWMIFilterCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(pVal: CPointer<*>?): Int = checkHresult(abiIGPMWMIFilterCollection_7(ptr, pVal))
    fun get_Count(pVal: CValuesRef<*>?): Int = memScoped { get_Count(pVal?.getPointer(this)) }
    fun get_Item(lIndex: Int, pVal: CPointer<*>?): Int = checkHresult(abiIGPMWMIFilterCollection_8(ptr, lIndex, pVal))
    fun get_Item(lIndex: Int, pVal: CValuesRef<*>?): Int = memScoped { get_Item(lIndex, pVal?.getPointer(this)) }
    fun get__NewEnum(pVal: CPointer<*>?): Int = checkHresult(abiIGPMWMIFilterCollection_9(ptr, pVal))
    fun get__NewEnum(pVal: CValuesRef<*>?): Int = memScoped { get__NewEnum(pVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5782d582u, 0x1a36u, 0x4661u, 0x8a94c3c32551945buL)
    }
}

interface IGPMWMIFilterCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(pVal: COpaquePointer?): Int
    fun get_Item(lIndex: Int, pVal: COpaquePointer?): Int
    fun get__NewEnum(pVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5782d582u, 0x1a36u, 0x4661u, 0x8a94c3c32551945buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5782d582u, 0x1a36u, 0x4661u, 0x8a94c3c32551945buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMWMIFilterCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGPMWMIFilterCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGPMWMIFilterCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGPMWMIFilterCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMWMIFilterCollectionImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IGPMWMIFilterCollectionImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGPMWMIFilterCollectionImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiIGroupPolicyObject_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIGroupPolicyObject_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIGroupPolicyObject_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGroupPolicyObject_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIGroupPolicyObject_7(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

private fun abiIGroupPolicyObject_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGroupPolicyObject_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIGroupPolicyObject_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIGroupPolicyObject_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGroupPolicyObject_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIGroupPolicyObject_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2)

private fun abiIGroupPolicyObject_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2)

private fun abiIGroupPolicyObject_15(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIGroupPolicyObject_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGroupPolicyObject_17(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIGroupPolicyObject_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGroupPolicyObject_19(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIGroupPolicyObject_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IGroupPolicyObject(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun New(pszDomainName: CPointer<*>?, pszDisplayName: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIGroupPolicyObject_3(ptr, pszDomainName, pszDisplayName, dwFlags))
    fun New(pszDomainName: CValuesRef<*>?, pszDisplayName: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { New(pszDomainName?.getPointer(this), pszDisplayName?.getPointer(this), dwFlags) }
    fun OpenDSGPO(pszPath: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIGroupPolicyObject_4(ptr, pszPath, dwFlags))
    fun OpenDSGPO(pszPath: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { OpenDSGPO(pszPath?.getPointer(this), dwFlags) }
    fun OpenLocalMachineGPO(dwFlags: UInt): Int = checkHresult(abiIGroupPolicyObject_5(ptr, dwFlags))
    fun OpenRemoteMachineGPO(pszComputerName: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIGroupPolicyObject_6(ptr, pszComputerName, dwFlags))
    fun OpenRemoteMachineGPO(pszComputerName: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { OpenRemoteMachineGPO(pszComputerName?.getPointer(this), dwFlags) }
    fun Save(bMachine: Int, bAdd: Int, pGuidExtension: CPointer<*>?, pGuid: CPointer<*>?): Int = checkHresult(abiIGroupPolicyObject_7(ptr, bMachine, bAdd, pGuidExtension, pGuid))
    fun Save(bMachine: Int, bAdd: Int, pGuidExtension: CValuesRef<*>?, pGuid: CValuesRef<*>?): Int = memScoped { Save(bMachine, bAdd, pGuidExtension?.getPointer(this), pGuid?.getPointer(this)) }
    fun Delete(): Int = checkHresult(abiIGroupPolicyObject_8(ptr))
    fun GetName(pszName: CPointer<*>?, cchMaxLength: Int): Int = checkHresult(abiIGroupPolicyObject_9(ptr, pszName, cchMaxLength))
    fun GetName(pszName: CValuesRef<*>?, cchMaxLength: Int): Int = memScoped { GetName(pszName?.getPointer(this), cchMaxLength) }
    fun GetDisplayName(pszName: CPointer<*>?, cchMaxLength: Int): Int = checkHresult(abiIGroupPolicyObject_10(ptr, pszName, cchMaxLength))
    fun GetDisplayName(pszName: CValuesRef<*>?, cchMaxLength: Int): Int = memScoped { GetDisplayName(pszName?.getPointer(this), cchMaxLength) }
    fun SetDisplayName(pszName: CPointer<*>?): Int = checkHresult(abiIGroupPolicyObject_11(ptr, pszName))
    fun SetDisplayName(pszName: CValuesRef<*>?): Int = memScoped { SetDisplayName(pszName?.getPointer(this)) }
    fun GetPath(pszPath: CPointer<*>?, cchMaxLength: Int): Int = checkHresult(abiIGroupPolicyObject_12(ptr, pszPath, cchMaxLength))
    fun GetPath(pszPath: CValuesRef<*>?, cchMaxLength: Int): Int = memScoped { GetPath(pszPath?.getPointer(this), cchMaxLength) }
    fun GetDSPath(dwSection: UInt, pszPath: CPointer<*>?, cchMaxPath: Int): Int = checkHresult(abiIGroupPolicyObject_13(ptr, dwSection, pszPath, cchMaxPath))
    fun GetDSPath(dwSection: UInt, pszPath: CValuesRef<*>?, cchMaxPath: Int): Int = memScoped { GetDSPath(dwSection, pszPath?.getPointer(this), cchMaxPath) }
    fun GetFileSysPath(dwSection: UInt, pszPath: CPointer<*>?, cchMaxPath: Int): Int = checkHresult(abiIGroupPolicyObject_14(ptr, dwSection, pszPath, cchMaxPath))
    fun GetFileSysPath(dwSection: UInt, pszPath: CValuesRef<*>?, cchMaxPath: Int): Int = memScoped { GetFileSysPath(dwSection, pszPath?.getPointer(this), cchMaxPath) }
    fun GetRegistryKey(dwSection: UInt, hKey: CPointer<*>?): Int = checkHresult(abiIGroupPolicyObject_15(ptr, dwSection, hKey))
    fun GetRegistryKey(dwSection: UInt, hKey: CValuesRef<*>?): Int = memScoped { GetRegistryKey(dwSection, hKey?.getPointer(this)) }
    fun GetOptions(dwOptions: CPointer<*>?): Int = checkHresult(abiIGroupPolicyObject_16(ptr, dwOptions))
    fun GetOptions(dwOptions: CValuesRef<*>?): Int = memScoped { GetOptions(dwOptions?.getPointer(this)) }
    fun SetOptions(dwOptions: UInt, dwMask: UInt): Int = checkHresult(abiIGroupPolicyObject_17(ptr, dwOptions, dwMask))
    fun GetType(gpoType: CPointer<*>?): Int = checkHresult(abiIGroupPolicyObject_18(ptr, gpoType))
    fun GetType(gpoType: CValuesRef<*>?): Int = memScoped { GetType(gpoType?.getPointer(this)) }
    fun GetMachineName(pszName: CPointer<*>?, cchMaxLength: Int): Int = checkHresult(abiIGroupPolicyObject_19(ptr, pszName, cchMaxLength))
    fun GetMachineName(pszName: CValuesRef<*>?, cchMaxLength: Int): Int = memScoped { GetMachineName(pszName?.getPointer(this), cchMaxLength) }
    fun GetPropertySheetPages(hPages: CPointer<*>?, uPageCount: CPointer<*>?): Int = checkHresult(abiIGroupPolicyObject_20(ptr, hPages, uPageCount))
    fun GetPropertySheetPages(hPages: CValuesRef<*>?, uPageCount: CValuesRef<*>?): Int = memScoped { GetPropertySheetPages(hPages?.getPointer(this), uPageCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea502723u, 0xa23du, 0x11d1u, 0xa7d30000f87571e3uL)
    }
}

interface IGroupPolicyObjectImpl {
    fun New(pszDomainName: COpaquePointer?, pszDisplayName: COpaquePointer?, dwFlags: UInt): Int
    fun OpenDSGPO(pszPath: COpaquePointer?, dwFlags: UInt): Int
    fun OpenLocalMachineGPO(dwFlags: UInt): Int
    fun OpenRemoteMachineGPO(pszComputerName: COpaquePointer?, dwFlags: UInt): Int
    fun Save(bMachine: Int, bAdd: Int, pGuidExtension: COpaquePointer?, pGuid: COpaquePointer?): Int
    fun Delete(): Int
    fun GetName(pszName: COpaquePointer?, cchMaxLength: Int): Int
    fun GetDisplayName(pszName: COpaquePointer?, cchMaxLength: Int): Int
    fun SetDisplayName(pszName: COpaquePointer?): Int
    fun GetPath(pszPath: COpaquePointer?, cchMaxLength: Int): Int
    fun GetDSPath(dwSection: UInt, pszPath: COpaquePointer?, cchMaxPath: Int): Int
    fun GetFileSysPath(dwSection: UInt, pszPath: COpaquePointer?, cchMaxPath: Int): Int
    fun GetRegistryKey(dwSection: UInt, hKey: COpaquePointer?): Int
    fun GetOptions(dwOptions: COpaquePointer?): Int
    fun SetOptions(dwOptions: UInt, dwMask: UInt): Int
    fun GetType(gpoType: COpaquePointer?): Int
    fun GetMachineName(pszName: COpaquePointer?, cchMaxLength: Int): Int
    fun GetPropertySheetPages(hPages: COpaquePointer?, uPageCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea502723u, 0xa23du, 0x11d1u, 0xa7d30000f87571e3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xea502723u, 0xa23du, 0x11d1u, 0xa7d30000f87571e3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IGroupPolicyObjectImpl).New(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IGroupPolicyObjectImpl).OpenDSGPO(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IGroupPolicyObjectImpl).OpenLocalMachineGPO(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IGroupPolicyObjectImpl).OpenRemoteMachineGPO(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IGroupPolicyObjectImpl).Save(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IGroupPolicyObjectImpl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IGroupPolicyObjectImpl).GetName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IGroupPolicyObjectImpl).GetDisplayName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGroupPolicyObjectImpl).SetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IGroupPolicyObjectImpl).GetPath(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IGroupPolicyObjectImpl).GetDSPath(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IGroupPolicyObjectImpl).GetFileSysPath(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IGroupPolicyObjectImpl).GetRegistryKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGroupPolicyObjectImpl).GetOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IGroupPolicyObjectImpl).SetOptions(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGroupPolicyObjectImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IGroupPolicyObjectImpl).GetMachineName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGroupPolicyObjectImpl).GetPropertySheetPages(a0, a1) } },
            ))
        }
    }
}

class INSTALLDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Spec: INSTALLSPEC get() = memberAt(8L)
}

class INSTALLSPEC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _AppName_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 8)

        var Name: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        val GPOId: GUID get() = memberAt(8L)
    }

    class _COMClass_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(20, 4)

        val Clsid: GUID get() = memberAt(0L)
        var ClsCtx: UInt
            get() = memberAt<UIntVar>(16L).value
            set(value) {
                memberAt<UIntVar>(16L).value = value
            }
    }

    val AppName: _AppName_e__Struct get() = memberAt(0L)
    var FileExt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ProgId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val COMClass: _COMClass_e__Struct get() = memberAt(0L)
}

typealias INSTALLSPECTYPE = Int

const val APPNAME: Int = 1

const val FILEEXT: Int = 2

const val PROGID: Int = 3

const val COMCLASS: Int = 4

private fun abiIRSOPInformation_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2)

private fun abiIRSOPInformation_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRSOPInformation_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4))

open class IRSOPInformation(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetNamespace(dwSection: UInt, pszName: CPointer<*>?, cchMaxLength: Int): Int = checkHresult(abiIRSOPInformation_3(ptr, dwSection, pszName, cchMaxLength))
    fun GetNamespace(dwSection: UInt, pszName: CValuesRef<*>?, cchMaxLength: Int): Int = memScoped { GetNamespace(dwSection, pszName?.getPointer(this), cchMaxLength) }
    fun GetFlags(pdwFlags: CPointer<*>?): Int = checkHresult(abiIRSOPInformation_4(ptr, pdwFlags))
    fun GetFlags(pdwFlags: CValuesRef<*>?): Int = memScoped { GetFlags(pdwFlags?.getPointer(this)) }
    fun GetEventLogEntryText(pszEventSource: CPointer<*>?, pszEventLogName: CPointer<*>?, pszEventTime: CPointer<*>?, dwEventID: UInt, ppszText: CPointer<*>?): Int = checkHresult(abiIRSOPInformation_5(ptr, pszEventSource, pszEventLogName, pszEventTime, dwEventID, ppszText))
    fun GetEventLogEntryText(pszEventSource: CValuesRef<*>?, pszEventLogName: CValuesRef<*>?, pszEventTime: CValuesRef<*>?, dwEventID: UInt, ppszText: CValuesRef<*>?): Int = memScoped { GetEventLogEntryText(pszEventSource?.getPointer(this), pszEventLogName?.getPointer(this), pszEventTime?.getPointer(this), dwEventID, ppszText?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a5a81b5u, 0xd9c7u, 0x49efu, 0x9d11ddf50968c48duL)
    }
}

interface IRSOPInformationImpl {
    fun GetNamespace(dwSection: UInt, pszName: COpaquePointer?, cchMaxLength: Int): Int
    fun GetFlags(pdwFlags: COpaquePointer?): Int
    fun GetEventLogEntryText(pszEventSource: COpaquePointer?, pszEventLogName: COpaquePointer?, pszEventTime: COpaquePointer?, dwEventID: UInt, ppszText: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a5a81b5u, 0xd9c7u, 0x49efu, 0x9d11ddf50968c48duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9a5a81b5u, 0xd9c7u, 0x49efu, 0x9d11ddf50968c48duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IRSOPInformationImpl).GetNamespace(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRSOPInformationImpl).GetFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRSOPInformationImpl).GetEventLogEntryText(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

class LOCALMANAGEDAPPLICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pszDeploymentName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszPolicyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszProductId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwState: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class MANAGEDAPPLICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    var pszPackageName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszPublisher: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwVersionHi: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwVersionLo: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwRevision: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val GpoId: GUID get() = memberAt(28L)
    var pszPolicyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    val ProductId: GUID get() = memberAt(56L)
    var Language: UShort
        get() = memberAt<UShortVar>(72L).value
        set(value) {
            memberAt<UShortVar>(72L).value = value
        }
    var pszOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var pszCompany: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var pszComments: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var pszContact: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var pszSupportUrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var dwPathType: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var bInstalled: Int
        get() = memberAt<IntVar>(124L).value
        set(value) {
            memberAt<IntVar>(124L).value = value
        }
}

class POLICYSETTINGSTATUSINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var szKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var szEventSource: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var szEventLogName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwEventID: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwErrorCode: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var status: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    val timeLogged: platform.windows.SYSTEMTIME get() = memberAt(36L)
}

class RSOP_TARGET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var pwszAccountName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pwszNewSOM: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var psaSecurityGroups: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pRsopToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pGPOList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pWbemServices: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

typealias SETTINGSTATUS = Int

const val RSOPUnspecified: Int = 0

const val RSOPApplied: Int = 1

const val RSOPIgnored: Int = 2

const val RSOPFailed: Int = 3

const val RSOPSubsettingFailed: Int = 4

