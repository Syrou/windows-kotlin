@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.accessibility

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIScreenReaderPositionChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScreenReaderPositionChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ScreenReaderPositionChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val screenPositionInRawPixels: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIScreenReaderPositionChangedEventArgs_6(ptr, out))
        windows.foundation.Rect.read(out)
    }
    val isReadingText: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIScreenReaderPositionChangedEventArgs_7(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x557eb5e5u, 0x54d0u, 0x5ccdu, 0x9fc5ed33357f8a9fuL)
    }
}

private fun abiIScreenReaderService_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ScreenReaderService(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Accessibility.ScreenReaderService"))
    val currentScreenReaderPosition: windows.ui.accessibility.ScreenReaderPositionChangedEventArgs? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIScreenReaderService_6(ptr, out.ptr))
        out.value?.let { windows.ui.accessibility.ScreenReaderPositionChangedEventArgs(it) }
    }
    fun onScreenReaderPositionChanged(handler: (windows.ui.accessibility.ScreenReaderService?, windows.ui.accessibility.ScreenReaderPositionChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0x51b01f42u, 0xeefcu, 0x56d2u, 0x818523de8f080e0auL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.accessibility.ScreenReaderService(it) }
            val p1 = lent(a1) { windows.ui.accessibility.ScreenReaderPositionChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19475427u, 0xeac0u, 0x50d3u, 0xbdd99b487a226256uL)
    }
}

