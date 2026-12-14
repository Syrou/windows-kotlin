@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.hostcomputesystem

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(73)

fun HcsEnumerateComputeSystems(query: CPointer<*>?, operation0: CPointer<*>?): Int = proc(procs, 0, "computecore.dll", "HcsEnumerateComputeSystems").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(query), address(operation0))

fun HcsEnumerateComputeSystems(query: CValuesRef<*>?, operation0: CValuesRef<*>?): Int = memScoped { HcsEnumerateComputeSystems(query?.getPointer(this), operation0?.getPointer(this)) }

fun HcsEnumerateComputeSystemsInNamespace(idNamespace: CPointer<*>?, query: CPointer<*>?, operation0: CPointer<*>?): Int = proc(procs, 1, "computecore.dll", "HcsEnumerateComputeSystemsInNamespace").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(idNamespace), address(query), address(operation0))

fun HcsEnumerateComputeSystemsInNamespace(idNamespace: CValuesRef<*>?, query: CValuesRef<*>?, operation0: CValuesRef<*>?): Int = memScoped { HcsEnumerateComputeSystemsInNamespace(idNamespace?.getPointer(this), query?.getPointer(this), operation0?.getPointer(this)) }

fun HcsCreateOperation(context: CPointer<*>?, callback: CPointer<*>?): COpaquePointer? = proc(procs, 2, "computecore.dll", "HcsCreateOperation").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(context), address(callback)).toCPointer<COpaque>()

fun HcsCreateOperation(context: CValuesRef<*>?, callback: CValuesRef<*>?): COpaquePointer? = memScoped { HcsCreateOperation(context?.getPointer(this), callback?.getPointer(this)) }

fun HcsCreateOperationWithNotifications(eventTypes: Int, context: CPointer<*>?, callback: CPointer<*>?): COpaquePointer? = proc(procs, 3, "computecore.dll", "HcsCreateOperationWithNotifications").toCPointer<CFunction<(Int, Long, Long) -> Long>>()!!(eventTypes, address(context), address(callback)).toCPointer<COpaque>()

fun HcsCreateOperationWithNotifications(eventTypes: Int, context: CValuesRef<*>?, callback: CValuesRef<*>?): COpaquePointer? = memScoped { HcsCreateOperationWithNotifications(eventTypes, context?.getPointer(this), callback?.getPointer(this)) }

fun HcsCloseOperation(operation0: CPointer<*>?): Unit = proc(procs, 4, "computecore.dll", "HcsCloseOperation").toCPointer<CFunction<(Long) -> Unit>>()!!(address(operation0))

fun HcsCloseOperation(operation0: CValuesRef<*>?): Unit = memScoped { HcsCloseOperation(operation0?.getPointer(this)) }

fun HcsGetOperationContext(operation0: CPointer<*>?): COpaquePointer? = proc(procs, 5, "computecore.dll", "HcsGetOperationContext").toCPointer<CFunction<(Long) -> Long>>()!!(address(operation0)).toCPointer<COpaque>()

fun HcsGetOperationContext(operation0: CValuesRef<*>?): COpaquePointer? = memScoped { HcsGetOperationContext(operation0?.getPointer(this)) }

fun HcsSetOperationContext(operation0: CPointer<*>?, context: CPointer<*>?): Int = proc(procs, 6, "computecore.dll", "HcsSetOperationContext").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(operation0), address(context))

fun HcsSetOperationContext(operation0: CValuesRef<*>?, context: CValuesRef<*>?): Int = memScoped { HcsSetOperationContext(operation0?.getPointer(this), context?.getPointer(this)) }

fun HcsGetComputeSystemFromOperation(operation0: CPointer<*>?): COpaquePointer? = proc(procs, 7, "computecore.dll", "HcsGetComputeSystemFromOperation").toCPointer<CFunction<(Long) -> Long>>()!!(address(operation0)).toCPointer<COpaque>()

fun HcsGetComputeSystemFromOperation(operation0: CValuesRef<*>?): COpaquePointer? = memScoped { HcsGetComputeSystemFromOperation(operation0?.getPointer(this)) }

fun HcsGetProcessFromOperation(operation0: CPointer<*>?): COpaquePointer? = proc(procs, 8, "computecore.dll", "HcsGetProcessFromOperation").toCPointer<CFunction<(Long) -> Long>>()!!(address(operation0)).toCPointer<COpaque>()

fun HcsGetProcessFromOperation(operation0: CValuesRef<*>?): COpaquePointer? = memScoped { HcsGetProcessFromOperation(operation0?.getPointer(this)) }

fun HcsGetOperationType(operation0: CPointer<*>?): Int = proc(procs, 9, "computecore.dll", "HcsGetOperationType").toCPointer<CFunction<(Long) -> Int>>()!!(address(operation0))

fun HcsGetOperationType(operation0: CValuesRef<*>?): Int = memScoped { HcsGetOperationType(operation0?.getPointer(this)) }

fun HcsGetOperationId(operation0: CPointer<*>?): ULong = proc(procs, 10, "computecore.dll", "HcsGetOperationId").toCPointer<CFunction<(Long) -> Long>>()!!(address(operation0)).toULong()

fun HcsGetOperationId(operation0: CValuesRef<*>?): ULong = memScoped { HcsGetOperationId(operation0?.getPointer(this)) }

fun HcsGetOperationResult(operation0: CPointer<*>?, resultDocument: CPointer<*>?): Int = proc(procs, 11, "computecore.dll", "HcsGetOperationResult").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(operation0), address(resultDocument))

fun HcsGetOperationResult(operation0: CValuesRef<*>?, resultDocument: CValuesRef<*>?): Int = memScoped { HcsGetOperationResult(operation0?.getPointer(this), resultDocument?.getPointer(this)) }

fun HcsGetOperationResultAndProcessInfo(operation0: CPointer<*>?, processInformation: CPointer<*>?, resultDocument: CPointer<*>?): Int = proc(procs, 12, "computecore.dll", "HcsGetOperationResultAndProcessInfo").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(operation0), address(processInformation), address(resultDocument))

fun HcsGetOperationResultAndProcessInfo(operation0: CValuesRef<*>?, processInformation: CValuesRef<*>?, resultDocument: CValuesRef<*>?): Int = memScoped { HcsGetOperationResultAndProcessInfo(operation0?.getPointer(this), processInformation?.getPointer(this), resultDocument?.getPointer(this)) }

fun HcsAddResourceToOperation(operation0: CPointer<*>?, type: Int, uri: CPointer<*>?, handle: CPointer<*>?): Int = proc(procs, 13, "computecore.dll", "HcsAddResourceToOperation").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(operation0), type, address(uri), address(handle))

fun HcsAddResourceToOperation(operation0: CValuesRef<*>?, type: Int, uri: CValuesRef<*>?, handle: CValuesRef<*>?): Int = memScoped { HcsAddResourceToOperation(operation0?.getPointer(this), type, uri?.getPointer(this), handle?.getPointer(this)) }

fun HcsGetProcessorCompatibilityFromSavedState(RuntimeFileName: CPointer<*>?, ProcessorFeaturesString: CPointer<*>?): Int = proc(procs, 14, "computecore.dll", "HcsGetProcessorCompatibilityFromSavedState").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(RuntimeFileName), address(ProcessorFeaturesString))

fun HcsGetProcessorCompatibilityFromSavedState(RuntimeFileName: CValuesRef<*>?, ProcessorFeaturesString: CValuesRef<*>?): Int = memScoped { HcsGetProcessorCompatibilityFromSavedState(RuntimeFileName?.getPointer(this), ProcessorFeaturesString?.getPointer(this)) }

fun HcsWaitForOperationResult(operation0: CPointer<*>?, timeoutMs: UInt, resultDocument: CPointer<*>?): Int = proc(procs, 15, "computecore.dll", "HcsWaitForOperationResult").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(operation0), timeoutMs.toInt(), address(resultDocument))

fun HcsWaitForOperationResult(operation0: CValuesRef<*>?, timeoutMs: UInt, resultDocument: CValuesRef<*>?): Int = memScoped { HcsWaitForOperationResult(operation0?.getPointer(this), timeoutMs, resultDocument?.getPointer(this)) }

fun HcsWaitForOperationResultAndProcessInfo(operation0: CPointer<*>?, timeoutMs: UInt, processInformation: CPointer<*>?, resultDocument: CPointer<*>?): Int = proc(procs, 16, "computecore.dll", "HcsWaitForOperationResultAndProcessInfo").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(operation0), timeoutMs.toInt(), address(processInformation), address(resultDocument))

fun HcsWaitForOperationResultAndProcessInfo(operation0: CValuesRef<*>?, timeoutMs: UInt, processInformation: CValuesRef<*>?, resultDocument: CValuesRef<*>?): Int = memScoped { HcsWaitForOperationResultAndProcessInfo(operation0?.getPointer(this), timeoutMs, processInformation?.getPointer(this), resultDocument?.getPointer(this)) }

fun HcsSetOperationCallback(operation0: CPointer<*>?, context: CPointer<*>?, callback: CPointer<*>?): Int = proc(procs, 17, "computecore.dll", "HcsSetOperationCallback").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(operation0), address(context), address(callback))

fun HcsSetOperationCallback(operation0: CValuesRef<*>?, context: CValuesRef<*>?, callback: CValuesRef<*>?): Int = memScoped { HcsSetOperationCallback(operation0?.getPointer(this), context?.getPointer(this), callback?.getPointer(this)) }

fun HcsCancelOperation(operation0: CPointer<*>?): Int = proc(procs, 18, "computecore.dll", "HcsCancelOperation").toCPointer<CFunction<(Long) -> Int>>()!!(address(operation0))

fun HcsCancelOperation(operation0: CValuesRef<*>?): Int = memScoped { HcsCancelOperation(operation0?.getPointer(this)) }

fun HcsGetOperationProperties(operation0: CPointer<*>?, options: CPointer<*>?, resultDocument: CPointer<*>?): Int = proc(procs, 19, "computecore.dll", "HcsGetOperationProperties").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(operation0), address(options), address(resultDocument))

fun HcsGetOperationProperties(operation0: CValuesRef<*>?, options: CValuesRef<*>?, resultDocument: CValuesRef<*>?): Int = memScoped { HcsGetOperationProperties(operation0?.getPointer(this), options?.getPointer(this), resultDocument?.getPointer(this)) }

fun HcsCreateComputeSystem(id: CPointer<*>?, configuration: CPointer<*>?, operation0: CPointer<*>?, securityDescriptor: CPointer<*>?, computeSystem: CPointer<*>?): Int = proc(procs, 20, "computecore.dll", "HcsCreateComputeSystem").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(id), address(configuration), address(operation0), address(securityDescriptor), address(computeSystem))

fun HcsCreateComputeSystem(id: CValuesRef<*>?, configuration: CValuesRef<*>?, operation0: CValuesRef<*>?, securityDescriptor: CValuesRef<*>?, computeSystem: CValuesRef<*>?): Int = memScoped { HcsCreateComputeSystem(id?.getPointer(this), configuration?.getPointer(this), operation0?.getPointer(this), securityDescriptor?.getPointer(this), computeSystem?.getPointer(this)) }

fun HcsCreateComputeSystemInNamespace(idNamespace: CPointer<*>?, id: CPointer<*>?, configuration: CPointer<*>?, operation0: CPointer<*>?, options: CPointer<*>?, computeSystem: CPointer<*>?): Int = proc(procs, 21, "computecore.dll", "HcsCreateComputeSystemInNamespace").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(idNamespace), address(id), address(configuration), address(operation0), address(options), address(computeSystem))

fun HcsCreateComputeSystemInNamespace(idNamespace: CValuesRef<*>?, id: CValuesRef<*>?, configuration: CValuesRef<*>?, operation0: CValuesRef<*>?, options: CValuesRef<*>?, computeSystem: CValuesRef<*>?): Int = memScoped { HcsCreateComputeSystemInNamespace(idNamespace?.getPointer(this), id?.getPointer(this), configuration?.getPointer(this), operation0?.getPointer(this), options?.getPointer(this), computeSystem?.getPointer(this)) }

fun HcsOpenComputeSystem(id: CPointer<*>?, requestedAccess: UInt, computeSystem: CPointer<*>?): Int = proc(procs, 22, "computecore.dll", "HcsOpenComputeSystem").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(id), requestedAccess.toInt(), address(computeSystem))

fun HcsOpenComputeSystem(id: CValuesRef<*>?, requestedAccess: UInt, computeSystem: CValuesRef<*>?): Int = memScoped { HcsOpenComputeSystem(id?.getPointer(this), requestedAccess, computeSystem?.getPointer(this)) }

fun HcsOpenComputeSystemInNamespace(idNamespace: CPointer<*>?, id: CPointer<*>?, requestedAccess: UInt, computeSystem: CPointer<*>?): Int = proc(procs, 23, "computecore.dll", "HcsOpenComputeSystemInNamespace").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(idNamespace), address(id), requestedAccess.toInt(), address(computeSystem))

fun HcsOpenComputeSystemInNamespace(idNamespace: CValuesRef<*>?, id: CValuesRef<*>?, requestedAccess: UInt, computeSystem: CValuesRef<*>?): Int = memScoped { HcsOpenComputeSystemInNamespace(idNamespace?.getPointer(this), id?.getPointer(this), requestedAccess, computeSystem?.getPointer(this)) }

fun HcsCloseComputeSystem(computeSystem: CPointer<*>?): Unit = proc(procs, 24, "computecore.dll", "HcsCloseComputeSystem").toCPointer<CFunction<(Long) -> Unit>>()!!(address(computeSystem))

fun HcsCloseComputeSystem(computeSystem: CValuesRef<*>?): Unit = memScoped { HcsCloseComputeSystem(computeSystem?.getPointer(this)) }

fun HcsStartComputeSystem(computeSystem: CPointer<*>?, operation0: CPointer<*>?, options: CPointer<*>?): Int = proc(procs, 25, "computecore.dll", "HcsStartComputeSystem").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(computeSystem), address(operation0), address(options))

fun HcsStartComputeSystem(computeSystem: CValuesRef<*>?, operation0: CValuesRef<*>?, options: CValuesRef<*>?): Int = memScoped { HcsStartComputeSystem(computeSystem?.getPointer(this), operation0?.getPointer(this), options?.getPointer(this)) }

fun HcsShutDownComputeSystem(computeSystem: CPointer<*>?, operation0: CPointer<*>?, options: CPointer<*>?): Int = proc(procs, 26, "computecore.dll", "HcsShutDownComputeSystem").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(computeSystem), address(operation0), address(options))

fun HcsShutDownComputeSystem(computeSystem: CValuesRef<*>?, operation0: CValuesRef<*>?, options: CValuesRef<*>?): Int = memScoped { HcsShutDownComputeSystem(computeSystem?.getPointer(this), operation0?.getPointer(this), options?.getPointer(this)) }

fun HcsTerminateComputeSystem(computeSystem: CPointer<*>?, operation0: CPointer<*>?, options: CPointer<*>?): Int = proc(procs, 27, "computecore.dll", "HcsTerminateComputeSystem").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(computeSystem), address(operation0), address(options))

fun HcsTerminateComputeSystem(computeSystem: CValuesRef<*>?, operation0: CValuesRef<*>?, options: CValuesRef<*>?): Int = memScoped { HcsTerminateComputeSystem(computeSystem?.getPointer(this), operation0?.getPointer(this), options?.getPointer(this)) }

fun HcsCrashComputeSystem(computeSystem: CPointer<*>?, operation0: CPointer<*>?, options: CPointer<*>?): Int = proc(procs, 28, "computecore.dll", "HcsCrashComputeSystem").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(computeSystem), address(operation0), address(options))

fun HcsCrashComputeSystem(computeSystem: CValuesRef<*>?, operation0: CValuesRef<*>?, options: CValuesRef<*>?): Int = memScoped { HcsCrashComputeSystem(computeSystem?.getPointer(this), operation0?.getPointer(this), options?.getPointer(this)) }

fun HcsPauseComputeSystem(computeSystem: CPointer<*>?, operation0: CPointer<*>?, options: CPointer<*>?): Int = proc(procs, 29, "computecore.dll", "HcsPauseComputeSystem").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(computeSystem), address(operation0), address(options))

fun HcsPauseComputeSystem(computeSystem: CValuesRef<*>?, operation0: CValuesRef<*>?, options: CValuesRef<*>?): Int = memScoped { HcsPauseComputeSystem(computeSystem?.getPointer(this), operation0?.getPointer(this), options?.getPointer(this)) }

fun HcsResumeComputeSystem(computeSystem: CPointer<*>?, operation0: CPointer<*>?, options: CPointer<*>?): Int = proc(procs, 30, "computecore.dll", "HcsResumeComputeSystem").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(computeSystem), address(operation0), address(options))

fun HcsResumeComputeSystem(computeSystem: CValuesRef<*>?, operation0: CValuesRef<*>?, options: CValuesRef<*>?): Int = memScoped { HcsResumeComputeSystem(computeSystem?.getPointer(this), operation0?.getPointer(this), options?.getPointer(this)) }

fun HcsSaveComputeSystem(computeSystem: CPointer<*>?, operation0: CPointer<*>?, options: CPointer<*>?): Int = proc(procs, 31, "computecore.dll", "HcsSaveComputeSystem").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(computeSystem), address(operation0), address(options))

fun HcsSaveComputeSystem(computeSystem: CValuesRef<*>?, operation0: CValuesRef<*>?, options: CValuesRef<*>?): Int = memScoped { HcsSaveComputeSystem(computeSystem?.getPointer(this), operation0?.getPointer(this), options?.getPointer(this)) }

fun HcsGetComputeSystemProperties(computeSystem: CPointer<*>?, operation0: CPointer<*>?, propertyQuery: CPointer<*>?): Int = proc(procs, 32, "computecore.dll", "HcsGetComputeSystemProperties").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(computeSystem), address(operation0), address(propertyQuery))

fun HcsGetComputeSystemProperties(computeSystem: CValuesRef<*>?, operation0: CValuesRef<*>?, propertyQuery: CValuesRef<*>?): Int = memScoped { HcsGetComputeSystemProperties(computeSystem?.getPointer(this), operation0?.getPointer(this), propertyQuery?.getPointer(this)) }

fun HcsModifyComputeSystem(computeSystem: CPointer<*>?, operation0: CPointer<*>?, configuration: CPointer<*>?, identity: CPointer<*>?): Int = proc(procs, 33, "computecore.dll", "HcsModifyComputeSystem").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(computeSystem), address(operation0), address(configuration), address(identity))

fun HcsModifyComputeSystem(computeSystem: CValuesRef<*>?, operation0: CValuesRef<*>?, configuration: CValuesRef<*>?, identity: CValuesRef<*>?): Int = memScoped { HcsModifyComputeSystem(computeSystem?.getPointer(this), operation0?.getPointer(this), configuration?.getPointer(this), identity?.getPointer(this)) }

fun HcsWaitForComputeSystemExit(computeSystem: CPointer<*>?, timeoutMs: UInt, result: CPointer<*>?): Int = proc(procs, 34, "computecore.dll", "HcsWaitForComputeSystemExit").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(computeSystem), timeoutMs.toInt(), address(result))

fun HcsWaitForComputeSystemExit(computeSystem: CValuesRef<*>?, timeoutMs: UInt, result: CValuesRef<*>?): Int = memScoped { HcsWaitForComputeSystemExit(computeSystem?.getPointer(this), timeoutMs, result?.getPointer(this)) }

fun HcsSetComputeSystemCallback(computeSystem: CPointer<*>?, callbackOptions: Int, context: CPointer<*>?, callback: CPointer<*>?): Int = proc(procs, 35, "computecore.dll", "HcsSetComputeSystemCallback").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(computeSystem), callbackOptions, address(context), address(callback))

fun HcsSetComputeSystemCallback(computeSystem: CValuesRef<*>?, callbackOptions: Int, context: CValuesRef<*>?, callback: CValuesRef<*>?): Int = memScoped { HcsSetComputeSystemCallback(computeSystem?.getPointer(this), callbackOptions, context?.getPointer(this), callback?.getPointer(this)) }

fun HcsInitializeLiveMigrationOnSource(computeSystem: CPointer<*>?, operation0: CPointer<*>?, options: CPointer<*>?): Int = proc(procs, 36, "computecore.dll", "HcsInitializeLiveMigrationOnSource").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(computeSystem), address(operation0), address(options))

fun HcsInitializeLiveMigrationOnSource(computeSystem: CValuesRef<*>?, operation0: CValuesRef<*>?, options: CValuesRef<*>?): Int = memScoped { HcsInitializeLiveMigrationOnSource(computeSystem?.getPointer(this), operation0?.getPointer(this), options?.getPointer(this)) }

fun HcsStartLiveMigrationOnSource(computeSystem: CPointer<*>?, operation0: CPointer<*>?, options: CPointer<*>?): Int = proc(procs, 37, "computecore.dll", "HcsStartLiveMigrationOnSource").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(computeSystem), address(operation0), address(options))

fun HcsStartLiveMigrationOnSource(computeSystem: CValuesRef<*>?, operation0: CValuesRef<*>?, options: CValuesRef<*>?): Int = memScoped { HcsStartLiveMigrationOnSource(computeSystem?.getPointer(this), operation0?.getPointer(this), options?.getPointer(this)) }

fun HcsStartLiveMigrationTransfer(computeSystem: CPointer<*>?, operation0: CPointer<*>?, options: CPointer<*>?): Int = proc(procs, 38, "computecore.dll", "HcsStartLiveMigrationTransfer").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(computeSystem), address(operation0), address(options))

fun HcsStartLiveMigrationTransfer(computeSystem: CValuesRef<*>?, operation0: CValuesRef<*>?, options: CValuesRef<*>?): Int = memScoped { HcsStartLiveMigrationTransfer(computeSystem?.getPointer(this), operation0?.getPointer(this), options?.getPointer(this)) }

fun HcsFinalizeLiveMigration(computeSystem: CPointer<*>?, operation0: CPointer<*>?, options: CPointer<*>?): Int = proc(procs, 39, "computecore.dll", "HcsFinalizeLiveMigration").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(computeSystem), address(operation0), address(options))

fun HcsFinalizeLiveMigration(computeSystem: CValuesRef<*>?, operation0: CValuesRef<*>?, options: CValuesRef<*>?): Int = memScoped { HcsFinalizeLiveMigration(computeSystem?.getPointer(this), operation0?.getPointer(this), options?.getPointer(this)) }

fun HcsCreateProcess(computeSystem: CPointer<*>?, processParameters: CPointer<*>?, operation0: CPointer<*>?, securityDescriptor: CPointer<*>?, process: CPointer<*>?): Int = proc(procs, 40, "computecore.dll", "HcsCreateProcess").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(computeSystem), address(processParameters), address(operation0), address(securityDescriptor), address(process))

fun HcsCreateProcess(computeSystem: CValuesRef<*>?, processParameters: CValuesRef<*>?, operation0: CValuesRef<*>?, securityDescriptor: CValuesRef<*>?, process: CValuesRef<*>?): Int = memScoped { HcsCreateProcess(computeSystem?.getPointer(this), processParameters?.getPointer(this), operation0?.getPointer(this), securityDescriptor?.getPointer(this), process?.getPointer(this)) }

fun HcsOpenProcess(computeSystem: CPointer<*>?, processId: UInt, requestedAccess: UInt, process: CPointer<*>?): Int = proc(procs, 41, "computecore.dll", "HcsOpenProcess").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(computeSystem), processId.toInt(), requestedAccess.toInt(), address(process))

fun HcsOpenProcess(computeSystem: CValuesRef<*>?, processId: UInt, requestedAccess: UInt, process: CValuesRef<*>?): Int = memScoped { HcsOpenProcess(computeSystem?.getPointer(this), processId, requestedAccess, process?.getPointer(this)) }

fun HcsCloseProcess(process: CPointer<*>?): Unit = proc(procs, 42, "computecore.dll", "HcsCloseProcess").toCPointer<CFunction<(Long) -> Unit>>()!!(address(process))

fun HcsCloseProcess(process: CValuesRef<*>?): Unit = memScoped { HcsCloseProcess(process?.getPointer(this)) }

fun HcsTerminateProcess(process: CPointer<*>?, operation0: CPointer<*>?, options: CPointer<*>?): Int = proc(procs, 43, "computecore.dll", "HcsTerminateProcess").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(process), address(operation0), address(options))

fun HcsTerminateProcess(process: CValuesRef<*>?, operation0: CValuesRef<*>?, options: CValuesRef<*>?): Int = memScoped { HcsTerminateProcess(process?.getPointer(this), operation0?.getPointer(this), options?.getPointer(this)) }

fun HcsSignalProcess(process: CPointer<*>?, operation0: CPointer<*>?, options: CPointer<*>?): Int = proc(procs, 44, "computecore.dll", "HcsSignalProcess").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(process), address(operation0), address(options))

fun HcsSignalProcess(process: CValuesRef<*>?, operation0: CValuesRef<*>?, options: CValuesRef<*>?): Int = memScoped { HcsSignalProcess(process?.getPointer(this), operation0?.getPointer(this), options?.getPointer(this)) }

fun HcsGetProcessInfo(process: CPointer<*>?, operation0: CPointer<*>?): Int = proc(procs, 45, "computecore.dll", "HcsGetProcessInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(process), address(operation0))

fun HcsGetProcessInfo(process: CValuesRef<*>?, operation0: CValuesRef<*>?): Int = memScoped { HcsGetProcessInfo(process?.getPointer(this), operation0?.getPointer(this)) }

fun HcsGetProcessProperties(process: CPointer<*>?, operation0: CPointer<*>?, propertyQuery: CPointer<*>?): Int = proc(procs, 46, "computecore.dll", "HcsGetProcessProperties").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(process), address(operation0), address(propertyQuery))

fun HcsGetProcessProperties(process: CValuesRef<*>?, operation0: CValuesRef<*>?, propertyQuery: CValuesRef<*>?): Int = memScoped { HcsGetProcessProperties(process?.getPointer(this), operation0?.getPointer(this), propertyQuery?.getPointer(this)) }

fun HcsModifyProcess(process: CPointer<*>?, operation0: CPointer<*>?, settings: CPointer<*>?): Int = proc(procs, 47, "computecore.dll", "HcsModifyProcess").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(process), address(operation0), address(settings))

fun HcsModifyProcess(process: CValuesRef<*>?, operation0: CValuesRef<*>?, settings: CValuesRef<*>?): Int = memScoped { HcsModifyProcess(process?.getPointer(this), operation0?.getPointer(this), settings?.getPointer(this)) }

fun HcsSetProcessCallback(process: CPointer<*>?, callbackOptions: Int, context: CPointer<*>?, callback: CPointer<*>?): Int = proc(procs, 48, "computecore.dll", "HcsSetProcessCallback").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(process), callbackOptions, address(context), address(callback))

fun HcsSetProcessCallback(process: CValuesRef<*>?, callbackOptions: Int, context: CValuesRef<*>?, callback: CValuesRef<*>?): Int = memScoped { HcsSetProcessCallback(process?.getPointer(this), callbackOptions, context?.getPointer(this), callback?.getPointer(this)) }

fun HcsWaitForProcessExit(computeSystem: CPointer<*>?, timeoutMs: UInt, result: CPointer<*>?): Int = proc(procs, 49, "computecore.dll", "HcsWaitForProcessExit").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(computeSystem), timeoutMs.toInt(), address(result))

fun HcsWaitForProcessExit(computeSystem: CValuesRef<*>?, timeoutMs: UInt, result: CValuesRef<*>?): Int = memScoped { HcsWaitForProcessExit(computeSystem?.getPointer(this), timeoutMs, result?.getPointer(this)) }

fun HcsGetServiceProperties(propertyQuery: CPointer<*>?, result: CPointer<*>?): Int = proc(procs, 50, "computecore.dll", "HcsGetServiceProperties").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(propertyQuery), address(result))

fun HcsGetServiceProperties(propertyQuery: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { HcsGetServiceProperties(propertyQuery?.getPointer(this), result?.getPointer(this)) }

fun HcsModifyServiceSettings(settings: CPointer<*>?, result: CPointer<*>?): Int = proc(procs, 51, "computecore.dll", "HcsModifyServiceSettings").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(settings), address(result))

fun HcsModifyServiceSettings(settings: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { HcsModifyServiceSettings(settings?.getPointer(this), result?.getPointer(this)) }

fun HcsSubmitWerReport(settings: CPointer<*>?): Int = proc(procs, 52, "computecore.dll", "HcsSubmitWerReport").toCPointer<CFunction<(Long) -> Int>>()!!(address(settings))

fun HcsSubmitWerReport(settings: CValuesRef<*>?): Int = memScoped { HcsSubmitWerReport(settings?.getPointer(this)) }

fun HcsCreateEmptyGuestStateFile(guestStateFilePath: CPointer<*>?): Int = proc(procs, 53, "computecore.dll", "HcsCreateEmptyGuestStateFile").toCPointer<CFunction<(Long) -> Int>>()!!(address(guestStateFilePath))

fun HcsCreateEmptyGuestStateFile(guestStateFilePath: CValuesRef<*>?): Int = memScoped { HcsCreateEmptyGuestStateFile(guestStateFilePath?.getPointer(this)) }

fun HcsCreateEmptyRuntimeStateFile(runtimeStateFilePath: CPointer<*>?): Int = proc(procs, 54, "computecore.dll", "HcsCreateEmptyRuntimeStateFile").toCPointer<CFunction<(Long) -> Int>>()!!(address(runtimeStateFilePath))

fun HcsCreateEmptyRuntimeStateFile(runtimeStateFilePath: CValuesRef<*>?): Int = memScoped { HcsCreateEmptyRuntimeStateFile(runtimeStateFilePath?.getPointer(this)) }

fun HcsGrantVmAccess(vmId: CPointer<*>?, filePath: CPointer<*>?): Int = proc(procs, 55, "computecore.dll", "HcsGrantVmAccess").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(vmId), address(filePath))

fun HcsGrantVmAccess(vmId: CValuesRef<*>?, filePath: CValuesRef<*>?): Int = memScoped { HcsGrantVmAccess(vmId?.getPointer(this), filePath?.getPointer(this)) }

fun HcsRevokeVmAccess(vmId: CPointer<*>?, filePath: CPointer<*>?): Int = proc(procs, 56, "computecore.dll", "HcsRevokeVmAccess").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(vmId), address(filePath))

fun HcsRevokeVmAccess(vmId: CValuesRef<*>?, filePath: CValuesRef<*>?): Int = memScoped { HcsRevokeVmAccess(vmId?.getPointer(this), filePath?.getPointer(this)) }

fun HcsGrantVmGroupAccess(filePath: CPointer<*>?): Int = proc(procs, 57, "computecore.dll", "HcsGrantVmGroupAccess").toCPointer<CFunction<(Long) -> Int>>()!!(address(filePath))

fun HcsGrantVmGroupAccess(filePath: CValuesRef<*>?): Int = memScoped { HcsGrantVmGroupAccess(filePath?.getPointer(this)) }

fun HcsRevokeVmGroupAccess(filePath: CPointer<*>?): Int = proc(procs, 58, "computecore.dll", "HcsRevokeVmGroupAccess").toCPointer<CFunction<(Long) -> Int>>()!!(address(filePath))

fun HcsRevokeVmGroupAccess(filePath: CValuesRef<*>?): Int = memScoped { HcsRevokeVmGroupAccess(filePath?.getPointer(this)) }

fun HcsImportLayer(layerPath: CPointer<*>?, sourceFolderPath: CPointer<*>?, layerData: CPointer<*>?): Int = proc(procs, 59, "computestorage.dll", "HcsImportLayer").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(layerPath), address(sourceFolderPath), address(layerData))

fun HcsImportLayer(layerPath: CValuesRef<*>?, sourceFolderPath: CValuesRef<*>?, layerData: CValuesRef<*>?): Int = memScoped { HcsImportLayer(layerPath?.getPointer(this), sourceFolderPath?.getPointer(this), layerData?.getPointer(this)) }

fun HcsExportLayer(layerPath: CPointer<*>?, exportFolderPath: CPointer<*>?, layerData: CPointer<*>?, options: CPointer<*>?): Int = proc(procs, 60, "computestorage.dll", "HcsExportLayer").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(layerPath), address(exportFolderPath), address(layerData), address(options))

fun HcsExportLayer(layerPath: CValuesRef<*>?, exportFolderPath: CValuesRef<*>?, layerData: CValuesRef<*>?, options: CValuesRef<*>?): Int = memScoped { HcsExportLayer(layerPath?.getPointer(this), exportFolderPath?.getPointer(this), layerData?.getPointer(this), options?.getPointer(this)) }

fun HcsExportLegacyWritableLayer(writableLayerMountPath: CPointer<*>?, writableLayerFolderPath: CPointer<*>?, exportFolderPath: CPointer<*>?, layerData: CPointer<*>?): Int = proc(procs, 61, "computestorage.dll", "HcsExportLegacyWritableLayer").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(writableLayerMountPath), address(writableLayerFolderPath), address(exportFolderPath), address(layerData))

fun HcsExportLegacyWritableLayer(writableLayerMountPath: CValuesRef<*>?, writableLayerFolderPath: CValuesRef<*>?, exportFolderPath: CValuesRef<*>?, layerData: CValuesRef<*>?): Int = memScoped { HcsExportLegacyWritableLayer(writableLayerMountPath?.getPointer(this), writableLayerFolderPath?.getPointer(this), exportFolderPath?.getPointer(this), layerData?.getPointer(this)) }

fun HcsDestroyLayer(layerPath: CPointer<*>?): Int = proc(procs, 62, "computestorage.dll", "HcsDestroyLayer").toCPointer<CFunction<(Long) -> Int>>()!!(address(layerPath))

fun HcsDestroyLayer(layerPath: CValuesRef<*>?): Int = memScoped { HcsDestroyLayer(layerPath?.getPointer(this)) }

fun HcsSetupBaseOSLayer(layerPath: CPointer<*>?, vhdHandle: CPointer<*>?, options: CPointer<*>?): Int = proc(procs, 63, "computestorage.dll", "HcsSetupBaseOSLayer").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(layerPath), address(vhdHandle), address(options))

fun HcsSetupBaseOSLayer(layerPath: CValuesRef<*>?, vhdHandle: CValuesRef<*>?, options: CValuesRef<*>?): Int = memScoped { HcsSetupBaseOSLayer(layerPath?.getPointer(this), vhdHandle?.getPointer(this), options?.getPointer(this)) }

fun HcsInitializeWritableLayer(writableLayerPath: CPointer<*>?, layerData: CPointer<*>?, options: CPointer<*>?): Int = proc(procs, 64, "computestorage.dll", "HcsInitializeWritableLayer").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(writableLayerPath), address(layerData), address(options))

fun HcsInitializeWritableLayer(writableLayerPath: CValuesRef<*>?, layerData: CValuesRef<*>?, options: CValuesRef<*>?): Int = memScoped { HcsInitializeWritableLayer(writableLayerPath?.getPointer(this), layerData?.getPointer(this), options?.getPointer(this)) }

fun HcsInitializeLegacyWritableLayer(writableLayerMountPath: CPointer<*>?, writableLayerFolderPath: CPointer<*>?, layerData: CPointer<*>?, options: CPointer<*>?): Int = proc(procs, 65, "computestorage.dll", "HcsInitializeLegacyWritableLayer").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(writableLayerMountPath), address(writableLayerFolderPath), address(layerData), address(options))

fun HcsInitializeLegacyWritableLayer(writableLayerMountPath: CValuesRef<*>?, writableLayerFolderPath: CValuesRef<*>?, layerData: CValuesRef<*>?, options: CValuesRef<*>?): Int = memScoped { HcsInitializeLegacyWritableLayer(writableLayerMountPath?.getPointer(this), writableLayerFolderPath?.getPointer(this), layerData?.getPointer(this), options?.getPointer(this)) }

fun HcsAttachLayerStorageFilter(layerPath: CPointer<*>?, layerData: CPointer<*>?): Int = proc(procs, 66, "computestorage.dll", "HcsAttachLayerStorageFilter").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(layerPath), address(layerData))

fun HcsAttachLayerStorageFilter(layerPath: CValuesRef<*>?, layerData: CValuesRef<*>?): Int = memScoped { HcsAttachLayerStorageFilter(layerPath?.getPointer(this), layerData?.getPointer(this)) }

fun HcsDetachLayerStorageFilter(layerPath: CPointer<*>?): Int = proc(procs, 67, "computestorage.dll", "HcsDetachLayerStorageFilter").toCPointer<CFunction<(Long) -> Int>>()!!(address(layerPath))

fun HcsDetachLayerStorageFilter(layerPath: CValuesRef<*>?): Int = memScoped { HcsDetachLayerStorageFilter(layerPath?.getPointer(this)) }

fun HcsFormatWritableLayerVhd(vhdHandle: CPointer<*>?): Int = proc(procs, 68, "computestorage.dll", "HcsFormatWritableLayerVhd").toCPointer<CFunction<(Long) -> Int>>()!!(address(vhdHandle))

fun HcsFormatWritableLayerVhd(vhdHandle: CValuesRef<*>?): Int = memScoped { HcsFormatWritableLayerVhd(vhdHandle?.getPointer(this)) }

fun HcsGetLayerVhdMountPath(vhdHandle: CPointer<*>?, mountPath: CPointer<*>?): Int = proc(procs, 69, "computestorage.dll", "HcsGetLayerVhdMountPath").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(vhdHandle), address(mountPath))

fun HcsGetLayerVhdMountPath(vhdHandle: CValuesRef<*>?, mountPath: CValuesRef<*>?): Int = memScoped { HcsGetLayerVhdMountPath(vhdHandle?.getPointer(this), mountPath?.getPointer(this)) }

fun HcsSetupBaseOSVolume(layerPath: CPointer<*>?, volumePath: CPointer<*>?, options: CPointer<*>?): Int = proc(procs, 70, "computestorage.dll", "HcsSetupBaseOSVolume").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(layerPath), address(volumePath), address(options))

fun HcsSetupBaseOSVolume(layerPath: CValuesRef<*>?, volumePath: CValuesRef<*>?, options: CValuesRef<*>?): Int = memScoped { HcsSetupBaseOSVolume(layerPath?.getPointer(this), volumePath?.getPointer(this), options?.getPointer(this)) }

fun HcsAttachOverlayFilter(VolumeMountPoint: CPointer<*>?, LayerData: CPointer<*>?): Int = proc(procs, 71, "computestorage.dll", "HcsAttachOverlayFilter").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(VolumeMountPoint), address(LayerData))

fun HcsAttachOverlayFilter(VolumeMountPoint: CValuesRef<*>?, LayerData: CValuesRef<*>?): Int = memScoped { HcsAttachOverlayFilter(VolumeMountPoint?.getPointer(this), LayerData?.getPointer(this)) }

fun HcsDetachOverlayFilter(VolumeMountPoint: CPointer<*>?, LayerData: CPointer<*>?): Int = proc(procs, 72, "computestorage.dll", "HcsDetachOverlayFilter").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(VolumeMountPoint), address(LayerData))

fun HcsDetachOverlayFilter(VolumeMountPoint: CValuesRef<*>?, LayerData: CValuesRef<*>?): Int = memScoped { HcsDetachOverlayFilter(VolumeMountPoint?.getPointer(this), LayerData?.getPointer(this)) }

typealias HCS_CREATE_OPTIONS = Int

const val HcsCreateOptions_1: Int = 65536

class HCS_CREATE_OPTIONS_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var Version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var UserToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var SecurityDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var CallbackOptions: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var CallbackContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Callback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class HCS_EVENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var EventData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Operation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias HCS_EVENT_OPTIONS = Int

const val HcsEventOptionNone: Int = 0

const val HcsEventOptionEnableOperationCallbacks: Int = 1

const val HcsEventOptionEnableVmLifecycle: Int = 2

const val HcsEventOptionEnableLiveMigrationEvents: Int = 4

typealias HCS_EVENT_TYPE = Int

const val HcsEventInvalid: Int = 0

const val HcsEventSystemExited: Int = 1

const val HcsEventSystemCrashInitiated: Int = 2

const val HcsEventSystemCrashReport: Int = 3

const val HcsEventSystemRdpEnhancedModeStateChanged: Int = 4

const val HcsEventSystemSiloJobCreated: Int = 5

const val HcsEventSystemGuestConnectionClosed: Int = 6

const val HcsEventProcessExited: Int = 65536

const val HcsEventOperationCallback: Int = 16777216

const val HcsEventServiceDisconnect: Int = 33554432

const val HcsEventGroupVmLifecycle: Int = -2147483646

const val HcsEventGroupLiveMigration: Int = -2147483645

const val HcsEventGroupOperationInfo: Int = -1073741823

typealias HCS_NOTIFICATIONS = Int

const val HcsNotificationInvalid: Int = 0

const val HcsNotificationSystemExited: Int = 1

const val HcsNotificationSystemCreateCompleted: Int = 2

const val HcsNotificationSystemStartCompleted: Int = 3

const val HcsNotificationSystemPauseCompleted: Int = 4

const val HcsNotificationSystemResumeCompleted: Int = 5

const val HcsNotificationSystemCrashReport: Int = 6

const val HcsNotificationSystemSiloJobCreated: Int = 7

const val HcsNotificationSystemSaveCompleted: Int = 8

const val HcsNotificationSystemRdpEnhancedModeStateChanged: Int = 9

const val HcsNotificationSystemShutdownFailed: Int = 10

const val HcsNotificationSystemShutdownCompleted: Int = 10

const val HcsNotificationSystemGetPropertiesCompleted: Int = 11

const val HcsNotificationSystemModifyCompleted: Int = 12

const val HcsNotificationSystemCrashInitiated: Int = 13

const val HcsNotificationSystemGuestConnectionClosed: Int = 14

const val HcsNotificationSystemOperationCompletion: Int = 15

const val HcsNotificationSystemPassThru: Int = 16

const val HcsNotificationOperationProgressUpdate: Int = 256

const val HcsNotificationProcessExited: Int = 65536

const val HcsNotificationServiceDisconnect: Int = 16777216

const val HcsNotificationFlagsReserved: Int = -268435456

typealias HCS_NOTIFICATION_FLAGS = Int

const val HcsNotificationFlagSuccess: Int = 0

const val HcsNotificationFlagFailure: Int = -2147483648

typealias HCS_OPERATION = COpaquePointer?

typealias HCS_OPERATION_OPTIONS = Int

const val HcsOperationOptionNone: Int = 0

const val HcsOperationOptionProgressUpdate: Int = 1

const val HcsOperationOptionReserved1: Int = 2

typealias HCS_OPERATION_TYPE = Int

const val HcsOperationTypeNone: Int = -1

const val HcsOperationTypeEnumerate: Int = 0

const val HcsOperationTypeCreate: Int = 1

const val HcsOperationTypeStart: Int = 2

const val HcsOperationTypeShutdown: Int = 3

const val HcsOperationTypePause: Int = 4

const val HcsOperationTypeResume: Int = 5

const val HcsOperationTypeSave: Int = 6

const val HcsOperationTypeTerminate: Int = 7

const val HcsOperationTypeModify: Int = 8

const val HcsOperationTypeGetProperties: Int = 9

const val HcsOperationTypeCreateProcess: Int = 10

const val HcsOperationTypeSignalProcess: Int = 11

const val HcsOperationTypeGetProcessInfo: Int = 12

const val HcsOperationTypeGetProcessProperties: Int = 13

const val HcsOperationTypeModifyProcess: Int = 14

const val HcsOperationTypeCrash: Int = 15

const val HcsOperationTypeLiveMigration: Int = 19

const val HcsOperationTypeReserved1: Int = 16

const val HcsOperationTypeReserved2: Int = 17

const val HcsOperationTypeReserved3: Int = 18

typealias HCS_PROCESS = COpaquePointer?

class HCS_PROCESS_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var ProcessId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var StdInput: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var StdOutput: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var StdError: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias HCS_RESOURCE_TYPE = Int

const val HcsResourceTypeNone: Int = 0

const val HcsResourceTypeFile: Int = 1

const val HcsResourceTypeJob: Int = 2

const val HcsResourceTypeComObject: Int = 3

const val HcsResourceTypeSocket: Int = 4

const val HcsResourceTypeSection: Int = 5

typealias HCS_SYSTEM = COpaquePointer?

