@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.media.miracast

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIMiracastReceiver_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiver_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_MiracastReceiverSettings: CValue<GUID> get() = guidOf(0x922c5527u, 0x4300u, 0x5995u, 0x8ddc923dd4ba7010uL)

private fun abiIMiracastReceiver_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiver_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_MiracastReceiverApplySettingsResult: CValue<GUID> get() = guidOf(0x6fec734bu, 0x823du, 0x5b06u, 0xad810455f97f556fuL)

private fun abiIMiracastReceiver_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMiracastReceiver_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_MiracastReceiverStatus: CValue<GUID> get() = guidOf(0xaa26649eu, 0x265du, 0x5e79u, 0x8eefa7fe894dc9f2uL)

private fun abiIMiracastReceiver_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiver_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_MiracastReceiverSession: CValue<GUID> get() = guidOf(0x5ab880e1u, 0x2c0du, 0x5d2fu, 0xbf95037515624a8cuL)

private fun abiIMiracastReceiver_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMiracastReceiver_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMiracastReceiver_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MiracastReceiver(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Miracast.MiracastReceiver"))
    fun getDefaultSettings(): windows.media.miracast.MiracastReceiverSettings? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMiracastReceiver_6(ptr, out.ptr))
        out.value?.let { windows.media.miracast.MiracastReceiverSettings(it) }
    }
    fun getCurrentSettings(): windows.media.miracast.MiracastReceiverSettings? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMiracastReceiver_7(ptr, out.ptr))
        out.value?.let { windows.media.miracast.MiracastReceiverSettings(it) }
    }
    suspend fun getCurrentSettingsAsync(): windows.media.miracast.MiracastReceiverSettings? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMiracastReceiver_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x5e89ca08u, 0x40e1u, 0x52f6u, 0x864904841e01820duL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.miracast.MiracastReceiverSettings(it) }
            }
        }
    }
    fun disconnectAllAndApplySettings(settings: windows.media.miracast.MiracastReceiverSettings?): windows.media.miracast.MiracastReceiverApplySettingsResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMiracastReceiver_9(ptr, settings?.ptr, out.ptr))
        out.value?.let { windows.media.miracast.MiracastReceiverApplySettingsResult(it) }
    }
    suspend fun disconnectAllAndApplySettingsAsync(settings: windows.media.miracast.MiracastReceiverSettings?): windows.media.miracast.MiracastReceiverApplySettingsResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMiracastReceiver_10(ptr, settings?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xafcb4574u, 0x7ac3u, 0x56eau, 0x9a6acf535f0cf01euL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.miracast.MiracastReceiverApplySettingsResult(it) }
            }
        }
    }
    fun getStatus(): windows.media.miracast.MiracastReceiverStatus? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMiracastReceiver_11(ptr, out.ptr))
        out.value?.let { windows.media.miracast.MiracastReceiverStatus(it) }
    }
    suspend fun getStatusAsync(): windows.media.miracast.MiracastReceiverStatus? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMiracastReceiver_12(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x8243f2beu, 0x82a3u, 0x5335u, 0xb3c9ae653b3b695cuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.miracast.MiracastReceiverStatus(it) }
            }
        }
    }
    fun onStatusChanged(handler: (windows.media.miracast.MiracastReceiver?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 13, 14, delegate2(guidOf(0x44eb06eau, 0x14u, 0x5aedu, 0x83a195d225d06688uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.miracast.MiracastReceiver(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun createSession(view: windows.applicationmodel.core.CoreApplicationView?): windows.media.miracast.MiracastReceiverSession? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMiracastReceiver_15(ptr, view?.ptr, out.ptr))
        out.value?.let { windows.media.miracast.MiracastReceiverSession(it) }
    }
    suspend fun createSessionAsync(view: windows.applicationmodel.core.CoreApplicationView?): windows.media.miracast.MiracastReceiverSession? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMiracastReceiver_16(ptr, view?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9d4308cbu, 0x4bcfu, 0x5b1bu, 0xb8b30484de9f3537uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.miracast.MiracastReceiverSession(it) }
            }
        }
    }
    fun clearKnownTransmitters(): Unit = memScoped {
        checkHresult(abiIMiracastReceiver_17(ptr))
        Unit
    }
    fun removeKnownTransmitter(transmitter: windows.media.miracast.MiracastTransmitter?): Unit = memScoped {
        checkHresult(abiIMiracastReceiver_18(ptr, transmitter?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7a315258u, 0xe444u, 0x51b4u, 0xaff7b88daa1229e0uL)
    }
}

private fun abiIMiracastReceiverApplySettingsResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverApplySettingsResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MiracastReceiverApplySettingsResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMiracastReceiverApplySettingsResult_6(ptr, out.ptr))
        out.value
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMiracastReceiverApplySettingsResult_7(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd0aa6272u, 0x9cdu, 0x58e1u, 0xa4f25d5143d312f9uL)
    }
}

object MiracastReceiverApplySettingsStatus {
    const val Success: Int = 0
    const val UnknownFailure: Int = 1
    const val MiracastNotSupported: Int = 2
    const val AccessDenied: Int = 3
    const val FriendlyNameTooLong: Int = 4
    const val ModelNameTooLong: Int = 5
    const val ModelNumberTooLong: Int = 6
    const val InvalidSettings: Int = 7
}

object MiracastReceiverAuthorizationMethod {
    const val None: Int = 0
    const val ConfirmConnection: Int = 1
    const val PinDisplayIfRequested: Int = 2
    const val PinDisplayRequired: Int = 3
}

private fun abiIMiracastReceiverConnection_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMiracastReceiverConnection_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMiracastReceiverConnection_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMiracastReceiverConnection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverConnection_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMiracastReceiverConnection_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverConnection_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverConnection_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverConnection_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverConnection_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_14588(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class MiracastReceiverConnection(ptr: COpaquePointer) : Inspectable(ptr) {
    fun disconnect(reason: Int): Unit = memScoped {
        checkHresult(abiIMiracastReceiverConnection_6(ptr, reason))
        Unit
    }
    fun disconnect(reason: Int, message: String): Unit = memScoped {
        val h1 = hstringOf(message)
        checkHresult(abiIMiracastReceiverConnection_7(ptr, reason, h1))
        Unit
    }
    fun pause(): Unit = memScoped {
        checkHresult(abiIMiracastReceiverConnection_8(ptr))
        Unit
    }
    suspend fun pauseAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMiracastReceiverConnection_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun resume(): Unit = memScoped {
        checkHresult(abiIMiracastReceiverConnection_10(ptr))
        Unit
    }
    suspend fun resumeAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMiracastReceiverConnection_11(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    val transmitter: windows.media.miracast.MiracastTransmitter? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMiracastReceiverConnection_12(ptr, out.ptr))
        out.value?.let { windows.media.miracast.MiracastTransmitter(it) }
    }
    val inputDevices: windows.media.miracast.MiracastReceiverInputDevices? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMiracastReceiverConnection_13(ptr, out.ptr))
        out.value?.let { windows.media.miracast.MiracastReceiverInputDevices(it) }
    }
    val cursorImageChannel: windows.media.miracast.MiracastReceiverCursorImageChannel? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMiracastReceiverConnection_14(ptr, out.ptr))
        out.value?.let { windows.media.miracast.MiracastReceiverCursorImageChannel(it) }
    }
    val streamControl: windows.media.miracast.MiracastReceiverStreamControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMiracastReceiverConnection_15(ptr, out.ptr))
        out.value?.let { windows.media.miracast.MiracastReceiverStreamControl(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_14588(query(this@MiracastReceiverConnection.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x704b2f36u, 0xd2e5u, 0x551fu, 0xa854f822b7917d28uL)
    }
}

private fun abiIMiracastReceiverConnectionCreatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverConnectionCreatedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverConnectionCreatedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MiracastReceiverConnectionCreatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val connection: windows.media.miracast.MiracastReceiverConnection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMiracastReceiverConnectionCreatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.miracast.MiracastReceiverConnection(it) }
    }
    val pin: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMiracastReceiverConnectionCreatedEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMiracastReceiverConnectionCreatedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d8dfa39u, 0x307au, 0x5c0fu, 0x94bdd0c69d169982uL)
    }
}

private fun abiIMiracastReceiverCursorImageChannel_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverCursorImageChannel_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverCursorImageChannel_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverCursorImageChannel_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MiracastReceiverCursorImageChannel(ptr: COpaquePointer) : Inspectable(ptr) {
    val isEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMiracastReceiverCursorImageChannel_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val maxImageSize: windows.graphics.SizeInt32 get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMiracastReceiverCursorImageChannel_7(ptr, out))
        windows.graphics.SizeInt32.read(out)
    }
    val position: windows.graphics.PointInt32 get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMiracastReceiverCursorImageChannel_8(ptr, out))
        windows.graphics.PointInt32.read(out)
    }
    val imageStream: windows.storage.streams.IRandomAccessStreamWithContentType? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMiracastReceiverCursorImageChannel_9(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamWithContentType(it) }
    }
    fun onImageStreamChanged(handler: (windows.media.miracast.MiracastReceiverCursorImageChannel?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x401d6f64u, 0xcb30u, 0x59c3u, 0xa663f84ab6edf1fauL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.miracast.MiracastReceiverCursorImageChannel(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPositionChanged(handler: (windows.media.miracast.MiracastReceiverCursorImageChannel?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x401d6f64u, 0xcb30u, 0x59c3u, 0xa663f84ab6edf1fauL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.miracast.MiracastReceiverCursorImageChannel(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd9ac332du, 0x723au, 0x5a9du, 0xb90a81153efa2a0fuL)
    }
}

private fun abiIMiracastReceiverCursorImageChannelSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverCursorImageChannelSettings_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMiracastReceiverCursorImageChannelSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverCursorImageChannelSettings_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class MiracastReceiverCursorImageChannelSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    var isEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMiracastReceiverCursorImageChannelSettings_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMiracastReceiverCursorImageChannelSettings_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var maxImageSize: windows.graphics.SizeInt32
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMiracastReceiverCursorImageChannelSettings_8(ptr, out))
        windows.graphics.SizeInt32.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMiracastReceiverCursorImageChannelSettings_9(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xccdbedffu, 0xbd00u, 0x5b9cu, 0x8e4c00cacf86b634uL)
    }
}

object MiracastReceiverDisconnectReason {
    const val Finished: Int = 0
    const val AppSpecificError: Int = 1
    const val ConnectionNotAccepted: Int = 2
    const val DisconnectedByUser: Int = 3
    const val FailedToStartStreaming: Int = 4
    const val MediaDecodingError: Int = 5
    const val MediaStreamingError: Int = 6
    const val MediaDecryptionError: Int = 7
}

private fun abiIMiracastReceiverDisconnectedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MiracastReceiverDisconnectedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val connection: windows.media.miracast.MiracastReceiverConnection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMiracastReceiverDisconnectedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.miracast.MiracastReceiverConnection(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd9a15e5eu, 0x5feeu, 0x57e6u, 0xb4b004727db93229uL)
    }
}

private fun abiIMiracastReceiverGameControllerDevice_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverGameControllerDevice_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMiracastReceiverGameControllerDevice_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverGameControllerDevice_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverGameControllerDevice_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverGameControllerDevice_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class MiracastReceiverGameControllerDevice(ptr: COpaquePointer) : Inspectable(ptr) {
    var transmitInput: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMiracastReceiverGameControllerDevice_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMiracastReceiverGameControllerDevice_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    val isRequestedByTransmitter: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMiracastReceiverGameControllerDevice_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isTransmittingInput: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMiracastReceiverGameControllerDevice_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var mode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMiracastReceiverGameControllerDevice_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMiracastReceiverGameControllerDevice_11(ptr, value))
        }
    fun onChanged(handler: (windows.media.miracast.MiracastReceiverGameControllerDevice?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x10a9d2a7u, 0x5049u, 0x5e19u, 0x9d2272da7d6bb643uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.miracast.MiracastReceiverGameControllerDevice(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2d7171e8u, 0xbed4u, 0x5118u, 0xa058e2477eb5888duL)
    }
}

object MiracastReceiverGameControllerDeviceUsageMode {
    const val AsGameController: Int = 0
    const val AsMouseAndKeyboard: Int = 1
}

private fun abiIMiracastReceiverInputDevices_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverInputDevices_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MiracastReceiverInputDevices(ptr: COpaquePointer) : Inspectable(ptr) {
    val keyboard: windows.media.miracast.MiracastReceiverKeyboardDevice? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMiracastReceiverInputDevices_6(ptr, out.ptr))
        out.value?.let { windows.media.miracast.MiracastReceiverKeyboardDevice(it) }
    }
    val gameController: windows.media.miracast.MiracastReceiverGameControllerDevice? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMiracastReceiverInputDevices_7(ptr, out.ptr))
        out.value?.let { windows.media.miracast.MiracastReceiverGameControllerDevice(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda35bb02u, 0x28aau, 0x5ee8u, 0x96f5a42901c66f00uL)
    }
}

private fun abiIMiracastReceiverKeyboardDevice_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverKeyboardDevice_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMiracastReceiverKeyboardDevice_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverKeyboardDevice_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MiracastReceiverKeyboardDevice(ptr: COpaquePointer) : Inspectable(ptr) {
    var transmitInput: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMiracastReceiverKeyboardDevice_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMiracastReceiverKeyboardDevice_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    val isRequestedByTransmitter: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMiracastReceiverKeyboardDevice_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isTransmittingInput: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMiracastReceiverKeyboardDevice_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun onChanged(handler: (windows.media.miracast.MiracastReceiverKeyboardDevice?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x97d896c7u, 0xa5eau, 0x5209u, 0x92c0a0278087afd1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.miracast.MiracastReceiverKeyboardDevice(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbeb67272u, 0x6c0u, 0x54ffu, 0xac96217464ff2501uL)
    }
}

object MiracastReceiverListeningStatus {
    const val NotListening: Int = 0
    const val Listening: Int = 1
    const val ConnectionPending: Int = 2
    const val Connected: Int = 3
    const val DisabledByPolicy: Int = 4
    const val TemporarilyDisabled: Int = 5
}

private fun abiIMiracastReceiverMediaSourceCreatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverMediaSourceCreatedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverMediaSourceCreatedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverMediaSourceCreatedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MiracastReceiverMediaSourceCreatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val connection: windows.media.miracast.MiracastReceiverConnection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMiracastReceiverMediaSourceCreatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.miracast.MiracastReceiverConnection(it) }
    }
    val mediaSource: windows.media.core.MediaSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMiracastReceiverMediaSourceCreatedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.media.core.MediaSource(it) }
    }
    val cursorImageChannelSettings: windows.media.miracast.MiracastReceiverCursorImageChannelSettings? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMiracastReceiverMediaSourceCreatedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.media.miracast.MiracastReceiverCursorImageChannelSettings(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMiracastReceiverMediaSourceCreatedEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x17cf519eu, 0x1246u, 0x531du, 0x945a6b158e39c3aauL)
    }
}

private fun abiIMiracastReceiverSession_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverSession_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMiracastReceiverSession_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverSession_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMiracastReceiverSession_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_MiracastReceiverSessionStartResult: CValue<GUID> get() = guidOf(0xa4520f20u, 0x1984u, 0x52e5u, 0x9b7015a9ce94aef8uL)

private fun abiIMiracastReceiverSession_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MiracastReceiverSession(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onConnectionCreated(handler: (windows.media.miracast.MiracastReceiverSession?, windows.media.miracast.MiracastReceiverConnectionCreatedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x69d03828u, 0x7a8au, 0x549au, 0x82537850e4db605auL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.miracast.MiracastReceiverSession(it) }
            val p1 = lent(a1) { windows.media.miracast.MiracastReceiverConnectionCreatedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onMediaSourceCreated(handler: (windows.media.miracast.MiracastReceiverSession?, windows.media.miracast.MiracastReceiverMediaSourceCreatedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x929ec57au, 0x92ccu, 0x50f8u, 0xae4abb6a67152e82uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.miracast.MiracastReceiverSession(it) }
            val p1 = lent(a1) { windows.media.miracast.MiracastReceiverMediaSourceCreatedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDisconnected(handler: (windows.media.miracast.MiracastReceiverSession?, windows.media.miracast.MiracastReceiverDisconnectedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xa4964b5fu, 0x147cu, 0x57e3u, 0x82d0cc7de5ff2defuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.miracast.MiracastReceiverSession(it) }
            val p1 = lent(a1) { windows.media.miracast.MiracastReceiverDisconnectedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var allowConnectionTakeover: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMiracastReceiverSession_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMiracastReceiverSession_13(ptr, (if (value) 1 else 0).toUByte()))
        }
    var maxSimultaneousConnections: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMiracastReceiverSession_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMiracastReceiverSession_15(ptr, value))
        }
    fun start(): windows.media.miracast.MiracastReceiverSessionStartResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMiracastReceiverSession_16(ptr, out.ptr))
        out.value?.let { windows.media.miracast.MiracastReceiverSessionStartResult(it) }
    }
    suspend fun startAsync(): windows.media.miracast.MiracastReceiverSessionStartResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMiracastReceiverSession_17(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xeb315ed3u, 0xf94bu, 0x5fccu, 0x951298ac9d8a423fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.miracast.MiracastReceiverSessionStartResult(it) }
            }
        }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_14588(query(this@MiracastReceiverSession.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d2bcdb4u, 0xef8bu, 0x5209u, 0xbfc9c32116504803uL)
    }
}

private fun abiIMiracastReceiverSessionStartResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverSessionStartResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MiracastReceiverSessionStartResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMiracastReceiverSessionStartResult_6(ptr, out.ptr))
        out.value
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMiracastReceiverSessionStartResult_7(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7c573eeu, 0x40cau, 0x51ffu, 0x95f2c9de34f2e90euL)
    }
}

object MiracastReceiverSessionStartStatus {
    const val Success: Int = 0
    const val UnknownFailure: Int = 1
    const val MiracastNotSupported: Int = 2
    const val AccessDenied: Int = 3
}

private fun abiIMiracastReceiverSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverSettings_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverSettings_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverSettings_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverSettings_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverSettings_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMiracastReceiverSettings_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverSettings_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class MiracastReceiverSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    var friendlyName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMiracastReceiverSettings_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMiracastReceiverSettings_7(ptr, h0))
        }
    var modelName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMiracastReceiverSettings_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMiracastReceiverSettings_9(ptr, h0))
        }
    var modelNumber: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMiracastReceiverSettings_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMiracastReceiverSettings_11(ptr, h0))
        }
    var authorizationMethod: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMiracastReceiverSettings_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMiracastReceiverSettings_13(ptr, value))
        }
    var requireAuthorizationFromKnownTransmitters: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMiracastReceiverSettings_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMiracastReceiverSettings_15(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x57cd2f24u, 0xc55au, 0x5fbeu, 0x9464eb05307705dduL)
    }
}

private fun abiIMiracastReceiverStatus_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverStatus_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverStatus_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverStatus_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_MiracastTransmitter: CValue<GUID> get() = guidOf(0x4e1bf46cu, 0x49f6u, 0x5892u, 0xbcf780564ea2b606uL)

private fun abiIVectorView_1_6_14639(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_14640(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_MiracastTransmitter(ptr: COpaquePointer) : ComVector<windows.media.miracast.MiracastTransmitter?>(ptr) {
    override operator fun get(index: UInt): windows.media.miracast.MiracastTransmitter? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_14639(ptr, index, out.ptr))
        out.value?.let { windows.media.miracast.MiracastTransmitter(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14640(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e1bf46cu, 0x49f6u, 0x5892u, 0xbcf780564ea2b606uL)
    }
}

private fun abiIMiracastReceiverStatus_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MiracastReceiverStatus(ptr: COpaquePointer) : Inspectable(ptr) {
    val listeningStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMiracastReceiverStatus_6(ptr, out.ptr))
        out.value
    }
    val wiFiStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMiracastReceiverStatus_7(ptr, out.ptr))
        out.value
    }
    val isConnectionTakeoverSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMiracastReceiverStatus_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val maxSimultaneousConnections: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMiracastReceiverStatus_9(ptr, out.ptr))
        out.value
    }
    val knownTransmitters: windows.media.miracast.IVectorView_MiracastTransmitter? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMiracastReceiverStatus_10(ptr, out.ptr))
        out.value?.let { windows.media.miracast.IVectorView_MiracastTransmitter(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc28a5591u, 0x23abu, 0x519eu, 0xad0990bff6dcc87euL)
    }
}

private fun abiIMiracastReceiverStreamControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_MiracastReceiverVideoStreamSettings: CValue<GUID> get() = guidOf(0x67ca293bu, 0xc811u, 0x57b2u, 0xb4fc007b7efb64a0uL)

private fun abiIMiracastReceiverStreamControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverStreamControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverStreamControl_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMiracastReceiverStreamControl_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverStreamControl_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class MiracastReceiverStreamControl(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getVideoStreamSettings(): windows.media.miracast.MiracastReceiverVideoStreamSettings? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMiracastReceiverStreamControl_6(ptr, out.ptr))
        out.value?.let { windows.media.miracast.MiracastReceiverVideoStreamSettings(it) }
    }
    suspend fun getVideoStreamSettingsAsync(): windows.media.miracast.MiracastReceiverVideoStreamSettings? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMiracastReceiverStreamControl_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb88cbc92u, 0xb616u, 0x57d1u, 0x9f9b6bba5d5acfa9uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.miracast.MiracastReceiverVideoStreamSettings(it) }
            }
        }
    }
    fun suggestVideoStreamSettings(settings: windows.media.miracast.MiracastReceiverVideoStreamSettings?): Unit = memScoped {
        checkHresult(abiIMiracastReceiverStreamControl_8(ptr, settings?.ptr))
        Unit
    }
    suspend fun suggestVideoStreamSettingsAsync(settings: windows.media.miracast.MiracastReceiverVideoStreamSettings?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMiracastReceiverStreamControl_9(ptr, settings?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    var muteAudio: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMiracastReceiverStreamControl_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMiracastReceiverStreamControl_11(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38ea2d8bu, 0x2769u, 0x5ad7u, 0x8a8a254b9df7ba82uL)
    }
}

private fun abiIMiracastReceiverVideoStreamSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverVideoStreamSettings_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMiracastReceiverVideoStreamSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastReceiverVideoStreamSettings_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class MiracastReceiverVideoStreamSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    var size: windows.graphics.SizeInt32
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMiracastReceiverVideoStreamSettings_6(ptr, out))
        windows.graphics.SizeInt32.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMiracastReceiverVideoStreamSettings_7(ptr, byValue(s0, 8L)))
        }
    var bitrate: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMiracastReceiverVideoStreamSettings_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMiracastReceiverVideoStreamSettings_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x169b5e1bu, 0x149du, 0x52d0u, 0xb1266f89744e4f50uL)
    }
}

object MiracastReceiverWiFiStatus {
    const val MiracastSupportUndetermined: Int = 0
    const val MiracastNotSupported: Int = 1
    const val MiracastSupportNotOptimized: Int = 2
    const val MiracastSupported: Int = 3
}

private fun abiIMiracastTransmitter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastTransmitter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastTransmitter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastTransmitter_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

val IID_IVectorView_MiracastReceiverConnection: CValue<GUID> get() = guidOf(0x98ac8f8cu, 0x2322u, 0x54cfu, 0xb2c67a56a9d2220buL)

class IVectorView_MiracastReceiverConnection(ptr: COpaquePointer) : ComVector<windows.media.miracast.MiracastReceiverConnection?>(ptr) {
    override operator fun get(index: UInt): windows.media.miracast.MiracastReceiverConnection? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_14639(ptr, index, out.ptr))
        out.value?.let { windows.media.miracast.MiracastReceiverConnection(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14640(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98ac8f8cu, 0x2322u, 0x54cfu, 0xb2c67a56a9d2220buL)
    }
}

private fun abiIMiracastTransmitter_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastTransmitter_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMiracastTransmitter_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MiracastTransmitter(ptr: COpaquePointer) : Inspectable(ptr) {
    var name: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMiracastTransmitter_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMiracastTransmitter_7(ptr, h0))
        }
    var authorizationStatus: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMiracastTransmitter_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMiracastTransmitter_9(ptr, value))
        }
    fun getConnections(): windows.media.miracast.IVectorView_MiracastReceiverConnection? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMiracastTransmitter_10(ptr, out.ptr))
        out.value?.let { windows.media.miracast.IVectorView_MiracastReceiverConnection(it) }
    }
    val macAddress: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMiracastTransmitter_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val lastConnectionTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMiracastTransmitter_12(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x342d79fdu, 0x2e64u, 0x5508u, 0x8a30833d1eac70d0uL)
    }
}

object MiracastTransmitterAuthorizationStatus {
    const val Undecided: Int = 0
    const val Allowed: Int = 1
    const val AlwaysPrompt: Int = 2
    const val Blocked: Int = 3
}

