@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.ui.input.ink

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIInkCommitRequestHandler_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IInkCommitRequestHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnCommitRequested(): Int = checkHresult(abiIInkCommitRequestHandler_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfabea3fcu, 0xb108u, 0x45b6u, 0xa9fc8d08fa9f85cfuL)
    }
}

interface IInkCommitRequestHandlerImpl {
    fun OnCommitRequested(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfabea3fcu, 0xb108u, 0x45b6u, 0xa9fc8d08fa9f85cfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfabea3fcu, 0xb108u, 0x45b6u, 0xa9fc8d08fa9f85cfuL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IInkCommitRequestHandlerImpl).OnCommitRequested() } },
            ))
        }
    }
}

private fun abiIInkD2DRenderer_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

open class IInkD2DRenderer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Draw(pD2D1DeviceContext: CPointer<*>?, pInkStrokeIterable: CPointer<*>?, fHighContrast: Int): Int = checkHresult(abiIInkD2DRenderer_3(ptr, pD2D1DeviceContext, pInkStrokeIterable, fHighContrast))
    fun Draw(pD2D1DeviceContext: CValuesRef<*>?, pInkStrokeIterable: CValuesRef<*>?, fHighContrast: Int): Int = memScoped { Draw(pD2D1DeviceContext?.getPointer(this), pInkStrokeIterable?.getPointer(this), fHighContrast) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x407fb1deu, 0xf85au, 0x4150u, 0x97cfb7fb274fb4f8uL)
    }
}

interface IInkD2DRendererImpl {
    fun Draw(pD2D1DeviceContext: COpaquePointer?, pInkStrokeIterable: COpaquePointer?, fHighContrast: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x407fb1deu, 0xf85au, 0x4150u, 0x97cfb7fb274fb4f8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x407fb1deu, 0xf85au, 0x4150u, 0x97cfb7fb274fb4f8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IInkD2DRendererImpl).Draw(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIInkD2DRenderer2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

open class IInkD2DRenderer2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Draw(pD2D1DeviceContext: CPointer<*>?, pInkStrokeIterable: CPointer<*>?, highContrastAdjustment: Int): Int = checkHresult(abiIInkD2DRenderer2_3(ptr, pD2D1DeviceContext, pInkStrokeIterable, highContrastAdjustment))
    fun Draw(pD2D1DeviceContext: CValuesRef<*>?, pInkStrokeIterable: CValuesRef<*>?, highContrastAdjustment: Int): Int = memScoped { Draw(pD2D1DeviceContext?.getPointer(this), pInkStrokeIterable?.getPointer(this), highContrastAdjustment) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa95dcd9u, 0x4578u, 0x4b71u, 0xb20bbf664d4bfeeeuL)
    }
}

interface IInkD2DRenderer2Impl {
    fun Draw(pD2D1DeviceContext: COpaquePointer?, pInkStrokeIterable: COpaquePointer?, highContrastAdjustment: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa95dcd9u, 0x4578u, 0x4b71u, 0xb20bbf664d4bfeeeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa95dcd9u, 0x4578u, 0x4b71u, 0xb20bbf664d4bfeeeuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IInkD2DRenderer2Impl).Draw(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIInkDesktopHost_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDesktopHost_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInkDesktopHost_5(self: COpaquePointer?, a0: CPointer<*>?, a1: Float, a2: Float, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Float, Float, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3), address(a4))

open class IInkDesktopHost(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QueueWorkItem(workItem: CPointer<*>?): Int = checkHresult(abiIInkDesktopHost_3(ptr, workItem))
    fun QueueWorkItem(workItem: CValuesRef<*>?): Int = memScoped { QueueWorkItem(workItem?.getPointer(this)) }
    fun CreateInkPresenter(riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIInkDesktopHost_4(ptr, riid, ppv))
    fun CreateInkPresenter(riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CreateInkPresenter(riid?.getPointer(this), ppv?.getPointer(this)) }
    fun CreateAndInitializeInkPresenter(rootVisual: CPointer<*>?, width: Float, height: Float, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIInkDesktopHost_5(ptr, rootVisual, width, height, riid, ppv))
    fun CreateAndInitializeInkPresenter(rootVisual: CValuesRef<*>?, width: Float, height: Float, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CreateAndInitializeInkPresenter(rootVisual?.getPointer(this), width, height, riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ce7d875u, 0xa981u, 0x4140u, 0xa1ffad93258e8d59uL)
    }
}

interface IInkDesktopHostImpl {
    fun QueueWorkItem(workItem: COpaquePointer?): Int
    fun CreateInkPresenter(riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun CreateAndInitializeInkPresenter(rootVisual: COpaquePointer?, width: Float, height: Float, riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ce7d875u, 0xa981u, 0x4140u, 0xa1ffad93258e8d59uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4ce7d875u, 0xa981u, 0x4140u, 0xa1ffad93258e8d59uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDesktopHostImpl).QueueWorkItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IInkDesktopHostImpl).CreateInkPresenter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: Float, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IInkDesktopHostImpl).CreateAndInitializeInkPresenter(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIInkHostWorkItem_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IInkHostWorkItem(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Invoke(): Int = checkHresult(abiIInkHostWorkItem_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xccda0a9au, 0x1b78u, 0x4632u, 0xbb9697800662e26cuL)
    }
}

interface IInkHostWorkItemImpl {
    fun Invoke(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xccda0a9au, 0x1b78u, 0x4632u, 0xbb9697800662e26cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xccda0a9au, 0x1b78u, 0x4632u, 0xbb9697800662e26cuL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IInkHostWorkItemImpl).Invoke() } },
            ))
        }
    }
}

private fun abiIInkPresenterDesktop_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInkPresenterDesktop_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPresenterDesktop_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInkPresenterDesktop_6(self: COpaquePointer?, a0: Float, a1: Float): Int = method(self, 6).toCPointer<CFunction<(Long, Float, Float) -> Int>>()!!(address(self), a0, a1)

private fun abiIInkPresenterDesktop_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IInkPresenterDesktop(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetRootVisual(rootVisual: CPointer<*>?, device: CPointer<*>?): Int = checkHresult(abiIInkPresenterDesktop_3(ptr, rootVisual, device))
    fun SetRootVisual(rootVisual: CValuesRef<*>?, device: CValuesRef<*>?): Int = memScoped { SetRootVisual(rootVisual?.getPointer(this), device?.getPointer(this)) }
    fun SetCommitRequestHandler(handler0: CPointer<*>?): Int = checkHresult(abiIInkPresenterDesktop_4(ptr, handler0))
    fun SetCommitRequestHandler(handler0: CValuesRef<*>?): Int = memScoped { SetCommitRequestHandler(handler0?.getPointer(this)) }
    fun GetSize(width: CPointer<*>?, height: CPointer<*>?): Int = checkHresult(abiIInkPresenterDesktop_5(ptr, width, height))
    fun GetSize(width: CValuesRef<*>?, height: CValuesRef<*>?): Int = memScoped { GetSize(width?.getPointer(this), height?.getPointer(this)) }
    fun SetSize(width: Float, height: Float): Int = checkHresult(abiIInkPresenterDesktop_6(ptr, width, height))
    fun OnHighContrastChanged(): Int = checkHresult(abiIInkPresenterDesktop_7(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73f3c0d9u, 0x2e8bu, 0x48f3u, 0x895e20cbd27b723buL)
    }
}

interface IInkPresenterDesktopImpl {
    fun SetRootVisual(rootVisual: COpaquePointer?, device: COpaquePointer?): Int
    fun SetCommitRequestHandler(handler0: COpaquePointer?): Int
    fun GetSize(width: COpaquePointer?, height: COpaquePointer?): Int
    fun SetSize(width: Float, height: Float): Int
    fun OnHighContrastChanged(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73f3c0d9u, 0x2e8bu, 0x48f3u, 0x895e20cbd27b723buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x73f3c0d9u, 0x2e8bu, 0x48f3u, 0x895e20cbd27b723buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IInkPresenterDesktopImpl).SetRootVisual(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPresenterDesktopImpl).SetCommitRequestHandler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IInkPresenterDesktopImpl).GetSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float -> implemented(self) { (it as IInkPresenterDesktopImpl).SetSize(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IInkPresenterDesktopImpl).OnHighContrastChanged() } },
            ))
        }
    }
}

typealias INK_HIGH_CONTRAST_ADJUSTMENT = Int

const val USE_SYSTEM_COLORS_WHEN_NECESSARY: Int = 0

const val USE_SYSTEM_COLORS: Int = 1

const val USE_ORIGINAL_COLORS: Int = 2

val InkD2DRenderer: CValue<GUID> get() = guidOf(0x4044e60cu, 0x7b01u, 0x4671u, 0xa97c04e0210a07a5uL)

val InkDesktopHost: CValue<GUID> get() = guidOf(0x62584a6u, 0xf830u, 0x4bdcu, 0xa4d20a10ab062b1duL)

