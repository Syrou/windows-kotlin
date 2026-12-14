@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.graphics.effects

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIGraphicsEffect_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGraphicsEffect_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IGraphicsEffect(ptr: COpaquePointer) : Inspectable(ptr) {
    var name: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGraphicsEffect_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIGraphicsEffect_7(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb51c0ceu, 0x8fe6u, 0x4636u, 0xb202861faa07d8f3uL)
    }
}

class IGraphicsEffectSource(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2d8f9ddcu, 0x4339u, 0x4eb9u, 0x9216f9deb75658a2uL)
    }
}

