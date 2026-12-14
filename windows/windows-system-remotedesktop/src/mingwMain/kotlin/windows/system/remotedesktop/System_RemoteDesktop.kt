@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.system.remotedesktop

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIInteractiveSessionStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InteractiveSession(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val isRemote: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIInteractiveSessionStatics_6(factory("Windows.System.RemoteDesktop.InteractiveSession", guidOf(0x60884631u, 0xdd3au, 0x4576u, 0x9c8de8027618bdceuL)), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

