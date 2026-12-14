@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.ui.input.radial

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIRadialControllerConfigurationInterop_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IRadialControllerConfigurationInterop(ptr: COpaquePointer) : windows.win32.system.winrt.IInspectable(ptr) {
    fun GetForWindow(hwnd: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIRadialControllerConfigurationInterop_6(ptr, hwnd, riid, ppv))
    fun GetForWindow(hwnd: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetForWindow(hwnd?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x787cdaacu, 0x3186u, 0x476du, 0x87e4b9374a7b9970uL)
    }
}

interface IRadialControllerConfigurationInteropImpl : windows.win32.system.winrt.IInspectableImpl {
    fun GetForWindow(hwnd: COpaquePointer?, riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x787cdaacu, 0x3186u, 0x476du, 0x87e4b9374a7b9970uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x787cdaacu, 0x3186u, 0x476du, 0x87e4b9374a7b9970uL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRadialControllerConfigurationInteropImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRadialControllerConfigurationInteropImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRadialControllerConfigurationInteropImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRadialControllerConfigurationInteropImpl).GetForWindow(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIRadialControllerIndependentInputSourceInterop_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IRadialControllerIndependentInputSourceInterop(ptr: COpaquePointer) : windows.win32.system.winrt.IInspectable(ptr) {
    fun CreateForWindow(hwnd: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIRadialControllerIndependentInputSourceInterop_6(ptr, hwnd, riid, ppv))
    fun CreateForWindow(hwnd: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CreateForWindow(hwnd?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d577effu, 0x4ceeu, 0x11e6u, 0xb535001bdc06ab3buL)
    }
}

interface IRadialControllerIndependentInputSourceInteropImpl : windows.win32.system.winrt.IInspectableImpl {
    fun CreateForWindow(hwnd: COpaquePointer?, riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d577effu, 0x4ceeu, 0x11e6u, 0xb535001bdc06ab3buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3d577effu, 0x4ceeu, 0x11e6u, 0xb535001bdc06ab3buL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRadialControllerIndependentInputSourceInteropImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRadialControllerIndependentInputSourceInteropImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRadialControllerIndependentInputSourceInteropImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRadialControllerIndependentInputSourceInteropImpl).CreateForWindow(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIRadialControllerInterop_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IRadialControllerInterop(ptr: COpaquePointer) : windows.win32.system.winrt.IInspectable(ptr) {
    fun CreateForWindow(hwnd: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIRadialControllerInterop_6(ptr, hwnd, riid, ppv))
    fun CreateForWindow(hwnd: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CreateForWindow(hwnd?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b0535c9u, 0x57adu, 0x45c1u, 0x9d79ad5c34360513uL)
    }
}

interface IRadialControllerInteropImpl : windows.win32.system.winrt.IInspectableImpl {
    fun CreateForWindow(hwnd: COpaquePointer?, riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b0535c9u, 0x57adu, 0x45c1u, 0x9d79ad5c34360513uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1b0535c9u, 0x57adu, 0x45c1u, 0x9d79ad5c34360513uL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRadialControllerInteropImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRadialControllerInteropImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRadialControllerInteropImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRadialControllerInteropImpl).CreateForWindow(a0, a1, a2) } },
            ))
        }
    }
}

