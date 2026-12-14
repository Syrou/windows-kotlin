@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.winrt.coreinputview

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiICoreFrameworkInputViewInterop_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class ICoreFrameworkInputViewInterop(ptr: COpaquePointer) : windows.win32.system.winrt.IInspectable(ptr) {
    fun GetForWindow(appWindow: CPointer<*>?, riid: CPointer<*>?, coreFrameworkInputView: CPointer<*>?): Int = checkHresult(abiICoreFrameworkInputViewInterop_6(ptr, appWindow, riid, coreFrameworkInputView))
    fun GetForWindow(appWindow: CValuesRef<*>?, riid: CValuesRef<*>?, coreFrameworkInputView: CValuesRef<*>?): Int = memScoped { GetForWindow(appWindow?.getPointer(this), riid?.getPointer(this), coreFrameworkInputView?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3da342u, 0xb11cu, 0x484bu, 0x9c1cbe0d61c2f6c5uL)
    }
}

interface ICoreFrameworkInputViewInteropImpl : windows.win32.system.winrt.IInspectableImpl {
    fun GetForWindow(appWindow: COpaquePointer?, riid: COpaquePointer?, coreFrameworkInputView: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3da342u, 0xb11cu, 0x484bu, 0x9c1cbe0d61c2f6c5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe3da342u, 0xb11cu, 0x484bu, 0x9c1cbe0d61c2f6c5uL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICoreFrameworkInputViewInteropImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICoreFrameworkInputViewInteropImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICoreFrameworkInputViewInteropImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICoreFrameworkInputViewInteropImpl).GetForWindow(a0, a1, a2) } },
            ))
        }
    }
}

