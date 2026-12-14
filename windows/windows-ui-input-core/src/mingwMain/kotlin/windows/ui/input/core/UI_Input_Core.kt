@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.input.core

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIRadialControllerIndependentInputSource_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerIndependentInputSource_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerIndependentInputSource2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerIndependentInputSourceStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class RadialControllerIndependentInputSource(ptr: COpaquePointer) : Inspectable(ptr) {
    val controller: windows.ui.input.RadialController? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRadialControllerIndependentInputSource_6(ptr, out.ptr))
        out.value?.let { windows.ui.input.RadialController(it) }
    }
    val dispatcher: windows.ui.core.CoreDispatcher? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRadialControllerIndependentInputSource_7(ptr, out.ptr))
        out.value?.let { windows.ui.core.CoreDispatcher(it) }
    }
    val dispatcherQueue: windows.system.DispatcherQueue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRadialControllerIndependentInputSource2_6(query(this@RadialControllerIndependentInputSource.ptr, guidOf(0x7073aad8u, 0x35f3u, 0x4eebu, 0x8751be4d0a66faf4uL)), out.ptr))
        out.value?.let { windows.system.DispatcherQueue(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d577ef6u, 0x4ceeu, 0x11e6u, 0xb535001bdc06ab3buL)
        fun createForView(view: windows.applicationmodel.core.CoreApplicationView?): windows.ui.input.core.RadialControllerIndependentInputSource? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRadialControllerIndependentInputSourceStatics_6(factory("Windows.UI.Input.Core.RadialControllerIndependentInputSource", guidOf(0x3d577ef5u, 0x4ceeu, 0x11e6u, 0xb535001bdc06ab3buL)), view?.ptr, out.ptr))
            out.value?.let { windows.ui.input.core.RadialControllerIndependentInputSource(it) }
        }
    
    }
}

