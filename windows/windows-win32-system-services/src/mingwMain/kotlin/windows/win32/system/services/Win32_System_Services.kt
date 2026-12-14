@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.services

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(58)

const val SERVICE_ALL_ACCESS: UInt = 0xf01ffu

const val SC_MANAGER_ALL_ACCESS: UInt = 0xf003fu

const val SERVICES_ACTIVE_DATABASEW: String = "ServicesActive"

const val SERVICES_FAILED_DATABASEW: String = "ServicesFailed"

const val SERVICES_ACTIVE_DATABASEA: String = "ServicesActive"

const val SERVICES_FAILED_DATABASEA: String = "ServicesFailed"

const val SERVICES_ACTIVE_DATABASE: String = "ServicesActive"

const val SERVICES_FAILED_DATABASE: String = "ServicesFailed"

const val SERVICE_NO_CHANGE: UInt = 0xffffffffu

const val SERVICE_CONTROL_STOP: UInt = 0x1u

const val SERVICE_CONTROL_PAUSE: UInt = 0x2u

const val SERVICE_CONTROL_CONTINUE: UInt = 0x3u

const val SERVICE_CONTROL_INTERROGATE: UInt = 0x4u

const val SERVICE_CONTROL_SHUTDOWN: UInt = 0x5u

const val SERVICE_CONTROL_PARAMCHANGE: UInt = 0x6u

const val SERVICE_CONTROL_NETBINDADD: UInt = 0x7u

const val SERVICE_CONTROL_NETBINDREMOVE: UInt = 0x8u

const val SERVICE_CONTROL_NETBINDENABLE: UInt = 0x9u

const val SERVICE_CONTROL_NETBINDDISABLE: UInt = 0xau

const val SERVICE_CONTROL_DEVICEEVENT: UInt = 0xbu

const val SERVICE_CONTROL_HARDWAREPROFILECHANGE: UInt = 0xcu

const val SERVICE_CONTROL_POWEREVENT: UInt = 0xdu

const val SERVICE_CONTROL_SESSIONCHANGE: UInt = 0xeu

const val SERVICE_CONTROL_PRESHUTDOWN: UInt = 0xfu

const val SERVICE_CONTROL_TIMECHANGE: UInt = 0x10u

const val SERVICE_CONTROL_TRIGGEREVENT: UInt = 0x20u

const val SERVICE_CONTROL_LOWRESOURCES: UInt = 0x60u

const val SERVICE_CONTROL_SYSTEMLOWRESOURCES: UInt = 0x61u

const val SERVICE_ACCEPT_STOP: UInt = 0x1u

const val SERVICE_ACCEPT_PAUSE_CONTINUE: UInt = 0x2u

const val SERVICE_ACCEPT_SHUTDOWN: UInt = 0x4u

const val SERVICE_ACCEPT_PARAMCHANGE: UInt = 0x8u

const val SERVICE_ACCEPT_NETBINDCHANGE: UInt = 0x10u

const val SERVICE_ACCEPT_HARDWAREPROFILECHANGE: UInt = 0x20u

const val SERVICE_ACCEPT_POWEREVENT: UInt = 0x40u

const val SERVICE_ACCEPT_SESSIONCHANGE: UInt = 0x80u

const val SERVICE_ACCEPT_PRESHUTDOWN: UInt = 0x100u

const val SERVICE_ACCEPT_TIMECHANGE: UInt = 0x200u

const val SERVICE_ACCEPT_TRIGGEREVENT: UInt = 0x400u

const val SERVICE_ACCEPT_USER_LOGOFF: UInt = 0x800u

const val SERVICE_ACCEPT_LOWRESOURCES: UInt = 0x2000u

const val SERVICE_ACCEPT_SYSTEMLOWRESOURCES: UInt = 0x4000u

const val SC_MANAGER_CONNECT: UInt = 0x1u

const val SC_MANAGER_CREATE_SERVICE: UInt = 0x2u

const val SC_MANAGER_ENUMERATE_SERVICE: UInt = 0x4u

const val SC_MANAGER_LOCK: UInt = 0x8u

const val SC_MANAGER_QUERY_LOCK_STATUS: UInt = 0x10u

const val SC_MANAGER_MODIFY_BOOT_CONFIG: UInt = 0x20u

const val SERVICE_QUERY_CONFIG: UInt = 0x1u

const val SERVICE_CHANGE_CONFIG: UInt = 0x2u

const val SERVICE_QUERY_STATUS: UInt = 0x4u

const val SERVICE_ENUMERATE_DEPENDENTS: UInt = 0x8u

const val SERVICE_START: UInt = 0x10u

const val SERVICE_STOP: UInt = 0x20u

const val SERVICE_PAUSE_CONTINUE: UInt = 0x40u

const val SERVICE_INTERROGATE: UInt = 0x80u

const val SERVICE_USER_DEFINED_CONTROL: UInt = 0x100u

const val SERVICE_NOTIFY_STATUS_CHANGE_1: UInt = 0x1u

const val SERVICE_NOTIFY_STATUS_CHANGE_2: UInt = 0x2u

const val SERVICE_NOTIFY_STATUS_CHANGE: UInt = 0x2u

const val SERVICE_STOP_REASON_FLAG_MIN: UInt = 0x0u

const val SERVICE_STOP_REASON_FLAG_UNPLANNED: UInt = 0x10000000u

const val SERVICE_STOP_REASON_FLAG_CUSTOM: UInt = 0x20000000u

const val SERVICE_STOP_REASON_FLAG_PLANNED: UInt = 0x40000000u

const val SERVICE_STOP_REASON_FLAG_MAX: UInt = 0x80000000u

const val SERVICE_STOP_REASON_MAJOR_MIN: UInt = 0x0u

const val SERVICE_STOP_REASON_MAJOR_OTHER: UInt = 0x10000u

const val SERVICE_STOP_REASON_MAJOR_HARDWARE: UInt = 0x20000u

const val SERVICE_STOP_REASON_MAJOR_OPERATINGSYSTEM: UInt = 0x30000u

const val SERVICE_STOP_REASON_MAJOR_SOFTWARE: UInt = 0x40000u

const val SERVICE_STOP_REASON_MAJOR_APPLICATION: UInt = 0x50000u

const val SERVICE_STOP_REASON_MAJOR_NONE: UInt = 0x60000u

const val SERVICE_STOP_REASON_MAJOR_MAX: UInt = 0x70000u

const val SERVICE_STOP_REASON_MAJOR_MIN_CUSTOM: UInt = 0x400000u

const val SERVICE_STOP_REASON_MAJOR_MAX_CUSTOM: UInt = 0xff0000u

const val SERVICE_STOP_REASON_MINOR_MIN: UInt = 0x0u

const val SERVICE_STOP_REASON_MINOR_OTHER: UInt = 0x1u

const val SERVICE_STOP_REASON_MINOR_MAINTENANCE: UInt = 0x2u

const val SERVICE_STOP_REASON_MINOR_INSTALLATION: UInt = 0x3u

const val SERVICE_STOP_REASON_MINOR_UPGRADE: UInt = 0x4u

const val SERVICE_STOP_REASON_MINOR_RECONFIG: UInt = 0x5u

const val SERVICE_STOP_REASON_MINOR_HUNG: UInt = 0x6u

const val SERVICE_STOP_REASON_MINOR_UNSTABLE: UInt = 0x7u

const val SERVICE_STOP_REASON_MINOR_DISK: UInt = 0x8u

const val SERVICE_STOP_REASON_MINOR_NETWORKCARD: UInt = 0x9u

const val SERVICE_STOP_REASON_MINOR_ENVIRONMENT: UInt = 0xau

const val SERVICE_STOP_REASON_MINOR_HARDWARE_DRIVER: UInt = 0xbu

const val SERVICE_STOP_REASON_MINOR_OTHERDRIVER: UInt = 0xcu

const val SERVICE_STOP_REASON_MINOR_SERVICEPACK: UInt = 0xdu

const val SERVICE_STOP_REASON_MINOR_SOFTWARE_UPDATE: UInt = 0xeu

const val SERVICE_STOP_REASON_MINOR_SECURITYFIX: UInt = 0xfu

const val SERVICE_STOP_REASON_MINOR_SECURITY: UInt = 0x10u

const val SERVICE_STOP_REASON_MINOR_NETWORK_CONNECTIVITY: UInt = 0x11u

const val SERVICE_STOP_REASON_MINOR_WMI: UInt = 0x12u

const val SERVICE_STOP_REASON_MINOR_SERVICEPACK_UNINSTALL: UInt = 0x13u

const val SERVICE_STOP_REASON_MINOR_SOFTWARE_UPDATE_UNINSTALL: UInt = 0x14u

const val SERVICE_STOP_REASON_MINOR_SECURITYFIX_UNINSTALL: UInt = 0x15u

const val SERVICE_STOP_REASON_MINOR_MMC: UInt = 0x16u

const val SERVICE_STOP_REASON_MINOR_NONE: UInt = 0x17u

const val SERVICE_STOP_REASON_MINOR_MEMOTYLIMIT: UInt = 0x18u

const val SERVICE_STOP_REASON_MINOR_MAX: UInt = 0x19u

const val SERVICE_STOP_REASON_MINOR_MIN_CUSTOM: UInt = 0x100u

const val SERVICE_STOP_REASON_MINOR_MAX_CUSTOM: UInt = 0xffffu

const val SERVICE_CONTROL_STATUS_REASON_INFO: UInt = 0x1u

const val SERVICE_SID_TYPE_NONE: UInt = 0x0u

const val SERVICE_SID_TYPE_UNRESTRICTED: UInt = 0x1u

const val SERVICE_TRIGGER_TYPE_CUSTOM_SYSTEM_STATE_CHANGE: UInt = 0x7u

const val SERVICE_TRIGGER_TYPE_AGGREGATE: UInt = 0x1eu

const val SERVICE_START_REASON_DEMAND: UInt = 0x1u

const val SERVICE_START_REASON_AUTO: UInt = 0x2u

const val SERVICE_START_REASON_TRIGGER: UInt = 0x4u

const val SERVICE_START_REASON_RESTART_ON_FAILURE: UInt = 0x8u

const val SERVICE_START_REASON_DELAYEDAUTO: UInt = 0x10u

const val SERVICE_DYNAMIC_INFORMATION_LEVEL_START_REASON: UInt = 0x1u

const val SERVICE_LAUNCH_PROTECTED_NONE: UInt = 0x0u

const val SERVICE_LAUNCH_PROTECTED_WINDOWS: UInt = 0x1u

const val SERVICE_LAUNCH_PROTECTED_WINDOWS_LIGHT: UInt = 0x2u

const val SERVICE_LAUNCH_PROTECTED_ANTIMALWARE_LIGHT: UInt = 0x3u

val NETWORK_MANAGER_FIRST_IP_ADDRESS_ARRIVAL_GUID: CValue<GUID> get() = guidOf(0x4f27f2deu, 0x14e2u, 0x430bu, 0xa5497cd48cbc8245uL)

val NETWORK_MANAGER_LAST_IP_ADDRESS_REMOVAL_GUID: CValue<GUID> get() = guidOf(0xcc4ba62au, 0x162eu, 0x4648u, 0x847ab6bdf993e335uL)

val DOMAIN_JOIN_GUID: CValue<GUID> get() = guidOf(0x1ce20abau, 0x9851u, 0x4421u, 0x94301ddeb766e809uL)

val DOMAIN_LEAVE_GUID: CValue<GUID> get() = guidOf(0xddaf516eu, 0x58c2u, 0x4866u, 0x9574c3b615d42ea1uL)

val FIREWALL_PORT_OPEN_GUID: CValue<GUID> get() = guidOf(0xb7569e07u, 0x8421u, 0x4ee0u, 0xad1086915afdad09uL)

val FIREWALL_PORT_CLOSE_GUID: CValue<GUID> get() = guidOf(0xa144ed38u, 0x8e12u, 0x4de4u, 0x9d96e64740b1a524uL)

val MACHINE_POLICY_PRESENT_GUID: CValue<GUID> get() = guidOf(0x659fcae6u, 0x5bdbu, 0x4da9u, 0xb1ffca2a178d46e0uL)

val USER_POLICY_PRESENT_GUID: CValue<GUID> get() = guidOf(0x54fb46c8u, 0xf089u, 0x464cu, 0xb1fd59d1b62c3b50uL)

val RPC_INTERFACE_EVENT_GUID: CValue<GUID> get() = guidOf(0xbc90d167u, 0x9470u, 0x4139u, 0xa9babe0bbbf5b74duL)

val NAMED_PIPE_EVENT_GUID: CValue<GUID> get() = guidOf(0x1f81d131u, 0x3facu, 0x4537u, 0x9e0c7e7b0c2f4b55uL)

val CUSTOM_SYSTEM_STATE_CHANGE_EVENT_GUID: CValue<GUID> get() = guidOf(0x2d7a2816u, 0xc5eu, 0x45fcu, 0x9ce7570e5ecde9c9uL)

const val SERVICE_TRIGGER_STARTED_ARGUMENT: String = "TriggerStarted"

const val SC_AGGREGATE_STORAGE_KEY: String = "System\\CurrentControlSet\\Control\\ServiceAggregatedEvents"

fun SetServiceBits(hServiceStatus: CPointer<*>?, dwServiceBits: UInt, bSetBitsOn: Int, bUpdateImmediately: Int): Int = proc(procs, 0, "ADVAPI32.dll", "SetServiceBits").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(hServiceStatus), dwServiceBits.toInt(), bSetBitsOn, bUpdateImmediately)

fun SetServiceBits(hServiceStatus: CValuesRef<*>?, dwServiceBits: UInt, bSetBitsOn: Int, bUpdateImmediately: Int): Int = memScoped { SetServiceBits(hServiceStatus?.getPointer(this), dwServiceBits, bSetBitsOn, bUpdateImmediately) }

fun ChangeServiceConfigA(hService: CPointer<*>?, dwServiceType: UInt, dwStartType: UInt, dwErrorControl: UInt, lpBinaryPathName: CPointer<*>?, lpLoadOrderGroup: CPointer<*>?, lpdwTagId: CPointer<*>?, lpDependencies: CPointer<*>?, lpServiceStartName: CPointer<*>?, lpPassword: CPointer<*>?, lpDisplayName: CPointer<*>?): Int = proc(procs, 1, "ADVAPI32.dll", "ChangeServiceConfigA").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hService), dwServiceType.toInt(), dwStartType.toInt(), dwErrorControl.toInt(), address(lpBinaryPathName), address(lpLoadOrderGroup), address(lpdwTagId), address(lpDependencies), address(lpServiceStartName), address(lpPassword), address(lpDisplayName))

fun ChangeServiceConfigA(hService: CValuesRef<*>?, dwServiceType: UInt, dwStartType: UInt, dwErrorControl: UInt, lpBinaryPathName: CValuesRef<*>?, lpLoadOrderGroup: CValuesRef<*>?, lpdwTagId: CValuesRef<*>?, lpDependencies: CValuesRef<*>?, lpServiceStartName: CValuesRef<*>?, lpPassword: CValuesRef<*>?, lpDisplayName: CValuesRef<*>?): Int = memScoped { ChangeServiceConfigA(hService?.getPointer(this), dwServiceType, dwStartType, dwErrorControl, lpBinaryPathName?.getPointer(this), lpLoadOrderGroup?.getPointer(this), lpdwTagId?.getPointer(this), lpDependencies?.getPointer(this), lpServiceStartName?.getPointer(this), lpPassword?.getPointer(this), lpDisplayName?.getPointer(this)) }

fun ChangeServiceConfigW(hService: CPointer<*>?, dwServiceType: UInt, dwStartType: UInt, dwErrorControl: UInt, lpBinaryPathName: CPointer<*>?, lpLoadOrderGroup: CPointer<*>?, lpdwTagId: CPointer<*>?, lpDependencies: CPointer<*>?, lpServiceStartName: CPointer<*>?, lpPassword: CPointer<*>?, lpDisplayName: CPointer<*>?): Int = proc(procs, 2, "ADVAPI32.dll", "ChangeServiceConfigW").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hService), dwServiceType.toInt(), dwStartType.toInt(), dwErrorControl.toInt(), address(lpBinaryPathName), address(lpLoadOrderGroup), address(lpdwTagId), address(lpDependencies), address(lpServiceStartName), address(lpPassword), address(lpDisplayName))

fun ChangeServiceConfigW(hService: CValuesRef<*>?, dwServiceType: UInt, dwStartType: UInt, dwErrorControl: UInt, lpBinaryPathName: CValuesRef<*>?, lpLoadOrderGroup: CValuesRef<*>?, lpdwTagId: CValuesRef<*>?, lpDependencies: CValuesRef<*>?, lpServiceStartName: CValuesRef<*>?, lpPassword: CValuesRef<*>?, lpDisplayName: CValuesRef<*>?): Int = memScoped { ChangeServiceConfigW(hService?.getPointer(this), dwServiceType, dwStartType, dwErrorControl, lpBinaryPathName?.getPointer(this), lpLoadOrderGroup?.getPointer(this), lpdwTagId?.getPointer(this), lpDependencies?.getPointer(this), lpServiceStartName?.getPointer(this), lpPassword?.getPointer(this), lpDisplayName?.getPointer(this)) }

fun ChangeServiceConfig2A(hService: CPointer<*>?, dwInfoLevel: UInt, lpInfo: CPointer<*>?): Int = proc(procs, 3, "ADVAPI32.dll", "ChangeServiceConfig2A").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hService), dwInfoLevel.toInt(), address(lpInfo))

fun ChangeServiceConfig2A(hService: CValuesRef<*>?, dwInfoLevel: UInt, lpInfo: CValuesRef<*>?): Int = memScoped { ChangeServiceConfig2A(hService?.getPointer(this), dwInfoLevel, lpInfo?.getPointer(this)) }

fun ChangeServiceConfig2W(hService: CPointer<*>?, dwInfoLevel: UInt, lpInfo: CPointer<*>?): Int = proc(procs, 4, "ADVAPI32.dll", "ChangeServiceConfig2W").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hService), dwInfoLevel.toInt(), address(lpInfo))

fun ChangeServiceConfig2W(hService: CValuesRef<*>?, dwInfoLevel: UInt, lpInfo: CValuesRef<*>?): Int = memScoped { ChangeServiceConfig2W(hService?.getPointer(this), dwInfoLevel, lpInfo?.getPointer(this)) }

fun CloseServiceHandle(hSCObject: CPointer<*>?): Int = proc(procs, 5, "ADVAPI32.dll", "CloseServiceHandle").toCPointer<CFunction<(Long) -> Int>>()!!(address(hSCObject))

fun CloseServiceHandle(hSCObject: CValuesRef<*>?): Int = memScoped { CloseServiceHandle(hSCObject?.getPointer(this)) }

fun ControlService(hService: CPointer<*>?, dwControl: UInt, lpServiceStatus: CPointer<*>?): Int = proc(procs, 6, "ADVAPI32.dll", "ControlService").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hService), dwControl.toInt(), address(lpServiceStatus))

fun ControlService(hService: CValuesRef<*>?, dwControl: UInt, lpServiceStatus: CValuesRef<*>?): Int = memScoped { ControlService(hService?.getPointer(this), dwControl, lpServiceStatus?.getPointer(this)) }

fun CreateServiceA(hSCManager: CPointer<*>?, lpServiceName: CPointer<*>?, lpDisplayName: CPointer<*>?, dwDesiredAccess: UInt, dwServiceType: UInt, dwStartType: UInt, dwErrorControl: UInt, lpBinaryPathName: CPointer<*>?, lpLoadOrderGroup: CPointer<*>?, lpdwTagId: CPointer<*>?, lpDependencies: CPointer<*>?, lpServiceStartName: CPointer<*>?, lpPassword: CPointer<*>?): COpaquePointer? = proc(procs, 7, "ADVAPI32.dll", "CreateServiceA").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Int, Long, Long, Long, Long, Long, Long) -> Long>>()!!(address(hSCManager), address(lpServiceName), address(lpDisplayName), dwDesiredAccess.toInt(), dwServiceType.toInt(), dwStartType.toInt(), dwErrorControl.toInt(), address(lpBinaryPathName), address(lpLoadOrderGroup), address(lpdwTagId), address(lpDependencies), address(lpServiceStartName), address(lpPassword)).toCPointer<COpaque>()

fun CreateServiceA(hSCManager: CValuesRef<*>?, lpServiceName: CValuesRef<*>?, lpDisplayName: CValuesRef<*>?, dwDesiredAccess: UInt, dwServiceType: UInt, dwStartType: UInt, dwErrorControl: UInt, lpBinaryPathName: CValuesRef<*>?, lpLoadOrderGroup: CValuesRef<*>?, lpdwTagId: CValuesRef<*>?, lpDependencies: CValuesRef<*>?, lpServiceStartName: CValuesRef<*>?, lpPassword: CValuesRef<*>?): COpaquePointer? = memScoped { CreateServiceA(hSCManager?.getPointer(this), lpServiceName?.getPointer(this), lpDisplayName?.getPointer(this), dwDesiredAccess, dwServiceType, dwStartType, dwErrorControl, lpBinaryPathName?.getPointer(this), lpLoadOrderGroup?.getPointer(this), lpdwTagId?.getPointer(this), lpDependencies?.getPointer(this), lpServiceStartName?.getPointer(this), lpPassword?.getPointer(this)) }

fun CreateServiceW(hSCManager: CPointer<*>?, lpServiceName: CPointer<*>?, lpDisplayName: CPointer<*>?, dwDesiredAccess: UInt, dwServiceType: UInt, dwStartType: UInt, dwErrorControl: UInt, lpBinaryPathName: CPointer<*>?, lpLoadOrderGroup: CPointer<*>?, lpdwTagId: CPointer<*>?, lpDependencies: CPointer<*>?, lpServiceStartName: CPointer<*>?, lpPassword: CPointer<*>?): COpaquePointer? = proc(procs, 8, "ADVAPI32.dll", "CreateServiceW").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Int, Long, Long, Long, Long, Long, Long) -> Long>>()!!(address(hSCManager), address(lpServiceName), address(lpDisplayName), dwDesiredAccess.toInt(), dwServiceType.toInt(), dwStartType.toInt(), dwErrorControl.toInt(), address(lpBinaryPathName), address(lpLoadOrderGroup), address(lpdwTagId), address(lpDependencies), address(lpServiceStartName), address(lpPassword)).toCPointer<COpaque>()

fun CreateServiceW(hSCManager: CValuesRef<*>?, lpServiceName: CValuesRef<*>?, lpDisplayName: CValuesRef<*>?, dwDesiredAccess: UInt, dwServiceType: UInt, dwStartType: UInt, dwErrorControl: UInt, lpBinaryPathName: CValuesRef<*>?, lpLoadOrderGroup: CValuesRef<*>?, lpdwTagId: CValuesRef<*>?, lpDependencies: CValuesRef<*>?, lpServiceStartName: CValuesRef<*>?, lpPassword: CValuesRef<*>?): COpaquePointer? = memScoped { CreateServiceW(hSCManager?.getPointer(this), lpServiceName?.getPointer(this), lpDisplayName?.getPointer(this), dwDesiredAccess, dwServiceType, dwStartType, dwErrorControl, lpBinaryPathName?.getPointer(this), lpLoadOrderGroup?.getPointer(this), lpdwTagId?.getPointer(this), lpDependencies?.getPointer(this), lpServiceStartName?.getPointer(this), lpPassword?.getPointer(this)) }

fun DeleteService(hService: CPointer<*>?): Int = proc(procs, 9, "ADVAPI32.dll", "DeleteService").toCPointer<CFunction<(Long) -> Int>>()!!(address(hService))

fun DeleteService(hService: CValuesRef<*>?): Int = memScoped { DeleteService(hService?.getPointer(this)) }

fun EnumDependentServicesA(hService: CPointer<*>?, dwServiceState: UInt, lpServices: CPointer<*>?, cbBufSize: UInt, pcbBytesNeeded: CPointer<*>?, lpServicesReturned: CPointer<*>?): Int = proc(procs, 10, "ADVAPI32.dll", "EnumDependentServicesA").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(hService), dwServiceState.toInt(), address(lpServices), cbBufSize.toInt(), address(pcbBytesNeeded), address(lpServicesReturned))

fun EnumDependentServicesA(hService: CValuesRef<*>?, dwServiceState: UInt, lpServices: CValuesRef<*>?, cbBufSize: UInt, pcbBytesNeeded: CValuesRef<*>?, lpServicesReturned: CValuesRef<*>?): Int = memScoped { EnumDependentServicesA(hService?.getPointer(this), dwServiceState, lpServices?.getPointer(this), cbBufSize, pcbBytesNeeded?.getPointer(this), lpServicesReturned?.getPointer(this)) }

fun EnumDependentServicesW(hService: CPointer<*>?, dwServiceState: UInt, lpServices: CPointer<*>?, cbBufSize: UInt, pcbBytesNeeded: CPointer<*>?, lpServicesReturned: CPointer<*>?): Int = proc(procs, 11, "ADVAPI32.dll", "EnumDependentServicesW").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(hService), dwServiceState.toInt(), address(lpServices), cbBufSize.toInt(), address(pcbBytesNeeded), address(lpServicesReturned))

fun EnumDependentServicesW(hService: CValuesRef<*>?, dwServiceState: UInt, lpServices: CValuesRef<*>?, cbBufSize: UInt, pcbBytesNeeded: CValuesRef<*>?, lpServicesReturned: CValuesRef<*>?): Int = memScoped { EnumDependentServicesW(hService?.getPointer(this), dwServiceState, lpServices?.getPointer(this), cbBufSize, pcbBytesNeeded?.getPointer(this), lpServicesReturned?.getPointer(this)) }

fun EnumServicesStatusA(hSCManager: CPointer<*>?, dwServiceType: UInt, dwServiceState: UInt, lpServices: CPointer<*>?, cbBufSize: UInt, pcbBytesNeeded: CPointer<*>?, lpServicesReturned: CPointer<*>?, lpResumeHandle: CPointer<*>?): Int = proc(procs, 12, "ADVAPI32.dll", "EnumServicesStatusA").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(hSCManager), dwServiceType.toInt(), dwServiceState.toInt(), address(lpServices), cbBufSize.toInt(), address(pcbBytesNeeded), address(lpServicesReturned), address(lpResumeHandle))

fun EnumServicesStatusA(hSCManager: CValuesRef<*>?, dwServiceType: UInt, dwServiceState: UInt, lpServices: CValuesRef<*>?, cbBufSize: UInt, pcbBytesNeeded: CValuesRef<*>?, lpServicesReturned: CValuesRef<*>?, lpResumeHandle: CValuesRef<*>?): Int = memScoped { EnumServicesStatusA(hSCManager?.getPointer(this), dwServiceType, dwServiceState, lpServices?.getPointer(this), cbBufSize, pcbBytesNeeded?.getPointer(this), lpServicesReturned?.getPointer(this), lpResumeHandle?.getPointer(this)) }

fun EnumServicesStatusW(hSCManager: CPointer<*>?, dwServiceType: UInt, dwServiceState: UInt, lpServices: CPointer<*>?, cbBufSize: UInt, pcbBytesNeeded: CPointer<*>?, lpServicesReturned: CPointer<*>?, lpResumeHandle: CPointer<*>?): Int = proc(procs, 13, "ADVAPI32.dll", "EnumServicesStatusW").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(hSCManager), dwServiceType.toInt(), dwServiceState.toInt(), address(lpServices), cbBufSize.toInt(), address(pcbBytesNeeded), address(lpServicesReturned), address(lpResumeHandle))

fun EnumServicesStatusW(hSCManager: CValuesRef<*>?, dwServiceType: UInt, dwServiceState: UInt, lpServices: CValuesRef<*>?, cbBufSize: UInt, pcbBytesNeeded: CValuesRef<*>?, lpServicesReturned: CValuesRef<*>?, lpResumeHandle: CValuesRef<*>?): Int = memScoped { EnumServicesStatusW(hSCManager?.getPointer(this), dwServiceType, dwServiceState, lpServices?.getPointer(this), cbBufSize, pcbBytesNeeded?.getPointer(this), lpServicesReturned?.getPointer(this), lpResumeHandle?.getPointer(this)) }

fun EnumServicesStatusExA(hSCManager: CPointer<*>?, InfoLevel: Int, dwServiceType: UInt, dwServiceState: UInt, lpServices: CPointer<*>?, cbBufSize: UInt, pcbBytesNeeded: CPointer<*>?, lpServicesReturned: CPointer<*>?, lpResumeHandle: CPointer<*>?, pszGroupName: CPointer<*>?): Int = proc(procs, 14, "ADVAPI32.dll", "EnumServicesStatusExA").toCPointer<CFunction<(Long, Int, Int, Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(hSCManager), InfoLevel, dwServiceType.toInt(), dwServiceState.toInt(), address(lpServices), cbBufSize.toInt(), address(pcbBytesNeeded), address(lpServicesReturned), address(lpResumeHandle), address(pszGroupName))

fun EnumServicesStatusExA(hSCManager: CValuesRef<*>?, InfoLevel: Int, dwServiceType: UInt, dwServiceState: UInt, lpServices: CValuesRef<*>?, cbBufSize: UInt, pcbBytesNeeded: CValuesRef<*>?, lpServicesReturned: CValuesRef<*>?, lpResumeHandle: CValuesRef<*>?, pszGroupName: CValuesRef<*>?): Int = memScoped { EnumServicesStatusExA(hSCManager?.getPointer(this), InfoLevel, dwServiceType, dwServiceState, lpServices?.getPointer(this), cbBufSize, pcbBytesNeeded?.getPointer(this), lpServicesReturned?.getPointer(this), lpResumeHandle?.getPointer(this), pszGroupName?.getPointer(this)) }

fun EnumServicesStatusExW(hSCManager: CPointer<*>?, InfoLevel: Int, dwServiceType: UInt, dwServiceState: UInt, lpServices: CPointer<*>?, cbBufSize: UInt, pcbBytesNeeded: CPointer<*>?, lpServicesReturned: CPointer<*>?, lpResumeHandle: CPointer<*>?, pszGroupName: CPointer<*>?): Int = proc(procs, 15, "ADVAPI32.dll", "EnumServicesStatusExW").toCPointer<CFunction<(Long, Int, Int, Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(hSCManager), InfoLevel, dwServiceType.toInt(), dwServiceState.toInt(), address(lpServices), cbBufSize.toInt(), address(pcbBytesNeeded), address(lpServicesReturned), address(lpResumeHandle), address(pszGroupName))

fun EnumServicesStatusExW(hSCManager: CValuesRef<*>?, InfoLevel: Int, dwServiceType: UInt, dwServiceState: UInt, lpServices: CValuesRef<*>?, cbBufSize: UInt, pcbBytesNeeded: CValuesRef<*>?, lpServicesReturned: CValuesRef<*>?, lpResumeHandle: CValuesRef<*>?, pszGroupName: CValuesRef<*>?): Int = memScoped { EnumServicesStatusExW(hSCManager?.getPointer(this), InfoLevel, dwServiceType, dwServiceState, lpServices?.getPointer(this), cbBufSize, pcbBytesNeeded?.getPointer(this), lpServicesReturned?.getPointer(this), lpResumeHandle?.getPointer(this), pszGroupName?.getPointer(this)) }

fun GetServiceKeyNameA(hSCManager: CPointer<*>?, lpDisplayName: CPointer<*>?, lpServiceName: CPointer<*>?, lpcchBuffer: CPointer<*>?): Int = proc(procs, 16, "ADVAPI32.dll", "GetServiceKeyNameA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hSCManager), address(lpDisplayName), address(lpServiceName), address(lpcchBuffer))

fun GetServiceKeyNameA(hSCManager: CValuesRef<*>?, lpDisplayName: CValuesRef<*>?, lpServiceName: CValuesRef<*>?, lpcchBuffer: CValuesRef<*>?): Int = memScoped { GetServiceKeyNameA(hSCManager?.getPointer(this), lpDisplayName?.getPointer(this), lpServiceName?.getPointer(this), lpcchBuffer?.getPointer(this)) }

fun GetServiceKeyNameW(hSCManager: CPointer<*>?, lpDisplayName: CPointer<*>?, lpServiceName: CPointer<*>?, lpcchBuffer: CPointer<*>?): Int = proc(procs, 17, "ADVAPI32.dll", "GetServiceKeyNameW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hSCManager), address(lpDisplayName), address(lpServiceName), address(lpcchBuffer))

fun GetServiceKeyNameW(hSCManager: CValuesRef<*>?, lpDisplayName: CValuesRef<*>?, lpServiceName: CValuesRef<*>?, lpcchBuffer: CValuesRef<*>?): Int = memScoped { GetServiceKeyNameW(hSCManager?.getPointer(this), lpDisplayName?.getPointer(this), lpServiceName?.getPointer(this), lpcchBuffer?.getPointer(this)) }

fun GetServiceDisplayNameA(hSCManager: CPointer<*>?, lpServiceName: CPointer<*>?, lpDisplayName: CPointer<*>?, lpcchBuffer: CPointer<*>?): Int = proc(procs, 18, "ADVAPI32.dll", "GetServiceDisplayNameA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hSCManager), address(lpServiceName), address(lpDisplayName), address(lpcchBuffer))

fun GetServiceDisplayNameA(hSCManager: CValuesRef<*>?, lpServiceName: CValuesRef<*>?, lpDisplayName: CValuesRef<*>?, lpcchBuffer: CValuesRef<*>?): Int = memScoped { GetServiceDisplayNameA(hSCManager?.getPointer(this), lpServiceName?.getPointer(this), lpDisplayName?.getPointer(this), lpcchBuffer?.getPointer(this)) }

fun GetServiceDisplayNameW(hSCManager: CPointer<*>?, lpServiceName: CPointer<*>?, lpDisplayName: CPointer<*>?, lpcchBuffer: CPointer<*>?): Int = proc(procs, 19, "ADVAPI32.dll", "GetServiceDisplayNameW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hSCManager), address(lpServiceName), address(lpDisplayName), address(lpcchBuffer))

fun GetServiceDisplayNameW(hSCManager: CValuesRef<*>?, lpServiceName: CValuesRef<*>?, lpDisplayName: CValuesRef<*>?, lpcchBuffer: CValuesRef<*>?): Int = memScoped { GetServiceDisplayNameW(hSCManager?.getPointer(this), lpServiceName?.getPointer(this), lpDisplayName?.getPointer(this), lpcchBuffer?.getPointer(this)) }

fun LockServiceDatabase(hSCManager: CPointer<*>?): COpaquePointer? = proc(procs, 20, "ADVAPI32.dll", "LockServiceDatabase").toCPointer<CFunction<(Long) -> Long>>()!!(address(hSCManager)).toCPointer<COpaque>()

fun LockServiceDatabase(hSCManager: CValuesRef<*>?): COpaquePointer? = memScoped { LockServiceDatabase(hSCManager?.getPointer(this)) }

fun NotifyBootConfigStatus(BootAcceptable: Int): Int = proc(procs, 21, "ADVAPI32.dll", "NotifyBootConfigStatus").toCPointer<CFunction<(Int) -> Int>>()!!(BootAcceptable)

fun OpenSCManagerA(lpMachineName: CPointer<*>?, lpDatabaseName: CPointer<*>?, dwDesiredAccess: UInt): COpaquePointer? = proc(procs, 22, "ADVAPI32.dll", "OpenSCManagerA").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(lpMachineName), address(lpDatabaseName), dwDesiredAccess.toInt()).toCPointer<COpaque>()

fun OpenSCManagerA(lpMachineName: CValuesRef<*>?, lpDatabaseName: CValuesRef<*>?, dwDesiredAccess: UInt): COpaquePointer? = memScoped { OpenSCManagerA(lpMachineName?.getPointer(this), lpDatabaseName?.getPointer(this), dwDesiredAccess) }

fun OpenSCManagerW(lpMachineName: CPointer<*>?, lpDatabaseName: CPointer<*>?, dwDesiredAccess: UInt): COpaquePointer? = proc(procs, 23, "ADVAPI32.dll", "OpenSCManagerW").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(lpMachineName), address(lpDatabaseName), dwDesiredAccess.toInt()).toCPointer<COpaque>()

fun OpenSCManagerW(lpMachineName: CValuesRef<*>?, lpDatabaseName: CValuesRef<*>?, dwDesiredAccess: UInt): COpaquePointer? = memScoped { OpenSCManagerW(lpMachineName?.getPointer(this), lpDatabaseName?.getPointer(this), dwDesiredAccess) }

fun OpenServiceA(hSCManager: CPointer<*>?, lpServiceName: CPointer<*>?, dwDesiredAccess: UInt): COpaquePointer? = proc(procs, 24, "ADVAPI32.dll", "OpenServiceA").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(hSCManager), address(lpServiceName), dwDesiredAccess.toInt()).toCPointer<COpaque>()

fun OpenServiceA(hSCManager: CValuesRef<*>?, lpServiceName: CValuesRef<*>?, dwDesiredAccess: UInt): COpaquePointer? = memScoped { OpenServiceA(hSCManager?.getPointer(this), lpServiceName?.getPointer(this), dwDesiredAccess) }

fun OpenServiceW(hSCManager: CPointer<*>?, lpServiceName: CPointer<*>?, dwDesiredAccess: UInt): COpaquePointer? = proc(procs, 25, "ADVAPI32.dll", "OpenServiceW").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(hSCManager), address(lpServiceName), dwDesiredAccess.toInt()).toCPointer<COpaque>()

fun OpenServiceW(hSCManager: CValuesRef<*>?, lpServiceName: CValuesRef<*>?, dwDesiredAccess: UInt): COpaquePointer? = memScoped { OpenServiceW(hSCManager?.getPointer(this), lpServiceName?.getPointer(this), dwDesiredAccess) }

fun QueryServiceConfigA(hService: CPointer<*>?, lpServiceConfig: CPointer<*>?, cbBufSize: UInt, pcbBytesNeeded: CPointer<*>?): Int = proc(procs, 26, "ADVAPI32.dll", "QueryServiceConfigA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hService), address(lpServiceConfig), cbBufSize.toInt(), address(pcbBytesNeeded))

fun QueryServiceConfigA(hService: CValuesRef<*>?, lpServiceConfig: CValuesRef<*>?, cbBufSize: UInt, pcbBytesNeeded: CValuesRef<*>?): Int = memScoped { QueryServiceConfigA(hService?.getPointer(this), lpServiceConfig?.getPointer(this), cbBufSize, pcbBytesNeeded?.getPointer(this)) }

fun QueryServiceConfigW(hService: CPointer<*>?, lpServiceConfig: CPointer<*>?, cbBufSize: UInt, pcbBytesNeeded: CPointer<*>?): Int = proc(procs, 27, "ADVAPI32.dll", "QueryServiceConfigW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hService), address(lpServiceConfig), cbBufSize.toInt(), address(pcbBytesNeeded))

fun QueryServiceConfigW(hService: CValuesRef<*>?, lpServiceConfig: CValuesRef<*>?, cbBufSize: UInt, pcbBytesNeeded: CValuesRef<*>?): Int = memScoped { QueryServiceConfigW(hService?.getPointer(this), lpServiceConfig?.getPointer(this), cbBufSize, pcbBytesNeeded?.getPointer(this)) }

fun QueryServiceConfig2A(hService: CPointer<*>?, dwInfoLevel: UInt, lpBuffer: CPointer<*>?, cbBufSize: UInt, pcbBytesNeeded: CPointer<*>?): Int = proc(procs, 28, "ADVAPI32.dll", "QueryServiceConfig2A").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(hService), dwInfoLevel.toInt(), address(lpBuffer), cbBufSize.toInt(), address(pcbBytesNeeded))

fun QueryServiceConfig2A(hService: CValuesRef<*>?, dwInfoLevel: UInt, lpBuffer: CValuesRef<*>?, cbBufSize: UInt, pcbBytesNeeded: CValuesRef<*>?): Int = memScoped { QueryServiceConfig2A(hService?.getPointer(this), dwInfoLevel, lpBuffer?.getPointer(this), cbBufSize, pcbBytesNeeded?.getPointer(this)) }

fun QueryServiceConfig2W(hService: CPointer<*>?, dwInfoLevel: UInt, lpBuffer: CPointer<*>?, cbBufSize: UInt, pcbBytesNeeded: CPointer<*>?): Int = proc(procs, 29, "ADVAPI32.dll", "QueryServiceConfig2W").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(hService), dwInfoLevel.toInt(), address(lpBuffer), cbBufSize.toInt(), address(pcbBytesNeeded))

fun QueryServiceConfig2W(hService: CValuesRef<*>?, dwInfoLevel: UInt, lpBuffer: CValuesRef<*>?, cbBufSize: UInt, pcbBytesNeeded: CValuesRef<*>?): Int = memScoped { QueryServiceConfig2W(hService?.getPointer(this), dwInfoLevel, lpBuffer?.getPointer(this), cbBufSize, pcbBytesNeeded?.getPointer(this)) }

fun QueryServiceLockStatusA(hSCManager: CPointer<*>?, lpLockStatus: CPointer<*>?, cbBufSize: UInt, pcbBytesNeeded: CPointer<*>?): Int = proc(procs, 30, "ADVAPI32.dll", "QueryServiceLockStatusA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hSCManager), address(lpLockStatus), cbBufSize.toInt(), address(pcbBytesNeeded))

fun QueryServiceLockStatusA(hSCManager: CValuesRef<*>?, lpLockStatus: CValuesRef<*>?, cbBufSize: UInt, pcbBytesNeeded: CValuesRef<*>?): Int = memScoped { QueryServiceLockStatusA(hSCManager?.getPointer(this), lpLockStatus?.getPointer(this), cbBufSize, pcbBytesNeeded?.getPointer(this)) }

fun QueryServiceLockStatusW(hSCManager: CPointer<*>?, lpLockStatus: CPointer<*>?, cbBufSize: UInt, pcbBytesNeeded: CPointer<*>?): Int = proc(procs, 31, "ADVAPI32.dll", "QueryServiceLockStatusW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hSCManager), address(lpLockStatus), cbBufSize.toInt(), address(pcbBytesNeeded))

fun QueryServiceLockStatusW(hSCManager: CValuesRef<*>?, lpLockStatus: CValuesRef<*>?, cbBufSize: UInt, pcbBytesNeeded: CValuesRef<*>?): Int = memScoped { QueryServiceLockStatusW(hSCManager?.getPointer(this), lpLockStatus?.getPointer(this), cbBufSize, pcbBytesNeeded?.getPointer(this)) }

fun QueryServiceObjectSecurity(hService: CPointer<*>?, dwSecurityInformation: UInt, lpSecurityDescriptor: CPointer<*>?, cbBufSize: UInt, pcbBytesNeeded: CPointer<*>?): Int = proc(procs, 32, "ADVAPI32.dll", "QueryServiceObjectSecurity").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(hService), dwSecurityInformation.toInt(), address(lpSecurityDescriptor), cbBufSize.toInt(), address(pcbBytesNeeded))

fun QueryServiceObjectSecurity(hService: CValuesRef<*>?, dwSecurityInformation: UInt, lpSecurityDescriptor: CValuesRef<*>?, cbBufSize: UInt, pcbBytesNeeded: CValuesRef<*>?): Int = memScoped { QueryServiceObjectSecurity(hService?.getPointer(this), dwSecurityInformation, lpSecurityDescriptor?.getPointer(this), cbBufSize, pcbBytesNeeded?.getPointer(this)) }

fun QueryServiceStatus(hService: CPointer<*>?, lpServiceStatus: CPointer<*>?): Int = proc(procs, 33, "ADVAPI32.dll", "QueryServiceStatus").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hService), address(lpServiceStatus))

fun QueryServiceStatus(hService: CValuesRef<*>?, lpServiceStatus: CValuesRef<*>?): Int = memScoped { QueryServiceStatus(hService?.getPointer(this), lpServiceStatus?.getPointer(this)) }

fun QueryServiceStatusEx(hService: CPointer<*>?, InfoLevel: Int, lpBuffer: CPointer<*>?, cbBufSize: UInt, pcbBytesNeeded: CPointer<*>?): Int = proc(procs, 34, "ADVAPI32.dll", "QueryServiceStatusEx").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(hService), InfoLevel, address(lpBuffer), cbBufSize.toInt(), address(pcbBytesNeeded))

fun QueryServiceStatusEx(hService: CValuesRef<*>?, InfoLevel: Int, lpBuffer: CValuesRef<*>?, cbBufSize: UInt, pcbBytesNeeded: CValuesRef<*>?): Int = memScoped { QueryServiceStatusEx(hService?.getPointer(this), InfoLevel, lpBuffer?.getPointer(this), cbBufSize, pcbBytesNeeded?.getPointer(this)) }

fun RegisterServiceCtrlHandlerA(lpServiceName: CPointer<*>?, lpHandlerProc: CPointer<*>?): COpaquePointer? = proc(procs, 35, "ADVAPI32.dll", "RegisterServiceCtrlHandlerA").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(lpServiceName), address(lpHandlerProc)).toCPointer<COpaque>()

fun RegisterServiceCtrlHandlerA(lpServiceName: CValuesRef<*>?, lpHandlerProc: CValuesRef<*>?): COpaquePointer? = memScoped { RegisterServiceCtrlHandlerA(lpServiceName?.getPointer(this), lpHandlerProc?.getPointer(this)) }

fun RegisterServiceCtrlHandlerW(lpServiceName: CPointer<*>?, lpHandlerProc: CPointer<*>?): COpaquePointer? = proc(procs, 36, "ADVAPI32.dll", "RegisterServiceCtrlHandlerW").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(lpServiceName), address(lpHandlerProc)).toCPointer<COpaque>()

fun RegisterServiceCtrlHandlerW(lpServiceName: CValuesRef<*>?, lpHandlerProc: CValuesRef<*>?): COpaquePointer? = memScoped { RegisterServiceCtrlHandlerW(lpServiceName?.getPointer(this), lpHandlerProc?.getPointer(this)) }

fun RegisterServiceCtrlHandlerExA(lpServiceName: CPointer<*>?, lpHandlerProc: CPointer<*>?, lpContext: CPointer<*>?): COpaquePointer? = proc(procs, 37, "ADVAPI32.dll", "RegisterServiceCtrlHandlerExA").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(lpServiceName), address(lpHandlerProc), address(lpContext)).toCPointer<COpaque>()

fun RegisterServiceCtrlHandlerExA(lpServiceName: CValuesRef<*>?, lpHandlerProc: CValuesRef<*>?, lpContext: CValuesRef<*>?): COpaquePointer? = memScoped { RegisterServiceCtrlHandlerExA(lpServiceName?.getPointer(this), lpHandlerProc?.getPointer(this), lpContext?.getPointer(this)) }

fun RegisterServiceCtrlHandlerExW(lpServiceName: CPointer<*>?, lpHandlerProc: CPointer<*>?, lpContext: CPointer<*>?): COpaquePointer? = proc(procs, 38, "ADVAPI32.dll", "RegisterServiceCtrlHandlerExW").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(lpServiceName), address(lpHandlerProc), address(lpContext)).toCPointer<COpaque>()

fun RegisterServiceCtrlHandlerExW(lpServiceName: CValuesRef<*>?, lpHandlerProc: CValuesRef<*>?, lpContext: CValuesRef<*>?): COpaquePointer? = memScoped { RegisterServiceCtrlHandlerExW(lpServiceName?.getPointer(this), lpHandlerProc?.getPointer(this), lpContext?.getPointer(this)) }

fun SetServiceObjectSecurity(hService: CPointer<*>?, dwSecurityInformation: UInt, lpSecurityDescriptor: CPointer<*>?): Int = proc(procs, 39, "ADVAPI32.dll", "SetServiceObjectSecurity").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hService), dwSecurityInformation.toInt(), address(lpSecurityDescriptor))

fun SetServiceObjectSecurity(hService: CValuesRef<*>?, dwSecurityInformation: UInt, lpSecurityDescriptor: CValuesRef<*>?): Int = memScoped { SetServiceObjectSecurity(hService?.getPointer(this), dwSecurityInformation, lpSecurityDescriptor?.getPointer(this)) }

fun SetServiceStatus(hServiceStatus: CPointer<*>?, lpServiceStatus: CPointer<*>?): Int = proc(procs, 40, "ADVAPI32.dll", "SetServiceStatus").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hServiceStatus), address(lpServiceStatus))

fun SetServiceStatus(hServiceStatus: CValuesRef<*>?, lpServiceStatus: CValuesRef<*>?): Int = memScoped { SetServiceStatus(hServiceStatus?.getPointer(this), lpServiceStatus?.getPointer(this)) }

fun StartServiceCtrlDispatcherA(lpServiceStartTable: CPointer<*>?): Int = proc(procs, 41, "ADVAPI32.dll", "StartServiceCtrlDispatcherA").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpServiceStartTable))

fun StartServiceCtrlDispatcherA(lpServiceStartTable: CValuesRef<*>?): Int = memScoped { StartServiceCtrlDispatcherA(lpServiceStartTable?.getPointer(this)) }

fun StartServiceCtrlDispatcherW(lpServiceStartTable: CPointer<*>?): Int = proc(procs, 42, "ADVAPI32.dll", "StartServiceCtrlDispatcherW").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpServiceStartTable))

fun StartServiceCtrlDispatcherW(lpServiceStartTable: CValuesRef<*>?): Int = memScoped { StartServiceCtrlDispatcherW(lpServiceStartTable?.getPointer(this)) }

fun StartServiceA(hService: CPointer<*>?, dwNumServiceArgs: UInt, lpServiceArgVectors: CPointer<*>?): Int = proc(procs, 43, "ADVAPI32.dll", "StartServiceA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hService), dwNumServiceArgs.toInt(), address(lpServiceArgVectors))

fun StartServiceA(hService: CValuesRef<*>?, dwNumServiceArgs: UInt, lpServiceArgVectors: CValuesRef<*>?): Int = memScoped { StartServiceA(hService?.getPointer(this), dwNumServiceArgs, lpServiceArgVectors?.getPointer(this)) }

fun StartServiceW(hService: CPointer<*>?, dwNumServiceArgs: UInt, lpServiceArgVectors: CPointer<*>?): Int = proc(procs, 44, "ADVAPI32.dll", "StartServiceW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hService), dwNumServiceArgs.toInt(), address(lpServiceArgVectors))

fun StartServiceW(hService: CValuesRef<*>?, dwNumServiceArgs: UInt, lpServiceArgVectors: CValuesRef<*>?): Int = memScoped { StartServiceW(hService?.getPointer(this), dwNumServiceArgs, lpServiceArgVectors?.getPointer(this)) }

fun UnlockServiceDatabase(ScLock: CPointer<*>?): Int = proc(procs, 45, "ADVAPI32.dll", "UnlockServiceDatabase").toCPointer<CFunction<(Long) -> Int>>()!!(address(ScLock))

fun UnlockServiceDatabase(ScLock: CValuesRef<*>?): Int = memScoped { UnlockServiceDatabase(ScLock?.getPointer(this)) }

fun NotifyServiceStatusChangeA(hService: CPointer<*>?, dwNotifyMask: UInt, pNotifyBuffer: CPointer<*>?): UInt = proc(procs, 46, "ADVAPI32.dll", "NotifyServiceStatusChangeA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hService), dwNotifyMask.toInt(), address(pNotifyBuffer)).toUInt()

fun NotifyServiceStatusChangeA(hService: CValuesRef<*>?, dwNotifyMask: UInt, pNotifyBuffer: CValuesRef<*>?): UInt = memScoped { NotifyServiceStatusChangeA(hService?.getPointer(this), dwNotifyMask, pNotifyBuffer?.getPointer(this)) }

fun NotifyServiceStatusChangeW(hService: CPointer<*>?, dwNotifyMask: UInt, pNotifyBuffer: CPointer<*>?): UInt = proc(procs, 47, "ADVAPI32.dll", "NotifyServiceStatusChangeW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hService), dwNotifyMask.toInt(), address(pNotifyBuffer)).toUInt()

fun NotifyServiceStatusChangeW(hService: CValuesRef<*>?, dwNotifyMask: UInt, pNotifyBuffer: CValuesRef<*>?): UInt = memScoped { NotifyServiceStatusChangeW(hService?.getPointer(this), dwNotifyMask, pNotifyBuffer?.getPointer(this)) }

fun ControlServiceExA(hService: CPointer<*>?, dwControl: UInt, dwInfoLevel: UInt, pControlParams: CPointer<*>?): Int = proc(procs, 48, "ADVAPI32.dll", "ControlServiceExA").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hService), dwControl.toInt(), dwInfoLevel.toInt(), address(pControlParams))

fun ControlServiceExA(hService: CValuesRef<*>?, dwControl: UInt, dwInfoLevel: UInt, pControlParams: CValuesRef<*>?): Int = memScoped { ControlServiceExA(hService?.getPointer(this), dwControl, dwInfoLevel, pControlParams?.getPointer(this)) }

fun ControlServiceExW(hService: CPointer<*>?, dwControl: UInt, dwInfoLevel: UInt, pControlParams: CPointer<*>?): Int = proc(procs, 49, "ADVAPI32.dll", "ControlServiceExW").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hService), dwControl.toInt(), dwInfoLevel.toInt(), address(pControlParams))

fun ControlServiceExW(hService: CValuesRef<*>?, dwControl: UInt, dwInfoLevel: UInt, pControlParams: CValuesRef<*>?): Int = memScoped { ControlServiceExW(hService?.getPointer(this), dwControl, dwInfoLevel, pControlParams?.getPointer(this)) }

fun QueryServiceDynamicInformation(hServiceStatus: CPointer<*>?, dwInfoLevel: UInt, ppDynamicInfo: CPointer<*>?): Int = proc(procs, 50, "ADVAPI32.dll", "QueryServiceDynamicInformation").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hServiceStatus), dwInfoLevel.toInt(), address(ppDynamicInfo))

fun QueryServiceDynamicInformation(hServiceStatus: CValuesRef<*>?, dwInfoLevel: UInt, ppDynamicInfo: CValuesRef<*>?): Int = memScoped { QueryServiceDynamicInformation(hServiceStatus?.getPointer(this), dwInfoLevel, ppDynamicInfo?.getPointer(this)) }

fun SubscribeServiceChangeNotifications(hService: CPointer<*>?, eEventType: Int, pCallback: CPointer<*>?, pCallbackContext: CPointer<*>?, pSubscription: CPointer<*>?): UInt = proc(procs, 51, "SecHost.dll", "SubscribeServiceChangeNotifications").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(hService), eEventType, address(pCallback), address(pCallbackContext), address(pSubscription)).toUInt()

fun SubscribeServiceChangeNotifications(hService: CValuesRef<*>?, eEventType: Int, pCallback: CValuesRef<*>?, pCallbackContext: CValuesRef<*>?, pSubscription: CValuesRef<*>?): UInt = memScoped { SubscribeServiceChangeNotifications(hService?.getPointer(this), eEventType, pCallback?.getPointer(this), pCallbackContext?.getPointer(this), pSubscription?.getPointer(this)) }

fun UnsubscribeServiceChangeNotifications(pSubscription: Long): Unit = proc(procs, 52, "SecHost.dll", "UnsubscribeServiceChangeNotifications").toCPointer<CFunction<(Long) -> Unit>>()!!(pSubscription)

fun WaitServiceState(hService: CPointer<*>?, dwNotify: UInt, dwTimeout: UInt, hCancelEvent: CPointer<*>?): UInt = proc(procs, 53, "ADVAPI32.dll", "WaitServiceState").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hService), dwNotify.toInt(), dwTimeout.toInt(), address(hCancelEvent)).toUInt()

fun WaitServiceState(hService: CValuesRef<*>?, dwNotify: UInt, dwTimeout: UInt, hCancelEvent: CValuesRef<*>?): UInt = memScoped { WaitServiceState(hService?.getPointer(this), dwNotify, dwTimeout, hCancelEvent?.getPointer(this)) }

fun GetServiceRegistryStateKey(ServiceStatusHandle: CPointer<*>?, StateType: Int, AccessMask: UInt, ServiceStateKey: CPointer<*>?): UInt = proc(procs, 54, "api-ms-win-service-core-l1-1-3.dll", "GetServiceRegistryStateKey").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(ServiceStatusHandle), StateType, AccessMask.toInt(), address(ServiceStateKey)).toUInt()

fun GetServiceRegistryStateKey(ServiceStatusHandle: CValuesRef<*>?, StateType: Int, AccessMask: UInt, ServiceStateKey: CValuesRef<*>?): UInt = memScoped { GetServiceRegistryStateKey(ServiceStatusHandle?.getPointer(this), StateType, AccessMask, ServiceStateKey?.getPointer(this)) }

fun GetServiceDirectory(hServiceStatus: CPointer<*>?, eDirectoryType: Int, lpPathBuffer: CPointer<*>?, cchPathBufferLength: UInt, lpcchRequiredBufferLength: CPointer<*>?): UInt = proc(procs, 55, "api-ms-win-service-core-l1-1-4.dll", "GetServiceDirectory").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(hServiceStatus), eDirectoryType, address(lpPathBuffer), cchPathBufferLength.toInt(), address(lpcchRequiredBufferLength)).toUInt()

fun GetServiceDirectory(hServiceStatus: CValuesRef<*>?, eDirectoryType: Int, lpPathBuffer: CValuesRef<*>?, cchPathBufferLength: UInt, lpcchRequiredBufferLength: CValuesRef<*>?): UInt = memScoped { GetServiceDirectory(hServiceStatus?.getPointer(this), eDirectoryType, lpPathBuffer?.getPointer(this), cchPathBufferLength, lpcchRequiredBufferLength?.getPointer(this)) }

fun GetSharedServiceRegistryStateKey(ServiceHandle: CPointer<*>?, StateType: Int, AccessMask: UInt, ServiceStateKey: CPointer<*>?): UInt = proc(procs, 56, "api-ms-win-service-core-l1-1-5.dll", "GetSharedServiceRegistryStateKey").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(ServiceHandle), StateType, AccessMask.toInt(), address(ServiceStateKey)).toUInt()

fun GetSharedServiceRegistryStateKey(ServiceHandle: CValuesRef<*>?, StateType: Int, AccessMask: UInt, ServiceStateKey: CValuesRef<*>?): UInt = memScoped { GetSharedServiceRegistryStateKey(ServiceHandle?.getPointer(this), StateType, AccessMask, ServiceStateKey?.getPointer(this)) }

fun GetSharedServiceDirectory(ServiceHandle: CPointer<*>?, DirectoryType: Int, PathBuffer: CPointer<*>?, PathBufferLength: UInt, RequiredBufferLength: CPointer<*>?): UInt = proc(procs, 57, "api-ms-win-service-core-l1-1-5.dll", "GetSharedServiceDirectory").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(ServiceHandle), DirectoryType, address(PathBuffer), PathBufferLength.toInt(), address(RequiredBufferLength)).toUInt()

fun GetSharedServiceDirectory(ServiceHandle: CValuesRef<*>?, DirectoryType: Int, PathBuffer: CValuesRef<*>?, PathBufferLength: UInt, RequiredBufferLength: CValuesRef<*>?): UInt = memScoped { GetSharedServiceDirectory(ServiceHandle?.getPointer(this), DirectoryType, PathBuffer?.getPointer(this), PathBufferLength, RequiredBufferLength?.getPointer(this)) }

typealias ENUM_SERVICE_STATE = UInt

const val SERVICE_ACTIVE: UInt = 0x1u

const val SERVICE_INACTIVE: UInt = 0x2u

const val SERVICE_STATE_ALL: UInt = 0x3u

class ENUM_SERVICE_STATUSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var lpServiceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lpDisplayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val ServiceStatus: SERVICE_STATUS get() = memberAt(16L)
}

class ENUM_SERVICE_STATUSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var lpServiceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lpDisplayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val ServiceStatus: SERVICE_STATUS get() = memberAt(16L)
}

class ENUM_SERVICE_STATUS_PROCESSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var lpServiceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lpDisplayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val ServiceStatusProcess: SERVICE_STATUS_PROCESS get() = memberAt(16L)
}

class ENUM_SERVICE_STATUS_PROCESSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var lpServiceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lpDisplayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val ServiceStatusProcess: SERVICE_STATUS_PROCESS get() = memberAt(16L)
}

typealias ENUM_SERVICE_TYPE = UInt

const val SERVICE_DRIVER: UInt = 0xbu

const val SERVICE_KERNEL_DRIVER: UInt = 0x1u

const val SERVICE_WIN32: UInt = 0x30u

const val SERVICE_WIN32_SHARE_PROCESS: UInt = 0x20u

const val SERVICE_ADAPTER: UInt = 0x4u

const val SERVICE_FILE_SYSTEM_DRIVER: UInt = 0x2u

const val SERVICE_RECOGNIZER_DRIVER: UInt = 0x8u

const val SERVICE_WIN32_OWN_PROCESS: UInt = 0x10u

const val SERVICE_USER_OWN_PROCESS: UInt = 0x50u

const val SERVICE_USER_SHARE_PROCESS: UInt = 0x60u

typealias PSC_NOTIFICATION_REGISTRATION = Long

class QUERY_SERVICE_CONFIGA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var dwServiceType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwStartType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwErrorControl: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lpBinaryPathName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpLoadOrderGroup: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwTagId: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var lpDependencies: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lpServiceStartName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var lpDisplayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class QUERY_SERVICE_CONFIGW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var dwServiceType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwStartType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwErrorControl: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lpBinaryPathName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpLoadOrderGroup: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwTagId: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var lpDependencies: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lpServiceStartName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var lpDisplayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class QUERY_SERVICE_LOCK_STATUSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var fIsLocked: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpLockOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwLockDuration: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class QUERY_SERVICE_LOCK_STATUSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var fIsLocked: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpLockOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwLockDuration: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class SC_ACTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Delay: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias SC_ACTION_TYPE = Int

const val SC_ACTION_NONE: Int = 0

const val SC_ACTION_RESTART: Int = 1

const val SC_ACTION_REBOOT: Int = 2

const val SC_ACTION_RUN_COMMAND: Int = 3

const val SC_ACTION_OWN_RESTART: Int = 4

typealias SC_ENUM_TYPE = Int

const val SC_ENUM_PROCESS_INFO: Int = 0

typealias SC_EVENT_TYPE = Int

const val SC_EVENT_DATABASE_CHANGE: Int = 0

const val SC_EVENT_PROPERTY_CHANGE: Int = 1

const val SC_EVENT_STATUS_CHANGE: Int = 2

typealias SC_HANDLE = COpaquePointer?

typealias SC_STATUS_TYPE = Int

const val SC_STATUS_PROCESS_INFO: Int = 0

typealias SERVICE_CONFIG = UInt

const val SERVICE_CONFIG_DELAYED_AUTO_START_INFO: UInt = 0x3u

const val SERVICE_CONFIG_DESCRIPTION: UInt = 0x1u

const val SERVICE_CONFIG_FAILURE_ACTIONS: UInt = 0x2u

const val SERVICE_CONFIG_FAILURE_ACTIONS_FLAG: UInt = 0x4u

const val SERVICE_CONFIG_PREFERRED_NODE: UInt = 0x9u

const val SERVICE_CONFIG_PRESHUTDOWN_INFO: UInt = 0x7u

const val SERVICE_CONFIG_REQUIRED_PRIVILEGES_INFO: UInt = 0x6u

const val SERVICE_CONFIG_SERVICE_SID_INFO: UInt = 0x5u

const val SERVICE_CONFIG_TRIGGER_INFO: UInt = 0x8u

const val SERVICE_CONFIG_LAUNCH_PROTECTED: UInt = 0xcu

class SERVICE_CONTROL_STATUS_REASON_PARAMSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var dwReason: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pszComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val ServiceStatus: SERVICE_STATUS_PROCESS get() = memberAt(16L)
}

class SERVICE_CONTROL_STATUS_REASON_PARAMSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var dwReason: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pszComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val ServiceStatus: SERVICE_STATUS_PROCESS get() = memberAt(16L)
}

class SERVICE_CUSTOM_SYSTEM_STATE_CHANGE_DATA_ITEM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    class _u_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 4)

        class _s_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var DataOffset: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            val Data: CPointer<UByteVar> get() = arrayMemberAt(4L)
        }

        val CustomStateId: SERVICE_TRIGGER_CUSTOM_STATE_ID get() = memberAt(0L)
        val s: _s_e__Struct get() = memberAt(0L)
    }

    val u: _u_e__Union get() = memberAt(0L)
}

class SERVICE_DELAYED_AUTO_START_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var fDelayedAutostart: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class SERVICE_DESCRIPTIONA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var lpDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class SERVICE_DESCRIPTIONW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var lpDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

typealias SERVICE_DIRECTORY_TYPE = Int

const val ServiceDirectoryPersistentState: Int = 0

const val ServiceDirectoryTypeMax: Int = 1

typealias SERVICE_ERROR = UInt

const val SERVICE_ERROR_CRITICAL: UInt = 0x3u

const val SERVICE_ERROR_IGNORE: UInt = 0x0u

const val SERVICE_ERROR_NORMAL: UInt = 0x1u

const val SERVICE_ERROR_SEVERE: UInt = 0x2u

class SERVICE_FAILURE_ACTIONSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwResetPeriod: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpRebootMsg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpCommand: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cActions: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var lpsaActions: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class SERVICE_FAILURE_ACTIONSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwResetPeriod: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpRebootMsg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpCommand: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cActions: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var lpsaActions: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class SERVICE_FAILURE_ACTIONS_FLAG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var fFailureActionsOnNonCrashFailures: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class SERVICE_LAUNCH_PROTECTED_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var dwLaunchProtected: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

typealias SERVICE_NOTIFY = UInt

const val SERVICE_NOTIFY_CREATED: UInt = 0x80u

const val SERVICE_NOTIFY_CONTINUE_PENDING: UInt = 0x10u

const val SERVICE_NOTIFY_DELETE_PENDING: UInt = 0x200u

const val SERVICE_NOTIFY_DELETED: UInt = 0x100u

const val SERVICE_NOTIFY_PAUSE_PENDING: UInt = 0x20u

const val SERVICE_NOTIFY_PAUSED: UInt = 0x40u

const val SERVICE_NOTIFY_RUNNING: UInt = 0x8u

const val SERVICE_NOTIFY_START_PENDING: UInt = 0x2u

const val SERVICE_NOTIFY_STOP_PENDING: UInt = 0x4u

const val SERVICE_NOTIFY_STOPPED: UInt = 0x1u

class SERVICE_NOTIFY_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pfnNotifyCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwNotificationStatus: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val ServiceStatus: SERVICE_STATUS_PROCESS get() = memberAt(28L)
}

class SERVICE_NOTIFY_2A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pfnNotifyCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwNotificationStatus: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val ServiceStatus: SERVICE_STATUS_PROCESS get() = memberAt(28L)
    var dwNotificationTriggered: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var pszServiceNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class SERVICE_NOTIFY_2W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pfnNotifyCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwNotificationStatus: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val ServiceStatus: SERVICE_STATUS_PROCESS get() = memberAt(28L)
    var dwNotificationTriggered: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var pszServiceNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class SERVICE_PREFERRED_NODE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var usPreferredNode: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var fDelete: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
}

class SERVICE_PRESHUTDOWN_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var dwPreshutdownTimeout: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

typealias SERVICE_REGISTRY_STATE_TYPE = Int

const val ServiceRegistryStateParameters: Int = 0

const val ServiceRegistryStatePersistent: Int = 1

const val MaxServiceRegistryStateType: Int = 2

class SERVICE_REQUIRED_PRIVILEGES_INFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var pmszRequiredPrivileges: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class SERVICE_REQUIRED_PRIVILEGES_INFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var pmszRequiredPrivileges: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

typealias SERVICE_RUNS_IN_PROCESS = UInt

const val SERVICE_RUNS_IN_NON_SYSTEM_OR_NOT_RUNNING: UInt = 0x0u

const val SERVICE_RUNS_IN_SYSTEM_PROCESS: UInt = 0x1u

typealias SERVICE_SHARED_DIRECTORY_TYPE = Int

const val ServiceSharedDirectoryPersistentState: Int = 0

typealias SERVICE_SHARED_REGISTRY_STATE_TYPE = Int

const val ServiceSharedRegistryPersistentState: Int = 0

class SERVICE_SID_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var dwServiceSidType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVICE_START_REASON(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var dwReason: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

typealias SERVICE_START_TYPE = UInt

const val SERVICE_AUTO_START: UInt = 0x2u

const val SERVICE_BOOT_START: UInt = 0x0u

const val SERVICE_DEMAND_START: UInt = 0x3u

const val SERVICE_DISABLED: UInt = 0x4u

const val SERVICE_SYSTEM_START: UInt = 0x1u

class SERVICE_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var dwServiceType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwCurrentState: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwControlsAccepted: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwWin32ExitCode: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwServiceSpecificExitCode: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwCheckPoint: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwWaitHint: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

typealias SERVICE_STATUS_CURRENT_STATE = UInt

const val SERVICE_CONTINUE_PENDING: UInt = 0x5u

const val SERVICE_PAUSE_PENDING: UInt = 0x6u

const val SERVICE_PAUSED: UInt = 0x7u

const val SERVICE_RUNNING: UInt = 0x4u

const val SERVICE_START_PENDING: UInt = 0x2u

const val SERVICE_STOP_PENDING: UInt = 0x3u

const val SERVICE_STOPPED: UInt = 0x1u

typealias SERVICE_STATUS_HANDLE = COpaquePointer?

class SERVICE_STATUS_PROCESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var dwServiceType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwCurrentState: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwControlsAccepted: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwWin32ExitCode: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwServiceSpecificExitCode: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwCheckPoint: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwWaitHint: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwProcessId: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwServiceFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class SERVICE_TABLE_ENTRYA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var lpServiceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lpServiceProc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SERVICE_TABLE_ENTRYW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var lpServiceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lpServiceProc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SERVICE_TIMECHANGE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var liNewTime: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var liOldTime: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
}

class SERVICE_TRIGGER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwTriggerType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwAction: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pTriggerSubtype: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cDataItems: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pDataItems: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias SERVICE_TRIGGER_ACTION = UInt

const val SERVICE_TRIGGER_ACTION_SERVICE_START: UInt = 0x1u

const val SERVICE_TRIGGER_ACTION_SERVICE_STOP: UInt = 0x2u

class SERVICE_TRIGGER_CUSTOM_STATE_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val Data: CPointer<UIntVar> get() = arrayMemberAt(0L)
}

class SERVICE_TRIGGER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cTriggers: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pTriggers: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pReserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class SERVICE_TRIGGER_SPECIFIC_DATA_ITEM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwDataType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias SERVICE_TRIGGER_SPECIFIC_DATA_ITEM_DATA_TYPE = UInt

const val SERVICE_TRIGGER_DATA_TYPE_BINARY: UInt = 0x1u

const val SERVICE_TRIGGER_DATA_TYPE_STRING: UInt = 0x2u

const val SERVICE_TRIGGER_DATA_TYPE_LEVEL: UInt = 0x3u

const val SERVICE_TRIGGER_DATA_TYPE_KEYWORD_ANY: UInt = 0x4u

const val SERVICE_TRIGGER_DATA_TYPE_KEYWORD_ALL: UInt = 0x5u

typealias SERVICE_TRIGGER_TYPE = UInt

const val SERVICE_TRIGGER_TYPE_CUSTOM: UInt = 0x14u

const val SERVICE_TRIGGER_TYPE_DEVICE_INTERFACE_ARRIVAL: UInt = 0x1u

const val SERVICE_TRIGGER_TYPE_DOMAIN_JOIN: UInt = 0x3u

const val SERVICE_TRIGGER_TYPE_FIREWALL_PORT_EVENT: UInt = 0x4u

const val SERVICE_TRIGGER_TYPE_GROUP_POLICY: UInt = 0x5u

const val SERVICE_TRIGGER_TYPE_IP_ADDRESS_AVAILABILITY: UInt = 0x2u

const val SERVICE_TRIGGER_TYPE_NETWORK_ENDPOINT: UInt = 0x6u

