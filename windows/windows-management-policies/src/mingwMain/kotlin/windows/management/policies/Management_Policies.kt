@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.management.policies

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiINamedPolicyStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiINamedPolicyStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class NamedPolicy(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun getPolicyFromPath(area: String, name: String): windows.management.policies.NamedPolicyData? = memScoped {
            val h0 = hstringOf(area)
            val h1 = hstringOf(name)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINamedPolicyStatics_6(factory("Windows.Management.Policies.NamedPolicy", guidOf(0x7f793be7u, 0x76c4u, 0x4058u, 0x8cad67662cd05f0duL)), h0, h1, out.ptr))
            out.value?.let { windows.management.policies.NamedPolicyData(it) }
        }
    
        fun getPolicyFromPathForUser(user: windows.system.User?, area: String, name: String): windows.management.policies.NamedPolicyData? = memScoped {
            val h1 = hstringOf(area)
            val h2 = hstringOf(name)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINamedPolicyStatics_7(factory("Windows.Management.Policies.NamedPolicy", guidOf(0x7f793be7u, 0x76c4u, 0x4058u, 0x8cad67662cd05f0duL)), user?.ptr, h1, h2, out.ptr))
            out.value?.let { windows.management.policies.NamedPolicyData(it) }
        }
    
    }
}

private fun abiINamedPolicyData_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINamedPolicyData_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINamedPolicyData_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINamedPolicyData_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINamedPolicyData_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINamedPolicyData_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINamedPolicyData_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINamedPolicyData_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINamedPolicyData_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINamedPolicyData_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINamedPolicyData_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class NamedPolicyData(ptr: COpaquePointer) : Inspectable(ptr) {
    val area: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINamedPolicyData_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINamedPolicyData_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINamedPolicyData_8(ptr, out.ptr))
        out.value
    }
    val isManaged: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINamedPolicyData_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isUserPolicy: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINamedPolicyData_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINamedPolicyData_11(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    fun getBoolean(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINamedPolicyData_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun getBinary(): windows.storage.streams.IBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINamedPolicyData_13(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    fun getInt32(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINamedPolicyData_14(ptr, out.ptr))
        out.value
    }
    fun getInt64(): Long = memScoped {
        val out = alloc<LongVar>()
        checkHresult(abiINamedPolicyData_15(ptr, out.ptr))
        out.value
    }
    fun getString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINamedPolicyData_16(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun onChanged(handler: (windows.management.policies.NamedPolicyData?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 17, 18, delegate2(guidOf(0x791a3c00u, 0x5aa2u, 0x5f0eu, 0xbb173480bc2d96ccuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.management.policies.NamedPolicyData(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38dcb198u, 0x95acu, 0x4077u, 0xa6438078cae26400uL)
    }
}

object NamedPolicyKind {
    const val Invalid: Int = 0
    const val Binary: Int = 1
    const val Boolean: Int = 2
    const val Int32: Int = 3
    const val Int64: Int = 4
    const val String: Int = 5
}

