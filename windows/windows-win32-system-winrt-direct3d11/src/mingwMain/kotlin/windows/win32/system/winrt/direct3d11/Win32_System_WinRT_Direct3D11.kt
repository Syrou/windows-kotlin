@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.winrt.direct3d11

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(2)

fun CreateDirect3D11DeviceFromDXGIDevice(dxgiDevice: CPointer<*>?, graphicsDevice: CPointer<*>?): Int = proc(procs, 0, "d3d11.dll", "CreateDirect3D11DeviceFromDXGIDevice").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(dxgiDevice), address(graphicsDevice))

fun CreateDirect3D11DeviceFromDXGIDevice(dxgiDevice: CValuesRef<*>?, graphicsDevice: CValuesRef<*>?): Int = memScoped { CreateDirect3D11DeviceFromDXGIDevice(dxgiDevice?.getPointer(this), graphicsDevice?.getPointer(this)) }

fun CreateDirect3D11SurfaceFromDXGISurface(dgxiSurface: CPointer<*>?, graphicsSurface: CPointer<*>?): Int = proc(procs, 1, "d3d11.dll", "CreateDirect3D11SurfaceFromDXGISurface").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(dgxiSurface), address(graphicsSurface))

fun CreateDirect3D11SurfaceFromDXGISurface(dgxiSurface: CValuesRef<*>?, graphicsSurface: CValuesRef<*>?): Int = memScoped { CreateDirect3D11SurfaceFromDXGISurface(dgxiSurface?.getPointer(this), graphicsSurface?.getPointer(this)) }

private fun abiIDirect3DDxgiInterfaceAccess_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDirect3DDxgiInterfaceAccess(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetInterface(iid: CPointer<*>?, p: CPointer<*>?): Int = checkHresult(abiIDirect3DDxgiInterfaceAccess_3(ptr, iid, p))
    fun GetInterface(iid: CValuesRef<*>?, p: CValuesRef<*>?): Int = memScoped { GetInterface(iid?.getPointer(this), p?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9b3d012u, 0x3df2u, 0x4ee3u, 0xb8d18695f457d3c1uL)
    }
}

interface IDirect3DDxgiInterfaceAccessImpl {
    fun GetInterface(iid: COpaquePointer?, p: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9b3d012u, 0x3df2u, 0x4ee3u, 0xb8d18695f457d3c1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa9b3d012u, 0x3df2u, 0x4ee3u, 0xb8d18695f457d3c1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirect3DDxgiInterfaceAccessImpl).GetInterface(a0, a1) } },
            ))
        }
    }
}

