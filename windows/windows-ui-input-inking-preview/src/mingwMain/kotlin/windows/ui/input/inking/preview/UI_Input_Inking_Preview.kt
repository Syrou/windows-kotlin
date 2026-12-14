@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.input.inking.preview

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIClosable_6_22323(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPalmRejectionDelayZonePreviewStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIPalmRejectionDelayZonePreviewStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?, a3: Long, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3, address(a4))

class PalmRejectionDelayZonePreview(ptr: COpaquePointer) : Inspectable(ptr) {
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_22323(query(this@PalmRejectionDelayZonePreview.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x62b496cbu, 0x539du, 0x5343u, 0xa65f41f5300ec70cuL)
        fun createForVisual(inputPanelVisual: windows.ui.composition.Visual?, inputPanelRect: windows.foundation.Rect): windows.ui.input.inking.preview.PalmRejectionDelayZonePreview? = memScoped {
            val s1 = allocArray<LongVar>(2)
            inputPanelRect.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPalmRejectionDelayZonePreviewStatics_6(factory("Windows.UI.Input.Inking.Preview.PalmRejectionDelayZonePreview", guidOf(0xcdef5ee0u, 0x93d0u, 0x53a9u, 0x8f0e9a379f8f7530uL)), inputPanelVisual?.ptr, byValue(s1, 16L), out.ptr))
            out.value?.let { windows.ui.input.inking.preview.PalmRejectionDelayZonePreview(it) }
        }
    
        fun createForVisual(inputPanelVisual: windows.ui.composition.Visual?, inputPanelRect: windows.foundation.Rect, viewportVisual: windows.ui.composition.Visual?, viewportRect: windows.foundation.Rect): windows.ui.input.inking.preview.PalmRejectionDelayZonePreview? = memScoped {
            val s1 = allocArray<LongVar>(2)
            inputPanelRect.write(s1)
            val s3 = allocArray<LongVar>(2)
            viewportRect.write(s3)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPalmRejectionDelayZonePreviewStatics_7(factory("Windows.UI.Input.Inking.Preview.PalmRejectionDelayZonePreview", guidOf(0xcdef5ee0u, 0x93d0u, 0x53a9u, 0x8f0e9a379f8f7530uL)), inputPanelVisual?.ptr, byValue(s1, 16L), viewportVisual?.ptr, byValue(s3, 16L), out.ptr))
            out.value?.let { windows.ui.input.inking.preview.PalmRejectionDelayZonePreview(it) }
        }
    
    }
}

