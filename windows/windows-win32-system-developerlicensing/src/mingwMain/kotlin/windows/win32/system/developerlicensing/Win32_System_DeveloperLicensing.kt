@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.developerlicensing

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(3)

fun CheckDeveloperLicense(pExpiration: CPointer<*>?): Int = proc(procs, 0, "WSClient.dll", "CheckDeveloperLicense").toCPointer<CFunction<(Long) -> Int>>()!!(address(pExpiration))

fun CheckDeveloperLicense(pExpiration: CValuesRef<*>?): Int = memScoped { CheckDeveloperLicense(pExpiration?.getPointer(this)) }

fun AcquireDeveloperLicense(hwndParent: CPointer<*>?, pExpiration: CPointer<*>?): Int = proc(procs, 1, "WSClient.dll", "AcquireDeveloperLicense").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hwndParent), address(pExpiration))

fun AcquireDeveloperLicense(hwndParent: CValuesRef<*>?, pExpiration: CValuesRef<*>?): Int = memScoped { AcquireDeveloperLicense(hwndParent?.getPointer(this), pExpiration?.getPointer(this)) }

fun RemoveDeveloperLicense(hwndParent: CPointer<*>?): Int = proc(procs, 2, "WSClient.dll", "RemoveDeveloperLicense").toCPointer<CFunction<(Long) -> Int>>()!!(address(hwndParent))

fun RemoveDeveloperLicense(hwndParent: CValuesRef<*>?): Int = memScoped { RemoveDeveloperLicense(hwndParent?.getPointer(this)) }

