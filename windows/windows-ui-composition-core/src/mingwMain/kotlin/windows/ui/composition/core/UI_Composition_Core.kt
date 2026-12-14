@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.composition.core

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiICompositorController_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositorController_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICompositorController_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_21357(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class CompositorController(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Composition.Core.CompositorController"))
    val compositor: windows.ui.composition.Compositor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositorController_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.Compositor(it) }
    }
    fun commit(): Unit = memScoped {
        checkHresult(abiICompositorController_7(ptr))
        Unit
    }
    suspend fun ensurePreviousCommitCompletedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICompositorController_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun onCommitNeeded(handler: (windows.ui.composition.core.CompositorController?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0xe60c8424u, 0x3154u, 0x566eu, 0x9aa2eec49fce004auL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.composition.core.CompositorController(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_21357(query(this@CompositorController.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2d75f35au, 0x70a7u, 0x4395u, 0xba2dcef0b18399f9uL)
    }
}

