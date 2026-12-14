@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.networkmanagement.webdav

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(11)

typealias AUTHNEXTSTEP = Int

const val DefaultBehavior: Int = 0

const val RetryRequest: Int = 1

const val CancelRequest: Int = 2

const val DAV_AUTHN_SCHEME_BASIC: UInt = 0x1u

const val DAV_AUTHN_SCHEME_NTLM: UInt = 0x2u

const val DAV_AUTHN_SCHEME_PASSPORT: UInt = 0x4u

const val DAV_AUTHN_SCHEME_DIGEST: UInt = 0x8u

const val DAV_AUTHN_SCHEME_NEGOTIATE: UInt = 0x10u

const val DAV_AUTHN_SCHEME_CERT: UInt = 0x10000u

const val DAV_AUTHN_SCHEME_FBA: UInt = 0x100000u

fun DavAddConnection(ConnectionHandle: CPointer<*>?, RemoteName: CPointer<*>?, UserName: CPointer<*>?, Password: CPointer<*>?, ClientCert: CPointer<*>?, CertSize: UInt): UInt = proc(procs, 0, "NETAPI32.dll", "DavAddConnection").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(ConnectionHandle), address(RemoteName), address(UserName), address(Password), address(ClientCert), CertSize.toInt()).toUInt()

fun DavAddConnection(ConnectionHandle: CValuesRef<*>?, RemoteName: CValuesRef<*>?, UserName: CValuesRef<*>?, Password: CValuesRef<*>?, ClientCert: CValuesRef<*>?, CertSize: UInt): UInt = memScoped { DavAddConnection(ConnectionHandle?.getPointer(this), RemoteName?.getPointer(this), UserName?.getPointer(this), Password?.getPointer(this), ClientCert?.getPointer(this), CertSize) }

fun DavDeleteConnection(ConnectionHandle: CPointer<*>?): UInt = proc(procs, 1, "NETAPI32.dll", "DavDeleteConnection").toCPointer<CFunction<(Long) -> Int>>()!!(address(ConnectionHandle)).toUInt()

fun DavDeleteConnection(ConnectionHandle: CValuesRef<*>?): UInt = memScoped { DavDeleteConnection(ConnectionHandle?.getPointer(this)) }

fun DavGetUNCFromHTTPPath(Url: CPointer<*>?, UncPath: CPointer<*>?, lpSize: CPointer<*>?): UInt = proc(procs, 2, "NETAPI32.dll", "DavGetUNCFromHTTPPath").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Url), address(UncPath), address(lpSize)).toUInt()

fun DavGetUNCFromHTTPPath(Url: CValuesRef<*>?, UncPath: CValuesRef<*>?, lpSize: CValuesRef<*>?): UInt = memScoped { DavGetUNCFromHTTPPath(Url?.getPointer(this), UncPath?.getPointer(this), lpSize?.getPointer(this)) }

fun DavGetHTTPFromUNCPath(UncPath: CPointer<*>?, Url: CPointer<*>?, lpSize: CPointer<*>?): UInt = proc(procs, 3, "NETAPI32.dll", "DavGetHTTPFromUNCPath").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(UncPath), address(Url), address(lpSize)).toUInt()

fun DavGetHTTPFromUNCPath(UncPath: CValuesRef<*>?, Url: CValuesRef<*>?, lpSize: CValuesRef<*>?): UInt = memScoped { DavGetHTTPFromUNCPath(UncPath?.getPointer(this), Url?.getPointer(this), lpSize?.getPointer(this)) }

fun DavGetTheLockOwnerOfTheFile(FileName: CPointer<*>?, LockOwnerName: CPointer<*>?, LockOwnerNameLengthInBytes: CPointer<*>?): UInt = proc(procs, 4, "davclnt.dll", "DavGetTheLockOwnerOfTheFile").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(FileName), address(LockOwnerName), address(LockOwnerNameLengthInBytes)).toUInt()

fun DavGetTheLockOwnerOfTheFile(FileName: CValuesRef<*>?, LockOwnerName: CValuesRef<*>?, LockOwnerNameLengthInBytes: CValuesRef<*>?): UInt = memScoped { DavGetTheLockOwnerOfTheFile(FileName?.getPointer(this), LockOwnerName?.getPointer(this), LockOwnerNameLengthInBytes?.getPointer(this)) }

fun DavGetExtendedError(hFile: CPointer<*>?, ExtError: CPointer<*>?, ExtErrorString: CPointer<*>?, cChSize: CPointer<*>?): UInt = proc(procs, 5, "NETAPI32.dll", "DavGetExtendedError").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hFile), address(ExtError), address(ExtErrorString), address(cChSize)).toUInt()

fun DavGetExtendedError(hFile: CValuesRef<*>?, ExtError: CValuesRef<*>?, ExtErrorString: CValuesRef<*>?, cChSize: CValuesRef<*>?): UInt = memScoped { DavGetExtendedError(hFile?.getPointer(this), ExtError?.getPointer(this), ExtErrorString?.getPointer(this), cChSize?.getPointer(this)) }

fun DavFlushFile(hFile: CPointer<*>?): UInt = proc(procs, 6, "NETAPI32.dll", "DavFlushFile").toCPointer<CFunction<(Long) -> Int>>()!!(address(hFile)).toUInt()

fun DavFlushFile(hFile: CValuesRef<*>?): UInt = memScoped { DavFlushFile(hFile?.getPointer(this)) }

fun DavInvalidateCache(URLName: CPointer<*>?): UInt = proc(procs, 7, "davclnt.dll", "DavInvalidateCache").toCPointer<CFunction<(Long) -> Int>>()!!(address(URLName)).toUInt()

fun DavInvalidateCache(URLName: CValuesRef<*>?): UInt = memScoped { DavInvalidateCache(URLName?.getPointer(this)) }

fun DavCancelConnectionsToServer(lpName: CPointer<*>?, fForce: Int): UInt = proc(procs, 8, "davclnt.dll", "DavCancelConnectionsToServer").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpName), fForce).toUInt()

fun DavCancelConnectionsToServer(lpName: CValuesRef<*>?, fForce: Int): UInt = memScoped { DavCancelConnectionsToServer(lpName?.getPointer(this), fForce) }

fun DavRegisterAuthCallback(CallBack: CPointer<*>?, Version: UInt): UInt = proc(procs, 9, "davclnt.dll", "DavRegisterAuthCallback").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(CallBack), Version.toInt()).toUInt()

fun DavRegisterAuthCallback(CallBack: CValuesRef<*>?, Version: UInt): UInt = memScoped { DavRegisterAuthCallback(CallBack?.getPointer(this), Version) }

fun DavUnregisterAuthCallback(hCallback: UInt): Unit = proc(procs, 10, "davclnt.dll", "DavUnregisterAuthCallback").toCPointer<CFunction<(Int) -> Unit>>()!!(hCallback.toInt())

class DAV_CALLBACK_AUTH_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ulSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ulType: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class DAV_CALLBACK_AUTH_UNP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pszUserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ulUserNameLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pszPassword: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ulPasswordLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class DAV_CALLBACK_CRED(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val AuthBlob: DAV_CALLBACK_AUTH_BLOB get() = memberAt(0L)
    val UNPBlob: DAV_CALLBACK_AUTH_UNP get() = memberAt(16L)
    var bAuthBlobValid: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var bSave: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
}

