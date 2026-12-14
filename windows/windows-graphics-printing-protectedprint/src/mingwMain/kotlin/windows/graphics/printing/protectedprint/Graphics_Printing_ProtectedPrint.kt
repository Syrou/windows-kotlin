@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.graphics.printing.protectedprint

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIWindowsProtectedPrintInfoStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WindowsProtectedPrintInfo(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val isProtectedPrintEnabled: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIWindowsProtectedPrintInfoStatics_6(factory("Windows.Graphics.Printing.ProtectedPrint.WindowsProtectedPrintInfo", guidOf(0xa7d212f3u, 0x4168u, 0x5485u, 0x98abd89d04603b40uL)), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

