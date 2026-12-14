@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.calls.provider

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIPhoneCallOrigin_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallOrigin_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallOrigin_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallOrigin_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallOrigin_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallOrigin_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallOrigin2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallOrigin2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallOrigin3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallOrigin3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PhoneCallOrigin(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Calls.Provider.PhoneCallOrigin"))
    var category: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneCallOrigin_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPhoneCallOrigin_7(ptr, h0))
        }
    var categoryDescription: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneCallOrigin_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPhoneCallOrigin_9(ptr, h0))
        }
    var location: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneCallOrigin_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPhoneCallOrigin_11(ptr, h0))
        }
    var displayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneCallOrigin2_6(query(this@PhoneCallOrigin.ptr, guidOf(0x4c7e980u, 0x9ac2u, 0x4768u, 0xb536b68da4957d02uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPhoneCallOrigin2_7(query(this@PhoneCallOrigin.ptr, guidOf(0x4c7e980u, 0x9ac2u, 0x4768u, 0xb536b68da4957d02uL)), h0))
        }
    var displayPicture: windows.storage.StorageFile?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneCallOrigin3_6(query(this@PhoneCallOrigin.ptr, guidOf(0x49330fb4u, 0xd1a7u, 0x43a2u, 0xaeeec07b6dbaf068uL)), out.ptr))
        out.value?.let { windows.storage.StorageFile(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPhoneCallOrigin3_7(query(this@PhoneCallOrigin.ptr, guidOf(0x49330fb4u, 0xd1a7u, 0x43a2u, 0xaeeec07b6dbaf068uL)), value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20613479u, 0xef9u, 0x4454u, 0x871cafb66a14b6a5uL)
    }
}

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIPhoneCallOriginManagerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallOriginManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallOriginManagerStatics_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPhoneCallOriginManagerStatics3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PhoneCallOriginManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun requestSetAsActiveCallOriginAppAsync(): Boolean {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPhoneCallOriginManagerStatics2_6(factory("Windows.ApplicationModel.Calls.Provider.PhoneCallOriginManager", guidOf(0x8bf3ee3fu, 0x40f4u, 0x4380u, 0x8c7caea2c9b8dd7auL)), out.ptr))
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
    
        val isCurrentAppActiveCallOriginApp: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIPhoneCallOriginManagerStatics_6(factory("Windows.ApplicationModel.Calls.Provider.PhoneCallOriginManager", guidOf(0xccfc5a0au, 0x9af7u, 0x6149u, 0x39d0e076fcce1395uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun showPhoneCallOriginSettingsUI(): Unit = memScoped {
            checkHresult(abiIPhoneCallOriginManagerStatics_7(factory("Windows.ApplicationModel.Calls.Provider.PhoneCallOriginManager", guidOf(0xccfc5a0au, 0x9af7u, 0x6149u, 0x39d0e076fcce1395uL))))
            Unit
        }
    
        val isSupported: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIPhoneCallOriginManagerStatics3_6(factory("Windows.ApplicationModel.Calls.Provider.PhoneCallOriginManager", guidOf(0x2ed69764u, 0xa6e3u, 0x50f0u, 0xb76ad67cb39bdfdeuL)), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

