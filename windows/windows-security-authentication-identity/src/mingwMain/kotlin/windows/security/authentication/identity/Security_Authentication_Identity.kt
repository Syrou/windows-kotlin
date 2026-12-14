@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.security.authentication.identity

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIEnterpriseKeyCredentialRegistrationInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnterpriseKeyCredentialRegistrationInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnterpriseKeyCredentialRegistrationInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnterpriseKeyCredentialRegistrationInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnterpriseKeyCredentialRegistrationInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EnterpriseKeyCredentialRegistrationInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val tenantId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEnterpriseKeyCredentialRegistrationInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val tenantName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEnterpriseKeyCredentialRegistrationInfo_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val subject: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEnterpriseKeyCredentialRegistrationInfo_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val keyId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEnterpriseKeyCredentialRegistrationInfo_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val keyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEnterpriseKeyCredentialRegistrationInfo_10(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38321accu, 0x672bu, 0x4823u, 0xb6036b3c753daf97uL)
    }
}

val IID_IAsyncOperation_IVectorView_EnterpriseKeyCredentialRegistrationInfo: CValue<GUID> get() = guidOf(0xbd64c2fu, 0x8b1du, 0x56d4u, 0xa707fab5315e7278uL)

private fun abiIEnterpriseKeyCredentialRegistrationManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVectorView_1_6_16979(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_16980(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_EnterpriseKeyCredentialRegistrationInfo(ptr: COpaquePointer) : ComVector<windows.security.authentication.identity.EnterpriseKeyCredentialRegistrationInfo?>(ptr) {
    override operator fun get(index: UInt): windows.security.authentication.identity.EnterpriseKeyCredentialRegistrationInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_16979(ptr, index, out.ptr))
        out.value?.let { windows.security.authentication.identity.EnterpriseKeyCredentialRegistrationInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_16980(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b631cbbu, 0x63f8u, 0x5effu, 0x881569c822c09ce1uL)
    }
}

private fun abiIEnterpriseKeyCredentialRegistrationManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EnterpriseKeyCredentialRegistrationManager(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getRegistrationsAsync(): windows.security.authentication.identity.IVectorView_EnterpriseKeyCredentialRegistrationInfo? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEnterpriseKeyCredentialRegistrationManager_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x67746c40u, 0xade0u, 0x5981u, 0xae23104891748853uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.security.authentication.identity.IVectorView_EnterpriseKeyCredentialRegistrationInfo(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x83f3be3fu, 0xa25fu, 0x4cbau, 0xbb8ebdc32d03c297uL)
        val current: windows.security.authentication.identity.EnterpriseKeyCredentialRegistrationManager? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEnterpriseKeyCredentialRegistrationManagerStatics_6(factory("Windows.Security.Authentication.Identity.EnterpriseKeyCredentialRegistrationManager", guidOf(0x77b85e9eu, 0xacf4u, 0x4bc0u, 0xbac240bb46efbb3fuL)), out.ptr))
            out.value?.let { windows.security.authentication.identity.EnterpriseKeyCredentialRegistrationManager(it) }
        }
    
    }
}

