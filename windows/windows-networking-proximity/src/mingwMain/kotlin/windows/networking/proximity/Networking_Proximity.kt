@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.networking.proximity

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIConnectionRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ConnectionRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val peerInformation: windows.networking.proximity.PeerInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConnectionRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.networking.proximity.PeerInformation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeb6891aeu, 0x4f1eu, 0x4c66u, 0xbd0d46924a942e08uL)
    }
}

object PeerDiscoveryTypes {
    const val None: Int = 0
    const val Browse: Int = 1
    const val Triggered: Int = 2
}

private fun abiIPeerFinderStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPeerFinderStatics_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPeerFinderStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPeerFinderStatics_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPeerFinderStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPeerFinderStatics_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPeerFinderStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPeerFinderStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPeerFinderStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMap_String_String: CValue<GUID> get() = guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)

private fun abiIMap_2_6_16154(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_7_16155(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8_16156(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IMapView_String_String: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)

private fun abiIMapView_2_6_16157(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_16158(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_16159(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_16157(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_16158(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_16159(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)
    }
}

private fun abiIMap_2_9_16160(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10_16161(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMap_2_11_16162(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_16163(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IMap_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_16154(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_16155(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_16156(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.networking.proximity.IMapView_String_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_16160(ptr, out.ptr))
        out.value?.let { windows.networking.proximity.IMapView_String_String(it) }
    }
    fun insert(key: String, value0: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val h1 = hstringOf(value0)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_16161(ptr, h0, h1, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_16162(ptr, h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_16163(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)
    }
}

private fun abiIPeerFinderStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPeerFinderStatics_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPeerFinderStatics_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPeerFinderStatics_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IAsyncOperation_IVectorView_PeerInformation: CValue<GUID> get() = guidOf(0xa36ec4bcu, 0x607au, 0x5180u, 0xa7854042f8795c8buL)

private fun abiIPeerFinderStatics_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVectorView_1_6_16169(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_16170(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_PeerInformation(ptr: COpaquePointer) : ComVector<windows.networking.proximity.PeerInformation?>(ptr) {
    override operator fun get(index: UInt): windows.networking.proximity.PeerInformation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_16169(ptr, index, out.ptr))
        out.value?.let { windows.networking.proximity.PeerInformation(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_16170(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x948f92bcu, 0x2a05u, 0x5c80u, 0x95f296fe345852ccuL)
    }
}

val IID_IAsyncOperation_StreamSocket: CValue<GUID> get() = guidOf(0xfb3e3d3cu, 0x6fe5u, 0x5e27u, 0xa132902247e2a93euL)

private fun abiIPeerFinderStatics_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPeerFinderStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPeerFinderStatics2_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPeerFinderStatics2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPeerFinderStatics2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPeerFinderStatics2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PeerFinder(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        var allowBluetooth: Boolean
            get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIPeerFinderStatics_6(factory("Windows.Networking.Proximity.PeerFinder", guidOf(0x914b3b61u, 0xf6e1u, 0x47c4u, 0xa14c148a1903d0c6uL)), out.ptr))
            out.value.toInt() != 0
        }
            set(value) = memScoped {
                checkHresult(abiIPeerFinderStatics_7(factory("Windows.Networking.Proximity.PeerFinder", guidOf(0x914b3b61u, 0xf6e1u, 0x47c4u, 0xa14c148a1903d0c6uL)), (if (value) 1 else 0).toUByte()))
            }
    
        var allowInfrastructure: Boolean
            get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIPeerFinderStatics_8(factory("Windows.Networking.Proximity.PeerFinder", guidOf(0x914b3b61u, 0xf6e1u, 0x47c4u, 0xa14c148a1903d0c6uL)), out.ptr))
            out.value.toInt() != 0
        }
            set(value) = memScoped {
                checkHresult(abiIPeerFinderStatics_9(factory("Windows.Networking.Proximity.PeerFinder", guidOf(0x914b3b61u, 0xf6e1u, 0x47c4u, 0xa14c148a1903d0c6uL)), (if (value) 1 else 0).toUByte()))
            }
    
        var allowWiFiDirect: Boolean
            get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIPeerFinderStatics_10(factory("Windows.Networking.Proximity.PeerFinder", guidOf(0x914b3b61u, 0xf6e1u, 0x47c4u, 0xa14c148a1903d0c6uL)), out.ptr))
            out.value.toInt() != 0
        }
            set(value) = memScoped {
                checkHresult(abiIPeerFinderStatics_11(factory("Windows.Networking.Proximity.PeerFinder", guidOf(0x914b3b61u, 0xf6e1u, 0x47c4u, 0xa14c148a1903d0c6uL)), (if (value) 1 else 0).toUByte()))
            }
    
        var displayName: String
            get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPeerFinderStatics_12(factory("Windows.Networking.Proximity.PeerFinder", guidOf(0x914b3b61u, 0xf6e1u, 0x47c4u, 0xa14c148a1903d0c6uL)), out.ptr))
            takeHstring(out.value)
        }
            set(value) = memScoped {
                val h0 = hstringOf(value)
                checkHresult(abiIPeerFinderStatics_13(factory("Windows.Networking.Proximity.PeerFinder", guidOf(0x914b3b61u, 0xf6e1u, 0x47c4u, 0xa14c148a1903d0c6uL)), h0))
            }
    
        val supportedDiscoveryTypes: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIPeerFinderStatics_14(factory("Windows.Networking.Proximity.PeerFinder", guidOf(0x914b3b61u, 0xf6e1u, 0x47c4u, 0xa14c148a1903d0c6uL)), out.ptr))
            out.value
        }
    
        val alternateIdentities: windows.networking.proximity.IMap_String_String? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPeerFinderStatics_15(factory("Windows.Networking.Proximity.PeerFinder", guidOf(0x914b3b61u, 0xf6e1u, 0x47c4u, 0xa14c148a1903d0c6uL)), out.ptr))
            out.value?.let { windows.networking.proximity.IMap_String_String(it) }
        }
    
        fun start(): Unit = memScoped {
            checkHresult(abiIPeerFinderStatics_16(factory("Windows.Networking.Proximity.PeerFinder", guidOf(0x914b3b61u, 0xf6e1u, 0x47c4u, 0xa14c148a1903d0c6uL))))
            Unit
        }
    
        fun start(peerMessage: String): Unit = memScoped {
            val h0 = hstringOf(peerMessage)
            checkHresult(abiIPeerFinderStatics_17(factory("Windows.Networking.Proximity.PeerFinder", guidOf(0x914b3b61u, 0xf6e1u, 0x47c4u, 0xa14c148a1903d0c6uL)), h0))
            Unit
        }
    
        fun stop(): Unit = memScoped {
            checkHresult(abiIPeerFinderStatics_18(factory("Windows.Networking.Proximity.PeerFinder", guidOf(0x914b3b61u, 0xf6e1u, 0x47c4u, 0xa14c148a1903d0c6uL))))
            Unit
        }
    
        fun onTriggeredConnectionStateChanged(handler: (Inspectable?, windows.networking.proximity.TriggeredConnectionStateChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Networking.Proximity.PeerFinder", guidOf(0x914b3b61u, 0xf6e1u, 0x47c4u, 0xa14c148a1903d0c6uL)), 19, 20, delegate2(guidOf(0x2e5ad6fau, 0x3ca6u, 0x5518u, 0xbd4dfefc4535580euL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.networking.proximity.TriggeredConnectionStateChangedEventArgs(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onConnectionRequested(handler: (Inspectable?, windows.networking.proximity.ConnectionRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Networking.Proximity.PeerFinder", guidOf(0x914b3b61u, 0xf6e1u, 0x47c4u, 0xa14c148a1903d0c6uL)), 21, 22, delegate2(guidOf(0x512c383cu, 0x8b29u, 0x5079u, 0x953e8dee8f8a8224uL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.networking.proximity.ConnectionRequestedEventArgs(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        suspend fun findAllPeersAsync(): windows.networking.proximity.IVectorView_PeerInformation? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPeerFinderStatics_23(factory("Windows.Networking.Proximity.PeerFinder", guidOf(0x914b3b61u, 0xf6e1u, 0x47c4u, 0xa14c148a1903d0c6uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xecf90f2cu, 0xe3f4u, 0x5b62u, 0xa0668b9c818fd41auL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.networking.proximity.IVectorView_PeerInformation(it) }
                }
            }
        }
    
        suspend fun connectAsync(peerInformation: windows.networking.proximity.PeerInformation?): windows.networking.sockets.StreamSocket? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPeerFinderStatics_24(factory("Windows.Networking.Proximity.PeerFinder", guidOf(0x914b3b61u, 0xf6e1u, 0x47c4u, 0xa14c148a1903d0c6uL)), peerInformation?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x71b5d99eu, 0x3854u, 0x5e9au, 0xb4dcd1b58bf198fcuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.networking.sockets.StreamSocket(it) }
                }
            }
        }
    
        var role: Int
            get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIPeerFinderStatics2_6(factory("Windows.Networking.Proximity.PeerFinder", guidOf(0xd6e73c65u, 0xfdd0u, 0x4b0bu, 0x9312866408935d82uL)), out.ptr))
            out.value
        }
            set(value) = memScoped {
                checkHresult(abiIPeerFinderStatics2_7(factory("Windows.Networking.Proximity.PeerFinder", guidOf(0xd6e73c65u, 0xfdd0u, 0x4b0bu, 0x9312866408935d82uL)), value))
            }
    
        var discoveryData: windows.storage.streams.IBuffer?
            get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPeerFinderStatics2_8(factory("Windows.Networking.Proximity.PeerFinder", guidOf(0xd6e73c65u, 0xfdd0u, 0x4b0bu, 0x9312866408935d82uL)), out.ptr))
            out.value?.let { windows.storage.streams.IBuffer(it) }
        }
            set(value) = memScoped {
                val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                checkHresult(abiIPeerFinderStatics2_9(factory("Windows.Networking.Proximity.PeerFinder", guidOf(0xd6e73c65u, 0xfdd0u, 0x4b0bu, 0x9312866408935d82uL)), q0))
            }
    
        fun createWatcher(): windows.networking.proximity.PeerWatcher? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPeerFinderStatics2_10(factory("Windows.Networking.Proximity.PeerFinder", guidOf(0xd6e73c65u, 0xfdd0u, 0x4b0bu, 0x9312866408935d82uL)), out.ptr))
            out.value?.let { windows.networking.proximity.PeerWatcher(it) }
        }
    
    }
}

private fun abiIPeerInformation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPeerInformation3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPeerInformation3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPeerInformationWithHostAndService_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPeerInformationWithHostAndService_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PeerInformation(ptr: COpaquePointer) : Inspectable(ptr) {
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPeerInformation_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPeerInformation3_6(query(this@PeerInformation.ptr, guidOf(0xb20f612au, 0xdbd0u, 0x40f8u, 0x95bd2d4209c7836fuL)), out.ptr))
        takeHstring(out.value)
    }
    val discoveryData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPeerInformation3_7(query(this@PeerInformation.ptr, guidOf(0xb20f612au, 0xdbd0u, 0x40f8u, 0x95bd2d4209c7836fuL)), out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val hostName: windows.networking.HostName? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPeerInformationWithHostAndService_6(query(this@PeerInformation.ptr, guidOf(0xecc7ccadu, 0x1b70u, 0x4e8bu, 0x92dbbbe781419308uL)), out.ptr))
        out.value?.let { windows.networking.HostName(it) }
    }
    val serviceName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPeerInformationWithHostAndService_7(query(this@PeerInformation.ptr, guidOf(0xecc7ccadu, 0x1b70u, 0x4e8bu, 0x92dbbbe781419308uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20024f08u, 0x9fffu, 0x45f4u, 0xb6e9408b2ebef373uL)
    }
}

object PeerRole {
    const val Peer: Int = 0
    const val Host: Int = 1
    const val Client: Int = 2
}

private fun abiIPeerWatcher_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPeerWatcher_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPeerWatcher_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class PeerWatcher(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onAdded(handler: (windows.networking.proximity.PeerWatcher?, windows.networking.proximity.PeerInformation?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xad674bbfu, 0x6281u, 0x5943u, 0x9772e0fd7664d4e1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.proximity.PeerWatcher(it) }
            val p1 = lent(a1) { windows.networking.proximity.PeerInformation(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onRemoved(handler: (windows.networking.proximity.PeerWatcher?, windows.networking.proximity.PeerInformation?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xad674bbfu, 0x6281u, 0x5943u, 0x9772e0fd7664d4e1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.proximity.PeerWatcher(it) }
            val p1 = lent(a1) { windows.networking.proximity.PeerInformation(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUpdated(handler: (windows.networking.proximity.PeerWatcher?, windows.networking.proximity.PeerInformation?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xad674bbfu, 0x6281u, 0x5943u, 0x9772e0fd7664d4e1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.proximity.PeerWatcher(it) }
            val p1 = lent(a1) { windows.networking.proximity.PeerInformation(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onEnumerationCompleted(handler: (windows.networking.proximity.PeerWatcher?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xf4979ea1u, 0x7e06u, 0x50a8u, 0x88dc3f29524e4fdbuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.proximity.PeerWatcher(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onStopped(handler: (windows.networking.proximity.PeerWatcher?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0xf4979ea1u, 0x7e06u, 0x50a8u, 0x88dc3f29524e4fdbuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.proximity.PeerWatcher(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPeerWatcher_16(ptr, out.ptr))
        out.value
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIPeerWatcher_17(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIPeerWatcher_18(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3cee21f8u, 0x2fa6u, 0x4679u, 0x969103c94a420f34uL)
    }
}

object PeerWatcherStatus {
    const val Created: Int = 0
    const val Started: Int = 1
    const val EnumerationCompleted: Int = 2
    const val Stopping: Int = 3
    const val Stopped: Int = 4
    const val Aborted: Int = 5
}

private fun abiIProximityDevice_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIProximityDevice_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIProximityDevice_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIProximityDevice_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIProximityDevice_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIProximityDevice_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIProximityDevice_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIProximityDevice_13(self: COpaquePointer?, a0: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIProximityDevice_14(self: COpaquePointer?, a0: Long): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIProximityDevice_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProximityDevice_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProximityDevice_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProximityDeviceStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProximityDeviceStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProximityDeviceStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ProximityDevice(ptr: COpaquePointer) : Inspectable(ptr) {
    fun subscribeForMessage(messageType: String, messageReceivedHandler: (windows.networking.proximity.ProximityDevice?, windows.networking.proximity.ProximityMessage?) -> Unit): Long = memScoped {
        val h0 = hstringOf(messageType)
        val d1 = delegate2(guidOf(0xefab0782u, 0xf6e2u, 0x4675u, 0xa045d8e320c24808uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.proximity.ProximityDevice(it) }
            val p1 = lent(a1) { windows.networking.proximity.ProximityMessage(it) }
            messageReceivedHandler(p0, p1)
            p0?.release()
            p1?.release()
        }
        defer { releaseRef(d1) }
        val out = alloc<LongVar>()
        checkHresult(abiIProximityDevice_6(ptr, h0, d1, out.ptr))
        out.value
    }
    fun publishMessage(messageType: String, message: String): Long = memScoped {
        val h0 = hstringOf(messageType)
        val h1 = hstringOf(message)
        val out = alloc<LongVar>()
        checkHresult(abiIProximityDevice_7(ptr, h0, h1, out.ptr))
        out.value
    }
    fun publishMessage(messageType: String, message: String, messageTransmittedHandler: (windows.networking.proximity.ProximityDevice?, Long) -> Unit): Long = memScoped {
        val h0 = hstringOf(messageType)
        val h1 = hstringOf(message)
        val d2 = delegate2(guidOf(0xefaa0b4au, 0xf6e2u, 0x4d7du, 0x856c78fc8efc021euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.proximity.ProximityDevice(it) }
            messageTransmittedHandler(p0, a1)
            p0?.release()
        }
        defer { releaseRef(d2) }
        val out = alloc<LongVar>()
        checkHresult(abiIProximityDevice_8(ptr, h0, h1, d2, out.ptr))
        out.value
    }
    fun publishBinaryMessage(messageType: String, message: Inspectable?): Long = memScoped {
        val h0 = hstringOf(messageType)
        val q1 = message?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        val out = alloc<LongVar>()
        checkHresult(abiIProximityDevice_9(ptr, h0, q1, out.ptr))
        out.value
    }
    fun publishBinaryMessage(messageType: String, message: Inspectable?, messageTransmittedHandler: (windows.networking.proximity.ProximityDevice?, Long) -> Unit): Long = memScoped {
        val h0 = hstringOf(messageType)
        val q1 = message?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        val d2 = delegate2(guidOf(0xefaa0b4au, 0xf6e2u, 0x4d7du, 0x856c78fc8efc021euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.proximity.ProximityDevice(it) }
            messageTransmittedHandler(p0, a1)
            p0?.release()
        }
        defer { releaseRef(d2) }
        val out = alloc<LongVar>()
        checkHresult(abiIProximityDevice_10(ptr, h0, q1, d2, out.ptr))
        out.value
    }
    fun publishUriMessage(message: windows.foundation.Uri?): Long = memScoped {
        val out = alloc<LongVar>()
        checkHresult(abiIProximityDevice_11(ptr, message?.ptr, out.ptr))
        out.value
    }
    fun publishUriMessage(message: windows.foundation.Uri?, messageTransmittedHandler: (windows.networking.proximity.ProximityDevice?, Long) -> Unit): Long = memScoped {
        val d1 = delegate2(guidOf(0xefaa0b4au, 0xf6e2u, 0x4d7du, 0x856c78fc8efc021euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.proximity.ProximityDevice(it) }
            messageTransmittedHandler(p0, a1)
            p0?.release()
        }
        defer { releaseRef(d1) }
        val out = alloc<LongVar>()
        checkHresult(abiIProximityDevice_12(ptr, message?.ptr, d1, out.ptr))
        out.value
    }
    fun stopSubscribingForMessage(subscriptionId: Long): Unit = memScoped {
        checkHresult(abiIProximityDevice_13(ptr, subscriptionId))
        Unit
    }
    fun stopPublishingMessage(messageId: Long): Unit = memScoped {
        checkHresult(abiIProximityDevice_14(ptr, messageId))
        Unit
    }
    fun onDeviceArrived(handler: (windows.networking.proximity.ProximityDevice?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 15, 16, delegate1(guidOf(0xefa9da69u, 0xf6e1u, 0x49c9u, 0xa49e8e0fc58fb911uL)) { a0 ->
            val p0 = lent(a0) { windows.networking.proximity.ProximityDevice(it) }
            handler(p0)
            p0?.release()
        })
    }
    fun onDeviceDeparted(handler: (windows.networking.proximity.ProximityDevice?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 17, 18, delegate1(guidOf(0xefa9da69u, 0xf6e2u, 0x49c9u, 0xa49e8e0fc58fb911uL)) { a0 ->
            val p0 = lent(a0) { windows.networking.proximity.ProximityDevice(it) }
            handler(p0)
            p0?.release()
        })
    }
    val maxMessageBytes: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIProximityDevice_19(ptr, out.ptr))
        out.value
    }
    val bitsPerSecond: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIProximityDevice_20(ptr, out.ptr))
        out.value
    }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProximityDevice_21(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xefa8a552u, 0xf6e1u, 0x4329u, 0xa0fcab6b0fd28262uL)
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIProximityDeviceStatics_6(factory("Windows.Networking.Proximity.ProximityDevice", guidOf(0x914ba01du, 0xf6e1u, 0x47c4u, 0xa14c148a1903d0c6uL)), out.ptr))
            takeHstring(out.value)
        }
    
        fun getDefault(): windows.networking.proximity.ProximityDevice? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIProximityDeviceStatics_7(factory("Windows.Networking.Proximity.ProximityDevice", guidOf(0x914ba01du, 0xf6e1u, 0x47c4u, 0xa14c148a1903d0c6uL)), out.ptr))
            out.value?.let { windows.networking.proximity.ProximityDevice(it) }
        }
    
        fun fromId(deviceId: String): windows.networking.proximity.ProximityDevice? = memScoped {
            val h0 = hstringOf(deviceId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIProximityDeviceStatics_8(factory("Windows.Networking.Proximity.ProximityDevice", guidOf(0x914ba01du, 0xf6e1u, 0x47c4u, 0xa14c148a1903d0c6uL)), h0, out.ptr))
            out.value?.let { windows.networking.proximity.ProximityDevice(it) }
        }
    
    }
}

private fun abiIProximityMessage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProximityMessage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProximityMessage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProximityMessage_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ProximityMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    val messageType: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProximityMessage_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val subscriptionId: Long get() = memScoped {
        val out = alloc<LongVar>()
        checkHresult(abiIProximityMessage_7(ptr, out.ptr))
        out.value
    }
    val data: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProximityMessage_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val dataAsString: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProximityMessage_9(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xefab0782u, 0xf6e1u, 0x4675u, 0xa045d8e320c24808uL)
    }
}

object TriggeredConnectState {
    const val PeerFound: Int = 0
    const val Listening: Int = 1
    const val Connecting: Int = 2
    const val Completed: Int = 3
    const val Canceled: Int = 4
    const val Failed: Int = 5
}

private fun abiITriggeredConnectionStateChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITriggeredConnectionStateChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITriggeredConnectionStateChangedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TriggeredConnectionStateChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITriggeredConnectionStateChangedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiITriggeredConnectionStateChangedEventArgs_7(ptr, out.ptr))
        out.value
    }
    val socket: windows.networking.sockets.StreamSocket? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITriggeredConnectionStateChangedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.networking.sockets.StreamSocket(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc6a780adu, 0xf6e1u, 0x4d54u, 0x96e233f620bca88auL)
    }
}

