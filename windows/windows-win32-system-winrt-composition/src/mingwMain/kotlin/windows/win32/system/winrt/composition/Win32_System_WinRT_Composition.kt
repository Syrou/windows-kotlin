@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.winrt.composition

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiICompositionCapabilitiesInteropFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ICompositionCapabilitiesInteropFactory(ptr: COpaquePointer) : windows.win32.system.winrt.IInspectable(ptr) {
    fun GetForWindow(hwnd: CPointer<*>?, result: CPointer<*>?): Int = checkHresult(abiICompositionCapabilitiesInteropFactory_6(ptr, hwnd, result))
    fun GetForWindow(hwnd: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { GetForWindow(hwnd?.getPointer(this), result?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c9db356u, 0xe70du, 0x4642u, 0x8298bc4aa5b4865cuL)
    }
}

interface ICompositionCapabilitiesInteropFactoryImpl : windows.win32.system.winrt.IInspectableImpl {
    fun GetForWindow(hwnd: COpaquePointer?, result: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c9db356u, 0xe70du, 0x4642u, 0x8298bc4aa5b4865cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2c9db356u, 0xe70du, 0x4642u, 0x8298bc4aa5b4865cuL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICompositionCapabilitiesInteropFactoryImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICompositionCapabilitiesInteropFactoryImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICompositionCapabilitiesInteropFactoryImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICompositionCapabilitiesInteropFactoryImpl).GetForWindow(a0, a1) } },
            ))
        }
    }
}

private fun abiICompositionDrawingSurfaceInterop_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiICompositionDrawingSurfaceInterop_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICompositionDrawingSurfaceInterop_5(self: COpaquePointer?, a0: CValue<platform.windows.SIZE>): Int = memScoped { method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<platform.windows.SIZE>())) }

private fun abiICompositionDrawingSurfaceInterop_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3)

private fun abiICompositionDrawingSurfaceInterop_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICompositionDrawingSurfaceInterop_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ICompositionDrawingSurfaceInterop(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun BeginDraw(updateRect: CPointer<*>?, iid: CPointer<*>?, updateObject: CPointer<*>?, updateOffset: CPointer<*>?): Int = checkHresult(abiICompositionDrawingSurfaceInterop_3(ptr, updateRect, iid, updateObject, updateOffset))
    fun BeginDraw(updateRect: CValuesRef<*>?, iid: CValuesRef<*>?, updateObject: CValuesRef<*>?, updateOffset: CValuesRef<*>?): Int = memScoped { BeginDraw(updateRect?.getPointer(this), iid?.getPointer(this), updateObject?.getPointer(this), updateOffset?.getPointer(this)) }
    fun EndDraw(): Int = checkHresult(abiICompositionDrawingSurfaceInterop_4(ptr))
    fun Resize(sizePixels: CValue<platform.windows.SIZE>): Int = checkHresult(abiICompositionDrawingSurfaceInterop_5(ptr, sizePixels))
    fun Scroll(scrollRect: CPointer<*>?, clipRect: CPointer<*>?, offsetX: Int, offsetY: Int): Int = checkHresult(abiICompositionDrawingSurfaceInterop_6(ptr, scrollRect, clipRect, offsetX, offsetY))
    fun Scroll(scrollRect: CValuesRef<*>?, clipRect: CValuesRef<*>?, offsetX: Int, offsetY: Int): Int = memScoped { Scroll(scrollRect?.getPointer(this), clipRect?.getPointer(this), offsetX, offsetY) }
    fun ResumeDraw(): Int = checkHresult(abiICompositionDrawingSurfaceInterop_7(ptr))
    fun SuspendDraw(): Int = checkHresult(abiICompositionDrawingSurfaceInterop_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd04e6e3u, 0xfe0cu, 0x4c3cu, 0xab19a07601a576eeuL)
    }
}

interface ICompositionDrawingSurfaceInteropImpl {
    fun BeginDraw(updateRect: COpaquePointer?, iid: COpaquePointer?, updateObject: COpaquePointer?, updateOffset: COpaquePointer?): Int
    fun EndDraw(): Int
    fun Scroll(scrollRect: COpaquePointer?, clipRect: COpaquePointer?, offsetX: Int, offsetY: Int): Int
    fun ResumeDraw(): Int
    fun SuspendDraw(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd04e6e3u, 0xfe0cu, 0x4c3cu, 0xab19a07601a576eeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfd04e6e3u, 0xfe0cu, 0x4c3cu, 0xab19a07601a576eeuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICompositionDrawingSurfaceInteropImpl).BeginDraw(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICompositionDrawingSurfaceInteropImpl).EndDraw() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int -> implemented(self) { (it as ICompositionDrawingSurfaceInteropImpl).Scroll(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICompositionDrawingSurfaceInteropImpl).ResumeDraw() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICompositionDrawingSurfaceInteropImpl).SuspendDraw() } },
            ))
        }
    }
}

private fun abiICompositionDrawingSurfaceInterop2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

open class ICompositionDrawingSurfaceInterop2(ptr: COpaquePointer) : ICompositionDrawingSurfaceInterop(ptr) {
    fun CopySurface(destinationResource: CPointer<*>?, destinationOffsetX: Int, destinationOffsetY: Int, sourceRectangle: CPointer<*>?): Int = checkHresult(abiICompositionDrawingSurfaceInterop2_9(ptr, destinationResource, destinationOffsetX, destinationOffsetY, sourceRectangle))
    fun CopySurface(destinationResource: CValuesRef<*>?, destinationOffsetX: Int, destinationOffsetY: Int, sourceRectangle: CValuesRef<*>?): Int = memScoped { CopySurface(destinationResource?.getPointer(this), destinationOffsetX, destinationOffsetY, sourceRectangle?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x41e64aaeu, 0x98c0u, 0x4239u, 0x8e95a330dd6aa18buL)
    }
}

interface ICompositionDrawingSurfaceInterop2Impl : ICompositionDrawingSurfaceInteropImpl {
    fun CopySurface(destinationResource: COpaquePointer?, destinationOffsetX: Int, destinationOffsetY: Int, sourceRectangle: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x41e64aaeu, 0x98c0u, 0x4239u, 0x8e95a330dd6aa18buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x41e64aaeu, 0x98c0u, 0x4239u, 0x8e95a330dd6aa18buL), guidOf(0xfd04e6e3u, 0xfe0cu, 0x4c3cu, 0xab19a07601a576eeuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICompositionDrawingSurfaceInterop2Impl).BeginDraw(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICompositionDrawingSurfaceInterop2Impl).EndDraw() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int -> implemented(self) { (it as ICompositionDrawingSurfaceInterop2Impl).Scroll(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICompositionDrawingSurfaceInterop2Impl).ResumeDraw() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICompositionDrawingSurfaceInterop2Impl).SuspendDraw() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ICompositionDrawingSurfaceInterop2Impl).CopySurface(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiICompositionGraphicsDeviceInterop_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionGraphicsDeviceInterop_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ICompositionGraphicsDeviceInterop(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetRenderingDevice(value0: CPointer<*>?): Int = checkHresult(abiICompositionGraphicsDeviceInterop_3(ptr, value0))
    fun GetRenderingDevice(value0: CValuesRef<*>?): Int = memScoped { GetRenderingDevice(value0?.getPointer(this)) }
    fun SetRenderingDevice(value0: CPointer<*>?): Int = checkHresult(abiICompositionGraphicsDeviceInterop_4(ptr, value0))
    fun SetRenderingDevice(value0: CValuesRef<*>?): Int = memScoped { SetRenderingDevice(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa116ff71u, 0xf8bfu, 0x4c8au, 0x9c9870779a32a9c8uL)
    }
}

interface ICompositionGraphicsDeviceInteropImpl {
    fun GetRenderingDevice(value0: COpaquePointer?): Int
    fun SetRenderingDevice(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa116ff71u, 0xf8bfu, 0x4c8au, 0x9c9870779a32a9c8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa116ff71u, 0xf8bfu, 0x4c8au, 0x9c9870779a32a9c8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICompositionGraphicsDeviceInteropImpl).GetRenderingDevice(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICompositionGraphicsDeviceInteropImpl).SetRenderingDevice(a0) } },
            ))
        }
    }
}

private fun abiICompositionTextureInterop_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class ICompositionTextureInterop(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetAvailableFence(fenceValue: CPointer<*>?, iid: CPointer<*>?, availableFence: CPointer<*>?): Int = checkHresult(abiICompositionTextureInterop_3(ptr, fenceValue, iid, availableFence))
    fun GetAvailableFence(fenceValue: CValuesRef<*>?, iid: CValuesRef<*>?, availableFence: CValuesRef<*>?): Int = memScoped { GetAvailableFence(fenceValue?.getPointer(this), iid?.getPointer(this), availableFence?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd528a265u, 0xf0a5u, 0x422fu, 0xa39def62d7cd1cc4uL)
    }
}

interface ICompositionTextureInteropImpl {
    fun GetAvailableFence(fenceValue: COpaquePointer?, iid: COpaquePointer?, availableFence: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd528a265u, 0xf0a5u, 0x422fu, 0xa39def62d7cd1cc4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd528a265u, 0xf0a5u, 0x422fu, 0xa39def62d7cd1cc4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICompositionTextureInteropImpl).GetAvailableFence(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiICompositorDesktopInterop_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiICompositorDesktopInterop_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ICompositorDesktopInterop(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateDesktopWindowTarget(hwndTarget: CPointer<*>?, isTopmost: Int, result: CPointer<*>?): Int = checkHresult(abiICompositorDesktopInterop_3(ptr, hwndTarget, isTopmost, result))
    fun CreateDesktopWindowTarget(hwndTarget: CValuesRef<*>?, isTopmost: Int, result: CValuesRef<*>?): Int = memScoped { CreateDesktopWindowTarget(hwndTarget?.getPointer(this), isTopmost, result?.getPointer(this)) }
    fun EnsureOnThread(threadId: UInt): Int = checkHresult(abiICompositorDesktopInterop_4(ptr, threadId))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29e691fau, 0x4567u, 0x4dcau, 0xb319d0f207eb6807uL)
    }
}

interface ICompositorDesktopInteropImpl {
    fun CreateDesktopWindowTarget(hwndTarget: COpaquePointer?, isTopmost: Int, result: COpaquePointer?): Int
    fun EnsureOnThread(threadId: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29e691fau, 0x4567u, 0x4dcau, 0xb319d0f207eb6807uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x29e691fau, 0x4567u, 0x4dcau, 0xb319d0f207eb6807uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ICompositorDesktopInteropImpl).CreateDesktopWindowTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICompositorDesktopInteropImpl).EnsureOnThread(a0) } },
            ))
        }
    }
}

private fun abiICompositorInterop_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICompositorInterop_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICompositorInterop_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ICompositorInterop(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateCompositionSurfaceForHandle(swapChain: CPointer<*>?, result: CPointer<*>?): Int = checkHresult(abiICompositorInterop_3(ptr, swapChain, result))
    fun CreateCompositionSurfaceForHandle(swapChain: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { CreateCompositionSurfaceForHandle(swapChain?.getPointer(this), result?.getPointer(this)) }
    fun CreateCompositionSurfaceForSwapChain(swapChain: CPointer<*>?, result: CPointer<*>?): Int = checkHresult(abiICompositorInterop_4(ptr, swapChain, result))
    fun CreateCompositionSurfaceForSwapChain(swapChain: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { CreateCompositionSurfaceForSwapChain(swapChain?.getPointer(this), result?.getPointer(this)) }
    fun CreateGraphicsDevice(renderingDevice: CPointer<*>?, result: CPointer<*>?): Int = checkHresult(abiICompositorInterop_5(ptr, renderingDevice, result))
    fun CreateGraphicsDevice(renderingDevice: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { CreateGraphicsDevice(renderingDevice?.getPointer(this), result?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x25297d5cu, 0x3ad4u, 0x4c9cu, 0xb5cfe36a38512330uL)
    }
}

interface ICompositorInteropImpl {
    fun CreateCompositionSurfaceForHandle(swapChain: COpaquePointer?, result: COpaquePointer?): Int
    fun CreateCompositionSurfaceForSwapChain(swapChain: COpaquePointer?, result: COpaquePointer?): Int
    fun CreateGraphicsDevice(renderingDevice: COpaquePointer?, result: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x25297d5cu, 0x3ad4u, 0x4c9cu, 0xb5cfe36a38512330uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x25297d5cu, 0x3ad4u, 0x4c9cu, 0xb5cfe36a38512330uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICompositorInteropImpl).CreateCompositionSurfaceForHandle(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICompositorInteropImpl).CreateCompositionSurfaceForSwapChain(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICompositorInteropImpl).CreateGraphicsDevice(a0, a1) } },
            ))
        }
    }
}

private fun abiICompositorInterop2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICompositorInterop2_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ICompositorInterop2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CheckCompositionTextureSupport(renderingDevice: CPointer<*>?, supportsCompositionTextures: CPointer<*>?): Int = checkHresult(abiICompositorInterop2_3(ptr, renderingDevice, supportsCompositionTextures))
    fun CheckCompositionTextureSupport(renderingDevice: CValuesRef<*>?, supportsCompositionTextures: CValuesRef<*>?): Int = memScoped { CheckCompositionTextureSupport(renderingDevice?.getPointer(this), supportsCompositionTextures?.getPointer(this)) }
    fun CreateCompositionTexture(d3dTexture: CPointer<*>?, compositionTexture: CPointer<*>?): Int = checkHresult(abiICompositorInterop2_4(ptr, d3dTexture, compositionTexture))
    fun CreateCompositionTexture(d3dTexture: CValuesRef<*>?, compositionTexture: CValuesRef<*>?): Int = memScoped { CreateCompositionTexture(d3dTexture?.getPointer(this), compositionTexture?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd3eef34cu, 0x667u, 0x4afcu, 0x8d13867607b0fe91uL)
    }
}

interface ICompositorInterop2Impl {
    fun CheckCompositionTextureSupport(renderingDevice: COpaquePointer?, supportsCompositionTextures: COpaquePointer?): Int
    fun CreateCompositionTexture(d3dTexture: COpaquePointer?, compositionTexture: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd3eef34cu, 0x667u, 0x4afcu, 0x8d13867607b0fe91uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd3eef34cu, 0x667u, 0x4afcu, 0x8d13867607b0fe91uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICompositorInterop2Impl).CheckCompositionTextureSupport(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICompositorInterop2Impl).CreateCompositionTexture(a0, a1) } },
            ))
        }
    }
}

private fun abiIDesktopWindowTargetInterop_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDesktopWindowTargetInterop(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Hwnd(value0: CPointer<*>?): Int = checkHresult(abiIDesktopWindowTargetInterop_3(ptr, value0))
    fun get_Hwnd(value0: CValuesRef<*>?): Int = memScoped { get_Hwnd(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x35dbf59eu, 0xe3f9u, 0x45b0u, 0x81e7fe75f4145dc9uL)
    }
}

interface IDesktopWindowTargetInteropImpl {
    fun get_Hwnd(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x35dbf59eu, 0xe3f9u, 0x45b0u, 0x81e7fe75f4145dc9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x35dbf59eu, 0xe3f9u, 0x45b0u, 0x81e7fe75f4145dc9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDesktopWindowTargetInteropImpl).get_Hwnd(a0) } },
            ))
        }
    }
}

private fun abiIVisualInteractionSourceInterop_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVisualInteractionSourceInterop(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun TryRedirectForManipulation(pointerInfo: CPointer<*>?): Int = checkHresult(abiIVisualInteractionSourceInterop_3(ptr, pointerInfo))
    fun TryRedirectForManipulation(pointerInfo: CValuesRef<*>?): Int = memScoped { TryRedirectForManipulation(pointerInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11f62cd1u, 0x2f9du, 0x42d3u, 0xb05fd6790d9e9f8euL)
    }
}

interface IVisualInteractionSourceInteropImpl {
    fun TryRedirectForManipulation(pointerInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11f62cd1u, 0x2f9du, 0x42d3u, 0xb05fd6790d9e9f8euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x11f62cd1u, 0x2f9du, 0x42d3u, 0xb05fd6790d9e9f8euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVisualInteractionSourceInteropImpl).TryRedirectForManipulation(a0) } },
            ))
        }
    }
}

