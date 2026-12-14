@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.security.credentials

import kotlinx.cinterop.*
import windows.runtime.*

object ChallengeResponseKind {
    const val VirtualizationBasedSecurityEnclave: Int = 0
}

private fun abiIKeyCredentialCacheConfigurationFactory_6(self: COpaquePointer?, a0: Int, a1: Long, a2: UInt, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0, a1, a2.toInt(), address(a3))

class IKeyCredentialCacheConfigurationFactory(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createInstance(cacheOption: Int, timeout: windows.foundation.TimeSpan, usageCount: UInt): windows.security.credentials.KeyCredentialCacheConfiguration? = memScoped {
        val s1 = allocArray<LongVar>(1)
        timeout.write(s1)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyCredentialCacheConfigurationFactory_6(ptr, cacheOption, byValue(s1, 8L), usageCount, out.ptr))
        out.value?.let { windows.security.credentials.KeyCredentialCacheConfiguration(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9948c31bu, 0xc827u, 0x5b58u, 0x944240acd8ab1e7duL)
    }
}

private fun abiIWebAccount_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAccount_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAccount_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IWebAccount(ptr: COpaquePointer) : Inspectable(ptr) {
    val webAccountProvider: windows.security.credentials.WebAccountProvider? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccount_6(ptr, out.ptr))
        out.value?.let { windows.security.credentials.WebAccountProvider(it) }
    }
    val userName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccount_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWebAccount_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69473eb2u, 0x8031u, 0x49beu, 0x80bb96cb46d99abauL)
    }
}

private fun abiIKeyCredential_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyCredential_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyCredential_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IAsyncOperation_KeyCredentialOperationResult: CValue<GUID> get() = guidOf(0x6576e5b3u, 0x9535u, 0x50d6u, 0x98f6c67d6aaca2c5uL)

private fun abiIKeyCredential_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_KeyCredentialAttestationResult: CValue<GUID> get() = guidOf(0xb83d29e9u, 0xf4e4u, 0x5aa4u, 0x92d5b262cb40c622uL)

private fun abiIKeyCredential_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyCredential2_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiIKeyCredential2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIKeyCredentialWithWindow_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

class KeyCredential(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyCredential_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun retrievePublicKey(): windows.storage.streams.IBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyCredential_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    fun retrievePublicKey(blobType: Int): windows.storage.streams.IBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyCredential_8(ptr, blobType, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    suspend fun requestSignAsync(data: Inspectable?): windows.security.credentials.KeyCredentialOperationResult? {
        val operation = memScoped {
            val q0 = data?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyCredential_9(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x39b4609au, 0x202u, 0x55fau, 0x80056f83709e20f3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.security.credentials.KeyCredentialOperationResult(it) }
            }
        }
    }
    suspend fun getAttestationAsync(): windows.security.credentials.KeyCredentialAttestationResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyCredential_10(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x2c16e103u, 0xf783u, 0x5dd9u, 0xa5f33362bcbdaabduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.security.credentials.KeyCredentialAttestationResult(it) }
            }
        }
    }
    suspend fun requestDeriveSharedSecretAsync(windowId: windows.ui.WindowId, message: String, encryptedRequest: Inspectable?): windows.security.credentials.KeyCredentialOperationResult? {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(1)
            windowId.write(s0)
            val h1 = hstringOf(message)
            val q2 = encryptedRequest?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyCredential2_6(query(this@KeyCredential.ptr, guidOf(0x3b7c5e09u, 0x7b72u, 0x5a05u, 0xb2f07119ca3fd5dfuL)), byValue(s0, 8L), h1, q2, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x39b4609au, 0x202u, 0x55fau, 0x80056f83709e20f3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.security.credentials.KeyCredentialOperationResult(it) }
            }
        }
    }
    fun retrieveAuthorizationContext(encryptedRequest: Inspectable?): windows.storage.streams.IBuffer? = memScoped {
        val q0 = encryptedRequest?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyCredential2_7(query(this@KeyCredential.ptr, guidOf(0x3b7c5e09u, 0x7b72u, 0x5a05u, 0xb2f07119ca3fd5dfuL)), q0, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    suspend fun requestSignForWindowAsync(window: windows.ui.WindowId, data: Inspectable?): windows.security.credentials.KeyCredentialOperationResult? {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(1)
            window.write(s0)
            val q1 = data?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyCredentialWithWindow_6(query(this@KeyCredential.ptr, guidOf(0x50deb3bu, 0xb19cu, 0x4635u, 0x9df65650d66c62b1uL)), byValue(s0, 8L), q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x39b4609au, 0x202u, 0x55fau, 0x80056f83709e20f3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.security.credentials.KeyCredentialOperationResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9585ef8du, 0x457bu, 0x4847u, 0xb11afa960bbdb138uL)
    }
}

private fun abiIKeyCredentialAttestationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyCredentialAttestationResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyCredentialAttestationResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KeyCredentialAttestationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val certificateChainBuffer: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyCredentialAttestationResult_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val attestationBuffer: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyCredentialAttestationResult_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIKeyCredentialAttestationResult_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x78aab3a1u, 0xa3c1u, 0x4103u, 0xb6cc472c44171cbbuL)
    }
}

object KeyCredentialAttestationStatus {
    const val Success: Int = 0
    const val UnknownError: Int = 1
    const val NotSupported: Int = 2
    const val TemporaryFailure: Int = 3
}

private fun abiIKeyCredentialCacheConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyCredentialCacheConfiguration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyCredentialCacheConfiguration_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KeyCredentialCacheConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(cacheOption: Int, timeout: windows.foundation.TimeSpan, usageCount: UInt) : this(newKeyCredentialCacheConfiguration0(cacheOption, timeout, usageCount))
    val cacheOption: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIKeyCredentialCacheConfiguration_6(ptr, out.ptr))
        out.value
    }
    val timeout: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIKeyCredentialCacheConfiguration_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val usageCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIKeyCredentialCacheConfiguration_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x438bd21au, 0x61ffu, 0x5468u, 0x95a6b1d5216e458duL)
    }
}

private fun newKeyCredentialCacheConfiguration0(cacheOption: Int, timeout: windows.foundation.TimeSpan, usageCount: UInt): COpaquePointer = memScoped {
    val s1 = allocArray<LongVar>(1)
    timeout.write(s1)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIKeyCredentialCacheConfigurationFactory_6(factory("Windows.Security.Credentials.KeyCredentialCacheConfiguration", guidOf(0x9948c31bu, 0xc827u, 0x5b58u, 0x944240acd8ab1e7duL)), cacheOption, byValue(s1, 8L), usageCount, out.ptr))
    out.value!!
}

object KeyCredentialCacheOption {
    const val NoCache: Int = 0
    const val CacheWhenUnlocked: Int = 1
}

object KeyCredentialCreationOption {
    const val ReplaceExisting: Int = 0
    const val FailIfExists: Int = 1
}

val IID_IAsyncOperation_KeyCredentialRetrievalResult: CValue<GUID> get() = guidOf(0x89d0ad1eu, 0xbd4cu, 0x55b4u, 0x810ebddd4cec7a2auL)

private fun abiIKeyCredentialManagerCreateWithWindowStatics_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1), a2, address(a3))

private fun abiIKeyCredentialManagerStatics2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIKeyCredentialManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyCredentialManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyCredentialManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIKeyCredentialManagerStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIKeyCredentialManagerStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class KeyCredentialManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun requestCreateForWindowAsync(window: windows.ui.WindowId, name: String, option: Int): windows.security.credentials.KeyCredentialRetrievalResult? {
            val operation = memScoped {
                val s0 = allocArray<LongVar>(1)
                window.write(s0)
                val h1 = hstringOf(name)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIKeyCredentialManagerCreateWithWindowStatics_6(factory("Windows.Security.Credentials.KeyCredentialManager", guidOf(0x30b1b9c9u, 0x61efu, 0x43e8u, 0x88accc433b38d1a6uL)), byValue(s0, 8L), h1, option, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x3ea60b1u, 0xa874u, 0x58ceu, 0x8e8efff448b6733euL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.credentials.KeyCredentialRetrievalResult(it) }
                }
            }
        }
    
        fun getSecureId(): windows.storage.streams.IBuffer? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyCredentialManagerStatics2_8(factory("Windows.Security.Credentials.KeyCredentialManager", guidOf(0x6439895du, 0x68c5u, 0x521bu, 0x9dc47c199794f0d8uL)), out.ptr))
            out.value?.let { windows.storage.streams.IBuffer(it) }
        }
    
        suspend fun isSupportedAsync(): Boolean {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIKeyCredentialManagerStatics_6(factory("Windows.Security.Credentials.KeyCredentialManager", guidOf(0x6aac468bu, 0xef1u, 0x4ce0u, 0x82904106da6a63b5uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
                memScoped {
                    val out = alloc<UByteVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value.toInt() != 0
                }
            }
        }
    
        suspend fun renewAttestationAsync(): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIKeyCredentialManagerStatics_7(factory("Windows.Security.Credentials.KeyCredentialManager", guidOf(0x6aac468bu, 0xef1u, 0x4ce0u, 0x82904106da6a63b5uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun requestCreateAsync(name: String, option: Int): windows.security.credentials.KeyCredentialRetrievalResult? {
            val operation = memScoped {
                val h0 = hstringOf(name)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIKeyCredentialManagerStatics_8(factory("Windows.Security.Credentials.KeyCredentialManager", guidOf(0x6aac468bu, 0xef1u, 0x4ce0u, 0x82904106da6a63b5uL)), h0, option, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x3ea60b1u, 0xa874u, 0x58ceu, 0x8e8efff448b6733euL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.credentials.KeyCredentialRetrievalResult(it) }
                }
            }
        }
    
        suspend fun openAsync(name: String): windows.security.credentials.KeyCredentialRetrievalResult? {
            val operation = memScoped {
                val h0 = hstringOf(name)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIKeyCredentialManagerStatics_9(factory("Windows.Security.Credentials.KeyCredentialManager", guidOf(0x6aac468bu, 0xef1u, 0x4ce0u, 0x82904106da6a63b5uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x3ea60b1u, 0xa874u, 0x58ceu, 0x8e8efff448b6733euL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.credentials.KeyCredentialRetrievalResult(it) }
                }
            }
        }
    
        suspend fun deleteAsync(name: String): Unit {
            val operation = memScoped {
                val h0 = hstringOf(name)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIKeyCredentialManagerStatics_10(factory("Windows.Security.Credentials.KeyCredentialManager", guidOf(0x6aac468bu, 0xef1u, 0x4ce0u, 0x82904106da6a63b5uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
    }
}

private fun abiIKeyCredentialOperationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyCredentialOperationResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KeyCredentialOperationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val result: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyCredentialOperationResult_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIKeyCredentialOperationResult_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf53786c1u, 0x5261u, 0x4cddu, 0x976dcc909ac71620uL)
    }
}

private fun abiIKeyCredentialRetrievalResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyCredentialRetrievalResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KeyCredentialRetrievalResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val credential: windows.security.credentials.KeyCredential? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyCredentialRetrievalResult_6(ptr, out.ptr))
        out.value?.let { windows.security.credentials.KeyCredential(it) }
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIKeyCredentialRetrievalResult_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x58cd7703u, 0x8d87u, 0x4249u, 0x9b58f6598cc9644euL)
    }
}

object KeyCredentialStatus {
    const val Success: Int = 0
    const val UnknownError: Int = 1
    const val NotFound: Int = 2
    const val UserCanceled: Int = 3
    const val UserPrefersPassword: Int = 4
    const val CredentialAlreadyExists: Int = 5
    const val SecurityDeviceLocked: Int = 6
    const val AlgorithmNotSupported: Int = 7
}

private fun abiIPasswordCredential_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPasswordCredential_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPasswordCredential_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPasswordCredential_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPasswordCredential_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPasswordCredential_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPasswordCredential_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPasswordCredential_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICredentialFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class PasswordCredential(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Security.Credentials.PasswordCredential"))
    constructor(resource: String, userName: String, password: String) : this(newPasswordCredential0(resource, userName, password))
    var resource: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPasswordCredential_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPasswordCredential_7(ptr, h0))
        }
    var userName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPasswordCredential_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPasswordCredential_9(ptr, h0))
        }
    var password: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPasswordCredential_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPasswordCredential_11(ptr, h0))
        }
    fun retrievePassword(): Unit = memScoped {
        checkHresult(abiIPasswordCredential_12(ptr))
        Unit
    }
    val properties: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPasswordCredential_13(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6ab18989u, 0xc720u, 0x41a7u, 0xa6c1feadb36329a0uL)
    }
}

private fun newPasswordCredential0(resource: String, userName: String, password: String): COpaquePointer = memScoped {
    val h0 = hstringOf(resource)
    val h1 = hstringOf(userName)
    val h2 = hstringOf(password)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiICredentialFactory_6(factory("Windows.Security.Credentials.PasswordCredential", guidOf(0x54ef13a1u, 0xbf26u, 0x47b5u, 0x97ddde779b7cad58uL)), h0, h1, h2, out.ptr))
    out.value!!
}

private fun abiIMapChangedEventArgs_1_6_17314(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapChangedEventArgs_1_7_17315(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IMapChangedEventArgs_String(ptr: COpaquePointer) : Inspectable(ptr) {
    val collectionChange: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapChangedEventArgs_1_6_17314(ptr, out.ptr))
        out.value
    }
    val key: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapChangedEventArgs_1_7_17315(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60141efbu, 0xf2f9u, 0x5377u, 0x96fdf8c60d9558b5uL)
    }
}

class IObservableMap_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onMapChanged(handler: (windows.security.credentials.IObservableMap_String_Object?, windows.security.credentials.IMapChangedEventArgs_String?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x24f981e5u, 0xddcau, 0x538du, 0xaadaa59906084cf1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.security.credentials.IObservableMap_String_Object(it) }
            val p1 = lent(a1) { windows.security.credentials.IMapChangedEventArgs_String(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x236aac9du, 0xfb12u, 0x5c4du, 0xa41c9e445fb4d7ecuL)
    }
}

private fun abiIMap_2_6_17316(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_7_17317(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8_17318(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IMapView_String_Object: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)

private fun abiIMapView_2_6_17319(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_17320(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_17321(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_17319(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_17320(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_17321(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)
    }
}

private fun abiIMap_2_9_17322(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10_17323(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMap_2_11_17324(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_17325(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IIterator_IKeyValuePair_String_Object: CValue<GUID> get() = guidOf(0x5db5fa32u, 0x707cu, 0x5849u, 0xa06b91c8eb9d10e8uL)

val IID_IKeyValuePair_String_Object: CValue<GUID> get() = guidOf(0x9335560u, 0x6c6bu, 0x5a26u, 0x934897b781132b20uL)

private fun abiIKeyValuePair_2_6_17326(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyValuePair_2_7_17327(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IKeyValuePair_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    val key: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_6_17326(ptr, out.ptr))
        takeHstring(out.value)
    }
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_7_17327(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9335560u, 0x6c6bu, 0x5a26u, 0x934897b781132b20uL)
    }
}

private fun abiIIterator_1_6_17328(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_17329(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_17330(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_IKeyValuePair_String_Object(ptr: COpaquePointer) : ComIterator<windows.security.credentials.IKeyValuePair_String_Object?>(ptr) {
    override val current: windows.security.credentials.IKeyValuePair_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_17328(ptr, out.ptr))
        out.value?.let { windows.security.credentials.IKeyValuePair_String_Object(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_17329(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_17330(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5db5fa32u, 0x707cu, 0x5849u, 0xa06b91c8eb9d10e8uL)
    }
}

private fun abiIIterable_1_6_17331(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PasswordCredentialPropertyStore(ptr: COpaquePointer) : ComIterable<windows.security.credentials.IKeyValuePair_String_Object?>(ptr) {
    constructor() : this(activate("Windows.Security.Credentials.PasswordCredentialPropertyStore"))
    fun onMapChanged(handler: (windows.security.credentials.IObservableMap_String_Object?, windows.security.credentials.IMapChangedEventArgs_String?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@PasswordCredentialPropertyStore.ptr, guidOf(0x236aac9du, 0xfb12u, 0x5c4du, 0xa41c9e445fb4d7ecuL)), 6, 7, delegate2(guidOf(0x24f981e5u, 0xddcau, 0x538du, 0xaadaa59906084cf1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.security.credentials.IObservableMap_String_Object(it) }
            val p1 = lent(a1) { windows.security.credentials.IMapChangedEventArgs_String(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_17316(query(this@PasswordCredentialPropertyStore.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_17317(query(this@PasswordCredentialPropertyStore.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_17318(query(this@PasswordCredentialPropertyStore.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.security.credentials.IMapView_String_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_17322(query(this@PasswordCredentialPropertyStore.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), out.ptr))
        out.value?.let { windows.security.credentials.IMapView_String_Object(it) }
    }
    fun insert(key: String, value0: Inspectable?): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_17323(query(this@PasswordCredentialPropertyStore.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), h0, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_17324(query(this@PasswordCredentialPropertyStore.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_17325(query(this@PasswordCredentialPropertyStore.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL))))
        Unit
    }
    override fun first(): windows.security.credentials.IIterator_IKeyValuePair_String_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_17331(query(this@PasswordCredentialPropertyStore.ptr, guidOf(0xfe2f3d47u, 0x5d47u, 0x5499u, 0x8374430c7cda0204uL)), out.ptr))
        out.value?.let { windows.security.credentials.IIterator_IKeyValuePair_String_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8a43ed9fu, 0xf4e6u, 0x4421u, 0xacf91dab2986820cuL)
    }
}

private fun abiIPasswordVault_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPasswordVault_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPasswordVault_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IVectorView_PasswordCredential: CValue<GUID> get() = guidOf(0x4e6185adu, 0xa6dfu, 0x5428u, 0xaff517e45f3f476fuL)

private fun abiIVectorView_1_6_17335(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_17336(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_PasswordCredential(ptr: COpaquePointer) : ComVector<windows.security.credentials.PasswordCredential?>(ptr) {
    override operator fun get(index: UInt): windows.security.credentials.PasswordCredential? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_17335(ptr, index, out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_17336(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e6185adu, 0xa6dfu, 0x5428u, 0xaff517e45f3f476fuL)
    }
}

private fun abiIPasswordVault_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPasswordVault_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPasswordVault_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PasswordVault(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Security.Credentials.PasswordVault"))
    fun add(credential: windows.security.credentials.PasswordCredential?): Unit = memScoped {
        checkHresult(abiIPasswordVault_6(ptr, credential?.ptr))
        Unit
    }
    fun remove(credential: windows.security.credentials.PasswordCredential?): Unit = memScoped {
        checkHresult(abiIPasswordVault_7(ptr, credential?.ptr))
        Unit
    }
    fun retrieve(resource: String, userName: String): windows.security.credentials.PasswordCredential? = memScoped {
        val h0 = hstringOf(resource)
        val h1 = hstringOf(userName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPasswordVault_8(ptr, h0, h1, out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }
    fun findAllByResource(resource: String): windows.security.credentials.IVectorView_PasswordCredential? = memScoped {
        val h0 = hstringOf(resource)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPasswordVault_9(ptr, h0, out.ptr))
        out.value?.let { windows.security.credentials.IVectorView_PasswordCredential(it) }
    }
    fun findAllByUserName(userName: String): windows.security.credentials.IVectorView_PasswordCredential? = memScoped {
        val h0 = hstringOf(userName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPasswordVault_10(ptr, h0, out.ptr))
        out.value?.let { windows.security.credentials.IVectorView_PasswordCredential(it) }
    }
    fun retrieveAll(): windows.security.credentials.IVectorView_PasswordCredential? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPasswordVault_11(ptr, out.ptr))
        out.value?.let { windows.security.credentials.IVectorView_PasswordCredential(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x61fd2c0bu, 0xc8d4u, 0x48c1u, 0xa54fbc5a64205af2uL)
    }
}

private fun abiIWebAccount2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_String: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)

class IMapView_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_17319(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_17320(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_17321(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)
    }
}

private fun abiIWebAccount2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IRandomAccessStream: CValue<GUID> get() = guidOf(0x430ececeu, 0x1418u, 0x5d19u, 0x81b25ddb381603ccuL)

private fun abiIWebAccount2_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWebAccount2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAccount2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWebAccountFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

class WebAccount(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(webAccountProvider: windows.security.credentials.WebAccountProvider?, userName: String, state: Int) : this(newWebAccount0(webAccountProvider, userName, state))
    val webAccountProvider: windows.security.credentials.WebAccountProvider? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccount_6(ptr, out.ptr))
        out.value?.let { windows.security.credentials.WebAccountProvider(it) }
    }
    val userName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccount_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWebAccount_8(ptr, out.ptr))
        out.value
    }
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccount2_6(query(this@WebAccount.ptr, guidOf(0x7b56d6f8u, 0x990bu, 0x4eb5u, 0x94a75621f3a8b824uL)), out.ptr))
        takeHstring(out.value)
    }
    val properties: windows.security.credentials.IMapView_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccount2_7(query(this@WebAccount.ptr, guidOf(0x7b56d6f8u, 0x990bu, 0x4eb5u, 0x94a75621f3a8b824uL)), out.ptr))
        out.value?.let { windows.security.credentials.IMapView_String_String(it) }
    }
    suspend fun getPictureAsync(desizedSize: Int): windows.storage.streams.IRandomAccessStream? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWebAccount2_8(query(this@WebAccount.ptr, guidOf(0x7b56d6f8u, 0x990bu, 0x4eb5u, 0x94a75621f3a8b824uL)), desizedSize, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x398c4183u, 0x793du, 0x5b00u, 0x819b4aef92485e94uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
            }
        }
    }
    suspend fun signOutAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWebAccount2_9(query(this@WebAccount.ptr, guidOf(0x7b56d6f8u, 0x990bu, 0x4eb5u, 0x94a75621f3a8b824uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun signOutAsync(clientId: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(clientId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWebAccount2_10(query(this@WebAccount.ptr, guidOf(0x7b56d6f8u, 0x990bu, 0x4eb5u, 0x94a75621f3a8b824uL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69473eb2u, 0x8031u, 0x49beu, 0x80bb96cb46d99abauL)
    }
}

private fun newWebAccount0(webAccountProvider: windows.security.credentials.WebAccountProvider?, userName: String, state: Int): COpaquePointer = memScoped {
    val h1 = hstringOf(userName)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWebAccountFactory_6(factory("Windows.Security.Credentials.WebAccount", guidOf(0xac9afb39u, 0x1de9u, 0x4e92u, 0xb78f0581a87f6e5cuL)), webAccountProvider?.ptr, h1, state, out.ptr))
    out.value!!
}

object WebAccountPictureSize {
    const val Size64x64: Int = 64
    const val Size208x208: Int = 208
    const val Size424x424: Int = 424
    const val Size1080x1080: Int = 1080
}

private fun abiIWebAccountProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAccountProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAccountProvider_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAccountProvider2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAccountProvider2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAccountProvider3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAccountProvider4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAccountProviderFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class WebAccountProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(id: String, displayName: String, iconUri: windows.foundation.Uri?) : this(newWebAccountProvider0(id, displayName, iconUri))
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccountProvider_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccountProvider_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val iconUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccountProvider_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val displayPurpose: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccountProvider2_6(query(this@WebAccountProvider.ptr, guidOf(0x4a01eb05u, 0x4e42u, 0x41d4u, 0xb518e008a5163614uL)), out.ptr))
        takeHstring(out.value)
    }
    val authority: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccountProvider2_7(query(this@WebAccountProvider.ptr, guidOf(0x4a01eb05u, 0x4e42u, 0x41d4u, 0xb518e008a5163614uL)), out.ptr))
        takeHstring(out.value)
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccountProvider3_6(query(this@WebAccountProvider.ptr, guidOf(0xda1c518bu, 0x970du, 0x4d49u, 0x825cf2706f8ca7feuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    val isSystemProvider: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWebAccountProvider4_6(query(this@WebAccountProvider.ptr, guidOf(0x718fd8dbu, 0xe796u, 0x4210u, 0xb74e84d29894b080uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29dcc8c3u, 0x7ab9u, 0x4a7cu, 0xa336b942f9dbf7c7uL)
    }
}

private fun newWebAccountProvider0(id: String, displayName: String, iconUri: windows.foundation.Uri?): COpaquePointer = memScoped {
    val h0 = hstringOf(id)
    val h1 = hstringOf(displayName)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWebAccountProviderFactory_6(factory("Windows.Security.Credentials.WebAccountProvider", guidOf(0x1d767df1u, 0xe1e1u, 0x4b9au, 0xa7745c7c7e3bf371uL)), h0, h1, iconUri?.ptr, out.ptr))
    out.value!!
}

object WebAccountState {
    const val None: Int = 0
    const val Connected: Int = 1
    const val Error: Int = 2
}

