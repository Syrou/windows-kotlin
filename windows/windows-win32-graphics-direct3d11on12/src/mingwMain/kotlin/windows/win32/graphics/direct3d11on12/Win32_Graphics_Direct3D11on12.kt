@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.graphics.direct3d11on12

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(1)

fun D3D11On12CreateDevice(pDevice: CPointer<*>?, Flags: UInt, pFeatureLevels: CPointer<*>?, FeatureLevels: UInt, ppCommandQueues: CPointer<*>?, NumQueues: UInt, NodeMask: UInt, ppDevice: CPointer<*>?, ppImmediateContext: CPointer<*>?, pChosenFeatureLevel: CPointer<*>?): Int = proc(procs, 0, "d3d11.dll", "D3D11On12CreateDevice").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(pDevice), Flags.toInt(), address(pFeatureLevels), FeatureLevels.toInt(), address(ppCommandQueues), NumQueues.toInt(), NodeMask.toInt(), address(ppDevice), address(ppImmediateContext), address(pChosenFeatureLevel))

fun D3D11On12CreateDevice(pDevice: CValuesRef<*>?, Flags: UInt, pFeatureLevels: CValuesRef<*>?, FeatureLevels: UInt, ppCommandQueues: CValuesRef<*>?, NumQueues: UInt, NodeMask: UInt, ppDevice: CValuesRef<*>?, ppImmediateContext: CValuesRef<*>?, pChosenFeatureLevel: CValuesRef<*>?): Int = memScoped { D3D11On12CreateDevice(pDevice?.getPointer(this), Flags, pFeatureLevels?.getPointer(this), FeatureLevels, ppCommandQueues?.getPointer(this), NumQueues, NodeMask, ppDevice?.getPointer(this), ppImmediateContext?.getPointer(this), pChosenFeatureLevel?.getPointer(this)) }

class D3D11_RESOURCE_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var BindFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MiscFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var CPUAccessFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var StructureByteStride: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

private fun abiID3D11On12Device_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3, address(a4), address(a5))

private fun abiID3D11On12Device_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Unit = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(self), address(a0), a1.toInt())

private fun abiID3D11On12Device_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Unit = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(self), address(a0), a1.toInt())

open class ID3D11On12Device(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateWrappedResource(pResource12: CPointer<*>?, pFlags11: CPointer<*>?, InState: Int, OutState: Int, riid: CPointer<*>?, ppResource11: CPointer<*>?): Int = checkHresult(abiID3D11On12Device_3(ptr, pResource12, pFlags11, InState, OutState, riid, ppResource11))
    fun CreateWrappedResource(pResource12: CValuesRef<*>?, pFlags11: CValuesRef<*>?, InState: Int, OutState: Int, riid: CValuesRef<*>?, ppResource11: CValuesRef<*>?): Int = memScoped { CreateWrappedResource(pResource12?.getPointer(this), pFlags11?.getPointer(this), InState, OutState, riid?.getPointer(this), ppResource11?.getPointer(this)) }
    fun ReleaseWrappedResources(ppResources: CPointer<*>?, NumResources: UInt): Unit = abiID3D11On12Device_4(ptr, ppResources, NumResources)
    fun ReleaseWrappedResources(ppResources: CValuesRef<*>?, NumResources: UInt): Unit = memScoped { ReleaseWrappedResources(ppResources?.getPointer(this), NumResources) }
    fun AcquireWrappedResources(ppResources: CPointer<*>?, NumResources: UInt): Unit = abiID3D11On12Device_5(ptr, ppResources, NumResources)
    fun AcquireWrappedResources(ppResources: CValuesRef<*>?, NumResources: UInt): Unit = memScoped { AcquireWrappedResources(ppResources?.getPointer(this), NumResources) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85611e73u, 0x70a9u, 0x490eu, 0x9614a9e302777904uL)
    }
}

interface ID3D11On12DeviceImpl {
    fun CreateWrappedResource(pResource12: COpaquePointer?, pFlags11: COpaquePointer?, InState: Int, OutState: Int, riid: COpaquePointer?, ppResource11: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85611e73u, 0x70a9u, 0x490eu, 0x9614a9e302777904uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x85611e73u, 0x70a9u, 0x490eu, 0x9614a9e302777904uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ID3D11On12DeviceImpl).CreateWrappedResource(a0, a1, a2, a3, a4, a5) } },
                null,
                null,
            ))
        }
    }
}

private fun abiID3D11On12Device1_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ID3D11On12Device1(ptr: COpaquePointer) : ID3D11On12Device(ptr) {
    fun GetD3D12Device(riid: CPointer<*>?, ppvDevice: CPointer<*>?): Int = checkHresult(abiID3D11On12Device1_6(ptr, riid, ppvDevice))
    fun GetD3D12Device(riid: CValuesRef<*>?, ppvDevice: CValuesRef<*>?): Int = memScoped { GetD3D12Device(riid?.getPointer(this), ppvDevice?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbdb64df4u, 0xea2fu, 0x4c70u, 0xb861aaab1258bb5duL)
    }
}

interface ID3D11On12Device1Impl : ID3D11On12DeviceImpl {
    fun GetD3D12Device(riid: COpaquePointer?, ppvDevice: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbdb64df4u, 0xea2fu, 0x4c70u, 0xb861aaab1258bb5duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbdb64df4u, 0xea2fu, 0x4c70u, 0xb861aaab1258bb5duL), guidOf(0x85611e73u, 0x70a9u, 0x490eu, 0x9614a9e302777904uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ID3D11On12Device1Impl).CreateWrappedResource(a0, a1, a2, a3, a4, a5) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D11On12Device1Impl).GetD3D12Device(a0, a1) } },
            ))
        }
    }
}

private fun abiID3D11On12Device2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiID3D11On12Device2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

open class ID3D11On12Device2(ptr: COpaquePointer) : ID3D11On12Device1(ptr) {
    fun UnwrapUnderlyingResource(pResource11: CPointer<*>?, pCommandQueue: CPointer<*>?, riid: CPointer<*>?, ppvResource12: CPointer<*>?): Int = checkHresult(abiID3D11On12Device2_7(ptr, pResource11, pCommandQueue, riid, ppvResource12))
    fun UnwrapUnderlyingResource(pResource11: CValuesRef<*>?, pCommandQueue: CValuesRef<*>?, riid: CValuesRef<*>?, ppvResource12: CValuesRef<*>?): Int = memScoped { UnwrapUnderlyingResource(pResource11?.getPointer(this), pCommandQueue?.getPointer(this), riid?.getPointer(this), ppvResource12?.getPointer(this)) }
    fun ReturnUnderlyingResource(pResource11: CPointer<*>?, NumSync: UInt, pSignalValues: CPointer<*>?, ppFences: CPointer<*>?): Int = checkHresult(abiID3D11On12Device2_8(ptr, pResource11, NumSync, pSignalValues, ppFences))
    fun ReturnUnderlyingResource(pResource11: CValuesRef<*>?, NumSync: UInt, pSignalValues: CValuesRef<*>?, ppFences: CValuesRef<*>?): Int = memScoped { ReturnUnderlyingResource(pResource11?.getPointer(this), NumSync, pSignalValues?.getPointer(this), ppFences?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc90f331u, 0x4740u, 0x43fau, 0x866e67f12cb58223uL)
    }
}

interface ID3D11On12Device2Impl : ID3D11On12Device1Impl {
    fun UnwrapUnderlyingResource(pResource11: COpaquePointer?, pCommandQueue: COpaquePointer?, riid: COpaquePointer?, ppvResource12: COpaquePointer?): Int
    fun ReturnUnderlyingResource(pResource11: COpaquePointer?, NumSync: UInt, pSignalValues: COpaquePointer?, ppFences: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc90f331u, 0x4740u, 0x43fau, 0x866e67f12cb58223uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdc90f331u, 0x4740u, 0x43fau, 0x866e67f12cb58223uL), guidOf(0xbdb64df4u, 0xea2fu, 0x4c70u, 0xb861aaab1258bb5duL), guidOf(0x85611e73u, 0x70a9u, 0x490eu, 0x9614a9e302777904uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ID3D11On12Device2Impl).CreateWrappedResource(a0, a1, a2, a3, a4, a5) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D11On12Device2Impl).GetD3D12Device(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID3D11On12Device2Impl).UnwrapUnderlyingResource(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID3D11On12Device2Impl).ReturnUnderlyingResource(a0, a1, a2, a3) } },
            ))
        }
    }
}

