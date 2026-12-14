@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.email.dataprovider

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIEmailDataProviderConnection_36(self: COpaquePointer?): Int = method(self, 36).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class EmailDataProviderConnection(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onMailboxSyncRequested(handler: (windows.applicationmodel.email.dataprovider.EmailDataProviderConnection?, windows.applicationmodel.email.dataprovider.EmailMailboxSyncManagerSyncRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xb65fc3ecu, 0x9476u, 0x51c4u, 0xba701505d79826b9uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.email.dataprovider.EmailDataProviderConnection(it) }
            val p1 = lent(a1) { windows.applicationmodel.email.dataprovider.EmailMailboxSyncManagerSyncRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDownloadMessageRequested(handler: (windows.applicationmodel.email.dataprovider.EmailDataProviderConnection?, windows.applicationmodel.email.dataprovider.EmailMailboxDownloadMessageRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xe1b59b2fu, 0xddd5u, 0x5159u, 0xae9a14a866912095uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.email.dataprovider.EmailDataProviderConnection(it) }
            val p1 = lent(a1) { windows.applicationmodel.email.dataprovider.EmailMailboxDownloadMessageRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDownloadAttachmentRequested(handler: (windows.applicationmodel.email.dataprovider.EmailDataProviderConnection?, windows.applicationmodel.email.dataprovider.EmailMailboxDownloadAttachmentRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xd2e92019u, 0xb997u, 0x5cd6u, 0x8f884dbc6f969f15uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.email.dataprovider.EmailDataProviderConnection(it) }
            val p1 = lent(a1) { windows.applicationmodel.email.dataprovider.EmailMailboxDownloadAttachmentRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCreateFolderRequested(handler: (windows.applicationmodel.email.dataprovider.EmailDataProviderConnection?, windows.applicationmodel.email.dataprovider.EmailMailboxCreateFolderRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x8c7db52du, 0x496eu, 0x5419u, 0xbd78b8b657cf4e66uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.email.dataprovider.EmailDataProviderConnection(it) }
            val p1 = lent(a1) { windows.applicationmodel.email.dataprovider.EmailMailboxCreateFolderRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDeleteFolderRequested(handler: (windows.applicationmodel.email.dataprovider.EmailDataProviderConnection?, windows.applicationmodel.email.dataprovider.EmailMailboxDeleteFolderRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0xd962a9b6u, 0xbbb4u, 0x5d82u, 0x84b48f703bf3086fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.email.dataprovider.EmailDataProviderConnection(it) }
            val p1 = lent(a1) { windows.applicationmodel.email.dataprovider.EmailMailboxDeleteFolderRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onEmptyFolderRequested(handler: (windows.applicationmodel.email.dataprovider.EmailDataProviderConnection?, windows.applicationmodel.email.dataprovider.EmailMailboxEmptyFolderRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0x9a851b84u, 0xbcb1u, 0x5121u, 0xab613efe568f683duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.email.dataprovider.EmailDataProviderConnection(it) }
            val p1 = lent(a1) { windows.applicationmodel.email.dataprovider.EmailMailboxEmptyFolderRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onMoveFolderRequested(handler: (windows.applicationmodel.email.dataprovider.EmailDataProviderConnection?, windows.applicationmodel.email.dataprovider.EmailMailboxMoveFolderRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 18, 19, delegate2(guidOf(0x2c6bf2c8u, 0x42f3u, 0x523du, 0x80db170e4fb1567fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.email.dataprovider.EmailDataProviderConnection(it) }
            val p1 = lent(a1) { windows.applicationmodel.email.dataprovider.EmailMailboxMoveFolderRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUpdateMeetingResponseRequested(handler: (windows.applicationmodel.email.dataprovider.EmailDataProviderConnection?, windows.applicationmodel.email.dataprovider.EmailMailboxUpdateMeetingResponseRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 20, 21, delegate2(guidOf(0x3274fbfdu, 0xc10au, 0x5b30u, 0xadea2b4b860b4a0duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.email.dataprovider.EmailDataProviderConnection(it) }
            val p1 = lent(a1) { windows.applicationmodel.email.dataprovider.EmailMailboxUpdateMeetingResponseRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onForwardMeetingRequested(handler: (windows.applicationmodel.email.dataprovider.EmailDataProviderConnection?, windows.applicationmodel.email.dataprovider.EmailMailboxForwardMeetingRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 22, 23, delegate2(guidOf(0x9d6a017fu, 0x5a70u, 0x5d83u, 0xa680d2806748ca0buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.email.dataprovider.EmailDataProviderConnection(it) }
            val p1 = lent(a1) { windows.applicationmodel.email.dataprovider.EmailMailboxForwardMeetingRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onProposeNewTimeForMeetingRequested(handler: (windows.applicationmodel.email.dataprovider.EmailDataProviderConnection?, windows.applicationmodel.email.dataprovider.EmailMailboxProposeNewTimeForMeetingRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 24, 25, delegate2(guidOf(0x309d8bdeu, 0x1e60u, 0x524bu, 0x828c5a3d64a672aauL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.email.dataprovider.EmailDataProviderConnection(it) }
            val p1 = lent(a1) { windows.applicationmodel.email.dataprovider.EmailMailboxProposeNewTimeForMeetingRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSetAutoReplySettingsRequested(handler: (windows.applicationmodel.email.dataprovider.EmailDataProviderConnection?, windows.applicationmodel.email.dataprovider.EmailMailboxSetAutoReplySettingsRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 26, 27, delegate2(guidOf(0xaa4f8fb3u, 0x5e0u, 0x54e6u, 0xafaca28e853e756euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.email.dataprovider.EmailDataProviderConnection(it) }
            val p1 = lent(a1) { windows.applicationmodel.email.dataprovider.EmailMailboxSetAutoReplySettingsRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onGetAutoReplySettingsRequested(handler: (windows.applicationmodel.email.dataprovider.EmailDataProviderConnection?, windows.applicationmodel.email.dataprovider.EmailMailboxGetAutoReplySettingsRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 28, 29, delegate2(guidOf(0x587c6f92u, 0xa969u, 0x57b3u, 0x895f9a06b3650d3auL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.email.dataprovider.EmailDataProviderConnection(it) }
            val p1 = lent(a1) { windows.applicationmodel.email.dataprovider.EmailMailboxGetAutoReplySettingsRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onResolveRecipientsRequested(handler: (windows.applicationmodel.email.dataprovider.EmailDataProviderConnection?, windows.applicationmodel.email.dataprovider.EmailMailboxResolveRecipientsRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 30, 31, delegate2(guidOf(0xec14e586u, 0xe4fbu, 0x5fc0u, 0x91fc931ce17a3fc3uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.email.dataprovider.EmailDataProviderConnection(it) }
            val p1 = lent(a1) { windows.applicationmodel.email.dataprovider.EmailMailboxResolveRecipientsRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onValidateCertificatesRequested(handler: (windows.applicationmodel.email.dataprovider.EmailDataProviderConnection?, windows.applicationmodel.email.dataprovider.EmailMailboxValidateCertificatesRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 32, 33, delegate2(guidOf(0xde2625f7u, 0xe16fu, 0x512eu, 0xa8c6b7445532bcc6uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.email.dataprovider.EmailDataProviderConnection(it) }
            val p1 = lent(a1) { windows.applicationmodel.email.dataprovider.EmailMailboxValidateCertificatesRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onServerSearchReadBatchRequested(handler: (windows.applicationmodel.email.dataprovider.EmailDataProviderConnection?, windows.applicationmodel.email.dataprovider.EmailMailboxServerSearchReadBatchRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 34, 35, delegate2(guidOf(0xf8bf9067u, 0x7d11u, 0x56a0u, 0xa303163435c14016uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.email.dataprovider.EmailDataProviderConnection(it) }
            val p1 = lent(a1) { windows.applicationmodel.email.dataprovider.EmailMailboxServerSearchReadBatchRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIEmailDataProviderConnection_36(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b9c9dc7u, 0x37b2u, 0x4bf0u, 0xae307b644a1c96e1uL)
    }
}

private fun abiIEmailDataProviderTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailDataProviderTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val connection: windows.applicationmodel.email.dataprovider.EmailDataProviderConnection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailDataProviderTriggerDetails_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.dataprovider.EmailDataProviderConnection(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f3e4e50u, 0x341eu, 0x45f3u, 0xbba084a005e1319auL)
    }
}

private fun abiIEmailMailboxCreateFolderRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxCreateFolderRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxCreateFolderRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxCreateFolderRequest_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEmailMailboxCreateFolderRequest_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class EmailMailboxCreateFolderRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val emailMailboxId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxCreateFolderRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val parentFolderId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxCreateFolderRequest_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxCreateFolderRequest_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun reportCompletedAsync(folder: windows.applicationmodel.email.EmailFolder?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailboxCreateFolderRequest_9(ptr, folder?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(status: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailboxCreateFolderRequest_10(ptr, status, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x184d3775u, 0xc921u, 0x4c39u, 0xa309e16c9f22b04buL)
    }
}

private fun abiIEmailMailboxCreateFolderRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxCreateFolderRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxCreateFolderRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.email.dataprovider.EmailMailboxCreateFolderRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxCreateFolderRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.dataprovider.EmailMailboxCreateFolderRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxCreateFolderRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3e4c02cu, 0x241cu, 0x4ea9u, 0xa68fff20bc5afc85uL)
    }
}

private fun abiIEmailMailboxDeleteFolderRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxDeleteFolderRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxDeleteFolderRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxDeleteFolderRequest_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class EmailMailboxDeleteFolderRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val emailMailboxId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxDeleteFolderRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val emailFolderId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxDeleteFolderRequest_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun reportCompletedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailboxDeleteFolderRequest_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(status: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailboxDeleteFolderRequest_9(ptr, status, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9469e88au, 0xa931u, 0x4779u, 0x923d09a3ea292e29uL)
    }
}

private fun abiIEmailMailboxDeleteFolderRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxDeleteFolderRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxDeleteFolderRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.email.dataprovider.EmailMailboxDeleteFolderRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxDeleteFolderRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.dataprovider.EmailMailboxDeleteFolderRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxDeleteFolderRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb4d32d06u, 0x2332u, 0x4678u, 0x837828b579336846uL)
    }
}

private fun abiIEmailMailboxDownloadAttachmentRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxDownloadAttachmentRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxDownloadAttachmentRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxDownloadAttachmentRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxDownloadAttachmentRequest_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxDownloadAttachmentRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val emailMailboxId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxDownloadAttachmentRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val emailMessageId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxDownloadAttachmentRequest_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val emailAttachmentId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxDownloadAttachmentRequest_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun reportCompletedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailboxDownloadAttachmentRequest_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailboxDownloadAttachmentRequest_10(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb1dbbb4u, 0x750cu, 0x48e1u, 0xbce48d589684ffbcuL)
    }
}

private fun abiIEmailMailboxDownloadAttachmentRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxDownloadAttachmentRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxDownloadAttachmentRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.email.dataprovider.EmailMailboxDownloadAttachmentRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxDownloadAttachmentRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.dataprovider.EmailMailboxDownloadAttachmentRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxDownloadAttachmentRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xccddc46du, 0xffa8u, 0x4877u, 0x9f9dfed7bcaf4104uL)
    }
}

private fun abiIEmailMailboxDownloadMessageRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxDownloadMessageRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxDownloadMessageRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxDownloadMessageRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxDownloadMessageRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val emailMailboxId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxDownloadMessageRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val emailMessageId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxDownloadMessageRequest_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun reportCompletedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailboxDownloadMessageRequest_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailboxDownloadMessageRequest_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x497b4187u, 0x5b4du, 0x4b23u, 0x816cf3842beb753euL)
    }
}

private fun abiIEmailMailboxDownloadMessageRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxDownloadMessageRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxDownloadMessageRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.email.dataprovider.EmailMailboxDownloadMessageRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxDownloadMessageRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.dataprovider.EmailMailboxDownloadMessageRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxDownloadMessageRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x470409adu, 0xd0a0u, 0x4a5bu, 0xbb2a37621039c53euL)
    }
}

private fun abiIEmailMailboxEmptyFolderRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxEmptyFolderRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxEmptyFolderRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxEmptyFolderRequest_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class EmailMailboxEmptyFolderRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val emailMailboxId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxEmptyFolderRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val emailFolderId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxEmptyFolderRequest_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun reportCompletedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailboxEmptyFolderRequest_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(status: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailboxEmptyFolderRequest_9(ptr, status, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfe4b03abu, 0xf86du, 0x46d9u, 0xb4cebc8a6d9e9268uL)
    }
}

private fun abiIEmailMailboxEmptyFolderRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxEmptyFolderRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxEmptyFolderRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.email.dataprovider.EmailMailboxEmptyFolderRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxEmptyFolderRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.dataprovider.EmailMailboxEmptyFolderRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxEmptyFolderRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7183f484u, 0x985au, 0x4ac0u, 0xb33fee0e2627a3c0uL)
    }
}

private fun abiIEmailMailboxForwardMeetingRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxForwardMeetingRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_EmailRecipient: CValue<GUID> get() = guidOf(0xf6d6af60u, 0xf11au, 0x5c03u, 0x80cc473407a5aabfuL)

private fun abiIVectorView_1_6_3110(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_3111(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_EmailRecipient(ptr: COpaquePointer) : ComVector<windows.applicationmodel.email.EmailRecipient?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.email.EmailRecipient? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_3110(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailRecipient(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_3111(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6d6af60u, 0xf11au, 0x5c03u, 0x80cc473407a5aabfuL)
    }
}

private fun abiIEmailMailboxForwardMeetingRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxForwardMeetingRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxForwardMeetingRequest_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxForwardMeetingRequest_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxForwardMeetingRequest_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxForwardMeetingRequest_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxForwardMeetingRequest_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxForwardMeetingRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val emailMailboxId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxForwardMeetingRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val emailMessageId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxForwardMeetingRequest_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val recipients: windows.applicationmodel.email.dataprovider.IVectorView_EmailRecipient? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxForwardMeetingRequest_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.dataprovider.IVectorView_EmailRecipient(it) }
    }
    val subject: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxForwardMeetingRequest_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val forwardHeaderType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEmailMailboxForwardMeetingRequest_10(ptr, out.ptr))
        out.value
    }
    val forwardHeader: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxForwardMeetingRequest_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val comment: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxForwardMeetingRequest_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun reportCompletedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailboxForwardMeetingRequest_13(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailboxForwardMeetingRequest_14(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x616d6af1u, 0x70d4u, 0x4832u, 0xb869b80542ae9be8uL)
    }
}

private fun abiIEmailMailboxForwardMeetingRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxForwardMeetingRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxForwardMeetingRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.email.dataprovider.EmailMailboxForwardMeetingRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxForwardMeetingRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.dataprovider.EmailMailboxForwardMeetingRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxForwardMeetingRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2bd8f33au, 0x2974u, 0x4759u, 0xa5a558f44d3c0275uL)
    }
}

private fun abiIEmailMailboxGetAutoReplySettingsRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxGetAutoReplySettingsRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxGetAutoReplySettingsRequest_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEmailMailboxGetAutoReplySettingsRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxGetAutoReplySettingsRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val emailMailboxId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxGetAutoReplySettingsRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val requestedFormat: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEmailMailboxGetAutoReplySettingsRequest_7(ptr, out.ptr))
        out.value
    }
    suspend fun reportCompletedAsync(autoReplySettings: windows.applicationmodel.email.EmailMailboxAutoReplySettings?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailboxGetAutoReplySettingsRequest_8(ptr, autoReplySettings?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailboxGetAutoReplySettingsRequest_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b380789u, 0x1e88u, 0x4e01u, 0x84cc1386ad9a2c2fuL)
    }
}

private fun abiIEmailMailboxGetAutoReplySettingsRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxGetAutoReplySettingsRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxGetAutoReplySettingsRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.email.dataprovider.EmailMailboxGetAutoReplySettingsRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxGetAutoReplySettingsRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.dataprovider.EmailMailboxGetAutoReplySettingsRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxGetAutoReplySettingsRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd79f55c2u, 0xfd45u, 0x4004u, 0x8a919bacf38b7022uL)
    }
}

private fun abiIEmailMailboxMoveFolderRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxMoveFolderRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxMoveFolderRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxMoveFolderRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxMoveFolderRequest_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxMoveFolderRequest_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxMoveFolderRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val emailMailboxId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxMoveFolderRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val emailFolderId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxMoveFolderRequest_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val newParentFolderId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxMoveFolderRequest_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val newFolderName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxMoveFolderRequest_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun reportCompletedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailboxMoveFolderRequest_10(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailboxMoveFolderRequest_11(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10ba2856u, 0x4a95u, 0x4068u, 0x91cc67cc7acf454fuL)
    }
}

private fun abiIEmailMailboxMoveFolderRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxMoveFolderRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxMoveFolderRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.email.dataprovider.EmailMailboxMoveFolderRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxMoveFolderRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.dataprovider.EmailMailboxMoveFolderRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxMoveFolderRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38623020u, 0x14bau, 0x4c88u, 0x86987239e3c8aaa7uL)
    }
}

private fun abiIEmailMailboxProposeNewTimeForMeetingRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxProposeNewTimeForMeetingRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxProposeNewTimeForMeetingRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxProposeNewTimeForMeetingRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxProposeNewTimeForMeetingRequest_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxProposeNewTimeForMeetingRequest_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxProposeNewTimeForMeetingRequest_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxProposeNewTimeForMeetingRequest_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxProposeNewTimeForMeetingRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val emailMailboxId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxProposeNewTimeForMeetingRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val emailMessageId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxProposeNewTimeForMeetingRequest_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val newStartTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIEmailMailboxProposeNewTimeForMeetingRequest_8(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val newDuration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIEmailMailboxProposeNewTimeForMeetingRequest_9(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val subject: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxProposeNewTimeForMeetingRequest_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val comment: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxProposeNewTimeForMeetingRequest_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun reportCompletedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailboxProposeNewTimeForMeetingRequest_12(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailboxProposeNewTimeForMeetingRequest_13(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5aeff152u, 0x9799u, 0x4f9fu, 0xa399ff07f3eef04euL)
    }
}

private fun abiIEmailMailboxProposeNewTimeForMeetingRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxProposeNewTimeForMeetingRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxProposeNewTimeForMeetingRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.email.dataprovider.EmailMailboxProposeNewTimeForMeetingRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxProposeNewTimeForMeetingRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.dataprovider.EmailMailboxProposeNewTimeForMeetingRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxProposeNewTimeForMeetingRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb480b98u, 0x33adu, 0x4a67u, 0x82510f9c249b6a20uL)
    }
}

private fun abiIEmailMailboxResolveRecipientsRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_3110(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_3111(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIEmailMailboxResolveRecipientsRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_EmailRecipientResolutionResult: CValue<GUID> get() = guidOf(0xcae3c1c4u, 0xc689u, 0x5787u, 0x976f1a158ffdd16buL)

val IID_IIterator_EmailRecipientResolutionResult: CValue<GUID> get() = guidOf(0x5c040cd6u, 0x9593u, 0x5e74u, 0x9a5e7284cd1b7200uL)

private fun abiIIterator_1_6_3147(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_3148(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_3149(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_EmailRecipientResolutionResult(ptr: COpaquePointer) : ComIterator<windows.applicationmodel.email.EmailRecipientResolutionResult?>(ptr) {
    override val current: windows.applicationmodel.email.EmailRecipientResolutionResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_3147(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailRecipientResolutionResult(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_3148(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_3149(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c040cd6u, 0x9593u, 0x5e74u, 0x9a5e7284cd1b7200uL)
    }
}

private fun abiIIterable_1_6_3150(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_EmailRecipientResolutionResult(ptr: COpaquePointer) : ComIterable<windows.applicationmodel.email.EmailRecipientResolutionResult?>(ptr) {
    override fun first(): windows.applicationmodel.email.dataprovider.IIterator_EmailRecipientResolutionResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_3150(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.dataprovider.IIterator_EmailRecipientResolutionResult(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcae3c1c4u, 0xc689u, 0x5787u, 0x976f1a158ffdd16buL)
    }
}

private fun abiIEmailMailboxResolveRecipientsRequest_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEmailMailboxResolveRecipientsRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxResolveRecipientsRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val emailMailboxId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxResolveRecipientsRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val recipients: windows.applicationmodel.email.dataprovider.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxResolveRecipientsRequest_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.dataprovider.IVectorView_String(it) }
    }
    suspend fun reportCompletedAsync(resolutionResults: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = resolutionResults?.let { query(it.ptr, guidOf(0xcae3c1c4u, 0xc689u, 0x5787u, 0x976f1a158ffdd16buL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailboxResolveRecipientsRequest_8(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailboxResolveRecipientsRequest_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xefa4cf70u, 0x7b39u, 0x4c9bu, 0x811e41eaf43a332duL)
    }
}

private fun abiIEmailMailboxResolveRecipientsRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxResolveRecipientsRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxResolveRecipientsRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.email.dataprovider.EmailMailboxResolveRecipientsRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxResolveRecipientsRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.dataprovider.EmailMailboxResolveRecipientsRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxResolveRecipientsRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x260f9e02u, 0xb2cfu, 0x40f8u, 0x8c28e3ed43b1e89auL)
    }
}

private fun abiIEmailMailboxServerSearchReadBatchRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxServerSearchReadBatchRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxServerSearchReadBatchRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxServerSearchReadBatchRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxServerSearchReadBatchRequest_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxServerSearchReadBatchRequest_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEmailMailboxServerSearchReadBatchRequest_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxServerSearchReadBatchRequest_13(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class EmailMailboxServerSearchReadBatchRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val sessionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxServerSearchReadBatchRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val emailMailboxId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxServerSearchReadBatchRequest_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val emailFolderId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxServerSearchReadBatchRequest_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val options: windows.applicationmodel.email.EmailQueryOptions? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxServerSearchReadBatchRequest_9(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailQueryOptions(it) }
    }
    val suggestedBatchSize: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIEmailMailboxServerSearchReadBatchRequest_10(ptr, out.ptr))
        out.value
    }
    suspend fun saveMessageAsync(message: windows.applicationmodel.email.EmailMessage?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailboxServerSearchReadBatchRequest_11(ptr, message?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportCompletedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailboxServerSearchReadBatchRequest_12(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(batchStatus: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailboxServerSearchReadBatchRequest_13(ptr, batchStatus, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x90eebdfu, 0x5a96u, 0x41d3u, 0x8ad834912f9aa60euL)
    }
}

private fun abiIEmailMailboxServerSearchReadBatchRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxServerSearchReadBatchRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxServerSearchReadBatchRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.email.dataprovider.EmailMailboxServerSearchReadBatchRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxServerSearchReadBatchRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.dataprovider.EmailMailboxServerSearchReadBatchRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxServerSearchReadBatchRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x14101b4eu, 0xed9eu, 0x45d1u, 0xad7acc9b7f643ae2uL)
    }
}

private fun abiIEmailMailboxSetAutoReplySettingsRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxSetAutoReplySettingsRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxSetAutoReplySettingsRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxSetAutoReplySettingsRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxSetAutoReplySettingsRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val emailMailboxId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxSetAutoReplySettingsRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val autoReplySettings: windows.applicationmodel.email.EmailMailboxAutoReplySettings? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxSetAutoReplySettingsRequest_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailMailboxAutoReplySettings(it) }
    }
    suspend fun reportCompletedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailboxSetAutoReplySettingsRequest_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailboxSetAutoReplySettingsRequest_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75a422d0u, 0xa88eu, 0x4e54u, 0x8dc7c243186b774euL)
    }
}

private fun abiIEmailMailboxSetAutoReplySettingsRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxSetAutoReplySettingsRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxSetAutoReplySettingsRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.email.dataprovider.EmailMailboxSetAutoReplySettingsRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxSetAutoReplySettingsRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.dataprovider.EmailMailboxSetAutoReplySettingsRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxSetAutoReplySettingsRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9da11adu, 0xd7cau, 0x4087u, 0xac8653fa67f76246uL)
    }
}

private fun abiIEmailMailboxSyncManagerSyncRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxSyncManagerSyncRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxSyncManagerSyncRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxSyncManagerSyncRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val emailMailboxId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxSyncManagerSyncRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun reportCompletedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailboxSyncManagerSyncRequest_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailboxSyncManagerSyncRequest_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e10e8e4u, 0x7e67u, 0x405au, 0xb673dc60c91090fcuL)
    }
}

private fun abiIEmailMailboxSyncManagerSyncRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxSyncManagerSyncRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxSyncManagerSyncRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.email.dataprovider.EmailMailboxSyncManagerSyncRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxSyncManagerSyncRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.dataprovider.EmailMailboxSyncManagerSyncRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxSyncManagerSyncRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x439a031au, 0x8fccu, 0x4ae5u, 0xb9b5d434e0a65aa8uL)
    }
}

private fun abiIEmailMailboxUpdateMeetingResponseRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxUpdateMeetingResponseRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxUpdateMeetingResponseRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxUpdateMeetingResponseRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxUpdateMeetingResponseRequest_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxUpdateMeetingResponseRequest_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxUpdateMeetingResponseRequest_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxUpdateMeetingResponseRequest_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxUpdateMeetingResponseRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val emailMailboxId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxUpdateMeetingResponseRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val emailMessageId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxUpdateMeetingResponseRequest_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val response: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEmailMailboxUpdateMeetingResponseRequest_8(ptr, out.ptr))
        out.value
    }
    val subject: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxUpdateMeetingResponseRequest_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val comment: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxUpdateMeetingResponseRequest_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val sendUpdate: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMailboxUpdateMeetingResponseRequest_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun reportCompletedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailboxUpdateMeetingResponseRequest_12(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailboxUpdateMeetingResponseRequest_13(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b99ac93u, 0xb2cfu, 0x4888u, 0xba4f306b6b66df30uL)
    }
}

private fun abiIEmailMailboxUpdateMeetingResponseRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxUpdateMeetingResponseRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxUpdateMeetingResponseRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.email.dataprovider.EmailMailboxUpdateMeetingResponseRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxUpdateMeetingResponseRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.dataprovider.EmailMailboxUpdateMeetingResponseRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxUpdateMeetingResponseRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6898d761u, 0x56c9u, 0x4f17u, 0xbe3166fda94ba159uL)
    }
}

private fun abiIEmailMailboxValidateCertificatesRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_Certificate: CValue<GUID> get() = guidOf(0x963f7013u, 0x77c2u, 0x51c5u, 0x8038b5bcef633edbuL)

class IVectorView_Certificate(ptr: COpaquePointer) : ComVector<windows.security.cryptography.certificates.Certificate?>(ptr) {
    override operator fun get(index: UInt): windows.security.cryptography.certificates.Certificate? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_3110(ptr, index, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.Certificate(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_3111(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x963f7013u, 0x77c2u, 0x51c5u, 0x8038b5bcef633edbuL)
    }
}

private fun abiIEmailMailboxValidateCertificatesRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_EmailCertificateValidationStatus: CValue<GUID> get() = guidOf(0x7e326530u, 0x7449u, 0x51a7u, 0xb1bcc43533a78e06uL)

val IID_IIterator_EmailCertificateValidationStatus: CValue<GUID> get() = guidOf(0x1cfe3d41u, 0x16a5u, 0x5026u, 0xa6fe2cb0a303a605uL)

class IIterator_EmailCertificateValidationStatus(ptr: COpaquePointer) : ComIterator<Int>(ptr) {
    override val current: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIIterator_1_6_3147(ptr, out.ptr))
        out.value
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_3148(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_3149(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1cfe3d41u, 0x16a5u, 0x5026u, 0xa6fe2cb0a303a605uL)
    }
}

class IIterable_EmailCertificateValidationStatus(ptr: COpaquePointer) : ComIterable<Int>(ptr) {
    override fun first(): windows.applicationmodel.email.dataprovider.IIterator_EmailCertificateValidationStatus? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_3150(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.dataprovider.IIterator_EmailCertificateValidationStatus(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e326530u, 0x7449u, 0x51a7u, 0xb1bcc43533a78e06uL)
    }
}

private fun abiIEmailMailboxValidateCertificatesRequest_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEmailMailboxValidateCertificatesRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxValidateCertificatesRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val emailMailboxId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxValidateCertificatesRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val certificates: windows.applicationmodel.email.dataprovider.IVectorView_Certificate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxValidateCertificatesRequest_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.dataprovider.IVectorView_Certificate(it) }
    }
    suspend fun reportCompletedAsync(validationStatuses: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = validationStatuses?.let { query(it.ptr, guidOf(0x7e326530u, 0x7449u, 0x51a7u, 0xb1bcc43533a78e06uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailboxValidateCertificatesRequest_8(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailboxValidateCertificatesRequest_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa94d3931u, 0xe11au, 0x4f97u, 0xb81a187a70a8f41auL)
    }
}

private fun abiIEmailMailboxValidateCertificatesRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxValidateCertificatesRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxValidateCertificatesRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.email.dataprovider.EmailMailboxValidateCertificatesRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxValidateCertificatesRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.dataprovider.EmailMailboxValidateCertificatesRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxValidateCertificatesRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2583bf17u, 0x2ffu, 0x49feu, 0xa73c03f37566c691uL)
    }
}

