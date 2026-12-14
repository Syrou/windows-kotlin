@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.security.authorization.appcapabilityaccess

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAppCapability_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCapability_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_AppCapabilityAccessStatus: CValue<GUID> get() = guidOf(0x827caf42u, 0x5fe6u, 0x5b5bu, 0x84cec44834134d3duL)

private fun abiIAppCapability_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCapability_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCapability2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCapability2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

private fun abiIIterator_1_6_17265(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_17266(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_17267(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_17265(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_17266(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_17267(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

private fun abiIIterable_1_6_17268(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.security.authorization.appcapabilityaccess.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_17268(ptr, out.ptr))
        out.value?.let { windows.security.authorization.appcapabilityaccess.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

val IID_IAsyncOperation_IMapView_String_AppCapabilityAccessStatus: CValue<GUID> get() = guidOf(0xa66001f3u, 0xe332u, 0x531au, 0xbf494edd3af88de7uL)

private fun abiIAppCapabilityStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_6_17270(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_17271(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_17272(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_AppCapabilityAccessStatus(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): Int = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<IntVar>()
        checkHresult(abiIMapView_2_6_17270(ptr, h0, out.ptr))
        out.value
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_17271(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_17272(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20366438u, 0x9fabu, 0x5c12u, 0x87ebda867e383fe7uL)
    }
}

private fun abiIAppCapabilityStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAppCapabilityStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppCapabilityStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

class AppCapability(ptr: COpaquePointer) : Inspectable(ptr) {
    val capabilityName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppCapability_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppCapability_7(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    suspend fun requestAccessAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppCapability_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6ea0f2e9u, 0xbc97u, 0x58e8u, 0xa3a6c829b9e5f2aauL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun checkAccess(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppCapability_9(ptr, out.ptr))
        out.value
    }
    fun onAccessChanged(handler: (windows.security.authorization.appcapabilityaccess.AppCapability?, windows.security.authorization.appcapabilityaccess.AppCapabilityAccessChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x6d923c95u, 0x7b83u, 0x5f59u, 0x8883f44175284898uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.security.authorization.appcapabilityaccess.AppCapability(it) }
            val p1 = lent(a1) { windows.security.authorization.appcapabilityaccess.AppCapabilityAccessChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var displayMessage: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppCapability2_6(query(this@AppCapability.ptr, guidOf(0x11c7ccb6u, 0xc74fu, 0x50a3u, 0xb96088008767d939uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppCapability2_7(query(this@AppCapability.ptr, guidOf(0x11c7ccb6u, 0xc74fu, 0x50a3u, 0xb96088008767d939uL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c49d915u, 0x8a2au, 0x4295u, 0x94372df7c396aff4uL)
        suspend fun requestAccessForCapabilitiesAsync(capabilityNames: Inspectable?): windows.security.authorization.appcapabilityaccess.IMapView_String_AppCapabilityAccessStatus? {
            val operation = memScoped {
                val q0 = capabilityNames?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAppCapabilityStatics_6(factory("Windows.Security.Authorization.AppCapabilityAccess.AppCapability", guidOf(0x7c353e2au, 0x46eeu, 0x44e5u, 0xaf3d6ad3fc49bd22uL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xbdf03eadu, 0xa75bu, 0x510cu, 0x87d25b5753bdf1bduL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.authorization.appcapabilityaccess.IMapView_String_AppCapabilityAccessStatus(it) }
                }
            }
        }
    
        suspend fun requestAccessForCapabilitiesForUserAsync(user: windows.system.User?, capabilityNames: Inspectable?): windows.security.authorization.appcapabilityaccess.IMapView_String_AppCapabilityAccessStatus? {
            val operation = memScoped {
                val q1 = capabilityNames?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAppCapabilityStatics_7(factory("Windows.Security.Authorization.AppCapabilityAccess.AppCapability", guidOf(0x7c353e2au, 0x46eeu, 0x44e5u, 0xaf3d6ad3fc49bd22uL)), user?.ptr, q1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xbdf03eadu, 0xa75bu, 0x510cu, 0x87d25b5753bdf1bduL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.authorization.appcapabilityaccess.IMapView_String_AppCapabilityAccessStatus(it) }
                }
            }
        }
    
        fun create(capabilityName: String): windows.security.authorization.appcapabilityaccess.AppCapability? = memScoped {
            val h0 = hstringOf(capabilityName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppCapabilityStatics_8(factory("Windows.Security.Authorization.AppCapabilityAccess.AppCapability", guidOf(0x7c353e2au, 0x46eeu, 0x44e5u, 0xaf3d6ad3fc49bd22uL)), h0, out.ptr))
            out.value?.let { windows.security.authorization.appcapabilityaccess.AppCapability(it) }
        }
    
        fun createWithProcessIdForUser(user: windows.system.User?, capabilityName: String, pid: UInt): windows.security.authorization.appcapabilityaccess.AppCapability? = memScoped {
            val h1 = hstringOf(capabilityName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppCapabilityStatics_9(factory("Windows.Security.Authorization.AppCapabilityAccess.AppCapability", guidOf(0x7c353e2au, 0x46eeu, 0x44e5u, 0xaf3d6ad3fc49bd22uL)), user?.ptr, h1, pid, out.ptr))
            out.value?.let { windows.security.authorization.appcapabilityaccess.AppCapability(it) }
        }
    
    }
}

class AppCapabilityAccessChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa578d15u, 0xbdd7u, 0x457eu, 0x8cca6f53bd2e5944uL)
    }
}

object AppCapabilityAccessStatus {
    const val DeniedBySystem: Int = 0
    const val NotDeclaredByApp: Int = 1
    const val DeniedByUser: Int = 2
    const val UserPromptRequired: Int = 3
    const val Allowed: Int = 4
}

