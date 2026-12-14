@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.media.closedcaptioning

import kotlinx.cinterop.*
import windows.runtime.*

object ClosedCaptionColor {
    const val Default: Int = 0
    const val White: Int = 1
    const val Black: Int = 2
    const val Red: Int = 3
    const val Green: Int = 4
    const val Blue: Int = 5
    const val Yellow: Int = 6
    const val Magenta: Int = 7
    const val Cyan: Int = 8
}

object ClosedCaptionEdgeEffect {
    const val Default: Int = 0
    const val None: Int = 1
    const val Raised: Int = 2
    const val Depressed: Int = 3
    const val Uniform: Int = 4
    const val DropShadow: Int = 5
}

object ClosedCaptionOpacity {
    const val Default: Int = 0
    const val OneHundredPercent: Int = 1
    const val SeventyFivePercent: Int = 2
    const val TwentyFivePercent: Int = 3
    const val ZeroPercent: Int = 4
}

private fun abiIClosedCaptionPropertiesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosedCaptionPropertiesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosedCaptionPropertiesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosedCaptionPropertiesStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosedCaptionPropertiesStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosedCaptionPropertiesStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosedCaptionPropertiesStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosedCaptionPropertiesStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosedCaptionPropertiesStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosedCaptionPropertiesStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosedCaptionPropertiesStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosedCaptionPropertiesStatics_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ClosedCaptionProperties(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun onPropertiesChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Media.ClosedCaptioning.ClosedCaptionProperties", guidOf(0x9de26870u, 0x37deu, 0x4197u, 0x88459a48dc5ac317uL)), 6, 7, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        val fontColor: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIClosedCaptionPropertiesStatics_6(factory("Windows.Media.ClosedCaptioning.ClosedCaptionProperties", guidOf(0x10aa1f84u, 0xcc30u, 0x4141u, 0xb5035272289e0c20uL)), out.ptr))
            out.value
        }
    
        val computedFontColor: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIClosedCaptionPropertiesStatics_7(factory("Windows.Media.ClosedCaptioning.ClosedCaptionProperties", guidOf(0x10aa1f84u, 0xcc30u, 0x4141u, 0xb5035272289e0c20uL)), out))
            windows.ui.Color.read(out)
        }
    
        val fontOpacity: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIClosedCaptionPropertiesStatics_8(factory("Windows.Media.ClosedCaptioning.ClosedCaptionProperties", guidOf(0x10aa1f84u, 0xcc30u, 0x4141u, 0xb5035272289e0c20uL)), out.ptr))
            out.value
        }
    
        val fontSize: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIClosedCaptionPropertiesStatics_9(factory("Windows.Media.ClosedCaptioning.ClosedCaptionProperties", guidOf(0x10aa1f84u, 0xcc30u, 0x4141u, 0xb5035272289e0c20uL)), out.ptr))
            out.value
        }
    
        val fontStyle: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIClosedCaptionPropertiesStatics_10(factory("Windows.Media.ClosedCaptioning.ClosedCaptionProperties", guidOf(0x10aa1f84u, 0xcc30u, 0x4141u, 0xb5035272289e0c20uL)), out.ptr))
            out.value
        }
    
        val fontEffect: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIClosedCaptionPropertiesStatics_11(factory("Windows.Media.ClosedCaptioning.ClosedCaptionProperties", guidOf(0x10aa1f84u, 0xcc30u, 0x4141u, 0xb5035272289e0c20uL)), out.ptr))
            out.value
        }
    
        val backgroundColor: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIClosedCaptionPropertiesStatics_12(factory("Windows.Media.ClosedCaptioning.ClosedCaptionProperties", guidOf(0x10aa1f84u, 0xcc30u, 0x4141u, 0xb5035272289e0c20uL)), out.ptr))
            out.value
        }
    
        val computedBackgroundColor: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIClosedCaptionPropertiesStatics_13(factory("Windows.Media.ClosedCaptioning.ClosedCaptionProperties", guidOf(0x10aa1f84u, 0xcc30u, 0x4141u, 0xb5035272289e0c20uL)), out))
            windows.ui.Color.read(out)
        }
    
        val backgroundOpacity: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIClosedCaptionPropertiesStatics_14(factory("Windows.Media.ClosedCaptioning.ClosedCaptionProperties", guidOf(0x10aa1f84u, 0xcc30u, 0x4141u, 0xb5035272289e0c20uL)), out.ptr))
            out.value
        }
    
        val regionColor: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIClosedCaptionPropertiesStatics_15(factory("Windows.Media.ClosedCaptioning.ClosedCaptionProperties", guidOf(0x10aa1f84u, 0xcc30u, 0x4141u, 0xb5035272289e0c20uL)), out.ptr))
            out.value
        }
    
        val computedRegionColor: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIClosedCaptionPropertiesStatics_16(factory("Windows.Media.ClosedCaptioning.ClosedCaptionProperties", guidOf(0x10aa1f84u, 0xcc30u, 0x4141u, 0xb5035272289e0c20uL)), out))
            windows.ui.Color.read(out)
        }
    
        val regionOpacity: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIClosedCaptionPropertiesStatics_17(factory("Windows.Media.ClosedCaptioning.ClosedCaptionProperties", guidOf(0x10aa1f84u, 0xcc30u, 0x4141u, 0xb5035272289e0c20uL)), out.ptr))
            out.value
        }
    
    }
}

object ClosedCaptionSize {
    const val Default: Int = 0
    const val FiftyPercent: Int = 1
    const val OneHundredPercent: Int = 2
    const val OneHundredFiftyPercent: Int = 3
    const val TwoHundredPercent: Int = 4
}

object ClosedCaptionStyle {
    const val Default: Int = 0
    const val MonospacedWithSerifs: Int = 1
    const val ProportionalWithSerifs: Int = 2
    const val MonospacedWithoutSerifs: Int = 3
    const val ProportionalWithoutSerifs: Int = 4
    const val Casual: Int = 5
    const val Cursive: Int = 6
    const val SmallCapitals: Int = 7
}

private fun abiIClosedCaptionTheme_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosedCaptionTheme_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosedCaptionTheme_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosedCaptionTheme_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosedCaptionTheme_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosedCaptionTheme_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosedCaptionTheme_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosedCaptionTheme_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosedCaptionTheme_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosedCaptionTheme_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosedCaptionTheme_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosedCaptionTheme_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosedCaptionTheme_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosedCaptionTheme_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosedCaptionThemeStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosedCaptionThemeStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ClosedCaptionTheme(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClosedCaptionTheme_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClosedCaptionTheme_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val fontColor: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIClosedCaptionTheme_8(ptr, out.ptr))
        out.value
    }
    val computedFontColor: windows.ui.Color get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIClosedCaptionTheme_9(ptr, out))
        windows.ui.Color.read(out)
    }
    val fontOpacity: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIClosedCaptionTheme_10(ptr, out.ptr))
        out.value
    }
    val fontSize: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIClosedCaptionTheme_11(ptr, out.ptr))
        out.value
    }
    val fontStyle: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIClosedCaptionTheme_12(ptr, out.ptr))
        out.value
    }
    val fontEffect: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIClosedCaptionTheme_13(ptr, out.ptr))
        out.value
    }
    val backgroundColor: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIClosedCaptionTheme_14(ptr, out.ptr))
        out.value
    }
    val computedBackgroundColor: windows.ui.Color get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIClosedCaptionTheme_15(ptr, out))
        windows.ui.Color.read(out)
    }
    val backgroundOpacity: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIClosedCaptionTheme_16(ptr, out.ptr))
        out.value
    }
    val regionColor: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIClosedCaptionTheme_17(ptr, out.ptr))
        out.value
    }
    val computedRegionColor: windows.ui.Color get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIClosedCaptionTheme_18(ptr, out))
        windows.ui.Color.read(out)
    }
    val regionOpacity: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIClosedCaptionTheme_19(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd3974055u, 0xb9b5u, 0x52a4u, 0xb65530661f73d1c1uL)
        fun getSelectedTheme(): windows.media.closedcaptioning.ClosedCaptionTheme? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClosedCaptionThemeStatics_7(factory("Windows.Media.ClosedCaptioning.ClosedCaptionTheme", guidOf(0x938ae0fu, 0x214eu, 0x5760u, 0x88c9bb3f1b54f3c7uL)), out.ptr))
            out.value?.let { windows.media.closedcaptioning.ClosedCaptionTheme(it) }
        }
    
        fun trySetSelectedTheme(value0: windows.media.closedcaptioning.ClosedCaptionTheme?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIClosedCaptionThemeStatics_8(factory("Windows.Media.ClosedCaptioning.ClosedCaptionTheme", guidOf(0x938ae0fu, 0x214eu, 0x5760u, 0x88c9bb3f1b54f3c7uL)), value0?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun onThemesChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Media.ClosedCaptioning.ClosedCaptionTheme", guidOf(0x938ae0fu, 0x214eu, 0x5760u, 0x88c9bb3f1b54f3c7uL)), 9, 10, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onSelectedThemeChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Media.ClosedCaptioning.ClosedCaptionTheme", guidOf(0x938ae0fu, 0x214eu, 0x5760u, 0x88c9bb3f1b54f3c7uL)), 11, 12, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
    }
}

