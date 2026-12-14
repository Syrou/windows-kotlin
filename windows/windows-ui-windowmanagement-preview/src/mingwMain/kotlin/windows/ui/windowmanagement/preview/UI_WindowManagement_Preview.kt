@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.windowmanagement.preview

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIWindowManagementPreviewStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

class WindowManagementPreview(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ef55b0du, 0x561du, 0x513cu, 0xa67c2c02b69cef41uL)
        fun setPreferredMinSize(window: windows.ui.windowmanagement.AppWindow?, preferredFrameMinSize: windows.foundation.Size): Unit = memScoped {
            val s1 = allocArray<LongVar>(1)
            preferredFrameMinSize.write(s1)
            checkHresult(abiIWindowManagementPreviewStatics_6(factory("Windows.UI.WindowManagement.Preview.WindowManagementPreview", guidOf(0xf9725c6u, 0xc004u, 0x5a23u, 0x8fd28d092ce2704auL)), window?.ptr, byValue(s1, 8L)))
            Unit
        }
    
    }
}

