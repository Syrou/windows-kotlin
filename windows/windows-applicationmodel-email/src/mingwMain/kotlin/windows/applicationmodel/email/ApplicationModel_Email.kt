@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.email

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIEmailAttachment_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAttachment_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAttachment_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAttachment_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAttachment2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAttachment2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAttachment2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAttachment2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAttachment2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAttachment2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAttachment2_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIEmailAttachment2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAttachment2_14(self: COpaquePointer?, a0: ULong): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIEmailAttachment2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAttachment2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAttachment2_17(self: COpaquePointer?, a0: UByte): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEmailAttachment2_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAttachment2_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAttachmentFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIEmailAttachmentFactory2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class EmailAttachment(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Email.EmailAttachment"))
    constructor(fileName: String, data: Inspectable?) : this(newEmailAttachment0(fileName, data))
    constructor(fileName: String, data: Inspectable?, mimeType: String) : this(newEmailAttachment0(fileName, data, mimeType))
    var fileName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailAttachment_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIEmailAttachment_7(ptr, h0))
        }
    var data: windows.storage.streams.IRandomAccessStreamReference?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailAttachment_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
            checkHresult(abiIEmailAttachment_9(ptr, q0))
        }
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailAttachment2_6(query(this@EmailAttachment.ptr, guidOf(0x225f1070u, 0xb0ffu, 0x4571u, 0x9d54a706c48d55c6uL)), out.ptr))
        takeHstring(out.value)
    }
    var contentId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailAttachment2_7(query(this@EmailAttachment.ptr, guidOf(0x225f1070u, 0xb0ffu, 0x4571u, 0x9d54a706c48d55c6uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIEmailAttachment2_8(query(this@EmailAttachment.ptr, guidOf(0x225f1070u, 0xb0ffu, 0x4571u, 0x9d54a706c48d55c6uL)), h0))
        }
    var contentLocation: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailAttachment2_9(query(this@EmailAttachment.ptr, guidOf(0x225f1070u, 0xb0ffu, 0x4571u, 0x9d54a706c48d55c6uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIEmailAttachment2_10(query(this@EmailAttachment.ptr, guidOf(0x225f1070u, 0xb0ffu, 0x4571u, 0x9d54a706c48d55c6uL)), h0))
        }
    var downloadState: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEmailAttachment2_11(query(this@EmailAttachment.ptr, guidOf(0x225f1070u, 0xb0ffu, 0x4571u, 0x9d54a706c48d55c6uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEmailAttachment2_12(query(this@EmailAttachment.ptr, guidOf(0x225f1070u, 0xb0ffu, 0x4571u, 0x9d54a706c48d55c6uL)), value))
        }
    var estimatedDownloadSizeInBytes: ULong
        get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIEmailAttachment2_13(query(this@EmailAttachment.ptr, guidOf(0x225f1070u, 0xb0ffu, 0x4571u, 0x9d54a706c48d55c6uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEmailAttachment2_14(query(this@EmailAttachment.ptr, guidOf(0x225f1070u, 0xb0ffu, 0x4571u, 0x9d54a706c48d55c6uL)), value))
        }
    val isFromBaseMessage: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailAttachment2_15(query(this@EmailAttachment.ptr, guidOf(0x225f1070u, 0xb0ffu, 0x4571u, 0x9d54a706c48d55c6uL)), out.ptr))
        out.value.toInt() != 0
    }
    var isInline: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailAttachment2_16(query(this@EmailAttachment.ptr, guidOf(0x225f1070u, 0xb0ffu, 0x4571u, 0x9d54a706c48d55c6uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIEmailAttachment2_17(query(this@EmailAttachment.ptr, guidOf(0x225f1070u, 0xb0ffu, 0x4571u, 0x9d54a706c48d55c6uL)), (if (value) 1 else 0).toUByte()))
        }
    var mimeType: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailAttachment2_18(query(this@EmailAttachment.ptr, guidOf(0x225f1070u, 0xb0ffu, 0x4571u, 0x9d54a706c48d55c6uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIEmailAttachment2_19(query(this@EmailAttachment.ptr, guidOf(0x225f1070u, 0xb0ffu, 0x4571u, 0x9d54a706c48d55c6uL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf353caf9u, 0x57c8u, 0x4adbu, 0xb99260fceb584f54uL)
    }
}

private fun newEmailAttachment0(fileName: String, data: Inspectable?): COpaquePointer = memScoped {
    val h0 = hstringOf(fileName)
    val q1 = data?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIEmailAttachmentFactory_6(factory("Windows.ApplicationModel.Email.EmailAttachment", guidOf(0x796eac46u, 0xed56u, 0x4979u, 0x8708abb8bc854b7duL)), h0, q1, out.ptr))
    out.value!!
}

private fun newEmailAttachment0(fileName: String, data: Inspectable?, mimeType: String): COpaquePointer = memScoped {
    val h0 = hstringOf(fileName)
    val q1 = data?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
    val h2 = hstringOf(mimeType)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIEmailAttachmentFactory2_6(factory("Windows.ApplicationModel.Email.EmailAttachment", guidOf(0x23259435u, 0x51f9u, 0x427du, 0xadcd241023c8cfb7uL)), h0, q1, h2, out.ptr))
    out.value!!
}

object EmailAttachmentDownloadState {
    const val NotDownloaded: Int = 0
    const val Downloading: Int = 1
    const val Downloaded: Int = 2
    const val Failed: Int = 3
}

object EmailBatchStatus {
    const val Success: Int = 0
    const val ServerSearchSyncManagerError: Int = 1
    const val ServerSearchUnknownError: Int = 2
}

object EmailCertificateValidationStatus {
    const val Success: Int = 0
    const val NoMatch: Int = 1
    const val InvalidUsage: Int = 2
    const val InvalidCertificate: Int = 3
    const val Revoked: Int = 4
    const val ChainRevoked: Int = 5
    const val RevocationServerFailure: Int = 6
    const val Expired: Int = 7
    const val Untrusted: Int = 8
    const val ServerError: Int = 9
    const val UnknownFailure: Int = 10
}

private fun abiIEmailConversation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailConversation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailConversation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailConversation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailConversation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailConversation_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailConversation_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailConversation_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailConversation_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailConversation_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailConversation_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailConversation_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailConversation_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_EmailMessage: CValue<GUID> get() = guidOf(0x47065121u, 0xdc80u, 0x59f9u, 0x87193f0c6eef8753uL)

private fun abiIEmailConversation_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVectorView_1_6_2747(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_2748(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_EmailMessage(ptr: COpaquePointer) : ComVector<windows.applicationmodel.email.EmailMessage?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.email.EmailMessage? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_2747(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailMessage(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_2748(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51b8edf2u, 0x6ca6u, 0x55deu, 0xbe451d1fc51df076uL)
    }
}

private fun abiIEmailConversation_20(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class EmailConversation(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailConversation_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val mailboxId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailConversation_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val flagState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEmailConversation_8(ptr, out.ptr))
        out.value
    }
    val hasAttachment: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailConversation_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val importance: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEmailConversation_10(ptr, out.ptr))
        out.value
    }
    val lastEmailResponseKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEmailConversation_11(ptr, out.ptr))
        out.value
    }
    val messageCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIEmailConversation_12(ptr, out.ptr))
        out.value
    }
    val mostRecentMessageId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailConversation_13(ptr, out.ptr))
        takeHstring(out.value)
    }
    val mostRecentMessageTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIEmailConversation_14(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val preview: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailConversation_15(ptr, out.ptr))
        takeHstring(out.value)
    }
    val latestSender: windows.applicationmodel.email.EmailRecipient? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailConversation_16(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailRecipient(it) }
    }
    val subject: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailConversation_17(ptr, out.ptr))
        takeHstring(out.value)
    }
    val unreadMessageCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIEmailConversation_18(ptr, out.ptr))
        out.value
    }
    suspend fun findMessagesAsync(): windows.applicationmodel.email.IVectorView_EmailMessage? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailConversation_19(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x128697e6u, 0x231fu, 0x5c2fu, 0x917dc330de1da69buL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.email.IVectorView_EmailMessage(it) }
            }
        }
    }
    suspend fun findMessagesAsync(count: UInt): windows.applicationmodel.email.IVectorView_EmailMessage? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailConversation_20(ptr, count, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x128697e6u, 0x231fu, 0x5c2fu, 0x917dc330de1da69buL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.email.IVectorView_EmailMessage(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda18c248u, 0xa0bcu, 0x4349u, 0x902d90f66389f51buL)
    }
}

val IID_IVectorView_EmailConversation: CValue<GUID> get() = guidOf(0xa7c62d7u, 0xfc19u, 0x5bd7u, 0xb37a0d6242df48c0uL)

class IVectorView_EmailConversation(ptr: COpaquePointer) : ComVector<windows.applicationmodel.email.EmailConversation?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.email.EmailConversation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_2747(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailConversation(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_2748(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7c62d7u, 0xfc19u, 0x5bd7u, 0xb37a0d6242df48c0uL)
    }
}

private fun abiIEmailConversationBatch_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailConversationBatch_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailConversationBatch(ptr: COpaquePointer) : Inspectable(ptr) {
    val conversations: windows.applicationmodel.email.IVectorView_EmailConversation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailConversationBatch_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.IVectorView_EmailConversation(it) }
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEmailConversationBatch_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb8c1ab81u, 0x1c5u, 0x432au, 0x9df1fe85d98a279auL)
    }
}

val IID_IAsyncOperation_EmailConversationBatch: CValue<GUID> get() = guidOf(0x7d87db9cu, 0x947du, 0x5e0cu, 0x8cf2245998d19d8fuL)

private fun abiIEmailConversationReader_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailConversationReader(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun readBatchAsync(): windows.applicationmodel.email.EmailConversationBatch? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailConversationReader_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf1406083u, 0x2a75u, 0x5726u, 0xba4890e32eadd7fauL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.email.EmailConversationBatch(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb4630f82u, 0x2875u, 0x44c8u, 0x9b8c85beb3a3c653uL)
    }
}

object EmailFlagState {
    const val Unflagged: Int = 0
    const val Flagged: Int = 1
    const val Completed: Int = 2
    const val Cleared: Int = 3
}

private fun abiIEmailFolder_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailFolder_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailFolder_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailFolder_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailFolder_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailFolder_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailFolder_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailFolder_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailFolder_14(self: COpaquePointer?, a0: UByte): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEmailFolder_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailFolder_16(self: COpaquePointer?, a0: Long): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIEmailFolder_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_EmailFolder: CValue<GUID> get() = guidOf(0x6132274fu, 0x733du, 0x5391u, 0x90770867fc330916uL)

private fun abiIEmailFolder_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEmailFolder_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_EmailFolder: CValue<GUID> get() = guidOf(0xc1ca8b9u, 0x7f85u, 0x534du, 0x98f10f5cd8e72c1fuL)

private fun abiIEmailFolder_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_EmailFolder(ptr: COpaquePointer) : ComVector<windows.applicationmodel.email.EmailFolder?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.email.EmailFolder? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_2747(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailFolder(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_2748(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e35d275u, 0xabdfu, 0x5e2cu, 0xb3e87546ed5ad573uL)
    }
}

private fun abiIEmailFolder_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailFolder_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_EmailMessage: CValue<GUID> get() = guidOf(0x73157119u, 0xfa58u, 0x5d2du, 0x817cb5630c1511e4uL)

private fun abiIEmailFolder_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEmailFolder_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailFolder_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_EmailItemCounts: CValue<GUID> get() = guidOf(0x5856790du, 0x5204u, 0x5a99u, 0xb69ec7162fd25869uL)

private fun abiIEmailFolder_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIEmailFolder_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEmailFolder_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIEmailFolder_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailFolder_30(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class EmailFolder(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailFolder_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    var remoteId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailFolder_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIEmailFolder_8(ptr, h0))
        }
    val mailboxId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailFolder_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val parentFolderId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailFolder_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    var displayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailFolder_11(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIEmailFolder_12(ptr, h0))
        }
    var isSyncEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailFolder_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIEmailFolder_14(ptr, (if (value) 1 else 0).toUByte()))
        }
    var lastSuccessfulSyncTime: windows.foundation.DateTime
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIEmailFolder_15(ptr, out))
        windows.foundation.DateTime.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIEmailFolder_16(ptr, byValue(s0, 8L)))
        }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEmailFolder_17(ptr, out.ptr))
        out.value
    }
    suspend fun createFolderAsync(name: String): windows.applicationmodel.email.EmailFolder? {
        val operation = memScoped {
            val h0 = hstringOf(name)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailFolder_18(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf1b66ef7u, 0x525u, 0x5da5u, 0xa3d6b25b3f533aa1uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.email.EmailFolder(it) }
            }
        }
    }
    suspend fun deleteAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailFolder_19(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun findChildFoldersAsync(): windows.applicationmodel.email.IVectorView_EmailFolder? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailFolder_20(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x1e343987u, 0xcbb3u, 0x5260u, 0xa69dcb00e17c8e52uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.email.IVectorView_EmailFolder(it) }
            }
        }
    }
    fun getConversationReader(): windows.applicationmodel.email.EmailConversationReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailFolder_21(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailConversationReader(it) }
    }
    fun getConversationReader(options: windows.applicationmodel.email.EmailQueryOptions?): windows.applicationmodel.email.EmailConversationReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailFolder_22(ptr, options?.ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailConversationReader(it) }
    }
    suspend fun getMessageAsync(id: String): windows.applicationmodel.email.EmailMessage? {
        val operation = memScoped {
            val h0 = hstringOf(id)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailFolder_23(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x69d11d1eu, 0xf0bbu, 0x5f1bu, 0xacb5120c26febdeduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.email.EmailMessage(it) }
            }
        }
    }
    fun getMessageReader(): windows.applicationmodel.email.EmailMessageReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailFolder_24(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailMessageReader(it) }
    }
    fun getMessageReader(options: windows.applicationmodel.email.EmailQueryOptions?): windows.applicationmodel.email.EmailMessageReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailFolder_25(ptr, options?.ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailMessageReader(it) }
    }
    suspend fun getMessageCountsAsync(): windows.applicationmodel.email.EmailItemCounts? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailFolder_26(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x2c54220u, 0xded8u, 0x5495u, 0x841dd432c879b826uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.email.EmailItemCounts(it) }
            }
        }
    }
    suspend fun tryMoveAsync(newParentFolder: windows.applicationmodel.email.EmailFolder?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailFolder_27(ptr, newParentFolder?.ptr, out.ptr))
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
    suspend fun tryMoveAsync(newParentFolder: windows.applicationmodel.email.EmailFolder?, newFolderName: String): Boolean {
        val operation = memScoped {
            val h1 = hstringOf(newFolderName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailFolder_28(ptr, newParentFolder?.ptr, h1, out.ptr))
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
    suspend fun trySaveAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailFolder_29(ptr, out.ptr))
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
    suspend fun saveMessageAsync(message: windows.applicationmodel.email.EmailMessage?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailFolder_30(ptr, message?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa24f7771u, 0x996cu, 0x4864u, 0xb1baed1240e57d11uL)
    }
}

object EmailImportance {
    const val Normal: Int = 0
    const val High: Int = 1
    const val Low: Int = 2
}

private fun abiIEmailIrmInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailIrmInfo_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEmailIrmInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailIrmInfo_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEmailIrmInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailIrmInfo_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEmailIrmInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailIrmInfo_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEmailIrmInfo_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailIrmInfo_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEmailIrmInfo_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailIrmInfo_17(self: COpaquePointer?, a0: UByte): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEmailIrmInfo_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailIrmInfo_19(self: COpaquePointer?, a0: UByte): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEmailIrmInfo_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailIrmInfo_21(self: COpaquePointer?, a0: UByte): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEmailIrmInfo_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailIrmInfo_23(self: COpaquePointer?, a0: Long): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIEmailIrmInfo_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailIrmInfo_25(self: COpaquePointer?, a0: UByte): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEmailIrmInfo_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailIrmInfo_27(self: COpaquePointer?, a0: UByte): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEmailIrmInfo_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailIrmInfo_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailIrmInfoFactory_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

class EmailIrmInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(expiration: windows.foundation.DateTime, irmTemplate: windows.applicationmodel.email.EmailIrmTemplate?) : this(newEmailIrmInfo0(expiration, irmTemplate))
    constructor() : this(activate("Windows.ApplicationModel.Email.EmailIrmInfo"))
    var canEdit: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailIrmInfo_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIEmailIrmInfo_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var canExtractData: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailIrmInfo_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIEmailIrmInfo_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    var canForward: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailIrmInfo_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIEmailIrmInfo_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    var canModifyRecipientsOnResponse: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailIrmInfo_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIEmailIrmInfo_13(ptr, (if (value) 1 else 0).toUByte()))
        }
    var canPrintData: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailIrmInfo_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIEmailIrmInfo_15(ptr, (if (value) 1 else 0).toUByte()))
        }
    var canRemoveIrmOnResponse: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailIrmInfo_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIEmailIrmInfo_17(ptr, (if (value) 1 else 0).toUByte()))
        }
    var canReply: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailIrmInfo_18(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIEmailIrmInfo_19(ptr, (if (value) 1 else 0).toUByte()))
        }
    var canReplyAll: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailIrmInfo_20(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIEmailIrmInfo_21(ptr, (if (value) 1 else 0).toUByte()))
        }
    var expirationDate: windows.foundation.DateTime
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIEmailIrmInfo_22(ptr, out))
        windows.foundation.DateTime.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIEmailIrmInfo_23(ptr, byValue(s0, 8L)))
        }
    var isIrmOriginator: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailIrmInfo_24(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIEmailIrmInfo_25(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isProgramaticAccessAllowed: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailIrmInfo_26(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIEmailIrmInfo_27(ptr, (if (value) 1 else 0).toUByte()))
        }
    var template: windows.applicationmodel.email.EmailIrmTemplate?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailIrmInfo_28(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailIrmTemplate(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIEmailIrmInfo_29(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x90f52193u, 0xb1a0u, 0x4ebdu, 0xa6b6ddca55606e0euL)
    }
}

private fun newEmailIrmInfo0(expiration: windows.foundation.DateTime, irmTemplate: windows.applicationmodel.email.EmailIrmTemplate?): COpaquePointer = memScoped {
    val s0 = allocArray<LongVar>(1)
    expiration.write(s0)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIEmailIrmInfoFactory_6(factory("Windows.ApplicationModel.Email.EmailIrmInfo", guidOf(0x314bb18cu, 0xe3e6u, 0x4d7bu, 0xbe8d91a96311b01buL)), byValue(s0, 8L), irmTemplate?.ptr, out.ptr))
    out.value!!
}

private fun abiIEmailIrmTemplate_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailIrmTemplate_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailIrmTemplate_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailIrmTemplate_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailIrmTemplate_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailIrmTemplate_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailIrmTemplateFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class EmailIrmTemplate(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(id: String, name: String, description: String) : this(newEmailIrmTemplate0(id, name, description))
    constructor() : this(activate("Windows.ApplicationModel.Email.EmailIrmTemplate"))
    var id: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailIrmTemplate_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIEmailIrmTemplate_7(ptr, h0))
        }
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailIrmTemplate_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIEmailIrmTemplate_9(ptr, h0))
        }
    var name: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailIrmTemplate_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIEmailIrmTemplate_11(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf327758du, 0x546du, 0x4beau, 0xa96354a38b2cc016uL)
    }
}

private fun newEmailIrmTemplate0(id: String, name: String, description: String): COpaquePointer = memScoped {
    val h0 = hstringOf(id)
    val h1 = hstringOf(name)
    val h2 = hstringOf(description)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIEmailIrmTemplateFactory_6(factory("Windows.ApplicationModel.Email.EmailIrmTemplate", guidOf(0x3da31876u, 0x8738u, 0x4418u, 0xb9cb471b936fe71euL)), h0, h1, h2, out.ptr))
    out.value!!
}

private fun abiIEmailItemCounts_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailItemCounts_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailItemCounts_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailItemCounts_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailItemCounts(ptr: COpaquePointer) : Inspectable(ptr) {
    val flagged: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIEmailItemCounts_6(ptr, out.ptr))
        out.value
    }
    val important: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIEmailItemCounts_7(ptr, out.ptr))
        out.value
    }
    val total: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIEmailItemCounts_8(ptr, out.ptr))
        out.value
    }
    val unread: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIEmailItemCounts_9(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5bd13321u, 0xfec8u, 0x4babu, 0x83ba0baf3c1f6cbduL)
    }
}

private fun abiIEmailMailbox_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailbox_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailbox_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailbox_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailbox_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailbox_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailbox_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailbox_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailbox_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

private fun abiIVector_1_6_2823(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_2824(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_2747(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_2748(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIVector_1_8_2825(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_2826(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_2827(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_2828(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_2829(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_2830(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_2831(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_2823(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_2824(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.email.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_2825(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_2826(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_2827(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_2828(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_2829(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_2830(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_2831(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiIEmailMailbox_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailbox_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailbox_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIEmailMailbox_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailbox_19(self: COpaquePointer?, a0: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIEmailMailbox_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailbox_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailbox_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailbox_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailbox_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailbox_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEmailMailbox_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailbox_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEmailMailbox_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_EmailConversation: CValue<GUID> get() = guidOf(0x6885966cu, 0x13b9u, 0x59ccu, 0xb358adf82eec842auL)

private fun abiIEmailMailbox_29(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEmailMailbox_30(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEmailMailbox_31(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEmailMailbox_32(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIEmailMailbox_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailbox_34(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEmailMailbox_35(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEmailMailbox_36(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIEmailMailbox_37(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIEmailMailbox_38(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIEmailMailbox_39(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIEmailMailbox_40(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIEmailMailbox_41(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEmailMailbox_42(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIEmailMailbox_43(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEmailMailbox_44(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEmailMailbox_45(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEmailMailbox_46(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEmailMailbox_47(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3, address(a4), address(a5))

private fun abiIEmailMailbox_48(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: UByte, a5: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3), a4.toInt(), address(a5))

val IID_IIterable_EmailRecipient: CValue<GUID> get() = guidOf(0x5f18cab2u, 0x236du, 0x5ec5u, 0xbc64e3e63d29e774uL)

val IID_IIterator_EmailRecipient: CValue<GUID> get() = guidOf(0x12238d88u, 0x1a2fu, 0x5e7au, 0x89b18dc140536bacuL)

private fun abiIIterator_1_6_2866(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_2867(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_2868(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_EmailRecipient(ptr: COpaquePointer) : ComIterator<windows.applicationmodel.email.EmailRecipient?>(ptr) {
    override val current: windows.applicationmodel.email.EmailRecipient? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_2866(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailRecipient(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_2867(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_2868(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x12238d88u, 0x1a2fu, 0x5e7au, 0x89b18dc140536bacuL)
    }
}

private fun abiIIterable_1_6_2869(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_EmailRecipient(ptr: COpaquePointer) : ComIterable<windows.applicationmodel.email.EmailRecipient?>(ptr) {
    override fun first(): windows.applicationmodel.email.IIterator_EmailRecipient? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_2869(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.IIterator_EmailRecipient(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f18cab2u, 0x236du, 0x5ec5u, 0xbc64e3e63d29e774uL)
    }
}

private fun abiIEmailMailbox_49(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, address(a4), address(a5), address(a6))

private fun abiIEmailMailbox_50(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Long, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3), address(a4), address(a5))

private fun abiIEmailMailbox_53(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIEmailMailbox_54(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_EmailMailboxAutoReplySettings: CValue<GUID> get() = guidOf(0xb354d4c4u, 0xe4a0u, 0x5a3cu, 0xb8978deb458ac673uL)

private fun abiIEmailMailbox_55(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIEmailMailbox2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailbox2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailbox2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_2866(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_2867(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_2868(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.applicationmodel.email.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_2869(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

val IID_IAsyncOperation_IVectorView_EmailRecipientResolutionResult: CValue<GUID> get() = guidOf(0x12a76f8eu, 0xed11u, 0x5c2bu, 0x81c6110296fc7a43uL)

private fun abiIEmailMailbox3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IVectorView_EmailRecipientResolutionResult(ptr: COpaquePointer) : ComVector<windows.applicationmodel.email.EmailRecipientResolutionResult?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.email.EmailRecipientResolutionResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_2747(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailRecipientResolutionResult(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_2748(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9307eb24u, 0x38f6u, 0x525eu, 0xba0d3b4e863fe0f8uL)
    }
}

val IID_IIterable_Certificate: CValue<GUID> get() = guidOf(0xc7d1423u, 0xe8fdu, 0x5a91u, 0xb55c8bfbe7ac2d40uL)

val IID_IIterator_Certificate: CValue<GUID> get() = guidOf(0x676fc159u, 0xf15cu, 0x58bdu, 0x91a728f7e795c756uL)

class IIterator_Certificate(ptr: COpaquePointer) : ComIterator<windows.security.cryptography.certificates.Certificate?>(ptr) {
    override val current: windows.security.cryptography.certificates.Certificate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_2866(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.Certificate(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_2867(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_2868(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x676fc159u, 0xf15cu, 0x58bdu, 0x91a728f7e795c756uL)
    }
}

class IIterable_Certificate(ptr: COpaquePointer) : ComIterable<windows.security.cryptography.certificates.Certificate?>(ptr) {
    override fun first(): windows.applicationmodel.email.IIterator_Certificate? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_2869(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.IIterator_Certificate(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc7d1423u, 0xe8fdu, 0x5a91u, 0xb55c8bfbe7ac2d40uL)
    }
}

val IID_IAsyncOperation_IVectorView_EmailCertificateValidationStatus: CValue<GUID> get() = guidOf(0xf3e7ef5bu, 0x8894u, 0x5488u, 0x97ef029ca4913947uL)

private fun abiIEmailMailbox3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IVectorView_EmailCertificateValidationStatus(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_2747(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_2748(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa5665ff7u, 0xb44eu, 0x57e3u, 0xbd7aef191aa5519cuL)
    }
}

val IID_IAsyncOperation_EmailMailboxEmptyFolderStatus: CValue<GUID> get() = guidOf(0x33a74eu, 0x9baau, 0x5f50u, 0x8d6e238635e6fdd3uL)

private fun abiIEmailMailbox3_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_EmailMailboxCreateFolderResult: CValue<GUID> get() = guidOf(0x6d5a0e81u, 0x6949u, 0x50f9u, 0xbffb92be1216724duL)

private fun abiIEmailMailbox3_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IAsyncOperation_EmailMailboxDeleteFolderStatus: CValue<GUID> get() = guidOf(0x6860f87fu, 0x297u, 0x5adfu, 0xaa169f1f08e2d950uL)

private fun abiIEmailMailbox3_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEmailMailbox4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailbox5_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class EmailMailbox(ptr: COpaquePointer) : Inspectable(ptr) {
    val capabilities: windows.applicationmodel.email.EmailMailboxCapabilities? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailbox_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailMailboxCapabilities(it) }
    }
    val changeTracker: windows.applicationmodel.email.EmailMailboxChangeTracker? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailbox_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailMailboxChangeTracker(it) }
    }
    var displayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailbox_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIEmailMailbox_9(ptr, h0))
        }
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailbox_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isOwnedByCurrentApp: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMailbox_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isDataEncryptedUnderLock: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMailbox_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var mailAddress: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailbox_13(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIEmailMailbox_14(ptr, h0))
        }
    val mailAddressAliases: windows.applicationmodel.email.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailbox_15(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.IVector_String(it) }
    }
    var otherAppReadAccess: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEmailMailbox_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEmailMailbox_17(ptr, value))
        }
    var otherAppWriteAccess: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEmailMailbox_18(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEmailMailbox_19(ptr, value))
        }
    val policies: windows.applicationmodel.email.EmailMailboxPolicies? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailbox_20(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailMailboxPolicies(it) }
    }
    val sourceDisplayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailbox_21(ptr, out.ptr))
        takeHstring(out.value)
    }
    val syncManager: windows.applicationmodel.email.EmailMailboxSyncManager? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailbox_22(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailMailboxSyncManager(it) }
    }
    val userDataAccountId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailbox_23(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getConversationReader(): windows.applicationmodel.email.EmailConversationReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailbox_24(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailConversationReader(it) }
    }
    fun getConversationReader(options: windows.applicationmodel.email.EmailQueryOptions?): windows.applicationmodel.email.EmailConversationReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailbox_25(ptr, options?.ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailConversationReader(it) }
    }
    fun getMessageReader(): windows.applicationmodel.email.EmailMessageReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailbox_26(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailMessageReader(it) }
    }
    fun getMessageReader(options: windows.applicationmodel.email.EmailQueryOptions?): windows.applicationmodel.email.EmailMessageReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailbox_27(ptr, options?.ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailMessageReader(it) }
    }
    suspend fun deleteAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailbox_28(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun getConversationAsync(id: String): windows.applicationmodel.email.EmailConversation? {
        val operation = memScoped {
            val h0 = hstringOf(id)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailbox_29(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x294c89du, 0x8d98u, 0x5342u, 0xb82f01102415c870uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.email.EmailConversation(it) }
            }
        }
    }
    suspend fun getFolderAsync(id: String): windows.applicationmodel.email.EmailFolder? {
        val operation = memScoped {
            val h0 = hstringOf(id)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailbox_30(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf1b66ef7u, 0x525u, 0x5da5u, 0xa3d6b25b3f533aa1uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.email.EmailFolder(it) }
            }
        }
    }
    suspend fun getMessageAsync(id: String): windows.applicationmodel.email.EmailMessage? {
        val operation = memScoped {
            val h0 = hstringOf(id)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailbox_31(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x69d11d1eu, 0xf0bbu, 0x5f1bu, 0xacb5120c26febdeduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.email.EmailMessage(it) }
            }
        }
    }
    suspend fun getSpecialFolderAsync(folderType: Int): windows.applicationmodel.email.EmailFolder? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailbox_32(ptr, folderType, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf1b66ef7u, 0x525u, 0x5da5u, 0xa3d6b25b3f533aa1uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.email.EmailFolder(it) }
            }
        }
    }
    suspend fun saveAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailbox_33(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun markMessageAsSeenAsync(messageId: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(messageId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailbox_34(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun markFolderAsSeenAsync(folderId: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(folderId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailbox_35(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun markMessageReadAsync(messageId: String, isRead: Boolean): Unit {
        val operation = memScoped {
            val h0 = hstringOf(messageId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailbox_36(ptr, h0, (if (isRead) 1 else 0).toUByte(), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun changeMessageFlagStateAsync(messageId: String, flagState: Int): Unit {
        val operation = memScoped {
            val h0 = hstringOf(messageId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailbox_37(ptr, h0, flagState, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun tryMoveMessageAsync(messageId: String, newParentFolderId: String): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(messageId)
            val h1 = hstringOf(newParentFolderId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailbox_38(ptr, h0, h1, out.ptr))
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
    suspend fun tryMoveFolderAsync(folderId: String, newParentFolderId: String): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(folderId)
            val h1 = hstringOf(newParentFolderId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailbox_39(ptr, h0, h1, out.ptr))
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
    suspend fun tryMoveFolderAsync(folderId: String, newParentFolderId: String, newFolderName: String): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(folderId)
            val h1 = hstringOf(newParentFolderId)
            val h2 = hstringOf(newFolderName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailbox_40(ptr, h0, h1, h2, out.ptr))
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
    suspend fun deleteMessageAsync(messageId: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(messageId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailbox_41(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun markFolderSyncEnabledAsync(folderId: String, isSyncEnabled: Boolean): Unit {
        val operation = memScoped {
            val h0 = hstringOf(folderId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailbox_42(ptr, h0, (if (isSyncEnabled) 1 else 0).toUByte(), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun sendMessageAsync(message: windows.applicationmodel.email.EmailMessage?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailbox_43(ptr, message?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun saveDraftAsync(message: windows.applicationmodel.email.EmailMessage?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailbox_44(ptr, message?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun downloadMessageAsync(messageId: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(messageId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailbox_45(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun downloadAttachmentAsync(attachmentId: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(attachmentId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailbox_46(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun createResponseMessageAsync(messageId: String, responseType: Int, subject: String, responseHeaderType: Int, responseHeader: String): windows.applicationmodel.email.EmailMessage? {
        val operation = memScoped {
            val h0 = hstringOf(messageId)
            val h2 = hstringOf(subject)
            val h4 = hstringOf(responseHeader)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailbox_47(ptr, h0, responseType, h2, responseHeaderType, h4, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x69d11d1eu, 0xf0bbu, 0x5f1bu, 0xacb5120c26febdeduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.email.EmailMessage(it) }
            }
        }
    }
    suspend fun tryUpdateMeetingResponseAsync(meeting: windows.applicationmodel.email.EmailMessage?, response: Int, subject: String, comment: String, sendUpdate: Boolean): Boolean {
        val operation = memScoped {
            val h2 = hstringOf(subject)
            val h3 = hstringOf(comment)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailbox_48(ptr, meeting?.ptr, response, h2, h3, (if (sendUpdate) 1 else 0).toUByte(), out.ptr))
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
    suspend fun tryForwardMeetingAsync(meeting: windows.applicationmodel.email.EmailMessage?, recipients: Inspectable?, subject: String, forwardHeaderType: Int, forwardHeader: String, comment: String): Boolean {
        val operation = memScoped {
            val q1 = recipients?.let { query(it.ptr, guidOf(0x5f18cab2u, 0x236du, 0x5ec5u, 0xbc64e3e63d29e774uL)) }
            val h2 = hstringOf(subject)
            val h4 = hstringOf(forwardHeader)
            val h5 = hstringOf(comment)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailbox_49(ptr, meeting?.ptr, q1, h2, forwardHeaderType, h4, h5, out.ptr))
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
    suspend fun tryProposeNewTimeForMeetingAsync(meeting: windows.applicationmodel.email.EmailMessage?, newStartTime: windows.foundation.DateTime, newDuration: windows.foundation.TimeSpan, subject: String, comment: String): Boolean {
        val operation = memScoped {
            val s1 = allocArray<LongVar>(1)
            newStartTime.write(s1)
            val s2 = allocArray<LongVar>(1)
            newDuration.write(s2)
            val h3 = hstringOf(subject)
            val h4 = hstringOf(comment)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailbox_50(ptr, meeting?.ptr, byValue(s1, 8L), byValue(s2, 8L), h3, h4, out.ptr))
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
    fun onMailboxChanged(handler: (windows.applicationmodel.email.EmailMailbox?, windows.applicationmodel.email.EmailMailboxChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 51, 52, delegate2(guidOf(0x20789b0du, 0x1555u, 0x51fcu, 0x87a52222250b9b06uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.email.EmailMailbox(it) }
            val p1 = lent(a1) { windows.applicationmodel.email.EmailMailboxChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun sendMessageAsync(message: windows.applicationmodel.email.EmailMessage?, smartSend: Boolean): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailbox_53(ptr, message?.ptr, (if (smartSend) 1 else 0).toUByte(), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun trySetAutoReplySettingsAsync(autoReplySettings: windows.applicationmodel.email.EmailMailboxAutoReplySettings?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailbox_54(ptr, autoReplySettings?.ptr, out.ptr))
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
    suspend fun tryGetAutoReplySettingsAsync(requestedFormat: Int): windows.applicationmodel.email.EmailMailboxAutoReplySettings? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailbox_55(ptr, requestedFormat, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xdfc1275au, 0xc7b0u, 0x5fe4u, 0x937032b94ad0ba8euL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.email.EmailMailboxAutoReplySettings(it) }
            }
        }
    }
    val linkedMailboxId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailbox2_6(query(this@EmailMailbox.ptr, guidOf(0x14f8e404u, 0x6ca2u, 0x4ab2u, 0x924179cd7bf46346uL)), out.ptr))
        takeHstring(out.value)
    }
    val networkAccountId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailbox2_7(query(this@EmailMailbox.ptr, guidOf(0x14f8e404u, 0x6ca2u, 0x4ab2u, 0x924179cd7bf46346uL)), out.ptr))
        takeHstring(out.value)
    }
    val networkId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailbox2_8(query(this@EmailMailbox.ptr, guidOf(0x14f8e404u, 0x6ca2u, 0x4ab2u, 0x924179cd7bf46346uL)), out.ptr))
        takeHstring(out.value)
    }
    suspend fun resolveRecipientsAsync(recipients: Inspectable?): windows.applicationmodel.email.IVectorView_EmailRecipientResolutionResult? {
        val operation = memScoped {
            val q0 = recipients?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailbox3_6(query(this@EmailMailbox.ptr, guidOf(0x3da5897bu, 0x458bu, 0x408au, 0x8e37ac8b05d8af56uL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xafee5c98u, 0xf2edu, 0x5bbfu, 0x90fb955f8e6c15e0uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.email.IVectorView_EmailRecipientResolutionResult(it) }
            }
        }
    }
    suspend fun validateCertificatesAsync(certificates: Inspectable?): windows.applicationmodel.email.IVectorView_EmailCertificateValidationStatus? {
        val operation = memScoped {
            val q0 = certificates?.let { query(it.ptr, guidOf(0xc7d1423u, 0xe8fdu, 0x5a91u, 0xb55c8bfbe7ac2d40uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailbox3_7(query(this@EmailMailbox.ptr, guidOf(0x3da5897bu, 0x458bu, 0x408au, 0x8e37ac8b05d8af56uL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7db1b498u, 0x944u, 0x5b7fu, 0x865345d0d35ddff1uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.email.IVectorView_EmailCertificateValidationStatus(it) }
            }
        }
    }
    suspend fun tryEmptyFolderAsync(folderId: String): Int {
        val operation = memScoped {
            val h0 = hstringOf(folderId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailbox3_8(query(this@EmailMailbox.ptr, guidOf(0x3da5897bu, 0x458bu, 0x408au, 0x8e37ac8b05d8af56uL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x50333005u, 0xdaedu, 0x567eu, 0xbb88b1bc4663b075uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun tryCreateFolderAsync(parentFolderId: String, name: String): windows.applicationmodel.email.EmailMailboxCreateFolderResult? {
        val operation = memScoped {
            val h0 = hstringOf(parentFolderId)
            val h1 = hstringOf(name)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailbox3_9(query(this@EmailMailbox.ptr, guidOf(0x3da5897bu, 0x458bu, 0x408au, 0x8e37ac8b05d8af56uL)), h0, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x929f0fdau, 0xf350u, 0x55beu, 0x8555e98d81eaf1a5uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.email.EmailMailboxCreateFolderResult(it) }
            }
        }
    }
    suspend fun tryDeleteFolderAsync(folderId: String): Int {
        val operation = memScoped {
            val h0 = hstringOf(folderId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailbox3_10(query(this@EmailMailbox.ptr, guidOf(0x3da5897bu, 0x458bu, 0x408au, 0x8e37ac8b05d8af56uL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x52604da6u, 0x485bu, 0x5445u, 0x8e6f64cc13056045uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun registerSyncManagerAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailbox4_6(query(this@EmailMailbox.ptr, guidOf(0x5d1f301bu, 0xf222u, 0x48a7u, 0xb7b6716356cd26a1uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun getChangeTracker(identity: String): windows.applicationmodel.email.EmailMailboxChangeTracker? = memScoped {
        val h0 = hstringOf(identity)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailbox5_6(query(this@EmailMailbox.ptr, guidOf(0x39967087u, 0x92u, 0x49beu, 0xbd0e5d4dc9d96d90uL)), h0, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailMailboxChangeTracker(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8790649u, 0xcf5bu, 0x411bu, 0x80b14a6a1484ce25uL)
    }
}

private fun abiIEmailMailboxAction_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxAction_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxAction(ptr: COpaquePointer) : Inspectable(ptr) {
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEmailMailboxAction_6(ptr, out.ptr))
        out.value
    }
    val changeNumber: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIEmailMailboxAction_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac9889fau, 0x21fau, 0x4927u, 0x9210d410582fdf3euL)
    }
}

object EmailMailboxActionKind {
    const val MarkMessageAsSeen: Int = 0
    const val MarkMessageRead: Int = 1
    const val ChangeMessageFlagState: Int = 2
    const val MoveMessage: Int = 3
    const val SaveDraft: Int = 4
    const val SendMessage: Int = 5
    const val CreateResponseReplyMessage: Int = 6
    const val CreateResponseReplyAllMessage: Int = 7
    const val CreateResponseForwardMessage: Int = 8
    const val MoveFolder: Int = 9
    const val MarkFolderForSyncEnabled: Int = 10
}

object EmailMailboxAllowedSmimeEncryptionAlgorithmNegotiation {
    const val None: Int = 0
    const val StrongAlgorithm: Int = 1
    const val AnyAlgorithm: Int = 2
}

private fun abiIEmailMailboxAutoReply_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxAutoReply_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEmailMailboxAutoReply_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxAutoReply_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxAutoReply(ptr: COpaquePointer) : Inspectable(ptr) {
    var isEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMailboxAutoReply_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIEmailMailboxAutoReply_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var response: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxAutoReply_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIEmailMailboxAutoReply_9(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe223254cu, 0x8ab4u, 0x485bu, 0xb31f04d15476bd59uL)
    }
}

object EmailMailboxAutoReplyMessageResponseKind {
    const val Html: Int = 0
    const val PlainText: Int = 1
}

private fun abiIEmailMailboxAutoReplySettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxAutoReplySettings_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEmailMailboxAutoReplySettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxAutoReplySettings_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

val IID_IReference_DateTime: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)

private fun abiIReference_1_6_2895(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_DateTime(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_2895(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)
    }
}

private fun abiIEmailMailboxAutoReplySettings_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxAutoReplySettings_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxAutoReplySettings_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxAutoReplySettings_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxAutoReplySettings_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxAutoReplySettings_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxAutoReplySettings_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxAutoReplySettings(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Email.EmailMailboxAutoReplySettings"))
    var isEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMailboxAutoReplySettings_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIEmailMailboxAutoReplySettings_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var responseKind: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEmailMailboxAutoReplySettings_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEmailMailboxAutoReplySettings_9(ptr, value))
        }
    var startTime: windows.applicationmodel.email.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxAutoReplySettings_10(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIEmailMailboxAutoReplySettings_11(ptr, q0))
        }
    var endTime: windows.applicationmodel.email.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxAutoReplySettings_12(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIEmailMailboxAutoReplySettings_13(ptr, q0))
        }
    val internalReply: windows.applicationmodel.email.EmailMailboxAutoReply? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxAutoReplySettings_14(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailMailboxAutoReply(it) }
    }
    val knownExternalReply: windows.applicationmodel.email.EmailMailboxAutoReply? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxAutoReplySettings_15(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailMailboxAutoReply(it) }
    }
    val unknownExternalReply: windows.applicationmodel.email.EmailMailboxAutoReply? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxAutoReplySettings_16(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailMailboxAutoReply(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa87a9fa8u, 0xac6u, 0x4b77u, 0xba77a6b99e9a27b8uL)
    }
}

private fun abiIEmailMailboxCapabilities_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxCapabilities_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxCapabilities_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxCapabilities_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxCapabilities_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxCapabilities_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxCapabilities_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxCapabilities_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxCapabilities2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxCapabilities2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxCapabilities2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxCapabilities2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxCapabilities2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxCapabilities2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxCapabilities(ptr: COpaquePointer) : Inspectable(ptr) {
    val canForwardMeetings: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMailboxCapabilities_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val canGetAndSetExternalAutoReplies: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMailboxCapabilities_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val canGetAndSetInternalAutoReplies: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMailboxCapabilities_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val canUpdateMeetingResponses: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMailboxCapabilities_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val canServerSearchFolders: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMailboxCapabilities_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val canServerSearchMailbox: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMailboxCapabilities_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val canProposeNewTimeForMeetings: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMailboxCapabilities_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val canSmartSend: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMailboxCapabilities_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val canResolveRecipients: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMailboxCapabilities2_6(query(this@EmailMailboxCapabilities.ptr, guidOf(0x69723ee4u, 0x2f21u, 0x4cbcu, 0x88ab2e7602a4806buL)), out.ptr))
        out.value.toInt() != 0
    }
    val canValidateCertificates: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMailboxCapabilities2_7(query(this@EmailMailboxCapabilities.ptr, guidOf(0x69723ee4u, 0x2f21u, 0x4cbcu, 0x88ab2e7602a4806buL)), out.ptr))
        out.value.toInt() != 0
    }
    val canEmptyFolder: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMailboxCapabilities2_8(query(this@EmailMailboxCapabilities.ptr, guidOf(0x69723ee4u, 0x2f21u, 0x4cbcu, 0x88ab2e7602a4806buL)), out.ptr))
        out.value.toInt() != 0
    }
    val canCreateFolder: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMailboxCapabilities2_9(query(this@EmailMailboxCapabilities.ptr, guidOf(0x69723ee4u, 0x2f21u, 0x4cbcu, 0x88ab2e7602a4806buL)), out.ptr))
        out.value.toInt() != 0
    }
    val canDeleteFolder: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMailboxCapabilities2_10(query(this@EmailMailboxCapabilities.ptr, guidOf(0x69723ee4u, 0x2f21u, 0x4cbcu, 0x88ab2e7602a4806buL)), out.ptr))
        out.value.toInt() != 0
    }
    val canMoveFolder: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMailboxCapabilities2_11(query(this@EmailMailboxCapabilities.ptr, guidOf(0x69723ee4u, 0x2f21u, 0x4cbcu, 0x88ab2e7602a4806buL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeedec3a6u, 0x89dbu, 0x4305u, 0x82c4439e0a33da11uL)
    }
}

private fun abiIEmailMailboxChange_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_EmailMailboxAction: CValue<GUID> get() = guidOf(0x4c954eb2u, 0xf15cu, 0x5869u, 0xabd72e328de4a4afuL)

val IID_IVectorView_EmailMailboxAction: CValue<GUID> get() = guidOf(0xf7bdef91u, 0xbeffu, 0x5be2u, 0x8ef92f8112e59a6fuL)

class IVectorView_EmailMailboxAction(ptr: COpaquePointer) : ComVector<windows.applicationmodel.email.EmailMailboxAction?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.email.EmailMailboxAction? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_2747(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailMailboxAction(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_2748(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf7bdef91u, 0xbeffu, 0x5be2u, 0x8ef92f8112e59a6fuL)
    }
}

class IVector_EmailMailboxAction(ptr: COpaquePointer) : ComVector<windows.applicationmodel.email.EmailMailboxAction?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.email.EmailMailboxAction? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_2823(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailMailboxAction(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_2824(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.email.IVectorView_EmailMailboxAction? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_2825(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.IVectorView_EmailMailboxAction(it) }
    }
    operator fun set(index: UInt, value0: windows.applicationmodel.email.EmailMailboxAction?): Unit = memScoped {
        checkHresult(abiIVector_1_10_2826(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.applicationmodel.email.EmailMailboxAction?): Unit = memScoped {
        checkHresult(abiIVector_1_11_2827(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_2828(ptr, index))
        Unit
    }
    fun append(value0: windows.applicationmodel.email.EmailMailboxAction?): Unit = memScoped {
        checkHresult(abiIVector_1_13_2829(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_2830(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_2831(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c954eb2u, 0xf15cu, 0x5869u, 0xabd72e328de4a4afuL)
    }
}

private fun abiIEmailMailboxChange_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxChange_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxChange_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxChange(ptr: COpaquePointer) : Inspectable(ptr) {
    val changeType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEmailMailboxChange_6(ptr, out.ptr))
        out.value
    }
    val mailboxActions: windows.applicationmodel.email.IVector_EmailMailboxAction? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxChange_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.IVector_EmailMailboxAction(it) }
    }
    val message: windows.applicationmodel.email.EmailMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxChange_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailMessage(it) }
    }
    val folder: windows.applicationmodel.email.EmailFolder? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxChange_9(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailFolder(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x61edf54bu, 0x11efu, 0x400cu, 0xadde8cde65c85e66uL)
    }
}

private fun abiIEmailMailboxChangeReader_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEmailMailboxChangeReader_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_EmailMailboxChange: CValue<GUID> get() = guidOf(0x81153d29u, 0xd502u, 0x5050u, 0xaf64b1333462d16auL)

private fun abiIEmailMailboxChangeReader_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_EmailMailboxChange(ptr: COpaquePointer) : ComVector<windows.applicationmodel.email.EmailMailboxChange?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.email.EmailMailboxChange? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_2747(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailMailboxChange(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_2748(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ea98fb4u, 0x9e7eu, 0x5caau, 0xa320cc7ab5338084uL)
    }
}

class EmailMailboxChangeReader(ptr: COpaquePointer) : Inspectable(ptr) {
    fun acceptChanges(): Unit = memScoped {
        checkHresult(abiIEmailMailboxChangeReader_6(ptr))
        Unit
    }
    fun acceptChangesThrough(lastChangeToAcknowledge: windows.applicationmodel.email.EmailMailboxChange?): Unit = memScoped {
        checkHresult(abiIEmailMailboxChangeReader_7(ptr, lastChangeToAcknowledge?.ptr))
        Unit
    }
    suspend fun readBatchAsync(): windows.applicationmodel.email.IVectorView_EmailMailboxChange? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailboxChangeReader_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xece9e82bu, 0xbbc1u, 0x5d32u, 0xb3061e4d4501b68auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.email.IVectorView_EmailMailboxChange(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbdbd0ebbu, 0xc53du, 0x4331u, 0x97bebe75a2146a75uL)
    }
}

private fun abiIEmailMailboxChangeTracker_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxChangeTracker_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEmailMailboxChangeTracker_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxChangeTracker_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class EmailMailboxChangeTracker(ptr: COpaquePointer) : Inspectable(ptr) {
    val isTracking: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMailboxChangeTracker_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun enable(): Unit = memScoped {
        checkHresult(abiIEmailMailboxChangeTracker_7(ptr))
        Unit
    }
    fun getChangeReader(): windows.applicationmodel.email.EmailMailboxChangeReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxChangeTracker_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailMailboxChangeReader(it) }
    }
    fun reset(): Unit = memScoped {
        checkHresult(abiIEmailMailboxChangeTracker_9(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7ae48638u, 0x5166u, 0x42b7u, 0x8882fd21c92bdd4buL)
    }
}

object EmailMailboxChangeType {
    const val MessageCreated: Int = 0
    const val MessageModified: Int = 1
    const val MessageDeleted: Int = 2
    const val FolderCreated: Int = 3
    const val FolderModified: Int = 4
    const val FolderDeleted: Int = 5
    const val ChangeTrackingLost: Int = 6
}

private fun abiIEmailMailboxChangedDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class EmailMailboxChangedDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiIEmailMailboxChangedDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x779a74c1u, 0x97c5u, 0x4b54u, 0xb30d306232623e6duL)
    }
}

private fun abiIEmailMailboxChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDeferral(): windows.applicationmodel.email.EmailMailboxChangedDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailMailboxChangedDeferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3cfd5f6eu, 0x1d4u, 0x4e4au, 0xa44cb22dd42ec207uL)
    }
}

private fun abiIEmailMailboxCreateFolderResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxCreateFolderResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxCreateFolderResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEmailMailboxCreateFolderResult_6(ptr, out.ptr))
        out.value
    }
    val folder: windows.applicationmodel.email.EmailFolder? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxCreateFolderResult_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailFolder(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb228557fu, 0x2885u, 0x4998u, 0xb5958a2d374ce950uL)
    }
}

object EmailMailboxCreateFolderStatus {
    const val Success: Int = 0
    const val NetworkError: Int = 1
    const val PermissionsError: Int = 2
    const val ServerError: Int = 3
    const val UnknownFailure: Int = 4
    const val NameCollision: Int = 5
    const val ServerRejected: Int = 6
}

object EmailMailboxDeleteFolderStatus {
    const val Success: Int = 0
    const val NetworkError: Int = 1
    const val PermissionsError: Int = 2
    const val ServerError: Int = 3
    const val UnknownFailure: Int = 4
    const val CouldNotDeleteEverything: Int = 5
}

object EmailMailboxEmptyFolderStatus {
    const val Success: Int = 0
    const val NetworkError: Int = 1
    const val PermissionsError: Int = 2
    const val ServerError: Int = 3
    const val UnknownFailure: Int = 4
    const val CouldNotDeleteEverything: Int = 5
}

object EmailMailboxOtherAppReadAccess {
    const val SystemOnly: Int = 0
    const val Full: Int = 1
    const val None: Int = 2
}

object EmailMailboxOtherAppWriteAccess {
    const val None: Int = 0
    const val Limited: Int = 1
}

private fun abiIEmailMailboxPolicies_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxPolicies_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_EmailMailboxSmimeEncryptionAlgorithm: CValue<GUID> get() = guidOf(0x433b124du, 0x60e6u, 0x5b7au, 0x96bc8681de5f5e75uL)

class IReference_EmailMailboxSmimeEncryptionAlgorithm(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIReference_1_6_2895(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x433b124du, 0x60e6u, 0x5b7au, 0x96bc8681de5f5e75uL)
    }
}

private fun abiIEmailMailboxPolicies_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_EmailMailboxSmimeSigningAlgorithm: CValue<GUID> get() = guidOf(0xe498a622u, 0xf168u, 0x5104u, 0xa53bfaf996f51632uL)

class IReference_EmailMailboxSmimeSigningAlgorithm(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIReference_1_6_2895(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe498a622u, 0xf168u, 0x5104u, 0xa53bfaf996f51632uL)
    }
}

private fun abiIEmailMailboxPolicies_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxPolicies2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxPolicies2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxPolicies(ptr: COpaquePointer) : Inspectable(ptr) {
    val allowedSmimeEncryptionAlgorithmNegotiation: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEmailMailboxPolicies_6(ptr, out.ptr))
        out.value
    }
    val allowSmimeSoftCertificates: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMailboxPolicies_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val requiredSmimeEncryptionAlgorithm: windows.applicationmodel.email.IReference_EmailMailboxSmimeEncryptionAlgorithm? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxPolicies_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.IReference_EmailMailboxSmimeEncryptionAlgorithm(it) }
    }
    val requiredSmimeSigningAlgorithm: windows.applicationmodel.email.IReference_EmailMailboxSmimeSigningAlgorithm? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMailboxPolicies_9(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.IReference_EmailMailboxSmimeSigningAlgorithm(it) }
    }
    val mustEncryptSmimeMessages: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMailboxPolicies2_6(query(this@EmailMailboxPolicies.ptr, guidOf(0xbab58afbu, 0xa14bu, 0x497cu, 0xa8e255eac29cc4b5uL)), out.ptr))
        out.value.toInt() != 0
    }
    val mustSignSmimeMessages: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMailboxPolicies2_7(query(this@EmailMailboxPolicies.ptr, guidOf(0xbab58afbu, 0xa14bu, 0x497cu, 0xa8e255eac29cc4b5uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1f3345c5u, 0x1c3bu, 0x4dc7u, 0xb4106373783e545duL)
    }
}

object EmailMailboxSmimeEncryptionAlgorithm {
    const val Any: Int = 0
    const val TripleDes: Int = 1
    const val Des: Int = 2
    const val RC2128Bit: Int = 3
    const val RC264Bit: Int = 4
    const val RC240Bit: Int = 5
}

object EmailMailboxSmimeSigningAlgorithm {
    const val Any: Int = 0
    const val Sha1: Int = 1
    const val MD5: Int = 2
}

private fun abiIEmailMailboxSyncManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxSyncManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxSyncManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMailboxSyncManager_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMailboxSyncManager(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEmailMailboxSyncManager_6(ptr, out.ptr))
        out.value
    }
    val lastSuccessfulSyncTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIEmailMailboxSyncManager_7(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val lastAttemptedSyncTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIEmailMailboxSyncManager_8(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    suspend fun syncAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMailboxSyncManager_9(ptr, out.ptr))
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
    fun onSyncStatusChanged(handler: (windows.applicationmodel.email.EmailMailboxSyncManager?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x5cbe61bbu, 0xd615u, 0x5b82u, 0xbb11412e32664c07uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.email.EmailMailboxSyncManager(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x517ac55au, 0x3591u, 0x4b5du, 0x85bcc71dde862263uL)
    }
}

object EmailMailboxSyncStatus {
    const val Idle: Int = 0
    const val Syncing: Int = 1
    const val UpToDate: Int = 2
    const val AuthenticationError: Int = 3
    const val PolicyError: Int = 4
    const val UnknownError: Int = 5
    const val ManualAccountRemovalRequired: Int = 6
}

private fun abiIEmailManagerStatics3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_EmailStore: CValue<GUID> get() = guidOf(0x7c9df991u, 0x5d99u, 0x55b4u, 0xb439064edd097ac4uL)

private fun abiIEmailManagerStatics2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIEmailManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class EmailManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun getForUser(user: windows.system.User?): windows.applicationmodel.email.EmailManagerForUser? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailManagerStatics3_6(factory("Windows.ApplicationModel.Email.EmailManager", guidOf(0x4a722395u, 0x843eu, 0x4945u, 0xb3aa349e07a362c5uL)), user?.ptr, out.ptr))
            out.value?.let { windows.applicationmodel.email.EmailManagerForUser(it) }
        }
    
        suspend fun requestStoreAsync(accessType: Int): windows.applicationmodel.email.EmailStore? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIEmailManagerStatics2_6(factory("Windows.ApplicationModel.Email.EmailManager", guidOf(0xac052da3u, 0xb194u, 0x425du, 0xb6d9d0f04135eda2uL)), accessType, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xddb761d3u, 0x71b8u, 0x5c4bu, 0xad8b1e6522664921uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.email.EmailStore(it) }
                }
            }
        }
    
        suspend fun showComposeNewEmailAsync(message: windows.applicationmodel.email.EmailMessage?): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIEmailManagerStatics_6(factory("Windows.ApplicationModel.Email.EmailManager", guidOf(0xf5128654u, 0x55c5u, 0x4890u, 0xa824216c2618ce7fuL)), message?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
    }
}

private fun abiIEmailManagerForUser_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEmailManagerForUser_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIEmailManagerForUser_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailManagerForUser(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun showComposeNewEmailAsync(message: windows.applicationmodel.email.EmailMessage?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailManagerForUser_6(ptr, message?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun requestStoreAsync(accessType: Int): windows.applicationmodel.email.EmailStore? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailManagerForUser_7(ptr, accessType, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xddb761d3u, 0x71b8u, 0x5c4bu, 0xad8b1e6522664921uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.email.EmailStore(it) }
            }
        }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailManagerForUser_8(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf773de9fu, 0x3ca5u, 0x4b0fu, 0x90c1156e40174ce5uL)
    }
}

private fun abiIEmailMeetingInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMeetingInfo_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEmailMeetingInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMeetingInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMeetingInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMeetingInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMeetingInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMeetingInfo_13(self: COpaquePointer?, a0: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIEmailMeetingInfo_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMeetingInfo_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEmailMeetingInfo_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMeetingInfo_17(self: COpaquePointer?, a0: UByte): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEmailMeetingInfo_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMeetingInfo_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMeetingInfo_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMeetingInfo_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_TimeSpan: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)

class IReference_TimeSpan(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_2895(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)
    }
}

private fun abiIEmailMeetingInfo_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMeetingInfo_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMeetingInfo_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMeetingInfo_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMeetingInfo_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMeetingInfo_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMeetingInfo_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMeetingInfo_29(self: COpaquePointer?, a0: ULong): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIEmailMeetingInfo_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMeetingInfo_31(self: COpaquePointer?, a0: Long): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIEmailMeetingInfo2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMeetingInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Email.EmailMeetingInfo"))
    var allowNewTimeProposal: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMeetingInfo_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIEmailMeetingInfo_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var appointmentRoamingId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMeetingInfo_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIEmailMeetingInfo_9(ptr, h0))
        }
    var appointmentOriginalStartTime: windows.applicationmodel.email.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMeetingInfo_10(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIEmailMeetingInfo_11(ptr, q0))
        }
    var duration: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIEmailMeetingInfo_12(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIEmailMeetingInfo_13(ptr, byValue(s0, 8L)))
        }
    var isAllDay: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMeetingInfo_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIEmailMeetingInfo_15(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isResponseRequested: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMeetingInfo_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIEmailMeetingInfo_17(ptr, (if (value) 1 else 0).toUByte()))
        }
    var location: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMeetingInfo_18(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIEmailMeetingInfo_19(ptr, h0))
        }
    var proposedStartTime: windows.applicationmodel.email.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMeetingInfo_20(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIEmailMeetingInfo_21(ptr, q0))
        }
    var proposedDuration: windows.applicationmodel.email.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMeetingInfo_22(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIEmailMeetingInfo_23(ptr, q0))
        }
    var recurrenceStartTime: windows.applicationmodel.email.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMeetingInfo_24(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIEmailMeetingInfo_25(ptr, q0))
        }
    var recurrence: windows.applicationmodel.appointments.AppointmentRecurrence?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMeetingInfo_26(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.AppointmentRecurrence(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIEmailMeetingInfo_27(ptr, value?.ptr))
        }
    var remoteChangeNumber: ULong
        get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIEmailMeetingInfo_28(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEmailMeetingInfo_29(ptr, value))
        }
    var startTime: windows.foundation.DateTime
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIEmailMeetingInfo_30(ptr, out))
        windows.foundation.DateTime.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIEmailMeetingInfo_31(ptr, byValue(s0, 8L)))
        }
    val isReportedOutOfDateByServer: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMeetingInfo2_6(query(this@EmailMeetingInfo.ptr, guidOf(0x7e59386du, 0xb0d9u, 0x4fe5u, 0x867ce31ed2b588b8uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x31c03fa9u, 0x7933u, 0x415fu, 0xa275d165ba07026buL)
    }
}

object EmailMeetingResponseType {
    const val Accept: Int = 0
    const val Decline: Int = 1
    const val Tentative: Int = 2
}

private fun abiIEmailMessage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_EmailRecipient: CValue<GUID> get() = guidOf(0x1151f664u, 0x39c5u, 0x5aaau, 0x8a2e3350e611624buL)

val IID_IVectorView_EmailRecipient: CValue<GUID> get() = guidOf(0xf6d6af60u, 0xf11au, 0x5c03u, 0x80cc473407a5aabfuL)

class IVectorView_EmailRecipient(ptr: COpaquePointer) : ComVector<windows.applicationmodel.email.EmailRecipient?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.email.EmailRecipient? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_2747(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailRecipient(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_2748(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6d6af60u, 0xf11au, 0x5c03u, 0x80cc473407a5aabfuL)
    }
}

class IVector_EmailRecipient(ptr: COpaquePointer) : ComVector<windows.applicationmodel.email.EmailRecipient?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.email.EmailRecipient? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_2823(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailRecipient(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_2824(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.email.IVectorView_EmailRecipient? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_2825(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.IVectorView_EmailRecipient(it) }
    }
    operator fun set(index: UInt, value0: windows.applicationmodel.email.EmailRecipient?): Unit = memScoped {
        checkHresult(abiIVector_1_10_2826(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.applicationmodel.email.EmailRecipient?): Unit = memScoped {
        checkHresult(abiIVector_1_11_2827(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_2828(ptr, index))
        Unit
    }
    fun append(value0: windows.applicationmodel.email.EmailRecipient?): Unit = memScoped {
        checkHresult(abiIVector_1_13_2829(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_2830(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_2831(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1151f664u, 0x39c5u, 0x5aaau, 0x8a2e3350e611624buL)
    }
}

private fun abiIEmailMessage_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_EmailAttachment: CValue<GUID> get() = guidOf(0x7b0ebc8u, 0x70afu, 0x5debu, 0x9861dc93e2b038e9uL)

val IID_IVectorView_EmailAttachment: CValue<GUID> get() = guidOf(0x1d71b8e6u, 0x3f41u, 0x51ccu, 0x894bdbc10ebc9d52uL)

class IVectorView_EmailAttachment(ptr: COpaquePointer) : ComVector<windows.applicationmodel.email.EmailAttachment?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.email.EmailAttachment? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_2747(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailAttachment(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_2748(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d71b8e6u, 0x3f41u, 0x51ccu, 0x894bdbc10ebc9d52uL)
    }
}

class IVector_EmailAttachment(ptr: COpaquePointer) : ComVector<windows.applicationmodel.email.EmailAttachment?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.email.EmailAttachment? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_2823(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailAttachment(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_2824(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.email.IVectorView_EmailAttachment? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_2825(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.IVectorView_EmailAttachment(it) }
    }
    operator fun set(index: UInt, value0: windows.applicationmodel.email.EmailAttachment?): Unit = memScoped {
        checkHresult(abiIVector_1_10_2826(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.applicationmodel.email.EmailAttachment?): Unit = memScoped {
        checkHresult(abiIVector_1_11_2827(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_2828(ptr, index))
        Unit
    }
    fun append(value0: windows.applicationmodel.email.EmailAttachment?): Unit = memScoped {
        checkHresult(abiIVector_1_13_2829(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_2830(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_2831(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7b0ebc8u, 0x70afu, 0x5debu, 0x9861dc93e2b038e9uL)
    }
}

private fun abiIEmailMessage_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEmailMessage2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIEmailMessage2_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_18(self: COpaquePointer?, a0: UInt): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEmailMessage2_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_20(self: COpaquePointer?, a0: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIEmailMessage2_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_23(self: COpaquePointer?, a0: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIEmailMessage2_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_29(self: COpaquePointer?, a0: UByte): Int = method(self, 29).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEmailMessage2_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_31(self: COpaquePointer?, a0: UByte): Int = method(self, 31).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEmailMessage2_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_38(self: COpaquePointer?, a0: Int): Int = method(self, 38).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIEmailMessage2_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_42(self: COpaquePointer?, a0: Int): Int = method(self, 42).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIEmailMessage2_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage2_49(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIEmailMessage2_50(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIEmailMessage3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage3_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIEmailMessage4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessage4_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Email.EmailMessage"))
    var subject: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMessage_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIEmailMessage_7(ptr, h0))
        }
    var body: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMessage_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIEmailMessage_9(ptr, h0))
        }
    val to: windows.applicationmodel.email.IVector_EmailRecipient? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMessage_10(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.IVector_EmailRecipient(it) }
    }
    val cC: windows.applicationmodel.email.IVector_EmailRecipient? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMessage_11(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.IVector_EmailRecipient(it) }
    }
    val bcc: windows.applicationmodel.email.IVector_EmailRecipient? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMessage_12(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.IVector_EmailRecipient(it) }
    }
    val attachments: windows.applicationmodel.email.IVector_EmailAttachment? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMessage_13(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.IVector_EmailAttachment(it) }
    }
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMessage2_6(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), out.ptr))
        takeHstring(out.value)
    }
    var remoteId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMessage2_7(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIEmailMessage2_8(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), h0))
        }
    val mailboxId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMessage2_9(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), out.ptr))
        takeHstring(out.value)
    }
    val conversationId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMessage2_10(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), out.ptr))
        takeHstring(out.value)
    }
    val folderId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMessage2_11(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), out.ptr))
        takeHstring(out.value)
    }
    var allowInternetImages: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMessage2_12(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIEmailMessage2_13(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), (if (value) 1 else 0).toUByte()))
        }
    val changeNumber: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIEmailMessage2_14(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), out.ptr))
        out.value
    }
    var downloadState: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEmailMessage2_15(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEmailMessage2_16(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), value))
        }
    var estimatedDownloadSizeInBytes: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIEmailMessage2_17(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEmailMessage2_18(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), value))
        }
    var flagState: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEmailMessage2_19(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEmailMessage2_20(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), value))
        }
    val hasPartialBodies: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMessage2_21(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), out.ptr))
        out.value.toInt() != 0
    }
    var importance: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEmailMessage2_22(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEmailMessage2_23(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), value))
        }
    val inResponseToMessageId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMessage2_24(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), out.ptr))
        takeHstring(out.value)
    }
    var irmInfo: windows.applicationmodel.email.EmailIrmInfo?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMessage2_25(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailIrmInfo(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIEmailMessage2_26(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), value?.ptr))
        }
    val isDraftMessage: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMessage2_27(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), out.ptr))
        out.value.toInt() != 0
    }
    var isRead: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMessage2_28(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIEmailMessage2_29(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), (if (value) 1 else 0).toUByte()))
        }
    var isSeen: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMessage2_30(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIEmailMessage2_31(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), (if (value) 1 else 0).toUByte()))
        }
    val isServerSearchMessage: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMessage2_32(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), out.ptr))
        out.value.toInt() != 0
    }
    val isSmartSendable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEmailMessage2_33(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), out.ptr))
        out.value.toInt() != 0
    }
    var messageClass: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMessage2_34(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIEmailMessage2_35(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), h0))
        }
    val normalizedSubject: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMessage2_36(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), out.ptr))
        takeHstring(out.value)
    }
    var originalCodePage: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEmailMessage2_37(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEmailMessage2_38(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), value))
        }
    var preview: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMessage2_39(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIEmailMessage2_40(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), h0))
        }
    var lastResponseKind: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEmailMessage2_41(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEmailMessage2_42(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), value))
        }
    var sender: windows.applicationmodel.email.EmailRecipient?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMessage2_43(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailRecipient(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIEmailMessage2_44(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), value?.ptr))
        }
    var sentTime: windows.applicationmodel.email.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMessage2_45(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), out.ptr))
        out.value?.let { windows.applicationmodel.email.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIEmailMessage2_46(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), q0))
        }
    var meetingInfo: windows.applicationmodel.email.EmailMeetingInfo?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMessage2_47(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailMeetingInfo(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIEmailMessage2_48(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), value?.ptr))
        }
    fun getBodyStream(type: Int): windows.storage.streams.IRandomAccessStreamReference? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMessage2_49(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), type, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
    fun setBodyStream(type: Int, stream: Inspectable?): Unit = memScoped {
        val q1 = stream?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
        checkHresult(abiIEmailMessage2_50(query(this@EmailMessage.ptr, guidOf(0xfdc8248bu, 0x9f1au, 0x44dbu, 0xbd3c65c384770f86uL)), type, q1))
        Unit
    }
    var smimeData: windows.storage.streams.IRandomAccessStreamReference?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMessage3_6(query(this@EmailMessage.ptr, guidOf(0xa1ea675cu, 0xe598u, 0x4d29u, 0xa018fc7b7eece0a1uL)), out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
            checkHresult(abiIEmailMessage3_7(query(this@EmailMessage.ptr, guidOf(0xa1ea675cu, 0xe598u, 0x4d29u, 0xa018fc7b7eece0a1uL)), q0))
        }
    var smimeKind: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEmailMessage3_8(query(this@EmailMessage.ptr, guidOf(0xa1ea675cu, 0xe598u, 0x4d29u, 0xa018fc7b7eece0a1uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEmailMessage3_9(query(this@EmailMessage.ptr, guidOf(0xa1ea675cu, 0xe598u, 0x4d29u, 0xa018fc7b7eece0a1uL)), value))
        }
    val replyTo: windows.applicationmodel.email.IVector_EmailRecipient? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMessage4_6(query(this@EmailMessage.ptr, guidOf(0x317cf181u, 0x3e7fu, 0x4a05u, 0x83943e10336dd435uL)), out.ptr))
        out.value?.let { windows.applicationmodel.email.IVector_EmailRecipient(it) }
    }
    var sentRepresenting: windows.applicationmodel.email.EmailRecipient?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMessage4_7(query(this@EmailMessage.ptr, guidOf(0x317cf181u, 0x3e7fu, 0x4a05u, 0x83943e10336dd435uL)), out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailRecipient(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIEmailMessage4_8(query(this@EmailMessage.ptr, guidOf(0x317cf181u, 0x3e7fu, 0x4a05u, 0x83943e10336dd435uL)), value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6c6d948du, 0x80b5u, 0x48f8u, 0xb0b1e04e430f44e5uL)
    }
}

val IID_IVectorView_EmailMessage: CValue<GUID> get() = guidOf(0x51b8edf2u, 0x6ca6u, 0x55deu, 0xbe451d1fc51df076uL)

private fun abiIEmailMessageBatch_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailMessageBatch_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMessageBatch(ptr: COpaquePointer) : Inspectable(ptr) {
    val messages: windows.applicationmodel.email.IVectorView_EmailMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailMessageBatch_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.IVectorView_EmailMessage(it) }
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEmailMessageBatch_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x605cd08fu, 0x25d9u, 0x4f1bu, 0x9e510514c0149653uL)
    }
}

object EmailMessageBodyKind {
    const val Html: Int = 0
    const val PlainText: Int = 1
}

object EmailMessageDownloadState {
    const val PartiallyDownloaded: Int = 0
    const val Downloading: Int = 1
    const val Downloaded: Int = 2
    const val Failed: Int = 3
}

val IID_IAsyncOperation_EmailMessageBatch: CValue<GUID> get() = guidOf(0x37fea119u, 0xf1eu, 0x5012u, 0x88bbf0179f8f4de5uL)

private fun abiIEmailMessageReader_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailMessageReader(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun readBatchAsync(): windows.applicationmodel.email.EmailMessageBatch? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailMessageReader_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb6674195u, 0x87f8u, 0x5575u, 0x91089c5621d529b1uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.email.EmailMessageBatch(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f4abe9fu, 0x6213u, 0x4a85u, 0xa3b0f92d1a839d19uL)
    }
}

object EmailMessageResponseKind {
    const val None: Int = 0
    const val Reply: Int = 1
    const val ReplyAll: Int = 2
    const val Forward: Int = 3
}

object EmailMessageSmimeKind {
    const val None: Int = 0
    const val ClearSigned: Int = 1
    const val OpaqueSigned: Int = 2
    const val Encrypted: Int = 3
}

object EmailQueryKind {
    const val All: Int = 0
    const val Important: Int = 1
    const val Flagged: Int = 2
    const val Unread: Int = 3
    const val Read: Int = 4
    const val Unseen: Int = 5
}

private fun abiIEmailQueryOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailQueryOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailQueryOptions_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIEmailQueryOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailQueryOptions_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIEmailQueryOptions_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailQueryOptions_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIEmailQueryOptions_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailQueryOptionsFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEmailQueryOptionsFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

class EmailQueryOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Email.EmailQueryOptions"))
    constructor(text: String) : this(newEmailQueryOptions0(text))
    constructor(text: String, fields: UInt) : this(newEmailQueryOptions1(text, fields))
    val textSearch: windows.applicationmodel.email.EmailQueryTextSearch? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailQueryOptions_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailQueryTextSearch(it) }
    }
    var sortDirection: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEmailQueryOptions_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEmailQueryOptions_8(ptr, value))
        }
    var sortProperty: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEmailQueryOptions_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEmailQueryOptions_10(ptr, value))
        }
    var kind: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEmailQueryOptions_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEmailQueryOptions_12(ptr, value))
        }
    val folderIds: windows.applicationmodel.email.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailQueryOptions_13(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.IVector_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x45504b9bu, 0x3e7fu, 0x4d52u, 0xb6ddd6fd4e1fbd9auL)
    }
}

private fun newEmailQueryOptions0(text: String): COpaquePointer = memScoped {
    val h0 = hstringOf(text)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIEmailQueryOptionsFactory_6(factory("Windows.ApplicationModel.Email.EmailQueryOptions", guidOf(0x88f1a1b8u, 0x78abu, 0x4ee8u, 0xb4e3046d6e2fe5e2uL)), h0, out.ptr))
    out.value!!
}

private fun newEmailQueryOptions1(text: String, fields: UInt): COpaquePointer = memScoped {
    val h0 = hstringOf(text)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIEmailQueryOptionsFactory_7(factory("Windows.ApplicationModel.Email.EmailQueryOptions", guidOf(0x88f1a1b8u, 0x78abu, 0x4ee8u, 0xb4e3046d6e2fe5e2uL)), h0, fields, out.ptr))
    out.value!!
}

object EmailQuerySearchFields {
    const val None: Int = 0
    const val Subject: Int = 1
    const val Sender: Int = 2
    const val Preview: Int = 4
    const val Recipients: Int = 8
    const val All: Int = -1
}

object EmailQuerySearchScope {
    const val Local: Int = 0
    const val Server: Int = 1
}

object EmailQuerySortDirection {
    const val Descending: Int = 0
    const val Ascending: Int = 1
}

object EmailQuerySortProperty {
    const val Date: Int = 0
}

private fun abiIEmailQueryTextSearch_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailQueryTextSearch_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEmailQueryTextSearch_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailQueryTextSearch_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIEmailQueryTextSearch_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailQueryTextSearch_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailQueryTextSearch(ptr: COpaquePointer) : Inspectable(ptr) {
    var fields: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIEmailQueryTextSearch_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEmailQueryTextSearch_7(ptr, value))
        }
    var searchScope: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEmailQueryTextSearch_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEmailQueryTextSearch_9(ptr, value))
        }
    var text: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailQueryTextSearch_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIEmailQueryTextSearch_11(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9fa0a288u, 0x3c5du, 0x46a5u, 0xa6e231d6fd17e540uL)
    }
}

private fun abiIEmailRecipient_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailRecipient_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailRecipient_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailRecipient_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailRecipientFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEmailRecipientFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class EmailRecipient(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Email.EmailRecipient"))
    constructor(address0: String) : this(newEmailRecipient0(address0))
    constructor(address0: String, name: String) : this(newEmailRecipient1(address0, name))
    var name: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailRecipient_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIEmailRecipient_7(ptr, h0))
        }
    var address: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailRecipient_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIEmailRecipient_9(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcae825b3u, 0x4478u, 0x4814u, 0xb900c902b5e19b53uL)
    }
}

private fun newEmailRecipient0(address0: String): COpaquePointer = memScoped {
    val h0 = hstringOf(address0)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIEmailRecipientFactory_6(factory("Windows.ApplicationModel.Email.EmailRecipient", guidOf(0x5500b84du, 0xc79au, 0x4ef8u, 0xb909722e18e3935duL)), h0, out.ptr))
    out.value!!
}

private fun newEmailRecipient1(address0: String, name: String): COpaquePointer = memScoped {
    val h0 = hstringOf(address0)
    val h1 = hstringOf(name)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIEmailRecipientFactory_7(factory("Windows.ApplicationModel.Email.EmailRecipient", guidOf(0x5500b84du, 0xc79au, 0x4ef8u, 0xb909722e18e3935duL)), h0, h1, out.ptr))
    out.value!!
}

private fun abiIEmailRecipientResolutionResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_Certificate: CValue<GUID> get() = guidOf(0x963f7013u, 0x77c2u, 0x51c5u, 0x8038b5bcef633edbuL)

class IVectorView_Certificate(ptr: COpaquePointer) : ComVector<windows.security.cryptography.certificates.Certificate?>(ptr) {
    override operator fun get(index: UInt): windows.security.cryptography.certificates.Certificate? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_2747(ptr, index, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.Certificate(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_2748(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x963f7013u, 0x77c2u, 0x51c5u, 0x8038b5bcef633edbuL)
    }
}

private fun abiIEmailRecipientResolutionResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailRecipientResolutionResult2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmailRecipientResolutionResult(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Email.EmailRecipientResolutionResult"))
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEmailRecipientResolutionResult_6(ptr, out.ptr))
        out.value
    }
    val publicKeys: windows.applicationmodel.email.IVectorView_Certificate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailRecipientResolutionResult_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.IVectorView_Certificate(it) }
    }
    fun setPublicKeys(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0xc7d1423u, 0xe8fdu, 0x5a91u, 0xb55c8bfbe7ac2d40uL)) }
        checkHresult(abiIEmailRecipientResolutionResult2_7(query(this@EmailRecipientResolutionResult.ptr, guidOf(0x5e420bb6u, 0xce5bu, 0x4bdeu, 0xb9d4e16da0b09fcauL)), q0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x918338fau, 0x8d8du, 0x4573u, 0x80d107172a34b98duL)
    }
}

object EmailRecipientResolutionStatus {
    const val Success: Int = 0
    const val RecipientNotFound: Int = 1
    const val AmbiguousRecipient: Int = 2
    const val NoCertificate: Int = 3
    const val CertificateRequestLimitReached: Int = 4
    const val CannotResolveDistributionList: Int = 5
    const val ServerError: Int = 6
    const val UnknownFailure: Int = 7
}

object EmailSpecialFolderKind {
    const val None: Int = 0
    const val Root: Int = 1
    const val Inbox: Int = 2
    const val Outbox: Int = 3
    const val Drafts: Int = 4
    const val DeletedItems: Int = 5
    const val Sent: Int = 6
}

val IID_IAsyncOperation_IVectorView_EmailMailbox: CValue<GUID> get() = guidOf(0x5bed07ecu, 0xf5d5u, 0x5b25u, 0xb0679b22a4a762eauL)

private fun abiIEmailStore_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_EmailMailbox(ptr: COpaquePointer) : ComVector<windows.applicationmodel.email.EmailMailbox?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.email.EmailMailbox? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_2747(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailMailbox(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_2748(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd4816e16u, 0x43c9u, 0x5b63u, 0xa4446189acb56f6euL)
    }
}

private fun abiIEmailStore_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailStore_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEmailStore_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailStore_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_EmailMailbox: CValue<GUID> get() = guidOf(0x6f01f05eu, 0x988du, 0x5b28u, 0xaba8dbaabb4eb0d9uL)

private fun abiIEmailStore_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEmailStore_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEmailStore_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEmailStore_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEmailStore_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIEmailStore_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class EmailStore(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun findMailboxesAsync(): windows.applicationmodel.email.IVectorView_EmailMailbox? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailStore_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x478ddb6au, 0xe122u, 0x5832u, 0x8263f3d90a1f5377uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.email.IVectorView_EmailMailbox(it) }
            }
        }
    }
    fun getConversationReader(): windows.applicationmodel.email.EmailConversationReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailStore_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailConversationReader(it) }
    }
    fun getConversationReader(options: windows.applicationmodel.email.EmailQueryOptions?): windows.applicationmodel.email.EmailConversationReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailStore_8(ptr, options?.ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailConversationReader(it) }
    }
    fun getMessageReader(): windows.applicationmodel.email.EmailMessageReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailStore_9(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailMessageReader(it) }
    }
    fun getMessageReader(options: windows.applicationmodel.email.EmailQueryOptions?): windows.applicationmodel.email.EmailMessageReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmailStore_10(ptr, options?.ptr, out.ptr))
        out.value?.let { windows.applicationmodel.email.EmailMessageReader(it) }
    }
    suspend fun getMailboxAsync(id: String): windows.applicationmodel.email.EmailMailbox? {
        val operation = memScoped {
            val h0 = hstringOf(id)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailStore_11(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x4d5f57dfu, 0xe0dcu, 0x5cf5u, 0xb2e5fa1e5c0006fauL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.email.EmailMailbox(it) }
            }
        }
    }
    suspend fun getConversationAsync(id: String): windows.applicationmodel.email.EmailConversation? {
        val operation = memScoped {
            val h0 = hstringOf(id)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailStore_12(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x294c89du, 0x8d98u, 0x5342u, 0xb82f01102415c870uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.email.EmailConversation(it) }
            }
        }
    }
    suspend fun getFolderAsync(id: String): windows.applicationmodel.email.EmailFolder? {
        val operation = memScoped {
            val h0 = hstringOf(id)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailStore_13(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf1b66ef7u, 0x525u, 0x5da5u, 0xa3d6b25b3f533aa1uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.email.EmailFolder(it) }
            }
        }
    }
    suspend fun getMessageAsync(id: String): windows.applicationmodel.email.EmailMessage? {
        val operation = memScoped {
            val h0 = hstringOf(id)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailStore_14(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x69d11d1eu, 0xf0bbu, 0x5f1bu, 0xacb5120c26febdeduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.email.EmailMessage(it) }
            }
        }
    }
    suspend fun createMailboxAsync(accountName: String, accountAddress: String): windows.applicationmodel.email.EmailMailbox? {
        val operation = memScoped {
            val h0 = hstringOf(accountName)
            val h1 = hstringOf(accountAddress)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailStore_15(ptr, h0, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x4d5f57dfu, 0xe0dcu, 0x5cf5u, 0xb2e5fa1e5c0006fauL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.email.EmailMailbox(it) }
            }
        }
    }
    suspend fun createMailboxAsync(accountName: String, accountAddress: String, userDataAccountId: String): windows.applicationmodel.email.EmailMailbox? {
        val operation = memScoped {
            val h0 = hstringOf(accountName)
            val h1 = hstringOf(accountAddress)
            val h2 = hstringOf(userDataAccountId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEmailStore_16(ptr, h0, h1, h2, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x4d5f57dfu, 0xe0dcu, 0x5cf5u, 0xb2e5fa1e5c0006fauL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.email.EmailMailbox(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf803226eu, 0x9137u, 0x4f8bu, 0xa470279ac3058eb6uL)
    }
}

object EmailStoreAccessType {
    const val AppMailboxesReadWrite: Int = 0
    const val AllMailboxesLimitedReadWrite: Int = 1
}

class EmailStoreNotificationTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xce17563cu, 0x46e6u, 0x43c9u, 0x96f7facf7dd710cbuL)
    }
}

