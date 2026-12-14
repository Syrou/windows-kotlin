@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.userdatatasks

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIUserDataTask_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTask_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTask_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTask_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_DateTime: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)

private fun abiIReference_1_6_4254(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_DateTime(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_4254(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)
    }
}

private fun abiIUserDataTask_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTask_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTask_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTask_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTask_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTask_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUserDataTask_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTask_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTask_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTask_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTask_20(self: COpaquePointer?, a0: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUserDataTask_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTask_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTask_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTask_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTask_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTask_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTask_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTask_28(self: COpaquePointer?, a0: Int): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUserDataTask_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTask_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTask_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTask_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserDataTask(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.UserDataTasks.UserDataTask"))
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTask_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val listId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTask_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    var remoteId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTask_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIUserDataTask_9(ptr, h0))
        }
    var completedDate: windows.applicationmodel.userdatatasks.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTask_10(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.userdatatasks.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIUserDataTask_11(ptr, q0))
        }
    var details: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTask_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIUserDataTask_13(ptr, h0))
        }
    var detailsKind: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUserDataTask_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUserDataTask_15(ptr, value))
        }
    var dueDate: windows.applicationmodel.userdatatasks.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTask_16(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.userdatatasks.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIUserDataTask_17(ptr, q0))
        }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUserDataTask_18(ptr, out.ptr))
        out.value
    }
    var priority: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUserDataTask_19(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUserDataTask_20(ptr, value))
        }
    var recurrenceProperties: windows.applicationmodel.userdatatasks.UserDataTaskRecurrenceProperties?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTask_21(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.userdatatasks.UserDataTaskRecurrenceProperties(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIUserDataTask_22(ptr, value?.ptr))
        }
    var regenerationProperties: windows.applicationmodel.userdatatasks.UserDataTaskRegenerationProperties?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTask_23(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.userdatatasks.UserDataTaskRegenerationProperties(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIUserDataTask_24(ptr, value?.ptr))
        }
    var reminder: windows.applicationmodel.userdatatasks.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTask_25(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.userdatatasks.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIUserDataTask_26(ptr, q0))
        }
    var sensitivity: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUserDataTask_27(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUserDataTask_28(ptr, value))
        }
    var subject: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTask_29(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIUserDataTask_30(ptr, h0))
        }
    var startDate: windows.applicationmodel.userdatatasks.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTask_31(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.userdatatasks.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIUserDataTask_32(ptr, q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7c6585d1u, 0xe0d4u, 0x4f99u, 0xaee2bc2d5ddadf4cuL)
    }
}

val IID_IVectorView_UserDataTask: CValue<GUID> get() = guidOf(0xcfeaf9bu, 0x8758u, 0x5aa6u, 0x980632b0ea40d4b8uL)

private fun abiIVectorView_1_6_4278(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_4279(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_UserDataTask(ptr: COpaquePointer) : ComVector<windows.applicationmodel.userdatatasks.UserDataTask?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.userdatatasks.UserDataTask? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_4278(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.userdatatasks.UserDataTask(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_4279(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcfeaf9bu, 0x8758u, 0x5aa6u, 0x980632b0ea40d4b8uL)
    }
}

private fun abiIUserDataTaskBatch_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserDataTaskBatch(ptr: COpaquePointer) : Inspectable(ptr) {
    val tasks: windows.applicationmodel.userdatatasks.IVectorView_UserDataTask? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskBatch_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.userdatatasks.IVectorView_UserDataTask(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x382da5feu, 0x20b5u, 0x431cu, 0x8f42a5d292ec930cuL)
    }
}

object UserDataTaskDaysOfWeek {
    const val None: Int = 0
    const val Sunday: Int = 1
    const val Monday: Int = 2
    const val Tuesday: Int = 4
    const val Wednesday: Int = 8
    const val Thursday: Int = 16
    const val Friday: Int = 32
    const val Saturday: Int = 64
}

object UserDataTaskDetailsKind {
    const val PlainText: Int = 0
    const val Html: Int = 1
}

object UserDataTaskKind {
    const val Single: Int = 0
    const val Recurring: Int = 1
    const val Regenerating: Int = 2
}

private fun abiIUserDataTaskList_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskList_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskList_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskList_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskList_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskList_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskList_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUserDataTaskList_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskList_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUserDataTaskList_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskList_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskList_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskList_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskList_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_UserDataTask: CValue<GUID> get() = guidOf(0xb8b749b1u, 0xa847u, 0x5c34u, 0x866cea560cde1f49uL)

private fun abiIUserDataTaskList_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUserDataTaskList_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUserDataTaskList_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUserDataTaskList_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskList_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserDataTaskList(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskList_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val userDataAccountId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskList_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    var displayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskList_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIUserDataTaskList_9(ptr, h0))
        }
    val sourceDisplayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskList_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    var otherAppReadAccess: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUserDataTaskList_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUserDataTaskList_12(ptr, value))
        }
    var otherAppWriteAccess: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUserDataTaskList_13(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUserDataTaskList_14(ptr, value))
        }
    val limitedWriteOperations: windows.applicationmodel.userdatatasks.UserDataTaskListLimitedWriteOperations? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskList_15(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.userdatatasks.UserDataTaskListLimitedWriteOperations(it) }
    }
    val syncManager: windows.applicationmodel.userdatatasks.UserDataTaskListSyncManager? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskList_16(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.userdatatasks.UserDataTaskListSyncManager(it) }
    }
    suspend fun registerSyncManagerAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataTaskList_17(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun getTaskReader(): windows.applicationmodel.userdatatasks.UserDataTaskReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskList_18(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.userdatatasks.UserDataTaskReader(it) }
    }
    fun getTaskReader(options: windows.applicationmodel.userdatatasks.UserDataTaskQueryOptions?): windows.applicationmodel.userdatatasks.UserDataTaskReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskList_19(ptr, options?.ptr, out.ptr))
        out.value?.let { windows.applicationmodel.userdatatasks.UserDataTaskReader(it) }
    }
    suspend fun getTaskAsync(userDataTask: String): windows.applicationmodel.userdatatasks.UserDataTask? {
        val operation = memScoped {
            val h0 = hstringOf(userDataTask)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataTaskList_20(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa731c0cdu, 0x206du, 0x5af8u, 0xad6485b7200f4ce2uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.userdatatasks.UserDataTask(it) }
            }
        }
    }
    suspend fun saveTaskAsync(userDataTask: windows.applicationmodel.userdatatasks.UserDataTask?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataTaskList_21(ptr, userDataTask?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun deleteTaskAsync(userDataTaskId: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(userDataTaskId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataTaskList_22(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun deleteAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataTaskList_23(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun saveAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataTaskList_24(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x49412e39u, 0x7c1du, 0x4df1u, 0xbed3314b7cbf5e4euL)
    }
}

val IID_IAsyncOperation_String: CValue<GUID> get() = guidOf(0x3e1fe603u, 0xf897u, 0x5263u, 0xb3280806426b8a79uL)

private fun abiIUserDataTaskListLimitedWriteOperations_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIUserDataTaskListLimitedWriteOperations_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUserDataTaskListLimitedWriteOperations_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUserDataTaskListLimitedWriteOperations_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class UserDataTaskListLimitedWriteOperations(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun tryCompleteTaskAsync(userDataTaskId: String): String {
        val operation = memScoped {
            val h0 = hstringOf(userDataTaskId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataTaskListLimitedWriteOperations_6(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                takeHstring(out.value)
            }
        }
    }
    suspend fun tryCreateOrUpdateTaskAsync(userDataTask: windows.applicationmodel.userdatatasks.UserDataTask?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataTaskListLimitedWriteOperations_7(ptr, userDataTask?.ptr, out.ptr))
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
    suspend fun tryDeleteTaskAsync(userDataTaskId: String): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(userDataTaskId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataTaskListLimitedWriteOperations_8(ptr, h0, out.ptr))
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
    suspend fun trySkipOccurrenceAsync(userDataTaskId: String): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(userDataTaskId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataTaskListLimitedWriteOperations_9(ptr, h0, out.ptr))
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
        val IID: CValue<GUID> get() = guidOf(0x7aa267f2u, 0x6078u, 0x4183u, 0x919e4f29f19cfae9uL)
    }
}

object UserDataTaskListOtherAppReadAccess {
    const val Full: Int = 0
    const val SystemOnly: Int = 1
    const val None: Int = 2
}

object UserDataTaskListOtherAppWriteAccess {
    const val Limited: Int = 0
    const val None: Int = 1
}

private fun abiIUserDataTaskListSyncManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskListSyncManager_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIUserDataTaskListSyncManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskListSyncManager_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIUserDataTaskListSyncManager_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskListSyncManager_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUserDataTaskListSyncManager_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserDataTaskListSyncManager(ptr: COpaquePointer) : Inspectable(ptr) {
    var lastAttemptedSyncTime: windows.foundation.DateTime
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIUserDataTaskListSyncManager_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIUserDataTaskListSyncManager_7(ptr, byValue(s0, 8L)))
        }
    var lastSuccessfulSyncTime: windows.foundation.DateTime
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIUserDataTaskListSyncManager_8(ptr, out))
        windows.foundation.DateTime.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIUserDataTaskListSyncManager_9(ptr, byValue(s0, 8L)))
        }
    var status: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUserDataTaskListSyncManager_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUserDataTaskListSyncManager_11(ptr, value))
        }
    suspend fun syncAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataTaskListSyncManager_12(ptr, out.ptr))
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
    fun onSyncStatusChanged(handler: (windows.applicationmodel.userdatatasks.UserDataTaskListSyncManager?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 13, 14, delegate2(guidOf(0x3e790f2u, 0xeacfu, 0x53ebu, 0x90606bfeec5bc375uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.userdatatasks.UserDataTaskListSyncManager(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8e591a95u, 0x1dcfu, 0x469fu, 0x93ecba48bb553c6buL)
    }
}

object UserDataTaskListSyncStatus {
    const val Idle: Int = 0
    const val Syncing: Int = 1
    const val UpToDate: Int = 2
    const val AuthenticationError: Int = 3
    const val PolicyError: Int = 4
    const val UnknownError: Int = 5
}

val IID_IAsyncOperation_UserDataTaskStore: CValue<GUID> get() = guidOf(0xe02c4e60u, 0x78aau, 0x5eb8u, 0xbadbead22dca9679uL)

private fun abiIUserDataTaskManager_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUserDataTaskManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class UserDataTaskManager(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun requestStoreAsync(accessType: Int): windows.applicationmodel.userdatatasks.UserDataTaskStore? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataTaskManager_6(ptr, accessType, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x33c9c615u, 0x2f80u, 0x587du, 0x9f51027ec457b7a3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.userdatatasks.UserDataTaskStore(it) }
            }
        }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskManager_7(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8451c914u, 0xe60bu, 0x48a9u, 0x92117fb8a56cb84cuL)
        fun getDefault(): windows.applicationmodel.userdatatasks.UserDataTaskManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataTaskManagerStatics_6(factory("Windows.ApplicationModel.UserDataTasks.UserDataTaskManager", guidOf(0xb35539f8u, 0xc502u, 0x47fcu, 0xa81e100883719d55uL)), out.ptr))
            out.value?.let { windows.applicationmodel.userdatatasks.UserDataTaskManager(it) }
        }
    
        fun getForUser(user: windows.system.User?): windows.applicationmodel.userdatatasks.UserDataTaskManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataTaskManagerStatics_7(factory("Windows.ApplicationModel.UserDataTasks.UserDataTaskManager", guidOf(0xb35539f8u, 0xc502u, 0x47fcu, 0xa81e100883719d55uL)), user?.ptr, out.ptr))
            out.value?.let { windows.applicationmodel.userdatatasks.UserDataTaskManager(it) }
        }
    
    }
}

object UserDataTaskPriority {
    const val Normal: Int = 0
    const val Low: Int = -1
    const val High: Int = 1
}

object UserDataTaskQueryKind {
    const val All: Int = 0
    const val Incomplete: Int = 1
    const val Complete: Int = 2
}

private fun abiIUserDataTaskQueryOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskQueryOptions_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUserDataTaskQueryOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskQueryOptions_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class UserDataTaskQueryOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.UserDataTasks.UserDataTaskQueryOptions"))
    var sortProperty: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUserDataTaskQueryOptions_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUserDataTaskQueryOptions_7(ptr, value))
        }
    var kind: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUserDataTaskQueryOptions_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUserDataTaskQueryOptions_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x959f27edu, 0x909au, 0x4d30u, 0x8c1b331d8fe667e2uL)
    }
}

object UserDataTaskQuerySortProperty {
    const val DueDate: Int = 0
}

val IID_IAsyncOperation_UserDataTaskBatch: CValue<GUID> get() = guidOf(0xd36b10dfu, 0x1cabu, 0x544cu, 0x8c2e3c7bc4d24b24uL)

private fun abiIUserDataTaskReader_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserDataTaskReader(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun readBatchAsync(): windows.applicationmodel.userdatatasks.UserDataTaskBatch? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataTaskReader_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xe63bf8b8u, 0x91f0u, 0x5f13u, 0xa1c9dee1879d0a52uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.userdatatasks.UserDataTaskBatch(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3e688b1u, 0x4ccfu, 0x4500u, 0x883be76290cfed63uL)
    }
}

private fun abiIUserDataTaskRecurrenceProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskRecurrenceProperties_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

val IID_IReference_Int32: CValue<GUID> get() = guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)

class IReference_Int32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIReference_1_6_4254(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)
    }
}

private fun abiIUserDataTaskRecurrenceProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskRecurrenceProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskRecurrenceProperties_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskRecurrenceProperties_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskRecurrenceProperties_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskRecurrenceProperties_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

val IID_IReference_UserDataTaskDaysOfWeek: CValue<GUID> get() = guidOf(0x903861c5u, 0xd29du, 0x5083u, 0xa03d6b2a0233dccauL)

class IReference_UserDataTaskDaysOfWeek(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIReference_1_6_4254(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x903861c5u, 0xd29du, 0x5083u, 0xa03d6b2a0233dccauL)
    }
}

private fun abiIUserDataTaskRecurrenceProperties_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskRecurrenceProperties_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_UserDataTaskWeekOfMonth: CValue<GUID> get() = guidOf(0x5246fa7fu, 0xf9e9u, 0x5574u, 0x80f74aa359b0023duL)

class IReference_UserDataTaskWeekOfMonth(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIReference_1_6_4254(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5246fa7fu, 0xf9e9u, 0x5574u, 0x80f74aa359b0023duL)
    }
}

private fun abiIUserDataTaskRecurrenceProperties_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskRecurrenceProperties_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskRecurrenceProperties_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskRecurrenceProperties_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskRecurrenceProperties_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskRecurrenceProperties_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserDataTaskRecurrenceProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.UserDataTasks.UserDataTaskRecurrenceProperties"))
    var unit: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUserDataTaskRecurrenceProperties_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUserDataTaskRecurrenceProperties_7(ptr, value))
        }
    var occurrences: windows.applicationmodel.userdatatasks.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskRecurrenceProperties_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.userdatatasks.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIUserDataTaskRecurrenceProperties_9(ptr, q0))
        }
    var until: windows.applicationmodel.userdatatasks.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskRecurrenceProperties_10(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.userdatatasks.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIUserDataTaskRecurrenceProperties_11(ptr, q0))
        }
    var interval: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUserDataTaskRecurrenceProperties_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUserDataTaskRecurrenceProperties_13(ptr, value))
        }
    var daysOfWeek: windows.applicationmodel.userdatatasks.IReference_UserDataTaskDaysOfWeek?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskRecurrenceProperties_14(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.userdatatasks.IReference_UserDataTaskDaysOfWeek(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x903861c5u, 0xd29du, 0x5083u, 0xa03d6b2a0233dccauL)) }
            checkHresult(abiIUserDataTaskRecurrenceProperties_15(ptr, q0))
        }
    var weekOfMonth: windows.applicationmodel.userdatatasks.IReference_UserDataTaskWeekOfMonth?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskRecurrenceProperties_16(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.userdatatasks.IReference_UserDataTaskWeekOfMonth(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5246fa7fu, 0xf9e9u, 0x5574u, 0x80f74aa359b0023duL)) }
            checkHresult(abiIUserDataTaskRecurrenceProperties_17(ptr, q0))
        }
    var month: windows.applicationmodel.userdatatasks.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskRecurrenceProperties_18(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.userdatatasks.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIUserDataTaskRecurrenceProperties_19(ptr, q0))
        }
    var day: windows.applicationmodel.userdatatasks.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskRecurrenceProperties_20(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.userdatatasks.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIUserDataTaskRecurrenceProperties_21(ptr, q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73df80b0u, 0x27c6u, 0x40ceu, 0xb1499cd41485a69euL)
    }
}

object UserDataTaskRecurrenceUnit {
    const val Daily: Int = 0
    const val Weekly: Int = 1
    const val Monthly: Int = 2
    const val MonthlyOnDay: Int = 3
    const val Yearly: Int = 4
    const val YearlyOnDay: Int = 5
}

private fun abiIUserDataTaskRegenerationProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskRegenerationProperties_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUserDataTaskRegenerationProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskRegenerationProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskRegenerationProperties_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskRegenerationProperties_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskRegenerationProperties_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskRegenerationProperties_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class UserDataTaskRegenerationProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.UserDataTasks.UserDataTaskRegenerationProperties"))
    var unit: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUserDataTaskRegenerationProperties_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUserDataTaskRegenerationProperties_7(ptr, value))
        }
    var occurrences: windows.applicationmodel.userdatatasks.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskRegenerationProperties_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.userdatatasks.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIUserDataTaskRegenerationProperties_9(ptr, q0))
        }
    var until: windows.applicationmodel.userdatatasks.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskRegenerationProperties_10(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.userdatatasks.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIUserDataTaskRegenerationProperties_11(ptr, q0))
        }
    var interval: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUserDataTaskRegenerationProperties_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUserDataTaskRegenerationProperties_13(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92ab0007u, 0x90eu, 0x4704u, 0xbb5c84fc0b0d9c31uL)
    }
}

object UserDataTaskRegenerationUnit {
    const val Daily: Int = 0
    const val Weekly: Int = 1
    const val Monthly: Int = 2
    const val Yearly: Int = 4
}

object UserDataTaskSensitivity {
    const val Public: Int = 0
    const val Private: Int = 1
}

val IID_IAsyncOperation_UserDataTaskList: CValue<GUID> get() = guidOf(0xd9274ef2u, 0x63e0u, 0x544cu, 0x8db2fe2d5b825d9euL)

private fun abiIUserDataTaskStore_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUserDataTaskStore_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IAsyncOperation_IVectorView_UserDataTaskList: CValue<GUID> get() = guidOf(0x2a4e06eeu, 0x9030u, 0x5ce6u, 0xad7fcf551795765duL)

private fun abiIUserDataTaskStore_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_UserDataTaskList(ptr: COpaquePointer) : ComVector<windows.applicationmodel.userdatatasks.UserDataTaskList?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.userdatatasks.UserDataTaskList? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_4278(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.userdatatasks.UserDataTaskList(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_4279(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x910e3aeu, 0x2075u, 0x5486u, 0x866ff1590ade3616uL)
    }
}

private fun abiIUserDataTaskStore_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class UserDataTaskStore(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun createListAsync(name: String): windows.applicationmodel.userdatatasks.UserDataTaskList? {
        val operation = memScoped {
            val h0 = hstringOf(name)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataTaskStore_6(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xeefb814au, 0x6af7u, 0x5d59u, 0xbf3fb6c73b8c74a2uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.userdatatasks.UserDataTaskList(it) }
            }
        }
    }
    suspend fun createListAsync(name: String, userDataAccountId: String): windows.applicationmodel.userdatatasks.UserDataTaskList? {
        val operation = memScoped {
            val h0 = hstringOf(name)
            val h1 = hstringOf(userDataAccountId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataTaskStore_7(ptr, h0, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xeefb814au, 0x6af7u, 0x5d59u, 0xbf3fb6c73b8c74a2uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.userdatatasks.UserDataTaskList(it) }
            }
        }
    }
    suspend fun findListsAsync(): windows.applicationmodel.userdatatasks.IVectorView_UserDataTaskList? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataTaskStore_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x4aba8568u, 0x5231u, 0x526cu, 0xb2e4805006b8ef2fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.userdatatasks.IVectorView_UserDataTaskList(it) }
            }
        }
    }
    suspend fun getListAsync(taskListId: String): windows.applicationmodel.userdatatasks.UserDataTaskList? {
        val operation = memScoped {
            val h0 = hstringOf(taskListId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataTaskStore_9(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xeefb814au, 0x6af7u, 0x5d59u, 0xbf3fb6c73b8c74a2uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.userdatatasks.UserDataTaskList(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf06a9cb0u, 0xf1dbu, 0x45bau, 0x8a62086004c0213duL)
    }
}

object UserDataTaskStoreAccessType {
    const val AppTasksReadWrite: Int = 0
    const val AllTasksLimitedReadWrite: Int = 1
}

object UserDataTaskWeekOfMonth {
    const val First: Int = 0
    const val Second: Int = 1
    const val Third: Int = 2
    const val Fourth: Int = 3
    const val Last: Int = 4
}

