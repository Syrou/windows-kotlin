@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.subsystemforlinux

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(7)

fun WslIsDistributionRegistered(distributionName: CPointer<*>?): Int = proc(procs, 0, "Api-ms-win-wsl-api-l1-1-0.dll", "WslIsDistributionRegistered").toCPointer<CFunction<(Long) -> Int>>()!!(address(distributionName))

fun WslIsDistributionRegistered(distributionName: CValuesRef<*>?): Int = memScoped { WslIsDistributionRegistered(distributionName?.getPointer(this)) }

fun WslRegisterDistribution(distributionName: CPointer<*>?, tarGzFilename: CPointer<*>?): Int = proc(procs, 1, "Api-ms-win-wsl-api-l1-1-0.dll", "WslRegisterDistribution").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(distributionName), address(tarGzFilename))

fun WslRegisterDistribution(distributionName: CValuesRef<*>?, tarGzFilename: CValuesRef<*>?): Int = memScoped { WslRegisterDistribution(distributionName?.getPointer(this), tarGzFilename?.getPointer(this)) }

fun WslUnregisterDistribution(distributionName: CPointer<*>?): Int = proc(procs, 2, "Api-ms-win-wsl-api-l1-1-0.dll", "WslUnregisterDistribution").toCPointer<CFunction<(Long) -> Int>>()!!(address(distributionName))

fun WslUnregisterDistribution(distributionName: CValuesRef<*>?): Int = memScoped { WslUnregisterDistribution(distributionName?.getPointer(this)) }

fun WslConfigureDistribution(distributionName: CPointer<*>?, defaultUID: UInt, wslDistributionFlags: Int): Int = proc(procs, 3, "Api-ms-win-wsl-api-l1-1-0.dll", "WslConfigureDistribution").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(distributionName), defaultUID.toInt(), wslDistributionFlags)

fun WslConfigureDistribution(distributionName: CValuesRef<*>?, defaultUID: UInt, wslDistributionFlags: Int): Int = memScoped { WslConfigureDistribution(distributionName?.getPointer(this), defaultUID, wslDistributionFlags) }

fun WslGetDistributionConfiguration(distributionName: CPointer<*>?, distributionVersion: CPointer<*>?, defaultUID: CPointer<*>?, wslDistributionFlags: CPointer<*>?, defaultEnvironmentVariables: CPointer<*>?, defaultEnvironmentVariableCount: CPointer<*>?): Int = proc(procs, 4, "Api-ms-win-wsl-api-l1-1-0.dll", "WslGetDistributionConfiguration").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(distributionName), address(distributionVersion), address(defaultUID), address(wslDistributionFlags), address(defaultEnvironmentVariables), address(defaultEnvironmentVariableCount))

fun WslGetDistributionConfiguration(distributionName: CValuesRef<*>?, distributionVersion: CValuesRef<*>?, defaultUID: CValuesRef<*>?, wslDistributionFlags: CValuesRef<*>?, defaultEnvironmentVariables: CValuesRef<*>?, defaultEnvironmentVariableCount: CValuesRef<*>?): Int = memScoped { WslGetDistributionConfiguration(distributionName?.getPointer(this), distributionVersion?.getPointer(this), defaultUID?.getPointer(this), wslDistributionFlags?.getPointer(this), defaultEnvironmentVariables?.getPointer(this), defaultEnvironmentVariableCount?.getPointer(this)) }

fun WslLaunchInteractive(distributionName: CPointer<*>?, command: CPointer<*>?, useCurrentWorkingDirectory: Int, exitCode: CPointer<*>?): Int = proc(procs, 5, "Api-ms-win-wsl-api-l1-1-0.dll", "WslLaunchInteractive").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(distributionName), address(command), useCurrentWorkingDirectory, address(exitCode))

fun WslLaunchInteractive(distributionName: CValuesRef<*>?, command: CValuesRef<*>?, useCurrentWorkingDirectory: Int, exitCode: CValuesRef<*>?): Int = memScoped { WslLaunchInteractive(distributionName?.getPointer(this), command?.getPointer(this), useCurrentWorkingDirectory, exitCode?.getPointer(this)) }

fun WslLaunch(distributionName: CPointer<*>?, command: CPointer<*>?, useCurrentWorkingDirectory: Int, stdIn: CPointer<*>?, stdOut: CPointer<*>?, stdErr: CPointer<*>?, process: CPointer<*>?): Int = proc(procs, 6, "Api-ms-win-wsl-api-l1-1-0.dll", "WslLaunch").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(distributionName), address(command), useCurrentWorkingDirectory, address(stdIn), address(stdOut), address(stdErr), address(process))

fun WslLaunch(distributionName: CValuesRef<*>?, command: CValuesRef<*>?, useCurrentWorkingDirectory: Int, stdIn: CValuesRef<*>?, stdOut: CValuesRef<*>?, stdErr: CValuesRef<*>?, process: CValuesRef<*>?): Int = memScoped { WslLaunch(distributionName?.getPointer(this), command?.getPointer(this), useCurrentWorkingDirectory, stdIn?.getPointer(this), stdOut?.getPointer(this), stdErr?.getPointer(this), process?.getPointer(this)) }

typealias WSL_DISTRIBUTION_FLAGS = Int

const val WSL_DISTRIBUTION_FLAGS_NONE: Int = 0

const val WSL_DISTRIBUTION_FLAGS_ENABLE_INTEROP: Int = 1

const val WSL_DISTRIBUTION_FLAGS_APPEND_NT_PATH: Int = 2

const val WSL_DISTRIBUTION_FLAGS_ENABLE_DRIVE_MOUNTING: Int = 4

