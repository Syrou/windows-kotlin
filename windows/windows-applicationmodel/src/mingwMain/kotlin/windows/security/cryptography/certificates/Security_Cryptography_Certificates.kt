@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.security.cryptography.certificates

import kotlinx.cinterop.*
import windows.runtime.*

val IID_IIterable_Certificate: CValue<GUID> get() = guidOf(0xc7d1423u, 0xe8fdu, 0x5a91u, 0xb55c8bfbe7ac2d40uL)

val IID_IIterator_Certificate: CValue<GUID> get() = guidOf(0x676fc159u, 0xf15cu, 0x58bdu, 0x91a728f7e795c756uL)

private fun abiIIterator_1_6_17395(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_17396(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_17397(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_Certificate(ptr: COpaquePointer) : ComIterator<windows.security.cryptography.certificates.Certificate?>(ptr) {
    override val current: windows.security.cryptography.certificates.Certificate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_17395(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.Certificate(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_17396(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_17397(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x676fc159u, 0xf15cu, 0x58bdu, 0x91a728f7e795c756uL)
    }
}

private fun abiIIterable_1_6_17398(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_Certificate(ptr: COpaquePointer) : ComIterable<windows.security.cryptography.certificates.Certificate?>(ptr) {
    override fun first(): windows.security.cryptography.certificates.IIterator_Certificate? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_17398(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.IIterator_Certificate(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc7d1423u, 0xe8fdu, 0x5a91u, 0xb55c8bfbe7ac2d40uL)
    }
}

val IID_IAsyncOperation_CertificateChain: CValue<GUID> get() = guidOf(0xf618c7d4u, 0xaee1u, 0x58aeu, 0xafe8fc336daf0395uL)

private fun abiICertificate_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICertificate_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICertificate_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificate_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificate_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificate_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificate_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificate_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificate_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_17408(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_17409(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_17408(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_17409(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiICertificate_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificate_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificate_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificate2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificate2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificate2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificate2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificate2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificate2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificate3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificate3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificate3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class Certificate(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(certBlob: Inspectable?) : this(newCertificate0(certBlob))
    suspend fun buildChainAsync(certificates: Inspectable?): windows.security.cryptography.certificates.CertificateChain? {
        val operation = memScoped {
            val q0 = certificates?.let { query(it.ptr, guidOf(0xc7d1423u, 0xe8fdu, 0x5a91u, 0xb55c8bfbe7ac2d40uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICertificate_6(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x4c3f50e9u, 0x90e3u, 0x5a30u, 0x90154aa0376904f3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.security.cryptography.certificates.CertificateChain(it) }
            }
        }
    }
    suspend fun buildChainAsync(certificates: Inspectable?, parameters: windows.security.cryptography.certificates.ChainBuildingParameters?): windows.security.cryptography.certificates.CertificateChain? {
        val operation = memScoped {
            val q0 = certificates?.let { query(it.ptr, guidOf(0xc7d1423u, 0xe8fdu, 0x5a91u, 0xb55c8bfbe7ac2d40uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICertificate_7(ptr, q0, parameters?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x4c3f50e9u, 0x90e3u, 0x5a30u, 0x90154aa0376904f3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.security.cryptography.certificates.CertificateChain(it) }
            }
        }
    }
    fun getCertificateBlob(): windows.storage.streams.IBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICertificate_11(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val subject: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICertificate_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    val issuer: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICertificate_13(ptr, out.ptr))
        takeHstring(out.value)
    }
    val hasPrivateKey: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICertificate_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isStronglyProtected: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICertificate_15(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val validFrom: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICertificate_16(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val validTo: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICertificate_17(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val enhancedKeyUsages: windows.security.cryptography.certificates.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICertificate_18(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.IVectorView_String(it) }
    }
    var friendlyName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICertificate_20(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICertificate_19(ptr, h0))
        }
    val isSecurityDeviceBound: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICertificate2_6(query(this@Certificate.ptr, guidOf(0x17b8374cu, 0x8a25u, 0x4d96u, 0xa4928fc29ac4fda6uL)), out.ptr))
        out.value.toInt() != 0
    }
    val keyUsages: windows.security.cryptography.certificates.CertificateKeyUsages? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICertificate2_7(query(this@Certificate.ptr, guidOf(0x17b8374cu, 0x8a25u, 0x4d96u, 0xa4928fc29ac4fda6uL)), out.ptr))
        out.value?.let { windows.security.cryptography.certificates.CertificateKeyUsages(it) }
    }
    val keyAlgorithmName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICertificate2_8(query(this@Certificate.ptr, guidOf(0x17b8374cu, 0x8a25u, 0x4d96u, 0xa4928fc29ac4fda6uL)), out.ptr))
        takeHstring(out.value)
    }
    val signatureAlgorithmName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICertificate2_9(query(this@Certificate.ptr, guidOf(0x17b8374cu, 0x8a25u, 0x4d96u, 0xa4928fc29ac4fda6uL)), out.ptr))
        takeHstring(out.value)
    }
    val signatureHashAlgorithmName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICertificate2_10(query(this@Certificate.ptr, guidOf(0x17b8374cu, 0x8a25u, 0x4d96u, 0xa4928fc29ac4fda6uL)), out.ptr))
        takeHstring(out.value)
    }
    val subjectAlternativeName: windows.security.cryptography.certificates.SubjectAlternativeNameInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICertificate2_11(query(this@Certificate.ptr, guidOf(0x17b8374cu, 0x8a25u, 0x4d96u, 0xa4928fc29ac4fda6uL)), out.ptr))
        out.value?.let { windows.security.cryptography.certificates.SubjectAlternativeNameInfo(it) }
    }
    val isPerUser: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICertificate3_6(query(this@Certificate.ptr, guidOf(0xbe51a966u, 0xae5fu, 0x4652u, 0xace7c6d7e7724cf3uL)), out.ptr))
        out.value.toInt() != 0
    }
    val storeName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICertificate3_7(query(this@Certificate.ptr, guidOf(0xbe51a966u, 0xae5fu, 0x4652u, 0xace7c6d7e7724cf3uL)), out.ptr))
        takeHstring(out.value)
    }
    val keyStorageProviderName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICertificate3_8(query(this@Certificate.ptr, guidOf(0xbe51a966u, 0xae5fu, 0x4652u, 0xace7c6d7e7724cf3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x333f740cu, 0x4d8u, 0x43b3u, 0xb2788c5fcc9be5a0uL)
    }
}

private fun newCertificate0(certBlob: Inspectable?): COpaquePointer = memScoped {
    val q0 = certBlob?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiICertificateFactory_6(factory("Windows.Security.Cryptography.Certificates.Certificate", guidOf(0x17b4221cu, 0x4bafu, 0x44a2u, 0x960804fb62b16942uL)), q0, out.ptr))
    out.value!!
}

private fun abiICertificateChain_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateChain_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVectorView_Certificate: CValue<GUID> get() = guidOf(0x963f7013u, 0x77c2u, 0x51c5u, 0x8038b5bcef633edbuL)

class IVectorView_Certificate(ptr: COpaquePointer) : ComVector<windows.security.cryptography.certificates.Certificate?>(ptr) {
    override operator fun get(index: UInt): windows.security.cryptography.certificates.Certificate? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_17408(ptr, index, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.Certificate(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_17409(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x963f7013u, 0x77c2u, 0x51c5u, 0x8038b5bcef633edbuL)
    }
}

private fun abiICertificateChain_8(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class CertificateChain(ptr: COpaquePointer) : Inspectable(ptr) {
    fun validate(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICertificateChain_6(ptr, out.ptr))
        out.value
    }
    fun validate(parameter: windows.security.cryptography.certificates.ChainValidationParameters?): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICertificateChain_7(ptr, parameter?.ptr, out.ptr))
        out.value
    }
    fun getCertificates(includeRoot: Boolean): windows.security.cryptography.certificates.IVectorView_Certificate? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICertificateChain_8(ptr, (if (includeRoot) 1 else 0).toUByte(), out.ptr))
        out.value?.let { windows.security.cryptography.certificates.IVectorView_Certificate(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20bf5385u, 0x3691u, 0x4501u, 0xa62cfd97278b31eeuL)
    }
}

object CertificateChainPolicy {
    const val Base: Int = 0
    const val Ssl: Int = 1
    const val NTAuthentication: Int = 2
    const val MicrosoftRoot: Int = 3
}

val IID_IAsyncOperation_String: CValue<GUID> get() = guidOf(0x3e1fe603u, 0xf897u, 0x5263u, 0xb3280806426b8a79uL)

private fun abiICertificateEnrollmentManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICertificateEnrollmentManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiICertificateEnrollmentManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: Int, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3, a4.toInt(), address(a5), address(a6))

private fun abiICertificateEnrollmentManagerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateEnrollmentManagerStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: Int, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3, a4.toInt(), address(a5), address(a6), address(a7))

private fun abiICertificateEnrollmentManagerStatics3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class CertificateEnrollmentManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun createRequestAsync(request: windows.security.cryptography.certificates.CertificateRequestProperties?): String {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICertificateEnrollmentManagerStatics_6(factory("Windows.Security.Cryptography.Certificates.CertificateEnrollmentManager", guidOf(0x8846ef3fu, 0xa986u, 0x48fbu, 0x9fd79aec06935bf1uL)), request?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    takeHstring(out.value)
                }
            }
        }
    
        suspend fun installCertificateAsync(certificate: String, installOption: UInt): Unit {
            val operation = memScoped {
                val h0 = hstringOf(certificate)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICertificateEnrollmentManagerStatics_7(factory("Windows.Security.Cryptography.Certificates.CertificateEnrollmentManager", guidOf(0x8846ef3fu, 0xa986u, 0x48fbu, 0x9fd79aec06935bf1uL)), h0, installOption, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun importPfxDataAsync(pfxData: String, password: String, exportable: Int, keyProtectionLevel: Int, installOption: UInt, friendlyName: String): Unit {
            val operation = memScoped {
                val h0 = hstringOf(pfxData)
                val h1 = hstringOf(password)
                val h5 = hstringOf(friendlyName)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICertificateEnrollmentManagerStatics_8(factory("Windows.Security.Cryptography.Certificates.CertificateEnrollmentManager", guidOf(0x8846ef3fu, 0xa986u, 0x48fbu, 0x9fd79aec06935bf1uL)), h0, h1, exportable, keyProtectionLevel, installOption, h5, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        val userCertificateEnrollmentManager: windows.security.cryptography.certificates.UserCertificateEnrollmentManager? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICertificateEnrollmentManagerStatics2_6(factory("Windows.Security.Cryptography.Certificates.CertificateEnrollmentManager", guidOf(0xdc5b1c33u, 0x6429u, 0x4014u, 0x999c5d9735802d1duL)), out.ptr))
            out.value?.let { windows.security.cryptography.certificates.UserCertificateEnrollmentManager(it) }
        }
    
        suspend fun importPfxDataAsync(pfxData: String, password: String, exportable: Int, keyProtectionLevel: Int, installOption: UInt, friendlyName: String, keyStorageProvider: String): Unit {
            val operation = memScoped {
                val h0 = hstringOf(pfxData)
                val h1 = hstringOf(password)
                val h5 = hstringOf(friendlyName)
                val h6 = hstringOf(keyStorageProvider)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICertificateEnrollmentManagerStatics2_7(factory("Windows.Security.Cryptography.Certificates.CertificateEnrollmentManager", guidOf(0xdc5b1c33u, 0x6429u, 0x4014u, 0x999c5d9735802d1duL)), h0, h1, exportable, keyProtectionLevel, installOption, h5, h6, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun importPfxDataAsync(pfxData: String, password: String, pfxImportParameters: windows.security.cryptography.certificates.PfxImportParameters?): Unit {
            val operation = memScoped {
                val h0 = hstringOf(pfxData)
                val h1 = hstringOf(password)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICertificateEnrollmentManagerStatics3_6(factory("Windows.Security.Cryptography.Certificates.CertificateEnrollmentManager", guidOf(0xfdec82beu, 0x617cu, 0x425au, 0xb72d398b26ac7264uL)), h0, h1, pfxImportParameters?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
    }
}

private fun abiICertificateExtension_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateExtension_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateExtension_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateExtension_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICertificateExtension_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CertificateExtension(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Security.Cryptography.Certificates.CertificateExtension"))
    var objectId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICertificateExtension_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICertificateExtension_7(ptr, h0))
        }
    var isCritical: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICertificateExtension_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICertificateExtension_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun encodeValue(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiICertificateExtension_10(ptr, h0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84cf0656u, 0xa9e6u, 0x454du, 0x8e452ea7c4bcd53buL)
    }
}

private fun abiICertificateKeyUsages_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateKeyUsages_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICertificateKeyUsages_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateKeyUsages_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICertificateKeyUsages_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateKeyUsages_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICertificateKeyUsages_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateKeyUsages_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICertificateKeyUsages_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateKeyUsages_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICertificateKeyUsages_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateKeyUsages_17(self: COpaquePointer?, a0: UByte): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICertificateKeyUsages_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateKeyUsages_19(self: COpaquePointer?, a0: UByte): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICertificateKeyUsages_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateKeyUsages_21(self: COpaquePointer?, a0: UByte): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class CertificateKeyUsages(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Security.Cryptography.Certificates.CertificateKeyUsages"))
    var encipherOnly: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICertificateKeyUsages_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICertificateKeyUsages_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var crlSign: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICertificateKeyUsages_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICertificateKeyUsages_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    var keyCertificateSign: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICertificateKeyUsages_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICertificateKeyUsages_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    var keyAgreement: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICertificateKeyUsages_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICertificateKeyUsages_13(ptr, (if (value) 1 else 0).toUByte()))
        }
    var dataEncipherment: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICertificateKeyUsages_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICertificateKeyUsages_15(ptr, (if (value) 1 else 0).toUByte()))
        }
    var keyEncipherment: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICertificateKeyUsages_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICertificateKeyUsages_17(ptr, (if (value) 1 else 0).toUByte()))
        }
    var nonRepudiation: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICertificateKeyUsages_18(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICertificateKeyUsages_19(ptr, (if (value) 1 else 0).toUByte()))
        }
    var digitalSignature: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICertificateKeyUsages_20(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICertificateKeyUsages_21(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6ac6206fu, 0xe1cfu, 0x486au, 0xb485a69c83e46fd1uL)
    }
}

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

private fun abiIVector_1_6_17453(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_17454(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_8_17455(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_17456(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_17457(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_17458(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_17459(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_17460(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_17461(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_17453(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_17454(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.security.cryptography.certificates.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_17455(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_17456(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_17457(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_17458(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_17459(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_17460(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_17461(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiICertificateQuery_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateQuery_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateQuery_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateQuery_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateQuery_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateQuery_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateQuery_14(self: COpaquePointer?, a0: UByte): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICertificateQuery2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateQuery2_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICertificateQuery2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateQuery2_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICertificateQuery2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateQuery2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CertificateQuery(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Security.Cryptography.Certificates.CertificateQuery"))
    val enhancedKeyUsages: windows.security.cryptography.certificates.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICertificateQuery_6(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.IVector_String(it) }
    }
    var issuerName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICertificateQuery_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICertificateQuery_8(ptr, h0))
        }
    var friendlyName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICertificateQuery_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICertificateQuery_10(ptr, h0))
        }
    var hardwareOnly: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICertificateQuery_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICertificateQuery_14(ptr, (if (value) 1 else 0).toUByte()))
        }
    var includeDuplicates: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICertificateQuery2_6(query(this@CertificateQuery.ptr, guidOf(0x935a0af7u, 0xbd9u, 0x4f75u, 0xb8c2e27a7f74eecduL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICertificateQuery2_7(query(this@CertificateQuery.ptr, guidOf(0x935a0af7u, 0xbd9u, 0x4f75u, 0xb8c2e27a7f74eecduL)), (if (value) 1 else 0).toUByte()))
        }
    var includeExpiredCertificates: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICertificateQuery2_8(query(this@CertificateQuery.ptr, guidOf(0x935a0af7u, 0xbd9u, 0x4f75u, 0xb8c2e27a7f74eecduL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICertificateQuery2_9(query(this@CertificateQuery.ptr, guidOf(0x935a0af7u, 0xbd9u, 0x4f75u, 0xb8c2e27a7f74eecduL)), (if (value) 1 else 0).toUByte()))
        }
    var storeName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICertificateQuery2_10(query(this@CertificateQuery.ptr, guidOf(0x935a0af7u, 0xbd9u, 0x4f75u, 0xb8c2e27a7f74eecduL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICertificateQuery2_11(query(this@CertificateQuery.ptr, guidOf(0x935a0af7u, 0xbd9u, 0x4f75u, 0xb8c2e27a7f74eecduL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b082a31u, 0xa728u, 0x4916u, 0xb5eeffcb8acf2417uL)
    }
}

private fun abiICertificateRequestProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateRequestProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateRequestProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateRequestProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateRequestProperties_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateRequestProperties_11(self: COpaquePointer?, a0: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICertificateRequestProperties_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateRequestProperties_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateRequestProperties_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateRequestProperties_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateRequestProperties_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateRequestProperties_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICertificateRequestProperties_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateRequestProperties_19(self: COpaquePointer?, a0: UInt): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICertificateRequestProperties_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateRequestProperties_21(self: COpaquePointer?, a0: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICertificateRequestProperties_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateRequestProperties_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateRequestProperties2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateRequestProperties2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateRequestProperties2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateRequestProperties2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateRequestProperties2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateRequestProperties2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateRequestProperties3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateRequestProperties3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateRequestProperties3_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateRequestProperties3_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateRequestProperties3_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateRequestProperties3_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateRequestProperties3_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateRequestProperties3_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICertificateRequestProperties4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateRequestProperties4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_CertificateExtension: CValue<GUID> get() = guidOf(0x4c2523e8u, 0x9773u, 0x50feu, 0xb870483fd8b906dcuL)

val IID_IVectorView_CertificateExtension: CValue<GUID> get() = guidOf(0x43857453u, 0xe7b1u, 0x5cbau, 0x97305ea4ddebdd95uL)

class IVectorView_CertificateExtension(ptr: COpaquePointer) : ComVector<windows.security.cryptography.certificates.CertificateExtension?>(ptr) {
    override operator fun get(index: UInt): windows.security.cryptography.certificates.CertificateExtension? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_17408(ptr, index, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.CertificateExtension(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_17409(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43857453u, 0xe7b1u, 0x5cbau, 0x97305ea4ddebdd95uL)
    }
}

class IVector_CertificateExtension(ptr: COpaquePointer) : ComVector<windows.security.cryptography.certificates.CertificateExtension?>(ptr) {
    override operator fun get(index: UInt): windows.security.cryptography.certificates.CertificateExtension? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_17453(ptr, index, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.CertificateExtension(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_17454(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.security.cryptography.certificates.IVectorView_CertificateExtension? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_17455(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.IVectorView_CertificateExtension(it) }
    }
    operator fun set(index: UInt, value0: windows.security.cryptography.certificates.CertificateExtension?): Unit = memScoped {
        checkHresult(abiIVector_1_10_17456(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.security.cryptography.certificates.CertificateExtension?): Unit = memScoped {
        checkHresult(abiIVector_1_11_17457(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_17458(ptr, index))
        Unit
    }
    fun append(value0: windows.security.cryptography.certificates.CertificateExtension?): Unit = memScoped {
        checkHresult(abiIVector_1_13_17459(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_17460(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_17461(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c2523e8u, 0x9773u, 0x50feu, 0xb870483fd8b906dcuL)
    }
}

private fun abiICertificateRequestProperties4_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CertificateRequestProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Security.Cryptography.Certificates.CertificateRequestProperties"))
    var subject: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICertificateRequestProperties_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICertificateRequestProperties_7(ptr, h0))
        }
    var keyAlgorithmName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICertificateRequestProperties_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICertificateRequestProperties_9(ptr, h0))
        }
    var keySize: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICertificateRequestProperties_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICertificateRequestProperties_11(ptr, value))
        }
    var friendlyName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICertificateRequestProperties_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICertificateRequestProperties_13(ptr, h0))
        }
    var hashAlgorithmName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICertificateRequestProperties_14(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICertificateRequestProperties_15(ptr, h0))
        }
    var exportable: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICertificateRequestProperties_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICertificateRequestProperties_17(ptr, value))
        }
    var keyUsages: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICertificateRequestProperties_18(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICertificateRequestProperties_19(ptr, value))
        }
    var keyProtectionLevel: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICertificateRequestProperties_20(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICertificateRequestProperties_21(ptr, value))
        }
    var keyStorageProviderName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICertificateRequestProperties_22(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICertificateRequestProperties_23(ptr, h0))
        }
    var smartcardReaderName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICertificateRequestProperties2_6(query(this@CertificateRequestProperties.ptr, guidOf(0x3da0c954u, 0xd73fu, 0x4ff3u, 0xa0a60677c0ada05buL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICertificateRequestProperties2_7(query(this@CertificateRequestProperties.ptr, guidOf(0x3da0c954u, 0xd73fu, 0x4ff3u, 0xa0a60677c0ada05buL)), h0))
        }
    var signingCertificate: windows.security.cryptography.certificates.Certificate?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICertificateRequestProperties2_8(query(this@CertificateRequestProperties.ptr, guidOf(0x3da0c954u, 0xd73fu, 0x4ff3u, 0xa0a60677c0ada05buL)), out.ptr))
        out.value?.let { windows.security.cryptography.certificates.Certificate(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICertificateRequestProperties2_9(query(this@CertificateRequestProperties.ptr, guidOf(0x3da0c954u, 0xd73fu, 0x4ff3u, 0xa0a60677c0ada05buL)), value?.ptr))
        }
    var attestationCredentialCertificate: windows.security.cryptography.certificates.Certificate?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICertificateRequestProperties2_10(query(this@CertificateRequestProperties.ptr, guidOf(0x3da0c954u, 0xd73fu, 0x4ff3u, 0xa0a60677c0ada05buL)), out.ptr))
        out.value?.let { windows.security.cryptography.certificates.Certificate(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICertificateRequestProperties2_11(query(this@CertificateRequestProperties.ptr, guidOf(0x3da0c954u, 0xd73fu, 0x4ff3u, 0xa0a60677c0ada05buL)), value?.ptr))
        }
    var curveName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICertificateRequestProperties3_6(query(this@CertificateRequestProperties.ptr, guidOf(0xe687f616u, 0x734du, 0x46b1u, 0x9d4c6edfdbfc845buL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICertificateRequestProperties3_7(query(this@CertificateRequestProperties.ptr, guidOf(0xe687f616u, 0x734du, 0x46b1u, 0x9d4c6edfdbfc845buL)), h0))
        }
    var containerNamePrefix: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICertificateRequestProperties3_10(query(this@CertificateRequestProperties.ptr, guidOf(0xe687f616u, 0x734du, 0x46b1u, 0x9d4c6edfdbfc845buL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICertificateRequestProperties3_11(query(this@CertificateRequestProperties.ptr, guidOf(0xe687f616u, 0x734du, 0x46b1u, 0x9d4c6edfdbfc845buL)), h0))
        }
    var containerName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICertificateRequestProperties3_12(query(this@CertificateRequestProperties.ptr, guidOf(0xe687f616u, 0x734du, 0x46b1u, 0x9d4c6edfdbfc845buL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICertificateRequestProperties3_13(query(this@CertificateRequestProperties.ptr, guidOf(0xe687f616u, 0x734du, 0x46b1u, 0x9d4c6edfdbfc845buL)), h0))
        }
    var useExistingKey: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICertificateRequestProperties3_14(query(this@CertificateRequestProperties.ptr, guidOf(0xe687f616u, 0x734du, 0x46b1u, 0x9d4c6edfdbfc845buL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICertificateRequestProperties3_15(query(this@CertificateRequestProperties.ptr, guidOf(0xe687f616u, 0x734du, 0x46b1u, 0x9d4c6edfdbfc845buL)), (if (value) 1 else 0).toUByte()))
        }
    val suppressedDefaults: windows.security.cryptography.certificates.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICertificateRequestProperties4_6(query(this@CertificateRequestProperties.ptr, guidOf(0x4e429ad2u, 0x1c61u, 0x4feau, 0xb8fe135fb19cdce4uL)), out.ptr))
        out.value?.let { windows.security.cryptography.certificates.IVector_String(it) }
    }
    val subjectAlternativeName: windows.security.cryptography.certificates.SubjectAlternativeNameInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICertificateRequestProperties4_7(query(this@CertificateRequestProperties.ptr, guidOf(0x4e429ad2u, 0x1c61u, 0x4feau, 0xb8fe135fb19cdce4uL)), out.ptr))
        out.value?.let { windows.security.cryptography.certificates.SubjectAlternativeNameInfo(it) }
    }
    val extensions: windows.security.cryptography.certificates.IVector_CertificateExtension? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICertificateRequestProperties4_8(query(this@CertificateRequestProperties.ptr, guidOf(0x4e429ad2u, 0x1c61u, 0x4feau, 0xb8fe135fb19cdce4uL)), out.ptr))
        out.value?.let { windows.security.cryptography.certificates.IVector_CertificateExtension(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x487e84f6u, 0x94e2u, 0x4dceu, 0x88331a700a37a29auL)
    }
}

private fun abiICertificateStore_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateStore_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateStore2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CertificateStore(ptr: COpaquePointer) : Inspectable(ptr) {
    fun add(certificate: windows.security.cryptography.certificates.Certificate?): Unit = memScoped {
        checkHresult(abiICertificateStore_6(ptr, certificate?.ptr))
        Unit
    }
    fun delete(certificate: windows.security.cryptography.certificates.Certificate?): Unit = memScoped {
        checkHresult(abiICertificateStore_7(ptr, certificate?.ptr))
        Unit
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICertificateStore2_6(query(this@CertificateStore.ptr, guidOf(0xc7e68e4au, 0x417du, 0x4d1au, 0xbabd15687e549974uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0bff720u, 0x344eu, 0x4331u, 0xaf14a7f7a7ebc93auL)
    }
}

val IID_IAsyncOperation_IVectorView_Certificate: CValue<GUID> get() = guidOf(0x9b26648eu, 0xb32fu, 0x5909u, 0xa63578e6d3bb4067uL)

private fun abiICertificateStoresStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateStoresStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICertificateStoresStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateStoresStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateStoresStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICertificateStoresStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class CertificateStores(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun findAllAsync(): windows.security.cryptography.certificates.IVectorView_Certificate? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICertificateStoresStatics_6(factory("Windows.Security.Cryptography.Certificates.CertificateStores", guidOf(0xfbecc739u, 0xc6feu, 0x4de7u, 0x99cf74c3e596e032uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x1896faeeu, 0x23e2u, 0x59cau, 0x98020f48eed98ef4uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.cryptography.certificates.IVectorView_Certificate(it) }
                }
            }
        }
    
        suspend fun findAllAsync(query: windows.security.cryptography.certificates.CertificateQuery?): windows.security.cryptography.certificates.IVectorView_Certificate? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICertificateStoresStatics_7(factory("Windows.Security.Cryptography.Certificates.CertificateStores", guidOf(0xfbecc739u, 0xc6feu, 0x4de7u, 0x99cf74c3e596e032uL)), query?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x1896faeeu, 0x23e2u, 0x59cau, 0x98020f48eed98ef4uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.cryptography.certificates.IVectorView_Certificate(it) }
                }
            }
        }
    
        val trustedRootCertificationAuthorities: windows.security.cryptography.certificates.CertificateStore? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICertificateStoresStatics_8(factory("Windows.Security.Cryptography.Certificates.CertificateStores", guidOf(0xfbecc739u, 0xc6feu, 0x4de7u, 0x99cf74c3e596e032uL)), out.ptr))
            out.value?.let { windows.security.cryptography.certificates.CertificateStore(it) }
        }
    
        val intermediateCertificationAuthorities: windows.security.cryptography.certificates.CertificateStore? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICertificateStoresStatics_9(factory("Windows.Security.Cryptography.Certificates.CertificateStores", guidOf(0xfbecc739u, 0xc6feu, 0x4de7u, 0x99cf74c3e596e032uL)), out.ptr))
            out.value?.let { windows.security.cryptography.certificates.CertificateStore(it) }
        }
    
        fun getStoreByName(storeName: String): windows.security.cryptography.certificates.CertificateStore? = memScoped {
            val h0 = hstringOf(storeName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICertificateStoresStatics_10(factory("Windows.Security.Cryptography.Certificates.CertificateStores", guidOf(0xfbecc739u, 0xc6feu, 0x4de7u, 0x99cf74c3e596e032uL)), h0, out.ptr))
            out.value?.let { windows.security.cryptography.certificates.CertificateStore(it) }
        }
    
        fun getUserStoreByName(storeName: String): windows.security.cryptography.certificates.UserCertificateStore? = memScoped {
            val h0 = hstringOf(storeName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICertificateStoresStatics2_6(factory("Windows.Security.Cryptography.Certificates.CertificateStores", guidOf(0xfa900b79u, 0xa0d4u, 0x4b8cu, 0xbc55c0a37eb141eduL)), h0, out.ptr))
            out.value?.let { windows.security.cryptography.certificates.UserCertificateStore(it) }
        }
    
    }
}

private fun abiIChainBuildingParameters_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChainBuildingParameters_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChainBuildingParameters_8(self: COpaquePointer?, a0: Long): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIChainBuildingParameters_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChainBuildingParameters_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIChainBuildingParameters_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChainBuildingParameters_12(self: COpaquePointer?, a0: UByte): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIChainBuildingParameters_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChainBuildingParameters_14(self: COpaquePointer?, a0: UByte): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIChainBuildingParameters_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChainBuildingParameters_16(self: COpaquePointer?, a0: UByte): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IVector_Certificate: CValue<GUID> get() = guidOf(0x36282c0fu, 0x2f1fu, 0x57f4u, 0xb2b1867af90c3d13uL)

class IVector_Certificate(ptr: COpaquePointer) : ComVector<windows.security.cryptography.certificates.Certificate?>(ptr) {
    override operator fun get(index: UInt): windows.security.cryptography.certificates.Certificate? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_17453(ptr, index, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.Certificate(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_17454(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.security.cryptography.certificates.IVectorView_Certificate? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_17455(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.IVectorView_Certificate(it) }
    }
    operator fun set(index: UInt, value0: windows.security.cryptography.certificates.Certificate?): Unit = memScoped {
        checkHresult(abiIVector_1_10_17456(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.security.cryptography.certificates.Certificate?): Unit = memScoped {
        checkHresult(abiIVector_1_11_17457(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_17458(ptr, index))
        Unit
    }
    fun append(value0: windows.security.cryptography.certificates.Certificate?): Unit = memScoped {
        checkHresult(abiIVector_1_13_17459(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_17460(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_17461(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x36282c0fu, 0x2f1fu, 0x57f4u, 0xb2b1867af90c3d13uL)
    }
}

private fun abiIChainBuildingParameters_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ChainBuildingParameters(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Security.Cryptography.Certificates.ChainBuildingParameters"))
    val enhancedKeyUsages: windows.security.cryptography.certificates.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChainBuildingParameters_6(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.IVector_String(it) }
    }
    var validationTimestamp: windows.foundation.DateTime
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIChainBuildingParameters_7(ptr, out))
        windows.foundation.DateTime.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIChainBuildingParameters_8(ptr, byValue(s0, 8L)))
        }
    var revocationCheckEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIChainBuildingParameters_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIChainBuildingParameters_10(ptr, (if (value) 1 else 0).toUByte()))
        }
    var networkRetrievalEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIChainBuildingParameters_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIChainBuildingParameters_12(ptr, (if (value) 1 else 0).toUByte()))
        }
    var authorityInformationAccessEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIChainBuildingParameters_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIChainBuildingParameters_14(ptr, (if (value) 1 else 0).toUByte()))
        }
    var currentTimeValidationEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIChainBuildingParameters_15(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIChainBuildingParameters_16(ptr, (if (value) 1 else 0).toUByte()))
        }
    val exclusiveTrustRoots: windows.security.cryptography.certificates.IVector_Certificate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChainBuildingParameters_17(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.IVector_Certificate(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x422ba922u, 0x7c8du, 0x47b7u, 0xb59bb12703733ac3uL)
    }
}

private fun abiIChainValidationParameters_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChainValidationParameters_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIChainValidationParameters_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChainValidationParameters_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ChainValidationParameters(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Security.Cryptography.Certificates.ChainValidationParameters"))
    var certificateChainPolicy: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIChainValidationParameters_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIChainValidationParameters_7(ptr, value))
        }
    var serverDnsName: windows.networking.HostName?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChainValidationParameters_8(ptr, out.ptr))
        out.value?.let { windows.networking.HostName(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIChainValidationParameters_9(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc4743b4au, 0x7eb0u, 0x4b56u, 0xa040b9c8e655ddf3uL)
    }
}

object ChainValidationResult {
    const val Success: Int = 0
    const val Untrusted: Int = 1
    const val Revoked: Int = 2
    const val Expired: Int = 3
    const val IncompleteChain: Int = 4
    const val InvalidSignature: Int = 5
    const val WrongUsage: Int = 6
    const val InvalidName: Int = 7
    const val InvalidCertificateAuthorityPolicy: Int = 8
    const val BasicConstraintsError: Int = 9
    const val UnknownCriticalExtension: Int = 10
    const val RevocationInformationMissing: Int = 11
    const val RevocationFailure: Int = 12
    const val OtherErrors: Int = 13
}

private fun abiICmsAttachedSignature_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_CmsSignerInfo: CValue<GUID> get() = guidOf(0xf46bcaa8u, 0x747cu, 0x5a93u, 0x82fe85d63549fe81uL)

class IVectorView_CmsSignerInfo(ptr: COpaquePointer) : ComVector<windows.security.cryptography.certificates.CmsSignerInfo?>(ptr) {
    override operator fun get(index: UInt): windows.security.cryptography.certificates.CmsSignerInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_17408(ptr, index, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.CmsSignerInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_17409(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf46bcaa8u, 0x747cu, 0x5a93u, 0x82fe85d63549fe81uL)
    }
}

private fun abiICmsAttachedSignature_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICmsAttachedSignature_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICmsAttachedSignatureFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_CmsSignerInfo: CValue<GUID> get() = guidOf(0x6af24174u, 0x2ddau, 0x5a54u, 0xa0b94d6690059427uL)

val IID_IIterator_CmsSignerInfo: CValue<GUID> get() = guidOf(0xba691628u, 0xd419u, 0x5e0au, 0xb92403ebc236b11euL)

class IIterator_CmsSignerInfo(ptr: COpaquePointer) : ComIterator<windows.security.cryptography.certificates.CmsSignerInfo?>(ptr) {
    override val current: windows.security.cryptography.certificates.CmsSignerInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_17395(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.CmsSignerInfo(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_17396(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_17397(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xba691628u, 0xd419u, 0x5e0au, 0xb92403ebc236b11euL)
    }
}

class IIterable_CmsSignerInfo(ptr: COpaquePointer) : ComIterable<windows.security.cryptography.certificates.CmsSignerInfo?>(ptr) {
    override fun first(): windows.security.cryptography.certificates.IIterator_CmsSignerInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_17398(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.IIterator_CmsSignerInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6af24174u, 0x2ddau, 0x5a54u, 0xa0b94d6690059427uL)
    }
}

val IID_IAsyncOperation_IBuffer: CValue<GUID> get() = guidOf(0x3bee8834u, 0xb9a7u, 0x5a80u, 0xa7465ef097227878uL)

private fun abiICmsAttachedSignatureStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class CmsAttachedSignature(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(inputBlob: Inspectable?) : this(newCmsAttachedSignature0(inputBlob))
    val certificates: windows.security.cryptography.certificates.IVectorView_Certificate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICmsAttachedSignature_6(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.IVectorView_Certificate(it) }
    }
    val signers: windows.security.cryptography.certificates.IVectorView_CmsSignerInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICmsAttachedSignature_8(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.IVectorView_CmsSignerInfo(it) }
    }
    fun verifySignature(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICmsAttachedSignature_9(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x61899d9du, 0x3757u, 0x4ecbu, 0xbddc0ca357d7a936uL)
        suspend fun generateSignatureAsync(data: Inspectable?, signers: Inspectable?, certificates: Inspectable?): windows.storage.streams.IBuffer? {
            val operation = memScoped {
                val q0 = data?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val q1 = signers?.let { query(it.ptr, guidOf(0x6af24174u, 0x2ddau, 0x5a54u, 0xa0b94d6690059427uL)) }
                val q2 = certificates?.let { query(it.ptr, guidOf(0xc7d1423u, 0xe8fdu, 0x5a91u, 0xb55c8bfbe7ac2d40uL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICmsAttachedSignatureStatics_6(factory("Windows.Security.Cryptography.Certificates.CmsAttachedSignature", guidOf(0x87989c8eu, 0xb0adu, 0x498du, 0xa7f578b59bce4b36uL)), q0, q1, q2, out.ptr))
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
    
    }
}

private fun newCmsAttachedSignature0(inputBlob: Inspectable?): COpaquePointer = memScoped {
    val q0 = inputBlob?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiICmsAttachedSignatureFactory_6(factory("Windows.Security.Cryptography.Certificates.CmsAttachedSignature", guidOf(0xd0c8fc15u, 0xf757u, 0x4c64u, 0xa36252cc1c77cffbuL)), q0, out.ptr))
    out.value!!
}

private fun abiICmsDetachedSignature_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICmsDetachedSignature_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_SignatureValidationResult: CValue<GUID> get() = guidOf(0xf09c0bcfu, 0xce3bu, 0x5dffu, 0x971f2c3ffe6fd04duL)

private fun abiICmsDetachedSignature_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICmsDetachedSignatureFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICmsDetachedSignatureStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class CmsDetachedSignature(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(inputBlob: Inspectable?) : this(newCmsDetachedSignature0(inputBlob))
    val certificates: windows.security.cryptography.certificates.IVectorView_Certificate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICmsDetachedSignature_6(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.IVectorView_Certificate(it) }
    }
    val signers: windows.security.cryptography.certificates.IVectorView_CmsSignerInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICmsDetachedSignature_7(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.IVectorView_CmsSignerInfo(it) }
    }
    suspend fun verifySignatureAsync(data: Inspectable?): Int {
        val operation = memScoped {
            val q0 = data?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICmsDetachedSignature_8(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xdff50005u, 0x78adu, 0x5f4fu, 0xa085cb614a674a25uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1ef154u, 0xf65eu, 0x4536u, 0x83395944081db2cauL)
        suspend fun generateSignatureAsync(data: Inspectable?, signers: Inspectable?, certificates: Inspectable?): windows.storage.streams.IBuffer? {
            val operation = memScoped {
                val q0 = data?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val q1 = signers?.let { query(it.ptr, guidOf(0x6af24174u, 0x2ddau, 0x5a54u, 0xa0b94d6690059427uL)) }
                val q2 = certificates?.let { query(it.ptr, guidOf(0xc7d1423u, 0xe8fdu, 0x5a91u, 0xb55c8bfbe7ac2d40uL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICmsDetachedSignatureStatics_6(factory("Windows.Security.Cryptography.Certificates.CmsDetachedSignature", guidOf(0x3d114cfdu, 0xbf9bu, 0x4682u, 0x9be691f57c053808uL)), q0, q1, q2, out.ptr))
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
    
    }
}

private fun newCmsDetachedSignature0(inputBlob: Inspectable?): COpaquePointer = memScoped {
    val q0 = inputBlob?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiICmsDetachedSignatureFactory_6(factory("Windows.Security.Cryptography.Certificates.CmsDetachedSignature", guidOf(0xc4ab3503u, 0xae7fu, 0x4387u, 0xad1900f150e48ebbuL)), q0, out.ptr))
    out.value!!
}

private fun abiICmsSignerInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICmsSignerInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICmsSignerInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICmsSignerInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICmsSignerInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CmsSignerInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Security.Cryptography.Certificates.CmsSignerInfo"))
    var certificate: windows.security.cryptography.certificates.Certificate?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICmsSignerInfo_6(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.Certificate(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICmsSignerInfo_7(ptr, value?.ptr))
        }
    var hashAlgorithmName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICmsSignerInfo_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICmsSignerInfo_9(ptr, h0))
        }
    val timestampInfo: windows.security.cryptography.certificates.CmsTimestampInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICmsSignerInfo_10(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.CmsTimestampInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50d020dbu, 0x1d2fu, 0x4c1au, 0xb5c5d0188ff91f47uL)
    }
}

private fun abiICmsTimestampInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICmsTimestampInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICmsTimestampInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CmsTimestampInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val signingCertificate: windows.security.cryptography.certificates.Certificate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICmsTimestampInfo_6(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.Certificate(it) }
    }
    val certificates: windows.security.cryptography.certificates.IVectorView_Certificate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICmsTimestampInfo_7(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.IVectorView_Certificate(it) }
    }
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICmsTimestampInfo_8(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f5f00f2u, 0x2c18u, 0x4f88u, 0x8435c534086076f5uL)
    }
}

object EnrollKeyUsages {
    const val None: Int = 0
    const val Decryption: Int = 1
    const val Signing: Int = 2
    const val KeyAgreement: Int = 4
    const val All: Int = 16777215
}

object ExportOption {
    const val NotExportable: Int = 0
    const val Exportable: Int = 1
}

object InstallOptions {
    const val None: Int = 0
    const val DeleteExpired: Int = 1
}

private fun abiIKeyAlgorithmNamesStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyAlgorithmNamesStatics2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyAlgorithmNamesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyAlgorithmNamesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyAlgorithmNamesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyAlgorithmNamesStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyAlgorithmNamesStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyAlgorithmNamesStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyAlgorithmNamesStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyAlgorithmNamesStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KeyAlgorithmNames(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val ecdsa: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyAlgorithmNamesStatics2_6(factory("Windows.Security.Cryptography.Certificates.KeyAlgorithmNames", guidOf(0xc99b5686u, 0xe1fdu, 0x4a4au, 0x893da26f33dd8bb4uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val ecdh: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyAlgorithmNamesStatics2_7(factory("Windows.Security.Cryptography.Certificates.KeyAlgorithmNames", guidOf(0xc99b5686u, 0xe1fdu, 0x4a4au, 0x893da26f33dd8bb4uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val rsa: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyAlgorithmNamesStatics_6(factory("Windows.Security.Cryptography.Certificates.KeyAlgorithmNames", guidOf(0x479065d7u, 0x7ac7u, 0x4581u, 0x8c3bd07027140448uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val dsa: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyAlgorithmNamesStatics_7(factory("Windows.Security.Cryptography.Certificates.KeyAlgorithmNames", guidOf(0x479065d7u, 0x7ac7u, 0x4581u, 0x8c3bd07027140448uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val ecdh256: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyAlgorithmNamesStatics_8(factory("Windows.Security.Cryptography.Certificates.KeyAlgorithmNames", guidOf(0x479065d7u, 0x7ac7u, 0x4581u, 0x8c3bd07027140448uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val ecdh384: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyAlgorithmNamesStatics_9(factory("Windows.Security.Cryptography.Certificates.KeyAlgorithmNames", guidOf(0x479065d7u, 0x7ac7u, 0x4581u, 0x8c3bd07027140448uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val ecdh521: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyAlgorithmNamesStatics_10(factory("Windows.Security.Cryptography.Certificates.KeyAlgorithmNames", guidOf(0x479065d7u, 0x7ac7u, 0x4581u, 0x8c3bd07027140448uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val ecdsa256: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyAlgorithmNamesStatics_11(factory("Windows.Security.Cryptography.Certificates.KeyAlgorithmNames", guidOf(0x479065d7u, 0x7ac7u, 0x4581u, 0x8c3bd07027140448uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val ecdsa384: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyAlgorithmNamesStatics_12(factory("Windows.Security.Cryptography.Certificates.KeyAlgorithmNames", guidOf(0x479065d7u, 0x7ac7u, 0x4581u, 0x8c3bd07027140448uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val ecdsa521: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyAlgorithmNamesStatics_13(factory("Windows.Security.Cryptography.Certificates.KeyAlgorithmNames", guidOf(0x479065d7u, 0x7ac7u, 0x4581u, 0x8c3bd07027140448uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIKeyAttestationHelperStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIKeyAttestationHelperStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIKeyAttestationHelperStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class KeyAttestationHelper(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun decryptTpmAttestationCredentialAsync(credential: String, containerName: String): String {
            val operation = memScoped {
                val h0 = hstringOf(credential)
                val h1 = hstringOf(containerName)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIKeyAttestationHelperStatics2_6(factory("Windows.Security.Cryptography.Certificates.KeyAttestationHelper", guidOf(0x9c590b2cu, 0xa6c6u, 0x4a5eu, 0x9e64e85d5279df97uL)), h0, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    takeHstring(out.value)
                }
            }
        }
    
        suspend fun decryptTpmAttestationCredentialAsync(credential: String): String {
            val operation = memScoped {
                val h0 = hstringOf(credential)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIKeyAttestationHelperStatics_6(factory("Windows.Security.Cryptography.Certificates.KeyAttestationHelper", guidOf(0x1648e246u, 0xf644u, 0x4326u, 0x88be3af102d30e0cuL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    takeHstring(out.value)
                }
            }
        }
    
        fun getTpmAttestationCredentialId(credential: String): String = memScoped {
            val h0 = hstringOf(credential)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyAttestationHelperStatics_7(factory("Windows.Security.Cryptography.Certificates.KeyAttestationHelper", guidOf(0x1648e246u, 0xf644u, 0x4326u, 0x88be3af102d30e0cuL)), h0, out.ptr))
            takeHstring(out.value)
        }
    
    }
}

object KeyProtectionLevel {
    const val NoConsent: Int = 0
    const val ConsentOnly: Int = 1
    const val ConsentWithPassword: Int = 2
    const val ConsentWithFingerprint: Int = 3
}

object KeySize {
    const val Invalid: Int = 0
    const val Rsa2048: Int = 2048
    const val Rsa4096: Int = 4096
}

private fun abiIKeyStorageProviderNamesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyStorageProviderNamesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyStorageProviderNamesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyStorageProviderNamesStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KeyStorageProviderNames(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val softwareKeyStorageProvider: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyStorageProviderNamesStatics_6(factory("Windows.Security.Cryptography.Certificates.KeyStorageProviderNames", guidOf(0xaf186ae0u, 0x5529u, 0x4602u, 0xbd940aab91957b5cuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val smartcardKeyStorageProvider: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyStorageProviderNamesStatics_7(factory("Windows.Security.Cryptography.Certificates.KeyStorageProviderNames", guidOf(0xaf186ae0u, 0x5529u, 0x4602u, 0xbd940aab91957b5cuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val platformKeyStorageProvider: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyStorageProviderNamesStatics_8(factory("Windows.Security.Cryptography.Certificates.KeyStorageProviderNames", guidOf(0xaf186ae0u, 0x5529u, 0x4602u, 0xbd940aab91957b5cuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val passportKeyStorageProvider: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyStorageProviderNamesStatics2_6(factory("Windows.Security.Cryptography.Certificates.KeyStorageProviderNames", guidOf(0x262d743du, 0x9c2eu, 0x41ccu, 0x8812c4d971dd7c60uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIPfxImportParameters_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPfxImportParameters_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPfxImportParameters_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPfxImportParameters_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPfxImportParameters_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPfxImportParameters_11(self: COpaquePointer?, a0: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPfxImportParameters_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPfxImportParameters_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPfxImportParameters_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPfxImportParameters_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPfxImportParameters_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPfxImportParameters_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPfxImportParameters_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPfxImportParameters_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PfxImportParameters(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Security.Cryptography.Certificates.PfxImportParameters"))
    var exportable: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPfxImportParameters_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPfxImportParameters_7(ptr, value))
        }
    var keyProtectionLevel: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPfxImportParameters_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPfxImportParameters_9(ptr, value))
        }
    var installOptions: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPfxImportParameters_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPfxImportParameters_11(ptr, value))
        }
    var friendlyName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPfxImportParameters_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPfxImportParameters_13(ptr, h0))
        }
    var keyStorageProviderName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPfxImportParameters_14(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPfxImportParameters_15(ptr, h0))
        }
    var containerNamePrefix: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPfxImportParameters_16(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPfxImportParameters_17(ptr, h0))
        }
    var readerName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPfxImportParameters_18(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPfxImportParameters_19(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x680d3511u, 0x9a08u, 0x47c8u, 0x864a2edd4d8eb46cuL)
    }
}

object SignatureValidationResult {
    const val Success: Int = 0
    const val InvalidParameter: Int = 1
    const val BadMessage: Int = 2
    const val InvalidSignature: Int = 3
    const val OtherErrors: Int = 4
}

private fun abiIStandardCertificateStoreNamesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStandardCertificateStoreNamesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStandardCertificateStoreNamesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StandardCertificateStoreNames(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val personal: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStandardCertificateStoreNamesStatics_6(factory("Windows.Security.Cryptography.Certificates.StandardCertificateStoreNames", guidOf(0xc154adbu, 0xa496u, 0x41f8u, 0x8fe59e96f36efbf8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val trustedRootCertificationAuthorities: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStandardCertificateStoreNamesStatics_7(factory("Windows.Security.Cryptography.Certificates.StandardCertificateStoreNames", guidOf(0xc154adbu, 0xa496u, 0x41f8u, 0x8fe59e96f36efbf8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val intermediateCertificationAuthorities: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStandardCertificateStoreNamesStatics_8(factory("Windows.Security.Cryptography.Certificates.StandardCertificateStoreNames", guidOf(0xc154adbu, 0xa496u, 0x41f8u, 0x8fe59e96f36efbf8uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiISubjectAlternativeNameInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISubjectAlternativeNameInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISubjectAlternativeNameInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISubjectAlternativeNameInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISubjectAlternativeNameInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISubjectAlternativeNameInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISubjectAlternativeNameInfo2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISubjectAlternativeNameInfo2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISubjectAlternativeNameInfo2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISubjectAlternativeNameInfo2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISubjectAlternativeNameInfo2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISubjectAlternativeNameInfo2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISubjectAlternativeNameInfo2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SubjectAlternativeNameInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Security.Cryptography.Certificates.SubjectAlternativeNameInfo"))
    val emailName: windows.security.cryptography.certificates.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISubjectAlternativeNameInfo_6(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.IVectorView_String(it) }
    }
    val iPAddress: windows.security.cryptography.certificates.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISubjectAlternativeNameInfo_7(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.IVectorView_String(it) }
    }
    val url: windows.security.cryptography.certificates.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISubjectAlternativeNameInfo_8(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.IVectorView_String(it) }
    }
    val dnsName: windows.security.cryptography.certificates.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISubjectAlternativeNameInfo_9(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.IVectorView_String(it) }
    }
    val distinguishedName: windows.security.cryptography.certificates.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISubjectAlternativeNameInfo_10(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.IVectorView_String(it) }
    }
    val principalName: windows.security.cryptography.certificates.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISubjectAlternativeNameInfo_11(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.IVectorView_String(it) }
    }
    val emailNames: windows.security.cryptography.certificates.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISubjectAlternativeNameInfo2_6(query(this@SubjectAlternativeNameInfo.ptr, guidOf(0x437a78c6u, 0x1c51u, 0x41eau, 0xb34a3d654398a370uL)), out.ptr))
        out.value?.let { windows.security.cryptography.certificates.IVector_String(it) }
    }
    val iPAddresses: windows.security.cryptography.certificates.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISubjectAlternativeNameInfo2_7(query(this@SubjectAlternativeNameInfo.ptr, guidOf(0x437a78c6u, 0x1c51u, 0x41eau, 0xb34a3d654398a370uL)), out.ptr))
        out.value?.let { windows.security.cryptography.certificates.IVector_String(it) }
    }
    val urls: windows.security.cryptography.certificates.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISubjectAlternativeNameInfo2_8(query(this@SubjectAlternativeNameInfo.ptr, guidOf(0x437a78c6u, 0x1c51u, 0x41eau, 0xb34a3d654398a370uL)), out.ptr))
        out.value?.let { windows.security.cryptography.certificates.IVector_String(it) }
    }
    val dnsNames: windows.security.cryptography.certificates.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISubjectAlternativeNameInfo2_9(query(this@SubjectAlternativeNameInfo.ptr, guidOf(0x437a78c6u, 0x1c51u, 0x41eau, 0xb34a3d654398a370uL)), out.ptr))
        out.value?.let { windows.security.cryptography.certificates.IVector_String(it) }
    }
    val distinguishedNames: windows.security.cryptography.certificates.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISubjectAlternativeNameInfo2_10(query(this@SubjectAlternativeNameInfo.ptr, guidOf(0x437a78c6u, 0x1c51u, 0x41eau, 0xb34a3d654398a370uL)), out.ptr))
        out.value?.let { windows.security.cryptography.certificates.IVector_String(it) }
    }
    val principalNames: windows.security.cryptography.certificates.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISubjectAlternativeNameInfo2_11(query(this@SubjectAlternativeNameInfo.ptr, guidOf(0x437a78c6u, 0x1c51u, 0x41eau, 0xb34a3d654398a370uL)), out.ptr))
        out.value?.let { windows.security.cryptography.certificates.IVector_String(it) }
    }
    val extension: windows.security.cryptography.certificates.CertificateExtension? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISubjectAlternativeNameInfo2_12(query(this@SubjectAlternativeNameInfo.ptr, guidOf(0x437a78c6u, 0x1c51u, 0x41eau, 0xb34a3d654398a370uL)), out.ptr))
        out.value?.let { windows.security.cryptography.certificates.CertificateExtension(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x582859f1u, 0x569du, 0x4c20u, 0xbe7b4e1c9a0bc52buL)
    }
}

private fun abiIUserCertificateEnrollmentManager_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUserCertificateEnrollmentManager_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIUserCertificateEnrollmentManager_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: Int, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3, a4.toInt(), address(a5), address(a6))

private fun abiIUserCertificateEnrollmentManager_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: Int, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3, a4.toInt(), address(a5), address(a6), address(a7))

private fun abiIUserCertificateEnrollmentManager2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class UserCertificateEnrollmentManager(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun createRequestAsync(request: windows.security.cryptography.certificates.CertificateRequestProperties?): String {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserCertificateEnrollmentManager_6(ptr, request?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                takeHstring(out.value)
            }
        }
    }
    suspend fun installCertificateAsync(certificate: String, installOption: UInt): Unit {
        val operation = memScoped {
            val h0 = hstringOf(certificate)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserCertificateEnrollmentManager_7(ptr, h0, installOption, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun importPfxDataAsync(pfxData: String, password: String, exportable: Int, keyProtectionLevel: Int, installOption: UInt, friendlyName: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(pfxData)
            val h1 = hstringOf(password)
            val h5 = hstringOf(friendlyName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserCertificateEnrollmentManager_8(ptr, h0, h1, exportable, keyProtectionLevel, installOption, h5, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun importPfxDataAsync(pfxData: String, password: String, exportable: Int, keyProtectionLevel: Int, installOption: UInt, friendlyName: String, keyStorageProvider: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(pfxData)
            val h1 = hstringOf(password)
            val h5 = hstringOf(friendlyName)
            val h6 = hstringOf(keyStorageProvider)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserCertificateEnrollmentManager_9(ptr, h0, h1, exportable, keyProtectionLevel, installOption, h5, h6, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun importPfxDataAsync(pfxData: String, password: String, pfxImportParameters: windows.security.cryptography.certificates.PfxImportParameters?): Unit {
        val operation = memScoped {
            val h0 = hstringOf(pfxData)
            val h1 = hstringOf(password)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserCertificateEnrollmentManager2_6(query(this@UserCertificateEnrollmentManager.ptr, guidOf(0xdad9cb1u, 0x65deu, 0x492au, 0xb86dfc5c482c3747uL)), h0, h1, pfxImportParameters?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96313718u, 0x22e1u, 0x4819u, 0xb20bab46a6eca06euL)
    }
}

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIUserCertificateStore_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUserCertificateStore_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUserCertificateStore_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserCertificateStore(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun requestAddAsync(certificate: windows.security.cryptography.certificates.Certificate?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserCertificateStore_6(ptr, certificate?.ptr, out.ptr))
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
    suspend fun requestDeleteAsync(certificate: windows.security.cryptography.certificates.Certificate?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserCertificateStore_7(ptr, certificate?.ptr, out.ptr))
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
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserCertificateStore_8(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc9fb1d83u, 0x789fu, 0x4b4eu, 0x9180045a757aac6duL)
    }
}

