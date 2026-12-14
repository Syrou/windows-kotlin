@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.graphics.display

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAdvancedColorInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedColorInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedColorInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedColorInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedColorInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedColorInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedColorInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedColorInfo_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedColorInfo_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedColorInfo_15(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAdvancedColorInfo_16(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class AdvancedColorInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val currentAdvancedColorKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAdvancedColorInfo_6(ptr, out.ptr))
        out.value
    }
    val redPrimary: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAdvancedColorInfo_7(ptr, out))
        windows.foundation.Point.read(out)
    }
    val greenPrimary: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAdvancedColorInfo_8(ptr, out))
        windows.foundation.Point.read(out)
    }
    val bluePrimary: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAdvancedColorInfo_9(ptr, out))
        windows.foundation.Point.read(out)
    }
    val whitePoint: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAdvancedColorInfo_10(ptr, out))
        windows.foundation.Point.read(out)
    }
    val maxLuminanceInNits: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIAdvancedColorInfo_11(ptr, out.ptr))
        out.value
    }
    val minLuminanceInNits: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIAdvancedColorInfo_12(ptr, out.ptr))
        out.value
    }
    val maxAverageFullFrameLuminanceInNits: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIAdvancedColorInfo_13(ptr, out.ptr))
        out.value
    }
    val sdrWhiteLevelInNits: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIAdvancedColorInfo_14(ptr, out.ptr))
        out.value
    }
    fun isHdrMetadataFormatCurrentlySupported(format: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAdvancedColorInfo_15(ptr, format, out.ptr))
        out.value.toInt() != 0
    }
    fun isAdvancedColorKindAvailable(kind: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAdvancedColorInfo_16(ptr, kind, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8797dcfbu, 0xb229u, 0x4081u, 0xae9a2cc85e34ad6auL)
    }
}

object AdvancedColorKind {
    const val StandardDynamicRange: Int = 0
    const val WideColorGamut: Int = 1
    const val HighDynamicRange: Int = 2
}

private fun abiIBrightnessOverride_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBrightnessOverride_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBrightnessOverride_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBrightnessOverride_9(self: COpaquePointer?, a0: Double, a1: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Double, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIBrightnessOverride_10(self: COpaquePointer?, a0: Int, a1: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIBrightnessOverride_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIBrightnessOverride_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBrightnessOverride_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBrightnessOverrideStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBrightnessOverrideStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIBrightnessOverrideStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class BrightnessOverride(ptr: COpaquePointer) : Inspectable(ptr) {
    val isSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBrightnessOverride_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isOverrideActive: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBrightnessOverride_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val brightnessLevel: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIBrightnessOverride_8(ptr, out.ptr))
        out.value
    }
    fun setBrightnessLevel(brightnessLevel: Double, options: UInt): Unit = memScoped {
        checkHresult(abiIBrightnessOverride_9(ptr, brightnessLevel, options))
        Unit
    }
    fun setBrightnessScenario(scenario: Int, options: UInt): Unit = memScoped {
        checkHresult(abiIBrightnessOverride_10(ptr, scenario, options))
        Unit
    }
    fun getLevelForScenario(scenario: Int): Double = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIBrightnessOverride_11(ptr, scenario, out.ptr))
        out.value
    }
    fun startOverride(): Unit = memScoped {
        checkHresult(abiIBrightnessOverride_12(ptr))
        Unit
    }
    fun stopOverride(): Unit = memScoped {
        checkHresult(abiIBrightnessOverride_13(ptr))
        Unit
    }
    fun onIsSupportedChanged(handler: (windows.graphics.display.BrightnessOverride?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0xa460214eu, 0x6620u, 0x521du, 0x9cb9a0a0f732ce90uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.display.BrightnessOverride(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onIsOverrideActiveChanged(handler: (windows.graphics.display.BrightnessOverride?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0xa460214eu, 0x6620u, 0x521du, 0x9cb9a0a0f732ce90uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.display.BrightnessOverride(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onBrightnessLevelChanged(handler: (windows.graphics.display.BrightnessOverride?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 18, 19, delegate2(guidOf(0xa460214eu, 0x6620u, 0x521du, 0x9cb9a0a0f732ce90uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.display.BrightnessOverride(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96c9621au, 0xc143u, 0x4392u, 0xbedd4a7e9574c8fduL)
        fun getDefaultForSystem(): windows.graphics.display.BrightnessOverride? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBrightnessOverrideStatics_6(factory("Windows.Graphics.Display.BrightnessOverride", guidOf(0x3a7b9edu, 0xe1f1u, 0x4a68u, 0xa11f946ad8ce5393uL)), out.ptr))
            out.value?.let { windows.graphics.display.BrightnessOverride(it) }
        }
    
        fun getForCurrentView(): windows.graphics.display.BrightnessOverride? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBrightnessOverrideStatics_7(factory("Windows.Graphics.Display.BrightnessOverride", guidOf(0x3a7b9edu, 0xe1f1u, 0x4a68u, 0xa11f946ad8ce5393uL)), out.ptr))
            out.value?.let { windows.graphics.display.BrightnessOverride(it) }
        }
    
        suspend fun saveForSystemAsync(value0: windows.graphics.display.BrightnessOverride?): Boolean {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIBrightnessOverrideStatics_8(factory("Windows.Graphics.Display.BrightnessOverride", guidOf(0x3a7b9edu, 0xe1f1u, 0x4a68u, 0xa11f946ad8ce5393uL)), value0?.ptr, out.ptr))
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
    
    }
}

private fun abiIBrightnessOverrideSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBrightnessOverrideSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBrightnessOverrideSettingsStatics_6(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIBrightnessOverrideSettingsStatics_7(self: COpaquePointer?, a0: Float, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Float, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIBrightnessOverrideSettingsStatics_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class BrightnessOverrideSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    val desiredLevel: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIBrightnessOverrideSettings_6(ptr, out.ptr))
        out.value
    }
    val desiredNits: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIBrightnessOverrideSettings_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd112ab2au, 0x7604u, 0x4dbau, 0xbcf84b6f49502cb0uL)
        fun createFromLevel(level: Double): windows.graphics.display.BrightnessOverrideSettings? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBrightnessOverrideSettingsStatics_6(factory("Windows.Graphics.Display.BrightnessOverrideSettings", guidOf(0xd487dc90u, 0x6f74u, 0x440bu, 0xb3835fe96cf00b0fuL)), level, out.ptr))
            out.value?.let { windows.graphics.display.BrightnessOverrideSettings(it) }
        }
    
        fun createFromNits(nits: Float): windows.graphics.display.BrightnessOverrideSettings? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBrightnessOverrideSettingsStatics_7(factory("Windows.Graphics.Display.BrightnessOverrideSettings", guidOf(0xd487dc90u, 0x6f74u, 0x440bu, 0xb3835fe96cf00b0fuL)), nits, out.ptr))
            out.value?.let { windows.graphics.display.BrightnessOverrideSettings(it) }
        }
    
        fun createFromDisplayBrightnessOverrideScenario(overrideScenario: Int): windows.graphics.display.BrightnessOverrideSettings? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBrightnessOverrideSettingsStatics_8(factory("Windows.Graphics.Display.BrightnessOverrideSettings", guidOf(0xd487dc90u, 0x6f74u, 0x440bu, 0xb3835fe96cf00b0fuL)), overrideScenario, out.ptr))
            out.value?.let { windows.graphics.display.BrightnessOverrideSettings(it) }
        }
    
    }
}

private fun abiIColorOverrideSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorOverrideSettingsStatics_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class ColorOverrideSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    val desiredDisplayColorOverrideScenario: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIColorOverrideSettings_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfbefa134u, 0x4a81u, 0x4c4du, 0xa5b67d1b5c4bd00buL)
        fun createFromDisplayColorOverrideScenario(overrideScenario: Int): windows.graphics.display.ColorOverrideSettings? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIColorOverrideSettingsStatics_6(factory("Windows.Graphics.Display.ColorOverrideSettings", guidOf(0xb068e05fu, 0xc41fu, 0x4ac9u, 0xafab827ab6248f9auL)), overrideScenario, out.ptr))
            out.value?.let { windows.graphics.display.ColorOverrideSettings(it) }
        }
    
    }
}

object DisplayBrightnessOverrideOptions {
    const val None: Int = 0
    const val UseDimmedPolicyWhenBatteryIsLow: Int = 1
}

object DisplayBrightnessOverrideScenario {
    const val IdleBrightness: Int = 0
    const val BarcodeReadingBrightness: Int = 1
    const val FullBrightness: Int = 2
}

object DisplayBrightnessScenario {
    const val DefaultBrightness: Int = 0
    const val IdleBrightness: Int = 1
    const val BarcodeReadingBrightness: Int = 2
    const val FullBrightness: Int = 3
}

object DisplayColorOverrideScenario {
    const val Accurate: Int = 0
}

private fun abiIDisplayEnhancementOverride_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayEnhancementOverride_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayEnhancementOverride_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayEnhancementOverride_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayEnhancementOverride_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayEnhancementOverride_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayEnhancementOverride_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayEnhancementOverride_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDisplayEnhancementOverride_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDisplayEnhancementOverrideStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DisplayEnhancementOverride(ptr: COpaquePointer) : Inspectable(ptr) {
    var colorOverrideSettings: windows.graphics.display.ColorOverrideSettings?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayEnhancementOverride_6(ptr, out.ptr))
        out.value?.let { windows.graphics.display.ColorOverrideSettings(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIDisplayEnhancementOverride_7(ptr, value?.ptr))
        }
    var brightnessOverrideSettings: windows.graphics.display.BrightnessOverrideSettings?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayEnhancementOverride_8(ptr, out.ptr))
        out.value?.let { windows.graphics.display.BrightnessOverrideSettings(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIDisplayEnhancementOverride_9(ptr, value?.ptr))
        }
    val canOverride: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDisplayEnhancementOverride_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isOverrideActive: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDisplayEnhancementOverride_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun getCurrentDisplayEnhancementOverrideCapabilities(): windows.graphics.display.DisplayEnhancementOverrideCapabilities? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayEnhancementOverride_12(ptr, out.ptr))
        out.value?.let { windows.graphics.display.DisplayEnhancementOverrideCapabilities(it) }
    }
    fun requestOverride(): Unit = memScoped {
        checkHresult(abiIDisplayEnhancementOverride_13(ptr))
        Unit
    }
    fun stopOverride(): Unit = memScoped {
        checkHresult(abiIDisplayEnhancementOverride_14(ptr))
        Unit
    }
    fun onCanOverrideChanged(handler: (windows.graphics.display.DisplayEnhancementOverride?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 15, 16, delegate2(guidOf(0x3247b54bu, 0x7f00u, 0x5555u, 0x81dfafae022f0796uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.display.DisplayEnhancementOverride(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onIsOverrideActiveChanged(handler: (windows.graphics.display.DisplayEnhancementOverride?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 17, 18, delegate2(guidOf(0x3247b54bu, 0x7f00u, 0x5555u, 0x81dfafae022f0796uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.display.DisplayEnhancementOverride(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDisplayEnhancementOverrideCapabilitiesChanged(handler: (windows.graphics.display.DisplayEnhancementOverride?, windows.graphics.display.DisplayEnhancementOverrideCapabilitiesChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 19, 20, delegate2(guidOf(0x7e61af14u, 0x3e29u, 0x5039u, 0x92ee3f2472b99e43uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.display.DisplayEnhancementOverride(it) }
            val p1 = lent(a1) { windows.graphics.display.DisplayEnhancementOverrideCapabilitiesChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x429594cfu, 0xd97au, 0x4b02u, 0xa4285c4292f7f522uL)
        fun getForCurrentView(): windows.graphics.display.DisplayEnhancementOverride? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDisplayEnhancementOverrideStatics_6(factory("Windows.Graphics.Display.DisplayEnhancementOverride", guidOf(0xcf5b7ec1u, 0x9791u, 0x4453u, 0xb01329b6f778e519uL)), out.ptr))
            out.value?.let { windows.graphics.display.DisplayEnhancementOverride(it) }
        }
    
    }
}

private fun abiIDisplayEnhancementOverrideCapabilities_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayEnhancementOverrideCapabilities_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_NitRange: CValue<GUID> get() = guidOf(0xcc8ef226u, 0x50c1u, 0x5efau, 0x98c41043d0bf5b35uL)

private fun abiIVectorView_1_6_10071(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

data class NitRange(val minNits: Float, val maxNits: Float, val stepSizeNits: Float) {
    fun write(memory: COpaquePointer) {
        fieldAt<FloatVar>(memory, 0L).value = minNits
        fieldAt<FloatVar>(memory, 4L).value = maxNits
        fieldAt<FloatVar>(memory, 8L).value = stepSizeNits
    }

    companion object {
        fun read(memory: COpaquePointer): NitRange = NitRange(fieldAt<FloatVar>(memory, 0L).value, fieldAt<FloatVar>(memory, 4L).value, fieldAt<FloatVar>(memory, 8L).value)
    }
}

private fun abiIVectorView_1_7_10072(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_NitRange(ptr: COpaquePointer) : ComVector<windows.graphics.display.NitRange>(ptr) {
    override operator fun get(index: UInt): windows.graphics.display.NitRange = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIVectorView_1_6_10071(ptr, index, out))
        windows.graphics.display.NitRange.read(out)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10072(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcc8ef226u, 0x50c1u, 0x5efau, 0x98c41043d0bf5b35uL)
    }
}

private fun abiIDisplayEnhancementOverrideCapabilities_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DisplayEnhancementOverrideCapabilities(ptr: COpaquePointer) : Inspectable(ptr) {
    val isBrightnessControlSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDisplayEnhancementOverrideCapabilities_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isBrightnessNitsControlSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDisplayEnhancementOverrideCapabilities_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun getSupportedNitRanges(): windows.graphics.display.IVectorView_NitRange? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayEnhancementOverrideCapabilities_8(ptr, out.ptr))
        out.value?.let { windows.graphics.display.IVectorView_NitRange(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x457060deu, 0xee5au, 0x47b7u, 0x99181e51e812ccc8uL)
    }
}

private fun abiIDisplayEnhancementOverrideCapabilitiesChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DisplayEnhancementOverrideCapabilitiesChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val capabilities: windows.graphics.display.DisplayEnhancementOverrideCapabilities? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayEnhancementOverrideCapabilitiesChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.graphics.display.DisplayEnhancementOverrideCapabilities(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb61e664u, 0x15fau, 0x49dau, 0x8b7707dbd2af585duL)
    }
}

private fun abiIDisplayInformation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayInformation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayInformation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayInformation_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayInformation_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayInformation_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayInformation_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IRandomAccessStream: CValue<GUID> get() = guidOf(0x430ececeu, 0x1418u, 0x5d19u, 0x81b25ddb381603ccuL)

private fun abiIDisplayInformation_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayInformation2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Double: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)

private fun abiIReference_1_6_10084(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Double(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIReference_1_6_10084(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)
    }
}

private fun abiIDisplayInformation3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayInformation4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayInformation4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayInformation5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayInformationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayInformationStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayInformationStatics_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class DisplayInformation(ptr: COpaquePointer) : Inspectable(ptr) {
    val currentOrientation: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDisplayInformation_6(ptr, out.ptr))
        out.value
    }
    val nativeOrientation: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDisplayInformation_7(ptr, out.ptr))
        out.value
    }
    fun onOrientationChanged(handler: (windows.graphics.display.DisplayInformation?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x86c4f619u, 0x67b6u, 0x51c7u, 0xb30dd8cf13625327uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.display.DisplayInformation(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val resolutionScale: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDisplayInformation_10(ptr, out.ptr))
        out.value
    }
    val logicalDpi: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIDisplayInformation_11(ptr, out.ptr))
        out.value
    }
    val rawDpiX: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIDisplayInformation_12(ptr, out.ptr))
        out.value
    }
    val rawDpiY: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIDisplayInformation_13(ptr, out.ptr))
        out.value
    }
    fun onDpiChanged(handler: (windows.graphics.display.DisplayInformation?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0x86c4f619u, 0x67b6u, 0x51c7u, 0xb30dd8cf13625327uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.display.DisplayInformation(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val stereoEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDisplayInformation_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun onStereoEnabledChanged(handler: (windows.graphics.display.DisplayInformation?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 17, 18, delegate2(guidOf(0x86c4f619u, 0x67b6u, 0x51c7u, 0xb30dd8cf13625327uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.display.DisplayInformation(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun getColorProfileAsync(): windows.storage.streams.IRandomAccessStream? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDisplayInformation_19(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x398c4183u, 0x793du, 0x5b00u, 0x819b4aef92485e94uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
            }
        }
    }
    fun onColorProfileChanged(handler: (windows.graphics.display.DisplayInformation?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 20, 21, delegate2(guidOf(0x86c4f619u, 0x67b6u, 0x51c7u, 0xb30dd8cf13625327uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.display.DisplayInformation(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val rawPixelsPerViewPixel: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIDisplayInformation2_6(query(this@DisplayInformation.ptr, guidOf(0x4dcd0021u, 0xfad1u, 0x4b8eu, 0x8edf775887b8bf19uL)), out.ptr))
        out.value
    }
    val diagonalSizeInInches: windows.graphics.display.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayInformation3_6(query(this@DisplayInformation.ptr, guidOf(0xdb15011du, 0xf09u, 0x4466u, 0x8ff311de9a3c929auL)), out.ptr))
        out.value?.let { windows.graphics.display.IReference_Double(it) }
    }
    val screenWidthInRawPixels: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDisplayInformation4_6(query(this@DisplayInformation.ptr, guidOf(0xc972ce2fu, 0x1242u, 0x46beu, 0xb536e1aafe9e7acfuL)), out.ptr))
        out.value
    }
    val screenHeightInRawPixels: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDisplayInformation4_7(query(this@DisplayInformation.ptr, guidOf(0xc972ce2fu, 0x1242u, 0x46beu, 0xb536e1aafe9e7acfuL)), out.ptr))
        out.value
    }
    fun getAdvancedColorInfo(): windows.graphics.display.AdvancedColorInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayInformation5_6(query(this@DisplayInformation.ptr, guidOf(0x3a5442dcu, 0x2cdeu, 0x4a8du, 0x80d121dc5adcc1aauL)), out.ptr))
        out.value?.let { windows.graphics.display.AdvancedColorInfo(it) }
    }
    fun onAdvancedColorInfoChanged(handler: (windows.graphics.display.DisplayInformation?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@DisplayInformation.ptr, guidOf(0x3a5442dcu, 0x2cdeu, 0x4a8du, 0x80d121dc5adcc1aauL)), 7, 8, delegate2(guidOf(0x86c4f619u, 0x67b6u, 0x51c7u, 0xb30dd8cf13625327uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.display.DisplayInformation(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbed112aeu, 0xadc3u, 0x4dc9u, 0xae65851f4d7d4799uL)
        fun getForCurrentView(): windows.graphics.display.DisplayInformation? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDisplayInformationStatics_6(factory("Windows.Graphics.Display.DisplayInformation", guidOf(0xc6a02a6cu, 0xd452u, 0x44dcu, 0xba0796f3c6adf9d1uL)), out.ptr))
            out.value?.let { windows.graphics.display.DisplayInformation(it) }
        }
    
        var autoRotationPreferences: UInt
            get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIDisplayInformationStatics_7(factory("Windows.Graphics.Display.DisplayInformation", guidOf(0xc6a02a6cu, 0xd452u, 0x44dcu, 0xba0796f3c6adf9d1uL)), out.ptr))
            out.value
        }
            set(value) = memScoped {
                checkHresult(abiIDisplayInformationStatics_8(factory("Windows.Graphics.Display.DisplayInformation", guidOf(0xc6a02a6cu, 0xd452u, 0x44dcu, 0xba0796f3c6adf9d1uL)), value))
            }
    
        fun onDisplayContentsInvalidated(handler: (windows.graphics.display.DisplayInformation?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Graphics.Display.DisplayInformation", guidOf(0xc6a02a6cu, 0xd452u, 0x44dcu, 0xba0796f3c6adf9d1uL)), 9, 10, delegate2(guidOf(0x86c4f619u, 0x67b6u, 0x51c7u, 0xb30dd8cf13625327uL)) { a0, a1 ->
                val p0 = lent(a0) { windows.graphics.display.DisplayInformation(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
    }
}

object DisplayOrientations {
    const val None: Int = 0
    const val Landscape: Int = 1
    const val Portrait: Int = 2
    const val LandscapeFlipped: Int = 4
    const val PortraitFlipped: Int = 8
}

private fun abiIDisplayPropertiesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayPropertiesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayPropertiesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayPropertiesStatics_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDisplayPropertiesStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayPropertiesStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayPropertiesStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayPropertiesStatics_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DisplayProperties(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val currentOrientation: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIDisplayPropertiesStatics_6(factory("Windows.Graphics.Display.DisplayProperties", guidOf(0x6937ed8du, 0x30eau, 0x4dedu, 0x82714553ff02f68auL)), out.ptr))
            out.value
        }
    
        val nativeOrientation: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIDisplayPropertiesStatics_7(factory("Windows.Graphics.Display.DisplayProperties", guidOf(0x6937ed8du, 0x30eau, 0x4dedu, 0x82714553ff02f68auL)), out.ptr))
            out.value
        }
    
        var autoRotationPreferences: UInt
            get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIDisplayPropertiesStatics_8(factory("Windows.Graphics.Display.DisplayProperties", guidOf(0x6937ed8du, 0x30eau, 0x4dedu, 0x82714553ff02f68auL)), out.ptr))
            out.value
        }
            set(value) = memScoped {
                checkHresult(abiIDisplayPropertiesStatics_9(factory("Windows.Graphics.Display.DisplayProperties", guidOf(0x6937ed8du, 0x30eau, 0x4dedu, 0x82714553ff02f68auL)), value))
            }
    
        fun onOrientationChanged(handler: (Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Graphics.Display.DisplayProperties", guidOf(0x6937ed8du, 0x30eau, 0x4dedu, 0x82714553ff02f68auL)), 10, 11, delegate1(guidOf(0xdbdd8b01u, 0xf1a1u, 0x46d1u, 0x9ee3543bcc995980uL)) { a0 ->
                val p0 = lent(a0) { Inspectable(it) }
                handler(p0)
                p0?.release()
            })
        }
    
        val resolutionScale: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIDisplayPropertiesStatics_12(factory("Windows.Graphics.Display.DisplayProperties", guidOf(0x6937ed8du, 0x30eau, 0x4dedu, 0x82714553ff02f68auL)), out.ptr))
            out.value
        }
    
        val logicalDpi: Float get() = memScoped {
            val out = alloc<FloatVar>()
            checkHresult(abiIDisplayPropertiesStatics_13(factory("Windows.Graphics.Display.DisplayProperties", guidOf(0x6937ed8du, 0x30eau, 0x4dedu, 0x82714553ff02f68auL)), out.ptr))
            out.value
        }
    
        fun onLogicalDpiChanged(handler: (Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Graphics.Display.DisplayProperties", guidOf(0x6937ed8du, 0x30eau, 0x4dedu, 0x82714553ff02f68auL)), 14, 15, delegate1(guidOf(0xdbdd8b01u, 0xf1a1u, 0x46d1u, 0x9ee3543bcc995980uL)) { a0 ->
                val p0 = lent(a0) { Inspectable(it) }
                handler(p0)
                p0?.release()
            })
        }
    
        val stereoEnabled: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIDisplayPropertiesStatics_16(factory("Windows.Graphics.Display.DisplayProperties", guidOf(0x6937ed8du, 0x30eau, 0x4dedu, 0x82714553ff02f68auL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun onStereoEnabledChanged(handler: (Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Graphics.Display.DisplayProperties", guidOf(0x6937ed8du, 0x30eau, 0x4dedu, 0x82714553ff02f68auL)), 17, 18, delegate1(guidOf(0xdbdd8b01u, 0xf1a1u, 0x46d1u, 0x9ee3543bcc995980uL)) { a0 ->
                val p0 = lent(a0) { Inspectable(it) }
                handler(p0)
                p0?.release()
            })
        }
    
        suspend fun getColorProfileAsync(): windows.storage.streams.IRandomAccessStream? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIDisplayPropertiesStatics_19(factory("Windows.Graphics.Display.DisplayProperties", guidOf(0x6937ed8du, 0x30eau, 0x4dedu, 0x82714553ff02f68auL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x398c4183u, 0x793du, 0x5b00u, 0x819b4aef92485e94uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
                }
            }
        }
    
        fun onColorProfileChanged(handler: (Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Graphics.Display.DisplayProperties", guidOf(0x6937ed8du, 0x30eau, 0x4dedu, 0x82714553ff02f68auL)), 20, 21, delegate1(guidOf(0xdbdd8b01u, 0xf1a1u, 0x46d1u, 0x9ee3543bcc995980uL)) { a0 ->
                val p0 = lent(a0) { Inspectable(it) }
                handler(p0)
                p0?.release()
            })
        }
    
        fun onDisplayContentsInvalidated(handler: (Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Graphics.Display.DisplayProperties", guidOf(0x6937ed8du, 0x30eau, 0x4dedu, 0x82714553ff02f68auL)), 22, 23, delegate1(guidOf(0xdbdd8b01u, 0xf1a1u, 0x46d1u, 0x9ee3543bcc995980uL)) { a0 ->
                val p0 = lent(a0) { Inspectable(it) }
                handler(p0)
                p0?.release()
            })
        }
    
    }
}

class DisplayServices(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b54f32bu, 0x890du, 0x5747u, 0xbd26fdbdeb0c8a71uL)
    }
}

object HdrMetadataFormat {
    const val Hdr10: Int = 0
    const val Hdr10Plus: Int = 1
}

object ResolutionScale {
    const val Invalid: Int = 0
    const val Scale100Percent: Int = 100
    const val Scale120Percent: Int = 120
    const val Scale125Percent: Int = 125
    const val Scale140Percent: Int = 140
    const val Scale150Percent: Int = 150
    const val Scale160Percent: Int = 160
    const val Scale175Percent: Int = 175
    const val Scale180Percent: Int = 180
    const val Scale200Percent: Int = 200
    const val Scale225Percent: Int = 225
    const val Scale250Percent: Int = 250
    const val Scale300Percent: Int = 300
    const val Scale350Percent: Int = 350
    const val Scale400Percent: Int = 400
    const val Scale450Percent: Int = 450
    const val Scale500Percent: Int = 500
}

