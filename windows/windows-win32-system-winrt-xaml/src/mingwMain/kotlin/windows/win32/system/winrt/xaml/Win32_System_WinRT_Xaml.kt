@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.winrt.xaml

import kotlinx.cinterop.*
import windows.runtime.*

const val E_SURFACE_CONTENTS_LOST: UInt = 0x802b0020u

private fun abiIDesktopWindowXamlSourceNative_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDesktopWindowXamlSourceNative_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDesktopWindowXamlSourceNative(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AttachToWindow(parentWnd: CPointer<*>?): Int = checkHresult(abiIDesktopWindowXamlSourceNative_3(ptr, parentWnd))
    fun AttachToWindow(parentWnd: CValuesRef<*>?): Int = memScoped { AttachToWindow(parentWnd?.getPointer(this)) }
    fun get_WindowHandle(hWnd: CPointer<*>?): Int = checkHresult(abiIDesktopWindowXamlSourceNative_4(ptr, hWnd))
    fun get_WindowHandle(hWnd: CValuesRef<*>?): Int = memScoped { get_WindowHandle(hWnd?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3cbcf1bfu, 0x2f76u, 0x4e9cu, 0x96abe84b37972554uL)
    }
}

interface IDesktopWindowXamlSourceNativeImpl {
    fun AttachToWindow(parentWnd: COpaquePointer?): Int
    fun get_WindowHandle(hWnd: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3cbcf1bfu, 0x2f76u, 0x4e9cu, 0x96abe84b37972554uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3cbcf1bfu, 0x2f76u, 0x4e9cu, 0x96abe84b37972554uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDesktopWindowXamlSourceNativeImpl).AttachToWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDesktopWindowXamlSourceNativeImpl).get_WindowHandle(a0) } },
            ))
        }
    }
}

private fun abiIDesktopWindowXamlSourceNative2_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDesktopWindowXamlSourceNative2(ptr: COpaquePointer) : IDesktopWindowXamlSourceNative(ptr) {
    fun PreTranslateMessage(message: CPointer<*>?, result: CPointer<*>?): Int = checkHresult(abiIDesktopWindowXamlSourceNative2_5(ptr, message, result))
    fun PreTranslateMessage(message: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { PreTranslateMessage(message?.getPointer(this), result?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3dcd8c7u, 0x3057u, 0x4692u, 0x99c37b7720afda31uL)
    }
}

interface IDesktopWindowXamlSourceNative2Impl : IDesktopWindowXamlSourceNativeImpl {
    fun PreTranslateMessage(message: COpaquePointer?, result: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3dcd8c7u, 0x3057u, 0x4692u, 0x99c37b7720afda31uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe3dcd8c7u, 0x3057u, 0x4692u, 0x99c37b7720afda31uL), guidOf(0x3cbcf1bfu, 0x2f76u, 0x4e9cu, 0x96abe84b37972554uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDesktopWindowXamlSourceNative2Impl).AttachToWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDesktopWindowXamlSourceNative2Impl).get_WindowHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDesktopWindowXamlSourceNative2Impl).PreTranslateMessage(a0, a1) } },
            ))
        }
    }
}

private fun abiIFindReferenceTargetsCallback_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFindReferenceTargetsCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun FoundTrackerTarget(target: CPointer<*>?): Int = checkHresult(abiIFindReferenceTargetsCallback_3(ptr, target))
    fun FoundTrackerTarget(target: CValuesRef<*>?): Int = memScoped { FoundTrackerTarget(target?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b3486cu, 0x4687u, 0x4229u, 0x8d14505ab584dd88uL)
    }
}

interface IFindReferenceTargetsCallbackImpl {
    fun FoundTrackerTarget(target: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b3486cu, 0x4687u, 0x4229u, 0x8d14505ab584dd88uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4b3486cu, 0x4687u, 0x4229u, 0x8d14505ab584dd88uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFindReferenceTargetsCallbackImpl).FoundTrackerTarget(a0) } },
            ))
        }
    }
}

private fun abiIReferenceTracker_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIReferenceTracker_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIReferenceTracker_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReferenceTracker_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReferenceTracker_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIReferenceTracker_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIReferenceTracker_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IReferenceTracker(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ConnectFromTrackerSource(): Int = checkHresult(abiIReferenceTracker_3(ptr))
    fun DisconnectFromTrackerSource(): Int = checkHresult(abiIReferenceTracker_4(ptr))
    fun FindTrackerTargets(callback: CPointer<*>?): Int = checkHresult(abiIReferenceTracker_5(ptr, callback))
    fun FindTrackerTargets(callback: CValuesRef<*>?): Int = memScoped { FindTrackerTargets(callback?.getPointer(this)) }
    fun GetReferenceTrackerManager(value0: CPointer<*>?): Int = checkHresult(abiIReferenceTracker_6(ptr, value0))
    fun GetReferenceTrackerManager(value0: CValuesRef<*>?): Int = memScoped { GetReferenceTrackerManager(value0?.getPointer(this)) }
    fun AddRefFromTrackerSource(): Int = checkHresult(abiIReferenceTracker_7(ptr))
    fun ReleaseFromTrackerSource(): Int = checkHresult(abiIReferenceTracker_8(ptr))
    fun PegFromTrackerSource(): Int = checkHresult(abiIReferenceTracker_9(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11d3b13au, 0x180eu, 0x4789u, 0xa8be7712882893e6uL)
    }
}

interface IReferenceTrackerImpl {
    fun ConnectFromTrackerSource(): Int
    fun DisconnectFromTrackerSource(): Int
    fun FindTrackerTargets(callback: COpaquePointer?): Int
    fun GetReferenceTrackerManager(value0: COpaquePointer?): Int
    fun AddRefFromTrackerSource(): Int
    fun ReleaseFromTrackerSource(): Int
    fun PegFromTrackerSource(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11d3b13au, 0x180eu, 0x4789u, 0xa8be7712882893e6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x11d3b13au, 0x180eu, 0x4789u, 0xa8be7712882893e6uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IReferenceTrackerImpl).ConnectFromTrackerSource() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IReferenceTrackerImpl).DisconnectFromTrackerSource() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IReferenceTrackerImpl).FindTrackerTargets(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IReferenceTrackerImpl).GetReferenceTrackerManager(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IReferenceTrackerImpl).AddRefFromTrackerSource() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IReferenceTrackerImpl).ReleaseFromTrackerSource() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IReferenceTrackerImpl).PegFromTrackerSource() } },
            ))
        }
    }
}

open class IReferenceTrackerExtension(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e897caau, 0x59d5u, 0x4613u, 0x8f8cf7ebd1f399b0uL)
    }
}

interface IReferenceTrackerExtensionImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e897caau, 0x59d5u, 0x4613u, 0x8f8cf7ebd1f399b0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4e897caau, 0x59d5u, 0x4613u, 0x8f8cf7ebd1f399b0uL)), listOf(
            ))
        }
    }
}

private fun abiIReferenceTrackerHost_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIReferenceTrackerHost_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIReferenceTrackerHost_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIReferenceTrackerHost_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIReferenceTrackerHost_7(self: COpaquePointer?, a0: ULong): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIReferenceTrackerHost_8(self: COpaquePointer?, a0: ULong): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

open class IReferenceTrackerHost(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun DisconnectUnusedReferenceSources(options: Int): Int = checkHresult(abiIReferenceTrackerHost_3(ptr, options))
    fun ReleaseDisconnectedReferenceSources(): Int = checkHresult(abiIReferenceTrackerHost_4(ptr))
    fun NotifyEndOfReferenceTrackingOnThread(): Int = checkHresult(abiIReferenceTrackerHost_5(ptr))
    fun GetTrackerTarget(unknown: CPointer<*>?, newReference: CPointer<*>?): Int = checkHresult(abiIReferenceTrackerHost_6(ptr, unknown, newReference))
    fun GetTrackerTarget(unknown: CValuesRef<*>?, newReference: CValuesRef<*>?): Int = memScoped { GetTrackerTarget(unknown?.getPointer(this), newReference?.getPointer(this)) }
    fun AddMemoryPressure(bytesAllocated: ULong): Int = checkHresult(abiIReferenceTrackerHost_7(ptr, bytesAllocated))
    fun RemoveMemoryPressure(bytesAllocated: ULong): Int = checkHresult(abiIReferenceTrackerHost_8(ptr, bytesAllocated))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29a71c6au, 0x3c42u, 0x4416u, 0xa39de2825a07a773uL)
    }
}

interface IReferenceTrackerHostImpl {
    fun DisconnectUnusedReferenceSources(options: Int): Int
    fun ReleaseDisconnectedReferenceSources(): Int
    fun NotifyEndOfReferenceTrackingOnThread(): Int
    fun GetTrackerTarget(unknown: COpaquePointer?, newReference: COpaquePointer?): Int
    fun AddMemoryPressure(bytesAllocated: ULong): Int
    fun RemoveMemoryPressure(bytesAllocated: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29a71c6au, 0x3c42u, 0x4416u, 0xa39de2825a07a773uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x29a71c6au, 0x3c42u, 0x4416u, 0xa39de2825a07a773uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IReferenceTrackerHostImpl).DisconnectUnusedReferenceSources(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IReferenceTrackerHostImpl).ReleaseDisconnectedReferenceSources() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IReferenceTrackerHostImpl).NotifyEndOfReferenceTrackingOnThread() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IReferenceTrackerHostImpl).GetTrackerTarget(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IReferenceTrackerHostImpl).AddMemoryPressure(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IReferenceTrackerHostImpl).RemoveMemoryPressure(a0) } },
            ))
        }
    }
}

private fun abiIReferenceTrackerManager_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIReferenceTrackerManager_4(self: COpaquePointer?, a0: UByte): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIReferenceTrackerManager_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIReferenceTrackerManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IReferenceTrackerManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ReferenceTrackingStarted(): Int = checkHresult(abiIReferenceTrackerManager_3(ptr))
    fun FindTrackerTargetsCompleted(findFailed: UByte): Int = checkHresult(abiIReferenceTrackerManager_4(ptr, findFailed))
    fun ReferenceTrackingCompleted(): Int = checkHresult(abiIReferenceTrackerManager_5(ptr))
    fun SetReferenceTrackerHost(value0: CPointer<*>?): Int = checkHresult(abiIReferenceTrackerManager_6(ptr, value0))
    fun SetReferenceTrackerHost(value0: CValuesRef<*>?): Int = memScoped { SetReferenceTrackerHost(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3cf184b4u, 0x7ccbu, 0x4ddau, 0x84557e6ce99a3298uL)
    }
}

interface IReferenceTrackerManagerImpl {
    fun ReferenceTrackingStarted(): Int
    fun FindTrackerTargetsCompleted(findFailed: UByte): Int
    fun ReferenceTrackingCompleted(): Int
    fun SetReferenceTrackerHost(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3cf184b4u, 0x7ccbu, 0x4ddau, 0x84557e6ce99a3298uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3cf184b4u, 0x7ccbu, 0x4ddau, 0x84557e6ce99a3298uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IReferenceTrackerManagerImpl).ReferenceTrackingStarted() } },
                staticCFunction { self: COpaquePointer?, a0: UByte -> implemented(self) { (it as IReferenceTrackerManagerImpl).FindTrackerTargetsCompleted(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IReferenceTrackerManagerImpl).ReferenceTrackingCompleted() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IReferenceTrackerManagerImpl).SetReferenceTrackerHost(a0) } },
            ))
        }
    }
}

private fun abiIReferenceTrackerTarget_3(self: COpaquePointer?): UInt = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIReferenceTrackerTarget_4(self: COpaquePointer?): UInt = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIReferenceTrackerTarget_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIReferenceTrackerTarget_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IReferenceTrackerTarget(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddRefFromReferenceTracker(): UInt = abiIReferenceTrackerTarget_3(ptr)
    fun ReleaseFromReferenceTracker(): UInt = abiIReferenceTrackerTarget_4(ptr)
    fun Peg(): Int = checkHresult(abiIReferenceTrackerTarget_5(ptr))
    fun Unpeg(): Int = checkHresult(abiIReferenceTrackerTarget_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64bd43f8u, 0xbfeeu, 0x4ec4u, 0xb7eb2935158dae21uL)
    }
}

interface IReferenceTrackerTargetImpl {
    fun Peg(): Int
    fun Unpeg(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64bd43f8u, 0xbfeeu, 0x4ec4u, 0xb7eb2935158dae21uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x64bd43f8u, 0xbfeeu, 0x4ec4u, 0xb7eb2935158dae21uL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IReferenceTrackerTargetImpl).Peg() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IReferenceTrackerTargetImpl).Unpeg() } },
            ))
        }
    }
}

private fun abiISurfaceImageSourceManagerNative_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISurfaceImageSourceManagerNative(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun FlushAllSurfacesWithDevice(device: CPointer<*>?): Int = checkHresult(abiISurfaceImageSourceManagerNative_3(ptr, device))
    fun FlushAllSurfacesWithDevice(device: CValuesRef<*>?): Int = memScoped { FlushAllSurfacesWithDevice(device?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c8798b7u, 0x1d88u, 0x4a0fu, 0xb59bb93f600de8c8uL)
    }
}

interface ISurfaceImageSourceManagerNativeImpl {
    fun FlushAllSurfacesWithDevice(device: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c8798b7u, 0x1d88u, 0x4a0fu, 0xb59bb93f600de8c8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4c8798b7u, 0x1d88u, 0x4a0fu, 0xb59bb93f600de8c8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISurfaceImageSourceManagerNativeImpl).FlushAllSurfacesWithDevice(a0) } },
            ))
        }
    }
}

private fun abiISurfaceImageSourceNative_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISurfaceImageSourceNative_4(self: COpaquePointer?, a0: CValue<platform.windows.RECT>, a1: CPointer<*>?, a2: CPointer<*>?): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<platform.windows.RECT>()), address(a1), address(a2)) }

private fun abiISurfaceImageSourceNative_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ISurfaceImageSourceNative(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetDevice(device: CPointer<*>?): Int = checkHresult(abiISurfaceImageSourceNative_3(ptr, device))
    fun SetDevice(device: CValuesRef<*>?): Int = memScoped { SetDevice(device?.getPointer(this)) }
    fun BeginDraw(updateRect: CValue<platform.windows.RECT>, surface: CPointer<*>?, offset: CPointer<*>?): Int = checkHresult(abiISurfaceImageSourceNative_4(ptr, updateRect, surface, offset))
    fun BeginDraw(updateRect: CValue<platform.windows.RECT>, surface: CValuesRef<*>?, offset: CValuesRef<*>?): Int = memScoped { BeginDraw(updateRect, surface?.getPointer(this), offset?.getPointer(this)) }
    fun EndDraw(): Int = checkHresult(abiISurfaceImageSourceNative_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e9edc1u, 0xd307u, 0x4525u, 0x98860fafaa44163cuL)
    }
}

interface ISurfaceImageSourceNativeImpl {
    fun SetDevice(device: COpaquePointer?): Int
    fun EndDraw(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e9edc1u, 0xd307u, 0x4525u, 0x98860fafaa44163cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e9edc1u, 0xd307u, 0x4525u, 0x98860fafaa44163cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISurfaceImageSourceNativeImpl).SetDevice(a0) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISurfaceImageSourceNativeImpl).EndDraw() } },
            ))
        }
    }
}

private fun abiISurfaceImageSourceNativeWithD2D_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISurfaceImageSourceNativeWithD2D_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiISurfaceImageSourceNativeWithD2D_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISurfaceImageSourceNativeWithD2D_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISurfaceImageSourceNativeWithD2D_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ISurfaceImageSourceNativeWithD2D(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetDevice(device: CPointer<*>?): Int = checkHresult(abiISurfaceImageSourceNativeWithD2D_3(ptr, device))
    fun SetDevice(device: CValuesRef<*>?): Int = memScoped { SetDevice(device?.getPointer(this)) }
    fun BeginDraw(updateRect: CPointer<*>?, iid: CPointer<*>?, updateObject: CPointer<*>?, offset: CPointer<*>?): Int = checkHresult(abiISurfaceImageSourceNativeWithD2D_4(ptr, updateRect, iid, updateObject, offset))
    fun BeginDraw(updateRect: CValuesRef<*>?, iid: CValuesRef<*>?, updateObject: CValuesRef<*>?, offset: CValuesRef<*>?): Int = memScoped { BeginDraw(updateRect?.getPointer(this), iid?.getPointer(this), updateObject?.getPointer(this), offset?.getPointer(this)) }
    fun EndDraw(): Int = checkHresult(abiISurfaceImageSourceNativeWithD2D_5(ptr))
    fun SuspendDraw(): Int = checkHresult(abiISurfaceImageSourceNativeWithD2D_6(ptr))
    fun ResumeDraw(): Int = checkHresult(abiISurfaceImageSourceNativeWithD2D_7(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x54298223u, 0x41e1u, 0x4a41u, 0x9c0802e8256864a1uL)
    }
}

interface ISurfaceImageSourceNativeWithD2DImpl {
    fun SetDevice(device: COpaquePointer?): Int
    fun BeginDraw(updateRect: COpaquePointer?, iid: COpaquePointer?, updateObject: COpaquePointer?, offset: COpaquePointer?): Int
    fun EndDraw(): Int
    fun SuspendDraw(): Int
    fun ResumeDraw(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x54298223u, 0x41e1u, 0x4a41u, 0x9c0802e8256864a1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x54298223u, 0x41e1u, 0x4a41u, 0x9c0802e8256864a1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISurfaceImageSourceNativeWithD2DImpl).SetDevice(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISurfaceImageSourceNativeWithD2DImpl).BeginDraw(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISurfaceImageSourceNativeWithD2DImpl).EndDraw() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISurfaceImageSourceNativeWithD2DImpl).SuspendDraw() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISurfaceImageSourceNativeWithD2DImpl).ResumeDraw() } },
            ))
        }
    }
}

private fun abiISwapChainBackgroundPanelNative_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISwapChainBackgroundPanelNative(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetSwapChain(swapChain: CPointer<*>?): Int = checkHresult(abiISwapChainBackgroundPanelNative_3(ptr, swapChain))
    fun SetSwapChain(swapChain: CValuesRef<*>?): Int = memScoped { SetSwapChain(swapChain?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43bebd4eu, 0xadd5u, 0x4035u, 0x8f855608d08e9dc9uL)
    }
}

interface ISwapChainBackgroundPanelNativeImpl {
    fun SetSwapChain(swapChain: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43bebd4eu, 0xadd5u, 0x4035u, 0x8f855608d08e9dc9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x43bebd4eu, 0xadd5u, 0x4035u, 0x8f855608d08e9dc9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISwapChainBackgroundPanelNativeImpl).SetSwapChain(a0) } },
            ))
        }
    }
}

private fun abiISwapChainPanelNative_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISwapChainPanelNative(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetSwapChain(swapChain: CPointer<*>?): Int = checkHresult(abiISwapChainPanelNative_3(ptr, swapChain))
    fun SetSwapChain(swapChain: CValuesRef<*>?): Int = memScoped { SetSwapChain(swapChain?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf92f19d2u, 0x3adeu, 0x45a6u, 0xa20cf6f1ea90554buL)
    }
}

interface ISwapChainPanelNativeImpl {
    fun SetSwapChain(swapChain: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf92f19d2u, 0x3adeu, 0x45a6u, 0xa20cf6f1ea90554buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf92f19d2u, 0x3adeu, 0x45a6u, 0xa20cf6f1ea90554buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISwapChainPanelNativeImpl).SetSwapChain(a0) } },
            ))
        }
    }
}

private fun abiISwapChainPanelNative2_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISwapChainPanelNative2(ptr: COpaquePointer) : ISwapChainPanelNative(ptr) {
    fun SetSwapChainHandle(swapChainHandle: CPointer<*>?): Int = checkHresult(abiISwapChainPanelNative2_4(ptr, swapChainHandle))
    fun SetSwapChainHandle(swapChainHandle: CValuesRef<*>?): Int = memScoped { SetSwapChainHandle(swapChainHandle?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5a2f60cu, 0x37b2u, 0x44a2u, 0x937b8d8eb9726821uL)
    }
}

interface ISwapChainPanelNative2Impl : ISwapChainPanelNativeImpl {
    fun SetSwapChainHandle(swapChainHandle: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5a2f60cu, 0x37b2u, 0x44a2u, 0x937b8d8eb9726821uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd5a2f60cu, 0x37b2u, 0x44a2u, 0x937b8d8eb9726821uL), guidOf(0xf92f19d2u, 0x3adeu, 0x45a6u, 0xa20cf6f1ea90554buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISwapChainPanelNative2Impl).SetSwapChain(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISwapChainPanelNative2Impl).SetSwapChainHandle(a0) } },
            ))
        }
    }
}

private fun abiITrackerOwner_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITrackerOwner_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITrackerOwner_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITrackerOwner_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): UByte = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1)).toUByte()

open class ITrackerOwner(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateTrackerHandle(returnValue: CPointer<*>?): Int = checkHresult(abiITrackerOwner_3(ptr, returnValue))
    fun CreateTrackerHandle(returnValue: CValuesRef<*>?): Int = memScoped { CreateTrackerHandle(returnValue?.getPointer(this)) }
    fun DeleteTrackerHandle(handle: CPointer<*>?): Int = checkHresult(abiITrackerOwner_4(ptr, handle))
    fun DeleteTrackerHandle(handle: CValuesRef<*>?): Int = memScoped { DeleteTrackerHandle(handle?.getPointer(this)) }
    fun SetTrackerValue(handle: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiITrackerOwner_5(ptr, handle, value0))
    fun SetTrackerValue(handle: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { SetTrackerValue(handle?.getPointer(this), value0?.getPointer(this)) }
    fun TryGetSafeTrackerValue(handle: CPointer<*>?, returnValue: CPointer<*>?): UByte = abiITrackerOwner_6(ptr, handle, returnValue)
    fun TryGetSafeTrackerValue(handle: CValuesRef<*>?, returnValue: CValuesRef<*>?): UByte = memScoped { TryGetSafeTrackerValue(handle?.getPointer(this), returnValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeb24c20bu, 0x9816u, 0x4ac7u, 0x8cff36f67a118f4euL)
    }
}

interface ITrackerOwnerImpl {
    fun CreateTrackerHandle(returnValue: COpaquePointer?): Int
    fun DeleteTrackerHandle(handle: COpaquePointer?): Int
    fun SetTrackerValue(handle: COpaquePointer?, value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeb24c20bu, 0x9816u, 0x4ac7u, 0x8cff36f67a118f4euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeb24c20bu, 0x9816u, 0x4ac7u, 0x8cff36f67a118f4euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITrackerOwnerImpl).CreateTrackerHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITrackerOwnerImpl).DeleteTrackerHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITrackerOwnerImpl).SetTrackerValue(a0, a1) } },
                null,
            ))
        }
    }
}

private fun abiIVirtualSurfaceImageSourceNative_6(self: COpaquePointer?, a0: CValue<platform.windows.RECT>): Int = memScoped { method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<platform.windows.RECT>())) }

private fun abiIVirtualSurfaceImageSourceNative_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVirtualSurfaceImageSourceNative_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIVirtualSurfaceImageSourceNative_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVirtualSurfaceImageSourceNative_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVirtualSurfaceImageSourceNative_11(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

open class IVirtualSurfaceImageSourceNative(ptr: COpaquePointer) : ISurfaceImageSourceNative(ptr) {
    fun Invalidate(updateRect: CValue<platform.windows.RECT>): Int = checkHresult(abiIVirtualSurfaceImageSourceNative_6(ptr, updateRect))
    fun GetUpdateRectCount(count: CPointer<*>?): Int = checkHresult(abiIVirtualSurfaceImageSourceNative_7(ptr, count))
    fun GetUpdateRectCount(count: CValuesRef<*>?): Int = memScoped { GetUpdateRectCount(count?.getPointer(this)) }
    fun GetUpdateRects(updates: CPointer<*>?, count: UInt): Int = checkHresult(abiIVirtualSurfaceImageSourceNative_8(ptr, updates, count))
    fun GetUpdateRects(updates: CValuesRef<*>?, count: UInt): Int = memScoped { GetUpdateRects(updates?.getPointer(this), count) }
    fun GetVisibleBounds(bounds: CPointer<*>?): Int = checkHresult(abiIVirtualSurfaceImageSourceNative_9(ptr, bounds))
    fun GetVisibleBounds(bounds: CValuesRef<*>?): Int = memScoped { GetVisibleBounds(bounds?.getPointer(this)) }
    fun RegisterForUpdatesNeeded(callback: CPointer<*>?): Int = checkHresult(abiIVirtualSurfaceImageSourceNative_10(ptr, callback))
    fun RegisterForUpdatesNeeded(callback: CValuesRef<*>?): Int = memScoped { RegisterForUpdatesNeeded(callback?.getPointer(this)) }
    fun Resize(newWidth: Int, newHeight: Int): Int = checkHresult(abiIVirtualSurfaceImageSourceNative_11(ptr, newWidth, newHeight))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe9550983u, 0x360bu, 0x4f53u, 0xb391afd695078691uL)
    }
}

interface IVirtualSurfaceImageSourceNativeImpl : ISurfaceImageSourceNativeImpl {
    fun GetUpdateRectCount(count: COpaquePointer?): Int
    fun GetUpdateRects(updates: COpaquePointer?, count: UInt): Int
    fun GetVisibleBounds(bounds: COpaquePointer?): Int
    fun RegisterForUpdatesNeeded(callback: COpaquePointer?): Int
    fun Resize(newWidth: Int, newHeight: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe9550983u, 0x360bu, 0x4f53u, 0xb391afd695078691uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe9550983u, 0x360bu, 0x4f53u, 0xb391afd695078691uL), guidOf(0xf2e9edc1u, 0xd307u, 0x4525u, 0x98860fafaa44163cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVirtualSurfaceImageSourceNativeImpl).SetDevice(a0) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVirtualSurfaceImageSourceNativeImpl).EndDraw() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVirtualSurfaceImageSourceNativeImpl).GetUpdateRectCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IVirtualSurfaceImageSourceNativeImpl).GetUpdateRects(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVirtualSurfaceImageSourceNativeImpl).GetVisibleBounds(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVirtualSurfaceImageSourceNativeImpl).RegisterForUpdatesNeeded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IVirtualSurfaceImageSourceNativeImpl).Resize(a0, a1) } },
            ))
        }
    }
}

private fun abiIVirtualSurfaceUpdatesCallbackNative_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IVirtualSurfaceUpdatesCallbackNative(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun UpdatesNeeded(): Int = checkHresult(abiIVirtualSurfaceUpdatesCallbackNative_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdbf2e947u, 0x8e6cu, 0x4254u, 0x9eee7738f71386c9uL)
    }
}

interface IVirtualSurfaceUpdatesCallbackNativeImpl {
    fun UpdatesNeeded(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdbf2e947u, 0x8e6cu, 0x4254u, 0x9eee7738f71386c9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdbf2e947u, 0x8e6cu, 0x4254u, 0x9eee7738f71386c9uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVirtualSurfaceUpdatesCallbackNativeImpl).UpdatesNeeded() } },
            ))
        }
    }
}

typealias TrackerHandle = COpaquePointer?

typealias XAML_REFERENCETRACKER_DISCONNECT = Int

const val XAML_REFERENCETRACKER_DISCONNECT_DEFAULT: Int = 0

const val XAML_REFERENCETRACKER_DISCONNECT_SUSPEND: Int = 1

