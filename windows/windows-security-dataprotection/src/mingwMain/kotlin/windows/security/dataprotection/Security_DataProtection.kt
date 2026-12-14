@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.security.dataprotection

import kotlinx.cinterop.*
import windows.runtime.*

object UserDataAvailability {
    const val Always: Int = 0
    const val AfterFirstUnlock: Int = 1
    const val WhileUnlocked: Int = 2
}

private fun abiIUserDataAvailabilityStateChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserDataAvailabilityStateChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataAvailabilityStateChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa76582c9u, 0x6a2u, 0x4273u, 0xa803834c9f87fbebuL)
    }
}

private fun abiIUserDataBufferUnprotectResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataBufferUnprotectResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserDataBufferUnprotectResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUserDataBufferUnprotectResult_6(ptr, out.ptr))
        out.value
    }
    val unprotectedBuffer: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataBufferUnprotectResult_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8efd0e90u, 0xfa9au, 0x46a4u, 0xa37701cebf1e74d8uL)
    }
}

object UserDataBufferUnprotectStatus {
    const val Succeeded: Int = 0
    const val Unavailable: Int = 1
}

val IID_IAsyncOperation_UserDataStorageItemProtectionStatus: CValue<GUID> get() = guidOf(0xe5c62dbdu, 0xe029u, 0x52e1u, 0xafd573f7a4223de6uL)

private fun abiIUserDataProtectionManager_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

val IID_IAsyncOperation_UserDataStorageItemProtectionInfo: CValue<GUID> get() = guidOf(0x28ff9352u, 0x5cb2u, 0x5f87u, 0x9f08decacf4f59b3uL)

private fun abiIUserDataProtectionManager_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_IBuffer: CValue<GUID> get() = guidOf(0x3bee8834u, 0xb9a7u, 0x5a80u, 0xa7465ef097227878uL)

private fun abiIUserDataProtectionManager_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

val IID_IAsyncOperation_UserDataBufferUnprotectResult: CValue<GUID> get() = guidOf(0xf876652du, 0xffe1u, 0x5c77u, 0xa6912bdb404cfa6fuL)

private fun abiIUserDataProtectionManager_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUserDataProtectionManager_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUserDataProtectionManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataProtectionManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class UserDataProtectionManager(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun protectStorageItemAsync(storageItem: Inspectable?, availability: Int): Int {
        val operation = memScoped {
            val q0 = storageItem?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataProtectionManager_6(ptr, q0, availability, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x38402d5cu, 0xc584u, 0x52dfu, 0x9aea796867a66835uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun getStorageItemProtectionInfoAsync(storageItem: Inspectable?): windows.security.dataprotection.UserDataStorageItemProtectionInfo? {
        val operation = memScoped {
            val q0 = storageItem?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataProtectionManager_7(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xaa8164dau, 0xd880u, 0x59f5u, 0x8093664d052d74b5uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.security.dataprotection.UserDataStorageItemProtectionInfo(it) }
            }
        }
    }
    suspend fun protectBufferAsync(unprotectedBuffer: Inspectable?, availability: Int): windows.storage.streams.IBuffer? {
        val operation = memScoped {
            val q0 = unprotectedBuffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataProtectionManager_8(ptr, q0, availability, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x51c3d2fdu, 0xb8a1u, 0x5620u, 0xb7467ee6d533aca3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IBuffer(it) }
            }
        }
    }
    suspend fun unprotectBufferAsync(protectedBuffer: Inspectable?): windows.security.dataprotection.UserDataBufferUnprotectResult? {
        val operation = memScoped {
            val q0 = protectedBuffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataProtectionManager_9(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb7addeb1u, 0x3676u, 0x5199u, 0xa1febd4f6023119fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.security.dataprotection.UserDataBufferUnprotectResult(it) }
            }
        }
    }
    fun isContinuedDataAvailabilityExpected(availability: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUserDataProtectionManager_10(ptr, availability, out.ptr))
        out.value.toInt() != 0
    }
    fun onDataAvailabilityStateChanged(handler: (windows.security.dataprotection.UserDataProtectionManager?, windows.security.dataprotection.UserDataAvailabilityStateChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0x82965140u, 0xa327u, 0x568eu, 0x878f663c2ca7c562uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.security.dataprotection.UserDataProtectionManager(it) }
            val p1 = lent(a1) { windows.security.dataprotection.UserDataAvailabilityStateChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1f13237du, 0xb42eu, 0x4a88u, 0x94800f240924c876uL)
        fun tryGetDefault(): windows.security.dataprotection.UserDataProtectionManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataProtectionManagerStatics_6(factory("Windows.Security.DataProtection.UserDataProtectionManager", guidOf(0x977780e8u, 0x6dceu, 0x4faeu, 0xaf85782ac2cf4572uL)), out.ptr))
            out.value?.let { windows.security.dataprotection.UserDataProtectionManager(it) }
        }
    
        fun tryGetForUser(user: windows.system.User?): windows.security.dataprotection.UserDataProtectionManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataProtectionManagerStatics_7(factory("Windows.Security.DataProtection.UserDataProtectionManager", guidOf(0x977780e8u, 0x6dceu, 0x4faeu, 0xaf85782ac2cf4572uL)), user?.ptr, out.ptr))
            out.value?.let { windows.security.dataprotection.UserDataProtectionManager(it) }
        }
    
    }
}

private fun abiIUserDataStorageItemProtectionInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserDataStorageItemProtectionInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val availability: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUserDataStorageItemProtectionInfo_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b6680f6u, 0xe87fu, 0x40a1u, 0xb19da6187a0c662fuL)
    }
}

object UserDataStorageItemProtectionStatus {
    const val Succeeded: Int = 0
    const val NotProtectable: Int = 1
    const val DataUnavailable: Int = 2
}

