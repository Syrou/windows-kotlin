@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ai.actions

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIActionEntity_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionEntity_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionEntity2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class ActionEntity(ptr: COpaquePointer) : Inspectable(ptr) {
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActionEntity_6(ptr, out.ptr))
        out.value
    }
    val displayInfo: windows.ai.actions.ActionEntityDisplayInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionEntity_7(ptr, out.ptr))
        out.value?.let { windows.ai.actions.ActionEntityDisplayInfo(it) }
    }
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionEntity2_6(query(this@ActionEntity.ptr, guidOf(0x98fe136du, 0xdd3au, 0x58c1u, 0xaf76feb4e19dce9euL)), out.ptr))
        takeHstring(out.value)
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6(query(this@ActionEntity.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x445e700fu, 0x2122u, 0x5668u, 0x9a164cab2982c5f4uL)
    }
}

private fun abiIActionEntityDisplayInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ActionEntityDisplayInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val title: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionEntityDisplayInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6(query(this@ActionEntityDisplayInfo.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x57a9edeu, 0x3e1u, 0x55c6u, 0xacbac7056216735auL)
    }
}

private fun abiIActionEntityFactory2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActionEntityFactory2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActionEntityFactory2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActionEntityFactory2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActionEntityFactory3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3), address(a4), address(a5), address(a6), address(a7), address(a8))

private fun abiIActionEntityFactory3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIActionEntityFactory3_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIActionEntityFactory4_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActionEntityFactory5_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActionEntityFactory6_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IMapView_String_Object: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)

private fun abiIMapView_2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)
    }
}

private fun abiIActionEntityFactory7_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class ActionEntityFactory(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createFileEntity(path: String): windows.ai.actions.FileActionEntity? = memScoped {
        val h0 = hstringOf(path)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionEntityFactory2_6(ptr, h0, out.ptr))
        out.value?.let { windows.ai.actions.FileActionEntity(it) }
    }
    fun createDocumentEntity(path: String): windows.ai.actions.DocumentActionEntity? = memScoped {
        val h0 = hstringOf(path)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionEntityFactory2_7(ptr, h0, out.ptr))
        out.value?.let { windows.ai.actions.DocumentActionEntity(it) }
    }
    fun createPhotoEntity(path: String): windows.ai.actions.PhotoActionEntity? = memScoped {
        val h0 = hstringOf(path)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionEntityFactory2_8(ptr, h0, out.ptr))
        out.value?.let { windows.ai.actions.PhotoActionEntity(it) }
    }
    fun createTextEntity(text: String): windows.ai.actions.TextActionEntity? = memScoped {
        val h0 = hstringOf(text)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionEntityFactory2_9(ptr, h0, out.ptr))
        out.value?.let { windows.ai.actions.TextActionEntity(it) }
    }
    fun createRemoteFileEntity(sourceId: String, fileKind: Int, sourceUri: windows.foundation.Uri?, fileId: String, contentType: String, driveId: String, accountId: String, extension: String): windows.ai.actions.RemoteFileActionEntity? = memScoped {
        val h0 = hstringOf(sourceId)
        val h3 = hstringOf(fileId)
        val h4 = hstringOf(contentType)
        val h5 = hstringOf(driveId)
        val h6 = hstringOf(accountId)
        val h7 = hstringOf(extension)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionEntityFactory3_6(query(this@ActionEntityFactory.ptr, guidOf(0x4910e689u, 0xb5u, 0x56bbu, 0x9c650fcc76215283uL)), h0, fileKind, sourceUri?.ptr, h3, h4, h5, h6, h7, out.ptr))
        out.value?.let { windows.ai.actions.RemoteFileActionEntity(it) }
    }
    fun createTextEntity(text: String, textFormat: Int): windows.ai.actions.TextActionEntity? = memScoped {
        val h0 = hstringOf(text)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionEntityFactory3_7(query(this@ActionEntityFactory.ptr, guidOf(0x4910e689u, 0xb5u, 0x56bbu, 0x9c650fcc76215283uL)), h0, textFormat, out.ptr))
        out.value?.let { windows.ai.actions.TextActionEntity(it) }
    }
    fun createStreamingTextActionEntityWriter(textFormat: Int): windows.ai.actions.StreamingTextActionEntityWriter? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionEntityFactory3_8(query(this@ActionEntityFactory.ptr, guidOf(0x4910e689u, 0xb5u, 0x56bbu, 0x9c650fcc76215283uL)), textFormat, out.ptr))
        out.value?.let { windows.ai.actions.StreamingTextActionEntityWriter(it) }
    }
    fun createContactEntity(contact: windows.applicationmodel.contacts.Contact?): windows.ai.actions.ContactActionEntity? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionEntityFactory4_7(query(this@ActionEntityFactory.ptr, guidOf(0x332eda05u, 0xde0eu, 0x5a58u, 0xb318a2ad771f013duL)), contact?.ptr, out.ptr))
        out.value?.let { windows.ai.actions.ContactActionEntity(it) }
    }
    fun createUriEntity(Uri: windows.foundation.Uri?): windows.ai.actions.UriActionEntity? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionEntityFactory5_6(query(this@ActionEntityFactory.ptr, guidOf(0xb59faab1u, 0xcfe4u, 0x564au, 0xa5ba53ad7ff6f924uL)), Uri?.ptr, out.ptr))
        out.value?.let { windows.ai.actions.UriActionEntity(it) }
    }
    fun createDateTimeEntity(dateTime: windows.foundation.DateTime): windows.ai.actions.DateTimeActionEntity? = memScoped {
        val s0 = allocArray<LongVar>(1)
        dateTime.write(s0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionEntityFactory6_6(query(this@ActionEntityFactory.ptr, guidOf(0xda7123dau, 0x5639u, 0x590fu, 0xa2dbc3b5e221f3b6uL)), byValue(s0, 8L), out.ptr))
        out.value?.let { windows.ai.actions.DateTimeActionEntity(it) }
    }
    fun createCustomTextEntity(kind: String, keyPhrase: String, props: Inspectable?): windows.ai.actions.CustomTextActionEntity? = memScoped {
        val h0 = hstringOf(kind)
        val h1 = hstringOf(keyPhrase)
        val q2 = props?.let { query(it.ptr, guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionEntityFactory7_6(query(this@ActionEntityFactory.ptr, guidOf(0xb814b8d5u, 0xc9b2u, 0x51b5u, 0xa3429fe054d8a1ebuL)), h0, h1, q2, out.ptr))
        out.value?.let { windows.ai.actions.CustomTextActionEntity(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6(query(this@ActionEntityFactory.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea2fb6a5u, 0xec6du, 0x5180u, 0x9d30bc663b84e7b8uL)
    }
}

object ActionEntityKind {
    const val None: Int = 0
    const val Document: Int = 1
    const val File: Int = 2
    const val Photo: Int = 3
    const val Text: Int = 4
    const val StreamingText: Int = 5
    const val RemoteFile: Int = 6
    const val Table: Int = 7
    const val Contact: Int = 8
    const val Uri: Int = 9
    const val Array: Int = 10
    const val Appointment: Int = 11
    const val Date: Int = 12
    const val CustomText: Int = 13
}

object ActionEntityTextFormat {
    const val Plain: Int = 0
    const val Markdown: Int = 1
}

private fun abiIActionFeedback_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ActionFeedback(ptr: COpaquePointer) : Inspectable(ptr) {
    val feedbackKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActionFeedback_6(ptr, out.ptr))
        out.value
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6(query(this@ActionFeedback.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa12ee7abu, 0x2454u, 0x56c9u, 0xbbdfc089457fbc5euL)
    }
}

object ActionFeedbackKind {
    const val Positive: Int = 0
    const val Negative: Int = 1
}

private fun abiIActionInvocationContext_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionInvocationContext_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActionInvocationContext_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActionInvocationContext_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionInvocationContext_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIActionInvocationContext_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionInvocationContext_14(self: COpaquePointer?, a0: Long): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIActionInvocationContext2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionInvocationContext2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionInvocationContext2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionInvocationContext2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ActionInvocationContext(ptr: COpaquePointer) : Inspectable(ptr) {
    val entityFactory: windows.ai.actions.ActionEntityFactory? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionInvocationContext_6(ptr, out.ptr))
        out.value?.let { windows.ai.actions.ActionEntityFactory(it) }
    }
    fun setInputEntity(inputName: String, inputValue: windows.ai.actions.ActionEntity?): Unit = memScoped {
        val h0 = hstringOf(inputName)
        checkHresult(abiIActionInvocationContext_7(ptr, h0, inputValue?.ptr))
        Unit
    }
    fun setOutputEntity(outputName: String, outputValue: windows.ai.actions.ActionEntity?): Unit = memScoped {
        val h0 = hstringOf(outputName)
        checkHresult(abiIActionInvocationContext_9(ptr, h0, outputValue?.ptr))
        Unit
    }
    var result: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActionInvocationContext_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIActionInvocationContext_12(ptr, value))
        }
    var extendedError: windows.foundation.HResult
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIActionInvocationContext_13(ptr, out))
        windows.foundation.HResult.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIActionInvocationContext_14(ptr, byValue(s0, 4L)))
        }
    val invokerWindowId: windows.ui.WindowId get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIActionInvocationContext2_6(query(this@ActionInvocationContext.ptr, guidOf(0x7c843086u, 0x9279u, 0x5bcdu, 0x8f2ed15121e7a827uL)), out))
        windows.ui.WindowId.read(out)
    }
    val helpDetails: windows.ai.actions.ActionInvocationHelpDetails? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionInvocationContext2_7(query(this@ActionInvocationContext.ptr, guidOf(0x7c843086u, 0x9279u, 0x5bcdu, 0x8f2ed15121e7a827uL)), out.ptr))
        out.value?.let { windows.ai.actions.ActionInvocationHelpDetails(it) }
    }
    val actionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionInvocationContext2_8(query(this@ActionInvocationContext.ptr, guidOf(0x7c843086u, 0x9279u, 0x5bcdu, 0x8f2ed15121e7a827uL)), out.ptr))
        takeHstring(out.value)
    }
    val invokerAppUserModelId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionInvocationContext2_9(query(this@ActionInvocationContext.ptr, guidOf(0x7c843086u, 0x9279u, 0x5bcdu, 0x8f2ed15121e7a827uL)), out.ptr))
        takeHstring(out.value)
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6(query(this@ActionInvocationContext.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc32b622eu, 0x86e1u, 0x5ebau, 0x9661605910104978uL)
    }
}

private fun abiIActionInvocationHelpDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionInvocationHelpDetails_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIActionInvocationHelpDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionInvocationHelpDetails_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionInvocationHelpDetails_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionInvocationHelpDetails_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionInvocationHelpDetails_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionInvocationHelpDetails_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionInvocationHelpDetails_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionInvocationHelpDetails_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ActionInvocationHelpDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    var kind: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActionInvocationHelpDetails_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIActionInvocationHelpDetails_7(ptr, value))
        }
    var title: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionInvocationHelpDetails_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIActionInvocationHelpDetails_9(ptr, h0))
        }
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionInvocationHelpDetails_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIActionInvocationHelpDetails_11(ptr, h0))
        }
    var helpUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionInvocationHelpDetails_12(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIActionInvocationHelpDetails_13(ptr, value?.ptr))
        }
    var helpUriDescription: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionInvocationHelpDetails_14(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIActionInvocationHelpDetails_15(ptr, h0))
        }
    fun onChanged(handler: (windows.ai.actions.ActionInvocationHelpDetails?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@ActionInvocationHelpDetails.ptr, guidOf(0x307f6ba5u, 0x5fdau, 0x59f1u, 0x97221859801ad550uL)), 6, 7, delegate2(guidOf(0xb40f316fu, 0xed8eu, 0x58bau, 0x92747ceec66746b2uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ai.actions.ActionInvocationHelpDetails(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6(query(this@ActionInvocationHelpDetails.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5430f272u, 0x78fu, 0x5722u, 0x8f7d90cf8ddd595euL)
    }
}

object ActionInvocationHelpKind {
    const val None: Int = 0
    const val Error: Int = 1
    const val Warning: Int = 2
}

object ActionInvocationResult {
    const val Success: Int = 0
    const val UserCanceled: Int = 1
    const val Unsupported: Int = 2
    const val Unavailable: Int = 3
}

private fun abiIActionRuntime_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionRuntime_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionRuntime_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActionRuntime2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIActionRuntime2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIActionRuntime2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActionRuntime3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIActionRuntime3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActionRuntime3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionRuntime4_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActionRuntime5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionRuntimeStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ActionRuntime(ptr: COpaquePointer) : Inspectable(ptr) {
    val actionCatalog: windows.ai.actions.hosting.ActionCatalog? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionRuntime_6(ptr, out.ptr))
        out.value?.let { windows.ai.actions.hosting.ActionCatalog(it) }
    }
    val entityFactory: windows.ai.actions.ActionEntityFactory? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionRuntime_7(ptr, out.ptr))
        out.value?.let { windows.ai.actions.ActionEntityFactory(it) }
    }
    fun createInvocationContext(actionId: String): windows.ai.actions.ActionInvocationContext? = memScoped {
        val h0 = hstringOf(actionId)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionRuntime_8(ptr, h0, out.ptr))
        out.value?.let { windows.ai.actions.ActionInvocationContext(it) }
    }
    fun createActionFeedback(feedbackKind: Int): windows.ai.actions.ActionFeedback? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionRuntime2_6(query(this@ActionRuntime.ptr, guidOf(0x2da4d2c0u, 0xe593u, 0x5350u, 0x814315bb24f63411uL)), feedbackKind, out.ptr))
        out.value?.let { windows.ai.actions.ActionFeedback(it) }
    }
    fun setActionAvailability(actionId: String, isAvailable: Boolean): Unit = memScoped {
        val h0 = hstringOf(actionId)
        checkHresult(abiIActionRuntime2_7(query(this@ActionRuntime.ptr, guidOf(0x2da4d2c0u, 0xe593u, 0x5350u, 0x814315bb24f63411uL)), h0, (if (isAvailable) 1 else 0).toUByte()))
        Unit
    }
    fun getActionAvailability(actionId: String): Boolean = memScoped {
        val h0 = hstringOf(actionId)
        val out = alloc<UByteVar>()
        checkHresult(abiIActionRuntime2_8(query(this@ActionRuntime.ptr, guidOf(0x2da4d2c0u, 0xe593u, 0x5350u, 0x814315bb24f63411uL)), h0, out.ptr))
        out.value.toInt() != 0
    }
    fun createInvocationContextWithWindowId(actionId: String, invokerWindowId: windows.ui.WindowId): windows.ai.actions.ActionInvocationContext? = memScoped {
        val h0 = hstringOf(actionId)
        val s1 = allocArray<LongVar>(1)
        invokerWindowId.write(s1)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionRuntime3_6(query(this@ActionRuntime.ptr, guidOf(0xf020c3c0u, 0xcaecu, 0x5928u, 0xad0081069b80fbc1uL)), h0, byValue(s1, 8L), out.ptr))
        out.value?.let { windows.ai.actions.ActionInvocationContext(it) }
    }
    fun getActionEntityById(entityId: String): windows.ai.actions.ActionEntity? = memScoped {
        val h0 = hstringOf(entityId)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionRuntime3_7(query(this@ActionRuntime.ptr, guidOf(0xf020c3c0u, 0xcaecu, 0x5928u, 0xad0081069b80fbc1uL)), h0, out.ptr))
        out.value?.let { windows.ai.actions.ActionEntity(it) }
    }
    val latestSupportedSchemaVersion: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIActionRuntime3_8(query(this@ActionRuntime.ptr, guidOf(0xf020c3c0u, 0xcaecu, 0x5928u, 0xad0081069b80fbc1uL)), out.ptr))
        out.value
    }
    fun getActionInvocationContextFromToken(token: String): windows.ai.actions.ActionInvocationContext? = memScoped {
        val h0 = hstringOf(token)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionRuntime4_6(query(this@ActionRuntime.ptr, guidOf(0x6851dcdu, 0xc743u, 0x5c7fu, 0x88a1bbaeb02f5e28uL)), h0, out.ptr))
        out.value?.let { windows.ai.actions.ActionInvocationContext(it) }
    }
    val customEntityStore: windows.ai.actions.CustomActionEntityStore? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionRuntime5_6(query(this@ActionRuntime.ptr, guidOf(0xc2e995b1u, 0x52a9u, 0x5f3au, 0xbebba04655e96218uL)), out.ptr))
        out.value?.let { windows.ai.actions.CustomActionEntityStore(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6(query(this@ActionRuntime.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x206efa2cu, 0xc909u, 0x508au, 0xb4b09482be96db9cuL)
        fun getDefault(): windows.ai.actions.ActionRuntime? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIActionRuntimeStatics_6(factory("Windows.AI.Actions.ActionRuntime", guidOf(0x2c697aabu, 0x55f2u, 0x55aau, 0x9d63a73ec190cecduL)), out.ptr))
            out.value?.let { windows.ai.actions.ActionRuntime(it) }
        }
    
    }
}

private fun abiIAppointmentActionEntity_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentActionEntity_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppointmentActionEntity(ptr: COpaquePointer) : Inspectable(ptr) {
    val sourceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentActionEntity_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val appointment: windows.applicationmodel.appointments.Appointment? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentActionEntity_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.Appointment(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29daa00eu, 0xb474u, 0x581cu, 0xb5556187d1aa8231uL)
    }
}

private fun abiIArrayActionEntity_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIArrayActionEntity2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ArrayActionEntity(ptr: COpaquePointer) : Inspectable(ptr) {
    val elementKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIArrayActionEntity_6(ptr, out.ptr))
        out.value
    }
    val customElementKind: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIArrayActionEntity2_6(query(this@ArrayActionEntity.ptr, guidOf(0x7366e049u, 0x7fe8u, 0x5df9u, 0xbbcacea5c0f3d316uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x45798e78u, 0x1059u, 0x5311u, 0x8a1bde0081a4ca3buL)
    }
}

private fun abiIContactActionEntity_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactActionEntity(ptr: COpaquePointer) : Inspectable(ptr) {
    val contact: windows.applicationmodel.contacts.Contact? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactActionEntity_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.Contact(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x458c3e07u, 0x5892u, 0x5485u, 0xbd9b8f7a540c9501uL)
    }
}

private fun abiICustomActionEntityStore_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICustomActionEntityStore_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICustomActionEntityStore_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CustomActionEntityStore(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getLastModifiedTime(kind: String): windows.foundation.DateTime = memScoped {
        val h0 = hstringOf(kind)
        val out = allocArray<LongVar>(1)
        checkHresult(abiICustomActionEntityStore_6(ptr, h0, out))
        windows.foundation.DateTime.read(out)
    }
    fun insert(entity: windows.ai.actions.CustomTextActionEntity?): Unit = memScoped {
        checkHresult(abiICustomActionEntityStore_7(ptr, entity?.ptr))
        Unit
    }
    fun delete(kind: String): Unit = memScoped {
        val h0 = hstringOf(kind)
        checkHresult(abiICustomActionEntityStore_9(ptr, h0))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6(query(this@CustomActionEntityStore.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfa7b44d0u, 0x1762u, 0x5828u, 0x9938e7cae5199e01uL)
    }
}

private fun abiICustomTextActionEntity_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICustomTextActionEntity_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICustomTextActionEntity_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CustomTextActionEntity(ptr: COpaquePointer) : Inspectable(ptr) {
    val customTextKind: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICustomTextActionEntity_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val keyPhrase: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICustomTextActionEntity_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val properties: windows.ai.actions.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICustomTextActionEntity_8(ptr, out.ptr))
        out.value?.let { windows.ai.actions.IMapView_String_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50eaac95u, 0x1d6cu, 0x54b0u, 0x8963e38dea3f6aecuL)
    }
}

private fun abiIDateTimeActionEntity_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DateTimeActionEntity(ptr: COpaquePointer) : Inspectable(ptr) {
    val dateTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDateTimeActionEntity_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd5a0880u, 0xeeaeu, 0x553au, 0xbfeda9229d57447duL)
    }
}

private fun abiIDocumentActionEntity_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DocumentActionEntity(ptr: COpaquePointer) : Inspectable(ptr) {
    val fullPath: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDocumentActionEntity_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56715297u, 0x960bu, 0x59ffu, 0xaf4bece1098b2e36uL)
    }
}

private fun abiIFileActionEntity_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FileActionEntity(ptr: COpaquePointer) : Inspectable(ptr) {
    val fullPath: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileActionEntity_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf20ab43fu, 0x4c80u, 0x5904u, 0xbd423e6248babfcfuL)
    }
}

private fun abiINamedActionEntity_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINamedActionEntity_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINamedActionEntity_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINamedActionEntity_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class NamedActionEntity(ptr: COpaquePointer) : Inspectable(ptr) {
    var name: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINamedActionEntity_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiINamedActionEntity_7(ptr, h0))
        }
    var entity: windows.ai.actions.ActionEntity?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINamedActionEntity_8(ptr, out.ptr))
        out.value?.let { windows.ai.actions.ActionEntity(it) }
    }
        set(value) = memScoped {
            checkHresult(abiINamedActionEntity_9(ptr, value?.ptr))
        }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6(query(this@NamedActionEntity.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1aaebeefu, 0x435bu, 0x5a0du, 0x818205fe4dd47712uL)
    }
}

private fun abiIPhotoActionEntity_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PhotoActionEntity(ptr: COpaquePointer) : Inspectable(ptr) {
    val fullPath: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoActionEntity_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x425123b3u, 0x20efu, 0x51a6u, 0xb35f8414384765c5uL)
    }
}

private fun abiIRemoteFileActionEntity_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteFileActionEntity_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteFileActionEntity_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteFileActionEntity_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteFileActionEntity_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteFileActionEntity_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteFileActionEntity_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteFileActionEntity_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteFileActionEntity2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteFileActionEntity2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteFileActionEntity2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteFileActionEntity2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_DateTime: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)

private fun abiIReference_1_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_DateTime(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)
    }
}

private fun abiIRemoteFileActionEntity2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteFileActionEntity2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RemoteFileActionEntity(ptr: COpaquePointer) : Inspectable(ptr) {
    val sourceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteFileActionEntity_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val fileKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRemoteFileActionEntity_7(ptr, out.ptr))
        out.value
    }
    val sourceUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteFileActionEntity_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val fileId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteFileActionEntity_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val contentType: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteFileActionEntity_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val driveId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteFileActionEntity_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val accountId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteFileActionEntity_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    val extension: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteFileActionEntity_13(ptr, out.ptr))
        takeHstring(out.value)
    }
    var filename: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteFileActionEntity2_6(query(this@RemoteFileActionEntity.ptr, guidOf(0x9cc8cc54u, 0x77d8u, 0x5537u, 0x83c46f18c1bc9f67uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIRemoteFileActionEntity2_7(query(this@RemoteFileActionEntity.ptr, guidOf(0x9cc8cc54u, 0x77d8u, 0x5537u, 0x83c46f18c1bc9f67uL)), h0))
        }
    var creator: windows.ai.actions.ContactActionEntity?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteFileActionEntity2_8(query(this@RemoteFileActionEntity.ptr, guidOf(0x9cc8cc54u, 0x77d8u, 0x5537u, 0x83c46f18c1bc9f67uL)), out.ptr))
        out.value?.let { windows.ai.actions.ContactActionEntity(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIRemoteFileActionEntity2_9(query(this@RemoteFileActionEntity.ptr, guidOf(0x9cc8cc54u, 0x77d8u, 0x5537u, 0x83c46f18c1bc9f67uL)), value?.ptr))
        }
    var lastUpdatedTime: windows.ai.actions.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteFileActionEntity2_10(query(this@RemoteFileActionEntity.ptr, guidOf(0x9cc8cc54u, 0x77d8u, 0x5537u, 0x83c46f18c1bc9f67uL)), out.ptr))
        out.value?.let { windows.ai.actions.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIRemoteFileActionEntity2_11(query(this@RemoteFileActionEntity.ptr, guidOf(0x9cc8cc54u, 0x77d8u, 0x5537u, 0x83c46f18c1bc9f67uL)), q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa5d8ec21u, 0xa2bdu, 0x545au, 0xabfcd7aa79fd0b81uL)
    }
}

object RemoteFileKind {
    const val Document: Int = 0
    const val Photo: Int = 1
    const val File: Int = 2
}

private fun abiIStreamingTextActionEntity_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamingTextActionEntity_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamingTextActionEntity_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StreamingTextActionEntity(ptr: COpaquePointer) : Inspectable(ptr) {
    val isComplete: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStreamingTextActionEntity_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun getText(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStreamingTextActionEntity_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val textFormat: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStreamingTextActionEntity_8(ptr, out.ptr))
        out.value
    }
    fun onTextChanged(handler: (windows.ai.actions.StreamingTextActionEntity?, windows.ai.actions.StreamingTextActionEntityTextChangedArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0x9154a3edu, 0xc383u, 0x5bddu, 0xa8aefab2c13869d5uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ai.actions.StreamingTextActionEntity(it) }
            val p1 = lent(a1) { windows.ai.actions.StreamingTextActionEntityTextChangedArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x44cd8a16u, 0xabc9u, 0x5703u, 0xb4bf6fe8b7a802fduL)
    }
}

private fun abiIStreamingTextActionEntityTextChangedArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamingTextActionEntityTextChangedArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StreamingTextActionEntityTextChangedArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val text: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStreamingTextActionEntityTextChangedArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isComplete: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStreamingTextActionEntityTextChangedArgs_7(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c62011fu, 0x3e06u, 0x588bu, 0xa3bdd726bd82fb13uL)
    }
}

private fun abiIStreamingTextActionEntityWriter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamingTextActionEntityWriter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamingTextActionEntityWriter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StreamingTextActionEntityWriter(ptr: COpaquePointer) : Inspectable(ptr) {
    val readerEntity: windows.ai.actions.StreamingTextActionEntity? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStreamingTextActionEntityWriter_6(ptr, out.ptr))
        out.value?.let { windows.ai.actions.StreamingTextActionEntity(it) }
    }
    val textFormat: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStreamingTextActionEntityWriter_7(ptr, out.ptr))
        out.value
    }
    fun setText(text: String): Unit = memScoped {
        val h0 = hstringOf(text)
        checkHresult(abiIStreamingTextActionEntityWriter_8(ptr, h0))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6(query(this@StreamingTextActionEntityWriter.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6bce2f76u, 0xa8afu, 0x5ff2u, 0x833c108737ba0f42uL)
    }
}

private fun abiITableActionEntity_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITableActionEntity_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TableActionEntity(ptr: COpaquePointer) : Inspectable(ptr) {
    val rowCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiITableActionEntity_7(ptr, out.ptr))
        out.value
    }
    val columnCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiITableActionEntity_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf252cdbu, 0xba24u, 0x5dbbu, 0x9d171b300773d141uL)
    }
}

private fun abiITextActionEntity_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextActionEntity2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TextActionEntity(ptr: COpaquePointer) : Inspectable(ptr) {
    val text: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextActionEntity_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val textFormat: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextActionEntity2_6(query(this@TextActionEntity.ptr, guidOf(0x7c500889u, 0xcf08u, 0x51e7u, 0xbecaf0bbc7a7486cuL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c4ec25fu, 0x5adbu, 0x5f73u, 0xb8f3080fbeadd612uL)
    }
}

private fun abiIUriActionEntity_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UriActionEntity(ptr: COpaquePointer) : Inspectable(ptr) {
    val uri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUriActionEntity_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa81cde77u, 0xbc25u, 0x532du, 0x905eb0725c5bcd4euL)
    }
}

