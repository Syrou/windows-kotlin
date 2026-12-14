@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.userdataaccounts

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIUserDataAccount_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataAccount_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataAccount_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataAccount_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataAccount_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUserDataAccount_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataAccount_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataAccount_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataAccount_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataAccount_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_AppointmentCalendar: CValue<GUID> get() = guidOf(0xd26021acu, 0x99b4u, 0x5c40u, 0xb0d2d6835d2e9202uL)

private fun abiIUserDataAccount_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVectorView_1_6_4100(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_4101(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_AppointmentCalendar(ptr: COpaquePointer) : ComVector<windows.applicationmodel.appointments.AppointmentCalendar?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.appointments.AppointmentCalendar? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_4100(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.AppointmentCalendar(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_4101(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x774512d3u, 0xa564u, 0x5f8du, 0xb1043ec8f2a1104fuL)
    }
}

val IID_IAsyncOperation_IVectorView_EmailMailbox: CValue<GUID> get() = guidOf(0x5bed07ecu, 0xf5d5u, 0x5b25u, 0xb0679b22a4a762eauL)

private fun abiIUserDataAccount_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_EmailMailbox(ptr: COpaquePointer) : ComVector<windows.applicationmodel.email.EmailMailbox?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.email.EmailMailbox? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_4100(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailMailbox(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_4101(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd4816e16u, 0x43c9u, 0x5b63u, 0xa4446189acb56f6euL)
    }
}

val IID_IAsyncOperation_IVectorView_ContactList: CValue<GUID> get() = guidOf(0x79fd4783u, 0x5cc9u, 0x571bu, 0xbc42e2e2f8ddf967uL)

private fun abiIUserDataAccount_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_ContactList(ptr: COpaquePointer) : ComVector<windows.applicationmodel.contacts.ContactList?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.contacts.ContactList? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_4100(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactList(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_4101(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa55c7dcfu, 0xe3c9u, 0x5afau, 0x8667ca68230d7724uL)
    }
}

val IID_IAsyncOperation_IVectorView_ContactAnnotationList: CValue<GUID> get() = guidOf(0xa549e2bfu, 0x9e24u, 0x5352u, 0x923dff184f96acbbuL)

private fun abiIUserDataAccount_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_ContactAnnotationList(ptr: COpaquePointer) : ComVector<windows.applicationmodel.contacts.ContactAnnotationList?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.contacts.ContactAnnotationList? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_4100(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactAnnotationList(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_4101(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3bf71d9du, 0x2037u, 0x5e08u, 0xa7e1b937cf74bbd9uL)
    }
}

private fun abiIUserDataAccount2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataAccount2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

private fun abiIVector_1_6_4107(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_4108(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_4100(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_4101(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIVector_1_8_4109(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_4110(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_4111(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_4112(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_4113(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_4114(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_4115(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_4107(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_4108(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.userdataaccounts.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_4109(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.userdataaccounts.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_4110(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_4111(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_4112(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_4113(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_4114(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_4115(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiIUserDataAccount3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataAccount3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataAccount3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataAccount4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataAccount4_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUserDataAccount4_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_UserDataTaskList: CValue<GUID> get() = guidOf(0x2a4e06eeu, 0x9030u, 0x5ce6u, 0xad7fcf551795765duL)

private fun abiIUserDataAccount4_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_UserDataTaskList(ptr: COpaquePointer) : ComVector<windows.applicationmodel.userdatatasks.UserDataTaskList?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.userdatatasks.UserDataTaskList? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_4100(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.userdatatasks.UserDataTaskList(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_4101(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x910e3aeu, 0x2075u, 0x5486u, 0x866ff1590ade3616uL)
    }
}

val IID_IAsyncOperation_IVectorView_ContactGroup: CValue<GUID> get() = guidOf(0xf78d6a56u, 0x6e40u, 0x5f68u, 0x99deb0ec119ccab2uL)

private fun abiIUserDataAccount4_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_ContactGroup(ptr: COpaquePointer) : ComVector<windows.applicationmodel.contacts.ContactGroup?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.contacts.ContactGroup? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_4100(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactGroup(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_4101(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x124493aau, 0x1617u, 0x5d0au, 0xa5b64d1156fa95e5uL)
    }
}

val IID_IAsyncOperation_String: CValue<GUID> get() = guidOf(0x3e1fe603u, 0xf897u, 0x5263u, 0xb3280806426b8a79uL)

private fun abiIUserDataAccount4_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserDataAccount(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataAccount_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    var userDisplayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataAccount_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIUserDataAccount_8(ptr, h0))
        }
    var otherAppReadAccess: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUserDataAccount_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUserDataAccount_10(ptr, value))
        }
    val icon: windows.storage.streams.IRandomAccessStreamReference? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataAccount_11(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
    val deviceAccountTypeId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataAccount_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    val packageFamilyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataAccount_13(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun saveAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataAccount_14(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun deleteAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataAccount_15(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun findAppointmentCalendarsAsync(): windows.applicationmodel.userdataaccounts.IVectorView_AppointmentCalendar? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataAccount_16(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf478469bu, 0x9777u, 0x553du, 0xbeab1bb5eee1ca8buL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.userdataaccounts.IVectorView_AppointmentCalendar(it) }
            }
        }
    }
    suspend fun findEmailMailboxesAsync(): windows.applicationmodel.userdataaccounts.IVectorView_EmailMailbox? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataAccount_17(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x478ddb6au, 0xe122u, 0x5832u, 0x8263f3d90a1f5377uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.userdataaccounts.IVectorView_EmailMailbox(it) }
            }
        }
    }
    suspend fun findContactListsAsync(): windows.applicationmodel.userdataaccounts.IVectorView_ContactList? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataAccount_18(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xeaafaa0fu, 0x472bu, 0x5cb1u, 0xad7aad9fd505e2c5uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.userdataaccounts.IVectorView_ContactList(it) }
            }
        }
    }
    suspend fun findContactAnnotationListsAsync(): windows.applicationmodel.userdataaccounts.IVectorView_ContactAnnotationList? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataAccount_19(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xdd802265u, 0xec6fu, 0x5573u, 0xa09e02b1f18a8a51uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.userdataaccounts.IVectorView_ContactAnnotationList(it) }
            }
        }
    }
    val enterpriseId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataAccount2_6(query(this@UserDataAccount.ptr, guidOf(0x78cd89fu, 0xde82u, 0x404bu, 0x8195c8a3ac198f60uL)), out.ptr))
        takeHstring(out.value)
    }
    val isProtectedUnderLock: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUserDataAccount2_7(query(this@UserDataAccount.ptr, guidOf(0x78cd89fu, 0xde82u, 0x404bu, 0x8195c8a3ac198f60uL)), out.ptr))
        out.value.toInt() != 0
    }
    val explictReadAccessPackageFamilyNames: windows.applicationmodel.userdataaccounts.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataAccount3_6(query(this@UserDataAccount.ptr, guidOf(0x1533845u, 0x6c43u, 0x4286u, 0x9d693e1709a1f266uL)), out.ptr))
        out.value?.let { windows.applicationmodel.userdataaccounts.IVector_String(it) }
    }
    var displayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataAccount3_7(query(this@UserDataAccount.ptr, guidOf(0x1533845u, 0x6c43u, 0x4286u, 0x9d693e1709a1f266uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIUserDataAccount3_8(query(this@UserDataAccount.ptr, guidOf(0x1533845u, 0x6c43u, 0x4286u, 0x9d693e1709a1f266uL)), h0))
        }
    var canShowCreateContactGroup: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUserDataAccount4_6(query(this@UserDataAccount.ptr, guidOf(0xc4315210u, 0xeae5u, 0x4f0au, 0xa8b21cca115e008fuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIUserDataAccount4_7(query(this@UserDataAccount.ptr, guidOf(0xc4315210u, 0xeae5u, 0x4f0au, 0xa8b21cca115e008fuL)), (if (value) 1 else 0).toUByte()))
        }
    val providerProperties: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataAccount4_8(query(this@UserDataAccount.ptr, guidOf(0xc4315210u, 0xeae5u, 0x4f0au, 0xa8b21cca115e008fuL)), out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }
    suspend fun findUserDataTaskListsAsync(): windows.applicationmodel.userdataaccounts.IVectorView_UserDataTaskList? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataAccount4_9(query(this@UserDataAccount.ptr, guidOf(0xc4315210u, 0xeae5u, 0x4f0au, 0xa8b21cca115e008fuL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x4aba8568u, 0x5231u, 0x526cu, 0xb2e4805006b8ef2fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.userdataaccounts.IVectorView_UserDataTaskList(it) }
            }
        }
    }
    suspend fun findContactGroupsAsync(): windows.applicationmodel.userdataaccounts.IVectorView_ContactGroup? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataAccount4_10(query(this@UserDataAccount.ptr, guidOf(0xc4315210u, 0xeae5u, 0x4f0au, 0xa8b21cca115e008fuL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xbd49aed6u, 0x182cu, 0x5847u, 0x9467f750d1d029bcuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.userdataaccounts.IVectorView_ContactGroup(it) }
            }
        }
    }
    suspend fun tryShowCreateContactGroupAsync(): String {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataAccount4_11(query(this@UserDataAccount.ptr, guidOf(0xc4315210u, 0xeae5u, 0x4f0au, 0xa8b21cca115e008fuL)), out.ptr))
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

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9c4367eu, 0xb348u, 0x4910u, 0xbe944ad4bba6dea7uL)
    }
}

object UserDataAccountContentKinds {
    const val Email: Int = 1
    const val Contact: Int = 2
    const val Appointment: Int = 4
}

val IID_IAsyncOperation_UserDataAccountStore: CValue<GUID> get() = guidOf(0x6b68f1eu, 0x9937u, 0x5296u, 0xa55ed43dd8a7545cuL)

private fun abiIUserDataAccountManagerStatics_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUserDataAccountManagerStatics_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIUserDataAccountManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUserDataAccountManagerStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUserDataAccountManagerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class UserDataAccountManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun requestStoreAsync(storeAccessType: Int): windows.applicationmodel.userdataaccounts.UserDataAccountStore? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIUserDataAccountManagerStatics_6(factory("Windows.ApplicationModel.UserDataAccounts.UserDataAccountManager", guidOf(0xd9b89eau, 0x1928u, 0x4a20u, 0x86d53c737f7dc3b0uL)), storeAccessType, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x264c2ca9u, 0x29b4u, 0x5035u, 0xb4608c8d0e8fbcd9uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.userdataaccounts.UserDataAccountStore(it) }
                }
            }
        }
    
        suspend fun showAddAccountAsync(contentKinds: UInt): String {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIUserDataAccountManagerStatics_7(factory("Windows.ApplicationModel.UserDataAccounts.UserDataAccountManager", guidOf(0xd9b89eau, 0x1928u, 0x4a20u, 0x86d53c737f7dc3b0uL)), contentKinds, out.ptr))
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
    
        suspend fun showAccountSettingsAsync(id: String): Unit {
            val operation = memScoped {
                val h0 = hstringOf(id)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIUserDataAccountManagerStatics_8(factory("Windows.ApplicationModel.UserDataAccounts.UserDataAccountManager", guidOf(0xd9b89eau, 0x1928u, 0x4a20u, 0x86d53c737f7dc3b0uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun showAccountErrorResolverAsync(id: String): Unit {
            val operation = memScoped {
                val h0 = hstringOf(id)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIUserDataAccountManagerStatics_9(factory("Windows.ApplicationModel.UserDataAccounts.UserDataAccountManager", guidOf(0xd9b89eau, 0x1928u, 0x4a20u, 0x86d53c737f7dc3b0uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        fun getForUser(user: windows.system.User?): windows.applicationmodel.userdataaccounts.UserDataAccountManagerForUser? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataAccountManagerStatics2_6(factory("Windows.ApplicationModel.UserDataAccounts.UserDataAccountManager", guidOf(0x6a3ded88u, 0x316bu, 0x435eu, 0xb534f7d4b4b7dba6uL)), user?.ptr, out.ptr))
            out.value?.let { windows.applicationmodel.userdataaccounts.UserDataAccountManagerForUser(it) }
        }
    
    }
}

private fun abiIUserDataAccountManagerForUser_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUserDataAccountManagerForUser_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserDataAccountManagerForUser(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun requestStoreAsync(storeAccessType: Int): windows.applicationmodel.userdataaccounts.UserDataAccountStore? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataAccountManagerForUser_6(ptr, storeAccessType, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x264c2ca9u, 0x29b4u, 0x5035u, 0xb4608c8d0e8fbcd9uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.userdataaccounts.UserDataAccountStore(it) }
            }
        }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataAccountManagerForUser_7(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56a6e8dbu, 0xdb8fu, 0x41abu, 0xa65f8c5971aac982uL)
    }
}

object UserDataAccountOtherAppReadAccess {
    const val SystemOnly: Int = 0
    const val Full: Int = 1
    const val None: Int = 2
}

val IID_IAsyncOperation_IVectorView_UserDataAccount: CValue<GUID> get() = guidOf(0x8461a475u, 0x5f2fu, 0x5a03u, 0xb9f801e1324def3buL)

private fun abiIUserDataAccountStore_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_UserDataAccount(ptr: COpaquePointer) : ComVector<windows.applicationmodel.userdataaccounts.UserDataAccount?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.userdataaccounts.UserDataAccount? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_4100(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.userdataaccounts.UserDataAccount(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_4101(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x65f4f73eu, 0x3271u, 0x5999u, 0x93d85a3d78be13a6uL)
    }
}

val IID_IAsyncOperation_UserDataAccount: CValue<GUID> get() = guidOf(0xf0aeb2afu, 0xa69bu, 0x5caau, 0xa28332e697a65d31uL)

private fun abiIUserDataAccountStore_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUserDataAccountStore_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUserDataAccountStore2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIUserDataAccountStore3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class UserDataAccountStore(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun findAccountsAsync(): windows.applicationmodel.userdataaccounts.IVectorView_UserDataAccount? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataAccountStore_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xdc12096du, 0x7e54u, 0x54a2u, 0xab99280f30f0ff81uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.userdataaccounts.IVectorView_UserDataAccount(it) }
            }
        }
    }
    suspend fun getAccountAsync(id: String): windows.applicationmodel.userdataaccounts.UserDataAccount? {
        val operation = memScoped {
            val h0 = hstringOf(id)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataAccountStore_7(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xab92e426u, 0x2ac6u, 0x5ffbu, 0x88cacbdd91df3927uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.userdataaccounts.UserDataAccount(it) }
            }
        }
    }
    suspend fun createAccountAsync(userDisplayName: String): windows.applicationmodel.userdataaccounts.UserDataAccount? {
        val operation = memScoped {
            val h0 = hstringOf(userDisplayName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataAccountStore_8(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xab92e426u, 0x2ac6u, 0x5ffbu, 0x88cacbdd91df3927uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.userdataaccounts.UserDataAccount(it) }
            }
        }
    }
    suspend fun createAccountAsync(userDisplayName: String, packageRelativeAppId: String): windows.applicationmodel.userdataaccounts.UserDataAccount? {
        val operation = memScoped {
            val h0 = hstringOf(userDisplayName)
            val h1 = hstringOf(packageRelativeAppId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataAccountStore2_6(query(this@UserDataAccountStore.ptr, guidOf(0xb1e0aef7u, 0x9560u, 0x4631u, 0x8af0061d30161469uL)), h0, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xab92e426u, 0x2ac6u, 0x5ffbu, 0x88cacbdd91df3927uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.userdataaccounts.UserDataAccount(it) }
            }
        }
    }
    fun onStoreChanged(handler: (windows.applicationmodel.userdataaccounts.UserDataAccountStore?, windows.applicationmodel.userdataaccounts.UserDataAccountStoreChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@UserDataAccountStore.ptr, guidOf(0xb1e0aef7u, 0x9560u, 0x4631u, 0x8af0061d30161469uL)), 7, 8, delegate2(guidOf(0x7b27aec8u, 0x690u, 0x5063u, 0xbeb0d9e2eb1a1201uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.userdataaccounts.UserDataAccountStore(it) }
            val p1 = lent(a1) { windows.applicationmodel.userdataaccounts.UserDataAccountStoreChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun createAccountAsync(userDisplayName: String, packageRelativeAppId: String, enterpriseId: String): windows.applicationmodel.userdataaccounts.UserDataAccount? {
        val operation = memScoped {
            val h0 = hstringOf(userDisplayName)
            val h1 = hstringOf(packageRelativeAppId)
            val h2 = hstringOf(enterpriseId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataAccountStore3_6(query(this@UserDataAccountStore.ptr, guidOf(0x8142c094u, 0xf3c9u, 0x478bu, 0xb1176585bebb6789uL)), h0, h1, h2, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xab92e426u, 0x2ac6u, 0x5ffbu, 0x88cacbdd91df3927uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.userdataaccounts.UserDataAccount(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2073b0adu, 0x7d0au, 0x4e76u, 0xbf452368f978a59auL)
    }
}

object UserDataAccountStoreAccessType {
    const val AllAccountsReadOnly: Int = 0
    const val AppAccountsReadWrite: Int = 1
}

private fun abiIUserDataAccountStoreChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserDataAccountStoreChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataAccountStoreChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84e3e2e5u, 0x8820u, 0x4512u, 0xb1f62e035be1072cuL)
    }
}

