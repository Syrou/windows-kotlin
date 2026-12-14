@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.system.remotesystems

import kotlinx.cinterop.*
import windows.runtime.*

class IRemoteSystemFilter(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4a3ba9e4u, 0x99ebu, 0x45ebu, 0xba160367728ff374uL)
    }
}

private fun abiIKnownRemoteSystemCapabilitiesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownRemoteSystemCapabilitiesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownRemoteSystemCapabilitiesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownRemoteSystemCapabilitiesStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KnownRemoteSystemCapabilities(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val appService: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownRemoteSystemCapabilitiesStatics_6(factory("Windows.System.RemoteSystems.KnownRemoteSystemCapabilities", guidOf(0x8108e380u, 0x7f8au, 0x44e4u, 0x92cd03b6469b94a3uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val launchUri: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownRemoteSystemCapabilitiesStatics_7(factory("Windows.System.RemoteSystems.KnownRemoteSystemCapabilities", guidOf(0x8108e380u, 0x7f8au, 0x44e4u, 0x92cd03b6469b94a3uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val remoteSession: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownRemoteSystemCapabilitiesStatics_8(factory("Windows.System.RemoteSystems.KnownRemoteSystemCapabilities", guidOf(0x8108e380u, 0x7f8au, 0x44e4u, 0x92cd03b6469b94a3uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val spatialEntity: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownRemoteSystemCapabilitiesStatics_9(factory("Windows.System.RemoteSystems.KnownRemoteSystemCapabilities", guidOf(0x8108e380u, 0x7f8au, 0x44e4u, 0x92cd03b6469b94a3uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIRemoteSystem_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystem_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystem_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystem_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystem2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIRemoteSystem2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRemoteSystem3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystem3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystem4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_RemoteSystemApp: CValue<GUID> get() = guidOf(0x40011f82u, 0xe7e8u, 0x5a96u, 0xb767399c6a4be101uL)

private fun abiIVectorView_1_6_20186(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_20187(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_RemoteSystemApp(ptr: COpaquePointer) : ComVector<windows.system.remotesystems.RemoteSystemApp?>(ptr) {
    override operator fun get(index: UInt): windows.system.remotesystems.RemoteSystemApp? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_20186(ptr, index, out.ptr))
        out.value?.let { windows.system.remotesystems.RemoteSystemApp(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_20187(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40011f82u, 0xe7e8u, 0x5a96u, 0xb767399c6a4be101uL)
    }
}

private fun abiIRemoteSystem5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystem6_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_RemoteSystem: CValue<GUID> get() = guidOf(0xd39f546u, 0xecau, 0x5236u, 0xa5ca7e3660658462uL)

private fun abiIRemoteSystemStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRemoteSystemStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_IRemoteSystemFilter: CValue<GUID> get() = guidOf(0x13966c92u, 0xa8deu, 0x50c0u, 0xb16b00c2c48f5f37uL)

val IID_IIterator_IRemoteSystemFilter: CValue<GUID> get() = guidOf(0x6a2c5aefu, 0x9f30u, 0x58aeu, 0xa6cb9ac9c8092a41uL)

private fun abiIIterator_1_6_20192(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_20193(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_20194(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_IRemoteSystemFilter(ptr: COpaquePointer) : ComIterator<windows.system.remotesystems.IRemoteSystemFilter?>(ptr) {
    override val current: windows.system.remotesystems.IRemoteSystemFilter? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_20192(ptr, out.ptr))
        out.value?.let { windows.system.remotesystems.IRemoteSystemFilter(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_20193(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_20194(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6a2c5aefu, 0x9f30u, 0x58aeu, 0xa6cb9ac9c8092a41uL)
    }
}

private fun abiIIterable_1_6_20195(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_IRemoteSystemFilter(ptr: COpaquePointer) : ComIterable<windows.system.remotesystems.IRemoteSystemFilter?>(ptr) {
    override fun first(): windows.system.remotesystems.IIterator_IRemoteSystemFilter? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_20195(ptr, out.ptr))
        out.value?.let { windows.system.remotesystems.IIterator_IRemoteSystemFilter(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13966c92u, 0xa8deu, 0x50c0u, 0xb16b00c2c48f5f37uL)
    }
}

private fun abiIRemoteSystemStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_RemoteSystemAccessStatus: CValue<GUID> get() = guidOf(0xd76da678u, 0xdd76u, 0x5460u, 0x8745915b4410c905uL)

private fun abiIRemoteSystemStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemStatics2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRemoteSystemStatics3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRemoteSystemStatics3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class RemoteSystem(ptr: COpaquePointer) : Inspectable(ptr) {
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystem_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystem_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val kind: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystem_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRemoteSystem_9(ptr, out.ptr))
        out.value
    }
    val isAvailableByProximity: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRemoteSystem_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isAvailableBySpatialProximity: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRemoteSystem2_6(query(this@RemoteSystem.ptr, guidOf(0x9dfe4ecu, 0xfb8bu, 0x4a08u, 0xa7586876435d769euL)), out.ptr))
        out.value.toInt() != 0
    }
    suspend fun getCapabilitySupportedAsync(capabilityName: String): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(capabilityName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRemoteSystem2_7(query(this@RemoteSystem.ptr, guidOf(0x9dfe4ecu, 0xfb8bu, 0x4a08u, 0xa7586876435d769euL)), h0, out.ptr))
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
    val manufacturerDisplayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystem3_6(query(this@RemoteSystem.ptr, guidOf(0x72b4b495u, 0xb7c6u, 0x40beu, 0x831b73562f12ffa8uL)), out.ptr))
        takeHstring(out.value)
    }
    val modelDisplayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystem3_7(query(this@RemoteSystem.ptr, guidOf(0x72b4b495u, 0xb7c6u, 0x40beu, 0x831b73562f12ffa8uL)), out.ptr))
        takeHstring(out.value)
    }
    val platform: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRemoteSystem4_6(query(this@RemoteSystem.ptr, guidOf(0xf164ffe5u, 0xb987u, 0x4ca5u, 0x9926fa0438be6273uL)), out.ptr))
        out.value
    }
    val apps: windows.system.remotesystems.IVectorView_RemoteSystemApp? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystem5_6(query(this@RemoteSystem.ptr, guidOf(0xeb2ad723u, 0xe5e2u, 0x4ae2u, 0xa7a7a1097a098e90uL)), out.ptr))
        out.value?.let { windows.system.remotesystems.IVectorView_RemoteSystemApp(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystem6_6(query(this@RemoteSystem.ptr, guidOf(0xd4cda942u, 0xc027u, 0x533eu, 0x93843a19b4f7eef3uL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xed5838cdu, 0x1e10u, 0x4a8cu, 0xb4a64e5fd6f97721uL)
        suspend fun findByHostNameAsync(hostName: windows.networking.HostName?): windows.system.remotesystems.RemoteSystem? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIRemoteSystemStatics_6(factory("Windows.System.RemoteSystems.RemoteSystem", guidOf(0xa485b392u, 0xff2bu, 0x4b47u, 0xbe62743f2f140f30uL)), hostName?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x3a0b522du, 0x98d0u, 0x5d34u, 0xace62c7346613f1duL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.system.remotesystems.RemoteSystem(it) }
                }
            }
        }
    
        fun createWatcher(): windows.system.remotesystems.RemoteSystemWatcher? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRemoteSystemStatics_7(factory("Windows.System.RemoteSystems.RemoteSystem", guidOf(0xa485b392u, 0xff2bu, 0x4b47u, 0xbe62743f2f140f30uL)), out.ptr))
            out.value?.let { windows.system.remotesystems.RemoteSystemWatcher(it) }
        }
    
        fun createWatcher(filters: Inspectable?): windows.system.remotesystems.RemoteSystemWatcher? = memScoped {
            val q0 = filters?.let { query(it.ptr, guidOf(0x13966c92u, 0xa8deu, 0x50c0u, 0xb16b00c2c48f5f37uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRemoteSystemStatics_8(factory("Windows.System.RemoteSystems.RemoteSystem", guidOf(0xa485b392u, 0xff2bu, 0x4b47u, 0xbe62743f2f140f30uL)), q0, out.ptr))
            out.value?.let { windows.system.remotesystems.RemoteSystemWatcher(it) }
        }
    
        suspend fun requestAccessAsync(): Int {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIRemoteSystemStatics_9(factory("Windows.System.RemoteSystems.RemoteSystem", guidOf(0xa485b392u, 0xff2bu, 0x4b47u, 0xbe62743f2f140f30uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x543a221du, 0xef39u, 0x57f5u, 0x9741b052dbc29249uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        fun isAuthorizationKindEnabled(kind: Int): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIRemoteSystemStatics2_6(factory("Windows.System.RemoteSystems.RemoteSystem", guidOf(0xc98edcau, 0x6f99u, 0x4c52u, 0xa272ea4f36471744uL)), kind, out.ptr))
            out.value.toInt() != 0
        }
    
        fun createWatcherForUser(user: windows.system.User?): windows.system.remotesystems.RemoteSystemWatcher? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRemoteSystemStatics3_6(factory("Windows.System.RemoteSystems.RemoteSystem", guidOf(0x9995f16fu, 0xb3cu, 0x5ac5u, 0xb325cc73f437dfcduL)), user?.ptr, out.ptr))
            out.value?.let { windows.system.remotesystems.RemoteSystemWatcher(it) }
        }
    
        fun createWatcherForUser(user: windows.system.User?, filters: Inspectable?): windows.system.remotesystems.RemoteSystemWatcher? = memScoped {
            val q1 = filters?.let { query(it.ptr, guidOf(0x13966c92u, 0xa8deu, 0x50c0u, 0xb16b00c2c48f5f37uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRemoteSystemStatics3_7(factory("Windows.System.RemoteSystems.RemoteSystem", guidOf(0x9995f16fu, 0xb3cu, 0x5ac5u, 0xb325cc73f437dfcduL)), user?.ptr, q1, out.ptr))
            out.value?.let { windows.system.remotesystems.RemoteSystemWatcher(it) }
        }
    
    }
}

object RemoteSystemAccessStatus {
    const val Unspecified: Int = 0
    const val Allowed: Int = 1
    const val DeniedByUser: Int = 2
    const val DeniedBySystem: Int = 3
}

private fun abiIRemoteSystemAddedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RemoteSystemAddedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val remoteSystem: windows.system.remotesystems.RemoteSystem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemAddedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.system.remotesystems.RemoteSystem(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f39560fu, 0xe534u, 0x4697u, 0x88367abea151516euL)
    }
}

private fun abiIRemoteSystemApp_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemApp_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemApp_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemApp_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_String: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)

private fun abiIMapView_2_6_20206(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_20207(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_20208(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_20206(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_20207(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_20208(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)
    }
}

private fun abiIRemoteSystemApp_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemApp2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemApp2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RemoteSystemApp(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemApp_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemApp_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isAvailableByProximity: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRemoteSystemApp_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isAvailableBySpatialProximity: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRemoteSystemApp_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val attributes: windows.system.remotesystems.IMapView_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemApp_10(ptr, out.ptr))
        out.value?.let { windows.system.remotesystems.IMapView_String_String(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemApp2_6(query(this@RemoteSystemApp.ptr, guidOf(0x6369bf15u, 0xa96u, 0x577au, 0x8ff6c35904dfa8f3uL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    val connectionToken: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemApp2_7(query(this@RemoteSystemApp.ptr, guidOf(0x6369bf15u, 0xa96u, 0x577au, 0x8ff6c35904dfa8f3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80e5bcbdu, 0xd54du, 0x41b1u, 0x9b166810a871ed4fuL)
    }
}

private fun abiIRemoteSystemAppRegistration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMap_String_String: CValue<GUID> get() = guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)

private fun abiIMap_2_6_20213(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_7_20214(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8_20215(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_9_20216(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10_20217(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMap_2_11_20218(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_20219(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IMap_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_20213(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_20214(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_20215(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.system.remotesystems.IMapView_String_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_20216(ptr, out.ptr))
        out.value?.let { windows.system.remotesystems.IMapView_String_String(it) }
    }
    fun insert(key: String, value0: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val h1 = hstringOf(value0)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_20217(ptr, h0, h1, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_20218(ptr, h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_20219(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)
    }
}

private fun abiIRemoteSystemAppRegistration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemAppRegistration_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemAppRegistrationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemAppRegistrationStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class RemoteSystemAppRegistration(ptr: COpaquePointer) : Inspectable(ptr) {
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemAppRegistration_6(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    val attributes: windows.system.remotesystems.IMap_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemAppRegistration_7(ptr, out.ptr))
        out.value?.let { windows.system.remotesystems.IMap_String_String(it) }
    }
    suspend fun saveAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRemoteSystemAppRegistration_8(ptr, out.ptr))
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

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb47947b5u, 0x7035u, 0x4a5au, 0xb8df962d8f8431f4uL)
        fun getDefault(): windows.system.remotesystems.RemoteSystemAppRegistration? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRemoteSystemAppRegistrationStatics_6(factory("Windows.System.RemoteSystems.RemoteSystemAppRegistration", guidOf(0x1b99840u, 0xcfd2u, 0x453fu, 0xae25c2539f086afduL)), out.ptr))
            out.value?.let { windows.system.remotesystems.RemoteSystemAppRegistration(it) }
        }
    
        fun getForUser(user: windows.system.User?): windows.system.remotesystems.RemoteSystemAppRegistration? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRemoteSystemAppRegistrationStatics_7(factory("Windows.System.RemoteSystems.RemoteSystemAppRegistration", guidOf(0x1b99840u, 0xcfd2u, 0x453fu, 0xae25c2539f086afduL)), user?.ptr, out.ptr))
            out.value?.let { windows.system.remotesystems.RemoteSystemAppRegistration(it) }
        }
    
    }
}

object RemoteSystemAuthorizationKind {
    const val SameUser: Int = 0
    const val Anonymous: Int = 1
    const val SameFamily: Int = 2
}

private fun abiIRemoteSystemAuthorizationKindFilter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemAuthorizationKindFilterFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class RemoteSystemAuthorizationKindFilter(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(remoteSystemAuthorizationKind: Int) : this(newRemoteSystemAuthorizationKindFilter0(remoteSystemAuthorizationKind))
    val remoteSystemAuthorizationKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRemoteSystemAuthorizationKindFilter_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b0dde8eu, 0x4d0u, 0x40f4u, 0xa27fc2acbbd6b734uL)
    }
}

private fun newRemoteSystemAuthorizationKindFilter0(remoteSystemAuthorizationKind: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIRemoteSystemAuthorizationKindFilterFactory_6(factory("Windows.System.RemoteSystems.RemoteSystemAuthorizationKindFilter", guidOf(0xad65df4du, 0xb66au, 0x45a4u, 0x81778caed75d9e5auL)), remoteSystemAuthorizationKind, out.ptr))
    out.value!!
}

private fun abiIRemoteSystemConnectionInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemConnectionInfoStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class RemoteSystemConnectionInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val isProximal: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRemoteSystemConnectionInfo_6(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23278bc3u, 0xd09u, 0x52cbu, 0x9c6aeed2940bee43uL)
        fun tryCreateFromAppServiceConnection(connection: windows.applicationmodel.appservice.AppServiceConnection?): windows.system.remotesystems.RemoteSystemConnectionInfo? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRemoteSystemConnectionInfoStatics_6(factory("Windows.System.RemoteSystems.RemoteSystemConnectionInfo", guidOf(0xac831e2du, 0x66c5u, 0x56d7u, 0xa4ce705d94925ad6uL)), connection?.ptr, out.ptr))
            out.value?.let { windows.system.remotesystems.RemoteSystemConnectionInfo(it) }
        }
    
    }
}

private fun abiIRemoteSystemConnectionRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemConnectionRequest2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemConnectionRequest3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemConnectionRequestStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRemoteSystemConnectionRequestStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRemoteSystemConnectionRequestStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIRemoteSystemConnectionRequestFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class RemoteSystemConnectionRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(remoteSystem: windows.system.remotesystems.RemoteSystem?) : this(newRemoteSystemConnectionRequest0(remoteSystem))
    val remoteSystem: windows.system.remotesystems.RemoteSystem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemConnectionRequest_6(ptr, out.ptr))
        out.value?.let { windows.system.remotesystems.RemoteSystem(it) }
    }
    val remoteSystemApp: windows.system.remotesystems.RemoteSystemApp? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemConnectionRequest2_6(query(this@RemoteSystemConnectionRequest.ptr, guidOf(0x12df6d6fu, 0xbffcu, 0x483au, 0x8abed34a6c19f92buL)), out.ptr))
        out.value?.let { windows.system.remotesystems.RemoteSystemApp(it) }
    }
    val connectionToken: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemConnectionRequest3_6(query(this@RemoteSystemConnectionRequest.ptr, guidOf(0xde86c3e7u, 0xc9ccu, 0x5a50u, 0xb8d9ba7b34bb8d0euL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84ed4104u, 0x8d5eu, 0x4d72u, 0x82387621576c7a67uL)
        fun createForApp(remoteSystemApp: windows.system.remotesystems.RemoteSystemApp?): windows.system.remotesystems.RemoteSystemConnectionRequest? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRemoteSystemConnectionRequestStatics_6(factory("Windows.System.RemoteSystems.RemoteSystemConnectionRequest", guidOf(0x86ca143du, 0x8214u, 0x425cu, 0x8932db49032d1306uL)), remoteSystemApp?.ptr, out.ptr))
            out.value?.let { windows.system.remotesystems.RemoteSystemConnectionRequest(it) }
        }
    
        fun createFromConnectionToken(connectionToken: String): windows.system.remotesystems.RemoteSystemConnectionRequest? = memScoped {
            val h0 = hstringOf(connectionToken)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRemoteSystemConnectionRequestStatics2_6(factory("Windows.System.RemoteSystems.RemoteSystemConnectionRequest", guidOf(0x460f1027u, 0x64ecu, 0x598eu, 0xa8004f2ee58def19uL)), h0, out.ptr))
            out.value?.let { windows.system.remotesystems.RemoteSystemConnectionRequest(it) }
        }
    
        fun createFromConnectionTokenForUser(user: windows.system.User?, connectionToken: String): windows.system.remotesystems.RemoteSystemConnectionRequest? = memScoped {
            val h1 = hstringOf(connectionToken)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRemoteSystemConnectionRequestStatics2_7(factory("Windows.System.RemoteSystems.RemoteSystemConnectionRequest", guidOf(0x460f1027u, 0x64ecu, 0x598eu, 0xa8004f2ee58def19uL)), user?.ptr, h1, out.ptr))
            out.value?.let { windows.system.remotesystems.RemoteSystemConnectionRequest(it) }
        }
    
    }
}

private fun newRemoteSystemConnectionRequest0(remoteSystem: windows.system.remotesystems.RemoteSystem?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIRemoteSystemConnectionRequestFactory_6(factory("Windows.System.RemoteSystems.RemoteSystemConnectionRequest", guidOf(0xaa0a0a20u, 0xbaebu, 0x4575u, 0xb530810bb9786334uL)), remoteSystem?.ptr, out.ptr))
    out.value!!
}

object RemoteSystemDiscoveryType {
    const val Any: Int = 0
    const val Proximal: Int = 1
    const val Cloud: Int = 2
    const val SpatiallyProximal: Int = 3
}

private fun abiIRemoteSystemDiscoveryTypeFilter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemDiscoveryTypeFilterFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class RemoteSystemDiscoveryTypeFilter(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(discoveryType: Int) : this(newRemoteSystemDiscoveryTypeFilter0(discoveryType))
    val remoteSystemDiscoveryType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRemoteSystemDiscoveryTypeFilter_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42d9041fu, 0xee5au, 0x43dau, 0xac6a6fee25460741uL)
    }
}

private fun newRemoteSystemDiscoveryTypeFilter0(discoveryType: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIRemoteSystemDiscoveryTypeFilterFactory_6(factory("Windows.System.RemoteSystems.RemoteSystemDiscoveryTypeFilter", guidOf(0x9f9eb993u, 0xc260u, 0x4161u, 0x92f29c021f23fe5duL)), discoveryType, out.ptr))
    out.value!!
}

class RemoteSystemEnumerationCompletedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc6e83d5fu, 0x4030u, 0x4354u, 0xa06014f1b22c545duL)
    }
}

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_20186(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_20187(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIRemoteSystemKindFilter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_20192(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_20193(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_20194(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.system.remotesystems.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_20195(ptr, out.ptr))
        out.value?.let { windows.system.remotesystems.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

private fun abiIRemoteSystemKindFilterFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class RemoteSystemKindFilter(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(remoteSystemKinds: Inspectable?) : this(newRemoteSystemKindFilter0(remoteSystemKinds))
    val remoteSystemKinds: windows.system.remotesystems.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemKindFilter_6(ptr, out.ptr))
        out.value?.let { windows.system.remotesystems.IVectorView_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38e1c9ecu, 0x22c3u, 0x4ef6u, 0x901abbb1c7aad4eduL)
    }
}

private fun newRemoteSystemKindFilter0(remoteSystemKinds: Inspectable?): COpaquePointer = memScoped {
    val q0 = remoteSystemKinds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIRemoteSystemKindFilterFactory_6(factory("Windows.System.RemoteSystems.RemoteSystemKindFilter", guidOf(0xa1fb18eeu, 0x99eau, 0x40bcu, 0x9a39c670aa804a28uL)), q0, out.ptr))
    out.value!!
}

private fun abiIRemoteSystemKindStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemKindStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemKindStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemKindStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemKindStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemKindStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemKindStatics2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemKindStatics2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RemoteSystemKinds(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val phone: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRemoteSystemKindStatics_6(factory("Windows.System.RemoteSystems.RemoteSystemKinds", guidOf(0xf6317633u, 0xab14u, 0x41d0u, 0x9553796aadb882dbuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val hub: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRemoteSystemKindStatics_7(factory("Windows.System.RemoteSystems.RemoteSystemKinds", guidOf(0xf6317633u, 0xab14u, 0x41d0u, 0x9553796aadb882dbuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val holographic: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRemoteSystemKindStatics_8(factory("Windows.System.RemoteSystems.RemoteSystemKinds", guidOf(0xf6317633u, 0xab14u, 0x41d0u, 0x9553796aadb882dbuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val desktop: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRemoteSystemKindStatics_9(factory("Windows.System.RemoteSystems.RemoteSystemKinds", guidOf(0xf6317633u, 0xab14u, 0x41d0u, 0x9553796aadb882dbuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val xbox: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRemoteSystemKindStatics_10(factory("Windows.System.RemoteSystems.RemoteSystemKinds", guidOf(0xf6317633u, 0xab14u, 0x41d0u, 0x9553796aadb882dbuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val iot: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRemoteSystemKindStatics2_6(factory("Windows.System.RemoteSystems.RemoteSystemKinds", guidOf(0xb9e3a3d0u, 0x466u, 0x4749u, 0x91e865f9d19a96a5uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val tablet: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRemoteSystemKindStatics2_7(factory("Windows.System.RemoteSystems.RemoteSystemKinds", guidOf(0xb9e3a3d0u, 0x466u, 0x4749u, 0x91e865f9d19a96a5uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val laptop: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRemoteSystemKindStatics2_8(factory("Windows.System.RemoteSystems.RemoteSystemKinds", guidOf(0xb9e3a3d0u, 0x466u, 0x4749u, 0x91e865f9d19a96a5uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

object RemoteSystemPlatform {
    const val Unknown: Int = 0
    const val Windows: Int = 1
    const val Android: Int = 2
    const val Ios: Int = 3
    const val Linux: Int = 4
}

private fun abiIRemoteSystemRemovedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RemoteSystemRemovedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val remoteSystemId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemRemovedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8b3d16bbu, 0x7306u, 0x49eau, 0xb7df67d5714cb013uL)
    }
}

private fun abiIRemoteSystemSession_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemSession_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemSession_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemSession_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemSession_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIClosable_6_20253(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRemoteSystemSessionStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RemoteSystemSession(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemSession_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemSession_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val controllerDisplayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemSession_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun onDisconnected(handler: (windows.system.remotesystems.RemoteSystemSession?, windows.system.remotesystems.RemoteSystemSessionDisconnectedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0xfba14773u, 0x5038u, 0x511au, 0x95a34ba45349100auL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.remotesystems.RemoteSystemSession(it) }
            val p1 = lent(a1) { windows.system.remotesystems.RemoteSystemSessionDisconnectedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun createParticipantWatcher(): windows.system.remotesystems.RemoteSystemSessionParticipantWatcher? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemSession_11(ptr, out.ptr))
        out.value?.let { windows.system.remotesystems.RemoteSystemSessionParticipantWatcher(it) }
    }
    suspend fun sendInvitationAsync(invitee: windows.system.remotesystems.RemoteSystem?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRemoteSystemSession_12(ptr, invitee?.ptr, out.ptr))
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
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_20253(query(this@RemoteSystemSession.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69476a01u, 0x9adau, 0x490fu, 0x9549d31cb14c9e95uL)
        fun createWatcher(): windows.system.remotesystems.RemoteSystemSessionWatcher? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRemoteSystemSessionStatics_6(factory("Windows.System.RemoteSystems.RemoteSystemSession", guidOf(0x8524899fu, 0xfd20u, 0x44e3u, 0x9565e75a3b14c66euL)), out.ptr))
            out.value?.let { windows.system.remotesystems.RemoteSystemSessionWatcher(it) }
        }
    
    }
}

private fun abiIRemoteSystemSessionAddedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RemoteSystemSessionAddedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val sessionInfo: windows.system.remotesystems.RemoteSystemSessionInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemSessionAddedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.system.remotesystems.RemoteSystemSessionInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd585d754u, 0xbc97u, 0x4c39u, 0x99b4beca76e04c3fuL)
    }
}

private fun abiIRemoteSystemSessionController_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_RemoteSystemSessionCreationResult: CValue<GUID> get() = guidOf(0x90364bf5u, 0xd084u, 0x5f50u, 0x972982025326abefuL)

private fun abiIRemoteSystemSessionController_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemSessionControllerFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRemoteSystemSessionControllerFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class RemoteSystemSessionController(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(displayName: String) : this(newRemoteSystemSessionController0(displayName))
    constructor(displayName: String, options: windows.system.remotesystems.RemoteSystemSessionOptions?) : this(newRemoteSystemSessionController1(displayName, options))
    fun onJoinRequested(handler: (windows.system.remotesystems.RemoteSystemSessionController?, windows.system.remotesystems.RemoteSystemSessionJoinRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xd8e04916u, 0xb452u, 0x5322u, 0xaec9e3d4d581c772uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.remotesystems.RemoteSystemSessionController(it) }
            val p1 = lent(a1) { windows.system.remotesystems.RemoteSystemSessionJoinRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun removeParticipantAsync(pParticipant: windows.system.remotesystems.RemoteSystemSessionParticipant?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRemoteSystemSessionController_8(ptr, pParticipant?.ptr, out.ptr))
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
    suspend fun createSessionAsync(): windows.system.remotesystems.RemoteSystemSessionCreationResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRemoteSystemSessionController_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6e72c549u, 0x73aau, 0x5168u, 0x8560c7236493b504uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.system.remotesystems.RemoteSystemSessionCreationResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe48b2dd2u, 0x6820u, 0x4867u, 0xb425d89c0a3ef7bauL)
    }
}

private fun newRemoteSystemSessionController0(displayName: String): COpaquePointer = memScoped {
    val h0 = hstringOf(displayName)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIRemoteSystemSessionControllerFactory_6(factory("Windows.System.RemoteSystems.RemoteSystemSessionController", guidOf(0xbfcc2f6bu, 0xac3du, 0x4199u, 0x82cd6670a773ef2euL)), h0, out.ptr))
    out.value!!
}

private fun newRemoteSystemSessionController1(displayName: String, options: windows.system.remotesystems.RemoteSystemSessionOptions?): COpaquePointer = memScoped {
    val h0 = hstringOf(displayName)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIRemoteSystemSessionControllerFactory_7(factory("Windows.System.RemoteSystems.RemoteSystemSessionController", guidOf(0xbfcc2f6bu, 0xac3du, 0x4199u, 0x82cd6670a773ef2euL)), h0, options?.ptr, out.ptr))
    out.value!!
}

private fun abiIRemoteSystemSessionCreationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemSessionCreationResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RemoteSystemSessionCreationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRemoteSystemSessionCreationResult_6(ptr, out.ptr))
        out.value
    }
    val session: windows.system.remotesystems.RemoteSystemSession? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemSessionCreationResult_7(ptr, out.ptr))
        out.value?.let { windows.system.remotesystems.RemoteSystemSession(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa79812c2u, 0x37deu, 0x448cu, 0x8b83a30aa3c4ead6uL)
    }
}

object RemoteSystemSessionCreationStatus {
    const val Success: Int = 0
    const val SessionLimitsExceeded: Int = 1
    const val OperationAborted: Int = 2
}

private fun abiIRemoteSystemSessionDisconnectedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RemoteSystemSessionDisconnectedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val reason: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRemoteSystemSessionDisconnectedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xde0bc69bu, 0x77c5u, 0x461cu, 0x82097c6c5d3111abuL)
    }
}

object RemoteSystemSessionDisconnectedReason {
    const val SessionUnavailable: Int = 0
    const val RemovedByController: Int = 1
    const val SessionClosed: Int = 2
}

private fun abiIRemoteSystemSessionInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemSessionInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_RemoteSystemSessionJoinResult: CValue<GUID> get() = guidOf(0xc58dbd1eu, 0xe300u, 0x55a8u, 0xada5e25aaaa86667uL)

private fun abiIRemoteSystemSessionInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RemoteSystemSessionInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemSessionInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val controllerDisplayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemSessionInfo_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun joinAsync(): windows.system.remotesystems.RemoteSystemSessionJoinResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRemoteSystemSessionInfo_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x379adf35u, 0x4cb4u, 0x522fu, 0x91be913b5690568fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.system.remotesystems.RemoteSystemSessionJoinResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xff4df648u, 0x8b0au, 0x4e9au, 0x990569e4b841c588uL)
    }
}

private fun abiIRemoteSystemSessionInvitation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemSessionInvitation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RemoteSystemSessionInvitation(ptr: COpaquePointer) : Inspectable(ptr) {
    val sender: windows.system.remotesystems.RemoteSystem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemSessionInvitation_6(ptr, out.ptr))
        out.value?.let { windows.system.remotesystems.RemoteSystem(it) }
    }
    val sessionInfo: windows.system.remotesystems.RemoteSystemSessionInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemSessionInvitation_7(ptr, out.ptr))
        out.value?.let { windows.system.remotesystems.RemoteSystemSessionInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3e32cc91u, 0x51d7u, 0x4766u, 0xa12125516c3b8294uL)
    }
}

class RemoteSystemSessionInvitationListener(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.System.RemoteSystems.RemoteSystemSessionInvitationListener"))
    fun onInvitationReceived(handler: (windows.system.remotesystems.RemoteSystemSessionInvitationListener?, windows.system.remotesystems.RemoteSystemSessionInvitationReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x18a242bbu, 0xd338u, 0x56c4u, 0x9559568d5c2c3e93uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.remotesystems.RemoteSystemSessionInvitationListener(it) }
            val p1 = lent(a1) { windows.system.remotesystems.RemoteSystemSessionInvitationReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f4003fu, 0xbc71u, 0x49e1u, 0x874a31ddff9a27b9uL)
    }
}

private fun abiIRemoteSystemSessionInvitationReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RemoteSystemSessionInvitationReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val invitation: windows.system.remotesystems.RemoteSystemSessionInvitation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemSessionInvitationReceivedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.system.remotesystems.RemoteSystemSessionInvitation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e964a2du, 0xa10du, 0x4edbu, 0x8dea54d20ac19543uL)
    }
}

private fun abiIRemoteSystemSessionJoinRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemSessionJoinRequest_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class RemoteSystemSessionJoinRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val participant: windows.system.remotesystems.RemoteSystemSessionParticipant? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemSessionJoinRequest_6(ptr, out.ptr))
        out.value?.let { windows.system.remotesystems.RemoteSystemSessionParticipant(it) }
    }
    fun accept(): Unit = memScoped {
        checkHresult(abiIRemoteSystemSessionJoinRequest_7(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20600068u, 0x7994u, 0x4331u, 0x86d1d89d882585eeuL)
    }
}

private fun abiIRemoteSystemSessionJoinRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemSessionJoinRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RemoteSystemSessionJoinRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val joinRequest: windows.system.remotesystems.RemoteSystemSessionJoinRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemSessionJoinRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.system.remotesystems.RemoteSystemSessionJoinRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemSessionJoinRequestedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdbca4fc3u, 0x82b9u, 0x4816u, 0x9c24e40e61774bd8uL)
    }
}

private fun abiIRemoteSystemSessionJoinResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemSessionJoinResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RemoteSystemSessionJoinResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRemoteSystemSessionJoinResult_6(ptr, out.ptr))
        out.value
    }
    val session: windows.system.remotesystems.RemoteSystemSession? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemSessionJoinResult_7(ptr, out.ptr))
        out.value?.let { windows.system.remotesystems.RemoteSystemSession(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xce7b1f04u, 0xa03eu, 0x41a4u, 0x900b1e79328c1267uL)
    }
}

object RemoteSystemSessionJoinStatus {
    const val Success: Int = 0
    const val SessionLimitsExceeded: Int = 1
    const val OperationAborted: Int = 2
    const val SessionUnavailable: Int = 3
    const val RejectedByController: Int = 4
}

private fun abiIRemoteSystemSessionMessageChannel_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemSessionMessageChannel_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRemoteSystemSessionMessageChannel_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IIterable_RemoteSystemSessionParticipant: CValue<GUID> get() = guidOf(0x189d10u, 0x16ecu, 0x5d1au, 0x83694870c69e52b3uL)

val IID_IIterator_RemoteSystemSessionParticipant: CValue<GUID> get() = guidOf(0x5fec44bu, 0x3dd9u, 0x5cf1u, 0xa100bedc9233292duL)

class IIterator_RemoteSystemSessionParticipant(ptr: COpaquePointer) : ComIterator<windows.system.remotesystems.RemoteSystemSessionParticipant?>(ptr) {
    override val current: windows.system.remotesystems.RemoteSystemSessionParticipant? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_20192(ptr, out.ptr))
        out.value?.let { windows.system.remotesystems.RemoteSystemSessionParticipant(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_20193(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_20194(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5fec44bu, 0x3dd9u, 0x5cf1u, 0xa100bedc9233292duL)
    }
}

class IIterable_RemoteSystemSessionParticipant(ptr: COpaquePointer) : ComIterable<windows.system.remotesystems.RemoteSystemSessionParticipant?>(ptr) {
    override fun first(): windows.system.remotesystems.IIterator_RemoteSystemSessionParticipant? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_20195(ptr, out.ptr))
        out.value?.let { windows.system.remotesystems.IIterator_RemoteSystemSessionParticipant(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x189d10u, 0x16ecu, 0x5d1au, 0x83694870c69e52b3uL)
    }
}

private fun abiIRemoteSystemSessionMessageChannel_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIRemoteSystemSessionMessageChannelFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIRemoteSystemSessionMessageChannelFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

class RemoteSystemSessionMessageChannel(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(session: windows.system.remotesystems.RemoteSystemSession?, channelName: String) : this(newRemoteSystemSessionMessageChannel0(session, channelName))
    constructor(session: windows.system.remotesystems.RemoteSystemSession?, channelName: String, reliability: Int) : this(newRemoteSystemSessionMessageChannel1(session, channelName, reliability))
    val session: windows.system.remotesystems.RemoteSystemSession? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemSessionMessageChannel_6(ptr, out.ptr))
        out.value?.let { windows.system.remotesystems.RemoteSystemSession(it) }
    }
    suspend fun broadcastValueSetAsync(messageData: windows.foundation.collections.ValueSet?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRemoteSystemSessionMessageChannel_7(ptr, messageData?.ptr, out.ptr))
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
    suspend fun sendValueSetAsync(messageData: windows.foundation.collections.ValueSet?, participant: windows.system.remotesystems.RemoteSystemSessionParticipant?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRemoteSystemSessionMessageChannel_8(ptr, messageData?.ptr, participant?.ptr, out.ptr))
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
    suspend fun sendValueSetToParticipantsAsync(messageData: windows.foundation.collections.ValueSet?, participants: Inspectable?): Boolean {
        val operation = memScoped {
            val q1 = participants?.let { query(it.ptr, guidOf(0x189d10u, 0x16ecu, 0x5d1au, 0x83694870c69e52b3uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRemoteSystemSessionMessageChannel_9(ptr, messageData?.ptr, q1, out.ptr))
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
    fun onValueSetReceived(handler: (windows.system.remotesystems.RemoteSystemSessionMessageChannel?, windows.system.remotesystems.RemoteSystemSessionValueSetReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xc476232du, 0x8c76u, 0x5ba6u, 0x99f514557484c20duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.remotesystems.RemoteSystemSessionMessageChannel(it) }
            val p1 = lent(a1) { windows.system.remotesystems.RemoteSystemSessionValueSetReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9524d12au, 0x73d9u, 0x4c10u, 0xb751c26784437127uL)
    }
}

private fun newRemoteSystemSessionMessageChannel0(session: windows.system.remotesystems.RemoteSystemSession?, channelName: String): COpaquePointer = memScoped {
    val h1 = hstringOf(channelName)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIRemoteSystemSessionMessageChannelFactory_6(factory("Windows.System.RemoteSystems.RemoteSystemSessionMessageChannel", guidOf(0x295e1c4au, 0xbd16u, 0x4298u, 0xb7ce415482b0e11duL)), session?.ptr, h1, out.ptr))
    out.value!!
}

private fun newRemoteSystemSessionMessageChannel1(session: windows.system.remotesystems.RemoteSystemSession?, channelName: String, reliability: Int): COpaquePointer = memScoped {
    val h1 = hstringOf(channelName)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIRemoteSystemSessionMessageChannelFactory_7(factory("Windows.System.RemoteSystems.RemoteSystemSessionMessageChannel", guidOf(0x295e1c4au, 0xbd16u, 0x4298u, 0xb7ce415482b0e11duL)), session?.ptr, h1, reliability, out.ptr))
    out.value!!
}

object RemoteSystemSessionMessageChannelReliability {
    const val Reliable: Int = 0
    const val Unreliable: Int = 1
}

private fun abiIRemoteSystemSessionOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemSessionOptions_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class RemoteSystemSessionOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.System.RemoteSystems.RemoteSystemSessionOptions"))
    var isInviteOnly: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRemoteSystemSessionOptions_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIRemoteSystemSessionOptions_7(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x740ed755u, 0x8418u, 0x4f01u, 0x9353e21c9ecc6cfcuL)
    }
}

private fun abiIRemoteSystemSessionParticipant_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_HostName: CValue<GUID> get() = guidOf(0xf4706ab1u, 0x55a3u, 0x5270u, 0xafb2732988fe8227uL)

class IVectorView_HostName(ptr: COpaquePointer) : ComVector<windows.networking.HostName?>(ptr) {
    override operator fun get(index: UInt): windows.networking.HostName? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_20186(ptr, index, out.ptr))
        out.value?.let { windows.networking.HostName(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_20187(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4706ab1u, 0x55a3u, 0x5270u, 0xafb2732988fe8227uL)
    }
}

private fun abiIRemoteSystemSessionParticipant_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RemoteSystemSessionParticipant(ptr: COpaquePointer) : Inspectable(ptr) {
    val remoteSystem: windows.system.remotesystems.RemoteSystem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemSessionParticipant_6(ptr, out.ptr))
        out.value?.let { windows.system.remotesystems.RemoteSystem(it) }
    }
    fun getHostNames(): windows.system.remotesystems.IVectorView_HostName? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemSessionParticipant_7(ptr, out.ptr))
        out.value?.let { windows.system.remotesystems.IVectorView_HostName(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e90058cu, 0xacf9u, 0x4729u, 0x8a1744e7baed5dccuL)
    }
}

private fun abiIRemoteSystemSessionParticipantAddedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RemoteSystemSessionParticipantAddedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val participant: windows.system.remotesystems.RemoteSystemSessionParticipant? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemSessionParticipantAddedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.system.remotesystems.RemoteSystemSessionParticipant(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd35a57d8u, 0xc9a1u, 0x4bb7u, 0xb6b079bb91adf93duL)
    }
}

private fun abiIRemoteSystemSessionParticipantRemovedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RemoteSystemSessionParticipantRemovedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val participant: windows.system.remotesystems.RemoteSystemSessionParticipant? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemSessionParticipantRemovedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.system.remotesystems.RemoteSystemSessionParticipant(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x866ef088u, 0xde68u, 0x4abfu, 0x88a1f90d16274192uL)
    }
}

private fun abiIRemoteSystemSessionParticipantWatcher_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRemoteSystemSessionParticipantWatcher_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRemoteSystemSessionParticipantWatcher_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RemoteSystemSessionParticipantWatcher(ptr: COpaquePointer) : Inspectable(ptr) {
    fun start(): Unit = memScoped {
        checkHresult(abiIRemoteSystemSessionParticipantWatcher_6(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIRemoteSystemSessionParticipantWatcher_7(ptr))
        Unit
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRemoteSystemSessionParticipantWatcher_8(ptr, out.ptr))
        out.value
    }
    fun onAdded(handler: (windows.system.remotesystems.RemoteSystemSessionParticipantWatcher?, windows.system.remotesystems.RemoteSystemSessionParticipantAddedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0x7d42fff3u, 0xfd21u, 0x5e15u, 0xb21a75e1bbcd13c7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.remotesystems.RemoteSystemSessionParticipantWatcher(it) }
            val p1 = lent(a1) { windows.system.remotesystems.RemoteSystemSessionParticipantAddedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onRemoved(handler: (windows.system.remotesystems.RemoteSystemSessionParticipantWatcher?, windows.system.remotesystems.RemoteSystemSessionParticipantRemovedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0x73d7e8b3u, 0x7d44u, 0x50c8u, 0xafad450de59fd0aeuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.remotesystems.RemoteSystemSessionParticipantWatcher(it) }
            val p1 = lent(a1) { windows.system.remotesystems.RemoteSystemSessionParticipantRemovedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onEnumerationCompleted(handler: (windows.system.remotesystems.RemoteSystemSessionParticipantWatcher?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 13, 14, delegate2(guidOf(0xd4cf5bdau, 0xcc7au, 0x52efu, 0xa256c4b36163beecuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.remotesystems.RemoteSystemSessionParticipantWatcher(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcdd02ccu, 0xaa87u, 0x4d79u, 0xb6cc4459b3e92075uL)
    }
}

object RemoteSystemSessionParticipantWatcherStatus {
    const val Created: Int = 0
    const val Started: Int = 1
    const val EnumerationCompleted: Int = 2
    const val Stopping: Int = 3
    const val Stopped: Int = 4
    const val Aborted: Int = 5
}

private fun abiIRemoteSystemSessionRemovedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RemoteSystemSessionRemovedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val sessionInfo: windows.system.remotesystems.RemoteSystemSessionInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemSessionRemovedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.system.remotesystems.RemoteSystemSessionInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf82914eu, 0x39a1u, 0x4deau, 0x9d6343798d5bbbd0uL)
    }
}

private fun abiIRemoteSystemSessionUpdatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RemoteSystemSessionUpdatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val sessionInfo: windows.system.remotesystems.RemoteSystemSessionInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemSessionUpdatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.system.remotesystems.RemoteSystemSessionInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x16875069u, 0x231eu, 0x4c91u, 0x8ec8b3a39d9e55a3uL)
    }
}

private fun abiIRemoteSystemSessionValueSetReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemSessionValueSetReceivedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RemoteSystemSessionValueSetReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val sender: windows.system.remotesystems.RemoteSystemSessionParticipant? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemSessionValueSetReceivedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.system.remotesystems.RemoteSystemSessionParticipant(it) }
    }
    val message: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemSessionValueSetReceivedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f31785u, 0x2da5u, 0x4e58u, 0xa78f9e8d0784ee25uL)
    }
}

private fun abiIRemoteSystemSessionWatcher_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRemoteSystemSessionWatcher_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRemoteSystemSessionWatcher_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RemoteSystemSessionWatcher(ptr: COpaquePointer) : Inspectable(ptr) {
    fun start(): Unit = memScoped {
        checkHresult(abiIRemoteSystemSessionWatcher_6(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIRemoteSystemSessionWatcher_7(ptr))
        Unit
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRemoteSystemSessionWatcher_8(ptr, out.ptr))
        out.value
    }
    fun onAdded(handler: (windows.system.remotesystems.RemoteSystemSessionWatcher?, windows.system.remotesystems.RemoteSystemSessionAddedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0x1b036c4fu, 0x6b8fu, 0x55d6u, 0xb6df45e46a823b1duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.remotesystems.RemoteSystemSessionWatcher(it) }
            val p1 = lent(a1) { windows.system.remotesystems.RemoteSystemSessionAddedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUpdated(handler: (windows.system.remotesystems.RemoteSystemSessionWatcher?, windows.system.remotesystems.RemoteSystemSessionUpdatedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0x40f48b7u, 0xd41u, 0x5aa2u, 0x85e86311666f0324uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.remotesystems.RemoteSystemSessionWatcher(it) }
            val p1 = lent(a1) { windows.system.remotesystems.RemoteSystemSessionUpdatedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onRemoved(handler: (windows.system.remotesystems.RemoteSystemSessionWatcher?, windows.system.remotesystems.RemoteSystemSessionRemovedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 13, 14, delegate2(guidOf(0x1cbc54f0u, 0xc9du, 0x59ccu, 0x80555e017a317812uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.remotesystems.RemoteSystemSessionWatcher(it) }
            val p1 = lent(a1) { windows.system.remotesystems.RemoteSystemSessionRemovedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8003e340u, 0xc41u, 0x4a62u, 0xb6d7bdbe2b19be2duL)
    }
}

object RemoteSystemSessionWatcherStatus {
    const val Created: Int = 0
    const val Started: Int = 1
    const val EnumerationCompleted: Int = 2
    const val Stopping: Int = 3
    const val Stopped: Int = 4
    const val Aborted: Int = 5
}

object RemoteSystemStatus {
    const val Unavailable: Int = 0
    const val DiscoveringAvailability: Int = 1
    const val Available: Int = 2
    const val Unknown: Int = 3
}

object RemoteSystemStatusType {
    const val Any: Int = 0
    const val Available: Int = 1
}

private fun abiIRemoteSystemStatusTypeFilter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemStatusTypeFilterFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class RemoteSystemStatusTypeFilter(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(remoteSystemStatusType: Int) : this(newRemoteSystemStatusTypeFilter0(remoteSystemStatusType))
    val remoteSystemStatusType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRemoteSystemStatusTypeFilter_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc39514eu, 0xcbb6u, 0x4777u, 0x85342e0c521affa2uL)
    }
}

private fun newRemoteSystemStatusTypeFilter0(remoteSystemStatusType: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIRemoteSystemStatusTypeFilterFactory_6(factory("Windows.System.RemoteSystems.RemoteSystemStatusTypeFilter", guidOf(0x33cf78fau, 0xd724u, 0x4125u, 0xac7a8d281e44c949uL)), remoteSystemStatusType, out.ptr))
    out.value!!
}

private fun abiIRemoteSystemUpdatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RemoteSystemUpdatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val remoteSystem: windows.system.remotesystems.RemoteSystem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemUpdatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.system.remotesystems.RemoteSystem(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7502ff0eu, 0xdbcbu, 0x4155u, 0xb4cab30a04f27627uL)
    }
}

private fun abiIRemoteSystemWatcher_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRemoteSystemWatcher_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRemoteSystemWatcher3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RemoteSystemWatcher(ptr: COpaquePointer) : Inspectable(ptr) {
    fun start(): Unit = memScoped {
        checkHresult(abiIRemoteSystemWatcher_6(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIRemoteSystemWatcher_7(ptr))
        Unit
    }
    fun onRemoteSystemAdded(handler: (windows.system.remotesystems.RemoteSystemWatcher?, windows.system.remotesystems.RemoteSystemAddedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xa9b98f4au, 0xb63du, 0x5d07u, 0x92bbe2acb39455d1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.remotesystems.RemoteSystemWatcher(it) }
            val p1 = lent(a1) { windows.system.remotesystems.RemoteSystemAddedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onRemoteSystemUpdated(handler: (windows.system.remotesystems.RemoteSystemWatcher?, windows.system.remotesystems.RemoteSystemUpdatedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x88f9d23fu, 0x8946u, 0x5a1eu, 0x8da182c66982a6d2uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.remotesystems.RemoteSystemWatcher(it) }
            val p1 = lent(a1) { windows.system.remotesystems.RemoteSystemUpdatedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onRemoteSystemRemoved(handler: (windows.system.remotesystems.RemoteSystemWatcher?, windows.system.remotesystems.RemoteSystemRemovedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xc290fb5au, 0x3ed0u, 0x5858u, 0xaf19f85553cb96b8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.remotesystems.RemoteSystemWatcher(it) }
            val p1 = lent(a1) { windows.system.remotesystems.RemoteSystemRemovedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onEnumerationCompleted(handler: (windows.system.remotesystems.RemoteSystemWatcher?, windows.system.remotesystems.RemoteSystemEnumerationCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@RemoteSystemWatcher.ptr, guidOf(0x73436700u, 0x19cau, 0x48f9u, 0xa4cd780f7ad58c71uL)), 6, 7, delegate2(guidOf(0x42ae9d52u, 0xfd0du, 0x5411u, 0x8c8cd676a09767e9uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.remotesystems.RemoteSystemWatcher(it) }
            val p1 = lent(a1) { windows.system.remotesystems.RemoteSystemEnumerationCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onErrorOccurred(handler: (windows.system.remotesystems.RemoteSystemWatcher?, windows.system.remotesystems.RemoteSystemWatcherErrorOccurredEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@RemoteSystemWatcher.ptr, guidOf(0x73436700u, 0x19cau, 0x48f9u, 0xa4cd780f7ad58c71uL)), 8, 9, delegate2(guidOf(0xa4a023b4u, 0x567bu, 0x5d4bu, 0xa4c85ca4f886d3a3uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.remotesystems.RemoteSystemWatcher(it) }
            val p1 = lent(a1) { windows.system.remotesystems.RemoteSystemWatcherErrorOccurredEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemWatcher3_6(query(this@RemoteSystemWatcher.ptr, guidOf(0xf79c0fcfu, 0xa913u, 0x55d3u, 0x8413418fcf15ba54uL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d600c7eu, 0x2c07u, 0x48c5u, 0x889c455d2b099771uL)
    }
}

object RemoteSystemWatcherError {
    const val Unknown: Int = 0
    const val InternetNotAvailable: Int = 1
    const val AuthenticationError: Int = 2
}

private fun abiIRemoteSystemWatcherErrorOccurredEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RemoteSystemWatcherErrorOccurredEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val error: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRemoteSystemWatcherErrorOccurredEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x74c5c6afu, 0x5114u, 0x4426u, 0x921620d81f8519aeuL)
    }
}

private fun abiIRemoteSystemWebAccountFilter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteSystemWebAccountFilterFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class RemoteSystemWebAccountFilter(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(account: windows.security.credentials.WebAccount?) : this(newRemoteSystemWebAccountFilter0(account))
    val account: windows.security.credentials.WebAccount? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteSystemWebAccountFilter_6(ptr, out.ptr))
        out.value?.let { windows.security.credentials.WebAccount(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3fb75873u, 0x87c8u, 0x5d8fu, 0x977ef69f96d67238uL)
    }
}

private fun newRemoteSystemWebAccountFilter0(account: windows.security.credentials.WebAccount?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIRemoteSystemWebAccountFilterFactory_6(factory("Windows.System.RemoteSystems.RemoteSystemWebAccountFilter", guidOf(0x348a2709u, 0x5f4du, 0x5127u, 0xb4a7bf99d5252b1buL)), account?.ptr, out.ptr))
    out.value!!
}

