@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.userdataaccounts.provider

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIUserDataAccountProviderOperation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IUserDataAccountProviderOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUserDataAccountProviderOperation_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa20aad63u, 0x888cu, 0x4a62u, 0xa3dd34d07a802b2buL)
    }
}

private fun abiIUserDataAccountPartnerAccountInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataAccountPartnerAccountInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataAccountPartnerAccountInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserDataAccountPartnerAccountInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataAccountPartnerAccountInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val priority: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIUserDataAccountPartnerAccountInfo_7(ptr, out.ptr))
        out.value
    }
    val accountKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUserDataAccountPartnerAccountInfo_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f200037u, 0xf6efu, 0x4ec3u, 0x8630012c59c1149fuL)
    }
}

private fun abiIUserDataAccountProviderAddAccountOperation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_UserDataAccountPartnerAccountInfo: CValue<GUID> get() = guidOf(0xb730f093u, 0xe2fbu, 0x5b20u, 0x9d9e4f9defe647b0uL)

private fun abiIVectorView_1_6_4143(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_4144(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_UserDataAccountPartnerAccountInfo(ptr: COpaquePointer) : ComVector<windows.applicationmodel.userdataaccounts.provider.UserDataAccountPartnerAccountInfo?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.userdataaccounts.provider.UserDataAccountPartnerAccountInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_4143(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.userdataaccounts.provider.UserDataAccountPartnerAccountInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_4144(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb730f093u, 0xe2fbu, 0x5b20u, 0x9d9e4f9defe647b0uL)
    }
}

private fun abiIUserDataAccountProviderAddAccountOperation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataAccountProviderAddAccountOperation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserDataAccountProviderAddAccountOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    val contentKinds: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIUserDataAccountProviderAddAccountOperation_6(ptr, out.ptr))
        out.value
    }
    val partnerAccountInfos: windows.applicationmodel.userdataaccounts.provider.IVectorView_UserDataAccountPartnerAccountInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataAccountProviderAddAccountOperation_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.userdataaccounts.provider.IVectorView_UserDataAccountPartnerAccountInfo(it) }
    }
    fun reportCompleted(userDataAccountId: String): Unit = memScoped {
        val h0 = hstringOf(userDataAccountId)
        checkHresult(abiIUserDataAccountProviderAddAccountOperation_8(ptr, h0))
        Unit
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUserDataAccountProviderOperation_6(query(this@UserDataAccountProviderAddAccountOperation.ptr, guidOf(0xa20aad63u, 0x888cu, 0x4a62u, 0xa3dd34d07a802b2buL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9c72530u, 0x3f84u, 0x4b5du, 0x8eaa45e97aa842eduL)
    }
}

object UserDataAccountProviderOperationKind {
    const val AddAccount: Int = 0
    const val Settings: Int = 1
    const val ResolveErrors: Int = 2
}

object UserDataAccountProviderPartnerAccountKind {
    const val Exchange: Int = 0
    const val PopOrImap: Int = 1
}

private fun abiIUserDataAccountProviderResolveErrorsOperation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataAccountProviderResolveErrorsOperation_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class UserDataAccountProviderResolveErrorsOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    val userDataAccountId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataAccountProviderResolveErrorsOperation_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun reportCompleted(): Unit = memScoped {
        checkHresult(abiIUserDataAccountProviderResolveErrorsOperation_7(ptr))
        Unit
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUserDataAccountProviderOperation_6(query(this@UserDataAccountProviderResolveErrorsOperation.ptr, guidOf(0xa20aad63u, 0x888cu, 0x4a62u, 0xa3dd34d07a802b2buL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6235dc15u, 0xbfcbu, 0x41e1u, 0x99579759a28846ccuL)
    }
}

private fun abiIUserDataAccountProviderSettingsOperation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataAccountProviderSettingsOperation_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class UserDataAccountProviderSettingsOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    val userDataAccountId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataAccountProviderSettingsOperation_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun reportCompleted(): Unit = memScoped {
        checkHresult(abiIUserDataAccountProviderSettingsOperation_7(ptr))
        Unit
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUserDataAccountProviderOperation_6(query(this@UserDataAccountProviderSettingsOperation.ptr, guidOf(0xa20aad63u, 0x888cu, 0x4a62u, 0xa3dd34d07a802b2buL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92034db7u, 0x8648u, 0x4f30u, 0xacfa3002658ca80duL)
    }
}

