@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.system.display

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIDisplayRequest_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDisplayRequest_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class DisplayRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.System.Display.DisplayRequest"))
    fun requestActive(): Unit = memScoped {
        checkHresult(abiIDisplayRequest_6(ptr))
        Unit
    }
    fun requestRelease(): Unit = memScoped {
        checkHresult(abiIDisplayRequest_7(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5732044u, 0xf49fu, 0x4b60u, 0x8dd45e7e3a632ac0uL)
    }
}

