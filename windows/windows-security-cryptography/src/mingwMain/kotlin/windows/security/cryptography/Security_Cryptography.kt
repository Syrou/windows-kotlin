@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.security.cryptography

import kotlinx.cinterop.*
import windows.runtime.*

object BinaryStringEncoding {
    const val Utf8: Int = 0
    const val Utf16LE: Int = 1
    const val Utf16BE: Int = 2
}

private fun abiICryptographicBufferStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICryptographicBufferStatics_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiICryptographicBufferStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICryptographicBufferStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICryptographicBufferStatics_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICryptographicBufferStatics_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICryptographicBufferStatics_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICryptographicBufferStatics_15(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiICryptographicBufferStatics_16(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

class CryptographicBuffer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun compare(object1: Inspectable?, object2: Inspectable?): Boolean = memScoped {
            val q0 = object1?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val q1 = object2?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<UByteVar>()
            checkHresult(abiICryptographicBufferStatics_6(factory("Windows.Security.Cryptography.CryptographicBuffer", guidOf(0x320b7e22u, 0x3cb0u, 0x4cdfu, 0x86631d28910065ebuL)), q0, q1, out.ptr))
            out.value.toInt() != 0
        }
    
        fun generateRandom(length: UInt): windows.storage.streams.IBuffer? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICryptographicBufferStatics_7(factory("Windows.Security.Cryptography.CryptographicBuffer", guidOf(0x320b7e22u, 0x3cb0u, 0x4cdfu, 0x86631d28910065ebuL)), length, out.ptr))
            out.value?.let { windows.storage.streams.IBuffer(it) }
        }
    
        fun generateRandomNumber(): UInt = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiICryptographicBufferStatics_8(factory("Windows.Security.Cryptography.CryptographicBuffer", guidOf(0x320b7e22u, 0x3cb0u, 0x4cdfu, 0x86631d28910065ebuL)), out.ptr))
            out.value
        }
    
        fun decodeFromHexString(value0: String): windows.storage.streams.IBuffer? = memScoped {
            val h0 = hstringOf(value0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICryptographicBufferStatics_11(factory("Windows.Security.Cryptography.CryptographicBuffer", guidOf(0x320b7e22u, 0x3cb0u, 0x4cdfu, 0x86631d28910065ebuL)), h0, out.ptr))
            out.value?.let { windows.storage.streams.IBuffer(it) }
        }
    
        fun encodeToHexString(buffer: Inspectable?): String = memScoped {
            val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICryptographicBufferStatics_12(factory("Windows.Security.Cryptography.CryptographicBuffer", guidOf(0x320b7e22u, 0x3cb0u, 0x4cdfu, 0x86631d28910065ebuL)), q0, out.ptr))
            takeHstring(out.value)
        }
    
        fun decodeFromBase64String(value0: String): windows.storage.streams.IBuffer? = memScoped {
            val h0 = hstringOf(value0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICryptographicBufferStatics_13(factory("Windows.Security.Cryptography.CryptographicBuffer", guidOf(0x320b7e22u, 0x3cb0u, 0x4cdfu, 0x86631d28910065ebuL)), h0, out.ptr))
            out.value?.let { windows.storage.streams.IBuffer(it) }
        }
    
        fun encodeToBase64String(buffer: Inspectable?): String = memScoped {
            val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICryptographicBufferStatics_14(factory("Windows.Security.Cryptography.CryptographicBuffer", guidOf(0x320b7e22u, 0x3cb0u, 0x4cdfu, 0x86631d28910065ebuL)), q0, out.ptr))
            takeHstring(out.value)
        }
    
        fun convertStringToBinary(value0: String, encoding: Int): windows.storage.streams.IBuffer? = memScoped {
            val h0 = hstringOf(value0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICryptographicBufferStatics_15(factory("Windows.Security.Cryptography.CryptographicBuffer", guidOf(0x320b7e22u, 0x3cb0u, 0x4cdfu, 0x86631d28910065ebuL)), h0, encoding, out.ptr))
            out.value?.let { windows.storage.streams.IBuffer(it) }
        }
    
        fun convertBinaryToString(encoding: Int, buffer: Inspectable?): String = memScoped {
            val q1 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICryptographicBufferStatics_16(factory("Windows.Security.Cryptography.CryptographicBuffer", guidOf(0x320b7e22u, 0x3cb0u, 0x4cdfu, 0x86631d28910065ebuL)), encoding, q1, out.ptr))
            takeHstring(out.value)
        }
    
    }
}

