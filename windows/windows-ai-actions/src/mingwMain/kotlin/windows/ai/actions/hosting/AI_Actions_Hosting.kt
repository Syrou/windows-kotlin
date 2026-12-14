@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ai.actions.hosting

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIClosable_6_100(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class ActionCatalog(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onChanged(handler: (windows.ai.actions.hosting.ActionCatalog?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0x6fc189b6u, 0xf223u, 0x5959u, 0x8676db86049c04d9uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ai.actions.hosting.ActionCatalog(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_100(query(this@ActionCatalog.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdbe7c537u, 0x66eau, 0x5394u, 0x90854fc19d78375cuL)
    }
}

private fun abiIActionDefinition_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionDefinition_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionDefinition_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionDefinition_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionDefinition2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionDefinition2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionDefinition2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionDefinition3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionDefinition4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionDefinition5_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ActionDefinition(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionDefinition_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionDefinition_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val iconFullPath: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionDefinition_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val packageFamilyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionDefinition_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displaysUI: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIActionDefinition2_6(query(this@ActionDefinition.ptr, guidOf(0xc1f44733u, 0xf563u, 0x54e2u, 0xbd2bdc4c732054cfuL)), out.ptr))
        out.value.toInt() != 0
    }
    val usesGenerativeAI: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIActionDefinition2_7(query(this@ActionDefinition.ptr, guidOf(0xc1f44733u, 0xf563u, 0x54e2u, 0xbd2bdc4c732054cfuL)), out.ptr))
        out.value.toInt() != 0
    }
    val schemaVersion: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIActionDefinition2_8(query(this@ActionDefinition.ptr, guidOf(0xc1f44733u, 0xf563u, 0x54e2u, 0xbd2bdc4c732054cfuL)), out.ptr))
        out.value
    }
    val packageRelativeApplicationId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionDefinition3_6(query(this@ActionDefinition.ptr, guidOf(0x89c9a7e0u, 0x4bfdu, 0x55f4u, 0x9eeddce2250114fauL)), out.ptr))
        takeHstring(out.value)
    }
    val isCurrentlyAvailable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIActionDefinition4_6(query(this@ActionDefinition.ptr, guidOf(0x6dd91071u, 0x8847u, 0x55b6u, 0x95189ff8de421eb7uL)), out.ptr))
        out.value.toInt() != 0
    }
    fun getIconFullPath(qualifierValues: windows.foundation.collections.PropertySet?): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionDefinition5_6(query(this@ActionDefinition.ptr, guidOf(0x5bea33efu, 0xd325u, 0x53a8u, 0x8db30d771f4d1e54uL)), qualifierValues?.ptr, out.ptr))
        takeHstring(out.value)
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_100(query(this@ActionDefinition.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfe766addu, 0x924du, 0x5231u, 0x855edac9e82c7e6cuL)
    }
}

private fun abiIActionEntityRegistrationInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionEntityRegistrationInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionEntityRegistrationInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionEntityRegistrationInfo_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class ActionEntityRegistrationInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    var name: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionEntityRegistrationInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIActionEntityRegistrationInfo_7(ptr, h0))
        }
    var kind: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActionEntityRegistrationInfo_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIActionEntityRegistrationInfo_9(ptr, value))
        }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_100(query(this@ActionEntityRegistrationInfo.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc3b92bdbu, 0x3c3u, 0x5a9eu, 0xb049002fa0405699uL)
    }
}

private fun abiIActionInstance_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionInstance_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionInstance_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionInstance_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ActionInstance(ptr: COpaquePointer) : Inspectable(ptr) {
    val displayInfo: windows.ai.actions.hosting.ActionInstanceDisplayInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionInstance_6(ptr, out.ptr))
        out.value?.let { windows.ai.actions.hosting.ActionInstanceDisplayInfo(it) }
    }
    val definition: windows.ai.actions.hosting.ActionDefinition? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionInstance_7(ptr, out.ptr))
        out.value?.let { windows.ai.actions.hosting.ActionDefinition(it) }
    }
    val context: windows.ai.actions.ActionInvocationContext? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionInstance_8(ptr, out.ptr))
        out.value?.let { windows.ai.actions.ActionInvocationContext(it) }
    }
    suspend fun invokeAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIActionInstance_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x809bcb6eu, 0xe6efu, 0x5f16u, 0xb89a06b8893df20euL)
    }
}

private fun abiIActionInstanceDisplayInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ActionInstanceDisplayInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionInstanceDisplayInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfcfdce21u, 0x678bu, 0x5602u, 0xb9dc2f4533a6f4b2uL)
    }
}

private fun abiIActionOverload_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionOverload_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActionOverload2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIActionOverload2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ActionOverload(ptr: COpaquePointer) : Inspectable(ptr) {
    val descriptionTemplate: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActionOverload_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun invokeAsync(context: windows.ai.actions.ActionInvocationContext?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIActionOverload_8(ptr, context?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun invokeFeedbackAsync(context: windows.ai.actions.ActionInvocationContext?, feedback: windows.ai.actions.ActionFeedback?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIActionOverload2_6(query(this@ActionOverload.ptr, guidOf(0x57ec9906u, 0x8231u, 0x5a9eu, 0x929fbf39e952eb93uL)), context?.ptr, feedback?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun getSupportsFeedback(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIActionOverload2_7(query(this@ActionOverload.ptr, guidOf(0x57ec9906u, 0x8231u, 0x5a9eu, 0x929fbf39e952eb93uL)), out.ptr))
        out.value.toInt() != 0
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_100(query(this@ActionOverload.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d184610u, 0xd09du, 0x5375u, 0x9849505c359dca01uL)
    }
}

