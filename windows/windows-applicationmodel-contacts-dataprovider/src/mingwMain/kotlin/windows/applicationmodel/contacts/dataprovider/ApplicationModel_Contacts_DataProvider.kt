@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.contacts.dataprovider

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIContactDataProviderConnection_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class ContactDataProviderConnection(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onSyncRequested(handler: (windows.applicationmodel.contacts.dataprovider.ContactDataProviderConnection?, windows.applicationmodel.contacts.dataprovider.ContactListSyncManagerSyncRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xbb9f410fu, 0xa739u, 0x5280u, 0x9bb7b6a938c7a620uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.contacts.dataprovider.ContactDataProviderConnection(it) }
            val p1 = lent(a1) { windows.applicationmodel.contacts.dataprovider.ContactListSyncManagerSyncRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onServerSearchReadBatchRequested(handler: (windows.applicationmodel.contacts.dataprovider.ContactDataProviderConnection?, windows.applicationmodel.contacts.dataprovider.ContactListServerSearchReadBatchRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xbaee1b2fu, 0xa5b6u, 0x5a03u, 0xae59fb18f3e025b7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.contacts.dataprovider.ContactDataProviderConnection(it) }
            val p1 = lent(a1) { windows.applicationmodel.contacts.dataprovider.ContactListServerSearchReadBatchRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIContactDataProviderConnection_10(ptr))
        Unit
    }
    fun onCreateOrUpdateContactRequested(handler: (windows.applicationmodel.contacts.dataprovider.ContactDataProviderConnection?, windows.applicationmodel.contacts.dataprovider.ContactListCreateOrUpdateContactRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@ContactDataProviderConnection.ptr, guidOf(0xa1d327b0u, 0x196cu, 0x4bfdu, 0x8f0fc68d67f249d3uL)), 6, 7, delegate2(guidOf(0x9b90aab6u, 0x7ba3u, 0x5169u, 0xb73c7e6413d2bd57uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.contacts.dataprovider.ContactDataProviderConnection(it) }
            val p1 = lent(a1) { windows.applicationmodel.contacts.dataprovider.ContactListCreateOrUpdateContactRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDeleteContactRequested(handler: (windows.applicationmodel.contacts.dataprovider.ContactDataProviderConnection?, windows.applicationmodel.contacts.dataprovider.ContactListDeleteContactRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@ContactDataProviderConnection.ptr, guidOf(0xa1d327b0u, 0x196cu, 0x4bfdu, 0x8f0fc68d67f249d3uL)), 8, 9, delegate2(guidOf(0x9ff3c767u, 0xb488u, 0x53e2u, 0xa49432706161ca01uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.contacts.dataprovider.ContactDataProviderConnection(it) }
            val p1 = lent(a1) { windows.applicationmodel.contacts.dataprovider.ContactListDeleteContactRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a398a52u, 0x8c9du, 0x4d6fu, 0xa4e0111e9a125a30uL)
    }
}

private fun abiIContactDataProviderTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactDataProviderTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val connection: windows.applicationmodel.contacts.dataprovider.ContactDataProviderConnection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactDataProviderTriggerDetails_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.dataprovider.ContactDataProviderConnection(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x527104beu, 0x3c62u, 0x43c8u, 0x9ae7db531685cd99uL)
    }
}

private fun abiIContactListCreateOrUpdateContactRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListCreateOrUpdateContactRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListCreateOrUpdateContactRequest_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactListCreateOrUpdateContactRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactListCreateOrUpdateContactRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val contactListId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListCreateOrUpdateContactRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val contact: windows.applicationmodel.contacts.Contact? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListCreateOrUpdateContactRequest_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.Contact(it) }
    }
    suspend fun reportCompletedAsync(createdOrUpdatedContact: windows.applicationmodel.contacts.Contact?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactListCreateOrUpdateContactRequest_8(ptr, createdOrUpdatedContact?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactListCreateOrUpdateContactRequest_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb4af411fu, 0xc849u, 0x47d0u, 0xb11991cf605b2f2auL)
    }
}

private fun abiIContactListCreateOrUpdateContactRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListCreateOrUpdateContactRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactListCreateOrUpdateContactRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.contacts.dataprovider.ContactListCreateOrUpdateContactRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListCreateOrUpdateContactRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.dataprovider.ContactListCreateOrUpdateContactRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListCreateOrUpdateContactRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x851c1690u, 0x1a51u, 0x4b0cu, 0xaeef1240ac5bed75uL)
    }
}

private fun abiIContactListDeleteContactRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListDeleteContactRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListDeleteContactRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListDeleteContactRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactListDeleteContactRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val contactListId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListDeleteContactRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val contactId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListDeleteContactRequest_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun reportCompletedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactListDeleteContactRequest_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactListDeleteContactRequest_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e114687u, 0xce03u, 0x4de5u, 0x85579ccf552d472auL)
    }
}

private fun abiIContactListDeleteContactRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListDeleteContactRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactListDeleteContactRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.contacts.dataprovider.ContactListDeleteContactRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListDeleteContactRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.dataprovider.ContactListDeleteContactRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListDeleteContactRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb22054a1u, 0xe8fau, 0x4db5u, 0x93892d12ee7d15eeuL)
    }
}

private fun abiIContactListServerSearchReadBatchRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListServerSearchReadBatchRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListServerSearchReadBatchRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListServerSearchReadBatchRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListServerSearchReadBatchRequest_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactListServerSearchReadBatchRequest_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListServerSearchReadBatchRequest_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class ContactListServerSearchReadBatchRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val sessionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListServerSearchReadBatchRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val contactListId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListServerSearchReadBatchRequest_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val options: windows.applicationmodel.contacts.ContactQueryOptions? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListServerSearchReadBatchRequest_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactQueryOptions(it) }
    }
    val suggestedBatchSize: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIContactListServerSearchReadBatchRequest_9(ptr, out.ptr))
        out.value
    }
    suspend fun saveContactAsync(contact: windows.applicationmodel.contacts.Contact?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactListServerSearchReadBatchRequest_10(ptr, contact?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportCompletedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactListServerSearchReadBatchRequest_11(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(batchStatus: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactListServerSearchReadBatchRequest_12(ptr, batchStatus, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xba776a97u, 0x4030u, 0x4925u, 0x9fb4143b295e653buL)
    }
}

private fun abiIContactListServerSearchReadBatchRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListServerSearchReadBatchRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactListServerSearchReadBatchRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.contacts.dataprovider.ContactListServerSearchReadBatchRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListServerSearchReadBatchRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.dataprovider.ContactListServerSearchReadBatchRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListServerSearchReadBatchRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a27e87bu, 0x69d7u, 0x4e4eu, 0x8042861cba61471euL)
    }
}

private fun abiIContactListSyncManagerSyncRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncManagerSyncRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncManagerSyncRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactListSyncManagerSyncRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val contactListId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListSyncManagerSyncRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun reportCompletedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactListSyncManagerSyncRequest_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactListSyncManagerSyncRequest_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c0e57a4u, 0xc4e7u, 0x4970u, 0x9a8f9a66a2bb6c1auL)
    }
}

private fun abiIContactListSyncManagerSyncRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactListSyncManagerSyncRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactListSyncManagerSyncRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.contacts.dataprovider.ContactListSyncManagerSyncRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListSyncManagerSyncRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.dataprovider.ContactListSyncManagerSyncRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactListSyncManagerSyncRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x158e4dacu, 0x446du, 0x4f10u, 0xafc202683ec533a6uL)
    }
}

