@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.xaml.media.imaging

import kotlinx.cinterop.*
import windows.runtime.*

object BitmapCreateOptions {
    const val None: Int = 0
    const val IgnoreImageCache: Int = 8
}

private fun abiIBitmapImage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapImage_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBitmapImage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapImage_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapImage_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapImage_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIBitmapImage_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapImage_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIBitmapImage2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapImage2_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIBitmapImage3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapImage3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapImage3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapImage3_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBitmapImage3_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBitmapImage3_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBitmapImageFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBitmapImageStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapImageStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapImageStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapImageStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapImageStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapImageStatics3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapImageStatics3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapImageStatics3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BitmapImage(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(uriSource: windows.foundation.Uri?) : this(newBitmapImage0(uriSource))
    constructor() : this(activate("Windows.UI.Xaml.Media.Imaging.BitmapImage"))
    var createOptions: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBitmapImage_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBitmapImage_7(ptr, value))
        }
    var uriSource: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBitmapImage_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBitmapImage_9(ptr, value?.ptr))
        }
    var decodePixelWidth: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBitmapImage_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBitmapImage_11(ptr, value))
        }
    var decodePixelHeight: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBitmapImage_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBitmapImage_13(ptr, value))
        }
    fun onDownloadProgress(handler: (Inspectable?, windows.ui.xaml.media.imaging.DownloadProgressEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0x1abaee23u, 0x74eeu, 0x4cc7u, 0x99bab171e3cda61euL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.media.imaging.DownloadProgressEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onImageOpened(handler: (Inspectable?, windows.ui.xaml.RoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0xa856e674u, 0xb0b6u, 0x4bc3u, 0xbba81ba06e40d4b5uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.RoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onImageFailed(handler: (Inspectable?, windows.ui.xaml.ExceptionRoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 18, 19, delegate2(guidOf(0x68e0e810u, 0xf6eau, 0x42bcu, 0x855b5d9b67e6a262uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.ExceptionRoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var decodePixelType: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBitmapImage2_6(query(this@BitmapImage.ptr, guidOf(0x1069c1b6u, 0x8c9bu, 0x4762u, 0xbe3d759f5698f2b3uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBitmapImage2_7(query(this@BitmapImage.ptr, guidOf(0x1069c1b6u, 0x8c9bu, 0x4762u, 0xbe3d759f5698f2b3uL)), value))
        }
    val isAnimatedBitmap: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBitmapImage3_6(query(this@BitmapImage.ptr, guidOf(0xf1de6f26u, 0x3c73u, 0x453fu, 0xa7ba9b85c18b3733uL)), out.ptr))
        out.value.toInt() != 0
    }
    val isPlaying: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBitmapImage3_7(query(this@BitmapImage.ptr, guidOf(0xf1de6f26u, 0x3c73u, 0x453fu, 0xa7ba9b85c18b3733uL)), out.ptr))
        out.value.toInt() != 0
    }
    var autoPlay: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBitmapImage3_8(query(this@BitmapImage.ptr, guidOf(0xf1de6f26u, 0x3c73u, 0x453fu, 0xa7ba9b85c18b3733uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIBitmapImage3_9(query(this@BitmapImage.ptr, guidOf(0xf1de6f26u, 0x3c73u, 0x453fu, 0xa7ba9b85c18b3733uL)), (if (value) 1 else 0).toUByte()))
        }
    fun play(): Unit = memScoped {
        checkHresult(abiIBitmapImage3_10(query(this@BitmapImage.ptr, guidOf(0xf1de6f26u, 0x3c73u, 0x453fu, 0xa7ba9b85c18b3733uL))))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIBitmapImage3_11(query(this@BitmapImage.ptr, guidOf(0xf1de6f26u, 0x3c73u, 0x453fu, 0xa7ba9b85c18b3733uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x31af3271u, 0xe3b4u, 0x442du, 0xa3414c0226b2725buL)
        val decodePixelTypeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapImageStatics2_6(factory("Windows.UI.Xaml.Media.Imaging.BitmapImage", guidOf(0xc5f5576au, 0x75afu, 0x41a4u, 0xb8938fe91fee2882uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val createOptionsProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapImageStatics_6(factory("Windows.UI.Xaml.Media.Imaging.BitmapImage", guidOf(0x9e282143u, 0x70e8u, 0x437cu, 0x9fa42cbf295cff84uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val uriSourceProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapImageStatics_7(factory("Windows.UI.Xaml.Media.Imaging.BitmapImage", guidOf(0x9e282143u, 0x70e8u, 0x437cu, 0x9fa42cbf295cff84uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val decodePixelWidthProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapImageStatics_8(factory("Windows.UI.Xaml.Media.Imaging.BitmapImage", guidOf(0x9e282143u, 0x70e8u, 0x437cu, 0x9fa42cbf295cff84uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val decodePixelHeightProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapImageStatics_9(factory("Windows.UI.Xaml.Media.Imaging.BitmapImage", guidOf(0x9e282143u, 0x70e8u, 0x437cu, 0x9fa42cbf295cff84uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val isAnimatedBitmapProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapImageStatics3_6(factory("Windows.UI.Xaml.Media.Imaging.BitmapImage", guidOf(0x2b44e30du, 0xf6d5u, 0x4411u, 0xa8cdbf7603c4faa0uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val isPlayingProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapImageStatics3_7(factory("Windows.UI.Xaml.Media.Imaging.BitmapImage", guidOf(0x2b44e30du, 0xf6d5u, 0x4411u, 0xa8cdbf7603c4faa0uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val autoPlayProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapImageStatics3_8(factory("Windows.UI.Xaml.Media.Imaging.BitmapImage", guidOf(0x2b44e30du, 0xf6d5u, 0x4411u, 0xa8cdbf7603c4faa0uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun newBitmapImage0(uriSource: windows.foundation.Uri?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIBitmapImageFactory_6(factory("Windows.UI.Xaml.Media.Imaging.BitmapImage", guidOf(0xc9132978u, 0x4810u, 0x4e5eu, 0x808703671ee60d85uL)), uriSource?.ptr, out.ptr))
    out.value!!
}

private fun abiIBitmapSource_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapSource_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapSource_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapSource_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBitmapSourceStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapSourceStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BitmapSource(ptr: COpaquePointer) : Inspectable(ptr) {
    val pixelWidth: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBitmapSource_6(ptr, out.ptr))
        out.value
    }
    val pixelHeight: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBitmapSource_7(ptr, out.ptr))
        out.value
    }
    fun setSource(streamSource: Inspectable?): Unit = memScoped {
        val q0 = streamSource?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiIBitmapSource_8(ptr, q0))
        Unit
    }
    suspend fun setSourceAsync(streamSource: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = streamSource?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapSource_9(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23d86411u, 0x202fu, 0x41b2u, 0x8c5ba8a3b333800buL)
        val pixelWidthProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapSourceStatics_6(factory("Windows.UI.Xaml.Media.Imaging.BitmapSource", guidOf(0x9a9c9981u, 0x827bu, 0x4e51u, 0x891b8a15b511842duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val pixelHeightProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBitmapSourceStatics_7(factory("Windows.UI.Xaml.Media.Imaging.BitmapSource", guidOf(0x9a9c9981u, 0x827bu, 0x4e51u, 0x891b8a15b511842duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

object DecodePixelType {
    const val Physical: Int = 0
    const val Logical: Int = 1
}

private fun abiIDownloadProgressEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDownloadProgressEventArgs_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class DownloadProgressEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var progress: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDownloadProgressEventArgs_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDownloadProgressEventArgs_7(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7311e0d4u, 0xfe94u, 0x4e70u, 0x9b90cdd47ac23afbuL)
    }
}

private fun abiIRenderTargetBitmap_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRenderTargetBitmap_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRenderTargetBitmap_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRenderTargetBitmap_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

val IID_IAsyncOperation_IBuffer: CValue<GUID> get() = guidOf(0x3bee8834u, 0xb9a7u, 0x5a80u, 0xa7465ef097227878uL)

private fun abiIRenderTargetBitmap_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRenderTargetBitmapStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRenderTargetBitmapStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RenderTargetBitmap(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Imaging.RenderTargetBitmap"))
    val pixelWidth: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRenderTargetBitmap_6(ptr, out.ptr))
        out.value
    }
    val pixelHeight: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRenderTargetBitmap_7(ptr, out.ptr))
        out.value
    }
    suspend fun renderAsync(element: windows.ui.xaml.UIElement?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRenderTargetBitmap_8(ptr, element?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun renderAsync(element: windows.ui.xaml.UIElement?, scaledWidth: Int, scaledHeight: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRenderTargetBitmap_9(ptr, element?.ptr, scaledWidth, scaledHeight, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun getPixelsAsync(): windows.storage.streams.IBuffer? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRenderTargetBitmap_10(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x51c3d2fdu, 0xb8a1u, 0x5620u, 0xb7467ee6d533aca3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IBuffer(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x500dee81u, 0x893cu, 0x4c0au, 0x8fec4678ac717589uL)
        val pixelWidthProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRenderTargetBitmapStatics_6(factory("Windows.UI.Xaml.Media.Imaging.RenderTargetBitmap", guidOf(0xf0a1efeeu, 0xc131u, 0x4d40u, 0x9c47f7d7cf2b077fuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val pixelHeightProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRenderTargetBitmapStatics_7(factory("Windows.UI.Xaml.Media.Imaging.RenderTargetBitmap", guidOf(0xf0a1efeeu, 0xc131u, 0x4d40u, 0x9c47f7d7cf2b077fuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiISoftwareBitmapSource_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIClosable_6_31654(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class SoftwareBitmapSource(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Imaging.SoftwareBitmapSource"))
    suspend fun setBitmapAsync(softwareBitmap: windows.graphics.imaging.SoftwareBitmap?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISoftwareBitmapSource_6(ptr, softwareBitmap?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_31654(query(this@SoftwareBitmapSource.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2dd9ed0u, 0xd3c5u, 0x4056u, 0x91b5b7c1d1e8130euL)
    }
}

class SurfaceImageSource(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x62f7d416u, 0xc714u, 0x4c4cu, 0x8273f839bc58135cuL)
    }
}

private fun abiISvgImageSource_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISvgImageSource_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISvgImageSource_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISvgImageSource_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiISvgImageSource_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISvgImageSource_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

val IID_IAsyncOperation_SvgImageSourceLoadStatus: CValue<GUID> get() = guidOf(0xf19df5c2u, 0x2b78u, 0x53a9u, 0x8d385ca8dbb5dbc6uL)

private fun abiISvgImageSource_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISvgImageSourceStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISvgImageSourceStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISvgImageSourceStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SvgImageSource(ptr: COpaquePointer) : Inspectable(ptr) {
    var uriSource: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISvgImageSource_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISvgImageSource_7(ptr, value?.ptr))
        }
    var rasterizePixelWidth: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISvgImageSource_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISvgImageSource_9(ptr, value))
        }
    var rasterizePixelHeight: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISvgImageSource_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISvgImageSource_11(ptr, value))
        }
    fun onOpened(handler: (windows.ui.xaml.media.imaging.SvgImageSource?, windows.ui.xaml.media.imaging.SvgImageSourceOpenedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x9e321151u, 0x8b27u, 0x5e18u, 0x9ea350520aceb7efuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.media.imaging.SvgImageSource(it) }
            val p1 = lent(a1) { windows.ui.xaml.media.imaging.SvgImageSourceOpenedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onOpenFailed(handler: (windows.ui.xaml.media.imaging.SvgImageSource?, windows.ui.xaml.media.imaging.SvgImageSourceFailedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0xd723938du, 0xefeeu, 0x5a0cu, 0xab3e1e1db3c9a216uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.media.imaging.SvgImageSource(it) }
            val p1 = lent(a1) { windows.ui.xaml.media.imaging.SvgImageSourceFailedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun setSourceAsync(streamSource: Inspectable?): Int {
        val operation = memScoped {
            val q0 = streamSource?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISvgImageSource_16(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7c8bc668u, 0x4e0bu, 0x5924u, 0xb7e7234a11d63d61uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3e1cec3u, 0xca8u, 0x4a4eu, 0x8d7cc808a0838586uL)
        val uriSourceProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISvgImageSourceStatics_6(factory("Windows.UI.Xaml.Media.Imaging.SvgImageSource", guidOf(0x9c6638ceu, 0xbed1u, 0x4aabu, 0xacbbd3e2185d315auL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val rasterizePixelWidthProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISvgImageSourceStatics_7(factory("Windows.UI.Xaml.Media.Imaging.SvgImageSource", guidOf(0x9c6638ceu, 0xbed1u, 0x4aabu, 0xacbbd3e2185d315auL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val rasterizePixelHeightProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISvgImageSourceStatics_8(factory("Windows.UI.Xaml.Media.Imaging.SvgImageSource", guidOf(0x9c6638ceu, 0xbed1u, 0x4aabu, 0xacbbd3e2185d315auL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiISvgImageSourceFailedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SvgImageSourceFailedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISvgImageSourceFailedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x68bb3170u, 0x3cccu, 0x4035u, 0xac019834543d744euL)
    }
}

object SvgImageSourceLoadStatus {
    const val Success: Int = 0
    const val NetworkError: Int = 1
    const val InvalidFormat: Int = 2
    const val Other: Int = 3
}

class SvgImageSourceOpenedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85ef4c16u, 0x748eu, 0x4008u, 0x95c76a23dd7316dbuL)
    }
}

private fun abiIVirtualSurfaceImageSourceFactory_6(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIVirtualSurfaceImageSourceFactory_7(self: COpaquePointer?, a0: Int, a1: Int, a2: UByte, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2.toInt(), address(a3))

class VirtualSurfaceImageSource(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(pixelWidth: Int, pixelHeight: Int) : this(newVirtualSurfaceImageSource0(pixelWidth, pixelHeight))
    constructor(pixelWidth: Int, pixelHeight: Int, isOpaque: Boolean) : this(newVirtualSurfaceImageSource1(pixelWidth, pixelHeight, isOpaque))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4a711feau, 0xbfacu, 0x11e0u, 0xa06a9de44724019buL)
    }
}

private fun newVirtualSurfaceImageSource0(pixelWidth: Int, pixelHeight: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIVirtualSurfaceImageSourceFactory_6(factory("Windows.UI.Xaml.Media.Imaging.VirtualSurfaceImageSource", guidOf(0x3ab2212au, 0xbfacu, 0x11e0u, 0x8a9269e44724019buL)), pixelWidth, pixelHeight, out.ptr))
    out.value!!
}

private fun newVirtualSurfaceImageSource1(pixelWidth: Int, pixelHeight: Int, isOpaque: Boolean): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIVirtualSurfaceImageSourceFactory_7(factory("Windows.UI.Xaml.Media.Imaging.VirtualSurfaceImageSource", guidOf(0x3ab2212au, 0xbfacu, 0x11e0u, 0x8a9269e44724019buL)), pixelWidth, pixelHeight, (if (isOpaque) 1 else 0).toUByte(), out.ptr))
    out.value!!
}

private fun abiIWriteableBitmap_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWriteableBitmap_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWriteableBitmapFactory_6(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class WriteableBitmap(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(pixelWidth: Int, pixelHeight: Int) : this(newWriteableBitmap0(pixelWidth, pixelHeight))
    val pixelBuffer: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWriteableBitmap_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    fun invalidate(): Unit = memScoped {
        checkHresult(abiIWriteableBitmap_7(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbf0b7e6fu, 0xdf7cu, 0x4a85u, 0x8413a1216285835cuL)
    }
}

private fun newWriteableBitmap0(pixelWidth: Int, pixelHeight: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWriteableBitmapFactory_6(factory("Windows.UI.Xaml.Media.Imaging.WriteableBitmap", guidOf(0x5563ebb1u, 0x3ef2u, 0x42c5u, 0x9c6d1cf5dcc041ffuL)), pixelWidth, pixelHeight, out.ptr))
    out.value!!
}

private fun abiIXamlRenderingBackgroundTaskOverrides_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class XamlRenderingBackgroundTask(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onRun(taskInstance: Inspectable?): Unit = memScoped {
        val q0 = taskInstance?.let { query(it.ptr, guidOf(0x865bda7au, 0x21d8u, 0x4573u, 0x8f32928a1b0641f6uL)) }
        checkHresult(abiIXamlRenderingBackgroundTaskOverrides_6(query(this@XamlRenderingBackgroundTask.ptr, guidOf(0x9c2a6997u, 0xa908u, 0x4711u, 0xb4b2a960db3d8e5auL)), q0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d5fe9aau, 0x533eu, 0x44b8u, 0xa975fc5f1e3bff52uL)
    }
}

