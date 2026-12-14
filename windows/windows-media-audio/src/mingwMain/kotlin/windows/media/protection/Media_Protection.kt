@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.media.protection

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIComponentLoadFailedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIComponentLoadFailedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ComponentLoadFailedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val information: windows.media.protection.RevocationAndRenewalInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIComponentLoadFailedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.protection.RevocationAndRenewalInformation(it) }
    }
    val completion: windows.media.protection.MediaProtectionServiceCompletion? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIComponentLoadFailedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.media.protection.MediaProtectionServiceCompletion(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95972e93u, 0x7746u, 0x417eu, 0x8495f031bbc5862cuL)
    }
}

val IID_IAsyncOperationWithProgress_RenewalStatus_UInt32: CValue<GUID> get() = guidOf(0x595dcc09u, 0x9ad3u, 0x5094u, 0x800a0883cce1ef01uL)

private fun abiIComponentRenewalStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ComponentRenewal(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun renewSystemComponentsAsync(information: windows.media.protection.RevocationAndRenewalInformation?): Int {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIComponentRenewalStatics_6(factory("Windows.Media.Protection.ComponentRenewal", guidOf(0x6ffbcd67u, 0xb795u, 0x48c5u, 0x8b7ba7c4efe202e3uL)), information?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 8, guidOf(0xec067827u, 0x67d9u, 0x59a6u, 0xa57b3e7ca12b89c1uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 10, address(out.ptr)))
                    out.value
                }
            }
        }
    
    }
}

object GraphicsTrustStatus {
    const val TrustNotRequired: Int = 0
    const val TrustEstablished: Int = 1
    const val EnvironmentNotSupported: Int = 2
    const val DriverNotSupported: Int = 3
    const val DriverSigningFailure: Int = 4
    const val UnknownFailure: Int = 5
}

object HdcpProtection {
    const val Off: Int = 0
    const val On: Int = 1
    const val OnWithTypeEnforcement: Int = 2
}

private fun abiIHdcpSession_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IReference_HdcpProtection: CValue<GUID> get() = guidOf(0x8e330979u, 0x2fefu, 0x5d68u, 0x88aaa9ee6697d117uL)

private fun abiIReference_1_6_15039(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_HdcpProtection(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIReference_1_6_15039(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8e330979u, 0x2fefu, 0x5d68u, 0x88aaa9ee6697d117uL)
    }
}

private fun abiIHdcpSession_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_HdcpSetProtectionResult: CValue<GUID> get() = guidOf(0x5061ee0fu, 0x899au, 0x569cu, 0xa0a3c2566eb88142uL)

private fun abiIHdcpSession_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIClosable_6_15042(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class HdcpSession(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Protection.HdcpSession"))
    fun isEffectiveProtectionAtLeast(protection: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHdcpSession_6(ptr, protection, out.ptr))
        out.value.toInt() != 0
    }
    fun getEffectiveProtection(): windows.media.protection.IReference_HdcpProtection? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHdcpSession_7(ptr, out.ptr))
        out.value?.let { windows.media.protection.IReference_HdcpProtection(it) }
    }
    suspend fun setDesiredMinProtectionAsync(protection: Int): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHdcpSession_8(ptr, protection, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x19344a58u, 0xa5c1u, 0x5168u, 0x803e632771628143uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun onProtectionChanged(handler: (windows.media.protection.HdcpSession?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0xf82ae043u, 0x54fbu, 0x5366u, 0xa60719b68e6bab8cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.protection.HdcpSession(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_15042(query(this@HdcpSession.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x718845e9u, 0x64d7u, 0x426du, 0x809b1be461941a2auL)
    }
}

object HdcpSetProtectionResult {
    const val Success: Int = 0
    const val TimedOut: Int = 1
    const val NotSupported: Int = 2
    const val UnknownFailure: Int = 3
}

class IMediaProtectionServiceRequest(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb1de0ea6u, 0x2094u, 0x478du, 0x87a48b95200f85c6uL)
    }
}

private fun abiIMediaProtectionManager_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaProtectionManager(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Protection.MediaProtectionManager"))
    fun onServiceRequested(handler: (windows.media.protection.MediaProtectionManager?, windows.media.protection.ServiceRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xd2d690bau, 0xcac9u, 0x48e1u, 0x95c0d38495a84055uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.protection.MediaProtectionManager(it) }
            val p1 = lent(a1) { windows.media.protection.ServiceRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onRebootNeeded(handler: (windows.media.protection.MediaProtectionManager?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate1(guidOf(0x64e12a45u, 0x973bu, 0x4a3au, 0xb26091898a49a82cuL)) { a0 ->
            val p0 = lent(a0) { windows.media.protection.MediaProtectionManager(it) }
            handler(p0)
            p0?.release()
        })
    }
    fun onComponentLoadFailed(handler: (windows.media.protection.MediaProtectionManager?, windows.media.protection.ComponentLoadFailedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x95da643cu, 0x6db9u, 0x424bu, 0x86ca091af432081cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.protection.MediaProtectionManager(it) }
            val p1 = lent(a1) { windows.media.protection.ComponentLoadFailedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val properties: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaProtectionManager_12(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x45694947u, 0xc741u, 0x434bu, 0xa79e474c12d93d2fuL)
    }
}

private fun abiIMediaProtectionPMPServer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaProtectionPMPServerFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class MediaProtectionPMPServer(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(pProperties: Inspectable?) : this(newMediaProtectionPMPServer0(pProperties))
    val properties: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaProtectionPMPServer_6(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc111226u, 0x7b26u, 0x4d31u, 0x95bb9c1b08ef7fc0uL)
    }
}

private fun newMediaProtectionPMPServer0(pProperties: Inspectable?): COpaquePointer = memScoped {
    val q0 = pProperties?.let { query(it.ptr, guidOf(0x8a43ed9fu, 0xf4e6u, 0x4421u, 0xacf91dab2986820cuL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMediaProtectionPMPServerFactory_6(factory("Windows.Media.Protection.MediaProtectionPMPServer", guidOf(0x602c8e5eu, 0xf7d2u, 0x487eu, 0xaf91dbc4252b2182uL)), q0, out.ptr))
    out.value!!
}

private fun abiIMediaProtectionServiceCompletion_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class MediaProtectionServiceCompletion(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(success: Boolean): Unit = memScoped {
        checkHresult(abiIMediaProtectionServiceCompletion_6(ptr, (if (success) 1 else 0).toUByte()))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8b5cca18u, 0xcfd5u, 0x44eeu, 0xa2eddf76010c14b5uL)
    }
}

private fun abiIProtectionCapabilities_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class ProtectionCapabilities(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Protection.ProtectionCapabilities"))
    fun isTypeSupported(type: String, keySystem: String): Int = memScoped {
        val h0 = hstringOf(type)
        val h1 = hstringOf(keySystem)
        val out = alloc<IntVar>()
        checkHresult(abiIProtectionCapabilities_6(ptr, h0, h1, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc7ac5d7eu, 0x7480u, 0x4d29u, 0xa4647bcd913dd8e4uL)
    }
}

object ProtectionCapabilityResult {
    const val NotSupported: Int = 0
    const val Maybe: Int = 1
    const val Probably: Int = 2
}

object RenewalStatus {
    const val NotStarted: Int = 0
    const val UpdatesInProgress: Int = 1
    const val UserCancelled: Int = 2
    const val AppComponentsMayNeedUpdating: Int = 3
    const val NoComponentsFound: Int = 4
}

val IID_IVector_RevocationAndRenewalItem: CValue<GUID> get() = guidOf(0x3623cc0cu, 0xc765u, 0x57fbu, 0x967dc7cb6097bd78uL)

private fun abiIVector_1_6_15048(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_15049(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_RevocationAndRenewalItem: CValue<GUID> get() = guidOf(0x4a8793e2u, 0x33b8u, 0x5850u, 0x99436a94375caa89uL)

private fun abiIVectorView_1_6_15050(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_15051(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_RevocationAndRenewalItem(ptr: COpaquePointer) : ComVector<windows.media.protection.RevocationAndRenewalItem?>(ptr) {
    override operator fun get(index: UInt): windows.media.protection.RevocationAndRenewalItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15050(ptr, index, out.ptr))
        out.value?.let { windows.media.protection.RevocationAndRenewalItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15051(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4a8793e2u, 0x33b8u, 0x5850u, 0x99436a94375caa89uL)
    }
}

private fun abiIVector_1_8_15052(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_15053(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_15054(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_15055(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_15056(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_15057(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_15058(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_RevocationAndRenewalItem(ptr: COpaquePointer) : ComVector<windows.media.protection.RevocationAndRenewalItem?>(ptr) {
    override operator fun get(index: UInt): windows.media.protection.RevocationAndRenewalItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_15048(ptr, index, out.ptr))
        out.value?.let { windows.media.protection.RevocationAndRenewalItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_15049(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.media.protection.IVectorView_RevocationAndRenewalItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_15052(ptr, out.ptr))
        out.value?.let { windows.media.protection.IVectorView_RevocationAndRenewalItem(it) }
    }
    operator fun set(index: UInt, value0: windows.media.protection.RevocationAndRenewalItem?): Unit = memScoped {
        checkHresult(abiIVector_1_10_15053(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.media.protection.RevocationAndRenewalItem?): Unit = memScoped {
        checkHresult(abiIVector_1_11_15054(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_15055(ptr, index))
        Unit
    }
    fun append(value0: windows.media.protection.RevocationAndRenewalItem?): Unit = memScoped {
        checkHresult(abiIVector_1_13_15056(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_15057(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_15058(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3623cc0cu, 0xc765u, 0x57fbu, 0x967dc7cb6097bd78uL)
    }
}

private fun abiIRevocationAndRenewalInformation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RevocationAndRenewalInformation(ptr: COpaquePointer) : Inspectable(ptr) {
    val items: windows.media.protection.IVector_RevocationAndRenewalItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRevocationAndRenewalInformation_6(ptr, out.ptr))
        out.value?.let { windows.media.protection.IVector_RevocationAndRenewalItem(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf3a1937bu, 0x2501u, 0x439eu, 0xa6e76fc95e175fcfuL)
    }
}

private fun abiIRevocationAndRenewalItem_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRevocationAndRenewalItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRevocationAndRenewalItem_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRevocationAndRenewalItem_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRevocationAndRenewalItem_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RevocationAndRenewalItem(ptr: COpaquePointer) : Inspectable(ptr) {
    val reasons: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIRevocationAndRenewalItem_6(ptr, out.ptr))
        out.value
    }
    val headerHash: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRevocationAndRenewalItem_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val publicKeyHash: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRevocationAndRenewalItem_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRevocationAndRenewalItem_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val renewalId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRevocationAndRenewalItem_10(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3099c20cu, 0x3cf0u, 0x49eau, 0x902dcaf32d2dde2cuL)
    }
}

object RevocationAndRenewalReasons {
    const val UserModeComponentLoad: Int = 1
    const val KernelModeComponentLoad: Int = 2
    const val AppComponent: Int = 4
    const val GlobalRevocationListLoadFailed: Int = 16
    const val InvalidGlobalRevocationListSignature: Int = 32
    const val GlobalRevocationListAbsent: Int = 4096
    const val ComponentRevoked: Int = 8192
    const val InvalidComponentCertificateExtendedKeyUse: Int = 16384
    const val ComponentCertificateRevoked: Int = 32768
    const val InvalidComponentCertificateRoot: Int = 65536
    const val ComponentHighSecurityCertificateRevoked: Int = 131072
    const val ComponentLowSecurityCertificateRevoked: Int = 262144
    const val BootDriverVerificationFailed: Int = 1048576
    const val ComponentSignedWithTestCertificate: Int = 16777216
    const val EncryptionFailure: Int = 268435456
}

private fun abiIServiceRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIServiceRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIServiceRequestedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ServiceRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.media.protection.IMediaProtectionServiceRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIServiceRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.protection.IMediaProtectionServiceRequest(it) }
    }
    val completion: windows.media.protection.MediaProtectionServiceCompletion? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIServiceRequestedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.media.protection.MediaProtectionServiceCompletion(it) }
    }
    val mediaPlaybackItem: windows.media.playback.MediaPlaybackItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIServiceRequestedEventArgs2_6(query(this@ServiceRequestedEventArgs.ptr, guidOf(0x553c69d6u, 0xfafeu, 0x4128u, 0x8dfa130e398a13a7uL)), out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackItem(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x34283bafu, 0xabb4u, 0x4fc1u, 0xbd8993f106573a49uL)
    }
}

