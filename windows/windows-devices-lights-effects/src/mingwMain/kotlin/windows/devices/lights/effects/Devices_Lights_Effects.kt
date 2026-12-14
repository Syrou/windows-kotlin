@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.lights.effects

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiILampArrayEffect_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArrayEffect_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class ILampArrayEffect(ptr: COpaquePointer) : Inspectable(ptr) {
    var zIndex: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILampArrayEffect_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILampArrayEffect_7(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11d45590u, 0x57fbu, 0x4546u, 0xb1ce863107f740dfuL)
    }
}

private fun abiILampArrayBitmapEffect_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArrayBitmapEffect_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiILampArrayBitmapEffect_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArrayBitmapEffect_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiILampArrayBitmapEffect_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArrayBitmapEffect_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiILampArrayBitmapEffect_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LampArrayBitmapEffect(ptr: COpaquePointer) : Inspectable(ptr) {
    var duration: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILampArrayBitmapEffect_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiILampArrayBitmapEffect_7(ptr, byValue(s0, 8L)))
        }
    var startDelay: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILampArrayBitmapEffect_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiILampArrayBitmapEffect_9(ptr, byValue(s0, 8L)))
        }
    var updateInterval: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILampArrayBitmapEffect_10(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiILampArrayBitmapEffect_11(ptr, byValue(s0, 8L)))
        }
    val suggestedBitmapSize: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILampArrayBitmapEffect_12(ptr, out))
        windows.foundation.Size.read(out)
    }
    fun onBitmapRequested(handler: (windows.devices.lights.effects.LampArrayBitmapEffect?, windows.devices.lights.effects.LampArrayBitmapRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 13, 14, delegate2(guidOf(0x24b5818bu, 0x448eu, 0x53fau, 0xab4c663008c5d4cfuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.lights.effects.LampArrayBitmapEffect(it) }
            val p1 = lent(a1) { windows.devices.lights.effects.LampArrayBitmapRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var zIndex: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILampArrayEffect_6(query(this@LampArrayBitmapEffect.ptr, guidOf(0x11d45590u, 0x57fbu, 0x4546u, 0xb1ce863107f740dfuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILampArrayEffect_7(query(this@LampArrayBitmapEffect.ptr, guidOf(0x11d45590u, 0x57fbu, 0x4546u, 0xb1ce863107f740dfuL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3238e065u, 0xd877u, 0x4627u, 0x89e52a88f7052fa6uL)
    }
}

private fun abiILampArrayBitmapRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArrayBitmapRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LampArrayBitmapRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val sinceStarted: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILampArrayBitmapRequestedEventArgs_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    fun updateBitmap(bitmap: windows.graphics.imaging.SoftwareBitmap?): Unit = memScoped {
        checkHresult(abiILampArrayBitmapRequestedEventArgs_7(ptr, bitmap?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8b4af9eu, 0xfe63u, 0x4d51u, 0xbabd619defb454bauL)
    }
}

private fun abiILampArrayBlinkEffect_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArrayBlinkEffect_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiILampArrayBlinkEffect_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArrayBlinkEffect_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiILampArrayBlinkEffect_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArrayBlinkEffect_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiILampArrayBlinkEffect_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArrayBlinkEffect_13(self: COpaquePointer?, a0: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiILampArrayBlinkEffect_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArrayBlinkEffect_15(self: COpaquePointer?, a0: Long): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiILampArrayBlinkEffect_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArrayBlinkEffect_17(self: COpaquePointer?, a0: Long): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiILampArrayBlinkEffect_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArrayBlinkEffect_19(self: COpaquePointer?, a0: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiILampArrayBlinkEffect_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArrayBlinkEffect_21(self: COpaquePointer?, a0: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class LampArrayBlinkEffect(ptr: COpaquePointer) : Inspectable(ptr) {
    var color: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILampArrayBlinkEffect_6(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiILampArrayBlinkEffect_7(ptr, byValue(s0, 4L)))
        }
    var attackDuration: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILampArrayBlinkEffect_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiILampArrayBlinkEffect_9(ptr, byValue(s0, 8L)))
        }
    var sustainDuration: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILampArrayBlinkEffect_10(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiILampArrayBlinkEffect_11(ptr, byValue(s0, 8L)))
        }
    var decayDuration: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILampArrayBlinkEffect_12(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiILampArrayBlinkEffect_13(ptr, byValue(s0, 8L)))
        }
    var repetitionDelay: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILampArrayBlinkEffect_14(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiILampArrayBlinkEffect_15(ptr, byValue(s0, 8L)))
        }
    var startDelay: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILampArrayBlinkEffect_16(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiILampArrayBlinkEffect_17(ptr, byValue(s0, 8L)))
        }
    var occurrences: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILampArrayBlinkEffect_18(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILampArrayBlinkEffect_19(ptr, value))
        }
    var repetitionMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILampArrayBlinkEffect_20(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILampArrayBlinkEffect_21(ptr, value))
        }
    var zIndex: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILampArrayEffect_6(query(this@LampArrayBlinkEffect.ptr, guidOf(0x11d45590u, 0x57fbu, 0x4546u, 0xb1ce863107f740dfuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILampArrayEffect_7(query(this@LampArrayBlinkEffect.ptr, guidOf(0x11d45590u, 0x57fbu, 0x4546u, 0xb1ce863107f740dfuL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xebbf35f6u, 0x2fc5u, 0x4bb3u, 0xb3c36221a7680d13uL)
    }
}

private fun abiILampArrayColorRampEffect_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArrayColorRampEffect_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiILampArrayColorRampEffect_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArrayColorRampEffect_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiILampArrayColorRampEffect_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArrayColorRampEffect_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiILampArrayColorRampEffect_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArrayColorRampEffect_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class LampArrayColorRampEffect(ptr: COpaquePointer) : Inspectable(ptr) {
    var color: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILampArrayColorRampEffect_6(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiILampArrayColorRampEffect_7(ptr, byValue(s0, 4L)))
        }
    var rampDuration: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILampArrayColorRampEffect_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiILampArrayColorRampEffect_9(ptr, byValue(s0, 8L)))
        }
    var startDelay: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILampArrayColorRampEffect_10(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiILampArrayColorRampEffect_11(ptr, byValue(s0, 8L)))
        }
    var completionBehavior: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILampArrayColorRampEffect_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILampArrayColorRampEffect_13(ptr, value))
        }
    var zIndex: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILampArrayEffect_6(query(this@LampArrayColorRampEffect.ptr, guidOf(0x11d45590u, 0x57fbu, 0x4546u, 0xb1ce863107f740dfuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILampArrayEffect_7(query(this@LampArrayColorRampEffect.ptr, guidOf(0x11d45590u, 0x57fbu, 0x4546u, 0xb1ce863107f740dfuL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b004437u, 0x40a7u, 0x432eu, 0xa0b90d570c2153ffuL)
    }
}

private fun abiILampArrayCustomEffect_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArrayCustomEffect_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiILampArrayCustomEffect_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArrayCustomEffect_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class LampArrayCustomEffect(ptr: COpaquePointer) : Inspectable(ptr) {
    var duration: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILampArrayCustomEffect_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiILampArrayCustomEffect_7(ptr, byValue(s0, 8L)))
        }
    var updateInterval: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILampArrayCustomEffect_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiILampArrayCustomEffect_9(ptr, byValue(s0, 8L)))
        }
    fun onUpdateRequested(handler: (windows.devices.lights.effects.LampArrayCustomEffect?, windows.devices.lights.effects.LampArrayUpdateRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x7d91af6eu, 0xba44u, 0x5a0fu, 0xbc643901fd33661cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.lights.effects.LampArrayCustomEffect(it) }
            val p1 = lent(a1) { windows.devices.lights.effects.LampArrayUpdateRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var zIndex: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILampArrayEffect_6(query(this@LampArrayCustomEffect.ptr, guidOf(0x11d45590u, 0x57fbu, 0x4546u, 0xb1ce863107f740dfuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILampArrayEffect_7(query(this@LampArrayCustomEffect.ptr, guidOf(0x11d45590u, 0x57fbu, 0x4546u, 0xb1ce863107f740dfuL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec579170u, 0x3c34u, 0x4876u, 0x818b5765f78b0ee4uL)
    }
}

object LampArrayEffectCompletionBehavior {
    const val ClearState: Int = 0
    const val KeepState: Int = 1
}

private fun abiILampArrayEffectPlaylist_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArrayEffectPlaylist_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiILampArrayEffectPlaylist_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiILampArrayEffectPlaylist_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiILampArrayEffectPlaylist_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiILampArrayEffectPlaylist_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArrayEffectPlaylist_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiILampArrayEffectPlaylist_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArrayEffectPlaylist_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiILampArrayEffectPlaylist_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArrayEffectPlaylist_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVectorView_1_6_6386(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_6387(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterator_ILampArrayEffect: CValue<GUID> get() = guidOf(0xde51580cu, 0x48a6u, 0x50b5u, 0x976b05894699015auL)

private fun abiIIterator_1_6_6388(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_6389(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_6390(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_ILampArrayEffect(ptr: COpaquePointer) : ComIterator<windows.devices.lights.effects.ILampArrayEffect?>(ptr) {
    override val current: windows.devices.lights.effects.ILampArrayEffect? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_6388(ptr, out.ptr))
        out.value?.let { windows.devices.lights.effects.ILampArrayEffect(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_6389(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_6390(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xde51580cu, 0x48a6u, 0x50b5u, 0x976b05894699015auL)
    }
}

private fun abiIIterable_1_6_6391(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_LampArrayEffectPlaylist: CValue<GUID> get() = guidOf(0x2314acdau, 0xc5dfu, 0x5051u, 0x977d94d79d1312fbuL)

val IID_IIterator_LampArrayEffectPlaylist: CValue<GUID> get() = guidOf(0x2aaabbc2u, 0x4c18u, 0x5d1cu, 0x9e09c1249eb46817uL)

class IIterator_LampArrayEffectPlaylist(ptr: COpaquePointer) : ComIterator<windows.devices.lights.effects.LampArrayEffectPlaylist?>(ptr) {
    override val current: windows.devices.lights.effects.LampArrayEffectPlaylist? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_6388(ptr, out.ptr))
        out.value?.let { windows.devices.lights.effects.LampArrayEffectPlaylist(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_6389(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_6390(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2aaabbc2u, 0x4c18u, 0x5d1cu, 0x9e09c1249eb46817uL)
    }
}

class IIterable_LampArrayEffectPlaylist(ptr: COpaquePointer) : ComIterable<windows.devices.lights.effects.LampArrayEffectPlaylist?>(ptr) {
    override fun first(): windows.devices.lights.effects.IIterator_LampArrayEffectPlaylist? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_6391(ptr, out.ptr))
        out.value?.let { windows.devices.lights.effects.IIterator_LampArrayEffectPlaylist(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2314acdau, 0xc5dfu, 0x5051u, 0x977d94d79d1312fbuL)
    }
}

private fun abiILampArrayEffectPlaylistStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArrayEffectPlaylistStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArrayEffectPlaylistStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LampArrayEffectPlaylist(ptr: COpaquePointer) : ComVector<windows.devices.lights.effects.ILampArrayEffect?>(ptr) {
    constructor() : this(activate("Windows.Devices.Lights.Effects.LampArrayEffectPlaylist"))
    fun append(effect: Inspectable?): Unit = memScoped {
        val q0 = effect?.let { query(it.ptr, guidOf(0x11d45590u, 0x57fbu, 0x4546u, 0xb1ce863107f740dfuL)) }
        checkHresult(abiILampArrayEffectPlaylist_6(ptr, q0))
        Unit
    }
    fun overrideZIndex(zIndex: Int): Unit = memScoped {
        checkHresult(abiILampArrayEffectPlaylist_7(ptr, zIndex))
        Unit
    }
    fun start(): Unit = memScoped {
        checkHresult(abiILampArrayEffectPlaylist_8(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiILampArrayEffectPlaylist_9(ptr))
        Unit
    }
    fun pause(): Unit = memScoped {
        checkHresult(abiILampArrayEffectPlaylist_10(ptr))
        Unit
    }
    var effectStartMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILampArrayEffectPlaylist_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILampArrayEffectPlaylist_12(ptr, value))
        }
    var occurrences: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILampArrayEffectPlaylist_13(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILampArrayEffectPlaylist_14(ptr, value))
        }
    var repetitionMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILampArrayEffectPlaylist_15(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILampArrayEffectPlaylist_16(ptr, value))
        }
    override operator fun get(index: UInt): windows.devices.lights.effects.ILampArrayEffect? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_6386(query(this@LampArrayEffectPlaylist.ptr, guidOf(0x97159586u, 0x9fb0u, 0x56d4u, 0x9df48c36ea15100euL)), index, out.ptr))
        out.value?.let { windows.devices.lights.effects.ILampArrayEffect(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_6387(query(this@LampArrayEffectPlaylist.ptr, guidOf(0x97159586u, 0x9fb0u, 0x56d4u, 0x9df48c36ea15100euL)), out.ptr))
        out.value
    }
    fun first(): windows.devices.lights.effects.IIterator_ILampArrayEffect? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_6391(query(this@LampArrayEffectPlaylist.ptr, guidOf(0x3f108d37u, 0x6679u, 0x5590u, 0xaed2033362fbf413uL)), out.ptr))
        out.value?.let { windows.devices.lights.effects.IIterator_ILampArrayEffect(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7de58bfeu, 0x6f61u, 0x4103u, 0x98c7d6632f7b9169uL)
        fun startAll(value0: Inspectable?): Unit = memScoped {
            val q0 = value0?.let { query(it.ptr, guidOf(0x2314acdau, 0xc5dfu, 0x5051u, 0x977d94d79d1312fbuL)) }
            checkHresult(abiILampArrayEffectPlaylistStatics_6(factory("Windows.Devices.Lights.Effects.LampArrayEffectPlaylist", guidOf(0xfb15235cu, 0xea35u, 0x4c7fu, 0xa016f3bfc6a6c47duL)), q0))
            Unit
        }
    
        fun stopAll(value0: Inspectable?): Unit = memScoped {
            val q0 = value0?.let { query(it.ptr, guidOf(0x2314acdau, 0xc5dfu, 0x5051u, 0x977d94d79d1312fbuL)) }
            checkHresult(abiILampArrayEffectPlaylistStatics_7(factory("Windows.Devices.Lights.Effects.LampArrayEffectPlaylist", guidOf(0xfb15235cu, 0xea35u, 0x4c7fu, 0xa016f3bfc6a6c47duL)), q0))
            Unit
        }
    
        fun pauseAll(value0: Inspectable?): Unit = memScoped {
            val q0 = value0?.let { query(it.ptr, guidOf(0x2314acdau, 0xc5dfu, 0x5051u, 0x977d94d79d1312fbuL)) }
            checkHresult(abiILampArrayEffectPlaylistStatics_8(factory("Windows.Devices.Lights.Effects.LampArrayEffectPlaylist", guidOf(0xfb15235cu, 0xea35u, 0x4c7fu, 0xa016f3bfc6a6c47duL)), q0))
            Unit
        }
    
    }
}

object LampArrayEffectStartMode {
    const val Sequential: Int = 0
    const val Simultaneous: Int = 1
}

object LampArrayRepetitionMode {
    const val Occurrences: Int = 0
    const val Forever: Int = 1
}

private fun abiILampArraySolidEffect_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArraySolidEffect_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiILampArraySolidEffect_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArraySolidEffect_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiILampArraySolidEffect_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArraySolidEffect_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiILampArraySolidEffect_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArraySolidEffect_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class LampArraySolidEffect(ptr: COpaquePointer) : Inspectable(ptr) {
    var color: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILampArraySolidEffect_6(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiILampArraySolidEffect_7(ptr, byValue(s0, 4L)))
        }
    var duration: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILampArraySolidEffect_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiILampArraySolidEffect_9(ptr, byValue(s0, 8L)))
        }
    var startDelay: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILampArraySolidEffect_10(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiILampArraySolidEffect_11(ptr, byValue(s0, 8L)))
        }
    var completionBehavior: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILampArraySolidEffect_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILampArraySolidEffect_13(ptr, value))
        }
    var zIndex: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILampArrayEffect_6(query(this@LampArraySolidEffect.ptr, guidOf(0x11d45590u, 0x57fbu, 0x4546u, 0xb1ce863107f740dfuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILampArrayEffect_7(query(this@LampArraySolidEffect.ptr, guidOf(0x11d45590u, 0x57fbu, 0x4546u, 0xb1ce863107f740dfuL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x441f8213u, 0x43ccu, 0x4b33u, 0x80ebc6ddde7dc8eduL)
    }
}

private fun abiILampArrayUpdateRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArrayUpdateRequestedEventArgs_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiILampArrayUpdateRequestedEventArgs_8(self: COpaquePointer?, a0: Int, a1: Long): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, a1)

class LampArrayUpdateRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val sinceStarted: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILampArrayUpdateRequestedEventArgs_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    fun setColor(desiredColor: windows.ui.Color): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        desiredColor.write(s0)
        checkHresult(abiILampArrayUpdateRequestedEventArgs_7(ptr, byValue(s0, 4L)))
        Unit
    }
    fun setColorForIndex(lampIndex: Int, desiredColor: windows.ui.Color): Unit = memScoped {
        val s1 = allocArray<LongVar>(1)
        desiredColor.write(s1)
        checkHresult(abiILampArrayUpdateRequestedEventArgs_8(ptr, lampIndex, byValue(s1, 4L)))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73560d6au, 0x576au, 0x48afu, 0x853967ffa0ab3516uL)
    }
}

