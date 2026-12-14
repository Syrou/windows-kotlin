@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.input.preview

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIInputActivationListenerPreviewStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class InputActivationListenerPreview(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun createForApplicationWindow(window: windows.ui.windowmanagement.AppWindow?): windows.ui.input.InputActivationListener? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInputActivationListenerPreviewStatics_6(factory("Windows.UI.Input.Preview.InputActivationListenerPreview", guidOf(0xf0551ce5u, 0xde6u, 0x5be0u, 0xa589f737201a4582uL)), window?.ptr, out.ptr))
            out.value?.let { windows.ui.input.InputActivationListener(it) }
        }
    
    }
}

