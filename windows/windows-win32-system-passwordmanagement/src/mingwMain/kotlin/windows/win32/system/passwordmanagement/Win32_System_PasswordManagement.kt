@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.passwordmanagement

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(2)

fun MSChapSrvChangePassword(ServerName: CPointer<*>?, UserName: CPointer<*>?, LmOldPresent: UByte, LmOldOwfPassword: CPointer<*>?, LmNewOwfPassword: CPointer<*>?, NtOldOwfPassword: CPointer<*>?, NtNewOwfPassword: CPointer<*>?): UInt = proc(procs, 0, "ADVAPI32.dll", "MSChapSrvChangePassword").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(ServerName), address(UserName), LmOldPresent.toInt(), address(LmOldOwfPassword), address(LmNewOwfPassword), address(NtOldOwfPassword), address(NtNewOwfPassword)).toUInt()

fun MSChapSrvChangePassword(ServerName: CValuesRef<*>?, UserName: CValuesRef<*>?, LmOldPresent: UByte, LmOldOwfPassword: CValuesRef<*>?, LmNewOwfPassword: CValuesRef<*>?, NtOldOwfPassword: CValuesRef<*>?, NtNewOwfPassword: CValuesRef<*>?): UInt = memScoped { MSChapSrvChangePassword(ServerName?.getPointer(this), UserName?.getPointer(this), LmOldPresent, LmOldOwfPassword?.getPointer(this), LmNewOwfPassword?.getPointer(this), NtOldOwfPassword?.getPointer(this), NtNewOwfPassword?.getPointer(this)) }

fun MSChapSrvChangePassword2(ServerName: CPointer<*>?, UserName: CPointer<*>?, NewPasswordEncryptedWithOldNt: CPointer<*>?, OldNtOwfPasswordEncryptedWithNewNt: CPointer<*>?, LmPresent: UByte, NewPasswordEncryptedWithOldLm: CPointer<*>?, OldLmOwfPasswordEncryptedWithNewLmOrNt: CPointer<*>?): UInt = proc(procs, 1, "ADVAPI32.dll", "MSChapSrvChangePassword2").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(ServerName), address(UserName), address(NewPasswordEncryptedWithOldNt), address(OldNtOwfPasswordEncryptedWithNewNt), LmPresent.toInt(), address(NewPasswordEncryptedWithOldLm), address(OldLmOwfPasswordEncryptedWithNewLmOrNt)).toUInt()

fun MSChapSrvChangePassword2(ServerName: CValuesRef<*>?, UserName: CValuesRef<*>?, NewPasswordEncryptedWithOldNt: CValuesRef<*>?, OldNtOwfPasswordEncryptedWithNewNt: CValuesRef<*>?, LmPresent: UByte, NewPasswordEncryptedWithOldLm: CValuesRef<*>?, OldLmOwfPasswordEncryptedWithNewLmOrNt: CValuesRef<*>?): UInt = memScoped { MSChapSrvChangePassword2(ServerName?.getPointer(this), UserName?.getPointer(this), NewPasswordEncryptedWithOldNt?.getPointer(this), OldNtOwfPasswordEncryptedWithNewNt?.getPointer(this), LmPresent, NewPasswordEncryptedWithOldLm?.getPointer(this), OldLmOwfPasswordEncryptedWithNewLmOrNt?.getPointer(this)) }

class CYPHER_BLOCK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    val data: CPointer<ByteVar> get() = arrayMemberAt(0L)
}

class ENCRYPTED_LM_OWF_PASSWORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    val data: CPointer<CYPHER_BLOCK> get() = arrayMemberAt(0L)
}

class LM_OWF_PASSWORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    val data: CPointer<CYPHER_BLOCK> get() = arrayMemberAt(0L)
}

class SAMPR_ENCRYPTED_USER_PASSWORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(516, 1)

    val Buffer: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

