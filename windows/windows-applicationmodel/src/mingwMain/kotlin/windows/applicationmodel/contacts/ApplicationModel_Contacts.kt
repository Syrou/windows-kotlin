@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.contacts

import kotlinx.cinterop.*
import windows.runtime.*

val IID_IAsyncOperation_IVectorView_Contact: CValue<GUID> get() = guidOf(0x938328e5u, 0xd460u, 0x50ccu, 0x9c947026a6b2e5b2uL)

private fun abiIAggregateContactManager_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVectorView_1_6_1803(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_1804(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_Contact(ptr: COpaquePointer) : ComVector<windows.applicationmodel.contacts.Contact?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.contacts.Contact? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_1803(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.Contact(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1804(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9bca75b8u, 0xb0fau, 0x5761u, 0xb959381927a5f9d0uL)
    }
}

val IID_IAsyncOperation_Contact: CValue<GUID> get() = guidOf(0x857db963u, 0xf62cu, 0x53c4u, 0xa3a0f6bf0c8fd3d3uL)

private fun abiIAggregateContactManager_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAggregateContactManager_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIAggregateContactManager_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAggregateContactManager2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class AggregateContactManager(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun findRawContactsAsync(contact: windows.applicationmodel.contacts.Contact?): windows.applicationmodel.contacts.IVectorView_Contact? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAggregateContactManager_6(ptr, contact?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x22da703au, 0xc764u, 0x58cbu, 0x9185ccfac360025auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.IVectorView_Contact(it) }
            }
        }
    }
    suspend fun tryLinkContactsAsync(primaryContact: windows.applicationmodel.contacts.Contact?, secondaryContact: windows.applicationmodel.contacts.Contact?): windows.applicationmodel.contacts.Contact? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAggregateContactManager_7(ptr, primaryContact?.ptr, secondaryContact?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa1d09beeu, 0xc181u, 0x5419u, 0xbd148223b95f29a1uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.Contact(it) }
            }
        }
    }
    suspend fun unlinkRawContactAsync(contact: windows.applicationmodel.contacts.Contact?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAggregateContactManager_8(ptr, contact?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun trySetPreferredSourceForPictureAsync(aggregateContact: windows.applicationmodel.contacts.Contact?, rawContact: windows.applicationmodel.contacts.Contact?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAggregateContactManager_9(ptr, aggregateContact?.ptr, rawContact?.ptr, out.ptr))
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
    suspend fun setRemoteIdentificationInformationAsync(contactListId: String, remoteSourceId: String, accountId: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(contactListId)
            val h1 = hstringOf(remoteSourceId)
            val h2 = hstringOf(accountId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAggregateContactManager2_6(query(this@AggregateContactManager.ptr, guidOf(0x5e8cc2d8u, 0xa9cdu, 0x4430u, 0x9c4b01348db2ca50uL)), h0, h1, h2, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x379d5ddu, 0xdb5au, 0x4fd3u, 0xb54e4df17917a212uL)
    }
}

private fun abiIContact_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContact_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContact_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContact_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_IContactField: CValue<GUID> get() = guidOf(0xf9dd472bu, 0x4f50u, 0x583au, 0xa3aab73af54806beuL)

private fun abiIVector_1_6_1813(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_1814(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_IContactField: CValue<GUID> get() = guidOf(0x1a4c5b35u, 0x7ef5u, 0x5eeau, 0x94c7fdf1f617aa7euL)

class IVectorView_IContactField(ptr: COpaquePointer) : ComVector<windows.applicationmodel.contacts.IContactField?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.contacts.IContactField? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_1803(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IContactField(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1804(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a4c5b35u, 0x7ef5u, 0x5eeau, 0x94c7fdf1f617aa7euL)
    }
}

private fun abiIVector_1_8_1815(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_1816(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_1817(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_1818(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_1819(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_1820(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_1821(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_IContactField(ptr: COpaquePointer) : ComVector<windows.applicationmodel.contacts.IContactField?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.contacts.IContactField? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_1813(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IContactField(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_1814(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.contacts.IVectorView_IContactField? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_1815(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVectorView_IContactField(it) }
    }
    operator fun set(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0xb176486au, 0xd293u, 0x492cu, 0xa058db575b3e3c0fuL)) }
        checkHresult(abiIVector_1_10_1816(ptr, index, q1))
        Unit
    }
    fun insertAt(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0xb176486au, 0xd293u, 0x492cu, 0xa058db575b3e3c0fuL)) }
        checkHresult(abiIVector_1_11_1817(ptr, index, q1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_1818(ptr, index))
        Unit
    }
    fun append(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0xb176486au, 0xd293u, 0x492cu, 0xa058db575b3e3c0fuL)) }
        checkHresult(abiIVector_1_13_1819(ptr, q0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_1820(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_1821(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf9dd472bu, 0x4f50u, 0x583au, 0xa3aab73af54806beuL)
    }
}

private fun abiIContact_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContact2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContact2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContact2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContact2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_ContactPhone: CValue<GUID> get() = guidOf(0x6d1f883au, 0x1f30u, 0x5a87u, 0xb54a8e2245ed1001uL)

val IID_IVectorView_ContactPhone: CValue<GUID> get() = guidOf(0x145e78a9u, 0xe7f9u, 0x5998u, 0x802adbfc914ccf36uL)

class IVectorView_ContactPhone(ptr: COpaquePointer) : ComVector<windows.applicationmodel.contacts.ContactPhone?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.contacts.ContactPhone? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_1803(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactPhone(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1804(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x145e78a9u, 0xe7f9u, 0x5998u, 0x802adbfc914ccf36uL)
    }
}

class IVector_ContactPhone(ptr: COpaquePointer) : ComVector<windows.applicationmodel.contacts.ContactPhone?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.contacts.ContactPhone? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_1813(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactPhone(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_1814(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.contacts.IVectorView_ContactPhone? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_1815(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVectorView_ContactPhone(it) }
    }
    operator fun set(index: UInt, value0: windows.applicationmodel.contacts.ContactPhone?): Unit = memScoped {
        checkHresult(abiIVector_1_10_1816(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.applicationmodel.contacts.ContactPhone?): Unit = memScoped {
        checkHresult(abiIVector_1_11_1817(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_1818(ptr, index))
        Unit
    }
    fun append(value0: windows.applicationmodel.contacts.ContactPhone?): Unit = memScoped {
        checkHresult(abiIVector_1_13_1819(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_1820(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_1821(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d1f883au, 0x1f30u, 0x5a87u, 0xb54a8e2245ed1001uL)
    }
}

private fun abiIContact2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_ContactEmail: CValue<GUID> get() = guidOf(0x4ce06787u, 0xdea1u, 0x559fu, 0xa70afcbe59dbd3a4uL)

val IID_IVectorView_ContactEmail: CValue<GUID> get() = guidOf(0x8c3e5f9eu, 0x825au, 0x5164u, 0x90d3f97f7f88ecb0uL)

class IVectorView_ContactEmail(ptr: COpaquePointer) : ComVector<windows.applicationmodel.contacts.ContactEmail?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.contacts.ContactEmail? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_1803(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactEmail(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1804(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c3e5f9eu, 0x825au, 0x5164u, 0x90d3f97f7f88ecb0uL)
    }
}

class IVector_ContactEmail(ptr: COpaquePointer) : ComVector<windows.applicationmodel.contacts.ContactEmail?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.contacts.ContactEmail? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_1813(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactEmail(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_1814(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.contacts.IVectorView_ContactEmail? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_1815(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVectorView_ContactEmail(it) }
    }
    operator fun set(index: UInt, value0: windows.applicationmodel.contacts.ContactEmail?): Unit = memScoped {
        checkHresult(abiIVector_1_10_1816(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.applicationmodel.contacts.ContactEmail?): Unit = memScoped {
        checkHresult(abiIVector_1_11_1817(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_1818(ptr, index))
        Unit
    }
    fun append(value0: windows.applicationmodel.contacts.ContactEmail?): Unit = memScoped {
        checkHresult(abiIVector_1_13_1819(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_1820(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_1821(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ce06787u, 0xdea1u, 0x559fu, 0xa70afcbe59dbd3a4uL)
    }
}

private fun abiIContact2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_ContactAddress: CValue<GUID> get() = guidOf(0xd0c298eeu, 0x1520u, 0x539eu, 0x84b3a25909717d20uL)

val IID_IVectorView_ContactAddress: CValue<GUID> get() = guidOf(0xe7fabc7du, 0x79c2u, 0x5862u, 0x859e959002d7b955uL)

class IVectorView_ContactAddress(ptr: COpaquePointer) : ComVector<windows.applicationmodel.contacts.ContactAddress?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.contacts.ContactAddress? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_1803(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactAddress(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1804(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7fabc7du, 0x79c2u, 0x5862u, 0x859e959002d7b955uL)
    }
}

class IVector_ContactAddress(ptr: COpaquePointer) : ComVector<windows.applicationmodel.contacts.ContactAddress?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.contacts.ContactAddress? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_1813(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactAddress(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_1814(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.contacts.IVectorView_ContactAddress? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_1815(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVectorView_ContactAddress(it) }
    }
    operator fun set(index: UInt, value0: windows.applicationmodel.contacts.ContactAddress?): Unit = memScoped {
        checkHresult(abiIVector_1_10_1816(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.applicationmodel.contacts.ContactAddress?): Unit = memScoped {
        checkHresult(abiIVector_1_11_1817(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_1818(ptr, index))
        Unit
    }
    fun append(value0: windows.applicationmodel.contacts.ContactAddress?): Unit = memScoped {
        checkHresult(abiIVector_1_13_1819(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_1820(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_1821(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd0c298eeu, 0x1520u, 0x539eu, 0x84b3a25909717d20uL)
    }
}

private fun abiIContact2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_ContactConnectedServiceAccount: CValue<GUID> get() = guidOf(0x2c55fb80u, 0xa759u, 0x5faeu, 0xbc299907e0976048uL)

val IID_IVectorView_ContactConnectedServiceAccount: CValue<GUID> get() = guidOf(0x2687a6f4u, 0x5f99u, 0x50a1u, 0x88d15d7cc7c7f236uL)

class IVectorView_ContactConnectedServiceAccount(ptr: COpaquePointer) : ComVector<windows.applicationmodel.contacts.ContactConnectedServiceAccount?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.contacts.ContactConnectedServiceAccount? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_1803(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactConnectedServiceAccount(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1804(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2687a6f4u, 0x5f99u, 0x50a1u, 0x88d15d7cc7c7f236uL)
    }
}

class IVector_ContactConnectedServiceAccount(ptr: COpaquePointer) : ComVector<windows.applicationmodel.contacts.ContactConnectedServiceAccount?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.contacts.ContactConnectedServiceAccount? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_1813(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactConnectedServiceAccount(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_1814(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.contacts.IVectorView_ContactConnectedServiceAccount? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_1815(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVectorView_ContactConnectedServiceAccount(it) }
    }
    operator fun set(index: UInt, value0: windows.applicationmodel.contacts.ContactConnectedServiceAccount?): Unit = memScoped {
        checkHresult(abiIVector_1_10_1816(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.applicationmodel.contacts.ContactConnectedServiceAccount?): Unit = memScoped {
        checkHresult(abiIVector_1_11_1817(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_1818(ptr, index))
        Unit
    }
    fun append(value0: windows.applicationmodel.contacts.ContactConnectedServiceAccount?): Unit = memScoped {
        checkHresult(abiIVector_1_13_1819(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_1820(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_1821(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c55fb80u, 0xa759u, 0x5faeu, 0xbc299907e0976048uL)
    }
}

private fun abiIContact2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_ContactDate: CValue<GUID> get() = guidOf(0x3135d944u, 0xd914u, 0x5a4fu, 0x843ea6d6cb69bcb1uL)

val IID_IVectorView_ContactDate: CValue<GUID> get() = guidOf(0x2743425du, 0xb197u, 0x598du, 0xbb8014fdf0eaa823uL)

class IVectorView_ContactDate(ptr: COpaquePointer) : ComVector<windows.applicationmodel.contacts.ContactDate?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.contacts.ContactDate? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_1803(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactDate(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1804(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2743425du, 0xb197u, 0x598du, 0xbb8014fdf0eaa823uL)
    }
}

class IVector_ContactDate(ptr: COpaquePointer) : ComVector<windows.applicationmodel.contacts.ContactDate?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.contacts.ContactDate? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_1813(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactDate(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_1814(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.contacts.IVectorView_ContactDate? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_1815(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVectorView_ContactDate(it) }
    }
    operator fun set(index: UInt, value0: windows.applicationmodel.contacts.ContactDate?): Unit = memScoped {
        checkHresult(abiIVector_1_10_1816(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.applicationmodel.contacts.ContactDate?): Unit = memScoped {
        checkHresult(abiIVector_1_11_1817(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_1818(ptr, index))
        Unit
    }
    fun append(value0: windows.applicationmodel.contacts.ContactDate?): Unit = memScoped {
        checkHresult(abiIVector_1_13_1819(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_1820(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_1821(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3135d944u, 0xd914u, 0x5a4fu, 0x843ea6d6cb69bcb1uL)
    }
}

private fun abiIContact2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_1803(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1804(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_1813(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_1814(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.contacts.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_1815(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_1816(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_1817(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_1818(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_1819(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_1820(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_1821(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiIContact2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_ContactJobInfo: CValue<GUID> get() = guidOf(0xea148f90u, 0xbb89u, 0x5604u, 0x9757ecd1e7ce5311uL)

val IID_IVectorView_ContactJobInfo: CValue<GUID> get() = guidOf(0xf1f1bdc5u, 0x7ffeu, 0x5254u, 0x89fcc01559020f9duL)

class IVectorView_ContactJobInfo(ptr: COpaquePointer) : ComVector<windows.applicationmodel.contacts.ContactJobInfo?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.contacts.ContactJobInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_1803(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactJobInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1804(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1f1bdc5u, 0x7ffeu, 0x5254u, 0x89fcc01559020f9duL)
    }
}

class IVector_ContactJobInfo(ptr: COpaquePointer) : ComVector<windows.applicationmodel.contacts.ContactJobInfo?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.contacts.ContactJobInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_1813(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactJobInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_1814(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.contacts.IVectorView_ContactJobInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_1815(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVectorView_ContactJobInfo(it) }
    }
    operator fun set(index: UInt, value0: windows.applicationmodel.contacts.ContactJobInfo?): Unit = memScoped {
        checkHresult(abiIVector_1_10_1816(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.applicationmodel.contacts.ContactJobInfo?): Unit = memScoped {
        checkHresult(abiIVector_1_11_1817(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_1818(ptr, index))
        Unit
    }
    fun append(value0: windows.applicationmodel.contacts.ContactJobInfo?): Unit = memScoped {
        checkHresult(abiIVector_1_13_1819(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_1820(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_1821(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea148f90u, 0xbb89u, 0x5604u, 0x9757ecd1e7ce5311uL)
    }
}

private fun abiIContact2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_ContactSignificantOther: CValue<GUID> get() = guidOf(0xcec34450u, 0x8143u, 0x56e3u, 0x933ad33051b74437uL)

val IID_IVectorView_ContactSignificantOther: CValue<GUID> get() = guidOf(0x33c5edf9u, 0xc1deu, 0x528bu, 0xaa48ceb6a1905cc0uL)

class IVectorView_ContactSignificantOther(ptr: COpaquePointer) : ComVector<windows.applicationmodel.contacts.ContactSignificantOther?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.contacts.ContactSignificantOther? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_1803(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactSignificantOther(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1804(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33c5edf9u, 0xc1deu, 0x528bu, 0xaa48ceb6a1905cc0uL)
    }
}

class IVector_ContactSignificantOther(ptr: COpaquePointer) : ComVector<windows.applicationmodel.contacts.ContactSignificantOther?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.contacts.ContactSignificantOther? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_1813(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactSignificantOther(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_1814(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.contacts.IVectorView_ContactSignificantOther? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_1815(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVectorView_ContactSignificantOther(it) }
    }
    operator fun set(index: UInt, value0: windows.applicationmodel.contacts.ContactSignificantOther?): Unit = memScoped {
        checkHresult(abiIVector_1_10_1816(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.applicationmodel.contacts.ContactSignificantOther?): Unit = memScoped {
        checkHresult(abiIVector_1_11_1817(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_1818(ptr, index))
        Unit
    }
    fun append(value0: windows.applicationmodel.contacts.ContactSignificantOther?): Unit = memScoped {
        checkHresult(abiIVector_1_13_1819(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_1820(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_1821(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcec34450u, 0x8143u, 0x56e3u, 0x933ad33051b74437uL)
    }
}

private fun abiIContact2_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_ContactWebsite: CValue<GUID> get() = guidOf(0x1931848eu, 0xe794u, 0x5775u, 0xb3934a4518d63b09uL)

val IID_IVectorView_ContactWebsite: CValue<GUID> get() = guidOf(0xf677e62fu, 0x39c5u, 0x57c0u, 0xb64226b143309871uL)

class IVectorView_ContactWebsite(ptr: COpaquePointer) : ComVector<windows.applicationmodel.contacts.ContactWebsite?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.contacts.ContactWebsite? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_1803(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactWebsite(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1804(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf677e62fu, 0x39c5u, 0x57c0u, 0xb64226b143309871uL)
    }
}

class IVector_ContactWebsite(ptr: COpaquePointer) : ComVector<windows.applicationmodel.contacts.ContactWebsite?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.contacts.ContactWebsite? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_1813(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactWebsite(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_1814(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.contacts.IVectorView_ContactWebsite? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_1815(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVectorView_ContactWebsite(it) }
    }
    operator fun set(index: UInt, value0: windows.applicationmodel.contacts.ContactWebsite?): Unit = memScoped {
        checkHresult(abiIVector_1_10_1816(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.applicationmodel.contacts.ContactWebsite?): Unit = memScoped {
        checkHresult(abiIVector_1_11_1817(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_1818(ptr, index))
        Unit
    }
    fun append(value0: windows.applicationmodel.contacts.ContactWebsite?): Unit = memScoped {
        checkHresult(abiIVector_1_13_1819(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_1820(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_1821(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1931848eu, 0xe794u, 0x5775u, 0xb3934a4518d63b09uL)
    }
}

private fun abiIContact2_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContact2_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactName_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactName_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactName_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactName_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactName_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactName_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactName_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactName_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactName_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactName_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactName_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactName_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactName_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactName_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactName_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactName_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContact3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContact3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContact3_8(self: COpaquePointer?, a0: Long): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIContact3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContact3_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContact3_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContact3_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContact3_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContact3_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContact3_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContact3_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContact3_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContact3_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContact3_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContact3_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContact3_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContact3_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContact3_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContact3_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContact3_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContact3_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContact3_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContact3_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Contact(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Contacts.Contact"))
    var name: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContact_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContact_7(ptr, h0))
        }
    var thumbnail: windows.storage.streams.IRandomAccessStreamReference?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContact_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
            checkHresult(abiIContact_9(ptr, q0))
        }
    val fields: windows.applicationmodel.contacts.IVector_IContactField? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContact_10(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVector_IContactField(it) }
    }
    var id: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContact2_6(query(this@Contact.ptr, guidOf(0xf312f365u, 0xbb77u, 0x4c94u, 0x802d8328cee40c08uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContact2_7(query(this@Contact.ptr, guidOf(0xf312f365u, 0xbb77u, 0x4c94u, 0x802d8328cee40c08uL)), h0))
        }
    var notes: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContact2_8(query(this@Contact.ptr, guidOf(0xf312f365u, 0xbb77u, 0x4c94u, 0x802d8328cee40c08uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContact2_9(query(this@Contact.ptr, guidOf(0xf312f365u, 0xbb77u, 0x4c94u, 0x802d8328cee40c08uL)), h0))
        }
    val phones: windows.applicationmodel.contacts.IVector_ContactPhone? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContact2_10(query(this@Contact.ptr, guidOf(0xf312f365u, 0xbb77u, 0x4c94u, 0x802d8328cee40c08uL)), out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVector_ContactPhone(it) }
    }
    val emails: windows.applicationmodel.contacts.IVector_ContactEmail? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContact2_11(query(this@Contact.ptr, guidOf(0xf312f365u, 0xbb77u, 0x4c94u, 0x802d8328cee40c08uL)), out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVector_ContactEmail(it) }
    }
    val addresses: windows.applicationmodel.contacts.IVector_ContactAddress? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContact2_12(query(this@Contact.ptr, guidOf(0xf312f365u, 0xbb77u, 0x4c94u, 0x802d8328cee40c08uL)), out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVector_ContactAddress(it) }
    }
    val connectedServiceAccounts: windows.applicationmodel.contacts.IVector_ContactConnectedServiceAccount? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContact2_13(query(this@Contact.ptr, guidOf(0xf312f365u, 0xbb77u, 0x4c94u, 0x802d8328cee40c08uL)), out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVector_ContactConnectedServiceAccount(it) }
    }
    val importantDates: windows.applicationmodel.contacts.IVector_ContactDate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContact2_14(query(this@Contact.ptr, guidOf(0xf312f365u, 0xbb77u, 0x4c94u, 0x802d8328cee40c08uL)), out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVector_ContactDate(it) }
    }
    val dataSuppliers: windows.applicationmodel.contacts.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContact2_15(query(this@Contact.ptr, guidOf(0xf312f365u, 0xbb77u, 0x4c94u, 0x802d8328cee40c08uL)), out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVector_String(it) }
    }
    val jobInfo: windows.applicationmodel.contacts.IVector_ContactJobInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContact2_16(query(this@Contact.ptr, guidOf(0xf312f365u, 0xbb77u, 0x4c94u, 0x802d8328cee40c08uL)), out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVector_ContactJobInfo(it) }
    }
    val significantOthers: windows.applicationmodel.contacts.IVector_ContactSignificantOther? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContact2_17(query(this@Contact.ptr, guidOf(0xf312f365u, 0xbb77u, 0x4c94u, 0x802d8328cee40c08uL)), out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVector_ContactSignificantOther(it) }
    }
    val websites: windows.applicationmodel.contacts.IVector_ContactWebsite? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContact2_18(query(this@Contact.ptr, guidOf(0xf312f365u, 0xbb77u, 0x4c94u, 0x802d8328cee40c08uL)), out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVector_ContactWebsite(it) }
    }
    val providerProperties: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContact2_19(query(this@Contact.ptr, guidOf(0xf312f365u, 0xbb77u, 0x4c94u, 0x802d8328cee40c08uL)), out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }
    var firstName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactName_6(query(this@Contact.ptr, guidOf(0xf404e97bu, 0x9034u, 0x453cu, 0x8ebf140a38c86f1duL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactName_7(query(this@Contact.ptr, guidOf(0xf404e97bu, 0x9034u, 0x453cu, 0x8ebf140a38c86f1duL)), h0))
        }
    var lastName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactName_8(query(this@Contact.ptr, guidOf(0xf404e97bu, 0x9034u, 0x453cu, 0x8ebf140a38c86f1duL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactName_9(query(this@Contact.ptr, guidOf(0xf404e97bu, 0x9034u, 0x453cu, 0x8ebf140a38c86f1duL)), h0))
        }
    var middleName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactName_10(query(this@Contact.ptr, guidOf(0xf404e97bu, 0x9034u, 0x453cu, 0x8ebf140a38c86f1duL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactName_11(query(this@Contact.ptr, guidOf(0xf404e97bu, 0x9034u, 0x453cu, 0x8ebf140a38c86f1duL)), h0))
        }
    var yomiGivenName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactName_12(query(this@Contact.ptr, guidOf(0xf404e97bu, 0x9034u, 0x453cu, 0x8ebf140a38c86f1duL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactName_13(query(this@Contact.ptr, guidOf(0xf404e97bu, 0x9034u, 0x453cu, 0x8ebf140a38c86f1duL)), h0))
        }
    var yomiFamilyName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactName_14(query(this@Contact.ptr, guidOf(0xf404e97bu, 0x9034u, 0x453cu, 0x8ebf140a38c86f1duL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactName_15(query(this@Contact.ptr, guidOf(0xf404e97bu, 0x9034u, 0x453cu, 0x8ebf140a38c86f1duL)), h0))
        }
    var honorificNameSuffix: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactName_16(query(this@Contact.ptr, guidOf(0xf404e97bu, 0x9034u, 0x453cu, 0x8ebf140a38c86f1duL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactName_17(query(this@Contact.ptr, guidOf(0xf404e97bu, 0x9034u, 0x453cu, 0x8ebf140a38c86f1duL)), h0))
        }
    var honorificNamePrefix: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactName_18(query(this@Contact.ptr, guidOf(0xf404e97bu, 0x9034u, 0x453cu, 0x8ebf140a38c86f1duL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactName_19(query(this@Contact.ptr, guidOf(0xf404e97bu, 0x9034u, 0x453cu, 0x8ebf140a38c86f1duL)), h0))
        }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactName_20(query(this@Contact.ptr, guidOf(0xf404e97bu, 0x9034u, 0x453cu, 0x8ebf140a38c86f1duL)), out.ptr))
        takeHstring(out.value)
    }
    val yomiDisplayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactName_21(query(this@Contact.ptr, guidOf(0xf404e97bu, 0x9034u, 0x453cu, 0x8ebf140a38c86f1duL)), out.ptr))
        takeHstring(out.value)
    }
    val contactListId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContact3_6(query(this@Contact.ptr, guidOf(0x48201e67u, 0xe08eu, 0x42a4u, 0xb56141d08ca9575duL)), out.ptr))
        takeHstring(out.value)
    }
    var displayPictureUserUpdateTime: windows.foundation.DateTime
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIContact3_7(query(this@Contact.ptr, guidOf(0x48201e67u, 0xe08eu, 0x42a4u, 0xb56141d08ca9575duL)), out))
        windows.foundation.DateTime.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIContact3_8(query(this@Contact.ptr, guidOf(0x48201e67u, 0xe08eu, 0x42a4u, 0xb56141d08ca9575duL)), byValue(s0, 8L)))
        }
    val isMe: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIContact3_9(query(this@Contact.ptr, guidOf(0x48201e67u, 0xe08eu, 0x42a4u, 0xb56141d08ca9575duL)), out.ptr))
        out.value.toInt() != 0
    }
    val aggregateId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContact3_10(query(this@Contact.ptr, guidOf(0x48201e67u, 0xe08eu, 0x42a4u, 0xb56141d08ca9575duL)), out.ptr))
        takeHstring(out.value)
    }
    var remoteId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContact3_11(query(this@Contact.ptr, guidOf(0x48201e67u, 0xe08eu, 0x42a4u, 0xb56141d08ca9575duL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContact3_12(query(this@Contact.ptr, guidOf(0x48201e67u, 0xe08eu, 0x42a4u, 0xb56141d08ca9575duL)), h0))
        }
    var ringToneToken: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContact3_13(query(this@Contact.ptr, guidOf(0x48201e67u, 0xe08eu, 0x42a4u, 0xb56141d08ca9575duL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContact3_14(query(this@Contact.ptr, guidOf(0x48201e67u, 0xe08eu, 0x42a4u, 0xb56141d08ca9575duL)), h0))
        }
    val isDisplayPictureManuallySet: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIContact3_15(query(this@Contact.ptr, guidOf(0x48201e67u, 0xe08eu, 0x42a4u, 0xb56141d08ca9575duL)), out.ptr))
        out.value.toInt() != 0
    }
    val largeDisplayPicture: windows.storage.streams.IRandomAccessStreamReference? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContact3_16(query(this@Contact.ptr, guidOf(0x48201e67u, 0xe08eu, 0x42a4u, 0xb56141d08ca9575duL)), out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
    val smallDisplayPicture: windows.storage.streams.IRandomAccessStreamReference? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContact3_17(query(this@Contact.ptr, guidOf(0x48201e67u, 0xe08eu, 0x42a4u, 0xb56141d08ca9575duL)), out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
    var sourceDisplayPicture: windows.storage.streams.IRandomAccessStreamReference?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContact3_18(query(this@Contact.ptr, guidOf(0x48201e67u, 0xe08eu, 0x42a4u, 0xb56141d08ca9575duL)), out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
            checkHresult(abiIContact3_19(query(this@Contact.ptr, guidOf(0x48201e67u, 0xe08eu, 0x42a4u, 0xb56141d08ca9575duL)), q0))
        }
    var textToneToken: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContact3_20(query(this@Contact.ptr, guidOf(0x48201e67u, 0xe08eu, 0x42a4u, 0xb56141d08ca9575duL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContact3_21(query(this@Contact.ptr, guidOf(0x48201e67u, 0xe08eu, 0x42a4u, 0xb56141d08ca9575duL)), h0))
        }
    val isAggregate: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIContact3_22(query(this@Contact.ptr, guidOf(0x48201e67u, 0xe08eu, 0x42a4u, 0xb56141d08ca9575duL)), out.ptr))
        out.value.toInt() != 0
    }
    val fullName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContact3_23(query(this@Contact.ptr, guidOf(0x48201e67u, 0xe08eu, 0x42a4u, 0xb56141d08ca9575duL)), out.ptr))
        takeHstring(out.value)
    }
    var displayNameOverride: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContact3_24(query(this@Contact.ptr, guidOf(0x48201e67u, 0xe08eu, 0x42a4u, 0xb56141d08ca9575duL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContact3_25(query(this@Contact.ptr, guidOf(0x48201e67u, 0xe08eu, 0x42a4u, 0xb56141d08ca9575duL)), h0))
        }
    var nickname: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContact3_26(query(this@Contact.ptr, guidOf(0x48201e67u, 0xe08eu, 0x42a4u, 0xb56141d08ca9575duL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContact3_27(query(this@Contact.ptr, guidOf(0x48201e67u, 0xe08eu, 0x42a4u, 0xb56141d08ca9575duL)), h0))
        }
    val sortName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContact3_28(query(this@Contact.ptr, guidOf(0x48201e67u, 0xe08eu, 0x42a4u, 0xb56141d08ca9575duL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec0072f3u, 0x2118u, 0x4049u, 0x9ebc17f0ab692b64uL)
    }
}

private fun abiIContactAddress_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAddress_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAddress_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAddress_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAddress_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAddress_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAddress_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAddress_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAddress_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAddress_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAddress_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAddress_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIContactAddress_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAddress_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactAddress(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Contacts.ContactAddress"))
    var streetAddress: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactAddress_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactAddress_7(ptr, h0))
        }
    var locality: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactAddress_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactAddress_9(ptr, h0))
        }
    var region: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactAddress_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactAddress_11(ptr, h0))
        }
    var country: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactAddress_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactAddress_13(ptr, h0))
        }
    var postalCode: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactAddress_14(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactAddress_15(ptr, h0))
        }
    var kind: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContactAddress_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIContactAddress_17(ptr, value))
        }
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactAddress_18(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactAddress_19(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9739d39au, 0x42ceu, 0x4872u, 0x8d703063aa584b70uL)
    }
}

object ContactAddressKind {
    const val Home: Int = 0
    const val Work: Int = 1
    const val Other: Int = 2
}

private fun abiIContactAnnotation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAnnotation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAnnotation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAnnotation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAnnotation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAnnotation_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAnnotation_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAnnotation_13(self: COpaquePointer?, a0: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIContactAnnotation_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAnnotation_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAnnotation2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAnnotation2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactAnnotation(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Contacts.ContactAnnotation"))
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactAnnotation_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val annotationListId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactAnnotation_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    var contactId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactAnnotation_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactAnnotation_9(ptr, h0))
        }
    var remoteId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactAnnotation_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactAnnotation_11(ptr, h0))
        }
    var supportedOperations: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIContactAnnotation_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIContactAnnotation_13(ptr, value))
        }
    val isDisabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIContactAnnotation_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val providerProperties: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactAnnotation_15(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }
    var contactListId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactAnnotation2_6(query(this@ContactAnnotation.ptr, guidOf(0xb691ecf3u, 0x4ab7u, 0x4a1fu, 0x99410c9cf3171b75uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactAnnotation2_7(query(this@ContactAnnotation.ptr, guidOf(0xb691ecf3u, 0x4ab7u, 0x4a1fu, 0x99410c9cf3171b75uL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x821fc2efu, 0x7d41u, 0x44a2u, 0x84c360a281dd7b86uL)
    }
}

private fun abiIContactAnnotationList_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAnnotationList_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAnnotationList_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAnnotationList_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAnnotationList_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_ContactAnnotation: CValue<GUID> get() = guidOf(0x61ea54c3u, 0xd629u, 0x5b5eu, 0xb581630504b51702uL)

private fun abiIContactAnnotationList_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_IVectorView_ContactAnnotation: CValue<GUID> get() = guidOf(0x8ebd10f1u, 0xc10bu, 0x50a4u, 0xa7e5b1ae2c32bab7uL)

private fun abiIContactAnnotationList_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IVectorView_ContactAnnotation(ptr: COpaquePointer) : ComVector<windows.applicationmodel.contacts.ContactAnnotation?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.contacts.ContactAnnotation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_1803(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactAnnotation(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1804(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb79bca82u, 0x9ddbu, 0x51dfu, 0x94ec2f339cd906e9uL)
    }
}

private fun abiIContactAnnotationList_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAnnotationList_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ContactAnnotationList(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactAnnotationList_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val providerPackageFamilyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactAnnotationList_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val userDataAccountId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactAnnotationList_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun deleteAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactAnnotationList_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun trySaveAnnotationAsync(annotation: windows.applicationmodel.contacts.ContactAnnotation?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactAnnotationList_10(ptr, annotation?.ptr, out.ptr))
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
    suspend fun getAnnotationAsync(annotationId: String): windows.applicationmodel.contacts.ContactAnnotation? {
        val operation = memScoped {
            val h0 = hstringOf(annotationId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactAnnotationList_11(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x23c8c9edu, 0x8920u, 0x5d9eu, 0xb052c35e31fc2343uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.ContactAnnotation(it) }
            }
        }
    }
    suspend fun findAnnotationsByRemoteIdAsync(remoteId: String): windows.applicationmodel.contacts.IVectorView_ContactAnnotation? {
        val operation = memScoped {
            val h0 = hstringOf(remoteId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactAnnotationList_12(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x92707d1cu, 0x79b1u, 0x5200u, 0x811a43541ad1eafauL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.IVectorView_ContactAnnotation(it) }
            }
        }
    }
    suspend fun findAnnotationsAsync(): windows.applicationmodel.contacts.IVectorView_ContactAnnotation? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactAnnotationList_13(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x92707d1cu, 0x79b1u, 0x5200u, 0x811a43541ad1eafauL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.IVectorView_ContactAnnotation(it) }
            }
        }
    }
    suspend fun deleteAnnotationAsync(annotation: windows.applicationmodel.contacts.ContactAnnotation?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactAnnotationList_14(ptr, annotation?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92a486aau, 0x5c88u, 0x45b9u, 0xaad0461888e68d8auL)
    }
}

object ContactAnnotationOperations {
    const val None: Int = 0
    const val ContactProfile: Int = 1
    const val Message: Int = 2
    const val AudioCall: Int = 4
    const val VideoCall: Int = 8
    const val SocialFeeds: Int = 16
    const val Share: Int = 32
    const val Activity: Int = 64
}

val IID_IAsyncOperation_IVectorView_String: CValue<GUID> get() = guidOf(0x2f92b529u, 0x119bu, 0x575au, 0xa4193904b4e41af2uL)

private fun abiIContactAnnotationStore_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactAnnotationStore_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactAnnotationStore_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactAnnotationStore_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_ContactAnnotationList: CValue<GUID> get() = guidOf(0x3a0a5967u, 0xc17cu, 0x579fu, 0xba05cc56e0a1d091uL)

private fun abiIContactAnnotationStore_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAnnotationStore_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactAnnotationStore_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_IVectorView_ContactAnnotationList: CValue<GUID> get() = guidOf(0xa549e2bfu, 0x9e24u, 0x5352u, 0x923dff184f96acbbuL)

private fun abiIContactAnnotationStore_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_ContactAnnotationList(ptr: COpaquePointer) : ComVector<windows.applicationmodel.contacts.ContactAnnotationList?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.contacts.ContactAnnotationList? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_1803(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactAnnotationList(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1804(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3bf71d9du, 0x2037u, 0x5e08u, 0xa7e1b937cf74bbd9uL)
    }
}

private fun abiIContactAnnotationStore2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ContactAnnotationStore(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun findContactIdsByEmailAsync(emailAddress: String): windows.applicationmodel.contacts.IVectorView_String? {
        val operation = memScoped {
            val h0 = hstringOf(emailAddress)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactAnnotationStore_6(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7c7899beu, 0x5f2eu, 0x5bf3u, 0xade5ad98b772c7cduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.IVectorView_String(it) }
            }
        }
    }
    suspend fun findContactIdsByPhoneNumberAsync(phoneNumber: String): windows.applicationmodel.contacts.IVectorView_String? {
        val operation = memScoped {
            val h0 = hstringOf(phoneNumber)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactAnnotationStore_7(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7c7899beu, 0x5f2eu, 0x5bf3u, 0xade5ad98b772c7cduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.IVectorView_String(it) }
            }
        }
    }
    suspend fun findAnnotationsForContactAsync(contact: windows.applicationmodel.contacts.Contact?): windows.applicationmodel.contacts.IVectorView_ContactAnnotation? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactAnnotationStore_8(ptr, contact?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x92707d1cu, 0x79b1u, 0x5200u, 0x811a43541ad1eafauL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.IVectorView_ContactAnnotation(it) }
            }
        }
    }
    suspend fun disableAnnotationAsync(annotation: windows.applicationmodel.contacts.ContactAnnotation?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactAnnotationStore_9(ptr, annotation?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun createAnnotationListAsync(): windows.applicationmodel.contacts.ContactAnnotationList? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactAnnotationStore_10(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb2478ee7u, 0xdc89u, 0x5b7du, 0xb4a3b3be2952209fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.ContactAnnotationList(it) }
            }
        }
    }
    suspend fun createAnnotationListAsync(userDataAccountId: String): windows.applicationmodel.contacts.ContactAnnotationList? {
        val operation = memScoped {
            val h0 = hstringOf(userDataAccountId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactAnnotationStore_11(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb2478ee7u, 0xdc89u, 0x5b7du, 0xb4a3b3be2952209fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.ContactAnnotationList(it) }
            }
        }
    }
    suspend fun getAnnotationListAsync(annotationListId: String): windows.applicationmodel.contacts.ContactAnnotationList? {
        val operation = memScoped {
            val h0 = hstringOf(annotationListId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactAnnotationStore_12(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb2478ee7u, 0xdc89u, 0x5b7du, 0xb4a3b3be2952209fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.ContactAnnotationList(it) }
            }
        }
    }
    suspend fun findAnnotationListsAsync(): windows.applicationmodel.contacts.IVectorView_ContactAnnotationList? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactAnnotationStore_13(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xdd802265u, 0xec6fu, 0x5573u, 0xa09e02b1f18a8a51uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.IVectorView_ContactAnnotationList(it) }
            }
        }
    }
    suspend fun findAnnotationsForContactListAsync(contactListId: String): windows.applicationmodel.contacts.IVectorView_ContactAnnotation? {
        val operation = memScoped {
            val h0 = hstringOf(contactListId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactAnnotationStore2_6(query(this@ContactAnnotationStore.ptr, guidOf(0x7ede23fdu, 0x61e7u, 0x4967u, 0x8ec5bdf280a24063uL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x92707d1cu, 0x79b1u, 0x5200u, 0x811a43541ad1eafauL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.IVectorView_ContactAnnotation(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23acf4aau, 0x7a77u, 0x457du, 0x8203987f4b31af09uL)
    }
}

object ContactAnnotationStoreAccessType {
    const val AppAnnotationsReadWrite: Int = 0
    const val AllAnnotationsReadWrite: Int = 1
}

val IID_IVectorView_Contact: CValue<GUID> get() = guidOf(0x9bca75b8u, 0xb0fau, 0x5761u, 0xb959381927a5f9d0uL)

private fun abiIContactBatch_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactBatch_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactBatch(ptr: COpaquePointer) : Inspectable(ptr) {
    val contacts: windows.applicationmodel.contacts.IVectorView_Contact? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactBatch_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVectorView_Contact(it) }
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContactBatch_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x35d1972du, 0xbfceu, 0x46bbu, 0x93f8a5b06ec5e201uL)
    }
}

object ContactBatchStatus {
    const val Success: Int = 0
    const val ServerSearchSyncManagerError: Int = 1
    const val ServerSearchUnknownError: Int = 2
}

private fun abiIContactCardDelayedDataLoader_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_1923(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class ContactCardDelayedDataLoader(ptr: COpaquePointer) : Inspectable(ptr) {
    fun setData(contact: windows.applicationmodel.contacts.Contact?): Unit = memScoped {
        checkHresult(abiIContactCardDelayedDataLoader_6(ptr, contact?.ptr))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_1923(query(this@ContactCardDelayedDataLoader.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb60af902u, 0x1546u, 0x434du, 0x869c6e3520760ef3uL)
    }
}

object ContactCardHeaderKind {
    const val Default: Int = 0
    const val Basic: Int = 1
    const val Enterprise: Int = 2
}

private fun abiIContactCardOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactCardOptions_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIContactCardOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactCardOptions_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIContactCardOptions2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactCardOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Contacts.ContactCardOptions"))
    var headerKind: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContactCardOptions_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIContactCardOptions_7(ptr, value))
        }
    var initialTabKind: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContactCardOptions_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIContactCardOptions_9(ptr, value))
        }
    val serverSearchContactListIds: windows.applicationmodel.contacts.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactCardOptions2_6(query(this@ContactCardOptions.ptr, guidOf(0x8f271ba0u, 0xd74bu, 0x4cc6u, 0x9f531b0eb5d1273cuL)), out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVector_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c0a4f7eu, 0x6ab6u, 0x4f3fu, 0xbe72817236eeea5buL)
    }
}

object ContactCardTabKind {
    const val Default: Int = 0
    const val Email: Int = 1
    const val Messaging: Int = 2
    const val Phone: Int = 3
    const val Video: Int = 4
    const val OrganizationalHierarchy: Int = 5
}

private fun abiIContactChange_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactChange_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactChange(ptr: COpaquePointer) : Inspectable(ptr) {
    val changeType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContactChange_6(ptr, out.ptr))
        out.value
    }
    val contact: windows.applicationmodel.contacts.Contact? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactChange_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.Contact(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x951d4b10u, 0x6a59u, 0x4720u, 0xa4e1363d98c135d5uL)
    }
}

private fun abiIContactChangeReader_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIContactChangeReader_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_ContactChange: CValue<GUID> get() = guidOf(0x48db578eu, 0x9eabu, 0x5e97u, 0x82ee0fd07996c666uL)

private fun abiIContactChangeReader_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_ContactChange(ptr: COpaquePointer) : ComVector<windows.applicationmodel.contacts.ContactChange?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.contacts.ContactChange? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_1803(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactChange(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1804(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe97bb481u, 0xb86du, 0x504fu, 0xb30944c9b098e92duL)
    }
}

class ContactChangeReader(ptr: COpaquePointer) : Inspectable(ptr) {
    fun acceptChanges(): Unit = memScoped {
        checkHresult(abiIContactChangeReader_6(ptr))
        Unit
    }
    fun acceptChangesThrough(lastChangeToAccept: windows.applicationmodel.contacts.ContactChange?): Unit = memScoped {
        checkHresult(abiIContactChangeReader_7(ptr, lastChangeToAccept?.ptr))
        Unit
    }
    suspend fun readBatchAsync(): windows.applicationmodel.contacts.IVectorView_ContactChange? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactChangeReader_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x280a5e6fu, 0x8fd2u, 0x5659u, 0xa7cc7efa11bbce46uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.IVectorView_ContactChange(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x217319fau, 0x2d0cu, 0x42e0u, 0xa9da3ecd56a78a47uL)
    }
}

private fun abiIContactChangeTracker_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIContactChangeTracker_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactChangeTracker_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIContactChangeTracker2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactChangeTracker(ptr: COpaquePointer) : Inspectable(ptr) {
    fun enable(): Unit = memScoped {
        checkHresult(abiIContactChangeTracker_6(ptr))
        Unit
    }
    fun getChangeReader(): windows.applicationmodel.contacts.ContactChangeReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactChangeTracker_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactChangeReader(it) }
    }
    fun reset(): Unit = memScoped {
        checkHresult(abiIContactChangeTracker_8(ptr))
        Unit
    }
    val isTracking: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIContactChangeTracker2_6(query(this@ContactChangeTracker.ptr, guidOf(0x7f8ad0fcu, 0x9321u, 0x4d18u, 0x9c09d708c63fcd31uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6e992952u, 0x309bu, 0x404du, 0x9712b37bd30278aauL)
    }
}

object ContactChangeType {
    const val Created: Int = 0
    const val Modified: Int = 1
    const val Deleted: Int = 2
    const val ChangeTrackingLost: Int = 3
}

private fun abiIContactChangedDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class ContactChangedDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiIContactChangedDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc5143ae8u, 0x1b03u, 0x46f8u, 0xb694a523e83cfcb6uL)
    }
}

private fun abiIContactChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDeferral(): windows.applicationmodel.contacts.ContactChangedDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactChangedDeferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x525e7fd1u, 0x73f3u, 0x4b7du, 0xa918580be4366121uL)
    }
}

private fun abiIContactConnectedServiceAccount_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactConnectedServiceAccount_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactConnectedServiceAccount_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactConnectedServiceAccount_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactConnectedServiceAccount(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Contacts.ContactConnectedServiceAccount"))
    var id: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactConnectedServiceAccount_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactConnectedServiceAccount_7(ptr, h0))
        }
    var serviceName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactConnectedServiceAccount_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactConnectedServiceAccount_9(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6f83553u, 0xaa27u, 0x4731u, 0x8e4a3dec5ce9eec9uL)
    }
}

val IID_IReference_UInt32: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)

private fun abiIReference_1_6_1944(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_UInt32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIReference_1_6_1944(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)
    }
}

private fun abiIContactDate_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactDate_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactDate_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactDate_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Int32: CValue<GUID> get() = guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)

class IReference_Int32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIReference_1_6_1944(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)
    }
}

private fun abiIContactDate_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactDate_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactDate_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactDate_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIContactDate_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactDate_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactDate(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Contacts.ContactDate"))
    var day: windows.applicationmodel.contacts.IReference_UInt32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactDate_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IReference_UInt32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)) }
            checkHresult(abiIContactDate_7(ptr, q0))
        }
    var month: windows.applicationmodel.contacts.IReference_UInt32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactDate_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IReference_UInt32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)) }
            checkHresult(abiIContactDate_9(ptr, q0))
        }
    var year: windows.applicationmodel.contacts.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactDate_10(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIContactDate_11(ptr, q0))
        }
    var kind: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContactDate_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIContactDate_13(ptr, value))
        }
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactDate_14(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactDate_15(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfe98ae66u, 0xb205u, 0x4934u, 0x91740ff2b0565707uL)
    }
}

object ContactDateKind {
    const val Birthday: Int = 0
    const val Anniversary: Int = 1
    const val Other: Int = 2
}

private fun abiIContactEmail_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactEmail_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactEmail_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactEmail_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIContactEmail_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactEmail_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactEmail(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Contacts.ContactEmail"))
    var address: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactEmail_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactEmail_7(ptr, h0))
        }
    var kind: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContactEmail_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIContactEmail_9(ptr, value))
        }
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactEmail_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactEmail_11(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x90a219a9u, 0xe3d3u, 0x4d63u, 0x993b05b9a5393abfuL)
    }
}

object ContactEmailKind {
    const val Personal: Int = 0
    const val Work: Int = 1
    const val Other: Int = 2
}

private fun abiIContactField_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactField_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactField_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactField_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactFieldFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIContactFieldFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiIContactFieldFactory_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: Int, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3, address(a4))

class ContactField(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(value0: String, type: Int) : this(newContactField0(value0, type))
    constructor(value0: String, type: Int, category: Int) : this(newContactField1(value0, type, category))
    constructor(name: String, value0: String, type: Int, category: Int) : this(newContactField2(name, value0, type, category))
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContactField_6(ptr, out.ptr))
        out.value
    }
    val category: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContactField_7(ptr, out.ptr))
        out.value
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactField_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val value: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactField_9(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb176486au, 0xd293u, 0x492cu, 0xa058db575b3e3c0fuL)
    }
}

private fun newContactField0(value0: String, type: Int): COpaquePointer = memScoped {
    val h0 = hstringOf(value0)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIContactFieldFactory_6(factory("Windows.ApplicationModel.Contacts.ContactField", guidOf(0x85e2913fu, 0xe4au, 0x4a3eu, 0x8994406ae7ed646euL)), h0, type, out.ptr))
    out.value!!
}

private fun newContactField1(value0: String, type: Int, category: Int): COpaquePointer = memScoped {
    val h0 = hstringOf(value0)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIContactFieldFactory_7(factory("Windows.ApplicationModel.Contacts.ContactField", guidOf(0x85e2913fu, 0xe4au, 0x4a3eu, 0x8994406ae7ed646euL)), h0, type, category, out.ptr))
    out.value!!
}

private fun newContactField2(name: String, value0: String, type: Int, category: Int): COpaquePointer = memScoped {
    val h0 = hstringOf(name)
    val h1 = hstringOf(value0)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIContactFieldFactory_8(factory("Windows.ApplicationModel.Contacts.ContactField", guidOf(0x85e2913fu, 0xe4au, 0x4a3eu, 0x8994406ae7ed646euL)), h0, h1, type, category, out.ptr))
    out.value!!
}

object ContactFieldCategory {
    const val None: Int = 0
    const val Home: Int = 1
    const val Work: Int = 2
    const val Mobile: Int = 3
    const val Other: Int = 4
}

private fun abiIContactLocationFieldFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactLocationFieldFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIContactLocationFieldFactory_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3), address(a4), address(a5), address(a6), address(a7))

private fun abiIContactInstantMessageFieldFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactInstantMessageFieldFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIContactInstantMessageFieldFactory_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3), address(a4), address(a5))

class ContactFieldFactory(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Contacts.ContactFieldFactory"))
    fun createField(value0: String, type: Int): windows.applicationmodel.contacts.ContactField? = memScoped {
        val h0 = hstringOf(value0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactFieldFactory_6(ptr, h0, type, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactField(it) }
    }
    fun createField(value0: String, type: Int, category: Int): windows.applicationmodel.contacts.ContactField? = memScoped {
        val h0 = hstringOf(value0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactFieldFactory_7(ptr, h0, type, category, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactField(it) }
    }
    fun createField(name: String, value0: String, type: Int, category: Int): windows.applicationmodel.contacts.ContactField? = memScoped {
        val h0 = hstringOf(name)
        val h1 = hstringOf(value0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactFieldFactory_8(ptr, h0, h1, type, category, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactField(it) }
    }
    fun createLocation(unstructuredAddress: String): windows.applicationmodel.contacts.ContactLocationField? = memScoped {
        val h0 = hstringOf(unstructuredAddress)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactLocationFieldFactory_6(query(this@ContactFieldFactory.ptr, guidOf(0xf79932d7u, 0x2fdfu, 0x43feu, 0x8f1841897390bcfeuL)), h0, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactLocationField(it) }
    }
    fun createLocation(unstructuredAddress: String, category: Int): windows.applicationmodel.contacts.ContactLocationField? = memScoped {
        val h0 = hstringOf(unstructuredAddress)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactLocationFieldFactory_7(query(this@ContactFieldFactory.ptr, guidOf(0xf79932d7u, 0x2fdfu, 0x43feu, 0x8f1841897390bcfeuL)), h0, category, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactLocationField(it) }
    }
    fun createLocation(unstructuredAddress: String, category: Int, street: String, city: String, region: String, country: String, postalCode: String): windows.applicationmodel.contacts.ContactLocationField? = memScoped {
        val h0 = hstringOf(unstructuredAddress)
        val h2 = hstringOf(street)
        val h3 = hstringOf(city)
        val h4 = hstringOf(region)
        val h5 = hstringOf(country)
        val h6 = hstringOf(postalCode)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactLocationFieldFactory_8(query(this@ContactFieldFactory.ptr, guidOf(0xf79932d7u, 0x2fdfu, 0x43feu, 0x8f1841897390bcfeuL)), h0, category, h2, h3, h4, h5, h6, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactLocationField(it) }
    }
    fun createInstantMessage(userName: String): windows.applicationmodel.contacts.ContactInstantMessageField? = memScoped {
        val h0 = hstringOf(userName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactInstantMessageFieldFactory_6(query(this@ContactFieldFactory.ptr, guidOf(0xba0b6794u, 0x91a3u, 0x4bb2u, 0xb1b969a5dff0ba09uL)), h0, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactInstantMessageField(it) }
    }
    fun createInstantMessage(userName: String, category: Int): windows.applicationmodel.contacts.ContactInstantMessageField? = memScoped {
        val h0 = hstringOf(userName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactInstantMessageFieldFactory_7(query(this@ContactFieldFactory.ptr, guidOf(0xba0b6794u, 0x91a3u, 0x4bb2u, 0xb1b969a5dff0ba09uL)), h0, category, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactInstantMessageField(it) }
    }
    fun createInstantMessage(userName: String, category: Int, service: String, displayText: String, verb: windows.foundation.Uri?): windows.applicationmodel.contacts.ContactInstantMessageField? = memScoped {
        val h0 = hstringOf(userName)
        val h2 = hstringOf(service)
        val h3 = hstringOf(displayText)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactInstantMessageFieldFactory_8(query(this@ContactFieldFactory.ptr, guidOf(0xba0b6794u, 0x91a3u, 0x4bb2u, 0xb1b969a5dff0ba09uL)), h0, category, h2, h3, verb?.ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactInstantMessageField(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85e2913fu, 0xe4au, 0x4a3eu, 0x8994406ae7ed646euL)
    }
}

object ContactFieldType {
    const val Email: Int = 0
    const val PhoneNumber: Int = 1
    const val Location: Int = 2
    const val InstantMessage: Int = 3
    const val Custom: Int = 4
    const val ConnectedServiceAccount: Int = 5
    const val ImportantDate: Int = 6
    const val Address: Int = 7
    const val SignificantOther: Int = 8
    const val Notes: Int = 9
    const val Website: Int = 10
    const val JobInfo: Int = 11
}

class ContactGroup(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59bdeb01u, 0x9e9au, 0x475du, 0xbfe5a37b806d852cuL)
    }
}

private fun abiIContactInformation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IRandomAccessStreamWithContentType: CValue<GUID> get() = guidOf(0xc4a57c5eu, 0x32b0u, 0x55b3u, 0xad13ce1c23041ed6uL)

private fun abiIContactInformation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_ContactField: CValue<GUID> get() = guidOf(0x9c1b3046u, 0xf16au, 0x57d7u, 0x87a7eaa2e880d9a9uL)

class IVectorView_ContactField(ptr: COpaquePointer) : ComVector<windows.applicationmodel.contacts.ContactField?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.contacts.ContactField? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_1803(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactField(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1804(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c1b3046u, 0xf16au, 0x57d7u, 0x87a7eaa2e880d9a9uL)
    }
}

private fun abiIContactInformation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactInformation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_ContactLocationField: CValue<GUID> get() = guidOf(0x1febf4cau, 0x48ddu, 0x5fafu, 0xa2d374770d8aa330uL)

class IVectorView_ContactLocationField(ptr: COpaquePointer) : ComVector<windows.applicationmodel.contacts.ContactLocationField?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.contacts.ContactLocationField? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_1803(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactLocationField(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1804(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1febf4cau, 0x48ddu, 0x5fafu, 0xa2d374770d8aa330uL)
    }
}

private fun abiIContactInformation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_ContactInstantMessageField: CValue<GUID> get() = guidOf(0xb65efa04u, 0xcda8u, 0x597au, 0x8abba6e1fe34c00fuL)

class IVectorView_ContactInstantMessageField(ptr: COpaquePointer) : ComVector<windows.applicationmodel.contacts.ContactInstantMessageField?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.contacts.ContactInstantMessageField? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_1803(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactInstantMessageField(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1804(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb65efa04u, 0xcda8u, 0x597au, 0x8abba6e1fe34c00fuL)
    }
}

private fun abiIContactInformation_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactInformation_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactInformation_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ContactInformation(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactInformation_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun getThumbnailAsync(): windows.storage.streams.IRandomAccessStreamWithContentType? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactInformation_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x3dddecf4u, 0x1d39u, 0x58e8u, 0x83b1dbed541c7f35uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IRandomAccessStreamWithContentType(it) }
            }
        }
    }
    val emails: windows.applicationmodel.contacts.IVectorView_ContactField? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactInformation_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVectorView_ContactField(it) }
    }
    val phoneNumbers: windows.applicationmodel.contacts.IVectorView_ContactField? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactInformation_9(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVectorView_ContactField(it) }
    }
    val locations: windows.applicationmodel.contacts.IVectorView_ContactLocationField? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactInformation_10(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVectorView_ContactLocationField(it) }
    }
    val instantMessages: windows.applicationmodel.contacts.IVectorView_ContactInstantMessageField? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactInformation_11(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVectorView_ContactInstantMessageField(it) }
    }
    val customFields: windows.applicationmodel.contacts.IVectorView_ContactField? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactInformation_12(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVectorView_ContactField(it) }
    }
    fun queryCustomFields(customName: String): windows.applicationmodel.contacts.IVectorView_ContactField? = memScoped {
        val h0 = hstringOf(customName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactInformation_13(ptr, h0, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVectorView_ContactField(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x275eb6d4u, 0x6a2eu, 0x4278u, 0xa914e460d5f088f6uL)
    }
}

private fun abiIContactInstantMessageField_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactInstantMessageField_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactInstantMessageField_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactInstantMessageField_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactInstantMessageField(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(userName: String) : this(newContactInstantMessageField0(userName))
    constructor(userName: String, category: Int) : this(newContactInstantMessageField1(userName, category))
    constructor(userName: String, category: Int, service: String, displayText: String, verb: windows.foundation.Uri?) : this(newContactInstantMessageField2(userName, category, service, displayText, verb))
    val userName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactInstantMessageField_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val service: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactInstantMessageField_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayText: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactInstantMessageField_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val launchUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactInstantMessageField_9(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContactField_6(query(this@ContactInstantMessageField.ptr, guidOf(0xb176486au, 0xd293u, 0x492cu, 0xa058db575b3e3c0fuL)), out.ptr))
        out.value
    }
    val category: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContactField_7(query(this@ContactInstantMessageField.ptr, guidOf(0xb176486au, 0xd293u, 0x492cu, 0xa058db575b3e3c0fuL)), out.ptr))
        out.value
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactField_8(query(this@ContactInstantMessageField.ptr, guidOf(0xb176486au, 0xd293u, 0x492cu, 0xa058db575b3e3c0fuL)), out.ptr))
        takeHstring(out.value)
    }
    val value: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactField_9(query(this@ContactInstantMessageField.ptr, guidOf(0xb176486au, 0xd293u, 0x492cu, 0xa058db575b3e3c0fuL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcce33b37u, 0xd85u, 0x41fau, 0xb43dda599c3eb009uL)
    }
}

private fun newContactInstantMessageField0(userName: String): COpaquePointer = memScoped {
    val h0 = hstringOf(userName)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIContactInstantMessageFieldFactory_6(factory("Windows.ApplicationModel.Contacts.ContactInstantMessageField", guidOf(0xba0b6794u, 0x91a3u, 0x4bb2u, 0xb1b969a5dff0ba09uL)), h0, out.ptr))
    out.value!!
}

private fun newContactInstantMessageField1(userName: String, category: Int): COpaquePointer = memScoped {
    val h0 = hstringOf(userName)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIContactInstantMessageFieldFactory_7(factory("Windows.ApplicationModel.Contacts.ContactInstantMessageField", guidOf(0xba0b6794u, 0x91a3u, 0x4bb2u, 0xb1b969a5dff0ba09uL)), h0, category, out.ptr))
    out.value!!
}

private fun newContactInstantMessageField2(userName: String, category: Int, service: String, displayText: String, verb: windows.foundation.Uri?): COpaquePointer = memScoped {
    val h0 = hstringOf(userName)
    val h2 = hstringOf(service)
    val h3 = hstringOf(displayText)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIContactInstantMessageFieldFactory_8(factory("Windows.ApplicationModel.Contacts.ContactInstantMessageField", guidOf(0xba0b6794u, 0x91a3u, 0x4bb2u, 0xb1b969a5dff0ba09uL)), h0, category, h2, h3, verb?.ptr, out.ptr))
    out.value!!
}

private fun abiIContactJobInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactJobInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactJobInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactJobInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactJobInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactJobInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactJobInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactJobInfo_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactJobInfo_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactJobInfo_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactJobInfo_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactJobInfo_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactJobInfo_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactJobInfo_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactJobInfo_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactJobInfo_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactJobInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Contacts.ContactJobInfo"))
    var companyName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactJobInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactJobInfo_7(ptr, h0))
        }
    var companyYomiName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactJobInfo_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactJobInfo_9(ptr, h0))
        }
    var department: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactJobInfo_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactJobInfo_11(ptr, h0))
        }
    var title: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactJobInfo_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactJobInfo_13(ptr, h0))
        }
    var manager: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactJobInfo_14(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactJobInfo_15(ptr, h0))
        }
    var office: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactJobInfo_16(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactJobInfo_17(ptr, h0))
        }
    var companyAddress: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactJobInfo_18(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactJobInfo_19(ptr, h0))
        }
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactJobInfo_20(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactJobInfo_21(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d117b4cu, 0xce50u, 0x4b43u, 0x9e69b18258ea5315uL)
    }
}

private fun abiIContactLaunchActionVerbsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactLaunchActionVerbsStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactLaunchActionVerbsStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactLaunchActionVerbsStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactLaunchActionVerbsStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactLaunchActionVerbs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val call: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactLaunchActionVerbsStatics_6(factory("Windows.ApplicationModel.Contacts.ContactLaunchActionVerbs", guidOf(0xfb1232d6u, 0xee73u, 0x46e7u, 0x876111cd0157728fuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val message: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactLaunchActionVerbsStatics_7(factory("Windows.ApplicationModel.Contacts.ContactLaunchActionVerbs", guidOf(0xfb1232d6u, 0xee73u, 0x46e7u, 0x876111cd0157728fuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val map: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactLaunchActionVerbsStatics_8(factory("Windows.ApplicationModel.Contacts.ContactLaunchActionVerbs", guidOf(0xfb1232d6u, 0xee73u, 0x46e7u, 0x876111cd0157728fuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val post: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactLaunchActionVerbsStatics_9(factory("Windows.ApplicationModel.Contacts.ContactLaunchActionVerbs", guidOf(0xfb1232d6u, 0xee73u, 0x46e7u, 0x876111cd0157728fuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val videoCall: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactLaunchActionVerbsStatics_10(factory("Windows.ApplicationModel.Contacts.ContactLaunchActionVerbs", guidOf(0xfb1232d6u, 0xee73u, 0x46e7u, 0x876111cd0157728fuL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIContactList_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactList_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactList_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactList_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactList_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactList_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIContactList_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactList_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIContactList_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactList_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIContactList_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactList_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactList_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactList_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactList_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactList_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactList_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactList_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactList_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactList_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactList_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactList_29(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactList_30(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactList2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactList2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactList3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactList3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ContactList(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactList_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    var displayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactList_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactList_8(ptr, h0))
        }
    val sourceDisplayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactList_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    var isHidden: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIContactList_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIContactList_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    var otherAppReadAccess: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContactList_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIContactList_13(ptr, value))
        }
    var otherAppWriteAccess: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContactList_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIContactList_15(ptr, value))
        }
    val changeTracker: windows.applicationmodel.contacts.ContactChangeTracker? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactList_16(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactChangeTracker(it) }
    }
    val syncManager: windows.applicationmodel.contacts.ContactListSyncManager? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactList_17(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactListSyncManager(it) }
    }
    val supportsServerSearch: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIContactList_18(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val userDataAccountId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactList_19(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun onContactChanged(handler: (windows.applicationmodel.contacts.ContactList?, windows.applicationmodel.contacts.ContactChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 20, 21, delegate2(guidOf(0xc953dc00u, 0x30beu, 0x5379u, 0xbcac435c6bad3ce6uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.contacts.ContactList(it) }
            val p1 = lent(a1) { windows.applicationmodel.contacts.ContactChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun saveAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactList_22(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun deleteAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactList_23(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun getContactFromRemoteIdAsync(remoteId: String): windows.applicationmodel.contacts.Contact? {
        val operation = memScoped {
            val h0 = hstringOf(remoteId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactList_24(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa1d09beeu, 0xc181u, 0x5419u, 0xbd148223b95f29a1uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.Contact(it) }
            }
        }
    }
    suspend fun getMeContactAsync(): windows.applicationmodel.contacts.Contact? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactList_25(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa1d09beeu, 0xc181u, 0x5419u, 0xbd148223b95f29a1uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.Contact(it) }
            }
        }
    }
    fun getContactReader(): windows.applicationmodel.contacts.ContactReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactList_26(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactReader(it) }
    }
    fun getContactReader(options: windows.applicationmodel.contacts.ContactQueryOptions?): windows.applicationmodel.contacts.ContactReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactList_27(ptr, options?.ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactReader(it) }
    }
    suspend fun saveContactAsync(contact: windows.applicationmodel.contacts.Contact?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactList_28(ptr, contact?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun deleteContactAsync(contact: windows.applicationmodel.contacts.Contact?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactList_29(ptr, contact?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun getContactAsync(contactId: String): windows.applicationmodel.contacts.Contact? {
        val operation = memScoped {
            val h0 = hstringOf(contactId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactList_30(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa1d09beeu, 0xc181u, 0x5419u, 0xbd148223b95f29a1uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.Contact(it) }
            }
        }
    }
    suspend fun registerSyncManagerAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactList2_6(query(this@ContactList.ptr, guidOf(0xcb3943b4u, 0x4550u, 0x4dcbu, 0x922940ff91fb0203uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    val syncConstraints: windows.applicationmodel.contacts.ContactListSyncConstraints? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactList2_8(query(this@ContactList.ptr, guidOf(0xcb3943b4u, 0x4550u, 0x4dcbu, 0x922940ff91fb0203uL)), out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactListSyncConstraints(it) }
    }
    val limitedWriteOperations: windows.applicationmodel.contacts.ContactListLimitedWriteOperations? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactList3_6(query(this@ContactList.ptr, guidOf(0x1578ee57u, 0x26fcu, 0x41e8u, 0xa8505aa32514aca9uL)), out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactListLimitedWriteOperations(it) }
    }
    fun getChangeTracker(identity: String): windows.applicationmodel.contacts.ContactChangeTracker? = memScoped {
        val h0 = hstringOf(identity)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactList3_7(query(this@ContactList.ptr, guidOf(0x1578ee57u, 0x26fcu, 0x41e8u, 0xa8505aa32514aca9uL)), h0, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactChangeTracker(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x16ddec75u, 0x392cu, 0x4845u, 0x9dfb51a3e7ef3e42uL)
    }
}

private fun abiIContactListLimitedWriteOperations_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactListLimitedWriteOperations_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ContactListLimitedWriteOperations(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun tryCreateOrUpdateContactAsync(contact: windows.applicationmodel.contacts.Contact?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactListLimitedWriteOperations_6(ptr, contact?.ptr, out.ptr))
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
    suspend fun tryDeleteContactAsync(contactId: String): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(contactId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactListLimitedWriteOperations_7(ptr, h0, out.ptr))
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

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe19813dau, 0x4a0bu, 0x44b8u, 0x9a1fa0f3d218175fuL)
    }
}

object ContactListOtherAppReadAccess {
    const val SystemOnly: Int = 0
    const val Limited: Int = 1
    const val Full: Int = 2
    const val None: Int = 3
}

object ContactListOtherAppWriteAccess {
    const val None: Int = 0
    const val SystemOnly: Int = 1
    const val Limited: Int = 2
}

private fun abiIContactListSyncConstraints_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIContactListSyncConstraints_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_50(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_52(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_53(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_54(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_55(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_56(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_57(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_58(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 58).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_59(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_60(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 60).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncConstraints_61(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 61).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactListSyncConstraints(ptr: COpaquePointer) : Inspectable(ptr) {
    var canSyncDescriptions: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIContactListSyncConstraints_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIContactListSyncConstraints_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var maxHomePhoneNumbers: windows.applicationmodel.contacts.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListSyncConstraints_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIContactListSyncConstraints_9(ptr, q0))
        }
    var maxMobilePhoneNumbers: windows.applicationmodel.contacts.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListSyncConstraints_10(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIContactListSyncConstraints_11(ptr, q0))
        }
    var maxWorkPhoneNumbers: windows.applicationmodel.contacts.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListSyncConstraints_12(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIContactListSyncConstraints_13(ptr, q0))
        }
    var maxOtherPhoneNumbers: windows.applicationmodel.contacts.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListSyncConstraints_14(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIContactListSyncConstraints_15(ptr, q0))
        }
    var maxPagerPhoneNumbers: windows.applicationmodel.contacts.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListSyncConstraints_16(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIContactListSyncConstraints_17(ptr, q0))
        }
    var maxBusinessFaxPhoneNumbers: windows.applicationmodel.contacts.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListSyncConstraints_18(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIContactListSyncConstraints_19(ptr, q0))
        }
    var maxHomeFaxPhoneNumbers: windows.applicationmodel.contacts.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListSyncConstraints_20(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIContactListSyncConstraints_21(ptr, q0))
        }
    var maxCompanyPhoneNumbers: windows.applicationmodel.contacts.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListSyncConstraints_22(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIContactListSyncConstraints_23(ptr, q0))
        }
    var maxAssistantPhoneNumbers: windows.applicationmodel.contacts.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListSyncConstraints_24(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIContactListSyncConstraints_25(ptr, q0))
        }
    var maxRadioPhoneNumbers: windows.applicationmodel.contacts.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListSyncConstraints_26(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIContactListSyncConstraints_27(ptr, q0))
        }
    var maxPersonalEmailAddresses: windows.applicationmodel.contacts.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListSyncConstraints_28(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIContactListSyncConstraints_29(ptr, q0))
        }
    var maxWorkEmailAddresses: windows.applicationmodel.contacts.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListSyncConstraints_30(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIContactListSyncConstraints_31(ptr, q0))
        }
    var maxOtherEmailAddresses: windows.applicationmodel.contacts.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListSyncConstraints_32(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIContactListSyncConstraints_33(ptr, q0))
        }
    var maxHomeAddresses: windows.applicationmodel.contacts.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListSyncConstraints_34(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIContactListSyncConstraints_35(ptr, q0))
        }
    var maxWorkAddresses: windows.applicationmodel.contacts.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListSyncConstraints_36(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIContactListSyncConstraints_37(ptr, q0))
        }
    var maxOtherAddresses: windows.applicationmodel.contacts.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListSyncConstraints_38(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIContactListSyncConstraints_39(ptr, q0))
        }
    var maxBirthdayDates: windows.applicationmodel.contacts.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListSyncConstraints_40(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIContactListSyncConstraints_41(ptr, q0))
        }
    var maxAnniversaryDates: windows.applicationmodel.contacts.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListSyncConstraints_42(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIContactListSyncConstraints_43(ptr, q0))
        }
    var maxOtherDates: windows.applicationmodel.contacts.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListSyncConstraints_44(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIContactListSyncConstraints_45(ptr, q0))
        }
    var maxOtherRelationships: windows.applicationmodel.contacts.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListSyncConstraints_46(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIContactListSyncConstraints_47(ptr, q0))
        }
    var maxSpouseRelationships: windows.applicationmodel.contacts.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListSyncConstraints_48(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIContactListSyncConstraints_49(ptr, q0))
        }
    var maxPartnerRelationships: windows.applicationmodel.contacts.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListSyncConstraints_50(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIContactListSyncConstraints_51(ptr, q0))
        }
    var maxSiblingRelationships: windows.applicationmodel.contacts.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListSyncConstraints_52(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIContactListSyncConstraints_53(ptr, q0))
        }
    var maxParentRelationships: windows.applicationmodel.contacts.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListSyncConstraints_54(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIContactListSyncConstraints_55(ptr, q0))
        }
    var maxChildRelationships: windows.applicationmodel.contacts.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListSyncConstraints_56(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIContactListSyncConstraints_57(ptr, q0))
        }
    var maxJobInfo: windows.applicationmodel.contacts.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListSyncConstraints_58(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIContactListSyncConstraints_59(ptr, q0))
        }
    var maxWebsites: windows.applicationmodel.contacts.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListSyncConstraints_60(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIContactListSyncConstraints_61(ptr, q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb2b0bf01u, 0x3062u, 0x4e2eu, 0x969d018d1987f314uL)
    }
}

private fun abiIContactListSyncManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncManager_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactListSyncManager(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContactListSyncManager_6(ptr, out.ptr))
        out.value
    }
    val lastSuccessfulSyncTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIContactListSyncManager_7(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val lastAttemptedSyncTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIContactListSyncManager_8(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    suspend fun syncAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactListSyncManager_9(ptr, out.ptr))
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
    fun onSyncStatusChanged(handler: (windows.applicationmodel.contacts.ContactListSyncManager?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xf0c4ce23u, 0x4e80u, 0x5cb1u, 0x9f43fbdc1c609122uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.contacts.ContactListSyncManager(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x146e83beu, 0x7925u, 0x4accu, 0x9de521ddd06f8674uL)
    }
}

object ContactListSyncStatus {
    const val Idle: Int = 0
    const val Syncing: Int = 1
    const val UpToDate: Int = 2
    const val AuthenticationError: Int = 3
    const val PolicyError: Int = 4
    const val UnknownError: Int = 5
    const val ManualAccountRemovalRequired: Int = 6
}

private fun abiIContactLocationField_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactLocationField_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactLocationField_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactLocationField_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactLocationField_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactLocationField_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactLocationField(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(unstructuredAddress: String) : this(newContactLocationField0(unstructuredAddress))
    constructor(unstructuredAddress: String, category: Int) : this(newContactLocationField1(unstructuredAddress, category))
    constructor(unstructuredAddress: String, category: Int, street: String, city: String, region: String, country: String, postalCode: String) : this(newContactLocationField2(unstructuredAddress, category, street, city, region, country, postalCode))
    val unstructuredAddress: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactLocationField_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val street: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactLocationField_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val city: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactLocationField_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val region: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactLocationField_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val country: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactLocationField_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val postalCode: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactLocationField_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContactField_6(query(this@ContactLocationField.ptr, guidOf(0xb176486au, 0xd293u, 0x492cu, 0xa058db575b3e3c0fuL)), out.ptr))
        out.value
    }
    val category: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContactField_7(query(this@ContactLocationField.ptr, guidOf(0xb176486au, 0xd293u, 0x492cu, 0xa058db575b3e3c0fuL)), out.ptr))
        out.value
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactField_8(query(this@ContactLocationField.ptr, guidOf(0xb176486au, 0xd293u, 0x492cu, 0xa058db575b3e3c0fuL)), out.ptr))
        takeHstring(out.value)
    }
    val value: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactField_9(query(this@ContactLocationField.ptr, guidOf(0xb176486au, 0xd293u, 0x492cu, 0xa058db575b3e3c0fuL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ec00f82u, 0xab6eu, 0x4b36u, 0x89e3b23bc0a1daccuL)
    }
}

private fun newContactLocationField0(unstructuredAddress: String): COpaquePointer = memScoped {
    val h0 = hstringOf(unstructuredAddress)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIContactLocationFieldFactory_6(factory("Windows.ApplicationModel.Contacts.ContactLocationField", guidOf(0xf79932d7u, 0x2fdfu, 0x43feu, 0x8f1841897390bcfeuL)), h0, out.ptr))
    out.value!!
}

private fun newContactLocationField1(unstructuredAddress: String, category: Int): COpaquePointer = memScoped {
    val h0 = hstringOf(unstructuredAddress)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIContactLocationFieldFactory_7(factory("Windows.ApplicationModel.Contacts.ContactLocationField", guidOf(0xf79932d7u, 0x2fdfu, 0x43feu, 0x8f1841897390bcfeuL)), h0, category, out.ptr))
    out.value!!
}

private fun newContactLocationField2(unstructuredAddress: String, category: Int, street: String, city: String, region: String, country: String, postalCode: String): COpaquePointer = memScoped {
    val h0 = hstringOf(unstructuredAddress)
    val h2 = hstringOf(street)
    val h3 = hstringOf(city)
    val h4 = hstringOf(region)
    val h5 = hstringOf(country)
    val h6 = hstringOf(postalCode)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIContactLocationFieldFactory_8(factory("Windows.ApplicationModel.Contacts.ContactLocationField", guidOf(0xf79932d7u, 0x2fdfu, 0x43feu, 0x8f1841897390bcfeuL)), h0, category, h2, h3, h4, h5, h6, out.ptr))
    out.value!!
}

private fun abiIContactManagerStatics4_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactManagerStatics5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactManagerStatics5_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactManagerStatics5_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IAsyncOperation_RandomAccessStreamReference: CValue<GUID> get() = guidOf(0xd90442cau, 0x543cu, 0x504bu, 0x9eb9294bcad8a283uL)

private fun abiIContactManagerStatics3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactManagerStatics3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIContactManagerStatics3_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_ContactStore: CValue<GUID> get() = guidOf(0x235e0791u, 0x9a3eu, 0x5723u, 0x87f044ffb786c9e1uL)

private fun abiIContactManagerStatics3_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IAsyncOperation_ContactAnnotationStore: CValue<GUID> get() = guidOf(0xc6912277u, 0x5dd3u, 0x5e50u, 0xa7eba5660646d432uL)

private fun abiIContactManagerStatics3_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIContactManagerStatics3_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactManagerStatics3_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Int, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiIContactManagerStatics3_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactManagerStatics3_14(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3), address(a4))

private fun abiIContactManagerStatics3_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactManagerStatics3_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactManagerStatics3_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIContactManagerStatics3_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactManagerStatics3_19(self: COpaquePointer?, a0: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIContactManagerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIContactManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIContactManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Int, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

class ContactManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun getForUser(user: windows.system.User?): windows.applicationmodel.contacts.ContactManagerForUser? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactManagerStatics4_6(factory("Windows.ApplicationModel.Contacts.ContactManager", guidOf(0x24982272u, 0x347bu, 0x46dcu, 0x8d9551bd41e15aafuL)), user?.ptr, out.ptr))
            out.value?.let { windows.applicationmodel.contacts.ContactManagerForUser(it) }
        }
    
        suspend fun isShowFullContactCardSupportedAsync(): Boolean {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIContactManagerStatics5_6(factory("Windows.ApplicationModel.Contacts.ContactManager", guidOf(0xf7591a87u, 0xacb7u, 0x4fadu, 0x90f2a8ab64cdbba4uL)), out.ptr))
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
    
        var includeMiddleNameInSystemDisplayAndSort: Boolean
            get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIContactManagerStatics5_7(factory("Windows.ApplicationModel.Contacts.ContactManager", guidOf(0xf7591a87u, 0xacb7u, 0x4fadu, 0x90f2a8ab64cdbba4uL)), out.ptr))
            out.value.toInt() != 0
        }
            set(value) = memScoped {
                checkHresult(abiIContactManagerStatics5_8(factory("Windows.ApplicationModel.Contacts.ContactManager", guidOf(0xf7591a87u, 0xacb7u, 0x4fadu, 0x90f2a8ab64cdbba4uL)), (if (value) 1 else 0).toUByte()))
            }
    
        suspend fun convertContactToVCardAsync(contact: windows.applicationmodel.contacts.Contact?): windows.storage.streams.RandomAccessStreamReference? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIContactManagerStatics3_6(factory("Windows.ApplicationModel.Contacts.ContactManager", guidOf(0xc4cc3d42u, 0x7586u, 0x492au, 0x930b7bc138fc2139uL)), contact?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x3d203732u, 0xded7u, 0x5d32u, 0x87e6c179781f791fuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.storage.streams.RandomAccessStreamReference(it) }
                }
            }
        }
    
        suspend fun convertContactToVCardAsync(contact: windows.applicationmodel.contacts.Contact?, maxBytes: UInt): windows.storage.streams.RandomAccessStreamReference? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIContactManagerStatics3_7(factory("Windows.ApplicationModel.Contacts.ContactManager", guidOf(0xc4cc3d42u, 0x7586u, 0x492au, 0x930b7bc138fc2139uL)), contact?.ptr, maxBytes, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x3d203732u, 0xded7u, 0x5d32u, 0x87e6c179781f791fuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.storage.streams.RandomAccessStreamReference(it) }
                }
            }
        }
    
        suspend fun convertVCardToContactAsync(vCard: Inspectable?): windows.applicationmodel.contacts.Contact? {
            val operation = memScoped {
                val q0 = vCard?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIContactManagerStatics3_8(factory("Windows.ApplicationModel.Contacts.ContactManager", guidOf(0xc4cc3d42u, 0x7586u, 0x492au, 0x930b7bc138fc2139uL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa1d09beeu, 0xc181u, 0x5419u, 0xbd148223b95f29a1uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.contacts.Contact(it) }
                }
            }
        }
    
        suspend fun requestStoreAsync(accessType: Int): windows.applicationmodel.contacts.ContactStore? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIContactManagerStatics3_9(factory("Windows.ApplicationModel.Contacts.ContactManager", guidOf(0xc4cc3d42u, 0x7586u, 0x492au, 0x930b7bc138fc2139uL)), accessType, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xd123e7f2u, 0xb5bu, 0x590au, 0xb234a121ac1e0babuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.contacts.ContactStore(it) }
                }
            }
        }
    
        suspend fun requestAnnotationStoreAsync(accessType: Int): windows.applicationmodel.contacts.ContactAnnotationStore? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIContactManagerStatics3_10(factory("Windows.ApplicationModel.Contacts.ContactManager", guidOf(0xc4cc3d42u, 0x7586u, 0x492au, 0x930b7bc138fc2139uL)), accessType, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x558f6e19u, 0x2d4eu, 0x5a4au, 0x8c583873d623b1d4uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.contacts.ContactAnnotationStore(it) }
                }
            }
        }
    
        fun isShowContactCardSupported(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIContactManagerStatics3_11(factory("Windows.ApplicationModel.Contacts.ContactManager", guidOf(0xc4cc3d42u, 0x7586u, 0x492au, 0x930b7bc138fc2139uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun showContactCard(contact: windows.applicationmodel.contacts.Contact?, selection: windows.foundation.Rect, preferredPlacement: Int, contactCardOptions: windows.applicationmodel.contacts.ContactCardOptions?): Unit = memScoped {
            val s1 = allocArray<LongVar>(2)
            selection.write(s1)
            checkHresult(abiIContactManagerStatics3_12(factory("Windows.ApplicationModel.Contacts.ContactManager", guidOf(0xc4cc3d42u, 0x7586u, 0x492au, 0x930b7bc138fc2139uL)), contact?.ptr, byValue(s1, 16L), preferredPlacement, contactCardOptions?.ptr))
            Unit
        }
    
        fun isShowDelayLoadedContactCardSupported(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIContactManagerStatics3_13(factory("Windows.ApplicationModel.Contacts.ContactManager", guidOf(0xc4cc3d42u, 0x7586u, 0x492au, 0x930b7bc138fc2139uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun showDelayLoadedContactCard(contact: windows.applicationmodel.contacts.Contact?, selection: windows.foundation.Rect, preferredPlacement: Int, contactCardOptions: windows.applicationmodel.contacts.ContactCardOptions?): windows.applicationmodel.contacts.ContactCardDelayedDataLoader? = memScoped {
            val s1 = allocArray<LongVar>(2)
            selection.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactManagerStatics3_14(factory("Windows.ApplicationModel.Contacts.ContactManager", guidOf(0xc4cc3d42u, 0x7586u, 0x492au, 0x930b7bc138fc2139uL)), contact?.ptr, byValue(s1, 16L), preferredPlacement, contactCardOptions?.ptr, out.ptr))
            out.value?.let { windows.applicationmodel.contacts.ContactCardDelayedDataLoader(it) }
        }
    
        fun showFullContactCard(contact: windows.applicationmodel.contacts.Contact?, fullContactCardOptions: windows.applicationmodel.contacts.FullContactCardOptions?): Unit = memScoped {
            checkHresult(abiIContactManagerStatics3_15(factory("Windows.ApplicationModel.Contacts.ContactManager", guidOf(0xc4cc3d42u, 0x7586u, 0x492au, 0x930b7bc138fc2139uL)), contact?.ptr, fullContactCardOptions?.ptr))
            Unit
        }
    
        var systemDisplayNameOrder: Int
            get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIContactManagerStatics3_16(factory("Windows.ApplicationModel.Contacts.ContactManager", guidOf(0xc4cc3d42u, 0x7586u, 0x492au, 0x930b7bc138fc2139uL)), out.ptr))
            out.value
        }
            set(value) = memScoped {
                checkHresult(abiIContactManagerStatics3_17(factory("Windows.ApplicationModel.Contacts.ContactManager", guidOf(0xc4cc3d42u, 0x7586u, 0x492au, 0x930b7bc138fc2139uL)), value))
            }
    
        var systemSortOrder: Int
            get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIContactManagerStatics3_18(factory("Windows.ApplicationModel.Contacts.ContactManager", guidOf(0xc4cc3d42u, 0x7586u, 0x492au, 0x930b7bc138fc2139uL)), out.ptr))
            out.value
        }
            set(value) = memScoped {
                checkHresult(abiIContactManagerStatics3_19(factory("Windows.ApplicationModel.Contacts.ContactManager", guidOf(0xc4cc3d42u, 0x7586u, 0x492au, 0x930b7bc138fc2139uL)), value))
            }
    
        suspend fun requestStoreAsync(): windows.applicationmodel.contacts.ContactStore? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIContactManagerStatics2_6(factory("Windows.ApplicationModel.Contacts.ContactManager", guidOf(0xa178e620u, 0x47d8u, 0x48ccu, 0x963c9592b6e510c6uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xd123e7f2u, 0xb5bu, 0x590au, 0xb234a121ac1e0babuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.contacts.ContactStore(it) }
                }
            }
        }
    
        fun showContactCard(contact: windows.applicationmodel.contacts.Contact?, selection: windows.foundation.Rect): Unit = memScoped {
            val s1 = allocArray<LongVar>(2)
            selection.write(s1)
            checkHresult(abiIContactManagerStatics_6(factory("Windows.ApplicationModel.Contacts.ContactManager", guidOf(0x81f21ac0u, 0xf661u, 0x4708u, 0xba4fd386bd0d622euL)), contact?.ptr, byValue(s1, 16L)))
            Unit
        }
    
        fun showContactCard(contact: windows.applicationmodel.contacts.Contact?, selection: windows.foundation.Rect, preferredPlacement: Int): Unit = memScoped {
            val s1 = allocArray<LongVar>(2)
            selection.write(s1)
            checkHresult(abiIContactManagerStatics_7(factory("Windows.ApplicationModel.Contacts.ContactManager", guidOf(0x81f21ac0u, 0xf661u, 0x4708u, 0xba4fd386bd0d622euL)), contact?.ptr, byValue(s1, 16L), preferredPlacement))
            Unit
        }
    
        fun showDelayLoadedContactCard(contact: windows.applicationmodel.contacts.Contact?, selection: windows.foundation.Rect, preferredPlacement: Int): windows.applicationmodel.contacts.ContactCardDelayedDataLoader? = memScoped {
            val s1 = allocArray<LongVar>(2)
            selection.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactManagerStatics_8(factory("Windows.ApplicationModel.Contacts.ContactManager", guidOf(0x81f21ac0u, 0xf661u, 0x4708u, 0xba4fd386bd0d622euL)), contact?.ptr, byValue(s1, 16L), preferredPlacement, out.ptr))
            out.value?.let { windows.applicationmodel.contacts.ContactCardDelayedDataLoader(it) }
        }
    
    }
}

private fun abiIContactManagerForUser_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactManagerForUser_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIContactManagerForUser_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactManagerForUser_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIContactManagerForUser_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIContactManagerForUser_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactManagerForUser_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIContactManagerForUser_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactManagerForUser_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIContactManagerForUser_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactManagerForUser2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ContactManagerForUser(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun convertContactToVCardAsync(contact: windows.applicationmodel.contacts.Contact?): windows.storage.streams.RandomAccessStreamReference? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactManagerForUser_6(ptr, contact?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x3d203732u, 0xded7u, 0x5d32u, 0x87e6c179781f791fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.RandomAccessStreamReference(it) }
            }
        }
    }
    suspend fun convertContactToVCardAsync(contact: windows.applicationmodel.contacts.Contact?, maxBytes: UInt): windows.storage.streams.RandomAccessStreamReference? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactManagerForUser_7(ptr, contact?.ptr, maxBytes, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x3d203732u, 0xded7u, 0x5d32u, 0x87e6c179781f791fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.RandomAccessStreamReference(it) }
            }
        }
    }
    suspend fun convertVCardToContactAsync(vCard: Inspectable?): windows.applicationmodel.contacts.Contact? {
        val operation = memScoped {
            val q0 = vCard?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactManagerForUser_8(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa1d09beeu, 0xc181u, 0x5419u, 0xbd148223b95f29a1uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.Contact(it) }
            }
        }
    }
    suspend fun requestStoreAsync(accessType: Int): windows.applicationmodel.contacts.ContactStore? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactManagerForUser_9(ptr, accessType, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd123e7f2u, 0xb5bu, 0x590au, 0xb234a121ac1e0babuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.ContactStore(it) }
            }
        }
    }
    suspend fun requestAnnotationStoreAsync(accessType: Int): windows.applicationmodel.contacts.ContactAnnotationStore? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactManagerForUser_10(ptr, accessType, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x558f6e19u, 0x2d4eu, 0x5a4au, 0x8c583873d623b1d4uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.ContactAnnotationStore(it) }
            }
        }
    }
    var systemDisplayNameOrder: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContactManagerForUser_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIContactManagerForUser_12(ptr, value))
        }
    var systemSortOrder: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContactManagerForUser_13(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIContactManagerForUser_14(ptr, value))
        }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactManagerForUser_15(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    fun showFullContactCard(contact: windows.applicationmodel.contacts.Contact?, fullContactCardOptions: windows.applicationmodel.contacts.FullContactCardOptions?): Unit = memScoped {
        checkHresult(abiIContactManagerForUser2_6(query(this@ContactManagerForUser.ptr, guidOf(0x4d469c2eu, 0x3b75u, 0x4a73u, 0xbb30736645472256uL)), contact?.ptr, fullContactCardOptions?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb74bba57u, 0x1076u, 0x4befu, 0xaef354686d18387duL)
    }
}

private fun abiIContactMatchReason_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_TextSegment: CValue<GUID> get() = guidOf(0x2f245f9du, 0xeb5fu, 0x5641u, 0x9dcc6ab1946cc7e6uL)

class IVectorView_TextSegment(ptr: COpaquePointer) : ComVector<windows.data.text.TextSegment>(ptr) {
    override operator fun get(index: UInt): windows.data.text.TextSegment = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIVectorView_1_6_1803(ptr, index, out))
        windows.data.text.TextSegment.read(out)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1804(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f245f9du, 0xeb5fu, 0x5641u, 0x9dcc6ab1946cc7e6uL)
    }
}

private fun abiIContactMatchReason_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactMatchReason_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactMatchReason(ptr: COpaquePointer) : Inspectable(ptr) {
    val field: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContactMatchReason_6(ptr, out.ptr))
        out.value
    }
    val segments: windows.applicationmodel.contacts.IVectorView_TextSegment? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactMatchReason_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVectorView_TextSegment(it) }
    }
    val text: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactMatchReason_8(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc922504u, 0xe7d8u, 0x413eu, 0x95f4b75c54c74077uL)
    }
}

object ContactMatchReasonKind {
    const val Name: Int = 0
    const val EmailAddress: Int = 1
    const val PhoneNumber: Int = 2
    const val JobInfo: Int = 3
    const val YomiName: Int = 4
    const val Other: Int = 5
}

object ContactNameOrder {
    const val FirstNameLastName: Int = 0
    const val LastNameFirstName: Int = 1
}

private fun abiIContactPanel_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IReference_Color: CValue<GUID> get() = guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)

class IReference_Color(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.ui.Color get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_1944(ptr, out))
        windows.ui.Color.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)
    }
}

private fun abiIContactPanel_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactPanel_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactPanel(ptr: COpaquePointer) : Inspectable(ptr) {
    fun closePanel(): Unit = memScoped {
        checkHresult(abiIContactPanel_6(ptr))
        Unit
    }
    var headerColor: windows.applicationmodel.contacts.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactPanel_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIContactPanel_8(ptr, q0))
        }
    fun onLaunchFullAppRequested(handler: (windows.applicationmodel.contacts.ContactPanel?, windows.applicationmodel.contacts.ContactPanelLaunchFullAppRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0xc4030df2u, 0xad34u, 0x5575u, 0xa3695616577878ebuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.contacts.ContactPanel(it) }
            val p1 = lent(a1) { windows.applicationmodel.contacts.ContactPanelLaunchFullAppRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onClosing(handler: (windows.applicationmodel.contacts.ContactPanel?, windows.applicationmodel.contacts.ContactPanelClosingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0x4357954bu, 0xbce6u, 0x5456u, 0xa511fe8904e8090buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.contacts.ContactPanel(it) }
            val p1 = lent(a1) { windows.applicationmodel.contacts.ContactPanelClosingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x41bf1265u, 0xd2eeu, 0x4b97u, 0xa80a7d8d64cca6f5uL)
    }
}

private fun abiIContactPanelClosingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactPanelClosingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactPanelClosingEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x222174d3u, 0xcf4bu, 0x46d7u, 0xb7396edc16110bfbuL)
    }
}

private fun abiIContactPanelLaunchFullAppRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactPanelLaunchFullAppRequestedEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class ContactPanelLaunchFullAppRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIContactPanelLaunchFullAppRequestedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIContactPanelLaunchFullAppRequestedEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88d61c0eu, 0x23b4u, 0x4be8u, 0x8afc072c25a4190duL)
    }
}

private fun abiIContactPhone_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactPhone_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactPhone_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactPhone_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIContactPhone_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactPhone_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactPhone(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Contacts.ContactPhone"))
    var number: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactPhone_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactPhone_7(ptr, h0))
        }
    var kind: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContactPhone_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIContactPhone_9(ptr, value))
        }
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactPhone_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactPhone_11(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x467dab65u, 0x2712u, 0x4f52u, 0xb7839ea8111c63cduL)
    }
}

object ContactPhoneKind {
    const val Home: Int = 0
    const val Mobile: Int = 1
    const val Work: Int = 2
    const val Other: Int = 3
    const val Pager: Int = 4
    const val BusinessFax: Int = 5
    const val HomeFax: Int = 6
    const val Company: Int = 7
    const val Assistant: Int = 8
    const val Radio: Int = 9
}

private fun abiIContactPicker_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactPicker_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactPicker_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactPicker_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIContactPicker_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_ContactInformation: CValue<GUID> get() = guidOf(0xe51c030u, 0x27aau, 0x561fu, 0xbbd82f57c08fef83uL)

private fun abiIContactPicker_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_ContactInformation: CValue<GUID> get() = guidOf(0xeab8500au, 0x6a6fu, 0x5b05u, 0x89c28dcd66023b3duL)

private fun abiIContactPicker_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_ContactInformation(ptr: COpaquePointer) : ComVector<windows.applicationmodel.contacts.ContactInformation?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.contacts.ContactInformation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_1803(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactInformation(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1804(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9e80b52u, 0x2cbu, 0x5824u, 0x95ab5cca3de394d3uL)
    }
}

val IID_IVector_ContactFieldType: CValue<GUID> get() = guidOf(0x6fdc2115u, 0x1649u, 0x54a4u, 0x8faa3049cefb05a4uL)

val IID_IVectorView_ContactFieldType: CValue<GUID> get() = guidOf(0x39d6abdau, 0xa00au, 0x5777u, 0x861182d7c326c18duL)

class IVectorView_ContactFieldType(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_1803(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1804(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39d6abdau, 0xa00au, 0x5777u, 0x861182d7c326c18duL)
    }
}

private fun abiIVector_1_10_2157(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_11_2158(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_13_2159(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class IVector_ContactFieldType(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVector_1_6_1813(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_1814(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.contacts.IVectorView_ContactFieldType? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_1815(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVectorView_ContactFieldType(it) }
    }
    operator fun set(index: UInt, value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_10_2157(ptr, index, value0))
        Unit
    }
    fun insertAt(index: UInt, value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_11_2158(ptr, index, value0))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_1818(ptr, index))
        Unit
    }
    fun append(value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_13_2159(ptr, value0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_1820(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_1821(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6fdc2115u, 0x1649u, 0x54a4u, 0x8faa3049cefb05a4uL)
    }
}

private fun abiIContactPicker2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactPicker2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVector_Contact: CValue<GUID> get() = guidOf(0xf0ff4e8u, 0xd25du, 0x53a8u, 0xba871a6b23e4315cuL)

private fun abiIContactPicker2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVector_Contact(ptr: COpaquePointer) : ComVector<windows.applicationmodel.contacts.Contact?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.contacts.Contact? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_1813(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.Contact(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_1814(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.contacts.IVectorView_Contact? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_1815(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVectorView_Contact(it) }
    }
    operator fun set(index: UInt, value0: windows.applicationmodel.contacts.Contact?): Unit = memScoped {
        checkHresult(abiIVector_1_10_1816(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.applicationmodel.contacts.Contact?): Unit = memScoped {
        checkHresult(abiIVector_1_11_1817(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_1818(ptr, index))
        Unit
    }
    fun append(value0: windows.applicationmodel.contacts.Contact?): Unit = memScoped {
        checkHresult(abiIVector_1_13_1819(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_1820(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_1821(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x945779dbu, 0x1d2u, 0x5839u, 0x8a927905ec92b28fuL)
    }
}

private fun abiIContactPicker3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactPickerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactPickerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactPicker(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Contacts.ContactPicker"))
    var commitButtonText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactPicker_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactPicker_7(ptr, h0))
        }
    var selectionMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContactPicker_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIContactPicker_9(ptr, value))
        }
    val desiredFields: windows.applicationmodel.contacts.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactPicker_10(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVector_String(it) }
    }
    suspend fun pickSingleContactAsync(): windows.applicationmodel.contacts.ContactInformation? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactPicker_11(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc94b8021u, 0x508bu, 0x589bu, 0x93b32556cbc73a2fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.ContactInformation(it) }
            }
        }
    }
    suspend fun pickMultipleContactsAsync(): windows.applicationmodel.contacts.IVectorView_ContactInformation? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactPicker_12(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x59f51aau, 0x64c6u, 0x53d5u, 0xbd2876d0e88e3b8fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.IVectorView_ContactInformation(it) }
            }
        }
    }
    val desiredFieldsWithContactFieldType: windows.applicationmodel.contacts.IVector_ContactFieldType? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactPicker2_6(query(this@ContactPicker.ptr, guidOf(0xb35011cfu, 0x5cefu, 0x4d24u, 0xaa0c340c5208725duL)), out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVector_ContactFieldType(it) }
    }
    suspend fun pickContactAsync(): windows.applicationmodel.contacts.Contact? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactPicker2_7(query(this@ContactPicker.ptr, guidOf(0xb35011cfu, 0x5cefu, 0x4d24u, 0xaa0c340c5208725duL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa1d09beeu, 0xc181u, 0x5419u, 0xbd148223b95f29a1uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.Contact(it) }
            }
        }
    }
    suspend fun pickContactsAsync(): windows.applicationmodel.contacts.IVector_Contact? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactPicker2_8(query(this@ContactPicker.ptr, guidOf(0xb35011cfu, 0x5cefu, 0x4d24u, 0xaa0c340c5208725duL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x589b0543u, 0xeeaeu, 0x5ca2u, 0xa63b76010c64fccbuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.IVector_Contact(it) }
            }
        }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactPicker3_6(query(this@ContactPicker.ptr, guidOf(0xe723315u, 0xb243u, 0x4bedu, 0x851622b1a7ac0aceuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe09fd91u, 0x42f8u, 0x4055u, 0x90a0896f96738936uL)
        fun createForUser(user: windows.system.User?): windows.applicationmodel.contacts.ContactPicker? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactPickerStatics_6(factory("Windows.ApplicationModel.Contacts.ContactPicker", guidOf(0x7488c029u, 0x6a53u, 0x4258u, 0xa3e962dff6784b6cuL)), user?.ptr, out.ptr))
            out.value?.let { windows.applicationmodel.contacts.ContactPicker(it) }
        }
    
        suspend fun isSupportedAsync(): Boolean {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIContactPickerStatics_7(factory("Windows.ApplicationModel.Contacts.ContactPicker", guidOf(0x7488c029u, 0x6a53u, 0x4258u, 0xa3e962dff6784b6cuL)), out.ptr))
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
    
    }
}

object ContactQueryDesiredFields {
    const val None: Int = 0
    const val PhoneNumber: Int = 1
    const val EmailAddress: Int = 2
    const val PostalAddress: Int = 4
}

private fun abiIContactQueryOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactQueryOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactQueryOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactQueryOptions_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIContactQueryOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactQueryOptions_11(self: COpaquePointer?, a0: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIContactQueryOptions_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactQueryOptions_13(self: COpaquePointer?, a0: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIContactQueryOptions_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactQueryOptionsFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactQueryOptionsFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

class ContactQueryOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Contacts.ContactQueryOptions"))
    constructor(text: String) : this(newContactQueryOptions0(text))
    constructor(text: String, fields: UInt) : this(newContactQueryOptions1(text, fields))
    val textSearch: windows.applicationmodel.contacts.ContactQueryTextSearch? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactQueryOptions_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactQueryTextSearch(it) }
    }
    val contactListIds: windows.applicationmodel.contacts.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactQueryOptions_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVector_String(it) }
    }
    var includeContactsFromHiddenLists: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIContactQueryOptions_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIContactQueryOptions_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    var desiredFields: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIContactQueryOptions_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIContactQueryOptions_11(ptr, value))
        }
    var desiredOperations: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIContactQueryOptions_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIContactQueryOptions_13(ptr, value))
        }
    val annotationListIds: windows.applicationmodel.contacts.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactQueryOptions_14(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVector_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4408cc9eu, 0x7d7cu, 0x42f0u, 0x8ac7f50733ecdbc1uL)
    }
}

private fun newContactQueryOptions0(text: String): COpaquePointer = memScoped {
    val h0 = hstringOf(text)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIContactQueryOptionsFactory_6(factory("Windows.ApplicationModel.Contacts.ContactQueryOptions", guidOf(0x543fba47u, 0x8ce7u, 0x46cbu, 0x9dac9aa42a1bc8e2uL)), h0, out.ptr))
    out.value!!
}

private fun newContactQueryOptions1(text: String, fields: UInt): COpaquePointer = memScoped {
    val h0 = hstringOf(text)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIContactQueryOptionsFactory_7(factory("Windows.ApplicationModel.Contacts.ContactQueryOptions", guidOf(0x543fba47u, 0x8ce7u, 0x46cbu, 0x9dac9aa42a1bc8e2uL)), h0, fields, out.ptr))
    out.value!!
}

object ContactQuerySearchFields {
    const val None: Int = 0
    const val Name: Int = 1
    const val Email: Int = 2
    const val Phone: Int = 4
    const val All: Int = -1
}

object ContactQuerySearchScope {
    const val Local: Int = 0
    const val Server: Int = 1
}

private fun abiIContactQueryTextSearch_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactQueryTextSearch_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIContactQueryTextSearch_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactQueryTextSearch_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactQueryTextSearch_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactQueryTextSearch_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class ContactQueryTextSearch(ptr: COpaquePointer) : Inspectable(ptr) {
    var fields: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIContactQueryTextSearch_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIContactQueryTextSearch_7(ptr, value))
        }
    var text: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactQueryTextSearch_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactQueryTextSearch_9(ptr, h0))
        }
    var searchScope: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContactQueryTextSearch_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIContactQueryTextSearch_11(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf7e3f9cbu, 0xa957u, 0x439bu, 0xa0b71c02a1963ff0uL)
    }
}

val IID_IAsyncOperation_ContactBatch: CValue<GUID> get() = guidOf(0x446fb5e0u, 0x5d2bu, 0x591du, 0xb8defb7c95fc9f37uL)

private fun abiIContactReader_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_ContactMatchReason: CValue<GUID> get() = guidOf(0xc82c0b6du, 0x28d6u, 0x5c27u, 0x926d96d027508871uL)

class IVectorView_ContactMatchReason(ptr: COpaquePointer) : ComVector<windows.applicationmodel.contacts.ContactMatchReason?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.contacts.ContactMatchReason? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_1803(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactMatchReason(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1804(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc82c0b6du, 0x28d6u, 0x5c27u, 0x926d96d027508871uL)
    }
}

private fun abiIContactReader_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ContactReader(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun readBatchAsync(): windows.applicationmodel.contacts.ContactBatch? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactReader_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xdc49c74du, 0x1ac7u, 0x5754u, 0x82e925180c4dd888uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.ContactBatch(it) }
            }
        }
    }
    fun getMatchingPropertiesWithMatchReason(contact: windows.applicationmodel.contacts.Contact?): windows.applicationmodel.contacts.IVectorView_ContactMatchReason? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactReader_7(ptr, contact?.ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVectorView_ContactMatchReason(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd397e42eu, 0x1488u, 0x42f2u, 0xbf64253f4884bfeduL)
    }
}

object ContactRelationship {
    const val Other: Int = 0
    const val Spouse: Int = 1
    const val Partner: Int = 2
    const val Sibling: Int = 3
    const val Parent: Int = 4
    const val Child: Int = 5
}

object ContactSelectionMode {
    const val Contacts: Int = 0
    const val Fields: Int = 1
}

private fun abiIContactSignificantOther_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactSignificantOther_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactSignificantOther_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactSignificantOther_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactSignificantOther2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactSignificantOther2_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class ContactSignificantOther(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Contacts.ContactSignificantOther"))
    var name: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactSignificantOther_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactSignificantOther_7(ptr, h0))
        }
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactSignificantOther_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactSignificantOther_9(ptr, h0))
        }
    var relationship: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContactSignificantOther2_6(query(this@ContactSignificantOther.ptr, guidOf(0x8d7bd474u, 0x3f03u, 0x45f8u, 0xba0fc4ed37d64219uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIContactSignificantOther2_7(query(this@ContactSignificantOther.ptr, guidOf(0x8d7bd474u, 0x3f03u, 0x45f8u, 0xba0fc4ed37d64219uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8873b5abu, 0xc5fbu, 0x46d8u, 0x93feda3ff1934054uL)
    }
}

private fun abiIContactStore_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactStore_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactStore_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactStore2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactStore2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_ContactList: CValue<GUID> get() = guidOf(0x79fd4783u, 0x5cc9u, 0x571bu, 0xbc42e2e2f8ddf967uL)

private fun abiIContactStore2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_ContactList(ptr: COpaquePointer) : ComVector<windows.applicationmodel.contacts.ContactList?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.contacts.ContactList? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_1803(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactList(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1804(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa55c7dcfu, 0xe3c9u, 0x5afau, 0x8667ca68230d7724uL)
    }
}

val IID_IAsyncOperation_ContactList: CValue<GUID> get() = guidOf(0xae816b3du, 0x57a8u, 0x50a7u, 0x807e2c768a364a4fuL)

private fun abiIContactStore2_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactStore2_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactStore2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactStore2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactStore2_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactStore2_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIContactStore3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ContactStore(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun findContactsAsync(): windows.applicationmodel.contacts.IVectorView_Contact? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactStore_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x22da703au, 0xc764u, 0x58cbu, 0x9185ccfac360025auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.IVectorView_Contact(it) }
            }
        }
    }
    suspend fun findContactsAsync(searchText: String): windows.applicationmodel.contacts.IVectorView_Contact? {
        val operation = memScoped {
            val h0 = hstringOf(searchText)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactStore_7(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x22da703au, 0xc764u, 0x58cbu, 0x9185ccfac360025auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.IVectorView_Contact(it) }
            }
        }
    }
    suspend fun getContactAsync(contactId: String): windows.applicationmodel.contacts.Contact? {
        val operation = memScoped {
            val h0 = hstringOf(contactId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactStore_8(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa1d09beeu, 0xc181u, 0x5419u, 0xbd148223b95f29a1uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.Contact(it) }
            }
        }
    }
    val changeTracker: windows.applicationmodel.contacts.ContactChangeTracker? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactStore2_6(query(this@ContactStore.ptr, guidOf(0x18ce1c22u, 0xebd5u, 0x4bfbu, 0xb6905f4f27c4f0e8uL)), out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactChangeTracker(it) }
    }
    fun onContactChanged(handler: (windows.applicationmodel.contacts.ContactStore?, windows.applicationmodel.contacts.ContactChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@ContactStore.ptr, guidOf(0x18ce1c22u, 0xebd5u, 0x4bfbu, 0xb6905f4f27c4f0e8uL)), 7, 8, delegate2(guidOf(0x5da35e68u, 0x7513u, 0x5eadu, 0xaad4cdd3de4e5ae7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.contacts.ContactStore(it) }
            val p1 = lent(a1) { windows.applicationmodel.contacts.ContactChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val aggregateContactManager: windows.applicationmodel.contacts.AggregateContactManager? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactStore2_9(query(this@ContactStore.ptr, guidOf(0x18ce1c22u, 0xebd5u, 0x4bfbu, 0xb6905f4f27c4f0e8uL)), out.ptr))
        out.value?.let { windows.applicationmodel.contacts.AggregateContactManager(it) }
    }
    suspend fun findContactListsAsync(): windows.applicationmodel.contacts.IVectorView_ContactList? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactStore2_10(query(this@ContactStore.ptr, guidOf(0x18ce1c22u, 0xebd5u, 0x4bfbu, 0xb6905f4f27c4f0e8uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xeaafaa0fu, 0x472bu, 0x5cb1u, 0xad7aad9fd505e2c5uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.IVectorView_ContactList(it) }
            }
        }
    }
    suspend fun getContactListAsync(contactListId: String): windows.applicationmodel.contacts.ContactList? {
        val operation = memScoped {
            val h0 = hstringOf(contactListId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactStore2_11(query(this@ContactStore.ptr, guidOf(0x18ce1c22u, 0xebd5u, 0x4bfbu, 0xb6905f4f27c4f0e8uL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd4678af2u, 0x2cc4u, 0x5890u, 0xb3a203a5ab7bb8f8uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.ContactList(it) }
            }
        }
    }
    suspend fun createContactListAsync(displayName: String): windows.applicationmodel.contacts.ContactList? {
        val operation = memScoped {
            val h0 = hstringOf(displayName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactStore2_12(query(this@ContactStore.ptr, guidOf(0x18ce1c22u, 0xebd5u, 0x4bfbu, 0xb6905f4f27c4f0e8uL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd4678af2u, 0x2cc4u, 0x5890u, 0xb3a203a5ab7bb8f8uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.ContactList(it) }
            }
        }
    }
    suspend fun getMeContactAsync(): windows.applicationmodel.contacts.Contact? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactStore2_13(query(this@ContactStore.ptr, guidOf(0x18ce1c22u, 0xebd5u, 0x4bfbu, 0xb6905f4f27c4f0e8uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa1d09beeu, 0xc181u, 0x5419u, 0xbd148223b95f29a1uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.Contact(it) }
            }
        }
    }
    fun getContactReader(): windows.applicationmodel.contacts.ContactReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactStore2_14(query(this@ContactStore.ptr, guidOf(0x18ce1c22u, 0xebd5u, 0x4bfbu, 0xb6905f4f27c4f0e8uL)), out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactReader(it) }
    }
    fun getContactReader(options: windows.applicationmodel.contacts.ContactQueryOptions?): windows.applicationmodel.contacts.ContactReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactStore2_15(query(this@ContactStore.ptr, guidOf(0x18ce1c22u, 0xebd5u, 0x4bfbu, 0xb6905f4f27c4f0e8uL)), options?.ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactReader(it) }
    }
    suspend fun createContactListAsync(displayName: String, userDataAccountId: String): windows.applicationmodel.contacts.ContactList? {
        val operation = memScoped {
            val h0 = hstringOf(displayName)
            val h1 = hstringOf(userDataAccountId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactStore2_16(query(this@ContactStore.ptr, guidOf(0x18ce1c22u, 0xebd5u, 0x4bfbu, 0xb6905f4f27c4f0e8uL)), h0, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd4678af2u, 0x2cc4u, 0x5890u, 0xb3a203a5ab7bb8f8uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.ContactList(it) }
            }
        }
    }
    fun getChangeTracker(identity: String): windows.applicationmodel.contacts.ContactChangeTracker? = memScoped {
        val h0 = hstringOf(identity)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactStore3_6(query(this@ContactStore.ptr, guidOf(0xcb882c6cu, 0x4eu, 0x4050u, 0x87f0840407ee6818uL)), h0, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactChangeTracker(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c220b10u, 0x3a6cu, 0x4293u, 0xb9bcfe987f6e0d52uL)
    }
}

object ContactStoreAccessType {
    const val AppContactsReadWrite: Int = 0
    const val AllContactsReadOnly: Int = 1
    const val AllContactsReadWrite: Int = 2
}

class ContactStoreNotificationTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xabb298d6u, 0x878au, 0x4f8bu, 0xa9ce46bb7d1c84ceuL)
    }
}

private fun abiIContactWebsite_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactWebsite_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactWebsite_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactWebsite_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactWebsite2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactWebsite2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactWebsite(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Contacts.ContactWebsite"))
    var uri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactWebsite_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIContactWebsite_7(ptr, value?.ptr))
        }
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactWebsite_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactWebsite_9(ptr, h0))
        }
    var rawValue: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactWebsite2_6(query(this@ContactWebsite.ptr, guidOf(0xf87ee91eu, 0x5647u, 0x4068u, 0xbb5e4b6f437ce308uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContactWebsite2_7(query(this@ContactWebsite.ptr, guidOf(0xf87ee91eu, 0x5647u, 0x4068u, 0xbb5e4b6f437ce308uL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f130176u, 0xdc1bu, 0x4055u, 0xad66652f39d990e8uL)
    }
}

private fun abiIFullContactCardOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFullContactCardOptions_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class FullContactCardOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Contacts.FullContactCardOptions"))
    var desiredRemainingView: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFullContactCardOptions_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIFullContactCardOptions_7(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8744436cu, 0x5cf9u, 0x4683u, 0xbdcaa1fdebf8dbceuL)
    }
}

class IContactField(ptr: COpaquePointer) : Inspectable(ptr) {
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContactField_6(ptr, out.ptr))
        out.value
    }
    val category: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContactField_7(ptr, out.ptr))
        out.value
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactField_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val value: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactField_9(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb176486au, 0xd293u, 0x492cu, 0xa058db575b3e3c0fuL)
    }
}

class IContactFieldFactory(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createField(value0: String, type: Int): windows.applicationmodel.contacts.ContactField? = memScoped {
        val h0 = hstringOf(value0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactFieldFactory_6(ptr, h0, type, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactField(it) }
    }
    fun createField(value0: String, type: Int, category: Int): windows.applicationmodel.contacts.ContactField? = memScoped {
        val h0 = hstringOf(value0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactFieldFactory_7(ptr, h0, type, category, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactField(it) }
    }
    fun createField(name: String, value0: String, type: Int, category: Int): windows.applicationmodel.contacts.ContactField? = memScoped {
        val h0 = hstringOf(name)
        val h1 = hstringOf(value0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactFieldFactory_8(ptr, h0, h1, type, category, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactField(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85e2913fu, 0xe4au, 0x4a3eu, 0x8994406ae7ed646euL)
    }
}

class IContactInstantMessageFieldFactory(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createInstantMessage(userName: String): windows.applicationmodel.contacts.ContactInstantMessageField? = memScoped {
        val h0 = hstringOf(userName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactInstantMessageFieldFactory_6(ptr, h0, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactInstantMessageField(it) }
    }
    fun createInstantMessage(userName: String, category: Int): windows.applicationmodel.contacts.ContactInstantMessageField? = memScoped {
        val h0 = hstringOf(userName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactInstantMessageFieldFactory_7(ptr, h0, category, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactInstantMessageField(it) }
    }
    fun createInstantMessage(userName: String, category: Int, service: String, displayText: String, verb: windows.foundation.Uri?): windows.applicationmodel.contacts.ContactInstantMessageField? = memScoped {
        val h0 = hstringOf(userName)
        val h2 = hstringOf(service)
        val h3 = hstringOf(displayText)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactInstantMessageFieldFactory_8(ptr, h0, category, h2, h3, verb?.ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactInstantMessageField(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xba0b6794u, 0x91a3u, 0x4bb2u, 0xb1b969a5dff0ba09uL)
    }
}

class IContactLocationFieldFactory(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createLocation(unstructuredAddress: String): windows.applicationmodel.contacts.ContactLocationField? = memScoped {
        val h0 = hstringOf(unstructuredAddress)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactLocationFieldFactory_6(ptr, h0, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactLocationField(it) }
    }
    fun createLocation(unstructuredAddress: String, category: Int): windows.applicationmodel.contacts.ContactLocationField? = memScoped {
        val h0 = hstringOf(unstructuredAddress)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactLocationFieldFactory_7(ptr, h0, category, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactLocationField(it) }
    }
    fun createLocation(unstructuredAddress: String, category: Int, street: String, city: String, region: String, country: String, postalCode: String): windows.applicationmodel.contacts.ContactLocationField? = memScoped {
        val h0 = hstringOf(unstructuredAddress)
        val h2 = hstringOf(street)
        val h3 = hstringOf(city)
        val h4 = hstringOf(region)
        val h5 = hstringOf(country)
        val h6 = hstringOf(postalCode)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactLocationFieldFactory_8(ptr, h0, category, h2, h3, h4, h5, h6, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactLocationField(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf79932d7u, 0x2fdfu, 0x43feu, 0x8f1841897390bcfeuL)
    }
}

private fun abiIKnownContactFieldStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownContactFieldStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownContactFieldStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownContactFieldStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownContactFieldStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIKnownContactFieldStatics_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class KnownContactField(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val email: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownContactFieldStatics_6(factory("Windows.ApplicationModel.Contacts.KnownContactField", guidOf(0x2e0e1b12u, 0xd627u, 0x4fcau, 0xbad41faf168c7d14uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val phoneNumber: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownContactFieldStatics_7(factory("Windows.ApplicationModel.Contacts.KnownContactField", guidOf(0x2e0e1b12u, 0xd627u, 0x4fcau, 0xbad41faf168c7d14uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val location: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownContactFieldStatics_8(factory("Windows.ApplicationModel.Contacts.KnownContactField", guidOf(0x2e0e1b12u, 0xd627u, 0x4fcau, 0xbad41faf168c7d14uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val instantMessage: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownContactFieldStatics_9(factory("Windows.ApplicationModel.Contacts.KnownContactField", guidOf(0x2e0e1b12u, 0xd627u, 0x4fcau, 0xbad41faf168c7d14uL)), out.ptr))
            takeHstring(out.value)
        }
    
        fun convertNameToType(name: String): Int = memScoped {
            val h0 = hstringOf(name)
            val out = alloc<IntVar>()
            checkHresult(abiIKnownContactFieldStatics_10(factory("Windows.ApplicationModel.Contacts.KnownContactField", guidOf(0x2e0e1b12u, 0xd627u, 0x4fcau, 0xbad41faf168c7d14uL)), h0, out.ptr))
            out.value
        }
    
        fun convertTypeToName(type: Int): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownContactFieldStatics_11(factory("Windows.ApplicationModel.Contacts.KnownContactField", guidOf(0x2e0e1b12u, 0xd627u, 0x4fcau, 0xbad41faf168c7d14uL)), type, out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIPinnedContactIdsQueryResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PinnedContactIdsQueryResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val contactIds: windows.applicationmodel.contacts.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPinnedContactIdsQueryResult_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IVector_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d9b2552u, 0x1579u, 0x4ddcu, 0x871fa30a3aea9ba1uL)
    }
}

private fun abiIPinnedContactManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPinnedContactManager_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPinnedContactManager_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIPinnedContactManager_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

val IID_IIterable_Contact: CValue<GUID> get() = guidOf(0x63319996u, 0x7e0fu, 0x552eu, 0x872b7b9adb1f4997uL)

val IID_IIterator_Contact: CValue<GUID> get() = guidOf(0xa572c173u, 0x800au, 0x58bbu, 0xab24179959df2813uL)

private fun abiIIterator_1_6_2223(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_2224(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_2225(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_Contact(ptr: COpaquePointer) : ComIterator<windows.applicationmodel.contacts.Contact?>(ptr) {
    override val current: windows.applicationmodel.contacts.Contact? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_2223(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.Contact(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_2224(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_2225(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa572c173u, 0x800au, 0x58bbu, 0xab24179959df2813uL)
    }
}

private fun abiIIterable_1_6_2226(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_Contact(ptr: COpaquePointer) : ComIterable<windows.applicationmodel.contacts.Contact?>(ptr) {
    override fun first(): windows.applicationmodel.contacts.IIterator_Contact? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_2226(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.IIterator_Contact(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x63319996u, 0x7e0fu, 0x552eu, 0x872b7b9adb1f4997uL)
    }
}

private fun abiIPinnedContactManager_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIPinnedContactManager_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIPinnedContactManager_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_PinnedContactIdsQueryResult: CValue<GUID> get() = guidOf(0x31adb6cu, 0x3aa3u, 0x5b09u, 0xa8fb92ea0145dc40uL)

private fun abiIPinnedContactManager_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPinnedContactManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPinnedContactManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPinnedContactManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PinnedContactManager(ptr: COpaquePointer) : Inspectable(ptr) {
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPinnedContactManager_6(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    fun isPinSurfaceSupported(surface: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPinnedContactManager_7(ptr, surface, out.ptr))
        out.value.toInt() != 0
    }
    fun isContactPinned(contact: windows.applicationmodel.contacts.Contact?, surface: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPinnedContactManager_8(ptr, contact?.ptr, surface, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun requestPinContactAsync(contact: windows.applicationmodel.contacts.Contact?, surface: Int): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPinnedContactManager_9(ptr, contact?.ptr, surface, out.ptr))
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
    suspend fun requestPinContactsAsync(contacts: Inspectable?, surface: Int): Boolean {
        val operation = memScoped {
            val q0 = contacts?.let { query(it.ptr, guidOf(0x63319996u, 0x7e0fu, 0x552eu, 0x872b7b9adb1f4997uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPinnedContactManager_10(ptr, q0, surface, out.ptr))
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
    suspend fun requestUnpinContactAsync(contact: windows.applicationmodel.contacts.Contact?, surface: Int): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPinnedContactManager_11(ptr, contact?.ptr, surface, out.ptr))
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
    fun signalContactActivity(contact: windows.applicationmodel.contacts.Contact?): Unit = memScoped {
        checkHresult(abiIPinnedContactManager_12(ptr, contact?.ptr))
        Unit
    }
    suspend fun getPinnedContactIdsAsync(): windows.applicationmodel.contacts.PinnedContactIdsQueryResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPinnedContactManager_13(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x930a23a2u, 0x28cfu, 0x5606u, 0x82f165dfee228735uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.PinnedContactIdsQueryResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfcbc740cu, 0xe1d6u, 0x45c3u, 0xb8b6a35604e167a0uL)
        fun getDefault(): windows.applicationmodel.contacts.PinnedContactManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPinnedContactManagerStatics_6(factory("Windows.ApplicationModel.Contacts.PinnedContactManager", guidOf(0xf65ccc7eu, 0xfdf9u, 0x486au, 0xace9bc311d0ae7f0uL)), out.ptr))
            out.value?.let { windows.applicationmodel.contacts.PinnedContactManager(it) }
        }
    
        fun getForUser(user: windows.system.User?): windows.applicationmodel.contacts.PinnedContactManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPinnedContactManagerStatics_7(factory("Windows.ApplicationModel.Contacts.PinnedContactManager", guidOf(0xf65ccc7eu, 0xfdf9u, 0x486au, 0xace9bc311d0ae7f0uL)), user?.ptr, out.ptr))
            out.value?.let { windows.applicationmodel.contacts.PinnedContactManager(it) }
        }
    
        fun isSupported(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIPinnedContactManagerStatics_8(factory("Windows.ApplicationModel.Contacts.PinnedContactManager", guidOf(0xf65ccc7eu, 0xfdf9u, 0x486au, 0xace9bc311d0ae7f0uL)), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

object PinnedContactSurface {
    const val StartMenu: Int = 0
    const val Taskbar: Int = 1
}

