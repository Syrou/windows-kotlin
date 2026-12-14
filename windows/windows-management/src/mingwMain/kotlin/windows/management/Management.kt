@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.management

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIMdmAlert_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMdmAlert_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMdmAlert_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMdmAlert_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMdmAlert_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMdmAlert_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMdmAlert_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMdmAlert_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMdmAlert_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMdmAlert_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMdmAlert_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMdmAlert_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMdmAlert_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MdmAlert(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Management.MdmAlert"))
    var data: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMdmAlert_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMdmAlert_7(ptr, h0))
        }
    var format: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMdmAlert_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMdmAlert_9(ptr, value))
        }
    var mark: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMdmAlert_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMdmAlert_11(ptr, value))
        }
    var source: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMdmAlert_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMdmAlert_13(ptr, h0))
        }
    val status: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMdmAlert_14(ptr, out.ptr))
        out.value
    }
    var target: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMdmAlert_15(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMdmAlert_16(ptr, h0))
        }
    var type: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMdmAlert_17(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMdmAlert_18(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0fbc327u, 0x28c1u, 0x4b52u, 0xa548c5807caf70b6uL)
    }
}

object MdmAlertDataType {
    const val String: Int = 0
    const val Base64: Int = 1
    const val Boolean: Int = 2
    const val Integer: Int = 3
}

object MdmAlertMark {
    const val None: Int = 0
    const val Fatal: Int = 1
    const val Critical: Int = 2
    const val Warning: Int = 3
    const val Informational: Int = 4
}

val IID_IVectorView_MdmAlert: CValue<GUID> get() = guidOf(0x2b94038cu, 0x24aau, 0x5261u, 0x80d8c90f7970644auL)

private fun abiIVectorView_1_6_11068(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_11069(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_MdmAlert(ptr: COpaquePointer) : ComVector<windows.management.MdmAlert?>(ptr) {
    override operator fun get(index: UInt): windows.management.MdmAlert? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_11068(ptr, index, out.ptr))
        out.value?.let { windows.management.MdmAlert(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_11069(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b94038cu, 0x24aau, 0x5261u, 0x80d8c90f7970644auL)
    }
}

private fun abiIMdmSession_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMdmSession_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMdmSession_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMdmSession_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMdmSession_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMdmSession_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMdmSession_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_MdmAlert: CValue<GUID> get() = guidOf(0xa0a617dcu, 0x210cu, 0x529fu, 0xb5e929aeceebb5a8uL)

val IID_IIterator_MdmAlert: CValue<GUID> get() = guidOf(0xb4a6ebeau, 0xb19fu, 0x5da5u, 0xb3d1e859f1f4df17uL)

private fun abiIIterator_1_6_11077(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_11078(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_11079(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_MdmAlert(ptr: COpaquePointer) : ComIterator<windows.management.MdmAlert?>(ptr) {
    override val current: windows.management.MdmAlert? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_11077(ptr, out.ptr))
        out.value?.let { windows.management.MdmAlert(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_11078(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_11079(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb4a6ebeau, 0xb19fu, 0x5da5u, 0xb3d1e859f1f4df17uL)
    }
}

private fun abiIIterable_1_6_11080(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_MdmAlert(ptr: COpaquePointer) : ComIterable<windows.management.MdmAlert?>(ptr) {
    override fun first(): windows.management.IIterator_MdmAlert? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_11080(ptr, out.ptr))
        out.value?.let { windows.management.IIterator_MdmAlert(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa0a617dcu, 0x210cu, 0x529fu, 0xb5e929aeceebb5a8uL)
    }
}

private fun abiIMdmSession_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class MdmSession(ptr: COpaquePointer) : Inspectable(ptr) {
    val alerts: windows.management.IVectorView_MdmAlert? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMdmSession_6(ptr, out.ptr))
        out.value?.let { windows.management.IVectorView_MdmAlert(it) }
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMdmSession_7(ptr, out))
        windows.foundation.HResult.read(out)
    }
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMdmSession_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMdmSession_9(ptr, out.ptr))
        out.value
    }
    suspend fun attachAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMdmSession_10(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun delete(): Unit = memScoped {
        checkHresult(abiIMdmSession_11(ptr))
        Unit
    }
    suspend fun startAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMdmSession_12(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun startAsync(alerts: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = alerts?.let { query(it.ptr, guidOf(0xa0a617dcu, 0x210cu, 0x529fu, 0xb5e929aeceebb5a8uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMdmSession_13(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfe89314cu, 0x8f64u, 0x4797u, 0xa9d79d88f86ae166uL)
    }
}

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_11068(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_11069(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIMdmSessionManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMdmSessionManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMdmSessionManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMdmSessionManagerStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class MdmSessionManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val sessionIds: windows.management.IVectorView_String? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMdmSessionManagerStatics_6(factory("Windows.Management.MdmSessionManager", guidOf(0xcf4ad959u, 0xf745u, 0x4b79u, 0x9b5cde0bf8efe44buL)), out.ptr))
            out.value?.let { windows.management.IVectorView_String(it) }
        }
    
        fun tryCreateSession(): windows.management.MdmSession? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMdmSessionManagerStatics_7(factory("Windows.Management.MdmSessionManager", guidOf(0xcf4ad959u, 0xf745u, 0x4b79u, 0x9b5cde0bf8efe44buL)), out.ptr))
            out.value?.let { windows.management.MdmSession(it) }
        }
    
        fun deleteSessionById(sessionId: String): Unit = memScoped {
            val h0 = hstringOf(sessionId)
            checkHresult(abiIMdmSessionManagerStatics_8(factory("Windows.Management.MdmSessionManager", guidOf(0xcf4ad959u, 0xf745u, 0x4b79u, 0x9b5cde0bf8efe44buL)), h0))
            Unit
        }
    
        fun getSessionById(sessionId: String): windows.management.MdmSession? = memScoped {
            val h0 = hstringOf(sessionId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMdmSessionManagerStatics_9(factory("Windows.Management.MdmSessionManager", guidOf(0xcf4ad959u, 0xf745u, 0x4b79u, 0x9b5cde0bf8efe44buL)), h0, out.ptr))
            out.value?.let { windows.management.MdmSession(it) }
        }
    
    }
}

object MdmSessionState {
    const val NotStarted: Int = 0
    const val Starting: Int = 1
    const val Connecting: Int = 2
    const val Communicating: Int = 3
    const val AlertStatusAvailable: Int = 4
    const val Retrying: Int = 5
    const val Completed: Int = 6
}

