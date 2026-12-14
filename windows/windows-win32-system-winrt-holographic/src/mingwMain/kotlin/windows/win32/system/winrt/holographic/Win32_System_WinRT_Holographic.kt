@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.winrt.holographic

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIHolographicCameraInterop_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIHolographicCameraInterop_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIHolographicCameraInterop_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHolographicCameraInterop_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: ULong): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toLong())

private fun abiIHolographicCameraInterop_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IHolographicCameraInterop(ptr: COpaquePointer) : windows.win32.system.winrt.IInspectable(ptr) {
    fun CreateDirect3D12BackBufferResource(pDevice: CPointer<*>?, pTexture2DDesc: CPointer<*>?, ppCreatedTexture2DResource: CPointer<*>?): Int = checkHresult(abiIHolographicCameraInterop_6(ptr, pDevice, pTexture2DDesc, ppCreatedTexture2DResource))
    fun CreateDirect3D12BackBufferResource(pDevice: CValuesRef<*>?, pTexture2DDesc: CValuesRef<*>?, ppCreatedTexture2DResource: CValuesRef<*>?): Int = memScoped { CreateDirect3D12BackBufferResource(pDevice?.getPointer(this), pTexture2DDesc?.getPointer(this), ppCreatedTexture2DResource?.getPointer(this)) }
    fun CreateDirect3D12HardwareProtectedBackBufferResource(pDevice: CPointer<*>?, pTexture2DDesc: CPointer<*>?, pProtectedResourceSession: CPointer<*>?, ppCreatedTexture2DResource: CPointer<*>?): Int = checkHresult(abiIHolographicCameraInterop_7(ptr, pDevice, pTexture2DDesc, pProtectedResourceSession, ppCreatedTexture2DResource))
    fun CreateDirect3D12HardwareProtectedBackBufferResource(pDevice: CValuesRef<*>?, pTexture2DDesc: CValuesRef<*>?, pProtectedResourceSession: CValuesRef<*>?, ppCreatedTexture2DResource: CValuesRef<*>?): Int = memScoped { CreateDirect3D12HardwareProtectedBackBufferResource(pDevice?.getPointer(this), pTexture2DDesc?.getPointer(this), pProtectedResourceSession?.getPointer(this), ppCreatedTexture2DResource?.getPointer(this)) }
    fun AcquireDirect3D12BufferResource(pResourceToAcquire: CPointer<*>?, pCommandQueue: CPointer<*>?): Int = checkHresult(abiIHolographicCameraInterop_8(ptr, pResourceToAcquire, pCommandQueue))
    fun AcquireDirect3D12BufferResource(pResourceToAcquire: CValuesRef<*>?, pCommandQueue: CValuesRef<*>?): Int = memScoped { AcquireDirect3D12BufferResource(pResourceToAcquire?.getPointer(this), pCommandQueue?.getPointer(this)) }
    fun AcquireDirect3D12BufferResourceWithTimeout(pResourceToAcquire: CPointer<*>?, pCommandQueue: CPointer<*>?, duration: ULong): Int = checkHresult(abiIHolographicCameraInterop_9(ptr, pResourceToAcquire, pCommandQueue, duration))
    fun AcquireDirect3D12BufferResourceWithTimeout(pResourceToAcquire: CValuesRef<*>?, pCommandQueue: CValuesRef<*>?, duration: ULong): Int = memScoped { AcquireDirect3D12BufferResourceWithTimeout(pResourceToAcquire?.getPointer(this), pCommandQueue?.getPointer(this), duration) }
    fun UnacquireDirect3D12BufferResource(pResourceToUnacquire: CPointer<*>?): Int = checkHresult(abiIHolographicCameraInterop_10(ptr, pResourceToUnacquire))
    fun UnacquireDirect3D12BufferResource(pResourceToUnacquire: CValuesRef<*>?): Int = memScoped { UnacquireDirect3D12BufferResource(pResourceToUnacquire?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7cc1f9c5u, 0x6d02u, 0x41fau, 0x9500e1809eb48eecuL)
    }
}

interface IHolographicCameraInteropImpl : windows.win32.system.winrt.IInspectableImpl {
    fun CreateDirect3D12BackBufferResource(pDevice: COpaquePointer?, pTexture2DDesc: COpaquePointer?, ppCreatedTexture2DResource: COpaquePointer?): Int
    fun CreateDirect3D12HardwareProtectedBackBufferResource(pDevice: COpaquePointer?, pTexture2DDesc: COpaquePointer?, pProtectedResourceSession: COpaquePointer?, ppCreatedTexture2DResource: COpaquePointer?): Int
    fun AcquireDirect3D12BufferResource(pResourceToAcquire: COpaquePointer?, pCommandQueue: COpaquePointer?): Int
    fun AcquireDirect3D12BufferResourceWithTimeout(pResourceToAcquire: COpaquePointer?, pCommandQueue: COpaquePointer?, duration: ULong): Int
    fun UnacquireDirect3D12BufferResource(pResourceToUnacquire: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7cc1f9c5u, 0x6d02u, 0x41fau, 0x9500e1809eb48eecuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7cc1f9c5u, 0x6d02u, 0x41fau, 0x9500e1809eb48eecuL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IHolographicCameraInteropImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHolographicCameraInteropImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHolographicCameraInteropImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IHolographicCameraInteropImpl).CreateDirect3D12BackBufferResource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IHolographicCameraInteropImpl).CreateDirect3D12HardwareProtectedBackBufferResource(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IHolographicCameraInteropImpl).AcquireDirect3D12BufferResource(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: ULong -> implemented(self) { (it as IHolographicCameraInteropImpl).AcquireDirect3D12BufferResourceWithTimeout(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHolographicCameraInteropImpl).UnacquireDirect3D12BufferResource(a0) } },
            ))
        }
    }
}

private fun abiIHolographicCameraRenderingParametersInterop_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: ULong): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toLong())

private fun abiIHolographicCameraRenderingParametersInterop_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: ULong, a3: CPointer<*>?, a4: CPointer<*>?, a5: ULong): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toLong(), address(a3), address(a4), a5.toLong())

open class IHolographicCameraRenderingParametersInterop(ptr: COpaquePointer) : windows.win32.system.winrt.IInspectable(ptr) {
    fun CommitDirect3D12Resource(pColorResourceToCommit: CPointer<*>?, pColorResourceFence: CPointer<*>?, colorResourceFenceSignalValue: ULong): Int = checkHresult(abiIHolographicCameraRenderingParametersInterop_6(ptr, pColorResourceToCommit, pColorResourceFence, colorResourceFenceSignalValue))
    fun CommitDirect3D12Resource(pColorResourceToCommit: CValuesRef<*>?, pColorResourceFence: CValuesRef<*>?, colorResourceFenceSignalValue: ULong): Int = memScoped { CommitDirect3D12Resource(pColorResourceToCommit?.getPointer(this), pColorResourceFence?.getPointer(this), colorResourceFenceSignalValue) }
    fun CommitDirect3D12ResourceWithDepthData(pColorResourceToCommit: CPointer<*>?, pColorResourceFence: CPointer<*>?, colorResourceFenceSignalValue: ULong, pDepthResourceToCommit: CPointer<*>?, pDepthResourceFence: CPointer<*>?, depthResourceFenceSignalValue: ULong): Int = checkHresult(abiIHolographicCameraRenderingParametersInterop_7(ptr, pColorResourceToCommit, pColorResourceFence, colorResourceFenceSignalValue, pDepthResourceToCommit, pDepthResourceFence, depthResourceFenceSignalValue))
    fun CommitDirect3D12ResourceWithDepthData(pColorResourceToCommit: CValuesRef<*>?, pColorResourceFence: CValuesRef<*>?, colorResourceFenceSignalValue: ULong, pDepthResourceToCommit: CValuesRef<*>?, pDepthResourceFence: CValuesRef<*>?, depthResourceFenceSignalValue: ULong): Int = memScoped { CommitDirect3D12ResourceWithDepthData(pColorResourceToCommit?.getPointer(this), pColorResourceFence?.getPointer(this), colorResourceFenceSignalValue, pDepthResourceToCommit?.getPointer(this), pDepthResourceFence?.getPointer(this), depthResourceFenceSignalValue) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf75b68d6u, 0xd1fdu, 0x4707u, 0xaafdfa6f4c0e3bf4uL)
    }
}

interface IHolographicCameraRenderingParametersInteropImpl : windows.win32.system.winrt.IInspectableImpl {
    fun CommitDirect3D12Resource(pColorResourceToCommit: COpaquePointer?, pColorResourceFence: COpaquePointer?, colorResourceFenceSignalValue: ULong): Int
    fun CommitDirect3D12ResourceWithDepthData(pColorResourceToCommit: COpaquePointer?, pColorResourceFence: COpaquePointer?, colorResourceFenceSignalValue: ULong, pDepthResourceToCommit: COpaquePointer?, pDepthResourceFence: COpaquePointer?, depthResourceFenceSignalValue: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf75b68d6u, 0xd1fdu, 0x4707u, 0xaafdfa6f4c0e3bf4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf75b68d6u, 0xd1fdu, 0x4707u, 0xaafdfa6f4c0e3bf4uL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IHolographicCameraRenderingParametersInteropImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHolographicCameraRenderingParametersInteropImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHolographicCameraRenderingParametersInteropImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: ULong -> implemented(self) { (it as IHolographicCameraRenderingParametersInteropImpl).CommitDirect3D12Resource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: ULong, a3: COpaquePointer?, a4: COpaquePointer?, a5: ULong -> implemented(self) { (it as IHolographicCameraRenderingParametersInteropImpl).CommitDirect3D12ResourceWithDepthData(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIHolographicQuadLayerInterop_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIHolographicQuadLayerInterop_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIHolographicQuadLayerInterop_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHolographicQuadLayerInterop_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: ULong): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toLong())

private fun abiIHolographicQuadLayerInterop_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IHolographicQuadLayerInterop(ptr: COpaquePointer) : windows.win32.system.winrt.IInspectable(ptr) {
    fun CreateDirect3D12ContentBufferResource(pDevice: CPointer<*>?, pTexture2DDesc: CPointer<*>?, ppTexture2DResource: CPointer<*>?): Int = checkHresult(abiIHolographicQuadLayerInterop_6(ptr, pDevice, pTexture2DDesc, ppTexture2DResource))
    fun CreateDirect3D12ContentBufferResource(pDevice: CValuesRef<*>?, pTexture2DDesc: CValuesRef<*>?, ppTexture2DResource: CValuesRef<*>?): Int = memScoped { CreateDirect3D12ContentBufferResource(pDevice?.getPointer(this), pTexture2DDesc?.getPointer(this), ppTexture2DResource?.getPointer(this)) }
    fun CreateDirect3D12HardwareProtectedContentBufferResource(pDevice: CPointer<*>?, pTexture2DDesc: CPointer<*>?, pProtectedResourceSession: CPointer<*>?, ppCreatedTexture2DResource: CPointer<*>?): Int = checkHresult(abiIHolographicQuadLayerInterop_7(ptr, pDevice, pTexture2DDesc, pProtectedResourceSession, ppCreatedTexture2DResource))
    fun CreateDirect3D12HardwareProtectedContentBufferResource(pDevice: CValuesRef<*>?, pTexture2DDesc: CValuesRef<*>?, pProtectedResourceSession: CValuesRef<*>?, ppCreatedTexture2DResource: CValuesRef<*>?): Int = memScoped { CreateDirect3D12HardwareProtectedContentBufferResource(pDevice?.getPointer(this), pTexture2DDesc?.getPointer(this), pProtectedResourceSession?.getPointer(this), ppCreatedTexture2DResource?.getPointer(this)) }
    fun AcquireDirect3D12BufferResource(pResourceToAcquire: CPointer<*>?, pCommandQueue: CPointer<*>?): Int = checkHresult(abiIHolographicQuadLayerInterop_8(ptr, pResourceToAcquire, pCommandQueue))
    fun AcquireDirect3D12BufferResource(pResourceToAcquire: CValuesRef<*>?, pCommandQueue: CValuesRef<*>?): Int = memScoped { AcquireDirect3D12BufferResource(pResourceToAcquire?.getPointer(this), pCommandQueue?.getPointer(this)) }
    fun AcquireDirect3D12BufferResourceWithTimeout(pResourceToAcquire: CPointer<*>?, pCommandQueue: CPointer<*>?, duration: ULong): Int = checkHresult(abiIHolographicQuadLayerInterop_9(ptr, pResourceToAcquire, pCommandQueue, duration))
    fun AcquireDirect3D12BufferResourceWithTimeout(pResourceToAcquire: CValuesRef<*>?, pCommandQueue: CValuesRef<*>?, duration: ULong): Int = memScoped { AcquireDirect3D12BufferResourceWithTimeout(pResourceToAcquire?.getPointer(this), pCommandQueue?.getPointer(this), duration) }
    fun UnacquireDirect3D12BufferResource(pResourceToUnacquire: CPointer<*>?): Int = checkHresult(abiIHolographicQuadLayerInterop_10(ptr, pResourceToUnacquire))
    fun UnacquireDirect3D12BufferResource(pResourceToUnacquire: CValuesRef<*>?): Int = memScoped { UnacquireDirect3D12BufferResource(pResourceToUnacquire?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcfa688f0u, 0x639eu, 0x4a47u, 0x83d76b7f5ebf7feduL)
    }
}

interface IHolographicQuadLayerInteropImpl : windows.win32.system.winrt.IInspectableImpl {
    fun CreateDirect3D12ContentBufferResource(pDevice: COpaquePointer?, pTexture2DDesc: COpaquePointer?, ppTexture2DResource: COpaquePointer?): Int
    fun CreateDirect3D12HardwareProtectedContentBufferResource(pDevice: COpaquePointer?, pTexture2DDesc: COpaquePointer?, pProtectedResourceSession: COpaquePointer?, ppCreatedTexture2DResource: COpaquePointer?): Int
    fun AcquireDirect3D12BufferResource(pResourceToAcquire: COpaquePointer?, pCommandQueue: COpaquePointer?): Int
    fun AcquireDirect3D12BufferResourceWithTimeout(pResourceToAcquire: COpaquePointer?, pCommandQueue: COpaquePointer?, duration: ULong): Int
    fun UnacquireDirect3D12BufferResource(pResourceToUnacquire: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcfa688f0u, 0x639eu, 0x4a47u, 0x83d76b7f5ebf7feduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcfa688f0u, 0x639eu, 0x4a47u, 0x83d76b7f5ebf7feduL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IHolographicQuadLayerInteropImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHolographicQuadLayerInteropImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHolographicQuadLayerInteropImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IHolographicQuadLayerInteropImpl).CreateDirect3D12ContentBufferResource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IHolographicQuadLayerInteropImpl).CreateDirect3D12HardwareProtectedContentBufferResource(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IHolographicQuadLayerInteropImpl).AcquireDirect3D12BufferResource(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: ULong -> implemented(self) { (it as IHolographicQuadLayerInteropImpl).AcquireDirect3D12BufferResourceWithTimeout(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHolographicQuadLayerInteropImpl).UnacquireDirect3D12BufferResource(a0) } },
            ))
        }
    }
}

private fun abiIHolographicQuadLayerUpdateParametersInterop_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: ULong): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toLong())

open class IHolographicQuadLayerUpdateParametersInterop(ptr: COpaquePointer) : windows.win32.system.winrt.IInspectable(ptr) {
    fun CommitDirect3D12Resource(pColorResourceToCommit: CPointer<*>?, pColorResourceFence: CPointer<*>?, colorResourceFenceSignalValue: ULong): Int = checkHresult(abiIHolographicQuadLayerUpdateParametersInterop_6(ptr, pColorResourceToCommit, pColorResourceFence, colorResourceFenceSignalValue))
    fun CommitDirect3D12Resource(pColorResourceToCommit: CValuesRef<*>?, pColorResourceFence: CValuesRef<*>?, colorResourceFenceSignalValue: ULong): Int = memScoped { CommitDirect3D12Resource(pColorResourceToCommit?.getPointer(this), pColorResourceFence?.getPointer(this), colorResourceFenceSignalValue) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5f549cdu, 0xc909u, 0x444fu, 0x88097cc18a9c8920uL)
    }
}

interface IHolographicQuadLayerUpdateParametersInteropImpl : windows.win32.system.winrt.IInspectableImpl {
    fun CommitDirect3D12Resource(pColorResourceToCommit: COpaquePointer?, pColorResourceFence: COpaquePointer?, colorResourceFenceSignalValue: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5f549cdu, 0xc909u, 0x444fu, 0x88097cc18a9c8920uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe5f549cdu, 0xc909u, 0x444fu, 0x88097cc18a9c8920uL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IHolographicQuadLayerUpdateParametersInteropImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHolographicQuadLayerUpdateParametersInteropImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHolographicQuadLayerUpdateParametersInteropImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: ULong -> implemented(self) { (it as IHolographicQuadLayerUpdateParametersInteropImpl).CommitDirect3D12Resource(a0, a1, a2) } },
            ))
        }
    }
}

