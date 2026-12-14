@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.graphics.imaging.d2d

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIWICImageEncoder_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWICImageEncoder_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWICImageEncoder_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IWICImageEncoder(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun WriteFrame(pImage: CPointer<*>?, pFrameEncode: CPointer<*>?, pImageParameters: CPointer<*>?): Int = checkHresult(abiIWICImageEncoder_3(ptr, pImage, pFrameEncode, pImageParameters))
    fun WriteFrame(pImage: CValuesRef<*>?, pFrameEncode: CValuesRef<*>?, pImageParameters: CValuesRef<*>?): Int = memScoped { WriteFrame(pImage?.getPointer(this), pFrameEncode?.getPointer(this), pImageParameters?.getPointer(this)) }
    fun WriteFrameThumbnail(pImage: CPointer<*>?, pFrameEncode: CPointer<*>?, pImageParameters: CPointer<*>?): Int = checkHresult(abiIWICImageEncoder_4(ptr, pImage, pFrameEncode, pImageParameters))
    fun WriteFrameThumbnail(pImage: CValuesRef<*>?, pFrameEncode: CValuesRef<*>?, pImageParameters: CValuesRef<*>?): Int = memScoped { WriteFrameThumbnail(pImage?.getPointer(this), pFrameEncode?.getPointer(this), pImageParameters?.getPointer(this)) }
    fun WriteThumbnail(pImage: CPointer<*>?, pEncoder: CPointer<*>?, pImageParameters: CPointer<*>?): Int = checkHresult(abiIWICImageEncoder_5(ptr, pImage, pEncoder, pImageParameters))
    fun WriteThumbnail(pImage: CValuesRef<*>?, pEncoder: CValuesRef<*>?, pImageParameters: CValuesRef<*>?): Int = memScoped { WriteThumbnail(pImage?.getPointer(this), pEncoder?.getPointer(this), pImageParameters?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c75bf8u, 0x3ce1u, 0x473bu, 0xacc53cc4f5e94999uL)
    }
}

interface IWICImageEncoderImpl {
    fun WriteFrame(pImage: COpaquePointer?, pFrameEncode: COpaquePointer?, pImageParameters: COpaquePointer?): Int
    fun WriteFrameThumbnail(pImage: COpaquePointer?, pFrameEncode: COpaquePointer?, pImageParameters: COpaquePointer?): Int
    fun WriteThumbnail(pImage: COpaquePointer?, pEncoder: COpaquePointer?, pImageParameters: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c75bf8u, 0x3ce1u, 0x473bu, 0xacc53cc4f5e94999uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4c75bf8u, 0x3ce1u, 0x473bu, 0xacc53cc4f5e94999uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICImageEncoderImpl).WriteFrame(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICImageEncoderImpl).WriteFrameThumbnail(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICImageEncoderImpl).WriteThumbnail(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWICImagingFactory2_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWICImagingFactory2(ptr: COpaquePointer) : windows.win32.graphics.imaging.IWICImagingFactory(ptr) {
    fun CreateImageEncoder(pD2DDevice: CPointer<*>?, ppWICImageEncoder: CPointer<*>?): Int = checkHresult(abiIWICImagingFactory2_28(ptr, pD2DDevice, ppWICImageEncoder))
    fun CreateImageEncoder(pD2DDevice: CValuesRef<*>?, ppWICImageEncoder: CValuesRef<*>?): Int = memScoped { CreateImageEncoder(pD2DDevice?.getPointer(this), ppWICImageEncoder?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7b816b45u, 0x1996u, 0x4476u, 0xb132de9e247c8af0uL)
    }
}

interface IWICImagingFactory2Impl : windows.win32.graphics.imaging.IWICImagingFactoryImpl {
    fun CreateImageEncoder(pD2DDevice: COpaquePointer?, ppWICImageEncoder: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7b816b45u, 0x1996u, 0x4476u, 0xb132de9e247c8af0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7b816b45u, 0x1996u, 0x4476u, 0xb132de9e247c8af0uL), guidOf(0xec5ec8a9u, 0xc395u, 0x4314u, 0x9c7754d7a935ff70uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory2Impl).CreateDecoderFromFilename(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory2Impl).CreateDecoderFromStream(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory2Impl).CreateDecoderFromFileHandle(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory2Impl).CreateComponentInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory2Impl).CreateDecoder(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory2Impl).CreateEncoder(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory2Impl).CreatePalette(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory2Impl).CreateFormatConverter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory2Impl).CreateBitmapScaler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory2Impl).CreateBitmapClipper(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory2Impl).CreateBitmapFlipRotator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory2Impl).CreateStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory2Impl).CreateColorContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory2Impl).CreateColorTransformer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory2Impl).CreateBitmap(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory2Impl).CreateBitmapFromSource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: UInt, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory2Impl).CreateBitmapFromSourceRect(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory2Impl).CreateBitmapFromMemory(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory2Impl).CreateBitmapFromHBITMAP(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory2Impl).CreateBitmapFromHICON(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory2Impl).CreateComponentEnumerator(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory2Impl).CreateFastMetadataEncoderFromDecoder(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory2Impl).CreateFastMetadataEncoderFromFrameDecode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory2Impl).CreateQueryWriter(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory2Impl).CreateQueryWriterFromReader(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory2Impl).CreateImageEncoder(a0, a1) } },
            ))
        }
    }
}

private fun abiIWICImagingFactory3_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWICImagingFactory3(ptr: COpaquePointer) : IWICImagingFactory2(ptr) {
    fun CreateBitmapToneMapper(ppToneMapper: CPointer<*>?): Int = checkHresult(abiIWICImagingFactory3_29(ptr, ppToneMapper))
    fun CreateBitmapToneMapper(ppToneMapper: CValuesRef<*>?): Int = memScoped { CreateBitmapToneMapper(ppToneMapper?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x489b3d8bu, 0x624au, 0x4258u, 0xb6787eece70f299duL)
    }
}

interface IWICImagingFactory3Impl : IWICImagingFactory2Impl {
    fun CreateBitmapToneMapper(ppToneMapper: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x489b3d8bu, 0x624au, 0x4258u, 0xb6787eece70f299duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x489b3d8bu, 0x624au, 0x4258u, 0xb6787eece70f299duL), guidOf(0x7b816b45u, 0x1996u, 0x4476u, 0xb132de9e247c8af0uL), guidOf(0xec5ec8a9u, 0xc395u, 0x4314u, 0x9c7754d7a935ff70uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory3Impl).CreateDecoderFromFilename(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory3Impl).CreateDecoderFromStream(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory3Impl).CreateDecoderFromFileHandle(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory3Impl).CreateComponentInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory3Impl).CreateDecoder(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory3Impl).CreateEncoder(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory3Impl).CreatePalette(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory3Impl).CreateFormatConverter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory3Impl).CreateBitmapScaler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory3Impl).CreateBitmapClipper(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory3Impl).CreateBitmapFlipRotator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory3Impl).CreateStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory3Impl).CreateColorContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory3Impl).CreateColorTransformer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory3Impl).CreateBitmap(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory3Impl).CreateBitmapFromSource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: UInt, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory3Impl).CreateBitmapFromSourceRect(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory3Impl).CreateBitmapFromMemory(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory3Impl).CreateBitmapFromHBITMAP(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory3Impl).CreateBitmapFromHICON(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory3Impl).CreateComponentEnumerator(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory3Impl).CreateFastMetadataEncoderFromDecoder(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory3Impl).CreateFastMetadataEncoderFromFrameDecode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory3Impl).CreateQueryWriter(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory3Impl).CreateQueryWriterFromReader(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory3Impl).CreateImageEncoder(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICImagingFactory3Impl).CreateBitmapToneMapper(a0) } },
            ))
        }
    }
}

