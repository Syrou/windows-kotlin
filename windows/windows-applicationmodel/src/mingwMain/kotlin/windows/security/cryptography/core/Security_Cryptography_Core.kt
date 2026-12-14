@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.security.cryptography.core

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAsymmetricAlgorithmNamesStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsymmetricAlgorithmNamesStatics2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsymmetricAlgorithmNamesStatics2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsymmetricAlgorithmNamesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsymmetricAlgorithmNamesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsymmetricAlgorithmNamesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsymmetricAlgorithmNamesStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsymmetricAlgorithmNamesStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsymmetricAlgorithmNamesStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsymmetricAlgorithmNamesStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsymmetricAlgorithmNamesStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsymmetricAlgorithmNamesStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsymmetricAlgorithmNamesStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsymmetricAlgorithmNamesStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsymmetricAlgorithmNamesStatics_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsymmetricAlgorithmNamesStatics_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsymmetricAlgorithmNamesStatics_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsymmetricAlgorithmNamesStatics_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsymmetricAlgorithmNamesStatics_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsymmetricAlgorithmNamesStatics_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsymmetricAlgorithmNamesStatics_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AsymmetricAlgorithmNames(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val ecdsaSha256: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAsymmetricAlgorithmNamesStatics2_6(factory("Windows.Security.Cryptography.Core.AsymmetricAlgorithmNames", guidOf(0xf141c0d6u, 0x4bffu, 0x4f23u, 0xba666045b137d5dfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val ecdsaSha384: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAsymmetricAlgorithmNamesStatics2_7(factory("Windows.Security.Cryptography.Core.AsymmetricAlgorithmNames", guidOf(0xf141c0d6u, 0x4bffu, 0x4f23u, 0xba666045b137d5dfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val ecdsaSha512: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAsymmetricAlgorithmNamesStatics2_8(factory("Windows.Security.Cryptography.Core.AsymmetricAlgorithmNames", guidOf(0xf141c0d6u, 0x4bffu, 0x4f23u, 0xba666045b137d5dfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val rsaPkcs1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAsymmetricAlgorithmNamesStatics_6(factory("Windows.Security.Cryptography.Core.AsymmetricAlgorithmNames", guidOf(0xcaf6fce4u, 0x67c0u, 0x46aau, 0x84f9752e77449f9buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val rsaOaepSha1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAsymmetricAlgorithmNamesStatics_7(factory("Windows.Security.Cryptography.Core.AsymmetricAlgorithmNames", guidOf(0xcaf6fce4u, 0x67c0u, 0x46aau, 0x84f9752e77449f9buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val rsaOaepSha256: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAsymmetricAlgorithmNamesStatics_8(factory("Windows.Security.Cryptography.Core.AsymmetricAlgorithmNames", guidOf(0xcaf6fce4u, 0x67c0u, 0x46aau, 0x84f9752e77449f9buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val rsaOaepSha384: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAsymmetricAlgorithmNamesStatics_9(factory("Windows.Security.Cryptography.Core.AsymmetricAlgorithmNames", guidOf(0xcaf6fce4u, 0x67c0u, 0x46aau, 0x84f9752e77449f9buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val rsaOaepSha512: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAsymmetricAlgorithmNamesStatics_10(factory("Windows.Security.Cryptography.Core.AsymmetricAlgorithmNames", guidOf(0xcaf6fce4u, 0x67c0u, 0x46aau, 0x84f9752e77449f9buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val ecdsaP256Sha256: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAsymmetricAlgorithmNamesStatics_11(factory("Windows.Security.Cryptography.Core.AsymmetricAlgorithmNames", guidOf(0xcaf6fce4u, 0x67c0u, 0x46aau, 0x84f9752e77449f9buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val ecdsaP384Sha384: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAsymmetricAlgorithmNamesStatics_12(factory("Windows.Security.Cryptography.Core.AsymmetricAlgorithmNames", guidOf(0xcaf6fce4u, 0x67c0u, 0x46aau, 0x84f9752e77449f9buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val ecdsaP521Sha512: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAsymmetricAlgorithmNamesStatics_13(factory("Windows.Security.Cryptography.Core.AsymmetricAlgorithmNames", guidOf(0xcaf6fce4u, 0x67c0u, 0x46aau, 0x84f9752e77449f9buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val dsaSha1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAsymmetricAlgorithmNamesStatics_14(factory("Windows.Security.Cryptography.Core.AsymmetricAlgorithmNames", guidOf(0xcaf6fce4u, 0x67c0u, 0x46aau, 0x84f9752e77449f9buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val dsaSha256: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAsymmetricAlgorithmNamesStatics_15(factory("Windows.Security.Cryptography.Core.AsymmetricAlgorithmNames", guidOf(0xcaf6fce4u, 0x67c0u, 0x46aau, 0x84f9752e77449f9buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val rsaSignPkcs1Sha1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAsymmetricAlgorithmNamesStatics_16(factory("Windows.Security.Cryptography.Core.AsymmetricAlgorithmNames", guidOf(0xcaf6fce4u, 0x67c0u, 0x46aau, 0x84f9752e77449f9buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val rsaSignPkcs1Sha256: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAsymmetricAlgorithmNamesStatics_17(factory("Windows.Security.Cryptography.Core.AsymmetricAlgorithmNames", guidOf(0xcaf6fce4u, 0x67c0u, 0x46aau, 0x84f9752e77449f9buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val rsaSignPkcs1Sha384: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAsymmetricAlgorithmNamesStatics_18(factory("Windows.Security.Cryptography.Core.AsymmetricAlgorithmNames", guidOf(0xcaf6fce4u, 0x67c0u, 0x46aau, 0x84f9752e77449f9buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val rsaSignPkcs1Sha512: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAsymmetricAlgorithmNamesStatics_19(factory("Windows.Security.Cryptography.Core.AsymmetricAlgorithmNames", guidOf(0xcaf6fce4u, 0x67c0u, 0x46aau, 0x84f9752e77449f9buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val rsaSignPssSha1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAsymmetricAlgorithmNamesStatics_20(factory("Windows.Security.Cryptography.Core.AsymmetricAlgorithmNames", guidOf(0xcaf6fce4u, 0x67c0u, 0x46aau, 0x84f9752e77449f9buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val rsaSignPssSha256: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAsymmetricAlgorithmNamesStatics_21(factory("Windows.Security.Cryptography.Core.AsymmetricAlgorithmNames", guidOf(0xcaf6fce4u, 0x67c0u, 0x46aau, 0x84f9752e77449f9buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val rsaSignPssSha384: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAsymmetricAlgorithmNamesStatics_22(factory("Windows.Security.Cryptography.Core.AsymmetricAlgorithmNames", guidOf(0xcaf6fce4u, 0x67c0u, 0x46aau, 0x84f9752e77449f9buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val rsaSignPssSha512: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAsymmetricAlgorithmNamesStatics_23(factory("Windows.Security.Cryptography.Core.AsymmetricAlgorithmNames", guidOf(0xcaf6fce4u, 0x67c0u, 0x46aau, 0x84f9752e77449f9buL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIAsymmetricKeyAlgorithmProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsymmetricKeyAlgorithmProvider_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIAsymmetricKeyAlgorithmProvider_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAsymmetricKeyAlgorithmProvider_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIAsymmetricKeyAlgorithmProvider_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAsymmetricKeyAlgorithmProvider_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIAsymmetricKeyAlgorithmProvider2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAsymmetricKeyAlgorithmProviderStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class AsymmetricKeyAlgorithmProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val algorithmName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAsymmetricKeyAlgorithmProvider_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun createKeyPair(keySize: UInt): windows.security.cryptography.core.CryptographicKey? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAsymmetricKeyAlgorithmProvider_7(ptr, keySize, out.ptr))
        out.value?.let { windows.security.cryptography.core.CryptographicKey(it) }
    }
    fun importKeyPair(keyBlob: Inspectable?): windows.security.cryptography.core.CryptographicKey? = memScoped {
        val q0 = keyBlob?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAsymmetricKeyAlgorithmProvider_8(ptr, q0, out.ptr))
        out.value?.let { windows.security.cryptography.core.CryptographicKey(it) }
    }
    fun importKeyPair(keyBlob: Inspectable?, BlobType: Int): windows.security.cryptography.core.CryptographicKey? = memScoped {
        val q0 = keyBlob?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAsymmetricKeyAlgorithmProvider_9(ptr, q0, BlobType, out.ptr))
        out.value?.let { windows.security.cryptography.core.CryptographicKey(it) }
    }
    fun importPublicKey(keyBlob: Inspectable?): windows.security.cryptography.core.CryptographicKey? = memScoped {
        val q0 = keyBlob?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAsymmetricKeyAlgorithmProvider_10(ptr, q0, out.ptr))
        out.value?.let { windows.security.cryptography.core.CryptographicKey(it) }
    }
    fun importPublicKey(keyBlob: Inspectable?, BlobType: Int): windows.security.cryptography.core.CryptographicKey? = memScoped {
        val q0 = keyBlob?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAsymmetricKeyAlgorithmProvider_11(ptr, q0, BlobType, out.ptr))
        out.value?.let { windows.security.cryptography.core.CryptographicKey(it) }
    }
    fun createKeyPairWithCurveName(curveName: String): windows.security.cryptography.core.CryptographicKey? = memScoped {
        val h0 = hstringOf(curveName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAsymmetricKeyAlgorithmProvider2_6(query(this@AsymmetricKeyAlgorithmProvider.ptr, guidOf(0x4e322a7eu, 0x7c4du, 0x4997u, 0xac4f1b848b36306euL)), h0, out.ptr))
        out.value?.let { windows.security.cryptography.core.CryptographicKey(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe8d2ff37u, 0x6259u, 0x4e88u, 0xb7e094191fde699euL)
        fun openAlgorithm(algorithm: String): windows.security.cryptography.core.AsymmetricKeyAlgorithmProvider? = memScoped {
            val h0 = hstringOf(algorithm)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAsymmetricKeyAlgorithmProviderStatics_6(factory("Windows.Security.Cryptography.Core.AsymmetricKeyAlgorithmProvider", guidOf(0x425bde18u, 0xa7f3u, 0x47a6u, 0xa8d2c48d6033a65cuL)), h0, out.ptr))
            out.value?.let { windows.security.cryptography.core.AsymmetricKeyAlgorithmProvider(it) }
        }
    
    }
}

object Capi1KdfTargetAlgorithm {
    const val NotAes: Int = 0
    const val Aes: Int = 1
}

private fun abiICryptographicEngineStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICryptographicEngineStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

val IID_IAsyncOperation_IBuffer: CValue<GUID> get() = guidOf(0x3bee8834u, 0xb9a7u, 0x5a80u, 0xa7465ef097227878uL)

private fun abiICryptographicEngineStatics2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiICryptographicEngineStatics2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICryptographicEngineStatics2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICryptographicEngineStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiICryptographicEngineStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiICryptographicEngineStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiICryptographicEngineStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiICryptographicEngineStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICryptographicEngineStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiICryptographicEngineStatics_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

class CryptographicEngine(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun signHashedData(key: windows.security.cryptography.core.CryptographicKey?, data: Inspectable?): windows.storage.streams.IBuffer? = memScoped {
            val q1 = data?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICryptographicEngineStatics2_6(factory("Windows.Security.Cryptography.Core.CryptographicEngine", guidOf(0x675948feu, 0xdf9fu, 0x4191u, 0x92c76ce6f58420e0uL)), key?.ptr, q1, out.ptr))
            out.value?.let { windows.storage.streams.IBuffer(it) }
        }
    
        fun verifySignatureWithHashInput(key: windows.security.cryptography.core.CryptographicKey?, data: Inspectable?, signature: Inspectable?): Boolean = memScoped {
            val q1 = data?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val q2 = signature?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<UByteVar>()
            checkHresult(abiICryptographicEngineStatics2_7(factory("Windows.Security.Cryptography.Core.CryptographicEngine", guidOf(0x675948feu, 0xdf9fu, 0x4191u, 0x92c76ce6f58420e0uL)), key?.ptr, q1, q2, out.ptr))
            out.value.toInt() != 0
        }
    
        suspend fun decryptAsync(key: windows.security.cryptography.core.CryptographicKey?, data: Inspectable?, iv: Inspectable?): windows.storage.streams.IBuffer? {
            val operation = memScoped {
                val q1 = data?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val q2 = iv?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICryptographicEngineStatics2_8(factory("Windows.Security.Cryptography.Core.CryptographicEngine", guidOf(0x675948feu, 0xdf9fu, 0x4191u, 0x92c76ce6f58420e0uL)), key?.ptr, q1, q2, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x51c3d2fdu, 0xb8a1u, 0x5620u, 0xb7467ee6d533aca3uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.storage.streams.IBuffer(it) }
                }
            }
        }
    
        suspend fun signAsync(key: windows.security.cryptography.core.CryptographicKey?, data: Inspectable?): windows.storage.streams.IBuffer? {
            val operation = memScoped {
                val q1 = data?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICryptographicEngineStatics2_9(factory("Windows.Security.Cryptography.Core.CryptographicEngine", guidOf(0x675948feu, 0xdf9fu, 0x4191u, 0x92c76ce6f58420e0uL)), key?.ptr, q1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x51c3d2fdu, 0xb8a1u, 0x5620u, 0xb7467ee6d533aca3uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.storage.streams.IBuffer(it) }
                }
            }
        }
    
        suspend fun signHashedDataAsync(key: windows.security.cryptography.core.CryptographicKey?, data: Inspectable?): windows.storage.streams.IBuffer? {
            val operation = memScoped {
                val q1 = data?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICryptographicEngineStatics2_10(factory("Windows.Security.Cryptography.Core.CryptographicEngine", guidOf(0x675948feu, 0xdf9fu, 0x4191u, 0x92c76ce6f58420e0uL)), key?.ptr, q1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x51c3d2fdu, 0xb8a1u, 0x5620u, 0xb7467ee6d533aca3uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.storage.streams.IBuffer(it) }
                }
            }
        }
    
        fun encrypt(key: windows.security.cryptography.core.CryptographicKey?, data: Inspectable?, iv: Inspectable?): windows.storage.streams.IBuffer? = memScoped {
            val q1 = data?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val q2 = iv?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICryptographicEngineStatics_6(factory("Windows.Security.Cryptography.Core.CryptographicEngine", guidOf(0x9fea0639u, 0x6ff7u, 0x4c85u, 0xa09595eb31715eb9uL)), key?.ptr, q1, q2, out.ptr))
            out.value?.let { windows.storage.streams.IBuffer(it) }
        }
    
        fun decrypt(key: windows.security.cryptography.core.CryptographicKey?, data: Inspectable?, iv: Inspectable?): windows.storage.streams.IBuffer? = memScoped {
            val q1 = data?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val q2 = iv?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICryptographicEngineStatics_7(factory("Windows.Security.Cryptography.Core.CryptographicEngine", guidOf(0x9fea0639u, 0x6ff7u, 0x4c85u, 0xa09595eb31715eb9uL)), key?.ptr, q1, q2, out.ptr))
            out.value?.let { windows.storage.streams.IBuffer(it) }
        }
    
        fun encryptAndAuthenticate(key: windows.security.cryptography.core.CryptographicKey?, data: Inspectable?, nonce: Inspectable?, authenticatedData: Inspectable?): windows.security.cryptography.core.EncryptedAndAuthenticatedData? = memScoped {
            val q1 = data?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val q2 = nonce?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val q3 = authenticatedData?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICryptographicEngineStatics_8(factory("Windows.Security.Cryptography.Core.CryptographicEngine", guidOf(0x9fea0639u, 0x6ff7u, 0x4c85u, 0xa09595eb31715eb9uL)), key?.ptr, q1, q2, q3, out.ptr))
            out.value?.let { windows.security.cryptography.core.EncryptedAndAuthenticatedData(it) }
        }
    
        fun decryptAndAuthenticate(key: windows.security.cryptography.core.CryptographicKey?, data: Inspectable?, nonce: Inspectable?, authenticationTag: Inspectable?, authenticatedData: Inspectable?): windows.storage.streams.IBuffer? = memScoped {
            val q1 = data?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val q2 = nonce?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val q3 = authenticationTag?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val q4 = authenticatedData?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICryptographicEngineStatics_9(factory("Windows.Security.Cryptography.Core.CryptographicEngine", guidOf(0x9fea0639u, 0x6ff7u, 0x4c85u, 0xa09595eb31715eb9uL)), key?.ptr, q1, q2, q3, q4, out.ptr))
            out.value?.let { windows.storage.streams.IBuffer(it) }
        }
    
        fun sign(key: windows.security.cryptography.core.CryptographicKey?, data: Inspectable?): windows.storage.streams.IBuffer? = memScoped {
            val q1 = data?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICryptographicEngineStatics_10(factory("Windows.Security.Cryptography.Core.CryptographicEngine", guidOf(0x9fea0639u, 0x6ff7u, 0x4c85u, 0xa09595eb31715eb9uL)), key?.ptr, q1, out.ptr))
            out.value?.let { windows.storage.streams.IBuffer(it) }
        }
    
        fun verifySignature(key: windows.security.cryptography.core.CryptographicKey?, data: Inspectable?, signature: Inspectable?): Boolean = memScoped {
            val q1 = data?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val q2 = signature?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<UByteVar>()
            checkHresult(abiICryptographicEngineStatics_11(factory("Windows.Security.Cryptography.Core.CryptographicEngine", guidOf(0x9fea0639u, 0x6ff7u, 0x4c85u, 0xa09595eb31715eb9uL)), key?.ptr, q1, q2, out.ptr))
            out.value.toInt() != 0
        }
    
        fun deriveKeyMaterial(key: windows.security.cryptography.core.CryptographicKey?, parameters: windows.security.cryptography.core.KeyDerivationParameters?, desiredKeySize: UInt): windows.storage.streams.IBuffer? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICryptographicEngineStatics_12(factory("Windows.Security.Cryptography.Core.CryptographicEngine", guidOf(0x9fea0639u, 0x6ff7u, 0x4c85u, 0xa09595eb31715eb9uL)), key?.ptr, parameters?.ptr, desiredKeySize, out.ptr))
            out.value?.let { windows.storage.streams.IBuffer(it) }
        }
    
    }
}

private fun abiIHashComputation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHashComputation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CryptographicHash(ptr: COpaquePointer) : Inspectable(ptr) {
    fun append(data: Inspectable?): Unit = memScoped {
        val q0 = data?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiIHashComputation_6(ptr, q0))
        Unit
    }
    fun getValueAndReset(): windows.storage.streams.IBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHashComputation_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5904d1b6u, 0xad31u, 0x4603u, 0xa3a4b1bda98e2562uL)
    }
}

private fun abiICryptographicKey_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICryptographicKey_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICryptographicKey_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICryptographicKey_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICryptographicKey_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class CryptographicKey(ptr: COpaquePointer) : Inspectable(ptr) {
    val keySize: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICryptographicKey_6(ptr, out.ptr))
        out.value
    }
    fun export(): windows.storage.streams.IBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICryptographicKey_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    fun export(BlobType: Int): windows.storage.streams.IBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICryptographicKey_8(ptr, BlobType, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    fun exportPublicKey(): windows.storage.streams.IBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICryptographicKey_9(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    fun exportPublicKey(BlobType: Int): windows.storage.streams.IBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICryptographicKey_10(ptr, BlobType, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xed2a3b70u, 0x8e7bu, 0x4009u, 0x8401ffd1a62eeb27uL)
    }
}

object CryptographicPadding {
    const val None: Int = 0
    const val RsaOaep: Int = 1
    const val RsaPkcs1V15: Int = 2
    const val RsaPss: Int = 3
}

object CryptographicPrivateKeyBlobType {
    const val Pkcs8RawPrivateKeyInfo: Int = 0
    const val Pkcs1RsaPrivateKey: Int = 1
    const val BCryptPrivateKey: Int = 2
    const val Capi1PrivateKey: Int = 3
    const val BCryptEccFullPrivateKey: Int = 4
}

object CryptographicPublicKeyBlobType {
    const val X509SubjectPublicKeyInfo: Int = 0
    const val Pkcs1RsaPublicKey: Int = 1
    const val BCryptPublicKey: Int = 2
    const val Capi1PublicKey: Int = 3
    const val BCryptEccFullPublicKey: Int = 4
}

private fun abiIEccCurveNamesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEccCurveNamesStatics_50(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_17701(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_17702(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_17701(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_17702(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIEccCurveNamesStatics_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EccCurveNames(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val brainpoolP160r1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_6(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val brainpoolP160t1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_7(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val brainpoolP192r1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_8(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val brainpoolP192t1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_9(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val brainpoolP224r1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_10(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val brainpoolP224t1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_11(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val brainpoolP256r1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_12(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val brainpoolP256t1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_13(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val brainpoolP320r1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_14(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val brainpoolP320t1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_15(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val brainpoolP384r1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_16(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val brainpoolP384t1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_17(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val brainpoolP512r1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_18(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val brainpoolP512t1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_19(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val curve25519: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_20(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val ec192wapi: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_21(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val nistP192: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_22(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val nistP224: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_23(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val nistP256: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_24(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val nistP384: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_25(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val nistP521: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_26(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val numsP256t1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_27(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val numsP384t1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_28(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val numsP512t1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_29(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val secP160k1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_30(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val secP160r1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_31(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val secP160r2: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_32(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val secP192k1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_33(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val secP192r1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_34(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val secP224k1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_35(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val secP224r1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_36(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val secP256k1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_37(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val secP256r1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_38(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val secP384r1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_39(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val secP521r1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_40(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val wtls7: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_41(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val wtls9: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_42(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val wtls12: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_43(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val x962P192v1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_44(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val x962P192v2: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_45(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val x962P192v3: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_46(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val x962P239v1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_47(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val x962P239v2: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_48(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val x962P239v3: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_49(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val x962P256v1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_50(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val allEccCurveNames: windows.security.cryptography.core.IVectorView_String? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEccCurveNamesStatics_51(factory("Windows.Security.Cryptography.Core.EccCurveNames", guidOf(0xb3ff930cu, 0xaeebu, 0x409eu, 0xb7d49b95295aaecfuL)), out.ptr))
            out.value?.let { windows.security.cryptography.core.IVectorView_String(it) }
        }
    
    }
}

private fun abiIEncryptedAndAuthenticatedData_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEncryptedAndAuthenticatedData_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EncryptedAndAuthenticatedData(ptr: COpaquePointer) : Inspectable(ptr) {
    val encryptedData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEncryptedAndAuthenticatedData_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val authenticationTag: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEncryptedAndAuthenticatedData_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6fa42fe7u, 0x1ecbu, 0x4b00u, 0xbea560b83f862f17uL)
    }
}

private fun abiIHashAlgorithmNamesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHashAlgorithmNamesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHashAlgorithmNamesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHashAlgorithmNamesStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHashAlgorithmNamesStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HashAlgorithmNames(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val md5: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHashAlgorithmNamesStatics_6(factory("Windows.Security.Cryptography.Core.HashAlgorithmNames", guidOf(0x6b5e0516u, 0xde96u, 0x4f0au, 0x8d57dcc9dae36c76uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val sha1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHashAlgorithmNamesStatics_7(factory("Windows.Security.Cryptography.Core.HashAlgorithmNames", guidOf(0x6b5e0516u, 0xde96u, 0x4f0au, 0x8d57dcc9dae36c76uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val sha256: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHashAlgorithmNamesStatics_8(factory("Windows.Security.Cryptography.Core.HashAlgorithmNames", guidOf(0x6b5e0516u, 0xde96u, 0x4f0au, 0x8d57dcc9dae36c76uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val sha384: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHashAlgorithmNamesStatics_9(factory("Windows.Security.Cryptography.Core.HashAlgorithmNames", guidOf(0x6b5e0516u, 0xde96u, 0x4f0au, 0x8d57dcc9dae36c76uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val sha512: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHashAlgorithmNamesStatics_10(factory("Windows.Security.Cryptography.Core.HashAlgorithmNames", guidOf(0x6b5e0516u, 0xde96u, 0x4f0au, 0x8d57dcc9dae36c76uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIHashAlgorithmProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHashAlgorithmProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHashAlgorithmProvider_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHashAlgorithmProvider_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHashAlgorithmProviderStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class HashAlgorithmProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val algorithmName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHashAlgorithmProvider_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val hashLength: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIHashAlgorithmProvider_7(ptr, out.ptr))
        out.value
    }
    fun hashData(data: Inspectable?): windows.storage.streams.IBuffer? = memScoped {
        val q0 = data?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHashAlgorithmProvider_8(ptr, q0, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    fun createHash(): windows.security.cryptography.core.CryptographicHash? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHashAlgorithmProvider_9(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.core.CryptographicHash(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbe9b3080u, 0xb2c3u, 0x422bu, 0xbce1ec90efb5d7b5uL)
        fun openAlgorithm(algorithm: String): windows.security.cryptography.core.HashAlgorithmProvider? = memScoped {
            val h0 = hstringOf(algorithm)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHashAlgorithmProviderStatics_6(factory("Windows.Security.Cryptography.Core.HashAlgorithmProvider", guidOf(0x9fac9741u, 0x5cc4u, 0x4336u, 0xae386212b75a915auL)), h0, out.ptr))
            out.value?.let { windows.security.cryptography.core.HashAlgorithmProvider(it) }
        }
    
    }
}

private fun abiIKeyDerivationAlgorithmNamesStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyDerivationAlgorithmNamesStatics2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyDerivationAlgorithmNamesStatics2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyDerivationAlgorithmNamesStatics2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyDerivationAlgorithmNamesStatics2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyDerivationAlgorithmNamesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyDerivationAlgorithmNamesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyDerivationAlgorithmNamesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyDerivationAlgorithmNamesStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyDerivationAlgorithmNamesStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyDerivationAlgorithmNamesStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyDerivationAlgorithmNamesStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyDerivationAlgorithmNamesStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyDerivationAlgorithmNamesStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyDerivationAlgorithmNamesStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyDerivationAlgorithmNamesStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyDerivationAlgorithmNamesStatics_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyDerivationAlgorithmNamesStatics_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyDerivationAlgorithmNamesStatics_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyDerivationAlgorithmNamesStatics_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KeyDerivationAlgorithmNames(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val capiKdfMd5: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyDerivationAlgorithmNamesStatics2_6(factory("Windows.Security.Cryptography.Core.KeyDerivationAlgorithmNames", guidOf(0x57953fabu, 0x6044u, 0x466fu, 0x97f4337b7808384duL)), out.ptr))
            takeHstring(out.value)
        }
    
        val capiKdfSha1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyDerivationAlgorithmNamesStatics2_7(factory("Windows.Security.Cryptography.Core.KeyDerivationAlgorithmNames", guidOf(0x57953fabu, 0x6044u, 0x466fu, 0x97f4337b7808384duL)), out.ptr))
            takeHstring(out.value)
        }
    
        val capiKdfSha256: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyDerivationAlgorithmNamesStatics2_8(factory("Windows.Security.Cryptography.Core.KeyDerivationAlgorithmNames", guidOf(0x57953fabu, 0x6044u, 0x466fu, 0x97f4337b7808384duL)), out.ptr))
            takeHstring(out.value)
        }
    
        val capiKdfSha384: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyDerivationAlgorithmNamesStatics2_9(factory("Windows.Security.Cryptography.Core.KeyDerivationAlgorithmNames", guidOf(0x57953fabu, 0x6044u, 0x466fu, 0x97f4337b7808384duL)), out.ptr))
            takeHstring(out.value)
        }
    
        val capiKdfSha512: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyDerivationAlgorithmNamesStatics2_10(factory("Windows.Security.Cryptography.Core.KeyDerivationAlgorithmNames", guidOf(0x57953fabu, 0x6044u, 0x466fu, 0x97f4337b7808384duL)), out.ptr))
            takeHstring(out.value)
        }
    
        val pbkdf2Md5: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyDerivationAlgorithmNamesStatics_6(factory("Windows.Security.Cryptography.Core.KeyDerivationAlgorithmNames", guidOf(0x7b6e363eu, 0x94d2u, 0x4739u, 0xa57b022e0c3a402auL)), out.ptr))
            takeHstring(out.value)
        }
    
        val pbkdf2Sha1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyDerivationAlgorithmNamesStatics_7(factory("Windows.Security.Cryptography.Core.KeyDerivationAlgorithmNames", guidOf(0x7b6e363eu, 0x94d2u, 0x4739u, 0xa57b022e0c3a402auL)), out.ptr))
            takeHstring(out.value)
        }
    
        val pbkdf2Sha256: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyDerivationAlgorithmNamesStatics_8(factory("Windows.Security.Cryptography.Core.KeyDerivationAlgorithmNames", guidOf(0x7b6e363eu, 0x94d2u, 0x4739u, 0xa57b022e0c3a402auL)), out.ptr))
            takeHstring(out.value)
        }
    
        val pbkdf2Sha384: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyDerivationAlgorithmNamesStatics_9(factory("Windows.Security.Cryptography.Core.KeyDerivationAlgorithmNames", guidOf(0x7b6e363eu, 0x94d2u, 0x4739u, 0xa57b022e0c3a402auL)), out.ptr))
            takeHstring(out.value)
        }
    
        val pbkdf2Sha512: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyDerivationAlgorithmNamesStatics_10(factory("Windows.Security.Cryptography.Core.KeyDerivationAlgorithmNames", guidOf(0x7b6e363eu, 0x94d2u, 0x4739u, 0xa57b022e0c3a402auL)), out.ptr))
            takeHstring(out.value)
        }
    
        val sp800108CtrHmacMd5: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyDerivationAlgorithmNamesStatics_11(factory("Windows.Security.Cryptography.Core.KeyDerivationAlgorithmNames", guidOf(0x7b6e363eu, 0x94d2u, 0x4739u, 0xa57b022e0c3a402auL)), out.ptr))
            takeHstring(out.value)
        }
    
        val sp800108CtrHmacSha1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyDerivationAlgorithmNamesStatics_12(factory("Windows.Security.Cryptography.Core.KeyDerivationAlgorithmNames", guidOf(0x7b6e363eu, 0x94d2u, 0x4739u, 0xa57b022e0c3a402auL)), out.ptr))
            takeHstring(out.value)
        }
    
        val sp800108CtrHmacSha256: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyDerivationAlgorithmNamesStatics_13(factory("Windows.Security.Cryptography.Core.KeyDerivationAlgorithmNames", guidOf(0x7b6e363eu, 0x94d2u, 0x4739u, 0xa57b022e0c3a402auL)), out.ptr))
            takeHstring(out.value)
        }
    
        val sp800108CtrHmacSha384: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyDerivationAlgorithmNamesStatics_14(factory("Windows.Security.Cryptography.Core.KeyDerivationAlgorithmNames", guidOf(0x7b6e363eu, 0x94d2u, 0x4739u, 0xa57b022e0c3a402auL)), out.ptr))
            takeHstring(out.value)
        }
    
        val sp800108CtrHmacSha512: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyDerivationAlgorithmNamesStatics_15(factory("Windows.Security.Cryptography.Core.KeyDerivationAlgorithmNames", guidOf(0x7b6e363eu, 0x94d2u, 0x4739u, 0xa57b022e0c3a402auL)), out.ptr))
            takeHstring(out.value)
        }
    
        val sp80056aConcatMd5: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyDerivationAlgorithmNamesStatics_16(factory("Windows.Security.Cryptography.Core.KeyDerivationAlgorithmNames", guidOf(0x7b6e363eu, 0x94d2u, 0x4739u, 0xa57b022e0c3a402auL)), out.ptr))
            takeHstring(out.value)
        }
    
        val sp80056aConcatSha1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyDerivationAlgorithmNamesStatics_17(factory("Windows.Security.Cryptography.Core.KeyDerivationAlgorithmNames", guidOf(0x7b6e363eu, 0x94d2u, 0x4739u, 0xa57b022e0c3a402auL)), out.ptr))
            takeHstring(out.value)
        }
    
        val sp80056aConcatSha256: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyDerivationAlgorithmNamesStatics_18(factory("Windows.Security.Cryptography.Core.KeyDerivationAlgorithmNames", guidOf(0x7b6e363eu, 0x94d2u, 0x4739u, 0xa57b022e0c3a402auL)), out.ptr))
            takeHstring(out.value)
        }
    
        val sp80056aConcatSha384: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyDerivationAlgorithmNamesStatics_19(factory("Windows.Security.Cryptography.Core.KeyDerivationAlgorithmNames", guidOf(0x7b6e363eu, 0x94d2u, 0x4739u, 0xa57b022e0c3a402auL)), out.ptr))
            takeHstring(out.value)
        }
    
        val sp80056aConcatSha512: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyDerivationAlgorithmNamesStatics_20(factory("Windows.Security.Cryptography.Core.KeyDerivationAlgorithmNames", guidOf(0x7b6e363eu, 0x94d2u, 0x4739u, 0xa57b022e0c3a402auL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIKeyDerivationAlgorithmProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyDerivationAlgorithmProvider_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIKeyDerivationAlgorithmProviderStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class KeyDerivationAlgorithmProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val algorithmName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyDerivationAlgorithmProvider_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun createKey(keyMaterial: Inspectable?): windows.security.cryptography.core.CryptographicKey? = memScoped {
        val q0 = keyMaterial?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyDerivationAlgorithmProvider_7(ptr, q0, out.ptr))
        out.value?.let { windows.security.cryptography.core.CryptographicKey(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe1fba83bu, 0x4671u, 0x43b7u, 0x9158763aaa98b6bfuL)
        fun openAlgorithm(algorithm: String): windows.security.cryptography.core.KeyDerivationAlgorithmProvider? = memScoped {
            val h0 = hstringOf(algorithm)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyDerivationAlgorithmProviderStatics_6(factory("Windows.Security.Cryptography.Core.KeyDerivationAlgorithmProvider", guidOf(0xa22097au, 0xa1cu, 0x443bu, 0x9418b9498aeb1603uL)), h0, out.ptr))
            out.value?.let { windows.security.cryptography.core.KeyDerivationAlgorithmProvider(it) }
        }
    
    }
}

private fun abiIKeyDerivationParameters_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyDerivationParameters_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyDerivationParameters_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyDerivationParameters2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyDerivationParameters2_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIKeyDerivationParametersStatics2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIKeyDerivationParametersStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIKeyDerivationParametersStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIKeyDerivationParametersStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

class KeyDerivationParameters(ptr: COpaquePointer) : Inspectable(ptr) {
    var kdfGenericBinary: windows.storage.streams.IBuffer?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyDerivationParameters_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiIKeyDerivationParameters_7(ptr, q0))
        }
    val iterationCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIKeyDerivationParameters_8(ptr, out.ptr))
        out.value
    }
    var capi1KdfTargetAlgorithm: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIKeyDerivationParameters2_6(query(this@KeyDerivationParameters.ptr, guidOf(0xcd4166d1u, 0x417eu, 0x4f4cu, 0xb666c0d879f3f8e0uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIKeyDerivationParameters2_7(query(this@KeyDerivationParameters.ptr, guidOf(0xcd4166d1u, 0x417eu, 0x4f4cu, 0xb666c0d879f3f8e0uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7bf05967u, 0x47bu, 0x4a8cu, 0x964a469ffd5522e2uL)
        fun buildForCapi1Kdf(capi1KdfTargetAlgorithm: Int): windows.security.cryptography.core.KeyDerivationParameters? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyDerivationParametersStatics2_6(factory("Windows.Security.Cryptography.Core.KeyDerivationParameters", guidOf(0xa5783dd5u, 0x58e3u, 0x4efbu, 0xb283a1653126e1beuL)), capi1KdfTargetAlgorithm, out.ptr))
            out.value?.let { windows.security.cryptography.core.KeyDerivationParameters(it) }
        }
    
        fun buildForPbkdf2(pbkdf2Salt: Inspectable?, iterationCount: UInt): windows.security.cryptography.core.KeyDerivationParameters? = memScoped {
            val q0 = pbkdf2Salt?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyDerivationParametersStatics_6(factory("Windows.Security.Cryptography.Core.KeyDerivationParameters", guidOf(0xea961fbeu, 0xf37fu, 0x4146u, 0x9dfea456f1735f4buL)), q0, iterationCount, out.ptr))
            out.value?.let { windows.security.cryptography.core.KeyDerivationParameters(it) }
        }
    
        fun buildForSP800108(label: Inspectable?, context: Inspectable?): windows.security.cryptography.core.KeyDerivationParameters? = memScoped {
            val q0 = label?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val q1 = context?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyDerivationParametersStatics_7(factory("Windows.Security.Cryptography.Core.KeyDerivationParameters", guidOf(0xea961fbeu, 0xf37fu, 0x4146u, 0x9dfea456f1735f4buL)), q0, q1, out.ptr))
            out.value?.let { windows.security.cryptography.core.KeyDerivationParameters(it) }
        }
    
        fun buildForSP80056a(algorithmId: Inspectable?, partyUInfo: Inspectable?, partyVInfo: Inspectable?, suppPubInfo: Inspectable?, suppPrivInfo: Inspectable?): windows.security.cryptography.core.KeyDerivationParameters? = memScoped {
            val q0 = algorithmId?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val q1 = partyUInfo?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val q2 = partyVInfo?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val q3 = suppPubInfo?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val q4 = suppPrivInfo?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyDerivationParametersStatics_8(factory("Windows.Security.Cryptography.Core.KeyDerivationParameters", guidOf(0xea961fbeu, 0xf37fu, 0x4146u, 0x9dfea456f1735f4buL)), q0, q1, q2, q3, q4, out.ptr))
            out.value?.let { windows.security.cryptography.core.KeyDerivationParameters(it) }
        }
    
    }
}

private fun abiIMacAlgorithmNamesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMacAlgorithmNamesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMacAlgorithmNamesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMacAlgorithmNamesStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMacAlgorithmNamesStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMacAlgorithmNamesStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MacAlgorithmNames(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val hmacMd5: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMacAlgorithmNamesStatics_6(factory("Windows.Security.Cryptography.Core.MacAlgorithmNames", guidOf(0x41412678u, 0xfb1eu, 0x43a4u, 0x895ea9026e4390a3uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val hmacSha1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMacAlgorithmNamesStatics_7(factory("Windows.Security.Cryptography.Core.MacAlgorithmNames", guidOf(0x41412678u, 0xfb1eu, 0x43a4u, 0x895ea9026e4390a3uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val hmacSha256: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMacAlgorithmNamesStatics_8(factory("Windows.Security.Cryptography.Core.MacAlgorithmNames", guidOf(0x41412678u, 0xfb1eu, 0x43a4u, 0x895ea9026e4390a3uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val hmacSha384: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMacAlgorithmNamesStatics_9(factory("Windows.Security.Cryptography.Core.MacAlgorithmNames", guidOf(0x41412678u, 0xfb1eu, 0x43a4u, 0x895ea9026e4390a3uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val hmacSha512: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMacAlgorithmNamesStatics_10(factory("Windows.Security.Cryptography.Core.MacAlgorithmNames", guidOf(0x41412678u, 0xfb1eu, 0x43a4u, 0x895ea9026e4390a3uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val aesCmac: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMacAlgorithmNamesStatics_11(factory("Windows.Security.Cryptography.Core.MacAlgorithmNames", guidOf(0x41412678u, 0xfb1eu, 0x43a4u, 0x895ea9026e4390a3uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIMacAlgorithmProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMacAlgorithmProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMacAlgorithmProvider_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMacAlgorithmProvider2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMacAlgorithmProviderStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class MacAlgorithmProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val algorithmName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMacAlgorithmProvider_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val macLength: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMacAlgorithmProvider_7(ptr, out.ptr))
        out.value
    }
    fun createKey(keyMaterial: Inspectable?): windows.security.cryptography.core.CryptographicKey? = memScoped {
        val q0 = keyMaterial?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMacAlgorithmProvider_8(ptr, q0, out.ptr))
        out.value?.let { windows.security.cryptography.core.CryptographicKey(it) }
    }
    fun createHash(keyMaterial: Inspectable?): windows.security.cryptography.core.CryptographicHash? = memScoped {
        val q0 = keyMaterial?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMacAlgorithmProvider2_6(query(this@MacAlgorithmProvider.ptr, guidOf(0x6da32a15u, 0xd931u, 0x42edu, 0x8e7ec301caee119cuL)), q0, out.ptr))
        out.value?.let { windows.security.cryptography.core.CryptographicHash(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4a3fc5c3u, 0x1cbdu, 0x41ceu, 0xa092aa0bc5d2d2f5uL)
        fun openAlgorithm(algorithm: String): windows.security.cryptography.core.MacAlgorithmProvider? = memScoped {
            val h0 = hstringOf(algorithm)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMacAlgorithmProviderStatics_6(factory("Windows.Security.Cryptography.Core.MacAlgorithmProvider", guidOf(0xc9bdc147u, 0xcc77u, 0x4df0u, 0x9e4eb921e080644cuL)), h0, out.ptr))
            out.value?.let { windows.security.cryptography.core.MacAlgorithmProvider(it) }
        }
    
    }
}

val IID_IAsyncOperation_CryptographicKey: CValue<GUID> get() = guidOf(0x81ca789bu, 0x98dfu, 0x5c6au, 0x9531966238e3e7aeuL)

private fun abiIPersistedKeyProviderStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIPersistedKeyProviderStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

class PersistedKeyProvider(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun openKeyPairFromCertificateAsync(certificate: windows.security.cryptography.certificates.Certificate?, hashAlgorithmName: String, padding: Int): windows.security.cryptography.core.CryptographicKey? {
            val operation = memScoped {
                val h1 = hstringOf(hashAlgorithmName)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPersistedKeyProviderStatics_6(factory("Windows.Security.Cryptography.Core.PersistedKeyProvider", guidOf(0x77274814u, 0xd9d4u, 0x4cf5u, 0xb668e0457df30894uL)), certificate?.ptr, h1, padding, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x4ca4378u, 0xf594u, 0x5de6u, 0xa555304f62cb4fafuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.cryptography.core.CryptographicKey(it) }
                }
            }
        }
    
        fun openPublicKeyFromCertificate(certificate: windows.security.cryptography.certificates.Certificate?, hashAlgorithmName: String, padding: Int): windows.security.cryptography.core.CryptographicKey? = memScoped {
            val h1 = hstringOf(hashAlgorithmName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPersistedKeyProviderStatics_7(factory("Windows.Security.Cryptography.Core.PersistedKeyProvider", guidOf(0x77274814u, 0xd9d4u, 0x4cf5u, 0xb668e0457df30894uL)), certificate?.ptr, h1, padding, out.ptr))
            out.value?.let { windows.security.cryptography.core.CryptographicKey(it) }
        }
    
    }
}

private fun abiISymmetricAlgorithmNamesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISymmetricAlgorithmNamesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISymmetricAlgorithmNamesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISymmetricAlgorithmNamesStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISymmetricAlgorithmNamesStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISymmetricAlgorithmNamesStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISymmetricAlgorithmNamesStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISymmetricAlgorithmNamesStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISymmetricAlgorithmNamesStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISymmetricAlgorithmNamesStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISymmetricAlgorithmNamesStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISymmetricAlgorithmNamesStatics_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISymmetricAlgorithmNamesStatics_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISymmetricAlgorithmNamesStatics_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISymmetricAlgorithmNamesStatics_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISymmetricAlgorithmNamesStatics_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISymmetricAlgorithmNamesStatics_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISymmetricAlgorithmNamesStatics_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISymmetricAlgorithmNamesStatics_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SymmetricAlgorithmNames(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val desCbc: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISymmetricAlgorithmNamesStatics_6(factory("Windows.Security.Cryptography.Core.SymmetricAlgorithmNames", guidOf(0x6870727bu, 0xc996u, 0x4eaeu, 0x84d779b2aeb73b9cuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val desEcb: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISymmetricAlgorithmNamesStatics_7(factory("Windows.Security.Cryptography.Core.SymmetricAlgorithmNames", guidOf(0x6870727bu, 0xc996u, 0x4eaeu, 0x84d779b2aeb73b9cuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val tripleDesCbc: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISymmetricAlgorithmNamesStatics_8(factory("Windows.Security.Cryptography.Core.SymmetricAlgorithmNames", guidOf(0x6870727bu, 0xc996u, 0x4eaeu, 0x84d779b2aeb73b9cuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val tripleDesEcb: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISymmetricAlgorithmNamesStatics_9(factory("Windows.Security.Cryptography.Core.SymmetricAlgorithmNames", guidOf(0x6870727bu, 0xc996u, 0x4eaeu, 0x84d779b2aeb73b9cuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val rc2Cbc: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISymmetricAlgorithmNamesStatics_10(factory("Windows.Security.Cryptography.Core.SymmetricAlgorithmNames", guidOf(0x6870727bu, 0xc996u, 0x4eaeu, 0x84d779b2aeb73b9cuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val rc2Ecb: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISymmetricAlgorithmNamesStatics_11(factory("Windows.Security.Cryptography.Core.SymmetricAlgorithmNames", guidOf(0x6870727bu, 0xc996u, 0x4eaeu, 0x84d779b2aeb73b9cuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val aesCbc: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISymmetricAlgorithmNamesStatics_12(factory("Windows.Security.Cryptography.Core.SymmetricAlgorithmNames", guidOf(0x6870727bu, 0xc996u, 0x4eaeu, 0x84d779b2aeb73b9cuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val aesEcb: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISymmetricAlgorithmNamesStatics_13(factory("Windows.Security.Cryptography.Core.SymmetricAlgorithmNames", guidOf(0x6870727bu, 0xc996u, 0x4eaeu, 0x84d779b2aeb73b9cuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val aesGcm: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISymmetricAlgorithmNamesStatics_14(factory("Windows.Security.Cryptography.Core.SymmetricAlgorithmNames", guidOf(0x6870727bu, 0xc996u, 0x4eaeu, 0x84d779b2aeb73b9cuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val aesCcm: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISymmetricAlgorithmNamesStatics_15(factory("Windows.Security.Cryptography.Core.SymmetricAlgorithmNames", guidOf(0x6870727bu, 0xc996u, 0x4eaeu, 0x84d779b2aeb73b9cuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val aesCbcPkcs7: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISymmetricAlgorithmNamesStatics_16(factory("Windows.Security.Cryptography.Core.SymmetricAlgorithmNames", guidOf(0x6870727bu, 0xc996u, 0x4eaeu, 0x84d779b2aeb73b9cuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val aesEcbPkcs7: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISymmetricAlgorithmNamesStatics_17(factory("Windows.Security.Cryptography.Core.SymmetricAlgorithmNames", guidOf(0x6870727bu, 0xc996u, 0x4eaeu, 0x84d779b2aeb73b9cuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val desCbcPkcs7: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISymmetricAlgorithmNamesStatics_18(factory("Windows.Security.Cryptography.Core.SymmetricAlgorithmNames", guidOf(0x6870727bu, 0xc996u, 0x4eaeu, 0x84d779b2aeb73b9cuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val desEcbPkcs7: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISymmetricAlgorithmNamesStatics_19(factory("Windows.Security.Cryptography.Core.SymmetricAlgorithmNames", guidOf(0x6870727bu, 0xc996u, 0x4eaeu, 0x84d779b2aeb73b9cuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val tripleDesCbcPkcs7: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISymmetricAlgorithmNamesStatics_20(factory("Windows.Security.Cryptography.Core.SymmetricAlgorithmNames", guidOf(0x6870727bu, 0xc996u, 0x4eaeu, 0x84d779b2aeb73b9cuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val tripleDesEcbPkcs7: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISymmetricAlgorithmNamesStatics_21(factory("Windows.Security.Cryptography.Core.SymmetricAlgorithmNames", guidOf(0x6870727bu, 0xc996u, 0x4eaeu, 0x84d779b2aeb73b9cuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val rc2CbcPkcs7: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISymmetricAlgorithmNamesStatics_22(factory("Windows.Security.Cryptography.Core.SymmetricAlgorithmNames", guidOf(0x6870727bu, 0xc996u, 0x4eaeu, 0x84d779b2aeb73b9cuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val rc2EcbPkcs7: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISymmetricAlgorithmNamesStatics_23(factory("Windows.Security.Cryptography.Core.SymmetricAlgorithmNames", guidOf(0x6870727bu, 0xc996u, 0x4eaeu, 0x84d779b2aeb73b9cuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val rc4: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISymmetricAlgorithmNamesStatics_24(factory("Windows.Security.Cryptography.Core.SymmetricAlgorithmNames", guidOf(0x6870727bu, 0xc996u, 0x4eaeu, 0x84d779b2aeb73b9cuL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiISymmetricKeyAlgorithmProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISymmetricKeyAlgorithmProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISymmetricKeyAlgorithmProvider_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISymmetricKeyAlgorithmProviderStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SymmetricKeyAlgorithmProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val algorithmName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISymmetricKeyAlgorithmProvider_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val blockLength: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISymmetricKeyAlgorithmProvider_7(ptr, out.ptr))
        out.value
    }
    fun createSymmetricKey(keyMaterial: Inspectable?): windows.security.cryptography.core.CryptographicKey? = memScoped {
        val q0 = keyMaterial?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISymmetricKeyAlgorithmProvider_8(ptr, q0, out.ptr))
        out.value?.let { windows.security.cryptography.core.CryptographicKey(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d7e4a33u, 0x3bd0u, 0x4902u, 0x8ac8470d50d21376uL)
        fun openAlgorithm(algorithm: String): windows.security.cryptography.core.SymmetricKeyAlgorithmProvider? = memScoped {
            val h0 = hstringOf(algorithm)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISymmetricKeyAlgorithmProviderStatics_6(factory("Windows.Security.Cryptography.Core.SymmetricKeyAlgorithmProvider", guidOf(0x8d3b2326u, 0x1f37u, 0x491fu, 0xb60ef5431b26b483uL)), h0, out.ptr))
            out.value?.let { windows.security.cryptography.core.SymmetricKeyAlgorithmProvider(it) }
        }
    
    }
}

