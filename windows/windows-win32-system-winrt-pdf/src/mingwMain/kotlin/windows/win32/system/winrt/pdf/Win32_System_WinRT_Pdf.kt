@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.winrt.pdf

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(1)

fun PdfCreateRenderer(pDevice: CPointer<*>?, ppRenderer: CPointer<*>?): Int = proc(procs, 0, "Windows.Data.Pdf.dll", "PdfCreateRenderer").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pDevice), address(ppRenderer))

fun PdfCreateRenderer(pDevice: CValuesRef<*>?, ppRenderer: CValuesRef<*>?): Int = memScoped { PdfCreateRenderer(pDevice?.getPointer(this), ppRenderer?.getPointer(this)) }

private fun abiIPdfRendererNative_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CValue<platform.windows.POINT>, a3: CPointer<*>?): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), byValue(a2.getPointer(this), sizeOf<platform.windows.POINT>()), address(a3)) }

private fun abiIPdfRendererNative_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IPdfRendererNative(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RenderPageToSurface(pdfPage: CPointer<*>?, pSurface: CPointer<*>?, offset: CValue<platform.windows.POINT>, pRenderParams: CPointer<*>?): Int = checkHresult(abiIPdfRendererNative_3(ptr, pdfPage, pSurface, offset, pRenderParams))
    fun RenderPageToSurface(pdfPage: CValuesRef<*>?, pSurface: CValuesRef<*>?, offset: CValue<platform.windows.POINT>, pRenderParams: CValuesRef<*>?): Int = memScoped { RenderPageToSurface(pdfPage?.getPointer(this), pSurface?.getPointer(this), offset, pRenderParams?.getPointer(this)) }
    fun RenderPageToDeviceContext(pdfPage: CPointer<*>?, pD2DDeviceContext: CPointer<*>?, pRenderParams: CPointer<*>?): Int = checkHresult(abiIPdfRendererNative_4(ptr, pdfPage, pD2DDeviceContext, pRenderParams))
    fun RenderPageToDeviceContext(pdfPage: CValuesRef<*>?, pD2DDeviceContext: CValuesRef<*>?, pRenderParams: CValuesRef<*>?): Int = memScoped { RenderPageToDeviceContext(pdfPage?.getPointer(this), pD2DDeviceContext?.getPointer(this), pRenderParams?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d9dcd91u, 0xd277u, 0x4947u, 0x852707a0daeda94auL)
    }
}

interface IPdfRendererNativeImpl {
    fun RenderPageToDeviceContext(pdfPage: COpaquePointer?, pD2DDeviceContext: COpaquePointer?, pRenderParams: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d9dcd91u, 0xd277u, 0x4947u, 0x852707a0daeda94auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7d9dcd91u, 0xd277u, 0x4947u, 0x852707a0daeda94auL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPdfRendererNativeImpl).RenderPageToDeviceContext(a0, a1, a2) } },
            ))
        }
    }
}

class PDF_RENDER_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    val SourceRect: windows.win32.graphics.direct2d.common.D2D_RECT_F get() = memberAt(0L)
    var DestinationWidth: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var DestinationHeight: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val BackgroundColor: windows.win32.graphics.direct2d.common.D2D_COLOR_F get() = memberAt(24L)
    var IgnoreHighContrast: UByte
        get() = memberAt<UByteVar>(40L).value
        set(value) {
            memberAt<UByteVar>(40L).value = value
        }
}

