@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.networking.servicediscovery.dnssd

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIDnssdRegistrationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDnssdRegistrationResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDnssdRegistrationResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStringable_6_16238(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DnssdRegistrationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.ServiceDiscovery.Dnssd.DnssdRegistrationResult"))
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDnssdRegistrationResult_6(ptr, out.ptr))
        out.value
    }
    val iPAddress: windows.networking.HostName? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDnssdRegistrationResult_7(ptr, out.ptr))
        out.value?.let { windows.networking.HostName(it) }
    }
    val hasInstanceNameChanged: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDnssdRegistrationResult_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_16238(query(this@DnssdRegistrationResult.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d786ad2u, 0xe606u, 0x5350u, 0x73ea7e97f066162fuL)
    }
}

object DnssdRegistrationStatus {
    const val Success: Int = 0
    const val InvalidServiceName: Int = 1
    const val ServerError: Int = 2
    const val SecurityError: Int = 3
}

private fun abiIDnssdServiceInstance_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDnssdServiceInstance_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDnssdServiceInstance_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDnssdServiceInstance_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDnssdServiceInstance_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDnssdServiceInstance_11(self: COpaquePointer?, a0: UShort): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDnssdServiceInstance_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDnssdServiceInstance_13(self: COpaquePointer?, a0: UShort): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDnssdServiceInstance_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDnssdServiceInstance_15(self: COpaquePointer?, a0: UShort): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IMap_String_String: CValue<GUID> get() = guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)

private fun abiIMap_2_6_16249(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_7_16250(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8_16251(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IMapView_String_String: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)

private fun abiIMapView_2_6_16252(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_16253(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_16254(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_16252(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_16253(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_16254(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)
    }
}

private fun abiIMap_2_9_16255(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10_16256(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMap_2_11_16257(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_16258(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IMap_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_16249(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_16250(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_16251(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.networking.servicediscovery.dnssd.IMapView_String_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_16255(ptr, out.ptr))
        out.value?.let { windows.networking.servicediscovery.dnssd.IMapView_String_String(it) }
    }
    fun insert(key: String, value0: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val h1 = hstringOf(value0)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_16256(ptr, h0, h1, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_16257(ptr, h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_16258(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)
    }
}

private fun abiIDnssdServiceInstance_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_DnssdRegistrationResult: CValue<GUID> get() = guidOf(0xc251e73u, 0x52c9u, 0x5026u, 0xa875f685a50cbffduL)

private fun abiIDnssdServiceInstance_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDnssdServiceInstance_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDnssdServiceInstance_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDnssdServiceInstance_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDnssdServiceInstanceFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UShort, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

class DnssdServiceInstance(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(dnssdServiceInstanceName: String, hostName: windows.networking.HostName?, port: UShort) : this(newDnssdServiceInstance0(dnssdServiceInstanceName, hostName, port))
    var dnssdServiceInstanceName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDnssdServiceInstance_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDnssdServiceInstance_7(ptr, h0))
        }
    var hostName: windows.networking.HostName?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDnssdServiceInstance_8(ptr, out.ptr))
        out.value?.let { windows.networking.HostName(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIDnssdServiceInstance_9(ptr, value?.ptr))
        }
    var port: UShort
        get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIDnssdServiceInstance_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDnssdServiceInstance_11(ptr, value))
        }
    var priority: UShort
        get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIDnssdServiceInstance_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDnssdServiceInstance_13(ptr, value))
        }
    var weight: UShort
        get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIDnssdServiceInstance_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDnssdServiceInstance_15(ptr, value))
        }
    val textAttributes: windows.networking.servicediscovery.dnssd.IMap_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDnssdServiceInstance_16(ptr, out.ptr))
        out.value?.let { windows.networking.servicediscovery.dnssd.IMap_String_String(it) }
    }
    suspend fun registerStreamSocketListenerAsync(socket: windows.networking.sockets.StreamSocketListener?): windows.networking.servicediscovery.dnssd.DnssdRegistrationResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDnssdServiceInstance_17(ptr, socket?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf3632f52u, 0x894au, 0x5345u, 0x9be68389751c5189uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.servicediscovery.dnssd.DnssdRegistrationResult(it) }
            }
        }
    }
    suspend fun registerStreamSocketListenerAsync(socket: windows.networking.sockets.StreamSocketListener?, adapter: windows.networking.connectivity.NetworkAdapter?): windows.networking.servicediscovery.dnssd.DnssdRegistrationResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDnssdServiceInstance_18(ptr, socket?.ptr, adapter?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf3632f52u, 0x894au, 0x5345u, 0x9be68389751c5189uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.servicediscovery.dnssd.DnssdRegistrationResult(it) }
            }
        }
    }
    suspend fun registerDatagramSocketAsync(socket: windows.networking.sockets.DatagramSocket?): windows.networking.servicediscovery.dnssd.DnssdRegistrationResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDnssdServiceInstance_19(ptr, socket?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf3632f52u, 0x894au, 0x5345u, 0x9be68389751c5189uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.servicediscovery.dnssd.DnssdRegistrationResult(it) }
            }
        }
    }
    suspend fun registerDatagramSocketAsync(socket: windows.networking.sockets.DatagramSocket?, adapter: windows.networking.connectivity.NetworkAdapter?): windows.networking.servicediscovery.dnssd.DnssdRegistrationResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDnssdServiceInstance_20(ptr, socket?.ptr, adapter?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf3632f52u, 0x894au, 0x5345u, 0x9be68389751c5189uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.servicediscovery.dnssd.DnssdRegistrationResult(it) }
            }
        }
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_16238(query(this@DnssdServiceInstance.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe246db7eu, 0x98a5u, 0x4ca1u, 0xb9e4c253d33c35ffuL)
    }
}

private fun newDnssdServiceInstance0(dnssdServiceInstanceName: String, hostName: windows.networking.HostName?, port: UShort): COpaquePointer = memScoped {
    val h0 = hstringOf(dnssdServiceInstanceName)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIDnssdServiceInstanceFactory_6(factory("Windows.Networking.ServiceDiscovery.Dnssd.DnssdServiceInstance", guidOf(0x6cb061a1u, 0xc478u, 0x4331u, 0x96844af2186c0a2buL)), h0, hostName?.ptr, port, out.ptr))
    out.value!!
}

private fun abiIVectorView_1_6_16265(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_16266(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterator_DnssdServiceInstance: CValue<GUID> get() = guidOf(0xbc0cca83u, 0x44e5u, 0x5544u, 0xab5be09d66f5fd5fuL)

private fun abiIIterator_1_6_16267(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_16268(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_16269(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_DnssdServiceInstance(ptr: COpaquePointer) : ComIterator<windows.networking.servicediscovery.dnssd.DnssdServiceInstance?>(ptr) {
    override val current: windows.networking.servicediscovery.dnssd.DnssdServiceInstance? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_16267(ptr, out.ptr))
        out.value?.let { windows.networking.servicediscovery.dnssd.DnssdServiceInstance(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_16268(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_16269(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc0cca83u, 0x44e5u, 0x5544u, 0xab5be09d66f5fd5fuL)
    }
}

private fun abiIIterable_1_6_16270(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DnssdServiceInstanceCollection(ptr: COpaquePointer) : ComVector<windows.networking.servicediscovery.dnssd.DnssdServiceInstance?>(ptr) {
    override operator fun get(index: UInt): windows.networking.servicediscovery.dnssd.DnssdServiceInstance? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_16265(ptr, index, out.ptr))
        out.value?.let { windows.networking.servicediscovery.dnssd.DnssdServiceInstance(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_16266(ptr, out.ptr))
        out.value
    }
    fun first(): windows.networking.servicediscovery.dnssd.IIterator_DnssdServiceInstance? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_16270(query(this@DnssdServiceInstanceCollection.ptr, guidOf(0x1de3a3e5u, 0x387eu, 0x5328u, 0xb8643f0e3475d343uL)), out.ptr))
        out.value?.let { windows.networking.servicediscovery.dnssd.IIterator_DnssdServiceInstance(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf75ff82au, 0x7e10u, 0x5cf6u, 0x80646ae585e0bd8duL)
    }
}

private fun abiIDnssdServiceWatcher_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDnssdServiceWatcher_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDnssdServiceWatcher_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class DnssdServiceWatcher(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onAdded(handler: (windows.networking.servicediscovery.dnssd.DnssdServiceWatcher?, windows.networking.servicediscovery.dnssd.DnssdServiceInstance?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xe617711eu, 0xcdd5u, 0x5975u, 0x8fb38eaaaed24e7buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.servicediscovery.dnssd.DnssdServiceWatcher(it) }
            val p1 = lent(a1) { windows.networking.servicediscovery.dnssd.DnssdServiceInstance(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onEnumerationCompleted(handler: (windows.networking.servicediscovery.dnssd.DnssdServiceWatcher?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x6a6cc5d5u, 0x9f43u, 0x545au, 0x91d73a40055475dauL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.servicediscovery.dnssd.DnssdServiceWatcher(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onStopped(handler: (windows.networking.servicediscovery.dnssd.DnssdServiceWatcher?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x6a6cc5d5u, 0x9f43u, 0x545au, 0x91d73a40055475dauL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.servicediscovery.dnssd.DnssdServiceWatcher(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDnssdServiceWatcher_12(ptr, out.ptr))
        out.value
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIDnssdServiceWatcher_13(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIDnssdServiceWatcher_14(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcc34d9c1u, 0xdb7du, 0x4b69u, 0x983dc6f83f205682uL)
    }
}

object DnssdServiceWatcherStatus {
    const val Created: Int = 0
    const val Started: Int = 1
    const val EnumerationCompleted: Int = 2
    const val Stopping: Int = 3
    const val Stopped: Int = 4
    const val Aborted: Int = 5
}

