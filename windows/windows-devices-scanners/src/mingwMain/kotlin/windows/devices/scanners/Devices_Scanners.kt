@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.scanners

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIImageScannerFormatConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScannerFormatConfiguration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScannerFormatConfiguration_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIImageScannerFormatConfiguration_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class IImageScannerFormatConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    val defaultFormat: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerFormatConfiguration_6(ptr, out.ptr))
        out.value
    }
    var format: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerFormatConfiguration_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIImageScannerFormatConfiguration_8(ptr, value))
        }
    fun isFormatSupported(value0: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIImageScannerFormatConfiguration_9(ptr, value0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae275d11u, 0xdadfu, 0x4010u, 0xbf10cca5c83dcbb0uL)
    }
}

private fun abiIImageScannerSourceConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScannerSourceConfiguration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScannerSourceConfiguration_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScannerSourceConfiguration_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIImageScannerSourceConfiguration_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScannerSourceConfiguration_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIImageScannerSourceConfiguration_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIImageScannerSourceConfiguration_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

data class ImageScannerResolution(val dpiX: Float, val dpiY: Float) {
    fun write(memory: COpaquePointer) {
        fieldAt<FloatVar>(memory, 0L).value = dpiX
        fieldAt<FloatVar>(memory, 4L).value = dpiY
    }

    companion object {
        fun read(memory: COpaquePointer): ImageScannerResolution = ImageScannerResolution(fieldAt<FloatVar>(memory, 0L).value, fieldAt<FloatVar>(memory, 4L).value)
    }
}

private fun abiIImageScannerSourceConfiguration_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScannerSourceConfiguration_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScannerSourceConfiguration_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScannerSourceConfiguration_17(self: COpaquePointer?, a0: Long): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIImageScannerSourceConfiguration_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScannerSourceConfiguration_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScannerSourceConfiguration_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScannerSourceConfiguration_21(self: COpaquePointer?, a0: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIImageScannerSourceConfiguration_22(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIImageScannerSourceConfiguration_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScannerSourceConfiguration_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScannerSourceConfiguration_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScannerSourceConfiguration_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScannerSourceConfiguration_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScannerSourceConfiguration_28(self: COpaquePointer?, a0: Int): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIImageScannerSourceConfiguration_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScannerSourceConfiguration_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScannerSourceConfiguration_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScannerSourceConfiguration_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScannerSourceConfiguration_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScannerSourceConfiguration_34(self: COpaquePointer?, a0: Int): Int = method(self, 34).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class IImageScannerSourceConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    val minScanArea: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIImageScannerSourceConfiguration_6(ptr, out))
        windows.foundation.Size.read(out)
    }
    val maxScanArea: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIImageScannerSourceConfiguration_7(ptr, out))
        windows.foundation.Size.read(out)
    }
    var selectedScanRegion: windows.foundation.Rect
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIImageScannerSourceConfiguration_8(ptr, out))
        windows.foundation.Rect.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIImageScannerSourceConfiguration_9(ptr, byValue(s0, 16L)))
        }
    var autoCroppingMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIImageScannerSourceConfiguration_11(ptr, value))
        }
    fun isAutoCroppingModeSupported(value0: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIImageScannerSourceConfiguration_12(ptr, value0, out.ptr))
        out.value.toInt() != 0
    }
    val minResolution: windows.devices.scanners.ImageScannerResolution get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIImageScannerSourceConfiguration_13(ptr, out))
        windows.devices.scanners.ImageScannerResolution.read(out)
    }
    val maxResolution: windows.devices.scanners.ImageScannerResolution get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIImageScannerSourceConfiguration_14(ptr, out))
        windows.devices.scanners.ImageScannerResolution.read(out)
    }
    val opticalResolution: windows.devices.scanners.ImageScannerResolution get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIImageScannerSourceConfiguration_15(ptr, out))
        windows.devices.scanners.ImageScannerResolution.read(out)
    }
    var desiredResolution: windows.devices.scanners.ImageScannerResolution
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIImageScannerSourceConfiguration_16(ptr, out))
        windows.devices.scanners.ImageScannerResolution.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIImageScannerSourceConfiguration_17(ptr, byValue(s0, 8L)))
        }
    val actualResolution: windows.devices.scanners.ImageScannerResolution get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIImageScannerSourceConfiguration_18(ptr, out))
        windows.devices.scanners.ImageScannerResolution.read(out)
    }
    val defaultColorMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_19(ptr, out.ptr))
        out.value
    }
    var colorMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_20(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIImageScannerSourceConfiguration_21(ptr, value))
        }
    fun isColorModeSupported(value0: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIImageScannerSourceConfiguration_22(ptr, value0, out.ptr))
        out.value.toInt() != 0
    }
    val minBrightness: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_23(ptr, out.ptr))
        out.value
    }
    val maxBrightness: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_24(ptr, out.ptr))
        out.value
    }
    val brightnessStep: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_25(ptr, out.ptr))
        out.value
    }
    val defaultBrightness: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_26(ptr, out.ptr))
        out.value
    }
    var brightness: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_27(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIImageScannerSourceConfiguration_28(ptr, value))
        }
    val minContrast: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_29(ptr, out.ptr))
        out.value
    }
    val maxContrast: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_30(ptr, out.ptr))
        out.value
    }
    val contrastStep: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_31(ptr, out.ptr))
        out.value
    }
    val defaultContrast: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_32(ptr, out.ptr))
        out.value
    }
    var contrast: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_33(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIImageScannerSourceConfiguration_34(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)
    }
}

private fun abiIImageScanner_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScanner_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScanner_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIImageScanner_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScanner_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScanner_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScanner_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IAsyncOperation_ImageScannerPreviewResult: CValue<GUID> get() = guidOf(0x2f74576fu, 0x498u, 0x5348u, 0xbc3ba70d1a771718uL)

private fun abiIImageScanner_13(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

val IID_IAsyncOperationWithProgress_ImageScannerScanResult_UInt32: CValue<GUID> get() = guidOf(0x6e6e228au, 0xf618u, 0x5d33u, 0x852302d16672665buL)

private fun abiIImageScanner_14(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

val IID_IAsyncOperation_ImageScanner: CValue<GUID> get() = guidOf(0x75d78736u, 0x6c52u, 0x551eu, 0xab5f50674f323431uL)

private fun abiIImageScannerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIImageScannerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ImageScanner(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIImageScanner_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val defaultScanSource: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScanner_7(ptr, out.ptr))
        out.value
    }
    fun isScanSourceSupported(value0: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIImageScanner_8(ptr, value0, out.ptr))
        out.value.toInt() != 0
    }
    val flatbedConfiguration: windows.devices.scanners.ImageScannerFlatbedConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIImageScanner_9(ptr, out.ptr))
        out.value?.let { windows.devices.scanners.ImageScannerFlatbedConfiguration(it) }
    }
    val feederConfiguration: windows.devices.scanners.ImageScannerFeederConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIImageScanner_10(ptr, out.ptr))
        out.value?.let { windows.devices.scanners.ImageScannerFeederConfiguration(it) }
    }
    val autoConfiguration: windows.devices.scanners.ImageScannerAutoConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIImageScanner_11(ptr, out.ptr))
        out.value?.let { windows.devices.scanners.ImageScannerAutoConfiguration(it) }
    }
    fun isPreviewSupported(scanSource: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIImageScanner_12(ptr, scanSource, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun scanPreviewToStreamAsync(scanSource: Int, targetStream: Inspectable?): windows.devices.scanners.ImageScannerPreviewResult? {
        val operation = memScoped {
            val q1 = targetStream?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIImageScanner_13(ptr, scanSource, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc054a410u, 0xac3cu, 0x5353u, 0xb1eee85e78faf3f1uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.scanners.ImageScannerPreviewResult(it) }
            }
        }
    }
    suspend fun scanFilesToFolderAsync(scanSource: Int, storageFolder: windows.storage.StorageFolder?): windows.devices.scanners.ImageScannerScanResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIImageScanner_14(ptr, scanSource, storageFolder?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xbd8bdbd8u, 0x459au, 0x52dcu, 0xb10175b398a61aefuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.devices.scanners.ImageScannerScanResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x53a88f78u, 0x5298u, 0x48a0u, 0x8da38087519665e0uL)
        suspend fun fromIdAsync(deviceId: String): windows.devices.scanners.ImageScanner? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIImageScannerStatics_6(factory("Windows.Devices.Scanners.ImageScanner", guidOf(0xbc57e70eu, 0xd804u, 0x4477u, 0x9fb5b911b5473897uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb35ad6b4u, 0xda0u, 0x5241u, 0x87ffeef3a1883243uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.scanners.ImageScanner(it) }
                }
            }
        }
    
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIImageScannerStatics_7(factory("Windows.Devices.Scanners.ImageScanner", guidOf(0xbc57e70eu, 0xd804u, 0x4477u, 0x9fb5b911b5473897uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

class ImageScannerAutoConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    val defaultFormat: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerFormatConfiguration_6(ptr, out.ptr))
        out.value
    }
    var format: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerFormatConfiguration_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIImageScannerFormatConfiguration_8(ptr, value))
        }
    fun isFormatSupported(value0: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIImageScannerFormatConfiguration_9(ptr, value0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae275d11u, 0xdadfu, 0x4010u, 0xbf10cca5c83dcbb0uL)
    }
}

object ImageScannerAutoCroppingMode {
    const val Disabled: Int = 0
    const val SingleRegion: Int = 1
    const val MultipleRegion: Int = 2
}

object ImageScannerColorMode {
    const val Color: Int = 0
    const val Grayscale: Int = 1
    const val Monochrome: Int = 2
    const val AutoColor: Int = 3
}

private fun abiIImageScannerFeederConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScannerFeederConfiguration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScannerFeederConfiguration_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIImageScannerFeederConfiguration_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScannerFeederConfiguration_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIImageScannerFeederConfiguration_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScannerFeederConfiguration_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIImageScannerFeederConfiguration_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScannerFeederConfiguration_14(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIImageScannerFeederConfiguration_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScannerFeederConfiguration_16(self: COpaquePointer?, a0: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIImageScannerFeederConfiguration_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScannerFeederConfiguration_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScannerFeederConfiguration_19(self: COpaquePointer?, a0: UByte): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIImageScannerFeederConfiguration_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScannerFeederConfiguration_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScannerFeederConfiguration_22(self: COpaquePointer?, a0: UByte): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class ImageScannerFeederConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    val defaultFormat: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerFormatConfiguration_6(ptr, out.ptr))
        out.value
    }
    var format: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerFormatConfiguration_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIImageScannerFormatConfiguration_8(ptr, value))
        }
    fun isFormatSupported(value0: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIImageScannerFormatConfiguration_9(ptr, value0, out.ptr))
        out.value.toInt() != 0
    }
    val minScanArea: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIImageScannerSourceConfiguration_6(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out))
        windows.foundation.Size.read(out)
    }
    val maxScanArea: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIImageScannerSourceConfiguration_7(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out))
        windows.foundation.Size.read(out)
    }
    var selectedScanRegion: windows.foundation.Rect
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIImageScannerSourceConfiguration_8(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out))
        windows.foundation.Rect.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIImageScannerSourceConfiguration_9(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), byValue(s0, 16L)))
        }
    var autoCroppingMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_10(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIImageScannerSourceConfiguration_11(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), value))
        }
    fun isAutoCroppingModeSupported(value0: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIImageScannerSourceConfiguration_12(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), value0, out.ptr))
        out.value.toInt() != 0
    }
    val minResolution: windows.devices.scanners.ImageScannerResolution get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIImageScannerSourceConfiguration_13(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out))
        windows.devices.scanners.ImageScannerResolution.read(out)
    }
    val maxResolution: windows.devices.scanners.ImageScannerResolution get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIImageScannerSourceConfiguration_14(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out))
        windows.devices.scanners.ImageScannerResolution.read(out)
    }
    val opticalResolution: windows.devices.scanners.ImageScannerResolution get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIImageScannerSourceConfiguration_15(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out))
        windows.devices.scanners.ImageScannerResolution.read(out)
    }
    var desiredResolution: windows.devices.scanners.ImageScannerResolution
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIImageScannerSourceConfiguration_16(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out))
        windows.devices.scanners.ImageScannerResolution.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIImageScannerSourceConfiguration_17(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), byValue(s0, 8L)))
        }
    val actualResolution: windows.devices.scanners.ImageScannerResolution get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIImageScannerSourceConfiguration_18(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out))
        windows.devices.scanners.ImageScannerResolution.read(out)
    }
    val defaultColorMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_19(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out.ptr))
        out.value
    }
    var colorMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_20(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIImageScannerSourceConfiguration_21(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), value))
        }
    fun isColorModeSupported(value0: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIImageScannerSourceConfiguration_22(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), value0, out.ptr))
        out.value.toInt() != 0
    }
    val minBrightness: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_23(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out.ptr))
        out.value
    }
    val maxBrightness: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_24(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out.ptr))
        out.value
    }
    val brightnessStep: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_25(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out.ptr))
        out.value
    }
    val defaultBrightness: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_26(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out.ptr))
        out.value
    }
    var brightness: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_27(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIImageScannerSourceConfiguration_28(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), value))
        }
    val minContrast: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_29(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out.ptr))
        out.value
    }
    val maxContrast: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_30(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out.ptr))
        out.value
    }
    val contrastStep: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_31(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out.ptr))
        out.value
    }
    val defaultContrast: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_32(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out.ptr))
        out.value
    }
    var contrast: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_33(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIImageScannerSourceConfiguration_34(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), value))
        }
    val canAutoDetectPageSize: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIImageScannerFeederConfiguration_6(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0x74bdaceeu, 0xfa97u, 0x4c17u, 0x828040e39c6dcc67uL)), out.ptr))
        out.value.toInt() != 0
    }
    var autoDetectPageSize: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIImageScannerFeederConfiguration_7(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0x74bdaceeu, 0xfa97u, 0x4c17u, 0x828040e39c6dcc67uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIImageScannerFeederConfiguration_8(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0x74bdaceeu, 0xfa97u, 0x4c17u, 0x828040e39c6dcc67uL)), (if (value) 1 else 0).toUByte()))
        }
    var pageSize: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerFeederConfiguration_9(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0x74bdaceeu, 0xfa97u, 0x4c17u, 0x828040e39c6dcc67uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIImageScannerFeederConfiguration_10(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0x74bdaceeu, 0xfa97u, 0x4c17u, 0x828040e39c6dcc67uL)), value))
        }
    var pageOrientation: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerFeederConfiguration_11(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0x74bdaceeu, 0xfa97u, 0x4c17u, 0x828040e39c6dcc67uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIImageScannerFeederConfiguration_12(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0x74bdaceeu, 0xfa97u, 0x4c17u, 0x828040e39c6dcc67uL)), value))
        }
    val pageSizeDimensions: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIImageScannerFeederConfiguration_13(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0x74bdaceeu, 0xfa97u, 0x4c17u, 0x828040e39c6dcc67uL)), out))
        windows.foundation.Size.read(out)
    }
    fun isPageSizeSupported(pageSize: Int, pageOrientation: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIImageScannerFeederConfiguration_14(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0x74bdaceeu, 0xfa97u, 0x4c17u, 0x828040e39c6dcc67uL)), pageSize, pageOrientation, out.ptr))
        out.value.toInt() != 0
    }
    var maxNumberOfPages: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIImageScannerFeederConfiguration_15(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0x74bdaceeu, 0xfa97u, 0x4c17u, 0x828040e39c6dcc67uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIImageScannerFeederConfiguration_16(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0x74bdaceeu, 0xfa97u, 0x4c17u, 0x828040e39c6dcc67uL)), value))
        }
    val canScanDuplex: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIImageScannerFeederConfiguration_17(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0x74bdaceeu, 0xfa97u, 0x4c17u, 0x828040e39c6dcc67uL)), out.ptr))
        out.value.toInt() != 0
    }
    var duplex: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIImageScannerFeederConfiguration_18(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0x74bdaceeu, 0xfa97u, 0x4c17u, 0x828040e39c6dcc67uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIImageScannerFeederConfiguration_19(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0x74bdaceeu, 0xfa97u, 0x4c17u, 0x828040e39c6dcc67uL)), (if (value) 1 else 0).toUByte()))
        }
    val canScanAhead: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIImageScannerFeederConfiguration_20(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0x74bdaceeu, 0xfa97u, 0x4c17u, 0x828040e39c6dcc67uL)), out.ptr))
        out.value.toInt() != 0
    }
    var scanAhead: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIImageScannerFeederConfiguration_21(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0x74bdaceeu, 0xfa97u, 0x4c17u, 0x828040e39c6dcc67uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIImageScannerFeederConfiguration_22(query(this@ImageScannerFeederConfiguration.ptr, guidOf(0x74bdaceeu, 0xfa97u, 0x4c17u, 0x828040e39c6dcc67uL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae275d11u, 0xdadfu, 0x4010u, 0xbf10cca5c83dcbb0uL)
    }
}

class ImageScannerFlatbedConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    val defaultFormat: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerFormatConfiguration_6(ptr, out.ptr))
        out.value
    }
    var format: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerFormatConfiguration_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIImageScannerFormatConfiguration_8(ptr, value))
        }
    fun isFormatSupported(value0: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIImageScannerFormatConfiguration_9(ptr, value0, out.ptr))
        out.value.toInt() != 0
    }
    val minScanArea: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIImageScannerSourceConfiguration_6(query(this@ImageScannerFlatbedConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out))
        windows.foundation.Size.read(out)
    }
    val maxScanArea: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIImageScannerSourceConfiguration_7(query(this@ImageScannerFlatbedConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out))
        windows.foundation.Size.read(out)
    }
    var selectedScanRegion: windows.foundation.Rect
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIImageScannerSourceConfiguration_8(query(this@ImageScannerFlatbedConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out))
        windows.foundation.Rect.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIImageScannerSourceConfiguration_9(query(this@ImageScannerFlatbedConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), byValue(s0, 16L)))
        }
    var autoCroppingMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_10(query(this@ImageScannerFlatbedConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIImageScannerSourceConfiguration_11(query(this@ImageScannerFlatbedConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), value))
        }
    fun isAutoCroppingModeSupported(value0: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIImageScannerSourceConfiguration_12(query(this@ImageScannerFlatbedConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), value0, out.ptr))
        out.value.toInt() != 0
    }
    val minResolution: windows.devices.scanners.ImageScannerResolution get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIImageScannerSourceConfiguration_13(query(this@ImageScannerFlatbedConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out))
        windows.devices.scanners.ImageScannerResolution.read(out)
    }
    val maxResolution: windows.devices.scanners.ImageScannerResolution get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIImageScannerSourceConfiguration_14(query(this@ImageScannerFlatbedConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out))
        windows.devices.scanners.ImageScannerResolution.read(out)
    }
    val opticalResolution: windows.devices.scanners.ImageScannerResolution get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIImageScannerSourceConfiguration_15(query(this@ImageScannerFlatbedConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out))
        windows.devices.scanners.ImageScannerResolution.read(out)
    }
    var desiredResolution: windows.devices.scanners.ImageScannerResolution
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIImageScannerSourceConfiguration_16(query(this@ImageScannerFlatbedConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out))
        windows.devices.scanners.ImageScannerResolution.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIImageScannerSourceConfiguration_17(query(this@ImageScannerFlatbedConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), byValue(s0, 8L)))
        }
    val actualResolution: windows.devices.scanners.ImageScannerResolution get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIImageScannerSourceConfiguration_18(query(this@ImageScannerFlatbedConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out))
        windows.devices.scanners.ImageScannerResolution.read(out)
    }
    val defaultColorMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_19(query(this@ImageScannerFlatbedConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out.ptr))
        out.value
    }
    var colorMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_20(query(this@ImageScannerFlatbedConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIImageScannerSourceConfiguration_21(query(this@ImageScannerFlatbedConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), value))
        }
    fun isColorModeSupported(value0: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIImageScannerSourceConfiguration_22(query(this@ImageScannerFlatbedConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), value0, out.ptr))
        out.value.toInt() != 0
    }
    val minBrightness: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_23(query(this@ImageScannerFlatbedConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out.ptr))
        out.value
    }
    val maxBrightness: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_24(query(this@ImageScannerFlatbedConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out.ptr))
        out.value
    }
    val brightnessStep: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_25(query(this@ImageScannerFlatbedConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out.ptr))
        out.value
    }
    val defaultBrightness: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_26(query(this@ImageScannerFlatbedConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out.ptr))
        out.value
    }
    var brightness: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_27(query(this@ImageScannerFlatbedConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIImageScannerSourceConfiguration_28(query(this@ImageScannerFlatbedConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), value))
        }
    val minContrast: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_29(query(this@ImageScannerFlatbedConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out.ptr))
        out.value
    }
    val maxContrast: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_30(query(this@ImageScannerFlatbedConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out.ptr))
        out.value
    }
    val contrastStep: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_31(query(this@ImageScannerFlatbedConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out.ptr))
        out.value
    }
    val defaultContrast: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_32(query(this@ImageScannerFlatbedConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out.ptr))
        out.value
    }
    var contrast: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerSourceConfiguration_33(query(this@ImageScannerFlatbedConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIImageScannerSourceConfiguration_34(query(this@ImageScannerFlatbedConfiguration.ptr, guidOf(0xbfb50055u, 0xb44u, 0x4c82u, 0x9e89205f9c234e59uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae275d11u, 0xdadfu, 0x4010u, 0xbf10cca5c83dcbb0uL)
    }
}

object ImageScannerFormat {
    const val Jpeg: Int = 0
    const val Png: Int = 1
    const val DeviceIndependentBitmap: Int = 2
    const val Tiff: Int = 3
    const val Xps: Int = 4
    const val OpenXps: Int = 5
    const val Pdf: Int = 6
}

private fun abiIImageScannerPreviewResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageScannerPreviewResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ImageScannerPreviewResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val succeeded: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIImageScannerPreviewResult_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val format: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageScannerPreviewResult_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8b7fe8eu, 0x8891u, 0x441du, 0xbe9c176fa109c8bbuL)
    }
}

val IID_IVectorView_StorageFile: CValue<GUID> get() = guidOf(0x80646519u, 0x5e2au, 0x595du, 0xa8cd2a24b4067f1buL)

private fun abiIVectorView_1_6_7750(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_7751(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_StorageFile(ptr: COpaquePointer) : ComVector<windows.storage.StorageFile?>(ptr) {
    override operator fun get(index: UInt): windows.storage.StorageFile? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_7750(ptr, index, out.ptr))
        out.value?.let { windows.storage.StorageFile(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_7751(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80646519u, 0x5e2au, 0x595du, 0xa8cd2a24b4067f1buL)
    }
}

private fun abiIImageScannerScanResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ImageScannerScanResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val scannedFiles: windows.devices.scanners.IVectorView_StorageFile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIImageScannerScanResult_6(ptr, out.ptr))
        out.value?.let { windows.devices.scanners.IVectorView_StorageFile(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc91624cdu, 0x9037u, 0x4e48u, 0x84c1ac0975076bc5uL)
    }
}

object ImageScannerScanSource {
    const val Default: Int = 0
    const val Flatbed: Int = 1
    const val Feeder: Int = 2
    const val AutoConfigured: Int = 3
}

