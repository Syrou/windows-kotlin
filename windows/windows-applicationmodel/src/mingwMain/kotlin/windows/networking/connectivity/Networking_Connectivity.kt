@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.networking.connectivity

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAttributedNetworkUsage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAttributedNetworkUsage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAttributedNetworkUsage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAttributedNetworkUsage_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAttributedNetworkUsage_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AttributedNetworkUsage(ptr: COpaquePointer) : Inspectable(ptr) {
    val bytesSent: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIAttributedNetworkUsage_6(ptr, out.ptr))
        out.value
    }
    val bytesReceived: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIAttributedNetworkUsage_7(ptr, out.ptr))
        out.value
    }
    val attributionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAttributedNetworkUsage_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val attributionName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAttributedNetworkUsage_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val attributionThumbnail: windows.storage.streams.IRandomAccessStreamReference? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAttributedNetworkUsage_10(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf769b039u, 0xeca2u, 0x45ebu, 0xade1b0368b756c49uL)
    }
}

object CellularApnAuthenticationType {
    const val None: Int = 0
    const val Pap: Int = 1
    const val Chap: Int = 2
    const val Mschapv2: Int = 3
}

private fun abiICellularApnContext_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICellularApnContext_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICellularApnContext_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICellularApnContext_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICellularApnContext_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICellularApnContext_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICellularApnContext_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICellularApnContext_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICellularApnContext_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICellularApnContext_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICellularApnContext_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICellularApnContext_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICellularApnContext2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICellularApnContext2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CellularApnContext(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.Connectivity.CellularApnContext"))
    var providerId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICellularApnContext_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICellularApnContext_7(ptr, h0))
        }
    var accessPointName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICellularApnContext_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICellularApnContext_9(ptr, h0))
        }
    var userName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICellularApnContext_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICellularApnContext_11(ptr, h0))
        }
    var password: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICellularApnContext_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICellularApnContext_13(ptr, h0))
        }
    var isCompressionEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICellularApnContext_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICellularApnContext_15(ptr, (if (value) 1 else 0).toUByte()))
        }
    var authenticationType: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICellularApnContext_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICellularApnContext_17(ptr, value))
        }
    var profileName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICellularApnContext2_6(query(this@CellularApnContext.ptr, guidOf(0x76b0eb1au, 0xac49u, 0x4350u, 0xb1e5dc4763bc69c7uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICellularApnContext2_7(query(this@CellularApnContext.ptr, guidOf(0x76b0eb1au, 0xac49u, 0x4350u, 0xb1e5dc4763bc69c7uL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6fa529f4u, 0xeffdu, 0x4542u, 0x9ab2705bbf94943auL)
    }
}

private fun abiIConnectionCost_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectionCost_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectionCost_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectionCost_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectionCost2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ConnectionCost(ptr: COpaquePointer) : Inspectable(ptr) {
    val networkCostType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIConnectionCost_6(ptr, out.ptr))
        out.value
    }
    val roaming: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIConnectionCost_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val overDataLimit: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIConnectionCost_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val approachingDataLimit: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIConnectionCost_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val backgroundDataUsageRestricted: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIConnectionCost2_6(query(this@ConnectionCost.ptr, guidOf(0x8e113a05u, 0xe209u, 0x4549u, 0xbb255e0db691cb05uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbad7d829u, 0x3416u, 0x4b10u, 0xa202bac0b075bdaeuL)
    }
}

private fun abiIConnectionProfile_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectionProfile_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_15629(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_15630(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15629(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15630(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIConnectionProfile_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectionProfile_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectionProfile_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectionProfile_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectionProfile_12(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIConnectionProfile_13(self: COpaquePointer?, a0: Long, a1: Long, a2: UInt, a3: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), a0, a1, a2.toInt(), address(a3))

private fun abiIConnectionProfile_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectionProfile2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectionProfile2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectionProfile2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectionProfile2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Guid: CValue<GUID> get() = guidOf(0x7d50f649u, 0x632cu, 0x51f9u, 0x849aee49428933eauL)

class IReference_Guid(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d50f649u, 0x632cu, 0x51f9u, 0x849aee49428933eauL)
    }
}

private fun abiIConnectionProfile2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_UInt8: CValue<GUID> get() = guidOf(0xe5198cc8u, 0x2873u, 0x55f5u, 0xb0a184ff9e4aad62uL)

private fun abiIReference_1_6_15643(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_UInt8(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIReference_1_6_15643(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5198cc8u, 0x2873u, 0x55f5u, 0xb0a184ff9e4aad62uL)
    }
}

private fun abiIConnectionProfile2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectionProfile2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_NetworkUsage: CValue<GUID> get() = guidOf(0x5c9e081u, 0x6229u, 0x5049u, 0x8eeaa498407c00d5uL)

private fun abiIConnectionProfile2_13(self: COpaquePointer?, a0: Long, a1: Long, a2: Int, a3: Long, a4: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, address(a4))

class IVectorView_NetworkUsage(ptr: COpaquePointer) : ComVector<windows.networking.connectivity.NetworkUsage?>(ptr) {
    override operator fun get(index: UInt): windows.networking.connectivity.NetworkUsage? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15629(ptr, index, out.ptr))
        out.value?.let { windows.networking.connectivity.NetworkUsage(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15630(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb3853391u, 0x40b6u, 0x5cf5u, 0x8f464882691d1ff7uL)
    }
}

data class NetworkUsageStates(val roaming: Int, val shared: Int) {
    fun write(memory: COpaquePointer) {
        fieldAt<IntVar>(memory, 0L).value = roaming
        fieldAt<IntVar>(memory, 4L).value = shared
    }

    companion object {
        fun read(memory: COpaquePointer): NetworkUsageStates = NetworkUsageStates(fieldAt<IntVar>(memory, 0L).value, fieldAt<IntVar>(memory, 4L).value)
    }
}

val IID_IAsyncOperation_IVectorView_ConnectivityInterval: CValue<GUID> get() = guidOf(0xaf96d70bu, 0x41c7u, 0x5dc6u, 0x9895ea043a885d8duL)

private fun abiIConnectionProfile2_14(self: COpaquePointer?, a0: Long, a1: Long, a2: Long, a3: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

class IVectorView_ConnectivityInterval(ptr: COpaquePointer) : ComVector<windows.networking.connectivity.ConnectivityInterval?>(ptr) {
    override operator fun get(index: UInt): windows.networking.connectivity.ConnectivityInterval? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15629(ptr, index, out.ptr))
        out.value?.let { windows.networking.connectivity.ConnectivityInterval(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15630(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa3d0d117u, 0x9e21u, 0x5919u, 0xb7a0c8190bd55ac5uL)
    }
}

val IID_IAsyncOperation_IVectorView_AttributedNetworkUsage: CValue<GUID> get() = guidOf(0x9d8a4113u, 0xe7f3u, 0x552du, 0x9a8c1c25e2137253uL)

private fun abiIConnectionProfile3_6(self: COpaquePointer?, a0: Long, a1: Long, a2: Long, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

class IVectorView_AttributedNetworkUsage(ptr: COpaquePointer) : ComVector<windows.networking.connectivity.AttributedNetworkUsage?>(ptr) {
    override operator fun get(index: UInt): windows.networking.connectivity.AttributedNetworkUsage? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15629(ptr, index, out.ptr))
        out.value?.let { windows.networking.connectivity.AttributedNetworkUsage(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15630(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6e7c44adu, 0x7753u, 0x5437u, 0x9f79970d391ff7c4uL)
    }
}

val IID_IAsyncOperation_IVectorView_ProviderNetworkUsage: CValue<GUID> get() = guidOf(0x7eba5a8fu, 0xe4fdu, 0x5201u, 0xa4f49567596f213cuL)

private fun abiIConnectionProfile4_6(self: COpaquePointer?, a0: Long, a1: Long, a2: Long, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

class IVectorView_ProviderNetworkUsage(ptr: COpaquePointer) : ComVector<windows.networking.connectivity.ProviderNetworkUsage?>(ptr) {
    override operator fun get(index: UInt): windows.networking.connectivity.ProviderNetworkUsage? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15629(ptr, index, out.ptr))
        out.value?.let { windows.networking.connectivity.ProviderNetworkUsage(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15630(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe66ad09cu, 0xeb37u, 0x54c7u, 0x9b2d734e0e939305uL)
    }
}

private fun abiIConnectionProfile5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_ConnectionProfileDeleteStatus: CValue<GUID> get() = guidOf(0x2ffebc9eu, 0x4bedu, 0x5f3du, 0x8e555abc2598e144uL)

private fun abiIConnectionProfile5_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectionProfile6_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class ConnectionProfile(ptr: COpaquePointer) : Inspectable(ptr) {
    val profileName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConnectionProfile_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getNetworkConnectivityLevel(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIConnectionProfile_7(ptr, out.ptr))
        out.value
    }
    fun getNetworkNames(): windows.networking.connectivity.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConnectionProfile_8(ptr, out.ptr))
        out.value?.let { windows.networking.connectivity.IVectorView_String(it) }
    }
    fun getConnectionCost(): windows.networking.connectivity.ConnectionCost? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConnectionProfile_9(ptr, out.ptr))
        out.value?.let { windows.networking.connectivity.ConnectionCost(it) }
    }
    fun getDataPlanStatus(): windows.networking.connectivity.DataPlanStatus? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConnectionProfile_10(ptr, out.ptr))
        out.value?.let { windows.networking.connectivity.DataPlanStatus(it) }
    }
    val networkAdapter: windows.networking.connectivity.NetworkAdapter? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConnectionProfile_11(ptr, out.ptr))
        out.value?.let { windows.networking.connectivity.NetworkAdapter(it) }
    }
    fun getLocalUsage(StartTime: windows.foundation.DateTime, EndTime: windows.foundation.DateTime): windows.networking.connectivity.DataUsage? = memScoped {
        val s0 = allocArray<LongVar>(1)
        StartTime.write(s0)
        val s1 = allocArray<LongVar>(1)
        EndTime.write(s1)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConnectionProfile_12(ptr, byValue(s0, 8L), byValue(s1, 8L), out.ptr))
        out.value?.let { windows.networking.connectivity.DataUsage(it) }
    }
    fun getLocalUsage(StartTime: windows.foundation.DateTime, EndTime: windows.foundation.DateTime, States: UInt): windows.networking.connectivity.DataUsage? = memScoped {
        val s0 = allocArray<LongVar>(1)
        StartTime.write(s0)
        val s1 = allocArray<LongVar>(1)
        EndTime.write(s1)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConnectionProfile_13(ptr, byValue(s0, 8L), byValue(s1, 8L), States, out.ptr))
        out.value?.let { windows.networking.connectivity.DataUsage(it) }
    }
    val networkSecuritySettings: windows.networking.connectivity.NetworkSecuritySettings? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConnectionProfile_14(ptr, out.ptr))
        out.value?.let { windows.networking.connectivity.NetworkSecuritySettings(it) }
    }
    val isWwanConnectionProfile: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIConnectionProfile2_6(query(this@ConnectionProfile.ptr, guidOf(0xe2045145u, 0x4c9fu, 0x400cu, 0x91507ec7d6e2888auL)), out.ptr))
        out.value.toInt() != 0
    }
    val isWlanConnectionProfile: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIConnectionProfile2_7(query(this@ConnectionProfile.ptr, guidOf(0xe2045145u, 0x4c9fu, 0x400cu, 0x91507ec7d6e2888auL)), out.ptr))
        out.value.toInt() != 0
    }
    val wwanConnectionProfileDetails: windows.networking.connectivity.WwanConnectionProfileDetails? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConnectionProfile2_8(query(this@ConnectionProfile.ptr, guidOf(0xe2045145u, 0x4c9fu, 0x400cu, 0x91507ec7d6e2888auL)), out.ptr))
        out.value?.let { windows.networking.connectivity.WwanConnectionProfileDetails(it) }
    }
    val wlanConnectionProfileDetails: windows.networking.connectivity.WlanConnectionProfileDetails? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConnectionProfile2_9(query(this@ConnectionProfile.ptr, guidOf(0xe2045145u, 0x4c9fu, 0x400cu, 0x91507ec7d6e2888auL)), out.ptr))
        out.value?.let { windows.networking.connectivity.WlanConnectionProfileDetails(it) }
    }
    val serviceProviderGuid: windows.networking.connectivity.IReference_Guid? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConnectionProfile2_10(query(this@ConnectionProfile.ptr, guidOf(0xe2045145u, 0x4c9fu, 0x400cu, 0x91507ec7d6e2888auL)), out.ptr))
        out.value?.let { windows.networking.connectivity.IReference_Guid(it) }
    }
    fun getSignalBars(): windows.networking.connectivity.IReference_UInt8? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConnectionProfile2_11(query(this@ConnectionProfile.ptr, guidOf(0xe2045145u, 0x4c9fu, 0x400cu, 0x91507ec7d6e2888auL)), out.ptr))
        out.value?.let { windows.networking.connectivity.IReference_UInt8(it) }
    }
    fun getDomainConnectivityLevel(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIConnectionProfile2_12(query(this@ConnectionProfile.ptr, guidOf(0xe2045145u, 0x4c9fu, 0x400cu, 0x91507ec7d6e2888auL)), out.ptr))
        out.value
    }
    suspend fun getNetworkUsageAsync(startTime: windows.foundation.DateTime, endTime: windows.foundation.DateTime, granularity: Int, states: windows.networking.connectivity.NetworkUsageStates): windows.networking.connectivity.IVectorView_NetworkUsage? {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(1)
            startTime.write(s0)
            val s1 = allocArray<LongVar>(1)
            endTime.write(s1)
            val s3 = allocArray<LongVar>(1)
            states.write(s3)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIConnectionProfile2_13(query(this@ConnectionProfile.ptr, guidOf(0xe2045145u, 0x4c9fu, 0x400cu, 0x91507ec7d6e2888auL)), byValue(s0, 8L), byValue(s1, 8L), granularity, byValue(s3, 8L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xe31d7e7eu, 0x4173u, 0x5c71u, 0xb04ba09658002590uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.connectivity.IVectorView_NetworkUsage(it) }
            }
        }
    }
    suspend fun getConnectivityIntervalsAsync(startTime: windows.foundation.DateTime, endTime: windows.foundation.DateTime, states: windows.networking.connectivity.NetworkUsageStates): windows.networking.connectivity.IVectorView_ConnectivityInterval? {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(1)
            startTime.write(s0)
            val s1 = allocArray<LongVar>(1)
            endTime.write(s1)
            val s2 = allocArray<LongVar>(1)
            states.write(s2)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIConnectionProfile2_14(query(this@ConnectionProfile.ptr, guidOf(0xe2045145u, 0x4c9fu, 0x400cu, 0x91507ec7d6e2888auL)), byValue(s0, 8L), byValue(s1, 8L), byValue(s2, 8L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb475014cu, 0x95f1u, 0x5310u, 0xb5d1c2309d944440uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.connectivity.IVectorView_ConnectivityInterval(it) }
            }
        }
    }
    suspend fun getAttributedNetworkUsageAsync(startTime: windows.foundation.DateTime, endTime: windows.foundation.DateTime, states: windows.networking.connectivity.NetworkUsageStates): windows.networking.connectivity.IVectorView_AttributedNetworkUsage? {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(1)
            startTime.write(s0)
            val s1 = allocArray<LongVar>(1)
            endTime.write(s1)
            val s2 = allocArray<LongVar>(1)
            states.write(s2)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIConnectionProfile3_6(query(this@ConnectionProfile.ptr, guidOf(0x578c2528u, 0x4cd9u, 0x4161u, 0x8045201cfd5b115cuL)), byValue(s0, 8L), byValue(s1, 8L), byValue(s2, 8L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x96af15ccu, 0xf060u, 0x5667u, 0x9223e054d14239ecuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.connectivity.IVectorView_AttributedNetworkUsage(it) }
            }
        }
    }
    suspend fun getProviderNetworkUsageAsync(startTime: windows.foundation.DateTime, endTime: windows.foundation.DateTime, states: windows.networking.connectivity.NetworkUsageStates): windows.networking.connectivity.IVectorView_ProviderNetworkUsage? {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(1)
            startTime.write(s0)
            val s1 = allocArray<LongVar>(1)
            endTime.write(s1)
            val s2 = allocArray<LongVar>(1)
            states.write(s2)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIConnectionProfile4_6(query(this@ConnectionProfile.ptr, guidOf(0x7a2d42cdu, 0x81e0u, 0x4ae6u, 0xabedab9ca13eb714uL)), byValue(s0, 8L), byValue(s1, 8L), byValue(s2, 8L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc310276bu, 0x3932u, 0x5da9u, 0x9a3bc5c423586b42uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.connectivity.IVectorView_ProviderNetworkUsage(it) }
            }
        }
    }
    val canDelete: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIConnectionProfile5_6(query(this@ConnectionProfile.ptr, guidOf(0x85361ec7u, 0x9c73u, 0x4be0u, 0x8f14578eec71ee0euL)), out.ptr))
        out.value.toInt() != 0
    }
    suspend fun tryDeleteAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIConnectionProfile5_7(query(this@ConnectionProfile.ptr, guidOf(0x85361ec7u, 0x9c73u, 0x4be0u, 0x8f14578eec71ee0euL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x3a0fb210u, 0x36c4u, 0x5df2u, 0x97075f325369a9b0uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun isDomainAuthenticatedBy(kind: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIConnectionProfile6_6(query(this@ConnectionProfile.ptr, guidOf(0xdc27dfe2u, 0x7a6fu, 0x5d0eu, 0x95892fe2e5b6f9aauL)), kind, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71ba143cu, 0x598eu, 0x49d0u, 0x84eb8febaedcc195uL)
    }
}

object ConnectionProfileDeleteStatus {
    const val Success: Int = 0
    const val DeniedByUser: Int = 1
    const val DeniedBySystem: Int = 2
    const val UnknownError: Int = 3
}

private fun abiIConnectionProfileFilter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectionProfileFilter_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIConnectionProfileFilter_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectionProfileFilter_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIConnectionProfileFilter_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectionProfileFilter_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIConnectionProfileFilter_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectionProfileFilter_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIConnectionProfileFilter_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectionProfileFilter_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Boolean: CValue<GUID> get() = guidOf(0x3c00fd60u, 0x2950u, 0x5939u, 0xa21a2d12c5a01b8auL)

class IReference_Boolean(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIReference_1_6_15643(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c00fd60u, 0x2950u, 0x5939u, 0xa21a2d12c5a01b8auL)
    }
}

private fun abiIConnectionProfileFilter2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectionProfileFilter2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectionProfileFilter2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectionProfileFilter2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectionProfileFilter2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectionProfileFilter2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectionProfileFilter2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectionProfileFilter3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectionProfileFilter3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ConnectionProfileFilter(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.Connectivity.ConnectionProfileFilter"))
    var isConnected: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIConnectionProfileFilter_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIConnectionProfileFilter_6(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isWwanConnectionProfile: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIConnectionProfileFilter_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIConnectionProfileFilter_8(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isWlanConnectionProfile: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIConnectionProfileFilter_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIConnectionProfileFilter_10(ptr, (if (value) 1 else 0).toUByte()))
        }
    var networkCostType: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIConnectionProfileFilter_13(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIConnectionProfileFilter_12(ptr, value))
        }
    var serviceProviderGuid: windows.networking.connectivity.IReference_Guid?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConnectionProfileFilter_15(ptr, out.ptr))
        out.value?.let { windows.networking.connectivity.IReference_Guid(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x7d50f649u, 0x632cu, 0x51f9u, 0x849aee49428933eauL)) }
            checkHresult(abiIConnectionProfileFilter_14(ptr, q0))
        }
    var isRoaming: windows.networking.connectivity.IReference_Boolean?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConnectionProfileFilter2_7(query(this@ConnectionProfileFilter.ptr, guidOf(0xcd068ee1u, 0xc3fcu, 0x4fadu, 0x9ddc593faa4b7885uL)), out.ptr))
        out.value?.let { windows.networking.connectivity.IReference_Boolean(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x3c00fd60u, 0x2950u, 0x5939u, 0xa21a2d12c5a01b8auL)) }
            checkHresult(abiIConnectionProfileFilter2_6(query(this@ConnectionProfileFilter.ptr, guidOf(0xcd068ee1u, 0xc3fcu, 0x4fadu, 0x9ddc593faa4b7885uL)), q0))
        }
    var isOverDataLimit: windows.networking.connectivity.IReference_Boolean?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConnectionProfileFilter2_9(query(this@ConnectionProfileFilter.ptr, guidOf(0xcd068ee1u, 0xc3fcu, 0x4fadu, 0x9ddc593faa4b7885uL)), out.ptr))
        out.value?.let { windows.networking.connectivity.IReference_Boolean(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x3c00fd60u, 0x2950u, 0x5939u, 0xa21a2d12c5a01b8auL)) }
            checkHresult(abiIConnectionProfileFilter2_8(query(this@ConnectionProfileFilter.ptr, guidOf(0xcd068ee1u, 0xc3fcu, 0x4fadu, 0x9ddc593faa4b7885uL)), q0))
        }
    var isBackgroundDataUsageRestricted: windows.networking.connectivity.IReference_Boolean?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConnectionProfileFilter2_11(query(this@ConnectionProfileFilter.ptr, guidOf(0xcd068ee1u, 0xc3fcu, 0x4fadu, 0x9ddc593faa4b7885uL)), out.ptr))
        out.value?.let { windows.networking.connectivity.IReference_Boolean(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x3c00fd60u, 0x2950u, 0x5939u, 0xa21a2d12c5a01b8auL)) }
            checkHresult(abiIConnectionProfileFilter2_10(query(this@ConnectionProfileFilter.ptr, guidOf(0xcd068ee1u, 0xc3fcu, 0x4fadu, 0x9ddc593faa4b7885uL)), q0))
        }
    val rawData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConnectionProfileFilter2_12(query(this@ConnectionProfileFilter.ptr, guidOf(0xcd068ee1u, 0xc3fcu, 0x4fadu, 0x9ddc593faa4b7885uL)), out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    var purposeGuid: windows.networking.connectivity.IReference_Guid?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConnectionProfileFilter3_7(query(this@ConnectionProfileFilter.ptr, guidOf(0xaaa09c0u, 0x5014u, 0x447cu, 0x8809aee4cb0af94auL)), out.ptr))
        out.value?.let { windows.networking.connectivity.IReference_Guid(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x7d50f649u, 0x632cu, 0x51f9u, 0x849aee49428933eauL)) }
            checkHresult(abiIConnectionProfileFilter3_6(query(this@ConnectionProfileFilter.ptr, guidOf(0xaaa09c0u, 0x5014u, 0x447cu, 0x8809aee4cb0af94auL)), q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x204c7cc8u, 0xbd2du, 0x4e8du, 0xa4b3455ec337388auL)
    }
}

private fun abiIConnectionSession_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_15673(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class ConnectionSession(ptr: COpaquePointer) : Inspectable(ptr) {
    val connectionProfile: windows.networking.connectivity.ConnectionProfile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConnectionSession_6(ptr, out.ptr))
        out.value?.let { windows.networking.connectivity.ConnectionProfile(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_15673(query(this@ConnectionSession.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xff905d4cu, 0xf83bu, 0x41b0u, 0x8a0c1462d9c56b73uL)
    }
}

private fun abiIConnectivityInterval_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectivityInterval_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ConnectivityInterval(ptr: COpaquePointer) : Inspectable(ptr) {
    val startTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIConnectivityInterval_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val connectionDuration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIConnectivityInterval_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4faa3fffu, 0x6746u, 0x4824u, 0xa964eed8e87f8709uL)
    }
}

val IID_IAsyncOperation_ConnectionSession: CValue<GUID> get() = guidOf(0x94fc6211u, 0x4702u, 0x5d24u, 0x81bf170ca7818995uL)

private fun abiIConnectivityManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIConnectivityManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectivityManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ConnectivityManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun acquireConnectionAsync(cellularApnContext: windows.networking.connectivity.CellularApnContext?): windows.networking.connectivity.ConnectionSession? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIConnectivityManagerStatics_6(factory("Windows.Networking.Connectivity.ConnectivityManager", guidOf(0x5120d4b1u, 0x4fb1u, 0x48b0u, 0xafc942e0092a8164uL)), cellularApnContext?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x3bc680d8u, 0x9e83u, 0x5086u, 0x8f497a29bfb1c7e1uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.networking.connectivity.ConnectionSession(it) }
                }
            }
        }
    
        fun addHttpRoutePolicy(routePolicy: windows.networking.connectivity.RoutePolicy?): Unit = memScoped {
            checkHresult(abiIConnectivityManagerStatics_7(factory("Windows.Networking.Connectivity.ConnectivityManager", guidOf(0x5120d4b1u, 0x4fb1u, 0x48b0u, 0xafc942e0092a8164uL)), routePolicy?.ptr))
            Unit
        }
    
        fun removeHttpRoutePolicy(routePolicy: windows.networking.connectivity.RoutePolicy?): Unit = memScoped {
            checkHresult(abiIConnectivityManagerStatics_8(factory("Windows.Networking.Connectivity.ConnectivityManager", guidOf(0x5120d4b1u, 0x4fb1u, 0x48b0u, 0xafc942e0092a8164uL)), routePolicy?.ptr))
            Unit
        }
    
    }
}

private fun abiIDataPlanStatus_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_UInt32: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)

class IReference_UInt32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIReference_1_6_15643(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)
    }
}

private fun abiIDataPlanStatus_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_UInt64: CValue<GUID> get() = guidOf(0x6755e376u, 0x53bbu, 0x568bu, 0xa11d17239868309euL)

class IReference_UInt64(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIReference_1_6_15643(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6755e376u, 0x53bbu, 0x568bu, 0xa11d17239868309euL)
    }
}

private fun abiIDataPlanStatus_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPlanStatus_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_DateTime: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)

class IReference_DateTime(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_15643(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)
    }
}

private fun abiIDataPlanStatus_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPlanStatus_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DataPlanStatus(ptr: COpaquePointer) : Inspectable(ptr) {
    val dataPlanUsage: windows.networking.connectivity.DataPlanUsage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPlanStatus_6(ptr, out.ptr))
        out.value?.let { windows.networking.connectivity.DataPlanUsage(it) }
    }
    val dataLimitInMegabytes: windows.networking.connectivity.IReference_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPlanStatus_7(ptr, out.ptr))
        out.value?.let { windows.networking.connectivity.IReference_UInt32(it) }
    }
    val inboundBitsPerSecond: windows.networking.connectivity.IReference_UInt64? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPlanStatus_8(ptr, out.ptr))
        out.value?.let { windows.networking.connectivity.IReference_UInt64(it) }
    }
    val outboundBitsPerSecond: windows.networking.connectivity.IReference_UInt64? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPlanStatus_9(ptr, out.ptr))
        out.value?.let { windows.networking.connectivity.IReference_UInt64(it) }
    }
    val nextBillingCycle: windows.networking.connectivity.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPlanStatus_10(ptr, out.ptr))
        out.value?.let { windows.networking.connectivity.IReference_DateTime(it) }
    }
    val maxTransferSizeInMegabytes: windows.networking.connectivity.IReference_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPlanStatus_11(ptr, out.ptr))
        out.value?.let { windows.networking.connectivity.IReference_UInt32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x977a8b8cu, 0x3885u, 0x40f3u, 0x885142cd2bd568bbuL)
    }
}

private fun abiIDataPlanUsage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPlanUsage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DataPlanUsage(ptr: COpaquePointer) : Inspectable(ptr) {
    val megabytesUsed: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDataPlanUsage_6(ptr, out.ptr))
        out.value
    }
    val lastSyncTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDataPlanUsage_7(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb921492du, 0x3b44u, 0x47ffu, 0xb361be59e69ed1b0uL)
    }
}

private fun abiIDataUsage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataUsage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DataUsage(ptr: COpaquePointer) : Inspectable(ptr) {
    val bytesSent: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIDataUsage_6(ptr, out.ptr))
        out.value
    }
    val bytesReceived: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIDataUsage_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc1431dd3u, 0xb146u, 0x4d39u, 0xb9590c69b096c512uL)
    }
}

object DataUsageGranularity {
    const val PerMinute: Int = 0
    const val PerHour: Int = 1
    const val PerDay: Int = 2
    const val Total: Int = 3
}

object DomainAuthenticationKind {
    const val None: Int = 0
    const val Ldap: Int = 1
    const val Tls: Int = 2
}

object DomainConnectivityLevel {
    const val None: Int = 0
    const val Unauthenticated: Int = 1
    const val Authenticated: Int = 2
}

private fun abiIIPInformation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIPInformation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IPInformation(ptr: COpaquePointer) : Inspectable(ptr) {
    val networkAdapter: windows.networking.connectivity.NetworkAdapter? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIPInformation_6(ptr, out.ptr))
        out.value?.let { windows.networking.connectivity.NetworkAdapter(it) }
    }
    val prefixLength: windows.networking.connectivity.IReference_UInt8? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIPInformation_7(ptr, out.ptr))
        out.value?.let { windows.networking.connectivity.IReference_UInt8(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd85145e0u, 0x138fu, 0x47d7u, 0x9b3a36bb488cef33uL)
    }
}

private fun abiILanIdentifier_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILanIdentifier_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LanIdentifier(ptr: COpaquePointer) : Inspectable(ptr) {
    val infrastructureId: windows.networking.connectivity.LanIdentifierData? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILanIdentifier_6(ptr, out.ptr))
        out.value?.let { windows.networking.connectivity.LanIdentifierData(it) }
    }
    val portId: windows.networking.connectivity.LanIdentifierData? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILanIdentifier_7(ptr, out.ptr))
        out.value?.let { windows.networking.connectivity.LanIdentifierData(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x48aa53aau, 0x1108u, 0x4546u, 0xa6cb9a74da4b7ba0uL)
    }
}

private fun abiILanIdentifierData_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_UInt8: CValue<GUID> get() = guidOf(0x6d05fb29u, 0x7885u, 0x544eu, 0x9382a1ad391a3fa4uL)

class IVectorView_UInt8(ptr: COpaquePointer) : ComVector<UByte>(ptr) {
    override operator fun get(index: UInt): UByte = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVectorView_1_6_15629(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15630(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d05fb29u, 0x7885u, 0x544eu, 0x9382a1ad391a3fa4uL)
    }
}

private fun abiILanIdentifierData_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LanIdentifierData(ptr: COpaquePointer) : Inspectable(ptr) {
    val type: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiILanIdentifierData_6(ptr, out.ptr))
        out.value
    }
    val value: windows.networking.connectivity.IVectorView_UInt8? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILanIdentifierData_7(ptr, out.ptr))
        out.value?.let { windows.networking.connectivity.IVectorView_UInt8(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa74e83c3u, 0xd639u, 0x45beu, 0xa36ac4e4aeaf6d9buL)
    }
}

private fun abiINetworkAdapter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkAdapter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkAdapter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkAdapter_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_ConnectionProfile: CValue<GUID> get() = guidOf(0x5bf519cau, 0x8adbu, 0x5ab5u, 0xabb8ff1bbe5d2de8uL)

private fun abiINetworkAdapter_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class NetworkAdapter(ptr: COpaquePointer) : Inspectable(ptr) {
    val outboundMaxBitsPerSecond: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiINetworkAdapter_6(ptr, out.ptr))
        out.value
    }
    val inboundMaxBitsPerSecond: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiINetworkAdapter_7(ptr, out.ptr))
        out.value
    }
    val ianaInterfaceType: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiINetworkAdapter_8(ptr, out.ptr))
        out.value
    }
    val networkItem: windows.networking.connectivity.NetworkItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINetworkAdapter_9(ptr, out.ptr))
        out.value?.let { windows.networking.connectivity.NetworkItem(it) }
    }
    suspend fun getConnectedProfileAsync(): windows.networking.connectivity.ConnectionProfile? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINetworkAdapter_11(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xe4f0c96au, 0x571u, 0x59f4u, 0xa9a9afac3e61caa0uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.connectivity.ConnectionProfile(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b542e03u, 0x5388u, 0x496cu, 0xa8a3affd39aec2e6uL)
    }
}

object NetworkAuthenticationType {
    const val None: Int = 0
    const val Unknown: Int = 1
    const val Open80211: Int = 2
    const val SharedKey80211: Int = 3
    const val Wpa: Int = 4
    const val WpaPsk: Int = 5
    const val WpaNone: Int = 6
    const val Rsna: Int = 7
    const val RsnaPsk: Int = 8
    const val Ihv: Int = 9
    const val Wpa3: Int = 10
    const val Wpa3Enterprise192Bits: Int = 10
    const val Wpa3Sae: Int = 11
    const val Owe: Int = 12
    const val Wpa3Enterprise: Int = 13
}

object NetworkConnectivityLevel {
    const val None: Int = 0
    const val LocalAccess: Int = 1
    const val ConstrainedInternetAccess: Int = 2
    const val InternetAccess: Int = 3
}

object NetworkCostType {
    const val Unknown: Int = 0
    const val Unrestricted: Int = 1
    const val Fixed: Int = 2
    const val Variable: Int = 3
}

object NetworkEncryptionType {
    const val None: Int = 0
    const val Unknown: Int = 1
    const val Wep: Int = 2
    const val Wep40: Int = 3
    const val Wep104: Int = 4
    const val Tkip: Int = 5
    const val Ccmp: Int = 6
    const val WpaUseGroup: Int = 7
    const val RsnUseGroup: Int = 8
    const val Ihv: Int = 9
    const val Gcmp: Int = 10
    const val Gcmp256: Int = 11
}

val IID_IVectorView_ConnectionProfile: CValue<GUID> get() = guidOf(0x6db1b492u, 0x3852u, 0x5df8u, 0xa29d6944002f58d4uL)

class IVectorView_ConnectionProfile(ptr: COpaquePointer) : ComVector<windows.networking.connectivity.ConnectionProfile?>(ptr) {
    override operator fun get(index: UInt): windows.networking.connectivity.ConnectionProfile? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15629(ptr, index, out.ptr))
        out.value?.let { windows.networking.connectivity.ConnectionProfile(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15630(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6db1b492u, 0x3852u, 0x5df8u, 0xa29d6944002f58d4uL)
    }
}

private fun abiINetworkInformationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkInformationStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_LanIdentifier: CValue<GUID> get() = guidOf(0x41286159u, 0xb91du, 0x5736u, 0xad8be16fcf8aced0uL)

class IVectorView_LanIdentifier(ptr: COpaquePointer) : ComVector<windows.networking.connectivity.LanIdentifier?>(ptr) {
    override operator fun get(index: UInt): windows.networking.connectivity.LanIdentifier? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15629(ptr, index, out.ptr))
        out.value?.let { windows.networking.connectivity.LanIdentifier(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15630(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x41286159u, 0xb91du, 0x5736u, 0xad8be16fcf8aced0uL)
    }
}

private fun abiINetworkInformationStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_HostName: CValue<GUID> get() = guidOf(0xf4706ab1u, 0x55a3u, 0x5270u, 0xafb2732988fe8227uL)

class IVectorView_HostName(ptr: COpaquePointer) : ComVector<windows.networking.HostName?>(ptr) {
    override operator fun get(index: UInt): windows.networking.HostName? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15629(ptr, index, out.ptr))
        out.value?.let { windows.networking.HostName(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15630(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4706ab1u, 0x55a3u, 0x5270u, 0xafb2732988fe8227uL)
    }
}

private fun abiINetworkInformationStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_ProxyConfiguration: CValue<GUID> get() = guidOf(0x1e7651f6u, 0x6562u, 0x59c7u, 0x9af38756636eeee2uL)

private fun abiINetworkInformationStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_EndpointPair: CValue<GUID> get() = guidOf(0xd7ec83c4u, 0xa17bu, 0x51bfu, 0x8997aa33b9102dc9uL)

val IID_IIterator_EndpointPair: CValue<GUID> get() = guidOf(0xc899ff9fu, 0xe6f5u, 0x5673u, 0x810c04e2ff98704fuL)

private fun abiIIterator_1_6_15705(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_15706(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_15707(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_EndpointPair(ptr: COpaquePointer) : ComIterator<windows.networking.EndpointPair?>(ptr) {
    override val current: windows.networking.EndpointPair? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_15705(ptr, out.ptr))
        out.value?.let { windows.networking.EndpointPair(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_15706(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_15707(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc899ff9fu, 0xe6f5u, 0x5673u, 0x810c04e2ff98704fuL)
    }
}

private fun abiIIterable_1_6_15708(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_EndpointPair(ptr: COpaquePointer) : ComIterable<windows.networking.EndpointPair?>(ptr) {
    override fun first(): windows.networking.connectivity.IIterator_EndpointPair? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_15708(ptr, out.ptr))
        out.value?.let { windows.networking.connectivity.IIterator_EndpointPair(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7ec83c4u, 0xa17bu, 0x51bfu, 0x8997aa33b9102dc9uL)
    }
}

val IID_IVectorView_EndpointPair: CValue<GUID> get() = guidOf(0x8780a851u, 0x6d48u, 0x5006u, 0x928881f3d7045a96uL)

class IVectorView_EndpointPair(ptr: COpaquePointer) : ComVector<windows.networking.EndpointPair?>(ptr) {
    override operator fun get(index: UInt): windows.networking.EndpointPair? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15629(ptr, index, out.ptr))
        out.value?.let { windows.networking.EndpointPair(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15630(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8780a851u, 0x6d48u, 0x5006u, 0x928881f3d7045a96uL)
    }
}

private fun abiINetworkInformationStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

val IID_IAsyncOperation_IVectorView_ConnectionProfile: CValue<GUID> get() = guidOf(0xc0023294u, 0xc2cbu, 0x52f0u, 0xa9f421916032f69duL)

private fun abiINetworkInformationStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class NetworkInformation(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun getConnectionProfiles(): windows.networking.connectivity.IVectorView_ConnectionProfile? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINetworkInformationStatics_6(factory("Windows.Networking.Connectivity.NetworkInformation", guidOf(0x5074f851u, 0x950du, 0x4165u, 0x9c15365619481eeauL)), out.ptr))
            out.value?.let { windows.networking.connectivity.IVectorView_ConnectionProfile(it) }
        }
    
        fun getInternetConnectionProfile(): windows.networking.connectivity.ConnectionProfile? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINetworkInformationStatics_7(factory("Windows.Networking.Connectivity.NetworkInformation", guidOf(0x5074f851u, 0x950du, 0x4165u, 0x9c15365619481eeauL)), out.ptr))
            out.value?.let { windows.networking.connectivity.ConnectionProfile(it) }
        }
    
        fun getLanIdentifiers(): windows.networking.connectivity.IVectorView_LanIdentifier? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINetworkInformationStatics_8(factory("Windows.Networking.Connectivity.NetworkInformation", guidOf(0x5074f851u, 0x950du, 0x4165u, 0x9c15365619481eeauL)), out.ptr))
            out.value?.let { windows.networking.connectivity.IVectorView_LanIdentifier(it) }
        }
    
        fun getHostNames(): windows.networking.connectivity.IVectorView_HostName? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINetworkInformationStatics_9(factory("Windows.Networking.Connectivity.NetworkInformation", guidOf(0x5074f851u, 0x950du, 0x4165u, 0x9c15365619481eeauL)), out.ptr))
            out.value?.let { windows.networking.connectivity.IVectorView_HostName(it) }
        }
    
        suspend fun getProxyConfigurationAsync(uri: windows.foundation.Uri?): windows.networking.connectivity.ProxyConfiguration? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiINetworkInformationStatics_10(factory("Windows.Networking.Connectivity.NetworkInformation", guidOf(0x5074f851u, 0x950du, 0x4165u, 0x9c15365619481eeauL)), uri?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x35b2567u, 0xefb9u, 0x5bc3u, 0xb609f9a8c20b7001uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.networking.connectivity.ProxyConfiguration(it) }
                }
            }
        }
    
        fun getSortedEndpointPairs(destinationList: Inspectable?, sortOptions: UInt): windows.networking.connectivity.IVectorView_EndpointPair? = memScoped {
            val q0 = destinationList?.let { query(it.ptr, guidOf(0xd7ec83c4u, 0xa17bu, 0x51bfu, 0x8997aa33b9102dc9uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINetworkInformationStatics_11(factory("Windows.Networking.Connectivity.NetworkInformation", guidOf(0x5074f851u, 0x950du, 0x4165u, 0x9c15365619481eeauL)), q0, sortOptions, out.ptr))
            out.value?.let { windows.networking.connectivity.IVectorView_EndpointPair(it) }
        }
    
        fun onNetworkStatusChanged(handler: (Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Networking.Connectivity.NetworkInformation", guidOf(0x5074f851u, 0x950du, 0x4165u, 0x9c15365619481eeauL)), 12, 13, delegate1(guidOf(0x71ba143fu, 0x598eu, 0x49d0u, 0x84eb8febaedcc195uL)) { a0 ->
                val p0 = lent(a0) { Inspectable(it) }
                handler(p0)
                p0?.release()
            })
        }
    
        suspend fun findConnectionProfilesAsync(pProfileFilter: windows.networking.connectivity.ConnectionProfileFilter?): windows.networking.connectivity.IVectorView_ConnectionProfile? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiINetworkInformationStatics2_6(factory("Windows.Networking.Connectivity.NetworkInformation", guidOf(0x459ced14u, 0x2832u, 0x49b6u, 0xba6ee265f04786a8uL)), pProfileFilter?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xc523d9ddu, 0x4ea6u, 0x5115u, 0x80e94e7ad4769798uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.networking.connectivity.IVectorView_ConnectionProfile(it) }
                }
            }
        }
    
    }
}

private fun abiINetworkItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class NetworkItem(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getNetworkTypes(): UInt = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiINetworkItem_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1bc4d39u, 0xf5e0u, 0x4567u, 0xa28c42080c831b2buL)
    }
}

private fun abiINetworkSecuritySettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkSecuritySettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class NetworkSecuritySettings(ptr: COpaquePointer) : Inspectable(ptr) {
    val networkAuthenticationType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINetworkSecuritySettings_6(ptr, out.ptr))
        out.value
    }
    val networkEncryptionType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINetworkSecuritySettings_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7ca07e8du, 0x917bu, 0x4b5fu, 0xb84d28f7a5ac5402uL)
    }
}

private fun abiINetworkStateChangeEventDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkStateChangeEventDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkStateChangeEventDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkStateChangeEventDetails_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkStateChangeEventDetails_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkStateChangeEventDetails_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkStateChangeEventDetails2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkStateChangeEventDetails2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class NetworkStateChangeEventDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val hasNewInternetConnectionProfile: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINetworkStateChangeEventDetails_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val hasNewConnectionCost: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINetworkStateChangeEventDetails_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val hasNewNetworkConnectivityLevel: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINetworkStateChangeEventDetails_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val hasNewDomainConnectivityLevel: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINetworkStateChangeEventDetails_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val hasNewHostNameList: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINetworkStateChangeEventDetails_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val hasNewWwanRegistrationState: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINetworkStateChangeEventDetails_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val hasNewTetheringOperationalState: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINetworkStateChangeEventDetails2_6(query(this@NetworkStateChangeEventDetails.ptr, guidOf(0xd643c0e8u, 0x30d3u, 0x4f6au, 0xad476a1873ceb3c1uL)), out.ptr))
        out.value.toInt() != 0
    }
    val hasNewTetheringClientCount: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINetworkStateChangeEventDetails2_7(query(this@NetworkStateChangeEventDetails.ptr, guidOf(0xd643c0e8u, 0x30d3u, 0x4f6au, 0xad476a1873ceb3c1uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1f0cf333u, 0xd7a6u, 0x44ddu, 0xa4e9687c476b903duL)
    }
}

object NetworkTypes {
    const val None: Int = 0
    const val Internet: Int = 1
    const val PrivateNetwork: Int = 2
}

private fun abiINetworkUsage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkUsage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkUsage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class NetworkUsage(ptr: COpaquePointer) : Inspectable(ptr) {
    val bytesSent: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiINetworkUsage_6(ptr, out.ptr))
        out.value
    }
    val bytesReceived: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiINetworkUsage_7(ptr, out.ptr))
        out.value
    }
    val connectionDuration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiINetworkUsage_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x49da8fceu, 0x9985u, 0x4927u, 0xbf5b072b5c65f8d9uL)
    }
}

private fun abiIProviderNetworkUsage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProviderNetworkUsage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProviderNetworkUsage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ProviderNetworkUsage(ptr: COpaquePointer) : Inspectable(ptr) {
    val bytesSent: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIProviderNetworkUsage_6(ptr, out.ptr))
        out.value
    }
    val bytesReceived: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIProviderNetworkUsage_7(ptr, out.ptr))
        out.value
    }
    val providerId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProviderNetworkUsage_8(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5ec69e04u, 0x7931u, 0x48c8u, 0xb8f346300fa42728uL)
    }
}

val IID_IVectorView_Uri: CValue<GUID> get() = guidOf(0x4b8385bdu, 0xa2cdu, 0x5ff1u, 0xbf747ea580423e50uL)

class IVectorView_Uri(ptr: COpaquePointer) : ComVector<windows.foundation.Uri?>(ptr) {
    override operator fun get(index: UInt): windows.foundation.Uri? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15629(ptr, index, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15630(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b8385bdu, 0xa2cdu, 0x5ff1u, 0xbf747ea580423e50uL)
    }
}

private fun abiIProxyConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProxyConfiguration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ProxyConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    val proxyUris: windows.networking.connectivity.IVectorView_Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProxyConfiguration_6(ptr, out.ptr))
        out.value?.let { windows.networking.connectivity.IVectorView_Uri(it) }
    }
    val canConnectDirectly: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIProxyConfiguration_7(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef3a60b4u, 0x9004u, 0x4dd6u, 0xb7d8b3e502f4aad0uL)
    }
}

object RoamingStates {
    const val None: Int = 0
    const val NotRoaming: Int = 1
    const val Roaming: Int = 2
}

private fun abiIRoutePolicy_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRoutePolicy_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRoutePolicy_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRoutePolicyFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

class RoutePolicy(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(connectionProfile: windows.networking.connectivity.ConnectionProfile?, hostName: windows.networking.HostName?, type: Int) : this(newRoutePolicy0(connectionProfile, hostName, type))
    val connectionProfile: windows.networking.connectivity.ConnectionProfile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRoutePolicy_6(ptr, out.ptr))
        out.value?.let { windows.networking.connectivity.ConnectionProfile(it) }
    }
    val hostName: windows.networking.HostName? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRoutePolicy_7(ptr, out.ptr))
        out.value?.let { windows.networking.HostName(it) }
    }
    val hostNameType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRoutePolicy_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11abc4acu, 0xfc7u, 0x42e4u, 0x8742569923b1ca11uL)
    }
}

private fun newRoutePolicy0(connectionProfile: windows.networking.connectivity.ConnectionProfile?, hostName: windows.networking.HostName?, type: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIRoutePolicyFactory_6(factory("Windows.Networking.Connectivity.RoutePolicy", guidOf(0x36027933u, 0xa18eu, 0x4db5u, 0xa697f58fa7364e44uL)), connectionProfile?.ptr, hostName?.ptr, type, out.ptr))
    out.value!!
}

object TriStates {
    const val DoNotCare: Int = 0
    const val No: Int = 1
    const val Yes: Int = 2
}

private fun abiIWlanConnectionProfileDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WlanConnectionProfileDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getConnectedSsid(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWlanConnectionProfileDetails_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x562098cbu, 0xb35au, 0x4bf1u, 0xa884b7557e88ff86uL)
    }
}

private fun abiIWwanConnectionProfileDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWwanConnectionProfileDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWwanConnectionProfileDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWwanConnectionProfileDetails_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWwanConnectionProfileDetails2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_Guid: CValue<GUID> get() = guidOf(0x9520e64bu, 0x15b2u, 0x52a6u, 0x98ed3191fa6cf68auL)

class IVectorView_Guid(ptr: COpaquePointer) : Inspectable(ptr) {
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15630(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9520e64bu, 0x15b2u, 0x52a6u, 0x98ed3191fa6cf68auL)
    }
}

private fun abiIWwanConnectionProfileDetails2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WwanConnectionProfileDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val homeProviderId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWwanConnectionProfileDetails_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val accessPointName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWwanConnectionProfileDetails_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getNetworkRegistrationState(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWwanConnectionProfileDetails_8(ptr, out.ptr))
        out.value
    }
    fun getCurrentDataClass(): UInt = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIWwanConnectionProfileDetails_9(ptr, out.ptr))
        out.value
    }
    val iPKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWwanConnectionProfileDetails2_6(query(this@WwanConnectionProfileDetails.ptr, guidOf(0x7a754edeu, 0xa1edu, 0x48b2u, 0x8e92b460033d52e2uL)), out.ptr))
        out.value
    }
    val purposeGuids: windows.networking.connectivity.IVectorView_Guid? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWwanConnectionProfileDetails2_7(query(this@WwanConnectionProfileDetails.ptr, guidOf(0x7a754edeu, 0xa1edu, 0x48b2u, 0x8e92b460033d52e2uL)), out.ptr))
        out.value?.let { windows.networking.connectivity.IVectorView_Guid(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4da8feu, 0x835fu, 0x4df3u, 0x82fddf556ebc09efuL)
    }
}

object WwanDataClass {
    const val None: Int = 0
    const val Gprs: Int = 1
    const val Edge: Int = 2
    const val Umts: Int = 4
    const val Hsdpa: Int = 8
    const val Hsupa: Int = 16
    const val LteAdvanced: Int = 32
    const val NewRadioNonStandalone: Int = 64
    const val NewRadioStandalone: Int = 128
    const val Cdma1xRtt: Int = 65536
    const val Cdma1xEvdo: Int = 131072
    const val Cdma1xEvdoRevA: Int = 262144
    const val Cdma1xEvdv: Int = 524288
    const val Cdma3xRtt: Int = 1048576
    const val Cdma1xEvdoRevB: Int = 2097152
    const val CdmaUmb: Int = 4194304
    const val Custom: Int = -2147483648
}

object WwanNetworkIPKind {
    const val None: Int = 0
    const val Ipv4: Int = 1
    const val Ipv6: Int = 2
    const val Ipv4v6: Int = 3
    const val Ipv4v6v4Xlat: Int = 4
}

object WwanNetworkRegistrationState {
    const val None: Int = 0
    const val Deregistered: Int = 1
    const val Searching: Int = 2
    const val Home: Int = 3
    const val Roaming: Int = 4
    const val Partner: Int = 5
    const val Denied: Int = 6
}

