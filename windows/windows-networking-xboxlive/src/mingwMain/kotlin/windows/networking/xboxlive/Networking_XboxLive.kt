@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.networking.xboxlive

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIXboxLiveDeviceAddress_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveDeviceAddress_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveDeviceAddress_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXboxLiveDeviceAddress_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveDeviceAddress_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveDeviceAddress_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveDeviceAddressStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXboxLiveDeviceAddressStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXboxLiveDeviceAddressStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveDeviceAddressStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class XboxLiveDeviceAddress(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onSnapshotChanged(handler: (windows.networking.xboxlive.XboxLiveDeviceAddress?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x7fa76199u, 0xd1b8u, 0x5494u, 0xa0427002a416adc3uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.xboxlive.XboxLiveDeviceAddress(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun getSnapshotAsBase64(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXboxLiveDeviceAddress_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getSnapshotAsBuffer(): windows.storage.streams.IBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXboxLiveDeviceAddress_9(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    fun compare(otherDeviceAddress: windows.networking.xboxlive.XboxLiveDeviceAddress?): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIXboxLiveDeviceAddress_11(ptr, otherDeviceAddress?.ptr, out.ptr))
        out.value
    }
    val isValid: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIXboxLiveDeviceAddress_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isLocal: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIXboxLiveDeviceAddress_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val networkAccessKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIXboxLiveDeviceAddress_14(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf5bbd279u, 0x3c86u, 0x4b57u, 0xa31ab9462408fd01uL)
        fun createFromSnapshotBase64(base64: String): windows.networking.xboxlive.XboxLiveDeviceAddress? = memScoped {
            val h0 = hstringOf(base64)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIXboxLiveDeviceAddressStatics_6(factory("Windows.Networking.XboxLive.XboxLiveDeviceAddress", guidOf(0x5954a819u, 0x4a79u, 0x4931u, 0x827c7f503e963263uL)), h0, out.ptr))
            out.value?.let { windows.networking.xboxlive.XboxLiveDeviceAddress(it) }
        }
    
        fun createFromSnapshotBuffer(buffer: Inspectable?): windows.networking.xboxlive.XboxLiveDeviceAddress? = memScoped {
            val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIXboxLiveDeviceAddressStatics_7(factory("Windows.Networking.XboxLive.XboxLiveDeviceAddress", guidOf(0x5954a819u, 0x4a79u, 0x4931u, 0x827c7f503e963263uL)), q0, out.ptr))
            out.value?.let { windows.networking.xboxlive.XboxLiveDeviceAddress(it) }
        }
    
        fun getLocal(): windows.networking.xboxlive.XboxLiveDeviceAddress? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIXboxLiveDeviceAddressStatics_9(factory("Windows.Networking.XboxLive.XboxLiveDeviceAddress", guidOf(0x5954a819u, 0x4a79u, 0x4931u, 0x827c7f503e963263uL)), out.ptr))
            out.value?.let { windows.networking.xboxlive.XboxLiveDeviceAddress(it) }
        }
    
        val maxSnapshotBytesSize: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIXboxLiveDeviceAddressStatics_10(factory("Windows.Networking.XboxLive.XboxLiveDeviceAddress", guidOf(0x5954a819u, 0x4a79u, 0x4931u, 0x827c7f503e963263uL)), out.ptr))
            out.value
        }
    
    }
}

private fun abiIXboxLiveEndpointPair_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveEndpointPair_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveEndpointPair_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveEndpointPair_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveEndpointPair_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveEndpointPair_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveEndpointPair_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveEndpointPair_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveEndpointPairStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

class XboxLiveEndpointPair(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onStateChanged(handler: (windows.networking.xboxlive.XboxLiveEndpointPair?, windows.networking.xboxlive.XboxLiveEndpointPairStateChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x51037260u, 0x4609u, 0x58c1u, 0xadb30618b89b9975uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.xboxlive.XboxLiveEndpointPair(it) }
            val p1 = lent(a1) { windows.networking.xboxlive.XboxLiveEndpointPairStateChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun deleteAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIXboxLiveEndpointPair_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIXboxLiveEndpointPair_11(ptr, out.ptr))
        out.value
    }
    val template: windows.networking.xboxlive.XboxLiveEndpointPairTemplate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXboxLiveEndpointPair_12(ptr, out.ptr))
        out.value?.let { windows.networking.xboxlive.XboxLiveEndpointPairTemplate(it) }
    }
    val remoteDeviceAddress: windows.networking.xboxlive.XboxLiveDeviceAddress? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXboxLiveEndpointPair_13(ptr, out.ptr))
        out.value?.let { windows.networking.xboxlive.XboxLiveDeviceAddress(it) }
    }
    val remoteHostName: windows.networking.HostName? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXboxLiveEndpointPair_14(ptr, out.ptr))
        out.value?.let { windows.networking.HostName(it) }
    }
    val remotePort: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXboxLiveEndpointPair_15(ptr, out.ptr))
        takeHstring(out.value)
    }
    val localHostName: windows.networking.HostName? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXboxLiveEndpointPair_16(ptr, out.ptr))
        out.value?.let { windows.networking.HostName(it) }
    }
    val localPort: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXboxLiveEndpointPair_17(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e9a839bu, 0x813eu, 0x44e0u, 0xb87fc87a093475e4uL)
        fun findEndpointPairByHostNamesAndPorts(localHostName: windows.networking.HostName?, localPort: String, remoteHostName: windows.networking.HostName?, remotePort: String): windows.networking.xboxlive.XboxLiveEndpointPair? = memScoped {
            val h1 = hstringOf(localPort)
            val h3 = hstringOf(remotePort)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIXboxLiveEndpointPairStatics_7(factory("Windows.Networking.XboxLive.XboxLiveEndpointPair", guidOf(0x64316b30u, 0x217au, 0x4243u, 0x8ee16729281d27dbuL)), localHostName?.ptr, h1, remoteHostName?.ptr, h3, out.ptr))
            out.value?.let { windows.networking.xboxlive.XboxLiveEndpointPair(it) }
        }
    
    }
}

object XboxLiveEndpointPairCreationBehaviors {
    const val None: Int = 0
    const val ReevaluatePath: Int = 1
}

private fun abiIXboxLiveEndpointPairCreationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveEndpointPairCreationResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveEndpointPairCreationResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveEndpointPairCreationResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class XboxLiveEndpointPairCreationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceAddress: windows.networking.xboxlive.XboxLiveDeviceAddress? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXboxLiveEndpointPairCreationResult_6(ptr, out.ptr))
        out.value?.let { windows.networking.xboxlive.XboxLiveDeviceAddress(it) }
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIXboxLiveEndpointPairCreationResult_7(ptr, out.ptr))
        out.value
    }
    val isExistingPathEvaluation: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIXboxLiveEndpointPairCreationResult_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val endpointPair: windows.networking.xboxlive.XboxLiveEndpointPair? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXboxLiveEndpointPairCreationResult_9(ptr, out.ptr))
        out.value?.let { windows.networking.xboxlive.XboxLiveEndpointPair(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd9a8bb95u, 0x2aabu, 0x4d1eu, 0x979433ecc0dcf0feuL)
    }
}

object XboxLiveEndpointPairCreationStatus {
    const val Succeeded: Int = 0
    const val NoLocalNetworks: Int = 1
    const val NoCompatibleNetworkPaths: Int = 2
    const val LocalSystemNotAuthorized: Int = 3
    const val Canceled: Int = 4
    const val TimedOut: Int = 5
    const val RemoteSystemNotAuthorized: Int = 6
    const val RefusedDueToConfiguration: Int = 7
    const val UnexpectedInternalError: Int = 8
}

object XboxLiveEndpointPairState {
    const val Invalid: Int = 0
    const val CreatingOutbound: Int = 1
    const val CreatingInbound: Int = 2
    const val Ready: Int = 3
    const val DeletingLocally: Int = 4
    const val RemoteEndpointTerminating: Int = 5
    const val Deleted: Int = 6
}

private fun abiIXboxLiveEndpointPairStateChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveEndpointPairStateChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class XboxLiveEndpointPairStateChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val oldState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIXboxLiveEndpointPairStateChangedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val newState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIXboxLiveEndpointPairStateChangedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x592e3b55u, 0xde08u, 0x44e7u, 0xac3bb9b9a169583auL)
    }
}

val IID_IAsyncOperation_XboxLiveEndpointPairCreationResult: CValue<GUID> get() = guidOf(0xa4b9d41eu, 0x4b2cu, 0x5bf9u, 0xa19ded395b23823cuL)

private fun abiIXboxLiveEndpointPairTemplate_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXboxLiveEndpointPairTemplate_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIXboxLiveEndpointPairTemplate_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIXboxLiveEndpointPairTemplate_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4))

private fun abiIXboxLiveEndpointPairTemplate_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveEndpointPairTemplate_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveEndpointPairTemplate_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveEndpointPairTemplate_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveEndpointPairTemplate_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveEndpointPairTemplate_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_XboxLiveEndpointPair: CValue<GUID> get() = guidOf(0xc88caa17u, 0xae4au, 0x5e4cu, 0x8435d6db6b120464uL)

private fun abiIVectorView_1_6_16766(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_16767(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_XboxLiveEndpointPair(ptr: COpaquePointer) : ComVector<windows.networking.xboxlive.XboxLiveEndpointPair?>(ptr) {
    override operator fun get(index: UInt): windows.networking.xboxlive.XboxLiveEndpointPair? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_16766(ptr, index, out.ptr))
        out.value?.let { windows.networking.xboxlive.XboxLiveEndpointPair(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_16767(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc88caa17u, 0xae4au, 0x5e4cu, 0x8435d6db6b120464uL)
    }
}

private fun abiIXboxLiveEndpointPairTemplate_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveEndpointPairTemplateStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVectorView_XboxLiveEndpointPairTemplate: CValue<GUID> get() = guidOf(0x1128b50bu, 0x3ac4u, 0x543eu, 0x9d7ed796c6226669uL)

class IVectorView_XboxLiveEndpointPairTemplate(ptr: COpaquePointer) : ComVector<windows.networking.xboxlive.XboxLiveEndpointPairTemplate?>(ptr) {
    override operator fun get(index: UInt): windows.networking.xboxlive.XboxLiveEndpointPairTemplate? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_16766(ptr, index, out.ptr))
        out.value?.let { windows.networking.xboxlive.XboxLiveEndpointPairTemplate(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_16767(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1128b50bu, 0x3ac4u, 0x543eu, 0x9d7ed796c6226669uL)
    }
}

private fun abiIXboxLiveEndpointPairTemplateStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class XboxLiveEndpointPairTemplate(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onInboundEndpointPairCreated(handler: (windows.networking.xboxlive.XboxLiveEndpointPairTemplate?, windows.networking.xboxlive.XboxLiveInboundEndpointPairCreatedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x2aef5136u, 0x6e7au, 0x51f8u, 0x8853cc0ce466fef9uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.xboxlive.XboxLiveEndpointPairTemplate(it) }
            val p1 = lent(a1) { windows.networking.xboxlive.XboxLiveInboundEndpointPairCreatedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun createEndpointPairAsync(deviceAddress: windows.networking.xboxlive.XboxLiveDeviceAddress?): windows.networking.xboxlive.XboxLiveEndpointPairCreationResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIXboxLiveEndpointPairTemplate_8(ptr, deviceAddress?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xad57fa1du, 0xdb1bu, 0x5df5u, 0x9694f71b9bd5625buL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.xboxlive.XboxLiveEndpointPairCreationResult(it) }
            }
        }
    }
    suspend fun createEndpointPairAsync(deviceAddress: windows.networking.xboxlive.XboxLiveDeviceAddress?, behaviors: UInt): windows.networking.xboxlive.XboxLiveEndpointPairCreationResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIXboxLiveEndpointPairTemplate_9(ptr, deviceAddress?.ptr, behaviors, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xad57fa1du, 0xdb1bu, 0x5df5u, 0x9694f71b9bd5625buL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.xboxlive.XboxLiveEndpointPairCreationResult(it) }
            }
        }
    }
    suspend fun createEndpointPairForPortsAsync(deviceAddress: windows.networking.xboxlive.XboxLiveDeviceAddress?, initiatorPort: String, acceptorPort: String): windows.networking.xboxlive.XboxLiveEndpointPairCreationResult? {
        val operation = memScoped {
            val h1 = hstringOf(initiatorPort)
            val h2 = hstringOf(acceptorPort)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIXboxLiveEndpointPairTemplate_10(ptr, deviceAddress?.ptr, h1, h2, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xad57fa1du, 0xdb1bu, 0x5df5u, 0x9694f71b9bd5625buL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.xboxlive.XboxLiveEndpointPairCreationResult(it) }
            }
        }
    }
    suspend fun createEndpointPairForPortsAsync(deviceAddress: windows.networking.xboxlive.XboxLiveDeviceAddress?, initiatorPort: String, acceptorPort: String, behaviors: UInt): windows.networking.xboxlive.XboxLiveEndpointPairCreationResult? {
        val operation = memScoped {
            val h1 = hstringOf(initiatorPort)
            val h2 = hstringOf(acceptorPort)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIXboxLiveEndpointPairTemplate_11(ptr, deviceAddress?.ptr, h1, h2, behaviors, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xad57fa1du, 0xdb1bu, 0x5df5u, 0x9694f71b9bd5625buL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.xboxlive.XboxLiveEndpointPairCreationResult(it) }
            }
        }
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXboxLiveEndpointPairTemplate_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    val socketKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIXboxLiveEndpointPairTemplate_13(ptr, out.ptr))
        out.value
    }
    val initiatorBoundPortRangeLower: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIXboxLiveEndpointPairTemplate_14(ptr, out.ptr))
        out.value
    }
    val initiatorBoundPortRangeUpper: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIXboxLiveEndpointPairTemplate_15(ptr, out.ptr))
        out.value
    }
    val acceptorBoundPortRangeLower: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIXboxLiveEndpointPairTemplate_16(ptr, out.ptr))
        out.value
    }
    val acceptorBoundPortRangeUpper: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIXboxLiveEndpointPairTemplate_17(ptr, out.ptr))
        out.value
    }
    val endpointPairs: windows.networking.xboxlive.IVectorView_XboxLiveEndpointPair? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXboxLiveEndpointPairTemplate_18(ptr, out.ptr))
        out.value?.let { windows.networking.xboxlive.IVectorView_XboxLiveEndpointPair(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b286ecfu, 0x3457u, 0x40ceu, 0xb9a1c0cfe0213ea7uL)
        fun getTemplateByName(name: String): windows.networking.xboxlive.XboxLiveEndpointPairTemplate? = memScoped {
            val h0 = hstringOf(name)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIXboxLiveEndpointPairTemplateStatics_6(factory("Windows.Networking.XboxLive.XboxLiveEndpointPairTemplate", guidOf(0x1e13137bu, 0x737bu, 0x4a23u, 0xbc640870f75655bauL)), h0, out.ptr))
            out.value?.let { windows.networking.xboxlive.XboxLiveEndpointPairTemplate(it) }
        }
    
        val templates: windows.networking.xboxlive.IVectorView_XboxLiveEndpointPairTemplate? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIXboxLiveEndpointPairTemplateStatics_7(factory("Windows.Networking.XboxLive.XboxLiveEndpointPairTemplate", guidOf(0x1e13137bu, 0x737bu, 0x4a23u, 0xbc640870f75655bauL)), out.ptr))
            out.value?.let { windows.networking.xboxlive.IVectorView_XboxLiveEndpointPairTemplate(it) }
        }
    
    }
}

private fun abiIXboxLiveInboundEndpointPairCreatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class XboxLiveInboundEndpointPairCreatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val endpointPair: windows.networking.xboxlive.XboxLiveEndpointPair? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXboxLiveInboundEndpointPairCreatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.networking.xboxlive.XboxLiveEndpointPair(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc183b62u, 0x22bau, 0x48d2u, 0x80dec23968bd198buL)
    }
}

object XboxLiveNetworkAccessKind {
    const val Open: Int = 0
    const val Moderate: Int = 1
    const val Strict: Int = 2
}

private fun abiIXboxLiveQualityOfServiceMeasurement_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_XboxLiveQualityOfServiceMetricResult: CValue<GUID> get() = guidOf(0xfd58662fu, 0xd206u, 0x5d57u, 0xa6ada84567187f30uL)

class IVectorView_XboxLiveQualityOfServiceMetricResult(ptr: COpaquePointer) : ComVector<windows.networking.xboxlive.XboxLiveQualityOfServiceMetricResult?>(ptr) {
    override operator fun get(index: UInt): windows.networking.xboxlive.XboxLiveQualityOfServiceMetricResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_16766(ptr, index, out.ptr))
        out.value?.let { windows.networking.xboxlive.XboxLiveQualityOfServiceMetricResult(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_16767(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd58662fu, 0xd206u, 0x5d57u, 0xa6ada84567187f30uL)
    }
}

private fun abiIXboxLiveQualityOfServiceMeasurement_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXboxLiveQualityOfServiceMeasurement_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIXboxLiveQualityOfServiceMeasurement_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIXboxLiveQualityOfServiceMeasurement_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVector_XboxLiveQualityOfServiceMetric: CValue<GUID> get() = guidOf(0x8f3109d5u, 0xdc6bu, 0x58d1u, 0x9f7060cc47bf1ceduL)

private fun abiIVector_1_6_16777(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_16778(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_XboxLiveQualityOfServiceMetric: CValue<GUID> get() = guidOf(0x5b168dfu, 0x9678u, 0x509du, 0x9057a79fd84b54bfuL)

class IVectorView_XboxLiveQualityOfServiceMetric(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_16766(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_16767(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b168dfu, 0x9678u, 0x509du, 0x9057a79fd84b54bfuL)
    }
}

private fun abiIVector_1_8_16779(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_16780(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_11_16781(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_12_16782(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_16783(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVector_1_14_16784(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_16785(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_XboxLiveQualityOfServiceMetric(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVector_1_6_16777(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_16778(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.networking.xboxlive.IVectorView_XboxLiveQualityOfServiceMetric? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_16779(ptr, out.ptr))
        out.value?.let { windows.networking.xboxlive.IVectorView_XboxLiveQualityOfServiceMetric(it) }
    }
    operator fun set(index: UInt, value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_10_16780(ptr, index, value0))
        Unit
    }
    fun insertAt(index: UInt, value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_11_16781(ptr, index, value0))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_16782(ptr, index))
        Unit
    }
    fun append(value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_13_16783(ptr, value0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_16784(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_16785(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f3109d5u, 0xdc6bu, 0x58d1u, 0x9f7060cc47bf1ceduL)
    }
}

private fun abiIXboxLiveQualityOfServiceMeasurement_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_XboxLiveDeviceAddress: CValue<GUID> get() = guidOf(0x8aacb2dau, 0xc37eu, 0x5be0u, 0xab46ba445910b9cbuL)

val IID_IVectorView_XboxLiveDeviceAddress: CValue<GUID> get() = guidOf(0xa0594a5fu, 0x664du, 0x52f2u, 0xa4ef53a23c0dea3duL)

class IVectorView_XboxLiveDeviceAddress(ptr: COpaquePointer) : ComVector<windows.networking.xboxlive.XboxLiveDeviceAddress?>(ptr) {
    override operator fun get(index: UInt): windows.networking.xboxlive.XboxLiveDeviceAddress? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_16766(ptr, index, out.ptr))
        out.value?.let { windows.networking.xboxlive.XboxLiveDeviceAddress(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_16767(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa0594a5fu, 0x664du, 0x52f2u, 0xa4ef53a23c0dea3duL)
    }
}

private fun abiIVector_1_10_16787(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_16788(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_13_16789(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVector_XboxLiveDeviceAddress(ptr: COpaquePointer) : ComVector<windows.networking.xboxlive.XboxLiveDeviceAddress?>(ptr) {
    override operator fun get(index: UInt): windows.networking.xboxlive.XboxLiveDeviceAddress? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_16777(ptr, index, out.ptr))
        out.value?.let { windows.networking.xboxlive.XboxLiveDeviceAddress(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_16778(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.networking.xboxlive.IVectorView_XboxLiveDeviceAddress? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_16779(ptr, out.ptr))
        out.value?.let { windows.networking.xboxlive.IVectorView_XboxLiveDeviceAddress(it) }
    }
    operator fun set(index: UInt, value0: windows.networking.xboxlive.XboxLiveDeviceAddress?): Unit = memScoped {
        checkHresult(abiIVector_1_10_16787(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.networking.xboxlive.XboxLiveDeviceAddress?): Unit = memScoped {
        checkHresult(abiIVector_1_11_16788(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_16782(ptr, index))
        Unit
    }
    fun append(value0: windows.networking.xboxlive.XboxLiveDeviceAddress?): Unit = memScoped {
        checkHresult(abiIVector_1_13_16789(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_16784(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_16785(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8aacb2dau, 0xc37eu, 0x5be0u, 0xab46ba445910b9cbuL)
    }
}

private fun abiIXboxLiveQualityOfServiceMeasurement_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveQualityOfServiceMeasurement_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveQualityOfServiceMeasurement_14(self: COpaquePointer?, a0: UByte): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXboxLiveQualityOfServiceMeasurement_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveQualityOfServiceMeasurement_16(self: COpaquePointer?, a0: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXboxLiveQualityOfServiceMeasurement_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveQualityOfServiceMeasurement_18(self: COpaquePointer?, a0: UInt): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXboxLiveQualityOfServiceMeasurement_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveQualityOfServiceMeasurement_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_XboxLiveQualityOfServicePrivatePayloadResult: CValue<GUID> get() = guidOf(0x821b8135u, 0x7801u, 0x5cb5u, 0xbaa4fd74772fb91cuL)

class IVectorView_XboxLiveQualityOfServicePrivatePayloadResult(ptr: COpaquePointer) : ComVector<windows.networking.xboxlive.XboxLiveQualityOfServicePrivatePayloadResult?>(ptr) {
    override operator fun get(index: UInt): windows.networking.xboxlive.XboxLiveQualityOfServicePrivatePayloadResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_16766(ptr, index, out.ptr))
        out.value?.let { windows.networking.xboxlive.XboxLiveQualityOfServicePrivatePayloadResult(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_16767(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x821b8135u, 0x7801u, 0x5cb5u, 0xbaa4fd74772fb91cuL)
    }
}

private fun abiIXboxLiveQualityOfServiceMeasurement_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveQualityOfServiceMeasurementStatics_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXboxLiveQualityOfServiceMeasurementStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveQualityOfServiceMeasurementStatics_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXboxLiveQualityOfServiceMeasurementStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveQualityOfServiceMeasurementStatics_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXboxLiveQualityOfServiceMeasurementStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveQualityOfServiceMeasurementStatics_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXboxLiveQualityOfServiceMeasurementStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveQualityOfServiceMeasurementStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveQualityOfServiceMeasurementStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class XboxLiveQualityOfServiceMeasurement(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.XboxLive.XboxLiveQualityOfServiceMeasurement"))
    suspend fun measureAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIXboxLiveQualityOfServiceMeasurement_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun getMetricResultsForDevice(deviceAddress: windows.networking.xboxlive.XboxLiveDeviceAddress?): windows.networking.xboxlive.IVectorView_XboxLiveQualityOfServiceMetricResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXboxLiveQualityOfServiceMeasurement_7(ptr, deviceAddress?.ptr, out.ptr))
        out.value?.let { windows.networking.xboxlive.IVectorView_XboxLiveQualityOfServiceMetricResult(it) }
    }
    fun getMetricResultsForMetric(metric: Int): windows.networking.xboxlive.IVectorView_XboxLiveQualityOfServiceMetricResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXboxLiveQualityOfServiceMeasurement_8(ptr, metric, out.ptr))
        out.value?.let { windows.networking.xboxlive.IVectorView_XboxLiveQualityOfServiceMetricResult(it) }
    }
    fun getMetricResult(deviceAddress: windows.networking.xboxlive.XboxLiveDeviceAddress?, metric: Int): windows.networking.xboxlive.XboxLiveQualityOfServiceMetricResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXboxLiveQualityOfServiceMeasurement_9(ptr, deviceAddress?.ptr, metric, out.ptr))
        out.value?.let { windows.networking.xboxlive.XboxLiveQualityOfServiceMetricResult(it) }
    }
    fun getPrivatePayloadResult(deviceAddress: windows.networking.xboxlive.XboxLiveDeviceAddress?): windows.networking.xboxlive.XboxLiveQualityOfServicePrivatePayloadResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXboxLiveQualityOfServiceMeasurement_10(ptr, deviceAddress?.ptr, out.ptr))
        out.value?.let { windows.networking.xboxlive.XboxLiveQualityOfServicePrivatePayloadResult(it) }
    }
    val metrics: windows.networking.xboxlive.IVector_XboxLiveQualityOfServiceMetric? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXboxLiveQualityOfServiceMeasurement_11(ptr, out.ptr))
        out.value?.let { windows.networking.xboxlive.IVector_XboxLiveQualityOfServiceMetric(it) }
    }
    val deviceAddresses: windows.networking.xboxlive.IVector_XboxLiveDeviceAddress? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXboxLiveQualityOfServiceMeasurement_12(ptr, out.ptr))
        out.value?.let { windows.networking.xboxlive.IVector_XboxLiveDeviceAddress(it) }
    }
    var shouldRequestPrivatePayloads: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIXboxLiveQualityOfServiceMeasurement_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIXboxLiveQualityOfServiceMeasurement_14(ptr, (if (value) 1 else 0).toUByte()))
        }
    var timeoutInMilliseconds: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIXboxLiveQualityOfServiceMeasurement_15(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIXboxLiveQualityOfServiceMeasurement_16(ptr, value))
        }
    var numberOfProbesToAttempt: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIXboxLiveQualityOfServiceMeasurement_17(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIXboxLiveQualityOfServiceMeasurement_18(ptr, value))
        }
    val numberOfResultsPending: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIXboxLiveQualityOfServiceMeasurement_19(ptr, out.ptr))
        out.value
    }
    val metricResults: windows.networking.xboxlive.IVectorView_XboxLiveQualityOfServiceMetricResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXboxLiveQualityOfServiceMeasurement_20(ptr, out.ptr))
        out.value?.let { windows.networking.xboxlive.IVectorView_XboxLiveQualityOfServiceMetricResult(it) }
    }
    val privatePayloadResults: windows.networking.xboxlive.IVectorView_XboxLiveQualityOfServicePrivatePayloadResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXboxLiveQualityOfServiceMeasurement_21(ptr, out.ptr))
        out.value?.let { windows.networking.xboxlive.IVectorView_XboxLiveQualityOfServicePrivatePayloadResult(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4d682bceu, 0xa5d6u, 0x47e6u, 0xa236cfde5fbdf2eduL)
        fun clearPrivatePayload(): Unit = memScoped {
            checkHresult(abiIXboxLiveQualityOfServiceMeasurementStatics_7(factory("Windows.Networking.XboxLive.XboxLiveQualityOfServiceMeasurement", guidOf(0x6e352dcau, 0x23cfu, 0x440au, 0xb0775e30857a8234uL))))
            Unit
        }
    
        var maxSimultaneousProbeConnections: UInt
            get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIXboxLiveQualityOfServiceMeasurementStatics_8(factory("Windows.Networking.XboxLive.XboxLiveQualityOfServiceMeasurement", guidOf(0x6e352dcau, 0x23cfu, 0x440au, 0xb0775e30857a8234uL)), out.ptr))
            out.value
        }
            set(value) = memScoped {
                checkHresult(abiIXboxLiveQualityOfServiceMeasurementStatics_9(factory("Windows.Networking.XboxLive.XboxLiveQualityOfServiceMeasurement", guidOf(0x6e352dcau, 0x23cfu, 0x440au, 0xb0775e30857a8234uL)), value))
            }
    
        var isSystemOutboundBandwidthConstrained: Boolean
            get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIXboxLiveQualityOfServiceMeasurementStatics_10(factory("Windows.Networking.XboxLive.XboxLiveQualityOfServiceMeasurement", guidOf(0x6e352dcau, 0x23cfu, 0x440au, 0xb0775e30857a8234uL)), out.ptr))
            out.value.toInt() != 0
        }
            set(value) = memScoped {
                checkHresult(abiIXboxLiveQualityOfServiceMeasurementStatics_11(factory("Windows.Networking.XboxLive.XboxLiveQualityOfServiceMeasurement", guidOf(0x6e352dcau, 0x23cfu, 0x440au, 0xb0775e30857a8234uL)), (if (value) 1 else 0).toUByte()))
            }
    
        var isSystemInboundBandwidthConstrained: Boolean
            get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIXboxLiveQualityOfServiceMeasurementStatics_12(factory("Windows.Networking.XboxLive.XboxLiveQualityOfServiceMeasurement", guidOf(0x6e352dcau, 0x23cfu, 0x440au, 0xb0775e30857a8234uL)), out.ptr))
            out.value.toInt() != 0
        }
            set(value) = memScoped {
                checkHresult(abiIXboxLiveQualityOfServiceMeasurementStatics_13(factory("Windows.Networking.XboxLive.XboxLiveQualityOfServiceMeasurement", guidOf(0x6e352dcau, 0x23cfu, 0x440au, 0xb0775e30857a8234uL)), (if (value) 1 else 0).toUByte()))
            }
    
        var publishedPrivatePayload: windows.storage.streams.IBuffer?
            get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIXboxLiveQualityOfServiceMeasurementStatics_14(factory("Windows.Networking.XboxLive.XboxLiveQualityOfServiceMeasurement", guidOf(0x6e352dcau, 0x23cfu, 0x440au, 0xb0775e30857a8234uL)), out.ptr))
            out.value?.let { windows.storage.streams.IBuffer(it) }
        }
            set(value) = memScoped {
                val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                checkHresult(abiIXboxLiveQualityOfServiceMeasurementStatics_15(factory("Windows.Networking.XboxLive.XboxLiveQualityOfServiceMeasurement", guidOf(0x6e352dcau, 0x23cfu, 0x440au, 0xb0775e30857a8234uL)), q0))
            }
    
        val maxPrivatePayloadSize: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIXboxLiveQualityOfServiceMeasurementStatics_16(factory("Windows.Networking.XboxLive.XboxLiveQualityOfServiceMeasurement", guidOf(0x6e352dcau, 0x23cfu, 0x440au, 0xb0775e30857a8234uL)), out.ptr))
            out.value
        }
    
    }
}

object XboxLiveQualityOfServiceMeasurementStatus {
    const val NotStarted: Int = 0
    const val InProgress: Int = 1
    const val InProgressWithProvisionalResults: Int = 2
    const val Succeeded: Int = 3
    const val NoLocalNetworks: Int = 4
    const val NoCompatibleNetworkPaths: Int = 5
    const val LocalSystemNotAuthorized: Int = 6
    const val Canceled: Int = 7
    const val TimedOut: Int = 8
    const val RemoteSystemNotAuthorized: Int = 9
    const val RefusedDueToConfiguration: Int = 10
    const val UnexpectedInternalError: Int = 11
}

object XboxLiveQualityOfServiceMetric {
    const val AverageLatencyInMilliseconds: Int = 0
    const val MinLatencyInMilliseconds: Int = 1
    const val MaxLatencyInMilliseconds: Int = 2
    const val AverageOutboundBitsPerSecond: Int = 3
    const val MinOutboundBitsPerSecond: Int = 4
    const val MaxOutboundBitsPerSecond: Int = 5
    const val AverageInboundBitsPerSecond: Int = 6
    const val MinInboundBitsPerSecond: Int = 7
    const val MaxInboundBitsPerSecond: Int = 8
}

private fun abiIXboxLiveQualityOfServiceMetricResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveQualityOfServiceMetricResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveQualityOfServiceMetricResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveQualityOfServiceMetricResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class XboxLiveQualityOfServiceMetricResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIXboxLiveQualityOfServiceMetricResult_6(ptr, out.ptr))
        out.value
    }
    val deviceAddress: windows.networking.xboxlive.XboxLiveDeviceAddress? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXboxLiveQualityOfServiceMetricResult_7(ptr, out.ptr))
        out.value?.let { windows.networking.xboxlive.XboxLiveDeviceAddress(it) }
    }
    val metric: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIXboxLiveQualityOfServiceMetricResult_8(ptr, out.ptr))
        out.value
    }
    val value: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIXboxLiveQualityOfServiceMetricResult_9(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaeec53d1u, 0x3561u, 0x4782u, 0xb0cfd3ae29d9fa87uL)
    }
}

private fun abiIXboxLiveQualityOfServicePrivatePayloadResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveQualityOfServicePrivatePayloadResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXboxLiveQualityOfServicePrivatePayloadResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class XboxLiveQualityOfServicePrivatePayloadResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIXboxLiveQualityOfServicePrivatePayloadResult_6(ptr, out.ptr))
        out.value
    }
    val deviceAddress: windows.networking.xboxlive.XboxLiveDeviceAddress? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXboxLiveQualityOfServicePrivatePayloadResult_7(ptr, out.ptr))
        out.value?.let { windows.networking.xboxlive.XboxLiveDeviceAddress(it) }
    }
    val value: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXboxLiveQualityOfServicePrivatePayloadResult_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5a6302aeu, 0x6f38u, 0x41c0u, 0x9fccea6cb978cafcuL)
    }
}

object XboxLiveSocketKind {
    const val None: Int = 0
    const val Datagram: Int = 1
    const val Stream: Int = 2
}

