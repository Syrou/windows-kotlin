@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.security.directoryservices

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(4)

const val DSSI_READ_ONLY: UInt = 0x1u

const val DSSI_NO_ACCESS_CHECK: UInt = 0x2u

const val DSSI_NO_EDIT_SACL: UInt = 0x4u

const val DSSI_NO_EDIT_OWNER: UInt = 0x8u

const val DSSI_IS_ROOT: UInt = 0x10u

const val DSSI_NO_FILTER: UInt = 0x20u

const val DSSI_NO_READONLY_MESSAGE: UInt = 0x40u

fun DSCreateISecurityInfoObject(pwszObjectPath: CPointer<*>?, pwszObjectClass: CPointer<*>?, dwFlags: UInt, ppSI: CPointer<*>?, pfnReadSD: CPointer<*>?, pfnWriteSD: CPointer<*>?, lpContext: Long): Int = proc(procs, 0, "DSSEC.dll", "DSCreateISecurityInfoObject").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(pwszObjectPath), address(pwszObjectClass), dwFlags.toInt(), address(ppSI), address(pfnReadSD), address(pfnWriteSD), lpContext)

fun DSCreateISecurityInfoObject(pwszObjectPath: CValuesRef<*>?, pwszObjectClass: CValuesRef<*>?, dwFlags: UInt, ppSI: CValuesRef<*>?, pfnReadSD: CValuesRef<*>?, pfnWriteSD: CValuesRef<*>?, lpContext: Long): Int = memScoped { DSCreateISecurityInfoObject(pwszObjectPath?.getPointer(this), pwszObjectClass?.getPointer(this), dwFlags, ppSI?.getPointer(this), pfnReadSD?.getPointer(this), pfnWriteSD?.getPointer(this), lpContext) }

fun DSCreateISecurityInfoObjectEx(pwszObjectPath: CPointer<*>?, pwszObjectClass: CPointer<*>?, pwszServer: CPointer<*>?, pwszUserName: CPointer<*>?, pwszPassword: CPointer<*>?, dwFlags: UInt, ppSI: CPointer<*>?, pfnReadSD: CPointer<*>?, pfnWriteSD: CPointer<*>?, lpContext: Long): Int = proc(procs, 1, "DSSEC.dll", "DSCreateISecurityInfoObjectEx").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(pwszObjectPath), address(pwszObjectClass), address(pwszServer), address(pwszUserName), address(pwszPassword), dwFlags.toInt(), address(ppSI), address(pfnReadSD), address(pfnWriteSD), lpContext)

fun DSCreateISecurityInfoObjectEx(pwszObjectPath: CValuesRef<*>?, pwszObjectClass: CValuesRef<*>?, pwszServer: CValuesRef<*>?, pwszUserName: CValuesRef<*>?, pwszPassword: CValuesRef<*>?, dwFlags: UInt, ppSI: CValuesRef<*>?, pfnReadSD: CValuesRef<*>?, pfnWriteSD: CValuesRef<*>?, lpContext: Long): Int = memScoped { DSCreateISecurityInfoObjectEx(pwszObjectPath?.getPointer(this), pwszObjectClass?.getPointer(this), pwszServer?.getPointer(this), pwszUserName?.getPointer(this), pwszPassword?.getPointer(this), dwFlags, ppSI?.getPointer(this), pfnReadSD?.getPointer(this), pfnWriteSD?.getPointer(this), lpContext) }

fun DSCreateSecurityPage(pwszObjectPath: CPointer<*>?, pwszObjectClass: CPointer<*>?, dwFlags: UInt, phPage: CPointer<*>?, pfnReadSD: CPointer<*>?, pfnWriteSD: CPointer<*>?, lpContext: Long): Int = proc(procs, 2, "DSSEC.dll", "DSCreateSecurityPage").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(pwszObjectPath), address(pwszObjectClass), dwFlags.toInt(), address(phPage), address(pfnReadSD), address(pfnWriteSD), lpContext)

fun DSCreateSecurityPage(pwszObjectPath: CValuesRef<*>?, pwszObjectClass: CValuesRef<*>?, dwFlags: UInt, phPage: CValuesRef<*>?, pfnReadSD: CValuesRef<*>?, pfnWriteSD: CValuesRef<*>?, lpContext: Long): Int = memScoped { DSCreateSecurityPage(pwszObjectPath?.getPointer(this), pwszObjectClass?.getPointer(this), dwFlags, phPage?.getPointer(this), pfnReadSD?.getPointer(this), pfnWriteSD?.getPointer(this), lpContext) }

fun DSEditSecurity(hwndOwner: CPointer<*>?, pwszObjectPath: CPointer<*>?, pwszObjectClass: CPointer<*>?, dwFlags: UInt, pwszCaption: CPointer<*>?, pfnReadSD: CPointer<*>?, pfnWriteSD: CPointer<*>?, lpContext: Long): Int = proc(procs, 3, "DSSEC.dll", "DSEditSecurity").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(hwndOwner), address(pwszObjectPath), address(pwszObjectClass), dwFlags.toInt(), address(pwszCaption), address(pfnReadSD), address(pfnWriteSD), lpContext)

fun DSEditSecurity(hwndOwner: CValuesRef<*>?, pwszObjectPath: CValuesRef<*>?, pwszObjectClass: CValuesRef<*>?, dwFlags: UInt, pwszCaption: CValuesRef<*>?, pfnReadSD: CValuesRef<*>?, pfnWriteSD: CValuesRef<*>?, lpContext: Long): Int = memScoped { DSEditSecurity(hwndOwner?.getPointer(this), pwszObjectPath?.getPointer(this), pwszObjectClass?.getPointer(this), dwFlags, pwszCaption?.getPointer(this), pfnReadSD?.getPointer(this), pfnWriteSD?.getPointer(this), lpContext) }

