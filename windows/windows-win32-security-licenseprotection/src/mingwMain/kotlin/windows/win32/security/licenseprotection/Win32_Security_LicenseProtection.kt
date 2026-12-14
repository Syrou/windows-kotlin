@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.security.licenseprotection

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(2)

fun RegisterLicenseKeyWithExpiration(licenseKey: CPointer<*>?, validityInDays: UInt, status: CPointer<*>?): Int = proc(procs, 0, "licenseprotection.dll", "RegisterLicenseKeyWithExpiration").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(licenseKey), validityInDays.toInt(), address(status))

fun RegisterLicenseKeyWithExpiration(licenseKey: CValuesRef<*>?, validityInDays: UInt, status: CValuesRef<*>?): Int = memScoped { RegisterLicenseKeyWithExpiration(licenseKey?.getPointer(this), validityInDays, status?.getPointer(this)) }

fun ValidateLicenseKeyProtection(licenseKey: CPointer<*>?, notValidBefore: CPointer<*>?, notValidAfter: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 1, "licenseprotection.dll", "ValidateLicenseKeyProtection").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(licenseKey), address(notValidBefore), address(notValidAfter), address(status))

fun ValidateLicenseKeyProtection(licenseKey: CValuesRef<*>?, notValidBefore: CValuesRef<*>?, notValidAfter: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { ValidateLicenseKeyProtection(licenseKey?.getPointer(this), notValidBefore?.getPointer(this), notValidAfter?.getPointer(this), status?.getPointer(this)) }

typealias LicenseProtectionStatus = Int

const val Success: Int = 0

const val LicenseKeyNotFound: Int = 1

const val LicenseKeyUnprotected: Int = 2

const val LicenseKeyCorrupted: Int = 3

const val LicenseKeyAlreadyExists: Int = 4

