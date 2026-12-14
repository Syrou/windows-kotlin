@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.notifications.preview

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIToastOcclusionManagerPreviewStatics_6(self: COpaquePointer?, a0: Long, a1: Double): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Double) -> Int>>()!!(address(self), a0, a1)

class ToastOcclusionManagerPreview(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun setToastWindowMargin(appWindowId: windows.ui.WindowId, margin: Double): Unit = memScoped {
            val s0 = allocArray<LongVar>(1)
            appWindowId.write(s0)
            checkHresult(abiIToastOcclusionManagerPreviewStatics_6(factory("Windows.UI.Notifications.Preview.ToastOcclusionManagerPreview", guidOf(0x507e5c83u, 0x50f9u, 0x5412u, 0x8953b65c18cfab12uL)), byValue(s0, 8L), margin))
            Unit
        }
    
    }
}

