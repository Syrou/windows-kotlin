@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.security.credentials.ui

import kotlinx.cinterop.*
import windows.runtime.*

object AuthenticationProtocol {
    const val Basic: Int = 0
    const val Digest: Int = 1
    const val Ntlm: Int = 2
    const val Kerberos: Int = 3
    const val Negotiate: Int = 4
    const val CredSsp: Int = 5
    const val Custom: Int = 6
}

val IID_IAsyncOperation_CredentialPickerResults: CValue<GUID> get() = guidOf(0x83fd09a4u, 0x21fdu, 0x5c01u, 0x9cf68293b2929a9fuL)

private fun abiICredentialPickerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICredentialPickerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICredentialPickerStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class CredentialPicker(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun pickAsync(options: windows.security.credentials.ui.CredentialPickerOptions?): windows.security.credentials.ui.CredentialPickerResults? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICredentialPickerStatics_6(factory("Windows.Security.Credentials.UI.CredentialPicker", guidOf(0xaa3a5c73u, 0xc9eau, 0x4782u, 0x99fbe6d7e938e12duL)), options?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x91a96b8u, 0x52a6u, 0x523au, 0x8c947f9c11c6dae5uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.credentials.ui.CredentialPickerResults(it) }
                }
            }
        }
    
        suspend fun pickAsync(targetName: String, message: String): windows.security.credentials.ui.CredentialPickerResults? {
            val operation = memScoped {
                val h0 = hstringOf(targetName)
                val h1 = hstringOf(message)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICredentialPickerStatics_7(factory("Windows.Security.Credentials.UI.CredentialPicker", guidOf(0xaa3a5c73u, 0xc9eau, 0x4782u, 0x99fbe6d7e938e12duL)), h0, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x91a96b8u, 0x52a6u, 0x523au, 0x8c947f9c11c6dae5uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.credentials.ui.CredentialPickerResults(it) }
                }
            }
        }
    
        suspend fun pickAsync(targetName: String, message: String, caption: String): windows.security.credentials.ui.CredentialPickerResults? {
            val operation = memScoped {
                val h0 = hstringOf(targetName)
                val h1 = hstringOf(message)
                val h2 = hstringOf(caption)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICredentialPickerStatics_8(factory("Windows.Security.Credentials.UI.CredentialPicker", guidOf(0xaa3a5c73u, 0xc9eau, 0x4782u, 0x99fbe6d7e938e12duL)), h0, h1, h2, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x91a96b8u, 0x52a6u, 0x523au, 0x8c947f9c11c6dae5uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.credentials.ui.CredentialPickerResults(it) }
                }
            }
        }
    
    }
}

private fun abiICredentialPickerOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICredentialPickerOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICredentialPickerOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICredentialPickerOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICredentialPickerOptions_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICredentialPickerOptions_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICredentialPickerOptions_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICredentialPickerOptions_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICredentialPickerOptions_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICredentialPickerOptions_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICredentialPickerOptions_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICredentialPickerOptions_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICredentialPickerOptions_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICredentialPickerOptions_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICredentialPickerOptions_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICredentialPickerOptions_20(self: COpaquePointer?, a0: UByte): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICredentialPickerOptions_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICredentialPickerOptions_22(self: COpaquePointer?, a0: UByte): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICredentialPickerOptions_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICredentialPickerOptions_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class CredentialPickerOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Security.Credentials.UI.CredentialPickerOptions"))
    var caption: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICredentialPickerOptions_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICredentialPickerOptions_6(ptr, h0))
        }
    var message: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICredentialPickerOptions_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICredentialPickerOptions_8(ptr, h0))
        }
    var errorCode: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICredentialPickerOptions_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICredentialPickerOptions_10(ptr, value))
        }
    var targetName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICredentialPickerOptions_13(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICredentialPickerOptions_12(ptr, h0))
        }
    var authenticationProtocol: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICredentialPickerOptions_15(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICredentialPickerOptions_14(ptr, value))
        }
    var customAuthenticationProtocol: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICredentialPickerOptions_17(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICredentialPickerOptions_16(ptr, h0))
        }
    var previousCredential: windows.storage.streams.IBuffer?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICredentialPickerOptions_19(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiICredentialPickerOptions_18(ptr, q0))
        }
    var alwaysDisplayDialog: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICredentialPickerOptions_21(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICredentialPickerOptions_20(ptr, (if (value) 1 else 0).toUByte()))
        }
    var callerSavesCredential: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICredentialPickerOptions_23(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICredentialPickerOptions_22(ptr, (if (value) 1 else 0).toUByte()))
        }
    var credentialSaveOption: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICredentialPickerOptions_25(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICredentialPickerOptions_24(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x965a0b4cu, 0x95fau, 0x467fu, 0x992b0b22e5859bf6uL)
    }
}

private fun abiICredentialPickerResults_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICredentialPickerResults_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICredentialPickerResults_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICredentialPickerResults_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICredentialPickerResults_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICredentialPickerResults_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICredentialPickerResults_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CredentialPickerResults(ptr: COpaquePointer) : Inspectable(ptr) {
    val errorCode: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICredentialPickerResults_6(ptr, out.ptr))
        out.value
    }
    val credentialSaveOption: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICredentialPickerResults_7(ptr, out.ptr))
        out.value
    }
    val credentialSaved: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICredentialPickerResults_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val credential: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICredentialPickerResults_9(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val credentialDomainName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICredentialPickerResults_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val credentialUserName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICredentialPickerResults_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val credentialPassword: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICredentialPickerResults_12(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1948f99au, 0xcc30u, 0x410cu, 0x9c38cc0884c5b3d7uL)
    }
}

object CredentialSaveOption {
    const val Unselected: Int = 0
    const val Selected: Int = 1
    const val Hidden: Int = 2
}

object UserConsentVerificationResult {
    const val Verified: Int = 0
    const val DeviceNotPresent: Int = 1
    const val NotConfiguredForUser: Int = 2
    const val DisabledByPolicy: Int = 3
    const val DeviceBusy: Int = 4
    const val RetriesExhausted: Int = 5
    const val Canceled: Int = 6
}

val IID_IAsyncOperation_UserConsentVerifierAvailability: CValue<GUID> get() = guidOf(0xddd384f3u, 0xd818u, 0x5d83u, 0xab4b32119c28587cuL)

private fun abiIUserConsentVerifierStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_UserConsentVerificationResult: CValue<GUID> get() = guidOf(0xfd596ffdu, 0x2318u, 0x558fu, 0x9dbed21df43764a5uL)

private fun abiIUserConsentVerifierStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class UserConsentVerifier(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun checkAvailabilityAsync(): Int {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIUserConsentVerifierStatics_6(factory("Windows.Security.Credentials.UI.UserConsentVerifier", guidOf(0xaf4f3f91u, 0x564cu, 0x4ddcu, 0xb8b5973447627c65uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x28988174u, 0xace2u, 0x5c15u, 0xa0df580a26d94294uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun requestVerificationAsync(message: String): Int {
            val operation = memScoped {
                val h0 = hstringOf(message)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIUserConsentVerifierStatics_7(factory("Windows.Security.Credentials.UI.UserConsentVerifier", guidOf(0xaf4f3f91u, 0x564cu, 0x4ddcu, 0xb8b5973447627c65uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xcffc6c9u, 0x4c2bu, 0x5cd4u, 0xb38c7b8df3ff5afbuL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
    }
}

object UserConsentVerifierAvailability {
    const val Available: Int = 0
    const val DeviceNotPresent: Int = 1
    const val NotConfiguredForUser: Int = 2
    const val DisabledByPolicy: Int = 3
    const val DeviceBusy: Int = 4
}

