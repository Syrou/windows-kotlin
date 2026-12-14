@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.system.threading.core

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIPreallocatedWorkItem_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPreallocatedWorkItemFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPreallocatedWorkItemFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIPreallocatedWorkItemFactory_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), address(a3))

class PreallocatedWorkItem(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(handler0: (windows.foundation.IAsyncAction?) -> Unit) : this(newPreallocatedWorkItem0(handler0))
    constructor(handler0: (windows.foundation.IAsyncAction?) -> Unit, priority: Int) : this(newPreallocatedWorkItem1(handler0, priority))
    constructor(handler0: (windows.foundation.IAsyncAction?) -> Unit, priority: Int, options: UInt) : this(newPreallocatedWorkItem2(handler0, priority, options))
    suspend fun runAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPreallocatedWorkItem_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6daa9fcu, 0xbc5bu, 0x401au, 0xa8b26e754d14daa6uL)
    }
}

private fun newPreallocatedWorkItem0(handler0: (windows.foundation.IAsyncAction?) -> Unit): COpaquePointer = memScoped {
    val d0 = delegate1(guidOf(0x1d1a8b8bu, 0xfa66u, 0x414fu, 0x9cbdb65fc99d17fauL)) { a0 ->
        val p0 = lent(a0) { windows.foundation.IAsyncAction(it) }
        handler0(p0)
        p0?.release()
    }
    defer { releaseRef(d0) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPreallocatedWorkItemFactory_6(factory("Windows.System.Threading.Core.PreallocatedWorkItem", guidOf(0xe3d32b45u, 0xdfeau, 0x469bu, 0x82c5f6e3cefdeafbuL)), d0, out.ptr))
    out.value!!
}

private fun newPreallocatedWorkItem1(handler0: (windows.foundation.IAsyncAction?) -> Unit, priority: Int): COpaquePointer = memScoped {
    val d0 = delegate1(guidOf(0x1d1a8b8bu, 0xfa66u, 0x414fu, 0x9cbdb65fc99d17fauL)) { a0 ->
        val p0 = lent(a0) { windows.foundation.IAsyncAction(it) }
        handler0(p0)
        p0?.release()
    }
    defer { releaseRef(d0) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPreallocatedWorkItemFactory_7(factory("Windows.System.Threading.Core.PreallocatedWorkItem", guidOf(0xe3d32b45u, 0xdfeau, 0x469bu, 0x82c5f6e3cefdeafbuL)), d0, priority, out.ptr))
    out.value!!
}

private fun newPreallocatedWorkItem2(handler0: (windows.foundation.IAsyncAction?) -> Unit, priority: Int, options: UInt): COpaquePointer = memScoped {
    val d0 = delegate1(guidOf(0x1d1a8b8bu, 0xfa66u, 0x414fu, 0x9cbdb65fc99d17fauL)) { a0 ->
        val p0 = lent(a0) { windows.foundation.IAsyncAction(it) }
        handler0(p0)
        p0?.release()
    }
    defer { releaseRef(d0) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPreallocatedWorkItemFactory_8(factory("Windows.System.Threading.Core.PreallocatedWorkItem", guidOf(0xe3d32b45u, 0xdfeau, 0x469bu, 0x82c5f6e3cefdeafbuL)), d0, priority, options, out.ptr))
    out.value!!
}

private fun abiISignalNotifier_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISignalNotifier_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISignalNotifierStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISignalNotifierStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiISignalNotifierStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISignalNotifierStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

class SignalNotifier(ptr: COpaquePointer) : Inspectable(ptr) {
    fun enable(): Unit = memScoped {
        checkHresult(abiISignalNotifier_6(ptr))
        Unit
    }
    fun terminate(): Unit = memScoped {
        checkHresult(abiISignalNotifier_7(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x14285e06u, 0x63a7u, 0x4713u, 0xb6d962f64b56fb8buL)
        fun attachToEvent(name: String, handler0: (windows.system.threading.core.SignalNotifier?, Boolean) -> Unit): windows.system.threading.core.SignalNotifier? = memScoped {
            val h0 = hstringOf(name)
            val d1 = delegate2(guidOf(0x923c402eu, 0x4721u, 0x440eu, 0x9dda55b6f2e07710uL)) { a0, a1 ->
                val p0 = lent(a0) { windows.system.threading.core.SignalNotifier(it) }
                handler0(p0, a1.toInt() and 0xff != 0)
                p0?.release()
            }
            defer { releaseRef(d1) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISignalNotifierStatics_6(factory("Windows.System.Threading.Core.SignalNotifier", guidOf(0x1c4e4566u, 0x8400u, 0x46d3u, 0xa1157d0c0dfc9f62uL)), h0, d1, out.ptr))
            out.value?.let { windows.system.threading.core.SignalNotifier(it) }
        }
    
        fun attachToEvent(name: String, handler0: (windows.system.threading.core.SignalNotifier?, Boolean) -> Unit, timeout: windows.foundation.TimeSpan): windows.system.threading.core.SignalNotifier? = memScoped {
            val h0 = hstringOf(name)
            val d1 = delegate2(guidOf(0x923c402eu, 0x4721u, 0x440eu, 0x9dda55b6f2e07710uL)) { a0, a1 ->
                val p0 = lent(a0) { windows.system.threading.core.SignalNotifier(it) }
                handler0(p0, a1.toInt() and 0xff != 0)
                p0?.release()
            }
            defer { releaseRef(d1) }
            val s2 = allocArray<LongVar>(1)
            timeout.write(s2)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISignalNotifierStatics_7(factory("Windows.System.Threading.Core.SignalNotifier", guidOf(0x1c4e4566u, 0x8400u, 0x46d3u, 0xa1157d0c0dfc9f62uL)), h0, d1, byValue(s2, 8L), out.ptr))
            out.value?.let { windows.system.threading.core.SignalNotifier(it) }
        }
    
        fun attachToSemaphore(name: String, handler0: (windows.system.threading.core.SignalNotifier?, Boolean) -> Unit): windows.system.threading.core.SignalNotifier? = memScoped {
            val h0 = hstringOf(name)
            val d1 = delegate2(guidOf(0x923c402eu, 0x4721u, 0x440eu, 0x9dda55b6f2e07710uL)) { a0, a1 ->
                val p0 = lent(a0) { windows.system.threading.core.SignalNotifier(it) }
                handler0(p0, a1.toInt() and 0xff != 0)
                p0?.release()
            }
            defer { releaseRef(d1) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISignalNotifierStatics_8(factory("Windows.System.Threading.Core.SignalNotifier", guidOf(0x1c4e4566u, 0x8400u, 0x46d3u, 0xa1157d0c0dfc9f62uL)), h0, d1, out.ptr))
            out.value?.let { windows.system.threading.core.SignalNotifier(it) }
        }
    
        fun attachToSemaphore(name: String, handler0: (windows.system.threading.core.SignalNotifier?, Boolean) -> Unit, timeout: windows.foundation.TimeSpan): windows.system.threading.core.SignalNotifier? = memScoped {
            val h0 = hstringOf(name)
            val d1 = delegate2(guidOf(0x923c402eu, 0x4721u, 0x440eu, 0x9dda55b6f2e07710uL)) { a0, a1 ->
                val p0 = lent(a0) { windows.system.threading.core.SignalNotifier(it) }
                handler0(p0, a1.toInt() and 0xff != 0)
                p0?.release()
            }
            defer { releaseRef(d1) }
            val s2 = allocArray<LongVar>(1)
            timeout.write(s2)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISignalNotifierStatics_9(factory("Windows.System.Threading.Core.SignalNotifier", guidOf(0x1c4e4566u, 0x8400u, 0x46d3u, 0xa1157d0c0dfc9f62uL)), h0, d1, byValue(s2, 8L), out.ptr))
            out.value?.let { windows.system.threading.core.SignalNotifier(it) }
        }
    
    }
}

