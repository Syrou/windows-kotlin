@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.networking

import kotlinx.cinterop.*
import windows.runtime.*

object DomainNameType {
    const val Suffix: Int = 0
    const val FullyQualified: Int = 1
}

private fun abiIEndpointPair_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEndpointPair_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEndpointPair_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEndpointPair_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEndpointPair_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEndpointPair_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEndpointPair_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEndpointPair_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEndpointPairFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

class EndpointPair(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(localHostName: windows.networking.HostName?, localServiceName: String, remoteHostName: windows.networking.HostName?, remoteServiceName: String) : this(newEndpointPair0(localHostName, localServiceName, remoteHostName, remoteServiceName))
    var localHostName: windows.networking.HostName?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEndpointPair_6(ptr, out.ptr))
        out.value?.let { windows.networking.HostName(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIEndpointPair_7(ptr, value?.ptr))
        }
    var localServiceName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEndpointPair_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIEndpointPair_9(ptr, h0))
        }
    var remoteHostName: windows.networking.HostName?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEndpointPair_10(ptr, out.ptr))
        out.value?.let { windows.networking.HostName(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIEndpointPair_11(ptr, value?.ptr))
        }
    var remoteServiceName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEndpointPair_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIEndpointPair_13(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33a0aa36u, 0xf8fau, 0x4b30u, 0xb85676517c3bd06duL)
    }
}

private fun newEndpointPair0(localHostName: windows.networking.HostName?, localServiceName: String, remoteHostName: windows.networking.HostName?, remoteServiceName: String): COpaquePointer = memScoped {
    val h1 = hstringOf(localServiceName)
    val h3 = hstringOf(remoteServiceName)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIEndpointPairFactory_6(factory("Windows.Networking.EndpointPair", guidOf(0xb609d971u, 0x64e0u, 0x442bu, 0xaa6fcc8c8f181f78uL)), localHostName?.ptr, h1, remoteHostName?.ptr, h3, out.ptr))
    out.value!!
}

private fun abiIHostName_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHostName_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHostName_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHostName_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHostName_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHostName_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStringable_6_15464(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHostNameFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHostNameStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class HostName(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(hostName: String) : this(newHostName0(hostName))
    val iPInformation: windows.networking.connectivity.IPInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHostName_6(ptr, out.ptr))
        out.value?.let { windows.networking.connectivity.IPInformation(it) }
    }
    val rawName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHostName_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHostName_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val canonicalName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHostName_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHostName_10(ptr, out.ptr))
        out.value
    }
    fun isEqual(hostName: windows.networking.HostName?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHostName_11(ptr, hostName?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_15464(query(this@HostName.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbf8ecaadu, 0xed96u, 0x49a7u, 0x9084d416cae88dcbuL)
        fun compare(value1: String, value2: String): Int = memScoped {
            val h0 = hstringOf(value1)
            val h1 = hstringOf(value2)
            val out = alloc<IntVar>()
            checkHresult(abiIHostNameStatics_6(factory("Windows.Networking.HostName", guidOf(0xf68cd4bfu, 0xa388u, 0x4e8bu, 0x91ea54dd6dd901c0uL)), h0, h1, out.ptr))
            out.value
        }
    
    }
}

private fun newHostName0(hostName: String): COpaquePointer = memScoped {
    val h0 = hstringOf(hostName)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHostNameFactory_6(factory("Windows.Networking.HostName", guidOf(0x458c23edu, 0x712fu, 0x4576u, 0xadf1c20b2c643558uL)), h0, out.ptr))
    out.value!!
}

object HostNameSortOptions {
    const val None: Int = 0
    const val OptimizeForLongConnections: Int = 2
}

object HostNameType {
    const val DomainName: Int = 0
    const val Ipv4: Int = 1
    const val Ipv6: Int = 2
    const val Bluetooth: Int = 3
}

