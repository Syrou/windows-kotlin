@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.composition.desktop

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIDesktopWindowTarget_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DesktopWindowTarget(ptr: COpaquePointer) : Inspectable(ptr) {
    val isTopmost: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDesktopWindowTarget_6(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6329d6cau, 0x3366u, 0x490eu, 0x9db325312929ac51uL)
    }
}

