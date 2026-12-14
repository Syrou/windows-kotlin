@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.graphics.compositionswapchain

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(1)

fun CreatePresentationFactory(d3dDevice: CPointer<*>?, riid: CPointer<*>?, presentationFactory: CPointer<*>?): Int = proc(procs, 0, "dcomp.dll", "CreatePresentationFactory").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(d3dDevice), address(riid), address(presentationFactory))

fun CreatePresentationFactory(d3dDevice: CValuesRef<*>?, riid: CValuesRef<*>?, presentationFactory: CValuesRef<*>?): Int = memScoped { CreatePresentationFactory(d3dDevice?.getPointer(this), riid?.getPointer(this), presentationFactory?.getPointer(this)) }

class CompositionFrameDisplayInstance(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(60, 4)

    val displayAdapterLUID: platform.windows.LUID get() = memberAt(0L)
    var displayVidPnSourceId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var displayUniqueId: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val renderAdapterLUID: platform.windows.LUID get() = memberAt(16L)
    var instanceKind: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    val finalTransform: PresentationTransform get() = memberAt(28L)
    var requiredCrossAdapterCopy: UByte
        get() = memberAt<UByteVar>(52L).value
        set(value) {
            memberAt<UByteVar>(52L).value = value
        }
    var colorSpace: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
}

typealias CompositionFrameInstanceKind = Int

const val CompositionFrameInstanceKind_ComposedOnScreen: Int = 0

const val CompositionFrameInstanceKind_ScanoutOnScreen: Int = 1

const val CompositionFrameInstanceKind_ComposedToIntermediate: Int = 2

private fun abiICompositionFramePresentStatistics_5(self: COpaquePointer?): ULong = method(self, 5).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toULong()

private fun abiICompositionFramePresentStatistics_6(self: COpaquePointer?): ULong = method(self, 6).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toULong()

private fun abiICompositionFramePresentStatistics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

open class ICompositionFramePresentStatistics(ptr: COpaquePointer) : IPresentStatistics(ptr) {
    fun GetContentTag(): ULong = abiICompositionFramePresentStatistics_5(ptr)
    fun GetCompositionFrameId(): ULong = abiICompositionFramePresentStatistics_6(ptr)
    fun GetDisplayInstanceArray(displayInstanceArrayCount: CPointer<*>?, displayInstanceArray: CPointer<*>?): Unit = abiICompositionFramePresentStatistics_7(ptr, displayInstanceArrayCount, displayInstanceArray)
    fun GetDisplayInstanceArray(displayInstanceArrayCount: CValuesRef<*>?, displayInstanceArray: CValuesRef<*>?): Unit = memScoped { GetDisplayInstanceArray(displayInstanceArrayCount?.getPointer(this), displayInstanceArray?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab41d127u, 0xc101u, 0x4c0au, 0x911df9f2e9d08e64uL)
    }
}

interface ICompositionFramePresentStatisticsImpl : IPresentStatisticsImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab41d127u, 0xc101u, 0x4c0au, 0x911df9f2e9d08e64uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xab41d127u, 0xc101u, 0x4c0au, 0x911df9f2e9d08e64uL), guidOf(0xb44b8bdau, 0x7282u, 0x495du, 0x9dd7ceadd8b4bb86uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICompositionFramePresentStatisticsImpl).GetKind() } },
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIIndependentFlipFramePresentStatistics_6(self: COpaquePointer?): UInt = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIIndependentFlipFramePresentStatistics_7(self: COpaquePointer?): ULong = method(self, 7).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toULong()

open class IIndependentFlipFramePresentStatistics(ptr: COpaquePointer) : IPresentStatistics(ptr) {
    fun GetOutputVidPnSourceId(): UInt = abiIIndependentFlipFramePresentStatistics_6(ptr)
    fun GetContentTag(): ULong = abiIIndependentFlipFramePresentStatistics_7(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c93be27u, 0xad94u, 0x4da0u, 0x8fd42413132d124euL)
    }
}

interface IIndependentFlipFramePresentStatisticsImpl : IPresentStatisticsImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c93be27u, 0xad94u, 0x4da0u, 0x8fd42413132d124euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8c93be27u, 0xad94u, 0x4da0u, 0x8fd42413132d124euL), guidOf(0xb44b8bdau, 0x7282u, 0x495du, 0x9dd7ceadd8b4bb86uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IIndependentFlipFramePresentStatisticsImpl).GetKind() } },
                null,
                null,
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIPresentStatistics_3(self: COpaquePointer?): ULong = method(self, 3).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toULong()

private fun abiIPresentStatistics_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPresentStatistics(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPresentId(): ULong = abiIPresentStatistics_3(ptr)
    fun GetKind(): Int = abiIPresentStatistics_4(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb44b8bdau, 0x7282u, 0x495du, 0x9dd7ceadd8b4bb86uL)
    }
}

interface IPresentStatisticsImpl {
    fun GetKind(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb44b8bdau, 0x7282u, 0x495du, 0x9dd7ceadd8b4bb86uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb44b8bdau, 0x7282u, 0x495du, 0x9dd7ceadd8b4bb86uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPresentStatisticsImpl).GetKind() } },
            ))
        }
    }
}

private fun abiIPresentStatusPresentStatistics_5(self: COpaquePointer?): ULong = method(self, 5).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toULong()

private fun abiIPresentStatusPresentStatistics_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPresentStatusPresentStatistics(ptr: COpaquePointer) : IPresentStatistics(ptr) {
    fun GetCompositionFrameId(): ULong = abiIPresentStatusPresentStatistics_5(ptr)
    fun GetPresentStatus(): Int = abiIPresentStatusPresentStatistics_6(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc9ed2a41u, 0x79cbu, 0x435eu, 0x964ec8553055420cuL)
    }
}

interface IPresentStatusPresentStatisticsImpl : IPresentStatisticsImpl {
    fun GetPresentStatus(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc9ed2a41u, 0x79cbu, 0x435eu, 0x964ec8553055420cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc9ed2a41u, 0x79cbu, 0x435eu, 0x964ec8553055420cuL), guidOf(0xb44b8bdau, 0x7282u, 0x495du, 0x9dd7ceadd8b4bb86uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPresentStatusPresentStatisticsImpl).GetKind() } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPresentStatusPresentStatisticsImpl).GetPresentStatus() } },
            ))
        }
    }
}

private fun abiIPresentationBuffer_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPresentationBuffer_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPresentationBuffer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetAvailableEvent(availableEventHandle: CPointer<*>?): Int = checkHresult(abiIPresentationBuffer_3(ptr, availableEventHandle))
    fun GetAvailableEvent(availableEventHandle: CValuesRef<*>?): Int = memScoped { GetAvailableEvent(availableEventHandle?.getPointer(this)) }
    fun IsAvailable(isAvailable: CPointer<*>?): Int = checkHresult(abiIPresentationBuffer_4(ptr, isAvailable))
    fun IsAvailable(isAvailable: CValuesRef<*>?): Int = memScoped { IsAvailable(isAvailable?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e217d3au, 0x5abbu, 0x4138u, 0x9a13a775593c89cauL)
    }
}

interface IPresentationBufferImpl {
    fun GetAvailableEvent(availableEventHandle: COpaquePointer?): Int
    fun IsAvailable(isAvailable: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e217d3au, 0x5abbu, 0x4138u, 0x9a13a775593c89cauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2e217d3au, 0x5abbu, 0x4138u, 0x9a13a775593c89cauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPresentationBufferImpl).GetAvailableEvent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPresentationBufferImpl).IsAvailable(a0) } },
            ))
        }
    }
}

private fun abiIPresentationContent_3(self: COpaquePointer?, a0: ULong): Unit = method(self, 3).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), a0.toLong())

open class IPresentationContent(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetTag(tag: ULong): Unit = abiIPresentationContent_3(ptr, tag)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5668bb79u, 0x3d8eu, 0x415cu, 0xb215f38020f2d252uL)
    }
}

interface IPresentationContentImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5668bb79u, 0x3d8eu, 0x415cu, 0xb215f38020f2d252uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5668bb79u, 0x3d8eu, 0x415cu, 0xb215f38020f2d252uL)), listOf(
                null,
            ))
        }
    }
}

private fun abiIPresentationFactory_3(self: COpaquePointer?): UByte = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUByte()

private fun abiIPresentationFactory_4(self: COpaquePointer?): UByte = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUByte()

private fun abiIPresentationFactory_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPresentationFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsPresentationSupported(): UByte = abiIPresentationFactory_3(ptr)
    fun IsPresentationSupportedWithIndependentFlip(): UByte = abiIPresentationFactory_4(ptr)
    fun CreatePresentationManager(ppPresentationManager: CPointer<*>?): Int = checkHresult(abiIPresentationFactory_5(ptr, ppPresentationManager))
    fun CreatePresentationManager(ppPresentationManager: CValuesRef<*>?): Int = memScoped { CreatePresentationManager(ppPresentationManager?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8fb37b58u, 0x1d74u, 0x4f64u, 0xa49c1f97a80a2ec0uL)
    }
}

interface IPresentationFactoryImpl {
    fun CreatePresentationManager(ppPresentationManager: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8fb37b58u, 0x1d74u, 0x4f64u, 0xa49c1f97a80a2ec0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8fb37b58u, 0x1d74u, 0x4f64u, 0xa49c1f97a80a2ec0uL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPresentationFactoryImpl).CreatePresentationManager(a0) } },
            ))
        }
    }
}

open class IPresentationFactory_SupportHdrAware(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2bd0b885u, 0xa16fu, 0x4bd9u, 0xa59ad073e069d416uL)
    }
}

interface IPresentationFactory_SupportHdrAwareImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2bd0b885u, 0xa16fu, 0x4bd9u, 0xa59ad073e069d416uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2bd0b885u, 0xa16fu, 0x4bd9u, 0xa59ad073e069d416uL)), listOf(
            ))
        }
    }
}

private fun abiIPresentationManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPresentationManager_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPresentationManager_5(self: COpaquePointer?): ULong = method(self, 5).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toULong()

private fun abiIPresentationManager_6(self: COpaquePointer?, a0: CValue<SystemInterruptTime>): Int = memScoped { method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<SystemInterruptTime>())) }

private fun abiIPresentationManager_7(self: COpaquePointer?, a0: CValue<SystemInterruptTime>, a1: CValue<SystemInterruptTime>): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<SystemInterruptTime>()), byValue(a1.getPointer(this), sizeOf<SystemInterruptTime>())) }

private fun abiIPresentationManager_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPresentationManager_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPresentationManager_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPresentationManager_11(self: COpaquePointer?, a0: ULong): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIPresentationManager_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPresentationManager_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPresentationManager_14(self: COpaquePointer?, a0: Int, a1: UByte): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIPresentationManager_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPresentationManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddBufferFromResource(resource: CPointer<*>?, presentationBuffer: CPointer<*>?): Int = checkHresult(abiIPresentationManager_3(ptr, resource, presentationBuffer))
    fun AddBufferFromResource(resource: CValuesRef<*>?, presentationBuffer: CValuesRef<*>?): Int = memScoped { AddBufferFromResource(resource?.getPointer(this), presentationBuffer?.getPointer(this)) }
    fun CreatePresentationSurface(compositionSurfaceHandle: CPointer<*>?, presentationSurface: CPointer<*>?): Int = checkHresult(abiIPresentationManager_4(ptr, compositionSurfaceHandle, presentationSurface))
    fun CreatePresentationSurface(compositionSurfaceHandle: CValuesRef<*>?, presentationSurface: CValuesRef<*>?): Int = memScoped { CreatePresentationSurface(compositionSurfaceHandle?.getPointer(this), presentationSurface?.getPointer(this)) }
    fun GetNextPresentId(): ULong = abiIPresentationManager_5(ptr)
    fun SetTargetTime(targetTime: CValue<SystemInterruptTime>): Int = checkHresult(abiIPresentationManager_6(ptr, targetTime))
    fun SetPreferredPresentDuration(preferredDuration: CValue<SystemInterruptTime>, deviationTolerance: CValue<SystemInterruptTime>): Int = checkHresult(abiIPresentationManager_7(ptr, preferredDuration, deviationTolerance))
    fun ForceVSyncInterrupt(forceVsyncInterrupt: UByte): Int = checkHresult(abiIPresentationManager_8(ptr, forceVsyncInterrupt))
    fun Present(): Int = checkHresult(abiIPresentationManager_9(ptr))
    fun GetPresentRetiringFence(riid: CPointer<*>?, fence: CPointer<*>?): Int = checkHresult(abiIPresentationManager_10(ptr, riid, fence))
    fun GetPresentRetiringFence(riid: CValuesRef<*>?, fence: CValuesRef<*>?): Int = memScoped { GetPresentRetiringFence(riid?.getPointer(this), fence?.getPointer(this)) }
    fun CancelPresentsFrom(presentIdToCancelFrom: ULong): Int = checkHresult(abiIPresentationManager_11(ptr, presentIdToCancelFrom))
    fun GetLostEvent(lostEventHandle: CPointer<*>?): Int = checkHresult(abiIPresentationManager_12(ptr, lostEventHandle))
    fun GetLostEvent(lostEventHandle: CValuesRef<*>?): Int = memScoped { GetLostEvent(lostEventHandle?.getPointer(this)) }
    fun GetPresentStatisticsAvailableEvent(presentStatisticsAvailableEventHandle: CPointer<*>?): Int = checkHresult(abiIPresentationManager_13(ptr, presentStatisticsAvailableEventHandle))
    fun GetPresentStatisticsAvailableEvent(presentStatisticsAvailableEventHandle: CValuesRef<*>?): Int = memScoped { GetPresentStatisticsAvailableEvent(presentStatisticsAvailableEventHandle?.getPointer(this)) }
    fun EnablePresentStatisticsKind(presentStatisticsKind: Int, enabled: UByte): Int = checkHresult(abiIPresentationManager_14(ptr, presentStatisticsKind, enabled))
    fun GetNextPresentStatistics(nextPresentStatistics: CPointer<*>?): Int = checkHresult(abiIPresentationManager_15(ptr, nextPresentStatistics))
    fun GetNextPresentStatistics(nextPresentStatistics: CValuesRef<*>?): Int = memScoped { GetNextPresentStatistics(nextPresentStatistics?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb562f82u, 0x6292u, 0x470au, 0x88b1843661e7f20cuL)
    }
}

interface IPresentationManagerImpl {
    fun AddBufferFromResource(resource: COpaquePointer?, presentationBuffer: COpaquePointer?): Int
    fun CreatePresentationSurface(compositionSurfaceHandle: COpaquePointer?, presentationSurface: COpaquePointer?): Int
    fun ForceVSyncInterrupt(forceVsyncInterrupt: UByte): Int
    fun Present(): Int
    fun GetPresentRetiringFence(riid: COpaquePointer?, fence: COpaquePointer?): Int
    fun CancelPresentsFrom(presentIdToCancelFrom: ULong): Int
    fun GetLostEvent(lostEventHandle: COpaquePointer?): Int
    fun GetPresentStatisticsAvailableEvent(presentStatisticsAvailableEventHandle: COpaquePointer?): Int
    fun EnablePresentStatisticsKind(presentStatisticsKind: Int, enabled: UByte): Int
    fun GetNextPresentStatistics(nextPresentStatistics: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb562f82u, 0x6292u, 0x470au, 0x88b1843661e7f20cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfb562f82u, 0x6292u, 0x470au, 0x88b1843661e7f20cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPresentationManagerImpl).AddBufferFromResource(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPresentationManagerImpl).CreatePresentationSurface(a0, a1) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UByte -> implemented(self) { (it as IPresentationManagerImpl).ForceVSyncInterrupt(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPresentationManagerImpl).Present() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPresentationManagerImpl).GetPresentRetiringFence(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IPresentationManagerImpl).CancelPresentsFrom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPresentationManagerImpl).GetLostEvent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPresentationManagerImpl).GetPresentStatisticsAvailableEvent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UByte -> implemented(self) { (it as IPresentationManagerImpl).EnablePresentStatisticsKind(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPresentationManagerImpl).GetNextPresentStatistics(a0) } },
            ))
        }
    }
}

private fun abiIPresentationSurface_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPresentationSurface_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPresentationSurface_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPresentationSurface_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPresentationSurface_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPresentationSurface_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPresentationSurface_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPresentationSurface_11(self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float): Int = method(self, 11).toCPointer<CFunction<(Long, Float, Float, Float, Float) -> Int>>()!!(address(self), a0, a1, a2, a3)

open class IPresentationSurface(ptr: COpaquePointer) : IPresentationContent(ptr) {
    fun SetBuffer(presentationBuffer: CPointer<*>?): Int = checkHresult(abiIPresentationSurface_4(ptr, presentationBuffer))
    fun SetBuffer(presentationBuffer: CValuesRef<*>?): Int = memScoped { SetBuffer(presentationBuffer?.getPointer(this)) }
    fun SetColorSpace(colorSpace: Int): Int = checkHresult(abiIPresentationSurface_5(ptr, colorSpace))
    fun SetAlphaMode(alphaMode: Int): Int = checkHresult(abiIPresentationSurface_6(ptr, alphaMode))
    fun SetSourceRect(sourceRect: CPointer<*>?): Int = checkHresult(abiIPresentationSurface_7(ptr, sourceRect))
    fun SetSourceRect(sourceRect: CValuesRef<*>?): Int = memScoped { SetSourceRect(sourceRect?.getPointer(this)) }
    fun SetTransform(transform: CPointer<*>?): Int = checkHresult(abiIPresentationSurface_8(ptr, transform))
    fun SetTransform(transform: CValuesRef<*>?): Int = memScoped { SetTransform(transform?.getPointer(this)) }
    fun RestrictToOutput(output: CPointer<*>?): Int = checkHresult(abiIPresentationSurface_9(ptr, output))
    fun RestrictToOutput(output: CValuesRef<*>?): Int = memScoped { RestrictToOutput(output?.getPointer(this)) }
    fun SetDisableReadback(value0: UByte): Int = checkHresult(abiIPresentationSurface_10(ptr, value0))
    fun SetLetterboxingMargins(leftLetterboxSize: Float, topLetterboxSize: Float, rightLetterboxSize: Float, bottomLetterboxSize: Float): Int = checkHresult(abiIPresentationSurface_11(ptr, leftLetterboxSize, topLetterboxSize, rightLetterboxSize, bottomLetterboxSize))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x956710fbu, 0xea40u, 0x4ebau, 0xa3eb4375a0eb4edcuL)
    }
}

interface IPresentationSurfaceImpl : IPresentationContentImpl {
    fun SetBuffer(presentationBuffer: COpaquePointer?): Int
    fun SetColorSpace(colorSpace: Int): Int
    fun SetAlphaMode(alphaMode: Int): Int
    fun SetSourceRect(sourceRect: COpaquePointer?): Int
    fun SetTransform(transform: COpaquePointer?): Int
    fun RestrictToOutput(output: COpaquePointer?): Int
    fun SetDisableReadback(value0: UByte): Int
    fun SetLetterboxingMargins(leftLetterboxSize: Float, topLetterboxSize: Float, rightLetterboxSize: Float, bottomLetterboxSize: Float): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x956710fbu, 0xea40u, 0x4ebau, 0xa3eb4375a0eb4edcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x956710fbu, 0xea40u, 0x4ebau, 0xa3eb4375a0eb4edcuL), guidOf(0x5668bb79u, 0x3d8eu, 0x415cu, 0xb215f38020f2d252uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPresentationSurfaceImpl).SetBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPresentationSurfaceImpl).SetColorSpace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPresentationSurfaceImpl).SetAlphaMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPresentationSurfaceImpl).SetSourceRect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPresentationSurfaceImpl).SetTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPresentationSurfaceImpl).RestrictToOutput(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UByte -> implemented(self) { (it as IPresentationSurfaceImpl).SetDisableReadback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float -> implemented(self) { (it as IPresentationSurfaceImpl).SetLetterboxingMargins(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIPresentationSurface2_12(self: COpaquePointer?, a0: UByte): Unit = method(self, 12).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0.toInt())

open class IPresentationSurface2(ptr: COpaquePointer) : IPresentationSurface(ptr) {
    fun SetIsHdrContent(isHdrContent: UByte): Unit = abiIPresentationSurface2_12(ptr, isHdrContent)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95609569u, 0xc5f0u, 0x47f9u, 0x88045345f2e2767euL)
    }
}

interface IPresentationSurface2Impl : IPresentationSurfaceImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95609569u, 0xc5f0u, 0x47f9u, 0x88045345f2e2767euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x95609569u, 0xc5f0u, 0x47f9u, 0x88045345f2e2767euL), guidOf(0x956710fbu, 0xea40u, 0x4ebau, 0xa3eb4375a0eb4edcuL), guidOf(0x5668bb79u, 0x3d8eu, 0x415cu, 0xb215f38020f2d252uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPresentationSurface2Impl).SetBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPresentationSurface2Impl).SetColorSpace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPresentationSurface2Impl).SetAlphaMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPresentationSurface2Impl).SetSourceRect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPresentationSurface2Impl).SetTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPresentationSurface2Impl).RestrictToOutput(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UByte -> implemented(self) { (it as IPresentationSurface2Impl).SetDisableReadback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float -> implemented(self) { (it as IPresentationSurface2Impl).SetLetterboxingMargins(a0, a1, a2, a3) } },
                null,
            ))
        }
    }
}

typealias PresentStatisticsKind = Int

const val PresentStatisticsKind_PresentStatus: Int = 1

const val PresentStatisticsKind_CompositionFrame: Int = 2

const val PresentStatisticsKind_IndependentFlipFrame: Int = 3

typealias PresentStatus = Int

const val PresentStatus_Queued: Int = 0

const val PresentStatus_Skipped: Int = 1

const val PresentStatus_Canceled: Int = 2

class PresentationTransform(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var M11: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var M12: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var M21: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var M22: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var M31: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var M32: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
}

class SystemInterruptTime(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var value: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

