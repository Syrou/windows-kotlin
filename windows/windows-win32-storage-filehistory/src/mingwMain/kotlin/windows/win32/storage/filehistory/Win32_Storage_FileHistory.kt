@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.storage.filehistory

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(7)

const val FHCFG_E_CORRUPT_CONFIG_FILE: Int = -2147220736

const val FHCFG_E_CONFIG_FILE_NOT_FOUND: Int = -2147220735

const val FHCFG_E_CONFIG_ALREADY_EXISTS: Int = -2147220734

const val FHCFG_E_NO_VALID_CONFIGURATION_LOADED: Int = -2147220733

const val FHCFG_E_TARGET_NOT_CONNECTED: Int = -2147220732

const val FHCFG_E_CONFIGURATION_PREVIOUSLY_LOADED: Int = -2147220731

const val FHCFG_E_TARGET_VERIFICATION_FAILED: Int = -2147220730

const val FHCFG_E_TARGET_NOT_CONFIGURED: Int = -2147220729

const val FHCFG_E_TARGET_NOT_ENOUGH_FREE_SPACE: Int = -2147220728

const val FHCFG_E_TARGET_CANNOT_BE_USED: Int = -2147220727

const val FHCFG_E_INVALID_REHYDRATION_STATE: Int = -2147220726

const val FHCFG_E_RECOMMENDATION_CHANGE_NOT_ALLOWED: Int = -2147220720

const val FHCFG_E_TARGET_REHYDRATED_ELSEWHERE: Int = -2147220719

const val FHCFG_E_LEGACY_TARGET_UNSUPPORTED: Int = -2147220718

const val FHCFG_E_LEGACY_TARGET_VALIDATION_UNSUPPORTED: Int = -2147220717

const val FHCFG_E_LEGACY_BACKUP_USER_EXCLUDED: Int = -2147220716

const val FHCFG_E_LEGACY_BACKUP_NOT_FOUND: Int = -2147220715

const val FHSVC_E_BACKUP_BLOCKED: Int = -2147219968

const val FHSVC_E_NOT_CONFIGURED: Int = -2147219967

const val FHSVC_E_CONFIG_DISABLED: Int = -2147219966

const val FHSVC_E_CONFIG_DISABLED_GP: Int = -2147219965

const val FHSVC_E_FATAL_CONFIG_ERROR: Int = -2147219964

const val FHSVC_E_CONFIG_REHYDRATING: Int = -2147219963

const val FH_STATE_NOT_TRACKED: UInt = 0x0u

const val FH_STATE_OFF: UInt = 0x1u

const val FH_STATE_DISABLED_BY_GP: UInt = 0x2u

const val FH_STATE_FATAL_CONFIG_ERROR: UInt = 0x3u

const val FH_STATE_MIGRATING: UInt = 0x4u

const val FH_STATE_REHYDRATING: UInt = 0x5u

const val FH_STATE_TARGET_FS_LIMITATION: UInt = 0xdu

const val FH_STATE_TARGET_ACCESS_DENIED: UInt = 0xeu

const val FH_STATE_TARGET_VOLUME_DIRTY: UInt = 0xfu

const val FH_STATE_TARGET_FULL_RETENTION_MAX: UInt = 0x10u

const val FH_STATE_TARGET_FULL: UInt = 0x11u

const val FH_STATE_STAGING_FULL: UInt = 0x12u

const val FH_STATE_TARGET_LOW_SPACE_RETENTION_MAX: UInt = 0x13u

const val FH_STATE_TARGET_LOW_SPACE: UInt = 0x14u

const val FH_STATE_TARGET_ABSENT: UInt = 0x15u

const val FH_STATE_TOO_MUCH_BEHIND: UInt = 0xf0u

const val FH_STATE_NO_ERROR: UInt = 0xffu

const val FH_STATE_BACKUP_NOT_SUPPORTED: UInt = 0x810u

const val FH_STATE_RUNNING: UInt = 0x100u

fun FhServiceOpenPipe(StartServiceIfStopped: Int, Pipe: CPointer<*>?): Int = proc(procs, 0, "fhsvcctl.dll", "FhServiceOpenPipe").toCPointer<CFunction<(Int, Long) -> Int>>()!!(StartServiceIfStopped, address(Pipe))

fun FhServiceOpenPipe(StartServiceIfStopped: Int, Pipe: CValuesRef<*>?): Int = memScoped { FhServiceOpenPipe(StartServiceIfStopped, Pipe?.getPointer(this)) }

fun FhServiceClosePipe(Pipe: CPointer<*>?): Int = proc(procs, 1, "fhsvcctl.dll", "FhServiceClosePipe").toCPointer<CFunction<(Long) -> Int>>()!!(address(Pipe))

fun FhServiceClosePipe(Pipe: CValuesRef<*>?): Int = memScoped { FhServiceClosePipe(Pipe?.getPointer(this)) }

fun FhServiceStartBackup(Pipe: CPointer<*>?, LowPriorityIo: Int): Int = proc(procs, 2, "fhsvcctl.dll", "FhServiceStartBackup").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(Pipe), LowPriorityIo)

fun FhServiceStartBackup(Pipe: CValuesRef<*>?, LowPriorityIo: Int): Int = memScoped { FhServiceStartBackup(Pipe?.getPointer(this), LowPriorityIo) }

fun FhServiceStopBackup(Pipe: CPointer<*>?, StopTracking: Int): Int = proc(procs, 3, "fhsvcctl.dll", "FhServiceStopBackup").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(Pipe), StopTracking)

fun FhServiceStopBackup(Pipe: CValuesRef<*>?, StopTracking: Int): Int = memScoped { FhServiceStopBackup(Pipe?.getPointer(this), StopTracking) }

fun FhServiceReloadConfiguration(Pipe: CPointer<*>?): Int = proc(procs, 4, "fhsvcctl.dll", "FhServiceReloadConfiguration").toCPointer<CFunction<(Long) -> Int>>()!!(address(Pipe))

fun FhServiceReloadConfiguration(Pipe: CValuesRef<*>?): Int = memScoped { FhServiceReloadConfiguration(Pipe?.getPointer(this)) }

fun FhServiceBlockBackup(Pipe: CPointer<*>?): Int = proc(procs, 5, "fhsvcctl.dll", "FhServiceBlockBackup").toCPointer<CFunction<(Long) -> Int>>()!!(address(Pipe))

fun FhServiceBlockBackup(Pipe: CValuesRef<*>?): Int = memScoped { FhServiceBlockBackup(Pipe?.getPointer(this)) }

fun FhServiceUnblockBackup(Pipe: CPointer<*>?): Int = proc(procs, 6, "fhsvcctl.dll", "FhServiceUnblockBackup").toCPointer<CFunction<(Long) -> Int>>()!!(address(Pipe))

fun FhServiceUnblockBackup(Pipe: CValuesRef<*>?): Int = memScoped { FhServiceUnblockBackup(Pipe?.getPointer(this)) }

typealias FH_BACKUP_STATUS = Int

const val FH_STATUS_DISABLED: Int = 0

const val FH_STATUS_DISABLED_BY_GP: Int = 1

const val FH_STATUS_ENABLED: Int = 2

const val FH_STATUS_REHYDRATING: Int = 3

const val MAX_BACKUP_STATUS: Int = 4

typealias FH_DEVICE_VALIDATION_RESULT = Int

const val FH_ACCESS_DENIED: Int = 0

const val FH_INVALID_DRIVE_TYPE: Int = 1

const val FH_READ_ONLY_PERMISSION: Int = 2

const val FH_CURRENT_DEFAULT: Int = 3

const val FH_NAMESPACE_EXISTS: Int = 4

const val FH_TARGET_PART_OF_LIBRARY: Int = 5

const val FH_VALID_TARGET: Int = 6

const val MAX_VALIDATION_RESULT: Int = 7

typealias FH_LOCAL_POLICY_TYPE = Int

const val FH_FREQUENCY: Int = 0

const val FH_RETENTION_TYPE: Int = 1

const val FH_RETENTION_AGE: Int = 2

const val MAX_LOCAL_POLICY: Int = 3

typealias FH_PROTECTED_ITEM_CATEGORY = Int

const val FH_FOLDER: Int = 0

const val FH_LIBRARY: Int = 1

const val MAX_PROTECTED_ITEM_CATEGORY: Int = 2

typealias FH_RETENTION_TYPES = Int

const val FH_RETENTION_DISABLED: Int = 0

const val FH_RETENTION_UNLIMITED: Int = 1

const val FH_RETENTION_AGE_BASED: Int = 2

const val MAX_RETENTION_TYPE: Int = 3

typealias FH_SERVICE_PIPE_HANDLE = COpaquePointer?

typealias FH_TARGET_DRIVE_TYPES = Int

const val FH_DRIVE_UNKNOWN: Int = 0

const val FH_DRIVE_REMOVABLE: Int = 2

const val FH_DRIVE_FIXED: Int = 3

const val FH_DRIVE_REMOTE: Int = 4

typealias FH_TARGET_PROPERTY_TYPE = Int

const val FH_TARGET_NAME: Int = 0

const val FH_TARGET_URL: Int = 1

const val FH_TARGET_DRIVE_TYPE: Int = 2

const val MAX_TARGET_PROPERTY: Int = 3

typealias FhBackupStopReason = Int

const val BackupInvalidStopReason: Int = 0

const val BackupLimitUserBusyMachineOnAC: Int = 1

const val BackupLimitUserIdleMachineOnDC: Int = 2

const val BackupLimitUserBusyMachineOnDC: Int = 3

const val BackupCancelled: Int = 4

val FhConfigMgr: CValue<GUID> get() = guidOf(0xed43bb3cu, 0x9e9u, 0x498au, 0x9df62177244c6db4uL)

val FhReassociation: CValue<GUID> get() = guidOf(0x4d728e35u, 0x16fau, 0x4320u, 0x9e8bbfd7100a8846uL)

private fun abiIFhConfigMgr_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFhConfigMgr_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFhConfigMgr_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFhConfigMgr_6(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIFhConfigMgr_7(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIFhConfigMgr_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFhConfigMgr_9(self: COpaquePointer?, a0: Int, a1: ULong): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, a1.toLong())

private fun abiIFhConfigMgr_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFhConfigMgr_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFhConfigMgr_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFhConfigMgr_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFhConfigMgr_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFhConfigMgr_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFhConfigMgr_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IFhConfigMgr(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun LoadConfiguration(): Int = checkHresult(abiIFhConfigMgr_3(ptr))
    fun CreateDefaultConfiguration(OverwriteIfExists: Int): Int = checkHresult(abiIFhConfigMgr_4(ptr, OverwriteIfExists))
    fun SaveConfiguration(): Int = checkHresult(abiIFhConfigMgr_5(ptr))
    fun AddRemoveExcludeRule(Add: Int, Category: Int, Item: CPointer<*>?): Int = checkHresult(abiIFhConfigMgr_6(ptr, Add, Category, Item))
    fun AddRemoveExcludeRule(Add: Int, Category: Int, Item: CValuesRef<*>?): Int = memScoped { AddRemoveExcludeRule(Add, Category, Item?.getPointer(this)) }
    fun GetIncludeExcludeRules(Include: Int, Category: Int, Iterator: CPointer<*>?): Int = checkHresult(abiIFhConfigMgr_7(ptr, Include, Category, Iterator))
    fun GetIncludeExcludeRules(Include: Int, Category: Int, Iterator: CValuesRef<*>?): Int = memScoped { GetIncludeExcludeRules(Include, Category, Iterator?.getPointer(this)) }
    fun GetLocalPolicy(LocalPolicyType: Int, PolicyValue: CPointer<*>?): Int = checkHresult(abiIFhConfigMgr_8(ptr, LocalPolicyType, PolicyValue))
    fun GetLocalPolicy(LocalPolicyType: Int, PolicyValue: CValuesRef<*>?): Int = memScoped { GetLocalPolicy(LocalPolicyType, PolicyValue?.getPointer(this)) }
    fun SetLocalPolicy(LocalPolicyType: Int, PolicyValue: ULong): Int = checkHresult(abiIFhConfigMgr_9(ptr, LocalPolicyType, PolicyValue))
    fun GetBackupStatus(BackupStatus: CPointer<*>?): Int = checkHresult(abiIFhConfigMgr_10(ptr, BackupStatus))
    fun GetBackupStatus(BackupStatus: CValuesRef<*>?): Int = memScoped { GetBackupStatus(BackupStatus?.getPointer(this)) }
    fun SetBackupStatus(BackupStatus: Int): Int = checkHresult(abiIFhConfigMgr_11(ptr, BackupStatus))
    fun GetDefaultTarget(DefaultTarget: CPointer<*>?): Int = checkHresult(abiIFhConfigMgr_12(ptr, DefaultTarget))
    fun GetDefaultTarget(DefaultTarget: CValuesRef<*>?): Int = memScoped { GetDefaultTarget(DefaultTarget?.getPointer(this)) }
    fun ValidateTarget(TargetUrl: CPointer<*>?, ValidationResult: CPointer<*>?): Int = checkHresult(abiIFhConfigMgr_13(ptr, TargetUrl, ValidationResult))
    fun ValidateTarget(TargetUrl: CValuesRef<*>?, ValidationResult: CValuesRef<*>?): Int = memScoped { ValidateTarget(TargetUrl?.getPointer(this), ValidationResult?.getPointer(this)) }
    fun ProvisionAndSetNewTarget(TargetUrl: CPointer<*>?, TargetName: CPointer<*>?): Int = checkHresult(abiIFhConfigMgr_14(ptr, TargetUrl, TargetName))
    fun ProvisionAndSetNewTarget(TargetUrl: CValuesRef<*>?, TargetName: CValuesRef<*>?): Int = memScoped { ProvisionAndSetNewTarget(TargetUrl?.getPointer(this), TargetName?.getPointer(this)) }
    fun ChangeDefaultTargetRecommendation(Recommend: Int): Int = checkHresult(abiIFhConfigMgr_15(ptr, Recommend))
    fun QueryProtectionStatus(ProtectionState: CPointer<*>?, ProtectedUntilTime: CPointer<*>?): Int = checkHresult(abiIFhConfigMgr_16(ptr, ProtectionState, ProtectedUntilTime))
    fun QueryProtectionStatus(ProtectionState: CValuesRef<*>?, ProtectedUntilTime: CValuesRef<*>?): Int = memScoped { QueryProtectionStatus(ProtectionState?.getPointer(this), ProtectedUntilTime?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6a5fea5bu, 0xbf8fu, 0x4ee5u, 0xb8c344d8a0d7331cuL)
    }
}

interface IFhConfigMgrImpl {
    fun LoadConfiguration(): Int
    fun CreateDefaultConfiguration(OverwriteIfExists: Int): Int
    fun SaveConfiguration(): Int
    fun AddRemoveExcludeRule(Add: Int, Category: Int, Item: COpaquePointer?): Int
    fun GetIncludeExcludeRules(Include: Int, Category: Int, Iterator: COpaquePointer?): Int
    fun GetLocalPolicy(LocalPolicyType: Int, PolicyValue: COpaquePointer?): Int
    fun SetLocalPolicy(LocalPolicyType: Int, PolicyValue: ULong): Int
    fun GetBackupStatus(BackupStatus: COpaquePointer?): Int
    fun SetBackupStatus(BackupStatus: Int): Int
    fun GetDefaultTarget(DefaultTarget: COpaquePointer?): Int
    fun ValidateTarget(TargetUrl: COpaquePointer?, ValidationResult: COpaquePointer?): Int
    fun ProvisionAndSetNewTarget(TargetUrl: COpaquePointer?, TargetName: COpaquePointer?): Int
    fun ChangeDefaultTargetRecommendation(Recommend: Int): Int
    fun QueryProtectionStatus(ProtectionState: COpaquePointer?, ProtectedUntilTime: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6a5fea5bu, 0xbf8fu, 0x4ee5u, 0xb8c344d8a0d7331cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6a5fea5bu, 0xbf8fu, 0x4ee5u, 0xb8c344d8a0d7331cuL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFhConfigMgrImpl).LoadConfiguration() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFhConfigMgrImpl).CreateDefaultConfiguration(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFhConfigMgrImpl).SaveConfiguration() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFhConfigMgrImpl).AddRemoveExcludeRule(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFhConfigMgrImpl).GetIncludeExcludeRules(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFhConfigMgrImpl).GetLocalPolicy(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: ULong -> implemented(self) { (it as IFhConfigMgrImpl).SetLocalPolicy(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFhConfigMgrImpl).GetBackupStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFhConfigMgrImpl).SetBackupStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFhConfigMgrImpl).GetDefaultTarget(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFhConfigMgrImpl).ValidateTarget(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFhConfigMgrImpl).ProvisionAndSetNewTarget(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFhConfigMgrImpl).ChangeDefaultTargetRecommendation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFhConfigMgrImpl).QueryProtectionStatus(a0, a1) } },
            ))
        }
    }
}

private fun abiIFhReassociation_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFhReassociation_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFhReassociation_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIFhReassociation_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFhReassociation_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IFhReassociation(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ValidateTarget(TargetUrl: CPointer<*>?, ValidationResult: CPointer<*>?): Int = checkHresult(abiIFhReassociation_3(ptr, TargetUrl, ValidationResult))
    fun ValidateTarget(TargetUrl: CValuesRef<*>?, ValidationResult: CValuesRef<*>?): Int = memScoped { ValidateTarget(TargetUrl?.getPointer(this), ValidationResult?.getPointer(this)) }
    fun ScanTargetForConfigurations(TargetUrl: CPointer<*>?): Int = checkHresult(abiIFhReassociation_4(ptr, TargetUrl))
    fun ScanTargetForConfigurations(TargetUrl: CValuesRef<*>?): Int = memScoped { ScanTargetForConfigurations(TargetUrl?.getPointer(this)) }
    fun GetConfigurationDetails(Index: UInt, UserName: CPointer<*>?, PcName: CPointer<*>?, BackupTime: CPointer<*>?): Int = checkHresult(abiIFhReassociation_5(ptr, Index, UserName, PcName, BackupTime))
    fun GetConfigurationDetails(Index: UInt, UserName: CValuesRef<*>?, PcName: CValuesRef<*>?, BackupTime: CValuesRef<*>?): Int = memScoped { GetConfigurationDetails(Index, UserName?.getPointer(this), PcName?.getPointer(this), BackupTime?.getPointer(this)) }
    fun SelectConfiguration(Index: UInt): Int = checkHresult(abiIFhReassociation_6(ptr, Index))
    fun PerformReassociation(OverwriteIfExists: Int): Int = checkHresult(abiIFhReassociation_7(ptr, OverwriteIfExists))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6544a28au, 0xf68du, 0x47acu, 0x91ef16b2b36aa3eeuL)
    }
}

interface IFhReassociationImpl {
    fun ValidateTarget(TargetUrl: COpaquePointer?, ValidationResult: COpaquePointer?): Int
    fun ScanTargetForConfigurations(TargetUrl: COpaquePointer?): Int
    fun GetConfigurationDetails(Index: UInt, UserName: COpaquePointer?, PcName: COpaquePointer?, BackupTime: COpaquePointer?): Int
    fun SelectConfiguration(Index: UInt): Int
    fun PerformReassociation(OverwriteIfExists: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6544a28au, 0xf68du, 0x47acu, 0x91ef16b2b36aa3eeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6544a28au, 0xf68du, 0x47acu, 0x91ef16b2b36aa3eeuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFhReassociationImpl).ValidateTarget(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFhReassociationImpl).ScanTargetForConfigurations(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IFhReassociationImpl).GetConfigurationDetails(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IFhReassociationImpl).SelectConfiguration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFhReassociationImpl).PerformReassociation(a0) } },
            ))
        }
    }
}

private fun abiIFhScopeIterator_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFhScopeIterator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFhScopeIterator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun MoveToNextItem(): Int = checkHresult(abiIFhScopeIterator_3(ptr))
    fun GetItem(Item: CPointer<*>?): Int = checkHresult(abiIFhScopeIterator_4(ptr, Item))
    fun GetItem(Item: CValuesRef<*>?): Int = memScoped { GetItem(Item?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3197abceu, 0x532au, 0x44c6u, 0x8615f3666566a720uL)
    }
}

interface IFhScopeIteratorImpl {
    fun MoveToNextItem(): Int
    fun GetItem(Item: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3197abceu, 0x532au, 0x44c6u, 0x8615f3666566a720uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3197abceu, 0x532au, 0x44c6u, 0x8615f3666566a720uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFhScopeIteratorImpl).MoveToNextItem() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFhScopeIteratorImpl).GetItem(a0) } },
            ))
        }
    }
}

private fun abiIFhTarget_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFhTarget_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IFhTarget(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetStringProperty(PropertyType: Int, PropertyValue: CPointer<*>?): Int = checkHresult(abiIFhTarget_3(ptr, PropertyType, PropertyValue))
    fun GetStringProperty(PropertyType: Int, PropertyValue: CValuesRef<*>?): Int = memScoped { GetStringProperty(PropertyType, PropertyValue?.getPointer(this)) }
    fun GetNumericalProperty(PropertyType: Int, PropertyValue: CPointer<*>?): Int = checkHresult(abiIFhTarget_4(ptr, PropertyType, PropertyValue))
    fun GetNumericalProperty(PropertyType: Int, PropertyValue: CValuesRef<*>?): Int = memScoped { GetNumericalProperty(PropertyType, PropertyValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd87965fdu, 0x2badu, 0x4657u, 0xbd3b9567eb300ceduL)
    }
}

interface IFhTargetImpl {
    fun GetStringProperty(PropertyType: Int, PropertyValue: COpaquePointer?): Int
    fun GetNumericalProperty(PropertyType: Int, PropertyValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd87965fdu, 0x2badu, 0x4657u, 0xbd3b9567eb300ceduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd87965fdu, 0x2badu, 0x4657u, 0xbd3b9567eb300ceduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFhTargetImpl).GetStringProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFhTargetImpl).GetNumericalProperty(a0, a1) } },
            ))
        }
    }
}

