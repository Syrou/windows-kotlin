@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.sms

import kotlinx.cinterop.*
import windows.runtime.*

object CellularClass {
    const val None: Int = 0
    const val Gsm: Int = 1
    const val Cdma: Int = 2
}

private fun abiIAsyncAction_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAsyncInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsyncInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsyncInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsyncInfo_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAsyncInfo_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class DeleteSmsMessageOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getResults(): Unit = memScoped {
        checkHresult(abiIAsyncAction_8(ptr))
        Unit
    }
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAsyncInfo_6(query(this@DeleteSmsMessageOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL)), out.ptr))
        out.value
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAsyncInfo_7(query(this@DeleteSmsMessageOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL)), out.ptr))
        out.value
    }
    val errorCode: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAsyncInfo_8(query(this@DeleteSmsMessageOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL)), out))
        windows.foundation.HResult.read(out)
    }
    fun cancel(): Unit = memScoped {
        checkHresult(abiIAsyncInfo_9(query(this@DeleteSmsMessageOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL))))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIAsyncInfo_10(query(this@DeleteSmsMessageOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5a648006u, 0x843au, 0x4da9u, 0x865b9d26e5dfad7buL)
    }
}

class DeleteSmsMessagesOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getResults(): Unit = memScoped {
        checkHresult(abiIAsyncAction_8(ptr))
        Unit
    }
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAsyncInfo_6(query(this@DeleteSmsMessagesOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL)), out.ptr))
        out.value
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAsyncInfo_7(query(this@DeleteSmsMessagesOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL)), out.ptr))
        out.value
    }
    val errorCode: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAsyncInfo_8(query(this@DeleteSmsMessagesOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL)), out))
        windows.foundation.HResult.read(out)
    }
    fun cancel(): Unit = memScoped {
        checkHresult(abiIAsyncInfo_9(query(this@DeleteSmsMessagesOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL))))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIAsyncInfo_10(query(this@DeleteSmsMessagesOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5a648006u, 0x843au, 0x4da9u, 0x865b9d26e5dfad7buL)
    }
}

val IID_AsyncOperationCompletedHandler_SmsDevice: CValue<GUID> get() = guidOf(0x44aa5484u, 0x43d0u, 0x5893u, 0xa4ee7db00113ae60uL)

private fun abiIAsyncOperation_1_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAsyncOperation_1_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GetSmsDeviceOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    val completed: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAsyncOperation_1_7(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun getResults(): windows.devices.sms.SmsDevice? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAsyncOperation_1_8(ptr, out.ptr))
        out.value?.let { windows.devices.sms.SmsDevice(it) }
    }
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAsyncInfo_6(query(this@GetSmsDeviceOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL)), out.ptr))
        out.value
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAsyncInfo_7(query(this@GetSmsDeviceOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL)), out.ptr))
        out.value
    }
    val errorCode: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAsyncInfo_8(query(this@GetSmsDeviceOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL)), out))
        windows.foundation.HResult.read(out)
    }
    fun cancel(): Unit = memScoped {
        checkHresult(abiIAsyncInfo_9(query(this@GetSmsDeviceOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL))))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIAsyncInfo_10(query(this@GetSmsDeviceOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab710de1u, 0xfcbbu, 0x5bd6u, 0x9f2f285fa9fb44e8uL)
    }
}

val IID_AsyncOperationCompletedHandler_ISmsMessage: CValue<GUID> get() = guidOf(0x4e6c4c86u, 0xebe6u, 0x55d9u, 0xadc0fecc38c82aa2uL)

class GetSmsMessageOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    val completed: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAsyncOperation_1_7(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun getResults(): windows.devices.sms.ISmsMessage? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAsyncOperation_1_8(ptr, out.ptr))
        out.value?.let { windows.devices.sms.ISmsMessage(it) }
    }
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAsyncInfo_6(query(this@GetSmsMessageOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL)), out.ptr))
        out.value
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAsyncInfo_7(query(this@GetSmsMessageOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL)), out.ptr))
        out.value
    }
    val errorCode: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAsyncInfo_8(query(this@GetSmsMessageOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL)), out))
        windows.foundation.HResult.read(out)
    }
    fun cancel(): Unit = memScoped {
        checkHresult(abiIAsyncInfo_9(query(this@GetSmsMessageOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL))))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIAsyncInfo_10(query(this@GetSmsMessageOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xabf9b459u, 0x48c3u, 0x5eacu, 0x97494c6db4d507e6uL)
    }
}

val IID_AsyncOperationProgressHandler_IVectorView_ISmsMessage_Int32: CValue<GUID> get() = guidOf(0x3f9d1255u, 0xebf8u, 0x569fu, 0x91c349740d5944ceuL)

private fun abiIAsyncOperationWithProgress_2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_AsyncOperationWithProgressCompletedHandler_IVectorView_ISmsMessage_Int32: CValue<GUID> get() = guidOf(0xc0454cfcu, 0x2f2fu, 0x5e0cu, 0x8de958b9e82a03bauL)

private fun abiIAsyncOperationWithProgress_2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_ISmsMessage: CValue<GUID> get() = guidOf(0xd3acc5b1u, 0x6f85u, 0x507eu, 0xb40a6950749b426fuL)

private fun abiIVectorView_1_6_8443(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_8444(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_ISmsMessage(ptr: COpaquePointer) : ComVector<windows.devices.sms.ISmsMessage?>(ptr) {
    override operator fun get(index: UInt): windows.devices.sms.ISmsMessage? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_8443(ptr, index, out.ptr))
        out.value?.let { windows.devices.sms.ISmsMessage(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8444(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd3acc5b1u, 0x6f85u, 0x507eu, 0xb40a6950749b426fuL)
    }
}

private fun abiIAsyncOperationWithProgress_2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GetSmsMessagesOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    val progress: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAsyncOperationWithProgress_2_7(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val completed: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAsyncOperationWithProgress_2_9(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun getResults(): windows.devices.sms.IVectorView_ISmsMessage? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAsyncOperationWithProgress_2_10(ptr, out.ptr))
        out.value?.let { windows.devices.sms.IVectorView_ISmsMessage(it) }
    }
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAsyncInfo_6(query(this@GetSmsMessagesOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL)), out.ptr))
        out.value
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAsyncInfo_7(query(this@GetSmsMessagesOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL)), out.ptr))
        out.value
    }
    val errorCode: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAsyncInfo_8(query(this@GetSmsMessagesOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL)), out))
        windows.foundation.HResult.read(out)
    }
    fun cancel(): Unit = memScoped {
        checkHresult(abiIAsyncInfo_9(query(this@GetSmsMessagesOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL))))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIAsyncInfo_10(query(this@GetSmsMessagesOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x12f85589u, 0x415du, 0x5b5du, 0xb0d0fda3b0295adcuL)
    }
}

private fun abiISmsBinaryMessage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsBinaryMessage_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class ISmsBinaryMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    var format: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsBinaryMessage_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISmsBinaryMessage_7(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5bf4e813u, 0x3b53u, 0x4c6eu, 0xb61ad86a63755650uL)
    }
}

private fun abiISmsDevice_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISmsDevice_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

data class SmsEncodedLength(val segmentCount: UInt, val characterCountLastSegment: UInt, val charactersPerSegment: UInt, val byteCountLastSegment: UInt, val bytesPerSegment: UInt) {
    fun write(memory: COpaquePointer) {
        fieldAt<UIntVar>(memory, 0L).value = segmentCount
        fieldAt<UIntVar>(memory, 4L).value = characterCountLastSegment
        fieldAt<UIntVar>(memory, 8L).value = charactersPerSegment
        fieldAt<UIntVar>(memory, 12L).value = byteCountLastSegment
        fieldAt<UIntVar>(memory, 16L).value = bytesPerSegment
    }

    companion object {
        fun read(memory: COpaquePointer): SmsEncodedLength = SmsEncodedLength(fieldAt<UIntVar>(memory, 0L).value, fieldAt<UIntVar>(memory, 4L).value, fieldAt<UIntVar>(memory, 8L).value, fieldAt<UIntVar>(memory, 12L).value, fieldAt<UIntVar>(memory, 16L).value)
    }
}

private fun abiISmsDevice_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsDevice_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsDevice_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsDevice_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ISmsDevice(ptr: COpaquePointer) : Inspectable(ptr) {
    fun sendMessageAsync(message: Inspectable?): windows.devices.sms.SendSmsMessageOperation? = memScoped {
        val q0 = message?.let { query(it.ptr, guidOf(0xed3c5e28u, 0x6984u, 0x4b07u, 0x811d8d5906ed3ceauL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsDevice_6(ptr, q0, out.ptr))
        out.value?.let { windows.devices.sms.SendSmsMessageOperation(it) }
    }
    fun calculateLength(message: windows.devices.sms.SmsTextMessage?): windows.devices.sms.SmsEncodedLength = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiISmsDevice_7(ptr, message?.ptr, out))
        windows.devices.sms.SmsEncodedLength.read(out)
    }
    val accountPhoneNumber: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsDevice_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val cellularClass: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsDevice_9(ptr, out.ptr))
        out.value
    }
    val messageStore: windows.devices.sms.SmsDeviceMessageStore? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsDevice_10(ptr, out.ptr))
        out.value?.let { windows.devices.sms.SmsDeviceMessageStore(it) }
    }
    val deviceStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsDevice_11(ptr, out.ptr))
        out.value
    }
    fun onSmsMessageReceived(handler: (windows.devices.sms.SmsDevice?, windows.devices.sms.SmsMessageReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xb7ad409u, 0xec2du, 0x47ceu, 0xa253732beeebcacduL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.sms.SmsDevice(it) }
            val p1 = lent(a1) { windows.devices.sms.SmsMessageReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSmsDeviceStatusChanged(handler: (windows.devices.sms.SmsDevice?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate1(guidOf(0x982b1162u, 0x3dd7u, 0x4618u, 0xaf890c272d5d06d8uL)) { a0 ->
            val p0 = lent(a0) { windows.devices.sms.SmsDevice(it) }
            handler(p0)
            p0?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x91791edu, 0x872bu, 0x4eecu, 0x9c72ab11627b34ecuL)
    }
}

private fun abiISmsMessage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsMessage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ISmsMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISmsMessage_6(ptr, out.ptr))
        out.value
    }
    val messageClass: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsMessage_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xed3c5e28u, 0x6984u, 0x4b07u, 0x811d8d5906ed3ceauL)
    }
}

private fun abiISmsMessageBase_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsMessageBase_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsMessageBase_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsMessageBase_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsMessageBase_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ISmsMessageBase(ptr: COpaquePointer) : Inspectable(ptr) {
    val messageType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsMessageBase_6(ptr, out.ptr))
        out.value
    }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsMessageBase_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val cellularClass: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsMessageBase_8(ptr, out.ptr))
        out.value
    }
    val messageClass: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsMessageBase_9(ptr, out.ptr))
        out.value
    }
    val simIccId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsMessageBase_10(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cf0fe30u, 0xfe50u, 0x4fc6u, 0xaa884ccfe27a29eauL)
    }
}

private fun abiISmsTextMessage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsTextMessage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsTextMessage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsTextMessage_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsTextMessage_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsTextMessage_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsTextMessage_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsTextMessage_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsTextMessage_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsTextMessage_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsTextMessage_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsTextMessage_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

val IID_IVectorView_ISmsBinaryMessage: CValue<GUID> get() = guidOf(0x6ea176eau, 0x99eau, 0x5c79u, 0x876af4c437b83df6uL)

class IVectorView_ISmsBinaryMessage(ptr: COpaquePointer) : ComVector<windows.devices.sms.ISmsBinaryMessage?>(ptr) {
    override operator fun get(index: UInt): windows.devices.sms.ISmsBinaryMessage? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_8443(ptr, index, out.ptr))
        out.value?.let { windows.devices.sms.ISmsBinaryMessage(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8444(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6ea176eau, 0x99eau, 0x5c79u, 0x876af4c437b83df6uL)
    }
}

private fun abiISmsTextMessage_18(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class ISmsTextMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISmsTextMessage_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val partReferenceId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISmsTextMessage_7(ptr, out.ptr))
        out.value
    }
    val partNumber: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISmsTextMessage_8(ptr, out.ptr))
        out.value
    }
    val partCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISmsTextMessage_9(ptr, out.ptr))
        out.value
    }
    var to: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsTextMessage_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISmsTextMessage_11(ptr, h0))
        }
    var from: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsTextMessage_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISmsTextMessage_13(ptr, h0))
        }
    var body: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsTextMessage_14(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISmsTextMessage_15(ptr, h0))
        }
    var encoding: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsTextMessage_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISmsTextMessage_17(ptr, value))
        }
    fun toBinaryMessages(format: Int): windows.devices.sms.IVectorView_ISmsBinaryMessage? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsTextMessage_18(ptr, format, out.ptr))
        out.value?.let { windows.devices.sms.IVectorView_ISmsBinaryMessage(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd61c904cu, 0xa495u, 0x487fu, 0x9a6f971548c5bc9fuL)
    }
}

class SendSmsMessageOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getResults(): Unit = memScoped {
        checkHresult(abiIAsyncAction_8(ptr))
        Unit
    }
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAsyncInfo_6(query(this@SendSmsMessageOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL)), out.ptr))
        out.value
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAsyncInfo_7(query(this@SendSmsMessageOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL)), out.ptr))
        out.value
    }
    val errorCode: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAsyncInfo_8(query(this@SendSmsMessageOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL)), out))
        windows.foundation.HResult.read(out)
    }
    fun cancel(): Unit = memScoped {
        checkHresult(abiIAsyncInfo_9(query(this@SendSmsMessageOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL))))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIAsyncInfo_10(query(this@SendSmsMessageOperation.ptr, guidOf(0x36u, 0x0u, 0x0u, 0xc000000000000046uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5a648006u, 0x843au, 0x4da9u, 0x865b9d26e5dfad7buL)
    }
}

private fun abiISmsAppMessage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsAppMessage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsAppMessage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsAppMessage_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsAppMessage_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsAppMessage_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsAppMessage_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsAppMessage_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsAppMessage_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsAppMessage_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISmsAppMessage_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsAppMessage_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISmsAppMessage_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsAppMessage_19(self: COpaquePointer?, a0: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISmsAppMessage_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsAppMessage_21(self: COpaquePointer?, a0: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISmsAppMessage_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsAppMessage_23(self: COpaquePointer?, a0: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISmsAppMessage_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsAppMessage_25(self: COpaquePointer?, a0: Int): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISmsAppMessage_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsAppMessage_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SmsAppMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Sms.SmsAppMessage"))
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISmsAppMessage_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    var to: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsAppMessage_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISmsAppMessage_8(ptr, h0))
        }
    val from: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsAppMessage_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    var body: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsAppMessage_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISmsAppMessage_11(ptr, h0))
        }
    var callbackNumber: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsAppMessage_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISmsAppMessage_13(ptr, h0))
        }
    var isDeliveryNotificationEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISmsAppMessage_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISmsAppMessage_15(ptr, (if (value) 1 else 0).toUByte()))
        }
    var retryAttemptCount: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsAppMessage_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISmsAppMessage_17(ptr, value))
        }
    var encoding: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsAppMessage_18(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISmsAppMessage_19(ptr, value))
        }
    var portNumber: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsAppMessage_20(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISmsAppMessage_21(ptr, value))
        }
    var teleserviceId: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsAppMessage_22(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISmsAppMessage_23(ptr, value))
        }
    var protocolId: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsAppMessage_24(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISmsAppMessage_25(ptr, value))
        }
    var binaryBody: windows.storage.streams.IBuffer?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsAppMessage_26(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiISmsAppMessage_27(ptr, q0))
        }
    val messageType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsMessageBase_6(query(this@SmsAppMessage.ptr, guidOf(0x2cf0fe30u, 0xfe50u, 0x4fc6u, 0xaa884ccfe27a29eauL)), out.ptr))
        out.value
    }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsMessageBase_7(query(this@SmsAppMessage.ptr, guidOf(0x2cf0fe30u, 0xfe50u, 0x4fc6u, 0xaa884ccfe27a29eauL)), out.ptr))
        takeHstring(out.value)
    }
    val cellularClass: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsMessageBase_8(query(this@SmsAppMessage.ptr, guidOf(0x2cf0fe30u, 0xfe50u, 0x4fc6u, 0xaa884ccfe27a29eauL)), out.ptr))
        out.value
    }
    val messageClass: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsMessageBase_9(query(this@SmsAppMessage.ptr, guidOf(0x2cf0fe30u, 0xfe50u, 0x4fc6u, 0xaa884ccfe27a29eauL)), out.ptr))
        out.value
    }
    val simIccId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsMessageBase_10(query(this@SmsAppMessage.ptr, guidOf(0x2cf0fe30u, 0xfe50u, 0x4fc6u, 0xaa884ccfe27a29eauL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe8bb8494u, 0xd3a0u, 0x4a0au, 0x86d7291033a8cf54uL)
    }
}

class SmsBinaryMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Sms.SmsBinaryMessage"))
    var format: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsBinaryMessage_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISmsBinaryMessage_7(ptr, value))
        }
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISmsMessage_6(query(this@SmsBinaryMessage.ptr, guidOf(0xed3c5e28u, 0x6984u, 0x4b07u, 0x811d8d5906ed3ceauL)), out.ptr))
        out.value
    }
    val messageClass: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsMessage_7(query(this@SmsBinaryMessage.ptr, guidOf(0xed3c5e28u, 0x6984u, 0x4b07u, 0x811d8d5906ed3ceauL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5bf4e813u, 0x3b53u, 0x4c6eu, 0xb61ad86a63755650uL)
    }
}

private fun abiISmsBroadcastMessage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsBroadcastMessage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsBroadcastMessage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsBroadcastMessage_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsBroadcastMessage_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsBroadcastMessage_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsBroadcastMessage_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsBroadcastMessage_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsBroadcastMessage_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsBroadcastMessage_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SmsBroadcastMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISmsBroadcastMessage_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val to: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsBroadcastMessage_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val body: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsBroadcastMessage_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val channel: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsBroadcastMessage_9(ptr, out.ptr))
        out.value
    }
    val geographicalScope: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsBroadcastMessage_10(ptr, out.ptr))
        out.value
    }
    val messageCode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsBroadcastMessage_11(ptr, out.ptr))
        out.value
    }
    val updateNumber: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsBroadcastMessage_12(ptr, out.ptr))
        out.value
    }
    val broadcastType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsBroadcastMessage_13(ptr, out.ptr))
        out.value
    }
    val isEmergencyAlert: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISmsBroadcastMessage_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isUserPopupRequested: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISmsBroadcastMessage_15(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val messageType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsMessageBase_6(query(this@SmsBroadcastMessage.ptr, guidOf(0x2cf0fe30u, 0xfe50u, 0x4fc6u, 0xaa884ccfe27a29eauL)), out.ptr))
        out.value
    }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsMessageBase_7(query(this@SmsBroadcastMessage.ptr, guidOf(0x2cf0fe30u, 0xfe50u, 0x4fc6u, 0xaa884ccfe27a29eauL)), out.ptr))
        takeHstring(out.value)
    }
    val cellularClass: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsMessageBase_8(query(this@SmsBroadcastMessage.ptr, guidOf(0x2cf0fe30u, 0xfe50u, 0x4fc6u, 0xaa884ccfe27a29eauL)), out.ptr))
        out.value
    }
    val messageClass: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsMessageBase_9(query(this@SmsBroadcastMessage.ptr, guidOf(0x2cf0fe30u, 0xfe50u, 0x4fc6u, 0xaa884ccfe27a29eauL)), out.ptr))
        out.value
    }
    val simIccId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsMessageBase_10(query(this@SmsBroadcastMessage.ptr, guidOf(0x2cf0fe30u, 0xfe50u, 0x4fc6u, 0xaa884ccfe27a29eauL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75aebbf1u, 0xe4b7u, 0x4874u, 0xa09c2956e592f957uL)
    }
}

object SmsBroadcastType {
    const val Other: Int = 0
    const val CmasPresidential: Int = 1
    const val CmasExtreme: Int = 2
    const val CmasSevere: Int = 3
    const val CmasAmber: Int = 4
    const val CmasTest: Int = 5
    const val EUAlert1: Int = 6
    const val EUAlert2: Int = 7
    const val EUAlert3: Int = 8
    const val EUAlertAmber: Int = 9
    const val EUAlertInfo: Int = 10
    const val EtwsEarthquake: Int = 11
    const val EtwsTsunami: Int = 12
    const val EtwsTsunamiAndEarthquake: Int = 13
    const val LatAlertLocal: Int = 14
}

object SmsDataFormat {
    const val Unknown: Int = 0
    const val CdmaSubmit: Int = 1
    const val GsmSubmit: Int = 2
    const val CdmaDeliver: Int = 3
    const val GsmDeliver: Int = 4
}

val IID_IAsyncOperation_SmsDevice: CValue<GUID> get() = guidOf(0xab710de1u, 0xfcbbu, 0x5bd6u, 0x9f2f285fa9fb44e8uL)

private fun abiISmsDeviceStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISmsDeviceStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsDeviceStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISmsDeviceStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SmsDevice(ptr: COpaquePointer) : Inspectable(ptr) {
    fun sendMessageAsync(message: Inspectable?): windows.devices.sms.SendSmsMessageOperation? = memScoped {
        val q0 = message?.let { query(it.ptr, guidOf(0xed3c5e28u, 0x6984u, 0x4b07u, 0x811d8d5906ed3ceauL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsDevice_6(ptr, q0, out.ptr))
        out.value?.let { windows.devices.sms.SendSmsMessageOperation(it) }
    }
    fun calculateLength(message: windows.devices.sms.SmsTextMessage?): windows.devices.sms.SmsEncodedLength = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiISmsDevice_7(ptr, message?.ptr, out))
        windows.devices.sms.SmsEncodedLength.read(out)
    }
    val accountPhoneNumber: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsDevice_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val cellularClass: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsDevice_9(ptr, out.ptr))
        out.value
    }
    val messageStore: windows.devices.sms.SmsDeviceMessageStore? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsDevice_10(ptr, out.ptr))
        out.value?.let { windows.devices.sms.SmsDeviceMessageStore(it) }
    }
    val deviceStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsDevice_11(ptr, out.ptr))
        out.value
    }
    fun onSmsMessageReceived(handler: (windows.devices.sms.SmsDevice?, windows.devices.sms.SmsMessageReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xb7ad409u, 0xec2du, 0x47ceu, 0xa253732beeebcacduL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.sms.SmsDevice(it) }
            val p1 = lent(a1) { windows.devices.sms.SmsMessageReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSmsDeviceStatusChanged(handler: (windows.devices.sms.SmsDevice?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate1(guidOf(0x982b1162u, 0x3dd7u, 0x4618u, 0xaf890c272d5d06d8uL)) { a0 ->
            val p0 = lent(a0) { windows.devices.sms.SmsDevice(it) }
            handler(p0)
            p0?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x91791edu, 0x872bu, 0x4eecu, 0x9c72ab11627b34ecuL)
        suspend fun fromNetworkAccountIdAsync(networkAccountId: String): windows.devices.sms.SmsDevice? {
            val operation = memScoped {
                val h0 = hstringOf(networkAccountId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISmsDeviceStatics2_6(factory("Windows.Devices.Sms.SmsDevice", guidOf(0x2ca11c87u, 0x873u, 0x4cafu, 0x8a7dbd471e8586d1uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x44aa5484u, 0x43d0u, 0x5893u, 0xa4ee7db00113ae60uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.sms.SmsDevice(it) }
                }
            }
        }
    
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmsDeviceStatics_6(factory("Windows.Devices.Sms.SmsDevice", guidOf(0xf88d07eau, 0xd815u, 0x4dd1u, 0xa2344520ce4604a4uL)), out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.sms.SmsDevice? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISmsDeviceStatics_7(factory("Windows.Devices.Sms.SmsDevice", guidOf(0xf88d07eau, 0xd815u, 0x4dd1u, 0xa2344520ce4604a4uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x44aa5484u, 0x43d0u, 0x5893u, 0xa4ee7db00113ae60uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.sms.SmsDevice(it) }
                }
            }
        }
    
        suspend fun getDefaultAsync(): windows.devices.sms.SmsDevice? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISmsDeviceStatics_8(factory("Windows.Devices.Sms.SmsDevice", guidOf(0xf88d07eau, 0xd815u, 0x4dd1u, 0xa2344520ce4604a4uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x44aa5484u, 0x43d0u, 0x5893u, 0xa4ee7db00113ae60uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.sms.SmsDevice(it) }
                }
            }
        }
    
    }
}

private fun abiISmsDevice2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsDevice2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsDevice2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsDevice2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsDevice2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsDevice2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsDevice2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsDevice2_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_SmsSendMessageResult: CValue<GUID> get() = guidOf(0xfc0a0b0fu, 0x4dccu, 0x5257u, 0xbc613435e302ce1fuL)

private fun abiISmsDevice2_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISmsDevice2Statics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsDevice2Statics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISmsDevice2Statics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsDevice2Statics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SmsDevice2(ptr: COpaquePointer) : Inspectable(ptr) {
    var smscAddress: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsDevice2_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISmsDevice2_7(ptr, h0))
        }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsDevice2_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val parentDeviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsDevice2_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val accountPhoneNumber: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsDevice2_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val cellularClass: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsDevice2_11(ptr, out.ptr))
        out.value
    }
    val deviceStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsDevice2_12(ptr, out.ptr))
        out.value
    }
    fun calculateLength(message: Inspectable?): windows.devices.sms.SmsEncodedLength = memScoped {
        val q0 = message?.let { query(it.ptr, guidOf(0x2cf0fe30u, 0xfe50u, 0x4fc6u, 0xaa884ccfe27a29eauL)) }
        val out = allocArray<LongVar>(3)
        checkHresult(abiISmsDevice2_13(ptr, q0, out))
        windows.devices.sms.SmsEncodedLength.read(out)
    }
    suspend fun sendMessageAndGetResultAsync(message: Inspectable?): windows.devices.sms.SmsSendMessageResult? {
        val operation = memScoped {
            val q0 = message?.let { query(it.ptr, guidOf(0x2cf0fe30u, 0xfe50u, 0x4fc6u, 0xaa884ccfe27a29eauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmsDevice2_14(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc7d5c6feu, 0x9206u, 0x5eb1u, 0xabc1c1bc21804eebuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.sms.SmsSendMessageResult(it) }
            }
        }
    }
    fun onDeviceStatusChanged(handler: (windows.devices.sms.SmsDevice2?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 15, 16, delegate2(guidOf(0x3f3808e6u, 0x3deeu, 0x57a6u, 0xa88dbacfb066c7fbuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.sms.SmsDevice2(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbd8a5c13u, 0xe522u, 0x46cbu, 0xb8d59ead30fb6c47uL)
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmsDevice2Statics_6(factory("Windows.Devices.Sms.SmsDevice2", guidOf(0x65c78325u, 0x1031u, 0x491eu, 0x8fb6ef9991afe363uL)), out.ptr))
            takeHstring(out.value)
        }
    
        fun fromId(deviceId: String): windows.devices.sms.SmsDevice2? = memScoped {
            val h0 = hstringOf(deviceId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmsDevice2Statics_7(factory("Windows.Devices.Sms.SmsDevice2", guidOf(0x65c78325u, 0x1031u, 0x491eu, 0x8fb6ef9991afe363uL)), h0, out.ptr))
            out.value?.let { windows.devices.sms.SmsDevice2(it) }
        }
    
        fun getDefault(): windows.devices.sms.SmsDevice2? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmsDevice2Statics_8(factory("Windows.Devices.Sms.SmsDevice2", guidOf(0x65c78325u, 0x1031u, 0x491eu, 0x8fb6ef9991afe363uL)), out.ptr))
            out.value?.let { windows.devices.sms.SmsDevice2(it) }
        }
    
        fun fromParentId(parentDeviceId: String): windows.devices.sms.SmsDevice2? = memScoped {
            val h0 = hstringOf(parentDeviceId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmsDevice2Statics_9(factory("Windows.Devices.Sms.SmsDevice2", guidOf(0x65c78325u, 0x1031u, 0x491eu, 0x8fb6ef9991afe363uL)), h0, out.ptr))
            out.value?.let { windows.devices.sms.SmsDevice2(it) }
        }
    
    }
}

private fun abiISmsDeviceMessageStore_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiISmsDeviceMessageStore_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IAsyncOperation_ISmsMessage: CValue<GUID> get() = guidOf(0xabf9b459u, 0x48c3u, 0x5eacu, 0x97494c6db4d507e6uL)

private fun abiISmsDeviceMessageStore_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

val IID_IAsyncOperationWithProgress_IVectorView_ISmsMessage_Int32: CValue<GUID> get() = guidOf(0x12f85589u, 0x415du, 0x5b5du, 0xb0d0fda3b0295adcuL)

private fun abiISmsDeviceMessageStore_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISmsDeviceMessageStore_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SmsDeviceMessageStore(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun deleteMessageAsync(messageId: UInt): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmsDeviceMessageStore_6(ptr, messageId, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun deleteMessagesAsync(messageFilter: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmsDeviceMessageStore_7(ptr, messageFilter, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun getMessageAsync(messageId: UInt): windows.devices.sms.ISmsMessage? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmsDeviceMessageStore_8(ptr, messageId, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x4e6c4c86u, 0xebe6u, 0x55d9u, 0xadc0fecc38c82aa2uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.sms.ISmsMessage(it) }
            }
        }
    }
    suspend fun getMessagesAsync(messageFilter: Int): windows.devices.sms.IVectorView_ISmsMessage? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmsDeviceMessageStore_9(ptr, messageFilter, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xc0454cfcu, 0x2f2fu, 0x5e0cu, 0x8de958b9e82a03bauL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.devices.sms.IVectorView_ISmsMessage(it) }
            }
        }
    }
    val maxMessages: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISmsDeviceMessageStore_10(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9889f253u, 0xf188u, 0x4427u, 0x8d54ce0c2423c5c1uL)
    }
}

object SmsDeviceStatus {
    const val Off: Int = 0
    const val Ready: Int = 1
    const val SimNotInserted: Int = 2
    const val BadSim: Int = 3
    const val DeviceFailure: Int = 4
    const val SubscriptionNotActivated: Int = 5
    const val DeviceLocked: Int = 6
    const val DeviceBlocked: Int = 7
}

object SmsEncoding {
    const val Unknown: Int = 0
    const val Optimal: Int = 1
    const val SevenBitAscii: Int = 2
    const val Unicode: Int = 3
    const val GsmSevenBit: Int = 4
    const val EightBit: Int = 5
    const val Latin: Int = 6
    const val Korean: Int = 7
    const val IA5: Int = 8
    const val ShiftJis: Int = 9
    const val LatinHebrew: Int = 10
}

object SmsFilterActionType {
    const val AcceptImmediately: Int = 0
    const val Drop: Int = 1
    const val Peek: Int = 2
    const val Accept: Int = 3
}

private fun abiISmsFilterRule_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

private fun abiIVector_1_6_8529(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_8530(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_8443(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8444(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIVector_1_8_8531(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_8532(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_8533(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_8534(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_8535(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_8536(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_8537(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_8529(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_8530(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.devices.sms.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_8531(ptr, out.ptr))
        out.value?.let { windows.devices.sms.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_8532(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_8533(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_8534(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_8535(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_8536(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_8537(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiISmsFilterRule_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsFilterRule_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsFilterRule_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsFilterRule_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_Int32: CValue<GUID> get() = guidOf(0xb939af5bu, 0xb45du, 0x5489u, 0x914961442c1905feuL)

val IID_IVectorView_Int32: CValue<GUID> get() = guidOf(0x8d720cdfu, 0x3934u, 0x5d3fu, 0x9a5540e8063b086auL)

class IVectorView_Int32(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_8443(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8444(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d720cdfu, 0x3934u, 0x5d3fu, 0x9a5540e8063b086auL)
    }
}

private fun abiIVector_1_10_8542(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_11_8543(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_13_8544(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class IVector_Int32(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVector_1_6_8529(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_8530(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.devices.sms.IVectorView_Int32? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_8531(ptr, out.ptr))
        out.value?.let { windows.devices.sms.IVectorView_Int32(it) }
    }
    operator fun set(index: UInt, value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_10_8542(ptr, index, value0))
        Unit
    }
    fun insertAt(index: UInt, value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_11_8543(ptr, index, value0))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_8534(ptr, index))
        Unit
    }
    fun append(value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_13_8544(ptr, value0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_8536(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_8537(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb939af5bu, 0xb45du, 0x5489u, 0x914961442c1905feuL)
    }
}

private fun abiISmsFilterRule_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsFilterRule_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsFilterRule_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISmsFilterRule_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsFilterRule_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsFilterRule_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsFilterRule_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_SmsBroadcastType: CValue<GUID> get() = guidOf(0xd76bef0bu, 0x1358u, 0x5895u, 0xbd42f17f6f33eed1uL)

val IID_IVectorView_SmsBroadcastType: CValue<GUID> get() = guidOf(0x4063e791u, 0xda2du, 0x5e4cu, 0x91135b6ba0a7c595uL)

class IVectorView_SmsBroadcastType(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_8443(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8444(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4063e791u, 0xda2du, 0x5e4cu, 0x91135b6ba0a7c595uL)
    }
}

class IVector_SmsBroadcastType(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVector_1_6_8529(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_8530(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.devices.sms.IVectorView_SmsBroadcastType? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_8531(ptr, out.ptr))
        out.value?.let { windows.devices.sms.IVectorView_SmsBroadcastType(it) }
    }
    operator fun set(index: UInt, value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_10_8542(ptr, index, value0))
        Unit
    }
    fun insertAt(index: UInt, value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_11_8543(ptr, index, value0))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_8534(ptr, index))
        Unit
    }
    fun append(value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_13_8544(ptr, value0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_8536(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_8537(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd76bef0bu, 0x1358u, 0x5895u, 0xbd42f17f6f33eed1uL)
    }
}

private fun abiISmsFilterRule_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsFilterRule_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsFilterRuleFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class SmsFilterRule(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(messageType: Int) : this(newSmsFilterRule0(messageType))
    val messageType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsFilterRule_6(ptr, out.ptr))
        out.value
    }
    val imsiPrefixes: windows.devices.sms.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsFilterRule_7(ptr, out.ptr))
        out.value?.let { windows.devices.sms.IVector_String(it) }
    }
    val deviceIds: windows.devices.sms.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsFilterRule_8(ptr, out.ptr))
        out.value?.let { windows.devices.sms.IVector_String(it) }
    }
    val senderNumbers: windows.devices.sms.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsFilterRule_9(ptr, out.ptr))
        out.value?.let { windows.devices.sms.IVector_String(it) }
    }
    val textMessagePrefixes: windows.devices.sms.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsFilterRule_10(ptr, out.ptr))
        out.value?.let { windows.devices.sms.IVector_String(it) }
    }
    val portNumbers: windows.devices.sms.IVector_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsFilterRule_11(ptr, out.ptr))
        out.value?.let { windows.devices.sms.IVector_Int32(it) }
    }
    var cellularClass: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsFilterRule_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISmsFilterRule_13(ptr, value))
        }
    val protocolIds: windows.devices.sms.IVector_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsFilterRule_14(ptr, out.ptr))
        out.value?.let { windows.devices.sms.IVector_Int32(it) }
    }
    val teleserviceIds: windows.devices.sms.IVector_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsFilterRule_15(ptr, out.ptr))
        out.value?.let { windows.devices.sms.IVector_Int32(it) }
    }
    val wapApplicationIds: windows.devices.sms.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsFilterRule_16(ptr, out.ptr))
        out.value?.let { windows.devices.sms.IVector_String(it) }
    }
    val wapContentTypes: windows.devices.sms.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsFilterRule_17(ptr, out.ptr))
        out.value?.let { windows.devices.sms.IVector_String(it) }
    }
    val broadcastTypes: windows.devices.sms.IVector_SmsBroadcastType? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsFilterRule_18(ptr, out.ptr))
        out.value?.let { windows.devices.sms.IVector_SmsBroadcastType(it) }
    }
    val broadcastChannels: windows.devices.sms.IVector_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsFilterRule_19(ptr, out.ptr))
        out.value?.let { windows.devices.sms.IVector_Int32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40e32faeu, 0xb049u, 0x4fbcu, 0xafe9e2a610eff55cuL)
    }
}

private fun newSmsFilterRule0(messageType: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISmsFilterRuleFactory_6(factory("Windows.Devices.Sms.SmsFilterRule", guidOf(0xc36508u, 0x6296u, 0x4f29u, 0x9aad8920ceba3ce8uL)), messageType, out.ptr))
    out.value!!
}

private fun abiISmsFilterRules_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_SmsFilterRule: CValue<GUID> get() = guidOf(0x8e72fa52u, 0x4867u, 0x5696u, 0xb4d94ca23f19e177uL)

val IID_IVectorView_SmsFilterRule: CValue<GUID> get() = guidOf(0xf3ed4299u, 0xde36u, 0x5d82u, 0x993f35fc677d8b72uL)

class IVectorView_SmsFilterRule(ptr: COpaquePointer) : ComVector<windows.devices.sms.SmsFilterRule?>(ptr) {
    override operator fun get(index: UInt): windows.devices.sms.SmsFilterRule? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_8443(ptr, index, out.ptr))
        out.value?.let { windows.devices.sms.SmsFilterRule(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8444(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf3ed4299u, 0xde36u, 0x5d82u, 0x993f35fc677d8b72uL)
    }
}

class IVector_SmsFilterRule(ptr: COpaquePointer) : ComVector<windows.devices.sms.SmsFilterRule?>(ptr) {
    override operator fun get(index: UInt): windows.devices.sms.SmsFilterRule? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_8529(ptr, index, out.ptr))
        out.value?.let { windows.devices.sms.SmsFilterRule(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_8530(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.devices.sms.IVectorView_SmsFilterRule? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_8531(ptr, out.ptr))
        out.value?.let { windows.devices.sms.IVectorView_SmsFilterRule(it) }
    }
    operator fun set(index: UInt, value0: windows.devices.sms.SmsFilterRule?): Unit = memScoped {
        checkHresult(abiIVector_1_10_8532(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.devices.sms.SmsFilterRule?): Unit = memScoped {
        checkHresult(abiIVector_1_11_8533(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_8534(ptr, index))
        Unit
    }
    fun append(value0: windows.devices.sms.SmsFilterRule?): Unit = memScoped {
        checkHresult(abiIVector_1_13_8535(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_8536(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_8537(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8e72fa52u, 0x4867u, 0x5696u, 0xb4d94ca23f19e177uL)
    }
}

private fun abiISmsFilterRules_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsFilterRulesFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class SmsFilterRules(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(actionType: Int) : this(newSmsFilterRules0(actionType))
    val actionType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsFilterRules_6(ptr, out.ptr))
        out.value
    }
    val rules: windows.devices.sms.IVector_SmsFilterRule? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsFilterRules_7(ptr, out.ptr))
        out.value?.let { windows.devices.sms.IVector_SmsFilterRule(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e47eafbu, 0x79cdu, 0x4881u, 0x989455a4135b23fauL)
    }
}

private fun newSmsFilterRules0(actionType: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISmsFilterRulesFactory_6(factory("Windows.Devices.Sms.SmsFilterRules", guidOf(0xa09924edu, 0x6e2eu, 0x4530u, 0x9fde465d02eed00euL)), actionType, out.ptr))
    out.value!!
}

object SmsGeographicalScope {
    const val None: Int = 0
    const val CellWithImmediateDisplay: Int = 1
    const val LocationArea: Int = 2
    const val Plmn: Int = 3
    const val Cell: Int = 4
}

object SmsMessageClass {
    const val None: Int = 0
    const val Class0: Int = 1
    const val Class1: Int = 2
    const val Class2: Int = 3
    const val Class3: Int = 4
}

object SmsMessageFilter {
    const val All: Int = 0
    const val Unread: Int = 1
    const val Read: Int = 2
    const val Sent: Int = 3
    const val Draft: Int = 4
}

private fun abiISmsMessageReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsMessageReceivedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SmsMessageReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val textMessage: windows.devices.sms.SmsTextMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsMessageReceivedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.sms.SmsTextMessage(it) }
    }
    val binaryMessage: windows.devices.sms.SmsBinaryMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsMessageReceivedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.devices.sms.SmsBinaryMessage(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8e80a98u, 0xb8e5u, 0x41c1u, 0xa3d8d3abfae22675uL)
    }
}

private fun abiISmsMessageReceivedTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsMessageReceivedTriggerDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsMessageReceivedTriggerDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsMessageReceivedTriggerDetails_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsMessageReceivedTriggerDetails_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsMessageReceivedTriggerDetails_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsMessageReceivedTriggerDetails_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsMessageReceivedTriggerDetails_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISmsMessageReceivedTriggerDetails_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class SmsMessageReceivedTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val messageType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsMessageReceivedTriggerDetails_6(ptr, out.ptr))
        out.value
    }
    val textMessage: windows.devices.sms.SmsTextMessage2? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsMessageReceivedTriggerDetails_7(ptr, out.ptr))
        out.value?.let { windows.devices.sms.SmsTextMessage2(it) }
    }
    val wapMessage: windows.devices.sms.SmsWapMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsMessageReceivedTriggerDetails_8(ptr, out.ptr))
        out.value?.let { windows.devices.sms.SmsWapMessage(it) }
    }
    val appMessage: windows.devices.sms.SmsAppMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsMessageReceivedTriggerDetails_9(ptr, out.ptr))
        out.value?.let { windows.devices.sms.SmsAppMessage(it) }
    }
    val broadcastMessage: windows.devices.sms.SmsBroadcastMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsMessageReceivedTriggerDetails_10(ptr, out.ptr))
        out.value?.let { windows.devices.sms.SmsBroadcastMessage(it) }
    }
    val voicemailMessage: windows.devices.sms.SmsVoicemailMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsMessageReceivedTriggerDetails_11(ptr, out.ptr))
        out.value?.let { windows.devices.sms.SmsVoicemailMessage(it) }
    }
    val statusMessage: windows.devices.sms.SmsStatusMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsMessageReceivedTriggerDetails_12(ptr, out.ptr))
        out.value?.let { windows.devices.sms.SmsStatusMessage(it) }
    }
    fun drop(): Unit = memScoped {
        checkHresult(abiISmsMessageReceivedTriggerDetails_13(ptr))
        Unit
    }
    fun accept(): Unit = memScoped {
        checkHresult(abiISmsMessageReceivedTriggerDetails_14(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2bcfcbd4u, 0x2657u, 0x4128u, 0xad5fe3877132bdb1uL)
    }
}

private fun abiISmsMessageRegistration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsMessageRegistration_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IVectorView_SmsMessageRegistration: CValue<GUID> get() = guidOf(0x23aaa815u, 0x24efu, 0x57c4u, 0xb1bc94d62c0a59a3uL)

class IVectorView_SmsMessageRegistration(ptr: COpaquePointer) : ComVector<windows.devices.sms.SmsMessageRegistration?>(ptr) {
    override operator fun get(index: UInt): windows.devices.sms.SmsMessageRegistration? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_8443(ptr, index, out.ptr))
        out.value?.let { windows.devices.sms.SmsMessageRegistration(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8444(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23aaa815u, 0x24efu, 0x57c4u, 0xb1bc94d62c0a59a3uL)
    }
}

private fun abiISmsMessageRegistrationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsMessageRegistrationStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class SmsMessageRegistration(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsMessageRegistration_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun unregister(): Unit = memScoped {
        checkHresult(abiISmsMessageRegistration_7(ptr))
        Unit
    }
    fun onMessageReceived(handler: (windows.devices.sms.SmsMessageRegistration?, windows.devices.sms.SmsMessageReceivedTriggerDetails?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x33f985c7u, 0xdcfau, 0x531fu, 0x9cceee5e6c26b1e6uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.sms.SmsMessageRegistration(it) }
            val p1 = lent(a1) { windows.devices.sms.SmsMessageReceivedTriggerDetails(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1720503eu, 0xf34fu, 0x446bu, 0x83b30ff19923b409uL)
        val allRegistrations: windows.devices.sms.IVectorView_SmsMessageRegistration? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmsMessageRegistrationStatics_6(factory("Windows.Devices.Sms.SmsMessageRegistration", guidOf(0x63a05464u, 0x2898u, 0x4778u, 0xa03c6f994907d63auL)), out.ptr))
            out.value?.let { windows.devices.sms.IVectorView_SmsMessageRegistration(it) }
        }
    
        fun register(id: String, filterRules: windows.devices.sms.SmsFilterRules?): windows.devices.sms.SmsMessageRegistration? = memScoped {
            val h0 = hstringOf(id)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmsMessageRegistrationStatics_7(factory("Windows.Devices.Sms.SmsMessageRegistration", guidOf(0x63a05464u, 0x2898u, 0x4778u, 0xa03c6f994907d63auL)), h0, filterRules?.ptr, out.ptr))
            out.value?.let { windows.devices.sms.SmsMessageRegistration(it) }
        }
    
    }
}

object SmsMessageType {
    const val Binary: Int = 0
    const val Text: Int = 1
    const val Wap: Int = 2
    const val App: Int = 3
    const val Broadcast: Int = 4
    const val Voicemail: Int = 5
    const val Status: Int = 6
}

object SmsModemErrorCode {
    const val Other: Int = 0
    const val MessagingNetworkError: Int = 1
    const val SmsOperationNotSupportedByDevice: Int = 2
    const val SmsServiceNotSupportedByNetwork: Int = 3
    const val DeviceFailure: Int = 4
    const val MessageNotEncodedProperly: Int = 5
    const val MessageTooLarge: Int = 6
    const val DeviceNotReady: Int = 7
    const val NetworkNotReady: Int = 8
    const val InvalidSmscAddress: Int = 9
    const val NetworkFailure: Int = 10
    const val FixedDialingNumberRestricted: Int = 11
}

private fun abiISmsReceivedEventDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsReceivedEventDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsReceivedEventDetails2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsReceivedEventDetails2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SmsReceivedEventDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsReceivedEventDetails_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val messageIndex: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISmsReceivedEventDetails_7(ptr, out.ptr))
        out.value
    }
    val messageClass: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsReceivedEventDetails2_6(query(this@SmsReceivedEventDetails.ptr, guidOf(0x40e05c86u, 0xa7b4u, 0x4771u, 0x9ae70b5ffb12c03auL)), out.ptr))
        out.value
    }
    val binaryMessage: windows.devices.sms.SmsBinaryMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsReceivedEventDetails2_7(query(this@SmsReceivedEventDetails.ptr, guidOf(0x40e05c86u, 0xa7b4u, 0x4771u, 0x9ae70b5ffb12c03auL)), out.ptr))
        out.value?.let { windows.devices.sms.SmsBinaryMessage(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5bb50f15u, 0xe46du, 0x4c82u, 0x847d5a0304c1d53duL)
    }
}

private fun abiISmsSendMessageResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsSendMessageResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsSendMessageResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsSendMessageResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsSendMessageResult_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsSendMessageResult_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsSendMessageResult_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SmsSendMessageResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val isSuccessful: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISmsSendMessageResult_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val messageReferenceNumbers: windows.devices.sms.IVectorView_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsSendMessageResult_7(ptr, out.ptr))
        out.value?.let { windows.devices.sms.IVectorView_Int32(it) }
    }
    val cellularClass: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsSendMessageResult_8(ptr, out.ptr))
        out.value
    }
    val modemErrorCode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsSendMessageResult_9(ptr, out.ptr))
        out.value
    }
    val isErrorTransient: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISmsSendMessageResult_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val networkCauseCode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsSendMessageResult_11(ptr, out.ptr))
        out.value
    }
    val transportFailureCause: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsSendMessageResult_12(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb139af2u, 0x78c9u, 0x4febu, 0x9622452328088d62uL)
    }
}

private fun abiISmsStatusMessage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsStatusMessage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsStatusMessage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsStatusMessage_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsStatusMessage_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsStatusMessage_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsStatusMessage_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SmsStatusMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    val to: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsStatusMessage_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val from: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsStatusMessage_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val body: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsStatusMessage_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsStatusMessage_9(ptr, out.ptr))
        out.value
    }
    val messageReferenceNumber: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsStatusMessage_10(ptr, out.ptr))
        out.value
    }
    val serviceCenterTimestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISmsStatusMessage_11(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val dischargeTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISmsStatusMessage_12(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val messageType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsMessageBase_6(query(this@SmsStatusMessage.ptr, guidOf(0x2cf0fe30u, 0xfe50u, 0x4fc6u, 0xaa884ccfe27a29eauL)), out.ptr))
        out.value
    }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsMessageBase_7(query(this@SmsStatusMessage.ptr, guidOf(0x2cf0fe30u, 0xfe50u, 0x4fc6u, 0xaa884ccfe27a29eauL)), out.ptr))
        takeHstring(out.value)
    }
    val cellularClass: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsMessageBase_8(query(this@SmsStatusMessage.ptr, guidOf(0x2cf0fe30u, 0xfe50u, 0x4fc6u, 0xaa884ccfe27a29eauL)), out.ptr))
        out.value
    }
    val messageClass: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsMessageBase_9(query(this@SmsStatusMessage.ptr, guidOf(0x2cf0fe30u, 0xfe50u, 0x4fc6u, 0xaa884ccfe27a29eauL)), out.ptr))
        out.value
    }
    val simIccId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsMessageBase_10(query(this@SmsStatusMessage.ptr, guidOf(0x2cf0fe30u, 0xfe50u, 0x4fc6u, 0xaa884ccfe27a29eauL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe6d28342u, 0xb70bu, 0x4677u, 0x9379c9783fdff8f4uL)
    }
}

private fun abiISmsTextMessageStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SmsTextMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Sms.SmsTextMessage"))
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISmsTextMessage_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val partReferenceId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISmsTextMessage_7(ptr, out.ptr))
        out.value
    }
    val partNumber: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISmsTextMessage_8(ptr, out.ptr))
        out.value
    }
    val partCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISmsTextMessage_9(ptr, out.ptr))
        out.value
    }
    var to: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsTextMessage_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISmsTextMessage_11(ptr, h0))
        }
    var from: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsTextMessage_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISmsTextMessage_13(ptr, h0))
        }
    var body: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsTextMessage_14(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISmsTextMessage_15(ptr, h0))
        }
    var encoding: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsTextMessage_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISmsTextMessage_17(ptr, value))
        }
    fun toBinaryMessages(format: Int): windows.devices.sms.IVectorView_ISmsBinaryMessage? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsTextMessage_18(ptr, format, out.ptr))
        out.value?.let { windows.devices.sms.IVectorView_ISmsBinaryMessage(it) }
    }
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISmsMessage_6(query(this@SmsTextMessage.ptr, guidOf(0xed3c5e28u, 0x6984u, 0x4b07u, 0x811d8d5906ed3ceauL)), out.ptr))
        out.value
    }
    val messageClass: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsMessage_7(query(this@SmsTextMessage.ptr, guidOf(0xed3c5e28u, 0x6984u, 0x4b07u, 0x811d8d5906ed3ceauL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd61c904cu, 0xa495u, 0x487fu, 0x9a6f971548c5bc9fuL)
        fun fromBinaryMessage(binaryMessage: windows.devices.sms.SmsBinaryMessage?): windows.devices.sms.SmsTextMessage? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmsTextMessageStatics_6(factory("Windows.Devices.Sms.SmsTextMessage", guidOf(0x7f68c5edu, 0x3cccu, 0x47a3u, 0x8c55380d3b010892uL)), binaryMessage?.ptr, out.ptr))
            out.value?.let { windows.devices.sms.SmsTextMessage(it) }
        }
    
    }
}

private fun abiISmsTextMessage2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsTextMessage2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsTextMessage2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsTextMessage2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsTextMessage2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsTextMessage2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsTextMessage2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsTextMessage2_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISmsTextMessage2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsTextMessage2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsTextMessage2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsTextMessage2_17(self: COpaquePointer?, a0: UByte): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISmsTextMessage2_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsTextMessage2_19(self: COpaquePointer?, a0: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISmsTextMessage2_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsTextMessage2_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SmsTextMessage2(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Sms.SmsTextMessage2"))
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISmsTextMessage2_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    var to: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsTextMessage2_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISmsTextMessage2_8(ptr, h0))
        }
    val from: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsTextMessage2_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    var body: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsTextMessage2_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISmsTextMessage2_11(ptr, h0))
        }
    var encoding: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsTextMessage2_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISmsTextMessage2_13(ptr, value))
        }
    var callbackNumber: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsTextMessage2_14(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISmsTextMessage2_15(ptr, h0))
        }
    var isDeliveryNotificationEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISmsTextMessage2_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISmsTextMessage2_17(ptr, (if (value) 1 else 0).toUByte()))
        }
    var retryAttemptCount: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsTextMessage2_18(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISmsTextMessage2_19(ptr, value))
        }
    val teleserviceId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsTextMessage2_20(ptr, out.ptr))
        out.value
    }
    val protocolId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsTextMessage2_21(ptr, out.ptr))
        out.value
    }
    val messageType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsMessageBase_6(query(this@SmsTextMessage2.ptr, guidOf(0x2cf0fe30u, 0xfe50u, 0x4fc6u, 0xaa884ccfe27a29eauL)), out.ptr))
        out.value
    }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsMessageBase_7(query(this@SmsTextMessage2.ptr, guidOf(0x2cf0fe30u, 0xfe50u, 0x4fc6u, 0xaa884ccfe27a29eauL)), out.ptr))
        takeHstring(out.value)
    }
    val cellularClass: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsMessageBase_8(query(this@SmsTextMessage2.ptr, guidOf(0x2cf0fe30u, 0xfe50u, 0x4fc6u, 0xaa884ccfe27a29eauL)), out.ptr))
        out.value
    }
    val messageClass: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsMessageBase_9(query(this@SmsTextMessage2.ptr, guidOf(0x2cf0fe30u, 0xfe50u, 0x4fc6u, 0xaa884ccfe27a29eauL)), out.ptr))
        out.value
    }
    val simIccId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsMessageBase_10(query(this@SmsTextMessage2.ptr, guidOf(0x2cf0fe30u, 0xfe50u, 0x4fc6u, 0xaa884ccfe27a29eauL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x22a0d893u, 0x4555u, 0x4755u, 0xb5a1e7fd84955f8duL)
    }
}

private fun abiISmsVoicemailMessage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsVoicemailMessage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsVoicemailMessage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Int32: CValue<GUID> get() = guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)

private fun abiIReference_1_6_8611(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Int32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIReference_1_6_8611(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)
    }
}

private fun abiISmsVoicemailMessage_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SmsVoicemailMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISmsVoicemailMessage_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val to: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsVoicemailMessage_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val body: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsVoicemailMessage_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val messageCount: windows.devices.sms.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsVoicemailMessage_9(ptr, out.ptr))
        out.value?.let { windows.devices.sms.IReference_Int32(it) }
    }
    val messageType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsMessageBase_6(query(this@SmsVoicemailMessage.ptr, guidOf(0x2cf0fe30u, 0xfe50u, 0x4fc6u, 0xaa884ccfe27a29eauL)), out.ptr))
        out.value
    }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsMessageBase_7(query(this@SmsVoicemailMessage.ptr, guidOf(0x2cf0fe30u, 0xfe50u, 0x4fc6u, 0xaa884ccfe27a29eauL)), out.ptr))
        takeHstring(out.value)
    }
    val cellularClass: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsMessageBase_8(query(this@SmsVoicemailMessage.ptr, guidOf(0x2cf0fe30u, 0xfe50u, 0x4fc6u, 0xaa884ccfe27a29eauL)), out.ptr))
        out.value
    }
    val messageClass: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsMessageBase_9(query(this@SmsVoicemailMessage.ptr, guidOf(0x2cf0fe30u, 0xfe50u, 0x4fc6u, 0xaa884ccfe27a29eauL)), out.ptr))
        out.value
    }
    val simIccId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsMessageBase_10(query(this@SmsVoicemailMessage.ptr, guidOf(0x2cf0fe30u, 0xfe50u, 0x4fc6u, 0xaa884ccfe27a29eauL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x271aa0a6u, 0x95b1u, 0x44ffu, 0xbcb8b8fdd7e08bc3uL)
    }
}

private fun abiISmsWapMessage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsWapMessage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsWapMessage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsWapMessage_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsWapMessage_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmsWapMessage_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMap_String_String: CValue<GUID> get() = guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)

private fun abiIMap_2_6_8619(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_7_8620(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8_8621(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IMapView_String_String: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)

private fun abiIMapView_2_6_8622(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_8623(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_8624(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_8622(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_8623(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_8624(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)
    }
}

private fun abiIMap_2_9_8625(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10_8626(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMap_2_11_8627(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_8628(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IMap_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_8619(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_8620(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_8621(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.devices.sms.IMapView_String_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_8625(ptr, out.ptr))
        out.value?.let { windows.devices.sms.IMapView_String_String(it) }
    }
    fun insert(key: String, value0: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val h1 = hstringOf(value0)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_8626(ptr, h0, h1, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_8627(ptr, h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_8628(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)
    }
}

private fun abiISmsWapMessage_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SmsWapMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISmsWapMessage_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val to: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsWapMessage_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val from: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsWapMessage_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val applicationId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsWapMessage_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val contentType: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsWapMessage_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val binaryBody: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsWapMessage_11(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val headers: windows.devices.sms.IMap_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsWapMessage_12(ptr, out.ptr))
        out.value?.let { windows.devices.sms.IMap_String_String(it) }
    }
    val messageType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsMessageBase_6(query(this@SmsWapMessage.ptr, guidOf(0x2cf0fe30u, 0xfe50u, 0x4fc6u, 0xaa884ccfe27a29eauL)), out.ptr))
        out.value
    }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsMessageBase_7(query(this@SmsWapMessage.ptr, guidOf(0x2cf0fe30u, 0xfe50u, 0x4fc6u, 0xaa884ccfe27a29eauL)), out.ptr))
        takeHstring(out.value)
    }
    val cellularClass: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsMessageBase_8(query(this@SmsWapMessage.ptr, guidOf(0x2cf0fe30u, 0xfe50u, 0x4fc6u, 0xaa884ccfe27a29eauL)), out.ptr))
        out.value
    }
    val messageClass: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmsMessageBase_9(query(this@SmsWapMessage.ptr, guidOf(0x2cf0fe30u, 0xfe50u, 0x4fc6u, 0xaa884ccfe27a29eauL)), out.ptr))
        out.value
    }
    val simIccId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmsMessageBase_10(query(this@SmsWapMessage.ptr, guidOf(0x2cf0fe30u, 0xfe50u, 0x4fc6u, 0xaa884ccfe27a29eauL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd937743u, 0x7a55u, 0x4d3bu, 0x9021f22e022d09c5uL)
    }
}

