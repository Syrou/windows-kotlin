@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.winrt.graphics.capture

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIGraphicsCaptureItemInterop_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIGraphicsCaptureItemInterop_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IGraphicsCaptureItemInterop(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateForWindow(window: CPointer<*>?, riid: CPointer<*>?, result: CPointer<*>?): Int = checkHresult(abiIGraphicsCaptureItemInterop_3(ptr, window, riid, result))
    fun CreateForWindow(window: CValuesRef<*>?, riid: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { CreateForWindow(window?.getPointer(this), riid?.getPointer(this), result?.getPointer(this)) }
    fun CreateForMonitor(monitor: CPointer<*>?, riid: CPointer<*>?, result: CPointer<*>?): Int = checkHresult(abiIGraphicsCaptureItemInterop_4(ptr, monitor, riid, result))
    fun CreateForMonitor(monitor: CValuesRef<*>?, riid: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { CreateForMonitor(monitor?.getPointer(this), riid?.getPointer(this), result?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3628e81bu, 0x3cacu, 0x4c60u, 0xb7f423ce0e0c3356uL)
    }
}

interface IGraphicsCaptureItemInteropImpl {
    fun CreateForWindow(window: COpaquePointer?, riid: COpaquePointer?, result: COpaquePointer?): Int
    fun CreateForMonitor(monitor: COpaquePointer?, riid: COpaquePointer?, result: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3628e81bu, 0x3cacu, 0x4c60u, 0xb7f423ce0e0c3356uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3628e81bu, 0x3cacu, 0x4c60u, 0xb7f423ce0e0c3356uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IGraphicsCaptureItemInteropImpl).CreateForWindow(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IGraphicsCaptureItemInteropImpl).CreateForMonitor(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIMonitorGraphicsCaptureItemInterop_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMonitorGraphicsCaptureItemInterop(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetMonitor(monitor: CPointer<*>?): Int = checkHresult(abiIMonitorGraphicsCaptureItemInterop_3(ptr, monitor))
    fun GetMonitor(monitor: CValuesRef<*>?): Int = memScoped { GetMonitor(monitor?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33274d14u, 0xa076u, 0x4048u, 0x8416747e9b04db7buL)
    }
}

interface IMonitorGraphicsCaptureItemInteropImpl {
    fun GetMonitor(monitor: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33274d14u, 0xa076u, 0x4048u, 0x8416747e9b04db7buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x33274d14u, 0xa076u, 0x4048u, 0x8416747e9b04db7buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonitorGraphicsCaptureItemInteropImpl).GetMonitor(a0) } },
            ))
        }
    }
}

private fun abiIWindowGraphicsCaptureItemInterop_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWindowGraphicsCaptureItemInterop(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetWindow(window: CPointer<*>?): Int = checkHresult(abiIWindowGraphicsCaptureItemInterop_3(ptr, window))
    fun GetWindow(window: CValuesRef<*>?): Int = memScoped { GetWindow(window?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38e4c48bu, 0x94e6u, 0x4c44u, 0x9cfa968193316c0cuL)
    }
}

interface IWindowGraphicsCaptureItemInteropImpl {
    fun GetWindow(window: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38e4c48bu, 0x94e6u, 0x4c44u, 0x9cfa968193316c0cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x38e4c48bu, 0x94e6u, 0x4c44u, 0x9cfa968193316c0cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowGraphicsCaptureItemInteropImpl).GetWindow(a0) } },
            ))
        }
    }
}

