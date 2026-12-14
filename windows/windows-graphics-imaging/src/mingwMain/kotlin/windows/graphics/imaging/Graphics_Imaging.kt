@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.graphics.imaging

import kotlinx.cinterop.*
import windows.runtime.*

object BitmapAlphaMode {
    const val Premultiplied: Int = 0
    const val Straight: Int = 1
    const val Ignore: Int = 2
}

data class BitmapBounds(val x: UInt, val y: UInt, val width: UInt, val height: UInt) {
    fun write(memory: COpaquePointer) {
        fieldAt<UIntVar>(memory, 0L).value = x
        fieldAt<UIntVar>(memory, 4L).value = y
        fieldAt<UIntVar>(memory, 8L).value = width
        fieldAt<UIntVar>(memory, 12L).value = height
    }

    companion object {
        fun read(memory: COpaquePointer): BitmapBounds = BitmapBounds(fieldAt<UIntVar>(memory, 0L).value, fieldAt<UIntVar>(memory, 4L).value, fieldAt<UIntVar>(memory, 8L).value, fieldAt<UIntVar>(memory, 12L).value)
    }
}

private fun abiIBitmapBuffer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapBuffer_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

data class BitmapPlaneDescription(val startIndex: Int, val width: Int, val height: Int, val stride: Int) {
    fun write(memory: COpaquePointer) {
        fieldAt<IntVar>(memory, 0L).value = startIndex
        fieldAt<IntVar>(memory, 4L).value = width
        fieldAt<IntVar>(memory, 8L).value = height
        fieldAt<IntVar>(memory, 12L).value = stride
    }

    companion object {
        fun read(memory: COpaquePointer): BitmapPlaneDescription = BitmapPlaneDescription(fieldAt<IntVar>(memory, 0L).value, fieldAt<IntVar>(memory, 4L).value, fieldAt<IntVar>(memory, 8L).value, fieldAt<IntVar>(memory, 12L).value)
    }
}

private fun abiIMemoryBuffer_6_10259(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_10260(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class BitmapBuffer(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getPlaneCount(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBitmapBuffer_6(ptr, out.ptr))
        out.value
    }
    fun getPlaneDescription(index: Int): windows.graphics.imaging.BitmapPlaneDescription = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIBitmapBuffer_7(ptr, index, out))
        windows.graphics.imaging.BitmapPlaneDescription.read(out)
    }
    fun createReference(): windows.foundation.IMemoryBufferReference? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMemoryBuffer_6_10259(query(this@BitmapBuffer.ptr, guidOf(0xfbc4dd2au, 0x245bu, 0x11e4u, 0xaf98689423260cf8uL)), out.ptr))
        out.value?.let { windows.foundation.IMemoryBufferReference(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_10260(query(this@BitmapBuffer.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa53e04c4u, 0x399cu, 0x438cu, 0xb28fa63a6b83d1a1uL)
    }
}

object BitmapBufferAccessMode {
    const val Read: Int = 0
    const val ReadWrite: Int = 1
    const val Write: Int = 2
}

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_10261(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_10262(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_10261(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10262(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIBitmapCodecInformation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapCodecInformation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapCodecInformation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BitmapCodecInformation(ptr: COpaquePointer) : Inspectable(ptr) {
    val fileExtensions: windows.graphics.imaging.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBitmapCodecInformation_7(ptr, out.ptr))
        out.value?.let { windows.graphics.imaging.IVectorView_String(it) }
    }
    val friendlyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBitmapCodecInformation_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val mimeTypes: windows.graphics.imaging.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBitmapCodecInformation_9(ptr, out.ptr))
        out.value?.let { windows.graphics.imaging.IVectorView_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x400caaf2u, 0xc4b0u, 0x4392u, 0xa3b06f6f9ba95cb4uL)
    }
}

private fun abiIBitmapDecoder_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapDecoder_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapDecoder_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_ImageStream: CValue<GUID> get() = guidOf(0x684165beu, 0x11u, 0x56d6u, 0xbebf430016d51b7auL)

private fun abiIBitmapDecoder_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_BitmapFrame: CValue<GUID> get() = guidOf(0xcb1483d1u, 0x1464u, 0x5bf9u, 0x9346d537735dfbd6uL)

private fun abiIBitmapDecoder_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIBitmapFrame_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapFrame_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapFrame_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapFrame_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapFrame_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapFrame_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapFrame_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapFrame_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapFrame_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapFrame_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_PixelDataProvider: CValue<GUID> get() = guidOf(0x8c2dfeb0u, 0x6c22u, 0x5863u, 0x88d885c1fbc75697uL)

private fun abiIBitmapFrame_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapFrame_17(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: Int, a4: Int, a5: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Int, Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2), a3, a4, address(a5))

val IID_IAsyncOperation_SoftwareBitmap: CValue<GUID> get() = guidOf(0xc4a10980u, 0x714bu, 0x5501u, 0x8da2dbdacce70f73uL)

private fun abiIBitmapFrameWithSoftwareBitmap_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapFrameWithSoftwareBitmap_7(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIBitmapFrameWithSoftwareBitmap_8(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: Int, a4: Int, a5: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2), a3, a4, address(a5))

val IID_IVectorView_BitmapCodecInformation: CValue<GUID> get() = guidOf(0x97dfde96u, 0xff1du, 0x5aa1u, 0x863a90116a31b86buL)

class IVectorView_BitmapCodecInformation(ptr: COpaquePointer) : ComVector<windows.graphics.imaging.BitmapCodecInformation?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.imaging.BitmapCodecInformation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_10261(ptr, index, out.ptr))
        out.value?.let { windows.graphics.imaging.BitmapCodecInformation(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10262(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dfde96u, 0xff1du, 0x5aa1u, 0x863a90116a31b86buL)
    }
}

private fun abiIBitmapDecoderStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_BitmapDecoder: CValue<GUID> get() = guidOf(0xaa94d8e9u, 0xcaefu, 0x53f6u, 0x823d91b6e8340510uL)

private fun abiIBitmapDecoderStatics_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class BitmapDecoder(ptr: COpaquePointer) : Inspectable(ptr) {
    val bitmapContainerProperties: windows.graphics.imaging.BitmapPropertiesView? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBitmapDecoder_6(ptr, out.ptr))
        out.value?.let { windows.graphics.imaging.BitmapPropertiesView(it) }
    }
    val decoderInformation: windows.graphics.imaging.BitmapCodecInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBitmapDecoder_7(ptr, out.ptr))
        out.value?.let { windows.graphics.imaging.BitmapCodecInformation(it) }
    }
    val frameCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBitmapDecoder_8(ptr, out.ptr))
        out.value
    }
    suspend fun getPreviewAsync(): windows.graphics.imaging.ImageStream? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapDecoder_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x29bb8288u, 0x4462u, 0x516eu, 0xa6758c9235c42994uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.graphics.imaging.ImageStream(it) }
            }
        }
    }
    suspend fun getFrameAsync(frameIndex: UInt): windows.graphics.imaging.BitmapFrame? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapDecoder_10(ptr, frameIndex, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x2817455au, 0x983fu, 0x5a06u, 0x9fe4fb9637684320uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.graphics.imaging.BitmapFrame(it) }
            }
        }
    }
    suspend fun getThumbnailAsync(): windows.graphics.imaging.ImageStream? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapFrame_6(query(this@BitmapDecoder.ptr, guidOf(0x72a49a1cu, 0x8081u, 0x438du, 0x91bc94ecfc8185c6uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x29bb8288u, 0x4462u, 0x516eu, 0xa6758c9235c42994uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.graphics.imaging.ImageStream(it) }
            }
        }
    }
    val bitmapProperties: windows.graphics.imaging.BitmapPropertiesView? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBitmapFrame_7(query(this@BitmapDecoder.ptr, guidOf(0x72a49a1cu, 0x8081u, 0x438du, 0x91bc94ecfc8185c6uL)), out.ptr))
        out.value?.let { windows.graphics.imaging.BitmapPropertiesView(it) }
    }
    val bitmapPixelFormat: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBitmapFrame_8(query(this@BitmapDecoder.ptr, guidOf(0x72a49a1cu, 0x8081u, 0x438du, 0x91bc94ecfc8185c6uL)), out.ptr))
        out.value
    }
    val bitmapAlphaMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBitmapFrame_9(query(this@BitmapDecoder.ptr, guidOf(0x72a49a1cu, 0x8081u, 0x438du, 0x91bc94ecfc8185c6uL)), out.ptr))
        out.value
    }
    val dpiX: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIBitmapFrame_10(query(this@BitmapDecoder.ptr, guidOf(0x72a49a1cu, 0x8081u, 0x438du, 0x91bc94ecfc8185c6uL)), out.ptr))
        out.value
    }
    val dpiY: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIBitmapFrame_11(query(this@BitmapDecoder.ptr, guidOf(0x72a49a1cu, 0x8081u, 0x438du, 0x91bc94ecfc8185c6uL)), out.ptr))
        out.value
    }
    val pixelWidth: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBitmapFrame_12(query(this@BitmapDecoder.ptr, guidOf(0x72a49a1cu, 0x8081u, 0x438du, 0x91bc94ecfc8185c6uL)), out.ptr))
        out.value
    }
    val pixelHeight: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBitmapFrame_13(query(this@BitmapDecoder.ptr, guidOf(0x72a49a1cu, 0x8081u, 0x438du, 0x91bc94ecfc8185c6uL)), out.ptr))
        out.value
    }
    val orientedPixelWidth: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBitmapFrame_14(query(this@BitmapDecoder.ptr, guidOf(0x72a49a1cu, 0x8081u, 0x438du, 0x91bc94ecfc8185c6uL)), out.ptr))
        out.value
    }
    val orientedPixelHeight: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBitmapFrame_15(query(this@BitmapDecoder.ptr, guidOf(0x72a49a1cu, 0x8081u, 0x438du, 0x91bc94ecfc8185c6uL)), out.ptr))
        out.value
    }
    suspend fun getPixelDataAsync(): windows.graphics.imaging.PixelDataProvider? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapFrame_16(query(this@BitmapDecoder.ptr, guidOf(0x72a49a1cu, 0x8081u, 0x438du, 0x91bc94ecfc8185c6uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x37bdf4beu, 0x2f39u, 0x592cu, 0xa4f7d16a09d2b2dbuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.graphics.imaging.PixelDataProvider(it) }
            }
        }
    }
    suspend fun getPixelDataAsync(pixelFormat: Int, alphaMode: Int, transform: windows.graphics.imaging.BitmapTransform?, exifOrientationMode: Int, colorManagementMode: Int): windows.graphics.imaging.PixelDataProvider? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapFrame_17(query(this@BitmapDecoder.ptr, guidOf(0x72a49a1cu, 0x8081u, 0x438du, 0x91bc94ecfc8185c6uL)), pixelFormat, alphaMode, transform?.ptr, exifOrientationMode, colorManagementMode, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x37bdf4beu, 0x2f39u, 0x592cu, 0xa4f7d16a09d2b2dbuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.graphics.imaging.PixelDataProvider(it) }
            }
        }
    }
    suspend fun getSoftwareBitmapAsync(): windows.graphics.imaging.SoftwareBitmap? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapFrameWithSoftwareBitmap_6(query(this@BitmapDecoder.ptr, guidOf(0xfe287c9au, 0x420cu, 0x4963u, 0x87ad691436e08383uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb699b653u, 0x33edu, 0x5e2du, 0xa75f02bf90e32619uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.graphics.imaging.SoftwareBitmap(it) }
            }
        }
    }
    suspend fun getSoftwareBitmapAsync(pixelFormat: Int, alphaMode: Int): windows.graphics.imaging.SoftwareBitmap? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapFrameWithSoftwareBitmap_7(query(this@BitmapDecoder.ptr, guidOf(0xfe287c9au, 0x420cu, 0x4963u, 0x87ad691436e08383uL)), pixelFormat, alphaMode, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb699b653u, 0x33edu, 0x5e2du, 0xa75f02bf90e32619uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.graphics.imaging.SoftwareBitmap(it) }
            }
        }
    }
    suspend fun getSoftwareBitmapAsync(pixelFormat: Int, alphaMode: Int, transform: windows.graphics.imaging.BitmapTransform?, exifOrientationMode: Int, colorManagementMode: Int): windows.graphics.imaging.SoftwareBitmap? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapFrameWithSoftwareBitmap_8(query(this@BitmapDecoder.ptr, guidOf(0xfe287c9au, 0x420cu, 0x4963u, 0x87ad691436e08383uL)), pixelFormat, alphaMode, transform?.ptr, exifOrientationMode, colorManagementMode, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb699b653u, 0x33edu, 0x5e2du, 0xa75f02bf90e32619uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.graphics.imaging.SoftwareBitmap(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xacef22bau, 0x1d74u, 0x4c91u, 0x9dfc9620745233e6uL)
        fun getDecoderInformationEnumerator(): windows.graphics.imaging.IVectorView_BitmapCodecInformation? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapDecoderStatics_13(factory("Windows.Graphics.Imaging.BitmapDecoder", guidOf(0x438ccb26u, 0xbcefu, 0x4e95u, 0xbad623a822e58d01uL)), out.ptr))
            out.value?.let { windows.graphics.imaging.IVectorView_BitmapCodecInformation(it) }
        }
    
        suspend fun createAsync(stream: Inspectable?): windows.graphics.imaging.BitmapDecoder? {
            val operation = memScoped {
                val q0 = stream?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIBitmapDecoderStatics_14(factory("Windows.Graphics.Imaging.BitmapDecoder", guidOf(0x438ccb26u, 0xbcefu, 0x4e95u, 0xbad623a822e58d01uL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xbb6514f2u, 0x3cfbu, 0x566fu, 0x82bc60aabd302d53uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.graphics.imaging.BitmapDecoder(it) }
                }
            }
        }
    
    }
}

private fun abiIBitmapEncoder_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapEncoder_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapEncoder_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapEncoder_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapEncoder_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBitmapEncoder_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapEncoder_12(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBitmapEncoder_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapEncoder_14(self: COpaquePointer?, a0: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBitmapEncoder_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapEncoder_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_IKeyValuePair_String_BitmapTypedValue: CValue<GUID> get() = guidOf(0x5f9430cu, 0x2f22u, 0x5638u, 0xaa898c9abcd54ff9uL)

val IID_IIterator_IKeyValuePair_String_BitmapTypedValue: CValue<GUID> get() = guidOf(0x2ad3fb0cu, 0x656u, 0x5302u, 0xb5043153be845161uL)

val IID_IKeyValuePair_String_BitmapTypedValue: CValue<GUID> get() = guidOf(0x93621bf0u, 0xdae9u, 0x5f00u, 0x94ac795aa943dca6uL)

private fun abiIKeyValuePair_2_6_10299(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyValuePair_2_7_10300(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IKeyValuePair_String_BitmapTypedValue(ptr: COpaquePointer) : Inspectable(ptr) {
    val key: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_6_10299(ptr, out.ptr))
        takeHstring(out.value)
    }
    val value: windows.graphics.imaging.BitmapTypedValue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_7_10300(ptr, out.ptr))
        out.value?.let { windows.graphics.imaging.BitmapTypedValue(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x93621bf0u, 0xdae9u, 0x5f00u, 0x94ac795aa943dca6uL)
    }
}

private fun abiIIterator_1_6_10301(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_10302(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_10303(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_IKeyValuePair_String_BitmapTypedValue(ptr: COpaquePointer) : ComIterator<windows.graphics.imaging.IKeyValuePair_String_BitmapTypedValue?>(ptr) {
    override val current: windows.graphics.imaging.IKeyValuePair_String_BitmapTypedValue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_10301(ptr, out.ptr))
        out.value?.let { windows.graphics.imaging.IKeyValuePair_String_BitmapTypedValue(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_10302(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_10303(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2ad3fb0cu, 0x656u, 0x5302u, 0xb5043153be845161uL)
    }
}

private fun abiIIterable_1_6_10304(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_IKeyValuePair_String_BitmapTypedValue(ptr: COpaquePointer) : ComIterable<windows.graphics.imaging.IKeyValuePair_String_BitmapTypedValue?>(ptr) {
    override fun first(): windows.graphics.imaging.IIterator_IKeyValuePair_String_BitmapTypedValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_10304(ptr, out.ptr))
        out.value?.let { windows.graphics.imaging.IIterator_IKeyValuePair_String_BitmapTypedValue(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f9430cu, 0x2f22u, 0x5638u, 0xaa898c9abcd54ff9uL)
    }
}

private fun abiIBitmapEncoder_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBitmapEncoder_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapEncoderWithSoftwareBitmap_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapEncoderStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_BitmapEncoder: CValue<GUID> get() = guidOf(0x151bd1c5u, 0x4675u, 0x5af5u, 0xa289001edc66b86auL)

private fun abiIBitmapEncoderStatics_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIBitmapEncoderStatics_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class BitmapEncoder(ptr: COpaquePointer) : Inspectable(ptr) {
    val encoderInformation: windows.graphics.imaging.BitmapCodecInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBitmapEncoder_6(ptr, out.ptr))
        out.value?.let { windows.graphics.imaging.BitmapCodecInformation(it) }
    }
    val bitmapProperties: windows.graphics.imaging.BitmapProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBitmapEncoder_7(ptr, out.ptr))
        out.value?.let { windows.graphics.imaging.BitmapProperties(it) }
    }
    val bitmapContainerProperties: windows.graphics.imaging.BitmapProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBitmapEncoder_8(ptr, out.ptr))
        out.value?.let { windows.graphics.imaging.BitmapProperties(it) }
    }
    var isThumbnailGenerated: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBitmapEncoder_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIBitmapEncoder_10(ptr, (if (value) 1 else 0).toUByte()))
        }
    var generatedThumbnailWidth: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBitmapEncoder_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBitmapEncoder_12(ptr, value))
        }
    var generatedThumbnailHeight: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBitmapEncoder_13(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBitmapEncoder_14(ptr, value))
        }
    val bitmapTransform: windows.graphics.imaging.BitmapTransform? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBitmapEncoder_15(ptr, out.ptr))
        out.value?.let { windows.graphics.imaging.BitmapTransform(it) }
    }
    suspend fun goToNextFrameAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapEncoder_17(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun goToNextFrameAsync(encodingOptions: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = encodingOptions?.let { query(it.ptr, guidOf(0x5f9430cu, 0x2f22u, 0x5638u, 0xaa898c9abcd54ff9uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapEncoder_18(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun flushAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapEncoder_19(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun setSoftwareBitmap(bitmap: windows.graphics.imaging.SoftwareBitmap?): Unit = memScoped {
        checkHresult(abiIBitmapEncoderWithSoftwareBitmap_6(query(this@BitmapEncoder.ptr, guidOf(0x686cd241u, 0x4330u, 0x4c77u, 0xace40334968b1768uL)), bitmap?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2bc468e3u, 0xe1f8u, 0x4b54u, 0x95e832919551ce62uL)
        fun getEncoderInformationEnumerator(): windows.graphics.imaging.IVectorView_BitmapCodecInformation? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapEncoderStatics_12(factory("Windows.Graphics.Imaging.BitmapEncoder", guidOf(0xa74356a7u, 0xa4e4u, 0x4eb9u, 0x8e40564de7e1ccb2uL)), out.ptr))
            out.value?.let { windows.graphics.imaging.IVectorView_BitmapCodecInformation(it) }
        }
    
        suspend fun createForTranscodingAsync(stream: Inspectable?, bitmapDecoder: windows.graphics.imaging.BitmapDecoder?): windows.graphics.imaging.BitmapEncoder? {
            val operation = memScoped {
                val q0 = stream?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIBitmapEncoderStatics_15(factory("Windows.Graphics.Imaging.BitmapEncoder", guidOf(0xa74356a7u, 0xa4e4u, 0x4eb9u, 0x8e40564de7e1ccb2uL)), q0, bitmapDecoder?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x5df1afc5u, 0x478du, 0x55ddu, 0xb317024274062a0duL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.graphics.imaging.BitmapEncoder(it) }
                }
            }
        }
    
        suspend fun createForInPlacePropertyEncodingAsync(bitmapDecoder: windows.graphics.imaging.BitmapDecoder?): windows.graphics.imaging.BitmapEncoder? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIBitmapEncoderStatics_16(factory("Windows.Graphics.Imaging.BitmapEncoder", guidOf(0xa74356a7u, 0xa4e4u, 0x4eb9u, 0x8e40564de7e1ccb2uL)), bitmapDecoder?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x5df1afc5u, 0x478du, 0x55ddu, 0xb317024274062a0duL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.graphics.imaging.BitmapEncoder(it) }
                }
            }
        }
    
    }
}

object BitmapFlip {
    const val None: Int = 0
    const val Horizontal: Int = 1
    const val Vertical: Int = 2
}

class BitmapFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getThumbnailAsync(): windows.graphics.imaging.ImageStream? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapFrame_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x29bb8288u, 0x4462u, 0x516eu, 0xa6758c9235c42994uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.graphics.imaging.ImageStream(it) }
            }
        }
    }
    val bitmapProperties: windows.graphics.imaging.BitmapPropertiesView? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBitmapFrame_7(ptr, out.ptr))
        out.value?.let { windows.graphics.imaging.BitmapPropertiesView(it) }
    }
    val bitmapPixelFormat: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBitmapFrame_8(ptr, out.ptr))
        out.value
    }
    val bitmapAlphaMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBitmapFrame_9(ptr, out.ptr))
        out.value
    }
    val dpiX: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIBitmapFrame_10(ptr, out.ptr))
        out.value
    }
    val dpiY: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIBitmapFrame_11(ptr, out.ptr))
        out.value
    }
    val pixelWidth: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBitmapFrame_12(ptr, out.ptr))
        out.value
    }
    val pixelHeight: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBitmapFrame_13(ptr, out.ptr))
        out.value
    }
    val orientedPixelWidth: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBitmapFrame_14(ptr, out.ptr))
        out.value
    }
    val orientedPixelHeight: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBitmapFrame_15(ptr, out.ptr))
        out.value
    }
    suspend fun getPixelDataAsync(): windows.graphics.imaging.PixelDataProvider? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapFrame_16(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x37bdf4beu, 0x2f39u, 0x592cu, 0xa4f7d16a09d2b2dbuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.graphics.imaging.PixelDataProvider(it) }
            }
        }
    }
    suspend fun getPixelDataAsync(pixelFormat: Int, alphaMode: Int, transform: windows.graphics.imaging.BitmapTransform?, exifOrientationMode: Int, colorManagementMode: Int): windows.graphics.imaging.PixelDataProvider? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapFrame_17(ptr, pixelFormat, alphaMode, transform?.ptr, exifOrientationMode, colorManagementMode, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x37bdf4beu, 0x2f39u, 0x592cu, 0xa4f7d16a09d2b2dbuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.graphics.imaging.PixelDataProvider(it) }
            }
        }
    }
    suspend fun getSoftwareBitmapAsync(): windows.graphics.imaging.SoftwareBitmap? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapFrameWithSoftwareBitmap_6(query(this@BitmapFrame.ptr, guidOf(0xfe287c9au, 0x420cu, 0x4963u, 0x87ad691436e08383uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb699b653u, 0x33edu, 0x5e2du, 0xa75f02bf90e32619uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.graphics.imaging.SoftwareBitmap(it) }
            }
        }
    }
    suspend fun getSoftwareBitmapAsync(pixelFormat: Int, alphaMode: Int): windows.graphics.imaging.SoftwareBitmap? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapFrameWithSoftwareBitmap_7(query(this@BitmapFrame.ptr, guidOf(0xfe287c9au, 0x420cu, 0x4963u, 0x87ad691436e08383uL)), pixelFormat, alphaMode, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb699b653u, 0x33edu, 0x5e2du, 0xa75f02bf90e32619uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.graphics.imaging.SoftwareBitmap(it) }
            }
        }
    }
    suspend fun getSoftwareBitmapAsync(pixelFormat: Int, alphaMode: Int, transform: windows.graphics.imaging.BitmapTransform?, exifOrientationMode: Int, colorManagementMode: Int): windows.graphics.imaging.SoftwareBitmap? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapFrameWithSoftwareBitmap_8(query(this@BitmapFrame.ptr, guidOf(0xfe287c9au, 0x420cu, 0x4963u, 0x87ad691436e08383uL)), pixelFormat, alphaMode, transform?.ptr, exifOrientationMode, colorManagementMode, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb699b653u, 0x33edu, 0x5e2du, 0xa75f02bf90e32619uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.graphics.imaging.SoftwareBitmap(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72a49a1cu, 0x8081u, 0x438du, 0x91bc94ecfc8185c6uL)
    }
}

object BitmapInterpolationMode {
    const val NearestNeighbor: Int = 0
    const val Linear: Int = 1
    const val Cubic: Int = 2
    const val Fant: Int = 3
}

object BitmapPixelFormat {
    const val Unknown: Int = 0
    const val Rgba16: Int = 12
    const val Rgba8: Int = 30
    const val Gray16: Int = 57
    const val Gray8: Int = 62
    const val Bgra8: Int = 87
    const val Nv12: Int = 103
    const val P010: Int = 104
    const val Yuy2: Int = 107
}

private fun abiIBitmapProperties_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_10301(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_10302(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_10303(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.graphics.imaging.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_10304(ptr, out.ptr))
        out.value?.let { windows.graphics.imaging.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

val IID_IAsyncOperation_BitmapPropertySet: CValue<GUID> get() = guidOf(0x464ac000u, 0xb1f1u, 0x5246u, 0x8268912a2593d889uL)

private fun abiIBitmapPropertiesView_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class BitmapProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun setPropertiesAsync(propertiesToSet: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = propertiesToSet?.let { query(it.ptr, guidOf(0x5f9430cu, 0x2f22u, 0x5638u, 0xaa898c9abcd54ff9uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapProperties_6(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun getPropertiesAsync(propertiesToRetrieve: Inspectable?): windows.graphics.imaging.BitmapPropertySet? {
        val operation = memScoped {
            val q0 = propertiesToRetrieve?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapPropertiesView_6(query(this@BitmapProperties.ptr, guidOf(0x7e0fe87au, 0x3a70u, 0x48f8u, 0x9c55196cf5a545f5uL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa8325bd7u, 0xa3beu, 0x5881u, 0x9fa704ceefb9dc2fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.graphics.imaging.BitmapPropertySet(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea9f4f1bu, 0xb505u, 0x4450u, 0xa4d1e8ca94529d8duL)
    }
}

class BitmapPropertiesView(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getPropertiesAsync(propertiesToRetrieve: Inspectable?): windows.graphics.imaging.BitmapPropertySet? {
        val operation = memScoped {
            val q0 = propertiesToRetrieve?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapPropertiesView_6(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa8325bd7u, 0xa3beu, 0x5881u, 0x9fa704ceefb9dc2fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.graphics.imaging.BitmapPropertySet(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e0fe87au, 0x3a70u, 0x48f8u, 0x9c55196cf5a545f5uL)
    }
}

private fun abiIMap_2_6_10313(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_7_10314(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8_10315(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IMapView_String_BitmapTypedValue: CValue<GUID> get() = guidOf(0x9cda5a9au, 0x8924u, 0x5b3bu, 0x8b19894d8da99ddeuL)

private fun abiIMapView_2_6_10316(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_10317(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_10318(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_BitmapTypedValue(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.graphics.imaging.BitmapTypedValue? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_10316(ptr, h0, out.ptr))
        out.value?.let { windows.graphics.imaging.BitmapTypedValue(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_10317(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_10318(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9cda5a9au, 0x8924u, 0x5b3bu, 0x8b19894d8da99ddeuL)
    }
}

private fun abiIMap_2_9_10319(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10_10320(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMap_2_11_10321(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_10322(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class BitmapPropertySet(ptr: COpaquePointer) : ComIterable<windows.graphics.imaging.IKeyValuePair_String_BitmapTypedValue?>(ptr) {
    constructor() : this(activate("Windows.Graphics.Imaging.BitmapPropertySet"))
    fun lookup(key: String): windows.graphics.imaging.BitmapTypedValue? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_10313(ptr, h0, out.ptr))
        out.value?.let { windows.graphics.imaging.BitmapTypedValue(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_10314(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_10315(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.graphics.imaging.IMapView_String_BitmapTypedValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_10319(ptr, out.ptr))
        out.value?.let { windows.graphics.imaging.IMapView_String_BitmapTypedValue(it) }
    }
    fun insert(key: String, value0: windows.graphics.imaging.BitmapTypedValue?): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_10320(ptr, h0, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_10321(ptr, h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_10322(ptr))
        Unit
    }
    override fun first(): windows.graphics.imaging.IIterator_IKeyValuePair_String_BitmapTypedValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_10304(query(this@BitmapPropertySet.ptr, guidOf(0x5f9430cu, 0x2f22u, 0x5638u, 0xaa898c9abcd54ff9uL)), out.ptr))
        out.value?.let { windows.graphics.imaging.IIterator_IKeyValuePair_String_BitmapTypedValue(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c70ef8du, 0x5d4cu, 0x5185u, 0x8db7fed87728165duL)
    }
}

object BitmapRotation {
    const val None: Int = 0
    const val Clockwise90Degrees: Int = 1
    const val Clockwise180Degrees: Int = 2
    const val Clockwise270Degrees: Int = 3
}

data class BitmapSize(val width: UInt, val height: UInt) {
    fun write(memory: COpaquePointer) {
        fieldAt<UIntVar>(memory, 0L).value = width
        fieldAt<UIntVar>(memory, 4L).value = height
    }

    companion object {
        fun read(memory: COpaquePointer): BitmapSize = BitmapSize(fieldAt<UIntVar>(memory, 0L).value, fieldAt<UIntVar>(memory, 4L).value)
    }
}

private fun abiIBitmapTransform_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapTransform_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBitmapTransform_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapTransform_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBitmapTransform_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapTransform_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIBitmapTransform_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapTransform_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIBitmapTransform_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapTransform_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIBitmapTransform_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapTransform_17(self: COpaquePointer?, a0: Long): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class BitmapTransform(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Graphics.Imaging.BitmapTransform"))
    var scaledWidth: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBitmapTransform_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBitmapTransform_7(ptr, value))
        }
    var scaledHeight: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBitmapTransform_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBitmapTransform_9(ptr, value))
        }
    var interpolationMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBitmapTransform_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBitmapTransform_11(ptr, value))
        }
    var flip: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBitmapTransform_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBitmapTransform_13(ptr, value))
        }
    var rotation: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBitmapTransform_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBitmapTransform_15(ptr, value))
        }
    var bounds: windows.graphics.imaging.BitmapBounds
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIBitmapTransform_16(ptr, out))
        windows.graphics.imaging.BitmapBounds.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIBitmapTransform_17(ptr, byValue(s0, 16L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae755344u, 0xe268u, 0x4d35u, 0xadcfe995d31a8d34uL)
    }
}

private fun abiIBitmapTypedValue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapTypedValue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapTypedValueFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

class BitmapTypedValue(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(value0: Inspectable?, type: Int) : this(newBitmapTypedValue0(value0, type))
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBitmapTypedValue_6(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBitmapTypedValue_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd8044a9u, 0x2443u, 0x4000u, 0xb0cd79316c56f589uL)
    }
}

private fun newBitmapTypedValue0(value0: Inspectable?, type: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIBitmapTypedValueFactory_6(factory("Windows.Graphics.Imaging.BitmapTypedValue", guidOf(0x92dbb599u, 0xce13u, 0x46bbu, 0x9545cb3a3f63eb8buL)), value0?.ptr, type, out.ptr))
    out.value!!
}

object ColorManagementMode {
    const val DoNotColorManage: Int = 0
    const val ColorManageToSRgb: Int = 1
}

object ExifOrientationMode {
    const val IgnoreExifOrientation: Int = 0
    const val RespectExifOrientation: Int = 1
}

class IBitmapFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getThumbnailAsync(): windows.graphics.imaging.ImageStream? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapFrame_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x29bb8288u, 0x4462u, 0x516eu, 0xa6758c9235c42994uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.graphics.imaging.ImageStream(it) }
            }
        }
    }
    val bitmapProperties: windows.graphics.imaging.BitmapPropertiesView? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBitmapFrame_7(ptr, out.ptr))
        out.value?.let { windows.graphics.imaging.BitmapPropertiesView(it) }
    }
    val bitmapPixelFormat: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBitmapFrame_8(ptr, out.ptr))
        out.value
    }
    val bitmapAlphaMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBitmapFrame_9(ptr, out.ptr))
        out.value
    }
    val dpiX: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIBitmapFrame_10(ptr, out.ptr))
        out.value
    }
    val dpiY: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIBitmapFrame_11(ptr, out.ptr))
        out.value
    }
    val pixelWidth: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBitmapFrame_12(ptr, out.ptr))
        out.value
    }
    val pixelHeight: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBitmapFrame_13(ptr, out.ptr))
        out.value
    }
    val orientedPixelWidth: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBitmapFrame_14(ptr, out.ptr))
        out.value
    }
    val orientedPixelHeight: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBitmapFrame_15(ptr, out.ptr))
        out.value
    }
    suspend fun getPixelDataAsync(): windows.graphics.imaging.PixelDataProvider? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapFrame_16(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x37bdf4beu, 0x2f39u, 0x592cu, 0xa4f7d16a09d2b2dbuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.graphics.imaging.PixelDataProvider(it) }
            }
        }
    }
    suspend fun getPixelDataAsync(pixelFormat: Int, alphaMode: Int, transform: windows.graphics.imaging.BitmapTransform?, exifOrientationMode: Int, colorManagementMode: Int): windows.graphics.imaging.PixelDataProvider? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapFrame_17(ptr, pixelFormat, alphaMode, transform?.ptr, exifOrientationMode, colorManagementMode, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x37bdf4beu, 0x2f39u, 0x592cu, 0xa4f7d16a09d2b2dbuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.graphics.imaging.PixelDataProvider(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72a49a1cu, 0x8081u, 0x438du, 0x91bc94ecfc8185c6uL)
    }
}

class IBitmapFrameWithSoftwareBitmap(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getSoftwareBitmapAsync(): windows.graphics.imaging.SoftwareBitmap? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapFrameWithSoftwareBitmap_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb699b653u, 0x33edu, 0x5e2du, 0xa75f02bf90e32619uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.graphics.imaging.SoftwareBitmap(it) }
            }
        }
    }
    suspend fun getSoftwareBitmapAsync(pixelFormat: Int, alphaMode: Int): windows.graphics.imaging.SoftwareBitmap? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapFrameWithSoftwareBitmap_7(ptr, pixelFormat, alphaMode, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb699b653u, 0x33edu, 0x5e2du, 0xa75f02bf90e32619uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.graphics.imaging.SoftwareBitmap(it) }
            }
        }
    }
    suspend fun getSoftwareBitmapAsync(pixelFormat: Int, alphaMode: Int, transform: windows.graphics.imaging.BitmapTransform?, exifOrientationMode: Int, colorManagementMode: Int): windows.graphics.imaging.SoftwareBitmap? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapFrameWithSoftwareBitmap_8(ptr, pixelFormat, alphaMode, transform?.ptr, exifOrientationMode, colorManagementMode, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb699b653u, 0x33edu, 0x5e2du, 0xa75f02bf90e32619uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.graphics.imaging.SoftwareBitmap(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfe287c9au, 0x420cu, 0x4963u, 0x87ad691436e08383uL)
    }
}

class IBitmapPropertiesView(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getPropertiesAsync(propertiesToRetrieve: Inspectable?): windows.graphics.imaging.BitmapPropertySet? {
        val operation = memScoped {
            val q0 = propertiesToRetrieve?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapPropertiesView_6(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa8325bd7u, 0xa3beu, 0x5881u, 0x9fa704ceefb9dc2fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.graphics.imaging.BitmapPropertySet(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e0fe87au, 0x3a70u, 0x48f8u, 0x9c55196cf5a545f5uL)
    }
}

private fun abiIContentTypeProvider_6_10338(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRandomAccessStream_6_10339(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRandomAccessStream_7_10340(self: COpaquePointer?, a0: ULong): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIRandomAccessStream_8_10341(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIRandomAccessStream_9_10342(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIRandomAccessStream_10_10343(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRandomAccessStream_11_10344(self: COpaquePointer?, a0: ULong): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIRandomAccessStream_12_10345(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRandomAccessStream_13_10346(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRandomAccessStream_14_10347(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperationWithProgress_UInt32_UInt32: CValue<GUID> get() = guidOf(0xeccb574au, 0xc684u, 0x5572u, 0xa6796b0842cfb57fuL)

private fun abiIOutputStream_6_10348(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIOutputStream_7_10349(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperationWithProgress_IBuffer_UInt32: CValue<GUID> get() = guidOf(0xd26b2819u, 0x897fu, 0x5c7du, 0x84d656d796561431uL)

private fun abiIInputStream_6_10350(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

class ImageStream(ptr: COpaquePointer) : Inspectable(ptr) {
    val contentType: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContentTypeProvider_6_10338(query(this@ImageStream.ptr, guidOf(0x97d098a5u, 0x3b99u, 0x4de9u, 0x88a5e11d2f50c795uL)), out.ptr))
        takeHstring(out.value)
    }
    var size: ULong
        get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIRandomAccessStream_6_10339(query(this@ImageStream.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRandomAccessStream_7_10340(query(this@ImageStream.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), value))
        }
    fun getInputStreamAt(position: ULong): windows.storage.streams.IInputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRandomAccessStream_8_10341(query(this@ImageStream.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), position, out.ptr))
        out.value?.let { windows.storage.streams.IInputStream(it) }
    }
    fun getOutputStreamAt(position: ULong): windows.storage.streams.IOutputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRandomAccessStream_9_10342(query(this@ImageStream.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), position, out.ptr))
        out.value?.let { windows.storage.streams.IOutputStream(it) }
    }
    val position: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIRandomAccessStream_10_10343(query(this@ImageStream.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
        out.value
    }
    fun seek(position: ULong): Unit = memScoped {
        checkHresult(abiIRandomAccessStream_11_10344(query(this@ImageStream.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), position))
        Unit
    }
    fun cloneStream(): windows.storage.streams.IRandomAccessStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRandomAccessStream_12_10345(query(this@ImageStream.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
    }
    val canRead: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRandomAccessStream_13_10346(query(this@ImageStream.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
        out.value.toInt() != 0
    }
    val canWrite: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRandomAccessStream_14_10347(query(this@ImageStream.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
        out.value.toInt() != 0
    }
    suspend fun writeAsync(buffer: Inspectable?): UInt {
        val operation = memScoped {
            val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOutputStream_6_10348(query(this@ImageStream.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x1e466dc5u, 0x840fu, 0x54f9u, 0xb8775e3a9f4b6c74uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun flushAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOutputStream_7_10349(query(this@ImageStream.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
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
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_10260(query(this@ImageStream.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    suspend fun readAsync(buffer: Inspectable?, count: UInt, options: UInt): windows.storage.streams.IBuffer? {
        val operation = memScoped {
            val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInputStream_6_10350(query(this@ImageStream.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), q0, count, options, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6386a7au, 0xe009u, 0x5b0bu, 0xab68a8e48b516647uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.storage.streams.IBuffer(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcc254827u, 0x4b3du, 0x438fu, 0x923210c76bc7e038uL)
    }
}

object JpegSubsamplingMode {
    const val Default: Int = 0
    const val Y4Cb2Cr0: Int = 1
    const val Y4Cb2Cr2: Int = 2
    const val Y4Cb4Cr4: Int = 3
}

class PixelDataProvider(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdd831f25u, 0x185cu, 0x4595u, 0x9fb9ccbe6ec18a6fuL)
    }
}

object PngFilterMode {
    const val Automatic: Int = 0
    const val None: Int = 1
    const val Sub: Int = 2
    const val Up: Int = 3
    const val Average: Int = 4
    const val Paeth: Int = 5
    const val Adaptive: Int = 6
}

private fun abiISoftwareBitmap_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISoftwareBitmap_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISoftwareBitmap_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISoftwareBitmap_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISoftwareBitmap_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISoftwareBitmap_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISoftwareBitmap_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiISoftwareBitmap_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISoftwareBitmap_13(self: COpaquePointer?, a0: Double): Int = method(self, 13).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiISoftwareBitmap_15(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISoftwareBitmap_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISoftwareBitmap_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISoftwareBitmap_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISoftwareBitmap_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISoftwareBitmapFactory_6(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiISoftwareBitmapFactory_7(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, address(a4))

private fun abiISoftwareBitmapStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISoftwareBitmapStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiISoftwareBitmapStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiISoftwareBitmapStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: Int, a4: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, address(a4))

private fun abiISoftwareBitmapStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: Int, a4: Int, a5: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, a4, address(a5))

private fun abiISoftwareBitmapStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISoftwareBitmapStatics_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

class SoftwareBitmap(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(format: Int, width: Int, height: Int) : this(newSoftwareBitmap0(format, width, height))
    constructor(format: Int, width: Int, height: Int, alpha: Int) : this(newSoftwareBitmap1(format, width, height, alpha))
    val bitmapPixelFormat: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISoftwareBitmap_6(ptr, out.ptr))
        out.value
    }
    val bitmapAlphaMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISoftwareBitmap_7(ptr, out.ptr))
        out.value
    }
    val pixelWidth: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISoftwareBitmap_8(ptr, out.ptr))
        out.value
    }
    val pixelHeight: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISoftwareBitmap_9(ptr, out.ptr))
        out.value
    }
    val isReadOnly: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISoftwareBitmap_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var dpiX: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISoftwareBitmap_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISoftwareBitmap_11(ptr, value))
        }
    var dpiY: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISoftwareBitmap_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISoftwareBitmap_13(ptr, value))
        }
    fun lockBuffer(mode: Int): windows.graphics.imaging.BitmapBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISoftwareBitmap_15(ptr, mode, out.ptr))
        out.value?.let { windows.graphics.imaging.BitmapBuffer(it) }
    }
    fun copyTo(bitmap: windows.graphics.imaging.SoftwareBitmap?): Unit = memScoped {
        checkHresult(abiISoftwareBitmap_16(ptr, bitmap?.ptr))
        Unit
    }
    fun copyFromBuffer(buffer: Inspectable?): Unit = memScoped {
        val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiISoftwareBitmap_17(ptr, q0))
        Unit
    }
    fun copyToBuffer(buffer: Inspectable?): Unit = memScoped {
        val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiISoftwareBitmap_18(ptr, q0))
        Unit
    }
    fun getReadOnlyView(): windows.graphics.imaging.SoftwareBitmap? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISoftwareBitmap_19(ptr, out.ptr))
        out.value?.let { windows.graphics.imaging.SoftwareBitmap(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_10260(query(this@SoftwareBitmap.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x689e0708u, 0x7eefu, 0x483fu, 0x963fda938818e073uL)
        fun copy(source: windows.graphics.imaging.SoftwareBitmap?): windows.graphics.imaging.SoftwareBitmap? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISoftwareBitmapStatics_6(factory("Windows.Graphics.Imaging.SoftwareBitmap", guidOf(0xdf0385dbu, 0x672fu, 0x4a9du, 0x806ec2442f343e86uL)), source?.ptr, out.ptr))
            out.value?.let { windows.graphics.imaging.SoftwareBitmap(it) }
        }
    
        fun convert(source: windows.graphics.imaging.SoftwareBitmap?, format: Int): windows.graphics.imaging.SoftwareBitmap? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISoftwareBitmapStatics_7(factory("Windows.Graphics.Imaging.SoftwareBitmap", guidOf(0xdf0385dbu, 0x672fu, 0x4a9du, 0x806ec2442f343e86uL)), source?.ptr, format, out.ptr))
            out.value?.let { windows.graphics.imaging.SoftwareBitmap(it) }
        }
    
        fun convert(source: windows.graphics.imaging.SoftwareBitmap?, format: Int, alpha: Int): windows.graphics.imaging.SoftwareBitmap? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISoftwareBitmapStatics_8(factory("Windows.Graphics.Imaging.SoftwareBitmap", guidOf(0xdf0385dbu, 0x672fu, 0x4a9du, 0x806ec2442f343e86uL)), source?.ptr, format, alpha, out.ptr))
            out.value?.let { windows.graphics.imaging.SoftwareBitmap(it) }
        }
    
        fun createCopyFromBuffer(source: Inspectable?, format: Int, width: Int, height: Int): windows.graphics.imaging.SoftwareBitmap? = memScoped {
            val q0 = source?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISoftwareBitmapStatics_9(factory("Windows.Graphics.Imaging.SoftwareBitmap", guidOf(0xdf0385dbu, 0x672fu, 0x4a9du, 0x806ec2442f343e86uL)), q0, format, width, height, out.ptr))
            out.value?.let { windows.graphics.imaging.SoftwareBitmap(it) }
        }
    
        fun createCopyFromBuffer(source: Inspectable?, format: Int, width: Int, height: Int, alpha: Int): windows.graphics.imaging.SoftwareBitmap? = memScoped {
            val q0 = source?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISoftwareBitmapStatics_10(factory("Windows.Graphics.Imaging.SoftwareBitmap", guidOf(0xdf0385dbu, 0x672fu, 0x4a9du, 0x806ec2442f343e86uL)), q0, format, width, height, alpha, out.ptr))
            out.value?.let { windows.graphics.imaging.SoftwareBitmap(it) }
        }
    
        suspend fun createCopyFromSurfaceAsync(surface: Inspectable?): windows.graphics.imaging.SoftwareBitmap? {
            val operation = memScoped {
                val q0 = surface?.let { query(it.ptr, guidOf(0xbf4a146u, 0x13c1u, 0x4694u, 0xbee37abf15eaf586uL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISoftwareBitmapStatics_11(factory("Windows.Graphics.Imaging.SoftwareBitmap", guidOf(0xdf0385dbu, 0x672fu, 0x4a9du, 0x806ec2442f343e86uL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb699b653u, 0x33edu, 0x5e2du, 0xa75f02bf90e32619uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.graphics.imaging.SoftwareBitmap(it) }
                }
            }
        }
    
        suspend fun createCopyFromSurfaceAsync(surface: Inspectable?, alpha: Int): windows.graphics.imaging.SoftwareBitmap? {
            val operation = memScoped {
                val q0 = surface?.let { query(it.ptr, guidOf(0xbf4a146u, 0x13c1u, 0x4694u, 0xbee37abf15eaf586uL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISoftwareBitmapStatics_12(factory("Windows.Graphics.Imaging.SoftwareBitmap", guidOf(0xdf0385dbu, 0x672fu, 0x4a9du, 0x806ec2442f343e86uL)), q0, alpha, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb699b653u, 0x33edu, 0x5e2du, 0xa75f02bf90e32619uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.graphics.imaging.SoftwareBitmap(it) }
                }
            }
        }
    
    }
}

private fun newSoftwareBitmap0(format: Int, width: Int, height: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISoftwareBitmapFactory_6(factory("Windows.Graphics.Imaging.SoftwareBitmap", guidOf(0xc99feb69u, 0x2d62u, 0x4d47u, 0xa6b34fdb6a07fdf8uL)), format, width, height, out.ptr))
    out.value!!
}

private fun newSoftwareBitmap1(format: Int, width: Int, height: Int, alpha: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISoftwareBitmapFactory_7(factory("Windows.Graphics.Imaging.SoftwareBitmap", guidOf(0xc99feb69u, 0x2d62u, 0x4d47u, 0xa6b34fdb6a07fdf8uL)), format, width, height, alpha, out.ptr))
    out.value!!
}

object TiffCompressionMode {
    const val Automatic: Int = 0
    const val None: Int = 1
    const val Ccitt3: Int = 2
    const val Ccitt4: Int = 3
    const val Lzw: Int = 4
    const val Rle: Int = 5
    const val Zip: Int = 6
    const val LzwhDifferencing: Int = 7
}

