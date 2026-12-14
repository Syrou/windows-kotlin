@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.userdatatasks.dataprovider

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIUserDataTaskDataProviderConnection_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class UserDataTaskDataProviderConnection(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onCreateOrUpdateTaskRequested(handler: (windows.applicationmodel.userdatatasks.dataprovider.UserDataTaskDataProviderConnection?, windows.applicationmodel.userdatatasks.dataprovider.UserDataTaskListCreateOrUpdateTaskRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x28adf45cu, 0x6807u, 0x5590u, 0xa7f1934747937592uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.userdatatasks.dataprovider.UserDataTaskDataProviderConnection(it) }
            val p1 = lent(a1) { windows.applicationmodel.userdatatasks.dataprovider.UserDataTaskListCreateOrUpdateTaskRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSyncRequested(handler: (windows.applicationmodel.userdatatasks.dataprovider.UserDataTaskDataProviderConnection?, windows.applicationmodel.userdatatasks.dataprovider.UserDataTaskListSyncManagerSyncRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xb164e8efu, 0x167cu, 0x5852u, 0xa7920930b4001871uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.userdatatasks.dataprovider.UserDataTaskDataProviderConnection(it) }
            val p1 = lent(a1) { windows.applicationmodel.userdatatasks.dataprovider.UserDataTaskListSyncManagerSyncRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSkipOccurrenceRequested(handler: (windows.applicationmodel.userdatatasks.dataprovider.UserDataTaskDataProviderConnection?, windows.applicationmodel.userdatatasks.dataprovider.UserDataTaskListSkipOccurrenceRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x887b178u, 0xc546u, 0x5ac8u, 0xae103292ab5265bcuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.userdatatasks.dataprovider.UserDataTaskDataProviderConnection(it) }
            val p1 = lent(a1) { windows.applicationmodel.userdatatasks.dataprovider.UserDataTaskListSkipOccurrenceRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCompleteTaskRequested(handler: (windows.applicationmodel.userdatatasks.dataprovider.UserDataTaskDataProviderConnection?, windows.applicationmodel.userdatatasks.dataprovider.UserDataTaskListCompleteTaskRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x6035f9f7u, 0xd4c5u, 0x5394u, 0xb0e35d606987ba47uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.userdatatasks.dataprovider.UserDataTaskDataProviderConnection(it) }
            val p1 = lent(a1) { windows.applicationmodel.userdatatasks.dataprovider.UserDataTaskListCompleteTaskRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDeleteTaskRequested(handler: (windows.applicationmodel.userdatatasks.dataprovider.UserDataTaskDataProviderConnection?, windows.applicationmodel.userdatatasks.dataprovider.UserDataTaskListDeleteTaskRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0xb18e688u, 0xb269u, 0x5ca2u, 0xa8f3d6d10f0fb320uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.userdatatasks.dataprovider.UserDataTaskDataProviderConnection(it) }
            val p1 = lent(a1) { windows.applicationmodel.userdatatasks.dataprovider.UserDataTaskListDeleteTaskRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIUserDataTaskDataProviderConnection_16(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ff39d1du, 0xa447u, 0x428bu, 0xafe9e5402bdeb041uL)
    }
}

private fun abiIUserDataTaskDataProviderTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserDataTaskDataProviderTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val connection: windows.applicationmodel.userdatatasks.dataprovider.UserDataTaskDataProviderConnection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskDataProviderTriggerDetails_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.userdatatasks.dataprovider.UserDataTaskDataProviderConnection(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae273202u, 0xb1c9u, 0x453eu, 0xafc5b30af3bd217duL)
    }
}

private fun abiIUserDataTaskListCompleteTaskRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskListCompleteTaskRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskListCompleteTaskRequest_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUserDataTaskListCompleteTaskRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserDataTaskListCompleteTaskRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val taskListId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskListCompleteTaskRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val taskId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskListCompleteTaskRequest_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun reportCompletedAsync(completedTaskId: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(completedTaskId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataTaskListCompleteTaskRequest_8(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataTaskListCompleteTaskRequest_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf65e14a3u, 0x1a42u, 0x49dau, 0x85522873e52c55ebuL)
    }
}

private fun abiIUserDataTaskListCompleteTaskRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskListCompleteTaskRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserDataTaskListCompleteTaskRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.userdatatasks.dataprovider.UserDataTaskListCompleteTaskRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskListCompleteTaskRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.userdatatasks.dataprovider.UserDataTaskListCompleteTaskRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskListCompleteTaskRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd77c393du, 0x4cf2u, 0x48adu, 0x87fd963f0eaa7a95uL)
    }
}

private fun abiIUserDataTaskListCreateOrUpdateTaskRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskListCreateOrUpdateTaskRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskListCreateOrUpdateTaskRequest_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUserDataTaskListCreateOrUpdateTaskRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserDataTaskListCreateOrUpdateTaskRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val taskListId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskListCreateOrUpdateTaskRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val task: windows.applicationmodel.userdatatasks.UserDataTask? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskListCreateOrUpdateTaskRequest_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.userdatatasks.UserDataTask(it) }
    }
    suspend fun reportCompletedAsync(createdOrUpdatedUserDataTask: windows.applicationmodel.userdatatasks.UserDataTask?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataTaskListCreateOrUpdateTaskRequest_8(ptr, createdOrUpdatedUserDataTask?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataTaskListCreateOrUpdateTaskRequest_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2133772cu, 0x55c2u, 0x4300u, 0x827904326e07cce4uL)
    }
}

private fun abiIUserDataTaskListCreateOrUpdateTaskRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskListCreateOrUpdateTaskRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserDataTaskListCreateOrUpdateTaskRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.userdatatasks.dataprovider.UserDataTaskListCreateOrUpdateTaskRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskListCreateOrUpdateTaskRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.userdatatasks.dataprovider.UserDataTaskListCreateOrUpdateTaskRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskListCreateOrUpdateTaskRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x12c55a52u, 0xe378u, 0x419bu, 0xae38a5e9e604476euL)
    }
}

private fun abiIUserDataTaskListDeleteTaskRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskListDeleteTaskRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskListDeleteTaskRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskListDeleteTaskRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserDataTaskListDeleteTaskRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val taskListId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskListDeleteTaskRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val taskId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskListDeleteTaskRequest_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun reportCompletedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataTaskListDeleteTaskRequest_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataTaskListDeleteTaskRequest_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b863c68u, 0x7657u, 0x4f3du, 0xb074d47ec8df07e7uL)
    }
}

private fun abiIUserDataTaskListDeleteTaskRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskListDeleteTaskRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserDataTaskListDeleteTaskRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.userdatatasks.dataprovider.UserDataTaskListDeleteTaskRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskListDeleteTaskRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.userdatatasks.dataprovider.UserDataTaskListDeleteTaskRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskListDeleteTaskRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6063dad9u, 0xf562u, 0x4145u, 0x8efed50078c92b7fuL)
    }
}

private fun abiIUserDataTaskListSkipOccurrenceRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskListSkipOccurrenceRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskListSkipOccurrenceRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskListSkipOccurrenceRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserDataTaskListSkipOccurrenceRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val taskListId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskListSkipOccurrenceRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val taskId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskListSkipOccurrenceRequest_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun reportCompletedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataTaskListSkipOccurrenceRequest_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataTaskListSkipOccurrenceRequest_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab87e34du, 0x1cd3u, 0x431cu, 0x9f58089aa4338d85uL)
    }
}

private fun abiIUserDataTaskListSkipOccurrenceRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskListSkipOccurrenceRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserDataTaskListSkipOccurrenceRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.userdatatasks.dataprovider.UserDataTaskListSkipOccurrenceRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskListSkipOccurrenceRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.userdatatasks.dataprovider.UserDataTaskListSkipOccurrenceRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskListSkipOccurrenceRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7a3b924au, 0xcc2fu, 0x4e7bu, 0xaacda5b9d29cfa4euL)
    }
}

private fun abiIUserDataTaskListSyncManagerSyncRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskListSyncManagerSyncRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskListSyncManagerSyncRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserDataTaskListSyncManagerSyncRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val taskListId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskListSyncManagerSyncRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun reportCompletedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataTaskListSyncManagerSyncRequest_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataTaskListSyncManagerSyncRequest_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40a73807u, 0x7590u, 0x4149u, 0xae19b211431a9f48uL)
    }
}

private fun abiIUserDataTaskListSyncManagerSyncRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataTaskListSyncManagerSyncRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserDataTaskListSyncManagerSyncRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.userdatatasks.dataprovider.UserDataTaskListSyncManagerSyncRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskListSyncManagerSyncRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.userdatatasks.dataprovider.UserDataTaskListSyncManagerSyncRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataTaskListSyncManagerSyncRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ead1c12u, 0x768eu, 0x43bdu, 0x83855cdc351ffdeauL)
    }
}

