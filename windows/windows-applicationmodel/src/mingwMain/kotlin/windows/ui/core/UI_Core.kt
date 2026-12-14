@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.core

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAcceleratorKeyEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAcceleratorKeyEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAcceleratorKeyEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

data class CorePhysicalKeyStatus(val repeatCount: UInt, val scanCode: UInt, val isExtendedKey: Boolean, val isMenuKeyDown: Boolean, val wasKeyDown: Boolean, val isKeyReleased: Boolean) {
    fun write(memory: COpaquePointer) {
        fieldAt<UIntVar>(memory, 0L).value = repeatCount
        fieldAt<UIntVar>(memory, 4L).value = scanCode
        fieldAt<UByteVar>(memory, 8L).value = if (isExtendedKey) 1u else 0u
        fieldAt<UByteVar>(memory, 9L).value = if (isMenuKeyDown) 1u else 0u
        fieldAt<UByteVar>(memory, 10L).value = if (wasKeyDown) 1u else 0u
        fieldAt<UByteVar>(memory, 11L).value = if (isKeyReleased) 1u else 0u
    }

    companion object {
        fun read(memory: COpaquePointer): CorePhysicalKeyStatus = CorePhysicalKeyStatus(fieldAt<UIntVar>(memory, 0L).value, fieldAt<UIntVar>(memory, 4L).value, fieldAt<UByteVar>(memory, 8L).value.toInt() != 0, fieldAt<UByteVar>(memory, 9L).value.toInt() != 0, fieldAt<UByteVar>(memory, 10L).value.toInt() != 0, fieldAt<UByteVar>(memory, 11L).value.toInt() != 0)
    }
}

private fun abiICoreWindowEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindowEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAcceleratorKeyEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AcceleratorKeyEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val eventType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAcceleratorKeyEventArgs_6(ptr, out.ptr))
        out.value
    }
    val virtualKey: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAcceleratorKeyEventArgs_7(ptr, out.ptr))
        out.value
    }
    val keyStatus: windows.ui.core.CorePhysicalKeyStatus get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIAcceleratorKeyEventArgs_8(ptr, out))
        windows.ui.core.CorePhysicalKeyStatus.read(out)
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreWindowEventArgs_6(query(this@AcceleratorKeyEventArgs.ptr, guidOf(0x272b1ef3u, 0xc633u, 0x4da5u, 0xa26cc6d0f56b29dauL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICoreWindowEventArgs_7(query(this@AcceleratorKeyEventArgs.ptr, guidOf(0x272b1ef3u, 0xc633u, 0x4da5u, 0xa26cc6d0f56b29dauL)), (if (value) 1 else 0).toUByte()))
        }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAcceleratorKeyEventArgs2_6(query(this@AcceleratorKeyEventArgs.ptr, guidOf(0xd300a9f6u, 0x2f7eu, 0x4873u, 0xa555166e596ee1c5uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xff1c4c4au, 0x9287u, 0x470bu, 0x836e9086e3126adeuL)
    }
}

object AppViewBackButtonVisibility {
    const val Visible: Int = 0
    const val Collapsed: Int = 1
    const val Disabled: Int = 2
}

private fun abiIAutomationProviderRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationProviderRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AutomationProviderRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var automationProvider: Inspectable?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationProviderRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIAutomationProviderRequestedEventArgs_7(ptr, value?.ptr))
        }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreWindowEventArgs_6(query(this@AutomationProviderRequestedEventArgs.ptr, guidOf(0x272b1ef3u, 0xc633u, 0x4da5u, 0xa26cc6d0f56b29dauL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICoreWindowEventArgs_7(query(this@AutomationProviderRequestedEventArgs.ptr, guidOf(0x272b1ef3u, 0xc633u, 0x4da5u, 0xa26cc6d0f56b29dauL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x961ff258u, 0x21bfu, 0x4b42u, 0xa298fa479d4c52e2uL)
    }
}

private fun abiIBackRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackRequestedEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class BackRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBackRequestedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIBackRequestedEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd603d28au, 0xe411u, 0x4a4eu, 0xba416a327a8675bcuL)
    }
}

private fun abiICharacterReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICharacterReceivedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CharacterReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val keyCode: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICharacterReceivedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val keyStatus: windows.ui.core.CorePhysicalKeyStatus get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiICharacterReceivedEventArgs_7(ptr, out))
        windows.ui.core.CorePhysicalKeyStatus.read(out)
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreWindowEventArgs_6(query(this@CharacterReceivedEventArgs.ptr, guidOf(0x272b1ef3u, 0xc633u, 0x4da5u, 0xa26cc6d0f56b29dauL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICoreWindowEventArgs_7(query(this@CharacterReceivedEventArgs.ptr, guidOf(0x272b1ef3u, 0xc633u, 0x4da5u, 0xa26cc6d0f56b29dauL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc584659fu, 0x99b2u, 0x4bccu, 0xbd3304e63f42902euL)
    }
}

private fun abiIClosestInteractiveBoundsRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosestInteractiveBoundsRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosestInteractiveBoundsRequestedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosestInteractiveBoundsRequestedEventArgs_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class ClosestInteractiveBoundsRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val pointerPosition: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIClosestInteractiveBoundsRequestedEventArgs_6(ptr, out))
        windows.foundation.Point.read(out)
    }
    val searchBounds: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIClosestInteractiveBoundsRequestedEventArgs_7(ptr, out))
        windows.foundation.Rect.read(out)
    }
    var closestInteractiveBounds: windows.foundation.Rect
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIClosestInteractiveBoundsRequestedEventArgs_8(ptr, out))
        windows.foundation.Rect.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIClosestInteractiveBoundsRequestedEventArgs_9(ptr, byValue(s0, 16L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x347c11d7u, 0xf6f8u, 0x40e3u, 0xb29fae50d3e86486uL)
    }
}

object CoreAcceleratorKeyEventType {
    const val Character: Int = 2
    const val DeadCharacter: Int = 3
    const val KeyDown: Int = 0
    const val KeyUp: Int = 1
    const val SystemCharacter: Int = 6
    const val SystemDeadCharacter: Int = 7
    const val SystemKeyDown: Int = 4
    const val SystemKeyUp: Int = 5
    const val UnicodeCharacter: Int = 8
}

class CoreAcceleratorKeys(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onAcceleratorKeyActivated(handler: (windows.ui.core.CoreDispatcher?, windows.ui.core.AcceleratorKeyEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x136dff0du, 0xf7e8u, 0x5153u, 0xb31c86390c701880uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreDispatcher(it) }
            val p1 = lent(a1) { windows.ui.core.AcceleratorKeyEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ffdf7f5u, 0xb8c9u, 0x4ef0u, 0xb7d21de626561fc8uL)
    }
}

private fun abiICoreInputSourceBase_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreInputSourceBase_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreInputSourceBase_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICorePointerInputSource_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICorePointerInputSource_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICorePointerInputSource_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorePointerInputSource_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorePointerInputSource_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorePointerInputSource_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreKeyboardInputSource_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICoreComponentFocusable_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreKeyboardInputSource2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorePointerInputSource2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CoreComponentInputSource(ptr: COpaquePointer) : Inspectable(ptr) {
    val dispatcher: windows.ui.core.CoreDispatcher? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreInputSourceBase_6(ptr, out.ptr))
        out.value?.let { windows.ui.core.CoreDispatcher(it) }
    }
    var isInputEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreInputSourceBase_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICoreInputSourceBase_8(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun onInputEnabled(handler: (Inspectable?, windows.ui.core.InputEnabledEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0xc9965f1cu, 0x3641u, 0x51b6u, 0xb823048ec3628fb0uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.InputEnabledEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun releasePointerCapture(): Unit = memScoped {
        checkHresult(abiICorePointerInputSource_6(query(this@CoreComponentInputSource.ptr, guidOf(0xbbf1bb18u, 0xe47au, 0x48ebu, 0x8807f8f8d3ea4551uL))))
        Unit
    }
    fun setPointerCapture(): Unit = memScoped {
        checkHresult(abiICorePointerInputSource_7(query(this@CoreComponentInputSource.ptr, guidOf(0xbbf1bb18u, 0xe47au, 0x48ebu, 0x8807f8f8d3ea4551uL))))
        Unit
    }
    val hasCapture: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICorePointerInputSource_8(query(this@CoreComponentInputSource.ptr, guidOf(0xbbf1bb18u, 0xe47au, 0x48ebu, 0x8807f8f8d3ea4551uL)), out.ptr))
        out.value.toInt() != 0
    }
    val pointerPosition: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICorePointerInputSource_9(query(this@CoreComponentInputSource.ptr, guidOf(0xbbf1bb18u, 0xe47au, 0x48ebu, 0x8807f8f8d3ea4551uL)), out))
        windows.foundation.Point.read(out)
    }
    var pointerCursor: windows.ui.core.CoreCursor?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICorePointerInputSource_10(query(this@CoreComponentInputSource.ptr, guidOf(0xbbf1bb18u, 0xe47au, 0x48ebu, 0x8807f8f8d3ea4551uL)), out.ptr))
        out.value?.let { windows.ui.core.CoreCursor(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICorePointerInputSource_11(query(this@CoreComponentInputSource.ptr, guidOf(0xbbf1bb18u, 0xe47au, 0x48ebu, 0x8807f8f8d3ea4551uL)), value?.ptr))
        }
    fun onPointerCaptureLost(handler: (Inspectable?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreComponentInputSource.ptr, guidOf(0xbbf1bb18u, 0xe47au, 0x48ebu, 0x8807f8f8d3ea4551uL)), 12, 13, delegate2(guidOf(0x26aabf41u, 0xa0fdu, 0x5e66u, 0xb1886c74182d00cduL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerEntered(handler: (Inspectable?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreComponentInputSource.ptr, guidOf(0xbbf1bb18u, 0xe47au, 0x48ebu, 0x8807f8f8d3ea4551uL)), 14, 15, delegate2(guidOf(0x26aabf41u, 0xa0fdu, 0x5e66u, 0xb1886c74182d00cduL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerExited(handler: (Inspectable?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreComponentInputSource.ptr, guidOf(0xbbf1bb18u, 0xe47au, 0x48ebu, 0x8807f8f8d3ea4551uL)), 16, 17, delegate2(guidOf(0x26aabf41u, 0xa0fdu, 0x5e66u, 0xb1886c74182d00cduL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerMoved(handler: (Inspectable?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreComponentInputSource.ptr, guidOf(0xbbf1bb18u, 0xe47au, 0x48ebu, 0x8807f8f8d3ea4551uL)), 18, 19, delegate2(guidOf(0x26aabf41u, 0xa0fdu, 0x5e66u, 0xb1886c74182d00cduL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerPressed(handler: (Inspectable?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreComponentInputSource.ptr, guidOf(0xbbf1bb18u, 0xe47au, 0x48ebu, 0x8807f8f8d3ea4551uL)), 20, 21, delegate2(guidOf(0x26aabf41u, 0xa0fdu, 0x5e66u, 0xb1886c74182d00cduL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerReleased(handler: (Inspectable?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreComponentInputSource.ptr, guidOf(0xbbf1bb18u, 0xe47au, 0x48ebu, 0x8807f8f8d3ea4551uL)), 22, 23, delegate2(guidOf(0x26aabf41u, 0xa0fdu, 0x5e66u, 0xb1886c74182d00cduL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerWheelChanged(handler: (Inspectable?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreComponentInputSource.ptr, guidOf(0xbbf1bb18u, 0xe47au, 0x48ebu, 0x8807f8f8d3ea4551uL)), 24, 25, delegate2(guidOf(0x26aabf41u, 0xa0fdu, 0x5e66u, 0xb1886c74182d00cduL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun getCurrentKeyState(virtualKey: Int): UInt = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICoreKeyboardInputSource_6(query(this@CoreComponentInputSource.ptr, guidOf(0x231c9088u, 0xe469u, 0x4df1u, 0xb2086e490d71cb90uL)), virtualKey, out.ptr))
        out.value
    }
    fun onCharacterReceived(handler: (Inspectable?, windows.ui.core.CharacterReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreComponentInputSource.ptr, guidOf(0x231c9088u, 0xe469u, 0x4df1u, 0xb2086e490d71cb90uL)), 7, 8, delegate2(guidOf(0x5aa4a848u, 0x86b2u, 0x506bu, 0x89ab5eb5786420c6uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.CharacterReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onKeyDown(handler: (Inspectable?, windows.ui.core.KeyEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreComponentInputSource.ptr, guidOf(0x231c9088u, 0xe469u, 0x4df1u, 0xb2086e490d71cb90uL)), 9, 10, delegate2(guidOf(0xeadffdf7u, 0xd70eu, 0x5688u, 0x906cc2b1229ea16duL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.KeyEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onKeyUp(handler: (Inspectable?, windows.ui.core.KeyEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreComponentInputSource.ptr, guidOf(0x231c9088u, 0xe469u, 0x4df1u, 0xb2086e490d71cb90uL)), 11, 12, delegate2(guidOf(0xeadffdf7u, 0xd70eu, 0x5688u, 0x906cc2b1229ea16duL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.KeyEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val hasFocus: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreComponentFocusable_6(query(this@CoreComponentInputSource.ptr, guidOf(0x52f96fa3u, 0x8742u, 0x4411u, 0xae6979a85f29ac8buL)), out.ptr))
        out.value.toInt() != 0
    }
    fun onGotFocus(handler: (Inspectable?, windows.ui.core.CoreWindowEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreComponentInputSource.ptr, guidOf(0x52f96fa3u, 0x8742u, 0x4411u, 0xae6979a85f29ac8buL)), 7, 8, delegate2(guidOf(0x1a8ac270u, 0xa777u, 0x50f7u, 0x88a1e34e56c09449uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.CoreWindowEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onLostFocus(handler: (Inspectable?, windows.ui.core.CoreWindowEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreComponentInputSource.ptr, guidOf(0x52f96fa3u, 0x8742u, 0x4411u, 0xae6979a85f29ac8buL)), 9, 10, delegate2(guidOf(0x1a8ac270u, 0xa777u, 0x50f7u, 0x88a1e34e56c09449uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.CoreWindowEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onTouchHitTesting(handler: (Inspectable?, windows.ui.core.TouchHitTestingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreComponentInputSource.ptr, guidOf(0xb1d8a289u, 0x3acfu, 0x4124u, 0x9fa3ea8aba353c21uL)), 6, 7, delegate2(guidOf(0xc76e9d25u, 0x6a96u, 0x58fdu, 0x874fae52bd603af8uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.TouchHitTestingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onClosestInteractiveBoundsRequested(handler: (windows.ui.core.CoreComponentInputSource?, windows.ui.core.ClosestInteractiveBoundsRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreComponentInputSource.ptr, guidOf(0xf303043au, 0xe8bfu, 0x4e8eu, 0xae69c9dadd57a114uL)), 6, 7, delegate2(guidOf(0xe2c62d42u, 0x577u, 0x5112u, 0x9e59eae159bf39e9uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreComponentInputSource(it) }
            val p1 = lent(a1) { windows.ui.core.ClosestInteractiveBoundsRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun getCurrentKeyEventDeviceId(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreKeyboardInputSource2_6(query(this@CoreComponentInputSource.ptr, guidOf(0xfa24cb94u, 0xf963u, 0x47a5u, 0x8778207c482b0afduL)), out.ptr))
        takeHstring(out.value)
    }
    val dispatcherQueue: windows.system.DispatcherQueue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICorePointerInputSource2_6(query(this@CoreComponentInputSource.ptr, guidOf(0xd703708au, 0x4516u, 0x4786u, 0xb1e52751d563f997uL)), out.ptr))
        out.value?.let { windows.system.DispatcherQueue(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f488807u, 0x4580u, 0x4be8u, 0xbe6892a9311713bbuL)
    }
}

private fun abiICoreCursor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreCursor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreCursorFactory_6(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

class CoreCursor(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(type: Int, id: UInt) : this(newCoreCursor0(type, id))
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICoreCursor_6(ptr, out.ptr))
        out.value
    }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICoreCursor_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96893acfu, 0x111du, 0x442cu, 0x8a77b87992f8e2d6uL)
    }
}

private fun newCoreCursor0(type: Int, id: UInt): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiICoreCursorFactory_6(factory("Windows.UI.Core.CoreCursor", guidOf(0xf6359621u, 0xa79du, 0x4ed3u, 0x8c32a9ef9d6b76a4uL)), type, id, out.ptr))
    out.value!!
}

object CoreCursorType {
    const val Arrow: Int = 0
    const val Cross: Int = 1
    const val Custom: Int = 2
    const val Hand: Int = 3
    const val Help: Int = 4
    const val IBeam: Int = 5
    const val SizeAll: Int = 6
    const val SizeNortheastSouthwest: Int = 7
    const val SizeNorthSouth: Int = 8
    const val SizeNorthwestSoutheast: Int = 9
    const val SizeWestEast: Int = 10
    const val UniversalNo: Int = 11
    const val UpArrow: Int = 12
    const val Wait: Int = 13
    const val Pin: Int = 14
    const val Person: Int = 15
}

private fun abiICoreDispatcher_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreDispatcher_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICoreDispatcher_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiICoreDispatcher_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICoreDispatcherWithTaskPriority_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreDispatcherWithTaskPriority_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICoreDispatcherWithTaskPriority_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreDispatcherWithTaskPriority_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICoreDispatcherWithTaskPriority_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiICoreDispatcher2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiICoreDispatcher2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class CoreDispatcher(ptr: COpaquePointer) : Inspectable(ptr) {
    val hasThreadAccess: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreDispatcher_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun processEvents(options: Int): Unit = memScoped {
        checkHresult(abiICoreDispatcher_7(ptr, options))
        Unit
    }
    suspend fun runAsync(priority: Int, agileCallback: () -> Unit): Unit {
        val operation = memScoped {
            val d1 = delegate0(guidOf(0xd1f276c4u, 0x98d8u, 0x4636u, 0xbf49eb79507548e9uL)) {
                agileCallback()
            }
            defer { releaseRef(d1) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICoreDispatcher_8(ptr, priority, d1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun runIdleAsync(agileCallback: (windows.ui.core.IdleDispatchedHandlerArgs?) -> Unit): Unit {
        val operation = memScoped {
            val d0 = delegate1(guidOf(0xa42b0c24u, 0x7f21u, 0x4abcu, 0x99c18f01007f0880uL)) { a0 ->
                val p0 = lent(a0) { windows.ui.core.IdleDispatchedHandlerArgs(it) }
                agileCallback(p0)
                p0?.release()
            }
            defer { releaseRef(d0) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICoreDispatcher_9(ptr, d0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun onAcceleratorKeyActivated(handler: (windows.ui.core.CoreDispatcher?, windows.ui.core.AcceleratorKeyEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreDispatcher.ptr, guidOf(0x9ffdf7f5u, 0xb8c9u, 0x4ef0u, 0xb7d21de626561fc8uL)), 6, 7, delegate2(guidOf(0x136dff0du, 0xf7e8u, 0x5153u, 0xb31c86390c701880uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreDispatcher(it) }
            val p1 = lent(a1) { windows.ui.core.AcceleratorKeyEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var currentPriority: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICoreDispatcherWithTaskPriority_6(query(this@CoreDispatcher.ptr, guidOf(0xbafaecadu, 0x484du, 0x41beu, 0xba801d58c65263eauL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICoreDispatcherWithTaskPriority_7(query(this@CoreDispatcher.ptr, guidOf(0xbafaecadu, 0x484du, 0x41beu, 0xba801d58c65263eauL)), value))
        }
    fun shouldYield(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreDispatcherWithTaskPriority_8(query(this@CoreDispatcher.ptr, guidOf(0xbafaecadu, 0x484du, 0x41beu, 0xba801d58c65263eauL)), out.ptr))
        out.value.toInt() != 0
    }
    fun shouldYield(priority: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreDispatcherWithTaskPriority_9(query(this@CoreDispatcher.ptr, guidOf(0xbafaecadu, 0x484du, 0x41beu, 0xba801d58c65263eauL)), priority, out.ptr))
        out.value.toInt() != 0
    }
    fun stopProcessEvents(): Unit = memScoped {
        checkHresult(abiICoreDispatcherWithTaskPriority_10(query(this@CoreDispatcher.ptr, guidOf(0xbafaecadu, 0x484du, 0x41beu, 0xba801d58c65263eauL))))
        Unit
    }
    suspend fun tryRunAsync(priority: Int, agileCallback: () -> Unit): Boolean {
        val operation = memScoped {
            val d1 = delegate0(guidOf(0xd1f276c4u, 0x98d8u, 0x4636u, 0xbf49eb79507548e9uL)) {
                agileCallback()
            }
            defer { releaseRef(d1) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICoreDispatcher2_6(query(this@CoreDispatcher.ptr, guidOf(0x6f5e63c7u, 0xe3aau, 0x4eaeu, 0xb0e0dcf321ca4b2fuL)), priority, d1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun tryRunIdleAsync(agileCallback: (windows.ui.core.IdleDispatchedHandlerArgs?) -> Unit): Boolean {
        val operation = memScoped {
            val d0 = delegate1(guidOf(0xa42b0c24u, 0x7f21u, 0x4abcu, 0x99c18f01007f0880uL)) { a0 ->
                val p0 = lent(a0) { windows.ui.core.IdleDispatchedHandlerArgs(it) }
                agileCallback(p0)
                p0?.release()
            }
            defer { releaseRef(d0) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICoreDispatcher2_7(query(this@CoreDispatcher.ptr, guidOf(0x6f5e63c7u, 0xe3aau, 0x4eaeu, 0xb0e0dcf321ca4b2fuL)), d0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60db2fa8u, 0xb705u, 0x4fdeu, 0xa7d6ebbb1891d39euL)
    }
}

object CoreDispatcherPriority {
    const val Idle: Int = -2
    const val Low: Int = -1
    const val Normal: Int = 0
    const val High: Int = 1
}

object CoreIndependentInputFilters {
    const val None: Int = 0
    const val MouseButton: Int = 1
    const val MouseWheel: Int = 2
    const val MouseHover: Int = 4
    const val PenWithBarrel: Int = 8
    const val PenInverted: Int = 16
}

class CoreIndependentInputSource(ptr: COpaquePointer) : Inspectable(ptr) {
    val dispatcher: windows.ui.core.CoreDispatcher? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreInputSourceBase_6(ptr, out.ptr))
        out.value?.let { windows.ui.core.CoreDispatcher(it) }
    }
    var isInputEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreInputSourceBase_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICoreInputSourceBase_8(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun onInputEnabled(handler: (Inspectable?, windows.ui.core.InputEnabledEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0xc9965f1cu, 0x3641u, 0x51b6u, 0xb823048ec3628fb0uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.InputEnabledEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun releasePointerCapture(): Unit = memScoped {
        checkHresult(abiICorePointerInputSource_6(query(this@CoreIndependentInputSource.ptr, guidOf(0xbbf1bb18u, 0xe47au, 0x48ebu, 0x8807f8f8d3ea4551uL))))
        Unit
    }
    fun setPointerCapture(): Unit = memScoped {
        checkHresult(abiICorePointerInputSource_7(query(this@CoreIndependentInputSource.ptr, guidOf(0xbbf1bb18u, 0xe47au, 0x48ebu, 0x8807f8f8d3ea4551uL))))
        Unit
    }
    val hasCapture: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICorePointerInputSource_8(query(this@CoreIndependentInputSource.ptr, guidOf(0xbbf1bb18u, 0xe47au, 0x48ebu, 0x8807f8f8d3ea4551uL)), out.ptr))
        out.value.toInt() != 0
    }
    val pointerPosition: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICorePointerInputSource_9(query(this@CoreIndependentInputSource.ptr, guidOf(0xbbf1bb18u, 0xe47au, 0x48ebu, 0x8807f8f8d3ea4551uL)), out))
        windows.foundation.Point.read(out)
    }
    var pointerCursor: windows.ui.core.CoreCursor?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICorePointerInputSource_10(query(this@CoreIndependentInputSource.ptr, guidOf(0xbbf1bb18u, 0xe47au, 0x48ebu, 0x8807f8f8d3ea4551uL)), out.ptr))
        out.value?.let { windows.ui.core.CoreCursor(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICorePointerInputSource_11(query(this@CoreIndependentInputSource.ptr, guidOf(0xbbf1bb18u, 0xe47au, 0x48ebu, 0x8807f8f8d3ea4551uL)), value?.ptr))
        }
    fun onPointerCaptureLost(handler: (Inspectable?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreIndependentInputSource.ptr, guidOf(0xbbf1bb18u, 0xe47au, 0x48ebu, 0x8807f8f8d3ea4551uL)), 12, 13, delegate2(guidOf(0x26aabf41u, 0xa0fdu, 0x5e66u, 0xb1886c74182d00cduL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerEntered(handler: (Inspectable?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreIndependentInputSource.ptr, guidOf(0xbbf1bb18u, 0xe47au, 0x48ebu, 0x8807f8f8d3ea4551uL)), 14, 15, delegate2(guidOf(0x26aabf41u, 0xa0fdu, 0x5e66u, 0xb1886c74182d00cduL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerExited(handler: (Inspectable?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreIndependentInputSource.ptr, guidOf(0xbbf1bb18u, 0xe47au, 0x48ebu, 0x8807f8f8d3ea4551uL)), 16, 17, delegate2(guidOf(0x26aabf41u, 0xa0fdu, 0x5e66u, 0xb1886c74182d00cduL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerMoved(handler: (Inspectable?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreIndependentInputSource.ptr, guidOf(0xbbf1bb18u, 0xe47au, 0x48ebu, 0x8807f8f8d3ea4551uL)), 18, 19, delegate2(guidOf(0x26aabf41u, 0xa0fdu, 0x5e66u, 0xb1886c74182d00cduL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerPressed(handler: (Inspectable?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreIndependentInputSource.ptr, guidOf(0xbbf1bb18u, 0xe47au, 0x48ebu, 0x8807f8f8d3ea4551uL)), 20, 21, delegate2(guidOf(0x26aabf41u, 0xa0fdu, 0x5e66u, 0xb1886c74182d00cduL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerReleased(handler: (Inspectable?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreIndependentInputSource.ptr, guidOf(0xbbf1bb18u, 0xe47au, 0x48ebu, 0x8807f8f8d3ea4551uL)), 22, 23, delegate2(guidOf(0x26aabf41u, 0xa0fdu, 0x5e66u, 0xb1886c74182d00cduL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerWheelChanged(handler: (Inspectable?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreIndependentInputSource.ptr, guidOf(0xbbf1bb18u, 0xe47au, 0x48ebu, 0x8807f8f8d3ea4551uL)), 24, 25, delegate2(guidOf(0x26aabf41u, 0xa0fdu, 0x5e66u, 0xb1886c74182d00cduL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val dispatcherQueue: windows.system.DispatcherQueue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICorePointerInputSource2_6(query(this@CoreIndependentInputSource.ptr, guidOf(0xd703708au, 0x4516u, 0x4786u, 0xb1e52751d563f997uL)), out.ptr))
        out.value?.let { windows.system.DispatcherQueue(it) }
    }
    fun onPointerRoutedAway(handler: (windows.ui.core.ICorePointerRedirector?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreIndependentInputSource.ptr, guidOf(0x8f9d0c94u, 0x5688u, 0x4b0cu, 0xa9f1f931f7fa3dc3uL)), 6, 7, delegate2(guidOf(0x29742d27u, 0x177du, 0x54c3u, 0xb974616fc45a2b0cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.ICorePointerRedirector(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerRoutedTo(handler: (windows.ui.core.ICorePointerRedirector?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreIndependentInputSource.ptr, guidOf(0x8f9d0c94u, 0x5688u, 0x4b0cu, 0xa9f1f931f7fa3dc3uL)), 8, 9, delegate2(guidOf(0x29742d27u, 0x177du, 0x54c3u, 0xb974616fc45a2b0cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.ICorePointerRedirector(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerRoutedReleased(handler: (windows.ui.core.ICorePointerRedirector?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreIndependentInputSource.ptr, guidOf(0x8f9d0c94u, 0x5688u, 0x4b0cu, 0xa9f1f931f7fa3dc3uL)), 10, 11, delegate2(guidOf(0x29742d27u, 0x177du, 0x54c3u, 0xb974616fc45a2b0cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.ICorePointerRedirector(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f488807u, 0x4580u, 0x4be8u, 0xbe6892a9311713bbuL)
    }
}

private fun abiICoreIndependentInputSourceController_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreIndependentInputSourceController_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICoreIndependentInputSourceController_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreIndependentInputSourceController_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICoreIndependentInputSourceController_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreIndependentInputSourceController_11(self: COpaquePointer?, a0: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICoreIndependentInputSourceController_12(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt())

private fun abiIClosable_6_21675(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICoreIndependentInputSourceControllerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICoreIndependentInputSourceControllerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class CoreIndependentInputSourceController(ptr: COpaquePointer) : Inspectable(ptr) {
    var isTransparentForUncontrolledInput: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreIndependentInputSourceController_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICoreIndependentInputSourceController_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isPalmRejectionEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreIndependentInputSourceController_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICoreIndependentInputSourceController_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    val source: windows.ui.core.CoreIndependentInputSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreIndependentInputSourceController_10(ptr, out.ptr))
        out.value?.let { windows.ui.core.CoreIndependentInputSource(it) }
    }
    fun setControlledInput(inputTypes: UInt): Unit = memScoped {
        checkHresult(abiICoreIndependentInputSourceController_11(ptr, inputTypes))
        Unit
    }
    fun setControlledInput(inputTypes: UInt, required: UInt, excluded: UInt): Unit = memScoped {
        checkHresult(abiICoreIndependentInputSourceController_12(ptr, inputTypes, required, excluded))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_21675(query(this@CoreIndependentInputSourceController.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x963261cu, 0x84feu, 0x578au, 0x83ca6425309ccde4uL)
        fun createForVisual(visual: windows.ui.composition.Visual?): windows.ui.core.CoreIndependentInputSourceController? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICoreIndependentInputSourceControllerStatics_6(factory("Windows.UI.Core.CoreIndependentInputSourceController", guidOf(0x3edc4e20u, 0x9a8au, 0x5691u, 0x8586fca4cb57526duL)), visual?.ptr, out.ptr))
            out.value?.let { windows.ui.core.CoreIndependentInputSourceController(it) }
        }
    
        fun createForIVisualElement(visualElement: Inspectable?): windows.ui.core.CoreIndependentInputSourceController? = memScoped {
            val q0 = visualElement?.let { query(it.ptr, guidOf(0x1e64612u, 0x1d82u, 0x42f4u, 0x8e3fa722ded33fc7uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICoreIndependentInputSourceControllerStatics_7(factory("Windows.UI.Core.CoreIndependentInputSourceController", guidOf(0x3edc4e20u, 0x9a8au, 0x5691u, 0x8586fca4cb57526duL)), q0, out.ptr))
            out.value?.let { windows.ui.core.CoreIndependentInputSourceController(it) }
        }
    
    }
}

object CoreInputDeviceTypes {
    const val None: Int = 0
    const val Touch: Int = 1
    const val Pen: Int = 2
    const val Mouse: Int = 4
}

object CoreProcessEventsOption {
    const val ProcessOneAndAllPending: Int = 0
    const val ProcessOneIfPresent: Int = 1
    const val ProcessUntilQuit: Int = 2
    const val ProcessAllIfPresent: Int = 3
}

data class CoreProximityEvaluation(val score: Int, val adjustedPoint: windows.foundation.Point) {
    fun write(memory: COpaquePointer) {
        fieldAt<IntVar>(memory, 0L).value = score
        adjustedPoint.write(shifted(memory, 4L))
    }

    companion object {
        fun read(memory: COpaquePointer): CoreProximityEvaluation = CoreProximityEvaluation(fieldAt<IntVar>(memory, 0L).value, windows.foundation.Point.read(shifted(memory, 4L)))
    }
}

object CoreProximityEvaluationScore {
    const val Closest: Int = 0
    const val Farthest: Int = 2147483647
}

object CoreVirtualKeyStates {
    const val None: Int = 0
    const val Down: Int = 1
    const val Locked: Int = 2
}

private fun abiICoreWindow_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindow_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindow_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindow_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindow_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindow_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICoreWindow_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindow_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICoreWindow_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindow_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindow_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindow_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindow_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICoreWindow_19(self: COpaquePointer?): Int = method(self, 19).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICoreWindow_20(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICoreWindow_21(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICoreWindow_22(self: COpaquePointer?): Int = method(self, 22).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICoreWindow_23(self: COpaquePointer?): Int = method(self, 23).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICoreWindow3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindow5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindow5_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindowWithContext_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindowStatic_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CoreWindow(ptr: COpaquePointer) : Inspectable(ptr) {
    val automationHostProvider: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreWindow_6(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val bounds: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiICoreWindow_7(ptr, out))
        windows.foundation.Rect.read(out)
    }
    val customProperties: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreWindow_8(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }
    val dispatcher: windows.ui.core.CoreDispatcher? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreWindow_9(ptr, out.ptr))
        out.value?.let { windows.ui.core.CoreDispatcher(it) }
    }
    var flowDirection: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICoreWindow_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICoreWindow_11(ptr, value))
        }
    var isInputEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreWindow_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICoreWindow_13(ptr, (if (value) 1 else 0).toUByte()))
        }
    var pointerCursor: windows.ui.core.CoreCursor?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreWindow_14(ptr, out.ptr))
        out.value?.let { windows.ui.core.CoreCursor(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICoreWindow_15(ptr, value?.ptr))
        }
    val pointerPosition: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICoreWindow_16(ptr, out))
        windows.foundation.Point.read(out)
    }
    val visible: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreWindow_17(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun activate(): Unit = memScoped {
        checkHresult(abiICoreWindow_18(ptr))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiICoreWindow_19(ptr))
        Unit
    }
    fun getAsyncKeyState(virtualKey: Int): UInt = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICoreWindow_20(ptr, virtualKey, out.ptr))
        out.value
    }
    fun getKeyState(virtualKey: Int): UInt = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICoreWindow_21(ptr, virtualKey, out.ptr))
        out.value
    }
    fun releasePointerCapture(): Unit = memScoped {
        checkHresult(abiICoreWindow_22(ptr))
        Unit
    }
    fun setPointerCapture(): Unit = memScoped {
        checkHresult(abiICoreWindow_23(ptr))
        Unit
    }
    fun onActivated(handler: (windows.ui.core.CoreWindow?, windows.ui.core.WindowActivatedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 24, 25, delegate2(guidOf(0x26a73b35u, 0xa7f9u, 0x52dbu, 0x88d615726deb2523uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.WindowActivatedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onAutomationProviderRequested(handler: (windows.ui.core.CoreWindow?, windows.ui.core.AutomationProviderRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 26, 27, delegate2(guidOf(0x54db5c04u, 0x81f7u, 0x5f46u, 0x9fb8e49beec70a24uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.AutomationProviderRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCharacterReceived(handler: (windows.ui.core.CoreWindow?, windows.ui.core.CharacterReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 28, 29, delegate2(guidOf(0x73f846a8u, 0xaf6u, 0x5872u, 0x8fb8ae2f56d8553euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.CharacterReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onClosed(handler: (windows.ui.core.CoreWindow?, windows.ui.core.CoreWindowEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 30, 31, delegate2(guidOf(0xd08e4f66u, 0x3457u, 0x57f2u, 0xba0ccb347133bd15uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.CoreWindowEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onInputEnabled(handler: (windows.ui.core.CoreWindow?, windows.ui.core.InputEnabledEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 32, 33, delegate2(guidOf(0xe230a64au, 0x506au, 0x59c3u, 0xbb615559ff995663uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.InputEnabledEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onKeyDown(handler: (windows.ui.core.CoreWindow?, windows.ui.core.KeyEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 34, 35, delegate2(guidOf(0xa3ec0774u, 0x55acu, 0x5d61u, 0x8232b35c5d35c93cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.KeyEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onKeyUp(handler: (windows.ui.core.CoreWindow?, windows.ui.core.KeyEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 36, 37, delegate2(guidOf(0xa3ec0774u, 0x55acu, 0x5d61u, 0x8232b35c5d35c93cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.KeyEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerCaptureLost(handler: (windows.ui.core.CoreWindow?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 38, 39, delegate2(guidOf(0x420e1bb6u, 0xe99du, 0x5e64u, 0x8e2507467e3cae9euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerEntered(handler: (windows.ui.core.CoreWindow?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 40, 41, delegate2(guidOf(0x420e1bb6u, 0xe99du, 0x5e64u, 0x8e2507467e3cae9euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerExited(handler: (windows.ui.core.CoreWindow?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 42, 43, delegate2(guidOf(0x420e1bb6u, 0xe99du, 0x5e64u, 0x8e2507467e3cae9euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerMoved(handler: (windows.ui.core.CoreWindow?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 44, 45, delegate2(guidOf(0x420e1bb6u, 0xe99du, 0x5e64u, 0x8e2507467e3cae9euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerPressed(handler: (windows.ui.core.CoreWindow?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 46, 47, delegate2(guidOf(0x420e1bb6u, 0xe99du, 0x5e64u, 0x8e2507467e3cae9euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerReleased(handler: (windows.ui.core.CoreWindow?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 48, 49, delegate2(guidOf(0x420e1bb6u, 0xe99du, 0x5e64u, 0x8e2507467e3cae9euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onTouchHitTesting(handler: (windows.ui.core.CoreWindow?, windows.ui.core.TouchHitTestingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 50, 51, delegate2(guidOf(0x197654c9u, 0xc47u, 0x502bu, 0x9aa10deb03ed9702uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.TouchHitTestingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerWheelChanged(handler: (windows.ui.core.CoreWindow?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 52, 53, delegate2(guidOf(0x420e1bb6u, 0xe99du, 0x5e64u, 0x8e2507467e3cae9euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSizeChanged(handler: (windows.ui.core.CoreWindow?, windows.ui.core.WindowSizeChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 54, 55, delegate2(guidOf(0x318dbb67u, 0x4089u, 0x5690u, 0x90401d454fb2f686uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.WindowSizeChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onVisibilityChanged(handler: (windows.ui.core.CoreWindow?, windows.ui.core.VisibilityChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 56, 57, delegate2(guidOf(0x14b7f692u, 0x5583u, 0x52a1u, 0xaa42fc1843c0f748uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.VisibilityChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerRoutedAway(handler: (windows.ui.core.ICorePointerRedirector?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreWindow.ptr, guidOf(0x8f9d0c94u, 0x5688u, 0x4b0cu, 0xa9f1f931f7fa3dc3uL)), 6, 7, delegate2(guidOf(0x29742d27u, 0x177du, 0x54c3u, 0xb974616fc45a2b0cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.ICorePointerRedirector(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerRoutedTo(handler: (windows.ui.core.ICorePointerRedirector?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreWindow.ptr, guidOf(0x8f9d0c94u, 0x5688u, 0x4b0cu, 0xa9f1f931f7fa3dc3uL)), 8, 9, delegate2(guidOf(0x29742d27u, 0x177du, 0x54c3u, 0xb974616fc45a2b0cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.ICorePointerRedirector(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerRoutedReleased(handler: (windows.ui.core.ICorePointerRedirector?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreWindow.ptr, guidOf(0x8f9d0c94u, 0x5688u, 0x4b0cu, 0xa9f1f931f7fa3dc3uL)), 10, 11, delegate2(guidOf(0x29742d27u, 0x177du, 0x54c3u, 0xb974616fc45a2b0cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.ICorePointerRedirector(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onClosestInteractiveBoundsRequested(handler: (windows.ui.core.CoreWindow?, windows.ui.core.ClosestInteractiveBoundsRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreWindow.ptr, guidOf(0x32c20dd8u, 0xfaefu, 0x4375u, 0xa2ab32640e4815c7uL)), 6, 7, delegate2(guidOf(0x21a652d2u, 0xbfe2u, 0x5b2eu, 0xa2abca45253be8b0uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.ClosestInteractiveBoundsRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun getCurrentKeyEventDeviceId(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreWindow3_8(query(this@CoreWindow.ptr, guidOf(0x32c20dd8u, 0xfaefu, 0x4375u, 0xa2ab32640e4815c7uL)), out.ptr))
        takeHstring(out.value)
    }
    fun onResizeStarted(handler: (windows.ui.core.CoreWindow?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreWindow.ptr, guidOf(0x35caf0d0u, 0x47f0u, 0x436cu, 0xaf970dd88f6f5f02uL)), 6, 7, delegate2(guidOf(0x6368ae3du, 0x52d4u, 0x5290u, 0xb936717a9acf5beauL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onResizeCompleted(handler: (windows.ui.core.CoreWindow?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreWindow.ptr, guidOf(0x35caf0d0u, 0x47f0u, 0x436cu, 0xaf970dd88f6f5f02uL)), 8, 9, delegate2(guidOf(0x6368ae3du, 0x52d4u, 0x5290u, 0xb936717a9acf5beauL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val dispatcherQueue: windows.system.DispatcherQueue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreWindow5_6(query(this@CoreWindow.ptr, guidOf(0x4b4ae1e1u, 0x2e6du, 0x4eaau, 0xbda11c5cc1bee141uL)), out.ptr))
        out.value?.let { windows.system.DispatcherQueue(it) }
    }
    val activationMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICoreWindow5_7(query(this@CoreWindow.ptr, guidOf(0x4b4ae1e1u, 0x2e6du, 0x4eaau, 0xbda11c5cc1bee141uL)), out.ptr))
        out.value
    }
    val uIContext: windows.ui.UIContext? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreWindowWithContext_6(query(this@CoreWindow.ptr, guidOf(0x9ac40241u, 0x3575u, 0x4c3bu, 0xaf66e8c529d4d06cuL)), out.ptr))
        out.value?.let { windows.ui.UIContext(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79b9d5f2u, 0x879eu, 0x4b89u, 0xb79879e47598030cuL)
        fun getForCurrentThread(): windows.ui.core.CoreWindow? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICoreWindowStatic_6(factory("Windows.UI.Core.CoreWindow", guidOf(0x4d239005u, 0x3c2au, 0x41b1u, 0x9022536bb9cf93b1uL)), out.ptr))
            out.value?.let { windows.ui.core.CoreWindow(it) }
        }
    
    }
}

object CoreWindowActivationMode {
    const val None: Int = 0
    const val Deactivated: Int = 1
    const val ActivatedNotForeground: Int = 2
    const val ActivatedInForeground: Int = 3
}

object CoreWindowActivationState {
    const val CodeActivated: Int = 0
    const val Deactivated: Int = 1
    const val PointerActivated: Int = 2
}

private fun abiICoreWindowDialog_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindowDialog_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindowDialog_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindowDialog_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindowDialog_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindowDialog_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

val IID_IVector_IUICommand: CValue<GUID> get() = guidOf(0x105139a1u, 0xdcb8u, 0x5f65u, 0x97efcb1bf0b75f9duL)

private fun abiIVector_1_6_21707(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_21708(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_IUICommand: CValue<GUID> get() = guidOf(0xed1165e6u, 0xf377u, 0x5b00u, 0x817293c1bd04deb4uL)

private fun abiIVectorView_1_6_21709(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_21710(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_IUICommand(ptr: COpaquePointer) : ComVector<windows.ui.popups.IUICommand?>(ptr) {
    override operator fun get(index: UInt): windows.ui.popups.IUICommand? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_21709(ptr, index, out.ptr))
        out.value?.let { windows.ui.popups.IUICommand(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_21710(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xed1165e6u, 0xf377u, 0x5b00u, 0x817293c1bd04deb4uL)
    }
}

private fun abiIVector_1_8_21711(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_21712(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_21713(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_21714(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_21715(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_21716(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_21717(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_IUICommand(ptr: COpaquePointer) : ComVector<windows.ui.popups.IUICommand?>(ptr) {
    override operator fun get(index: UInt): windows.ui.popups.IUICommand? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_21707(ptr, index, out.ptr))
        out.value?.let { windows.ui.popups.IUICommand(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_21708(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.core.IVectorView_IUICommand? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_21711(ptr, out.ptr))
        out.value?.let { windows.ui.core.IVectorView_IUICommand(it) }
    }
    operator fun set(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0x4ff93a75u, 0x4145u, 0x47ffu, 0xac7fdff1c1fa5b0fuL)) }
        checkHresult(abiIVector_1_10_21712(ptr, index, q1))
        Unit
    }
    fun insertAt(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0x4ff93a75u, 0x4145u, 0x47ffu, 0xac7fdff1c1fa5b0fuL)) }
        checkHresult(abiIVector_1_11_21713(ptr, index, q1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_21714(ptr, index))
        Unit
    }
    fun append(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0x4ff93a75u, 0x4145u, 0x47ffu, 0xac7fdff1c1fa5b0fuL)) }
        checkHresult(abiIVector_1_13_21715(ptr, q0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_21716(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_21717(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x105139a1u, 0xdcb8u, 0x5f65u, 0x97efcb1bf0b75f9duL)
    }
}

private fun abiICoreWindowDialog_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindowDialog_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindowDialog_16(self: COpaquePointer?, a0: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICoreWindowDialog_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindowDialog_18(self: COpaquePointer?, a0: UInt): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IAsyncOperation_IUICommand: CValue<GUID> get() = guidOf(0xb8770535u, 0x6a4bu, 0x52b1u, 0xb578f3cdc5007a1fuL)

private fun abiICoreWindowDialog_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindowDialogFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class CoreWindowDialog(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Core.CoreWindowDialog"))
    constructor(title: String) : this(newCoreWindowDialog0(title))
    fun onShowing(handler: (windows.ui.core.CoreWindow?, windows.ui.core.CoreWindowPopupShowingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xb32d6422u, 0x78b2u, 0x5e00u, 0x84a86e3167aaabdeuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.CoreWindowPopupShowingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val maxSize: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICoreWindowDialog_8(ptr, out))
        windows.foundation.Size.read(out)
    }
    val minSize: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICoreWindowDialog_9(ptr, out))
        windows.foundation.Size.read(out)
    }
    var title: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreWindowDialog_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICoreWindowDialog_11(ptr, h0))
        }
    var isInteractionDelayed: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICoreWindowDialog_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICoreWindowDialog_13(ptr, value))
        }
    val commands: windows.ui.core.IVector_IUICommand? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreWindowDialog_14(ptr, out.ptr))
        out.value?.let { windows.ui.core.IVector_IUICommand(it) }
    }
    var defaultCommandIndex: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICoreWindowDialog_15(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICoreWindowDialog_16(ptr, value))
        }
    var cancelCommandIndex: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICoreWindowDialog_17(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICoreWindowDialog_18(ptr, value))
        }
    suspend fun showAsync(): windows.ui.popups.IUICommand? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICoreWindowDialog_21(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xdd33fd5bu, 0xa24du, 0x5a44u, 0x91fedd6441770103uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.ui.popups.IUICommand(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7392ce0u, 0xc78du, 0x427eu, 0x8b2c01ff420c69d5uL)
    }
}

private fun newCoreWindowDialog0(title: String): COpaquePointer = memScoped {
    val h0 = hstringOf(title)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiICoreWindowDialogFactory_6(factory("Windows.UI.Core.CoreWindowDialog", guidOf(0xcfb2a855u, 0x1c59u, 0x4b13u, 0xb1e516e29805f7c4uL)), h0, out.ptr))
    out.value!!
}

class CoreWindowEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreWindowEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICoreWindowEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x272b1ef3u, 0xc633u, 0x4da5u, 0xa26cc6d0f56b29dauL)
    }
}

object CoreWindowFlowDirection {
    const val LeftToRight: Int = 0
    const val RightToLeft: Int = 1
}

private fun abiICoreWindowFlyout_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindowFlyout_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindowFlyout_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindowFlyout_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindowFlyout_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindowFlyout_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICoreWindowFlyout_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindowFlyout_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindowFlyout_16(self: COpaquePointer?, a0: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICoreWindowFlyout_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindowFlyoutFactory_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICoreWindowFlyoutFactory_7(self: COpaquePointer?, a0: Long, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

class CoreWindowFlyout(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(position: windows.foundation.Point) : this(newCoreWindowFlyout0(position))
    constructor(position: windows.foundation.Point, title: String) : this(newCoreWindowFlyout1(position, title))
    fun onShowing(handler: (windows.ui.core.CoreWindow?, windows.ui.core.CoreWindowPopupShowingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xb32d6422u, 0x78b2u, 0x5e00u, 0x84a86e3167aaabdeuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.CoreWindowPopupShowingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val maxSize: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICoreWindowFlyout_8(ptr, out))
        windows.foundation.Size.read(out)
    }
    val minSize: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICoreWindowFlyout_9(ptr, out))
        windows.foundation.Size.read(out)
    }
    var title: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreWindowFlyout_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICoreWindowFlyout_11(ptr, h0))
        }
    var isInteractionDelayed: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICoreWindowFlyout_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICoreWindowFlyout_13(ptr, value))
        }
    val commands: windows.ui.core.IVector_IUICommand? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreWindowFlyout_14(ptr, out.ptr))
        out.value?.let { windows.ui.core.IVector_IUICommand(it) }
    }
    var defaultCommandIndex: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICoreWindowFlyout_15(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICoreWindowFlyout_16(ptr, value))
        }
    suspend fun showAsync(): windows.ui.popups.IUICommand? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICoreWindowFlyout_19(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xdd33fd5bu, 0xa24du, 0x5a44u, 0x91fedd6441770103uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.ui.popups.IUICommand(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe89d854du, 0x2050u, 0x40bbu, 0xb344f6f355eeb314uL)
    }
}

private fun newCoreWindowFlyout0(position: windows.foundation.Point): COpaquePointer = memScoped {
    val s0 = allocArray<LongVar>(1)
    position.write(s0)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiICoreWindowFlyoutFactory_6(factory("Windows.UI.Core.CoreWindowFlyout", guidOf(0xdec4c6c4u, 0x93e8u, 0x4f7cu, 0xbe27cefaa1af68a7uL)), byValue(s0, 8L), out.ptr))
    out.value!!
}

private fun newCoreWindowFlyout1(position: windows.foundation.Point, title: String): COpaquePointer = memScoped {
    val s0 = allocArray<LongVar>(1)
    position.write(s0)
    val h1 = hstringOf(title)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiICoreWindowFlyoutFactory_7(factory("Windows.UI.Core.CoreWindowFlyout", guidOf(0xdec4c6c4u, 0x93e8u, 0x4f7cu, 0xbe27cefaa1af68a7uL)), byValue(s0, 8L), h1, out.ptr))
    out.value!!
}

private fun abiICoreWindowPopupShowingEventArgs_6(self: COpaquePointer?, a0: Long): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class CoreWindowPopupShowingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun setDesiredSize(value0: windows.foundation.Size): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        value0.write(s0)
        checkHresult(abiICoreWindowPopupShowingEventArgs_6(ptr, byValue(s0, 8L)))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x26155fa2u, 0x5ba5u, 0x4ea4u, 0xa3b42dc7d63c8e26uL)
    }
}

private fun abiICoreWindowResizeManager_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICoreWindowResizeManagerLayoutCapability_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindowResizeManagerLayoutCapability_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICoreWindowResizeManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CoreWindowResizeManager(ptr: COpaquePointer) : Inspectable(ptr) {
    fun notifyLayoutCompleted(): Unit = memScoped {
        checkHresult(abiICoreWindowResizeManager_6(ptr))
        Unit
    }
    var shouldWaitForLayoutCompletion: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreWindowResizeManagerLayoutCapability_7(query(this@CoreWindowResizeManager.ptr, guidOf(0xbb74f27bu, 0xa544u, 0x4301u, 0x80e60ae033ef4536uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICoreWindowResizeManagerLayoutCapability_6(query(this@CoreWindowResizeManager.ptr, guidOf(0xbb74f27bu, 0xa544u, 0x4301u, 0x80e60ae033ef4536uL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb8f0b925u, 0xb350u, 0x48b3u, 0xa1985c1a84700243uL)
        fun getForCurrentView(): windows.ui.core.CoreWindowResizeManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICoreWindowResizeManagerStatics_6(factory("Windows.UI.Core.CoreWindowResizeManager", guidOf(0xae4a9045u, 0x6d70u, 0x49dbu, 0x8e6846ffbd17d38duL)), out.ptr))
            out.value?.let { windows.ui.core.CoreWindowResizeManager(it) }
        }
    
    }
}

class ICoreAcceleratorKeys(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onAcceleratorKeyActivated(handler: (windows.ui.core.CoreDispatcher?, windows.ui.core.AcceleratorKeyEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x136dff0du, 0xf7e8u, 0x5153u, 0xb31c86390c701880uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreDispatcher(it) }
            val p1 = lent(a1) { windows.ui.core.AcceleratorKeyEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ffdf7f5u, 0xb8c9u, 0x4ef0u, 0xb7d21de626561fc8uL)
    }
}

class ICoreInputSourceBase(ptr: COpaquePointer) : Inspectable(ptr) {
    val dispatcher: windows.ui.core.CoreDispatcher? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreInputSourceBase_6(ptr, out.ptr))
        out.value?.let { windows.ui.core.CoreDispatcher(it) }
    }
    var isInputEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreInputSourceBase_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICoreInputSourceBase_8(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun onInputEnabled(handler: (Inspectable?, windows.ui.core.InputEnabledEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0xc9965f1cu, 0x3641u, 0x51b6u, 0xb823048ec3628fb0uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.InputEnabledEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f488807u, 0x4580u, 0x4be8u, 0xbe6892a9311713bbuL)
    }
}

class ICorePointerInputSource(ptr: COpaquePointer) : Inspectable(ptr) {
    fun releasePointerCapture(): Unit = memScoped {
        checkHresult(abiICorePointerInputSource_6(ptr))
        Unit
    }
    fun setPointerCapture(): Unit = memScoped {
        checkHresult(abiICorePointerInputSource_7(ptr))
        Unit
    }
    val hasCapture: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICorePointerInputSource_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val pointerPosition: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICorePointerInputSource_9(ptr, out))
        windows.foundation.Point.read(out)
    }
    var pointerCursor: windows.ui.core.CoreCursor?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICorePointerInputSource_10(ptr, out.ptr))
        out.value?.let { windows.ui.core.CoreCursor(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICorePointerInputSource_11(ptr, value?.ptr))
        }
    fun onPointerCaptureLost(handler: (Inspectable?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x26aabf41u, 0xa0fdu, 0x5e66u, 0xb1886c74182d00cduL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerEntered(handler: (Inspectable?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0x26aabf41u, 0xa0fdu, 0x5e66u, 0xb1886c74182d00cduL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerExited(handler: (Inspectable?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0x26aabf41u, 0xa0fdu, 0x5e66u, 0xb1886c74182d00cduL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerMoved(handler: (Inspectable?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 18, 19, delegate2(guidOf(0x26aabf41u, 0xa0fdu, 0x5e66u, 0xb1886c74182d00cduL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerPressed(handler: (Inspectable?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 20, 21, delegate2(guidOf(0x26aabf41u, 0xa0fdu, 0x5e66u, 0xb1886c74182d00cduL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerReleased(handler: (Inspectable?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 22, 23, delegate2(guidOf(0x26aabf41u, 0xa0fdu, 0x5e66u, 0xb1886c74182d00cduL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerWheelChanged(handler: (Inspectable?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 24, 25, delegate2(guidOf(0x26aabf41u, 0xa0fdu, 0x5e66u, 0xb1886c74182d00cduL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbbf1bb18u, 0xe47au, 0x48ebu, 0x8807f8f8d3ea4551uL)
    }
}

class ICorePointerInputSource2(ptr: COpaquePointer) : Inspectable(ptr) {
    val dispatcherQueue: windows.system.DispatcherQueue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICorePointerInputSource2_6(ptr, out.ptr))
        out.value?.let { windows.system.DispatcherQueue(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd703708au, 0x4516u, 0x4786u, 0xb1e52751d563f997uL)
    }
}

class ICorePointerRedirector(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onPointerRoutedAway(handler: (windows.ui.core.ICorePointerRedirector?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x29742d27u, 0x177du, 0x54c3u, 0xb974616fc45a2b0cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.ICorePointerRedirector(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerRoutedTo(handler: (windows.ui.core.ICorePointerRedirector?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x29742d27u, 0x177du, 0x54c3u, 0xb974616fc45a2b0cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.ICorePointerRedirector(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerRoutedReleased(handler: (windows.ui.core.ICorePointerRedirector?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x29742d27u, 0x177du, 0x54c3u, 0xb974616fc45a2b0cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.ICorePointerRedirector(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f9d0c94u, 0x5688u, 0x4b0cu, 0xa9f1f931f7fa3dc3uL)
    }
}

class ICoreWindow(ptr: COpaquePointer) : Inspectable(ptr) {
    val automationHostProvider: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreWindow_6(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val bounds: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiICoreWindow_7(ptr, out))
        windows.foundation.Rect.read(out)
    }
    val customProperties: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreWindow_8(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }
    val dispatcher: windows.ui.core.CoreDispatcher? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreWindow_9(ptr, out.ptr))
        out.value?.let { windows.ui.core.CoreDispatcher(it) }
    }
    var flowDirection: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICoreWindow_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICoreWindow_11(ptr, value))
        }
    var isInputEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreWindow_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICoreWindow_13(ptr, (if (value) 1 else 0).toUByte()))
        }
    var pointerCursor: windows.ui.core.CoreCursor?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreWindow_14(ptr, out.ptr))
        out.value?.let { windows.ui.core.CoreCursor(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICoreWindow_15(ptr, value?.ptr))
        }
    val pointerPosition: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICoreWindow_16(ptr, out))
        windows.foundation.Point.read(out)
    }
    val visible: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreWindow_17(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun activate(): Unit = memScoped {
        checkHresult(abiICoreWindow_18(ptr))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiICoreWindow_19(ptr))
        Unit
    }
    fun getAsyncKeyState(virtualKey: Int): UInt = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICoreWindow_20(ptr, virtualKey, out.ptr))
        out.value
    }
    fun getKeyState(virtualKey: Int): UInt = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICoreWindow_21(ptr, virtualKey, out.ptr))
        out.value
    }
    fun releasePointerCapture(): Unit = memScoped {
        checkHresult(abiICoreWindow_22(ptr))
        Unit
    }
    fun setPointerCapture(): Unit = memScoped {
        checkHresult(abiICoreWindow_23(ptr))
        Unit
    }
    fun onActivated(handler: (windows.ui.core.CoreWindow?, windows.ui.core.WindowActivatedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 24, 25, delegate2(guidOf(0x26a73b35u, 0xa7f9u, 0x52dbu, 0x88d615726deb2523uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.WindowActivatedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onAutomationProviderRequested(handler: (windows.ui.core.CoreWindow?, windows.ui.core.AutomationProviderRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 26, 27, delegate2(guidOf(0x54db5c04u, 0x81f7u, 0x5f46u, 0x9fb8e49beec70a24uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.AutomationProviderRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCharacterReceived(handler: (windows.ui.core.CoreWindow?, windows.ui.core.CharacterReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 28, 29, delegate2(guidOf(0x73f846a8u, 0xaf6u, 0x5872u, 0x8fb8ae2f56d8553euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.CharacterReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onClosed(handler: (windows.ui.core.CoreWindow?, windows.ui.core.CoreWindowEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 30, 31, delegate2(guidOf(0xd08e4f66u, 0x3457u, 0x57f2u, 0xba0ccb347133bd15uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.CoreWindowEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onInputEnabled(handler: (windows.ui.core.CoreWindow?, windows.ui.core.InputEnabledEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 32, 33, delegate2(guidOf(0xe230a64au, 0x506au, 0x59c3u, 0xbb615559ff995663uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.InputEnabledEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onKeyDown(handler: (windows.ui.core.CoreWindow?, windows.ui.core.KeyEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 34, 35, delegate2(guidOf(0xa3ec0774u, 0x55acu, 0x5d61u, 0x8232b35c5d35c93cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.KeyEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onKeyUp(handler: (windows.ui.core.CoreWindow?, windows.ui.core.KeyEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 36, 37, delegate2(guidOf(0xa3ec0774u, 0x55acu, 0x5d61u, 0x8232b35c5d35c93cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.KeyEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerCaptureLost(handler: (windows.ui.core.CoreWindow?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 38, 39, delegate2(guidOf(0x420e1bb6u, 0xe99du, 0x5e64u, 0x8e2507467e3cae9euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerEntered(handler: (windows.ui.core.CoreWindow?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 40, 41, delegate2(guidOf(0x420e1bb6u, 0xe99du, 0x5e64u, 0x8e2507467e3cae9euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerExited(handler: (windows.ui.core.CoreWindow?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 42, 43, delegate2(guidOf(0x420e1bb6u, 0xe99du, 0x5e64u, 0x8e2507467e3cae9euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerMoved(handler: (windows.ui.core.CoreWindow?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 44, 45, delegate2(guidOf(0x420e1bb6u, 0xe99du, 0x5e64u, 0x8e2507467e3cae9euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerPressed(handler: (windows.ui.core.CoreWindow?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 46, 47, delegate2(guidOf(0x420e1bb6u, 0xe99du, 0x5e64u, 0x8e2507467e3cae9euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerReleased(handler: (windows.ui.core.CoreWindow?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 48, 49, delegate2(guidOf(0x420e1bb6u, 0xe99du, 0x5e64u, 0x8e2507467e3cae9euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onTouchHitTesting(handler: (windows.ui.core.CoreWindow?, windows.ui.core.TouchHitTestingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 50, 51, delegate2(guidOf(0x197654c9u, 0xc47u, 0x502bu, 0x9aa10deb03ed9702uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.TouchHitTestingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerWheelChanged(handler: (windows.ui.core.CoreWindow?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 52, 53, delegate2(guidOf(0x420e1bb6u, 0xe99du, 0x5e64u, 0x8e2507467e3cae9euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSizeChanged(handler: (windows.ui.core.CoreWindow?, windows.ui.core.WindowSizeChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 54, 55, delegate2(guidOf(0x318dbb67u, 0x4089u, 0x5690u, 0x90401d454fb2f686uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.WindowSizeChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onVisibilityChanged(handler: (windows.ui.core.CoreWindow?, windows.ui.core.VisibilityChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 56, 57, delegate2(guidOf(0x14b7f692u, 0x5583u, 0x52a1u, 0xaa42fc1843c0f748uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.core.CoreWindow(it) }
            val p1 = lent(a1) { windows.ui.core.VisibilityChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79b9d5f2u, 0x879eu, 0x4b89u, 0xb79879e47598030cuL)
    }
}

class ICoreWindowEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreWindowEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICoreWindowEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x272b1ef3u, 0xc633u, 0x4da5u, 0xa26cc6d0f56b29dauL)
    }
}

private fun abiIInitializeWithCoreWindow_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IInitializeWithCoreWindow(ptr: COpaquePointer) : Inspectable(ptr) {
    fun initialize(window: windows.ui.core.CoreWindow?): Unit = memScoped {
        checkHresult(abiIInitializeWithCoreWindow_6(ptr, window?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x188f20d6u, 0x9873u, 0x464au, 0xace557e010f465e6uL)
    }
}

private fun abiIIdleDispatchedHandlerArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IdleDispatchedHandlerArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val isDispatcherIdle: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIdleDispatchedHandlerArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98bb6a24u, 0xdc1cu, 0x43cbu, 0xb4edd1c0eb2391f3uL)
    }
}

private fun abiIInputEnabledEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InputEnabledEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val inputEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInputEnabledEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreWindowEventArgs_6(query(this@InputEnabledEventArgs.ptr, guidOf(0x272b1ef3u, 0xc633u, 0x4da5u, 0xa26cc6d0f56b29dauL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICoreWindowEventArgs_7(query(this@InputEnabledEventArgs.ptr, guidOf(0x272b1ef3u, 0xc633u, 0x4da5u, 0xa26cc6d0f56b29dauL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80371d4fu, 0x2fd8u, 0x4c24u, 0xaa863163a87b4e5auL)
    }
}

private fun abiIKeyEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KeyEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val virtualKey: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIKeyEventArgs_6(ptr, out.ptr))
        out.value
    }
    val keyStatus: windows.ui.core.CorePhysicalKeyStatus get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIKeyEventArgs_7(ptr, out))
        windows.ui.core.CorePhysicalKeyStatus.read(out)
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreWindowEventArgs_6(query(this@KeyEventArgs.ptr, guidOf(0x272b1ef3u, 0xc633u, 0x4da5u, 0xa26cc6d0f56b29dauL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICoreWindowEventArgs_7(query(this@KeyEventArgs.ptr, guidOf(0x272b1ef3u, 0xc633u, 0x4da5u, 0xa26cc6d0f56b29dauL)), (if (value) 1 else 0).toUByte()))
        }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyEventArgs2_6(query(this@KeyEventArgs.ptr, guidOf(0x583add98u, 0x790u, 0x4571u, 0x9b12645ef9d79e42uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5ff5e930u, 0x2544u, 0x4a17u, 0xbd781f2fdebb106buL)
    }
}

private fun abiIPointerEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_PointerPoint: CValue<GUID> get() = guidOf(0xdfa655cfu, 0xfde7u, 0x5048u, 0xb4bfc909231b7edbuL)

val IID_IVectorView_PointerPoint: CValue<GUID> get() = guidOf(0xf0f57411u, 0x7786u, 0x5174u, 0x87524c5e834b6da2uL)

class IVectorView_PointerPoint(ptr: COpaquePointer) : ComVector<windows.ui.input.PointerPoint?>(ptr) {
    override operator fun get(index: UInt): windows.ui.input.PointerPoint? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_21709(ptr, index, out.ptr))
        out.value?.let { windows.ui.input.PointerPoint(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_21710(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0f57411u, 0x7786u, 0x5174u, 0x87524c5e834b6da2uL)
    }
}

class IVector_PointerPoint(ptr: COpaquePointer) : ComVector<windows.ui.input.PointerPoint?>(ptr) {
    override operator fun get(index: UInt): windows.ui.input.PointerPoint? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_21707(ptr, index, out.ptr))
        out.value?.let { windows.ui.input.PointerPoint(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_21708(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.core.IVectorView_PointerPoint? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_21711(ptr, out.ptr))
        out.value?.let { windows.ui.core.IVectorView_PointerPoint(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.input.PointerPoint?): Unit = memScoped {
        checkHresult(abiIVector_1_10_21712(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.input.PointerPoint?): Unit = memScoped {
        checkHresult(abiIVector_1_11_21713(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_21714(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.input.PointerPoint?): Unit = memScoped {
        checkHresult(abiIVector_1_13_21715(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_21716(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_21717(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdfa655cfu, 0xfde7u, 0x5048u, 0xb4bfc909231b7edbuL)
    }
}

private fun abiIPointerEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PointerEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val currentPoint: windows.ui.input.PointerPoint? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPointerEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.input.PointerPoint(it) }
    }
    val keyModifiers: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPointerEventArgs_7(ptr, out.ptr))
        out.value
    }
    fun getIntermediatePoints(): windows.ui.core.IVector_PointerPoint? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPointerEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.ui.core.IVector_PointerPoint(it) }
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreWindowEventArgs_6(query(this@PointerEventArgs.ptr, guidOf(0x272b1ef3u, 0xc633u, 0x4da5u, 0xa26cc6d0f56b29dauL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICoreWindowEventArgs_7(query(this@PointerEventArgs.ptr, guidOf(0x272b1ef3u, 0xc633u, 0x4da5u, 0xa26cc6d0f56b29dauL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x920d9cb1u, 0xa5fcu, 0x4a21u, 0x8c0949dfe6ffe25fuL)
    }
}

private fun abiISystemNavigationManager2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemNavigationManager2_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISystemNavigationManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SystemNavigationManager(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onBackRequested(handler: (Inspectable?, windows.ui.core.BackRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xca821060u, 0x2bu, 0x526du, 0x8122982630d7cdbeuL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.BackRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var appViewBackButtonVisibility: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISystemNavigationManager2_6(query(this@SystemNavigationManager.ptr, guidOf(0x8c510401u, 0x67beu, 0x49aeu, 0x9509671c1e54a389uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISystemNavigationManager2_7(query(this@SystemNavigationManager.ptr, guidOf(0x8c510401u, 0x67beu, 0x49aeu, 0x9509671c1e54a389uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x93023118u, 0xcf50u, 0x42a6u, 0x970669107fa122e1uL)
        fun getForCurrentView(): windows.ui.core.SystemNavigationManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISystemNavigationManagerStatics_6(factory("Windows.UI.Core.SystemNavigationManager", guidOf(0xdc52b5ceu, 0xbee0u, 0x4305u, 0x8c5468228ed683b5uL)), out.ptr))
            out.value?.let { windows.ui.core.SystemNavigationManager(it) }
        }
    
    }
}

private fun abiITouchHitTestingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITouchHitTestingEventArgs_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiITouchHitTestingEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITouchHitTestingEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITouchHitTestingEventArgs_10(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

class TouchHitTestingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var proximityEvaluation: windows.ui.core.CoreProximityEvaluation
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiITouchHitTestingEventArgs_6(ptr, out))
        windows.ui.core.CoreProximityEvaluation.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiITouchHitTestingEventArgs_7(ptr, byValue(s0, 12L)))
        }
    val point: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiITouchHitTestingEventArgs_8(ptr, out))
        windows.foundation.Point.read(out)
    }
    val boundingBox: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiITouchHitTestingEventArgs_9(ptr, out))
        windows.foundation.Rect.read(out)
    }
    fun evaluateProximity(controlBoundingBox: windows.foundation.Rect): windows.ui.core.CoreProximityEvaluation = memScoped {
        val s0 = allocArray<LongVar>(2)
        controlBoundingBox.write(s0)
        val out = allocArray<LongVar>(2)
        checkHresult(abiITouchHitTestingEventArgs_10(ptr, byValue(s0, 16L), out))
        windows.ui.core.CoreProximityEvaluation.read(out)
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreWindowEventArgs_6(query(this@TouchHitTestingEventArgs.ptr, guidOf(0x272b1ef3u, 0xc633u, 0x4da5u, 0xa26cc6d0f56b29dauL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICoreWindowEventArgs_7(query(this@TouchHitTestingEventArgs.ptr, guidOf(0x272b1ef3u, 0xc633u, 0x4da5u, 0xa26cc6d0f56b29dauL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x22f3b823u, 0xb7cu, 0x424eu, 0x9df733d4f962931buL)
    }
}

private fun abiIVisibilityChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VisibilityChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val visible: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVisibilityChangedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreWindowEventArgs_6(query(this@VisibilityChangedEventArgs.ptr, guidOf(0x272b1ef3u, 0xc633u, 0x4da5u, 0xa26cc6d0f56b29dauL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICoreWindowEventArgs_7(query(this@VisibilityChangedEventArgs.ptr, guidOf(0x272b1ef3u, 0xc633u, 0x4da5u, 0xa26cc6d0f56b29dauL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbf9918eau, 0xd801u, 0x4564u, 0xa495b1e84f8ad085uL)
    }
}

private fun abiIWindowActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WindowActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val windowActivationState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWindowActivatedEventArgs_6(ptr, out.ptr))
        out.value
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreWindowEventArgs_6(query(this@WindowActivatedEventArgs.ptr, guidOf(0x272b1ef3u, 0xc633u, 0x4da5u, 0xa26cc6d0f56b29dauL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICoreWindowEventArgs_7(query(this@WindowActivatedEventArgs.ptr, guidOf(0x272b1ef3u, 0xc633u, 0x4da5u, 0xa26cc6d0f56b29dauL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x179d65e7u, 0x4658u, 0x4cb6u, 0xaa1341d094ea255euL)
    }
}

private fun abiIWindowSizeChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WindowSizeChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val size: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIWindowSizeChangedEventArgs_6(ptr, out))
        windows.foundation.Size.read(out)
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreWindowEventArgs_6(query(this@WindowSizeChangedEventArgs.ptr, guidOf(0x272b1ef3u, 0xc633u, 0x4da5u, 0xa26cc6d0f56b29dauL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICoreWindowEventArgs_7(query(this@WindowSizeChangedEventArgs.ptr, guidOf(0x272b1ef3u, 0xc633u, 0x4da5u, 0xa26cc6d0f56b29dauL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5a200ec7u, 0x426u, 0x47dcu, 0xb86c6f475915e451uL)
    }
}

