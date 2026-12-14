@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.graphics.direct3d9on12

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(2)

const val MAX_D3D9ON12_QUEUES: UInt = 0x2u

fun Direct3DCreate9On12Ex(SDKVersion: UInt, pOverrideList: CPointer<*>?, NumOverrideEntries: UInt, ppOutputInterface: CPointer<*>?): Int = proc(procs, 0, "d3d9.dll", "Direct3DCreate9On12Ex").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(SDKVersion.toInt(), address(pOverrideList), NumOverrideEntries.toInt(), address(ppOutputInterface))

fun Direct3DCreate9On12Ex(SDKVersion: UInt, pOverrideList: CValuesRef<*>?, NumOverrideEntries: UInt, ppOutputInterface: CValuesRef<*>?): Int = memScoped { Direct3DCreate9On12Ex(SDKVersion, pOverrideList?.getPointer(this), NumOverrideEntries, ppOutputInterface?.getPointer(this)) }

fun Direct3DCreate9On12(SDKVersion: UInt, pOverrideList: CPointer<*>?, NumOverrideEntries: UInt): COpaquePointer? = proc(procs, 1, "d3d9.dll", "Direct3DCreate9On12").toCPointer<CFunction<(Int, Long, Int) -> Long>>()!!(SDKVersion.toInt(), address(pOverrideList), NumOverrideEntries.toInt()).toCPointer<COpaque>()

fun Direct3DCreate9On12(SDKVersion: UInt, pOverrideList: CValuesRef<*>?, NumOverrideEntries: UInt): COpaquePointer? = memScoped { Direct3DCreate9On12(SDKVersion, pOverrideList?.getPointer(this), NumOverrideEntries) }

class D3D9ON12_ARGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Enable9On12: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var pD3D12Device: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val ppD3D12Queues: CPointer<COpaquePointerVar> get() = arrayMemberAt(16L)
    var NumQueues: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var NodeMask: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

private fun abiIDirect3DDevice9On12_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDirect3DDevice9On12_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIDirect3DDevice9On12_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

open class IDirect3DDevice9On12(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetD3D12Device(riid: CPointer<*>?, ppvDevice: CPointer<*>?): Int = checkHresult(abiIDirect3DDevice9On12_3(ptr, riid, ppvDevice))
    fun GetD3D12Device(riid: CValuesRef<*>?, ppvDevice: CValuesRef<*>?): Int = memScoped { GetD3D12Device(riid?.getPointer(this), ppvDevice?.getPointer(this)) }
    fun UnwrapUnderlyingResource(pResource: CPointer<*>?, pCommandQueue: CPointer<*>?, riid: CPointer<*>?, ppvResource12: CPointer<*>?): Int = checkHresult(abiIDirect3DDevice9On12_4(ptr, pResource, pCommandQueue, riid, ppvResource12))
    fun UnwrapUnderlyingResource(pResource: CValuesRef<*>?, pCommandQueue: CValuesRef<*>?, riid: CValuesRef<*>?, ppvResource12: CValuesRef<*>?): Int = memScoped { UnwrapUnderlyingResource(pResource?.getPointer(this), pCommandQueue?.getPointer(this), riid?.getPointer(this), ppvResource12?.getPointer(this)) }
    fun ReturnUnderlyingResource(pResource: CPointer<*>?, NumSync: UInt, pSignalValues: CPointer<*>?, ppFences: CPointer<*>?): Int = checkHresult(abiIDirect3DDevice9On12_5(ptr, pResource, NumSync, pSignalValues, ppFences))
    fun ReturnUnderlyingResource(pResource: CValuesRef<*>?, NumSync: UInt, pSignalValues: CValuesRef<*>?, ppFences: CValuesRef<*>?): Int = memScoped { ReturnUnderlyingResource(pResource?.getPointer(this), NumSync, pSignalValues?.getPointer(this), ppFences?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7fda234u, 0xb589u, 0x4049u, 0x940d8878977531c8uL)
    }
}

interface IDirect3DDevice9On12Impl {
    fun GetD3D12Device(riid: COpaquePointer?, ppvDevice: COpaquePointer?): Int
    fun UnwrapUnderlyingResource(pResource: COpaquePointer?, pCommandQueue: COpaquePointer?, riid: COpaquePointer?, ppvResource12: COpaquePointer?): Int
    fun ReturnUnderlyingResource(pResource: COpaquePointer?, NumSync: UInt, pSignalValues: COpaquePointer?, ppFences: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7fda234u, 0xb589u, 0x4049u, 0x940d8878977531c8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe7fda234u, 0xb589u, 0x4049u, 0x940d8878977531c8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirect3DDevice9On12Impl).GetD3D12Device(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDirect3DDevice9On12Impl).UnwrapUnderlyingResource(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDirect3DDevice9On12Impl).ReturnUnderlyingResource(a0, a1, a2, a3) } },
            ))
        }
    }
}

