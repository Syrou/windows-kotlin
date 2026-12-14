@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ai.actions.provider

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIActionFeedbackHandler_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class IActionFeedbackHandler(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun processFeedbackAsync(context: windows.ai.actions.ActionInvocationContext?, feedback: windows.ai.actions.ActionFeedback?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIActionFeedbackHandler_6(ptr, context?.ptr, feedback?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa3fc3c51u, 0xa8c6u, 0x52c8u, 0xad7737bf3e2b565cuL)
    }
}

private fun abiIActionProvider_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IActionProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun invokeAsync(context: windows.ai.actions.ActionInvocationContext?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIActionProvider_6(ptr, context?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x62906c47u, 0x3d07u, 0x55f1u, 0xaefa1522505afbbeuL)
    }
}

