@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.networking.sockets

import kotlinx.cinterop.*
import windows.runtime.*

data class BandwidthStatistics(val outboundBitsPerSecond: ULong, val inboundBitsPerSecond: ULong, val outboundBitsPerSecondInstability: ULong, val inboundBitsPerSecondInstability: ULong, val outboundBandwidthPeaked: Boolean, val inboundBandwidthPeaked: Boolean) {
    fun write(memory: COpaquePointer) {
        fieldAt<ULongVar>(memory, 0L).value = outboundBitsPerSecond
        fieldAt<ULongVar>(memory, 8L).value = inboundBitsPerSecond
        fieldAt<ULongVar>(memory, 16L).value = outboundBitsPerSecondInstability
        fieldAt<ULongVar>(memory, 24L).value = inboundBitsPerSecondInstability
        fieldAt<UByteVar>(memory, 32L).value = if (outboundBandwidthPeaked) 1u else 0u
        fieldAt<UByteVar>(memory, 33L).value = if (inboundBandwidthPeaked) 1u else 0u
    }

    companion object {
        fun read(memory: COpaquePointer): BandwidthStatistics = BandwidthStatistics(fieldAt<ULongVar>(memory, 0L).value, fieldAt<ULongVar>(memory, 8L).value, fieldAt<ULongVar>(memory, 16L).value, fieldAt<ULongVar>(memory, 24L).value, fieldAt<UByteVar>(memory, 32L).value.toInt() != 0, fieldAt<UByteVar>(memory, 33L).value.toInt() != 0)
    }
}

private fun abiIControlChannelTrigger_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIControlChannelTrigger_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIControlChannelTrigger_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIControlChannelTrigger_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIControlChannelTrigger_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIControlChannelTrigger_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIControlChannelTrigger_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIControlChannelTrigger_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIControlChannelTrigger_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIControlChannelTrigger_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIControlChannelTrigger_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIClosable_6_16285(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIControlChannelTrigger2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIControlChannelTriggerFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIControlChannelTriggerFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2, address(a3))

class ControlChannelTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(channelId: String, serverKeepAliveIntervalInMinutes: UInt) : this(newControlChannelTrigger0(channelId, serverKeepAliveIntervalInMinutes))
    constructor(channelId: String, serverKeepAliveIntervalInMinutes: UInt, resourceRequestType: Int) : this(newControlChannelTrigger1(channelId, serverKeepAliveIntervalInMinutes, resourceRequestType))
    val controlChannelTriggerId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIControlChannelTrigger_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    var serverKeepAliveIntervalInMinutes: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIControlChannelTrigger_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIControlChannelTrigger_8(ptr, value))
        }
    val currentKeepAliveIntervalInMinutes: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIControlChannelTrigger_9(ptr, out.ptr))
        out.value
    }
    val transportObject: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIControlChannelTrigger_10(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val keepAliveTrigger: windows.applicationmodel.background.IBackgroundTrigger? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIControlChannelTrigger_11(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.background.IBackgroundTrigger(it) }
    }
    val pushNotificationTrigger: windows.applicationmodel.background.IBackgroundTrigger? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIControlChannelTrigger_12(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.background.IBackgroundTrigger(it) }
    }
    fun usingTransport(transport: Inspectable?): Unit = memScoped {
        checkHresult(abiIControlChannelTrigger_13(ptr, transport?.ptr))
        Unit
    }
    fun waitForPushEnabled(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIControlChannelTrigger_14(ptr, out.ptr))
        out.value
    }
    fun decreaseNetworkKeepAliveInterval(): Unit = memScoped {
        checkHresult(abiIControlChannelTrigger_15(ptr))
        Unit
    }
    fun flushTransport(): Unit = memScoped {
        checkHresult(abiIControlChannelTrigger_16(ptr))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_16285(query(this@ControlChannelTrigger.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    val isWakeFromLowPowerSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIControlChannelTrigger2_6(query(this@ControlChannelTrigger.ptr, guidOf(0xaf00d237u, 0x51beu, 0x4514u, 0x97253556e1879580uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d1431a7u, 0xee96u, 0x40e8u, 0xa1998703cd969ec3uL)
    }
}

private fun newControlChannelTrigger0(channelId: String, serverKeepAliveIntervalInMinutes: UInt): COpaquePointer = memScoped {
    val h0 = hstringOf(channelId)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIControlChannelTriggerFactory_6(factory("Windows.Networking.Sockets.ControlChannelTrigger", guidOf(0xda4b7cf0u, 0x8d71u, 0x446fu, 0x88c3b95184a2d6cduL)), h0, serverKeepAliveIntervalInMinutes, out.ptr))
    out.value!!
}

private fun newControlChannelTrigger1(channelId: String, serverKeepAliveIntervalInMinutes: UInt, resourceRequestType: Int): COpaquePointer = memScoped {
    val h0 = hstringOf(channelId)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIControlChannelTriggerFactory_7(factory("Windows.Networking.Sockets.ControlChannelTrigger", guidOf(0xda4b7cf0u, 0x8d71u, 0x446fu, 0x88c3b95184a2d6cduL)), h0, serverKeepAliveIntervalInMinutes, resourceRequestType, out.ptr))
    out.value!!
}

object ControlChannelTriggerResetReason {
    const val FastUserSwitched: Int = 0
    const val LowPowerExit: Int = 1
    const val QuietHoursExit: Int = 2
    const val ApplicationRestart: Int = 3
}

object ControlChannelTriggerResourceType {
    const val RequestSoftwareSlot: Int = 0
    const val RequestHardwareSlot: Int = 1
}

object ControlChannelTriggerStatus {
    const val HardwareSlotRequested: Int = 0
    const val SoftwareSlotAllocated: Int = 1
    const val HardwareSlotAllocated: Int = 2
    const val PolicyError: Int = 3
    const val SystemError: Int = 4
    const val TransportDisconnected: Int = 5
    const val ServiceUnavailable: Int = 6
}

private fun abiIDatagramSocket_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDatagramSocket_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDatagramSocket_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDatagramSocket_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDatagramSocket_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDatagramSocket_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDatagramSocket_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDatagramSocket_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IOutputStream: CValue<GUID> get() = guidOf(0xe8736833u, 0xd013u, 0x5361u, 0x977dc5e99934680euL)

private fun abiIDatagramSocket_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDatagramSocket_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDatagramSocket2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDatagramSocket3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDatagramSocket3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDatagramSocket3_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDatagramSocket3_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2)

val IID_IAsyncOperation_IVectorView_EndpointPair: CValue<GUID> get() = guidOf(0xafc2ff8eu, 0xe393u, 0x566au, 0x89c4d043e940050duL)

private fun abiIDatagramSocketStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIVectorView_1_6_16305(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_16306(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_EndpointPair(ptr: COpaquePointer) : ComVector<windows.networking.EndpointPair?>(ptr) {
    override operator fun get(index: UInt): windows.networking.EndpointPair? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_16305(ptr, index, out.ptr))
        out.value?.let { windows.networking.EndpointPair(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_16306(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8780a851u, 0x6d48u, 0x5006u, 0x928881f3d7045a96uL)
    }
}

private fun abiIDatagramSocketStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

class DatagramSocket(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.Sockets.DatagramSocket"))
    val control: windows.networking.sockets.DatagramSocketControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDatagramSocket_6(ptr, out.ptr))
        out.value?.let { windows.networking.sockets.DatagramSocketControl(it) }
    }
    val information: windows.networking.sockets.DatagramSocketInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDatagramSocket_7(ptr, out.ptr))
        out.value?.let { windows.networking.sockets.DatagramSocketInformation(it) }
    }
    val outputStream: windows.storage.streams.IOutputStream? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDatagramSocket_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IOutputStream(it) }
    }
    suspend fun connectAsync(remoteHostName: windows.networking.HostName?, remoteServiceName: String): Unit {
        val operation = memScoped {
            val h1 = hstringOf(remoteServiceName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDatagramSocket_9(ptr, remoteHostName?.ptr, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun connectAsync(endpointPair: windows.networking.EndpointPair?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDatagramSocket_10(ptr, endpointPair?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun bindServiceNameAsync(localServiceName: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(localServiceName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDatagramSocket_11(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun bindEndpointAsync(localHostName: windows.networking.HostName?, localServiceName: String): Unit {
        val operation = memScoped {
            val h1 = hstringOf(localServiceName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDatagramSocket_12(ptr, localHostName?.ptr, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun joinMulticastGroup(host: windows.networking.HostName?): Unit = memScoped {
        checkHresult(abiIDatagramSocket_13(ptr, host?.ptr))
        Unit
    }
    suspend fun getOutputStreamAsync(remoteHostName: windows.networking.HostName?, remoteServiceName: String): windows.storage.streams.IOutputStream? {
        val operation = memScoped {
            val h1 = hstringOf(remoteServiceName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDatagramSocket_14(ptr, remoteHostName?.ptr, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xbcb37f4fu, 0x3af4u, 0x561cu, 0xa9e3eef1738494d7uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IOutputStream(it) }
            }
        }
    }
    suspend fun getOutputStreamAsync(endpointPair: windows.networking.EndpointPair?): windows.storage.streams.IOutputStream? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDatagramSocket_15(ptr, endpointPair?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xbcb37f4fu, 0x3af4u, 0x561cu, 0xa9e3eef1738494d7uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IOutputStream(it) }
            }
        }
    }
    fun onMessageReceived(handler: (windows.networking.sockets.DatagramSocket?, windows.networking.sockets.DatagramSocketMessageReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0x4482e19bu, 0x2389u, 0x5767u, 0x9b0b8d7a8ef55743uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.sockets.DatagramSocket(it) }
            val p1 = lent(a1) { windows.networking.sockets.DatagramSocketMessageReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_16285(query(this@DatagramSocket.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    suspend fun bindServiceNameAsync(localServiceName: String, adapter: windows.networking.connectivity.NetworkAdapter?): Unit {
        val operation = memScoped {
            val h0 = hstringOf(localServiceName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDatagramSocket2_6(query(this@DatagramSocket.ptr, guidOf(0xd83ba354u, 0x9a9du, 0x4185u, 0xa20a1424c9c2a7cduL)), h0, adapter?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun cancelIOAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDatagramSocket3_6(query(this@DatagramSocket.ptr, guidOf(0x37544f09u, 0xab92u, 0x4306u, 0x9ac10c381283d9c6uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun transferOwnership(socketId: String): Unit = memScoped {
        val h0 = hstringOf(socketId)
        checkHresult(abiIDatagramSocket3_9(query(this@DatagramSocket.ptr, guidOf(0x37544f09u, 0xab92u, 0x4306u, 0x9ac10c381283d9c6uL)), h0))
        Unit
    }
    fun transferOwnership(socketId: String, data: windows.networking.sockets.SocketActivityContext?): Unit = memScoped {
        val h0 = hstringOf(socketId)
        checkHresult(abiIDatagramSocket3_10(query(this@DatagramSocket.ptr, guidOf(0x37544f09u, 0xab92u, 0x4306u, 0x9ac10c381283d9c6uL)), h0, data?.ptr))
        Unit
    }
    fun transferOwnership(socketId: String, data: windows.networking.sockets.SocketActivityContext?, keepAliveTime: windows.foundation.TimeSpan): Unit = memScoped {
        val h0 = hstringOf(socketId)
        val s2 = allocArray<LongVar>(1)
        keepAliveTime.write(s2)
        checkHresult(abiIDatagramSocket3_11(query(this@DatagramSocket.ptr, guidOf(0x37544f09u, 0xab92u, 0x4306u, 0x9ac10c381283d9c6uL)), h0, data?.ptr, byValue(s2, 8L)))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7fe25bbbu, 0xc3bcu, 0x4677u, 0x8446ca28a465a3afuL)
        suspend fun getEndpointPairsAsync(remoteHostName: windows.networking.HostName?, remoteServiceName: String): windows.networking.sockets.IVectorView_EndpointPair? {
            val operation = memScoped {
                val h1 = hstringOf(remoteServiceName)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIDatagramSocketStatics_6(factory("Windows.Networking.Sockets.DatagramSocket", guidOf(0xe9c62aeeu, 0x1494u, 0x4a21u, 0xbb7e8589fc751d9duL)), remoteHostName?.ptr, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x20d6faabu, 0x3b8eu, 0x5a1fu, 0x8397b01cb219a18duL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.networking.sockets.IVectorView_EndpointPair(it) }
                }
            }
        }
    
        suspend fun getEndpointPairsAsync(remoteHostName: windows.networking.HostName?, remoteServiceName: String, sortOptions: UInt): windows.networking.sockets.IVectorView_EndpointPair? {
            val operation = memScoped {
                val h1 = hstringOf(remoteServiceName)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIDatagramSocketStatics_7(factory("Windows.Networking.Sockets.DatagramSocket", guidOf(0xe9c62aeeu, 0x1494u, 0x4a21u, 0xbb7e8589fc751d9duL)), remoteHostName?.ptr, h1, sortOptions, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x20d6faabu, 0x3b8eu, 0x5a1fu, 0x8397b01cb219a18duL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.networking.sockets.IVectorView_EndpointPair(it) }
                }
            }
        }
    
    }
}

private fun abiIDatagramSocketControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDatagramSocketControl_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDatagramSocketControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDatagramSocketControl_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDatagramSocketControl2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDatagramSocketControl2_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDatagramSocketControl2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDatagramSocketControl2_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDatagramSocketControl3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDatagramSocketControl3_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class DatagramSocketControl(ptr: COpaquePointer) : Inspectable(ptr) {
    var qualityOfService: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDatagramSocketControl_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDatagramSocketControl_7(ptr, value))
        }
    var outboundUnicastHopLimit: UByte
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDatagramSocketControl_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDatagramSocketControl_9(ptr, value))
        }
    var inboundBufferSizeInBytes: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDatagramSocketControl2_6(query(this@DatagramSocketControl.ptr, guidOf(0x33ead5c2u, 0x979cu, 0x4415u, 0x82a13cfaf646c192uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDatagramSocketControl2_7(query(this@DatagramSocketControl.ptr, guidOf(0x33ead5c2u, 0x979cu, 0x4415u, 0x82a13cfaf646c192uL)), value))
        }
    var dontFragment: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDatagramSocketControl2_8(query(this@DatagramSocketControl.ptr, guidOf(0x33ead5c2u, 0x979cu, 0x4415u, 0x82a13cfaf646c192uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDatagramSocketControl2_9(query(this@DatagramSocketControl.ptr, guidOf(0x33ead5c2u, 0x979cu, 0x4415u, 0x82a13cfaf646c192uL)), (if (value) 1 else 0).toUByte()))
        }
    var multicastOnly: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDatagramSocketControl3_6(query(this@DatagramSocketControl.ptr, guidOf(0xd4eb8256u, 0x1f6du, 0x4598u, 0x9b57d42a001df349uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDatagramSocketControl3_7(query(this@DatagramSocketControl.ptr, guidOf(0xd4eb8256u, 0x1f6du, 0x4598u, 0x9b57d42a001df349uL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x52ac3f2eu, 0x349au, 0x4135u, 0xbb58b79b2647d390uL)
    }
}

private fun abiIDatagramSocketInformation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDatagramSocketInformation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDatagramSocketInformation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDatagramSocketInformation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DatagramSocketInformation(ptr: COpaquePointer) : Inspectable(ptr) {
    val localAddress: windows.networking.HostName? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDatagramSocketInformation_6(ptr, out.ptr))
        out.value?.let { windows.networking.HostName(it) }
    }
    val localPort: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDatagramSocketInformation_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val remoteAddress: windows.networking.HostName? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDatagramSocketInformation_8(ptr, out.ptr))
        out.value?.let { windows.networking.HostName(it) }
    }
    val remotePort: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDatagramSocketInformation_9(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f1a569au, 0x55fbu, 0x48cdu, 0x97067a974f7b1585uL)
    }
}

private fun abiIDatagramSocketMessageReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDatagramSocketMessageReceivedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDatagramSocketMessageReceivedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDatagramSocketMessageReceivedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDatagramSocketMessageReceivedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DatagramSocketMessageReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val remoteAddress: windows.networking.HostName? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDatagramSocketMessageReceivedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.networking.HostName(it) }
    }
    val remotePort: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDatagramSocketMessageReceivedEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val localAddress: windows.networking.HostName? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDatagramSocketMessageReceivedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.networking.HostName(it) }
    }
    fun getDataReader(): windows.storage.streams.DataReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDatagramSocketMessageReceivedEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.storage.streams.DataReader(it) }
    }
    fun getDataStream(): windows.storage.streams.IInputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDatagramSocketMessageReceivedEventArgs_10(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IInputStream(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e2ddca2u, 0x1712u, 0x4ce4u, 0xb1798c652c6d107euL)
    }
}

private fun abiIControlChannelTriggerEventDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IControlChannelTriggerEventDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val controlChannelTrigger: windows.networking.sockets.ControlChannelTrigger? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIControlChannelTriggerEventDetails_6(ptr, out.ptr))
        out.value?.let { windows.networking.sockets.ControlChannelTrigger(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b36e047u, 0x89bbu, 0x4236u, 0x96ac71d012bb4869uL)
    }
}

private fun abiIControlChannelTriggerResetEventDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIControlChannelTriggerResetEventDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIControlChannelTriggerResetEventDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IControlChannelTriggerResetEventDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val resetReason: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIControlChannelTriggerResetEventDetails_6(ptr, out.ptr))
        out.value
    }
    val hardwareSlotReset: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIControlChannelTriggerResetEventDetails_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val softwareSlotReset: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIControlChannelTriggerResetEventDetails_8(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6851038eu, 0x8ec4u, 0x42feu, 0x9bb221e91b7bfcb1uL)
    }
}

private fun abiIWebSocket_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebSocket_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWebSocket_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWebSocket_11(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class IWebSocket(ptr: COpaquePointer) : Inspectable(ptr) {
    val outputStream: windows.storage.streams.IOutputStream? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocket_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IOutputStream(it) }
    }
    suspend fun connectAsync(uri: windows.foundation.Uri?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWebSocket_7(ptr, uri?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun setRequestHeader(headerName: String, headerValue: String): Unit = memScoped {
        val h0 = hstringOf(headerName)
        val h1 = hstringOf(headerValue)
        checkHresult(abiIWebSocket_8(ptr, h0, h1))
        Unit
    }
    fun onClosed(handler: (windows.networking.sockets.IWebSocket?, windows.networking.sockets.WebSocketClosedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0x3cf8f90u, 0x1669u, 0x5f4du, 0x94042b784678e6dduL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.sockets.IWebSocket(it) }
            val p1 = lent(a1) { windows.networking.sockets.WebSocketClosedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(code: UShort, reason: String): Unit = memScoped {
        val h1 = hstringOf(reason)
        checkHresult(abiIWebSocket_11(ptr, code, h1))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf877396fu, 0x99b1u, 0x4e18u, 0xbc08850c9adf156euL)
    }
}

private fun abiIWebSocketControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebSocketControl_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWebSocketControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebSocketControl_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebSocketControl_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebSocketControl_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

private fun abiIVector_1_6_16341(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_16342(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_16305(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_16306(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIVector_1_8_16343(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_16344(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_16345(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_16346(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_16347(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_16348(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_16349(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_16341(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_16342(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.networking.sockets.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_16343(ptr, out.ptr))
        out.value?.let { windows.networking.sockets.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_16344(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_16345(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_16346(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_16347(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_16348(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_16349(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiIWebSocketControl_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IWebSocketControl(ptr: COpaquePointer) : Inspectable(ptr) {
    var outboundBufferSizeInBytes: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIWebSocketControl_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIWebSocketControl_7(ptr, value))
        }
    var serverCredential: windows.security.credentials.PasswordCredential?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocketControl_8(ptr, out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIWebSocketControl_9(ptr, value?.ptr))
        }
    var proxyCredential: windows.security.credentials.PasswordCredential?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocketControl_10(ptr, out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIWebSocketControl_11(ptr, value?.ptr))
        }
    val supportedProtocols: windows.networking.sockets.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocketControl_12(ptr, out.ptr))
        out.value?.let { windows.networking.sockets.IVector_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2ec4bdc3u, 0xd9a5u, 0x455au, 0x9811de24d45337e9uL)
    }
}

val IID_IVector_ChainValidationResult: CValue<GUID> get() = guidOf(0xd7828cf7u, 0x4301u, 0x58d3u, 0xaab506e5eefcf79fuL)

val IID_IVectorView_ChainValidationResult: CValue<GUID> get() = guidOf(0xcb383486u, 0xc2bcu, 0x5756u, 0x912d6a708a07e5bduL)

class IVectorView_ChainValidationResult(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_16305(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_16306(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb383486u, 0xc2bcu, 0x5756u, 0x912d6a708a07e5bduL)
    }
}

private fun abiIVector_1_10_16351(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_11_16352(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_13_16353(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class IVector_ChainValidationResult(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVector_1_6_16341(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_16342(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.networking.sockets.IVectorView_ChainValidationResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_16343(ptr, out.ptr))
        out.value?.let { windows.networking.sockets.IVectorView_ChainValidationResult(it) }
    }
    operator fun set(index: UInt, value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_10_16351(ptr, index, value0))
        Unit
    }
    fun insertAt(index: UInt, value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_11_16352(ptr, index, value0))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_16346(ptr, index))
        Unit
    }
    fun append(value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_13_16353(ptr, value0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_16348(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_16349(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7828cf7u, 0x4301u, 0x58d3u, 0xaab506e5eefcf79fuL)
    }
}

private fun abiIWebSocketControl2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IWebSocketControl2(ptr: COpaquePointer) : Inspectable(ptr) {
    val ignorableServerCertificateErrors: windows.networking.sockets.IVector_ChainValidationResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocketControl2_6(ptr, out.ptr))
        out.value?.let { windows.networking.sockets.IVector_ChainValidationResult(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79c3be03u, 0xf2cau, 0x461eu, 0xaf4e9665bc2d0620uL)
    }
}

private fun abiIWebSocketInformation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebSocketInformation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebSocketInformation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IWebSocketInformation(ptr: COpaquePointer) : Inspectable(ptr) {
    val localAddress: windows.networking.HostName? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocketInformation_6(ptr, out.ptr))
        out.value?.let { windows.networking.HostName(it) }
    }
    val bandwidthStatistics: windows.networking.sockets.BandwidthStatistics get() = memScoped {
        val out = allocArray<LongVar>(5)
        checkHresult(abiIWebSocketInformation_7(ptr, out))
        windows.networking.sockets.BandwidthStatistics.read(out)
    }
    val protocol: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocketInformation_8(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e01e316u, 0xc92au, 0x47a5u, 0xb25f07847639d181uL)
    }
}

private fun abiIWebSocketInformation2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebSocketInformation2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebSocketInformation2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_Certificate: CValue<GUID> get() = guidOf(0x963f7013u, 0x77c2u, 0x51c5u, 0x8038b5bcef633edbuL)

class IVectorView_Certificate(ptr: COpaquePointer) : ComVector<windows.security.cryptography.certificates.Certificate?>(ptr) {
    override operator fun get(index: UInt): windows.security.cryptography.certificates.Certificate? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_16305(ptr, index, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.Certificate(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_16306(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x963f7013u, 0x77c2u, 0x51c5u, 0x8038b5bcef633edbuL)
    }
}

private fun abiIWebSocketInformation2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IWebSocketInformation2(ptr: COpaquePointer) : Inspectable(ptr) {
    val serverCertificate: windows.security.cryptography.certificates.Certificate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocketInformation2_6(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.Certificate(it) }
    }
    val serverCertificateErrorSeverity: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWebSocketInformation2_7(ptr, out.ptr))
        out.value
    }
    val serverCertificateErrors: windows.networking.sockets.IVectorView_ChainValidationResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocketInformation2_8(ptr, out.ptr))
        out.value?.let { windows.networking.sockets.IVectorView_ChainValidationResult(it) }
    }
    val serverIntermediateCertificates: windows.networking.sockets.IVectorView_Certificate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocketInformation2_9(ptr, out.ptr))
        out.value?.let { windows.networking.sockets.IVectorView_Certificate(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xce1d39ceu, 0xa1b7u, 0x4d43u, 0x82698d5b981bd47auL)
    }
}

private fun abiIMessageWebSocket_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMessageWebSocket_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperationWithProgress_UInt32_UInt32: CValue<GUID> get() = guidOf(0xeccb574au, 0xc684u, 0x5572u, 0xa6796b0842cfb57fuL)

private fun abiIMessageWebSocket3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMessageWebSocket3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class MessageWebSocket(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.Sockets.MessageWebSocket"))
    val control: windows.networking.sockets.MessageWebSocketControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMessageWebSocket_6(ptr, out.ptr))
        out.value?.let { windows.networking.sockets.MessageWebSocketControl(it) }
    }
    val information: windows.networking.sockets.MessageWebSocketInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMessageWebSocket_7(ptr, out.ptr))
        out.value?.let { windows.networking.sockets.MessageWebSocketInformation(it) }
    }
    fun onMessageReceived(handler: (windows.networking.sockets.MessageWebSocket?, windows.networking.sockets.MessageWebSocketMessageReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xde980538u, 0x6dcdu, 0x52b0u, 0x802f4b6cf59a01abuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.sockets.MessageWebSocket(it) }
            val p1 = lent(a1) { windows.networking.sockets.MessageWebSocketMessageReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val outputStream: windows.storage.streams.IOutputStream? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocket_6(query(this@MessageWebSocket.ptr, guidOf(0xf877396fu, 0x99b1u, 0x4e18u, 0xbc08850c9adf156euL)), out.ptr))
        out.value?.let { windows.storage.streams.IOutputStream(it) }
    }
    suspend fun connectAsync(uri: windows.foundation.Uri?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWebSocket_7(query(this@MessageWebSocket.ptr, guidOf(0xf877396fu, 0x99b1u, 0x4e18u, 0xbc08850c9adf156euL)), uri?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun setRequestHeader(headerName: String, headerValue: String): Unit = memScoped {
        val h0 = hstringOf(headerName)
        val h1 = hstringOf(headerValue)
        checkHresult(abiIWebSocket_8(query(this@MessageWebSocket.ptr, guidOf(0xf877396fu, 0x99b1u, 0x4e18u, 0xbc08850c9adf156euL)), h0, h1))
        Unit
    }
    fun onClosed(handler: (windows.networking.sockets.IWebSocket?, windows.networking.sockets.WebSocketClosedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MessageWebSocket.ptr, guidOf(0xf877396fu, 0x99b1u, 0x4e18u, 0xbc08850c9adf156euL)), 9, 10, delegate2(guidOf(0x3cf8f90u, 0x1669u, 0x5f4du, 0x94042b784678e6dduL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.sockets.IWebSocket(it) }
            val p1 = lent(a1) { windows.networking.sockets.WebSocketClosedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(code: UShort, reason: String): Unit = memScoped {
        val h1 = hstringOf(reason)
        checkHresult(abiIWebSocket_11(query(this@MessageWebSocket.ptr, guidOf(0xf877396fu, 0x99b1u, 0x4e18u, 0xbc08850c9adf156euL)), code, h1))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_16285(query(this@MessageWebSocket.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    fun onServerCustomValidationRequested(handler: (windows.networking.sockets.MessageWebSocket?, windows.networking.sockets.WebSocketServerCustomValidationRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MessageWebSocket.ptr, guidOf(0xbed0cee7u, 0xf9c8u, 0x440au, 0x9ad5737281d9742euL)), 6, 7, delegate2(guidOf(0x2c34c585u, 0x9cf6u, 0x56c7u, 0x8dd15da26e322078uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.sockets.MessageWebSocket(it) }
            val p1 = lent(a1) { windows.networking.sockets.WebSocketServerCustomValidationRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun sendNonfinalFrameAsync(data: Inspectable?): UInt {
        val operation = memScoped {
            val q0 = data?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMessageWebSocket3_6(query(this@MessageWebSocket.ptr, guidOf(0x59d9defbu, 0x71afu, 0x4349u, 0x8487911fcf681597uL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x1e466dc5u, 0x840fu, 0x54f9u, 0xb8775e3a9f4b6c74uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun sendFinalFrameAsync(data: Inspectable?): UInt {
        val operation = memScoped {
            val q0 = data?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMessageWebSocket3_7(query(this@MessageWebSocket.ptr, guidOf(0x59d9defbu, 0x71afu, 0x4349u, 0x8487911fcf681597uL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x1e466dc5u, 0x840fu, 0x54f9u, 0xb8775e3a9f4b6c74uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33727d08u, 0x34d5u, 0x4746u, 0xad7b8dde5bc2ef88uL)
    }
}

private fun abiIMessageWebSocketControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMessageWebSocketControl_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMessageWebSocketControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMessageWebSocketControl_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMessageWebSocketControl2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMessageWebSocketControl2_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMessageWebSocketControl2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMessageWebSocketControl2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMessageWebSocketControl2_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMessageWebSocketControl2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMessageWebSocketControl2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MessageWebSocketControl(ptr: COpaquePointer) : Inspectable(ptr) {
    var maxMessageSize: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMessageWebSocketControl_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMessageWebSocketControl_7(ptr, value))
        }
    var messageType: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMessageWebSocketControl_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMessageWebSocketControl_9(ptr, value))
        }
    var outboundBufferSizeInBytes: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIWebSocketControl_6(query(this@MessageWebSocketControl.ptr, guidOf(0x2ec4bdc3u, 0xd9a5u, 0x455au, 0x9811de24d45337e9uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIWebSocketControl_7(query(this@MessageWebSocketControl.ptr, guidOf(0x2ec4bdc3u, 0xd9a5u, 0x455au, 0x9811de24d45337e9uL)), value))
        }
    var serverCredential: windows.security.credentials.PasswordCredential?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocketControl_8(query(this@MessageWebSocketControl.ptr, guidOf(0x2ec4bdc3u, 0xd9a5u, 0x455au, 0x9811de24d45337e9uL)), out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIWebSocketControl_9(query(this@MessageWebSocketControl.ptr, guidOf(0x2ec4bdc3u, 0xd9a5u, 0x455au, 0x9811de24d45337e9uL)), value?.ptr))
        }
    var proxyCredential: windows.security.credentials.PasswordCredential?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocketControl_10(query(this@MessageWebSocketControl.ptr, guidOf(0x2ec4bdc3u, 0xd9a5u, 0x455au, 0x9811de24d45337e9uL)), out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIWebSocketControl_11(query(this@MessageWebSocketControl.ptr, guidOf(0x2ec4bdc3u, 0xd9a5u, 0x455au, 0x9811de24d45337e9uL)), value?.ptr))
        }
    val supportedProtocols: windows.networking.sockets.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocketControl_12(query(this@MessageWebSocketControl.ptr, guidOf(0x2ec4bdc3u, 0xd9a5u, 0x455au, 0x9811de24d45337e9uL)), out.ptr))
        out.value?.let { windows.networking.sockets.IVector_String(it) }
    }
    val ignorableServerCertificateErrors: windows.networking.sockets.IVector_ChainValidationResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocketControl2_6(query(this@MessageWebSocketControl.ptr, guidOf(0x79c3be03u, 0xf2cau, 0x461eu, 0xaf4e9665bc2d0620uL)), out.ptr))
        out.value?.let { windows.networking.sockets.IVector_ChainValidationResult(it) }
    }
    var desiredUnsolicitedPongInterval: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMessageWebSocketControl2_6(query(this@MessageWebSocketControl.ptr, guidOf(0xe30fd791u, 0x80cu, 0x400au, 0xa71227dfa9e744d8uL)), out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMessageWebSocketControl2_7(query(this@MessageWebSocketControl.ptr, guidOf(0xe30fd791u, 0x80cu, 0x400au, 0xa71227dfa9e744d8uL)), byValue(s0, 8L)))
        }
    val actualUnsolicitedPongInterval: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMessageWebSocketControl2_8(query(this@MessageWebSocketControl.ptr, guidOf(0xe30fd791u, 0x80cu, 0x400au, 0xa71227dfa9e744d8uL)), out))
        windows.foundation.TimeSpan.read(out)
    }
    var receiveMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMessageWebSocketControl2_9(query(this@MessageWebSocketControl.ptr, guidOf(0xe30fd791u, 0x80cu, 0x400au, 0xa71227dfa9e744d8uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMessageWebSocketControl2_10(query(this@MessageWebSocketControl.ptr, guidOf(0xe30fd791u, 0x80cu, 0x400au, 0xa71227dfa9e744d8uL)), value))
        }
    var clientCertificate: windows.security.cryptography.certificates.Certificate?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMessageWebSocketControl2_11(query(this@MessageWebSocketControl.ptr, guidOf(0xe30fd791u, 0x80cu, 0x400au, 0xa71227dfa9e744d8uL)), out.ptr))
        out.value?.let { windows.security.cryptography.certificates.Certificate(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMessageWebSocketControl2_12(query(this@MessageWebSocketControl.ptr, guidOf(0xe30fd791u, 0x80cu, 0x400au, 0xa71227dfa9e744d8uL)), value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8118388au, 0xc629u, 0x4f0au, 0x80fb81fc05538862uL)
    }
}

class MessageWebSocketInformation(ptr: COpaquePointer) : Inspectable(ptr) {
    val localAddress: windows.networking.HostName? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocketInformation_6(ptr, out.ptr))
        out.value?.let { windows.networking.HostName(it) }
    }
    val bandwidthStatistics: windows.networking.sockets.BandwidthStatistics get() = memScoped {
        val out = allocArray<LongVar>(5)
        checkHresult(abiIWebSocketInformation_7(ptr, out))
        windows.networking.sockets.BandwidthStatistics.read(out)
    }
    val protocol: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocketInformation_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val serverCertificate: windows.security.cryptography.certificates.Certificate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocketInformation2_6(query(this@MessageWebSocketInformation.ptr, guidOf(0xce1d39ceu, 0xa1b7u, 0x4d43u, 0x82698d5b981bd47auL)), out.ptr))
        out.value?.let { windows.security.cryptography.certificates.Certificate(it) }
    }
    val serverCertificateErrorSeverity: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWebSocketInformation2_7(query(this@MessageWebSocketInformation.ptr, guidOf(0xce1d39ceu, 0xa1b7u, 0x4d43u, 0x82698d5b981bd47auL)), out.ptr))
        out.value
    }
    val serverCertificateErrors: windows.networking.sockets.IVectorView_ChainValidationResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocketInformation2_8(query(this@MessageWebSocketInformation.ptr, guidOf(0xce1d39ceu, 0xa1b7u, 0x4d43u, 0x82698d5b981bd47auL)), out.ptr))
        out.value?.let { windows.networking.sockets.IVectorView_ChainValidationResult(it) }
    }
    val serverIntermediateCertificates: windows.networking.sockets.IVectorView_Certificate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocketInformation2_9(query(this@MessageWebSocketInformation.ptr, guidOf(0xce1d39ceu, 0xa1b7u, 0x4d43u, 0x82698d5b981bd47auL)), out.ptr))
        out.value?.let { windows.networking.sockets.IVectorView_Certificate(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e01e316u, 0xc92au, 0x47a5u, 0xb25f07847639d181uL)
    }
}

private fun abiIMessageWebSocketMessageReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMessageWebSocketMessageReceivedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMessageWebSocketMessageReceivedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMessageWebSocketMessageReceivedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MessageWebSocketMessageReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val messageType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMessageWebSocketMessageReceivedEventArgs_6(ptr, out.ptr))
        out.value
    }
    fun getDataReader(): windows.storage.streams.DataReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMessageWebSocketMessageReceivedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.DataReader(it) }
    }
    fun getDataStream(): windows.storage.streams.IInputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMessageWebSocketMessageReceivedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IInputStream(it) }
    }
    val isMessageComplete: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMessageWebSocketMessageReceivedEventArgs2_6(query(this@MessageWebSocketMessageReceivedEventArgs.ptr, guidOf(0x89ce06fdu, 0xdd6fu, 0x4a07u, 0x87f9f9eb4d89d83duL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x478c22acu, 0x4c4bu, 0x42edu, 0x9ed71ef9f94fa3d5uL)
    }
}

object MessageWebSocketReceiveMode {
    const val FullMessage: Int = 0
    const val PartialMessage: Int = 1
}

data class RoundTripTimeStatistics(val variance: UInt, val max: UInt, val min: UInt, val sum: UInt) {
    fun write(memory: COpaquePointer) {
        fieldAt<UIntVar>(memory, 0L).value = variance
        fieldAt<UIntVar>(memory, 4L).value = max
        fieldAt<UIntVar>(memory, 8L).value = min
        fieldAt<UIntVar>(memory, 12L).value = sum
    }

    companion object {
        fun read(memory: COpaquePointer): RoundTripTimeStatistics = RoundTripTimeStatistics(fieldAt<UIntVar>(memory, 0L).value, fieldAt<UIntVar>(memory, 4L).value, fieldAt<UIntVar>(memory, 8L).value, fieldAt<UIntVar>(memory, 12L).value)
    }
}

private fun abiIServerMessageWebSocket_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIServerMessageWebSocket_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIServerMessageWebSocket_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIServerMessageWebSocket_13(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class ServerMessageWebSocket(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onMessageReceived(handler: (windows.networking.sockets.ServerMessageWebSocket?, windows.networking.sockets.MessageWebSocketMessageReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x6e66714bu, 0x94d1u, 0x5c08u, 0xb2b310b891d08747uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.sockets.ServerMessageWebSocket(it) }
            val p1 = lent(a1) { windows.networking.sockets.MessageWebSocketMessageReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val control: windows.networking.sockets.ServerMessageWebSocketControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIServerMessageWebSocket_8(ptr, out.ptr))
        out.value?.let { windows.networking.sockets.ServerMessageWebSocketControl(it) }
    }
    val information: windows.networking.sockets.ServerMessageWebSocketInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIServerMessageWebSocket_9(ptr, out.ptr))
        out.value?.let { windows.networking.sockets.ServerMessageWebSocketInformation(it) }
    }
    val outputStream: windows.storage.streams.IOutputStream? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIServerMessageWebSocket_10(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IOutputStream(it) }
    }
    fun onClosed(handler: (windows.networking.sockets.ServerMessageWebSocket?, windows.networking.sockets.WebSocketClosedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0xcae65204u, 0xb986u, 0x5cf3u, 0x87eab67b00fba78duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.sockets.ServerMessageWebSocket(it) }
            val p1 = lent(a1) { windows.networking.sockets.WebSocketClosedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(code: UShort, reason: String): Unit = memScoped {
        val h1 = hstringOf(reason)
        checkHresult(abiIServerMessageWebSocket_13(ptr, code, h1))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_16285(query(this@ServerMessageWebSocket.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3ac9240u, 0x813bu, 0x5efdu, 0x7e11ae2305fc77f1uL)
    }
}

private fun abiIServerMessageWebSocketControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIServerMessageWebSocketControl_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class ServerMessageWebSocketControl(ptr: COpaquePointer) : Inspectable(ptr) {
    var messageType: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIServerMessageWebSocketControl_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIServerMessageWebSocketControl_7(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69c2f051u, 0x1c1fu, 0x587au, 0x45192181610192b7uL)
    }
}

private fun abiIServerMessageWebSocketInformation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIServerMessageWebSocketInformation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIServerMessageWebSocketInformation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ServerMessageWebSocketInformation(ptr: COpaquePointer) : Inspectable(ptr) {
    val bandwidthStatistics: windows.networking.sockets.BandwidthStatistics get() = memScoped {
        val out = allocArray<LongVar>(5)
        checkHresult(abiIServerMessageWebSocketInformation_6(ptr, out))
        windows.networking.sockets.BandwidthStatistics.read(out)
    }
    val protocol: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIServerMessageWebSocketInformation_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val localAddress: windows.networking.HostName? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIServerMessageWebSocketInformation_8(ptr, out.ptr))
        out.value?.let { windows.networking.HostName(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc32b45fu, 0x4448u, 0x5505u, 0x6cc909afa8915f5duL)
    }
}

private fun abiIServerStreamWebSocket_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIServerStreamWebSocket_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIServerStreamWebSocket_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIServerStreamWebSocket_11(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class ServerStreamWebSocket(ptr: COpaquePointer) : Inspectable(ptr) {
    val information: windows.networking.sockets.ServerStreamWebSocketInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIServerStreamWebSocket_6(ptr, out.ptr))
        out.value?.let { windows.networking.sockets.ServerStreamWebSocketInformation(it) }
    }
    val inputStream: windows.storage.streams.IInputStream? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIServerStreamWebSocket_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IInputStream(it) }
    }
    val outputStream: windows.storage.streams.IOutputStream? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIServerStreamWebSocket_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IOutputStream(it) }
    }
    fun onClosed(handler: (windows.networking.sockets.ServerStreamWebSocket?, windows.networking.sockets.WebSocketClosedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0xb51c5b3bu, 0x161bu, 0x559eu, 0xa5530059336329ccuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.sockets.ServerStreamWebSocket(it) }
            val p1 = lent(a1) { windows.networking.sockets.WebSocketClosedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(code: UShort, reason: String): Unit = memScoped {
        val h1 = hstringOf(reason)
        checkHresult(abiIServerStreamWebSocket_11(ptr, code, h1))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_16285(query(this@ServerStreamWebSocket.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2ced5bbfu, 0x74f6u, 0x55e4u, 0x79df9132680dfee8uL)
    }
}

private fun abiIServerStreamWebSocketInformation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIServerStreamWebSocketInformation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIServerStreamWebSocketInformation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ServerStreamWebSocketInformation(ptr: COpaquePointer) : Inspectable(ptr) {
    val bandwidthStatistics: windows.networking.sockets.BandwidthStatistics get() = memScoped {
        val out = allocArray<LongVar>(5)
        checkHresult(abiIServerStreamWebSocketInformation_6(ptr, out))
        windows.networking.sockets.BandwidthStatistics.read(out)
    }
    val protocol: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIServerStreamWebSocketInformation_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val localAddress: windows.networking.HostName? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIServerStreamWebSocketInformation_8(ptr, out.ptr))
        out.value?.let { windows.networking.HostName(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc32b45fu, 0x4448u, 0x5505u, 0x6cc909aba8915f5duL)
    }
}

object SocketActivityConnectedStandbyAction {
    const val DoNotWake: Int = 0
    const val Wake: Int = 1
}

private fun abiISocketActivityContext_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocketActivityContextFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SocketActivityContext(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(data: Inspectable?) : this(newSocketActivityContext0(data))
    val data: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocketActivityContext_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43b04d64u, 0x4c85u, 0x4396u, 0xa6371d973f6ebd49uL)
    }
}

private fun newSocketActivityContext0(data: Inspectable?): COpaquePointer = memScoped {
    val q0 = data?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISocketActivityContextFactory_6(factory("Windows.Networking.Sockets.SocketActivityContext", guidOf(0xb99fc3c3u, 0x88cu, 0x4388u, 0x83ae2525138e049auL)), q0, out.ptr))
    out.value!!
}

private fun abiISocketActivityInformation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocketActivityInformation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocketActivityInformation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocketActivityInformation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocketActivityInformation_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocketActivityInformation_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_SocketActivityInformation: CValue<GUID> get() = guidOf(0xe6ac8beeu, 0xa31cu, 0x5af2u, 0x92275be2f9e80763uL)

private fun abiIMapView_2_6_16405(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_16406(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_16407(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_SocketActivityInformation(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.networking.sockets.SocketActivityInformation? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_16405(ptr, h0, out.ptr))
        out.value?.let { windows.networking.sockets.SocketActivityInformation(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_16406(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_16407(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe6ac8beeu, 0xa31cu, 0x5af2u, 0x92275be2f9e80763uL)
    }
}

private fun abiISocketActivityInformationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SocketActivityInformation(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocketActivityInformation_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val socketKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISocketActivityInformation_8(ptr, out.ptr))
        out.value
    }
    val context: windows.networking.sockets.SocketActivityContext? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocketActivityInformation_9(ptr, out.ptr))
        out.value?.let { windows.networking.sockets.SocketActivityContext(it) }
    }
    val datagramSocket: windows.networking.sockets.DatagramSocket? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocketActivityInformation_10(ptr, out.ptr))
        out.value?.let { windows.networking.sockets.DatagramSocket(it) }
    }
    val streamSocket: windows.networking.sockets.StreamSocket? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocketActivityInformation_11(ptr, out.ptr))
        out.value?.let { windows.networking.sockets.StreamSocket(it) }
    }
    val streamSocketListener: windows.networking.sockets.StreamSocketListener? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocketActivityInformation_12(ptr, out.ptr))
        out.value?.let { windows.networking.sockets.StreamSocketListener(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d8a42e4u, 0xa87eu, 0x4b74u, 0x9968185b2511defeuL)
        val allSockets: windows.networking.sockets.IMapView_String_SocketActivityInformation? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISocketActivityInformationStatics_6(factory("Windows.Networking.Sockets.SocketActivityInformation", guidOf(0x8570b47au, 0x7e7du, 0x4736u, 0x80411327a6543c56uL)), out.ptr))
            out.value?.let { windows.networking.sockets.IMapView_String_SocketActivityInformation(it) }
        }
    
    }
}

object SocketActivityKind {
    const val None: Int = 0
    const val StreamSocketListener: Int = 1
    const val DatagramSocket: Int = 2
    const val StreamSocket: Int = 3
}

private fun abiISocketActivityTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocketActivityTriggerDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SocketActivityTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val reason: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISocketActivityTriggerDetails_6(ptr, out.ptr))
        out.value
    }
    val socketInformation: windows.networking.sockets.SocketActivityInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocketActivityTriggerDetails_7(ptr, out.ptr))
        out.value?.let { windows.networking.sockets.SocketActivityInformation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x45f406a7u, 0xfc9fu, 0x4f81u, 0xacad355fef51e67buL)
    }
}

object SocketActivityTriggerReason {
    const val None: Int = 0
    const val SocketActivity: Int = 1
    const val ConnectionAccepted: Int = 2
    const val KeepAliveTimerExpired: Int = 3
    const val SocketClosed: Int = 4
}

private fun abiISocketErrorStatics_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class SocketError(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun getStatus(hresult: Int): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiISocketErrorStatics_6(factory("Windows.Networking.Sockets.SocketError", guidOf(0x828337f4u, 0x7d56u, 0x4d8eu, 0xb7b4a07dd7c1bca9uL)), hresult, out.ptr))
            out.value
        }
    
    }
}

object SocketErrorStatus {
    const val Unknown: Int = 0
    const val OperationAborted: Int = 1
    const val HttpInvalidServerResponse: Int = 2
    const val ConnectionTimedOut: Int = 3
    const val AddressFamilyNotSupported: Int = 4
    const val SocketTypeNotSupported: Int = 5
    const val HostNotFound: Int = 6
    const val NoDataRecordOfRequestedType: Int = 7
    const val NonAuthoritativeHostNotFound: Int = 8
    const val ClassTypeNotFound: Int = 9
    const val AddressAlreadyInUse: Int = 10
    const val CannotAssignRequestedAddress: Int = 11
    const val ConnectionRefused: Int = 12
    const val NetworkIsUnreachable: Int = 13
    const val UnreachableHost: Int = 14
    const val NetworkIsDown: Int = 15
    const val NetworkDroppedConnectionOnReset: Int = 16
    const val SoftwareCausedConnectionAbort: Int = 17
    const val ConnectionResetByPeer: Int = 18
    const val HostIsDown: Int = 19
    const val NoAddressesFound: Int = 20
    const val TooManyOpenFiles: Int = 21
    const val MessageTooLong: Int = 22
    const val CertificateExpired: Int = 23
    const val CertificateUntrustedRoot: Int = 24
    const val CertificateCommonNameIsIncorrect: Int = 25
    const val CertificateWrongUsage: Int = 26
    const val CertificateRevoked: Int = 27
    const val CertificateNoRevocationCheck: Int = 28
    const val CertificateRevocationServerOffline: Int = 29
    const val CertificateIsInvalid: Int = 30
}

object SocketMessageType {
    const val Binary: Int = 0
    const val Utf8: Int = 1
}

object SocketProtectionLevel {
    const val PlainSocket: Int = 0
    const val Ssl: Int = 1
    const val SslAllowNullEncryption: Int = 2
    const val BluetoothEncryptionAllowNullAuthentication: Int = 3
    const val BluetoothEncryptionWithAuthentication: Int = 4
    const val Ssl3AllowWeakEncryption: Int = 5
    const val Tls10: Int = 6
    const val Tls11: Int = 7
    const val Tls12: Int = 8
    const val Unspecified: Int = 9
    const val Tls13: Int = 10
}

object SocketQualityOfService {
    const val Normal: Int = 0
    const val LowLatency: Int = 1
}

object SocketSslErrorSeverity {
    const val None: Int = 0
    const val Ignorable: Int = 1
    const val Fatal: Int = 2
}

private fun abiIStreamSocket_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocket_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocket_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocket_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocket_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStreamSocket_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIStreamSocket_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIStreamSocket_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIStreamSocket_14(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIStreamSocket2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4))

private fun abiIStreamSocket3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocket3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocket3_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStreamSocket3_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIStreamSocketStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIStreamSocketStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

class StreamSocket(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.Sockets.StreamSocket"))
    val control: windows.networking.sockets.StreamSocketControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStreamSocket_6(ptr, out.ptr))
        out.value?.let { windows.networking.sockets.StreamSocketControl(it) }
    }
    val information: windows.networking.sockets.StreamSocketInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStreamSocket_7(ptr, out.ptr))
        out.value?.let { windows.networking.sockets.StreamSocketInformation(it) }
    }
    val inputStream: windows.storage.streams.IInputStream? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStreamSocket_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IInputStream(it) }
    }
    val outputStream: windows.storage.streams.IOutputStream? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStreamSocket_9(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IOutputStream(it) }
    }
    suspend fun connectAsync(endpointPair: windows.networking.EndpointPair?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStreamSocket_10(ptr, endpointPair?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun connectAsync(remoteHostName: windows.networking.HostName?, remoteServiceName: String): Unit {
        val operation = memScoped {
            val h1 = hstringOf(remoteServiceName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStreamSocket_11(ptr, remoteHostName?.ptr, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun connectAsync(endpointPair: windows.networking.EndpointPair?, protectionLevel: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStreamSocket_12(ptr, endpointPair?.ptr, protectionLevel, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun connectAsync(remoteHostName: windows.networking.HostName?, remoteServiceName: String, protectionLevel: Int): Unit {
        val operation = memScoped {
            val h1 = hstringOf(remoteServiceName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStreamSocket_13(ptr, remoteHostName?.ptr, h1, protectionLevel, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun upgradeToSslAsync(protectionLevel: Int, validationHostName: windows.networking.HostName?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStreamSocket_14(ptr, protectionLevel, validationHostName?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_16285(query(this@StreamSocket.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    suspend fun connectAsync(remoteHostName: windows.networking.HostName?, remoteServiceName: String, protectionLevel: Int, adapter: windows.networking.connectivity.NetworkAdapter?): Unit {
        val operation = memScoped {
            val h1 = hstringOf(remoteServiceName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStreamSocket2_6(query(this@StreamSocket.ptr, guidOf(0x29d0e575u, 0xf314u, 0x4d09u, 0xadf00fbd967fbd9fuL)), remoteHostName?.ptr, h1, protectionLevel, adapter?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun cancelIOAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStreamSocket3_6(query(this@StreamSocket.ptr, guidOf(0x3f430b00u, 0x9d28u, 0x4854u, 0xbac32301941ec223uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun transferOwnership(socketId: String): Unit = memScoped {
        val h0 = hstringOf(socketId)
        checkHresult(abiIStreamSocket3_9(query(this@StreamSocket.ptr, guidOf(0x3f430b00u, 0x9d28u, 0x4854u, 0xbac32301941ec223uL)), h0))
        Unit
    }
    fun transferOwnership(socketId: String, data: windows.networking.sockets.SocketActivityContext?): Unit = memScoped {
        val h0 = hstringOf(socketId)
        checkHresult(abiIStreamSocket3_10(query(this@StreamSocket.ptr, guidOf(0x3f430b00u, 0x9d28u, 0x4854u, 0xbac32301941ec223uL)), h0, data?.ptr))
        Unit
    }
    fun transferOwnership(socketId: String, data: windows.networking.sockets.SocketActivityContext?, keepAliveTime: windows.foundation.TimeSpan): Unit = memScoped {
        val h0 = hstringOf(socketId)
        val s2 = allocArray<LongVar>(1)
        keepAliveTime.write(s2)
        checkHresult(abiIStreamSocket3_11(query(this@StreamSocket.ptr, guidOf(0x3f430b00u, 0x9d28u, 0x4854u, 0xbac32301941ec223uL)), h0, data?.ptr, byValue(s2, 8L)))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69a22cf3u, 0xfc7bu, 0x4857u, 0xaf38f6e7de6a5b49uL)
        suspend fun getEndpointPairsAsync(remoteHostName: windows.networking.HostName?, remoteServiceName: String): windows.networking.sockets.IVectorView_EndpointPair? {
            val operation = memScoped {
                val h1 = hstringOf(remoteServiceName)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIStreamSocketStatics_6(factory("Windows.Networking.Sockets.StreamSocket", guidOf(0xa420bc4au, 0x6e2eu, 0x4af5u, 0xb556355ae0cd4f29uL)), remoteHostName?.ptr, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x20d6faabu, 0x3b8eu, 0x5a1fu, 0x8397b01cb219a18duL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.networking.sockets.IVectorView_EndpointPair(it) }
                }
            }
        }
    
        suspend fun getEndpointPairsAsync(remoteHostName: windows.networking.HostName?, remoteServiceName: String, sortOptions: UInt): windows.networking.sockets.IVectorView_EndpointPair? {
            val operation = memScoped {
                val h1 = hstringOf(remoteServiceName)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIStreamSocketStatics_7(factory("Windows.Networking.Sockets.StreamSocket", guidOf(0xa420bc4au, 0x6e2eu, 0x4af5u, 0xb556355ae0cd4f29uL)), remoteHostName?.ptr, h1, sortOptions, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x20d6faabu, 0x3b8eu, 0x5a1fu, 0x8397b01cb219a18duL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.networking.sockets.IVectorView_EndpointPair(it) }
                }
            }
        }
    
    }
}

private fun abiIStreamSocketControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocketControl_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStreamSocketControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocketControl_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStreamSocketControl_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocketControl_11(self: COpaquePointer?, a0: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStreamSocketControl_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocketControl_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIStreamSocketControl_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocketControl_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStreamSocketControl2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocketControl3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocketControl3_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStreamSocketControl3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocketControl3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocketControl4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocketControl4_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class StreamSocketControl(ptr: COpaquePointer) : Inspectable(ptr) {
    var noDelay: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStreamSocketControl_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIStreamSocketControl_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var keepAlive: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStreamSocketControl_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIStreamSocketControl_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    var outboundBufferSizeInBytes: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIStreamSocketControl_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIStreamSocketControl_11(ptr, value))
        }
    var qualityOfService: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStreamSocketControl_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIStreamSocketControl_13(ptr, value))
        }
    var outboundUnicastHopLimit: UByte
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStreamSocketControl_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIStreamSocketControl_15(ptr, value))
        }
    val ignorableServerCertificateErrors: windows.networking.sockets.IVector_ChainValidationResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStreamSocketControl2_6(query(this@StreamSocketControl.ptr, guidOf(0xc2d09a56u, 0x60fu, 0x44c1u, 0xb8e21fbf60bd62c5uL)), out.ptr))
        out.value?.let { windows.networking.sockets.IVector_ChainValidationResult(it) }
    }
    var serializeConnectionAttempts: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStreamSocketControl3_6(query(this@StreamSocketControl.ptr, guidOf(0xc56a444cu, 0x4e74u, 0x403eu, 0x894cb31cae5c7342uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIStreamSocketControl3_7(query(this@StreamSocketControl.ptr, guidOf(0xc56a444cu, 0x4e74u, 0x403eu, 0x894cb31cae5c7342uL)), (if (value) 1 else 0).toUByte()))
        }
    var clientCertificate: windows.security.cryptography.certificates.Certificate?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStreamSocketControl3_8(query(this@StreamSocketControl.ptr, guidOf(0xc56a444cu, 0x4e74u, 0x403eu, 0x894cb31cae5c7342uL)), out.ptr))
        out.value?.let { windows.security.cryptography.certificates.Certificate(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIStreamSocketControl3_9(query(this@StreamSocketControl.ptr, guidOf(0xc56a444cu, 0x4e74u, 0x403eu, 0x894cb31cae5c7342uL)), value?.ptr))
        }
    var minProtectionLevel: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStreamSocketControl4_6(query(this@StreamSocketControl.ptr, guidOf(0x964e2b3du, 0xec27u, 0x4888u, 0xb3cec74b418423aduL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIStreamSocketControl4_7(query(this@StreamSocketControl.ptr, guidOf(0x964e2b3du, 0xec27u, 0x4888u, 0xb3cec74b418423aduL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfe25adf1u, 0x92abu, 0x4af3u, 0x99920f4c85e36cc4uL)
    }
}

private fun abiIStreamSocketInformation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocketInformation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocketInformation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocketInformation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocketInformation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocketInformation_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocketInformation_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocketInformation_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocketInformation_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocketInformation_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocketInformation2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocketInformation2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocketInformation2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocketInformation2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StreamSocketInformation(ptr: COpaquePointer) : Inspectable(ptr) {
    val localAddress: windows.networking.HostName? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStreamSocketInformation_6(ptr, out.ptr))
        out.value?.let { windows.networking.HostName(it) }
    }
    val localPort: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStreamSocketInformation_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val remoteHostName: windows.networking.HostName? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStreamSocketInformation_8(ptr, out.ptr))
        out.value?.let { windows.networking.HostName(it) }
    }
    val remoteAddress: windows.networking.HostName? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStreamSocketInformation_9(ptr, out.ptr))
        out.value?.let { windows.networking.HostName(it) }
    }
    val remoteServiceName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStreamSocketInformation_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val remotePort: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStreamSocketInformation_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val roundTripTimeStatistics: windows.networking.sockets.RoundTripTimeStatistics get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIStreamSocketInformation_12(ptr, out))
        windows.networking.sockets.RoundTripTimeStatistics.read(out)
    }
    val bandwidthStatistics: windows.networking.sockets.BandwidthStatistics get() = memScoped {
        val out = allocArray<LongVar>(5)
        checkHresult(abiIStreamSocketInformation_13(ptr, out))
        windows.networking.sockets.BandwidthStatistics.read(out)
    }
    val protectionLevel: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStreamSocketInformation_14(ptr, out.ptr))
        out.value
    }
    val sessionKey: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStreamSocketInformation_15(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val serverCertificateErrorSeverity: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStreamSocketInformation2_6(query(this@StreamSocketInformation.ptr, guidOf(0x12c28452u, 0x4bdcu, 0x4ee4u, 0x976acf130e9d92e3uL)), out.ptr))
        out.value
    }
    val serverCertificateErrors: windows.networking.sockets.IVectorView_ChainValidationResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStreamSocketInformation2_7(query(this@StreamSocketInformation.ptr, guidOf(0x12c28452u, 0x4bdcu, 0x4ee4u, 0x976acf130e9d92e3uL)), out.ptr))
        out.value?.let { windows.networking.sockets.IVectorView_ChainValidationResult(it) }
    }
    val serverCertificate: windows.security.cryptography.certificates.Certificate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStreamSocketInformation2_8(query(this@StreamSocketInformation.ptr, guidOf(0x12c28452u, 0x4bdcu, 0x4ee4u, 0x976acf130e9d92e3uL)), out.ptr))
        out.value?.let { windows.security.cryptography.certificates.Certificate(it) }
    }
    val serverIntermediateCertificates: windows.networking.sockets.IVectorView_Certificate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStreamSocketInformation2_9(query(this@StreamSocketInformation.ptr, guidOf(0x12c28452u, 0x4bdcu, 0x4ee4u, 0x976acf130e9d92e3uL)), out.ptr))
        out.value?.let { windows.networking.sockets.IVectorView_Certificate(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b80ae30u, 0x5e68u, 0x4205u, 0x88f0dc85d2e25deduL)
    }
}

private fun abiIStreamSocketListener_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocketListener_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocketListener_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStreamSocketListener_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIStreamSocketListener2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIStreamSocketListener2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIStreamSocketListener3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocketListener3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocketListener3_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class StreamSocketListener(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.Sockets.StreamSocketListener"))
    val control: windows.networking.sockets.StreamSocketListenerControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStreamSocketListener_6(ptr, out.ptr))
        out.value?.let { windows.networking.sockets.StreamSocketListenerControl(it) }
    }
    val information: windows.networking.sockets.StreamSocketListenerInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStreamSocketListener_7(ptr, out.ptr))
        out.value?.let { windows.networking.sockets.StreamSocketListenerInformation(it) }
    }
    suspend fun bindServiceNameAsync(localServiceName: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(localServiceName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStreamSocketListener_8(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun bindEndpointAsync(localHostName: windows.networking.HostName?, localServiceName: String): Unit {
        val operation = memScoped {
            val h1 = hstringOf(localServiceName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStreamSocketListener_9(ptr, localHostName?.ptr, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun onConnectionReceived(handler: (windows.networking.sockets.StreamSocketListener?, windows.networking.sockets.StreamSocketListenerConnectionReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x33d00d41u, 0xc94fu, 0x5a61u, 0x9ab7280dcefa0b08uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.sockets.StreamSocketListener(it) }
            val p1 = lent(a1) { windows.networking.sockets.StreamSocketListenerConnectionReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_16285(query(this@StreamSocketListener.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    suspend fun bindServiceNameAsync(localServiceName: String, protectionLevel: Int): Unit {
        val operation = memScoped {
            val h0 = hstringOf(localServiceName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStreamSocketListener2_6(query(this@StreamSocketListener.ptr, guidOf(0x658dc13eu, 0xbb3eu, 0x4458u, 0xb232ed1088694b98uL)), h0, protectionLevel, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun bindServiceNameAsync(localServiceName: String, protectionLevel: Int, adapter: windows.networking.connectivity.NetworkAdapter?): Unit {
        val operation = memScoped {
            val h0 = hstringOf(localServiceName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStreamSocketListener2_7(query(this@StreamSocketListener.ptr, guidOf(0x658dc13eu, 0xbb3eu, 0x4458u, 0xb232ed1088694b98uL)), h0, protectionLevel, adapter?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun cancelIOAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStreamSocketListener3_6(query(this@StreamSocketListener.ptr, guidOf(0x4798201cu, 0xbdf8u, 0x4919u, 0x854228d450e74507uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun transferOwnership(socketId: String): Unit = memScoped {
        val h0 = hstringOf(socketId)
        checkHresult(abiIStreamSocketListener3_9(query(this@StreamSocketListener.ptr, guidOf(0x4798201cu, 0xbdf8u, 0x4919u, 0x854228d450e74507uL)), h0))
        Unit
    }
    fun transferOwnership(socketId: String, data: windows.networking.sockets.SocketActivityContext?): Unit = memScoped {
        val h0 = hstringOf(socketId)
        checkHresult(abiIStreamSocketListener3_10(query(this@StreamSocketListener.ptr, guidOf(0x4798201cu, 0xbdf8u, 0x4919u, 0x854228d450e74507uL)), h0, data?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xff513437u, 0xdf9fu, 0x4df0u, 0xbf820ec5d7b35aaeuL)
    }
}

private fun abiIStreamSocketListenerConnectionReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StreamSocketListenerConnectionReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val socket: windows.networking.sockets.StreamSocket? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStreamSocketListenerConnectionReceivedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.networking.sockets.StreamSocket(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc472ea9u, 0x373fu, 0x447bu, 0x85b1ddd4548803bauL)
    }
}

private fun abiIStreamSocketListenerControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocketListenerControl_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIStreamSocketListenerControl2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocketListenerControl2_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStreamSocketListenerControl2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocketListenerControl2_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStreamSocketListenerControl2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocketListenerControl2_11(self: COpaquePointer?, a0: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStreamSocketListenerControl2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamSocketListenerControl2_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class StreamSocketListenerControl(ptr: COpaquePointer) : Inspectable(ptr) {
    var qualityOfService: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStreamSocketListenerControl_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIStreamSocketListenerControl_7(ptr, value))
        }
    var noDelay: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStreamSocketListenerControl2_6(query(this@StreamSocketListenerControl.ptr, guidOf(0x948bb665u, 0x2c3eu, 0x404bu, 0xb8b08eb249a2b0a1uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIStreamSocketListenerControl2_7(query(this@StreamSocketListenerControl.ptr, guidOf(0x948bb665u, 0x2c3eu, 0x404bu, 0xb8b08eb249a2b0a1uL)), (if (value) 1 else 0).toUByte()))
        }
    var keepAlive: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStreamSocketListenerControl2_8(query(this@StreamSocketListenerControl.ptr, guidOf(0x948bb665u, 0x2c3eu, 0x404bu, 0xb8b08eb249a2b0a1uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIStreamSocketListenerControl2_9(query(this@StreamSocketListenerControl.ptr, guidOf(0x948bb665u, 0x2c3eu, 0x404bu, 0xb8b08eb249a2b0a1uL)), (if (value) 1 else 0).toUByte()))
        }
    var outboundBufferSizeInBytes: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIStreamSocketListenerControl2_10(query(this@StreamSocketListenerControl.ptr, guidOf(0x948bb665u, 0x2c3eu, 0x404bu, 0xb8b08eb249a2b0a1uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIStreamSocketListenerControl2_11(query(this@StreamSocketListenerControl.ptr, guidOf(0x948bb665u, 0x2c3eu, 0x404bu, 0xb8b08eb249a2b0a1uL)), value))
        }
    var outboundUnicastHopLimit: UByte
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStreamSocketListenerControl2_12(query(this@StreamSocketListenerControl.ptr, guidOf(0x948bb665u, 0x2c3eu, 0x404bu, 0xb8b08eb249a2b0a1uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIStreamSocketListenerControl2_13(query(this@StreamSocketListenerControl.ptr, guidOf(0x948bb665u, 0x2c3eu, 0x404bu, 0xb8b08eb249a2b0a1uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20d8c576u, 0x8d8au, 0x4dbau, 0x9722a16c4d984980uL)
    }
}

private fun abiIStreamSocketListenerInformation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StreamSocketListenerInformation(ptr: COpaquePointer) : Inspectable(ptr) {
    val localPort: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStreamSocketListenerInformation_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe62ba82fu, 0xa63au, 0x430bu, 0xbf6229e93e5633b4uL)
    }
}

private fun abiIStreamWebSocket_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamWebSocket_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamWebSocket_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StreamWebSocket(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.Sockets.StreamWebSocket"))
    val control: windows.networking.sockets.StreamWebSocketControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStreamWebSocket_6(ptr, out.ptr))
        out.value?.let { windows.networking.sockets.StreamWebSocketControl(it) }
    }
    val information: windows.networking.sockets.StreamWebSocketInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStreamWebSocket_7(ptr, out.ptr))
        out.value?.let { windows.networking.sockets.StreamWebSocketInformation(it) }
    }
    val inputStream: windows.storage.streams.IInputStream? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStreamWebSocket_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IInputStream(it) }
    }
    val outputStream: windows.storage.streams.IOutputStream? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocket_6(query(this@StreamWebSocket.ptr, guidOf(0xf877396fu, 0x99b1u, 0x4e18u, 0xbc08850c9adf156euL)), out.ptr))
        out.value?.let { windows.storage.streams.IOutputStream(it) }
    }
    suspend fun connectAsync(uri: windows.foundation.Uri?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWebSocket_7(query(this@StreamWebSocket.ptr, guidOf(0xf877396fu, 0x99b1u, 0x4e18u, 0xbc08850c9adf156euL)), uri?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun setRequestHeader(headerName: String, headerValue: String): Unit = memScoped {
        val h0 = hstringOf(headerName)
        val h1 = hstringOf(headerValue)
        checkHresult(abiIWebSocket_8(query(this@StreamWebSocket.ptr, guidOf(0xf877396fu, 0x99b1u, 0x4e18u, 0xbc08850c9adf156euL)), h0, h1))
        Unit
    }
    fun onClosed(handler: (windows.networking.sockets.IWebSocket?, windows.networking.sockets.WebSocketClosedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@StreamWebSocket.ptr, guidOf(0xf877396fu, 0x99b1u, 0x4e18u, 0xbc08850c9adf156euL)), 9, 10, delegate2(guidOf(0x3cf8f90u, 0x1669u, 0x5f4du, 0x94042b784678e6dduL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.sockets.IWebSocket(it) }
            val p1 = lent(a1) { windows.networking.sockets.WebSocketClosedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(code: UShort, reason: String): Unit = memScoped {
        val h1 = hstringOf(reason)
        checkHresult(abiIWebSocket_11(query(this@StreamWebSocket.ptr, guidOf(0xf877396fu, 0x99b1u, 0x4e18u, 0xbc08850c9adf156euL)), code, h1))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_16285(query(this@StreamWebSocket.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    fun onServerCustomValidationRequested(handler: (windows.networking.sockets.StreamWebSocket?, windows.networking.sockets.WebSocketServerCustomValidationRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@StreamWebSocket.ptr, guidOf(0xaa4d08cbu, 0x93f5u, 0x4678u, 0x823657cce5417ed5uL)), 6, 7, delegate2(guidOf(0x18b143d3u, 0x897eu, 0x595eu, 0xacc1ef35614b4cecuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.sockets.StreamWebSocket(it) }
            val p1 = lent(a1) { windows.networking.sockets.WebSocketServerCustomValidationRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbd4a49d8u, 0xb289u, 0x45bbu, 0x97ebc7525205a843uL)
    }
}

private fun abiIStreamWebSocketControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamWebSocketControl_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStreamWebSocketControl2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamWebSocketControl2_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIStreamWebSocketControl2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamWebSocketControl2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamWebSocketControl2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StreamWebSocketControl(ptr: COpaquePointer) : Inspectable(ptr) {
    var noDelay: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStreamWebSocketControl_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIStreamWebSocketControl_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var outboundBufferSizeInBytes: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIWebSocketControl_6(query(this@StreamWebSocketControl.ptr, guidOf(0x2ec4bdc3u, 0xd9a5u, 0x455au, 0x9811de24d45337e9uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIWebSocketControl_7(query(this@StreamWebSocketControl.ptr, guidOf(0x2ec4bdc3u, 0xd9a5u, 0x455au, 0x9811de24d45337e9uL)), value))
        }
    var serverCredential: windows.security.credentials.PasswordCredential?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocketControl_8(query(this@StreamWebSocketControl.ptr, guidOf(0x2ec4bdc3u, 0xd9a5u, 0x455au, 0x9811de24d45337e9uL)), out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIWebSocketControl_9(query(this@StreamWebSocketControl.ptr, guidOf(0x2ec4bdc3u, 0xd9a5u, 0x455au, 0x9811de24d45337e9uL)), value?.ptr))
        }
    var proxyCredential: windows.security.credentials.PasswordCredential?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocketControl_10(query(this@StreamWebSocketControl.ptr, guidOf(0x2ec4bdc3u, 0xd9a5u, 0x455au, 0x9811de24d45337e9uL)), out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIWebSocketControl_11(query(this@StreamWebSocketControl.ptr, guidOf(0x2ec4bdc3u, 0xd9a5u, 0x455au, 0x9811de24d45337e9uL)), value?.ptr))
        }
    val supportedProtocols: windows.networking.sockets.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocketControl_12(query(this@StreamWebSocketControl.ptr, guidOf(0x2ec4bdc3u, 0xd9a5u, 0x455au, 0x9811de24d45337e9uL)), out.ptr))
        out.value?.let { windows.networking.sockets.IVector_String(it) }
    }
    val ignorableServerCertificateErrors: windows.networking.sockets.IVector_ChainValidationResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocketControl2_6(query(this@StreamWebSocketControl.ptr, guidOf(0x79c3be03u, 0xf2cau, 0x461eu, 0xaf4e9665bc2d0620uL)), out.ptr))
        out.value?.let { windows.networking.sockets.IVector_ChainValidationResult(it) }
    }
    var desiredUnsolicitedPongInterval: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIStreamWebSocketControl2_6(query(this@StreamWebSocketControl.ptr, guidOf(0x215d9f7eu, 0xfa58u, 0x40dau, 0x9f11a48dafe95037uL)), out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIStreamWebSocketControl2_7(query(this@StreamWebSocketControl.ptr, guidOf(0x215d9f7eu, 0xfa58u, 0x40dau, 0x9f11a48dafe95037uL)), byValue(s0, 8L)))
        }
    val actualUnsolicitedPongInterval: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIStreamWebSocketControl2_8(query(this@StreamWebSocketControl.ptr, guidOf(0x215d9f7eu, 0xfa58u, 0x40dau, 0x9f11a48dafe95037uL)), out))
        windows.foundation.TimeSpan.read(out)
    }
    var clientCertificate: windows.security.cryptography.certificates.Certificate?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStreamWebSocketControl2_9(query(this@StreamWebSocketControl.ptr, guidOf(0x215d9f7eu, 0xfa58u, 0x40dau, 0x9f11a48dafe95037uL)), out.ptr))
        out.value?.let { windows.security.cryptography.certificates.Certificate(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIStreamWebSocketControl2_10(query(this@StreamWebSocketControl.ptr, guidOf(0x215d9f7eu, 0xfa58u, 0x40dau, 0x9f11a48dafe95037uL)), value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb4f478b1u, 0xa45au, 0x48dbu, 0x953a645b7d964c07uL)
    }
}

class StreamWebSocketInformation(ptr: COpaquePointer) : Inspectable(ptr) {
    val localAddress: windows.networking.HostName? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocketInformation_6(ptr, out.ptr))
        out.value?.let { windows.networking.HostName(it) }
    }
    val bandwidthStatistics: windows.networking.sockets.BandwidthStatistics get() = memScoped {
        val out = allocArray<LongVar>(5)
        checkHresult(abiIWebSocketInformation_7(ptr, out))
        windows.networking.sockets.BandwidthStatistics.read(out)
    }
    val protocol: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocketInformation_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val serverCertificate: windows.security.cryptography.certificates.Certificate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocketInformation2_6(query(this@StreamWebSocketInformation.ptr, guidOf(0xce1d39ceu, 0xa1b7u, 0x4d43u, 0x82698d5b981bd47auL)), out.ptr))
        out.value?.let { windows.security.cryptography.certificates.Certificate(it) }
    }
    val serverCertificateErrorSeverity: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWebSocketInformation2_7(query(this@StreamWebSocketInformation.ptr, guidOf(0xce1d39ceu, 0xa1b7u, 0x4d43u, 0x82698d5b981bd47auL)), out.ptr))
        out.value
    }
    val serverCertificateErrors: windows.networking.sockets.IVectorView_ChainValidationResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocketInformation2_8(query(this@StreamWebSocketInformation.ptr, guidOf(0xce1d39ceu, 0xa1b7u, 0x4d43u, 0x82698d5b981bd47auL)), out.ptr))
        out.value?.let { windows.networking.sockets.IVectorView_ChainValidationResult(it) }
    }
    val serverIntermediateCertificates: windows.networking.sockets.IVectorView_Certificate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocketInformation2_9(query(this@StreamWebSocketInformation.ptr, guidOf(0xce1d39ceu, 0xa1b7u, 0x4d43u, 0x82698d5b981bd47auL)), out.ptr))
        out.value?.let { windows.networking.sockets.IVectorView_Certificate(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e01e316u, 0xc92au, 0x47a5u, 0xb25f07847639d181uL)
    }
}

private fun abiIWebSocketClosedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebSocketClosedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebSocketClosedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val code: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIWebSocketClosedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val reason: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocketClosedEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xceb78d07u, 0xd0a8u, 0x4703u, 0xa091c8c2c0915bc3uL)
    }
}

private fun abiIWebSocketErrorStatics_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class WebSocketError(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun getStatus(hresult: Int): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIWebSocketErrorStatics_6(factory("Windows.Networking.Sockets.WebSocketError", guidOf(0x27cdf35bu, 0x1f61u, 0x4709u, 0x8e0261283ada4e9duL)), hresult, out.ptr))
            out.value
        }
    
    }
}

private fun abiIBackgroundTask_6_16493(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebSocketKeepAlive(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.Sockets.WebSocketKeepAlive"))
    fun run(taskInstance: Inspectable?): Unit = memScoped {
        val q0 = taskInstance?.let { query(it.ptr, guidOf(0x865bda7au, 0x21d8u, 0x4573u, 0x8f32928a1b0641f6uL)) }
        checkHresult(abiIBackgroundTask_6_16493(ptr, q0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d13d534u, 0xfd12u, 0x43ceu, 0x8c22ea1ff13c06dfuL)
    }
}

private fun abiIWebSocketServerCustomValidationRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebSocketServerCustomValidationRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebSocketServerCustomValidationRequestedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebSocketServerCustomValidationRequestedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebSocketServerCustomValidationRequestedEventArgs_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWebSocketServerCustomValidationRequestedEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebSocketServerCustomValidationRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val serverCertificate: windows.security.cryptography.certificates.Certificate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocketServerCustomValidationRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.Certificate(it) }
    }
    val serverCertificateErrorSeverity: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWebSocketServerCustomValidationRequestedEventArgs_7(ptr, out.ptr))
        out.value
    }
    val serverCertificateErrors: windows.networking.sockets.IVectorView_ChainValidationResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocketServerCustomValidationRequestedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.networking.sockets.IVectorView_ChainValidationResult(it) }
    }
    val serverIntermediateCertificates: windows.networking.sockets.IVectorView_Certificate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocketServerCustomValidationRequestedEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.networking.sockets.IVectorView_Certificate(it) }
    }
    fun reject(): Unit = memScoped {
        checkHresult(abiIWebSocketServerCustomValidationRequestedEventArgs_10(ptr))
        Unit
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebSocketServerCustomValidationRequestedEventArgs_11(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xffeffe48u, 0x22au, 0x4ab7u, 0x8b36e10af4640e6buL)
    }
}

