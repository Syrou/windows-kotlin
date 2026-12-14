@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.system.threading

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIThreadPoolStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIThreadPoolStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIThreadPoolStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), address(a3))

class ThreadPool(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun runAsync(handler0: (windows.foundation.IAsyncAction?) -> Unit): Unit {
            val operation = memScoped {
                val d0 = delegate1(guidOf(0x1d1a8b8bu, 0xfa66u, 0x414fu, 0x9cbdb65fc99d17fauL)) { a0 ->
                    val p0 = lent(a0) { windows.foundation.IAsyncAction(it) }
                    handler0(p0)
                    p0?.release()
                }
                defer { releaseRef(d0) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIThreadPoolStatics_6(factory("Windows.System.Threading.ThreadPool", guidOf(0xb6bf67ddu, 0x84bdu, 0x44f8u, 0xac1c93ebcb9dba91uL)), d0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun runAsync(handler0: (windows.foundation.IAsyncAction?) -> Unit, priority: Int): Unit {
            val operation = memScoped {
                val d0 = delegate1(guidOf(0x1d1a8b8bu, 0xfa66u, 0x414fu, 0x9cbdb65fc99d17fauL)) { a0 ->
                    val p0 = lent(a0) { windows.foundation.IAsyncAction(it) }
                    handler0(p0)
                    p0?.release()
                }
                defer { releaseRef(d0) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIThreadPoolStatics_7(factory("Windows.System.Threading.ThreadPool", guidOf(0xb6bf67ddu, 0x84bdu, 0x44f8u, 0xac1c93ebcb9dba91uL)), d0, priority, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun runAsync(handler0: (windows.foundation.IAsyncAction?) -> Unit, priority: Int, options: UInt): Unit {
            val operation = memScoped {
                val d0 = delegate1(guidOf(0x1d1a8b8bu, 0xfa66u, 0x414fu, 0x9cbdb65fc99d17fauL)) { a0 ->
                    val p0 = lent(a0) { windows.foundation.IAsyncAction(it) }
                    handler0(p0)
                    p0?.release()
                }
                defer { releaseRef(d0) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIThreadPoolStatics_8(factory("Windows.System.Threading.ThreadPool", guidOf(0xb6bf67ddu, 0x84bdu, 0x44f8u, 0xac1c93ebcb9dba91uL)), d0, priority, options, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
    }
}

private fun abiIThreadPoolTimer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIThreadPoolTimer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIThreadPoolTimer_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIThreadPoolTimerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIThreadPoolTimerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIThreadPoolTimerStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIThreadPoolTimerStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

class ThreadPoolTimer(ptr: COpaquePointer) : Inspectable(ptr) {
    val period: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIThreadPoolTimer_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val delay: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIThreadPoolTimer_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    fun cancel(): Unit = memScoped {
        checkHresult(abiIThreadPoolTimer_8(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x594ebe78u, 0x55eau, 0x4a88u, 0xa50d3402ae1f9cf2uL)
        fun createPeriodicTimer(handler0: (windows.system.threading.ThreadPoolTimer?) -> Unit, period: windows.foundation.TimeSpan): windows.system.threading.ThreadPoolTimer? = memScoped {
            val d0 = delegate1(guidOf(0xfaaea667u, 0xfbebu, 0x49cbu, 0xadb271184c556e43uL)) { a0 ->
                val p0 = lent(a0) { windows.system.threading.ThreadPoolTimer(it) }
                handler0(p0)
                p0?.release()
            }
            defer { releaseRef(d0) }
            val s1 = allocArray<LongVar>(1)
            period.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIThreadPoolTimerStatics_6(factory("Windows.System.Threading.ThreadPoolTimer", guidOf(0x1a8a9d02u, 0xe482u, 0x461bu, 0xb8c78efad1cce590uL)), d0, byValue(s1, 8L), out.ptr))
            out.value?.let { windows.system.threading.ThreadPoolTimer(it) }
        }
    
        fun createTimer(handler0: (windows.system.threading.ThreadPoolTimer?) -> Unit, delay: windows.foundation.TimeSpan): windows.system.threading.ThreadPoolTimer? = memScoped {
            val d0 = delegate1(guidOf(0xfaaea667u, 0xfbebu, 0x49cbu, 0xadb271184c556e43uL)) { a0 ->
                val p0 = lent(a0) { windows.system.threading.ThreadPoolTimer(it) }
                handler0(p0)
                p0?.release()
            }
            defer { releaseRef(d0) }
            val s1 = allocArray<LongVar>(1)
            delay.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIThreadPoolTimerStatics_7(factory("Windows.System.Threading.ThreadPoolTimer", guidOf(0x1a8a9d02u, 0xe482u, 0x461bu, 0xb8c78efad1cce590uL)), d0, byValue(s1, 8L), out.ptr))
            out.value?.let { windows.system.threading.ThreadPoolTimer(it) }
        }
    
        fun createPeriodicTimer(handler0: (windows.system.threading.ThreadPoolTimer?) -> Unit, period: windows.foundation.TimeSpan, destroyed: (windows.system.threading.ThreadPoolTimer?) -> Unit): windows.system.threading.ThreadPoolTimer? = memScoped {
            val d0 = delegate1(guidOf(0xfaaea667u, 0xfbebu, 0x49cbu, 0xadb271184c556e43uL)) { a0 ->
                val p0 = lent(a0) { windows.system.threading.ThreadPoolTimer(it) }
                handler0(p0)
                p0?.release()
            }
            defer { releaseRef(d0) }
            val s1 = allocArray<LongVar>(1)
            period.write(s1)
            val d2 = delegate1(guidOf(0x34ed19fau, 0x8384u, 0x4eb9u, 0x8209fb5094eeec35uL)) { a0 ->
                val p0 = lent(a0) { windows.system.threading.ThreadPoolTimer(it) }
                destroyed(p0)
                p0?.release()
            }
            defer { releaseRef(d2) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIThreadPoolTimerStatics_8(factory("Windows.System.Threading.ThreadPoolTimer", guidOf(0x1a8a9d02u, 0xe482u, 0x461bu, 0xb8c78efad1cce590uL)), d0, byValue(s1, 8L), d2, out.ptr))
            out.value?.let { windows.system.threading.ThreadPoolTimer(it) }
        }
    
        fun createTimer(handler0: (windows.system.threading.ThreadPoolTimer?) -> Unit, delay: windows.foundation.TimeSpan, destroyed: (windows.system.threading.ThreadPoolTimer?) -> Unit): windows.system.threading.ThreadPoolTimer? = memScoped {
            val d0 = delegate1(guidOf(0xfaaea667u, 0xfbebu, 0x49cbu, 0xadb271184c556e43uL)) { a0 ->
                val p0 = lent(a0) { windows.system.threading.ThreadPoolTimer(it) }
                handler0(p0)
                p0?.release()
            }
            defer { releaseRef(d0) }
            val s1 = allocArray<LongVar>(1)
            delay.write(s1)
            val d2 = delegate1(guidOf(0x34ed19fau, 0x8384u, 0x4eb9u, 0x8209fb5094eeec35uL)) { a0 ->
                val p0 = lent(a0) { windows.system.threading.ThreadPoolTimer(it) }
                destroyed(p0)
                p0?.release()
            }
            defer { releaseRef(d2) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIThreadPoolTimerStatics_9(factory("Windows.System.Threading.ThreadPoolTimer", guidOf(0x1a8a9d02u, 0xe482u, 0x461bu, 0xb8c78efad1cce590uL)), d0, byValue(s1, 8L), d2, out.ptr))
            out.value?.let { windows.system.threading.ThreadPoolTimer(it) }
        }
    
    }
}

object WorkItemOptions {
    const val None: Int = 0
    const val TimeSliced: Int = 1
}

object WorkItemPriority {
    const val Low: Int = -1
    const val Normal: Int = 0
    const val High: Int = 1
}

