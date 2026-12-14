@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.graphics.display.core

import kotlinx.cinterop.*
import windows.runtime.*

object HdmiDisplayColorSpace {
    const val RgbLimited: Int = 0
    const val RgbFull: Int = 1
    const val BT2020: Int = 2
    const val BT709: Int = 3
}

data class HdmiDisplayHdr2086Metadata(val redPrimaryX: UShort, val redPrimaryY: UShort, val greenPrimaryX: UShort, val greenPrimaryY: UShort, val bluePrimaryX: UShort, val bluePrimaryY: UShort, val whitePointX: UShort, val whitePointY: UShort, val maxMasteringLuminance: UShort, val minMasteringLuminance: UShort, val maxContentLightLevel: UShort, val maxFrameAverageLightLevel: UShort) {
    fun write(memory: COpaquePointer) {
        fieldAt<UShortVar>(memory, 0L).value = redPrimaryX
        fieldAt<UShortVar>(memory, 2L).value = redPrimaryY
        fieldAt<UShortVar>(memory, 4L).value = greenPrimaryX
        fieldAt<UShortVar>(memory, 6L).value = greenPrimaryY
        fieldAt<UShortVar>(memory, 8L).value = bluePrimaryX
        fieldAt<UShortVar>(memory, 10L).value = bluePrimaryY
        fieldAt<UShortVar>(memory, 12L).value = whitePointX
        fieldAt<UShortVar>(memory, 14L).value = whitePointY
        fieldAt<UShortVar>(memory, 16L).value = maxMasteringLuminance
        fieldAt<UShortVar>(memory, 18L).value = minMasteringLuminance
        fieldAt<UShortVar>(memory, 20L).value = maxContentLightLevel
        fieldAt<UShortVar>(memory, 22L).value = maxFrameAverageLightLevel
    }

    companion object {
        fun read(memory: COpaquePointer): HdmiDisplayHdr2086Metadata = HdmiDisplayHdr2086Metadata(fieldAt<UShortVar>(memory, 0L).value, fieldAt<UShortVar>(memory, 2L).value, fieldAt<UShortVar>(memory, 4L).value, fieldAt<UShortVar>(memory, 6L).value, fieldAt<UShortVar>(memory, 8L).value, fieldAt<UShortVar>(memory, 10L).value, fieldAt<UShortVar>(memory, 12L).value, fieldAt<UShortVar>(memory, 14L).value, fieldAt<UShortVar>(memory, 16L).value, fieldAt<UShortVar>(memory, 18L).value, fieldAt<UShortVar>(memory, 20L).value, fieldAt<UShortVar>(memory, 22L).value)
    }
}

object HdmiDisplayHdrOption {
    const val None: Int = 0
    const val EotfSdr: Int = 1
    const val Eotf2084: Int = 2
    const val DolbyVisionLowLatency: Int = 3
}

val IID_IVectorView_HdmiDisplayMode: CValue<GUID> get() = guidOf(0x7d0e7c64u, 0xdf0eu, 0x539au, 0xab5f3c260026c5ceuL)

private fun abiIVectorView_1_6_10100(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_10101(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_HdmiDisplayMode(ptr: COpaquePointer) : ComVector<windows.graphics.display.core.HdmiDisplayMode?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.display.core.HdmiDisplayMode? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_10100(ptr, index, out.ptr))
        out.value?.let { windows.graphics.display.core.HdmiDisplayMode(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10101(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d0e7c64u, 0xdf0eu, 0x539au, 0xab5f3c260026c5ceuL)
    }
}

private fun abiIHdmiDisplayInformation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHdmiDisplayInformation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHdmiDisplayInformation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIHdmiDisplayInformation_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHdmiDisplayInformation_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIHdmiDisplayInformation_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Long, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiIHdmiDisplayInformationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HdmiDisplayInformation(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getSupportedDisplayModes(): windows.graphics.display.core.IVectorView_HdmiDisplayMode? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHdmiDisplayInformation_6(ptr, out.ptr))
        out.value?.let { windows.graphics.display.core.IVectorView_HdmiDisplayMode(it) }
    }
    fun getCurrentDisplayMode(): windows.graphics.display.core.HdmiDisplayMode? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHdmiDisplayInformation_7(ptr, out.ptr))
        out.value?.let { windows.graphics.display.core.HdmiDisplayMode(it) }
    }
    suspend fun setDefaultDisplayModeAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHdmiDisplayInformation_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun requestSetCurrentDisplayModeAsync(mode: windows.graphics.display.core.HdmiDisplayMode?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHdmiDisplayInformation_9(ptr, mode?.ptr, out.ptr))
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
    suspend fun requestSetCurrentDisplayModeAsync(mode: windows.graphics.display.core.HdmiDisplayMode?, hdrOption: Int): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHdmiDisplayInformation_10(ptr, mode?.ptr, hdrOption, out.ptr))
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
    suspend fun requestSetCurrentDisplayModeAsync(mode: windows.graphics.display.core.HdmiDisplayMode?, hdrOption: Int, hdrMetadata: windows.graphics.display.core.HdmiDisplayHdr2086Metadata): Boolean {
        val operation = memScoped {
            val s2 = allocArray<LongVar>(3)
            hdrMetadata.write(s2)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHdmiDisplayInformation_11(ptr, mode?.ptr, hdrOption, byValue(s2, 24L), out.ptr))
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
    fun onDisplayModesChanged(handler: (windows.graphics.display.core.HdmiDisplayInformation?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xd109932bu, 0x9ce1u, 0x5cddu, 0x94c793c60c833aa3uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.display.core.HdmiDisplayInformation(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x130b3c0au, 0xf565u, 0x476eu, 0xabd5ea05aee74c69uL)
        fun getForCurrentView(): windows.graphics.display.core.HdmiDisplayInformation? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHdmiDisplayInformationStatics_6(factory("Windows.Graphics.Display.Core.HdmiDisplayInformation", guidOf(0x6ce6b260u, 0xf42au, 0x4a15u, 0x914c7b8e2a5a65dfuL)), out.ptr))
            out.value?.let { windows.graphics.display.core.HdmiDisplayInformation(it) }
        }
    
    }
}

private fun abiIHdmiDisplayMode_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHdmiDisplayMode_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHdmiDisplayMode_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHdmiDisplayMode_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHdmiDisplayMode_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHdmiDisplayMode_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHdmiDisplayMode_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHdmiDisplayMode_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHdmiDisplayMode_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHdmiDisplayMode_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHdmiDisplayMode_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHdmiDisplayMode2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HdmiDisplayMode(ptr: COpaquePointer) : Inspectable(ptr) {
    val resolutionWidthInRawPixels: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIHdmiDisplayMode_6(ptr, out.ptr))
        out.value
    }
    val resolutionHeightInRawPixels: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIHdmiDisplayMode_7(ptr, out.ptr))
        out.value
    }
    val refreshRate: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIHdmiDisplayMode_8(ptr, out.ptr))
        out.value
    }
    val stereoEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHdmiDisplayMode_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val bitsPerPixel: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIHdmiDisplayMode_10(ptr, out.ptr))
        out.value
    }
    fun isEqual(mode: windows.graphics.display.core.HdmiDisplayMode?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHdmiDisplayMode_11(ptr, mode?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    val colorSpace: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHdmiDisplayMode_12(ptr, out.ptr))
        out.value
    }
    val pixelEncoding: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHdmiDisplayMode_13(ptr, out.ptr))
        out.value
    }
    val isSdrLuminanceSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHdmiDisplayMode_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isSmpte2084Supported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHdmiDisplayMode_15(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val is2086MetadataSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHdmiDisplayMode_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isDolbyVisionLowLatencySupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHdmiDisplayMode2_6(query(this@HdmiDisplayMode.ptr, guidOf(0x7cd4e9fu, 0x4b3cu, 0x42b8u, 0x84e7895368718af2uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc06d5adu, 0x1b90u, 0x4f51u, 0x9981ef5a1c0ddf66uL)
    }
}

object HdmiDisplayPixelEncoding {
    const val Rgb444: Int = 0
    const val Ycc444: Int = 1
    const val Ycc422: Int = 2
    const val Ycc420: Int = 3
}

